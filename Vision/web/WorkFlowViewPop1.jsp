<%@page import="org.apache.xmlbeans.impl.xb.xsdschema.Public"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AppraisalStatusReportVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.AppraisalStatusReportWb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	AppraisalStatusReportVb vObjMain = null;
	AppraisalStatusReportVb vObjTemp = null;
	ArrayList<NumSubTabVb> appraiserStatusAC = null;
	HttpSession httpses = request.getSession();
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(httpses.getAttribute("queryPopupList") != null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("queryPopupList");
		arrListMain = (ArrayList)exceptionCode.getResponse();
		appraiserStatusAC = (ArrayList)exceptionCode.getRequest();
		if(arrListMain != null){
			intRecCount = arrListMain.size();
			vObjMain = (AppraisalStatusReportVb)arrListMain.get(0);
		}else{vObjMain = (AppraisalStatusReportVb)exceptionCode.getOtherInfo();}
		vObjTemp = (AppraisalStatusReportVb)exceptionCode.getOtherInfo();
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
	}
	 	long totalRows = vObjMain.getTotalRows();
	 	intMaker = visionUsersVb.getVisionId();
	 %>
<script>
$(function(){ // DOM READY shorthand

	$('#show_hide').click(function( e ){
        e.preventDefault();
       	if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        }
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
    });
});

$( "#lightcontent" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});

function fnClose(){
	fnQuery();
	document.getElementById('lightcontent').style.display='none';
 	document.getElementById('fadecontent').style.display='none';
 	document.getElementById('lightcontent').innerHTML="";
 	buildScheduleDetailsDataT=null;
	$('#commonOverlay').remove();
}
function fnApprove(){
	var mydata = $("#frmWorkFlowView").serialize();
	  var act = "approveAppraisalProcess.html";
	  
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            success: function(response, textStatus, xhr) {
	               $('#lightcontent').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}

function displayRatingDetails(varAppraiserStaffId, varCountry, varLeBook, varVersionId,varStaffId,highid,varStaffIdName,varDoj,varDesignation,varAppraiserName,varAppraiserDOJ,varAppraiserDesignation){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#4D6096');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','black');
	}
	var queryString='';
	queryString=queryString+'staffId='+varStaffId;
	queryString=queryString+'&staffIdName='+varStaffIdName;
	queryString=queryString+'&doj='+varDoj;
	queryString=queryString+'&designation='+varDesignation;
	queryString=queryString+'&country='+varCountry;
	queryString=queryString+'&leBook='+varLeBook;
	queryString=queryString+'&appraiserId='+varAppraiserStaffId;
	queryString=queryString+'&appraiserName='+varAppraiserName;
	queryString=queryString+'&appraiserDOJ='+varAppraiserDOJ;
	queryString=queryString+'&appraiserDesignation='+varAppraiserDesignation;
	queryString=queryString+'&kpiVersionId='+varVersionId;
	if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'detailRatingReport.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	   beforeSend: function (){
		 	  		document.getElementById('lightcontentSelection').style.display='none';
					document.getElementById('fadecontentSelection').style.display='none';	
         		 showProgressBar();
      	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';
					$('#lightcontent').append('<div id="commonOverlay"></div>');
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
					    "sScrollXInner": "150%",
				        "columns": [
				             { width: "13%" },
				              { width: "13%" },
				              { width: "7%" },
				              { width: "22%" },
				              { width: "6%" },
				              { width: "6%" },
				              { width: "5%" },
				              { width: "8%" },
				              { width: "7%" },
				              { width: "7%" },
				              { width: "7%" }
				              ]
					});
					 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
					 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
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
</script>

<form name="frmWorkFlowView" METHOD="POST" id="frmWorkFlowView">
	<!-- Pagination Purpose -->
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
	<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<!-- Query Based on main page fields -->
	<input type="hidden" name="country" value="<%=vObjMain.getCountry()%>"/>
	<input type="hidden" name="leBook" value="<%=vObjMain.getLeBook()%>"/>
	<input type="hidden" name="staffId" value="<%=vObjMain.getStaffId()%>"/>
	<input type="hidden" name="definitionId" value="<%=vObjMain.getDefinitionId()%>"/>
	<input type="hidden" name="kpiVersionId" value="<%=vObjMain.getKpiVersionId()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="workFlowView" /></div>
 </div>
	<div class="slidingDiv" style="display: block;width: 100%;height: 100%;border: none !important;padding-bottom:0px">
		<table border="0" id="tableID" width="75%" cellpadding="0" cellspacing="1" style="padding: 0 10px !important;">
			<tbody>
				<tr>
					<td nowrap ><message:message code="staffId"/>&nbsp;</td>
					<td nowrap style="color: #29ABE1 !important"><%=vObjMain.getStaffId()%></td>
					<td nowrap ><message:message code="staffNameDesc"/>&nbsp;</td>
					<td nowrap style="color: #29ABE1 !important"><%=vObjMain.getStaffIdName()!=null?vObjMain.getStaffIdName():""%></td>
				</tr>
				<tr><td nowrap id="tdID"><message:message code="dateOfJoining"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjMain.getDoj()!=null?vObjMain.getDoj():""%></td>
					<td nowrap id="tdID"><message:message code="designation"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjMain.getDesignation()!=null?vObjMain.getDesignation():""%></td>
				</tr>
			</tbody>
		</table>
		 <table class="display" id="gridtableID">
            <thead>
                <tr>
				<th style="width: 3%" class="ui-state-default" nowrap><message:message code="siNo" /></th>
				<th style="width: 14%" class="ui-state-default" nowrap><message:message code="appraiserName" /></th>
				<th style="width: 8%" class="ui-state-default" nowrap><message:message code="completionDate" /></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="status" /></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="finalScore" /></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="details" /></th>
                </tr>
            </thead>
	        <tbody>
	        <%if (intRecCount > 0){
				for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
<!-- 					All the Key to be Added Here -->
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (AppraisalStatusReportVb) arrListMain.get(Ctr);%>
		<td id="t" align="right">
			<a id="aID"  style="color: black"><%=vObjMain.getSequence()%></a>
		</td>
		<td id="t" style="color: black">
			<a id="aID"><%=vObjMain.getAppraiserName()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=(vObjMain.getCompletionDate()!=null)?vObjMain.getCompletionDate():""%></a>
		</td>
		<td id="t" style="padding-left:4px">

			<%for(NumSubTabVb numSubTabVb: appraiserStatusAC){
				if (vObjMain.getWorkFlowStatus() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
			<input type="hidden" name="txtCountry<%=Ctr%>" value="<%=vObjMain.getCountry()%>">
			<input type="hidden" name="txtLeBook<%=Ctr%>" value="<%=vObjMain.getLeBook()%>">
			<input type="hidden" name="txtStaffId<%=Ctr%>" value="<%=vObjMain.getStaffId()%>">
			<input type="hidden" name="txtKpiVersionId<%=Ctr%>" value="<%=vObjMain.getKpiVersionId()%>">
			<input type="hidden" name="txtDefinitionId<%=Ctr%>" value="<%=vObjMain.getDefinitionId()%>">		
		</td>
		<td id="t" style="text-align: right">
			<a id="aID" style="text-align: right"><%=(vObjMain.getFinalScore()!=null)?vObjMain.getFinalScore():""%></a>
		</td>
		<td id="t" style="text-align: center;">
			<a href="javascript:displayRatingDetails('<%=vObjMain.getAppraiserId()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getKpiVersionId()%>','<%=vObjMain.getStaffId()%>','<%=Ctr %>n','<%=vObjMain.getStaffIdName()%>','<%=vObjMain.getDoj()%>',
			'<%=vObjMain.getDesignation()%>','<%=vObjMain.getAppraiserName()%>','<%=vObjMain.getAppraiserDOJ()%>','<%=vObjMain.getAppraiserDesignation()%>');"  
			style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=6 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>

<!-- For Grid -->
<%if(intRecCount<21){
  //Ctr = Ctr+2;
  if(arrListMain!=null && arrListMain.size()<15){
  intDisplaySize = 15; 
  }
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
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
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1" style="padding-top: 7px;padding-bottom: 7px">
	<tr>
	<td nowrap style="width: 12%"><message:message code="overallScore" /></td>
		<td >
		<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(vObjTemp.getOverAllScore())!=null?vObjTemp.getOverAllScore():""%>" readonly="readonly" id="txtOverAllScore" name="overAllScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	<td nowrap style="width: 18%"><message:message code="commendationScore" /></td>
		<td>
		<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(vObjTemp.getCommendationScore())!=null?vObjTemp.getCommendationScore():""%>" readonly="readonly" id="txtCommendationScore" name="commendationScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	<td nowrap style="width: 15%"><message:message code="disciplinaryScore" /></td>
		<td >
		<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(vObjTemp.getDisciplinaryScore())!=null?vObjTemp.getDisciplinaryScore():""%>" readonly="readonly" id="txtDisciplinaryScore" name="disciplinaryScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	<td nowrap style="width: 11%"><message:message code="finalScore" /></td>
		<td>
		<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(vObjTemp.getTotalScore())!=null?vObjTemp.getTotalScore():""%>" readonly="readonly" id="txtTotalScore" name="totalScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	</tr>
</table>
 <%if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		}
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
				$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
						
		</script>
<%}}%>
<div style="background-color: #D4EEF9 !important;">
<%if(vObjTemp.getAppraisalStatus()==5 && vObjTemp.getRecordCount()==0 && exceptionCode.getActionType()!="Approve"){%>
<table id="btnSaveClose" border="0" width="320" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave">
      	<a href="#" style="width: 106px !important;" class="button large approve" title="<message:message code="reviewClose" />" onclick="fnApprove()"><message:message code="reviewClose" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 97px !important;" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}else{%>
<table id="btnOnlyClose" border="0" width="200" align="center">
  <tr>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
</div>
</div>
</form>
<div id="Popupdiv" style="background-color: white"></div>
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="performanceAppraisalRating" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:800px;">
		</div>
	</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>

<style type="text/css">	
	#lightcontentSelection{
	   background-color: #FFFFFF;
	    display: none;
	    height: auto;
	    position: absolute;
	    right: 0 !important;
	    z-index: 25;
	    left:0 !important;
}

</style>