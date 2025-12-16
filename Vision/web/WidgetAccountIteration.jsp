<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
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
	if(request.getAttribute("pageLoadValues") != null){
		arrListMain = (ArrayList)request.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size()>0){
			RecCount=arrListMain.size();
		}	
	}
%>
<%if(RecCount>0){%>
		
<div id="dddd">

 <div id="table-example-1-wrapper">

	<table id="table-example-1" style="width:80%;">
	   <thead>
		 <tr style="border-bottom: 1px solid #EAEAEA;">
		   	 <th rowspan="2" style="color:#000;"><message:message code="product" /></th>
		   	 <%for (Ctr = 0; Ctr < 1; Ctr++){ 
	      		  widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	      			String first= widgetVb.getDataColumn1().split("-")[1];
	      			String second=widgetVb.getDataColumn1().split("-")[2];
	      			String third=first+"-"+second;
	        %>
		     <th colspan="2" style="color:#000; border-right: 1px solid #abe9fc; border-left: 1px solid #abe9fc;"><%=widgetVb.getDataColumn1()%></th>
		     <th colspan="2" style="color:#000;"><%=third%> (<message:message code="mtd" />)</th>
		      <% }%>
		    </tr>
		     <tr>
			     <th style="color:#575757;border-left: 1px solid #abe9fc; border-right: 1px solid #EAEAEA;"><message:message code="opened" /></th>
			     <th style="color:#575757; border-right: 1px solid #abe9fc;"><message:message code="closed" /></th>
			     <th style="color:#575757;">Opened</th>
			     <th style="color:#575757;border-left: 1px solid #EAEAEA;"><message:message code="closed" /></th>
		    </tr>
	    </thead>
	    <tbody>
	    <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
	        widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	    %>
	    <tr id="<%=Ctr%>" class="<%=arrListMain.size()-1%>" <%if(arrListMain.size()-1 !=Ctr){%> style="border-bottom:1px solid #29C8F9"<%}%>>
		     <td style="border-left:0px !important;text-align:left;font-weight:bold;color:#575757;"><%=widgetVb.getDataColumn2()%></td>
		     <td style="color:#26BCF2;font-size:18px !imporant;"><%=widgetVb.getDataColumn3()%></td>
		     <td style="border-left: 1px solid #EAEAEA;color:#FB1C1C;font-size:18px !imporant; "><%=widgetVb.getDataColumn4()%></td>
		     <td style="color:#26BCF2;font-size:18px !imporant;"><%=widgetVb.getDataColumn5()%></td>
		     <td style="border-left: 1px solid #EAEAEA;color:#FB1C1C; "><%=widgetVb.getDataColumn6()%></td>
		 </tr>
	    
		 <%}%>
		 </tbody>
	 </table>
 
</div>
</div>
<style type="text/css">
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#table-example-1 { 
  	border-collapse: collapse; 
}
#table-example-1 caption { 
    padding-bottom: 0.5em; 
}
#table-example-1 th, 
#table-example-1 td { 
    padding: 0.5rem 2rem;
}
#table-example-1 td {
    white-space: nowrap;
}
#table-example-1 th { 
    font-weight: bold; 
}
#table-example-1 td { 
    border-left: 1px solid #abe9fc; 
    border-top: 1px solid #abe9fc; 
    vertical-align: top; 
    font-size:18px;
}
#table-example-1 th { 
    padding: 0.5em; 
    vertical-align: middle; 
    text-align: center; 
    font-size:18px !important;
}
#table-example-1 tbody td:first-child::after { 
   content: leader(". "); 
}
#table-example-1-wrapper{
	display: table;
    margin-left: auto;
    margin-right: auto;
}
</style>
<%}%>