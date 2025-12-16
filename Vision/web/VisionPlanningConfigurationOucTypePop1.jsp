<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.VisionPlanningConfigurationVb"%>
<%@page import="com.vision.vb.PlanningLinesVb"%>
<%@page import="com.vision.vb.PlanningOucVb"%>
<%@page import="com.vision.vb.PlanningTabsVb"%>
<%@page import="com.vision.vb.BudgetForecastVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0; 
	String actionType = "Clear";   
  	//String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S"; 
  	int Ctr =0;
  	int pageSize = 20;
  	int vpRecordCount = 0;
  	HttpSession httpses = request.getSession();
  	ArrayList<PlanningTabsVb> planningTabsAC = null;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	VisionPlanningConfigurationVb visionPlanningConfigurationVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	//VisionPlanningConfigurationVb vObjMain = null;
	PlanningLinesVb selectPlanningLineVb = null;
	PlanningOucVb tmpPlanningOucVb = null;
	PlanningTabsVb planningTabTempVb = null;
	BudgetForecastVb tempBFVb = null;
	ArrayList budgetForecastAC = null;

	ArrayList statusArrayC1 = null;
	ArrayList recordIArrayC1 = null;
	ArrayList dataSourceArrayC = null;
	ArrayList monthArrayC = null;
	String stYear="";
	String pageData="";
	ArrayList<NumSubTabVb> templateArrayC = null;
	ArrayList statusAC = null;
	ArrayList recordAC = null;
	ArrayList oucTypeArrayC = null;
	ArrayList mrlAttrLevelArrayC = null;
	//ArrayList vpiDetailsArrayC = null;
	int intBalPopRecCount =0;
	int intOucPopRecCount =0;
	int intMrlPopRecCount =0;
	int intPopDisplaySize= 11;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	
	if(httpses.getAttribute("pageLoadValues") != null ){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
	     	oucTypeArrayC = (ArrayList) list.get(8);
			intBalPopRecCount = oucTypeArrayC.size();
			pageData = (String) list.get(15);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		visionPlanningConfigurationVb = new VisionPlanningConfigurationVb();
		planningTabsAC = new ArrayList();
		PlanningTabsVb planningTabsVb= new PlanningTabsVb();
		planningTabsAC.add(planningTabsVb);
		visionPlanningConfigurationVb.setPlanningTabsList(planningTabsAC);
	}
%>	
<script>
var balPopRecCount=<%=intBalPopRecCount%>;
var count2 = $(".slidingDivreviewpopup > #gridtableID > #oucType > tr > td#ch > input[type='checkbox']:checked").length;	
</script>
<div class="wowwindow-controlbar">
	<div onclick="lightclosereviewoucpopup(count2);" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="oucTypes" /></span>
	</div>
	<input type="hidden" name="popouclevel" id="popouclevel" value=""/>
	
    <div class="slidingDivreviewpopup" style="display: block;width :375px;border-color: #34549A;border-width: 3px;border-bottom-width: 3px;padding-bottom: 0px !important;">
		 <table class="display1" id="gridtableID" style="width:95%;table-layout: fixed; overflow: hidden;">
			 <colgroup>
		        <col width="6px">
		        <col width="30px">
		        <col width="45px">
	   		 </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectall('chkAll')"/></th>
				<th class="ui-state-default" nowrap><message:message code="oucTypes" /></th>
				<th class="ui-state-default" nowrap><message:message code="description" /></th>
			  </tr>
            </thead>
	        <tbody  id="oucType">
					<% for (Ctr = 0; Ctr < oucTypeArrayC.size(); Ctr++){
						vObjNumTab = (NumSubTabVb) oucTypeArrayC.get(Ctr);
					%>
			      	<tr id='<%=Ctr %>k' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
						<td align="center" id="ch">
							<input onClick="fnOUCEachselectall('<%=Ctr %>k')" class="checkbox" type="checkbox" name="oucTypechk<%=Ctr%>" id="oucTypechk<%=Ctr%>">
						</td>
						<td id="t"><%=vObjNumTab.getNumSubTab()%></td>
						<td id="t"><%=vObjNumTab.getDescription().trim()%></td>
					</tr>
					<%}%>
		
	<%if(intBalPopRecCount<intPopDisplaySize){
	 for(Ctr = intBalPopRecCount; Ctr<=intPopDisplaySize; Ctr++){
	 %>
	 	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%> id='bal<%=Ctr %>k'>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	  </tr>
	<%}
	  }
	%>
			</tbody>
		</table>

<table id="btnOnlyClose" border="0" align="center" width="100%">
  <tr>
    <td >
       <a href="#" style="width: 35px !important;" class="button approve" title="<message:message code="ok" />" onclick="fnOUCClose(count2)"><message:message code="ok" /></a>
    </td>
  </tr>
</table>

	</div>

<script>
function fnSelectall(chkAllName){
	var checkSelect= $("#gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked");
	 if(checkSelect == true){
		 $(".slidingDivreviewpopup > #gridtableID > #oucType > tr > td#ch > input[type='checkbox']").prop("checked", true);
    }else{
		 $(".slidingDivreviewpopup > #gridtableID > #oucType > tr > td#ch > input[type='checkbox']").prop("checked", false);

    }}

function fnOUCEachselectall(highid){
	 $("table.display1 > tbody > tr").removeAttr('style');
	 $("table.display1 > tbody > tr td a").css('color','#000');

	 $('table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
			
	 });
}

function lightclosereviewoucpopup(level){
var count = $(".slidingDivreviewpopup > #gridtableID > #oucType > tr > td#ch > input[type='checkbox']:checked").length;
	document.getElementById('lightcontentreviewpopup').style.display='none';
	document.getElementById('fadecontentreviewpopup').style.display='none';
	
	if(stringHasValue(document.getElementById('htxtSelectedOucTypes'+level+'').value)){
		$('#txtOUCType'+level+'').prop('checked',true);
	}else{
		$('#txtOUCType'+level+'').prop('checked',false);
	}
	$('#commonOverlay').remove();
}

function fnOUCClose(level){
	var oucVal="";
	for(var intidx= 0; intidx<balPopRecCount; intidx++ ){
		if(document.getElementById("oucTypechk"+intidx).checked){
			oucVal=oucVal+$('.slidingDivreviewpopup > #gridtableID > #oucType > tr#'+intidx+'k > td:eq(1)').text()+",";
		}
	}

	oucVal=oucVal.substring(0,oucVal.length-1);
	var count = $(".slidingDivreviewpopup > #gridtableID > #oucType > tr > td#ch > input[type='checkbox']:checked").length;
	if(count<1){
	   showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectatleastoneoucTypes' javaScriptEscape='true' />", "error", '');
		return false;
	}
	
	document.getElementById('htxtSelectedOucTypes'+level+'').value=oucVal;
	document.getElementById('htxtOUCType'+level+'').value=oucVal;
	if(stringHasValue(document.getElementById('htxtSelectedOucTypes'+level+'').value)){
		$('#txtOUCType'+level+'').prop('checked',true);
	}

	
	 document.getElementById('lightcontentreviewpopup').style.display='none';
	 document.getElementById('fadecontentreviewpopup').style.display='none';
	 $('#commonOverlay').remove();    
}
</script>