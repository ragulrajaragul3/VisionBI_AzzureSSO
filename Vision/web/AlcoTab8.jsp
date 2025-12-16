<table class="display" id="gridtableID8" style="width: 97%;margin: 15px; font-family: Arial !important !important">
			<tbody>
				<% ctr2 = 0;
					if (notesDataList.size() > 0) {
					for(ReportStgVb stgVb : notesDataList){
						boolean fontWeight = "S".equalsIgnoreCase(stgVb.getFormatType()) || "G".equalsIgnoreCase(stgVb.getFormatType())  || "T".equalsIgnoreCase(stgVb.getFormatType());
					%>
					<tr>
						<td class="textFontText" style="white-space:pre; <%=fontWeight?"font-weight:bold":""%>;"><%=stgVb.getDataColumn1()%></td>
					</tr>
					<tr>
						<td style="height: 5px; white-space: pre-line;"></td>
					</tr>
				<%
				ctr2++;}
					}
				%>
			</tbody>
		</table>