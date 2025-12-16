function disableKeyFieldsDynComplex(disableValue){
	var limit = document.frmVisionDBPErrorDynamicSolution.elements.length;
	for (i = 0; i < limit; i++) {
		var obj = document.frmVisionDBPErrorDynamicSolution.elements[i];
		var isPrimaryKey = obj.getAttribute('data-pk');
		if(isPrimaryKey == "Y" || isPrimaryKey == "y"){
			document.frmVisionDBPErrorDynamicSolution.elements[i].disabled = disableValue;
		}
	}
}
function formProperCase(str) {
    var arr = str.split(/\s|_/);
    for(var i=0,l=arr.length; i<l; i++) {
        arr[i] = arr[i].substr(0,1).toUpperCase() + 
                 (arr[i].length > 1 ? arr[i].substr(1).toLowerCase() : "");
    }
    return arr.join(" ");
}
function firstToLowerCase( str ) {
    return str.substr(0, 1).toLowerCase() + str.substr(1);
}
function fnSetProfileDynamicSol(recordIndicator,actionType,verificationReq, maker, currentMaker,solModify,solDelete,solQuery, pAdd, pMod, pDelete, pQuery, pVerify, actionSeverity){
	if(actionType == 'QueryResults'){
		fnDisableAllButtonsDynamicSol();
	/*	if(pAdd == 'Y'){
			alert("222");
			document.getElementById('imgCopyDynamicSol').style.display = 'inline-block';
		}*/
		document.getElementById('imgClearDynamicSol').style.display = 'inline-block';
		if(recordIndicator != 3 && pMod == 'Y' && solModify =='Y'){
			document.getElementById('imgModDynamicSol').style.display = 'inline-block';
		}
		if(recordIndicator == 0 && pDelete == 'Y' && solDelete =='Y'){
			document.getElementById('imgDelDynamicSol').style.display = 'inline-block';
		}
		if(recordIndicator != 0 && verificationReq && pVerify == 'Y'){
			if(maker != 0 && maker != parseInt(currentMaker) ){
				document.getElementById('imgApproverecDynamicSol').style.display = 'inline-block';
			}
			document.getElementById('imgRejectrecDynamicSol').style.display = 'inline-block';
			if(recordIndicator == 1){
				document.getElementById('imgViewApprovedDynamicSol').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtonsDynamicSol();
	/*	if(pAdd == 'Y'){
			document.getElementById('imgAddDynamicSol').style.display = 'inline-block';
		}*/
		document.getElementById('imgClearDynamicSol').style.display = 'inline-block';
		if(pQuery == 'Y' && solQuery =='Y'){
			document.getElementById('imgQueryDynamicSol').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtonsDynamicSol();
		if(pAdd == 'Y'){
			document.getElementById('imgAddDynamicSol').style.display = 'inline-block';
		}
		document.getElementById('imgClearDynamicSol').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtonsDynamicSol();
		document.getElementById('imgClearDynamicSol').style.display = 'inline-block';
		if(pQuery == 'Y' &&  solQuery =='Y'){
			document.getElementById('imgQueryDynamicSol').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtonsDynamicSol();
		document.getElementById('imgClearDynamicSol').style.display = 'inline-block';
	}
	document.getElementById('buttonContainerDynamicSol').style.display='block';
}

function fnDisableAllButtonsDynamicSol(){
	document.getElementById('imgAddDynamicSol').style.display = 'none';
	document.getElementById('imgCopyDynamicSol').style.display = "none";
	document.getElementById('imgClearDynamicSol').style.display = 'none';
	document.getElementById('imgQueryDynamicSol').style.display = 'none';
	document.getElementById('imgModDynamicSol').style.display = "none";
	document.getElementById('imgDelDynamicSol').style.display = "none";
	document.getElementById('imgApproverecDynamicSol').style.display = "none";
	document.getElementById('imgRejectrecDynamicSol').style.display = "none";
	document.getElementById('imgViewApprovedDynamicSol').style.display = "none";
	document.getElementById('imgValidateDynamicSol').style.display = "none";
	document.getElementById('imgAuthorizeDynamicSol').style.display = "none";
	document.getElementById('imgMoveDynamicSol').style.display = "none";
	document.getElementById('imgSaveDynamicSol').style.display = "none";
	document.getElementById('imgSubmitDynamicSol').style.display = "none";
	document.getElementById('imgUploadDynamicSol').style.display = "none";
	document.getElementById('imgDownloadDynamicSol').style.display = "none";
	document.getElementById('imgTerminateDynamicSol').style.display = "none";
	document.getElementById('imgReInitiateDynamicSol').style.display = "none";
	document.getElementById('imgErrorLogDynamicSol').style.display = "none";
	document.getElementById('imgStartCronDynamicSol').style.display = "none";
	document.getElementById('imgStopCronDynamicSol').style.display = "none";
	document.getElementById('imgReviewCloseDynamicSol').style.display = "none";
	document.getElementById('imgSurveyCloseDynamicSol').style.display = "none";
	document.getElementById('imgUnlockDynamicSol').style.display = "none";
	document.getElementById('imgTransferDynamicSol').style.display = "none";
	document.getElementById('imgRefreshDynamicSol').style.display = "none";
	document.getElementById('imgVerificationDynamicSol').style.display = "none";
	document.getElementById('imgResubmissionDynamicSol').style.display = "none";
	document.getElementById('imgRejectionDynamicSol').style.display = "none";
	document.getElementById('imgClearDBPErrorsDynamicSol').style.display = "none";
}
function fnDbpEnterAlphaSpecial(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if (!(key > 64 && key < 91) && !(key > 96 && key <123) && !(key > 31 && key <48) && !(key > 57 && key < 65) 
				&& !(key > 90 && key <97) && !(key > 122 && key <127)){
			window.event.keyCode = 0;
			e.preventDefault();
			return false;
		}
	}else if (vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			if( !(code > 64 && code < 91) && !(code > 96 && code <123) && !(code > 31 && code <48) && !(code > 57 && code < 65) 
					&& !(code > 90 && code <97) && !(code > 122 && code <127) ){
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
function fnDbpEnterAlphaOnly(e,vfield){
	if (e.type == "keypress"){
		key = window.event.keyCode;
		if (!(key > 64 && key < 91) && !(key > 96 && key <123)){
			window.event.keyCode = 0;
			e.preventDefault();
			return false;
		}
	}else if (vfield.value.length > 0){
		for (i=0;i<vfield.value.length;i++){
			var code = vfield.value.charCodeAt(i);
			if( !(code > 64 && code < 91) && !(code > 96 && code <123)){
				$.msgBox({
				    title:"Error",
				    content:"Number and Special characters are not allowed",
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
function visionDBPDynamicMagPopup(txtProduct, query, searchText) {
	fnQueryString(txtProduct, '', '','Value','Description', '', 'Mag Popup', query, 2,searchText);
}
function visionDBPCheckBoxOnChange(obj){
	fnCheckBox(obj)
}
function assignVal(formName){
	$("form#"+formName+" input[type=checkbox]").each(function(){
		 var obj = $(this);
		 fnCheckBox(obj);
	});
}
function fnCheckBox(obj){
	var checkValue = $(obj).data('checkValue');
	var unCheckValue = $(obj).data('unCheckValue');
	if(!stringHasValue(checkValue))
		checkValue = "Y";
	if(!stringHasValue(unCheckValue))
		unCheckValue = "N";
   	if ($(obj).attr("checked")) {
   		$(obj).val(checkValue);
   	}else{
   		$(obj).val(unCheckValue);
   	}
}
function fnRadio(obj){
	var name = obj.name;
	if($('input[type=radio][name='+name+']:checked').length > 0){
		var id = $('input[type=radio][name='+name+']:checked').attr('id');
	}
}
function fnSubmitFormVisionDBPDynSol(action, formId){
	disableKeyFieldsDynComplex(false);
	var queryString='';
	queryString = $("#"+formId).serialize();
	$("form#"+formId+" input[type=checkbox]").each(function(){
		if (!$(this).attr("checked"))
			queryString=queryString+"&"+this.name+"="+$(this).val();
	});
	var nameList = "";
	var valueList = "";
	var pkList = "";
	var typeList = "";
	$("form#"+formId+" table#tableID :input").each(function(){
		if(stringHasValue(nameList) && $(this).attr('name')){
			nameList = nameList+"$@!"+$(this).attr('name');
			valueList = valueList+"$@!"+$(this).val();
			pkList = pkList+"$@!"+$(this).data('pk');
			typeList = typeList+"$@!"+$(this).data('type');
			timeList = timeList+"$@!"+$(this).data('time');
		}else if($(this).attr('name')){
			nameList = $(this).attr('name');
			valueList = $(this).val();
			pkList = $(this).data('pk');
			typeList = $(this).data('type');
			timeList = $(this).data('time');
		}
	});
	
	queryString=queryString+"&nameList="+nameList;
	queryString=queryString+"&valueList="+valueList;
	queryString=queryString+"&pkList="+pkList;
	queryString=queryString+"&typeList="+typeList;
	queryString=queryString+"&timeList="+timeList;
	if(ajx_req1){
		ajx_req1.abort();
	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
    	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
    	data:queryString,
    	beforeSend: function (){
    		document.getElementById('lightcontentSelectionDynamicSol').style.display='none';
			document.getElementById('fadecontentSelectionDynamicSol').style.display='none';
    		showProgressBar();
    		document.getElementById('lightcontentSelectionDynamicSol').style.display='block';
			document.getElementById('fadecontentSelectionDynamicSol').style.display='block';
		},complete: function (){
			hideProgressBar();
		},success: function(output) {
			
		}
    	/*beforeSend: function (){
    		document.getElementById('lightcontentSelectionDynamicSol').style.display='none';
			document.getElementById('fadecontentSelectionDynamicSol').style.display='none';
    		showProgressBar();
		},complete: function (){
			document.getElementById('lightcontentSelectionDynamicSol').style.display='block';
			document.getElementById('fadecontentSelectionDynamicSol').style.display='block';
			hideProgressBar();
			Setting Datatable Height
			var lightcontentSelectionH=$('#lightcontentSelectionDynamicSol').height();
			var barHeight=$('#lightcontentSelectionDynamicSol > .wowwindow-controlbar').height();
			var divMakerVerifier=$('.slidingDivSelectionDynamicSol > #divMakerVerifier').height();
			var divButtonDiv=$('.slidingDivSelectionDynamicSol > #buttonContainerDynamicSol').height();
			$('.slidingDivSelectionDynamicSol').css('height',lightcontentSelectionH-divMakerVerifier-barHeight-divButtonDiv);
			var slidingDivSelectionDynamicSolH=$('.slidingDivSelectionDynamicSol').height();
			var slidingDivSelectionDynamicSolTableH=(slidingDivSelectionDynamicSolH*80)/100-20;
					
			$('.slidingDivSelectionDynamicSol > #gridtableSolutionListID').dataTable( {
				"scrollY":slidingDivSelectionDynamicSolTableH-divButtonDiv+"px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false
			});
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
		},success: function(output) {
			if(output!="" || output!="0"){
				$('#lightcontentSelectionDynamicSol').html(output);
			}else{
				$('#lightcontentSelectionDynamicSol').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			}
		}*/
	});
}
/* QueryPopup Method - Start */
function fnQueryPopUpClickYes(action, formId){
	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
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
        /*var w=$('#center').parent().width();*/
    }
    var w=$('#lightcontentSelectionDynamicSol').width();
 	var aw=(w-586)/2;
 	$('.white_overlaycontent').css('left',aw);
 	$('.white_overlaycontent').css('right',aw);
 	disableKeyFieldsDynComplex(false);
	var queryString='';
	queryString = $("#"+formId).serialize();
	$("form#"+formId+" input[type=checkbox]").each(function(){
		if (!$(this).attr("checked"))
			queryString=queryString+"&"+this.name+"="+$(this).val();
	});
	var nameList = "";
	var valueList = "";
	var pkList = "";
	var typeList = "";
	var timeList = "";
	$("form#"+formId+" table#tableID :input").each(function(){
		if(stringHasValue(nameList) && $(this).attr('name')){
			nameList = nameList+"$@!"+$(this).attr('name');
			valueList = valueList+"$@!"+$(this).val();
			pkList = pkList+"$@!"+$(this).data('pk');
			typeList = typeList+"$@!"+$(this).data('type');
			timeList = timeList+"$@!"+$(this).data('time');
		}else if($(this).attr('name')){
			nameList = $(this).attr('name');
			valueList = $(this).val();
			pkList = $(this).data('pk');
			typeList = $(this).data('type');
			timeList = $(this).data('time');
		}
	});
	
	queryString=queryString+"&nameList="+nameList;
	queryString=queryString+"&valueList="+valueList;
	queryString=queryString+"&pkList="+pkList;
	queryString=queryString+"&typeList="+typeList;
	queryString=queryString+"&timeList="+timeList;
	localStorage.setItem("QueryPopSession", queryString);
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        data:queryString,
	 	beforeSend: function (){
	 		document.getElementById('lightcontent').style.display='none';
			document.getElementById('fadecontent').style.display='none';
        	showProgressBar();
	 	},
	 	complete: function (){
	 		hideProgressBar();
	 		document.getElementById('lightcontent').style.display='block';
	 		document.getElementById('fadecontent').style.display='block';
	 		if($('#frm_winpopup input[id=txtTotalRows]').val()=="1"){
				$("table > tbody >tr#1n").click();
	 		}
	 	},
	 	success: function(output) {
	 		if(output!="" && output!="0"){
	 			sessionStorage.setItem("popup",output);
	 			$('#lightcontent').html(output);
	 		}else{
	 			$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>"/></p>');
	 		}
	 	}
	});
}
/* QueryPopup Method - End */

/* OnClick(Row OnClick) on Popup - Start */
function trclick(obj){
	var pkValue = "";
	$(obj).find('td').each (function() {
		if(stringHasValue(pkValue))
			pkValue = pkValue + "$@!" + $(this).text();
		else
			pkValue = $(this).text()
	});
	var queryString = '';
	queryString = queryString+$("#frm_winpopup").serialize();
	queryString = queryString+'&primaryColVal='+pkValue;
	if(ajx_req1){
		ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'VisionDBPDynSolQueryResults.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			showProgressBar();
		},complete: function (){
			hideProgressBar();
			$('#show_hide').trigger('click');
			document.getElementById('txtlevel').value=intIndex;
					
			/*Setting Datatable Height*/
			var lightcontentSelectionH=$('#lightcontentSelectionDynamicSol').height();
			var barHeight=$('#lightcontentSelectionDynamicSol > .wowwindow-controlbar').height();
			var divMakerVerifier= "0";
			if($('.slidingDivSelectionDynamicSol > #divMakerVerifier1').length){
				divMakerVerifier = $('.slidingDivSelectionDynamicSol > #divMakerVerifier1').height();
			}
			var divButtonDiv=$('.slidingDivSelectionDynamicSol > #buttonContainerDynamicSol').height();
			$('.slidingDivSelectionDynamicSol').css('height',lightcontentSelectionH-divMakerVerifier-barHeight-divButtonDiv);
			var slidingDivSelectionDynamicSolH=$('.slidingDivSelectionDynamicSol').height();
			var slidingDivSelectionDynamicSolTableH=(slidingDivSelectionDynamicSolH*80)/100-20;
					
			$('.slidingDivSelectionDynamicSol > #gridtableSolutionListID').dataTable( {
				"scrollY":slidingDivSelectionDynamicSolTableH-divButtonDiv+"px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false
			});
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
			$('div#divMakerVerifier1').css('bottom', '50px');
			var solListTotalRows = $('#txtMainPageTotalRowsSolutionList').val();
		},success: function(output) {
			if(output!="" || output!="0"){
				$('#lightcontentSelectionDynamicSol').html(output);
			}else{
				$('#lightcontentSelectionDynamicSol').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			}
		}
	});
}
/* OnClick(Row OnClick) on Popup - End */

/* Clear Function - Start */
function fnClearDynamicSol(){
	lightclose();
	var queryString = "";
	queryString = 'xmlValue='+$("#frmVisionDBPErrorDynamicSolution input[id=htxtXml]").val();
	if(ajx_req1){
		ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dyanamicErrorCorrection.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			document.getElementById('lightcontentSelectionDynamicSol').style.display='none';
			document.getElementById('fadecontentSelectionDynamicSol').style.display='none';	
			showProgressBar();
		},complete: function (){
			hideProgressBar();
			document.getElementById('lightcontentSelectionDynamicSol').style.display='block';
			document.getElementById('fadecontentSelectionDynamicSol').style.display='block';
			document.getElementById('txtlevel').value=intIndex;
					
			/*Setting Datatable Height*/
			var lightcontentSelectionH=$('#lightcontentSelectionDynamicSol').height();
			var barHeight=$('#lightcontentSelectionDynamicSol > .wowwindow-controlbar').height();
			var divMakerVerifier= "0";
			if($('.slidingDivSelectionDynamicSol > #divMakerVerifier1').length){
				divMakerVerifier = $('.slidingDivSelectionDynamicSol > #divMakerVerifier1').height();
			}
			var divButtonDiv=$('.slidingDivSelectionDynamicSol > #buttonContainerDynamicSol').height();
			$('.slidingDivSelectionDynamicSol').css('height',lightcontentSelectionH-divMakerVerifier-barHeight-divButtonDiv);
			var slidingDivSelectionDynamicSolH=$('.slidingDivSelectionDynamicSol').height();
			var slidingDivSelectionDynamicSolTableH=(slidingDivSelectionDynamicSolH*80)/100-20;
					
			$('.slidingDivSelectionDynamicSol > #gridtableSolutionListID').dataTable( {
				"scrollY":slidingDivSelectionDynamicSolTableH-divButtonDiv+"px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false
			});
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
			$('div#divMakerVerifier1').css('bottom', '50px');
			var solListTotalRows = $('#txtMainPageTotalRowsSolutionList').val();
		},success: function(output) {
			if(output!="" || output!="0"){
				$('#lightcontentSelectionDynamicSol').html(output);
			}else{
				$('#lightcontentSelectionDynamicSol').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			}
		}
	});	
}
/* Clear Function - End */

/* Delete Function - Start */
function fnDeleteDynamicSol(){
	var formId = "frmVisionDBPErrorDynamicSolution";
	lightclose();
	var queryString='';
	queryString = $("#"+formId).serialize();
	$("form#"+formId+" input[type=checkbox]").each(function(){
		if (!$(this).attr("checked"))
			queryString=queryString+"&"+this.name+"="+$(this).val();
	});
	var nameList = "";
	var valueList = "";
	var pkList = "";
	var typeList = "";
	var pkValue = "";
	var otherValue = "";
	$("form#"+formId+" table#tableID :input").each(function(){
		if(stringHasValue(nameList) && $(this).attr('name')){
			nameList = nameList+"$@!"+$(this).attr('name');
			valueList = valueList+"$@!"+$(this).val();
			pkList = pkList+"$@!"+$(this).data('pk');
			typeList = typeList+"$@!"+$(this).data('type');
			timeList = timeList+"$@!"+$(this).data('time');
			if("Y"==$(this).data('pk') || "y"==$(this).data('pk')){
				if(stringHasValue(pkValue))
					pkValue = pkValue + "$@!" + $(this).val();
				else
					pkValue = $(this).val()
			}else{
				if(stringHasValue(otherValue))
					otherValue = otherValue + "$@!" + $(this).val();
				else
					otherValue = $(this).val()
			}
		}else if($(this).attr('name')){
			nameList = $(this).attr('name');
			valueList = $(this).val();
			pkList = $(this).data('pk');
			typeList = $(this).data('type');
			timeList = $(this).data('time');
			if("Y"==$(this).data('pk') || "y"==$(this).data('pk')){
				if(stringHasValue(pkValue))
					pkValue = pkValue + "$@!" + $(this).val();
				else
					pkValue = $(this).val()
			}else{
				if(stringHasValue(otherValue))
					otherValue = otherValue + "$@!" + $(this).val();
				else
					otherValue = $(this).val()
			}
		}
	});
	queryString=queryString+"&nameList="+nameList;
	queryString=queryString+"&valueList="+valueList;
	queryString=queryString+"&pkList="+pkList;
	queryString=queryString+"&typeList="+typeList;
	queryString=queryString+"&timeList="+timeList;
	queryString = queryString+'&primaryColVal='+pkValue;
	queryString = queryString+'&otherColVal='+otherValue;
	if(ajx_req1){
		ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'VisionDBPDynSolDelete.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			document.getElementById('lightcontentSelectionDynamicSol').style.display='none';
			document.getElementById('fadecontentSelectionDynamicSol').style.display='none';	
			showProgressBar();
		},complete: function (){
			hideProgressBar();
			document.getElementById('lightcontentSelectionDynamicSol').style.display='block';
			document.getElementById('fadecontentSelectionDynamicSol').style.display='block';
			document.getElementById('txtlevel').value=intIndex;
					
			/*Setting Datatable Height*/
			var lightcontentSelectionH=$('#lightcontentSelectionDynamicSol').height();
			var barHeight=$('#lightcontentSelectionDynamicSol > .wowwindow-controlbar').height();
            var divMakerVerifier= "0";
            if($('.slidingDivSelectionDynamicSol > #divMakerVerifier1').length){
				divMakerVerifier = $('.slidingDivSelectionDynamicSol > #divMakerVerifier1').height();
			}
			var divButtonDiv=$('.slidingDivSelectionDynamicSol > #buttonContainerDynamicSol').height();
			$('.slidingDivSelectionDynamicSol').css('height',lightcontentSelectionH-divMakerVerifier-barHeight-divButtonDiv);
			var slidingDivSelectionDynamicSolH=$('.slidingDivSelectionDynamicSol').height();
			var slidingDivSelectionDynamicSolTableH=(slidingDivSelectionDynamicSolH*80)/100-20;
					
			$('.slidingDivSelectionDynamicSol > #gridtableSolutionListID').dataTable( {
				"scrollY":slidingDivSelectionDynamicSolTableH-divButtonDiv+"px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false
			});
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
			$('div#divMakerVerifier1').css('bottom', '50px');
			var solListTotalRows = $('#txtMainPageTotalRowsSolutionList').val();
		},success: function(output) {
			if(output!="" || output!="0"){
				$('#lightcontentSelectionDynamicSol').html(output);
			}else{
				$('#lightcontentSelectionDynamicSol').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			}
		}
	});	
}
/* Delete Function - End */

/* Modify Function - Start */
function fnModifyDynamicSol(){
	var formId = "frmVisionDBPErrorDynamicSolution";
	lightclose();
	var queryString='';
	queryString = $("#"+formId).serialize();
	$("form#"+formId+" input[type=checkbox]").each(function(){
		if (!$(this).attr("checked"))
			queryString=queryString+"&"+this.name+"="+$(this).val();
	});
	var nameList = "";
	var valueList = "";
	var pkList = "";
	var typeList = "";
	var pkValue = "";
	var otherValue = "";
	$("form#"+formId+" table#tableID :input").each(function(){
		if(stringHasValue(nameList) && $(this).attr('name')){
			nameList = nameList+"$@!"+$(this).attr('name');
			valueList = valueList+"$@!"+$(this).val();
			pkList = pkList+"$@!"+$(this).data('pk');
			typeList = typeList+"$@!"+$(this).data('type');
			timeList = timeList+"$@!"+$(this).data('time');
			if("Y"==$(this).data('pk') || "y"==$(this).data('pk')){
				if(stringHasValue(pkValue))
					pkValue = pkValue + "$@!" + $(this).val();
				else
					pkValue = $(this).val()
			}else{
				if(stringHasValue(otherValue))
					otherValue = otherValue + "$@!" + $(this).val();
				else
					otherValue = $(this).val()
			}
		}else if($(this).attr('name')){
			nameList = $(this).attr('name');
			valueList = $(this).val();
			pkList = $(this).data('pk');
			typeList = $(this).data('type');
			timeList = $(this).data('time');
			if("Y"==$(this).data('pk') || "y"==$(this).data('pk')){
				if(stringHasValue(pkValue))
					pkValue = pkValue + "$@!" + $(this).val();
				else
					pkValue = $(this).val()
			}else{
				if(stringHasValue(otherValue))
					otherValue = otherValue + "$@!" + $(this).val();
				else
					otherValue = $(this).val()
			}
		}
	});
	queryString=queryString+"&nameList="+nameList;
	queryString=queryString+"&valueList="+valueList;
	queryString=queryString+"&pkList="+pkList;
	queryString=queryString+"&typeList="+typeList;
	queryString=queryString+"&timeList="+timeList;
	queryString = queryString+'&primaryColVal='+pkValue;
	queryString = queryString+'&otherColVal='+otherValue;
	if(ajx_req1){
		ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'VisionDBPDynSolModify.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			document.getElementById('lightcontentSelectionDynamicSol').style.display='none';
			document.getElementById('fadecontentSelectionDynamicSol').style.display='none';	
			showProgressBar();
		},complete: function (){
			hideProgressBar();
			document.getElementById('lightcontentSelectionDynamicSol').style.display='block';
			document.getElementById('fadecontentSelectionDynamicSol').style.display='block';
			document.getElementById('txtlevel').value=intIndex;
					
			/*Setting Datatable Height*/
			var lightcontentSelectionH=$('#lightcontentSelectionDynamicSol').height();
			var barHeight=$('#lightcontentSelectionDynamicSol > .wowwindow-controlbar').height();
			var divMakerVerifier= "0";
			if($('.slidingDivSelectionDynamicSol > #divMakerVerifier1').length){
				divMakerVerifier = $('.slidingDivSelectionDynamicSol > #divMakerVerifier1').height();
			}
			var divButtonDiv=$('.slidingDivSelectionDynamicSol > #buttonContainerDynamicSol').height();
			$('.slidingDivSelectionDynamicSol').css('height',lightcontentSelectionH-divMakerVerifier-barHeight-divButtonDiv);
			var slidingDivSelectionDynamicSolH=$('.slidingDivSelectionDynamicSol').height();
			var slidingDivSelectionDynamicSolTableH=(slidingDivSelectionDynamicSolH*80)/100-20;
					
			$('.slidingDivSelectionDynamicSol > #gridtableSolutionListID').dataTable( {
				"scrollY":slidingDivSelectionDynamicSolTableH-divButtonDiv+"px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false
			});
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
			$('div#divMakerVerifier1').css('bottom', '50px');
			var solListTotalRows = $('#txtMainPageTotalRowsSolutionList').val();
		},success: function(output) {
			if(output!="" || output!="0"){
				$('#lightcontentSelectionDynamicSol').html(output);
			}else{
				$('#lightcontentSelectionDynamicSol').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			}
		}
	});	
}
/* Modify Function - End */
