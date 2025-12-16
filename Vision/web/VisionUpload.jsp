<%@page import="com.vision.vb.VisionUsersVb"%>
<%@include file="taglib_includes.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.VisionUploadVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="MagnifierFunction.jsp"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<script src="js/jquery-ui.js"></script>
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
  	ArrayList<VisionUploadVb> visionUploadList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	VisionUploadVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListUploadStatus = null;
	int queryPopupLength = -1;
	String autoRefresh="N";
	VisionUsersVb visionUsersVb=null;
	if(session.getAttribute("userDetails")!=null){
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	}else{visionUsersVb= new VisionUsersVb();}	
	
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListUploadStatus = (ArrayList) list.get(0);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		visionUploadList = new ArrayList();
		vObjMain = new VisionUploadVb();
		visionUploadList.add(vObjMain);
	}
	boolean isRefresh = false;
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (VisionUploadVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			visionUploadList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = visionUploadList.size();
		autoRefresh = vObjMain.getMakerName();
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
		vObjMain = (VisionUploadVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		visionUploadList = (ArrayList)exceptionCode.getResponse();
		intRecCount = visionUploadList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) + " of " + vObjMain.getTotalRows();
	Date date = new Date();
	DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
%>
<script>
var currentMakerName = '<%=visionUsersVb.getUserName()%>'
isVisionUploadProfile = true;
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
var currentDate = "<%=dateFormat.format(date)%>";
dynamicRowsSize = <%=intRecCount%>;
actionType = '<%=actionType%>';
var refreshSeconds =  <%=Integer.parseInt("9000000")%>;
actionSeverity = '<%=strSeverity%>';
var intInitIndex = <%if(visionUploadList.size()<=0){%>0<%}else{%><%=visionUploadList.size() > intDisplaySize ? intDisplaySize : visionUploadList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){}
function disableKeyFieldsMag(booleanValue){
	for( i=0;i <= intInitIndex; i++){
		document.getElementById("txtTableName"+i).disabled = booleanValue;
		document.getElementById("txtMaker"+i).disabled = booleanValue;
		document.getElementById("txtUploadDate"+i).disabled = booleanValue;
		document.getElementById("lstVisionUploadStatus"+i).disabled = booleanValue;
		if(booleanValue){
			$("#magnifUser"+i).removeAttr('onclick');
			$("#magnifUser"+i).css('cursor','default');
			$("#magnifUser"+i).css('display','none');
		}
		else if(!booleanValue){
			$("#magnifUser"+i).css('cursor','pointer');
			$("#magnifUser").attr( "onclick", "fnTableNameLocal("+ i + ")");
			$("#magnifUser"+i).css('display','inline-block');
		}
	}
}
function fnSubmitPP(){
	var limit = document.frmVisionUpload.elements.length;
	for (i=0;i<limit;i++) {
		document.frmVisionUpload.elements[i].disabled = false;
	}
	var output=document.getElementById('lightcontent').innerHTML;
	disableKeyFieldsMag(false);
	document.frmVisionUpload.txtTableSequence.value = document.getElementById('txtTableSequence0').value;
	document.getElementById('txtTableName0').value = (document.getElementById('txtTableName0').value).toUpperCase();
	document.frmVisionUpload.txtTableName.value = $('#txtTableName0').val();
	document.getElementById('txtFileName0').value = (document.getElementById('txtFileName0').value).toUpperCase();
	document.frmVisionUpload.txtFileName.value = document.getElementById('txtFileName0').value;
	document.frmVisionUpload.lstVisionUploadStatus.value = document.getElementById('lstVisionUploadStatus0').value;
	document.frmVisionUpload.txtMaker.value = document.getElementById('txtMaker0').value;
	document.frmVisionUpload.txtMakerName.value = document.getElementById('txtMakerName0').value;
	document.frmVisionUpload.txtUploaDate.value = document.getElementById('txtUploadDate0').value;
	document.frmVisionUpload.txtTotalRows.value = 0;
	document.frmVisionUpload.txtInternalStatus.value = 0;
	fnSubmitForm("queryVisionUpload.html","frmVisionUpload");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearVisionUpload.html","frmVisionUpload");
}
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitPP();
}
function fnValidate(operation){
	var flag = false;
	var intCount = document.frmVisionUpload.htxtoffset.value;
	if(intCount == 0){
		intCount = 1;
		 document.frmVisionUpload.htxtoffset.value=1;
	}
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');		
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
    if (!stringHasValue(document.getElementById('txtTableName'+ intidx).value)){
    	showAlert("<message:message code='tableName' javaScriptEscape='true' />", "<message:message code='alertTableName' javaScriptEscape='true' />", 'error', 'txtTableName'+intidx);        
		return false;
    }
    document.getElementById('txtTableName'+ intidx).value = (document.getElementById('txtTableName'+ intidx).value).toUpperCase();
    if (!stringHasValue(document.getElementById('txtFileName'+ intidx).value)){
    	showAlert("<message:message code='tableName' javaScriptEscape='true' />", "<message:message code='alertFileName' javaScriptEscape='true' />", 'error', 'txtFileName'+intidx);
		return false;
    }
    document.getElementById('txtFileName'+ intidx).value = (document.getElementById('txtFileName'+ intidx).value).toUpperCase();
    var fileNameTmp = document.getElementById('txtFileName'+ intidx).value;
    var fileExt = fileNameTmp.substring(fileNameTmp.lastIndexOf('.'),fileNameTmp.length);
    if(fileExt.indexOf(".") != -1){
    	if(stringHasValue(fileExt) && (".XLSX" != fileExt && ".TXT" != fileExt)){
    		showAlert("<message:message code='fileName' javaScriptEscape='true' />", "Please enter a valid File name", "error","txtFileName"+intidx);
    		return false;
    	}
    }
    return true;
}

function fnSubmit(){
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString = $("#frmUpload").serialize();
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    var fd = new FormData();    
    var intCount = document.frmVisionUpload.htxtoffset.value;
	for (var intidx=0 ; intidx < intCount ; intidx++){
		if($('#filechecktest'+intidx).get(0).files[0]){
			var file = $('#filechecktest'+intidx).get(0).files[0];
			 var filename =document.getElementById('txtFileName'+intidx).value;
			 var name ='#filechecktest'+intidx;
			 fd.append(name,file,filename);
		}
		 
	}
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({ url: 'uploadFilesToFtp.html?'+queryString,
	    	data: fd,
	    	dataType: 'text',
	        processData: false,
	        contentType: false,
	        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  success: function(output) {
		 		 if(fnValidate('Add')){
		 			disableKeyFieldsMag(false);
		 			fnSubmitForm("addVisionUpload.html","frmVisionUpload");
		 		}
	 		  }
	});
	
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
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
		 $('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function fnMakerName(txtMaker, htxtMakerName,txtMakerName,title){
	var query = "SELECT VISION_ID,USER_NAME,USER_NAME as HIDDENMAKER FROM VISION_USERS WHERE USER_STATUS=0";
	var maker = document.getElementById(txtMaker).value;
	var makerId = document.getElementById(htxtMakerName).value;
	if(stringHasValue(maker)){
		query =  query+" AND VISION_ID LIKE ___"+maker+"---! ";
	}
	query = query + " ORDER BY VISION_ID";
	fnQueryString(txtMaker,txtMakerName,htxtMakerName ,"<message:message code='userName'/>", "<message:message code='description'/>", '', title, query, 3,"USER_NAME");
} 
function fnClearMakerName(intRecordno) {
	if(!stringHasValue(document.getElementById('txtMaker'+intRecordno).value)){
	   document.getElementById('txtMakerName'+intRecordno).value="";
	}
}
function loadFile(id,ext,rowNo)
{
	var tmpFileName = [];
	var filename = $('#filechecktest'+rowNo).val();
	tmpFileName = filename.split("\\");
	var tmpFileName1 = tmpFileName[tmpFileName.length-1];
	strExt = tmpFileName1.substring(tmpFileName1.lastIndexOf('.'),tmpFileName1.length);
	if(stringHasValue(strExt) && (".xlsx" == strExt || ".txt" == strExt || ".TXT" == strExt || ".XLSX" == strExt)){
		document.getElementById("txtFileName"+rowNo).value = tmpFileName1;	
	}else{
		showAlert("<message:message code='error' javaScriptEscape='true' />", "Please select a valid xlsx File", "error", '');
		document.getElementById('filechecktest' + rowNo).value = "";
		return;
	}
	
}
function browseFile(id){
	$("#filechecktest"+id).trigger('click');
	return;
}
function isValidStatusDate(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
function isValidTableName(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ_0123456789").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
function isValidFileName(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_.").indexOf(keychar) > -1))
		return true;
	else
		return false;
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
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='center';
    td2.align='center';
    td3.align='left';
    td4.align='center';
    td5.align='left';
    td6.align='left';
    td7.align='left';
    td8.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     

    td2.innerHTML="<input class=' x-form-text x-form-field' type=text name='txtTableSequence" + intIndex + "' id='txtTableSequence" + intIndex + "' onkeypress='return blockNonNumbers(this, event, false, false);' style='text-align: right; width:88%' maxlength=4 size=11  onBlur='fnChangedRecord("+ intIndex +");' >";

    strInnerHtml ="<input class=' x-form-text x-form-field' type='text' name='txtTableName"+ intIndex + "' id='txtTableName"+ intIndex + "' style='width:84%;text-transform:uppercase' onkeypress='return isValidTableName(event,this)' maxlength=30 size=10 onBlur='fnChangedRecord("+ intIndex +");fnCopyTableName("+ intIndex +")'>";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnTableNameLocal(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td3.innerHTML=strInnerHtml; 

    strInnerHtml = '';
    strInnerHtml = strInnerHtml + "<input type='file' style='display: none' name='file"+ intIndex + "' id='filechecktest"+ intIndex + "' onChange='loadFile(this,this.value,"+intIndex+")'/>";
    strInnerHtml = strInnerHtml + "<input class=' x-form-text x-form-field' type='text' name='txtFileName"+ intIndex + "' id='txtFileName"+ intIndex + "' style='width:87%;text-transform:uppercase' maxlength=80 size=20 onkeyup='return isValidFileName(event,this);' onkeypress='return isValidFileName(event,this)' onBlur='fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml + "<img src='images/article.gif' title='Click to select File' id='upfile' onClick='browseFile("+intIndex+")' style='cursor:pointer;margin-left:3px;margin-bottom:-4px' />";
    td4.innerHTML=strInnerHtml;

    strInnerHtml ="<select class='chosen-select' style='width:100%' name='lstVisionUploadStatus"+ intIndex + "'  id='lstVisionUploadStatus"+ intIndex + "' onClick='fnCopyTableName("+ intIndex +")'  onChange=\"fnChangedRecord('"+ intIndex +"',this);fnCopyTableName("+ intIndex +");\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < arrListUploadStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListUploadStatus.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtUploadDate" + intIndex + "' id = 'htxtUploadDate" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
      
    td5.innerHTML= strInnerHtml;
    //Maker
/*     td6.innerHTML= "<input class=' x-form-text x-form-field' maxlength=6 type=text style='text-align:center;width: 89%;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";    //Verifier
 */ strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtMaker"+ intIndex + "' id='txtMaker"+ intIndex + "' value='' style='width:68%;' maxlength=6   onBlur='fnChangedRecord("+ intIndex +");fnClearMakerName("+ intIndex+ ")'>"
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"'  onClick=\"fnMakerName('txtMaker"+ intIndex + "','htxtMakerName"+ intIndex + "','txtMakerName"+ intIndex+ "', '<message:message code='userName'/>');\" style='cursor:pointer;' >";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMakerName" + intIndex + "' id = 'htxtMakerName" + intIndex + "'> ";
	td6.innerHTML= strInnerHtml;
		   
    td7.innerHTML= "<input class=' x-form-text x-form-field' maxlength=45 type=text style='text-align:left;width: 90%;color:#000;' readonly='readonly' name='txtMakerName" + intIndex + "' id='txtMakerName" + intIndex + "'/>";    //Verifier
       
    td8.innerHTML= "<input class=' x-form-text x-form-field' maxlength=10 type=text style='text-align:center;width: 95%;color:#000;' name='txtUploadDate" + intIndex + "' onkeypress='return isValidStatusDate(event,this)' id='txtUploadDate" + intIndex + "' />";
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
function fnCopyTableName(id){
	if(stringHasValue($('#txtTableName'+id).val()) && !stringHasValue($('#txtFileName'+id).val()))
		$('#txtFileName'+id).val($('#txtTableName'+id).val());
} 
function fnTableNameLocal(indx){
	fnTableName1("txtTableName"+indx, '','<message:message code="tableName"/>');
}
function fnTableName1(txtTableName, txtTableNameDescription, title){
	var tableName = document.getElementById(txtTableName).value;
	var query = "SELECT TABLE_NAME, TABLE_DESCRIPTION FROM VISION_TABLES WHERE TABLE_STATUS = 0 AND UPLOAD_ALLOWED = 'Y'";
	if(stringHasValue(tableName)){
		query =  query+" AND TABLE_NAME LIKE ___"+tableName+"---! ";
	}
	query = query + " ORDER BY TABLE_NAME";
	width1 = 280;
	width3 = 280;
	fnQueryString(txtTableName, '', txtTableNameDescription, "<message:message code='tableName'/>", "<message:message code='description'/>", '', title, query,2,"TABLE_NAME");	
}
function fnExtraRecAdder(Obj){
	stopRefresh();
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmVisionUpload.htxtoffset.value;
	if(intCount == 0){
		intCount = 1;
	}
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		/* check = 0; */
		if(!fnDoValidate(intidx)){return false;};
	}
	 intidx = intidx + 1;
     addControls(intidx-1,false,true);
     var idx1 = intidx-1;
     document.frmVisionUpload.htxtoffset.value = intidx;
	 document.getElementById("htxtMaker"+idx1).value = currentMaker;
	 document.getElementById("txtMaker"+idx1).value = currentMaker;
	 document.getElementById("txtMakerName"+idx1).value = currentMakerName;
	 document.getElementById("htxtUploadDate"+idx1).value = currentDate;
	 document.getElementById("txtUploadDate"+idx1).value = currentDate;   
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
	var index = parseInt(document.getElementById("txtInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	fnSubmitForm("queryVisionUpload.html","frmVisionUpload");
}
var ajx_req1;
function fnDownload(){
	document.getElementById('dialog1').style.display='none';
	document.getElementById('fadecontentdialog1').style.display='none';
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'listFilesFromFtp.html?groupBy='+"Date"+"&downloadType="+1+'&csrfPreventionSalt='+saltToken,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	beforeSend: function (){
	 		document.getElementById('lightcontentSelection').style.display='none';
	 		document.getElementById('fadecontentSelection').style.display='none';	
    		 showProgressBar();
	 	}, complete: function (){
          	hideProgressBar();
          	document.getElementById('lightcontentSelection').style.display='block';
        	document.getElementById('fadecontentSelection').style.display='block';
        	$('#lightcontentSelection').css('width','500px');
        	var w=$('#center').parent().width();
    		var aw=(w-503)/2;
    		$('#lightcontentSelection').css('left',aw);
    		$('#lightcontentSelection').css('right',aw);
        	$('body').append('<div id="commonOverlay"></div>');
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
		},
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function fnUpload(){
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'csrfPreventionSalt='+saltToken;
	document.getElementById('lightcontentSelection').style.display='none';
		document.getElementById('fadecontentSelection').style.display='none';
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
   	 
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'uploadFiles.html?',
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
	 		document.getElementById('dialog1').style.display='none';
	 		document.getElementById('fadecontentdialog1').style.display='none';
	 		$('body > #commonOverlay').remove();	
    		showProgressBar();
	 	 }, complete: function (){
          	hideProgressBar();
          	document.getElementById('dialog1').style.display='block';
        	document.getElementById('fadecontentdialog1').style.display='block';
        	$('#dialog1').css('width','560px');
        	var w=$('#center').parent().width();
    		var aw=(w-503)/2;
    		$('#dialog1').css('left',aw);
    		$('#dialog1').css('right',aw);
        	$('body').append('<div id="commonOverlay"></div>');		
		 },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#dialog1').html(output);
		      }
 			}
	});
}

$(document).ready(function(){
	var cenH=$('#center').parent().height();
	var pagH=50;
	var mvH=50;
	<% if(!"Clear".equalsIgnoreCase(actionType)){%>
		var dataH=cenH - (mvH + pagH);
	<%}else{%>
		var dataH=cenH - (pagH);
	<%}%>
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
                  { width: "5%" },
                  { width: "25%" },
                  { width: "25%" },
                  { width: "10%" },
                  { width: "8%" },
                  { width: "15%" }, 
                  { width: "10%" }
              ]
	     });
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
		if(document.getElementById('frmVisionUpload')){
			if($("#frmVisionUpload").length>0 && $('#txtAutoRefreshMain').val() == 'Y'){
				setTimeout("doRefreshMainPage()",parseInt(1000*refreshSeconds));	
			}
		}
		var autoRef = '<%=autoRefresh%>';
		if(autoRef == 'N'){
			$('#imgRefStopMain').css('display','block');
			$('#imgRefStartMain').css('display','none');
		}else{
			$('#imgRefStopMain').css('display','none');
			$('#imgRefStartMain').css('display','block');
		}
});
hideProgressBar();
function stopRefresh(){
	$('#txtAutoRefresh').val('N');
	$('#imgRefStart').css('display','none');
	$('#imgRefStop').css('display','block');
}
</script>
<form method="POST" name="frmVisionUpload" id="frmVisionUpload"
	encoding="multipart/form-data" enctype="multipart/form-data">
	<input type="hidden" name="currentPage" id="txtCurrentPage"
		value="<%=vObjMain.getCurrentPage() %>" /> <input type="hidden"
		name="totalRows" id="txtTotalRows"
		value="<%=vObjMain.getTotalRows() %>" /> <input type="hidden"
		name="internalStatus" id="txtInternalStatus"
		value="<%=vObjMain.getInternalStatus() %>" /> <input type="hidden"
		name="txtRecodCount" value="<%=intRecCount%>" /> <input type="hidden"
		name="isPagination" id="isPagination" value="false" /> <input
		type="hidden" name="htxtoffset" value="<%=visionUploadList.size()%>">
	
	<input type="hidden" name="uploadSequence" id="txtTableSequence"
		value="<%=vObjMain.getUploadSequence()%>"> <input
		type="hidden" name="tableName" id="txtTableName"
		value="<%=vObjMain.getTableName()%>"> <input type="hidden"
		name="fileName" id="txtFileName" value="<%=vObjMain.getFileName()%>">
	<input type="hidden" name="uploadStatus" id="lstVisionUploadStatus"
		value="<%=vObjMain.getUploadStatus()%>"> <input type="hidden"
		name="maker" id="txtMaker" value="<%=vObjMain.getMaker()%>">
		<input type="hidden"name="makerName" id="txtMakerName" value="<%=vObjMain.getMakerName()%>">
		<input
		type="hidden" name="uploadDate" id="txtUploaDate"
		value="<%=vObjMain.getUploadDate()%>"> <input type="hidden"
		id="idPreviousActionType" name="previousActionType" />
		<input type="hidden" name="autoRefresh" id="txtAutoRefresh" value="N"/> 
		<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table style="padding-left: 92%;align:right;">
		<tr>
			<td nowrap style="width: 6%;">Auto Refresh</td>
			<td nowrap>
			<img src="images/subforApproval.png" title="click to Stop Auto-Refresh" style="display: none;" id="imgRefStart" class="magimg" onclick="fnStartStopRefresh();" />
			<img src="images/inComplete.gif" title="click to Start Auto-Refresh" style="display: block;" id="imgRefStop" class="magimg" onclick="fnStartStopRefresh();" />
			</td>
		</tr>
	</table>
	
	<table class="display" id="gridtableID">
		<thead>
			<tr>
				<th class="ui-state-default" nowrap><input class=checkbox
					type="checkbox" name="chkAll" id="chkAll"
					onClick="javascript:fnCheckAll('chkAll')" /></th>
				<th style="width: 5%" class="ui-state-default" nowrap><message:message
						code="sequence" /></th>
				<th style="width: 25%" class="ui-state-default" nowrap><message:message
						code="tableName" />&nbsp;<span style="color: red;">*</span></th>
				<th style="width: 25%" class="ui-state-default" nowrap><message:message
						code="fileName" /></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message
						code="status" /></th>
				<th style="width: 8%" class="ui-state-default" nowrap><message:message
						code="user" /></th>
				<th style="width: 15%" class="ui-state-default" nowrap><message:message code="userName" /></th> 
				<th style="width: 10%" class="ui-state-default" nowrap><message:message
						code="uploadDate" /></th>
			</tr>
		</thead>
		<tbody></tbody>
	</table>
	<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && visionUploadList.size() > 0 ){%>
	document.frmVisionUpload.htxtoffset.value = <%=visionUploadList.size()%>
	<%int intidx = 0;
	for(VisionUploadVb visionUploadVb : visionUploadList){
		if(visionUploadVb.getUploadStatus() == 1 || visionUploadVb.getUploadStatus() == 2){
			isRefresh = true;
		}
		if(intidx >0){ %> 
<%-- 			changeAddImage('<%=intidx-1%>'); 
 --%>		<%}%>
			addControls(<%=intidx%>,false,true);
		<%if (visionUploadVb.isChecked()){%>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtTableSequence"+<%=intidx%>).value = "<%=visionUploadVb.getUploadSequence() %>";
			document.getElementById("txtTableName"+<%=intidx%>).value = "<%=visionUploadVb.getTableName() %>";
			document.getElementById("txtFileName"+<%=intidx%>).value = "<%=visionUploadVb.getFileName() %>";
			document.getElementById("lstVisionUploadStatus"+<%=intidx%>).value = "<%=visionUploadVb.getUploadStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=visionUploadVb.getUploadStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=visionUploadVb.isNewRecord()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=visionUploadVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).value = "<%=visionUploadVb.getMaker()!=0?""+visionUploadVb.getMaker():""%>";
     		document.getElementById("txtMakerName" + <%=intidx%>).value = "<%=visionUploadVb.getMakerName()!=null?""+visionUploadVb.getMakerName():""%>";
     		<%System.out.println("makerName"+visionUploadVb.getMakerName());%>
     		document.getElementById("txtUploadDate" + <%=intidx%>).value = "<%=visionUploadVb.getUploadDate()%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=visionUploadVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=visionUploadVb.getMaker()!=0?""+visionUploadVb.getMaker():""%>";
			document.getElementById("htxtMakerName" + <%=intidx%>).value =  "<%=visionUploadVb.getMaker()!=0?""+visionUploadVb.getMaker():""%>";
			document.getElementById("htxtUploadDate" + <%=intidx%>).value =  "<%=visionUploadVb.getMaker()!=0?""+visionUploadVb.getUploadDate():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=visionUploadVb.getVerifier()!=0?""+visionUploadVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}
				}
			} else {%>
	createControls(20, addProfile);
<%}%>
if(actionSeverity == 'S')
	document.getElementById('idPreviousActionType').value = actionType;
else
	document.getElementById('idPreviousActionType').value = '<%=vObjMain.getPreviousActionType()%>';
var isRefresh = "<%=isRefresh%>";

 if(actionType == "QueryResults"  && (isRefresh == true || isRefresh == "true")){
	 fnStartStopRefresh();
	}
	else{
		stopRefresh();
		isRefresh = false;
}  
 function doRefreshMainPage(){
		if(actionType == "QueryResults"  &&  (isRefresh == true || isRefresh == "true")){
			if($('#txtAutoRefresh').val() == 'Y'){
				setTimeout("fnQuery()",parseInt(1000*refreshSeconds));	
				}
			else{
				stopRefresh();
			}
		}
		if(document.getElementById('frmVisionUpload')){
			if($("#frmVisionUpload").length>0 && $('#txtAutoRefreshMain').val() == 'Y'){
					fnSubmitForm("clearVisionUpload.html","frmVisionUpload");	
			}
		}
	}
function fnStartStopRefresh(){
	 if($('#txtAutoRefresh').val() == 'Y'){
		 $('#txtAutoRefresh').val('N');
		 $('#imgRefStart').css('display','none');
		 $('#imgRefStop').css('display','block');
	 }else{
		 $('#txtAutoRefresh').val('Y');
		 $('#imgRefStart').css('display','block');
		 $('#imgRefStop').css('display','none');
		 setTimeout("doRefreshMainPage()",parseInt(1000*refreshSeconds));
	 }
}
</script>

	<div width="100%" id="divMakerVerifier">

		<div id="addRowGrid">
			<a href="#" title="Add Row"
				onclick="javascript:fnExtraRecAdder(this);" class="msgButton"
				style="text-decoration: none; margin: 0px !important; border-radius: 0px !important;"><message:message
					code="addRow" /></a>
		</div>

		<%
			if (intRecCount >= 1 && "S".equalsIgnoreCase(strSeverity)) {
		%>
		<hr id="hrcol">
		<table style="font-family: Arial; font-weight: bold; font-size: 12px;"
			border="0" width="100%" cellspacing=0>
			<tr>
				<td width="90%" style="visibility: visible; color: #000;">&nbsp;&nbsp;
					<message:message code="displayingRecords" /> <%=displayMessage%>
				</td>
				<%
					if (index > 1) {
				%>
				<td width="100" class="rgt"
					style="visibility: visible; cursor: pointer;"><img
					id="imgprevious" onclick="navPage(-1)" src="images/prev_on.gif"
					title="<message:message code="clickToMovePrevious" />"
					style="cursor: hand;"></td>
				<%
					} else {
				%>
				<td width="100" class="rgt" style="visibility: visible;"><img
					id="imgprevious" onclick="" src="images/prev_off.gif" title="">
				</td>
				<%
					}
						if ((index * pageSize) < totalRows) {
				%>
				<td width="100" class="left"
					style="visibility: visible; cursor: pointer;"><img
					id="imgprevious" onclick="navPage(1);" src="images/next_on.gif"
					title="<message:message code="clickToMoveNext" />"
					style="cursor: hand;"></td>
				<%
					} else {
				%>
				<td width="100" class="left" style="visibility: visible;"><img
					id="imgprevious" onclick="" src="images/next_off.gif" title="">
				</td>
				<%
					}
						if (intRecCount > intDisplaySize)
							intRecCount = intDisplaySize;
				%>
			</tr>
		</table>
		<%
			}
		%>
	</div>
	<%
		if (!"Clear".equalsIgnoreCase(actionType)
				&& strResult.trim().length() > 0) {
			if ("F".equalsIgnoreCase(strSeverity)) {
	%>
	<script>
			actionType = '<%=ValidationUtil.isValid(vObjMain
							.getPreviousActionType()) ? vObjMain
							.getPreviousActionType() : actionType%>';
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>
	<%
		} else if ("S".equalsIgnoreCase(strSeverity)) {
	%>
	<script>
			document.frmVisionUpload.txtTotalRows.value = 0;
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
			var limit = document.frmVisionUpload.elements.length;
			for (i=0;i<limit;i++) {
				document.frmVisionUpload.elements[i].disabled = true;
			}
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
	<%
		}
		}
		if (vObjMain.getTotalRows() > 0
				&& "S".equalsIgnoreCase(strSeverity)) {
	%>
	<script type="text/javaScript">
	disableKeyFieldsMag(true);
</script>
	<%
		}
	%>
	<script type="text/javaScript">
	document.getElementById('idPreviousActionType').value = actionType;
	hideProgressBar();
	var intCount = document.frmVisionUpload.htxtoffset.value;
	<%if ("Clear".equalsIgnoreCase(actionType)
					|| ("QueryResults".equalsIgnoreCase(actionType) && intRecCount == 0)) {%>
		for (intidx=0 ; intidx < intCount ; intidx++){
			document.getElementById("htxtMaker"+intidx).value = currentMaker;
			document.getElementById("txtMaker"+intidx).value = currentMaker;
			document.getElementById("txtMakerName"+intidx).value = currentMakerName;
			document.getElementById("htxtUploadDate"+intidx).value = currentDate;
			document.getElementById("txtUploadDate"+intidx).value= currentDate;
		}
	<%}
			if ("QueryResults".equalsIgnoreCase(actionType) && intRecCount == 0) {%>
		document.getElementById("htxtMaker0").value = <%=vObjMain.getMaker()%>;
		document.getElementById("txtMaker0").value = <%=vObjMain.getMaker()%>;
			document.getElementById("txtMakerName0").value = '<%=vObjMain.getMakerName()%>';
		for (intidx=0 ; intidx < intCount ; intidx++){
		 document.getElementById("txtMakerName"+intidx).value = '<%=vObjMain.getMakerName()%>';
		}
		if(document.getElementById("txtMaker0").value == 0){
			document.getElementById("txtMaker0").value = "";
			document.getElementById("htxtMaker0").value = "";
		}
		document.getElementById("htxtUploadDate0").value = "<%=vObjMain.getUploadDate() != null ? vObjMain
						.getUploadDate() : ""%>";
		document.getElementById("txtUploadDate0").value= "<%=vObjMain.getUploadDate() != null ? vObjMain
						.getUploadDate() : ""%>";
		document.getElementById("txtTableName0").value="<%=vObjMain.getTableName() != null ? vObjMain
						.getTableName() : ""%>";
		document.getElementById("txtFileName0").value="<%=vObjMain.getFileName() != null ? vObjMain
						.getFileName() : ""%>";
	<%}%>	
</script>
</form>
<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();"
			title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message
				code="accountBuckets" />&nbsp;&nbsp; <message:message code='review' /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();"
			title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>"
			style="margin-top: 5px; cursor: pointer;"
			class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message
				code="accountBuckets" />&nbsp;&nbsp;<message:message code='query' /></span>
	</div>
	<div class="slidingDiv"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentSelection"
	class="white_overlaycontentreviewselection"
	style="border: 3px solid #34549A !important; margin: auto !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();"
			title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
<div id="dialog1" class="white_overlaycontentreviewdialog1"
	style="left: 24%">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivdialog1"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentdialog1" class="black_overlaycontentdialog1"></div>
<%
	if (queryPopupLength > 2) {
%>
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
<%
	}
	if (visionUploadList.size() == 0
			&& "QueryResults".equalsIgnoreCase(actionType)) {
%>
<script>
	showAlert("<message:message code='tableUpload' javaScriptEscape='true' />", "<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />", "error", '');
	</script>
<%
	actionType = "Clear";
	}
%>
<style>
#dialog1 {
	background-color: #FFFFFF;
	display: none;
	height: auto;
	width:525px;
	position: absolute;
	top: 20%;
	z-index: 25;
	border-right: 3px solid #005a89;
	border-left: 3px solid #005a89;
	border-bottom: 3px solid #005a89;
	border-top: none;
	left: 7%;
}

.black_overlaycontentdialog1 {
	background-color: #000000;
	display: none;
	height: 100%;
	left: 0;
	opacity: 0.2;
	position: absolute;
	top: 0;
	width: 100%;
}

.white_overlaycontentreviewdialog1 {
	background-color: #ffffff;
	border-top: medium none;
	left: 24%;
	position: absolute;
	top: 5%;
	z-index: 45;
	display: none;
}
</style>

<script type="text/javascript">
	$(function() {
		var intCount = document.frmVisionUpload.htxtoffset.value;
		for(i=0;i< intCount;i++){
			$('#txtUploadDate'+i).datepick();
		}
    });
</script>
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