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
	 String finTotalexp = "";
  	BigDecimal fintotal = new BigDecimal(0); // Succeeds
	String finTotal1="";
	BigDecimal total1 = new BigDecimal(0);  // Succeeds
	
	String finTotal2="";
	BigDecimal total2 = new BigDecimal(0);  // Succeeds
	
	String finTotal3="";
	BigDecimal total3 = new BigDecimal(0);  // Succeeds
	
	String finTotal4="";
	BigDecimal total4 = new BigDecimal(0);  // Succeeds
	
	String finTotal5="";
	BigDecimal total5 = new BigDecimal(0);  // Succeeds
	
	String finTotal6="";
	BigDecimal total6 = new BigDecimal(0);  // Succeeds
	
	String finTotal7="";
	BigDecimal total7 = new BigDecimal(0);  // Succeeds
	
	String finTotal8="";
	BigDecimal total8 = new BigDecimal(0);  // Succeeds
	
	String finTotal9="";
	BigDecimal total9 = new BigDecimal(0);  // Succeeds
	
	String finTotal10="";
	BigDecimal total10 = new BigDecimal(0);  // Succeeds
	
	String finTotal11="";
	BigDecimal total11 = new BigDecimal(0);  // Succeeds
	
	String finTotal12="";
	String scaling ="";
	BigDecimal total12 = new BigDecimal(0);  // Succeeds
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
	
%>
<%if(RecCount>0){%>	
<div class="slidingDiv" style="display: block;width:auto;">
<div id="panel2_header" class="widget-head">
	<div>
		<a class="ui-link" title="Click to close" onclick="closeRmTopBottomPerformersDrillDownPanel();" href="#">
			<i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3; margin-right: 4px;"></i>
		</a>
	</div>	
		<div id="widget-head-content" class="panel2_content">Top Bottom Relationship Managers</div>
	</div>
	
	<table width="97" style=" margin: 0px auto; text-align: right; width: 97%;">
	<thead>
 	<tr>
		<td align="right" style="color: #6c006b ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 97%;" colspan="5"><%=scaling%>
		</td>
		</tr>
		</thead>
	</table>
	
<div id="dDrillDown">	
 <table class="gridView" id="demoRMTopBottomPerformersDrillDown" style="cursor:hand !important;" width="100%; margin: auto; text-align: center;">
 	<thead>
 		<tr>
 		 	<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="customerName" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="totalLoans" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="totalDeposits" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="intInc" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="feesComm" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="others" /></th> 
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="totalIncome" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="intExp" /></th>
 		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="directExp" /></th>
  		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="allocations" /></th>
  		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="ftpPaid" /></th>
 		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="ftpReceived" /></th>
  		    <th class="ui-state-default" style="text-align:center !important;color:#FFF !important;"><message:message code="netIncome" /></th>
 		</tr>
 	</thead>
 	<tbody>
	  <% 
		NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
	 	 	for (Ctr = 0; Ctr < arrListMain.size()-1; Ctr++)
	 	 	{
	     	   widgetVb = (ReportStgVb) arrListMain.get(Ctr);
		       
		        
		        if(!widgetVb.getDataColumn2().contains("#"))
		        {
		        	if(ValidationUtil.isValid(widgetVb.getDataColumn2())){
			        String mtd4=widgetVb.getDataColumn2().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total2= total2.add(catSumMtd);
					finTotal2=  formatter.format(total2);
					  if("0".equalsIgnoreCase(finTotal2)){
						  finTotal2="0.00";  
						  }
		        	}
		        }
	     	   if(!widgetVb.getDataColumn3().contains("#"))
	     	   {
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
	     	  
	     	  if(!widgetVb.getDataColumn4().contains("#"))
	     	  {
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
	     	   if(!widgetVb.getDataColumn5().contains("#"))
	     	   {
	     		  if(ValidationUtil.isValid(widgetVb.getDataColumn5())){
			        String mtd4=widgetVb.getDataColumn5().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total5= total5.add(catSumMtd);
					finTotal5=  formatter.format(total5);
					if("0".equalsIgnoreCase(finTotal5)){
						finTotal5="0.00";  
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
					total9= total9.add(catSumMtd);
					finTotal9=  formatter.format(total9);
					if("0".equalsIgnoreCase(finTotal9)){
						finTotal9="0.00";  
						  }
	     		}
		        }
	     	 if(!widgetVb.getDataColumn10().contains("#")){
	     		if(ValidationUtil.isValid(widgetVb.getDataColumn10())){
			        String mtd4=widgetVb.getDataColumn10().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total10= total10.add(catSumMtd);
					finTotal10=  formatter.format(total10);
					if("0".equalsIgnoreCase(finTotal10)){
						finTotal10="0.00";  
						  }
	     		}
		        }
	     	 if(!widgetVb.getDataColumn11().contains("#")){
	     		if(ValidationUtil.isValid(widgetVb.getDataColumn11())){
			        String mtd4=widgetVb.getDataColumn11().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total11= total11.add(catSumMtd);
					finTotal11=  formatter.format(total11);
					if("0".equalsIgnoreCase(finTotal11)){
						finTotal11="0.00";  
						  }
	     		}
		        }
	     	if(!widgetVb.getDataColumn12().contains("#")){
	     		if(ValidationUtil.isValid(widgetVb.getDataColumn12())){
		        String mtd4=widgetVb.getDataColumn12().trim();
				BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
				total12= total12.add(catSumMtd);
				finTotal12=  formatter.format(total12);
				if("0".equalsIgnoreCase(finTotal12)){
					finTotal12="0.00";  
					  }
	     		}
	        }
	     	if(!widgetVb.getDataColumn13().contains("#")){
	     		if(ValidationUtil.isValid(widgetVb.getDataColumn13())){
			        String mtd4=widgetVb.getDataColumn13().trim(); 
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					fintotal= fintotal.add(catSumMtd);
					finTotalexp =  formatter.format(fintotal);
					  if("0".equalsIgnoreCase(finTotalexp)){
						  finTotalexp="0.00";  
							  }
	     		}
		    }
	     %>
	     <tr <%if((Ctr==4) || (Ctr==9)){%>  id="ExpAssetDrillDown<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	     	 <td style="border-right:1px solid #CCC;text-align:left !important;"><%=widgetVb.getDataColumn1()%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn2()%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn3()%></td>
		     <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn4()%></td>
		     <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn5()%></td>
		     <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn6()%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn7()%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn8()%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn9()%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn10()%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn13()%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn12()%></td>
	         <td style="text-align:right !important;"><%=widgetVb.getDataColumn11()%></td>
		 </tr> 
		 <%}%>
		 
		 <tr>
	     	 <td style="border-right:1px solid #CCC;text-align:left !important;font-weight:bold;"><message:message code="total" /></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal2%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal3%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal4%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal5%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal6%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal7%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal8%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal9%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal10%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotalexp%></td>
	         <td style="border-right:1px solid #CCC;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal12%></td>
	         <td style="text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal11%></td>
 	         
		 </tr> 
 	</tbody>
 	</table>

<style type="text/css">
.widget-head h3 {
    color: #000 !important;
    padding: 2px 7px;
    font-size: 16px;
    float:left;
}
 #dDrillDown {
	width:97%;
	margin:5px auto;
}  
#slidingDiv {
	vertical-align:middle;
	text-align:center;
	display:table-cell;
	text-align:center;
}
#tbcon{
   color: #e3853a;
   float: right;
}
#ExpAssetDrillDown4 > td,#ExpAssetDrillDown9 > td{
	cursor:none !important;
}
#demoRMTopBottomPerformersDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead
{
 	background-color:#CCC !important;
}
#demoRMTopBottomPerformersDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
 	background-color:#6c006b !important;
 	background-image: none !important;
}
#demoRMTopBottomPerformersDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#CCC !important;
}
#demoRMTopBottomPerformersDrillDown_wrapper{
 	border: 1px solid #CCC !important;
 	border-right: 1px solid #CCC !important;
}
#demoRMTopBottomPerformersDrillDown table.gridView tbody th, table.gridView tbody td{
	padding:2px 10px !important;
}
#demoRMTopBottomPerformersDrillDown tbody tr.even {
    background-color: #f0f0f2 !important;
}
#demoRMTopBottomPerformersDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	    padding-left: 0px !important;
	}
#lightcontent{
	max-width:90% !important;
	width:90% !important;
}
</style>
</div>
</div>
<%}%>