var visionPlanProdACSize;

function appendZero(column){
	return parseInt(column)<=9?'0'+column:column;
}

function fnValidateTempA(tabID,columnName,value,Id,trId){
	var pattern = /[0-9]/;
	var idx = value.search(pattern);
	var column=''+columnName+tabID+appendZero(trId)+appendZero(Id)+'';
	if(stringHasValue(value) && idx<0){
		document.getElementById(column).value="";
		document.getElementById('ses'+column).value="";
		$.msgBox({
			title:"Error",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { document.getElementById(column).focus(); }
		});
		return false;
	}
	if(value.indexOf("<>")>0 || value.indexOf("<.")>0 || value.indexOf("><")>0){
		document.getElementById(column).value="";
		document.getElementById('ses'+column).value="";
		$.msgBox({
			title:"Error",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { document.getElementById(column).focus(); }
		});
		return false;
	}
	if(value.indexOf("-")>0){
		document.getElementById(column).value="";
		document.getElementById('ses'+column).value="";
		$.msgBox({
			title:"Error",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { document.getElementById(column).focus(); }
		});
		return false;
	}
	
	if(value.indexOf("--")>=0){
		document.getElementById(column).value="";
		document.getElementById('ses'+column).value="";
		$.msgBox({
			title:"Error",
		    content:"Repeated (-) is not allowed",
		    type:"error",
		    afterClose: function() { document.getElementById(column).focus(); }
		});
		return false;
	}
	if(value.indexOf("%%")>=0){
		document.getElementById(column).value="";
		document.getElementById('ses'+column).value="";
		$.msgBox({
			title:"Error",
		    content:"Repeated (%) is not allowed",
		    type:"error",
		    afterClose: function() { document.getElementById(column).focus(); }
		});
		return false;
	}
	if(value.indexOf(">>")>=0){
		document.getElementById(column).value="";
		document.getElementById('ses'+column).value="";
		$.msgBox({
			title:"Error",
		    content:"Repeated (>) is not allowed",
		    type:"error",
		    afterClose: function() { document.getElementById(column).focus(); }
		});
		return false;
	}
	if(value.indexOf("<<")>=0){
		document.getElementById(column).value="";
		document.getElementById('ses'+column).value="";
		$.msgBox({
			title:"Error",
		    content:"Repeated (<) is not allowed",
		    type:"error",
		    afterClose: function() { document.getElementById(column).focus(); }
		});
		return false;
	}
	if(value.indexOf("..")>=0){
		document.getElementById(column).value="";
		document.getElementById('ses'+column).value="";
		$.msgBox({
			title:"Error",
		    content:"Repeated (.) is not allowed",
		    type:"error",
		    afterClose: function() { document.getElementById(column).focus(); }
		});
		return false;
	}
	if(value.indexOf('%')>=0 
			&& (value.indexOf('<')<=0 && value.indexOf('>')<=0)){
			document.getElementById(column).value="";
			document.getElementById('ses'+column).value="";
			$.msgBox({
				title:"Error",
				content:"Please enter a valid number",
				type:"error",
				afterClose: function() { document.getElementById(column).focus(); }
			});
		return false;
	}
	return true;
}

function validateDecimalInValueTemplateA(value,maxbefore,maxafter,useNegative, range, 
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
function fnEopCalc(tabID,obj,col,size,mnthId,rowDef){
	var actualValue=obj.value;
				
	var columnId=''+tabID+appendZero(mnthId)+appendZero(col)+'';
	var sesM=document.getElementById('sesMonthEop'+columnId).value;
	var value=replaceingComma(document.getElementById('MonthEop'+columnId).value);

	if(!fnValidateTempA(tabID,'MonthEop',value,col,mnthId)){
		ComputecalcFormalaTemplateEop(size,tabID);
	 	fnComputeMRLEop(size,tabID,mnthId);
	 	fnComputeYTDEop(size,tabID,mnthId,col);   
		return false;
	}
	if(!validateDecimalInValueTemplateA(actualValue,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
		document.getElementById('MonthEop'+columnId).value ='';
		document.getElementById('sesMonthEop'+columnId).value ='';
		ComputecalcFormalaTemplateEop(size,tabID);
	 	fnComputeMRLEop(size,tabID,mnthId);
	 	fnComputeYTDEop(size,tabID,mnthId,col);   
		return false;
	}
	if(actualValue.indexOf('>')>=0 && actualValue.indexOf('%')>=0 && actualValue.indexOf('-')>=0){
		actualValue = actualValue.replace(">","");
		actualValue = actualValue.replace("%","");
		actualValue = actualValue.replace("-","");
		eopCellValueAscByPercent(tabID,col,actualValue,size,mnthId,"-");
	}else if(actualValue.indexOf('>')>=0 && actualValue.indexOf('%')>=0){
		actualValue = actualValue.replace(">","");
		actualValue = actualValue.replace("%","");
		eopCellValueAscByPercent(tabID,col,actualValue,size,mnthId,"+");
	}else if(actualValue.indexOf('<')>=0 && actualValue.indexOf('%')>=0 && actualValue.indexOf('-')>=0){
		actualValue = actualValue.replace("<","");
		actualValue = actualValue.replace("%","");
		actualValue = actualValue.replace("-","");
		eopCellValueDescByPercent(tabID,col,actualValue,size,mnthId,"-");
	}else if(actualValue.indexOf('<')>=0 && actualValue.indexOf('%')>=0){
		actualValue = actualValue.replace("<","");
		actualValue = actualValue.replace("%","");
		eopCellValueDescByPercent(tabID,col,actualValue,size,mnthId,"+");
	}else if(actualValue.indexOf('>')>=0){
		actualValue = actualValue.replace(">","");
		eopCopyCellValueAsc(tabID,col,actualValue,size,mnthId);
	}else if(actualValue.indexOf('<')>=0){
		actualValue = actualValue.replace("<","");
		eopCopyCellValueDesc(tabID,col,actualValue,size,mnthId);
	}else if((typeof value === undefined || !stringHasValue(value)) && rowDef!="MRL" && rowDef!="EopYTD"){
		if(typeof sesM === undefined || !stringHasValue(sesM)){
			return; 
		}else{
			document.getElementById('MonthEop'+columnId).value = "";
			document.getElementById('sesMonthEop'+columnId).value = "";
			ComputecalcFormalaTemplateEop(size,tabID);
			fnComputeMRLEop(size,tabID,mnthId);
			fnComputeYTDEop(size,tabID,mnthId,col);   
			return; 
		}	
		return false;
	}else if(parseFloat(value)==0 && rowDef!="MRL" && rowDef!="EopYTD"){
		document.getElementById('MonthEop'+columnId).value="";
		document.getElementById('sesMonthEop'+columnId).value="";
		if(mnthId==visionPlanDataACSize){
		 for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(col)+'';
			document.getElementById('MonthEop'+cColumnId).value="";
			document.getElementById('sesMonthEop'+cColumnId).value="";
		 }
		}
		ComputecalcFormalaTemplateEop(size,tabID);
	 	fnComputeMRLEop(size,tabID,mnthId);
	 	fnComputeYTDEop(size,tabID,mnthId,col);   
		return false;
	}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
		return;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="EopYTD"){
		if(mnthId==visionPlanDataACSize){
		}else{
			document.getElementById('MonthEop'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesMonthEop'+columnId).value=value;
		}
	}
	if(mnthId==visionPlanDataACSize){
		 var cnt=0;
		 var cntId=0;
		 for (var i=0; i<size;i++){
			  var cColumnId=''+tabID+appendZero(i)+appendZero(col)+'';
			  var monthEop = document.getElementById('MonthEop'+cColumnId).value;
			if (monthEop===undefined || !stringHasValue(monthEop) || parseFloat(monthEop) == 0){
			}else{
				cnt=1;
				cntId='MonthEop'+cColumnId;
			}
		}
		if(cnt>=1){
			document.getElementById(cntId).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('ses'+cntId).value=value;
			/*fnSumOfEopYTD(size,tabID,mnthId,col);*/
			ComputecalcFormalaTemplateEop(size,tabID);
			fnComputeMRLEop(size,tabID,mnthId);
			fnComputeYTDEop(size,tabID,mnthId,col);   
		}else{
			document.getElementById('MonthEop'+columnId).value='';
			document.getElementById('sesMonthEop'+columnId).value='';
		}
		return false;
	}else if(stringHasValue(document.getElementById('MonthEop'+columnId).value)){
	 	ComputecalcFormalaTemplateEop(size,tabID);
	 	fnComputeMRLEop(size,tabID,mnthId);
	 	fnComputeYTDEop(size,tabID,mnthId,col);   
		return false;
	}
}
function eopCopyCellValueAsc(tabID,column,value,size,mnthId){
	for(var col = mnthId; col<=size;col++){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
		   if(document.getElementById('MonthEop'+columnId)){
				if (isNaN(value)==false && stringHasValue(value)){
					document.getElementById('MonthEop'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
					document.getElementById('sesMonthEop'+columnId).value=value;
		   	    }else{
					document.getElementById('MonthEop'+columnId).value="";
					document.getElementById('sesMonthEop'+columnId).value="";
			    }
		   }
    }
}
function eopCopyCellValueDesc(tabID,column,value,size,mnthId){
	for(var col = mnthId; col >= 0; col--){ 
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
		if(document.getElementById('MonthEop'+columnId)){
		  if (isNaN(value)==false && stringHasValue(value)){
				document.getElementById('MonthEop'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthEop'+columnId).value=value;
		   	}else{
				document.getElementById('MonthEop'+columnId).value="";
				document.getElementById('sesMonthEop'+columnId).value="";
			}
		}
    }
}
function eopCellValueAscByPercent(tabID,column,value,size,mnthId,operation){
	var value1 = 0.00;
	for(var col = mnthId; col<=size;col++){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	 	var calVal = 0.00;
		if ((document.getElementById('MonthEop'+columnId).value==0) || (document.getElementById('MonthEop'+columnId).value===undefined) || (document.getElementById('MonthEop'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthEop'+columnId).value))){
		}else{
			var sesVal = document.getElementById('sesMonthEop'+columnId).value;
			if(!stringHasValue(sesVal)){
			 	document.getElementById('MonthEop'+columnId).value="";
				document.getElementById('sesMonthEop'+columnId).value="";
				return;
			 }
				value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			    if(document.getElementById('MonthEop'+columnId)){
					if (isNaN(calVal)==false && stringHasValue(calVal)){
						document.getElementById('MonthEop'+columnId).value=fnAddComma1(Number(calVal).toFixed(2),2);
						document.getElementById('sesMonthEop'+columnId).value=calVal;
					}else{
						document.getElementById('MonthEop'+columnId).value="";
						document.getElementById('sesMonthEop'+columnId).value="";
					}
				}
		}
 	}
}
function eopCellValueDescByPercent(tabID,column,value,size,mnthId,operation){
	var value1 = 0.00;
	for (var col = mnthId+1; --col>=0;){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
		var calVal = 0.00;
		if ((document.getElementById('MonthEop'+columnId).value==0) || (document.getElementById('MonthEop'+columnId).value===undefined) || (document.getElementById('MonthEop'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthEop'+columnId).value))){
		}else{
			var sesVal = document.getElementById('sesMonthEop'+columnId).value;
			if(!stringHasValue(sesVal)){
			 	document.getElementById('MonthEop'+columnId).value="";
				document.getElementById('sesMonthEop'+columnId).value="";
				return;
			}
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			  	if(document.getElementById('MonthEop'+columnId)){
					if (isNaN(calVal)==false && stringHasValue(calVal)){
						document.getElementById('MonthEop'+columnId).value=fnAddComma1(Number(calVal).toFixed(2),2);
						document.getElementById('sesMonthEop'+columnId).value=calVal;
					}else{
						document.getElementById('MonthEop'+columnId).value="";
						document.getElementById('sesMonthEop'+columnId).value="";
					}
			    }
		}
	}
} 
function ComputecalcFormalaTemplateEop(size,tabID){
	for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=visionPlanProdACSize;
		for(var i=1;i<=rowSize;i++){
			if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				var colTab="#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td";
			}else{
				var colTab="#tab"+tabID+" > #gridtableID > tbody > tr:nth-child("+i+") > td";
			}
		    var datacalctype=$(colTab).attr('data-calctype');
		    var datacalcformula=$(colTab).attr('data-calcformala');
		    var productRowId=$(colTab).attr('id');
		    var datarownum=$(colTab).attr('data-rownum');
			
		    if(datacalctype=="C" && stringHasValue(datacalcformula)){
				var arry = datacalcformula.split(",");
				var tot=0;
				for(var k=0;k<arry.length;k++){
					var v=arry[k].trim();
					var col=v-1;
					var columnId=''+tabID+appendZero(L)+appendZero(col)+'';
					var Inval=document.getElementById('sesMonthEop'+columnId).value;
					if(stringHasValue(Inval) && Inval!="0"){
					    Inval=Inval.replace(/\,/g,''); 
						Inval =parseFloat(Inval);
						if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						 tot += Inval;
						} 
					}
				}
				var pRowId=productRowId.split("mrlProductType");
				var cColumnId=''+tabID+appendZero(L)+appendZero(pRowId[1])+'';
				if(document.getElementById('MonthEop'+cColumnId)){
				    if(tot!="0"){
						document.getElementById('MonthEop'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
						document.getElementById('sesMonthEop'+cColumnId).value=tot;
					}else{
						document.getElementById('MonthEop'+cColumnId).value="";
						document.getElementById('sesMonthEop'+cColumnId).value="";
					}  
				}
			}
		}
	}
}
function fnComputeMRLEop(size,tabID,mnthId){
	  var rowSize = size+parseInt(2);
	  for(var j=0;j<visionPlanDataACSize+1;j++){
		var tot=0;
		for(var i=0;i<=visionPlanProdACSize;i++){
			 var columnId=''+tabID+appendZero(j)+appendZero(i)+'';
			if(document.getElementById('MonthEop'+columnId)){ 	
				if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					var Inval=document.getElementById('sesMonthEop'+columnId).value;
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
		var cColumnId=''+tabID+j+visionPlanProdACSize+'';
		if(document.getElementById('EopMonthmrl'+cColumnId)){
			 if(tot!="0"){
				 document.getElementById('EopMonthmrl'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
				 document.getElementById('sesEopMonthmrl'+cColumnId).value=tot;
			 }else{
				 document.getElementById('EopMonthmrl'+cColumnId).value="";
				 document.getElementById('sesEopMonthmrl'+cColumnId).value="";
			 }
		}
	  }
}
function fnComputeYTDEop(size,tabID,mnthId,col){
	var rowSize=visionPlanProdACSize;
		for(var i=1;i<=rowSize;i++){
			 var tot=0;
			 var cntValExists=0;
			 var counter = 0;
			 if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
			 	var datamrltype=$("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-mrltype');
		   	 	var datarownum=$("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			 }else{
				var datamrltype=$("#tab"+tabID+" > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-mrltype');
			   	var datarownum=$("#tab"+tabID+" > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			 }
		 	 for(var L=0;L<visionPlanDataACSize;L++){
				   /*MrlType - 10 (Non Empty Value in last month)*/
			   	   if(datamrltype=="10"){
						var cColumn=''+tabID+appendZero(L)+appendZero(datarownum)+'';
				   	   if(document.getElementById('sesMonthEop'+cColumn)){
				   			var Inval=document.getElementById('sesMonthEop'+cColumn).value;
						    if(stringHasValue(Inval) && Inval!="0"){
				  				 Inval=Inval.replace(/\,/g,''); 
				  			 	 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			document.getElementById('MonthEop'+cColumn).value = fnAddComma1(Inval.toFixed(2),2);
						  			 tot = Inval;
						  		} 
					     	}
				   	   }
				   /*MrlType - 20 (Aggregate Value)*/	     
		  		   }else if(datamrltype=="20"){
			  		   	var ch=datarownum+L;
			  		   	var ch1=datarownum+size;
			  		   	if(ch!=ch1){
							var cColumn=''+tabID+appendZero(L)+appendZero(datarownum)+'';
						   	   if(document.getElementById('sesMonthEop'+cColumn)){
						   			var Inval=document.getElementById('sesMonthEop'+cColumn).value;
									 if(stringHasValue(Inval) && Inval!="0"){
							  			 Inval=Inval.replace(/\,/g,''); 
							  			 Inval =parseFloat(Inval);
									  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
									  			document.getElementById('MonthEop'+cColumn).value = fnAddComma1(Inval.toFixed(2),2);
									  			 tot += Inval;
									  		} 
								     }
						  		 }
			  		   	}
				   /*MrlType - 30 (Average Value)*/	     
		  		   }else if(datamrltype=="30"){
		  		   		var ch=datarownum+L;
			  		   	var ch1=datarownum+size;
			  		   	if(ch!=ch1){
			  		   		var cColumn=''+tabID+appendZero(L)+appendZero(datarownum)+'';
							if(document.getElementById('sesMonthEop'+cColumn)){
								var Inval=document.getElementById('sesMonthEop'+cColumn).value;
								 if(stringHasValue(Inval) && Inval!="0"){
									Inval=Inval.replace(/\,/g,''); 
									Inval =parseFloat(Inval);
									if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
							  			document.getElementById('MonthEop'+cColumn).value = fnAddComma1(Inval.toFixed(2),2);
										 tot += Inval;
										 counter++;                
									} 
								}
							}
				  		}
		  		  	}
	  			if(datamrltype=="30"){
	  				tot=tot/counter;
	  			}
	  			if(tot>=0){
	  		   		var cColumnId=''+tabID+appendZero(visionPlanDataACSize)+appendZero(datarownum)+'';
					if(document.getElementById('MonthEop'+cColumnId)){
				  		if(parseFloat(tot)!=0 && isNaN(tot)==false){
						   	document.getElementById('MonthEop'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
						   	document.getElementById('sesMonthEop'+cColumnId).value=tot;
						}else{
							document.getElementById('MonthEop'+cColumnId).value="";
							document.getElementById('sesMonthEop'+cColumnId).value="";
					 	} 
				 	} 
	  			}
		 	}
		}		 
		/*var tot=0;
		for(var L=0;L<visionPlanProdACSize;L++){
			var datacalctype=$("#mrlProductType"+L+"").attr('data-calctype');
		   	var datacalcformula=$("#mrlProductType"+L+"").attr('data-calcformala');
			if(datacalctype=="L"){
				var columnId=''+tabID+visionPlanDataACSize+appendZero(L)+'';
				if(document.getElementById('sesMonthEop'+columnId)){
					var Inval=document.getElementById('sesMonthEop'+columnId).value;
					if(stringHasValue(Inval) && Inval!=0){
							Inval=Inval.replace(/\,/g,''); 
							Inval =parseFloat(Inval);
						if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
							tot += Inval;
						} 
					}
				}
			}
		}

	   	var cCColumnId=''+tabID+visionPlanDataACSize+visionPlanProdACSize+'';
		if(document.getElementById('EopMonthmrl'+cCColumnId)){
			if(parseFloat(tot)!=0 && isNaN(tot)==false){
				tot=replaceingComma(tot);
			    document.getElementById('EopMonthmrl'+cCColumnId).value=fnAddComma1(tot);
			    document.getElementById('sesEopMonthmrl'+cCColumnId).value=tot;
			}else{
				document.getElementById('EopMonthmrl'+cCColumnId).value="";
				document.getElementById('sesEopMonthmrl'+cCColumnId).value="";
		 	}
		}*/
}
function mrlEopTotal(obj,size,tabID,mnthId,def,col){

	/*Calculating all Eop for the month based on MRL Eop for the month*/
	if(stringHasValue(obj.value)){
		var value=obj.value;
	}
	if(def=="EopYTD"){
		def="Eop";
		visionPlanProdACSize=size;
		var columnId=''+tabID+mnthId+visionPlanProdACSize+'';
		var sesM=document.getElementById('ses'+def+'Monthmrl'+columnId).value;
		var value=replaceingComma(document.getElementById('EopMonthmrl'+columnId).value);
	
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('EopMonthmrl'+columnId).value="";
				$.msgBox({
					title:"Error",
				    content:"Special character is not allowed",
				    type:"error"
				});
				if(Number(sesM)!=0){
					document.getElementById('EopMonthmrl'+columnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if(!validateDecimalInValueTemplateA(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
			document.getElementById('EopMonthmrl'+columnId).value ='';
			document.getElementById('sesEopMonthmrl'+columnId).value ='';
			ComputecalcFormalaTemplateEop(size,tabID);
		 	fnComputeMRLEop(size,tabID,mnthId);
		 	fnComputeYTDEop(size,tabID,mnthId,col);   
			return false;
		}
		
		if(typeof value === undefined || !stringHasValue(value)){
			if(typeof sesM === undefined || !stringHasValue(sesM)){
				return; 
			}else{
				var sesNum = Number(sesM).toFixed(2);
				document.getElementById('EopMonthmrl'+columnId).value = fnAddComma1(sesNum,2);
				return; 
			}	
		}else if(parseFloat(value)==0){
			  document.getElementById('EopMonthmrl'+columnId).value=parseFloat(sesM).toFixed(2);
			  return;
		}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
			return;
		}
		fnSumOfEopMRLYTD(size,tabID,mnthId);
		ComputecalcFormalaTemplateEop(size,tabID);
		fnComputeYTDEop(size,tabID,mnthId,col);  
		if(parseFloat(value)!=0){
			document.getElementById('EopMonthmrl'+columnId).value=fnAddComma1(value,2);
			document.getElementById('sesEopMonthmrl'+columnId).value=value;
		}
		if(parseFloat(value)==0){
			document.getElementById('EopMonthmrl'+columnId).value="";
			document.getElementById('sesEopMonthmrl'+columnId).value="";
		}
	}
	
	if(def=="Eop"){
		visionPlanProdACSize=size;
		var columnId=''+tabID+mnthId+visionPlanProdACSize+'';
		var sesM=document.getElementById('ses'+def+'Monthmrl'+columnId).value;
		var value=replaceingComma(document.getElementById('EopMonthmrl'+columnId).value);
	
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('EopMonthmrl'+columnId).value="";
				$.msgBox({
					title:"Error",
				    content:"Special character is not allowed",
				    type:"error"
				});
				if(Number(sesM)!=0){
					document.getElementById('EopMonthmrl'+columnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if(!validateDecimalInValueTemplateA(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
			document.getElementById('EopMonthmrl'+columnId).value ='';
			document.getElementById('sesEopMonthmrl'+columnId).value ='';
			ComputecalcFormalaTemplateEop(size,tabID);
		 	fnComputeMRLEop(size,tabID,mnthId);
		 	fnComputeYTDEop(size,tabID,mnthId,col);  
			return false;
		}
		if(typeof value === undefined || !stringHasValue(value)){
			if(typeof sesM === undefined || !stringHasValue(sesM)){
				return; 
			}else{
				var sesNum = Number(sesM).toFixed(2);
				document.getElementById('EopMonthmrl'+columnId).value = fnAddComma1(sesNum,2);
				return; 
			}	
		}else if(parseFloat(value)==0){
			  for(var i=0;i<visionPlanProdACSize;i++){
					var cColumn=''+tabID+appendZero(mnthId)+appendZero(i)+'';
					if(document.getElementById('MonthEop'+cColumn)){ 	
						 document.getElementById('MonthEop'+cColumn).value="";
						 document.getElementById('sesMonthEop'+cColumn).value="";
					}
				}
		}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
			return;
		}
		fnSumOfEopMRL(size,tabID,mnthId);
		ComputecalcFormalaTemplateEop(size,tabID);
		fnComputeYTDEop(size,tabID,mnthId,col);  
		if(parseFloat(value)!=0){
			document.getElementById('EopMonthmrl'+columnId).value=fnAddComma1(value,2);
			document.getElementById('sesEopMonthmrl'+columnId).value=value;
		}
		if(parseFloat(value)==0){
			document.getElementById('EopMonthmrl'+columnId).value="";
			document.getElementById('sesEopMonthmrl'+columnId).value="";
		}
	}
	return false;
}

function fnSumOfEopMRLYTD(size,tabID,mnthId){
	var cnt=0;
	var cColumnId=''+tabID+mnthId+visionPlanProdACSize+'';
	var value=document.getElementById('EopMonthmrl'+cColumnId).value;
	var sesM=document.getElementById('sesEopMonthmrl'+cColumnId).value;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('EopMonthmrl'+cColumnId).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('EopMonthmrl'+cColumnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for(var i=0;i<1;i++){
		var cColumn=''+tabID+i+visionPlanProdACSize+'';
		var monthTcnt =document.getElementById('EopMonthmrl'+cColumn).value;
		if (monthTcnt===undefined || !stringHasValue(monthTcnt) || parseFloat(monthTcnt) == 0){
		}else{
			cnt+=1;
		}
	}
	for (var i=0; i<1;i++){
		var columnId=''+tabID+i+visionPlanProdACSize+'';
		if(cnt>=1){
			var existiongValue=document.getElementById('sesEopMonthmrl'+columnId).value;
				existiongValue=existiongValue.replace(/\,/g,''); 
			var oldTotal=document.getElementById('sesEopMonthmrl'+cColumnId).value;
				oldTotal=oldTotal.replace(/\,/g,''); 
			var newTotal=document.getElementById('EopMonthmrl'+cColumnId).value;
				newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
				var calcValue = (existiongValue/oldTotal)*newTotal;
				var monthAvg = document.getElementById('EopMonthmrl'+columnId).value;
				if (monthAvg===undefined || !stringHasValue(monthAvg) || parseFloat(monthAvg) == 0){
				}else{
					if(isNaN(calcValue)==false && parseFloat(calcValue) != 0){
						document.getElementById('EopMonthmrl'+columnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
						fnSumOfEopMRL(size,tabID,i);
						document.getElementById('sesEopMonthmrl'+columnId).value=calcValue;
					}else{
						document.getElementById('EopMonthmrl'+columnId).value="";
						fnSumOfEopMRL(size,tabID,i);
						document.getElementById('sesEopMonthmrl'+columnId).value="";
					}
				}
			}
		}else{
			var value1=value/visionPlanDataACSize;
			if(document.getElementById('EopMonthmrl'+columnId)){
				if(isNaN(value1)==false && parseFloat(value1)!=0){
					document.getElementById('EopMonthmrl'+columnId).value=fnAddComma1(value1.toFixed(2),2);
					document.getElementById('sesEopMonthmrl'+columnId).value=value1;
					fnSumOfEopMRL(size,tabID,i);
				}else{
					document.getElementById('EopMonthmrl'+columnId).value="";
					document.getElementById('sesEopMonthmrl'+columnId).value="";
					fnSumOfEopMRL(size,tabID,i);
				}
			}
		}
	}
}

function fnSumOfEopMRL(size,tabID,mnthId){

	var cnt=0;
	var cColumn=''+tabID+mnthId+visionPlanProdACSize+'';
	var value=document.getElementById('EopMonthmrl'+cColumn).value;
	var sesM=document.getElementById('sesEopMonthmrl'+cColumn).value;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('EopMonthmrl'+cColumn).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('EopMonthmrl'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for (var i=0; i<size;i++){
		var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
		var monthEop =document.getElementById('MonthEop'+cColumnId).value;
		if (monthEop===undefined || !stringHasValue(monthEop) || parseFloat(monthEop) == 0){
		}else{
			cnt=1;
			break;
		}
	}
	if(cnt>=1 && !stringHasValue(value)){
		document.getElementById('EopMonthmrl'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		return false;
	}
	value=value.replace(/\,/g,''); 
    var sizeExistsVal=0;
	$("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
	  .each(function(i) {
		  var datacalctype=$(this).attr('data-calctype');
		  var datacalcformula=$(this).attr('data-calcformala');
		  if(datacalctype=="L"){
			  sizeExistsVal += 1;
		}
	});
	var value1 = (value/sizeExistsVal);
	for (var i=0; i<size;i++){
		var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
		if(cnt==1){
			var existiongValue=document.getElementById('sesMonthEop'+cColumnId).value;
				existiongValue=existiongValue.replace(/\,/g,''); 
			var oldTotal=document.getElementById('sesEopMonthmrl'+cColumn).value;
				oldTotal=oldTotal.replace(/\,/g,''); 
			var newTotal=document.getElementById('EopMonthmrl'+cColumn).value;
				newTotal=newTotal.replace(/\,/g,''); 
				
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
				var calcValue = (existiongValue/oldTotal)*newTotal;
				var monthEop = document.getElementById('MonthEop'+cColumnId).value;
				if (monthEop===undefined || !stringHasValue(monthEop) || parseFloat(monthEop) == 0){
				}else{
					 if(isNaN(calcValue)==false && calcValue != 0){
						document.getElementById('MonthEop'+cColumnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
						document.getElementById('sesMonthEop'+cColumnId).value=calcValue;
					 }else{
						document.getElementById('MonthEop'+cColumnId).value="";
						document.getElementById('sesMonthEop'+cColumnId).value="";
					 }
				}
			}
		}else{
			if(isNaN(value1)==false && parseFloat(value1)!=0){
				document.getElementById('MonthEop'+cColumnId).value=fnAddComma1(value1.toFixed(2),2);
				document.getElementById('sesMonthEop'+cColumnId).value=value1;
			}else{
				document.getElementById('MonthEop'+cColumnId).value="";
				document.getElementById('sesMonthEop'+cColumnId).value="";
			}
		}	
	}
	if(isNaN(value)==false && parseFloat(value)!=0){
		document.getElementById('EopMonthmrl'+cColumn).value=fnAddComma1(Number(value).toFixed(2),2);
		document.getElementById('sesEopMonthmrl'+cColumn).value=value;
	}else{
		document.getElementById('EopMonthmrl'+cColumn).value="";
		document.getElementById('sesEopMonthmrl'+cColumn).value="";
	}
}
function fnSumOfEopYTD(size,tabID,mnthId,Id){

	var cnt=0;
	var cColumn=''+tabID+appendZero(mnthId)+appendZero(Id)+'';
	var value=document.getElementById('MonthEop'+cColumn).value;
	var sesM=document.getElementById('sesMonthEop'+cColumn).value;
	var checkExistVal=0;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthEop'+cColumn).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('MonthEop'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(Id)+'';
			var MonthEop =document.getElementById('MonthEop'+cColumnId).value;
		if (MonthEop===undefined || !stringHasValue(MonthEop) || parseFloat(MonthEop) == 0){
		}else{
			cnt=1;
			checkExistVal=checkExistVal+1;
		}
	}
	if(cnt>=1 && !stringHasValue(value)){
		document.getElementById('MonthEop'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		return false;
	}	
	    var sizeExistsVal=visionPlanProdACSize-checkExistVal;
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(Id)+'';
			if(cnt==1){
				var existiongValue=document.getElementById('sesMonthEop'+cColumnId).value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthEop'+cColumn).value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthEop'+cColumn).value;
					newTotal=newTotal.replace(/\,/g,'');
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
					var MonthEop = document.getElementById('MonthEop'+cColumnId).value;
					if (MonthEop===undefined || !stringHasValue(MonthEop) || parseFloat(MonthEop) == 0){
					}else{
						if(isNaN(calcValue)==false && parseFloat(calcValue) != 0){
										
							document.getElementById('MonthEop'+cColumnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthEop'+cColumnId).value=calcValue;
						 }else{
							document.getElementById('MonthEop'+cColumnId).value="";
							document.getElementById('sesMonthEop'+cColumnId).value="";
						 }
					}
				}
			}
		}
		if(isNaN(value)==false && parseFloat(value)!=0){
			document.getElementById('MonthEop'+cColumn).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesMonthEop'+cColumn).value=value;
		}else{
			document.getElementById('MonthEop'+cColumn).value="";
			document.getElementById('sesMonthEop'+cColumn).value="";
		}
}
/*****************************************************************************************************************/
 
/********************************************** Compute Average **************************************************/
function fnAverageCalc(tabID,obj,col,size,mnthId,rowDef){
	var actualValue=obj.value;
	
	var columnId=''+tabID+appendZero(mnthId)+appendZero(col)+'';
	var sesM=document.getElementById('sesMonthAverage'+columnId).value;
	var value=replaceingComma(document.getElementById('MonthAverage'+columnId).value);
	if(!fnValidateTempA(tabID,'MonthAverage',value,col,mnthId)){
		ComputeavgcalcFormalaTemplate1(size,tabID);
		setTimeout(poolCaculations(size,tabID),1);
		interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,col);
		fnComputeMRLAvgPool(size,tabID,mnthId); 
		return false;
	}
	if(!validateDecimalInValueTemplateA(actualValue,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
		document.getElementById('MonthAverage'+columnId).value ='';
		document.getElementById('sesMonthAverage'+columnId).value ='';
		ComputeavgcalcFormalaTemplate1(size,tabID);
		setTimeout(poolCaculations(size,tabID),1);
		interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,col);
		fnComputeMRLAvgPool(size,tabID,mnthId); 
		return false;
	}
	if(actualValue.indexOf('>')>=0 && actualValue.indexOf('%')>=0 && actualValue.indexOf('-')>=0){
		actualValue = actualValue.replace(">","");
		actualValue = actualValue.replace("%","");
		actualValue = actualValue.replace("-","");
		avgCellValueAscByPercent(tabID,col,actualValue,size,mnthId,"-");
	}else if(actualValue.indexOf('>')>=0 && actualValue.indexOf('%')>=0){
		actualValue = actualValue.replace(">","");
		actualValue = actualValue.replace("%","");
		avgCellValueAscByPercent(tabID,col,actualValue,size,mnthId,"+");
	}else if(actualValue.indexOf('<')>=0 && actualValue.indexOf('%')>=0 && actualValue.indexOf('-')>=0){
		actualValue = actualValue.replace("<","");
		actualValue = actualValue.replace("%","");
		actualValue = actualValue.replace("-","");
		avgCellValueDescByPercent(tabID,col,actualValue,size,mnthId,"-");
	}else if(actualValue.indexOf('<')>=0 && actualValue.indexOf('%')>=0){
		actualValue = actualValue.replace("<","");
		actualValue = actualValue.replace("%","");
		avgCellValueDescByPercent(tabID,col,actualValue,size,mnthId,"+");
	}else if(actualValue.indexOf('>')>=0){
		actualValue = actualValue.replace(">","");
		avgCopyCellValueAsc(tabID,col,actualValue,size,mnthId);
	}else if(actualValue.indexOf('<')>=0){
		actualValue = actualValue.replace("<","");
		avgCopyCellValueDesc(tabID,col,actualValue,size,mnthId);
	}else if((typeof value === undefined || !stringHasValue(value)) && rowDef!="MRL" && rowDef!="AvgYTD"){
		if(typeof sesM === undefined || !stringHasValue(sesM)){
			return; 
		}else{
			document.getElementById('MonthAverage'+columnId).value = "";
			document.getElementById('sesMonthAverage'+columnId).value = "";
			ComputeavgcalcFormalaTemplate1(size,tabID);
			setTimeout(poolCaculations(size,tabID),1);
			interestRateCaculations(size,tabID);
			spreadCaculations(size,tabID);
			fnComputeYTDAvgTotal(size,tabID,col);
			fnComputeMRLAvgPool(size,tabID,mnthId); 
			return; 
		}	
		return false;
	}else if(parseFloat(value)==0 && rowDef!="MRL" && rowDef!="AvgYTD"){
		document.getElementById('MonthAverage'+columnId).value="";
		document.getElementById('sesMonthAverage'+columnId).value="";
		if(mnthId==visionPlanDataACSize){
		 for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(col)+'';
			document.getElementById('MonthAverage'+cColumnId).value="";
			document.getElementById('sesMonthAverage'+cColumnId).value="";
		 }
		}
		ComputeavgcalcFormalaTemplate1(size,tabID);
		setTimeout(poolCaculations(size,tabID),1);
		interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,col);
		fnComputeMRLAvgPool(size,tabID,mnthId); 
		return false;
	}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
		return;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="AvgYTD"){
		if(mnthId==visionPlanDataACSize){
		}else{
			document.getElementById('MonthAverage'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesMonthAverage'+columnId).value=value;
		}
	}
	if(mnthId==visionPlanDataACSize){
		var cnt=0;
		for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(col)+'';
			var monthAvg = document.getElementById('MonthAverage'+cColumnId).value;
			if (monthAvg===undefined || !stringHasValue(monthAvg) || parseFloat(monthAvg) == 0){
			}else{
				cnt=1;
				break;
			}
		}
		if(cnt>=1){
			fnSumOfEopAvgYTD(size,tabID,mnthId,col);
			ComputeavgcalcFormalaTemplate1(size,tabID);
			setTimeout(poolCaculations(size,tabID),1);
			interestRateCaculations(size,tabID);
			spreadCaculations(size,tabID);
			fnComputeYTDAvgTotal(size,tabID,col);
			fnComputeMRLAvg(size,tabID,mnthId);
			fnComputeMRLPool(size,tabID,mnthId);
			return false;
		}else{
			document.getElementById('MonthAverage'+columnId).value="";
			document.getElementById('sesMonthAverage'+columnId).value="";
		}
		return false;
	}else if(stringHasValue(document.getElementById('MonthAverage'+columnId).value)){
		ComputeavgcalcFormalaTemplate1(size,tabID);
		setTimeout(poolCaculations(size,tabID),1);
		interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,col);
		fnComputeMRLAvgPool(size,tabID,mnthId); 
 		return false;
	}
}
function avgCopyCellValueAsc(tabID,column,value,size,mnthId){
	for(var col = mnthId; col<=size;col++){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
		    if(document.getElementById('MonthAverage'+columnId)){
				if (isNaN(value)==false && stringHasValue(value)){
					document.getElementById('MonthAverage'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
					document.getElementById('sesMonthAverage'+columnId).value=value;
		   	    }else{
					document.getElementById('MonthAverage'+columnId).value="";
					document.getElementById('sesMonthAverage'+columnId).value="";
			    }
		    }
    }
}
function avgCopyCellValueDesc(tabID,column,value,size,mnthId){
	for(var col = mnthId; col >= 0; col--){ 
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
		    if(document.getElementById('MonthAverage'+columnId)){
				if (isNaN(value)==false && stringHasValue(value)){
					document.getElementById('MonthAverage'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
					document.getElementById('sesMonthAverage'+columnId).vaue=value;
		   	    }else{
					document.getElementById('MonthAverage'+columnId).value="";
					document.getElementById('sesMonthAverage'+columnId).value="";
			    }
		    }
    }
}
function avgCellValueAscByPercent(tabID,column,value,size,mnthId,operation){
	var value1 = 0.00;
	for(var col = mnthId; col<=size;col++){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	 	 var calVal = 0.00;
		if ((document.getElementById('MonthAverage'+columnId).value==0) || (document.getElementById('MonthAverage'+columnId).value===undefined) || (document.getElementById('MonthAverage'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthAverage'+columnId).value))){
		}else{
			 var sesVal = document.getElementById('sesMonthAverage'+columnId).value;
			 if(!stringHasValue(sesVal)){
			 	document.getElementById('MonthAverage'+columnId).value="";
				document.getElementById('sesMonthAverage'+columnId).value="";
				return;
			 }
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
			calVal = setPrecision(calVal);
			if(document.getElementById('MonthAverage'+columnId)){
				if (isNaN(calVal)==false && stringHasValue(calVal)){
					document.getElementById('MonthAverage'+columnId).value=fnAddComma1(Number(calVal).toFixed(2),2);
					document.getElementById('sesMonthAverage'+columnId).value=calVal;
				}else{
					document.getElementById('MonthAverage'+columnId).value="";
					document.getElementById('sesMonthAverage'+columnId).value="";
				}
			}
		}
 	}
}
function avgCellValueDescByPercent(tabID,column,value,size,mnthId,operation){
	var value1 = 0.00;
	  for (var col = mnthId+1; --col>=0;){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
		var calVal = 0.00;
		if ((document.getElementById('MonthAverage'+columnId).value==0) || (document.getElementById('MonthAverage'+columnId).value===undefined) || (document.getElementById('MonthAverage'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthAverage'+columnId).value))){
		}else{
			var sesVal = document.getElementById('sesMonthAverage'+columnId).value;
			if(!stringHasValue(sesVal)){
			 	document.getElementById('MonthAverage'+columnId).value="";
				document.getElementById('sesMonthAverage'+columnId).value="";
				return;
			 }
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			    if(document.getElementById('MonthAverage'+columnId)){
					if (isNaN(calVal)==false && stringHasValue(calVal)){
						document.getElementById('MonthAverage'+columnId).value=fnAddComma1(Number(calVal).toFixed(2),2);
						document.getElementById('sesMonthAverage'+columnId).value=calVal;
					}else{
						document.getElementById('MonthAverage'+columnId).value="";
						document.getElementById('sesMonthAverage'+columnId).value="";
					}
			    }
		}
	}
} 
function ComputeavgcalcFormalaTemplate1(size,tabID){
	for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=visionPlanProdACSize;
		for(var i=1;i<=rowSize;i++){
			if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				var colTab="#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td";
			}else{
			    var colTab="#tab"+tabID+" > #gridtableID > tbody > tr:nth-child("+i+") > td";
			}
			var datacalctype=$(colTab).attr('data-calctype');
			var datacalcformula=$(colTab).attr('data-calcformala');
			var productRowId=$(colTab).attr('id');
			var datarownum=$(colTab).attr('data-rownum');
		
		    if(datacalctype=="C" && stringHasValue(datacalcformula)){
				var arry = datacalcformula.split(",");
					var tot=0;
					for(var k=0;k<arry.length;k++){
						var v=arry[k].trim();
						var col=v-1;
						var columnId=''+tabID+appendZero(L)+appendZero(col)+'';
						if(document.getElementById('sesMonthAverage'+columnId)){
							var Inval=document.getElementById('sesMonthAverage'+columnId).value;
							if(parseFloat(Inval)!=0 && stringHasValue(Inval)){
								Inval=Inval.replace(/\,/g,''); 
								Inval =parseFloat(Inval);
									if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
										tot += Inval;
									} 
							}
						}
					 }
					var pRowId=productRowId.split("mrlProductType");
					var cColumnId=''+tabID+appendZero(L)+appendZero(pRowId[1])+'';
					    if(document.getElementById('MonthAverage'+cColumnId)){
						    if(tot!="0"){
								document.getElementById('MonthAverage'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
								document.getElementById('sesMonthEop'+cColumnId).value=tot;
						    }else{
								document.getElementById('MonthAverage'+cColumnId).value="";
								document.getElementById('sesMonthEop'+cColumnId).value="";
							}  
						}
			}
		}
	}
}
function interestRateCaculations(size,tabID){

	 for(var i=0;i<visionPlanProdACSize;i++){
		 if($("#mrlProductType"+i+"").length > 0){
		  	var datarownum=i;
		 	var noOfDaysInYear=$("#mrlProductType"+datarownum+"").attr('data-daysinyear');
			var mrlType=$("#mrlProductType"+i+"").attr('data-mrltype');
		 	var noOfDaysForMonth=0;
		 	var interstRate = 0.00;
		 	for(var L=0;L<visionPlanDataACSize+1;L++){
			 	if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").length>0){
					$("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").each(function(i){
						var noOfmnth=$(this).attr('data-noOfmnth');
						if(noOfmnth == L){
							 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
						}
					});
				}else{
					  $("#tab"+tabID+" > .display > thead > tr > th").each(function(i){
							var noOfmnth=$(this).attr('data-noOfmnth');
							if(noOfmnth == L){
								 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
							}
						});
				}
				
			 	var avg="";
			 	var pnl="";
				var poolRate=0.00;
				var spread = 0.00;
		 		var columnId=''+tabID+appendZero(L)+appendZero(datarownum)+'';
			 	if(document.getElementById('MonthAverage'+columnId)){	
		    		avg= document.getElementById('MonthAverage'+columnId).value;
		    		avg= replaceingComma(avg);
			 	}
				var columnId=''+tabID+appendZero(L)+appendZero(datarownum)+'';
			 	var monthPL=document.getElementById('MonthPL'+columnId).value;
			 	if(document.getElementById('MonthPL'+columnId)){	
					pnl=document.getElementById('MonthPL'+columnId).value;
		    		pnl= replaceingComma(pnl);
			 	}
				if(document.getElementById('MonthPoolRate'+columnId)){
					poolRate= document.getElementById('MonthPoolRate'+columnId).value;
					poolRate= replaceingComma(poolRate);
				}
			
				if(isNaN(avg)){
					avg = 0;
				} 
				if(isNaN(pnl)){
					pnl = 0;
				}
				if(isNaN(poolRate)){
					poolRate = 0;
				}
			 	if(stringHasValue(pnl) && stringHasValue(avg)){
					interstRate =((pnl/avg)*noOfDaysInYear/noOfDaysForMonth)*100;
					if(interstRate.toString().indexOf('-')==0){
						interstRate = Number((interstRate.toString()).replace('-',''));
					}
					
					document.getElementById('MonthcustRate'+columnId).value=(isNaN(interstRate) || interstRate ==0) ? "":fnAddComma1(interstRate.toFixed(2));
					document.getElementById('sesMonthcustRate'+columnId).value=(isNaN(interstRate) || interstRate ==0) ? "":interstRate;
					
					if(stringHasValue(avg) && stringHasValue(interstRate) && stringHasValue(poolRate)){
						if(mrlType=="10"){
							spread =Number(interstRate)-Number(poolRate);
						}else{
							spread =Number(poolRate)-Number(interstRate);
						}
						if(document.getElementById('Monthspread'+columnId)){
							if(isValidNumber(spread)){
								document.getElementById('Monthspread'+columnId).value=fnAddComma1(spread.toFixed(2));
								document.getElementById('sesMonthspread'+columnId).value=spread;
							}else{
								document.getElementById('Monthspread'+columnId).value="";
								document.getElementById('sesMonthspread'+columnId).value="";
							}
						}
					}else{
						if(document.getElementById('Monthspread'+columnId)){
							document.getElementById('Monthspread'+columnId).value="";
							document.getElementById('sesMonthspread'+columnId).value="";
						}
					}
			    	
		    	}else if (!stringHasValue(pnl) || !stringHasValue(avg)){
		    		if(document.getElementById('MonthcustRate'+columnId))
		    			document.getElementById('MonthcustRate'+columnId).value="";
					if(document.getElementById('sesMonthcustRate'+columnId))
						document.getElementById('sesMonthcustRate'+columnId).value="";
					if(document.getElementById('Monthspread'+columnId))
						document.getElementById('Monthspread'+columnId).value="";
					if(document.getElementById('sesMonthspread'+columnId))
						document.getElementById('sesMonthspread'+columnId).value="";
				}
			}
		 }
	} 
}
function interestRateCaculations1(size,tabID){
	 var rowSize=visionPlanProdACSize;
	 for(var i=0;i<rowSize;i++){
		 if($("#mrlProductType"+i+"").length > 0){
		  	var datarownum=i;
		 	var noOfDaysInYear=$("#mrlProductType"+datarownum+"").attr('data-daysinyear');
		 	var noOfDaysForMonth=0;
		 	var interstRate = 0.00;
		 	for(var L=0;L<visionPlanDataACSize+1;L++){
			 	if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").length>0){
					$("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").each(function(i){
						var noOfmnth=$(this).attr('data-noOfmnth');
						if(noOfmnth == L){
							 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
						}
					});
				}else{
					  $("#tab"+tabID+" > .display > thead > tr > th").each(function(i){
							var noOfmnth=$(this).attr('data-noOfmnth');
							if(noOfmnth == L){
								 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
							}
						});
				}
			 	var avg="";
			 	var pnl="";
		 		var columnId=''+tabID+appendZero(L)+appendZero(datarownum)+'';
			 	if(document.getElementById('MonthAverage'+columnId)){	
		    		var monthAverage=document.getElementById('MonthAverage'+columnId).value;
		    		if(parseFloat(monthAverage) == 0){
		    			document.getElementById('MonthAverage'+columnId).value="";
		    		}
				 	    avg= document.getElementById('MonthAverage'+columnId).value;
				 		avg= replaceingComma(avg);
			 	}
			 	if(document.getElementById('MonthPL'+columnId)){	
					var monthPL=document.getElementById('MonthPL'+columnId).value;
		    		if(parseFloat(monthPL) == 0){
		    			document.getElementById('MonthPL'+columnId).value="";
		    		}
	    			    pnl= monthPL;
				 		pnl= replaceingComma(pnl);
			 	}
			 	if(stringHasValue(pnl) && stringHasValue(avg)){
					interstRate =((pnl/avg)*noOfDaysInYear/noOfDaysForMonth)*100;
					if(interstRate.toString().indexOf('-')==0){
						interstRate = Number((interstRate.toString()).replace('-',''));
						interstRate = setPrecision(interstRate);
					}
					document.getElementById('MonthcustRate'+columnId).value=(isNaN(interstRate) || interstRate ==0) ? "":fnAddComma1(interstRate.toString());
					document.getElementById('sesMonthcustRate'+columnId).value=(isNaN(interstRate) || interstRate ==0) ? "":interstRate;
			    	
		    	}else if (!stringHasValue(pnl) || !stringHasValue(avg)){
					document.getElementById('MonthcustRate'+columnId).value="";
					document.getElementById('sesMonthcustRate'+columnId).value="";
				}
			}
		 }
	} 
}
	
function poolCaculations(size,tabID){

	var poolRate = 0.00;
	 for(var i=0;i<visionPlanProdACSize;i++){
		 if($("#mrlProductType"+i+"").length > 0){
		  	var datarownum=i;
		 	var noOfDaysInYear=$("#mrlProductType"+i+"").attr('data-daysinyear');
		 	var noOfDaysForMonth=0;
		 	for(var L=0;L<visionPlanDataACSize;L++){

		 		if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").length>0){
				    $("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").each(function(i){
			 			var noOfmnth=$(this).attr('data-noOfmnth');
			 			if(noOfmnth == L){
			 				 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
			 			}
			 		});
			 	}else{
			 		  $("#tab"+tabID+" > .display > thead > tr > th").each(function(i){
				 			var noOfmnth=$(this).attr('data-noOfmnth');
				 			if(noOfmnth == L){
				 				 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
				 			}
				 		});
			 	}
		 		var avg="";
			 	var pool="";
		 		var columnId=''+tabID+appendZero(L)+appendZero(datarownum)+'';
			 	
			 	if(document.getElementById('MonthAverage'+columnId)){	
				 	    avg= document.getElementById('MonthAverage'+columnId).value;
				 		avg= replaceingComma(avg);
			 	}
			 	if(isValidNumber(avg)){
			 		var poolRate=0;
					 	if(document.getElementById('sesMonthPoolRate'+columnId)){
					 		poolRate= document.getElementById('sesMonthPoolRate'+columnId).value;
				 			if(!stringHasValue(poolRate)){
				 				poolRate=0;
				 			}
				 	}
		    		var poolAmount = 0.00;
		    		poolAmount =((poolRate/100)*avg*(noOfDaysForMonth/noOfDaysInYear));
		    		var sesPoolAmmount = 0.00;
		    		sesPoolAmmount=poolAmount;
		    		poolAmount.toFixed(2);
		    		poolAmount = setPrecision(poolAmount);
				  	if(document.getElementById('MonthPool'+columnId)){	
			    		document.getElementById('MonthPool'+columnId).value=isNaN(poolAmount) ? "":fnAddComma1(poolAmount.toString());
			    		if(document.getElementById('MonthPool'+columnId).value =="0.00"){
		    				document.getElementById('MonthPool'+columnId).value="";
		    			}
		    			document.getElementById('sesMonthPool'+columnId).value=sesPoolAmmount;
				 	}
				 	if(document.getElementById('MonthAverage'+columnId)){	
			    		document.getElementById('MonthAverage'+columnId).value=isNaN(avg) ? "":fnAddComma1(avg);
			    		if(document.getElementById('MonthAverage'+columnId).value =="0.00"){
		    				document.getElementById('MonthAverage'+columnId).val="";
		    			}
					} 
	    		}else{
					document.getElementById('MonthPool'+columnId).value="";
					document.getElementById('sesMonthPool'+columnId).value="";
				}
			}
		}
	} 
}
function spreadCaculations(size,tabID){
	
}
function spreadCaculations1(size,tabID){
	var spread = 0.00;
	var custRate= 0.00;
	var poolRate=0.00;
	var rowSize=visionPlanProdACSize;
	 for(var i=0;i<visionPlanProdACSize;i++){
	 if($("#mrlProductType"+i+"").length > 0){
		 var datarownum=i;
		 var noOfDaysInYear=$("#mrlProductType"+i+"").attr('data-daysinyear');
		 var mrlType=$("#mrlProductType"+i+"").attr('data-mrltype');
		 var noOfDaysForMonth=0;
		for(var L=0;L<visionPlanDataACSize;L++){
			if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").length>0){
				$("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").each(function(i){
					var noOfmnth=$(this).attr('data-noOfmnth');
					if(noOfmnth == L){
						 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
					}
				});
			}else{
			    $("#tab"+tabID+" > .display > thead > tr > th").each(function(i){
					var noOfmnth=$(this).attr('data-noOfmnth');
					if(noOfmnth == L){
						 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
					}
				});
			}
			var columnId=''+tabID+appendZero(L)+appendZero(datarownum)+'';
				if(document.getElementById('MonthcustRate'+columnId)){
					custRate= document.getElementById('MonthcustRate'+columnId).value;
					custRate= replaceingComma(custRate);
				}	

				if(document.getElementById('MonthPoolRate'+columnId)){
					 poolRate= document.getElementById('MonthPoolRate'+columnId).value;
					 poolRate= replaceingComma(poolRate);
				}
				if(parseFloat(custRate)==0){
					custRate=  "";
				}
				if(parseFloat(poolRate)==0){
					poolRate= "";
				} 
				if(document.getElementById('MonthAverage'+columnId)){
					var avg=document.getElementById('MonthAverage'+columnId).value;
					if(stringHasValue(avg) && stringHasValue(custRate) && stringHasValue(poolRate)){
						if(mrlType=="10"){
							spread =Number(custRate)-Number(poolRate);
						}else{
							spread =Number(poolRate)-Number(custRate);
						}
						if(document.getElementById('Monthspread'+columnId)){
							if(isValidNumber(spread)){
								document.getElementById('Monthspread'+columnId).value=fnAddComma1(spread.toString());
								document.getElementById('sesMonthspread'+columnId).value=spread;
							}else{
								document.getElementById('Monthspread'+columnId).value="";
								document.getElementById('sesMonthspread'+columnId).value="";
							}
						}
					}else{
						document.getElementById('Monthspread'+columnId).value="";
						document.getElementById('sesMonthspread'+columnId).value="";
					}
			 	}
			}
		}
	}
} 
function mrlAvgTotal(obj,size,tabID,mnthId,def,col){

	if(stringHasValue(obj.value)){
		var value=obj.value;
	}
	/*Calculating all TranCnt for the month based on MRL TranCnt for the month*/	
	if(def=="AvgYTD"){
		def="Avg";
		visionPlanProdACSize=size;
		var columnId=''+tabID+mnthId+visionPlanProdACSize+'';
		var sesM=document.getElementById('ses'+def+'Monthmrl'+columnId).value;
		var value=replaceingComma(document.getElementById('AvgMonthmrl'+columnId).value);
		
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('AvgMonthmrl'+columnId).value="";
			$.msgBox({
				title:"Error",
				content:"Special character is not allowed",
				type:"error"
			});
			if(Number(sesM)!=0){
				document.getElementById('AvgMonthmrl'+columnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if(!validateDecimalInValueTemplateA(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
			document.getElementById('AvgMonthmrl'+columnId).value ='';
			document.getElementById('sesAvgMonthmrl'+columnId).value ='';
			ComputeavgcalcFormalaTemplate1(size,tabID);
			setTimeout(poolCaculations(size,tabID),1);
			interestRateCaculations(size,tabID);
			spreadCaculations(size,tabID);
			fnComputeYTDAvgTotal(size,tabID,col);
			fnComputeMRLAvgPool(size,tabID,mnthId);  
			return false;
		}
		if(typeof value === undefined || !stringHasValue(value)){
			if(typeof sesM === undefined || !stringHasValue(sesM)){
				return; 
			}else{
				var sesNum = Number(sesM).toFixed(2);
				document.getElementById('AvgMonthmrl'+columnId).value = fnAddComma1(sesNum,2);
				return; 
			}	
		}else if(parseFloat(value)==0){
			for(var i=0;i<visionPlanDataACSize;i++){
				var cColumn=''+tabID+i+visionPlanProdACSize+'';
				if(document.getElementById('AvgMonthmrl'+cColumn)){ 	
					document.getElementById('AvgMonthmrl'+cColumn).value="";
					document.getElementById('sesAvgMonthmrl'+cColumn).value="";
				}
			}
		}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
			return;
		}
		fnSumOfEopMRLAvg(size,tabID,mnthId);
		setTimeout(poolCaculations(size,tabID),1);
	    interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
	    ComputeavgcalcFormalaTemplate1(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,'');
		fnComputeMRLPool(size,tabID,'');
		fnComputeMRLAvg(size,tabID,'');
		if(parseFloat(value)!=0){
			document.getElementById('AvgMonthmrl'+columnId).value=fnAddComma1(value,2);
			document.getElementById('sesAvgMonthmrl'+columnId).value=value;
		}else if(parseFloat(value)==0){
			document.getElementById('AvgMonthmrl'+columnId).value="";
			document.getElementById('sesAvgMonthmrl'+columnId).value="";
		}
		return false;
	}
	
	/*Calculating all Avg for the month based on MRL Avg for the month*/	
	if(def=="Avg"){
		visionPlanProdACSize=size;
		var columnId=''+tabID+mnthId+visionPlanProdACSize+'';
		var sesM=document.getElementById('ses'+def+'Monthmrl'+columnId).value;
		var value=replaceingComma(document.getElementById('AvgMonthmrl'+columnId).value);
		
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('AvgMonthmrl'+columnId).value="";
			$.msgBox({
				title:"Error",
				content:"Special character is not allowed",
				type:"error"
			});
			if(Number(sesM)!=0){
				document.getElementById('AvgMonthmrl'+columnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if(!validateDecimalInValueTemplateA(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
			document.getElementById('AvgMonthmrl'+columnId).value ='';
			document.getElementById('sesAvgMonthmrl'+columnId).value ='';
			ComputeavgcalcFormalaTemplate1(size,tabID);
			setTimeout(poolCaculations(size,tabID),1);
			interestRateCaculations(size,tabID);
			spreadCaculations(size,tabID);
			fnComputeYTDAvgTotal(size,tabID,col);
			fnComputeMRLAvgPool(size,tabID,mnthId);  
			return false;
		}
		if(typeof value === undefined || !stringHasValue(value)){
			if(typeof sesM === undefined || !stringHasValue(sesM)){
				return; 
			}else{
				var sesNum = Number(sesM).toFixed(2);
				document.getElementById('AvgMonthmrl'+columnId).value = fnAddComma1(sesNum,2);
				return; 
			}	
		}else if(parseFloat(value)==0){
			for(var i=0;i<visionPlanProdACSize;i++){
				var cColumn=''+tabID+appendZero(mnthId)+appendZero(i)+'';
				if(document.getElementById('MonthAverage'+cColumn)){ 	
					document.getElementById('MonthAverage'+cColumn).value="";
					document.getElementById('sesMonthAverage'+cColumn).value="";
				}
			}
		}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
			return;
		}
		fnSumOfEopAvg(size,tabID,mnthId);
		setTimeout(poolCaculations(size,tabID),1);
	    interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
	    ComputeavgcalcFormalaTemplate1(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,'');
		fnComputeMRLPool(size,tabID,'');
		fnComputeMRLAvg(size,tabID,'');
		if(parseFloat(value)!=0){
			document.getElementById('AvgMonthmrl'+columnId).value=fnAddComma1(value,2);
			document.getElementById('sesAvgMonthmrl'+columnId).value=value;
		}else if(parseFloat(value)==0){
			document.getElementById('AvgMonthmrl'+columnId).value="";
		}
		return false;
	}
}
function fnSumOfEopMRLAvg(size,tabID,mnthId){
	var cnt=0;
	var cColumnId=''+tabID+mnthId+visionPlanProdACSize+'';
	var value=document.getElementById('AvgMonthmrl'+cColumnId).value;
	var sesM=document.getElementById('sesAvgMonthmrl'+cColumnId).value;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('AvgMonthmrl'+cColumnId).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('AvgMonthmrl'+cColumnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for(var i=0;i<visionPlanDataACSize;i++){
		var cColumn=''+tabID+i+visionPlanProdACSize+'';
		var monthTcnt =document.getElementById('AvgMonthmrl'+cColumn).value;
		if (monthTcnt===undefined || !stringHasValue(monthTcnt) || parseFloat(monthTcnt) == 0){
		}else{
			cnt+=1;
		}
	}
	for (var i=0; i<visionPlanDataACSize;i++){
		var columnId=''+tabID+i+visionPlanProdACSize+'';
		if(cnt>=1){
			var existiongValue=document.getElementById('sesAvgMonthmrl'+columnId).value;
				existiongValue=existiongValue.replace(/\,/g,''); 
			var oldTotal=document.getElementById('sesAvgMonthmrl'+cColumnId).value;
				oldTotal=oldTotal.replace(/\,/g,''); 
			var newTotal=document.getElementById('AvgMonthmrl'+cColumnId).value;
				newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
				var calcValue = (existiongValue/oldTotal)*newTotal;
				var monthAvg = document.getElementById('AvgMonthmrl'+columnId).value;
				if (monthAvg===undefined || !stringHasValue(monthAvg) || parseFloat(monthAvg) == 0){
				}else{
					if(isNaN(calcValue)==false && parseFloat(calcValue) != 0){
						document.getElementById('AvgMonthmrl'+columnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
						fnSumOfEopAvg(size,tabID,i);
						document.getElementById('sesAvgMonthmrl'+columnId).value=calcValue;
					}else{
						document.getElementById('AvgMonthmrl'+columnId).value="";
						fnSumOfEopAvg(size,tabID,i);
						document.getElementById('sesAvgMonthmrl'+columnId).value="";
					}
				}
			}
		}else{
			var value1=value/visionPlanDataACSize;
			if(document.getElementById('AvgMonthmrl'+columnId)){
				if(isNaN(value1)==false && parseFloat(value1)!=0){
					document.getElementById('AvgMonthmrl'+columnId).value=fnAddComma1(value1.toFixed(2),2);
					document.getElementById('sesAvgMonthmrl'+columnId).value=value1;
					fnSumOfEopAvg(size,tabID,i);
				}else{
					document.getElementById('AvgMonthmrl'+columnId).value="";
					document.getElementById('sesAvgMonthmrl'+columnId).value="";
					fnSumOfEopAvg(size,tabID,i);
				}
			}
		}
	}
}
function fnSumOfEopAvg(size,tabID,mnthId){

	var cnt=0;
	var cColumn=''+tabID+mnthId+visionPlanProdACSize+'';
	var value=document.getElementById('AvgMonthmrl'+cColumn).value;
	var sesM=document.getElementById('sesAvgMonthmrl'+cColumn).value;
	var columnId=''+tabID+mnthId+visionPlanProdACSize+'';

	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('AvgMonthmrl'+cColumn).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('AvgMonthmrl'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for (var i=0; i<size;i++){
		var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
		var monthEop =document.getElementById('MonthAverage'+cColumnId).value;
		if (monthEop===undefined || !stringHasValue(monthEop) || parseFloat(monthEop) == 0){
		}else{
			cnt=1;
			break;
		}
	}
	/*if(cnt>=1 && !stringHasValue(value)){
		document.getElementById('AvgMonthmrl'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		return false;
	}*/
	value=value.replace(/\,/g,''); 
	var sizeExistsVal=0;
	    $("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
	    .each(function(i) {
		  var datacalctype=$(this).attr('data-calctype');
		  var datacalcformula=$(this).attr('data-calcformala');
		    if(datacalctype=="L"){
				sizeExistsVal += 1;
			 }
	    });
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
			if(cnt==1){
				var existiongValue=document.getElementById('sesMonthAverage'+cColumnId).value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesAvgMonthmrl'+columnId).value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('AvgMonthmrl'+columnId).value;
					newTotal=newTotal.replace(/\,/g,''); 
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
					var monthAvg = document.getElementById('MonthAverage'+cColumnId).value;
					if (monthAvg===undefined || !stringHasValue(monthAvg) || parseFloat(monthAvg) == 0){
					}else{
						if(isNaN(calcValue)==false && calcValue != 0){
							document.getElementById('MonthAverage'+cColumnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthAverage'+cColumnId).value=calcValue;
						}else{
							document.getElementById('MonthAverage'+cColumnId).value="";
							document.getElementById('sesMonthAverage'+cColumnId).value="";
						}
					}
				}else{
					document.getElementById('MonthAverage'+cColumnId).value="";
					document.getElementById('sesMonthAverage'+cColumnId).value="";
				}
			}else{
				 if(isNaN(value1)==false && parseFloat(value1)!=0){
					document.getElementById('MonthAverage'+cColumnId).value=fnAddComma1(value1.toFixed(2),2);
					document.getElementById('sesMonthAverage'+cColumnId).value=value1;
				 }else{
					document.getElementById('MonthAverage'+cColumnId).value="";
					document.getElementById('sesMonthAverage'+cColumnId).value="";
				 }
			}	
		}
		if(isNaN(value)==false && parseFloat(value)!=0){
			document.getElementById('AvgMonthmrl'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesAvgMonthmrl'+columnId).value=value;
		}else{
			document.getElementById('AvgMonthmrl'+columnId).value="";
			document.getElementById('sesAvgMonthmrl'+columnId).value="";
		}
}

function fnComputeYTDAvgTotal(size,tabID,checkRownum){
	var rowSize=visionPlanProdACSize+1;
		for(var i=1;i<rowSize;i++){
			var avgTotal=0;
			var eopTotal = 0.00;
			var pnlTotal = 0.00;
			var poolTotal = 0.00;
			var tcountTotal = 0.00;
			var tvolumeTotal = 0.00;
			var custRateTotal = 0.00;
			var poolRateTotal = 0.00;
			var spreadTotal = 0.00;
			var countOfMonths = 0;
			var sumOfMths=0;
			var noOfDaysInYear=0;
			var poolRate = 0.00;
	   	    var sizeExistsAvgVal=0
	   		if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
		   	   var datarownum=$("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
		 	}else{
		 		var datarownum=$("#tab"+tabID+" > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
		 	}
			
			/*Compute YTD Average*/		 
		 	for(var L=0;L<visionPlanDataACSize;L++){
			 	var columnId=''+tabID+appendZero(L)+appendZero(datarownum)+'';
		   	    if(document.getElementById('sesMonthAverage'+columnId)){
		   			var Inval=document.getElementById('sesMonthAverage'+columnId).value;
					 if(stringHasValue(Inval) && Inval!="0"){
			  			 Inval=Inval.replace(/\,/g,''); 
			  			 Inval =parseFloat(Inval);
					  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
					  			 avgTotal += Inval;
					  		} 
				     }
			   }
		   	  if(document.getElementById('sesMonthPool'+columnId)){
			   		 var Inval=document.getElementById('MonthPool'+columnId).value;
					 if(stringHasValue(Inval) && Inval!="0"){
			  			 Inval=Inval.replace(/\,/g,''); 
			  			 Inval =parseFloat(Inval);
					  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
					  			 poolTotal += Inval;
					  		} 
				     }
			   }
		   	  if(document.getElementById('sesMonthPL'+columnId)){
			   		 var Inval=document.getElementById('sesMonthPL'+columnId).value;
					 if(stringHasValue(Inval) && Inval!="0"){
			  			 Inval=Inval.replace(/\,/g,''); 
			  			 Inval =parseFloat(Inval);
					  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
					  			document.getElementById('MonthPL'+columnId).value =fnAddComma1(Inval,2);
					  			 pnlTotal += Inval;
						  			 
					  		} 
				     }
			   }
		     	noOfDaysInYear=$("#mrlProductType"+datarownum+"").attr('data-daysinyear');
			   	if(document.getElementById('MonthAverage'+columnId)){
			   		 var avg=document.getElementById('MonthAverage'+columnId).value;
			   	     if(stringHasValue(avg)){
		   	   			var LVal=L+parseInt(3);
			   	   			if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th:nth-child("+LVal+")").length>0){
			   	   				var mVal= $("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th:nth-child("+LVal+")").attr('data-noOfDaysInMnth');
						 	}else{
			   	   				var mVal= $("#tab"+tabID+" > .display > thead > tr > th:nth-child("+LVal+")").attr('data-noOfDaysInMnth');
						 	}
		   	   				if(isNaN(mVal)==false){
		   	   			 	 	sumOfMths += Number(mVal);
		   	   			 	 }
	   	   			 }
 	   			 }

				if ((document.getElementById('MonthAverage'+columnId).value==0) || (document.getElementById('MonthAverage'+columnId).value===undefined) || (document.getElementById('MonthAverage'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthAverage'+columnId).value))){
				}else{
					var excnt=1;
					sizeExistsAvgVal +=excnt;
				}
		 	}
	 	  	var cColumnId=''+tabID+appendZero(visionPlanDataACSize)+appendZero(datarownum)+'';

		 	poolTotal = (isNaN(poolTotal) || poolTotal == 0.00) ? "" : fnAddComma1(poolTotal.toString());
		 	
		 	if(document.getElementById('MonthPool'+cColumnId)){
				document.getElementById('MonthPool'+cColumnId).value =poolTotal;
	    		if(document.getElementById('MonthPool'+cColumnId).value =="0.00"){
	   				document.getElementById('MonthPool'+cColumnId).value ="";
	   			}
		 	}
		 	if(document.getElementById('sesMonthPool'+cColumnId))
		 		document.getElementById('sesMonthPool'+cColumnId).value = poolTotal;

			pnlTotal = (isNaN(pnlTotal) || pnlTotal == 0.00) ? "" : fnAddComma1(pnlTotal.toString());
			if(document.getElementById('MonthPL'+cColumnId)){
				document.getElementById('MonthPL'+cColumnId).value =pnlTotal;
	
				if(document.getElementById('MonthPL'+cColumnId).value =="0.00"){
					document.getElementById('MonthPL'+cColumnId).value ="";
				}
			}
			if(document.getElementById('sesMonthPL'+cColumnId))
				document.getElementById('sesMonthPL'+cColumnId).value = pnlTotal;

		    if(stringHasValue(avgTotal)){
				 avgTotal =avgTotal/sizeExistsAvgVal;
				if(document.getElementById('MonthAverage'+cColumnId)){
					if(parseFloat(avgTotal)!=0 && isNaN(avgTotal)==false){
						if (isFinite(avgTotal)){
							 document.getElementById('MonthAverage'+cColumnId).value=fnAddComma1(avgTotal.toFixed(2),2);
							 document.getElementById('sesMonthAverage'+cColumnId).value=avgTotal;
						}
					 }else{
						 document.getElementById('MonthAverage'+cColumnId).value="";
						 document.getElementById('sesMonthAverage'+cColumnId).value="";
					 }
				 }
			 }
			    if(document.getElementById('MonthAverage'+cColumnId)){
					var avg=document.getElementById('MonthAverage'+cColumnId).value;
					if(avg!=""){
						var avgYtd = replaceingComma(document.getElementById('MonthAverage'+cColumnId).value);
						var poolYtd = replaceingComma(document.getElementById('MonthPool'+cColumnId).value);
						var plYtd = replaceingComma(document.getElementById('MonthPL'+cColumnId).value);

					   	if(avgYtd && avgYtd.indexOf("-") == 0){
							poolRate = ((Number(poolYtd)/Number(avgYtd))*(noOfDaysInYear/sumOfMths));
							poolRate = poolRate*100;
							poolRate = setPrecision(poolRate);
							document.getElementById('MonthPoolRate'+cColumnId).value = fnAddComma1(poolRate.toString());
						}else{
							poolRate = (Number(poolYtd)/Number(avgYtd))*(noOfDaysInYear/sumOfMths);
							poolRate = poolRate*100;
							poolRate = setPrecision(poolRate);
							document.getElementById('MonthPoolRate'+cColumnId).value = fnAddComma1(poolRate.toString());
						}
						
						var interstRate =((Number(plYtd)/Number(avgYtd))*noOfDaysInYear/sumOfMths)*100;
						document.getElementById('MonthcustRate'+cColumnId).value = (isNaN(interstRate) || interstRate == 0.00) ? "" : fnAddComma1(interstRate.toString());
						var sprad = 0;
							if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+L+") > td").length>0){
						   	   var datamrltype=$("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+L+") > td").attr('data-mrltype');
						 	}else{
						 		var datamrltype=$("#tab"+tabID+" > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-mrltype');
						 	}

						if(datamrltype == "10") sprad = interstRate -  poolRate
						else sprad = poolRate - interstRate;
						
						if(document.getElementById('Monthspread'+cColumnId)){
							document.getElementById('Monthspread'+cColumnId).value = (isNaN(sprad) || sprad == 0.00) ? "" : fnAddComma1(sprad.toString());
						}
					}else{
						if(document.getElementById('MonthPoolRate'+cColumnId)){
							document.getElementById('MonthPoolRate'+cColumnId).value = "";
							document.getElementById('sesMonthPoolRate'+cColumnId).value = "";
						}
						if(document.getElementById('Monthspread'+cColumnId)){
							document.getElementById('Monthspread'+cColumnId).value = "";
							document.getElementById('sesMonthspread'+cColumnId).value = "";
						}
					}
				 } 	 	 
			}
}

function fnComputeMRLAvgPool(size,tabID,mnthId){
	  var rowSize = size+parseInt(2);
	for(var j=0;j<visionPlanDataACSize+1;j++){
	    var tot=0;
	    var totPool=0;
		for(var i=0;i<=visionPlanProdACSize;i++){
			var cColumnId=''+tabID+appendZero(j)+appendZero(i)+'';
			if(document.getElementById('MonthAverage'+cColumnId)){ 	
				if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					if(document.getElementById('sesMonthAverage'+cColumnId)){
						var Inval=document.getElementById('sesMonthAverage'+cColumnId).value;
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
			if(document.getElementById('MonthPool'+cColumnId)){ 	
				if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					if(document.getElementById('sesMonthPool'+cColumnId)){
						var Inval=document.getElementById('sesMonthPool'+cColumnId).value;
						if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			totPool += Inval;
						  		}
					  		}
						}
					}
				} 
			} 
			var columnId=''+tabID+j+visionPlanProdACSize+'';
			if(document.getElementById('AvgMonthmrl'+columnId)){
				 if(tot!="0"){
					 document.getElementById('AvgMonthmrl'+columnId).value=fnAddComma1(tot.toFixed(2),2);
					 document.getElementById('sesAvgMonthmrl'+columnId).value=tot;
				 }else{
					 document.getElementById('AvgMonthmrl'+columnId).value="";
					 document.getElementById('sesAvgMonthmrl'+columnId).value="";
			 	 }
			}
			if(document.getElementById('PoolMonthmrl'+columnId)){ 	
				 if(totPool!="0"){
					 document.getElementById('PoolMonthmrl'+columnId).value=fnAddComma1(totPool.toFixed(2),2);
					 document.getElementById('sesPoolMonthmrl'+columnId).value=totPool;
				 }else{
					 document.getElementById('PoolMonthmrl'+columnId).value="";
					 document.getElementById('sesPoolMonthmrl'+columnId).value="";
			 	 }
			}
	}
}
function fnComputeMRLPool(size,tabID,mnthId){
	 var rowSize = size+parseInt(2);
	  for(var j=0;j<visionPlanDataACSize+1;j++){
	    var tot=0;
			for(var i=0;i<=visionPlanProdACSize;i++){
				var columnId=''+tabID+appendZero(j)+appendZero(i)+'';
				if(document.getElementById('MonthPool'+columnId)){ 	
					if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
						var Inval=document.getElementById('sesMonthPool'+columnId).value;	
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
			var cColumnId=''+tabID+j+visionPlanProdACSize+'';
			if(document.getElementById('PoolMonthmrl'+cColumnId)){ 	
				if(tot!="0"){
			   		document.getElementById('PoolMonthmrl'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
			 		document.getElementById('sesPoolMonthmrl'+cColumnId).value=tot;
				}else{
				   	document.getElementById('PoolMonthmrl'+cColumnId).value="";
				 	document.getElementById('sesPoolMonthmrl'+cColumnId).value="";
			 	}
			}
	  }
}
function fnComputeMRLAvg(size,tabID,mnthId){
	 var rowSize = size+parseInt(2);
	  for(var j=0;j<visionPlanDataACSize+1;j++){
	    var tot=0;
			for(var i=0;i<=visionPlanProdACSize;i++){
				var columnId=''+tabID+appendZero(j)+appendZero(i)+'';
				if(document.getElementById('MonthAverage'+columnId)){ 	
					if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
						var Inval=document.getElementById('MonthAverage'+columnId).value;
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
			var cColumnId=''+tabID+j+visionPlanProdACSize+'';
			if(document.getElementById('AvgMonthmrl'+cColumnId)){
				 if(parseFloat(tot)!=0){
			   		 document.getElementById('AvgMonthmrl'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
			 		 document.getElementById('sesAvgMonthmrl'+cColumnId).value=tot;
				 }else{
				   	 document.getElementById('AvgMonthmrl'+cColumnId).value="";
				 	 document.getElementById('sesAvgMonthmrl'+cColumnId).value="";
			 	 }
			}
	  }
}
function fnSumOfEopAvgYTD(size,tabID,mnthId,Id){

	var cnt=0;
	var cColumn=''+tabID+appendZero(mnthId)+appendZero(Id)+'';
	var value=document.getElementById('MonthAverage'+cColumn).value;
	var sesM=document.getElementById('sesMonthAverage'+cColumn).value;
	var checkExistVal=0;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthAverage'+cColumn).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('MonthAverage'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(Id)+'';
			var MonthAverage =document.getElementById('MonthAverage'+cColumnId).value;
		if (MonthAverage===undefined || !stringHasValue(MonthAverage) || parseFloat(MonthAverage) == 0){
		}else{
			cnt=1;
			checkExistVal=checkExistVal+1;
		}
	}
	if(cnt>=1 && !stringHasValue(value)){
		document.getElementById('MonthAverage'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		return false;
	}	
	    var sizeExistsVal=visionPlanProdACSize-checkExistVal;
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(Id)+'';
			if(cnt==1){
				var existiongValue=document.getElementById('sesMonthAverage'+cColumnId).value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthAverage'+cColumn).value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthAverage'+cColumn).value;
					newTotal=newTotal.replace(/\,/g,'');
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
					var MonthAverage = document.getElementById('MonthAverage'+cColumnId).value;
					if (MonthAverage===undefined || !stringHasValue(MonthAverage) || parseFloat(MonthAverage) == 0){
					}else{
						if(isNaN(calcValue)==false && parseFloat(calcValue) != 0){
										
							document.getElementById('MonthAverage'+cColumnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthAverage'+cColumnId).value=calcValue;
						 }else{
							document.getElementById('MonthAverage'+cColumnId).value="";
							document.getElementById('sesMonthAverage'+cColumnId).value="";
						 }
					}
				}
			}
		}
		if(isNaN(value)==false && parseFloat(value)!=0){
			document.getElementById('MonthAverage'+cColumn).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesMonthAverage'+cColumn).value=value;
		}else{
			document.getElementById('MonthAverage'+cColumn).value="";
			document.getElementById('sesMonthAverage'+cColumn).value="";
		}
}

/**********************************************************************************************/

/********************************************** Compute PNL **********************************/

function fnPAndLCalc(tabID,obj,col,size,mnthId,rowDef){
	var actualValue=obj.value;
	var columnId=''+tabID+appendZero(mnthId)+appendZero(col)+'';
	var sesM=document.getElementById('sesMonthPL'+columnId).value;
	var value=replaceingComma(document.getElementById('MonthPL'+columnId).value);
	if(!fnValidateTempA(tabID,'MonthPL',value,col,mnthId)){
		ComputepnlcalcFormalaTemplate1(size,tabID);
		fnComputeYTDpnl(size,tabID,mnthId,col);
		setTimeout(poolCaculations(size,tabID),1);
		interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,col);
		fnComputeMRLPL(size,tabID,mnthId,col);
		return false; 
	}
	if(!validateDecimalInValueTemplateA(actualValue,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
		document.getElementById('MonthPL'+columnId).value ='';
		document.getElementById('sesMonthPL'+columnId).value ='';
		ComputepnlcalcFormalaTemplate1(size,tabID);
		fnComputeYTDpnl(size,tabID,mnthId,col);
		setTimeout(poolCaculations(size,tabID),1);
		interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,col);
		fnComputeMRLPL(size,tabID,mnthId,col);
		return false;
	}
	if(actualValue.indexOf('>')>=0 && actualValue.indexOf('%')>=0 && actualValue.indexOf('-')>=0){
		actualValue = actualValue.replace(">","");
		actualValue = actualValue.replace("%","");
		actualValue = actualValue.replace("-","");
		pnlCellValueAscByPercent(tabID,col,actualValue,size,mnthId,"-");
	}else if(actualValue.indexOf('>')>=0 && actualValue.indexOf('%')>=0){
		actualValue = actualValue.replace(">","");
		actualValue = actualValue.replace("%","");
		pnlCellValueAscByPercent(tabID,col,actualValue,size,mnthId,"+");
	}else if(actualValue.indexOf('<')>=0 && actualValue.indexOf('%')>=0 && actualValue.indexOf('-')>=0){
		actualValue = actualValue.replace("<","");
		actualValue = actualValue.replace("%","");
		actualValue = actualValue.replace("-","");
		pnlCellValueDescByPercent(tabID,col,actualValue,size,mnthId,"-");
	}else if(actualValue.indexOf('<')>=0 && actualValue.indexOf('%')>=0){
		actualValue = actualValue.replace("<","");
		actualValue = actualValue.replace("%","");
		pnlCellValueDescByPercent(tabID,col,actualValue,size,mnthId,"+");
	}else if(actualValue.indexOf('>')>=0){
		actualValue = actualValue.replace(">","");
		pnlCopyCellValueAsc(tabID,col,actualValue,size,mnthId);
	}else if(actualValue.indexOf('<')>=0){
		actualValue = actualValue.replace("<","");
		pnlCopyCellValueDesc(tabID,col,actualValue,size,mnthId);
	}else if((typeof value === undefined || !stringHasValue(value)) && rowDef!="MRL" && rowDef!="PnlYTD"){
		if(typeof sesM === undefined || !stringHasValue(sesM)){
			return; 
		}else{
			document.getElementById('MonthPL'+columnId).value = "";
			document.getElementById('sesMonthPL'+columnId).value = "";
			ComputepnlcalcFormalaTemplate1(size,tabID);
			fnComputeYTDpnl(size,tabID,mnthId,col);
			setTimeout(poolCaculations(size,tabID),1);
			interestRateCaculations(size,tabID);
			spreadCaculations(size,tabID);
			fnComputeYTDAvgTotal(size,tabID,col);
			fnComputeMRLPL(size,tabID,mnthId,col); 
			return; 
		}	
		return false;
	}else if(parseFloat(value)==0 && rowDef!="MRL" && rowDef!="PnlYTD"){
		document.getElementById('MonthPL'+columnId).value="";
		document.getElementById('sesMonthPL'+columnId).value="";
		if(mnthId==visionPlanDataACSize){
		 for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(col)+'';
			document.getElementById('MonthPL'+cColumnId).value="";
			document.getElementById('sesMonthPL'+cColumnId).value="";
		 }
		}
		ComputepnlcalcFormalaTemplate1(size,tabID);
		fnComputeYTDpnl(size,tabID,mnthId,col);
		setTimeout(poolCaculations(size,tabID),1);
	 	interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,col);
		fnComputeMRLPL(size,tabID,mnthId,col); 
		return false;
	}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
		return;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="PnlYTD"){
		if(mnthId==visionPlanDataACSize){
		}else{
			document.getElementById('MonthPL'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesMonthPL'+columnId).value=value;
		}
	}
	if(mnthId==visionPlanDataACSize){
		 var cnt=0;
		 for (var i=0; i<size;i++){
				var cColumnId=''+tabID+appendZero(i)+appendZero(col)+'';
				var monthPL = document.getElementById('MonthPL'+cColumnId).value;
			if (monthPL===undefined || !stringHasValue(monthPL) || parseFloat(monthPL) == 0){
			}else{
				cnt=1;
			}
		}
		if(cnt>=1){
			fnSumOfEopPnLYTD(size,tabID,mnthId,col);
			ComputepnlcalcFormalaTemplate1(size,tabID);
			setTimeout(poolCaculations(size,tabID),1);
			interestRateCaculations(size,tabID);
			spreadCaculations(size,tabID);
			fnComputeYTDAvgTotal(size,tabID,col);
			fnComputeMRLPL(size,tabID,mnthId,col);
			return false;
		}else{
			document.getElementById('MonthPL'+columnId).value='';
			document.getElementById('sesMonthPL'+columnId).value='';
		}
		return false;
	}else if(stringHasValue(document.getElementById('MonthPL'+columnId).value)){
		ComputepnlcalcFormalaTemplate1(size,tabID);
		fnComputeYTDpnl(size,tabID,mnthId,col);
		setTimeout(poolCaculations(size,tabID),1);
		interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,col);
		fnComputeMRLPL(size,tabID,mnthId,col); 
		return false;
	}
}
function pnlCopyCellValueAsc(tabID,column,value,size,mnthId){
	for(var col = mnthId; col<=size;col++){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	    var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if(document.getElementById('MonthPL'+columnId)){
				if (isNaN(value)==false && stringHasValue(value)){
					document.getElementById('MonthPL'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
					document.getElementById('sesMonthPL'+columnId).value=value;
		   	   }else{
					document.getElementById('MonthPL'+columnId).value="";
					document.getElementById('sesMonthPL'+columnId).value="";
			   }
		   }
    }
}
function pnlCopyCellValueDesc(tabID,column,value,size,mnthId){
	 for(var col = mnthId; col >= 0; col--){ 
		 var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	     var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		    if(document.getElementById('MonthPL'+columnId)){
				if (isNaN(value)==false && stringHasValue(value)){
					document.getElementById('MonthPL'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
					document.getElementById('sesMonthPL'+columnId).value=value;
		   	    }else{
					document.getElementById('MonthPL'+columnId).value="";
					document.getElementById('sesMonthPL'+columnId).value="";
			    }
		    }
    }
}
function pnlCellValueAscByPercent(tabID,column,value,size,mnthId,operation){
	var value1 = 0.00;
	for(var col = mnthId; col<=size;col++){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	 	 var calVal = 0.00;
		 if ((document.getElementById('MonthPL'+columnId).value==0) || (document.getElementById('MonthPL'+columnId).value===undefined) || (document.getElementById('MonthPL'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthPL'+columnId).value))){
		 }else{
			 var sesVal = document.getElementById('sesMonthPL'+columnId).value;
			 if(!stringHasValue(sesVal)){
			 	document.getElementById('MonthPL'+columnId).value="";
				document.getElementById('sesMonthPL'+columnId).value="";
				return;
			 }
				value1 = (Number(sesVal)*Number(value))/100;
				if(operation == "+")
					calVal=  Number(sesVal) + value1;
				else
					calVal=  Number(sesVal) - value1;
					calVal = setPrecision(calVal);
				    if(document.getElementById('MonthPL'+columnId)){
						if (isNaN(calVal)==false && stringHasValue(calVal)){
							document.getElementById('MonthPL'+columnId).value=fnAddComma1(Number(calVal).toFixed(2),2);
							document.getElementById('sesMonthPL'+columnId).value=calVal;
						}else{
							document.getElementById('MonthPL'+columnId).value="";
							document.getElementById('sesMonthPL'+columnId).value="";
						}
				    }
		}
 	}
}
function pnlCellValueDescByPercent(tabID,column,value,size,mnthId,operation){
	var value1 = 0.00;
	  for (var col = mnthId+1; --col>=0;){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
		var calVal = 0.00;
		if ((document.getElementById('MonthPL'+columnId).value==0) || (document.getElementById('MonthPL'+columnId).value===undefined) || (document.getElementById('MonthPL'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthPL'+columnId).value))){
		}else{
			var sesVal = document.getElementById('sesMonthPL'+columnId).value;
			if(!stringHasValue(sesVal)){
			 	document.getElementById('MonthPL'+columnId).value="";
				document.getElementById('sesMonthPL'+columnId).value="";
				return;
			 }
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			    if(document.getElementById('MonthPL'+columnId)){
					if (isNaN(calVal)==false && stringHasValue(calVal)){
						document.getElementById('MonthPL'+columnId).value=fnAddComma1(Number(calVal).toFixed(2),2);
						document.getElementById('sesMonthPL'+columnId).value=calVal;
					}else{
						document.getElementById('MonthPL'+columnId).value="";
						document.getElementById('sesMonthPL'+columnId).value="";
					}
			    }
		}
	}
} 
function ComputepnlcalcFormalaTemplate1(size,tabID){
	for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=visionPlanProdACSize;
		for(var i=1;i<=rowSize;i++){
			if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				var colTab="#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td";
			}else{
				var colTab="#tab"+tabID+" > #gridtableID > tbody > tr:nth-child("+i+") > td";
			}
		    var datacalctype=$(colTab).attr('data-calctype');
		    var datacalcformula=$(colTab).attr('data-calcformala');
		    var productRowId=$(colTab).attr('id');
		    var datarownum=$(colTab).attr('data-rownum');
			    if(datacalctype=="C" && stringHasValue(datacalcformula)){
					var arry = datacalcformula.split(",");
					var tot=0;
					for(var k=0;k<arry.length;k++){
						var v=arry[k].trim();
						var col=v-1;
						var columnId=''+tabID+appendZero(L)+appendZero(col)+'';
							 var Inval=document.getElementById('sesMonthPL'+columnId).value;
							if(stringHasValue(Inval) && Inval!="0"){
								Inval=Inval.replace(/\,/g,''); 
								Inval =parseFloat(Inval);
								if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
									 tot += Inval;
								} 
							}
						}
					    var pRowId=productRowId.split("mrlProductType");
					    var cColumnId=''+tabID+appendZero(L)+appendZero(pRowId[1])+'';
					    if(document.getElementById('MonthPL'+cColumnId)){
						    if(parseFloat(tot)!=0){
							  document.getElementById('MonthPL'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
							  document.getElementById('sesMonthPL'+cColumnId).value=tot;
						    }else{
							  document.getElementById('MonthPL'+cColumnId).value="";
							  document.getElementById('sesMonthPL'+cColumnId).value="";
						    }  
					  }
				}
		}
	}
}
function fnComputeYTDpnl(size,tabID,mnthId,col){
    var rowSize=visionPlanProdACSize;
	for(var i=0;i<rowSize;i++){
		 var tot=0;
		 var datarownum=i;
		for(var L=0;L<visionPlanDataACSize;L++){
			var columnId=''+tabID+appendZero(L)+appendZero(datarownum)+'';
			    if(document.getElementById('sesMonthPL'+columnId)){
					 var Inval=document.getElementById('sesMonthPL'+columnId).value;
					if(stringHasValue(Inval) && Inval!="0"){
						 Inval=Inval.replace(/\,/g,''); 
						 Inval =parseFloat(Inval);
							if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
								 tot += Inval;
							} 
					}
			    }
			var cColumnId=''+tabID+visionPlanDataACSize+appendZero(datarownum)+'';
			if(document.getElementById('MonthPL'+cColumnId)){
				if(tot!="0" && isNaN(tot)==false){
					document.getElementById('MonthPL'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
					document.getElementById('sesMonthPL'+cColumnId).value=tot;
				}else{
					document.getElementById('MonthPL'+cColumnId).value="";
					document.getElementById('sesMonthPL'+cColumnId).value="";
				} 
			}
		}
    }
}
function fnComputeMRLPL(size,tabID,mnthId,col){
	  var rowSize = size+parseInt(2);
	  for(var j=0;j<visionPlanDataACSize+1;j++){
	    var tot=0;
			for(var i=0;i<=visionPlanProdACSize;i++){
		 		var columnId=''+tabID+appendZero(j)+appendZero(i)+'';
				if(document.getElementById('MonthPL'+columnId)){ 	
					if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
						var Inval=document.getElementById('MonthPL'+columnId).value;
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
			if(document.getElementById('PLMonthmrl'+tabID+j+visionPlanProdACSize+'')){
				 if(tot!="0"){
			   		 document.getElementById('PLMonthmrl'+tabID+j+visionPlanProdACSize+'').value=fnAddComma1(tot.toFixed(2),2);
			 		 document.getElementById('sesPLMonthmrl'+tabID+j+visionPlanProdACSize+'').value=tot;
				 }else{
				   	 document.getElementById('PLMonthmrl'+tabID+j+visionPlanProdACSize+'').value="";
				 	 document.getElementById('sesPLMonthmrl'+tabID+j+visionPlanProdACSize+'').value="";
			 	 }
			}
	  }

		var tot=0;
		 for(var L=0;L<visionPlanProdACSize;L++){
			 var datacalctype=$("#mrlProductType"+L+"").attr('data-calctype');
		   	 var datacalcformula=$("#mrlProductType"+L+"").attr('data-calcformala');
	 		 	if(datacalctype=="L"){
				  var columnId=''+tabID+appendZero(visionPlanDataACSize)+appendZero(L)+'';
				  if(document.getElementById('sesMonthPL'+columnId)){
				 	 var Inval=document.getElementById('sesMonthPL'+columnId).value;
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
		 var cColumnId=''+tabID+appendZero(visionPlanDataACSize)+appendZero(L)+'';
		 if(document.getElementById('PLMonthmrl'+cColumnId)){
			 if(tot!="0"){
				 tot=replaceingComma(tot);
				 document.getElementById('PLMonthmrl'+cColumnId).value=fnAddComma1(tot);
				 document.getElementById('sesPLMonthmrl'+cColumnId).value=tot;
				 
			 }else{
				 document.getElementById('PLMonthmrl'+cColumnId).value="";
				 document.getElementById('sesPLMonthmrl'+cColumnId).value="";
			 }
		 }
}
function mrlPLTotal(obj,size,tabID,mnthId,def,col){

	if(stringHasValue(obj.value)){
		var value=obj.value;
	}
	/*Calculating all P & L for the month based on MRL P & L for the month*/	
	if(def=="PLYTD"){
		def="PL";
		visionPlanProdACSize=size;
		var columnId=''+tabID+mnthId+visionPlanProdACSize+'';
		var sesM=document.getElementById('ses'+def+'Monthmrl'+columnId).value;
		var value=replaceingComma(document.getElementById('PLMonthmrl'+columnId).value);

		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('PLMonthmrl'+columnId).value="";
				$.msgBox({
					title:"Error",
				    content:"Special character is not allowed",
				    type:"error"
				});
				if(Number(sesM)!=0){
					document.getElementById('PLMonthmrl'+columnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if(!validateDecimalInValueTemplateA(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
			document.getElementById('PLMonthmrl'+columnId).value ='';
			document.getElementById('sesPLMonthmrl'+columnId).value ='';
			ComputepnlcalcFormalaTemplate1(size,tabID);
			fnComputeYTDpnl(size,tabID,mnthId,col);
			setTimeout(poolCaculations(size,tabID),1);
			interestRateCaculations(size,tabID);
			spreadCaculations(size,tabID);
			fnComputeYTDAvgTotal(size,tabID,col);
			fnComputeMRLPL(size,tabID,mnthId,col);
			return false;
		}
		if(typeof value === undefined || !stringHasValue(value)){
			if(typeof sesM === undefined || !stringHasValue(sesM)){
				return; 
			}else{
				var sesNum = Number(sesM).toFixed(2);
				document.getElementById('PLMonthmrl'+columnId).value = fnAddComma1(sesNum,2);
				return; 
			}	
		}else if(parseFloat(value)==0){
			for(var i=0;i<visionPlanDataACSize;i++){
				var cColumn=''+tabID+i+visionPlanProdACSize+'';
				if(document.getElementById('PLMonthmrl'+cColumn)){ 	
					document.getElementById('PLMonthmrl'+cColumn).value="";
					document.getElementById('sesPLMonthmrl'+cColumn).value="";
				}
			}
		}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
			return;
		}
		fnSumOfEopMRLPL(size,tabID,mnthId);
		setTimeout(poolCaculations(size,tabID),1);
		interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
		ComputepnlcalcFormalaTemplate1(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,''); 
		fnComputeMRLPL(size,tabID,mnthId,col);
		if(parseFloat(value)!==0){
			document.getElementById('PLMonthmrl'+columnId).value=fnAddComma1(value,2);
			document.getElementById('sesPLMonthmrl'+columnId).value=value;
		}
		if(parseFloat(value)==0){
			document.getElementById('PLMonthmrl'+columnId).value="";
			document.getElementById('sesPLMonthmrl'+columnId).value="";
		}
		return false;
	}
	
	/*Calculating all P & L for the month based on MRL P & L for the month*/	
	if(def=="PL"){
		visionPlanProdACSize=size;
		var columnId=''+tabID+mnthId+visionPlanProdACSize+'';
		var sesM=document.getElementById('ses'+def+'Monthmrl'+columnId).value;
		var value=replaceingComma(document.getElementById('PLMonthmrl'+columnId).value);
	
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('PLMonthmrl'+columnId).value="";
				$.msgBox({
					title:"Error",
				    content:"Special character is not allowed",
				    type:"error"
				});
				if(Number(sesM)!=0){
					document.getElementById('PLMonthmrl'+columnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if(!validateDecimalInValueTemplateA(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
			document.getElementById('PLMonthmrl'+columnId).value ='';
			document.getElementById('sesPLMonthmrl'+columnId).value ='';
			ComputepnlcalcFormalaTemplate1(size,tabID);
			fnComputeYTDpnl(size,tabID,mnthId,col);
			setTimeout(poolCaculations(size,tabID),1);
			interestRateCaculations(size,tabID);
			spreadCaculations(size,tabID);
			fnComputeYTDAvgTotal(size,tabID,col);
			fnComputeMRLPL(size,tabID,mnthId,col);
			return false;
		}
		if(typeof value === undefined || !stringHasValue(value)){
			if(typeof sesM === undefined || !stringHasValue(sesM)){
				return; 
			}else{
				var sesNum = Number(sesM).toFixed(2);
				document.getElementById('PLMonthmrl'+columnId).value = fnAddComma1(sesNum,2);
				return; 
			}	
		}else if(parseFloat(value)==0){
			  for(var i=0;i<visionPlanProdACSize;i++){
					var cColumn=''+tabID+appendZero(mnthId)+appendZero(i)+'';
					if(document.getElementById('MonthPL'+cColumn)){ 	
						 document.getElementById('MonthPL'+cColumn).value="";
						 document.getElementById('MonthPL'+cColumn).value="";
					}
				}
		}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
			return;
		}
		fnSumOfEopPL(size,tabID,mnthId);
		setTimeout(poolCaculations(size,tabID),1);
		interestRateCaculations(size,tabID);
		spreadCaculations(size,tabID);
		ComputepnlcalcFormalaTemplate1(size,tabID);
		fnComputeYTDAvgTotal(size,tabID,''); 
		fnComputeMRLPL(size,tabID,mnthId,col);
		if(parseFloat(value)!==0){
			document.getElementById('PLMonthmrl'+columnId).value=fnAddComma1(value,2);
			document.getElementById('sesPLMonthmrl'+columnId).value=value;
		}
		if(parseFloat(value)==0){
			document.getElementById('PLMonthmrl'+columnId).value="";
			document.getElementById('sesPLMonthmrl'+columnId).value="";
		}
		return false;
	}
}

function fnSumOfEopMRLPL(size,tabID,mnthId){
	var cnt=0;
	var cColumnId=''+tabID+mnthId+visionPlanProdACSize+'';
	var value=document.getElementById('PLMonthmrl'+cColumnId).value;
	var sesM=document.getElementById('sesPLMonthmrl'+cColumnId).value;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('PLMonthmrl'+cColumnId).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('PLMonthmrl'+cColumnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for(var i=0;i<visionPlanDataACSize;i++){
		var cColumn=''+tabID+i+visionPlanProdACSize+'';
		var monthTcnt =document.getElementById('PLMonthmrl'+cColumn).value;
		if (monthTcnt===undefined || !stringHasValue(monthTcnt) || parseFloat(monthTcnt) == 0){
		}else{
			cnt+=1;
		}
	}
	for (var i=0; i<visionPlanDataACSize;i++){
		var columnId=''+tabID+i+visionPlanProdACSize+'';
		if(cnt>=1){
			var existiongValue=document.getElementById('sesPLMonthmrl'+columnId).value;
				existiongValue=existiongValue.replace(/\,/g,''); 
			var oldTotal=document.getElementById('sesPLMonthmrl'+cColumnId).value;
				oldTotal=oldTotal.replace(/\,/g,''); 
			var newTotal=document.getElementById('PLMonthmrl'+cColumnId).value;
				newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
				var calcValue = (existiongValue/oldTotal)*newTotal;
				var monthAvg = document.getElementById('PLMonthmrl'+columnId).value;
				if (monthAvg===undefined || !stringHasValue(monthAvg) || parseFloat(monthAvg) == 0){
				}else{
					if(isNaN(calcValue)==false && parseFloat(calcValue) != 0){
						document.getElementById('PLMonthmrl'+columnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
						fnSumOfEopPL(size,tabID,i);
						document.getElementById('sesPLMonthmrl'+columnId).value=calcValue;
					}else{
						document.getElementById('PLMonthmrl'+columnId).value="";
						fnSumOfEopPL(size,tabID,i);
						document.getElementById('sesPLMonthmrl'+columnId).value="";
					}
				}
			}
		}else{
			var value1=value/visionPlanDataACSize;
			if(document.getElementById('PLMonthmrl'+columnId)){
				if(isNaN(value1)==false && parseFloat(value1)!=0){
					document.getElementById('PLMonthmrl'+columnId).value=fnAddComma1(value1.toFixed(2),2);
					document.getElementById('sesPLMonthmrl'+columnId).value=value1;
					fnSumOfEopPL(size,tabID,i);
				}else{
					document.getElementById('PLMonthmrl'+columnId).value="";
					document.getElementById('sesPLMonthmrl'+columnId).value="";
					fnSumOfEopPL(size,tabID,i);
				}
			}
		}
	}
}
function fnSumOfEopPL(size,tabID,mnthId){

	var cnt=0;
	var cColumn=''+tabID+mnthId+visionPlanProdACSize+'';
	var value=document.getElementById('PLMonthmrl'+cColumn).value;
	var sesM=document.getElementById('sesPLMonthmrl'+cColumn).value;
	var columnId=''+tabID+mnthId+visionPlanProdACSize+'';

	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('PLMonthmrl'+cColumn).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('PLMonthmrl'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}

	for (var i=0; i<size;i++){
		var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
		var monthEop =document.getElementById('MonthPL'+cColumnId).value;
		if (monthEop===undefined || !stringHasValue(monthEop) || parseFloat(monthEop) == 0){
		}else{
			cnt=1;
			break;
		}
	}
	/*if(cnt>=1 && !stringHasValue(value)){
		document.getElementById('PLMonthmrl'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		return false;
	}*/
	
	  value=value.replace(/\,/g,''); 
	  var sizeExistsVal=0;
	    $("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
			.each(function(i) {
			  var datacalctype=$(this).attr('data-calctype');
			  var datacalcformula=$(this).attr('data-calcformala');
			  if(datacalctype=="L"){
				  sizeExistsVal += 1;
			 }
		});
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
			if(cnt==1){
				var existiongValue=document.getElementById('sesMonthPL'+cColumnId).value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesPLMonthmrl'+columnId).value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('PLMonthmrl'+columnId).value;
					newTotal=newTotal.replace(/\,/g,''); 
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
					var monthAvg = document.getElementById('MonthPL'+cColumnId).value;
					if (monthAvg===undefined || !stringHasValue(monthAvg) || parseFloat(monthAvg) == 0){
					}else{
						if(isNaN(calcValue)==false && calcValue != 0){
							document.getElementById('MonthPL'+cColumnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthPL'+cColumnId).value=calcValue;
						}else{
							document.getElementById('MonthPL'+cColumnId).value="";
							document.getElementById('sesMonthPL'+cColumnId).value="";
						}
					}
				}else{
					document.getElementById('MonthPL'+cColumnId).value="";
					document.getElementById('sesMonthPL'+cColumnId).value="";
				}
			}else{
				 if(isNaN(value1)==false && parseFloat(value1)!=0){
					document.getElementById('MonthPL'+cColumnId).value=fnAddComma1(value1.toFixed(2),2);
					document.getElementById('sesMonthPL'+cColumnId).value=value1;
				 }else{
					document.getElementById('MonthPL'+cColumnId).value="";
					document.getElementById('sesMonthPL'+cColumnId).value="";
				 }
			}		
		}
		if(document.getElementById('PLMonthmrl'+columnId)){
			if(isNaN(value)==false && parseFloat(value)!=0){
				document.getElementById('PLMonthmrl'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesPLMonthmrl'+columnId).value=value;
			}else{
				document.getElementById('PLMonthmrl'+columnId).value="";
				document.getElementById('sesPLMonthmrl'+columnId).value="";
			}
		}
}
function fnSumOfEopPnLYTD(size,tabID,mnthId,Id){

	var cnt=0;
	var cColumn=''+tabID+appendZero(mnthId)+appendZero(Id)+'';
	var value=document.getElementById('MonthPL'+cColumn).value;
	var sesM=document.getElementById('sesMonthPL'+cColumn).value;
	var checkExistVal=0;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthPL'+cColumn).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('MonthPL'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(Id)+'';
			var MonthPL =document.getElementById('MonthPL'+cColumnId).value;
		if (MonthPL===undefined || !stringHasValue(MonthPL) || parseFloat(MonthPL) == 0){
		}else{
			cnt=1;
			checkExistVal=checkExistVal+1;
		}
	}
	if(cnt>=1 && !stringHasValue(value)){
		document.getElementById('MonthPL'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		return false;
	}	
	    var sizeExistsVal=visionPlanProdACSize-checkExistVal;
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(Id)+'';
			if(cnt==1){
				var existiongValue=document.getElementById('sesMonthPL'+cColumnId).value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthPL'+cColumn).value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthPL'+cColumn).value;
					newTotal=newTotal.replace(/\,/g,'');
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
					var MonthPL = document.getElementById('MonthPL'+cColumnId).value;
					if (MonthPL===undefined || !stringHasValue(MonthPL) || parseFloat(MonthPL) == 0){
					}else{
						if(isNaN(calcValue)==false && parseFloat(calcValue) != 0){
							document.getElementById('MonthPL'+cColumnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthPL'+cColumnId).value=calcValue;
						 }else{
							document.getElementById('MonthPL'+cColumnId).value="";
							document.getElementById('sesMonthPL'+cColumnId).value="";
						 }
					}
				}
			}
		}
		if(isNaN(value)==false && parseFloat(value)!=0){
			document.getElementById('MonthPL'+cColumn).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesMonthPL'+cColumn).value=value;
		}else{
			document.getElementById('MonthPL'+cColumn).value="";
			document.getElementById('sesMonthPL'+cColumn).value="";
		}
}
/**********************************************************************************************/

/********************************************** Compute Tran Cnt ***************************/

function fnTCountCalc(tabID,obj,col,size,mnthId,rowDef){
	var actualValue=obj.value;

	var columnId=''+tabID+appendZero(mnthId)+appendZero(col)+'';
	var sesM=document.getElementById('sesMonthTranCnt'+columnId).value;
	var value=replaceingComma(document.getElementById('MonthTranCnt'+columnId).value);
	if(!fnValidateTempA(tabID,'MonthTranCnt',value,col,mnthId)){
		ComputetCountcalcFormalaTemplate1(size,tabID);
		fnComputeYTDtCount(size,tabID,mnthId,col);
		fnComputeMRLTranCnt(size,tabID,mnthId);
		return false;
	}
	if(!validateDecimalInValueTemplateA(actualValue,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
		document.getElementById('MonthTranCnt'+columnId).value ='';
		document.getElementById('sesMonthTranCnt'+columnId).value ='';
		ComputetCountcalcFormalaTemplate1(size,tabID);
		fnComputeYTDtCount(size,tabID,mnthId,col);
		fnComputeMRLTranCnt(size,tabID,mnthId);
		return false;
	}
	
	if(actualValue.indexOf('>')>=0 && actualValue.indexOf('%')>=0 && actualValue.indexOf('-')>=0){
		actualValue = actualValue.replace(">","");
		actualValue = actualValue.replace("%","");
		actualValue = actualValue.replace("-","");
		tCountCellValueAscByPercent(tabID,col,actualValue,size,mnthId,"-");
	}else if(actualValue.indexOf('>')>=0 && actualValue.indexOf('%')>=0){
		actualValue = actualValue.replace(">","");
		actualValue = actualValue.replace("%","");
		tCountCellValueAscByPercent(tabID,col,actualValue,size,mnthId,"+");
	}else if(actualValue.indexOf('<')>=0 && actualValue.indexOf('%')>=0 && actualValue.indexOf('-')>=0){
		actualValue = actualValue.replace("<","");
		actualValue = actualValue.replace("%","");
		actualValue = actualValue.replace("-","");
		tCountCellValueDescByPercent(tabID,col,actualValue,size,mnthId,"-");
	}else if(actualValue.indexOf('<')>=0 && actualValue.indexOf('%')>=0){
		actualValue = actualValue.replace("<","");
		actualValue = actualValue.replace("%","");
		tCountCellValueDescByPercent(tabID,col,actualValue,size,mnthId,"+");
	}else if(actualValue.indexOf('>')>=0){
		actualValue = actualValue.replace(">","");
		tCountCopyCellValueAsc(tabID,col,actualValue,size,mnthId);
	}else if(actualValue.indexOf('<')>=0){
		actualValue = actualValue.replace("<","");
		tCountCopyCellValueDesc(tabID,col,actualValue,size,mnthId);
	}else if((typeof value === undefined || !stringHasValue(value)) && rowDef!="MRL" && rowDef!="TCountYTD"){
		if(typeof sesM === undefined || !stringHasValue(sesM)){
			return; 
		}else{
			document.getElementById('MonthTranCnt'+columnId).value = "";
			document.getElementById('sesMonthTranCnt'+columnId).value = "";
			ComputetCountcalcFormalaTemplate1(size,tabID);
			fnComputeYTDtCount(size,tabID,mnthId,col);
			fnComputeMRLTranCnt(size,tabID,mnthId);
			return; 
		}	
		return false;
	}else if(parseFloat(value)==0 && rowDef!="MRL" && rowDef!="TCountYTD"){
		document.getElementById('MonthTranCnt'+columnId).value="";
		document.getElementById('sesMonthTranCnt'+columnId).value="";
		if(mnthId==visionPlanDataACSize){
		 for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(col)+'';
			document.getElementById('MonthTranCnt'+cColumnId).value="";
			document.getElementById('sesMonthTranCnt'+cColumnId).value="";
		 }
		}
		ComputetCountcalcFormalaTemplate1(size,tabID);
		fnComputeYTDtCount(size,tabID,mnthId,col);
		fnComputeMRLTranCnt(size,tabID,mnthId);
		return false;
	}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
		return;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="TCountYTD"){
		if(mnthId==visionPlanDataACSize){
		}else{
			document.getElementById('MonthTranCnt'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesMonthTranCnt'+columnId).value=value;
		}
	}
	if(mnthId==visionPlanDataACSize){
		 var cnt=0;
		 for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(col)+'';
			var MonthTcnt = document.getElementById('MonthTranCnt'+cColumnId).value;
			if (MonthTcnt===undefined || !stringHasValue(MonthTcnt) || parseFloat(MonthTcnt) == 0){
			}else{
				cnt=1;
			}
		}
		if(cnt>=1){
			fnSumOfEopTcntYTD(size,tabID,mnthId,col);
			ComputetCountcalcFormalaTemplate1(size,tabID);
			fnComputeYTDtCount(size,tabID,mnthId,col);
			fnComputeMRLTranCnt(size,tabID,mnthId);
		}else{
			document.getElementById('MonthTranCnt'+columnId).value='';
			document.getElementById('sesMonthTranCnt'+columnId).value='';
		}
		return false;
	}else if(stringHasValue(document.getElementById('MonthTranCnt'+columnId).value)){
		 ComputetCountcalcFormalaTemplate1(size,tabID);
		 fnComputeYTDtCount(size,tabID,mnthId,col);
		 fnComputeMRLTranCnt(size,tabID,mnthId);
		return false;
	}
}

function tCountCopyCellValueAsc(tabID,column,value,size,mnthId){
	for(var col = mnthId; col<=size;col++){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	    var valueCh1=value.toString();
		   if(document.getElementById('MonthTranCnt'+columnId)){
				if (isNaN(value)==false && stringHasValue(value)){
					document.getElementById('MonthTranCnt'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
					document.getElementById('sesMonthTranCnt'+columnId).value=value;
		   	   }else{
					document.getElementById('MonthTranCnt'+columnId).value="";
					document.getElementById('sesMonthTranCnt'+columnId).value="";
			   }
		   }
    }
}
function tCountCopyCellValueDesc(tabID,column,value,size,mnthId){
	 for(var col = mnthId; col >= 0; col--){ 
		 var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	     var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if(document.getElementById('MonthTranCnt'+columnId)){
				if (isNaN(value)==false && stringHasValue(value)){
					document.getElementById('MonthTranCnt'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
					document.getElementById('sesMonthTranCnt'+columnId).value=value;
		   	   }else{
					document.getElementById('MonthTranCnt'+columnId).value="";
					document.getElementById('sesMonthTranCnt'+columnId).value="";
			  }
		   }
    }
}
function tCountCellValueAscByPercent(tabID,column,value,size,mnthId,operation){
	var value1 = 0.00;
	for(var col = mnthId; col<=size;col++){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	 	 var calVal = 0.00;
		 if ((document.getElementById('MonthTranCnt'+columnId).value==0) || (document.getElementById('MonthTranCnt'+columnId).value===undefined) || (document.getElementById('MonthTranCnt'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+columnId).value))){
		 }else{
			 var sesVal = document.getElementById('sesMonthTranCnt'+columnId).value;
			 if(!stringHasValue(sesVal)){
			 	document.getElementById('MonthTranCnt'+columnId).value="";
				document.getElementById('sesMonthTranCnt'+columnId).value="";
				return;
			 }
				value1 = (Number(sesVal)*Number(value))/100;
				if(operation == "+")
					calVal=  Number(sesVal) + value1;
				else
					calVal=  Number(sesVal) - value1;
					calVal = setPrecision(calVal);
				   if(document.getElementById('MonthTranCnt'+columnId)){
						if (isNaN(calVal)==false && stringHasValue(calVal)){
							document.getElementById('MonthTranCnt'+columnId).value=fnAddComma1(Number(calVal).toFixed(2),2);
							document.getElementById('sesMonthTranCnt'+columnId).value=calVal;
						}else{
							document.getElementById('MonthTranCnt'+columnId).value="";
							document.getElementById('sesMonthTranCnt'+columnId).value="";
						}
				   }
		 }
 	 }
}
function tCountCellValueDescByPercent(tabID,column,value,size,mnthId,operation){
	var value1 = 0.00;
	  for (var col = mnthId+1; --col>=0;){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
		var calVal = 0.00;
		if ((document.getElementById('MonthTranCnt'+columnId).value==0) || (document.getElementById('MonthTranCnt'+columnId).value===undefined) || (document.getElementById('MonthTranCnt'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+columnId).value))){
		}else{
			var sesVal = document.getElementById('sesMonthTranCnt'+columnId).value;
			 if(!stringHasValue(sesVal)){
			 	document.getElementById('MonthTranCnt'+columnId).value="";
				document.getElementById('sesMonthTranCnt'+columnId).value="";
				return;
			 }
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			   if(document.getElementById('MonthTranCnt'+columnId)){
					if (isNaN(calVal)==false && stringHasValue(calVal)){
						document.getElementById('MonthTranCnt'+columnId).value=fnAddComma1(Number(calVal).toFixed(2),2);
						document.getElementById('sesMonthTranCnt'+columnId).value=calVal;
					}else{
						document.getElementById('MonthTranCnt'+columnId).value="";
						document.getElementById('sesMonthTranCnt'+columnId).value="";
					}
			   }
		}
	}
} 
function ComputetCountcalcFormalaTemplate1(size,tabID){
	 for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=visionPlanProdACSize;
		 for(var i=1;i<=rowSize;i++){
			 if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
					var colTab="#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td";
				 }else{
					var colTab="#tab"+tabID+" > #gridtableID > tbody > tr:nth-child("+i+") > td";
				 }
				   var datacalctype=$(colTab).attr('data-calctype');
			   	   var datacalcformula=$(colTab).attr('data-calcformala');
			   	   var productRowId=$(colTab).attr('id');
			   	   var datarownum=$(colTab).attr('data-rownum');
				   	   
		   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
	   				var arry = datacalcformula.split(",");
	   				 	   	var tot=0;
		   					 for(var k=0;k<arry.length;k++){
							 	 var v=arry[k].trim();
							 	 var col=v-1;
									 var columnId=''+tabID+appendZero(L)+appendZero(col)+'';
									 if(document.getElementById('sesMonthTranCnt'+columnId)){
										 var Inval=document.getElementById('sesMonthTranCnt'+columnId).value;
										 if(stringHasValue(Inval) && Inval!="0"){
								  			 Inval=Inval.replace(/\,/g,''); 
								  			 Inval =parseFloat(Inval);
										  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
										  			 tot += Inval;
										  		} 
									     }
		   					 		}
			  				    }
		   					 var pRowId=productRowId.split("mrlProductType");
							 var cColumnId=''+tabID+appendZero(L)+appendZero(pRowId[1])+'';
			  				  if(document.getElementById('MonthTranCnt'+cColumnId)){  
					  			 if(parseFloat(tot)!=0){
								   	 document.getElementById('MonthTranCnt'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
								 	 document.getElementById('sesMonthTranCnt'+cColumnId).value=tot;
								 }else{
								   	 document.getElementById('MonthTranCnt'+cColumnId).value="";
								 	 document.getElementById('sesMonthTranCnt'+cColumnId).value="";
							 	 }
			  				  }
			  		 }
		   		 }
	  }
}

function fnComputeYTDtCount(size,tabID,mnthId,col){
	 var rowSize=visionPlanProdACSize;
		for(var i=0;i<rowSize;i++){
			 var tot=0;
		 	 var datarownum=i;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
				 var columnId=''+tabID+appendZero(L)+appendZero(datarownum)+'';
			   	   if(document.getElementById('sesMonthTranCnt'+columnId)){
			   			var Inval=document.getElementById('sesMonthTranCnt'+columnId).value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
									document.getElementById('MonthTranCnt'+columnId).value = fnAddComma1(Inval.toFixed(2),2);
						  			 tot += Inval;
					  		} 
					     }
				   }
		 	 }
			 var cColumnId=''+tabID+visionPlanDataACSize+appendZero(datarownum)+'';
		 	 if(document.getElementById('MonthTranCnt'+cColumnId)){
				if(parseFloat(tot)!=0 && isNaN(tot)==false){
					 document.getElementById('MonthTranCnt'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
					 document.getElementById('sesMonthTranCnt'+cColumnId).value=tot;
				 }else{
					 document.getElementById('MonthTranCnt'+cColumnId).value="";
					 document.getElementById('sesMonthTranCnt'+cColumnId).value="";
				 } 
		 	 }
	  } 
}
function fnComputeMRLTranCnt(size,tabID,mnthId){
	  var rowSize = size+parseInt(2);
	for(var j=0;j<visionPlanDataACSize+1;j++){
		var tot=0;
		for(var i=0;i<=visionPlanProdACSize;i++){
			var cColumnId=''+tabID+appendZero(j)+appendZero(i)+'';
			if(document.getElementById('MonthTranCnt'+cColumnId)){ 	
				if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					var Inval=document.getElementById('sesMonthTranCnt'+cColumnId).value;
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
		var cColumnId=''+tabID+j+visionPlanProdACSize+'';
		if(document.getElementById('TcntMonthmrl'+cColumnId)){
			 if(tot!="0"){
				document.getElementById('TcntMonthmrl'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
				document.getElementById('sesTcntMonthmrl'+cColumnId).value=tot;
			 }else{
				document.getElementById('TcntMonthmrl'+cColumnId).value="";
				document.getElementById('sesTcntMonthmrl'+cColumnId).value="";
			 }
		}
	}
}
function mrlTcntTotal(obj,size,tabID,mnthId,def,col){

	if(stringHasValue(obj.value)){
		var value=obj.value;
	}
	/*Calculating all TranCnt for the month based on MRL TranCnt for the month*/	
	if(def=="TcntYTD"){
		def="Tcnt";
		visionPlanProdACSize=size;
		var columnId=''+tabID+mnthId+visionPlanProdACSize+'';
		var sesM=document.getElementById('ses'+def+'Monthmrl'+columnId).value;
		var value=replaceingComma(document.getElementById('TcntMonthmrl'+columnId).value);
		
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('TcntMonthmrl'+columnId).value="";
			$.msgBox({
				title:"Error",
				content:"Special character is not allowed",
				type:"error"
			});
			if(Number(sesM)!=0){
				document.getElementById('TcntMonthmrl'+columnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if(!validateDecimalInValueTemplateA(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
			document.getElementById('TcntMonthmrl'+columnId).value ='';
			document.getElementById('sesTcntMonthmrl'+columnId).value ='';
			ComputetCountcalcFormalaTemplate1(size,tabID);
			fnComputeYTDtCount(size,tabID,mnthId,col);
			fnComputeMRLTranCnt(size,tabID,mnthId);
			return false;
		}
		if(typeof value === undefined || !stringHasValue(value)){
			if(typeof sesM === undefined || !stringHasValue(sesM)){
				return; 
			}else{
				var sesNum = Number(sesM).toFixed(2);
				document.getElementById('TcntMonthmrl'+columnId).value = fnAddComma1(sesNum,2);
				return; 
			}	
		}else if(parseFloat(value)==0){
			for(var i=0;i<visionPlanDataACSize;i++){
				var cColumn=''+tabID+i+visionPlanProdACSize+'';
				if(document.getElementById('TcntMonthmrl'+cColumn)){ 	
					document.getElementById('TcntMonthmrl'+cColumn).value="";
					document.getElementById('sesTcntMonthmrl'+cColumn).value="";
				}
			}
		}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
			return;
		}
		fnSumOfEopMRLTcnt(size,tabID,mnthId);
		ComputetCountcalcFormalaTemplate1(size,tabID);
		fnComputeYTDtCount(size,tabID,''); 
		fnComputeMRLTranCnt(size,tabID,mnthId,col);
		if(parseFloat(value)!=0){
			document.getElementById('TcntMonthmrl'+columnId).value=fnAddComma1(value,2);
			document.getElementById('sesTcntMonthmrl'+columnId).value=value;
		}else if(parseFloat(value)==0){
			document.getElementById('TcntMonthmrl'+columnId).value="";
			document.getElementById('sesTcntMonthmrl'+columnId).value="";
		}
		return false;
	}
	
	/*Calculating all TranCnt for the month based on MRL TranCnt for the month*/	
	if(def=="Tcnt"){
		visionPlanProdACSize=size;
		var columnId=''+tabID+mnthId+visionPlanProdACSize+'';
		var sesM=document.getElementById('ses'+def+'Monthmrl'+columnId).value;
		var value=replaceingComma(document.getElementById('TcntMonthmrl'+columnId).value);
		
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('TcntMonthmrl'+columnId).value="";
			$.msgBox({
				title:"Error",
				content:"Special character is not allowed",
				type:"error"
			});
			if(Number(sesM)!=0){
				document.getElementById('TcntMonthmrl'+columnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if(!validateDecimalInValueTemplateA(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
			document.getElementById('TcntMonthmrl'+columnId).value ='';
			document.getElementById('sesTcntMonthmrl'+columnId).value ='';
			ComputetCountcalcFormalaTemplate1(size,tabID);
			fnComputeYTDtCount(size,tabID,mnthId,col);
			fnComputeMRLTranCnt(size,tabID,mnthId);
			return false;
		}
		if(typeof value === undefined || !stringHasValue(value)){
			if(typeof sesM === undefined || !stringHasValue(sesM)){
				return; 
			}else{
				var sesNum = Number(sesM).toFixed(2);
				document.getElementById('TcntMonthmrl'+columnId).value = fnAddComma1(sesNum,2);
				return; 
			}	
		}else if(parseFloat(value)==0){
			for(var i=0;i<visionPlanProdACSize;i++){
				var cColumn=''+tabID+appendZero(mnthId)+appendZero(i)+'';
				if(document.getElementById('MonthTranCnt'+cColumn)){ 	
					document.getElementById('MonthTranCnt'+cColumn).value="";
					document.getElementById('sesMonthTranCnt'+cColumn).value="";
				}
			}
		}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
			return;
		}
		fnSumOfEopTcnt(size,tabID,mnthId);
		ComputetCountcalcFormalaTemplate1(size,tabID);
		fnComputeYTDtCount(size,tabID,''); 
		fnComputeMRLTranCnt(size,tabID,mnthId,col);
		if(parseFloat(value)!=0){
			document.getElementById('TcntMonthmrl'+columnId).value=fnAddComma1(value,2);
			document.getElementById('sesTcntMonthmrl'+columnId).value=value;
		}else if(parseFloat(value)==0){
			document.getElementById('TcntMonthmrl'+columnId).value="";
			document.getElementById('sesTcntMonthmrl'+columnId).value="";
		}
		return false;
	}
}

function fnSumOfEopMRLTcnt(size,tabID,mnthId){
	var cnt=0;
	var cColumnId=''+tabID+mnthId+visionPlanProdACSize+'';
	var value=document.getElementById('TcntMonthmrl'+cColumnId).value;
	var sesM=document.getElementById('sesTcntMonthmrl'+cColumnId).value;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('TcntMonthmrl'+cColumnId).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('TcntMonthmrl'+cColumnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for(var i=0;i<visionPlanDataACSize;i++){
		var cColumn=''+tabID+i+visionPlanProdACSize+'';
		var monthTcnt =document.getElementById('TcntMonthmrl'+cColumn).value;
		if (monthTcnt===undefined || !stringHasValue(monthTcnt) || parseFloat(monthTcnt) == 0){
		}else{
			cnt+=1;
		}
	}
	for (var i=0; i<visionPlanDataACSize;i++){
		var columnId=''+tabID+i+visionPlanProdACSize+'';
		if(cnt>=1){
			var existiongValue=document.getElementById('sesTcntMonthmrl'+columnId).value;
				existiongValue=existiongValue.replace(/\,/g,''); 
			var oldTotal=document.getElementById('sesTcntMonthmrl'+cColumnId).value;
				oldTotal=oldTotal.replace(/\,/g,''); 
			var newTotal=document.getElementById('TcntMonthmrl'+cColumnId).value;
				newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
				var calcValue = (existiongValue/oldTotal)*newTotal;
				var monthAvg = document.getElementById('TcntMonthmrl'+columnId).value;
				if (monthAvg===undefined || !stringHasValue(monthAvg) || parseFloat(monthAvg) == 0){
				}else{
					if(isNaN(calcValue)==false && parseFloat(calcValue) != 0){
						document.getElementById('TcntMonthmrl'+columnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
						fnSumOfEopTcnt(size,tabID,i);
						document.getElementById('sesTcntMonthmrl'+columnId).value=calcValue;
					}else{
						document.getElementById('TcntMonthmrl'+columnId).value="";
						fnSumOfEopTcnt(size,tabID,i);
						document.getElementById('sesTcntMonthmrl'+columnId).value="";
					}
				}
			}
		}else{
			var value1=value/visionPlanDataACSize;
			if(document.getElementById('TcntMonthmrl'+columnId)){
				if(isNaN(value1)==false && parseFloat(value1)!=0){
					document.getElementById('TcntMonthmrl'+columnId).value=fnAddComma1(value1.toFixed(2),2);
					document.getElementById('sesTcntMonthmrl'+columnId).value=value1;
					fnSumOfEopTcnt(size,tabID,i);
				}else{
					document.getElementById('TcntMonthmrl'+columnId).value="";
					document.getElementById('sesTcntMonthmrl'+columnId).value="";
					fnSumOfEopTcnt(size,tabID,i);
				}
			}
		}
	}
}

function fnSumOfEopTcnt(size,tabID,mnthId){

	var cnt=0;
	var cColumn=''+tabID+mnthId+visionPlanProdACSize+'';
	var value=document.getElementById('TcntMonthmrl'+cColumn).value;
	var sesM=document.getElementById('sesTcntMonthmrl'+cColumn).value;
	var columnId=''+tabID+mnthId+visionPlanProdACSize+'';

	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('TcntMonthmrl'+cColumn).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('TcntMonthmrl'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}

	for (var i=0; i<size;i++){
		var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
		var monthEop =document.getElementById('MonthTranCnt'+cColumnId).value;
		if (monthEop===undefined || !stringHasValue(monthEop) || parseFloat(monthEop) == 0){
		}else{
			cnt=1;
			break;
		}
	}
	/*if(cnt>=1 && !stringHasValue(value)){
		document.getElementById('TcntMonthmrl'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		return false;
	}*/

	value=value.replace(/\,/g,''); 
	var sizeExistsVal=0;
	    $("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
		.each(function(i) {
		  var datacalctype=$(this).attr('data-calctype');
		  var datacalcformula=$(this).attr('data-calcformala');
		    if(datacalctype=="L"){
				sizeExistsVal += 1;
			}
		});
			  
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
			if(cnt==1){
				var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
				var existiongValue=document.getElementById('sesMonthTranCnt'+cColumnId).value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesTcntMonthmrl'+columnId).value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('TcntMonthmrl'+columnId).value;
					newTotal=newTotal.replace(/\,/g,'');
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
					var monthAvg = document.getElementById('MonthTranCnt'+cColumnId).value;
					if (monthAvg===undefined || !stringHasValue(monthAvg) || parseFloat(monthAvg) == 0){
					}else{
						if(isNaN(calcValue)==false && calcValue != 0){
							document.getElementById('MonthTranCnt'+cColumnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthTranCnt'+cColumnId).value=calcValue;
						}else{
							document.getElementById('MonthTranCnt'+cColumnId).value="";
							document.getElementById('sesMonthTranCnt'+cColumnId).value="";
						}
					}
				}else{
					document.getElementById('MonthTranCnt'+cColumnId).value="";
					document.getElementById('sesMonthTranCnt'+cColumnId).value="";
				}
			}else{
				 if(isNaN(value1)==false && parseFloat(value1)!=0){
					document.getElementById('MonthTranCnt'+cColumnId).value=fnAddComma1(value1.toFixed(2),2);
					document.getElementById('sesMonthTranCnt'+cColumnId).value=value1;
				 }else{
					document.getElementById('MonthTranCnt'+cColumnId).value="";
					document.getElementById('sesMonthTranCnt'+cColumnId).value="";
				 }
			}	
		}
		if(document.getElementById('TcntMonthmrl'+columnId)){
			if(isNaN(value)==false && parseFloat(value)!=0){
				document.getElementById('TcntMonthmrl'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesTcntMonthmrl'+columnId).value=value;
			}else{
				document.getElementById('TcntMonthmrl'+columnId).value="";
				document.getElementById('sesTcntMonthmrl'+columnId).value="";
			}
		}
}
function fnSumOfEopTcntYTD(size,tabID,mnthId,Id){

	var cnt=0;
	var cColumn=''+tabID+appendZero(mnthId)+appendZero(Id)+'';
	var value=document.getElementById('MonthTranCnt'+cColumn).value;
	var sesM=document.getElementById('sesMonthTranCnt'+cColumn).value;
	var checkExistVal=0;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthTranCnt'+cColumn).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('MonthTranCnt'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(Id)+'';
			var MonthTranCnt =document.getElementById('MonthTranCnt'+cColumnId).value;
		if (MonthTranCnt===undefined || !stringHasValue(MonthTranCnt) || parseFloat(MonthTranCnt) == 0){
		}else{
			cnt=1;
			checkExistVal=checkExistVal+1;
		}
	}
	if(cnt>=1 && !stringHasValue(value)){
		document.getElementById('MonthTranCnt'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		return false;
	}	
	    var sizeExistsVal=visionPlanProdACSize-checkExistVal;
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(Id)+'';
			if(cnt==1){
				var existiongValue=document.getElementById('sesMonthTranCnt'+cColumnId).value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthTranCnt'+cColumn).value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthTranCnt'+cColumn).value;
					newTotal=newTotal.replace(/\,/g,'');
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
					var MonthTranCnt = document.getElementById('MonthTranCnt'+cColumnId).value;
					if (MonthTranCnt===undefined || !stringHasValue(MonthTranCnt) || parseFloat(MonthTranCnt) == 0){
					}else{
						if(isNaN(calcValue)==false && parseFloat(calcValue) != 0){
										
							document.getElementById('MonthTranCnt'+cColumnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthTranCnt'+cColumnId).value=calcValue;
						 }else{
							document.getElementById('MonthTranCnt'+cColumnId).value="";
							document.getElementById('sesMonthTranCnt'+cColumnId).value="";
						 }
					}
				}
			}
		}
		if(isNaN(value)==false && parseFloat(value)!=0){
			document.getElementById('MonthTranCnt'+cColumn).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesMonthTranCnt'+cColumn).value=value;
		}else{
			document.getElementById('MonthTranCnt'+cColumn).value="";
			document.getElementById('sesMonthTranCnt'+cColumn).value="";
		}
}
/*******************************************************************************************/

/********************************************** Compute Tran Vol ***************************/

function fnTVolumeCalc(tabID,obj,col,size,mnthId,rowDef){
	var actualValue=obj.value;
		
	var columnId=''+tabID+appendZero(mnthId)+appendZero(col)+'';
	var sesM=document.getElementById('sesMonthTranVol'+columnId).value;
	var value=replaceingComma(document.getElementById('MonthTranVol'+columnId).value);
	if(!fnValidateTempA(tabID,'MonthTranVol',value,col,mnthId)){
		ComputetVolumecalcFormalaTemplate1(size,tabID,mnthId);
		fnComputeYTDTVolume(size,tabID,mnthId,col);
		fnComputeMRLTranVol(size,tabID,mnthId); 
		return false;
	}
	if(!validateDecimalInValueTemplateA(actualValue,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
		document.getElementById('MonthTranVol'+columnId).value ='';
		document.getElementById('sesMonthTranVol'+columnId).value ='';
		ComputetVolumecalcFormalaTemplate1(size,tabID,mnthId);
		fnComputeYTDTVolume(size,tabID,mnthId,col);
		fnComputeMRLTranVol(size,tabID,mnthId); 
		return false;
	}
	if(actualValue.indexOf('>')>=0 && actualValue.indexOf('%')>=0 && actualValue.indexOf('-')>=0){
		actualValue = actualValue.replace(">","");
		actualValue = actualValue.replace("%","");
		actualValue = actualValue.replace("-","");
		tVolumeCellValueAscByPercent(tabID,col,actualValue,size,mnthId,"-");
	}else if(actualValue.indexOf('>')>=0 && actualValue.indexOf('%')>=0){
		actualValue = actualValue.replace(">","");
		actualValue = actualValue.replace("%","");
		tVolumeCellValueAscByPercent(tabID,col,actualValue,size,mnthId,"+");
	}else if(actualValue.indexOf('<')>=0 && actualValue.indexOf('%')>=0 && actualValue.indexOf('-')>=0){
		actualValue = actualValue.replace("<","");
		actualValue = actualValue.replace("%","");
		actualValue = actualValue.replace("-","");
		tVolumeCellValueDescByPercent(tabID,col,actualValue,size,mnthId,"-");
	}else if(actualValue.indexOf('<')>=0 && actualValue.indexOf('%')>=0){
		actualValue = actualValue.replace("<","");
		actualValue = actualValue.replace("%","");
		tVolumeCellValueDescByPercent(tabID,col,actualValue,size,mnthId,"+");
	}else if(actualValue.indexOf('>')>=0){
		actualValue = actualValue.replace(">","");
		tVolumeCopyCellValueAsc(tabID,col,actualValue,size,mnthId);
	}else if(actualValue.indexOf('<')>=0){
		actualValue = actualValue.replace("<","");
		tVolumeCopyCellValueDesc(tabID,col,actualValue,size,mnthId);
	}else if((typeof value === undefined || !stringHasValue(value)) && rowDef!="MRL" && rowDef!="TVolumeYTD"){
		if(typeof sesM === undefined || !stringHasValue(sesM)){
			return; 
		}else{
			document.getElementById('MonthTranVol'+columnId).value = "";
			document.getElementById('sesMonthTranVol'+columnId).value = "";
			ComputetVolumecalcFormalaTemplate1(size,tabID,mnthId);
			fnComputeYTDTVolume(size,tabID,mnthId,col);
			fnComputeMRLTranVol(size,tabID,mnthId); 
			return; 
		}	
		return false;
	}else if(parseFloat(value)==0 && rowDef!="MRL" && rowDef!="TVolumeYTD"){
		document.getElementById('MonthTranVol'+columnId).value="";
		document.getElementById('sesMonthTranVol'+columnId).value="";
		if(mnthId==visionPlanDataACSize){
		 for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(col)+'';
			document.getElementById('MonthTranVol'+cColumnId).value="";
			document.getElementById('sesMonthTranVol'+cColumnId).value="";
		 }
		}
		ComputetVolumecalcFormalaTemplate1(size,tabID,mnthId);
		fnComputeYTDTVolume(size,tabID,mnthId,col);
		fnComputeMRLTranVol(size,tabID,mnthId);
		return false;
	}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
		return;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="TVolumeYTD"){
		if(mnthId==visionPlanDataACSize){
		}else{
			document.getElementById('MonthTranVol'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesMonthTranVol'+columnId).value=value;
		}
	}
	
	if(mnthId==visionPlanDataACSize){
		 var cnt=0;
		 for (var i=0; i<size;i++){
				var cColumnId=''+tabID+appendZero(i)+appendZero(col)+'';
				var monthTranVol = document.getElementById('MonthTranVol'+cColumnId).value;
			if (monthTranVol===undefined || !stringHasValue(monthTranVol) || parseFloat(monthTranVol) == 0){
			}else{
				cnt=1;
				break;
			}
		}
		if(cnt>=1){
			fnSumOfEopTvolYTD(size,tabID,mnthId,col);
			ComputetVolumecalcFormalaTemplate1(size,tabID);
			fnComputeYTDTVolume(size,tabID,mnthId,col);
			fnComputeMRLTranVol(size,tabID,mnthId);
			return false;
		}else{
			document.getElementById('MonthTranVol'+columnId).value='';
			document.getElementById('sesMonthTranVol'+columnId).value='';
		}
		return false;
	}else if(stringHasValue(document.getElementById('MonthTranVol'+columnId).value)){
		ComputetVolumecalcFormalaTemplate1(size,tabID,mnthId);
		fnComputeYTDTVolume(size,tabID,mnthId,col);
		fnComputeMRLTranVol(size,tabID,mnthId);
		return false;
	}
}
function tVolumeCopyCellValueAsc(tabID,column,value,size,mnthId){
	for(var col = mnthId; col<=size;col++){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	        if(document.getElementById('MonthTranVol'+columnId)){
				if (isNaN(value)==false && stringHasValue(value)){
					document.getElementById('MonthTranVol'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
					document.getElementById('sesMonthTranVol'+columnId).value=value;
		   	    }else{
					document.getElementById('MonthTranVol'+columnId).value="";
					document.getElementById('sesMonthTranVol'+columnId).value="";
			    }
		    }
    }
}
function tVolumeCopyCellValueDesc(tabID,column,value,size,mnthId){
	 for(var col = mnthId; col >= 0; col--){ 
		 var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	       if(document.getElementById('MonthTranVol'+columnId)){
				if (isNaN(value)==false && stringHasValue(value)){
					document.getElementById('MonthTranVol'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
					document.getElementById('sesMonthTranVol'+columnId).value=value;
		   	   }else{
		   			document.getElementById('MonthTranVol'+columnId).value="";
					document.getElementById('sesMonthTranVol'+columnId).value="";
			  }
		   }
    }
}
function tVolumeCellValueAscByPercent(tabID,column,value,size,mnthId,operation){
	var value1 = 0.00;
	for(var col = mnthId; col<=size;col++){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
	 	 var calVal = 0.00;
		 if ((document.getElementById('MonthTranVol'+columnId).value==0) || (document.getElementById('MonthTranVol'+columnId).value===undefined) || (document.getElementById('MonthTranVol'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+columnId).value))){
		 }else{
			 var sesVal = document.getElementById('sesMonthTranVol'+columnId).value;
			 if(!stringHasValue(sesVal)){
			 	document.getElementById('MonthTranVol'+columnId).value="";
				document.getElementById('sesMonthTranVol'+columnId).value="";
				return;
			 }
				value1 = (Number(sesVal)*Number(value))/100;
				if(operation == "+")
					calVal=  Number(sesVal) + value1;
				else
					calVal=  Number(sesVal) - value1;
					calVal = setPrecision(calVal);
				   if(document.getElementById('MonthTranVol'+columnId)){
						if (isNaN(calVal)==false && stringHasValue(calVal)){
							document.getElementById('MonthTranVol'+columnId).value=fnAddComma1(Number(calVal).toFixed(2),2);
							document.getElementById('sesMonthTranVol'+columnId).value=calVal;
						}else{
							document.getElementById('MonthTranVol'+columnId).value="";
							document.getElementById('sesMonthTranVol'+columnId).value="";
						}
				   }
		 }
 	 }
}
function tVolumeCellValueDescByPercent(tabID,column,value,size,mnthId,operation){
	var value1 = 0.00;
	  for (var col = mnthId+1; --col>=0;){
		var columnId=''+tabID+appendZero(col)+appendZero(column)+'';
		var calVal = 0.00;
		if ((document.getElementById('MonthTranVol'+columnId).value==0) || (document.getElementById('MonthTranVol'+columnId).value===undefined) || (document.getElementById('MonthTranVol'+columnId).value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+columnId).value))){
		}else{
			var sesVal = document.getElementById('sesMonthTranVol'+columnId).value;
			if(!stringHasValue(sesVal)){
			 	document.getElementById('MonthTranVol'+columnId).value="";
				document.getElementById('sesMonthTranVol'+columnId).value="";
				return;
			 }
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			    if(document.getElementById('MonthTranVol'+columnId)){
					if (isNaN(calVal)==false && stringHasValue(calVal)){
						document.getElementById('MonthTranVol'+columnId).value=fnAddComma1(Number(calVal).toFixed(2),2);
						document.getElementById('sesMonthTranVol'+columnId).value=calVal;
					}else{
						document.getElementById('MonthTranVol'+columnId).value="";
						document.getElementById('sesMonthTranVol'+columnId).value="";
					}
			    }
		}
	}
} 
function ComputetVolumecalcFormalaTemplate1(size,tabID){
	 for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=visionPlanProdACSize;
		for(var i=1;i<=rowSize;i++){
			if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				var colTab="#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td";
			 }else{
				 var colTab="#tab"+tabID+" > #gridtableID > tbody > tr:nth-child("+i+") > td";
			 }
			var datacalctype=$(colTab).attr('data-calctype');
			var datacalcformula=$(colTab).attr('data-calcformala');
			var productRowId=$(colTab).attr('id');
			var datarownum=$(colTab).attr('data-rownum');
				if(datacalctype=="C" && stringHasValue(datacalcformula)){
					var arry = datacalcformula.split(",");
					var tot=0;
					for(var k=0;k<arry.length;k++){
						var v=arry[k].trim();
						var col=v-1;
						var columnId=''+tabID+appendZero(L)+appendZero(col)+'';
						if(document.getElementById('sesMonthTranVol'+columnId)){
							var Inval=document.getElementById('sesMonthTranVol'+columnId).value;
							if(stringHasValue(Inval) && Inval!="0"){
								Inval=Inval.replace(/\,/g,''); 
								Inval =parseFloat(Inval);
									if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
										 tot += Inval;
									} 
							}
						}
					}
					var cColumnId=''+tabID+appendZero(L)+appendZero(pRowId[1])+'';
					if(document.getElementById('MonthTranVol'+cColumnId)){  
						if(parseFloat(tot)!=0){
							document.getElementById('MonthTranVol'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
							document.getElementById('sesMonthTranVol'+cColumnId).value=tot;
						}else{
							document.getElementById('MonthTranVol'+cColumnId).value="";
							document.getElementById('sesMonthTranVol'+cColumnId).value="";
						}
					}
				 }
		}
	}
}
function fnComputeYTDTVolume(size,tabID,mnthId,col){
	var rowSize=visionPlanProdACSize;
	for(var i=0;i<rowSize;i++){
		 var tot=0;
		 var datarownum=i;
		for(var L=0;L<visionPlanDataACSize;L++){
			 var columnId=''+tabID+appendZero(L)+appendZero(datarownum)+'';
				if(document.getElementById('sesMonthTranVol'+columnId)){
					var Inval=document.getElementById('sesMonthTranVol'+columnId).value;
					if(stringHasValue(Inval) && Inval!="0"){
						Inval=Inval.replace(/\,/g,''); 
						Inval =parseFloat(Inval);
						if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
							document.getElementById('MonthTranVol'+columnId).value = fnAddComma1(Inval.toFixed(2),2);
								tot += Inval;
						} 
					}
				}
		}
		 var cColumnId=''+tabID+visionPlanDataACSize+appendZero(datarownum)+'';
		 if(document.getElementById('MonthTranVol'+cColumnId)){
			if(parseFloat(tot)!=0 && isNaN(tot)==false){
				document.getElementById('MonthTranVol'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
				document.getElementById('sesMonthTranVol'+cColumnId).value=tot;
			}else{
				document.getElementById('MonthTranVol'+cColumnId).value="";
				document.getElementById('sesMonthTranVol'+cColumnId).value="";
			} 
		 }
	} 
}
function fnComputeMRLTranVol(size,tabID,mnthId){
	  var rowSize = size+parseInt(2);
	for(var j=0;j<visionPlanDataACSize+1;j++){
		var tot=0;
		for(var i=0;i<=visionPlanProdACSize;i++){
			var cColumnId=''+tabID+appendZero(j)+appendZero(i)+'';
			if(document.getElementById('MonthTranVol'+cColumnId)){ 	
				if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					var Inval=document.getElementById('sesMonthTranVol'+cColumnId).value;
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
		var cColumnId=''+tabID+j+visionPlanProdACSize+'';
		if(document.getElementById('TvolMonthmrl'+cColumnId)){
			 if(tot!="0"){
				 document.getElementById('TvolMonthmrl'+cColumnId).value=fnAddComma1(tot.toFixed(2),2);
				 document.getElementById('sesTvolMonthmrl'+cColumnId).value=tot;
			 }else{
				 document.getElementById('TvolMonthmrl'+cColumnId).value="";
				 document.getElementById('sesTvolMonthmrl'+cColumnId).value="";
			 }
		}
	}
}
function mrlTvolTotal(obj,size,tabID,mnthId,def,col){

	if(stringHasValue(obj.value)){
		var value=obj.value;
	}
	if(def=="TvolYTD"){
		def="Tvol";
		visionPlanProdACSize=size;
		var columnId=''+tabID+mnthId+visionPlanProdACSize+'';
		var sesM=document.getElementById('ses'+def+'Monthmrl'+columnId).value;
		var value=replaceingComma(document.getElementById('TvolMonthmrl'+columnId).value);
	
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('TvolMonthmrl'+columnId).value="";
			$.msgBox({
				title:"Error",
				content:"Special character is not allowed",
				type:"error"
			});
			if(Number(sesM)!=0){
				document.getElementById('TvolMonthmrl'+columnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if(!validateDecimalInValueTemplateA(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
			document.getElementById('TvolMonthmrl'+columnId).value ='';
			document.getElementById('sesTvolMonthmrl'+columnId).value ='';
			ComputetVolumecalcFormalaTemplate1(size,tabID,mnthId);
			fnComputeYTDTVolume(size,tabID,mnthId,col);
			fnComputeMRLTranVol(size,tabID,mnthId); 
			return false;
		}
		if(typeof value === undefined || !stringHasValue(value)){
			if(typeof sesM === undefined || !stringHasValue(sesM)){
				return; 
			}else{
				var sesNum = Number(sesM).toFixed(2);
				document.getElementById('TvolMonthmrl'+columnId).value = fnAddComma1(sesNum,2);
				return; 
			}	
		}else if(parseFloat(value)==0){
			for(var i=0;i<visionPlanDataACSize;i++){
				var cColumn=''+tabID+i+visionPlanProdACSize+'';
				if(document.getElementById('TvolMonthmrl'+cColumn)){ 	
					document.getElementById('TvolMonthmrl'+cColumn).value="";
					document.getElementById('sesTvolMonthmrl'+cColumn).value="";
				}
			}
		}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
			return;
		}
		fnSumOfEopMRLTvol(size,tabID,mnthId);
		ComputetVolumecalcFormalaTemplate1(size,tabID);
		fnComputeYTDTVolume(size,tabID,''); 
		fnComputeMRLTranVol(size,tabID,mnthId,col);
		if(parseFloat(value)!=0){
			document.getElementById('TvolMonthmrl'+columnId).value=fnAddComma1(value,2);
			document.getElementById('sesTvolMonthmrl'+columnId).value=value;
		}else if(parseFloat(value)==0){
			document.getElementById('TvolMonthmrl'+columnId).value="";
		}
		return false;
	}
	
	if(def=="Tvol"){
		visionPlanProdACSize=size;
		var columnId=''+tabID+mnthId+visionPlanProdACSize+'';
		var sesM=document.getElementById('ses'+def+'Monthmrl'+columnId).value;
		var value=replaceingComma(document.getElementById('TvolMonthmrl'+columnId).value);
		
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('TvolMonthmrl'+columnId).value="";
			$.msgBox({
				title:"Error",
				content:"Special character is not allowed",
				type:"error"
			});
			if(Number(sesM)!=0){
				document.getElementById('TvolMonthmrl'+columnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if(!validateDecimalInValueTemplateA(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,obj)){
			document.getElementById('TvolMonthmrl'+columnId).value ='';
			document.getElementById('sesTvolMonthmrl'+columnId).value ='';
			ComputetVolumecalcFormalaTemplate1(size,tabID,mnthId);
			fnComputeYTDTVolume(size,tabID,mnthId,col);
			fnComputeMRLTranVol(size,tabID,mnthId); 
			return false;
		}
		if(typeof value === undefined || !stringHasValue(value)){
			if(typeof sesM === undefined || !stringHasValue(sesM)){
				return; 
			}else{
				var sesNum = Number(sesM).toFixed(2);
				document.getElementById('TvolMonthmrl'+columnId).value = fnAddComma1(sesNum,2);
				return; 
			}	
		}else if(parseFloat(value)==0){
			for(var i=0;i<visionPlanProdACSize;i++){
				var cColumn=''+tabID+appendZero(mnthId)+appendZero(i)+'';
				if(document.getElementById('MonthTranVol'+cColumn)){ 	
					document.getElementById('MonthTranVol'+cColumn).value="";
					document.getElementById('sesMonthTranVol'+cColumn).value="";
				}
			}
		}else if(parseFloat(value) == parseFloat(sesM).toFixed(2)){
			return;
		}
		fnSumOfEopTvol(size,tabID,mnthId);
		ComputetVolumecalcFormalaTemplate1(size,tabID);
		fnComputeYTDTVolume(size,tabID,''); 
		fnComputeMRLTranVol(size,tabID,mnthId,col);
		if(parseFloat(value)!=0){
			document.getElementById('TvolMonthmrl'+columnId).value=fnAddComma1(value,2);
			document.getElementById('sesTvolMonthmrl'+columnId).value=value;
		}else if(parseFloat(value)==0){
			document.getElementById('TvolMonthmrl'+columnId).value="";
		}
		return false;
	}
}
function fnSumOfEopMRLTvol(size,tabID,mnthId){
	var cnt=0;
	var cColumnId=''+tabID+mnthId+visionPlanProdACSize+'';
	var value=document.getElementById('TvolMonthmrl'+cColumnId).value;
	var sesM=document.getElementById('sesTvolMonthmrl'+cColumnId).value;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('TvolMonthmrl'+cColumnId).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('TvolMonthmrl'+cColumnId).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for(var i=0;i<visionPlanDataACSize;i++){
		var cColumn=''+tabID+i+visionPlanProdACSize+'';
		var monthTcnt =document.getElementById('TvolMonthmrl'+cColumn).value;
		if (monthTcnt===undefined || !stringHasValue(monthTcnt) || parseFloat(monthTcnt) == 0){
		}else{
			cnt+=1;
		}
	}
	for (var i=0; i<visionPlanDataACSize;i++){
		var columnId=''+tabID+i+visionPlanProdACSize+'';
		if(cnt>=1){
			var existiongValue=document.getElementById('sesTvolMonthmrl'+columnId).value;
				existiongValue=existiongValue.replace(/\,/g,''); 
			var oldTotal=document.getElementById('sesTvolMonthmrl'+cColumnId).value;
				oldTotal=oldTotal.replace(/\,/g,''); 
			var newTotal=document.getElementById('TvolMonthmrl'+cColumnId).value;
				newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
				var calcValue = (existiongValue/oldTotal)*newTotal;
				var monthAvg = document.getElementById('TvolMonthmrl'+columnId).value;
				if (monthAvg===undefined || !stringHasValue(monthAvg) || parseFloat(monthAvg) == 0){
				}else{
					if(isNaN(calcValue)==false && parseFloat(calcValue) != 0){
						document.getElementById('TvolMonthmrl'+columnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
						fnSumOfEopTvol(size,tabID,i);
						document.getElementById('sesTvolMonthmrl'+columnId).value=calcValue;
					}else{
						document.getElementById('TvolMonthmrl'+columnId).value="";
						fnSumOfEopTvol(size,tabID,i);
						document.getElementById('sesTvolMonthmrl'+columnId).value="";
					}
				}
			}
		}else{
			var value1=value/visionPlanDataACSize;
			if(document.getElementById('TvolMonthmrl'+columnId)){
				if(isNaN(value1)==false && parseFloat(value1)!=0){
					document.getElementById('TvolMonthmrl'+columnId).value=fnAddComma1(value1.toFixed(2),2);
					document.getElementById('sesTvolMonthmrl'+columnId).value=value1;
					fnSumOfEopTvol(size,tabID,i);
				}else{
					document.getElementById('TvolMonthmrl'+columnId).value="";
					document.getElementById('sesTvolMonthmrl'+columnId).value="";
					fnSumOfEopTvol(size,tabID,i);
				}
			}
		}
	}
}
function fnSumOfEopTvol(size,tabID,mnthId){

	var cnt=0;
	var cColumn=''+tabID+mnthId+visionPlanProdACSize+'';
	var value=document.getElementById('TvolMonthmrl'+cColumn).value;
	var sesM=document.getElementById('sesTvolMonthmrl'+cColumn).value;
	var columnId=''+tabID+mnthId+visionPlanProdACSize+'';

	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('TvolMonthmrl'+cColumn).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('TvolMonthmrl'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for (var i=0; i<size;i++){
		var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
		var monthEop =document.getElementById('MonthTranVol'+cColumnId).value;
		if (monthEop===undefined || !stringHasValue(monthEop) || parseFloat(monthEop) == 0){
		}else{
			cnt=1;
			break;
		}
	}
	/*if(cnt>=1 && !stringHasValue(value)){
		document.getElementById('TvolMonthmrl'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		return false;
	}*/
      value=value.replace(/\,/g,''); 
	  var sizeExistsVal=0;
	    $("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
			.each(function(i) {
			  var datacalctype=$(this).attr('data-calctype');
			  var datacalcformula=$(this).attr('data-calcformala');
			  if(datacalctype=="L"){
				  sizeExistsVal += 1;
			 }
		});
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(mnthId)+appendZero(i)+'';
			if(cnt==1){
				var existiongValue=document.getElementById('sesMonthTranVol'+cColumnId).value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesTvolMonthmrl'+columnId).value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('TvolMonthmrl'+columnId).value;
					newTotal=newTotal.replace(/\,/g,''); 
	
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
					var monthAvg = document.getElementById('MonthTranVol'+cColumnId).value;
					if (monthAvg===undefined || !stringHasValue(monthAvg) || parseFloat(monthAvg) == 0){
					}else{
						if(isNaN(calcValue)==false && calcValue != 0){
							document.getElementById('MonthTranVol'+cColumnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthTranVol'+cColumnId).value=calcValue;
						}else{
							document.getElementById('MonthTranVol'+cColumnId).value="";
							document.getElementById('sesMonthTranVol'+cColumnId).value="";
						}
					}
				}else{
					document.getElementById('MonthTranVol'+cColumnId).value="";
					document.getElementById('sesMonthTranVol'+cColumnId).value="";
				}
			}else{
				 if(isNaN(value1)==false && parseFloat(value1)!=0){
					document.getElementById('MonthTranVol'+cColumnId).value=fnAddComma1(value1.toFixed(2),2);
					document.getElementById('sesMonthTranVol'+cColumnId).value=value1;
				 }else{
				 	document.getElementById('MonthTranVol'+cColumnId).value="";
					document.getElementById('sesMonthTranVol'+cColumnId).value="";
				 }
			}	
		}
		if(document.getElementById('TvolMonthmrl'+columnId)){
			if(isNaN(value)==false && parseFloat(value)!=0){
				document.getElementById('TvolMonthmrl'+columnId).value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesTvolMonthmrl'+columnId).value=value;
			}else{
				document.getElementById('TvolMonthmrl'+columnId).value="";
				document.getElementById('sesTvolMonthmrl'+columnId).value="";
			}
		}
}
function fnSumOfEopTvolYTD(size,tabID,mnthId,Id){
	
	var cnt=0;
	var cColumn=''+tabID+appendZero(mnthId)+appendZero(Id)+'';
	var value=document.getElementById('MonthTranVol'+cColumn).value;
	var sesM=document.getElementById('sesMonthTranVol'+cColumn).value;
	var checkExistVal=0;
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthTranVol'+cColumn).value="";
		$.msgBox({
			title:"Error",
			content:"Special character is not allowed",
			type:"error"
		});
		if(Number(sesM)!=0){
			document.getElementById('MonthTranVol'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}
	for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(Id)+'';
			var monthTranVol =document.getElementById('MonthTranVol'+cColumnId).value;
		if (monthTranVol===undefined || !stringHasValue(monthTranVol) || parseFloat(monthTranVol) == 0){
		}else{
			cnt=1;
			checkExistVal=checkExistVal+1;
		}
	}
	if(cnt>=1 && !stringHasValue(value)){
		document.getElementById('MonthTranVol'+cColumn).value=fnAddComma1(Number(sesM).toFixed(2),2);
		return false;
	}	
	    var sizeExistsVal=visionPlanProdACSize-checkExistVal;
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			var cColumnId=''+tabID+appendZero(i)+appendZero(Id)+'';
			if(cnt==1){
				var existiongValue=document.getElementById('sesMonthTranVol'+cColumnId).value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthTranVol'+cColumn).value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthTranVol'+cColumn).value;
					newTotal=newTotal.replace(/\,/g,'');
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
					var monthTranVol = document.getElementById('MonthTranVol'+cColumnId).value;
					if (monthTranVol===undefined || !stringHasValue(monthTranVol) || parseFloat(monthTranVol) == 0){
					}else{
						if(isNaN(calcValue)==false && parseFloat(calcValue) != 0){
										
							document.getElementById('MonthTranVol'+cColumnId).value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthTranVol'+cColumnId).value=calcValue;
						 }else{
							document.getElementById('MonthTranVol'+cColumnId).value="";
							document.getElementById('sesMonthTranVol'+cColumnId).value="";
						 }
					}
				}
			}
		}
		if(isNaN(value)==false && parseFloat(value)!=0){
			document.getElementById('MonthTranVol'+cColumn).value=fnAddComma1(Number(value).toFixed(2),2);
			document.getElementById('sesMonthTranVol'+cColumn).value=value;
		}else{
			document.getElementById('MonthTranVol'+cColumn).value="";
			document.getElementById('sesMonthTranVol'+cColumn).value="";
		}
}
/*************************************************************************************************************/

/********************************** After Retrieve Final *****************************************************/
 function Computecalc(rowCnt,size,tabID){

	visionPlanProdACSize=rowCnt;

	ComputecalcFormalaTemplateEop(size,tabID);
	fnComputeMRLEop(size,tabID,'');
	fnComputeYTDEop(size,tabID,'',''); 
		
	ComputeavgcalcFormalaTemplate1(size,tabID);
	poolCaculations(size,tabID);
	fnComputeYTDAvgTotal(size,tabID,'');
	fnComputeMRLAvgPool(size,tabID,''); 
	
	ComputepnlcalcFormalaTemplate1(size,tabID);
	fnComputeYTDpnl(size,tabID,'','');
	interestRateCaculations(size,tabID);
	spreadCaculations(size,tabID);
	fnComputeYTDAvgTotal(size,tabID,'');
	fnComputeMRLPL(size,tabID,'',''); 
	
	ComputetCountcalcFormalaTemplate1(size,tabID);
	fnComputeYTDtCount(size,tabID,'','');
	fnComputeMRLTranCnt(size,tabID,'');
	 
	ComputetVolumecalcFormalaTemplate1(size,tabID,'');
	fnComputeYTDTVolume(size,tabID,'','');
	fnComputeMRLTranVol(size,tabID,'');
	return false;
}