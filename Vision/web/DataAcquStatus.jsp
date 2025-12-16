<%@page import="com.vision.vb.DataAcquConsoleVb"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<!-- <script type="text/javascript" src="js/StringUtils.js"></script> -->
<%@include file="StringUtils.jsp" %>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	
	int PopCtr=0;	
	int pageSize = 20;
	int popRecCount= 0;
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows =0;
	int index =0;
	String displayMessage = "";
	String actionType = "Clear";
	String strResult          = "";
  	String strSeverity        = "";
  	String strDEFAULTCTRYLEBOOK   = "";
	String defCountry="";
	String defLeBook="";
	DataAcquConsoleVb vObjMain = null;
	List<DataAcquConsoleVb> acqList = null;
	ArrayList<Object> acqListData = new ArrayList<Object>();
  	HttpSession httpses = request.getSession();
  	ExceptionCode exceptionCode = null;
  	int seq=0;
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new DataAcquConsoleVb();
	}
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
		  defLeBook=strDEFAULTCTRYLEBOOK.split("\\-")[1];
	}
	if (request.getAttribute("DataAcquConsoleDataStatus") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("DataAcquConsoleDataStatus");
		vObjMain = (DataAcquConsoleVb)exceptionCode.getOtherInfo();
		acqList = (List<DataAcquConsoleVb>)exceptionCode.getRequest();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			popRecCount =acqList.size();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
	}
	if(popRecCount>0){
		// vObjMain.setTotalRows(popRecCount);
		 vObjMain.setLeBookDesc(acqList.get(0).getLeBookDesc());
		 vObjMain.setLeBook(defCountry+"-"+acqList.get(0).getLeBook());
		 totalRows = vObjMain.getTotalRows();
		 index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
		 seq=((index-1) * pageSize);
		 ResourceBundle rsb = CommonUtils.getResourceManger();
	 	 displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
		}
%>
<%if(exceptionCode.getErrorCode() !=1){
  	strResult = exceptionCode.getErrorMsg();
	strResult = strResult.replace("'", "");
	strResult = strResult.replace('"', ' ');
	strResult = strResult.replaceAll("  ", "");
	strResult = strResult.trim();
	if(strResult.indexOf(" ORA-")>0)
		strResult = strResult.substring(0, strResult.indexOf(" ORA-"));
%>
<script>
	getErrorMsg ='<%=strResult%>'; 
	$.msgBox({
		title:"<message:message code='error' javaScriptEscape='true' />", 
		    content:getErrorMsg,
		    type:"error",
		    afterClose: function() { 
		    	document.getElementById('lightcontentreviewDataAcq').style.display='none';
				document.getElementById('fadecontentreviewDataAcq').style.display='none';	
				$('#lightcontentreview > #commonOverlay').remove();
		    }
		});
</script>
<%}%>

<%if(acqList != null){%>
	<script>
	$( "#lightcontentreviewDataAcq" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
	});
	var defaultCountry= "<%=defCountry%>"
	function setHeightPop2(){
		var w=$('#center').parent().width();
		var Cw=(w*96)/100;
		var Lw= (w*2)/100;
		$('.white_overlaycontentreviewDataAcq').css('left',Lw);
		$('.white_overlaycontentreviewDataAcq').css('width',Cw);
		$('.white_overlaycontentreviewDataAcq').css('max-width',Cw);
		$('.white_overlaycontentreviewDataAcq').css('top','');
		$('.white_overlaycontentreviewDataAcq').removeClass("top");
		
		var h=$('#center').parent().height();
		var Ch=(h*95)/100;
		var barHeight=$('#lightcontentreviewDataAcq > .wowwindow-controlbar').height();
		$('#lightcontentreviewDataAcq').css('height',Ch);
		$('.slidingDivDataAcq').css('height',Ch-barHeight);
	}
	setHeightPop2();
	$(window).resize( function () {
		tablePop2.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { tablePop2.fnAdjustColumnSizing(false);}, 100);
     });
     
     function addControls(intIndex,enableA,enableAdd){
     
		var tableObj = $(".slidingDivDataAcq > #gridtableID");
		var e1 = document.createElement('tr');
	    var td1 = document.createElement('td');
	    var td2 = document.createElement('td');
	    var td3 = document.createElement('td');
	    var td4 = document.createElement('td');
	    var td5 = document.createElement('td');
	    var td6 = document.createElement('td');
	    var td7 = document.createElement('td');
	    var td8 = document.createElement('td');
	    var td9 = document.createElement('td');
	    if(intIndex % 2==0)
			e1.className  = 'row1';
	    else
	    	e1.className  = 'row2';
		
	    td1.align='center';
	    td2.align='left';
	    td3.align='left';
	    td4.align='left';
	    td5.align='left';
	    td6.align='left';
	    td7.align='center';
	    td8.align='center';
	    td9.align='center';
	    
	    td1.innerHTML=<%=seq%>+intIndex;     
	    td2.innerHTML= "<label type=text style='text-align:left !important;white-space: nowrap;' class='CategoryReports" + intIndex + "' name='txtAcqStatusStakeholder" + intIndex + "' id='txtAcqStatusStakeholder" + intIndex + "'/>";
	    td3.innerHTML= "<label type=text style='text-align:left !important;white-space: nowrap;color:blue;cursor:pointer;' onclick=\"drillDownTemplate('"+ intIndex +"');\" id='txtLblAcqStatusTemplateName" + intIndex + "'/><input type='text' style='display:none;text-align:left;color:blue;cursor:pointer;' readonly='readonly' name='template" + intIndex + "' id='txtAcqStatusTemplateName" + intIndex + "' value='' ><input type='hidden' name='leBook" + intIndex + "' id='txtLeBook" + intIndex + "' value=''><input type='hidden' name='country" + intIndex + "' id='txtCountry" + intIndex + "' value=''>";
	    td4.innerHTML= "<label type=text style='text-align:left;width: 50px;color:#000;' name='txtType" + intIndex + "' id='txtType" + intIndex + "'/>";
	    td5.innerHTML= "<label type=text style='text-align:left;width: 50px;color:#000;' name='txtFrequency" + intIndex + "' id='txtFrequency" + intIndex + "'/>";
	    td6.innerHTML= "<label type=text style='text-align:left;width: 50px;color:#000;' name='txtStatus" + intIndex + "' id='txtStatus" + intIndex + "'/>";
		td7.innerHTML= "<img src='images/subforVerification.png' style='cursor:pointer;' id='imgSmsFlag" + intIndex + "' onclick=\"drillDownAlert('sms','"+ intIndex +"');\"><input type='hidden' name='smsFlag' id='txtSMS" + intIndex + "' value=''/>";
		td8.innerHTML= "<img src='images/subforVerification.png' style='cursor:pointer;' id='imgEmailFlag" + intIndex + "' onclick=\"drillDownAlert('email','"+ intIndex +"');\"><input type='hidden' name='emailFag' id='txtEmail" + intIndex + "' value=''/>";
		td9.innerHTML= "<img src='images/subforVerification.png' style='cursor:pointer;' id='imgAuditFlag" + intIndex + "' onclick=\"drillDownAlert('audit','"+ intIndex +"');\"><input type='hidden' name='auditFag' id='txtAudit" + intIndex + "' value=''/>";
		
	    e1.appendChild(td1);
		e1.appendChild(td2);
		e1.appendChild(td3);
		e1.appendChild(td4);
		e1.appendChild(td5);
		e1.appendChild(td6);
		e1.appendChild(td7);
		e1.appendChild(td8);
		e1.appendChild(td9);
		
		if(intIndex==0){
			$(".slidingDivDataAcq > #gridtableID > tbody")[0].appendChild(e1);
		}else{
			if($('.slidingDivDataAcq > #gridtableID > tbody > tr#'+intIndex+'').length > 0){
				$('.slidingDivDataAcq > #gridtableID > tbody > tr#'+intIndex+'').html(td1);
				$('.slidingDivDataAcq > #gridtableID > tbody > tr#'+intIndex+'').append(td2);
				$('.slidingDivDataAcq > #gridtableID > tbody > tr#'+intIndex+'').append(td3);
				$('.slidingDivDataAcq > #gridtableID > tbody > tr#'+intIndex+'').append(td4);
				$('.slidingDivDataAcq > #gridtableID > tbody > tr#'+intIndex+'').append(td5);
				$('.slidingDivDataAcq > #gridtableID > tbody > tr#'+intIndex+'').append(td6);
				$('.slidingDivDataAcq > #gridtableID > tbody > tr#'+intIndex+'').append(td7);
				$('.slidingDivDataAcq > #gridtableID > tbody > tr#'+intIndex+'').append(td8);
				$('.slidingDivDataAcq > #gridtableID > tbody > tr#'+intIndex+'').append(td9);
			}else{
			$(".slidingDivDataAcq > #gridtableID > tbody")[0].appendChild(e1);
		}
	 }
	}
	
	function createControls(intVal, profileAdd){
	    for(intIndex = 0; intIndex < intVal; intIndex++){
	        if(intIndex==0){
	        	 addControls(intIndex,false,profileAdd);
	        }else{
	        	 var cls="row2";
	             if(intIndex%2 ==0){
	                 cls="row1";
	             }
				$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	        }
	    }
	}
	
	function navPage(d){
		var index = parseInt(document.getElementById("txtAcqStatusStakeholderInternalStatus").value);
		if(index == 0)
			index = index + 1;
		index +=d;
		refreshDataProvider(index);	
	}
	
	function refreshDataProvider(start){
		document.getElementById("txtAcqStatusStakeholderCurrentPage").value = start;
		document.getElementById("txtAcqStatusStakeholderInternalStatus").value = start;
		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   	var frequency="";
	   	var date="";
	   	var categoryType="";
	   	var leBook="";
	   	var acqStatus="";
	   	var acqProcess="";
	   	
	   	if(document.getElementById('txtAcqStatusStakeholderFrequency')){
    	   frequency=document.getElementById('txtAcqStatusStakeholderFrequency').value;
    	}
    	if(document.getElementById('txtAcqStatusStakeholderBusinessDate')){
    	   date=document.getElementById('txtAcqStatusStakeholderBusinessDate').value;
    	}
    	if(document.getElementById('txtAcqStatusStakeholderProcessStatus')){
    	   acqStatus=document.getElementById('txtAcqStatusStakeholderProcessStatus').value;
    	}
    	if(document.getElementById('txtAcqStatusStakeholderProcessType')){
    	   acqProcess=document.getElementById('txtAcqStatusStakeholderProcessType').value;
    	}
    	if(document.getElementById('categoryType')){
    	   categoryType=document.getElementById('categoryType').value;
    	}
    	if(document.getElementById('frmDataAcquConsoleStakeHolder')){
    	   leBook=$('#frmDataAcquConsoleStakeHolder > #leBook').val();
    	}
	   	var queryString = '';
	   	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	   	queryString=queryString+'currentPage='+start;
	   	queryString=queryString+'&internalStatus='+start;
	   	queryString=queryString+'&categoryType='+categoryType;
		queryString=queryString+'&leBook='+leBook;
    	queryString=queryString+'&frequency='+frequency;
		queryString=queryString+'&businessDate1='+date;
		queryString=queryString+'&acqProcessType='+acqProcess;
		queryString=queryString+'&acquisitionStatus='+acqStatus;
		if(document.getElementById('frmDataAcquConsoleCategoryType')){
			queryString=queryString+'&logicFlag=C';
    	}else{
   			queryString=queryString+'&logicFlag=B';
    	}
		queryString=queryString+'&reportId=ACQCON001';
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
     	var labelDataPop1=$('#labelDataPop1 > span').html();
     	var labelDataPop2=$('#labelDataPop2 > span').html();
     	var labelDataPop3=$('#labelDataPop3 > span').html();
     	var labelDataPop4=$('#labelDataPop4 > span').html();
     	
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'drillDownAcquistionData.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
     		    showProgressBar();
   	 	 	 },complete: function (){
	          	hideProgressBar();
	          	if(stringHasValue(getErrorMsg)){
	          		getErrorMsg=null;
	          		return false;
	          	}
	        	document.getElementById('lightcontentreviewDataAcq').style.display='block';
				document.getElementById('fadecontentreviewDataAcq').style.display='block';		
				$('#frmDataAcquConsoleStakeHolder > #categoryType').val(categoryType);	
				$('#frmDataAcquConsoleStakeHolder > #leBook').val(leBook);	
				$('#frmDataAcquConsoleStakeHolder > #txtAcqStatusStakeholderFrequency').val(frequency);	
				$('#frmDataAcquConsoleStakeHolder > #txtAcqStatusStakeholderBusinessDate').val(date);	
				$('#frmDataAcquConsoleStakeHolder > #txtAcqStatusStakeholderProcessType').val(acqProcess);	
				$('#frmDataAcquConsoleStakeHolder > #txtAcqStatusStakeholderProcessStatus').val(acqStatus);	
			
 				 $('#labelDataPop1 > span').html(labelDataPop1);
				 $('#labelDataPop2 > span').html(labelDataPop2);
				 if(document.getElementById('frmDataAcquConsoleCategoryType')){
					 $('.slidingDivDataAcq > #labelDataPop3').html('<message:message code="leBook"/>&nbsp;&nbsp;:&nbsp;&nbsp;<span></span>');
    			 }
				 $('#labelDataPop3 > span').html(labelDataPop3);
				 $('#labelDataPop4 > span').html(labelDataPop4);
				 $('#lightcontentreviewDataAcq > .wowwindow-controlbar > .wowwindow-title').append(" - "+labelDataPop3+" - "+labelDataPop2+" - "+labelDataPop4+" <message:message code='details' />");
			
			 /*Setting Datatable Height*/				
				var lightcontentreviewH=$('#lightcontentreviewDataAcq').height();
				var barHeight=$('#lightcontentreviewDataAcq > .wowwindow-controlbar').height();
				$('.slidingDivDataAcq').css('height',lightcontentreviewH-25-10);
				var slidingDiv1H=$('.slidingDivDataAcq').height();
				var slidingDiv1TableH=(slidingDiv1H*80)/100-20;
				document.getElementById('leBook').value=leBook;			
				 tablePop2=$('.slidingDivDataAcq > .display').dataTable( {
					"scrollY":""+slidingDiv1TableH+"px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"destroy": false
			 	  }); 
  	         },success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentreviewDataAcq').html(output);
 			      }else{
 			 		 $('#lightcontentreviewDataAcq').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
	}

	</script>
	<div class="wowwindow-controlbar">
		<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightclosereviewDataAcqData();" ></div>
		<span class="wowwindow-title"><message:message code="dataAcquisitionsStakeHodlerWise" /></span>
		</div>
	<form  action="post" name="frmDataAcquConsoleStakeHolder" id="frmDataAcquConsoleStakeHolder">
		<input type="hidden" name="reportId" id="reportId" value="ACQ_CON_V1"/>
		<input type="hidden" name="categoryType" id="categoryType" value=""/>
		<input type="hidden" name="leBook" id="leBook" value="<%=vObjMain.getLeBook() %>"/>
		<input type="hidden" name="leBookDesc" id="leBookDesc" value="<%=vObjMain.getLeBookDesc()%>"/>
		<input type="hidden" name="htxtoffset" id="htxtoffset" value="<%=acqList.size()%>>"/>
		<input type="hidden" name="currentPage" id="txtAcqStatusStakeholderCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
		<input type="hidden" name="internalStatus" id="txtAcqStatusStakeholderInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
		<input type="hidden" name="stakeHolderFrequency" id="txtAcqStatusStakeholderFrequency" value=""/>
		<input type="hidden" name="stakeHolderBusinessDate" id="txtAcqStatusStakeholderBusinessDate" value=""/>
		<input type="hidden" name="stakeHolderProcessType" id="txtAcqStatusStakeholderProcessType" value=""/>
		<input type="hidden" name="stakeHolderProcessStatus" id="txtAcqStatusStakeholderProcessStatus" value=""/>
		
		<div class="slidingDivDataAcq" style="display: block;padding-bottom:0px !important;width:auto !important;">
			<label id="labelDataPop1" class="labelData"><message:message code="businessDate"/>&nbsp;&nbsp;:&nbsp;&nbsp;<span></span></label>
			<label id="labelDataPop2" class="labelData"><message:message code="frequency"/>&nbsp;&nbsp;:&nbsp;&nbsp;<span></span></label>
			<label id="labelDataPop3" class="labelData"><message:message code="businessCategoryInternalSystem"/>&nbsp;&nbsp;:&nbsp;&nbsp;<span></span></label>
			<label id="labelDataPop4" class="labelData"><message:message code="acquisitionProcessType"/>&nbsp;&nbsp;:&nbsp;&nbsp;<span></span></label>
		
			<table class="display" id="gridtableID">
				<thead>
					<tr>
						<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="SNO"/></th>
						<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="stakeHolder"/></th>
		      			<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="templateName"/></th>
						<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="aDF"/> / <message:message code="excelUpload"/></th>
						<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="frequency"/></th>
						<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="status"/></th>
						<th class="ui-state-default" nowrap colspan="2" style="border-bottom:0px !important;"><message:message code="alert"/></th>
						<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="audit"/></th>
		            </tr>
		            <tr>
						<th class="ui-state-default" nowrap><message:message code="sms"/></th>
		      			<th class="ui-state-default" nowrap><message:message code="email"/></th>
		            </tr>
				</thead>
				<tbody></tbody>
			</table>
			<script>
			<%if (acqList.size() > 0 ){%>
				document.frmDataAcquConsoleStakeHolder.htxtoffset.value = <%=acqList.size()%>
				<%int intidxStakeHolder =1;
					for(DataAcquConsoleVb dataAcquConsoleVb : acqList){
					%>
						addControls(<%=intidxStakeHolder%>,false,true);
						document.getElementById("txtAcqStatusStakeholder"+<%=intidxStakeHolder%>).innerHTML = "<%=dataAcquConsoleVb.getLeBookDesc()%>";
						document.getElementById("txtLeBook"+<%=intidxStakeHolder%>).value = "<%=dataAcquConsoleVb.getLeBook() %>";
						document.getElementById("txtCountry"+<%=intidxStakeHolder%>).value = "<%=dataAcquConsoleVb.getCountry() %>";
						document.getElementById("txtLblAcqStatusTemplateName"+<%=intidxStakeHolder%>).innerHTML = "<%=dataAcquConsoleVb.getTemplate() %>";
						document.getElementById("txtAcqStatusTemplateName"+<%=intidxStakeHolder%>).value = "<%=dataAcquConsoleVb.getTemplate() %>";
						document.getElementById("txtType"+<%=intidxStakeHolder%>).innerHTML = "<%=dataAcquConsoleVb.getAdfUpload() %>";
						document.getElementById("txtFrequency"+<%=intidxStakeHolder%>).innerHTML = "<%=dataAcquConsoleVb.getFrequency() %>";
						document.getElementById("txtStatus"+<%=intidxStakeHolder%>).innerHTML = "<%=dataAcquConsoleVb.getStatus() %>";			
						document.getElementById("txtSMS"+<%=intidxStakeHolder%>).value = "<%=dataAcquConsoleVb.getSms()%>";
						if(document.getElementById("txtSMS"+<%=intidxStakeHolder%>).value=="N"){
							$('#imgSmsFlag'+<%=intidxStakeHolder%>).attr('src','images/alert_delete.png');
							$('#imgSmsFlag'+<%=intidxStakeHolder%>).removeAttr('onclick');
							$('#imgSmsFlag'+<%=intidxStakeHolder%>).css('cursor','default');
						}
						document.getElementById("txtEmail"+<%=intidxStakeHolder%>).value = "<%=dataAcquConsoleVb.getEmail()%>";
						if(document.getElementById("txtEmail"+<%=intidxStakeHolder%>).value=="N"){
							$('#imgEmailFlag'+<%=intidxStakeHolder%>).attr('src','images/alert_delete.png');
							$('#imgEmailFlag'+<%=intidxStakeHolder%>).removeAttr('onclick');
							$('#imgEmailFlag'+<%=intidxStakeHolder%>).css('cursor','default');
						}
						document.getElementById("txtAudit" + <%=intidxStakeHolder%>).value="<%=dataAcquConsoleVb.getAudit()%>";
						if(document.getElementById("txtAudit"+<%=intidxStakeHolder%>).value=="N"){
							$('#imgAuditFlag'+<%=intidxStakeHolder%>).attr('src','images/alert_delete.png');
							$('#imgAuditFlag'+<%=intidxStakeHolder%>).removeAttr('onclick');
							$('#imgAuditFlag'+<%=intidxStakeHolder%>).css('cursor','default');
						}
				<%intidxStakeHolder++;
				 }
				 if(popRecCount < 20){
					for (; popRecCount < intDisplaySize; popRecCount++) {
				 %>
					 $('.slidingDivDataAcq > #gridtableID > tbody').append('<tr id="<%=popRecCount%>" <%if(popRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>'); 
				<%}}
			}else {%>
				createControls(20, addProfile);
			<%}%>
			</script>
			
<%if (popRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (popRecCount > intDisplaySize)
		popRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
		</div>
	</form>
</div>
<style type="text/css">
#gridtableID > tbody > tr > td:nth-child(2){
  	text-align:left !important;
  	color:#000;
  	height: 20px;
    padding: 0 3px;
 }

 #gridtableID > tbody > tr > td:nth-child(3),#gridtableID > tbody > tr > td:nth-child(4),#gridtableID > tbody > tr > td:nth-child(5){
  	text-align:left !important;
  	color:#000;
  	height: 20px;
    padding: 0 3px;
 }
 #gridtableID > tbody > tr > td:nth-child(1),#gridtableID > tbody > tr > td:nth-child(7),#gridtableID > tbody > tr > td:nth-child(8){
  	text-align:center !important;
 }
 #gridtableID > tbody > tr > td{
  	color:#000;
  	height: 20px;
    padding: 0 3px;
 }
 .display th{
 	border: 1px solid #DFE8F6 !important;
 }
</style>
<script>
function lightclosereviewDataAcqData(){
	document.getElementById('lightcontentreviewDataAcq').style.display='none';
	document.getElementById('fadecontentreviewDataAcq').style.display='none';
	document.getElementById('lightcontentreviewDataAcq').innerHTML='';
	$('body > #commonOverlay').remove();
	sessionStorage.setItem("popup",'');
}
function drillDownAlert(type,loopCnt){
	if(ajx_req1){
	   ajx_req1.abort();
   	}
   	var queryString='';
   	var categoryType='';
	var leBook='';
	var action='';
	var alertType='';
	var template='';
	
   	if(document.getElementById('categoryType')){
   	   categoryType=document.getElementById('categoryType').value;
   	}
	if(document.getElementById('txtAcqStatusTemplateName'+loopCnt)){
	   template=document.getElementById('txtAcqStatusTemplateName'+loopCnt).value;
	}
	if(document.getElementById('txtLeBook'+loopCnt)){
	   leBook=document.getElementById('txtLeBook'+loopCnt).value;
	}
	if(document.getElementById('txtCountry'+loopCnt)){
	   country=document.getElementById('txtCountry'+loopCnt).value;
	}
	leBook =country+"-"+leBook;
   	if(type=="sms"){
   	    action="drillDownSmsConsole.html";	
   	    alertType="sms";
   	}else if(type=="email"){
   		action="drillDownEmailConsole.html";
   		alertType="email";
   	}else{
   		action="drillDownAuditConsole.html";
   		alertType="audit";
   	}

   	var date =$('#labelDataPop1 > span').html();
   	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'loopCnt='+loopCnt; //pass loopcnt and get the template name in controller
	queryString=queryString+'&alertType='+alertType;
	queryString=queryString+'&stakeHolderBusinessDate='+date;
	queryString=queryString+'&htxtoffset=';
	queryString=queryString+'&currentPage=';
	queryString=queryString+'&internalStatus=';
	queryString=queryString+'&categoryType='+categoryType;
	queryString=queryString+'&template='+template;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
	   fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url:action+'?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
 	  			document.getElementById('lightcontentreviewAlert').style.display='none';
				document.getElementById('fadecontentreviewAlert').style.display='none';	
    		    showProgressBar();
  	 	 	 },complete: function (){
	          	hideProgressBar();
	          	if(stringHasValue(getErrorMsg)){
	          		getErrorMsg=null;
	          		return false;
	          	}
	        	document.getElementById('lightcontentreviewAlert').style.display='block';
				document.getElementById('fadecontentreviewAlert').style.display='block';		
				if(document.getElementById('alertRowCnt')){
			   	   document.getElementById('alertRowCnt').value=loopCnt;
			   	}
				 $('.slidingDivAlert > .display').dataTable( {
			 		"scrollY":"450px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"destroy": false
			 	  });
			 	  $('#lightcontentreviewDataAcq').append('<div id="commonOverlay"></div>');
 	         },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreviewAlert').html(output);
			      }else{
			 		 $('#lightcontentreviewAlert').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  }); 
}

var tablePopTemplate=null;
function drillDownTemplate(loopCnt){
	if(ajx_req1){
	   ajx_req1.abort();
   	}
   	var queryString='';
   	var templateName='';
   	var leBook='';
   	
   	if(document.getElementById('txtAcqStatusTemplateName'+loopCnt)){
   	   templateName=document.getElementById('txtAcqStatusTemplateName'+loopCnt).value;
   	}
   	if(document.getElementById('txtLeBook'+loopCnt)){
   	   leBook=document.getElementById('txtLeBook'+loopCnt).value;
   	}
   	if(document.getElementById('txtCountry'+loopCnt)){
   	   country=document.getElementById('txtCountry'+loopCnt).value;
   	}
   	leBook = country+"-"+leBook;
   	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'templateName='+templateName;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&country='+defaultCountry;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'drillDownTemplate.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
	  		document.getElementById('lightcontentreviewAlert').style.display='none';
			document.getElementById('fadecontentreviewAlert').style.display='none';	
   			showProgressBar();
 	 	 },complete: function (){
          	hideProgressBar();
          	if(stringHasValue(getErrorMsg)){
          		getErrorMsg=null;
          		return false;
          	}
        	document.getElementById('lightcontentreviewAlert').style.display='block';
			document.getElementById('fadecontentreviewAlert').style.display='block';	
	     },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentreviewAlert').html(output);
		      }else{
		 		 $('#lightcontentreviewAlert').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
 		 },failure: function(output) {
 		 }
	  });
}
</script>
<%}%>