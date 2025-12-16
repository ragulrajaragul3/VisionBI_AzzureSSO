<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.CompareResultsVb"%>
<%@page import="com.vision.vb.TemplateNameGBMVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<script src="js/jquery-ui.js"></script>
<%	
	int Ctr  = 0;
	ExceptionCode exceptionCode = new ExceptionCode();
	ArrayList<CompareResultsVb> arrListMain = null;
	TemplateNameGBMVb vObjMain = null;
	if (request.getAttribute("arryDMLList") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("arryDMLList");
		vObjMain = (TemplateNameGBMVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
	}else
		arrListMain = new ArrayList();
	int recordsSize = arrListMain.size();
%>
<script>
	var w=$('#center').parent().width();
	var aw=(w-586)/2;
		$('.white_overlaycontentreview').css('left',aw);
		$('.white_overlaycontentreview').css('right',aw);
		$('.white_overlaycontentreview').css('top','');
		$('.white_overlaycontentreview').removeClass("top");
		
		$( "#lightcontentPop4" ).draggable({
		    containment: "body",
		    cursor: "move",
		    handle:".wowwindow-controlbarCompareDML"
	});
</script>
<div class="wowwindow-controlbarCompareDML">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightcloseProPopup4();" ></div>
		<span class="wowwindow-title"><message:message code="dmlLevelComparison"/></span>
	</div>	
<div class="slidingDivPop4" style="display: block;padding-top:0px !important;padding-bottom:0px !important;width:99.3% !important;">
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableIDDMLComparePop" >
			<tr>
				<td id="" style="width:0%"><message:message code="country" /> : </td>
				<td id="" style="color:blue;width:53%;"><%=vObjMain.getCountry() %></td>
				<td id="" ><message:message code="leBook" /> : </td>
				<td id="" style="color:blue;"><%=ValidationUtil.isValid(vObjMain.getLebDescription())?vObjMain.getLebDescription():vObjMain.getLeBook()%></td>
			</tr>
			<tr>	
				<td id="tdID" ><message:message code="program" /> : </td>
				<td id="tdID" style="color:blue;"><%=vObjMain.getProgram()%></td>
				<td id="tdID" ><message:message code="executionSequence" /> : </td>
				<td id="tdID" style="color:blue;"><%=vObjMain.getExecutionSequence()%></td>
			</tr>
	</table>
<div class="slidingTableDivPopDML">
	<div style="margin-bottom: 40px;">
		<table class="display4" id="compgridtableID4"  style="width:100%;">
	           <thead>
		           <th class="ui-state-default" nowrap><message:message code="siNo" /></th>
		           <th class="ui-state-default" nowrap><message:message code="field" /></th>
		           <th class="ui-state-default" nowrap><message:message code="alertVersionNo" /> : <%=vObjMain.getVersionNo() %></th>
	           	   <th class="ui-state-default" nowrap><message:message code="alertVersionNo" /> : <%=vObjMain.getCurrentVersion()==9999?"Current Version": vObjMain.getCurrentVersion()%></th>
	           </thead>
				<tbody>
				<%if (recordsSize > 0){
					int i=0;
					for(CompareResultsVb compareResultsVb : arrListMain){%>
					 <tr  <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%>
						<%if(!ValidationUtil.isValid(compareResultsVb.getApprovedColumnData()) || !ValidationUtil.isValid(compareResultsVb.getPendingColumnData())) {%>
							class="row1Red1"		 	  
						 <%}else if(ValidationUtil.isValid(compareResultsVb.getApprovedColumnData()) && ValidationUtil.isValid(compareResultsVb.getPendingColumnData())) 
							 if (!(compareResultsVb.getApprovedColumnData().trim().equalsIgnoreCase(compareResultsVb.getPendingColumnData().trim()))){ %> 
							 	class="row1Red1" 
							 <%} else {%> 
							 	class=""
						 	<%}%>>
						 <td id="t" nowrap="nowrap" style="text-align:center;"><%=i+1%></td>
						 <td id="t" nowrap="nowrap" title="<%=((compareResultsVb.getColumnName().length()>=30)?compareResultsVb.getColumnName():"")%>">
						 <%=compareResultsVb.getColumnName()%></td>
						 <td id="t" nowrap="nowrap" style = "white-space: unset;" title="<%=((ValidationUtil.isValid(compareResultsVb.getPendingColumnData()) && compareResultsVb.getPendingColumnData().length()>=30)?compareResultsVb.getPendingColumnData():"")%>">
						 <%if(ValidationUtil.isValid(compareResultsVb.getPendingColumnData())){ %>
						 	<%=compareResultsVb.getPendingColumnData()%>
						 <%} %>
						 </td>
						 <td id="t" nowrap="nowrap" style = "white-space: unset;" title="<%=((ValidationUtil.isValid(compareResultsVb.getApprovedColumnData()) && compareResultsVb.getApprovedColumnData().length()>=30)?compareResultsVb.getApprovedColumnData():"")%>">
						 <%if(ValidationUtil.isValid(compareResultsVb.getApprovedColumnData())){ %>
						 	<%=compareResultsVb.getApprovedColumnData()%>
						 <%} %>
						 </td>
	                 </tr>
				<%i++;} %>	
				<%}else{
				Ctr = Ctr+2;
			%>
			<tr style="height: 22px !important">
			 <td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
			</tr>
			<%}%>
			</tbody>
	      </table>
      </div>
  </div>	  
</div>

<style type="text/css">
#tableIDDMLComparePop{
    padding: 7px 10px !important;
    font-weight: bold;
}
.slidingTableDivPopDML {
    overflow: auto;
    height:450px;
}
 .commonOverlay{
 display:none;
 }
 #commonOverlay{
 display:none;
 }
.wowwindow-controlbarCompareDML{
    background: linear-gradient(#006599, #004E78) repeat scroll 0% 0% transparent;
    filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#006599', endColorstr='#004e78');
    line-height: 25px;
    overflow: hidden;
    padding: 0 5px 0 5px;
 }
</style>
