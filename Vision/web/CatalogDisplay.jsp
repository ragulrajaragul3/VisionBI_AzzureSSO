<%@page import="org.w3c.dom.Element"%>
<%@page import="org.w3c.dom.NodeList"%>
<%@page import="java.io.ByteArrayInputStream"%>
<%@page import="java.io.InputStream"%>
<%@page import="javax.xml.parsers.DocumentBuilder"%>
<%@page import="javax.xml.parsers.DocumentBuilderFactory"%>
<%@page import="org.springframework.util.StringUtils"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.CatalogVb"%>
<%@page import="com.vision.vb.RCColumnsVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.RCReleationsVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.vb.RCTreeVb"%>
<%@page import="com.vision.vb.RCReportVb"%>
<%@page import="com.vision.vb.ColumnHeadersVb"%>
<%@page import="com.vision.vb.RCReportFieldsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="x" uri="http://java.sun.com/jsp/jstl/xml" %>
<%	
/* JSP Variables Initialisation */
	int intRecCount        = 0;
	int intRelationsCount =0;
	int intPromptRecCount = 0;
  	String actionType = "Clear";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	HttpSession httpses       = request.getSession();
  	ArrayList<RCColumnsVb> accountBucketsList1     = null;
  	ArrayList<RCTreeVb> accountBucketsList     = null;
	ArrayList<ColumnHeadersVb> columnHeaders = null;
	ExceptionCode exceptionCode = null;
	CatalogVb catalogVb = null;
	RCTreeVb rcTreeVb = null;
	RCColumnsVb rcColumnsVb = null;
	ArrayList arrListcatalogReportType = null;
	ArrayList joinTypes = null;
	ArrayList formatTypes = null;
	List<RCReleationsVb> relations =null;
	List<RCTreeVb> promptsTree =null;
	int queryPopupLength = -1;
	VisionUsersVb visionUsersVb = null;
	String data="";
	int errorCode =0;
	String reportId ="";
	String reportName="";
	RCReportVb rcReportVb=null;
	ReportsWriterVb reportsWriterVb = null;
	String promptsReportPageLoadValues = "";
	int promptsReportPageLoadValuesCnt=0;
	
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if("Clear".equalsIgnoreCase(actionType)){
		rcReportVb = new RCReportVb();
	}
	if(request.getAttribute("promptsReportPageLoadValues") != null){
		promptsReportPageLoadValues = (String)request.getAttribute("promptsReportPageLoadValues");
		if("Error".equalsIgnoreCase(promptsReportPageLoadValues)){
			promptsReportPageLoadValuesCnt=1;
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
		actionType=exceptionCode.getActionType();
		errorCode=exceptionCode.getErrorCode();
		if("SaveReport".equalsIgnoreCase(actionType)){
			errorCode=exceptionCode.getErrorCode();
			if(exceptionCode.getResponse() !=null){
				data=exceptionCode.getResponse().toString();
				relations = (ArrayList)exceptionCode.getRequest();
				intRelationsCount=relations.size();
			}
			rcReportVb = (RCReportVb)exceptionCode.getOtherInfo();
			reportName=rcReportVb.getReportName();
			reportId=rcReportVb.getReportId();
			actionType = exceptionCode.getActionType();
		}else if("ExecuteReport".equalsIgnoreCase(actionType)){
			if(exceptionCode.getResponse() !=null){
				columnHeaders = (ArrayList<ColumnHeadersVb>)exceptionCode.getRequest();
				data=exceptionCode.getResponse().toString();
				reportsWriterVb = (ReportsWriterVb)exceptionCode.getOtherInfo();
				pageContext.setAttribute("data", data);
				pageContext.setAttribute("columnHeaders", columnHeaders);
				pageContext.setAttribute("drillDownFlag", reportsWriterVb.isDrillFlag());
			}
		}else if("EditReport".equalsIgnoreCase(actionType)){
			if(exceptionCode.getResponse() !=null){
				columnHeaders = (ArrayList<ColumnHeadersVb>)exceptionCode.getRequest();
				data=exceptionCode.getResponse().toString();
				reportsWriterVb = (ReportsWriterVb)exceptionCode.getOtherInfo();
				pageContext.setAttribute("data", data);
				pageContext.setAttribute("columnHeaders", columnHeaders);
				pageContext.setAttribute("drillDownFlag", reportsWriterVb.isDrillFlag());
			}
		}else{
			accountBucketsList = (ArrayList)exceptionCode.getResponse();
			if(accountBucketsList!=null){
				intRecCount = accountBucketsList.size();
			}
			catalogVb = (CatalogVb)exceptionCode.getOtherInfo();
			actionType = exceptionCode.getActionType();
			relations = (ArrayList)exceptionCode.getRequest();
			if(relations!=null){
				intRelationsCount=relations.size();
			}
			promptsTree= (ArrayList)exceptionCode.getResponse();
			if(promptsTree!=null){
				intPromptRecCount = promptsTree.size();
			}
		}
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		if(queryList!=null){
			actionType = (String)queryList.get(0);
			exceptionCode = (ExceptionCode)queryList.get(1);
			accountBucketsList = (ArrayList)exceptionCode.getResponse();
		}
		if(accountBucketsList!=null){
			for(RCTreeVb rcTreeVb1 : accountBucketsList){
				rcTreeVb1.getAlias();
				if(rcTreeVb1.getChildren().size()>0){
					accountBucketsList1 = (ArrayList)accountBucketsList;
				}
			}
		}
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
%>
<% if(promptsReportPageLoadValuesCnt>0){ %>
	<input type="hidden" id="promptsReportPageLoadValues" name="promptsReportPageLoadValues" value="<%=promptsReportPageLoadValues%>">
<% }else{ %>
	
	<% if("ExecuteReport".equalsIgnoreCase(actionType) && "F".equalsIgnoreCase(strSeverity)){%>
			<script>
					$.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:"<%=strResult%>",
					    type:"error"
					});
				</script>	
	<%} %>	

		<% if(!"ExecuteReport".equalsIgnoreCase(actionType) && !"EditReport".equalsIgnoreCase(actionType)){%>
			<div id="demoResult">
				<input type="hidden" name="result" id="result" <%if(strResult.trim().length() > 0){ %> value="<%=strResult%>" <%}else{%> value="" <%}%>/>
				<input type="hidden" name="errorCode" id="errorCode" value='<%=errorCode%>'/>
				
		 <%if("SaveReport".equalsIgnoreCase(actionType)){%>
			<script>
				var reportName='<%=rcReportVb.getReportName()%>';
				errorCode='<%=errorCode%>';
				reportId='<%=rcReportVb.getReportId()%>';
				currentactionType='<%=actionType%>';
				result='<%=strResult%>';
			</script>
			<input type="hidden" name="repName" id="repName" value='<%=rcReportVb.getReportName()%>'/>
			<input type="hidden" name="repId" id="repId" value='<%=rcReportVb.getReportId()%>'/>
		<%}%>
			</div>
			<div id="demoTe">
			<script>
			<%if(!"SaveReport".equalsIgnoreCase(actionType) && !"ExecuteReport".equalsIgnoreCase(actionType) && !"EditReport".equalsIgnoreCase(actionType)){%>
				var tmpCollection =new Array();
				<%if(relations!=null){
					for(int i = 0; i < relations.size(); i++) {%>
					var tmp =new Object();
					tmp.joinString1 =  "<%=((RCReleationsVb)relations.get(i)).getJoinString1()%>"; 
					tmp.joinString2 =  "<%=((RCReleationsVb)relations.get(i)).getJoinString2()%>"; 
					tmp.joinString3 =  "<%=((RCReleationsVb)relations.get(i)).getJoinString3()%>"; 
					tmp.joinString4 =  "<%=((RCReleationsVb)relations.get(i)).getJoinString4()%>"; 
					tmp.joinString5 =  "<%=((RCReleationsVb)relations.get(i)).getJoinString5()%>"; 
					tmp.joinType =  "<%=((RCReleationsVb)relations.get(i)).getJoinType()%>";
					tmp.filterCondition1 =  "<%=((RCReleationsVb)relations.get(i)).getFilterCondition1()%>"; 
					tmp.filterCondition2 =  "<%=((RCReleationsVb)relations.get(i)).getFilterCondition2()%>"; 
					tmp.filterCondition3 =  "<%=((RCReleationsVb)relations.get(i)).getFilterCondition3()%>"; 
					tmp.filterCondition4 =  "<%=((RCReleationsVb)relations.get(i)).getFilterCondition4()%>"; 
					tmp.filterCondition5 =  "<%=((RCReleationsVb)relations.get(i)).getFilterCondition5()%>"; 
					tmp.toTableId =  "<%=((RCReleationsVb)relations.get(i)).getToTableId()%>";
					tmp.fromTableId =  "<%=((RCReleationsVb)relations.get(i)).getFromTableId()%>";
					tmpCollection[<%= i %>] = tmp;
				<%}}%>
				var arrayLength = tmpCollection.length;
				document.getElementById('relationSize').value="<%=intRecCount%>";
				var prompttmpCollection =new Array();
				<%if(promptsTree!=null){for(int i = 0; i < promptsTree.size(); i++) {%>
					var prompttmp =new Object();
					prompttmp.alias =  "<%=((RCTreeVb)promptsTree.get(i)).getAlias()%>"; 
					prompttmp.tableName =  "<%=((RCTreeVb)promptsTree.get(i)).getTableName()%>"; 
					prompttmp.tableId =  "<%=((RCTreeVb)promptsTree.get(i)).getTableId()%>"; 
					prompttmpCollection[<%= i %>] = prompttmp;
				<%}}%>
				var arrayLength = prompttmpCollection.length;
				document.getElementById('promptSize').value="<%=intPromptRecCount%>";
			<%}%>
			</script>
			</div>
		<%}%>
		
		 
		<% if ( ("ExecuteReport".equalsIgnoreCase(actionType) && columnHeaders != null) || (columnHeaders != null && "EditReport".equalsIgnoreCase(actionType)) ){%>
			<link href="css/dataTables.css" rel="stylesheet"></link>
			<script src="js/jquery.dataTables.js"></script>
			<style type="text/css">
			.exportButtonsHbox{
				padding: 5px;
				margin-top:5px;
				vertical-align:center;
				background-color:#ffffff;
				height:20px;
				border:1px solid #999;
			}
			.section {
				clear: both;
				padding: 0px;
				margin: 0 10px;
			}
			.col {
				display: block;
				float:left;
				margin: 10px 0 10px 0;
			}
			.col:first-child { 
				margin-left: 0; 
			}
			.group:before,
			.group:after {
				content:"";
				display:table;
			}
			.group:after {
				clear:both;
			}
			.group {
			    zoom:1; 
			}
			.span_3_of_3 {
				width: 100%;
			}
			.span_2_of_3 {
				width: 66.33%;
			}
			.span_1_of_3 {
				width: 32.66%;
			}
			@media only screen and (max-width: 480px) {
				.col { 
					margin: 1% 0 1% 0%;
				}
			}
			@media only screen and (max-width: 480px) {
				.span_3_of_3 {
					width: 100%; 
				}
				.span_2_of_3 {
					width: 100%; 
				}
				.span_1_of_3 {
					width: 100%;
				}
			}
			.left{
				text-align:left;
				width:20%;
			}
			.right{
				text-align:right;
				width:20%;
			}
			.center{
				text-align:center;
				width:58%;
			}
			.dataTables_scrollHeadInner{
				background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
				filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#639EBD', endColorstr='#004E78');
				color:#ffffff;
			}
			/*alternate rows of table*/
			table.dataTable tbody tr {
			    background-color: #D8E4F4;
			}
			/*borders of table*/
			table.dataTable.cell-border tbody th, table.dataTable.cell-border tbody td {
			    border-right: 1px solid #3D5C71;
			    border-top: 1px solid #3D5C71;
			}
			table.dataTable thead th,table.dataTable thead td {
			    padding: 3px 2px;
			    border-right: 1px solid #3D5C71;
			    border-top: 1px solid #3D5C71;
			    border-bottom: 1px solid #3D5C71;
			    background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
				filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#639EBD', endColorstr='#004E78');
				color:#fff;
			}
			.dataTables_wrapper.no-footer .dataTables_scrollBody {
			    border-bottom: 0px;
			}
			table.dataTable tbody td {
			    padding: 3px 2px !important;
			}
			table#reptTableHeader tbody tr td{
				padding: 0px 3px;
			}
			table.DTFC_Cloned thead, table.DTFC_Cloned tfoot {
			    background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
				filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#639EBD', endColorstr='#004E78');
			    color: #fff;
			}
			table.dataTable.no-footer {
			    border-bottom: 1px solid #3D5C71;
			}
			#reptTableOuter{
			    margin:auto;
			    border: 1px solid #3D5C71;
			}
			table.dataTable.cell-border tbody tr:first-child th, table.dataTable.cell-border tbody tr:first-child td{
			    /*border: 1px solid #3D5C71;*/
			}
			</style>
			
			<div class="viewRept_top">
				<div class="section group">
					<div class="col span_1_of_3 left">
						<img id="img1" src="images/vision-logo.png" style="margin-top:10px"/>
					</div>
					<div class="col span_1_of_3 center">
						<p class="reportTitle"><%if("ExecuteReport".equalsIgnoreCase(actionType) && reportsWriterVb.getReportId()!=null && reportsWriterVb.getReportDescription()!=null){%> <%=reportsWriterVb.getReportDescription()%> <%}%></p>
					</div>
					<div class="col span_1_of_3 right" style="width:21.5% !important;">
						<img id="img2" src="images/Sunoida.png" />
					</div>
				</div>
			</div>
			<div class="exportButtonsHbox">
				<div style="float:left;margin-top:3px;">
				</div>
				<div style="float:right;margin-top:2px;">
					<img style="padding-left:5px;cursor:pointer;" data-reportid="" id="btnExl" title="<message:message code="excel"/>" class="excel" src="images/excel_icon.gif" title="<message:message code='excel' />"/>
					<img style="padding-left:5px;cursor:pointer;" data-reportid="" id="btnCsv" title="<message:message code="csv"/>" class="csv" src="images/csv_icon.png" title="<message:message code='csv' />" />
				</div>
			</div>
			<div class="viewRept_bottom">
				<div id="reptTableOuter">
				
				<table <%if("ExecuteReport".equalsIgnoreCase(actionType) && reportsWriterVb.getReportId()!=null){%> id="reptTable<%=reportsWriterVb.getReportId()%>" <%}else{%> id="reptTable" <%}%> class="stripe cell-border hover" cellspacing="0" width="100%">
					<thead>
						<tr>
						<%if(columnHeaders != null)
							for(ColumnHeadersVb columnHeadersVb:columnHeaders){
								if( "DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
									|| "DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption())
									|| "SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption())){
									continue;
								}%>
								<th style="white-space:nowrap;<%=columnHeadersVb.getColType()%>" nowrap ><%=StringUtils.arrayToDelimitedString(columnHeadersVb.getCaption().split("_"), " ")%></th> 
							<%}%>
						</tr>
					</thead>
		<tbody>
		<% 
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Using factory get an instance of document builder
			DocumentBuilder db = dbf.newDocumentBuilder();
			InputStream is = new ByteArrayInputStream(data.getBytes("UTF-8"));
			//parse using builder to get DOM representation of the XML file
			org.w3c.dom.Document dom = db.parse(is);
			org.w3c.dom.Element docEle = dom.getDocumentElement();
			NodeList nl = docEle.getElementsByTagName("tableRow");
			if(nl != null && nl.getLength() > 0) {
					for(int loopCnt = 0 ; loopCnt < nl.getLength();loopCnt++) {
						Element el = (Element)nl.item(loopCnt);
						NodeList ncl  = el.getChildNodes();
						NodeList formatTypeNodes = el.getElementsByTagName("formatType");
						String formatType = "";
						if(formatTypeNodes != null && formatTypeNodes.item(0) != null)
							formatType = formatTypeNodes.item(0).getTextContent();%>
						<tr><%
						for(int loopCount=0;loopCount<ncl.getLength();loopCount++){
							Element el1= (Element)ncl.item(loopCount);
							if(el1 != null && "formatType".equalsIgnoreCase(el1.getNodeName())){
								continue;
							}
							String cellValue = el1 == null || el1.getFirstChild() == null? "":el1.getFirstChild().getNodeValue();
							String align="text-align:left;";
						     if(!"T".equalsIgnoreCase(columnHeaders.get(loopCount).getColType())){
						       align="text-align:right;";
						     }%>
							<td style="white-space:nowrap;<%=align%>" nowrap><%=cellValue%></td>
						<%}%></tr>
					<%}}%>
		</tbody>
		</table>
			</div>
		<%if (reportsWriterVb.getTotalRows()>100){%>
			<div id="Above1000rows" style="margin-top:7px;text-align:left;">* Maximum of only 100 rows displayed. Use export option for the complete list.</div>
		<%}%>
			</div>
			<script>
			function calculateCells(){
			    var table = document.getElementById("table");
			    var max = 0;
			    for(var i=0;i<table.rows.length;i++) {
			        if(max < table.rows[i].cells.length)
			            max = table.rows[i].cells.length;
			    }
			    return max;
			}
			$('#btnExl').on('click',function(){
				var queryString='';
				var loadcatalogueId=document.getElementById('loadcatalogueId').value;
				var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
				if(stringHasValue(document.getElementById('editrepId').value)){
					var editrepId=document.getElementById('editrepId').value;
					var queryType=document.getElementById('editQueryType'+editrepId+'').value;
					var reportName=document.getElementById('editRepId'+editrepId+'').value;
				}else{
					var reportName=document.getElementById('reportId').value;
					if(reportName=="null" || reportName==null || reportName=="" || reportName===undefined || reportName=="undefined"){
						reportName=document.getElementById('repId').value;
					}
					if(reportName=="null" ||reportName==null || reportName=="" || reportName===undefined || reportName=="undefined"){
						reportName=document.getElementById('repName').value;
					}
					queryString=queryString+'reportName='+reportName;
					
						if($('#gridtableID1 > tbody').attr('disabled')=="disabled"){
							var queryType="C";
						}else if(dpHierarchy=="0"){
							var queryType="A";
						}else{
							var queryType="D";
						}
				}
				var reportQuery="";	
				if(stringHasValue(document.getElementById('txtCustomeQuery').value)){
					reportQuery =  document.getElementById('txtCustomeQuery').value;
				}else{
					reportQuery =  document.getElementById('queryString').value;
				}
				if(!stringHasValue(reportName)){
					if(stringHasValue(uploadReportID)){
					  	reportName=uploadReportID;
					}
				}
				var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
				queryString=queryString+'&queryType='+queryType;
				queryString=queryString+'&queryString='+escape(reportQuery);
				queryString=queryString+'&reportDescription='+reportName;
				queryString=queryString+'&catalogueId='+loadcatalogueId;
				queryString=queryString+'&reportId='+reportName;
				queryString=queryString+'&csrfPreventionSalt='+saltToken;
					
				document.getElementById('dialog').style.display='block';
				document.getElementById('dialog_overlay').style.display='block';
				$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
		 		$('#dialog').css('z-index','999999');
					
		 		 if(ajx_req1){
		 		  	ajx_req1.abort();
		 	   	}
		 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
				    url: 'CatalogReportsDisplayXls.html',
				    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				    cache: false,
				    data:queryString,
				    beforeSend: function (){
					    showProgressBar();
				    },success: function (data, status, jqXHR) {
				        var fileName = reportName+".xlsx";
				    },error: function (jqXHR, status, err) {
				    	$.msgBox({
							title:"<message:message code='error' javaScriptEscape='true' />",
						    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
						    type:"error"
						});
				    },complete: function (jqXHR, status) {
						 hideProgressBar();
						 if(status=="success"){
					 		var fileName = reportName+".xlsx";
					 		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
				         	var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+fileName+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
						 }
				    }
				});
		});  
		
			$('#btnCsv').on('click',function(){
				var queryString='';
				
				var loadcatalogueId=document.getElementById('loadcatalogueId').value;
				var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
				if(stringHasValue(document.getElementById('editrepId').value)){
					var editrepId=document.getElementById('editrepId').value;
					var queryType=document.getElementById('editQueryType'+editrepId+'').value;
					var reportName=document.getElementById('editRepId'+editrepId+'').value;
				}else{
					var reportName=document.getElementById('reportId').value;
					if(reportName=="null" || reportName==null || reportName=="" || reportName===undefined || reportName=="undefined"){
						reportName=document.getElementById('repId').value;
					}
					if(reportName=="null" ||reportName==null || reportName=="" || reportName===undefined || reportName=="undefined"){
						reportName=document.getElementById('repName').value;
					}
					queryString=queryString+'reportName='+reportName;
					
						if($('#gridtableID1 > tbody').attr('disabled')=="disabled"){
							var queryType="C";
						}else if(dpHierarchy=="0"){
							var queryType="A";
						}else{
							var queryType="D";
						}
				}
				var reportQuery="";	
				if(stringHasValue(document.getElementById('txtCustomeQuery').value)){
					reportQuery =  document.getElementById('txtCustomeQuery').value;
				}else{
					reportQuery =  document.getElementById('queryString').value;
				}
				if(!stringHasValue(reportName)){
					if(stringHasValue(uploadReportID)){
					  	reportName=uploadReportID;
					}
				}
				var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
				queryString=queryString+'&queryType='+queryType;
				queryString=queryString+'&queryString='+escape(reportQuery);
				queryString=queryString+'&reportDescription='+reportName;
				queryString=queryString+'&catalogueId='+loadcatalogueId;
				queryString=queryString+'&reportId='+reportName;
				queryString=queryString+'&csrfPreventionSalt='+saltToken;
				
				document.getElementById('dialog').style.display='block';
				document.getElementById('dialog_overlay').style.display='block';
				$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
		 		$('#dialog').css('z-index','999999');
		
		 		 if(ajx_req1){
		 		  	ajx_req1.abort();
		 	   	}
		 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
					    url: 'CatalogReportsDisplayCsv.html',
					    data:queryString,
					    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
					    cache: false,
					    beforeSend: function (){
					     showProgressBar();
					    },success: function (data, status, jqXHR) {
					        var fileName = reportName+".csv";
					    },error: function (jqXHR, status, err) {
					    	 $.msgBox({
									title:"<message:message code='error' javaScriptEscape='true' />",
								    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
								    type:"error"
								});
					    },complete: function (jqXHR, status) {
						    hideProgressBar();
						    if(status=="success"){
						  	 	var fileName = reportName+".csv";
						  	 	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
					        	var myWindow =window.open("ExportXlsServlet?fileType=.csv&fileName="+fileName+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
						    }
					
					    }
					  });
					});  
		
			</script>
		<%}else if(!"EditReport".equalsIgnoreCase(actionType)){%>
			<% if(intRecCount>0 && !"SaveReport".equalsIgnoreCase(actionType) && !"ExecuteReport".equalsIgnoreCase(actionType)){%>
		<div id="demo">
			<ul>
				<%int subIdx = 0;
					 for(RCTreeVb rcTreeVb1 : accountBucketsList){
						rcTreeVb1.getAlias();
						  if(rcTreeVb1.getChildren().size()>0){
				%>
				 <li data-rownum="<%=subIdx%>" class="folder" data-baseTableAlias="<%=rcTreeVb1.getAlias()%>" data-baseTableName="<%=rcTreeVb1.getTableName()%>"  data-baseTableId="<%=rcTreeVb1.getTableId()%>" data-accountOfficerFlag="<%=rcTreeVb1.getAccountOfficerFlag()%>" data-productAttributeFlag="<%=rcTreeVb1.getProductAttributeFlag()%>" data-sbuCodeFlag="<%=rcTreeVb1.getSbuCodeFlag()%>" data-oucAttributeFlag="<%=rcTreeVb1.getOucAttributeFlag()%>" data-productSuperGroupFlag="<%=rcTreeVb1.getProductSuperGroupFlag()%>" data-businessGroupFlag="<%=rcTreeVb1.getBusinessGroupFlag()%>" data-regionProvinceFlag="<%=rcTreeVb1.getRegionProvinceFlag()%>" data-legalVehiclesFlag="<%=rcTreeVb1.getLegalVehiclesFlag()%>" data-countryFlag="<%=rcTreeVb1.getCountryFlag()%>" data-leBookFlag="<%=rcTreeVb1.getLeBookFlag()%>"  id="<%=rcTreeVb1.getBaseTableFlag()%>"><%=rcTreeVb1.getAlias()%>
				 	<ul>
			     <%
					accountBucketsList1 = (ArrayList)rcTreeVb1.getChildren();
			    		 for(RCColumnsVb rcColumnsVb2 : accountBucketsList1){
				     %>
				     			<li data-magenableflag="<%=rcColumnsVb2.getMagEnableFlag()%>" data-magtype="<%=rcColumnsVb2.getMagType()%>"  data-magincludegroupcol="<%=rcColumnsVb2.getIncludeGroupCol()%>" data-magdefault="<%=rcColumnsVb2.getMagDefault()%>" data-magqueryid="<%=rcColumnsVb2.getMagQuery()%>"  data-joincondition="<%=rcColumnsVb2.getJoinCondition()%>" data-formattype="<%=rcColumnsVb2.getFormatType()%>" data-tablealias="<%=rcTreeVb1.getAlias()%>" data-tablename="<%=rcColumnsVb2.getTableName()%>" data-tableid="<%=rcColumnsVb2.getTableId()%>"  data-colname="<%=rcColumnsVb2.getColName()%>" data-coltype="<%=rcColumnsVb2.getColType()%>" data-coldisplaytype="<%=rcColumnsVb2.getColDisplayType()%>" <%if(rcColumnsVb2.isAliasRequired() == true){ %> data-alias="<%=rcColumnsVb2.getAlias()%>" <%}else{ %> data-alias="" <%}%>><%=rcColumnsVb2.getAlias()%></li>
				<%}%>
				</ul>
				 <%}%>
					<%subIdx++;%>	
					<%}%>						
			</ul>
			</div>
				<%} %>
		<%}%>
		<%
		if(strResult.trim().length() > 0 && "EditReport".equalsIgnoreCase(actionType)){
			if("F".equalsIgnoreCase(strSeverity)){%>
				<script>
					$.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:"<%=strResult%>",
					    type:"error"
					});
				</script>	
		<%}else if("S".equalsIgnoreCase(strSeverity)){%>
				<script>
					$.msgBox({
					    title:"<message:message code='success' javaScriptEscape='true' />",
					    content:"<%=strResult%>"
					});
							
				</script>
		<%}}%>
  <%}%>	