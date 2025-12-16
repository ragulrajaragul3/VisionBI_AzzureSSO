<%@page import="org.apache.activemq.kaha.MapContainer"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="java.util.Map"%>
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.AppraisalStatusReportWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.FinDlyEnrichmentsVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName  = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	int Ctr1=0;
  	int pageSize = 20;
  	ArrayList<FinDlyEnrichmentsVb> arrListMain  = new ArrayList();
  	int intRecCount        = 0;
  	int intDisplaySize     =20;
  	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	FinDlyEnrichmentsVb vObjMain = null;
	FinDlyEnrichmentsVb finDlyEnrichmentstemp = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList userGroupArrayAC = null;
	String defaultCountryAC = null;
	String defaultLeBookAC = null;
	String currentYearMonthAC = null;
	ArrayList statusAC = null;
	VisionUsersVb visionUsersVb = new VisionUsersVb();
	ArrayList<FinDlyEnrichmentsVb> statusReportAC = new ArrayList();
	HttpSession httpses = request.getSession();
	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			defaultCountryAC =  (String) list.get(1);
			defaultLeBookAC =  (String) list.get(2);
			currentYearMonthAC =(String) list.get(3);
			userGroupArrayAC  = (ArrayList) list.get(4);
			statusAC = (ArrayList) list.get(5);
		}	
		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new FinDlyEnrichmentsVb();
		arrListMain = new ArrayList();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (FinDlyEnrichmentsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			arrListMain = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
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
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain!=null){
			intRecCount = arrListMain.size();
		}
		vObjMain = (FinDlyEnrichmentsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	
	String strLastMove     = "";
	 //intDisplaySize      = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	pageSize = intDisplaySize;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) + " of " + vObjMain.getTotalRows();
%>
<script src="js/jquery-ui.js"></script>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>

<script>
$( "#mag_winpopup" ).draggable({ handle: ".wowwindow-controlbar" });

var dbStatus = '<%=vObjMain.getDbStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isComReadOnlyScreen = true;
actionSeverity = 'S';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
dynamicRowsSize = '<%=arrListMain.size()%>';
actionSeverity = '<%=strSeverity%>';

<%for(FinDlyEnrichmentsVb finDlyTmpVb : arrListMain){
	if(finDlyTmpVb.getPostingCount()>0 && finDlyTmpVb.getPendingRecordCount() <= 0){%>
		postCount = <%=finDlyTmpVb.getPostingCount()%>;
		pendCount = <%=finDlyTmpVb.getPendingRecordCount()%>;	
<%}}%>

var intInitIndex = <%if(arrListMain.size()<=0){%>0<%}else{%><%=arrListMain.size() > intDisplaySize ? intDisplaySize : arrListMain.size()-1 %><%}%>;

function fnApproveAuth(){
	var selectionCount = 0;
	if($('#txtRecodCount').val() != null && $('#txtRecodCount').val() > 0){
		var c = 0;
		for(c = 0;c < $('#txtRecodCount').val();c++){
			if($('#chk'+c).prop('checked') == true){
				selectionCount++;
				if(document.getElementById("lstRunStatus"+c).value!="N"){
	 			 showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertOneormoreselectedrecordsarealreadyAuthorized' javaScriptEscape='true' />", "error", '');
	 			 return false;
	 		 	}
	 		 	if($("#txtPostingCount"+c).text() <= 0){
	 			 showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPostingsdoesnotexistsforoneormoreselectedadjustments' javaScriptEscape='true' />", 'error', '');
	 			 return false;
	 		 	}
	 		 	if(document.getElementById("txtpendingcount"+c).value>0){
	 			 showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertMakercannotapprovependingRecords' javaScriptEscape='true' />", 'error', '');
	 			 return false;
	 		 	}
			}
		} 
	}
	if(selectionCount == 0 || $('#txtRecodCount').val() == null || $('#txtRecodCount').val() < 0){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectatleastonerecordtoAuthorize' javaScriptEscape='true' />", 'error', '');
		 return false;
	}
	 var rep = [];
	 $('table.display > tbody > tr td#ch input[type="checkbox"]:checked').each(function(i, selected) {
			  rep[i]=$(this).attr('id');
	 });
	 var checkval=''+rep+'';
	 var idx = checkval.substring(3, checkval.length);
	 var rep = [];
	 $('table.display > tbody > tr td#ch input[type="checkbox"]:checked').each(function(i, selected) {
			rep[i]=$(this).attr('id');
	 });
	var Imbalance=document.getElementById('txtImbalance'+idx[0]+'').value;
	Imbalance = Imbalance.replace(/\,/g,''); 
    if (Imbalance !=0) {
    	$.msgBox({
		      title:"<message:message code='confirm' javaScriptEscape='true' />",
		      content:"<message:message code='alertImbalanceexistsforoneormoreselectedAdjustments' javaScriptEscape='true' /> ",
		      type: "confirm",
		      buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		      success: function (result) { 
		      if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		    	  imbalanceAlertListener();
                    return false;
            	}
		      }
    		 });
    }else{
		imbalanceAlertListener();
	}
}
function imbalanceAlertListener(){
	 var queryString='';
	 $.msgBox({
	      title:"<message:message code='confirm' javaScriptEscape='true' />",
	      content:"<message:message code='alertOnceAuthorizednofurthermodificationscanbedonenClickYestoproceed' javaScriptEscape='true' /> ",
	      type: "confirm",
	      buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	      success: function (result) {  
	          if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		         var rep="";
		     	 $('table.display > tbody > tr td#ch input[type="checkbox"]:checked').each(function(i, selected) {
		     			rep[i]=$(this).attr('id');
		     	 });
		     	 $('#txtCountry').removeAttr('disabled');
		     	 $('#txtLeBook').removeAttr('disabled'); 	 
		     	 fnSubmitForm("AuthorizeMainFinDlyEnrichments.html","frmFinDlyEnrichments");
              }
              return false;
      	    }
	  });
 }
function fnselecteach(highid){
		var rep = [];
		 $('table.display > tbody > tr td#ch input[type="checkbox"]:checked').each(function(i, selected) {
			 $('#buttonUpdatePostings').removeAttr('disabled');
			 $('#buttonUpdatePostings').css('color', '#FFF');
			 $('#buttonUpdatePostings').css('opacity', '');
			  rep[i]=$(this).attr('id');
		 });
		 var length=rep.length;
		 var prop=$('#chk'+highid+'').prop('checked');
			if(length=="0" && prop==false){
				 $('#buttonUpdatePostings').attr('disabled','disabled');
				 $('#buttonUpdatePostings').css('color', '#CCC');
				 document.getElementById("buttonUpdatePostings").disabled = true;
		         $('#buttonUpdatePostings').css('opacity', '0.4');
			}
			if(($('table.display > tbody > tr#seltr').length) && ($('#chk'+highid+'').prop('checked')==false)){
				   $('tr#seltr > td > input').css('background-color','#fff'); 
					$('tr#seltr > td > input').css('color','#000'); // table row ID 
				  $('table.display > tbody > tr#seltr').removeAttr('id');
				  
			}
			if($('#chk'+highid+'').prop('checked')==true){
				var trid = $('#chk'+highid+'').closest('tr').attr('id','seltr'); 
				$('tr#seltr > td > input').css('background-color','#269bd0'); 
				$('tr#seltr > td > input').css('color','#FFF'); 
				}
				
}
function navPageMain(d){
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
	if(index == 0)
	index = index + 1;
    index +=d;
    refreshDataProviderMain(index);	
}
function refreshDataProviderMain(start){
    disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageInternalStatus").value = start;
	document.getElementById("txtMainPageCurrentPage").value = start;
	fnSubmitForm("queryFinDlyEnrichments.html","frmFinDlyEnrichments");
	
} 
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmFinDlyEnrichments.txtCountry.value = updateRestCountry;
			document.frmFinDlyEnrichments.txtCountry.disabled = true;
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmFinDlyEnrichments.txtLeBook.value = updateRestLeBook;
			document.frmFinDlyEnrichments.txtLeBook.disabled = true;
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmFinDlyEnrichments.txtCountry.disabled = disableValue;
	document.frmFinDlyEnrichments.txtLeBook.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").css('cursor','default');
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

function createControls(intVal){
    for(intIndex = 1; intIndex < intVal; intIndex++){
    	if(intIndex=="0"){
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}

function addControls(intIndex){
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
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td1.id='ch';
    td2.align='center';
    td3.align='center';
    td4.align='center';
    td5.align='center';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td9.align='center'; 
    td10.align='center'; 
    td11.align='center'; 
    td12.align='center'; 
    td13.align='center';
    td14.align='right';
    td15.align='center'; 

    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";
    
    td2.innerHTML= "<input class ='x-form-text x-form-field' type='text' name='txtOfficeAccount"+ intIndex + "' id='txtOfficeAccount"+ intIndex + "' value='' style='width:87%' readonly='readonly'>";

    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtVisionGl"+ intIndex + "' id='txtVisionGl"+ intIndex + "' value='' style='width:85%' readonly='readonly'>";

    td4.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtSolId"+ intIndex + "' id='txtSolId"+ intIndex + "' value='' style='width:85%' readonly='readonly' >";
    
    td5.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtTranId"+ intIndex + "' id='txtTranId"+ intIndex + "' value='' style='width:85%;' readonly='readonly' >";
    
    td6.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtTranDate"+ intIndex + "' id='txtTranDate"+ intIndex + "' value='' style='width:85%' readonly='readonly'>";

    td7.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtValueDate"+ intIndex + "' id='txtValueDate"+ intIndex + "' value='' style='width:90%;' readonly='readonly' >";
    
    td8.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtFeedDate"+ intIndex + "' id='txtFeedDate"+ intIndex + "' value='' style='width:90%' readonly='readonly'>";

    td9.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtPartTranSrlNum"+ intIndex + "' id='txtPartTranSrlNum"+ intIndex + "' value='' style='width:89%;' readonly='readonly' >";
    
    td10.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtTranType"+ intIndex + "' id='txtTranType"+ intIndex + "' value='' style='width:90%' readonly='readonly'>";

    strInnerHtml = strInnerHtml +  "<input class='x-form-text x-form-field' type='text' name='txtTranCcy"+ intIndex + "' id='txtTranCcy"+ intIndex + "' value='' style='width:90%;' readonly='readonly' >";
  
				
    td11.innerHTML= strInnerHtml;
    td12.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtTranAmt"+ intIndex + "' id='txtTranAmt"+ intIndex + "' value='' style='width:70%;text-align:right;' readonly='readonly' >";
    
    td13.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtTranParticular"+ intIndex + "' id='txtTranParticular"+ intIndex + "' value='' style='width:100%' readonly='readonly'>";

    strInnerHtml = " <a id='txtPostingCount"+ intIndex + "' onClick='javascript:displayDetails("+intIndex+")' style='color:#4D6096; padding-right: 10px;text-align:right;' href='#' name='txtPostingCount"+intIndex+"'></a>"; 

    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtPendingRecordCount" + intIndex + "' id='txtPendingRecordCount" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='lstUserGroup" + intIndex + "' id='lstUserGroup" + intIndex + "' value='' >";
     
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtContractId" + intIndex + "' id='txtContractId" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtCustomerId" + intIndex + "' id='txtCustomerId" + intIndex + "' value='' >";

    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtEndDate" + intIndex + "' id='txtEndDate" + intIndex + "' value='' >";

    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtStartDate" + intIndex + "' id='txtStartDate" + intIndex + "' value='' >";

    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtTranAmountStart" + intIndex + "' id='txtTranAmountStart" + intIndex + "' value='' >";

    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtTranAmountEnd" + intIndex + "' id='txtTranAmountEnd" + intIndex + "' value='' >";

    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtPostedUserName" + intIndex + "' id='txtPostedUserName" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtVerifiedUserName" + intIndex + "' id='txtVerifiedUserName" + intIndex + "' value='' >";
     
    strInnerHtml = strInnerHtml + " <input type='hidden' name='lstRunStatus" + intIndex + "' id='lstRunStatus" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtCountry" + intIndex + "' id='txtCountry" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtLeBook" + intIndex + "' id='txtLeBook" + intIndex + "' value='' >";

    strInnerHtml = strInnerHtml + " <input type='hidden' name='lstfdeStatus" + intIndex + "' id='lstfdeStatus" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtProduct" + intIndex + "' id='txtProduct" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtVisionOuc" + intIndex + "'id='txtVisionOuc" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtProfitCenter" + intIndex + "'id='txtProfitCenter" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtSchmType" + intIndex + "'id='txtSchmType" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtFeedDate" + intIndex + "'id='txtFeedDate" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtAcid" + intIndex + "'id='txtAcid" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtpendingcount" + intIndex + "' id = 'txtpendingcount" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtmaxenrichSeq" + intIndex + "' id = 'txtmaxenrichSeq" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " </select></div>";
    td14.innerHTML= strInnerHtml;
    td15.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtImbalance"+ intIndex + "' id='txtImbalance"+ intIndex + "' value='' style='width:100px; text-align:right;' readonly='readonly'>";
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
 function lightDialogclose(){
 
    document.getElementById("txtMainPageInternalStatus").value = 1;
	document.getElementById("txtMainPageCurrentPage").value = 1;
	fnSubmitForm("queryFinDlyEnrichments.html","frmFinDlyEnrichments");
	/* document.frmFinDlyEnrichments.method="POST";
	document.frmFinDlyEnrichments.action="queryFinDlyEnrichments.html";
	document.frmFinDlyEnrichments.submit(); */
	/* showProgressBar(); */
	$('#commonOverlay').remove();
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearFinDlyEnrichments.html","frmFinDlyEnrichments");
	/* document.frmFinDlyEnrichments.action="clearFinDlyEnrichments.html";
	document.frmFinDlyEnrichments.method="POST";
	document.frmFinDlyEnrichments.submit(); */
	setStartAndEndDate();
	/* showProgressBar(); */
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	$('#buttonUpdatePostings').css('opacity', '0.4');
	document.getElementById("buttonUpdatePostings").disabled = true;
	if(fnValidate()){
		fnSubmitForm("queryFinDlyEnrichments.html","frmFinDlyEnrichments");
		$('#commonOverlay').remove();
	}
}

function fnValidate(){
	  if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForCountry' javaScriptEscape='true' />", 'error', 'txtCountry');
		return false;
	  }
	  if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true' />", 'error', 'txtLeBook');		
		return false;
	  }
	      var StartDate= document.getElementById('txtStartDate').value;
		  var EndDate= document.getElementById('txtEndDate').value;
		  StartDate = StartDate.split("-");
	      var Date1 = new Date();
	      Date1.setFullYear(StartDate[2],StartDate[1]-1,StartDate[0]);
	      EndDate = EndDate.split("-");
	      var Date2 = new Date();
	      Date2.setFullYear(EndDate[2],EndDate[1]-1,EndDate[0]);
	  if(StartDate!= '' && StartDate!= '' && Date1 > Date2){
		  showAlert("<message:message code='Start&EndDate' javaScriptEscape='true' />", "<message:message code='alertStartDatecannotbegreaterthanEndDate'  javaScriptEscape='true' />", 'error', '');		
			return false;
	  }
	  if(!stringHasValue(document.getElementById('txtStartDate').value)&&(!stringHasValue(document.getElementById('txtEndDate').value))
			&&((document.getElementById('txtStartDate').value))>((document.getElementById('txtEndDate').value))){
		   showAlert("<message:message code='Start&EndDate' javaScriptEscape='true' />", "<message:message code='alertStartDatecannotbegreaterthanEndDate'  javaScriptEscape='true' />", 'error', '');		
		return false;
	  } 
	  if(((!stringHasValue(document.getElementById('txtTranAmountStart').value))&&(stringHasValue(document.getElementById('txtTranAmountEnd').value)))||
			((stringHasValue(document.getElementById('txtTranAmountStart').value))&&(!stringHasValue(document.getElementById('txtTranAmountEnd').value)))){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforbothStartDateandEndDate' javaScriptEscape='true' />", 'error', '');		
		return false;
	  }
		var StartTranAmount=document.getElementById('txtTranAmountStart').value;
		    StartTranAmount = StartTranAmount.replace(/\,/g,''); 
		var z=Math.round(StartTranAmount);
	    var endTranAmount=document.getElementById('txtTranAmountEnd').value;
	        endTranAmount = endTranAmount.replace(/\,/g,''); 
		var w=Math.round(endTranAmount);
	  if (z > w) {
    	showAlert("<message:message code='error' javaScriptEscape='true' />","<message:message code='alertTranAmountStartcannotbegreaterthanTranAmountEnd' javaScriptEscape='true' />", "error", '');
		return false;
      }
  return true;
}

function  setStartAndEndDate(){
	document.getElementById('txtCountry').value = '<%=defaultCountryAC%>';
	document.getElementById('txtLeBook').value = '<%=defaultLeBookAC%>';
	if(<%=currentYearMonthAC%>!= null){
	    var startyear=<%=currentYearMonthAC.substring(0,4)%>;
		var startmonth=<%=currentYearMonthAC.substring(4,6)%>-1;
		var endyear=<%=currentYearMonthAC.substring(0,4)%>;
		var endmonth=<%=currentYearMonthAC.substring(4,6)%>-1;
		var curDate= new Date((<%=currentYearMonthAC.substring(0,4)%>),(<%=currentYearMonthAC.substring(4,6)%>),0);
		document.getElementById('txtStartDate').value="01-"+<%=currentYearMonthAC.substring(4,6)%>+"-"+<%=currentYearMonthAC.substring(0,4)%>;
		document.getElementById('txtEndDate').value=curDate.getDate()+"-"+<%=currentYearMonthAC.substring(4,6)%>+"-"+<%=currentYearMonthAC.substring(0,4)%>;
        }
	else{
		showAlert("<message:message code='Start&EndDate' javaScriptEscape='true' />", "<message:message code='alertVisionvariableCurrentYearMonthnotdefined'  javaScriptEscape='true' />", 'error', '');		
		return false;
		}
}

function displayDetails(intIndex){
	var queryString='';
	queryString=queryString+'&tranId='+document.getElementById('txtTranId'+intIndex).value; 
	queryString=queryString+'&tranDate='+document.getElementById('txtTranDate'+intIndex).value; 
	queryString=queryString+'&partTranSrlNum='+document.getElementById('txtPartTranSrlNum'+intIndex).value; 
	queryString=queryString+'&runStatus='+document.getElementById('lstRunStatus').value;
    queryString=queryString+'&country='+document.getElementById('txtCountry').value;
	queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
	queryString=queryString+'&solId='+document.getElementById('txtSolId'+intIndex).value;
	queryString=queryString+'&officeAccount='+document.getElementById('txtOfficeAccount'+intIndex).value;
	queryString=queryString+'&valueDate='+document.getElementById('txtValueDate'+intIndex).value; 
	queryString=queryString+'&visionGl='+document.getElementById('txtVisionGl'+intIndex).value;
	queryString=queryString+'&tranCcy='+document.getElementById('txtTranCcy'+intIndex).value;
	queryString=queryString+'&tranType='+document.getElementById('txtTranType'+intIndex).value;
    queryString=queryString+'&tranAmt='+document.getElementById('txtTranAmt'+intIndex).value;
	queryString=queryString+'&misCurrency='+document.getElementById('txtTranCcy'+intIndex).value;
	queryString=queryString+'&userGroup='+document.getElementById('lstUserGroup'+intIndex).value;
	queryString=queryString+'&contractId='+document.getElementById('txtContractId'+intIndex).value;
	queryString=queryString+'&customerId='+document.getElementById('txtCustomerId'+intIndex).value;
	queryString=queryString+'&endDate='+document.getElementById('txtEndDate'+intIndex).value;
	queryString=queryString+'&startDate='+document.getElementById('txtStartDate'+intIndex).value;
	queryString=queryString+'&tranAmountStart='+document.getElementById('txtTranAmountStart'+intIndex).value;
	queryString=queryString+'&tranParticular='+document.getElementById('txtTranParticular'+intIndex).value;
	queryString=queryString+'&maker='+document.getElementById('htxtMaker'+intIndex).value;
	queryString=queryString+'&verifier='+document.getElementById('htxtVerifier'+intIndex).value;
	queryString=queryString+'&dateLastModified='+document.getElementById('htxtDateLastModified'+intIndex).value;
	queryString=queryString+'&dateCreation='+document.getElementById('htxtDateCreated'+intIndex).value;
	queryString=queryString+'&fdeStatus='+document.getElementById('lstfdeStatus'+intIndex).value;
    queryString=queryString+'&product='+document.getElementById('txtProduct'+intIndex).value;
	  if(ajx_req1){
		  	ajx_req1.abort();
	   	}
    	document.getElementById('dialog1').style.display='block';
 	   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;
		$('#dialog').html('<img class="ajax-loader" src="images/loading.png"/>');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finDlyEnrichmentPosting.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 	  beforeSend: function (){
					showProgressBar();
			   }, complete: function (){
		          	hideProgressBar();
		          	$('body').append('<div id="commonOverlay"></div>');
		          	 document.getElementById('dialog1').style.display='block';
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
	        		    var cenH=$('#center').parent().height();
						     var tabH=120;
						     var dataH=cenH - (tabH);
						     $('.slidingDiv1').css('height',dataH+"px");
			   },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
			 		  $('#dialog1').html(output);
			      }else{
			 		  $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
   }

function lightDialogclose(){
	document.getElementById('dialog1').style.display='none';
	if($('table.display > tbody > tr#seltr').length){
		  $('table.display > tbody > tr#seltr td#ch input[type="checkbox"]').prop('checked',false);
		    $('tr#seltr > td > input').css('background-color','#fff'); // table row ID 
			$('tr#seltr > td > input').css('color','#000'); // table row ID 
		    $('table.display > tbody > tr#seltr').removeAttr('id');
		    $('#buttonUpdatePostings').attr('disabled','disabled');
			$('#buttonUpdatePostings').css('color', '#CCC');
	}
	 $('#txtCountry').removeAttr('disabled');
 	 $('#txtLeBook').removeAttr('disabled');
 	 $('#lstRunStatus').removeAttr('disabled');
	
	fnQuery();
	$('#commonOverlay').remove();
}
function enableFormItems(booleanValue){
	var limit = document.frmFinDlyEnrichments.elements.length;
	for (i=0;i<limit;i++) {
		document.frmFinDlyEnrichments.elements[i].disabled = booleanValue;
	}
}

 function fnUpdatePosting(){
         var rep = [];
		 $('table.display > tbody > tr td#ch input[type="checkbox"]:checked').each(function(i, selected) {
				 $('#buttonUpdatePostings').removeAttr('disabled');
				 $('#buttonUpdatePostings').css('color', '#FFF');
				 $('#buttonUpdatePostings').css('opacity', '');
				  rep[i]=$(this).attr('id');
		 });
		 var length=rep.length;
		 if(length>1){
			 $('#buttonUpdatePostings').attr('disabled','disabled');
			 $('#buttonUpdatePostings').css('color', '#CCC');
			 $('#buttonUpdatePostings').css('opacity', '0.4');
			 showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectonlyonerecordforAdjustment' javaScriptEscape='true' />", 'error', '');
			 return false;
		 }
		 if(<%=currentYearMonthAC%>==null){
			 showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleasedefineCurrentYearMonthinVisionBusinessDay' javaScriptEscape='true' />", 'error', '');
			 return false;
			 }
		 
		 if(length=="0"){
			return false;
		 }else{
			 $('#buttonUpdatePostings').removeAttr('disabled');
			 $('#buttonUpdatePostings').css('color', '#FFF');
			 $('#buttonUpdatePostings').css('opacity', '');
		 }  
			var queryString='';
	        var checkval=''+rep+'';
	       
			var idx = checkval.substring(3, checkval.length);       
			queryString=queryString+'&tranCcy='+document.getElementById('txtTranCcy'+idx+'').value;
			queryString=queryString+'&tranType='+document.getElementById('txtTranType'+idx+'').value;
		    queryString=queryString+'&tranAmt='+document.getElementById('txtTranAmt'+idx+'').value;
			queryString=queryString+'&solId='+document.getElementById('txtSolId'+idx+'').value;
			queryString=queryString+'&officeAccount='+document.getElementById('txtOfficeAccount'+idx+'').value;
			queryString=queryString+'&tranId='+document.getElementById('txtTranId'+idx+'').value;
			queryString=queryString+'&tranDate='+document.getElementById('txtTranDate'+idx+'').value;
			queryString=queryString+'&partTranSrlNum='+document.getElementById('txtPartTranSrlNum'+idx+'').value;
			queryString=queryString+'&runStatus='+document.getElementById('lstRunStatus').value;
			queryString=queryString+'&yearMonth='+document.getElementById('txtYearMonth').value;
			queryString=queryString+'&country='+document.getElementById('txtCountry').value;
			queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
			queryString=queryString+'&visionGl='+document.getElementById('txtVisionGl'+idx+'').value;
			queryString=queryString+'&valueDate='+document.getElementById('txtValueDate'+idx+'').value;
			queryString=queryString+'&misCurrency='+document.getElementById('txtTranCcy'+idx+'').value;
			queryString=queryString+'&postingCount='+document.getElementById('txtPostingCount'+idx+'').value;
			queryString=queryString+'&pendingRecordCount='+document.getElementById('txtPendingRecordCount'+idx+'').value; 
			queryString=queryString+'&userGroup='+document.getElementById('lstUserGroup'+idx+'').value;
			queryString=queryString+'&contractId='+document.getElementById('txtContractId'+idx+'').value;
			queryString=queryString+'&customerId='+document.getElementById('txtCustomerId'+idx+'').value;
		   	queryString=queryString+'&endDate='+document.getElementById('txtEndDate'+idx+'').value;
			queryString=queryString+'&startDate='+document.getElementById('txtStartDate'+idx+'').value;
			queryString=queryString+'&tranAmountStart='+document.getElementById('txtTranAmountStart'+idx+'').value;
			queryString=queryString+'&tranParticular='+document.getElementById('txtTranParticular'+idx+'').value;
			queryString=queryString+'&fdeStatus='+document.getElementById('lstfdeStatus'+idx+'').value;
			queryString=queryString+'&product='+document.getElementById('txtProduct'+idx+'').value;
			queryString=queryString+'&visionOuc='+document.getElementById('txtVisionOuc'+idx+'').value;
			queryString=queryString+'&profitCenter='+document.getElementById('txtProfitCenter'+idx+'').value;
			queryString=queryString+'&schmType='+document.getElementById('txtSchmType'+idx+'').value;
			queryString=queryString+'&feedDate='+document.getElementById('txtFeedDate'+idx+'').value;
			queryString=queryString+'&acid='+document.getElementById('txtAcid'+idx+'').value;
			queryString=queryString+'&pendingRecordCount='+document.getElementById('txtPendingRecordCount'+idx+'').value;
            queryString=queryString+'&maxEnrichSeq='+document.getElementById('txtmaxenrichSeq'+idx+'').value;
			queryString=queryString+'&totalRows='+document.getElementById('txtTotalRows').value;
	 	   	queryString=queryString+'&txtRecodCount=19';
	 	    queryString=queryString+'&maker='+document.getElementById('htxtMaker'+idx+'').value;
	 		queryString=queryString+'&verifier='+document.getElementById('htxtVerifier'+idx+'').value;
	 		queryString=queryString+'&dateLastModified='+document.getElementById('htxtDateLastModified'+idx+'').value;
	 		queryString=queryString+'&dateCreation='+document.getElementById('htxtDateCreated'+idx+'').value;
	 		queryString=queryString+'&imbalance='+document.getElementById('txtImbalance'+idx+'').value;
	 		document.getElementById('dialog1').style.display='block';
			if(ajx_req1){
			  	ajx_req1.abort();
		   	}
	     	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinDlyEnrichments.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	     document.getElementById('dialog1').style.display='none';
					showProgressBar();
			   }, complete: function (){
			   	hideProgressBar();
		          document.getElementById('dialog1').style.display='block';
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
	        		    var cenH=$('#center').parent().height();
						     var tabH=90;
						     var dataH=cenH - (tabH);
						     $('#content').css('height',dataH+"px");
			   				},
		 	      success: function(output) {
			 	 if(output!="" && output!="0"){
			 		  $('#dialog1').html(output);
			      }else{
			    	  $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			     }
		        $('#lightcontentreview').css('z-index','27');
	 			}
		  });
	     
	 }
 function fnEnterUpperLowerCaseNumber(e,vfield){
	 try {
	     if (window.event) {
	         var charCode = e.keyCode;
	     }
	     else if (e) {
	         var charCode = e.which;
	     }
	     else { return true; }
	     if ((charCode > 64 && charCode < 91) || (charCode > 96 && charCode < 123) || (charCode == 8 && charCode != 46) || (charCode > 47 && charCode < 58) || (charCode == 0)){
	     return true;
	     }
	     else{
	         return false;
	  }
	 }
	 catch (err) {
	     alert(err.Description);
	 }
	 }
 function fnStaffId(txtStaffId, txtName, txtCountry, txtLeBook,title){
		var staffId = document.getElementById(txtStaffId).value;
		var country = document.getElementById(txtCountry).value;
		var leBook = document.getElementById(txtLeBook).value;
		var query = "SELECT DISTINCT CBA_USER_ID, STAFF_NAME FROM STAFF_ID WHERE STF_STATUS = 0";
		if(stringHasValue(leBook)){
			query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
		} 
		if(stringHasValue(country)){
			query =  query+" AND COUNTRY = ___"+country+"--- "; 
		}
		if(stringHasValue(staffId)){
			query =  query+" AND CBA_USER_ID LIKE ___"+staffId+"---! ";
		}
		query = query + " ORDER BY CBA_USER_ID";
		fnQueryString(txtStaffId, '', txtName, "<message:message code='CBAUSER'/>", "<message:message code='columnThree'/>", '', title, query, 0);	
	}
 $(document).ready(function(){
 	if(actionType=='Clear'){
		sessionStorage.setItem("popup",'');
		document.getElementById('txtCountry').value = '<%=defaultCountryAC%>';
		document.getElementById('txtLeBook').value = '<%=defaultLeBookAC%>';
		document.getElementById('lstRunStatus').value = 'N';
		document.getElementById("buttonUpdatePostings").disabled = true;
		$('#buttonUpdatePostings').css('opacity', '0.4');
		setStartAndEndDate();
	}
	    if(actionType=='QueryResults'){
		    document.getElementById("buttonUpdatePostings").disabled = true;
			$('#buttonUpdatePostings').css('opacity', '0.4');
	    }
		var cenH=$('#center').parent().height();
		
		var mvH=0;
		var pagH=0;
		var disTabH=0;
		var tabH=0;
		var actH=0;
		var innH=0;
		if($('#tableID').length>0){
			tabH=$('#tableID').height()+62;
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
			"scrollY":"auto",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"bAutoWidth": false,
			"sScrollX": "99%",
		    "sScrollXInner": "150%",
	        "columns": [
	                  { width: "2%" },
	                  { width: "10%" },
	                  { width: "6%" },
	                  { width: "6%" },
	                  { width: "6%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "6%" },
	                  { width: "6%" },
	                  { width: "6%" },
	                  { width: "6%" },
	                  { width: "22%" },
	                  { width: "8%" },
	                  { width: "8%" }
	              ]
		    });
		     
		if($('#gridtableID_wrapper')){
			  gridTabH=$('#gridtableID_wrapper').height();
	 	}	
	 	table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
  
 		var dataH1=cenH - (mvH)+"px"; 
		$('#mainDiv').css('height',dataH1);
	 
		if($('.dataTables_scrollBody').length>0){
    	// $('.dataTables_scrollBody').css('overflow-y','hidden');
		// $('.dataTables_scrollBody').css('overflow-x','auto');
	     }
		 $(window).resize( function () {
				table.fnAdjustColumnSizing(false);
				var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	    });
	});
</script>
<form  action="post" name="frmFinDlyEnrichments" id="frmFinDlyEnrichments">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" name="txtRecodCount" id="txtRecodCount" value="<%=intRecCount%>"/>
<input type= "hidden" name="htxtoffset" value="<%=arrListMain != null?arrListMain.size():0%>">
<input type="hidden" name="isPagination" id="isPagination" value="false"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus"  value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="MainPageTotalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="yearMonth" id="txtYearMonth" value="<%=currentYearMonthAC%>"/>
<input type="hidden" name="maker" id="txtmaker" value="<%=vObjMain.getMaker()%>"/>
<input type="hidden" name="visionOuc" id="txtVisionOuc" value="<%=vObjMain.getVisionOuc()%>"/>
<input type="hidden" name="profitCenter" id="txtProfitCenter" value="<%=vObjMain.getProfitCenter()%>"/>
<input type="hidden" name="schmType" id="txtSchmType" value="<%=vObjMain.getSchmType()%>"/>
<input type="hidden" name="feedDate" id="txtFeedDate" value="<%=vObjMain.getFeedDate()%>"/>
<input type="hidden" name="acid" id="txtAcid" value="<%=vObjMain.getAcid()%>"/>
<input type="hidden" name="pendingRecordCount" id="txtPendingRecordCount" value="<%=vObjMain.getPendingRecordCount()%>"/>
<input type="hidden" name="maxEnrichSeq" id="txtmaxenrichSeq" value="<%=vObjMain.getMaxEnrichSeq()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
	<tbody>
	  <tr>
	     <td nowrap><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=vObjMain.getCountry()%>" id="txtCountry" name="country" class="x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
         </td>
 		 <td nowrap><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 180px;text-transform:uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=vObjMain.getLeBook()%>" id="txtLeBook" name="leBook" class="x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		 </td>
		
		 <td nowrap><message:message code="runStatus"/>&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<select class='chosen-select'  name="runStatus" id="lstRunStatus" style="width:187px;">
				<option <% if("N".equalsIgnoreCase(vObjMain.getRunStatus())){%> selected<% }%> value="N">N</option>
	         	<option <% if("S".equalsIgnoreCase(vObjMain.getRunStatus())){ %> selected <% }%> value="S">S</option>
			</select>
		 </td>
	</tr>
	<tr>
		 <td nowrap id="tdID"><message:message code="solId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" 
			size="25" onkeypress="return fnEnterUpperLowerCaseNumber(event, this);" 
			maxlength="10" value="<%=vObjMain.getSolId()%>" id="txtSolId" name="solId" class="x-form-text x-form-field">
		 </td>
		 <td nowrap id="tdID"><message:message code="officeAccount" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=vObjMain.getOfficeAccount()%>" id="txtOfficeAccount" name="officeAccount" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		 <td nowrap id="tdID"><message:message code="customerId" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase"
			autocomplete="off" maxlength="14" size="25" class=" x-form-text x-form-field" value="<%=vObjMain.getCustomerId()%>" id="txtCustomerId" name="customerId">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomers('txtCustomerId','','txtCountry','txtLeBook', '<message:message code='customerId' />')"/>
		 </td>
		 <td nowrap id="tdID"><message:message code="contractId" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			style="width: 180px;text-transform: uppercase" autocomplete="off" maxlength="20" size="25" 
			class=" x-form-text x-form-field" value="<%=vObjMain.getContractId()%>" id="txtContractId" name="contractId">
		 </td>
		 <td nowrap id="tdID"><message:message code="visionGl" /></td>
		 <td id="tdID">
			<input type="text" style="width:180px;" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			autocomplete="off" maxlength="12" size="20" class="x-form-text x-form-field" value="<%=vObjMain.getVisionGl()%>" id="txtVisionGl" name="visionGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnGlCodes('txtVisionGl','','txtCountry','txtLeBook', '<message:message code='visionGl' />')"/>
		 </td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="tranId" /></td>
		<td id="tdID">
			<input class="x-form-text x-form-field" type="text"  autocomplete="off" name="tranId" style="width: 180px;"
			maxlength="9" id="txtTranId" value="<%=vObjMain.getTranId()%>" 
			 onkeypress="return fnEnterUpperLowerCaseNumber(event, this);">
		</td>
		<td nowrap id="tdID"><message:message code="startDate"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text" readonly=readonly  autocomplete="off" style="width: 180px;background-color:white" value="<%=vObjMain.getStartDate()%>"
			 name="startDate" id="txtStartDate" >
		</td>
		<td nowrap id="tdID"><message:message code="endDate"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text" readonly=readonly  autocomplete="off" style="width: 180px;background-color:white" value="<%=vObjMain.getEndDate()%>"
			 name="endDate" id="txtEndDate" >
		</td>
	</tr>
	<tr>	
	    <td nowrap id="tdID"><message:message code="userGroup"/></td>
		<td id="tdID">
			<select class='chosen-select'  style="width:187px;" id="lstUserGroup" name="userGroup">
				<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < userGroupArrayAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) userGroupArrayAC.get(Ctr);
					if (vObjMain.getUserGroup().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="postedUserId" /></td>
		<td id="tdID">
			<input type="text"  onkeypress="return fnEnterUpperLowerCaseNumber(event, this);"  style="width: 180px;"
			autocomplete="off" maxlength="20" size="20" class="x-form-text x-form-field" value="<%=vObjMain.getPostedUserId()%>" id="txtPostedUserId" name="postedUserId">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnStaffId('txtPostedUserId','','txtCountry','txtLeBook', '<message:message code='CBAUSER'/>')"/>
		</td>
		<td nowrap id="tdID"><message:message code="verifiedUserId" /></td>
		<td id="tdID">
			<input type="text"  onkeypress="return fnEnterUpperLowerCaseNumber(event, this);"  style="width: 180px;"
			autocomplete="off" maxlength="20" size="20" class="x-form-text x-form-field" value="<%=vObjMain.getVerifiedUserId()%>" id="txtVerifiedUserId" name="verifiedUserId">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnStaffId('txtVerifiedUserId','','txtCountry','txtLeBook','<message:message code='CBAUSER'/>')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="tranAmountStart" /></td>
		<td id="tdID">
			<input type="text"  style="width:180px; text-align:right;"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
			onBlur="extractNumber(this,21,2,false);fnAddComma(this,2); " onKeyUp="extractNumber(this,18,21,false);" autocomplete="off" maxlength="24" size="20" class="x-form-text x-form-field" value="<%=vObjMain.getTranAmountStart()%>" id="txtTranAmountStart" name="tranAmountStart">
		</td>
		<td nowrap id="tdID"><message:message code="tranAmountEnd" /></td>
		<td id="tdID">
			<input type="text" style="width:180px;text-align:right;" onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
			onBlur="extractNumber(this,21,2,false);fnAddComma(this,2); " onKeyUp="extractNumber(this,18,21,false);" autocomplete="off" maxlength="24" size="20" class="x-form-text x-form-field" value="<%=vObjMain.getTranAmountEnd()%>" id="txtTranAmountEnd" name="tranAmountEnd">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="details"/></td>
		<td id="tdID" nowrap style="padding-top:10px;padding-bottom:10px;">
	      <div align="center" id="imgSelectionCriteria" style="width: 15px;padding-top:10px;" >
			<label class="msgButton" id="buttonUpdatePostings" onclick="fnUpdatePosting()"><message:message code="updatePosting" /></label>
	      </div>
	    </td>
	    
	</tbody>
</table>
      <table class="display" id="gridtableID">
            <thead>
                <tr>
                <th style="width:2%;" class="ui-state-default" nowrap></th>
			    <th style="width:10%;" class="ui-state-default" nowrap><message:message code="officeAccount"/>&nbsp;</th>
		        <th style="width:6%;" class="ui-state-default" nowrap><message:message code="visionGl" /></th>
		        <th style="width:6%;" class="ui-state-default" nowrap><message:message code="solId" /></th>
		        <th style="width:6% ;" class="ui-state-default" nowrap><message:message code="tranId" /></th>
		        <th style="width:8% ;" class="ui-state-default" nowrap><message:message code="tranDate" /></th>
		        <th style="width:8% ;" class="ui-state-default" nowrap><message:message code="valueDate" /></th>
		        <th style="width:8% ;" class="ui-state-default" nowrap><message:message code="feedDate" /></th>
		        <th style="width:6% ;" class="ui-state-default" nowrap><message:message code="partTranSrlNum" /></th>
		        <th style="width:6% ;" class="ui-state-default" nowrap><message:message code="tranType" /></th>
		        <th style="width:6% ;" class="ui-state-default" nowrap><message:message code="tranCcy" /></th>  
		        <th style="width:6% ;" class="ui-state-default" nowrap><message:message code="tranAmt" /></th>
		        <th style="width:22% ;" class="ui-state-default" nowrap><message:message code="tranParticular" /></th>
		        <th style="width:8% ;" class="ui-state-default" nowrap><message:message code="postingCount" /></th>
		        <th style="width:8% ;" class="ui-state-default" nowrap><message:message code="imbalance" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
	<%if (actionType.equalsIgnoreCase("Clear") == false && arrListMain.size()  > 0 ){%>
	document.frmFinDlyEnrichments.htxtoffset.value = <%=arrListMain.size()%>
	<%int intidx = 0;
		for(FinDlyEnrichmentsVb finDlyEnrichmentsVb1 : arrListMain){
	%>
    addControls(<%=intidx%>);
    	<% if (finDlyEnrichmentsVb1.isChecked()){ %>
			document.getElementById("chk" + <%=intidx%>).checked = true;
		 <%}%>
		 var cmonth="<%=currentYearMonthAC.substring(4,6)%>";
		 var cyear="<%=currentYearMonthAC.substring(0,4)%>";
		 var cmnDate=cmonth+"-"+cyear;
		 
		 var qmnDate="<%=finDlyEnrichmentsVb1.getTranDate().substring(3,10)%>";
		 if(cmnDate == qmnDate){
		 	 $("#chk"+<%=intidx%>+"").attr('onClick','fnselecteach(<%=intidx%>)');
		 }
		 else{
		    document.getElementById("chk" + <%=intidx%>).disabled = true;
		 }
         document.getElementById("txtOfficeAccount"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getOfficeAccount()%>";
         document.getElementById("txtVisionGl"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getVisionGl()%>";
         document.getElementById("txtSolId"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getSolId()%>";
         document.getElementById("txtTranId"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getTranId()%>";
         document.getElementById("txtTranDate"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getTranDate()%>";
         document.getElementById("txtValueDate"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getValueDate()%>";
         document.getElementById("txtFeedDate"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getFeedDate()%>";
         document.getElementById("txtPartTranSrlNum"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getPartTranSrlNum()%>";
         document.getElementById("txtTranType"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getTranType()%>";
         document.getElementById("txtTranCcy"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getTranCcy().trim()%>";
         document.getElementById("txtTranAmt"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getTranAmt()%>";
         document.getElementById("txtTranParticular"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getTranParticular()%>";
         document.getElementById("txtPendingRecordCount"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getPendingRecordCount()%>";
         document.getElementById("lstUserGroup"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getUserGroup()%>";
         document.getElementById("txtContractId"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getContractId()%>";
         document.getElementById("txtCustomerId"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getCustomerId()%>";
         document.getElementById("txtEndDate"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getEndDate()%>";
         document.getElementById("txtStartDate"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getStartDate()%>";
         document.getElementById("txtTranAmountStart"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getTranAmountStart()%>";
         document.getElementById("txtTranAmountEnd"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getTranAmountEnd()%>";
         document.getElementById("txtPostedUserName"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getPostedUserName()%>";
         document.getElementById("txtVerifiedUserName"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getVerifiedUserName()%>";
         document.getElementById("lstRunStatus"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getRunStatus()%>";
         document.getElementById("txtCountry"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getCountry()%>";
         document.getElementById("txtLeBook"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getLeBook()%>";
         document.getElementById("lstfdeStatus"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getFdeStatus()%>";
         document.getElementById("txtProduct"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getProduct()%>";
         document.getElementById("txtVisionOuc"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getVisionOuc()%>";
         document.getElementById("txtProfitCenter"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getProfitCenter()%>";
         document.getElementById("txtSchmType"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getSchmType()%>";
         document.getElementById("txtFeedDate"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getFeedDate()%>";
         document.getElementById("txtAcid"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getAcid()%>";
         $("#txtPostingCount"+<%=intidx%>).html("<%=finDlyEnrichmentsVb1.getPostingCount()%>");
         if($("#txtPostingCount"+<%=intidx%>).html()=='0'){
        	 $("#txtPostingCount"+<%=intidx%>).css('cursor','default');
             }else{
            	 $("#txtPostingCount"+<%=intidx%>).css('cursor','hand');
             }
 		 document.getElementById("htxtMaker"+ <%=intidx%>).value =  "<%=finDlyEnrichmentsVb1.getMaker()!=0?""+finDlyEnrichmentsVb1.getMaker():""%>";
		 document.getElementById("htxtVerifier"+ <%=intidx%>).value = "<%=finDlyEnrichmentsVb1.getVerifier()!=0?""+finDlyEnrichmentsVb1.getVerifier():""%>";
		 document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=finDlyEnrichmentsVb1.getDateLastModified()%>";
		 document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=finDlyEnrichmentsVb1.getDateCreation()%>";
		 document.getElementById("txtpendingcount"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getPendingRecordCount()%>";
		 document.getElementById("txtmaxenrichSeq"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getMaxEnrichSeq()%>";
         <%if (finDlyEnrichmentsVb1.getPostingCount()== 0) {%> 
         $("#txtPostingCount"+<%=intidx%>).attr("disabled","disabled");
         $("#txtPostingCount"+<%=intidx%>).css("color","#CCC");
         $("#txtPostingCount"+<%=intidx%>).removeAttr("onclick");
          <%}%>
         document.getElementById("txtImbalance"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getImbalance()%>";
	<%intidx++;
		}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20);
<%}%>
fnUpdateRestrication();
</script>
<script type="text/javascript">
	$(function() {
		$('#txtStartDate').datepick();
		$('#txtEndDate').datepick();
	});
	
	document.getElementById('idPreviousActionType').value = actionType;
</script>
<div  id="divMakerVerifier">
<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0"  cellspacing=0 >
   	<tr>
    	<td width="91%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageMain(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif"  >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageMain(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}%>
    	<%if (intRecCount > intDisplaySize)
			intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>	
</div>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
		    title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<%=strResult%>",
		    type:"error",
		    afterClose: function() {
		     	 $('#txtCountry').removeAttr('disabled');
		     	 $('#txtLeBook').removeAttr('disabled');
		     	 $('#lstRunStatus').removeAttr('disabled');
		     	 $('#txtStartDate').removeAttr('disabled');
		     	 $('#txtEndDate').removeAttr('disabled');
		     	 
		    	    }
		});	
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
		$.msgBox({
		    title:"<message:message code='success' javaScriptEscape='true' />",
		    content:"<%=strResult%>",
		    type:"success",
		    afterClose: function() {
		     	 $('#txtCountry').removeAttr('disabled');
		     	 $('#txtLeBook').removeAttr('disabled');
		     	 $('#lstRunStatus').removeAttr('disabled');
		     	 $('#txtStartDate').removeAttr('disabled');
		     	 $('#txtEndDate').removeAttr('disabled');
		     	
		    	 fnQuery();
		    }
		});	
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
		
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%}%>
<script>
	document.getElementById('idPreviousActionType').value = actionType;
	if(document.getElementById('idPreviousActionType').value=="QueryResults" || document.getElementById('idPreviousActionType').value=="Clear"){
		$('#buttonUpdatePostings').attr('disabled', 'disabled');
		$('#buttonUpdatePostings').css('color', '#CCC');
	}
	if(document.getElementById('idPreviousActionType').value=="QueryResults" && document.getElementById('lstRunStatus').value=="S"){
		$("#gridtableID").find("input").attr("disabled", "disabled");
	}
	    var startyear=<%=currentYearMonthAC.substring(0,4)%>;
		var startmonth=<%=currentYearMonthAC.substring(4,6)%>-1;
		var endyear=<%=currentYearMonthAC.substring(0,4)%>;
		var endmonth=<%=currentYearMonthAC.substring(4,6)%>-1;
		var curDate= new Date((<%=currentYearMonthAC.substring(0,4)%>),(<%=currentYearMonthAC.substring(4,6)%>),0);
		if((document.getElementById('idPreviousActionType').value=="QueryResults") && 
			(document.getElementById('txtStartDate').value!=("01-"+<%=currentYearMonthAC.substring(4,6)%>+"-"+<%=currentYearMonthAC.substring(0,4)%>))|| 
			(document.getElementById('txtEndDate').value!=(curDate.getDate()+"-"+<%=currentYearMonthAC.substring(4,6)%>+"-"+<%=currentYearMonthAC.substring(0,4)%>))){
		}
</script>

</form>
<div id="dialog1" class="white_overlaycontentdialog1">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivdialog1" style="display: block;background-color:#000;">
	</div>
</div>
<div id="fadecontentdialog1" class="black_overlaycontentdialog1" style="background-color: #000;opacity: 0.2;position: absolute;"></div>

<!-- <div id="dialog1">
<div class="wowwindow-controlbar">
   <div onclick="lightDailogPopClose();" style="cursor:pointer;margin-top:5px;" class="close"></div>
   <div class="wowwindow-title">
</div>
</div>
</div> -->
<style>
#finDlyPopup{
	overflow:auto;
	background:#fff;
	border:1px solid #999;
}
#dialog1{
    background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute ;
    left: 2%;
    top: 3%;
    width: 95%;
    z-index:25;
    margin:auto !important; 
    border: 3px solid #34549a !important;
 	border-top:none;
}
#content {
    height: auto;
    position: relative;
    width: 100%;
    z-index: 25;
}
#tableID{
text-align:left;
}
#rept_popup{
  background-color: #fff;
  width:100%;
}
.popText{
  background-color: #fff !important;
}
#seltr{
  background-color: #269bd0 !important;
}
</style>
	<div id="lightcontentreview" class="white_overlaycontentreview" style="z-index:9995 !important;">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#FFF;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>

<div id="popupDivs">
</div>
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