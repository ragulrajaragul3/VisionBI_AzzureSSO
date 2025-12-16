<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.TemplateNameGBMVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
	int intDisplaySize     = 20;
	TemplateNameGBMVb vObjMain = null;
	TemplateNameGBMVb vObjMainLoop = null;
	ExceptionCode exceptionCode = new ExceptionCode();
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("reviewPopupList") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("reviewPopupList");
		vObjMain = (TemplateNameGBMVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
 	}
 	ResourceBundle rsb = CommonUtils.getResourceManger();
%>
<script>

 $( "#lightcontentreview" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
}); 
/* $( "#lightcontentPop1" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
}); */
function lightcloseProPopup2(){
	$('#lightcontentPop1 > #commonOverlay').remove();
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
}
function fnEachselectallGmReview(highid,verNo){
	 $('.slidingDivPop1 table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
	 });		
}
var ajx_req1;
function fnAddToMain(ctr, verNO){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertReflectVersion' javaScriptEscape='true' />",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	fnClickReviewYes(ctr, verNO);
		        }
		    }
		});
		return;
}
function fnClickReviewYes(ctr, verno){
      var program = '';
      var recCount = '';
      
		if(document.getElementById('txtProgramReviewPop')){
			program=document.getElementById('txtProgramReviewPop').value;
		}
		if(document.getElementById('txtRecodCount')){
			recCount=document.getElementById('txtRecodCount').value;
		}
		var queryString='';
			queryString =$("#frmTemplateNamesProgram").serialize();
			queryString=queryString+'&program='+program;
			queryString=queryString+'&versionNo='+verno;
			queryString=queryString+'&maxRecords='+recCount;
		document.getElementById('lightcontentreview').style.display='block';
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'gmdGBMCurrentVersionReflect.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontentreview').style.display='none';
					document.getElementById('fadecontentreview').style.display='none';	
	      			showProgressBar();
	   	 	  },complete: function (){
		          	hideProgressBar();
		        	/* document.getElementById('lightcontentPop1').style.display='block';
					document.getElementById('fadecontentPop1').style.display='block';	 */	
					// fnPlusMinusProgram('txtProgram','txtCurrVersionNo');
	  	  	  },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentPop').html(output); 
			      }else{
			 		  $('#lightcontentPop').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  }); 
}
var checkedVersions=[];
function fnCompareRecord(){
	    var recCount;
		var queryString='';
		var verNo1='';
		var verNo2='';
		var chk = 0;
		checkedVersions=[];
		if($("#frm_winpopupGmReview input[id^='chk']:checked").length >2){
			$.msgBox({
			    title:"Error",
			    content:"<message:message code='alertRecordsComparison' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { }
			});
			return false;
		}
		if($("#frm_winpopupGmReview input[id^='chk']:checked").length < 2){
			$.msgBox({
			    title:"Error",
			    content:"<message:message code='alertPleaseSelectAtleastTwoRecords' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { }
			});
			return false;
		}
		$("#frm_winpopupGmReview input[id^='chk']:checked").each(function(){
			var thisIndex = $(this).parents("tr").find("a[id^='txtVersionNo']").text();
			checkedVersions.push(thisIndex);
		});
		verNo1 = checkedVersions[0];
		verNo2 = checkedVersions[1];
		if(document.getElementById('txtRecodCount')){
			recCount=document.getElementById('txtRecodCount').value;
		}
			queryString =$("#frm_winpopupGmReview").serialize();
			queryString=queryString+'&maxRecords='+recCount;
			queryString=queryString+'&verNo1='+verNo1;
			queryString=queryString+'&verNo2='+verNo2;
		document.getElementById('lightcontentreview').style.display='block';			
		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'gmdCompareVersionReviewPop.html',
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  data:queryString,
		 	  beforeSend: function (){ 
		 	  		document.getElementById('lightcontentreview').style.display='none';
					document.getElementById('fadecontentreview').style.display='none';	
	      			showProgressBar();
	   	 	  },complete: function (){ 
		          	hideProgressBar();
		        	document.getElementById('lightcontentreview').style.display='block';
					document.getElementById('fadecontentreview').style.display='block';		
					var w=$('#center').parent().width();
					var aw=(w-746)/2;
					$('.white_overlaycontentPop').css('left',aw);
					$('.white_overlaycontentPop').css('right',aw);
	  	  	  },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview').html(output);
				 	 $('#lightcontentPop').append('<div id="commonOverlay" style="z-index:20 !important;"></div>');
			      }else{
			 		  $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			 		 $('#lightcontentPop').append('<div id="commonOverlay" style="z-index:20 !important;"></div>');
			      }
	 			}
		  });
}

$(document).ready(function(){
	var cenH=$('#center').parent().height();
	var disTabH=0;
	var tabH=0;
	
	if($('#gridtableID1').length>0){
		tabH=$('#gridtableID1').height()+22;
	}
	if($('.display1 > thead > tr').length>0){
		disTabH=$('.display1 > thead > tr').height();
	}
	var dataH=cenH - (tabH + disTabH + 20); 
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;
	table=$('#gridtableID1').dataTable( {
		"scrollY":"410px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
        "columns": [
          		  { width: "50px" },
                  { width: "70px" },
                  { width: "112px" },
                  { width: "120px" },
                  { width: "70px" },
                  { width: "70px" },
                  { width: "80px" }
              ]
	     });
 		if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height','380px');
	    }
});

</script>
<FORM NAME="frm_winpopupGmReview" id="frm_winpopupGmReview" METHOD="POST" id="frm_winpopupGmReview">
    <input type="hidden" id="popup" name="popup"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" id="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="country" id="txtCountryPop" value="<%=vObjMain.getCountry()%>"/>
	<input type="hidden" name="lebook" id="txtLeBookPop" value="<%=vObjMain.getLeBook()%>"/>
	<input type="hidden" name="lebDescription" id="txtLebDescriptionReview" value="<%=vObjMain.getLebDescription()%>"/>
	<input type="hidden" name="program" id="txtProgramReviewPop" value="<%=vObjMain.getProgram()%>"/>
	<input type="hidden" name="executionSequence" id="txtExecutionSequenceReviewPop" value="<%=vObjMain.getExecutionSequence()%>"/>
	<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
	<input type="hidden" id="copyProgram" value=""/>
	<input type="hidden" id="copyExecutionSequence" value=""/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<!-- 	<input type="hidden" name="versionNo" id="txtVersionNo" value=""/> -->

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightcloseProPopup1();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="review" />&nbsp;<th class="ui-state-default" nowrap>PopUp</div>
 </div>
 
 <div class="slidingDivPop1" style="display: block; ">
   <table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableIDPop" >
			<tr>
				<td style="width:2%"><message:message code="country" /> : </td>
				<td style="color:blue;width:10%;"><%=vObjMain.getCountry() %></td>
				 <td style="width:5%"><message:message code="leBook" /> : </td> 
				 <td style="color:blue;width:10%;"><%=ValidationUtil.isValid(vObjMain.getLebDescription())?vObjMain.getLebDescription():vObjMain.getLeBook()%></td> 
				<%-- <td style="width:2%"><message:message code="leBook" /> : </td>
				<td style="color:blue;width:10%;"><%=vObjMain.getLeBook()%></td> --%>
				<td style="width:2%"><message:message code="program" /> : </td>
				<td style="color:blue;width:2%;"><%=vObjMain.getProgram()%></td>
			</tr>
	</table>
 <div style=" padding: 0 10px 0 10px;"> 
	 <table class="display1" id="gridtableID1" style="table-layout:fixed;width:100%; margin:0 auto;">
	 <colgroup>
		   <col width="50px">
	       <col width="70px">
	       <col width="112px">
	       <col width="120px">
	       <col width="70px">
	       <col width="70px">
	       <col width="80px">
   		 </colgroup>
           <thead>
          	 <tr>
          	   <th class="ui-state-default" nowrap><message:message code="chk" /></th>
	           <th class="ui-state-default" nowrap><message:message code="alertVersionNo" /></th>
	           <th class="ui-state-default" nowrap><message:message code="executionSequence" /></th>
	           <th class="ui-state-default" nowrap><message:message code="verCreationDate" /></th>
	           <th class="ui-state-default" nowrap><message:message code="maker" /></th></th>
	           <th class="ui-state-default" nowrap><message:message code="verifier" /></th></th>
	           <th class="ui-state-default" nowrap><message:message code="reflectAsMain" /></th>
	            </tr>
           </thead>
   <tbody>
<%if (intRecCount > 0){
	int verNo = ((TemplateNameGBMVb)arrListMain.get(0)).getVersionNo();
// 	ArrayList  tempArrayList = new ArrayList();
// 	NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
	 for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
		 vObjMainLoop = (TemplateNameGBMVb) arrListMain.get(Ctr);
		 TemplateNameGBMVb templateNameGBMVb = new TemplateNameGBMVb();
       if(Ctr !=0 )
    	   templateNameGBMVb = (TemplateNameGBMVb) arrListMain.get(Ctr-1);
       if(templateNameGBMVb.getVersionNo()!=vObjMainLoop.getVersionNo()){
    	   verNo = vObjMainLoop.getVersionNo();
       }else if(Ctr != 0){
    	   verNo=0;
       }
	%>
	<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
        <%vObjMainLoop = (TemplateNameGBMVb) arrListMain.get(Ctr); %>
        
        <td align="center" >
        <%if(verNo!=0){ %>
				<input onClick="fnEachselectallGmReview('<%=Ctr %>','<%=verNo==0 ?"":verNo%>')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>"></td>
		<%}%>
		<td id="t"><a id="txtVersionNo<%=Ctr%>" name="versionNo<%=Ctr%>"><%=verNo==0 ?"":verNo%></a></td>
		<td id="t"><a id="aID"><%=vObjMainLoop.getExecutionSequence()%></a></td>
		<td id="t"><a id="aID"><%=vObjMainLoop.getDateLastModified()%></a></td>	
		<td id="t"><a id="aID"><%=vObjMainLoop.getMaker()%></a></td>
		<td id="t"><a id="aID"><%=vObjMainLoop.getVerifier()%></a></td>
		<td id="t" style = "text-align: center;">
		<%if(verNo!=0){ %>
				<a onClick="javascript:fnAddToMain(<%=Ctr%>,'<%=verNo==0 ?"":verNo%>');" style='cursor:hand;color:#4D6096;' href='#' name='Review<%=Ctr%>'><img src="images/rsz_prompt_tick.png" /></a></td>
		<%}%>
	<%}%>
	</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=7 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>
<%if(intRecCount<21){
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
  	<td id="ch">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}} %>
</tbody>
</table>
</div>

<!-- Current Version Details Start   -->

<div class="slidingDivCurrReviewPop" style="display: block; ">
		<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableIDPop" >
			<tr><td style="color:blue;width:20%;">Current Version</td></tr>
		</table>
	<table class="display1" id="gridtableID3" style="table-layout:fixed;width:100%; margin:0 auto;">
 	     <colgroup>
			   <col width="40px">
		       <col width="100px">
		       <col width="100px">
		       <col width="70px">
		       <col width="70px">
   	     </colgroup>
           <thead>
             <tr>
               <th class="ui-state-default" nowrap><message:message code="chk" /></th>
	           <th class="ui-state-default" nowrap><message:message code="dateCreated" /></th>
	           <th class="ui-state-default" nowrap><message:message code="dateModified" /></th>
	           <th class="ui-state-default" nowrap><message:message code="maker" /></th></th>
	           <th class="ui-state-default" nowrap><message:message code="verifier" /></th></th>
	         </tr>
           </thead>
	    <tbody>
			<tr>
		        <td align="center" ><input onClick="fnEachselectallGmReview('<%=Ctr %>')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>"></td>
				<td id="t"><a id="aID"><%=vObjMain.getDateCreation()%></a></td>
				<td id="t"><a id="aID"><%=vObjMain.getDateLastModified()%></a></td>	
				<td id="t"><a id="aID"><%=vObjMain.getMaker()%></a></td>
				<td id="t"><a id="aID"><%=vObjMain.getVerifier()%></a></td>
			</tr>
	   </tbody>
   </table>
</div>

<!-- Current Version Details End   -->

   <div id="buttonCompare">
		<table border="0" width="200" align="center">
		  	<tr>
		    	<td width="70" id="buttonCompareRecord" > 
		      		<div align="center" id="imgCompare" >
		       			<a href="#" style="width: 35px" class="button review" title="Compare" onclick="fnCompareRecord()">Compare</a>
		      		</div>
		    	</td>
		 	</tr>
		</table>
	</div>
</div>
</FORM>

<style>
.slidingDivReviewPop {
    border: 3px solid #005a89;
    border-top: none;
    padding-top: 10px;
    padding-bottom: 10px;
}
.slidingDivCurrReviewPop {
    border-top: none;
    padding-top: 10px;
    padding-left: 10px;
    padding-right: 10px;
}
#tableIDPop {
    padding: 5px 5px 10px 15px;
    font-weight: bold;
</style>
