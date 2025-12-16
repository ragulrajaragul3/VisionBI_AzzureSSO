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
	String finTotalExp="";
	BigDecimal totalExp = new BigDecimal(0);  // Succeeds
	String finTotalExp1="";
	BigDecimal totalExp1 = new BigDecimal(0);  // Succeeds
	String finTotalExp2="";
	BigDecimal totalExp2 = new BigDecimal(0);  // Succeeds
	String finTotalExp0="";
	BigDecimal totalExp0 = new BigDecimal(0);  // Succeeds
	String finTotalExp3="";
	BigDecimal totalExp3 = new BigDecimal(0);  // Succeeds
	BigDecimal totalExp4 = new BigDecimal(0);  // Succeeds
	String finTotalExp4="";
	BigDecimal varTotal = new BigDecimal(0);  // Succeeds
%>
<%if(RecCount>0){%>	

<div class="slidingDiv" style="display: block;width:auto;">
<div id="panel2_header" class="widget-head">
	<div>
		<a class="ui-link" title="Click to close" onclick="closeAssetUnderMgtDrillDown();" href="#">
			<i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3; margin-right: 4px;"></i>
		</a>
	</div>	
		<div id="widget-head-content" class="panel2_content">Asset Under Management</div>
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
 <table class="gridView" id="demoAssetUnderManagemetDrillDown" style="cursor:hand !important;" width="100%">
 	<thead>
 		<tr>
 		 	<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="product" /></th>
 		 	<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="eopBalance" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="averageBalance" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="interestExpensesActual" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="interestExpensesBudget" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="variance" /></th>
 			<th class="ui-state-default" style="text-align:center !important;color:#FFF !important;"><message:message code="var" /> %</th>
 		</tr>
 	</thead>
 	<tbody>
	 	 <% 
			NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
	 	 	for (Ctr = 0; Ctr < arrListMain.size()-1; Ctr++){
	     	   widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	     	  
	     	   if(!widgetVb.getCaptionColumn3().contains("#")){
			       if(ValidationUtil.isValid(widgetVb.getCaptionColumn3())){ 
		     		   String mtd4=widgetVb.getCaptionColumn3().trim();
						BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
						totalExp= totalExp.add(catSumMtd);
						finTotalExp=  formatter.format(totalExp);
						if("0".equalsIgnoreCase(finTotalExp)){
							finTotalExp="0.00";  
						  }
			       }
			   }
	     	   
	     	  if(!widgetVb.getCaptionColumn2().contains("#")){
	     		 if(ValidationUtil.isValid(widgetVb.getCaptionColumn2())){ 
			        String mtd4=widgetVb.getCaptionColumn2().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalExp1= totalExp1.add(catSumMtd);
					finTotalExp1=  formatter.format(totalExp1);
					if("0".equalsIgnoreCase(finTotalExp1)){
						finTotalExp1="0.00";  
					  }
	     		 }
		        }
	     	  
	     	  if(!widgetVb.getDataColumn1().contains("#")){
	     		 if(ValidationUtil.isValid(widgetVb.getDataColumn1())){ 
			        String mtd4=widgetVb.getDataColumn1().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalExp2= totalExp2.add(catSumMtd);
					finTotalExp2=  formatter.format(totalExp2);
					if("0".equalsIgnoreCase(finTotalExp2)){
						finTotalExp2="0.00";  
					  }
	     		 }
		        }
	     	 if(!widgetVb.getCaptionColumn4().contains("#")){
	     		 if(ValidationUtil.isValid(widgetVb.getCaptionColumn4())){ 
			        String mtd4=widgetVb.getCaptionColumn4().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalExp0= totalExp0.add(catSumMtd);
					finTotalExp0=  formatter.format(totalExp0);
					if("0".equalsIgnoreCase(finTotalExp)){
						finTotalExp="0.00";  
					  }
	     		 }
		        }
	     	if(!widgetVb.getDataColumn2().contains("#")){
	     		if(ValidationUtil.isValid(widgetVb.getDataColumn2())){ 
		        String mtd4=widgetVb.getDataColumn2().trim();
				BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
				totalExp3= totalExp3.add(catSumMtd);
				finTotalExp3=  formatter.format(totalExp3);
				if("0".equalsIgnoreCase(finTotalExp3)){
					finTotalExp3="0.00";  
				  }
	     		}
	        }
	    	if(!widgetVb.getDataColumn3().contains("#")){
	    		 if(ValidationUtil.isValid(widgetVb.getDataColumn3())){ 
		        String mtd4=widgetVb.getDataColumn3().trim();
				BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
				totalExp4= totalExp4.add(catSumMtd);
				finTotalExp4=  formatter.format(totalExp4);
				if("0".equalsIgnoreCase(finTotalExp4)){
					finTotalExp4="0.00";  
				  }
	    		 }
	        }
	     %>
	     <tr <%if((Ctr==4) || (Ctr==9)){%>  id="ExpAssetDrillDown<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	     	 <td style="border-right:1px solid #99BAE3;text-align:left !important;"><%=widgetVb.getCaptionColumn1()%></td>
	     	 <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getCaptionColumn2()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getCaptionColumn3()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getCaptionColumn4()%></td>
	     	 <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn1()%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn2()%></td>
	         <td style="text-align:right !important;"><%=widgetVb.getDataColumn3()%></td>
		 </tr>
		 <%}  
		 		BigDecimal total2111 = new BigDecimal(0);
	 	BigDecimal ccc = new BigDecimal(0);
BigDecimal res = new BigDecimal(100);
BigDecimal divVal1 = new BigDecimal(1);
BigDecimal resF = new BigDecimal(0);
		 total2111 = totalExp2.subtract(totalExp0);

      	 ccc = totalExp3.divide(totalExp2,5,RoundingMode.HALF_UP);
	resF=ccc.multiply(res);
resF = resF.divide(divVal1,2,RoundingMode.HALF_UP);
%>
		  <tr>
	     	 <td style="border-right:1px solid #99BAE3;text-align:left !important;font-weight:bold;"><message:message code="total" /></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotalExp1%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotalExp%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotalExp0%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotalExp2%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=finTotalExp3%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #000 !important;"><%=resF%></td>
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
	#tbcon{
	   color: #e3853a;
	   float: right;
	}
	#ExpAssetDrillDown4 > td,#ExpAssetDrillDown9 > td{
		cursor:none !important;
	}
	#demoAssetUnderManagemetDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead
	{
	 	background-color:#CCC !important;
	 	/*border: 1px solid rgb(36,64,98) !important;*/
	}
	#demoAssetUnderManagemetDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	 	/* background-color:#CCC !important; */
	 	background-color:#008EE4 !important;
	 	background-image: none !important;
	}
	#demoAssetUnderManagemetDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	 	background-color:#CCC !important;
	 	/*width:100% !important;*/
	}
	#demoAssetUnderManagemetDrillDown_wrapper{
	 	border: 1px solid #CCC !important;
	 	border-right: 1px solid #CCC !important;
	}
	#demoAssetUnderManagemetDrillDown_wrapper tbody tr td{
 	border: 1px solid #CCC !important;
	}
	#demoAssetUnderManagemetDrillDown_wrapper tbody tr.even {
	    background-color: #f0f0f2 !important;
	}
	#demoAssetUnderManagemetDrillDown table.gridView tbody th, table.gridView tbody td{
		padding:2px 10px !important;
	}
</style>
</div>
</div>
<%}%>