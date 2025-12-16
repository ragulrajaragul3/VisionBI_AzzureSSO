<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.RCReportVb"%>
<%@page import="com.vision.vb.CatalogVb"%>
<%@page import="com.vision.vb.RCReportFieldsVb"%>
<%@page import="com.vision.vb.RCReleationsVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList<RCReportVb> arrListMain     = null;
  	long intMaker           = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
	CatalogVb vObjMain = new CatalogVb();
	RCReportVb vObjMain1 = new RCReportVb();
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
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
		vObjMain=(CatalogVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) + " of " + vObjMain.getTotalRows();
%>
	<%if (totalRows >= 1){
		for(Ctr=0; Ctr < arrListMain.size(); Ctr++){
	%>
		<tr style="color: #000000;height: 22px !important;" id="Cat<%=Ctr%>">
			<%vObjMain1 = (RCReportVb) arrListMain.get(Ctr);%>
			<td style="padding-left:5px;cursor:pointer;" id="tcatalog<%=vObjMain1.getReportId()%>" data-reportQuery="<%=vObjMain1.getQueryString()%>" data-queryType="<%=vObjMain1.getQueryType()%>" class="Cat<%=Ctr%>" onClick="dialogReportPop('Cat<%=Ctr%>','<%=vObjMain1.getReportId()%>')" ondblclick="fnExecuteReport();"><%=vObjMain1.getReportDescription()%></td>
			<%if(vObjMain1.getReportFields()!=null && vObjMain1.getReportFields().size()>0){
				for(int idx=0; idx<vObjMain1.getReportFields().size(); idx++){
				%>
			<input type="hidden" id="numberOfRepFields<%=vObjMain1.getReportId()%>" name="numberOfRepFields<%=vObjMain1.getReportId()%>" value="<%=vObjMain1.getReportFields().size()%>"/>
			<input type="hidden" id="data-repf-colName<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-colName<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getColName()%>"/>
			<input type="hidden" id="data-repf-reportId<%=idx%><%=vObjMain1.getReportId()%>"  name="data-repf-reportId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getReportId()%>"/>
			<input type="hidden" id="data-repf-catId<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-catId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getCatalogId()%>"/>
			<input type="hidden" id="data-repf-userId<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-userId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getUserId()%>"/>
			<input type="hidden" id="data-repf-SortType<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-SortType<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getSortType()%>"/>
			<input type="hidden" id="data-repf-DisplayFlag<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-DisplayFlag<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getDisplayFlag()%>"/>
			<input type="hidden" id="data-repf-GroupBy<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-GroupBy<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getGroupBy()%>"/>
			<input type="hidden" id="data-repf-ColDisplayType<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-ColDisplayType<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getColDisplayType()%>"/>
			<input type="hidden" id="data-repf-tableId<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-tableId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getTabelId()%>"/>
			<input type="hidden" id="data-repf-colId<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-colId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getColId()%>"/>
			<input type="hidden" id="data-repf-alias<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-alias<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getAlias()%>"/>
			<input type="hidden" id="data-repf-value1<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-value1<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getValue1()%>"/>
			<input type="hidden" id="data-repf-value2<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-value2<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getValue2()%>"/>
			<input type="hidden" id="data-repf-operator<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-operator<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getOperator()%>"/>
			<input type="hidden" id="data-repf-conoperator<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-conoperator<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getConditionOperator()%>"/>
			<input type="hidden" id="data-repf-agfun<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-agfun<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getAggFunction()%>"/>
			<input type="hidden" id="data-repf-colType<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-colType<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getColType()%>"/>
			<input type="hidden" id="data-repf-forType<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-forType<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getFormatType()%>"/>
			<input type="hidden" id="data-repf-joinCnd<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-joinCnd<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getJoinCondition()%>"/>
			
			<input type="hidden" id="data-repf-sortorder<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-sortorder<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getSortOrder()%>"/>
			<input type="hidden" id="data-repf-tablename<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-tablename<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getTabelName()%>"/>
			
			<input type="hidden" id="data-repf-magEnableFlag<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-magEnableFlag<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getMagEnableFlag()%>"/>
			<input type="hidden" id="data-repf-magType<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-magType<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getMagType()%>"/>
			<input type="hidden" id="data-repf-magDefault<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-magDefault<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getMagDefault()%>"/>
			<input type="hidden" id="data-repf-magQueryId<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-magQueryId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getMagQuery()%>"/>
			<input type="hidden" id="data-repf-magIncludeGroupCol<%=idx%><%=vObjMain1.getReportId()%>" name="data-repf-magIncludeGroupCol<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getIncludeGroupCol()%>"/>
			
		<%}} %>
		<%}%>
		</tr>
	<%}%>
<%
if(strResult.trim().length() > 0){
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