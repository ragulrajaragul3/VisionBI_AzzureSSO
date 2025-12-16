<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.ReviewResultVb"%>
<%@page import="com.vision.vb.VisionPlanningConfigurationVb"%>
<%@page import="com.vision.vb.PlanningOucVb"%>
<%@page import="com.vision.vb.PlanningLinesVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
  <script src="js/jquery-ui.js"></script>
<%	/* JSP Variables Initialisation */
		int Ctr  = 0; 
        int Ctr1  = 0; 
        int Ctr2  = 0; 
        int Ctr3  = 0; 
        int Ctr4  = 0; 
        int Ctr5  = 0; 
        int Ctr6  = 0;  
		int intDisplaySize=5;
		ArrayList arrListMain = null;
		ArrayList<ReviewResultVb> pendingList1 = null;
		ArrayList planningLines = new ArrayList();
		ArrayList oucTypes = new ArrayList();
		ArrayList balanceTypes = new ArrayList();
		ArrayList<PlanningLinesVb> planningLinesSub1 = new ArrayList();
		ArrayList<PlanningLinesVb> planningLinesSub2 = new ArrayList();
		ArrayList<NumSubTabVb> oucTypesSub1 = new ArrayList();
		ArrayList<NumSubTabVb> oucTypesSub2 = new ArrayList();
		ArrayList<NumSubTabVb> balanceTypesSub1 = new ArrayList();
		ArrayList<NumSubTabVb> balanceTypesSub2 = new ArrayList();
		//ArrayList<PlanningLinesVb> approveList = null;
		if (request.getAttribute("arryReviewList") != null){
			arrListMain = (ArrayList) request.getAttribute("arryReviewList");
			pendingList1 = (ArrayList)arrListMain.get(0);
			planningLines = (ArrayList)arrListMain.get(1);
			oucTypes = (ArrayList)arrListMain.get(2);
			balanceTypes = (ArrayList)arrListMain.get(3);
			planningLinesSub1 = (ArrayList)planningLines.get(0);
			planningLinesSub2 = (ArrayList)planningLines.get(1);
			oucTypesSub1 = (ArrayList)oucTypes.get(0);
			oucTypesSub2 = (ArrayList)oucTypes.get(1);
			balanceTypesSub1 = (ArrayList)balanceTypes.get(0);
			balanceTypesSub2 = (ArrayList)balanceTypes.get(1);
			
			for(ReviewResultVb reviewTabVb : pendingList1){
				NumSubTabVb numSubTab = new NumSubTabVb();
				/* String txtTmp = "NA";
				numSubTab.setNumSubTab(Integer.parseInt(txtTmp)); */
				if(reviewTabVb.getColumnName() == "Interest Rate" && reviewTabVb.getApprovedColumnData() == "Yes"){
					numSubTab.setDescription("Interest Rate");
					balanceTypesSub1.add(numSubTab);
					
				}
				if(reviewTabVb.getColumnName() == "Interest Rate" && reviewTabVb.getApprovedColumnData() == "Yes"){
					numSubTab.setDescription("Interest Rate");
					balanceTypesSub2.add(numSubTab);
					
				}
				if(reviewTabVb.getColumnName() == "Pool Rate" && reviewTabVb.getApprovedColumnData() == "Yes"){
					numSubTab.setDescription("Pool Rate");
					balanceTypesSub1.add(numSubTab);
					
				}
				if(reviewTabVb.getColumnName() == "Pool Rate" && reviewTabVb.getApprovedColumnData() == "Yes"){
					numSubTab.setDescription("Pool Rate");
					balanceTypesSub2.add(numSubTab);
					
				}
				if(reviewTabVb.getColumnName() == "Spread" && reviewTabVb.getApprovedColumnData() == "Yes"){
					numSubTab.setDescription("Spread");
					balanceTypesSub1.add(numSubTab);
					
				}
				if(reviewTabVb.getColumnName() == "Spread" && reviewTabVb.getApprovedColumnData() == "Yes"){
					numSubTab.setDescription("Spread");
					balanceTypesSub2.add(numSubTab);
					
				}
			}
			
			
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
	<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;  z-index: 25;"  onClick="lightclosereview();" ></div>
	<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div  style="z-index:9999;height:700px !important ;  width:100% ; overflow: auto !important;" >
	<%if(recordsSize>23){%>
		<div class="slidingDiv" style="background:none !important;border:none !important;display: block;width:100%;height: 500px;">
	<%}else{%>
		<div class="slidingDiv" style="background:none !important;border:none !important;display: block;width:100%; ">
	<%}%>	
	<div id="headText" style="text-align:center ;color: #000080 !important">
		<h1 style="font-size:12px"><message:message code="planningTabs" /></h1>
<br/>
</div>

	 <table class="display1" id="gridtableID"  style="width:99%;table-layout: fixed;margin:auto !important;">
		<colgroup>
	        <col width="35px">
	        <col width="130px">
	        <col width="153px">
	        <col width="153px">
   		 </colgroup>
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
	
	<div style="text-align:center ;color: #000080 !important" id="headText"><h1 style="font-size:12px"><message:message code="balanceTypes"/></h1></div>
	
	
	<table style="height: 100%; width: 99%;margin: 0 auto;">
		<tr>
		<td style="vertical-align: top;width:49%;">
	         <div style="height:170px; width: 100%; ">                 
				              <table id="gridtableidAppr"  cellpadding="4" border="0" style=" color: #FFFFFF;  font-size: 12px;border: 1px solid #dfe8f6;">                
					             <thead> 
					             <tr>          
					                 <th  class="ui-state-default"  nowrap><message:message code="approved"/></th>
					                 </tr></thead> 
						           <tbody id="tbodyIDApproveBalanceTypes"> 
						       
					 	           <%if (recordsSize > 1){ 
									int i=0;
									for(NumSubTabVb numSubTabVb1 : balanceTypesSub1){%>
							
								<tr <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%> ><th id="<%=numSubTabVb1.getDescription()%>"  style="color:black;font-weight:normal !important;"  ><%=numSubTabVb1.getNumSubTab()!=-1?numSubTabVb1.getNumSubTab():"NA"%> - <%=numSubTabVb1.getDescription()%></th>
					        	</tr>
						 
					<%i++;} %>		
					<%}else{
					//Ctr = Ctr+2;
						%>
						<tr style="height: 22px !important">
						 <td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
						</tr>
						<%}%>
				  		 <%
							  if(recordsSize<6){
								
							  for(;Ctr<=recordsSize; Ctr++){%>
							 	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
							 	<th style="font-weight:normal !important;">&nbsp;</th>
							  </tr>
							<%}
							 } %> 
				  
						 </tbody>
						  </table> 
	       </div>
        </td>
        <td style="vertical-align: top;width:2%;"></td>
        <td style="vertical-align: top;width:49%;"> 
         <div style="height:170px;   width: 100%;"> 
		             <table id="gridtableidPend"  cellpadding="4" border="0" style=" color: #FFFFFF;  font-size: 12px;border: 1px solid #dfe8f6; ">  
		             <thead>
		             <tr>          
		                 <th  class="ui-state-default"  nowrap><message:message code="pending"/></th>
		                 </tr></thead>    
		           <tbody id="tbodyIDPendingBalanceTypes">  
			           <%if (recordsSize > 1){ 
					int i=0;
					for(NumSubTabVb numSubTabVb : balanceTypesSub2){%>
				    <tr <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%> ><th id="<%=numSubTabVb.getDescription()%>"  style="color:black;font-weight:normal !important;"  ><%=numSubTabVb.getNumSubTab()!=-1?numSubTabVb.getNumSubTab():"NA"%> - <%=numSubTabVb.getDescription()%></th>
		           	</tr>
		           	<%i++;} %>		
					<%}else{
					//Ctr2 = Ctr2+2;
				%>
				<tr style="height: 22px !important">
				 <td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
				</tr>
				<%}%>	
					<%
					  if(recordsSize<6){
						  
					  for(;Ctr2<=recordsSize; Ctr2++){%>
					 	<tr <%if(Ctr2%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
					 	<th style="font-weight:normal !important;">&nbsp;</th>
					  </tr>
					<%}
					 } %> 
		      	 </tbody>
		       </table>
		       </div>
		       </td>
        </tr>
    </table>
    <div style="text-align:center ;color: #000080 !important" id="headText"><h1 style="font-size:12px"><message:message code="oucTypes"/></h1></div>
     <table style="height: 100%; width: 99%;margin: 0 auto;">
		<tr>
		<td style="vertical-align: top;width:49%;">
	         <div style="height:170px;   width: 100%;">                 
	          <table id="gridtableidAppr1"  cellpadding="4" border="0" style=" color: #FFFFFF;  font-size: 12px; border: 1px solid #dfe8f6;">                
	             <thead>
	             <tr>          
	                 <th  class="ui-state-default"  nowrap><message:message code="approved"/></th>
	                 </tr></thead> 
	        <tbody id="tbodyIDApproveOucTypes">      	
	        	   <%if (recordsSize > 1){ 
			int i=0;
			for(NumSubTabVb oucTypesnumSubTabVb : oucTypesSub1){ %>
		    <tr <%if(i%2 ==0){%> id="row1" <%}else{%> id="row2"<%}%> ><th id="<%=oucTypesnumSubTabVb.getDescription()%>"  style="color:black;font-weight:normal !important;"  ><%=oucTypesnumSubTabVb.getNumSubTab()%> - <%=oucTypesnumSubTabVb.getDescription()%></th>
           	</tr>
           	<%i++;} %>		
			<%}else{
			//Ctr3 = Ctr3+2;
		%>
		<tr style="height: 22px !important">
		 <td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
		<%}%>
		 <%
			  if(recordsSize<6){
			  for(;Ctr3<=recordsSize; Ctr3++){%>
			 	<tr <%if(Ctr3%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
			 	<th style="font-weight:normal !important;">&nbsp;</th>
			  </tr>
			<%}
			 } %> 
             
	       </tbody>
	     </table> 
	       </div>
        </td>
        <td style="vertical-align: top;width:2%;"></td>
         <td style="vertical-align: top;width:49%;"> 
         <div style="height:170px;   width: 100%;"> 
                	<table id="gridtableidPend1"  cellpadding="4" border="0" style=" color: #FFFFFF;  font-size: 12px;border: 1px solid #dfe8f6;">                
                
	             <thead>
	             <tr>          
	                 <th  class="ui-state-default"  nowrap><message:message code="pending"/></th>
	                 </tr>
	             </thead>                     
	       		<tbody id="tbodyIDPendingOucTypes">
	       		   	   <%if (recordsSize > 1){ 
					int i=0;
					for(NumSubTabVb  oucTypesSub2numSubTabVb : oucTypesSub2){%>
				    <tr <%if(i%2 ==0){%> id="row1" <%}else{%> id="row2"<%}%> ><th id="<%= oucTypesSub2numSubTabVb.getDescription()%>"  style="color:black;font-weight:normal !important;"  ><%=oucTypesSub2numSubTabVb.getNumSubTab()%> - <%=oucTypesSub2numSubTabVb.getDescription()%></th>
		           	</tr>
		           	<%i++;} %>		
					<%}else{
					//Ctr4 = Ctr4+2;
					%>
					<tr style="height: 22px !important">
					 <td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
					</tr>
					<%}%>
			<%
			  if(recordsSize<6){
			  for(;Ctr4<=recordsSize; Ctr4++){%>
			 	<tr <%if(Ctr4%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
			 	<th style="font-weight:normal !important;">&nbsp;</th>
			  </tr>
			<%}
			 } %> 
  
		 </tbody>
       </table> 
       </div>
     </td>
    </tr>
    </table>
    <div style="text-align:center ;color: #000080 !important" id="headText" ><h1 style="font-size:12px"><message:message code="planningLines"/></h1></div>
		<table style="height: 100%; width: 99%;margin: 0 auto;">   
		<tr>
		<td style="vertical-align: top;width:49%;">
				<div style="height:170px;  width: 100%;">
				<table id="gridtableidAppr2" cellpadding="4" border="0"  style=" color: #FFFFFF; font-size: 12px; border: 1px solid #dfe8f6;">
	             <thead>
	             <tr>          
	                 <th  class="ui-state-default"  nowrap><message:message code="approved"/></th>
	                 </tr></thead> 
	             <tbody id="tbodyIDApprove">    
	        	 	   <%if (recordsSize > 1){ 
					int i=0;
					for(PlanningLinesVb planningLinesVb : planningLinesSub1){%>
				    <tr <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%> ><th id=""  style="color:black;font-weight:normal !important;"  ><%=planningLinesVb.getMrlAttribute()%></th>
		           	</tr>
		           	<%i++;} %>		
					<%}else{
					//Ctr5 = Ctr5+2;
					%>
					<tr style="height: 22px !important">
					 <td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
					</tr>
					<%}%> 
			<%
			  if(recordsSize<6){
			  for(;Ctr5<=recordsSize; Ctr5++){%>
			 	<tr <%if(Ctr5%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
			 	<th style="font-weight:normal !important;">&nbsp;</th>
			  </tr>
			<%}
			 } %> 
  
	       </tbody>
	       </table> 
	       </div>
	      </td>
	     <td style="vertical-align: top;width:2%;"></td>
	      <td style="vertical-align: top;width:49%;">
			<div style="height:170px;  width: 100%;">
					<table id="gridtableidPend2" cellpadding="4" border="0"  style=" color: #FFFFFF; font-size: 12px;border: 1px solid #dfe8f6;">
	             <thead>
	             <tr>          
	                 <th  class="ui-state-default"  nowrap><message:message code="pending"/></th>
	             </tr></thead>                     
	       <tbody id="tbodyIDPending">  
	       
	          <%if (recordsSize > 1){ 
					int i=0;
					for(PlanningLinesVb planningLinesVb2 : planningLinesSub2){%>
				    <tr <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%> ><th id=""  style="color:black;font-weight:normal !important;"  ><%=planningLinesVb2.getMrlAttribute()%></th>
		           	</tr>
		           	<%i++;} %>		
					<%}else{
					Ctr6 = Ctr6+2;
					%>
					<tr style="height: 22px !important">
					 <td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
					</tr>
					<%}%>  
			<%
			  if(recordsSize<6){
				  
			  for(;Ctr6<=recordsSize; Ctr6++){%>
			 	<tr <%if(Ctr6%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
			 	<th style="font-weight:normal !important;">&nbsp;</th>
			  </tr>
			<%}
			 } %> 
  
	     </tbody>
       </table> 
       </div>
     </td>
    </tr>
    </table>
</div>
</div>
</div>
<script type="text/javascript">
/*  $(document).ready(function () {
	 $("#gridtableidPend").freezeHeader({ 'overflow': 'auto;' });
	 $("#gridtableidPend1").freezeHeader({ 'overflow': 'auto;' });
	 $("#gridtableidPend2").freezeHeader({ 'overflow': 'auto;' });
})
$(document).ready(function () {
	 $("#gridtableidAppr").freezeHeader({ 'overflow': 'auto;' });
	 $("#gridtableidAppr1").freezeHeader({ 'overflow': 'auto;' });   
	 $("#gridtableidAppr2").freezeHeader({ 'overflow': 'auto;' });      
})  */
<%-- var i = 0;

 <%int recordsizePL1=planningLinesSub1.size();
 int recordsizePL2=planningLinesSub2.size();

 for(PlanningLinesVb planningLinesVb : planningLinesSub1){%>
	var mrlLine= '<%=planningLinesVb.getMrlAttribute()%>';
	var productDesc = '';
	var mrlid = '<%=planningLinesVb.getMrlAttribute()%>'; 
	var mrlProduct1 = "";
	var mrlProduct = "";
	var j = 0;	
	
	<%if(recordsizePL1>0){%>
    $('#tbodyIDApprove').append('<tr  id="'+mrlid+'"><th id="'+mrlid+'" bgcolor="#FFFFFF" style="color:black;text-align: left" rowspan="1">'+'<%=planningLinesVb.getMrlAttribute()%>'+'</th>'+mrlProduct1+''+mrlProduct+'</tr>'); 
	<%}else{%>
	$('#tbodyIDApprove').append('<tr></tr>'); 
  <%}}%> 
  
 var i = 0;
<%int recordsizePL3=planningLinesSub1.size();
int recordsizePL4=planningLinesSub2.size(); 
for(PlanningLinesVb planningLinesVb : planningLinesSub2){%>
	var mrlLine= '<%= planningLinesVb.getMrlAttribute()%>';
	var productDesc = '';
	var mrlid = '<%=planningLinesVb.getMrlAttribute()%>';
	var mrlProduct1 = "";
	var mrlProduct = "";
	var j = 0;	 
 	$('#tbodyIDPending').append('<tr  id="'+mrlid+'"><th id="'+mrlid+'" bgcolor="#FFFFFF" style="color:black;text-align: left" rowspan="1">'+'<%=planningLinesVb.getMrlAttribute()%>'+'</th>'+mrlProduct1+''+mrlProduct+'</tr>');
<%} %> 
var i = 0;

<%int recordsizeOT1=oucTypesSub1.size();
int recordsizeOT2=oucTypesSub2.size();
for(NumSubTabVb numSubTabVb : oucTypesSub1){ %>
	var mrlLine= '<%= numSubTabVb.getDescription()%>';
	var productDesc = '';
	var mrlid = '<%=numSubTabVb.getDescription()%>'; 
	var mrlProduct1 = "";
	var mrlProduct = "";
	var j = 0;	
 	$('#tbodyIDApproveOucTypes').append('<tr  id="'+mrlid+'"><th id="'+mrlid+'" bgcolor="#FFFFFF" style="color:black;text-align: left" rowspan="1">'+'<%=numSubTabVb.getNumSubTab()%>'+' - '+'<%=numSubTabVb.getDescription()%>'+'</th>'+mrlProduct1+''+mrlProduct+'</tr>'); 
<%} %> 
 var i = 0;
<%int recordsizeOT3=oucTypesSub1.size();
int recordsizeOT5=oucTypesSub2.size();
 for(NumSubTabVb numSubTabVb : oucTypesSub2){%>
	var mrlLine= '<%= numSubTabVb.getDescription()%>';
	var productDesc = '';
	var mrlid = '<%=numSubTabVb.getDescription()%>';
	var mrlProduct1 = "";
	var mrlProduct = "";
	var j = 0;	 
 	$('#tbodyIDPendingOucTypes').append('<tr class="'+mrlid+'"  id="'+mrlid+'"><th id="'+mrlid+'" bgcolor="#FFFFFF" style="color:black;text-align: left" rowspan="1">'+'<%=numSubTabVb.getNumSubTab()%>'+' - '+'<%=numSubTabVb.getDescription()%>'+'</th>'+mrlProduct1+''+mrlProduct+'</tr>');
<%} %>  --%>
<%-- 
  var i = 0;
 	<%if (recordsSize > 1){ 
		int i=0;
		for(NumSubTabVb numSubTabVb1 : balanceTypesSub1){%>
		var mrlLine= '<%= numSubTabVb1.getDescription()%>';
		var productDesc = '';
		var mrlid = '<%=numSubTabVb1.getDescription()%>'; 
		var mrlProduct1 = "";
		var mrlProduct = "";
		var j = 0;
		 <tr  <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%>
		 $('#tbodyIDApproveBalanceTypes').append('<tr  id="'+mrlid+'"><th id="'+mrlid+'"  >'+'<%=numSubTabVb.getNumSubTab()%>'+' - '+'<%=numSubTabVb.getDescription()%>'+'</th>'+mrlProduct1+''+mrlProduct+'</tr>'); 
		 </tr>
	<%i++;} %>		
	<%}else{
	Ctr = Ctr+2;
%>
<tr style="height: 22px !important">
 <td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
</tr>
<%}%> --%>
 
 var i = 0;

<%-- <%int recordsizeBT3=balanceTypesSub1.size();
int recordsizeBT4=balanceTypesSub2.size();
 for(NumSubTabVb numSubTabVb : balanceTypesSub2){%>
	var mrlLine= '<%= numSubTabVb.getDescription()%>';
	var productDesc = '';
	var mrlid = '<%=numSubTabVb.getDescription()%>';
	var mrlProduct1 = "";
	var mrlProduct = "";
	var j = 0;	 
 	$('#tbodyIDPendingBalanceTypes').append('<tr  id="'+mrlid+'"><th id="'+mrlid+'" bgcolor="#FFFFFF" style="color:black;text-align: left" rowspan="1">'+'<%=numSubTabVb.getNumSubTab()%>'+' - '+'<%=numSubTabVb.getDescription()%>'+'</th>'+mrlProduct1+''+mrlProduct+'</tr>');
<%} %>  --%>
</script>

<style type="text/css">
.odd{
	background-color: #eee !important;
}
.even{
	background-color: #fff !important;
}
</style>
