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
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="taglib_includes.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="x" uri="http://java.sun.com/jsp/jstl/xml" %>
<%
	List<PromptIdsVb> prompts = null;
	String actionType = "Clear";
	ArrayList reportsArrayC = null;
	ArrayList<ColumnHeadersVb> columnHeaders = null;
	ReportsWriterVb reportsWriterVb = null;
	String reportData = "";
	ExceptionCode result = null;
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
		prompts = (List<PromptIdsVb>)request.getAttribute("prompts");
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
<% if(promptsReportPageLoadValuesCnt>0){ %>
	<input type="hidden" id="promptsReportPageLoadValues" name="promptsReportPageLoadValues" value="<%=promptsReportPageLoadValues%>">
<% }else{ %>

<input name="errorCode"  type="hidden" id="errorCode" value="<%=result.getErrorCode()%>"/>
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
			 <td style="width:4%" align="right">  <img id="img2" style="margin-right: 20px;" src="images/Sunoida.png" border="0"> </td>
		 </tr>
	 </table>
</div>
</div>
<div class="exportButtonsHbox">
<div style="float:right;margin-top:2px;">
		<img style="padding-left:5px;" data-reportid = "<%=reportsWriterVb.getReportId()%>" title="<message:message code="excel"/>" id="btnExl" class="excel"  src="images/excel_icon.gif" title="<message:message code='excel' />"/>
		<img style="padding-left:5px;" data-reportid = "<%=reportsWriterVb.getReportId()%>" title="<message:message code="csv"/>" id="btnCsv" class="csv" src="images/csv_icon.png" title="<message:message code='csv' />" />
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
<div class="viewRept_bottom">
<div id="reptTableOuter" class="reptTableOuter">
<table id="reptTable<%=reportsWriterVb.getReportId()%>" class="stripe cell-border hover" cellspacing="0" width="100%">
<thead class="reptTableHT">
<tr>
<%	int tdCnt=0; 
if(columnHeaders != null){ 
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
		}%>
		<th style="white-space:nowrap;"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th> 
	<%	tdCnt++;
}
}
	%>
</tr>
</thead>
<tbody> 
<%-- <%if(reportsWriterVb.isDrillFlag() == true){%> --%>
	 <% 
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		//Using factory get an instance of document builder
		DocumentBuilder db = dbf.newDocumentBuilder();
		InputStream is = new ByteArrayInputStream(reportData.getBytes("UTF-8"));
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
					NodeList ddKeyValueNodes = el.getElementsByTagName("DD_KEY_VALUE");
					
					String formatType = "";
					String headerText = "";
					String fontWeight="font-weight:normal;";
					String color="";
					String ddKeyValue ="";
					 if(headerTextNodes != null && headerTextNodes.item(0) != null)
						 headerText = headerTextNodes.item(0) == null || headerTextNodes.item(0).getFirstChild() == null? "":headerTextNodes.item(0).getFirstChild().getNodeValue();
					 if(formatTypeNodes != null && formatTypeNodes.item(0) != null)
							formatType = formatTypeNodes.item(0) == null || formatTypeNodes.item(0).getFirstChild() == null? "":formatTypeNodes.item(0).getFirstChild().getNodeValue();
					 if(ddKeyValueNodes != null && ddKeyValueNodes.item(0) != null)
						 ddKeyValue = ddKeyValueNodes.item(0) == null || ddKeyValueNodes.item(0).getFirstChild() == null? "":ddKeyValueNodes.item(0).getFirstChild().getNodeValue();
					 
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
					<%if(columnHeaders != null) for(ColumnHeadersVb columnHeadersVb:columnHeaders){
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
							<td style="white-space:nowrap;"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></td> 
						<%}%>
					</tr>
		   <%}else if("HT".equalsIgnoreCase(formatType) || "FHT".equalsIgnoreCase(formatType)){%>
		  		 <tr style="background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;">
		  		 	<%String cellValue1 ="";
		  		 	for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
							Element el1= (Element)ncl.item(loopCount);
							if(el1 != null && ("formatType".equalsIgnoreCase(el1.getNodeName()) || "headerText".equalsIgnoreCase(el1.getNodeName()))){
								continue;
							}
							 cellValue1 = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();%>
						 <%}%>  
						 <td style="white-space:nowrap;text-align:left;padding-left: 10px !important;" colspan="<%=tdCnt%>"><%=headerText%></td>
				 </tr>
				 <tr style="background: linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;color:#FFF;">
					<%if(columnHeaders != null) for(ColumnHeadersVb columnHeadersVb:columnHeaders){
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
							<td style="white-space:nowrap;"><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></td> 
						<%}%>
					</tr>
			<%}%>			
					<tr style="<%=fontWeight%><%=color%>" data-formatType="<%=formatType%>"><%
						for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
							Element el1= (Element)ncl.item(loopCount);
							if(el1 != null && ("formatType".equalsIgnoreCase(el1.getNodeName()) || "headerText".equalsIgnoreCase(el1.getNodeName()))){
								continue;
							}
							String cellValue = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
							String align="text-align:left;";
							if(("DD_KEY_ID".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) 
									|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption())
									|| "DD_KEY_LABEL".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) 
									|| "Sort_Field".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption())) != true){
								    if(!"T".equalsIgnoreCase(columnHeaders.get(loopCount).getColType())){
									       align="text-align:right;";
								     }else{
								    	  align="text-align:left;";
								     }
								    if(reportsWriterVb.isDrillFlag() == true && ValidationUtil.isValid(ddKeyValue)){ %>
									     <td style="white-space:nowrap;<%=align%>" nowrap> 
									     <a style="color:blue;" href="#" class="gridAnchor" onclick="listClickHandlerDD(this,'#reptTable<%=reportsWriterVb.getReportId()%>','drillDownData<%=reportsWriterVb.getReportId()%>',<%=prompts.size()%>)"> <%=cellValue%></a>
									     </td>    
								    <%}else{ %> 
								  	  	<td style="white-space:nowrap;<%=align%>" nowrap> <%=cellValue%> </td>  
								    <%} %>  
							<%}else{
								if("Sort_Field".equalsIgnoreCase(columnHeaders.get(loopCount).getCaption()) != true){ %>
									<input data-inputlabel ="<%=columnHeaders.get(loopCount).getCaption()%>" type="hidden" value="<%=cellValue%>"/>
							<%}}%>  
						<%}%>
					</tr>
	<%}}%>
<%-- <%}else{%>  
   <x:parse xml="${reportData}" var="output"/>
    <x:forEach select="$output/tableData/tableRow" var="tableRow">
    <tr>
    	<c:if test="${columnHeaders ne null}">
    	<c:forEach items="${columnHeaders}" var="columnHeadersVb">
    	<c:set var="caption" value="${columnHeadersVb.caption}"/>
    	<c:choose>
		<c:when test="${(columnHeadersVb.caption eq 'DD_KEY_ID' || 'DD_KEY_VALUE' eq columnHeadersVb.caption || 'Sort_Field' eq columnHeadersVb.caption) eq false}">
		<td style='white-space:nowrap;
			<x:set var="formatType" select="formatType"/>
			<c:if test="${formatType eq 'S' || formatType eq 'G'}">font-weight:bold;white-space:nowrap;</c:if>
			<c:choose>
   				<c:when test="${'T' ne columnHeadersVb.colType}">text-align:right;white-space:nowrap;</c:when>
				<c:otherwise>text-align:left;</c:otherwise>
			</c:choose>'>
			<c:if test="${drillDownFlag eq true}"><a href="#" class="gridAnchor" onclick="listClickHandlerDD(this,'#reptTable<%=reportsWriterVb.getReportId()%>','drillDownData<%=reportsWriterVb.getReportId()%>',<%=prompts.size()%>);"></c:if>
				<x:out select="*[name()=$pageScope:caption]" />
			<c:if test="${drillDownFlag eq true}"></a></c:if>
		</td>
		</c:when>
		<c:otherwise>
			<c:if test="${('Sort_Field' eq columnHeadersVb.caption) eq false }">
				<input data-inputlabel ="<c:out value="${columnHeadersVb.caption}"></c:out>" type="hidden" value="<x:out select="*[name()=$pageScope:caption]" />"/>
			</c:if>
		</c:otherwise>
		</c:choose>
		</c:forEach>
		</c:if>
	</tr>	
    </x:forEach> 
<%}%> --%> 
    </tbody>
</table>
</div>
<%if (reportsWriterVb.getTotalRows()>1000){%>
<div id="Above1000rows" style="margin-top:7px;text-align:left;">* Maximum of only 1000 rows displayed. Use export option for the complete list.</div>
<%}%>
</div>
<% if(reportsWriterVb.isDrillFlag()){%>
	<script>drillDownData<%=reportsWriterVb.getReportId()%>=$.extend( true, {}, data<%=reportsWriterVb.getReportId()%>);</script>
	 <%for(int loopCount = 0;loopCount < reportsWriterVb.getDrilDownList().size();loopCount++){
		ReportsWriterVb reportsWriterVbTemp = reportsWriterVb.getDrilDownList().get(loopCount);
		%>
		<script>
		reportTypeTemp = "<%=reportsWriterVbTemp.getReportType()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportType']="<%=reportsWriterVbTemp.getReportType()%>";
		if(reportTypeTemp == 'L'){
			drillDownData<%=reportsWriterVb.getReportId()%>['reportUrl']="ListReport.html";
			}else if(reportTypeTemp == 'R'){drillDownData<%=reportsWriterVb.getReportId()%>['reportUrl']="ReportsDisplay.html";}else if(reportTypeTemp == 'D'){drillDownData<%=reportsWriterVb.getReportId()%>['reportUrl']="Dashboard.html";}
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['reportId']="<%=reportsWriterVbTemp.getReportId()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['drillDownId']="<%=reportsWriterVbTemp.getDrillDownId()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['reportTitle']="<%=reportsWriterVbTemp.getReportTitle()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['scalingFactor']="<%=reportsWriterVbTemp.getScalingFactor()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['procedure1']="<%=reportsWriterVbTemp.getProcedure1()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['labelRowCount']="<%=reportsWriterVbTemp.getLabelRowCount()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['labelColCount']="<%=reportsWriterVbTemp.getLabelColCount()%>";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['htxtoffset'] =<%=prompts.size()%> + 1;
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['promptId'+(<%=prompts.size()%>+1)+'']= "";
		drillDownData<%=reportsWriterVb.getReportId()%>['reportData']['promptType'+(<%=prompts.size()%>+1)+'']= "COMBO";
		 function listClickHandlerDD (el,repTablVar,repDDVar,offSet) {
			 document.getElementById('hiddtxtDDExport').value='';
			 document.getElementById('hiddtxtErrorCodeR').value ='';
			 document.getElementById('hiddtxtDDExport').value='1';
			 var $tr = $($(el).parent().parent());
			 	for(i=0;i<3;i++){
				 	if($('input', $tr).eq(i).length){
				 			if($('input', $tr).eq(i).data('inputlabel') == 'DD_KEY_VALUE'){
        			 			var prValues = $('input', $tr).eq(i).val().split(":");
        			 			/* 
        			 			eval(repDDVar+"['reportData']['promptString"+(offSet+1)+"'] ='"+prValues[0]+"'"); */
        			 			eval(repDDVar+"['reportData']['promptId"+(offSet+1)+".selectedValue1.field2'] ='"+prValues[0]+"'");
	        			 	}else if($('input', $tr).eq(i).data('inputlabel') == 'DD_KEY_ID'){
	        			 		eval(repDDVar+"['reportData']['promptId"+(offSet+1)+".selectedValue1.field1'] ='"+$('input', $tr).eq(i).val()+"'");	
	            			}else if($('input', $tr).eq(i).data('inputlabel') == 'DD_KEY_LABEL'){
	            				var ddKeyLabel = $('input', $tr).eq(i).val();
	            				eval(repDDVar+"['reportData']['promptString"+(offSet+1)+"'] ='"+ddKeyLabel+"'");
	            			}
				      }
			 	}
			 	if($('input', $tr).length){
			 		loadReport(drillDownData<%=reportsWriterVb.getReportId()%>);
				 	}
		    }
	</script>
<%}}%>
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

});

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


$('#btnExl').on('click',function(){
	if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
	var repData=eval("data"+$(this).attr('data-reportid'));
	replaceAmpersand(repData);
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString="";
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "ListReportXls.html?"+queryString,
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    /* async: false, */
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
	        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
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
	replaceAmpersand(repData);
	
	var defTempName = repData.reportData.templateName;
	var csvSeparator="|";
 		if(!stringHasValue(defTempName)){
    		csvSeparator =",";
    	}
	var queryString='';
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		queryString=queryString+'csvSeparator='+csvSeparator;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
	    
		 if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "ListReportCsv.html?"+queryString,
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    /* async: false, */
	    cache: false,
	    beforeSend: function (){
	     showProgressBar();
	    },
	    complete: function (){
	     hideProgressBar();
	    },
	    data:repData.reportData,
	    success: function (data, textStatus ,xhr ){
	    	var fileType=".csv";
	        var templateName = xhr.getResponseHeader("FILENAME");
	    	var fileName = repData.reportData.reportTitle+".csv";
	    	if(stringHasValue(templateName)){
	    		fileName = templateName;
	    		fileType="";
	    	}
	        var myWindow =window.open("ExportXlsServlet?fileType="+fileType+"&fileName="+encodeURIComponent(fileName)+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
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
	$('img.ExlClass').on('click',function(){
		if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
			var repData=eval("data"+$(this).attr('data-reportid'));
			replaceAmpersand(repData);
			var queryString="";
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
			
			 if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
			    url: "ListReportXls.html?"+queryString,
			    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			    async: false,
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
			        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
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

	$('img.CsvClass').on('click',function(){
		if(document.getElementById('hiddtxtErrorCodeR').value == '1' && $('.viewRept_bottom').children().length > 0){
			var repData=eval("data"+$(this).attr('data-reportid'));
			replaceAmpersand(repData);
			
			var defTempName = repData.reportData.templateName;
			var csvSeparator="|";
		 		if(!stringHasValue(defTempName)){
		    		csvSeparator =",";
		    	}
			var queryString='';
				var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
				queryString=queryString+'csvSeparator='+csvSeparator;
				queryString=queryString+'&csrfPreventionSalt='+saltToken;
			    
				 if(ajx_req1){
					  	ajx_req1.abort();
				   	}
				    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
			    url: "ListReportCsv.html?"+queryString,
			    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			    async: false,
			    cache: false,
			    beforeSend: function (){
			     showProgressBar();
			    },
			    complete: function (){
			     hideProgressBar();
			    },
			    data:repData.reportData,
			    success: function (data, textStatus ){
			  		var fileType=".csv";
			        var templateName = xhr.getResponseHeader("FILENAME");
			    	var fileName = repData.reportData.reportTitle+".csv";
			    	if(stringHasValue(templateName)){
			    		fileName = templateName;
			    		fileType="";
			    	}
			        var fileName = repData.reportData.reportTitle+".csv";
			        var myWindow =window.open("ExportXlsServlet?fileType="+fileType+"&fileName="+encodeURIComponent(fileName)+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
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
<style>
/* .promptDetails{
	display: inline-block;
    border: 1px solid !important;
    margin-left: 1px;
    margin-top: 1px;
    padding: 0 5px;
    float: left;
    border-color: lightblue !important;
} */
</style>