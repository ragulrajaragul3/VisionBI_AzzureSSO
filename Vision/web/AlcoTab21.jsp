		<div  class="divDivide"></div>
		<div  id="hideDive21" style="padding-top: 20px;">
			<table class="display" id="gridtableID21_1" style="width: 50%">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab21_1HeadersList !=null && tab21_1HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab21_1HeadersList){
						if(headersVb.getLabelRowNum() == 1){%>
							<th class="ui-state-defaultNew" style="font-weight:bold;" rowspan="<%=(headersVb.getRowspan()!=0 ? headersVb.getRowspan() : "")%>" colspan="<%=(headersVb.getColspan()!=0 ? headersVb.getColspan() : "")%>"><%=headersVb.getCaption()%></th>
						<%}else if(headersVb.getLabelRowNum() == 2){
							if(!nextRow){nextRow = true;%>
								</tr><tr>
							<%}%>
							  <th class="ui-state-defaultNew" style="font-weight:bold;" rowspan="<%=(headersVb.getRowspan()!=0 ? headersVb.getRowspan() : "")%>" colspan="<%=(headersVb.getColspan()!=0 ? headersVb.getColspan() : "")%>"><%=headersVb.getCaption()%></th>
						<%}%>
						<% idx++; 
						prevRowNum = headersVb.getLabelRowNum();%>
					<%colIndex++;}%>
					</tr>
					<%}else{ %>
					<%} %>
				</thead>
				<tbody>
					<% ctr2 = 0;
						if (tab21_1DataList != null && tab21_1DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab21_1DataList){
							if(!ValidationUtil.isValid(stgVb.getBoldFlag()))
								stgVb.setBoldFlag("0");
							boolean fontWeight = "S".equalsIgnoreCase(stgVb.getFormatType()) || "G".equalsIgnoreCase(stgVb.getFormatType());
							boolean rowHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 9 || Integer.parseInt(stgVb.getBoldFlag()) == 2
									|| "G".equalsIgnoreCase(stgVb.getFormatType()) || "S".equalsIgnoreCase(stgVb.getFormatType()));
							boolean columnHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 1 || Integer.parseInt(stgVb.getBoldFlag()) > 9);
							String extraCss = "border-right: 5px solid #DFE8F6 !important;";
						%>
						<tr <% if(rowHighlight){ %>style="font-weight: bold;" <%} %> <%if(ctr2%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
						<% 
						for(int loopCount =0; loopCount < header21_1Count; loopCount++){
						int index = 0;
						if(loopCount < 1){
						index = (loopCount+1);
						String captionColumn = ExcelExportUtil.findValue(stgVb, ExcelExportUtil.CAP_COL, index);
						%>
							<td class="textFontText" style="border-right: 5px solid #DFE8F6 !important; white-space:nowrap;text-align: left;<%=fontWeight?"font-weight:bold":""%>" class="whiteSpace"><%=captionColumn%></td>
						<%}else{
							//index = ((loopCount+1) - 1);
							index = ((loopCount+1) - 1);
							//boolean border = (index==5 || index==10);
							boolean border = false;
							String value = ExcelExportUtil.findValue(stgVb, ExcelExportUtil.DATA_COL, index);
							boolean isNagative = false;
							/* if(ValidationUtil.isValid(value) && value.indexOf("%")<0){
								String value1 = value.replaceAll(",", "");
								if("negative".equalsIgnoreCase(checkSignforNegative(Double.parseDouble(value1))))
									isNagative = true;
							} */
						%>
						<td class="textFont" style="white-space:nowrap;text-align: right;
						<%=fontWeight?"font-weight:bold":""%>;
						<%=isNagative?"color:red":""%>;<%=border?extraCss:""%>" class="whiteSpace"><%=value%></td>
						<%
						}}%></tr>						
					<%
					ctr2++;}
						}
					%>
				</tbody>
			</table>
		</div>
 		<div  class="divDivide"></div>
 		<div id="chartDiv21" style="width: 100%;margin: 5px; float: left;">
			<div  id="tab21ChartContainer" style="height: 400px; width: 500px;" data-chart1="<%=tab21BarLineChart.toString()%>"></div>
		</div>
<script>
function chart21(){
	FusionCharts.setCurrentRenderer('javascript');
  if  ( FusionCharts( "chart21" ) )  FusionCharts( "chart21" ).dispose();
	var chart21 = new FusionCharts("FusionCharts/MSColumnLine3D.swf", 'chart21', "100%", "100%", "0", "1");
	var data=$('#tab21ChartContainer').attr('data-chart1');
	chart21.setXMLData(data);
	chart21.render("tab21ChartContainer");
}
chart21();
</script>			