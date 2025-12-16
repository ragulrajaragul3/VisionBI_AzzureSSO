<%@page import="com.vision.vb.AuditTrailDataVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.ReviewResultVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<script src="js/jquery-ui.js"></script>
<%	/* JSP Variables Initialisation */
	int Ctr  = 0;
	ArrayList<ReviewResultVb> arrListMain = null;
	AuditTrailDataVb auditTrailDataVb = null; 
	ExceptionCode exceptionCode = null;
	if (request.getAttribute("arryReviewList") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("arryReviewList");
		arrListMain = (ArrayList)exceptionCode.getResponse();
		auditTrailDataVb = (AuditTrailDataVb)exceptionCode.getOtherInfo();
	}else
		arrListMain = new ArrayList();
	int recordsSize = arrListMain != null?arrListMain.size():0;
	int intDisplaySize     = 20;

	%>
<style type="text/css">
.slidingDiv1 > #gridtableID_wrapper{
	margin-top:0px !important;
}
</style>
<div class="wowwindow-controlbar">
	<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightclosereview();" ></div>
	<span class="wowwindow-title"><message:message code="auditTrailFor"/> - <%=auditTrailDataVb.getVerifierName() %></span>
	</div>
	
	<div class="slidingDiv1" style="display: block; width:580px;vertical-align:middle;overflow: auto;">
		 	 <table style="width:100%">
		 		<thead>
		           <th nowrap colspan="3" style="background-image:url('images/light_blue_hover.png');background-repeat: repeat-x !important;padding: 0.4em;color:#000;"><message:message code="auditTrailFor"/> For <message:message code="<%=auditTrailDataVb.getMakerName()%>"/></th>
	           </thead> 
           </table>
	 	 <table class="display1" id="gridtableID"  style="margin-left:0px !important;margin-right:0px !important;">
	 	 <input type="hidden" id="errorSeverityReview" value="<%=exceptionCode.getErrorSevr()%>"/>
		 <input type="hidden" id="errorMsgReview" value="<%=exceptionCode.getErrorMsg()%>"/>
		 <input type="hidden" id="recordSizeReview" value="<%=recordsSize%>"/>
           <thead>
	           <th class="ui-state-default" nowrap><message:message code="columnName" /></th>
	           <th class="ui-state-default" nowrap><message:message code="newData" /></th>
	           <th class="ui-state-default" nowrap><message:message code="oldData" /></th>
           </thead>
			<tbody>
			<%if (recordsSize > 1){
				int i=0;
				for(ReviewResultVb reviewResultVb : arrListMain){%>
				 <tr  <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%>  
					 <%if (!(reviewResultVb.getApprovedColumnData().trim().equalsIgnoreCase(reviewResultVb.getPendingColumnData().trim()))){ %> class="row1Red1" <%} else {%> class="" <%}%>>
					 <td id="t" nowrap="nowrap" title="<%=((reviewResultVb.getColumnName().length()>=20)?reviewResultVb.getColumnName():"")%>">
					 <%=reviewResultVb.getColumnName()%></td>
					 <td id="t" nowrap="nowrap" title="<%=((ValidationUtil.isValid(reviewResultVb.getPendingColumnData()) && reviewResultVb.getColumnName().length()>=23)?reviewResultVb.getColumnName():"")%>">
					 <%if(ValidationUtil.isValid(reviewResultVb.getPendingColumnData())){ %>
					 	<%=((reviewResultVb.getPendingColumnData().length()>23)?reviewResultVb.getPendingColumnData():reviewResultVb.getPendingColumnData())%>
					 <%} %>
					 </td>
					 <td id="t" nowrap="nowrap" title="<%=((ValidationUtil.isValid(reviewResultVb.getApprovedColumnData()) && reviewResultVb.getApprovedColumnData().length()>=23)?reviewResultVb.getApprovedColumnData():"")%>">
					 <%if(ValidationUtil.isValid(reviewResultVb.getApprovedColumnData())){ %>
					 	<%=((reviewResultVb.getApprovedColumnData().length()>23)?reviewResultVb.getApprovedColumnData():reviewResultVb.getApprovedColumnData())%>
					 <%} %>
					 </td>
                 </tr>
			<%i++;} %>		
			<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
		 <td width="100%" colspan=4 align=center style="color:red; text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
		<%}%>
		</tbody>
      </table>
</div>
       
<script type="text/javascript">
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
