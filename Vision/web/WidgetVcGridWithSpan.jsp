<%@page import="com.vision.vb.VcReportGenerationVb"%>
<%@page import="com.vision.vb.ColumnHeadersVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.VcReportGenDataDisplayVb"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="java.text.DecimalFormat"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>

<%
	/* JSP Variables Initialisation */
  	String strResult = "";
  	String strSeverity = "S";
	VcReportGenerationVb vObjMain = null;
	ArrayList reportDisplayAl =new ArrayList();
	ArrayList reportMasterAl =new ArrayList();
	List<VcReportGenDataDisplayVb> dataList = new ArrayList<VcReportGenDataDisplayVb>();
	List<VcReportGenDataDisplayVb> baseDataList = new ArrayList<VcReportGenDataDisplayVb>();
	ExceptionCode exceptionCode = null;
	Object multiBaseArr[][] = null;
	Object multiDataArr[][] = null;
	String multiStyleArr[][] =null;
	Object colHeader[] = null;
	List multiTabQuery =null;
	DecimalFormat formatter = new DecimalFormat( "#,##0.00" );
	List<ColumnHeadersVb> columnHeadersList = null;
	if(request.getAttribute("VcGridReportDisplay") != null){
		exceptionCode =(ExceptionCode)request.getAttribute("VcGridReportDisplay");
		if(exceptionCode.getResponse() !=null){
			reportMasterAl = (ArrayList)exceptionCode.getResponse();
		}
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if (exceptionCode.getErrorCode() == 1) {
	strSeverity = "S";
		} else {
	strSeverity = "F";
	if (strResult.indexOf("]; ORA-") > 0)
		strResult = strResult.substring(0,
				strResult.indexOf("]; ORA-"));
		}
		if(exceptionCode.getOtherInfo() !=null){
	vObjMain =(VcReportGenerationVb)exceptionCode.getOtherInfo();
		}
		if(exceptionCode.getRequest() !=null){
	columnHeadersList =(List<ColumnHeadersVb>)exceptionCode.getRequest();
		}
	}
%>
<%if("S".equalsIgnoreCase(strSeverity)){%>
		<div style="max-width: 100% !important; height: 100%;">
			<%if(!reportMasterAl.isEmpty()){
				boolean isOneLevel = false;
				if(reportMasterAl.size()==1)
					isOneLevel=true;%>
			<div class="gridDisplayDiv">
				<div class="baseTblHold clear">
				<%if(!isOneLevel){%>
					<%for(int idx=0;idx<reportMasterAl.size();idx++){
						if(reportMasterAl.get(idx)!=null){%>
						<table id="VcListgridtableIDBase<%=(idx+1)%>" class="stripe cell-border hover reptTable display gridBaseTbl" cellspacing="0" width="100%">
						<tbody>
						<tr>
						<%reportDisplayAl = (ArrayList) reportMasterAl.get(idx);
						String[] baseColHdrArray = (String[])reportDisplayAl.get(0);
						for(String colHdr:baseColHdrArray){%>
							<th><%=colHdr%></th>
						<%}%>
						</tr>
						<%baseDataList = (List<VcReportGenDataDisplayVb>) reportDisplayAl.get(3);
						Integer commonRowId = null;%>
						<tr>
						<%for(VcReportGenDataDisplayVb baseDataVb:baseDataList){%>
							<%commonRowId = (commonRowId==null)?baseDataVb.getRowId():commonRowId;
							if(commonRowId!=baseDataVb.getRowId()){%>
								</tr><tr>
								<%commonRowId = baseDataVb.getRowId();%>
							<%}%>
							<%if("N".equalsIgnoreCase(baseDataVb.getColType())){%>
								<td rowspan="<%=(ValidationUtil.isValid(baseDataVb.getRowSpan()) && baseDataVb.getRowSpan()!=0)?baseDataVb.getRowSpan():""%>" style="text-align: right;"><%=ValidationUtil.isValid(baseDataVb.getDataToDisplay())?formatter.format(Double.parseDouble(baseDataVb.getDataToDisplay()+"")):""%></td>
							<%}else{%>
								<td rowspan="<%=(ValidationUtil.isValid(baseDataVb.getRowSpan()) && baseDataVb.getRowSpan()!=0)?baseDataVb.getRowSpan():""%>" style="text-align: left;"><%=baseDataVb.getDataToDisplay()%></td>
							<%}%>
						<%}%>
						</tr>
						</tbody>
						</table>
						<%}%>
					<%}%>
				<%}%>
				</div>
				<div class="dataTblHold clear" style="overflow:auto;">
					<table id="VcListgridtableIDData" class="stripe cell-border hover reptTable display gridDataTbl" cellspacing="0" width="100%">
					<thead>
						<tr>
							<%boolean nextRow = false;
							boolean nextRow3 = false;
							boolean nextRow4 = false;
							boolean nextRow5 = false;
							boolean nextRow6 = false;
							boolean nextRow7 = false;
							if(columnHeadersList != null){
								for(ColumnHeadersVb columnHeadersVb:columnHeadersList){
									if(isOneLevel || !"T".equalsIgnoreCase(columnHeadersVb.getColType())){
										if(columnHeadersVb.getLabelRowNum() == 1){%>
											<th style="font-weight:bold; color:#000;" <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>
										<%}else if(columnHeadersVb.getLabelRowNum() == 2){ 
											if(!nextRow){
												nextRow = true;%>
												</tr><tr>
											<%}%>
											<th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>
										<%}else if(columnHeadersVb.getLabelRowNum() == 3){
											if(!nextRow3){
												nextRow3 = true;%>
												</tr><tr>
											<%}%>
											<th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>		
										<%}else if(columnHeadersVb.getLabelRowNum() == 4){
											if(!nextRow4){
												nextRow4 = true;%>
												</tr><tr>
											<%}%>
											<th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>		
										<%}else if(columnHeadersVb.getLabelRowNum() == 5){
											if(!nextRow5){
												nextRow5 = true;%>
												</tr><tr>
											<%}%>
											<th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>		
										<%}else if(columnHeadersVb.getLabelRowNum() == 6){
											if(!nextRow6){
												nextRow6 = true;%>
												</tr><tr>
											<%}%>
											<th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>		
										<%}else if(columnHeadersVb.getLabelRowNum() == 7){
											if(!nextRow7){
												nextRow7 = true;%>
												</tr><tr>
											<%}%>
											<th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>		
										<%}%>
									 <%}%>
								<%}
							}%>
						</tr>
					</thead>
					<tbody>
					<%if(!isOneLevel){
						for(int idx =0;idx <reportMasterAl.size();idx++){
							if(reportMasterAl.get(idx)!=null){%>
								<%reportDisplayAl = (ArrayList) reportMasterAl.get(idx);
								Integer dataColCount = (Integer) reportDisplayAl.get(1);
								System.out.println("dataColCount:"+dataColCount);%>
								<tr><td colspan="<%=dataColCount%>" style="background-color:  red;"></td></tr>
								<%dataList = (List<VcReportGenDataDisplayVb>) reportDisplayAl.get(2);
								Integer commonRowId = null;%>
								<tr>
								<%for(VcReportGenDataDisplayVb dataVb:dataList){%>
									<%commonRowId = (commonRowId==null)?dataVb.getRowId():commonRowId;
									if(commonRowId!=dataVb.getRowId()){%>
										</tr><tr>
										<%commonRowId = dataVb.getRowId();%>
									<%}%>
									<%if("N".equalsIgnoreCase(dataVb.getColType())){%>
										<td rowspan="<%=(ValidationUtil.isValid(dataVb.getRowSpan()) && dataVb.getRowSpan()!=0)?dataVb.getRowSpan():""%>" style="text-align: right;"><%=(ValidationUtil.isValid(dataVb.getDataToDisplay()))?formatter.format(Double.parseDouble(""+dataVb.getDataToDisplay())):""%></td>
									<%}else{%>
										<td rowspan="<%=(ValidationUtil.isValid(dataVb.getRowSpan()) && dataVb.getRowSpan()!=0)?dataVb.getRowSpan():""%>" style="text-align: left;"><%=(ValidationUtil.isValid(dataVb.getDataToDisplay()))?dataVb.getDataToDisplay():""%></td>
									<%}%>
								<%}%>
								</tr>
							<%}%>
						<%}%>
					<%}else{
						for(int idx =0;idx <reportMasterAl.size();idx++){
							if(reportMasterAl.get(idx)!=null){%>
								<%reportDisplayAl = (ArrayList) reportMasterAl.get(idx);
								baseDataList = (List<VcReportGenDataDisplayVb>) reportDisplayAl.get(3);
								dataList = (List<VcReportGenDataDisplayVb>) reportDisplayAl.get(2);
								Integer commonRowId = null;%>
								<tr>
								<%for(VcReportGenDataDisplayVb baseDataVb:baseDataList){%>
									<%commonRowId = (commonRowId==null)?baseDataVb.getRowId():commonRowId;
									if(commonRowId!=baseDataVb.getRowId()){%>
										<%for(VcReportGenDataDisplayVb dataVb:dataList){%>
											<%if(commonRowId == dataVb.getRowId()){%>
												<%if("N".equalsIgnoreCase(dataVb.getColType())){%>
													<td rowspan="<%=(ValidationUtil.isValid(dataVb.getRowSpan()) && dataVb.getRowSpan()!=0)?dataVb.getRowSpan():""%>" style="text-align: right;"><%=(ValidationUtil.isValid(dataVb.getDataToDisplay()))?formatter.format(Double.parseDouble(""+dataVb.getDataToDisplay())):""%></td>
												<%}else{%>
													<td rowspan="<%=(ValidationUtil.isValid(dataVb.getRowSpan()) && dataVb.getRowSpan()!=0)?dataVb.getRowSpan():""%>" style="text-align: left;"><%=(ValidationUtil.isValid(dataVb.getDataToDisplay()))?dataVb.getDataToDisplay():""%></td>
												<%}%>
											<%}%>
										<%}%>
										</tr><tr>
										<%commonRowId = baseDataVb.getRowId();%>
									<%}%>
									<%if("N".equalsIgnoreCase(baseDataVb.getColType())){%>
										<td rowspan="<%=(ValidationUtil.isValid(baseDataVb.getRowSpan()) && baseDataVb.getRowSpan()!=0)?baseDataVb.getRowSpan():""%>" style="text-align: right;"><%=(ValidationUtil.isValid(baseDataVb.getDataToDisplay()))?formatter.format(Double.parseDouble(""+baseDataVb.getDataToDisplay())):""%></td>
									<%}else{%>
										<td rowspan="<%=(ValidationUtil.isValid(baseDataVb.getRowSpan()) && baseDataVb.getRowSpan()!=0)?baseDataVb.getRowSpan():""%>" style="text-align: left;"><%=baseDataVb.getDataToDisplay()%></td>
									<%}%>
								<%}%>
								<%for(VcReportGenDataDisplayVb dataVb:dataList){%>
									<%if(commonRowId == dataVb.getRowId()){%>
										<%if("N".equalsIgnoreCase(dataVb.getColType())){%>
											<td rowspan="<%=(ValidationUtil.isValid(dataVb.getRowSpan()) && dataVb.getRowSpan()!=0)?dataVb.getRowSpan():""%>" style="text-align: right;"><%=(ValidationUtil.isValid(dataVb.getDataToDisplay()))?formatter.format(Double.parseDouble(""+dataVb.getDataToDisplay())):""%></td>
										<%}else{%>
											<td rowspan="<%=(ValidationUtil.isValid(dataVb.getRowSpan()) && dataVb.getRowSpan()!=0)?dataVb.getRowSpan():""%>" style="text-align: left;"><%=(ValidationUtil.isValid(dataVb.getDataToDisplay()))?dataVb.getDataToDisplay():""%></td>
										<%}%>
									<%}%>
								<%}%>
								</tr>
							<%}%>
						<%}%>
					<%}%>
					</tbody>
					</table>
				</div>
			</div>
			<%}%>
		</div>
		<style>
			#VcListgridtableIDData th{
				color:#000 !important;
			}
		</style>
<%}%>	