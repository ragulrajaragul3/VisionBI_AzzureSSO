<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" 	"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
	<title>Vision ERM</title>
	<meta http-equiv="X-UA-Compatible" content="IE=edge" />
	<script>

	//Days should be 1 to 365 days
	function fnIntCheck1to365(cid,name)  {
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
		
			if(num === "") {
				return true;
			}
			num = parseInt(num, 10);
			if (isNaN(num) || num < 1 || num > 365)
			{ 
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFieldmustbeanumberbetween1and365' javaScriptEscape='true' />",
					    
				    //title:"Error",
				    //content:"The " +name+ " must be a number between 1 and 365",
				    type:"error",
				    afterClose: function() { vfield.value=""; vfield.focus(); }
				});
				 vfield.value="";
				 vfield.focus();
			  return false;
			}
	}
	function AllowNumeric(e){
	    isIE=document.all? 1:0;
	    keyEntry = !isIE? e.which:event.keyCode;
	        if((keyEntry > '47') && (keyEntry < '58') || (keyEntry=='8') || (keyEntry=='0'))
	            return true;
	            else if(keyEntry=='32')
	        return false;       
	        else
	            return false; 
	}
	function isNumberKey(evt)
	{
	   var charCode = (evt.which) ? evt.which : evt.keyCode;
	   if (charCode != 46 && charCode > 31 
	     && (charCode < 48 || charCode > 57))
	      return false;

	   return true;
	}
	//Days should be 1 to 99 days
	function fnIntCheck1to99(cid,name)  {
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			num = parseInt(num, 10);
			if (isNaN(num) || num < 1 || num > 99)
			{ 
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFieldmustbeanumberbetween1and99' javaScriptEscape='true' />",
					
				   // title:"Error",
				   // content:"The " +name+ "  must be a number between 1 and 99",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				 vfield.focus();
			  return false;
			}
	}

	//Days should be 1 to 999 days
	function fnIntCheck1to999(cid,name)  {
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			num = parseInt(num, 10);
			if (isNaN(num) || num < 1 || num > 999)
			{ 
				$.msgBox({
					
					title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFieldmustbeanumberbetween1and999' javaScriptEscape='true' />",
					
				    //title:"Error",
				    //content:"The " +name+ " must be a number between 1 and 999",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				 vfield.focus();
			  return false;
			}
	}

	//Days should be 0 to 100 days
	function fnIntCheck0to100(cid,name)  {
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			num = parseInt(num, 10);
			if (isNaN(num) || num < 0 || num > 100)
			{ 
				$.msgBox({
					
					title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFieldmustbeanumberbetween0and100' javaScriptEscape='true' />",
					
				    //title:"Error",
				    //content:"The " +name+ " must be a number between 0 and 100",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				 vfield.focus();
			  return false;
			}
	}

	//Days should be 1 to 9999 days
	function fnIntCheck1to9999(cid,name)  {
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			num = parseInt(num, 10);
			if (isNaN(num) || num < 1 || num > 9999)
			{ 
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFieldmustbeanumberbetween1and9999' javaScriptEscape='true' />",
					
				    //title:"Error",
				    //content:"The " +name+ "  must be a number between 1 and 9999",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				 vfield.focus();
			  return false;
			}
	}

	//Days should be 0 to 9999 days
	function fnIntCheck0to9999(cid,name)  {
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			num = parseInt(num, 10);
			if (isNaN(num) || num < 0 || num > 9999)
			{ 
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFieldmustbeanumberbetween0and9999' javaScriptEscape='true' />",
					
					//title:"Error",
				    //content:"The " +name+ "  must be a number between 0 and 9999",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				 vfield.focus();
			  return false;
			}
	}


	//Days should be 100 to 5000 days
	function fnIntCheck100to5000(cid,name)  {
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			num = parseInt(num, 10);
			if (isNaN(num) || num < 100 || num > 5000)
			{ 
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFieldmustbeanumberbetween100and5000' javaScriptEscape='true' />",
					
				    //title:"Error",
				    //content:"The " +name+ " must be a number between 100 and 5000",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				 vfield.focus();
			  return false;
			}
	}


	//Decimal Number between 0 to 100---- 0.00 to 100.00
	function fnIntDec0to100(cid,name){
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			if((num == '100') || (num == '100.0') || (num == '100.00') || (num == '100.000')){
				  return true;
			}
			if (isNaN(num) || !IsDecimal0to100(cid))
			{ 
		    	$.msgBox({
		    		title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFielddoesnotappeartobeavalidnumber-Enter(Decimal)0to100' javaScriptEscape='true' />",
					
				    //title:"Error",
				    //content:"The "+name+" does not appear to be a valid number -Enter (Decimal) 0 to 100",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				vfield.focus();
				return false;
			}
	}
	function IsDecimal0to100(cid) {
		var num=document.getElementById(cid).value;
		  var regex = /^[0-9]\d?(?:\.\d{0,3})?$/; 
		  return regex.test(num);
	}  

	//Decimal Number between 0 to 1---- 0.00 to 1.00
	function fnIntDec0to1(cid){
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			if((num == '1') || (num == '1.0') || (num == '1.00')){
				  return true;
			}
			if (isNaN(num) || !IsDecimal0to1(cid))
			{ 
		    	$.msgBox({
		    		title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFielddoesnotappeartobeavalidnumber-Enter(Decimal)0to1' javaScriptEscape='true' />",
		    		
				    //title:"Error",
				    //content:"That does not appear to be a valid number -Enter (Decimal) 0 to 1",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				vfield.focus();
				return false;
			}
	}
	function IsDecimal0to1(cid) {
		var num=document.getElementById(cid).value;
		  //var regex = /^[0]\d?(?:\.\d{0,2})?$/; 
		  
		  var regex = /^\+?(\d*[1-9]\d*\.?|\d*\.\d*[1-9]\d*)$/;
		  return regex.test(num);
	}  

	//Decimal Number between (10,6) -------(Decimal) 123.1238
	function fnIntDec10comma6(cid){
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			if (isNaN(num) || !IsDecima10comma6(cid))
			{ 
		    	$.msgBox({
		    		title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFielddoesnotappeartobeavalidnumber-EnterDecimal(10,6)' javaScriptEscape='true' />",
					
				    //title:"Error",
				    //content:"That does not appear to be a valid number -Enter Decimal(10,6)",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				vfield.focus();
				return false;
			}
	}
	function IsDecima10comma6(cid) {
		var num=document.getElementById(cid).value;
		  var regex = /^\d{0,4}(\.\d{0,6})?$/;
		   //  An easy solution would be: (?!^0*$)(?!^0*\.0*$)^\d{1,2}(\.\d{1,2})|(100|100\.0|100\.00)?$
		  //\d{1,5}([.]\d{1,3})?|[.]\d{1,3}
		  //var regex = /^[+-]?(?:[0-9]{0,5}\.[0-9]{1,3}|[0-9]{1,5})$/;
		  return regex.test(num);
	}

	//Decimal Number between (10,6) -------(Decimal) 123.1238
	function fnIntDec24comma6(cid){
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			if (isNaN(num) || !IsDecima24comma6(cid))
			{ 
		    	$.msgBox({
		    		title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFielddoesnotappeartobeavalidnumber-EnterDecimal(24,6)' javaScriptEscape='true' />",
					
				    //title:"Error",
				    //content:"That does not appear to be a valid number -Enter Decimal(24,6)",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				vfield.focus();
				return false;
			}
	}

	function IsDecima24comma6(cid) {
		var num=document.getElementById(cid).value;
		  var regex = /^\d{0,17}(\.\d{0,6})?$/;
		   //  An easy solution would be: (?!^0*$)(?!^0*\.0*$)^\d{1,2}(\.\d{1,2})|(100|100\.0|100\.00)?$
		  //\d{1,5}([.]\d{1,3})?|[.]\d{1,3}
		  //var regex = /^[+-]?(?:[0-9]{0,5}\.[0-9]{1,3}|[0-9]{1,5})$/;
		  return regex.test(num);
	}

	//Decimal Number between 50 to 100---- 50.00 to 100.00
	function fnIntDec50to100(cid){
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			if (isNaN(num) || !IsDecimal50to100(cid))
			{ 
		    	$.msgBox({
		    		title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFielddoesnotappeartobeavalidnumber-Enter(Decimal)50to100' javaScriptEscape='true' />",
					
				    //title:"Error",
				    //content:"That does not appear to be a valid number -Enter (Decimal) 50 to 100",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				vfield.focus();
				return false;
			}
	}
	function IsDecimal50to100(cid) {
		var num=document.getElementById(cid).value;
		  var regex = /^([0-5]{1}[0-9]{0,1}[.]{0,1}[0-9]{0,2}|100)$/;

		  return regex.test(num);
	}

	//Days should be 1 to 10 days
	function fnIntCheck1to10(cid,name)  { 
		var num=document.getElementById(cid).value;
		var vfield=document.getElementById(cid);
			if(num === "") {
			  return true;
			}
			num = parseInt(num, 10);
			if (isNaN(num) || num < 1 || num > 10)
			{ 
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertThisFielddoesnotappeartobeavalidnumber-Enter(Decimal)50to100' javaScriptEscape='true' />",
					
				    //title:"Error",
				    //content:"The " +name+ "  must be a number between 1 and 10",
				    type:"error",
				    afterClose: function() { vfield.focus(); }
				});
				vfield.value="";
				 vfield.focus();
			  return false;
			}
	}

	function evMoneyFormat(evt) {
	    //--- only accepts accepts number and 2 decimal place value
	    var theEvent = evt || window.event;
	    var key = theEvent.keyCode || theEvent.which;
	    key = String.fromCharCode(key);
	    var regex = /^[0-9]{1,14}\.[0-9]{0,2}$/; // number with 2 decimal places
	    if (!regex.test(key)) {
	        theEvent.returnValue = false;
	        //--- this prevents the character from being displayed
	        if (theEvent.preventDefault) theEvent.preventDefault();
	    }
	}

	</script>
</head>
</html>	

	