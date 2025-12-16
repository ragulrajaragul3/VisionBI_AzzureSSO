<%@page import="org.w3c.dom.Element"%>
<%@page import="org.w3c.dom.NodeList"%>
<%@page import="java.io.ByteArrayInputStream"%>
<%@page import="java.io.InputStream"%>
<%@page import="javax.xml.parsers.DocumentBuilder"%>
<%@page import="javax.xml.parsers.DocumentBuilderFactory"%>
<%@page import="com.google.common.base.Function"%>
<%@page import="org.w3c.dom.ls.LSInput"%>
<%@page import="javax.naming.spi.DirStateFactory.Result"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.vb.RsDashboardVb"%>
<%@page import="com.vision.vb.RsChartsVb"%>
<%@page import="org.springframework.util.StringUtils"%>
<%@page import="com.vision.vb.ColumnHeadersVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.PDFExportUtil"%>
<%@page import="com.vision.vb.PromptIdsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="taglib_includes.jsp"%>
<%@page import="com.vision.wb.ReportWriterWb"%>
<%@page import="com.vision.wb.DashboardWb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.util.ExcelExportUtil"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%!List<PromptIdsVb> prompts = null;
String actionType = "Clear";
ArrayList reportsArrayC = null;
ArrayList<ColumnHeadersVb> columnHeaders = null; 
ReportsWriterVb reportsWriterVb = null;
List<ReportStgVb> reportData = null;
ArrayList<ReportsWriterVb> listReportWriter = new ArrayList<ReportsWriterVb>();
RsDashboardVb rsDashboardVb = null;
ExceptionCode exceptionCode = null;
int tabCount = 0;
String fcChartType;%>
<%if(request.getAttribute("DashboardPageLoadValues") != null){
	exceptionCode = (ExceptionCode)request.getAttribute("DashboardPageLoadValues");
	prompts = (List<PromptIdsVb>)request.getAttribute("prompts");
	reportsWriterVb = (ReportsWriterVb)exceptionCode.getOtherInfo();
	listReportWriter = (ArrayList)reportsWriterVb.getChildren();
	tabCount = listReportWriter.size();
	System.out.println("listReportWriter::"+listReportWriter.size());
	System.out.println("Reprot Id : "+reportsWriterVb.getReportId());
}
String Orientation = reportsWriterVb.getOrientation();
%>
<script>
var tabId = "<%=reportsWriterVb.getReportId()%>";
var tabCount = "<%=tabCount%>";
</script>
<!-- For Onclick report genarate  part II--> 
 <!--[if IE]>
 <script type="text/javascript" src="js/flashcanvas.js"></script>
 <![endif]-->
<script type="text/javascript" src="js/rgbcolor.js"></script>  
<script type="text/javascript" src="js/canvg.js"></script>
<script type="text/javascript" src="js/html2canvas.js"></script>
<script type="text/javascript" src="js/jquery.plugin.html2canvas.js"></script>
<!-- For Onclick report genarate --> 
<style>
<!--
.dPanelLeft{
	float:left;
	width:48%;
	/* border: 1px solid #999; */
	padding:8px;
	box-shadow: 0px 0px 5px 2px lightgrey;
	-webkit-box-shadow: 0px 0px 5px 2px lightgrey;
	-moz-box-shadow: 0px 0px 5px 2px lightgrey;
	-ms-box-shadow: 0px 0px 5px 2px lightgrey;
}
.dPanelRight{
	/* border: 1px solid #999; */
	padding:8px;
	box-shadow: 0px 0px 5px 2px lightgrey;
	-webkit-box-shadow: 0px 0px 5px 2px lightgrey;
	-moz-box-shadow: 0px 0px 5px 2px lightgrey;
	-ms-box-shadow: 0px 0px 5px 2px lightgrey;
}
.dPanelTop{
	overflow: hidden;
	padding:5px;
}
.dPanelBottom{
	margin-top:15px;
	overflow: hidden;
	padding:5px;
}
.dashboardPanelHeader{
	padding-bottom:10px;
	font-weight:bold;
	color:#6baa01;
}
.dashboardTable {
	margin:0 auto;padding:0px;
	max-width:100%;
	overflow:auto;
	border:none;
	-moz-border-radius-bottomleft:0px;
	-webkit-border-bottom-left-radius:0px;
	border-bottom-left-radius:0px;
	
	-moz-border-radius-bottomright:0px;
	-webkit-border-bottom-right-radius:0px;
	border-bottom-right-radius:0px;
	
	-moz-border-radius-topright:0px;
	-webkit-border-top-right-radius:0px;
	border-top-right-radius:0px;
	
	-moz-border-radius-topleft:0px;
	-webkit-border-top-left-radius:0px;
	border-top-left-radius:0px;
}.dashboardTable table{
    border-collapse: collapse;
        border-spacing: 0;
	width:100%;
	height:100%;
	margin:0px;padding:0px;
}.dashboardTable tr:last-child td:last-child {
	-moz-border-radius-bottomright:0px;
	-webkit-border-bottom-right-radius:0px;
	border-bottom-right-radius:0px;
}
.dashboardTable table tr:first-child td:first-child {
	-moz-border-radius-topleft:0px;
	-webkit-border-top-left-radius:0px;
	border-top-left-radius:0px;
}
.dashboardTable table tr:first-child td:last-child {
	-moz-border-radius-topright:0px;
	-webkit-border-top-right-radius:0px;
	border-top-right-radius:0px;
}.dashboardTable tr:last-child td:first-child{
	-moz-border-radius-bottomleft:0px;
	-webkit-border-bottom-left-radius:0px;
	border-bottom-left-radius:0px;
}
.dashboardTable tr:nth-child(odd){ background-color:#D8E4F4; }
.dashboardTable tr:nth-child(even)    { background-color:#ffffff; }.dashboardTable td{
	vertical-align:middle;
	border:1px solid #3D5C71;
	border-width:0px 1px 1px 0px;
	padding:3px 5px;
	color:#000000;
	white-space: pre;
}.dashboardTable tr:last-child td{
	border-width:0px 1px 0px 0px;
}.dashboardTable tr td:last-child{
	border-width:0px 0px 1px 0px;
}.dashboardTable tr:last-child td:last-child{
	border-width:0px 0px 0px 0px;
}
.dashboardTable tr th{
	background:-o-linear-gradient(bottom, #639EBD 5%, #bf5f00 100%);	
	background:-webkit-gradient( linear, left top, left bottom, color-stop(0.05, #639EBD), color-stop(1, #004E78) );
	background:-moz-linear-gradient( center top, #639EBD 5%, #004E78 100% );
	filter:progid:DXImageTransform.Microsoft.gradient(startColorstr="#639EBD", endColorstr="#004E78");	
	background: -o-linear-gradient(top,#639EBD,004E78);
	background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
	background-color:#004E78;
	border-bottom:1px solid #3D5C71;
	border-right:1px solid #3D5C71;
	text-align:center;
	/* font-size:10px; */
	font-family:Arial;
	font-weight:bold;
	color:#ffffff;
	padding:3px 5px;
}

.dashboardTable tr:first-child th:last-child{
  border-width:1px 0px;
}
.dashboardTable tr:hover td{
	background:-o-linear-gradient(bottom, #fff 5%, #BADDF0 100%);	background:-webkit-gradient( linear, left top, left bottom, color-stop(0.05, #fff), color-stop(1, #BADDF0) );
	background:-moz-linear-gradient( center top, #fff 5%, #BADDF0 100% );
	filter:progid:DXImageTransform.Microsoft.gradient(startColorstr="#fff", endColorstr="#bf5f00");	background: -o-linear-gradient(top,#ff7f00,BADDF0);
	background-color:#BADDF0;
}
.dashboardTable tr:first-child td:last-child{
	border-width:0px 0px 1px 1px;
}
.viewRept_bottom{
background-color:#fff !important;
background:#fff !important;
}
-->
</style>
<div class="viewRept_top">
	<div class="section group">
		<table style="width:100%; margin-top:5px; margin-bottom:5px;" border="0">
		  <tr>
		    <td style="width:6%"> <img id="img1" src="images/vision-logo.png" border="0">  </td>
		    <td style="width:90%">
		    <div class="CenterDiv">
				<p class="reportTitle" style="font-size:15px"><%=reportsWriterVb.getReportTitle()%></p>
				 <% if(prompts != null &&  prompts.size() > 0){
						int cnt = 1;
						String prvCtrl = "";
						String lbl="";
						boolean isRange = false;
						boolean isNewLabel = true;
						boolean isLastRangePrompt = false;%>
						<div class="promptTblHld">
							<table id="reptTableHeader" class="reptTableHeader<%=reportsWriterVb.getReportId()%>" style="height:100%; text-align: center; line-height:22px; font-weight: bold;" align="center">
								<tr>
						 			<td>	<div class="promptRowL">
									  <% for(PromptIdsVb promptIdsVbTemp12:prompts){
											if("HIDDEN".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())){
												cnt++;
												continue;
										}%>
										<%if(cnt==3){
											cnt = 1;
											if(!"RANGE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType()))%>
										<%}
										  if("COMBO".equalsIgnoreCase(promptIdsVbTemp12.getPromptType()) || "TREE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())|| promptIdsVbTemp12.getPromptType().indexOf("TEXT") >=0){%>
											<div class="promptDetails"><span class='lbl'><%=promptIdsVbTemp12.getPromptString() + " : "%></span> 
												 <span class='cont'><% String promptStrData = "";
													   if(promptIdsVbTemp12.getPromptType().indexOf("TEXT") >=0){
															promptStrData = promptIdsVbTemp12.getSelectedValue1().getField1();
													   }else{
														if(promptIdsVbTemp12.getSelectedValue1()!=null){
														   promptStrData = promptIdsVbTemp12.getSelectedValue1().getField2();
														}
													   }
													   prvCtrl = promptIdsVbTemp12.getPromptType();
													   isNewLabel = false;
													   isLastRangePrompt = false;%> <%=promptStrData%>
											     </span>
										   </div>
										<%}else if("RANGE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())){
											if(ValidationUtil.isValid(prvCtrl)){
												if(!isNewLabel && lbl != ""){
													lbl = lbl.trim();
												}
											 }%>
											 <div class="promptDetails">
											 	<div class="rangePrompt"><message:message code='enterrangeforAmountFrom' /> : <span style="font-weight:normal;"><%=promptIdsVbTemp12.getSelectedValue1().getField1()%> <message:message code='to' /> <%=promptIdsVbTemp12.getSelectedValue2().getField1()%></span></div>
											</div>
										<% isRange = true; isLastRangePrompt = true;
										  }else if("STRING".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())){%>
												<div><%=promptIdsVbTemp12.getPromptString()%></div>
										<%}else if("CALENDAR".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())){%>
											<div class="promptDetails"><span class='lbl'><%=promptIdsVbTemp12.getPromptString() + " : "%></span> 
												 <span class='cont'><% String promptStrData = "";
															promptStrData = promptIdsVbTemp12.getSelectedValue1().getField1();
													   prvCtrl = promptIdsVbTemp12.getPromptType();
													   isNewLabel = false;
													   isLastRangePrompt = false;%> <%=promptStrData%>
											     </span>
										   </div>
										<%}else if("MAGNIFIER".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())){%>
											<div class="promptDetails"><span class='lbl'><%=promptIdsVbTemp12.getPromptString() + " : "%></span> 
												 <span class='cont'><% String promptStrData = "";
															promptStrData = promptIdsVbTemp12.getSelectedValue1().getField1();
													   prvCtrl = promptIdsVbTemp12.getPromptType();
													   isNewLabel = false;
													   isLastRangePrompt = false;%> <%=promptStrData%>
											     </span>
										   </div>
										<%}else{%>
											<div><%=promptIdsVbTemp12.getPromptString() + " : " %> <%=promptIdsVbTemp12.getSelectedValue1().getField2() %></div>
												 <% prvCtrl = promptIdsVbTemp12.getPromptType();
													isNewLabel = false;
													isLastRangePrompt = false;
										}
										cnt++;
									 }%>
								 </div></td>
							  </tr>
							</table>
						 </div>
					<%}%>  
			   </div>
			 </td>		
			 <td style="width:4%" align="right">  <img id="img2" style="padding-right: 15px;" src="images/Sunoida.png" border="0"> </td>
		 </tr>
	 </table>
</div>
</div>
<div class="exportButtonsHbox">
	<div style="float:left;margin-top:3px;">
	 <message:message code="scalingfactor" /> :<span id="scalingFactorValue"><%=reportsWriterVb.getScalingFactor()%></span>
	 <input type="hidden" id="hiddenGetPagePrint" value="">	 
	 <input type="hidden" id="hiddenGetPrevHeightND1" value=""> 	 
	 <input type="hidden" id="hiddenGetPrevHeightND2" value="">
	 <input type="hidden" name="orientation" id="txtOrientation" value="<%=reportsWriterVb.getOrientation()%>">	 	 
	 <input type="hidden" id="textimgloading" value="">	
	</div>
	<div style="float:right;margin-top:2px;">
	<img style="padding-left:5px;cursor:pointer;" id="btnExl" data-reportid="<%=reportsWriterVb.getReportId()%>" class="excel" src="images/excel_icon.gif" title="<message:message code='excel' />"/>
<%-- 		 <img style="padding-left:5px;cursor:pointer;" id="btnExl" data-reportid="<%=reportsWriterVb.getReportId()%>" class="excel" src="images/excel_icon.gif" title="<message:message code='excel' />"/>	
		 <img style="padding-left:5px;cursor:pointer;" id="btnPdf" class="pdf" src="images/pdf_icon.gif" title="<message:message code='pdf' />"/> --%>
	</div>
</div>
<%if(exceptionCode.getErrorCode()!=1){%>
<script>
var getErrorMsg ='<%=exceptionCode.getErrorMsg()%>'; 
$.msgBox({
	title:"<message:message code='error' javaScriptEscape='true' />", 
	    content:getErrorMsg,
	    type:"error"
	});
</script>
<div id="reptPanelDashboard" class="viewRept_bottom" style="height:480px;"> 
</div>
<%}else if(exceptionCode.getErrorCode()==41){%>
<div class="viewRept_bottom" style="padding:0!important;height:480px;font-weight:bold;">
<%=exceptionCode.getErrorMsg()%>
</div>
<%}else if(exceptionCode.getErrorCode()==20){%>
<div class="viewRept_bottom" style="padding:0!important;height:480px;font-weight:bold;">
<%=exceptionCode.getErrorMsg()%>
</div>
<%}else{
int dblWidthCount=0;
int loopCount=0;
int panelCount=0;
int countY = 0;
int countN = 0;
int dashboardLoopCount = 0;
%>
<div id="reptPanelDashboard" class="viewRept_bottom" style="overflow:auto; background :#fff !important;">
	<div id="divTabs<%=reportsWriterVb.getReportId()%>">
	<%
	try{
		ArrayList<String> doubleWidthFlagList = new ArrayList<String>();
		ArrayList<String> reportTitleList = new ArrayList<String>();
		ArrayList<StringBuffer> reportDataList = new ArrayList<StringBuffer>();
		List<Object> dashBoardChilds = null;
		for(loopCount=0;loopCount<listReportWriter.size();loopCount++){
			ReportsWriterVb reportsWriterVbTemp=listReportWriter.get(loopCount);
			RsDashboardVb rasDashboardvbTemp1  = listReportWriter.get(loopCount).getDashboards();
			
			if(!"D".equalsIgnoreCase(reportsWriterVbTemp.getReportType())){
				if(listReportWriter.get(loopCount).getErrorStatus().equals("1")){
					continue;
				}else{
					panelCount++;
				}
				doubleWidthFlagList.add(rasDashboardvbTemp1.getDoubleWidthFlag());
				reportTitleList.add(listReportWriter.get(loopCount).getReportTitle());
				reportDataList.add(createDashboardComnents(listReportWriter, loopCount, false));
			}else{
				doubleWidthFlagList.add(rasDashboardvbTemp1.getDoubleWidthFlag());
				dashBoardChilds = dashboardList(reportsWriterVbTemp.getChildren());
			}
		 }
		if (doubleWidthFlagList.size() > 0){
			int otherThanDashBordCont = 0;
			for(int divLoopCount=0;divLoopCount<listReportWriter.size();divLoopCount++){
				int tabNewCnt=divLoopCount + 1;
				ReportsWriterVb reportsWriterVbTempVb=listReportWriter.get(divLoopCount);
//				System.out.println(divLoopCount+" : "+reportsWriterVbTempVb.getReportType());
			%>
			<div id="div<%=reportsWriterVbTempVb.getReportId()%>" class="x-hide-display" style="height: 520px; overflow: auto;">
				<%-- <%=reportDataList.get(divLoopCount)%> --%>
				<% if(!"D".equalsIgnoreCase(reportsWriterVbTempVb.getReportType())){ %>
				 <div id="DashboardContainer" class="class1" style="background:#fff !important;">
					<div class="dPanelTop">
						<div id="panel12" class="dPanelRight" style="width: 99.5%; float: right;">
							<%-- <div class="dashboardPanelHeader"><%=reportTitleList.get(otherThanDashBordCont)%></div> --%>
						         <%=reportDataList.get(otherThanDashBordCont)%>
						 </div>
					</div>	 
				</div>
				<%otherThanDashBordCont++;
				}else{ 
					//System.out.println("dashBoardChilds : "+dashBoardChilds.size());
					if(dashBoardChilds != null && dashBoardChilds.size() > 0){
						ArrayList<String> dbDoubleWidthFlagList = (ArrayList<String>) dashBoardChilds.get(0);
						ArrayList<String> dbReportTitleList = (ArrayList<String>) dashBoardChilds.get(1);
						ArrayList<StringBuffer> dbReportDataList = (ArrayList<StringBuffer>) dashBoardChilds.get(2);
//						System.out.println("333 : "+dbDoubleWidthFlagList.size());
						if (dbDoubleWidthFlagList.size() > 0){
							if ((!"".equalsIgnoreCase(dbDoubleWidthFlagList.get(0))) && (dbDoubleWidthFlagList.get(0)!=null) && dbDoubleWidthFlagList.size() == 1){%>
								<div id="DashboardContainer" class="class1" style="background:#fff !important;">
									 <div class="dPanelTop">
										  <div id="panel12" class="dPanelRight" style="width: 99.5%;;">
											   <div class="dashboardPanelHeader"><%=dbReportTitleList.get(0)%></div>
										       <%=dbReportDataList.get(0)%>
										       
										  </div>
									 </div>	 
								</div>
							<%}else{ 
								Set<String> unique = new HashSet<String>(dbDoubleWidthFlagList);
								for (String key : unique) {
									if("Y".equalsIgnoreCase(key)){
										countY = Collections.frequency(dbDoubleWidthFlagList, key);
									}else{
										countN = Collections.frequency(dbDoubleWidthFlagList, key);					
									}
								}
								dashboardLoopCount = (countY + (countN/2));
								if(dashboardLoopCount !=0 && dashboardLoopCount !='0'){
									if(dashboardLoopCount % 2 == 0){
										dashboardLoopCount = (dashboardLoopCount/2); // IF doubleWidthFlag Y comes 2 time in list then [dashboardLoopCount = 1] so [2Y = count1 and 4N = count1]	
									}else{
										dashboardLoopCount = (dashboardLoopCount/2)+1;
									}
									if(dashboardLoopCount==0){
										dashboardLoopCount = 1;
									}							
								}else{
									dashboardLoopCount = -1;
								}	
								
							    if(dashboardLoopCount > 0){
								  for(int widthloopCount=0;widthloopCount<=dashboardLoopCount-1;widthloopCount++){
									if(ValidationUtil.isValid(dbDoubleWidthFlagList) && dbDoubleWidthFlagList.size()>0 && ValidationUtil.isValid(dbDoubleWidthFlagList.get(0))){
										if(dbDoubleWidthFlagList.size() > 1 && ValidationUtil.isValid(dbDoubleWidthFlagList.get(1))){
										if(dbReportDataList.size() > 1 && dbDoubleWidthFlagList.get(0).equalsIgnoreCase(dbDoubleWidthFlagList.get(1)) && "Y".equalsIgnoreCase(dbDoubleWidthFlagList.get(0)) && "Y".equalsIgnoreCase(dbDoubleWidthFlagList.get(1))){
											%>
											<div id="DashboardContainer" class="class<%=widthloopCount%>" style="background:#fff !important;">
													<div class="dPanelTop">
														<div id="panel12" class="dPanelRight" style="width: 99.5%;;">
															<div class="dashboardPanelHeader"><%=dbReportTitleList.get(0)%></div>
														         <%=dbReportDataList.get(0)%>
														 </div>
													</div>	
													<div class="dPanelBottom">
														<div id="panel22" class="dPanelRight" style="width: 99.5%;;">
															<div class="dashboardPanelHeader"><%=dbReportTitleList.get(1)%></div>
															<%=dbReportDataList.get(1)%>
														</div>
													</div>
										<%
										dbReportTitleList.remove(1);
										dbReportTitleList.remove(0);
										dbDoubleWidthFlagList.remove(1);
										dbDoubleWidthFlagList.remove(0);
										dbReportDataList.remove(1);
										dbReportDataList.remove(0);
										%>
										 </div>
										
										<%}else{/* if item1 and item2 not same and not Y=Y then */
											if("Y".equalsIgnoreCase(dbDoubleWidthFlagList.get(0))){/* if item1 and item2 not same and not Y=Y then if item1 is Y then */
												 if(dbReportDataList.size() > 2 && (dbDoubleWidthFlagList.get(1)!=null) && (dbDoubleWidthFlagList.get(2)!=null)){%>
													  		<div id="DashboardContainer" class="class<%=widthloopCount%>" style="background:#fff !important;">
																<div class="dPanelTop">
																	<div id="panel12" class="dPanelRight" style="width: 99.5%;">
																		<div class="dashboardPanelHeader"><%=dbReportTitleList.get(0)%></div>
																	         <%=dbReportDataList.get(0)%>
																	  </div>
																</div>	
														        <div class="dPanelBottom">
														             <div id="panel12" class="dPanelLeft">
																		<div class="dashboardPanelHeader"><%=dbReportTitleList.get(1)%></div>
																	         <%=dbReportDataList.get(1)%>
																	  </div>
																	 <div id="panel22" class="dPanelRight" style="width:48%;float:right;">
																		<div class="dashboardPanelHeader"><%=dbReportTitleList.get(2)%></div>
																		<%=dbReportDataList.get(2)%>
																	 </div>
														       </div>
												    		</div>
													<%
													dbReportTitleList.remove(2);
													dbReportTitleList.remove(1);
													dbReportTitleList.remove(0);
													dbDoubleWidthFlagList.remove(2);
													dbDoubleWidthFlagList.remove(1);
													dbDoubleWidthFlagList.remove(0);
													dbReportDataList.remove(2);
													dbReportDataList.remove(1);
													dbReportDataList.remove(0);
												 }else{%>
								                   		<div id="DashboardContainer" class="class<%=widthloopCount%>" style="background:#fff !important;">
															<div class="dPanelTop">
																<div id="panel12" class="dPanelRight" style="width: 99.5%; ">
																	<div class="dashboardPanelHeader"><%=dbReportTitleList.get(0)%></div>
																         <%=dbReportDataList.get(0)%>
																 </div>
															</div>
												  		</div>
													<%
													dbReportTitleList.remove(0);
													dbDoubleWidthFlagList.remove(0);
													dbReportDataList.remove(0);
												 }
											}else if(dbReportDataList.size() > 2 && !"".equalsIgnoreCase(dbDoubleWidthFlagList.get(2)) && dbDoubleWidthFlagList.get(2)!=null && "Y".equalsIgnoreCase(dbDoubleWidthFlagList.get(2))){ %> 
											<!-- if iten1 N (not Y) and item3 is Y then item1 and item2 also N : (dbDoubleWidthFlagList = N , N ,Y) -->
												 <div id="DashboardContainer" class="class<%=widthloopCount%>" style="background:#fff !important;">
												     <div class="dPanelTop">
											              <div id="panel12" class="dPanelLeft">
															<div class="dashboardPanelHeader"><%=dbReportTitleList.get(0)%></div>
														         <%=dbReportDataList.get(0)%>
														 </div>
														 <div id="panel22" class="dPanelRight" style="width:48%;float:right;">
															<div class="dashboardPanelHeader"><%=dbReportTitleList.get(1)%></div>
															<%=dbReportDataList.get(1)%>
														 </div>
											       </div>
										         <div class="dPanelBottom">
														<div id="panel12" class="dPanelRight" style="width: 99.5%; ">
															<div class="dashboardPanelHeader"><%=dbReportTitleList.get(2)%></div>
														         <%=dbReportDataList.get(2)%>
														 </div>
													</div>
												</div>
											 <%
											 dbReportTitleList.remove(2);
											 dbReportTitleList.remove(1);
											 dbReportTitleList.remove(0);
											 dbDoubleWidthFlagList.remove(2);
											 dbDoubleWidthFlagList.remove(1);
											 dbDoubleWidthFlagList.remove(0);
											 dbReportDataList.remove(2);
											 dbReportDataList.remove(1);
											 dbReportDataList.remove(0);
										 
										}else{ 
										 /* if item1 not Y and item3 not Y then */
											if(dbReportDataList.size() > 3 && (!"".equalsIgnoreCase(dbDoubleWidthFlagList.get(0)) && dbDoubleWidthFlagList.get(0)!=null) && 
												(!"".equalsIgnoreCase(dbDoubleWidthFlagList.get(1)) && dbDoubleWidthFlagList.get(1)!=null) && 
												(!"".equalsIgnoreCase(dbDoubleWidthFlagList.get(2)) && dbDoubleWidthFlagList.get(2)!=null) && 
												(!"".equalsIgnoreCase(dbDoubleWidthFlagList.get(3)) && dbDoubleWidthFlagList.get(3)!=null)){ %>
											<!-- if (dbDoubleWidthFlagList = N , N ,N , N)  -->
											  <div id="DashboardContainer" class="class<%=widthloopCount%>" style="background:#fff !important;">
												     <div class="dPanelTop">
													             <div id="panel12" class="dPanelLeft">
																	<div class="dashboardPanelHeader"><%=dbReportTitleList.get(0)%></div>
																         <%=dbReportDataList.get(0)%>
																  </div>
																 <div id="panel22" class="dPanelRight" style="width:48%;float:right;">
																	<div class="dashboardPanelHeader"><%=dbReportTitleList.get(1)%></div>
																	<%=dbReportDataList.get(1)%>
																 </div>
													 </div>
													 <div class="dPanelBottom">
													             <div id="panel12" class="dPanelLeft">
																	<div class="dashboardPanelHeader"><%=dbReportTitleList.get(2)%></div>
																         <%=dbReportDataList.get(2)%>
																  </div>
																 <div id="panel22" class="dPanelRight" style="width:48%;float:right;">
																	<div class="dashboardPanelHeader"><%=dbReportTitleList.get(3)%></div>
																	<%=dbReportDataList.get(3)%>
																 </div>
												   </div>
													<%if(dbReportDataList.size()==5 && dbDoubleWidthFlagList.get(4)!=null){%>
													<div class="dPanelTop">
														<div id="panel12" class="dPanelRight" style="width: 99.5%; ">
															<div class="dashboardPanelHeader"><%=dbReportTitleList.get(4)%></div>
															<%=dbReportDataList.get(4)%>
														</div>
													</div>
													<%}%>
											 </div>	
											 <%if(dbReportDataList.size()==5 && dbDoubleWidthFlagList.get(4)!=null){
											 			dbReportTitleList.remove(4);
														dbDoubleWidthFlagList.remove(4);
														dbReportDataList.remove(4);
												}%>
											<%
											dbReportTitleList.remove(3);
											dbReportTitleList.remove(2);
											dbReportTitleList.remove(1);
											dbReportTitleList.remove(0);
											dbDoubleWidthFlagList.remove(3);
											dbDoubleWidthFlagList.remove(2);
											dbDoubleWidthFlagList.remove(1);
											dbDoubleWidthFlagList.remove(0);
											dbReportDataList.remove(3);
											dbReportDataList.remove(2);
											dbReportDataList.remove(1);
											dbReportDataList.remove(0);
											}else if(dbReportDataList.size() > 1 && (dbDoubleWidthFlagList.get(0)!=null) && (dbDoubleWidthFlagList.get(1)!=null)){ %> 
											<!-- if only 2 items (dbDoubleWidthFlagList = N , N)  -->
											 <div id="DashboardContainer" class="class<%=widthloopCount%>" style="background:#fff !important;">
											     <div class="dPanelTop">
												             <div id="panel12" class="dPanelLeft">
																<div class="dashboardPanelHeader"><%=dbReportTitleList.get(0)%></div>
															         <%=dbReportDataList.get(0)%>
															  </div>
															 <div id="panel22" class="dPanelRight" style="width:48%;float:right;">
																<div class="dashboardPanelHeader"><%=dbReportTitleList.get(1)%></div>
																<%=dbReportDataList.get(1)%>
															 </div>
												  </div> 
											</div>	
											<%
											dbReportTitleList.remove(1);
											dbReportTitleList.remove(0);
											dbDoubleWidthFlagList.remove(1);
											dbDoubleWidthFlagList.remove(0);
											dbReportDataList.remove(1);
											dbReportDataList.remove(0);
											}
										} 
									  } 
									}
									}
								}	/* <!-- End ForLoop  --> */
								
								/*Finally if anyone panel left*/
								
								if(dbReportDataList.size() == 1 && !"".equalsIgnoreCase(dbDoubleWidthFlagList.get(0)) && dbDoubleWidthFlagList.get(0)!=null && "N".equalsIgnoreCase(dbDoubleWidthFlagList.get(0))){
								%>
								<div id="missedDiv" style="display:none;">
									 <div class="dPanelBottom" >
											<div id="panel12" class="dPanelLeft" >
												<div class="dashboardPanelHeader"><%=dbReportTitleList.get(0)%></div>
											         <%=dbReportDataList.get(0)%>
											 </div>
									 </div>	
								</div>
								<%	
								}else if(dbReportDataList.size() == 1 && !"".equalsIgnoreCase(dbDoubleWidthFlagList.get(0)) && dbDoubleWidthFlagList.get(0)!=null && "Y".equalsIgnoreCase(dbDoubleWidthFlagList.get(0))){
								%>
									<div id="missedDiv" style="display:none;">
										 <div class="dPanelBottom" >
												<div id="panel12" class="dPanelRight" style="width: 99.5%; ">
													<div class="dashboardPanelHeader"><%=dbReportTitleList.get(0)%></div>
												         <%=dbReportDataList.get(0)%>
												 </div>
										 </div>	
									</div>
								<%}
								
							}else{
									 exceptionCode.setErrorCode(41);
									 if(exceptionCode.getErrorCode()==41){%>
									 	 <script>
											$.msgBox({
												title:"<message:message code='reportSuite' javaScriptEscape='true' />", 
												    content:"<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />",
												    type:"info"
												});
										</script>
									<%}
							}
					 
					 		}/* End if more than one records*/
						}
						}
					} %>
				
			</div>
		<%}
		}
	}catch(Exception e){
		e.printStackTrace();
	}
	%>
		
 <%if(panelCount == 0){
	 exceptionCode.setErrorCode(41);
	 if(exceptionCode.getErrorCode()==41){ %>
	 	 <script>
			$.msgBox({
				title:"<message:message code='reportSuite' javaScriptEscape='true' />", 
				    content:"<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />",
				    type:"info"
				});
		</script>
	 <%}}%>
	</div><!-- 	 Tabs Div -->
</div>

<%}%>
<%!  
private boolean isFCChartType(int defChartType){
	if(defChartType == 1){return false;}
	else {return true;}
}
private String getChartType(int defChartType){
	switch(defChartType){
		case 1:return "Pie2D";
		case 2:return "Pie3D";
		case 6:return "Column3D";
		case 9:return "Area2D";
		case 7:return "StackedColumn3D";
		case 19:return "MSColumn3D";
		case 20:return "Bubble";
		case 21:return "MSColumn3DLineDY";
		case 22:return "Radar";
		case 23:return "HeatMap";
		case 24:return "MSLine";
		case 26:return "Bar3D";
		default:return "G";
	}
}
public String transposeDataForFCChartType(ReportsWriterVb reportsWriterVb,String chartType,String chartName,int recordCnt){
	String fcChartData = "";
	int dataColCount = 0;
	if(reportsWriterVb.getLabelRowCount() >1){
		int elmsInRowOne = 0;
		int elmsInRowTwo = 0;
		for (ColumnHeadersVb colHdrs : reportsWriterVb.getColumnHeaders()){
			if(colHdrs.getLabelRowNum() <=1){
				elmsInRowOne++;
			}else{
				elmsInRowTwo++;
			}
		}
		dataColCount = (elmsInRowOne -  reportsWriterVb.getLabelColCount()) * elmsInRowTwo;
	}else{
		dataColCount  = reportsWriterVb.getColumnHeaders().size() - reportsWriterVb.getLabelColCount();
	}
	if(dataColCount >= 2 && chartType == "Column3D"){
		fcChartType = "MSColumn3D";
	}
	try{
	fcChartData = PDFExportUtil.createChartsData(reportsWriterVb, chartType, chartName, recordCnt,"NC");
	}catch(Exception e){
		e.printStackTrace();
	}
	return fcChartData;
}
public List<Object> dashboardList(List<ReportsWriterVb> listReportWriterTemp){
	List<Object> collTemp = new ArrayList<Object>();
	ArrayList<String> doubleWidthFlagList = new ArrayList<String>();
	ArrayList<String> reportTitleList = new ArrayList<String>();
	ArrayList<StringBuffer> reportDataList = new ArrayList<StringBuffer>();
	int panelCount = 0;
	for(int loopCount=0;loopCount<listReportWriterTemp.size();loopCount++){
		if(listReportWriterTemp.get(loopCount).getErrorStatus().equals("1")){
			continue;
		}else{
			panelCount++;
		}
			RsDashboardVb rasDashboardvbTemp1  = listReportWriterTemp.get(loopCount).getDashboards();
			doubleWidthFlagList.add(rasDashboardvbTemp1.getDoubleWidthFlag());
			reportTitleList.add(listReportWriterTemp.get(loopCount).getReportTitle());
			reportDataList.add(createDashboardComnents(listReportWriterTemp, loopCount, true));
	 }
	collTemp.add(doubleWidthFlagList);
	collTemp.add(reportTitleList);
	collTemp.add(reportDataList);
	return collTemp;
}

public void writeListReportHeaders(StringBuffer htmlData, ReportsWriterVb reportsWriterVb){
	if(reportsWriterVb.isNewHeaderMethod()){
		boolean nextRow = false;
		boolean nextRow3 = false;
		boolean nextRow4 = false;
		boolean nextRow5 = false;
		boolean nextRow6 = false;
		boolean nextRow7 = false;
		for(ColumnHeadersVb columnHeadersVb:columnHeaders){
			if( "DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
					|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
					|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
					continue;
				}
			 //if(columnHeadersVb.getLabelRowNum() == 2) { nextRowNum++;}; 
			 int rowSpan = columnHeadersVb.getRowSpanNum();
			if(columnHeadersVb.getLabelRowNum() == 1){
					htmlData.append("<th style='font-weight:bold;' nowrap"); 
					if(columnHeadersVb.getRowSpanNum()!=0)
						htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
					htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
					htmlData.append(columnHeadersVb.getCaption()+"</th>");
				}else if(columnHeadersVb.getLabelRowNum() == 2){ 
					if(!nextRow){nextRow = true;
						htmlData.append("</tr><tr>");
					}
					htmlData.append("<th style='font-weight:bold;' nowrap"); 
					if(columnHeadersVb.getRowSpanNum()!=0)
						htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
					htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
					htmlData.append(columnHeadersVb.getCaption()+"</th>");
			}else if(columnHeadersVb.getLabelRowNum() == 3){
				if(!nextRow3){nextRow3 = true;
					htmlData.append("</tr><tr>");
				}
				htmlData.append("<th style='font-weight:bold;' nowrap"); 
				if(columnHeadersVb.getRowSpanNum()!=0)
					htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
				htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
				htmlData.append(columnHeadersVb.getCaption()+"</th>");		
			}else if(columnHeadersVb.getLabelRowNum() == 4){
				if(!nextRow4){nextRow4 = true;
					htmlData.append("</tr><tr>");
				}
				htmlData.append("<th style='font-weight:bold;' nowrap"); 
				if(columnHeadersVb.getRowSpanNum()!=0)
					htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
				htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
				htmlData.append(columnHeadersVb.getCaption()+"</th>");		
			}else if(columnHeadersVb.getLabelRowNum() == 5){
				if(!nextRow5){nextRow5 = true;
				htmlData.append("</tr><tr>");
				}
				htmlData.append("<th style='font-weight:bold;' nowrap"); 
				if(columnHeadersVb.getRowSpanNum()!=0)
					htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
				htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
				htmlData.append(columnHeadersVb.getCaption()+"</th>");
			}else if(columnHeadersVb.getLabelRowNum() == 6){
				if(!nextRow6){nextRow6 = true;
				htmlData.append("</tr><tr>");
				}
				htmlData.append("<th style='font-weight:bold;' nowrap"); 
				if(columnHeadersVb.getRowSpanNum()!=0)
					htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
				htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
				htmlData.append(columnHeadersVb.getCaption()+"</th>");
			}else if(columnHeadersVb.getLabelRowNum() == 7){
				if(!nextRow7){nextRow7 = true;
				htmlData.append("</tr><tr>");
				}
				htmlData.append("<th style='font-weight:bold;' nowrap"); 
				if(columnHeadersVb.getRowSpanNum()!=0)
					htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
				htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
				htmlData.append(columnHeadersVb.getCaption()+"</th>");
			}
		}
	}else{
		for(ColumnHeadersVb columnHeadersVb:columnHeaders){
			if( "DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
					|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
					|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
					continue;
				}
			//headerCnt++;
			htmlData.append("<th  style='font-weight:bold; white-space:nowrap;'>"+columnHeadersVb.getCaption()+"</th>");
		}
	}
}
public StringBuffer createDashboardComnents(List<ReportsWriterVb> listReportWriterLocal, int lC, boolean isDashboard){
	String chartType = "";
	ReportsWriterVb reportsWriterVb=listReportWriterLocal.get(lC);
	if(reportsWriterVb.getDashboards().getDefaultChartType()>0){
		chartType = getChartType(reportsWriterVb.getDashboards().getDefaultChartType());
	}
	StringBuffer htmlData = new StringBuffer();
	StringBuffer chartData = new StringBuffer();
	try{
	if("G".equalsIgnoreCase(reportsWriterVb.getDisplayType())){
		int headerCnt=0;
		int captionColCount=0;
		columnHeaders =(ArrayList<ColumnHeadersVb>)reportsWriterVb.getColumnHeaders();
		reportData = (List<ReportStgVb>)reportsWriterVb.getReportsData();
		htmlData.append("<div class='dashboardTable'><table class='reptTable"+reportsWriterVb.getReportId()+"' id='reptTableDashboardID' width='100%'><thead><tr>");
		if("R".equalsIgnoreCase(reportsWriterVb.getReportType())){
			if(!reportsWriterVb.isNewHeaderMethod()){ // For OLD Row Sapan Col Span Method
				if(reportsWriterVb.getLabelRowCount() >=2 && columnHeaders != null){
					int groupColumnCount = 0;
					for(ColumnHeadersVb columnHeadersVb:columnHeaders){
						if((columnHeadersVb.getLabelColNum() - reportsWriterVb.getLabelColCount()) >0 &&  columnHeadersVb.getLabelRowNum() <=1){
							groupColumnCount++;
							htmlData.append("<th  style='font-weight:bold; white-space:nowrap;' id='column"+groupColumnCount+"'>"+columnHeadersVb.getCaption()+"</th>");
							}else  if(columnHeadersVb.getLabelRowNum() <=1){
								headerCnt++;
								htmlData.append("<th  rowspan='2' id='column"+groupColumnCount+"' style='font-weight:bold; white-space:nowrap;'>"+columnHeadersVb.getCaption()+"</th>");
							}
					}
					htmlData.append("</tr><tr>");
					int colSpan = 0;
					for(int loopCount = 1; loopCount <=groupColumnCount; loopCount++){
						 	colSpan = 0;
							for(ColumnHeadersVb columnHeadersVb:columnHeaders){
								if(columnHeadersVb.getLabelRowNum() >1){
									headerCnt++;colSpan++;
									htmlData.append("<th  style='font-weight:bold; white-space:nowrap;'>"+columnHeadersVb.getCaption()+"</th>");
									}
							}
						htmlData.append("<script>$('.reptTable"+reportsWriterVb.getReportId()+" > thead > tr th#column"+loopCount+"').attr('colspan',"+colSpan+");</script>");
					}	
				}else if(columnHeaders != null){
					for(ColumnHeadersVb columnHeadersVb:columnHeaders){
						headerCnt++;
						htmlData.append("<th  style='font-weight:bold; white-space:nowrap;'>"+columnHeadersVb.getCaption()+"</th>");
					}
				}
			}else{
				 // For NEW Row Sapan Col Span Method
				boolean nextRow = false;
				boolean nextRow3 = false;
				boolean nextRow4 = false;
				boolean nextRow5 = false;
				boolean nextRow6 = false;
				boolean nextRow7 = false;
				for(ColumnHeadersVb columnHeadersVb:columnHeaders){
					 //if(columnHeadersVb.getLabelRowNum() == 2) { nextRowNum++;}; 
					 int rowSpan = columnHeadersVb.getRowSpanNum();
					if(columnHeadersVb.getLabelRowNum() == 1){
							htmlData.append("<th style='font-weight:bold;' nowrap"); 
							if(columnHeadersVb.getRowSpanNum()!=0)
								htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
							htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
							htmlData.append(columnHeadersVb.getCaption()+"</th>");
						}else if(columnHeadersVb.getLabelRowNum() == 2){ 
							if(!nextRow){nextRow = true;
								htmlData.append("</tr><tr>");
							}
							htmlData.append("<th style='font-weight:bold;' nowrap"); 
							if(columnHeadersVb.getRowSpanNum()!=0)
								htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
							htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
							htmlData.append(columnHeadersVb.getCaption()+"</th>");
					}else if(columnHeadersVb.getLabelRowNum() == 3){
						if(!nextRow3){nextRow3 = true;
							htmlData.append("</tr><tr>");
						}
						htmlData.append("<th style='font-weight:bold;' nowrap"); 
						if(columnHeadersVb.getRowSpanNum()!=0)
							htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
						htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
						htmlData.append(columnHeadersVb.getCaption()+"</th>");		
					}else if(columnHeadersVb.getLabelRowNum() == 4){
						if(!nextRow4){nextRow4 = true;
							htmlData.append("</tr><tr>");
						}
						htmlData.append("<th style='font-weight:bold;' nowrap"); 
						if(columnHeadersVb.getRowSpanNum()!=0)
							htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
						htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
						htmlData.append(columnHeadersVb.getCaption()+"</th>");		
					}else if(columnHeadersVb.getLabelRowNum() == 5){
						if(!nextRow5){nextRow5 = true;
						htmlData.append("</tr><tr>");
						}
						htmlData.append("<th style='font-weight:bold;' nowrap"); 
						if(columnHeadersVb.getRowSpanNum()!=0)
							htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
						htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
						htmlData.append(columnHeadersVb.getCaption()+"</th>");
					}else if(columnHeadersVb.getLabelRowNum() == 6){
						if(!nextRow6){nextRow6 = true;
						htmlData.append("</tr><tr>");
						}
						htmlData.append("<th style='font-weight:bold;' nowrap"); 
						if(columnHeadersVb.getRowSpanNum()!=0)
							htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
						htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
						htmlData.append(columnHeadersVb.getCaption()+"</th>");
					}else if(columnHeadersVb.getLabelRowNum() == 7){
						if(!nextRow7){nextRow7 = true;
						htmlData.append("</tr><tr>");
						}
						htmlData.append("<th style='font-weight:bold;' nowrap"); 
						if(columnHeadersVb.getRowSpanNum()!=0)
							htmlData.append(" rowspan="+columnHeadersVb.getRowSpanNum());
						htmlData.append(" colspan="+columnHeadersVb.getColSpanNum()+">");
						htmlData.append(columnHeadersVb.getCaption()+"</th>");
					}
				}
			}
			htmlData.append("</thead></tr><tbody>");
			if(reportData != null && columnHeaders != null)
				captionColCount = reportsWriterVb.getLabelColCount();
				if(reportsWriterVb.isNewHeaderMethod()){
					headerCnt = reportsWriterVb.getLabelColCount();
					captionColCount = headerCnt;
				}
				for(ReportStgVb reportStgVb:reportData){
					boolean fontWeight = "S".equalsIgnoreCase(reportStgVb.getFormatType()) || "G".equalsIgnoreCase(reportStgVb.getFormatType());
					htmlData.append("<tr>");
					for(int loopCount =0; loopCount < headerCnt; loopCount++){
						int index = 0;
						String styleFontWeight=fontWeight?"font-weight:bold":"";
						String type = (captionColCount - (loopCount+1)) >= 0 ? ExcelExportUtil.CAP_COL : ExcelExportUtil.DATA_COL;
						if(reportsWriterVb.isNewHeaderMethod()){
							if(loopCount < reportsWriterVb.getCaptionLabelColCount()){
								type = ExcelExportUtil.CAP_COL;
							}else{
								type = ExcelExportUtil.DATA_COL;
							}
						}
						if("H".equalsIgnoreCase(reportStgVb.getFormatType())){
							htmlData.append("<tr style='background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;'>");
							if(columnHeaders != null) for(ColumnHeadersVb columnHeadersVb:columnHeaders){
								if(columnHeadersVb.getCaption().contains(",")){
								     String[] parts = columnHeadersVb.getCaption().split(",");
								     columnHeadersVb.setCaption(parts[1]);
								}
								if( "DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
									|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
									|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
									continue;
								}
								htmlData.append("<td  style='white-space:nowrap;'>"+StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")+"</td>"); 
							}
							htmlData.append("</tr>");
					   }
						if( ExcelExportUtil.CAP_COL.equalsIgnoreCase(type)){
							index = (loopCount+1);
							htmlData.append("<td  style='text-align: left;"+styleFontWeight+"'>");
							if(reportsWriterVb.isDrillFlag() && !fontWeight && reportStgVb.getDdKeyFieldId() != ""){
								htmlData.append("<input type='hidden' value='"+reportStgVb.getDdKeyFieldId()+"'/><a href='#' class='gridAnchor' onclick='dashboardClickHandlerDD(this,\".reptTable"+reportsWriterVb.getReportId()+"\",\"drillDownData"+reportsWriterVb.getReportId()+"\","+prompts.size()+");'>"+ExcelExportUtil.findValue(reportStgVb, type, index)+"</a>");
							}else{
								htmlData.append(""+ExcelExportUtil.findValue(reportStgVb, type, index)+"");
							}
							htmlData.append("</td>");
						}else{
							index = ((loopCount+1) - reportsWriterVb.getLabelColCount());
							if(reportsWriterVb.isNewHeaderMethod()){
								index = ((loopCount+1) - reportsWriterVb.getCaptionLabelColCount());
							}
							htmlData.append("<td  style='text-align:right;"+styleFontWeight+"'>"+ExcelExportUtil.findValue(reportStgVb, type, index)+"</td>"); 
						}
					}
					htmlData.append("</tr>");
				}
			htmlData.append("</tbody>");
			htmlData.append("</tr></table></div>");
			
			if(reportsWriterVb.isDrillFlag()){
				htmlData.append(""+ddDataPush(reportsWriterVb)+"");
			}
		}else{
			// For List Report 
//			System.out.println("List : "+reportsWriterVb.isNewHeaderMethod());
			if(columnHeaders != null){
				// Prakash
				writeListReportHeaders(htmlData, reportsWriterVb);
			}
			htmlData.append("</thead></tr><tbody>");
			
			int tdCnt=0;
			tdCnt=headerCnt;
			
			try{
				String listReportDataInDashboard = "";
				DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
				//Using factory get an instance of document builder
				DocumentBuilder db = dbf.newDocumentBuilder();
				if(ValidationUtil.isValid(listReportWriterLocal)){
					listReportDataInDashboard = reportsWriterVb.getReportsStgXML();
				}
				InputStream is = new ByteArrayInputStream(listReportDataInDashboard.getBytes("UTF-8"));
				//parse using builder to get DOM representation of the XML file
				org.w3c.dom.Document dom = db.parse(is);
				org.w3c.dom.Element docEle = dom.getDocumentElement();
				NodeList nl = docEle.getElementsByTagName("tableRow");
				if(nl != null && nl.getLength() > 0) {
						for(int loopCnt = 0 ; loopCnt < nl.getLength();loopCnt++) {
							Element el = (Element)nl.item(loopCnt);
							NodeList ncl  = el.getChildNodes();
							NodeList formatTypeNodes = el.getElementsByTagName("formatType"); 
							NodeList headerTextNodes = el.getElementsByTagName("headerText"); 

							String formatType = "";
							String headerText = "";
							String fontWeight="font-weight:normal;";
							String color="";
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
						if("H".equalsIgnoreCase(formatType)){
							htmlData.append("<tr style='background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;'>");
								if(columnHeaders != null){
									/* for(ColumnHeadersVb columnHeadersVb:columnHeaders){
										if(columnHeadersVb.getCaption().contains(",")){
										     String[] parts = columnHeadersVb.getCaption().split(",");
										     columnHeadersVb.setCaption(parts[1]);
										}
										if( "DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
											|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
											|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
											continue;
										}
										htmlData.append("<td  style='white-space:nowrap;'>"+StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")+"</td>"); 
										
									} */
									writeListReportHeaders(htmlData, reportsWriterVb);
								}
								htmlData.append("</tr>");
					   }else if("HT".equalsIgnoreCase(formatType) || "FHT".equalsIgnoreCase(formatType)){
					  		 htmlData.append("<tr style='background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;'>");
					  		 	String cellValue1 ="";
					  		 	for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
										Element el1= (Element)ncl.item(loopCount);
										if(el1 != null && ("formatType".equalsIgnoreCase(el1.getNodeName()) || "headerText".equalsIgnoreCase(el1.getNodeName()))){
											continue;
										}
										 cellValue1 = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
									 } 
									 htmlData.append("<td colSpan="+reportsWriterVb.getLabelColCount()+" style='white-space:nowrap;text-align:left;padding-left: 10px !important;' colspan='"+tdCnt+"'>"+headerText+"</td>");
							 htmlData.append("</tr>");
							 htmlData.append("<tr style='background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;'>");
								if(columnHeaders != null){
									/* for(ColumnHeadersVb columnHeadersVb:columnHeaders){
										if(columnHeadersVb.getCaption().contains(",")){
										     String[] parts = columnHeadersVb.getCaption().split(",");
										     columnHeadersVb.setCaption(parts[1]);
										}
										if( "DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
											|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
											|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
											continue;
										}
										htmlData.append("<td  style='white-space:nowrap;'>"+StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")+"</td>"); 
									} */
									writeListReportHeaders(htmlData, reportsWriterVb);
					   			}
								htmlData.append("</tr>");
						}			
						htmlData.append("<tr style='"+fontWeight+""+color+"' data-formatType='"+formatType+"'>");
							for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
								Element el1= (Element)ncl.item(loopCount);
								if(el1 != null && ("formatType".equalsIgnoreCase(el1.getNodeName()) || "headerText".equalsIgnoreCase(el1.getNodeName()))){
									continue;
								}
								String cellValue = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
								String align="text-align:left;";
								if(("DD_KEY_ID".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) 
										|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) 
										|| "Sort_Field".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption())) != true){
									    if(!"T".equalsIgnoreCase(columnHeaders.get(loopCount).getColType())){
										       align="text-align:right;";
									     }else{
									    	  align="text-align:left;";
									     }
									    if(reportsWriterVb.isDrillFlag() == true){
									    	StringBuffer ddLinker = new StringBuffer();
									    	ddLinker.append("listClickHandlerDD(this,");
									    	ddLinker.append("'.reptTable"+reportsWriterVb.getReportId()+"',");
									    	ddLinker.append("'drillDownData"+reportsWriterVb.getReportId()+"',");
									    	ddLinker.append("'"+prompts.size()+"'");
									    	//String link = "listClickHandlerDD(this,'.reptTable"+reportsWriterVb.getReportId()+"','drillDownData"+reportsWriterVb.getReportId()+"', '"+prompts.size()+"')";
									    	System.out.println(ddLinker.toString());
										     htmlData.append("<td style='white-space:nowrap;"+align+"' nowrap>");
										     htmlData.append("<a href='#' class='gridAnchor' onclick='dashboardClickHandlerDD(this,\".reptTable"+reportsWriterVb.getReportId()+"\",\"drillDownData"+reportsWriterVb.getReportId()+"\","+prompts.size()+");'>"+cellValue+"</a>");
										     /* htmlData.append("<a href='#' class='gridAnchor' onclick='listClickHandlerDD(this,'#reptTable"+reportsWriterVb.getReportId()+"','drillDownData"+reportsWriterVb.getReportId()+"',"+prompts.size()+")'>"+cellValue+"</a>"); */
										     //htmlData.append("<a href='#' class='gridAnchor' onclick=\'"+ddLinker.toString()+"\')>"+cellValue+"</a>");
										     htmlData.append("</td>");    
									    }else{  
									    	htmlData.append("<td style='white-space:nowrap;"+align+"' nowrap> "+cellValue+" </td>");  
									    }  
								}else{
									if("Sort_Field".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) != true){ 
										htmlData.append("<input data-inputlabel ='"+columnHeaders.get(loopCount).getCaption()+"' type='hidden' value='"+cellValue+"'/>");
								}} 
							}
						htmlData.append("</tr>");
				}
			}
				htmlData.append("</tbody>");
				htmlData.append("</tr></table></div>");
				
				if(reportsWriterVb.isDrillFlag()){
					htmlData.append(""+ddDataPush(reportsWriterVb)+"");
				}
			}catch(Exception e){
				e.printStackTrace();	
			}
		} // List Report End
		
		return htmlData;
	}else{
		if(isFCChartType(reportsWriterVb.getDashboards().getDefaultChartType())){
			try{
			fcChartType = chartType;
			String reptId=reportsWriterVb.getReportId();
			String reptTitle = reportsWriterVb.getReportTitle();
			try{
				chartData.append(transposeDataForFCChartType(reportsWriterVb,chartType,reptTitle,lC+1));
			}catch(Error error){
				htmlData.append("<script>alert('Invalida report configuration for Report Id"+reportsWriterVb.getReportType()+"');</script>");
				return htmlData;
			}
			htmlData.append("<div id='div"+reptId+"'></div>");
			if(reportsWriterVb.isDrillFlag()){
				htmlData.append(""+ddDataPush(reportsWriterVb)+"");
			}
			//htmlData.append(""+ddDataPush(reportsWriterVb)+"");
			String width = "500";
			String height = "500";
			if(!isDashboard){
				width = "1000";
				height = "520";	
			}
			htmlData.append("<script>var dataString ='"+chartData+"'; chartREPW.push('"+width+"');chartREPH.push('"+height+"');chartREPF.push('div"+reptId+"');chartARR.push('"+chartData+"');chartSWFF.push('"+fcChartType+"');if(typeof T"+reptId+" != 'undefined'){T"+reptId+" = null;$('#chart"+reptId+"').remove();FusionCharts('chart"+reptId+"').dispose();} var T"+reptId+" = new FusionCharts('FusionCharts/"+fcChartType+".swf','chart"+reptId+"', '"+width+"', '"+height+"', '0', '1');T"+reptId+".setXMLData( dataString );T"+reptId+".render('div"+reptId+"');</script>");
			}catch(Exception e){
				System.out.println("------------------------");
				e.printStackTrace();	
			}		
		}
		return htmlData;
	}
	}catch(Exception e){
		System.out.println("__________________________");
		e.printStackTrace();	
	}
	return htmlData;
}


public StringBuffer ddDataPush(ReportsWriterVb reportsWriterVbTemp){
	StringBuffer ddData = new StringBuffer();
	ddData.append("<script>drillDownData"+reportsWriterVbTemp.getReportId()+"=$.extend( true, {}, data"+reportsWriterVb.getReportId()+" );");
	ddData.append("reportTypeTemp ='"+reportsWriterVbTemp.getDrilDownList().get(0).getReportType()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportType']='"+reportsWriterVbTemp.getDrilDownList().get(0).getReportType()+"';");
	ddData.append("if(reportTypeTemp == 'L'){drillDownData"+reportsWriterVbTemp.getReportId()+"['reportUrl']='ListReport.html';}else if(reportTypeTemp == 'R'|| reportTypeTemp == 'G'){drillDownData"+reportsWriterVbTemp.getReportId()+"['reportUrl'] ='ReportsDisplay.html';}else if(reportTypeTemp == 'D' || reportTypeTemp == 'T'){drillDownData"+reportsWriterVbTemp.getReportId()+"['reportUrl']='Dashboard.html';}");	
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['reportId']='"+reportsWriterVbTemp.getDrilDownList().get(0).getReportId()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['drillDownId']='"+reportsWriterVbTemp.getDrilDownList().get(0).getDrillDownId()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['reportTitle']='"+reportsWriterVbTemp.getDrilDownList().get(0).getReportTitle()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['reportType']='"+reportsWriterVbTemp.getDrilDownList().get(0).getReportType()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['scalingFactor']='"+reportsWriterVb.getScalingFactor()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['procedure1']='"+reportsWriterVbTemp.getDrilDownList().get(0).getProcedure1()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['labelRowCount']='"+reportsWriterVbTemp.getDrilDownList().get(0).getLabelRowCount()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['labelColCount']='"+reportsWriterVbTemp.getDrilDownList().get(0).getLabelColCount()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['htxtoffset'] = "+prompts.size()+" + 1;");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['promptType"+(prompts.size()+ 1)+"'] = 'COMBO';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['promptId"+(prompts.size()+ 1)+"'] = '';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['orientation']='"+reportsWriterVbTemp.getDrilDownList().get(0).getOrientation()+"';"); 
	ddData.append("</script>");
	return ddData;
}%>
<script>
var reptTableVar="";
var dataIMG="";
var dataImage =[];
var mainParentNode="";
var PrevScreenHeightND1="";
var PrevScreenHeightND2="";
var isChrome = /Chrome/.test(navigator.userAgent) && /Google Inc/.test(navigator.vendor);
var isSafari = /Safari/.test(navigator.userAgent) && /Apple Computer/.test(navigator.vendor);
var OnrenderCount = -1;
var errCode ='<%=exceptionCode.getErrorCode()%>';
var Orientation ='<%=Orientation%>';
var chartImgArray = [];
document.getElementById('hiddtxtErrorCodeR').value=errCode;
function numberWithCommas(x) {
    return x.toString().replace(/\B(?=(?:\d{3})+(?!\d))/g, ",");
}
function listClickHandlerDD(el,repTablVar,repDDVar,offSet) {
	 document.getElementById('hiddtxtDDExport').value='';
	 document.getElementById('hiddtxtErrorCodeR').value ='';
	 document.getElementById('hiddtxtDDExport').value='1';
	 var $tr = $($(el).parent().parent());
	 	for(i=0;i<4;i++){
		 	if($('input', $tr).eq(i).length){
		 		if($('input', $tr).eq(i).data('inputlabel') == 'DD_KEY_VALUE'){
			 		var prValues = $('input', $tr).eq(i).val().split(":");
			 		/* eval(repDDVar+"['reportData']['promptString"+(offSet+1)+"'] ='"+prValues[0]+"'"); */
			 		/* eval(repDDVar+"['reportData']['promptId"+(offSet+1)+".selectedValue1.field2'] ='"+prValues+"'"); */
			 	}else if($('input', $tr).eq(i).data('inputlabel') == 'DD_KEY_ID'){
			 		eval(repDDVar+"['reportData']['promptId"+(offSet+1)+".selectedValue1.field1'] ='"+$('input', $tr).eq(i).val()+"'");	
   			}
   			if($('input', $tr).eq(i).data('inputlabel') == 'DD_KEY_LABEL'){
			 		var prValues1 = $('input', $tr).eq(i).val().split(":");
			 		eval(repDDVar+"['reportData']['promptString"+(offSet+1)+"'] ='"+prValues1+"'");
			 		eval(repDDVar+"['reportData']['promptId"+(offSet+1)+".selectedValue1.field2'] ='"+prValues+"'");
			 	}
		      }
	 	}
	 	if($('input', $tr).length){
	 		loadReport(eval(repDDVar));
	 		<%-- drillDownData['reportData'] = "<%=reportsWriterVb.getReportId()%>"; --%>
		}
   }
function dashboardClickHandlerDD(el,repTablVar,repDDVar,offSet){
	$td = $($(el).parent()),
	$th = $(''+repTablVar+' > thead > tr').find('th').eq($td.index());
	var prStr = $th.text().trim();
	
	eval(repDDVar+"['reportData']['promptString"+(offSet+1)+"'] ='"+prStr+"'");
	var field2 = $(el).text().trim();
	eval(repDDVar+"['reportData']['promptId"+(offSet+1)+".selectedValue1.field2'] ='"+field2+"'");
	var field1 = $(el).prev('input').val();
	eval(repDDVar+"['reportData']['promptId"+(offSet+1)+".selectedValue1.field1'] ='"+field1+"'");
	eval('loadReport('+repDDVar+')');		
}
function fnClickOnDrillDownReport(repTablVar,repDDVar,offSet,promptString,promptValue1,promptValue2){
	var prStr = promptString;
	eval(repDDVar+"['reportData']['promptString"+(parseInt(offSet)+1)+"'] ='"+prStr+"'");
	var field1 =promptValue2;
	eval(repDDVar+"['reportData']['promptId"+(parseInt(offSet)+1)+".selectedValue1.field2'] ='"+field1+"'");
	var field2 = promptValue1;
	eval(repDDVar+"['reportData']['promptId"+(parseInt(offSet)+1)+".selectedValue1.field1'] ='"+field2+"'");
	
	eval('loadReport('+repDDVar+')');		
}
var maxTopPanelHgtArr = [];
var maxBtmPanelHgtArr = [];
$( document ).ready(function() {
	
/*	var reptTableVar = $('#DashboardContainer table').dataTable({
	    "scrollX": "100%",
		"scrollY":"388px",
		//"scrollY": "450px",
  		"scrollCollapse": true,
  		"paging": false,
 		"searching": false,
  		"destroy": true,
		"info": false,
		"ordering": false
	}); 
*/	
	if ($('.dPanelRight').length > 0){	
 		setTimeout(function(){
     		$('.dPanelRight').css('height', 'auto');
     		// If single chart
     		if ($('.dPanelLeft').length == 0){
     			//$('.dPanelRight').css('width', '98.5%');
         		}
     		}, 1000);
 	  }		            	
 	 if ($('.dPanelLeft').length > 0){	
 		setTimeout(function(){
     		$('.dPanelLeft').css('height', 'auto');
     		// If single chart
     		if ($('.dPanelRight').length == 0){
     			$('.dPanelLeft').css('width', '98.5%');
         		}
     		}, 1000);
 	  }
	var val = $('#scalingFactorValue').html();
	$('#scalingFactorValue').html(numberWithCommas(val));
	
	var reportTitleTmp = $(".reportTitle").text();  
		// Average Balances - Dashboard only		
		if (reportTitleTmp == "Average Balances - Dashboard"){	 
			if ($('#panel11').length ||$('#panel12').length ||$('#panel21').length ||$('#panel22').length > 0){		 
				var heightA =(90/100)*$('#panel11').height();
				$("#panel11").css('height',heightA + "px");				 
				$("#panel11 span").css('height',(90/100)*heightA + "px");					 
				
				var heightB =(90/100)*$('#panel12').height();						 
				$("#panel12").css('height',heightB + "px");				 
				$("#panel12 span").css('height',(90/100)*heightB + "px");
					
				var heightC =(90/100)*$('#panel21').height();		 
				$("#panel21").css('height',heightC + "px");				 
				$("#panel21 span").css('height',(90/100)*heightC + "px");
					
				var heightD =(90/100)*$('#panel22').height();		 
				$("#panel22").css('height',heightD + "px");				 
				$("#panel22 span").css('height',(90/100)*heightD + "px");							
			}	
	 }	 
	if(errCode == 1){
		$('img#btnPdf').css('cursor','pointer');
		$("img#btnPdf").css("opacity", "1");
		$('img#btnExl').css('cursor','pointer');
		$("img#btnExl").css("opacity", "1");	
	}else{
		$('img#btnPdf').css('cursor','default');
		$("img#btnPdf").css("opacity", "0.5");
		$('img#btnExl').css('cursor','default');
		$("img#btnExl").css("opacity", "0.5");	
	}
  $('#btnPdf').on( "click", function(){
		if(errCode == 1){
		    document.getElementById('textimgloading').value ='1';
		    if(document.getElementById('textimgloading').value == '1'){
		    	if(Orientation != "" && Orientation !== undefined && Orientation !== null){
						document.getElementById('dialog').style.display = 'block';
						document.getElementById('dialog_overlay').style.display = 'block';
						document.getElementById('dialog_overlay').style.opacity = '0.9';					   
						setTimeout(function(){    															
							GetPagePrintFun();		
						},1000);
			    }else{
					console.log("Dashboard Orientation : null/Undefined");
				}
			} 	
		} 
	});
  $('#btnExl').on( "click", function(){
		if(errCode == 1){
			document.getElementById('dialog').style.display = 'block';
			document.getElementById('dialog_overlay').style.display = 'block';
			document.getElementById('dialog_overlay').style.opacity = '0.9';					   
			setTimeout(function(){    															
				fnExcelExportCall();		
			},100);
		} 
   });
   	 setTimeout(function(){
	 maxTopPanelHgtArr = [];
		maxBtmPanelHgtArr = [];
		$('#DashboardContainer .dPanelTop').each(function(){
			$(this).find('div[class^="dPanel"]').each(function(){
				var topCellHgt = $(this).outerHeight();
				maxTopPanelHgtArr.push(topCellHgt);
			});
		});
		$('#DashboardContainer .dPanelBottom').each(function(){
			$(this).find('div[class^="dPanel"]').each(function(){
				var btmCellHgt = $(this).outerHeight();
				maxBtmPanelHgtArr.push(btmCellHgt);
			});
		});
		var maxTopPanelHgt = Math.max.apply(Math, maxTopPanelHgtArr);
		var maxBtmPanelHgt = Math.max.apply(Math, maxBtmPanelHgtArr);
		$('#DashboardContainer .dPanelTop').find('div[class^="dPanel"]').outerHeight(maxTopPanelHgt);
		$('#DashboardContainer .dPanelBottom').find('div[class^="dPanel"]').outerHeight(maxBtmPanelHgt);
	 }, 1005);
    
   	 
<%-- 	 var tabs = new Ext.TabPanel({
	        renderTo: 'divTabs<%=reportsWriterVb.getReportId()%>',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
		         <%
					int tabNewCnt = 0;
			        for (int Ctr = 0; Ctr < listReportWriter.size(); Ctr++) {
			        	ReportsWriterVb reportsWriterVbTempVb=listReportWriter.get(Ctr);
						tabNewCnt=Ctr + 1;%>
						{contentEl:'div<%=reportsWriterVbTempVb.getReportId()%>', title: '<%=listReportWriter.get(Ctr).getReportTitle()%>',id:'tab<%=tabNewCnt%>'}
						<%if (Ctr != (listReportWriter.size() - 1)) {%>,<%}%>
				<%}%> 
		       ]
	    }); --%>
		document.getElementById("divTabs"+tabId).style.display='block';
		
}); // document.ready End
var tabs;
function fnGenerateTabs(){
	 tabs = new Ext.TabPanel({
	        renderTo: 'divTabs<%=reportsWriterVb.getReportId()%>',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
		         <%
					int tabNewCnt = 0;
			        for (int Ctr = 0; Ctr < listReportWriter.size(); Ctr++) {
			        	ReportsWriterVb reportsWriterVbTempVb=listReportWriter.get(Ctr);
						tabNewCnt=Ctr + 1;%>
						{contentEl:'div<%=reportsWriterVbTempVb.getReportId()%>', title: '<%=listReportWriter.get(Ctr).getReportTitle()%>',id:'<%=reportsWriterVbTempVb.getReportId()%>'}
						<%if (Ctr != (listReportWriter.size() - 1)) {%>,<%}%>
				<%}%> 
		       ]
	    });
}
fnGenerateTabs();
<%
for (int Ctr = 0; Ctr < listReportWriter.size(); Ctr++) {
	ReportsWriterVb reportsWriterVbTempVb=listReportWriter.get(Ctr);
	//border:1px solid #8db2e3;
	%>	
	tabs.setActiveTab("<%=Ctr%>");
	$("#<%=reportsWriterVbTempVb.getReportId()%>").css({"border":"1px solid #8db2e3"});
	//$("."+exportID+" .dashboardTable");
<%}%>
tabs.setActiveTab(0);
function fnLoopNext(ContainerNodeEle){
	  var exportcls ="";
	  OnrenderCount++;
	  if(OnrenderCount >= (ContainerNodeEle.length)){
	    fnExportToPDF(dataImage,MultiPagePDFCanvas.width,MultiPagePDFCanvas.height);
	    OnrenderCount= -1;
		dataImage = [];
		return false; 
	  }
	  exportcls = ContainerNodeEle[OnrenderCount].className;
	  if($("."+exportcls+" table").length > 0 ){
			 theadTHFontSize = $("."+exportcls+" .dashboardTable table thead tr th").css('font-size');
			 tbodyTHFontSize = $("."+exportcls+" .dashboardTable table tbody tr td").css('font-size');
		 }
	  fnAligneDataTableBeforeCapture(exportcls);
	  fnCallhtml2canvas(ContainerNodeEle,exportcls);
}
function fnCallhtml2canvas(ContainerNodeEle,exportcls){
			html2canvas($('.'+exportcls+''),{
				onrendered: function (canvas) {
					dataIMG = canvas.toDataURL("image/png");
					MultiPagePDFCanvas = canvas; 
					dataImage.push(dataIMG); 
					dataIMG ="";
					document.getElementById('hiddenGetPrevHeightND1').value = "";								 	
					document.getElementById('hiddenGetPrevHeightND2').value = "";								 	
					document.getElementById('hiddenGetPagePrint').value = "";
					fnLoopNext(ContainerNodeEle);	 
				} 			   
			});
}
function GetPagePrintFun(){
	var ParentExportID="";
	SVGtoCanvasFun();
	mainParentNode = $('#reptPanelDashboard').parent().parent().get(0)
	document.getElementById('hiddenGetPrevHeightND2').value = $(mainParentNode).height();
	PrevScreenHeightND2 = document.getElementById('hiddenGetPrevHeightND2').value;						 
	$(mainParentNode).css({"height":"auto"});						 
	document.getElementById('hiddenGetPrevHeightND1').value = $("div.viewRept_bottom").height();	
	PrevScreenHeightND1 = document.getElementById('hiddenGetPrevHeightND1').value;	
	var ContainerNode = $("#reptPanelDashboard > div");
	var ContainerSize = $("#reptPanelDashboard > div").length;
	var exportID = ContainerNode[0].className;
	if((ContainerSize == 1 || ContainerSize == "1")){ /* IF only one Container */
		 if(($('.'+exportID+' > div').length == 1) || ($('.'+exportID+' > div').length == "1")){
			ParentExportID = $("."+exportID+"").parent().attr('class'); 
		}else{
			ParentExportID = exportID;
		}
		 if($("."+exportID+" table").length > 0 ){
			 theadTHFontSize = $("."+exportID+" .dashboardTable table thead tr th").css('font-size');
			 tbodyTHFontSize = $("."+exportID+" .dashboardTable table tbody tr td").css('font-size');
		 }
		fnAligneDataTableBeforeCapture(exportID);
		html2canvas($('.'+ParentExportID+''), {
			onrendered: function (canvas) {
				dataIMG = canvas.toDataURL("image/png");
				dataImage.push(dataIMG);
				fnExportToPDF(dataImage,canvas.width,canvas.height);
				dataImage = [];
				dataIMG ="";
				document.getElementById('hiddenGetPrevHeightND1').value = "";								 	
				document.getElementById('hiddenGetPrevHeightND2').value = "";								 	
				document.getElementById('hiddenGetPagePrint').value = "";	 
			} 			   
		}); 
	  }else{ /* IF more than one Container -> Multiple Dashboards Export */
		  fnLoopNext(ContainerNode);
	  }
} // GetPagePrintFun end

function SVGtoCanvasFun() {
		if ($('#reptPanelDashboard svg').length > 0){	
			$("#reptPanelDashboard svg").each(function(){
				var chartContainer = $(this).parent().parent().get(0)
				var chartDoc = chartContainer.ownerDocument;
				var img = chartDoc.createElement('img');
				img.src = getImgData(chartContainer);  								  
			});
		} 
}
function getImgData(chartContainer) {
        var chartArea = chartContainer.getElementsByTagName('svg')[0].parentNode;	   
        var svg = chartArea.innerHTML;
        	svg = svg.replace(/>\s+/g, ">").replace(/\s+</g, "<");
        var chartDoc = chartContainer.ownerDocument;
        var canvas = chartDoc.createElement('canvas');
        canvas.setAttribute('width', (chartArea.offsetWidth * 5));
        canvas.setAttribute('height', (chartArea.offsetHeight * 5));        
        canvas.setAttribute(
            'style',
            'position: absolute; ' +
            'top: ' + (-chartArea.offsetHeight * 2) + 'px;' +
            'left: ' + (-chartArea.offsetWidth * 2) + 'px;'); 
        canvg(canvas, svg);
		var imgData1 = canvas.toDataURL('image/png');
		$("<img src='"+imgData1+"' id='SVGimgID' alt='' style='display:block; position:relative;' />" ).insertBefore(chartContainer);    
	return imgData1;   	 
  }	  
  function fnAlignDefault(exportID){
	 	if($("#reptPanelDashboard ."+exportID+" table").length > 0 ){
	 		 var layerWidth=$('.dashboardTable').width();
	  		 var layerHeight=$('.dashboardTable').height();
			 var tblHeight = $('#reptTableDashboardID').height();
			   if($("#reptPanelDashboard ."+exportID+" table").length == 1 ){
		  		 	 if(tblHeight > 450){
					  		reptTableVar = $("."+exportID+" #reptTableDashboardID").dataTable({
					  			"scrollX": "99.5%",
			           			"scrollY":"450px",
				                "scrollCollapse": true,
				                "paging": false,
				                "searching": false,
				                "destroy": true,
				        		"info": false,
				        		"ordering": false
			           		});
			  			  	reptTableVar.fnAdjustColumnSizing(false);
		  				    var tblWidthBigg  = ""; 
		  					var tblHeightBigg  = ""; 
			  				setTimeout(function () {
						  		var layerWidth= $('.'+exportID+' #reptTableDashboardID_wrapper').parent().parent().width();
						  		var layerHeight=$('.'+exportID+' #reptTableDashboardID_wrapper').parent().parent().height();
						  		var iColumnsL = reptTableVar.fnSettings().aoColumns.length; 
							 	if(iColumnsL >0){
							 		var TotalTblWidth=0;
							 		for(var k=1;k<=iColumnsL;k++){
										 var MaxTdTextVal = 0;
										 $('.'+exportID+' #reptTableDashboardID tr > :nth-child('+k+')').each(function(){
											 var thisText =  $(this).text();
											 var thisFsize = $(this).css('font-size');
											 var thisFfamily = $(this).css('font-family');
											 var tdTextVal =  $.fn.textWidth(thisText, ""+thisFsize+" "+thisFfamily+"");
											 if (tdTextVal > MaxTdTextVal){
												 MaxTdTextVal = tdTextVal;
												 } 
										 });
										 TotalTblWidth = TotalTblWidth + MaxTdTextVal + 4; // For Extra space td content
									 }
								}
							 	layerWidth = layerWidth-16; // padding top,bottom 16px reduced
							 	if(TotalTblWidth < layerWidth){
								   	   $('.'+exportID+' #reptTableDashboardID_wrapper').css('width',TotalTblWidth+ "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll').css('width',$('#reptTableDashboardID_wrapper').width()+2+ "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width',TotalTblWidth + "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('float','left');
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',TotalTblWidth + "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',TotalTblWidth + "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',TotalTblWidth + "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width',$('#reptTableDashboardID_wrapper').width() + "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll').width()+ "px");
								 }else{
									 tblWidthBigg ="Y";
								 }
								 var tblBodyContentHeight = $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').height();
								 var tblHeaderContentHeight = $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
								 var tblTitleHeight = $('.'+exportID+' #reptTableDashboardID_wrapper').parent().prev().height();
								 var ContainerTopBottomPadding = 16;
								 var curTblBodyHeight = layerHeight - (ContainerTopBottomPadding + tblTitleHeight + tblHeaderContentHeight);
								 if(curTblBodyHeight < tblBodyContentHeight){
									   tblHeightBigg = "Y";
								 }
			  				},200); 
			  				
				  			setTimeout(function () { 
					  			reptTableVar.fnAdjustColumnSizing();
				  			},300);
				  			setTimeout(function (){
						  		   if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
							  			var FinalWidthSet = $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width();
						  				FinalWidthSet = FinalWidthSet+18;
						  				$('.'+exportID+' #reptTableDashboardID_wrapper').css('width',FinalWidthSet + "px");
										$('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll').css('width',$('#reptTableDashboardID_wrapper').width()+2+ "px");
										$('.'+exportID+' #reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll').width() + "px");
							  		}else{
							  			$('.'+exportID+' #reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+ "px !important");
								  		}
					  		 	    reptTableVar.fnAdjustColumnSizing(); 
				  			},500);
				  			 
					        $('.'+exportID+' .dashboardTable').css('width','auto');
					        $('.'+exportID+' .dashboardTable').css('overflow','visible');

							setTimeout(function(){
							  var scrollYHeight=$('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody').height();
							  document.getElementById('hiddtxtTblHeight').value = scrollYHeight;
					        }, 1000); 
			  		 	 } // if tblHeight > 450
				 }else{
				 	// If Container have more than on table
				 	if(tblHeight > 450){
					  		reptTableVar = $("."+exportID+" #reptTableDashboardID").dataTable({
					  			"scrollX": "99.5%",
			           			"scrollY":"450px",
				                "scrollCollapse": true,
				                "paging": false,
				                "searching": false,
				                "destroy": true,
				        		"info": false,
				        		"ordering": false
			           		});
			  			  	reptTableVar.fnAdjustColumnSizing(false);
		  				    var tblWidthBigg  = ""; 
		  					var tblHeightBigg  = ""; 
			  				setTimeout(function () {
						  		var layerWidth= $('.'+exportID+' #reptTableDashboardID_wrapper').parent().parent().width();
						  		var layerHeight=$('.'+exportID+' #reptTableDashboardID_wrapper').parent().parent().height();
						  		var iColumnsL = reptTableVar.fnSettings().aoColumns.length; 
							 	if(iColumnsL >0){
							 		var TotalTblWidth=0;
							 		for(var k=1;k<=iColumnsL;k++){
										 var MaxTdTextVal = 0;
										 $('.'+exportID+' #reptTableDashboardID tr > :nth-child('+k+')').each(function(){
											 var thisText =  $(this).text();
											 var thisFsize = $(this).css('font-size');
											 var thisFfamily = $(this).css('font-family');
											 var tdTextVal =  $.fn.textWidth(thisText, ""+thisFsize+" "+thisFfamily+"");
											 if (tdTextVal > MaxTdTextVal){
												 MaxTdTextVal = tdTextVal;
												 } 
										 });
										 TotalTblWidth = TotalTblWidth + MaxTdTextVal + 4; // For Extra space td content
									 }
								}
							 	layerWidth = layerWidth-16; // padding top,bottom 16px reduced
							 	if(TotalTblWidth < layerWidth){
								   	   $('.'+exportID+' #reptTableDashboardID_wrapper').css('width',TotalTblWidth+ "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll').css('width',$('#reptTableDashboardID_wrapper').width()+2+ "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width',TotalTblWidth + "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('float','left');
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',TotalTblWidth + "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',TotalTblWidth + "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',TotalTblWidth + "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width',$('#reptTableDashboardID_wrapper').width() + "px");
									   $('.'+exportID+' #reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll').width()+ "px");
								 }else{
									 tblWidthBigg ="Y";
								 }
								 var tblBodyContentHeight = $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').height();
								 var tblHeaderContentHeight = $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
								 var tblTitleHeight = $('.'+exportID+' #reptTableDashboardID_wrapper').parent().prev().height();
								 var ContainerTopBottomPadding = 16;
								 var curTblBodyHeight = layerHeight - (ContainerTopBottomPadding + tblTitleHeight + tblHeaderContentHeight);
								 if(curTblBodyHeight < tblBodyContentHeight){
									   tblHeightBigg = "Y";
								 }
			  				},200); 
			  				
				  			setTimeout(function () { 
					  			reptTableVar.fnAdjustColumnSizing();
				  			},300);
				  			setTimeout(function (){
						  		   if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
							  			var FinalWidthSet = $('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width();
						  				FinalWidthSet = FinalWidthSet+18;
						  				$('.'+exportID+' #reptTableDashboardID_wrapper').css('width',FinalWidthSet + "px");
										$('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll').css('width',$('#reptTableDashboardID_wrapper').width()+2+ "px");
										$('.'+exportID+' #reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll').width() + "px");
							  		}else{
							  			$('.'+exportID+' #reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+ "px !important");
								  		}
					  		 	    reptTableVar.fnAdjustColumnSizing(); 
				  			},500);
				  			 
					        $('.'+exportID+' .dashboardTable').css('width','auto');
					        $('.'+exportID+' .dashboardTable').css('overflow','visible');

							setTimeout(function(){
							  var scrollYHeight=$('.'+exportID+' #reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody').height();
							  document.getElementById('hiddtxtTblHeight').value = scrollYHeight;
					        }, 1000); 
			  		 	 }
				 } // if  table.length > 1
		 } // if  table.length > 0

		   if($("."+exportID+" .dashboardTable").length > 0 ){
			    $("."+exportID+" .dashboardTable").css('width','auto');
				$("."+exportID+" .dashboardTable").css({"border":"1px solid #3D5C71"});
			 }
			if($("#reptPanelDashboard ."+exportID+" table").length > 0 ){ 
				$("."+exportID+" .dashboardTable table tr td").css({ "text-stroke":"0px", "-webkit-text-stroke":"0px"});
				$("."+exportID+" .dashboardTable table tr th").css({"position":"static","z-index":"1"});
				$(".viewRept_bottom").css({ "padding":"10px"}); 
				 if(theadTHFontSize == undefined || theadTHFontSize == null || theadTHFontSize == ""){
					if(window.height <= 768){
						theadTHFontSize ='10px';
						tbodyTHFontSize ='10px';
					}else{
						theadTHFontSize ='12px';
						tbodyTHFontSize ='12px';
					}
				 }
				$("."+exportID+" .dashboardTable table").css({ "border-collapse":"collapse", "font-size":theadTHFontSize});  
				$("."+exportID+" .dashboardTable table thead tr th").css({"font-size":theadTHFontSize,"padding":"3px 5px"}); 
				$("."+exportID+" .dashboardTable table tbody tr td").css({"font-size":tbodyTHFontSize, "padding":"3px 5px"}); 
			} 
			$("."+exportID+" .dPanelBottom").css({ "margin-top":"15px"});				 				  							
			$("#reptPanelDashboard").css('height',PrevScreenHeightND1 + "px");															
			$("#reptPanelDashboard").css('overflow','auto');															
			$("#reptPanelDashboard").css('border','1px solid #999');																						 
			$(mainParentNode).css('height',PrevScreenHeightND2 + "px");
			$("#reptPanelDashboard svg").each(function(){
				var svgParentId = $(this).parent().get(0).id
				if (document.getElementById(svgParentId).style.display =='none'){
					document.getElementById(svgParentId).style.display = 'inline-block'; 
				} 						 
		    });	
  }// End fnAlignDefault()

function fnAligneDataTableBeforeCapture(exportID){
		$("#reptPanelDashboard").css({"overflow":"visible","min-height":"400px","height":"auto","border":"none" });				  
		$(".dPanelBottom").css({ "margin-top":"0px"});
		if($("#reptPanelDashboard > ."+exportID+" svg").length > 0 ){
			$("#reptPanelDashboard > ."+exportID+" svg").each(function(){
				$("#reptPanelDashboard > ."+exportID+" img").css({ "display":"inline-block"});
				var svgParentId = $(this).parent().get(0).id
				document.getElementById(svgParentId).style.display = 'none'; 													 
		 	});
	    }	
		// Table Data Align before capture the image 
		 if($("."+exportID+" table").length > 0 ){ 
			 if($("."+exportID+" #reptTableDashboardID_wrapper").length > 0 ){
				  $("."+exportID+" #reptTableDashboardID").dataTable().fnDestroy();
			  }
			  $("."+exportID+" .dashboardTable").css({"border":"none"});							 
			  $("."+exportID+" .dashboardTable table").css({ "border-collapse":"separate"});
			  $("."+exportID+" .dashboardTable table tr th").css({"position":"relative","z-index":"99999"});	
			  					 
			  $("."+exportID+" table").each(function(){
			  	var tbloutDIVwidth = $(this).parent().width();
			  	var tblinnerwidth = $(this).width();
			  	var tblDIVDtblwidthDef =  tblinnerwidth - tbloutDIVwidth;	 			  	
			  	if(tbloutDIVwidth<=tblinnerwidth){ 
					 $(".viewRept_bottom").css({ "padding":"0px"});										 
					 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"8.3pt", "padding":"3px 2px"});
					 $("."+exportID+" .dashboardTable table tr td").css({ "text-stroke":"0.4px", "-webkit-text-stroke":"0.4px"});
					 if ($(window).width() > 1152) {
						var reportTitleTmp2 = $(".reportTitle").text(); 		
						if (reportTitleTmp2 == "Analysis Of Classified Accounts By Class (13 Months)"){	
							 $("."+exportID+" .dashboardTable table").css({ "font-size":"6.4pt"});
							 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"6.4pt", "padding":"1px 1px"});
							 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"6.4pt", "padding":"1px 1px"});
						}											    
					  }  	
					  if(tblDIVDtblwidthDef>=(95.6/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4pt", "padding":"1px 1px"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4pt", "padding":"1px 1px"});
					   }else if(tblDIVDtblwidthDef>=(90.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(95.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"}); 
					   }else if(tblDIVDtblwidthDef>=(85.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(90.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"}); 
					   }else if(tblDIVDtblwidthDef>=(80.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(85.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"}); 
					   }else if(tblDIVDtblwidthDef>=(75.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(80.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"});
					   }else if(tblDIVDtblwidthDef>=(70.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(75.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"});
					   }else if(tblDIVDtblwidthDef>=(65.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(70.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"});
					   }else if(tblDIVDtblwidthDef>=(60.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(65.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4.2pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4.2pt", "padding":"2px 1px"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4.2pt", "padding":"2px 1px"});
					   }else if(tblDIVDtblwidthDef>=(55.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(60.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4.4pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4.4pt", "padding":"2px 1px"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4.4pt", "padding":"2px 1px"});
					   }else if(tblDIVDtblwidthDef>=(50.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(55.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4.6pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4.6pt", "padding":"2px 1px"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4.6pt", "padding":"2px 1px"});
					   }else if(tblDIVDtblwidthDef>=(45.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(50.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"4.8pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"4.8pt"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"4.8pt"});
						}else if(tblDIVDtblwidthDef>=(40.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(45.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"5pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"5pt"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"5pt"});
						}else if(tblDIVDtblwidthDef>=(35.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(40.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"5.2pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"5.2pt"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"5.2pt"});
						}else if(tblDIVDtblwidthDef>=(30.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(35.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"5.4pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"5.4pt"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"5.4pt"});
						}else if(tblDIVDtblwidthDef>=(25.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(30.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"5.8pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"5.8pt"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"5.8pt"});
					   }else if(tblDIVDtblwidthDef>=(20.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(25.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"6pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"6pt"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"6pt"});
					   }else if(tblDIVDtblwidthDef>=(15.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(20.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"6.2pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"6.2pt"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"6.2pt"});
					   }else if(tblDIVDtblwidthDef>=(10.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(15.5/100)*tbloutDIVwidth){
						 $("."+exportID+" .dashboardTable table").css({ "font-size":"6.4pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"6.4pt"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"6.4pt"});
					   }else if(tblDIVDtblwidthDef>=(5.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(10.5/100)*tbloutDIVwidth){
					    $("."+exportID+" .dashboardTable table").css({ "font-size":"6.6pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"6.6pt"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"6.6pt"});
					   }else if(tblDIVDtblwidthDef>=(1/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(5.5/100)*tbloutDIVwidth){
					     $("."+exportID+" .dashboardTable table").css({ "font-size":"6.8pt"});
						 $("."+exportID+" .dashboardTable table tr th").css({ "font-size":"6.8pt"});
						 $("."+exportID+" .dashboardTable table tr td").css({"font-size":"6.8pt"});
					   }									      
					 $('.dPanelRight').css({"height":"auto"});									  
				 }	// End tbloutDIVwidth<=tblinnerwidth		 		 		 				 													 
			 }); // for each table in Container					 
	 	$("."+exportID+" .dashboardTable table").css({"width":"100%"});	 			 		
	 } 
	 $('body').css({"overflow":"visible"});	
  } // End Table Alignment

function fnExportToPDF(getDataImage,imgWidth,imgHeight){
	var JSON0 = "";
	var JSON1 = "";
	var JSON2 = "";
	var JSON3 = "";
	var JSON4 = "";
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	if (getDataImage[0] !="" && getDataImage[0] !="undefined" && getDataImage[0] !=null ){JSON0=getDataImage[0];}
	if (getDataImage[1] !="" && getDataImage[1] !="undefined" && getDataImage[1] !=null ){JSON1=getDataImage[1];}
	if (getDataImage[2] !="" && getDataImage[2] !="undefined" && getDataImage[2] !=null ){JSON2=getDataImage[2];}
	if (getDataImage[3] !="" && getDataImage[3] !="undefined" && getDataImage[3] !=null ){JSON3=getDataImage[3];}
	if (getDataImage[4] !="" && getDataImage[4] !="undefined" && getDataImage[4] !=null ){JSON4=getDataImage[4];}
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({ 
			url: 'exportDashBoardPdf.html?',
		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	data: {JSONKey0: JSON0,JSONKey1 : JSON1,JSONKey2 : JSON2,JSONKey3 : JSON3,JSONKey4 : JSON4,orientation : 'P',imageWidth : imgWidth,imageHeight : imgHeight,csrfPreventionSalt:saltToken},
		 	success: function (data, textStatus ){
		        var fileName = "<%=reportsWriterVb.getReportTitle()%>.pdf";
		 		var reportTitleTmp = encodeURIComponent(fileName);
			 	var myWindow =("ExportXlsServlet?fileType=.pdf&fileName="+reportTitleTmp+"")
			        myWindow = window.open(myWindow);
					 setTimeout(function(){
						 document.getElementById('textimgloading').value ="0";
							 $("#reptPanelDashboard > div").each(function(index){
								 var exportID =$(this).attr('class');
								 if($('.'+exportID+'')){
									 if($("."+exportID+" img").length > 0 ){
										$("."+exportID+" img").remove();
									 }
									 fnAlignDefault(exportID);
								 }
							 });
							 if(document.getElementById('textimgloading').value == '0'){						 	 				 
							 document.getElementById('dialog').style.display = 'none';
				 			 document.getElementById('dialog_overlay').style.display = 'none';
				 			 document.getElementById('dialog_overlay').style.opacity = '0.3';
							 }
					 },1000);
		    },
		    error: function (XMLHttpRequest, textStatus, errorThrown) {
		   	 	setTimeout(function(){	
					 document.getElementById('textimgloading').value ="0";
						 $("#reptPanelDashboard > div").each(function(index){
							 var exportID =$(this).attr('class');
							 if($('.'+exportID+'')){
								 if($("."+exportID+" img").length > 0 ){
									 $("."+exportID+" img").remove();
									 fnAlignDefault(exportID);
								 }
							 }
						 });
						 if(document.getElementById('textimgloading').value == '0'){						 	 				 
						 	document.getElementById('dialog').style.display = 'none';
			 				 document.getElementById('dialog_overlay').style.display = 'none';
			 			 	document.getElementById('dialog_overlay').style.opacity = '0.3';
						 }
			 		},1000);
			     $.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
					    type:"error"
				});
		   }  								 
	}); 
}
  
function fnExcelExportCall(){
		if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			var queryString="";
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
			//var myJsonString = JSON.stringify(chartImagList);

				var repData=eval("data"+$("#btnExl").attr('data-reportid'));
				var actID =tabs.getActiveTab().contentEl;
		    	 for(var k=0; k<chartARR.length; k++){
		    		 $('#'+actID+'').append("<div id='"+chartREPF[k]+"' style='width:"+chartREPW[k]+"px;height:"+chartREPH[k]+"px;'></div>");
		    		 var dataString =chartARR[k];
		    		 var dataStringSWF =chartSWFF[k];
		    		 FusionCharts.setCurrentRenderer('javascript');
		    		 if  ( FusionCharts("T" ) )
		    			 FusionCharts( "T" ).dispose();
		    		 var T = new FusionCharts('FusionCharts/'+dataStringSWF+'.swf','chart'+k+'', '100%', '100%', '0', '1');
		    		 T.setXMLData( dataString );
		    		 T.render(chartREPF[k]);
		    	 }
		    	 setTimeout(function(){
					var chartImagList = SVGtoCanvasFunForExcel();
					var imgDataObj = {'dataUriArray':chartImagList};
					repData.reportData["chartImgList"]=chartImagList;
					repData.reportData["makerName"]="Export";
					replaceAmpersand(repData);
					 if(ajx_req1){
						  	ajx_req1.abort();
					   	}
					    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
			    url: "ReportsDashboardTabsXls.html?"+queryString,
			    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			    cache: false,
			    async:false,
			    beforeSend: function (){
			     	showProgressBar();
			    },
			    complete: function (){
					 var actID =tabs.getActiveTab().contentEl;
				    for(var k=0; k<chartARR.length; k++){
				    		var val=chartREPF[k];
		    			 $('#'+actID+' #'+val+'').remove();
		    		 } 
				    chartARR =[];
				    chartSWFF =[];
				    chartREPF =[];
				    chartREPW =[];
				    chartREPH =[];
			     hideProgressBar();
			    },
			    data: repData.reportData,
				success: function (data, textStatus ){
					chartImagList =[];
					chartImgArray =[];
			        var fileName = repData.reportData.reportTitle+".xlsx";
			        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
			    },error: function (XMLHttpRequest, textStatus, errorThrown) {
				        $.msgBox({
							title:"<message:message code='error' javaScriptEscape='true' />",
						    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
						    type:"error"
						});
		    	}  
		 	});
					}, 1000);

		}  
		    	 
}
function sleep(milliseconds) {
  const date = Date.now();
  let currentDate = null;
  do {
    currentDate = Date.now();
  } while (currentDate - date < milliseconds);
}
function SVGtoCanvasFunForExcel(){
	/* var chartImgArrayNew = [];
	if ($("#reptPanelDashboard svg").length > 0){	
		$("#reptPanelDashboard svg").each(function(idx){
			debugger;
				tabs.setActiveTab((idx+1));
				//alert(idx);
				var chartContainer = $(this).parent().parent().get(0)
				var chartDoc = chartContainer.ownerDocument;
				//sleep(2000);
				chartImgArrayNew.push(getImgDataForExcel(chartContainer));
		});
	} */
	var chartImgArrayNew = [];
	var actID =tabs.getActiveTab().contentEl;
	if ($("#"+actID+" svg").length > 0){	
		$("#"+actID+" svg").each(function(i){
			var chartContainer = $(this).parent().parent().get(0)
			chartImgArrayNew.push(getImgDataForExcel(chartContainer));
		});
	}
	return chartImgArrayNew;
}
function SVGtoCanvasFunForExcel1(){
	if ($("#reptPanelDashboard svg").length > 0){	
		$("#reptPanelDashboard svg").each(function(i){
			debugger;
			setTimeout(function(){
				tabs.setActiveTab((i+1));
			}, 1000);
			//for(var idx = 0; idx < tabCount; idx++){
				//tabs.remove(1);
				
				//tabs.remove(2);
				
				var chartContainer = $(this).parent().parent().get(0)
				var chartDoc = chartContainer.ownerDocument;
				console.log("chartContainer : "+chartContainer);
				
				 /* if(i == 1){
					sleep(5000);
					chartImgArray.push(getImgDataForExcel(chartContainer));
				 }else{
					 chartImgArray.push(getImgDataForExcel(chartContainer));
				 } */
				 sleep(2000);	
				 chartImgArray.push(getImgDataForExcel(chartContainer));
				/* if(i == 0){
					idx = 1;
					setTimeout(function(){
						tabs.setActiveTab(idx);
						chartImgArray.push(getImgDataForExcel(chartContainer));
					}, 5000);
				}else{
					idx = 2;
					setTimeout(function(){
						tabs.setActiveTab(idx);
						chartImgArray.push(getImgDataForExcel(chartContainer));
					}, 10000);
				} */
				
			//}
		});
	}
	sleep(10000);
	return chartImgArray; 
}
 function getImgDataForExcel(chartContainer) {
//	debugger;
	// console.log("chartContainer : "+chartContainer);
	 var chartArea = chartContainer.getElementsByTagName('svg')[0].parentNode;	   
        var svg = chartArea.innerHTML;
        	svg = svg.replace(/>\s+/g, ">").replace(/\s+</g, "<");
        var chartDoc = chartContainer.ownerDocument;
        var canvas = chartDoc.createElement('canvas');
        canvas.setAttribute('width', (chartArea.offsetWidth * 5));
        canvas.setAttribute('height', (chartArea.offsetHeight * 5));        
        canvas.setAttribute(
            'style',
            'position: absolute; ' +
            'top: ' + (-chartArea.offsetHeight * 2) + 'px;' +
            'left: ' + (-chartArea.offsetWidth * 2) + 'px;'); 
        canvg(canvas, svg);
		var dataUriImage = canvas.toDataURL('image/png');
	return chartContainer.id+"-"+dataUriImage;   	 
  }
  
 function replaceAmpersand(repData){
	if(repData.reportData["promptId1"]){
	  	var t=repData.reportData["promptId1.selectedValue1.field1"];
    	var wysiwyg_clean = t.replace('&amp;','&');
    	repData.reportData["promptId1.selectedValue1.field1"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId1"]){
    	var t=repData.reportData["promptId1.selectedValue1.field2"];
    	var wysiwyg_clean = t.replace('&amp;','&');
    	repData.reportData["promptId1.selectedValue1.field2"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId2"]){
    	   var t=repData.reportData["promptId2.selectedValue1.field1"];
    	   var wysiwyg_clean = t.replace('&amp;','&');
    	   repData.reportData["promptId2.selectedValue1.field1"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId2"]){
       var t=repData.reportData["promptId2.selectedValue1.field2"];
   	   var wysiwyg_clean = t.replace('&amp;','&');
   	   repData.reportData["promptId2.selectedValue1.field2"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId3"]){
    	var t=repData.reportData["promptId3.selectedValue1.field1"];
      	var wysiwyg_clean = t.replace('&amp;','&');
      	repData.reportData["promptId3.selectedValue1.field1"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId3"]){
    	var t=repData.reportData["promptId3.selectedValue1.field2"];
      	var wysiwyg_clean = t.replace('&amp;','&');
      	repData.reportData["promptId3.selectedValue1.field2"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId4"]){
    	var t=repData.reportData["promptId4.selectedValue1.field1"];
      	var wysiwyg_clean = t.replace('&amp;','&');
      	repData.reportData["promptId4.selectedValue1.field1"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId4"]){
     	var t=repData.reportData["promptId4.selectedValue1.field2"];
      	var wysiwyg_clean = t.replace('&amp;','&');
      	repData.reportData["promptId4.selectedValue1.field2"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId5"]){
    	var t=repData.reportData["promptId5.selectedValue1.field1"];
      	var wysiwyg_clean = t.replace('&amp;','&');
      	repData.reportData["promptId5.selectedValue1.field1"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId5"]){
    	var t=repData.reportData["promptId5.selectedValue1.field2"];
      	var wysiwyg_clean = t.replace('&amp;','&');
      	repData.reportData["promptId5.selectedValue1.field2"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId6"]){
    	var t=repData.reportData["promptId6.selectedValue1.field1"];
      	var wysiwyg_clean = t.replace('&amp;','&');
      	repData.reportData["promptId6.selectedValue1.field1"]=wysiwyg_clean;
    }
    if(repData.reportData["promptId6"]){
      	var t=repData.reportData["promptId6.selectedValue1.field2"];
      	var wysiwyg_clean = t.replace('&amp;','&');
      	repData.reportData["promptId6.selectedValue1.field2"]=wysiwyg_clean;
    }
}
</script>