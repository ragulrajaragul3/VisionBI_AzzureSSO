<%@page import="org.w3c.dom.Element"%>
<%@page import="org.w3c.dom.NodeList"%>
<%@page import="java.io.ByteArrayInputStream"%>
<%@page import="java.io.InputStream"%>
<%@page import="javax.xml.parsers.DocumentBuilder"%>
<%@page import="javax.xml.parsers.DocumentBuilderFactory"%>
<%@page import="org.springframework.util.StringUtils"%>
<%@page import="com.vision.vb.ColumnHeadersVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.PromptIdsVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="taglib_includes.jsp"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="x" uri="http://java.sun.com/jsp/jstl/xml"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%
	List<String> prompts = null;
	String actionType = "Clear";
	ArrayList reportsArrayC = null;
	ArrayList<ColumnHeadersVb> columnHeaders = null;
	ReportsWriterVb reportsWriterVb = null;
	String reportData = "";
	ExceptionCode result = null;
	String prvCtrl = "";
	String lbl="";
	String label [] ;
	HttpSession httpses = request.getSession();
	String promptsReportPageLoadValues = "";
	int promptsReportPageLoadValuesCnt=0;
	if(request.getAttribute("promptsReportPageLoadValues") != null){
		promptsReportPageLoadValues = (String)request.getAttribute("promptsReportPageLoadValues");
		if("Error".equalsIgnoreCase(promptsReportPageLoadValues)){
			promptsReportPageLoadValuesCnt=1;
		}
	}
	if(request.getAttribute("promptsPageLoadValues") != null){
		result = (ExceptionCode)request.getAttribute("promptsPageLoadValues");
		prompts = (List<String>)request.getAttribute("prompts");
		reportsWriterVb = (ReportsWriterVb)result.getOtherInfo();
		columnHeaders = (ArrayList<ColumnHeadersVb>)result.getRequest();
		reportData = (String)result.getResponse();
	}
	if(promptsReportPageLoadValuesCnt==0){
		pageContext.setAttribute("reportData", reportData);
		pageContext.setAttribute("columnHeaders", columnHeaders);
		pageContext.setAttribute("drillDownFlag", reportsWriterVb.isDrillFlag());
		String errorMSG = result.getErrorMsg();
		int errorCode = result.getErrorCode();
	}
%>
<script>
var label ="";
var value ="";
var content ="";
var reportId ="<%=reportsWriterVb.getReportId()%>";
var legalVehcile ="<%=reportsWriterVb.getParameter1()%>";
var freQuency  ="<%=reportsWriterVb.getParameter2()%>";
var adfDate  ="<%=reportsWriterVb.getParameter3()%>";
var offsetcount ="<%=prompts.size()%>"
var drillDownId ="<%=reportsWriterVb.getParameter4()%>";
var drillDownValue ="<%=reportsWriterVb.getParameter5()%>";
var drillDownType ="<%=reportsWriterVb.getPromptId1()%>";
var adfMonth ="<%=reportsWriterVb.getCaption2()%>"
</script>
<input name="errorCode"  type="hidden" id="errorCode" value="<%=result.getErrorCode()%>"/>
<div class="viewRept_top">
	<div class="section group">
		<table style="width:100%; margin-top:5px; margin-bottom:5px;" border="0">
		  <tr>
		    <td style="width:6%"> <img id="img1" src="images/vision-logo.png" border="0">  </td>
		    <td style="width:90%">
		    <div class="CenterDiv">
				<p class="reportTitle" style="font-size:15px">Acquisition Status Report</p>
				 <% if(prompts != null &&  prompts.size() > 0){
						int cnt = 1;
						boolean isRange = false;
						boolean isNewLabel = true;
						boolean isLastRangePrompt = false;%>
						<div class="promptTblHld">
							<table id="reptTableHeader" class="reptTableHeader<%=reportsWriterVb.getReportId()%>" style="height:100%; text-align: center; line-height:22px; font-weight: bold;" align="center">
								<tr>
						 			<td>	<div class="promptRowL">
										<% for(String temp:prompts){ 
												label =temp.split("-",2);
												lbl =label[0];
												prvCtrl =label[1];
											%>
											<div class="promptDetails"><span class='lbl'><%=lbl%> :</span> 
												 <span class='cont'><%=prvCtrl%></span>
										   </div> 
									<%}%>
								 </div>
								  </td>
							  </tr>
							</table>
						 </div>
					<%}%>  
			   </div>
			 </td>		
			 <td style="width:4%" align="right">  <img style="float: right; margin-top: 2px;" src="images/Sunoida.png" border="0"> </td>
		 </tr>
	 </table>
</div>
</div>
<div class="exportButtonsHbox" style="height: 20px !important;">
<div style="float:right;margin-top:2px;">
		<img style="padding-left:5px;" data-reportid = "<%=reportsWriterVb.getReportId()%>" title="<message:message code="excel"/>" id="btnExl" class="excel"  src="images/excel_icon.gif" title="<message:message code='excel' />"/>
		<img style="padding-left:5px;" data-reportid = "<%=reportsWriterVb.getReportId()%>" title="<message:message code="csv"/>" id="btnCsv" class="csv" src="images/csv_icon.jpg" title="<message:message code='csv' />" />
</div>
</div>
<%if(result.getErrorCode() !=1){
  	String strResult = "";
  	strResult = result.getErrorMsg();
	strResult = strResult.replace("'", "");
	strResult = strResult.replace('"', ' ');
	strResult = strResult.replaceAll("  ", "");
	strResult = strResult.trim();
	if(strResult.indexOf(" ORA-")>0)
		strResult = strResult.substring(0, strResult.indexOf(" ORA-"));
%>
	<%if(result.getErrorCode()==41){%>
		<div class="viewRept_bottom" style="padding:0!important;height:480px;font-weight:bold;">
		    <script>
				$.msgBox({
					title:"<message:message code='reportSuite' javaScriptEscape='true' />", 
					content:"<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />",
					type:"info"
				});
			</script>
		</div>
	<%}else{%>
	 	<div class="viewRept_bottom" style="padding:0!important;height:480px;font-weight:bold;">
			 <script>
				var getErrorMsg ='<%=strResult%>'; 
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />", 
				    content:getErrorMsg,
				    type:"error"
				});
			 </script>
		</div>
	<%}%>
	
<%}else if(result.getErrorCode() ==1){%> 

 	<%if(reportsWriterVb.getLabelRowCount() >=2){%> 
		<input type="hidden" id="hiddLabelRowCount" name="hiddLabelRowCount" value="<%=reportsWriterVb.getLabelRowCount()%>">
	<%}%>
	
	<%if(reportsWriterVb.getLabelColCount() >0){%> 
		<input type="hidden" id="hiddLabelColCount" name="hiddLabelColCount" value="<%=reportsWriterVb.getCaptionLabelColCount()%>">
	<%}%>
<div class="viewRept_bottom">
<div class="contentHold">
  <div class="content" id="content<%=reportsWriterVb.getReportId()%>">
   	<div class="pull-left left-content">
		<div style="position:relative;">
			<div class="fixedContent" id="fixedContent<%=reportsWriterVb.getReportId()%>">
				<div class="scrollDivF">
					<table id="fixedData" class="fixedData">
						<thead>
							<tr>
							 <%
								 boolean fixednextRow = false;
								 boolean fixednextRow3 = false;
								 boolean fixednextRow4 = false;
								 boolean fixednextRow5 = false;
								 boolean fixednextRow6 = false;
								 boolean fixednextRow7 = false;
								 int tdCnt=0;
								 if(columnHeaders != null){
									 int fixedidx = 0;
									 for(ColumnHeadersVb columnHeadersVb:columnHeaders){
										if(columnHeadersVb.getCaption().contains(",")){
										     String[] parts = columnHeadersVb.getCaption().split(",");
										     columnHeadersVb.setCaption(parts[1]);
										}
										if( "DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
												|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
												|| "DD_KEY_LABEL".equalsIgnoreCase(columnHeadersVb.getCaption())
												|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
												continue;
										}
										int k = reportsWriterVb.getCaptionLabelColCount();
										if(fixedidx < k){
										if(columnHeadersVb.getLabelRowNum() == 1){%>
											<th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>
										<%}else if(columnHeadersVb.getLabelRowNum() == 2){ 
											if(!fixednextRow){fixednextRow = true;%>
												</tr><tr>
											<%}%>
											  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>
										<%}else if(columnHeadersVb.getLabelRowNum() == 3){
											if(!fixednextRow3){fixednextRow3 = true;%>
												</tr><tr>
											<%}%>
											  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>		
										<%}else if(columnHeadersVb.getLabelRowNum() == 4){
											if(!fixednextRow4){fixednextRow4 = true;%>
												</tr><tr>
											<%}%>
											  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>		
										<%}else if(columnHeadersVb.getLabelRowNum() == 5){
											if(!fixednextRow5){fixednextRow5 = true;%>
												</tr><tr>
											<%}%>
											  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>		
										<%}else if(columnHeadersVb.getLabelRowNum() == 6){
											if(!fixednextRow6){fixednextRow6 = true;%>
												</tr><tr>
											<%}%>
											  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>
										<%}else if(columnHeadersVb.getLabelRowNum() == 7){
											if(!fixednextRow7){fixednextRow7 = true;%>
												</tr><tr>
											<%}%>
										<%}%>
									<% }fixedidx++; }%>
									<%}%>
							</tr>		
							<% if(reportsWriterVb.getLabelRowCount() >1) {
								for(int r=1; r< reportsWriterVb.getLabelRowCount(); r++){
							%>
							<tr></tr>
							<%}}%>								
						</thead>
						<tbody>
						  <% 
								DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
								DocumentBuilder db = dbf.newDocumentBuilder();
								InputStream is = new ByteArrayInputStream(reportData.getBytes("UTF-8"));
								org.w3c.dom.Document dom = db.parse(is);
								org.w3c.dom.Element docEle = dom.getDocumentElement();
								
								NodeList nl = docEle.getElementsByTagName("tableRow");
								if(nl != null && nl.getLength() > 0) {
									  for(int loopCnt = 0 ; loopCnt < nl.getLength();loopCnt++) {
										  Element el = (Element)nl.item(loopCnt);
										  NodeList ncl  = el.getChildNodes();
										  NodeList formatTypeNodes = el.getElementsByTagName("formatType"); 
										  NodeList headerTextNodes = el.getElementsByTagName("headerText"); 
						
											String color="";
											String formatType = "";
											String headerText = "";
											String fontWeight="font-weight:normal;";
											if(headerTextNodes != null && headerTextNodes.item(0) != null)
											   headerText = headerTextNodes.item(0) == null || headerTextNodes.item(0).getFirstChild() == null? "":headerTextNodes.item(0).getFirstChild().getNodeValue();
											if(formatTypeNodes != null && formatTypeNodes.item(0) != null)
											   formatType = formatTypeNodes.item(0) == null || formatTypeNodes.item(0).getFirstChild() == null? "":formatTypeNodes.item(0).getFirstChild().getNodeValue();
											
											if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
											   fontWeight="font-weight:bold;";
										    }else{
										       fontWeight="font-weight:normal;";
										    }
											if("B".equalsIgnoreCase(formatType)){
											   color="background-color:#FFF;";
											}
											%>
									  	  <%if("H".equalsIgnoreCase(formatType)){%>
											<tr style="background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;">
												<%if(columnHeaders != null){ 
													int loopCount = 0;
													for(ColumnHeadersVb columnHeadersVb:columnHeaders){
														if(loopCount < reportsWriterVb.getCaptionLabelColCount()){
															if(columnHeadersVb.getCaption().contains(",")){
															     String[] parts = columnHeadersVb.getCaption().split(",");
															     columnHeadersVb.setCaption(parts[1]);
															}
															if( "DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
																|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
																|| "DD_KEY_LABEL".equalsIgnoreCase(columnHeadersVb.getCaption())
																|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
																continue;
															}%>
														<td class='scrollable' style="white-space:nowrap;"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></td> 
												 <% } loopCount++; }%>
												<%}%>
											</tr>
											
									   <%}else if("HT".equalsIgnoreCase(formatType) || "FHT".equalsIgnoreCase(formatType)){%>
								  			 <tr style="background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;">
								  		 		<%
								  		 			String cellValue1 ="";
								  		 			for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
														Element el1= (Element)ncl.item(loopCount);
														if(el1 != null && ("formatType".equalsIgnoreCase(el1.getNodeName()) || "headerText".equalsIgnoreCase(el1.getNodeName()))){
															continue;
														}
												    	cellValue1 = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();%>
												<%}%>  
												<td  class='scrollable' style="white-space:nowrap;text-align:left;padding-left: 10px !important;"   colspan="<%=reportsWriterVb.getCaptionLabelColCount()%>"><%=headerText%></td>
										 	</tr>
										 	
											<tr style="background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;">
												<%if(columnHeaders != null){ 
													int loopCount = 0;
													for(ColumnHeadersVb columnHeadersVb:columnHeaders){
														if(loopCount < reportsWriterVb.getCaptionLabelColCount()){
															if(columnHeadersVb.getCaption().contains(",")){
														     String[] parts = columnHeadersVb.getCaption().split(",");
														     columnHeadersVb.setCaption(parts[1]);
															}
															if("DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
																|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
																|| "DD_KEY_LABEL".equalsIgnoreCase(columnHeadersVb.getCaption())
																|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
																continue;
															}
												  %>
													<td class='scrollable' style="white-space:nowrap;"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></td> 
												 <%} loopCount++; }%>
												 <%}%>
											</tr>
									   <%}%>	
									   	
									   <% if(!"FHT".equalsIgnoreCase(formatType)){%>
											<tr style="<%=fontWeight%><%=color%>" data-formatType="<%=formatType%>">
											   <%
												int loopCountData = 0;
												 for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
													 if(loopCountData < reportsWriterVb.getCaptionLabelColCount()){
														Element el1= (Element)ncl.item(loopCount);
														if(el1 != null && ("formatType".equalsIgnoreCase(el1.getNodeName()) || "headerText".equalsIgnoreCase(el1.getNodeName()))){
															continue;
														}
														String cellValue = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
														if("TRIALBAL".equalsIgnoreCase(cellValue)){
														}
														String align="text-align:left;";
														if(("DD_KEY_LABEL".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) ||  "DD_KEY_ID".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) || "DD_KEY_VALUE".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) || "DD_KEY_LABEL".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) || "Sort_Field".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption())) != true){
														     if(!"T".equalsIgnoreCase(columnHeaders.get(loopCount).getColType())){
															       align="text-align:right;";
														     }else{
														    	  align="text-align:left;";
														     }
														     if(reportsWriterVb.isDrillFlag() == true){
														       	 Element elddkeycheck=(Element)ncl.item(ncl.getLength()-2);
																 String cellDDKeyCheck = elddkeycheck == null || elddkeycheck.getFirstChild() == null? "":elddkeycheck.getFirstChild().getNodeValue();
														    	 %>
															     <td class='scrollable' style="white-space:nowrap;<%=align%>" nowrap> 
															    	<%if(ValidationUtil.isValid(cellDDKeyCheck)){
															    	%>
															    		<a href="#" class="gridAnchor" <%if(ValidationUtil.isValid(cellDDKeyCheck)){%> onclick="listClickHandlerDD(this,'#reptTable<%=reportsWriterVb.getReportId()%>','drillDownData<%=reportsWriterVb.getReportId()%>',<%=prompts.size()%>)" <%}%>  > <%=cellValue%></a>
															     	<%}else{
															     	%>	
															    		<%=cellValue%>
															    	<%}%>
														     </td>    
														    <%}else{ %> 
														   		 <td class='scrollable' style="white-space:nowrap;<%=align%>" nowrap><%=cellValue%></td>  
														    <%}%>  
													  <%}else{
														if("Sort_Field".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) != true){
															%>
															<input data-inputlabel ="<%=columnHeaders.get(loopCount).getCaption()%>" type="hidden" value="<%=cellValue%>"/>
													<%}}%>  
												 <%}else{
													 Element el1= (Element)ncl.item(loopCount);
														if(el1 != null && ("formatType".equalsIgnoreCase(el1.getNodeName()) || "headerText".equalsIgnoreCase(el1.getNodeName()))){
															continue;
														}
														String cellValue = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
														 if(("DD_KEY_LABEL".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) || "DD_KEY_ID".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) ||  "DD_KEY_VALUE".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption())) && "Sort_Field".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) != true){
													%>
													<input data-inputlabel ="<%=columnHeaders.get(loopCount).getCaption()%>" type="hidden" value="<%=cellValue%>"/>
												 <%}}loopCountData++; }%>
											</tr>
									 <%}%>
							 <%}}%>
						
						</tbody>
					</table>
					
				</div>
				<div class="clonedFThead">
					<table>
						<thead></thead>
					</table>
				</div>
			</div>
		</div>
	</div>
	<div class="pull-left right-content">
		<div class="scrollContent table-responsive" id="scrollContent<%=reportsWriterVb.getReportId()%>">
			<div class="scrollDiv">
				<div>
					<table id="scrollData" class="scrollData">
						<thead>
							<tr>
							 <%
							 boolean chnextRow = false;
							 boolean chnextRow3 = false;
							 boolean chnextRow4 = false;
							 boolean chnextRow5 = false;
							 boolean chnextRow6 = false;
							 boolean chnextRow7 = false;
							 int tdCntData=0;
							 if(columnHeaders != null){
								 int chidx = 0;
								 for(ColumnHeadersVb columnHeadersVb:columnHeaders){
									if(columnHeadersVb.getCaption().contains(",")){
									     String[] parts = columnHeadersVb.getCaption().split(",");
									     columnHeadersVb.setCaption(parts[1]);
									}
									if( "DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
											|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
											|| "DD_KEY_LABEL".equalsIgnoreCase(columnHeadersVb.getCaption())
											|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
											continue;
									}
									int k = reportsWriterVb.getCaptionLabelColCount();
									if(chidx >= k){
									if(columnHeadersVb.getLabelRowNum() == 1){%>
										<th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>
									<%}else if(columnHeadersVb.getLabelRowNum() == 2){ 
										if(!chnextRow){chnextRow = true;%>
											</tr><tr>
										<%}%>
										  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>
									<%}else if(columnHeadersVb.getLabelRowNum() == 3){
										if(!chnextRow3){chnextRow3 = true;%>
											</tr><tr>
										<%}%>
										  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>		
									<%}else if(columnHeadersVb.getLabelRowNum() == 4){
										if(!chnextRow4){chnextRow4 = true;%>
											</tr><tr>
										<%}%>
										  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>		
									<%}else if(columnHeadersVb.getLabelRowNum() == 5){
										if(!chnextRow5){chnextRow5 = true;%>
											</tr><tr>
										<%}%>
										  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>		
									<%}else if(columnHeadersVb.getLabelRowNum() == 6){
										if(!chnextRow6){chnextRow6 = true;%>
											</tr><tr>
										<%}%>
										  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowSpanNum()%>" colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th>
									<%}else if(columnHeadersVb.getLabelRowNum() == 7){
										if(!chnextRow7){chnextRow7 = true;%>
											</tr><tr>
										<%}%>
									<%}%>
								<%} chidx++; }%>
							 <%}%>
						    </tr>
						  </thead>
					 	  <tbody>
					 	  <% 
					 	         if(nl != null && nl.getLength() > 0) {
									  for(int loopCnt = 0 ; loopCnt < nl.getLength();loopCnt++) {
										  Element el = (Element)nl.item(loopCnt);
										  NodeList ncl  = el.getChildNodes();
										  NodeList formatTypeNodes = el.getElementsByTagName("formatType"); 
										  NodeList headerTextNodes = el.getElementsByTagName("headerText"); 
						
											String color="";
											String formatType = "";
											String headerText = "";
											String fontWeight="font-weight:normal;";
											if(headerTextNodes != null && headerTextNodes.item(0) != null)
											   headerText = headerTextNodes.item(0) == null || headerTextNodes.item(0).getFirstChild() == null? "":headerTextNodes.item(0).getFirstChild().getNodeValue();
											if(formatTypeNodes != null && formatTypeNodes.item(0) != null)
											   formatType = formatTypeNodes.item(0) == null || formatTypeNodes.item(0).getFirstChild() == null? "":formatTypeNodes.item(0).getFirstChild().getNodeValue();
											
											if("S".equalsIgnoreCase(formatType) || "G".equalsIgnoreCase(formatType)){
											   fontWeight="font-weight:bold;";
										    }else{
										       fontWeight="font-weight:normal;";
										    }
											if("B".equalsIgnoreCase(formatType)){
											   color="background-color:#FFF;";
											}
											%>
									  	  <%if("H".equalsIgnoreCase(formatType)){%>
											<tr style="background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;">
												<%if(columnHeaders != null){ 
													int loopCount = 0;
													for(ColumnHeadersVb columnHeadersVb:columnHeaders){
														if(loopCount < reportsWriterVb.getCaptionLabelColCount()){%>
														
													    <%}else{
												 			if(columnHeadersVb.getCaption().contains(",")){
															   String[] parts = columnHeadersVb.getCaption().split(",");
															   columnHeadersVb.setCaption(parts[1]);
															}
															if( "DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
																|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
																|| "DD_KEY_LABEL".equalsIgnoreCase(columnHeadersVb.getCaption())
																|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
																continue;
															}%>
														<td class='scrollable' style="white-space:nowrap;"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></td> 
												 <%	} loopCount++; }%>
												<%}%>
											</tr>
											
									   <%}else if("HT".equalsIgnoreCase(formatType) || "FHT".equalsIgnoreCase(formatType)){%>
								  		  <tr style="background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;">
								  		 		<%
								  		 			String cellValue1 ="";
														int loopCountData = 0;
										  		 	for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
														 if(loopCountData < reportsWriterVb.getCaptionLabelColCount()){%>
														 
													 <%}else{
															Element el1= (Element)ncl.item(loopCount);
															if(el1 != null && ("formatType".equalsIgnoreCase(el1.getNodeName()) || "headerText".equalsIgnoreCase(el1.getNodeName()))){
																continue;
															}
															 cellValue1 = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();%>
														 <td style="white-space:nowrap;text-align:left;padding-left: 10px !important;" colspan="<%=tdCntData%>"></td>
													 <%} loopCountData++; }%> 
											</tr>
										 	
										 	<tr style="background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;">
												<%if(columnHeaders != null){ 
													int loopCount = 0;
													for(ColumnHeadersVb columnHeadersVb:columnHeaders){
														if(loopCount < reportsWriterVb.getCaptionLabelColCount()){%>
														
														<%}else{
															if(columnHeadersVb.getCaption().contains(",")){
														     String[] parts = columnHeadersVb.getCaption().split(",");
														     columnHeadersVb.setCaption(parts[1]);
															}
															if("DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
																|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
																|| "DD_KEY_LABEL".equalsIgnoreCase(columnHeadersVb.getCaption())
																|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
																continue;
														}%>
													<td class='scrollable' style="white-space:nowrap;"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></td> 
												 <%} loopCount++; }%>
												 <%}%>
											</tr> 
									   <%}%>	
									   	
									   <% if(!"FHT".equalsIgnoreCase(formatType)){%>
											<tr style="<%=fontWeight%><%=color%>" data-formatType="<%=formatType%>">
											   <%
												int loopCountData = 0;
												 for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
													 if(loopCountData < reportsWriterVb.getCaptionLabelColCount()){%>
														 
													 <%}else{
														Element el1= (Element)ncl.item(loopCount);
														if(el1 != null && ("formatType".equalsIgnoreCase(el1.getNodeName()) || "headerText".equalsIgnoreCase(el1.getNodeName()))){
															continue;
														}
														String cellValue = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
														String align="text-align:left;";
														if(("DD_KEY_LABEL".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) ||  "DD_KEY_ID".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) || "DD_KEY_VALUE".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) || "Sort_Field".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption())) != true){
														     if(!"T".equalsIgnoreCase(columnHeaders.get(loopCount).getColType())){
															       align="text-align:right;";
														     }else{
														    	  align="text-align:left;";
														     }
														     if(reportsWriterVb.isDrillFlag() == true){
														    	 Element elddkeycheck=(Element)ncl.item(ncl.getLength()-2);
																 String cellDDKeyCheck = elddkeycheck == null || elddkeycheck.getFirstChild() == null? "":elddkeycheck.getFirstChild().getNodeValue();
														     %>
															     <td class='scrollable' style="white-space:nowrap;<%=align%>" nowrap> 
															     	<%if(ValidationUtil.isValid(cellDDKeyCheck)){%>
															    		<a href="#" class="gridAnchor" <%if(ValidationUtil.isValid(cellDDKeyCheck)){%> onclick="listClickHandlerDD(this,'#reptTable<%=reportsWriterVb.getReportId()%>','drillDownData<%=reportsWriterVb.getReportId()%>',<%=prompts.size()%>)" <%}%>  > <%=cellValue%></a>
															     	<%}else{%>	
															    		<%=cellValue%>
															    	<%}%>
															     </td>    
														    <%}else{ %> 
														   		 <td class='scrollable' style="white-space:nowrap;<%=align%>" nowrap><%=cellValue%></td>  
														    <%}%>  
													  <%}else{
														if("Sort_Field".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) != true){ 
														%>
															<input data-inputlabel ="<%=columnHeaders.get(loopCount).getCaption()%>" type="hidden" value="<%=cellValue%>"/>
													<%}}%>  
												 <%} loopCountData++; }%>
											</tr>
									 <%}%>
							 <%}}%>
					 	  </tbody>
					   </table>	
				 </div>
			   <div>
				  <div class="clonedThead">
					 <table><thead></thead></table>
			 	  </div>
			  </div>							
		 </div>
	   </div>
  </div>
</div>	
</div> 
	<%if (reportsWriterVb.getTotalRows()>1000){%>
		<div id="Above1000rows" style="margin-top:7px;text-align:left;">* Maximum of only 1000 rows displayed. Use export option for the complete list.</div>
	<%}%>
</div>
<% if(reportsWriterVb.isDrillFlag()){%>	
       <script>
		 function listClickHandlerDD (el,repTablVar,repDDVar,offSet) {
			 document.getElementById('hiddtxtDDExport').value='';
			 document.getElementById('hiddtxtErrorCodeR').value ='';
			 document.getElementById('hiddtxtDDExport').value='1';
			 	var $tr = $($(el).parent().parent());

			 	
				var ddKeyId= $tr.find('input:eq(0)').val();
				var  ddKeyValue= $tr.find('input:eq(1)').val();
	 				if(!stringHasValue(ddKeyValue)){
	 					ddKeyValue=$(el).text();
	 				}
				 var ddKeyLabel= $tr.find('input:eq(2)').val();
	 				if(!stringHasValue(ddKeyLabel)){
	 					var ddKeyLabel=$(el).parents('table').find('th').eq($(el).parent().index()).text().trim();
	 				}
	 				var queryString = 'promptId1=PR043&promptType1=COMBO&promptString1=Legal Vehicle&promptId1.selectedValue1.field1='+legalVehcile+'&promptId1.selectedValue1.field2='+$('.promptRowL > div:eq(0) > .cont').text();
	 				var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	 			    queryString = queryString +'&promptId2=PRDYN002&promptType2=COMBO&promptString2=Frequency&promptId2.selectedValue1.field1='+freQuency+'&promptId2.selectedValue1.field2='+$('.promptRowL > div:eq(1) > .cont').text();
	 			    queryString = queryString +'&promptId3=PRDYN001&promptType3=COMBO&promptString3=ADF Date&promptId3.selectedValue1.field1='+adfDate+'&promptId3.selectedValue1.field2='+$('.promptRowL > div:eq(2) > .cont').text();
	 			    queryString = queryString +'&promptId4=&promptType4=COMBO&promptString4='+ddKeyLabel+'&promptId4.selectedValue1.field1='+ddKeyId+'&promptId4.selectedValue1.field2='+ddKeyValue;
	 			    queryString = queryString +'&htxtoffset='+offsetcount+'&scalingFactor='+'1'+'&reportId='+'ACQALERT11'+'&drillDownId=&procedure1='+'PR_RS_ACQALERT11'+'&reportTitle='+'Acquisition Status Report'+'&orientation='+'L'+'&labelRowCount='+'1'+'&labelColCount='+'4'
	 			    queryString=queryString+'&csrfPreventionSalt='+saltToken;
	 		    
	 			   fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'AdfReportDisplay.html?', 
	 			 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 			 	  //async: false,
	 			      cache: false,
	 			 	  data: queryString,
	 			 	  beforeSend: function (){
	 			     	showProgressBar();							     			
	 		 	 	  },complete: function (){

	 		 	 	 	 if ($('.dPanelRight').length > 0){	
	 			       		setTimeout(function(){
	 			           		$('.dPanelRight').css('height', 'auto');
	 			           	}, 1000);
	 			       	  }		            	
	 			       	  if ($('.dPanelLeft').length > 0){	
	 			       		setTimeout(function(){
	 			           		$('.dPanelLeft').css('height', 'auto');
	 			           	}, 1000);
	 			       	  }
	 			       	reptWin.show(this);
	 			       	
	 			       	var layerWidth=$('.viewRept_bottom').width();
	 			  	    var layerHeight=$('.viewRept_bottom').height();
	 			        var myHeight=window.innerHeight;
	 		  			var minusHeight=myHeight-60;
	 		  			var minusHeight1=myHeight-100;
	 			     	var REPID=$('.reptsd').attr('id');
	 		     	    var REPHT=minusHeight+"px";
	 		     	   
	 		     	   $('#'+REPID+'').removeAttr('style');
	 		           $('.reptsd').css('left','0px');
	 		           $('.reptsd').css('top','20px');
	 		           $('.reptsd').css('position','absolute');
	 		           $('.reptsd').css('z-index','9993');
	 		           $('.reptsd').css('width','96%');
	 		           $('.reptsd').css('margin','0 2%');
	 		           $('.reptsd').css('text-align','center');
	 		           $('.reptsd').css('height',REPHT);
	 		       	    var minusHeight1=myHeight-100;
	 			     	var REPCONHT=minusHeight1+"px";
	 			  		var REPCONID=$('.reptChildPopup').parent().attr('id')
	 			        $('#'+REPCONID+'').css('height',REPCONHT);

	 			  		 listReportPromptAlignment('ACQALERT11');
	 					 alignedTable('ACQALERT11');
	 					  
	 					 var REPPROMCONID=$('#rept_popup').parent().attr('id');
	 		         	  $('#'+REPPROMCONID+'').css('height','auto');
	 		    		  setTimeout(function(){
	 		    			 if($('div.msgBox').length > 0){
	 		    				$('.reptsd').css('z-index','200');
	 		    				$('.promptPopupWindow').css('z-index','100');
	 		    				$('input.msgButton').on('click',function(){
	 			     				if(document.getElementById('dialog').length > 0){
	 			     					document.getElementById('dialog').style.display = 'none';
	 									document.getElementById('dialog_overlay').style.display = 'none';
	 				     			 }
	 		    					$('.reptsd').css('z-index','9993');
	 		    					$('.promptPopupWindow').css('z-index','9993');
	 		    				 });
	 		    			   } 
	 		    	   	  }, 500);
	 		    		 $('.exportButtonsHbox').attr('id', 'drillDown');
	 		    		 setTimeout(function(){hideProgressBar();},1000);
	 				  },success: function (output){
	 			         if (output != "" && output != "0"){
	 			        	 var el = document.createElement( 'div' );
	 			             el.innerHTML = output;
	 			             	 
	 		             	$('#popupDivs').append("<div id='ACQALERT11' class='reptChildPopup x-hidden'></div>");
	 			            $('#ACQALERT11').html(output);
	 			         }else{
	 			         	$('#popupDivs').append("<div id='ACQALERT11' class='reptChildPopup x-hidden'></div>");
	 			             $('#ACQALERT11').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	 			         }
	 					}
	 				}); 
	 			if((screen.availHeight || screen.height-30) <= window.innerHeight) {
	 		 		 var myHeight=screen.availHeight-100;
	 		  	 }else{
	 			     var myHeight=screen.availHeight-200;
	 		  	 }
	 		 	 
	 				var headerHeight=$('#adminheader').height();
	 				var minusHeight=myHeight-headerHeight;	
	 				 reptWin = new Ext.Window({
	 			   	   constrain:true,
	 			       closeAction: 'hide',
	 			       title: 'Acquisition Status Report',
	 			       contentEl: "ACQALERT11",
	 			       resizable: false,
	 			       cls :'reptsd',
	 			       height:minusHeight+"px",
	 			       bodyStyle:'padding:10px;',
	 			       layout: 'fit',
	 			       plain: true,
	 			       modal: true,
	 			       hideMode:"offsets",
	 			       listeners:{
	 			    	   beforeshow : function(){
	 		           		var myHeightPOP=window.innerHeight;
	 		         			var minusHeightPOP1=myHeightPOP-100;
	 		         			var viewRept_topPOP1=$("div#ACQALERT11 >div.viewRept_top").height();
	 		         			var exportButtonsHboxPOP1=$("div#ACQALERT11 >div.exportButtonsHbox").height();
	 							var viewRept_bottomPOP1=minusHeightPOP1-viewRept_topPOP1-exportButtonsHboxPOP1-50+"px";
	 		         			$("div#ACQALERT11 >div.viewRept_bottom").height(viewRept_bottomPOP1);
	 			    	   },hide:function(){ 
	 			    		   var reptWinid=$(this).attr('id');
	 			            	reptWin.destroy();
	 			            	$('#'+reptWinid+'').remove();
	 			            	$('#ACQALERT11').remove();
	 			            	/* eval("delete data"+"ACQALERT11");
	 			            	if('ACQALERT11' != "null"){
	 				            	eval("delete drillDownData"+"ACQALERT11"); 
	 				            } */
	 				    }
	 			      }
	 			 }); 
			 
		    } 
		    
	</script>
<%}%> 
<%}%>
<script> 
$(document).ready(function(){
	$('img#btnExl').attr("disabled", true);	
	$('img#btnCsv').attr("disabled", true);
	
	$('img#btnExl').css('cursor','default');	
	$('img#btnCsv').css('cursor','default');
		
	setTimeout(function(){
		if($('div.msgBox').length > 0){
			$('.reptsd').css('z-index','200');
			$('.promptPopupWindow').css('z-index','100');
			$('input.msgButton').on('click',function(){
				$('.reptsd').css('z-index','9993');
				$('.promptPopupWindow').css('z-index','9993');
				 document.getElementById('dialog').style.display = 'none';
				 document.getElementById('dialog_overlay').style.display = 'none';
			});
		} 
   }, 100);
})
var errCode ='<%=result.getErrorCode()%>';
document.getElementById('hiddtxtErrorCodeR').value=errCode;

if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
	$('img#btnExl').removeAttr('disabled');	
	$('img#btnCsv').removeAttr('disabled');
	$('img#btnExl').css('cursor','pointer');	
	$('img#btnCsv').css('cursor','pointer');
	$("img#btnExl").css("opacity", "1.0");
	$("img#btnCsv").css("opacity", "1.0");
 }else if(errCode == 20 && $('.viewRept_bottom').children().length < 0){
    $('img#btnExl').attr('disabled', true);
    $('img#btnCsv').attr('disabled', true);
	$('img#btnExl[disabled]').css('cursor','default');	
	$('img#btnCsv[disabled]').css('cursor','default');
	$("img#btnExl[disabled]").css("opacity", "0.5");
	$("img#btnCsv[disabled]").css("opacity", "0.5");
    $('img#btnExl[disabled]').off("click");
    $('img#btnCsv[disabled]').off("click");
}else if(errCode == 41 && $('.viewRept_bottom').children().length < 0){
    $('img#btnExl').attr('disabled', true);
    $('img#btnCsv').attr('disabled', true);
	$('img#btnExl[disabled]').css('cursor','default');	
	$('img#btnCsv[disabled]').css('cursor','default');
	$("img#btnExl[disabled]").css("opacity", "0.5");
	$("img#btnCsv[disabled]").css("opacity", "0.5");
    $('img#btnExl[disabled]').off("click");
    $('img#btnCsv[disabled]').off("click");
}else if(errCode != 1){
    $('img#btnExl').attr('disabled', true);
    $('img#btnCsv').attr('disabled', true);
	$('img#btnExl[disabled]').css('cursor','default');	
	$('img#btnCsv[disabled]').css('cursor','default');
	$("img#btnExl[disabled]").css("opacity", "0.5");
	$("img#btnCsv[disabled]").css("opacity", "0.5");
    $('img#btnExl[disabled]').off("click");
    $('img#btnCsv[disabled]').off("click");
}


//---------------------------

$('#btnExl').on('click',function(){
	 reportId = $(this).attr("data-reportid");
	 if(reportId == "ACQALERT11"){
		 offsetcount ="4";
	  }else{
		  offsetcount ="3";
	  }
	var coLeDesc=$('.promptRowL > div:eq(0) > .cont').text();
 	var getleData=coLeDesc.split("-");
    var leBookShortDesc="";
    	if(stringHasValue(getleData[2])){
    		leBookShortDesc=getleData[2].replace(/\s+/g, "");
    	}
   	var getadfDate=adfDate.split(",");
    var country = document.getElementById('txtCountry').value;	
	var displayName= country+getleData[1].trim()+"_"+leBookShortDesc+"_"+freQuency+"_"+getadfDate[0];
 	var reportTitle=$('.reportTitle').html();
 	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
 	
 	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	     url: 'AdfListReportXls.html', 
	     type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	     data: {displayName:displayName,promptId1:'PR043',promptType1:'COMBO',promptString1:'Legal Vehicle',promptId1selectedValue1field1:legalVehcile,promptId1selectedValue1field2:$('.promptRowL > div:eq(0) > .cont').text(),promptId2:'PRDYN002',promptType2:'COMBO',promptString2:'Frequency',promptId2selectedValue1field1:freQuency,promptId2selectedValue1field2:$('.promptRowL > div:eq(1) > .cont').text(),promptId3:'PRDYN001',promptType3:'COMBO',promptString3:'ADF Date',promptId3selectedValue1field1:adfDate,promptId3selectedValue1field2:$('.promptRowL > div:eq(2) > .cont').text(),promptId4:'',promptType4:'COMBO',promptString4:drillDownType,promptId4selectedValue1field1:drillDownId,promptId4selectedValue1field2:drillDownValue,htxtoffset:offsetcount,scalingFactor:'1',reportId:reportId,drillDownId:'ACQALERT11',procedure1:'PR_RS_'+reportId+'',reportTitle:reportTitle,orientation:'L',labelRowCount:'1',labelColCount:'7',csrfPreventionSalt:saltToken},
	    cache: false,
	    beforeSend: function (){
	     showProgressBar();
	    },
	    complete: function (){
	     hideProgressBar();
	    },
	    success: function (data, textStatus ){
	        var fileName = displayName+".xlsx";
	        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
	        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
	       $.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
			    type:"error"
			});
	    }  
	 }); 		 
});

//---------------------------
$('#btnCsv').on('click',function(){
	 reportId = $(this).attr("data-reportid");
	 if(reportId == "ACQALERT11"){
		 offsetcount ="4";
	  }else{
		  offsetcount ="3";
	  }
	  var coLeDesc=$('.promptRowL > div:eq(0) > .cont').text();
	  var getleData=coLeDesc.split("-");
	  var leBookShortDesc="";
	      if(stringHasValue(getleData[2])){
	    	 leBookShortDesc=getleData[2].replace(/\s+/g, "");
	      }
	  var getadfDate=adfDate.split(",");
	  var country = document.getElementById('txtCountry').value;	
	  var displayName= country+getleData[1].trim()+"_"+leBookShortDesc+"_"+freQuency+"_"+getadfDate[0];
	 var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "AdfListReportCsv.html",
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    /* async: false, */
	    cache: false,
		data: {displayName:displayName,promptId1:'PR043',promptType1:'COMBO',promptString1:'Legal Vehicle',promptId1selectedValue1field1:legalVehcile,promptId1selectedValue1field2:$('.promptRowL > div:eq(0) > .cont').text(),promptId2:'PRDYN002',promptType2:'COMBO',promptString2:'Frequency',promptId2selectedValue1field1:freQuency,promptId2selectedValue1field2:$('.promptRowL > div:eq(1) > .cont').text(),promptId3:'PRDYN001',promptType3:'COMBO',promptString3:'ADF Date',promptId3selectedValue1field1:adfDate,promptId3selectedValue1field2:$('.promptRowL > div:eq(2) > .cont').text(),promptId4:'',promptType4:'COMBO',promptString4:drillDownType,promptId4selectedValue1field1:drillDownId,promptId4selectedValue1field2:drillDownValue,htxtoffset:offsetcount,scalingFactor:'1',reportId:reportId,drillDownId:'ACQALERT11',procedure1:'PR_RS_'+reportId+'',reportTitle:displayName,orientation:'L',labelRowCount:'1',labelColCount:'7',csrfPreventionSalt:saltToken},
	    beforeSend: function (){
	     	showProgressBar();
	    },complete: function (){
	     	hideProgressBar();
	    },success: function (data, textStatus ){
	        var fileName = displayName+".csv";
	        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
	        var myWindow =window.open("ExportXlsServlet?fileType=.csv&fileName="+encodeURIComponent(fileName)+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
	       $.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
			    type:"error"
			});
	    }  
	 }); 		 
});
</script>
