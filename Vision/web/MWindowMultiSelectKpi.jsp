<%@page import="com.vision.util.CommonUtils"%>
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
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	ArrayList checkedList = new ArrayList();
  	String checkedSelKpi = "";
  	String checkedSelKpiDesc = "";
  	String kpiTypeChecked = "";
  	String targetChecked = "";
  	String displayTargetChecked = "";
  	String sequenceChecked = "";
  	String budgetQueryChecked = "";
  	String weightageChecked = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	String operationSel = "";
	KPIProcessDefinitionDetailsVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("multiSelectKpi") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("multiSelectKpi");
		arrListMain = (ArrayList)exceptionCode.getResponse();  
		intRecCount = arrListMain.size();
		vObjMain = (KPIProcessDefinitionDetailsVb)exceptionCode.getOtherInfo();
		operationSel = (String)exceptionCode.getErrorMsg();
		if(exceptionCode.getRequest() != null)
			checkedList = (ArrayList)exceptionCode.getRequest();
		if(checkedList.size() > 0){
			checkedSelKpi = (String)checkedList.get(0);
			checkedSelKpiDesc = (String)checkedList.get(1);
			displayTargetChecked = (String)checkedList.get(2);
			weightageChecked = (String)checkedList.get(3);
			targetChecked = (String)checkedList.get(4);
			budgetQueryChecked = (String)checkedList.get(5);
			kpiTypeChecked = (String)checkedList.get(6);
		}	
			
 	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getCurrentPage()==0 ? 1: vObjMain.getCurrentPage());
 	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>
<script>
if(document.getElementById('lightcontent')){
    var c=$('#lightcontent').attr('class');
    if( (c=='white_overlaycontent ui-draggable expand1') && (c=='white_overlaycontent expand1')){
        c='white_overlaycontent ui-draggable expand';
    }
    if( (c!='white_overlaycontent ui-draggable expand') && (c!='white_overlaycontent expand')){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
	}
} 
$( "#lightcontentselect" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});

function fnAppValidToSubmit(){
	var intCount =document.frmMultiKpi.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmMultiKpi.elements[intLoop].checked == true &&
			document.frmMultiKpi.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function fnSelectedKpi(){
	fnSelectKpiMax();
 	document.frmMultiKpi.chkAll.checked = false;
 	if (!stringHasValue($('#htxtKpiChecked').val())){
  	 	$.msgBox({
		    title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertSelectOneKpi' javaScriptEscape='true' />",
		    type:"error"
		});
  		return;
	}
	fnSelectedKpiDetails();
	document.getElementById('lightcontentselect').style.display='none';
	document.getElementById('fadecontentselect').style.display='none';
	$('#commonOverlay').remove();
}
function navPage(d){
	fnSelectKpiMax();
	$('#operationSelect').val("move");
	var index = parseInt(document.getElementById("txtCurrentKpiPage").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}

var kpiId=new Array();
var kpiDesc = new Array();
var kpiDispTarget = new Array();
var kpiIdWeightage = new Array();
var kpiIdTarget = new Array();
var kpiIdBudget = new Array();
var kpiIdType = new Array();


function checkedKpis(id,level){
  var KpiSelected =  document.getElementById('txSelectedtKpiId'+level+'').value;
  var KpiSelectedDesc =  document.getElementById('txtSelectedKpiIdDesc'+level+'').value;
  var KpiDisplayTarget =  document.getElementById('txtSelectedDisplayTarget'+level+'').value;
  var KpiWeightage =  document.getElementById('txtSelectedWeightage'+level+'').value;
  var KpiTarget =  document.getElementById('txtSelectedTarget'+level+'').value;
  var KpiBudgetQuery =  document.getElementById('txtSelectedBudgetQuery'+level+'').value;
  var KpiSelType =  document.getElementById('txtSelectedKpiType'+level+'').value;
  
  /* if($('#'+id+'').prop('checked')==true){ */
	   if(KpiSelected!=""){
	   	
	   	var list = $('#htxtKpiChecked').val();
	   	var values = list.split(',');
		    kpiId.push(KpiSelected);
		    kpiDesc.push(KpiSelectedDesc);
		    kpiDispTarget.push(KpiDisplayTarget);
		    kpiIdWeightage.push(KpiWeightage);
		    kpiIdTarget.push(KpiTarget);
		    kpiIdBudget.push(KpiBudgetQuery);
		    kpiIdType.push(KpiSelType);
		    

		    if(!stringHasValue(document.getElementById('htxtKpiChecked').value)){
			   	  	document.getElementById('htxtKpiChecked').value=kpiId;
			   	  	document.getElementById('htxtKpiDescChecked').value=kpiDesc;
			   	  	document.getElementById('checkedDisplayTarget').value=kpiDispTarget;
			   	  	document.getElementById('checkedWeightage').value=kpiIdWeightage;
			   	  	document.getElementById('checkedTarget').value=kpiIdTarget;
			   	  	document.getElementById('checkedBudgetQuery').value=kpiIdBudget;
			   	  	document.getElementById('checkedKpiType').value=kpiIdType;
			   }else{
				      var getKPI=new Array();
				      getKPI.push($('#htxtKpiChecked').val());
				      getKPI=getKPI.join(',').split(',');
			      	  var checkKPI = getKPI.indexOf(KpiSelected);
			          if(checkKPI == '-1'){
						    $('#htxtKpiChecked').val($('#htxtKpiChecked').val()+','+KpiSelected);
					   		$('#htxtKpiDescChecked').val($('#htxtKpiDescChecked').val()+'|'+KpiSelectedDesc);
					   		$('#checkedDisplayTarget').val($('#checkedDisplayTarget').val()+','+KpiDisplayTarget);
					   		$('#checkedWeightage').val($('#checkedWeightage').val()+','+KpiWeightage);
					   		$('#checkedTarget').val($('#checkedTarget').val()+','+KpiTarget);
					   		$('#checkedBudgetQuery').val($('#checkedBudgetQuery').val()+','+KpiBudgetQuery);
					   		$('#checkedKpiType').val($('#checkedKpiType').val()+','+KpiSelType);
					 }
			   }
	  /*  } */
  }
}
function removeUncheckedKpi(id,level){
   
	if($('#'+id+'').prop('checked')==false){
		
		var list = $('#htxtKpiChecked').val();
		var desc = $('#htxtKpiDescChecked').val();
		var disTarget =	$('#checkedDisplayTarget').val();
		var weigts = $('#checkedWeightage').val();
		var targ = $('#checkedTarget').val();
		var query = $('#checkedBudgetQuery').val();
		var kpiTypes = $('#checkedKpiType').val(); 
		
		var value = $('#txSelectedtKpiId'+level).val();
		
	  	var values = list.split(',');
	  	var descs = desc.split(',');
	  	var disps = disTarget.split(',');
	  	var weightages = weigts.split(',');
	  	var targets = targ.split(',');
	  	var querys = query.split(',');
	  	var types = kpiTypes.split(',');
	  	
		 for(var i = 0 ; i < values.length ; i++) {
		    if(values[i] == value) {
		      values.splice(i, 1);
		      descs.splice(i, 1);
		      disps.splice(i, 1);
		      weightages.splice(i, 1);
		      targets.splice(i, 1);
		      querys.splice(i, 1);
			  types.splice(i, 1);
		       
		      $('#htxtKpiChecked').val(values.join(','));
		      $('#htxtKpiDescChecked').val(descs.join('|'));
		      $('#checkedDisplayTarget').val(disps.join(','));
		      $('#checkedWeightage').val(weightages.join(','));
		      $('#checkedTarget').val(targets.join(','));
		      $('#checkedBudgetQuery').val(querys.join(','));
		      $('#checkedKpiType').val(types.join(','));
		      
		    }
		  }
	  	return list;
		}
	
}
function refreshDataProvider(start){
	document.getElementById("txtCurrentKpiPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	document.getElementById("txtInternalStatus").value = start;  
	queryString = $("#frmMultiKpi").serialize();
	document.getElementById('lightcontent').style.display='none';
    document.getElementById('fadecontent').style.display='none';
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MultiSelectKpi.html?',
	    data :queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 beforeSend: function (){
           		 showProgressBar();
         },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontentselect').style.display='block';
		    	document.getElementById('fadecontentselect').style.display='block';
         },
		 	  success: function(output) {
			 	 if(output!=""){
				 	$('.slidingDivselect').html(output);
				 	var array = $('#htxtKpiChecked').val().split(",");
				   	  $("#frmMultiKpi > table.display1 > tbody > tr").each(function() {
		   		 	var val=$(this).find('td:eq(1) > a').html();
		   		 	var trId=$(this).attr('id');
			   	        if ($.inArray(val, array) < 0) {
					    }else {
				 		    $("#frmMultiKpi > table.display1 > tbody > tr#"+trId+"").css('background-color','#29abe1');
				 		    
				 			$('#chkSelected'+val).prop('checked','true');
				        }
			  	});
			      }else{
			 		$('.slidingDivselect').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}

function fnSelectallLocal(ctrlName){
	 $("table.display3 > tbody > tr").removeAttr('style');
	 $("table.display3 > tbody > tr td a").css('color','#000');
	 
	 var checkSelect= $("#gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked");
	 if(checkSelect == true){
		 $("#gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked", true);
     }else{
		 $("#gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked", false);
    }
     $('#gridtableID > tbody > tr td#ch input[type="checkbox"]').each(function() {
        if(checkSelect ==true){
			$(this).prop("checked", true);
        }else{
        	$(this).prop("checked", false);
        }
	});
	
     $('table.display3 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
		   	$("table.display3 > tbody > tr#"+highid+"").css('background-color','#29abe1');
		   	$("table.display3 > tbody > tr#"+highid+" a").css('color','#000');
			
     });
}

function fnSelectKpiMax(){
	$('table.display3 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var lev=$(this).closest('tr > td > input').attr('class');
			var id =$(this).closest('tr > td > input').attr('id');
			var tmpSe = document.getElementById('txSelectedtKpiId'+lev).value;
			checkedKpis(id,lev);
    });
}

function fnCheckedSelectedKpis(){
	var array = [];
	/* if($('#operationSelect').val() != 'move'){ */
		$('#txtKpiArray').val($('#kpiArray').val());
		$('#txtKpiDescArray').val($('#kpiDescArray').val());
		$('#txtKpiDispTargetArray').val($('#kpiDisTargetArray').val());
		$('#txtKpiWeigtageArray').val($('#kpiWeightageArray').val());
		$('#txtKpiTargetArray').val($('#kpiTargetArray').val());
		$('#txtKpiBudgetArray').val($('#kpiBudgetArray').val());
		$('#txtKpiTypeArray').val($('#kpiTypeArray').val());
		if(stringHasValue($('#kpiArray').val())){
			$('#htxtKpiChecked').val($('#kpiArray').val());
			$('#htxtKpiDescChecked').val($('#kpiDescArray').val());
			$('#checkedDisplayTarget').val($('#kpiDisTargetArray').val());
			$('#checkedWeightage').val($('#kpiWeightageArray').val());
			$('#checkedTarget').val($('#kpiTargetArray').val());
			$('#checkedBudgetQuery').val($('#kpiBudgetArray').val());
			$('#checkedKpiType').val($('#kpiTypeArray').val());
		}
		array = $('#txtKpiArray').val().split(",");
	/* }
	else{
		array = $('#htxtKpiChecked').val().split(",");
	} */
	$.each(array,function(i){
   		for(var s=0;s < $('#txtRecodCount').val();s++){
 			if($('#txSelectedtKpiId'+s).val() == array[i]){
 				$('#chkSelected'+$('#txSelectedtKpiId'+s).val()).prop('checked','true');
 				$("table.display3 > tbody > tr#"+s+"").css('background-color','#29abe1');
 			}  		
   		}
	});
}
function fnEachselectallLocal(highid){
	 $("table.display3 > tbody > tr").removeAttr('style');
	 $("table.display3 > tbody > tr td a").css('color','#000');

	 $('table.display3 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
		   	$("table.display3 > tbody > tr#"+highid+"").css('background-color','#29abe1');
		   	$("table.display3 > tbody > tr#"+highid+" a").css('color','000');
			
	 });
}
$(document).ready(function(){
	var array = $('#htxtKpiChecked').val().split(",");
	$.each(array,function(i){
   		for(var s=0;s < $('#txtRecodCount').val();s++){
 			if($('#txSelectedtKpiId'+s).val() == array[i]){
 				$('#chkSelected'+$('#txSelectedtKpiId'+s).val()).prop('checked','true');
 				$("table.display3 > tbody > tr#"+s+"").css('background-color','#29abe1');
 			}  		
   		}
	});
});
</script>

<FORM NAME="frmMultiKpi" METHOD="POST" id="frmMultiKpi">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentKpiPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" id="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="country" id="txtCountry" value="<%=vObjMain.getCountry()%>"/>
<input type="hidden" name="leBook" id="txtLeBook" value="<%=vObjMain.getLeBook()%>"/>

<input type="hidden" id="txtKpiArray" value="">
<input type="hidden" id="txtKpiDescArray" value="">
<input type="hidden" id="txtKpiDispTargetArray" value="">
<input type="hidden" id="txtKpiWeigtageArray" value="">
<input type="hidden" id="txtKpiTargetArray" value="">
<input type="hidden" id="txtKpiBudgetArray" value="">
<input type="hidden" id="txtKpiTypeArray" value="">	

<input type="hidden" name="htxtKpiChecked" id="htxtKpiChecked" value="<%=checkedSelKpi%>">

<input type="hidden" name="htxtKpiDescChecked" id="htxtKpiDescChecked" value="<%=checkedSelKpiDesc%>">
<input type="hidden" name="checkedDisplayTarget" id="checkedDisplayTarget" value="<%=displayTargetChecked%>">
<input type="hidden" name="checkedWeightage" id="checkedWeightage" value="<%=weightageChecked%>">
<input type="hidden" name="checkedTarget" id="checkedTarget" value="<%=targetChecked%>">
<input type="hidden" name="checkedSequence" id="checkedSequence" value="<%=sequenceChecked%>">
<input type="hidden" name="checkedBudgetQuery" id="checkedBudgetQuery" value="<%=budgetQueryChecked%>">
<input type="hidden" name="checkedKpiType" id="checkedKpiType" value="<%=kpiTypeChecked%>">

<input type="hidden" id="operationSelect" name="operationSelect" value="<%=operationSel%>">


 
		 <table class="display3" id="gridtableID" style="width:97%;table-layout: fixed; overflow: hidden;margin-left: 10px">
		 <colgroup>
	        <col width="20px">
	        <col width="70px">
	        <col width="300px">
	       	</colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javaScript:fnSelectallLocal('chkAll')"/></th>
				<th class="ui-state-default" nowrap><message:message code="kpiId" /></th>
				<th class="ui-state-default" nowrap><message:message code="description" /></th>
				</tr>
            </thead>
	        <tbody>
	        
	        <%if ((intRecCount  == -1) && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (KPIProcessDefinitionDetailsVb) arrListMain.get(0);%>
			<%}else if (intRecCount > 0){
				for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
		
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (KPIProcessDefinitionDetailsVb) arrListMain.get(Ctr);%>
		<td align="center" id="ch">
			<input onClick="fnEachselectallLocal('<%=Ctr %>n');removeUncheckedKpi('chkSelected<%=vObjMain.getKpiId()%>','<%=Ctr%>')" class="<%=Ctr%>" type="checkbox" name="chkSelected<%=Ctr%>" id="chkSelected<%=((vObjMain.getKpiId().length()>23)?vObjMain.getKpiId().substring(0, 23)+"..":vObjMain.getKpiId())%>">
		</td>
		<td id="t">
			<a id="aID" title="<%=(vObjMain.getKpiId())%>"><%=vObjMain.getKpiId()%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=(vObjMain.getKpiIdDesc())%>"><%=((vObjMain.getKpiIdDesc().length()>50)?vObjMain.getKpiIdDesc().substring(0, 50)+"..":vObjMain.getKpiIdDesc())%></a>
			<input type="hidden" name="txSelectedtKpiId<%=Ctr%>" id="txSelectedtKpiId<%=Ctr%>" value="<%=vObjMain.getKpiId()%>">
			<input type="hidden" name="txtSelectedKpiIdDesc<%=Ctr%>" id="txtSelectedKpiIdDesc<%=Ctr%>" value="<%=vObjMain.getKpiIdDesc()%>">
			<input type="hidden" name="txtSelectedDisplayTarget<%=Ctr%>" id="txtSelectedDisplayTarget<%=Ctr%>" value="<%=vObjMain.getDisplayTarget()%>">
			<input type="hidden" name="txtSelectedWeightage<%=Ctr%>" id="txtSelectedWeightage<%=Ctr%>" value="<%=vObjMain.getWeightage()%>">
			<input type="hidden" name="txtSelectedTarget<%=Ctr%>" id="txtSelectedTarget<%=Ctr%>" value="<%=vObjMain.getTarget()%>">
			<input type="hidden" name="txtSequence<%=Ctr%>" value="<%=vObjMain.getKpiProcessDefSequence()%>">
			<input type="hidden" name="txtSelectedBudgetQuery<%=Ctr%>" id="txtSelectedBudgetQuery<%=Ctr%>" value="<%=vObjMain.getBudgetQueryValue()%>">
			<input type="hidden" name="txtSelectedKpiType<%=Ctr%>" id="txtSelectedKpiType<%=Ctr%>" value="<%=vObjMain.getKpiType()%>">
			
		</td>
		<%}%>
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
  for(; Ctr<=intDisplaySize-1; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
  	<td id="ch">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}
  } %>
	 	
	</tbody>
	</table>
 <% if (intRecCount >= 1){%>
	<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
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
    <td width="30" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button approve" onclick="fnSelectedKpi()" title="<message:message code="ok" />"><message:message code="ok" /></a>
      </div>
    </td>
</tr>
</div>
<script>
fnCheckedSelectedKpis();
</script>
<style>
.display3 td#ch
{
	/*padding: 0 1.4em;*/
	border: 1px solid #DFE8F6 !important;
    overflow-x: hidden;
    overflow-y: hidden;
    white-space: nowrap;
    width:8%;
}
.display3
{
	border-collapse:collapse !important;
	border-right: 2px solid #DFE8F6 !important;
	border-left: 2px solid #DFE8F6 !important;
	border-bottom: 2px solid #DFE8F6 !important;
}
.display3 td#ch
{
	/*padding: 0 1.4em;*/
	border: 1px solid #DFE8F6 !important;
    overflow-x: hidden;
    overflow-y: hidden;
    white-space: nowrap;
    width:1%;
}

.display3 td#t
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
</FORM>
