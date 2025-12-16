<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<script type="text/javascript">
Ext.onReady(function(){
if(sessionStorage.getItem("isFirstTimeLogin")=="1"){
		document.getElementById('corn').style.display='none';
		document.getElementById('adminheader').style.display='block';
		document.getElementById('log1').style.display='none';
		document.getElementById('log2').style.display='block';
		document.getElementById('log2content').innerHTML='Home';
		$('ul.grid li a#hom').css('border-radius','3px');
		$('ul.grid li a#hom').css('box-shadow','2px 2px 2px 2px #999');
		document.getElementById('center').style.display='block';
	}else if(varChildMenu=='' && sessionStorage.getItem("isFirstTimeLogin")!="1"){
		if(sessionStorage.getItem("isHomeScreen")=="1"){
			document.getElementById('corn').style.display='none';
			document.getElementById('adminheader').style.display='block';
			document.getElementById('log2').style.display='none';
			document.getElementById('log1').style.display='none';
			document.getElementById('log2content').innerHTML='';
			document.getElementById('log1').style.display='none';
			document.getElementById('log2').style.display='block';
			document.getElementById('log2content').innerHTML='Home';
		}else{
			document.getElementById('corn').style.display='block';
			document.getElementById('adminheader').style.display='none';
		}
	}else{
		document.getElementById('corn').style.display='none';
		document.getElementById('adminheader').style.display='block';
		var t=sessionStorage.getItem("Rep");
		if(t=="Report"){
			$("#log1 > nav > ul > li > a").css('color','#B12B37');
			$("#log1 > nav > ul > li > a#"+selectMenuGroup+"rep").css('color','#2E3D78');
			document.getElementById('log2').style.display='none';
			document.getElementById('log1').style.display='block';
		}else{
			document.getElementById('log1').style.display='none';
			document.getElementById('log2').style.display='block';
		}
	}
	if(pAdd == "N"){
		if(document.getElementById('addRowGrid')){
			document.getElementById('addRowGrid').style.display = 'none';
		}
	}
});	
function butenable(){
	document.getElementById('corn').style.display='none';
	document.getElementById('adminheader').style.display='block';
	document.getElementById('log2').style.display='none';
	document.getElementById('log1').style.display='none';
	document.getElementById('log2content').innerHTML='';
	document.getElementById('log1').style.display='none';
	document.getElementById('log2').style.display='block';
	document.getElementById('log2content').innerHTML='Home';
		$('ul.grid li a#hom').css('border-radius','3px');
		$('ul.grid li a#hom').css('box-shadow','2px 2px 2px 2px #999');
		sessionStorage.setItem("isHomeScreen","1");
		
/* 		document.getElementById('dialog').style.display='block';
	    document.getElementById('dialog_overlay').style.display='block';
	    document.frmHeader.action="loadWidgetData.html";
		document.frmHeader.method="POST";
		document.frmHeader.submit();
	    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
		document.getElementById('center').style.display='block';
		sessionStorage.setItem("isFirstTimeLogin","1");
 */ 	 var reqString= $("#frmHeader").serialize();
	      $.ajax({ url: 'loadWidgetData.html',
	 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 		 	 data:reqString,
	 		 	 headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 		 	 beforeSend: function (){
	 		 		document.getElementById('dialog').style.display='block';
	 			  	document.getElementById('dialog_overlay').style.display='block';
		 		 	document.getElementById('center').style.display='block';
					sessionStorage.setItem("isFirstTimeLogin","1"); 
	   	 	 	 },complete: function (){
	   	 	 	 	$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
					document.getElementById('center').style.display='block';
					sessionStorage.setItem("isFirstTimeLogin","1"); 
	  	         },success: function(output) {
	 			 	var newHTML = document.open("text/html", "replace"); 
	           			newHTML.write(output); 
	           			newHTML.close(); 
	 	 		 }
	 		 }); 
}

function testScript(){
	if(isNoOpsProfile == true){
		fnDisableAllButtons();
	}else if(isGenericBuildProfile == true){
		fnSetGenericProfile(recordIndicator,actionType,screenVerificationReqd,recordMaker,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification,actionSeverity);
	}else if(isBuildScheduleProfile == true){
		setBuildScheduleProfile(dynamicRowsSize, actionType,screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	}else if(isAdfScheduleProfile){
		setAdfScheduleProfile(dynamicRowsSize, actionType,screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	}else if(isAllocationProfile){
		doSetAllocationScreenProfile(oucRowsSize, sbuRowsSize, productRowsSize, lineRowsSize, oucUnAuthRowsSize, sbuUnAuthRowsSize, productUnAuthRowsSize, lineUnAuthRowsSize, actionType,screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, mainMaker);
	}else if(isVisionUploadProfile){
		setVisoinUploadProfile(dynamicRowsSize, actionType, pAdd, pModify, pDelete, pInquiry, pVerification,actionSeverity);
	}else if(dynamicRowsSize !=0 && isGroupScreen){
		doSetDynaScreenGroupProfile(dynamicRowsSize, actionType,screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, isReadonly, mainMaker, mappingsAllowed);
	}else if(dynamicRowsSize !=0 && isGroupSpecialScreen){
		doSetGroupSpecificProfile(dynamicRowsSize, actionType,screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, isReadonly, mainMaker);
	}else if(dynamicRowsSize !=0 && isSpecialScreen){
		if("F" == actionSeverity && (actionType == "Copy" || actionType == "Add")){
			disableKeyFields(false);
		}else if(("S" == actionSeverity || "F" == actionSeverity)&& (actionType != "Clear")){
			disableKeyFields(true);
			if($(".magimg") && actionType != "QueryResults" && "S" == actionSeverity){
		 		$(".magimg").removeAttr('onclick');
		 		$(".magimg").css('cursor','default');
	 		}
		}
		doSetDynaScreenSpecificProfile(dynamicRowsSize, actionType,screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, isReadonly, mainMaker);
	}else if(dynamicRowsSize !=0 && !isSpecialScreen && !isKpiProcessScreen && !isComReadOnlyScreen && !isAppraisalReport && !isPlanningProfile && !isSurveyFormScreen){
		if("F" == actionSeverity && (actionType == "Copy" || actionType == "Add")){
			disableKeyFields(false);
		}else if(("S" == actionSeverity || "F" == actionSeverity)&& (actionType != "Clear")){
			disableKeyFields(true);
			if($(".magimg") && actionType != "QueryResults" && "S" == actionSeverity){
		 		$(".magimg").removeAttr('onclick');
		 		$(".magimg").css('cursor','default');
	 		}
		}
		setDynaProfile(dynamicRowsSize, actionType,screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	}else if(isReadOnlyScreen){
		setReadonlyProfile(dynamicRowsSize, actionType, pAdd, pModify, pDelete, pInquiry, pVerification);
	}else if(dynamicRowsSize == 0 && isSpecialScreen){
		fnSetSpecificProfile(pendingExits, approveExits, actionType,screenVerificationReqd, pVerification,actionSeverity);	
	}else if(isTabScreen){
		setTabProfile(actionType,recordMaker,currentMaker, pAdd, pModify, pDelete,actionSeverity);	
	}else if(isSpecialTabScreen){
		setSpecialTabProfile(actionType,recordMaker,currentMaker, pAdd, pModify,pInquiry, pDelete,actionSeverity,status,revEnable,oldStatus,screenVerificationReqd,pVerification,isRemapScreen);
	}else if(isScreenSpecific){
		doSetScreenSpecificProfile(recordIndicator1,recordIndicator2,recordIndicator3,recordIndicator4,actionType,verificationReq,maker1,maker2,maker3,maker4,txtView1,txtView2,txtView3,txtView4,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification,actionSeverity);
	}else if(isDbpScreen){
		if("F" == actionSeverity && (actionType == "Copy" || actionType == "Add")){
			disableKeyFields(false);
		}else if("S" == actionSeverity && (actionType != "Clear")){
			disableKeyFields(true);
			if($(".magimg") && actionType != "QueryResults"){
		 		$(".magimg").removeAttr('onclick');
		 		$(".magimg").css('cursor','default');
	 		}
		}
		setDbpProfile(actionType, pAdd, pModify, pDelete, pInquiry, pVerification);
	}else if (isKpiProcessScreen){
		setProcessProfile(actionType,pAdd,pModify,pDelete,pInquiry,pVerification,recordMaker,currentMaker,status,userStaffId,currentStaffId,oldStatus);
	}else if (isSurveyFormScreen){
		setSurveyFormProfile(recordMaker,dynamicRowsSize,actionType,screenVerificationReqd,currentMaker,pAdd,pModify,pDelete,pInquiry,pVerification,status,oldStatus);
	}else if(isComReadOnlyScreen){
			setComReadonlyProfile(dynamicRowsSize, actionType, pInquiry, pVerification,screenVerificationReqd,postCount,pendCount);
	}else if (isDataCorrectionScreenProfile){
		setDataCorrectionProfile(adjSource,actionType,recordMaker,currentMaker,pAdd,pModify,pInquiry,pDelete,status,count,screenVerificationReqd,pVerification,unAuthDetCount,PendingDetailCount);
	}else if(isAppraisalReport){
		setStatusReportProfile(count, actionType, pInquiry, pVerification);
	}
	else if (isPlanningProfile){
		setPlanningProfile(dynamicRowsSize,actionType,recordMaker,currentMaker, pAdd, pModify,pInquiry, pDelete,actionSeverity,status,revEnable,oldStatus,screenVerificationReqd,pVerification,isRemapScreen,countofUnAuthLines,countofUnAuthOuc,countofUnAuthTab);
	}else if(isKpiFunctionScreen){
		setKpiTabProfile(actionType,currentMaker, pAdd, pModify, pDelete,actionSeverity);
	}else if(isSelfAppraisalScreen){
		setSelfAppraisalTabProfile(actionType,status);		
	}else{
		if("F" == actionSeverity && (actionType == "Copy" || actionType == "Add")){
			disableKeyFields(false);
		}else if("S" == actionSeverity && (actionType != "Clear")){
			disableKeyFields(true);
			if($(".magimg") && actionType != "QueryResults"){
		 		$(".magimg").removeAttr('onclick');
		 		$(".magimg").css('cursor','default');
	 		}
		}
		fnSetProfile(recordIndicator,actionType,screenVerificationReqd,recordMaker,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification,actionSeverity);	
	}
}
	function fnValidateDynamicScreens(operation, verificationRequired, currentMaker, lstStatus, lstRecordIndicator, htxtdatabasestatus, txtMaker){
		var status = document.getElementById(lstStatus).value;
		var recordInd = document.getElementById(lstRecordIndicator).value;
		var dbStatus = document.getElementById(htxtdatabasestatus).value;
		var maker =  document.getElementById(txtMaker).innerHTML;
		if(operation == 'Add'){
		
			if (status != '0'){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() {
				   		$('#'+lstStatus).chosen().trigger("liszt:activate");
					    document.getElementById(lstStatus).focus(); }
				});			
				return false;
			}
		}else if(operation == 'Modify'){
	
			if(dbStatus == 9 && status == 9){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() {
				   		$('#'+lstStatus).chosen().trigger("liszt:activate");
					    document.getElementById(lstStatus).focus(); }
				});
				return false;
			}
			if(recordInd == 3){
				$.msgBox({
				    title:"<message:message code='recordIndicator' javaScriptEscape='true' />",
				    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
				    type:"error"
				});
				return false;
			}
			if(status == 9 && (recordInd == 0 || recordInd != -1)){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() {
				   		$('#'+lstStatus).chosen().trigger("liszt:activate");
					     document.getElementById(lstStatus).focus(); }
				});
				return false;
			}
			if ((!(dbStatus == 0)) && (!(status == 0))){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				   		$('#'+lstStatus).chosen().trigger("liszt:activate");
					    document.getElementById(lstStatus).focus(); }
				});
				return false;
			}
			if(recordInd == 2 && (status == 1 || status == 9 || status == 2) && verificationRequired){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				   		$('#'+lstStatus).chosen().trigger("liszt:activate");
					    document.getElementById(lstStatus).focus(); }
				});			
				return false;
			}
			if(recordInd == -1 && status != 0){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() {
				   		$('#'+lstStatus).chosen().trigger("liszt:activate");
					     document.getElementById(lstStatus).focus(); }
				});
				return false;
			}
		}else if(operation == 'Approve'){
			if(maker == currentMaker){
				$.msgBox({
				    title:"<message:message code='approve' javaScriptEscape='true' />",
				    content:"<message:message code='alertMakercannotapprove' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;
			}
			if(recordInd == 0){
				$.msgBox({
				    title:"<message:message code='approve' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlypendingrecordscanbeApproved' javaScriptEscape='true' />",
				    type:"error"
				});
				return false;
			}
			if(recordInd == 2 && (status == 1 || status == 9 || status == 2)&& verificationRequired){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				   		$('#'+lstStatus).chosen().trigger("liszt:activate");
					    document.getElementById(lstStatus).focus(); }
				});
				return false;
			}
		}else if(operation == 'Delete'){
			if(dbStatus == 9){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				   		$('#'+lstStatus).chosen().trigger("liszt:activate");
					    document.getElementById(lstStatus).focus(); }
				});			
				return false;
			}
			if(recordInd != 0){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlyApprovedRecordsCanBeDeleted' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;
			}
			if ((!(dbStatus == 0)) && (!(status == 0))){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertDeleteallowedonlyforActiveRecord' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() {
				   		$('#'+lstStatus).chosen().trigger("liszt:activate");
					     document.getElementById(lstStatus).focus(); }
				});			
				return false;
			}
		}else if(operation == 'Reject'){
			if(recordInd == 0){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlypendingrecordscanbeRejected' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;
			}
			if ((!(dbStatus == 0)) && (!(status == 0))){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertRejectallowedonlyforActiveRecord' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				   		$('#'+lstStatus).chosen().trigger("liszt:activate");
					    document.getElementById(lstStatus).focus(); }
				});
				return false;
			}
		}
	return true;
	}
	
	function hilightComboClass(comboId){
		$('#'+comboId+'_chosen').attr("class","chosen-container chosen-container-single highlightOnHoverCombo");
	}
	function unHilightComboClass(comboId){
		$('#'+comboId+'_chosen').attr("class","chosen-container chosen-container-single chosen-disabled");
	}
	function fnPopDrag(){
		var w=$('#center').parent().width();
		var aw=(w-586)/2;
		$('.white_overlaycontent').css('left',aw);
		$('.white_overlaycontent').css('right',aw);
		$('.white_overlaycontent').css('top','');
		$('.white_overlaycontent').removeClass("top");
	}
	function fnRevDrag(){
		var w=$('#center').parent().width();
		var aw=(w-586)/2;
		$('.white_overlaycontentreview').css('left',aw);
		$('.white_overlaycontentreview').css('right',aw);
		$('.white_overlaycontentreview').css('top','');
		$('.white_overlaycontentreview').removeClass("top");
	}	
	testScript();

	if(selectMenuGroup!="-1" && selectMenuGroup!="0" && sessionStorage.getItem("isFirstTimeLogin")!="1"){
		var cl=$('ul.grid li a#'+selectMenuGroup+'').attr('class');
		var src = 'images/'+cl+'_hvr.png';
		$('ul.grid li a#'+selectMenuGroup+'').css('border-radius','3px');
		$('ul.grid li a#'+selectMenuGroup+'').css('background-image','url(' + src + ')');
		$('ul.grid li a#'+selectMenuGroup+'').css('box-shadow','2px 2px 2px 2px #999');
	}else if( sessionStorage.getItem("isFirstTimeLogin")=="1"){
    	var cl=$('ul.grid li a#hom').attr('class');
    	var src = 'images/'+cl+'.png';
    	$('ul.grid li a#hom').css('background-image','url(' + src + ')');
    	$('ul.grid li a#hom').css('box-shadow','2px 2px 2px 2px #999');
    	$('ul.grid li a#hom').css('border-radius','3px');

    	var cl=$('ul.grid li a#'+selectMenuGroup+'').attr('class');
		var src = 'images/'+cl+'.png';
		$('ul.grid li a#'+selectMenuGroup+'').css('background-image','url(' + src + ')');
		$('ul.grid li a#'+selectMenuGroup+'').css('box-shadow','none');
    	$('ul.grid li a#'+selectMenuGroup+'').css('border-radius','none');
    	
	}
 </script>
   <style type="text/css">
	#gridtableID > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>