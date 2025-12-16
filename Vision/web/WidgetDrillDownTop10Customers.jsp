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
String scaling ="";
	int Ctr =0;
	int RecCount=0;
	ArrayList arrListMain  = null;
	HttpSession httpses       = request.getSession();
	ReportStgVb widgetVb = null;
	ReportStgVb arrListwidgetReport = null;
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
	BigDecimal total = new BigDecimal(0);  // Succeeds
	String finTotal4="";
	BigDecimal total4 = new BigDecimal(0);  // Succeeds
	String finTotal10="";
	BigDecimal total10 = new BigDecimal(0);  // Succeeds
	String finTotal8="";
	BigDecimal total8 = new BigDecimal(0);  // Succeeds
	String finTotal5="";
	BigDecimal total5 = new BigDecimal(0);  // Succeeds
	String finTotal6="";
	BigDecimal total6 = new BigDecimal(0);  // Succeeds
	String finTotal9="";
	BigDecimal total9 = new BigDecimal(0);  // Succeeds
	String finTotal7="";
	BigDecimal total7 = new BigDecimal(0);  // Succeeds
	String finTotal12="";
	BigDecimal total12 = new BigDecimal(0);  // Succeeds

%>
<%if(RecCount>0){%>	
	
<div class="slidingDiv" style="display: block;width:auto;">
	<div id="panel2_header" class="widget-head">
	<div>
		<a class="ui-link" title="Click to close" onclick="closeCustDrillDownPanel();" href="#">
			<i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3; margin-right: 4px;"></i>
		</a>
	</div>	
		<div id="widget-head-content" class="panel2_content">Top 10 Customers</div>
	</div>
	
	<table width="97" style=" margin: 0px auto; text-align: right; width: 97%;">
	<thead>
 	<tr>
		<td align="right" style="color: #008EE4 ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 97%;" colspan="5"><%=scaling%>
		</td>
		</tr>
		</thead>
	</table>
<div id="dDrillDown">	
 <table class="gridView" id="demoCustDrillDown" style="cursor:hand !important;" width="100%">
 	<thead>
 		<tr>
 		 	<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="branch" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="account" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="product" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="avgVol" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="intIncExp" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="ftp" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="fees" /></th>
 		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="comm" /></th>
 		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="fx" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="otherInc" /></th>
<%--  			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="allocations" /></th>
 --%>	 		<th class="ui-state-default" style="border-right:1px solid #99BAE3!important;text-align:center !important;color:#FFF !important;"><message:message code="netInc" /></th>
 		</tr>
 	</thead>
 	<tbody>
	 	 <% 
	 	  	String mrlLine = ((ReportStgVb)arrListMain.get(0)).getDataColumn1();
			NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
	 	 	for (Ctr = 0; Ctr < arrListMain.size()-1; Ctr++){
	     	   widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	     	    ReportStgVb widgetPevVb = new ReportStgVb();
		        if(Ctr !=0 )
		        	widgetPevVb = (ReportStgVb) arrListMain.get(Ctr-1);
		        if(!widgetPevVb.getDataColumn1().equalsIgnoreCase(widgetVb.getDataColumn1())){
		        	mrlLine = widgetVb.getDataColumn1();
		        }else if(Ctr != 0){
		        	mrlLine = "";
		        }
	        
		        if(!widgetVb.getDataColumn11().contains("#")){
		        	if(ValidationUtil.isValid(widgetVb.getDataColumn11())){
			        String mtd4=widgetVb.getDataColumn11().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total= total.add(catSumMtd);
					  finTotal=  formatter.format(total);
					  if("0".equalsIgnoreCase(finTotal)){
						  finTotal="0.00";  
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

	     %>
	     <tr>
	     	 <td style="border-left:0px !important;text-align:left !important;"><%=mrlLine%></td>
	         <td style="border-left:0px !important;text-align:left !important;"><%=widgetVb.getDataColumn2()%></td>
	         <td style="border-left:0px !important;text-align:left !important;"><%=widgetVb.getDataColumn3()%></td>
		     <td style="border-left:0px !important;text-align:right !important;"><%=widgetVb.getDataColumn4()%></td>
		     <td style="border-left:0px !important;text-align:right !important;"><%=widgetVb.getDataColumn10()%></td>
		     <td style="border-left:0px !important;text-align:right !important;"><%=widgetVb.getDataColumn8()%></td>
		     <td style="border-left:0px !important;text-align:right !important;"><%=widgetVb.getDataColumn5()%></td>
	         <td style="border-left:0px !important;text-align:right !important;"><%=widgetVb.getDataColumn6()%></td>
	         <td style="border-left:0px !important;text-align:right !important;"><%=widgetVb.getDataColumn9()%></td>
	     	 <td style="border-left:0px !important;text-align:right !important;"><%=widgetVb.getDataColumn7()%></td>
<%-- 	     	 <td style="border-left:0px !important;text-align:right !important;"><%=widgetVb.getDataColumn12()%></td>
 --%>	         <td style="border-left:0px !important;text-align:right !important;"><%=widgetVb.getDataColumn11()%></td>
		 </tr>
		 <%}%>
		   
		 <tr>
	     	 <td style="border-left:0px !important;border-bottom: 0px !important;text-align:left !important;font-weight:bold;"><message:message code="total" /></td>
	         <td style="border-left:0px !important;border-bottom: 0px !important;text-align:left !important;"></td>
	         <td style="border-left:0px !important;border-bottom: 0px !important;text-align:left !important;"></td>
	         <td style="border-left:0px !important;border-bottom: 0px !important;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal4%></td>
	         <td style="border-left:0px !important;border-bottom: 0px !important;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal10%></td>
	         <td style="border-left:0px !important;border-bottom: 0px !important;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal8%></td>
	         <td style="border-left:0px !important;border-bottom: 0px !important;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal5%></td>
	         <td style="border-left:0px !important;border-bottom: 0px !important;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal6%></td>
	         <td style="border-left:0px !important;border-bottom: 0px !important;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal9%></td>
	         <td style="border-left:0px !important;border-bottom: 0px !important;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal7%></td>
	         <td style="border-left:0px !important;border-bottom: 0px !important;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal%></td>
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
	vertical-align:middle;
	text-align:center;
	margin-right:10px;
	margin-left:10px;
}
#slidingDiv {
	vertical-align:middle;
	text-align:center;
	display:table-cell;
	text-align:center;
	/* margin:10px 10px 10px 10px; */
}
#tbcon{
   color: #e3853a;
   float: right;
}
#ExpAssetDrillDown4 > td,#ExpAssetDrillDown9 > td{
	cursor:none !important;
}
#demoCustDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead
{
 	background-color:#CCC !important;
 	/*border: 1px solid rgb(36,64,98) !important;*/
}
#demoCustDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
 	/* background-color:#CCC !important; */
 	background-color:#008EE4 !important;
 	background-image: none !important;
}
#demoCustDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#CCC !important;
 	/*width:100% !important;*/
}
#demoCustDrillDown_wrapper{
 	border: 1px solid #CCC !important;
 	border-right: 1px solid #CCC !important;
}
#demoCustDrillDown table.gridView tbody th, table.gridView tbody td{
	padding:2px 10px !important;
}
#demoCustDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	    padding-left: 0px !important;
	}
#lightcontent{
max-width:95% !important;
width:95% !important;
}
</style>
</div>
</div>
<%}%>