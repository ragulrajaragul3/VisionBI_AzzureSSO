<%@page import="java.math.RoundingMode"%>
<%@include file="taglib_includes.jsp"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.WidgetWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<%
	/* JSP Variables Initialisation */
	int Ctr = 0;
	int RecCount = 0;
	ArrayList arrListMain = null;
	String scaling ="";
	HttpSession httpses = request.getSession();
	ReportStgVb widgetVb = null;
	ReportStgVb arrListwidgetReport = null;
	String yearMonth = (String) session
			.getAttribute("dateFmtD_MONYYYY");
	String finTotal3 = "";
	BigDecimal total3 = new BigDecimal(0);
	String finTotal4 = "";
	BigDecimal total4 = new BigDecimal(0);
	String finTotal5 = "";
	BigDecimal total5 = new BigDecimal(0);
	String finTotal6 = "";
	BigDecimal total6 = new BigDecimal(0);
	String finTotal7 = "";
	BigDecimal total7 = new BigDecimal(0);
	String finTotal8 = "";
	BigDecimal total8 = new BigDecimal(0);
	String finTotal9 = "";
	BigDecimal total9 = new BigDecimal(0);
	BigDecimal total10 = new BigDecimal(100);
	BigDecimal total1 = new BigDecimal(0);
	BigDecimal year = new BigDecimal(360);
	BigDecimal month = new BigDecimal(31);
	BigDecimal tot = new BigDecimal(0);
	BigDecimal tot1 = new BigDecimal(0);
	BigDecimal tot2 = new BigDecimal(0);
	BigDecimal tot3 = new BigDecimal(0);
	BigDecimal tot4 = new BigDecimal(1000);
	String finTotal11 = "";

	if (request.getAttribute("pageLoadValues") != null) {
		arrListMain = (ArrayList) request
				.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size() > 0) {
			RecCount = arrListMain.size();
			ReportStgVb Rvb = (ReportStgVb) arrListMain.get(RecCount-1);
			scaling =Rvb.getDdKeyFieldId();
			if(ValidationUtil.isValid(scaling) && scaling.equalsIgnoreCase("1")){
				scaling ="";
			}else if(ValidationUtil.isValid(scaling) && scaling.equalsIgnoreCase("1000")){
				scaling= "in Thousands";
			}else if(scaling!= "in Thousands"  && scaling !=""){ 
				scaling= "in Millions"; 
			}
		}
	}
	BigDecimal totalRecCount = new BigDecimal(RecCount);
%>
<%
	if (RecCount > 0) {
%>
<div class="slidingDiv" style="display: block; width: auto;">
	<div id="panel2_header" class="widget-head">
		<div>
			<a class="ui-link" title="Click to close" onclick="closeSnapShotLoansDrillDownPanel();" href="#"> 
				<i class="fa fa-times" style="margin-top: 2px; float: right; font-size: 14px; color: #B0BDC3; margin-right: 4px;"></i>
			</a>
		</div>
		<div id="widget-head-content" class="panel2_content">Snapshot of Loans & Advances</div>
	</div>
	<table width="97" style="margin: 0px auto; text-align: right; width: 97%;">
		<thead>
			<tr>
				<td align="right"
					style="color: #376091; background-color: white; border: medium none ! important; font-weight: normal ! important; width: 97%;"
					colspan="5"><%=scaling%></td>
			</tr>
		</thead>
	</table>

	<div id="dDrillDown">
		<table class="gridView" id="demoSnapShotLoansDrillDown"  style="cursor: hand !important;" width="100%; margin: auto; text-align: center;">
			<thead>
				<tr>
					<th class="ui-state-default" style="text-align: center !important; color: #FFFFFF !important;"><message:message code="visionOUC" /></th>
					<th class="ui-state-default" style="text-align: center !important; color: #FFFFFF !important;"><message:message code="volume" /></th>
					<th class="ui-state-default" style="text-align: center !important; color: #FFFFFF !important;"><message:message code="budget" /></th>
					<th class="ui-state-default" style="text-align: center !important; color: #FFFFFF !important;"><message:message	code="achieved" /></th>
					<th class="ui-state-default" style="text-align: center !important; color: #FFFFFF !important;"><message:message	code="pnl" /></th>
					<th class="ui-state-default" style="text-align: center !important; color: #FFFFFF !important;"><message:message code="budget" /></th>
					<th class="ui-state-default" style="text-align: center !important; color: #FFFFFF !important;"><message:message	code="achieved" /></th>
					<th class="ui-state-default" style="text-align: center !important; color: #FFFFFF !important;"><message:message	code="yield" /></th>
				</tr>
			</thead>
			<tbody>
			  <% NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
					for (Ctr = 0; Ctr < arrListMain.size()-1; Ctr++) {
						widgetVb = (ReportStgVb) arrListMain.get(Ctr);
						
						if (!widgetVb.getDataColumn3().contains("#")) {
							String mtd4 = widgetVb.getDataColumn3().trim();
							BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
							total3 = total3.add(catSumMtd.setScale(2));
						}
						if (!widgetVb.getDataColumn4().contains("#")) {
							String mtd4 = widgetVb.getDataColumn4().trim();
							BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
							total4 = total4.add(catSumMtd);								
						}
						if (!widgetVb.getDataColumn5().contains("#")) {
							String mtd4 = widgetVb.getDataColumn5().trim();
							BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
							finTotal5 = formatter.format(total5);
							if ("0".equalsIgnoreCase(finTotal5)) {
								finTotal5 = "0.00";
							}
						}
						if (!widgetVb.getDataColumn6().contains("#")) {
							String mtd4 = widgetVb.getDataColumn6().trim();
							BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
							total6 = total6.add(catSumMtd);
						}
						if (!widgetVb.getDataColumn8().contains("#")) {
							String mtd4 = widgetVb.getDataColumn8().trim();
							BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
							total8 = total8.add(catSumMtd);
							total8 = total8.setScale(2, RoundingMode.FLOOR);
							finTotal8 = formatter.format(total8);
							if ("0".equalsIgnoreCase(finTotal8)) {
								finTotal8 = "0.00";
							}
						}
						if (!widgetVb.getDataColumn9().contains("#")) {
							String mtd4 = widgetVb.getDataColumn9().trim();
							BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
							total9 = total9.add(catSumMtd);
							total9 = total9.setScale(2, RoundingMode.FLOOR);
							finTotal9 = formatter.format(total9);
							if ("0".equalsIgnoreCase(finTotal9)) {
								finTotal9 = "0.00";
							}
						}
						if (!widgetVb.getDataColumn7().contains("#")) {
							if (!widgetVb.getDataColumn7().contains("-")) {
								String mtd4 = widgetVb.getDataColumn7().trim();
								BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
								total7 = total7.add(catSumMtd);
							}else {
								total7 = total7.add(total1);
							}
							finTotal7 = formatter.format(total7);
							if (finTotal7.equals("0")) {
								finTotal7 = "-";
							}else if ("0".equalsIgnoreCase(finTotal7)) {
								finTotal7 = "0.00";
							}
						}
				%>
				<tr data-name="<%=widgetVb.getDataColumn1()%>"	<%if(("Total Income".equalsIgnoreCase(widgetVb.getDataColumn1()))) {%>	id="ExpAnalysis4" <%} else if ("Total Expenses".equalsIgnoreCase(widgetVb.getDataColumn1())) {%> id="ExpAnalysis9" <%} else {%> id="<%=Ctr%>" <%}%> class="<%=arrListMain.size() - 1%>">
					
					<td style="text-align: left !important;  border-left:0px !important;cursor: pointer;" <%if ((Ctr == 4) || (Ctr == 9)) {%> <%} else {%> <%}%>><%=widgetVb.getDataColumn1()%></td>
					<td <%if ((Ctr == 4) || (Ctr == 9)) {%>	style="border-right: 1px solid #99BAE3; text-align: right !important;"	<%} else {%> style="border-right:1px solid #99BAE3;text-align:right !important;" <%}%>>
						<%=widgetVb.getDataColumn3()%>
						</td>
						
					<td <%if ((Ctr == 4) || (Ctr == 9)) {%>	style="border-right: 1px solid #99BAE3; text-align: right !important;"	<%} else {%> style="border-right:1px solid #99BAE3;text-align:right !important;" <%}%>>
						<%=widgetVb.getDataColumn4()%>  
						</td>
						
					<td <%if ((Ctr == 4) || (Ctr == 9)) {%>	style="border-right: 1px solid #99BAE3; text-align: right !important;"	<%} else {%> style="border-right:1px solid #99BAE3;text-align:right !important;" <%}%>>
						<%=widgetVb.getDataColumn5()%>%
					</td>
						
					<td <%if ((Ctr == 4) || (Ctr == 9)) {%>	style="border-right: 1px solid #99BAE3; text-align: right !important;"	<%} else {%> style="border-right:1px solid #99BAE3;text-align:right !important;" <%}%>>
						<%=widgetVb.getDataColumn6()%>
						</td>
						
					<td <%if ((Ctr == 4) || (Ctr == 9)) {%>	style="border-right: 1px solid #99BAE3; text-align: right !important;"	<%} else {%> style="border-right:1px solid #99BAE3;text-align:right !important;" <%}%>>
						<%=widgetVb.getDataColumn7()%>
						</td>
						
					<td <%if ((Ctr == 4) || (Ctr == 9)) {%>	style="border-right: 1px solid #99BAE3; text-align: right !important;"	<%} else {%> style="border-right:1px solid #99BAE3;text-align:right !important;" <%}%>>
						<%=widgetVb.getDataColumn8()%>%
					</td>
					
					<td <%if ((Ctr == 4) || (Ctr == 9)) {%>	style="border-right: 1px solid #99BAE3; text-align: right !important;"	<%} else {%> style="border-right:1px solid #99BAE3;text-align:right !important;" <%}%>>
						<%=widgetVb.getDataColumn9()%>%
					</td>
				</tr>
				
				<%}
						total3 = total3.setScale(0,RoundingMode.HALF_DOWN);
						finTotal3 = formatter.format(total3);
						if ("0".equalsIgnoreCase(finTotal3)) {
							finTotal3 = "0.00";
						}						
						total4 = total4.setScale(0, RoundingMode.HALF_DOWN);
						finTotal4 = formatter.format(total4);
						if ("0".equalsIgnoreCase(finTotal4)) {
							finTotal4 = "0.00";
						}
						if (total3.compareTo(BigDecimal.ZERO) == 0 || total4.compareTo(BigDecimal.ZERO) == 0) {
							total5 = BigDecimal.ZERO;
						} else {
							total5 = total3.divide(total4, 4, RoundingMode.FLOOR);
							total5 = total5.setScale(4, RoundingMode.FLOOR);
							total5 = total5.multiply(total10);
							total5 = total5.setScale(1, RoundingMode.HALF_DOWN);
							finTotal5 = formatter.format(total5);
							if ("0".equalsIgnoreCase(finTotal5)) {
								finTotal5 = "0.00";
							}
						}
						total6 = total6.setScale(0, RoundingMode.HALF_DOWN);
						finTotal6 = formatter.format(total6);
						if ("0".equalsIgnoreCase(finTotal6)) {
							finTotal6 = "0.00";
						}
						if (total6.compareTo(BigDecimal.ZERO) == 0 || total7.compareTo(BigDecimal.ZERO) == 0) {
							total1 = BigDecimal.valueOf(100);
							total1 = total1.setScale(1, RoundingMode.FLOOR);
							finTotal11 = total1.toString();
						} else {
							total6 = total6.setScale(4, RoundingMode.HALF_DOWN);
							total7 = total7.setScale(4, RoundingMode.HALF_DOWN);
							total1 = total6.divide(total7, 4);
							total1 = total1.setScale(4);
							total1 = total1.multiply(total10);
							total1 = total1.setScale(1, RoundingMode.FLOOR);
							finTotal11 = formatter.format(total1);
							if ("0".equalsIgnoreCase(finTotal11)) {
								finTotal11 = "0.00";
							}
						}
						if (total9.compareTo(BigDecimal.ZERO) == 0	|| totalRecCount.compareTo(BigDecimal.ZERO) == 0) {
							total9 = BigDecimal.ZERO;
						} else {
							total6 = total6.setScale(2, RoundingMode.FLOOR);
							total3 = total3.setScale(2, RoundingMode.FLOOR);
							tot = total6.divide(total3, 2);
							year = year.setScale(2, RoundingMode.FLOOR);
							month = month.setScale(2, RoundingMode.FLOOR);
							tot1 = year.divide(month, 2);
							tot2 = tot.multiply(tot1);
							tot3 = tot2.multiply(total10);
							total9 = tot3.divide(tot4, 2);
							total9 = total9.setScale(1, RoundingMode.HALF_EVEN);
							finTotal9 = formatter.format(total9);
							if ("0".equalsIgnoreCase(finTotal9)) {
								finTotal9 = "0.00";
							}
						}
						if(total7.compareTo(BigDecimal.ZERO) == 0) 
						{
							finTotal7 = "-";
						}else{
							total7 = total7.setScale(0,RoundingMode.HALF_DOWN);
							finTotal7 = formatter.format(total7);
							if ("0".equalsIgnoreCase(finTotal7)) 
							{
								finTotal7 = "0.00";
							}
						}
				%>
				<tr>
					<td	style="border-left: 0px !important; text-align: left !important; font-weight: bold;"><message:message code="total" /></td>
					<td style="border-right: 1px solid #00B2A4; text-align: right !important; font-weight: bold !important; color: #000 !important;"><%=finTotal3%></td>
					<td style="border-right: 1px solid #00B2A4; text-align: right !important; font-weight: bold !important; color: #000 !important;"><%=finTotal4%></td>
					<td style="border-right: 1px solid #00B2A4; text-align: right !important; font-weight: bold !important; color: #000 !important;"><%=finTotal5%>%</td>
					<td style="border-right: 1px solid #00B2A4; text-align: right !important; font-weight: bold !important; color: #000 !important;"><%=finTotal6%></td>
					<td style="border-right: 1px solid #00B2A4; text-align: right !important; font-weight: bold !important; color: #000 !important;"><%=finTotal7%></td>
					<td style="border-right: 1px solid #00B2A4; text-align: right !important; font-weight: bold !important; color: #000 !important;"><%=finTotal11%>%</td>
					<td style="border-right: 1px solid #00B2A4; text-align: right !important; font-weight: bold !important; color: #000 !important;"><%=finTotal9%>%</td>
				</tr>
			</tbody>
		</table>

<style type="text/css">
.widget-head h3 {
	color: #000 !important;
	padding: 2px 7px;
	font-size: 16px;
	float: left;
}
#dDrillDown {
	width: 97%;
	margin: 5px auto;
}
#slidingDiv {
	vertical-align: middle;
	text-align: center;
	display: table-cell;
	text-align: center;
}
#tbcon {
	color: #FFFFFF;
	float: right;
}
#ExpAssetDrillDown4>td,#ExpAssetDrillDown9>td {
	cursor: none !important;
}
#demoSnapShotLoansDrillDown_wrapper>.dataTables_scroll>.dataTables_scrollHead {
	background-color: #CCC !important;
}
#demoSnapShotLoansDrillDown_wrapper>.dataTables_scroll>.dataTables_scrollHead>.dataTables_scrollHeadInner>table>thead>tr>th.ui-state-default,.ui-widget-content .ui-state-default,.ui-widget-header .ui-state-default{
	background-color: #376091 !important;
	background-image: none !important;
}
#demoSnapShotLoansDrillDown_wrapper>.dataTables_scroll>.dataTables_scrollHead>.dataTables_scrollHeadInner{
	background-color: #CCC !important;
}
#demoSnapShotLoansDrillDown_wrapper {
	border: 1px solid #CCC !important;
	border-right: 1px solid #CCC !important;
}
#demoSnapShotLoansDrillDown table.gridView tbody th,table.gridView tbody td {
	padding: 2px 10px !important;
}
#demoSnapShotLoansDrillDown tbody tr.even {
	background-color: #f0f0f2 !important;
}
#demoSnapShotLoansDrillDown_wrapper>.dataTables_scroll>.dataTables_scrollHead>.dataTables_scrollHeadInner{
	padding-left: 0px !important;
}
#lightcontent {
	max-width: 70% !important;
	width: 70% !important;
}
</style>
	</div>
</div>
<%}%>