<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.SurveyDefinitionWb"%>
<%@page import="com.vision.vb.SurveyDefinitionDetailsVb"%>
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
  	String checkedSelQuestion = "";
  	String checkedSelQuestionDesc = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	SurveyDefinitionDetailsVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("multiSelectQuestionAssignment") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("multiSelectQuestionAssignment");
		if(exceptionCode.getResponse() != null){

			arrListMain = (ArrayList)exceptionCode.getResponse();  
			intRecCount = arrListMain.size();
	 	}
		vObjMain = (SurveyDefinitionDetailsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getRequest() != null)
			checkedList = (ArrayList)exceptionCode.getRequest();
		if(checkedList.size() > 0){
			checkedSelQuestion = (String)checkedList.get(0);
			checkedSelQuestionDesc = (String)checkedList.get(1);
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
	var intCount =document.frmMultiQuestion.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmMultiQuestion.elements[intLoop].checked == true &&
			document.frmMultiQuestion.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function fnSelectedQuestionAssignment(){
fnSelectQuestionMax();
 	document.frmMultiQuestion.chkAll.checked = false;
 	/* if (fnAppValidToSubmit() == false){
  	 	$.msgBox({
		    title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertSelectOneQuestion' javaScriptEscape='true' />",
		    type:"error"
		});
  		return;
	} */
 	fnSelectedQuestionDetails();
    $('#qusAssignmentTab > tbody > tr').each(function() {
			$(this).removeAttr("style");
	});
	
 	
	document.getElementById('lightcontentselect').style.display='none';
	document.getElementById('fadecontentselect').style.display='none';
	$('#commonOverlay').remove();
}
function navPage(d){
	fnSelectQuestionMax();
	var index = parseInt(document.getElementById("txtAppCurrentPage").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}

var questionId=new Array();
var questionDesc = new Array();

function checkedQuestions(id,level){
  var QuestionSelected =  document.getElementById('txtSelectedtQuestionId'+level+'').value;
  var QuestionDescSelected =  document.getElementById('txtSelectedQuestionDesc'+level+'').value;
	   if(QuestionSelected!=""){

		var list = $('#htxtQuestionChecked').val();
	   	var values = list.split(',');

	    	questionId.push(QuestionSelected);
		    questionDesc.push(QuestionDescSelected);

		if(!stringHasValue(document.getElementById('htxtQuestionChecked').value)){
		   	  	document.getElementById('htxtQuestionChecked').value=questionId;
		   	  	document.getElementById('htxtQuestionDescChecked').value=questionDesc;
		}
		else{
			var getQuestion=new Array();
			getQuestion.push($('#htxtQuestionChecked').val());
			getQuestion=getQuestion.join(',').split(',');
		    var checkQUESTION = getQuestion.indexOf(QuestionSelected);
			if(checkQUESTION == '-1'){
			   		$('#htxtQuestionChecked').val($('#htxtQuestionChecked').val()+','+QuestionSelected);
			   		$('#htxtQuestionDescChecked').val($('#htxtQuestionDescChecked').val()+'|'+QuestionDescSelected);
			}
	   	}
	
	  }
}

function refreshDataProvider(start){
	document.getElementById("txtAppCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	document.getElementById("txtInternalStatus").value = start;  
	queryString = $("#frmMultiQuestion").serialize();
	document.getElementById('lightcontent').style.display='none';
    document.getElementById('fadecontent').style.display='none';
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value; 
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MultiSelectQuestion.html?',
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
				 	var array = $('#htxtQuestionChecked').val().split(",");
				   	  $("#frmMultiQuestion > table.display1 > tbody > tr").each(function() {
				   		 	var val=$(this).find('td:eq(1) > a').html();
				   		 	var trId=$(this).attr('id');
					   	        if ($.inArray(val, array) < 0) {
							    }else {
						 		    $("#frmMultiQuestion > table.display1 > tbody > tr#"+trId+"").css('background-color','#29abe1');
						 		    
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
	 
		 $("#frmMultiQuestion > table.display1 > tbody > tr").removeAttr('style');
		 $("#frmMultiQuestion > table.display1 > tbody > tr td a").css('color','#000');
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
	
     $('table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
		   	$("#frmMultiQuestion > table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
		   	$("#frmMultiQuestion > table.display1 > tbody > tr#"+highid+" a").css('color','#000');
			
     });
}

function fnSelectQuestionMax(){
	$('table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var lev=$(this).closest('tr > td > input').attr('class');
			var id =$(this).closest('tr > td > input').attr('id');
			var tmpSe = document.getElementById('txtSelectedtQuestionId'+lev).value;
			checkedQuestions(id,lev);
    });
}

function fnCheckedSelectedQuestions(){
	var array = [];
	$('#txtQuestionArray').val($('#QuestionArray').val());
	$('#txtQuestionDescArray').val($('#QuestionDescArray').val());

	if(stringHasValue($('#QuestionArray').val())){
		$('#htxtQuestionChecked').val($('#QuestionArray').val());
		$('#htxtQuestionDescChecked').val($('#QuestionDescArray').val());
		
	}
	array = $('#htxtQuestionChecked').val().split(",");
	
	$.each(array,function(i){
   		for(var s=0;s < $('#txtNoOfRec').val();s++){
 			if($('#txtSelectedtQuestionId'+s).val() == array[s]){
 				$('#chkSelected'+$('#txtSelectedtQuestionId'+s).val()).prop('checked','true');
 				$("#frmMultiQuestion > table.display1 > tbody > tr#"+s+"").css('background-color','#29abe1');
 			}
   		}
	});
	var array = $('#htxtQuestionChecked').val().split(",");
 	  $("#frmMultiQuestion > table.display1 > tbody > tr").each(function() {
 		 	var val=$(this).find('td:eq(1) > a').html();
 		 	var trId=$(this).attr('id');
	   	        if ($.inArray(val, array) < 0) {
			    }else {
		 		    $("#frmMultiQuestion > table.display1 > tbody > tr#"+trId+"").css('background-color','#29abe1');
		 		    
		 			$('#chkSelected'+val).prop('checked','true');
		        }
});
}
function fnEachselectallLocal(highid){
	 $("#frmMultiQuestion > table.display1 > tbody > tr").removeAttr('style');
	 $("#frmMultiQuestion > table.display1 > tbody > tr td a").css('color','#000');

	 $('table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
		   	$("#frmMultiQuestion > table.display1 > tbody > tr#"+highid+"").css('background-color','##29abe1');
		   	$("#frmMultiQuestion > table.display1 > tbody > tr#"+highid+" a").css('color','#000');
			
	 });
}
function removeUnCheckedKpi(id,level){
	if($('#'+id+'').prop('checked')==false){
		var list = $('#htxtQuestionChecked').val();
		var desc = $('#htxtQuestionDescChecked').val();
		var value = $('#txtSelectedtQuestionId'+level).val();
	  	var values = list.split(',');
	  	var descs = desc.split('|');
		 for(var i = 0 ; i < values.length ; i++) {
		    if(values[i] == value) {
		      values.splice(i, 1);
		      descs.splice(i, 1);
		       
		      $('#htxtQuestionChecked').val(values.join(','));
		      $('#htxtQuestionDescChecked').val(descs.join('|'));
		      
		    }
		  }
	  	return list;
		}
}
$(document).ready(function(){
	/* var array = $('#htxtQuestionChecked').val().split(",");
	$.each(array,function(i){
   		for(var s=0;s < $('#txtNoOfRec').val();s++){
 			if($('#txtSelectedtQuestionId'+s).val() == array[s]){
 				$('#chkSelected'+$('#txtSelectedtQuestionId'+s).val()).prop('checked','true');
 				$("#frmMultiQuestion > table.display1 > tbody > tr#"+s+"").css('background-color','#29abe1');
 			}  		
   		}
	}); */
});
</script>

<FORM NAME="frmMultiQuestion" METHOD="POST" id="frmMultiQuestion">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtAppCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>

<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" id="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden"  id="txtNoOfRec" value="<%=arrListMain!=null?arrListMain.size():""%>"/>

<input type="hidden" id="txtQuestionArray" value="">
<input type="hidden" id="txtQuestionDescArray" value="">

<input type="hidden" name="htxtQuestionChecked" id="htxtQuestionChecked" value="<%=checkedSelQuestion%>">
<input type="hidden" name="htxtQuestionDescChecked" id="htxtQuestionDescChecked" value="<%=checkedSelQuestionDesc%>">
		 <table class="display1" id="gridtableID" style="width:97%;table-layout: fixed; overflow: hidden;">
		 <colgroup>
	        <col width="6px">
	        <col width="25px">
	        <col width="100px">
	       	</colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectallLocal('chkAll')"/></th>
				<th class="ui-state-default" nowrap><message:message code="questionId" /></th>
				<th class="ui-state-default" nowrap><message:message code="description" /></th>
				</tr>
            </thead>
	        <tbody>
	        
	        <%if ((intRecCount  == -1) && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (SurveyDefinitionDetailsVb) arrListMain.get(0);%>
			<script>
				sessionStorage.setItem("popup",'');
				</script>	
			<%}else if (intRecCount > 0){
				for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
		
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (SurveyDefinitionDetailsVb) arrListMain.get(Ctr);%>
		<td align="center" id="ch">
			<input onClick="fnEachselectallLocal('<%=Ctr %>n');removeUnCheckedKpi('chkSelected<%=vObjMain.getQuestionId()%>','<%=Ctr%>')" class="<%=Ctr%>" type="checkbox" name="chkSelected<%=Ctr%>" id="chkSelected<%=((vObjMain.getQuestionId().length()>23)?vObjMain.getQuestionId().substring(0, 23)+"..":vObjMain.getQuestionId())%>">
			
			
		</td>
		<td id="t">
		<a id="aID" title="<%=(vObjMain.getQuestionId())%>"><%=vObjMain.getQuestionId()%></a>
			
		</td>
		<td id="t" nowrap="nowrap">
			<a id="aID" nowrap="nowrap" title="<%=(vObjMain.getQuestionDesc())%>"><%=((vObjMain.getQuestionDesc().length()>65)?vObjMain.getQuestionDesc().substring(0, 65)+"..":vObjMain.getQuestionDesc())%></a>
			
			<input type="hidden" name="txtSelectedtQuestionId<%=Ctr%>" id="txtSelectedtQuestionId<%=Ctr%>" value="<%=vObjMain.getQuestionId()%>">
			<input type="hidden" name="txtSelectedQuestionDesc<%=Ctr%>" id="txtSelectedQuestionDesc<%=Ctr%>" value="<%=vObjMain.getQuestionDesc()%>">
		
			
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
	
	


 <% if (intRecCount > 1){%>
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
<table width="100%">
  <tr>
    <td style="width:10%"></td>
    <td width="30" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <% if (intRecCount > 0){%>
      		 <a href="#" style="width: 30px" class="button approve" onclick="fnSelectedQuestionAssignment()" title="<message:message code="ok" />"><message:message code="ok" /></a>
        <% }else{%>
         	 <a href="#" style="width: 30px" class="button approve" onclick="lightclosereview()" title="<message:message code="ok" />"><message:message code="ok" /></a>
       <% }%>
      </div>
    </td>
</tr>
</table>
</div>
<script>
fnCheckedSelectedQuestions();
</script>
</FORM>
