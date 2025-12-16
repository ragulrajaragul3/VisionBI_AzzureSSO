<%@page import="com.vision.vb.FinAdjDetailsVb"%>
<%@page import="com.vision.vb.FinAdjHeadersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.FinAdjOffsetsVb"%>
<%@page import="com.vision.vb.FinAdjPostingsVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.FinAdjOffsetsVb"%>
<%@page import="com.vision.vb.FinAdjValidationErrorsVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<script src="js/jquery-ui.js"></script>
<%	/* JSP Variables Initialisation */
	int intRecCount = 0;
	FinAdjHeadersVb vObjMain = null;
	ExceptionCode exceptionCode= null;
	ArrayList finAdjHeaders = new ArrayList();
	ArrayList finAdjDetails = new ArrayList();
	ArrayList finAdjPostings = new ArrayList();
	ArrayList finAdjMisc = new ArrayList();
	FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
	  
	if (request.getAttribute("finDlyHeaderErrorList") != null){
		ArrayList  tempAC= (ArrayList) request.getAttribute("finDlyHeaderErrorList");
		finAdjHeaders = (ArrayList)tempAC.get(0);
		finAdjDetails = (ArrayList)tempAC.get(1);
		finAdjPostings = (ArrayList)tempAC.get(2);
		finAdjMisc = (ArrayList)tempAC.get(3);
	}
	%><%--
--%>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
function lightclosereview(){
	document.getElementById('lightcontentSelection').style.display = "none";
	document.getElementById('fadecontentSelection').style.display = "none";	
}
</script>
<div class="wowwindow-controlbar">
	<div class="x-tool x-tool-toggle x-tool-collapse-west" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" title="<message:message code="clickToClose"/>" onClick="lightclosereview();" ></div>
	<span class="wowwindow-title"><message:message code="finAdjValidationErrors" /></span>
	</div>
	
	<div class="slidingDivSelection" style="width:100%;display: block;background-color:white;border:none">
	<%if (finAdjHeaders !=null && finAdjHeaders.size() > 0){%>
	<div align="center" style="padding-bottom:7px;">
	<label style="font-weight:bold;color: #29ABE1 !important">Fin Adj Headers</label>
	</div>
	 <table class="display1" id="gridtableID"  style="width:96%;table-layout: fixed; overflow: hidden;">
		<colgroup>
	        <col width="15px">
	        <col width="200px">
	     </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="type" /></th>
		        <th class="ui-state-default" nowrap><message:message code="errorDescription" /></th>
                </tr>
            </thead>	       
	       
			<tbody>
			<%if (finAdjHeaders !=null && finAdjHeaders.size() > 0){
				for(int ctr1=0;ctr1 < finAdjHeaders.size();ctr1++){
				FinAdjValidationErrorsVb finAdjValidationErrorsVb = (FinAdjValidationErrorsVb)finAdjHeaders.get(ctr1);%> 
				<tr style="height: 22px !important">				
					<%if(finAdjValidationErrorsVb.getSeverity() != "W"){%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getSeverity()%>"><img style="text-align: center;" height="15px" width="15px" src="images/Error.gif"></a>
					</td>
					<%}else{%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getSeverity()%>"><img style="text-align: center;" height="15px" width="15px" src="images/warning.gif"></a>
					</td>
					<%}%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getErrorDesc()%>"><%=finAdjValidationErrorsVb.getErrorDesc()%></a>
					</td>
				</tr>			
			<%}%>		
			<%}else{%>
		<tr style="height: 22px !important">
		 <td width="100%" colspan=2 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
		<%}%>
		</tbody>
      </table>
      <%}if(finAdjDetails !=null && finAdjDetails.size() > 0){%>
      <div align="center" style="padding-bottom:7px;padding-top: 7px;">
      <label style="font-weight:bold;padding-bottom:7px;padding-top:7px;color: #29ABE1 !important">Fin Adj Details</label>
      </div>
      <table class="display1" id="gridtableID"  style="width:96%;table-layout: fixed; overflow: hidden;">
		<colgroup>
	        <col width="15px">
	        <col width="40px">
	        <col width="200px">
	     </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="type" /></th>
				<th class="ui-state-default" nowrap><message:message code="adjId" /></th>
		        <th class="ui-state-default" nowrap><message:message code="errorDescription" /></th>
                </tr>
            </thead>	       
	       
			<tbody>
			<%if (finAdjHeaders !=null && finAdjDetails.size() > 0){
				for(int ctr1=0;ctr1 < finAdjDetails.size();ctr1++){
				FinAdjValidationErrorsVb finAdjValidationErrorsVb = (FinAdjValidationErrorsVb)finAdjDetails.get(ctr1);%> 
				<tr style="height: 22px !important">				
					<%if(finAdjValidationErrorsVb.getSeverity() != "W"){%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getSeverity()%>"><img style="text-align: center;" height="15px" width="15px" src="images/Error.gif"></a>
					</td>
					<%}else{%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getSeverity()%>"><img style="text-align: center;" height="15px" width="15px" src="images/warning.gif"></a>
					</td>
					<%}%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getAdjId()%>"><%=finAdjValidationErrorsVb.getAdjId()%></a>
					</td>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getErrorDesc()%>"><%=finAdjValidationErrorsVb.getErrorDesc()%></a>
					</td>
				</tr>			
			<%}%>		
			<%}else{%>
		<tr style="height: 22px !important">
		 <td width="100%" colspan=2 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
		<%}%>
		</tbody>
      </table>
      <%}%>
      <%if(finAdjPostings !=null && finAdjPostings.size() > 0){%>
      <div align="center" style="padding-bottom:7px;padding-top: 7px;">
      <label style="font-weight:bold;padding-bottom:7px;padding-top:7px;color: #29ABE1 !important">Fin Adj Postings</label>
      </div>
      <table class="display1" id="gridtableID"  style="width:96%;table-layout: fixed; overflow: hidden;">
		<colgroup>
	        <col width="20px">
	        <col width="30px">
	        <col width="45px">
	        <col width="200px">
	     </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="type" /></th>
				<th class="ui-state-default" nowrap><message:message code="adjId" /></th>
				<th class="ui-state-default" nowrap><message:message code="sequenceFA" /></th>
		        <th class="ui-state-default" nowrap><message:message code="errorDescription" /></th>
                </tr>
            </thead>	       
			<tbody>
			<%if (finAdjPostings !=null && finAdjPostings.size() > 0){
				for(int ctr1=0;ctr1 < finAdjPostings.size();ctr1++){
				FinAdjValidationErrorsVb finAdjValidationErrorsVb = (FinAdjValidationErrorsVb)finAdjPostings.get(ctr1);%> 
				<tr style="height: 22px !important">				
					<%if(finAdjValidationErrorsVb.getSeverity() != "W"){%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getSeverity()%>"><img style="text-align: center;" height="15px" width="15px" src="images/Error.gif"></a>
					</td>
					<%}else{%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getSeverity()%>"><img style="text-align: center;" height="15px" width="15px" src="images/warning.gif"></a>
					</td>
					<%}%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getAdjId()%>"><%=finAdjValidationErrorsVb.getAdjId()%></a>
					</td>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getSequenceFa()%>"><%=finAdjValidationErrorsVb.getSequenceFa()%></a>
					</td>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getErrorDesc()%>"><%=finAdjValidationErrorsVb.getErrorDesc()%></a>
					</td>
				</tr>			
			<%}%>		
			<%}else{%>
		<tr style="height: 22px !important">
		 <td width="100%" colspan=2 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
		<%}%>
		</tbody>
      </table>
      <%}%>
       <%if(finAdjMisc !=null && finAdjMisc.size() > 0){%>
       <div align="center" style="padding-bottom:7px;padding-top: 7px;">
      <label style="font-weight:bold;padding-bottom:7px;padding-top:7px;color: #29ABE1 !important">Miscellaneous Errors</label>
      </div>
      <table class="display1" id="gridtableID"  style="width:96%;table-layout: fixed; overflow: hidden;">
		<colgroup>
	        <col width="15px">
	        <col width="30px">
	        <col width="30px">
	        <col width="200px">
	     </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="type" /></th>
				<th class="ui-state-default" nowrap><message:message code="adjId" /></th>
				<th class="ui-state-default" nowrap><message:message code="sequenceFA" /></th>
		        <th class="ui-state-default" nowrap><message:message code="errorDescription" /></th>
                </tr>
            </thead>	       
			<tbody>
			<%if (finAdjMisc !=null && finAdjMisc.size() > 0){
				for(int ctr1=0;ctr1 < finAdjMisc.size();ctr1++){
				FinAdjValidationErrorsVb finAdjValidationErrorsVb = (FinAdjValidationErrorsVb)finAdjMisc.get(ctr1);%> 
				<tr style="height: 22px !important">				
					<%if(finAdjValidationErrorsVb.getSeverity() != "W"){%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getSeverity()%>"><img style="text-align: center;" height="15px" width="15px" src="images/Error.gif"></a>
					</td>
					<%}else{%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getSeverity()%>"><img style="text-align: center;" height="15px" width="15px" src="images/warning.gif"></a>
					</td>
					<%}%>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getAdjId()%>"><%=finAdjValidationErrorsVb.getAdjId()%></a>
					</td>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getSequenceFa()%>"><%=finAdjValidationErrorsVb.getSequenceFa()%></a>
					</td>
					<td id="t">
						<a id="aID" title="<%=finAdjValidationErrorsVb.getErrorDesc()%>"><%=finAdjValidationErrorsVb.getErrorDesc()%></a>
					</td>
				</tr>			
			<%}%>		
			<%}else{%>
		<tr style="height: 22px !important">
		 <td width="100%" colspan=2 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
		<%}%>
		</tbody>
      </table>
      <%}%>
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
