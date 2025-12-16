<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.LossEventSubCatVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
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
  	ArrayList<LossEventSubCatVb> lostCategoryList = null;
  	ArrayList<NumSubTabVb> lossSubCatAC = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	LossEventSubCatVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	ArrayList arrListRecMode = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if("Clear".equalsIgnoreCase(actionType)){
		lostCategoryList = new ArrayList();
		vObjMain = new LossEventSubCatVb();
		lostCategoryList.add(vObjMain);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIAC = (ArrayList) list.get(1);
		}
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (LossEventSubCatVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			lostCategoryList = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = lostCategoryList.size();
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
		vObjMain = (LossEventSubCatVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		lostCategoryList = (ArrayList)exceptionCode.getResponse();
		intRecCount = lostCategoryList.size();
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
<script type="text/javascript">
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=lostCategoryList.size()%>';
var intInitIndex = <%if(lostCategoryList.size()<=0){%>0<%}else{%><%=lostCategoryList.size() > intDisplaySize ? intDisplaySize : lostCategoryList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	for( i=0;i <= intInitIndex; i++){
		document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
		$('#lstRecordIndicator'+ i).trigger("liszt:updated");
	}
}
function fnSubmitPP(){
	disableKeyFields(false);
	enableFormItems(false);
	document.frmLossEventSubCat.htxtTitle.value = document.getElementById("txtTitle0").value;
	document.frmLossEventSubCat.htxtShortCode.value = document.getElementById("txtShortCode0").value;
	document.frmLossEventSubCat.htxtCategory.value = document.getElementById("txtCategory0").value;
	/* document.frmLossEventSubCat.action="queryLostEventSubCat.html"; */
	var queryString='';
	queryString = $("#frmLossEventSubCat").serialize();

	 if(ajx_req1){
		  	ajx_req1.abort();
	 }
     fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: "queryLostEventSubCat.html",
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
	 		$('#partfooter > .x-panel-bwrap > .x-panel-body').css('height','50px');
 		 	var cenH=$('#west-panel > .x-panel-bwrap >.x-panel-body').height();
 		 	//$('#center').parent().height(cenH);
 		 	Ext.getCmp('west-panel').collapsed = false;
 		 	Ext.getCmp('west-panel').toggleCollapse();
 	 		if($('#gridtableID_wrapper').length>0){
 	 			if(table){
 	 				if(table.length>0){
 	 					table.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 			if(buildScheduleDetailsDataT){
 	 				if(buildScheduleDetailsDataT.length>0){
 	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 		}
 	 		
 	 		var cenH=$('#center').parent().height();
 	 		var mvH=0;
 	 		var pagH=0;
 	 		var disTabH=0;
 	 		var tabH=0;
 	 		var actH=0;
 	 		
 	 		if($('#tableID').length>0){
 	 			tabH=$('#tableID').height();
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
 	 		if($('.dataTables_scrollBody').length>0){
 	 	    	$('.dataTables_scrollBody').css('max-height',dataH + "px");
 	 	    }
          	hideProgressBar();
		 },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#center').html();
	             var out2 = $(el).find('#footer').html();
	             var out3 = $(el).find('#getScript').html();
	   	      	 $('#getScript').html(out3);
	             document.getElementById('partfooter').style.display='block';
	   	      	 $('#center').html(out1);
	   	    	 testScript(); 
	   	      	 document.getElementById('north').style.display='block';
	   	      	 document.getElementById('partitle').style.display='block';
		       }
			} 
	  });
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	
}
var ajx_req1;
function fnQuery(){
	fnSubmitPP();
}
function fnClear(){
	fnSubmitForm("clearLostEventSubCat.html");
	/* document.frmLossEventSubCat.action="clearLostEventSubCat.html";
	document.frmLossEventSubCat.method="POST";
	document.frmLossEventSubCat.submit();
	showProgressBar(); */
}
function fnValidate(operation){
	var flag = false;
	var intCount = document.frmLossEventSubCat.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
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
   	if(!stringHasValue(document.getElementById('txtTitle'+ intidx).value)){
		showAlert("<message:message code='losseventSubCategory' javaScriptEscape='true' />", "<message:message code='alertPleaseSubCategory' javaScriptEscape='true' />", "error", 'txtTitle'+ intidx);
		return false;
	}
   	if(!stringHasValue(document.getElementById('txtShortCode'+ intidx).value)){
		showAlert("<message:message code='shortCode' javaScriptEscape='true' />", "<message:message code='alertShortCode' javaScriptEscape='true' />", "error", 'txtShortCode'+ intidx);
		return false;
	}	
   	if(!stringHasValue(document.getElementById('txtCategory'+ intidx).value)){
		showAlert("<message:message code='losseventCategory' javaScriptEscape='true' />", "alertPleaseCategory", "error", 'txtCategory'+ intidx);
		return false;
	}
   	if (document.getElementById('lstStatus'+ intidx).value == -1){
    	document.getElementById('lstStatus'+ intidx).value = 0;
    	$('#lstStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}
function fnSubmitForm(action){
	disableKeyFields(false);
	/* document.frmLossEventSubCat.method="POST";
	document.frmLossEventSubCat.submit();
	showProgressBar(); */


	var queryString='';
	queryString = $("#frmLossEventSubCat").serialize();

	 if(ajx_req1){
		  	ajx_req1.abort();
	 }
     fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
	 		$('#partfooter > .x-panel-bwrap > .x-panel-body').css('height','50px');
 		 	var cenH=$('#west-panel > .x-panel-bwrap >.x-panel-body').height();
 		 	//$('#center').parent().height(cenH);
 		 	Ext.getCmp('west-panel').collapsed = false;
 		 	Ext.getCmp('west-panel').toggleCollapse();
 	 		if($('#gridtableID_wrapper').length>0){
 	 			if(table){
 	 				if(table.length>0){
 	 					table.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 			if(buildScheduleDetailsDataT){
 	 				if(buildScheduleDetailsDataT.length>0){
 	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 		}
 	 		
 	 		var cenH=$('#center').parent().height();
 	 		var mvH=0;
 	 		var pagH=0;
 	 		var disTabH=0;
 	 		var tabH=0;
 	 		var actH=0;
 	 		
 	 		if($('#tableID').length>0){
 	 			tabH=$('#tableID').height();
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
 	 		if($('.dataTables_scrollBody').length>0){
 	 	    	$('.dataTables_scrollBody').css('max-height',dataH + "px");
 	 	    }
          	hideProgressBar();
		 },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#center').html();
	             var out2 = $(el).find('#footer').html();
	             var out3 = $(el).find('#getScript').html();
	   	      	 $('#getScript').html(out3);
	             document.getElementById('partfooter').style.display='block';
	   	      	 $('#center').html(out1);
	   	    	 testScript(); 
	   	      	 document.getElementById('north').style.display='block';
	   	      	 document.getElementById('partitle').style.display='block';
		       }
			} 
	  });
}
function fnAdd(){
	if(fnValidate('Add')){
		/* document.frmLossEventSubCat.action="addLostEventSubCat.html"; */
		fnSubmitForm("addLostEventSubCat.html");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		/* document.frmLossEventSubCat.action="modifyLostEventSubCat.html"; */
		fnSubmitForm("modifyLostEventSubCat.html");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		/* document.frmLossEventSubCat.action="deleteLostEventSubCat.html"; */
		fnSubmitForm("deleteLostEventSubCat.html");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function fnCategory(txtCategory, txtCategoryDesc,title){
	var query = "SELECT ID,TITLE FROM LOSSEVENTCATEGORY";
	var title = document.getElementById(txtCategoryDesc).value;
	if(stringHasValue(title)){
		query =  query+" AND TITLE LIKE ___"+title+"---! ";
	}
	query = query + "  ORDER BY ID";
	fnQueryString(txtCategory,'', txtCategoryDesc, "Id", "Loss Event Category", '', title, query, 0);
}
var queryString='';
var width1 = '';
var width2 = '';
var width3 = '';
function fnMagnifierContent(){
	var c=$('#lightcontent').attr('class');
	if(c=='white_overlaycontent ui-draggable'){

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
	if(ajx_req1){
		ajx_req1.abort();
	}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindowLocal.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
        beforeSend: function (){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
   		    showProgressBar();
	  	},complete: function (){
          	hideProgressBar();
          	$('.slidingDiv1 > .display1').dataTable( {
 		 		"scrollY":"450px",
 		 		"scrollCollapse": false,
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
		 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
	    	}
		}
	  });
}
function fnQueryString(targetField1, targetField2, targetField3, header1, header3, header2, title, query, numberOfCol){
	queryString = '';
	queryString=queryString+'header1='+header1;
	if(stringHasValue(header2)){
		queryString=queryString+'&header2='+header2;
	}
	queryString=queryString+'&header3='+header3;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetFieldDesc='+targetField3;
	if(stringHasValue(targetField2)){
		queryString=queryString+'&targetField2='+targetField2;
	}
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	queryString=queryString+'&query='+query;
	fnMagnifierContent();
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
    td5.align='center';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    
    td1.innerHTML="<input class=checkbox style='padding-left:0px' type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    td2.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtTitle"+ intIndex + "' id='txtTitle"+ intIndex + "' value='' style='width:95%;' size=42 maxlength=100 onBlur='onChange=fnChangedRecord("+ intIndex +");'>";
    td3.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtShortCode"+ intIndex + "' id='txtShortCode"+ intIndex + "' value='' style='width:95%;text-transform: uppercase;' onkeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' size=80 maxlength=3 onBlur='fnChangedRecord("+ intIndex +");'>";

    strInnerHtml="<input class=' x-form-text x-form-field' type='text' name='txtCategory"+ intIndex + "' id='txtCategory"+ intIndex + "' value='' style='width:85%;' size=80 maxlength=32'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCategory"+intIndex+"' onClick=\"fnCategory('txtCategoryId" + intIndex +"', 'txtCategory"+ intIndex + "', 'Loss Event Category')\" style='cursor:pointer;' >";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtId" + intIndex + "' id = 'txtId" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtCategoryId" + intIndex + "' id = 'txtCategoryId" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtId' + intIndex + '" id="htxtId' + intIndex + '" value="">';
    td4.innerHTML= strInnerHtml; 

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstStatus"+ intIndex + "'  id='lstStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    td5.innerHTML= strInnerHtml;

    strInnerHtml = "<select  class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < recordIAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td6.innerHTML= strInnerHtml;
	    //Maker
    td7.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td8.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";

	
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
	var intCount = document.frmLossEventSubCat.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		if(!fnDoValidate(intidx)){return false;};
	}
	 intidx = intidx + 1;
     addControls(intidx-1,false,true);
	 document.frmLossEventSubCat.htxtoffset.value = intidx ;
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
	fnSubmitForm("queryLostEventSubCat.html");
}
function enableFormItems(value){
	var limit = document.frmLossEventSubCat.elements.length;
	for (i=0;i<limit;i++) {
		document.frmLossEventSubCat.elements[i].disabled = value;
	}
	var intCount = document.frmLossEventSubCat.htxtoffset.value;
}
$(document).ready(function(){
	var cenH=$('#center').parent().height();
	var mvH=0;
	var pagH=0;
	
	
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	if($('#divMakerVerifier')){
		pagH=$('#divMakerVerifier').height();
	}
	var dataH=cenH - (mvH + pagH);

	table=$('.display').dataTable( {
		"scrollY":"auto",
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"sScrollX": "99%",
		"sScrollXInner": "100%",
        "columns": [
                  { width: "2%" },
                  { width: "25%" },
                  { width: "8%" },
                  { width: "25%" },
                  { width: "8%" },
                  { width: "9%" },
                  { width: "7%" },
                  { width: "7%" }
              ]
	     });

		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
		 /* if($('#txtActionType').val() == 'QueryResults'){
			setDynaProfile(dynamicRowsSize, 'QueryResults',screenVerificationReqd,currentMaker, "Y", "Y", "Y", pInquiry, pVerification);
		} */
});

</script>
<form  action="post" name="frmLossEventSubCat" id="frmLossEventSubCat">
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
<input type="hidden" name="title" id="htxtTitle" />
<input type="hidden" name="shortCode" id="htxtShortCode" />
<input type="hidden" name="txtCategory" id="htxtCategory" />
<input type="hidden" name="id" id="htxtId" />
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="isPagination" id="isPagination" value="false"/>
<input type= "hidden" name="htxtoffset" value="<%=lostCategoryList.size()%>">
<input type= "hidden" id="txtActionType" value="<%=actionType%>">

   <table class="display" id="gridtableID" >
           <thead>
             <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width:25%" class="ui-state-default" nowrap><message:message code="losseventSubCategory"/></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="shortCode" /></th>
		        <th style="width:25%" class="ui-state-default" nowrap><message:message code="losseventCategory" /></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width: 9%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width: 7%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width: 7%" class="ui-state-default" nowrap><message:message code="verifier" /></th>  
	         </tr>
           </thead>
		<tbody></tbody>
	</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && lostCategoryList.size() > 0 ){%>
	document.frmLossEventSubCat.htxtoffset.value = <%=lostCategoryList.size()%>;
	<%int intidx = 0;
	for(LossEventSubCatVb lossEventSubCatVb : lostCategoryList){
		if(lossEventSubCatVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,true);
			<%}else{%>
				addControls(<%=intidx%>,false,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}%>
        <%if (lossEventSubCatVb.isChecked()){ %>
    		document.getElementById("chk" + <%=intidx%>).checked = true;
     	<%}%>		
        document.getElementById("txtTitle"+<%=intidx%>).value = "<%=lossEventSubCatVb.getTitle()%>";
        document.getElementById("txtId"+<%=intidx%>).value = "<%=lossEventSubCatVb.getId()%>";
        document.getElementById("htxtnewflag"+<%=intidx%>).value="<%=lossEventSubCatVb.isNewRecord()%>";
		document.getElementById("txtShortCode"+<%=intidx%>).value = "<%=lossEventSubCatVb.getShortCode()%>";
		document.getElementById("txtCategory"+<%=intidx%>).value = "<%=lossEventSubCatVb.getCategoryDesc()!=null?lossEventSubCatVb.getCategoryDesc():""%>";
		document.getElementById("txtCategoryId"+<%=intidx%>).value = "<%=lossEventSubCatVb.getCategoryId()%>";
		document.getElementById("lstStatus" + <%=intidx%>).value = "<%=lossEventSubCatVb.getStatus()%>";
		document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=lossEventSubCatVb.getStatus()%>";
		document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=lossEventSubCatVb.getRecordIndicator()%>";
 		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=lossEventSubCatVb.getRecordIndicator()%>";
 		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=lossEventSubCatVb.getDateLastModified()%>";
 		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=lossEventSubCatVb.getMaker()!=0?""+lossEventSubCatVb.getMaker():""%>";
 		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=lossEventSubCatVb.getVerifier()!=0?""+lossEventSubCatVb.getVerifier():""%>";
 		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=lossEventSubCatVb.getDateCreation()%>";
		document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=lossEventSubCatVb.getMaker()!=0?""+lossEventSubCatVb.getMaker():""%>";
		document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=lossEventSubCatVb.getVerifier()!=0?""+lossEventSubCatVb.getVerifier():""%>";
	<%
	intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
</script>

<div width="100%" id="divMakerVerifier">
  <div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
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
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmLossEventSubCat.txtTotalRows.value = 0;
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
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
  