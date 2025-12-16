		<div  id='divTaab1'>
			<div  class="divDivide"></div>
			<table class="display" id="gridtableID1_1">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab1_1HeadersList !=null && tab1_1HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab1_1HeadersList){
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
						if (tab1_1DataList != null && tab1_1DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab1_1DataList){
							if(!ValidationUtil.isValid(stgVb.getBoldFlag()))
								stgVb.setBoldFlag("0");
							boolean fontWeight = "S".equalsIgnoreCase(stgVb.getFormatType()) || "G".equalsIgnoreCase(stgVb.getFormatType());
							boolean rowHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 9 || Integer.parseInt(stgVb.getBoldFlag()) == 2
									|| "G".equalsIgnoreCase(stgVb.getFormatType()) || "S".equalsIgnoreCase(stgVb.getFormatType()));
							boolean columnHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 1 || Integer.parseInt(stgVb.getBoldFlag()) > 9);
							String extraCss = "border-right: 5px solid #DFE8F6 !important;";
						%>
						<tr <% if(rowHighlight){ %>style="font-weight: bold;" <%} %> >
						<% 
						for(int loopCount =0; loopCount < header1_1Count; loopCount++){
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
			<div  class="divDivide"></div>
<%-- 			<table class="display" id="gridtableID1_2">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab1_2HeadersList !=null && tab1_2HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab1_2HeadersList){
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
						if (tab1_2DataList != null && tab1_2DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab1_2DataList){
							if(!ValidationUtil.isValid(stgVb.getBoldFlag()))
								stgVb.setBoldFlag("0");
							boolean fontWeight = "S".equalsIgnoreCase(stgVb.getFormatType()) || "G".equalsIgnoreCase(stgVb.getFormatType());
							boolean rowHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 9 || Integer.parseInt(stgVb.getBoldFlag()) == 2
									|| "G".equalsIgnoreCase(stgVb.getFormatType()) || "S".equalsIgnoreCase(stgVb.getFormatType()));
							boolean columnHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 1 || Integer.parseInt(stgVb.getBoldFlag()) > 9);
							String extraCss = "border-right: 5px solid #DFE8F6 !important;";
						%>
						<tr <% if(rowHighlight){ %>style="font-weight: bold;" <%} %> >
						<% 
						for(int loopCount =0; loopCount < header1_2Count; loopCount++){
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
			</table> --%>
			<div  class="divDivide"></div>
			<table class="display" id="gridtableID1_3">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab1_3HeadersList !=null && tab1_3HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab1_3HeadersList){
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
						if (tab1_3DataList != null && tab1_3DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab1_3DataList){
							if(!ValidationUtil.isValid(stgVb.getBoldFlag()))
								stgVb.setBoldFlag("0");
							boolean fontWeight = "S".equalsIgnoreCase(stgVb.getFormatType()) || "G".equalsIgnoreCase(stgVb.getFormatType());
							boolean rowHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 9 || Integer.parseInt(stgVb.getBoldFlag()) == 2
									|| "G".equalsIgnoreCase(stgVb.getFormatType()) || "S".equalsIgnoreCase(stgVb.getFormatType()));
							boolean columnHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 1 || Integer.parseInt(stgVb.getBoldFlag()) > 9);
							String extraCss = "border-right: 5px solid #DFE8F6 !important;";
						%>
						<tr <% if(rowHighlight){ %>style="font-weight: bold;" <%} %> >
						<% 
						for(int loopCount =0; loopCount < header1_3Count; loopCount++){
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
			<div  class="divDivide"></div>
		<table class="display" id="gridtableID1_4">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab1_4HeadersList !=null && tab1_4HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab1_4HeadersList){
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
						if (tab1_4DataList != null && tab1_4DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab1_4DataList){
							if(!ValidationUtil.isValid(stgVb.getBoldFlag()))
								stgVb.setBoldFlag("0");
							boolean fontWeight = "S".equalsIgnoreCase(stgVb.getFormatType()) || "G".equalsIgnoreCase(stgVb.getFormatType());
							boolean rowHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 9 || Integer.parseInt(stgVb.getBoldFlag()) == 2
									|| "G".equalsIgnoreCase(stgVb.getFormatType()) || "S".equalsIgnoreCase(stgVb.getFormatType()));
							boolean columnHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 1 || Integer.parseInt(stgVb.getBoldFlag()) > 9);
							String extraCss = "border-right: 5px solid #DFE8F6 !important;";
						%>
						<tr <% if(rowHighlight){ %>style="font-weight: bold;" <%} %> >
						<% 
						for(int loopCount =0; loopCount < header1_4Count; loopCount++){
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
			<div  class="divDivide"></div>
			<table class="display" id="gridtableID1_5">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab1_5HeadersList !=null && tab1_5HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab1_5HeadersList){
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
						if (tab1_5DataList != null && tab1_5DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab1_5DataList){
							if(!ValidationUtil.isValid(stgVb.getBoldFlag()))
								stgVb.setBoldFlag("0");
							boolean fontWeight = "S".equalsIgnoreCase(stgVb.getFormatType()) || "G".equalsIgnoreCase(stgVb.getFormatType());
							boolean rowHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 9 || Integer.parseInt(stgVb.getBoldFlag()) == 2
									|| "G".equalsIgnoreCase(stgVb.getFormatType()) || "S".equalsIgnoreCase(stgVb.getFormatType()));
							boolean columnHighlight = (Integer.parseInt(stgVb.getBoldFlag()) == 1 || Integer.parseInt(stgVb.getBoldFlag()) > 9);
							String extraCss = "border-right: 5px solid #DFE8F6 !important;";
						%>
						<tr <% if(rowHighlight){ %>style="font-weight: bold;" <%} %> >
						<% 
						for(int loopCount =0; loopCount < header1_5Count; loopCount++){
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
		<div class="divDivide"></div>
		<div id="chart1Div" style="width: 100%;margin: 5px; float: left;">
			<div  id="tab1ChartContainer" style="height: 300px; width: 800px;" data-chart1="<%=strTab1Chat1XML.toString()%>"></div>
		</div>
		<div id="chart3Div" style="display: none">
		<div id="divChar2" style="width: 48%; float: left;">
	 		<div  id="summaryChartContainer31" style="height: 400px; width: 600px;" data-chart1="<%=strTab3Chat1XML.toString()%>">
			</div>
		</div>
		<div id="divChar3" style="width: 48%; float: left;">
	 		<div  id="summaryChartContainer32" style="height: 400px; width: 600px;" data-chart1="<%=strTab3Chat2XML.toString()%>">
			</div>
		</div>
		</div>
<script>
function chartTab1(){
	FusionCharts.setCurrentRenderer('javascript');
  if  ( FusionCharts( "chartTab1" ) )  FusionCharts( "chartTab1" ).dispose();
	var chart = new FusionCharts("FusionCharts/MSLine.swf", 'chartTab1', "100%", "100%", "0", "1");
	var data=$('#tab1ChartContainer').attr('data-chart1');
	chart.setXMLData(data);
	chart.render("tab1ChartContainer");
}
chartTab1();
function chart31(){
	FusionCharts.setCurrentRenderer('javascript');
	 if  ( FusionCharts( "chart31" ) )  FusionCharts( "chart31" ).dispose();
	var chart31 = new FusionCharts("FusionCharts/MSColumn3D.swf", 'chart31', "100%", "100%", "0", "1");
	var data=$('#summaryChartContainer31').attr('data-chart1');
	chart31.setXMLData(data);
	chart31.render("summaryChartContainer31");
}
chart31();
function chart32(){
	FusionCharts.setCurrentRenderer('javascript');
	 if  ( FusionCharts( "chart32" ) )  FusionCharts( "chart32" ).dispose();
	var chart32 = new FusionCharts("FusionCharts/MSColumn3D.swf", 'chart32', "100%", "100%", "0", "1");
	var data=$('#summaryChartContainer32').attr('data-chart1');
	chart32.setXMLData(data);
	chart32.render("summaryChartContainer32");
}
chart32();
</script>		