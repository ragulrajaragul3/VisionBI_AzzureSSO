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
	BigDecimal total = new BigDecimal(0);  // Succeeds
	String finTotal1="";
	BigDecimal total1= new BigDecimal(0);  // Succeeds
		String finTotal2="";
	BigDecimal total2 = new BigDecimal(0);  // Succeeds
	
	BigDecimal totalT = new BigDecimal(0);  // Succeeds
	BigDecimal totalT1 = new BigDecimal(0);  // Succeeds

	
%>
<%if(RecCount>0){%>	
	
<div class="slidingDiv" style="display: block;width:auto;">
	<div id="panel2_header" class="widget-head">
		<h3 id="widget-head-content" class="panel2_content">Asset Liability Distribution</h3>
		<a class="ui-link" title="Click to close" onclick="closeDrillDownAssetPanel();" href="#">
			<i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3; margin-right: 4px;"></i>
		</a>
	</div>
	<div style="clear:both;">&nbsp;</div>
<div id="dDrillDown">	
 <table class="gridView" id="demo5DrillDown" style="cursor:hand !important;" width="100%">
 	<thead>
 		<tr>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="frlLineBS" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="visionOUC" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="currency" /></th>
 			<% for (Ctr = 0; Ctr < 1; Ctr++){
      			  widgetVb = (ReportStgVb) arrListMain.get(Ctr);
   			 %>
	 		<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><%=widgetVb.getDataColumn6()%></th>
	 		<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><%=widgetVb.getDataColumn7()%></th>
	 		<%}%>
	 		<th class="ui-state-default" style="border-right:1px solid #99BAE3!important;text-align:center !important;color:#FFF !important;"><message:message code="var" /> %</th>
 		</tr>
 	</thead>
 	<tbody>
	 	 <% 
	 	String mrlLine = ((ReportStgVb)arrListMain.get(0)).getDataColumn1();
	 	 ArrayList  tempArrayList = new ArrayList();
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
	        if(!widgetVb.getDataColumn3().contains("#")){
	        	if(ValidationUtil.isValid(widgetVb.getDataColumn3())){
		        String mtd4=widgetVb.getDataColumn3().trim();
				BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
				total= total.add(catSumMtd);
				totalT=total;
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
				total1= total1.add(catSumMtd);
				totalT1=total1;
			    finTotal1=  formatter.format(total1);
			    if("0".equalsIgnoreCase(finTotal1)){
			    	finTotal1="0.00";  
			    }
				}
	        } 
             if(!widgetVb.getDataColumn5().contains("#")){
            	 if(ValidationUtil.isValid(widgetVb.getDataColumn5())){
		        String mtd5=widgetVb.getDataColumn5().trim();
				BigDecimal catSumMtd5 = new BigDecimal(mtd5.replaceAll(",", ""));
				total2= total2.add(catSumMtd5);
			    finTotal2=  formatter.format(total2);
			    if("0".equalsIgnoreCase(finTotal2)){
			    	finTotal2="0.00";  
				  }
            	 }
	        } 
	     %>
	     <tr <%if((Ctr==4) || (Ctr==9)){%>  id="ExpAssetDrillDown<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	           <td style="border-right:1px solid #99BAE3;text-align:left !important;"><%=mrlLine%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:left !important;"><%=widgetVb.getDataColumn2()%></td>
	     	 <td style="border-right:1px solid #99BAE3;text-align:left !important;"><%=widgetVb.getDataColumn8()%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn3()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn4()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn5()%></td>
		 </tr>
		 <%}
	 	 
	 	BigDecimal total2111 = new BigDecimal(0);
	 	BigDecimal ccc = new BigDecimal(0);
BigDecimal res = new BigDecimal(100);
BigDecimal divVal1 = new BigDecimal(1);
BigDecimal resF = new BigDecimal(0);
		 total2111 = totalT1.subtract(totalT);

      	 ccc = total2111.divide(totalT,5,RoundingMode.HALF_UP);
	resF=ccc.multiply(res);
resF = resF.divide(divVal1,2,RoundingMode.HALF_UP);
		 
		 %>
		  <tr>
	     	 <td style="border-right:1px solid #99BAE3;text-align:left !important;font-weight:bold;"><message:message code="total" /></td>
	         <td style="border-right:1px solid #99BAE3;text-align:left !important;"></td>
	         <td style="border-right:1px solid #99BAE3;text-align:left !important;"></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotal1%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=resF%></td>
		 </tr>
 	</tbody>
 	</table>

<style type="text/css">
.widget-head h3 {
    color: #6BAA01 !important;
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
#ExpAssetDrillDown4 > td,#ExpAssetDrillDown9 > td{
	cursor:none !important;
}
#demo5DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead
{
 	background-color:#6BAA01 !important;
 	border: 1px solid #6BAA01 !important;
}
#demo5DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
 	background-color:#6BAA01 !important;
 	background-image: none !important;
}
#demo5DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#6BAA01 !important;
 /*	width:100% !important;*/
}
#demo5DrillDown_wrapper{
 	border: 1px solid #6BAA01 !important;
 	border-right: 1px solid #6BAA01 !important;
}
#demo5DrillDown table.gridView tbody th, table.gridView tbody td{
	padding:2px 10px !important;
}
#demo5DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	    padding-left: 0px !important;
	}
</style>
</div>
</div>
<%}%>