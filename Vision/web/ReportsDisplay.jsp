<%@page import="javax.naming.spi.DirStateFactory.Result"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="org.springframework.util.StringUtils"%>
<%@page import="com.vision.vb.ColumnHeadersVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.PromptIdsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="taglib_includes.jsp"%>
<%@page import="com.vision.wb.ReportWriterWb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.util.ExcelExportUtil"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>

<%
	List<PromptIdsVb> prompts = null;
	String actionType = "Clear";
	ArrayList reportsArrayC = null;
	ArrayList<ColumnHeadersVb> columnHeaders = null; 
	ReportsWriterVb reportsWriterVb = null;
	List<ReportStgVb> reportData = null;
	ExceptionCode result = null;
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
		prompts = (List<PromptIdsVb>)request.getAttribute("prompts");
		reportsWriterVb = (ReportsWriterVb)result.getOtherInfo();
		columnHeaders = (ArrayList<ColumnHeadersVb>)result.getRequest();
		reportData = (List<ReportStgVb>)result.getResponse();
	}
	if(promptsReportPageLoadValuesCnt==0){
		String errorMSG = result.getErrorMsg();
		int errorCode = result.getErrorCode();
	}
%>
<% if(promptsReportPageLoadValuesCnt>0){ %>
	<input type="hidden" id="promptsReportPageLoadValues" name="promptsReportPageLoadValues" value="<%=promptsReportPageLoadValues%>">
<% }else{ %>

<input name="errorCode" type="hidden" id="errorCode"  value="<%=result.getErrorCode()%>"/>
<script type="text/javascript" src="js/html2canvas.js"></script>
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
						 			<td>	<div class="promptRowR">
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
												<div class="promptDetails"><%=promptIdsVbTemp12.getPromptString()%></div>
										<%}else{%>
											<div class="promptDetails"><%=promptIdsVbTemp12.getPromptString() + " : " %> <%=promptIdsVbTemp12.getSelectedValue1().getField2() %></div>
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
			 <td style="width:4%" align="right">  <img id="img2" style="margin-right: 20px;" src="images/Sunoida.png" border="0"> </td>
		 </tr>
	 </table>
</div>
</div>
<div class="exportButtonsHbox">
	<div style="float:left;margin-top:3px;">
	 <message:message code="scalingfactor" /> :<span id="scalingFactorValue"><%=reportsWriterVb.getScalingFactor()%></span>
	</div>
	<div style="float:right;margin-top:2px;">
		<img style="padding-left:5px;cursor:pointer;" data-reportid="<%=reportsWriterVb.getReportId()%>" id="btnPdf" title="<message:message code="pdf"/>" class="pdf" src="images/pdf_icon.gif" title="<message:message code='pdf' />"/>
		<img style="padding-left:5px;cursor:pointer;" data-reportid="<%=reportsWriterVb.getReportId()%>" id="btnExl" title="<message:message code="excel"/>" class="excel" src="images/excel_icon.gif" title="<message:message code='excel' />"/>
		<img style="padding-left:5px;cursor:pointer;" data-reportid="<%=reportsWriterVb.getReportId()%>" id="btnCsv" title="<message:message code="csv"/>" class="csv" src="images/csv_icon.png" title="<message:message code='csv' />" />
		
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
				setTimeout(function(){
					if($('div.msgBox').length > 0){
						document.getElementById('dialog_overlay').style.display = 'block';
						$('.reptsd').css('z-index','200');
						$('.promptPopupWindow').css('z-index','100');
						$('input.msgButton').on('click',function(){
							document.getElementById('dialog').style.display = 'none';
							document.getElementById('dialog_overlay').style.display = 'none';
							$('.reptsd').css('z-index','9993');
							$('.promptPopupWindow').css('z-index','9993');
						});
					}
			   		}, 200);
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
			setTimeout(function(){
				if($('div.msgBox').length > 0){
					$('#dialog_overlay').css('dispaly','block');
					$('.reptsd').css('z-index','200');
					$('.promptPopupWindow').css('z-index','100');
					$('input.msgButton').on('click',function(){
						 document.getElementById('dialog').style.display = 'none';
						 document.getElementById('dialog_overlay').style.display = 'none';
						$('.reptsd').css('z-index','9993');
						$('.promptPopupWindow').css('z-index','9993');
						
					});
				}
		   		}, 200);
		 
			</script>
		</div>
		 <%}%>

<%}else if(result.getErrorCode() ==1){%>
 
	<% if(reportsWriterVb.getLabelRowCount() >=2){%> 
	<input type="hidden" id="hiddLabelRowCount" name="hiddLabelRowCount" value="<%=reportsWriterVb.getLabelRowCount()%>">
	<%} %>

<div class="viewRept_bottom">
<div id="reptTableOuter">
<table id="reptTable<%=reportsWriterVb.getReportId()%>" class="stripe cell-border hover reptTable" cellspacing="0" width="100%">
<thead>
<tr>
 <%
 boolean nextRow = false;
 boolean nextRow3 = false;
 boolean nextRow4 = false;
 boolean nextRow5 = false;
 boolean nextRow6 = false;
 boolean nextRow7 = false;
 int idx = 0;
 int prevRowNum =0;
 if(columnHeaders != null){
	 for(ColumnHeadersVb columnHeadersVb:columnHeaders){
		 //if(columnHeadersVb.getLabelRowNum() == 2) { nextRowNum++;};
		if(columnHeadersVb.getLabelRowNum() == 1){%>
			<th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowspan()%>" colspan="<%=columnHeadersVb.getColspan()%>"><%=columnHeadersVb.getCaption()%></th>
		<%}else if(columnHeadersVb.getLabelRowNum() == 2){ 
			if(!nextRow){nextRow = true;%>
				</tr><tr>
			<%}%>
			  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowspan()%>" colspan="<%=columnHeadersVb.getColspan()%>"><%=columnHeadersVb.getCaption()%></th>
		<%}else if(columnHeadersVb.getLabelRowNum() == 3){
			if(!nextRow3){nextRow3 = true;%>
				</tr><tr>
			<%}%>
			  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowspan()%>" colspan="<%=columnHeadersVb.getColspan()%>"><%=columnHeadersVb.getCaption()%></th>		
		<%}else if(columnHeadersVb.getLabelRowNum() == 4){
			if(!nextRow4){nextRow4 = true;%>
				</tr><tr>
			<%}%>
			  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowspan()%>" colspan="<%=columnHeadersVb.getColspan()%>"><%=columnHeadersVb.getCaption()%></th>		
		<%}else if(columnHeadersVb.getLabelRowNum() == 5){
			if(!nextRow5){nextRow5 = true;%>
				</tr><tr>
			<%}%>
			  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowspan()%>" colspan="<%=columnHeadersVb.getColspan()%>"><%=columnHeadersVb.getCaption()%></th>		
		<%}else if(columnHeadersVb.getLabelRowNum() == 6){
			if(!nextRow6){nextRow6 = true;%>
				</tr><tr>
			<%}%>
			  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowspan()%>" colspan="<%=columnHeadersVb.getColspan()%>"><%=columnHeadersVb.getCaption()%></th>		
		<%}else if(columnHeadersVb.getLabelRowNum() == 7){
			if(!nextRow7){nextRow7 = true;%>
				</tr><tr>
			<%}%>
			  <th style="font-weight:bold;" rowspan="<%=columnHeadersVb.getRowspan()%>" colspan="<%=columnHeadersVb.getColspan()%>"><%=columnHeadersVb.getCaption()%></th>		
		<%}%>
		<% idx++; 
		prevRowNum = columnHeadersVb.getLabelRowNum();
	 }
}%>
</tr>
</thead>
<tbody>
<%if(reportData != null && columnHeaders != null) 
	for(ReportStgVb reportStgVb:reportData){
	boolean fontWeight = "S".equalsIgnoreCase(reportStgVb.getFormatType()) || "G".equalsIgnoreCase(reportStgVb.getFormatType());
	if(!ValidationUtil.isValid(reportStgVb.getBoldFlag()))
		reportStgVb.setBoldFlag("0");
	boolean rowHighlight = (Integer.parseInt(reportStgVb.getBoldFlag()) == 9 || Integer.parseInt(reportStgVb.getBoldFlag()) == 2
			|| "G".equalsIgnoreCase(reportStgVb.getFormatType()) || "S".equalsIgnoreCase(reportStgVb.getFormatType()));
	boolean columnHighlight = (Integer.parseInt(reportStgVb.getBoldFlag()) == 1 || Integer.parseInt(reportStgVb.getBoldFlag()) > 9);
	%>
	<tr <% if(rowHighlight){ %>style="font-weight: bold;" <%} %> >
	<% 
		for(int loopCount =0; loopCount < reportsWriterVb.getLabelColCount(); loopCount++){
		int index = 0;
		if(loopCount < reportsWriterVb.getCaptionLabelColCount()){
			index = (loopCount+1);
			String captionColumn = ExcelExportUtil.findValue(reportStgVb, ExcelExportUtil.CAP_COL, index);
			%>
			<%if(reportsWriterVb.isDrillFlag() && !fontWeight && reportStgVb.getDdKeyFieldId() != ""){%>
			<td style="white-space:nowrap;text-align: left;<%=fontWeight?"font-weight:bold":""%>">
				<input type="hidden" value="<%=reportStgVb.getDdKeyFieldId()%>" data-val="<%=reportStgVb.getDdKeyFieldValue()%>" data-val1="<%=reportStgVb.getDdKeyFieldLabel()%>"/>
				<a style="color: blue;" href="#" class="gridAnchor whiteSpace" onclick="clickHandlerDD(this,'#reptTable<%=reportsWriterVb.getReportId()%>','drillDownData<%=reportsWriterVb.getReportId()%>',<%=prompts.size()%>)"><%=captionColumn%></a>
			</td>
			<%}else{%>
			<td style="white-space:nowrap;text-align: left;<%=fontWeight?"font-weight:bold":""%>" class="whiteSpace"><%=captionColumn%></td>
			<%}%>			
		<%}else{
				//index = ((loopCount+1) - 1);
				index = ((loopCount+1) - reportsWriterVb.getCaptionLabelColCount());
				String value = ExcelExportUtil.findValue(reportStgVb, ExcelExportUtil.DATA_COL, index);
				//value  = value.replaceAll("-", ""); 
				//String adjColor = ExcelExportUtil.findValue(reportStgVb, ExcelExportUtil.ADJUST_COL, index);
				//String grayColor = ExcelExportUtil.findValue(reportStgVb, ExcelExportUtil.GRAY_COL, index);
				//boolean isGrayColor = (ValidationUtil.isValid(grayColor) ? true : false);
				//boolean isadjColor = ((ValidationUtil.isValid(adjColor) && Integer.parseInt(adjColor) == 1) ? true : false);
			%>
			<td style="white-space:nowrap;text-align: right;<%=fontWeight?"font-weight:bold":""%>" class="whiteSpace"><%=value%></td>
		<%
			}
		}%></tr>		
	<%}%>
</tbody>
</table>
</div>
<%if (reportsWriterVb.getTotalRows()>1000){%>
<div id="Above1000rows" style="margin-top:7px;text-align:left;">* Maximum of only 1000 rows displayed. Use export option for the complete list.</div>
<%}%>
</div>
<script>
$(document).ready(function(){
	var val = $('#scalingFactorValue').html();
	$('#scalingFactorValue').html(numberWithCommas(val));
	$('img#btnPdf').attr("disabled", true);
	$('img#btnExl').attr("disabled", true);	
	$('img#btnCsv').attr("disabled", true);
	
	$('img#btnPdf').css('cursor','default');
	$('img#btnExl').css('cursor','default');	
	$('img#btnCsv').css('cursor','default');

});

function numberWithCommas(x) {
    return x.toString().replace(/\B(?=(?:\d{3})+(?!\d))/g, ",");
}
function clickHandlerDD(el,repTablVar,repDDVar,offSet) {
	 document.getElementById('hiddtxtDDExport').value='';
	 document.getElementById('hiddtxtErrorCodeR').value ='';
	 document.getElementById('hiddtxtDDExport').value='1';
	 $td = $($(el).parent()),
	 	$th = $(''+repTablVar+'').find('th').eq($td.index()).find('div');
      var prStr = "";
      if ($td.find("input").attr('data-val1')!="") {
		  prStr =$(el).prev('input').attr('data-val1');
		}else{
		 prStr = $th.text().trim();
		}
	 	eval(repDDVar+"['reportData']['promptString"+(offSet+1)+"'] ='"+prStr+"'");
	 	var field2 = "";
	 	if ($td.find("input").attr('data-val')!="") {
		  field2 =$(el).prev('input').attr('data-val');
		}else{
		 field2 = $(el).text().trim();
		}
	 	eval(repDDVar+"['reportData']['promptId"+(offSet+1)+".selectedValue1.field2'] ='"+field2+"'");
	 	var field1 = $(el).prev('input').val();
	 	eval(repDDVar+"['reportData']['promptId"+(offSet+1)+".selectedValue1.field1'] ='"+field1+"'");
		eval('loadReport('+repDDVar+')');
}
</script>
<%}%>
<% if(reportsWriterVb.isDrillFlag()){%>
	<script>drillDownData<%=reportsWriterVb.getReportId()%>=$.extend( true, {}, data<%=reportsWriterVb.getReportId()%> );</script>
	 <%for(int loopCount = 0;loopCount < reportsWriterVb.getDrilDownList().size();loopCount++){
		ReportsWriterVb reportsWriterVbTemp = reportsWriterVb.getDrilDownList().get(loopCount);
		%>
		<script>
		reportTypeTemp = "<%=reportsWriterVbTemp.getReportType()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportType']="<%=reportsWriterVbTemp.getReportType()%>";
		if(reportTypeTemp == 'L'){
			drillDownData<%=reportsWriterVb.getReportId()%>['reportUrl']="ListReport.html";
			}else if(reportTypeTemp == 'R'){
				drillDownData<%=reportsWriterVb.getReportId()%>['reportUrl']="ReportsDisplay.html";
				}else if(reportTypeTemp == 'D'){
					drillDownData<%=reportsWriterVb.getReportId()%>['reportUrl']="Dashboard.html";
				}
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['reportId']="<%=reportsWriterVbTemp.getReportId()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['drillDownId']="<%=reportsWriterVbTemp.getDrillDownId()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['reportTitle']="<%=reportsWriterVbTemp.getReportTitle()%>";
		 drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['scalingFactor']="<%=reportsWriterVb.getScalingFactor()%>";
		<%-- drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['scalingFactor']="<%=reportsWriterVbTemp.getScalingFactor()%>"; --%>
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['procedure1']="<%=reportsWriterVbTemp.getProcedure1()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['labelRowCount']="<%=reportsWriterVbTemp.getLabelRowCount()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['labelColCount']="<%=reportsWriterVbTemp.getLabelColCount()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['htxtoffset'] =<%=prompts.size()%> + 1;
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['promptId'+(<%=prompts.size()%>+1)+'']= "";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['promptType'+(<%=prompts.size()%>+1)+'']= "COMBO";
		</script>
		
<%}}%>

<script>
var errCode ='<%=result.getErrorCode()%>';
document.getElementById('hiddtxtErrorCodeR').value=errCode;

if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
	$('img#btnPdf').removeAttr('disabled');
	$('img#btnExl').removeAttr('disabled');	
	$('img#btnCsv').removeAttr('disabled');
	$('img#btnPdf').css('cursor','pointer');
	$('img#btnExl').css('cursor','pointer');	
	$('img#btnCsv').css('cursor','pointer');
	$("img#btnPdf").css("opacity", "1.0");
	$("img#btnExl").css("opacity", "1.0");
	$("img#btnCsv").css("opacity", "1.0");
 }else if(errCode == 20 && $('.viewRept_bottom').children().length < 0){
    $('img#btnPdf').attr('disabled', true);
    $('img#btnExl').attr('disabled', true);
    $('img#btnCsv').attr('disabled', true);
	$('img#btnPdf[disabled]').css('cursor','default');
	$('img#btnExl[disabled]').css('cursor','default');	
	$('img#btnCsv[disabled]').css('cursor','default');
	$("img#btnPdf[disabled]").css("opacity", "0.5");
	$("img#btnExl[disabled]").css("opacity", "0.5");
	$("img#btnCsv[disabled]").css("opacity", "0.5");
    $('img#btnPdf[disabled]').off("click");
    $('img#btnExl[disabled]').off("click");
    $('img#btnCsv[disabled]').off("click");
}else if(errCode == 41 && $('.viewRept_bottom').children().length < 0){
    $('img#btnPdf').attr('disabled', true);
    $('img#btnExl').attr('disabled', true);
    $('img#btnCsv').attr('disabled', true);
	$('img#btnPdf[disabled]').css('cursor','default');
	$('img#btnExl[disabled]').css('cursor','default');	
	$('img#btnCsv[disabled]').css('cursor','default');
	$("img#btnPdf[disabled]").css("opacity", "0.5");
	$("img#btnExl[disabled]").css("opacity", "0.5");
	$("img#btnCsv[disabled]").css("opacity", "0.5");
    $('img#btnPdf[disabled]').off("click");
    $('img#btnExl[disabled]').off("click");
    $('img#btnCsv[disabled]').off("click");
}else if(errCode != 1){
    $('img#btnPdf').attr('disabled', true);
    $('img#btnExl').attr('disabled', true);
    $('img#btnCsv').attr('disabled', true);
	$('img#btnPdf[disabled]').css('cursor','default');
	$('img#btnExl[disabled]').css('cursor','default');	
	$('img#btnCsv[disabled]').css('cursor','default');
	$("img#btnPdf[disabled]").css("opacity", "0.5");
	$("img#btnExl[disabled]").css("opacity", "0.5");
	$("img#btnCsv[disabled]").css("opacity", "0.5");
    $('img#btnPdf[disabled]').off("click");
    $('img#btnExl[disabled]').off("click");
    $('img#btnCsv[disabled]').off("click");
}
 
 $('#btnExl').on('click',function(){  
		if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
			var repData=eval("data"+$(this).attr('data-reportid'));
			repData.reportData["makerName"]="Export";
			replaceAmpersand(repData);
			var queryString="";
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
			
			 if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
			    url: "ReportsDisplayXls.html?"+queryString,
			    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			    cache: false,
			    beforeSend: function (){
			     showProgressBar();
			    },
			    complete: function (){
			     hideProgressBar();
			    },
			    data:repData.reportData,
				success: function (data, textStatus ){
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
	}); 

	$('#btnPdf').on('click',function(){
		if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
		var repData=eval("data"+$(this).attr('data-reportid'));
		repData.reportData["makerName"]="Export";
		replaceAmpersand(repData);
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		var queryString="";
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		 if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
		    url: "ReportsDisplayPDF.html?"+queryString,
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    cache: false,
		    beforeSend: function (){
		     showProgressBar();
		      },
		    complete: function (){
		     hideProgressBar();
		    },
		data:repData.reportData,
	    success: function (data, textStatus ){
	        var fileName = repData.reportData.reportTitle+".pdf";
	        var myWindow =window.open("ExportXlsServlet?fileType=.pdf&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
	       $.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
			    type:"error"
			});
	    }  
		 });
		}  
	});  

	$('#btnCsv').on('click',function(){
		if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
			var repData=eval("data"+$(this).attr('data-reportid'));
			repData.reportData["makerName"]="Export";
			replaceAmpersand(repData);
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			var queryString="";
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
			 if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
			    url: "ReportsDisplayCsv.html?"+queryString,
			    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			    cache: false,
			    beforeSend: function (){
			     showProgressBar();
			    },
			    complete: function (){
			     hideProgressBar();
			    },
			data:repData.reportData,
		    success: function (data, textStatus ){
		        var fileName = repData.reportData.reportTitle+".csv";
		        var myWindow =window.open("ExportXlsServlet?fileType=.csv&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
		    },error: function (XMLHttpRequest, textStatus, errorThrown) {
		       $.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
				    type:"error"
				});
		    }  
			 });
		}  
	});

//---------------------------

if(document.getElementById('hiddtxtDDExport').value=='1'){
	
	$('img.PdfClass').die('click').live('click', function(e){
		if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
		var repData=eval("data"+$(this).attr('data-reportid'));
		repData.reportData["makerName"]="Export";
		replaceAmpersand(repData);
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		var queryString="";
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		 if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
		    url: "ReportsDisplayPDF.html?"+queryString,
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    cache: false,
		    beforeSend: function (){
		     showProgressBar();
		      },
		    complete: function (){
		     hideProgressBar();
		    },
		data:repData.reportData,
	    success: function (data, textStatus ){
	        var fileName = repData.reportData.reportTitle+".pdf";
	        var myWindow =window.open("ExportXlsServlet?fileType=.pdf&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
	       $.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
			    type:"error"
			});
	    }  
		 });
		}  
	});  
	
	$('img.ExlClass').die('click').live('click', function(e){
		if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
			var repData=eval("data"+$(this).attr('data-reportid'));
			repData.reportData["makerName"]="Export";
			replaceAmpersand(repData);
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			var queryString=""; 
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
			
			 if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
			    url: "ReportsDisplayXls.html?"+queryString,
			    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			    cache: false,
			    beforeSend: function (){
			     showProgressBar();
			    },
			    complete: function (){
			     hideProgressBar();
			    },
			    data:repData.reportData,
				success: function (data, textStatus ){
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
	}); 

	$('img.CsvClass').die('click').live('click', function(e){
		if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
			var repData=eval("data"+$(this).attr('data-reportid'));
			repData.reportData["makerName"]="Export";
			replaceAmpersand(repData);
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			var queryString="";
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
			
			 if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
			    url: "ReportsDisplayCsv.html?"+queryString,
			    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			    cache: false,
			    beforeSend: function (){
			     showProgressBar();
			    },
			    complete: function (){
			     hideProgressBar();
			    },
			data:repData.reportData,
		    success: function (data, textStatus ){
		        var fileName = repData.reportData.reportTitle+".csv";
		        var myWindow =window.open("ExportXlsServlet?fileType=.csv&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
		    },error: function (XMLHttpRequest, textStatus, errorThrown) {
		       $.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
				    type:"error"
				});
		    }  
			 });
		}  
	});

}// end IF
	 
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
<% }%>