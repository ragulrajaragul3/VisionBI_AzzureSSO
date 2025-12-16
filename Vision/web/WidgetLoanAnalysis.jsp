<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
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

<div id="dddd" style="width:100%;">

	<table id="loa" style="width:80%;">
	    <tbody>
	    <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
	        widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	    %>
	    <%if(Ctr==1 || Ctr==3){%>
	    	<tr><td class="loanetd" style="padding:2px !important;">&nbsp;</td><td style="padding:2px !important;">&nbsp;</td></tr>
	    <%}%>
	    <tr class="loantr">
			<td style="text-align:left !important;color:rgb(128,0,0);"><%=widgetVb.getDataColumn1()%></td>
	    	<%if(widgetVb.getDataColumn2()==null){%>
	    	  	<td style="text-align:right !important;color:rgb(66,51,36);font-weight:bold !important;">0</td>
	    	<%}else{ %>
	 	    	<td style="text-align:right !important;color:rgb(66,51,36);font-weight:bold !important;"><%=widgetVb.getDataColumn2()%></td>
	    	<%}%>
		 </tr>
		 <%}%>
		 </tbody>
	 </table>
 
</div>
<style type="text/css">
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#loa{
	margin-left:auto;
	margin-right:auto;
	border-collapse:collapse;
}
#loa td{
 	border:none;
 	padding:5px;
}
.loantr{
	background-color:rgb(233,224,215);
	font-size:14px !important;
}
</style>
<%}%>