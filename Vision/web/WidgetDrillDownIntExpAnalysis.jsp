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
	String yearMonth = (String)session.getAttribute("dateFmtD_MONYYYY");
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
	String finTotalVar="";
	BigDecimal total = new BigDecimal(0);  // Succeeds
	BigDecimal totalExp = new BigDecimal(0);  // Succeeds
	BigDecimal totalVar = new BigDecimal(0);  // Succeeds
	BigDecimal totalExp4 = new BigDecimal(0);  // Succeeds
	String finTotalExp4="";
	BigDecimal varTotal = new BigDecimal(0);  // Succeeds
%>
<%if(RecCount>0){%>	
<div class="slidingDiv" style="display: block;width:auto;">
	<div id="panel2_header" class="widget-head">
	<div>
		<a class="ui-link" title="Click to close" onclick="closeDrillDownPanel();" href="#">
			<i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3; margin-right: 4px;"></i>
		</a>
	</div>	
		<div id="widget-head-content" class="panel2_content">Int Exp Analysis (MTD)</div>
	</div>
	<table width="95" style=" margin: 0px auto; text-align: right; width: 95%;">
	<thead>
 	<tr>
		<td align="right" style="color: rgb(38, 188, 242); background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 95%;" colspan="5"><%=scaling%>
		</td>
		</tr>
		</thead>
	</table>
<div id="dDrillDown">
 <table class="gridView" id="demo4DrillDown" style="cursor:hand !important;" width="100%">
 	<thead>
 		<tr>
 	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="visionOUC" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><%=yearMonth%> (<message:message code="mtd" />)</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="budget" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="variance" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="var" /> %</th>
 		</tr>
 	</thead>
 	<tbody>
	 	 <%

			NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
		 	 for (Ctr = 0; Ctr < arrListMain.size()-1; Ctr++){
		        widgetVb = (ReportStgVb) arrListMain.get(Ctr);
		        	if(ValidationUtil.isValid(widgetVb.getDataColumn2())){
		        if(!widgetVb.getDataColumn2().contains("#")){
			        String mtd4=widgetVb.getDataColumn2().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total= total.add(catSumMtd);
					  finTotal=  formatter.format(total);
					  if("0".equalsIgnoreCase(finTotal)){
						  finTotal="0.00";  
						  }
		        	}
		        }else{widgetVb.setDataColumn2("");}
	     	 if(ValidationUtil.isValid(widgetVb.getDataColumn4())){
	     	   	if(!widgetVb.getDataColumn4().contains("#")){
			        String mtd4=widgetVb.getDataColumn4().trim();

					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));

					totalExp= totalExp.add(catSumMtd);

					finTotalExp=  formatter.format(totalExp);

					if("0".equalsIgnoreCase(finTotalExp)){

						finTotalExp="0.00";  
						  }
	     		  }
		        }else{widgetVb.setDataColumn4("");}


if(ValidationUtil.isValid(widgetVb.getDataColumn5())){	     	  
		if(!widgetVb.getDataColumn5().contains("#")){
	     		        String mtd4=widgetVb.getDataColumn5().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalVar= totalVar.add(catSumMtd);
					finTotalVar=  formatter.format(totalVar);
					if("0".equalsIgnoreCase(finTotalVar)){
						finTotalVar="0.00";  
						  }
	     		 }
		        }else{widgetVb.setDataColumn5("");}

if(ValidationUtil.isValid(widgetVb.getDataColumn3())){
		      if(!widgetVb.getDataColumn3().contains("#")){
		    	        String mtd4=widgetVb.getDataColumn3().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					totalExp4= totalExp4.add(catSumMtd);
					finTotalExp4=  formatter.format(totalExp4);
					if("0".equalsIgnoreCase(finTotalExp4)){
						finTotalExp4="0.00";  
					  }
		    	  }
	       	   } else{widgetVb.setDataColumn3("");}

     	  
	     %>
	     <tr <%if((Ctr==4) || (Ctr==9)){%>  id="ExpDrillDown<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	         <td style="border-right:1px solid #99BAE3;text-align:left !important;"><%=widgetVb.getDataColumn1()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn2()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn4()%></td>
		     <td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn5()%></td>
		     <td style="text-align:right !important;border-right:1px solid #99BAE3;"><%=widgetVb.getDataColumn3()%></td>
		 </tr>
		 <%}	

			
BigDecimal res = new BigDecimal(100);	
BigDecimal divVal1= new BigDecimal(1);	
BigDecimal resF = new BigDecimal(0);	
BigDecimal cnt = new BigDecimal(RecCount);
if(ValidationUtil.isValid(totalVar) && ValidationUtil.isValid(totalExp) ){
        if (totalVar.compareTo(resF) != 0 && totalExp.compareTo(resF)!=0) {

	       		varTotal=totalVar.divide(totalExp,5,RoundingMode.HALF_UP); 
	resF=varTotal.multiply(res);
resF = resF.divide(divVal1,2,RoundingMode.HALF_UP);
}
if (totalExp.compareTo(resF) == 0) {

BigDecimal res1 = new BigDecimal("100.00");	
resF=res1;
}
}
 
%>
		 <tr>
	     	 <td style="border-right:1px solid #99BAE3;text-align:left !important;font-weight:bold;"><message:message code="total" /></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #008ee4 !important;"><%=finTotal%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #008ee4 !important;"><%=finTotalExp%></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #008ee4 !important;"><%=finTotalVar%></td>
<td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #008ee4 !important;"><%=resF%></td>
	

 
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
#demo4DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead
{
 	background-color:#DCE6F2 !important;
 	/*border: 1px solid #99BAE3 !important;*/
}
#demo4DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
 	background-color:#DCE6F2 !important;
 	background-image: none !important;
}
#demo4DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#DCE6F2 !important;
 	width:100% !important;
}
#demo4DrillDown_wrapper{
 	border: 1px solid #99BAE3 !important;
 	border-right: 1px solid #99BAE3 !important;
}
#demo4DrillDown table.gridView tbody th, table.gridView tbody td{
	padding:2px 10px !important;
}
#lightcontent{
	max-width:70% !important;
	width:70% !important;
}
</style>
</div>
</div>
<%}%>