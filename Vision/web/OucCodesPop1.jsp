<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.wb.OucCodesWb"%>
<%@page import="com.vision.vb.OucCodesVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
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
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	OucCodesVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		vObjMain = (OucCodesVb)arrListMain.get(0);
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
		vObjMain = (OucCodesVb)arrListMain.get(0);		
		System.out.println("exceptionCode.getErrorMsg() : "+exceptionCode.getErrorMsg());
	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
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
  		act="builkOucCodesApproval.html";
  	  else
  	   act="builkOucCodesReject.html";
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	        beforeSend: function (){
           		 showProgressBar();
        	},complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontent').style.display='block';
				document.getElementById('fadecontent').style.display='block';		
        	},success: function(response, textStatus, xhr) {
	               $('#lightcontent').html(response);
	        },error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}

function fnClose(){
	top.opener.document.frmOucCodes.htxtshowpopup.value = "false";
}
function displayDetails(varVisionOuc, varStat,highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmOucCodes.txtVisionOUC.disabled = false;
	document.frmOucCodes.txtVisionOUC.value = varVisionOuc;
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
   	queryString=queryString+'currentPage='+start;
   	 
   	queryString=queryString+'&internalStatus='+start;
   	
	 $('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupOucCodes.html?'+queryString,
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
				 	sessionStorage.setItem("popup",output);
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

<!-- Query Based on main page fields -->
<input type="hidden" name="legalVehicle" value="<%=vObjMain.getLegalVehicle()%>"/>
<input type="hidden" name="legalVehicleDesc" value="<%=vObjMain.getLegalVehicleDesc()%>"/>
<input type="hidden" name="visionOuc" value="<%=vObjMain.getVisionOuc()%>"/>
<input type="hidden" name="oucShortDesc" value="<%=vObjMain.getOucShortDesc()%>"/>
<input type="hidden" name="oucDescription" value="<%=vObjMain.getOucDescription()%>"/>
<input type="hidden" name="regionProvince" value="<%=vObjMain.getRegionProvince()%>"/>
<input type="hidden" name="regionProvinceDesc" value="<%=vObjMain.getRegionProvinceDesc()%>"/>
<input type="hidden" name="regulatoryVehicle" value="<%=vObjMain.getRegulatoryVehicle()%>"/>
<input type="hidden" name="regulatoryVehicleDesc" value="<%=vObjMain.getRegulatoryVehicleDesc()%>"/>
<input type="hidden" name="oucType" value="<%=vObjMain.getOucType()%>"/>
<input type="hidden" name="oucProduct" value="<%=vObjMain.getOucProduct()%>"/>
<input type="hidden" name="oucProductDesc" value="<%=vObjMain.getOucProductDesc()%>"/>
<input type="hidden" name="customerSegment" value="<%=vObjMain.getCustomerSegment()%>"/>
<input type="hidden" name="customerSegmentDesc" value="<%=vObjMain.getCustomerSegmentDesc()%>"/>
<input type="hidden" name="misCountry" value="<%=vObjMain.getMisCountry()%>"/>
<input type="hidden" name="misCountryDesc" value="<%=vObjMain.getMisCountryDesc()%>"/>
<input type="hidden" name="misLebook" value="<%=vObjMain.getMisLebook()%>"/>
<input type="hidden" name="misLebookDesc" value="<%=vObjMain.getMisLebookDesc()%>"/>
<input type="hidden" name="oucLevel01" value="<%=vObjMain.getOucLevel01()%>"/>
<input type="hidden" name="oucLevel1Desc" value="<%=vObjMain.getOucLevel1Desc()%>"/>
<input type="hidden" name="oucLevel02" value="<%=vObjMain.getOucLevel02()%>"/>
<input type="hidden" name="oucLevel2Desc" value="<%=vObjMain.getOucLevel2Desc()%>"/>
<input type="hidden" name="oucLevel03" value="<%=vObjMain.getOucLevel03()%>"/>
<input type="hidden" name="oucLevel3Desc" value="<%=vObjMain.getOucLevel3Desc()%>"/>
<input type="hidden" name="oucLevel04" value="<%=vObjMain.getOucLevel04()%>"/>
<input type="hidden" name="oucLevel4Desc" value="<%=vObjMain.getOucLevel4Desc()%>"/>
<input type="hidden" name="oucLevel05" value="<%=vObjMain.getOucLevel05()%>"/>
<input type="hidden" name="oucLevel5Desc" value="<%=vObjMain.getOucLevel5Desc()%>"/>	
<input type="hidden" name="oucAttribute01" value="<%=vObjMain.getOucAttribute01()%>"/>
<input type="hidden" name="oucAttribute01Desc" value="<%=vObjMain.getOucAttribute01Desc()%>"/>
<input type="hidden" name="oucAttribute02" value="<%=vObjMain.getOucAttribute02()%>"/>
<input type="hidden" name="oucAttribute02Desc" value="<%=vObjMain.getOucAttribute02Desc()%>"/>
<input type="hidden" name="oucAttribute03" value="<%=vObjMain.getOucAttribute03()%>"/>
<input type="hidden" name="oucAttribute03Desc" value="<%=vObjMain.getOucAttribute03Desc()%>"/>
<input type="hidden" name="oucAttribute04" value="<%=vObjMain.getOucAttribute04()%>"/>
<input type="hidden" name="oucAttribute04Desc" value="<%=vObjMain.getOucAttribute04Desc()%>"/>
<input type="hidden" name="oucAttribute05" value="<%=vObjMain.getOucAttribute05()%>"/>
<input type="hidden" name="oucAttribute05Desc" value="<%=vObjMain.getOucAttribute05Desc()%>"/>
<input type="hidden" name="confidentiality" value="<%=vObjMain.getConfidentiality()%>"/>
<input type="hidden" name="dropContractId" value="<%=vObjMain.getDropContractId()%>"/>
<input type="hidden" name="groupCustomerId" value="<%=vObjMain.getGroupCustomerId()%>"/>
<input type="hidden" name="groupCustomerIdDesc" value="<%=vObjMain.getGroupCustomerIdDesc()%>"/>
<input type="hidden" name="country" value="<%=vObjMain.getCountry()%>"/>
<input type="hidden" name="leBook" value="<%=vObjMain.getLeBook()%>"/>
<input type="hidden" name="primaryId" value="<%=vObjMain.getPrimaryId()%>"/>
<input type="hidden" name="businessGroup" value="<%=vObjMain.getBusinessGroup()%>"/>
<input type="hidden" name="businessGroupDesc" value="<%=vObjMain.getBusinessGroupDesc()%>"/>
<input type="hidden" name="oucStatus" value="<%=vObjMain.getOucStatus()%>"/>
<input type="hidden" name="recordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="oucCodesQuery" /></div>
 </div>
	<div class="slidingDiv" style="display: block;">
	
		 <table class="display1" id="gridtableID" style="width:560px;table-layout: fixed; overflow: hidden;">
		 <colgroup>
	        <col width="30px">
	        <col width="150px">
	        <col width="280px">
	       <col width="100px">
   		 </colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectall('chkAll')"/></th>
				<th class="ui-state-default" nowrap><message:message code="visionOUC" /></th>
		        <th class="ui-state-default" nowrap><message:message code="oucShortDescription" /></th>
		        <th class="ui-state-default" nowrap><message:message code="indicator" /></th>
		      
                </tr>
            </thead>
	        <tbody>
	        
	        <%if ((intRecCount  == 2) && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (OucCodesVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				
				displayDetails('<%=vObjMain.getVisionOuc()%>',0,0);
			</script>	
			<%} else if (intRecCount > 1){
				for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
					
					/*if (intDisplaySize != 0){
						// If the total record is > display range, then remove the Last record from the array List
						if (Ctr == intDisplaySize){
							break;
						}
					}*/%>
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (OucCodesVb) arrListMain.get(Ctr);%>
		<td align="center" id="ch">
			<input onClick="fnEachselectall('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>" <%if (vObjMain.getRecordIndicator() == 0) {%> disabled="true" <%}%>>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getVisionOuc().length()>=20)?vObjMain.getVisionOuc():"")%>" href="javascript:displayDetails('<%=vObjMain.getVisionOuc()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getVisionOuc().length()>20)?vObjMain.getVisionOuc().substring(0, 20)+"..":vObjMain.getVisionOuc())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getOucShortDesc().length()>=35)?vObjMain.getOucShortDesc():"")%>" href="javascript:displayDetails('<%=vObjMain.getVisionOuc()%>', '<%=vObjMain.getOucShortDesc()%>','<%=Ctr %>n');"><%=((vObjMain.getOucShortDesc().length()>35)?vObjMain.getOucShortDesc().substring(0, 35)+"..":vObjMain.getOucShortDesc())%></a>
		</td>		
		<td id="t">
			<%if (vObjMain.getRecordIndicator() == 0){%>
			<a  id="aID" href="javascript:displayDetails('<%=vObjMain.getVisionOuc()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Approved</a>
			<%}else if (vObjMain.getRecordIndicator() == 2){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getVisionOuc()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Add Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (vObjMain.getRecordIndicator() == 1 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getVisionOuc()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Modify Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (vObjMain.getRecordIndicator() == 3 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getVisionOuc()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Delete Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}%>
			<input type="hidden" name="txtVisionOUC<%=Ctr%>" value="<%=vObjMain.getVisionOuc()%>">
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


<%if(intRecCount<21){
  //Ctr = Ctr+2;
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
  	<td id="ch">&nbsp;</td>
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
