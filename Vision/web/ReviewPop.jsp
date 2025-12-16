<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.ReviewResultVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<%@include file="StringUtils.jsp"%>
<script src="js/jquery-ui.js"></script>
<%	
	int Ctr  = 0;
	ArrayList<ReviewResultVb> arrListMain = null;
	if (request.getAttribute("arryReviewList") != null){
		arrListMain = (ArrayList) request.getAttribute("arryReviewList");
	}else
		arrListMain = new ArrayList();
	int recordsSize = arrListMain.size();
	int intDisplaySize     = 20;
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
	<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightclosereview();" ></div>
	<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<%if(recordsSize>23){%>
			<div class="slidingDiv1" style="display: block;padding-top:0px !important;padding-bottom:0px !important;width:580px !important;">
	<%}else{%>
			<div class="slidingDiv1" style="display: block;padding-top:0px !important;padding-bottom:0px !important;width:580px !important;">
	<%}%>	
	 <table class="display1" id="gridtableID2"  style="width:100%;margin-left:0px !important;margin-right:0px !important;">
           <thead>
	           <th class="ui-state-default" nowrap><message:message code="siNo" /></th>
	           <th class="ui-state-default" nowrap><message:message code="field" /></th>
	           <th class="ui-state-default" nowrap><message:message code="approved" /></th>
	           <th class="ui-state-default" nowrap><message:message code="pending" /></th>
           </thead>
			<tbody>
			<%if (recordsSize > 1){
				int i=0;
				for(ReviewResultVb reviewResultVb : arrListMain){%>
				 <tr  <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%>
					<%if(!ValidationUtil.isValid(reviewResultVb.getApprovedColumnData()) || !ValidationUtil.isValid(reviewResultVb.getPendingColumnData())) {%>
						class="row1Red1"		 	  
					 <%}else if(ValidationUtil.isValid(reviewResultVb.getApprovedColumnData()) && ValidationUtil.isValid(reviewResultVb.getPendingColumnData())) 
						 if (!(reviewResultVb.getApprovedColumnData().trim().equalsIgnoreCase(reviewResultVb.getPendingColumnData().trim()))){ %> 
						 	class="row1Red1" 
						 <%} else {%> 
						 	class="" 
					 	<%}%>>
					 <td id="t" nowrap="nowrap" style="text-align:center;"><%=i+1%></td>
					 <td id="t" nowrap="nowrap" title="<%=((reviewResultVb.getColumnName().length()>=30)?reviewResultVb.getColumnName():"")%>">
					 <%=reviewResultVb.getColumnName()%></td>
					 <td id="t" nowrap="nowrap" title="<%=((ValidationUtil.isValid(reviewResultVb.getPendingColumnData()) && reviewResultVb.getColumnName().length()>=30)?reviewResultVb.getColumnName():"")%>">
					 <%if(ValidationUtil.isValid(reviewResultVb.getPendingColumnData())){ %>
					 	<%=reviewResultVb.getPendingColumnData()%>
					 <%} %>
					 </td>
					 <td id="t" nowrap="nowrap" title="<%=((ValidationUtil.isValid(reviewResultVb.getApprovedColumnData()) && reviewResultVb.getApprovedColumnData().length()>=30)?reviewResultVb.getApprovedColumnData():"")%>">
					 <%if(ValidationUtil.isValid(reviewResultVb.getApprovedColumnData())){ %>
					 	<%=reviewResultVb.getApprovedColumnData()%>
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
<style type="text/css">
.slidingDiv1 > #gridtableID_wrapper{
	margin-top:0px !important;
}
</style>
<script>
if($('#commonOverlay').length=="0"){
	$('body').append('<div id="commonOverlay"></div>');
}
	var recordSize = <%=recordsSize%>;
	if(recordSize<=20){
		var height1= (parseInt(recordSize)*20);
		$('#similarresults').css('height',height1-50);
	}else{
		$('#similarresults').css('height',500);
	}
	$( "#lightcontentreview" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
	});
</script>