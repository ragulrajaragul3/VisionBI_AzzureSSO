<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script>
function fnValidateTempA(columnName,value,Id,trId){
	
	var pattern = /[0-9]/;
	var idx = value.search(pattern);
	
	if(stringHasValue(value) && idx<0){
		document.getElementById(''+columnName+Id+trId+'').value="";
		document.getElementById('ses'+columnName+Id+trId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { document.getElementById(''+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<>")>0 || value.indexOf("<.")>0 || value.indexOf("><")>0){
		document.getElementById(''+columnName+Id+trId+'').value="";
		document.getElementById('ses'+columnName+Id+trId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { document.getElementById(''+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("-")>0){
		document.getElementById(''+columnName+Id+trId+'').value="";
		document.getElementById('ses'+columnName+Id+trId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { document.getElementById(''+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("--")>=0){
		document.getElementById(''+columnName+Id+trId+'').value="";
		document.getElementById('ses'+columnName+Id+trId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (-) is not allowed",
		    type:"error",
		    afterClose: function() { document.getElementById(''+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("%%")>=0){
		document.getElementById(''+columnName+Id+trId+'').value="";
		document.getElementById('ses'+columnName+Id+trId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (%) is not allowed",
		    type:"error",
		    afterClose: function() { document.getElementById(''+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf(">>")>=0){
		document.getElementById(''+columnName+Id+trId+'').value="";
		document.getElementById('ses'+columnName+Id+trId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (>) is not allowed",
		    type:"error",
		    afterClose: function() { document.getElementById(''+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<<")>=0){
		document.getElementById(''+columnName+Id+trId+'').value="";
		document.getElementById('ses'+columnName+Id+trId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (<) is not allowed",
		    type:"error",
		    afterClose: function() { document.getElementById(''+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("..")>=0){
		document.getElementById(''+columnName+Id+trId+'').value="";
		document.getElementById('ses'+columnName+Id+trId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (.) is not allowed",
		    type:"error",
		    afterClose: function() { document.getElementById(''+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	return true;
}

function fnEopCalc(obj,col,size,mnthId,rowDef){
	var value=obj.value;
	if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0){
		value = value.replace(">","");
		value = value.replace("%","");
		value = value.replace("-","");
		eopCellValueAscByPercent(col,value,size,mnthId,"-");
	}else if(value.indexOf('>')>=0 && value.indexOf('%')>=0){
		value = value.replace(">","");
		value = value.replace("%","");
		eopCellValueAscByPercent(col,value,size,mnthId,"+");
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0){
		value = value.replace("<","");
		value = value.replace("%","");
		value = value.replace("-","");
		eopCellValueDescByPercent(col,value,size,mnthId,"-");
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0){
		value = value.replace("<","");
		value = value.replace("%","");
		eopCellValueDescByPercent(col,value,size,mnthId,"+");
	}else if(value.indexOf('>')>=0){
		value = value.replace(">","");
		eopCopyCellValueAsc(col,value,size,mnthId);
	}else if(value.indexOf('<')>=0){
		value = value.replace("<","");
		eopCopyCellValueDesc(col,value,size,mnthId);
	}else if( (value=='' || value===undefined) && rowDef!="MRL" && rowDef!="EopYTD"){
		document.getElementById('MonthEop'+col+mnthId+'').value=document.getElementById('sesMonthEop'+col+mnthId+'').value;
		return false;
	}else if((value=="0") && rowDef!="MRL" && rowDef!="EopYTD"){
		var sesM=document.getElementById('sesMonthEop'+col+mnthId+'').value;
		if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
			document.getElementById('MonthEop'+col+mnthId+'').value="";
		}else{
			document.getElementById('MonthEop'+col+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="EopYTD"){
		if(stringHasValue(value) && value.indexOf('0')=="0"){
			ComputecalcFormalaTemplate1(size);
			fnComputeYTDEop(size);
			return false;
		}
		if(!fnValidateTempA('MonthEop',value,col,mnthId)){
			ComputecalcFormalaTemplate1(size);
		 	fnComputeMRLEop(size,mnthId);
			fnComputeYTDEop(size);
			return false;
		}
		 var valueCh1=value.toString();
		     valueCh1=valueCh1.replace(/\./g,'');
		     valueCh1=replaceingComma(valueCh1);
			 if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthEop'+col+mnthId+'').value=fnAddComma1(value,2);
				document.getElementById('sesMonthEop'+col+mnthId+'').value=fnAddComma1(value,2);
			 }else{
				document.getElementById('MonthEop'+col+mnthId+'').value="";
				document.getElementById('sesMonthEop'+col+mnthId+'').value="";
			 }
	}
	
	if(mnthId==visionPlanDataACSize){
		 var cnt="0";
		 for (var i=0; i<size;i++){
			if ((document.getElementById('MonthEop'+col+i+'').value==0) || (document.getElementById('MonthEop'+col+i+'').value===undefined) || (document.getElementById('MonthEop'+col+i+'').value=="") || (!stringHasValue(document.getElementById('MonthEop'+col+i+'').value))){
			}else{
				cnt="1";
			}
		}
		if(cnt>=1){
			var check=0;
			  for (var i = visionPlanDataACSize; --i>=0;){
				var val=document.getElementById('MonthEop'+col+i+'').value;
				if(stringHasValue(val)){
					if(check==0){
						document.getElementById('MonthEop'+col+i+'').value=document.getElementById('MonthEop'+col+mnthId+'').value;
						document.getElementById('sesMonthEop'+col+i+'').value=document.getElementById('MonthEop'+i+col+'').value;;
						check=check+1;
					}
				}
			}
			ComputecalcFormalaTemplate1(size);
		 	fnComputeMRLEop(size,mnthId);
			fnComputeYTDEop(size);
			return false;	
		}else{
			var check=0;
			for(var i=0;i<visionPlanDataACSize;i++){
				var val=document.getElementById('MonthEop'+col+i+'').value;
				if(!stringHasValue(val)){
					if(check==0){
						document.getElementById('MonthEop'+col+i+'').value=document.getElementById('MonthEop'+col+mnthId+'').value;
						document.getElementById('sesMonthEop'+col+i+'').value=document.getElementById('MonthEop'+i+col+'').value;;
						check=check+1;
					}
				}
			}
			ComputecalcFormalaTemplate1(size);
		 	fnComputeMRLEop(size,mnthId);
			fnComputeYTDEop(size);
			return false;	
		}
	}else{
	 	ComputecalcFormalaTemplate1(size);
	 	fnComputeMRLEop(size,mnthId);
		fnComputeYTDEop(size);
		return false;
	}
}

function mrlTotal(size,mnthId,def,col){
	/*Calculating all Eop for the month based on MRL Eop for the month*/
		
	if(def=="Eop"){
		var value=document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		if(value=="0"){
		   	for(var i=0;i<visionPlanProdACSize;i++){
					if(document.getElementById('MonthEop'+i+mnthId+'')){ 	
						 document.getElementById('MonthEop'+i+mnthId+'').value="";
							 document.getElementById('sesMonthEop'+i+mnthId+'').value="";
					}
				}
		   	fnSumOfEopMRL(size,mnthId);
			fnComputeYTDEop(size);
			var tot=0;
			for(var i=0;i<visionPlanDataACSize;i++){
				if(document.getElementById('EopMonthmrl'+visionPlanProdACSize+i+'')){ 	
					  var Inval=document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+i+'').value;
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
	   			 document.getElementById('EopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
	 			 document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
			 }else{
			   	 document.getElementById('EopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
			 	 document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 }
			ComputecalcFormalaTemplate1(size);
			document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
			document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
			return false;
		}
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"Special character is not allowed",
				    type:"error"
				});
				var sesM=document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+mnthId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				}else{
					document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
			   	  for(var i=0;i<visionPlanProdACSize;i++){
						if(document.getElementById('MonthEop'+i+mnthId+'')){ 	
							 document.getElementById('MonthEop'+i+mnthId+'').value="";
 							 document.getElementById('sesMonthEop'+i+mnthId+'').value="";
						}
					}
				  return false;
			}
				var sesM=document.getElementById('sesMonthEop'+visionPlanProdACSize+mnthId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				}else{
					document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfEopMRL(size,mnthId);
		fnComputeYTDEop(size);
		var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('EopMonthmrl'+visionPlanProdACSize+i+'')){ 	
				  var Inval=document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('EopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('EopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 	 }
		ComputecalcFormalaTemplate1(size);
		fnComputeYTDEop(size);
	}

	/*Calculating all TranCnt for the month based on MRL TranCnt for the month*/	
	if(def=="Tcnt"){
		var value=document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		if(value=="0"){
		   	for(var i=0;i<visionPlanProdACSize;i++){
					if(document.getElementById('MonthTranCnt'+i+mnthId+'')){ 	
						 document.getElementById('MonthTranCnt'+i+mnthId+'').value="";
							 document.getElementById('sesMonthTranCnt'+i+mnthId+'').value="";
					}
				}
		 	fnSumOfEopTcnt(size,mnthId);
			fnComputeYTDtCount(size);
			var tot=0;
			for(var i=0;i<visionPlanDataACSize;i++){
				if(document.getElementById('TcntMonthmrl'+visionPlanProdACSize+i+'')){ 	
					  var Inval=document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+i+'').value;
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
	   			 document.getElementById('TcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
	 			 document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
			 }else{
			   	 document.getElementById('TcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
			 	 document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 }
			ComputetCountcalcFormalaTemplate1(size);
			document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
			document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
			return false;
		}
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"Special character is not allowed",
				    type:"error"
				});
				var sesM=document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+mnthId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				}else{
					document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
			   	for(var i=0;i<visionPlanProdACSize;i++){
						if(document.getElementById('MonthTranCnt'+i+mnthId+'')){ 	
							 document.getElementById('MonthTranCnt'+i+mnthId+'').value="";
 							 document.getElementById('sesMonthTranCnt'+i+mnthId+'').value="";
						}
					}
			   	 for(var i=0;i<visionPlanDataACSize;i++){
						if(document.getElementById('MonthTranCnt'+i+mnthId+'')){ 	
							 document.getElementById('MonthTranCnt'+i+mnthId+'').value="";
							 document.getElementById('sesMonthTranCnt'+i+mnthId+'').value="";
						}
					}
			 	document.getElementById('sesMonthTranCnt'+visionPlanProdACSize+mnthId+'').value="";
				document.getElementById('MonthTranCnt'+visionPlanProdACSize+mnthId+'').value="";
				  return false;
			}
				return false;
		}
		fnSumOfEopTcnt(size,mnthId);
		fnComputeYTDtCount(size);
		var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('TcntMonthmrl'+visionPlanProdACSize+i+'')){ 	
				  var Inval=document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('TcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('TcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 	 }
		ComputetCountcalcFormalaTemplate1(size);
	}


	
	/*Calculating all TranCnt for the month based on MRL TranCnt for the month*/	
	if(def=="Tvol"){
		var value=document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		if(value=="0"){
		   	for(var i=0;i<visionPlanProdACSize;i++){
					if(document.getElementById('MonthTranVol'+i+mnthId+'')){ 	
						 document.getElementById('MonthTranVol'+i+mnthId+'').value="";
							 document.getElementById('sesMonthTranVol'+i+mnthId+'').value="";
					}
				}
		 	fnSumOfEopTvol(size,mnthId);
			fnComputeYTDTVolume(size);
			var tot=0;
			for(var i=0;i<visionPlanDataACSize;i++){
				if(document.getElementById('TvolMonthmrl'+visionPlanProdACSize+i+'')){ 	
					  var Inval=document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+i+'').value;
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
	   			 document.getElementById('TvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
	 			 document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
			 }else{
			   	 document.getElementById('TvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
			 	 document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 }
			ComputetVolumecalcFormalaTemplate1(size);
			document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
			document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
			return false;
		}
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"Special character is not allowed",
				    type:"error"
				});
				var sesM=document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+mnthId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				}else{
					document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
			   	for(var i=0;i<visionPlanProdACSize;i++){
						if(document.getElementById('MonthTranVol'+i+mnthId+'')){ 	
							 document.getElementById('MonthTranVol'+i+mnthId+'').value="";
 							 document.getElementById('sesMonthTranVol'+i+mnthId+'').value="";
						}
					}
			   	 for(var i=0;i<visionPlanDataACSize;i++){
						if(document.getElementById('MonthTranVol'+i+mnthId+'')){ 	
							 document.getElementById('MonthTranVol'+i+mnthId+'').value="";
							 document.getElementById('sesMonthTranVol'+i+mnthId+'').value="";
						}
					}
			 	document.getElementById('sesMonthTranVol'+visionPlanProdACSize+mnthId+'').value="";
				document.getElementById('MonthTranVol'+visionPlanProdACSize+mnthId+'').value="";
				  return false;
			}
				return false;
		}
		fnSumOfEopTvol(size,mnthId);
		fnComputeYTDTVolume(size);
		var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('TvolMonthmrl'+visionPlanProdACSize+i+'')){ 	
				  var Inval=document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('TvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('TvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 	 }
		ComputetVolumecalcFormalaTemplate1(size);
	}

	
	
	/*Calculating all Avg for the month based on MRL Avg for the month*/	
	if(def=="Avg"){
		var value=document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"Special character is not allowed",
				    type:"error"
				});
				var sesM=document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+mnthId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				}else{
					document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
			   	  for(var i=0;i<visionPlanProdACSize;i++){
						if(document.getElementById('MonthAverage'+i+mnthId+'')){ 	
							 document.getElementById('MonthAverage'+i+mnthId+'').value="";
 							 document.getElementById('sesMonthAverage'+i+mnthId+'').value="";
						}
					}
				  return false;
			}
				var sesM=document.getElementById('sesMonthAverage'+visionPlanProdACSize+mnthId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				}else{
					document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfEopAvg(size,mnthId);
	    ComputeavgcalcFormalaTemplate1(size);
		interestRateCaculations(size);
		poolCaculations(size);
		spreadCaculations(size);
		fnComputeMRLPool(size,mnthId);
		fnComputeYTDAvgTotal(size);
		var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('AvgMonthmrl'+visionPlanProdACSize+i+'')){
				  var Inval=document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('AvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('AvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	}

	/*Calculating all pool for the month based on MRL Avg for the month*/	
		var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('PoolMonthmrl'+visionPlanProdACSize+i+'')){ 	
				  var Inval=document.getElementById('sesPoolMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('PoolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesPoolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('PoolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesPoolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 	 }
	}

	
	/*Calculating all P & L for the month based on MRL P & L for the month*/	
	if(def=="PL"){
		var value=document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"Special character is not allowed",
				    type:"error"
				});
				var sesM=document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+mnthId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				}else{
					document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
			   	  for(var i=0;i<visionPlanProdACSize;i++){
						if(document.getElementById('MonthPL'+i+mnthId+'')){ 	
							 document.getElementById('MonthPL'+i+mnthId+'').value="";
 							 document.getElementById('sesMonthPL'+i+mnthId+'').value="";
						}
					}
				  return false;
			}
				var sesM=document.getElementById('sesMonthPL'+visionPlanProdACSize+mnthId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
				}else{
					document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfEopPL(size,mnthId);
		ComputepnlcalcFormalaTemplate1(size);
		interestRateCaculations(size);
		spreadCaculations(size);
		poolCaculations(size);
		fnComputeMRLPL(size,mnthId);
		fnComputeYTDpnl(size);
		fnComputeYTDAvgTotal(size);
		/* spreadCaculations(size);
		poolCaculations(size); */
		var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('PLMonthmrl'+visionPlanProdACSize+i+'')){ 	
				  var Inval=document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('PLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('PLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 	 }
	}
}


function fnSumOfEopTcntYTD(size,mnthId,Id){
	var value=document.getElementById('MonthTranCnt'+Id+mnthId+'').value
	var checkExistVal=0;
	 var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthTranCnt'+Id+mnthId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('MonthTranCnt'+Id+mnthId+'').value=document.getElementById('sesMonthTranCnt'+Id+mnthId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if ((document.getElementById('MonthTranCnt'+Id+i+'').value==0) || (document.getElementById('MonthTranCnt'+Id+i+'').value===undefined) || (document.getElementById('MonthTranCnt'+Id+i+'').value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+Id+i+'').value))){
		}else{
			cnt="1";
			checkExistVal=checkExistVal+1;
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthTranCnt'+Id+mnthId+'').value=document.getElementById('sesMonthTranCnt'+Id+mnthId+'').value;
		return false;
	}
	    var sizeExistsVal=arrayRowLength-checkExistVal;
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesMonthTranCnt'+Id+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthTranCnt'+Id+mnthId+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthTranCnt'+Id+mnthId+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthTranCnt'+Id+i+'').value==0) || (document.getElementById('MonthTranCnt'+Id+i+'').value===undefined) || (document.getElementById('MonthTranCnt'+Id+i+'').value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+Id+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthTranCnt'+Id+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthTranCnt'+Id+i+'').value=calcValue;
						 }else{
							document.getElementById('MonthTranCnt'+Id+i+'').value="";
							document.getElementById('sesMonthTranCnt'+Id+i+'').value="";
						 }
					}
				}
			}
		}
}

function fnSumOfEopTvolYTD(size,mnthId,Id){
	var value=document.getElementById('MonthTranVol'+Id+mnthId+'').value
	var checkExistVal=0;
	 var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthTranVol'+Id+mnthId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('MonthTranVol'+Id+mnthId+'').value=document.getElementById('sesMonthTranVol'+Id+mnthId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if ((document.getElementById('MonthTranVol'+Id+i+'').value==0) || (document.getElementById('MonthTranVol'+Id+i+'').value===undefined) || (document.getElementById('MonthTranVol'+Id+i+'').value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+Id+i+'').value))){
		}else{
			cnt="1";
			checkExistVal=checkExistVal+1;
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthTranVol'+Id+mnthId+'').value=document.getElementById('sesMonthTranVol'+Id+mnthId+'').value;
		return false;
	}
	    var sizeExistsVal=arrayRowLength-checkExistVal;
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesMonthTranVol'+Id+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthTranVol'+Id+mnthId+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthTranVol'+Id+mnthId+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthTranVol'+Id+i+'').value==0) || (document.getElementById('MonthTranVol'+Id+i+'').value===undefined) || (document.getElementById('MonthTranVol'+Id+i+'').value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+Id+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthTranVol'+Id+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthTranVol'+Id+i+'').value=calcValue;
						 }else{
							document.getElementById('MonthTranVol'+Id+i+'').value="";
							document.getElementById('sesMonthTranVol'+Id+i+'').value="";
						 }
					}
				}
			}
		}
}
function fnSumOfEopPL(size,mnthId){

	var cnt="0";
	var value=document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value=document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if ((document.getElementById('MonthPL'+i+mnthId+'').value==0) || (document.getElementById('MonthPL'+i+mnthId+'').value===undefined) || (document.getElementById('MonthPL'+i+mnthId+'').value=="") || (!stringHasValue(document.getElementById('MonthPL'+i+mnthId+'').value))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value=document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=0;
			  $("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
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
				var existiongValue=document.getElementById('sesMonthPL'+i+mnthId+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+mnthId+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthPL'+i+mnthId+'').value==0) || (document.getElementById('MonthPL'+i+mnthId+'').value===undefined) || (document.getElementById('MonthPL'+i+mnthId+'').value=="") || (!stringHasValue(document.getElementById('MonthPL'+i+mnthId+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthPL'+i+mnthId+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthPL'+i+mnthId+'').value=calcValue;
						 }else{
							document.getElementById('MonthPL'+i+mnthId+'').value="";
							document.getElementById('sesMonthPL'+i+mnthId+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
					 }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthPL'+i+mnthId+'').value=fnAddComma1(value1.toFixed(2),2);
						document.getElementById('sesMonthPL'+i+mnthId+'').value=value1;
					 }else{
						document.getElementById('MonthPL'+i+mnthId+'').value="";
						document.getElementById('sesMonthPL'+i+mnthId+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('PLMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
					 }
				}	
			}
			document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+mnthId+'').value=value;
}

function fnSumOfEopAvgYTD(size,mnthId,Id){
	var value=document.getElementById('MonthAverage'+Id+mnthId+'').value
	var checkExistVal=0;
	 var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthAverage'+Id+mnthId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('MonthAverage'+Id+mnthId+'').value=document.getElementById('sesMonthAverage'+Id+mnthId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if ((document.getElementById('MonthAverage'+Id+i+'').value==0) || (document.getElementById('MonthAverage'+Id+i+'').value===undefined) || (document.getElementById('MonthAverage'+Id+i+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+Id+i+'').value))){
		}else{
			cnt="1";
			checkExistVal=checkExistVal+1;
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthAverage'+Id+mnthId+'').value=document.getElementById('sesMonthAverage'+Id+mnthId+'').value;
		return false;
	}
	    var sizeExistsVal=arrayRowLength-checkExistVal;
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesMonthAverage'+Id+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthAverage'+Id+mnthId+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthAverage'+Id+mnthId+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthAverage'+Id+i+'').value==0) || (document.getElementById('MonthAverage'+Id+i+'').value===undefined) || (document.getElementById('MonthAverage'+Id+i+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+Id+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthAverage'+Id+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthAverage'+Id+i+'').value=calcValue;
						 }else{
							document.getElementById('MonthAverage'+Id+i+'').value="";
							document.getElementById('sesMonthAverage'+Id+i+'').value="";
						 }
					}
				}
			}
		}
}

function fnSumOfEopPnLYTD(size,mnthId,Id){
	var value=document.getElementById('MonthPL'+Id+mnthId+'').value
	var checkExistVal=0;
	 var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthPL'+Id+mnthId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('MonthPL'+Id+mnthId+'').value=document.getElementById('sesMonthPL'+Id+mnthId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if ((document.getElementById('MonthPL'+Id+i+'').value==0) || (document.getElementById('MonthPL'+Id+i+'').value===undefined) || (document.getElementById('MonthPL'+Id+i+'').value=="") || (!stringHasValue(document.getElementById('MonthPL'+Id+i+'').value))){
		}else{
			cnt="1";
			checkExistVal=checkExistVal+1;
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthPL'+Id+mnthId+'').value=document.getElementById('sesMonthPL'+Id+mnthId+'').value;
		return false;
	}
	    var sizeExistsVal=arrayRowLength-checkExistVal;
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesMonthPL'+Id+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthPL'+Id+mnthId+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthPL'+Id+mnthId+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthPL'+Id+i+'').value==0) || (document.getElementById('MonthPL'+Id+i+'').value===undefined) || (document.getElementById('MonthPL'+Id+i+'').value=="") || (!stringHasValue(document.getElementById('MonthPL'+Id+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthPL'+Id+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthPL'+Id+i+'').value=calcValue;
						 }else{
							document.getElementById('MonthPL'+Id+i+'').value="";
							document.getElementById('sesMonthPL'+Id+i+'').value="";
						 }
					}
				}
			}
		}
}


function fnSumOfEopAvg(size,mnthId){

	var cnt="0";
	var value=document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value=document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if ((document.getElementById('MonthAverage'+i+mnthId+'').value==0) || (document.getElementById('MonthAverage'+i+mnthId+'').value===undefined) || (document.getElementById('MonthAverage'+i+mnthId+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+i+mnthId+'').value))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value=document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=0;
			  $("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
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
				var existiongValue=document.getElementById('sesMonthAverage'+i+mnthId+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+mnthId+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthAverage'+i+mnthId+'').value==0) || (document.getElementById('MonthAverage'+i+mnthId+'').value===undefined) || (document.getElementById('MonthAverage'+i+mnthId+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+i+mnthId+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthAverage'+i+mnthId+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthAverage'+i+mnthId+'').value=calcValue;
						 }else{
							document.getElementById('MonthAverage'+i+mnthId+'').value="";
							document.getElementById('sesMonthAverage'+i+mnthId+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
					 }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthAverage'+i+mnthId+'').value=fnAddComma1(value1.toFixed(2),2);
						document.getElementById('sesMonthAverage'+i+mnthId+'').value=value1;
					 }else{
						document.getElementById('MonthAverage'+i+mnthId+'').value="";
						document.getElementById('sesMonthAverage'+i+mnthId+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('AvgMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
					 }
				}	
			}
			document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+mnthId+'').value=value;
}

function fnSumOfEopMRL(size,mnthId){

	var cnt="0";
	var value=document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value=document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if ((document.getElementById('MonthEop'+i+mnthId+'').value==0) || (document.getElementById('MonthEop'+i+mnthId+'').value===undefined) || (document.getElementById('MonthEop'+i+mnthId+'').value=="") || (!stringHasValue(document.getElementById('MonthEop'+i+mnthId+'').value))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value=document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=0;
			  $("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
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
				var existiongValue=document.getElementById('sesMonthEop'+i+mnthId+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+mnthId+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthEop'+i+mnthId+'').value==0) || (document.getElementById('MonthEop'+i+mnthId+'').value===undefined) || (document.getElementById('MonthEop'+i+mnthId+'').value=="") || (!stringHasValue(document.getElementById('MonthEop'+i+mnthId+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthEop'+i+mnthId+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthEop'+i+mnthId+'').value=calcValue;
						 }else{
							document.getElementById('MonthEop'+i+mnthId+'').value="";
							document.getElementById('sesMonthEop'+i+mnthId+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
					 }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthEop'+i+mnthId+'').value=fnAddComma1(value1.toFixed(2),2);
						document.getElementById('sesMonthEop'+i+mnthId+'').value=value1;
					 }else{
						document.getElementById('MonthEop'+i+mnthId+'').value="";
						document.getElementById('sesMonthEop'+i+mnthId+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
					 }
				}	
			}
			document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+mnthId+'').value=value;
}

function fnSumOfEopTcnt(size,mnthId){

	var cnt="0";
	var value=document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value=document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if ((document.getElementById('MonthTranCnt'+i+mnthId+'').value==0) || (document.getElementById('MonthTranCnt'+i+mnthId+'').value===undefined) || (document.getElementById('MonthTranCnt'+i+mnthId+'').value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+i+mnthId+'').value))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value=document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=0;
			  $("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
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
				var existiongValue=document.getElementById('sesMonthTranCnt'+i+mnthId+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+mnthId+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthTranCnt'+i+mnthId+'').value==0) || (document.getElementById('MonthTranCnt'+i+mnthId+'').value===undefined) || (document.getElementById('MonthTranCnt'+i+mnthId+'').value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+i+mnthId+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthTranCnt'+i+mnthId+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthTranCnt'+i+mnthId+'').value=calcValue;
						 }else{
							document.getElementById('MonthTranCnt'+i+mnthId+'').value="";
							document.getElementById('sesMonthTranCnt'+i+mnthId+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
					 }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthTranCnt'+i+mnthId+'').value=fnAddComma1(value1.toFixed(2),2);
						document.getElementById('sesMonthTranCnt'+i+mnthId+'').value=value1;
					 }else{
						document.getElementById('MonthTranCnt'+i+mnthId+'').value="";
						document.getElementById('sesMonthTranCnt'+i+mnthId+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('TcntMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
					 }
				}	
			}
			document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+mnthId+'').value=value;
}

function fnSumOfEopTvol(size,mnthId){

	var cnt="0";
	var value=document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value
	
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value=document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if ((document.getElementById('MonthTranVol'+i+mnthId+'').value==0) || (document.getElementById('MonthTranVol'+i+mnthId+'').value===undefined) || (document.getElementById('MonthTranVol'+i+mnthId+'').value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+i+mnthId+'').value))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value=document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+mnthId+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=0;
			  $("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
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
				var existiongValue=document.getElementById('sesMonthTranVol'+i+mnthId+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+mnthId+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthTranVol'+i+mnthId+'').value==0) || (document.getElementById('MonthTranVol'+i+mnthId+'').value===undefined) || (document.getElementById('MonthTranVol'+i+mnthId+'').value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+i+mnthId+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthTranVol'+i+mnthId+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthTranVol'+i+mnthId+'').value=calcValue;
						 }else{
							document.getElementById('MonthTranVol'+i+mnthId+'').value="";
							document.getElementById('sesMonthTranVol'+i+mnthId+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
					 }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthTranVol'+i+mnthId+'').value=fnAddComma1(value1.toFixed(2),2);
						document.getElementById('sesMonthTranVol'+i+mnthId+'').value=value1;
					 }else{
						document.getElementById('MonthTranVol'+i+mnthId+'').value="";
						document.getElementById('sesMonthTranVol'+i+mnthId+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('TvolMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
					 }
				}	
			}
			document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+mnthId+'').value=value;
}

function fnComputeMRLEop(size,mnthId){
	  var rowSize = size+parseInt(2);
	  for(var j=0;j<visionPlanDataACSize;j++){
	    var tot=0;
			for(var i=0;i<=visionPlanProdACSize ;i++){
				if(document.getElementById('MonthEop'+i+j+'')){ 	
					if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					  var Inval=document.getElementById('sesMonthEop'+i+j+'').value;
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
		   		 document.getElementById('EopMonthmrl'+visionPlanProdACSize+j+'').value=fnAddComma1(tot.toFixed(2),2);
		 		 document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+j+'').value=tot;
			 }else{
			   	 document.getElementById('EopMonthmrl'+visionPlanProdACSize+j+'').value="";
			 	 document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+j+'').value="";
		 	 }
	  }
}

/* 
function fnComputeMRLEop(size,mnthId){
	  var tot=0;
	  for(var i=0;i<visionPlanProdACSize;i++){
			if(document.getElementById('MonthEop'+i+mnthId+'')){ 	
				if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
				  var Inval=document.getElementById('sesMonthEop'+i+mnthId+'').value;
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
		alert("tot:"+tot);
	if(tot!="0"){
   		 document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(tot.toFixed(2),2);
 		 document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+mnthId+'').value=tot;
	 }else{
	   	 document.getElementById('EopMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
	 	 document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
 	 }
} */

function eopCopyCellValueAsc(column,value,size,mnthId){
	for(var col = mnthId; col<=size;col++){
	 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthEop'+column+col+'').value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthEop'+column+col+'').value=value;
	   	   }else{
				document.getElementById('MonthEop'+column+col+'').value="";
				document.getElementById('sesMonthEop'+column+col+'').value="";
		  }
    }
}
function eopCopyCellValueDesc(column,value,size,mnthId){
	 for(var col = mnthId; col >= 0; col--){ 
	     var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthEop'+column+col+'').value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthEop'+column+col+'').value=value;
	   	   }else{
				document.getElementById('MonthEop'+column+col+'').value="";
				document.getElementById('sesMonthEop'+column+col+'').value="";
		  }
    }
}
function eopCellValueAscByPercent(column,value,size,mnthId,operation){
	var value1 = 0.00;
	for(var col = mnthId; col<=size;col++){
	 	 var calVal = 0.00;
		 if ((document.getElementById('MonthEop'+column+col+'').value==0) || (document.getElementById('MonthEop'+column+col+'').value===undefined) || (document.getElementById('MonthEop'+column+col+'').value=="") || (!stringHasValue(document.getElementById('MonthEop'+column+col+'').value))){
		 }else{
			 var sesVal = document.getElementById('sesMonthEop'+column+col+'').value;
				value1 = (Number(sesVal)*Number(value))/100;
				if(operation == "+")
					calVal=  Number(sesVal) + value1;
				else
					calVal=  Number(sesVal) - value1;
					calVal = setPrecision(calVal);
				 var valueCh1=calVal.toString();
				   valueCh1=fnAddComma1(valueCh1,2);
				   valueCh1=valueCh1.replace(/\,./g,'');
				if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false)){
					document.getElementById('MonthEop'+column+col+'').value =  fnAddComma1(Number(calVal).toFixed(2),2);
					document.getElementById('sesMonthEop'+column+col+'').value =calVal;
				}else{
					document.getElementById('MonthEop'+column+col+'').value = "";
					document.getElementById('sesMonthEop'+column+col+'').value = "";
				}
		 }
 	 }
}
function eopCellValueDescByPercent(column,value,size,mnthId,operation){
	var value1 = 0.00;
	  for (var col = mnthId+1; --col>=0;){
		var calVal = 0.00;
		if ((document.getElementById('MonthEop'+column+col+'').value==0) || (document.getElementById('MonthEop'+column+col+'').value===undefined) || (document.getElementById('MonthEop'+column+col+'').value=="") || (!stringHasValue(document.getElementById('MonthEop'+column+col+'').value))){
		}else{
			var sesVal = document.getElementById('sesMonthEop'+column+col+'').value;
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			 var valueCh1=calVal.toString();
			   valueCh1=fnAddComma1(valueCh1,2);
			   valueCh1=valueCh1.replace(/\,./g,'');
			if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthEop'+column+col+'').value = fnAddComma1(Number(calVal).toFixed(2),2);
				document.getElementById('sesMonthEop'+column+col+'').value = calVal;
			}else{
				document.getElementById('MonthEop'+column+col+'').value = "";
				document.getElementById('sesMonthEop'+column+col+'').value = "";
			}
		}
	}
} 

function ComputecalcFormalaTemplate1(size){
	 for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=visionPlanProdACSize;
		 for(var i=1;i<=rowSize;i++){
				   var datacalctype=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
			   	   var datacalcformula=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
			   	   var productRowId=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
			   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
		   				var arry = datacalcformula.split(",");
		   				 	   	var tot=0;
			   					 for(var k=0;k<arry.length;k++){
								 	 var v=arry[k].trim();
								 	 var col=v-1;
										 var Inval=document.getElementById('sesMonthEop'+col+L+'').value;
										 if(stringHasValue(Inval) && Inval!="0"){
								  			 Inval=Inval.replace(/\,/g,''); 
								  			 Inval =parseFloat(Inval);
										  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
										  			 tot += Inval;
										  		} 
									     }
				  				    }
				  			  var pRowId=productRowId.split("mrlProductType");
					  		  if(tot!="0"){
							   	 document.getElementById('MonthEop'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
							 	 document.getElementById('sesMonthEop'+pRowId[1]+L+'').value=tot;
							 }else{
							   	 document.getElementById('MonthEop'+pRowId[1]+L+'').value="";
							 	 document.getElementById('sesMonthEop'+pRowId[1]+L+'').value="";
						 	 }  
				  		 }
		   		 }
	  }
}

function fnComputeYTDEop(size){

	var rowSize=visionPlanProdACSize;
		for(var i=1;i<=rowSize;i++){
			 var tot=0;
			 var cntValExists=0;
			 var counter = 0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
				   var datamrltype=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-mrltype');
			   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			   	   /*MrlType - 10 (Non EMpty Value in last month)*/
			   	   if(datamrltype=="10"){
						 var Inval=document.getElementById('sesMonthEop'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot = Inval;
						  		} 
					     }
				   /*MrlType - 20 (Aggregate Value)*/	     
		  		   }else if(datamrltype=="20"){
			  		   	var ch=datarownum+L;
			  		   	var ch1=datarownum+size;
			  		   	if(ch!=ch1){
				  		    var Inval=document.getElementById('sesMonthEop'+datarownum+L+'').value;
							 if(stringHasValue(Inval) && Inval!="0"){
					  			 Inval=Inval.replace(/\,/g,''); 
					  			 Inval =parseFloat(Inval);
							  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
							  			 tot += Inval;
							  		} 
						     }
						   }
				   /*MrlType - 30 (Average Value)*/	     
		  		   }else if(datamrltype=="30"){
		  		   		var ch=datarownum+L;
			  		   	var ch1=datarownum+size;
			  		   	if(ch!=ch1){
			  		   		 var Inval=document.getElementById('sesMonthEop'+datarownum+L+'').value;
								 if(stringHasValue(Inval) && Inval!="0"){
						  			 Inval=Inval.replace(/\,/g,''); 
						  			 Inval =parseFloat(Inval);
								  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
								  			 tot += Inval;
								  			 counter++;                
								  		} 
							     }
				  		   }
		  		  		}
	  			}
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(datamrltype=="30"){
	  				tot=tot/counter;
	  			}
	  			if(document.getElementById('MonthEop'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('MonthEop'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthEop'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('MonthEop'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthEop'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
	  }
		 var tot=0;
		 for(var L=0;L<visionPlanProdACSize;L++){
			 var datacalctype=$("#mrlProductType"+L+"").attr('data-calctype');
		   	 var datacalcformula=$("#mrlProductType"+L+"").attr('data-calcformala');
	   		 	if(datacalctype=="L"){
				 var Inval=document.getElementById('MonthEop'+L+visionPlanDataACSize+'').value;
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
			 tot=replaceingComma(tot);
		     document.getElementById('EopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot);
		     document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		     
		 }else{
		   	 document.getElementById('EopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesEopMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 	 }
		  
}

/********************************************** Compute Average ***************************/

function fnAverageCalc(obj,col,size,mnthId,rowDef){
	var value=obj.value;
	if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0){
		value = value.replace(">","");
		value = value.replace("%","");
		value = value.replace("-","");
		avgCellValueAscByPercent(col,value,size,mnthId,"-");
	}else if(value.indexOf('>')>=0 && value.indexOf('%')>=0){
		value = value.replace(">","");
		value = value.replace("%","");
		avgCellValueAscByPercent(col,value,size,mnthId,"+");
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0){
		value = value.replace("<","");
		value = value.replace("%","");
		value = value.replace("-","");
		avgCellValueDescByPercent(col,value,size,mnthId,"-");
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0){
		value = value.replace("<","");
		value = value.replace("%","");
		avgCellValueDescByPercent(col,value,size,mnthId,"+");
	}else if(value.indexOf('>')>=0){
		value = value.replace(">","");
		avgCopyCellValueAsc(col,value,size,mnthId);
	}else if(value.indexOf('<')>=0){
		value = value.replace("<","");
		avgCopyCellValueDesc(col,value,size,mnthId);
	}else if( (value=='' || value===undefined) && rowDef!="MRL" && rowDef!="AvgYTD"){
		document.getElementById('MonthAverage'+col+mnthId+'').value=document.getElementById('sesMonthAverage'+col+mnthId+'').value;
		return false;
	}else if((value=="0") && rowDef!="MRL" && rowDef!="AvgYTD"){
		var sesM=document.getElementById('sesMonthAverage'+col+mnthId+'').value;
		if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
			document.getElementById('MonthAverage'+col+mnthId+'').value="";
		}else{
			document.getElementById('MonthAverage'+col+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="AvgYTD"){
		if(stringHasValue(value) && value.indexOf('0')=="0"){
			ComputeavgcalcFormalaTemplate1(size);
			//fnComputeYTDAvg(size);
			return false;
		}

		if(!fnValidateTempA('MonthAverage',value,col,mnthId)){
			ComputeavgcalcFormalaTemplate1(size);
			interestRateCaculations(size);
			poolCaculations(size);
			spreadCaculations(size);
			fnComputeYTDAvgTotal(size);
			fnComputeMRLAvg(size,mnthId);
			fnComputeMRLPool(size,mnthId);
			mrlTotal(size,mnthId,'Avg',col);
			return false;
		}
		
		 var valueCh1=value.toString();
		     valueCh1=valueCh1.replace(/\./g,'');
		     valueCh1=replaceingComma(valueCh1);
			 if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthAverage'+col+mnthId+'').value=fnAddComma1(value,2);
				if(mnthId!=visionPlanDataACSize){
					document.getElementById('sesMonthAverage'+col+mnthId+'').value=fnAddComma1(value,2);
				}
			 }else{
				document.getElementById('MonthAverage'+col+mnthId+'').value="";
				document.getElementById('sesMonthAverage'+col+mnthId+'').value="";
			 }
	}

	if(mnthId==visionPlanDataACSize){
		 var cnt="0";
		 for (var i=0; i<size;i++){
			if ((document.getElementById('MonthAverage'+col+i+'').value==0) || (document.getElementById('MonthAverage'+col+i+'').value===undefined) || (document.getElementById('MonthAverage'+col+i+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+col+i+'').value))){
			}else{
				cnt="1";
			}
		}
		if(cnt>=1){
			fnSumOfEopAvgYTD(size,mnthId,col);
			document.getElementById('sesMonthAverage'+col+mnthId+'').value=document.getElementById('MonthAverage'+col+mnthId+'').value;
			mrlTotal(size,mnthId,'Avg',col);
			ComputeavgcalcFormalaTemplate1(size);
			interestRateCaculations(size);
			poolCaculations(size);
			spreadCaculations(size);
			 fnComputeYTDAvgTotal(size);
			fnComputeMRLAvg(size,mnthId);
			fnComputeMRLPool(size,mnthId);
			var tot=0;
			for(var i=0;i<visionPlanDataACSize;i++){
				if(document.getElementById('AvgMonthmrl'+visionPlanProdACSize+i+'')){
					  var Inval=document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+i+'').value;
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
	   			 document.getElementById('AvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
	 			 document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
			 }else{
			   	 document.getElementById('AvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
			 	 document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
			}
		}else{
			document.getElementById('MonthAverage'+col+mnthId+'').value='';
		}
		return false;
	}else{
		ComputeavgcalcFormalaTemplate1(size);
		interestRateCaculations(size);
		poolCaculations(size);
		spreadCaculations(size);
		fnComputeYTDAvgTotal(size);
		fnComputeMRLAvg(size,mnthId);
		fnComputeMRLPool(size,mnthId);
		mrlTotal(size,mnthId,'Avg',col);
		return false;
	}

}

function fnComputeMRLAvg(size,mnthId){
	  var rowSize = size+parseInt(2);
	  for(var j=0;j<visionPlanDataACSize;j++){
	    var tot=0;
			for(var i=0;i<=visionPlanProdACSize ;i++){
				if(document.getElementById('MonthAverage'+i+j+'')){ 	
					if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					  var Inval=document.getElementById('sesMonthAverage'+i+j+'').value;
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
		   		 document.getElementById('AvgMonthmrl'+visionPlanProdACSize+j+'').value=fnAddComma1(tot.toFixed(2),2);
		 		 document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+j+'').value=tot;
			 }else{
			   	 document.getElementById('AvgMonthmrl'+visionPlanProdACSize+j+'').value="";
			 	 document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+j+'').value="";
		 	 }
	  }

	/*   var tot=0;
		 for(var L=0;L<visionPlanProdACSize;L++){
			 var datacalctype=$("#mrlProductType"+L+"").attr('data-calctype');
		   	 var datacalcformula=$("#mrlProductType"+L+"").attr('data-calcformala');
	   		 	if(datacalctype=="L"){
				 var Inval=document.getElementById('MonthAverage'+L+arrayMonthLength+'').value;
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
			 tot=replaceingComma(tot);
		     document.getElementById('AvgMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value=fnAddComma1(tot);
		     document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value=tot;
		     
		 }else{
		   	 document.getElementById('AvgMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value="";
		 	 document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value="";
	 	 } */
}
function fnComputeMRLPool(size,mnthId){

	 var rowSize = size+parseInt(2);
	  for(var j=0;j<visionPlanDataACSize;j++){
	    var tot=0;
			for(var i=0;i<=visionPlanProdACSize ;i++){
				if(document.getElementById('MonthPool'+i+j+'')){ 	
					if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					  var Inval=document.getElementById('sesMonthPool'+i+j+'').value;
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
		   		 document.getElementById('PoolMonthmrl'+visionPlanProdACSize+j+'').value=fnAddComma1(tot.toFixed(2),2);
		 		 document.getElementById('sesPoolMonthmrl'+visionPlanProdACSize+j+'').value=tot;
			 }else{
			   	 document.getElementById('PoolMonthmrl'+visionPlanProdACSize+j+'').value="";
			 	 document.getElementById('sesPoolMonthmrl'+visionPlanProdACSize+j+'').value="";
		 	 }
	  }

	/*   var tot=0;
		 for(var L=0;L<visionPlanProdACSize;L++){
			 var datacalctype=$("#mrlProductType"+L+"").attr('data-calctype');
		   	 var datacalcformula=$("#mrlProductType"+L+"").attr('data-calcformala');
	   		 	if(datacalctype=="L"){
				 var Inval=document.getElementById('MonthPool'+L+arrayMonthLength+'').value;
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
			 tot=replaceingComma(tot);
		     document.getElementById('PoolMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value=fnAddComma1(tot);
		     document.getElementById('sesPoolMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value=tot;
		     
		 }else{
		   	 document.getElementById('PoolMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value="";
		 	 document.getElementById('sesPoolMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value="";
	 	 } */
}

function fnComputeYTDAvgTotal(size){
	var rowSize=visionPlanProdACSize;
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
				
			/*Compute YTD Average*/		 
		 	for(var L=0;L<visionPlanDataACSize;L++){
			 	if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
			   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			 	}else{
			 		var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			 	}
			   	   if(document.getElementById('sesMonthAverage'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthAverage'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 avgTotal += Inval;
						  		} 
					     }
				   }
			}
			
   		 	/*Compute YTD POOL*/		
		 	 for(var L=0;L<visionPlanDataACSize;L++){
		 			if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}else{
				 		var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}
			   	   if(document.getElementById('sesMonthPool'+datarownum+L+'')){
			   	   	 var Inval=document.getElementById('sesMonthPool'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 poolTotal += Inval;
						  		} 
					     }
				   }
			}
			poolTotal = (isNaN(poolTotal) || poolTotal == 0.00) ? "" : fnAddComma1(poolTotal.toString());
			document.getElementById('MonthPool'+datarownum+visionPlanDataACSize+'').value =poolTotal;
    		if(document.getElementById('MonthPool'+datarownum+visionPlanDataACSize+'').value =="0.00"){
   				document.getElementById('MonthPool'+datarownum+visionPlanDataACSize+'').value ="";
   			}
   			document.getElementById('sesMonthPool'+datarownum+visionPlanDataACSize+'').value = poolYtd;
   	
  		 	/*Compute YTD P&L*/		
		 	 for(var L=0;L<visionPlanDataACSize;L++){
		 		if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}else{
				 		var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}
			   	   if(document.getElementById('sesMonthPL'+datarownum+L+'')){
			   	   	 var Inval=document.getElementById('sesMonthPL'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 pnlTotal += Inval;
						  		} 
					     }
				   }
			}
			pnlTotal = (isNaN(pnlTotal) || pnlTotal == 0.00) ? "" : fnAddComma1(pnlTotal.toString());
			document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value =pnlTotal;
    		if(document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value =="0.00"){
   				document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value ="";
   			}
   			document.getElementById('sesMonthPL'+datarownum+visionPlanDataACSize+'').value = pnlTotal;
   	
			/*Compute YTD Trans Cnt*/		
		 	 for(var L=0;L<visionPlanDataACSize;L++){
		 		if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}else{
				 	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}
			   	   if(document.getElementById('sesMonthTranCnt'+datarownum+L+'')){
			   	   	 var Inval=document.getElementById('sesMonthTranCnt'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tcountTotal += Inval;
						  		} 
					     }
				   }
			}
			tcountTotal = (isNaN(tcountTotal) || tcountTotal == 0.00) ? "" : fnAddComma1(tcountTotal.toString());
			document.getElementById('MonthTranCnt'+datarownum+visionPlanDataACSize+'').value =tcountTotal;
    		if(document.getElementById('MonthTranCnt'+datarownum+visionPlanDataACSize+'').value =="0.00"){
   				document.getElementById('MonthTranCnt'+datarownum+visionPlanDataACSize+'').value ="";
   			}
   			document.getElementById('sesMonthTranCnt'+datarownum+visionPlanDataACSize+'').value = tcountTotal;
   	
   			/*Compute YTD Trans Vol*/		
		 	 for(var L=0;L<visionPlanDataACSize;L++){
		 		if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}else{
				 	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}
			   	   if(document.getElementById('sesMonthTranVol'+datarownum+L+'')){
			   	   	 var Inval=document.getElementById('sesMonthTranVol'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tvolumeTotal += Inval;
						  		} 
					     }
				   }
			}
			tvolumeTotal = (isNaN(tvolumeTotal) || tvolumeTotal == 0.00) ? "" : fnAddComma1(tvolumeTotal.toString());
			document.getElementById('MonthTranVol'+datarownum+visionPlanDataACSize+'').value =tvolumeTotal;
    		if(document.getElementById('MonthTranVol'+datarownum+visionPlanDataACSize+'').value =="0.00"){
   				document.getElementById('MonthTranVol'+datarownum+visionPlanDataACSize+'').value ="";
   			}
   			document.getElementById('sesMonthTranVol'+datarownum+visionPlanDataACSize+'').value = tvolumeTotal;
   	
			var sumOfMths=0;
			var noOfDaysInYear=0;
			
			/*Compute Sum Of Months*/		
		 	 for(var L=0;L<visionPlanDataACSize+1;L++){
		 		if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}else{
				 	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}
			   	    	noOfDaysInYear=$("#mrlProductType"+datarownum+"").attr('data-daysinyear');
				   	if(document.getElementById('MonthAverage'+datarownum+L+'')){
				   		var avg=document.getElementById('MonthAverage'+datarownum+L+'').value;
				   	     if(stringHasValue(avg)){
			   	   			var LVal=L+parseInt(3);
			   	   				var mVal= $("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th:nth-child("+LVal+")").attr('data-noOfDaysInMnth');
			   	   				if(isNaN(mVal)==false){
			   	   			 	 	sumOfMths += Number(mVal);
			   	   			 	 }
		   	   			 }
	   	   			 }
			}
			
   			var poolRate = 0.00;
   			 for(var L=0;L<visionPlanDataACSize;L++){
   				if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}else{
				 		  var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}
			   	   var sizeExistsAvgVal=0
					 for(var L=0;L<visionPlanDataACSize;L++){
						 if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
						   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
						 	}else{
						 		  var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
						 	}
						if ((document.getElementById('MonthAverage'+datarownum+L+'').value==0) || (document.getElementById('MonthAverage'+datarownum+L+'').value===undefined) || (document.getElementById('MonthAverage'+datarownum+L+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+datarownum+L+'').value))){
						}else{
							var excnt=1;
							sizeExistsAvgVal +=excnt;
						}
					}
			   	   
			   	   if(avgTotal>=0){
		  			 var valueCh1=avgTotal.toString();
					     valueCh1=valueCh1.replace(/\./g,'');
					     valueCh1=replaceingComma(valueCh1);
					     avgTotal =avgTotal/sizeExistsAvgVal;
					     
		  				if(document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'')){
					  		if(avgTotal!="0" && isNaN(valueCh1)==false && isNaN(avgTotal)==false){
							   	 document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(avgTotal.toFixed(2),2);
							 	 document.getElementById('sesMonthAverage'+datarownum+visionPlanDataACSize+'').value=avgTotal;
							 }else{
							   	 document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value="";
							 	 document.getElementById('sesMonthAverage'+datarownum+visionPlanDataACSize+'').value="";
						 	 } 
						 }
					}	 	 
					 	 
			if(document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'')){
				var avg=document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value;
				if(avg!=""){
					var avgYtd = replaceingComma(document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value);
					var poolYtd = replaceingComma(document.getElementById('MonthPool'+datarownum+visionPlanDataACSize+'').value);
					if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
					   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
					 	}else{
					 		  var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
					 	}
					
				   	if(avgYtd && avgYtd.indexOf("-") == 0){
						poolRate = ((Number(poolYtd)/Number(avgYtd))*(noOfDaysInYear/sumOfMths));
						poolRate = poolRate*100;
						poolRate = setPrecision(poolRate);
						document.getElementById('MonthPoolRate'+datarownum+visionPlanDataACSize+'').value = fnAddComma1(poolRate.toString());
					}else{
						poolRate = (Number(poolYtd)/Number(avgYtd))*(noOfDaysInYear/sumOfMths);
						poolRate = poolRate*100;
						poolRate = setPrecision(poolRate);
						document.getElementById('MonthPoolRate'+datarownum+visionPlanDataACSize+'').value = fnAddComma1(poolRate.toString());
					}
					//document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value = replaceingComma(document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value);
					//document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value = replaceingComma(document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value);
					
					var interstRate =((Number(document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value)/Number(document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value))*noOfDaysInYear/sumOfMths)*100;
					document.getElementById('MonthcustRate'+datarownum+visionPlanDataACSize+'').value = (isNaN(interstRate) || interstRate == 0.00) ? "" : fnAddComma1(interstRate.toString());
					var sprad = 0;
						if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+L+") > td").length>0){
					   	   var datamrltype=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+L+") > td").attr('data-mrltype');
					 	}else{
					 		var datamrltype=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-mrltype');
					 	}
				 	
					if(datamrltype == "10") sprad = interstRate -  poolRate
					else sprad = poolRate - interstRate;
					document.getElementById('Monthspread'+datarownum+visionPlanDataACSize+'').value = (isNaN(sprad) || sprad == 0.00) ? "" : fnAddComma1(sprad.toString());
				}
			 }
		 }
	  }
}

function fnComputeYTDAvg(size,col,value){
	 var cnt="0";
	 var sizeExistsVal=0;
	 for(var L=0;L<visionPlanDataACSize;L++){
		if ((document.getElementById('MonthAverage'+col+L+'').value==0) || (document.getElementById('MonthAverage'+col+L+'').value===undefined) || (document.getElementById('MonthAverage'+col+L+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+col+L+'').value))){
		}else{
			cnt="1";
			var excnt=1;
			sizeExistsVal +=excnt;
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthAverage'+col+size+'').value=document.getElementById('sesMonthAverage'+col+size+'').value;
		return false;
	}
	
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		size=size+parseInt(1);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesMonthAverage'+col+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthAverage'+col+size+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthAverage'+col+size+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthAverage'+col+i+'').value==0) || (document.getElementById('MonthAverage'+col+i+'').value===undefined) || (document.getElementById('MonthAverage'+col+i+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+col+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthAverage'+col+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthAverage'+col+i+'').value=calcValue;
						 }else{
							document.getElementById('MonthAverage'+col+i+'').value="";
							document.getElementById('sesMonthAverage'+col+i+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthAverage'+col+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					   }else{
							document.getElementById('MonthAverage'+col+size+'').value="";
					  }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthAverage'+col+i+'').value=fnAddComma1(value1.toFixed(2),2);
						document.getElementById('sesMonthAverage'+col+i+'').value=value1;
					 }else{
						document.getElementById('MonthAverage'+col+i+'').value="";
						document.getElementById('sesMonthAverage'+col+i+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthAverage'+col+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthAverage'+col+size+'').value="";
					 }
				}	
			}
			document.getElementById('sesMonthAverage'+col+size+'').value=value;
}

function avgCopyCellValueAsc(column,value,size,mnthId){
	for(var col = mnthId; col<=size;col++){
	 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthAverage'+column+col+'').value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthAverage'+column+col+'').value=value;
	   	   }else{
				document.getElementById('MonthAverage'+column+col+'').value="";
				document.getElementById('sesMonthAverage'+column+col+'').value="";
		  }
    }
}

function avgCopyCellValueDesc(column,value,size,mnthId){
	 for(var col = mnthId; col >= 0; col--){ 
	     var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthAverage'+column+col+'').value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthAverage'+column+col+'').value=value;
	   	   }else{
				document.getElementById('MonthAverage'+column+col+'').value="";
				document.getElementById('sesMonthAverage'+column+col+'').value="";
		  }
    }
}
function avgCellValueAscByPercent(column,value,size,mnthId,operation){
	var value1 = 0.00;
	for(var col = mnthId; col<=size;col++){
	 	 var calVal = 0.00;
		 if ((document.getElementById('MonthAverage'+column+col+'').value==0) || (document.getElementById('MonthAverage'+column+col+'').value===undefined) || (document.getElementById('MonthAverage'+column+col+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+column+col+'').value))){
		 }else{
			 var sesVal = document.getElementById('sesMonthAverage'+column+col+'').value;
				value1 = (Number(sesVal)*Number(value))/100;
				if(operation == "+")
					calVal=  Number(sesVal) + value1;
				else
					calVal=  Number(sesVal) - value1;
					calVal = setPrecision(calVal);
				 var valueCh1=calVal.toString();
				   valueCh1=fnAddComma1(valueCh1,2);
				   valueCh1=valueCh1.replace(/\,./g,'');
				if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false)){
					document.getElementById('MonthAverage'+column+col+'').value =  fnAddComma1(Number(calVal).toFixed(2),2);
					document.getElementById('sesMonthAverage'+column+col+'').value =calVal;
				}else{
					document.getElementById('MonthAverage'+column+col+'').value = "";
					document.getElementById('sesMonthAverage'+column+col+'').value = "";
				}
		 }
 	 }
}
function avgCellValueDescByPercent(column,value,size,mnthId,operation){
	var value1 = 0.00;
	  for (var col = mnthId+1; --col>=0;){
		var calVal = 0.00;
		if ((document.getElementById('MonthAverage'+column+col+'').value==0) || (document.getElementById('MonthAverage'+column+col+'').value===undefined) || (document.getElementById('MonthAverage'+column+col+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+column+col+'').value))){
		}else{
			var sesVal = document.getElementById('sesMonthAverage'+column+col+'').value;
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			 var valueCh1=calVal.toString();
			   valueCh1=fnAddComma1(valueCh1,2);
			   valueCh1=valueCh1.replace(/\,./g,'');
			if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthAverage'+column+col+'').value = fnAddComma1(Number(calVal).toFixed(2),2);
				document.getElementById('sesMonthAverage'+column+col+'').value = calVal;
			}else{
				document.getElementById('MonthAverage'+column+col+'').value = "";
				document.getElementById('sesMonthAverage'+column+col+'').value = "";
			}
		}
	}
} 
function ComputeavgcalcFormalaTemplate1(size){
	 for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=visionPlanProdACSize;
		 for(var i=1;i<=rowSize;i++){
				   var datacalctype=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
			   	   var datacalcformula=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
			   	   var productRowId=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
			   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
		   				var arry = datacalcformula.split(",");
		   				 	   	var tot=0;
			   					 for(var k=0;k<arry.length;k++){
								 	 var v=arry[k].trim();
								 	 var col=v-1;
										 var Inval=document.getElementById('sesMonthAverage'+col+L+'').value;
										 if(stringHasValue(Inval) && Inval!="0"){
								  			 Inval=Inval.replace(/\,/g,''); 
								  			 Inval =parseFloat(Inval);
										  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
										  			 tot += Inval;
										  		} 
									     }
				  				    }
				  				    
				  			  var pRowId=productRowId.split("mrlProductType");
					  		  if(tot!="0"){
							   	 document.getElementById('MonthAverage'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
							 	 document.getElementById('sesMonthAverage'+pRowId[1]+L+'').value=tot;
							 }else{
							   	 document.getElementById('MonthAverage'+pRowId[1]+L+'').value="";
							 	 document.getElementById('sesMonthAverage'+pRowId[1]+L+'').value="";
						 	 }  
				  		 }
		   		 }
	  }
}

function interestRateCaculations(size){
	 var rowSize=visionPlanProdACSize;
	 for(var i=0;i<rowSize;i++){
		 if($("#mrlProductType"+i+"").length > 0){
		  	 var datarownum=i;
		 	 var noOfDaysInYear=$("#mrlProductType"+datarownum+"").attr('data-daysinyear');
		 	 var noOfDaysForMonth=0;
		 	 var interstRate = 0.00;
		 	for(var L=0;L<visionPlanDataACSize+1;L++){
			 	if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").length>0){
					    $("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").each(function(i){
				 			var noOfmnth=$(this).attr('data-noOfmnth');
				 			if(noOfmnth == L){
				 				 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
				 			}
				 		});
				 	}else{
				 		  $("#tab1 > .display > thead > tr > th").each(function(i){
					 			var noOfmnth=$(this).attr('data-noOfmnth');
					 			if(noOfmnth == L){
					 				 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
					 			}
					 		});
				 	}
	    		if(document.getElementById('MonthAverage'+datarownum+L+'').value =="0.00"){
	    			document.getElementById('MonthAverage'+datarownum+L+'').value ="";
	    		}
	    		document.getElementById('sesMonthAverage'+datarownum+L+'').value = document.getElementById('MonthAverage'+datarownum+L+'').value;

	    		if(document.getElementById('MonthPL'+datarownum+L+'').value =="0.00"){
	    			document.getElementById('MonthPL'+datarownum+L+'').value ="";
	    		}
	    		document.getElementById('sesMonthPL'+datarownum+L+'').value = document.getElementById('MonthPL'+datarownum+L+'').value;
	    			
			 	var avg= document.getElementById('MonthAverage'+datarownum+L+'').value;
			 		avg= replaceingComma(avg);
			 	var pnl= document.getElementById('MonthPL'+datarownum+L+'').value;
			 		pnl= replaceingComma(pnl);
			 		
			 	 if(stringHasValue(pnl) && stringHasValue(avg)){
			 	   		 	interstRate =((pnl/avg)*noOfDaysInYear/noOfDaysForMonth)*100;
				 		if(interstRate.toString().indexOf('-')==0) interstRate = Number((interstRate.toString()).replace('-',''));
			    			interstRate = setPrecision(interstRate);
			 	 }
			 	if(document.getElementById('MonthAverage'+datarownum+L+'')){
			 		var avg=document.getElementById('MonthAverage'+datarownum+L+'').value;
			 		
			 		if(stringHasValue(avg) && stringHasValue(pnl)){
			    		document.getElementById('MonthcustRate'+datarownum+L+'').value = isNaN(interstRate) ? "":fnAddComma1(interstRate.toString());
			    		if(document.getElementById('MonthcustRate'+datarownum+L+'').value =="0.00"){
			    			document.getElementById('MonthcustRate'+datarownum+L+'').value ="";
			    		}
			    		document.getElementById('sesMonthcustRate'+datarownum+L+'').value = document.getElementById('MonthcustRate'+datarownum+L+'').value;
			    	}
		    	}
	    	
			 }
		 }
	  } 
 }
	
function poolCaculations(size){
	var poolRate = 0.00;
	 for(var i=0;i<visionPlanProdACSize;i++){
		 if($("#mrlProductType"+i+"").length > 0){
		  	 var datarownum=i;
		 	 var noOfDaysInYear=$("#mrlProductType"+i+"").attr('data-daysinyear');
		 	 var noOfDaysForMonth=0;
		 	for(var L=0;L<visionPlanDataACSize;L++){

		 		if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").length>0){
				    $("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").each(function(i){
			 			var noOfmnth=$(this).attr('data-noOfmnth');
			 			if(noOfmnth == L){
			 				 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
			 			}
			 		});
			 	}else{
			 		  $("#tab1 > .display > thead > tr > th").each(function(i){
				 			var noOfmnth=$(this).attr('data-noOfmnth');
				 			if(noOfmnth == L){
				 				 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
				 			}
				 		});
			 	}
			 	var avg= document.getElementById('sesMonthAverage'+datarownum+L+'').value;
			 		avg= replaceingComma(avg);
			 	var pool= document.getElementById('sesMonthPool'+datarownum+L+'').value;
			 		pool= replaceingComma(pool);

			 	if(isValidNumber(avg)){
			 		var poolRate=0;
					 	if(document.getElementById('sesMonthPoolRate'+datarownum+L+'')){
					 		poolRate= document.getElementById('sesMonthPoolRate'+datarownum+L+'').value;
				 			if(!stringHasValue(poolRate)){
				 				poolRate=0;
				 			}
				 	}
		    		var poolAmount = 0.00;
		    		poolAmount =((poolRate/100)*avg*(noOfDaysForMonth/noOfDaysInYear));
		    		poolAmount.toFixed(2);
		    		poolAmount = setPrecision(poolAmount);
		    		
		    		document.getElementById('MonthPool'+datarownum+L+'').value = isNaN(poolAmount) ? "":fnAddComma1(poolAmount.toString());
		    		if(document.getElementById('MonthPool'+datarownum+L+'').value =="0.00"){
	    				document.getElementById('MonthPool'+datarownum+L+'').value ="";
	    			}
	    			document.getElementById('sesMonthPool'+datarownum+L+'').value = document.getElementById('MonthPool'+datarownum+L+'').value;
	    			
		    		document.getElementById('MonthAverage'+datarownum+L+'').value = isNaN(avg) ? "":fnAddComma1(avg);
		    		if(document.getElementById('MonthAverage'+datarownum+L+'').value =="0.00"){
	    				document.getElementById('MonthAverage'+datarownum+L+'').value ="";
	    			}
	    			document.getElementById('sesMonthAverage'+datarownum+L+'').value = document.getElementById('MonthAverage'+datarownum+L+'').value;
	    			
	    		}
			 }
		 }
	  } 
}
	
function spreadCaculations(size){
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
		 		if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").length>0){
				    $("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > .display > thead > tr > th").each(function(i){
			 			var noOfmnth=$(this).attr('data-noOfmnth');
			 			if(noOfmnth == L){
			 				 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
			 			}
			 		});
			 	}else{
			 		  $("#tab1 > .display > thead > tr > th").each(function(i){
				 			var noOfmnth=$(this).attr('data-noOfmnth');
				 			if(noOfmnth == L){
				 				 noOfDaysForMonth=$(this).attr('data-noOfDaysInMnth');
				 			}
				 		});
			 	}
			 		if(document.getElementById('MonthcustRate'+datarownum+L+'')){
			 			custRate= document.getElementById('MonthcustRate'+datarownum+L+'').value;
			 			custRate= replaceingComma(custRate);
			 		}	

			 		if(document.getElementById('MonthPoolRate'+datarownum+L+'')){
			 			 poolRate= document.getElementById('MonthPoolRate'+datarownum+L+'').value;
			 			 poolRate= replaceingComma(poolRate);
			 		}
			 		/* if(custRate==''){
			 			custRate= 0.00;
			 		}
			 		if(poolRate==''){
			 			poolRate= 0.00;
			 		} */
			 		
			 		if(document.getElementById('MonthAverage'+datarownum+L+'')){
			 			var avg=document.getElementById('MonthAverage'+datarownum+L+'').value;
			 			if(stringHasValue(avg) && stringHasValue(custRate)){
					 	 	if(mrlType=="10"){
					 	 		spread =Number(custRate)-Number(poolRate);
					 	 	}else{
					 	 		spread =Number(poolRate)-Number(custRate);
					 	 	}
					 	 	
					 	 	if(document.getElementById('Monthspread'+datarownum+L+'')){
									document.getElementById('Monthspread'+datarownum+L+'').value =fnAddComma1(spread.toString());
									if(document.getElementById('Monthspread'+datarownum+L+'').value =="0.00"){
				    					document.getElementById('Monthspread'+datarownum+L+'').value ="";
				    				}
			    					document.getElementById('sesMonthspread'+datarownum+L+'').value = document.getElementById('Monthspread'+datarownum+L+'').value;
						 	 	}
					 	 	}
			 		   }
			 		}
		 	}
		 }
 } 

/********************************************** Compute PNL ***************************/

function fnPAndLCalc(obj,col,size,mnthId,rowDef){
	var value=obj.value;
	if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0){
		value = value.replace(">","");
		value = value.replace("%","");
		value = value.replace("-","");
		pnlCellValueAscByPercent(col,value,size,mnthId,"-");
	}else if(value.indexOf('>')>=0 && value.indexOf('%')>=0){
		value = value.replace(">","");
		value = value.replace("%","");
		pnlCellValueAscByPercent(col,value,size,mnthId,"+");
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0){
		value = value.replace("<","");
		value = value.replace("%","");
		value = value.replace("-","");
		pnlCellValueDescByPercent(col,value,size,mnthId,"-");
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0){
		value = value.replace("<","");
		value = value.replace("%","");
		pnlCellValueDescByPercent(col,value,size,mnthId,"+");
	}else if(value.indexOf('>')>=0){
		value = value.replace(">","");
		pnlCopyCellValueAsc(col,value,size,mnthId);
	}else if(value.indexOf('<')>=0){
		value = value.replace("<","");
		pnlCopyCellValueDesc(col,value,size,mnthId);
	}else if( (value=='' || value===undefined) && rowDef!="MRL" && rowDef!="PnlYTD"){
		document.getElementById('MonthPL'+col+mnthId+'').value=document.getElementById('sesMonthPL'+col+mnthId+'').value;
		return false;
	}else if((value=="0") && rowDef!="MRL" && rowDef!="PnlYTD"){
		var sesM=document.getElementById('sesMonthPL'+col+mnthId+'').value;
		if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
			document.getElementById('MonthPL'+col+mnthId+'').value="";
		}else{
			document.getElementById('MonthPL'+col+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="PnlYTD"){
		if(stringHasValue(value) && value.indexOf('0')=="0"){
			ComputepnlcalcFormalaTemplate1(size);
			fnComputeYTDpnl(size);
			return false;
		}
		if(!fnValidateTempA('MonthPL',value,col,mnthId)){
			ComputepnlcalcFormalaTemplate1(size);
			fnComputeYTDpnl(size);
			interestRateCaculations(size);
			poolCaculations(size);
			spreadCaculations(size);
			fnComputeMRLPL(size,mnthId);
			fnComputeYTDAvgTotal(size);
			mrlTotal(size,mnthId,'PL',col);
			return false;
		}
		 var valueCh1=value.toString();
		     valueCh1=valueCh1.replace(/\./g,'');
		     valueCh1=replaceingComma(valueCh1);
			 if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthPL'+col+mnthId+'').value=fnAddComma1(value,2);
				if(mnthId!=visionPlanDataACSize){
					document.getElementById('sesMonthPL'+col+mnthId+'').value=fnAddComma1(value,2);
				}
			 }else{
				document.getElementById('MonthPL'+col+mnthId+'').value="";
				document.getElementById('sesMonthPL'+col+mnthId+'').value="";
			 }
	}

	if(mnthId==visionPlanDataACSize){
		 var cnt="0";
		 for (var i=0; i<size;i++){
			if ((document.getElementById('MonthPL'+col+i+'').value==0) || (document.getElementById('MonthPL'+col+i+'').value===undefined) || (document.getElementById('MonthPL'+col+i+'').value=="") || (!stringHasValue(document.getElementById('MonthPL'+col+i+'').value))){
			}else{
				cnt="1";
			}
		}
		if(cnt>=1){
			fnSumOfEopPnLYTD(size,mnthId,col);
			document.getElementById('sesMonthPL'+col+mnthId+'').value=document.getElementById('MonthPL'+col+mnthId+'').value;
			mrlTotal(size,mnthId,'PL',col);
			ComputepnlcalcFormalaTemplate1(size);
			interestRateCaculations(size);
			poolCaculations(size);
			spreadCaculations(size);
			fnComputeYTDAvgTotal(size);
			fnComputeMRLPL(size,mnthId);
			var tot=0;
			for(var i=0;i<visionPlanDataACSize;i++){
				if(document.getElementById('PLMonthmrl'+visionPlanProdACSize+i+'')){
					  var Inval=document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+i+'').value;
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
	   			 document.getElementById('PLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
	 			 document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
			 }else{
			   	 document.getElementById('PLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
			 	 document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
			}
		}else{
			document.getElementById('MonthPL'+col+mnthId+'').value='';
		}
		return false;
	}else{
		ComputepnlcalcFormalaTemplate1(size);
		fnComputeYTDpnl(size);
		interestRateCaculations(size);
		poolCaculations(size);
		spreadCaculations(size);
		fnComputeMRLPL(size,mnthId);
		fnComputeYTDAvgTotal(size);
		mrlTotal(size,mnthId,'PL',col);
		return false;
	}
	
		/*ComputepnlcalcFormalaTemplate1(size);
		fnComputeYTDpnl(size);
		interestRateCaculations(size);
		spreadCaculations(size);
		fnComputeMRLPL(size,mnthId);
		fnComputeYTDAvgTotal(size);*/
}

function fnComputeMRLPL(size,mnthId){
	  var rowSize = size+parseInt(2);
	  for(var j=0;j<visionPlanDataACSize;j++){
	    var tot=0;
			for(var i=0;i<=visionPlanProdACSize ;i++){
				if(document.getElementById('MonthPL'+i+j+'')){ 	
					if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					  var Inval=document.getElementById('sesMonthPL'+i+j+'').value;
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
		   		 document.getElementById('PLMonthmrl'+visionPlanProdACSize+j+'').value=fnAddComma1(tot.toFixed(2),2);
		 		 document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+j+'').value=tot;
			 }else{
			   	 document.getElementById('PLMonthmrl'+visionPlanProdACSize+j+'').value="";
			 	 document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+j+'').value="";
		 	 }
	  }

	  var tot=0;
		 for(var L=0;L<visionPlanProdACSize;L++){
			 var datacalctype=$("#mrlProductType"+L+"").attr('data-calctype');
		   	 var datacalcformula=$("#mrlProductType"+L+"").attr('data-calcformala');
	   		 	if(datacalctype=="L"){
				 var Inval=document.getElementById('MonthPL'+L+arrayMonthLength+'').value;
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
			 tot=replaceingComma(tot);
		     document.getElementById('PLMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value=fnAddComma1(tot);
		     document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value=tot;
		     
		 }else{
		   	 document.getElementById('PLMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value="";
		 	 document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value="";
	 	 }
}


function fnComputeMRLSpread(size,mnthId){
	  var tot=0;
	  for(var i=0;i<visionPlanProdACSize;i++){
			if(document.getElementById('Monthspread'+i+mnthId+'')){ 	
				if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
				  var Inval=document.getElementById('sesMonthspread'+i+mnthId+'').value;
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
		 document.getElementById('spreadMonthmrl'+visionPlanProdACSize+mnthId+'').value=fnAddComma1(tot.toFixed(2),2);
		 document.getElementById('sesSpreadMonthmrl'+visionPlanProdACSize+mnthId+'').value=tot;
	 }else{
	   	 document.getElementById('spreadMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
	 	 document.getElementById('sesSpreadMonthmrl'+visionPlanProdACSize+mnthId+'').value="";
	 }

	 var tot=0;
	 for(var L=0;L<visionPlanDataACSize;L++){
		 var datacalctype=$("#mrlProductType"+L+"").attr('data-calctype');
	   	 var datacalcformula=$("#mrlProductType"+L+"").attr('data-calcformala');
		 	if(datacalctype=="L"){
			 	if(document.getElementById('sescustRateMonthmrl'+visionPlanProdACSize+L+'')){
					 var Inval=document.getElementById('sescustRateMonthmrl'+visionPlanProdACSize+L+'').value;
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
	     document.getElementById('spreadMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot);
	     document.getElementById('sesSpreadMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
	     
	 }else{
	   	 document.getElementById('spreadMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 	 document.getElementById('sesSpreadMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 }
}


function fnComputeMnthYTDpnl(size,col,value){
	 var cnt="0";
	 var sizeExistsVal=0;
	 for(var L=0;L<visionPlanDataACSize;L++){
		if ((document.getElementById('MonthPL'+col+L+'').value==0) || (document.getElementById('MonthPL'+col+L+'').value===undefined) || (document.getElementById('MonthPL'+col+L+'').value=="") || (!stringHasValue(document.getElementById('MonthPL'+col+L+'').value))){
		}else{
			cnt="1";
			var excnt=1;
			sizeExistsVal +=excnt;
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthPL'+col+size+'').value=document.getElementById('sesMonthPL'+col+size+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		size=size+parseInt(1);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesMonthPL'+col+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthPL'+col+size+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthPL'+col+size+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthPL'+col+i+'').value==0) || (document.getElementById('MonthPL'+col+i+'').value===undefined) || (document.getElementById('MonthPL'+col+i+'').value=="") || (!stringHasValue(document.getElementById('MonthPL'+col+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthPL'+col+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthPL'+col+i+'').value=calcValue;
						 }else{
							document.getElementById('MonthPL'+col+i+'').value="";
							document.getElementById('sesMonthPL'+col+i+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthPL'+col+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					   }else{
							document.getElementById('MonthPL'+col+size+'').value="";
					  }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthPL'+col+i+'').value=fnAddComma1(value1.toFixed(2),2);
						document.getElementById('sesMonthPL'+col+i+'').value=value1;
					 }else{
						document.getElementById('MonthPL'+col+i+'').value="";
						document.getElementById('sesMonthPL'+col+i+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthPL'+col+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthPL'+col+size+'').value="";
					 }
				}	
			}
			document.getElementById('sesMonthPL'+col+size+'').value=value;
}

function fnComputeYTDpnlTotal(size){
	var rowSize=visionPlanProdACSize;
		for(var i=0;i<rowSize;i++){
			 var tot=0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
			 	   var datarownum=i;
			   	   if(document.getElementById('sesMonthPL'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthPL'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					     }
				   }
			}	
			if(tot>=0){
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthPL'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthPL'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
			 }
	  }
}

function fnComputeYTDpnl(size){
	var rowSize=visionPlanProdACSize;
		for(var i=0;i<rowSize;i++){
			 var tot=0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
			 	   var datarownum=i;
			   	   if(document.getElementById('sesMonthPL'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthPL'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					     }
				   }
			}	
			if(tot>=0){
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthPL'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthPL'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
			 }
	  }
}

function fnComputeYTDavg(size){
	var rowSize=visionPlanProdACSize;
		for(var i=0;i<rowSize;i++){
			 var tot=0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
			 	   var datarownum=i;
			   	   if(document.getElementById('sesMonthAverage'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthAverage'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					     }
				   }
			}	
			if(tot>=0){
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthAverage'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthAverage'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
			 }
	  }
}

function fnComputeYTDpool(size){
	var rowSize=visionPlanProdACSize;
		for(var i=0;i<rowSize;i++){
			 var tot=0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
			 	   var datarownum=i;
			   	   if(document.getElementById('sesMonthPool'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthPool'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					     }
				   }
			}	
			if(tot>=0){
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(document.getElementById('MonthPool'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('MonthPool'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthPool'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('MonthPool'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthPool'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
			 }
	  }
}

function fnComputeYTDcust(size){
	var rowSize=visionPlanProdACSize;
		for(var i=0;i<rowSize;i++){
			 var tot=0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
			 	   var datarownum=i;
			   	   if(document.getElementById('sesMonthcustRate'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthcustRate'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					     }
				   }
			}	
			if(tot>=0){
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(document.getElementById('MonthcustRate'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('MonthcustRate'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthcustRate'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('MonthcustRate'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthcustRate'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
			 }
	  }
}

function fnComputeYTDrate(size){
	var rowSize=visionPlanProdACSize;
		for(var i=0;i<rowSize;i++){
			 var tot=0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
			 	   var datarownum=i;
			   	   if(document.getElementById('sesMonthPoolRate'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthPoolRate'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					     }
				   }
			}	
			if(tot>=0){
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(document.getElementById('MonthPoolRate'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('MonthPoolRate'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthPoolRate'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('MonthPoolRate'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthPoolRate'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
			 }
	  }
}

function fnComputeYTDspread(size){
	var rowSize=visionPlanProdACSize;
		for(var i=0;i<rowSize;i++){
			 var tot=0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
			 	   var datarownum=i;
			   	   if(document.getElementById('sesMonthspread'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthspread'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					     }
				   }
			}	
			if(tot>=0){
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(document.getElementById('Monthspread'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('Monthspread'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthspread'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('Monthspread'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthspread'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
			 }
	  }
}
function pnlCopyCellValueAsc(column,value,size,mnthId){
	for(var col = mnthId; col<=size;col++){
	 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthPL'+column+col+'').value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthPL'+column+col+'').value=value;
	   	   }else{
				document.getElementById('MonthPL'+column+col+'').value="";
				document.getElementById('sesMonthPL'+column+col+'').value="";
		  }
    }
}


function pnlCopyCellValueDesc(column,value,size,mnthId){
	 for(var col = mnthId; col >= 0; col--){ 
	     var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthPL'+column+col+'').value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthPL'+column+col+'').value=value;
	   	   }else{
				document.getElementById('MonthPL'+column+col+'').value="";
				document.getElementById('sesMonthPL'+column+col+'').value="";
		  }
    }
}
function pnlCellValueAscByPercent(column,value,size,mnthId,operation){
	var value1 = 0.00;
	for(var col = mnthId; col<=size;col++){
	 	 var calVal = 0.00;
		 if ((document.getElementById('MonthPL'+column+col+'').value==0) || (document.getElementById('MonthPL'+column+col+'').value===undefined) || (document.getElementById('MonthPL'+column+col+'').value=="") || (!stringHasValue(document.getElementById('MonthPL'+column+col+'').value))){
		 }else{
			 var sesVal = document.getElementById('sesMonthPL'+column+col+'').value;
				value1 = (Number(sesVal)*Number(value))/100;
				if(operation == "+")
					calVal=  Number(sesVal) + value1;
				else
					calVal=  Number(sesVal) - value1;
					calVal = setPrecision(calVal);
				 var valueCh1=calVal.toString();
				   valueCh1=fnAddComma1(valueCh1,2);
				   valueCh1=valueCh1.replace(/\,./g,'');
				if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false)){
					document.getElementById('MonthPL'+column+col+'').value =  fnAddComma1(Number(calVal).toFixed(2),2);
					document.getElementById('sesMonthPL'+column+col+'').value =calVal;
				}else{
					document.getElementById('MonthPL'+column+col+'').value = "";
					document.getElementById('sesMonthPL'+column+col+'').value = "";
				}
		 }
 	 }
}
function pnlCellValueDescByPercent(column,value,size,mnthId,operation){
	var value1 = 0.00;
	  for (var col = mnthId+1; --col>=0;){
		var calVal = 0.00;
		if ((document.getElementById('MonthPL'+column+col+'').value==0) || (document.getElementById('MonthPL'+column+col+'').value===undefined) || (document.getElementById('MonthPL'+column+col+'').value=="") || (!stringHasValue(document.getElementById('MonthPL'+column+col+'').value))){
		}else{
			var sesVal = document.getElementById('sesMonthPL'+column+col+'').value;
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			 var valueCh1=calVal.toString();
			   valueCh1=fnAddComma1(valueCh1,2);
			   valueCh1=valueCh1.replace(/\,./g,'');
			if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthPL'+column+col+'').value = fnAddComma1(Number(calVal).toFixed(2),2);
				document.getElementById('sesMonthPL'+column+col+'').value = calVal;
			}else{
				document.getElementById('MonthPL'+column+col+'').value = "";
				document.getElementById('sesMonthPL'+column+col+'').value = "";
			}
		}
	}
} 
function ComputepnlcalcFormalaTemplate1(size){
	 for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=visionPlanProdACSize;
		 for(var i=1;i<=rowSize;i++){
				   var datacalctype=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
			   	   var datacalcformula=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
			   	   var productRowId=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
			   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
		   				var arry = datacalcformula.split(",");
		   				 	   	var tot=0;
			   					 for(var k=0;k<arry.length;k++){
								 	 var v=arry[k].trim();
								 	 var col=v-1;
										 var Inval=document.getElementById('sesMonthPL'+col+L+'').value;
										 if(stringHasValue(Inval) && Inval!="0"){
								  			 Inval=Inval.replace(/\,/g,''); 
								  			 Inval =parseFloat(Inval);
										  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
										  			 tot += Inval;
										  		} 
									     }
				  				    }
				  				    
				  			  var pRowId=productRowId.split("mrlProductType");
					  		  if(tot!="0"){
							   	 document.getElementById('MonthPL'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
							 	 document.getElementById('sesMonthPL'+pRowId[1]+L+'').value=tot;
							 }else{
							   	 document.getElementById('MonthPL'+pRowId[1]+L+'').value="";
							 	 document.getElementById('sesMonthPL'+pRowId[1]+L+'').value="";
						 	 }  
				  		 }
		   		 }
	  }
}

/********************************************** Compute Tran Cnt ***************************/

function fnTCountCalc(obj,col,size,mnthId,rowDef){
	var value=obj.value;
	
	if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0){
		value = value.replace(">","");
		value = value.replace("%","");
		value = value.replace("-","");
		tCountCellValueAscByPercent(col,value,size,mnthId,"-");
	}else if(value.indexOf('>')>=0 && value.indexOf('%')>=0){
		value = value.replace(">","");
		value = value.replace("%","");
		tCountCellValueAscByPercent(col,value,size,mnthId,"+");
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0){
		value = value.replace("<","");
		value = value.replace("%","");
		value = value.replace("-","");
		tCountCellValueDescByPercent(col,value,size,mnthId,"-");
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0){
		value = value.replace("<","");
		value = value.replace("%","");
		tCountCellValueDescByPercent(col,value,size,mnthId,"+");
	}else if(value.indexOf('>')>=0){
		value = value.replace(">","");
		tCountCopyCellValueAsc(col,value,size,mnthId);
	}else if(value.indexOf('<')>=0){
		value = value.replace("<","");
		tCountCopyCellValueDesc(col,value,size,mnthId);
	}else if( (value=='' || value===undefined) && rowDef!="MRL" && rowDef!="TCountYTD"){
		document.getElementById('MonthTranCnt'+col+mnthId+'').value=document.getElementById('sesMonthTranCnt'+col+mnthId+'').value;
		return false;
	}else if((value=="0") && rowDef!="MRL" && rowDef!="TCountYTD"){
		var sesM=document.getElementById('sesMonthTranCnt'+col+mnthId+'').value;
		if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
			document.getElementById('MonthTranCnt'+col+mnthId+'').value="";
		}else{
			document.getElementById('MonthTranCnt'+col+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="TCountYTD"){
		if(stringHasValue(value) && value.indexOf('0')=="0"){
			ComputetCountcalcFormalaTemplate1(size);
			fnComputeYTDtCount(size);
			return false;
		}
		if(!fnValidateTempA('MonthTranCnt',value,col,mnthId)){
			ComputetCountcalcFormalaTemplate1(size);
			fnComputeYTDtCount(size);
			fnComputeMRLTranCnt(size,mnthId);
			mrlTotal(size,mnthId,'Tcnt',col);
			return false;
		}
		 var valueCh1=value.toString();
		     valueCh1=valueCh1.replace(/\./g,'');
		     valueCh1=replaceingComma(valueCh1);
			 if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthTranCnt'+col+mnthId+'').value=fnAddComma1(value,2);
				if(mnthId!=visionPlanDataACSize){
					document.getElementById('sesMonthTranCnt'+col+mnthId+'').value=fnAddComma1(value,2);
				}
			 }else{
				document.getElementById('MonthTranCnt'+col+mnthId+'').value="";
				document.getElementById('sesMonthTranCnt'+col+mnthId+'').value="";
			 }
	}else if(rowDef=="TCountYTD"){
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('MonthTranCnt'+col+mnthId+'').value="";
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"Special character is not allowed",
			    type:"error"
			});
			var sesM=document.getElementById('sesMonthTranCnt'+col+mnthId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthTranCnt'+col+mnthId+'').value="";
				}else{
					document.getElementById('MonthTranCnt'+col+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
			return false;
		} 
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
				 for(var L=0;L<visionPlanDataACSize;L++){
					 document.getElementById('MonthTranCnt'+col+L+'').value="";
					 document.getElementById('sesMonthTranCnt'+col+L+'').value="";
				 }	
				 fnComputeYTDtCountTotal(size);
				 ComputetCountcalcFormalaTemplate1(size);
				 fnComputeYTDtCount(size);
				 return false;
			}		  
				var sesM=document.getElementById('sesMonthTranCnt'+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthTranCnt'+col+mnthId+'').value="";
				}else{
					document.getElementById('MonthTranCnt'+col+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnComputeMnthYTDtCount(size,col,value);
		fnComputeYTDtCountTotal(size);
		ComputetCountcalcFormalaTemplate1(size);
		fnComputeYTDtCount(size);
		fnComputeMRLTranCnt(size,mnthId);
		return false;
	}

		if(mnthId==visionPlanDataACSize){
			 var cnt="0";
			 for (var i=0; i<size;i++){
				if ((document.getElementById('MonthTranCnt'+col+i+'').value==0) || (document.getElementById('MonthTranCnt'+col+i+'').value===undefined) || (document.getElementById('MonthTranCnt'+col+i+'').value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+col+i+'').value))){
				}else{
					cnt="1";
				}
			}
			if(cnt>=1){
				fnSumOfEopTcntYTD(size,mnthId,col);
				document.getElementById('sesMonthTranCnt'+col+mnthId+'').value=document.getElementById('MonthTranCnt'+col+mnthId+'').value;
				mrlTotal(size,mnthId,'Tcnt',col);
				ComputetCountcalcFormalaTemplate1(size);
				fnComputeYTDtCount(size,mnthId);
				fnComputeMRLTranCnt(size,mnthId);
			}else{
				document.getElementById('MonthTranCnt'+col+mnthId+'').value='';
			}
			return false;
		}else{
			ComputetCountcalcFormalaTemplate1(size);
			fnComputeYTDtCount(size);
			fnComputeMRLTranCnt(size,mnthId);
			mrlTotal(size,mnthId,'Tcnt',col);
			return false;
		}
}

function fnComputeMRLTranCnt(size,mnthId){
	
	  var rowSize = size+parseInt(2);
	  for(var j=0;j<visionPlanDataACSize;j++){
	    var tot=0;
			for(var i=0;i<=visionPlanProdACSize ;i++){
				if(document.getElementById('MonthTranCnt'+i+j+'')){ 	
					if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					  var Inval=document.getElementById('sesMonthTranCnt'+i+j+'').value;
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
			   		 document.getElementById('TcntMonthmrl'+visionPlanProdACSize+j+'').value=fnAddComma1(tot.toFixed(2),2);
			 		 document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+j+'').value=tot;
				 }else{
				   	 document.getElementById('TcntMonthmrl'+visionPlanProdACSize+j+'').value="";
				 	 document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+j+'').value="";
			 	 }
	  }


          var tot=0;
		 for(var L=0;L<visionPlanProdACSize;L++){
			 var datacalctype=$("#mrlProductType"+L+"").attr('data-calctype');
		   	 var datacalcformula=$("#mrlProductType"+L+"").attr('data-calcformala');
	   		 	if(datacalctype=="L"){
				 var Inval=document.getElementById('MonthTranCnt'+L+arrayMonthLength+'').value;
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
				 tot=replaceingComma(tot);
			     document.getElementById('TcntMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value=fnAddComma1(tot);
			     document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value=tot;
			     
			 }else{
			   	 document.getElementById('TcntMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value="";
			 	 document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value="";
		 	 }
}

function fnComputeMnthYTDtCount(size,col,value){
	 var cnt="0";
	 var sizeExistsVal=0;
	 for(var L=0;L<visionPlanDataACSize;L++){
		if ((document.getElementById('MonthTranCnt'+col+L+'').value==0) || (document.getElementById('MonthTranCnt'+col+L+'').value===undefined) || (document.getElementById('MonthTranCnt'+col+L+'').value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+col+L+'').value))){
		}else{
			cnt="1";
			var excnt=1;
			sizeExistsVal +=excnt;
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthTranCnt'+col+size+'').value=document.getElementById('sesMonthTranCnt'+col+size+'').value;
		return false;
	}
	
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		size=size+parseInt(1);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesMonthTranCnt'+col+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthTranCnt'+col+size+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthTranCnt'+col+size+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthTranCnt'+col+i+'').value==0) || (document.getElementById('MonthTranCnt'+col+i+'').value===undefined) || (document.getElementById('MonthTranCnt'+col+i+'').value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+col+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthTranCnt'+col+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthTranCnt'+col+i+'').value=calcValue;
						 }else{
							document.getElementById('MonthTranCnt'+col+i+'').value="";
							document.getElementById('sesMonthTranCnt'+col+i+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthTranCnt'+col+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					   }else{
							document.getElementById('MonthTranCnt'+col+size+'').value="";
					  }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthTranCnt'+col+i+'').value=fnAddComma1(value1.toFixed(2),2);
						document.getElementById('sesMonthTranCnt'+col+i+'').value=value1;
					 }else{
						document.getElementById('MonthTranCnt'+col+i+'').value="";
						document.getElementById('sesMonthTranCnt'+col+i+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthTranCnt'+col+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthTranCnt'+col+size+'').value="";
					 }
				}	
			}
			document.getElementById('sesMonthTranCnt'+col+size+'').value=value;
}

function fnComputeYTDtCountTotal(size){

		var rowSize=visionPlanProdACSize;
			for(var i=0;i<rowSize;i++){
				 var tot=0;
			 	 for(var L=0;L<visionPlanDataACSize;L++){
				 	 var datarownum=i;
				   	   if(document.getElementById('sesMonthTranCnt'+datarownum+L+'')){
							 var Inval=document.getElementById('sesMonthTranCnt'+datarownum+L+'').value;
							 if(stringHasValue(Inval) && Inval!="0"){
					  			 Inval=Inval.replace(/\,/g,''); 
					  			 Inval =parseFloat(Inval);
							  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
							  			 tot += Inval;
							  		} 
						     }
					   }
				}	
				if(tot>=0){
		  			 var valueCh1=tot.toString();
					     valueCh1=valueCh1.replace(/\./g,'');
					     valueCh1=replaceingComma(valueCh1);
		  			if(document.getElementById('MonthTranCnt'+datarownum+visionPlanDataACSize+'')){
				  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
						   	 document.getElementById('MonthTranCnt'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
						 	 document.getElementById('sesMonthTranCnt'+datarownum+visionPlanDataACSize+'').value=tot;
						 }else{
						   	 document.getElementById('MonthTranCnt'+datarownum+visionPlanDataACSize+'').value="";
						 	 document.getElementById('sesMonthTranCnt'+datarownum+visionPlanDataACSize+'').value="";
					 	 } 
				 	 }
				 }
		  }
}

function fnComputeYTDtCount(size){
	var rowSize=visionPlanProdACSize;
		for(var i=0;i<rowSize;i++){
			 var tot=0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
			 	 var datarownum=i;
			   	   if(document.getElementById('sesMonthTranCnt'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthTranCnt'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					     }
				   }
			}	
			if(tot>=0){
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(document.getElementById('MonthTranCnt'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('MonthTranCnt'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthTranCnt'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('MonthTranCnt'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthTranCnt'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
			 }
	  }
}

function tCountCopyCellValueAsc(column,value,size,mnthId){
	for(var col = mnthId; col<=size;col++){
	 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthTranCnt'+column+col+'').value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthTranCnt'+column+col+'').value=value;
	   	   }else{
				document.getElementById('MonthTranCnt'+column+col+'').value="";
				document.getElementById('sesMonthTranCnt'+column+col+'').value="";
		  }
    }
}
function tCountCopyCellValueDesc(column,value,size,mnthId){
	 for(var col = mnthId; col >= 0; col--){ 
	     var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthTranCnt'+column+col+'').value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthTranCnt'+column+col+'').value=value;
	   	   }else{
				document.getElementById('MonthTranCnt'+column+col+'').value="";
				document.getElementById('sesMonthTranCnt'+column+col+'').value="";
		  }
    }
}
function tCountCellValueAscByPercent(column,value,size,mnthId,operation){
	var value1 = 0.00;
	for(var col = mnthId; col<=size;col++){
	 	 var calVal = 0.00;
		 if ((document.getElementById('MonthTranCnt'+column+col+'').value==0) || (document.getElementById('MonthTranCnt'+column+col+'').value===undefined) || (document.getElementById('MonthTranCnt'+column+col+'').value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+column+col+'').value))){
		 }else{
			 var sesVal = document.getElementById('sesMonthTranCnt'+column+col+'').value;
				value1 = (Number(sesVal)*Number(value))/100;
				if(operation == "+")
					calVal=  Number(sesVal) + value1;
				else
					calVal=  Number(sesVal) - value1;
					calVal = setPrecision(calVal);
				 var valueCh1=calVal.toString();
				   valueCh1=fnAddComma1(valueCh1,2);
				   valueCh1=valueCh1.replace(/\,./g,'');
				if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false)){
					document.getElementById('MonthTranCnt'+column+col+'').value =  fnAddComma1(Number(calVal).toFixed(2),2);
					document.getElementById('sesMonthTranCnt'+column+col+'').value =calVal;
				}else{
					document.getElementById('MonthTranCnt'+column+col+'').value = "";
					document.getElementById('sesMonthTranCnt'+column+col+'').value = "";
				}
		 }
 	 }
}
function tCountCellValueDescByPercent(column,value,size,mnthId,operation){
	var value1 = 0.00;
	  for (var col = mnthId+1; --col>=0;){
		var calVal = 0.00;
		if ((document.getElementById('MonthTranCnt'+column+col+'').value==0) || (document.getElementById('MonthTranCnt'+column+col+'').value===undefined) || (document.getElementById('MonthTranCnt'+column+col+'').value=="") || (!stringHasValue(document.getElementById('MonthTranCnt'+column+col+'').value))){
		}else{
			var sesVal = document.getElementById('sesMonthTranCnt'+column+col+'').value;
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			 var valueCh1=calVal.toString();
			   valueCh1=fnAddComma1(valueCh1,2);
			   valueCh1=valueCh1.replace(/\,./g,'');
			if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthTranCnt'+column+col+'').value = fnAddComma1(Number(calVal).toFixed(2),2);
				document.getElementById('sesMonthTranCnt'+column+col+'').value = calVal;
			}else{
				document.getElementById('MonthTranCnt'+column+col+'').value = "";
				document.getElementById('sesMonthTranCnt'+column+col+'').value = "";
			}
		}
	}
} 
function ComputetCountcalcFormalaTemplate1(size){
	 for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=visionPlanProdACSize;
		 for(var i=1;i<=rowSize;i++){
				   var datacalctype=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
			   	   var datacalcformula=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
			   	   var productRowId=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
			   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
		   				var arry = datacalcformula.split(",");
		   				 	   	var tot=0;
			   					 for(var k=0;k<arry.length;k++){
								 	 var v=arry[k].trim();
								 	 var col=v-1;
										 var Inval=document.getElementById('sesMonthTranCnt'+col+L+'').value;
										 if(stringHasValue(Inval) && Inval!="0"){
								  			 Inval=Inval.replace(/\,/g,''); 
								  			 Inval =parseFloat(Inval);
										  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
										  			 tot += Inval;
										  		} 
									     }
				  				    }
					  			  var pRowId=productRowId.split("mrlProductType");
						  		  if(tot!="0"){
								   	 document.getElementById('MonthTranCnt'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
								 	 document.getElementById('sesMonthTranCnt'+pRowId[1]+L+'').value=tot;
								 }else{
								   	 document.getElementById('MonthTranCnt'+pRowId[1]+L+'').value="";
								 	 document.getElementById('sesMonthTranCnt'+pRowId[1]+L+'').value="";
							 	 }
				  		 }
		   		 }
	  }
}


/********************************************** Compute Tran Vol ***************************/

function fnTVolumeCalc(obj,col,size,mnthId,rowDef){
	var value=obj.value;
	
	if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0){
		value = value.replace(">","");
		value = value.replace("%","");
		value = value.replace("-","");
		tVolumeCellValueAscByPercent(col,value,size,mnthId,"-");
	}else if(value.indexOf('>')>=0 && value.indexOf('%')>=0){
		value = value.replace(">","");
		value = value.replace("%","");
		tVolumeCellValueAscByPercent(col,value,size,mnthId,"+");
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0){
		value = value.replace("<","");
		value = value.replace("%","");
		value = value.replace("-","");
		tVolumeCellValueDescByPercent(col,value,size,mnthId,"-");
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0){
		value = value.replace("<","");
		value = value.replace("%","");
		tVolumeCellValueDescByPercent(col,value,size,mnthId,"+");
	}else if(value.indexOf('>')>=0){
		value = value.replace(">","");
		tVolumeCopyCellValueAsc(col,value,size,mnthId);
	}else if(value.indexOf('<')>=0){
		value = value.replace("<","");
		tVolumeCopyCellValueDesc(col,value,size,mnthId);
	}else if( (value=='' || value===undefined) && rowDef!="MRL" && rowDef!="TVolumeYTD"){
		document.getElementById('MonthTranVol'+col+mnthId+'').value=document.getElementById('sesMonthTranVol'+col+mnthId+'').value;
		return false;
	}else if((value=="0") && rowDef!="MRL" && rowDef!="TVolumeYTD"){
		var sesM=document.getElementById('sesMonthTranVol'+col+mnthId+'').value;
		if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
			document.getElementById('MonthTranVol'+col+mnthId+'').value="";
		}else{
			document.getElementById('MonthTranVol'+col+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
		return false;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="TVolumeYTD"){
		if(stringHasValue(value) && value.indexOf('0')=="0"){
			ComputetVolumecalcFormalaTemplate1(size);
			fnComputeYTDTVolume(size);
			return false;
		}
		if(!fnValidateTempA('MonthTranVol',value,col,mnthId)){
			ComputetVolumecalcFormalaTemplate1(size,mnthId);
			fnComputeYTDTVolume(size);
			fnComputeMRLTranVol(size,mnthId);
			mrlTotal(size,mnthId,'Tvol',col);
			return false;
		}
		 var valueCh1=value.toString();
		     valueCh1=valueCh1.replace(/\./g,'');
		     valueCh1=replaceingComma(valueCh1);
			 if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthTranVol'+col+mnthId+'').value=fnAddComma1(value,2);
				if(mnthId!=visionPlanDataACSize){
					document.getElementById('sesMonthTranVol'+col+mnthId+'').value=fnAddComma1(value,2);
				}
			 }else{
				document.getElementById('MonthTranVol'+col+mnthId+'').value="";
				document.getElementById('sesMonthTranVol'+col+mnthId+'').value="";
			 }
	}else if(rowDef=="TVolumeYTD"){
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('MonthTranVol'+col+mnthId+'').value="";
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"Special character is not allowed",
			    type:"error"
			});
			var sesM=document.getElementById('sesMonthTranVol'+col+mnthId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthTranVol'+col+mnthId+'').value="";
				}else{
					document.getElementById('MonthTranVol'+col+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
			return false;
		} 
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
				 for(var L=0;L<visionPlanDataACSize;L++){
					 document.getElementById('MonthTranVol'+col+L+'').value="";
					 document.getElementById('sesMonthTranVol'+col+L+'').value="";
				 }	
				 fnComputeYTDtVolumeTotal(size);
				 ComputetVolumecalcFormalaTemplate1(size);
				 fnComputeYTDTVolume(size);
				 return false;
			}		  
				var sesM=document.getElementById('sesMonthTranVol'+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthTranVol'+col+mnthId+'').value="";
				}else{
					document.getElementById('MonthTranVol'+col+mnthId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnComputeMnthYTDtVolume(size,col,value);
		fnComputeYTDtVolumeTotal(size);
		ComputetVolumecalcFormalaTemplate1(size);
		fnComputeYTDTVolume(size);
		fnComputeMRLTranVol(size,mnthId);
		return false;
	}
		if(mnthId==visionPlanDataACSize){
			 var cnt="0";
			 for (var i=0; i<size;i++){
				if ((document.getElementById('MonthTranVol'+col+i+'').value==0) || (document.getElementById('MonthTranVol'+col+i+'').value===undefined) || (document.getElementById('MonthTranVol'+col+i+'').value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+col+i+'').value))){
				}else{
					cnt="1";
				}
			}
			if(cnt>=1){
				fnSumOfEopTvolYTD(size,mnthId,col);
				document.getElementById('sesMonthTranVol'+col+mnthId+'').value=document.getElementById('MonthTranCnt'+col+mnthId+'').value;
				mrlTotal(size,mnthId,'Tvol',col);
				ComputetVolumecalcFormalaTemplate1(size);
				fnComputeYTDTVolume(size,mnthId);
				fnComputeMRLTranVol(size,mnthId);
			}else{
				document.getElementById('MonthTranVol'+col+mnthId+'').value='';
			}
			return false;
		}else{
			ComputetVolumecalcFormalaTemplate1(size,mnthId);
			fnComputeYTDTVolume(size);
			fnComputeMRLTranVol(size,mnthId);
			mrlTotal(size,mnthId,'Tvol',col);
			return false;
		}
}

function fnComputeMRLTranVol(size,mnthId){
	  var rowSize = size+parseInt(2);
	  for(var j=0;j<visionPlanDataACSize;j++){
	    var tot=0;
			for(var i=0;i<=visionPlanProdACSize ;i++){
				if(document.getElementById('MonthTranVol'+i+j+'')){ 	
					if($('#mrlProductType'+i+'').attr('data-calctype')=="L"){
					  var Inval=document.getElementById('sesMonthTranVol'+i+j+'').value;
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
		   		 document.getElementById('TvolMonthmrl'+visionPlanProdACSize+j+'').value=fnAddComma1(tot.toFixed(2),2);
		 		 document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+j+'').value=tot;
			 }else{
			   	 document.getElementById('TvolMonthmrl'+visionPlanProdACSize+j+'').value="";
			 	 document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+j+'').value="";
		 	 }
	  }

	  var tot=0;
		 for(var L=0;L<visionPlanProdACSize;L++){
			 var datacalctype=$("#mrlProductType"+L+"").attr('data-calctype');
		   	 var datacalcformula=$("#mrlProductType"+L+"").attr('data-calcformala');
	   		 	if(datacalctype=="L"){
				 var Inval=document.getElementById('MonthTranVol'+L+arrayMonthLength+'').value;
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
			 tot=replaceingComma(tot);
		     document.getElementById('TvolMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value=fnAddComma1(tot);
		     document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value=tot;
		     
		 }else{
		   	 document.getElementById('TvolMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value="";
		 	 document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+arrayMonthLength+'').value="";
	 	 }
}

function fnComputeMnthYTDtVolume(size,col,value){
	 var cnt="0";
	 var sizeExistsVal=0;
	 for(var L=0;L<visionPlanDataACSize;L++){
		if ((document.getElementById('MonthTranVol'+col+L+'').value==0) || (document.getElementById('MonthTranVol'+col+L+'').value===undefined) || (document.getElementById('MonthTranVol'+col+L+'').value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+col+L+'').value))){
		}else{
			cnt="1";
			var excnt=1;
			sizeExistsVal +=excnt;
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthTranVol'+col+size+'').value=document.getElementById('sesMonthTranVol'+col+size+'').value;
		return false;
	}
	
	    value=value.replace(/\,/g,''); 
		var value1 = (value/sizeExistsVal);
		size=size+parseInt(1);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesMonthTranVol'+col+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthTranVol'+col+size+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthTranVol'+col+size+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthTranVol'+col+i+'').value==0) || (document.getElementById('MonthTranVol'+col+i+'').value===undefined) || (document.getElementById('MonthTranVol'+col+i+'').value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+col+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthTranVol'+col+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							document.getElementById('sesMonthTranVol'+col+i+'').value=calcValue;
						 }else{
							document.getElementById('MonthTranVol'+col+i+'').value="";
							document.getElementById('sesMonthTranVol'+col+i+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthTranVol'+col+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					   }else{
							document.getElementById('MonthTranVol'+col+size+'').value="";
					  }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthTranVol'+col+i+'').value=fnAddComma1(value1.toFixed(2),2);
						document.getElementById('sesMonthTranVol'+col+i+'').value=value1;
					 }else{
						document.getElementById('MonthTranVol'+col+i+'').value="";
						document.getElementById('sesMonthTranVol'+col+i+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthTranVol'+col+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthTranVol'+col+size+'').value="";
					 }
				}	
			}
			document.getElementById('sesMonthTranVol'+col+size+'').value=value;
}

function fnComputeYTDtVolumeTotal(size){
	var rowSize=visionPlanProdACSize;
		for(var i=0;i<=rowSize;i++){
			 var tot=0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
			   	   var datarownum=i;
			   	   if(document.getElementById('sesMonthTranVol'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthTranVol'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					     }
				   }
			}	
			if(tot>=0){
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(document.getElementById('MonthTranVol'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('MonthTranVol'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthTranVol'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('MonthTranVol'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthTranVol'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
			 }
	  }
}

function fnComputeYTDTVolume(size){
	var rowSize=visionPlanProdACSize;
		for(var i=0;i<rowSize;i++){
			 var tot=0;
		 	 for(var L=0;L<visionPlanDataACSize;L++){
			   	   var datarownum=i;
			   	   if(document.getElementById('sesMonthTranVol'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthTranVol'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					     }
				   }
			}	
			if(tot>=0){
	  			 var valueCh1=tot.toString();
				     valueCh1=valueCh1.replace(/\./g,'');
				     valueCh1=replaceingComma(valueCh1);
	  			if(document.getElementById('MonthTranVol'+datarownum+visionPlanDataACSize+'')){
			  		if(tot!="0" && isNaN(valueCh1)==false && isNaN(tot)==false){
					   	 document.getElementById('MonthTranVol'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
					 	 document.getElementById('sesMonthTranVol'+datarownum+visionPlanDataACSize+'').value=tot;
					 }else{
					   	 document.getElementById('MonthTranVol'+datarownum+visionPlanDataACSize+'').value="";
					 	 document.getElementById('sesMonthTranVol'+datarownum+visionPlanDataACSize+'').value="";
				 	 } 
			 	 }
			 }
	  }
}

function tVolumeCopyCellValueAsc(column,value,size,mnthId){
	for(var col = mnthId; col<=size;col++){
	 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthTranVol'+column+col+'').value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthTranVol'+column+col+'').value=value;
	   	   }else{
				document.getElementById('MonthTranVol'+column+col+'').value="";
				document.getElementById('sesMonthTranVol'+column+col+'').value="";
		  }
    }
}
function tVolumeCopyCellValueDesc(column,value,size,mnthId){
	 for(var col = mnthId; col >= 0; col--){ 
	     var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		   if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthTranVol'+column+col+'').value=fnAddComma1(Number(value).toFixed(2),2);
				document.getElementById('sesMonthTranVol'+column+col+'').value=value;
	   	   }else{
				document.getElementById('MonthTranVol'+column+col+'').value="";
				document.getElementById('sesMonthTranVol'+column+col+'').value="";
		  }
    }
}
function tVolumeCellValueAscByPercent(column,value,size,mnthId,operation){
	var value1 = 0.00;
	for(var col = mnthId; col<=size;col++){
	 	 var calVal = 0.00;
		 if ((document.getElementById('MonthTranVol'+column+col+'').value==0) || (document.getElementById('MonthTranVol'+column+col+'').value===undefined) || (document.getElementById('MonthTranVol'+column+col+'').value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+column+col+'').value))){
		 }else{
			 var sesVal = document.getElementById('sesMonthTranVol'+column+col+'').value;
				value1 = (Number(sesVal)*Number(value))/100;
				if(operation == "+")
					calVal=  Number(sesVal) + value1;
				else
					calVal=  Number(sesVal) - value1;
					calVal = setPrecision(calVal);
				 var valueCh1=calVal.toString();
				   valueCh1=fnAddComma1(valueCh1,2);
				   valueCh1=valueCh1.replace(/\,./g,'');
				if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false)){
					document.getElementById('MonthTranVol'+column+col+'').value =  fnAddComma1(Number(calVal).toFixed(2),2);
					document.getElementById('sesMonthTranVol'+column+col+'').value =calVal;
				}else{
					document.getElementById('MonthTranVol'+column+col+'').value = "";
					document.getElementById('sesMonthTranVol'+column+col+'').value = "";
				}
		 }
 	 }
}
function tVolumeCellValueDescByPercent(column,value,size,mnthId,operation){
	var value1 = 0.00;
	  for (var col = mnthId+1; --col>=0;){
		var calVal = 0.00;
		if ((document.getElementById('MonthTranVol'+column+col+'').value==0) || (document.getElementById('MonthTranVol'+column+col+'').value===undefined) || (document.getElementById('MonthTranVol'+column+col+'').value=="") || (!stringHasValue(document.getElementById('MonthTranVol'+column+col+'').value))){
		}else{
			var sesVal = document.getElementById('sesMonthTranVol'+column+col+'').value;
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			 var valueCh1=calVal.toString();
			   valueCh1=fnAddComma1(valueCh1,2);
			   valueCh1=valueCh1.replace(/\,./g,'');
			if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false)){
				document.getElementById('MonthTranVol'+column+col+'').value = fnAddComma1(Number(calVal).toFixed(2),2);
				document.getElementById('sesMonthTranVol'+column+col+'').value = calVal;
			}else{
				document.getElementById('MonthTranVol'+column+col+'').value = "";
				document.getElementById('sesMonthTranVol'+column+col+'').value = "";
			}
		}
	}
} 
function ComputetVolumecalcFormalaTemplate1(size){
	 for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=visionPlanProdACSize;
		 for(var i=1;i<=rowSize;i++){
				   var datacalctype=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
			   	   var datacalcformula=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
			   	   var productRowId=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
			   	   var datarownum=$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
		   				var arry = datacalcformula.split(",");
		   				 	   	var tot=0;
			   					 for(var k=0;k<arry.length;k++){
								 	 var v=arry[k].trim();
								 	 var col=v-1;
										 var Inval=document.getElementById('sesMonthTranVol'+col+L+'').value;
										 if(stringHasValue(Inval) && Inval!="0"){
								  			 Inval=Inval.replace(/\,/g,''); 
								  			 Inval =parseFloat(Inval);
										  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
										  			 tot += Inval;
										  		} 
									     }
				  				    }
				  				    
				  			  var pRowId=productRowId.split("mrlProductType");
					  		  if(tot!="0"){
							   	 document.getElementById('MonthTranVol'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
							 	 document.getElementById('sesMonthTranVol'+pRowId[1]+L+'').value=tot;
							 }else{
							   	 document.getElementById('MonthTranVol'+pRowId[1]+L+'').value="";
							 	 document.getElementById('sesMonthTranVol'+pRowId[1]+L+'').value="";
						 	 }  
				  		 }
		   		 }
	  }
}	

/*************** After Retrieve Final ***********/
 function Computecalc(size){
	 for(var L=0;L<visionPlanDataACSize;L++){
		var rowSize=$("#tab1 > #gridtableID > tbody > tr").length;
		 for(var i=1;i<=rowSize;i++){
				   var datacalctype=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
			   	   var datacalcformula=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
			   	   var productRowId=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
			   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
		   				var arry = datacalcformula.split(",");
		   				 	   	var tot=0;
			   					 for(var k=0;k<arry.length;k++){
								 	 var v=arry[k].trim();
								 	 var col=v-1;
										 var Inval=document.getElementById('sesMonthEop'+col+L+'').value;
										 if(stringHasValue(Inval) && Inval!="0"){
								  			 Inval=Inval.replace(/\,/g,''); 
								  			 Inval =parseFloat(Inval);
										  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
										  			 tot += Inval;
										  		} 
									     }
				  				    }
				  			  var pRowId=productRowId.split("mrlProductType");
					  		  if(tot!="0"){
							   	 document.getElementById('MonthEop'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
							 	 document.getElementById('sesMonthEop'+pRowId[1]+L+'').value=tot;
							 }else{
							   	 document.getElementById('MonthEop'+pRowId[1]+L+'').value="";
							 	 document.getElementById('sesMonthEop'+pRowId[1]+L+'').value="";
						 	 }  
				  		 }
		   		 }
	  }


	  /*Avg*/
	 for(var L=0;L<visionPlanDataACSize;L++){
			var rowSize=$("#tab1 > #gridtableID > tbody > tr").length;
			 for(var i=1;i<=rowSize;i++){
					   var datacalctype=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
				   	   var datacalcformula=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
				   	   var productRowId=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
				   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
			   				var arry = datacalcformula.split(",");
			   				 	   	var tot=0;
				   					 for(var k=0;k<arry.length;k++){
									 	 var v=arry[k].trim();
									 	 var col=v-1;
											 var Inval=document.getElementById('sesMonthAverage'+col+L+'').value;
											 if(stringHasValue(Inval) && Inval!="0"){
									  			 Inval=Inval.replace(/\,/g,''); 
									  			 Inval =parseFloat(Inval);
											  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
											  			 tot += Inval;
											  		} 
										     }
					  				    }
					  				    
					  			  var pRowId=productRowId.split("mrlProductType");
						  		  if(tot!="0"){
								   	 document.getElementById('MonthAverage'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
								 	 document.getElementById('sesMonthAverage'+pRowId[1]+L+'').value=tot;
								 }else{
								   	 document.getElementById('MonthAverage'+pRowId[1]+L+'').value="";
								 	 document.getElementById('sesMonthAverage'+pRowId[1]+L+'').value="";
							 	 }  
					  		 }
			   		 }
		  }

	  /*PNL*/
	   for(var L=0;L<visionPlanDataACSize;L++){
			var rowSize=$("#tab1 > #gridtableID > tbody > tr").length;
			 for(var i=1;i<=rowSize;i++){
					   var datacalctype=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
				   	   var datacalcformula=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
				   	   var productRowId=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
				   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
			   				var arry = datacalcformula.split(",");
			   				 	   	var tot=0;
				   					 for(var k=0;k<arry.length;k++){
									 	 var v=arry[k].trim();
									 	 var col=v-1;
											 var Inval=document.getElementById('sesMonthPL'+col+L+'').value;
											 if(stringHasValue(Inval) && Inval!="0"){
									  			 Inval=Inval.replace(/\,/g,''); 
									  			 Inval =parseFloat(Inval);
											  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
											  			 tot += Inval;
											  		} 
										     }
					  				    }
					  				    
					  			  var pRowId=productRowId.split("mrlProductType");
						  		  if(tot!="0"){
								   	 document.getElementById('MonthPL'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
								 	 document.getElementById('sesMonthPL'+pRowId[1]+L+'').value=tot;
								 }else{
								   	 document.getElementById('MonthPL'+pRowId[1]+L+'').value="";
								 	 document.getElementById('sesMonthPL'+pRowId[1]+L+'').value="";
							 	 }  
					  		 }
			   		 }
		  }

		  /*Pool*/
	  	 for(var L=0;L<visionPlanDataACSize;L++){
			var rowSize=$("#tab1 > #gridtableID > tbody > tr").length;
			 for(var i=1;i<=rowSize;i++){
					   var datacalctype=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
				   	   var datacalcformula=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
				   	   var productRowId=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
				   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
			   				var arry = datacalcformula.split(",");
			   				 	   	var tot=0;
				   					 for(var k=0;k<arry.length;k++){
									 	 var v=arry[k].trim();
									 	 var col=v-1;
											 var Inval=document.getElementById('sesMonthTranCnt'+col+L+'').value;
											 if(stringHasValue(Inval) && Inval!="0"){
									  			 Inval=Inval.replace(/\,/g,''); 
									  			 Inval =parseFloat(Inval);
											  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
											  			 tot += Inval;
											  		} 
										     }
					  				    }
						  			  var pRowId=productRowId.split("mrlProductType");
							  		  if(tot!="0"){
									   	 document.getElementById('MonthTranCnt'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
									 	 document.getElementById('sesMonthTranCnt'+pRowId[1]+L+'').value=tot;
									 }else{
									   	 document.getElementById('MonthTranCnt'+pRowId[1]+L+'').value="";
									 	 document.getElementById('sesMonthTranCnt'+pRowId[1]+L+'').value="";
								 	 }
					  		 }
			   		 }
		  }

		  /*tVolume*/
	  	for(var L=0;L<visionPlanDataACSize;L++){
			var rowSize=$("#tab1 > #gridtableID > tbody > tr").length;
			 for(var i=1;i<=rowSize;i++){
					   var datacalctype=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
				   	   var datacalcformula=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
				   	   var productRowId=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
				   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
			   				var arry = datacalcformula.split(",");
			   				 	   	var tot=0;
				   					 for(var k=0;k<arry.length;k++){
									 	 var v=arry[k].trim();
									 	 var col=v-1;
											 var Inval=document.getElementById('sesMonthTranVol'+col+L+'').value;
											 if(stringHasValue(Inval) && Inval!="0"){
									  			 Inval=Inval.replace(/\,/g,''); 
									  			 Inval =parseFloat(Inval);
											  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
											  			 tot += Inval;
											  		} 
										     }
					  				    }
					  				    
					  			  var pRowId=productRowId.split("mrlProductType");
						  		  if(tot!="0"){
								   	 document.getElementById('MonthTranVol'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
								 	 document.getElementById('sesMonthTranVol'+pRowId[1]+L+'').value=tot;
								 }else{
								   	 document.getElementById('MonthTranVol'+pRowId[1]+L+'').value="";
								 	 document.getElementById('sesMonthTranVol'+pRowId[1]+L+'').value="";
							 	 }  
					  		 }
			   		 }
		  }

		/*Pool,Spread*/
	  	fnComputeMRLEop(size,'');
		fnComputeMRLAvg(size,'');
		fnComputeMRLPool(size,'');
		fnComputeMRLTranCnt(size,'');
		fnComputeMRLTranVol(size,'');
		fnComputeMRLPL(size,'');
		interestRateCaculations(size);
		poolCaculations(size);
		spreadCaculations(size);

		  /*Cust Rate*/
	  	for(var L=0;L<visionPlanDataACSize;L++){
			var rowSize=$("#tab1 > #gridtableID > tbody > tr").length;
			 for(var i=1;i<=rowSize;i++){
					   var datacalctype=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
				   	   var datacalcformula=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
				   	   var productRowId=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
				   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
			   				var arry = datacalcformula.split(",");
			   				 	   	var tot=0;
				   					 for(var k=0;k<arry.length;k++){
									 	 var v=arry[k].trim();
									 	 var col=v-1;
											 var Inval=document.getElementById('sesMonthcustRate'+col+L+'').value;
											 if(stringHasValue(Inval) && Inval!="0"){
									  			 Inval=Inval.replace(/\,/g,''); 
									  			 Inval =parseFloat(Inval);
											  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
											  			 tot += Inval;
											  		} 
										     }
					  				    }
					  				    
					  			  var pRowId=productRowId.split("mrlProductType");
						  		  if(tot!="0"){
								   	 document.getElementById('MonthcustRate'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
								 	 document.getElementById('sesMonthcustRate'+pRowId[1]+L+'').value=tot;
								 }else{
								   	 document.getElementById('MonthcustRate'+pRowId[1]+L+'').value="";
								 	 document.getElementById('sesMonthcustRate'+pRowId[1]+L+'').value="";
							 	 }  
					  		 }
			   		 }
		  }
		  
		/*Spread*/
	  	for(var L=0;L<visionPlanDataACSize;L++){
			var rowSize=$("#tab1 > #gridtableID > tbody > tr").length;
			 for(var i=1;i<=rowSize;i++){
					   var datacalctype=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
				   	   var datacalcformula=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
				   	   var productRowId=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('id');
				   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				   	   if(datacalctype=="C" && stringHasValue(datacalcformula)){
			   				var arry = datacalcformula.split(",");
			   				 	   	var tot=0;
				   					 for(var k=0;k<arry.length;k++){
									 	 var v=arry[k].trim();
									 	 var col=v-1;
											 var Inval=document.getElementById('sesMonthspread'+col+L+'').value;
											 if(stringHasValue(Inval) && Inval!="0"){
									  			 Inval=Inval.replace(/\,/g,''); 
									  			 Inval =parseFloat(Inval);
											  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
											  			 tot += Inval;
											  		} 
										     }
					  				    }
					  				    
					  			  var pRowId=productRowId.split("mrlProductType");
						  		  if(tot!="0"){
								   	 document.getElementById('Monthspread'+pRowId[1]+L+'').value=fnAddComma1(tot.toFixed(2),2);
								 	 document.getElementById('sesMonthspread'+pRowId[1]+L+'').value=tot;
								 }else{
								   	 document.getElementById('Monthspread'+pRowId[1]+L+'').value="";
								 	 document.getElementById('sesMonthspread'+pRowId[1]+L+'').value="";
							 	 }  
					  		 }
			   		 }
		  }
	   	fnComputeYTDtCountTotal(size);
	  	var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('TcntMonthmrl'+visionPlanProdACSize+i+'')){ 	
				  var Inval=document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('TcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('TcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesTcntMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 	 }

		fnComputeYTDTVolume(size);
		var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('TvolMonthmrl'+visionPlanProdACSize+i+'')){ 	
				  var Inval=document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('TvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('TvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesTvolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 	 }

		fnComputeYTDpnl(size);
		var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('PLMonthmrl'+visionPlanProdACSize+i+'')){ 	
				  var Inval=document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('PLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('PLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesPLMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
	 	 }

		fnComputeYTDavg(size);
		fnComputeYTDpool(size);
		var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('PoolMonthmrl'+visionPlanProdACSize+i+'')){
				  var Inval=document.getElementById('sesPoolMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('PoolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesPoolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('PoolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesPoolMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		}

		var rowSize=visionPlanProdACSize;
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
				
			/*Compute YTD Average*/		 
		 	for(var L=0;L<visionPlanDataACSize;L++){
			 	if($("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
			   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			 	}else{
			 		var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
			 	}
			   	   if(document.getElementById('sesMonthAverage'+datarownum+L+'')){
						 var Inval=document.getElementById('sesMonthAverage'+datarownum+L+'').value;
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 avgTotal += Inval;
						  		} 
					     }
				   }
			}
			
			var sumOfMths=0;
			var noOfDaysInYear=0;
			
			/*Compute Sum Of Months*/		
		 	 for(var L=0;L<visionPlanDataACSize+1;L++){
		 			if($("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}else{
				 	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}
			   	    	noOfDaysInYear=$("#mrlProductType"+datarownum+"").attr('data-daysinyear');
				   	if(document.getElementById('MonthAverage'+datarownum+L+'')){
				   		var avg=document.getElementById('MonthAverage'+datarownum+L+'').value;
				   	     if(stringHasValue(avg)){
			   	   			var LVal=L+parseInt(3);
			   	   				var mVal= $("#tab1 > .display > thead > tr > th:nth-child("+LVal+")").attr('data-noOfDaysInMnth');
			   	   				if(isNaN(mVal)==false){
			   	   			 	 	sumOfMths += Number(mVal);
			   	   			 	 }
		   	   			 }
	   	   			 }
			}
			
   			var poolRate = 0.00;
   			 for(var L=0;L<visionPlanDataACSize;L++){
   				if($("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
				   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}else{
				 		  var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
				 	}
			   	   var sizeExistsAvgVal=0
					 for(var L=0;L<visionPlanDataACSize;L++){
						 if($("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
						   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
						 	}else{
						 		  var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
						 	}
						if ((document.getElementById('MonthAverage'+datarownum+L+'').value==0) || (document.getElementById('MonthAverage'+datarownum+L+'').value===undefined) || (document.getElementById('MonthAverage'+datarownum+L+'').value=="") || (!stringHasValue(document.getElementById('MonthAverage'+datarownum+L+'').value))){
						}else{
							var excnt=1;
							sizeExistsAvgVal +=excnt;
						}
					}
			   	   
			   	   if(avgTotal>=0){
		  			 var valueCh1=avgTotal.toString();
					     valueCh1=valueCh1.replace(/\./g,'');
					     valueCh1=replaceingComma(valueCh1);
					     avgTotal =avgTotal/sizeExistsAvgVal;
					     
		  				if(document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'')){
					  		if(avgTotal!="0" && isNaN(valueCh1)==false && isNaN(avgTotal)==false){
							   	 document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value=fnAddComma1(avgTotal.toFixed(2),2);
							 	 document.getElementById('sesMonthAverage'+datarownum+visionPlanDataACSize+'').value=avgTotal;
							 }else{
							   	 document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value="";
							 	 document.getElementById('sesMonthAverage'+datarownum+visionPlanDataACSize+'').value="";
						 	 } 
						 }
					}	 	 
			if(document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'')){
				var avg=document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value;
				if(avg!=""){
					var avgYtd = replaceingComma(document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value);
					var poolYtd = replaceingComma(document.getElementById('MonthPool'+datarownum+visionPlanDataACSize+'').value);
					if($("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").length>0){
					   	   var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
					 	}else{
					 		  var datarownum=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-rownum');
					 	}
				   	if(avgYtd && avgYtd.indexOf("-") == 0){
						poolRate = ((Number(poolYtd)/Number(avgYtd))*(noOfDaysInYear/sumOfMths));
						poolRate = poolRate*100;
						poolRate = setPrecision(poolRate);
						document.getElementById('MonthPoolRate'+datarownum+visionPlanDataACSize+'').value = fnAddComma1(poolRate.toString());
					}else{
						poolRate = (Number(poolYtd)/Number(avgYtd))*(noOfDaysInYear/sumOfMths);
						poolRate = poolRate*100;
						poolRate = setPrecision(poolRate);
						document.getElementById('MonthPoolRate'+datarownum+visionPlanDataACSize+'').value = fnAddComma1(poolRate.toString());
					}
					
					var interstRate =((Number(document.getElementById('MonthPL'+datarownum+visionPlanDataACSize+'').value)/Number(document.getElementById('MonthAverage'+datarownum+visionPlanDataACSize+'').value))*noOfDaysInYear/sumOfMths)*100;
					document.getElementById('MonthcustRate'+datarownum+visionPlanDataACSize+'').value = (isNaN(interstRate) || interstRate == 0.00) ? "" : fnAddComma1(interstRate.toString());
					var sprad = 0;
						if($("#tab1 > #gridtableID > tbody > tr:nth-child("+L+") > td").length>0){
					   	   var datamrltype=$("#tab1 > #gridtableID > tbody > tr:nth-child("+L+") > td").attr('data-mrltype');
					 	}else{
					 		var datamrltype=$("#tab1 > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-mrltype');
					 	}
				 	
					if(datamrltype == "10") sprad = interstRate -  poolRate
					else sprad = poolRate - interstRate;
					document.getElementById('Monthspread'+datarownum+visionPlanDataACSize+'').value = (isNaN(sprad) || sprad == 0.00) ? "" : fnAddComma1(sprad.toString());
				}
			 }
		 }
	  }

		var tot=0;
		for(var i=0;i<visionPlanDataACSize;i++){
			if(document.getElementById('AvgMonthmrl'+visionPlanProdACSize+i+'')){
				  var Inval=document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+i+'').value;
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
   			 document.getElementById('AvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=fnAddComma1(tot.toFixed(2),2);
 			 document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value=tot;
		 }else{
		   	 document.getElementById('AvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		 	 document.getElementById('sesAvgMonthmrl'+visionPlanProdACSize+visionPlanDataACSize+'').value="";
		}  
		 for(var i=0;i<visionPlanProdACSize;i++){
	   		  for(var L=0;L<visionPlanDataACSize;L++){
				 if(document.getElementById('MonthEop'+i+L+'')){
					 var val=document.getElementById('MonthEop'+i+L+'').value;
					if(stringHasValue(val)){
						val=replaceingComma(val);
				   	 	document.getElementById('MonthEop'+i+L+'').value=fnAddComma1(val,2);
					}
				 }
				 if(document.getElementById('MonthPL'+i+L+'')){
					 var val=document.getElementById('MonthPL'+i+L+'').value;
					if(stringHasValue(val)){
						val=replaceingComma(val);
				   	 	document.getElementById('MonthPL'+i+L+'').value=fnAddComma1(val,2);
					}
				 }
				 if(document.getElementById('MonthTranVol'+i+L+'')){
					 var val=document.getElementById('MonthTranVol'+i+L+'').value;
					if(stringHasValue(val)){
						val=replaceingComma(val);
				   	 	document.getElementById('MonthTranVol'+i+L+'').value=fnAddComma1(val,2);
					}
				 }
				 if(document.getElementById('MonthTranCnt'+i+L+'')){
					 var val=document.getElementById('MonthTranCnt'+i+L+'').value;
					if(stringHasValue(val)){
						val=replaceingComma(val);
				   	 	document.getElementById('MonthTranCnt'+i+L+'').value=fnAddComma1(val,2);
					}
				 }
			 }
	     }
	   
}
 


</script>