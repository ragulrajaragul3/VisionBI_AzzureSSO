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
		finMthMappingsVb = (FinMthMappingsVb)exceptionCode.getRequest();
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
	if(request.getAttribute("pageLoadValuesSearch") != null){
		List list = (ArrayList)request.getAttribute("pageLoadValuesSearch");
		if (list != null && list.size()>0){
			List offsetrecordType1 = (ArrayList) list.get(0);
			offsetrecordType = (String)offsetrecordType1.get(0);
			finAdjPostingsVb = (FinAdjPostingsVb)list.get(1);
		}
		
	}
	long totalRows = finAdjPostingsVb.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (finAdjPostingsVb.getInternalStatus()==0 ? 1: finAdjPostingsVb.getInternalStatus());
 	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > finAdjPostingsVb.getTotalRows() ? finAdjPostingsVb.getTotalRows() : (index * pageSize)) + " of " + finAdjPostingsVb.getTotalRows();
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
$('#lightcontentreview').drags();

function fnAppValidToSubmit(){
	var intCount =document.frmFinAdjPostingsSearch.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmFinAdjPostingsSearch.elements[intLoop].checked == true &&
			document.frmFinAdjPostingsSearch.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function fnQuerySearch(){
	document.getElementById('dialog1Pop').style.display='block';
	showProgressBar();
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	  var mydata = $("form#frmFinAdjPostingsSearch").serialize();

	  var act;
	  act="queryPostingSearch.html";
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            beforeSend: function (){
	  		        showProgressBar();
		 	 	},
	    		complete: function (){
	                hideProgressBar();
	    		},
	            success: function(response, textStatus, xhr) {
	               $('#dialog1Pop').html(response);
	           	var innerHeight=$('#innerDiv').height();
	           	if($('#frmFinAdjPostingsSearch > hr').length>0){
	    			var innerTabHeight=$('#frmFinAdjPostingsSearch > #tableID').height()+105;
	           	}else{
	           		var innerTabHeight=$('#frmFinAdjPostingsSearch > #tableID').height()+70;
	           	}
	    		var actulH =innerHeight-innerTabHeight+"px";
	    		var actulH =innerHeight-innerTabHeight+"px";
	    		if( (actulH=="0px") || (innerHeight<=innerTabHeight) || (actulH<="80px")){
	    			actulH="auto";
	    		}
	    		buildScheduleDetailsDataT= $('#frmFinAdjPostingsSearch > #gridtableID').dataTable( {
					"scrollY":""+actulH+"",
		   			"paging": false,
		    		"searching": false,
		    		"info": false,
		    		"ordering": false,
		    		"destroy": false,
		    		"bAutoWidth": false,
		    		"sScrollX": "170%",
		    	    "sScrollXInner": "190%",
		            "columns": [
		                      { width: "1%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "4%" },
		                      { width: "4%" },
		                      { width: "8%" },
		                      { width: "4%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" }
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
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#dialog1Pop').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}
function fnCloseSearch(){
	document.getElementById('dialog1Pop').style.display='none';
	$('#dialog2 > #commonOverlay').remove();
	$('body > #commonOverlay').remove();
	var len=$('body > #commonOverlay').length;
	if(len > 0){
	}else{
    	$('body').append('<div id="commonOverlay"></div>');
	} 
}
function fnClearSearch(){
		$('#txtCurrentPage').val("");
	var queryString='';
		queryString=queryString+'yearMonth='+document.getElementById('txtYearMonth').value;
		queryString=queryString+'&country='+document.getElementById('txtCountry').value;
		queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
		queryString=queryString+'&adjSource='+document.getElementById('lstAdjSource').value;
		queryString=queryString+'&adjReference='+document.getElementById('txtAdjReference').value;
		queryString=queryString+'&adjId='+document.getElementById('txtAdjId').value;
		document.getElementById('dialog1Pop').style.display='block';
		if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finAdjPostingsSearch.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	   beforeSend: function (){
	  		        showProgressBar();
		 	 	},
	    		complete: function (){
	                hideProgressBar();
		        	document.getElementById('dialog1Pop').style.display='block';
		        	var innerHeight=$('#innerDiv').height();
		    		var innerTabHeight=$('#frmFinAdjPostingsSearch > #tableID').height()+70;
		    		var actulH =innerHeight-innerTabHeight+"px";
		    		if( (actulH=="0px") || (innerHeight<=innerTabHeight) || (actulH<="80px")){
		    			actulH="auto";
		    		}
		    		buildScheduleDetailsDataT= $('#frmFinAdjPostingsSearch > #gridtableID').dataTable( {
						"scrollY":""+actulH+"",
			   			"paging": false,
			    		"searching": false,
			    		"info": false,
			    		"ordering": false,
			    		"destroy": false,
			    		"bAutoWidth": false,
			    		"sScrollX": "170%",
			    	    "sScrollXInner": "190%",
			            "columns": [
			                      { width: "1%" },
			                      { width: "6%" },
			                      { width: "8%" },
			                      { width: "6%" },
			                      { width: "8%" },
			                      { width: "4%" },
			                      { width: "4%" },
			                      { width: "8%" },
			                      { width: "4%" },
			                      { width: "8%" },
			                      { width: "8%" },
			                      { width: "8%" },
			                      { width: "8%" },
			                      { width: "8%" },
			                      { width: "8%" }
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
function displayDetails(varCountry,varLeBook,varSequenceFM,highid){
	showProgressBar();
	var queryString='';
	queryString=queryString+'country='+varCountry;
	queryString=queryString+'&leBook='+varLeBook;
	$('#currentSeqFMSearch').val(varSequenceFM);
	$('#txtMoveOperation').val('main');
	queryString= $("form#frmFinAdjPostingsSearch").serialize();
	 if(ajx_req1){
 	  	ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'selectedFMSearch.html?'+queryString,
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
	 	 	 },success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#dialog2').html(output);
 			      }else{
 			 		 $('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}
function navPageSearch(d){
	var index = parseInt(document.getElementById("txtCurrentPageSearch").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
function refreshDataProvider(start){
	document.getElementById("txtCurrentPageSearch").value = start;
	document.getElementById("txtInternalStatusSearch").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	  var mydata = $("#frmFinAdjPostingsSearch").serialize();

	  var act;
	  act="queryPostingSearch.html";
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            beforeSend: function (){
	  		        showProgressBar();
		 	 	},
	    		complete: function (){
	                hideProgressBar();
		        	document.getElementById('dialog1Pop').style.display='block';
		        	var innerHeight=$('#innerDiv').height();
		    		var innerTabHeight=$('#frmFinAdjPostingsSearch > #tableID').height()+105;
		    		var actulH =innerHeight-innerTabHeight+"px";
		    		if( (actulH=="0px") || (innerHeight<=innerTabHeight) || (actulH<="80px")){
		    			actulH="auto";
		    		}
		    		buildScheduleDetailsDataT= $('#frmFinAdjPostingsSearch > #gridtableID').dataTable( {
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
		                      { width: "8%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "4%" },
		                      { width: "4%" },
		                      { width: "8%" },
		                      { width: "4%" },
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
function fnEachselectallLocal(highid){
	 $("table.display1 > tbody > tr").removeAttr('style');
	 $('table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
	 });
}
function fnSelectallLocal(ctrlName){
	 var intCount =document.frmFinAdjPostingsSearch.elements.length;
	 for(var intLoop = 0; intLoop < intCount; intLoop++){
	  if (document.frmFinAdjPostingsSearch.elements[intLoop].disabled == false)
	   document.frmFinAdjPostingsSearch.elements[intLoop].checked = document.getElementById(ctrlName).checked;
	 }
    $('table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
			
    });
}
$(document).ready(function() {
	var cen=$('#center').parent().height();
	var divCen=cen-(45)+"px";
	$('.slidingDivdialog1Pop > #innerDiv').css('height',divCen);
});

function fnBlockSearch(){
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
</script>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnCloseSearch();"></div>
	<div class="wowwindow-title"><message:message code="finAdjPostings" />-<message:message code="search" /></div>
 </div>
 <div class="slidingDivdialog1Pop" style="overflow-x:hidden;display: block;height: 500px;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;padding-top:0px !important;">
	<div id="innerDiv" style="height: 470px;overflow-x:hidden;overflow-y: auto;">
	<FORM NAME="frmFinAdjPostingsSearch" METHOD="POST" id="frmFinAdjPostingsSearch">
		<input type="hidden" id="offsetrecordType" name="offsetrecordType" value="<%=offsetrecordType%>" />
		<input type="hidden" id="txtCountry" name="country" value="<%=finAdjPostingsVb.getCountry()%>" />
		<input type="hidden" id="txtLeBook" name="leBook" value="<%=finAdjPostingsVb.getLeBook()%>" />
		<input type="hidden" id="txtYearMonth" name="yearMonth" value="<%=finAdjPostingsVb.getYearMonth()%>" />
		<input type="hidden" id="txtAdjReference" name="adjReference" value="<%=finAdjPostingsVb.getAdjReference()%>" />
		<input type="hidden" id="txtAdjId" name="adjId" value="<%=finAdjPostingsVb.getAdjId()%>" />
		<input type="hidden" id="txtAdjSource" name="adjSource" value="<%=finAdjPostingsVb.getAdjSource()%>" />
		<input type="hidden" name="internalStatus" id="txtInternalStatusSearch" value="<%=finAdjPostingsVb.getCurrentPage()%>"/>
		<input type="hidden" name="currentPage" id="txtCurrentPageSearch" value="<%=finAdjPostingsVb.getCurrentPage()%>"/>
		<input type="hidden" name="txtRecCount" id="txtRecCount" value="<%=intRecCount%>"/>
		<input type="hidden" name="currentSeqFMSearch" id="currentSeqFMSearch"/>
		<input type="hidden" name="txtMoveOperation" id="txtMoveOperation"/>
		
  <table width="100%" id="tableID" style="padding-top: 1px;">
	<tbody>
	<tr>
		<td nowrap id="tdID"><message:message code="sequenceFM" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;text-align:right" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="12" value="<%=vObjAdj.getSequenceFm()%>" id="txtSequenceFm" name="sequenceFm" class=" x-form-text x-form-field">
		</td>
		<td id="tdID"></td>
		<td id="tdID"></td>
		<td id="tdID"></td>
		<td id="tdID"></td>
	</tr>	
		
	<tr>		
		<td nowrap id="tdID"><message:message code="customerId" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="14" style="width: 180px;text-transform: uppercase;" 
			autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCustomerId()%>" name="customerId" id="txtCustomerId">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCustomerId" class="magimg" onclick="fnBlockSearch();fnCustomers('txtCustomerId','','txtCountry','txtLeBook','<message:message code='customerId' />')"/>
		</td>
		
		<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="customerIdMgt" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase;" 
			autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCustomerIdMgt()%>" id="txtCustomerIdMgt" name="customerIdMgt">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnBlockSearch();fnCustomers('txtCustomerIdMgt','','txtCountry','txtLeBook','<message:message code='customerId' />')"/>
		</td>
		
		<td id="tdID"></td>
		<td id="tdID"></td>
	</tr>
	
	<tr>	
		<td nowrap id="tdID"><message:message code="officeAccount" />&nbsp;</td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="20" value="<%=vObjAdj.getOfficeAccount()%>" id="txtOfficeAccount" name="officeAccount" class=" x-form-text x-form-field">
		</td>
		
		 <td nowrap id="tdID"><message:message code="ContractId" />&nbsp;</td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="20" value="<%=vObjAdj.getContractId()%>" id="htxtPendContractId" name="contractId" class=" x-form-text x-form-field">
		 </td>
		 
		 <td id="tdID"></td>
		 <td id="tdID"></td>
	</tr>
		
	<tr> 
		<td nowrap id="tdBsGl" style="padding-top: 10Px;"><message:message code="bsGL" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" style="width: 180px;text-transform: uppercase;" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getBsGl()%>" id="txtbsGl" name="bsGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnBlockSearch();fnGlCodes('txtbsGl','','txtCountry','txtLeBook','<message:message code='bsGL' />')"/>
		</td>
		
		<td nowrap id="tdPlGl" style="padding-top: 10Px;"><message:message code="plGL" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" style="width: 180px;text-transform: uppercase;" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getPlGl()%>" id="txtPlGl" name="plGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgPlGl" onclick="fnBlockSearch();fnGlCodes('txtPlGl','','txtCountry','txtLeBook','<message:message code='plGL' />')"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="glEnrichId" />&nbsp;</td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterAlphaNumber(event,this);" onkeypress="return fnEnterAlphaNumber(event,this);"
			maxlength="4" value="<%=vObjAdj.getGlEnrichId()%>" id="txtGlEnrichId" name="glEnrichId" class=" x-form-text x-form-field">
		<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgPlGl" onclick="fnBlockSearch();fnGlEnrichId('txtGlEnrichId','','<message:message code='glEnrichId' />')"/>
		</td>
	</tr>
		
		
	<tr>
		<td nowrap id="tdID"><message:message code="poolCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="6" value="<%=vObjAdj.getPoolCode()%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockSearch();fnPoolCodes('txtPoolCode','','txtCountry','txtLeBook','<message:message code='poolCodes' />')"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="currency" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" maxlength="3" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=vObjAdj.getCurrency()%>" name="currency" id="txtCurrency">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockSearch();fnCurrency('txtCurrency','','<message:message code='currency' />')"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="misCurrencyMIS" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event, this);" maxlength="3"
			style="width: 180px;text-transform: uppercase" autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getMisCurrency()%>" 
			name="misCurrency" id="txtMisCurrency">
			<img src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId" class="magimg" onclick="fnBlockSearch();fnCurrency('txtMisCurrency','','<message:message code='misCurrencyMIS' />')" />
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
				if (Integer.parseInt(finAdjPostingsVb.getRecordType()) == vObjNumTab.getNumSubTab()){%>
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
				if (Integer.parseInt(finAdjPostingsVb.getSourceId()) == vObjNumTab.getNumSubTab()){%>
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
				if (finAdjPostingsVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
			<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnBlockSearch();fnVisionOuc('txtVisionOuc','','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')"/>
		</td>
		
		<td nowrap id="tdOriginalOuc" style="padding-top: 10Px;"><message:message code="originalOUC" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=vObjAdj.getOriginalOuc()%>" id="txtOriginalOuc" name="originalOuc" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgtxtVisionOuc' class="magimg" onclick="fnBlockSearch();fnVisionOuc('txtOriginalOuc','','txtCountry','txtLeBook','<message:message code='originalOUC' />')"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="costCenter" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="10" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCostCenter()%>" id="txtCostCenter" name="costCenter">
			<img src="resources/themes/images/nav_screen_23.png" id='imgRemapCostCenter' class="magimg" onclick="fnBlockSearch();fnCostCenter('txtCostCenter', '', '<message:message code='costCenter' />')"/>
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="accountOfficer" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);"
			autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer">
			<img src="resources/themes/images/nav_screen_23.png" id='imgTxtAccountOfficer' class="magimg" onclick="fnBlockSearch();fnAccountOfficer('txtAccountOfficer', '', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="accrualStatus" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="accrualStatus" id="lstAccrualStatus" style="width:188px;" >
	       <option value="-1"><message:message code="select"/></option>
	      <% for (Ctr = 0; Ctr < accrualStatusArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) accrualStatusArrayC.get(Ctr);
				if (Integer.parseInt(finAdjPostingsVb.getAccrualStatus()) == vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
		  <%}}%>
				</select>
		</td>
		
		<td nowrap id="tdID"><message:message code="creditLine" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" style="width: 180px;" 
			autocomplete="off" maxlength="11" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCreditLine()%>" id="txtCreditLine" name="creditLine">
		</td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><label style="font-size:12px;color: #29ABE1 !important"><message:message code="mappings"/></label></td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="frlLineBS" /></td>
        <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="8" value="<%=finMthMappingsVb.getFrlLineBs()%>" id="txtFrlLineBs" name="frlLineBs" class=" x-form-text x-form-field">
		<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockSearch();fnFrl('txtFrlLineBs','','<message:message code='frlLineBS' />',0)"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="frlLinePL" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="8" value="<%=finMthMappingsVb.getFrlLinePl()%>" id="txtFrlLinePl" name="frlLinePl" class=" x-form-text x-form-field">
		<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockSearch();fnFrl('txtFrlLinePl','','<message:message code='frlLinePL' />',0)"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="mrlLine" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="7" value="<%=finMthMappingsVb.getMrlLine()%>" id="txtMrlLine" name="mrlLine" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockSearch();fnMrl('txtMrlLine','','<message:message code='mrlLine' />',0)"/>
		</td>
	</tr>
	
	<tr>
	    <td nowrap id="tdID"><message:message code="product" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="8" value="<%=finMthMappingsVb.getProduct()%>" id="txtProduct" name="product" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockSearch();fnProducts('txtProduct','','<message:message code='product' />',0)"/>
		</td>
		<td nowrap id="tdID"><message:message code="GlProduct" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="8" value="<%=finMthMappingsVb.getGlProduct()%>" id="txtGlProduct" name="GlProduct" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockSearch();fnProducts('txtGlProduct','','<message:message code='GlProduct' />',0)"/>
		</td>
		<td nowrap id="tdID"><message:message code="oucproduct" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="8" value="<%=finMthMappingsVb.getOucProduct()%>" id="txtOucProduct" name="oucProduct" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnBlockSearch();fnProducts('txtOucProduct','','<message:message code='oucproduct' />',0)"/>
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="oucOverride" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="10" value="<%=finMthMappingsVb.getOucOverride()%>" id="txtOucOverride" name="oucOverride" class=" x-form-text x-form-field">
			<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnBlockSearch();fnVisionOuc('txtOucOverride','','txtCountry','txtLeBook', '<message:message code='oucOverride'/>')"/>
		</td>
	</tr>
	</tbody>
	</table>
  <table class="display" id="gridtableID">
	<thead>
    <tr>
  		<th style="width:2%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectallLocal('chkAll')"/></th>
		<th style="width:6%" class="ui-state-default" id="tdDate"nowrap><message:message code="sequenceFM"/>&nbsp;<span style="color:red;">*</span></th>
		<th style="width:8%" class="ui-state-default"nowrap><message:message code="customerId"/></th>
		<th style="width:6%" class="ui-state-default"nowrap><message:message code="ContractId"/></th>
		<th style="width:8%" class="ui-state-default" id="tdDate" nowrap><message:message code="officeAccount"/></th>
		<th style="width:4%" class="ui-state-default"nowrap><message:message code="bsGL"/></th>
		<th style="width:4%" class="ui-state-default"nowrap><message:message code="plGL"/></th>
		<th style="width:8%" class="ui-state-default" id="tdDate" nowrap><message:message code="GlEnrichId"/></th>
		<th style="width:4%" class="ui-state-default"nowrap><message:message code="currency"/></th>
		<th style="width:8%"class="ui-state-default"nowrap><message:message code="visionOuc"/></th>
		<th style="width:8%" class="ui-state-default" id="tdDate" nowrap><message:message code="visionSBU"/></th>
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
			<input onClick="fnEachselectallLocal('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>" <%if (vObjMain.getRecordIndicator() == 0) {%> disabled="true" <%}%>>
		</td>
		<%if(vObjMain.isPendExistsForSeqFm()){%>
		<td>
			<a id="txtSequenceFmlst" style="cursor: pointer;padding-left:4px;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getSequenceFm())%>&nbsp;<span style="color:red;">*</span></a>
			<input type="hidden" name="txtSequenceFmlst<%=Ctr%>" value="<%=vObjMain.getSequenceFm()%>">
		</td>
		<%}else{%>
		<td>
			<a id="txtSequenceFmlst" style="cursor: pointer;padding-left:4px;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getSequenceFm())%>&nbsp;&nbsp;</a>
			<input type="hidden" name="txtSequenceFmlst<%=Ctr%>" value="<%=vObjMain.getSequenceFm()%>">
		</td>
		<%}%>
		<td>
			<a id="aID" title="<%=vObjMain.getCustomerId()%>" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=((vObjMain.getCustomerId().length()>20)?vObjMain.getCustomerId().substring(0, 20)+"..":vObjMain.getCustomerId())%></a>
		</td>
		<td>
			<a id="aID" title="<%=vObjMain.getContractId()%>" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=vObjMain.getSequenceFa()%>','<%=Ctr %>n');"><%=((vObjMain.getContractId().length()>20)?vObjMain.getContractId().substring(0, 20)+"..":vObjMain.getContractId())%></a>
		</td>
		<td>
			<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getOfficeAccount())%></a>
		</td>
		<td>
			<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getBsGl())%></a>
		</td>
		
		<td>
			<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getPlGl())%></a>
		</td>
		<td>
			<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getGlEnrichId())%></a>
		</td>
		<td>
			<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getCurrency())%></a>
		</td>
		<td>
			<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getVisionOuc())%></a>
		</td>
		<td style="padding-left:4px">
			<%for (AlphaSubTabVb alphaSubTabVb: visionSbuArrayC1){
				if (vObjMain.getVisionSbu().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){
					%><%=alphaSubTabVb.getDescription().trim()%>
				<%}}%>
		</td>
		<td>
			<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getAccountOfficer())%></a>
		</td>
		<td   style="text-align: right;">
			<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getEopBalanceLcy())%></a>
		</td>
		<td   style="text-align: right;">
			<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getProfitLossLcy())%></a>
		</td>
		<td   style="text-align: right;">
			<a id="aID" style="cursor: pointer;" onclick="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');"><%=(vObjMain.getAvgBalanceDrLcy())%></a>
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
	  	<td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	    <td>&nbsp;</td>
	   </tr>
	 <%}
	  } %>
	</tbody>
	</table> 

<% if (intRecCount > 0){%>
	<hr id="hrcol">
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="40%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<td style="color: #29ABE1"><span style="color:red;">*</span>-<message:message code="indicateSequenceFMhavingUnauthorisedPostings" /></td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageSearch(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageSearch(1);" src="images/next_on.gif" 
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
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}}%>
</form>
</div>
</div>


<div style="background-color: #D4EEF9 !important">	
<%if(actionType == "Clear" || strSeverity == "F"){%> 
<table id="btnOnlyClose" border="0" width="300" align="center">
  <tr>
  <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button clear" onclick="fnClearSearch()" title="<message:message code="clear" />"><message:message code="clear" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button query" onclick="fnQuerySearch()" title="<message:message code="query" />"><message:message code="query" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button reject" onclick="fnCloseSearch()" title="<message:message code="close" />"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}else if(actionType == "QueryResultsSearch" && strSeverity == "S"){%>
	<table id="btnOnlyClose" border="0" width="200" align="center">
  <tr>
  <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button clear" onclick="fnClearSearch()" title="<message:message code="clear" />"><message:message code="clear" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button reject" onclick="fnCloseSearch()" title="<message:message code="close" />"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
</div>
<style type="text/css">
#content{
 	height: 95%;
    overflow: auto;
    position: absolute;
    width: 100%;
    z-index: 25;
}
#dialog1{
    background-color: #FFFFFF;
    display: none;
    height: 100%;
    position: absolute;
    top: 18px;
    width: 100%;
    z-index: 25;
    border-right:6px solid #005a89;
    border-left:6px solid #005a89;
    border-bottom:6px solid #005a89;
 	border-top:none;
 	left:1%;
 	    
}
.x-tab-panel{
	width:100% !important;
}
</style>