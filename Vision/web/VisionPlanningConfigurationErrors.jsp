<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.VisionPlanningConfigurationVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount = 0; 
	int i=0;
	 AlphaSubTabVb alphaTabVb=null; 
    HttpSession httpses = request.getSession();
	VisionPlanningConfigurationVb vObjTemp = null;
	VisionPlanningConfigurationVb visionPlanningConfigurationVb = new VisionPlanningConfigurationVb(); 
	ExceptionCode exceptionCode= null;
	VisionPlanningConfigurationVb vObjMain   = null;
	ArrayList<AlphaSubTabVb> dataSourceArrayC = null;
	ArrayList<VisionPlanningConfigurationVb> arrListMain = null;
	VisionPlanningConfigurationVb arrListMain1 = null;
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			dataSourceArrayC = (ArrayList) list.get(2);
		}
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain != null){
			intRecCount = arrListMain.size();
		}
		vObjTemp = (VisionPlanningConfigurationVb)exceptionCode.getOtherInfo();
	}
	int intDisplaySize     = 20;
	%>
<script>
$( "#lightcontentSelection" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
function fnCloseSel(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}
</script>
<div class="wowwindow-controlbar">
	<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="fnCloseSel();" ></div>
		<span class="wowwindow-title"><message:message code="visionPlanningConfigurationErrors" /></span>
	</div>
	<div class="slidingDivSelection" style="display: block;width: 100% !important;height: 100%;position: 5px;overflow: auto;border:none !important;padding-top: 0px;padding-bottom: 0px">
	<form action="post">
		<table border="0" id="tableID" width="30%" cellpadding="0"	cellspacing="1" style="padding-bottom:10px">
			<tbody>
				<tr>
					<td nowrap><message:message code="year"/></td><td nowrap style="color: #29abe1" style ="padding-bottom: 10px">&nbsp;&nbsp;&nbsp;<%=vObjTemp.getYear()%></td>
				</tr>
				<tr>
					<td id="tdID" nowrap style ="padding-bottom: 0px"><message:message code="dataSource"/></td><td id="tdID" nowrap style="color: #29abe1" style ="padding-bottom: 10px">&nbsp;&nbsp;
						<%for (AlphaSubTabVb alphaSubTabVb: dataSourceArrayC){
						if (vObjTemp.getDataSource().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){
							%><%=alphaSubTabVb.getDescription().trim()%>
						<%}}%>
					</td>			
				</tr>
				</tbody>
		</table>
	</form>
	 <table class="display1" id="gridtableID" width="97%" style="table-layout: fixed;margin-bottom:10px; overflow: hidden;">
		<colgroup>
	        <col width="35px">
	        <col width="200px">
	     </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="type" /></th>
		        <th class="ui-state-default" nowrap><message:message code="errorDescription" /></th>
                </tr>
            </thead>	       
	       
			<tbody>
			<%if (intRecCount >= 1){
				int Ctr=0;
				 for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
					 vObjMain = (VisionPlanningConfigurationVb) arrListMain.get(Ctr);
				i++;
				%>
		 <tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<td id="t" style="text-align:center;">
				<a id="aID" title="<%=vObjMain.getErrorDescription()%>"><img style="text-align: center;" height="15px" width="15px" src="images/Error.gif"></a>
				</td>
				<td id="t">
					<a id="aID" title="<%=vObjMain.getErrorDescription()%>"><%=vObjMain.getErrorDescription()%></a>
				</td>
			</tr>	
			<% /* Ctr++; */ }%>
					
			<%}else{
				i = i+2;
				%>
			
		<tr style="height: 22px !important">
		 <td width="100%" colspan=2 align=center style="color:red;text-align:center;"></td>
		</tr>
		<%}%>
		
		<!-- For Grid -->
		<%if(intRecCount<15){
		  //i = i+2;
 			 for(; i<=15; i++){%>
		  	<tr <%if(i%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		  	<td id="t">&nbsp;</td>
		    <td id="t">&nbsp;</td>
		   </tr>
		 <%}
		  } %>
		</tbody>
      </table>
</div>
       
<script type="text/javascript">
	var recordSize = <%=intRecCount%>;
	if(recordSize<=20){
		var height1= (parseInt(recordSize)*20);
		$('#similarresults').css('height',height1);
	}else{
		$('#similarresults').css('height',500);
	}
</script>
