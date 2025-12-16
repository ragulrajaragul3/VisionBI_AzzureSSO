<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@include file="taglib_includes.jsp" %>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.TemplateNameVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0; 
	String actionType = "Clear"; 
  	int Ctr =0;
  	int pageSize = 20;
  	HttpSession httpses = request.getSession();
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	TemplateNameVb vObjMagTab   = null;
	int queryPopupLength = -1;
	ArrayList arrListMain  = null;
	int intDisplaySize     = 20;
	String popUpSelectedDesc="";
	TemplateNameVb templateNameVb = new TemplateNameVb();
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		templateNameVb = (TemplateNameVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain != null){
			intRecCount = arrListMain.size();
			if (intRecCount > 1) {
		    	for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
					vObjMagTab = (TemplateNameVb) arrListMain.get(Ctr);
		    	}
			}
		}
	}
	long totalRows = templateNameVb.getTotalRows();
	int index = (templateNameVb.getInternalStatus()==0 ? 1: templateNameVb.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > templateNameVb.getTotalRows() ? templateNameVb.getTotalRows() : (index * pageSize)) + " of " + templateNameVb.getTotalRows();
%>
<style type="text/css">
#Column{
   display: table-cell;
   width:100%;
   float:left;
}
#Column img{
   width:100%;
   float:left; 
}
#Column img:first-child{
   width:100%;
   float:left;
   margin-top: 80px;
}
#lightcontentreviewTmpDesign{
	border-top:0px !important;
	top:-5% !important; 
}
#Column > div{
	border:1px solid #DFE8F6 !important;
}
#Column > div#gridtableIDColumnDesc_wrapper{
	margin-top:0px !important;
}
#Column > div:last{
	background:repeating-linear-gradient(#DFE8F6,#DFE8F6 22px,white 22px,white 44px);
}
#Column label{
	font-size:11px;
	font-weight:bold;
	color:blue;
}
#gridtableIDColumnDesc{
	width:100%;
}
</style>

<Script>
var popUpSelectedDesc="<%=popUpSelectedDesc%>";

$('#frmMagColumnDesc #selectedSearch').keyup(function(){
	searchTableDesc($(this).val());
});
 
function searchTableDesc(inputVal){
	var table = $('#frmMagColumnDesc tbody#testDesc');
	table.find('tr').each(function(index, row)
	{
		var allCells = $(row).find('td');
		if(allCells.length> 0)
		{
			var found = false;
			allCells.each(function(index, td)
			{
				var regExp = new RegExp(inputVal, 'i');
				if(regExp.test($(td).text()))
				{
					found = true;
					return false;
				}
			});
			if(found == true)$(row).show();else $(row).hide();
		}
	});
}
$('#frmMagColumnDesc #existingSearch').keyup(function(){
	searchTableExistingDesc($(this).val());
});
 
function searchTableExistingDesc(inputVal){
	var table = $('#frmMagColumnDesc tbody#confirmtestDesc');
	table.find('tr').each(function(index, row)
	{
		var allCells = $(row).find('td');
		if(allCells.length> 0)
		{
			var found = false;
			allCells.each(function(index, td)
			{
				var regExp = new RegExp(inputVal, 'i');
				if(regExp.test($(td).text()))
				{
					found = true;
					return false;
				}
			});
			if(found == true)$(row).show();else $(row).hide();
		}
	});
}	

$( "#lightcontentreviewTmpDesign" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
 
function fnSelectDesc(obj){
	var dataname=$('#frmMagColumnDesc tbody > tr#'+obj).attr('data-name');
	if(dataname == "selected"){
		$('#frmMagColumnDesc tbody > tr#'+obj).removeAttr('style');
		$('#frmMagColumnDesc tbody > tr#'+obj).attr('data-name','');
	}else{
		$('#frmMagColumnDesc tbody > tr#'+obj).css('background-color','#29abe1');
		$('#frmMagColumnDesc tbody > tr#'+obj).attr('data-name','selected');
	}
}
function fnRemoveSelectDesc(obj){
	var dataname=$('#frmMagColumnDesc tbody#testDesc > tr#'+obj).attr('data-name');
	if(dataname == "removeselected"){
		$('#frmMagColumnDesc tbody#testDesc > tr#'+obj).removeAttr('style');
		$('#frmMagColumnDesc tbody#testDesc > tr#'+obj).attr('data-name','');
	}else{
		$('#frmMagColumnDesc tbody#testDesc > tr#'+obj).css('background-color','#29abe1');
		$('#frmMagColumnDesc tbody#testDesc > tr#'+obj).attr('data-name','removeselected');
	}
}
function fnConfirmSelectedDesc(){
  var validationRulID = new Array();
  $('#frmMagColumnDesc tbody#testDesc > tr').each(function(){
	  validationRulID.push($(this).find('td').html());
  });
  $('#frmMagColumnDesc .display1 > tbody > tr').each(function() {
	var dataname=$(this).attr('data-name');
	var id=$(this).attr('id');
	var exists=$(this).find('td').html();
	  var tmpCheck = validationRulID.indexOf(exists);
		if(tmpCheck == '-1'){
			if(dataname == "selected"){
				$('#frmMagColumnDesc #testDesc').append("<tr>"+$(this).html()+"</tr>");
				$('#frmMagColumnDesc #testDesc').find('tr').removeAttr('onClick');
				$('#frmMagColumnDesc #testDesc').find('tr').attr('data-name','');
			}
		}
 });
  $('#frmMagColumnDesc tbody#testDesc > tr').each(function(i) {
	  $(this).attr('id','remove'+i);
	  $(this).attr('onClick',"fnRemoveSelectDesc('remove"+i+"')");
  });
  $( "#frmMagColumnDesc tbody#testDesc > tr:odd" ).attr( "class", "row1");
  $( "#frmMagColumnDesc tbody#testDesc > tr:even" ).attr( "class", "row2");
   $('#frmMagColumnDesc .display1 > tbody > tr').each(function() {
		var dataname=$(this).attr('data-name');
		if(dataname == "selected"){
			$(this).attr('data-name','');
			$(this).removeAttr('style');
		}
	 });	
}
function fnDeleteSelectedDesc(obj){
	$('#frmMagColumnDesc tbody#testDesc > tr').each(function() {
		if($(this).attr('data-name')=="removeselected"){
			$(this).remove();
		}
	 });
}
</Script>
<FORM NAME="frmMagColumnDesc" METHOD="POST" id="frmMagColumnDesc">
	<input type="hidden" name="dynIndex" id="dynIndex" value=""/>
	<div class="slidingDivOne" style="display: block;padding-top:0px !important;border:none !important;padding-bottom:0px !important;">
		<div id="Column">
			<label style="margin-top:5px;margin-bottom:5px;"><message:message code='search' /> : <input style="width:296px;margin-top:5px;margin-bottom:5px;" type="text" id="existingSearch" class=" x-form-text x-form-field" ></input></label>
			 <table class="display1" id="gridtableIDColumnDesc" style="border:1px solid #DFE8F6 !important;margin-left:0px !important;margin-right:10px !important;">
		   	    <colgroup>
				        <col width="70px">
				 </colgroup>
				 	<thead>
						<tr>
							<th class="ui-state-default" nowrap><message:message code='columnName' /> </th>
						</tr>
					</thead>
					<tbody id="confirmtestDesc">
				   <%if (intRecCount > 1) {
				    	for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
							vObjMagTab = (TemplateNameVb) arrListMain.get(Ctr);
							%>
							<%if(vObjMagTab.getRefColumn()!=""){ %> 
						     	<tr id='dynamicDesc<%=Ctr%>' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%> data-name="" onClick="fnSelectDesc('dynamicDesc<%=Ctr%>');">
									<td id="t" style="color:#000;" class="balchk<%=Ctr%>"><%=vObjMagTab.getRefColumn()%></td>
								</tr>
							<%}%>		
						<%}%>
				    <%}else{%>
				   <tr style="height: 22px !important">
						<td width="130% !important" colspan=2 align=center style="color: red; text-align: center;"><message:message code='sorryNoRecordsFound' /></td>
				  </tr>
				<%}%>
				</tbody>
			</table>
		</div>
		<div id="Column" style="width: 32px;padding: 0px 5px;">
			<img src="images/col_right.png"  onClick="fnConfirmSelectedDesc()" />
			<img src="images/col_left.png" onClick="fnDeleteSelectedDesc()" />
		</div>
		<div id="Column">
			<label style="margin-top:5px; margin-bottom:5px;"><message:message code='search' />  : <input style="width:296px;margin-top:5px;margin-bottom:5px;" type="text" id="selectedSearch" class=" x-form-text x-form-field" ></input></label>
			 <table class="display1" id="gridtableIDColumnDesc" style="border:1px solid #DFE8F6 !important;margin-left:0px !important;margin-right:0px !important;">
		   	    <colgroup>
				        <col width="70px">
				        <col width="300px">
				 </colgroup>
				 	<thead>
						<tr>
							<th class="ui-state-default" nowrap><message:message code='columnName' /></th>
						</tr>
					</thead>
					<tbody id="testDesc">
				</tbody>
			</table>
		</div>
</div>
</FORM>