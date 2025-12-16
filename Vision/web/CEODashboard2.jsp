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
	ArrayList<AlphaSubTabVb> dataSourceAC = null;
	ArrayList<PromptTreeVb> daysAC = null;
	ArrayList<ReportStgVb> dataTable1AC = null;
	ArrayList<ReportStgVb> dataTable2AC = null;
	ArrayList<ReportStgVb> dataTable3AC = null;
	ArrayList<ReportStgVb> dataTable4AC = null;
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
			dataSourceAC =  (ArrayList)list.get(5);
			if(loadFirstTime){
				dataTable1AC =  (ArrayList)list.get(1);
				dataTable2AC =  (ArrayList)list.get(2);
				dataTable3AC =  (ArrayList)list.get(3);
				dataTable4AC =  (ArrayList)list.get(4);
			}		
		}		
	}
	if(request.getAttribute("ChangeYearMonthDataSource") != null){
		List list = (ArrayList)request.getAttribute("ChangeYearMonthDataSource");
		if (list != null && list.size()>0){
			dataTable1AC =  (ArrayList)list.get(0);
			dataTable2AC =  (ArrayList)list.get(1);
			dataTable3AC =  (ArrayList)list.get(2);
			dataTable4AC =  (ArrayList)list.get(3);
			reportsWriterVb = (ReportsWriterVb) list.get(4);
		}		
	}
	if(ValidationUtil.isValid(reportsWriterVb.getPromptId2())){
		for(AlphaSubTabVb alphaSubTabvb:dataSourceAC){
			if(!"-1".equalsIgnoreCase(reportsWriterVb.getPromptId2()) && reportsWriterVb.getPromptId2().equalsIgnoreCase(alphaSubTabvb.getAlphaSubTab())){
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
function changeDataSource(){
	document.frmCEODashboard2.action="changeDataSourceYearMonthCEODashboard2.html";	
	fnSubmitForm();
}
function fnSubmitForm(){
	showProgressBar();
	document.frmCEODashboard2.method="POST";
	document.frmCEODashboard2.submit();
}

</script>
<form  name="frmCEODashboard2" id="frmCEODashboard2">
<input type="hidden" id="popup" name="popup"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap  width="5%"><img src="resources/themes/images/vision.png"></td>
		<td nowrap  width="15%" style="padding-left: 10px; padding-right: 10px;"><label style="font-size: 24px; font-weight: bold; color: #8DAACB; "><message:message code="ceoDashboard"/> - 2</label></td>
		<td nowrap  width="10%" style="padding-left: 80px; padding-right: 10px;"><message:message code="day"/></td>
		<td  width="25%">
	       <select class="chosen-select" style="width: 180px;" name="promptId1" id="lstDay" onchange="changeDataSource()">
				<%if(daysAC !=null && daysAC.size()>0){ for (PromptTreeVb promptTreeVb: daysAC){
					if (promptTreeVb.getField1().equalsIgnoreCase(reportsWriterVb.getPromptId1())){%>
					<option Selected value = "<%=promptTreeVb.getField1()%>" >  <%=promptTreeVb.getField2().trim()%></option>
				<%}else{%>
					<option value = "<%=promptTreeVb.getField1()%>" >  <%=promptTreeVb.getField2().trim()%></option>
				<%}}}%>
			</select>
		</td>
		<td nowrap  width="10%" style="padding-left: 20px; padding-right: 10px;"><message:message code="dataSource"/></td>
		<td  width="25%">
	       <select class="chosen-select" style="width: 180px;" name="promptId2" id="lstDataSource" onchange="changeDataSource()">
				<%if(dataSourceAC !=null && dataSourceAC.size()>0){ for (AlphaSubTabVb alphaSubTabVb: dataSourceAC){
					if (alphaSubTabVb.getAlphaSubTab().equalsIgnoreCase(reportsWriterVb.getPromptId2())){%>
					<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}}%>
			</select>
		</td>
	</tr>
</table>
<table style="width: 100%; padding-left: 5px; padding-right: 5px; padding-bottom: 5px; padding-top: 50px;">
	<tr style="width: 100%;">
	<td style="width: 50%;">
			<table class="display" id="table1" style="width: 100%; border: 2px solid #dfe8f6 !important;">
	            <thead>
	                <tr>
					<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important;" nowrap>&nbsp;&nbsp;<message:message code="depositGrowthRatios"/></td>
			        <td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right;" nowrap><%=rowCatption %>&nbsp;&nbsp;&nbsp;&nbsp;</td>
			        <td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right;" nowrap><message:message code="actual"/>&nbsp;&nbsp;&nbsp;&nbsp;</td>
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
	                		<td <%if(negVal1){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			<label style="padding-right: 15px;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1()+" %":""%></label></td>
	                		<td <%if(negVal2){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			<label style="padding-right: 15px;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2()+" %":""%></label>
	                		</td>
	                	</tr>
	                <%}%>
	            </thead>
			</table>
	</td>
	<td style="width: 50%;">
		<table class="display" id="table2" style="width: 100%; height:100%; border: 2px solid #dfe8f6 !important;">
	            <thead>
	                <tr>
					<td style="width: 40%; font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: left !important;" nowrap>
						<label style="padding-left: 10px;"><message:message code="sbuAnalysis"/></label>
					</td>
			        <td style="width: 15%; font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right !important;" nowrap>
			        	<label style="padding-right: 5px;"><message:message code="asset"/></label>
			        </td>
			        <td style="width: 15%; font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right !important;" nowrap><message:message code="growth"/>&nbsp;%</td>
			        <td style="width: 15%; font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right !important;" nowrap>
			        	<label style="padding-right: 5px;"><message:message code="liability"/></label>
			        </td>
			        <td style="width: 15%; font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right !important; padding-right: 5px;" nowrap><message:message code="growth"/>&nbsp;%</td>
	                </tr>
					<%for (ReportStgVb reportsStgVb : dataTable2AC){
						boolean negVal1 = false;
	                	boolean negVal2 = false;
	                	if(ValidationUtil.isValid(reportsStgVb.getDataColumn2()) && reportsStgVb.getDataColumn2().indexOf('-')>=0){	                	
	                		negVal1 = true;
	                	}
						if(ValidationUtil.isValid(reportsStgVb.getDataColumn4()) && reportsStgVb.getDataColumn4().indexOf('-')>=0){
	                		negVal2 = true;
	                	}
					%>
                		<tr style="height: 30px !important;">
	                		<td>&nbsp;&nbsp;<%=reportsStgVb.getCaptionColumn1()%></td>
	                		<td style="text-align: right !important;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1():""%></td>
	                		<td <%if(negVal1){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2()+" %":""%>
	                		</td>
	                		<td style="text-align: right !important;"><label >
	                			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn3())?reportsStgVb.getDataColumn3():""%>
	                			</label>
	                		</td>
	                		<td <%if(negVal2){%> style="color: #E00000 !important; text-align: right; padding-right: 5px;" <%}else{%> style="color: #678000 !important; text-align: right; padding-right: 5px;" <%}%> >
	                			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn4())?reportsStgVb.getDataColumn4()+" %":""%>
	                		</td>
	                	</tr>
	                <%}%>
	            </thead>
		</table>
	</td>
	</tr>
</table>
<table style="width: 100%; padding-left: 5px; padding-right: 5px; padding-bottom: 5px; padding-top: 100px;">
	<tr style="width: 100%;">
		<td style="width: 50%">
			<table class="display" id="table3" style="width: 100%; border: 2px solid #dfe8f6 !important;">
	            <thead>
	                <tr>
					<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; border-bottom: 2px double white;" nowrap>&nbsp;&nbsp;<message:message code="dailyAnalysis"/></td>
			        <td colspan="4" style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap>&nbsp;&nbsp;<%=rowCatption%></td>
			        <td colspan="3" style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap>&nbsp;&nbsp;<message:message code="actual"/></td>
	                </tr>
	                <tr style="border-top: 2px double #8DAACB;">
	                	<td/>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap><message:message code="amtMn"/></td>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap><message:message code="growth"/></td>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right !important;" nowrap>%</td>
	                	<td style="border-top: 2px double white !important;"/>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap><message:message code="amtMn"/></td>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: center !important;" nowrap><message:message code="growth"/></td>
	                	<td style="font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right !important;" nowrap>%&nbsp;&nbsp;</td>
	                </tr>
					<%for (ReportStgVb reportsStgVb : dataTable3AC){
						boolean negVal1 = false;
	                	boolean negVal2 = false;
	                	if(ValidationUtil.isValid(reportsStgVb.getDataColumn2()) && reportsStgVb.getDataColumn2().indexOf('-')>=0){	                	
	                		negVal1 = true;
	                	}
						if(ValidationUtil.isValid(reportsStgVb.getDataColumn4()) && reportsStgVb.getDataColumn4().indexOf('-')>=0){
	                		negVal2 = true;
	                	}
					%>
	                		<tr style="height: 30px !important;">
	                		<td>&nbsp;&nbsp;<%=reportsStgVb.getCaptionColumn1()%></td>
	                		<td style="text-align: right !important;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1():""%></td>
	                		<td <%if(negVal1){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2():""%>
	                		</td>
							<td <%if(negVal1){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			%
	                		</td>
	                		<td style="border-top: 2px double white !important; width: 10px;"/>
	                		<td style="text-align: right !important;"><label style="padding-right: 15px;">
	                			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn3())?reportsStgVb.getDataColumn3():""%>
	                			</label>
	                		</td>
	                		<td <%if(negVal2){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn4())?reportsStgVb.getDataColumn4():""%>
	                		</td>
	                		<td <%if(negVal2){%> style="color: #E00000 !important; text-align: right !important;" <%}else{%> style="color: #678000 !important; text-align: right !important;" <%}%> >
	                			%&nbsp;&nbsp;
	                		</td>	                		
	                	</tr>
	                <%}%>
	            </thead>
			</table>
		</td>
		<td style="width: 50%; vertical-align: top;">
			<table class="display" id="table4" style="width: 100%; border: 2px solid #dfe8f6 !important;">
		            <thead>
		                <tr>
						<td style="width: 80%; font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: left !important;" nowrap>
							<label style="padding-left: 10px;"><message:message code="creditToDepositRatiosCurrencyWise"/></label>
						</td>
				        <td style="width: 20%; font-size: 14px !important; font-weight: bold !important; color: #00B0F0 !important; height: 30px !important; text-align: right !important;" nowrap>
				        	<label style="padding-right: 10px;"><message:message code="ratio"/></label>
				        </td>
		                </tr>
						<%for (ReportStgVb reportsStgVb : dataTable4AC){%>
	                		<tr style="height: 30px !important;">
		                		<td>&nbsp;&nbsp;<%=reportsStgVb.getCaptionColumn1()%></td>
		                		<td style="text-align: right; padding-right: 10px;">&nbsp;&nbsp;<%=reportsStgVb.getDataColumn1()%></td>
		                	</tr>
		                <%}%>
		            </thead>
			</table>
		</td>
	</tr>
</table>
</form>
<script>
var count1 = "<%=(dataTable1AC.size()<=dataTable2AC.size()?dataTable2AC.size():dataTable1AC.size())%>";
var count2 = "<%=(dataTable3AC.size()<=dataTable4AC.size()?dataTable4AC.size():dataTable3AC.size())%>";
$('#table1').css('height',((parseInt(count1)+1)*30)+"px");
$('#table2').css('height',((parseInt(count1)+1)*30)+3+"px");

$('#table3').css('height',((parseInt(count2)+4)*30)+"px");
$('#table4').css('height',((parseInt(count2)+4)*30)+5+"px");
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