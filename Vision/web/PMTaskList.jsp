<%@page import="com.vision.vb.PMTaskListVb"%>
<%@page import="com.vision.vb.StaffIdVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<script type="text/javascript" src="js/popBox1.3.0.js"></script>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.SelfAppraisalReviewVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int staffAppraisalCount = 0;
	int selfAppraisalCount = 0;
	int appraiserRecordCount = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	String errorType = "error";
  	HttpSession httpses       = request.getSession();
  	StaffIdVb staffIdVb = new StaffIdVb();
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	PMTaskListVb pmTaskListVb = new PMTaskListVb(); 
	ArrayList<NumSubTabVb> assessmentStatusAC = null;
	ArrayList resultAC = new ArrayList();
	ArrayList selfAppraisalResultAC = new ArrayList();
	ExceptionCode exceptionCode = null;
	String versionId = null;
	int queryPopupLength = -1;
	
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValuesPMTaskList") != null){
		List arrayCollectionTemp = (ArrayList)httpses.getAttribute("pageLoadValuesPMTaskList");	
		if (arrayCollectionTemp != null && arrayCollectionTemp.size()>0){
			assessmentStatusAC = (ArrayList) arrayCollectionTemp.get(0);
			staffIdVb = (StaffIdVb) arrayCollectionTemp.get(1);
			pmTaskListVb.setVersionId((String) arrayCollectionTemp.get(2));
		}
	}else if(request.getParameter("staffIdNotMapped") != null){
		strResult = request.getParameter("staffIdNotMapped");
		strSeverity = "F";
		strCategory = "NoStaff";
	}
	if(request.getAttribute("QueryResults") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("QueryResults");
		actionType = exceptionCode.getActionType();
		if(exceptionCode.getErrorCode() != 1){
			if(exceptionCode.getErrorCode() == 41){
				strSeverity = "F";
				/* strResult = (String)exceptionCode.getErrorMsg(); */
			}else{
				strSeverity = "F";
				strResult = exceptionCode.getErrorMsg();
			}
			return;
		}
		resultAC = (ArrayList)exceptionCode.getResponse();
		selfAppraisalResultAC = (ArrayList)exceptionCode.getRequest();
		actionType = exceptionCode.getActionType();
		staffAppraisalCount = resultAC.size();
		selfAppraisalCount = selfAppraisalResultAC.size(); 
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
		resultAC = (ArrayList)exceptionCode.getResponse();
		selfAppraisalResultAC = (ArrayList)exceptionCode.getRequest();
		pmTaskListVb = (PMTaskListVb)exceptionCode.getOtherInfo();
		if(resultAC != null){
			staffAppraisalCount = resultAC.size();
			if(resultAC.size() > 0){
				PMTaskListVb pmTaskListVb2 = (PMTaskListVb)resultAC.get(0);
				pmTaskListVb.setAllowSelfAppraisal(pmTaskListVb2.isAllowSelfAppraisal());
			}
		}
		if(selfAppraisalResultAC != null){
			selfAppraisalCount = selfAppraisalResultAC.size();
		}
		actionType = exceptionCode.getActionType();
		if(exceptionCode.getErrorCode() == 41){
			errorType = "info";
			/* actionType = vObjMain.getPreviousActionType(); */
		}
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = 0;
	long totalRowsSelf = 0;
	if(resultAC != null){
		totalRows = resultAC.size();
	}
	int index = (pmTaskListVb.getInternalStatus()==0 ? 1: pmTaskListVb.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + totalRows + " of " + totalRows;
	if(selfAppraisalResultAC != null){
		totalRowsSelf = selfAppraisalResultAC.size();
	} 
	String displayMessageSelfAppraisal = (((index-1) * pageSize) +1)   + " to " + totalRowsSelf + " of " + totalRowsSelf;
	
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>

screenVerificationReqd = '<%=pmTaskListVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isReadOnlyScreen = true;
window.history.forward(-1);

var ajx_req1;
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearPMTaskList.html","frmPMTaskList");
}
function fnDisplayPopUp(title,val){
	  		win = new Ext.Window({
		    closeAction: 'hide',
		    title: title,
		    contentEl:'Popupdiv1',
		    resizable: true,
		    bodyStyle: {
		        padding: '2px',
		        overflow: 'auto',
		    },
		    layout: 'fit',
		    plain: true,
		    modal:true,
		    width:500,
		    height: 300,
		    draggable:true
		});
        win.show(this);
    	$('#Popupdiv1').html(val);
}
function fnOpenComments(commentIndex,kpi){
	document.getElementById('lightcontent').style.display='block';
	if(kpi == true){
		$('#lightcontent > #btnSaveClose > table > tbody > tr > td > div#imgSave1 > a').attr('onClick', 'fnCloseComments('+commentIndex+',true)');
		document.getElementById('txtCommentsPop').value = document.getElementById('txtComments'+commentIndex+'').value;
	}else{
		$('#lightcontent > #btnSaveClose > table > tbody > tr > td > div#imgSave1 > a').attr('onClick', 'fnCloseComments('+commentIndex+',false)');
		document.getElementById('txtCommentsPop').value = document.getElementById('txtAppraiseReviewComments'+commentIndex+'').value;
	}
	 
}
function fnCloseComments(commentIndex,kpi){
	document.getElementById('lightcontent').style.display='none';
	if(kpi == true){
		document.getElementById('txtComments'+commentIndex+'').value=document.getElementById('txtCommentsPop').value;
	}else{
		document.getElementById('txtAppraiseReviewComments'+commentIndex+'').value=document.getElementById('txtCommentsPop').value;
	}
	document.getElementById('txtCommentsPop').value="";
}
function lightDailog1PopClose(){
	document.getElementById('lightcontent').style.display='none';
}
function fnQuery(){
	fnSubmitForm("queryPopupPMTaskList.html","frmPMTaskList");
}
function navPageMain(d){
	var index = parseInt(document.getElementById("txtMainPageCurrentPage").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function disableKeyFields(val){}
function refreshDataProvider1(start){
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	fnSubmitForm("queryPopupPMTaskList.html","frmPMTaskList");
}
function pmSelfAppraisal(varVisionouc,varOucDesc,varPeriodStart,varPeriodEnd,varAppraiserId,varAppraiserName,varDegn,varCountry, varLeBook, varVersionId,varDefinitionId,highid,varStaffId,varProcessMethod){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#4D6096');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','white');
	}
	var queryString='';
	queryString=queryString+'appraiserId='+varAppraiserId;
	queryString=queryString+'&appraiserName='+varAppraiserName;
	queryString=queryString+'&visionOUC='+varVisionouc;
	queryString=queryString+'&visionOUCDesc='+varOucDesc;
	queryString=queryString+'&periodStart='+varPeriodStart;
	queryString=queryString+'&periodEnd='+varPeriodEnd;
	queryString=queryString+'&appraiserDesignation='+varDegn;
	queryString=queryString+'&counrty='+varCountry;
	queryString=queryString+'&leBook='+varLeBook;
	queryString=queryString+'&versionId='+varVersionId;
	queryString=queryString+'&definitionId='+varDefinitionId;
	queryString=queryString+'&staffId='+varStaffId;
	queryString=queryString+'&processMethod='+varProcessMethod;
	
	if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		 
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'pmSelfAppraisal.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontentSelection').style.display='none';
					document.getElementById('fadecontentSelection').style.display='none';	
         		   showProgressBar();
      	     }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';
					$('body').append('<div id="commonOverlay"></div>');
					activeGrid(1);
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
			 }, success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentSelection').html(output);
				 	 
			      }else{
			 		  $('#lightcontentSelection').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });
}
function pmAssessment(varVisionouc,varOucDesc,varPeriodStart,varPeriodEnd,varStaffId,varStaffName,varDegn,varDoj,varCountry, varLeBook, varVersionId,varDefinitionId,highid,varAppraiserId,varProcessMethod,varAllowSelfAppraisal){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#4D6096');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','white');
	}
	var queryString='';
	queryString=queryString+'staffId='+varStaffId;
	queryString=queryString+'&staffName='+varStaffName;
	queryString=queryString+'&visionOUC='+varVisionouc;
	queryString=queryString+'&visionOUCDesc='+varOucDesc;
	queryString=queryString+'&periodStart='+varPeriodStart;
	queryString=queryString+'&periodEnd='+varPeriodEnd;
	queryString=queryString+'&StaffDesignation='+varDegn;
	queryString=queryString+'&staffDOJ='+varDoj;
	queryString=queryString+'&counrty='+varCountry;
	queryString=queryString+'&leBook='+varLeBook;
	queryString=queryString+'&versionId='+varVersionId;
	queryString=queryString+'&definitionId='+varDefinitionId;
	queryString=queryString+'&appraiserId='+varAppraiserId;
	queryString=queryString+'&processMethod='+varProcessMethod;
	queryString=queryString+'&allowSelfAppraisal='+varAllowSelfAppraisal;
	if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		 
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'pmAssessment.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontentSelection').style.display='none';
					document.getElementById('fadecontentSelection').style.display='none';	
         		 showProgressBar();
      	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';
					$('body').append('<div id="commonOverlay"></div>');
					var cenH=$('#center').parent().height();
					var tabH=100;
					var dataH=cenH - (tabH + 225);
				 buildScheduleDetailsDataT= $('#kpiRating > #gridtableID').dataTable( {
						"scrollY":""+dataH+"px",
				 		"scrollCollapse": true,
						"paging": false,
						"searching": false,
						"info": false,
						"ordering": false,
						"destroy": false,
						"bAutoWidth": false,
						"sScrollX": "100%",
					    "sScrollXInner": "140%",
				        "columns": [
				               { width: "12%" },
				              { width: "12%" },
				              { width: "18%" },
				              { width: "5%" },
				              { width: "6%" },
				              { width: "9%" },
				              { width: "9%" },
				              { width: "7%" },
				              { width: "7%" },
				              { width: "7%" }
				              ]
					});
					 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
					 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100); 
					   fnCalculate();
     	  },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentSelection').html(output);
				 	 
			      }else{
			 		  $('#lightcontentSelection').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });
}
var tabskpi;
$(document).ready(function() {
	tabskpi = new Ext.TabPanel({
        renderTo: 'tabs1',
        width:'100%',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
            {contentEl:'kpiTab', title: '<message:message code="staffAppraisal" />',id:'tab3'},
            {contentEl:'appraiserTab', title: '<message:message code="appraiseeReview" />',id:'tab4'}
        ]
    });
	document.getElementById('tabs1').style.display='block';
	
	var cenH=$('#center').parent().height();
		var tabH=0;
		var mvH=0;
		
		if($('#tableID').length>0){
			tabH=$('#tableID').height()+60;
		}
		var dataH=cenH-tabH-mvH-20;
		
    	/* $('#kpiTab').css('height',dataH + "px"); */
    	$('#appraiserTab').css('height',dataH + "px");
					activeGrid(1);

    	

    	tabskpi.getItem('tab3').on('activate', function(){
		 	if(document.getElementById('tabKpi_wrapper')){
			 	if(document.getElementById('tabKpi_wrapper').length=="0"){
					activeGrid(1);
			 	}
		 	}else{
				activeGrid(1);
			}
			 table.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
		});
		tabskpi.getItem('tab4').on('activate', function(){
		 	if(document.getElementById('tabAppraiser_wrapper')){
			 	if(document.getElementById('tabAppraiser_wrapper').length=="0"){
					activeGridAppraiser(2);
			 	}
		 	}else{
				activeGridAppraiser(2);
			}
			 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
		});
    	$(window).resize( function () {
			if(buildScheduleDetailsDataT){
				if(buildScheduleDetailsDataT.length>0){
					buildScheduleDetailsDataT.fnAdjustColumnSizing();
					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
				}
			}
			if(table){
				if(table.length>0){
					table.fnAdjustColumnSizing(false);
					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
				}
			}
        });
});
function enableFormItems(booleanValue){
	var limit = document.frmPMTaskList.elements.length;
	for (i=0;i<limit;i++) {
		document.frmPMTaskList.elements[i].disabled = booleanValue;
	}
}
function fnClearStaffId(){
	if(!stringHasValue(document.getElementById('txtStaffId').value)){
		document.getElementById('txtStaffName').value = "";	
	}
}
function fnStaffIdsLocal(txtStaffId, txtName, txtStfCountry, txtStfLeBook,title){
	var staffId = document.getElementById(txtStaffId).value;
	var query = "SELECT STAFF_ID, STAFF_NAME FROM STAFF_ID WHERE STF_STATUS = 0";
	var country = document.getElementById("txtCountry").value;
	var leBook = document.getElementById("txtLeBook").value;
	if(leBook != null && stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"--- ";
	}
	if(stringHasValue(staffId)){
		query =  query+" AND STAFF_ID LIKE ___"+staffId+"---! ";
	}
	query = query + " ORDER BY STAFF_ID";
	fnQueryString(txtStaffId, '', txtName, "<message:message code='staffId'/>", "<message:message code='name'/>", '', title, query, 0);
}
function activeGrid(gridID){

	var cenH=$('#center').parent().height();

	if(gridID=="1"){
		gridID="tabKpi";
		var cenH=$('#center').parent().height();
		var tabGH=$('#kpiTab').height();
		var mvH=0;
		var pagH=0;
		
		if($('#divMakerVerifier').length>0){
			pagH=$('#divMakerVerifier').height()+50;
		}
		
		var dataH=tabGH - pagH;
		var maxH=(dataH/cenH)*100;
		var maxDataH=(maxH/100)*cenH;
		
		table= $('#'+gridID+'').dataTable( {
			"scrollY":"auto",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": "100%",
			"sScrollXInner": "100%",
	        "columns": [
	              { width: "4%" },
	              { width: "16%" },
	              { width: "13%" },
	              { width: "14%" },
	              { width: "16%" },
	              { width: "7%" },
	              { width: "7%" },
	              { width: "7%" },
	              { width: "11%" }
	              ]
		});
		  if($('.dataTables_scrollBody').length>0){
		    	$('.dataTables_scrollBody').css('max-height',maxDataH-20 + "px");
		  }
		  		 table.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	
	}
}
function activeGridAppraiser(gridID){

	var cenH=$('#center').parent().height();

	if(gridID=="2"){
		gridID="tabAppraiser";
		var cenH=$('#center').parent().height();
		var tabGH=$('#appraiserTab').height();
		var mvH=0;
		var pagH=0;
		
		if($('#divMakerVerifier').length>0){
			pagH=$('#divMakerVerifier').height()+20;
		}
		
		var dataH=tabGH - pagH;
		var maxH=(dataH/cenH)*100;
		var maxDataH=(maxH/100)*cenH;
		
		buildScheduleDetailsDataT= $('#'+gridID+'').dataTable( {
			"scrollY":"auto",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": "99%",
			"sScrollXInner": "100%",
	        "columns": [
	               { width: "4%" },
	              { width: "16%" },
	              { width: "16%" },
	              { width: "16%" },
	              { width: "8%" },
	              { width: "8%" },
	              { width: "8%" },
	              { width: "10%" }
	              ]
		});
		  if($('.dataTables_scrollBody').length>0){
		    	$('.dataTables_scrollBody').css('max-height',maxDataH-20 + "px");
		  }
		  
		   buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	
	}
}
</script>
<form method="POST" name="frmPMTaskList" id="frmPMTaskList">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=pmTaskListVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=pmTaskListVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=pmTaskListVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value=""/>
	<input type="hidden" id="txtActionType" value="<%=actionType%>"/>
	<input type="hidden" name="versionId" value="<%=pmTaskListVb.getVersionId()%>"/>
	<input type="hidden" id="txtAllowSelfAppraisal" name="allowSelfAppraisal"  value="<%=pmTaskListVb.isAllowSelfAppraisal()%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="country" /></td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="counrty" style="width: 140px; text-transform: uppercase" 
				maxlength="2" readonly="readonly" id="txtCountry" value="<%=staffIdVb.getCountry()%>">
			</td>
			<td><message:message code="leBook" /></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 300px;"
				readonly="readonly" id="txtLeBook" value="<%=staffIdVb.getLeBook()%>">
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="appraiserId" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="appraiserId" style="width: 140px;text-align: left;"
				id="txtAppStaffId" readonly="readonly" value="<%=staffIdVb.getStaffId()%>">
			</td>
			<td id="tdID"><message:message code="appraiserName" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="appraiserName" style="width: 300px;text-align: left;"
				id="txtAppStaffName" readonly="readonly" value="<%=staffIdVb.getStaffName()%>">
			</td>			
		</tr>
		<tr>	
			<td nowrap="" id="tdID"><message:message code="visionOUC" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="VisionOuc" style="width: 140px;text-transform: uppercase" 
				maxlength="10" id="txtVisionOUC" value="<%=staffIdVb.getVisionOuc()!=null?staffIdVb.getVisionOuc():""%>">
			</td>
			<td nowrap="" id="tdID"><message:message code="description" /></td>
			 <td id="tdID">
				<input type="text" style="width: 300px;" autocomplete="off" size="25"  
				maxlength="45"  value="<%=staffIdVb.getVisionOucDesc()!=null?staffIdVb.getVisionOucDesc():""%>" readonly="readonly" id="txtVisionOUCDesc" name="visionOucDesc" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="staffId" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="staffId" style="width: 140px;text-align: left;text-transform:uppercase;"
				id="txtStaffId" value="<%=pmTaskListVb.getStaffId()!=null?pmTaskListVb.getStaffId():""%>" maxlength="15" 
				onblur="fnEnterAlphaNumber(event, this);fnClearStaffId();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
				autocomplete="off" style="width: 160px;text-transform: uppercase;">
				<img src="resources/themes/images/nav_screen_23.png" id="imgStaffId" class="magimg" onclick="fnStaffIdsLocal('txtStaffId','txtStaffName','txtCountry', 'txtLeBook','<message:message code='staffId' />')" />
			</td>
			<td id="tdID"><message:message code="staffName" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="staffName" style="width: 300px;text-align: left;"
				id="txtStaffName" readonly="readonly" value="<%=pmTaskListVb.getStaffName()!=null?pmTaskListVb.getStaffName():""%>">
			</td>
			<td id="tdID" nowrap><message:message code="status" /></td>
			<td id="tdID">
				<select class='chosen-select' name="assessmentStatus" id="lstAssessmentStatus" style="width:188px;">
				<option  name="assessmentStatus" value="-1"><message:message code="select"/></option>
				<%if(assessmentStatusAC != null){
					for (NumSubTabVb numSubTabVb : assessmentStatusAC){
					if (pmTaskListVb.getAssessmentStatus() == numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}
				}%>
				</select>
		</td>		
		</tr>
	</table>
	<br>
	<div id="tabs1" style="padding:0px 10px 10px 10px;">
	
	<div id="kpiTab" class="x-hide-display" style="width: 100%;">
	<table class="display" id="tabKpi" border=0 width="100%">
	
	  <thead>
	  <tr>
	  	<th style="width: 4%;" class="ui-state-default" nowrap><message:message code="siNo"/></th>
       	<th style="width: 16%;" class="ui-state-default" nowrap><message:message code="staffNameDesc"/></th>
       	<th style="width: 13%;" class="ui-state-default" nowrap><message:message code="designation"/></th>
       	<th style="width: 14%;" class="ui-state-default" nowrap><message:message code="visionOUC"/></th>
		<th style="width: 16%;" class="ui-state-default" nowrap><message:message code="version"/></th>
		<th style="width: 7%;" class="ui-state-default" nowrap><message:message code="periodStart"/></th>
		<th style="width: 7%;" class="ui-state-default" nowrap><message:message code="periodEnd"/></th>
		<th style="width: 7%;" class="ui-state-default" nowrap><message:message code="assessment"/></th>
		<th style="width: 11%;" class="ui-state-default" nowrap><message:message code="status"/></th>
 	 </tr>
 	 </thead>
 	 <tbody>
 	 <%if(resultAC!=null){
 	 	int	 size=resultAC.size();
 	 	 for(Ctr = 0; Ctr < size; Ctr++){
 	 	 pmTaskListVb = (PMTaskListVb)resultAC.get(Ctr);%>
 	 	 <tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		<td id="t" style="padding-right: 5px;text-align:right">
			<%=pmTaskListVb.getStaffName()!=null?pmTaskListVb.getSequenceNumber():""%>
		 </td>
		<td id="t" style="padding-left: 5px">
			<%=pmTaskListVb.getStaffName()!=null?pmTaskListVb.getStaffName():""%>
		 </td>
		 <td id="t" style="padding-left: 5px">
			<%=pmTaskListVb.getStaffName()!=null?pmTaskListVb.getStaffDesignation():""%>
		 </td>
		 <td id="t" style="padding-left: 5px">
			<%=pmTaskListVb.getVisionOUCDesc()!=null?pmTaskListVb.getVisionOUCDesc():""%>
		 </td>
		<td id="t">
			<a id="aID" style="text-align: right"><%=(pmTaskListVb.getVersionName())!=null?pmTaskListVb.getVersionName():""%></a>
		</td>
		<td id="t">
			<a id="aID" style="text-align: right"><%=(pmTaskListVb.getPeriodStart())!=null?pmTaskListVb.getPeriodStart():""%></a>
		</td>
		<td id="t">
			<a id="aID" style="text-align: right"><%=(pmTaskListVb.getPeriodEnd())!=null?pmTaskListVb.getPeriodEnd():""%></a>
		</td>
		<td id="t" style="text-align: center;">
			<%if(pmTaskListVb.getAssessmentStatus() == 1 || pmTaskListVb.getAssessmentStatus() == 2 || pmTaskListVb.getAssessmentStatus() == 5){%>
				<a	href="javascript:pmAssessment('<%=pmTaskListVb.getVisionOUC()%>','<%=pmTaskListVb.getVisionOUCDesc()%>','<%=pmTaskListVb.getPeriodStart()%>','<%=pmTaskListVb.getPeriodEnd()%>','<%=pmTaskListVb.getStaffId()%>','<%=pmTaskListVb.getStaffName()%>','<%=pmTaskListVb.getStaffDesignation()%>','<%=pmTaskListVb.getStaffDOJ()%>','<%=pmTaskListVb.getCounrty()%>','<%=pmTaskListVb.getLeBook()%>', '<%=pmTaskListVb.getVersionId()%>','<%=pmTaskListVb.getDefinitionId()%>','<%=Ctr %>n','<%=pmTaskListVb.getAppraiserId()%>','<%=pmTaskListVb.getProcessMethod()%>','<%=pmTaskListVb.isAllowSelfAppraisal()%>');"
					style='cursor: hand; color: #4D6096;' href='#'><message:message	code='appraise' /></a>
			<%}else{%>
				<a	style='color: gray;'><message:message	code='appraise' /></a>
			<%}%>
		</td>
		<td id="t" style="padding-left: 4px">
			<%for (NumSubTabVb numSubTabVb: assessmentStatusAC){
					if (pmTaskListVb.getAssessmentStatus() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		</tr>
		<%}}%>
		<%if(staffAppraisalCount<21){
		for(; Ctr<intDisplaySize; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
	  	<td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %>
	   </tbody>
 	 </table>
	  <div width="100%" id="divMakerVerifier">
<%if (staffAppraisalCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageMain(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageMain(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (staffAppraisalCount > intDisplaySize)
		staffAppraisalCount = intDisplaySize ;%>
	<%}%>
   </tr>
 </table>
 </div>
 	
</div>
	<div id="appraiserTab" class="x-hide-display" style="width: 100%;">
	<table id="tabAppraiser" class="display" border=0 width="100%">
	  <thead>
	  <tr>
	  	<th style="width: 4%;" class="ui-state-default" nowrap><message:message code="siNo"/></th>
	  	<th style="width: 16%;" class="ui-state-default" nowrap><message:message code="appraiserName"/></th>
       	<th style="width: 16%;" class="ui-state-default" nowrap><message:message code="visionOUC"/></th>
		<th style="width: 16%;" class="ui-state-default" nowrap><message:message code="version"/></th>
		<th style="width: 8%;" class="ui-state-default" nowrap><message:message code="periodStart"/></th>
		<th style="width: 8%;" class="ui-state-default" nowrap><message:message code="periodEnd"/></th>
		<th style="width: 8%;" class="ui-state-default" nowrap><message:message code="assessment"/></th>
		<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="status"/></th>
 	 </tr>
 	 </thead>
 	 <tbody>
 	 <%if(selfAppraisalResultAC!=null){
 	 	int	 size=selfAppraisalResultAC.size();
 	 	 for(Ctr = 0; Ctr < size; Ctr++){
 	 	 pmTaskListVb = (PMTaskListVb)selfAppraisalResultAC.get(Ctr);%>
 	 	 <tr <%if((Ctr+1)%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		<td id="t" style="padding-left: 5px">
			<%=pmTaskListVb.getSequenceNumber()!=null?pmTaskListVb.getSequenceNumber():""%>
		 </td>
		<td id="t" style="padding-left: 5px">
			<%=pmTaskListVb.getAppraiserName()!=null?pmTaskListVb.getAppraiserName():""%>
		 </td>
		 <td id="t" style="padding-left: 5px">
			<%=pmTaskListVb.getVisionOUCDesc()!=null?pmTaskListVb.getVisionOUCDesc():""%>
		 </td>
		<td id="t">
			<a id="aID"><%=(pmTaskListVb.getVersionName())!=null?pmTaskListVb.getVersionName():""%></a>
		</td>
		<td id="t">
			<a id="aID"><%=(pmTaskListVb.getPeriodStart())!=null?pmTaskListVb.getPeriodStart():""%></a>
		</td>
		<td id="t">
			<a id="aID" style="text-align: right"><%=(pmTaskListVb.getPeriodEnd())!=null?pmTaskListVb.getPeriodEnd():""%></a>
		</td>
		<td id="t" style="text-align: center;">
		<%if(pmTaskListVb.getAssessmentStatus() == 4){%>
			<a href="javascript:pmSelfAppraisal('<%=pmTaskListVb.getVisionOUC()%>','<%=pmTaskListVb.getVisionOUCDesc()%>','<%=pmTaskListVb.getPeriodStart()%>','<%=pmTaskListVb.getPeriodEnd()%>','<%=pmTaskListVb.getAppraiserId()%>','<%=pmTaskListVb.getAppraiserName()%>','<%=pmTaskListVb.getAppraiserDesignation()%>','<%=pmTaskListVb.getCounrty()%>','<%=pmTaskListVb.getLeBook()%>', '<%=pmTaskListVb.getVersionId()%>','<%=pmTaskListVb.getDefinitionId()%>','<%=Ctr %>n','<%=pmTaskListVb.getStaffId()%>','<%=pmTaskListVb.getProcessMethod()%>');"
			 style='cursor:hand;color:#4D6096;' href='#'><message:message code='appraise' /></a>
		<%}else{%>
			<a style='color:gray;'><message:message code='appraise' /></a>
		<%} %>	
		</td>
		<td id="t" style="text-align: center;">
			<%for (NumSubTabVb numSubTabVb: assessmentStatusAC){
					if (pmTaskListVb.getAssessmentStatus() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		</tr>
		<%}}%>
		<%if(staffAppraisalCount<21){
		for(Ctr=0; Ctr<intDisplaySize; Ctr++){%>
	  	<tr <%if((Ctr+1)%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
	  	<td id="t">&nbsp;</td>
	  	<td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %>
	   </tbody>
 	</table>
	  <div width="100%" id="divMakerVerifier">
	<%if (selfAppraisalCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessageSelfAppraisal%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageMain(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageMain(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (selfAppraisalCount > intDisplaySize)
		selfAppraisalCount = intDisplaySize ;%>
	<%}%>
   </tr>
 </table>
 </div>
 	
</div>
</div>
<% if((!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0) || "NoStaff".equalsIgnoreCase(strCategory)){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", '<%=errorType%>', '');
		</script>	
<%}}
if(pmTaskListVb.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<%}%>

</form>
<style>
#header li {
	display: inline;
	border: solid;
	border-width: 1px 1px 0 1px;
	margin: 0 0.5em 0 0;
}
</style>
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="z-index:27;border:3px solid #34549A !important;left: 2%;width:95% !important;margin:auto !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px;padding-bottom:0px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>


<div id="Popupdiv1" style="background-color: white;height: 100%;display:none"></div>
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent" style="display: none;top: 20%;border: 2px solid #005a89;border-top: none">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog1PopClose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="comments" /></div>
  </div>
  <table border="0" width="100%" cellspacing=0 id="tableID">
   <tr style="padding-top: 0px">
    <textarea name="txtCommentsPop" id="txtCommentsPop" class="txt" style="font-color= black;overflow: auto;border: none" id="txtQuery1" cols="60" rows="12"></textarea>
   </tr>
 </table>
 <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;">
  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
    <tr>
      <td id="tdApproverec" width="70">
        <div align="center" id="imgSave1">
         <a href="#" style="width: 30px" class="button approve" onclick="fnCloseComments()" id="buttonSave" title="<message:message code="ok"/>"><message:message code="ok" /></a>
        </div>
      </td>
  </tr>
  </table>
 </div> 
  </div>
  <div id="fadecontent" class="black_overlaycontent"></div>
<style type="text/css">
input:disabled {
color:#CCC !important
}
ul.x-tab-strip-top{
background-image:none !important;
background-color:#FFFFFF !important;
border-bottom:0px solid #8db2e3;
}


.x-tab-panel-header{
border:none !important;
}
#tab3{
	width:100% !important;
}
#tab3 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab3 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab4 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab4{
	width:100% !important;
}
#tab4 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
</style>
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