function showAlert(title, content, type, focusField){
	$.msgBox({
	    title:title,
	    content:content,
	    type:type,
	    afterClose: function() {
	    	if(focusField!='')
	    		document.getElementById(focusField).focus();
	    	if($('#'+focusField).prop('type')!='text' && $('#'+focusField).prop('type')!='textarea' && $('#'+focusField).prop('type')!='checkbox')
	    		$('#'+focusField).chosen().trigger("liszt:activate");
	    }
	});	
}
function stringHasValue(s){
	 return (s != null && s !="null" && trim(s).length > 0);
}

function trim(strText) {
	strText = strText.toString();
	while (strText.substring(0,1) == ' ')
		strText = strText.substring(1, strText.length);
	while (strText.substring(strText.length-1,strText.length) == ' ')
		strText = strText.substring(0, strText.length-1);
	return strText;
}
function fnOnlyInt(e,vfield){
	if (e.type == "keypress" || e.type == "KeyPress"){
		key = window.event.keyCode;
		if (!(key > 47 && key < 58)){
			/*alert("keypress");
			$.msgBox({
			    title:"Error",
			    content:"Decimals & Characters are not allowed",
			    type:"error",
			    afterClose: function() { vfield.focus(); }
			});				
			vfield.value="";
			vfield.select();
			return false;*/
		
			window.event.keyCode = 0;
			}
	}else if (vfield.value != null && vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			if (!(code > 47 && code < 58 )){
				$.msgBox({
				    title:"Error",
				    content:"Decimals & Characters are not allowed",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});				
				vfield.value="";
				vfield.select();
				return false;
			}
		}
	}
}
function fnIntDec(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if (key == 46 )
			if (vfield.value.indexOf(".") > -1)
				window.event.keyCode = 0;
		if (!(key > 47 && key < 58) && !(key == 46) )
			window.event.keyCode = 0;
	}else if (vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			if (!(code > 47 && code < 58 ) && (code !=46)){
				$.msgBox({
				    title:"Error",
				    content:"That does not appear to be a valid number",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				//vfield.value.select();
				vfield.focus();
				return false;
			}
		}
	}
}
function fnIntMinsDec(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if (key == 45){
			if ((vfield.value.lastIndexOf("-") > -1)){
				window.event.keyCode = 0;
				vfield.value = vfield.value.substring(1,vfield.value.length);
			}else if (vfield.value.length >0){
				window.event.keyCode = 0;
				vfield.value = "-" + vfield.value;
			}
		}
		if (key == 46 )
			if (vfield.value.indexOf(".") > -1)
				window.event.keyCode = 0;
		if (!(key > 47 && key < 58) && !(key == 46) && !(key ==45))
			window.event.keyCode = 0;
	}else if (vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++)	{
			var code = vfield.value.charCodeAt(i);
			if (!(code > 47 && code < 58 ) && (code != 45) && (code !=46)){
				$.msgBox({
				    title:"Error",
				    content:"That does not appear to be a valid number",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value.select();
				return false;
			}
		}
	}
}
function fnEnterOnlyAlpha(e,vfield){
	try {
        if (window.event) {
            var charCode = e.keyCode;
        }
        else if (e) {
        	var charCode = e.which;
        }
        else { return true; }
        if ((charCode > 64 && charCode < 91) || (charCode > 96 && charCode < 123) || (charCode == 8) || (charCode == 0)){
        	var start = vfield.selectionStart,
            end = vfield.selectionEnd;
        	vfield.value = vfield.value.toUpperCase()
        	vfield.setSelectionRange(start, end);
        	return true;
        }
        else{return false;}
    }
    catch (err) {
        alert(err.Description);
    }
}
function fnEnterAlphaSpace(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if ((!(key > 64 && key < 91)) && !(key == 32)){
			window.event.keyCode = 0;
		}
		if (key > 96 && key < 123)
			window.event.keyCode = key - 32;
	}else if (vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			if ((!(code > 64 && code < 91)) && !(code == 32)){
				$.msgBox({
				    title:"Error",
				    content:"Number and Special characters are not allowed",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});				
				vfield.select();
				return false;
			}
		}
	}
}
function fnEnterAlphaSpecialChar(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if (!(key > 64 && key < 91) && !(key > 32 && key <48) && !(key > 57 && key < 65) && !(key > 90 && key <97)
		 && !(key >122 && key <127) && !(key > 160 && key <167 && key != 164) &&	key != 169 && !(key > 187 && key <191)){
			window.event.keyCode = 0;
		}
		if (key > 96 && key < 123)
			window.event.keyCode = key - 32;
	}else if (vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			if (!(code > 64 && code < 91) && !(code > 32 && code <48) && !(code > 57 && code < 65) && !(code > 90 && code <97)
				&& !(code >122 && code <127) && !(code > 160 && code <167 && code != 164) && code != 169 && !(code > 187 && code <191)){
				$.msgBox({
				    title:"Error",
				    content:"Number and Spaces are not allowed",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});				
				vfield.select();
				return false;
			}
		}
	}
}
function fnEnterAlphaSpaceSpecialChar(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if (!(key > 64 && key < 91) && !(key > 32 && key <48) && !(key > 57 && key < 65) && !(key > 90 && key <97)
		&& !(key >122 && key <127) && !(key > 160 && key <167 && key != 164) &&	key != 169 && !(key > 187 && key <191) && key != 32){
			window.event.keyCode = 0;
		}
		if (key > 96 && key < 123)
			window.event.keyCode = key - 32;
	}else if (vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			if (!(code > 64 && code < 91) && !(code > 32 && code <48) && !(code > 57 && code < 65) && !(code > 90 && code <97)
			&& !(code >122 && code <127) && !(code > 160 && code <167 && code != 164) &&	code != 169 && !(code > 187 && code <191) && code != 32){
				$.msgBox({
				    title:"Error",
				    content:"Numbers are not allowed",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.select();
				vfield.focus();
				return false;
			}
		}
	}
}
/*function fnEnterAlphaNumber(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if (!(key > 64 && key < 91) && (!(key > 47 && key < 58))){
			window.event.keyCode = 0;
		}
		if (key > 96 && key < 123)
			window.event.keyCode = key - 32;
	}else if (vfield.value.length > 0){
		vfield.value = vfield.value.toUpperCase()
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			if (!(code > 64 && code < 91) && (!(code > 47 && code < 58))){
				$.msgBox({
				    title:"Error",
				    content:"Special Character & Spaces are not allowed",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				vfield.select();
				return false;
			}
		}
	}
}*/
function fnEnterAlphaNumber(e,vfield){
try {
    if (window.event) {
        var charCode = e.keyCode;
    }
    else if (e) {
        var charCode = e.which;
    }
    else { return true; }
    if ((charCode > 64 && charCode < 91) || (charCode > 96 && charCode < 123) || (charCode == 8 && charCode != 46) || (charCode > 47 && charCode < 58) || (charCode == 0)){
    	var start = vfield.selectionStart,
        end = vfield.selectionEnd;
    	vfield.value = vfield.value.toUpperCase()
    	vfield.setSelectionRange(start, end);
        return true;
    }
    else{
        return false;
	}
}
catch (err) {
    alert(err.Description);
}
}
function fnEnterAlphaNumberMenu(e,vfield){
	try {
	    if (window.event) {
	        var charCode = e.keyCode;
	    }
	    else if (e) {
	        var charCode = e.which;
	    }
	    else { return true; }
	    if ((charCode > 64 && charCode < 91) || (charCode > 96 && charCode < 123) || (charCode == 8 && charCode != 46) || (charCode > 47 && charCode < 58) || (charCode == 0)){
	        return true;
	    }
	    else{
	        return false;
		}
	}
	catch (err) {
	    alert(err.Description);
	}
}

function fnEnterAlphaNumberSpace(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if (!(key > 64 && key < 91) && (!(key > 47 && key < 58)) && !(key == 32)){
			window.event.keyCode = 0;
		}
		if (key > 96 && key < 123)
			window.event.keyCode = key - 32;
	}else if (vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			if (!(code > 64 && code < 91) && (!(code > 47 && code < 58)) && !(code == 32)){
				$.msgBox({
				    title:"Error",
				    content:"Special Characters are Not Allowed",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.select();
				vfield.focus();
				return false;
			}
		}
	}
}
function fnEnterAlphaNumberSpecialChar(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if (!(key > 64 && key < 91) && (!(key > 47 && key < 58)) && !(key > 32 && key <48) && !(key > 57 && key < 65) && !(key > 90 && key <97)
		&& !(key >122 && key <127) && !(key > 160 && key <167 && key != 164) &&	key != 169 && !(key > 187 && key <191)){
			window.event.keyCode = 0;
		}
		if (key > 96 && key < 123)
			window.event.keyCode = key - 32;
	}else if (vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			if (!(code > 64 && code < 91) && (!(code > 47 && code < 58)) && !(code > 32 && code <48) && !(code > 57 && code < 65) && !(code > 90 && code <97)
			&& !(code >122 && code <127) && !(code > 160 && code <167 && code != 164) &&	code != 169 && !(code > 187 && code <191)){
				$.msgBox({
				    title:"Error",
				    content:"Spaces are not allowed",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.select();
				return false;
			}
		}
	}
}
function fnEnterAlphaNumberSpecialCharSpace(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if (!(key > 64 && key < 91) && (!(key > 47 && key < 58)) && !(key > 32 && key <48) && !(key > 57 && key < 65) && !(key > 90 && key <97)
		&& !(key >122 && key <127) && !(key > 160 && key <167 && key != 164) &&	key != 169 && !(key > 187 && key <191) && key != 32){
			window.event.keyCode = 0;
		}
		if (key > 96 && key < 123)
			window.event.keyCode = key - 32;
	}else if (vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++){
			var key = vfield.value.charCodeAt(i);
			if (!(key > 64 && key < 91) && (!(key > 47 && key < 58)) && !(key > 32 && key <48) && !(key > 57 && key < 65) && !(key > 90 && key <97)
			&& !(key >122 && key <127) && !(key > 160 && key <167 && key != 164) &&	key != 169 && !(key > 187 && key <191) && key != 32){
				$.msgBox({
				    title:"Error",
				    content:"Alphabets should be in Upper Case",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.select();
				return false;
			}
		}
	}
}
function fnEnterAlphaNumberSpecialChars(e,vfield,specialChars){	
	if (e.type == "keypress" || e.type == "KeyPress"){
		key = window.event.keyCode;
		var keychar = String.fromCharCode(key);
		if((("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890")+specialChars).indexOf(keychar) < 0){
			window.event.keyCode = 0;
			return false;
		}
	}else if (vfield.value.length > 0){
		vfield.value = vfield.value.toUpperCase()
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			var keychar = String.fromCharCode(code);
			if((("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890")+specialChars).indexOf(keychar) < 0){
				$.msgBox({
				    title:"Error",
				    content:"Special Characters are not allowed",
				    type:"error",
				    afterClose: function() { vfield.value = ''; vfield.focus(); }
				});				
				return false;
			}
		}
	}
}

function lightclose(){
	document.getElementById('lightcontent').style.display='none';
	document.getElementById('fadecontent').style.display='none';
	sessionStorage.setItem("popup",'');
}
function lightclosereview(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	document.getElementById('lightcontentreview').innerHTML='';
	sessionStorage.setItem("popup",'');
	$('body > #commonOverlay').remove();
	if ($('#lightcontentreviewLevel > #uniqueOverlay')) {
		$('#lightcontentreviewLevel > #uniqueOverlay').remove();
	}
	if ($('#lightcontentReviewLabel > #uniqueOverlay')) {
		$('#lightcontentReviewLabel > #uniqueOverlay').remove();
	}
	if ($('#lightcontentSelection > #uniqueOverlay')) {
		$('#lightcontentSelection > #uniqueOverlay').remove();
	}
	if ($('#dialog1Pop > #commonOverlay')) {
		$('#dialog1Pop > #commonOverlay').remove();
	}
	if ($('#dialog1 > #commonOverlay')) {
		$('#dialog1 > #commonOverlay').remove();
	}
	if ($('#dialog1Pop > #uniqueOverlay')) {
		$('#dialog1Pop > #uniqueOverlay').remove();
	}
	if ($('#dialog2 > #uniqueOverlay')) {
		$('#dialog2 > #uniqueOverlay').remove();
	}
}
function fnSelectall(ctrlName){
	 var intCount =document.frm_winpopup.elements.length;
	 for(var intLoop = 0; intLoop < intCount; intLoop++){
	  if (document.frm_winpopup.elements[intLoop].disabled == false)
	   document.frm_winpopup.elements[intLoop].checked = document.getElementById(ctrlName).checked;
	 }
		 $("table.display1 > tbody > tr").removeAttr('style');
		 $("table.display1 > tbody > tr td a").css('color','#000');
	
     $('table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
			
		   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
		   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
			
     });
}


function fnEachselectall(highid){
	 $("table.display1 > tbody > tr").removeAttr('style');
	 $("table.display1 > tbody > tr td a").css('color','#000');

	 $('table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
			
		   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
		   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
			
	 });
}
function isValidLoginId(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toLowerCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890_-.").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
function isValidLoginName(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toLowerCase();
	if ((key==null) || (key==0) || (key==8) || (key==9) || (key==27) )
		return true;
	else if ((("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890@_-. ").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
function isIE () {
	  var myNav = navigator.userAgent.toLowerCase();
	  return (myNav.indexOf('msie') != -1) ? parseInt(myNav.split('msie')[1]) : false;
}
function blockNonNumbers(obj, e, allowDecimal, allowNegative){
	var key;
	var isCtrl = false;
	var keychar;
	var reg;
	if(window.event) {
		key = e.keyCode;
		isCtrl = window.event.ctrlKey
	}
	else if(e.which) {
		key = e.which;
		isCtrl = e.ctrlKey;
	}
	if (isNaN(key)) return true;
	keychar = String.fromCharCode(key);
	// check for backspace or delete, or if Ctrl was pressed
	if (key == 8 ){
		return true;
	}
	reg = /\d/;
	var isFirstN = allowNegative ? keychar == '-' && obj.value.indexOf('-') == -1 : false;
	var isFirstD = allowDecimal ? keychar == '.' && obj.value.indexOf('.') == -1 : false;
	return isFirstN || isFirstD || reg.test(keychar);
}
function extractNumber(obj,exponent, decimalPlaces, allowNegative){
	var temp = obj.value;
	// avoid changing things if already formatted correctly
	var reg0Str = "(^-?\\d{0,"+exponent+"}$)|(^-?\\d{0,"+exponent+"}\\.\\d{0,"+decimalPlaces+"}$)|(^-?\\.\\d{0,"+decimalPlaces+"}$)";
	var reg0 = new RegExp(reg0Str);
	if (reg0.test(temp)) return true;
	// first replace all non numbers
	var reg1Str = '[^0-9' + (decimalPlaces != 0 ? '.' : '') + (allowNegative ? '-' : '') + ']';
	var reg1 = new RegExp(reg1Str, 'g');
	temp = temp.replace(reg1, '');
	if (allowNegative) {
		// replace extra negative
		var hasNegative = temp.length > 0 && temp.charAt(0) == '-';
		var reg2 = /-/g;
		temp = temp.replace(reg2, '');
		if (hasNegative) temp = '-' + temp;
	}
	if (decimalPlaces != 0) {
		var reg3 = /\./g;
		var reg3Array = reg3.exec(temp);
		if (reg3Array != null) {
			// keep only first occurrence of .
			// and the number of places specified by decimalPlaces or the entire string if decimalPlaces < 0
			var reg3Right = temp.substring(reg3Array.index + reg3Array[0].length);
			reg3Right = reg3Right.replace(reg3, '');
			reg3Right = decimalPlaces > 0 ? reg3Right.substring(0, decimalPlaces) : reg3Right;
			temp = temp.substring(0,reg3Array.index) + '.' + reg3Right;
		}
	}
	if(exponent != 0){
		var reg3 = /\./g;
		var reg3Array = reg3.exec(temp);
		if (reg3Array != null) {
			var reg3Right = temp.substring(reg3Array.index + reg3Array[0].length);
			reg3Right = reg3Right.replace(reg3, '');
			reg3Right = decimalPlaces > 0 ? reg3Right.substring(0, decimalPlaces) : reg3Right;
			 if(temp.indexOf('-') > -1 && temp.length > parseInt(exponent +1)){temp = temp.substring(0,exponent+1)+ '.' + reg3Right;}
			 else if(temp.length > parseInt(exponent+1)){temp = temp.substring(0,exponent)+ '.' + reg3Right;}
		}else{
			if(temp.indexOf('-') > -1 && temp.length > parseInt(exponent +1)){temp = temp.substring(0,exponent+1);}
			else if(temp.length > parseInt(exponent)){temp = temp.substring(0,exponent);}
		}
	}
	obj.value = temp;
}
function fnAddComma(varObj, maxafter){
	var strAmount = varObj.value;
	if(!stringHasValue(strAmount)){return;}
	if (strAmount.length > 0 &&  strAmount.indexOf(".") < 0 ){
		if(strAmount == "-")
			strAmount = strAmount + '0';
		strAmount  = strAmount + "." + addZeros(maxafter);
		varObj.value = strAmount;
	}
	if (strAmount.length > 0 &&  strAmount.indexOf(".") >= 0 && strAmount.substring(strAmount.indexOf(".")+1,strAmount.length).length <5){
		strAmount = strAmount.substring(0,strAmount.indexOf(".")) + strAmount.substring(strAmount.indexOf("."),strAmount.length) 
			+ addZeros(maxafter - strAmount.substring(strAmount.indexOf(".")+1,strAmount.length).length);
		varObj.value = strAmount;
	}
	commaSplitMinus(varObj);
}
function addZeros(maxafter){
	var ret = "";
    for(var loopCount2 = 0; loopCount2 < maxafter; loopCount2++) {
        ret = "0" + ret;
    }
    return ret;
}
function commaSplitMinus(srcNumber){
	if ((srcNumber.value == "") || (srcNumber.value.length == 0)){
		return true
	}
	var srcNumber1= replaceingComma(srcNumber.value);
	var txtNumber = '' + srcNumber1;
	var rxSplit = new RegExp('([0-9])([0-9][0-9][0-9][,.])');
	var arrNumber = txtNumber.split('.');
	arrNumber[0] += '.';
	do{
		arrNumber[0] = arrNumber[0].replace(rxSplit, '$1,$2');
	}while (rxSplit.test(arrNumber[0]));
	if (arrNumber.length > 1){
		srcNumber.value=arrNumber.join('');
	}else{
		srcNumber.value=arrNumber[0].split('.')[0];
	}
	return true;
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
function fnClickNo(){
	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1'){

    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontent').removeAttr('style');
        $('#lightcontent').css('display','block');
        $('#lightcontent').css('cursor','move');
        $('#lightcontent').css('z-index','1002');
        var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
    }
   $("#lightcontent").html(sessionStorage.getItem("popup"))
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';	
}
/*var key;
var isCtrl = false;
var keychar;
var reg;
if(window.event) {
	key = e.keyCode;
	isCtrl = window.event.ctrlKey
}
else if(e.which) {
	key = e.which;
	isCtrl = e.ctrlKey;
}
if (isNaN(key)) return true;
keychar = String.fromCharCode(key);
// check for backspace or delete, or if Ctrl was pressed
if (key == 8 ){
	return true;
}*/
/*function addCommas(n){
    var rx=  /(\d+)(\d{3})/;
    return String(n).replace(/^\d+/, function(w){
        while(rx.test(w)){
            w= w.replace(rx, '$1,$2');
        }
        return w;
    });
}
function validDigits(n, dec){
    n= n.replace(/[^\d\.]+/g, '');
    var ax1= n.indexOf('.'), ax2= -1;
    if(ax1!= -1){
        ++ax1;
        ax2= n.indexOf('.', ax1);
        if(ax2> ax1) n= n.substring(0, ax2);
        if(typeof dec=== 'number') n= n.substring(0, ax1+dec);
    }
    return n;
}
function thousandDelimiter(cid){
    var n2= document.getElementById(cid);
    
   n2.onkeyup=n2.onchange= function(e){
        e=e|| window.event; 
        var who=e.target || e.srcElement,temp;
        var temp1=parseFloat(validDigits(n2.value));
		if(isNaN(temp1)){
				n2.value='';
		}
        if(who.id===cid)  temp= validDigits(who.value,3); 
        else temp= validDigits(who.value);
        who.value= addCommas(temp);
    }   
	n2.onblur= function(){
		var temp1=parseFloat(validDigits(n2.value));
		if(isNaN(temp1)){
				n2.value='';
		}
        var temp2=parseFloat(validDigits(n2.value));
        if(temp2)n2.value=addCommas(temp2.toFixed(3));
    }
}

function CheckDays(cid)   
{   
	 var n2= document.getElementById(cid).value;
	if (n2 > 0 && n2 < 366)
	{   
		return true;  
	}  
	else  
	{     
		document.getElementById(cid).value="";
		return false;  
	}  
}  

function isNumberLess100(cid)   
{   
	 var n2= document.getElementById(cid).value;
	if (n2 > 0 && n2 < 101)
	{   
		return true;  
	}  
	else  
	{     
		document.getElementById(cid).value="";
		return false;  
	}  
}  

function isNumber(evt) {
    evt = (evt) ? evt : window.event;
    var charCode = (evt.which) ? evt.which : evt.keyCode;
    if (charCode > 31 && (charCode < 48 || charCode > 57)) {
        return false;
    }
    return true;
}

function checkPercent(cid) {
	var vfield=document.getElementById(cid);
    var o = document.getElementById(cid);
    var val = o.value;
    if (val.length == 0) {
    	$.msgBox({
		    title:"Error",
		    content:"Enter the value for "+cid+"",
		    type:"error",
		    afterClose: function() { vfield.focus(); }
		});
        return;
    }
    var index = val.search(/[^0-9\.]/);
    if (index != -1) {
        o.selectionStart = o.selectionEnd = index;
        $.msgBox({
		    title:"Error",
		    content:"Invalid Characters entered for "+cid+"",
		    type:"error",
		    afterClose: function() {document.getElementById(cid).value="";  vfield.focus(); }
        });
        return;
    }
    if (val.match(/\./g).length > 1)
    {
    	$.msgBox({
		    title:"Error",
		    content:"Number must be of the form n.n for "+cid+"",
		    type:"error",
		    afterClose: function() { document.getElementById(cid).value=""; vfield.focus(); }
        });
        return;
    }
    var floatVal = parseFloat(val);
    if (floatVal < 0 || floatVal > 100)
    {
    	$.msgBox({
		    title:"Error",
		    content:"Value must be between 0.00 and 100.00 for "+cid+"",
		    type:"error",
		    afterClose: function() { document.getElementById(cid).value=""; vfield.focus(); }
        });
        return;
    }
    
    if (val > 0 && val < 101){
    	
    }else{
    	$.msgBox({
		    title:"Error",
		    content:"Value must be between 0 and 100 for "+cid+"",
		    type:"error",
		    afterClose: function() { document.getElementById(cid).value=""; vfield.focus(); }
        });
        return;
    }
    	
   
    
    vfield.onkeyup=vfield.onchange= function(e){
        e=e|| window.event; 
        var who=e.target || e.srcElement,temp;
        var temp1=parseFloat(validDigits(vfield.value));
		if(isNaN(temp1)){
			vfield.value='';
		}
        if(who.id===cid)  temp= validDigits(who.value,2); 
        else temp= validDigits(who.value);
        who.value= temp;
    }   
    vfield.onblur= function(){
		var temp1=parseFloat(validDigits(vfield.value));
		if(isNaN(temp1)){
			vfield.value='';
		}
        var temp2=parseFloat(validDigits(vfield.value));
        if(temp2)vfield.value=temp2.toFixed(2);
    }
	
}



function isDecimal6(cid){
    var n2= document.getElementById(cid);

    
   n2.onkeyup=n2.onchange= function(e){
        e=e|| window.event; 
        var who=e.target || e.srcElement,temp;
        var temp1=parseFloat(validDigits(n2.value));
		if(isNaN(temp1)){
				n2.value='';
		}
        if(who.id===cid)  temp= validDigits(who.value,6); 
        else temp= validDigits(who.value);
        who.value= temp;
    }   
	n2.onblur= function(){
		var temp1=parseFloat(validDigits(n2.value));
		if(isNaN(temp1)){
				n2.value='';
		}
        var temp2=parseFloat(validDigits(n2.value));
        if(temp2)n2.value=temp2.toFixed(6);
    }
} */

function showProgressBar(){
	document.getElementById('dialog').style.display='block';
	document.getElementById('dialog_overlay').style.display='block';
	$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
}

function hideProgressBar(){
	document.getElementById('dialog').style.display='none';
	document.getElementById('dialog_overlay').style.display='none';
}
function addZeroDecimal(obj){
    if (obj.value[0] === '.') obj.value = '0'+obj.value;
}
function fnSubmitForm(action, formId){
	disableKeyFields(false);
	var queryString='';
	$('#'+formId).append('<input type="hidden" name="csrfPreventionSalt" id="csrfPreventionSalt" value=""/>');
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	$('#'+formId+' #csrfPreventionSalt').val(saltToken);	
	queryString = $("#"+formId).serialize();
	if(ajx_req1){
		ajx_req1.abort();
	}
    ajx_req1= $.ajax({ url: action,
	 	 type: 'post',
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
	 		if($('#gridtableID_wrapper').length>0){
 	 			if(table){
 	 				if(table.length>0){
 	 					table.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 			if(buildScheduleDetailsDataT){
 	 				if(buildScheduleDetailsDataT.length>0){
 	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 		}
	 		if(!Ext.getCmp('west-panel').collapsed){
	 			Ext.getCmp('west-panel').toggleCollapse();
	 		}
      		hideProgressBar();
		 },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#center').html();
	             var out2 = $(el).find('#footer').html();
	             var out3 = $(el).find('#getScript').html();
	   	      	 $('#getScript').html(out3);
	             document.getElementById('partfooter').style.display='block';
	   	      	 $('#center').html(out1);
	   	    	 testScript(); 
	   	      	 document.getElementById('north').style.display='block';
	   	      	 document.getElementById('partitle').style.display='block';
		      }
			} 
	  });
}

function isNumeric(str) {
	 return /^\d+$/.test(str);
}
var delete_cookie = function(name) {
	if(!stringHasValue(ssoDomain)){ssoDomain=".octodemo.com"}
	document.cookie = name + '=;path=/; domain='+ssoDomain+'; expires=Tue, 19 Jan 2038 04:14:07 GMT;';
};
function setCookie(cname,cvalue,exdays) {
 //231 - 1 = 2147483647 ie. 2038-01-19 04:14:07 
 //expires=Tue, 19 Jan 2038 04:14:07 GMT";	
  //var d = new Date();
 // d.setTime(d.getTime() + (exdays*24*60*60*1000));
  //var expires = "expires=" + d.toGMTString();
  var daysToExpire = new Date(2147483647 * 1000).toUTCString();
  var expires = "expires=" + daysToExpire;
  if(!stringHasValue(ssoDomain)){ssoDomain=".octodemo.com"}
  document.cookie = cname + "=" + cvalue + ";" + expires + ";domain="+ssoDomain+";path=/";
}
function getCookie(cname) {
  var name = cname + "=";
  var decodedCookie = decodeURIComponent(document.cookie);
  var ca = decodedCookie.split(';');
  for(var i = 0; i < ca.length; i++) {
    var c = ca[i];
    while (c.charAt(0) == ' ') {
      c = c.substring(1);
    }
    if (c.indexOf(name) == 0) {
      return c.substring(name.length, c.length);
    }
  }
  return "";
}
function checkCookie(cname) {
	if(stringHasValue(sessionStorage.getItem("ssoFlagVar")) &&  sessionStorage.getItem("ssoFlagVar") == "false"){
		return "";
	}else{
		var cookieVal =getCookie(cname);
		 if(stringHasValue(cookieVal)){
			return cookieVal;
		 }else{
			 redirectSSO();
		 }
	}
}
function redirectSSO(){
	var ssoFallBackUrlVar = sessionStorage.getItem("ssoFallBackUrlVar");
	var ssoBiAppUrlVar = sessionStorage.getItem("ssoBiAppUrlVar");
	var url= ssoFallBackUrlVar+"?url="+ssoBiAppUrlVar; 
    window.location = url;
}
function fnExportExcel1(){ 
	var queryString="";
	var promptValu1 = $('#Desc_PR001_0').val();
	var promptValu2 = $('#PR083_1 option:selected').text();
	var title = "ALCO Dashboard ["+promptValu1+"]["+promptValu2+"]";//$('#reportTitle').val();
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'csrfPreventionSalt='+saltToken;
	queryString=queryString+'&makerName='+promptValu1;
	queryString=queryString+'&reportSubject='+promptValu2;
	queryString=queryString+'&promptId='+title;
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "AlcoDashboardXlsExport.html?"+queryString,
	    type: 'post',
	    cache: false,
	    beforeSend: function (){
	     showProgressBar();
	    },
	    complete: function (){
	     hideProgressBar();
	    },
		success: function (data, textStatus ){
	        var fileName = title+".xlsx";
	        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
	        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
		        $.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
				    type:"error"
				});
    	}  
 	});
} 



function moveImagestoArray(divId, chartWidth){
	if ($("#"+divId+" svg").length > 0){	
	$("#"+divId+" svg").each(function(){
		var chartContainer = $(this).parent().parent().get(0)
		var chartDoc = chartContainer.ownerDocument;
		var img = chartDoc.createElement('img');
		img.src = getImgData(chartContainer, chartWidth);
	});
	}
	html2canvas($('#'+divId),{
		onrendered: function (canvas) {
			dataIMG ="";
			dataIMG = canvas.toDataURL("image/png"); 
			dataImage.push(dataIMG);
		} 			   
	});
}
function getImgData(chartContainer, chartWidth) {
    var chartArea = chartContainer.getElementsByTagName('svg')[0].parentNode;	   
    var svg = chartArea.innerHTML;
    	svg = svg.replace(/>\s+/g, ">").replace(/\s+</g, "<");
    var chartDoc = chartContainer.ownerDocument;
    var canvas = chartDoc.createElement('canvas');
    canvg(canvas, svg);
	var imgData1 = canvas.toDataURL('image/png');
	//$("<img src='"+imgData1+"' id='SVGimgID' alt='' style='display:block; position:relative;' />" ).insertBefore(chartContainer);
	$("<img src='"+imgData1+"' id='SVGimgID' alt='' style='width:"+chartWidth+"px'  />" ).insertBefore(chartContainer);    
return imgData1;   	 
}
function downloadMprExcel(){
	var JSON0 = "";
	var JSON1 = "";
	var JSON2 = "";
	var JSON3 = "";
	var JSON4 = "";
	
	JSON0=dataImage[0];
  	JSON1=dataImage[1];	
  	JSON2=dataImage[2];
  	JSON3=dataImage[3];
  	JSON4=dataImage[4];

	var queryString="";
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'csrfPreventionSalt='+saltToken;
	queryString=queryString+'&promptId='+title;
	queryString=queryString+'&JSONKey0='+JSON0;

	var promptValu1 = $('#Desc_PR001_0').val();
	var promptValu2 = $('#PR003_1 option:selected').text();
	var title = "ALCO Dashboard ["+promptValu1+"]["+promptValu2+"]";//$('#reportTitle').val();
	queryString=queryString+'&makerName='+promptValu1;
	queryString=queryString+'&reportSubject='+promptValu2;
	queryString=queryString+'&promptId='+title;
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "AlcoDashboardXlsExport.html?",
	    type: 'post',
	    cache: false,
	    data: {JSONKey0: JSON0,JSONKey1 : JSON1,JSONKey2 : JSON2,JSONKey3 : JSON3,JSONKey4 : JSON4,promptId: title,csrfPreventionSalt: saltToken},
	    beforeSend: function (){
	     showProgressBar();
	    	    },
	    complete: function (){
        	var t = setTimeout(function () {hideProgressBar();}, 600);
			document.getElementById('divTaab1').style.display = 'block'; //'inline-block';
			document.getElementById('gridTableTr').style.display = 'block';
			document.getElementById('hideDive21').style.display = 'block';
	       if($("#center img").length > 0){	
				$("#center img").each(function(){
					if($(this)[0].id =="SVGimgID"){ 
						$(this).remove();
					}
				});

			} 
		      		    	document.getElementById('chartEx').style.display = 'none';

	      		    	document.getElementById('dialog').style.display = 'none';
				document.getElementById('dialog_overlay').style.display = 'none';
				document.getElementById('dialog_overlay').style.opacity = '0.94';
//tabs.setActiveTab(4);	
	       
	    },
		success: function (data, textStatus ){
	        var fileName = title+".xlsx";
	        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
	        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
		        $.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
				    type:"error"
				});
    	}  
 	});
}


function chart21s(){
	FusionCharts.setCurrentRenderer('javascript');
  if  ( FusionCharts( "chart21s" ) )  FusionCharts( "chart21s" ).dispose();
	var chart21 = new FusionCharts("FusionCharts/MSColumnLine3D.swf", 'chart21', "100%", "100%", "0", "1");
	var data=$('#tab21sChartContainer').attr('data-chart1');
	chart21.setXMLData(data);
	chart21.render("tab21sChartContainer");
}
function chart32s(){
	FusionCharts.setCurrentRenderer('javascript');
	 if  ( FusionCharts( "chart32s" ) )  FusionCharts( "chart32s" ).dispose();
	var chart32s = new FusionCharts("FusionCharts/MSColumn3D.swf", 'chart32s', "100%", "100%", "0", "1");
	var data=$('#summaryChartsContainer32').attr('data-chart1');
	chart32s.setXMLData(data);
	chart32s.render("summaryChartsContainer32");
}

function chart16s(){
	FusionCharts.setCurrentRenderer('javascript');
  if  ( FusionCharts( "chart16s" ) )  FusionCharts( "chart16s" ).dispose();
	var chart = new FusionCharts("FusionCharts/MSLine.swf", 'chart16', "100%", "100%", "0", "1");
	var data=$('#tab16sChartContainer').attr('data-chart1');
	chart.setXMLData(data);
	chart.render("tab16sChartContainer");
}
function chartTab11(){
	FusionCharts.setCurrentRenderer('javascript');
  if  ( FusionCharts( "chartTab11" ) )  FusionCharts( "chartTab11" ).dispose();
	var chart = new FusionCharts("FusionCharts/MSLine.swf", 'chartTab11', "100%", "100%", "0", "1");
	var data=$('#tab11ChartContainer').attr('data-chart1');
	data=data.replace("placeValuesInside='1' rotateValues='1' ","placeValuesInside='0' rotateValues='0' labelhalign='center' labelposition='0' ");
	chart.setXMLData(data);
	chart.render("tab11ChartContainer");
}
function chart31s(){
	FusionCharts.setCurrentRenderer('javascript');
	 if  ( FusionCharts( "chart31s" ) )  FusionCharts( "chart31s" ).dispose();
	var chart31s = new FusionCharts("FusionCharts/MSColumn3D.swf", 'chart31s', "100%", "100%", "0", "1");
	var data=$('#summaryChartsContainer31').attr('data-chart1');
	chart31s.setXMLData(data);
	chart31s.render("summaryChartsContainer31");
}

function one() {
  return new Promise(function(resolve, reject) {
    setTimeout(function() {
		document.getElementById('dialog').style.display = 'block';
	document.getElementById('dialog_overlay').style.display = 'block';
	document.getElementById('dialog_overlay').style.opacity = '0.9';
						document.getElementById('chartEx').style.display = 'inline-block';


      resolve();
    }, 3000);
  })
}

function two (){
	return new Promise(function(resolve, reject) {
    setTimeout(function() {
										fnExportSVG();

      resolve();
    }, 5000);
  })

}
function fnExportExcel (){
	one().then(two).then(three);

}

function three (){

	        		setTimeout(function () { 



		$.msgBox({
			title: 'Report Export',
		    content:"Do you want to export the report with all tabs ?",
		    type: "confirm",
	        beforeShow: function () {
					//document.getElementById('chartEx').style.display = 'inline-block';
		    },afterShow: function () {
					        		
		    },
	    buttons: [{ value: "Yes" }, { value: "No" }],
	    success: function (result) {
		        if (result == "Yes") {
					showProgressBar();
				    downloadMprExcel();
		        }else {
					
					document.getElementById('chartEx').style.display = 'none';
						document.getElementById('dialog').style.display = 'none';
	document.getElementById('dialog_overlay').style.display = 'none';
	document.getElementById('dialog_overlay').style.opacity = '0.9';
	
					return false;
				}
		    }
		});
		
		}, 7000);
    /*showProgressBar();
	var t = setTimeout(function () { tabs.setActiveTab(0);
	
	fnExportSVG();}, 500);
	 	var t1 = setTimeout(function () {
	 	    showProgressBar();
	 		downloadMprExcel();
	 	}, 600);
	 	
	*/
	
}
function fnExportSVG() {
	dataImage = [];


				document.getElementById('chart11Div').style.display = 'block';
		document.getElementById('chart31sDiv').style.display = 'block';
		document.getElementById('chart32sDiv').style.display = 'block';
		document.getElementById('chart16sDiv').style.display = 'block';
		document.getElementById('chartDiv21s').style.display = 'block';

			    
	var divId="chart11Div";
	var chartWidth="500";
	
	if ($("#"+divId+" svg").length > 0){	
		$("#"+divId+" svg").each(function(){
			var chartContainer = $(this).parent().parent().get(0)
			var chartDoc = chartContainer.ownerDocument;
			var img = chartDoc.createElement('img');
			dataImage.push(getImgData(chartContainer, chartWidth));
		});
		}

	var divId="chart31sDiv";
	if ($("#"+divId+" svg").length > 0){	
				
		$("#"+divId+" svg").each(function(){
			var chartContainer = $(this).parent().parent().get(0)
			var chartDoc = chartContainer.ownerDocument;
			var img = chartDoc.createElement('img');
			img.src = getImgData(chartContainer, chartWidth);
			dataImage.push(img.src);
		});
		}


	var divId="chart32sDiv";
	if ($("#"+divId+" svg").length > 0){
			
		$("#"+divId+" svg").each(function(){
			var chartContainer = $(this).parent().parent().get(0)
			var chartDoc = chartContainer.ownerDocument;
			var img = chartDoc.createElement('img');
			img.src = getImgData(chartContainer, chartWidth);
			dataImage.push(img.src);
		});
		}
		    	

   var divId="chart16sDiv";
	if ($("#"+divId+" svg").length > 0){
			
		$("#"+divId+" svg").each(function(){
			var chartContainer = $(this).parent().parent().get(0)
			var chartDoc = chartContainer.ownerDocument;
			var img = chartDoc.createElement('img');
			img.src = getImgData(chartContainer, chartWidth);
			dataImage.push(img.src);
		});
		}
		    	


   var divId="chartDiv21s";
	if ($("#"+divId+" svg").length > 0){	
			
		$("#"+divId+" svg").each(function(){
			var chartContainer = $(this).parent().parent().get(0)
			var chartDoc = chartContainer.ownerDocument;
			var img = chartDoc.createElement('img');
			img.src = getImgData(chartContainer, chartWidth);
			dataImage.push(img.src);
		});
		}
}