<%@page import="com.vision.wb.PMTaskListWb"%>
<%@page import="org.apache.activemq.kaha.MapContainer"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="java.util.Map"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.SurveyStatusReportWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.StaffIdVb"%>
<%@page import="com.vision.vb.PMTaskListVb"%>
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
  	ArrayList arrListMain  = null;
  	int intRecCount        = 0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	StaffIdVb staffIdVb = null;
	PMTaskListVb pmTaskListVb = null;
	ArrayList processStatusC= null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if("Clear".equalsIgnoreCase(actionType)){
		staffIdVb = new StaffIdVb();
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			processStatusC = (ArrayList) list.get(0);
			staffIdVb = (StaffIdVb) list.get(1);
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
		actionType = exceptionCode.getActionType();
	}
	

	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		staffIdVb = (StaffIdVb)exceptionCode.getOtherInfo();
		pmTaskListVb = (PMTaskListVb)exceptionCode.getResponse();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain != null){
			 intRecCount = arrListMain.size();	
		}
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	int intDisplaySize     = 20;
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=staffIdVb.getDbStatus()%>';
screenVerificationReqd = '<%=staffIdVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isReadOnlyScreen = true;
actionSeverity = 'S';
recordMaker = '<%=staffIdVb.getMaker()%>';
recordIndicator = '<%=staffIdVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmSurveyTaskList.txtCountry.value = updateRestCountry;
			document.frmSurveyTaskList.txtCountry.disabled = true;
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmSurveyTaskList.txtLeBook.value = updateRestLeBook;
			document.frmSurveyTaskList.txtLeBook.disabled = true;
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmSurveyTaskList.txtCountry.disabled = disableValue;
	document.frmSurveyTaskList.txtLeBook.disabled = disableValue;	
	if(disableValue == true){
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").css('cursor','default');
	}
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearSurveyTaskList.html","frmSurveyTaskList");
}
var ajx_req1;
function fnQuery(){
	fnSubmitForm("queryPopupSurveyTaskList.html","frmSurveyTaskList");
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("querySurveyStatusReport.html","frmSurveyTaskList");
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
	queryString=queryString+'&targetField4='+targetField4;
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
function displayDetailsRating(varLeBook,varCountry,varStaffId, varDefinitionId,varStaffName,varMaker,varDesgn,highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#4D6096');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','white');
	}
	var queryString='';
	queryString=queryString+'counrty='+varCountry;
	queryString=queryString+'&leBook='+varLeBook;
	queryString=queryString+'&staffId='+varStaffId;
	queryString=queryString+'&definitionId='+varDefinitionId;
	queryString=queryString+'&staffName='+varStaffName;
	queryString=queryString+'&maker='+varMaker;
	queryString=queryString+'&designation='+varDesgn;
	
	document.getElementById('lightcontent').style.display='none';
 	document.getElementById('fadecontent').style.display='none';
	if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
		      url: 'queryPopupAssessment.html?',
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  data : queryString,
		 	  beforeSend: function (){
         		 showProgressBar();
         		document.getElementById('lightcontentSelection').style.display='none';
        		document.getElementById('fadecontentSelection').style.display='none';
      	  	  }, complete: function (){
		          	hideProgressBar();
		          	$('#lightcontentSelection >.wowwindow-controlbar > .wowwindow-title').html(varDesgn);
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';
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
				 }else{
			 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnClickYes(){
	 var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){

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
    }
		var queryString='';
		queryString = $("#frmSurveyTaskList").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		 $('.slidingDiv').html('<img class="ajax-loader" src="images/loading.png"/>');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupSurveyStatusReport.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  async:false,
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
	
	var dataH=cenH - (tabH + pagH + mvH + disTabH + 10); 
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
	                  { width: "10%" },
	                  { width: "27%" },
	                  { width: "18%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "10%" }
	              ]
	      });

		  $(window).resize( function () {
		   table.fnAdjustColumnSizing(false);
		   var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
		  });
	});
</script>
<form  action="post" name="frmSurveyTaskList" id="frmSurveyTaskList">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=staffIdVb.getCurrentPage() %>"/>
<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=staffIdVb.getTotalRows() %>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type= "hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
<input type="hidden" name="isPagination" id="isPagination" value="false"/>
<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=staffIdVb.getInternalStatus() %>"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="95%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td style="white-space:nowrap;"><message:message code="country" /></td>
		 <td style="white-space:nowrap;">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=staffIdVb.getCountry()%>" id="txtCountry" name="counrty" class=" x-form-text x-form-field">
		</td>
		<td style="white-space:nowrap;"><message:message code="leBook" /></td>
		 <td style="white-space:nowrap;">
			<input type="text" style="width: 370px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=staffIdVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
		</td>
	</tr>
	 <tr>
		<td id="tdID" style="white-space:nowrap;"><message:message code="staffId" /></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="10" value="<%=staffIdVb.getStaffId()%>" id="txtStaffId" name="appraiserId" class=" x-form-text x-form-field">
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="stafName" /></td>             
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 370px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=staffIdVb.getStaffName()%>" readonly="readonly" id="txtStafName" name="staffName" class=" x-form-text x-form-field">
		</td>
	</tr>
	 <tr>	
		<td id="tdID" style="white-space:nowrap;"><message:message code="visionOUC" /></td>
		<td id="tdID" style="white-space:nowrap;">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOUC" style="width: 180px;text-transform: uppercase"" 
			maxlength="10" id="txtVisionOUC" value="<%=staffIdVb.getVisionOuc()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearVisionOuc()">
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="description" /></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 370px;" autocomplete="off" size="25"  
			maxlength="45"  value="<%=staffIdVb.getVisionOucDesc()%>" readonly="readonly" id="txtVisionOUCDesc" name="visionOUCDesc" class=" x-form-text x-form-field">
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="status" /></td>
		<td id="tdID" style="white-space:nowrap;">
				<select class='chosen-select' name="processStatus" id="lstprocessStatus" style="width:188px;">
				<option name="processStatusStatus" value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < processStatusC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) processStatusC.get(Ctr);
					if (staffIdVb.getStfStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr><td id="tdID"/>
	</tr>
</tbody>
</table>
<table class="display" id="gridtableID">
<thead>
<tr>
		<th style="width:10%" class="ui-state-default"id="tdDate" style="border-right:1px"nowrap><message:message code="definition"/></th>
		<th style="width:27%" class="ui-state-default"nowrap><message:message code="title"/></th>
		<th style="width:18%" class="ui-state-default"nowrap><message:message code="visionOUC"/></th>
		<th style="width:8%" class="ui-state-default"id="tdDate" style="border-right:1px"nowrap><message:message code="periodStart"/></th>
		<th style="width:8%" class="ui-state-default"nowrap><message:message code="periodEnd"/></th>
		<th style="width:8%" class="ui-state-default"nowrap><message:message code="assessment"/></th>
		<th style="width:12%" class="ui-state-default"id="tdDate" style="border-right:1px"nowrap><message:message code="status"/></th>
   </tr>
</thead>
<tbody>
<%if(intRecCount > 0){
	for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%pmTaskListVb = (PMTaskListVb) arrListMain.get(Ctr);%>
	    	   <td id="t" style="padding-left:4px" nowrap="nowrap" ><%=pmTaskListVb.getDefinitionId() %></td>
	    	   <td id="t" style="padding-left:4px" nowrap="nowrap" ><%=pmTaskListVb.getDesignation()%></td>	
	    	   <td id="t" style="padding-left:4px" nowrap="nowrap" ><%=pmTaskListVb.getVisionOUCDesc()%></td>
	    	   <td id="t" style="padding-left:4px" nowrap="nowrap" ><%=pmTaskListVb.getPeriodStart() %></td>
	    	   <td id="t" style="padding-left:4px" nowrap="nowrap" ><%=pmTaskListVb.getPeriodEnd()%></td>
			    <td id="t" style="text-align: center;">
			    <%if(pmTaskListVb.getAssessmentStatus() == 1 || pmTaskListVb.getAssessmentStatus() == 2 || pmTaskListVb.getAssessmentStatus() == 5){%>
					<a href="javascript:displayDetailsRating('<%=staffIdVb.getLeBook()%>','<%=staffIdVb.getCountry()%>','<%=staffIdVb.getStaffId()%>','<%=pmTaskListVb.getDefinitionId()%>','<%=pmTaskListVb.getStaffName()%>', '<%=pmTaskListVb.getMaker()%>','<%=pmTaskListVb.getDesignation()%>', '<%=Ctr %>n');"  
					style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='appraise' /></a>
					<%}else{%>
				<a	style='color: gray;'><message:message	code='appraise' /></a>
					<%}%>
				</td>
					   
	    	   <td id="t">
			<%if (pmTaskListVb.getAssessmentStatus() == 1){%>
			<a  id="aID">Not Started</a>
			<%}else if (pmTaskListVb.getAssessmentStatus() == 2){%>
			<a id="aID">In Progress</a>
			<%}else if (pmTaskListVb.getAssessmentStatus() == 3){%>
			<a id="aID">Completed</a>
			<%}%>
			</td>
		    <% } %>
		  </tr>
		  <%}else{
			Ctr = Ctr+2;
		%>
		<%if(!"Clear".equalsIgnoreCase(actionType)){%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=7 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
		<%}%>
	<%}%>

	<!-- For Grid -->
	<%if(intRecCount<40){
		for(; Ctr<25; Ctr++){%>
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
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #34549A !important;left: 2%;top:3%;width:95%;margin:auto !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
<style>
#Popupdiv{
	background:#fff;
	border:1px solid #999;
	padding:5px;
	overflow:auto;
}
</style>
<div id="Popupdiv" style="display:none"></div>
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