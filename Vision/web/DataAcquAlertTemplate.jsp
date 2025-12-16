<%@page import="com.vision.vb.DataAcquConsoleVb"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	
	int PopAuditCtr=0;	
	int popAuditRecCount= 0;
	String actionType = "Clear";
	int pageSize = 20;
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows =0;
	int index =0;
	int Ctr = 0;
	String displayMessage = "";
	String strResult          = "";
  	String strSeverity        = "";
	DataAcquConsoleVb vObjMain = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	List<DataAcquConsoleVb> acqList = null;
	String strDEFAULTCTRYLEBOOK   = "";
	String defCountry="";
	String defLeBook="";
	ArrayList<Object> acqListData = new ArrayList<Object>();
  	HttpSession httpses = request.getSession();
  	ExceptionCode exceptionCode = null;
  	ArrayList arrListErrorStatus = null;
  	ArrayList arrListRecordIndicator = null;
	ArrayList acquisitionStatusArray = null;
	ArrayList typeOfProcessArray = null;
	ArrayList databaseTypeArray = null;
	ArrayList sourceScriptTypeArray = null;
	ArrayList processfrequencyArray = null;
	ArrayList connectivityTypeArray = null;
	ArrayList targetScriptTypeArray = null;
	ArrayList readinessScriptTypeArray = null;
	ArrayList preactivityScriptTypeArray = null;
	
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new DataAcquConsoleVb();
	}
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
		  defLeBook=strDEFAULTCTRYLEBOOK.split("\\-")[1];
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			arrListErrorStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
/* 			templateNameArray=(ArrayList) list.get(2); */	
		    acquisitionStatusArray=(ArrayList) list.get(3);
			typeOfProcessArray=(ArrayList) list.get(4);
			databaseTypeArray=(ArrayList) list.get(5);
			sourceScriptTypeArray=(ArrayList) list.get(6);
			connectivityTypeArray=(ArrayList) list.get(7);
			processfrequencyArray=(ArrayList) list.get(8);
			targetScriptTypeArray=(ArrayList) list.get(9);
			readinessScriptTypeArray=(ArrayList) list.get(10);
			preactivityScriptTypeArray=(ArrayList) list.get(11);
			

		}
	}
	if (request.getAttribute("DataAcquAlertTemplateConsole") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("DataAcquAlertTemplateConsole");
		vObjMain = (DataAcquConsoleVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
	}
%>
<%if(exceptionCode.getErrorCode() !=1){
  	strResult = exceptionCode.getErrorMsg();
	strResult = strResult.replace("'", "");
	strResult = strResult.replace('"', ' ');
	strResult = strResult.replaceAll("  ", "");
	strResult = strResult.trim();
	if(strResult.indexOf(" ORA-")>0)
		strResult = strResult.substring(0, strResult.indexOf(" ORA-"));
%>
<script>
	var getErrorMsg ='<%=strResult%>'; 
	$.msgBox({
		title:"<message:message code='error' javaScriptEscape='true' />", 
		    content:getErrorMsg,
		    type:"error",
		    afterClose: function() { 
		    	document.getElementById('lightcontentreviewAlert').style.display='none';
				document.getElementById('fadecontentreviewAlert').style.display='none';	
				$('#lightcontentreviewDataAcq > #commonOverlay').remove();
		    }
		});
</script>
<%}%>

<%if(vObjMain != null){%>
	<script>
	$( "#lightcontentreviewAlert" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
	});
	
	var w=$('#center').parent().width();
	var Cw=(w*96)/100;
	var Lw= (w*2)/100;
	$('.white_overlaycontentreviewAlert').css('left',Lw);
	$('.white_overlaycontentreviewAlert').css('width',Cw);
	$('.white_overlaycontentreviewAlert').css('max-width',Cw);
	$('.white_overlaycontentreviewAlert').css('top','');
	$('.white_overlaycontentreviewAlert').removeClass("top");
	
	var h=$('#center').parent().height();
	var Ch=(h*95)/100-20;
	var barHeight=$('.wowwindow-controlbar').height();
	$('#lightcontentreviewAlert').css('height',Ch);
	$('.slidingDivAlert').css('height',Ch-barHeight);
		
	</script>
	<div class="wowwindow-controlbar">
		<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightclosereviewAlert();" ></div>
		<span class="wowwindow-title"><message:message code="dataAcquisitionsTemplateWise" /></span>
		</div>
<form  action="post" name="frmDataAcquConsoleAuditAlert" id="frmDataAcquConsoleAuditAlert">
  <div class="slidingDivAlert" style="display: block;padding:10px !important;width:auto !important;overflow:auto;">
	 <table border="0" id="tableID" width="100%" cellpadding="0" cellspacing="1" style="padding:0px !important;">
	   <tr>
		    <td  nowrap><message:message code="recordIndicator" /></td>
			<td>
				<select name="recordIndicator" id="lstRecordIndicator" style="width: 250px;" class='chosen-select' disabled="disabled">
					<option selected value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++) {
						   vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
						   if (vObjMain.getRecordIndicator() == vObjNumTab.getNumSubTab()) {
				    %>
				    <option Selected value="<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				 </select>
			</td>
			<td  nowrap><message:message code="status" /></td>
			<td>
				<select name="acquControlstatus" id="lstDataAcquisitionsForPreviousBusinessDateStatus" style="width: 250px;" class='chosen-select' disabled="disabled">
					 <option value="-1"><message:message code="select" /></option>
					   <%for (Ctr = 0; Ctr < arrListErrorStatus.size(); Ctr++) {
							vObjNumTab = (NumSubTabVb) arrListErrorStatus.get(Ctr);
							if (vObjMain.getAcquControlstatus() == vObjNumTab.getNumSubTab()) {
					   %>
					   <option Selected value="<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					   <%} else {%>
					   <option value="<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					   <%}}%>
				</select>
			</td>
		</tr>
		<tr>
		  <td id="tdID" nowrap><message:message code="stakeHolder"/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" name="country" style="width: 243px; text-transform: uppercase" 
	   			maxlength="3" id="txtCountry" value="<%=defCountry%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
   				onBlur="fnEnterOnlyAlpha(event, this);">
   				<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" name="defLeBook" style="width: 243px; text-transform: uppercase" 
	   			maxlength="3" id="defLeBook" value="<%=defLeBook%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
   				onBlur="fnEnterOnlyAlpha(event, this);">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" disabled="disabled" style="width: 243px;"
   				maxlength="3" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
   				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;"  onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='stakeHolder' />')"/>
  			</td>
			<td id="tdID" nowrap><message:message code="businessDate" />&nbsp;<span style="color: red;">*</span></td>
			<td id="tdID">
				<input type="text" 	style="width: 243px;cursor: pointer;" disabled="disabled" value="<%=vObjMain.getBusinessDate()%> "
				id="txtBusinessDate" name="businessDate" class=" x-form-text x-form-field"> 
			</td>
  		</tr>
  		<tr>
			<td id="tdID" nowrap> <message:message code='templateName'/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  disabled="disabled" autocomplete="off" name="templateName" style="width: 243px;"
   				maxlength="45" id="txtTemplateName" value="<%=vObjMain.getTemplateName()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
   				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;"  onclick="fnTemplateName('txtTemplateName','txtTemplateNameDesc','<message:message code='templateName' />')"/>
			</td>
			<td id="tdID"><message:message code="filePattern"/></td>
			<td id="tdID">
			<textarea name="filePattern" onblur="fnTrimText()" class="txt"  readonly="readonly"
			style="width :243px;height:100px;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" 
			id="txtFilePattern" cols="85" rows="12" maxlength="150"><%=vObjMain.getFilePattern()!=null?vObjMain.getFilePattern():""%>
			</textarea>
  			</td>
			<%-- <td nowrap id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input type="text"  style="width: 243px;" autocomplete="off" size="25" 
				maxlength="45" readonly="readonly" value="<%=vObjMain.getTemplateDescription()!=null?vObjMain.getTemplateDescription():""%>" id="txtTemplateNameDesc" name="templateNameDesc" class=" x-form-text x-form-field">
			</td> --%>
		</tr>
		<tr>
  		 <td id="tdID" nowrap> <message:message code='connectivitytype'/></td>
		 <td id="tdID">
			<select name="connectivityType" id="lstConnectivityType" style="width: 250px;" class='chosen-select' disabled="disabled">
				<option value="-1"><message:message code="select" /></option>
				<%for (Ctr = 0; Ctr < connectivityTypeArray.size(); Ctr++) {
				      vObjAlphaTab = (AlphaSubTabVb) connectivityTypeArray.get(Ctr);
					  if (vObjMain.getConnectivityType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
				%>
				<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%} else {%>
				<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
			</td>
			<td id="tdID" nowrap> <message:message code='databaseType'/></td>
			<td id="tdID">
				<select name="databaseType" id="lstDatabaseType" style="width: 250px;" class='chosen-select' disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < databaseTypeArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) databaseTypeArray.get(Ctr);
						if (vObjMain.getDatabaseType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
  		</tr>
  		<tr>
  			<%-- <td id="tdID"><message:message code="portNumber"/></td>
  			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="portNumber" style="width: 243px;"
   				maxlength="2" id="txtPortNumber"  readonly="readonly"
   				value="<%=vObjMain.getPortNumber()!=null?vObjMain.getPortNumber():""%>">
  			</td>
   				 --%>
			<td id="tdID"><message:message code="connectivityDetails"/></td>
  			<td id="tdID">
  				<textarea name="connectivityDetails" onblur="fnTrimText()" class="txt" readonly="readonly" 
				style="width :243px;;height:100px;border: 1px solid #29abe1;font-color:#000;overflow: auto;border-width: 1px;" 
				id="txtConnectivityDetails" cols="85" rows="12" maxlength="300"><%=vObjMain.getConnectivityDetails()!=null?vObjMain.getConnectivityDetails():""%></textarea>
		  </td>
		  <td id="tdID"><message:message code="databaseConnectivityType"/></td>
  			<td id="tdID">
  			<textarea name="databaseConnectivityType" onblur="fnTrimText()" class="txt" readonly="readonly" 
			style="width :243px;;height:100px;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" 
			id="txtconneCtivitydetails" cols="85" rows="12" maxlength="300"><%=vObjMain.getDatabaseConnectivityType()!=null?vObjMain.getDatabaseConnectivityType():""%></textarea>
			</td>
		</tr>
		<tr>
		<td id="tdID" nowrap> <message:message code='sourceScriptType'/></td>
			<td id="tdID">
				<select name="sourceScriptType" id="lstSourceScriptType" style="width: 250px;" class='chosen-select' disabled="disabled">
					 <option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < sourceScriptTypeArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) sourceScriptTypeArray.get(Ctr);
						if (vObjMain.getSourceScriptType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>	
		<tr>
			<td id="tdID"><message:message code="excelTemplateId"/></td>
			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="excelTemplateId" style="width: 243px;"
   				value="<%=vObjMain.getExcelTemplateId()!=null?vObjMain.getExcelTemplateId():""%>" readonly="readonly"
   				maxlength="50" id="txtExcelTemplateId" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
  			<td id="tdID"><message:message code="nextProcessTime"/></td>
  			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="nextProcessTime" style="width: 243px;" readonly="readonly"
   				maxlength="2" id="txtNextProcessTime" value="<%=vObjMain.getNextProcessTime()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
  			<%-- <td id="tdID"><message:message code="dateLastExtraction"/></td>
			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text" disabled="disabled" autocomplete="off" name="dateLastExtraction" style="width: 243px;" readonly="readonly"
   				maxlength="50" id="txtDateLastExtraction" value="<%=vObjMain.getDateLastExtraction()!=null?vObjMain.getDateLastExtraction():""%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td> --%>
  		</tr>
  		<%-- <tr>
			<td id="tdID"><message:message code="starttime"/></td>
  			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="processStartTime" style="width: 243px;" readonly="readonly"
   				maxlength="2" id="txtProcessStartTime" value="<%=vObjMain.getProcessStartTime()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
  			
  			<td id="tdID"><message:message code="endtime"/></td>
  			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="processEndTime" style="width: 243px;" readonly="readonly"
   				maxlength="2" id="txtProcessEndTime" value="<%=vObjMain.getProcessEndTime()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
		</tr> --%>
		
		<tr>
			<td nowrap="nowrap" id="tdID"><message:message code="starttime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getProcessStartDay() %>" id="txtProcessstartDay" name="processstartDay" class=" x-form-text x-form-field">
				<input type="text" style="width: 132px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getProcessStartTime()%>" id="txtProcessStartTime" name="processStartTime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="endtime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getProcessEndDay() %>" id="txtProcessEndDay" name="processEndDay" class=" x-form-text x-form-field">
			 	<input type="text" style="width: 132px;text-transform: uppercase;" autocomplete="off" 
				size="25" disabled="disabled"
				maxlength="7" value="<%=vObjMain.getProcessEndTime()%>" id="txtProcessEndTime" name="processEndTime" onmouseover="fnTimePick(this,1)" class=" x-form-text x-form-field">
			</td>
		</tr>
		
		<tr>
			<td id="tdID" nowrap> <message:message code='acquisitionStatus'/></td>
			<td id="tdID">
				<select name="acquisitionStatus" id="lstAcquisitionStatus" style="width: 250px;" class='chosen-select' disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < acquisitionStatusArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) acquisitionStatusArray.get(Ctr);
						if (vObjMain.getAcquisitionStatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID" nowrap> <message:message code='acquisitionProcessType'/></td>
			<td id="tdID">
				<select name="typeOfProcess" id="lstTypeOfProcess" style="width: 250px;" class='chosen-select' disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					 <%for (Ctr = 0; Ctr < typeOfProcessArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) typeOfProcessArray.get(Ctr);
						if (vObjMain.getTypeOfProcess().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					  %>
					  <option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					  <%} else {%>
					  <option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					  <%}}%>
				 </select>
			</td>
			<%-- <td id="tdID"><message:message code="stagingName"/></td>
			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="stagingName" style="width: 243px;" readonly="readonly"
   				maxlength="2" id="txtStagingName" value="<%=vObjMain.getStagingName()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td> --%>
  		</tr>
  		<tr>
			<td id="tdID" nowrap><message:message code='targetScriptType'/></td>
			<td id="tdID">
				<select name="targetScriptType" id="lstTargetScriptType" style="width: 250px;" class='chosen-select' disabled="disabled">
					 <option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < targetScriptTypeArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) targetScriptTypeArray.get(Ctr);
						if (vObjMain.getTargetScriptsType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID" nowrap><message:message code='readinessScriptsType'/></td>
			<td id="tdID">
				<select name="readinessScriptsType" disabled="disabled" id="lstReadinessScriptsType" style="width: 250px;" class='chosen-select'>
					 <option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < readinessScriptTypeArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) readinessScriptTypeArray.get(Ctr);
						if (vObjMain.getReadinessScriptsType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap> <message:message code='frequencyprocess'/></td>
			<td id="tdID">
				<select name="processFrequency" id="lstProcessFrequency" style="width: 250px;" class='chosen-select' disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < processfrequencyArray.size(); Ctr++) {
						 vObjAlphaTab = (AlphaSubTabVb) processfrequencyArray.get(Ctr);
						if (vObjMain.getProcessFrequency().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID"><message:message code="processSequence"/></td>
  			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="processSequence" style="width: 243px;" readonly="readonly"
   				maxlength="2" id="txtProcessSequence" value="<%=vObjMain.getProcessSequence()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
		<%--<tr>
  			 <td id="tdID"><message:message code="serverFolderDetails"/></td>
  			<td id="tdID">
  					<textarea name="serverFolderDetails" onblur="fnTrimText()" class="txt" readonly="readonly" 
				style="width :243px;;height:100px;border: 1px solid #29abe1;font-color:#000;overflow: auto;border-width: 1px;" 
				id="txtServerFolderDetails" cols="85" rows="12" maxlength="300"><%=vObjMain.getServerFolderDetails()!=null?vObjMain.getServerFolderDetails():""%></textarea>
  			</td>
  		</tr> --%>
  		<tr>
  		<td id="tdID"><message:message code="integrityscripttype"/></td>
  			<td id="tdID">
  					<textarea name="integrityScriptName" onblur="fnTrimText()" class="txt" readonly="readonly" 
				style="width :243px;;height:100px;border: 1px solid #29abe1;font-color:#000;overflow: auto;border-width: 1px;" 
				id="txtIntegrityScriptName" cols="85" rows="12" maxlength="300"><%=vObjMain.getIntegrityScriptName()!=null?vObjMain.getIntegrityScriptName():""%></textarea>
  			</td>
  			<td id="tdID"><message:message code="recordsFetchedCount"/></td>
  			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="recordCount" style="width: 243px;" readonly="readonly"
   				maxlength="2" id="txtRecordCount" value="<%=vObjMain.getRecordCount()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code='preactivityScriptType'/></td>
				<td id="tdID">
					<select name="preactivityScriptType" disabled="disabled" id="lstPreactivityScriptsType" style="width: 250px;" class='chosen-select'>
						 <option value="-1"><message:message code="select" /></option>
						<%for (Ctr = 0; Ctr < targetScriptTypeArray.size(); Ctr++) {
							vObjAlphaTab = (AlphaSubTabVb) targetScriptTypeArray.get(Ctr);
							if (vObjMain.getPreactivityScriptType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
						%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
			</td>
			<td nowrap id="tdID"><message:message code="eodInitiatedFlag"/></td>
			<td id="tdID">
				<select class='chosen-select'  name="eodFlag" id="lstEodFlag" style="width:250px;" disabled="disabled">
					<option <% if(vObjMain.getEodFlag()== "N"){%> selected<% }%> value="N"><message:message code="no"/></option>
		         	<option <% if(vObjMain.getEodFlag()== "Y"){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
				</select>
			</td>
		</tr>
		<tr>
  			<%-- <td id="tdID"><message:message code="accessPermission"/></td>
  			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="accessPermission" style="width: 243px;" readonly="readonly"
   				maxlength="2" id="txtAccessPermission" value="<%=vObjMain.getAccessPermission()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td> --%>
			<td id="tdID" nowrap><message:message code="mandatory"/></td>
			<td id="tdID">
				<input type="checkbox" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" disabled="disabled" name="mandatoryFlag" id="chkMandatoryFlag" 
				<%if("y".equalsIgnoreCase(vObjMain.getMandatoryFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
			</td>
	   </tr>
		<tr>
			<td nowrap id="tdID"><message:message code="authID" /></td>
			<td id="tdID">
				<input type="text" style="width: 243px;text-transform: uppercase ; text-align:right" autocomplete="off" 
				size="25"  onblur="fnOnlyInt(event, this);" onkeypress="fnOnlyInt(event, this);"  readonly="readonly"
				maxlength="6" value="<%=vObjMain.getAuthId()!= 0?vObjMain.getAuthId():""%>" id="txtAuthId" name="authId" class=" x-form-text x-form-field">
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="authTime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getAuthDay() %>" id="authDay" name="authDay" class=" x-form-text x-form-field">
				<input type="text" style="width: 132px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getAuthTime()%>" id="txtAuthTime" name="authTime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		   </td>
		</tr>
		<tr>
		  <td nowrap="nowrap" id="tdID"><message:message code="nodeRequest" /></td>
		  <td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 243px;" value="<%=vObjMain.getNodeRequest()%>"
				 onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			     name="nodeRequest" id="txtNodeRequest" maxlength=3 readonly="readonly" >
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="nodeOverride" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 243px;" value="<%=vObjMain.getNodeOverride()%>"
				 onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				 name="nodeOverride" id="txtNodeOverride" maxlength=3 readonly="readonly" >
			</td>
		</tr>
		<tr>
		   <td nowrap="nowrap" id="tdID"><message:message code="nodeRequestTime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getNodeRequestDay() %>" id="txtNodeRequestDay" name="nodeRequestDay" class=" x-form-text x-form-field">
				<input type="text" style="width: 132px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getNodeRequestTime()%>" id="txtNodeRequestTime" name="nodeRequestTime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		   </td>
		   <td nowrap="nowrap" id="tdID"><message:message code="nodeOverrideTime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getNodeOverrideday() %>" id="txtNodeOverrideday" name="nodeOverrideday" class=" x-form-text x-form-field">
				<input type="text" style="width: 132px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getNodeOverrideTime()%>" id="txtNodeOverrideTime" name="nodeOverrideTime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		   </td>
		 </tr>
		<tr>
			<td nowrap="nowrap" id="tdID"><message:message code="extIterationCount" /></td>
			    <td id="tdID">
				<input type="text" style="width: 243px;text-align: right;" autocomplete="off" 
				size="25" readonly="readonly"
				maxlength="7" value="<%=vObjMain.getExtIterationCount()!= 0?vObjMain.getExtIterationCount():""%>" id="txtExtIterationCount" name="extIterationCount" class=" x-form-text x-form-field">
			</td>
		
		</tr>
		<tr>
			<td>
			</td>
		</tr>
	</table>
	<div style="margin:10px auto;"></div>
	<table class="display dataTable no-footer" id="gridtableID" style="width:88%; margin:0px auto;">
            <thead>
                <tr>
			        <th style="width:10%" class="ui-state-default" nowrap> <message:message code="alert" /> </th>
			        <th style="width:10%" class="ui-state-default" nowrap> <message:message code="productLevel01" /> </th>
			        <th style="width:10%" class="ui-state-default" nowrap> <message:message code="productLevel02" /> </th>
			        <th style="width:10%" class="ui-state-default" nowrap> <message:message code="productLevel03" /> </th>
	            </tr>
            </thead>
			<tbody>
			
				<tr class="row1">
				<td  class="rgt" nowrap style="padding-left:5px;"><message:message code="timeSlot"/>&nbsp;</td>
				<td  class="rgt">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				 size="25" maxlength="7" value="<%= vObjMain.getTimeslotDay1() %>" id="txtTimeslotDay1" name="timeslotDay1" class=" x-form-text x-form-field">
				<input type="text" style="width: 132px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getTimeSlotL1()%>" id="txtTimeSlotL1" name="timeSlotL1" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		       </td>
				<td width="100" class="rgt">
				<input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				 size="25" maxlength="7" value="<%= vObjMain.getTimeslotDay2() %>" id="txtTimeslotDay2" name="timeslotDay2" class=" x-form-text x-form-field">
				<input type="text" style="width: 132px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getTimeSlotL2()%>" id="txtTimeSlotL2" name="timeSlotL2" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		       </td>
		       <td width="100" class="rgt">
				<input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				 size="25" maxlength="7" value="<%= vObjMain.getTimeslotDay3() %>" id="txtTimeslotDay3" name="timeslotDay3" class=" x-form-text x-form-field">
				<input type="text" style="width: 132px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getTimeSlotL3()%>" id="txtTimeSlotL3" name="timeSlotL3" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		       </td>
			 </tr>
			<tr class="row2">
				<td width="100" class="rgt" nowrap style="padding-left:5px;"><message:message code="alertMobNo" />&nbsp;</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" id="txtAlertMobNoL1" name="alertMobNoL1"   readonly="readonly"
					value="<%=vObjMain.getAlertMobNoL1()!=null?vObjMain.getAlertMobNoL1():""%>"
					class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly="readonly" autocomplete="off" style="width:96.8%;" id="hiddenAlertMobNoL1" name="hiddenAlertMobNoL1">				 			
	 			</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" id="txtAlertMobNoL2" name="alertMobNoL2" readonly="readonly"
					value="<%=vObjMain.getAlertMobNoL2()!=null?vObjMain.getAlertMobNoL2():""%>"
					class=" x-form-text x-form-field"> 
					<input class=" x-form-text x-form-field" type="hidden"  readonly="readonly" autocomplete="off" style="width:96.8%;" id="hiddenAlertMobNoL2" name="hiddenAlertMobNoL2">
				</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" id="txtAlertMobNoL3" name="alertMobNoL3" readonly="readonly"
					value="<%=vObjMain.getAlertMobNoL3()!=null?vObjMain.getAlertMobNoL3():""%>"
					class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly="readonly" autocomplete="off" style="width:96.8%;" id="hiddenAlertMobNoL3" name="hiddenAlertMobNoL3">
				</td>
			 </tr>
			<tr class="row1">
				<td width="100" class="rgt" nowrap style="padding-left:5px;"><message:message code="alertEmailID"/>&nbsp;</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" readonly="readonly"
					value="<%=vObjMain.getAlertEmailIDL1()!=null?vObjMain.getAlertEmailIDL1():""%>"
					id="txtAlertEmailIDL1" name="alertEmailIDL1" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailId1" name="hiddenEmailId1">			 			
	 			</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" readonly="readonly"
					value="<%=vObjMain.getAlertEmailIDL2()!=null?vObjMain.getAlertEmailIDL2():""%>" 
					id="txtAlertEmailIDL2" name="alertEmailIDL2" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailId2" name="hiddenEmailId2"> 
				</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" readonly="readonly"
					value="<%=vObjMain.getAlertEmailIDL3()!=null?vObjMain.getAlertEmailIDL3():""%>"  
					id="txtAlertEmailIDL3" name="alertEmailIDL3" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailId3" name="hiddenEmailId3"> 
				</td>
			 </tr>
			 <tr class="row2">
				<td width="100" class="rgt" nowrap style="padding-left:5px;"><message:message code="alertSendFlag"/>&nbsp;</td>
				<td width="100" class="rgt">
					<select class='chosen-select'  name="alertSendFlag1" disabled="disabled" id="lstAlertSendFlag1" style="width:250px;">
						<option value="-1"><message:message code="select" /></option>
						<option <% if(vObjMain.getAlertSendFlag1().equalsIgnoreCase("N")){%> selected<% }%> value="N"><message:message code="no"/></option>
			         	<option <% if(vObjMain.getAlertSendFlag1().equalsIgnoreCase("Y")){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
					</select>			 			
	 			</td>
				<td width="100" class="rgt">
					<select class='chosen-select'  name="alertSendFlag2" disabled="disabled" id="lstAlertSendFlag2" style="width:250px;">
						<option value="-1"><message:message code="select" /></option>
						<option <% if(vObjMain.getAlertSendFlag2().equalsIgnoreCase("N")){%> selected<% }%> value="N"><message:message code="no"/></option>
			         	<option <% if(vObjMain.getAlertSendFlag2().equalsIgnoreCase("Y")){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
					</select> 
				</td>
				<td width="100" class="rgt">
					<select class='chosen-select'  name="alertSendFlag3" disabled="disabled" id="lstAlertSendFlag3" style="width:250px;">
						<option value="-1"><message:message code="select" /></option>
						<option <% if(vObjMain.getAlertSendFlag3().equalsIgnoreCase("N")){%> selected<% }%> value="N"><message:message code="no"/></option>
			         	<option <% if(vObjMain.getAlertSendFlag3().equalsIgnoreCase("Y")){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
					</select>
				</td>
			 </tr>
			</tbody>
		</table>
	
	<table border="0" id="tableID" width="67%" cellpadding="0" cellspacing="1"> 
		<tr>
			<td id="tdID" nowrap> <message:message code="autoAuthTime" /> <message:message code="alertHHMM" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getAutoAuthorizationDay() %>" id="txtAutoAuthorizationDay" name="autoAuthorizationDay" class=" x-form-text x-form-field">
				<input type="text" style="width: 132px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getAutoAuthorizationTime()%>" id="autoAuthorizationTime" name="autoAuthorizationTime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
	       </td>
	   </tr> 
		<tr>
			<td id="tdID" nowrap> <message:message code="emailIdCompletion" /> </td>
			<td id="tdID">
				<input disabled="disabled" class=" x-form-text x-form-field" onblur="fnEmailIdCompletion()" name="emailIdCompletion" id="txtEmailIdCompletion" type="text" autocomplete="off" style="width: 242px;" 	value="<%=vObjMain.getEmailIdCompletion()%>" size=80 maxlength=2000>
				<input disabled="disabled" class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailIdCompletion" name="hiddenEmailIdCompletion">
			</td>
		</tr> 
		<tr>
			<td id="tdID" nowrap>  <message:message code="emailIdFailed" /> </td>
			<td id="tdID">
				<input disabled="disabled" class=" x-form-text x-form-field" onblur="fnEmailIdFailed()" name="emailIdFailed" id="txtEmailIdFailed" type="text" autocomplete="off" style="width: 242px;" value="<%=vObjMain.getEmailIdFailed()%>" size=80 maxlength=2000>
				<input disabled="disabled" class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailIdFailed" name="hiddenEmailIdFailed">
			</td>
		</tr> 
		<tr><td>&nbsp</td><td>&nbsp</td></tr>
	</table>
 </div>
<style type="text/css">
.slidingDivAlert > #gridtableID > tbody > tr > td:nth-child(1){
  	text-align:left !important;
}
 #gridtableID > tbody > tr > td:nth-child(2){
  	text-align:left !important;
  	color:#000;
  	height: 20px;
    padding: 0 3px;
 }
 #gridtableID > tbody > tr > td{
  	text-align:right;
  	color:#000;
  	height: 20px;
    padding: 0 3px;
 }
 .display th{
 	border: 1px solid #DFE8F6 !important;
 }
 .slidingDivAlert{
 	background-color:#FFF;
 }
 .slidingDivAlert > #gridtableID_wrapper{
	 margin-top:0px !important;
 }
 #lightcontentXBRL > .slidingDivSelection > div{
	margin: 0px 10px;
    background: #fff;
    border: 1px solid #999;
    font-family: Arial !important;
    word-break: break-word;
    padding: 2px;
    min-height:250px;
    height:250px;
    overflow:auto;
}
</style>
<script>
function lightclosereviewAlert(){
	document.getElementById('lightcontentreviewAlert').style.display='none';
	document.getElementById('fadecontentreviewAlert').style.display='none';
	document.getElementById('lightcontentreviewAlert').innerHTML='';
	$('#lightcontentreviewDataAcq > #commonOverlay').remove();
	sessionStorage.setItem("popup",'');
}
</script>
</form>
</div>		
<%}%>