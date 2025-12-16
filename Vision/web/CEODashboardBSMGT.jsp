<%@page import="com.vision.vb.PromptIdsVb"%>
<%@page import="com.vision.vb.PromptTreeVb"%>
<%@page import="com.vision.vb.RelationshipPortfolioVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.vb.ReportStgVb"%>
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
	ArrayList<AlphaSubTabVb> yearMonthAC = null;
	String currentYearMonth = "";
	ArrayList yearsAC = new ArrayList();
	ArrayList monthsAC = new ArrayList();
	ArrayList defaultLegalVehicles = new ArrayList();
  	String actionType = "Clear";
  	ReportStgVb vObjMain = new ReportStgVb(); 
	HttpSession httpses = request.getSession();
	String screenLoad = "Y";
	ArrayList toMonthsAC = new ArrayList();
	ArrayList fromMonthsAC = new ArrayList();
	ArrayList monthsSourceAC = new ArrayList();
	ExceptionCode exceptionCode = null;
	List ItemDGDataProviderAC = null;
	String legalVehicleLabel = "";
	String legalVehicleData = "";
	int Ctr1 = 0;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	String chartData = "";
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if(list !=null && list.size() > 0){
			yearMonthAC = (ArrayList)list.get(0);
			currentYearMonth = (String)list.get(1);
			yearsAC = (ArrayList)list.get(2);
			monthsAC = (ArrayList)list.get(3);
			defaultLegalVehicles = (ArrayList)list.get(4);
			
			AlphaSubTabVb alphaSubTabVb1 = new AlphaSubTabVb();
			alphaSubTabVb1.setDescription("YTM");
			alphaSubTabVb1.setAlphaSubTab("YTM"); 
			yearMonthAC.add(alphaSubTabVb1);
			
			exceptionCode = (ExceptionCode)list.get(5);
			ItemDGDataProviderAC = (List)exceptionCode.getResponse();
			fromMonthsAC =  monthsAC;
			toMonthsAC = monthsAC;
			AlphaSubTabVb alphaSubLegalVehicle = (AlphaSubTabVb)defaultLegalVehicles.get(0);
			legalVehicleLabel = alphaSubLegalVehicle.getDescription();
			//lblLegalVehicle.label = (defaultLegalVehicles.getItemAt(0) as AlphaSubTabVb).description;
			//lblLegalVehicle.data = (defaultLegalVehicles.getItemAt(0) as AlphaSubTabVb).alphaSubTab;
			//chartDataAC = ((exceptionCode.request as ArrayCollection)[0] as ArrayCollection)
			//chartColumnHeadersAC = ((exceptionCode.request as ArrayCollection)[1] as ArrayCollection)
			//cmbMonthFrom.selectedIndex = 1;
			//cmbYearFrom.selectedIndex = 0;
			//cmbMonthTo.selectedIndex = parseInt(currentYearMonth.substr(4,2));
		}
	}
	if(session.getAttribute("getReportChartDataResultHandler") != null){
		chartData = (String)session.getAttribute("getReportChartDataResultHandler");
	}
%>
<script type="text/javascript" src="FusionCharts/FusionCharts.js"></script>
<script>
isNoOpsProfile = true;
var ajx_req1;

function createChartData(rowId,colId){
	var queryString='';
	queryString=queryString+'columnIndex='+colId;
	queryString=queryString+'&rowIndex='+rowId;
 	
     if(ajx_req1){
 	  	ajx_req1.abort();
    }
 	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'createChartProfitability.html?'+queryString,
 		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		beforeSend: function (){
         	showProgressBar();
      	},complete: function (){
		    hideProgressBar();
     	},
 		success: function(output) {
 			if(output!="" && output!="0"){
			 	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#center').html();
			 	 $('#center').html('');
			 	 $('#center').html(out1);
			}
			if(stringHasValue($('#txtChartData').val()))
				createMSLineChart();
 	 	}
 	});
}
/* function disableChart(){
	document.getElementById("gridtableID").style.display = "block";
	document.getElementById("chartDiv").style.display = "none";
} */
$(document).ready(function(){
	 var cenH=$('#center').parent().height();
	 var tabH=160;
	 var mvH=50;
	 var pagH=50;
     	var dataH=cenH - (tabH + mvH);

    <% if(!"Clear".equalsIgnoreCase(actionType)){%>
    	var dataH=(cenH-100);
	<%}else{%>
		var dataH=cenH-100;
	<%}%>
	 table=$('.display').dataTable( {
	  "scrollY":"500px",
	  "scrollCollapse": true,
	  "paging": false,
	  "searching": false,
	  "info": false,
	  "ordering": false,
	  "destroy": false,
	  "bAutoWidth": false,
	        "columns": [
	        		  { width: "15%" },
	                  { width: "12%" },
	                  { width: "12%" },
	                  { width: "8%" },
	                  { width: "15%" },
	                  { width: "10%" },
	                  { width: "12%" },
	                  { width: "12%" },
	                  { width: "10%" }
	              ]
	      });

		  $(window).resize( function () {
		   table.fnAdjustColumnSizing(false);
		   var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
		  });
});

</script>
<style>
.row2{
	font-size: 15px;
}
.row1{
	font-size: 15px;
}
#t{
	padding-top: 1.5%;
	padding-bottom: 1.5%;
}
</style>
<form  action="post" name="frmCEODashBoardProfit" id="frmCEODashBoardProfit">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="txtChartData" value="<%=chartData%>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap  width="10%"><img src="resources/themes/images/vision.png"></td>
		<td nowrap  width="10%" style="padding-left: 10px; padding-right: 10px;"><label style="font-size: 24px; font-weight: bold; color: #8DAACB; ">CEO's Dashboard - Profitability</label></td>
	</tr>
	<tr>	
		<td nowrap id="tdID" style="font-size: 15px"><message:message code="legalVehicle" /></td>
		 <td id="tdID" colspan="2" style="font-size: 15px">
			<input type="text" style="width: 250px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=legalVehicleLabel%>" id="lblLegalVehicle" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLegalVehicle" class="magimg"/>

		</td>
		<td id="tdID" nowrap style="font-size: 15px"><message:message code="yearMonth" /></td>
		<td id="tdID" style="font-size: 15px">
	       <select class='chosen-select' name="yearMonth" id="lstYearMonth" style="width:258px;font-size: 15px">
	       <option name="yearMonth" value="-1"><message:message code="select" /></option>
		       <% for (Ctr1 = 0; Ctr1 < yearMonthAC.size(); Ctr1++){
					vObjAlphaTab = (AlphaSubTabVb) yearMonthAC.get(Ctr1);
					%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}%>	
			</select>
		</td>
	</tr>
	<tr>	
		<td id="tdID" nowrap style="font-size: 15px"><message:message code="fromDate" /></td>
		<td  id="tdID" style="font-size: 15px">
	       <select disabled="disabled" class='chosen-select' name="fromDate" id="cmbMonthFrom" style="width:258px;font-size: 15px">
		       <option name="fromDate" value="-1"><message:message code="select" /></option>
		       <% for (Ctr1 = 0; Ctr1 < fromMonthsAC.size(); Ctr1++){
					vObjAlphaTab = (AlphaSubTabVb) fromMonthsAC.get(Ctr1);
					%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}%>	
			</select>
		</td>
		<td id="tdID" style="font-size: 15px"> 
			<select disabled="disabled" class='chosen-select' name="year" id="cmbYearFrom" style="width:150px;font-size: 15px">
		       <option name="year" value="-1"><message:message code="select" /></option>
		       <% for (Ctr1 = 0; Ctr1 < yearsAC.size(); Ctr1++){
					vObjAlphaTab = (AlphaSubTabVb) yearsAC.get(Ctr1);
					%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}%>	
			</select>
		</td>
		<td id="tdID" nowrap style="font-size: 15px"><message:message code="fromDate" /></td>
		<td style="font-size: 15px">
	       <select disabled="disabled" class='chosen-select' name="fromDate" id="cmbMonthTo" style="width:258px;font-size: 15px">
		       <option name="fromDate" value="-1"><message:message code="select" /></option>
		       <% for (Ctr1 = 0; Ctr1 < toMonthsAC.size(); Ctr1++){
					vObjAlphaTab = (AlphaSubTabVb) fromMonthsAC.get(Ctr1);
					%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}%>	
			</select>
		</td>
	</tr>
</tbody>
</table>
<div id="gridData">
 <table class="display" id="gridtableID" style="display: block">
<thead>
    <tr>
		<th style="width:15%;font-size: 15px" class="ui-state-default" nowrap><message:message code="particulars"/></th>
		<th style="width:12%;font-size: 15px" class="ui-state-default" nowrap><message:message code="currentAmount"/></th>
		<th style="width:12%;font-size: 15px" class="ui-state-default" nowrap><message:message code="previousAmount"/></th>
		
		<th style="width:8%;font-size: 15px" class="ui-state-default" nowrap><message:message code="growth"/></th>
		<th style="width:15%;font-size: 15px" class="ui-state-default" nowrap><message:message code="particulars"/></th>
		<th style="width:10%;font-size: 15px" class="ui-state-default" nowrap><message:message code="kpi"/></th>
		
		<th style="width:12%;font-size: 15px" class="ui-state-default" nowrap><message:message code="curValue"/></th>
		<th style="width:12%;font-size: 15px" class="ui-state-default"nowrap><message:message code="prevValue"/></th>
		<th style="width:10%;font-size: 15px" class="ui-state-default"nowrap><message:message code="growth"/></th>
		      
   </tr>
</thead>
<tbody>
	<% if (ItemDGDataProviderAC != null && ItemDGDataProviderAC.size() > 0){
		for(int Ctr2=0; Ctr2 < ItemDGDataProviderAC.size(); Ctr2++){%>
				
		<tr id='<%=Ctr2 %>n' <%if(Ctr2%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (ReportStgVb) ItemDGDataProviderAC.get(Ctr2);%>
		<td id="t" style="border-right:none;font-size: 15px;text-align: left;padding-left:4px">
			<a id="aID" onclick="createChartData(<%=Ctr2%>,0)"><%=(vObjMain.getCaptionColumn2()!=null?vObjMain.getCaptionColumn2():"")%></a>
		</td>
		<td id="t" style="border-right:none;font-size: 15px;text-align: right;">
			<a id="aID" onclick="createChartData(<%=Ctr2%>,1)"><%=(vObjMain.getDataColumn2()!=null?vObjMain.getDataColumn2():"")%></a>
		</td>
		<td id="t" style="border-right:none;font-size: 15px;text-align: right;">
			<a id="aID" onclick="createChartData(<%=Ctr2%>,2)"><%=(vObjMain.getDataColumn3()!=null?vObjMain.getDataColumn3():"")%></a>
		</td>
		<td id="t" style="border-right:none;font-size: 15px;text-align: center;">
			<%
			if(!vObjMain.getDataColumn4().equalsIgnoreCase("null")){
				vObjMain.setDataColumn4(vObjMain.getDataColumn4().replaceAll(",", ""));
				if(Float.parseFloat(vObjMain.getDataColumn4()) >= 0){%>
					<a onclick="createChartData(<%=Ctr2%>,3)" id="aID"><img style="text-align: center;" src="images/Green_Arrow_Up.png"></a>
				<%}else{%>
					<a onclick="createChartData(<%=Ctr2%>,3)" id="aID"><img style="text-align: center;" src="images/Red_Arrow_Down.png"></a>
				<%}
			}else{%>
				<a id="aID"></a>
			<%}%>	
		</td>
		<td id="t" style="border-right:none;font-size: 15px;text-align: left;padding-left:4px">
			<a id="aID" onclick="createChartData(<%=Ctr2%>,4)"><%=(vObjMain.getDataColumn5()!=null?vObjMain.getDataColumn5():"")%></a>
		</td>
		<td id="t" style="border-right:none;font-size: 15px;text-align: right;">
			<a id="aID" onclick="createChartData(<%=Ctr2%>,5)"><%=(vObjMain.getDataColumn6()!=null?vObjMain.getDataColumn6():"")%></a>
		</td>
		<td id="t" style="border-right:none;font-size: 15px;text-align: right;">
			<a id="aID" onclick="createChartData(<%=Ctr2%>,6)"><%=(vObjMain.getDataColumn7()!=null?vObjMain.getDataColumn7():"")%></a>
		</td>
		<td id="t" style="border-right:none;font-size: 15px;text-align: right;">
			<a id="aID" onclick="createChartData(<%=Ctr2%>,7)"><%=(vObjMain.getDataColumn8()!=null?vObjMain.getDataColumn8():"")%></a>
		</td>
		<td id="t" style="border-right:none;font-size: 15px;text-align: center;">
			<%
			if(ValidationUtil.isValid(vObjMain.getDataColumn9())){
				vObjMain.setDataColumn9(vObjMain.getDataColumn9().replaceAll(",", ""));
				if(Float.parseFloat(vObjMain.getDataColumn9()) >= 0){%>
					<a id="aID" onclick="createChartData(<%=Ctr2%>,8)"><img style="text-align: center;" src="images/Green_Arrow_Up.png"></a>
				<%}else{%>
					<a id="aID" onclick="createChartData(<%=Ctr2%>,8)"><img style="text-align: center;" src="images/Red_Arrow_Down.png"></a>
				<%}
			}else{%>
				<a id="aID"></a>
			<%}%>
		</td>
		<%}%>
		</tr>
	<%}%>
</tbody>
</table>
</div>
<div id="chartDiv" style="width: 100%;">
	<div onclick="disableChart();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"></div>
	<div id="divMSLineChart" style="text-align: center;width: 100%">
	</div>
</div>
<script type="text/javascript">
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
function disableKeyFields(value1){}
var chartDataMSLine = "<%=chartData%>";
function createMSLineChart(){
	var w=$('#center').parent().width();
	var actW=w-40;
	var aw=(actW)/2;

	var cenH=$('#center').parent().height();
	var tabH=0;
	if($('#tableID').length>0){
		tabH=$('#tableID').height();
	}
	var dataH=cenH-tabH-30+'px';
	$('#divMSLineChart').css('height',dataH);
	
	 FusionCharts.setCurrentRenderer('javascript');
	 if(FusionCharts( "msLineChart" ))  FusionCharts( "msLineChart" ).dispose();
	 var msLineChart = new FusionCharts("FusionCharts/MSLine.swf", "msLineChart", "100%", "100%", "0","0");
	 msLineChart.setXMLData(chartDataMSLine);
	 msLineChart.render("divMSLineChart");
	 document.getElementById("gridData").style.display = "none";
}
</script>