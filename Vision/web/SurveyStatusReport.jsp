<%@page import="com.vision.util.CommonUtils"%>
<%@page import="org.apache.activemq.kaha.MapContainer"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="java.util.Map"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.SurveyStatusReportWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.SurveyStatusReportVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>

<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	ArrayList arrListMain  = null;
  	int intRecCount        = 0;
  	int pageSize = 50;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	SurveyStatusReportVb surveyStatusReportVb = null;
	ArrayList processStatusC= null;
	ArrayList<NumSubTabVb> processStatusCmp = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if("Clear".equalsIgnoreCase(actionType)){
		surveyStatusReportVb = new SurveyStatusReportVb();
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			processStatusC = (ArrayList) list.get(0);
			processStatusCmp = (ArrayList) list.get(0);
			//surveyStatusReportVb = (SurveyStatusReportVb) list.get(1);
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
		surveyStatusReportVb = (SurveyStatusReportVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}

	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		surveyStatusReportVb = (SurveyStatusReportVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain != null){
			 intRecCount = arrListMain.size();	
		}
		//finDlyAuditAC = (ArrayList)surveyStatusReportVb.getFinDlyAudit();
		//map = (HashMap)exceptionCode.getResponse();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = CommonUtils.getResourceManger().getString("sorryNoRecordsFound");
		}
	}
	int intDisplaySize     = 50;
	String popup  ="";
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	pageSize = intRecCount;
	long totalRows = surveyStatusReportVb.getTotalRows();
	int index = (surveyStatusReportVb.getInternalStatus()==0 ? 1: surveyStatusReportVb.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > surveyStatusReportVb.getTotalRows() ? surveyStatusReportVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ surveyStatusReportVb.getTotalRows();
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=surveyStatusReportVb.getDbStatus()%>';
screenVerificationReqd = '<%=surveyStatusReportVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isReadOnlyScreen = true;
actionSeverity = 'S';
recordMaker = '<%=surveyStatusReportVb.getMaker()%>';
recordIndicator = '<%=surveyStatusReportVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmSurveyStatusReport.txtCountry.value = updateRestCountry;
			document.frmSurveyStatusReport.txtCountry.disabled = true;
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmSurveyStatusReport.txtLeBook.value = updateRestLeBook;
			document.frmSurveyStatusReport.txtLeBook.disabled = true;
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearSurveyStatusReport.html","frmSurveyStatusReport");
}
var ajx_req1;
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
		queryString = $("#frmSurveyStatusReport").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupSurveyStatusReport.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	   beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
         		    showProgressBar();
     	      },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
    	      },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("querySurveyStatusReport.html","frmSurveyStatusReport");
}
function fnDefinitionId(txtDefinitionId, txtDefinitionDescription,txtValidityStart, txtValidityEnd,txtCountry, txtLeBook,title){
	
	var leBook = document.getElementById('txtLeBook').value;
	var country = document.getElementById('txtCountry').value;
	var oldVersionId = document.getElementById('txtDefinitionId').value;
	var query = "SELECT DEFINITION_ID, TITLE,To_Char(ASSESSMENT_START, 'DD-MM-YYYY') START_DATE, To_Char(ASSESSMENT_END, 'DD-MM-YYYY') END_DATE,COUNTRY, LE_BOOK FROM SURVEY_DEFINITIONS WHERE SURVEY_DEFINITION_STATUS = 0";

	if(leBook != null && stringHasValue(leBook)){
		query =  query+"  AND LE_BOOK = ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- ";
	}
	if(oldVersionId != null && stringHasValue(oldVersionId)){
		query =  query+" AND DEFINITION_ID LIKE ___"+oldVersionId+"---! ";
	}
 
	query = query + " ORDER BY DEFINITION_ID";
	  fnQueryString1('txtValidityStart','txtValidityEnd','txtDefinitionId','txtDefinitionDescription', "<message:message code='country'/>", "<message:message code='leBook'/>", "<message:message code='definitionId'/>","<message:message code='description'/>", title, query, 6);
}

function fnQueryString1(targetField1, targetField2, targetField3, targetField4, header1, header2, header3, header4, title, query, numberOfCol){
	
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
	queryString=queryString+'&targetFieldDesc='+targetField4;

	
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
    $('#lightcontentreview').removeAttr('style');
    $('#lightcontentreview').css('display','block');
    $('#lightcontentreview').css('cursor','move');
    $('#lightcontentreview').css('z-index','1002');
    var w=$('#center').parent().width();
	 var aw=(w-586)/2;
	 $('.white_overlaycontentreview').css('left',aw);
	 $('.white_overlaycontentreview').css('right',aw);
	if(ajx_req1){
		ajx_req1.abort();
	}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow1.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		beforeSend: function (){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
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

var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		document.frmSurveyStatusReport.action="querySurveyStatusReport.html";
		document.frmSurveyStatusReport.method="POST";
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		document.frmSurveyStatusReport.submit();	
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
function displayDetailsRating(varLeBook,varCountry,varStaffId,varStaffName, varDefinitionId,varDesignation,varDoj,varDefDesc,highid){
	showProgressBar();
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#4D6096');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','white');
	}
	var queryString='';
	queryString=queryString+'country='+varCountry;
	queryString=queryString+'&leBook='+varLeBook;
	queryString=queryString+'&staffId='+varStaffId;
	queryString=queryString+'&definitionId='+varDefinitionId;
	queryString=queryString+'&staffIdName='+varStaffName;
	queryString=queryString+'&designation='+varDesignation;
	queryString=queryString+'&doj='+varDoj;
	queryString=queryString+'&definitionDesc='+varDefDesc;
	document.getElementById('lightcontent').style.display='none';
 	document.getElementById('fadecontent').style.display='none';
 	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'detailPopupRating.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontentSelection').style.display='none';
 					document.getElementById('fadecontentSelection').style.display='none';	
         		    showProgressBar();
     	      },complete: function (){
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
						"overflow-x":"hidden",
				        "columns": [
				              { width: "12%" },
				              { width: "2%" },
				              { width: "5%" },
				              { width: "20%" },
				              { width: "7%" },
				              { width: "7%" }
				              ]
					});
					 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
					 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
     	      },success: function(output) {
			 	 if(output!="" && output!="0"){
			 		$('#lightcontentSelection').html(output);
			 		hideProgressBar();
			      }else{
			 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			 		hideProgressBar();
			      }
	 			}
		  });
}
function fnClearVisionOuc(){
	if($('#txtVisionOUC').val() == ""){
		$('#txtVisionOUCDesc').val("");
	}
}
function fnClearDefId(){
	if($('#txtDefinitionId').val() == ""){
		$('#txtDefinitionDescription').val("");
		$('#txtValidityStart').val("");
		$('#txtValidityEnd').val("");
	}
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
	document.frmSurveyStatusReport.action="queryPopupSurveyStatusReport.html";
	document.frmSurveyStatusReport.submit();
}
$(document).ready(function(){
	 var cenH=$('#center').parent().height();
	 var tabH=160;
	 var mvH=50;
	 var pagH=30;
     	var dataH=cenH - (tabH + pagH + mvH);

    <% if(!"Clear".equalsIgnoreCase(actionType)){%>
    	var dataH=cenH - (tabH + pagH + mvH);
	<%}else{%>
		var dataH=cenH - (tabH + 50);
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
	                  { width: "7%" },
	                  { width: "19%" },
	                  { width: "6%" },
	                  { width: "18%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" }
	              ]
	      });

		  $(window).resize( function () {
		   table.fnAdjustColumnSizing(false);
		   var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
		  });
	});
</script>
<form  action="post" name="frmSurveyStatusReport" id="frmSurveyStatusReport">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" name="currentPage" id="txtMainPageCurrentPage" value="<%=surveyStatusReportVb.getCurrentPage() %>"/>
<input type="hidden" name="totalRows" id="txtMainPageTotalRows" value="<%=surveyStatusReportVb.getTotalRows() %>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type= "hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
<input type="hidden" name="isPagination" id="isPagination" value="false"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
<input type="hidden" name="internalStatus" id="txtMainPageInternalStatus" value="<%=surveyStatusReportVb.getInternalStatus() %>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="95%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap ><message:message code="country" /></td>
		 <td >
			<input type="text" style="width: 150px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=surveyStatusReportVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap ><message:message code="leBook" /></td>
		 <td >
			<input type="text" style="width: 255px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=surveyStatusReportVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	
	 <tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOUC" style="width: 150px;text-transform: uppercase"" 
			maxlength="10" id="txtVisionOUC" value="<%=surveyStatusReportVb.getVisionOuc()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearVisionOuc()">
			<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnVisionOuc('txtVisionOUC','txtVisionOUCDesc','txtCountry','txtLeBook','<message:message code='visionOUC'/>')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 255px;" autocomplete="off" size="25"  
			maxlength="45"  value="<%=surveyStatusReportVb.getVisionOucDesc()%>" readonly="readonly" id="txtVisionOUCDesc" name="visionOUCDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="definitionId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 150px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" onblur="fnClearDefId();"
			maxlength="10" value="<%=surveyStatusReportVb.getDefinitionId()%>" id="txtDefinitionId" name="definitionId" class=" x-form-text x-form-field">
			<img src="images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnDefinitionId('txtDefinitionId', 'txtDefinitionDescription', 'txtValidityStart', 'txtValidityEnd', 'txtCountry', 'txtLeBook','KPI Definition Id')" />

		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>             
		 <td id="tdID">
			<input type="text" style="width: 255px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=surveyStatusReportVb.getDefinitionDesc()%>" readonly="readonly" id="txtDefinitionDescription" name="definitionDesc" class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" nowrap><message:message code="processStatus" /></td>
		<td id="tdID">
				<select class='chosen-select'  name="processStatus" id="lstprocessStatus" style="width:158px;">
				<option name="processStatusStatus" value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < processStatusC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) processStatusC.get(Ctr);
					if (surveyStatusReportVb.getProcessStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="assessmentStart" /></td>             
		 <td id="tdID">
			<input type="text" style="width: 150px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=surveyStatusReportVb.getValidityStart()%>" readonly="readonly" id="txtValidityStart" name="validityStart" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="assessmentEnd" /></td>
		 <td id="tdID">
			<input type="text" style="width: 255px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="45" value="<%=surveyStatusReportVb.getValidityEnd()%>" readonly="readonly" id="txtValidityEnd" name="validityEnd" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="finalScore" /></td>
		 <td id="tdID">
			<input type="text" style="width: 150px;text-align: right;font-weight: bold !important" autocomplete="off" size="25" 
			maxlength="45" value="<%=surveyStatusReportVb.getOverAllScore()!=null?surveyStatusReportVb.getOverAllScore():""%>" readonly="readonly" id="txtFinalScore" name="finalScore" class=" x-form-text x-form-field">
		&nbsp;<span>%</span>
		</td>
	</tr>
	
</tbody>
</table>
 <table class="display" id="gridtableID">
<thead>
    <tr>
		<th style="width:7%" class="ui-state-default" nowrap><message:message code="staffId"/></th>
		<th style="width:19%" class="ui-state-default" nowrap><message:message code="stafName" /></th>
		<th style="width:6%" class="ui-state-default" nowrap><message:message code="doj" /></th>
		<th style="width:18%" class="ui-state-default" nowrap><message:message code="designation" /></th>
		<th style="width:8%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		<th style="width:8%" class="ui-state-default" nowrap><message:message code="finalScore" /></th>
		<th style="width:8%" class="ui-state-default" nowrap><message:message code="ratingDetail" /></th>
   </tr>
</thead>

<tbody>
<%if(intRecCount > 0){
	for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%surveyStatusReportVb = (SurveyStatusReportVb) arrListMain.get(Ctr);%>
	    	   <td id="t" nowrap="nowrap" style="padding-left: 4px;"><%=surveyStatusReportVb.getStaffId() %></td>
	    	   <td id="t" nowrap="nowrap" style="padding-left: 4px;"><%=surveyStatusReportVb.getStaffIdName()%></td>	
	    	   <td id="t" nowrap="nowrap" style="padding-left: 4px;"><%=surveyStatusReportVb.getDoj()%></td>
	    	   <td id="t" nowrap="nowrap" style="padding-left: 4px;"><%=surveyStatusReportVb.getDesignation()!=null?surveyStatusReportVb.getDesignation():""%></td>
	    	   <td id="t" nowrap="nowrap" style="padding-left: 4px;">
	    	   <%for (NumSubTabVb numSubTabVb: processStatusCmp){
				if (surveyStatusReportVb.getAssignmentStatus() == numSubTabVb.getNumSubTab()){
				%><%=numSubTabVb.getDescription().trim()%>
				<%}}%>
				</td>
	    	   
	    	   
	    	   <td id="t" nowrap="nowrap" align="right" style="padding-right: 4px;"><%=surveyStatusReportVb.getFinalScore()!=null?surveyStatusReportVb.getFinalScore():""%></td>	
		<td id="t" style="text-align: center;">
			<a href="javascript:displayDetailsRating('<%=surveyStatusReportVb.getLeBook()%>','<%=surveyStatusReportVb.getCountry()%>','<%=surveyStatusReportVb.getStaffId()%>', '<%=surveyStatusReportVb.getStaffIdName()%>','<%=surveyStatusReportVb.getDefinitionId()%>','<%=surveyStatusReportVb.getDesignation()%>','<%=surveyStatusReportVb.getDoj()%>','<%=surveyStatusReportVb.getDefinitionDesc()%>','<%=Ctr %>n');"  
			style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>
		</td>
		    <% } %>
		  </tr>
		  <%}else{
			Ctr = Ctr+2;
		%>
		<%if(!"Clear".equalsIgnoreCase(actionType)){%>
		<%-- <tr style="height: 22px !important">
			<td width="100%" colspan=7 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr> --%>
		<%}%>
	<%}%>

	<!-- For Grid -->
	<%if(intRecCount<51){
		for(; Ctr<intDisplaySize; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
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
    		<img id = "imgprevious" onclick="navPageMain(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageMain(1);" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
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
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=surveyStatusReportVb.getPreviousActionType()%>';
			$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<%=strResult%>",
				    type:"error"
				});
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmSurveyStatusReport.elements.length;
				for (i=0;i<limit;i++) {
					document.frmSurveyStatusReport.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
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
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="finDlyHeadersQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="z-index:27;border:3px solid #34549A !important;left: 2%;top:3%;width:95% !important;margin:auto !important;">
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
<div id="Popupdiv"></div>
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
#lightcontentSelection{
   background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 0%;
    z-index: 25;
    left:5%;
    /* border-right:6px solid #005a89;
    border-left:6px solid #005a89;
    border-bottom:6px solid #005a89;
	border-top:none; */
}
.x-tab-panel{
	width:100% !important;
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
    hideProgressBar();
</script>