<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.FinDlyHeadersWb"%>
<%@page import="com.vision.vb.FinDlyHeadersVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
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
	FinDlyHeadersVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		vObjMain = (FinDlyHeadersVb)arrListMain.get(0);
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
		vObjMain = (FinDlyHeadersVb)arrListMain.get(0);		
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
function fnClose(){
	top.opener.document.frmFinDlyHeaders.htxtshowpopup.value = "false";
}
function displayDetails(varCurrency,varCountry, varLeBook, varYearMonth, varSequenceFd, highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
  
	document.frmFinDlyHeaders.txtSequenceFd.disabled = false;
	document.frmFinDlyHeaders.txtSequenceFd.value = varSequenceFd;
	document.frmFinDlyHeaders.txtYearMonth.disabled = false;
	document.frmFinDlyHeaders.txtYearMonth.value = varYearMonth;
	document.frmFinDlyHeaders.txtCountry.disabled = false;
	document.frmFinDlyHeaders.txtCountry.value = varCountry;
	document.frmFinDlyHeaders.txtLeBook.disabled = false;
	document.frmFinDlyHeaders.txtLeBook.value = varLeBook;
	document.frmFinDlyHeaders.txtCurrency.disabled = false;
	document.frmFinDlyHeaders.txtCurrency.value = varCurrency;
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
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;	 $('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinDlyHeaders.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
         		 showProgressBar();
      	 	  },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
     	 	  },success: function(output) {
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

<!-- Query Based on main page fields -->
<input type="hidden" name="country value="<%=vObjMain.getCountry()%>"/>
<input type="hidden" name="leBook value="<%=vObjMain.getLeBook()%>"/>
<input type="hidden" name="yearMonth value="<%=vObjMain.getYearMonth()%>"/>
<input type="hidden" name="sequenceFd value="<%=vObjMain.getSequenceFd()%>"/>
<input type="hidden" name="customerId value="<%=vObjMain.getCustomerId()%>"/>
<input type="hidden" name="glEnrichId value="<%=vObjMain.getGlEnrichId()%>"/>
<input type="hidden" name="contractId value="<%=vObjMain.getContractId()%>"/>
<input type="hidden" name="bsGl value="<%=vObjMain.getBsGl()%>"/>
<input type="hidden" name="bsGlDes value="<%=vObjMain.getBsGlDes()%>"/>
<input type="hidden" name="plGl value="<%=vObjMain.getPlGl()%>"/>
<input type="hidden" name="plGlDes value="<%=vObjMain.getPlGlDes()%>"/>
<input type="hidden" name="visionOuc value="<%=vObjMain.getVisionOuc()%>"/>
<input type="hidden" name="visionSbu value="<%=vObjMain.getVisionSbu()%>"/>
<input type="hidden" name="costCenter value="<%=vObjMain.getCostCenter()%>"/>
<input type="hidden" name="currency value="<%=vObjMain.getCurrency()%>"/>
<input type="hidden" name="misCurrency value="<%=vObjMain.getMisCurrency()%>"/>
<input type="hidden" name="accrualStatus value="<%=vObjMain.getAccrualStatus()%>"/>
<input type="hidden" name="creditLine value="<%=vObjMain.getCreditLine()%>"/>
<input type="hidden" name="poolCode value="<%=vObjMain.getPoolCode()%>"/>
<input type="hidden" name="sourceId value="<%=vObjMain.getSourceId()%>"/>
<input type="hidden" name="recordType value="<%=vObjMain.getRecordType()%>"/>
<input type="hidden" name="originalOuc value="<%=vObjMain.getOriginalOuc()%>"/>
<input type="hidden" name="financialAttribute1 value="<%=vObjMain.getFinancialAttribute1()%>"/>
<input type="hidden" name="financialAttribute2 value="<%=vObjMain.getFinancialAttribute2()%>"/>
<input type="hidden" name="financialAttribute3 value="<%=vObjMain.getFinancialAttribute3()%>"/>
<input type="hidden" name="accountOfficer value="<%=vObjMain.getAccountOfficer()%>"/>
<input type="hidden" name="accountOfficerName value="<%=vObjMain.getAccountOfficerName()%>"/>
<input type="hidden" name="officeAccount value="<%=vObjMain.getOfficeAccount()%>"/>
<input type="hidden" name="frlLineBs value="<%=vObjMain.getFrlLineBs()%>"/>
<input type="hidden" name="frlLineBsDesc value="<%=vObjMain.getFrlLineBsDesc()%>"/>
<input type="hidden" name="frlLinePl value="<%=vObjMain.getFrlLinePl()%>"/>
<input type="hidden" name="frlLinePlDesc value="<%=vObjMain.getFrlLinePlDesc()%>"/>
<input type="hidden" name="mrlLine value="<%=vObjMain.getMrlLine()%>"/>
<input type="hidden" name="mrlLineDesc value="<%=vObjMain.getMrlLineDesc()%>"/>
<input type="hidden" name="product value="<%=vObjMain.getProduct()%>"/>
<input type="hidden" name="productDesc value="<%=vObjMain.getProductDesc()%>"/>
<input type="hidden" name="glProduct value="<%=vObjMain.getGlProduct()%>"/>
<input type="hidden" name="glProductDesc value="<%=vObjMain.getGlProductDesc()%>"/>
<input type="hidden" name="oucOverride value="<%=vObjMain.getOucOverride()%>"/>
<input type="hidden" name="oucOverrideDesc value="<%=vObjMain.getOucOverrideDesc()%>"/>
<input type="hidden" name="oucProduct value="<%=vObjMain.getOucProduct()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<input type="hidden" name="oucProductDesc value="<%=vObjMain.getOucProductDesc()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="finDlyHeadersQuery" /></div>
 </div>
	<div class="slidingDiv" style="display: block;">
	
		 <table class="display1" id="gridtableID" style="width:560px;table-layout: fixed; overflow: hidden;">
		 <colgroup>
	        <col width="45px">
	        <col width="45px">
	        <col width="65px">
	       <col width="75px">
	       <col width="70px">
	       <col width="105px">
	       <col width="80px">
   		 </colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="country" /></th>
				<th class="ui-state-default" nowrap><message:message code="leBook" /></th>
				<th class="ui-state-default" nowrap><message:message code="yearMonth" /></th>
		        <th class="ui-state-default" nowrap><message:message code="sequenceFd" /></th>
		        <th class="ui-state-default" nowrap><message:message code="customerId" /></th>
		        <th class="ui-state-default" nowrap><message:message code="ContractId" /></th>
		        <th class="ui-state-default" nowrap><message:message code="visionOUC" /></th>
		      
                </tr>
            </thead>
	        <tbody>
	        
	        <%if ((intRecCount  == 2) && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (FinDlyHeadersVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				
				displayDetails('<%=vObjMain.getCurrency()%>','<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFd()%>',0);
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
				<%vObjMain = (FinDlyHeadersVb) arrListMain.get(Ctr);%>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getCountry().length()>=23)?vObjMain.getCountry():"")%>" href="javascript:displayDetails('<%=vObjMain.getCurrency()%>','<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFd()%>','<%=Ctr %>n');"><%=((vObjMain.getCountry().length()>23)?vObjMain.getCountry().substring(0, 23)+"..":vObjMain.getCountry())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getLeBook().length()>=23)?vObjMain.getLeBook():"")%>" href="javascript:displayDetails('<%=vObjMain.getCurrency()%>','<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFd()%>','<%=Ctr %>n');"><%=((vObjMain.getLeBook().length()>23)?vObjMain.getLeBook().substring(0, 23)+"..":vObjMain.getLeBook())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getYearMonth().length()>=23)?vObjMain.getYearMonth():"")%>" href="javascript:displayDetails('<%=vObjMain.getCurrency()%>','<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFd()%>','<%=Ctr %>n');"><%=((vObjMain.getYearMonth().length()>23)?vObjMain.getYearMonth().substring(0, 23)+"..":vObjMain.getYearMonth())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getSequenceFd().length()>=23)?vObjMain.getSequenceFd():"")%>" href="javascript:displayDetails('<%=vObjMain.getCurrency()%>','<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFd()%>','<%=Ctr %>n');"><%=((vObjMain.getSequenceFd().length()>23)?vObjMain.getSequenceFd().substring(0, 23)+"..":vObjMain.getSequenceFd())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getCustomerId().length()>=23)?vObjMain.getCustomerId():"")%>" href="javascript:displayDetails('<%=vObjMain.getCurrency()%>','<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFd()%>','<%=Ctr %>n');"><%=((vObjMain.getCustomerId().length()>23)?vObjMain.getCustomerId().substring(0, 23)+"..":vObjMain.getCustomerId())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getContractId().length()>=13)?vObjMain.getContractId():"")%>" href="javascript:displayDetails('<%=vObjMain.getCurrency()%>','<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFd()%>','<%=Ctr %>n');"><%=((vObjMain.getContractId().length()>16)?vObjMain.getContractId().substring(0, 16)+"..":vObjMain.getContractId())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getVisionOuc().length()>=23)?vObjMain.getVisionOuc():"")%>" href="javascript:displayDetails('<%=vObjMain.getCurrency()%>','<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFd()%>','<%=Ctr %>n');"><%=((vObjMain.getVisionOuc().length()>23)?vObjMain.getVisionOuc().substring(0, 23)+"..":vObjMain.getVisionOuc())%></a>
		</td>		
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=7 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>

<!-- For Grid -->
<%if(intRecCount<21){
  //Ctr = Ctr+2;
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
  	<td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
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
</div>
</FORM>
