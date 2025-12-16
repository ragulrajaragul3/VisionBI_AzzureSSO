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
	if (request.getAttribute("arryExeSeqList") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("arryExeSeqList");
		vObjMain = (TemplateNameGBMVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
	}else
		arrListMain = new ArrayList();
	int recordsSize = arrListMain.size();
%>
<script>
	var w=$('#center').parent().width();
	var aw=(w-586)/2;
		$('.white_overlaycontentreview').css('left',aw);
		$('.white_overlaycontentreview').css('right',aw);
		$('.white_overlaycontentreview').css('top','');
		$('.white_overlaycontentreview').removeClass("top");
		
		$( "#lightcontentreview1" ).draggable({
		    containment: "body",
		    cursor: "move",
		    handle:".wowwindow-controlbarCompareExeSeq"
	});
function lightcloseProPopup4(){
	$('#lightcontentreview1 > #commonOverlay').remove();
	document.getElementById('lightcontentreview1').style.display='none';
	document.getElementById('fadecontentreview1').style.display='none';
}

function fnCompareDML(i){
	var queryString='';
	var DML = i;
		queryString =$("#frm_winpopupCompareDML").serialize();
	    queryString=queryString+'&DML='+DML;
	document.getElementById('lightcontentreview1').style.display='block';			
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'gmdCompareDML.html',
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  data:queryString,
	 	  beforeSend: function (){ 
	 	  		document.getElementById('lightcontentreview1').style.display='none';
				document.getElementById('fadecontentreview1').style.display='none';	
      			showProgressBar();
   	 	  },complete: function (){ 
	          	hideProgressBar();
	        	document.getElementById('lightcontentreview1').style.display='block';
				document.getElementById('fadecontentreview1').style.display='block';		
				var w=$('#center').parent().width();
				var aw=(w-746)/2;
				$('.white_overlaycontentPop4').css('left',aw);
				$('.white_overlaycontentPop4').css('right',aw);
  	  	  },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentreview1').html(output);
			 	 $('#lightcontentreview1').append('<div id="commonOverlay" style="z-index:20 !important;"></div>');
		      }else{
		 		  $('#lightcontentreview1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		 		 $('#lightcontentreview1').append('<div id="commonOverlay" style="z-index:20 !important;"></div>');
		      }
 			}
	  });
}
</script>

<FORM NAME="frm_winpopupCompareDML" id="frm_winpopupCompareDML" METHOD="POST" id="frm_winpopupGmReview">
    <input type="hidden" id="popup" name="popup"/>
	<input type="hidden" name="country" id="txtCountryDMLPop" value="<%=vObjMain.getCountry()%>"/>
	<input type="hidden" name="lebook" id="txtLeBookDMLPop" value="<%=vObjMain.getLeBook()%>"/>
	<input type="hidden" name="lebDescription" id="txtLebDescriptionExeSeq" value="<%=vObjMain.getLebDescription()%>"/>
	<input type="hidden" name="program" id="txtProgramDMLPop" value="<%=vObjMain.getProgram()%>"/>
	<input type="hidden" name="executionSequence" id="txtExecutionSequenceDMLPop" value="<%=vObjMain.getExecutionSequence()%>"/>
	<input type="hidden" name="versionNo" id="txtVersion1" value="<%=vObjMain.getVersionNo()%>"/>
	<input type="hidden" name="currentVersion" id="txtVersion2" value="<%=vObjMain.getCurrentVersion()%>"/>

<div class="wowwindow-controlbarCompareExeSeq">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightcloseProPopup3();" ></div>
		<span class="wowwindow-title"><message:message code="exeSeqComparison"/></span>
	</div>
<div class="slidingDivPop3" style="display: block;padding-top:0px !important;padding-bottom:0px !important;width:99.3% !important;">
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableIDExeSeqComparePop" >
			<tr>
				<td id="" style="width:0%"><message:message code="country" /> : </td>
				<td id="" style="color:blue;width:2%;"><%=vObjMain.getCountry() %></td>
				<td id="" ><message:message code="leBook" /> : </td>
				<td id="tdID" style="color:blue;padding-right: 40px;"><%=vObjMain.getLeBook()%></td>
				<%-- <td id="" style="color:blue;"><%=ValidationUtil.isValid(vObjMain.getLebDescription())?vObjMain.getLebDescription():vObjMain.getLeBook()%></td> --%>
			</tr>
			<tr>	
				<td id="tdID" ><message:message code="program" /> : </td>
				<td id="tdID" style="color:blue;padding-right:40px;"><%=vObjMain.getProgram()%></td>
				<td id="tdID" ><message:message code="executionSequence" /> : </td>
				<td id="tdID" style="color:blue;"><%=vObjMain.getExecutionSequence()%></td>
			</tr>
	</table>
<div class="slidingTableDivPop">
	<div style="margin-bottom: 40px;">
		<table class="display3" id="compgridtableID3"  style="width:100%;">
	           <thead>
		           <th class="ui-state-default" nowrap><message:message code="siNo" /></th>
		           <th class="ui-state-default" nowrap><message:message code="field" /></th>
		           <th class="ui-state-default" nowrap><message:message code="column1" /></th>
		           <th class="ui-state-default" nowrap><message:message code="column2" /></th>
	           </thead>
				<tbody>
				<%if (recordsSize > 0){
					int i=0;
					for(CompareResultsVb compareResultsVb : arrListMain){
					if(i<4){%>
					 <tr  <%if(i%2 ==0){%> id="row2" <%}else{%> id="row1"<%}%>
						<%if(!ValidationUtil.isValid(compareResultsVb.getApprovedColumnData()) || !ValidationUtil.isValid(compareResultsVb.getPendingColumnData())) {%>
							class="row1Red1"		 	  
						 <%}else if(ValidationUtil.isValid(compareResultsVb.getApprovedColumnData()) && ValidationUtil.isValid(compareResultsVb.getPendingColumnData())) 
							 if (!(compareResultsVb.getApprovedColumnData().trim().equalsIgnoreCase(compareResultsVb.getPendingColumnData().trim()))){ %> 
							 	class="row1Red1" 
							 <%} else {%> 
							 	class=""
						 	<%}%>>
						 <td id="t" nowrap="nowrap" style="text-align:center;"><%=i+1%></td>
						 <td id="t" nowrap="nowrap" title="<%=((compareResultsVb.getColumnName().length()>=30)?compareResultsVb.getColumnName():"")%>">
						 <%=compareResultsVb.getColumnName()%></td>
						 <td id="t" nowrap="nowrap" style = "white-space: unset;" title="<%=((ValidationUtil.isValid(compareResultsVb.getPendingColumnData()) && compareResultsVb.getPendingColumnData().length()>=30)?compareResultsVb.getPendingColumnData():"")%>">
						 <%if(ValidationUtil.isValid(compareResultsVb.getPendingColumnData())){ %>
						 	<%=compareResultsVb.getPendingColumnData()%>
						 <%} %>
						 </td>
						 <td id="t" nowrap="nowrap" style = "white-space: unset;" title="<%=((ValidationUtil.isValid(compareResultsVb.getApprovedColumnData()) && compareResultsVb.getApprovedColumnData().length()>=30)?compareResultsVb.getApprovedColumnData():"")%>">
						 <%if(ValidationUtil.isValid(compareResultsVb.getApprovedColumnData())){ %>
						 	<%=compareResultsVb.getApprovedColumnData()%>
						 <%} %>
						 </td>
	                 </tr>
				<%}i++;} %>	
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
      <div style="text-align:center;">
      	<%if( (ValidationUtil.isValid(arrListMain) && arrListMain.size()>3 && arrListMain.get(4).isDataDiffer()==true) 
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>13 && arrListMain.get(14).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>23 && arrListMain.get(24).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>33 && arrListMain.get(34).isDataDiffer()==true)){%>
   		    <a href="#" title="DML1" class="button review" onclick="fnCompareDML(1)" id="changeFlagColor" style="cursor:pointer;">DML1</a> 
      	<%}else{%>
      		<a href="#" title="DML1" class="button review" onclick="fnCompareDML(1)" style="cursor:pointer;">DML1</a>
      	<%}%>
      	<%if( (ValidationUtil.isValid(arrListMain) && arrListMain.size()>4 && arrListMain.get(5).isDataDiffer()==true) 
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>14 && arrListMain.get(15).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>24 && arrListMain.get(25).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>34 && arrListMain.get(35).isDataDiffer()==true)){%>
   		    <a href="#" title="DML2" class="button review" onclick="fnCompareDML(2)" id="changeFlagColor" style="cursor:pointer;">DML2</a> 
      	<%}else{%>
      		<a href="#" title="DML2" class="button review" onclick="fnCompareDML(2)" style="cursor:pointer;">DML2</a>
      	<%}%>
      	<%if( (ValidationUtil.isValid(arrListMain) && arrListMain.size()>5 && arrListMain.get(6).isDataDiffer()==true) 
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>15 && arrListMain.get(16).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>25 && arrListMain.get(26).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>35 && arrListMain.get(36).isDataDiffer()==true)){%>
   		    <a href="#" title="DML3" class="button review" onclick="fnCompareDML(3)" id="changeFlagColor" style="cursor:pointer;">DML3</a> 
      	<%}else{%>
      		<a href="#" title="DML3" class="button review" onclick="fnCompareDML(3)" style="cursor:pointer;">DML3</a>
      	<%}%>
      	<%if( (ValidationUtil.isValid(arrListMain) && arrListMain.size()>6 && arrListMain.get(7).isDataDiffer()==true) 
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>16 && arrListMain.get(17).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>26 && arrListMain.get(27).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>36 && arrListMain.get(37).isDataDiffer()==true)){%>
   		    <a href="#" title="DML4" class="button review" onclick="fnCompareDML(4)" id="changeFlagColor" style="cursor:pointer;">DML4</a> 
      	<%}else{%>
      		<a href="#" title="DML4" class="button review" onclick="fnCompareDML(4)" style="cursor:pointer;">DML4</a>
      	<%}%>
      	<%if( (ValidationUtil.isValid(arrListMain) && arrListMain.size()>7 && arrListMain.get(8).isDataDiffer()==true) 
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>17 && arrListMain.get(18).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>27 && arrListMain.get(28).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>37 && arrListMain.get(38).isDataDiffer()==true)){%>
   		    <a href="#" title="DML5" class="button review" onclick="fnCompareDML(5)" id="changeFlagColor" style="cursor:pointer;">DML5</a> 
      	<%}else{%>
      		<a href="#" title="DML5" class="button review" onclick="fnCompareDML(5)" style="cursor:pointer;">DML5</a>
      	<%}%>
     </div>
     <div style="text-align:center;">
        <%if( (ValidationUtil.isValid(arrListMain) && arrListMain.size()>8 && arrListMain.get(9).isDataDiffer()==true) 
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>18 && arrListMain.get(19).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>28 && arrListMain.get(29).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>38 && arrListMain.get(39).isDataDiffer()==true)){%>
   		    <a href="#" title="DML6" class="button review" onclick="fnCompareDML(6)" id="changeFlagColor" style="cursor:pointer;">DML6</a> 
      	<%}else{%>
      		<a href="#" title="DML6" class="button review" onclick="fnCompareDML(6)" style="cursor:pointer;">DML6</a>
      	<%}%>
      	<%if( (ValidationUtil.isValid(arrListMain) && arrListMain.size()>9 && arrListMain.get(10).isDataDiffer()==true) 
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>19 && arrListMain.get(20).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>29 && arrListMain.get(30).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>39 && arrListMain.get(40).isDataDiffer()==true)){%>
   		    <a href="#" title="DML7" class="button review" onclick="fnCompareDML(7)" id="changeFlagColor" style="cursor:pointer;">DML7</a> 
      	<%}else{%>
      		<a href="#" title="DML7" class="button review" onclick="fnCompareDML(7)" style="cursor:pointer;">DML7</a>
      	<%}%>
      	<%if( (ValidationUtil.isValid(arrListMain) && arrListMain.size()>10 && arrListMain.get(11).isDataDiffer()==true) 
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>20 && arrListMain.get(21).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>30 && arrListMain.get(31).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>40 && arrListMain.get(41).isDataDiffer()==true)){%>
   		    <a href="#" title="DML8" class="button review" onclick="fnCompareDML(8)" id="changeFlagColor" style="cursor:pointer;">DML8</a> 
      	<%}else{%>
      		<a href="#" title="DML8" class="button review" onclick="fnCompareDML(8)" style="cursor:pointer;">DML8</a>
      	<%}%>
      	<%if( (ValidationUtil.isValid(arrListMain) && arrListMain.size()>11 && arrListMain.get(12).isDataDiffer()==true) 
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>21 && arrListMain.get(22).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>31 && arrListMain.get(32).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>41 && arrListMain.get(42).isDataDiffer()==true)){%>
   		    <a href="#" title="DML9" class="button review" onclick="fnCompareDML(9)" id="changeFlagColor" style="cursor:pointer;">DML9</a> 
      	<%}else{%>
      		<a href="#" title="DML9" class="button review" onclick="fnCompareDML(9)" style="cursor:pointer;">DML9</a>
      	<%}%>
      	<%if( (ValidationUtil.isValid(arrListMain) && arrListMain.size()>12 && arrListMain.get(13).isDataDiffer()==true) 
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>22 && arrListMain.get(23).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>32 && arrListMain.get(33).isDataDiffer()==true)
      			|| (ValidationUtil.isValid(arrListMain) && arrListMain.size()>42 && arrListMain.get(43).isDataDiffer()==true)){%>
   		    <a href="#" title="DML10" class="button review" onclick="fnCompareDML(10)" id="changeFlagColor" style="cursor:pointer;">DML10</a> 
      	<%}else{%>
      		<a href="#" title="DML10" class="button review" onclick="fnCompareDML(10)" style="cursor:pointer;">DML10</a>
      	<%}%>
     </div>
 </div>	  
</div>
</FORM>
<style type="text/css">
#tableIDExeSeqComparePop {
    padding: 7px 10px !important;
    font-weight: bold;
}
.slidingTableDivPop {
    overflow: auto;
    height:450px;
}
.wowwindow-controlbarCompareExeSeq{
    background: linear-gradient(#006599, #004E78) repeat scroll 0% 0% transparent;
    filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#006599', endColorstr='#004e78');
    line-height: 25px;
    overflow: hidden;
    padding: 0 5px 0 5px;
 }
 .slidingTableDivPop .button{
 display:inline-block;
 margin-left:30px;
 }
 .commonOverlay{
 display:none;
 }
 #commonOverlay{
 display:none;
 }
 #changeFlagColor{
 color: red;
 }
</style>
