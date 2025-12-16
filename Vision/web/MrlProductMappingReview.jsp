<%@page import="com.vision.vb.MrlProductMappingVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.ReviewResultVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<%@include file="StringUtils.jsp"%>
<%	/* JSP Variables Initialisation */
	int Ctr  = 0;
	ArrayList arrListMain = null;
	ArrayList<MrlProductMappingVb> pendingList = null;
	ArrayList<MrlProductMappingVb> approveList = null;
	if (request.getAttribute("arryReviewList") != null){
		arrListMain = (ArrayList) request.getAttribute("arryReviewList");
		pendingList = (ArrayList)arrListMain.get(0);
		approveList = (ArrayList)arrListMain.get(1);
	}else
		arrListMain = new ArrayList();
%>
<script type="text/javascript">
$( "#lightcontentreview" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
$(document).ready(function(){
	
	var cenH=$('#center').parent().height();
	var rH=(cenH)-50;
	var pH=rH-20;
	
	$('.slidingDivSelection').css('height',""+rH+"px");
    $("#gridtableidPend").freezeHeader({ 'height': ''+pH+'px' });      
    $("#gridtableidAppr").freezeHeader({ 'height': ''+pH+'px' });      
});

</script>
<div class="wowwindow-controlbar">
	<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightclosereview();" ></div>
		<span class="wowwindow-title"><message:message code="mrlProductMappings" />&nbsp;<message:message code="review" /></span>
	</div>
	<div class="slidingDivSelection" style="display: block;width: 100% !important;border:none !important;height: 100%;border-color: #34549A;border-width: 3px;border-bottom-width: 3px;padding-top:0px !important;">
		<table style="height: 100%; width: 100%;">
			<tr style="text-align: center;font-weight: bold;"><td><message:message code="pending"/></td>
				<td><message:message code="approve"/></td>
			</tr>
			<tr><td style="vertical-align: top;">
		         <div style="height: 100%;   padding-left:10px; padding-right: 10px; ">                 
		             <table id="gridtableidPend" width="100%" cellpadding="4" border="0" style=" color: #FFFFFF;  font-size: 11px;
		               border-spacing:1px 1px; border-bottom:1px solid #CCCCCC;">                
		             <thead>
		               <tr>          
		                 <th  class="ui-state-default"  nowrap><message:message code="mrlLines"/></th>
		                 <th  class="ui-state-default"  nowrap><message:message code="products"/></th>  
		               </tr>
		             </thead>                     
		       <tbody id="tbodyIDPending"></tbody>
		   </table>
		   		</div>
		      </td>
      <td style="vertical-align: top;">
         <div style="height: 100%; padding-right: 10px; ">                 
             <table id="gridtableidAppr" width="100%" cellpadding="4" border="0" style=" color: #FFFFFF;  font-size: 12px;         border-spacing:1px 1px; border-bottom:1px solid #CCCCCC; ">                
             <thead>
             <tr>          
                 <th  class="ui-state-default"  nowrap><message:message code="mrlLines"/></th>
                 <th  class="ui-state-default"  nowrap><message:message code="products"/></th>  
                 </tr></thead>                     
       <tbody id="tbodyIDApprove">
       </tbody></table></div>
     </td>
    </tr>
    </table>
</div>


<script type="text/javascript">
$( "#lightcontentreview" ).draggable({ handle: ".wowwindow-controlbar" });

var i = 0;
<% for(MrlProductMappingVb mrlProductVb : pendingList){%>
	var mrlLine= "<%= mrlProductVb.getMrlDescription()%>";
	var productDesc = '';
	var mrlid = '<%=mrlProductVb.getMrlLine()%>';
	var mrlProduct1 = "";
	var mrlProduct = "";
	var j = 0;	
	var count = '<%=mrlProductVb.getChildren().size()%>';
	<% int index=0; for(MrlProductMappingVb childVb : mrlProductVb.getChildren()){%>
	  var mrlprid = '<%=childVb.getProduct()%>';
	  if(i==0 || j==0){
			mrlProduct1 +='<td <%if(index%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>   class="'+mrlid+'-'+mrlprid+'" style="">'+'<%=childVb.getProductDescription()%>'+'</td>';
	  }else{
	        mrlProduct += '<tr <%if(index%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>  id="'+mrlid+'"><td  class="'+mrlid+'-'+mrlprid+'" style="color:black;">'+'<%=childVb.getProductDescription()%>'+'</td></tr>';
		}	
	   i++;
	   j++;
	<%index++;}%>
	$('#tbodyIDPending').append("<tr class='"+mrlid+"'  id='"+mrlid+"'><th id='"+mrlid+"' bgcolor='#FFFFFF' style='color:black;text-align: left;' rowspan='"+count+"'>"+"<%=mrlProductVb.getMrlDescription()%>"+"</th>"+mrlProduct1+""+mrlProduct+"</tr>");
<%} %>
i = 0;
<% int index=0; for(MrlProductMappingVb mrlProductVb : approveList){%>
	var mrlLine= "<%= mrlProductVb.getMrlDescription()%>";
	var productDesc = '';
	var mrlid = '<%=mrlProductVb.getMrlLine()%>';
	var mrlProduct1 = "";
	var mrlProduct = "";
	var j = 0;	
	var count = '<%=mrlProductVb.getChildren().size()%>';
	<%int index1= 0; for(MrlProductMappingVb childVb : mrlProductVb.getChildren()){%>
	  var mrlprid = '<%=childVb.getProduct()%>';
	  if(i==0 || j==0){
			mrlProduct1 +='<td <%if(index1%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>  class="'+mrlid+'-'+mrlprid+'" style="">'+'<%=childVb.getProductDescription()%>'+'</td>';
	  }else{
	        mrlProduct += '<tr <%if(index1%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%> id="'+mrlid+'"><td  class="'+mrlid+'-'+mrlprid+'"  style="color:black;" >'+'<%=childVb.getProductDescription()%>'+'</td></tr>';
		}	
	   i++;
	   j++;
	<%index1++;}%>
	$('#tbodyIDApprove').append("<tr class='"+mrlid+"'  id='"+mrlid+"'><th id='"+mrlid+"' bgcolor='#FFFFFF' style='color:black;text-align: left;' rowspan='"+count+"'>"+"<%=mrlProductVb.getMrlDescription()%>"+"</th>"+mrlProduct1+""+mrlProduct+"</tr>");
<%} %>
</script>
<style type="text/css">
#tbodyIDPending > tr > th{
  border:1px solid #eee;
}
#tbodyIDPending > tr > td{
  border:1px solid #eee;
}
#tbodyIDApprove > tr > th{
  border:1px solid #eee;
}
#tbodyIDApprove > tr > td{
  border:1px solid #eee;
}
#gridtableidPend,#gridtableidAppr{
  border-spacing: 0px !important;
  background-color:#FFF !important;
}
.row2, #row2{
 	background-color: #f6f6f6 !important;
}
#tbodyIDPending > tr > th{
	border-right: 0 none !important;
	text-indent:3px !important;
}
#tbodyIDApprove > tr > th{
	border-right: 0 none !important;
	text-indent:3px !important;
}
#tbodyIDPending > tr > td{
	text-indent:3px !important;
}
#hdScrollgridtableidPend,#hdScrollgridtableidAppr{
 border: 1px solid #29abe1 !important;
}
</style>