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
<script type="text/javascript" src="js/StringUtils.js"></script>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int staffAppraisalCount = 0;
	int selfAppraisalCount = 0;
	int intRecCount        = 0;
	int appraiserRecordCount = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	StaffIdVb staffIdVb = new StaffIdVb();
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	PMTaskListVb pmTaskListVb2 = null;
	PMTaskListVb pmTaskListVb = new PMTaskListVb(); 
	ArrayList<NumSubTabVb> processStatusAC = null;
	ArrayList<AlphaSubTabVb> roleCodeArrayC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList resultAC = new ArrayList();
	ArrayList<PMTaskListVb> selfAppraisalResultAC  = new ArrayList();
	ExceptionCode exceptionCode = null;
	String versionId1 = null;
	int queryPopupLength = -1;
	
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List arrayCollectionTemp = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (arrayCollectionTemp != null && arrayCollectionTemp.size()>0){
			roleCodeArrayC = (ArrayList) arrayCollectionTemp.get(0);
			processStatusAC = (ArrayList) arrayCollectionTemp.get(1);
			pmTaskListVb = (PMTaskListVb)arrayCollectionTemp.get(2);
	 }
	 
	}
	if("Clear".equalsIgnoreCase(actionType)){
		pmTaskListVb2 = new PMTaskListVb();
		selfAppraisalResultAC = new ArrayList();
	}
	if(request.getAttribute("QueryResults") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("QueryResults");
		actionType = exceptionCode.getActionType();
		if(exceptionCode.getErrorCode() != 1){
			if(exceptionCode.getErrorCode() == 41){
				strSeverity = "F";
				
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
		selfAppraisalResultAC = (ArrayList)exceptionCode.getResponse();
		pmTaskListVb = (PMTaskListVb)exceptionCode.getOtherInfo();
		if(resultAC != null){
			staffAppraisalCount = resultAC.size();
			if(resultAC.size() > 0){
				PMTaskListVb pmTaskListVb3 = (PMTaskListVb)resultAC.get(0);
				pmTaskListVb.setAllowSelfAppraisal(pmTaskListVb2.isAllowSelfAppraisal());
			}
		}
		if(selfAppraisalResultAC != null){
			selfAppraisalCount = selfAppraisalResultAC.size();
		}
		actionType = exceptionCode.getActionType();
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
	fnSubmitFormLocal("clearConsistencyRating.html","frmConsistencyRating");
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
function disableKeyFields(boolenValue){}
function lightDailog1PopClose(){
	document.getElementById('lightcontent').style.display='none';
}
function fnQuery(){
	fnSubmitFormLocal("queryPopupConsistencyRating.html","frmConsistencyRating");
}
function navPage(d){
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	 document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	fnSubmitFormLocal("queryPopupConsistencyRating.html","frmConsistencyRating");
}

function pmSelfAppraisal(varStaffId,varVisionouc,varPeriodStart,varPeriodEnd,varVersionId,varVersionName,varStaffName,varCountry, varLeBook,varOucDesc,varDefinitionId,highid,varDegn,varDoj){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#4D6096');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','white');
	}
	var queryString='';
	queryString=queryString+'&staffName='+varStaffName;
	queryString=queryString+'&staffId='+varStaffId;
	queryString=queryString+'&staffDesignation='+varDegn;
	queryString=queryString+'&staffDOJ='+varDoj;
	queryString=queryString+'&visionOUC='+varVisionouc;
	queryString=queryString+'&periodStart='+varPeriodStart;
	queryString=queryString+'&periodEnd='+varPeriodEnd;
	queryString=queryString+'&visionOUCDesc='+varOucDesc;
	queryString=queryString+'&versionId='+varVersionId;
	queryString=queryString+'&versionName='+varVersionName;
	queryString=queryString+'&counrty='+varCountry;
	queryString=queryString+'&leBook='+varLeBook;
	queryString=queryString+'&definitionId='+varDefinitionId;
	
	if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		 
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'ConsistencyRatingSelfAppraisal.html?'+queryString,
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
function enableFormItems(booleanValue){
	var limit = document.frmConsistencyRating.elements.length;
	for (i=0;i<limit;i++) {
		document.frmConsistencyRating.elements[i].disabled = booleanValue;
	}
}

function fnVersionId(txtKpiVersionId, txtKpiVersionDescription,txtValidityStart, txtValidityEnd,txtCountry, txtLeBook,title){
	
	var leBook = document.getElementById('txtLeBook').value;
	var country = document.getElementById('txtCountry').value;
	var oldVersionId = document.getElementById('txtKpiVersionId').value;

	var query = "SELECT KPI_VERSION_ID, DESCRIPTION, To_Char(START_DATE, 'DD-MM-YYYY') START_DATE, To_Char(END_DATE, 'DD-MM-YYYY') END_DATE, COUNTRY, LE_BOOK FROM KPI_VERSIONS WHERE KPI_VERSION_STATUS = 0";

	if(leBook != null && stringHasValue(leBook)){
		query =  query+"  AND LE_BOOK = ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- ";
	}
	if(oldVersionId != null && stringHasValue(oldVersionId)){
		query =  query+" AND KPI_VERSION_ID LIKE ___"+oldVersionId+"---! ";
	}
 
	query = query + " ORDER BY KPI_VERSION_ID";
	fnQueryString2('txtValidityStart','txtValidityEnd','txtKpiVersionId','txtKpiVersionDescription', "<message:message code='country'/>", "<message:message code='leBook'/>", "<message:message code='kpiVersionId'/>","<message:message code='description'/>", title, query, 6);
}
function fnQueryString2(targetField1, targetField2, targetField3, targetFieldDesc, header1, header2, header3, header4, title, query, numberOfCol){
	
	var queryString = '';
	queryString=queryString+'header1='+header1;
	queryString=queryString+'&header2='+header2;
	queryString=queryString+'&header3='+header3;
	queryString=queryString+'&header4='+header4;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetField2='+targetField2;
	queryString=queryString+'&targetField3='+targetField3;
	queryString=queryString+'&targetFieldDesc='+targetFieldDesc;
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	var width4 = '';
	if(width4 != '')
		queryString=queryString+'&coumnFourWidth='+width4;	
	
		queryString=queryString+'&query='+query;

	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
    }
	if(ajx_req1){
		ajx_req1.abort();
	}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow1.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		beforeSend: function (){
 		    showProgressBar();
	 	},complete: function (){
          	hideProgressBar();
	    },
		success: function(output) {
			if(output!="" && output!="0"){
		 		$('#lightcontentreview').html(output);
	    	}else{
		 		$('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
	    	}
		}
	  });
}
function fnSubmitFormLocal(action, formId){
	disableKeyFields(false);
	var queryString='';
	queryString = $("#"+formId).serialize();
	if(ajx_req1){
		ajx_req1.abort();
	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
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
	 		if(!Ext.getCmp('west-panel').collapsed){
	 			Ext.getCmp('west-panel').toggleCollapse();
	 		}
	 		fnClearStaffId();
	 		fnClearVisionOUC();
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
function fnQueryString1(targetField1, targetField2, targetField3, targetFieldDesc, header1, header2, header3, header4, title, query, numberOfCol){
	var queryString = '';
	queryString=queryString+'header1='+header1;
	queryString=queryString+'&header2='+header2;
	queryString=queryString+'&header3='+header3;
	queryString=queryString+'&header4='+header4;
	
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetField2='+targetField2;
	queryString=queryString+'&targetField3='+targetField3;
	queryString=queryString+'&targetFieldDesc='+targetFieldDesc;
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	var width4 = '';
	if(width4 != '')
		queryString=queryString+'&coumnFourWidth='+width4;	
	
		queryString=queryString+'&query='+query;
	
//	fnMagnifierContent();

	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
    }
	if(ajx_req1){
		ajx_req1.abort();
	}
	$('.slidingDivreview').html('<img class="ajax-loader" src="images/loading.png"/>');
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow1.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		async:false,
		success: function(output) {
			if(output!="" && output!="0"){
		 		$('#lightcontentreview').html(output);
	    	}else{
		 		$('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
	    	}
		}
	  });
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
function fnClearStaffId(){
	if(!stringHasValue(document.getElementById('txtStaffId').value)){
		document.getElementById('txtStaffName').value = "";	
	}
}
function fnClearVisionOUC(){
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		document.getElementById('txtVisionOucDesc').value = "";	
	}
}
function fnClearVersionId(){
	if(!stringHasValue($('#txtKpiVersionId').val())){
		$('#txtKpiVersionDescription').val("");
		$('#txtValidityStart').val("");
		$('#txtValidityEnd').val("");
	}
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
			"scrollY":""+dataH+"px",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": "100%",
			"sScrollXInner": "100%",
	        "columns": [
	              { width: "16%" },
	              { width: "16%" },
	              { width: "16%" },
	              { width: "8%" },
	              { width: "8%" },
	              { width: "8%" },
	              { width: "8%" },
	              ]
		});
		  if($('.dataTables_scrollBody').length>0){
		    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
		  }
		  		 table.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	
	}
}

</script>
<form method="POST" name="frmConsistencyRating" id="frmConsistencyRating">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=pmTaskListVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=pmTaskListVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=pmTaskListVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value=""/>
	<input type="hidden" id="txtActionType" value="<%=actionType%>"/>
	<input type="hidden" id="txtAllowSelfAppraisal" name="allowSelfAppraisal"  value="<%=pmTaskListVb.isAllowSelfAppraisal()%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="country" /></td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="counrty" style="width: 140px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=pmTaskListVb.getCounrty()!=null?pmTaskListVb.getCounrty():""%>">
				<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
			</td>
			<td><message:message code="leBook" /></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 300px;"
				id="txtLeBook" value="<%=pmTaskListVb.getLeBook()!=null?pmTaskListVb.getLeBook():""%>">
				<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
	    </td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="versionId" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="versionId" style="width: 140px;text-align: left;"
				onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false, false);fnClearVersionId();"
				id="txtKpiVersionId" value="<%=pmTaskListVb.getVersionId()!=null?pmTaskListVb.getVersionId():""%>">
				<img src="resources/themes/images/nav_screen_23.png" id="imgVersionId" class="magimg" onclick="fnVersionId(txtKpiVersionId, txtKpiVersionDescription, txtValidityStart, txtValidityEnd, txtCountry, txtLeBook,'KPI Version Id')" />
	   
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="versionName" style="width: 300px;text-align: left;"
				id="txtKpiVersionDescription" readonly="readonly" value="<%=pmTaskListVb.getVersionName()!=null?pmTaskListVb.getVersionName():""%>">
			</td>			
		</tr>
		<tr>	
			<td nowrap="" id="tdID"><message:message code="assessmentPeriodFrom" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="periodStart" readonly="readonly" style="width: 140px;text-transform: uppercase;background-color:white" 
				maxlength="10" id="txtValidityStart" value="<%=pmTaskListVb.getPeriodStart()!=null?pmTaskListVb.getPeriodStart():""%>">
			</td>
			<td nowrap="" id="tdID"><message:message code="To" /></td>
			 <td id="tdID">
				<input type="text" style="width: 300px;background-color:white" autocomplete="off" size="25"  
				maxlength="45"  value="<%=pmTaskListVb.getPeriodEnd()%>" readonly="readonly" id="txtValidityEnd" name="periodEnd" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>	
			<td nowrap="" id="tdID"><message:message code="visionOUC" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOUC" style="width: 140px;text-transform: uppercase" 
				maxlength="10" id="txtVisionOuc" value="<%=staffIdVb.getVisionOuc()!=null?staffIdVb.getVisionOuc():""%>"
				onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearVisionOUC()">
				<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnVisionOuc('txtVisionOuc','txtVisionOucDesc','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')"/>
	   
			</td>
			<td nowrap="" id="tdID"><message:message code="description" /></td>
			 <td id="tdID">
				<input type="text" style="width: 300px;" autocomplete="off" size="25"  
				maxlength="45"  value="<%=staffIdVb.getVisionOucDesc()!=null?staffIdVb.getVisionOucDesc():""%>" readonly="readonly" id="txtVisionOucDesc" name="visionOucDesc" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="staffId" /></td>
			<td id="tdID">
				<input maxlength="10" class=" x-form-text x-form-field" type="text"  autocomplete="off" name="staffId" style="width: 140px;text-align: left;text-transform:uppercase"
				id="txtStaffId" value="<%=pmTaskListVb.getStaffId()!=null?pmTaskListVb.getStaffId():""%>"
				onblur="fnEnterAlphaNumber(event, this);fnClearStaffId();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
				<img src="resources/themes/images/nav_screen_23.png" id="imgStaffId" class="magimg" onclick="fnStaffIdsLocal('txtStaffId','txtStaffName','txtCountry', 'txtLeBook','<message:message code='staffId' />')" />
			</td>
			<td id="tdID"><message:message code="staffName" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="staffName" style="width: 300px;text-align: left;"
				id="txtStaffName" readonly="readonly" value="<%=pmTaskListVb.getStaffName()!=null?pmTaskListVb.getStaffName():""%>">
			</td>
	
			<td id="tdID" nowrap><message:message code="roleCode" /></td>
			<td id="tdID">
				<select class='chosen-select' name="roleCode" id="lstRoleCode" style="width:210px;">
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < roleCodeArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) roleCodeArrayC.get(Ctr);
				if (staffIdVb.getRoleCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>		
		</tr>
	</table>
	<br>
	<div   style="width: 100%;">
	<table id="tabAppraiser" class="display" border=0 width="100%">
	  <thead>
	  <tr>
	  	<th style="width: 16%;" class="ui-state-default" nowrap><message:message code="stafName"/></th>
       	<th style="width: 16%;" class="ui-state-default" nowrap><message:message code="visionOUC"/></th>
		<th style="width: 16%;" class="ui-state-default" nowrap><message:message code="version"/></th>
		<th style="width: 8%;" class="ui-state-default" nowrap><message:message code="periodStart"/></th>
		<th style="width: 8%;" class="ui-state-default" nowrap><message:message code="periodEnd"/></th>
		<th style="width: 8%;" class="ui-state-default" nowrap><message:message code="assessment"/></th>
		<th style="width: 8%;" class="ui-state-default" nowrap><message:message code="status"/></th>
 	 </tr>
 	 </thead>
 	 <tbody>
	 <%if(selfAppraisalResultAC!=null){
 	 	int	 size=selfAppraisalResultAC.size();
 	 	 for(Ctr = 0; Ctr < size; Ctr++){
 	 	 pmTaskListVb = (PMTaskListVb)selfAppraisalResultAC.get(Ctr);%>
 	 	 <tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
	
		<td id="t" style="padding-left: 5px">
			<%=pmTaskListVb.getStaffName()!=null?pmTaskListVb.getStaffName():""%>
		 </td>
		 <td id="t" style="padding-left: 5px">
			<%=pmTaskListVb.getVisionOUC()!=null?pmTaskListVb.getVisionOUC():""%>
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
		<%if(pmTaskListVb.getProcessStatus() == 5){%>
			<a href="javascript:pmSelfAppraisal('<%=pmTaskListVb.getStaffId()%>','<%=pmTaskListVb.getVisionOUC()%>','<%=pmTaskListVb.getPeriodStart()%>','<%=pmTaskListVb.getPeriodEnd()%>','<%=pmTaskListVb.getVersionId()%>','<%=pmTaskListVb.getVersionName()%>','<%=pmTaskListVb.getStaffName()%>','<%=pmTaskListVb.getCounrty()%>','<%=pmTaskListVb.getLeBook()%>','<%=pmTaskListVb.getVisionOUCDesc()%>','<%=pmTaskListVb.getDefinitionId()%>','<%=Ctr %>n','<%=pmTaskListVb.getStaffDesignation()%>','<%=pmTaskListVb.getStaffDOJ()%>');"
			 style='cursor:hand;color:#4D6096;' href='#'><message:message code='appraise' /></a>
		<%}else{%>
			<a style='color:gray;'><message:message code='appraise' /></a>
		<%} %>	
		</td>
		<td id="t" style="text-align: center;">
			<%for (NumSubTabVb numSubTabVb: processStatusAC){
					if (pmTaskListVb.getProcessStatus() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		</tr>
		<%}}%>
		<%if(staffAppraisalCount<21){
		for(Ctr=0; Ctr<intDisplaySize; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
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
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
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