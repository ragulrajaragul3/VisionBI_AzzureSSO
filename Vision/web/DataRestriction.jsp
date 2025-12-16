<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.VcConfigMainVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<%@include file="StringUtils.jsp"%>
<script src="js/jquery-ui.js"></script>
<%	
	int Ctr  = 0;
    int recordsSize =0;
    int displayTagrecordsSize =0;
	VcConfigMainVb configVb = null;
	ArrayList<VcConfigMainVb> arrListMain = new ArrayList();
	if (request.getAttribute("arryMacroVarList") != null){
		arrListMain = (ArrayList) request.getAttribute("arryMacroVarList");
		recordsSize = arrListMain.size();
	}
	if (request.getAttribute("arryTagNameVarList") != null){
		arrListMain = (ArrayList) request.getAttribute("arryTagNameVarList");
		displayTagrecordsSize = arrListMain.size();
	}
%>
<script>
var w=$('#center').parent().width();
var aw=(w-586)/2;
$('.white_overlaycontentreview').css('left',aw);
$('.white_overlaycontentreview').css('right',aw);
$('.white_overlaycontentreview').css('top','');
$('.white_overlaycontentreview').removeClass("top");
</script>
<div class="wowwindow-controlbar">
	<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightclosereview();closeIndex();" ></div>
	<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDiv1" style="display: block;padding-top:0px !important;padding-bottom:0px !important;width:580px !important;">
	 <div>
		<%if (recordsSize > 0){%>
			<table width="100%" id="tableID" style="padding-bottom :10px; padding-left :10px; padding-top :10px; padding-right :10px;">
			 <tbody id="listmacrCategory" >
			   <tr>
				<td nowrap="">Category</td>
				<td>
				 	<select name="dataRestriction" id="lstDataRestriction" onChange="fnDataRestriction('restriction');" style="width: 278px;">
				 	<option value="-1">- Select -</option>
				 	<%
			 		for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
			 			configVb = (VcConfigMainVb) arrListMain.get(Ctr);
					%>
				 		<option value="<%=configVb.getMacroVar()%>"><%=configVb.getMacroVarScript()%></option>
				 	<%}%>
			   	  </select>
			   	  </td>
		   	    </tr>
		   	  </tbody>
		   </table>
	   <%}%>
	   
	   	<%if (displayTagrecordsSize > 0){%>
	   		<table width="100%" id="tableID" style="padding-bottom :10px; padding-left :10px; padding-top :10px; padding-right :10px;">
			 <tbody id="listmacrCont" >
			 <%
	 			for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
	 			configVb = (VcConfigMainVb) arrListMain.get(Ctr);
			%>
			<tr class="rem">
				<td id="lab<%=Ctr%>" nowrap="" class="<%=configVb.getTagName()%>" id="tdID"><%=configVb.getDisplayName()%></td>
				<td id="tdID"><%=configVb.getDisplayName()%></td>
			</tr>	
			<%}%>
			
		   	  </tbody>
		   </table>
	   <%}%>
	   </div>
	  <%if (recordsSize > 0 || displayTagrecordsSize > 0){%>
	   <div class="confirmTable" id="columPrp">
				<table border="0" width="350" align="center" style="width:100%;background-color:#DFE8F6;">
				   <tbody>
					<tr>
						<td id="tdApproverec" width="70">
							<div align="center" id="imgApproverec1">
								<a href="#" style="display:inline-block;" class="button approve" title="Ok" id="oKColPrp" onclick="fnDataRestrictionColumns(this)">Ok</a>
								<a href="#" style="display:inline-block; right: -32px;" class="button reject" title="Cancel" onclick="lightclosereview();closeIndex();">Cancel</a>
							</div>
						</td>
					</tr>
				   </tbody>
				</table>
			</div>
		<%}%>	
	</div>
<script>
if($('#commonOverlay').length=="0"){
	$('body').append('<div id="commonOverlay"></div>');
}
$( "#lightcontentreview" ).draggable({
    containment: "body",
    cursor: "move",
    handle:".wowwindow-controlbar"
});
</script>