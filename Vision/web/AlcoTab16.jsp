			<div  class="divDivide"></div>
			<table class="display" id="gridtableID16_1">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab16_1HeadersList !=null && tab16_1HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab16_1HeadersList){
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
						if (tab16_1DataList != null && tab16_1DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab16_1DataList){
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
						for(int loopCount =0; loopCount < header16_1Count; loopCount++){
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
							if(ValidationUtil.isValid(value) && value.indexOf("%")<0){
								String value1 = value.replaceAll(",", "");
								if("negative".equalsIgnoreCase(checkSignforNegative(Double.parseDouble(value1))))
									isNagative = true;
							}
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
			<table class="display" id="gridtableID16_2">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab16_2HeadersList !=null && tab16_2HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab16_2HeadersList){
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
						if (tab16_2DataList != null && tab16_2DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab16_2DataList){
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
						for(int loopCount =0; loopCount < header16_2Count; loopCount++){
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
							if(ValidationUtil.isValid(value) && value.indexOf("%")<0){
								String value1 = value.replaceAll(",", "");
								if("negative".equalsIgnoreCase(checkSignforNegative(Double.parseDouble(value1))))
									isNagative = true;
							}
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
			<table class="display" id="gridtableID16_3">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab16_3HeadersList !=null && tab16_3HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab16_3HeadersList){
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
						if (tab16_3DataList != null && tab16_3DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab16_3DataList){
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
						for(int loopCount =0; loopCount < header16_3Count; loopCount++){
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
							if(ValidationUtil.isValid(value) && value.indexOf("%")<0){
								String value1 = value.replaceAll(",", "");
								if("negative".equalsIgnoreCase(checkSignforNegative(Double.parseDouble(value1))))
									isNagative = true;
							}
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
		<table class="display" id="gridtableID16_4">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab16_4HeadersList !=null && tab16_4HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab16_4HeadersList){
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
						if (tab16_4DataList != null && tab16_4DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab16_4DataList){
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
						for(int loopCount =0; loopCount < header16_4Count; loopCount++){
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
							if(ValidationUtil.isValid(value) && value.indexOf("%")<0){
								String value1 = value.replaceAll(",", "");
								if("negative".equalsIgnoreCase(checkSignforNegative(Double.parseDouble(value1))))
									isNagative = true;
							}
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
		<table class="display" id="gridtableID16_5">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab16_5HeadersList !=null && tab16_5HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab16_5HeadersList){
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
						if (tab16_5DataList != null && tab16_5DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab16_5DataList){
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
						for(int loopCount =0; loopCount < header16_5Count; loopCount++){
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
							if(ValidationUtil.isValid(value) && value.indexOf("%")<0){
								String value1 = value.replaceAll(",", "");
								if("negative".equalsIgnoreCase(checkSignforNegative(Double.parseDouble(value1))))
									isNagative = true;
							}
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
		<table class="display" id="gridtableID16_6">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab16_6HeadersList !=null && tab16_6HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab16_6HeadersList){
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
						if (tab16_6DataList != null && tab16_6DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab16_6DataList){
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
						for(int loopCount =0; loopCount < header16_6Count; loopCount++){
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
							if(ValidationUtil.isValid(value) && value.indexOf("%")<0){
								String value1 = value.replaceAll(",", "");
								if("negative".equalsIgnoreCase(checkSignforNegative(Double.parseDouble(value1))))
									isNagative = true;
							}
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
		<table class="display" id="gridtableID16_7">
				<thead>
				<tr>
				<%
				nextRow = false;
				idx = 0;
				prevRowNum =0;
				if(tab16_7HeadersList !=null && tab16_7HeadersList.size() >0){
						int colIndex = 0;
						for(ColumnHeadersVb headersVb : tab16_7HeadersList){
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
						if (tab16_7DataList != null && tab16_7DataList.size() > 0) {
						int dataColumnCount = 1;
						for(ReportStgVb stgVb : tab16_7DataList){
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
						for(int loopCount =0; loopCount < header16_7Count; loopCount++){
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
							if(ValidationUtil.isValid(value) && value.indexOf("%")<0){
								String value1 = value.replaceAll(",", "");
								if("negative".equalsIgnoreCase(checkSignforNegative(Double.parseDouble(value1))))
									isNagative = true;
							}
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
		<div  id="tab16ChartContainer" style="height: 450px; width: 800px;" data-chart1="<%=top5LineChart.toString()%>">
		</div>			
<script>
function chart16(){
	FusionCharts.setCurrentRenderer('javascript');
  if  ( FusionCharts( "chart16" ) )  FusionCharts( "chart16" ).dispose();
	var chart = new FusionCharts("FusionCharts/MSLine.swf", 'chart16', "100%", "100%", "0", "1");
	var data=$('#tab16ChartContainer').attr('data-chart1');
	chart.setXMLData(data);
	chart.render("tab16ChartContainer");
}
chart16();
</script>