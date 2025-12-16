<%@page import="com.vision.vb.WidgetVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	int RecCount=0;
	int Ctr =0;
  	ArrayList arrListMain  = null;
  	ReportStgVb arrListwidgetReport = null;
  	HttpSession httpses  = request.getSession();
	ReportStgVb widgetVb = null;
	WidgetVb widgetDateVb = null;
	ArrayList<WidgetVb> dateArray =null;
	String widgetId="";
	if(request.getAttribute("pageLoadValues")!=null){
		List list = (ArrayList)request.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			dateArray = (ArrayList) list.get(0);
			arrListMain = (ArrayList) list.get(1);
		}		
		//arrListMain = (ArrayList)request.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size()>0){
			RecCount=arrListMain.size();
		}
	}
%>
<%if(RecCount>0){%>
<div id="dddd">
<table width="100%"  class="intFundedCls"  style=" margin: 0px !important; text-align: right; width: 91%;">
	<thead>
 		<tr>
			<td align="right" style="color: #A85126 ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 100%;" colspan="4"><message:message code="inThousands" />
		</td>
		</tr>
		</thead>
	</table>
  <table class="gridView" id="demoFundedAssetIncome" style="cursor:hand !important;margin: auto; text-align: center;" width="82%" >
 	<thead>
 		<tr>
	 		<th  class="ui-state-default" style="text-align:center !important;"><message:message code="mgtLines" /></th>
	 		<% for (Ctr = 0; Ctr < 1; Ctr++){
      			  widgetVb = (ReportStgVb) arrListMain.get(Ctr);
   			 %>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="actual" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="budget" /></th>
	 		<%}%>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="var"/> %</th>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="ytd"/> <message:message code="income"/></th>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="projection"/></th>
	 		<th  class="ui-state-default" style="text-align:center !important;"><message:message code="budget" /></th>
	 		<th  class="ui-state-default" style="text-align:center !important;"><message:message code="better"/>/(<message:message code="worse"/>)</th>
	 		<th  class="ui-state-default" style="text-align:center !important;"><message:message code="better"/>/(<message:message code="worse"/>) %</th>
 		</tr>
 	</thead>
 	<tbody>
 	 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
			  widgetVb = (ReportStgVb) arrListMain.get(Ctr);
    %>
     <tr <%if("Total Funded Asset".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Funded".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Financing".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  id="DailyAsset" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	     <td  <%if("Total Funded Asset".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Funded".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Financing".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:left !important;" <%}else{%>  style="cursor:pointer;text-align:left !important;" <%}%>><%=widgetVb.getDataColumn1()%></td>
	     <td  <%if("Total Funded Asset".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Funded".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Financing".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;"  <%}else{%>  style="text-align:right !important;cursor:pointer;"  <%}%>><%=widgetVb.getDataColumn2()%></td>
	     <td  <%if("Total Funded Asset".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Funded".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Financing".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;" <%}else{%>  style="text-align:right !important;cursor:pointer;"  <%}%>><%=widgetVb.getDataColumn3()%></td>
	     <td  <%if("Total Funded Asset".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Funded".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Financing".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;cursor:none !important;" <%}else{%>  style="text-align:right !important;cursor:pointer;" <%}%>><%=widgetVb.getDataColumn4()%>%</td>
	     <td  <%if("Total Funded Asset".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Funded".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Financing".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;" <%}else{%>  style="text-align:right !important;cursor:pointer;"  <%}%>><%=widgetVb.getDataColumn5()%></td>
	     <td  <%if("Total Funded Asset".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Funded".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Financing".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;" <%}else{%>  style="text-align:right !important;cursor:pointer;"  <%}%>><%=widgetVb.getDataColumn6()%></td>
	     <td  <%if("Total Funded Asset".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Funded".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Financing".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;" <%}else{%>  style="text-align:right !important;cursor:pointer;"  <%}%>><%=widgetVb.getDataColumn7()%></td>
	     <td  <%if("Total Funded Asset".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Funded".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Financing".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;" <%}else{%>  style="text-align:right !important;cursor:pointer;"  <%}%>><%=widgetVb.getDataColumn8()%></td>
	     <td  <%if("Total Funded Asset".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Funded".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Financing".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;cursor:none !important;" <%}else{%>  style="text-align:right !important;cursor:pointer;" <%}%>><%=widgetVb.getDataColumn9()%>%</td>
	 </tr>
	  <%}%>
 	</tbody>
 	</table>
<style type="text/css">
.white_overlaycontent{
	margin:0 auto !important;
}
.wowwindow-controlbar{
	width:100% !important;
	padding:0px !important;
}
.wowwindow-title{
	margin-left:5px;
}
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#tbcon{
   color: #e3853a;
   float: right;
}
#Exp4 > td,#Exp9 > td{
	cursor:none !important;
}
#Exp4{
	border-bottom:4px solid #DCE6F2 !important;
	color:#01B0F0 !important;
	font-weight:bold !important;
	cursor:none !important;
}
#Exp9{
	border-bottom:4px solid #DCE6F2 !important;
	color:#FF2A2A !important;
	font-weight:bold !important;
	cursor:none !important;
}
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
 }
#demoFundedAssetIncome_wrapper{
 	 border-right:1px solid rgb(36,64,98) !important;
 	 font-size: 12px !important;
 }
 #demoFundedAssetIncome_wrapper > .dataTables_scroll {
  border-bottom:1px solid rgb(36,64,98) !important;
 }
#demoFundedAssetIncome_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:rgb(36,64,98) !important;
	background-image: none !important;
	/* border: 1px solid white !important; */
	color:white !important;
}
#DailyAsset{
    border-bottom:1px solid rgb(36,64,98) !important;
    color:#A85126 !important;
    font-weight:bold !important;
}
#demoFundedAssetIncome_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid rgb(36,64,98) !important;
}
#demoFundedAssetIncome_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:rgb(36,64,98) !important;
}
#demoFundedAssetIncome_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:rgb(36,64,98) !important;
 	width:100% !important;
}
#demoFundedAssetIncome_wrapper{
 	width:82% !important;
}
#demoFundedAssetIncomeDrillDown tbody tr td{
 	border: 1px solid #CCC !important;
 	font-size:11px !important;
 	padding: 3px;
}

#demoFundedAssetIncome tbody tr td{
 	border: 1px solid #CCC !important;
 	font-size:11px !important;
 	padding: 3px;
}
#demoFundedAssetIncomeDrillDown tbody tr.even {
    background-color: #f0f0f2 !important;
}
#commonOverlay{
	opacity:0.6 !important;
}
.slidingDiv{
	border:none !important;
	box-shadow: 5px 7px 0 0 #cccccc;
}
.grower {width:0; height:0; background:red; position:absolute; top:150px; left:150px;opacity: 0}
#dddd > table#demoFundedAssetIncome{ 
border:1px solid rgb(36,64,98);
}
#dddd > table#demoFundedAssetIncome thead th{
    background: rgb(36,64,98) !important;
} 
#demoFundedAssetIncomeDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	    padding-left: 0px !important;
}
#spanFunded{
	font-size: 12px !important;
    color: #B03060;
}
</style>
</div>
$$$$$ <span id="spanFunded"><message:message code="businessDate" /> : </span><select name="businessDate" id="lstbusinessDate" style="width:189px;" class='chosen-select' onChange='fundedAssetIncome(this);'>
	      	 <option value="-1"><message:message code="select" /></option>
	      		<% for (Ctr = 0; Ctr < dateArray.size(); Ctr++){
					widgetDateVb = (WidgetVb) dateArray.get(Ctr);
				%>
					<option value = "<%=widgetDateVb.getBusinessDate()%>" >  <%=widgetDateVb.getBusinessDate().trim()%></option>
				<%}%>
			</select>
<%}%>
