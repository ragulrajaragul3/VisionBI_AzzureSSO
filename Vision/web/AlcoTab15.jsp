			<div  class="divDivide"></div>
			<table class="display" id="gridtableID15_1">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab15_1HeadersList !=null && tab15_1HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab15_1HeadersList){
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
						if (tab15_1DataList != null && tab15_1DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab15_1DataList){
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
						for(int loopCount =0; loopCount < header15_1Count; loopCount++){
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
			<table class="display" id="gridtableID15_2">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab15_2HeadersList !=null && tab15_2HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab15_2HeadersList){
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
						if (tab15_2DataList != null && tab15_2DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab15_2DataList){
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
						for(int loopCount =0; loopCount < header15_2Count; loopCount++){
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
			<table class="display" id="gridtableID15_3">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab15_3HeadersList !=null && tab15_3HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab15_3HeadersList){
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
						if (tab15_3DataList != null && tab15_3DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab15_3DataList){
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
						for(int loopCount =0; loopCount < header15_3Count; loopCount++){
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
		<table class="display" id="gridtableID15_4">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab15_4HeadersList !=null && tab15_4HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab15_4HeadersList){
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
						if (tab15_4DataList != null && tab15_4DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab15_4DataList){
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
						for(int loopCount =0; loopCount < header15_4Count; loopCount++){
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
