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
	ArrayList<Object[][]> responseDataMatrixList =new ArrayList<Object[][]>();
	ExceptionCode exceptionCode = null;
	Object multiBaseArr[][] = null;
	Object multiDataArr[][] = null;
	String multiStyleArr[][] =null;
	Object colHeader[] = null;
	List multiTabQuery =null;
	List<ColumnHeadersVb> columnHeadersList = null;
	if(request.getAttribute("VcGridReportDisplay") != null){
		exceptionCode =(ExceptionCode)request.getAttribute("VcGridReportDisplay");
		if(exceptionCode.getResponse() !=null){
	reportDisplayAl = (ArrayList)exceptionCode.getResponse();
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
	System.out.println("columnHeadersList:"+columnHeadersList.size());
		}
	}
%>
<%
	if("S".equalsIgnoreCase(strSeverity)){
%>
	<div id="dddd" style="width: 100%; height: 100%;">
	<%
		if(!reportDisplayAl.isEmpty()){
	%>
	<div class="gridDisplayDiv">
		<%
			for(int idx =0;idx <reportDisplayAl.size();idx++){
			if(reportDisplayAl.get(idx)!=null){
		%>
			<div class="levelTblHold clear">
			
			<table id="VcListgridtableIDData<%=(idx+1)%>" class="stripe cell-border hover reptTable display gridDataTbl" cellspacing="0" width="100%">
			<thead>
			<tr>
			 <%
			 	boolean nextRow = false;
			 	 boolean nextRow3 = false;
			 	 boolean nextRow4 = false;
			 	 boolean nextRow5 = false;
			 	 boolean nextRow6 = false;
			 	 boolean nextRow7 = false;
			 	 if(columnHeadersList != null){
			 		 for(ColumnHeadersVb columnHeadersVb:columnHeadersList){
			 			 if(!"T".equalsIgnoreCase(columnHeadersVb.getColType())){
			 				 if(columnHeadersVb.getLabelRowNum() == 1){
			 %>
							<th style="font-weight:bold; color:#000;" <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>
						<%
							}else if(columnHeadersVb.getLabelRowNum() == 2){ 
											if(!nextRow){nextRow = true;
						%>
								</tr><tr>
							<%
								}
							%>
							  <th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>
						<%
							}else if(columnHeadersVb.getLabelRowNum() == 3){
											if(!nextRow3){nextRow3 = true;
						%>
								</tr><tr>
							<%
								}
							%>
							  <th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>		
						<%
									}else if(columnHeadersVb.getLabelRowNum() == 4){
													if(!nextRow4){nextRow4 = true;
								%>
								</tr><tr>
							<%
								}
							%>
							  <th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>		
						<%
									}else if(columnHeadersVb.getLabelRowNum() == 5){
													if(!nextRow5){nextRow5 = true;
								%>
								</tr><tr>
							<%
								}
							%>
							  <th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>		
						<%
									}else if(columnHeadersVb.getLabelRowNum() == 6){
													if(!nextRow6){nextRow6 = true;
								%>
								</tr><tr>
							<%
								}
							%>
							  <th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>		
						<%
									}else if(columnHeadersVb.getLabelRowNum() == 7){
													if(!nextRow7){nextRow7 = true;
								%>
								</tr><tr>
							<%
								}
							%>
							  <th style="font-weight:bold; color:#000;"  <%if(columnHeadersVb.getRowSpanNum()!=0){%> rowspan="<%=columnHeadersVb.getRowSpanNum()%>" <%}%> colspan="<%=columnHeadersVb.getColSpanNum()%>"><%=columnHeadersVb.getCaption()%></th>		
						<%
									}
								%>
					 <%
					 	}
					 %>
				<%
					}
						 }
				%>
			</tr>
			</thead>
			
				<%
								responseDataMatrixList = (ArrayList<Object[][]>) reportDisplayAl.get(idx);
									
									
									multiDataArr = responseDataMatrixList.get(1);
							%>
				<%
					if(multiDataArr!=null && multiDataArr.length>0){
				%>
<%-- 					<table class="display gridDataTbl" id="VcListgridtableIDData<%=(idx+1)%>" style="color:#000 !important;"> --%>
						<tbody>
						<%
							for(int rowIndex=0; rowIndex<multiDataArr.length; rowIndex++){
						%>
							<%
								String cls="row2";
												if(rowIndex%2 ==0){
													cls="row1";
												}
							%>
							<tr class ="<%=cls%>" Style ="border:1px solid black;">
					        	<%
					        		for(int colIndex=0; colIndex<multiDataArr[rowIndex].length; colIndex++){
					        				        		VcReportGenDataDisplayVb vObjForDisplay = new VcReportGenDataDisplayVb();
					        				        		if(multiDataArr[rowIndex][colIndex]!=null){
					        				        			vObjForDisplay = (VcReportGenDataDisplayVb) multiDataArr[rowIndex][colIndex];
					        				        		}
					        	%>
<%-- 									<td id ="dataBoder" style="<%=ValidationUtil.isValid(vObjForDisplay.getStyleForData())?vObjForDisplay.getStyleForData():""%>" data-groupBy='<%=vObjForDisplay.getGroupBy()%>'  data-id='' nowrap><%=ValidationUtil.isValid(vObjForDisplay.getDataToDisplay())?vObjForDisplay.getDataToDisplay():""%></td> --%>
									<td id ="dataBoder" style="" data-groupBy=""  data-id="" nowrap><%=ValidationUtil.isValid(vObjForDisplay.getDataToDisplay())?vObjForDisplay.getDataToDisplay():""%></td>
						        <%
						        	}
						        %>
							</tr>
						<%
							}
						%>
						<tr><td colspan="<%=multiDataArr[0].length%>"></td></tr>
						</tbody>
					</table>
				<%
					}
						
						
						multiBaseArr = responseDataMatrixList.get(0);
						
						if(multiBaseArr!=null && multiBaseArr.length>0){
				%>
				<table class="display gridBaseTbl" id="VcListgridtableIDBase<%=(idx+1)%>" style="color:#000 !important;">
					<tbody>
					<%
						for(int rowIndex=0; rowIndex<multiBaseArr.length; rowIndex++){
					%>
						<%
							String cls="row2";
										if(rowIndex%2 ==0){
											cls="row1";
										}
						%>
						<tr class ="<%=cls%>" Style ="border:1px solid black;">
				        	<%
				        		for(int colIndex=0; colIndex<multiBaseArr[rowIndex].length; colIndex++){
				        			        		VcReportGenDataDisplayVb vObjForDisplay = new VcReportGenDataDisplayVb();
				        			        		if(multiBaseArr[rowIndex][colIndex]!=null){
				        			        			vObjForDisplay = (VcReportGenDataDisplayVb) multiBaseArr[rowIndex][colIndex];
				        			        		}
				        	%>
<%-- 								<td id ="dataBoder" style="<%=ValidationUtil.isValid(vObjForDisplay.getStyleForData())?vObjForDisplay.getStyleForData():""%>" data-groupBy='<%=vObjForDisplay.getGroupBy()%>'  data-id='' nowrap><%=ValidationUtil.isValid(vObjForDisplay.getDataToDisplay())?vObjForDisplay.getDataToDisplay():""%></td> --%>
								<td id ="dataBoder" style="" data-groupBy=''  data-id='' nowrap><%=ValidationUtil.isValid(vObjForDisplay.getDataToDisplay())?vObjForDisplay.getDataToDisplay():""%></td>
					        <%}%>
						</tr>
					<%}%>
					<tr><td colspan="<%=multiBaseArr[0].length%>"></td></tr>
					</tbody>
				</table>
				<%}%>
				
			<%}%>
			</div>
		<%}%>
	<%}%>
	</div>
	</div>
<%}%>	