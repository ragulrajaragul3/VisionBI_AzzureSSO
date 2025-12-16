<%@page import="com.vision.vb.MgtValidationErrorsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.FinAdjOffsetsVb"%>
<%@page import="com.vision.vb.FinAdjPostingsVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.FinAdjOffsetsVb"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<%	/* JSP Variables Initialisation */
	ExceptionCode exceptionCode= null;
	ArrayList<MgtValidationErrorsVb> mgtHeaders = null;
	ArrayList<MgtValidationErrorsVb> mgtDetails = null;
	ArrayList<MgtValidationErrorsVb> mgtBalances = null;
	ArrayList<MgtValidationErrorsVb> mgtMiscellaneous = null;
	if (request.getAttribute("ValidatiionArrayList") != null){
		ArrayList  tempAC= (ArrayList) request.getAttribute("ValidatiionArrayList");
		mgtHeaders = (ArrayList)tempAC.get(0);
		mgtDetails = (ArrayList)tempAC.get(1);
		mgtBalances = (ArrayList)tempAC.get(2);
		mgtMiscellaneous = (ArrayList)tempAC.get(3);
	}
	%><%--
--%>
<script>
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}
$( "#lightcontentSelection" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="mgtValidationErrors" /></div>	
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;overflow: auto;border:none !important;padding-bottom:0px !important;">
	<%if(mgtHeaders !=null && mgtHeaders.size() > 0){ %>
		<div>
		  <div style="text-align: center;  vertical-align: middle; height: 20px; font-weight: bold;"><label><h><message:message code="mgtHeaders"></message:message></h></label></div>
	 	  <table class="display1" id="gridtableID"  style="width:97%;table-layout: fixed;">
			<colgroup>
		        <col width="5%">
		        <col width="95%">
		     </colgroup>
	            <thead>
	                <tr>
	                	<th class="ui-state-default" nowrap><message:message code="type" /></th>
			        	<th class="ui-state-default" nowrap><message:message code="description" /></th>
	                </tr>
	            </thead>	       
				<tbody>
				<%for(MgtValidationErrorsVb mgtValidationErrorsVb : mgtHeaders){%>
					<tr style="height: 22px !important">
						<td id="t">
							<%if(!"W".equalsIgnoreCase(mgtValidationErrorsVb.getSeverity())){%>
								<a id="aID"><img style="text-align: center;" height="15px" width="15px" src="images/Error.gif"></a>
							<%}else{ %>
								<a id="aID"><img style="text-align: center;" height="15px" width="15px" src="images/Warning.gif"></a>
							<%}%>
					</td>
					<td id="t">
						<a id="aID" title="<%=mgtValidationErrorsVb.getErrorDesc()%>"><%=mgtValidationErrorsVb.getErrorDesc()%></a>
					</td>
				</tr>			
				<%}%>		
			</tbody>
	      </table>
		</div>
	<%}if(mgtDetails !=null && mgtDetails.size() > 0){ %>
		<div>
		  <div style="text-align: center;  vertical-align: middle; height: 30px; padding-top: 20px; font-weight: bold;"><label><message:message code="mgtDetails"></message:message></label></div>
	 	  <table class="display1" id="gridtableID"  style="width:97%;table-layout: fixed;">
			<colgroup>
		        <col width="5%">
		        <col width="5%">
		        <col width="90%">
		     </colgroup>
	            <thead>
	                <tr>
	                	<th class="ui-state-default" nowrap><message:message code="type" /></th>
	                	<th class="ui-state-default" nowrap><message:message code="sequence" /></th>
			        	<th class="ui-state-default" nowrap><message:message code="description" /></th>
	                </tr>
	            </thead>	       
				<tbody>
				<%for(MgtValidationErrorsVb mgtValidationErrorsVb : mgtDetails){%>
					<tr style="height: 22px !important">
						<td id="t">
							<%if(!"W".equalsIgnoreCase(mgtValidationErrorsVb.getSeverity())){%>
								<a id="aID"><img style="text-align: center;" height="15px" width="15px" src="images/Error.gif"></a>
							<%}else{ %>
								<a id="aID"><img style="text-align: center;" height="15px" width="15px" src="images/warning.gif"></a>
							<%}%>
						</td>
						<td id="t">
							<a id="aID"><%=mgtValidationErrorsVb.getMaSequence()%></a>
						</td>						
						<td id="t">
						<a id="aID" title="<%=mgtValidationErrorsVb.getErrorDesc()%>"><%=mgtValidationErrorsVb.getErrorDesc()%></a>
						</td>
					</tr>			
				<%}%>		
			</tbody>
	      </table>
		</div>
	<%}if(mgtBalances !=null && mgtBalances.size() > 0){ %>
		<div>
		  <div style="text-align: center;  vertical-align: middle; height: 30px; padding-top: 20px; font-weight: bold;padding-top:6px""><label><message:message code="mgtBalances"></message:message></label></div>
	 	  <table class="display1" id="gridtableID"  style="width:97%;table-layout: fixed;">
			<colgroup>
		        <col width="5%">
		        <col width="5%">
		        <col width="5%">
		        <col width="55%">
		     </colgroup>
	            <thead>
	                <tr>
	                	<th class="ui-state-default" nowrap><message:message code="type" /></th>
	                	<th class="ui-state-default" nowrap><message:message code="sequence" /></th>
	                	<th class="ui-state-default" nowrap><message:message code="month" /></th>
			        	<th class="ui-state-default" nowrap><message:message code="description" /></th>
	                </tr>
	            </thead>	       
				<tbody>
				<%for(MgtValidationErrorsVb mgtValidationErrorsVb : mgtBalances){%>
					<tr style="height: 22px !important">
						<td id="t">
							<%if(!"W".equalsIgnoreCase(mgtValidationErrorsVb.getSeverity())){%>
								<a id="aID"><img style="text-align: center;" height="15px" width="15px" src="images/Error.gif"></a>
							<%}else{ %>
								<a id="aID"><img style="text-align: center;" height="15px" width="15px" src="images/warning.gif"></a>
							<%}%>
						</td>
						<td id="t">
							<a id="aID"><%=mgtValidationErrorsVb.getMaSequence()%></a>
						</td>
						<td id="t">
							<a id="aID"><%=mgtValidationErrorsVb.getMonth()%></a>
						</td>
						<td id="t">
						<a id="aID" title="<%=mgtValidationErrorsVb.getErrorDesc()%>"><%=mgtValidationErrorsVb.getErrorDesc()%></a>
						</td>
					</tr>			
				<%}%>		
			</tbody>
	      </table>
		</div>
	<%}if(mgtMiscellaneous !=null && mgtMiscellaneous.size() > 0){ %>
		<div>
		  <div style="text-align: center;  vertical-align: middle; height: 30px; padding-top: 20px; font-weight: bold;padding-top:6px""><label><message:message code="miscellaneous"></message:message></label></div>
	 	  <table class="display1" id="gridtableID"  style="width:97%;table-layout: fixed;">
			<colgroup>
		        <col width="5%">
		        <col width="5%">
		        <col width="5%">
		        <col width="55%">
		     </colgroup>
	            <thead>
	                <tr>
	                	<th class="ui-state-default" nowrap><message:message code="type" /></th>
	                	<th class="ui-state-default" nowrap><message:message code="sequence" /></th>
	                	<th class="ui-state-default" nowrap><message:message code="month" /></th>
			        	<th class="ui-state-default" nowrap><message:message code="description" /></th>
	                </tr>
	            </thead>	       
				<tbody>
				<%for(MgtValidationErrorsVb mgtValidationErrorsVb : mgtMiscellaneous){%>
					<tr style="height: 22px !important">
						<td id="t">
							<%if(!"W".equalsIgnoreCase(mgtValidationErrorsVb.getSeverity())){%>
								<a id="aID"><img style="text-align: center;" height="15px" width="15px" src="images/Error.gif"></a>
							<%}else{ %>
								<a id="aID"><img style="text-align: center;" height="15px" width="15px" src="images/warning.gif"></a>
							<%}%>
						</td>
						<td id="t">
							<a id="aID"><%=mgtValidationErrorsVb.getMaSequence()%></a>
						</td>
						<td id="t">
							<a id="aID"><%=mgtValidationErrorsVb.getMonth()%></a>
						</td>
						<td id="t">
						<a id="aID" title="<%=mgtValidationErrorsVb.getErrorDesc()%>"><%=mgtValidationErrorsVb.getErrorDesc()%></a>
						</td>
					</tr>			
				<%}%>		
			</tbody>
	      </table>
		</div>
	<%}%>
<a href="#" class="button reject" style="width:35px" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
</div>
