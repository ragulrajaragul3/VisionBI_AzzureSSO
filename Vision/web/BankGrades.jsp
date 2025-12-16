<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.BankGradesVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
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
  	ArrayList arrListAlphaNum = null;
  	ArrayList<BankGradesVb> bankGradesList = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	BankGradesVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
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
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		bankGradesList = new ArrayList();
		vObjMain = new BankGradesVb();
		bankGradesList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (BankGradesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			bankGradesList = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = bankGradesList.size();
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
		vObjMain = (BankGradesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		bankGradesList = (ArrayList)exceptionCode.getResponse();
		intRecCount = bankGradesList.size();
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
dynamicRowsSize = '<%=bankGradesList.size()%>';
var intInitIndex = <%if(bankGradesList.size()<=0){%>0<%}else{%><%=bankGradesList.size() > intDisplaySize ? intDisplaySize : bankGradesList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("txtBankGrade"+i).disabled = booleanValue;
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstBankGradeStatus'+ i).trigger("liszt:updated");
		}
	}
}
function fnSubmitPP(){
	disableKeyFields(false);
	enableFormItems(false);
	document.frmBankGrades.htxtBankGrade.value = document.getElementById("txtBankGrade0").value;
	document.frmBankGrades.htxtBankGradeDescription.value = document.getElementById("txtBankGradeDescription0").value;
	document.frmBankGrades.htxtBankGradeStatus.value = document.getElementById("lstBankGradeStatus0").value;
	document.frmBankGrades.htxtBankGradeSequence.value = document.getElementById("txtBankGradeSequence0").value;
	document.frmBankGrades.htxtRecordIndicator.value = document.getElementById("lstRecordIndicator0").value;
	fnSubmitForm("queryBankGrades.html","frmBankGrades");	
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
	fnSubmitPP();
}
function fnReviewView(intIndex){
	var customerAttribute = '';
	if(document.getElementById('txtBankGrade'+intIndex)){
		customerAttribute=document.getElementById('txtBankGrade'+intIndex).value;
	}
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	var queryString='';
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'gradeCode='+customerAttribute;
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
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewBankGrades.html?'+queryString,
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
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearBankGrades.html","frmBankGrades");
}
function fnValidate(operation){
	var flag = false;
	var intCount = document.frmBankGrades.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstBankGradeStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
	}
	//if(flag == false && Operations.ADD_ROW != operation){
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
   	if ((document.getElementById("txtBankGrade" + intidx).value == null || document.getElementById("txtBankGrade" + intidx).value == "")){
		$.msgBox({
		    title:"<message:message code='gradeCode' javaScriptEscape='true' />",
		    content:"<message:message code='alertGradeCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtBankGrade"+ intidx).focus(); }
		});
		return false;
    }
    if ((document.getElementById("txtBankGradeDescription" + intidx).value == null || document.getElementById("txtBankGradeDescription" + intidx).value == "")){
		$.msgBox({
		    title:"<message:message code='gradeDescription' javaScriptEscape='true' />",
		    content:"<message:message code='alertGradeDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtBankGradeDescription"+ intidx).focus(); }
		});
		return false;
    }
    if ((document.getElementById("txtBankGradeSequence" + intidx).value == null || document.getElementById("txtBankGradeSequence" + intidx).value == "")){
		$.msgBox({
		    title:"<message:message code='gradeSequence' javaScriptEscape='true' />",
		    content:"<message:message code='alretGradeSequence' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtBankGradeSequence"+ intidx).focus(); }
		});
		return false;
    }
   	if ((document.getElementById("lstBankGradeStatus" + intidx).value == null || document.getElementById("lstBankGradeStatus" + intidx).value == "-1")){
		document.getElementById("lstBankGradeStatus"+ intidx).value = 0;
		$('#lstBankGradeStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addBankGrades.html","frmBankGrades");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyBankGrades.html","frmBankGrades");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteBankGrades.html","frmBankGrades");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectBankGrades.html","frmBankGrades");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveBankGrades.html","frmBankGrades");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='left';
    td7.align='center';
    td8.align='center';
    td9.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    td2.innerHTML= " <input class=' x-form-text x-form-field' type='text' name='txtBankGrade"+ intIndex + "' id='txtBankGrade"+ intIndex + "' value='' style='width:94%;text-transform: uppercase;' size=42 maxlength=10 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);onChange=fnChangedRecord("+ intIndex +");'>";
    td3.innerHTML= "<input class=' x-form-text x-form-field' type='text' name='txtBankGradeDescription"+ intIndex + "' id='txtBankGradeDescription"+ intIndex + "' value='' style='width:96%;' size=80 maxlength=45 onBlur='fnChangedRecord("+ intIndex +");'>";
    td4.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtBankGradeSequence"+ intIndex + "' id='txtBankGradeSequence"+ intIndex + "' value='' style='text-align:right;width:90%' size=40 maxlength=3 onkeypress='return blockNonNumbers(this, event, false, false);' onKeyUp='blockNonNumbers(this, event, false, false);onChange=fnChangedRecord("+ intIndex +");' >";

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstBankGradeStatus"+ intIndex + "'  id='lstBankGradeStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for(NumSubTabVb numSubTabVb: statusAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=numSubTabVb.getNumSubTab()%>' ><%=numSubTabVb.getDescription()%></option>";
     <%}%>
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
    td5.innerHTML= strInnerHtml;
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for(NumSubTabVb numSubTabVb: recordIAC){%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=numSubTabVb.getNumSubTab()%>' ><%=numSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td6.innerHTML= strInnerHtml;
	    //Maker
    td7.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td8.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td9.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td9.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }

function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var intCount = document.frmBankGrades.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmBankGrades.htxtoffset.value = intidx;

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
			var intCount = document.frmBankGrades.htxtoffset.value;
			/* for (intidx=0 ; intidx < intCount ; intidx++){
				$('.businessDate').datepick();
			} */		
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
	fnSubmitForm("queryBankGrades.html","frmBankGrades");
}
function enableFormItems(value){
	var limit = document.frmBankGrades.elements.length;
	for (i=0;i<limit;i++) {
		document.frmBankGrades.elements[i].disabled = value;
	}
	var intCount = document.frmBankGrades.htxtoffset.value;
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
                  { width: "10%" },
                  { width: "20%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "15%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" }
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
<form  action="post" name="frmBankGrades" id="frmBankGrades">
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
<input type="hidden" name="gradeCode" id="htxtBankGrade" />
<input type="hidden" name="gradeDescription" id="htxtBankGradeDescription" />
<input type="hidden" name="gradeStatus" id="htxtBankGradeStatus" />
<input type="hidden" name="gradeSequence" id="htxtBankGradeSequence" />
<input type="hidden" name="recordIndicator" id="htxtRecordIndicator" />
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<input type="hidden" name="isPagination" id="isPagination" value="false"/>
<input type= "hidden" name="htxtoffset" value="<%=bankGradesList.size()%>">
   <table class="display" id="gridtableID">
           <thead>
               <tr>
					<th style="width: 3% !important;"   class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
					<th style="width: 10% !important;"  class="ui-state-default" nowrap><message:message code="gradeCode"/>&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width: 20% !important;"  class="ui-state-default" nowrap><message:message code="gradeDescription" /></th>
			        <th style="width: 10% !important;"  class="ui-state-default" nowrap><message:message code="sequence" /></th>
			        <th style="width: 10% !important;"  class="ui-state-default" nowrap><message:message code="status" /></th>  
			        <th style="width: 15% !important;"  class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
			        <th style="width: 8% !important;"  class="ui-state-default" nowrap><message:message code="maker" /></th>
			        <th style="width: 8% !important;"  class="ui-state-default" nowrap><message:message code="verifier" /></th>
			        <th style="width: 8% !important;"  class="ui-state-default" nowrap><message:message code="review" /></th>
		        </tr>
           </thead>
		<tbody></tbody>
	</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && bankGradesList.size() > 0 ){%>
	document.frmBankGrades.htxtoffset.value = <%=bankGradesList.size()%>;
	<%int intidx = 0;
	for(BankGradesVb bankGradesVb : bankGradesList){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}
		
		if(bankGradesVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}%>
        <%if (bankGradesVb.isChecked()){ %>
    		document.getElementById("chk" + <%=intidx%>).checked = true;
     	<%}%>		
        document.getElementById("txtBankGrade"+<%=intidx%>).value = "<%=bankGradesVb.getGradeCode() %>";
		document.getElementById("txtBankGradeDescription"+<%=intidx%>).value = "<%=bankGradesVb.getGradeDescription()%>";
		document.getElementById("txtBankGradeSequence"+<%=intidx%>).value = "<%=bankGradesVb.getGradeSequence()%>";
		document.getElementById("lstBankGradeStatus"+<%=intidx%>).value = "<%=bankGradesVb.getGradeStatus()%>";
		document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=bankGradesVb.isNewRecord()%>";
		document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=bankGradesVb.getRecordIndicator()%>";
		document.getElementById("htxtDataBaseStatus" + <%=intidx%>).value="<%=bankGradesVb.getDbStatus()%>";
		document.getElementById("htxtdatabasestatus" + <%=intidx%>).value="<%=bankGradesVb.getDbStatus()%>";
		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=bankGradesVb.getRecordIndicator()%>";
		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=bankGradesVb.getDateLastModified()%>";
		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=bankGradesVb.getMaker()!=0?""+bankGradesVb.getMaker():""%>";
		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=bankGradesVb.getVerifier()!=0?""+bankGradesVb.getVerifier():""%>";
		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=bankGradesVb.getDateCreation()%>";
        document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=bankGradesVb.getMaker()!=0?""+bankGradesVb.getMaker():""%>";
        document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=bankGradesVb.getVerifier()!=0?""+bankGradesVb.getVerifier():""%>";		
	<%
	intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
	}else {%>
createControls(20, addProfile);
<%}%>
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
</form>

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
			document.frmBankGrades.txtTotalRows.value = 0;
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
<%}%>
<script language="JavaScript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title">Menu Maintenance <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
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