<%@page import="org.mvel2.ast.Contains"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.controller.KpiProcessController"%>
<%@page import="com.vision.vb.KPIProcessRoutingDetailsVb"%>
<%@page import="com.vision.vb.KPIProcessRoutingVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.KPIProcessDefinitionWb"%>
<%@page import="com.vision.vb.KPIProcessDefinitionDetailsVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	String str = "";
  	ArrayList<KPIProcessRoutingDetailsVb> arrListMainTemp = new ArrayList();
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	int Ctr2 = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	String indexVal = null;;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	Boolean kpiSelected = false;
	KPIProcessRoutingDetailsVb vObjMain = null;
	String appraiserKpiChecked = "";
	String appraiserKpiDescChecked = "";
	KPIProcessRoutingDetailsVb vObjMainTmp = null;
	ExceptionCode exceptionCode = null;
	String actionType = null;
	String operationType = "";
	ArrayList arrtmp = new ArrayList();
	
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("appraiserKpi") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("appraiserKpi");
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
		vObjMain = (KPIProcessRoutingDetailsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		indexVal = exceptionCode.getErrorSevr();
		arrtmp = (ArrayList)exceptionCode.getRequest();
		operationType = (String)arrtmp.get(0);
		appraiserKpiChecked = (String)arrtmp.get(1);
 	}
 	if(operationType.equalsIgnoreCase("move")){
 		arrListMain = (ArrayList)session.getAttribute("kpiList");
 		intRecCount = arrListMain.size();
 	}
 	int ofRows = 0;
 	pageSize = pageSize * vObjMain.getCurrentPage();
 	/* if(vObjMain.getCurrentPage() == 1){ */
	if(pageSize > intRecCount){
		ofRows = intRecCount;
	}else{
		ofRows = pageSize; 
	}
 	/* } */
 	long totalRows = vObjMain.getTotalRows();
 	int rowsCount = (arrListMain.size() < pageSize ? arrListMain.size(): pageSize);
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getCurrentPage() == 0 ? 1: vObjMain.getCurrentPage());
 	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ofRows +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ intRecCount;
 	
%>
<script>

$( "#lightcontentSelection" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
function fnAppValidToSubmit(){
	var intCount =document.frmAppraiserKpi.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmAppraiserKpi.elements[intLoop].checked == true &&
			document.frmAppraiserKpi.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function fnSelectAppraiserKpiMax(){
	$('table.display2 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var lev=$(this).closest('tr > td > input').attr('class');
			var id =$(this).closest('tr > td > input').attr('id');
			checkedAppraiserKpis(id,lev);
    });
}
function checkedAppraiserKpis(id,level){
  var apprKpiSelected =  document.getElementById('txtKpiId'+level+'').value;
  var apprKpiSelectedDesc =  document.getElementById('txtKpiIdDesc'+level+'').value;
  if($('#'+id+'').prop('checked')==true){
	   if(apprKpiSelected!=""){
		    
		   if(!stringHasValue(document.getElementById('appraiserKpiChecked').value)){
		   	  	document.getElementById('appraiserKpiChecked').value=apprKpiSelected;
		   	  	document.getElementById('appraiserKpiDescChecked').value=apprKpiSelectedDesc;
		   }else{
			   	var getKPI=new Array();
			    getKPI.push($('#appraiserKpiChecked').val());
			    getKPI=getKPI.join(',').split(',');
		      	var checkKPI = getKPI.indexOf(apprKpiSelected);
		        if(checkKPI == '-1'){
			   		$('#appraiserKpiChecked').val($('#appraiserKpiChecked').val()+','+apprKpiSelected);
			   		$('#appraiserKpiDescChecked').val($('#appraiserKpiDescChecked').val()+','+apprKpiSelectedDesc);
		        }
		   }
	   }
  }
}
function removeUncheckedAppKpi(id,level){
	if($('#'+id+'').prop('checked')==false){
		var list = $('#appraiserKpiChecked').val();
		var desc = $('#appraiserKpiDescChecked').val();
		var value = $('#txtKpiId'+level).val();
	  	var values = list.split(',');
	  	var descs = desc.split(',');
		 for(var i = 0 ; i < values.length ; i++) {
		    if(values[i] == value) {
		      values.splice(i, 1);
		      descs.splice(i, 1);
		      $('#appraiserKpiChecked').val(values.join(','));
		      $('#appraiserKpiDescChecked').val(descs.join(','));
		    }
		  }
	  	return list;
		}
}
function fnClose(){
	top.opener.document.frmKpiProcess.htxtshowpopup.value = "false";
}
function fnSelectedKpi(){
	fnSelectAppraiserKpiMax();
	var idc = document.frmAppraiserKpi.txtIndexVal.value;
	$('#txtKPIProcessRoutingDetails'+idc).val($('#appraiserKpiChecked').val());
	document.getElementById('txtAppraiserKpi'+idc).checked=true;
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('body > #commonOverlay').remove();
}
function navPage(d){
	fnSelectAppraiserKpiMax();
	var index = parseInt(document.getElementById("txtCurrentPage").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
function refreshDataProvider(start){
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	document.getElementById("txtInternalStatus").value = start;  
	queryString = $("#frmAppraiserKpi").serialize();
	document.getElementById('lightcontent').style.display='none';
    document.getElementById('fadecontent').style.display='none';
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;
   	showProgressBar(); 
   	$('.slidingDivreview').css('width','580px');
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'AppraiserKpi.html?',
	data : queryString,
    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
    success: function(output) {
     if(output!="" && output!="0"){
    	 hideProgressBar();
    	 document.getElementById('lightcontentreview').style.display='block';
    	  $('.slidingDivreview').html(output);
    	  /* fnCheckedAppraiserKpis(); */
        }
    }
 });
}
function fnCheckedAppraiserKpis(){
	var idc = document.frmAppraiserKpi.txtIndexVal.value;
	$('#txtKpiAppArray').val(document.getElementById("txtKPIProcessRoutingDetails"+idc).value);
	if(stringHasValue($('#txtKpiAppArray').val())){
		$('#appraiserKpiChecked').val($('#txtKpiAppArray').val());
	}
	var array = $('#txtKpiAppArray').val().split(",");
	$.each(array,function(i){
   		for(var s=0;s < $('#txtAppraiserKpi').val();s++){
 			if($('#txtKpiId'+s).val() == array[i]){
 				$('#chkAppraiserKpi'+s).prop('checked','true');
 			}
   		}
	});
}
function fnSelectallAppraiserKpi(chkAllName){
	var eles =document.getElementsByTagName('input');
	var flag=false;
	for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,7) !='chkQust'  || eles[i].name == 'chkAll' || eles[i].name == 'chkAllAssigment'){
			continue;
		}
		eles[i].checked=document.getElementById(chkAllName).checked;
	} 	
}
function fnSelectallAppraiserKpi(ctrlName){
     var count1=document.frmAppraiserKpi.totalKpi.value;
	 for(var intLoop = 0; intLoop < count1; intLoop++){
		if (document.getElementById('chkAppraiserKpi'+intLoop).checked == false){
	    	document.getElementById('chkAppraiserKpi'+intLoop).checked = true;
	    	$("table.display2 > tbody > tr#"+intLoop+"").css('background-color','#29abe1');
		   	$("table.display2 > tbody > tr#"+intLoop+" a").css('color','#000');
		}else if (document.getElementById('chkAppraiserKpi'+intLoop).checked == true){
	    	document.getElementById('chkAppraiserKpi'+intLoop).checked = false;
		}
	 }
	 
}
function fnEachselectallLocalApp(highid){
	 $("table.display2 > tbody > tr").removeAttr('style');
	 $("table.display2 > tbody > tr td a").css('color','#000');

	 $('table.display2 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
		   	$("table.display2 > tbody > tr#"+highid+"").css('background-color','#29abe1');
		   	$("table.display2 > tbody > tr#"+highid+" a").css('color','000');
			
	 });
}
$(document).ready(function(){
	var array = $('#appraiserKpiChecked').val().split(",");
	$.each(array,function(i){
   		for(var s=0;s < $('#txtAppraiserKpi').val();s++){
 			if($('#txtKpiId'+s).val() == array[i]){
 				$('#chkAppraiserKpi'+s).prop('checked','true');
 				$("table.display2 > tbody > tr#"+s+"").css('background-color','#29abe1');
 			}  		
   		}
	});
});
</script>
<FORM NAME="frmAppraiserKpi" METHOD="POST" id="frmAppraiserKpi">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtAppraiserKpi" id="txtAppraiserKpi" value="<%=intRecCount%>"/>
<input type="hidden" id="totalKpi" value="<%=arrListMain.size()%>"/>
<input type="hidden" name="txtIndexVal" id="txtIndexVal" value="<%=indexVal%>"/>

<input type="hidden" name="navPagePos" value="move"/>

<input type="hidden" name="rowCount" id="rowCount" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" id="txtKpiAppArray" value="">
<input type="hidden" name="appraiserKpiChecked" id="appraiserKpiChecked" value="<%=appraiserKpiChecked%>">
<input type="hidden" name="appraiserKpiDescChecked" id="appraiserKpiDescChecked" value="<%=appraiserKpiDescChecked%>">

	<table class="display2" id="gridtableID" style="width:97%;table-layout: fixed; overflow: hidden;border-collapse:collapse !important;
	border-right: 2px solid #DFE8F6 !important;	border-left: 2px solid #DFE8F6 !important;border-bottom: 2px solid #DFE8F6 !important;margin-left: 10px">
		 <colgroup>
	        <col width="25px">
	        <col width="70px">
	        <col width="300px">
	       	</colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectallAppraiserKpi('chkAll')"/></th>
				<th class="ui-state-default" nowrap><message:message code="kpiId" /></th>
				<th class="ui-state-default" nowrap><message:message code="description" /></th>
				</tr>
            </thead>
	        <tbody>
	        
		<%
		int totalDisp = 0;
		int curPage = 0;
		if (intRecCount > 0){%>
			<%
			curPage = vObjMain.getCurrentPage();
			int curPage1 = curPage - 1;
			int startCount = 20 * curPage1;
			totalDisp = 20 * curPage;  
			%>
			
		<%for(Ctr=startCount; Ctr < totalDisp; Ctr++){
		if(Ctr < arrListMain.size()){
			Ctr2 = Ctr; 
		%>
			<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
			<%vObjMain = (KPIProcessRoutingDetailsVb) arrListMain.get(Ctr);%>
			<td align="center" id="ch">
				<input onClick="fnEachselectallLocalApp('<%=Ctr %>n');removeUncheckedAppKpi('chkAppraiserKpi<%=Ctr%>','<%=Ctr%>')" class="<%=Ctr%>" type="checkbox" name="chk<%=Ctr%>" id="chkAppraiserKpi<%=Ctr%>">
			</td>
			<td id="t" class="chkpi">
				<a id="<%=vObjMain.getKpiId()%>" title="<%=vObjMain.getKpiId()%>" ><%=(vObjMain.getKpiId())%></a>
			</td>
			<td id="t">
				<a id="aID" title="<%=vObjMain.getKpiDesc()%>" ><%=vObjMain.getKpiDesc()!=null?((vObjMain.getKpiDesc().length()>55)?vObjMain.getKpiDesc().substring(0,55)+"..":vObjMain.getKpiDesc()):""%></a>
				<input type="hidden" id ="txtKpiId<%=Ctr%>" name="txtKpiId<%=Ctr%>" value="<%=vObjMain.getKpiId()%>">
				<input type="hidden" name="txtKpiIdDesc<%=Ctr%>" value="<%=vObjMain.getKpiDesc()%>">
				<input type="hidden" name="txtCountry<%=Ctr%>" value="<%=vObjMain.getCountry()%>">
				<input type="hidden" name="txtLeBook<%=Ctr%>" value="<%=vObjMain.getLeBook()%>">
				<input type="hidden" name="txtKpiProcessDefId<%=Ctr%>" value="<%=vObjMain.getKpiProcessDefId()%>">
				<input type="hidden" name="txtKpiVersionId<%=Ctr%>" value="<%=vObjMain.getKpiVersionId()%>">
				<input type="hidden" name="txtStaffId<%=Ctr%>" value="<%=vObjMain.getStaffId()%>">
				<input type="hidden" name="txtAppraiserStaffId<%=Ctr%>" value="<%=vObjMain.getAppraiserStaffId()%>">
			</td>
			<%}}%>
			</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=6 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>

<!-- For Grid -->
<%if(intRecCount<21){
  //Ctr = Ctr+2;
  for(; Ctr2<=intDisplaySize; Ctr2++){%>
  	<tr <%if(Ctr2%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
  	<td id="ch">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}
  } %>
  <%if(Ctr2 < totalDisp && curPage != 1){
  //Ctr = Ctr+2;
  for(; Ctr2<=totalDisp-2; Ctr2++){%>
  	<tr <%if(Ctr2%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
  	<td id="ch">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}
  } %>
	</tbody>
	</table>
 <% if (intRecCount > 1){%>
	<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
    	<%int Ctr3 = Ctr2 + 1;%>
     	<message:message code="displayingRecords" /> <%=(((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ofRows +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ intRecCount%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if (Ctr3 < intRecCount){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
<div id="btnOnlyClose">
  <tr>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width:35px" class="button approve" onclick="fnSelectedKpi()" title="<message:message code="ok" />"><message:message code="ok" /></a>
      </div>
    </td>
</tr>
</div>
</FORM>
<style>
.display2 td#ch
{
	/*padding: 0 1.4em;*/
	border: 1px solid #DFE8F6 !important;
    overflow-x: hidden;
    overflow-y: hidden;
    white-space: nowrap;
    width:8%;
}
.display2
{
	border-collapse:collapse !important;
	border-right: 2px solid #DFE8F6 !important;
	border-left: 2px solid #DFE8F6 !important;
	border-bottom: 2px solid #DFE8F6 !important;
}
.display2 td#ch
{
	/*padding: 0 1.4em;*/
	border: 1px solid #DFE8F6 !important;
    overflow-x: hidden;
    overflow-y: hidden;
    white-space: nowrap;
    width:1%;
}

.display2 td#t
{
	word-wrap:break-word;
	padding-left: 5px;
	/*padding: 0 1.4em;*/
	border: 1px solid #DFE8F6 !important;
    overflow-x: hidden;
    overflow-y: hidden;
    white-space: nowrap;
    width:auto;
    font-weight:normal;
}
</style>
<script>
	fnCheckedAppraiserKpis();
</script>