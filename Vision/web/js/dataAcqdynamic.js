
function fnScriptSavePopUp(preType,preDet,readType,readDet,sourcetype,SourceDet,targetType,targetDet,interType,interDet,index){
	  var preTypeValue = document.getElementById('lstPreactTypePop').value;
		  if(document.getElementById('lstPreactTypePop').value !='-1'){
			 document.getElementById(preType).value = preTypeValue;
		  }else if(document.getElementById('lstPreactTypePop').value ='-1'){
		  	document.getElementById(preType).value ='-1';
	  	  }	  
	  var preDetvalue = document.getElementById('txtPreactDetPop').value;
		  if(stringHasValue(preDetvalue)){
			 document.getElementById(preDet).value = preDetvalue;
		  }else{
		     document.getElementById(preDet).value = "";
		  }
	  var readTypevalue = document.getElementById('lstReadTypePop').value;
		  if(document.getElementById('lstReadTypePop').value !='-1'){
		     document.getElementById(readType).value = readTypevalue; 
		  }else if(document.getElementById('lstPreactTypePop').value ='-1'){
			 document.getElementById(readType).value ='-1';
		  }
	  var readDetvalue = document.getElementById('txtReadDetPop').value;
		  if(stringHasValue(readDetvalue)){
		     document.getElementById(readDet).value = readDetvalue; 
		  }else{
		    document.getElementById(readDet).value = "";
		  } 
	  var sourcetypevalue = document.getElementById('lstsourceTypePop').value;
		  if(document.getElementById('lstsourceTypePop').value !='-1'){
		     document.getElementById(sourcetype).value = sourcetypevalue; 
		  }else if(document.getElementById('lstsourceTypePop').value ='-1'){
			  document.getElementById(sourcetype).value ='-1';
		  }
	  var SourceDetvalue = document.getElementById('txtsourceDetPop').value;
		  if(stringHasValue(SourceDetvalue)){
		     document.getElementById(SourceDet).value = SourceDetvalue; 
		  }else{
		   document.getElementById(SourceDet).value ="";
		  } 
	  var targetTypevalue = document.getElementById('lsttargetTypePop').value;
		  if(document.getElementById('lsttargetTypePop').value !='-1'){
		     document.getElementById(targetType).value = targetTypevalue; 
		  }else if(document.getElementById('lsttargetTypePop').value ='-1'){
			 document.getElementById(targetType).value ='-1';
		  }
	  var targetDetvalue = document.getElementById('txttargetDetPop').value;
		  if(stringHasValue(targetDetvalue)){
		     document.getElementById(targetDet).value = targetDetvalue; 
		  }else{
		   document.getElementById(targetDet).value = "";
		  }
	  var interTypevalue = document.getElementById('lstintegrityPop').value;
		  if(document.getElementById('lstintegrityPop').value !='-1'){
		     document.getElementById(interType).value = interTypevalue; 
		  }else if(document.getElementById('lstintegrityPop').value ='-1'){
			 document.getElementById(interType).value ='-1';
		  }
	  var interDetvalue = document.getElementById('txtintegrityDetPop').value;	
		  if(stringHasValue(interDetvalue)){
		     document.getElementById(interDet).value = interDetvalue; 
		  }else{
		     document.getElementById(interDet).value ="";
		  } 
	  document.getElementById('lightcontentScripts').style.display='none';
	  $('#lightcontentScripts > #commonOverlay').remove();
	  $('body > #commonOverlay').remove();
	  return false;
}

function fnScriptClosePopUp(preType,preDet,readType,readDet,sourcetype,SourceDet,targetType,targetDet,interType,interDet,index){
	document.getElementById('lstPreactTypePop').value='-1';
	$('#lstPreactTypePop').trigger("liszt:updated");
	
	document.getElementById('txtPreactDetPop').value="";
	
	document.getElementById('lstReadTypePop').value="-1";
	$('#lstReadTypePop').trigger("liszt:updated");
	
	document.getElementById('txtReadDetPop').value="";
	
	document.getElementById('lstsourceTypePop').value="-1";
	$('#lstsourceTypePop').trigger("liszt:updated");
	
	document.getElementById('txtsourceDetPop').value="";
	
	document.getElementById('lsttargetTypePop').value="-1";
	$('#lsttargetTypePop').trigger("liszt:updated");
	
	document.getElementById('txttargetDetPop').value="";
	
	document.getElementById('lstintegrityPop').value="-1";
	$('#lstintegrityPop').trigger("liszt:updated");
	
	document.getElementById('txtintegrityDetPop').innerHTML="";
	document.getElementById('txtintegrityDetPop').value="";
	
	$('#lightcontentScripts > #commonOverlay').remove();
	document.getElementById('lightcontentScripts').style.display='none';
	$('body > #commonOverlay').remove();
	return false;
}

function fnOpenPopUp(hidID,excelhid,exceltemphid,index){
    var hidValue= document.getElementById(hidID).value;
		if(stringHasValue(hidValue)){
			document.getElementById('txtDetailPop').value = hidValue;
		}else{
		   document.getElementById('txtDetailPop').value = "";
		}
    var exchidValue=document.getElementById(excelhid).value;
		if(stringHasValue(exchidValue)){
			document.getElementById('txtExcFilePop').value = exchidValue;
		}else{
		   document.getElementById('txtExcFilePop').value = "";
		}
    var temphidvalue=document.getElementById(exceltemphid).value;
		if(stringHasValue(temphidvalue)){
			document.getElementById('txtExcelTempPop').value = temphidvalue;
		}else{
		   document.getElementById('txtExcelTempPop').value = "";
		}		
	$('.savePopUp').attr('onClick',  "fnSavePopUp('"+hidID+"','"+excelhid+"','"+exceltemphid+"','"+index+"')");
	$('.closePopUp').attr('onClick', "fnClosePopUp('"+hidID+"','"+excelhid+"','"+exceltemphid+"','"+index+"')");

	document.getElementById('lightcontentSelf').style.display='block';
	$("#lightcontentSelf" ).draggable({
        containment: "body",
        cursor: "move",
        handle:".wowwindow-controlbar"
    });
	$('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
	return false;
}

function fnSavePopUp(hidID ,excelhid,exceltemphid,index){
  var hidValue = document.getElementById('txtDetailPop').value;
	  if(stringHasValue(hidValue)){
		 document.getElementById(hidID).value = hidValue;
	  }else{
	  	document.getElementById(hidID).value ="";
	  }
  var exchidValue = document.getElementById('txtExcFilePop').value;
	  if(stringHasValue(exchidValue)){
		 document.getElementById(excelhid).value = exchidValue;
	  }else{
	     document.getElementById(excelhid).value ="";
	  }
  var temphidvalue = document.getElementById('txtExcelTempPop').value;
	  if(stringHasValue(temphidvalue)){
	     document.getElementById(exceltemphid).value = temphidvalue; 
	  }else{
	    document.getElementById(exceltemphid).value ="";
	  }
  $('body > #commonOverlay').remove();
  document.getElementById('lightcontentSelf').style.display='none';
  $('#lightcontentSelf > #commonOverlay').remove();
  return false;
}

function fnClosePopUp(hidID,excelhid,exceltemphid,index){
	document.getElementById('txtDetailPop').value="";
	document.getElementById('txtExcFilePop').value="";
	document.getElementById('txtExcelTempPop').value="";
	$('#lightcontentSelf > #commonOverlay').remove();
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentSelf').style.display='none';
	return false;
}

function fnContClosePopUp(connType,connDet,dataType,dataDet,chkaccess,serverDet,startDay,starttime,endDay,endtime,index){
	document.getElementById('lstConnectivityPop').value="-1";
	$('#lstConnectivityPop').trigger("liszt:updated");
	
	document.getElementById('txtConnectDetPop').innerHTML="";
	document.getElementById('txtConnectDetPop').value="";
	
	document.getElementById('lstdataTypePop').value="-1";
	$('#lstdataTypePop').trigger("liszt:updated");
	
	document.getElementById('txtDataDetPop').value="";
	
	document.getElementById('txtserverDetPop').value="";

	/*document.getElementById('txtAdfStartPop').value="-1";
	$('#txtAdfStartPop').trigger("liszt:updated"); 
	
	document.getElementById('txtStartTimepop').innerHTML="";
	document.getElementById('txtStartTimepop').value="";
	
	document.getElementById('txtAdfEndPop').value="-1";
	$('#txtAdfEndPop').trigger("liszt:updated");
	
	document.getElementById('txtEndTimePop').value="";*/
	
	$('#lightcontentConnect > #commonOverlay').remove();
	document.getElementById('lightcontentConnect').style.display='none';
	$('body > #commonOverlay').remove();
	return false;
}

function lightclosereviewMapping(){
	document.getElementById('lightcontentreviewMapping').style.display='none';
	document.getElementById('fadecontentreviewMapping').style.display='none';
	document.getElementById('lightcontentreviewMapping').innerHTML='';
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

function fnScriptsPopUp(preType,preDet,readType,readDet,sourcetype,SourceDet,targetType,targetDet,interType,interDet,index){
    var preTypevalue= document.getElementById(preType).value;
		if(stringHasValue(preTypevalue) && preTypevalue!='-1'){
			document.getElementById('lstPreactTypePop').value = preTypevalue;
			$('#lstPreactTypePop').trigger("liszt:updated");
		}else{	
			document.getElementById('lstPreactTypePop').value ='-1';
			$('#lstPreactTypePop').trigger("liszt:updated");
		}
    var preActvalue=document.getElementById(preDet).value;
		if(stringHasValue(preActvalue)){
			document.getElementById('txtPreactDetPop').value = preActvalue;
		}else{
		   document.getElementById('txtPreactDetPop').value = "";
		}
		if(document.getElementById('lstPreactTypePop').value=="MACROVAR"){
		   document.getElementById('imgPreactivityScripts').style.display = "inline-block";
		   document.getElementById('popImgScriptDetails').style.display = "inline-block";
		}else{
		   document.getElementById('imgPreactivityScripts').style.display = "none";
		   document.getElementById('popImgScriptDetails').style.display = "none";
		}
	var readTypevalue=document.getElementById(readType).value;
	    if(stringHasValue(readTypevalue)){
			document.getElementById('lstReadTypePop').value = readTypevalue;
			$('#lstReadTypePop').trigger("liszt:updated");
		}else{
			document.getElementById('lstReadTypePop').value ="-1";
			$('#lstReadTypePop').trigger("liszt:updated");
		} 
	var readDetvalue=document.getElementById(readDet).value;
		if(stringHasValue(readDetvalue)){
			document.getElementById('txtReadDetPop').value = readDetvalue;
		}else{
	      document.getElementById('txtReadDetPop').value = "";
	    }
		if(document.getElementById('lstReadTypePop').value=="MACROVAR"){
		    document.getElementById('imgAcquisitionReadinessScripts').style.display = "inline-block";
		    document.getElementById('popImgReadScriptDetails').style.display = "inline-block";
		}else{
		    document.getElementById('imgAcquisitionReadinessScripts').style.display = "none";
		    document.getElementById('popImgReadScriptDetails').style.display = "none";
		}
	var sourceTypevalue=document.getElementById(sourcetype).value;
		if(stringHasValue(sourceTypevalue)){
			document.getElementById('lstsourceTypePop').value = sourceTypevalue;
			$('#lstsourceTypePop').trigger("liszt:updated");
		}else{
			document.getElementById('lstsourceTypePop').value ="-1";
			$('#lstsourceTypePop').trigger("liszt:updated");
		}
	var sourceDetvalue=document.getElementById(SourceDet).value;
		if(stringHasValue(sourceDetvalue)){
			document.getElementById('txtsourceDetPop').value = sourceDetvalue;
		}else{
	       document.getElementById('txtsourceDetPop').value = "";
	    }
		if(document.getElementById('lstsourceTypePop').value=="MACROVAR"){
		    document.getElementById('imgSourceServerScript').style.display = "inline-block";
		    document.getElementById('popImgScrScriptDetails').style.display = "inline-block";
		}else{
		    document.getElementById('imgSourceServerScript').style.display = "none";
		    document.getElementById('popImgScrScriptDetails').style.display = "none";
		}
	var targetTypevalue=document.getElementById(targetType).value;
		if(stringHasValue(targetTypevalue)){
			document.getElementById('lsttargetTypePop').value = targetTypevalue;
			$('#lsttargetTypePop').trigger("liszt:updated");
		}else{
			document.getElementById('lsttargetTypePop').value ="-1";
			$('#lsttargetTypePop').trigger("liszt:updated");
		}
    var targetDetvalue=document.getElementById(targetDet).value;
		if(stringHasValue(targetDetvalue)){
			document.getElementById('txttargetDetPop').value = targetDetvalue;
		}else{
	      document.getElementById('txttargetDetPop').value = "";
	    }
	    if(document.getElementById('lsttargetTypePop').value=="MACROVAR"){
		    document.getElementById('imgTargetServerScript').style.display = "inline-block";
		    document.getElementById('popImgtrgtScriptDetails').style.display = "inline-block";	    
		}else{
		    document.getElementById('imgTargetServerScript').style.display = "none";
		    document.getElementById('popImgtrgtScriptDetails').style.display = "none";
		} 
    var interTypevalue=document.getElementById(interType).value;
		if(stringHasValue(interTypevalue)){
			document.getElementById('lstintegrityPop').value = interTypevalue;
			$('#lstintegrityPop').trigger("liszt:updated");
	    }else{
			document.getElementById('lstintegrityPop').value ="-1";
			$('#lstintegrityPop').trigger("liszt:updated");
		}
    var interDetvalue=document.getElementById(interDet).value;
		if(stringHasValue(interDetvalue)){
			document.getElementById('txtintegrityDetPop').value = interDetvalue;
		}else{
	       document.getElementById('txtintegrityDetPop').value = "";
	    }
	    if(document.getElementById('lstintegrityPop').value=="MACROVAR"){
		    document.getElementById('imgIntegrityScriptName').style.display = "inline-block";
		    document.getElementById('popImgintScriptDetails').style.display = "inline-block";
		}else{
		    document.getElementById('imgIntegrityScriptName').style.display = "none";
		    document.getElementById('popImgintScriptDetails').style.display = "none";
		}
	$('.savePopUp').attr('onClick',  "fnScriptSavePopUp('"+preType+"','"+preDet+"','"+readType+"','"+readDet+"','"+sourcetype+"','"+SourceDet+"','"+targetType+"','"+targetDet+"','"+interType+"','"+interDet+"','"+index+"')");
	$('.closePopUp').attr('onClick', "fnScriptClosePopUp('"+preType+"','"+preDet+"','"+readType+"','"+readDet+"','"+sourcetype+"','"+SourceDet+"','"+targetType+"','"+targetDet+"','"+interType+"','"+interDet+"','"+index+"')");
	$('#lightcontentScripts').append('<div id="commonOverlay"></div>');
		var h=$('#center').parent().height();
		var Ch=(h*95)/100;
		$('#lightcontentScriptsMainDiv').css('height',Ch-100);
	
	document.getElementById('lightcontentScripts').style.display='block';
	$('#lightcontentScripts > #commonOverlay').remove();
	$('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
	$("#lightcontentScripts" ).draggable({
        containment: "body",
        cursor: "move",
        handle:".wowwindow-controlbar"
	});
	return false;
}

function fnMacroChange(fieldID,tarField1,tarField2,tarField3,tarField4){
	if(document.getElementById(fieldID).value=="MACROVAR"){
		document.getElementById(tarField1).style.display = "inline-block";
		if(document.getElementById(tarField2))
			document.getElementById(tarField2).style.display = "inline-block";
		document.getElementById(tarField3).value='';
		if(document.getElementById(tarField4))
			document.getElementById(tarField4).value='';
	}else{
		document.getElementById(tarField1).style.display = "none";
		if(document.getElementById(tarField2))
			document.getElementById(tarField2).style.display = "inline-block";
		document.getElementById(tarField3).value='';
		if(document.getElementById(tarField4))
			document.getElementById(tarField4).value='';
	}
}
function fnScriptMacroChange(fieldID,tarField1,tarField2,tarField3,tarField4){
	if(document.getElementById(fieldID).value=="MACROVAR"){
		document.getElementById(tarField1).style.display = "inline-block";
		if(document.getElementById(tarField2))
			document.getElementById(tarField2).style.display = "inline-block";
		document.getElementById(tarField3).value='';
		if(document.getElementById(tarField4))
			document.getElementById(tarField4).value='';
	}else{
		document.getElementById(tarField1).style.display = "none";
		if(document.getElementById(tarField2))
			document.getElementById(tarField2).style.display = "none";
		document.getElementById(tarField3).value='';
		if(document.getElementById(tarField4))
			document.getElementById(tarField4).value='';
	}
}

function fnHashVariables(target1,Desc,title){
	var valTarget1 = document.getElementById(target1).value;
	    if(title =="Connectivity Details"){            
	    	var query = "select VARIABLE_NAME, VARIABLE_NAME VARIABLE_NAME_DESC from VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_TYPE=2 AND SCRIPT_TYPE='MACROVAR' AND VARIABLE_STATUS = 0 AND ( "
				if(stringHasValue(title)){
					var tileType = '{CONNECTIVITY_TYPE';
					query =  query+" VARIABLE_SCRIPT LIKE '"+tileType+"---! ";
				}
				if(stringHasValue(valTarget1)){
					query =  query+" AND VARIABLE_NAME LIKE ___"+valTarget1+"---! ";
				}
	    		query = query + " OR VARIABLE_NAME = 'DUMMY_ALLOWED_CONNECTIONS_DETAILS') ";
				query = query + " ORDER BY VARIABLE_NAME";
				fnQueryString(target1, '', '', "<message:message code='variable'/> <message:message code='name'/>", '', '', title, query, 1,"VARIABLE_NAME");
	    }else if(title =="Database Connectivity Details"){
	    	var query = "select VARIABLE_NAME, VARIABLE_NAME VARIABLE_NAME_DESC from VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_TYPE=2 AND SCRIPT_TYPE='MACROVAR' AND VARIABLE_STATUS = 0 "
	    		if(stringHasValue(title)){
	    			var tileType1 = '{DATABASE_TYPE';
			    	query =  query+" AND VARIABLE_SCRIPT LIKE '"+tileType1+"---! ";
	    		}		                                                                
	    		if(stringHasValue(valTarget1)){
	    			query =  query+" AND VARIABLE_NAME LIKE ___"+valTarget1+"---! ";
	    		}
	    		query = query + " ORDER BY VARIABLE_NAME";
	    		fnQueryString(target1, '', '', "<message:message code='variable'/> <message:message code='name'/>", '', '', title, query, 1,"VARIABLE_NAME");	
	    }else{
	    	var query = "select VARIABLE_NAME, VARIABLE_NAME VARIABLE_NAME_DESC from VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_TYPE=2  AND VARIABLE_STATUS = 0 "
	    		if(stringHasValue(title)){
		        	var	tileType2 ='{CONNECTIVITY_TYPE';
		        	var	tileType3 =	'{DATABASE_TYPE';
		        	query =  query+" AND VARIABLE_SCRIPT NOT LIKE '"+tileType2+"---! ";
		        	query =  query+" AND VARIABLE_SCRIPT NOT LIKE '"+tileType3+"---! ";
	        	}
	        	if(stringHasValue(valTarget1)){
	    			query =  query+" AND VARIABLE_NAME LIKE ___"+valTarget1+"---! ";
	        	}
	        	query = query + " ORDER BY VARIABLE_NAME";	
	        	fnQueryString(target1, '', '', "<message:message code='variable'/> <message:message code='name'/>", '', '', title, query, 1,"VARIABLE_NAME");		   
       }
 }

function fnConnectivityDetailsPop(txtConnectDetPop, lstConnectivityPop){
	 var txtConnectivityDetails=document.getElementById('txtConnectDetPop').value;
     var lstConnectivityType=document.getElementById('lstConnectivityPop').value;
     var terminal = document.getElementById(lstConnectivityPop);
     var selectedText = terminal.options[terminal.selectedIndex].text;
	 var queryString='';
		 queryString = $("#frmDataAcq").serialize();
		 queryString=queryString+'&conDet='+txtConnectivityDetails;
		 queryString=queryString+'&ConType='+lstConnectivityType;
		 queryString=queryString+'&SelectedText='+selectedText; 
		 
		if(document.getElementById('lightcontent')){
	        var c=$('#lightcontent').attr('class');
		    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
				$(".slidingDiv").slideToggle();
				$(this).toggleClass("expanded");
				if(screen.height<=768){
					$('.white_overlaycontent').toggleClass("expand1");
				}else{
					$('.white_overlaycontent').toggleClass("expand");
				}
		    }
		}	
		if(ajx_req1){
			ajx_req1.abort();
		}
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'connectivityDetailsPopDynamic.html',
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			data: queryString,
			beforeSend: function (){
				document.getElementById('lightcontentreviewMapping').style.display='none';
				document.getElementById('fadecontentreviewMapping').style.display='none';	
				showProgressBar();
			},complete: function (){
				hideProgressBar();
				document.getElementById('lightcontentreviewMapping').style.display='block';
				document.getElementById('fadecontentreviewMapping').style.display='block';
			},success: function(output) {
				if(output!="" && output!="0"){
					$('#lightcontentreviewMapping').html(output);
						$("#lightcontentreviewMapping" ).draggable({
						        containment: "body",
						        cursor: "move",
						        handle:".wowwindow-controlbar"
							});
				}else{
					$('#lightcontentreviewMapping').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
					   $("#lightcontentreviewMapping" ).draggable({
						        containment: "body",
						        cursor: "move",
						        handle:".wowwindow-controlbar"
					});
				}
			}
		});
}

function fnDbConnectivityDetailsPop(lstdataTypePop,txtDataDetPop){
	var txtDatabaseConnectivityDetails=document.getElementById('txtDataDetPop').value;
	var lstDbConnectivityType=document.getElementById('lstdataTypePop').value;
	var terminal = document.getElementById(lstdataTypePop);
    var selectedText = terminal.options[terminal.selectedIndex].text;
	var queryString='';
		queryString = $("#frmDataAcq").serialize();
		queryString=queryString+'&DbConDet='+txtDatabaseConnectivityDetails;
		queryString=queryString+'&DbConType='+lstDbConnectivityType;
		queryString=queryString+'&SelectedText='+selectedText;
		
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
	    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
			$(".slidingDiv").slideToggle();
			$(this).toggleClass("expanded");
			if(screen.height<=768){
				$('.white_overlaycontent').toggleClass("expand1");
			}else{
				$('.white_overlaycontent').toggleClass("expand");
			}
	    }
	}
	if(ajx_req1){
	   ajx_req1.abort();
	}
	debugger;
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dbConnectivityDetailsPopDynamic.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		cache: false,
		data: queryString,
		beforeSend: function (){
 	  		document.getElementById('lightcontentreviewMapping').style.display='none';
			document.getElementById('fadecontentreviewMapping').style.display='none';	
			showProgressBar();
		},complete: function (){
			hideProgressBar();
			document.getElementById('lightcontentreviewMapping').style.display='block';
			document.getElementById('fadecontentreviewMapping').style.display='block';
			
			if(document.getElementById('txtPopDbConnectivityType')){
				/*Check URL is inserted in DB*/
				if(document.getElementById('htxtpopDburl')){
					if(stringHasValue(document.getElementById('htxtpopDburl').value)){
						document.getElementById('txtpopDburl').value=document.getElementById('htxtpopDburl').value;
					}
				}else{
					/*URL not der means form URL based on Input text*/
					if(document.getElementById('txtPopDbConnectivityType').value == "ORACLE"){
						fnGenerateOralceConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "MYSQL"){
						fnGenerateMySqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "MSSQL"){
						fnGenerateMsSqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "POSTGRESQL"){
						fnGeneratePostgreSqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "SYBASE"){
						fnGenerateSybaseConnectionURL();
					}
				}
			}
			
		},success: function(output) {
			if(output!="" && output!="0"){
				$('#lightcontentreviewMapping').html(output);
	               $("#lightcontentreviewMapping" ).draggable({
				        containment: "body",
				        cursor: "move",
				        handle:".wowwindow-controlbar"
					});
			}else{
				$('#fadecontentreviewMapping').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
				 $("#lightcontentreviewMapping" ).draggable({
				        containment: "body",
				        cursor: "move",
				        handle:".wowwindow-controlbar"
					});
			}
		}
	});
}


function fnDataScriptPopup(txtparams,messagecode){
	var txtParamDet=document.getElementById(txtparams).value;  
	var txtParamMes="";
	if(messagecode =="Preactivity Script")
		txtParamMes="preactivityScripts";
	else if(messagecode =="Acquisition Readiness Script")
		txtParamMes="acquisitionReadinessScripts";
	else if(messagecode =="Source Server Script")
		txtParamMes="sourceServerScript";
	else if(messagecode =="Target Server Script")
		txtParamMes="targetServerScript";
	else if(messagecode =="Integrity Script Name")
		txtParamMes="integrityScriptName";
	
	var queryString='';
		queryString = $("#frmDataAcq").serialize();
		queryString=queryString+'&ScriptDet='+txtParamDet;
		queryString=queryString+'&ScriptMes='+txtParamMes;
		
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
	    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
			$(".slidingDiv").slideToggle();
			$(this).toggleClass("expanded");
			if(screen.height<=768){
				$('.white_overlaycontent').toggleClass("expand1");
			}else{
				$('.white_overlaycontent').toggleClass("expand");
			}
	    }
	}
	if(ajx_req1){
		ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'scriptsDetailsPopDynamic.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
 	  		document.getElementById('lightcontentreviewMapping').style.display='none';
			document.getElementById('fadecontentreviewMapping').style.display='none';	
			showProgressBar();
		},complete: function (){
			hideProgressBar();
			document.getElementById('lightcontentreviewMapping').style.display='block';
			document.getElementById('fadecontentreviewMapping').style.display='block';
		},success: function(output) {
			if(output!="" && output!="0"){
				$('#lightcontentreviewMapping').html(output);
			}else{
				$('#fadecontentreviewMapping').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			}
		}
	});
}

function fnConnectPopUp(connType,connDet,dataType,dataDet,chkaccess,serverDet,startDay,starttime,endDay,endtime,index){
   var connTypeValue= document.getElementById(connType).value;
		if(stringHasValue(connTypeValue)){
			document.getElementById('lstConnectivityPop').value = connTypeValue;
			$('#lstConnectivityPop').trigger("liszt:updated");	
		}else{
			document.getElementById('lstConnectivityPop').value ="-1";
			$('#lstConnectivityPop').trigger("liszt:updated");
		}
   var connvalue=document.getElementById(connDet).value;
		if(stringHasValue(connvalue)){
			document.getElementById('txtConnectDetPop').value = connvalue;
		}else{
	      document.getElementById('txtConnectDetPop').value = "";
	    }    
	  	if(document.getElementById('lstConnectivityPop').value=="MACROVAR"){
		    document.getElementById('imgConnectivityDetails').style.display = "inline-block";
		    document.getElementById('popImgConnectivityDetails').style.display = "inline-block";    
		}else if(document.getElementById('lstConnectivityPop').value!="-1"){
		    document.getElementById('imgConnectivityDetails').style.display = "none";
		    document.getElementById('popImgConnectivityDetails').style.display = "inline-block";
		}
    var dataTypevalue=document.getElementById(dataType).value;
		if(stringHasValue(dataTypevalue)){
			document.getElementById('lstdataTypePop').value = dataTypevalue;
			$('#lstdataTypePop').trigger("liszt:updated");
		}else{
			document.getElementById('lstdataTypePop').value ="-1";
			$('#lstdataTypePop').trigger("liszt:updated");
		}
	var dataDetvalue=document.getElementById(dataDet).value;
	 	if(stringHasValue(dataDetvalue)){
			document.getElementById('txtDataDetPop').value = dataDetvalue;
		}else{
	      document.getElementById('txtDataDetPop').value = "";
	    }
	    if(document.getElementById('lstdataTypePop').value=="MACROVAR"){
			document.getElementById('imgDatabaseConnectivityDetails').style.display = "inline-block";
			document.getElementById('popImgDatabaseConnectivityDetails').style.display = "inline-block";
		}else if(document.getElementById('lstdataTypePop').value!="-1"){
			document.getElementById('imgDatabaseConnectivityDetails').style.display = "none";
			document.getElementById('popImgDatabaseConnectivityDetails').style.display = "inline-block";
		}     
	var chkaccessValue=document.getElementById(chkaccess).value;
		if(stringHasValue(chkaccessValue) && chkaccessValue =="Y"){	
		 	$('#chkAcessPop').prop('checked',true);
		}else{
		   	$('#chkAcessPop').prop('checked',false);
		}
	var serverDetValue=document.getElementById(serverDet).value;
		if(stringHasValue(serverDetValue)){
			document.getElementById('txtserverDetPop').value = serverDetValue;
		}else{
	      document.getElementById('txtserverDetPop').value = "";
	    }
	/*var startDayValue=document.getElementById(startDay).value;
		if(stringHasValue(startDayValue)){
			if ((startDayValue%1) == 0 && (startDayValue) !="-1" ){
				var strStarDay = parseInt(startDayValue)-1;
			}
		 	if(strStarDay == 0){
				document.getElementById('txtAdfStartPop').value = "CBD";
		  	}else if(typeof strStarDay === 'number'){
		  	  var b = strStarDay
		  	  startDayValue =b;
		  	  document.getElementById('txtAdfStartPop').value = "CBD + "+startDayValue;
		  	}else if(stringHasValue(startDayValue) && !startDayValue){ 
		  	   var a = startDayValue.split(" + ")
		  	   startDayValue =a[1];  
		  	   document.getElementById('txtAdfStartPop').value = "CBD + "+startDayValue;  
		  	}else
		  	   document.getElementById('txtAdfStartPop').value=startDayValue;
			   $('#txtAdfStartPop').trigger("liszt:updated");
		}else{
			document.getElementById('txtAdfStartPop').value="-1";
			$('#txtAdfStartPop').trigger("liszt:updated");
		} 
	var starttimeValue=document.getElementById(starttime).value;
		if(stringHasValue(starttimeValue)){
			document.getElementById('txtStartTimepop').value = starttimeValue;
		}else{ 
	      document.getElementById('txtStartTimepop').value ="";
	    }	
	var endDayValue=document.getElementById(endDay).value;
		if(stringHasValue(endDayValue)){
			if ((endDayValue%1) == 0 && (endDayValue) !="-1" ){
				var strEndDay = parseInt(endDayValue)-1;
			}
		 	if(strEndDay == 0){
				document.getElementById('txtAdfEndPop').value = "CBD";
		  	}else if(typeof strEndDay === 'number'){
		  		var b = strEndDay
		  		endDayValue =b;
		  		document.getElementById('txtAdfEndPop').value = "CBD + "+endDayValue;
	  	}else if(stringHasValue(endDayValue) && !endDayValue){ 
	  	       var a = endDayValue.split(" + ")
	  	       endDayValue =a[1]; 
	  	       document.getElementById('txtAdfEndPop').value = "CBD + "+endDayValue;  
	  	}else
	  	   document.getElementById('txtAdfEndPop').value=endDayValue;
		   $('#txtAdfEndPop').trigger("liszt:updated");
	    }else{
	       document.getElementById('txtAdfEndPop').value="-1";
	       $('#txtAdfEndPop').trigger("liszt:updated");
	    } 
	var endtimeValue=document.getElementById(endtime).value;
	    if(stringHasValue(endtimeValue)){
			document.getElementById('txtEndTimePop').value = endtimeValue;
		}else{
		   document.getElementById('txtEndTimePop').value = "";
		} */
		$('.savePopUp').attr('onClick',  "fnContSavePopUp('"+connType+"','"+connDet+"','"+dataType+"','"+dataDet+"','"+chkaccess+"','"+serverDet+"','"+startDay+"','"+starttime+"','"+endDay+"','"+endtime+"','"+index+"')");
		$('.closePopUp').attr('onClick', "fnContClosePopUp('"+connType+"','"+connDet+"','"+dataType+"','"+dataDet+"','"+chkaccess+"','"+serverDet+"','"+startDay+"','"+starttime+"','"+endDay+"','"+endtime+"','"+index+"')");
		$('#lightcontentConnect').append('<div id="commonOverlay"></div>');
		document.getElementById('lightcontentConnect').style.display='block';
	
		var h=$('#center').parent().height();
		var Ch=(h*95)/100;
		$('#lightcontentConnectMainDiv').css('height',Ch-100);
		$('#lightcontentConnect > #commonOverlay').remove();
		$("#lightcontentConnect" ).draggable({
	        containment: "body",
	        cursor: "move",
	        handle:".wowwindow-controlbar"
	   });
		$('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
		return false;
}
function fnSaveCredentialsForAll(connType,connDet,dataType,dataDet,chkaccess,serverDet,startDay,starttime,endDay,endtime,index){
	connType = connType.substring(0,connType.indexOf(index));
	connDet = connDet.substring(0,connDet.indexOf(index));
	dataType = dataType.substring(0,dataType.indexOf(index));
	dataDet = dataDet.substring(0,dataDet.indexOf(index));
	chkaccess = chkaccess.substring(0,chkaccess.indexOf(index));
	serverDet = serverDet.substring(0,serverDet.indexOf(index));
	
	for(var colIndex=0;colIndex <= intInitIndex; colIndex++){
		var connTypeValue = document.getElementById('lstConnectivityPop').value;
		if(document.getElementById('lstConnectivityPop').value !='-1'){
			document.getElementById(connType + colIndex).value = connTypeValue;
		}else if(document.getElementById('lstConnectivityPop').value ='-1'){
			document.getElementById(connType + colIndex).value ='-1';
		}	  
		var connvalue = document.getElementById('txtConnectDetPop').value;
		if(stringHasValue(connvalue)){
			document.getElementById(connDet + colIndex).value = connvalue;
		}else{
			document.getElementById(connDet + colIndex).value = "";
		}
		var dataTypevalue = document.getElementById('lstdataTypePop').value;
		if(document.getElementById('lstdataTypePop').value !='-1'){
			document.getElementById(dataType + colIndex).value = dataTypevalue;    
		}else if(document.getElementById('lstdataTypePop').value ='-1'){
			document.getElementById(dataType + colIndex).value ='-1';
		}
		var dataDetvalue = document.getElementById('txtDataDetPop').value;
		if(stringHasValue(dataDetvalue)){
			document.getElementById(dataDet + colIndex).value = dataDetvalue; 
		}else{
			document.getElementById(dataDet + colIndex).value = "";
		}
		if($('#chkAcessPop').attr('checked')){
			document.getElementById(chkaccess + colIndex).value = "Y";    
		}else{  
			document.getElementById(chkaccess + colIndex).value = "N";
		}
		var serverDetValue = document.getElementById('txtserverDetPop').value;
		if(stringHasValue(serverDetValue)){
			document.getElementById(serverDet + colIndex).value = serverDetValue; 
		}else{
			document.getElementById(serverDet + colIndex).value = "";
		}
	}	 
}
function fnContSavePopUp(connType,connDet,dataType,dataDet,chkaccess,serverDet,startDay,starttime,endDay,endtime,index){
	 var connTypeValue = document.getElementById('lstConnectivityPop').value;
		 if(document.getElementById('lstConnectivityPop').value !='-1'){
		     document.getElementById(connType).value = connTypeValue;
		 }else if(document.getElementById('lstConnectivityPop').value ='-1'){
		  document.getElementById(connType).value ='-1';
		 }	  
	 var connvalue = document.getElementById('txtConnectDetPop').value;
		 if(stringHasValue(connvalue)){
		 document.getElementById(connDet).value = connvalue;
		 }else{
		    document.getElementById(connDet).value = "";
		 }
	 var dataTypevalue = document.getElementById('lstdataTypePop').value;
		 if(document.getElementById('lstdataTypePop').value !='-1'){
		    document.getElementById(dataType).value = dataTypevalue;    
		 }else if(document.getElementById('lstdataTypePop').value ='-1'){
		  document.getElementById(dataType).value ='-1';
		 }
	 var dataDetvalue = document.getElementById('txtDataDetPop').value;
		 if(stringHasValue(dataDetvalue)){
		    document.getElementById(dataDet).value = dataDetvalue; 
		 }else{
		    document.getElementById(dataDet).value = "";
		 }
	     if($('#chkAcessPop').attr('checked')){
	 	   document.getElementById(chkaccess).value = "Y";    
	     }else{  
	  	   document.getElementById(chkaccess).value = "N";
	     }
	 var serverDetValue = document.getElementById('txtserverDetPop').value;
		 if(stringHasValue(serverDetValue)){
		    document.getElementById(serverDet).value = serverDetValue; 
		 }else{
	  	    document.getElementById(serverDet).value = "";
	     }
		 var operation = document.getElementById('isCopyOpertionDone').value;
		 if(operation == "Copy"){
			 document.getElementById('isCopyOpertionDone').value = "";
			 fnSaveCredentialsForAll(connType,connDet,dataType,dataDet,chkaccess,serverDet,startDay,starttime,endDay,endtime,index);
		 }
	 /*var startDayValue = document.getElementById('txtAdfStartPop').value;
		 if(stringHasValue(startDayValue)){
		    document.getElementById(startDay).value = startDayValue;
		 }else{
		    document.getElementById(startDay).value = "-1";
		 }  
	 var starttimeValue = document.getElementById('txtStartTimepop').value;
		 if(stringHasValue(starttimeValue)){
	    	document.getElementById(starttime).value = starttimeValue; 
	     }else{
	    	document.getElementById(starttime).value = "";
	    	$('#txtAdfStartPop').trigger("liszt:updated");
	     }
	 var endDayValue = document.getElementById('txtAdfEndPop').value;
		 if(stringHasValue(endDayValue)){
		  document.getElementById(endDay).value = endDayValue; 
		 }else{
		    document.getElementById(endDay).value = "-1";
		 }      
	 var endtimeValue = document.getElementById('txtEndTimePop').value;
		 if(stringHasValue(endtimeValue)){
		    document.getElementById(endtime).value = endtimeValue; 
		 } else{
		    document.getElementById(endtime).value = "";
		 }   */ 
	 document.getElementById('lightcontentConnect').style.display='none';
	 $('#lightcontentConnect > #commonOverlay').remove();
	 $('body > #commonOverlay').remove();
	 return false;
}

function fnTemplateName(txtTemplateName,txtTemplateDesc,title){
	var query = "SELECT TEMPLATE_NAME,GENERAL_DESCRIPTION FROM TEMPLATE_NAMES WHERE TEMPLATE_STATUS = 0";
	var templateName = document.getElementById(txtTemplateName).value;
	if(stringHasValue(templateName)){
		query =  query+" AND TEMPLATE_NAME LIKE ___"+templateName+"---! ";
	}
	query = query + " ORDER BY TEMPLATE_NAME";
	fnQueryString(txtTemplateName,'',txtTemplateDesc,"<message:message code='templateName'/>","<message:message code='description'/>",'', title, query, 2,'GENERAL_DESCRIPTION');
}

function fnTimePick(obj,SlNo){
	var time =obj.value;
	var arr = time.split(':');
	if(stringHasValue(arr[0])&&stringHasValue(arr[1])){
		var options = {
			now: arr[0] + ':' + arr[1],
			twentyFour: true,  
			upArrow: 'wickedpicker__controls__control-up',
			downArrow: 'wickedpicker__controls__control-down',
			close: 'wickedpicker__close',
			hoverState: 'hover-state',
			title: 'Timepicker'
	    };    
		$('#'+obj.id).wickedpicker(options,SlNo);
		$('.wickedpicker').css('z-Index', '60');
	}else{
		var options = {
	        twentyFour: true, 
	        upArrow: 'wickedpicker__controls__control-up',
	        downArrow: 'wickedpicker__controls__control-down',
	        close: 'wickedpicker__close',
	        hoverState: 'hover-state',
	        title: 'Timepicker'
	    };
		$('#'+obj.id).wickedpicker(options,SlNo);
		$('.wickedpicker').css('z-Index', '60');
	}
}

function lightDailog1PopClose(){
	$('body > #commonOverlay').remove();
	$('#lightcontentSelf > #commonOverlay').remove();
	document.getElementById('lightcontentSelf').style.display='none';	
}
function lightDailog2PopClose(){
	$('#lightcontentConnect > #commonOverlay').remove();
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentConnect').style.display='none';
}
function lightDailog3PopClose(){
	$('#lightcontentScripts > #commonOverlay').remove();
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentScripts').style.display='none';	
}