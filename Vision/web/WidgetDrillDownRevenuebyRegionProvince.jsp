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
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int Ctr =0;
	int RecCount=0;
	ArrayList arrListMain  = null;
	HttpSession httpses       = request.getSession();
	ReportStgVb widgetVb = null;
	ReportStgVb arrListwidgetReport = null;
	String scaling ="";
	if(request.getAttribute("pageLoadValues") != null){
		arrListMain = (ArrayList)request.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size()>0){
			RecCount=arrListMain.size();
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
	String finTotal="";
	String finTotalExp="";
	BigDecimal total = new BigDecimal(0);  // Succeeds
	BigDecimal totalExp = new BigDecimal(0);  // Succeeds
	String finTotal2="";
	String finTotal3="";
	String finTotal4="";
	BigDecimal total2 = new BigDecimal(0);  // Succeeds
	BigDecimal total3 = new BigDecimal(0);  // Succeeds
	BigDecimal total4 = new BigDecimal(0);  // Succeeds
	String finTotal6="";
	String finTotal7="";
	String finTotal8="";
	String finTotal5="";
	BigDecimal total6 = new BigDecimal(0);  // Succeeds
	BigDecimal total7 = new BigDecimal(0);  // Succeeds
	BigDecimal total8 = new BigDecimal(0);  // Succeeds
	BigDecimal total5 = new BigDecimal(0);  // Succeeds

%>
<%if(RecCount>0){%>	
	
<div class="slidingDiv" style="display: block;width:auto;">
<div id="panel2_header" class="widget-head">
	<div>
		<a class="ui-link" title="Click to close" onclick="closeRevenuebyRegionProvinceDrillDown();" href="#">
			<i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3; margin-right: 4px;"></i>
		</a>
	</div>	
		<div id="widget-head-content" class="panel2_content">Revenue By Region</div>
	</div>
	
	<table width="97" style=" margin: 0px auto; text-align: right; width: 97%;">
	<thead>
 	<tr>
		<td align="right" style="color: #e96e32 ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 97%;" colspan="5"><%=scaling%>
		</td>
		</tr>
		</thead>
	</table>
<div id="dDrillDown">	
 <table class="gridView" id="demoRevenuebyRegionProvinceDrillDown" style="cursor:hand !important;" width="150%">
 	<thead>
 		<tr>
 		 	<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="visionOUC" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="visionSBU" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="interestIncome" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="otherIncome" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;">Total Income</th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;">Total Expenses</th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;">Net Income A</th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;">Net Income B</th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="variance" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="var" /> %</th>
 		</tr>
 	</thead>
 	<tbody>
	 	 <% 
			NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
	 	 	for (Ctr = 0; Ctr < arrListMain.size()-1; Ctr++){
	     	   widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	     	   
	     	   if(!widgetVb.getDataColumn3().contains("#")){
	     		  if(ValidationUtil.isValid(widgetVb.getDataColumn3())){
			        String mtd4=widgetVb.getDataColumn3().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total3= total3.add(catSumMtd);
					finTotal3=  formatter.format(total3);
					 if("0".equalsIgnoreCase(finTotal3)){
						 finTotal3="0.00";  
						  }
	     		  }
		        }
	     	  if(!widgetVb.getDataColumn4().contains("#")){
	     		 if(ValidationUtil.isValid(widgetVb.getDataColumn4())){
			        String mtd4=widgetVb.getDataColumn4().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total4= total4.add(catSumMtd);
					finTotal4=  formatter.format(total4);
					if("0".equalsIgnoreCase(finTotal4)){
						finTotal4="0.00";  
					  }
	     		 }
		        }
	     	 if(!widgetVb.getDataColumn5().contains("#")){
	     		if(ValidationUtil.isValid(widgetVb.getDataColumn5())){ 
	     		 	String mtd4=widgetVb.getDataColumn5().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total= total.add(catSumMtd);
					  finTotal=  formatter.format(total);
					  if("0".equalsIgnoreCase(finTotal)){
						  finTotal="0.00";  
					  }
	     		}
		        }
	     	  if(!widgetVb.getDataColumn6().contains("#")){
	     		 if(ValidationUtil.isValid(widgetVb.getDataColumn6())){  
	     		  String mtd4=widgetVb.getDataColumn6().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total6= total6.add(catSumMtd);
					  finTotal6=  formatter.format(total6);
					  if("0".equalsIgnoreCase(finTotal6)){
						  finTotal6="0.00";  
						  }
	     		 }
		        }
	     	   if(!widgetVb.getDataColumn7().contains("#")){
	     		  if(ValidationUtil.isValid(widgetVb.getDataColumn7())){ 
	     		   String mtd4=widgetVb.getDataColumn7().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total7= total7.add(catSumMtd);
					finTotal7=  formatter.format(total7);
					if("0".equalsIgnoreCase(finTotal7)){
						finTotal7="0.00";  
					  }
	     		  }
		        }
	     	  if(!widgetVb.getDataColumn8().contains("#")){
	     		 if(ValidationUtil.isValid(widgetVb.getDataColumn8())){  
	     		  String mtd4=widgetVb.getDataColumn8().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total8= total8.add(catSumMtd);
					finTotal8=  formatter.format(total8);
					if("0".equalsIgnoreCase(finTotal8)){
						finTotal8="0.00";  
					  }
	     		 }
		        }
	     	 if(!widgetVb.getDataColumn9().contains("#")){
	     		if(ValidationUtil.isValid(widgetVb.getDataColumn9())){   
	     		 String mtd4=widgetVb.getDataColumn9().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalExp= totalExp.add(catSumMtd);
					finTotalExp=  formatter.format(totalExp);
					if("0".equalsIgnoreCase(finTotalExp)){
						finTotalExp="0.00";  
					  }
	     		}
		        }

	        	
	     %>
	     <tr <%if((Ctr==4) || (Ctr==9)){%>  id="ExpAssetDrillDown<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	         <td style="border-right:1px solid #e96e32;text-align:left !important;"><%=widgetVb.getDataColumn1()%></td>
	         <td style="border-right:1px solid #e96e32;text-align:left !important;"><%=widgetVb.getDataColumn2()%></td>
		     <td style="border-right:1px solid #e96e32;text-align:right !important;"><%=widgetVb.getDataColumn3()%></td>
		     <td style="border-right:1px solid #e96e32;text-align:right !important;"><%=widgetVb.getDataColumn4()%></td>
		     <td style="border-right:1px solid #e96e32;text-align:right !important;"><%=widgetVb.getDataColumn5()%></td>
		     <td style="border-right:1px solid #e96e32;text-align:right !important;"><%=widgetVb.getDataColumn6()%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;"><%=widgetVb.getDataColumn7()%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;"><%=widgetVb.getDataColumn8()%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;"><%=widgetVb.getDataColumn9()%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;"><%=widgetVb.getDataColumn10()%></td>
		 </tr>
		 <%}

BigDecimal total2111 = new BigDecimal(0);
	 	BigDecimal ccc = new BigDecimal(0);
BigDecimal res = new BigDecimal(100);
BigDecimal divVal1 = new BigDecimal(1);
BigDecimal resF = new BigDecimal(0);
		

      	 ccc = totalExp.divide(total8,5,RoundingMode.HALF_UP);
	resF=ccc.multiply(res);
resF = resF.divide(divVal1,2,RoundingMode.HALF_UP);
%>
		 <tr>
	     	 <td style="border-right:1px solid #e96e32;text-align:left !important;font-weight:bold;"><message:message code="total" /></td>
	     	 <td style="border-right:1px solid #e96e32;text-align:left !important;"></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;font-weight:bold !important;color: #000000 !important;"><%=finTotal3%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;font-weight:bold !important;color: #000000 !important;"><%=finTotal4%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;font-weight:bold !important;color: #000000 !important;"><%=finTotal%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;font-weight:bold !important;color: #000000 !important;"><%=finTotal6%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;font-weight:bold !important;color: #000000 !important;"><%=finTotal7%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;font-weight:bold !important;color: #000000 !important;"><%=finTotal8%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;font-weight:bold !important;color: #000000 !important;"><%=finTotalExp%></td>
	         <td style="border-right:1px solid #e96e32;text-align:right !important;font-weight:bold !important;color: #000000 !important;"><%=resF%></td>
	        
		 </tr>
 	</tbody>
 	</table>

<style type="text/css">
	.widget-head h3 {
	    color: #000 !important;
	    padding: 2px 3px;
	    font-size: 16px;
	    float:left;
	}
	#dDrillDown {
		vertical-align:middle;
		text-align:center;
		margin-right:10px;
		margin-left:10px;
	}
	#tbcon{
	   color: #e3853a;
	   float: right;
	}
	#ExpAssetDrillDown4 > td,#ExpAssetDrillDown9 > td{
		cursor:none !important;
	}
	#demoRevenuebyRegionProvinceDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead
	{
	 	background-color:#CCC !important;
	 	/*border: 1px solid rgb(36,64,98) !important;*/
	}
	#demoRevenuebyRegionProvinceDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	 	/* background-color:#CCC !important; */
	 	background-color:#e96e32 !important;
	 	background-image: none !important;
	}
	#demoRevenuebyRegionProvinceDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	 	background-color:#CCC !important;
	 	/*width:100% !important;*/
	}
	#demoRevenuebyRegionProvinceDrillDown_wrapper{
	 	border: 1px solid #CCC !important;
	 	border-right: 1px solid #CCC !important;
	}
	#demoRevenuebyRegionProvinceDrillDown table.gridView tbody th, table.gridView tbody td{
		padding:2px 10px !important;
	}
	#demoRevenuebyRegionProvinceDrillDown tbody tr td{
 	border: 1px solid #f4b699 !important;
	}
	#demoRevenuebyRegionProvinceDrillDown tbody tr.even {
	    background-color: #f0f0f2 !important;
	}
</style>
</div>
</div>
<%}%>