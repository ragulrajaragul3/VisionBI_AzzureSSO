<%@page import="java.math.RoundingMode"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="java.math.BigDecimal"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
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
	String finTotalExp0="";
	BigDecimal totalExp0 = new BigDecimal(0);  // Succeeds
	String finTotalExp="";
	BigDecimal totalExp = new BigDecimal(0);  // Succeeds
	String finTotalExp1="";
	BigDecimal totalExp1 = new BigDecimal(0);  // Succeeds
	String finTotalExp2="";
	BigDecimal totalExp2 = new BigDecimal(0);  // Succeeds
	String finTotalExpEop="";
	BigDecimal totalExpEop = new BigDecimal(0);  // Succeeds
	String finTotalExpVar="";
	BigDecimal totalExpVar = new BigDecimal(0);  // Succeeds
	String finTotalVar="";
	BigDecimal totalVar = new BigDecimal(0);  // Succeeds
	BigDecimal varTotal = new BigDecimal(0);  // Succeeds
%>
<%if(RecCount>0){%>	
	
<div class="slidingDiv" style="display: block;width:auto;">
<div id="panel2_header" class="widget-head">
	<div>
		<a class="ui-link" title="Click to close" onclick="closeCustomerLiabilityDrillDown();" href="#">
			<i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3; margin-right: 4px;"></i>
		</a>
	</div>	
		<div id="widget-head-content" class="panel2_content">Customer Liability Analysis</div>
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
 <table class="gridView" id="demoCustomerLiabilityDrillDown" style="cursor:hand !important;" width="60%">
 	<thead>
 		<tr>
 		 	<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="product" /></th>
 		 	<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="eopBalance" /></th>
 		 	<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="averageBalance" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="interestExpActual" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="interestExpBudget" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="variance" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="var" /> %</th>
 		</tr>
 	</thead>
 	<tbody>
	 	 <% 
			NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
	 	 	for (Ctr = 0; Ctr < arrListMain.size()-1; Ctr++){
	     	   widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	     	   
	     	  if(!widgetVb.getCaptionColumn2().contains("#")){
	     		 if(ValidationUtil.isValid(widgetVb.getCaptionColumn2())){
			        String mtd4=widgetVb.getCaptionColumn2().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalExpEop= totalExpEop.add(catSumMtd);
					finTotalExpEop=  formatter.format(totalExpEop);
					if("0".equalsIgnoreCase(finTotalExpEop)){
						finTotalExpEop="0.00";  
					  }
	     		 }
				}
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
	     	  
	     	  if(!widgetVb.getCaptionColumn4().contains("#")){
	     		 if(ValidationUtil.isValid(widgetVb.getCaptionColumn4())){  
	     		  String mtd4=widgetVb.getCaptionColumn4().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalExp2= totalExp2.add(catSumMtd);
					finTotalExp2=  formatter.format(totalExp2);
					if("0".equalsIgnoreCase(finTotalExp2)){
						finTotalExp2="0.00";  
					  }
					}
		        }
	     	 if(!widgetVb.getCaptionColumn5().contains("#")){
	     		if(ValidationUtil.isValid(widgetVb.getCaptionColumn5())){
			        String mtd4=widgetVb.getCaptionColumn5().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalExp0= totalExp0.add(catSumMtd);
					finTotalExp0=  formatter.format(totalExp0);
					if("0".equalsIgnoreCase(finTotalExp)){
						finTotalExp="0.00";  
					  }
					}
		        }
		       if(!widgetVb.getCaptionColumn6().contains("#")){
		    	   if(ValidationUtil.isValid(widgetVb.getCaptionColumn6())){ 
		    	   String mtd4=widgetVb.getCaptionColumn6().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalExpVar= totalExpVar.add(catSumMtd);
					finTotalExpVar=  formatter.format(totalExpVar);
					if("0".equalsIgnoreCase(finTotalExpVar)){
						finTotalExpVar="0.00";  
					  }
		    	   }
		        }
		       if(!widgetVb.getDataColumn1().contains("#")){
		    	   if(ValidationUtil.isValid(widgetVb.getDataColumn1())){ 
		    	   String mtd4=widgetVb.getDataColumn1().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalVar= totalVar.add(catSumMtd);
					finTotalVar=  formatter.format(totalVar);
					if("0".equalsIgnoreCase(finTotalVar)){
						finTotalVar="0.00";  
					  }
		    	   }
		        }
	     %>
	     <tr <%if((Ctr==4) || (Ctr==9)){%>  id="ExpAssetDrillDown<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	     	 <td style="border-right:1px solid #99BAE3;text-align:left !important;"><%=widgetVb.getCaptionColumn1()%></td>
	     	 <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getCaptionColumn2()%></td>
	     	 <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getCaptionColumn3()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getCaptionColumn4()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getCaptionColumn5()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getCaptionColumn6()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn1()%></td>
		 </tr>
		 <%}
		 	
	 	BigDecimal total2111 = new BigDecimal(0);
	 	BigDecimal ccc = new BigDecimal(0);
BigDecimal res = new BigDecimal(100);
BigDecimal divVal1 = new BigDecimal(1);
BigDecimal resF = new BigDecimal(0);
		 total2111 = totalExp2.subtract(totalExp0);

      	 ccc = total2111.divide(totalExp0,5,RoundingMode.HALF_UP);
	resF=ccc.multiply(res);
resF = resF.divide(divVal1,2,RoundingMode.HALF_UP);

		 %>

		  <tr>
	     	 <td style="border-right:1px solid #000;text-align:left !important;font-weight:bold;"><message:message code="total" /></td>
	     	 <td style="border-right:1px solid #000;text-align:right !important;font-weight:bold !important;color: #008EE4 !important;"><%=finTotalExpEop%></td>
	         <td style="border-right:1px solid #000;text-align:right !important;font-weight:bold !important;color: #008EE4 !important;"><%=finTotalExp%></td>
	         <td style="border-right:1px solid #000;text-align:right !important;font-weight:bold !important;color: #008EE4 !important;"><%=finTotalExp2%></td>
	         <td style="border-right:1px solid #000;text-align:right !important;font-weight:bold !important;color: #008EE4 !important;"><%=finTotalExp0%></td>
	          <td style="border-right:1px solid #000;text-align:right !important;font-weight:bold !important;color: #008EE4 !important;"><%=finTotalExpVar%></td>
	          <td style="border-right:1px solid #000;text-align:right !important;font-weight:bold !important;color: #008EE4 !important;"><%=resF%></td>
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
#demoCustomerLiabilityDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead
{
 	background-color:#CCC !important;
}
#demoCustomerLiabilityDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
 	background-color:#008EE4 !important;
 	background-image: none !important;
}
#demoCustomerLiabilityDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#CCC !important;
}
#demoCustomerLiabilityDrillDown_wrapper{
 	border: 1px solid #CCC !important;
 	border-right: 1px solid #CCC !important;
}
#demoCustomerLiabilityDrillDown_wrapper tbody tr td{
		border: 1px solid #CCC !important;
}
#demoCustomerLiabilityDrillDown_wrapper tbody tr.even {
    background-color: #f0f0f2 !important;
}
#demoCustomerLiabilityDrillDown table.gridView tbody th, table.gridView tbody td{
	padding:2px 10px !important;
}
</style>
</div>
</div>
<%}%>