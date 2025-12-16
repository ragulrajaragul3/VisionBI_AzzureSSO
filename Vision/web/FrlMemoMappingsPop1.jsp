<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.FrlMemoMappingsWb"%>
<%@page import="com.vision.vb.FrlMemoMappingsVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<script src="js/jquery-ui.js"></script>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	ArrayList queryResult  = null;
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
	FrlMemoMappingsVb vObjMain = null;
	ArrayList<NumSubTabVb> arrListFrlMemoType = null;
	ArrayList<NumSubTabVb> arrListJobGroup = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	
	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		vObjMain = (FrlMemoMappingsVb)arrListMain.get(0);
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
		vObjMain = (FrlMemoMappingsVb)arrListMain.get(0);		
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
  		act="builkFrlMemoMappingsApproval.html";
  	  else
  	   act="builkFrlMemoMappingsReject.html";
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
	top.opener.document.frmFrlMemoMappings.htxtshowpopup.value = "false";
}
function displayDetails(varFrlLine, varSeq, varBalType,varRecordInd,highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
  	document.frmFrlMemoMappings.txtFrlLine.disabled = false;
	document.frmFrlMemoMappings.txtFrlLine.value = varFrlLine;
	document.frmFrlMemoMappings.txtMappingSequence.disabled = false;
	document.frmFrlMemoMappings.txtMappingSequence.value = varSeq;
	document.frmFrlMemoMappings.lstBalType.disabled = false;
	document.frmFrlMemoMappings.lstBalType.value = varBalType;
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
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;
   	/* $('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>'); */
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFrlMemoMappings.html?'+queryString,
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
<input type="hidden" name="frlLine" value="<%=vObjMain.getFrlLine()%>"/>
<input type="hidden" name="frlLineDesc" value="<%=vObjMain.getFrlLineDesc()%>"/>
<input type="hidden" name="mappingSequence" value="<%=vObjMain.getMappingSequence()%>"/>
<input type="hidden" name="balType" value="<%=vObjMain.getBalType()%>"/>
<input type="hidden" name="frlLineStart" value="<%=vObjMain.getFrlLineStart()%>"/>
<input type="hidden" name="frlLineStartDesc" value="<%=vObjMain.getFrlLineStartDesc()%>"/>
<input type="hidden" name="frlLineEnd" value="<%=vObjMain.getFrlLineEnd()%>"/>
<input type="hidden" name="frlLineEndDesc" value="<%=vObjMain.getFrlLineEndDesc()%>"/>
<input type="hidden" name="sourceBalType" value="<%=vObjMain.getSourceBalType()%>"/>
<input type="hidden" name="officeAccountStart" value="<%=vObjMain.getOfficeAccountStart()%>"/>
<input type="hidden" name="officeAccountEnd" value="<%=vObjMain.getOfficeAccountEnd()%>"/>
<input type="hidden" name="officeAccountStartDesc" value="<%=vObjMain.getOfficeAccountStartDesc()%>"/>
<input type="hidden" name="officeAccountEndDesc" value="<%=vObjMain.getOfficeAccountEndDesc()%>"/>
<input type="hidden" name="mrlLine" value="<%=vObjMain.getMrlLine()%>"/>
<input type="hidden" name="mrlLineDesc" value="<%=vObjMain.getMrlLineDesc()%>"/>
<input type="hidden" name="productAttributeLevel" value="<%=vObjMain.getProductAttributeLevel()%>"/>
<input type="hidden" name="productAttributeLevelDesc"  value="<%=vObjMain.getProductAttributeLevelDesc()%>"/>
<input type="hidden" name="productAttribute" value="<%=vObjMain.getProductAttribute()%>"/>
<input type="hidden" name="country" value="<%=vObjMain.getCountry()%>"/>
<input type="hidden" name="leBook" value="<%=vObjMain.getLeBook()%>"/>
<input type="hidden" name="bsGl" value="<%=vObjMain.getBsGl()%>"/>
<input type="hidden" name="bsGlDesc" value="<%=vObjMain.getBsGlDesc()%>"/>
<input type="hidden" name="plGl" value="<%=vObjMain.getPlGl()%>"/>
<input type="hidden" name="plGlDesc" value="<%=vObjMain.getPlGlDesc()%>"/>
<input type="hidden" name="glEnrichId" value="<%=vObjMain.getGlEnrichId()%>"/>
<input type="hidden" name="glEnrichIdDesc" value="<%=vObjMain.getGlEnrichIdDesc()%>"/>
<input type="hidden" name="currencyOperand" value="<%=vObjMain.getCurrencyOperand()%>"/>
<input type="hidden" name="currency" value="<%=vObjMain.getCurrency()%>"/>
<input type="hidden" name="cbOrgCode" value="<%=vObjMain.getCbOrgCode()%>"/>
<input type="hidden" name="cbEconomicActCode" value="<%=vObjMain.getCbEconomicActCode()%>"/>
<input type="hidden" name="domicileOperand" value="<%=vObjMain.getDomicileOperand()%>"/>
<input type="hidden" name="cbDomicile" value="<%=vObjMain.getCbDomicile()%>"/>
<input type="hidden" name="nationalityOperand" value="<%=vObjMain.getNationalityOperand()%>"/>
<input type="hidden" name="cbNationality" value="<%=vObjMain.getCbNationality()%>"/>
<input type="hidden" name="residenceOperand" value="<%=vObjMain.getResidenceOperand()%>"/>
<input type="hidden" name="cbResidence" value="<%=vObjMain.getCbResidence()%>"/>
<input type="hidden" name="naicsCode" value="<%=vObjMain.getNaicsCode()%>"/>
<input type="hidden" name="daysRemainingMatStart"  value="<%=vObjMain.getDaysRemainingMatStart()%>"/>
<input type="hidden" name="daysRemainingMatEnd" value="<%=vObjMain.getDaysRemainingMatEnd()%>"/>
<input type="hidden" name="daysStartMatStart" value="<%=vObjMain.getDaysStartMatStart()%>"/>
<input type="hidden" name="daysStartMatEnd" value="<%=vObjMain.getDaysStartMatEnd()%>"/>
<input type="hidden" name="sourceId" value="<%=vObjMain.getSourceId()%>"/>
<input type="hidden" name="dealType" value="<%=vObjMain.getDealType()%>"/>
<input type="hidden" name="dealSubType" value="<%=vObjMain.getDealSubType()%>"/>
<input type="hidden" name="issueCategory" value="<%=vObjMain.getIssueCategory()%>"/>
<input type="hidden" name="issueType" value="<%=vObjMain.getIssueType()%>"/>
<input type="hidden" name="issuePortfolioType" value="<%=vObjMain.getIssuePortfolioType()%>"/>
<input type="hidden" name="quotedUnquoted" value="<%=vObjMain.getQuotedUnquoted()%>"/>
<input type="hidden" name="issueGovtNongov" value="<%=vObjMain.getIssueGovtNongov()%>"/>
<input type="hidden" name="issueMarketType" value="<%=vObjMain.getIssueMarketType()%>"/>
<input type="hidden" name="fixedFloatingInd" value="<%=vObjMain.getFixedFloatingInd()%>"/>
<input type="hidden" name="optionType" value="<%=vObjMain.getOptionType()%>"/>
<input type="hidden" name="putCallInd" value="<%=vObjMain.getPutCallInd()%>"/>
<input type="hidden" name="hedgeTradingInd" value="<%=vObjMain.getHedgeTradingInd()%>"/>
<input type="hidden" name="portfolioType" value="<%=vObjMain.getPortfolioType()%>"/>
<input type="hidden" name="financialAttribute1" value="<%=vObjMain.getFinancialAttribute1()%>"/>
<input type="hidden" name="financialAttribute2" value="<%=vObjMain.getFinancialAttribute2()%>"/>
<input type="hidden" name="financialAttribute3" value="<%=vObjMain.getFinancialAttribute3()%>"/>
<input type="hidden" name="contractAttribute1" value="<%=vObjMain.getContractAttribute1()%>"/>
<input type="hidden" name="contractAttribute2" value="<%=vObjMain.getContractAttribute2()%>"/>
<input type="hidden" name="contractAttribute3" value="<%=vObjMain.getContractAttribute3()%>"/>
<input type="hidden" name="frlMemoMapStatus" value="<%=vObjMain.getFrlMemoMapStatus()%>"/>
<input type="hidden" name="cbOrgCode1" value="<%=vObjMain.getCbOrgCode1()%>"/>
<input type="hidden" name="cbOrgCode2" value="<%=vObjMain.getCbOrgCode2()%>"/>
<input type="hidden" name="cbOrgCode3" value="<%=vObjMain.getCbOrgCode3()%>"/>          
<input type="hidden" name="recordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
<input type="hidden" name="cbglAccount" value="<%=vObjMain.getCbglAccount()%>"/>


<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize"  title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="frlMemoMappingsQuery" /></div>
 </div>
	<div class="slidingDiv" style="display: block;">
		 <table class="display1" id="gridtableID" style="width:560px;table-layout: fixed; overflow: hidden;">
		 <colgroup>
	        <col width="15px">
	        <col width="100px">
	       	<col width="80px">
	       	<col width="80px">
	       	<col width="120px">
	     </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectall('chkAll')"/></th>
				<th class="ui-state-default" nowrap><message:message code="frlLine" /></th>
				<th class="ui-state-default" nowrap><message:message code="sequence" /></th>
				<th class="ui-state-default" nowrap><message:message code="balType" /></th>
				<th class="ui-state-default" nowrap><message:message code="indicator" /></th>
		      
                </tr>
            </thead>
	        <tbody>
	        <%if ((intRecCount  == 2) && vObjMain.getCurrentPage() == 1){%>
			<%vObjMain = (FrlMemoMappingsVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				
				displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>',0,0);
			</script>	
			<%} else if (intRecCount > 1){
				for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
					
					/*if (intDisplaySize != 0){
						// If the total record is > display range, then remove the Last record from the array List
						if (Ctr == intDisplaySize){
							break;
						}
					}*/%>
<!-- 					All the Key to be Added Here -->
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (FrlMemoMappingsVb) arrListMain.get(Ctr);%>
		<td align="center" id="ch">
			<input onClick="fnEachselectall('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>" <%if (vObjMain.getRecordIndicator() == 0) {%> disabled="true" <%}%>>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getFrlLine().length()>=23)?vObjMain.getFrlLine():"")%>" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=((vObjMain.getFrlLine().length()>23)?vObjMain.getFrlLine().substring(0, 23)+"..":vObjMain.getFrlLine())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getMappingSequence().length()>=23)?vObjMain.getMappingSequence():"")%>" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=((vObjMain.getMappingSequence().length()>23)?vObjMain.getMappingSequence().substring(0, 23)+"..":vObjMain.getMappingSequence())%></a>
		</td>
		<td id="t">
		
		<%if (vObjMain.getBalType() == 1){%>
			<a  id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Eop</a>
			
			<%}else if (vObjMain.getBalType() == 2){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Average</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			
			<%}else if (vObjMain.getBalType() == 3 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">P&amp;L</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			
			<%}else if (vObjMain.getBalType() == 4 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Pool</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			
			<%}else if (vObjMain.getBalType() == 11 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">No of Transactions</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			
			<%}else if (vObjMain.getBalType() == 12 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Trans Volume</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			
			<%}else if (vObjMain.getBalType() == 15 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Account Count</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			
			<%}else if (vObjMain.getBalType() == 60 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Reserve Asset Charge [Offset Process]</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			
			<%}else if (vObjMain.getBalType() == 90 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Taxes</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			
			<%}%>	
			
			<%-- <a id="aID" title="<%=(vObjMain.getBalType())%>" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=(vObjMain.getBalType())%></a> --%>
		
		</td>
		<td id="t">
			<%if (vObjMain.getRecordIndicator() == 0){%>
			<a  id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Approved</a>
			<%}else if (vObjMain.getRecordIndicator() == 2){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Add Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (vObjMain.getRecordIndicator() == 1 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Modify Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (vObjMain.getRecordIndicator() == 3 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getBalType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Delete Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}%>
			<input type="hidden" name="txtFrlLine<%=Ctr%>" value="<%=vObjMain.getFrlLine()%>">
			<input type="hidden" name="txtMappingSequence<%=Ctr%>" value="<%=vObjMain.getMappingSequence()%>">
			<input type="hidden" name="lstBalType<%=Ctr%>" value="<%=vObjMain.getBalType()%>">
			<input type="hidden" name="htxtRecordIndicator<%=Ctr%>" value="<%=vObjMain.getRecordIndicator()%>">
			<input type="hidden" name="htxtmaker<%=Ctr%>" id="htxtmaker<%=Ctr%>" value="<%=vObjMain.getMaker()%>">		
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=5 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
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
