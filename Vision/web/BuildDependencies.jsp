<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.BuildDependenciesVb"%>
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
  	ArrayList<BuildDependenciesVb> buildControlsDataList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	BuildDependenciesVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	ArrayList<AlphaSubTabVb> arrListDependentType = null;
	ArrayList<AlphaSubTabVb> arrListErrorType = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListRecordIndicator = (ArrayList) list.get(0);
			arrListDependentType = (ArrayList) list.get(1);
			arrListErrorType = (ArrayList) list.get(2);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		buildControlsDataList = new ArrayList();
		vObjMain = new BuildDependenciesVb();
		buildControlsDataList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (BuildDependenciesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			buildControlsDataList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = buildControlsDataList.size();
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
		vObjMain = (BuildDependenciesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		buildControlsDataList = (ArrayList)exceptionCode.getResponse();
		intRecCount = buildControlsDataList.size();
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
pAdd = 'N';
pVerify = 'N';
pDelete = 'N';
dynamicRowsSize = '<%=buildControlsDataList.size()%>';
var intInitIndex = <%if(buildControlsDataList.size()<=0){%>0<%}else{%><%=buildControlsDataList.size() > intDisplaySize ? intDisplaySize : buildControlsDataList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmBuildDependencies.txtBuildModule.disabled = booleanValue;
	$("#imgBuildModule").removeAttr('onclick');
	$("#imgBuildModule").css('cursor','default');	
	$("#imgLeBook").removeAttr('onclick');
	$("#imgLeBook").css('cursor','default');
	for( i=0;i <= intInitIndex; i++){
		document.getElementById("txtDepedentBuild"+i).disabled = booleanValue;
		document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
		$("#imgBuild"+i).removeAttr('onclick');
		$("#imgBuild"+i).css('cursor','default');
		$("#imgBuild"+i).css('display','none');
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmBuildDependencies.txtTotalRows.value = 0;
	document.frmBuildDependencies.txtInternalStatus.value = 0;
	fnSubmitForm("queryBuildDependencies.html","frmBuildDependencies");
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
		document.frmBuildDependencies.txtDepedentBuild.value = document.getElementById('txtDepedentBuild0').value;
		document.frmBuildDependencies.lstDependencyType.value = document.getElementById('lstDependencyType0').value;
		document.frmBuildDependencies.lstErrorType.value = document.getElementById('lstErrorType0').value;
		document.frmBuildDependencies.txtWaitTime.value = document.getElementById('txtWaitTime0').value;
		document.frmBuildDependencies.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		fnSubmitForm("queryBuildDependencies.html","frmBuildDependencies");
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
  	var buildModule = '';
		var recordIncator = '';
		if(document.getElementById('txtBuildModule')){
			buildModule=document.getElementById('txtBuildModule').value;
		}
		document.frmBuildDependencies.txtDepedentBuild.value = document.getElementById('txtDepedentBuild0').value;
		document.frmBuildDependencies.lstDependencyType.value = document.getElementById('lstDependencyType0').value;
		document.frmBuildDependencies.lstErrorType.value = document.getElementById('lstErrorType0').value;
		document.frmBuildDependencies.txtWaitTime.value = document.getElementById('txtWaitTime0').value;
		document.frmBuildDependencies.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
		var queryString='';
		queryString=queryString+'buildModule='+buildModule;
		queryString=queryString+'&dependentBuild='+document.getElementById('txtDepedentBuild0').value;
		queryString=queryString+'&dependencyType='+document.getElementById('lstDependencyType0').value;
		queryString=queryString+'&errorType='+document.getElementById('lstErrorType0').value;
		queryString=queryString+'&waitTime='+document.getElementById('txtWaitTime0').value;
		queryString=queryString+'&recordIndicator='+document.getElementById('lstRecordIndicator0').value;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
   if(ajx_req1){
	  	ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupBuildDependencies.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
			 showProgressBar();
			 document.getElementById('lightcontent').style.display='none';
			document.getElementById('fadecontent').style.display='none';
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
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearBuildDependencies.html","frmBuildDependencies");
}
function fnReviewView(intIndex){
	var buildModule = country=document.getElementById('txtBuildModule').value;
	var dependentBuild = document.getElementById('txtDepedentBuild'+intIndex).value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	var queryString='';
	queryString=queryString+'buildModule='+buildModule;
	queryString=queryString+'&dependentBuild='+dependentBuild;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewBuildDependencies.html?'+queryString,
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
function fnValidate(operation){
	var flag = false;
	var intCount = document.frmBuildDependencies.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(operation == 'Approve'){
				if(document.getElementById('lstRecordIndicator'+intidx).value == '0'){
					showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeApproved' javaScriptEscape='true' />", 'error', '');		
					return false;
				}
			}else if(operation == 'Reject'){
				if(document.getElementById('lstRecordIndicator'+intidx).value == '0'){
					showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeRejected' javaScriptEscape='true' />", 'error', '');		
					return false;
				}
			}
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');		
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
	if(document.getElementById('lstDependencyType'+intidx).value == '-1'){
		showAlert("<message:message code='dependencyType' javaScriptEscape='true' />", "<message:message code='alertDependencyType' javaScriptEscape='true' />", 'error', 'lstDependencyType'+intidx);		
		return false;
	}
	if(document.getElementById('lstErrorType'+intidx).value == '-1'){
		showAlert("<message:message code='errorType' javaScriptEscape='true' />", "<message:message code='alertErrortype' javaScriptEscape='true' />", 'error', 'lstErrorType'+intidx);		
		return false;
	}	
	return true;
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyBuildDependencies.html","frmBuildDependencies");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveBuildDependencies.html","frmBuildDependencies");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectBuildDependencies.html","frmBuildDependencies");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
	table.fnAdjustColumnSizing(false);
	var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);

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
    strInnerHtml = strInnerHtml +"<input class='x-form-text x-form-field' type='text' name='txtDepedentBuild"+ intIndex + "' id='txtDepedentBuild"+ intIndex + "' value='' style='width:83%;text-transform:uppercase' size=150 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgBuild"+intIndex+"' onClick=\"fnProgram('txtDepedentBuild"+ intIndex + "', '', '<message:message code='program'/>')\" style='cursor:pointer;' >";
    td2.innerHTML= strInnerHtml;

    strInnerHtml = '<select class="chosen-select" style="width:100%" name="lstDependencyType'+ intIndex + '" id="lstDependencyType'+ intIndex + '" onChange=\'fnChangedRecord("'+ intIndex +'",this);\' size=1>';
    strInnerHtml = strInnerHtml + ' <option value="-1"><message:message code="select" /></option>'; 
    <% for (int intidx = 0; intidx < arrListDependentType.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb2 = (AlphaSubTabVb) arrListDependentType.get(intidx);%>
	    	strInnerHtml = strInnerHtml + '<option value = "<%=alphaSubTabVb2.getAlphaSubTab()%>" ><%=alphaSubTabVb2.getDescription()%></option>';
     <%}%>
    strInnerHtml = strInnerHtml + '</select>';
	td3.innerHTML= strInnerHtml;

    strInnerHtml = '<select class="chosen-select" style="width:100%" name="lstErrorType'+ intIndex + '" id="lstErrorType'+ intIndex + '" onChange=\'fnChangedRecord("'+ intIndex +'",this);\' size=1>';
    strInnerHtml = strInnerHtml + ' <option value="-1"><message:message code="select" /></option>';
    <% for (int intidx = 0; intidx < arrListErrorType.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb2 = (AlphaSubTabVb) arrListErrorType.get(intidx);%>
	    	strInnerHtml = strInnerHtml + '<option value = "<%=alphaSubTabVb2.getAlphaSubTab()%>" ><%=alphaSubTabVb2.getDescription()%></option>';
     <%}%>
    strInnerHtml = strInnerHtml + '</select>';
	td4.innerHTML= strInnerHtml;	
    
    td5.innerHTML= " <input class='x-form-text x-form-field' type='text' name='txtWaitTime"+ intIndex + "' id='txtWaitTime"+ intIndex + "' value='' style='width:88%; text-align:right' size=80 maxlength=4 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";

    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";    
	td6.innerHTML= strInnerHtml;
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
	fnSubmitForm("queryBuildDependencies.html","frmBuildDependencies");
}
function enableFormItems(booleanValue){
	var limit = document.frmBuildDependencies.elements.length;
	for (i=0;i<limit;i++) {
		document.frmBuildDependencies.elements[i].disabled = booleanValue;
	}
}
function fnClearBuildModule(){
	if(!stringHasValue($('#txtBuildModule').val()))
		$('#txtBuildModuleDesc').val("");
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
                  { width: "19%" },
                  { width: "20%" },
                  { width: "15%" },
                  { width: "7%" },
                  { width: "15%" },
                  { width: "7%" },
                  { width: "7%" },
                  { width: "7%" }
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
<form method="POST" name="frmBuildDependencies" id="frmBuildDependencies">
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=buildControlsDataList.size()%>">
	<input type="hidden" name="dependentBuild" id="txtDepedentBuild" value="<%=vObjMain.getDependentBuild()%>"/>
	<input type="hidden" name="dependencyType" id="lstDependencyType" value="<%=vObjMain.getDependencyType()%>"/>
	<input type="hidden" name="errorType" id="lstErrorType" value="<%=vObjMain.getErrorType()%>"/>
	<input type="hidden" name="waitTime" id="txtWaitTime" value="<%=vObjMain.getWaitTime()%>"/>
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table width="70%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="buildModule" />&nbsp;<font color="#FF0000">*</font>&nbsp;</td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="buildModule" style="width: 150px; text-transform: uppercase" 
				maxlength="20" id="txtBuildModule" value="<%=vObjMain.getBuildModule()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this);fnClearBuildModule()">
				<img src="images/nav_screen_23.png" class='magimg' id='imgBuildModule' onclick="fnProgram('txtBuildModule', 'txtBuildModuleDesc', '<message:message code='buildModule' />')"/>
			</td>
			<td nowrap><message:message code="description" /></td>
			 <td>
			<input type="text" style="width: 350px;text-transform: uppercase;" autocomplete="off" size="25"  
			maxlength="45" value="<%=vObjMain.getBuildModuleDesc()%>" readonly="readonly" id="txtBuildModuleDesc" name="buildModuleDesc" class=" x-form-text x-form-field">
		</td>
		</tr>
	</table>
	   <table class="display" id="gridtableID">
            <thead>
               <tr>
            		<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width:19%" class="ui-state-default" nowrap><message:message code="dependentBuild"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:20%" class="ui-state-default" nowrap><message:message code="dependencyType" /></th>
		        <th style="width:15%" class="ui-state-default" nowrap><message:message code="errorType" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="waitTime" /></th>
		        <th style="width:15%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width:7%"  class="ui-state-default" nowrap><message:message code="review" /></th>  
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && buildControlsDataList.size() > 0 ){
	int intidx = 0;
	for(BuildDependenciesVb buildControlsDataVb : buildControlsDataList){%>
	<%if(buildControlsDataVb.getRecordIndicator() == 1){
		if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
			addControls(<%=intidx%>,false,false);
		<%}else{%>
			addControls(<%=intidx%>,true,true);
		<%}%>
	<%}else{%>
		addControls(<%=intidx%>,false,true);
	<%}
		if (buildControlsDataVb.isChecked()){ %>
    	document.getElementById("chk" + <%=intidx%>).checked = true;
     <%}%>
			document.getElementById("txtDepedentBuild"+<%=intidx%>).value = "<%=buildControlsDataVb.getDependentBuild() %>";
			document.getElementById("lstDependencyType"+<%=intidx%>).value = "<%=buildControlsDataVb.getDependencyType() %>";
			document.getElementById("lstErrorType"+<%=intidx%>).value = "<%=buildControlsDataVb.getErrorType() %>";
			document.getElementById("txtWaitTime"+<%=intidx%>).value = "<%=buildControlsDataVb.getWaitTime()!=null?buildControlsDataVb.getWaitTime():""%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=buildControlsDataVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=buildControlsDataVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=buildControlsDataVb.getMaker()!=0?""+buildControlsDataVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=buildControlsDataVb.getVerifier()!=0?""+buildControlsDataVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=buildControlsDataVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=buildControlsDataVb.getMaker()!=0?""+buildControlsDataVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=buildControlsDataVb.getVerifier()!=0?""+buildControlsDataVb.getVerifier():""%>";
	<%intidx++;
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
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmBuildDependencies.txtTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script type="text/javascript">
	disableKeyFields(true);
</script>
<%} 
if(vObjMain.getTotalRows() == 12){%>
<script type="text/javascript">
	var listSize = document.frmBuildDependencies.htxtoffset.value;
	for (intidx=0 ; intidx < listSize; intidx++){
		changeAddImage(intidx);
	}
</script>		
<%}%>
<script type="text/javascript">
	$(function() {
		var intCount = document.frmBuildDependencies.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			$('.businessDate').datepick();
		}		
    });
</script>
<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="buildDependencies" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
		<span class="wowwindow-title"><message:message code="buildDependencies" />&nbsp;&nbsp; <message:message code="query" /></span>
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
