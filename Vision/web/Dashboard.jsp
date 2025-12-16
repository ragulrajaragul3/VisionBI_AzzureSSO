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
ExceptionCode result = null;
String fcChartType;%>
<%if(request.getAttribute("DashboardPageLoadValues") != null){
	result = (ExceptionCode)request.getAttribute("DashboardPageLoadValues");
	prompts = (List<PromptIdsVb>)request.getAttribute("prompts");
	reportsWriterVb = (ReportsWriterVb)result.getOtherInfo();
	listReportWriter = (ArrayList)reportsWriterVb.getChildren();
}%>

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
	border: 1px solid #999;
	padding:8px;
}
.dPanelRight{
	border: 1px solid #999;
	padding:8px;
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
	border:1px solid #3D5C71;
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
	font-size:10px;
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
-->
</style>
<div class="viewRept_top">
	<div class="section group">
		<table style="width:100%; margin-top:5px; margin-bottom:5px;" border="0">
		  <tr>
		    <td width="10%"><img id="img1" src="images/vision-logo.png"/></td>
		    <td>
		    <div class="CenterDiv">
	<p class="reportTitle" style="font-size:15px"><%=reportsWriterVb.getReportTitle()%></p>
	<% if(prompts != null &&  prompts.size() > 0){
			int cnt = 1;
			String prvCtrl = "";
			String lbl="";
			boolean isRange = false;
			boolean isNewLabel = true;
			boolean isLastRangePrompt = false;%>
			<table id="reptTableHeader" style="height:100%; width:auto; text-align: center; line-height:22px; font-weight: bold;" align="center">
			<tr><td>	
			<% for(PromptIdsVb promptIdsVbTemp12:prompts){
				if("HIDDEN".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())){
					cnt++;
					continue;
				}%>
			<%if(cnt==3){
				cnt = 1;
				if(!"RANGE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType()))%>
					<script>$("#headerPanel").height("+=30");</script>
					 
			<% }
			if("COMBO".equalsIgnoreCase(promptIdsVbTemp12.getPromptType()) || 
					"TREE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())||
					promptIdsVbTemp12.getPromptType().indexOf("TEXT") >=0){%>
				<div style="padding-right:25px; float:left; line-height:22px; width:auto;"><%=promptIdsVbTemp12.getPromptString() + " : "%> 
				<% String promptStrData = "";
				if(promptIdsVbTemp12.getPromptType().indexOf("TEXT") >=0){
					promptStrData = promptIdsVbTemp12.getSelectedValue1().getField1();
				}else{
					if(promptIdsVbTemp12.getSelectedValue1()!=null){
						promptStrData = promptIdsVbTemp12.getSelectedValue1().getField2();
					}else{}
				}
				prvCtrl = promptIdsVbTemp12.getPromptType();
				isNewLabel = false;
				isLastRangePrompt = false;%> <%=promptStrData%></div>
			<% }else if("RANGE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())){
				if(ValidationUtil.isValid(prvCtrl)){
					if(!isNewLabel && lbl != ""){
						lbl = lbl.trim();%>
						 
				<% }}%>
				<script>$("#headerPanel").height("+=30");</script>
				<div style="padding-right:25px;"><message:message code='enterrangeforAmountFrom' /> : <%=promptIdsVbTemp12.getSelectedValue1().getField1()%></div>
				<div><message:message code='to' /> : <%=promptIdsVbTemp12.getSelectedValue2().getField1()%></div>
				<%isRange = true; isLastRangePrompt = true;
			}else{%>
				<div><%=promptIdsVbTemp12.getPromptString() + " : " %> <%=promptIdsVbTemp12.getSelectedValue1().getField2() %></div>
				<% prvCtrl = promptIdsVbTemp12.getPromptType();
				isNewLabel = false;
				isLastRangePrompt = false;
			}
			cnt++;
		}
		if(!isLastRangePrompt){
			//lbl.text = StringUtil.rtrim(lbl.text);
			//labelHboxHolder.addChild(lbl);
		} %>
		</td></tr></table>
		<%}%>  
		 
		  </div>
		    </td>		
		    <td width="10%" align="right">  <img id="img2" style="padding-right: 15px;" src="images/Sunoida.png"/> </td>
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
		 <img style="padding-left:5px;cursor:pointer;" id="btnPdf" class="pdf" src="images/pdf_icon.gif" title="<message:message code='pdf' />"/>
	</div>
</div>
<%if(result.getErrorCode()!=1){%>
<script>
var getErrorMsg ='<%=result.getErrorMsg()%>'; 
$.msgBox({
	title:"<message:message code='error' javaScriptEscape='true' />", 
	    content:getErrorMsg,
	    type:"error"
	});
</script>
<div id="reptPanelDashboard" class="viewRept_bottom" style="height:480px;"> 
</div>
<%}else if(result.getErrorCode()==41){%>
<div class="viewRept_bottom" style="padding:0!important;height:480px;font-weight:bold;">
<%=result.getErrorMsg()%>
</div>
<%}else if(result.getErrorCode()==20){%>
<div class="viewRept_bottom" style="padding:0!important;height:480px;font-weight:bold;">
<%=result.getErrorMsg()%>
</div>
<%}else{
int dblWidthCount=0;
int loopCount=0;
int panelCount=0;
int gridUniq=0;
int panelOne=0;
int panelTree=0;
%>
<div id="reptPanelDashboard" class="viewRept_bottom" style="overflow:auto;">
	<%for(loopCount=0;loopCount<listReportWriter.size();loopCount++){
					if(listReportWriter.get(loopCount).getErrorStatus().equals("1")){
						continue;
					}else{
						panelCount++;
						}
					RsDashboardVb rasDashboardvbTemp1  = listReportWriter.get(loopCount).getDashboards();
					if(panelCount == 1){
						if("Y".equalsIgnoreCase(rasDashboardvbTemp1.getDoubleWidthFlag())){%>
							<div class="dPanelTop">
								<div id="panel12" class="dPanelRight">
									<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
									<%=createChartComp(loopCount)%>
								</div>
							</div>
						<%dblWidthCount++;
							panelOne++;
						}else{
							gridUniq++;%>
							<div class="dPanelTop">
								<div id="panel11" class="dPanelLeft">
									<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
									<%=createChartComp(loopCount)%>
								</div>
					<%}}else if (panelCount == 2){
						if("Y".equalsIgnoreCase(rasDashboardvbTemp1.getDoubleWidthFlag())){
							if(dblWidthCount>0){%>
								<div class="dPanelBottom">
									<div id="panel22" class="dPanelRight">
										<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
										<%=createChartComp(loopCount)%>
									</div>
								</div>
							<%}else{%>
								<div id="panel12" class="dPanelRight" style="width:48%;float:right;">
									<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
									<%=createChartComp(loopCount)%>
								</div>
								<br style="clear:both;"/>
								</div>
							<%}%>	
					<%dblWidthCount++;}else{			
							if(gridUniq>0){%>
							   <div id="panel12" class="dPanelRight" style="width:48%;float:right;">
									<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
									<%=createChartComp(loopCount)%>
								</div>
						 </div> 
							<%}else{%>
							 <div class="dPanelBottom">
								 <div id="panel12" class="dPanelLeft" style="width:48%;float:left;">
									 <div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
									 <%=createChartComp(loopCount)%>
								 </div>
							<%}%>
						<!-- </div> -->
					<%}}else if(panelCount == 3){
						if("Y".equalsIgnoreCase(rasDashboardvbTemp1.getDoubleWidthFlag())){
							if(dblWidthCount>0){%>
								<div class="dPanelBottom">
									<div id="panel21" class="dPanelRight">
										<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
										<%=createChartComp(loopCount)%>
									</div>
									<br style="clear:both;"/>
								</div>
							<%}else{%>
							<%}%>
						<%}else{
							panelTree++;
								if(panelOne>0){%>
									<div id="panel21" class="dPanelRight" style="width:48%;float:right;">
										<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
										<%=createChartComp(loopCount)%>
									</div>
								</div>							
							<% }else{%>
								<div class="dPanelBottom">
									<div id="panel21" class="dPanelLeft" style="width:48%;float:left;">
										<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
										<%=createChartComp(loopCount)%>
									</div> 
								<%}%>
							
			<%-- 			 if(dblWidthCount>0){%>
							<div class="dPanelBottom">
								<div id="panel21" class="dPanelRight">
									<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
									<%=createChartComp(loopCount)%>
								</div>
								<br style="clear:both;"/>
							 </div>
						<%}%>   
							<!-- <div class="dPanelBottom"> -->
							<div id="panel21" class="dPanelRight">
								<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
								<%=createChartComp(loopCount)%>
							</div>
							</div>	--%>		 
					<%}}else if (panelCount == 4){
						if("Y".equalsIgnoreCase(rasDashboardvbTemp1.getDoubleWidthFlag())){
							if(dblWidthCount>0){%>
								<div class="dPanelBottom">
								<div id="panel21" class="dPanelRight">
									<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
									<%=createChartComp(loopCount)%>
								</div>
								<br style="clear:both;"/>
								</div>
							<%}else{%>
							<%}%>
						<%}else{%>
								<div id="panel22" class="dPanelRight" style="width:48%;float:right;">
									<div class="dashboardPanelHeader"><%=listReportWriter.get(loopCount).getReportTitle()%></div>
									<%=createChartComp(loopCount)%>
								</div>
							</div>
					<%}}%>
			
		<%}%> <!-- End Loop  -->
 <%if(panelCount == 0){
	 result.setErrorCode(41);
	 if(result.getErrorCode()==41){ %>
	 	 <script>
			$.msgBox({
				title:"<message:message code='reportSuite' javaScriptEscape='true' />", 
				    content:"<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />",
				    type:"info"
				});
		</script>
	 <%}}%>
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
public StringBuffer createChartComp(int lC){
	String chartType = "";
	if(listReportWriter.get(lC).getDashboards().getDefaultChartType()>0){
		chartType = getChartType(listReportWriter.get(lC).getDashboards().getDefaultChartType());
	}
	StringBuffer htmlData = new StringBuffer();
	StringBuffer chartData = new StringBuffer();
	StringBuffer chartData1 = new StringBuffer();
	ReportsWriterVb reportsWriterVb=listReportWriter.get(lC);
	if("G".equalsIgnoreCase(listReportWriter.get(lC).getDisplayType())){
		columnHeaders =(ArrayList<ColumnHeadersVb>)reportsWriterVb.getColumnHeaders();
		reportData = (List<ReportStgVb>)reportsWriterVb.getReportsData();
		htmlData.append("<div class='dashboardTable'><table class='reptTable"+reportsWriterVb.getReportId()+"' id='reptTableDashboardID' width='100%'><thead><tr>");
		
		int headerCnt=0;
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
					htmlData.append("<script>$('#column"+loopCount+"').attr('colspan',"+colSpan+");</script>");
			}	
		}else if(columnHeaders != null){
			for(ColumnHeadersVb columnHeadersVb:columnHeaders){
				headerCnt++;
				htmlData.append("<th  style='font-weight:bold; white-space:nowrap;'>"+columnHeadersVb.getCaption()+"</th>");
			}
		}
		htmlData.append("</thead></tr><tbody>");
		if(reportData != null && columnHeaders != null) for(ReportStgVb reportStgVb:reportData){
			boolean fontWeight = "S".equalsIgnoreCase(reportStgVb.getFormatType()) || "G".equalsIgnoreCase(reportStgVb.getFormatType());
			htmlData.append("<tr>");
			for(int loopCount =0; loopCount < headerCnt; loopCount++){
				int index = 0;
				String styleFontWeight=fontWeight?"font-weight:bold":"";
				String type = (reportsWriterVb.getLabelColCount() - (loopCount+1)) >= 0 ? ExcelExportUtil.CAP_COL : ExcelExportUtil.DATA_COL;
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
		return htmlData;
	}else{
		if(isFCChartType(listReportWriter.get(lC).getDashboards().getDefaultChartType())){
			fcChartType = chartType;
			String reptId=listReportWriter.get(lC).getReportId();
			String reptTitle = listReportWriter.get(lC).getReportTitle();
			try{
				chartData.append(transposeDataForFCChartType(listReportWriter.get(lC),chartType,reptTitle,lC+1));
			}catch(Error error){
				htmlData.append("<script>alert('Invalida report configuration for Report Id"+listReportWriter.get(lC).getReportType()+"');</script>");
				return htmlData;
			}
			htmlData.append("<div id='div"+reptId+"'></div>");
			htmlData.append("<script>var dataString ='"+chartData+"';FusionCharts.setCurrentRenderer('javascript'); if(typeof T"+reptId+" != 'undefined'){T"+reptId+" = null;$('#chart"+reptId+"').remove();FusionCharts('chart"+reptId+"').dispose();} var T"+reptId+" = new FusionCharts('FusionCharts/"+fcChartType+".swf','chart"+reptId+"', '85%', '70%', '0', '1');T"+reptId+".setXMLData( dataString );T"+reptId+".render('div"+reptId+"');</script>");
			System.out.println("DD Flag : "+reportsWriterVb.isDrillFlag());
			if(reportsWriterVb.isDrillFlag()){
				chartData1 = ddDataPush(reportsWriterVb);
				htmlData.append(chartData1);
			}
		}
		return htmlData;
	}
}
public StringBuffer ddDataPush(ReportsWriterVb reportsWriterVbTemp){
	StringBuffer ddData = new StringBuffer();
	ddData.append("<script>drillDownData"+reportsWriterVbTemp.getReportId()+"=$.extend( true, {}, data"+reportsWriterVb.getReportId()+" );");
	ddData.append("reportTypeTemp ='"+reportsWriterVbTemp.getDrilDownList().get(0).getReportType()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportType']='"+reportsWriterVbTemp.getDrilDownList().get(0).getReportType()+"';");
	ddData.append("if(reportTypeTemp == 'L'){drillDownData"+reportsWriterVbTemp.getReportId()+"['reportUrl']='ListReport.html';}else if(reportTypeTemp == 'R'|| reportTypeTemp == 'G'){drillDownData"+reportsWriterVbTemp.getReportId()+"['reportUrl'] ='ReportsDisplay.html';}else if(reportTypeTemp == 'D'){drillDownData"+reportsWriterVbTemp.getReportId()+"['reportUrl']='Dashboard.html';}");	
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['reportId']='"+reportsWriterVbTemp.getDrilDownList().get(0).getReportId()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['drillDownId']='"+reportsWriterVbTemp.getDrilDownList().get(0).getDrillDownId()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['reportTitle']='"+reportsWriterVbTemp.getDrilDownList().get(0).getReportTitle()+"';");
	ddData.append("drillDownData"+reportsWriterVbTemp.getReportId()+"['reportData']['scalingFactor']='"+reportsWriterVbTemp.getDrilDownList().get(0).getScalingFactor()+"';");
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
var errCode ='<%=result.getErrorCode()%>';
var Orientation ='<%=reportsWriterVb.getOrientation()%>';
var chartImgArray = [];
document.getElementById('hiddtxtErrorCodeR').value=errCode;
function numberWithCommas(x) {
    return x.toString().replace(/\B(?=(?:\d{3})+(?!\d))/g, ",");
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
//set.setAttribute("link", "javaScript:isJavaScriptCall=true;dashboardClickHandlerDashboardDD();");
var promptsCount = "<%=prompts.size()%>";
function dashboardClickHandlerDashboardDD(el,repTablVar,repDDVar,offSet, ddKeyId, ddKeyalue, ddKeyLabel){
	//alert("ddKeyId : "+ddKeyId+" ddKeyalue : "+ddKeyalue+" ddKeyLabel : "+ddKeyLabel);
/* 	ddKeyId = "DD Key Id"
	ddKeyLabel = "DD Key Label";
	ddKeyalue = "DD Key Value"; */
	eval(repDDVar+"['reportData']['promptString"+(parseInt(promptsCount)+1)+"'] ='"+ddKeyLabel+"'");
	eval(repDDVar+"['reportData']['promptId"+(parseInt(promptsCount)+1)+".selectedValue1.field2'] ='"+ddKeyLabel+"'");
	eval(repDDVar+"['reportData']['promptId"+(parseInt(promptsCount)+1)+".selectedValue1.field1'] ='"+ddKeyId+"'");
	eval('loadReport('+repDDVar+')');	
}
// dashboardClickHandlerDD(this,\".reptTable"+reportsWriterVb.getReportId()+"\",\"drillDownData"+reportsWriterVb.getReportId()+"\","+prompts.size()+");
$( document ).ready(function() {
		
	if ($('.dPanelRight').length > 0)
 	  {	
 		setTimeout(function(){
     		$('.dPanelRight').css('height', 'auto');
     		// If single chart
     		if ($('.dPanelLeft').length == 0){
     			$('.dPanelRight').css('width', '98.5%');
         		}
     		}, 1000);
 	  }		            	
 	 if ($('.dPanelLeft').length > 0)
 	  {	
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

var errCode ='<%=result.getErrorCode()%>';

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

	  $('#btnPdf').on( "click", function() {
				if(errCode == 1){
				    document.getElementById('textimgloading').value ='1';
				    if(document.getElementById('textimgloading').value == '1')
						{  
						  document.getElementById('dialog').style.display = 'block';
						  document.getElementById('dialog_overlay').style.display = 'block';
						  document.getElementById('dialog_overlay').style.opacity = '0.9';					   
						  setTimeout(function(){    															
							 GetPagePrintFun();		
							 },1000);							     						 						  
						 } 	
			   }else{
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
	  
}); // document.ready End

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
var chartImgArray = [];
function fnExcelExportCall(){
	if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
		var chartImagList = SVGtoCanvasFunForExcel();
		//var myJsonString = JSON.stringify(chartImagList);
		var imgDataObj = {'dataUriArray':chartImagList};
		var repData=eval("data"+$("#btnExl").attr('data-reportid'));
		repData.reportData["makerName"]="Export";
		repData.reportData["chartImgList"]=chartImagList;
		replaceAmpersand(repData);
		if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
		    url: "ReportsDashboardXls.html",
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    cache: false,
		    beforeSend: function (){
		     //showProgressBar();
		    },
		    complete: function (){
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
	}  
}
function SVGtoCanvasFunForExcel(){
	if ($("#reptPanelDashboard svg").length > 0){	
		$("#reptPanelDashboard svg").each(function(){
			var chartContainer = $(this).parent().parent().get(0)
			var chartDoc = chartContainer.ownerDocument;
			chartImgArray.push(getImgDataForExcel(chartContainer));
		});
	}
	return chartImgArray; 
}
function getImgDataForExcel(chartContainer) {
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
return dataUriImage;   	 
}


$(window).resize( function () {
	  if ($(window).width() < 1152) {
	  	  var reportTitleTmp2 = $(".reportTitle").text();
			  $(".dPanelRight").css({"float":"left"});
			  if ($(window).width() <1038) {
			  $(".dPanelRight").css({"width":"100%"});
			  $(".dPanelLeft").css({"width":"100%"});
			  }								    
		} 
	  if ($(window).width() > 1152) {
	  	  var reportTitleTmp2 = $(".reportTitle").text();
			  $(".dPanelRight").css({"float":"right"});
			  if ($(window).width() >1038) {
				  $(".dPanelRight").css({"width":"48%"});
				  $(".dPanelLeft").css({"width":"48%"});
				  }									    
		}  
})
 function SVGtoCanvasFun() {
			  if ($('#reptPanelDashboard svg').length > 0)
			  {	
				 $("#reptPanelDashboard svg").each(function(){
						 var chartContainer = $(this).parent().parent().get(0)
						 var chartDoc = chartContainer.ownerDocument;
						 var img = chartDoc.createElement('img');
						 img.src = getImgData(chartContainer);  								  
				 });
			 } 
	  }	
function GetPagePrintFun() { 
			     var dataIMG = "";
				 SVGtoCanvasFun();								
		         var mainParentNode = $('#reptPanelDashboard').parent().parent().get(0)
				 document.getElementById('hiddenGetPrevHeightND2').value = $(mainParentNode).height();
				 var PrevScreenHeightND2 = document.getElementById('hiddenGetPrevHeightND2').value;						 
				 $(mainParentNode).css({"height":"auto"});						 
				 document.getElementById('hiddenGetPrevHeightND1').value = $("div.viewRept_bottom").height();	
				 var PrevScreenHeightND1 = document.getElementById('hiddenGetPrevHeightND1').value;					 			 	 
				 					 
				 $("#reptPanelDashboard").css({ 
				 "overflow":"visible",
				 "min-height":"400px",
				 "height":"auto",
				 "border":"none"				  				 
				 });				  
				$(".dPanelBottom").css({ "margin-top":"0px"});
			 	if($("#reptPanelDashboard svg").length > 0 )
				{
					$("#reptPanelDashboard svg").each(function(){
						$("#reptPanelDashboard img").css({ "display":"inline-block"});
						var svgParentId = $(this).parent().get(0).id
						document.getElementById(svgParentId).style.display = 'none'; 													 
				 	});
			     }				 
			 	if($("#reptPanelDashboard table").length > 0 )
				{
					 var thFontSize = $(".dashboardTable table tr th").css('font-size')
					 var tdFontSize = $(".dashboardTable table tr td").css('font-size')
					 if($("#reptTableDashboardID_wrapper").length > 0 ){
						 $('#reptTableDashboardID').dataTable().fnDestroy();
					 }

					 		 $('.dashboardTable').css({"border":"none"});							 
							 $(".dashboardTable table").css({ "border-collapse":"separate"});
							 $(".dashboardTable table tr th").css({"position":"relative","z-index":"99999"});						 
							 $("#reptPanelDashboard table").each(function(){
								 var tbloutDIVwidth = $(this).parent().width();
						 		 var tblinnerwidth = $(this).width();
						 		 var tblDIVDtblwidthDef =  tblinnerwidth - tbloutDIVwidth;	 			  	
							   	 if(tbloutDIVwidth<=tblinnerwidth)
								     { 
										 $(".viewRept_bottom").css({ "padding":"0px"});										 
									     $(".dashboardTable table tr td").css({"font-size":"8.3pt", "padding":"3px 2px"});
									     $(".dashboardTable table tr td").css({ "text-stroke":"0.4px", "-webkit-text-stroke":"0.4px"});
										  
										  if ($(window).width() > 1152) {
										  	  var reportTitleTmp2 = $(".reportTitle").text(); 		
											   if (reportTitleTmp2 == "Analysis Of Classified Accounts By Class (13 Months)")
											   {	
												  $(".dashboardTable table").css({ "font-size":"6.4pt"});
												  $(".dashboardTable table tr th").css({ "font-size":"6.4pt", "padding":"1px 1px"});
												  $(".dashboardTable table tr td").css({"font-size":"6.4pt", "padding":"1px 1px"});
											  }											    
											}  	
										  if(tblDIVDtblwidthDef>=(95.6/100)*tbloutDIVwidth)
										   {
											 $(".dashboardTable table").css({ "font-size":"4pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4pt", "padding":"1px 1px"});
											 $(".dashboardTable table tr td").css({"font-size":"4pt", "padding":"1px 1px"});
										    }else if(tblDIVDtblwidthDef>=(90.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(95.5/100)*tbloutDIVwidth)
										    {
											 $(".dashboardTable table").css({ "font-size":"4pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
											 $(".dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"}); 
										    }else if(tblDIVDtblwidthDef>=(85.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(90.5/100)*tbloutDIVwidth)
										    {
											 $(".dashboardTable table").css({ "font-size":"4pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
											 $(".dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"}); 
										    }else if(tblDIVDtblwidthDef>=(80.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(85.5/100)*tbloutDIVwidth)
										    {
											 $(".dashboardTable table").css({ "font-size":"4pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
											 $(".dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"}); 
										    }else if(tblDIVDtblwidthDef>=(75.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(80.5/100)*tbloutDIVwidth)
										    {
											 $(".dashboardTable table").css({ "font-size":"4pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
											 $(".dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"});
											  
										    }else if(tblDIVDtblwidthDef>=(70.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(75.5/100)*tbloutDIVwidth)
										    {
											 $(".dashboardTable table").css({ "font-size":"4pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
											 $(".dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"});
											  
										    }else if(tblDIVDtblwidthDef>=(65.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(70.5/100)*tbloutDIVwidth)
										    {
											 $(".dashboardTable table").css({ "font-size":"4pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
											 $(".dashboardTable table tr td").css({"font-size":"4pt", "padding":"2px 1px"});
											  
										    }else if(tblDIVDtblwidthDef>=(60.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(65.5/100)*tbloutDIVwidth)
										    {
											 $(".dashboardTable table").css({ "font-size":"4.2pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4.2pt", "padding":"2px 1px"});
											 $(".dashboardTable table tr td").css({"font-size":"4.2pt", "padding":"2px 1px"});
											 
										    }else if(tblDIVDtblwidthDef>=(55.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(60.5/100)*tbloutDIVwidth)
										    {
											 $(".dashboardTable table").css({ "font-size":"4.4pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4.4pt", "padding":"2px 1px"});
											 $(".dashboardTable table tr td").css({"font-size":"4.4pt", "padding":"2px 1px"});
											 								 
										    }else if(tblDIVDtblwidthDef>=(50.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(55.5/100)*tbloutDIVwidth)
										    {
											 $(".dashboardTable table").css({ "font-size":"4.6pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4.6pt", "padding":"2px 1px"});
											 $(".dashboardTable table tr td").css({"font-size":"4.6pt", "padding":"2px 1px"});
											 										 
										    }else if(tblDIVDtblwidthDef>=(45.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(50.5/100)*tbloutDIVwidth)
											 {
											 $(".dashboardTable table").css({ "font-size":"4.8pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"4.8pt"});
											 $(".dashboardTable table tr td").css({"font-size":"4.8pt"});
											 													 	 
										 	 }else if(tblDIVDtblwidthDef>=(40.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(45.5/100)*tbloutDIVwidth)
											 {
											 $(".dashboardTable table").css({ "font-size":"5pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"5pt"});
											 $(".dashboardTable table tr td").css({"font-size":"5pt"});
											 	 					 	 
										 	 }else if(tblDIVDtblwidthDef>=(35.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(40.5/100)*tbloutDIVwidth)
											 {
											 $(".dashboardTable table").css({ "font-size":"5.2pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"5.2pt"});
											 $(".dashboardTable table tr td").css({"font-size":"5.2pt"});
											 							 	 
										 	 }else if(tblDIVDtblwidthDef>=(30.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(35.5/100)*tbloutDIVwidth)
											 {
											 $(".dashboardTable table").css({ "font-size":"5.6pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"5.6pt"});
											 $(".dashboardTable table tr td").css({"font-size":"5.6pt"});
																							 	 
										 	 }else if(tblDIVDtblwidthDef>=(25.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(30.5/100)*tbloutDIVwidth)
											 {
											 $(".dashboardTable table").css({ "font-size":"6pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"6pt"});
											 $(".dashboardTable table tr td").css({"font-size":"6pt"});
											  									 
										     }else if(tblDIVDtblwidthDef>=(20.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(25.5/100)*tbloutDIVwidth)
											 {
											 $(".dashboardTable table").css({ "font-size":"6.2pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"6.2pt"});
											 $(".dashboardTable table tr td").css({"font-size":"6.2pt"});
											  									 
										     }else if(tblDIVDtblwidthDef>=(15.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(20.5/100)*tbloutDIVwidth)
											 {
											 $(".dashboardTable table").css({ "font-size":"6.6pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"6.6pt"});
											 $(".dashboardTable table tr td").css({"font-size":"6.6pt"});
											 
										     }else if(tblDIVDtblwidthDef>=(10.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(15.5/100)*tbloutDIVwidth)
											 {
											 $(".dashboardTable table").css({ "font-size":"7pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"7pt"});
											 $(".dashboardTable table tr td").css({"font-size":"7pt"});
											  
										     }else if(tblDIVDtblwidthDef>=(5.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(10.5/100)*tbloutDIVwidth)
										     {
										     $(".dashboardTable table").css({ "font-size":"7.2pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"7.2pt"});
											 $(".dashboardTable table tr td").css({"font-size":"7.2pt"});
											   
										     }else if(tblDIVDtblwidthDef>=(1/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(5.5/100)*tbloutDIVwidth)
										     {
										     $(".dashboardTable table").css({ "font-size":"7.5pt"});
											 $(".dashboardTable table tr th").css({ "font-size":"7.5pt"});
											 $(".dashboardTable table tr td").css({"font-size":"7.5pt"});
											 
										     }									      
										    										  										 
										  $('.dPanelRight').css({"height":"auto"});									  
								   } 					 		 		 				 													 
							 });					 
						$(".dashboardTable table").css({"width":"100%"});	 			 		
				} 
				 $('body').css({"overflow":"visible"});				 
					html2canvas(document.getElementById('reptPanelDashboard'), {
							onrendered: function (canvas) { 
				    	        var dataIMG  = canvas.toDataURL("image/png");				    	        												
								document.getElementById('hiddenGetPagePrint').value = dataIMG;  // Final Image
								if(ajx_req1){
								  	ajx_req1.abort();
							   	}
							    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({ 
										url: 'exportDashBoardPdf.html?',
							 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
							 		 	data: {stockID : dataIMG},
									 	success: function (data, textStatus )
									 	{
									 	  var reportTitleTmp = encodeURIComponent("<%=reportsWriterVb.getReportTitle()%>"); 
									 	  var myWindow =("ExportXlsServlet?fileType=.pdf&fileName="+reportTitleTmp+".pdf")
									       myWindow = window.open(myWindow);									       
									 	   	setTimeout(function(){
									 	   	myWindow.close();
									 	   	},1000);								 	   
									    },
									    error: function (XMLHttpRequest, textStatus, errorThrown) {
									        $.msgBox({
												title:"<message:message code='error' javaScriptEscape='true' />",
											    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
											    type:"error"
											});
		   								}  								 
						 		  });

						 	if($("#reptPanelDashboard table").length > 0 )
							 {
						 		 var layerWidth=$('.dashboardTable').width();
						  		 var layerHeight=$('.dashboardTable').height();
								 var tblHeight = $('#reptTableDashboardID').height();
								   if($("#reptPanelDashboard table").length == 1 )
									 {
							  		 	 if(tblHeight > 450){
										  		reptTableVar = $('#reptTableDashboardID').dataTable({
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
											  		var layerWidth= $('#reptTableDashboardID_wrapper').parent().parent().width();
											  		var layerHeight=$('#reptTableDashboardID_wrapper').parent().parent().height();
											  		var iColumnsL = reptTableVar.fnSettings().aoColumns.length; 
												 	if(iColumnsL >0){
												 		var TotalTblWidth=0;
												 		for(var k=1;k<=iColumnsL;k++){
															 var MaxTdTextVal = 0;
															 $('#reptTableDashboardID tr > :nth-child('+k+')').each(function(){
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
													   	   $('#reptTableDashboardID_wrapper').css('width',TotalTblWidth+ "px");
														   $('#reptTableDashboardID_wrapper > .dataTables_scroll').css('width',$('#reptTableDashboardID_wrapper').width()+2+ "px");
														   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width',TotalTblWidth + "px");
														   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('float','left');
														   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',TotalTblWidth + "px");
														   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',TotalTblWidth + "px");
														   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',TotalTblWidth + "px");
														   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width',$('#reptTableDashboardID_wrapper').width() + "px");
														   $('#reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll').width()+ "px");
													 }else{
														 tblWidthBigg ="Y";
													 }
													 var tblBodyContentHeight = $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').height();
													 var tblHeaderContentHeight = $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
													 var tblTitleHeight = $('#reptTableDashboardID_wrapper').parent().prev().height();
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
												  			var FinalWidthSet = $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width();
											  				FinalWidthSet = FinalWidthSet+18;
											  				$('#reptTableDashboardID_wrapper').css('width',FinalWidthSet + "px");
															$('#reptTableDashboardID_wrapper > .dataTables_scroll').css('width',$('#reptTableDashboardID_wrapper').width()+2+ "px");
															$('#reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll').width() + "px");
												  		}else{
												  			$('#reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+ "px !important");
													  		}
										  		 	    reptTableVar.fnAdjustColumnSizing(); 
									  			},500);
				    				  			 
										        $('.dashboardTable').css('width','auto');
										        $('.dashboardTable').css('overflow','visible');

		 										setTimeout(function(){
												  var scrollYHeight=$('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody').height();
												  document.getElementById('hiddtxtTblHeight').value = scrollYHeight;
										        }, 1000); 
								  		 	 } // if tblHeight > 450
							  		 	   
									 }

							 }

							   if($(".dashboardTable").length > 0 )
								 {
								    $('.dashboardTable').css('width','auto');
									$('.dashboardTable').css({"border":"1px solid #3D5C71"});
								 }
								if($("#reptPanelDashboard table").length > 0 )
								{ 
									$(".dashboardTable table tr td").css({ "text-stroke":"0px", "-webkit-text-stroke":"0px"});
									$(".dashboardTable table tr th").css({"position":"static","z-index":"1"});
									$(".viewRept_bottom").css({ "padding":"10px"});
									$(".dashboardTable table").css({ "border-collapse":"collapse", "font-size":"10px"});  
									$(".dashboardTable table tr th").css({ "font-size":"10px","padding":"3px 5px"}); 
									$(".dashboardTable table tr td").css({"font-size":"10px", "padding":"3px 5px"});									 
								} 
				 				$(".dPanelBottom").css({ "margin-top":"15px"});				 				  							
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
							 	document.getElementById('textimgloading').value ="0";							 		
								setTimeout(function(){	
									$("#reptPanelDashboard img").remove();
									 if(document.getElementById('textimgloading').value == '0'){						 	 				 
									 document.getElementById('dialog').style.display = 'none';
						 			 document.getElementById('dialog_overlay').style.display = 'none';
						 			 document.getElementById('dialog_overlay').style.opacity = '0.3';
									 }
							    },2000);							    
								document.getElementById('hiddenGetPrevHeightND1').value = "";								 	
								document.getElementById('hiddenGetPrevHeightND2').value = "";								 	
								document.getElementById('hiddenGetPagePrint').value = "";	 
					     			 							
					   	 }					   
					 });  // html2canvas		 			 
					 
  } // TotalRecalFun end	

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
</script>
