<%@page import="com.vision.vb.PromptTreeVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.vb.RelationshipPortfolioVb"%>
<%@page import="com.vision.vb.AccountOfficersVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
	ArrayList<PromptTreeVb> daysAC = null;
	ArrayList<ReportStgVb> dataTable1AC = null;
	ArrayList<ReportStgVb> dataTable2AC = null;
	String chatData1="";
	String chatData2="";
	String chatData3="";
	String chatData4="";
	String rowCatption="Budget";
	ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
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
			daysAC =  (ArrayList)list.get(0);
			if(loadFirstTime){
				dataTable1AC =  (ArrayList)list.get(1);
				dataTable2AC =  (ArrayList)list.get(2);
				chatData1 = (String) list.get(3);
				chatData2 = (String) list.get(4);
				chatData3 = (String) list.get(5);
				chatData4 = (String) list.get(6);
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
			chatData4 = (String) list.get(5);
			reportsWriterVb = (ReportsWriterVb) list.get(6);
		}		
	}
%>
<script type="text/javascript" src="FusionCharts/FusionCharts.js"></script>
<script>
isNoOpsProfile = true;
function changeDataSource(){
	document.frmCEODashboard3.action="changeDataSourceYearMonthCEODashboard3.html";	
	fnSubmitForm();
}
function fnSubmitForm(){
	showProgressBar();
	document.frmCEODashboard3.method="POST";
	document.frmCEODashboard3.submit();
}

</script>
<form  name="frmCEODashboard3" id="frmCEODashboard3">
<input type="hidden" id="popup" name="popup"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap  width="5%"><img src="resources/themes/images/vision.png"></td>
		<td nowrap  width="15%" style="padding-left: 10px; padding-right: 10px;"><label style="font-size: 24px; font-weight: bold; color: #8DAACB; "><message:message code="operationalDashboard"/></label></td>
		<td nowrap  width="10%" style="padding-left: 120px; padding-right: 10px;"><message:message code="day"/></td>
		<td  width="35%">
	      <select class="chosen-select" style="width: 180px;" name="promptId1" id="lstDay" onchange="changeDataSource()">
				<%if(daysAC !=null && daysAC.size()>0){ for (PromptTreeVb promptTreeVb: daysAC){
					if (promptTreeVb.getField1().equalsIgnoreCase(reportsWriterVb.getPromptId1())){%>
					<option Selected value = "<%=promptTreeVb.getField1()%>" >  <%=promptTreeVb.getField2().trim()%></option>
				<%}else{%>
					<option value = "<%=promptTreeVb.getField1()%>" >  <%=promptTreeVb.getField2().trim()%></option>
				<%}}}%>
			</select>
		</td>
	</tr>
</table>
<table style="width: 100%; padding-left: 5px; padding-right: 5px; padding-bottom: 5px; padding-top: 50px;">
	<tr style="width: 100%;">
	<td style="width: 65%;">
			<table class="display" id="table1" style="width: 100%; border: 2px solid #dfe8f6 !important;">
	            <thead>
	                <tr>
					<td width="20%" style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important;" nowrap>&nbsp;&nbsp;<message:message code="channelGrowth"/></td>
					<td width="20%" style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right; " nowrap><message:message code="noofCustomers"/></td>
			        <td width="20%" style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right; " nowrap><message:message code="growthOfCustomers"/></td>
			        <td width="20%" style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center; " nowrap><message:message code="noofTransactions"/></td>
			        <td width="20%" style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right; padding-right: 5px;" nowrap><message:message code="growthOfTransactions"/></td>
	                </tr>
	                <% for (ReportStgVb reportsStgVb : dataTable1AC){ 
	                	boolean negVal1 = false;
	                	boolean negVal2 = false;
	                	if(ValidationUtil.isValid(reportsStgVb.getDataColumn1()) && reportsStgVb.getDataColumn1().indexOf('-')>=0){
	                		negVal1 = true;
	                	}
	                	if(ValidationUtil.isValid(reportsStgVb.getDataColumn2()) && reportsStgVb.getDataColumn2().indexOf('-')>=0){
	                		negVal2 = true;
	                	}
	                	%>
	                	<tr style="height: 30px !important;">
	                		<td>&nbsp;&nbsp;<%=reportsStgVb.getCaptionColumn1()%></td>
	                		<td style="text-align: right"><%=reportsStgVb.getDataColumn3()%>&nbsp;&nbsp;&nbsp;&nbsp;</td>
	                		<td <%if(negVal1){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			<label style="padding-right: 15px;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1()+" %":""%></label></td>
	                		<td  style="padding-right:20px; text-align: right"><%=reportsStgVb.getDataColumn4()%>&nbsp;&nbsp;&nbsp;&nbsp;</td>
	                		<td <%if(negVal2){%> style="color: #E00000 !important; text-align: right !important; padding-right: 5px;" <%}else{%> style="color: #678000 !important; text-align: right !important; padding-right: 5px;" <%}%> >
	                			<label style="padding-right: 15px; padding-left: 15px;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2()+" %":""%></label>
	                		</td>
	                	</tr>
	                <%}%>
	            </thead>
			</table>
	</td>
	<td style="width: 35%;">
		<table class="display" id="table2" style="width: 100%; height:100%; border: 2px solid #dfe8f6 !important;">
	            <thead>
	                <tr>
						<td style="width: 100%; height:30px; font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; text-align: left !important;" nowrap>
							<label style="padding-left: 10px;"><message:message code="ELITEHNIAfflientCustomers"/></label>
						</td>
			        </tr>
			        <tr>
						<td style="width: 100%; height:10px; font-size: 18px !important; font-weight: bold !important; color: #1f497d !important; text-align: center !important; vertical-align: bottom;" nowrap>
							<label><message:message code="accounts"/></label>
						</td>
			        </tr>
			        <tr>
						<td style="width: 100%; height: 10px; font-size: 16px; text-align: center; vertical-align: top; padding-top: 5px;" nowrap>
							<label><%=(ValidationUtil.isValid(dataTable2AC.get(0).getDataColumn1())?dataTable2AC.get(0).getDataColumn1():"") %></label>
						</td>
			        </tr>
			        <tr>
						<td style="width: 100%; height:10px; font-size: 18px !important; font-weight: bold !important; color: #1f497d !important; text-align: center !important; vertical-align: bottom;" nowrap>
							<label><message:message code="balances"/></label>
						</td>
			        </tr>
			        <tr>
						<td style="width: 100%; height: 10px; font-size: 16px; text-align: center; vertical-align: top; padding-top: 10px;" nowrap>
							<label><%=(ValidationUtil.isValid(dataTable2AC.get(0).getDataColumn2())?dataTable2AC.get(0).getDataColumn2():"") %></label>
						</td>
			        </tr>
			        <tr height="20px;">
			        <td></td>
			        </tr>
	            </thead>
		</table>
	</td>
	</tr>
</table>
<div style="width: 98%; padding-top: 150px; text-align: center; vertical-align: middle; padding-left: 12px;">
	<table class="display" style="width: 100%; border: 2px solid #dfe8f6 !important; padding-left: 5px !important;">
	<thead>
		<tr style="width: 100%;">
			<td  colspan="4" style="width: 100%; font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: left !important;" nowrap>
				<label style="text-align: left; padding-left: 10px;"><message:message code="incomeGrowth"/></label>
			</td>
		</tr>
		<tr style="width: 100%;" height="30px;">
			<td width="25%" style="padding-left: 5px;">
				<div style="background-color: #94A2A8; font-size: 14px !important; font-weight: bold !important; color: white; height: 100%; width: 95%; text-align: center !important; padding: 5px;">
					<label style="padding: 5px;"><message:message code="ATM"/></label>
				</div></td>
			<td width="25%">
				<div style="background-color: #94A2A8; font-size: 14px !important; font-weight: bold !important; color: white; height: 100%; width: 95%; text-align: center !important; padding: 5px;">
					<label><message:message code="CIB"/></label>
				</div></td>
			<td width="25%" >
				<div style="background-color: #94A2A8; font-size: 14px !important; font-weight: bold !important; color: white; height: 100%; width: 95%; text-align: center !important; padding: 5px;">
					<label><message:message code="MBL"/></label>
				</div></td>
			<td width="25%" >
				<div style="background-color: #94A2A8; font-size: 14px !important; font-weight: bold !important; color: white; height: 100%; width: 95%; text-align: center !important; padding: 5px;">
				<label><message:message code="RIB"/></label>
				</div></td>
		</tr>
		<tr style="width: 100%;">
			<td width="25%">
				<div id="divChar1" style="height: 120px !important; width: 95%; text-align: center; padding-left: 2px; padding-right: 2px; padding-top: 5px; padding-bottom: 2px;">
				</div>
			</td>
			<td width="25%">
				<div id="divChar2" style="height: 120px !important; width: 95%; text-align: center; padding-left: 2px; padding-right: 2px; padding-top: 5px; padding-bottom: 2px;">
				</div>
			</td>
			<td width="25%">
				<div id="divChar3" style="height: 120px !important; width: 95%; text-align: center; padding-left: 2px; padding-right: 2px; padding-top: 5px; padding-bottom: 2px;">
				</div>
			</td>
			<td width="25%">
				<div id="divChar4" style="height: 120px !important; width: 95%; text-align: center; padding-left: 2px; padding-right: 2px; padding-top: 5px; padding-bottom: 2px;">
				</div>
			</td>
		</tr>
		</thead>
	</table>
</div>
</form>
<script>
var count1 = "<%=(dataTable1AC.size()<=dataTable2AC.size()?dataTable2AC.size():dataTable1AC.size())%>";
$('#table1').css('height',((parseInt(count1)+1)*30)+"px");
$('#table2').css('height',((parseInt(count1)+1)*30)+3+"px");

var strCharData1 = "<%=chatData1%>";
var strCharData2 = "<%=chatData2%>";
var strCharData3 = "<%=chatData3%>";
var strCharData4 = "<%=chatData4%>";
function loadCreatChar1(){
	FusionCharts.setCurrentRenderer('javascript');
	var chart1 = new FusionCharts("FusionCharts/HLinearGauge.swf", "chart1", "100%", "100%", "0","0");
	chart1.setXMLData(strCharData1);	
	chart1.render("divChar1");
}
function loadCreatChar2(){
	FusionCharts.setCurrentRenderer('javascript');
	var chart2 = new FusionCharts("FusionCharts/HLinearGauge.swf", "chart2", "100%", "100%", "0","0");
	chart2.setXMLData(strCharData2);	
	chart2.render("divChar2");
}
function loadCreatChar3(){
	FusionCharts.setCurrentRenderer('javascript');
	var chart3 = new FusionCharts("FusionCharts/HLinearGauge.swf", "chart3", "100%", "100%", "0","0");
	chart3.setXMLData(strCharData3);	
	chart3.render("divChar3");
}
function loadCreatChar4(){
	FusionCharts.setCurrentRenderer('javascript');
	var chart4 = new FusionCharts("FusionCharts/HLinearGauge.swf", "chart4", "100%", "100%", "0","0");
	chart4.setXMLData(strCharData4);	
	chart4.render("divChar4");
}
loadCreatChar1();
loadCreatChar2();
loadCreatChar3();
loadCreatChar4();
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