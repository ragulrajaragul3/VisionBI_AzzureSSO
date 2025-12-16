<%@page import="org.apache.xmlbeans.impl.xb.xsdschema.Public"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.FinDlyEnrichmentsVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.FinDlyEnrichmentsWb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	NumSubTabVb vObjNumTab   = null;
  	String strSeverity = "";
  	String actionType="QueryResults";
  	ArrayList<NumSubTabVb> statusAC = null;
  	int pageSize =1;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 1;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	FinDlyEnrichmentsVb finDlyEnrichmentsVb = null;
	FinDlyEnrichmentsVb vObjTemp = null;
	ArrayList<NumSubTabVb> status = null;
	HttpSession httpses = request.getSession();
	ExceptionCode exceptionCode = null;
	int index = 0;
	FinDlyEnrichmentsVb  vObjAdj= new FinDlyEnrichmentsVb();
    if("Clear".equalsIgnoreCase(actionType)){
		 finDlyEnrichmentsVb = new FinDlyEnrichmentsVb();
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(5);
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
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain.size()>0){
			//arrListMain.remove(0);
			intRecCount = arrListMain.size();
			vObjAdj=(FinDlyEnrichmentsVb)arrListMain.get(index);
		}
		 finDlyEnrichmentsVb = (FinDlyEnrichmentsVb)exceptionCode.getOtherInfo();
		 actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		 finDlyEnrichmentsVb = (FinDlyEnrichmentsVb)exceptionCode.getOtherInfo();
	}
 	intMaker = visionUsersVb.getVisionId();
 	int index1 = ( finDlyEnrichmentsVb.getInternalStatus()== 0 ? 1:  finDlyEnrichmentsVb.getInternalStatus());
 	String displayMessage = (((index1-1) * pageSize) +1)   + " to " + ((index1 * pageSize) > intRecCount ? intRecCount : (index1 * pageSize)) + " of " + intRecCount;
 %>

<script src="js/jquery-ui.js"></script>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>


$(function(){ // DOM READY shorthand

	$('#show_hide').click(function( e ){
        e.preventDefault();
       	/* if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        } */
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#dialog1').removeAttr('style');
        $('#dialog1').css('display','block');
        $('#dialog1').css('cursor','move');
        $('#dialog1').css('z-index','1002');
        var w=$('#center').parent().width();
		var aw=(w-586)/2;
		$('.white_overlaycontent').css('left',aw);
		$('.white_overlaycontent').css('right',aw);
    });
});

$( "#dialog1" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
/* $( "#dialog1" ).draggable({ handle: ".wowwindow-controlbar" }); */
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
        
    });
});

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
$('#lightcontent').drags();

function navPagePop(d){
	var index1 = parseInt(document.getElementById("txtInternalStatus").value);
	if(index1 == 0)
		index1 = index1 + 1;
	index1 +=d;
	refreshDataProvider1(index1);	
}
function refreshDataProvider1(start){
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	
	   if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   	var queryString = '';
	   	document.getElementById("txtInternalStatus").value = start;  
	   	queryString = $("#frmFinDlyEnrichmentPosting").serialize();
    	document.getElementById('dialog1').style.display='block';
    	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finDlyEnrichmentPosting.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
					showProgressBar();
			  }, complete: function (){
		          	hideProgressBar();
			  },
		 	  success: function(output) {
			 	 if(output!=""){
			 		  $('#dialog1').html(output);
			      }else{
			    	  $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}

function fnClose(){
	document.getElementById('frmFinDlyEnrichmentPosting').style.display='none';
 	document.getElementById('frmFinDlyEnrichmentPosting').style.display='none';
	fnSubmitForm("closeFinDlyEnrichments.html","frmFinDlyEnrichments");
	/* document.frmFinDlyEnrichmentPosting.action="closeFinDlyEnrichments.html";
	document.frmFinDlyEnrichmentPosting.method="POST";
	document.frmFinDlyEnrichmentPosting.submit(); */
	
}

</script>
<style type="text/css"> 
.centerheading {
   background-color:#CCC; 
   text-align: center ;
} 
.centerheading1 {
   background-color:#CCC; 
    
}    
#tdID1 {
    padding-top: 10px;
    padding-right:60px;
}
#tdID2 {
    padding-top: 10px;
    padding-left:30px;
}
</style>
<div class="wowwindow-controlbar" >
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="lightDialogclose();"></div>
	<div class="wowwindow-title"><message:message code="findlyenrichments" /></div>
 </div>
 <div  style="height: 690px;" >
<FORM NAME="frmFinDlyEnrichmentPosting" METHOD="POST" id="frmFinDlyEnrichmentPosting">
<!-- Pagination Perpose -->
<input type="hidden" name="postcurrentPage" id="txtCurrentPage" value="<%=finDlyEnrichmentsVb.getCurrentPage()%>"/>
<input type="hidden" name="MainPageTotalRows" id="txtTotalRows" value="<%=finDlyEnrichmentsVb.getPostingCount()%>"/>
<input type="hidden" name="postinternalStatus" id="txtInternalStatus" value="<%=finDlyEnrichmentsVb.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<!-- Query Based on main page fields -->
<input type="hidden" name="runStatus" value="<%=finDlyEnrichmentsVb.getRunStatus()%>"/>
<input type="hidden" name="country" value="<%=finDlyEnrichmentsVb.getCountry()%>"/>
<input type="hidden" name="leBook" value="<%=finDlyEnrichmentsVb.getLeBook()%>"/>
<input type="hidden" name="startDate" value="<%=finDlyEnrichmentsVb.getStartDate()%>"/>
<input type="hidden" name="endDate" value="<%=finDlyEnrichmentsVb.getEndDate() %>"/>

 <table border="0" id="tableID"  cellpadding="0" cellspacing="1" width="100%" style="padding:0 10px !important; height:200px !important;">
     <tbody>
		  <tr>
			  <td nowrap id="tdID"><message:message code="status"/>&nbsp;</td>
			  <td id="tdID"> 
				 <select  class='chosen-select' name="fdeStatus" id="lstAdjStatus"  style="width:187px;" disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < statusAC.size(); Ctr++){
						 vObjNumTab = (NumSubTabVb) statusAC.get(Ctr);
					    if ((vObjAdj.getFdeStatus())== vObjNumTab.getNumSubTab()){%>
							<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					    <%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					    <%}}%>
				  </select>
			   </td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="country"/><span style="color:red;"> *</span></td>
				<td nowrap id="tdID">
					<input style="width: 180px;" class="x-form-text x-form-field"   type="text" id="txtCountry1" readonly='readonly' value="<%=finDlyEnrichmentsVb.getCountry()%>"/>
				</td>
				<td nowrap id="tdID"><message:message code="leBook"/><span style="color:red;"> *</span></td>
				<td id="tdID">
					<input style="width: 180px;" class="x-form-text x-form-field"   type="text" id="txtLeBook1" readonly='readonly' value="<%=finDlyEnrichmentsVb.getLeBook()%>"/></td>
		 		<td nowrap id="tdID"><message:message code="solId"/>&nbsp;</td>
				<td nowrap id="tdID">
					<input class="x-form-text x-form-field" style="width: 180px;"  type="text" id="txtSolId1" name="solId" readonly='readonly'value="<%=finDlyEnrichmentsVb.getSolId()%>"/>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="officeAccount"/>&nbsp;</td>
				<td nowrap id="tdID">
				   <input class="x-form-text x-form-field" style="width: 180px;"   type="text" id="txtOfficeAccount1" readonly='readonly'name="officeAccount" value="<%=finDlyEnrichmentsVb.getOfficeAccount()%>"/>
				</td>
				<td nowrap id="tdID"><message:message code="visionGl"/>&nbsp;</td>
				<td nowrap id="tdID">
					<input class="x-form-text x-form-field"  style="width: 180px;" type="text" name="visionGl" readonly='readonly' value="<%=finDlyEnrichmentsVb.getVisionGl()%>"/>
				</td>
			</tr>	
			<tr>
			    <td nowrap id="tdID"><message:message code="tranId"/>&nbsp;</td>
				<td nowrap id="tdID">
					<input class="x-form-text x-form-field"  style="width: 180px;" type="text" name="tranId" readonly='readonly' value="<%=finDlyEnrichmentsVb.getTranId()%>"/></td>
				<td nowrap id="tdID"><message:message code="partTranSrlNum"/>&nbsp;</td>
				<td nowrap id="tdID">
					<input class="x-form-text x-form-field" style="width: 180px;"  type="text" name="partTranSrlNum" readonly='readonly' value="<%=finDlyEnrichmentsVb.getPartTranSrlNum()%>"/></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="product"/>&nbsp;</td>
				<td nowrap id="tdID"> 
					<input class="x-form-text x-form-field"  style="width: 180px;" type="text" name="product" readonly='readonly' value="<%=finDlyEnrichmentsVb.getProduct()%>"/></td>
				<td nowrap id="tdID"><message:message code="tranDate"/>&nbsp;</td>
				<td nowrap id="tdID">
					<input  class="x-form-text x-form-field" style="width: 180px;"  type="text" name="tranDate" readonly='readonly' value="<%=finDlyEnrichmentsVb.getTranDate()%>"/></td>
				<td nowrap id="tdID"><message:message code="valueDate"/>&nbsp;</td>
				<td nowrap id="tdID"> 
					<input class="x-form-text x-form-field"  style="width: 180px;" type="text" name="valueDate" readonly='readonly' value="<%=finDlyEnrichmentsVb.getValueDate()%>"/></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="tranccy"/>&nbsp;</td>
				<td nowrap id="tdID">
					<input class="x-form-text x-form-field"  style="width: 180px;" type="text" name="tranCcy" readonly='readonly' value="<%=finDlyEnrichmentsVb.getTranCcy()%>"/></td>
				<td nowrap id="tdID"><message:message code="trantype"/>&nbsp;</td>
				<td nowrap id="tdID"> 
					<input class="x-form-text x-form-field"  style="width: 180px;" type="text" name="tranType" readonly='readonly' value="<%=finDlyEnrichmentsVb.getTranType()%>"/></td>
				<td nowrap id="tdID"><message:message code="tranAmt"/>&nbsp;</td>
				<td nowrap id="tdID"> 
					<input class="x-form-text x-form-field"  style="width: 180px;text-align:right;" type="text"  id="adjtxttranAmt" readonly='readonly' name="tranAmt"  value="<%=finDlyEnrichmentsVb.getTranAmt()%>"/> </td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="misCurrency"/>&nbsp;</td>
				<td nowrap id="tdID"> 
					<input  class="x-form-text x-form-field" style="width: 180px;" type="text" name="misCurrency" readonly='readonly' value="<%=finDlyEnrichmentsVb.getMisCurrency()%>"/></td>
			</tr>
		    <tr>
		       <td colspan="6" id="tdID"><hr id="hrcol"></td>
	        </tr>	
	 </table>
	 <table border="0"   cellpadding="0" cellspacing="1" width=25% class="pagination" >
   	 <%if(intRecCount>1){%>
    	   <tr class="row1" id="displayadj">
    	 	 <%if(index1 > 1){%>
	    		<td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" >
	    		  <img id = "imgprevious" onclick="navPagePop(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
	    		</td>
	    	 <%}else{%>
	    		<td  class="rgt" style="visibility:visible;width: 10%;" >
	    		  <img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
	    		</td>
	    	 <%}%>
	   	         <td width="20%" nowrap style="visibility: visible;color:#000;font-weight:bold;" >
	    	       <%=displayMessage%>
	   	 	    </td>
   	         <%if ((index1 * pageSize) < intRecCount){%>
	    		<td  class="left" style="visibility:visible; cursor: pointer;" >
	    		     <img id = "imgprevious" onclick="navPagePop(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
	    		</td>
    	     <%}else{%>
    		    <td  class="left" style="visibility:visible;" >
    		        <img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		    </td>
             <%}%>
             <%}if (intRecCount > intDisplaySize)%>
          </tr>
     </table>
     <table id="tableID" border="0"   cellpadding="0" cellspacing="1" width="750px" style="padding:0 10px !important;height:150px !important;">
		   <%for(Ctr=0; Ctr < intDisplaySize; Ctr++){
				int x=(((index1-1) * pageSize));
				vObjAdj = (FinDlyEnrichmentsVb) arrListMain.get(x);
			%>
		   <tr>
				<td nowrap id="tdID"><message:message code="enrichmentseq"/>&nbsp;</td>
				<td id="tdID"><input class="x-form-text x-form-field" type="text" name="enrichSeq" readonly='readonly' value="<%=vObjAdj.getEnrichSeq()%>"/>
				</td>
			    <td nowrap id="tdID" ><message:message code="sequencefd"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input  class="x-form-text x-form-field" type="text" readonly='readonly' name="sequenceFd" value="<%=finDlyEnrichmentsVb.getSequenceFd()%>"/></td>
				<td id="tdID">
			    </td>
		   </tr>
		   <tr>
			 	<td ></td>
			 	<td id="tdID"><div style="background-color:#CCC;width:98%;text-align:center !important;padding-top: 6px; padding-bottom: 3px;height: 15px;"><message:message code="adjustments"/></div></td>
			 	<td id="tdID"><div style="background-color:#CCC;width:99%;text-align:center !important;padding-top: 6px; padding-bottom: 3px;height: 15px;"><message:message code="original"/></div></td>
			</tr>
	       
		    <tr>
		        <td nowrap id="tdID"><message:message code="ContractId"/>&nbsp;</td>
				<td id="tdID1">
					<input class="x-form-text x-form-field"  type="text" id="txtadjcontractId" name="contractId" style="width:330px;" readonly='readonly' value="<%=vObjAdj.getContractId()%>"/>
			    </td> 
			    <td id="tdID2">
			    	<input  class="x-form-text x-form-field" type="text" id="txtorgcontractId" name="contractId1" style="width:330px;" readonly='readonly'value="<%=finDlyEnrichmentsVb.getContractId()%>"/>
			    </td> 
		    </tr>
		    <tr>
		        <td nowrap id="tdID"><message:message code="customerId"/>&nbsp;</td>
				<td id="tdID">
				 	<input  class="x-form-text x-form-field" type="text" id="txtadjcustomerId" name="customerId" style="width:330px;" readonly='readonly'value="<%=vObjAdj.getCustomerId()%>"/>
			    </td> 
			    <td id="tdID2">
			     	<input type="text"  class="x-form-text x-form-field" id="txtorgcustomerId" name="customerId1" style="width:330px;" readonly='readonly' value="<%=finDlyEnrichmentsVb.getCustomerId()%>"/>
			    </td> 
		    </tr>
		    <tr>
		        <td nowrap id="tdID"><message:message code="visionOUC"/>&nbsp;</td>
				<td id="tdID"><input  class="x-form-text x-form-field" type="text" name="visionOuc" readonly='readonly' style="width:330px;" value="<%=vObjAdj.getVisionOuc()!=null?vObjAdj.getVisionOuc():""%>"/>
			    </td> 
			</tr>
			<tr>
		        <td nowrap id="tdID"><message:message code="costCenter"/>&nbsp;</td>
				<td id="tdID"><input  class="x-form-text x-form-field" type="text" name="costCenter" readonly='readonly' style="width:330px;" value="<%=vObjAdj.getCostCenter()%>"/>
			    </td> 
			</tr>
			<tr>
			     <td nowrap id="tdID"><message:message code="schmType"/>&nbsp;</td>
		         <td  width="20%" id="tdID" ><b>
		         <input    class="x-form-text x-form-field centerheading1" type="text" name="schmType"  readonly='readonly' style="width:330px;" value="<%=vObjAdj.getSchmType()!=null?vObjAdj.getSchmType():""%>"/>
		         </b></td>
			</tr>
		    <tr>
		        <td nowrap id="tdID"><message:message code="tranAmt"/>&nbsp;</td>
				<td id="tdID"><input  class="x-form-text x-form-field" type="text" id="adjtxttranAmt" readonly='readonly' style="width:330px; text-align:right" name="tranAmt2" value="<%=vObjAdj.getTranAmt()%>"/>
			    </td> 
			    <td id="tdID2"><input  class="x-form-text x-form-field" type="text" id="orgtxttranAmt"  readonly='readonly' style="width:330px; text-align:right" name="tranAmt2" value="<%=finDlyEnrichmentsVb.getTranAmt()%>"/>
			    </td> 
		    </tr>
		    <tr>
		        <td nowrap id="tdID"><message:message code="tranParticular"/>&nbsp;</td>
				<td id="tdID"><input  class="x-form-text x-form-field" type="text" readonly='readonly' style="width:330px;" name="tranParticular" value="<%=vObjAdj.getTranParticular()%>"/>
			    </td> 
			    <td id="tdID2"><input  class="x-form-text x-form-field" type="text"  readonly='readonly' style="width:330px;" name="tranParticular1" value="<%=finDlyEnrichmentsVb.getTranParticular()%>"/>
			    </td> 
		    </tr>
	 </tbody>
	         <%}%>
 </table>


<table border="0"   cellpadding="0" cellspacing="1" width=25% class="pagination" style="padding-bottom:10px; padding-top:10px;">
	<%if(intRecCount>1){%>
    	 	 <tr class="row1" id="displayadj">
    	 	 <%if(index1 > 1){%>
	    		<td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%; " >
	    		<img id = "imgprevious" onclick="navPagePop(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
	    		</td>
	    	 <%}else{%>
	    		<td  class="rgt" style="visibility:visible;width: 10%;" >
	    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
	    		</td>
	    	 <%}%>
	   	        <td width="20%" nowrap style="visibility: visible;color:#000;font-weight:bold;" >
	    	       <%=displayMessage%>
	   	 	    </td>
   	         <%if ((index1 * pageSize) < intRecCount){%>
	    		<td  class="left" style="visibility:visible; cursor: pointer;" >
	    		   <img id = "imgprevious" onclick="navPagePop(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
	    		</td>
    	     <%}else{%>
    		     <td  class="left" style="visibility:visible;" >
    		       <img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		     </td>
             <%}%>
             </tr>
      <%}%>
   </table>
    </FORM>
   <div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner" >
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjAdj.getMaker() != 0){%> <%=vObjAdj.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=vObjAdj.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjAdj.getMaker() != 0){%> <%=vObjAdj.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=vObjAdj.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=vObjAdj.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=vObjAdj.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (vObjAdj.getVerifier() != 0){%> <%=vObjAdj.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=vObjAdj.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (vObjAdj.getVerifier() != 0){%> <%=vObjAdj.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=vObjAdj.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=vObjAdj.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=vObjAdj.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>
</div>
</div>
<script type="text/javascript">
    var config = {
      '.chosen-select'           : {},
      '.chosen-select-deselect'  : {allow_single_deselect:true},
      '.chosen-select-no-single' : {disable_search_threshold:10},
      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
      '.chosen-select-width'     : {width:"95%"}
    }
    for (var selector in config) {
      $(selector).chosen(config[selector]);
    }
</script>