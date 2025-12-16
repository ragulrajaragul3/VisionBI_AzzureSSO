<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.CompareResultsVb"%>
<%@page import="com.vision.vb.TemplateNameGBMVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<script src="js/jquery-ui.js"></script>
<%	
	int Ctr  = 0;
    ExceptionCode exceptionCode = new ExceptionCode();
	ArrayList<CompareResultsVb> arrListMain = null;
	TemplateNameGBMVb vObjMain = null;
	if (request.getAttribute("arryReviewList") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("arryReviewList");
		vObjMain = (TemplateNameGBMVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
	}else
		arrListMain = new ArrayList();
	int recordsSize = arrListMain.size();
	int intDisplaySize     = 20;
%>

<script>
	var w=$('#center').parent().width();
	var aw=(w-586)/2;
		$('.white_overlaycontentreview').css('left',aw);
		$('.white_overlaycontentreview').css('right',aw);
		$('.white_overlaycontentreview').css('top','');
		$('.white_overlaycontentreview').removeClass("top");
		
		$( "#lightcontentPop2" ).draggable({
		    containment: "body",
		    cursor: "move",
		    handle:".wowwindow-controlbarCompare"
	});
function lightcloseProPopup3(){
	$('#lightcontentPop2 > #commonOverlay').remove();
	document.getElementById('lightcontentPop3').style.display='none';
	document.getElementById('fadecontentPop3').style.display='none';
}
function rowClickPop(el){
	var queryString='';
	var exeSeq = el;
	
	queryString =$("#frm_winpopupCompareReview").serialize();
    queryString=queryString+'&executionSequence='+exeSeq;
	document.getElementById('lightcontentPop3').style.display='block';			
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'compareExecutionSequence.html',
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  data:queryString,
	 	  beforeSend: function (){ 
	 	  		document.getElementById('lightcontentPop3').style.display='none';
				document.getElementById('fadecontentPop3').style.display='none';	
      			showProgressBar();
   	 	  },complete: function (){ 
	          	hideProgressBar();
	        	document.getElementById('lightcontentPop3').style.display='block';
				document.getElementById('fadecontentPop3').style.display='block';		
				var w=$('#center').parent().width();
				var aw=(w-746)/2;
				$('.white_overlaycontentPop3').css('left',aw);
				$('.white_overlaycontentPop3').css('right',aw);
  	  	  },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentPop3').html(output);
			 	 $('#lightcontentPop2').append('<div id="commonOverlay" style="z-index:20 !important;"></div>');
		      }else{
		 		 $('#lightcontentPop3').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		 		 $('#lightcontentPop2').append('<div id="commonOverlay" style="z-index:20 !important;"></div>');
		      }
 			}
	  });
}
</script>

<FORM NAME="frm_winpopupCompareReview" id="frm_winpopupCompareReview" METHOD="POST" id="frm_winpopupGmReview">
    <input type="hidden" id="popup" name="popup"/>
	<input type="hidden" name="country" id="txtCountryCompPop" value="<%=vObjMain.getCountry()%>"/>
	<input type="hidden" name="lebook" id="txtLeBookCompPop" value="<%=vObjMain.getLeBook()%>"/>
	<input type="hidden" name="lebDescription" id="txtLebDescriptionCompare" value="<%=vObjMain.getLebDescription()%>"/>
	<input type="hidden" name="program" id="txtProgramCompPop" value="<%=vObjMain.getProgram()%>"/>
	<input type="hidden" name="versionNo" id="txtVersion1" value="<%=vObjMain.getVersionNo()%>"/>
	<input type="hidden" name="currentVersion" id="txtVersion2" value="<%=vObjMain.getCurrentVersion()%>"/>
	
<div class="wowwindow-controlbarCompare">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightcloseProPopup2();" ></div>
	<span class="wowwindow-title"><message:message code="versionComparison"/></span>
	</div>
<div class="slidingDivPop2" style="display: block;padding-top:0px !important;padding-bottom:0px !important;width:99.3% !important;">
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableIDComparePop" >
			<tr>
				<td style="width:2%"><message:message code="country" /> : </td>
				<td style="color:blue;width:8%;"><%=vObjMain.getCountry() %></td>
				<td style="width:2%"><message:message code="leBook" /> : </td>
				<td style="color:blue;width:10%;padding-left: 15px;"><%=ValidationUtil.isValid(vObjMain.getLebDescription())?vObjMain.getLebDescription():vObjMain.getLeBook()%></td>
				<td style="width:2%"><message:message code="program" /> : </td>
				<td style="color:blue;width:2%;"><%=vObjMain.getProgram()%></td>
			</tr>
	</table>
	<table class="display1" id="compgridtableID"  style="width:97.3%;">
           <thead>
	           <th class="ui-state-default" nowrap><message:message code="siNo" /></th>
	           <th class="ui-state-default" nowrap><message:message code="field" /></th>
	           <th class="ui-state-default" nowrap><message:message code="alertVersionNo" /> : <%=vObjMain.getVersionNo() %></th>
	           <th class="ui-state-default" nowrap><message:message code="alertVersionNo" /> : <%=vObjMain.getCurrentVersion()==9999?"Current Version": vObjMain.getCurrentVersion()%></th>
           </thead>
			<tbody>
			<%if (recordsSize > 0){
				int i=0;
				for(CompareResultsVb compareResultsVb : arrListMain){%>
				 <tr  <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%>
					<%if(!ValidationUtil.isValid(compareResultsVb.getApprovedColumnData()) || !ValidationUtil.isValid(compareResultsVb.getPendingColumnData())) {%>
						class="row1Red1"		 	  
					 <%}else if(ValidationUtil.isValid(compareResultsVb.getApprovedColumnData()) && ValidationUtil.isValid(compareResultsVb.getPendingColumnData())) 
						 if (!(compareResultsVb.getApprovedColumnData().trim().equalsIgnoreCase(compareResultsVb.getPendingColumnData().trim()))){ %> 
						 	class="row1Red1" 
						 <%} else {%> 
						 	class="" onClick="rowClickPop('<%=compareResultsVb.getPendingColumnData()%>');"  style="cursor: pointer;"
					 	<%}%>>
					 <td id="t" nowrap="nowrap" style="text-align:center;"><%=i+1%></td>
					 <td id="t" nowrap="nowrap" title="<%=((compareResultsVb.getColumnName().length()>=30)?compareResultsVb.getColumnName():"")%>">
					 <%=compareResultsVb.getColumnName()%></td>
					 <td id="t" nowrap="nowrap" title="<%=((ValidationUtil.isValid(compareResultsVb.getPendingColumnData()) && compareResultsVb.getColumnName().length()>=30)?compareResultsVb.getColumnName():"")%>">
					 <%if(ValidationUtil.isValid(compareResultsVb.getPendingColumnData())){ %>
					 	<%=compareResultsVb.getPendingColumnData()%>
					 <%} %>
					 </td>
					 <td id="t" nowrap="nowrap" title="<%=((ValidationUtil.isValid(compareResultsVb.getApprovedColumnData()) && compareResultsVb.getApprovedColumnData().length()>=30)?compareResultsVb.getApprovedColumnData():"")%>">
					 <%if(ValidationUtil.isValid(compareResultsVb.getApprovedColumnData())){ %>
					 	<%=compareResultsVb.getApprovedColumnData()%>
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
</FORM>
<style type="text/css">
.slidingDivPop2 > #compgridtableID_wrapper{
	    margin: 0px 10px;
}
#tableIDComparePop {
    padding: 7px 10px !important;
    font-weight: bold;
}
.wowwindow-controlbarCompare{
    background: linear-gradient(#006599, #004E78) repeat scroll 0% 0% transparent;
    filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#006599', endColorstr='#004e78');
    line-height: 25px;
    overflow: hidden;
    padding: 0 5px 0 5px;
</style>
