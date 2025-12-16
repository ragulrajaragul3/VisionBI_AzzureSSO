 <%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.TemplateNameVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@page import="com.vision.util.ValidationUtil"%>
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
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	TemplateNameVb vObjMain = new TemplateNameVb();
	TemplateNameVb vObjMain1 = new TemplateNameVb();
	ExceptionCode exceptionCode = new ExceptionCode();
	ArrayList arrListMenuGroup = null;
	ArrayList<NumSubTabVb> arrListStatus = new ArrayList<NumSubTabVb>();
	ArrayList arrListRecordIndicator = null;
	ArrayList<TemplateNameVb> arrListMain     = new ArrayList<TemplateNameVb>();
	ArrayList<TemplateNameVb> currVersionListArray  = new ArrayList<TemplateNameVb>();
	String currVersion="";
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	 if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			currVersionListArray = (ArrayList) list.get(0);
			currVersion = (String)list.get(1);
		}
	}
	
	if("Clear".equalsIgnoreCase(actionType)){
		arrListMain = new ArrayList();
		vObjMain = new TemplateNameVb();
		arrListMain.add(vObjMain);
	} 
	if(request.getAttribute("templateScreenPopupVersionList") != null){
		System.out.println("templateScreenPopupVersionList");
		List queryList = (ArrayList)request.getAttribute("templateScreenPopupVersionList");
		actionType = (String)queryList.get(0);
		System.out.println("actionType:"+actionType);
		exceptionCode = (ExceptionCode)queryList.get(1);
		currVersionListArray = (ArrayList)queryList.get(2);
		System.out.println("currVersionListArray size:"+currVersionListArray.size());
		vObjMain = (TemplateNameVb)exceptionCode.getOtherInfo();
		System.out.println("vObjMain size:"+vObjMain.getCurrVersionNo());
		arrListMain = (ArrayList)exceptionCode.getResponse();
		System.out.println("arrListMain size:"+arrListMain.size());
		System.out.println("arrListMain :"+arrListMain);
		if(arrListMain!=null){
			intRecCount = arrListMain.size(); 
		}
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		if(arrListMain!=null)
			intRecCount = arrListMain.size();
	}
	 
	if(request.getAttribute("queryTemplateScreenPopupList") != null){
		//System.out.println("queryTemplateScreenPopupList");
		List queryList = (ArrayList)request.getAttribute("queryTemplateScreenPopupList");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		currVersionListArray = (ArrayList)queryList.get(2);
		vObjMain = (TemplateNameVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain!=null){
			intRecCount = arrListMain.size(); 
		}
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		if(arrListMain!=null)
			intRecCount = arrListMain.size();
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
		vObjMain = (TemplateNameVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
	}
	if(request.getAttribute("VersionArrayList") != null){
		List queryList = (ArrayList)request.getAttribute("VersionArrayList");
		currVersionListArray = (ArrayList)queryList.get(0);
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	//String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ intRecCount +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ intRecCount;
	//System.out.println("displayMessage:"+displayMessage);
%>

<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
<%-- dynamicRowsSize = '<%=arrListMain.size()%>'; --%>
var intInitIndex = <%if(intRecCount<=0){%>0<%}else{%><%=intRecCount > intDisplaySize ? intDisplaySize : intRecCount-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	$("#frmGenricBuildsMapping table tbody tr").each(function(i){
		if($('#htxtnewflag'+i).val()!="true"){ 
			$(this).find("td #columnName"+i).attr("disabled", booleanValue);
			$(this).find("td #lstTemplateDesignStatus"+i).attr('disabled', booleanValue).trigger("liszt:updated");
		}
	});
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmGenricBuildsMapping.txtTotalRows.value = 0;
	document.frmGenricBuildsMapping.txtInternalStatus.value = 0;
	fnSubmitForm("templateDesignScreen.html","frmGenricBuildsMapping");
}

function addControls(intIndex,enableErrorDesc,enableAdd){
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
    var td13 = document.createElement('td');
    var td14 = document.createElement('td');
    var td15 = document.createElement('td');
    var td16 = document.createElement('td');
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='right';
    td5.align='left';
    td6.align='left';
    td7.align='right';
    td8.align='right';
    td9.align='right';
    td10.align='center';
    td11.align='right';
    td12.align='left';
    td13.align='left';
    td14.align='center';
    td15.align='center';
    td16.align='center';
    
     if(document.getElementById('txtNewRecord').value !="" && document.getElementById('txtNewRecord').value =="Y"){
		td1.innerHTML=" <input type='checkbox' class='checkbox' data-isNewRec='Yes' name='chk" + intIndex + "' id='chk" + intIndex + "' >";	
	}else{
		td1.innerHTML=" <input type='checkbox' class='checkbox' name='chk" + intIndex + "' id='chk" + intIndex + "' >";
	}  
   // td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    td2.innerHTML=" <input type='text' class='x-form-text x-form-field' style='white-space:nowrap;text-transform: uppercase; width:97%' name='columnName"+intIndex+"' id='columnName"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +"); javascript:{this.value = this.value.toUpperCase(); }' return blockNonNumbers(this, event, true, true); onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td3.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap; width:97%;' name='columnDescription"+intIndex+"' id='columnDescription"+intIndex+"'  onBlur='fnChangedRecord("+ intIndex +"); fnAutoColumID(this);'  onCopy='return false' maxlength='2000' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td4.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap;text-align: right;' readonly name='columnId"+intIndex+"' id='columnId"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='dataType"+ intIndex + "' id='dataType"+ intIndex + "' onChange='fnChangedRecord("+ intIndex +");fnAutoCharUsed(this);' size=1>";
    strInnerHtml = strInnerHtml + "<option value='-1'><message:message code='select' /></option> ";
    strInnerHtml = strInnerHtml + " <option value='BLOB'>BLOB</option>";
    strInnerHtml = strInnerHtml + " <option value='CHAR'>CHAR</option>";
    strInnerHtml = strInnerHtml + " <option value='DATE'>DATE</option>";
    strInnerHtml = strInnerHtml + " <option value='LONG'>LONG</option>";
    strInnerHtml = strInnerHtml + " <option value='NCHAR'>NCHAR</option>";
    strInnerHtml = strInnerHtml + " <option value='NUMBER'>NUMBER</option>";
    strInnerHtml = strInnerHtml + " <option value='VARCHAR2'>VARCHAR2</option>";
    strInnerHtml = strInnerHtml + " <option value='NVARCHAR2'>NVARCHAR2</option>";
    strInnerHtml = strInnerHtml + " </select>";
    td5.innerHTML= strInnerHtml;
    td6.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap; text-transform: uppercase;' readonly name='charUsed"+intIndex+"' id='charUsed"+intIndex+"'  onBlur='fnChangedRecord("+ intIndex +");' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td7.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap;text-align: right;' name='dataLength"+intIndex+"' id='dataLength"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onkeypress='return isNumberKey(event)' maxlength='5' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td8.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap; text-align: right;' readonly name='dataScaling"+intIndex+"' id='dataScaling"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onkeypress='return isNumberKey(event)' maxlength='2' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    /* td9.innerHTML=" <input type='text' style='white-space:nowrap;' name='dataIndex"+intIndex+"' id='dataIndex"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +"); fndataIndexValidation(this);' onkeypress='return isNumberKey(event)' maxlength='1' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />"; */
    td9.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap;' name='dataIndex"+intIndex+"' id='dataIndex"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onkeypress='return isNumberKey(event)' maxlength='1' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td10.innerHTML=" <input type='checkbox' class='checkbox' name='guidelines"+intIndex+"' id='guidelines"+intIndex+"' onClick=\"fnCheckGuideLines('"+intIndex+"');fnChangedRecord("+intIndex+");\" />";
    strInnerHtml=" <select class='chosen-select' style='width:100%' name='mandatoryFlag"+intIndex+"' id='mandatoryFlag"+intIndex+"' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml=strInnerHtml + " 	<option value='-1'><message:message code='select' /></option> ";
    strInnerHtml=strInnerHtml + " 	<option value='1' >Mandatory</option>  ";
    strInnerHtml=strInnerHtml + " 	<option value='2' >Optional</option> ";
    strInnerHtml=strInnerHtml + " </select> ";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="txtGuideLines' + intIndex + '" id="txtGuideLines' + intIndex + '" value="">'; 
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtErroDesc' + intIndex + '" id="htxtErroDesc' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtInternalStaus' + intIndex + '" id="htxtInternalStaus' + intIndex + '" value="">';
    td11.innerHTML = strInnerHtml;
    td12.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap;' name='defaultValues"+intIndex+"' id='defaultValues"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td13.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap;' maxlength='40' name='dataSample"+intIndex+"' id='dataSample"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstTemplateDesignStatus"+ intIndex + "'  id='lstTemplateDesignStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    <% for (int intidx = 0; intidx < arrListStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListStatus.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td14.innerHTML= strInnerHtml;
    td15.innerHTML=" <input type='text' class='clsDatepick x-form-text x-form-field'  style='white-space:nowrap;' maxlength='10' name='effectiveDate"+intIndex+"' id='effectiveDate"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
	if(enableErrorDesc == true || enableErrorDesc =="true"){
		td16.innerHTML=" <a onClick='javascript:fnViewErrorLog("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td16.innerHTML= " <a style='color: gray;'><message:message code='view' /></a>";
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
	e1.appendChild(td12);
	e1.appendChild(td13);
	e1.appendChild(td14);
	e1.appendChild(td15);
	e1.appendChild(td16);
	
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
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td12);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td13);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td14);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td15);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td16);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
 	}
	$('#lstTemplateDesignStatus'+ intIndex).attr('disabled', true).trigger("liszt:updated"); 
	$('.clsDatepick').datepick(); 
 } 
function fnExtraRecAdder(Obj){
	document.getElementById('txtNewRecord').value ="Y";
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.getElementById('htxtoffset').value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
			check = 0;
			if(!fnDoValidate(intidx,'AddRow')){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.getElementById('htxtoffset').value = intidx;
	document.getElementById('txtNewRecord').value ="";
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
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);},200);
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
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmGenricBuildsMapping.columnName.value = document.getElementById('columnName0').value; 
 		document.frmGenricBuildsMapping.columnDescription.value=document.getElementById('columnDescription0').value; 
		document.frmGenricBuildsMapping.columnId.value=document.getElementById('columnId0').value; 
 		document.frmGenricBuildsMapping.dataType.value=document.getElementById('dataType0').value; 
 		document.frmGenricBuildsMapping.charUsed.value=document.getElementById('charUsed0').value; 		
 		document.frmGenricBuildsMapping.dataLength.value=document.getElementById('dataLength0').value; 
 		document.frmGenricBuildsMapping.dataScaling.value=document.getElementById('dataScaling0').value; 
 		document.frmGenricBuildsMapping.dataIndex.value=document.getElementById('dataIndex0').value; 
 		document.frmGenricBuildsMapping.guidelines.value=document.getElementById('guidelines0').value; 
		document.frmGenricBuildsMapping.txtGuideLines.value=document.getElementById('txtGuideLines0').value; 
 		document.frmGenricBuildsMapping.mandatoryFlag.value=document.getElementById('mandatoryFlag0').value; 
		document.frmGenricBuildsMapping.defaultValues.value=document.getElementById('defaultValues0').value; 
		document.frmGenricBuildsMapping.dataSample.value=document.getElementById('dataSample0').value; 
		document.frmGenricBuildsMapping.effectiveDate.value=document.getElementById('effectiveDate0').value; 
		document.frmGenricBuildsMapping.lstTemplateDesignStatus.value=document.getElementById('lstTemplateDesignStatus0').value; 
		document.frmGenricBuildsMapping.htxtErroDesc.value=document.getElementById('htxtErroDesc0').value; 
		document.frmGenricBuildsMapping.htxtInternalStaus.value=document.getElementById('htxtInternalStaus0').value; 
		document.frmGenricBuildsMapping.htxtInternalStaus.value=document.getElementById('htxtInternalStaus0').value; 

		$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("templateDesignScreen.html","frmGenricBuildsMapping");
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
		queryString = $("#frmGenricBuildsMapping").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupGenricBuildsMapping.html?'+queryString,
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
function fnAutoCharUsed(obj){
	var prevVal = $(obj).val(); 
	$(obj).parent().next().next().children().removeAttr('readonly');
	if(prevVal == "BLOB"){
		$(obj).parent().next().next().children().val('');  //For BLOB DataType default value of "Data Length" is ''.
		$(obj).parent().next().next().children().attr('readonly','true');
	}else if(prevVal == "VARCHAR2"){
		$(obj).parent().next().children().val('BYTE');  //For VARCHAR2 DataType default value of "CharUsed" is 'BYTE'.
		$(obj).closest('tr').find('td:eq(7) input').val("");
		$(obj).parent().next().next().children().removeAttr('readonly');
	}else if(prevVal == "NUMBER"){
		$(obj).closest('tr').find('td:eq(7) input').val(5); //For Number DataType default value of "Scaling" is '5'.
		$(obj).parent().next().children().val('');
		$(obj).parent().next().next().children().removeAttr('readonly');
	}else if(prevVal == "DATE"){
		$(obj).closest('tr').find('td:eq(7) input').val(''); 
		$(obj).parent().next().children().val('');
		$(obj).parent().next().next().children().val('');
		$(obj).parent().next().next().children().attr('readonly','true');
	}else{
		$(obj).closest('tr').find('td:eq(7) input').val("");
		$(obj).parent().next().children().val('');
		$(obj).parent().next().next().children().removeAttr('readonly');
	}
}
function fnAutoColumID(obj){
	if($(obj).closest('tr').find('td:eq(3) input')){
		if($(obj).closest('tr').find('td:eq(3) input').val() == "" || $(obj).closest('tr').find('td:eq(3) input').val() === undefined){
			var prevColumnID = parseInt($(obj).closest('tr').prev().find('td:eq(3) input').val());
			$(obj).closest('tr').find('td:eq(3) input').val(prevColumnID+1);
		}
	}
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearGenricBuildsMapping.html","frmGenricBuildsMapping");
}
function fnAdd(){
	if (!stringHasValue(document.getElementById('txtTemplateName').value)){
    	showAlert("<message:message code='templateName' javaScriptEscape='true' />", "<message:message code='alertTemplate' javaScriptEscape='true' />", 'error', 'txtTemplateName'+intIndex);        
		return;
    }
	var intidx;
	var isNew;
	var intCount = document.getElementById('htxtoffset').value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			if(document.getElementById("chk"+intidx).getAttribute("data-isNewRec") == 'Yes'){
				isNew = document.getElementById("chk"+intidx).getAttribute("data-isNewRec");
			}
		}
	}
	if(fnValidate('Add')){
		disableKeyFields(false);
	    $.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
	    content:"<message:message code='alertVersionNoChange' javaScriptEscape='true' />",
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        $.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertTemplateStructureLocation' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "Major" }, { value: "Minor" }],
			    success: function (result) {
			        if (result == "Major") {
			        document.getElementById('txtVersionType').value = "Major";
			        document.getElementById('txtPreviousAction').value = "Add";
			  			fnSubmitForm("addGenricBuildsMapping.html","frmGenricBuildsMapping");
				        //fnSubmitPop("Modify");
				        disableKeyFields(true);
			        }else{
			        document.getElementById('txtVersionType').value = "Minor";
			        document.getElementById('txtPreviousAction').value = "Add";
		  				fnSubmitForm("addGenricBuildsMapping.html","frmGenricBuildsMapping");
				        //fnSubmitPop("Modify");
				        disableKeyFields(true);
			        }
			     }
			   });	
	        }
	    }
	});	
	}
}
function fnCompareDate(myDate){
	var EffectiveDateId = myDate.id;
	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth()+1; //January is 0!
	var yyyy = today.getFullYear();
	var returnval = true;
	if(dd<10){
	    dd='0'+dd;
	} 
	if(mm<10){
	    mm='0'+mm;
	} 
	var today = dd+'-'+mm+'-'+yyyy;
	var effDate = myDate.value; 
		var t1 = today.substr(11,5);
		var t2 = effDate.substr(11,5); 
		var Sdd,Smm,Syy,Edd,Emm,Eyy;
		Syy= today.substr(6,4);
		Smm= today.substr(3,2);
		Sdd= today.substr(0,2);
		Eyy= effDate.substr(6,4);
		Emm= effDate.substr(3,2);
		Edd= effDate.substr(0,2);
		if(Syy > Eyy){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEffectiveDatemustbeGreaterThanorequaltocurrentdate' javaScriptEscape='true' />", "error", ''+EffectiveDateId+'');
			returnval = false;
		}else if(Syy == Eyy && Smm > Emm){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEffectiveDatemustbeGreaterThanorequaltocurrentdate' javaScriptEscape='true' />", "error", ''+EffectiveDateId+'');
			returnval = false;
		}else if(Smm > Emm && Sdd > Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEffectiveDatemustbeGreaterThanorequaltocurrentdate' javaScriptEscape='true' />", "error", ''+EffectiveDateId+'');
			returnval = false;
		}else if(Smm == Emm && Sdd > Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEffectiveDatemustbeGreaterThanorequaltocurrentdate' javaScriptEscape='true' />", "error", ''+EffectiveDateId+'');
			returnval = false;
		}else if(Syy == Eyy && Smm == Emm && Sdd > Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEffectiveDatemustbeGreaterThanorequaltocurrentdate' javaScriptEscape='true' />", "error", ''+EffectiveDateId+'');
			returnval = false;
		}
	return returnval; 
} 
function fnModify(){
	var intidx;
	var isNew;
	var intCount = document.getElementById('htxtoffset').value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			if(document.getElementById("chk"+intidx).getAttribute("data-isNewRec") == 'Yes'){
				isNew = document.getElementById("chk"+intidx).getAttribute("data-isNewRec");
			}
		}
	}
	if(fnValidate('Modify')){
		disableKeyFields(false);
	    $.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
	    content:"<message:message code='alertVersionNoChange' javaScriptEscape='true' />",
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        $.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertTemplateStructureLocation' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "Major" }, { value: "Minor" }],
			    success: function (result) {
			        if (result == "Major") {
			        document.getElementById('txtVersionType').value = "Major";
			        document.getElementById('txtPreviousAction').value = "Modify";
			  			fnSubmitForm("modifyGenricBuildsMapping.html","frmGenricBuildsMapping");
				        //fnSubmitPop("Modify");
				        disableKeyFields(true);
			        }else{
			        document.getElementById('txtVersionType').value = "Minor";
			        document.getElementById('txtPreviousAction').value = "Modify";
		  				fnSubmitForm("modifyGenricBuildsMapping.html","frmGenricBuildsMapping");
				        //fnSubmitPop("Modify");
				        disableKeyFields(true);
			        }
			     }
			   });	
	        }
	    }
	});	
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		disableKeyFields(false);
		   $.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertVersionNoChange' javaScriptEscape='true' />",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        $.msgBox({
				    title:"<message:message code='confirm' javaScriptEscape='true' />",
				    content:"<message:message code='alertTemplateStructureLocation' javaScriptEscape='true' />",
				    type: "confirm",
				    buttons: [{ value: "Major" }, { value: "Minor" }],
				    success: function (result) {
				        if (result == "Major") {
				        document.getElementById('txtVersionType').value = "Major";
				        document.getElementById('txtPreviousAction').value = "Delete";
				        fnSubmitForm("deleteGenricBuildsMapping.html","frmGenricBuildsMapping");
					        disableKeyFields(true);
				        }else{
				        document.getElementById('txtVersionType').value = "Minor";
				        document.getElementById('txtPreviousAction').value = "Delete";
				        fnSubmitForm("deleteGenricBuildsMapping.html","frmGenricBuildsMapping");
					        disableKeyFields(true);
				        }
				     }
				   });	
		        }
		     }
		   });	
	}
}
function fnValidate(operation){
	var flag = false;
	array= new Array();
	var intCount = document.getElementById('htxtoffset').value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx,operation)){return false;};
		}
		array.push(document.getElementById("columnName" + intidx).value);
	}
	if(flag == false){
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertatleastonerow' javaScriptEscape='true' />",
		    type:"error"
		});
		return false;
	}
	return true;
}
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : evt.keyCode; 
   return charCode >= 48 && charCode <= 57;
}	
var array;
function fnDoValidate(intidx,operation){
	   if (document.getElementById('lstTemplateDesignStatus'+ intidx).value=="9" && operation == "Modify"){
			$.msgBox({
			    title:"<message:message code='status' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstTemplateDesignStatus"+ intidx).focus(); }
			});		
			return false;
	    }else if (document.getElementById('lstTemplateDesignStatus'+ intidx).value=="9" && operation == "Delete"){
			$.msgBox({
			    title:"<message:message code='status' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstTemplateDesignStatus"+ intidx).focus(); }
			});		
			return false;
	    
	    }else if (!stringHasValue(document.getElementById('columnName'+ intidx).value)){
			$.msgBox({
			    title:"<message:message code='columnName' />",
			    content:"<message:message code='alertColumnName' />",
			    type:"error",
			    afterClose: function() { document.getElementById("columnName"+ intidx).focus(); }
			});		
			return false;
	    }else if (!stringHasValue(document.getElementById('columnDescription'+ intidx).value)){
			$.msgBox({
			    title:"<message:message code='columnDescription' />",
			    content:"<message:message code='alertColumnDescription' />",
			    type:"error",
			    afterClose: function() { document.getElementById("columnDescription"+ intidx).focus(); }
			});		
			return false;
	    }else if(document.getElementById('dataType'+ intidx).value == "-1" ){
			$.msgBox({
			    title:"<message:message code='dataType' />",
			    content:"<message:message code='alertDataType' />",
			    type:"error",
			    afterClose: function() { 
				  $('#dataType'+intidx).chosen().trigger("liszt:activate");
				  document.getElementById('dataType'+intidx).focus(); }
				});	
			return false;
	    }else if (document.getElementById('dataLength'+ intidx).value =="" && document.getElementById('dataType'+ intidx).value != "DATE" && document.getElementById('dataType'+ intidx).value != "BLOB"){
	        	$.msgBox({ 
	    		    title:"<message:message code='dataLength' />",
	    		    content:"<message:message code='alertDataLength' />",
	    		    type:"error",
	    		    afterClose: function() { document.getElementById("dataLength"+ intidx).focus(); }
	    		});		
	    		return false;
	    }else if(document.getElementById('mandatoryFlag'+ intidx).value == "-1"){
			$.msgBox({
				title:"<message:message code='mandatoryFlag' />",
				content:"<message:message code='alertMandatoryFlag' />",
			    type:"error",
			    afterClose: function() { 
			 	   $('#mandatoryFlag'+intidx).chosen().trigger("liszt:activate");
			   	   	document.getElementById('mandatoryFlag'+ intidx).focus(); 
			   	   }
			});
			return false;
		}else if(document.getElementById('effectiveDate'+ intidx).value =="" ){
			$.msgBox({ 
			    title:"<message:message code='effectiveDate' />",
			    content:"<message:message code='alertEffectiveDate' />",
			    type:"error",
			    afterClose: function() { document.getElementById("effectiveDate"+ intidx).focus(); }
			});		
			return false;
	    }else if(document.getElementById('effectiveDate'+ intidx).value != "" && operation !="AddRow"){
	    	//if(document.getElementById("chk"+intidx).getAttribute("data-isNewRec") == 'Yes'){
	    		 if(document.getElementById('effectiveDate'+ intidx).value){
	   			   var returns = fnCompareDate(document.getElementById('effectiveDate'+ intidx));
	   			   return returns;
	   		  	 }
			//}  
	    } 
		return true;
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function changeAddImage(index){
	var Obj =  document.getElementById('imgAddCtrl'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true;
}
 function navPageMain(d){
	var index = parseInt(document.getElementById("txtInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	fnSubmitForm("templateDesignScreen.html","frmGenricBuildsMapping");
} 
function enableFormItems(booleanValue){
	var limit = document.frmGenricBuildsMapping.elements.length;
	for (i=0;i<limit;i++) {
		document.frmGenricBuildsMapping.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmGenricBuildsMapping.htxtoffset.value;
}
/** Get Guideline from TAMPLATE_DESIGN table **/ 
 function fnCheckGuideLines(idx){ 
	showProgressBar();
	try{
		var temp;
		var t1,t2,t3,t4,t5,t6,t7;
		var guideLines = document.getElementById("txtGuideLines"+idx).value; 
		var popupScrennHeight  = (screen.height/100)*60;
		var sTop  = (screen.height/100)*5;
		var sLeft = (screen.width/100)*15;
		var sWidth = (screen.width/100)*65;
		var refTbl="", refClmn="", refClmnDesc="", refFilter="";
		var ColumnName = $('#columnName'+idx).val();
		$('#lightcontentreviewMapping > div > span > span').html(ColumnName);
		$('#txtRefTable').attr('data-GlnTxtid',"txtGuideLines"+idx);
		if(stringHasValue(guideLines)){
			t1 = guideLines.split("{REF_TABLE:#CONSTANT$@!");
			if(t1 !== undefined && t1 != ""){
			 t2 = t1[1].split("}");
			 	refTbl = t2[0].replace('#','');
				$('#txtRefTable').val(refTbl);
			 }
			 t3 = guideLines.split("{REF_COLUMN:#CONSTANT$@!");
			 if(t3 !== undefined && t3 != ""){
			 t4 = t3[1].split("}"); 
			 	refClmn = t4[0].replace('#','');
				$('#txtRefColumn').val(refClmn);
			 }
			 t5 = guideLines.split("{REF_COLUMNDESC:#CONSTANT$@!");
			 if(t5 !== undefined && t5 != ""){
			 	t6 = t5[1].split("}");
			 	refClmnDesc = t6[0].replace('#','');
			 	$('#txtRefColumnDesc').val(refClmnDesc);
			 }
			 t7 = guideLines.split("{REF_FILTER:#CONSTANT$@!");
			 if(t7 !== undefined && t7 != ""){
				t7[1]=t7[1].replace("}",""); 
				refFilter = t7[1].replace('#','');
				$('#txtRefFilter').val(refFilter);
			 }
				document.getElementById("guidelines" +idx).checked = true; 
				$('#lightcontent').append("<div id='commonOverlay'></div");
				if(document.getElementById('lightcontentreviewMapping')){
					document.getElementById('lightcontentreviewMapping').style.display='block';
					document.getElementById('fadecontentreviewMapping').style.display='block';	
					$('#lightcontentreviewMapping').css('top',-sTop+'px');
					$('#lightcontentreviewMapping').css('left',sLeft+'px');
					$('#lightcontentreviewMapping').css('width',sWidth+'px');
					$('#lightcontentreviewMapping > .slidingDivreviewMapping').css('min-height',popupScrennHeight+'px');
				}
			}else{
				document.getElementById('txtRefTable').value = "" ;
				document.getElementById("guidelines" +idx).checked = true; 
				$('#lightcontent').append("<div id='commonOverlay'></div");
				if(document.getElementById('lightcontentreviewMapping')){
					document.getElementById('lightcontentreviewMapping').style.display='block';
					document.getElementById('fadecontentreviewMapping').style.display='block';
					$('#lightcontentreviewMapping').css('top',-sTop+'px');
					$('#lightcontentreviewMapping').css('left',sLeft+'px');
					$('#lightcontentreviewMapping').css('width',sWidth+'px');
					$('#lightcontentreviewMapping > .slidingDivreviewMapping').css('min-height',popupScrennHeight+'px');
				}
			}	
			if(document.getElementById('txtRefTable').value != "" && document.getElementById('txtRefTable').value != undefined){
				  fnGetRefColumnName('txtRefTable','REF_COLUMN','');
				  fnRevDrag();
			}else{
				$('#txtRefTable').val('TEMPLATE_DESIGN'); // IF Table Name is Null set Default table name "TEMPLATE_DESIGN"
				$('#txtRefColumn').val(''); 
				$('#txtRefColumnDesc').val(''); 
				$('#txtRefFilter').val('');
				$('#htxtDefaultTableNameForGuidelines').val('Y');
				fnGetRefColumnName('txtRefTable','REF_COLUMN','');
				fnRevDrag();
			}
			setTimeout(function(){hideProgressBar()},500);
	}catch(error){
		console.log("Error [fnCheckGuideLines] :"+error);
		hideProgressBar();
	}
} 
var selectedTable;
function fnGetRefColumnName(txtRefTable,title,dynIndex){
	var tableName = document.getElementById('txtRefTable').value;
	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	 queryString=queryString+'tableName='+tableName;
	 queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupGuidelineDynamic.html',
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  data:queryString,
 	  data:queryString,
 	  beforeSend: function (){ 	
      	//showProgressBar();
     },complete: function (){
	       //	hideProgressBar(); 
			if(document.getElementById('dynIndex')){
				document.getElementById('dynIndex').value=dynIndex;
			}
			var w=$('#center').parent().width();
		 	var aw=(w-845)/2;
			$('#lightcontentreviewTmpDesign').css('width','90%');
			$('#lightcontentreviewTmpDesign').css('max-width','90%');
			$('#lightcontentreviewTmpDesign').css('margin','0 auto');
			$('#lightcontentreviewTmpDesign').css('left','');
			$('#lightcontentreviewTmpDesign').css('right','');
			$('#lightcontentreviewTmpDesign').css('border','3px solid #34549A');
			$('.slidingDivOne').css('width','100%');
			var LayerWidth = $('.slidingDivOne').width();
			var w1=(LayerWidth/2) - 10;
			var w2= 32;
			$('#frmMagColumnName .slidingDivOne #Column:nth-child(1)').css('width',(w1-12)+'px');
			$('#frmMagColumnName .slidingDivOne #Column:nth-child(2)').css('width',w2+'px');
			$('#frmMagColumnName .slidingDivOne #Column:nth-child(3)').css('width',(w1-12)+'px');
			$('#frmMagColumnName .slidingDivOne > #Column > .display1').dataTable({
		 		"scrollY":"150px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false,
		 		"bAutoWidth": false 
			});
			selectedTable=$('#frmMagColumnName .slidingDivOne > #Column:last > .display1').dataTable({
		 		"scrollY":"150px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false,
		 		"bAutoWidth": false 
			});
			/* if($('#frmMagColumnName .dataTables_scrollBody').length>0){
		    	$('#frmMagColumnName .slidingDivOne > #Column:last > #gridtableIDColumn_wrapper .dataTables_scroll .dataTables_scrollBody').css('height',"150px");
		    	$('#frmMagColumnName .slidingDivOne > #Column:last > #gridtableIDColumn_wrapper .dataTables_scroll .dataTables_scrollBody').css('max-height',"150px");
		    }  */ 
			var refColumnsData = document.getElementById('txtRefColumn').value;
			var refColumns = refColumnsData.split(",");
			for(var sam=0;sam <refColumns.length;sam++){
				if(stringHasValue(refColumns[sam])){
					$('#frmMagColumnName #test').append("<tr data-name='' id='remove"+sam+"'><td id='t' style='color:#000;' class='balchk3'>"+refColumns[sam]+"</td></tr>");
				}
			}
			$('#frmMagColumnName tbody#test > tr').each(function(i) {
				  $(this).attr('onClick',"fnRemoveSelect('remove"+i+"')");
			});
			$( "#frmMagColumnName tbody#test > tr:odd" ).attr( "class", "row1");
			$( "#frmMagColumnName tbody#test > tr:even" ).attr( "class", "row2");
	     },success: function(output){
		 	 if(output!="" && output!="0"){ 
			 	 $('#refeDataColumnContainer').html(output);
		     }else{
		 		 $('#refeDataColumnContainer').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		     }
		 	setTimeout(function(){
		 		fnGetRefColumnDesc('txtRefTable','REF_COLUMN',''); // For REF_COLUMN_DESC
			},100);
		 }
	});
}
function fnGetRefColumnDesc(txtRefTable,title,dynIndex){
	var tableName=document.getElementById('txtRefTable').value;
	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	 queryString=queryString+'tableName='+tableName;
	 queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupGuidelineDynamicDesc.html',
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  data:queryString,
 	  beforeSend: function (){ 	
      	//showProgressBar();
     },complete: function (){
	       	//hideProgressBar(); 
			if(document.getElementById('dynIndex')){
				document.getElementById('dynIndex').value=dynIndex;
			}
			var w=$('#center').parent().width();
		 	var aw=(w-845)/2;
			$('#lightcontentreviewTmpDesign').css('width','90%');
			$('#lightcontentreviewTmpDesign').css('max-width','90%');
			$('#lightcontentreviewTmpDesign').css('margin','0 auto');
			$('#lightcontentreviewTmpDesign').css('left','');
			$('#lightcontentreviewTmpDesign').css('right','');
			$('#lightcontentreviewTmpDesign').css('border','3px solid #34549A');
			$('.slidingDivOne').css('width','100%');
			var LayerWidth = $('.slidingDivOne').width();
			var w1=(LayerWidth/2) - 10;
			var w2= 32;
			$('#frmMagColumnDesc .slidingDivOne #Column:nth-child(1)').css('width',(w1-12)+'px');
			$('#frmMagColumnDesc .slidingDivOne #Column:nth-child(2)').css('width',w2+'px');
			$('#frmMagColumnDesc .slidingDivOne #Column:nth-child(3)').css('width',(w1-12)+'px');
			$('#frmMagColumnDesc .slidingDivOne > #Column > .display1').dataTable({
		 		"scrollY":"150px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false,
		 		"bAutoWidth": false 
			});
			selectedTable=$('#frmMagColumnDesc .slidingDivOne > #Column:last > .display1').dataTable({
		 		"scrollY":"150px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false,
		 		"bAutoWidth": false 
			});
			/* if($('#frmMagColumnDesc .dataTables_scrollBody').length>0){
		    	$('#frmMagColumnDesc .slidingDivOne > #Column:last > #gridtableIDColumnDesc_wrapper .dataTables_scroll .dataTables_scrollBody').css('height',"150px");
		    	$('#frmMagColumnDesc .slidingDivOne > #Column:last > #gridtableIDColumnDesc_wrapper .dataTables_scroll .dataTables_scrollBody').css('max-height',"150px");
		    }  */ 
			var refColumnsData = document.getElementById('txtRefColumnDesc').value;
			var refColumns = refColumnsData.split(",");
			for(var sam=0;sam <refColumns.length;sam++){
				if(stringHasValue(refColumns[sam])){
					$('#frmMagColumnDesc #testDesc').append("<tr data-name='' id='remove"+sam+"'><td id='t' style='color:#000;' class='balchk3'>"+refColumns[sam]+"</td></tr>");
				}
			}
			$('#frmMagColumnDesc tbody#testDesc > tr').each(function(i) {
				  $(this).attr('onClick',"fnRemoveSelectDesc('remove"+i+"')");
			});
			$( "#frmMagColumnDesc tbody#testDesc > tr:odd" ).attr( "class", "row1");
			$( "#frmMagColumnDesc tbody#testDesc > tr:even" ).attr( "class", "row2"); 
			if(document.getElementById('htxtDefaultTableNameForGuidelines').value =="Y"){
				 document.getElementById('htxtDefaultTableNameForGuidelines').value ="";
		    	 fnClearGuidelines();
			}
	     },success: function(output){
		 	 if(output!="" && output!="0"){ 
			 	 $('#refeDataColumnContainerDesc').html(output);
		     }else{
		 		 $('#refeDataColumnContainerDesc').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		     }
		 }
	});
}
function fnClearGuidelines(){
	$('#txtRefTable').val("");
	$('#txtRefColumn').val("");
	$('#txtRefColumnDesc').val("");
	$('#txtRefFilter').val("");
}
 function disableKeyFields(booleanValue){
	$("#gridtableIDDesign_wrapper table tbody tr").each(function(i){
		if($('#htxtnewflag'+i).val()!="true"){ 
			$(this).find("td #columnName"+i).attr("disabled", booleanValue);
			$(this).find("td #lstTemplateDesignStatus"+i).attr('disabled', booleanValue).trigger("liszt:updated");
		}
	});
}
function fnUncheckRecord(){
	$("#gridtableIDDesign_wrapper table tbody tr").each(function(i){
			$(this).find("td #chk"+i).attr("checked",false);
	});
} 
var table,array;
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
			"scrollCollapse": false,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"bAutoWidth": false,
			"sScrollX": "140%",
			"sScrollXInner": "140%" ,
	     	"columns": [
	                  { width: "2%" },
	                  { width: "40%" },
	                  { width: "50%" },
	                  { width: "2%" },
	                  { width: "3%" },
	                  { width: "3%" },
	                  { width: "3%" },
	                  { width: "3%" },
	                  { width: "3%" },
	                  { width: "3%" },
	                  { width: "5%" },
	                  { width: "5%" },
	                  { width: "5%" },
	                  { width: "5%" },
	                  { width: "5%" },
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
});//End Ready Function
function fnVersionChange(){
	if (!stringHasValue(document.getElementById('txtTemplateName').value)){
		//document.getElementById('txtTemplateName').value ="ADRENALIN_EMP";
		//var templateName = document.getElementById('txtTemplateName').value;
		//var versionNo = document.getElementById('txtVersionNo').value;
		//var mainVersionNo = document.getElementById('txtCurrVersionNo').value;
		//fnQuery();
    	showAlert("<message:message code='templateName' javaScriptEscape='true' />", "<message:message code='alertTemplate' javaScriptEscape='true' />", 'error', 'txtTemplateName');        
		return;
    }
	   if(document.getElementById('txtVersionNo').value!="-1"){
		disableKeyFields(false);
			var templateName = document.getElementById('txtTemplateName').value;
			var versionNo = document.getElementById('txtVersionNo').value;
			var mainVersionNo = document.getElementById('txtCurrVersionNo').value;
			var queryString='';
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		    queryString=queryString+'templateName='+templateName;
		    queryString=queryString+'&currVersionNo='+versionNo;
		    queryString=queryString+'&mainVersionNo='+mainVersionNo;
		    queryString=queryString+'&csrfPreventionSalt='+saltToken;
		    if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'currVersionChange.html',
			 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 	  data: queryString,
			 	  beforeSend: function (){
	  	      			showProgressBar();
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
		   	 	  },complete: function (){
			          	if(document.getElementById('frmGenricBuildsMapping')){
				      		$('body').append('<div id="commonOverlay"></div>');
					       	hideProgressBar();
				       	document.getElementById('lightcontent').style.display='block';
						document.getElementById('fadecontent').style.display='block';
				 	        var w=$('#center').parent().width();
				 			var Cw=(w*98)/100;
				 			var Lw= (w*2)/100-10;
			 			$('#lightcontentreviewMapping').css('left',Lw);
			 			$('#lightcontentreviewMapping').css('width',Cw);
			 			$('#lightcontentreviewMapping').css('max-width',Cw);
			 			$('#lightcontentreviewMapping').css('top','-10%');
			      		 }		
			      	
		  	  	  },success: function(output) {
		  	  		 if(output!="" && output!="0"){
				 	 $('#lightcontentreviewMapping').html(output);
				 	 if(document.getElementById('txtVersionNo')){
				 	 	var mainVersionNo = document.getElementById('txtCurrVersionNo').value;
		      			var currVersionNo = document.getElementById('txtVersionNo').value;
						if(mainVersionNo != currVersionNo){
							$('#dragText > div > ul > li#imgMod').css('display', 'none');
							$('#dragText > div > ul > li#imgDel').css('display', 'none');
							$('#addRowGrid').css('display', 'none');
							var limit = document.frmGenricBuildsMapping.elements.length;
							for (i = 0; i < limit; i++) {
								document.frmGenricBuildsMapping.elements[i].disabled = true;
							}
							var recCOunt = document.getElementById('htxtoffset').value;
							for (var intRecCountDis = 0; intRecCountDis < recCOunt; intRecCountDis++) {
								$('#dataType'+intRecCountDis).disabled = true;
								$('#dataType'+intRecCountDis).trigger("liszt:updated");
								$('#mandatoryFlag'+intRecCountDis).disabled = true;
								$('#mandatoryFlag'+intRecCountDis).trigger("liszt:updated");
							}
						}
					}
				      }else{
			 		  $('#lightcontentreviewMapping').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
				      }
		 			}
			  });
		}else{
			 showAlert("<message:message code='version' javaScriptEscape='true' />", "Please select valid Version No.", "error", 'txtVersionNo');
	         return false;
		} 
	  }
function fnRevMappingDrag(){
	var w=$('#center').parent().width();
	var aw=(w-440)/2;
	$('.white_overlaycontentreviewMapping').css('left',aw);
	$('.white_overlaycontentreviewMapping').css('right',aw);
	$('.white_overlaycontentreviewMapping').css('top','');
	$('.white_overlaycontentreviewMapping').removeClass("top");
}	
function lightclosereviewMapping(){
	document.getElementById('lightcontentreviewMapping').style.display='none';
	document.getElementById('fadecontentreviewMapping').style.display='none';
	$('#lightcontent > #commonOverlay').remove();
}
function fnRevMappingDrag(){
	var w=$('#center').parent().width();
	var aw=(w-440)/2;
	$('.white_overlaycontentreviewMapping').css('left',aw);
	$('.white_overlaycontentreviewMapping').css('right',aw);
	$('.white_overlaycontentreviewMapping').css('top','');
	$('.white_overlaycontentreviewMapping').removeClass("top");
}	
function lightclosereviewMapping(){
	document.getElementById('lightcontentreviewMapping').style.display='none';
	document.getElementById('fadecontentreviewMapping').style.display='none';
	$('#lightcontent > #commonOverlay').remove();
}


function fnDoValidate(intidx,operation){
	   if (document.getElementById('lstTemplateDesignStatus'+ intidx).value=="9" && operation == "Modify"){
			$.msgBox({
			    title:"<message:message code='status' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstTemplateDesignStatus"+ intidx).focus(); }
			});		
			return false;
	    }else if (document.getElementById('lstTemplateDesignStatus'+ intidx).value=="9" && operation == "Delete"){
			$.msgBox({
			    title:"<message:message code='status' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstTemplateDesignStatus"+ intidx).focus(); }
			});		
			return false;
	    
	    }else if (!stringHasValue(document.getElementById('columnName'+ intidx).value)){
			$.msgBox({
			    title:"<message:message code='columnName' />",
			    content:"<message:message code='alertColumnName' />",
			    type:"error",
			    afterClose: function() { document.getElementById("columnName"+ intidx).focus(); }
			});		
			return false;
	    }else if (!stringHasValue(document.getElementById('columnDescription'+ intidx).value)){
			$.msgBox({
			    title:"<message:message code='columnDescription' />",
			    content:"<message:message code='alertColumnDescription' />",
			    type:"error",
			    afterClose: function() { document.getElementById("columnDescription"+ intidx).focus(); }
			});		
			return false;
	    }else if(document.getElementById('dataType'+ intidx).value == "-1" ){
			$.msgBox({
			    title:"<message:message code='dataType' />",
			    content:"<message:message code='alertDataType' />",
			    type:"error",
			    afterClose: function() { 
				  $('#dataType'+intidx).chosen().trigger("liszt:activate");
				  document.getElementById('dataType'+intidx).focus(); }
				});	
			return false;
	    }else if (document.getElementById('dataLength'+ intidx).value =="" && document.getElementById('dataType'+ intidx).value != "DATE" && document.getElementById('dataType'+ intidx).value != "BLOB"){
	        	$.msgBox({ 
	    		    title:"<message:message code='dataLength' />",
	    		    content:"<message:message code='alertDataLength' />",
	    		    type:"error",
	    		    afterClose: function() { document.getElementById("dataLength"+ intidx).focus(); }
	    		});		
	    		return false;
	    }else if(document.getElementById('mandatoryFlag'+ intidx).value == "-1"){
			$.msgBox({
				title:"<message:message code='mandatoryFlag' />",
				content:"<message:message code='alertMandatoryFlag' />",
			    type:"error",
			    afterClose: function() { 
			 	   $('#mandatoryFlag'+intidx).chosen().trigger("liszt:activate");
			   	   	document.getElementById('mandatoryFlag'+ intidx).focus(); 
			   	   }
			});
			return false;
		}else if(document.getElementById('effectiveDate'+ intidx).value =="" ){
			$.msgBox({ 
			    title:"<message:message code='effectiveDate' />",
			    content:"<message:message code='alertEffectiveDate' />",
			    type:"error",
			    afterClose: function() { document.getElementById("effectiveDate"+ intidx).focus(); }
			});		
			return false;
	    }else if(document.getElementById('effectiveDate'+ intidx).value != "" && operation !="AddRow"){
	    	//if(document.getElementById("chk"+intidx).getAttribute("data-isNewRec") == 'Yes'){
	    		 if(document.getElementById('effectiveDate'+ intidx).value){
	   			   var returns = fnCompareDate(document.getElementById('effectiveDate'+ intidx));
	   			   return returns;
	   		  	 }
			//}  
	    } 
		return true;
	}
function fnDownloadExcelTemplate(){
	//$('#btnExl').on('click',function(){	
		if (!stringHasValue(document.getElementById('txtTemplateName').value)){
    	showAlert("<message:message code='templateName' javaScriptEscape='true' />", "<message:message code='alertTemplate' javaScriptEscape='true' />", 'error', 'txtTemplateName'+intIndex);        
		return;
    }
  //  document.getElementById('txtTemplateName'+ intIndex).value = (document.getElementById('txtTemplateName'+ intIndex).value).toUpperCase();
		disableKeyFields(false);
		var templateName = document.getElementById('txtTemplateName').value;
		var currVersionNo = document.getElementById('txtVersionNo').value;
		var mainVersionNo = document.getElementById('txtCurrVersionNo').value;
		var mainVersionNo = document.getElementById('txtVersionNo').value;
		var maker = document.getElementById('htxtmainmaker').value;
		var verifier = document.getElementById('htxtmainverifier').value;
		var dateLastModified = document.getElementById('dateLastModified').value;
		 var queryStringVal='';
		 	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			queryStringVal=queryStringVal+'currVersionNo='+currVersionNo;
			queryStringVal=queryStringVal+'&templateName='+templateName;
			queryStringVal=queryStringVal+'&maker='+maker;
			queryStringVal=queryStringVal+'&verifier='+verifier;
			queryStringVal=queryStringVal+'&dateLastModified='+dateLastModified;
			queryStringVal=queryStringVal+'&sheetName='+"Vision CAL";
			queryStringVal=queryStringVal+'&mainVersionNo='+mainVersionNo;
			queryStringVal=queryStringVal+'&csrfPreventionSalt='+saltToken;
			
		var queryString = $("form#frmGenricBuildsMapping").serialize();
		disableKeyFields(true);
		 if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
		    url: "downloadTemplateDesignExcelFile.html",
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    data:queryStringVal,
		    cache: false,
		    beforeSend: function (){
		     showProgressBar();
		      },
		    complete: function (){
		     hideProgressBar();
		    },
		    data:queryStringVal,
	    success: function (data, textStatus ){
	        var fileName = $('#txtTemplateName').val()+".xlsx";
	        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
	        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
	        console.log(XMLHttpRequest)
	       $.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
			    type:"error"
			});
	    }  
		 });	 
	} 
</script>
<form method="POST" name="frmGenricBuildsMapping" id="frmGenricBuildsMapping">
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" name="lastBusinessDate" id="txtLastBusinessDate" >
	<input type="hidden" name="month" id="txtMonth" >
	<input type="hidden" name="txtCurrVersionNo" id="txtCurrVersionNo" value="<%=currVersion%>"> 
	<input type="hidden" name="htxtmainmaker" id="htxtmainmaker" value="<%=vObjMain.getMaker()%>">
	<input type="hidden" name="levStatus" id="lstLevStatus" >
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" />
	<input type="hidden" name="previousActionType" id="idPreviousActionType" />	
	<input type="hidden" name="maker" id="txtMaker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="verifier" id="htxtmainverifier" value="<%=vObjMain.getVerifier()%>"/>
	<input type="hidden" name="dateLastModified" id="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
	<input type="hidden" name="txtNewRecord" id="txtNewRecord" value=""/>
	<input type="hidden" name="htxtoffset" id="htxtoffset" value="<%=ValidationUtil.isValid(arrListMain)?arrListMain.size():0%>">
	<input type="hidden" name="htxtDefaultTableNameForGuidelines" id="htxtDefaultTableNameForGuidelines" value=""/>
	<input type="hidden" name="versionType" id="txtVersionType" value=""/>
	<input type="hidden" name="previousAction" id="txtPreviousAction" value=""/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
		 	<table border="0" id="tableID" width="100%" cellpadding="0" cellspacing="1" style="padding-top:0px;padding-bottom:10px;">
			<tbody>
				<tr>
				
				<td nowrap id="tdID"><message:message code="version" /> No&nbsp;</td>
		 		<td id="tdID" nowrap class="versionNo">
					<select class='chosen-select' name="currVersionNo" id="txtVersionNo" style="width:275px;" onChange="fnVersionChange();"> <!--  -->
						<option value=" "><message:message code="select"/></option>
						<% for (Ctr = 0; Ctr < currVersionListArray.size(); Ctr++){
							vObjMain1 = (TemplateNameVb) currVersionListArray.get(Ctr);
						//	System.out.println("Objmain:"+vObjMain.getCurrVersionNo());
						//	System.out.println("Objmain1:"+vObjMain1.getCurrVersionNo());
							if (vObjMain.getCurrVersionNo().equalsIgnoreCase(vObjMain1.getCurrVersionNo())){%>
								<option Selected value = "<%=vObjMain1.getCurrVersionNo()%>" >  <%=vObjMain1.getCurrVersionNo().trim()%></option>
							<%}else{%>
					        	<option value = "<%=vObjMain1.getCurrVersionNo()%>" > <%=vObjMain1.getCurrVersionNo().trim()%></option>
						<%}}%>
					</select>
				</td> 
					<td width="10%" id="tdID" nowrap> &nbsp; </td> 
					<td width="10%"  id="tdID" nowrap><message:message code="templateName" />&nbsp; </td>
					<td width="20%"  id="tdID">
						<input class=" x-form-text x-form-field" name="templateName" id="txtTemplateName" value="<%=vObjMain.getTemplateName()%>" type="text" size="25" autocomplete="off"  style="width:275px;text-transform: uppercase;">  <!-- readonly -->
					</td> 
					<td width="10%" id="tdID" nowrap> &nbsp; </td>
					<td width="10%"  id="tdID" nowrap> &nbsp; </td>
					<td width="20%"  id="tdID" nowrap> &nbsp; </td>
					<td width="20%"  id="tdID" nowrap> &nbsp; </td>
					<td width="10%"  id="tdID" nowrap> &nbsp; </td>
					<td id="tdID">   
			<img style="padding-left:5px;cursor:pointer;" id="btnExl"  onclick="fnDownloadExcelTemplate();"    "<message:message code="excel"/>" class="excel" src="images/excel_icon.gif" title="<message:message code='excel' />"/>
		</td>
				</tr>
			</tbody>
		</table>
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
			 	<th class="ui-state-default" style="width:40%" ><message:message code="columnName" /></th>
				<th class="ui-state-default" style="width:50%" ><message:message code="columnDescription" /></th>
				<th class="ui-state-default" style="width:2%" ><message:message code="columnId" /></th>
				<th class="ui-state-default" style="width:3%" ><message:message code="dataType" /></th>
				<th class="ui-state-default" style="width:3%" ><message:message code="charUsed" /></th>
				<th class="ui-state-default" style="width:3%" ><message:message code="dataLength" /></th>
		        <th class="ui-state-default" style="width:3%" ><message:message code="dataScaling" /></th>
		        <th class="ui-state-default" style="width:3%" ><message:message code="dataIndex" /></th>
		        <th class="ui-state-default" style="width:3%" ><message:message code="guidelines" /></th>
		        <th class="ui-state-default" style="width:5%" ><message:message code="mandatoryFlag" /></th>
		        <th class="ui-state-default" style="width:5%" ><message:message code="defaultValues" /></th>
		        <th class="ui-state-default" style="width:5%" ><message:message code="dataSample" /></th>
		        <th class="ui-state-default" style="width:5%" ><message:message code="status" /></th>
		        <th class="ui-state-default" style="width:5%" ><message:message code="effectiveDate" /></th>
		        <th class="ui-state-default" style="width:10%" ><message:message code="errorLog" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && arrListMain.size() > 0 ){%>
	document.getElementById('htxtoffset').value=<%=arrListMain.size()%>;
	<%int intidx = 0;
	//System.out.println("arrListMain.size():"+arrListMain.size());
	for(TemplateNameVb templateNameVb : arrListMain){
		String guideLines = (ValidationUtil.isValid(templateNameVb.getGuidelines())?templateNameVb.getGuidelines().replaceAll("\\r|\\n", "") : "");
		//System.out.println("templateNameVb.getErrorDescription()"+templateNameVb.getErrorDescription());
		String errorDescription = templateNameVb.getErrorDescription().replaceAll("\\r|\\n", "");
			   errorDescription = errorDescription.replaceAll("\"", "'");
		if(intidx > 0){ %> 
			 
		<%}%>
		<%if(ValidationUtil.isValid(templateNameVb.getErrorDescription())){
			System.out.println("actionType: "+actionType);
		
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		//	alert("actionType: "+actionType);
		<%}
			if (templateNameVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
        document.getElementById("columnName"+<%=intidx%>).value = "<%=templateNameVb.getColumnName()!=null?templateNameVb.getColumnName():"" %>";
 		document.getElementById("columnDescription"+<%=intidx%>).value = "<%=templateNameVb.getColumnDescription()!=null?templateNameVb.getColumnDescription().replaceAll("\"", ""):"" %>";
 		document.getElementById("columnId"+<%=intidx%>).value = "<%=templateNameVb.getColumnId()%>";
 		document.getElementById("dataType"+<%=intidx%>).value = "<%=templateNameVb.getDataType()!=null?templateNameVb.getDataType():""%>";			
 		document.getElementById("charUsed"+<%=intidx%>).value = "<%=templateNameVb.getCharUsed()%>";
 		document.getElementById("dataLength"+<%=intidx%>).value = "<%=templateNameVb.getDataLength()%>";
 		document.getElementById("dataScaling"+<%=intidx%>).value = "<%=templateNameVb.getDataScaling()%>";
 		document.getElementById("dataIndex"+<%=intidx%>).value = "<%=templateNameVb.getDataIndex()%>";
 		<% if(!"".equalsIgnoreCase(templateNameVb.getDataIndex())){ %>
 			document.getElementById("dataIndex"+<%=intidx%>).setAttribute("readonly", true);
 		<% }%>
 		document.getElementById("guidelines"+<%=intidx%>).checked = <%=guideLines !=null && !"".equalsIgnoreCase(guideLines) ? true :false %>;
 		document.getElementById("txtGuideLines"+<%=intidx%>).value = "<%=guideLines%>";
 		document.getElementById("mandatoryFlag"+<%=intidx%>).value = "<%=templateNameVb.getMandatoryFlag()%>";		
 		document.getElementById("defaultValues"+<%=intidx%>).value = "<%=templateNameVb.getDefaultValues()%>";
 		document.getElementById("dataSample"+<%=intidx%>).value = "<%=templateNameVb.getDataSample()%>";
 		document.getElementById("effectiveDate"+<%=intidx%>).value = "<%=templateNameVb.getEffectiveDate()%>";
 		document.getElementById("lstTemplateDesignStatus"+<%=intidx%>).value = "<%=templateNameVb.getTemplateDesignStatus()%>";
 				$('#lstTemplateDesignStatus'+<%=intidx%>).trigger("liszt:updated");
 		document.getElementById("htxtErroDesc" + <%=intidx%>).value="<%=errorDescription%>";
 		document.getElementById("htxtInternalStaus" + <%=intidx%>).value="<%=templateNameVb.getInternalStatus()%>";
 		document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=templateNameVb.isNewRecord()%>"; 
 		
	<%intidx++;
	}
	if(intRecCount < 20){ 
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
<%-- if(actionSeverity == 'S')
	document.getElementById('idPreviousActionType').value = actionType;
else
	document.getElementById('idPreviousActionType').value = '<%=vObjMain.getPreviousActionType()%>'; --%>
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
   </tr>
 </table>
<%}%>
</div>

<%-- <% if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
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
			    content:"<%=strResult%>", 
			    afterClose: function() {fnReloadTemplateDesignScreen();}
			});
		</script>
<%}}%> --%>
 <%  if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%> 
<%--  <div id="dragText">
	<div id="navcontainer">
		<ul style="background:none !important;">
			<li id="imgMod" style="display:inline-block"><a href="#" title="<message:message code="modify" />" class="button modify" onclick="fnModifyPop()" style="margin-left: 35px !important;" nowrap><message:message code="modify" /></a></li>
			<li id="imgDel" style="display:inline-block"><a href="#" title="<message:message code="delete"/>" class="button delete" onclick="fnDeletePop()" style="margin-left: 35px !important;" nowrap><message:message code="delete"/></a></li>
			<li id="imgClose" style="display:inline-block"><a href="#" title="<message:message code="close"/>" class="button reject" onclick="lightcloseTemplateNameScreenPop()" style="margin-left: 35px !important;" nowrap><message:message code="close"/></a></li>
		 </ul>
	</div>
</div> --%>
<div id="lightcontentErrorLog" class="white_overlaycontentreview" style="left: 6%;">
		<div class="wowwindow-controlbar">
			<div onclick="lightErrorLogcloseReview();" title="<message:message code="clickToClose"/>" 
				style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
				class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="errorLog" /></span>
		</div>
		<div class="slidingDivSelection" style="display: block; padding:10px !important; height:300px; width:auto !important; overflow:auto; border-bottom-width: 3px !important; font-siz:12px;">
		</div>
	</div>
<div id="fadecontentSelectionErrorLog" class="black_overlaycontentreview"></div>
</form>
 
<script language="JavaScript">
	document.getElementById('idPreviousActionType').value = actionType;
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
	$(function() {
		$('.clsDatepick').datepick(); 
    }); 
</script>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			<%-- actionType = '<%=vObjMain.getPreviousActionType()%>'; --%>
			actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmGenricBuildsMapping.txtTotalRows.value = 0;
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%} 

if(vObjMain.getTotalRows() == 12){%>
<script type="text/javascript">
var listSize = document.frmGenricBuildsMapping.htxtoffset.value;
for (intidx=0 ; intidx < listSize; intidx++){
	/* changeAddImage(intidx); */
}
</script>	
<script language="JavaScript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>	
<%}%>
<script type="text/javascript">
	$(function() {
		var intCount = document.frmGenricBuildsMapping.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			$('.businessDate').datepick();
		}		
    });
//fnUpdateRestrication();    
</script>
<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title">Genric Builds Mapping &nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
		<span class="wowwindow-title">Genric Builds Mapping &nbsp;&nbsp;<message:message code='query' /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
 <div id="fadecontent" class="black_overlaycontent"></div>
<%--<div id="lightcontentreviewMapping" class="white_overlaycontentreviewMapping">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereviewMapping();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"> <span id="dynTitle"> </span> - <message:message code="guidelines" /> </span>
		</div>
	</div>
<div id="fadecontentreviewMapping" class="black_overlaycontentreview"></div> --%>
<%if(queryPopupLength >2){%>
	<script>
	if(sessionStorage.getItem("popup")!=''){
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
<div id="fadecontentreviewMapping" class="black_overlaycontentreview"></div>
