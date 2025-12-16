<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.MergeTableVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<MergeTableVb> mergeTableList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	MergeTableVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListCcyPairingsStatus = null;
	ArrayList<NumSubTabVb> arrListAccrualStatus = null;
	ArrayList<AlphaSubTabVb> arrListDrCrMapping = new ArrayList();
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListCcyPairingsStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListAccrualStatus  = (ArrayList) list.get(2);
		}
	}
	AlphaSubTabVb  alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("Debit");
	alphaSubTabVb.setAlphaSubTab("D");
	arrListDrCrMapping.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("Credit");
	alphaSubTabVb.setAlphaSubTab("C");
	arrListDrCrMapping.add(alphaSubTabVb);	
	if("Clear".equalsIgnoreCase(actionType)){
		mergeTableList = new ArrayList();
		vObjMain = new MergeTableVb();
		mergeTableList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (MergeTableVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			mergeTableList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = mergeTableList.size();
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		vObjMain = (MergeTableVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		mergeTableList = (ArrayList)exceptionCode.getResponse();
		intRecCount = mergeTableList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) + " of " + vObjMain.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=mergeTableList.size()%>';
var intInitIndex = <%if(mergeTableList.size()<=0){%>0<%}else{%><%=mergeTableList.size() > intDisplaySize ? intDisplaySize : mergeTableList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	document.frmMergeTable.txtCountry.disabled = booleanValue;
	document.frmMergeTable.txtLeBook.disabled = booleanValue;
	document.frmMergeTable.txtBsGl.disabled = booleanValue;
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("txtMergeTableSeq"+i).disabled = booleanValue;
			document.getElementById("lstDrCrMapping"+i).disabled = booleanValue;
			$('#lstDrCrMapping'+i).trigger("liszt:updated");
			document.getElementById("lstAccrualStatus"+i).disabled = booleanValue;
			$('#lstAccrualStatus'+i).trigger("liszt:updated");
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstRecordIndicator'+i).trigger("liszt:updated");
		}
	}
	if(booleanValue){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
		$("#imgBsGl").css('cursor','default');
		$("#imgBsGl").removeAttr('onclick');
	}else if(!booleanValue){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgBsGl").css('cursor','pointer');
		$("#imgBsGl").attr( "onclick", "fnGlCodes('txtBsGl', 'txtBsGlDescription', 'txtCountry', 'txtLeBook', '<message:message code='bsGl' />')");
	}
}
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmMergeTable.txtCountry.value = updateRestCountry;
			document.frmMergeTable.txtCountry.disabled = true;
			document.frmMergeTable.imgCountry.disabled = true;
			document.getElementById("imgCountry").style.cursor="";
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmMergeTable.txtLeBook.value = updateRestLeBook;
			document.frmMergeTable.txtLeBook.disabled = true;
			document.frmMergeTable.imgLeBook.disabled = true;
			document.getElementById("imgLeBook").style.cursor="";
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmMergeTable.txtMainPageTotalRows.value = 0;
	document.frmMergeTable.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryMergeTable.html","frmMergeTable");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	fnUpdateRestrication();
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
function fnQuery(){
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmMergeTable.txtMergeTableSeq.value = document.getElementById('txtMergeTableSeq0').value;
		document.frmMergeTable.lstDrCrMapping.value = document.getElementById('lstDrCrMapping0').value;
		document.frmMergeTable.txtPlGlStart.value = document.getElementById('txtPlGlStart0').value;
		document.frmMergeTable.txtPlGlEnd.value = document.getElementById('txtPlGlEnd0').value;
		document.frmMergeTable.lstAccrualStatus.value = document.getElementById('lstAccrualStatus0').value;
		document.frmMergeTable.lstMergeTableStatus.value = document.getElementById('lstMergeTableStatus0').value;
		document.frmMergeTable.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		fnSubmitForm("queryMergeTable.html","frmMergeTable");	
	<%}else{%>
	if(stringHasValue(sessionStorage.getItem("popup"))){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertDoyouwanttorefreshthepopup' javaScriptEscape='true' />",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	fnClickYes();
		        }else{
		        	fnClickNo();
		        }
		    }
		});
		return;
	}else{
		fnClickYes();
	}
<%}%>
}
function fnClickYes(){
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
         var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
     }
		var queryString='';
		document.frmMergeTable.txtMergeTableSeq.value = document.getElementById('txtMergeTableSeq0').value;
		document.frmMergeTable.lstDrCrMapping.value = document.getElementById('lstDrCrMapping0').value;
		document.frmMergeTable.txtPlGlStart.value = document.getElementById('txtPlGlStart0').value;
		document.frmMergeTable.txtPlGlEnd.value = document.getElementById('txtPlGlEnd0').value;
		document.frmMergeTable.lstAccrualStatus.value = document.getElementById('lstAccrualStatus0').value;
		document.frmMergeTable.lstMergeTableStatus.value = document.getElementById('lstMergeTableStatus0').value;
		document.frmMergeTable.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		queryString = $("#frmMergeTable").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupMergeTable.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
	         	    showProgressBar();
	      	  },complete: function (){
			          	hideProgressBar();
			        	document.getElementById('lightcontent').style.display='block';
						document.getElementById('fadecontent').style.display='block';		
	      	  },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnReviewView(intIndex){
	var country = '';
	var leBook = '';
	var bsGl = '';
	var seq = '';
	var drCrMapping = '';
	var accrualStatus = '';
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('txtBsGl')){
		bsGl=document.getElementById('txtBsGl').value;
	}
	if(document.getElementById('txtMergeTableSeq'+intIndex)){
		seq=document.getElementById('txtMergeTableSeq'+intIndex).value;
	}
	if(document.getElementById('lstAccrualStatus'+intIndex)){
		accrualStatus=document.getElementById('lstAccrualStatus'+intIndex).value;
	}
	if(document.getElementById('lstDrCrMapping'+intIndex)){
		drCrMapping=document.getElementById('lstDrCrMapping'+intIndex).value;
	}	
	var queryString='';
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&bsGl='+bsGl;
	queryString=queryString+'&drCrMapping='+drCrMapping;	
	queryString=queryString+'&sequenceMt='+seq;
	queryString=queryString+'&accrualStatus='+accrualStatus;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMergeTable.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
	 	  		document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
  		        showProgressBar();
	 	     },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontentreview').style.display='block';
				document.getElementById('fadecontentreview').style.display='block';		
				 $('.slidingDiv1 > .display1').dataTable( {
			 		"scrollY":"450px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"destroy": false
			 	     });
	         },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview').html(output);
			      }else{
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });

}
function fnClear(){
	fnSubmitForm("clearMergeTable.html","frmMergeTable");
}
function fnValidate(operation){
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForCountry' javaScriptEscape='true' />", 'error', 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true' />", 'error', 'txtLeBook');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtBsGl').value)){
		showAlert("<message:message code='bsGl' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForBSGL' javaScriptEscape='true' />", 'error', 'txtBsGl');		
		return false;
	}
	var flag = false;
	var intCount = document.frmMergeTable.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstMergeTableStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
    if (!stringHasValue(document.getElementById('txtMergeTableSeq'+ intidx).value)){
    	showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForSequence' javaScriptEscape='true' />", 'error', "txtMergeTableSeq"+ intidx);
		return false;
    }
    if (document.getElementById('lstDrCrMapping'+ intidx).value == -1){
    	showAlert("<message:message code='drCrMapping' javaScriptEscape='true' />", "<message:message code='alertDrCrMapping' javaScriptEscape='true' />", 'error', "lstDrCrMapping"+ intidx);        
		return false;
    }
    if (!stringHasValue(document.getElementById('txtPlGlStart'+ intidx).value)){
    	showAlert("<message:message code='plGlStart' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForPLGLStart' javaScriptEscape='true' />", 'error', "txtPlGlStart"+ intidx);        
		return false;
    }
    if (!stringHasValue(document.getElementById('txtPlGlEnd'+ intidx).value)){
    	showAlert("<message:message code='plGlEnd' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForPLGLEnd' javaScriptEscape='true' />", 'error', "txtPlGlEnd"+ intidx);        
		return false;
    }
    if (document.getElementById('txtPlGlEnd'+ intidx).value < document.getElementById('txtPlGlStart'+ intidx).value){
    	showAlert("<message:message code='plGlEnd' javaScriptEscape='true' />", "<message:message code='alertPLGLEndShouldNotBeLessThanPLGLStart' javaScriptEscape='true' />", 'error', "txtPlGlStart"+ intidx);        
		return false;
    }
    if (document.getElementById('lstAccrualStatus'+ intidx).value == -1){
    	showAlert("<message:message code='accrualStatus' javaScriptEscape='true' />", "<message:message code='alertAccrualStatus' javaScriptEscape='true' />", 'error', "lstAccrualStatus"+ intidx);        
		return false;
    }
    if (document.getElementById('lstMergeTableStatus'+ intidx).value == -1){
    	document.getElementById('lstMergeTableStatus'+ intidx).value = 0;
    	$('#lstMergeTableStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addMergeTable.html","frmMergeTable");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyMergeTable.html","frmMergeTable");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteMergeTable.html","frmMergeTable");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectMergeTable.html","frmMergeTable");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveMergeTable.html","frmMergeTable");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
function positionCheck(pos){
	if((pos == 0) || (pos == 1) || (pos == 2) || (pos == 3) || (pos == 4) || (pos == 5) || (pos == 6) || (pos == 7) || (pos == 8) || (pos == 9)){
		return false;
	}
	return true;	
}

function createControls(intVal, profileAdd){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
 			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function addControls(intIndex,enableA,enableAdd){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableID");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    var td9 = document.createElement('td');
    var td10 = document.createElement('td');
    var td11 = document.createElement('td');
    var td12 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='center';
    td3.align='center';
    td4.align='left';
    td5.align='left';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td9.align='center';
    td10.align='center';
    td11.align='center';
    td12.align='center';
    td1.innerHTML= "<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    td2.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtMergeTableSeq"+ intIndex + "' id='txtMergeTableSeq"+ intIndex + "' value='' style='width:86%;text-transform: uppercase;text-align: right' size=80 maxlength=4 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='blockNonNumbers(this, event, false, false);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstDrCrMapping"+ intIndex + "' id='lstDrCrMapping"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListDrCrMapping.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb1 = (AlphaSubTabVb) arrListDrCrMapping.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb1.getAlphaSubTab()%>' ><%=alphaSubTabVb1.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + "</select>";
	td3.innerHTML= strInnerHtml;
	strInnerHtml = '';
    strInnerHtml = strInnerHtml +"<input class=' x-form-text x-form-field' type='text' name='txtPlGlStart"+ intIndex + "' id='txtPlGlStart"+ intIndex + "' value='' style='text-transform: uppercase;width:76%' maxlength=12 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='blockNonNumbers(this, event, false, false);fnChangedRecord("+ intIndex +");' >"
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick=\"fnGlCodes('txtPlGlStart"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='plGL'/>')\" style='cursor:pointer;' >";     
    td4.innerHTML= strInnerHtml;
    strInnerHtml = '';
    strInnerHtml = strInnerHtml +"<input class=' x-form-text x-form-field' type='text' name='txtPlGlEnd"+ intIndex + "' id='txtPlGlEnd"+ intIndex + "' value='' style='text-transform: uppercase;width: 76%' maxlength=12 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='blockNonNumbers(this, event, false, false);fnChangedRecord("+ intIndex +");' >"
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick=\"fnGlCodes('txtPlGlEnd"+ intIndex + "', '', 'txtCountry', 'txtLeBook','<message:message code='plGL'/>')\" style='cursor:pointer;' >";     
    td5.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAccrualStatus"+ intIndex + "' id='lstAccrualStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListAccrualStatus.size(); intidx++){%>
    	<%NumSubTabVb numSubTabVb = (NumSubTabVb) arrListAccrualStatus.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=numSubTabVb.getNumSubTab()%>' ><%=numSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + "</select>";
	td6.innerHTML= strInnerHtml;
	
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstMergeTableStatus"+ intIndex + "'  id='lstMergeTableStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListCcyPairingsStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListCcyPairingsStatus.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";    
    td7.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;
	    //Maker
    td9.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td10.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td11.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+")' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td11.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
    }
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	e1.appendChild(td9);
	e1.appendChild(td10);
	e1.appendChild(td11);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#'+intIndex+'').length > 0){
			$('#gridtableID > tbody > tr#'+intIndex+'').html(td1);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td2);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td3);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td4);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td5);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td6);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td7);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td8);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td9);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td10);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td11);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}
 }
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmMergeTable.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	  intidx = intidx + 1;
      addControls(intidx-1,false,true);
      $(function() {
      	$('.effictiveDate').datepick();
      });
	  document.frmMergeTable.htxtoffset.value = intidx ;
	  elename = "htxtrecordflag" + (intidx-1);
	  document.getElementById(elename).value = '0';
		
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
	    table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
}
function fnCheckAll(chkAllName){
	var eles =document.getElementsByTagName('input');
	var flag=false;
	for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,3) !='chk' || eles[i].name == 'chkAll'){
			continue;
		}
		eles[i].checked=document.getElementById(chkAllName).checked;
	} 	
}  
function changeAddImage(index){
	/* var Obj =  document.getElementById('imgAddCtrl'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function navPage(d){
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	fnSubmitForm("queryMergeTable.html","frmMergeTable");
}
function enableFormItems(booleanValue){
	var limit = document.frmMergeTable.elements.length;
	for (i=0;i<limit;i++) {
		document.frmMergeTable.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmMergeTable.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){			
		changeAddImage(intidx);
	}

}
function fnClearDescription(){
	if (!stringHasValue(document.getElementById('txtBsGl').value)){
		document.getElementById('txtBsGlDescription').value = '';
	}
}
$(document).ready(function(){
	var cenH=$('#center').parent().height();
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	
	if($('#tableID').length>0){
		tabH=$('#tableID').height()+22;
	}
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	if($('#divMakerVerifier')){
		pagH=$('#divMakerVerifier').height();
	}
	if($('.display > thead > tr').length>0){
		disTabH=$('.display > thead > tr').height();
	}
	
	var dataH=cenH - (tabH + pagH + mvH + disTabH); 
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;
	table=$('.display').dataTable( {
		"scrollY":""+dataH+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
        "columns": [
                  { width: "4%" },
                  { width: "6%" },
                  { width: "10%" },
                  { width: "12%" },
                  { width: "12%" },
                  { width: "17%" },
                  { width: "10%" },
                  { width: "12%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "10%" }
              ]
	     });
		if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
	    }
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
});


</script>
<form method="POST" name="frmMergeTable" id="frmMergeTable">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=mergeTableList.size()%>">
	<input type="hidden" name="sequenceMt" id="txtMergeTableSeq" value="<%=vObjMain.getSequenceMt()%>"/>
	<input type="hidden" name="drCrMapping" id="lstDrCrMapping" value="<%=vObjMain.getDrCrMapping()%>"/>
	<input type="hidden" name="plGlStart" id="txtPlGlStart" value="<%=vObjMain.getPlGlStart()%>"/>
	<input type="hidden" name="plGlEnd" id="txtPlGlEnd" value="<%=vObjMain.getPlGlEnd()%>"/>
	<input type="hidden" name="accrualStatus" id="lstAccrualStatus" value="<%=vObjMain.getAccrualStatus()%>"/>
	<input type="hidden" name="mergeStatus" id="lstMergeTableStatus" value="<%=vObjMain.getMergeStatus()%>"/>
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 140px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=vObjMain.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 375px;"
				maxlength="2" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false)" 
				onBlur="return blockNonNumbers(this, event, false, false)">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="bsGl" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="bsGl" style="width: 140px;text-align: left;text-transform: uppercase;"
				maxlength="12" id="txtBsGl" value="<%=vObjMain.getBsGl()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="blockNonNumbers(this, event, false, false); fnClearDescription();">
				<img src="images/nav_screen_23.png" class='magimg' id='imgBsGl' onclick="fnGlCodes('txtBsGl', 'txtBsGlDescription', 'txtCountry', 'txtLeBook', '<message:message code='bsGl' />')"/>				
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="bsGlDescription" style="width: 375px;text-align: left;"
				id="txtBsGlDescription" value="<%=vObjMain.getBsGlDescription()%>" readonly="readonly">
			</td>			
		</tr>
	</table>
	   <table class="display" id="gridtableID" style="width: 100%;!important;">
            <thead>
                <tr>
                
                  
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width:6%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="drCrMapping" />&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:12%" class="ui-state-default" nowrap><message:message code="plGlStart" /></th>
		        <th style="width:12%" class="ui-state-default" nowrap><message:message code="plGlEnd" /></th>
		        <th style="width:17%" class="ui-state-default" nowrap><message:message code="accrualStatus" />&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width:12%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && mergeTableList.size() > 0 ){%>
	document.frmMergeTable.htxtoffset.value = <%=mergeTableList.size()%>
	<%int intidx = 0;
	for(MergeTableVb mergeTableVb : mergeTableList){
		if(intidx > 0){ %> 
<%-- 			changeAddImage('<%=intidx-1%>'); 
 --%>		<%}%>
		<%if(mergeTableVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (mergeTableVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtMergeTableSeq"+<%=intidx%>).value = "<%=mergeTableVb.getSequenceMt() %>";			
			document.getElementById("lstDrCrMapping"+<%=intidx%>).value = "<%=mergeTableVb.getDrCrMapping()%>";
			document.getElementById("txtPlGlStart"+<%=intidx%>).value = "<%=mergeTableVb.getPlGlStart()%>";
			document.getElementById("txtPlGlEnd"+<%=intidx%>).value = "<%=mergeTableVb.getPlGlEnd()%>";
			document.getElementById("lstAccrualStatus"+<%=intidx%>).value = "<%=mergeTableVb.getAccrualStatus()%>";
			document.getElementById("lstMergeTableStatus"+<%=intidx%>).value = "<%=mergeTableVb.getMergeStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=mergeTableVb.getMergeStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=mergeTableVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=mergeTableVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=mergeTableVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=mergeTableVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=mergeTableVb.getMaker()!=0?""+mergeTableVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=mergeTableVb.getVerifier()!=0?""+mergeTableVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=mergeTableVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=mergeTableVb.getMaker()!=0?""+mergeTableVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=mergeTableVb.getVerifier()!=0?""+mergeTableVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
</script>

<div width="100%" id="divMakerVerifier">

	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intRecCount >= 1 && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmMergeTable.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", 'success', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if((vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)) || ("F".equalsIgnoreCase(strSeverity) && actionType!="Clear" && actionType!="Add")){ %>
<script type="text/javascript">
	disableKeyFields(true);
</script>
<%} 

if(vObjMain.getTotalRows() == 12){%>
<script type="text/javascript">
var listSize = document.frmMergeTable.htxtoffset.value;
for (intidx=0 ; intidx < listSize; intidx++){
	changeAddImage(intidx);
}
</script>		
<%}%>
<script type="text/javascript">
	$(function() {
		var intCount = document.frmMergeTable.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			$('.effictiveDate').datepick();
		}		
    });
</script>
<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
	fnUpdateRestrication();
</script>
</form>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code='glMerge' /><message:message code='query' /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if (queryPopupLength>2) { %>
<script>
if( sessionStorage.getItem("popup")!=''){
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	$("#lightcontent").html(sessionStorage.getItem("popup"));
	
	$(".slidingDiv").slideToggle();
    $(this).toggleClass("expanded");
    if(screen.height<=768){
    	$('.white_overlaycontent').toggleClass("expand1");
    }else{
    	$('.white_overlaycontent').toggleClass("expand");
    }
}
</script>
<%}%>
  <script type="text/javascript">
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
  </script>