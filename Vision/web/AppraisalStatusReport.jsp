<%@page import="com.vision.util.CommonUtils"%>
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
<%@page import="com.vision.vb.AppraisalStatusReportVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@include file="StringUtils.jsp"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>

<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	int Ctr1=0;
  	int pageSize = 50;
  	ArrayList arrListMain  = null;
  	int intRecCount        = 0;
	Map map = null;	
  	String strVerifierName    = "";
  	String errorType = "error";
	ExceptionCode exceptionCode = null;
	AppraisalStatusReportVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList appraisalStatus= null;
	ArrayList<AppraisalStatusReportVb> statusReportAC = new ArrayList();
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new AppraisalStatusReportVb();
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			appraisalStatus = (ArrayList) list.get(0);
			vObjMain = (AppraisalStatusReportVb) list.get(1);
		}		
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
		vObjMain = (AppraisalStatusReportVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		if(exceptionCode.getErrorCode() == 16){
			strResult = "Sorry - No Records Found!";
			errorType = "info";
			/* actionType = vObjMain.getPreviousActionType(); */
		}
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (AppraisalStatusReportVb)exceptionCode.getOtherInfo();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	pageSize = intRecCount;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>

<script>
var dbStatus = '<%=vObjMain.getDbStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
<%if(arrListMain!=null && arrListMain.size()>0){%>
	actionType = 'QueryResults';
<%}else{%>
	actionType = '<%=actionType%>';
<%}%>
isAppraisalReport = true;
<%if(arrListMain != null){%>
	count = <%vObjMain.getRecordCount();%>
<%}%>
actionSeverity = 'S';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmAppraialStatusReport.txtCountry.value = updateRestCountry;
			document.frmAppraialStatusReport.txtCountry.disabled = true;
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmAppraialStatusReport.txtLeBook.value = updateRestLeBook;
			document.frmAppraialStatusReport.txtLeBook.disabled = true;
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmAppraialStatusReport.txtCountry.disabled = disableValue;
	document.frmAppraialStatusReport.txtLeBook.disabled = disableValue;	
	if(disableValue == true){
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").css('cursor','default');
	}
}
function fnClear(){
	fnSubmitForm("clearAppraisalStatusReport.html","frmAppraialStatusReport");
}
var ajx_req1;
function fnQuery(){
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		var queryString='';
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		queryString = $("#frmAppraialStatusReport").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAppraisalStatusReport.html?',
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  data: queryString,
		 	  beforeSend: function (){
           	   showProgressBar();
           }, complete: function (){
	          	hideProgressBar();
        	},
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 var el = document.createElement( 'div' );
		             el.innerHTML = output;
		             var out1 = $(el).find('#center').html();
		             
				 	 $('#center').html('');
				 	 $('#center').html(out1);
			      }
			      fnClearVisionOuc();
			      fnClearStaffId();
			      fnClearVersionId();
			      setStatusReportProfile($('#txtRecCount').val(), 'QueryResults','Y', 'Y');
	 			}
	});
	
	
		
}

function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryFinDlyHeaders.html","frmAppraialStatusReport");
}

function fnClearStaffId(){
	if(!stringHasValue(document.getElementById('txtStaffId').value)){
		document.getElementById('txtStaffIdName').value = "";	
	}
}
function fnClearVersionId(){
	if(!stringHasValue(document.getElementById('txtKpiVersionId').value)){
		document.getElementById('txtKpiVersionDescription').value = "";
		document.getElementById('txtValidityStart').value = "";
		document.getElementById('txtValidityEnd').value = "";	
	}
}
function fnReviewClose(){
 	document.frmAppraialStatusReport.chkAll.checked = false;
 	
 	if (fnAppValidToSubmit() == false){
  	 	showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", "error", '');
  		return;
	}
	var queryString='';
		queryString = $("#frmAppraialStatusReport").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'bulkApproveProcess.html?',
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  data: queryString,
		 	  beforeSend: function (){
           	   showProgressBar();
           }, complete: function (){
	          	hideProgressBar();
        	},
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 var el = document.createElement( 'div' );
		             el.innerHTML = output;
		             var out1 = $(el).find('#center').html();
		             
				 	 $('#center').html('');
				 	 $('#center').html(out1);
			      }
			      fnQuery();
			      fnClearStaffId();
			      fnClearVisionOuc();
			      setStatusReportProfile($('#txtRecCount').val(), 'QueryResults','Y', 'Y');
	 			}
	});
}

function fnAppValidToSubmit(){
	var intCount =document.frmAppraialStatusReport.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmAppraialStatusReport.elements[intLoop].checked == true &&
			document.frmAppraialStatusReport.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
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
	fnQueryString1('txtValidityStart','txtValidityEnd','txtKpiVersionId','txtKpiVersionDescription', "<message:message code='country'/>", "<message:message code='leBook'/>", "<message:message code='kpiVersionId'/>","<message:message code='description'/>", title, query, 6);
}

function fnQueryString1(targetField1, targetField2, targetField3, targetFieldDesc, header1, header2, header3, header4, title, query, numberOfCol){
	
	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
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
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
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
    	 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	    	}
		}
	  });
}
function displayDetails(varStaffId, varCountry, varLeBook, varVersionId,varDefinitionId,highid,varMaker,varAppraisalStatus){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#4D6096');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','white');
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'staffId='+varStaffId;
	queryString=queryString+'&country='+varCountry;
	queryString=queryString+'&leBook='+varLeBook;
	queryString=queryString+'&kpiVersionId='+varVersionId;
	queryString=queryString+'&definitionId='+varDefinitionId;
	queryString=queryString+'&maker='+varMaker;
	queryString=queryString+'&appraisalStatus='+varAppraisalStatus;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
 	
		if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'workFlowReview.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	   beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
         		    showProgressBar();
      	      },complete: function (){
		          	hideProgressBar();
		          	if(!document.getElementById('commonOverlay'))
		        		$('body').append('<div id="commonOverlay"></div>');
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';
					var cenH=$('#center').parent().height();
					var tabH=220;
					var tabH1=0;
					var divH=0;
					
					if($('#tableID').length>0){
						tabH=$('#tableID').height();
					}
					if($('.slidingDiv > table:last').length>0){
						tabH1=$('.slidingDiv > table:last').height();
					}
					if($('.slidingDiv > div:last').length>0){
						divH=$('.slidingDiv > table:last').height();
					}
					var dataH=cenH - (tabH);
				$('.white_overlaycontent').css('max-width','99%');
				$('.white_overlaycontent').css('top','');
				$('.white_overlaycontent').removeClass("top");
				buildScheduleDetailsDataT= $('#frmWorkFlowView > .slidingDiv > #gridtableID').dataTable( {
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
				                  { width: "14%" },
				                  { width: "8%" },
				                  { width: "8%" },
				                  { width: "8%" },
				                  { width: "8%" }
				              ]
					     });
	  		 },		
     	  		success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontent').html(output);
			      }else{
		    	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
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
	fnQueryString(txtStaffId, '', txtName, "<message:message code='reportingLine'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnClearVisionOuc(){
	if(!stringHasValue(document.getElementById('txtVisionOUC').value)){
		document.getElementById('txtVisionOUCDesc').value = "";	
	}
}
function navPage(d){
	var index = parseInt(document.getElementById("txtMainPageCurrentPage").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);
}
function refreshDataProvider1(start){
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	var queryString='';
		queryString = $("#frmAppraialStatusReport").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAppraisalStatusReport.html?',
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  data: queryString,
		 	beforeSend: function (){
           	   showProgressBar();
           }, complete: function (){
	          	hideProgressBar();
        	},
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 var el = document.createElement( 'div' );
		             el.innerHTML = output;
		             var out1 = $(el).find('#center').html();
		             
				 	 $('#center').html('');
				 	 $('#center').html(out1);
			      }
			      setStatusReportProfile($('#txtRecCount').val(), 'QueryResults','Y', 'Y');
	 			}
	});
}
function fnSelectallLocal(ctrlName){
	 var intCount =document.frmAppraialStatusReport.elements.length;
	 for(var intLoop = 0; intLoop < intCount; intLoop++){
	  if (document.frmAppraialStatusReport.elements[intLoop].disabled == false)
	   document.frmAppraialStatusReport.elements[intLoop].checked = document.getElementById(ctrlName).checked;
	 }
		 $("table.display > tbody > tr").removeAttr('style');
		 $("table.display > tbody > tr td a").css('color','#000');
	
     $('table.display > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
     });
}
$(document).ready(function(){
	 var cenH=$('#center').parent().height();
	 var tabH=160;
	 var mvH=50;
	 var pagH=50;
     	var dataH=cenH - (tabH + pagH + mvH);

    <% if(!"Clear".equalsIgnoreCase(actionType)){%>
    	var dataH=cenH - (tabH + pagH + mvH);
	<%}else{%>
		var dataH=cenH - (tabH + mvH + 10);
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
	                  { width: "10%" },
	                  { width: "18%" },
	                  { width: "8%" },
	                  { width: "18%" },
	                  { width: "18%" },
	                  { width: "12%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "14%" }
	              ]
	      });

		  $(window).resize( function () {
		   table.fnAdjustColumnSizing(false);
		   var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
		  });
});
</script>

<form  action="post" name="frmAppraialStatusReport" id="frmAppraialStatusReport">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" name="currentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
<input type="hidden" name="totalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
<input type="hidden" id="txtRecodCount" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" id="txtRecCount" name="txtRecCount" value="<%=vObjMain.getRecordCount()%>"/>
<input type= "hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
<input type="hidden" name="isPagination" id="isPagination" value="false"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
<input type="hidden" name="internalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1" style="padding: 10px 10px 0 !important;">
<tbody>
	<tr>
		<td nowrap><message:message code="country" /></td>
		 <td>
			<input type="text" style="width: 160px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=vObjMain.getCountry()!=null?vObjMain.getCountry():""%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap><message:message code="leBook" /></td>
		 <td>
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=vObjMain.getLeBook()!=null?vObjMain.getLeBook():""%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
		<td nowrap><message:message code="appraisalStatus" /></td>
		<td>
	       <select class='chosen-select' name="appraisalStatus" id="lstAppraisalStatus" style="width:168px;">
	       <option name="appraisalStatus" value="-1"><message:message code="select" /></option>
	       <% for (Ctr1 = 0; Ctr1 < appraisalStatus.size(); Ctr1++){
				vObjNumTab = (NumSubTabVb) appraisalStatus.get(Ctr1);
				if (vObjMain.getAppraisalStatus()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	
	<tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="VisionOuc" style="width: 160px;text-transform: uppercase" 
			maxlength="20" id="txtVisionOUC" value="<%=vObjMain.getVisionOuc()!=null?vObjMain.getVisionOuc():""%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearVisionOuc()">
			<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnVisionOuc('txtVisionOUC','txtVisionOUCDesc','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;" autocomplete="off" size="25"  
			maxlength="45"  value="<%=vObjMain.getVisionOucDesc()!=null?vObjMain.getVisionOucDesc():""%>" readonly="readonly" id="txtVisionOUCDesc" name="visionOUCDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="versionId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 160px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false, false);fnClearVersionId();"
			maxlength="10" value="<%=vObjMain.getKpiVersionId()!=null?vObjMain.getKpiVersionId():""%>" id="txtKpiVersionId" name="kpiVersionId" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnVersionId(txtKpiVersionId, txtKpiVersionDescription, txtValidityStart, txtValidityEnd, txtCountry, txtLeBook,'KPI Version Id')" />

		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>             
		 <td id="tdID">
			<input type="text" style="width: 300px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getKpiVersionDescription()!=null?vObjMain.getKpiVersionDescription():""%>" readonly="readonly" id="txtKpiVersionDescription" name="kpiVersionDescription" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="assesmentPeriodFrom" /></td>             
		 <td id="tdID">
			<input type="text" style="width: 160px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getValidityStart()!=null?vObjMain.getValidityStart():""%>" readonly="readonly" id="txtValidityStart" name="validityStart" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="To" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getValidityEnd()!=null?vObjMain.getValidityEnd():""%>" readonly="readonly" id="txtValidityEnd" name="validityEnd" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>		
		<td  id="tdID"><message:message code="staffId" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" value="<%=vObjMain.getStaffId()!=null?vObjMain.getStaffId():""%>" type="text" 
			id="txtStaffId" maxlength="15" onblur="fnEnterAlphaNumber(event, this);fnClearStaffId();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			autocomplete="off" name="staffId" style="width: 160px;text-transform: uppercase;">
			<img src="images/nav_screen_23.png" style="cursor: pointer;" class="magimg" onclick="fnStaffIdsLocal('txtStaffId','txtStaffIdName','','','<message:message code='staffId' />')"/>
		</td>
		<td id="tdID"><message:message code="staffName" /></td>
		<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text" value="<%=vObjMain.getStaffIdName()!=null?vObjMain.getStaffIdName():""%>" 
			autocomplete="off" name="staffIdName" id="txtStaffIdName" style="width: 300px;" readonly="readonly">
		</td>
	</tr>
</tbody>
</table>
 <table class="display" id="gridtableID">
<thead>
    <tr>
		<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectallLocal('chkAll')"/></th>
		<th style="width:8%" class="ui-state-default"id="tdDate" style="border-right:1px"nowrap><message:message code="staffId"/></th>
		<th style="width:18%" class="ui-state-default"nowrap><message:message code="stafName"/></th>
		<th style="width:7%" class="ui-state-default"nowrap><message:message code="doj"/></th>
		
		<th style="width:19%" class="ui-state-default"id="tdDate" style="border-right:1px"nowrap><message:message code="designation"/></th>
		<th style="width:19%" class="ui-state-default"nowrap><message:message code="oucDescription"/></th>
		<th style="width:12%" class="ui-state-default"nowrap><message:message code="status"/></th>
		
		<th style="width:8%" class="ui-state-default"id="tdDate" style="border-right:1px"nowrap><message:message code="pendingWith"/></th>
		<th style="width:7%" class="ui-state-default"nowrap><message:message code="finalScore"/></th>
		<th style="width:10%" class="ui-state-default"nowrap><message:message code="workFlow"/></th>
		      
   </tr>
</thead>

<tbody>
	        
	  <% if (intRecCount > 0){
		for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
				
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (AppraisalStatusReportVb) arrListMain.get(Ctr);%>
		<td align="center" id="ch">
			<input onClick="fnEachselectall('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>" <%if (vObjMain.getAppraisalStatus() != 5) {%> disabled="true" <%}%> >
		</td>
		<td id="t">
			<a style="padding-left:4px" id="txtStaffId"><%=(vObjMain.getStaffId())%></a>
		</td>
		<td id="t">
			<a id="aID"><%=(vObjMain.getStaffIdName()!=null?vObjMain.getStaffIdName():"")%></a>
		</td>
		<td id="t">
			<a id="aID"><%=(vObjMain.getDoj()!=null?vObjMain.getDoj():"")%></a>
		</td>
		<td id="t">
			<a id="aID"><%=(vObjMain.getDesignation()!=null?vObjMain.getDesignation():"")%></a>
		</td>
		<td id="t">
			<a id="aID"><%=(vObjMain.getVisionOucDesc()!=null?vObjMain.getVisionOucDesc():"")%></a>
		</td>
		<td id="t">
			<%if (vObjMain.getAppraisalStatus() == 0){%>
			<a  id="aID">New</a>
			<%}else if (vObjMain.getAppraisalStatus() == 1){%>
			<a id="aID">Review Pending</a>
			<%}else if (vObjMain.getAppraisalStatus() == 2){%>
			<a id="aID">KPI Rejected</a>
			<%}else if (vObjMain.getAppraisalStatus() == 3){%>
			<a id="aID">Not Started</a>
			<%}else if (vObjMain.getAppraisalStatus() == 4){%>
			<a id="aID">In Progress</a>
			<%}else if (vObjMain.getAppraisalStatus() == 5){%>
			<a id="aID">Completed</a>
			<%}else if (vObjMain.getAppraisalStatus() == 6){%>
			<a id="aID">Review & Closed</a>
			<%}%>
			<input type="hidden" name="txtCountry<%=Ctr%>" value="<%=vObjMain.getCountry()%>">
			<input type="hidden" name="txtLeBook<%=Ctr%>" value="<%=vObjMain.getLeBook()%>">
			<input type="hidden" name="txtStaffId<%=Ctr%>" value="<%=vObjMain.getStaffId()%>">
			<input type="hidden" name="txtStaffIdName<%=Ctr%>" value="<%=vObjMain.getStaffIdName()%>">
			<input type="hidden" name="txtDoj<%=Ctr%>" value="<%=vObjMain.getDoj()%>">
			<input type="hidden" name="txtVisionOucDesc<%=Ctr%>" value="<%=vObjMain.getVisionOucDesc()%>">
			<input type="hidden" name="txtDesignation<%=Ctr%>" value="<%=vObjMain.getDesignation()%>">
			<input type="hidden" name="txtKpiVersionId<%=Ctr%>" value="<%=vObjMain.getKpiVersionId()%>">
			<input type="hidden" name="txtDefinitionId<%=Ctr%>" value="<%=vObjMain.getDefinitionId()%>">
			<input type="hidden" name="txtAppraisalStatus<%=Ctr%>" value="<%=vObjMain.getAppraisalStatus()%>">		
		</td>
		<td id="t"  style="text-align: right;">
			<a id="aID"><%=(vObjMain.getPendingWith())%></a>
		</td>
		<td id="t" style="text-align: right;">
			<a id="aID"><%=((vObjMain.getFinalScore()!=null)?vObjMain.getFinalScore():"")%></a>
		</td>
		<td id="t" style="text-align: center;">
			<a href="javascript:displayDetails('<%=vObjMain.getStaffId()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getKpiVersionId()%>','<%=vObjMain.getDefinitionId()%>','<%=Ctr %>n','<%=vObjMain.getMaker()%>','<%=vObjMain.getAppraisalStatus() %>');"  
			style='cursor:hand;color:#4D6096;' href='#'><message:message code='view' /></a>
		</td>		
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<%if(!"Clear".equalsIgnoreCase(actionType)){%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=10 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
		<%}%>
	<%}%>

	<!-- For Grid -->
	<%if(intRecCount<21){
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
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %>
	</tbody>
	</table> 
<% if (intRecCount > 0){%>
	<hr id="hrcol">
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}%><%if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>


<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "<%=errorType%>", '');			
			</script>	
	<%}else if("Z".equalsIgnoreCase(strSeverity) && actionType != "QueryResults"){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmAppraialStatusReport.elements.length;
				for (i=0;i<limit;i++) {
					document.frmAppraialStatusReport.elements[i].disabled = true;
				}
			</script>
	<%}}%>

	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
	});
	fnUpdateRestrication();
	document.getElementById('idPreviousActionType').value = actionType;
	</script>
	
</form>
<style> 
   .centerheading {
	   background-color:#CCC; 
	   text-align: center;
    }    
</style>
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="performanceAppraisalRating" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="width: 99%;z-index:29;border:3px solid #34549A !important;left: 2%;top:3%;margin:auto !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
	
<div id="lightcontent" class="white_overlaycontent" style="width: 99%;z-index: 27 !important;height: auto;border:3px solid #34549A !important;z-index:23">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="workFlowView" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent" style="background-color: #000;opacity: 0.2;position: absolute;"></div>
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
<style>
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
    hideProgressBar();
</script>