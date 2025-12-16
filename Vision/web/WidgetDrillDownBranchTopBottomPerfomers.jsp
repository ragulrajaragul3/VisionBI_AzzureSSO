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
	String scaling ="";
	ReportStgVb arrListwidgetReport = null;
	String yearMonth = (String)session.getAttribute("DEFAULT_EXP_DATE");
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
	String finTotal3="";
	String finTotal4="";
	String finTotal5="";
	String finTotal6="";
	String finTotal7="";
	String finTotal8="";
	String finTotal9="";
	String finTotal10="";
	String finTotal11="";
	String finTotal12="";
	String finTotal13="";
	String finTotal14="";
	BigDecimal total3 = new BigDecimal(0);  // Succeeds
	BigDecimal total4 = new BigDecimal(0);  // Succeeds
	BigDecimal total5 = new BigDecimal(0);  // Succeeds
	BigDecimal total6 = new BigDecimal(0);  // Succeeds
	BigDecimal total7 = new BigDecimal(0);  // Succeeds
	BigDecimal total8 = new BigDecimal(0);  // Succeeds
	BigDecimal total9 = new BigDecimal(0);  // Succeeds
	BigDecimal total10 = new BigDecimal(0);  // Succeeds
	BigDecimal total11 = new BigDecimal(0);  // Succeeds
	BigDecimal total12 = new BigDecimal(0);  // Succeeds
	BigDecimal total13 = new BigDecimal(0);  // Succeeds
	BigDecimal total14 = new BigDecimal(0);  // Succeeds
%>
<%if(RecCount>0){%>	
<div class="slidingDiv" style="display: block;width:auto;">
<div id="panel2_header" class="widget-head">
	<div>
		<a class="ui-link" title="Click to close" onclick="closeRevActualVsBudgetDrillDown();" href="#">
			<i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3; margin-right: 4px;"></i>
		</a>
	</div>	
		<div id="widget-head-content" class="panel2_content">Branch Top Bottom Performers</div>
	</div>
	<table width="97" style=" margin: 0px auto; text-align: right; width: 97%;">
	<thead>
 	<tr>
		<td align="right" style="color: #4A8062 ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 97%;" colspan="5"><%=scaling%>
		</td>
		</tr>
		</thead>
	</table>
<div id="dDrillDown">
 <table class="gridView" id="demoBranchTopBottomDrillDown" style="cursor:hand !important;" width="100%">
 	<thead>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;"><message:message code="customerName" /></th>
	 		<!--<th class="ui-state-default" style="text-align:center !important;color:#000 !important;"><message:message code="totalLoans" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;"><message:message code="totalDeposits" /></th>-->
			<th class="ui-state-default" style="text-align:center !important;color:#000 !important;">Total</br>Loans</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;">Total</br>Deposists</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;">Int</br>Inc</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;">Fees/<br/>Comm</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;"><message:message code="others" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;">Total</br>Income</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;">Int</br>Exp</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;">Direct</br>Exp</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;"><message:message code="allocations" /></th>
	 		<!--<th class="ui-state-default" style="text-align:center !important;color:#000 !important;"><message:message code="ftpPaid" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;"><message:message code="ftpReceived" /></th>-->
			<th class="ui-state-default" style="text-align:center !important;color:#000 !important;">FTP</br>Paid</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#000 !important;">FTP</br>Received</th>
	 	   <th class="ui-state-default" style="text-align:center !important;color:#000 !important;">Net</br>Income</th>
 		</tr>
 	</thead>
 	<tbody>
	 	 <%			NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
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
				total13= total13.add(catSumMtd);
				finTotal13=  formatter.format(total13);
				if("0".equalsIgnoreCase(finTotal13)){
					finTotal13="0.00";  
				  }
	  		}
	        }
	  	  if(!widgetVb.getDataColumn14().contains("#")){
	  		if(ValidationUtil.isValid(widgetVb.getDataColumn14())){
		        String mtd4=widgetVb.getDataColumn14().trim();
				BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
				total14= total14.add(catSumMtd);
				finTotal14=  formatter.format(total14);
				if("0".equalsIgnoreCase(finTotal14)){
					finTotal14="0.00";  
				  }
	  		}
	        }
	     %>
	     <tr <%if((Ctr==4) || (Ctr==9)){%>  id="ExpDrillDown<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
		     <td style="border-right:1px solid #99BAE3;text-align:left !important;"><%=widgetVb.getDataColumn2()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn3()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn4()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn5()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn6()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn7()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn8()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn9()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn10()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn11()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn13()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn14()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn12()%></td>
		 </tr>
		 <%}%>
		 <tr>
	     	 <td style="border-right:1px solid #CCC;text-align:left !important;font-weight:bold;"><message:message code="total" /></td>
	     	 <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal3%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal4%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal5%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal6%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal7%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal8%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal9%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal10%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal11%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal13%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal14%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #FE7E83 !important;"><%=finTotal12%></td>
		 </tr>
 	</tbody>
 	</table>

<style type="text/css">
.widget-head h3 {
    color: #008ee4 !important;
    padding: 2px 7px;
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
#ExpDrillDown4 > td,#ExpDrillDown9 > td{
	cursor:none !important;
}
#demoBranchTopBottomDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead
{
 	background-color:#FE7E83 !important;
 	/*border: 1px solid #99BAE3 !important;*/
}
#demoBranchTopBottomDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
 	background-color:#FE7E83 !important;
 	background-image: none !important;
}
#demoBranchTopBottomDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#DCE6F2 !important;
 	/*width:100% !important;*/
}
#demoBranchTopBottomDrillDown_wrapper{
 	border: 1px solid #CCC !important;
 	border-right: 1px solid #CCC !important;
}
#demoBranchTopBottomDrillDown_wrapper tbody tr td{
	border: 1px solid #CCC !important;
}
#demoBranchTopBottomDrillDown_wrapper tbody tr.even {
    background-color: #f0f0f2 !important;
}
#demoBranchTopBottomDrillDown table.gridView tbody th, table.gridView tbody td{
	padding:2px 10px !important;
}
#demoBranchTopBottomDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
padding-left:0px !important;
padding-right:0px !important;
}
</style>
</div>
</div>
<%}%>