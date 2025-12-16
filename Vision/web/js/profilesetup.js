function setProfile1(opetation, verification, recordInd){
	if(opetation =='Clear'){
		document.getElementById('imgAdd').style.display = 'inline-block';
		document.getElementById('imgCopy').style.display = "none";
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgQuery').style.display = 'inline-block';
		document.getElementById('imgMod').style.display = "none";
		document.getElementById('imgDel').style.display = "none";
		if(verification){
			document.getElementById('imgApproverec').style.display = "none";
			document.getElementById('imgRejectrec').style.display = "none";
			document.getElementById('imgViewApproved').style.display = "none";
		}
	}else if(opetation =='QueryResults'){
		document.getElementById('imgAdd').style.display = 'none';
		document.getElementById('imgCopy').style.display = "inline-block";
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgQuery').style.display = 'none';
		document.getElementById('imgMod').style.display = "inline-block";
		document.getElementById('imgDel').style.display = "inline-block";
		document.getElementById('imgApproverec').style.display = "none";
		document.getElementById('imgRejectrec').style.display = "none";
		document.getElementById('imgViewApproved').style.display = "none";
	}
}
function fnSetProfile(recordIndicator,actionType,verificationReq, maker, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify, actionSeverity){
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(recordIndicator != 3 && pMod == 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(recordIndicator == 0 && pDelete == 'Y'){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		if(recordIndicator != 0 && verificationReq && pVerify == 'Y'){
			if(maker != 0 && maker != parseInt(currentMaker) ){
				document.getElementById('imgApproverec').style.display = 'inline-block';
			}
			document.getElementById('imgRejectrec').style.display = 'inline-block';
			if(recordIndicator == 1){
				document.getElementById('imgViewApproved').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}

function setDynaProfile(recordsCount, actionType,verificationReq, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify){
	if(actionType== 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pMod == 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(pDelete == 'Y' && checkRIForValue(recordsCount)){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		if(verificationReq && pVerify == 'Y'){
			if(checkRIMKRForNVal(recordsCount, currentMaker)){
				document.getElementById('imgApproverec').style.display = 'inline-block';
			}
			if(checkRIForNValue(recordsCount)){
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y')
			document.getElementById('imgAdd').style.display = 'inline-block';
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		for (intidx=0 ; intidx < recordsCount ; intidx++){
			if(document.getElementById("txtMaker" +intidx)){
				document.getElementById("txtMaker" +intidx).innerHTML = "";
				document.getElementById("txtVerifier" +intidx).innerHTML = "";
			}
		}
		$('#gridtableID > tbody > tr').each(function(i){
			var name=$(this).find('td > a').attr('name');
			if(name===undefined){
			}else{
				$(this).find('td > a').removeAttr('onClick');
				$(this).find('td > a').removeAttr('href');
				$(this).find('td > a').css('color','gray');
			}
   		});
		
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function doSetDynaScreenSpecificProfile(recordsCount, actionType,verificationReq, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify, readOnly, mainMaker){
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pMod == 'Y' && readOnly != 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(pDelete == 'Y' && (checkRIForValue(recordsCount) 
			|| document.getElementById('lstRecordIndicator').value == 0) && readOnly != 'Y'){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		if(verificationReq && pVerify == 'Y'){
			if(checkRIMKRForNVal(recordsCount, currentMaker) 
				|| (document.getElementById('lstRecordIndicator').value != 0 && mainMaker != currentMaker)){
				document.getElementById('imgApproverec').style.display = 'inline-block';
			}
			if(checkRIForNValue(recordsCount) || document.getElementById('lstRecordIndicator').value != 0){
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}
			if(document.getElementById('lstRecordIndicator').value == 1){
				document.getElementById('imgViewApproved').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(pAdd != 'Y'){
		//btnAddRow.visible = false;
	}
}
function setReadonlyProfile(recordsCount, actionType,pAdd, pMod, pDelete, pQuery, pVerify){
	if(actionType== 'QueryResults'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'QueryModify'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgMod').style.display = 'inline-block';
	}
}
function setDbpProfile(actionType,pAdd, pMod, pDelete, pQuery, pVerify){
	if(actionType== 'QueryResults'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pMod == 'Y')
			document.getElementById('imgMod').style.display = 'inline-block';
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'Modify'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function checkRIForNValue(recordCount){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		var recInd = document.getElementById('lstRecordIndicator'+loopCount).value;
		if(parseInt(recInd) != 0 && parseInt(recInd) != -1){return true;}
	}
	return false;
}
function checkRIMKRForNVal(recordCount, currentMaker){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		if(document.getElementById('lstRecordIndicator'+loopCount)){
			var recInd = document.getElementById('lstRecordIndicator'+loopCount).value;
			var maker = document.getElementById('txtMaker'+loopCount).innerHTML;
			if(parseInt(recInd) != 0 && currentMaker != maker && maker != ""){ return true;}
		}
	}
	return false;
}
function checkRIForValue(recordCount){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		if(document.getElementById('lstRecordIndicator'+loopCount)!=null){
			var recInd = document.getElementById('lstRecordIndicator'+loopCount).value;
			if(parseInt(recInd) == 0){return true;}
		}
	}
	return false;
}
function fnDisableAllButtons(){
	document.getElementById('imgAdd').style.display = 'none';
	document.getElementById('imgCopy').style.display = "none";
	document.getElementById('imgClear').style.display = 'none';
	document.getElementById('imgQuery').style.display = 'none';
	document.getElementById('imgMod').style.display = "none";
	document.getElementById('imgDel').style.display = "none";
	document.getElementById('imgApproverec').style.display = "none";
	document.getElementById('imgRejectrec').style.display = "none";
	document.getElementById('imgViewApproved').style.display = "none";
	document.getElementById('imgValidate').style.display = "none";
	document.getElementById('imgAuthorize').style.display = "none";
	document.getElementById('imgMove').style.display = "none";
	document.getElementById('imgSave').style.display = "none";
	document.getElementById('imgSubmit').style.display = "none";
	document.getElementById('imgUpload').style.display = "none";
	document.getElementById('imgDownload').style.display = "none";
	document.getElementById('imgTerminate').style.display = "none";
	document.getElementById('imgReInitiate').style.display = "none";
	document.getElementById('imgErrorLog').style.display = "none";
	document.getElementById('imgStartCron').style.display = "none";
	document.getElementById('imgStopCron').style.display = "none";
	document.getElementById('imgReviewClose').style.display = "none";
	document.getElementById('imgSurveyClose').style.display = "none";
	
	document.getElementById('imgAddVersion').style.display = "none";
	document.getElementById('imgCommentReview').style.display = "none";
}
function fnSetSpecificProfile(pendingExits, approveExits,actionType,verificationReq, pVerify, actionSeverity){
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgSave').style.display = 'inline-block';
		if((pendingExits == true || pendingExits == 'true') && (verificationReq == true) && (pVerify == 'Y')){
			if(approveExits == true || approveExits == 'true'){
				document.getElementById('imgApproverec').style.display = 'inline-block';
			}
			document.getElementById('imgRejectrec').style.display = 'inline-block';
			if(pendingExits == true || pendingExits == 'true'){
				document.getElementById('imgViewApproved').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject' || actionType == 'Add'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function setTabProfile( actionType,currentMaker, pAdd, pModify, pDelete,Severity){
	if(actionType== 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y')
			document.getElementById('imgAdd').style.display = 'inline-block';
		    document.getElementById('imgClear').style.display = 'inline-block';
		    document.getElementById('imgMove').style.display = 'inline-block';

	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pDelete == 'Y')
			document.getElementById('imgDel').style.display = 'inline-block';
	}
	if(actionType == 'Move'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pDelete == 'Y')
			document.getElementById('imgMove').style.display = 'inline-block';
	}
	if(actionType == 'clearCopy' || actionType == 'clearCopyAdd'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgCopy').style.display = 'inline-block';
	}
}
function doSetScreenSpecificProfile(recordIndicator1,recordIndicator2,recordIndicator3,recordIndicator4,actionType,verificationReq,maker1,maker2,maker3,maker4,txtView1,txtView2,txtView3,txtView4,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification,actionSeverity){
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
		 document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pModify == 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if((recordIndicator1== 0)||(recordIndicator2== 0)||(recordIndicator3 == 0)||(recordIndicator4 == 0) && pDelete == 'Y'){
			document.getElementById('imgDel').style.display = 'inline-block';
			
		}
		  if(((recordIndicator1 != 0) && (recordIndicator1!=-1))||
		     ((recordIndicator2 != 0) && (recordIndicator2!=-1))||
		     ((recordIndicator3 != 0) && (recordIndicator3!=-1))||
			 ((recordIndicator4 != 0) && (recordIndicator4!=-1)) 
			 && verificationReq && pVerification == 'Y'){
			if((maker1 != 0||maker2 != 0||maker3 != 0||maker4 != 0) &&
					         (maker1!= parseInt(currentMaker)&&(recordIndicator1 != 0)||
					          maker2!= parseInt(currentMaker)&&(recordIndicator2 != 0)||
					          maker3!= parseInt(currentMaker)&&(recordIndicator3 != 0)||
					          maker4!= parseInt(currentMaker)&&(recordIndicator4 != 0))){
	if(recordIndicator1!=-1 && recordIndicator2!=-1 && recordIndicator3!=-1 && recordIndicator4!=-1){
			document.getElementById('imgApproverec').style.display = 'inline-block';}
			}
			
			document.getElementById('imgRejectrec').style.display = 'inline-block';
		   if(recordIndicator1 == 1 ){
				document.getElementById('txtView1').style.display = 'inline-block';
				}
		   if(recordIndicator2 == 1){
				document.getElementById('txtView2').style.display = 'inline-block';
				}
		   if(recordIndicator3  == 1){
				document.getElementById('txtView3').style.display = 'inline-block';
				}
		   if(recordIndicator4 == 1){
				document.getElementById('txtView4').style.display = 'inline-block';
				}
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pInquiry == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pInquiry == 'Y'){
		document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function setSpecialTabProfile(actionType,maker,currentMaker, pAdd, pModify,pQuery, pDelete,Severity,status,revEnable,oldStatus,verificationReq,pVerify,isRemapScreen){
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pModify == 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(recordIndicator == 0 && pDelete == 'Y' && status!=60){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		if(isRemapScreen){
			if(recordIndicator != 0 && verificationReq && pVerify == 'Y'){
				if(maker != 0 && maker != parseInt(currentMaker) && status != 20){
					document.getElementById('imgAuthorize').style.display = 'inline-block';
				}
				document.getElementById('imgRejectrec').style.display = 'inline-block';
				if(revEnable == true && recordIndicator != 3){
					document.getElementById('imgViewApproved').style.display = 'inline-block';
				}
			}
		}else{
			if(recordIndicator != 0 && verificationReq && pVerify == 'Y'){
				if(maker != 0 && maker != parseInt(currentMaker)&& oldStatus==30 ){
					document.getElementById('imgAuthorize').style.display = 'inline-block';
				}
				document.getElementById('imgRejectrec').style.display = 'inline-block';
				if(revEnable == true){
					document.getElementById('imgViewApproved').style.display = 'inline-block';
				}
			}	
		}
		
		if(recordIndicator != 0){
			document.getElementById('imgValidate').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Validate'){
		fnDisableAllButtons();
		document.getElementById('imgCopy').style.display = 'inline-block';
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgMod').style.display = 'inline-block';
		if(maker != 0 && maker != parseInt(currentMaker)&& status!=20 ){
			document.getElementById('imgAuthorize').style.display = 'inline-block';
		}
		document.getElementById('imgRejectrec').style.display = 'inline-block';
		if(revEnable== true && recordIndicator!=3){
			document.getElementById('imgViewApproved').style.display = 'inline-block';
		}
		document.getElementById('imgValidate').style.display = 'inline-block';
	}
}
function doSetDynaScreenGroupProfile(recordsCount1, actionType,verificationReq, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify, readOnly, mainMaker, mappingsAllowed){
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pMod == 'Y' && readOnly != 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		// for MRL Mapping in MRL Lines		
		if(mappingsAllowed){
			if(pDelete == 'Y' && (checkRIForValueGroup(recordsCount1, 'lstRecordIndicator') 
				|| checkRIForValueGroupAndChild(recordsCount1, 'lstMrlCalcRecordIndicator') 
				|| checkRIForValueGroup(recordsCount1, 'lstMrlMapRecordIndicator') 
				|| document.getElementById('lstRecordIndicator').value == 0) && readOnly != 'Y'){
				document.getElementById('imgDel').style.display = 'inline-block';
			}
		}else{
			if(pDelete == 'Y' && (checkRIForValueGroup(recordsCount1, 'lstRecordIndicator') 
					|| checkRIForValueGroupAndChild(recordsCount1, 'lstMrlCalcRecordIndicator') 
					|| document.getElementById('lstRecordIndicator').value == 0) && readOnly != 'Y'){
					document.getElementById('imgDel').style.display = 'inline-block';
				}
		}
		if(verificationReq && pVerify == 'Y'){
			// for MRL Mapping in MRL Lines   
			if(mappingsAllowed){
				if(checkRIMKRForNValGroup(recordsCount1, currentMaker, 'lstRecordIndicator', 'txtMaker')
					|| checkRIMKRForNValGroupAndChild(recordsCount1, currentMaker, 'lstMrlCalcRecordIndicator', 'txtmkr_')
					|| checkRIMKRForNValGroup(recordsCount1, currentMaker, 'lstMrlMapRecordIndicator', 'txtMappingsMaker')
					|| (document.getElementById('lstRecordIndicator').value != 0 && mainMaker != currentMaker)){
					document.getElementById('imgApproverec').style.display = 'inline-block';
				}
				if(checkRIForNValueGroup(recordsCount1, 'lstRecordIndicator') 
					|| checkRIForNValueGroupAndChild(recordsCount1, 'lstMrlCalcRecordIndicator')
					|| checkRIForNValueGroup(recordsCount1, 'lstMrlMapRecordIndicator') 
					|| document.getElementById('lstRecordIndicator').value != 0){
					document.getElementById('imgRejectrec').style.display = 'inline-block';
				}
			}else{
				if(checkRIMKRForNValGroup(recordsCount1, currentMaker, 'lstRecordIndicator', 'txtMaker')
					|| checkRIMKRForNValGroupAndChild(recordsCount1, currentMaker, 'lstMrlCalcRecordIndicator', 'txtmkr_')
					|| (document.getElementById('lstRecordIndicator').value != 0 && mainMaker != currentMaker)){
					document.getElementById('imgApproverec').style.display = 'inline-block';
				}
				if(checkRIForNValueGroup(recordsCount1, 'lstRecordIndicator') 
						|| checkRIForNValueGroupAndChild(recordsCount1, 'lstMrlCalcRecordIndicator') 
					|| document.getElementById('lstRecordIndicator').value != 0){
					document.getElementById('imgRejectrec').style.display = 'inline-block';
				}
			}
			if(document.getElementById('lstRecordIndicator').value == 1){
				document.getElementById('imgViewApproved').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function checkRIForNValueGroup(recordCount, recordIndicatorId){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		if(document.getElementById(recordIndicatorId+loopCount)){
			var recInd = document.getElementById(recordIndicatorId+loopCount).value;
			if(parseInt(recInd) != 0 && parseInt(recInd) != -1){return true;}
		}
	}
	return false;
}
function checkRIMKRForNValGroup(recordCount, currentMaker, recordIndicatorId, makerId){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		if(document.getElementById(recordIndicatorId+loopCount)){
			var recInd = document.getElementById(recordIndicatorId+loopCount).value;
			var maker = document.getElementById(makerId+loopCount).innerHTML;
			if(parseInt(recInd) != 0 && currentMaker != maker && maker != ""){ return true;}
		}
	}
	return false;
}
function checkRIForValueGroup(recordCount, recordIndicatorId){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		if(document.getElementById(recordIndicatorId+loopCount)){
		var recInd = document.getElementById(recordIndicatorId+loopCount).value;
		if(parseInt(recInd) == 0){return true;}
		}
	}
	return false;
}
function checkRIForValueGroupAndChild(recordCount, recordIndicatorId){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		if(document.getElementById('htxtcountCalculations'+loopCount)){
			var childCount = document.getElementById('htxtcountCalculations'+loopCount).value; 
			for(var loopCount1 = 0; loopCount1< parseInt(childCount); loopCount1++){
				var cnt = loopCount+''+loopCount1;
				var recInd = document.getElementById(recordIndicatorId+cnt).value;
				if(parseInt(recInd) == 0){return true;}
			}
		}
	}
	return false;
}
function checkRIForNValueGroupAndChild(recordCount, recordIndicatorId){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		if(document.getElementById('htxtcountCalculations'+loopCount)){
			var childCount = document.getElementById('htxtcountCalculations'+loopCount).value; 
			for(var loopCount1 = 0; loopCount1< parseInt(childCount); loopCount1++){
				var cnt = loopCount+''+loopCount1;
				var recInd = document.getElementById(recordIndicatorId+cnt).value;
				if(parseInt(recInd) != 0 && parseInt(recInd) != -1){return true;}
			}
		}
	}
	return false;
}
function checkRIMKRForNValGroupAndChild(recordCount, currentMaker, recordIndicatorId, makerId){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		if(document.getElementById('htxtcountCalculations'+loopCount)){
			var childCount = document.getElementById('htxtcountCalculations'+loopCount).value; 
			for(var loopCount1 = 0; loopCount1< parseInt(childCount); loopCount1++){
				var cnt = loopCount+''+loopCount1
				var recInd = document.getElementById(recordIndicatorId+cnt).value;
				var maker = document.getElementById(makerId+cnt).value;
				if(parseInt(recInd) != 0 && currentMaker != maker && maker != ""){ return true;}
			}
		}
		
		
	}
	return false;
}
function doSetGroupSpecificProfile(recordsCount, actionType,verificationReq, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify, readOnly, mainMaker){
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(document.getElementById('lstDataType').value == "CA"){
			document.getElementById('imgClear').style.display = 'inline-block';
			disableDetailFields(true);
			return;
		}else{
			//enableFormItems(false);
			//btInputAmt.enabled = true;
		}

		document.getElementById('imgClear').style.display = 'inline-block';
		if(pMod == 'Y' && readOnly != 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}

		if(pDelete == 'Y'){
			if(document.getElementById('txtCountOfAuthorizedBalances').value <= 0){
				var detailsCount = document.frmMgtHeaders.htxtDetails.value
				for (var indexCnt = 0; indexCnt < detailsCount; indexCnt++){
					if(stringHasValue(document.getElementById('txtMaSequence'+indexCnt).value)||
					   (document.getElementById('txtTotalBalancesCount').value <=0 && document.getElementById('lstMgtHeadersStatus').value != 40)){
						document.getElementById('imgDel').style.display = 'inline-block';
						break;
					}
				}
			}
		}

		if(verificationReq && pVerify == 'Y'){
			var enableApprove = false;
			if(document.getElementById('txtCountUnauthorizedDetails').value <= 0 && mainMaker != currentMaker){
				enableApprove = true;
			}else if(mainMaker != currentMaker && document.getElementById('txtCountUnauthorizedDetails').value >0
				&& document.getElementById('txtCountUnAuthDetailsBySessionUser').value == 0){
				if(document.getElementById('txtTotalBalancesCount').value <=0){
					enableApprove = true;
				}else{
					if(document.getElementById('txtCountOfBalancesByMaker').value ==0 && document.getElementById('txtCountOfUnauthorizedBalances').value >0){
						enableApprove = true;
					}
				}
			}
			if(document.getElementById('lstMgtHeadersStatus').value == 30 &&  enableApprove == true){
				document.getElementById('imgAuthorize').style.display = 'inline-block';
			}
			if(document.getElementById('txtCountOfUnauthorizedBalances').value > 0 || document.getElementById('txtCountUnauthorizedDetails').value > 0 
				|| (document.getElementById('lstRecordIndicator').value ==1 && recordsCount <=0)){
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}
			if(document.getElementById('lstRecordIndicator').value == 1){
				document.getElementById('imgViewApproved').style.display = 'inline-block';
			}
			document.getElementById('imgValidate').style.display = 'inline-block';
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function setProcessProfile(actionType,pAdd, pModify,pDelete,pQuery,pVerify,maker,currentMaker,processStatus,userStaffId,currentStaffId,kpiDefstatus){
	if(actionType == 'Clear' || actionType == 'reportingLine' || actionType == 'selectedKpi'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if((processStatus == 0 || processStatus == 2) && userStaffId != currentStaffId){
			if(pModify == 'Y'){
				document.getElementById('imgMod').style.display = 'inline-block';
			}
			if(pDelete == 'Y' && kpiDefstatus != 9){
				document.getElementById('imgDel').style.display = 'inline-block';
			}
			if(maker != 0 && maker != parseInt(currentMaker) && processStatus == 0){
					document.getElementById('imgApproverec').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function setComReadonlyProfile(recordsCount,actionType,pQuery,pVerify,verificationReq,postingCount,pendingCount){
	if(actionType== 'QueryResults'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(actionSeverity =='F' ){
			if(pQuery == 'Y')
				document.getElementById('imgQuery').style.display = 'inline-block';
		}
		
		if(recordsCount > 0 && verificationReq && pVerify == 'Y' && postingCount > 0 && pendingCount <= 0)
			document.getElementById('imgAuthorize').style.display = 'inline-block';
	}
	
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'Authorize'){
		fnDisableAllButtons();
		    document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function doSetAllocationScreenProfile(oucRecordsCount, sbuRecordsCount, productRecordsCount, lineRecordsCount, oucUnAuthRecordsCount, sbuUnAuthRecordsCount, productUnAuthRecordsCount, lineUnAuthRecordsCount, actionType,verificationReq, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify, mainMaker){
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pMod == 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(pDelete == 'Y' && (checkRIForValueGroup(oucRecordsCount, 'lstOucRecordIndicator') 
			|| checkRIForValueGroup(sbuRecordsCount, 'lstSbuRecordIndicator') 
			|| checkRIForValueGroup(productRecordsCount, 'lstProductRecordIndicator')
			|| checkRIForValueGroup(lineRecordsCount, 'lstLineRecordIndicator') 
			|| document.getElementById('lstRecordIndicator').value == 0)){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		if(verificationReq && pVerify == 'Y'){
				if((oucUnAuthRecordsCount >0 || sbuUnAuthRecordsCount >0 || productUnAuthRecordsCount >0 || lineUnAuthRecordsCount >0) &&
					   checkRIMKRForNValGroup(oucRecordsCount, currentMaker, 'lstOucRecordIndicator', 'txtOucMaker')
					|| checkRIMKRForNValGroup(sbuRecordsCount, currentMaker, 'lstSbuRecordIndicator', 'txtSbuMaker')
					|| checkRIMKRForNValGroup(productRecordsCount, currentMaker, 'lstProductRecordIndicator', 'txtProductMaker')
					|| checkRIMKRForNValGroup(lineRecordsCount, currentMaker, 'lstLineRecordIndicator', 'txtLineMaker')
						|| (document.getElementById('lstRecordIndicator').value != 0 &&
						mainMaker != currentMaker)){
				document.getElementById('imgAuthorize').style.display = 'inline-block';
			}
			if(checkRIForNValueGroup(oucRecordsCount, 'lstOucRecordIndicator') 
				|| checkRIForNValueGroup(sbuRecordsCount, 'lstSbuRecordIndicator')
				|| checkRIForNValueGroup(productRecordsCount, 'lstProductRecordIndicator')
				|| checkRIForNValueGroup(lineRecordsCount, 'lstLineRecordIndicator')
				|| document.getElementById('lstRecordIndicator').value != 0){
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}
			if(document.getElementById('lstRecordIndicator').value == 1){
				document.getElementById('imgViewApproved').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function setVisoinUploadProfile(recordsCount, actionType,pAdd, pMod, pDelete, pQuery, pVerify,severity){
	if(actionType== 'QueryResults' && severity == 'S'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(severity != 'S' || recordsCount == 0)
			document.getElementById('imgQuery').style.display = 'inline-block';
		if(pMod == "Y")
			document.getElementById('imgSubmit').style.display = 'inline-block';
		document.getElementById('imgUpload').style.display = 'inline-block';
		document.getElementById('imgDownload').style.display = 'inline-block';
	}
	if(actionType == 'Clear' || actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
		if(pMod == "Y")
			document.getElementById('imgSubmit').style.display = 'inline-block';
		document.getElementById('imgUpload').style.display = 'inline-block';
		document.getElementById('imgDownload').style.display = 'inline-block';		
	}
}
function setBuildScheduleProfile(recordsCount, actionType,verificationReq, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify){
	if(actionType== 'QueryResults' || actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y')
			document.getElementById('imgAdd').style.display = 'inline-block';		
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
		if(pMod == 'Y' && recordsCount > 0 && checkStatus(recordsCount,['P','E'])){
			document.getElementById('imgMod').style.display = 'inline-block';
		}		
		if(pDelete == 'Y' && recordsCount > 0){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		var cronStatu =  document.getElementById('txtCronStatus').value
		if(checkStatus(recordsCount,['I']) && cronStatu.indexOf('Running')>=0){
			document.getElementById('imgTerminate').style.display = 'inline-block';
		}
		if(checkStatus(recordsCount,['E','K'])){
			document.getElementById('imgReInitiate').style.display = 'inline-block';
		}
		document.getElementById('imgErrorLog').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete' || actionType == 'ReInitiate' || actionType == 'Terminate'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
}
function checkStatus(recordCount, status){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		var scheduleStatus = document.getElementById('htxtBuildScheduleStatus'+loopCount).value;
		for(var i  = 0;i<status.length;i++){
			var statusVal = status[i];
			if(statusVal == scheduleStatus){ return true;}
		}
	}
	return false;
}
function setDataCorrectionProfile(adjSource,actionType,maker,currentMaker, pAdd, pModify,pQuery, pDelete,status,count,verificationReq,pVerify,unAuthDetCount,pendCount){
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pModify == "Y" && adjSource == "DC"){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(pDelete == 'Y'){
			if(count <= 0 && status != 40 && adjSource == "DC" ){
				document.getElementById('imgDel').style.display = 'inline-block';
			}else if(unAuthDetCount > 0 && adjSource == "DC" ){
				document.getElementById('imgDel').style.display = 'inline-block';
			}
		}
		if(unAuthDetCount > 0 && status != 40 && adjSource == "DC" && count > 0){
			document.getElementById('imgValidate').style.display = 'inline-block';
		}
		if(verificationReq && pVerify == 'Y' && adjSource == "DC"){
			if(maker != 0 && maker != parseInt(currentMaker) && status == 30 && unAuthDetCount > 0 && count > 0 && pendCount <= 0){
				document.getElementById('imgAuthorize').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Validate'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgMod').style.display = 'inline-block';
		if(pDelete == 'Y'){
			if(count <= 0 && status != 40 && adjSource == "DC" ){
				document.getElementById('imgDel').style.display = 'inline-block';
			}else if(unAuthDetCount > 0 && adjSource == "DC" ){
				document.getElementById('imgDel').style.display = 'inline-block';
			}
		}
		if(maker != 0 && maker != parseInt(currentMaker)&& status!=20 ){
			document.getElementById('imgAuthorize').style.display = 'inline-block';
		}
		document.getElementById('imgValidate').style.display = 'inline-block';
	}
	if(actionType == 'Authorize'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function setStatusReportProfile(recordsCount, actionType,pQuery,pVerify){
	if(actionType== 'QueryResults'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(recordsCount > 0 && pVerify == 'Y'){
			document.getElementById('imgReviewClose').style.display = 'inline-block';
		}
	}
	if(actionType == 'Clear' || recordsCount == 0){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'ReviewClose'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
//Planning Configuration Profile

function setPlanningProfile(recordsCount,actionType,maker,currentMaker, pAdd, pModify,pQuery, pDelete,Severity,status,revEnable,oldStatus,verificationReq,pVerify,isRemapScreen,lineCount,oucCount,tabCount){
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pModify == 'Y' && recordIndicator !=3){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(recordIndicator == 0 && pDelete == 'Y' && status==40 && checkRIForValue(recordsCount)){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		
		if(verificationReq && pVerify == 'Y'){
			if(maker != 0 && maker != parseInt(currentMaker) &&
					checkRIMKRForNVal(recordsCount,currentMaker)
					|| (oucCount > 0 
					|| tabCount > 0 
					|| lineCount > 0)){
				document.getElementById('imgApproverec').style.display = 'inline-block';
			}
			if(recordIndicator != 0 || checkRIForNValue(recordsCount)){
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}
			if(recordIndicator != 0 && pVerify == 'Y'){
				if(revEnable == true && recordIndicator != 3){
					document.getElementById('imgViewApproved').style.display = 'inline-block';
				}
			}
				
		}
		
		if((status < 30 || (recordIndicator == 1 || recordIndicator == 2))){
			document.getElementById('imgValidate').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Validate'){
		fnDisableAllButtons();
		document.getElementById('imgCopy').style.display = 'inline-block';
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgMod').style.display = 'inline-block';
		if(verificationReq && pVerify == 'Y'){
			if(maker != 0 && maker != parseInt(currentMaker) &&
					checkRIMKRForNVal(recordsCount,currentMaker)
					|| (oucCount > 0 
					|| tabCount > 0 
					|| lineCount > 0)){
				document.getElementById('imgApproverec').style.display = 'inline-block';
			}
			if(recordIndicator != 0 || checkRIForNValue(recordsCount)){
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}
			if(recordIndicator != 0 && pVerify == 'Y'){
				if(revEnable == true && recordIndicator != 3){
					document.getElementById('imgViewApproved').style.display = 'inline-block';
				}
			}
				
		}
		document.getElementById('imgValidate').style.display = 'inline-block';
	}
}
function setKpiTabProfile(actionType,currentMaker, pAdd, pModify, pDelete,Severity){
	fnDisableAllButtons();
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		    document.getElementById('imgClear').style.display = 'inline-block';
		    document.getElementById('imgCopy').style.display = 'inline-block';

	}
	if(actionType == 'clear'){
		fnDisableAllButtons();
		    document.getElementById('imgClear').style.display = 'inline-block';
		    document.getElementById('imgCopy').style.display = 'inline-block';

	}
	if(actionType == 'Approve'){
		fnDisableAllButtons();
		    document.getElementById('imgClear').style.display = 'inline-block';
		    document.getElementById('imgApproverec').style.display = 'inline-block';

	}
	if(actionType == 'QueryResults' || actionType == 'ApproveResults'){
		fnDisableAllButtons();
		    document.getElementById('imgClear').style.display = 'inline-block';

	}
}

function setSurveyFormProfile(maker,recordsCount, actionType,verificationReq, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify,sdStatus,formStatus){
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(sdStatus == 0 || sdStatus == 1){
			if(pModify == 'Y'){
				document.getElementById('imgMod').style.display = 'inline-block';
			}
			if(pDelete == 'Y' && formStatus != 9){
				document.getElementById('imgDel').style.display = 'inline-block';
			}
			if(maker != 0 && maker != parseInt(currentMaker) && sdStatus == 0){
					document.getElementById('imgApproverec').style.display = 'inline-block';
			}
		}
	}
	if((sdStatus == 2 || sdStatus == 3) && maker != parseInt(currentMaker)){
		document.getElementById('imgSurveyClose').style.display = 'inline-block';
	}
		
	if(actionType == 'Copy' || actionType == 'Copy,' ){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject' || actionType == "surveyClose"){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function setSelfAppraisalTabProfile(actionType,status){
	 fnDisableAllButtons();
	 document.getElementById('imgClear').style.display = 'inline-block';
	 if(status == 1 && actionType != 'Modify'){
		 document.getElementById('imgMod').style.display = 'inline-block';
	 }
}

function setForecastTabProfile( actionType,currentMaker, pAdd, pModify, pDelete,Severity){
	if(actionType== 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y')
			document.getElementById('imgAdd').style.display = 'inline-block';
		    document.getElementById('imgClear').style.display = 'inline-block';
		    document.getElementById('imgCopy').style.display = 'inline-block';

	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pDelete == 'Y')
			document.getElementById('imgDel').style.display = 'inline-block';
	}
	if(actionType == 'clearCopy' || actionType == 'clearCopyAdd'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgCopy').style.display = 'inline-block';
	}
}
function setBudgetGrowthProfile(actionType,actionSeverity){
	fnDisableAllButtons();
	if(actionType == 'Clear'){
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgSubmit').style.display = 'inline-block';
	}
	if((actionType == 'Submit' || actionType == 'Add') && actionSeverity == 'S'){
		document.getElementById('imgClear').style.display = 'inline-block';
	}else if((actionType == 'Submit' || actionType == 'Add') && actionSeverity == 'F'){
		document.getElementById('imgClear').style.display = 'inline-block';
		document.getElementById('imgSubmit').style.display = 'inline-block';
	}
}
function fnSetProfileStaticSpecial(recordIndicator,actionType,verificationReq, maker, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify, actionSeverity){
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		var status = document.getElementById('lstRsStatus').value;
		var verifierId = document.getElementById('htxtmainverifier').value;
		var makerId = document.getElementById('htxtmainMaker').value;
		
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if((status == 10 || status == 15) && pMod == 'Y'){
			if(checkMakerValues(currentMaker, "htxtMakerIds")  == true )
				document.getElementById('imgMod').style.display = 'inline-block';
		}
		if( (status == 10 || status == 15) && pDelete == 'Y'){
			if(checkMakerValues(currentMaker, "htxtMakerIds") == true)
				document.getElementById('imgDel').style.display = 'inline-block';
		}
		if(status == 10  && pVerify == 'Y'){
			if(checkMakerValues(currentMaker, "htxtMakerIds")  == true ){
				document.getElementById('imgSubmitForVerifier').style.display = 'inline-block';
			}
		}
		if(status == 20  && pVerify == 'Y'){
			if( (makerId != 0 && makerId != parseInt(currentMaker)) && (checkVeriferValues(currentMaker, "htxtVerifierIds") == true) ){
				document.getElementById('imgSubmitForApprover').style.display = 'inline-block';
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}
		}
		if(status == 30  && pVerify == 'Y'){
			if( (makerId != 0 && makerId != parseInt(currentMaker)) && ( verifierId != 0 && verifierId != parseInt(currentMaker) ) && (checkApproverValues(currentMaker, "htxtApproverIds") == true) ){
				document.getElementById('imgAuthorize').style.display = 'inline-block';
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}
/*			if(checkApproverValues(currentMaker, "htxtApproverIds") == true){
				document.getElementById('imgAuthorize').style.display = 'inline-block';
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}*/
		}
		if(status == 40){
			fnDisableAllButtons();
			document.getElementById('imgClear').style.display = 'inline-block';
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function checkApproverValues(maker, hiddenTextId){
	var hiddentextValue = document.getElementById(hiddenTextId).value;
	if(hiddentextValue == null || hiddentextValue == ""){
		return false;	
	}
	var ids = hiddentextValue.split(',');
	for(var loopCount = 0; loopCount < ids.length; loopCount++){
		var id = ids[loopCount];
		if((id != null || id != "")){
			if(maker != 0 && maker != parseInt(id)){
				return true;
			}
		}
	}
	return false;
}
function checkMakerValues(maker, hiddenTextId){
	var hiddentextValue = document.getElementById(hiddenTextId).value;
	if(hiddentextValue == null || hiddentextValue == ""){
		return false;	
	}
	var ids = hiddentextValue.split(',');
	for(var loopCount = 0; loopCount < ids.length; loopCount++){
		var id = ids[loopCount];
		if((id != null || id != "")){
			if(maker != 0 && maker == parseInt(id)){
				return true;
			}
		}
	}
	return false;
}
function checkVeriferValues(maker, hiddenTextId){
	var hiddentextValue = document.getElementById(hiddenTextId).value;
	if(hiddentextValue == null || hiddentextValue == ""){
		return false;	
	}
	var ids = hiddentextValue.split(',');
	for(var loopCount = 0; loopCount < ids.length; loopCount++){
		var id = ids[loopCount];
		if((id != null || id != "")){
			if(maker != 0 && maker != parseInt(id)){
				return true;
			}
		}
	}
	return false;
}
function setTableColumnsProfile(recordsCount, actionType,verificationReq, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify){
	if(actionType== 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'none';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pMod == 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(pDelete == 'Y' && checkRIForValue(recordsCount)){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		if(verificationReq && pVerify == 'Y'){
			if(checkRIMKRForNVal(recordsCount, currentMaker)){
				document.getElementById('imgApproverec').style.display = 'inline-block';
			}
			if(checkRIForNValue(recordsCount)){
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y')
			document.getElementById('imgAdd').style.display = 'inline-block';
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function setDbpErrorProfile(actionType,pAdd, pMod, pDelete, pQuery, pVerify){
	if(actionType== 'QueryResults'){
		fnDisableAllButtons();
		document.getElementById('imgClearDBPErrors').style.display = 'inline-block';
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		document.getElementById('imgClearDBPErrors').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'Modify'){
		fnDisableAllButtons();
		document.getElementById('imgClearDBPErrors').style.display = 'inline-block';
	}
}
function setDynaProfileXbrl(recordsCount, actionType,verificationReq, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify){
	if(actionType== 'QueryResults'|| actionType== 'Rowcol'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pMod == 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(pDelete == 'Y' && checkRIForValue(recordsCount)){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		if(verificationReq && pVerify == 'Y'){
			if(checkRIMKRForNVal(recordsCount, currentMaker)){
				document.getElementById('imgApproverec').style.display = 'inline-block';
			}
			if(checkRIForNValue(recordsCount)){
				document.getElementById('imgRejectrec').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y')
			document.getElementById('imgAdd').style.display = 'inline-block';
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		for (intidx=0 ; intidx < recordsCount ; intidx++){
			if(document.getElementById("txtMaker" +intidx)){
				document.getElementById("txtMaker" +intidx).innerHTML = "";
				document.getElementById("txtVerifier" +intidx).innerHTML = "";
			}
		}
		$('#gridtableID > tbody > tr').each(function(i){
			var name=$(this).find('td > a').attr('name');
			if(name===undefined){
			}else{
				$(this).find('td > a').removeAttr('onClick');
				$(this).find('td > a').removeAttr('href');
				$(this).find('td > a').css('color','gray');
			}
   		});
		
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
function setVisoinEUploadProfile(recordsCount, actionType,pAdd, pMod, pDelete, pQuery, pVerify,severity,pUpload){
	if(actionType== 'QueryResults' && severity == 'S'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(severity != 'S' || recordsCount == 0)
			document.getElementById('imgQuery').style.display = 'inline-block';
		if(recordsCount > 0 ){
			if(pMod == "Y" &&  pUpload == "N")
				document.getElementById('imgSubmit').style.display = 'none';
			
			if(pUpload == "Y" &&  pMod == "Y"){
				document.getElementById('imgUpload').style.display = 'inline-block';
				document.getElementById('imgSubmit').style.display = 'inline-block';
			 }
			document.getElementById('imgDownload').style.display = 'inline-block';
			document.getElementById('imgRefresh').style.display = 'inline-block';
		}
	}
	if(actionType == 'Clear' || actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
		//document.getElementById('imgRefresh').style.display = 'inline-block';
		//if(pMod == "Y")
			//document.getElementById('imgSubmit').style.display = 'inline-block';
		//document.getElementById('imgUpload').style.display = 'inline-block';
		//document.getElementById('imgDownload').style.display = 'inline-block';
	}
}
function setAdfScheduleProfile(recordsCount, actionType,verificationReq, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify){
	if(actionType== 'QueryResults' || actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y')
			document.getElementById('imgAdd').style.display = 'inline-block';		
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
		if(pMod == 'Y' && recordsCount > 0 && checkStatusForAdf(recordsCount,['P','E','C'])){
			document.getElementById('imgMod').style.display = 'inline-block';
		}		
		if(pDelete == 'Y' && recordsCount > 0){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		var cronStatu =  document.getElementById('txtCronStatus').value;
		if(checkStatusForAdf(recordsCount,['I']) && cronStatu.indexOf('RUNNING')>=0){
			document.getElementById('imgTerminate').style.display = 'inline-block';
		}
		if(checkStatusForAdf(recordsCount,['E','K','C','R'])){
			document.getElementById('imgReInitiate').style.display = 'inline-block';
		}
		if(cronStatu.indexOf('STOPPED')>=0){
			/*document.getElementById('imgStartCron').style.display = 'inline-block';*/
		}
		/*if(cronStatu.indexOf('Running')>=0){
			document.getElementById('imgStopCron').style.display = 'inline-block';
		}*/
		document.getElementById('imgErrorLog').style.display = 'inline-block';
		var cronCount =  document.getElementById('txtCronCount').value;
		if(checkStatusForAdf(recordsCount,['E','K']) && cronCount>1){
			if(document.getElementById('imgTransfer'))
				document.getElementById('imgTransfer').style.display = 'inline-block';
		}
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete' || actionType == 'ReInitiate' || actionType == 'Terminate'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y')
			document.getElementById('imgQuery').style.display = 'inline-block';
	}
}
function checkStatusForAdf(recordCount, status){
	for(var loopCount = 0; loopCount< parseInt(recordCount); loopCount++){
		var scheduleStatus = document.getElementById('htxtAdfScheduleStatus'+loopCount).value;
		for(var i  = 0;i<status.length;i++){
			var statusVal = status[i];
			if(statusVal == scheduleStatus){ return true;}
		}
	}
	return false;
}
function setVcConfigurationQuery(recordIndicator,actionType,verificationReq, maker, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify, actionSeverity){
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(recordIndicator != 3 && pMod == 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(recordIndicator == 0 && pDelete == 'Y'){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		if(recordIndicator != 0 && verificationReq && pVerify == 'Y'){
			if(maker != 0 && maker != parseInt(currentMaker) ){
				document.getElementById('imgApproverec').style.display = 'inline-block';
			}
			document.getElementById('imgRejectrec').style.display = 'inline-block';
			if(recordIndicator == 1){
				document.getElementById('imgViewApproved').style.display = 'inline-block';
			}
		}
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	document.getElementById('imgValidate').style.display = 'inline-block';

}
function setVcConfigurationProfile(recordsCount, actionType,pAdd, pMod, pDelete, pQuery, pVerify, severity, vcStatus){
	 fnDisableAllButtons();
	 document.getElementById('imgClear').style.display = 'inline-block';
	 if((vcStatus==1 || vcStatus==2) && 
	   (actionType == 'Clear' || actionType == 'QueryResults')){
//	  document.getElementById('imgPublish').style.display = 'inline-block';
	 }
	}
//fnSetGenericProfile
function fnSetGenericProfile(recordIndicator,actionType,verificationReq, maker, currentMaker, pAdd, pMod, pDelete, pQuery, pVerify, actionSeverity){
//	alert("actionType : "+actionType)
	if(actionType == 'QueryResults'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgCopy').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(recordIndicator != 3 && pMod == 'Y'){
			document.getElementById('imgMod').style.display = 'inline-block';
		}
		if(recordIndicator == 0 && pDelete == 'Y'){
			document.getElementById('imgDel').style.display = 'inline-block';
		}
		if(recordIndicator != 0 && verificationReq && pVerify == 'Y'){
			if(maker != 0 && maker != parseInt(currentMaker) ){
				document.getElementById('imgApproverec').style.display = 'inline-block';
			}
			document.getElementById('imgRejectrec').style.display = 'inline-block';
			if(recordIndicator == 1){
				document.getElementById('imgViewApproved').style.display = 'inline-block';
			}
		}
		document.getElementById('imgViewApproved').style.display = 'inline-block';
		document.getElementById('imgAddVersion').style.display = 'inline-block';
		document.getElementById('imgCommentReview').style.display = 'inline-block';
		
	}
	if(actionType == 'Clear'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Copy'){
		fnDisableAllButtons();
		if(pAdd == 'Y'){
			document.getElementById('imgAdd').style.display = 'inline-block';
		}
		document.getElementById('imgClear').style.display = 'inline-block';
	}
	if(actionType == 'Add' || actionType == 'Modify' || actionType == 'Delete'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
		if(pQuery == 'Y'){
			document.getElementById('imgQuery').style.display = 'inline-block';
		}
	}
	if(actionType == 'Approve' || actionType == 'Reject'){
		fnDisableAllButtons();
		document.getElementById('imgClear').style.display = 'inline-block';
	}
}
