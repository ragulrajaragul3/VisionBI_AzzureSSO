<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.DataAcqProcessContWb"%>
<%@page import="com.vision.vb.DataAcqProcessContVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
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
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList templatenameArrayC = null;
	ArrayList acquisitionprocesstypeArrayC = null;
	ArrayList frequencyprocessArrayC = null;
	ArrayList acquisitionstatusArrayC = null;
	ArrayList connectivitytypeArrayC = null;
	ArrayList databasetypeArrayC = null;
	ArrayList sourcescripttypeArrayC = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	DataAcqProcessContVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	String dateBusinessDate ="";
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		vObjMain = (DataAcqProcessContVb)arrListMain.get(0);
 	}
 	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			templatenameArrayC = (ArrayList) list.get(2);
			acquisitionprocesstypeArrayC = (ArrayList) list.get(3);
			frequencyprocessArrayC = (ArrayList) list.get(4);
			acquisitionstatusArrayC = (ArrayList) list.get(5);
		    connectivitytypeArrayC= (ArrayList) list.get(6);
			databasetypeArrayC= (ArrayList) list.get(7);
			sourcescripttypeArrayC= (ArrayList) list.get(8);
		}		
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		arrListMain = (ArrayList)exceptionCode.getOtherInfo();
		intRecCount = arrListMain.size();
		vObjMain = (DataAcqProcessContVb)arrListMain.get(0);		
	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();

   if(session.getAttribute("dateFmtM_MONYYYY")!=null)
		dateBusinessDate = (String)session.getAttribute("dateFmtD_DDMONYYYY");
 	
%>

<script>
$(function(){ // DOM READY shorthand

	$('#show_hide').click(function( e ){
        e.preventDefault();
       	if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        }
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontent').removeAttr('style');
        $('#lightcontent').css('display','block');
        $('#lightcontent').css('cursor','move');
        $('#lightcontent').css('z-index','1002');
        var w=$('#center').parent().width();
		var aw=(w-586)/2;
		$('.white_overlaycontent').css('left',aw);
		$('.white_overlaycontent').css('right',aw);
    });
});

$( "#lightcontent" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});

function fnBulkApprove(){
   	var intCount = document.frm_winpopup.elements.length;
  	var ctrlname = '';
  	var intSelCount = 0;
	document.frm_winpopup.chkAll.checked = false;
  	for(var intLoop = 0; intLoop < intCount; intLoop++){
  		ctrlname = document.frm_winpopup.elements[intLoop].name;
  		if (ctrlname.substr(0,3) == "chk" && document.frm_winpopup.elements[intLoop].checked == true){
  			ctrlname = document.frm_winpopup.elements[intLoop].name.substr(3);
			ctrlname = 'htxtmaker' + ctrlname;
			if (document.getElementById(ctrlname).value == "<%=intMaker%>"){
				$.msgBox({
				    title:"<message:message code='bulkApprove' javaScriptEscape='true' />",
				    content:"<message:message code='alertMakercannotapprove' javaScriptEscape='true' />",
				    type:"error"
				});				
				return;
			}
			intSelCount++;
  	 	}
  	}
  	if (intSelCount == 0){
  	 	$.msgBox({
		    title:"<message:message code='bulkApprove' javaScriptEscape='true' />",
		    content:"<message:message code='alertNoEntriesHaveBeenSelectedForApproval' javaScriptEscape='true' />",
		    type:"error"
		});
  	 	return;
  	}
	fnSubmit("Bulk Approve");
}
function fnBulkReject(){
 	document.frm_winpopup.chkAll.checked = false;
 	if (fnAppValidToSubmit() == false){
  	 	$.msgBox({
		    title:"<message:message code='bulkReject' javaScriptEscape='true' />",
		    content:"<message:message code='alertNoEntriesHaveBeenSelectedForRejection' javaScriptEscape='true' />",
		    type:"error"
		});
  		return;
	}
	fnSubmit("Bulk Reject");
}
function fnAppValidToSubmit(){
	var intCount =document.frm_winpopup.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frm_winpopup.elements[intLoop].checked == true &&
			document.frm_winpopup.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function fnSubmit(strcategoryvalue){
	$( ".display1 tr" ).each(function() {
		if( ($(this).css("background-color") == "rgb(41, 171, 225)") || ($(this).css("background-color") == "#29abe1")) {
			sessionStorage.setItem("CheckOperation",'Yes');
 	    }
 	 }); 	
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';		

	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	  var mydata = $("form#frm_winpopup").serialize();

	  var act;
	  if (strcategoryvalue == "Bulk Approve")
  		act="builkDataAcqProcessContApproval.html";
  	  else
  	   act="builkDataAcqProcessContReject.html";
		 $('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');
			
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            beforeSend: function (){
            		 showProgressBar();
         	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
        	  },
	            success: function(response, textStatus, xhr) {
	               $('#lightcontent').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}

function fnClose(){
	top.opener.document.frmDataAcqProcessCont.htxtshowpopup.value = "false";
}
function displayDetails(varTemplatename, varCountry, varLeBook, varBusinessDate ,varStat,highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmDataAcqProcessCont.txtTemplatename.disabled = false;
	document.frmDataAcqProcessCont.txtTemplatename.value = varTemplatename;
	document.frmDataAcqProcessCont.txtCountry.disabled = false;
	document.frmDataAcqProcessCont.txtCountry.value = varCountry;
	document.frmDataAcqProcessCont.txtLeBook.disabled = false;
	document.frmDataAcqProcessCont.txtLeBook.value = varLeBook;
	document.frmDataAcqProcessCont.txtBusinessDate.disabled = false;
	document.frmDataAcqProcessCont.txtBusinessDate.value = varBusinessDate;
	fnSubmitVT();
	
}
function navPage(d){
	var index = parseInt(document.getElementById("txtInternalStatus").value);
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
	queryString = $("#frm_winpopup").serialize();
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;	 /* $('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>'); */
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDataAcqProcessCont.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
            		 showProgressBar();
         	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
        	  },
		 	  success: function(output) {
			 	 if(output!=""){
				 	$('#lightcontent').html(output);
			      }else{
			 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}

</script>

<FORM NAME="frm_winpopup" METHOD="POST" id="frm_winpopup">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<!-- Query Based on main page fields -->
<input type="hidden" name="country" value="<%=vObjMain.getCountry()%>"/>
<input type="hidden" name="lebook" value="<%=vObjMain.getLebook()%>"/>
<input type="hidden" name="templatename" value="<%=vObjMain.getTemplatename()%>"/>
<input type="hidden" name="nextprocesstime" value="<%=vObjMain.getNextprocesstime()%>"/>
<input type="hidden" name="acquisitionprocesstype" value="<%=vObjMain.getAcquisitionprocesstype()%>"/>
<input type="hidden" name="frequencyprocess" value="<%=vObjMain.getFrequencyprocess()%>"/>
<input type="hidden" name="processsequence" value="<%=vObjMain.getProcesssequence()%>"/>
<input type="hidden" name="recordsfetchedcount" value="<%=vObjMain.getRecordsfetchedcount()%>"/>
<input type="hidden" name="acquisitionstatus" value="<%=vObjMain.getAcquisitionstatus()%>"/>
<input type="hidden" name="acquprocontstatus" value="<%=vObjMain.getAcquprocontstatus()%>"/>          
<input type="hidden" name="recordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
<input type="hidden" name="connectivitytype"  value="<%=vObjMain.getConnectivitytype()%>"/>
<input type="hidden" name="connectivitydetails" value="<%=vObjMain.getConnectivitydetails()%>"/>
<input type="hidden" name="databasetype"  value="<%=vObjMain.getDatabasetype()%>"/>
<input type="hidden" name="sourcescripttype" value="<%=vObjMain.getSourcescripttype()%>"/>
<input type="hidden" name="accesspermision"  value="<%=vObjMain.getAccesspermision()%>"/>
<input type="hidden" name="starttime"  value="<%=vObjMain.getStarttime()%>"/>
<input type="hidden" name="endtime"  value="<%=vObjMain.getEndtime()%>"/>
<input type="hidden" name="databaseconnectivitydetails" value="<%=vObjMain.getDatabaseconnectivitydetails()!=null?vObjMain.getDatabaseconnectivitydetails():""%>"/>
<input type="hidden" name="serverfolderdetails" value="<%=vObjMain.getServerfolderdetails()%>"/>
<input type="hidden" name="sourceserverscripts" value="<%=vObjMain.getSourceserverscripts()!=null?vObjMain.getSourceserverscripts():""%>"/>
<input type="hidden" name="targetserverscripts"  value="<%=vObjMain.getTargetserverscripts()%>"/>
<input type="hidden" name="preactivityScriptType"  value="<%=vObjMain.getPreactivityScriptType()%>"/>
<input type="hidden" name="acquisitionreadinessscripts" value="<%=vObjMain.getAcquisitionreadinessscripts()%>"/>
<input type="hidden" name="integrityscriptname"  value="<%=vObjMain.getIntegrityscriptname()!=null?vObjMain.getIntegrityscriptname():""%>"/>
<input type="hidden" name="alert1timeslot"  value="<%=vObjMain.getAlert1timeslot()%>"/>
<input type="hidden" name="alert1emailids" value="<%=vObjMain.getAlert1emailids()!=null?vObjMain.getAlert1emailids():""%>"/>
<input type="hidden" name="alert1mobileno" value="<%=vObjMain.getAlert1mobileno()!=null?vObjMain.getAlert1mobileno():""%>"/>
<input type="hidden" name="alert2emailids" value="<%=vObjMain.getAlert2emailids()!=null?vObjMain.getAlert2emailids():""%>"/>
<input type="hidden" name="alert2mobileno" value="<%=vObjMain.getAlert2mobileno()!=null?vObjMain.getAlert2mobileno():""%>"/>
<input type="hidden" name="alert3emailids"  value="<%=vObjMain.getAlert3emailids()!=null?vObjMain.getAlert3emailids():""%>"/>
<input type="hidden" name="alert3timeslot"  value="<%=vObjMain.getAlert3timeslot()!=null?vObjMain.getAlert3timeslot():""%>"/>
<input type="hidden" name="alert3mobileno"  value="<%=vObjMain.getAlert3mobileno()!=null?vObjMain.getAlert3mobileno():""%>"/>
<input type="hidden" name="adfsuccessfulemailids"  value="<%=vObjMain.getAdfsuccessfulemailids()!=null?vObjMain.getAdfsuccessfulemailids():""%>"/>
<input type="hidden" name="adffailedemailids"  value="<%=vObjMain.getAdffailedemailids()!=null?vObjMain.getAdffailedemailids():""%>"/>
<input type="hidden" name="preactivityScript" id='txtPreactivityScript' value="<%=vObjMain.getPreactivityScript()%>"/>
<input type="hidden" name="adfNextDay" id='txtAdfNextDay' value="<%=vObjMain.getAdfNextDay()%>"/>
<input type="hidden" name="adfNumber" id='txtAdfNumber' value="<%=vObjMain.getAdfNumber()%>"/>
<input type="hidden" name="subAdfNumber" id='txtSubAdfNumber' value="<%=vObjMain.getSubAdfNumber()%>"/>

<input type="hidden" name="adfEndDay" id='txtAdfEndDay' value="<%=vObjMain.getAdfEndDay()%>"/>

<input type="hidden" name="adfStartDay" id='txtAdfStartDay' value="<%=vObjMain.getAdfStartDay()%>"/>


<div class="wowwindow-controlbar">
	<div class="close"  title="<message:message code="clickToClose"/>"style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="dataAcqProcessContQuery" /></div>
 </div>
	<div class="slidingDiv" style="display: block;">
	
		<table class="display1" id="gridtableID">
		 <colgroup>
	        <col width="25px">
	       <col width="100px">
	       <col width="100px">
	       <col width="140px">
	       <col width="100px">
   		 </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectall('chkAll')"/></th>
				<th class="ui-state-default" nowrap><message:message code="country" /></th>
				<th class="ui-state-default" nowrap><message:message code="leBook" /></th>
				<th class="ui-state-default" nowrap><message:message code="dataInputTemplateName" /></th>
		        <th class="ui-state-default" nowrap><message:message code="indicator" /></th>
               </tr>
            </thead>
	        <tbody>
	         <%if ((intRecCount  == 2) && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (DataAcqProcessContVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				
				displayDetails('<%=vObjMain.getTemplatename()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLebook()%>','<%=vObjMain.getBusinessdate()%>',0,0);
			</script>	
			<%} else if (intRecCount > 1){
				for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
					
					/*if (intDisplaySize != 0){
						// If the total record is > display range, then remove the Last record from the array List
						if (Ctr == intDisplaySize){
							break;
						}
					}*/%>
		<!--All the Key fields to be Added Here -->
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (DataAcqProcessContVb) arrListMain.get(Ctr);%>
		<td align="center" id="ch">
			<input onClick="fnEachselectall('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>" <%if (vObjMain.getRecordIndicator() == 0) {%> disabled="true" <%}%>>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getCountry().length()>=55)?vObjMain.getLebook():"")%>" href="javascript:displayDetails('<%=vObjMain.getTemplatename()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLebook()%>','<%=vObjMain.getBusinessdate()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getCountry().length()>55)?vObjMain.getCountry().substring(0, 55)+"..":vObjMain.getCountry())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getLebook().length()>=55)?vObjMain.getLebook():"")%>" href="javascript:displayDetails('<%=vObjMain.getTemplatename()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLebook()%>','<%=vObjMain.getBusinessdate()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getLebook().length()>55)?vObjMain.getLebook().substring(0, 55)+"..":vObjMain.getLebook())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getTemplatename().length()>=25)?vObjMain.getTemplatename():"")%>" href="javascript:displayDetails('<%=vObjMain.getTemplatename()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLebook()%>','<%=vObjMain.getBusinessdate()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getTemplatename().length()>25)?vObjMain.getTemplatename().substring(0, 25)+"..":vObjMain.getTemplatename())%></a>
		</td>
		<td id="t">
			<% for (int Ctrl = 0; Ctrl < recordIArrayC.size(); Ctrl++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctrl);
				if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<%if(vObjMain.getRecordIndicator()!=0){intApproveEnabling = 1;}%>
					<a  id="aID" href="javascript:displayDetails('<%=vObjMain.getTemplatename()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLebook()%>','<%=vObjMain.getBusinessdate()%>', '<%=vObjNumTab.getNumSubTab()%>','<%=Ctr %>n');"><%=vObjNumTab.getDescription().trim()%></a>
				<%}%>
			<%}%>
			<input type="hidden" name="txtTemplatename<%=Ctr%>" value="<%=vObjMain.getTemplatename()%>">
			<input type="hidden" name="txtCountry<%=Ctr%>" value="<%=vObjMain.getCountry()%>">
			<input type="hidden" name="txtLeBook<%=Ctr%>" value="<%=vObjMain.getLebook()%>">
			<input type="hidden" name="txtBusinessDate<%=Ctr%>" value="<%=vObjMain.getBusinessdate()%>">
			<input type="hidden" name="htxtRecordIndicator<%=Ctr%>" value="<%=vObjMain.getRecordIndicator()%>">
			<input type="hidden" name="htxtmaker<%=Ctr%>" id="htxtmaker<%=Ctr%>" value="<%=vObjMain.getMaker()%>">		
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>

<!-- For Grid -->
<%if(intRecCount<21){
  //Ctr = Ctr+2;
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
  	<td id="ch">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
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
<%}
 if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		}
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
		}
					
		</script>
<%}}%>
<%if (intApproveEnabling == 1){%>
<%@include file="buttonsbulk.jsp"%>
<%}else if (intRecCount > 0){%>
 	<script>
  		document.frm_winpopup.chkAll.disabled = true;
 	</script>
<%}%>
</div>
</FORM>
