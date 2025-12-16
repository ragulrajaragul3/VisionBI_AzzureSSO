<%@page import="com.vision.vb.ContractTreasuryVb"%>
<%@page import="org.apache.xmlbeans.impl.xb.xsdschema.Public"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.ContractsVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.ContractsWb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = new ArrayList();
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 50;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	ContractTreasuryVb vObjMain = null;
	ContractsVb vObjTemp = null;
	ArrayList<NumSubTabVb> appraiserStatusAC = null;
	HttpSession httpses = request.getSession();
	ArrayList<NumSubTabVb> categoryAC = null;
	ArrayList<NumSubTabVb> subCategoryAC = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	
	
	
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		vObjMain = (ContractTreasuryVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
	}
 	if(arrListMain==null){
 			
 	}else{
 		intRecCount = arrListMain.size();
 	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) + " of " + vObjMain.getTotalRows();
 %> 
<script>
$( "#dialog1" ).draggable({ handle: ".wowwindow-controlbar" });
(function($) {
    $.fn.drags = function(opt) {
        opt = $.extend({handle:"",cursor:"move"}, opt);
        if(opt.handle === "") {
            var $el = this;
        } else {
            var $el = this.find(opt.handle);
        }
        return $el.css('cursor', opt.cursor).on("mousedown", function(e) {
            if(opt.handle === "") {
                var $drag = $(this).addClass('draggable');
            } else {
                var $drag = $(this).addClass('active-handle').parent().addClass('draggable');
            }
            var z_idx = $drag.css('z-index'),
                drg_h = $drag.outerHeight(),
                drg_w = $drag.outerWidth(),
                pos_y = $drag.offset().top + drg_h - e.pageY,
                pos_x = $drag.offset().left + drg_w - e.pageX;
            $drag.css('z-index', 1002).parents().on("mousemove", function(e) {
                $('.draggable').offset({
                    top:e.pageY + pos_y - drg_h,
                    left:e.pageX + pos_x - drg_w
                }).on("mouseup", function() {
                  $(this).removeClass('draggable').css('z-index', z_idx);
                });
            });
            e.preventDefault(); // disable selection
        }).on("mouseup", function() {
            if(opt.handle === "") {
                $(this).removeClass('draggable');
            } else {
                $(this).removeClass('active-handle').parent().removeClass('draggable');
            }
        });
    }
})(jQuery);

function fnCloseReport(){
	document.getElementById('dialog1').style.display='none';
	$('#commonOverlay').remove();
}
function fnApprove(){
	var mydata = $("#frmContractTreasury").serialize();
	  var act = "approveAppraisalProcess.html";
	  
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            success: function(response, textStatus, xhr) {
	               $('#lightcontent').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}
function navPage(d){
	var index = parseInt(document.getElementById("txtCurrentPage").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
	
}
function refreshDataProvider(start){
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	document.getElementById('dialog1').style.display='block';
	document.getElementById('dialog1').style.display='block';

	var contractSequenceNumber = ''; 	
		contractSequenceNumber=document.getElementById('txtContractSequenceNo').value;
	  if(ajx_req1){
	    	ajx_req1.abort();
	   	}
	var queryString = '';   	
   	document.getElementById("txtInternalStatus").value = start;
  	queryString = $("#frm_winpopup").serialize();
  	queryString=queryString+'&contractSequenceNumber='+ contractSequenceNumber;
  	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;	 
   	$('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'contractTreasury.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 async:false,
		 	  success: function(output) {					 	  
			 	 if(output!="" && output!="0"){
				 	$('#dialog1').html(output);
				 	sessionStorage.setItem("popup",output);
			      }else{
			 		$('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}

</script>


<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>

<div class="wowwindow-controlbar" draggable="false">
	<div class="close" style="cursor:pointer;margin-top:5px;" draggable="false" onClick="fnCloseReport();"></div>
	<div class="wowwindow-title"><message:message code="contractTreasury" /></div>
</div> 
	<FORM NAME="frmContractTreasury" METHOD="POST" id="frmContractTreasury">
	<div class="slidingDivdialog1" style="display: block;width: 100%;"> 
	<form action="post">
		<table border="0" id="tableID" width="35%" cellpadding="0"
			cellspacing="1">
			<tbody>
				<tr>
				<td nowrap><message:message code="contractSequenceNo" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 180px;text-transform: uppercase;background-color: 	#D9D9DC;text-align: right" autocomplete="off" size="25" 
			value="<%=vObjMain.getContractSequenceNumber()%>" id="txtContractSequenceNumber" readonly="readonly" name="contractSequenceNumber" class=" x-form-text x-form-field">
			
		</td>
				
				</tr>
				
			</tbody>
		</table>
	</form>
	<!-- <div id="kpiRating" class="x-hide-display"> -->
	<br><div id="" style="width: 100%;height: 395px; overflow-x: visible; overflow-y: hidden;margin-top:-22px"></br>
		 <table class="display" id="gridtableID" style="width:150%;table-layout: fixed; overflow: hidden;">
            <thead>
                <tr>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="issueId"/>&nbsp;<span style="color:red;">*</span></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="dealSequenceNo"/>&nbsp;<span style="color:red;">*</span></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="qtyTraded" /></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="buySellInd" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="price" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="yield" /></th>
		       	<th style="width:10%" class="ui-state-default" nowrap><message:message code="issueDate" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="dealDate" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="valueDate" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="maturityDate" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="settlementDate" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="settlementValue" /></th>
		       	<th style="width:10%" class="ui-state-default" nowrap><message:message code="dealState" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="tradeCcy" /></th>
                </tr>
            </thead>
	        <tbody>
	      <%if (intRecCount > 0){
				for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (ContractTreasuryVb) arrListMain.get(Ctr);%>
		
		<td id="t">
			<a id="aID"><%=vObjMain.getIssueId()%></a>
		</td>
		
		<td id="t">
			<a id="aID"><%=vObjMain.getDealSequenceNumber()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getQtyTraded()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getBuySellInd()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getPrice()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getYield()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getIssueDate()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getDealDate()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getValueDate()%></a>
		</td>
		<td id="t">
			<a id="aID"></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getSettlementDate()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getSettlementValue()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getDealState()%></a>
		</td>
		<td id="t">
			<a id="aID"></a>
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr class="row1" class="row2" style="height: 22px !important">
			<td width="100%" colspan=14 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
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
	</div>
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
</div>
<div style="background-color: #D4EEF9 !important">
<table id="btnOnlyClose" border="0" width="200" align="center">
  <tr>
    <td></td>
    <td id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 35px" class="button reject" title="<message:message code="close" />" onclick="fnCloseReport()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
</div>
<!-- </div> -->
</FORM>

<div id="Popupdiv1">
</div>
