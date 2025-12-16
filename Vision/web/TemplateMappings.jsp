<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.TemplateMappingsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="MagnifierFunction.jsp"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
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
  	ArrayList arrListAlphaNum = null;
  	ArrayList<TemplateMappingsVb> TemplateMappingsList = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	TemplateMappingsVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	ArrayList<AlphaSubTabVb> reportTypeAC = null;
	ArrayList arrListRecMode = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIAC = (ArrayList) list.get(1);
			reportTypeAC = (ArrayList) list.get(2);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		TemplateMappingsList = new ArrayList();
		vObjMain = new TemplateMappingsVb();
		TemplateMappingsList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (TemplateMappingsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			TemplateMappingsList = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = TemplateMappingsList.size();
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
		vObjMain = (TemplateMappingsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		TemplateMappingsList = (ArrayList)exceptionCode.getResponse();
		intRecCount = TemplateMappingsList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=TemplateMappingsList.size()%>';
var intInitIndex = <%if(TemplateMappingsList.size()<=0){%>0<%}else{%><%=TemplateMappingsList.size() > intDisplaySize ? intDisplaySize : TemplateMappingsList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("txtTemplateID"+i).disabled = booleanValue;
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstTemplateMappingsStatus'+ i).trigger("liszt:updated");
		}
	}
}
function fnSubmitPP(){
	disableKeyFields(false);
	enableFormItems(false);
	
	document.frmTemplateMappings.htxtTemplateID.value = $("#txtTemplateID0").val();
	document.frmTemplateMappings.htxtReportType.value = $("#lstReportType0").val();
	
	if(stringHasValue($("#txtRowStart0").val())){
		document.frmTemplateMappings.htxtRowStart.value = $("#txtRowStart0").val();
	}
	if(stringHasValue($("#txtRowEnd0").val())){
		document.frmTemplateMappings.htxtRowEnd.value = $("#txtRowEnd0").val();
	}
	if(stringHasValue($("#txtColStart0").val())){
		document.frmTemplateMappings.htxtColStart.value = $("#txtColStart0").val();
	}
	if(stringHasValue($("#txtColEnd0").val())){
		document.frmTemplateMappings.htxtColEnd.value = $("#txtColEnd0").val();
	}
	document.frmTemplateMappings.htxtTemplateMappingsStatus.value = $("#lstTemplateMappingsStatus0").val();
	document.frmTemplateMappings.htxtRecordIndicator.value = $("#lstRecordIndicator0").val();
	fnSubmitForm("queryTemplateMappings.html","frmTemplateMappings");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitPP();
}
function fnReviewView(intIndex){
	var templateID = '';
	var rowStart = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtTemplateID'+intIndex)){
		templateID=document.getElementById('txtTemplateID'+intIndex).value;
	}
	if(document.getElementById('txtRowStart'+intIndex)){
		rowStart=document.getElementById('txtRowStart'+intIndex).value;
	}
	var queryString='';
	var queryString='';
	queryString=queryString+'TemplateID='+templateID;
	queryString=queryString+'&RowStart='+rowStart;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    document.getElementById('lightcontentreview').style.display='block';
 	document.getElementById('fadecontentreview').style.display='block';
	if(ajx_req1){
		ajx_req1.abort();
	}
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
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewTemplateMappings.html?'+queryString,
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
  	    },success: function(output) {
			if(output!="" && output!="0"){
				$('#lightcontentreview').html(output);
			}else{
				$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			}
		}
	});
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearTemplateMappings.html","frmTemplateMappings");
}
function fnValidate(operation){
	var flag = false;
	var intCount = document.frmTemplateMappings.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstTemplateMappingsStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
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
function fnDoValidate(intidx){
  document.getElementById("txtTemplateID" + intidx).value = (document.getElementById("txtTemplateID" + intidx).value).toUpperCase();
   	if ((document.getElementById("txtTemplateID" + intidx).value == null || document.getElementById("txtTemplateID" + intidx).value == "")){
		$.msgBox({
		    title:"<message:message code='templateID'/>",
		    content:"<message:message code='alertPleaseentervalueforTemplateID'/>",
		    type:"error",
		    afterClose: function() { document.getElementById("txtTemplateID"+ intidx).focus(); }
		});
		return false;
    }
    if ((document.getElementById("lstReportType" + intidx).value < 0)){
		$.msgBox({
		    title:"<message:message code='reportType'/>",
		    content:"<message:message code='alertPleaseselectvalueforReportType'/>",
		    type:"error",
		    afterClose: function() { 
		    $('#lstReportType'+ intidx).chosen().trigger("liszt:activate");
		    document.getElementById("lstReportType"+ intidx).focus(); }
		});
		return false;
    }
    if (document.getElementById("lstReportType" + intidx).value =="G"){
    	if ((document.getElementById("txtRowStart" + intidx).value == null || document.getElementById("txtRowStart" + intidx).value == "")){
			$.msgBox({
			    title:"<message:message code='rowStart'/>",
			    content:"<message:message code='alertPleaseentervalueforRowStart'/>",
			    type:"error",
			    afterClose: function() { document.getElementById("txtRowStart"+ intidx).focus(); }
			});
			return false;
	    }
	    if ((document.getElementById("txtRowEnd" + intidx).value == null || document.getElementById("txtRowEnd" + intidx).value == "")){
			$.msgBox({
			    title:"<message:message code='rowEnd'/>",
			    content:"<message:message code='alertPleaseentervalueforRowEnd'/>",
			    type:"error",
			    afterClose: function() { document.getElementById("txtRowEnd"+ intidx).focus(); }
			});
			return false;
	    } 
    	if ((document.getElementById("txtColStart" + intidx).value == null || document.getElementById("txtColStart" + intidx).value == "")){
			$.msgBox({
			   title:"<message:message code='colStart'/>",
				content:"<message:message code='alertPleaseentervalueforColStart'/>",
			    type:"error",
			    afterClose: function() { document.getElementById("txtColStart"+ intidx).focus(); }
			});
			return false;
	    }
    	if ((document.getElementById("txtColEnd" + intidx).value == null || document.getElementById("txtColEnd" + intidx).value == "")){
			$.msgBox({
			    title:"<message:message code='colEnd'/>",
				content:"<message:message code='alertPleaseentervalueforColEnd'/>",
			    type:"error",
			    afterClose: function() { document.getElementById("txtColEnd"+ intidx).focus(); }
			});
			return false;
	    }
    }
    if (document.getElementById("lstReportType" + intidx).value =="L"){
    	if ((document.getElementById("txtRowStart" + intidx).value == null || document.getElementById("txtRowStart" + intidx).value == "")){
			$.msgBox({
			    title:"<message:message code='rowStart'/>",
			    content:"<message:message code='alertPleaseentervalueforRowStart'/>",
			    type:"error",
			    afterClose: function() { document.getElementById("txtRowStart"+ intidx).focus(); }
			});
			return false;
	    }
    	if ((document.getElementById("txtColStart" + intidx).value == null || document.getElementById("txtColStart" + intidx).value == "")){
			$.msgBox({
			   title:"<message:message code='colStart'/>",
				content:"<message:message code='alertPleaseentervalueforColStart'/>",
			    type:"error",
			    afterClose: function() { document.getElementById("txtColStart"+ intidx).focus(); }
			});
			return false;
	    }
    	if ((document.getElementById("txtColEnd" + intidx).value == null || document.getElementById("txtColEnd" + intidx).value == "")){
			$.msgBox({
			    title:"<message:message code='colEnd'/>",
				content:"<message:message code='alertPleaseentervalueforColEnd'/>",
			    type:"error",
			    afterClose: function() { document.getElementById("txtColEnd"+ intidx).focus(); }
			});
			return false;
	    }
    }
    if (document.getElementById("lstReportType" + intidx).value =="LH"){
    	if ((document.getElementById("txtRowStart" + intidx).value == null || document.getElementById("txtRowStart" + intidx).value == "")){
			$.msgBox({
			    title:"<message:message code='rowStart'/>",
			    content:"<message:message code='alertPleaseentervalueforRowStart'/>",
			    type:"error",
			    afterClose: function() { document.getElementById("txtRowStart"+ intidx).focus(); }
			});
			return false;
	    }
    	if ((document.getElementById("txtColStart" + intidx).value == null || document.getElementById("txtColStart" + intidx).value == "")){
			$.msgBox({
			   title:"<message:message code='colStart'/>",
				content:"<message:message code='alertPleaseentervalueforColStart'/>",
			    type:"error",
			    afterClose: function() { document.getElementById("txtColStart"+ intidx).focus(); }
			});
			return false;
	    }
    }
    
   	if ((document.getElementById("lstTemplateMappingsStatus" + intidx).value == null || document.getElementById("lstTemplateMappingsStatus" + intidx).value == "-1")){
		document.getElementById("lstTemplateMappingsStatus"+ intidx).value = 0;
		$('#lstTemplateMappingsStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addTemplateMappings.html","frmTemplateMappings");
	}
}
function fnModify(){
 var intCount = document.frmTemplateMappings.htxtoffset.value;
 var flagDel = false;
	  for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
		 var HiddenReportType = document.getElementById("htxtReportType" + intidx).value ;
		 var reportTypeNext =document.getElementById("lstReportType" + intidx).value ; 
		 var RowStartType =document.getElementById("txtRowStart" + intidx).value ; 
		 var RowEndType =document.getElementById("txtRowEnd" + intidx).value ; 
		 var ColStartType =document.getElementById("txtColStart" + intidx).value ; 
		 var ColEndType =document.getElementById("txtColEnd" + intidx).value ; 
		 var HiddenRowStartType = document.getElementById("htxtRowStartxbrl" + intidx).value ;
		 var HiddenRowEndType = document.getElementById("htxtRowEndxbrl" + intidx).value ;
		 var HiddenColStartType = document.getElementById("htxtColStartxbrl" + intidx).value ;
		 var HiddenColEndType = document.getElementById("htxtColEndxbrl" + intidx).value ;
			if (HiddenReportType!=reportTypeNext || HiddenRowStartType!=RowStartType || HiddenRowEndType!=RowEndType
					||HiddenColStartType!=ColStartType||HiddenColEndType!=ColEndType){
			        flagDel=true;
		      }
		   }
		}
	if(fnValidate('Modify')){
	if(flagDel==true){
	 $.msgBox({
		      title:"<message:message code='confirm' javaScriptEscape='true' />",
		      content:"<message:message code='alertRecordwillbedeletedPermanentlyClickYestoproceedXBRLConfig' javaScriptEscape='true' /> ",
		      type: "confirm",
		      buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		      success: function (result) {
		         if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		           fnSubmitForm("modifyTemplateMappings.html","frmTemplateMappings");
		           }
	           }
	    });
	}else{
	  fnSubmitForm("modifyTemplateMappings.html","frmTemplateMappings");
	}
 }
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteTemplateMappings.html","frmTemplateMappings");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectTemplateMappings.html","frmTemplateMappings");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveTemplateMappings.html","frmTemplateMappings");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
	fnRowClick(intRecordno);
}
 
 
function fnOnChange(intRecordno,obj){
	document.getElementById("chk"+intRecordno).checked = true;
} 
function fnOnChangeForReportType(intRecordno,obj){
	document.getElementById("chk"+intRecordno).checked = true;
	if(obj.value =="-1"){ 
	    document.getElementById("txtRowStart"+intRecordno).disabled = true;
	    document.getElementById("txtRowEnd"+intRecordno).disabled = true;
	    document.getElementById("txtColStart"+intRecordno).disabled = true;
	    document.getElementById("txtColEnd"+intRecordno).disabled = true;
	    document.getElementById("txtRowStart"+intRecordno).value = "";
	    document.getElementById("txtRowEnd"+intRecordno).value = "";
	    document.getElementById("txtColStart"+intRecordno).value = "";
	    document.getElementById("txtColEnd"+intRecordno).value = "";
	}else if(obj.value =="LH"){ /* Note :  If Listreport : Row start,ColStart,ColEnd Mandatory then RowEnd will be infinity. */
	    document.getElementById("txtRowStart"+intRecordno).disabled = false;
	    document.getElementById("txtRowEnd"+intRecordno).disabled = true;
	    document.getElementById("txtRowEnd"+intRecordno).value = "";
	    document.getElementById("txtColStart"+intRecordno).disabled = false;
	    document.getElementById("txtColEnd"+intRecordno).disabled = true;
	    document.getElementById("txtColEnd"+intRecordno).value = "";
	}else if(obj.value =="L"){ /* Note: If SpecificCell/CrossTab (Rowstart,RowEnd,ColStart,ColEnd Fields should be disabled.) */
	    document.getElementById("txtRowStart"+intRecordno).disabled = false;
	    document.getElementById("txtRowEnd"+intRecordno).disabled = true;
	    document.getElementById("txtRowEnd"+intRecordno).value = "";
	    document.getElementById("txtColStart"+intRecordno).disabled = false;
	    document.getElementById("txtColEnd"+intRecordno).disabled = false;
	}else{
	    document.getElementById("txtRowStart"+intRecordno).disabled = false;
	    document.getElementById("txtRowEnd"+intRecordno).disabled = false;
	    document.getElementById("txtColStart"+intRecordno).disabled = false;
	    document.getElementById("txtColEnd"+intRecordno).disabled = false;
	    document.getElementById("txtRowStart"+intRecordno).value = "";
	    document.getElementById("txtRowEnd"+intRecordno).value = "";
	    document.getElementById("txtColStart"+intRecordno).value = "";
	    document.getElementById("txtColEnd"+intRecordno).value = "";
	}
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
			$('#gridtableID > tbody').append('<tr id="trRowId'+intIndex+'" class="'+cls+'"><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    e1.setAttribute('onClick', "fnRowClick("+ intIndex + ")");
    e1.id  = 'trRowId'+ intIndex + ''; 
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='center';
    td2.align='left';
    td3.align='center';
    td4.align='left';
    td5.align='left';
    td6.align='left';
    td7.align='left';
    td8.align='left';
    td9.align='left';
    td10.align='center';
    td11.align='center';
    td12.align='center';
    
    td1.innerHTML= " <input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    strInnerHtml ="<input class=' x-form-text x-form-field' type='text' name='txtTemplateID"+ intIndex + "' id='txtTemplateID"+ intIndex + "' value='' style='width:85%;text-transform: uppercase;' size=45 maxlength=45 onkeypress='fnEnterAlphaNumberMenu(event, this);' onChange='fnOnChange("+intIndex+",this)'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgTemplateId"+intIndex+"' onClick=\"fnTemplateName('txtTemplateID"+ intIndex + "', '', '<message:message code='dataInputTemplateName'/>')\" style='cursor:pointer;' >";
    td2.innerHTML=strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstReportType"+ intIndex + "'  id='lstReportType"+ intIndex + "' onChange=\"fnOnChangeForReportType('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'>- Select -</option>";
    <% for(AlphaSubTabVb alphaSubTabVb: reportTypeAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>'><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
     td3.innerHTML= strInnerHtml;
    //Row start
    td4.innerHTML= "<input disabled class='x-form-text x-form-field' type='text' name='txtRowStart"+ intIndex + "' id='txtRowStart"+ intIndex + "' value='' style='width:96.7%' size=45 maxlength=5 onkeypress='return blockNonNumbers(this, event, false, false);' onkeyup='return blockNonNumbers(this, event, false, false)' onBlur='fnRowStartValidation(this);' onChange='fnOnChange("+intIndex+",this)'>";
    //Row End
    td5.innerHTML= "<input disabled class='x-form-text x-form-field'   type='text' name='txtRowEnd"+ intIndex + "' id='txtRowEnd"+ intIndex + "' value='' style='width:96.4%' size=45 maxlength=5 onkeypress='return blockNonNumbers(this, event, false, false);' onkeyup='return blockNonNumbers(this, event, false, false)' onBlur='fnRowEndValidation(this);' onChange='fnOnChange("+intIndex+",this)'>";
	//Col Start
    td6.innerHTML= "<input disabled class='x-form-text x-form-field'   type='text' name='txtColStart"+ intIndex + "' id='txtColStart"+ intIndex + "' value='' style='width:96.4%' size=45 maxlength=5 onkeypress='return blockNonNumbers(this, event, false, false);' onkeyup='return blockNonNumbers(this, event, false, false)' onBlur='fnColStartValidation(this);' onChange='fnOnChange("+intIndex+",this)'>";
	//Col End
    td7.innerHTML= "<input disabled class='x-form-text x-form-field'   type='text' name='txtColEnd"+ intIndex + "' id='txtColEnd"+ intIndex + "' value='' style='width:96.4%' size=45 maxlength=5 onkeypress='return blockNonNumbers(this, event, false, false);' onkeyup='return blockNonNumbers(this, event, false, false)' onBlur='fnColEndValidation(this);' onChange='fnOnChange("+intIndex+",this)'>";
    //Status
    strInnerHtml = "<select class='chosen-select' style='width:100%'  name='lstTemplateMappingsStatus"+ intIndex + "'  id='lstTemplateMappingsStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
     strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtDataBaseStatus" + intIndex + "' id='htxtDataBaseStatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtReportType" + intIndex + "' id = 'htxtReportType" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtRowStartxbrl" + intIndex + "' id = 'htxtRowStartxbrl" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtRowEndxbrl" + intIndex + "' id = 'htxtRowEndxbrl" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtColStartxbrl" + intIndex + "' id = 'htxtColStartxbrl" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtColEndxbrl" + intIndex + "' id = 'htxtColEndxbrl" + intIndex + "'> ";
    
    td8.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for(NumSubTabVb numSubTabVb: recordIAC){%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=numSubTabVb.getNumSubTab()%>' ><%=numSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td9.innerHTML= strInnerHtml;
	//Maker
    td10.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td11.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td12.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td12.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
	
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#trRowId'+intIndex+'').length > 0){
		$('#trRowId'+intIndex+'').attr('onClick', "fnRowClick("+ intIndex + ")");
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').html(td1);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td2);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td3);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td4);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td5);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td6);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td7);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td8);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td9);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td10);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td11);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td12);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }

function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var intCount = document.frmTemplateMappings.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmTemplateMappings.htxtoffset.value = intidx;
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
		var intCount = document.frmTemplateMappings.htxtoffset.value;
	 });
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
	var tottalRowCount =document.frmTemplateMappings.htxtoffset.value;
	for(var idx=0; idx < tottalRowCount; idx++){
		fnRowClick(idx);
	} 	
}  
function navPage(d){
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
	fnSubmitForm("queryTemplateMappings.html","frmTemplateMappings");
}
function enableFormItems(value){
	var limit = document.frmTemplateMappings.elements.length;
	for (i=0;i<limit;i++) {
		document.frmTemplateMappings.elements[i].disabled = value;
	}
	var intCount = document.frmTemplateMappings.htxtoffset.value;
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
                    { width: "10%" },
                    { width: "7%" },
                    { width: "7%" },
                    { width: "7%" },
                    { width: "7%" },
                    { width: "7%" },
                    { width: "12%" },
                    { width: "6%" },
                    { width: "6%" },
                    { width: "6%" }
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

function fnalertSpecific(obj){
	 $.msgBox({
		 title:"<message:message code='specificCellList'/>",
		 content:'<message:message code="alertforSpecificCellList"/>',
		 type:"error",
		 afterClose: function() { document.getElementById(obj.id).focus(); }
	  });
}

function fnOnblurspecific(obj){
	var thisValue =  obj.value;
	if(thisValue != "" && thisValue != "undefined" && thisValue != null){
		thisValue =  thisValue.toString();
		if(thisValue.indexOf('|') === -1){ //If No pipeline "|" 
	 		 if(thisValue.indexOf(',') === -1){//If No Comma "," 
					fnalertSpecific(obj);
					return false;
	 		 }else{
		 		 if((thisValue.split(',').length-1) > 1 ){ 
				      fnalertSpecific(obj);
				      return false;
				 }else{
		 		 	 var bfrComma = thisValue.toString().split(",")[0]; // Before Comma
					 var afrComma = thisValue.toString().split(",")[1]; // After Comma
					 if(bfrComma =="" || bfrComma ==null){ // Before comma not empty
						fnalertSpecific(obj);
					  }else if(afrComma =="" || afrComma ==null){ // Before comma not empty
						fnalertSpecific(obj);
						return false;
					  } 
				}
	 		 }
		}else{ 
			var SpecificArray = thisValue.toString().split("|");
			jQuery.each( SpecificArray, function( i, val ) {
			   val = val.toString();
			   if((val.split(',').length-1) > 1 ){//If More than one Comma inside Pipeline
			      fnalertSpecific(obj);
			      return false;
			   }else if(val.indexOf(',') === -1){//If No Comma ","
		 		   fnalertSpecific(obj);
		 		   return false;
			   }else{
			    	 var bfrComma = val.split(",")[0]; // Before Comma
					 var afrComma = val.split(",")[1]; // After Comma
					 if(bfrComma =="" || bfrComma ==null){ // Before comma not empty
						fnalertSpecific(obj); 
					  }else if(afrComma =="" || afrComma ==null){ // Before comma not empty
						fnalertSpecific(obj);
						return false;
					  } 
			   }
			});
		}
	}
}

function fnSpecificCellValidation(obj, e, allowDecimal, allowNegative){ // Allow numbers,comma,Pippeline Ex: 1,2|3,4|5,6
	var key;
	var isCtrl = false;
	var keychar;
	var reg;
	if(window.event) {
		key = e.keyCode;
		isCtrl = window.event.ctrlKey
	}
	else if(e.which) {
		key = e.which;
		isCtrl = e.ctrlKey;
	}
	if (isNaN(key)) return true;
	keychar = String.fromCharCode(key);
	// check for backspace or delete, or if Ctrl was pressed
	if (key == 8 ){
		return true;
	}
	reg = /\d/;
	var isFirstD = allowDecimal ? keychar == ',': false;
	var isFirstP = allowDecimal ? keychar == '|': false;
	return isFirstD  || isFirstP || reg.test(keychar);
}

function fnRowStartValidation(obj){  
	var rowStartValue= obj.value;
	var rowEndValue= $(obj).parent().next().find('input').val();
	var reportRowStart=$(obj).parent().prev().find('select').val();
	if(rowStartValue !="" && rowEndValue !=""){
			rowStartValue = parseInt(rowStartValue);
		    rowEndValue = parseInt(rowEndValue);
		    if(reportRowStart!="L" && reportRowStart!="LH"){
			if(rowStartValue > rowEndValue){
				$.msgBox({
				 title:"<message:message code='error' javaScriptEscape='true'/>",
				 content:"<message:message code='alertRowEndshouldnotbelessthanRowStart'/>",
				 type:"error",
				 afterClose: function() {
				 document.getElementById(obj.id).value="";
				 document.getElementById(obj.id).focus(); }
			   });
			}
	   } 
	}
}

function fnRowEndValidation(obj){  
	var rowEndValue= obj.value;
	var rowStartValue= $(obj).parent().prev().find('input').val();
	var reporttype=$(obj).parent().prev().prev().find('select').val();
	if(rowStartValue !="" && rowEndValue !=""){
	    rowEndValue = parseInt(rowEndValue);
	    rowEndValue = parseInt(rowEndValue);
	    if(reporttype!="L" && reporttype!="LH"){
	    if(rowStartValue > rowEndValue ){
			$.msgBox({
				 title:"<message:message code='error' javaScriptEscape='true'/>",
				 content:"<message:message code='alertRowEndshouldnotbelessthanRowStart'/>",
				 type:"error",
				 afterClose: function() {
				  document.getElementById(obj.id).value="";
				  document.getElementById(obj.id).focus(); 
				 }
		     });
		 }
	   }
	} 
}
function fnColStartValidation(obj){  
	var colStartValue= obj.value;
	var colEndValue= $(obj).parent().next().find('input').val();
		var reportidcolend=$(obj).parent().prev().prev().prev().find('select').val();
		if(colStartValue !="" && colEndValue !="" ){
			colStartValue = parseInt(colStartValue);
		    colEndValue = parseInt(colEndValue);
		   if(reportidcolend!="LH"){
			if(colStartValue > colEndValue){
				$.msgBox({
					 title:"<message:message code='error' javaScriptEscape='true'/>",
					 content:"<message:message code='alertColEndshouldnotbelessthanColStart'/>",
					 type:"error",
					 afterClose: function() { 
					 document.getElementById(obj.id).value="";
					 document.getElementById(obj.id).focus(); }
			   });
			}
		}
	}
}

function fnColEndValidation(obj){  
	var colEndValue= obj.value;
	var colStartValue= $(obj).parent().prev().find('input').val();
	var reportidcolend=$(obj).parent().prev().prev().prev().prev().find('select').val();
	if(colStartValue !="" && colEndValue !=""){
	    colStartValue = parseInt(colStartValue);
	    colEndValue = parseInt(colEndValue);
	    if(reportidcolend!="LH"){
			    if(colStartValue > colEndValue ){
						$.msgBox({
							 title:"<message:message code='error' javaScriptEscape='true'/>",
							 content:"<message:message code='alertColEndshouldnotbelessthanColStart'/>",
							 type:"error",
							 afterClose: function() {
							  document.getElementById(obj.id).value="";
							  document.getElementById(obj.id).focus(); }
					   });
				}
	       }
	} 
}
function fnTemplateName(txtTemplateID, txtTempNameDesc,title){
   var query = "SELECT TEMPLATE_NAME,GENERAL_DESCRIPTION FROM TEMPLATE_NAMES WHERE TEMPLATE_STATUS=0";
	var templateID = document.getElementById(txtTemplateID).value;
	if(stringHasValue(templateID)){
		query =  query+" AND TEMPLATE_NAME LIKE ___"+templateID+"---! ";
	}
	query = query + " ORDER BY TEMPLATE_NAME";
	fnQueryString(txtTemplateID,'', txtTempNameDesc, "<message:message code='templateName'/>", "<message:message code='description'/>", '', title, query, 2,'GENERAL_DESCRIPTION');
}
</script>
<form action="post" name="frmTemplateMappings" id="frmTemplateMappings">
		<input type="hidden" id="idPreviousActionType" name="previousActionType" /> 
		<input type="hidden" name="currentPage"	id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>" /> 
		<input type="hidden" name="templateID" id="htxtTemplateID" value="" /> 
		<input type="hidden" name="reportType" id="htxtReportType"  value="" /> 
		<input type="hidden" name="rowStart" id="htxtRowStart"  value="" /> 
		<input type="hidden" name="rowEnd" id="htxtRowEnd"  value="" /> 
		<input type="hidden" name="colStart" id="htxtColStart"  value="" /> 
		<input type="hidden" name="colEnd" id="htxtColEnd"  value="" /> 
		<input type="hidden" name="Mappings_Status" id="htxtTemplateMappingsStatus"  value="" />
		<input type="hidden" name="recordIndicator" id="htxtRecordIndicator"  value="" /> 
		<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>" /> 
		<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>" /> 
		<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>" /> 
		<input type="hidden" name="isPagination" id="isPagination" value="false" /> 
		<input type="hidden" name="htxtoffset" value="<%=TemplateMappingsList.size()%>" />
        <input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table class="display" id="gridtableID">
		<thead>
			<tr>
				<th class="ui-state-default" nowrap> 
				<input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')" /></th>
				<th style="width: 15%" class="ui-state-default" nowrap><message:message code="templateName" />&nbsp;<font color="#FF0000">*</font></th>
				<th style="width: 7%" class="ui-state-default" nowrap><message:message code="reportType" /></th>
				<th style="width: 7%" class="ui-state-default" nowrap><message:message code="rowStart" /></th>
				<th style="width: 7%" class="ui-state-default" nowrap><message:message code="rowEnd" /></th>
				<th style="width: 7%" class="ui-state-default" nowrap><message:message code="colStart" /></th>
				<th style="width: 7%" class="ui-state-default" nowrap><message:message code="colEnd" /></th>
				<th style="width: 7%" class="ui-state-default" nowrap><message:message code="status" /></th>
				<th style="width: 12%" class="ui-state-default" nowrap><message:message	code="recordIndicator" /></th>
				<th style="width: 6%" class="ui-state-default" nowrap><message:message code="maker" /></th>
				<th style="width: 6%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
				<th style="width: 6%" class="ui-state-default" nowrap><message:message code="review" /></th>
			</tr>
		</thead>
		<tbody></tbody>
	</table>

	<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && TemplateMappingsList.size() > 0 ){%>
	document.frmTemplateMappings.htxtoffset.value = <%=TemplateMappingsList.size()%>;
	
	<%int intidx = 0;
	for(TemplateMappingsVb templateMappingsVb : TemplateMappingsList){
		if(intidx >0){ %> 
		<%}
		
		if(templateMappingsVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}%>
        <%if (templateMappingsVb.isChecked()){ %>
    		document.getElementById("chk" + <%=intidx%>).checked = true;
     	<%}%>
     	var TemplateIDValue = "<%=templateMappingsVb.getTemplateID()%>";
     	var ReportTypeValue = "<%=templateMappingsVb.getReportType()%>";
     	var RowStartValue = "<%=templateMappingsVb.getRowStart()%>";
     		if(RowStartValue == null || RowStartValue =="null" || RowStartValue =="" || RowStartValue == '-1'){RowStartValue="";}
     	var RowEndValue = "<%=templateMappingsVb.getRowEnd() %>";
     		if(RowEndValue == null || RowEndValue =="null" || RowEndValue =="" || RowEndValue == '-1'){RowEndValue="";}
     	var ColStartValue = "<%=templateMappingsVb.getColStart()%>";
     		if(ColStartValue == null || ColStartValue =="null" || ColStartValue == -1){ColStartValue="";}
		var ColEndValue = "<%=templateMappingsVb.getColEnd()%>";
			if(ColEndValue == null || ColEndValue =="null" || ColEndValue == -1){ColEndValue="";}
		var Mappings_StatusValue = "<%=templateMappingsVb.getMappings_Status() %>";
		
        document.getElementById("txtTemplateID<%=intidx%>").value = TemplateIDValue;
		document.getElementById("lstReportType<%=intidx%>").value = ReportTypeValue;
		document.getElementById("txtRowStart<%=intidx%>").value = RowStartValue;
		document.getElementById("txtRowEnd<%=intidx%>").value = RowEndValue;
		document.getElementById("txtColStart<%=intidx%>").value = ColStartValue;
		document.getElementById("txtColEnd<%=intidx%>").value = ColEndValue;
		document.getElementById("htxtRowStartxbrl<%=intidx%>").value = RowStartValue;
		document.getElementById("htxtRowEndxbrl<%=intidx%>").value = RowEndValue;
		document.getElementById("htxtColStartxbrl<%=intidx%>").value = ColStartValue;
		document.getElementById("htxtColEndxbrl<%=intidx%>").value = ColEndValue;
		document.getElementById("lstTemplateMappingsStatus<%=intidx%>").value = Mappings_StatusValue;
		
		if(ReportTypeValue !='CR' && ReportTypeValue !='SPECIFIC'){
			document.getElementById("txtRowStart<%=intidx%>").disabled = false;
			document.getElementById("txtRowEnd<%=intidx%>").disabled = false;
			document.getElementById("txtColStart<%=intidx%>").disabled = false;
			document.getElementById("txtColEnd<%=intidx%>").disabled = false;
		}else{
		    document.getElementById("txtRowStart<%=intidx%>").disabled = true;
			document.getElementById("txtRowEnd<%=intidx%>").disabled = true;
			document.getElementById("txtColStart<%=intidx%>").disabled = true;
			document.getElementById("txtColEnd<%=intidx%>").disabled = true;
		}

		if(ReportTypeValue=='LH'){
			document.getElementById("txtRowEnd<%=intidx%>").disabled = true;
		    document.getElementById("txtRowEnd<%=intidx%>").value = "";
		    document.getElementById("txtColEnd<%=intidx%>").disabled = true;
		    document.getElementById("txtColEnd<%=intidx%>").value = "";
		}
		if(ReportTypeValue=='L'){
			document.getElementById("txtRowEnd<%=intidx%>").disabled = true;
		    document.getElementById("txtRowEnd<%=intidx%>").value = "";
		}
		document.getElementById("htxtnewflag<%=intidx%>").value="<%=templateMappingsVb.isNewRecord()%>";
		document.getElementById("lstRecordIndicator<%=intidx%>").value = "<%=templateMappingsVb.getRecordIndicator()%>";
		document.getElementById("htxtDataBaseStatus<%=intidx%>").value="<%=templateMappingsVb.getDbStatus()%>";
		document.getElementById("htxtdatabasestatus<%=intidx%>").value="<%=templateMappingsVb.getDbStatus()%>";
		document.getElementById("htxtdatabaserecodindicator<%=intidx%>").value="<%=templateMappingsVb.getRecordIndicator()%>";
		document.getElementById("htxtDateLastModified<%=intidx%>").value = "<%=templateMappingsVb.getDateLastModified()%>";
		document.getElementById("htxtReportType<%=intidx%>").value = ReportTypeValue;
		document.getElementById("txtMaker<%=intidx%>").innerHTML = "<%=templateMappingsVb.getMaker()!=0?""+templateMappingsVb.getMaker():""%>";
		document.getElementById("txtVerifier<%=intidx%>").innerHTML = "<%=templateMappingsVb.getVerifier()!=0?""+templateMappingsVb.getVerifier():""%>";
		document.getElementById("htxtDateCreated<%=intidx%>").value = "<%=templateMappingsVb.getDateCreation()%>";
        document.getElementById("htxtMaker<%=intidx%>").value =  "<%=templateMappingsVb.getMaker()!=0?""+templateMappingsVb.getMaker():""%>";
        document.getElementById("htxtVerifier<%=intidx%>").value = "<%=templateMappingsVb.getVerifier()!=0?""+templateMappingsVb.getVerifier():""%>";		
		
	
	<%
	intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr onClick="fnRowClick(<%=intRecCount-1%>)" id="trRowId<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
	}else {%>
createControls(20, addProfile);
<%}%>
</script>
	<div width="100%" id="divMakerVerifier">
		<div id="addRowGrid">
			<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style=" text-decoration:none; margin:0px !important; border-radius:0px !important;"><message:message	code="addRow" /></a>
		</div>
		<% if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
			<hr id="hrcol">
				<table style="font-family: Arial; font-weight: bold;" border="0" width="100%" cellspacing=0>
					<tr>
						<td width="90%" style="visibility: visible; color: #000;">&nbsp;&nbsp;<message:message code="displayingRecords" /> <%=displayMessage%></td>
						<%if(index > 1){%>
							<td width="100" class="rgt"	style="visibility: visible; cursor: pointer;"><img id="imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor: hand;"></td>
						<%}else{%>
							<td width="100" class="rgt" style="visibility: visible;"><img id="imgprevious" onclick="" src="images/prev_off.gif" title=""></td>
						<%}if ((index * pageSize) < totalRows){%>
							<td width="100" class="left" style="visibility: visible; cursor: pointer;"><img	id="imgprevious" onclick="navPage(1);" src="images/next_on.gif"	title="<message:message code="clickToMoveNext" />"	style="cursor: hand;"></td>
						<%}else{%>
							<td width="100" class="left" style="visibility: visible;"><img	id="imgprevious" onclick="" src="images/next_off.gif" title="">	</td>
						<%}if(intRecCount > intDisplaySize)
							 intRecCount = intDisplaySize ;
						%>
					</tr>
				</table>
		<%}%>
	</div>
</form>

<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){
%>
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
		document.frmTemplateMappings.txtTotalRows.value = 0;
		$.msgBox({
		    title:"<message:message code='success' javaScriptEscape='true' />",
		    content:"<%=strResult%>"
		});
		enableFormItems(true);
		document.getElementById("divMakerVerifier").style.display='none';
	</script>
<%}}
	if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){
%>
	<script language="JavaScript">
		disableKeyFields(true);
	</script>
<%}%>
<script language="JavaScript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>

<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title">Menu Maintenance <message:message	code='review' /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="fadecontent" class="black_overlaycontent"></div>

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