<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.FinAdjDetailsVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.FinAdjHeadersWb"%>
<%@page import="com.vision.vb.FinAdjHeadersVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.FinAdjPostingsVb"%>
<%@page import="com.vision.vb.FinMthMappingsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.CommonVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
	String actionType = "Clear";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	long totalRows = 0;
  	int index = 0;
  	String displayMessage = "";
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
	FinAdjHeadersVb finAdjHeadersVb = null;
	FinAdjPostingsVb finAdjPostingsVb = null;
	FinAdjPostingsVb vObjMain = new FinAdjPostingsVb();
	FinAdjPostingsVb vObjAdj = new FinAdjPostingsVb();
	FinMthMappingsVb finMthMappingsVb = new FinMthMappingsVb();
	ArrayList<FinAdjDetailsVb> finAdjDetailsAC = new ArrayList(); 
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList days= null;
	ArrayList postingList = new ArrayList();
	ArrayList finAdjHeadersStatus= null;
	ArrayList finAdjSource= null;
	ArrayList finAdjReason = null;
	ArrayList finAdjDatatype= null;
	String offsetrecordType = "";
	ArrayList visionSbuArrayC= null;
	ArrayList<AlphaSubTabVb> visionSbuArrayC1= null;
	ArrayList accrualStatusArrayC= null;
	ArrayList sourceIdArrayC= null;
	ArrayList recordTypeArrayC= null;
	String offsetRecordType = null;
	HttpSession httpses = request.getSession();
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
		actionType = exceptionCode.getActionType();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));
		}
		finAdjPostingsVb = (FinAdjPostingsVb)exceptionCode.getOtherInfo();
		vObjAdj = (FinAdjPostingsVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain!=null){
			intRecCount =arrListMain.size();
		} 
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			finAdjSource = (ArrayList) list.get(1);
			finAdjReason = (ArrayList) list.get(2);
			finAdjDatatype = (ArrayList) list.get(3);
			visionSbuArrayC = (ArrayList) list.get(5);
			visionSbuArrayC1 = (ArrayList) list.get(5);
			accrualStatusArrayC = (ArrayList) list.get(6);
			sourceIdArrayC = (ArrayList) list.get(7);
			recordTypeArrayC = (ArrayList) list.get(8);
		}		
	}
	if(request.getAttribute("pageLoadValuesRetrve") != null){
		List list = (ArrayList)request.getAttribute("pageLoadValuesRetrve");
		if (list != null && list.size()>0){
			List offsetrecordType1 = (ArrayList) list.get(0);
			offsetrecordType = (String)offsetrecordType1.get(0);
			finAdjPostingsVb = (FinAdjPostingsVb)list.get(1);
		}
		
	}
	if(finAdjPostingsVb!=null){
		totalRows = finAdjPostingsVb.getTotalRows();
		index = (finAdjPostingsVb.getInternalStatus()==0 ? 1: finAdjPostingsVb.getInternalStatus());
 		displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > finAdjPostingsVb.getTotalRows() ? finAdjPostingsVb.getTotalRows() : (index * pageSize)) + " of " + finAdjPostingsVb.getTotalRows();
	}
 	intMaker = visionUsersVb.getVisionId();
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
        
    });
});
$( "#dialog1Pop" ).draggable({ handle: ".wowwindow-controlbar" });

function fnAppValidToSubmit(){
	var intCount =document.frmFinAdjPostingsRetrive.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmFinAdjPostingsRetrive.elements[intLoop].checked == true &&
			document.frmFinAdjPostingsRetrive.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function displayDetailsRet(varCountry,varLeBook,varSequenceFM,varSequenceFA,highid){
	showProgressBar();
	var queryString='';
	queryString=queryString+'country='+varCountry;
	queryString=queryString+'&leBook='+varLeBook;
	queryString=queryString+'&sequenceFmTmp='+varSequenceFM;
	queryString=queryString+'&sequenceFATmp='+varSequenceFA;
	$('#currentSeqFA').val(varSequenceFA);
	$('#currentSeqFM').val(varSequenceFM);
	queryString= $("form#frmFinAdjPostingsRetrive").serialize();
	 if(ajx_req1){
 	  	ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'selectedFmRetrieve.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
 		 		document.getElementById('dialog1Pop').style.display='none';
		        showProgressBar();
	 	 	 },complete: function (){
		          	hideProgressBar();
 				 	$('#dialog2 > #commonOverlay').remove();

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
	 	 	 },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#dialog2').html(output);
 				 	 hideProgressBar();
 			      }else{
 			 		 $('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}
function fnClearRetrieve(){
		var queryString='';
		queryString=queryString+'yearMonth='+document.getElementById('txtYearMonth').value;
		queryString=queryString+'&country='+document.getElementById('txtCountry').value;
		queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
		queryString=queryString+'&adjSource='+document.getElementById('lstAdjSource').value;
		queryString=queryString+'&adjReference='+document.getElementById('txtAdjReference').value;
		queryString=queryString+'&adjId='+document.getElementById('txtAdjId').value;
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		document.getElementById('dialog1Pop').style.display='block';
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finAdjPostingsRetrieve.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
	    		 showProgressBar();
	 	 	 }, complete: function (){
	          	hideProgressBar();
	        	var innerHeight=$('#innerDiv').height();
	    		var innerTabHeight=$('#frmFinAdjPostingsRetrive > #tableID').height()+105;
	    		var actulH =innerHeight-innerTabHeight+"px";
	    		if( (actulH=="0px") || (innerHeight<=innerTabHeight) || (actulH<="80px")){
	    			actulH="auto";
	    		}
	    		buildScheduleDetailsDataT= $('#frmFinAdjPostingsRetrive > #gridtableID').dataTable( {
					"scrollY":""+actulH+"",
		   			"paging": false,
		    		"searching": false,
		    		"info": false,
		    		"ordering": false,
		    		"destroy": false,
		    		"bAutoWidth": false,
		    		"sScrollX": "170%",
		    	    "sScrollXInner": "195%",
		            "columns": [
		                  { width: "2%" },
	                      { width: "6%" },
	                      { width: "6%" },
	                      { width: "8%" },
	                      { width: "8%" },
	                      { width: "8%" },
	                      { width: "4%" },
	                      { width: "4%" },
	                      { width: "4%" },
	                      { width: "6%" },
	                      { width: "8%" },
	                      { width: "8%" },
	                      { width: "8%" },
	                      { width: "8%" },
	                      { width: "8%" },
	                      { width: "15%" }
	                  ]
	    	     });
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
    		 	buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
 				var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	        	document.getElementById('dialog1Pop').style.display='block';
		  	},
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
			 		  $('#dialog1Pop').html(output);
			      }else{
			 		  $('#dialog1Pop').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
		 	  }
		});
}
function fnQueryRetrive(){
	showProgressBar();
	document.getElementById('dialog1Pop').style.display='block';
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	  var mydata = $("form#frmFinAdjPostingsRetrive").serialize();
	  var act;
	  act="queryPostingRetrive.html";
  	  $('.dialog1Pop').html('<img class="ajax-loader" src="images/loading.png"/>');
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            complete: function (){
		    		var innerHeight=$('#innerDiv').height();
		    		var innerTabHeight=$('#frmFinAdjPostingsRetrive > #tableID').height()+105;
		    		var actulH =innerHeight-innerTabHeight+"px";
		    		if( (actulH=="0px") || (innerHeight<=innerTabHeight) || (actulH<="80px")){
		    			actulH="auto";
		    		}
		    		buildScheduleDetailsDataT= $('#frmFinAdjPostingsRetrive > #gridtableID').dataTable( {
						"scrollY":""+actulH+"",
			   			"paging": false,
			    		"searching": false,
			    		"info": false,
			    		"ordering": false,
			    		"destroy": false,
			    		"bAutoWidth": false,
			    		"sScrollX": "170%",
			    	    "sScrollXInner": "195%",
			            "columns": [
			                  { width: "2%" },
		                      { width: "6%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "4%" },
		                      { width: "4%" },
		                      { width: "4%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "15%" }
		                  ]
		    	     });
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
	    		 	buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
	 				var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
			  },
	            success: function(response, textStatus, xhr) {
	               $('#dialog1Pop').html(response);
	               hideProgressBar();
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#dialog1Pop').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}
function fnCloseRetrieve(){
	document.getElementById('dialog1Pop').style.display='none';
	$('#dialog2 > #commonOverlay').remove();
	var len=$('body > #commonOverlay').length;
	if(len > 0){
	}else{
    	$('body').append('<div id="commonOverlay"></div>');
	} 
}
function navPageRetrieve(d){
	var index = parseInt(document.getElementById('txtCurrentPageRet').value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
function fnBlockRet(){
	var len=$('#dialog1Pop > #commonOverlay').length;
	if(len > 0){
	}else{
    	$('#dialog1Pop').append('<div id="commonOverlay"></div>');
	}
	if ($('body > #commonOverlayBody')) {
		$('body > #commonOverlayBody').remove();
	}
	$('body').append('<div id="commonOverlayBody"></div>');
}

function refreshDataProvider(start){
	document.getElementById("txtCurrentPageRet").value = start;
	document.getElementById("txtInternalStatusRet").value = start;
		if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	  var mydata = $("form#frmFinAdjPostingsRetrive").serialize();
	  var act;
	  act="queryPostingRetrive.html";
  	  $('.dialog1Pop').html('<img class="ajax-loader" src="images/loading.png"/>');
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            complete: function (){
		    		var innerHeight=$('#innerDiv').height();
		    		var innerTabHeight=$('#frmFinAdjPostingsRetrive > #tableID').height()+105;
		    		var actulH =innerHeight-innerTabHeight+"px";
		    		if( (actulH=="0px") || (innerHeight<=innerTabHeight) || (actulH<="80px")){
		    			actulH="auto";
		    		}
		    		buildScheduleDetailsDataT= $('#frmFinAdjPostingsRetrive > #gridtableID').dataTable( {
						"scrollY":""+actulH+"",
			   			"paging": false,
			    		"searching": false,
			    		"info": false,
			    		"ordering": false,
			    		"destroy": false,
			    		"bAutoWidth": false,
			    		"sScrollX": "170%",
			    	    "sScrollXInner": "195%",
			            "columns": [
			                  { width: "2%" },
		                      { width: "6%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "4%" },
		                      { width: "4%" },
		                      { width: "4%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "15%" }
		                  ]
		    	     });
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
	    		 	buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
	 				var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
			  },
	            success: function(response, textStatus, xhr) {
	               $('#dialog1Pop').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#dialog1Pop').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}
function fnEachselectallLocalRet(highid){
	 $("table.display1 > tbody > tr").removeAttr('style');
	 $('table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
	 });
}
function fnSelectallLocalRet(ctrlName){
	 var intCount =document.frmFinAdjPostingsRetrive.elements.length;
	 for(var intLoop = 0; intLoop < intCount; intLoop++){
	  if (document.frmFinAdjPostingsRetrive.elements[intLoop].disabled == false)
	   document.frmFinAdjPostingsRetrive.elements[intLoop].checked = document.getElementById(ctrlName).checked;
	 }
     $('table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
			
     });
} 
$(document).ready(function() {
	var cen=$('#center').parent().height();
	var divCen=cen-(45)+"px";
	$('#dialog1Pop > #innerDiv').css('height',divCen);
});
</script>
<div class="wowwindow-controlbar" style="width: auto; z-index: 999;position:relative;">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnCloseRetrieve();"></div>
	<div class="wowwindow-title"><message:message code="finAdjPostings" />-<message:message code="retrive" /></div>	
</div>
	<div id="innerDiv" style="height: 470px;overflow-x:hidden;overflow-y: auto;">
	<FORM NAME="frmFinAdjPostingsRetrive" METHOD="POST" id="frmFinAdjPostingsRetrive">
		<input type="hidden" id="offsetrecordType" name="offsetrecordType" value="<%=offsetrecordType%>" />
		<input type="hidden" id="txtCountry" name="country" value="<%=finAdjPostingsVb.getCountry()%>" />
		<input type="hidden" id="txtLeBook" name="leBook" value="<%=finAdjPostingsVb.getLeBook()%>" />
		<input type="hidden" id="txtYearMonth" name="yearMonth" value="<%=finAdjPostingsVb.getYearMonth()%>" />
		<input type="hidden" id="txtAdjId" name="adjId" value="<%=finAdjPostingsVb.getAdjId()%>" />
		<input type="hidden" id="txtAdjReference" name="adjReference" value="<%=finAdjPostingsVb.getAdjReference()%>" />
		<input type="hidden" id="txtAdjSource" name="adjSource" value="<%=finAdjPostingsVb.getAdjSource()%>" />
		<input type="hidden" name="txtRecCount" id="txtRecCount" value="<%=intRecCount%>"/>
		<input type="hidden" name="currentSeqFA" id="currentSeqFA"/>
		<input type="hidden" name="currentSeqFM" id="currentSeqFM"/>
		<input type="hidden" name="currentPage" id="txtCurrentPageRet" value="<%=finAdjPostingsVb.getCurrentPage()%>"/>
		<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
		<input type="hidden" name="internalStatus" id="txtInternalStatusRet" value="<%=finAdjPostingsVb.getCurrentPage()%>"/>

  <table width="100%" id="tableID">
	<tbody>
	<tr>
	<td nowrap><message:message code="sequenceFA" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 180px;text-transform: uppercase;text-align:right" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="6" value="<%=vObjAdj.getSequenceFa()%>" id="txtSequenceFa" name="sequenceFa" class=" x-form-text x-form-field">
		</td>
		<td nowrap><message:message code="sequenceFM" /></td>
		 <td>
			<input type="text" style="width: 180px;text-transform: uppercase;text-align:right" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="12" value="<%=vObjAdj.getSequenceFm()%>" id="txtSequenceFm" name="sequenceFm" class=" x-form-text x-form-field">
		</td>
	</tr>	
	<tr>		
		<td nowrap id="tdID"><message:message code="customerId" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="14" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCustomerId()%>" name="customerId" id="txtCustomerId">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCustomerId" class="magimg" onclick="fnBlockRet();fnCustomers('txtCustomerId','','txtCountry','txtLeBook','<message:message code='customerId' />')"/>
		</td>
		
		<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="customerIdMgt" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);"  style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCustomerIdMgt()%>" id="txtCustomerIdMgt" name="customerIdMgt">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnBlockRet();fnCustomers('txtCustomerIdMgt','','txtCountry','txtLeBook','<message:message code='customerIdMgt' />')"/>
		</td>
		<td id="tdID"></td>
		<td id="tdID"></td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="officeAccount" />&nbsp;</td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event,this);"
			maxlength="20" value="<%=vObjAdj.getOfficeAccount()%>" id="txtOfficeAccount" name="officeAccount" class=" x-form-text x-form-field">
		</td>
		
		 <td nowrap id="tdID"><message:message code="ContractId" />&nbsp;</td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event,this);"
			maxlength="20" value="<%=vObjAdj.getContractId()%>" id="txtContractId" name="contractId" class=" x-form-text x-form-field">
		 </td>
		 <td id="tdID"></td>
		 <td id="tdID"></td>
	</tr>
		
	<tr> 
		<td nowrap id="tdBsGl" style="padding-top: 10Px;"><message:message code="bsGL" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" style="width: 180px;"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getBsGl()%>" id="txtbsGl" name="bsGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnBlockRet();fnGlCodes('txtbsGl','','txtCountry','txtLeBook','<message:message code='bsGL' />')"/>
		</td>
		
		<td nowrap id="tdPlGl" style="padding-top: 10Px;"><message:message code="plGL" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" style="width: 180px;"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getPlGl()%>" id="txtPlGl" name="plGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgPlGl" onclick="fnBlockRet();fnGlCodes('txtPlGl','','txtCountry','txtLeBook','<message:message code='plGL' />')"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="glEnrichId" />&nbsp;</td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event,this);"
			maxlength="4" value="<%=vObjAdj.getGlEnrichId()%>" id="txtGlEnrichId" name="glEnrichId" class=" x-form-text x-form-field">
		<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgPlGl" onclick="fnBlockRet();fnGlEnrichId('txtGlEnrichId','','<message:message code='glEnrichId' />')"/>
		</td>
	</tr>
		
	<tr>
		<td nowrap id="tdID"><message:message code="poolCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="6" value="<%=vObjAdj.getPoolCode()%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockRet();fnPoolCodes('txtPoolCode','','txtCountry','txtLeBook','<message:message code='poolCodes' />')"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="currency" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" maxlength="3" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=vObjAdj.getCurrency()%>" name="currency" id="txtCurrency">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockRet();fnCurrency('txtCurrency','','<message:message code='currency' />')"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="misCurrencyMIS" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event, this);" maxlength="3"
			style="width: 180px;text-transform:uppercase" autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getMisCurrency()%>" 
			name="misCurrency" id="txtMisCurrency">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockRet();fnCurrency('txtMisCurrency','','<message:message code='misCurrencyMIS' />')"/>
		</td>
		<td id="tdID"></td>
		<td id="tdID"></td>
	</tr>
	<tr>     
	<td nowrap id="tdID"><message:message code="recordType" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="recordType" id="lstRecordType" style="width:188px;" >
	       <option value="-1"><message:message code="select"/></option>
	     	<% for (Ctr = 0; Ctr < recordTypeArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeArrayC.get(Ctr);
				if (Integer.parseInt(vObjAdj.getRecordType()) == vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
			<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="sourceId" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="sourceId" id="lstSourceId" style="width:188px;" >
	       <option value="-1"><message:message code="select"/></option>
	     <% for (Ctr = 0; Ctr < sourceIdArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) sourceIdArrayC.get(Ctr);
				if (Integer.parseInt(vObjAdj.getSourceId()) == vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="visionSBU" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="visionSbu" id="lstVisionSbu" style="width:188px;">
	       <option value="-1"><message:message code="select"/></option>
	      <% for (Ctr = 0; Ctr < visionSbuArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuArrayC.get(Ctr);
				if (vObjAdj.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}}%>
				</select>
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOuc" style="width: 180px;text-transform: uppercase;" 
			maxlength="10" id="txtVisionOuc" value="<%=vObjAdj.getVisionOuc()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);">
			<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnBlockRet();fnVisionOuc('txtVisionOuc','','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')"/>
		</td>
		
		<td nowrap id="tdOriginalOuc" style="padding-top: 10Px;"><message:message code="originalOUC" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);"  
			maxlength="10" value="<%=vObjAdj.getOriginalOuc()%>" id="txtOriginalOuc" name="originalOuc" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgtxtVisionOuc' class="magimg" onclick="fnBlockRet();fnVisionOuc('txtOriginalOuc','','txtCountry','txtLeBook','<message:message code='originalOUC' />')"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="costCenter" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform:uppercase" 
			autocomplete="off" maxlength="10" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCostCenter()%>" id="txtCostCenter" name="costCenter">
			<img src="resources/themes/images/nav_screen_23.png" id='imgRemapCostCenter' class="magimg" onclick="fnBlockRet();fnCostCenter('txtCostCenter', '', '<message:message code='costCenter' />')"/>
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="accountOfficer" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform:uppercase" 
			autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer">
			<img src="resources/themes/images/nav_screen_23.png" id='imgTxtAccountOfficer' class="magimg" onclick="fnBlockRet();fnAccountOfficer('txtAccountOfficer', '', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="accrualStatus" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="accrualStatus" id="lstAccrualStatus" style="width:188px;" >
	       <option value="-1"><message:message code="select"/></option>
	      <% for (Ctr = 0; Ctr < accrualStatusArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) accrualStatusArrayC.get(Ctr);
				if (Integer.parseInt(vObjAdj.getAccrualStatus()) == vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
		  <%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="creditLine" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform:uppercase" 
			autocomplete="off" maxlength="11" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCreditLine()%>" id="txtCreditLine" name="creditLine">
		</td>
	</tr>
	</tbody>
	</table>
  <table class="display" id="gridtableID">
	 <thead>
	    <tr>
			<th style="width:2%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectallLocalRet('chkAll')"/></th>
			<th style="width:6%" class="ui-state-default"id="tdDate"nowrap><message:message code="sequenceFA"/>&nbsp;<span style="color:red;">*</span></th>
			<th style="width:6%" class="ui-state-default"id="tdDate"nowrap><message:message code="sequenceFM"/>&nbsp;<span style="color:red;">*</span></th>
			<th style="width:8%" class="ui-state-default"nowrap><message:message code="customerId"/></th>
			<th style="width:8%" class="ui-state-default"nowrap><message:message code="ContractId"/></th>
			<th style="width:8%" class="ui-state-default"id="tdDate" nowrap><message:message code="officeAccount"/></th>
			<th style="width:4%" class="ui-state-default"nowrap><message:message code="bsGL"/></th>
			<th style="width:4%" class="ui-state-default"nowrap><message:message code="plGL"/></th>
			<th style="width:4%" class="ui-state-default"id="tdDate" nowrap><message:message code="glEnrichId"/></th>
			<th style="width:6%" class="ui-state-default"nowrap><message:message code="currency"/></th>
			<th style="width:8%" class="ui-state-default"nowrap><message:message code="visionOuc"/></th>
			<th style="width:8%"class="ui-state-default"id="tdDate" nowrap><message:message code="visionSBU"/></th>
			<th style="width:8%" class="ui-state-default"nowrap><message:message code="accountOfficer"/></th>
			<th style="width:8%" class="ui-state-default"nowrap><message:message code="eopBalance"/></th>
			<th style="width:8%" class="ui-state-default"nowrap><message:message code="profit/loss"/></th>
			<th style="width:15%" class="ui-state-default"nowrap><message:message code="avgBalance"/></th>
	   </tr>
	</thead>

	<tbody>
	  <% if (intRecCount > 0){
		for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (FinAdjPostingsVb) arrListMain.get(Ctr);%>
			<td align="center" id="ch">
				<input onClick="fnEachselectallLocalRet('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>" <%if (vObjMain.getRecordIndicator() == 0) {%> disabled="true" <%}%>>
			</td>
			<td id="t">
				<a id="txtSequenceFaRet" style="cursor: pointer;padding-left:4px" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getSequenceFa())%></a>
				<input type="hidden" name="txtSequenceFaRet<%=Ctr%>" value="<%=vObjMain.getSequenceFa()%>">
			</td>
			<td id="t">
				<a id="txtSequenceFmRet" style="cursor: pointer;padding-left:4px" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getSequenceFm())%></a>
				<input type="hidden" name="txtSequenceFmRet<%=Ctr%>" value="<%=vObjMain.getSequenceFm()%>">
			</td>
			<td id="t">
				<a id="aID" title="<%=vObjMain.getCustomerId()!=null?vObjMain.getCustomerId():""%>" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getCustomerId()!=null?vObjMain.getCustomerId():"")%></a>
			</td>
			<td id="t">
				<a id="aID" title="<%=vObjMain.getContractId()!=null?vObjMain.getContractId():""%>" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getContractId()!=null?vObjMain.getContractId():"")%></a>
			</td>
			<td id="t" >
				<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getOfficeAccount()!=null?vObjMain.getOfficeAccount():"")%></a>
			</td>
			<td id="t">
				<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getBsGl()!=null?vObjMain.getBsGl():"")%></a>
			</td>
			
			<td id="t">
				<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getPlGl()!=null?vObjMain.getPlGl():"")%></a>
			</td>
			<td id="t" >
				<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getGlEnrichId()!=null?vObjMain.getGlEnrichId():"")%></a>
			</td>
			<td id="t">
				<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getCurrency()!=null?vObjMain.getCurrency():"")%></a>
			</td>
			<td id="t">
				<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getVisionOuc()!=null?vObjMain.getVisionOuc():"")%></a>
			</td>
			<td id="t">
				<%for (AlphaSubTabVb alphaSubTabVb: visionSbuArrayC1){
				if(vObjMain.getVisionSbu()!=null){
					if (vObjMain.getVisionSbu().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){
						%><%=alphaSubTabVb.getDescription().trim()%>
					<%}}}%>
			</td>
			<td id="t" >
				<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getAccountOfficer()!=null?vObjMain.getAccountOfficer():"")%></a>
			</td>
			<td id="t"  style="text-align: right;">
				<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getEopBalanceLcy()!=null?vObjMain.getEopBalanceLcy():"")%></a>
			</td>
			<td id="t"  style="text-align: right;">
				<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getProfitLossLcy()!=null?vObjMain.getProfitLossLcy():"")%></a>
			</td>
			<td id="t"  style="text-align: right;">
				<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetailsRet('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=(vObjMain.getAvgBalanceDrLcy()!=null?vObjMain.getAvgBalanceDrLcy():"")%></a>
			</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
	<%}%>
	<!-- For Grid -->
	<%if(intRecCount<21){
		for(; Ctr<intDisplaySize; Ctr++){%>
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
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %>
	</tbody>
	</table> 
<% if (intRecCount > 0){%>
	<hr id="hrcol">
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="100%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageRetrieve(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageRetrieve(1);" src="images/next_on.gif" 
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
</FORM>
</div>

<div style="background-color: #D4EEF9 !important">
<%if(actionType == "Clear" || strSeverity == "F"){%>
<table id="btnOnlyClose" border="0" width="300" align="center">
  <tr>
  <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button clear" onclick="fnClearRetrieve()" title="<message:message code="clear" />"><message:message code="clear" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button query" onclick="fnQueryRetrive()" title="<message:message code="query" />"><message:message code="query" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button reject" onclick="fnCloseRetrieve()" title="<message:message code="close" />"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
<%if(actionType == "QueryResults" && strSeverity == "S"){%>
	<table id="btnOnlyClose" border="0" width="200" align="center">
		<tr>
		  <td style="width:10%"></td>
		    <td width="70" id="tdRejectrec" > 
		      <div align="center" id="imgClose" >
		       <a href="#" style="width: 30px" class="button clear" onclick="fnClearRetrieve()" title="<message:message code="clear" />"><message:message code="clear" /></a>
		      </div>
		    </td>
		    <td style="width:10%"></td>
		    <td width="70" id="tdRejectrec" > 
		      <div align="center" id="imgClose" >
		       <a href="#" style="width: 30px" class="button reject" onclick="fnCloseRetrieve()" title="<message:message code="close" />"><message:message code="close" /></a>
		      </div>
		    </td>
		</tr>
	</table>
<%}%>

<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}}%>
</div>
<style type="text/css">
#content{
 	height: 95%;
    overflow: auto;
    position: absolute;
    width: 100%;
    z-index: 25;
}
.x-tab-panel{
	width:100% !important;
}
</style>