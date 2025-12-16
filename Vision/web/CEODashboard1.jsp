<%@page import="com.vision.vb.CEODashboard1Vb"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.vb.RelationshipPortfolioVb"%>
<%@page import="com.vision.vb.AccountOfficersVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
	ArrayList<AlphaSubTabVb> dataSourceAC = null;
	ArrayList<ReportStgVb> dataTable1AC = null;
	ArrayList<ReportStgVb> dataTable2AC = null;
	String chatData1="";
	String chatData2="";
	String chatData3="";
	ExceptionCode exceptionCode = null;
	String currentYear = "";
	String currentMonth = "";
	String rowCatption="Budget";
	CEODashboard1Vb ceoDashboard1Vb = new CEODashboard1Vb();
	HttpSession httpses = request.getSession();
	String screenLoad = "Y";
	boolean loadFirstTime = true;
	if(request.getAttribute("ScreeFirstTime")!=null){
		screenLoad = (String)request.getAttribute("ScreeFirstTime");
		if("Y".equalsIgnoreCase(screenLoad)){
			loadFirstTime = true;
		}else{
			loadFirstTime = false;
		}
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			currentYear = (String) list.get(0);
			currentMonth = (String) list.get(1);
			dataSourceAC =  (ArrayList)list.get(7);
			if(loadFirstTime){
				dataTable1AC =  (ArrayList)list.get(2);
				dataTable2AC =  (ArrayList)list.get(3);
				chatData1 = (String) list.get(4);
				chatData2 = (String) list.get(5);
				chatData3 = (String) list.get(6);
				ceoDashboard1Vb.setSelectYear(currentYear);
				ceoDashboard1Vb.setSelectMonth(currentMonth);
			}		
		}		
	}
	if(request.getAttribute("ChangeYearMonthDataSource") != null){
		List list = (ArrayList)request.getAttribute("ChangeYearMonthDataSource");
		if (list != null && list.size()>0){
			dataTable1AC =  (ArrayList)list.get(0);
			dataTable2AC =  (ArrayList)list.get(1);
			chatData1 = (String) list.get(2);
			chatData2 = (String) list.get(3);
			chatData3 = (String) list.get(4);
			ceoDashboard1Vb = (CEODashboard1Vb) list.get(5);
		}		
	}
	if(!"-1".equalsIgnoreCase(ceoDashboard1Vb.getDataSource())){
		for(AlphaSubTabVb alphaSubTabvb:dataSourceAC){
			if(!"-1".equalsIgnoreCase(ceoDashboard1Vb.getDataSource()) && ceoDashboard1Vb.getDataSource().equalsIgnoreCase(alphaSubTabvb.getAlphaSubTab())){
				rowCatption = alphaSubTabvb.getDescription();
			}
		}
	}else{
		rowCatption = dataSourceAC.get(0).getDescription();
	}
	
%>
<script type="text/javascript" src="FusionCharts/FusionCharts.js"></script>
<script>
isNoOpsProfile = true;
var ajx_req1;
function fnSelectMonth(clickMonth){
	for(var month=1; month<=12; month++){
		if(month<10) month = "0"+month;
		if(month == clickMonth){
			$('#td'+month).css('background-color','#339933');
		}else{
			//$('#td'+month).css('background-color','url("")');
			$('#td'+month).css('background-color','#0099FF');
		}
	}
	document.getElementById("selectMonth").value = clickMonth;
	document.getElementById("AccountOfficer").value = "Y";
	fnSubmitForm("changeDataSourceYearMonthCEODashboard1.html","frmCEODashboard1");
}
function fnSelectCurrentYear(clickedYear){
	$('#tdYear'+clickedYear).css('background-color','#339933');
	//$('#tdYear'+(parseInt(clickedYear)-1)).css('background-color','url("")');
	$('#tdYear'+(parseInt(clickedYear)-1)).css('background-color','#0099FF');
	document.getElementById("selectYear").value = clickedYear;	

	document.getElementById("AccountOfficer").value = "Y";
	fnSubmitForm("changeDataSourceYearMonthCEODashboard1.html","frmCEODashboard1");
}
function fnSelectPreviousYear(clickedYear){
	$('#tdYear'+clickedYear).css('background-color','#339933');
	//$('#tdYear'+(parseInt(clickedYear)+1)).css('background-color','url("")');
	$('#tdYear'+(parseInt(clickedYear)+1)).css('background-color','#0099FF');

	document.getElementById("selectYear").value = clickedYear;
	document.getElementById("AccountOfficer").value = "Y";
	fnSubmitForm("changeDataSourceYearMonthCEODashboard1.html","frmCEODashboard1");
}
function changeDataSource(){
	fnSubmitForm("changeDataSourceYearMonthCEODashboard1.html","frmCEODashboard1");
}
</script>
<form  name="frmCEODashboard1" id="frmCEODashboard1">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="selectYear" name="selectYear" value="<%=ValidationUtil.isValid(ceoDashboard1Vb.getSelectYear())?ceoDashboard1Vb.getSelectYear():currentYear%>"/>
<input type="hidden" id="selectMonth" name="selectMonth" value="<%=ValidationUtil.isValid(ceoDashboard1Vb.getSelectMonth())?ceoDashboard1Vb.getSelectMonth():currentMonth%>"/>
<input type="hidden" id="AccountOfficer" name="AccountOfficer" value="N"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap  width="5%"><img src="resources/themes/images/vision.png"></td>
		<td nowrap  width="15%" style="padding-left: 10px; padding-right: 10px;"><label style="font-size: 24px; font-weight: bold; color: #8DAACB; "><message:message code="ceoDashboard"/> - 1</label></td>
		<td nowrap  width="10%" style="padding-left: 80px; padding-right: 10px;"><message:message code="dataSource"/></td>
		<td  width="35%">
	       <select class="chosen-select" style="width: 180px;" name="dataSource" id="lstDataSource" onchange="changeDataSource()">
				<%if(dataSourceAC !=null && dataSourceAC.size()>0){ for (AlphaSubTabVb alphaSubTabVb: dataSourceAC){
					if (alphaSubTabVb.getAlphaSubTab().equalsIgnoreCase(ceoDashboard1Vb.getDataSource())){%>
					<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}}%>
			</select>
		</td>
	</tr>
</table>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td width="80%">
			<div style="padding: 10px 20px; background: #dddddd; width: 95%; border-radius: 25px;">
			<table width="100%">
				<tr>
					<td id="tdYear<%=Integer.parseInt(currentYear)-1%>" onclick="fnSelectPreviousYear('<%=Integer.parseInt(currentYear)-1 %>')" height="100%" style="text-align: center; border-radius: 5px; width: 70px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;"><label><%=Integer.parseInt(currentYear)-1 %></label></td>
					<td id="tdYear<%=currentYear%>" height="100%" onclick="fnSelectCurrentYear('<%=currentYear%>')" style="text-align: center; border-radius: 5px; width: 70px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;"><label><%=currentYear %></label></td>
					<td width="70px"/>
					<td width="70px"/>
					<td id="td01" onclick="fnSelectMonth('01')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="jan"/></label>
					</td>
					<td id="td02" onclick="fnSelectMonth('02')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="feb"/></label>
					</td>
					<td id="td03" onclick="fnSelectMonth('03')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="mar"/></label>
					</td>
					<td id="td04" onclick="fnSelectMonth('04')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="apr"/></label>
					</td>
					<td id="td05" onclick="fnSelectMonth('05')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="may"/></label>
					</td>
					<td id="td06" onclick="fnSelectMonth('06')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="jun"/></label>
					</td>
					<td id="td07" onclick="fnSelectMonth('07')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="jul"/></label>
					</td>
					<td id="td08" onclick="fnSelectMonth('08')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="aug"/></label>
					</td>
					<td id="td09" onclick="fnSelectMonth('09')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="sep"/></label>
					</td>
					<td id="td10" onclick="fnSelectMonth('10')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="oct"/></label>
					</td>
					<td id="td11" onclick="fnSelectMonth('11')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="nov"/></label>
					</td>
					<td id="td12" onclick="fnSelectMonth('12')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label><message:message code="dec"/></label>
					</td>
				</tr>
			</table>
			</div>
		</td>
	</tr>
</table>
<table style="width: 100%; padding-left: 10px; padding-right: 5px; padding-bottom: 5px; padding-top: 10px;">
	<tr style="width: 100%;">
	<td style="width: 50%;">
			<table class="display" id="gridtableAccountDetails" style="width: 100%; border: 2px solid #dfe8f6 !important;">
	            <thead>
	                <tr>
					<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important;" nowrap>&nbsp;&nbsp;<message:message code="keyRatios"/></td>
			        <td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right;" nowrap><%=rowCatption %>&nbsp;&nbsp;&nbsp;&nbsp;</td>
			        <td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right;" nowrap><message:message code="actual"/>&nbsp;&nbsp;&nbsp;&nbsp;</td>
	                </tr>
	                <% for (ReportStgVb reportsStgVb : dataTable1AC){ %>
	                		<tr style="height: 30px !important;">
	                		<td>&nbsp;&nbsp;<%=reportsStgVb.getCaptionColumn1()%></td>
	                		<td style=" text-align: right;">
	                		<label style="padding-right: 15px;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1():""%></label></td>
	                		<td style=" text-align: right;">
	                		<label style="padding-right: 15px;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2():""%></label>
	                		</td>
	                	</tr>
	                <%}%>
	            </thead>
			</table>
	</td>
	<td style="width: 50%">
		<table class="display" id="gridtableTransactionActivity" style="width: 100%; border: 2px solid #dfe8f6 !important;">
	            <thead>
	                <tr>
					<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; border-bottom: 2px double white;" nowrap>&nbsp;&nbsp;<message:message code="profitabilityRatios"/></td>
			        <td colspan="4" style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap>&nbsp;&nbsp;<%=rowCatption%></td>
			        <td colspan="3" style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap>&nbsp;&nbsp;<message:message code="actual"/></td>
	                </tr>
	                <tr style="border-top: 2px double #8DAACB;">
	                	<td/>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap><message:message code="amtMn"/></td>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap></td>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right !important;" nowrap>%</td>
	                	<td style="border-top: 2px double white !important;"/>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap><message:message code="amtMn"/></td>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap></td>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right !important;" nowrap>%&nbsp;&nbsp;</td>
	                </tr>
					<%for (ReportStgVb reportsStgVb : dataTable2AC){%>
	                		<tr style="height: 30px !important;">
	                		<td>&nbsp;&nbsp;<%=reportsStgVb.getCaptionColumn1()%></td>
	                		<td style="text-align: right !important;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1():""%></td>
	                		<td <%if(ValidationUtil.isValid(reportsStgVb.getDataColumn2()) && !"-".equalsIgnoreCase(reportsStgVb.getDataColumn2()) && Float.parseFloat(reportsStgVb.getDataColumn2())<0){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2():""%>
	                		</td>
							<td <%if(ValidationUtil.isValid(reportsStgVb.getDataColumn2()) && !"-".equalsIgnoreCase(reportsStgVb.getDataColumn2()) && Float.parseFloat(reportsStgVb.getDataColumn2())<0){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			%
	                		</td>
	                		<td style="border-top: 2px double white !important; width: 10px;"/>
	                		<td style="text-align: right !important;"><label style="padding-right: 15px;">
	                			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn3())?reportsStgVb.getDataColumn3():""%>
	                			</label>
	                		</td>
	                		<td <%if(ValidationUtil.isValid(reportsStgVb.getDataColumn4()) && !"-".equalsIgnoreCase(reportsStgVb.getDataColumn4()) && Float.parseFloat(reportsStgVb.getDataColumn4())<0){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn4())?reportsStgVb.getDataColumn4():""%>
	                		</td>
	                		<td <%if(ValidationUtil.isValid(reportsStgVb.getDataColumn4()) && !"-".equalsIgnoreCase(reportsStgVb.getDataColumn4()) && Float.parseFloat(reportsStgVb.getDataColumn4())<0){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			%&nbsp;&nbsp;
	                		</td>	                		
	                	</tr>
	                <%}%>
	            </thead>
		</table>
	</td>
	</tr>
</table>
<div style="width: 100%; padding-top: 30px;">
<table style="width: 100%;">
	<tr style="width: 150px !important;">
		<td style="width: 33%; text-align:center;">
			<div id="divChar1" style="height: 150px !important; width: 95%; text-align: center; padding-left: 2px; padding-right: 2px; padding-top: 5px; padding-bottom: 2px;">
			</div>
		</td>
		<td style="width: 33%; text-align:center;">
			<div id="divChar2" style="height: 150px !important; width: 95%; text-align: center; padding-left: 2px; padding-right: 2px; padding-top: 5px; padding-bottom: 2px;">
			</div>
		</td>
		<td style="width: 33%; text-align:center;">
			<div id="divChar3" style="height: 150px !important; width: 95%; text-align: center; padding-left: 2px; padding-right: 2px; padding-top: 5px; padding-bottom: 2px;">
			</div>
		</td>
	</tr>
</table>
</div>
</form>
<script>
var selectedYear = "<%=ValidationUtil.isValid(ceoDashboard1Vb.getSelectYear())?ceoDashboard1Vb.getSelectYear():currentYear%>";
var selectedMonth = "<%=ValidationUtil.isValid(ceoDashboard1Vb.getSelectMonth())?ceoDashboard1Vb.getSelectMonth():currentMonth%>";
$('#td'+selectedMonth).css('background-color','#339933');
$('#tdYear'+selectedYear).css('background-color','#339933');
var strCharData1 = "<%=chatData1%>";
var strCharData2 = "<%=chatData2%>";
var strCharData3 = "<%=chatData3%>";
function disableKeyFields(value1){}
function loadCreatChar1(){
	FusionCharts.setCurrentRenderer('javascript');
	if( FusionCharts( "chart1" ) )  FusionCharts( "chart1" ).dispose();
	var chart1 = new FusionCharts("FusionCharts/HLinearGauge.swf", "chart1", "350px", "150px", "0","0");
	chart1.setXMLData(strCharData1);	
	chart1.render("divChar1");
}
function loadCreatChar2(){
	FusionCharts.setCurrentRenderer('javascript');
 	if ( FusionCharts( "chart2" ) )  FusionCharts( "chart2" ).dispose();
	var chart2 = new FusionCharts("FusionCharts/HLinearGauge.swf", "chart2", "350px", "150px", "0","0");
	chart2.setXMLData(strCharData2);	
	chart2.render("divChar2");
}
function loadCreatChar3(){
	FusionCharts.setCurrentRenderer('javascript');
	if( FusionCharts( "chart3" ) )  FusionCharts( "chart3" ).dispose();
	var chart3 = new FusionCharts("FusionCharts/HLinearGauge.swf", "chart3", "350px", "150px", "0","0");
	chart3.setXMLData(strCharData3);	
	chart3.render("divChar3");
}
loadCreatChar1();
loadCreatChar2();
loadCreatChar3();
hideProgressBar();

	var config = {
      '.chosen-select'           : {},
      '.chosen-select-deselect'  : {allow_single_deselect:true},
      '.chosen-select-no-single' : {disable_search_threshold:10},
      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
      '.chosen-select-width'     : {width:"95%"}
    }
    for (var selector in config) {
      $(selector).chosen(config[selector]);
    }
  </script>