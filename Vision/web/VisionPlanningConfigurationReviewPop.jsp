<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.ReviewResultVb"%>
<%@page import="com.vision.vb.VisionPlanningConfigurationVb"%>
<%@page import="com.vision.vb.PlanningOucVb"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<%	/* JSP Variables Initialisation */
		int Ctr  = 0; 
		ArrayList arrListMain = null;
		ArrayList<ReviewResultVb> pendingList1 = null;
		ArrayList<PlanningOucVb> pendingList = null;
		ArrayList<PlanningOucVb> approveList = null;
		if (request.getAttribute("arryReviewList") != null){
			arrListMain = (ArrayList) request.getAttribute("arryReviewList");
			pendingList1 = (ArrayList)arrListMain.get(0);
			pendingList = (ArrayList)arrListMain.get(1);
			approveList = (ArrayList)arrListMain.get(2);
		}else
			arrListMain = new ArrayList();
		int recordsSize = 3;  
		
%> 
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
$( "#lightcontentreview" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});


</script>
<div class="wowwindow-controlbar">
	<div class="x-tool x-tool-toggle x-tool-collapse-west" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;  z-index: 25;"  onClick="lightclosereview();" ></div>
	<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div  style="z-index:9999;height:auto;  width:100% ; overflow: auto !important;" >
	<%if(recordsSize>23){%>
		<div class="slidingDiv" style="background:none !important;border:none !important;display: block;width:100%;height: 500px;">
	<%}else{%>
		<div class="slidingDiv" style="background:none !important;border:none !important;display: block;width:100%; ">
	<%}%>	
	<div id="headText" style="text-align:center ;color: #000080 !important">
		<h1 style="font-size:12px"><message:message code="planningConfiguration" /></h1>
		<br/>
	</div>
	 <table class="display1" id="gridtableID"  style="width:99%;margin:auto !important;margin-top:-10px">
           <thead>
	           <th class="ui-state-default" nowrap><message:message code="siNo" /></th>
	           <th class="ui-state-default" nowrap><message:message code="field" /></th>
	           <th class="ui-state-default" nowrap><message:message code="approved" /></th>
	           <th class="ui-state-default" nowrap><message:message code="pending" /></th>
           </thead>
			<tbody>
			<%if (recordsSize > 1){
				int i=0;
				for(ReviewResultVb reviewResultVb : pendingList1){%>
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
					 <td id="t" nowrap="nowrap" title="<%=((reviewResultVb.getColumnName().length()>=20)?reviewResultVb.getColumnName():"")%>">
					 <%=((reviewResultVb.getColumnName().length()>20)?reviewResultVb.getColumnName().substring(0, 20)+"..":reviewResultVb.getColumnName())%></td>
					
					<td id="t" nowrap="nowrap" title="<%=((ValidationUtil.isValid(reviewResultVb.getApprovedColumnData()) && reviewResultVb.getApprovedColumnData().length()>=23)?reviewResultVb.getApprovedColumnData():"")%>">
					 <%if(ValidationUtil.isValid(reviewResultVb.getApprovedColumnData())){ %>
					 	<%=((reviewResultVb.getApprovedColumnData().length()>43)?reviewResultVb.getApprovedColumnData().substring(0, 23)+"..":reviewResultVb.getApprovedColumnData())%>
					 <%} %>
					 </td>
					 
					 <td id="t" nowrap="nowrap" title="<%=((ValidationUtil.isValid(reviewResultVb.getPendingColumnData()) && reviewResultVb.getColumnName().length()>=23)?reviewResultVb.getColumnName():"")%>">
					 <%if(ValidationUtil.isValid(reviewResultVb.getPendingColumnData())){ %>
					 	<%=((reviewResultVb.getPendingColumnData().length()>43)?reviewResultVb.getPendingColumnData().substring(0, 23)+"..":reviewResultVb.getPendingColumnData())%>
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

	<div class="slidingDiv" style="border:none !important;display: block; width: 100%;background-color: #fff; ">
	<div style="text-align:center ;color: #000080 !important" id="headText"><h1 style="font-size:12px"><message:message code="planningOUCs"/></h1></div>
	<table style="height: 100%; width: 99%;margin: 0 auto;">
		<tr>
		<td style="vertical-align: top;width:49%;">
					             <table id="gridtableidAppr" width="99.8%" cellpadding="4" border="0" style=" color: #FFFFFF;  font-size: 12px;border: 1px solid #dfe8f6;">                
					             <thead> 
					             <tr>          
					              <th  class="ui-state-default"  nowrap><message:message code="approved"/></th>
					              </tr></thead> 
				   <tbody id="tbodyIDApprove">  
                  <%if (recordsSize > 1){ 
					int i=0;
					for(PlanningOucVb planningOucVb : approveList){%>
				    <tr <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%> ><th id=""  style="color:black;font-weight:normal !important;"  ><%=planningOucVb.getVisionOuc()%></th>
		           	</tr>
		           	<%i++;} %>		
					<%}else{
					Ctr = Ctr+2;
					%>
					<tr style="height: 22px !important">
					 <td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
					</tr>
					<%}%> 
					
					<%
					if(recordsSize<15){
					  //Ctr = Ctr+2;
					  for(Ctr=recordsSize; Ctr<=15; Ctr++){%>
					  	<tr <%if(Ctr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
					  	<th style="font-weight:normal !important;">&nbsp;</th>
					   </tr>
					 <%}
					  } %>   	
			       </tbody> 
				 </table>
	       <td style="vertical-align: top;width:2%;"></td>
           <td style="vertical-align: top;width:49%;"> 
		             <table id="gridtableidPend" width="99.8%" cellpadding="4" border="0" style=" color: #FFFFFF;  font-size: 12px;border: 1px solid #dfe8f6; ">  
		             <thead>
		             <tr>          
		                 <th  class="ui-state-default"  nowrap><message:message code="pending"/></th>
		                 </tr></thead>    
		            <tbody id="tbodyIDPending"> 
             <%if (recordsSize > 1){ 
					int i=0;
					for(PlanningOucVb planningOucVb2 : pendingList){%>
				    <tr <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%> ><th id=""  style="color:black;font-weight:normal !important;"  ><%=planningOucVb2.getVisionOuc()%></th>
		           	</tr>
		           	<%i++;} %>		
					<%}else{
					Ctr = Ctr+2;
					%>
					<tr style="height: 22px !important">
					 <td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
					</tr>
					<%}%>  
					
					<%if(recordsSize<15){
				  //Ctr = Ctr+2;
				  for(Ctr=recordsSize; Ctr<=15; Ctr++){%>
				  	<tr <%if(Ctr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
				  	<th style="font-weight:normal !important;">&nbsp;</th>
				   </tr>
				 <%}
				  } %>	
                  </tbody>
		       </table>
		       </td>
         </tr>
    </table>
</div>
  </div>     
   </div>  