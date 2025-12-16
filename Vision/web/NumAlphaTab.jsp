<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.AlphaNumTabWb"%>
<%@page import="com.vision.vb.TabVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%/* JSP Variables Initialisation */
	String actionType        = "Clear";
	String strResult         = "";
	String strSeverity       = "";
	String strMkr            = "";
	String strVer            = "";
	String strProfileSetting = "";
	String strMakerName      = "";
	String verifierName	   = "";
	String strModifiedDate   = "";
	String strCreatedDate	   = "";
	ArrayList arrListAlphaNum = null;
	int intMaker    = 0;
	int intVerifier    = 0;
	int intLoop     = 0;
	int intRecCount = 0;
	String strOpenedPopup     = "false";
	int Ctr                   = 0;
	ExceptionCode exceptionCode = null;
	NumSubTabVb vObjNumTab = null;
	NumSubTabVb vObjNumSubTab   = null;
	AlphaSubTabVb vObjAlphaSubTab   = null;
	TabVb vObjMain = new TabVb();
	NumSubTabVb selectNumSubTabVb = new NumSubTabVb();
	AlphaSubTabVb selectAlphaSubTabVb = new AlphaSubTabVb(); 
	ArrayList arrListStatus = null;
	ArrayList arrListRecordIndicator= null;
	ArrayList arrListRecMode = null;
	HttpSession httpses     = null;
	ArrayList arrListMain     = null;
	httpses  = request.getSession();
	String strLastMove     = "";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	boolean isUseQueryCriteria = false;
	ArrayList arrList = null;
	boolean isMaker = false;
	int SubTabCount =0;
	String isVerificationReqd="true"; 
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		arrListAlphaNum = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (arrListAlphaNum != null && arrListAlphaNum.size()>0){
			arrListStatus = (ArrayList) arrListAlphaNum.get(0);
			arrListRecordIndicator = (ArrayList) arrListAlphaNum.get(1);
		}
	}
	if(request.getAttribute("ClearForm") != null){
		vObjMain = (TabVb)request.getAttribute("ClearForm");
	}	
	if("Clear".equalsIgnoreCase(actionType)){
		arrListMain = new ArrayList();
		arrListMain.add(vObjMain);
	}
	if(httpses.getAttribute("AlphaSubTabObject") != null){
		selectAlphaSubTabVb = (AlphaSubTabVb)httpses.getAttribute("AlphaSubTabObject");
	}
	if(httpses.getAttribute("NumSubTabObject") != null){
		selectNumSubTabVb = (NumSubTabVb)httpses.getAttribute("NumSubTabObject");
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (TabVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			arrListMain = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		SubTabCount = arrListMain.size();
		intRecCount =arrListMain.size();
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
		vObjMain = (TabVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType(); 
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
		SubTabCount =arrListMain.size();
	}	
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	int displayMessage = (((index - 1) * intDisplaySize) + 1);
	long dispMsgTot = ((index * intDisplaySize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * intDisplaySize));
	long rowsCount = vObjMain.getTotalRows();
	
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=arrListMain.size()%>';
isSpecialScreen = true;
isReadonly = '<%=vObjMain.getReadOnly()%>';
mainMaker = '<%=vObjMain.getMaker()%>';
var intInitIndex = <%if(SubTabCount<=0){%>0<%}else{%><%=SubTabCount > intDisplaySize ? intDisplaySize : SubTabCount-1 %><%}%>;
window.history.forward(-1); 
var strMode     = "";
var strMkrName  = ""; 
var strVerName  = "";
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
function disableKeyFields(booleanVal){
	document.frmNumTabProc.txtNumTab.disabled = booleanVal;
	document.getElementById("lstatnt").disabled = booleanVal;
	$('#lstatnt').trigger("liszt:updated");
	document.getElementById("lstRecordIndicator").disabled = booleanVal;
	$('#lstRecordIndicator').trigger("liszt:updated");
	for (idx = 0 ; idx <= intInitIndex ; idx++){
		if($('#htxtnewflag'+idx).val()!="true"){
			document.getElementById("txtSubTab" + idx).disabled = booleanVal;
			document.getElementById("lstRecordIndicator" + idx).disabled = booleanVal;
			$('#lstRecordIndicator'+ idx).trigger("liszt:updated");
		}
	}
 }
function fnSubmitAtNt(){
	disableKeyFields(false);
	enableFormItems(false);
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	document.getElementById("txtMainPageInternalStatus").value = 0;
	document.getElementById("txtMainPageCurrentPage").value = 0;
	document.getElementById("txtMainPageTotalRows").value = 0;
	fnSubmitForm("queryAlphaNumTab.html","frmNumTabProc");
}
function fnChkUnChkAll(){
    var intCount =document.frmNumTabProc.elements.length;
	if (document.frmNumTabProc.htxtChkAll.value == "false")
		document.frmNumTabProc.htxtChkAll.value = "true";
	else
		document.frmNumTabProc.htxtChkAll.value = "false";
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmNumTabProc.elements[intLoop].name.substring(0,3) == "chk"){
			if ( document.frmNumTabProc.htxtChkAll.value == "true")
				document.frmNumTabProc.elements[intLoop].checked = true;
			else
				document.frmNumTabProc.elements[intLoop].checked = false;
		}
	}
}
function fnValidateChildRecord(intIndex){
	if ( document.getElementById("txtSubTab" + intIndex).value == ""){
		showAlert("<message:message code='subTab' javaScriptEscape='true' />", "<message:message code='alertSubTab' javaScriptEscape='true' />", 'error', 'txtSubTab'+intIndex);
 		return false;
 	}
	if ( trim(document.getElementById("txtSubDesc" + intIndex).value) == ""){
		showAlert("<message:message code='subTabDescription' javaScriptEscape='true' />", "<message:message code='alertSubTabDescription' javaScriptEscape='true' />", 'error', 'txtSubDesc'+intIndex);		
 		return false;
 	}
	if ( document.getElementById("lstStatus" + intIndex).value == "-1"){
		document.getElementById("lstStatus" + intIndex).value = 0;
		$('#lstStatus'+ intIndex).trigger("liszt:updated");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function  addControls(intIndex,aEnable,enableAddRow){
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
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td9.align='center';
	td1.innerHTML= '<input class="checkbox" type="checkbox" name="chk' + intIndex + '" id="chk' + intIndex + '" >';
	if (document.frmNumTabProc.lstatnt.selectedIndex == 0){
		td2.innerHTML='<input class=" x-form-text x-form-field"  type="text"  name="txtSubTab' + intIndex + '" id="txtSubTab' + intIndex + '" size=6 maxlength=4 onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="blockNonNumbers(this, event, false, false);fnChangedRecord('+ intIndex +');"  style="text-align: right;width:95%">';
	}else{
		td2.innerHTML='<input class=" x-form-text x-form-field"  type="text"  name="txtSubTab' + intIndex + '" id="txtSubTab' + intIndex + '" size=20 maxlength=10 onkeypress="return fnEnterAlphaNumber(event,this);" onBlur="fnEnterAlphaNumber(event,this);fnChangedRecord('+ intIndex +');" style="width :95%;text-transform: uppercase">';	
	}
	td3.innerHTML='<input  class=" x-form-text x-form-field"  type="text" name="txtSubDesc' + intIndex + '" id="txtSubDesc' + intIndex + '" size="80" maxlength="45" onBlur="fnChangedRecord('+ intIndex +');" style="width :97%;">';
	
	str = '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="Y">';
	str = str + " <input type='hidden' id='htxtnewflagNumAlpha" + intIndex + "' value='true' >";
	str = str + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
	str = str + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
	str = str + " <input type='hidden' id='htxtdatabasestatus" + intIndex + "' value='0' >";
	str = str + " <input type='hidden' id='htxtdatabaserecordindicator" + intIndex + "' value='-1' >";
	str = str + " <input type='hidden' name='htxtDateCreated" + intIndex + "' id='htxtDateCreated" + intIndex + "'>";
	str = str + " <input type='hidden' id='htxtstatus" + intIndex + "' value='-1'>";
	str = str + "<select class='chosen-select' style='width :100%;' name='lstStatus" + intIndex + "' id='lstStatus" + intIndex + "' maxlength=10 size=1 onchange='fnChangedRecord("+ intIndex +");'>";
	str = str + " <option selected value=-1><message:message code="select" /></option>";
	<% for (int intidx = 0; intidx < arrListStatus.size(); intidx++){%>
	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListStatus.get(intidx);%>
			str = str + " <option   value = <%=frNumTab.getNumSubTab()%> >  <%=frNumTab.getDescription().trim()%></option>";
	<%}%>
	str = str + " </select>";
	td4.innerHTML= str;
    str = "<select class='chosen-select' style='width :100%;' id='lstRecordIndicator" + intIndex + "' name='lstRecordIndicator" + intIndex + "'  size='1' onchange='fnChangedRecord("+ intIndex +");'>";
	str = str + "<option selected value='-1'><message:message code="select" /></option>";
	<% for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++){
		vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr); %>
		str = str + "<option value = <%=vObjNumTab.getNumSubTab()%> ><%=vObjNumTab.getDescription().trim()%></option>";
	<%}%>
	str = str + "</select>";
	td5.innerHTML= str;
	//Maker
    td6.innerHTML=  " <label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td7.innerHTML =   " <label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if((aEnable == true || aEnable == "true") && "<%=isVerificationReqd%>" == "true")
    	td8.innerHTML = "<a href='#'  onclick='javascript:fnReviewView("+intIndex+");fnRevDrag();' name='Review"+intIndex+"' style='color:#4D6096;text-decoration:underline;'> <message:message code='view' /> </a>";
   else
    	td8.innerHTML= "<a  style='color: gray;'> <message:message code='view' /> </a>";
   	td9.innerHTML = str;
	e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);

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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }

function fnExtraRecAdder(Obj){
 	elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmNumTabProc.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnValidateChildRecord(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmNumTabProc.htxtoffset.value = intidx;
	document.frmNumTabProc.htxtcount.value = intidx;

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
function changelstOption(lstObject){
	fnSubmitForm("clearAlphaNumTab.html","frmNumTabProc");
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
   <%if(!"Clear".equalsIgnoreCase(actionType) && !"".equalsIgnoreCase(strResult)){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		$('#txtNumSubTab').removeAttr('disabled');
		$('#gridtableID > input[type=text]').removeAttr('disabled');
		$('#lstatnt').removeAttr('disabled');
		fnClickYes();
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
	
	document.getElementById('txtNumSubTab').value = document.getElementById('txtSubTab0').value;
	document.getElementById('txtDescription').value = document.getElementById('txtSubDesc0').value;
	document.getElementById('lstNumSubTabStatus').value = document.getElementById('lstStatus0').value;

	document.getElementById('lstAlphaSubTabStatus').value = document.getElementById('lstStatus0').value;
	document.getElementById('txtAlphaSubTab').value = document.getElementById('txtSubTab0').value;
	document.getElementById('lstSubRecordIndicator').value = document.getElementById('lstRecordIndicator0').value;

	var queryString='';
	queryString = $("#frmNumTabProc").serialize();
    if(ajx_req1){
		ajx_req1.abort();
   	}
  	  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAlphaNumTab.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
 	  		document.getElementById('lightcontent').style.display='none';
			document.getElementById('fadecontent').style.display='none';	
          	showProgressBar();
         }, complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontent').style.display='block';
			document.getElementById('fadecontent').style.display='block';		
         },
	 	  success: function(output) {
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
	var tab = '';
	var subTab = '';
	var tabType = '';
	
	if(document.getElementById('lstatnt')){
		tabType=document.getElementById('lstatnt').value;
	}	
	if(document.getElementById('txtNumTab')){
		tab=document.getElementById('txtNumTab').value;
	}
	if(document.getElementById('txtSubTab'+intIndex)){
		subTab=document.getElementById('txtSubTab'+intIndex).value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'tab='+tab;
	queryString=queryString+'&subTab='+subTab;
	queryString=queryString+'&requestType='+tabType;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAlphaNumSubTab.html?'+queryString,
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

function fnReview(){
	var tab = '';
	var tabType = '';
	
	if(document.getElementById('lstatnt')){
		tabType=document.getElementById('lstatnt').value;
	}	
	if(document.getElementById('txtNumTab')){
		tab=document.getElementById('txtNumTab').value;
	}
	var queryString='';
	queryString=queryString+'tab='+tab;
	queryString=queryString+'&requestType='+tabType;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAlphaNumTab.html?'+queryString,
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
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
}
function fnValidateNumSubTab(operation, isAddOperation){
	var flag = false;
	var intCount = document.frmNumTabProc.htxtoffset.value;
	array = new Array();
	for (intidx=0 ; intidx < intCount ; intidx++){
			array.push(document.getElementById("txtSubTab" + intidx).value);
			for(var i=0;i<array.length;i++){
			 for(var j=i+1;j<=array.length;j++){
				if(array[i]==array[j]){
					showAlert("<message:message code='subTab' javaScriptEscape='true' />", "<message:message code='alertAlreadyPresentSubTabValue' javaScriptEscape='true' />", 'error', '');
					return false;
				}
			 }
			}
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			var recIndictor = document.getElementById('lstRecordIndicator'+intidx).value
			var status = document.getElementById('lstStatus'+intidx).value;
			var dbstatus = document.getElementById('htxtdatabasestatus'+intidx).value;
			if (document.getElementById('txtSubTab'+intidx).value == ""){
				showAlert("<message:message code='subTab' javaScriptEscape='true' />", "<message:message code='alertSubTab' javaScriptEscape='true' />", 'error', 'txtSubTab'+intidx);				
				return false;
			}
			if (document.getElementById('txtSubDesc'+intidx).value == ""){
				showAlert("<message:message code='subTabDescription' javaScriptEscape='true' />", "<message:message code='alertSubTabDescription' javaScriptEscape='true' />", 'error', 'txtSubDesc'+intidx);
				return false;
			}
			if (status == -1 || status == '-1'){
				document.getElementById('lstStatus'+intidx).value = 0;
			}
			if(operation == 'Modify'){
				if(dbstatus == 9 && status == 9){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstStatus'+intidx);					
					return false;
				}
				if(recIndictor == 3){
					showAlert("<message:message code='recordIndicator' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', '');
					return false;
				}
				if(status == 9 && (recIndictor == 0 || recIndictor != -1)){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstStatus'+intidx);
					return false;
				}
				if ((!(dbstatus == 0)) && (!(status == 0))){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstStatus'+intidx);
					return false;
				}
				if(recIndictor == 2 && (status == 1 || status == 9 || status == 2) && pVerification){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstStatus'+intidx);
					return false;
				}
				if(recIndictor == -1 && $('#lstStatus'+intidx).val() != 0){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstStatus'+intidx);
					return false;
				}
			}else if(operation == 'Approve'){
				if(document.getElementById('htxtMaker'+intidx).value == currentMaker){
					showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertMakercannotapprove' javaScriptEscape='true' />", 'error', '');					
					return false;
				}
				if(recIndictor == 0){
					showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeApproved' javaScriptEscape='true' />", 'error', '');					
					return false;
				}
				if(recIndictor == 2 && (status == 1 || status == 9 || status == 2) && pVerification){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstStatus'+intidx);
					return false;
				}
			}else if(operation == 'Delete'){
				if(dbstatus == 9){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstStatus'+intidx);
					return false;
				}
				if ((!(dbstatus == 0)) && (!(status == 0))){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstStatus'+intidx);
					return false;
				}
				if(recIndictor != 0){
					showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertOnlyApprovedRecordsCanBeDeleted' javaScriptEscape='true' />", 'error', '');
					return false;
				}			
			}else if(operation == 'Reject'){
				if(recIndictor == 0){
					showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeRejected' javaScriptEscape='true' />", 'error', '');
					return false;
				}
				if ((!(dbstatus == 0)) && (!(status == 0))){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRejectallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstStatus'+intIndex);
					return false;
				}
			}
		}
	}
	var maker = '<%=vObjMain.getMaker()%>'; 
	if(flag == false && operation == 'Approve'){
		if(maker == currentMaker){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertMakercannotapprove' javaScriptEscape='true' />", 'error', '');
			return false;
		}
	}
	 var recordIndi = '<%=vObjMain.getRecordIndicator()%>';
	if('Add' != operation && 'Modify' != operation && 'Delete' != operation){
		if(!flag && recordIndi == 0 && 'Delete' != operation){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertSelectAnyPendingSubTabRecordsTo' javaScriptEscape='true' />"+operation, 'error', '');			
			return false;
		}
		var pendCnt =  '<%=vObjMain.getPendingRecordsCount()%>';
        if(!flag && pendCnt != 0){
        	var userSelectedValue = false;
        	$.msgBox({
        		title:"<message:message code='error' javaScriptEscape='true' />",
        	    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+operation+" <message:message code='theTabAndAllTheSubTabRecords' javaScriptEscape='true' />?",
        	    type: "confirm",
        	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
        	    success: function (result) {
        	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
        	        	afterConfirm(operation);
        	        }
        	    }
        	});
			return false;
        }
	}
	if(operation == 'Delete'){
		var totRecordsCount =  '<%=vObjMain.getTotalRows()%>';
		if(!flag && recordIndi == 0 && totRecordsCount > 0){
        	$.msgBox({
        		title:"<message:message code='error' javaScriptEscape='true' />",
        	    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+operation+" <message:message code='theTabAndAllTheSubTabRecords' javaScriptEscape='true' />?",
        	    type: "confirm",
        	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
        	    success: function (result) {
        	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
        	        	afterConfirm(operation);
        	        }
        	    }
        	});        	
			return false;
		}	
	} 
	if(!flag && 'Add' == operation){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='youMustAddAtLeastOneSubTabRecord' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	return true;
}
function afterConfirm(operation){
	if(operation == 'Reject'){
		fnSubmitForm("rejectAlphaNumTab.html","frmNumTabProc");
	}else if(operation == 'Approve'){
		fnSubmitForm("approveAlphaNumTab.html","frmNumTabProc");
	}else{
		fnSubmitForm("deleteAlphaNumTab.html","frmNumTabProc");
	}
	
}
function fnValidate(operation, isAddOperation){
	if (trim(document.frmNumTabProc.txtNumTab.value) ==""){
		showAlert("<message:message code='tab' javaScriptEscape='true' />", "<message:message code='alertTab' javaScriptEscape='true' />", 'error', 'txtNumTab');
		return false;
	}
	if (trim(document.frmNumTabProc.txtNumDesc.value) ==""){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", 'error', 'txtNumDesc');		
		return false;
	}
	if(!fnValidateNumSubTab(operation,isAddOperation)){
		return false;
	}
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addAlphaNumTab.html","frmNumTabProc");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyAlphaNumTab.html","frmNumTabProc");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteAlphaNumTab.html","frmNumTabProc");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		document.frmNumTabProc.action="rejectAlphaNumTab.html";
		fnSubmitForm();
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveAlphaNumTab.html","frmNumTabProc");
	}
}

function showControler(operation){
	if (trim(document.frmNumTabProc.txtNumTab.value) ==""){
		alert("Please enter Tab value.");
		document.frmNumTabProc.txtNumTab.focus();
		return false;
	}
	if (trim(document.frmNumTabProc.txtNumDesc.value) ==""){
		alert("Please enter Description.");
		document.frmNumTabProc.txtNumDesc.focus();
		return false;
	}
	if(operation == 'Add'){
		fnSubmitForm("addAlphaNumTab.html","frmNumTabProc");
	}else if(operation == 'Modify'){
		fnSubmitForm("modifyAlphaNumTab.html","frmNumTabProc");
	}else if(operation == 'Delete'){
		fnSubmitForm("deleteAlphaNumTab.html","frmNumTabProc");
	}else if(operation == 'Reject'){
		fnSubmitForm("rejectAlphaNumTab.html","frmNumTabProc");
	}else if(operation == 'Approve'){
		fnSubmitForm("approveAlphaNumTab.html","frmNumTabProc");
	}else{
		alert(operation+" Not been implemented");
	}
    if (fnChildValidation(operation) == false)
      	return false;	
	disableKeyFields(false);
	document.frmNumTabProc.method="POST";
	document.frmNumTabProc.submit();	
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearAlphaNumTab.html","frmNumTabProc");
}
function navPageMain(d){
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.frmNumTabProc.txtMainPageCurrentPage.value = start;
	document.frmNumTabProc.txtMainPageInternalStatus.value = start;
	fnSubmitForm("queryAlphaNumTab.html","frmNumTabProc");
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
function enableFormItems(booleanValue){
	var limit = document.frmNumTabProc.elements.length;
	for (i=0;i<limit;i++) {
		document.frmNumTabProc.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmNumTabProc.htxtoffset.value;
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
                  { width: "3%" },
                  { width: "15%" },
                  { width: "28%" },
                  { width: "10%" },
                  { width: "15%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" }
              ]
	     });
		if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
	    }
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
    
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
});
</script>
<div id="center">
<form name="frmNumTabProc" id="frmNumTabProc" method="POST">
<input type = "hidden" name = "htxtcount" value="<%=SubTabCount%>">
<input type= "hidden" name="htxtoffset" value="<%=arrListMain.size()%>">
<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
<input type="hidden" name="numSubTab" id="txtNumSubTab" value="<%= selectNumSubTabVb.getNumSubTab()%>"/>
<input type="hidden" name="description" id="txtDescription" value="<%= selectNumSubTabVb.getDescription()%>"/>
<input type="hidden" name="numSubTabStatus" id="lstNumSubTabStatus" value="<%= selectNumSubTabVb.getNumSubTabStatus()%>"/>
<input type="hidden" name="subRecordIndicator" id="lstSubRecordIndicator" value="<%= selectNumSubTabVb.getRecordIndicator()%>"/>
<input type="hidden" name="alphaSubTabStatus" id="lstAlphaSubTabStatus" value="<%= selectAlphaSubTabVb.getAlphaSubTabStatus()%>"/>
<input type="hidden" name="alphaSubTab" id="txtAlphaSubTab" value="<%= selectAlphaSubTabVb.getAlphaSubTab()%>"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID" >
	<tr>
		<td style="width:120px;"><message:message code="recordIndicator" /></td>
		<td>
		  <select id="lstRecordIndicator" name="recordIndicator"  style="width:158px;" size="1" class='chosen-select'>
           <option selected="selected"  value="-1"><message:message code="select" /></option>
           <% for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
				if("numTab".equalsIgnoreCase(vObjMain.getRequestType())){
					if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
           <option selected="selected" value = "<%=vObjNumTab.getNumSubTab()%>" > <%=vObjNumTab.getDescription().trim()%></option>
           <%}else{%>
           <option  value = "<%=vObjNumTab.getNumSubTab()%>" > <%=vObjNumTab.getDescription().trim()%></option>
           <%}}else{if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
           <option selected="selected" value = "<%=vObjNumTab.getNumSubTab()%>" > <%=vObjNumTab.getDescription().trim()%></option>
           <%}else{%>
           <option  value = "<%=vObjNumTab.getNumSubTab()%>" > <%=vObjNumTab.getDescription().trim()%></option>
           <%}}}%>
         </select>
		</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="tab" />&nbsp;<font color="#FF0000">*</font></td>
			<td id="tdID">
				 <%int strType= ("numTab".equalsIgnoreCase(vObjMain.getRequestType())? vObjMain.getTab()  : vObjMain.getTab()); %>
     				<input class=" x-form-text x-form-field"  type="text"  id="txtNumTab" name="tab" value="<%=  strType==0 ?"":strType %>" size="4" maxlength="4"
     				onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
     				style="text-align: right;width:150px">
			</td>
			<td id="tdID">&nbsp;<message:message code="description" />&nbsp;</td>
			<td id="tdID" style="width:38%">
				 <input class=" x-form-text x-form-field"  type="text"  id="txtNumDesc" name="tabDescription" value="<%=vObjMain.getTabDescription()%>" size="45" maxlength="45"  style="width:370px">
			</td>
			<td id="tdID">
				<select style="width:158px;" id="lstatnt" name="requestType"  onChange="changelstOption(this)" class='chosen-select'>
		    	<%if("numTab".equalsIgnoreCase(vObjMain.getRequestType())){ %>
			        <option  selected="selected"  value="numTab"> Num Tab </option>
			      	<option  value="alphaTab"> Alpha Tab </option>
			     <%}else{ %>
			        <option  value="numTab"> Num Tab </option>
			      	<option  selected="selected" value="alphaTab"> Alpha Tab </option>
			     <%} %>
			    </select>
			</td>
		</tr>
	</table>
	<div>
	   <table class="display" id="gridtableID">
           <thead>
              <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width:15%" class="ui-state-default" nowrap><message:message code="subTab" />&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:28%" class="ui-state-default" nowrap><message:message code="description" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="status" /></th>
		        <th style="width:15%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="verifier" /></th>  
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="review" /></th>
	          </tr>
           </thead>
        <tbody>
		</tbody>
</table>
</div>
<script>
<% if(  actionType.equalsIgnoreCase("Clear") == false && arrListMain.size()>0 && exceptionCode.getErrorCode()!=41){%>
	document.frmNumTabProc.htxtcount.value = "<%=SubTabCount%>";
	<%for (intLoop=0; intLoop < SubTabCount; intLoop++){
		 if(intLoop >0){ %> 
<%-- 		 changeAddImage('<%=intLoop-1%>'); 
 --%>		 <%}if ("numTab".equalsIgnoreCase(vObjMain.getRequestType()) == true) {
					NumSubTabVb dObjNumSub = (NumSubTabVb) arrListMain.get(intLoop);%>
		        	<%if(dObjNumSub.getRecordIndicator() == 1){
						if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
							addControls(<%=intLoop%>,false,false);
						<%}else{%>
						addControls(<%=intLoop%>,true,true);
						<%}%>
					<%}else{%>
						addControls(<%=intLoop%>,false,true);
					<%}%>
		        	<%if (dObjNumSub.isChecked()){%>
		        		document.getElementById("chk" + <%=intLoop%>).checked  = true;
		        	<%}%>
		        		document.getElementById("txtSubTab" + <%=intLoop%>).value  = "<%=dObjNumSub.getNumSubTab()%>";
		        	<%if (dObjNumSub.getDescription().trim().indexOf("'") >= 0 ) {%>
		        		document.getElementById("txtSubDesc" + <%=intLoop%>).value  = "<%=dObjNumSub.getDescription().trim()%>";
		        	<%}else if (dObjNumSub.getDescription().trim().indexOf("\"") >= 0) {%>
		        		document.getElementById("txtSubDesc" + <%=intLoop%>).value  = '<%=dObjNumSub.getDescription().trim()%>';
		        	<%}else {%>
		        		document.getElementById("txtSubDesc" + <%=intLoop%>).value  = "<%=dObjNumSub.getDescription().trim()%>";
		        	<%}%>
		        		document.getElementById("lstStatus" + <%=intLoop%>).value   = "<%=dObjNumSub.getNumSubTabStatus()%>";
		        	<%if (actionType.equals("Clear") != true && actionType.length() != 0 && dObjNumSub.getRecordIndicator()!=-1){%>
            				document.getElementById("lstRecordIndicator"+<%=intLoop%>).value = "<%=dObjNumSub.getRecordIndicator()%>";
					<%}%>
					document.getElementById("txtMaker" + <%=intLoop%>).innerHTML = "<%=dObjNumSub.getMaker()!=0?""+dObjNumSub.getMaker():""%>";
					document.getElementById("txtVerifier" + <%=intLoop%>).innerHTML = "<%=dObjNumSub.getVerifier()!=0?""+dObjNumSub.getVerifier():""%>";
					document.getElementById("htxtdatabasestatus" + <%=intLoop%>).value = "<%=dObjNumSub.getNumSubTabStatus()%>";
		        	document.getElementById("htxtdatabaserecordindicator" + <%=intLoop%>).value = "<%=dObjNumSub.getRecordIndicator()%>";
		        	document.getElementById("htxtstatus" + <%=intLoop%>).value         = "<%=dObjNumSub.getInternalStatus()%>";
		        	document.getElementById("htxtnewflag" + <%=intLoop%>).value = "N";
					document.getElementById("htxtDateCreated" + <%=intLoop%>).value = "<%=dObjNumSub.getDateCreation()%>";
					document.getElementById("txtSubTab" + <%=intLoop%>).disabled  = true;
					document.getElementById("htxtnewflagNumAlpha" + <%=intLoop%>).value  = "<%=dObjNumSub.isNewRecord()%>";
			        document.getElementById("htxtMaker" + <%=intLoop%>).value =  "<%=dObjNumSub.getMaker()!=0?""+dObjNumSub.getMaker():""%>";
			        document.getElementById("htxtVerifier" + <%=intLoop%>).value = "<%=dObjNumSub.getVerifier()!=0?""+dObjNumSub.getVerifier():""%>";
				<%}else{
					AlphaSubTabVb dObjAlphaSub = (AlphaSubTabVb) arrListMain.get(intLoop);%>
		        	<%if(dObjAlphaSub.getRecordIndicator() == 1){
						if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
							addControls(<%=intLoop%>,false,false);
						<%}else{%>
						addControls(<%=intLoop%>,true,true);
						<%}%>
					<%}else{%>
						addControls(<%=intLoop%>,false,true);
					<%}%>
		        	<%if (dObjAlphaSub.isChecked()){%>
		        		document.getElementById("chk" + <%=intLoop%>).checked  = true;
		        	<%}%>
		        	document.getElementById("txtSubTab" + <%=intLoop%>).value  = "<%=dObjAlphaSub.getAlphaSubTab().trim().length() <=0 ? "" : dObjAlphaSub.getAlphaSubTab().trim()%>";
		        	<%if (dObjAlphaSub.getDescription().trim().indexOf("'") >= 0) {%>
		        		document.getElementById("txtSubDesc" + <%=intLoop%>).value  = "<%=dObjAlphaSub.getDescription().trim()%>";
		        	<%} else if (dObjAlphaSub.getDescription().trim().indexOf("\"") >= 0) {%>
		        		document.getElementById("txtSubDesc" + <%=intLoop%>).value  = '<%=dObjAlphaSub.getDescription().trim()%>';
		        	<%}else {%>
		        		document.getElementById("txtSubDesc" + <%=intLoop%>).value  = "<%=dObjAlphaSub.getDescription().trim()%>";
		        	<%}%>
	        		document.getElementById("lstStatus" + <%=intLoop%>).value   = "<%=dObjAlphaSub.getAlphaSubTabStatus()%>";
            			<%if (actionType.equals("Clear") != true && actionType.length() != 0 && dObjAlphaSub.getRecordIndicator()!=-1){%>
             			document.getElementById("lstRecordIndicator" + <%=intLoop%>).value = "<%=dObjAlphaSub.getRecordIndicator()%>";
					<%}%>
					document.getElementById("txtMaker" + <%=intLoop%>).innerHTML = "<%=dObjAlphaSub.getMaker()!=0?""+dObjAlphaSub.getMaker():""%>";
					document.getElementById("txtVerifier" + <%=intLoop%>).innerHTML = "<%=dObjAlphaSub.getVerifier()!=0?""+dObjAlphaSub.getVerifier():""%>";
					document.getElementById("htxtdatabasestatus" + <%=intLoop%>).value = "<%=dObjAlphaSub.getAlphaSubTabStatus()%>";
		        	document.getElementById("htxtdatabaserecordindicator" + <%=intLoop%>).value = "<%=dObjAlphaSub.getRecordIndicator()%>";
		        	document.getElementById("htxtstatus" + <%=intLoop%>).value         = "<%=dObjAlphaSub.getInternalStatus()%>";
		        	document.getElementById("htxtnewflag" + <%=intLoop%>).value = "N";
					document.getElementById("htxtDateCreated" + <%=intLoop%>).value = "<%=dObjAlphaSub.getDateCreation()%>";
					document.getElementById("txtSubTab" + <%=intLoop%>).disabled  = true;
					document.getElementById("htxtnewflagNumAlpha" + <%=intLoop%>).value  = "<%=dObjAlphaSub.isNewRecord()%>";
			        document.getElementById("htxtMaker" + <%=intLoop%>).value =  "<%=dObjAlphaSub.getMaker()!=0?""+dObjAlphaSub.getMaker():""%>";
			        document.getElementById("htxtVerifier" + <%=intLoop%>).value = "<%=dObjAlphaSub.getVerifier()!=0?""+dObjAlphaSub.getVerifier():""%>";						
		<%}%>
		<%}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
   </script>

<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
	
<%if( "numTab".equalsIgnoreCase(vObjMain.getRequestType()) && "S".equalsIgnoreCase(strSeverity)){ %>
<%if ( SubTabCount > 0  && !"Result".equalsIgnoreCase(actionType)){%>
	 	<hr id="hrcol">

	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
  	<tr>
   	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
   	</td>
   	<%if(index > 1){%>
   		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
   		<img id = "imgprevious" onclick="navPageMain(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
   		</td>
   	<%}else{%>
   		<td width="100" class="rgt" style="visibility:visible;" >
   		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
   		</td>
   	<%}if ((index * intDisplaySize) < totalRows){%>
   		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
   		<img id = "imgprevious" onclick="navPageMain(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext"/>" style="cursor:hand;">
   		</td>
   	<%}else{%>
   		<td width="100" class="left" style="visibility:visible;" >
   		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
   		</td>
   	<%}if (intRecCount > intDisplaySize)
	intRecCount = intDisplaySize ;%>
  </tr>
</table>

<%}}else{%>
<%if ( SubTabCount > 0 && !"Result".equalsIgnoreCase(actionType) && "S".equalsIgnoreCase(strSeverity)){%>
	<hr id="hrcol">
	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
  	<tr>
   	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
   	</td>
   	<%if(index > 1){%>
   		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
   		<img id = "imgprevious" onclick="navPageMain(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
   		</td>
   	<%}else{%>
   		<td width="100" class="rgt" style="visibility:visible;" >
   		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
   		</td>
   	<%}if ((index * intDisplaySize) < totalRows){%>
   		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
   		<img id = "imgprevious" onclick="navPageMain(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext"/>" style="cursor:hand;">
   		</td>
   	<%}else{%>
   		<td width="100" class="left" style="visibility:visible;" >
   		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
   		</td>
   	<%}if (totalRows > intDisplaySize)
	intRecCount = intDisplaySize ;%>
  </tr>
</table>
<%}}%>
</div>
</form>

 <%if (actionType.equals("Clear") != true && "numTab".equalsIgnoreCase(vObjMain.getRequestType()) && "S".equalsIgnoreCase(strSeverity) ) { %>
 		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=vObjMain.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=vObjMain.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=vObjMain.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=vObjMain.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}else if (actionType.equals("Clear") != true && "alphaTab".equalsIgnoreCase(vObjMain.getRequestType()) && "S".equalsIgnoreCase(strSeverity)) { %>
 	<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=vObjMain.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=vObjMain.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=vObjMain.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=vObjMain.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>
</div>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
				title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
			document.getElementById("divMakerVerifier1").style.display='none';			
		</script>
<%}}%>
<%if(SubTabCount > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
	<script type="text/javascript">
	disableKeyFields(true);
	</script>
<%}%>
	<script type="text/javascript">
		document.getElementById('idPreviousActionType').value = actionType;
	</script>
<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="alphaNumTab" />&nbsp;&nbsp; <message:message code='review' /></span>
	</div>
	<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="alphaNumTab" />&nbsp;&nbsp; <message:message code='query' /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if (queryPopupLength > 2){  %>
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
    var tab=document.getElementById('txtNumTab').value;
       $("table.display1 > tbody > tr td a#tes").each(function(){
        var tex=$(this).text();
        if(tex==tab){
        	$("table.display1 > tbody > tr#"+tab+"n").css('background-color','#4D6096');
        	$("table.display1 > tbody > tr#"+tab+"n a").css('color','white');
         }
        
       });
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