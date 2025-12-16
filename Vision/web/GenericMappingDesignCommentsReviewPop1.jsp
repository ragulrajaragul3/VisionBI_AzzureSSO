<%@page import="com.vision.vb.TemplateNameGBMVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.WidgetWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.TemplateNameGBMVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int Ctr =0;
	int RecCount=1;
	int intRecCount = 0;
	ArrayList<TemplateNameGBMVb> arrListMain  = new ArrayList<TemplateNameGBMVb>();
	ExceptionCode exceptionCode = new ExceptionCode();
	TemplateNameGBMVb vObjComm = new TemplateNameGBMVb();
	TemplateNameGBMVb vObjMain = null;
	HttpSession httpses       = request.getSession();
	TemplateNameGBMVb templateNameGBMVb = null;
	if (request.getAttribute("commentReviewPopupList") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("commentReviewPopupList");
		vObjMain = (TemplateNameGBMVb)exceptionCode.getOtherInfo();
		arrListMain = ValidationUtil.isValid((ArrayList)exceptionCode.getResponse())?(ArrayList)exceptionCode.getResponse():new ArrayList();
	}else
		arrListMain = new ArrayList();
	intRecCount = arrListMain.size();
%>
<script>
var w=$('#center').parent().width();
var aw=(w-586)/2;
$('.white_overlaycontentreview').css('left',aw);
$('.white_overlaycontentreview').css('right',aw);
$('.white_overlaycontentreview').css('top','');
$('.white_overlaycontentreview').removeClass("top");

 $( "#lightcontentPop5" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbarCommentPop"
}); 
/* $( "#lightcontentPop" ).draggable({
    containment: "body",
    cursor: "move",
    handle:".wowwindow-controlbarCommentPop"
}); */
var tableqqq = $("#tableCommentID");
function displayCommentDetails(highid){
	var tr = '<tr><th class="ui-state-default" style = "width:100px" >Comment Details</th></tr>';
	<%for(int i=0;i<arrListMain.size();i++){%>
		if(highid=="<%=i%>"){
			<%vObjComm = arrListMain.get(i);%>
				<%if(ValidationUtil.isValid(vObjComm.getExecutionSequence())){%>
					tr+= '<tr><td nowrap id="tdID">Exe Seq</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getExecutionSequence()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getMainQuery())){%>
					tr+= '<tr><td nowrap id="tdID">Main Query</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getMainQuery()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDml1())){%>
					tr+= '<tr><td nowrap id="tdID">DML1</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getDml1()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDml2())){%>
					tr+= '<tr><td nowrap id="tdID">DML2</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getDml2()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDml3())){%>
					tr+= '<tr><td nowrap id="tdID">DML3</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getDml3()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDml4())){%>
					tr+= '<tr><td nowrap id="tdID">DML4</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getDml4()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDml5())){%>
					tr+= '<tr><td nowrap id="tdID">DML5</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getDml5()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDml6())){%>
					tr+= '<tr><td nowrap id="tdID">DML6</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getDml6()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDml7())){%>
					tr+= '<tr><td nowrap id="tdID">DML7</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getDml7()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDml8())){%>
					tr+= '<tr><td nowrap id="tdID">DML8</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getDml8()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDml9())){%>
					tr+= '<tr><td nowrap id="tdID">DML9</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getDml9()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDml10())){%>
					tr+= '<tr><td nowrap id="tdID">DML10</td><td id="tdID"> <textarea style="width :243px;height:50px;overflow: auto;border: 1px solid #29abe1;font-color:#000;" readonly="readonly">"<%=vObjComm.getDml10()%>"</textarea></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getFatalFlag1())){%>
					tr+= '<tr><td nowrap id="tdID">Fatal Flag 1</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getFatalFlag1()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getFatalFlag2())){%>
					tr+= '<tr><td nowrap id="tdID">Fatal Flag 2</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getFatalFlag2()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getFatalFlag3())){%>
					tr+= '<tr><td nowrap id="tdID">Fatal Flag 3</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getFatalFlag3()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getFatalFlag4())){%>
					tr+= '<tr><td nowrap id="tdID">Fatal Flag 4</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getFatalFlag4()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getFatalFlag5())){%>
					tr+= '<tr><td nowrap id="tdID">Fatal Flag 5</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getFatalFlag5()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getFatalFlag6())){%>
					tr+= '<tr><td nowrap id="tdID">Fatal Flag 6</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getFatalFlag6()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getFatalFlag7())){%>
					tr+= '<tr><td nowrap id="tdID">Fatal Flag 7</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getFatalFlag7()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getFatalFlag8())){%>
					tr+= '<tr><td nowrap id="tdID">Fatal Flag 8</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getFatalFlag8()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getFatalFlag9())){%>
					tr+= '<tr><td nowrap id="tdID">Fatal Flag 9</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getFatalFlag9()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getFatalFlag10())){%>
					tr+= '<tr><td nowrap id="tdID">Fatal Flag 10</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getFatalFlag10()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getLogTextFlag1())){%>
					tr+= '<tr><td nowrap id="tdID">Log Text Flag 1</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getLogTextFlag1()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getLogTextFlag2())){%>
					tr+= '<tr><td nowrap id="tdID">Log Text Flag 2</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getLogTextFlag2()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getLogTextFlag3())){%>
					tr+= '<tr><td nowrap id="tdID">Log Text Flag 3</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getLogTextFlag3()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getLogTextFlag4())){%>
					tr+= '<tr><td nowrap id="tdID">Log Text Flag 4</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getLogTextFlag4()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getLogTextFlag5())){%>
					tr+= '<tr><td nowrap id="tdID">Log Text Flag 5</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getLogTextFlag5()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getLogTextFlag6())){%>
					tr+= '<tr><td nowrap id="tdID">Log Text Flag 6</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getLogTextFlag6()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getLogTextFlag7())){%>
					tr+= '<tr><td nowrap id="tdID">Log Text Flag 7</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getLogTextFlag7()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getLogTextFlag8())){%>
					tr+= '<tr><td nowrap id="tdID">Log Text Flag 8</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getLogTextFlag8()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getLogTextFlag9())){%>
					tr+= '<tr><td nowrap id="tdID">Log Text Flag 9</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getLogTextFlag9()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getLogTextFlag10())){%>
					tr+= '<tr><td nowrap id="tdID">Log Text Flag 10</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getLogTextFlag10()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDmlStatus1())){%>
					tr+= '<tr><td nowrap id="tdID">DML Status 1</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDmlStatus1()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDmlStatus2())){%>
					tr+= '<tr><td nowrap id="tdID">DML Status 2</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDmlStatus2()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDmlStatus3())){%>
					tr+= '<tr><td nowrap id="tdID">DML Status 3</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDmlStatus3()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDmlStatus4())){%>
					tr+= '<tr><td nowrap id="tdID">DML Status 4</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDmlStatus4()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDmlStatus5())){%>
					tr+= '<tr><td nowrap id="tdID">DML Status 5</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDmlStatus5()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDmlStatus6())){%>
					tr+= '<tr><td nowrap id="tdID">DML Status 6</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDmlStatus6()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDmlStatus7())){%>
					tr+= '<tr><td nowrap id="tdID">DML Status 7</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDmlStatus7()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDmlStatus8())){%>
					tr+= '<tr><td nowrap id="tdID">DML Status 8</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDmlStatus8()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDmlStatus9())){%>
					tr+= '<tr><td nowrap id="tdID">DML Status 9</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDmlStatus9()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDmlStatus10())){%>
					tr+= '<tr><td nowrap id="tdID">DML Status 10</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDmlStatus10()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getMaker())){%>
					tr+= '<tr><td nowrap id="tdID">Maker</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getMaker()%>"></td></tr>';
				<%}%>
				<%if(ValidationUtil.isValid(vObjComm.getDateCreation())){%>
					tr+= '<tr><td nowrap id="tdID">Date Creation</td><td id="tdID"> <input type="text" style="width: 243px; height:19px;" readonly="readonly" value="<%=vObjComm.getDateCreation()%>"></td></tr>';
				<%}%>
		}
	<%}%>
	$(tableqqq).html(tr);
}

$(document).ready(function(){
	table=$('#gridtableCommentsID').dataTable( {
		"scrollY":"250px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
        "columns": [
          		  { width: "100px" },
                  { width: "205px" },
                  { width: "100px" }
              ]
	     });
 		if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height','180px');
	    }
 		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(	function () { table.fnAdjustColumnSizing(false);}, 100);
        });
		$("#gridtableCommentsID").on("click", ".activeRow",function(){
			$("#gridtableCommentsID tr").removeClass("highLight");
			$(this).addClass("highLight");
		});	    
});

</script>
<div class="wowwindow-controlbarCommentPop">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightcloseProPopup5();"></div>
	<div class="wowwindow-title"><message:message code="comments"/></div>
 </div>
	<div class="slidingDivPop5" style="display: block; width:99.3%;">
		 <table class="displayCom displayComment" id="gridtableCommentsID" style="width:100%;">
			 <colgroup>
		        <col width="100px">
				<col width="205px">
				<col width="100px">
	   		 </colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" style = "width:100px" ><message:message code="commentSeq" /></th>
		        <th class="ui-state-default" style = "width:200px" ><message:message code="comments" /></th>
		        <th class="ui-state-default" style = "width:100px" ><message:message code="dateCreated" /></th>
                </tr>
            </thead>
	        <tbody>
     <%if (intRecCount > 0){
		for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
	<tr id='<%=Ctr %>' <%if(Ctr%2 ==0){%> class="row2 activeRow" <%}else{%> class="row1 activeRow"<%}%>>
		<%vObjMain = (TemplateNameGBMVb) arrListMain.get(Ctr);%>
	
		<td id="t" style= "white-space:normal; max-width:300px; cursor:pointer" onClick="displayCommentDetails('<%=Ctr %>');">
		     <a id="aID"><%=vObjMain.getCommentSeq()%></a>
		</td>
		<td id="t" style= "white-space:normal; max-width:300px; cursor:pointer" onClick="displayCommentDetails('<%=Ctr %>');">
			<a id="aID"><%=vObjMain.getComment()%></a>
		</td>	
		<td id="t" style= "white-space:normal; max-width:300px; cursor:pointer" onClick="displayCommentDetails('<%=Ctr %>');">
			<a id="aID"><%=vObjMain.getDateCreation()%></a>
		</td>		
	<%}%>
	</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
	<tr style="height: 22px !important">
		<td width="100%" colspan=3 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
	</tr>
	<%}%>
<%if(intRecCount>0){
  //Ctr = Ctr+2;
  for(; Ctr<intRecCount; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}}%>
	</tbody>
	</table>
  <div style ="max-height:250px;overflow:auto;">
	  <table id="tableCommentID1"  width="100%" cellpadding="0" cellspacing="10" style="padding:0px 0px 0px 0px !important;">
	     <tr>
			<td colspan="3"><hr id="hrcol"></td>
		 </tr>
	  </table>
	  <table border="0"  id="tableCommentID"  width="100%" cellpadding="0" cellspacing="10" style="padding:0px 0px 0px 0px !important;"></table>
  </div>	
</div>
<style type="text/css">
.wowwindow-controlbarCommentPop{
    background: linear-gradient(#006599, #004E78) repeat scroll 0% 0% transparent;
    filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#006599', endColorstr='#004e78');
    line-height: 25px;
    overflow: hidden;
    padding: 0 5px 0 5px;
 }
 .dataTables_scrollHeadInner, .dataTables_scrollHeadInner .displayCom.dataTable{
	width:100%;
	margin:0px;
 }
 .displayComment{
    margin:0px;
 }
 .highLight{
    background-color:rgb(41, 171, 225);
 }
</style>