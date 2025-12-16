<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="../../taglib_includes.jsp" %>
<%@page import="com.vision.vb.WidgetVb"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
	int Ctr =0;
	int userPrefWidgetDataSize=0;
	int userPrefWidgetSize=0;
	int cntUserPrefWidgets=0;
	ExceptionCode exceptionCode = null;
  	String strResult       = "";
  	String strSeverity = "";
  	WidgetVb vObjMain = null;
  	String dateFmtM_MONYYYY = (String)session.getAttribute("dateFmtM_MONYYYY");
	String dateFmtD_DDMONYYYY = (String)session.getAttribute("dateFmtD_DDMONYYYY");
	String dateFmtD_MONYYYY = (String)session.getAttribute("dateFmtD_MONYYYY");
	String defaultCCountryLeBook = (String)session.getAttribute("DEFAULT_CTRY_LEBOOK");

	String defLegalVehicle = (String)session.getAttribute("DEFAULT_LEGAL_VECHICLE");
	String defCtryLeBook = (String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
	String defOuc = (String)session.getAttribute("DEFAULT_OUC");
	String defLegalDesc = (String)session.getAttribute("DEFAULT_LEB_DESCRIPTION");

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
		vObjMain = (WidgetVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	List<ReportStgVb> list = null;
	List<ReportStgVb> userPrefWidgetsList = null;
	HttpSession httpses = request.getSession();

	if(httpses.getAttribute("userPrefWidgets") != null && "Clear".equalsIgnoreCase(actionType)){
		userPrefWidgetsList = (ArrayList)httpses.getAttribute("userPrefWidgets");
	}
	if(httpses.getAttribute("userPrefWidgetsData") != null && "Clear".equalsIgnoreCase(actionType)){
		HashMap<String,Object> hashMap = (HashMap) httpses.getAttribute("userPrefWidgetsData");
		userPrefWidgetDataSize=hashMap.size();
		userPrefWidgetsList = (ArrayList)httpses.getAttribute("userPrefWidgets");
		if(userPrefWidgetsList!=null){
			cntUserPrefWidgets=userPrefWidgetsList.size();
		}
	}
	if(httpses.getAttribute("pageLoadValues") != null && "Clear".equalsIgnoreCase(actionType)){
		 list = (ArrayList)httpses.getAttribute("pageLoadValues");
	}
	VisionUsersVb context = (VisionUsersVb) httpses.getAttribute("userDetails");
%>
	<link href="css/ui.fancytree.css" rel="stylesheet"></link> 
<script src="js/jquery-ui.js"></script>
<script src="js/jquery.fancytree-all.js"></script>
<script type="text/javascript" src="js/jquery-ui.js"></script>
<script type="text/javascript" src="js/jquery.dataTables-min.js"></script>
<script type="text/javascript" src="js/jquery.mobile-1.4.2.min.js"></script>
<script type="text/javascript" src="FusionCharts/FusionCharts.js"></script>
<link rel="stylesheet" href="css/jquery.mobile-1.4.2.min.css" />
<link rel="stylesheet" href="css/font-awesome.css" />
<script type="text/javascript" src="js/JQuery.ui.touch-punch.js"></script>
<script type="text/javascript" src="js/drilldownWidget.js"></script>
<script type="text/javascript">

$(function(){

$('input[type="text"]').keyup(function(){
	    var that = this, $allListElements = $('#side-menu > ul > li');
	    var $matchingListElements = $allListElements.filter(function(i, li){
	        var listItemText = $(li).text().toUpperCase(), searchText = that.value.toUpperCase();
	        return ~listItemText.indexOf(searchText);
	    });
	    $allListElements.hide();
	    $matchingListElements.show();
	    
	});
});

var userPrefWidgetsList=<%=cntUserPrefWidgets%>;
var dateFmtM_MONYYYY = "<%=dateFmtM_MONYYYY%>";
var dateFmtD_DDMONYYYY = "<%=dateFmtD_DDMONYYYY%>";
var dateFmtD_MONYYYY = "<%=dateFmtD_MONYYYY%>";
var defaultCCountryLeBook= "<%=defaultCCountryLeBook%>";
var msgPeriod="<message:message code='period' javaScriptEscape='true'/>";
var msgTitle="<message:message code='error' javaScriptEscape='true' />";
var msgNoRecords="<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />";
var msgTitleExcel="<message:message code='excel' javaScriptEscape='true' />";
var msgCustomer="<message:message code='customer' />";
var msgRelationshipManager="<message:message code='relationshipManager' /> ";
var defPromptDesc="<%=defLegalDesc%>";
var defPrompt="<%=defLegalVehicle%>-<%=defCtryLeBook%>-<%=defOuc%>";

	$(window).focus(function() {
		$('#panel1_content > #dddd').width($('#panel1_content').width());
		$('#panel2_content > #dddd').width($('#panel2_content').width());
		$('#panel3_content > #dddd').width($('#panel3_content').width());
		$('#panel4_content > #dddd').width($('#panel4_content').width());
		$('#panel5_content > #dddd').width($('#panel5_content').width());
	});
	var ajx_req1;
	var flag1=false;
	var replies = {};

     function WidgetSnapShotLoans(level,name,method,pref,date,scaling){
     
		$('.panel'+level+'_content').html(name);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');

		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
	
		ajx_req1= $.ajax({ url: 'WidgetSnapShotLoans.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
	 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	if(output.trim()!="" && output.trim()!="0"){
			 		$('#panel'+level+'_content').html(output);
			 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
			 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
			 		   $("#demoSnapShotLoans").dataTable( {
		 			        "scrollY": 200,
		 			        "scrollX": true,
		 			        "paging":   false,
		 			        "ordering": false,
		 			        "info":     false,
		 			        "searchable": false,
		 			        "destroy":true
			 			} );
			 			$(".dataTables_filter").css("display","none");
			 			var myHeight=window.innerHeight;
			 			var minusHeight=myHeight-135;
			 			var target=minusHeight/3;
			 			var sep=target*65/100;
			 			var assignsep=(target-sep)/2;
			 			var tabSpanH=$('.SnapShotLoansCls').height()+7;
			 			var assignscroll=target+assignsep-60-tabSpanH+"px";
			 			
			 			  $('#demoSnapShotLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
			 	          $('#demoSnapShotLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
		 	           var myHeight=window.innerHeight;
		 	           if(myHeight<=800){
			 	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-top','2px');
			 	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-bottom','2px');
			 	    	}else{
			 	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-top','4px');
			 	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-bottom','4px');
			 	    	} 
			 	}else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			    }
	 	  	}
			}
	  	});
	}
	
	 function WidgetSnapShotDeposits(level,name,method,pref,date,scaling){
     
		$('.panel'+level+'_content').html(name);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');

		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
	
			
		ajx_req1= $.ajax({ url: 'WidgetSnapShotDeposits.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
	 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	if(output.trim()!="" && output.trim()!="0"){
			 		$('#panel'+level+'_content').html(output);
			 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
			 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
			 		   $("#demoSnapShotDeposits").dataTable( {
		 			        "scrollY": 200,
		 			        "scrollX": true,
		 			        "paging":   false,
		 			        "ordering": false,
		 			        "info":     false,
		 			        "searchable": false,
		 			        "destroy":true
			 			} );
			 			$(".dataTables_filter").css("display","none");
			 			var myHeight=window.innerHeight;
			 			var minusHeight=myHeight-135;
			 			var target=minusHeight/3;
			 			var sep=target*65/100;
			 			var assignsep=(target-sep)/2;
			 			var tabSpanH=$('.SnapShotDepositsCls').height()+7;
			 			var assignscroll=target+assignsep-60-tabSpanH+"px";
			 			
			 			  $('#demoSnapShotDeposits_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
			 	          $('#demoSnapShotDeposits_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
		 	           var myHeight=window.innerHeight;
		 	           if(myHeight<=800){
			 	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-top','2px');
			 	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-bottom','2px');
			 	    	}else{
			 	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-top','4px');
			 	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-bottom','4px');
			 	    	} 
			 	}else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			    }
	 	  	}
			}
	  	});
	}
	function WidgetAssetLiabilityDistribution(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');

		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
			
		ajx_req1= $.ajax({ url: 'WidgetAssetLiabilityDistribution.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
	 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	if(output.trim()!="" && output.trim()!="0"){
			 		$('#panel'+level+'_content').html(output);
			 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
			 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
			 		   $("#demo5").dataTable( {
		 			        "scrollY": 200,
		 			        "scrollX": true,
		 			        "paging":   false,
		 			        "ordering": false,
		 			        "info":     false,
		 			        "searchable": false,
		 			        "destroy":true
			 			} );
			 			$(".dataTables_filter").css("display","none");
			 			var myHeight=window.innerHeight;
			 			var minusHeight=myHeight-135;
			 			var target=minusHeight/3;
			 			var sep=target*65/100;
			 			var assignsep=(target-sep)/2;
			 			var tabSpanH=$('.intAssetCls').height()+7;
			 			var assignscroll=target+assignsep-60-tabSpanH+"px";
			 			
			 			  $('#demo5_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
			 	          $('#demo5_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
		 	           var myHeight=window.innerHeight;
		 	           if(myHeight<=800){
			 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-top','2px');
			 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-bottom','2px');
			 	    	}else{
			 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-top','4px');
			 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-bottom','4px');
			 	    	} 
			 	}else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			    }
	 	  	}
			}
	  	});
	}

	function WidgetDepositComposition(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetDepositComposition.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		   if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				   $('#demo8').dataTable( {
				        "scrollY": 200,
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
				  	$('.dataTables_filter').css('display','none');
				  	var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('.intDepositComp').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH+"px";
		 		
		 			  $('#demo8_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demo8_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
		 	         var myHeight=window.innerHeight;
		 	        if(myHeight<=800){
			    		$('table#demo8 tbody td').css('font-size','16px');
			    		$('table#demo8 tbody th, table#demo8 tbody td').css('padding-top','2px');
			    		$('table#demo8 tbody th, table#demo8 tbody td').css('padding-bottom','2px');
			    	}else{
			    		$('table#demo8 tbody th, table#demo8 tbody td').css('font-size','18px');
			    		$('table#demo8 tbody th, table#demo8 tbody td').css('padding-top','4px');
			    		$('table#demo8 tbody th, table#demo8 tbody td').css('padding-bottom','4px');
			    	}
		      }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
		   }
			}
	  	});
	}

	function WidgetInvestmentComposition(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetInvestmentComposition.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		    if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				  $('#demo9').dataTable( {
				        "scrollY": 200,
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
				  	$('.dataTables_filter').css('display','none');
				  	var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('.intInvestmentComp').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH+"px";
		 			$('#demo9_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	        $('#demo9_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
		 	        var myHeight=window.innerHeight;
		 	        if(myHeight<=800){
		 	    		$('table#demo9 tbody td').css('font-size','16px');
		 	    		$('table#demo9 tbody th, table#demo9 tbody td').css('padding-top','2px');
		 	    		$('table#demo9 tbody th, table#demo9 tbody td').css('padding-bottom','2px');
		 	    	}else{
		 	    		$('table#demo9 tbody th, table#demo9 tbody td').css('font-size','18px');
		 	    		$('table#demo9 tbody th, table#demo9 tbody td').css('padding-top','4px');
		 	    		$('table#demo9 tbody th, table#demo9 tbody td').css('padding-bottom','4px');
		 	    	}
		      }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
			}
	 	  }
	  	});
	}
	function WidgetSBUAnalysis(level,name,method,pref,date,scaling){

		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetSBUAnalysis.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		   if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				  $('#demo11').dataTable( {
				        "scrollY": 200,
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
				  	$('.dataTables_filter').css('display','none');
				  	var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('#panel'+level+'_content > #dddd > table').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH+"px";
			 			  $('#demo11_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
			 	          $('#demo11_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
		 	         var myHeight=window.innerHeight;
		 	        if(myHeight<=800){
			    		$('table#demo11 tbody td').css('font-size','14px');
			    		$('table#demo11 tbody th, table#demo11 tbody td').css('padding-top','2px');
			    		$('table#demo11 tbody th, table#demo11 tbody td').css('padding-bottom','2px');
			    	}else{
			    		$('table#demo11 tbody th, table#demo11 tbody td').css('font-size','14px');
			    		$('table#demo11 tbody th, table#demo11 tbody td').css('padding-top','2px');
			    		$('table#demo11 tbody th, table#demo11 tbody td').css('padding-bottom','2px');
			    	}
		      }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
		   }
			}
	  	});
	}
	function WidgetCreditToDepositRatios(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
	
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetCreditToDepositRatios.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	  	  success: function(output) {
		   if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		      }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
		   }
			}
	  	});
	}
	function WidgetDepositGrowthRatios(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
	
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetDepositGrowthRatios.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		   if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				  $('#demo13').dataTable( {
				        "scrollY": 200,
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
				  	$('.dataTables_filter').css('display','none');
				  	var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('#panel'+level+'_content > #dddd > table').height()+17;
		 			var assignscroll=target+assignsep-60-tabSpanH+"px";
			 	
			 		$('#demo13_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
			 	    $('#demo13_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
		 	        var myHeight=window.innerHeight;
		 	        if(myHeight<=800){
			    		$('table#demo13 tbody td').css('font-size','12px');
			    		$('table#demo13 tbody th, table#demo13 tbody td').css('padding-top','2px');
			    		$('table#demo13 tbody th, table#demo13 tbody td').css('padding-bottom','2px');
			    	}else{
			    		$('table#demo13 tbody th, table#demo13 tbody td').css('font-size','12px');
			    		$('table#demo13 tbody th, table#demo13 tbody td').css('padding-top','3px');
			    		$('table#demo13 tbody th, table#demo13 tbody td').css('padding-bottom','3px');
			    	}
		      }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
		   }
			}
	  	});
	}
	
	function WidgetChannelGrowth(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetChannelGrowth.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
			   if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 if(output.trim()!="" && output.trim()!="0"){
			 		$('#panel'+level+'_content').html(output);
			 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
			 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
					  $('#demo14').dataTable( {
					        "scrollY": 200,
					        "scrollX": true,
					        "paging":   false,
					        "ordering": false,
					        "info":     false,
					        "searchable": false
					    } );
					  	$('.dataTables_filter').css('display','none');
					  	var myHeight=window.innerHeight;
			 			var minusHeight=myHeight-135;
			 			var target=minusHeight/3;
			 			var sep=target*65/100;
			 			var assignsep=(target-sep)/2;
			 			var tabSpanH=$('#panel'+level+'_content > #dddd > table').height()+7;
			 			var assignscroll=target+assignsep-60-tabSpanH+"px";
				 	
				 		$('#demo14_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
				 	    $('#demo14_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			 	        var myHeight=window.innerHeight;
			 	        if(myHeight<=800){
				    		$('table#demo14 tbody td').css('font-size','12px');
				    		$('table#demo14 tbody th, table#demo14 tbody td').css('padding-top','2px');
				    		$('table#demo14 tbody th, table#demo14 tbody td').css('padding-bottom','2px');
				    	}else{
				    		$('table#demo14 tbody th, table#demo14 tbody td').css('font-size','12px');
				    		$('table#demo14 tbody th, table#demo14 tbody td').css('padding-top','2px');
				    		$('table#demo14 tbody th, table#demo14 tbody td').css('padding-bottom','2px');
				    	}
			      }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
			   }
			}
	  	});
	}	
	function WidgetNonInterestIncome(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetNonInterestIncome.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
			if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				  $('#demo10').dataTable( {
				        "scrollY": 200,
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
				  	$('.dataTables_filter').css('display','none');
				  	var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var assignscroll=target+assignsep-60+"px";

		 			$('#demo10_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	        $('#demo10_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
		 	        var myHeight=window.innerHeight;
		 	        if(myHeight<=800){
			 	   		$('table#demo10 tbody th').css('font-size','18px');
			 	   		$('table#demo10 tbody td').css('font-size','16px');
			 	   		$('table#demo10 tbody th, table#demo10 tbody td').css('padding-top','2px');
			 	   		$('table#demo10 tbody th, table#demo10 tbody td').css('padding-bottom','2px');
			 	   	}else{
			 	   		$('table#demo10 tbody th, table#demo10 tbody td').css('font-size','14px');
			 	   		$('table#demo10 tbody th, table#demo10 tbody td').css('padding-top','4px');
			 	   		$('table#demo10 tbody th, table#demo10 tbody td').css('padding-bottom','4px');
			 	   	}
		      }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
			}
	 	  }
	  	});
	}
	
	function WidgetAccountIteration(level,name,method,pref,date,scaling){

		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		document.getElementById('item'+level+'').style.visibility='visible';

		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetAccountIterations.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  success: function(output) {
			   if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		$('#panel'+level+'_content').html(output);
			 		$('#panel'+level+'_content').css('overflow','auto');
			 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
			 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
			 	  }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
		 	  }	
		  });
	}
		
	function WidgetIntExpAnalysis(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;

		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetIntExpAnalysis.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	   success: function(output) {
			   if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 if(output.trim()!="" && output.trim()!="0"){
			 		$('#panel'+level+'_content').html(output);
			 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
			 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
					    $('#demo4').dataTable( {
					        "scrollY": 200,
					        "scrollX": true,
					        "paging":   false,
					        "ordering": false,
					        "info":     false,
					        "searchable": false
					    } );
					  	$('.dataTables_filter').css('display','none');
					  	var myHeight=window.innerHeight;
			 			var minusHeight=myHeight-135;
			 			var target=minusHeight/3;
			 			var sep=target*65/100;
			 			var assignsep=(target-sep)/2;
			 			var tabSpanH=$('#panel'+level+'_content > #dddd > table').height()+7;
			 			var assignscroll=target+assignsep-60-tabSpanH+"px";
				 			  $('#demo4_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
				 	          $('#demo4_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);  
				  }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
				}
		  });
	}

	function WidgetBranchTopBottomPerfomers(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;

		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetBranchTopBottomPerfomers.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		   if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				  $('#demo2').dataTable( {
				        "scrollY": 200,
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
				  	$('.dataTables_filter').css('display','none');
				  	var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var assignscroll=target+assignsep-60+"px";
		 			  $('#demo2_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demo2_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
		 	         var myHeight=window.innerHeight;
		 	         if(myHeight<=800){
		 	    		$('.imgRed').css('width','14px');
		 	    		$('.imgRed').css('height','14px');
		 	    		$('table#demo2 tbody td').css('padding-top','2px');
		 	    		$('table#demo2 tbody td').css('padding-bottom','2px');
		 	    	 }else{
		 	    		$('.imgRed').css('width','22px');
		 	    		$('.imgRed').css('height','18px');
		 	    		$('table#demo2 tbody td').css('padding-top','4px');
		 	    		$('table#demo2 tbody td').css('padding-bottom','4px');
		 	    	} 
			 }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
			}
	 	  }
	  });
	}
	
	function WidgetMostExpensiveBranches(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetMostExpensiveBranches.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		   if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				  $('#demoMostExpensive').dataTable( {
				        "scrollY": 200,
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
				  	$('.dataTables_filter').css('display','none');
					var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var assignscroll=target+assignsep-60+"px";
		 			
		 			$('#demoMostExpensive_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	        $('#demoMostExpensive_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
		 	        var myHeight=window.innerHeight;
		 	        if(myHeight<=800){
		 	    		$('.imgRed').css('width','16px');
		 	    		$('.imgRed').css('height','16px');
		 	    		$('table#demoMostExpensive tbody td').css('padding-top','1px');
		 	    		$('table#demoMostExpensive tbody td').css('padding-bottom','1px');
		 	    	 }else{
		 	    		$('.imgRed').css('width','22px');
		 	    		$('.imgRed').css('height','18px');
		 	    		$('table#demoMostExpensive tbody td').css('padding-top','4px');
		 	    		$('table#demoMostExpensive tbody td').css('padding-bottom','4px');
		 	    	}
			 }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
		    } 
			}
	  });
	}

	function WidgetBranchEfficiency(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetBranchEfficiency.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		   if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				  $('#demo1').dataTable( {
				        "scrollY": 200,
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
				  	$('.dataTables_filter').css('display','none');
					var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var assignscroll=target+assignsep-60+"px";
		 			  $('#demo1_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demo1_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
		 	         var myHeight=window.innerHeight;
		 	   	 	if(myHeight<=800){
		 	    		$('table#demo1 tbody td').css('padding-top','2px');
		 	    		$('table#demo1 tbody td').css('padding-bottom','2px');
		 	    	 }else{
		 	    		$('table#demo1 tbody td').css('padding-top','4px');
		 	    		$('table#demo1 tbody td').css('padding-bottom','4px');
		 	    	}
			  }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
			}
	 	  }	
	 	 });
	}

	function WidgetLoanAnalysis(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetLoanAnalysis.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
			if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content').css('overflow','auto');
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
				$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
			 }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
		   }  
		 }
	  });
	}

	function WidgetRMTopBottomPerformers(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
	
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetRMTopBottomPerformers.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
			if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				   $('#demoRM').dataTable( {
				        "scrollY": 200,
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
				  	$('.dataTables_filter').css('display','none');
				  	var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var assignscroll=target+assignsep-60+"px";
		 			  $('#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
			 }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
			}
	 	  }		
	  });
	}

	function WidgetTotalRevenuActualVsBudget(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
	
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			FusionCharts.setCurrentRenderer('javascript');
 			if  ( FusionCharts( "mychartIdTotalRevenuActualVsBudget" ) )  FusionCharts( "mychartIdTotalRevenuActualVsBudget" ).dispose();
	 		var mychartIdTotalRevenuActualVsBudget = new FusionCharts( "FusionCharts/AngularGauge.swf",  "mychartIdTotalRevenuActualVsBudget", "50%", "100%", "0", "1" );
	 		mychartIdTotalRevenuActualVsBudget.setXMLData(pref);
	 		mychartIdTotalRevenuActualVsBudget.render("panel"+level+"_content");
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	   }else{
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetTotalRevenuActualVsBudget.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 if(output.trim()!="" && output.trim()!="0"){
			 			FusionCharts.setCurrentRenderer('javascript');
			 			if  ( FusionCharts( "mychartIdTotalRevenuActualVsBudget" ) )  FusionCharts( "mychartIdTotalRevenuActualVsBudget" ).dispose();
				 		var mychartIdTotalRevenuActualVsBudget = new FusionCharts( "FusionCharts/AngularGauge.swf",  "mychartIdTotalRevenuActualVsBudget", "50%", "100%", "0", "1" );
				 		mychartIdTotalRevenuActualVsBudget.setXMLData(output);
				 		mychartIdTotalRevenuActualVsBudget.render("panel"+level+"_content");
				 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
				 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
			      }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
			  }	
			});
		}	
	}

	function WidgetWaterFallRatio(level,name,method,pref,date,scaling){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			 FusionCharts.setCurrentRenderer('javascript');
	 		 if  ( FusionCharts( "mychartIdWidgetWaterFallRatio" ) )  FusionCharts( "mychartIdWidgetWaterFallRatio" ).dispose();
	 		 var mychartIdWidgetWaterFallRatio = new FusionCharts( "FusionCharts/Waterfall2D.swf",  "mychartIdWidgetWaterFallRatio", "100%", "100%", "0", "0" );
	 			mychartIdWidgetWaterFallRatio.setXMLData(pref);
	 			mychartIdWidgetWaterFallRatio.render("panel"+level+"_content");
	 			$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	   }else{
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetWaterFallRatio.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		 FusionCharts.setCurrentRenderer('javascript');
			 		 if  ( FusionCharts( "mychartIdWidgetWaterFallRatio" ) )  FusionCharts( "mychartIdWidgetWaterFallRatio" ).dispose();
			 		 var mychartIdWidgetWaterFallRatio = new FusionCharts( "FusionCharts/Waterfall2D.swf",  "mychartIdWidgetWaterFallRatio", "100%", "100%", "0", "0" );
			 			mychartIdWidgetWaterFallRatio.setXMLData(output);
			 			mychartIdWidgetWaterFallRatio.render("panel"+level+"_content");
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 	     }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
			  }
			});
	   }
	}

	function WidgetTop10Customers(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			 FusionCharts.setCurrentRenderer('javascript');
	 		 if  ( FusionCharts( "mychartIdWidgetTop10Customers" ) )  FusionCharts( "mychartIdWidgetTop10Customers" ).dispose();
	 		 var mychartIdWidgetTop10Customers = new FusionCharts( "FusionCharts/Bar2D.swf",  "mychartIdWidgetTop10Customers", "100%", "100%", "0", "0" );
	 			mychartIdWidgetTop10Customers.setXMLData(pref);
	 			mychartIdWidgetTop10Customers.render("panel"+level+"_content");
	 			$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		}else{	
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			  ajx_req1= $.ajax({ url: 'WidgetTop10Customers.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		 FusionCharts.setCurrentRenderer('javascript');
			 		 if  ( FusionCharts( "mychartIdWidgetTop10Customers" ) )  FusionCharts( "mychartIdWidgetTop10Customers" ).dispose();
			 		 var mychartIdWidgetTop10Customers = new FusionCharts( "FusionCharts/Bar2D.swf",  "mychartIdWidgetTop10Customers", "100%", "100%", "0", "0" );
			 			mychartIdWidgetTop10Customers.setXMLData(output);
			 			mychartIdWidgetTop10Customers.render("panel"+level+"_content");
			  		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 	      }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
			  }
			});
	   }
	}

	function WidgetLoanExposurebySector(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			 FusionCharts.setCurrentRenderer('javascript');
	 		 if  ( FusionCharts( "mychartIdWidgetLoanExposurebySector" ) )  FusionCharts( "mychartIdWidgetLoanExposurebySector" ).dispose();
	 		 var mychartIdWidgetLoanExposurebySector = new FusionCharts( "FusionCharts/Bar2D.swf",  "mychartIdWidgetLoanExposurebySector", "100%", "100%", "0", "0" );
	 			mychartIdWidgetLoanExposurebySector.setXMLData(pref);
	 			mychartIdWidgetLoanExposurebySector.render("panel"+level+"_content");
	 			$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	 	}else{	
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			  ajx_req1= $.ajax({ url: 'WidgetLoanExposurebySector.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		 FusionCharts.setCurrentRenderer('javascript');
			 		 if  ( FusionCharts( "mychartIdWidgetLoanExposurebySector" ) )  FusionCharts( "mychartIdWidgetLoanExposurebySector" ).dispose();
			 		 var mychartIdWidgetLoanExposurebySector = new FusionCharts( "FusionCharts/Bar2D.swf",  "mychartIdWidgetLoanExposurebySector", "100%", "100%", "0", "0" );
			 			mychartIdWidgetLoanExposurebySector.setXMLData(output);
			 			mychartIdWidgetLoanExposurebySector.render("panel"+level+"_content");
			  		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 	      }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
			  }
			});
	    }
	}

	function WidgetProfitPyramid(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			 FusionCharts.setCurrentRenderer('javascript');
	 		 if  ( FusionCharts( "mychartIdWidgetProfitPyramid" ) )  FusionCharts( "mychartIdWidgetProfitPyramid" ).dispose();
	 		 var mychartIdWidgetProfitPyramid = new FusionCharts( "FusionCharts/Pyramid.swf",  "mychartIdWidgetProfitPyramid", "100%", "100%", "0", "0" );
	 			mychartIdWidgetProfitPyramid.setXMLData(pref);
	 			mychartIdWidgetProfitPyramid.render("panel"+level+"_content");
	 			$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		}else{		
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetProfitPyramid.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		 FusionCharts.setCurrentRenderer('javascript');
			 		 if  ( FusionCharts( "mychartIdWidgetProfitPyramid" ) )  FusionCharts( "mychartIdWidgetProfitPyramid" ).dispose();
			 		 var mychartIdWidgetProfitPyramid = new FusionCharts( "FusionCharts/Pyramid.swf",  "mychartIdWidgetProfitPyramid", "100%", "100%", "0", "0" );
			 			mychartIdWidgetProfitPyramid.setXMLData(output);
			 			mychartIdWidgetProfitPyramid.render("panel"+level+"_content");
			  		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 	      }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
			  }
			});
		}
	}
	
	function WidgetRevenuebyRegionProvince(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
	
		var outputcon=defaultCCountryLeBook.split("-");
		var country=outputcon[0];
		
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			 FusionCharts.setCurrentRenderer('javascript');
	 		 if  ( FusionCharts( "myMapIdWidgetRevenuebyRegionProvince" ) )  FusionCharts( "myMapIdWidgetRevenuebyRegionProvince" ).dispose();
	 		 if(country=="GH"){
		 	 	var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Ghana.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
	 		 }else if(country=="MM"){
	 			var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Burma.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
	 		 }else if(country=="OM"){
			 	var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Oman.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
			 }else if(country=="TZ"){
	 			var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Tanzania.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
	 		 }else if(country=="KE"){
	 			var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Kenya.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
	 		 }else{
	 			var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Ghana.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
	 		 }
		 		myMapIdWidgetRevenuebyRegionProvince.setXMLData(pref);		   
		 		myMapIdWidgetRevenuebyRegionProvince.render("panel"+level+"_content");
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		}else{		
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetRevenuebyRegionProvince.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		 FusionCharts.setCurrentRenderer('javascript');
			 		 if  ( FusionCharts( "myMapIdWidgetRevenuebyRegionProvince" ) )  FusionCharts( "myMapIdWidgetRevenuebyRegionProvince" ).dispose();
			 		if(country=="GH"){
				 	 	var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Ghana.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
			 		 }else if(country=="MM"){
			 			var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Burma.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
			 		 }else if(country=="OM"){
			 			var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Oman.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
					 }else if(country=="TZ"){
			 			var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Tanzania.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
			 		 }else if(country=="KE"){
				 			var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Kenya.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
			 		 }else{
			 			var myMapIdWidgetRevenuebyRegionProvince = new FusionCharts("FusionCharts/FCMap_Ghana.swf", "myMapIdWidgetRevenuebyRegionProvince", "100%", "100%", "0");
			 		 }
				 		myMapIdWidgetRevenuebyRegionProvince.setXMLData(output);		   
				 		myMapIdWidgetRevenuebyRegionProvince.render("panel"+level+"_content");
			  		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
			      }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
			  }
			});
		}
	}

	function WidgetAssetUnderManagement(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			 FusionCharts.setCurrentRenderer('javascript');
	 		 if  ( FusionCharts( "myMapIdWidgetAssetUnderManagement" ) )  FusionCharts( "myMapIdWidgetAssetUnderManagement" ).dispose();
		 	 var myMapIdWidgetAssetUnderManagement = new FusionCharts("FusionCharts/Pie3D.swf", "myMapIdWidgetAssetUnderManagement", "100%", "100%", "0","0");
		 		 myMapIdWidgetAssetUnderManagement.setXMLData(pref);		   
		 	     myMapIdWidgetAssetUnderManagement.render("panel"+level+"_content");
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		}else{
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
				$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
				ajx_req1= $.ajax({ url: 'WidgetAssetUnderManagement.html?'+queryString,
				  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				  success: function(output) {
					if(document.getElementById('item'+level+'').style.visibility=="visible"){
					  if(output.trim()!="" && output.trim()!="0"){
						  FusionCharts.setCurrentRenderer('javascript');
					 	  if  ( FusionCharts( "myMapIdWidgetAssetUnderManagement" ) )  FusionCharts( "myMapIdWidgetAssetUnderManagement" ).dispose();
						 	 var myMapIdWidgetAssetUnderManagement = new FusionCharts("FusionCharts/Pie3D.swf", "myMapIdWidgetAssetUnderManagement", "100%", "100%", "0","0");
						  		 myMapIdWidgetAssetUnderManagement.setXMLData(output);		   
						 	     myMapIdWidgetAssetUnderManagement.render("panel"+level+"_content");
				  		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
				 		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				      }else{
				 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
					}
				  }
				});
		}	
	}

	function WidgetCustomerLiabilityAnalysi(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
			
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			 FusionCharts.setCurrentRenderer('javascript');
	 		 if  ( FusionCharts( "myMapIdWidgetCustomerLiabilityAnalysis" ) )  FusionCharts( "myMapIdWidgetCustomerLiabilityAnalysis" ).dispose();
		 	 var myMapIdWidgetCustomerLiabilityAnalysis = new FusionCharts("FusionCharts/Pie3D.swf", "myMapIdWidgetCustomerLiabilityAnalysis", "100%", "100%", "0","0");
		 		 myMapIdWidgetCustomerLiabilityAnalysis.setXMLData(pref);		   
		 	     myMapIdWidgetCustomerLiabilityAnalysis.render("panel"+level+"_content");
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	 	}else{	
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetCustomerLiabilityAnalysi.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
			   if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		 FusionCharts.setCurrentRenderer('javascript');
			 		 if  ( FusionCharts( "myMapIdWidgetCustomerLiabilityAnalysis" ) )  FusionCharts( "myMapIdWidgetCustomerLiabilityAnalysis" ).dispose();
				 	 var myMapIdWidgetCustomerLiabilityAnalysis = new FusionCharts("FusionCharts/Pie3D.swf", "myMapIdWidgetCustomerLiabilityAnalysis", "100%", "100%", "0","0");
				 		 myMapIdWidgetCustomerLiabilityAnalysis.setXMLData(output);		   
				 	     myMapIdWidgetCustomerLiabilityAnalysis.render("panel"+level+"_content");
			  		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
			      }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
				}
			});
		}
	}
	
	function WidgetRevenueBySBU(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			FusionCharts.setCurrentRenderer('javascript');
	 		if  ( FusionCharts( "myChartIdWidgetRevenueBySBU" ) )  FusionCharts( "myChartIdWidgetRevenueBySBU" ).dispose();
	 		var myChartIdWidgetRevenueBySBU = new FusionCharts( "FusionCharts/MultiLevelPie.swf",  "myChartIdWidgetRevenueBySBU", "100%", "100%", "0", "0" );
	 		myChartIdWidgetRevenueBySBU.setXMLData(pref);
	 		myChartIdWidgetRevenueBySBU.render("panel"+level+"_content");
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	  	}else{		
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetRevenueBySBU.html?'+queryString,
				  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				  success: function(output) {
				   if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 	 if(output.trim()!="" && output.trim()!="0"){
				 		FusionCharts.setCurrentRenderer('javascript');
				 		if  ( FusionCharts( "myChartIdWidgetRevenueBySBU" ) )  FusionCharts( "myChartIdWidgetRevenueBySBU" ).dispose();
				 		var myChartIdWidgetRevenueBySBU = new FusionCharts( "FusionCharts/MultiLevelPie.swf",  "myChartIdWidgetRevenueBySBU", "100%", "100%", "0", "0" );
				 		myChartIdWidgetRevenueBySBU.setXMLData(output);
				 		myChartIdWidgetRevenueBySBU.render("panel"+level+"_content");
				  		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
				 		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
					  }else{
				 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
					}
				  }
			});
	  	}	
	}	

		function WidgetTop5Deals(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			FusionCharts.setCurrentRenderer('javascript');
	 		if  ( FusionCharts( "myChartIdWidgetTop10Deals" ) )  FusionCharts( "myChartIdWidgetTop10Deals" ).dispose();
	 		var myChartIdWidgetTop10Deals = new FusionCharts( "FusionCharts/Doughnut2D.swf",  "myChartIdWidgetTop10Deals", "100%", "100%", "0", "0" );
	 		var dataCont= pref.split("$$$$$");
	 		var leftpanelContent  = dataCont[0];
	 		var rightpanelContent = dataCont[1];
	 		myChartIdWidgetTop10Deals.setXMLData(leftpanelContent);
	 		$("#panel"+level+"_content").html("<div id='leftpanelContent'; style='float:left;height:100%;width:40%;'></div><div id='rightpanelContent';	 style='float:right;height:100%;width:60%;margin-left: 0%; vertical-align: middle'>"+rightpanelContent+"</div>");
	 		var tabCon= $('#rightpanelContent').outerHeight();
	 		var tabGrid= $('#rightpanelContent > .gridView').outerHeight();
	 		var actH=(tabCon-tabGrid)/2+"px";
	 		$('#rightpanelContent > .gridView').css('margin-top',actH);
			myChartIdWidgetTop10Deals.render("leftpanelContent");;
		 		
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	 	}else{			
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetTop5Deals.html?'+queryString,
				  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				  success: function(output) {
					if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 	 if(output.trim()!="" && output.trim()!="0"){
				 		FusionCharts.setCurrentRenderer('javascript');
				 		if  ( FusionCharts( "myChartIdWidgetTop10Deals" ) )  FusionCharts( "myChartIdWidgetTop10Deals" ).dispose();
				 		var myChartIdWidgetTop10Deals = new FusionCharts( "FusionCharts/Doughnut2D.swf",  "myChartIdWidgetTop10Deals", "100%", "100%", "0", "0" );
				 		var dataCont= output.split("$$$$$");
				 		var leftpanelContent  = dataCont[0];
				 		var rightpanelContent = dataCont[1];
				 		
				 		myChartIdWidgetTop10Deals.setXMLData(leftpanelContent);
				 		$("#panel"+level+"_content").html("<div id='leftpanelContent'; style='float:left;height:100%;width:40%;'></div><div id='rightpanelContent';	 style='float:right;height:100%;width:60%;margin-left: 0%; vertical-align: middle'>"+rightpanelContent+"</div>");
				 		var tabCon= $('#rightpanelContent').outerHeight();
				 		var tabGrid= $('#rightpanelContent > .gridView').outerHeight();
				 		var actH=(tabCon-tabGrid)/2+"px";
				 		$('#rightpanelContent > .gridView').css('margin-top',actH);
		 			 	myChartIdWidgetTop10Deals.render("leftpanelContent");
				 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
				 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				      }else{
				 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
					}
				  }
			});
	  	}
	}	

	function WidgetDirectExpensesTrendAnalysis(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			FusionCharts.setCurrentRenderer('javascript');
	 		if  ( FusionCharts( "myChartIdWidgetDirectExpensesTrendAnalysis" ) )  FusionCharts( "myChartIdWidgetDirectExpensesTrendAnalysis" ).dispose();
	 		var myChartIdWidgetDirectExpensesTrendAnalysis = new FusionCharts( "FusionCharts/StackedColumn3D.swf",  "myChartIdWidgetDirectExpensesTrendAnalysis", "100%", "100%", "0", "0");
	 		myChartIdWidgetDirectExpensesTrendAnalysis.setXMLData(pref);
	 		myChartIdWidgetDirectExpensesTrendAnalysis.render("panel"+level+"_content");
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		}else{		
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetDirectExpensesTrendAnalysis.html?'+queryString,
				  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				  success: function(output) {
				   if(document.getElementById('item'+level+'').style.visibility=="visible"){
					 if(output.trim()!="" && output.trim()!="0"){
				 		FusionCharts.setCurrentRenderer('javascript');
				 		if  ( FusionCharts( "myChartIdWidgetDirectExpensesTrendAnalysis" ) )  FusionCharts( "myChartIdWidgetDirectExpensesTrendAnalysis" ).dispose();
				 		var myChartIdWidgetDirectExpensesTrendAnalysis = new FusionCharts( "FusionCharts/StackedColumn3D.swf",  "myChartIdWidgetDirectExpensesTrendAnalysis", "100%", "100%", "0", "0");
				 		myChartIdWidgetDirectExpensesTrendAnalysis.setXMLData(output);
				 		myChartIdWidgetDirectExpensesTrendAnalysis.render("panel"+level+"_content");
						$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
				 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				      }else{
				 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
					}
				  }
			});
	 	}
	}

	function WidgetDepositTrendAnalysis(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		
		var queryString='';
		queryString=queryString+'reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			FusionCharts.setCurrentRenderer('javascript');
	 		if  ( FusionCharts( "myChartIdWidgetDepositTrendAnalysis" ) )  FusionCharts( "myChartIdWidgetDepositTrendAnalysis" ).dispose();
	 		var myChartIdWidgetDepositTrendAnalysis = new FusionCharts( "FusionCharts/MSColumn3D.swf",  "myChartIdWidgetDepositTrendAnalysis", "100%", "100%", "0", "0" );
	 		myChartIdWidgetDepositTrendAnalysis.setXMLData(pref);
	 		myChartIdWidgetDepositTrendAnalysis.render("panel"+level+"_content");
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		}else{		
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetDepositTrendAnalysis.html?'+queryString,
				  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				  success: function(output) {
					if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 	 if(output.trim()!="" && output.trim()!="0"){
				 		FusionCharts.setCurrentRenderer('javascript');
				 		if  ( FusionCharts( "myChartIdWidgetDepositTrendAnalysis" ) )  FusionCharts( "myChartIdWidgetDepositTrendAnalysis" ).dispose();
				 		var myChartIdWidgetDepositTrendAnalysis = new FusionCharts( "FusionCharts/MSColumn3D.swf",  "myChartIdWidgetDepositTrendAnalysis", "100%", "100%", "0", "0" );
				 		myChartIdWidgetDepositTrendAnalysis.setXMLData(output);
				 		myChartIdWidgetDepositTrendAnalysis.render("panel"+level+"_content");
						$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
				 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				      }else{
				 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
					}
				  }
			});
		}
	}		

	function WidgetRevenueTrendActualVsBudget(level,name,method,pref,date,scaling){

		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			FusionCharts.setCurrentRenderer('javascript');
	 		if  ( FusionCharts( "myChartIdWidgetRevenueTrendAnalysisActualVsBudget" ) )  FusionCharts( "myChartIdWidgetRevenueTrendAnalysisActualVsBudget" ).dispose();
	 		var myChartIdWidgetRevenueTrendAnalysisActualVsBudget = new FusionCharts( "FusionCharts/MSColumn3D.swf",  "myChartIdWidgetRevenueTrendAnalysisActualVsBudget", "100%", "100%", "0", "0" );
	 		myChartIdWidgetRevenueTrendAnalysisActualVsBudget.setXMLData(pref);
	 		myChartIdWidgetRevenueTrendAnalysisActualVsBudget.render("panel"+level+"_content");
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		}else{
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetRevenueTrendActualVsBudget.html?'+queryString,
				  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				  success: function(output) {
					if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 	 if(output.trim()!="" && output.trim()!="0"){
				 		FusionCharts.setCurrentRenderer('javascript');
				 		if  ( FusionCharts( "myChartIdWidgetRevenueTrendAnalysisActualVsBudget" ) )  FusionCharts( "myChartIdWidgetRevenueTrendAnalysisActualVsBudget" ).dispose();
				 		var myChartIdWidgetRevenueTrendAnalysisActualVsBudget = new FusionCharts( "FusionCharts/MSColumn3D.swf",  "myChartIdWidgetRevenueTrendAnalysisActualVsBudget", "100%", "100%", "0", "0" );
				 		myChartIdWidgetRevenueTrendAnalysisActualVsBudget.setXMLData(output);
				 		myChartIdWidgetRevenueTrendAnalysisActualVsBudget.render("panel"+level+"_content");
						$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
				 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				      }else{
				 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
					}
				  }
			});
		}
	}	

	function WidgetRevenueVsExpenseTrendAnalysis(level,name,method,pref,date,scaling){

		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			FusionCharts.setCurrentRenderer('javascript');
	 		if  ( FusionCharts( "myChartIdWidgetRevenueVsExpenseTrendAnalysis" ) )  FusionCharts( "myChartIdWidgetRevenueVsExpenseTrendAnalysis" ).dispose();
	 		var myChartIdWidgetRevenueVsExpenseTrendAnalysis = new FusionCharts( "FusionCharts/MSColumn3D.swf",  "myChartIdWidgetRevenueVsExpenseTrendAnalysis", "100%", "100%", "0", "0" );
	 		myChartIdWidgetRevenueVsExpenseTrendAnalysis.setXMLData(pref);
	 		myChartIdWidgetRevenueVsExpenseTrendAnalysis.render("panel"+level+"_content");
			$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		}else{	
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetRevenueVsExpenseTrendAnalysis.html?'+queryString,
				  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				 success: function(output) {
				  if(document.getElementById('item'+level+'').style.visibility=="visible"){
					 if(output.trim()!="" && output.trim()!="0"){
				 		FusionCharts.setCurrentRenderer('javascript');
				 		if  ( FusionCharts( "myChartIdWidgetRevenueVsExpenseTrendAnalysis" ) )  FusionCharts( "myChartIdWidgetRevenueVsExpenseTrendAnalysis" ).dispose();
				 		var myChartIdWidgetRevenueVsExpenseTrendAnalysis = new FusionCharts( "FusionCharts/MSColumn3D.swf",  "myChartIdWidgetRevenueVsExpenseTrendAnalysis", "100%", "100%", "0", "0" );
				 		myChartIdWidgetRevenueVsExpenseTrendAnalysis.setXMLData(output);
				 		myChartIdWidgetRevenueVsExpenseTrendAnalysis.render("panel"+level+"_content");
						$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
				 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
					    }else{
				 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
					}
				  }
			});
	 	}
	}	
	
	function WidgetEfficiencyRatio(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;

		if(pref.trim() != null && pref.trim() != '' && pref.trim() != "0" && pref.trim()!="null" && pref.trim()!=null){
			 var outputcon=pref.split("@-:@");
		 	 var leftpan=outputcon[0];
		 	 var rightpan=outputcon[1];
		 	 var centerpan=outputcon[2];
		 	 var ratio1=outputcon[3];
		 	 var ratio2=outputcon[4];
		 	 var ratio3=outputcon[5];

		 	$('#panel'+level+'_content').html('');
	 	 	$('#panel'+level+'_content').append("<div id='dddd'><div class='Capital' id='leftpancontentEfficiencyRatio'></div><div class='Capital' id='rightpancontentEfficiencyRatio'></div><div class='Capital' id='centerpancontentEfficiencyRatio'></div>");
	 	 	$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
	 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());

	 		FusionCharts.setCurrentRenderer('javascript');
	 		if  ( FusionCharts( "myHLChartIdleftpancontent" ) )  FusionCharts( "myHLChartIdleftpancontent" ).dispose();
	 		var myHLChartIdleftpancontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdleftpancontent", "400", "90", "0", "1" );
	 		
	 		myHLChartIdleftpancontent.setXMLData(leftpan);
	 		myHLChartIdleftpancontent.render("leftpancontentEfficiencyRatio");
	 		if(leftpan!="" || leftpan!=null){
			 	var src = "<div id='dispText' ><message:message code='returnOnAsset'/>: <span style='color:red;'>"+ratio1+"%</span></div>";
		 		$(src).insertBefore('#myHLChartIdleftpancontent');
	 		}

	 		if  ( FusionCharts( "myHLChartIdrightpancontent" ) )  FusionCharts( "myHLChartIdrightpancontent" ).dispose();
	 		var myHLChartIdrightpancontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdrightpancontent", "400", "90", "0", "1" );
	 		myHLChartIdrightpancontent.setXMLData(rightpan);
	 		myHLChartIdrightpancontent.render("rightpancontentEfficiencyRatio");
	 		if(rightpan!="" || rightpan!=null){
			 	var src = "<div id='dispText'><message:message code='loanDepositRatio'/>: <span style='color:red;'>"+ratio3+"%</span></div>";
		 		$(src).insertBefore('#myHLChartIdrightpancontent');
		 	}

	 		if  ( FusionCharts( "myHLChartIdcenterpancontent" ) )  FusionCharts( "myHLChartIdcenterpancontent" ).dispose();
			var myHLChartIdcenterpancontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdcenterpancontent", "400", "90", "0", "1" );
	 		myHLChartIdcenterpancontent.setXMLData(centerpan);
	 		myHLChartIdcenterpancontent.render("centerpancontentEfficiencyRatio");
	 		if(centerpan!="" || centerpan!=null){
			 	var src = "<div id='dispText'><message:message code='efficiencyRatio'/>: <span style='color:red;'>"+ratio2+"%</span></div>";
		 		$(src).insertBefore('#myHLChartIdcenterpancontent');
		 	}
		 	
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	 	
	 }else{		
		    $('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetEfficiencyRatio.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 if(output.trim()!="" && output.trim()!="0" && output.trim()!="null" && output.trim()!=null){
			 		 var outputcon=output.split("@-:@");
				 	 var leftpan=outputcon[0];
				 	 var rightpan=outputcon[1];
				 	 var centerpan=outputcon[2];
				 	 var ratio1=outputcon[3];
				 	 var ratio2=outputcon[4];
				 	 var ratio3=outputcon[5];
	
				 	$('#panel'+level+'_content').html('');
			 	 	$('#panel'+level+'_content').append("<div id='dddd'><div  class='Capital' id='leftpancontentEfficiencyRatio'></div><div  class='Capital' id='rightpancontentEfficiencyRatio'></div><div  class='Capital' id='centerpancontentEfficiencyRatio'></div>");
			 	 	$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
			 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
	
			 		FusionCharts.setCurrentRenderer('javascript');
			 		if  ( FusionCharts( "myHLChartIdleftpancontent" ) )  FusionCharts( "myHLChartIdleftpancontent" ).dispose();
			 		var myHLChartIdleftpancontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdleftpancontent", "400", "90", "0", "1" );
			 		
			 		myHLChartIdleftpancontent.setXMLData(leftpan);
			 		myHLChartIdleftpancontent.render("leftpancontentEfficiencyRatio");
			 		if(leftpan!="" || leftpan!=null){
					 	var src = "<div id='dispText' ><message:message code='returnOnAsset'/>: <span style='color:red;'>"+ratio1+"%</span></div>";
				 		$(src).insertBefore('#myHLChartIdleftpancontent');
			 		}
	
			 		if  ( FusionCharts( "myHLChartIdrightpancontent" ) )  FusionCharts( "myHLChartIdrightpancontent" ).dispose();
			 		var myHLChartIdrightpancontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdrightpancontent", "400", "90", "0", "1" );
			 		myHLChartIdrightpancontent.setXMLData(rightpan);
			 		myHLChartIdrightpancontent.render("rightpancontentEfficiencyRatio");
			 		if(rightpan!="" || rightpan!=null){
					 	var src = "<div id='dispText'><message:message code='loanDepositRatio'/>: <span style='color:red;'>"+ratio3+"%</span></div>";
				 		$(src).insertBefore('#myHLChartIdrightpancontent');
				 	}
	
			 		if  ( FusionCharts( "myHLChartIdcenterpancontent" ) )  FusionCharts( "myHLChartIdcenterpancontent" ).dispose();
					var myHLChartIdcenterpancontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdcenterpancontent", "400", "90", "0", "1" );
			 		myHLChartIdcenterpancontent.setXMLData(centerpan);
			 		myHLChartIdcenterpancontent.render("centerpancontentEfficiencyRatio");
			 		if(centerpan!="" || centerpan!=null){
					 	var src = "<div id='dispText'><message:message code='efficiencyRatio'/>: <span style='color:red;'>"+ratio2+"%</span></div>";
				 		$(src).insertBefore('#myHLChartIdcenterpancontent');
				 	}
				 	
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				   }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
			  }
			});
		 }
	}

	function WidgetGrowthRatios(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;

		if(pref.trim() != null && pref.trim() != '' && pref.trim() != "0" && pref.trim()!="null" && pref.trim()!=null){
			 var outputcon=pref.split("@-:@");
		 	 var leftpan=outputcon[0];
		 	 var rightpan=outputcon[1];
		 	 var centerpan=outputcon[2];
		 	 var ratio1=outputcon[3];
		 	 var ratio2=outputcon[4];
		 	 var ratio3=outputcon[5];

		 	$('#panel'+level+'_content').html('');
	 	 	$('#panel'+level+'_content').append("<div id='dddd'><div class='Capital' id='leftpancontentGrowthRatios'></div><div class='Capital' id='rightpancontentGrowthRatios'></div><div class='Capital' id='centerpancontentGrowthRatios'></div>");
	 	 	$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
	 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());

	 		FusionCharts.setCurrentRenderer('javascript');
	 		if  ( FusionCharts( "myHLChartIdleftpanGrowthRatiocontent" ) )  FusionCharts( "myHLChartIdleftpanGrowthRatiocontent" ).dispose();
	 		var myHLChartIdleftpanGrowthRatiocontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdleftpanGrowthRatiocontent", "400", "90", "0", "1" );
	 		
	 		myHLChartIdleftpanGrowthRatiocontent.setXMLData(leftpan);
	 		myHLChartIdleftpanGrowthRatiocontent.render("leftpancontentGrowthRatios");
	 		if(leftpan!="" || leftpan!=null){
			 	var src = "<div id='dispText' ><message:message code='returnOnAsset'/>: <span style='color:red;'>"+ratio1+"%</span></div>";
		 		$(src).insertBefore('#myHLChartIdleftpanGrowthRatiocontent');
	 		}

	 		if  ( FusionCharts( "myHLChartIdrightpanGrowthRatiocontent" ) )  FusionCharts( "myHLChartIdrightpanGrowthRatiocontent" ).dispose();
	 		var myHLChartIdrightpanGrowthRatiocontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdrightpanGrowthRatiocontent", "400", "90", "0", "1" );
	 		myHLChartIdrightpanGrowthRatiocontent.setXMLData(rightpan);
	 		myHLChartIdrightpanGrowthRatiocontent.render("rightpancontentGrowthRatios");
	 		if(rightpan!="" || rightpan!=null){
			 	var src = "<div id='dispText'><message:message code='loanDepositRatio'/>: <span style='color:red;'>"+ratio3+"%</span></div>";
		 		$(src).insertBefore('#myHLChartIdrightpanGrowthRatiocontent');
		 	}

	 		if  ( FusionCharts( "myHLChartIdcenterpanGrowthRatiocontent" ) )  FusionCharts( "myHLChartIdcenterpanGrowthRatiocontent" ).dispose();
			var myHLChartIdcenterpanGrowthRatiocontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdcenterpanGrowthRatiocontent", "400", "90", "0", "1" );
	 		myHLChartIdcenterpanGrowthRatiocontent.setXMLData(centerpan);
	 		myHLChartIdcenterpanGrowthRatiocontent.render("centerpancontentGrowthRatios");
	 		if(centerpan!="" || centerpan!=null){
			 	var src = "<div id='dispText'>Growth Ratio: <span style='color:red;'>"+ratio2+"%</span></div>";
		 		$(src).insertBefore('#myHLChartIdcenterpanGrowthRatiocontent');
		 	}
		 	
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	 	
	 }else{		
		    $('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetGrowthRatios.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 if(output.trim()!="" && output.trim()!="0" && output.trim()!="null" && output.trim()!=null){
			 		 var outputcon=output.split("@-:@");
				 	 var leftpan=outputcon[0];
				 	 var rightpan=outputcon[1];
				 	 var centerpan=outputcon[2];
				 	 var ratio1=outputcon[3];
				 	 var ratio2=outputcon[4];
				 	 var ratio3=outputcon[5];
	
				 	$('#panel'+level+'_content').html('');
			 	 	$('#panel'+level+'_content').append("<div id='dddd'><div  class='Capital' id='leftpancontentGrowthRatios'></div><div  class='Capital' id='rightpancontentGrowthRatios'></div><div  class='Capital' id='centerpancontentGrowthRatios'></div>");
			 	 	$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
			 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
	
			 		FusionCharts.setCurrentRenderer('javascript');
			 		if  ( FusionCharts( "myHLChartIdleftpanGrowthRatiocontent" ) )  FusionCharts( "myHLChartIdleftpanGrowthRatiocontent" ).dispose();
			 		var myHLChartIdleftpanGrowthRatiocontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdleftpanGrowthRatiocontent", "400", "90", "0", "1" );
			 		
			 		myHLChartIdleftpanGrowthRatiocontent.setXMLData(leftpan);
			 		myHLChartIdleftpanGrowthRatiocontent.render("leftpancontentGrowthRatios");
			 		if(leftpan!="" || leftpan!=null){
					 	var src = "<div id='dispText' ><message:message code='returnOnAsset'/>: <span style='color:red;'>"+ratio1+"%</span></div>";
				 		$(src).insertBefore('#myHLChartIdleftpanGrowthRatiocontent');
			 		}
	
			 		if  ( FusionCharts( "myHLChartIdrightpanGrowthRatiocontent" ) )  FusionCharts( "myHLChartIdrightpanGrowthRatiocontent" ).dispose();
			 		var myHLChartIdrightpanGrowthRatiocontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdrightpanGrowthRatiocontent", "400", "90", "0", "1" );
			 		myHLChartIdrightpanGrowthRatiocontent.setXMLData(rightpan);
			 		myHLChartIdrightpanGrowthRatiocontent.render("rightpancontentGrowthRatios");
			 		if(rightpan!="" || rightpan!=null){
					 	var src = "<div id='dispText'><message:message code='loanDepositRatio'/>: <span style='color:red;'>"+ratio3+"%</span></div>";
				 		$(src).insertBefore('#myHLChartIdrightpanGrowthRatiocontent');
				 	}
	
			 		if  ( FusionCharts( "myHLChartIdcenterpanGrowthRatiocontent" ) )  FusionCharts( "myHLChartIdcenterpanGrowthRatiocontent" ).dispose();
					var myHLChartIdcenterpanGrowthRatiocontent = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartIdcenterpanGrowthRatiocontent", "400", "90", "0", "1" );
			 		myHLChartIdcenterpanGrowthRatiocontent.setXMLData(centerpan);
			 		myHLChartIdcenterpanGrowthRatiocontent.render("centerpancontentGrowthRatios");
			 		if(centerpan!="" || centerpan!=null){
					 	var src = "<div id='dispText'>Growth Ratio: <span style='color:red;'>"+ratio2+"%</span></div>";
				 		$(src).insertBefore('#myHLChartIdcenterpanGrowthRatiocontent');
				 	}
				 	
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				   }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
				}
			  }
			});
		 }
	}
	function WidgetCapitalAdequacyRatios(level,name,method,pref,date,scaling){
		
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var promptString1 = document.getElementById('txtPromptString1').value;
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		
		if(pref.trim() != null && pref.trim() != '' && pref.trim() != "0" && pref.trim()!="null" && pref.trim()!=null){
	 		 var outputcon=pref.split("@-:@");
	 		 var leftpan=outputcon[0];
		 	 var rightpan=outputcon[2];
		 	 var centerpan=outputcon[1];
			 var ratio1=outputcon[3];
		 	 var ratio2=outputcon[4];
		 	 var ratio3=outputcon[5];
		 
		 	$('#panel'+level+'_content').html('');
	 	 	$('#panel'+level+'_content').append("<div id='dddd'><div  class='Capital' id='leftpancontentCapital'></div><div  class='Capital' id='rightpancontentCapital'></div><div  class='Capital' id='centerpancontentCapital'></div>");
	 	 	$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
	 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
	 		FusionCharts.setCurrentRenderer('javascript');
	 		
	 		if  ( FusionCharts( "myHLChartId"+level+"_1" ) )  FusionCharts( "myHLChartId"+level+"_1" ).dispose();
	 		var myHLChartId1 = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartId"+level+"_1", "400", "120", "0", "1" );
	 		myHLChartId1.setXMLData(leftpan);
	 		myHLChartId1.render("leftpancontentCapital");
	 		
	 		if(leftpan!="" || leftpan!=null){
			 	//var src = "<div id='dispText'>"+ratio1+"</div>";
		 		$(src).insertBefore('#myHLChartId1');
		 	}
		 	
	 		if  ( FusionCharts( "myHLChartId"+level+"_2" ) )  FusionCharts( "myHLChartId"+level+"_2" ).dispose();
	 		var myHLChartId2 = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartId"+level+"_2", "400", "120", "0", "1" );
	 		myHLChartId2.setXMLData(rightpan);
	 		myHLChartId2.render("rightpancontentCapital");
	 		if(rightpan!="" || rightpan!=null){
			 	var src = "<div id='dispText'>"+ratio2+"</div>";
		 		$(src).insertBefore('#myHLChartId2');
		 	}
		 	
	 		if  ( FusionCharts( "myHLChartId"+level+"_3" ) )  FusionCharts( "myHLChartId"+level+"_3" ).dispose();
	 		var myHLChartId3 = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartId"+level+"_3", "400", "120", "0", "1" );
	 		myHLChartId3.setXMLData(centerpan);
	 		myHLChartId3.render("centerpancontentCapital");
	 		if(centerpan!="" || centerpan!=null){
			 	var src = "<div id='dispText'>"+ratio3+"</div>";
		 		$(src).insertBefore('#myHLChartId3');
	 		}	
			$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	 		 
	 }else{		
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetCapitalAdequacyRatios.html?'+queryString,
		  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		  success: function(output) {
			if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 if(output.trim()!="" && output.trim()!="0" && output.trim()!="null" && output.trim()!=null){
		 		 var outputcon=output.split("@-:@");
			 	 var leftpan=outputcon[0];
			 	 var rightpan=outputcon[2];
			 	 var centerpan=outputcon[1];
				 var ratio1=outputcon[3];
			 	 var ratio2=outputcon[4];
			 	 var ratio3=outputcon[5];
			 	 
			 	$('#panel'+level+'_content').html('');
		 	 	$('#panel'+level+'_content').append("<div id='dddd'><div  class='Capital'  id='leftpancontentCapital'></div><div  class='Capital'  id='rightpancontentCapital'></div><div class='Capital' id='centerpancontentCapital'></div>");
		 	 	$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		FusionCharts.setCurrentRenderer('javascript');
		 		
		 		if  ( FusionCharts( "myHLChartId"+level+"_1" ) )  FusionCharts( "myHLChartId"+level+"_1" ).dispose();
		 		var myHLChartId1 = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartId"+level+"_1", "400", "110", "0", "1" );
		 		myHLChartId1.setXMLData(leftpan);
		 		myHLChartId1.render("leftpancontentCapital");
		 		
		 		if(leftpan!="" || leftpan!=null){
				 	//var src = "<div id='dispText'>"+ratio1+"</div>";
			 		$(src).insertBefore('#myHLChartId1');
			 	}
			 	
		 		if  ( FusionCharts( "myHLChartId"+level+"_2" ) )  FusionCharts( "myHLChartId"+level+"_2" ).dispose();
		 		var myHLChartId2 = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartId"+level+"_2", "400", "110", "0", "1" );
		 		myHLChartId2.setXMLData(rightpan);
		 		myHLChartId2.render("rightpancontentCapital");
		 		if(rightpan!="" || rightpan!=null){
				 	var src = "<div id='dispText'>"+ratio2+"</div>";
			 		$(src).insertBefore('#myHLChartId2');
			 	}
			 	
		 		if  ( FusionCharts( "myHLChartId"+level+"_3" ) )  FusionCharts( "myHLChartId"+level+"_3" ).dispose();
		 		var myHLChartId3 = new FusionCharts( "FusionCharts/HLinearGauge.swf",  "myHLChartId"+level+"_3", "400", "110", "0", "1" );
		 		myHLChartId3.setXMLData(centerpan);
		 		myHLChartId3.render("centerpancontentCapital");
		 		if(centerpan!="" || centerpan!=null){
				 	var src = "<div id='dispText'>"+ratio3+"</div>";
			 		$(src).insertBefore('#myHLChartId3');
		 		}	
				$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
			  }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
			}
		  }
		});
	 }
	}	
	
	function saveReport(){

		document.getElementById('dialog').style.display='block';
		document.getElementById('dialog_overlay').style.display='block';
		$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');

		  var count = 0;
	      var rep = [];
		  for (var i = 1; i <= 5; i++)
		    {
			    document.getElementById('txtReportId'+i+'').value = "";
			  if (document.getElementById('item'+i+'').style.visibility == 'visible'){
			  count++;
			    var repid= $('#item'+i+' > .widget-head > .ui-link').attr('id');
				  if(repid=="" || repid===undefined){
				  }else{
					document.getElementById('txtReportId'+i+'').value = "";
				  	document.getElementById('txtReportId'+i+'').value = repid;
				  }
		    	}
		    } 
		  document.getElementById('txtWidgetCount').value=count;
		  var mydata = $("form#frm_widget").serialize();
	      ajx_req1= $.ajax({
            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
            url: 'saveWidgets.html',
            data: mydata,
            async:false,
            success: function(response, textStatus, xhr) {
			 	    var el = document.createElement( 'div' );
					 el.innerHTML = response;

		      if($(el).find('#resultsuccess').length=="1"){
            	if($(el).find('#resultsuccess').val()!=""){
            		$.msgBox({
    				    title:"<message:message code='success' javaScriptEscape='true'/>",
        			    content:$(el).find('#resultsuccess').val()
        			});
        		}
		      }else{
	            if($(el).find('#resulterror').val()!=""){
	            	$.msgBox({
					    title:"<message:message code='error' javaScriptEscape='true'/>",
	    			    content:$(el).find('#resulterror').val(),
	    			    type:"<message:message code='error' javaScriptEscape='true'/>",
	    			});
			    }
              }
            	//$('#dialog').html(response);
               	document.getElementById('dialog').style.display='none';
		 		document.getElementById('dialog_overlay').style.display='none';
            },
            error: function(xhr, textStatus, errorThrown) {
            	document.getElementById('dialog').style.display='none';
		 		document.getElementById('dialog_overlay').style.display='none';
		 	}
        });
	}

	$(function () {
		$('#sortable div.panel,#side-menu ul li').draggable({
	        containment: "#sortable",
	        snap: true,
	        snapMode: 'inner',
	        snapTolerance: 32,
	    	placeholder: 'placeholder',
			forcePlaceholderSize: true,
	        revert: 'invalid',
	        helper: function(ev, ui) {
		      	var dragid=$(this).attr('id');
			    sessionStorage.setItem("dragid",dragid);
		        var heightflag=$("#side-menu ul li#"+dragid+"").attr('data-height');
			    sessionStorage.setItem("heightflag",heightflag);
		        var widthflag=$("#side-menu ul li#"+dragid+"").attr('data-width');
			    sessionStorage.setItem("widthflag",widthflag);
			    var methodname=$("#side-menu ul li#"+dragid+"").attr('data-description');
			    sessionStorage.setItem("methodname",methodname);
			    var methodtitle=$("#side-menu ul li#"+dragid+"").attr('data-title');
			    sessionStorage.setItem("methodtitle",methodtitle);
			    var widgetid=$("#side-menu ul li#"+dragid+"").attr('data-id');
			    sessionStorage.setItem("widgetid",widgetid);
			    var widgetname=$("#side-menu ul li#"+dragid+"").attr('data-date');
			    sessionStorage.setItem("widgetname",widgetname);
			    var methoddate=$("#side-menu ul li#"+dragid+"").attr('data-date');
			    sessionStorage.setItem("methoddate",widgetname);
			    var methoddesc=$("#side-menu ul li#"+dragid+"").attr('data-procedure');
			    sessionStorage.setItem("methoddesc",methoddesc);
			    var displaytype=$("#side-menu ul li#"+dragid+"").attr('data-displaytype');
			    sessionStorage.setItem("displaytype",displaytype);
			    var methodscaling=$("#side-menu ul li#"+dragid+"").attr('data-scalingfactor');
			    sessionStorage.setItem("methodscaling",methodscaling);
			    
			    if(dragid=='item1' || dragid=='item2' || dragid=='item3' || dragid=='item4' || dragid=='item5'){
		      		return $(this).clone();
		      	}else{
    				return '<img id="dark" src="images/'+methodname+'.png">';
		      	}
	  	   }
		});
	    
	    $( "#sortable div.panel" ).draggable({ handle: ".widget-head",cursor: 'move' });
	    $( "#side-menu ul li" ).draggable({ handle: ".leftmenu",cursor: 'move' });

	    
	$('#sortable div.panel,#side-menu ul li').droppable({
	   // snapTolerance: 32,
	    //  hoverClass: 'highlight',
	      // tolerance: 'touch',
	     revert: 'invalid',
	      greedy : true,
	      drop: function (event, ui) {
	    	  var _drop = $(this), 
	           _drag = $(ui.draggable),
	           _dropChildren = _drop.children(), //original drop children
	           _dragChilden = _drag.children(); //original drag children

	           var el = document.createElement( 'div' );
					 el.innerHTML = _drag.html();
						 
		   	   var clid = $(el).find('.leftmenu').attr('id');
		       var dragid=$(ui.draggable).attr('id');
	           var dropid=$(this).attr('id');
			   var dropidlevel=dropid.slice(-1); 
	           var dragidlevel=dragid.slice(-1); 
				
	           var heightflag=$("#side-menu ul li#"+dragid+"").attr('data-height');
	           var widthflag=$("#side-menu ul li#"+dragid+"").attr('data-width');
		       var methodname=$("#side-menu ul li#"+dragid+"").attr('data-description');
		       var methodtitle=$("#side-menu ul li#"+dragid+"").attr('data-title');
		       var widgetid=$("#side-menu ul li#"+dragid+"").attr('data-id');
		       var methoddate=$("#side-menu ul li#"+dragid+"").attr('data-date');
		       var widgetname=$("#side-menu ul li#"+dragid+"").attr('data-date');
		       var methoddesc=$("#side-menu ul li#"+dragid+"").attr('data-procedure');
			    var displaytype=$("#side-menu ul li#"+dragid+"").attr('data-displaytype');
			    var methodscaling=$("#side-menu ul li#"+dragid+"").attr('data-scalingfactor');
	    	  // eval("clearInterval(nIntervId"+dropidlevel+")");

		       /*Drag within the left panel*/
			    if(dropid!="item1" && dropid!="item2" && dropid!="item3" && dropid!="item4" && dropid!="item5")
				{
					return false;
			    }

			    if(clid == "" || clid=== 'undefined' || clid== 'undefined' || clid== null){
		    		 /*Drag and Drop in Double Width Widget - Return */
					if((dragid=="item1" || dragid=="item2" || dragid=="item3" || dragid=="item4") && (dropid=="item5")){
						 $("#sortable div.panel").draggable({ revert: true });
						 return false;
					}
					if((dropid=="item1" || dropid=="item2" || dropid=="item3" || dropid=="item4") && (dragid=="item5")){
						 $("#sortable div.panel").draggable({ revert: true });
						 return false;
					}
					
					if((dragid=="item1" || dragid=="item2" || dragid=="item3" || dragid=="item4") && (dropid=="item1" || dropid=="item2" || dropid=="item3" || dropid=="item4")){
						var dropidheightflag=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag');
						var dropidwidthflag=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag');
						var dropidmethodname=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname');
						var dropidmethodtitle=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle');
						var dropidmethoddate=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate');
						var dropidmethodscaling=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling');
						
						var dragidheightflag=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetheightflag');
						var dragidwidthflag=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetwidthflag');
						var dragidmethodname=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodname');
						var dragidmethodtitle=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle');
						var dragidmethoddate=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethoddate');
						var dragidmethodscaling=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling');

						var myHeight=window.innerHeight;
			   			var minusHeight=myHeight-135;
			   			var target=minusHeight/3;
			   			var sep=target*65/100;
			   			var assignsep=(target-sep)/2;
			   			var assignscroll=target+assignsep-60;
			   			var widgetItemHeight=target+assignsep;
			   			var widgetPanelHeight=target+assignsep-35;

					   /*Rekha -Sort*/
					   if(dragidheightflag=="Y" && dropidwidthflag=="Y"){
					   		$("#sortable div.panel").draggable({ revert: true });
						   	return false;
					   }
					   if(dragidwidthflag=="N" && dropidwidthflag=="Y"){
					   		$("#sortable div.panel").draggable({ revert: true });
						   	return false;
					   }else if(dragidwidthflag=="Y" && ((dropidwidthflag===undefined) || (dropidwidthflag==""))){
					   		$('#item'+dropidlevel+'').css('width','calc(97.4% + 10px)');
						   	if(dragidlevel=="3"){
						   			var mt=$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle');
								    var mn=$('#panel3_header > a.ui-link').attr('data-widgetmethodname');
								    var date=$('#panel3_header > a.ui-link').attr('data-widgetmethoddate');
								    var scaling=$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling');
								    
								    $('#panel1_header > a.ui-link').attr('data-widgetheightflag',$('#panel3_header > a.ui-link').attr('data-widgetheightflag'));
								    $('#panel1_header > a.ui-link').attr('data-widgetwidthflag',$('#panel3_header > a.ui-link').attr('data-widgetwidthflag'));
									$('#panel1_header > a.ui-link').attr('data-widgetmethodname',$('#panel3_header > a.ui-link').attr('data-widgetmethodname'));
									$('#panel1_header > a.ui-link').attr('data-widgetmethodtitle',$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle'));
									$('#panel1_header > a.ui-link').attr('data-widgetmethoddate',$('#panel3_header > a.ui-link').attr('data-widgetmethoddate'));
									$('#panel1_header > a.ui-link').attr('data-widgetmethodscaling',$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling'));
									$('#panel1_header > a.ui-link').attr('id',$('#panel3_header > a.ui-link').attr('id'));
										
								    $('#panel3_header > a.ui-link').attr('data-widgetheightflag','');
								    $('#panel3_header > a.ui-link').attr('data-widgetwidthflag','');
									$('#panel3_header > a.ui-link').attr('data-widgetmethodname','');
									$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle','');
									$('#panel3_header > a.ui-link').attr('data-widgetmethoddate','');
									$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling','');
									$('#panel3_header > a.ui-link').removeAttr('id');
									$('.panel3_content').text('');
									$('.panel3_datecontent').text('');
									$('.panel3_scaling').text('');
									$('#panel3_content').text('');
									$('.panel3_content').text('Widget3');	
							 	 	document.getElementById('panel3_content').innerHTML ="";
							 	 	eval("Widget"+mn+"(1,'"+mt+"','"+mn+"','','"+date+"','"+scaling+"')");
						   	
						   	 	    var con2=$('#panel2_content').html();
									if(stringHasValue(con2)){
										document.getElementById('item2').style.visibility='hidden';
									    document.getElementById('item2').style.display='block';
									    	$('#item3').css('width','48.7%');
											var mt=$('#panel2_header > a.ui-link').attr('data-widgetmethodtitle');
										    var mn=$('#panel2_header > a.ui-link').attr('data-widgetmethodname');
										    var date=$('#panel2_header > a.ui-link').attr('data-widgetmethoddate');
										    var scaling=$('#panel2_header > a.ui-link').attr('data-widgetmethodscaling');
										    
										    $('#panel3_header > a.ui-link').attr('data-widgetheightflag',$('#panel2_header > a.ui-link').attr('data-widgetheightflag'));
										    $('#panel3_header > a.ui-link').attr('data-widgetwidthflag',$('#panel2_header > a.ui-link').attr('data-widgetwidthflag'));
											$('#panel3_header > a.ui-link').attr('data-widgetmethodname',$('#panel2_header > a.ui-link').attr('data-widgetmethodname'));
											$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle',$('#panel2_header > a.ui-link').attr('data-widgetmethodtitle'));
											$('#panel3_header > a.ui-link').attr('data-widgetmethoddate',$('#panel2_header > a.ui-link').attr('data-widgetmethoddate'));
											$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling',$('#panel2_header > a.ui-link').attr('data-widgetmethodscaling'));
											$('#panel3_header > a.ui-link').attr('id',$('#panel2_header > a.ui-link').attr('id'));
												
										    $('#panel2_header > a.ui-link').attr('data-widgetheightflag','');
										    $('#panel2_header > a.ui-link').attr('data-widgetwidthflag','');
											$('#panel2_header > a.ui-link').attr('data-widgetmethodname','');
											$('#panel2_header > a.ui-link').attr('data-widgetmethodtitle','');
											$('#panel2_header > a.ui-link').attr('data-widgetmethoddate','');
											$('#panel2_header > a.ui-link').attr('data-widgetmethodscaling','');
											$('#panel2_header > a.ui-link').removeAttr('id');
											$('.panel2_content').text('');
											$('.panel2_datecontent').text('');
											$('.panel2_scaling').text('');
											$('#panel2_content').text('');
											$('.panel2_content').text('Widget2');	
									 	 	document.getElementById('panel2_content').innerHTML ="";
									 	 	eval("Widget"+mn+"(3,'"+mt+"','"+mn+"','','"+date+"')");
									}
						   	}
						   	if(dragidlevel=="1"){
						   			$('#item3').css('width','calc(97.4% + 10px)');
									var mt=$('#panel1_header > a.ui-link').attr('data-widgetmethodtitle');
								    var mn=$('#panel1_header > a.ui-link').attr('data-widgetmethodname');
								    var date=$('#panel1_header > a.ui-link').attr('data-widgetmethoddate');
								    var scaling=$('#panel1_header > a.ui-link').attr('data-widgetmethodscaling');
								    $('#panel3_header > a.ui-link').attr('data-widgetheightflag',$('#panel1_header > a.ui-link').attr('data-widgetheightflag'));
								    $('#panel3_header > a.ui-link').attr('data-widgetwidthflag',$('#panel1_header > a.ui-link').attr('data-widgetwidthflag'));
									$('#panel3_header > a.ui-link').attr('data-widgetmethodname',$('#panel1_header > a.ui-link').attr('data-widgetmethodname'));
									$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle',$('#panel1_header > a.ui-link').attr('data-widgetmethodtitle'));
									$('#panel3_header > a.ui-link').attr('data-widgetmethoddate',$('#panel1_header > a.ui-link').attr('data-widgetmethoddate'));
									$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling',$('#panel1_header > a.ui-link').attr('data-widgetmethodscaling'));
									$('#panel3_header > a.ui-link').attr('id',$('#panel1_header > a.ui-link').attr('id'));
										
									document.getElementById('item4').style.visibility='hidden';
									document.getElementById('item4').style.display='block';
								    $('#panel1_header > a.ui-link').attr('data-widgetheightflag','');
								    $('#panel1_header > a.ui-link').attr('data-widgetwidthflag','');
									$('#panel1_header > a.ui-link').attr('data-widgetmethodname','');
									$('#panel1_header > a.ui-link').attr('data-widgetmethodtitle','');
									$('#panel1_header > a.ui-link').attr('data-widgetmethoddate','');
									$('#panel1_header > a.ui-link').attr('data-widgetmethodscaling','');
									$('#panel1_header > a.ui-link').removeAttr('id');
									$('.panel1_content').text('');
									$('.panel1_datecontent').text('');
									$('.panel1_scaling').text('');
									$('#panel1_content').text('');
									$('.panel1_content').text('Widget1');	
							 	 	document.getElementById('panel1_content').innerHTML ="";
							 	 	eval("Widget"+mn+"(3,'"+mt+"','"+mn+"','','"+date+"','"+scaling+"')");
						   	
						   			$('#item1').css('width','48.7%');
						   			var mt=$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle');
								    var mn=$('#panel4_header > a.ui-link').attr('data-widgetmethodname');
								    var date=$('#panel4_header > a.ui-link').attr('data-widgetmethoddate');
								    var scaling=$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling');
								    $('#panel1_header > a.ui-link').attr('data-widgetheightflag',$('#panel4_header > a.ui-link').attr('data-widgetheightflag'));
								    $('#panel1_header > a.ui-link').attr('data-widgetwidthflag',$('#panel4_header > a.ui-link').attr('data-widgetwidthflag'));
									$('#panel1_header > a.ui-link').attr('data-widgetmethodname',$('#panel4_header > a.ui-link').attr('data-widgetmethodname'));
									$('#panel1_header > a.ui-link').attr('data-widgetmethodtitle',$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle'));
									$('#panel1_header > a.ui-link').attr('data-widgetmethoddate',$('#panel4_header > a.ui-link').attr('data-widgetmethoddate'));
									$('#panel1_header > a.ui-link').attr('data-widgetmethodscaling',$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling'));
									$('#panel1_header > a.ui-link').attr('id',$('#panel4_header > a.ui-link').attr('id'));
										
								    $('#panel4_header > a.ui-link').attr('data-widgetheightflag','');
								    $('#panel4_header > a.ui-link').attr('data-widgetwidthflag','');
									$('#panel4_header > a.ui-link').attr('data-widgetmethodname','');
									$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle','');
									$('#panel4_header > a.ui-link').attr('data-widgetmethoddate','');
									$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling','');
									$('#panel4_header > a.ui-link').removeAttr('id');
									$('.panel4_content').text('');
									$('.panel4_datecontent').text('');
									$('.panel4_scaling').text('');
									$('#panel4_content').text('');
									$('.panel4_content').text('Widget4');	
							 	 	document.getElementById('panel4_content').innerHTML ="";
							 	 	eval("Widget"+mn+"(1,'"+mt+"','"+mn+"','','"+date+"','"+scaling+"')");
						   	}
						    
						   	return false;
					   }else if(dragidwidthflag=="Y" && dropidwidthflag=="N"){
					   				$('#item'+dropidlevel+'').css('width','calc(97.4% + 10px)');
					   				$('#item'+dragidlevel+'').css('width','48.7%');
					   				
									if(dropid=="item3"){
										dropidlevel="3";
										dropid="item3";
								     	document.getElementById('item3').style.visibility='visible';
										document.getElementById('item3').style.display='block';
									    document.getElementById('item4').style.visibility='hidden';
									    document.getElementById('item4').style.display='none';
									    var con2=$('#panel2_content').html();
									    	if(!stringHasValue(con2)){
									    		 document.getElementById('item2').style.display='block';
									    	}
								 	 		
										var dropidheightflag=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag');
										var dropidwidthflag=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag');
										var dropidmethodname=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname');
										var dropidmethodtitle=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle');
										var dropidmethoddate=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate');
										var dropidmethodscaling=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling');
										var dropidwidgetid=$('#panel'+dropidlevel+'_header > a.ui-link').attr('id');
										var dropidcontent=$('#panel'+dropidlevel+'_content').html();
										var dropidheadcontent=$('.panel'+dropidlevel+'_content').html();
										
										var dragidheightflag=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetheightflag');
										var dragidwidthflag=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetwidthflag');
										var dragidmethodname=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodname');
										var dragidmethodtitle=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle');
										var dragidmethoddate=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethoddate');
										var dragidmethodscaling=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling');
										var dragidwidgetid=$('#panel'+dragidlevel+'_header > a.ui-link').attr('id');
										var dragidcontent=$('#panel'+dragidlevel+'_content').html();
										var dragidheadcontent=$('.panel'+dragidlevel+'_content').html();
			
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetheightflag',dropidheightflag);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetwidthflag',dropidwidthflag);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodname',dropidmethodname);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle',dropidmethodtitle);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethoddate',dropidmethoddate);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling',dropidmethodscaling);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('id',dropidwidgetid);
										$('.panel'+dropidlevel+'_content').html(dragidheadcontent);
										$('.panel'+dropidlevel+'_datecontent').html(dragidmethoddate);
										$('.panel'+dropidlevel+'_scaling').html(dragidmethodscaling);
										if(dropidlevel=="1" || dropidlevel=="4"){
											$('.panel'+dropidlevel+'_datecontent').css('color','#008EE4');
										}else{
											$('.panel'+dropidlevel+'_datecontent').css('color','#6BAA01');
										}
										$('.panel'+dropidlevel+'_datecontent').html(dragidmethoddate);
										$('.panel'+dropidlevel+'_scaling').html(dragidmethodscaling);
										
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag',dragidheightflag);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag',dragidwidthflag);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname',dragidmethodname);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle',dragidmethodtitle);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate',dragidmethoddate);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling',dragidmethodscaling);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('id',dragidwidgetid);
										$('.panel'+dragidlevel+'_content').html(dropidheadcontent);
										$('.panel'+dragidlevel+'_datecontent').html(dropidmethoddate);
										$('.panel'+dragidlevel+'_scaling').html(dropidmethodscaling);
										
										if(dragidlevel=="1" || dragidlevel=="4"){
											$('.panel'+dragidlevel+'_datecontent').css('color','#008EE4');
										}else{
											$('.panel'+dragidlevel+'_datecontent').css('color','#6BAA01');
										}
										$('.panel'+dragidlevel+'_datecontent').html(dropidmethoddate);
										$('.panel'+dragidlevel+'_scaling').html(dropidmethodscaling);
										eval("Widget"+dropidmethodname+"("+dragidlevel+",'"+dropidmethodtitle+"','"+dropidmethodname+"','','"+dropidmethoddate+"','"+dropidmethodscaling+"')");
										eval("Widget"+dragidmethodname+"("+dropidlevel+",'"+dragidmethodtitle+"','"+dragidmethodname+"','','"+dragidmethoddate+"','"+dragidmethodscaling+"')");
										
									 	var con=$('#panel4_content').html();
								 	    if(stringHasValue(con)){ 
								 	 		document.getElementById('item2').style.visibility='visible';
											document.getElementById('item2').style.display='block';
											var mt=$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle');
										    var mn=$('#panel4_header > a.ui-link').attr('data-widgetmethodname');
										    var date=$('#panel4_header > a.ui-link').attr('data-widgetmethoddate');
										    var scaling=$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling');
										    $('#panel2_header > a.ui-link').attr('data-widgetheightflag',$('#panel4_header > a.ui-link').attr('data-widgetheightflag'));
										    $('#panel2_header > a.ui-link').attr('data-widgetwidthflag',$('#panel4_header > a.ui-link').attr('data-widgetwidthflag'));
											$('#panel2_header > a.ui-link').attr('data-widgetmethodname',$('#panel4_header > a.ui-link').attr('data-widgetmethodname'));
											$('#panel2_header > a.ui-link').attr('data-widgetmethodtitle',$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle'));
											$('#panel2_header > a.ui-link').attr('data-widgetmethoddate',$('#panel4_header > a.ui-link').attr('data-widgetmethoddate'));
											$('#panel2_header > a.ui-link').attr('data-widgetmethodscaling',$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling'));
											$('#panel2_header > a.ui-link').attr('id',$('#panel4_header > a.ui-link').attr('id'));
												
										    $('#panel4_header > a.ui-link').attr('data-widgetheightflag','');
										    $('#panel4_header > a.ui-link').attr('data-widgetwidthflag','');
											$('#panel4_header > a.ui-link').attr('data-widgetmethodname','');
											$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle','');
											$('#panel4_header > a.ui-link').attr('data-widgetmethoddate','');
											$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling','');
											$('#panel4_header > a.ui-link').removeAttr('id');
											$('.panel4_content').text('');
											$('.panel4_datecontent').text('');
											$('.panel4_scaling').text('');
											$('#panel4_content').text('');
											$('.panel4_content').text('Widget4');	
									 	 	document.getElementById('panel4_content').innerHTML ="";
									 	 	eval("Widget"+mn+"(2,'"+mt+"','"+mn+"','','"+date+"','"+scaling+"')");
								 	 	}
								 	   
										return false;
										
								    }else{
								 		dropidlevel="1";
										dropid="item1";
								        document.getElementById('item1').style.visibility='visible';
										document.getElementById('item1').style.display='block';
									    document.getElementById('item2').style.visibility='hidden';
									    document.getElementById('item2').style.display='none';
										var con4=$('#panel4_content').html();
									    	if(!stringHasValue(con4)){
									    		 document.getElementById('item4').style.display='block';
									    	}
										var dropidheightflag=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag');
										var dropidwidthflag=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag');
										var dropidmethodname=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname');
										var dropidmethodtitle=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle');
										var dropidmethoddate=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate');
										var dropidmethodscaling=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling');
										var dropidwidgetid=$('#panel'+dropidlevel+'_header > a.ui-link').attr('id');
										var dropidcontent=$('#panel'+dropidlevel+'_content').html();
										var dropidheadcontent=$('.panel'+dropidlevel+'_content').html();
										
										var dragidheightflag=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetheightflag');
										var dragidwidthflag=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetwidthflag');
										var dragidmethodname=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodname');
										var dragidmethodtitle=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle');
										var dragidmethoddate=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethoddate');
										var dragidmethodscaling=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling');
										var dragidwidgetid=$('#panel'+dragidlevel+'_header > a.ui-link').attr('id');
										var dragidcontent=$('#panel'+dragidlevel+'_content').html();
										var dragidheadcontent=$('.panel'+dragidlevel+'_content').html();
			
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetheightflag',dropidheightflag);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetwidthflag',dropidwidthflag);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodname',dropidmethodname);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle',dropidmethodtitle);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethoddate',dropidmethoddate);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling',dropidmethodscaling);
										$('#panel'+dragidlevel+'_header > a.ui-link').attr('id',dropidwidgetid);
										$('.panel'+dropidlevel+'_content').html(dragidheadcontent);
										$('.panel'+dropidlevel+'_datecontent').html(dragidmethoddate);
										$('.panel'+dropidlevel+'_scaling').html(dragidmethodscaling);
										if(dropidlevel=="1" || dropidlevel=="4"){
											$('.panel'+dropidlevel+'_datecontent').css('color','#008EE4');
										}else{
											$('.panel'+dropidlevel+'_datecontent').css('color','#6BAA01');
										}
										$('.panel'+dropidlevel+'_datecontent').html(dragidmethoddate);
										$('.panel'+dropidlevel+'_scaling').html(dragidmethodscaling);

										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag',dragidheightflag);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag',dragidwidthflag);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname',dragidmethodname);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle',dragidmethodtitle);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate',dragidmethoddate);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling',dragidmethodscaling);
										$('#panel'+dropidlevel+'_header > a.ui-link').attr('id',dragidwidgetid);
										$('.panel'+dragidlevel+'_content').html(dropidheadcontent);
										$('.panel'+dragidlevel+'_datecontent').html(dropidmethoddate);
										$('.panel'+dragidlevel+'_scaling').html(dropidmethodscaling);
										
										if(dragidlevel=="1" || dragidlevel=="4"){
											$('.panel'+dragidlevel+'_datecontent').css('color','#008EE4');
										}else{
											$('.panel'+dragidlevel+'_datecontent').css('color','#6BAA01');
										}
										$('.panel'+dragidlevel+'_datecontent').html(dropidmethoddate);
										$('.panel'+dragidlevel+'_scaling').html(dropidmethodscaling);
										eval("Widget"+dropidmethodname+"("+dragidlevel+",'"+dropidmethodtitle+"','"+dropidmethodname+"','','"+dropidmethoddate+"','"+dropidmethodscaling+"')");
										eval("Widget"+dragidmethodname+"("+dropidlevel+",'"+dragidmethodtitle+"','"+dragidmethodname+"','','"+dragidmethoddate+"','"+dragidmethodscaling+"')");
										
										
										var con=$('#panel2_content').html();
								 	    if(stringHasValue(con)){ 
								 	 		document.getElementById('item4').style.visibility='visible';
											document.getElementById('item4').style.display='block';
											var mt=$('#panel2_header > a.ui-link').attr('data-widgetmethodtitle');
										    var mn=$('#panel2_header > a.ui-link').attr('data-widgetmethodname');
										    var date=$('#panel2_header > a.ui-link').attr('data-widgetmethoddate');
										    var scaling=$('#panel2_header > a.ui-link').attr('data-widgetmethodscaling');
										    $('#panel4_header > a.ui-link').attr('data-widgetheightflag',$('#panel2_header > a.ui-link').attr('data-widgetheightflag'));
										    $('#panel4_header > a.ui-link').attr('data-widgetwidthflag',$('#panel2_header > a.ui-link').attr('data-widgetwidthflag'));
											$('#panel4_header > a.ui-link').attr('data-widgetmethodname',$('#panel2_header > a.ui-link').attr('data-widgetmethodname'));
											$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle',$('#panel2_header > a.ui-link').attr('data-widgetmethodtitle'));
											$('#panel4_header > a.ui-link').attr('data-widgetmethoddate',$('#panel2_header > a.ui-link').attr('data-widgetmethoddate'));
											$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling',$('#panel2_header > a.ui-link').attr('data-widgetmethodscaling'));
											$('#panel4_header > a.ui-link').attr('id',$('#panel2_header > a.ui-link').attr('id'));
												
										    $('#panel2_header > a.ui-link').attr('data-widgetheightflag','');
										    $('#panel2_header > a.ui-link').attr('data-widgetwidthflag','');
											$('#panel2_header > a.ui-link').attr('data-widgetmethodname','');
											$('#panel2_header > a.ui-link').attr('data-widgetmethodtitle','');
											$('#panel2_header > a.ui-link').attr('data-widgetmethoddate','');
											$('#panel2_header > a.ui-link').attr('data-widgetmethodscaling','');
											$('#panel2_header > a.ui-link').removeAttr('id');
											$('.panel2_content').text('');
											$('.panel2_datecontent').text('');
											$('.panel2_scaling').text('');
											$('#panel2_content').text('');
											$('.panel2_content').text('Widget2');	
									 	 	document.getElementById('panel2_content').innerHTML ="";
									 	 	eval("Widget"+mn+"(4,'"+mt+"','"+mn+"','','"+date+"','"+scaling+"')");
								 	 	}	
								 	   
										return false;
								    }	
					   }
					   /*Rekha -Sort-End*/
					   
			   		   if(dragidheightflag=="Y" && ((dropidheightflag===undefined) || (dropidheightflag=="")) ){
				   	          if( (dragidheightflag=="Y") && (dragidlevel=="1")){
						   	        if( (document.getElementById('item2').style.visibility!="visible") && (document.getElementById('item4').style.visibility!="visible")){
							   	         if(dropidlevel=="2"){
							   	         	 document.getElementById('item2').style.visibility='visible';
							   	        	  document.getElementById('item2').style.display='block';
							   	         }else{
							   	         	 document.getElementById('item2').style.display='none';
							   	         }
				   	           				 $('#item2').css('float','right');
				   	         				 $('#item2').css('margin-right','13px');
				   	             			 $('#item4').css('float','right');
				   	          				 $('#item4').css('margin-right','13px');
				   	             			 document.getElementById('item4').style.visibility='hidden';
				   	            			 document.getElementById('item4').style.display='none';
						   	        }else{
						   	          $("#sortable div.panel").draggable({ revert: true });
						   	          return false;
						   	        }
				   	          }else{
				   	           	if( (document.getElementById('item1').style.visibility!="visible") && (document.getElementById('item3').style.visibility!="visible")){
							   	         if(dropidlevel=="1"){
							   	             document.getElementById('item1').style.visibility='visible';
							   	          	 document.getElementById('item1').style.display='block';
							   	         }else{
							   	         	 document.getElementById('item1').style.display='none';
							   	         }
				   	        }else{
				   	          $("#sortable div.panel").draggable({ revert: true });
				   	          return false;
				   	        }
				   	      }
			   	      }

						if(dragidheightflag=="N" && dropidheightflag=="Y"){
							 $("#sortable div.panel").draggable({ revert: true });
							 return false;
						}
						
						if(dragidheightflag=="Y" && dropidheightflag=="N"){
							if(dropid =="item1" || dropid=="item3"){
								if($.trim($("#panel1_content").html())=='' || $.trim($("#panel3_content").html())==''){
									 $("#sortable div.panel").draggable({ revert: true });
									 return false;
								}
							}
							if(dropid =="item2" || dropid=="item4"){
								if($.trim($("#panel2_content").html())=='' || $.trim($("#panel4_content").html())==''){
									 $("#sortable div.panel").draggable({ revert: true });
									 return false;
								}
							}
							
									
							    if(dropid =="item2" || dropid=="item4"){
								    $('#item2').css('float','right');
									$('#item2').css('margin-right','13px');
								    $('#item4').css('float','right');
									$('#item4').css('margin-right','13px');
								}

							   if(dropid=="item2" || dropid=="item4"){
									document.getElementById('item2').style.visibility='visible';
									document.getElementById('item2').style.display='block';
								    document.getElementById('item4').style.visibility='hidden';
								    document.getElementById('item4').style.display='none';
								    document.getElementById('item3').style.visibility='visible';
								    document.getElementById('item3').style.display='block';
								    var mt=$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle');
								    var mn=$('#panel4_header > a.ui-link').attr('data-widgetmethodname');
								    var date=$('#panel4_header > a.ui-link').attr('data-widgetmethoddate');
								    var scaling=$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling');
								    $('#panel3_header > a.ui-link').attr('data-widgetheightflag',$('#panel4_header > a.ui-link').attr('data-widgetheightflag'));
								    $('#panel3_header > a.ui-link').attr('data-widgetwidthflag',$('#panel4_header > a.ui-link').attr('data-widgetwidthflag'));
									$('#panel3_header > a.ui-link').attr('data-widgetmethodname',$('#panel4_header > a.ui-link').attr('data-widgetmethodname'));
									$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle',$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle'));
									$('#panel3_header > a.ui-link').attr('data-widgetmethoddate',$('#panel4_header > a.ui-link').attr('data-widgetmethoddate'));
									$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling',$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling'));
									$('#panel3_header > a.ui-link').attr('id',$('#panel4_header > a.ui-link').attr('id'));
									
									
								    $('#panel4_header > a.ui-link').attr('data-widgetheightflag','');
								    $('#panel4_header > a.ui-link').attr('data-widgetwidthflag','');
									$('#panel4_header > a.ui-link').attr('data-widgetmethodname','');
									$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle','');
									$('#panel4_header > a.ui-link').attr('data-widgetmethoddate','');
									$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling','');
									$('#panel4_header > a.ui-link').removeAttr('id');
									$('.panel4_content').text('');
									$('.panel4_datecontent').text('');
									$('.panel4_scaling').text('');
									$('#panel4_content').text('');
									$('.panel4_content').text('Widget4');	
							 	 	document.getElementById('panel4_content').innerHTML ="";
									eval("Widget"+mn+"(3,'"+mt+"','"+mn+"','','"+date+"','"+scaling+"')",'');
								}else if(dropid=="item1" || dropid=="item3"){
									document.getElementById('item1').style.visibility='visible';
									document.getElementById('item1').style.display='block';
								    document.getElementById('item3').style.visibility='hidden';
								    document.getElementById('item3').style.display='none';
								    document.getElementById('item4').style.visibility='visible';
								    document.getElementById('item4').style.display='block';
								    var mt=$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle');
								    var mn=$('#panel3_header > a.ui-link').attr('data-widgetmethodname');
								    var date=$('#panel3_header > a.ui-link').attr('data-widgetmethoddate');
								    var scaling=$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling');
								    $('#panel4_header > a.ui-link').attr('data-widgetheightflag',$('#panel3_header > a.ui-link').attr('data-widgetheightflag'));
								    $('#panel4_header > a.ui-link').attr('data-widgetwidthflag',$('#panel3_header > a.ui-link').attr('data-widgetwidthflag'));
									$('#panel4_header > a.ui-link').attr('data-widgetmethodname',$('#panel3_header > a.ui-link').attr('data-widgetmethodname'));
									$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle',$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle'));
									$('#panel4_header > a.ui-link').attr('data-widgetmethoddate',$('#panel3_header > a.ui-link').attr('data-widgetmethoddate'));
									$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling',$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling'));
									$('#panel4_header > a.ui-link').attr('id',$('#panel3_header > a.ui-link').attr('id'));

									$('#panel3_header > a.ui-link').attr('data-widgetheightflag','');
									$('#panel3_header > a.ui-link').attr('data-widgetwidthflag','');
									$('#panel3_header > a.ui-link').attr('data-widgetmethodname','');
									$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle','');
									$('#panel3_header > a.ui-link').attr('data-widgetmethoddate','');
									$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling','');
									$('#panel3_header > a.ui-link').removeAttr('id');
									$('.panel3_content').text('');
									$('.panel3_datecontent').text('');
									$('.panel3_scaling').text('');
									$('#panel3_content').text('');
									$('.panel3_content').text('Widget3');	
							 	 	document.getElementById('panel3_content').innerHTML ="";
									eval("Widget"+mn+"(4,'"+mt+"','"+mn+"','','"+date+"','"+scaling+"')");
								}
								
				        	    if(dropidlevel=="3"){
									dropidlevel="1";
									dropid="item1";
								}
				        	    if(dropidlevel=="4"){
									dropidlevel="2";
									dropid="item2";
								}
							$('#'+dropid+'').height(((widgetItemHeight)*2)+11);
							$('#panel'+dropidlevel+'_content').height(((widgetItemHeight)*2)-24);

							$('#'+dragid+'').height(target+assignsep);
							$('#panel'+dragidlevel+'_content').height(target+assignsep-35);

							var dropidheightflag=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag');
							var dropidwidthflag=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag');
							var dropidmethodname=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname');
							var dropidmethodtitle=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle');
							var dropidmethoddate=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate');
							var dropidmethodscaling=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling');
							var dropidwidgetid=$('#panel'+dropidlevel+'_header > a.ui-link').attr('id');
							var dropidcontent=$('#panel'+dropidlevel+'_content').html();
							var dropidheadcontent=$('.panel'+dropidlevel+'_content').html();
							
							var dragidheightflag=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetheightflag');
							var dragidwidthflag=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetwidthflag');
							var dragidmethodname=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodname');
							var dragidmethodtitle=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle');
							var dragidmethoddate=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethoddate');
							var dragidmethodscaling=$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling');
							var dragidwidgetid=$('#panel'+dragidlevel+'_header > a.ui-link').attr('id');
							var dragidcontent=$('#panel'+dragidlevel+'_content').html();
							var dragidheadcontent=$('.panel'+dragidlevel+'_content').html();

							$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetheightflag',dropidheightflag);
							$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetwidthflag',dropidwidthflag);
							$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodname',dropidmethodname);
							$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle',dropidmethodtitle);
							$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethoddate',dropidmethoddate);
							$('#panel'+dragidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling',dropidmethodscaling);
							$('#panel'+dragidlevel+'_header > a.ui-link').attr('id',dropidwidgetid);
							$('.panel'+dropidlevel+'_content').html(dragidheadcontent);
							$('.panel'+dropidlevel+'_datecontent').html(dragidmethoddate);
							$('.panel'+dropidlevel+'_scaling').html(dragidmethodscaling);
							if(dropidlevel=="1" || dropidlevel=="4"){
								$('.panel'+dropidlevel+'_datecontent').css('color','#008EE4');
							}else{
								$('.panel'+dropidlevel+'_datecontent').css('color','#6BAA01');
							}
							$('.panel'+dropidlevel+'_datecontent').html(dragidmethoddate);
							$('.panel'+dropidlevel+'_scaling').html(dragidmethodscaling);


							$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag',dragidheightflag);
							$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag',dragidwidthflag);
							$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname',dragidmethodname);
							$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle',dragidmethodtitle);
							$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate',dragidmethoddate);
							$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling',dragidmethodscaling);
							$('#panel'+dropidlevel+'_header > a.ui-link').attr('id',dragidwidgetid);
							$('.panel'+dragidlevel+'_content').html(dropidheadcontent);
							$('.panel'+dragidlevel+'_datecontent').html(dropidmethoddate);
							$('.panel'+dragidlevel+'_scaling').html(dropidmethodscaling);
							
							if(dragidlevel=="1" || dragidlevel=="4"){
								$('.panel'+dragidlevel+'_datecontent').css('color','#008EE4');
							}else{
								$('.panel'+dragidlevel+'_datecontent').css('color','#6BAA01');
							}
							$('.panel'+dragidlevel+'_datecontent').html(dropidmethoddate);
							$('.panel'+dragidlevel+'_scaling').html(dropidmethodscaling);
							eval("Widget"+dropidmethodname+"("+dragidlevel+",'"+dropidmethodtitle+"','"+dropidmethodname+"','','"+dropidmethoddate+"','"+dropidmethodscaling+"')");
							eval("Widget"+dragidmethodname+"("+dropidlevel+",'"+dragidmethodtitle+"','"+dragidmethodname+"','','"+dragidmethoddate+"','"+dragidmethodscaling+"')");
							 
							 return false;
						}
					}
			   		if(_dropChildren.length > 0){
	 	         	  _dropChildren.appendTo(_drag);
	 	       		 }
	                _dragChilden.appendTo(_drop);
	                
			   		$('#'+dragid+' > .widget-head > #widget-head-content').attr('class','panel'+dragidlevel+'_content');
	                $('#'+dragid+' > .widget-head').attr('id','panel'+dragidlevel+'_header');
			   		$('#'+dragid+' > .widget-content').attr('id','panel'+dragidlevel+'_content');
			   		$('#'+dragid+' > .widget-head > #widget-head-datecontent').attr('class','panel'+dragidlevel+'_datecontent');
			   		$('#'+dragid+' > .widget-head > #widget-head-scaling').attr('class','panel'+dragidlevel+'_scaling');


			   		$('#'+dropid+' > .widget-head > #widget-head-datecontent').attr('class','panel'+dropidlevel+'_datecontent');
			   		$('#'+dropid+' > .widget-head > #widget-head-scaling').attr('class','panel'+dropidlevel+'_scaling');
			   		$('#'+dropid+' > .widget-head > #widget-head-content').attr('class','panel'+dropidlevel+'_content');
			   		$('#'+dropid+' > .widget-head').attr('id','panel'+dropidlevel+'_header');
			   		$('#'+dropid+' > .widget-content').attr('id','panel'+dropidlevel+'_content');
			   		document.getElementById(dropid).style.visibility='visible';
					document.getElementById(dropid).style.display='block';
					
			   		if($('#'+dragid+' > .widget-content').html()==""){
						document.getElementById(dragid).style.display='block';
						document.getElementById(dragid).style.visibility='hidden';
			   		}
			   		if($('#'+dropid+' > .widget-content').html()==""){
						document.getElementById(dropid).style.display='block';
				   		document.getElementById(dropid).style.visibility='hidden';
						
			   		}
		         }else{
		              var el = document.createElement( 'div' );
		    			  el.innerHTML = _drop.html();

					  var el = document.createElement( 'div' );
		    	 		  el.innerHTML = _drag.html();


		    	 		var methodname=sessionStorage.getItem("methodname");
					    var methodtitle= sessionStorage.getItem("methodtitle");
					    var widgetid= sessionStorage.getItem("widgetid");
					    var widgetdate= sessionStorage.getItem("widgetname");
					    var methodscaling= sessionStorage.getItem("methodscaling");
			        	/*Widget Already Exists*/
					    var rowvalue = [];
			    	  	$("#sortable > .panel > .widget-head > a").each(function() {
				    	  	var repid=$(this).attr('id');
			   				if(widgetid==repid){
					    		rowvalue.push($(this).attr('id'));
			   				}
			   		  	});
				 		var length= rowvalue.length;
							if(length>0){
								$.msgBox({
				    				title:"Error",
				    			    content:""+methodtitle+" already exists",
				    			    type:"error",
				    			    afterClose: function() {
					    			   $("#side-menu ul li#"+dragid+" a#"+dragid+"").html(methodtitle);
						      		    $("#side-menu ul li").draggable({ revert: true });
										return false;
				    			    }		    
			    			   });
					   		}else{
					   			if(heightflag=="N" && $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag')=="Y"){
									 $("#sortable div.panel").draggable({ revert: true });
									 return false;
								}
								if((dragid=="item1" || dragid=="item2" || dragid=="item3" || dragid=="item4") && (dropid=="item1" || dropid=="item2" || dropid=="item3" || dropid=="item4")){
									var dropidheightflag=$('#panel'+dropid+'_header > a.ui-link').attr('data-widgetheightflag');
									var dragidheightflag=$('#panel'+dragid+'_header > a.ui-link').attr('data-widgetheightflag');
									if(dragidheightflag=="N" && dropidheightflag=="Y"){
										 $("#sortable div.panel").draggable({ revert: true });
										 return false;
									}
								}
			
				   			    /*Rekha - Start*/
				   			    var dropidwidthflag=$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag');
				   			     /*  if(heightflag=="Y" && dropidwidthflag=="Y"){
					   				$("#sortable div.panel").draggable({ revert: true });
						   			return false;
					   			 }  */
					   			 
				   			   	 	var firstpanelHeight="";
				   			    	var secondpanelHeight="";
				   			    	var thirdpanelHeight="";
				   			    	var fourthpanelHeight="";
				   			        if($('#panel1_header > a.ui-link') .length >0){
				   			          firstpanelHeight=$('#panel1_header > a.ui-link').attr('data-widgetheightflag');
				   			        }
				   			        if($('#panel2_header > a.ui-link') .length >0){
				   			          secondpanelHeight=$('#panel2_header > a.ui-link').attr('data-widgetheightflag');
				   			        }
				   			        if($('#panel3_header > a.ui-link') .length >0){
				   			          thirdpanelHeight=$('#panel3_header > a.ui-link').attr('data-widgetheightflag');
				   			        }
				   			        if($('#panel4_header > a.ui-link') .length >0){
				   			          fourthpanelHeight=$('#panel4_header > a.ui-link').attr('data-widgetheightflag');
				   			        }
				   			        var firstpanelWidth="";
				   			    	var secondpanelWidth="";
				   			    	var thirdpanelWidth="";
				   			    	var fourthpanelWidth="";
				   			        if($('#panel1_header > a.ui-link') .length >0){
				   			          firstpanelWidth=$('#panel1_header > a.ui-link').attr('data-widgetwidthflag');
				   			        }
				   			        if($('#panel2_header > a.ui-link') .length >0){
				   			          secondpanelWidth=$('#panel2_header > a.ui-link').attr('data-widgetwidthflag');
				   			        }
				   			        if($('#panel3_header > a.ui-link') .length >0){
				   			          thirdpanelWidth=$('#panel3_header > a.ui-link').attr('data-widgetwidthflag');
				   			        }
				   			        if($('#panel4_header > a.ui-link') .length >0){
				   			          fourthpanelWidth=$('#panel4_header > a.ui-link').attr('data-widgetwidthflag');
				   			        }
					   			    if(widthflag=="Y" && dropid!="item5"){
					   			    	if(firstpanelHeight == "Y" || secondpanelHeight == "Y" || thirdpanelHeight == "Y" || fourthpanelHeight =="Y"){
					   			    	     $("#sortable div.panel").draggable({ revert: true });
											 return false;
					   			    	}
					   			    }
				   			    
				   			  /*    if(heightflag=="Y" && (firstpanelWidth == "Y" || secondpanelWidth == "Y" || thirdpanelWidth == "Y" || fourthpanelWidth =="Y")){
					   				$("#sortable div.panel").draggable({ revert: true });
						   			return false;
					   			 } */
					   			 
								if($('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag')=="Y" && widthflag == "N"){
									$('#item'+dropidlevel+'').css('width','48.7%');
									if(dropid=="item3"){
										dropidlevel="3";
										dropid="item3";
								     	document.getElementById('item3').style.visibility='visible';
										document.getElementById('item3').style.display='block';
									    document.getElementById('item4').style.visibility='hidden';
									    document.getElementById('item4').style.display='block';
										$('#panel3_header > a.ui-link').attr('id',document.getElementById('txtReport'+dragid+'').value);
									
											$('#panel4_header > a.ui-link').attr('data-widgetwidthflag','');
											$('#panel4_header > a.ui-link').attr('data-widgetheightflag','');
											$('#panel4_header > a.ui-link').attr('data-widgetmethodname','');
											$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle','');
											$('#panel4_header > a.ui-link').attr('data-widgetmethoddate','');
											$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling','');
											$('#panel4_header > a.ui-link').removeAttr('id');
											$('.panel4_content').text('');
											$('.panel4_datecontent').text('');
											$('.panel4_scaling').text('');
											$('#panel4_content').text('');
											$('.panel4_content').text('Widget4');	
									 	 	document.getElementById('panel4_content').innerHTML ="";
								    }else{
								    
									    var myHeight=window.innerHeight;
							   			var minusHeight=myHeight-135;
							   			var target=minusHeight/3;
							   			var sep=target*65/100;
							   			var assignsep=(target-sep)/2;
							   			var assignscroll=target+assignsep-60;
							   			var widgetItemHeight=target+assignsep;
							   			var widgetPanelHeight=target+assignsep-35;
							   		    if(dropid =="item2" || dropid=="item4"){
										    $('#item2').css('float','right');
											$('#item2').css('margin-right','13px');
											$('#item4').css('float','right');
											$('#item4').css('margin-right','13px');
										}
								 		dropidlevel="1";
										dropid="item1";
								        document.getElementById('item1').style.visibility='visible';
										document.getElementById('item1').style.display='block';
									    document.getElementById('item2').style.visibility='hidden';
									    document.getElementById('item2').style.display='block';
										$('#panel1_header > a.ui-link').attr('id',document.getElementById('txtReport'+dragid+'').value);
										
										if(heightflag =="Y"){
											document.getElementById('item3').style.visibility='hidden';
											document.getElementById('item3').style.display='none';
											$('#item3').css('width','48.7%');
										    $('#'+dropid+'').height(((widgetItemHeight)*2)+11);
											$('#panel'+dropidlevel+'_content').height(((widgetItemHeight)*2)-24);
										}
										$('#panel2_header > a.ui-link').attr('data-widgetwidthflag','');
										$('#panel2_header > a.ui-link').attr('data-widgetheightflag','');
										$('#panel2_header > a.ui-link').attr('data-widgetmethodname','');
										$('#panel2_header > a.ui-link').attr('data-widgetmethodtitle','');
										$('#panel2_header > a.ui-link').attr('data-widgetmethoddate','');
										$('#panel2_header > a.ui-link').attr('data-widgetmethodscaling','');
										$('#panel2_header > a.ui-link').removeAttr('id');
										$('.panel2_datecontent').text('');
										$('.panel2_scaling').text('');
										$('.panel2_content').text('');
										$('#panel2_content').text('');
										$('.panel2_content').text('Widget2');	
								 	 	document.getElementById('panel2_content').innerHTML ="";
								 	 	
									    var con3=$('#panel3_content').html();
									    	if(!stringHasValue(con3)){
									    		if( document.getElementById('item1').style.display == "block" && 
									    				 document.getElementById('item2').style.display == "block" && 
									    				 document.getElementById('item4').style.display == "none" && 
									    				 document.getElementById('item3').style.visibility == "hidden"){
										    		 document.getElementById('item3').style.display='none';
									    	   }else{
										    		 document.getElementById('item3').style.display='block';
									    	   }
									    	}
									    if(dropidlevel == "3"){	
											$('#panel3_header > a.ui-link').attr('data-widgetwidthflag','');
											$('#panel3_header > a.ui-link').attr('data-widgetheightflag','');
											$('#panel3_header > a.ui-link').attr('data-widgetmethodname','');
											$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle','');
											$('#panel3_header > a.ui-link').attr('data-widgetmethoddate','');
											$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling','');
											$('#panel3_header > a.ui-link').removeAttr('id');
											$('.panel3_datecontent').text('');
											$('.panel3_scaling').text('');
											$('.panel3_content').text('');
											$('#panel3_content').text('');
											$('.panel3_content').text('Widget3');	
											$('#item3').css('width','48.7%');
									 	 	document.getElementById('panel3_content').innerHTML ="";
								 	 	}
								 	 	 var con4=$('#panel4_content').html();
									    	if(!stringHasValue(con4)){
									    		 document.getElementById('item4').style.display='none';
									    	}
									    	
									   if(heightflag != "Y"){
									   	  if(dropidlevel == "4"){	
												$('#panel4_header > a.ui-link').attr('data-widgetwidthflag','');
												$('#panel4_header > a.ui-link').attr('data-widgetheightflag','');
												$('#panel4_header > a.ui-link').attr('data-widgetmethodname','');
												$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle','');
												$('#panel4_header > a.ui-link').attr('data-widgetmethoddate','');
												$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling','');
												$('#panel4_header > a.ui-link').removeAttr('id');
												$('.panel4_datecontent').text('');
												$('.panel4_scaling').text('');
												$('.panel4_content').text('');
												$('#panel4_content').text('');
												$('.panel4_content').text('Widget4');	
												$('#item4').css('width','48.7%');
										 	 	document.getElementById('panel4_content').innerHTML ="";
									 	 	}
									 	}
								    }	
									$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag',widthflag);
					        	    $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag',heightflag);
									eval("Widget"+methodname+"("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+widgetdate+"','"+methodscaling+"')");
									$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname',methodname);
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle',methodtitle);
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate',methoddate);
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling',methodscaling);
						            
					  	 			return false;
								}
								
				   			    
				   			    if((widthflag=="Y") && (dropid=="item1" || dropid=="item2" || dropid=="item3" || dropid=="item4")){
				   			    	//$("#sortable div.panel").draggable({ revert: true });
									//return false;
								}
					   			if((widthflag=="Y") && (dropid=="item1" || dropid=="item2" || dropid=="item3" || dropid=="item4")){
					   			   if(dropid =="item2" || dropid=="item4"){
									    $('#item2').css('float','right');
										$('#item2').css('margin-right','13px');
									    $('#item4').css('float','right');
										$('#item4').css('margin-right','13px');
									}
									if(dropid=="item3" || dropid=="item4"){
										dropidlevel="3";
										dropid="item3";
								     	document.getElementById('item3').style.visibility='visible';
										document.getElementById('item3').style.display='block';
									    document.getElementById('item4').style.visibility='hidden';
									    document.getElementById('item4').style.display='none';
										$('#panel3_header > a.ui-link').attr('id',document.getElementById('txtReport'+dragid+'').value);
										
										$('#panel4_header > a.ui-link').attr('data-widgetwidthflag','');
										$('#panel4_header > a.ui-link').attr('data-widgetheightflag','');
										$('#panel4_header > a.ui-link').attr('data-widgetmethodname','');
										$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle','');
										$('#panel4_header > a.ui-link').attr('data-widgetmethoddate','');
										$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling','');
										$('#panel4_header > a.ui-link').removeAttr('id');
										$('.panel4_content').text('');
										$('.panel4_datecontent').text('');
										$('.panel4_scaling').text('');
										$('#panel4_content').text('');
										$('.panel4_content').text('Widget4');	
								 	 	document.getElementById('panel4_content').innerHTML ="";
								    }else{
								 		dropidlevel="1";
										dropid="item1";
								        document.getElementById('item1').style.visibility='visible';
										document.getElementById('item1').style.display='block';
									    document.getElementById('item2').style.visibility='hidden';
									    document.getElementById('item2').style.display='none';
										$('#panel1_header > a.ui-link').attr('id',document.getElementById('txtReport'+dragid+'').value);
										
										$('#panel2_header > a.ui-link').attr('data-widgetwidthflag','');
										$('#panel2_header > a.ui-link').attr('data-widgetheightflag','');
										$('#panel2_header > a.ui-link').attr('data-widgetmethodname','');
										$('#panel2_header > a.ui-link').attr('data-widgetmethodtitle','');
										$('#panel2_header > a.ui-link').attr('data-widgetmethoddate','');
										$('#panel2_header > a.ui-link').attr('data-widgetmethodscaling','');
										$('#panel2_header > a.ui-link').removeAttr('id');
										$('.panel2_datecontent').text('');
										$('.panel2_scaling').text('');
										$('.panel2_content').text('');
										$('#panel2_content').text('');
										$('.panel2_content').text('Widget3');	
								 	 	document.getElementById('panel2_content').innerHTML ="";
								    }	
									$('#item'+dropidlevel+'').css('width','calc(97.4% + 10px)');
									$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag',widthflag);
					        	    $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag',heightflag);
									eval("Widget"+methodname+"("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+widgetdate+"','"+methodscaling+"')");
									$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname',methodname);
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle',methodtitle);
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate',methoddate);
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling',methodscaling);
						            
					  	 			return false;
					  	 			
								} 

						        /*Rekha - End*/
					   			if((heightflag=="Y" || widthflag=="N") && (dropid=="item5")){
									 $("#sortable div.panel").draggable({ revert: true });
									 return false;
								} 
					   			if((heightflag=="Y") && (dropid=="item1" || dropid=="item2" || dropid=="item3" || dropid=="item4")){
						   			var myHeight=window.innerHeight;
						   			var minusHeight=myHeight-135;
						   			var target=minusHeight/3;
						   			var sep=target*65/100;
						   			var assignsep=(target-sep)/2;
						   			var assignscroll=target+assignsep-60;
						   			var widgetItemHeight=target+assignsep;
						   			var widgetPanelHeight=target+assignsep-35;
						   		    if(dropid =="item2" || dropid=="item4"){
									    $('#item2').css('float','right');
										$('#item2').css('margin-right','13px');
										$('#item4').css('float','right');
										$('#item4').css('margin-right','13px');
									}
					        	    if(dropidlevel=="3"){
										dropidlevel="1";
										dropid="item1";
									}
					        	    if(dropidlevel=="4"){
										dropidlevel="2";
										dropid="item2";
									}
					        	    $('#item'+dropidlevel+'').css('width','48.7%');
					        	         		 
					        		$('#'+dropid+'').height(((widgetItemHeight)*2)+11);
									$('#panel'+dropidlevel+'_content').height(((widgetItemHeight)*2)-24);
									if(dropid=="item2" || dropid=="item4"){
										document.getElementById('item2').style.visibility='visible';
										document.getElementById('item2').style.display='block';
									    document.getElementById('item4').style.visibility='hidden';
									    document.getElementById('item4').style.display='none';
									     var con1=$('#panel1_content').html();
									    	if(!stringHasValue(con1)){
									    		 document.getElementById('item1').style.display='block';
									    	}
									    var panel1Width=$('#panel1_header a.ui-link').attr('data-widgetwidthflag');
									    	if(panel1Width == "Y"){
												document.getElementById('item1').style.visibility='hidden';
												$('#panel1_header > a.ui-link').attr('data-widgetheightflag','');
												$('#panel1_header > a.ui-link').attr('data-widgetwidthflag','');
												$('#panel1_header > a.ui-link').attr('data-widgetmethodname','');
												$('#panel1_header > a.ui-link').attr('data-widgetmethodtitle','');
												$('#panel1_header > a.ui-link').attr('data-widgetmethoddate','');
												$('#panel1_header > a.ui-link').attr('data-widgetmethodscaling','');
												$('#panel1_header > a.ui-link').removeAttr('id');
												$('.panel1_content').text('');
												$('.panel1_datecontent').text('');
												$('.panel1_scaling').text('');
												$('#panel1_content').text('');
												$('.panel1_content').text('Widget1');
												$('#item1').css('width','48.7%');
										 	 	document.getElementById('panel1_content').innerHTML ="";
											}
									    var con3=$('#panel3_content').html();
									    	if(!stringHasValue(con3)){
									    		if(document.getElementById('item1').style.display == "block" && 
									    				 document.getElementById('item2').style.display == "block" && 
									    				 document.getElementById('item4').style.display == "none" && 
									    				 document.getElementById('item3').style.visibility == "hidden"){
										    		 document.getElementById('item3').style.display='none';
									    	   }else{
										    		 document.getElementById('item3').style.display='block';
									    	   }
									    	}
										$('#panel2_header > a.ui-link').attr('id',document.getElementById('txtReport'+dragid+'').value);

										var panel3Width=$('#panel3_header a.ui-link').attr('data-widgetwidthflag');
											if(panel3Width == "Y"){
												document.getElementById('item3').style.visibility='hidden';
												$('#panel3_header > a.ui-link').attr('data-widgetheightflag','');
												$('#panel3_header > a.ui-link').attr('data-widgetwidthflag','');
												$('#panel3_header > a.ui-link').attr('data-widgetmethodname','');
												$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle','');
												$('#panel3_header > a.ui-link').attr('data-widgetmethoddate','');
												$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling','');
												$('#panel3_header > a.ui-link').removeAttr('id');
												$('.panel3_content').text('');
												$('.panel3_datecontent').text('');
												$('.panel3_scaling').text('');
												$('#panel3_content').text('');
												$('.panel3_content').text('Widget3');
												$('#item3').css('width','48.7%');
										 	 	document.getElementById('panel3_content').innerHTML ="";
											}
										$('#panel4_header > a.ui-link').attr('data-widgetwidthflag','');
									    $('#panel4_header > a.ui-link').attr('data-widgetheightflag','');
										$('#panel4_header > a.ui-link').attr('data-widgetmethodname','');
										$('#panel4_header > a.ui-link').attr('data-widgetmethodtitle','');
										$('#panel4_header > a.ui-link').attr('data-widgetmethoddate','');
										$('#panel4_header > a.ui-link').attr('data-widgetmethodscaling','');
										$('#panel4_header > a.ui-link').removeAttr('id');
										$('.panel4_content').text('');
										$('.panel4_datecontent').text('');
										$('.panel4_scaling').text('');
										$('#panel4_content').text('');
										$('.panel4_content').text('Widget4');
										$('#item4').css('width','48.7%');
								 	 	document.getElementById('panel4_content').innerHTML ="";
								 	 	
									}else if(dropid=="item1" || dropid=="item3"){
										document.getElementById('item1').style.visibility='visible';
										document.getElementById('item1').style.display='block';
									    document.getElementById('item3').style.visibility='hidden';
									    document.getElementById('item3').style.display='none';
									    var con2=$('#panel2_content').html();
									    	if(!stringHasValue(con2)){
									    		 document.getElementById('item2').style.display='block';
									    	}
									    var con4=$('#panel4_content').html();
									    	/* if(!stringHasValue(con4)){
									    		 document.getElementById('item4').style.display='block';
									    	} */
									    	if(!stringHasValue(con4)){
									    		if(document.getElementById('item1').style.display == "block" && 
									    				 document.getElementById('item2').style.display == "block" && 
									    				 document.getElementById('item4').style.display == "none" && 
									    				 document.getElementById('item3').style.visibility == "hidden"){
										    		 document.getElementById('item4').style.display='none';
									    	   }else{
										    		 document.getElementById('item4').style.display='block';
									    	   }
									    	}
									    	
										$('#panel1_header > a.ui-link').attr('id',document.getElementById('txtReport'+dragid+'').value);
										$('#panel3_header > a.ui-link').attr('data-widgetwidthflag','');
										$('#panel3_header > a.ui-link').attr('data-widgetheightflag','');
										$('#panel3_header > a.ui-link').attr('data-widgetmethodname','');
										$('#panel3_header > a.ui-link').attr('data-widgetmethodtitle','');
										$('#panel3_header > a.ui-link').attr('data-widgetmethoddate','');
										$('#panel3_header > a.ui-link').attr('data-widgetmethodscaling','');
										$('#panel3_header > a.ui-link').removeAttr('id');
										$('.panel3_datecontent').text('');
										$('.panel3_scaling').text('');
										$('.panel3_content').text('');
										$('#panel3_content').text('');
										$('.panel3_content').text('Widget3');	
										$('#item3').css('width','48.7%');
								 	 	document.getElementById('panel3_content').innerHTML ="";
									}
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag',heightflag);
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag',widthflag);
									//eval("Widget"+methodname+"("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+widgetdate+"')");

									if(sessionStorage.getItem("methoddesc") != "NONE"){
						    	 		eval("Widget"+methodname+"("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+widgetdate+"','"+methodscaling+"')");
								          }else{
								        	  if(displaytype == "C"){
									        	  eval("WidgetVC("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+widgetdate+"','"+methodscaling+"')");
										       }else{
										    	   eval("WidgetVCList("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+widgetdate+"', '','"+methodscaling+"')");
										       }
									}	
									$('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname',methodname);
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle',methodtitle);
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate',methoddate);
						            $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling',methodscaling);
					  	 			return false;
					   			}
				    	 	  $('#panel'+dropidlevel+'_header > a.ui-link').attr('id',document.getElementById('txtReport'+dragid+'').value);
				              $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetheightflag',heightflag);
				              $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetwidthflag',widthflag);
				              $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodname',methodname);
				              $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodtitle',methodtitle);
				              $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethoddate',methoddate);
				              $('#panel'+dropidlevel+'_header > a.ui-link').attr('data-widgetmethodscaling',methodscaling);
// 				    	 	  eval("Widget"+methodname+"("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+methoddate+"')");
				    	 	 if(sessionStorage.getItem("methoddesc") != "NONE"){
						    	 	eval("Widget"+methodname+"("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+methoddate+"','"+methodscaling+"')");
						          }else{
						        	  if(displaytype == "C"){
							        	  eval("WidgetVC("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+methoddate+"','"+methodscaling+"')");
								       }else{
								    	   eval("WidgetVCList("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+methoddate+"', '','"+methodscaling+"')");
								       }
								  }				   		
							  } 
		         }
			    var myHeight=window.innerHeight;
			    var minusHeight=myHeight-135;
			    var target=minusHeight/3;
			    var sep=target*65/100;
			    var assignsep=(target-sep)/2;
			    var assignscroll=target+assignsep-60;
			    var widgetItemHeight=target+assignsep;
			    var widgetPanelHeight=target+assignsep-35;
			    
			    for (var i = 1; i < 5; i++){
			     var heightflag=$('#panel'+i+'_header > a.ui-link').attr('data-widgetheightflag');
			     var widthflag=$('#panel'+i+'_header > a.ui-link').attr('data-widgetwidthflag');
			     if(heightflag=="Y"){
			     	$('#item'+i+'').height(((widgetItemHeight)*2)+12);
			      	$('#panel'+i+'_content').height(((widgetItemHeight)*2)-24);
			      	$('#panel'+i+'_content > #dddd').height(((widgetItemHeight)*2)-24);
			     }else{
			      	$('#sortable > div#item'+i+'').height(target+assignsep);
			      	$('#panel'+i+'_content').height(widgetPanelHeight);
			      	$('#panel'+i+'_content > #dddd').height(widgetPanelHeight);
			     }
			    }
			    $('#sortable > div#item5').height(sep);
			    $('#panel5_content').height($('#sortable > div#item5').height()-35);

			    var rightPaneHeight=$('#rightPane').height();
			    var sortableHeight=$('#sortable').height();
			    
			    $('.panel-content').height(rightPaneHeight-13);
				reinitializeDataTable();
	     	 }
	
	    });

	});
	  
	
 $(function(){
    $(document).mousedown(function(){
        $('.dropdown .active').removeClass('active').children('ul').hide();
    })
   
    $('.subMenu').on('mousedown','ul', function(e){
        e.stopPropagation();
    });
    
    $('.dropdown').on('mousedown','.subMenu', function(e){
        e.stopPropagation();
        var elem = $(this);
        if(elem.is('.active')) {
            elem.children('ul').slideUp(150);
            elem.removeClass('active');
        } else {
           $('.dropdown .active').removeClass('active').children('ul').hide();
            elem.addClass('active').children('ul').slideDown(150);
        }
    });
    $('.subMenu').on('mousedown','ul', function(e){
        e.stopPropagation();
    });       
}) 
var ajx_req1;
var toggled = false;
function refresh(){
	window.open("",'_parent','');
	window.close();
}
function fncapture(){
  var canvas = document.getElementById("div");
      var context = canvas.getContext("2d");
      context.fillStyle = "green";
      context.fillRect(50, 50, 100, 100);
	  window.open('', canvas.toDataURL("image/png"));
}


function closePanel(id){
	 var id=$('#'+id+'').parent().attr("id");
	 var index = id.split('_');
	 var indexcon=index[0];
	 var str=indexcon+"_content";
	 $('#'+str+'').html('');
	 var characters = "item"+index[0].substr(index[0].length -1);
     document.getElementById(characters).style.visibility='hidden';
  	 var level=index[0].substr(index[0].length -1);
  	 var myHeight=window.innerHeight;
	 var minusHeight=myHeight-135;
	 var target=minusHeight/3;
	 var sep=target*65/100;
	 var assignsep=(target-sep)/2;
	 var assignscroll=target+assignsep-60;
	 var dropidheightflag=$('#panel'+level+'_header > a.ui-link').attr('data-widgetheightflag');
	 var dropidwidthflag=$('#panel'+level+'_header > a.ui-link').attr('data-widgetwidthflag');
	 
	 if(dropidwidthflag == "Y"){
		 if(level!="5"){
			 $('#item'+level+'').css('width','48.7%');	 
		 }
	 	if(level == "1"){
		 	 document.getElementById('item1').style.display = 'block';
		     document.getElementById('item1').style.visibility='hidden';
			 document.getElementById('item2').style.display = 'block';
		     document.getElementById('item2').style.visibility='hidden';
	    }else if(level == "3"){
		      document.getElementById('item3').style.display = 'block';
		   	  document.getElementById('item3').style.visibility='hidden';
			  document.getElementById('item4').style.display = 'block';
		      document.getElementById('item4').style.visibility='hidden';
	   }
	 }
	if(dropidheightflag == "Y" && characters =="item2"){
		$('#item2').height(target+assignsep);
		$('#panel'+level+'_content').height(target+assignsep-35);
		 document.getElementById('item2').style.display = 'block';
	     document.getElementById('item2').style.visibility='hidden';
		 document.getElementById('item4').style.display = 'block';
	     document.getElementById('item4').style.visibility='hidden';
	}
	if(dropidheightflag == "Y" && characters =="item1"){
		$('#item1').height(target+assignsep);
		$('#panel'+level+'_content').height(target+assignsep-35);
		 document.getElementById('item1').style.display = 'block';
	     document.getElementById('item1').style.visibility='hidden';
		 document.getElementById('item3').style.display = 'block';
	     document.getElementById('item3').style.visibility='hidden';
	}
		$('#panel'+level+'_header > a.ui-link').attr('data-widgetwidthflag','');
		$('#panel'+level+'_header > a.ui-link').attr('data-widgetheightflag','');
		$('#panel'+level+'_header > a.ui-link').attr('data-widgetmethodname','');
		$('#panel'+level+'_header > a.ui-link').attr('data-widgetmethodtitle','');
		$('#panel'+level+'_header > a.ui-link').attr('data-widgetmethoddate','');
		$('#panel'+level+'_header > a.ui-link').attr('data-widgetmethodscaling','');
		$('#panel'+level+'_header > a.ui-link').removeAttr('id');
		$('.panel'+level+'_content').text('');
		$('#panel'+level+'_content').text('');
		$('.panel'+level+'_content').text('Widget'+level+'');	
		document.getElementById('panel'+level+'_content').innerHTML ="";
			
	$('#sortable > div#item5').height(sep);
	$('#panel5_content').height($('#sortable > div#item5').height()-35);
}
$(function(){
	$('#show_split img').click(function( e ){
       e.preventDefault();
       var effect = 'slide';
       var options = { direction: 'right' };
       var duration = 700;
       $('#leftpanel3').toggle();
       if(toggled == false){
    	   $('#minimizeWid').attr('src', 'images/mini-left.png');
    	   toggled = true;
       }else{
    	   $('#minimizeWid').attr('src', 'images/mini-right.gif');
    	   toggled = false;
       }        
       
   });
});

function discardReport(){
	 var myHeight=window.innerHeight;
	 var minusHeight=myHeight-135;
	 var target=minusHeight/3;
	 var sep=target*65/100;
	 var assignsep=(target-sep)/2;
	 var assignscroll=target+assignsep-60;
	 ajx_req1.abort();
    for (var i = 1; i <= 5; i++)
    {
		 document.getElementById('item'+i+'').style.visibility = 'block';
	     document.getElementById('item'+i+'').style.visibility = 'hidden';
		 $('.panel'+i+'_content').text('Widget'+i+'');	
	 	 $('#panel'+i+'_header > a').removeAttr('id');	
	 	 $('#panel'+i+'_header > a').attr('data-widgetwidthflag','');
	 	 $('#panel'+i+'_header > a').attr('data-widgetheightflag','');
	 	 $('#panel'+i+'_header > a').attr('data-widgetmethodname','');	
	 	 $('#panel'+i+'_header > a').attr('data-widgetmethodtitle','');
	 	 $('#panel'+i+'_header > a').attr('data-widgetmethoddate','');	
	 	 $('#panel'+i+'_header > a').attr('data-widgetmethodscaling','');	
	 	 document.getElementById('panel'+i+'_content').innerHTML ="";
		 $('#item'+i+'').height(target+assignsep);
		 $('#panel'+i+'_content').height(target+assignsep-35);
		 $('#panel'+i+'_content > #dddd').remove();
    } 
	$('#sortable > div#item5').height(sep);
	$('#panel5_content').height($('#sortable > div#item5').height()-35);

	userPrefWidgets();
}

</script>
<!-- For Export--> 
 <!--[if IE]>
 <script type="text/javascript" src="js/flashcanvas.js"></script>
 <![endif]-->
 <script type="text/javascript" src="js/rgbcolor.js"></script>  
<script type="text/javascript" src="js/canvg.js"></script>  
<script type="text/javascript" src="js/html2canvas.js"></script>
<script type="text/javascript" src="js/jquery.plugin.html2canvas.js"></script>
<!-- For Export --> 
<script type="text/javascript">
// Multiple charts Export
function exportAll(){
		//var getID=$(getID).parent().parent().parent().parent().parent().attr("id");
		var getID="panel1_header";
		var ExpoTitle='Widgets';
  	document.getElementById('textimgloading').value ='1';
    if(document.getElementById('textimgloading').value == '1')
		{  
		  document.getElementById('dialog').style.display = 'block';
		  $('#dialog').append('<img class="ajax-loader1" src="images/ajax-loader.gif">');
		  document.getElementById('dialog_overlay').style.display = 'block';
		  document.getElementById('dialog_overlay').style.opacity = '0.9';  
			  
			    /* Page Align Before Capture  */
				var item1Height = $('#item1').height();
				var item2Height = $('#item2').height();
				var item3Height = $('#item3').height();
				var item4Height = $('#item4').height();
				var item5Height = $('#item5').height();
				
				var item1Width  = $('#item1').width();
				var item2Width  = $('#item2').width();
				var item3Width  = $('#item3').width();
				var item4Width  = $('#item4').width();
				var item5Width  = $('#item5').width();
				
				var oldsmlSubheight1 = (77.26/100)*item1Height;	
				var oldsmlSubheight2 = (77.26/100)*item2Height;
				var oldsmlSubheight3 = (77.26/100)*item3Height;
				var oldsmlSubheight4 = (77.26/100)*item4Height;
				
				var rightPaneHeight = $('#rightPane').height();
				var item1234TotalHeight = rightPaneHeight - item5Height
				var dblHeight = (96/100)*item1234TotalHeight;
				var dblWidth  = item5Width;
				
				var getID='rightPane';
				var item1ID = document.getElementById('item1').style
				var item2ID = document.getElementById('item2').style
				var item3ID = document.getElementById('item3').style
				var item4ID = document.getElementById('item4').style
				var item5ID = document.getElementById('item5').style
				var dupItem1Height;
				var smlSubheight1;
				/** If All panels display**/
				if(item1ID.visibility == 'visible' && item2ID.visibility == 'visible' && item3ID.visibility == 'visible' && item4ID.visibility == 'visible')
				  {
					$('#item1').css('width',''+item1Width+'px');
					$('#item2').css('width',''+item2Width+'px');
					$('#item3').css('width',''+item3Width+'px');
					$('#item4').css('width',''+item4Width+'px');
					
					$('#item1').css('height',''+item1Height+'px');
					$('#item2').css('height',''+item2Height+'px');
					$('#item3').css('height',''+item3Height+'px');
					$('#item4').css('height',''+item4Height+'px');
				 }else{
					/** Panel I Start**/
						if(item1ID.visibility == 'visible'){
								var mrgnTop1 =  item1Height + 8
								if(item1Height < dblHeight){
									if(item2ID.visibility == 'visible' && item3ID.visibility == 'visible' && item4ID.visibility != 'visible'){		
										 if(item2Height < dblHeight){	 //if item2 is not double Height(item2 is Small)	
											  	$('#item4').css('display','none');
												$('#item2').css('height',''+dblHeight+'px');
												dupItem1Height = $('#item2').height();
												smlSubheight1 = (77.26/100)*dupItem1Height;
												$('#item2 > .widget-content').css('height',''+smlSubheight1+'px');
												$('#item3').css('margin-top','-'+mrgnTop1+'px');
										  }
									}
									if(item2ID.visibility != 'visible' && item3ID.visibility == 'visible' && item4ID.visibility == 'visible'){
										$('#item4').css('margin-top','-'+mrgnTop1+'px');
										$('#item4').css('height',''+dblHeight+'px');
										dupItem1Height = $('#item4').height();
										smlSubheight1 = (77.26/100)*dupItem1Height;
										$('#item4 > .widget-content').css('height',''+smlSubheight1+'px');
									}else{
										$('#item1').css('height',''+dblHeight+'px');
										dupItem1Height = $('#item1').height();
										smlSubheight1 = (77.26/100)*dupItem1Height;
									}
									if(item3ID.visibility != 'visible'){
										 $('#item1 > .widget-content').css('height',''+smlSubheight1+'px');
										 $('#item3').css('display','none');
									}
									if(item2ID.visibility != 'visible' && item3ID.visibility != 'visible' && item4ID.visibility == 'visible'){
										 $('#item4').css('margin-top','-'+mrgnTop1+'px');
										 $('#item4').css('height',''+dblHeight+'px');
										 dupItem1Height = $('#item4').height();
										 smlSubheight1 = (77.26/100)*dupItem1Height;
										 $('#item4 > .widget-content').css('height',''+smlSubheight1+'px');
									}
									if(item2ID.visibility == 'visible' && item3ID.visibility != 'visible' && item4ID.visibility != 'visible' ){
										 $('#item2').css('height',''+dblHeight+'px');
										 dupItem1Height = $('#item2').height();
										 smlSubheight1 = (77.26/100)*dupItem1Height;
										 $('#item2 > .widget-content').css('height',''+smlSubheight1+'px');
										 $('#item4').css('display','none');
									} 
									if(item3ID.visibility == 'visible' && item2ID.visibility != 'visible' && item4ID.visibility != 'visible'){
										$('#item2').css('display','none');
										$('#item3').css('height',''+dblHeight+'px');
										$('#item1 > .widget-content').css('height',''+smlSubheight1+'px');
										$('#item3 > .widget-content').css('height',''+smlSubheight1+'px');
									}
									if(item2ID.visibility != 'visible' && item3ID.visibility != 'visible' && item4ID.visibility != 'visible'){
										$('#item1').css('width',''+item5Width+'px');
										$('#item1 > .widget-content').css('height',''+smlSubheight1+'px');
										$('#item2').css('display','none');
										$('#item3').css('display','none');
										$('#item4').css('display','none');
									} 
								}else{ /* If Item1 is duble panel  */
									 $('#item3').css('display','none');
									 if(item2ID.visibility == 'visible' && item4ID.visibility != 'visible'){
										 if(item2Height < dblHeight){
											 $('#item2').css('height',''+dblHeight+'px');
											 dupItem1Height = $('#item2').height();
											 smlSubheight1 = (77.26/100)*dupItem1Height;
											 $('#item2 > .widget-content').css('height',''+smlSubheight1+'px');
											 $('#item4').css('display','none');
										  }else{   // If Item2 is duble panel 
											 $('#item4').css('display','none');
										  }
									  }
									 if(item2ID.visibility != 'visible' && item4ID.visibility == 'visible'){
										 $('#item2').css('display','none');
										 $('#item4').css('height',''+dblHeight+'px');
										 dupItem1Height = $('#item4').height();
										 smlSubheight1 = (77.26/100)*dupItem1Height;
										 $('#item4 > .widget-content').css('height',''+smlSubheight1+'px');
									  }
									 if(item2ID.visibility != 'visible' && item4ID.visibility != 'visible'){
										 $('#item1').css('width',''+item5Width+'px');
										 $('#item1 > .widget-content').css('height',''+smlSubheight1+'px');
										 $('#item2').css('display','none');
										 $('#item4').css('display','none');
									  }
									 if(item2ID.visibility == 'visible' && item4ID.visibility == 'visible'){
											$('#item2').css('width',''+item2Width+'px');
											$('#item4').css('width',''+item4Width+'px');
											$('#item2').css('height',''+item2Height+'px');
											$('#item4').css('height',''+item4Height+'px');
									  }
									}
							 }
							/** Panel II Start**/
							if(item2ID.visibility == 'visible'){
								var mrgnTop2 =  item2Height + 5
								if(item2Height < dblHeight){
									 if(item1ID.visibility != 'visible' && item3ID.visibility != 'visible' && item4ID.visibility != 'visible'){
											$('#item2').css('width',''+item5Width+'px');
											$('#item2').css('height',''+dblHeight+'px');
											dupItem2Height = $('#item2').height();
											smlSubheight2 = (77.26/100)*dupItem2Height;
											$('#item2 > .widget-content').css('height',''+smlSubheight2+'px');
											$('#item1').css('display','none');
											$('#item3').css('display','none');
											$('#item4').css('display','none');
									 }
									if(item4ID.visibility == 'visible' && item1ID.visibility != 'visible' && item3ID.visibility != 'visible'){
											$('#item1').css('display','none');
											$('#item3').css('display','none');
											$('#item2').css('height',''+dblHeight+'px');
											$('#item4').css('height',''+dblHeight+'px');
											dupItem2Height = $('#item2').height();
											smlSubheight2 = (77.26/100)*dupItem2Height;
											$('#item2 > .widget-content').css('height',''+smlSubheight2+'px');
											$('#item4 > .widget-content').css('height',''+smlSubheight2+'px');
									 }
									if(item3ID.visibility == 'visible' && item1ID.visibility != 'visible' && item4ID.visibility != 'visible'){
											$('#item1').css('display','none');
											$('#item2').css('height',''+dblHeight+'px');
											$('#item4').css('display','none');
											$('#item3').css('height',''+dblHeight+'px');
											dupItem2Height = $('#item2').height();
											smlSubheight2 = (77.26/100)*dupItem2Height;
											$('#item2 > .widget-content').css('height',''+smlSubheight2+'px');
											$('#item3 > .widget-content').css('height',''+smlSubheight2+'px');
									 }
									if(item3ID.visibility == 'visible' && item4ID.visibility == 'visible' && item1ID.visibility != 'visible'){
											$('#item3').css('height',''+dblHeight+'px');
											dupItem2Height = $('#item3').height();
											smlSubheight2 = (77.26/100)*dupItem2Height;
											$('#item3 > .widget-content').css('height',''+smlSubheight2+'px');
											$('#item3').css('margin-top','-'+mrgnTop2+'px');
									 }
								}else{
									 if(item1ID.visibility == 'visible' && item3ID.visibility != 'visible'){
										 if(item1Height < dblHeight){
											 $('#item1').css('height',''+dblHeight+'px');
											 dupItem2Height = $('#item1').height();
											 smlSubheight2 = (77.26/100)*dupItem2Height;
											 $('#item1 > .widget-content').css('height',''+smlSubheight2+'px');
											 $('#item3').css('display','none');
										  }
									  }
									 if(item1ID.visibility != 'visible' && item3ID.visibility == 'visible'){	
										  $('#item1').css('display','none');
										  $('#item3').css('height',''+dblHeight+'px');
										  dupItem2Height = $('#item3').height();
										  smlSubheight2 = (77.26/100)*dupItem2Height;
										  $('#item3 > .widget-content').css('height',''+smlSubheight2+'px');  
									  }
									 if(item1ID.visibility != 'visible' && item3ID.visibility != 'visible'){
										  $('#item2').css('width',''+item5Width+'px');
										  $('#item2').css('height',''+dblHeight+'px');
										  dupItem2Height = $('#item2').height();
										  smlSubheight2 = (77.26/100)*dupItem2Height;
										  $('#item2 > .widget-content').css('height',''+smlSubheight2+'px');
										  $('#item1').css('display','none');
										  $('#item3').css('display','none');
									  }
									 if(item1ID.visibility == 'visible' && item3ID.visibility == 'visible'){
											$('#item1').css('width',''+item1Width+'px');
											$('#item3').css('width',''+item3Width+'px');
											$('#item1').css('height',''+item1Height+'px');
											$('#item3').css('height',''+item3Height+'px');
									  }
									}
							 }
							 
							/** Panel III Start**/
							if(item3ID.visibility == 'visible'){
									 if(item1ID.visibility != 'visible' && item2ID.visibility != 'visible' && item4ID.visibility != 'visible'){
										$('#item3').css('width',''+item5Width+'px');
										$('#item3').css('height',''+dblHeight+'px');
										dupItem3Height = $('#item3').height();
										smlSubheight3 = (77.26/100)*dupItem3Height;
										$('#item3 > .widget-content').css('height',''+smlSubheight3+'px');
										$('#item1').css('display','none');
										$('#item2').css('display','none');
										$('#item4').css('display','none');
									  }
									 if(item4ID.visibility == 'visible' && item1ID.visibility != 'visible' && item2ID.visibility != 'visible'){
										$('#item1').css('display','none');
										$('#item2').css('display','none');
										$('#item3').css('height',''+dblHeight+'px');
										$('#item4').css('height',''+dblHeight+'px');
										dupItem3Height = $('#item3').height();
										smlSubheight3 = (77.26/100)*dupItem3Height;
										$('#item3 > .widget-content').css('height',''+smlSubheight3+'px');
										$('#item4 > .widget-content').css('height',''+smlSubheight3+'px');
									 }
							 }				 
							/** Panel IV Start**/
							if(item4ID.visibility == 'visible'){
								 if(item1ID.visibility != 'visible' && item2ID.visibility != 'visible' && item3ID.visibility != 'visible'){
									$('#item4').css('width',''+item5Width+'px');
									$('#item4').css('height',''+dblHeight+'px');
									dupItem4Height = $('#item4').height();
									smlSubheight4 = (77.26/100)*dupItem4Height;
									$('#item4 > .widget-content').css('height',''+smlSubheight4+'px');
									$('#item1').css('display','none');
									$('#item2').css('display','none');
									$('#item3').css('display','none');
								  }
							 }
				}// End Else - All Panels not Display
				 				 
				/*  End - Page Align Before Capture */
				setTimeout(function(){
			        SVGtoCanvasFun(getID);		
					if ($('#'+getID+' svg').length > 0){
						$('#'+getID+' svg').each(function(){
							var svgParentId = $(this).parent().get(0).id
							document.getElementById(svgParentId).style.display = 'none';
							$('#'+getID+' img').css({ "display":"inline-block"});	 
						});
					 }
					$(".fa").css({ "display":"none"});
					$("ul.dropdown>li.subMenu>ul").css({ "display":"none"});
					if($('.dataTables_wrapper').length > 0){
						$('.dataTables_wrapper >.dataTables_scroll > .dataTables_scrollBody > .dataTable thead').css({ "display":"none"});
					}
					fnRemoveDataTable(); // Remove DataTable Before Export
					setTimeout(function(){
					 	html2canvas(document.getElementById(getID),{
						  	onrendered: function (canvas) {
						        var dataIMG  = canvas.toDataURL("image/png");
								if(dataIMG !="" && dataIMG !="undefined" && dataIMG !=null){
									$.ajax({ 
										url: 'exporToPDF.html?',
							 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
							 		 	data: {stockID : dataIMG, reportId:getID ,reportTitle: ExpoTitle},
									 	success: function (data, textStatus){
										  document.getElementById('textimgloading').value ="0";
									 	  var reportTitleTmp = encodeURIComponent(ExpoTitle); 
									 	  var myWindow =("ExportXlsServlet?fileType=.pdf&fileName="+reportTitleTmp+".pdf")
									       window.open(myWindow);
									       dataIMG ="";									       
									 	},error: function (XMLHttpRequest, textStatus, errorThrown) {
									        $.msgBox({
												title:"<message:message code='error' javaScriptEscape='true' />",
											    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
											    type:"error"
											});
		   								},complete: function (){
		   								  if($('#'+getID+' svg').length > 0){
											  $('#'+getID+' svg').each(function(){
												  var svgParentId = $(this).parent().get(0).id
												  var svg2ndParent = $(this).parent().parent().get(0).id
												  if(document.getElementById(svgParentId).style.display =='none' ){
												  	document.getElementById(svgParentId).style.display = 'inline-block';
												  	$('#'+svg2ndParent+' img').remove();
												  } 						 
											  });
											}
									        $('.fa').css({ "display":"inline-block"});
									        if ($('.dataTables_wrapper').length > 0){
											   	$('.dataTables_wrapper >.dataTables_scroll > .dataTables_scrollBody > .dataTable thead').css({ "display":"block"});
										    }
										   	if(dblHeight <= item1Height){
										    	 $('#item3').css({'display':'none'});
										    	 $('#item1').css({'height':''+oldsmlSubheight1+'px'});
										    	 $('#item1 > .widget-content').css('height',''+oldsmlSubheight1+'px');
											}else{
												  $('#item3').css({'display':'block'});
											} 							   
										    if(dblHeight <= item2Height){
										    	 $('#item4').css({'display':'none'});
										    	 $('#item2').css({'height':''+oldsmlSubheight2+'px'});
										    	 $('#item2 > .widget-content').css('height',''+oldsmlSubheight2+'px');
										    }else{
												 $('#item4').css({'display':'block'});
										    }  
											$('#item1').css({'height':''+item1Height+'px','margin':'5px','display':'block'});
											$('#item2').css({'height':''+item2Height+'px','margin':'5px','display':'block'});
											$('#item3').css({'height':''+item3Height+'px','margin':'5px'});
											$('#item4').css({'height':''+item4Height+'px','margin':'5px'});
											$('#item5').css({'height':''+item5Height+'px','margin':'5px','display':'block'});
											 
											$('#item1').css({'width':''+item1Width+'px'});
											$('#item2').css({'width':''+item2Width+'px'});
											$('#item3').css({'width':''+item3Width+'px'});
											$('#item4').css({'width':''+item4Width+'px'});
											$('#item5').css({'width':''+item5Width+'px'});
											
											$('#item1 > .widget-content').css('height',''+oldsmlSubheight1+'px');
											$('#item2 > .widget-content').css('height',''+oldsmlSubheight2+'px');
											$('#item3 > .widget-content').css('height',''+oldsmlSubheight3+'px');
											$('#item4 > .widget-content').css('height',''+oldsmlSubheight4+'px');
											setTimeout(function(){
												$('#dialog').html('');
												document.getElementById('dialog').style.display = 'none';
											 	document.getElementById('dialog_overlay').style.display = 'none';
											 	document.getElementById('dialog_overlay').style.opacity = '0.3';
												widgetExportPanelHeightTrig();
												fnCallDataTable();// DataTable Call After Export 
											 },200); 
		   								}  								 
						 		  }); // End Ajax
								}      
						  	}// Onrender html2canvas	 	 	
						  });// End html2canvas	 
						},1000);  
		 		 },1000);     
		 }  
}

// End Multiple charts Export
function SVGtoCanvasFun(id){
	  if ($('#'+id+' svg').length > 0){	
		  $('#'+id+' svg').each(function(){
				 var chartContainer = $(this).parent().parent().get(0)
				 var chartDoc = chartContainer.ownerDocument;
				 var img = chartDoc.createElement('img');
				 	 img.src = getImgData(chartContainer);
		 });
	 } 
}
function getImgData(chartContainer) {
    var chartArea = chartContainer.getElementsByTagName('svg')[0].parentNode;
    var svg = chartArea.innerHTML;
    	svg = svg.replace(/>\s+/g, ">").replace(/\s+</g, "<");
    var chartDoc = chartContainer.ownerDocument;
    var canvas = chartDoc.createElement('canvas');
    canvas.setAttribute('width', (chartArea.offsetWidth * 5));
    canvas.setAttribute('height', (chartArea.offsetHeight * 5));        
    canvas.setAttribute(
        'style',
        'position: absolute; ' +
        'top: ' + (-chartArea.offsetHeight * 2) + 'px;' +
        'left: ' + (-chartArea.offsetWidth * 2) + 'px;');
    canvg(canvas, svg);
	var imgData1 = canvas.toDataURL('image/png');
	// For Bottom chart Item5 - lower resolution
	var Panel5 = $(chartContainer).parent().parent().parent().get(0);
	if(Panel5.id =="item5"){
		$(chartContainer).append("<img src='"+imgData1+"' id='SVGimgID' alt='' style='display:block; position:relative; margin-top:-5px; margin-left:-5px; width:100%;' />");
	}else{
		$(chartContainer).append("<img src='"+imgData1+"' id='SVGimgID' alt='' style='display:block; position:relative; margin-top:-5px; margin-left:-5px;' />");
	}
return imgData1;     	 
}	

function isValidTableName(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ_0123456789 ").indexOf(keychar) > -1))
		return true;
	else
		return false;
} 
</script>
<div id="splitterContainer">
	<form NAME="frm_widget" METHOD="POST" id="frm_widget">
		<input type="hidden" name="promptString1" id="txtPromptString1" value=""/>
	<%if(list != null && list.size()>0 && context != null && "Y".equalsIgnoreCase(context.getEnableWidgets())){%>
	<div id="leftPane">
		<a href="#leftpanel3" id="show_split"><img id="minimizeWid" src="images/mini-right.gif"/></a>
	</div>	
	<!-- leftpanel  -->
	<div data-role="panel" id="leftpanel3" style="display:none;" data-animate="true" data-position="left" data-display="overlay"  data-dismissible="false" data-theme="a">
		<div class="panel-content">
			<div id="panel-button">
				 <div id="leftcontainer">
				 	 <table cellspacing="" cellpadding="" style="width: 100%;">
				 		<tbody>
				 			<tr>
				 				<td><img src="images/save_widget.png" onclick="saveReport()" style="cursor:pointer;margin-left: 10px;"/></td>
				 				<td><img src="images/Discard_widget.png" onclick="discardReport()" style="cursor:pointer;"/></td>
				 				<td><img src="images/Export_widget.png" onclick="exportAll()" style="cursor:pointer;"/></td>
							</tr>
						</tbody>
					  </table>
				</div>
			</div>
							 <input class=" x-form-text x-form-field widgetSearch" class="widgetSearch" name="widgetSearch" placeholder="  Search" id="widgetSearch" value="" maxlength="45" onkeypress="return isValidTableName(event,this)" onkeyup="return isValidTableName(event,this)" onblur="isValidTableName(event,this)" type="text" style="background-color:white !important;border:1px solid #29abe1 !important;">

			<div id="side-menu"  style="visibility: visible;">
		    	 <ul data-theme="d" data-animate="true" data-icon="false" data-divider-theme="d" data-inset="true"  data-role="listview" style="overflow:auto; ">
				 	<% if (list != null && list.size()>0){
				   		 for (Ctr = 0; Ctr < list.size(); Ctr++){
				   			ReportStgVb	vObjWidget = (ReportStgVb) list.get(Ctr);
				   			String date="";
				   			String scalingFactor=vObjWidget.getDataColumn16();

					 %>
					 <%if("M_MONYYYY".equalsIgnoreCase(vObjWidget.getDataColumn13())){
							 date=dateFmtM_MONYYYY;
					   }else if("D_DDMONYYYY".equalsIgnoreCase(vObjWidget.getDataColumn13())){
						   	date=dateFmtD_DDMONYYYY;
					   }else if("D_MONYYYY".equalsIgnoreCase(vObjWidget.getDataColumn13())){
						   	date=dateFmtD_MONYYYY;
					   }else if("NA".equalsIgnoreCase(vObjWidget.getDataColumn13())){
						   date="";
					   }else{
						   date="";
					   }%>
			
					<li id="side<%=Ctr%>"  data-scalingfactor='<%=scalingFactor%>' data-id='<%=vObjWidget.getDataColumn1()%>' data-date='<%=date%>'  data-title='<%=vObjWidget.getDataColumn2()%>' data-height='<%=vObjWidget.getDataColumn7()%>' data-width='<%=vObjWidget.getDataColumn6()%>' data-procedure='<%=vObjWidget.getDataColumn3()%>'  data-displaytype='<%=vObjWidget.getDataColumn15()%>' data-description='<%=vObjWidget.getDataColumn14()%>' class="<%=vObjWidget.getDataColumn6()%>"><a id="side<%=Ctr%>" <%if("Y".equalsIgnoreCase(vObjWidget.getDataColumn6())){%>	style="background-image: linear-gradient(to right bottom, #0bd0de 0%, #0bd0de 100%) !important;background-image: -ms-linear-gradient(to right bottom, #0bd0de 0%, #0bd0de 100%) !important;background-image: -ms-linear-gradient(top left, #0bd0de 0%, #0bd0de 100%);background-image: -moz-linear-gradient(top left, #0bd0de 0%, #0bd0de 100%);background-image: -o-linear-gradient(top left, #0bd0de 0%, #0bd0de 100%);background-image: -webkit-gradient(linear, left top, right bottom, color-stop(0, #0bd0de), color-stop(1, #0BD0DE));background-image: -webkit-linear-gradient(top left, #0bd0de 0%, #0BD0DE 100%);background-image: linear-gradient(to bottom right, 0bd0de 0%, #0BD0DE 100%);filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#0bd0de', endColorstr='#0BD0DE');" <%}%>
 href="#" class="leftmenu"><%=vObjWidget.getDataColumn2()%></a><span class="icon" id="<%=vObjWidget.getDataColumn7()%>" style="display:none;"><%=vObjWidget.getDataColumn3()%></span></li>
					<input type="hidden" name="txtReportside<%=Ctr%>" id="txtReportside<%=Ctr%>" value="<%=vObjWidget.getDataColumn1()%>"/>
					<%}
					 }%>  
					</ul>
		</div>
		</div>
	</div>
	<!-- leftpanel ---->
	<%}%>
	<!-- Rightpanel --->
	<div id="rightPane">

		<div id="sortable">
		    <input type="hidden" name="txtWidgetCount" id="txtWidgetCount" value=""/>
		    <input type="hidden" name="txtReportId1" id="txtReportId1" value=""/>
		    <input type="hidden" name="txtReportId2" id="txtReportId2" value=""/>
		    <input type="hidden" name="txtReportId3" id="txtReportId3" value=""/>
		    <input type="hidden" name="txtReportId4" id="txtReportId4" value=""/>
		    <input type="hidden" name="txtReportId5" id="txtReportId5" value=""/>
		    <input type="hidden" name="textimgloading" id="textimgloading" value="">
		    <input type="hidden" name="textimgloading1" id="textimgloading1" value="">	
		   
		    <div id="item1" class="panel" style="display:block;">
		        <div class="widget-head" id="panel1_header">
						 <h3 class="panel1_content" id="widget-head-content" ><message:message code="widget"/>1</h3>
					 	 <a href="#" class="ui-link" onclick="closePanel(this.parentNode.id);"><i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3;  margin-right: 4px;"></i></a>
					 	 <div style="position: relative;float: right;">	
					 	 	<ul class="dropdown" style="position:absolute;right:0px;">
	    						<li class="subMenu">
				      			     <ul>
		      					     	<li><a onClick="exportAll(this.parentNode);"  href="#"><message:message code="export"/></a></li>
		      	      			     </ul>        
	    						</li>
	    				 	</ul>
	    				 </div>
	    				 <div class="panel1_datecontent" id="widget-head-datecontent" style="font-family:Arial;font-size:12px;font-weight:bold;float: right;margin-right: 22px;padding: 3px 4px;"></div>
	    				 <div class="panel1_scaling" id="widget-head-scaling" style="font-family:Arial;font-size:12px;font-weight:bold;float: right;margin-right: 22px;padding: 3px 4px;"></div>
					</div>
		     		<div id="panel1_content" class="widget-content"></div>  
		     </div>
		        
       	    <div id="item2" class="panel" style="display:block;"> 
        		<div class="widget-head" id="panel2_header" >
					  <h3 class="panel2_content" id="widget-head-content"><message:message code="widget"/>2</h3>
					  <a href="#" class="ui-link" onclick="closePanel(this.parentNode.id);"><i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3;  margin-right: 4px;"></i></a>
					   	 <div style="position: relative;float: right;">	
					 	 	<ul class="dropdown" style="position:absolute;right:0px;">
	    					  <li class="subMenu">
			      			     <ul>
			      					<li><a onClick="exportAll(this.parentNode);"  href="#"><message:message code="export"/></a></li>
		      				     </ul>        
	    					</li>
	    				 </ul>
	    				</div>
	    				<div class="panel2_datecontent" id="widget-head-datecontent" style="font-family:Arial;font-size:12px;font-weight:bold;float: right;margin-right: 22px;padding: 3px 4px;"></div>
	    			    <div class="panel2_scaling" id="widget-head-scaling" style="font-family:Arial;font-size:12px;font-weight:bold;float: right;margin-right: 22px;padding: 3px 4px;"></div>
	    				
				</div>
	        	<div id="panel2_content" class="widget-content"></div> 
         	</div>
   
            <div id="item3" class="panel" style="display:block;"> 
        		<div class="widget-head" id="panel3_header">
					  <h3 class="panel3_content" id="widget-head-content"><message:message code="widget"/>3</h3>
					  <a href="#" class="ui-link" onclick="closePanel(this.parentNode.id);"><i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3;  margin-right: 4px;"></i></a>
					  <div style="position: relative;float: right;">	
					 	 	<ul class="dropdown" style="position:absolute;right:0px;">
	    						<li class="subMenu">
			      			     <ul>
		 					 		<li><a onClick="exportAll(this.parentNode);"  href="#"><message:message code="export"/></a></li>
		      	     			 </ul>        
	    					</li>
	    				 </ul>
	    				 </div>
	    				<div class="panel3_datecontent" id="widget-head-datecontent" style="font-family:Arial;font-size:12px;font-weight:bold;float: right;margin-right: 22px;padding: 3px 4px;"></div>
	    				<div class="panel3_scaling" id="widget-head-scaling" style="font-family:Arial;font-size:12px;font-weight:bold;float: right;margin-right: 22px;padding: 3px 4px;"></div>
					</div>
        		<div id="panel3_content" class="widget-content"></div> 
         	</div>
		     
            <div id="item4" class="panel" style="display:block;"> 
	           <div class="widget-head" id="panel4_header">
					  <h3 class="panel4_content" id="widget-head-content"><message:message code="widget"/>4</h3>
					  <a href="#" class="ui-link" onclick="closePanel(this.parentNode.id);"><i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3;  margin-right: 4px;"></i></a>
					   <div style="position: relative;float: right;">	
					 	 	<ul class="dropdown" style="position:absolute;right:0px;">
	    					<li class="subMenu">
		      			     <ul>
		      		 			<li><a onClick="exportAll(this.parentNode);"  href="#"><message:message code="export"/></a></li>
		      				 </ul>        
    					</li>
    				 </ul>
    				 </div>
	    			<div class="panel4_datecontent" id="widget-head-datecontent" style="font-family:Arial;font-size:12px;font-weight:bold;float: right;margin-right: 22px;padding: 3px 4px;"></div>
	    			<div class="panel4_scaling" id="widget-head-scaling" style="font-family:Arial;font-size:12px;font-weight:bold;float: right;margin-right: 22px;padding: 3px 4px;"></div>
					</div>
	        	<div id="panel4_content" class="widget-content"></div> 
		  </div>

		  <div id="item5" class="panel"  style="display:block;">
	       	 <div class="widget-head" id="panel5_header">
					  <h3 class="panel5_content" id="widget-head-content"><message:message code="widget"/>5</h3>
					  <a href="#" class="ui-link" onclick="closePanel(this.parentNode.id);"><i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3;  margin-right: 4px;"></i></a>
					   <div style="position: relative;float: right;">	
					 	 	<ul class="dropdown" style="position:absolute;right:0px;">
	    					<li class="subMenu">
		      			     <ul>
		      			     	<li><a onClick="exportAll(this.parentNode);"  href="#"><message:message code="export"/></a></li>
		      			     </ul>
    					</li>
    				 </ul>
    				  </div>
	    			<div class="panel5_datecontent" id="widget-head-datecontent" style="font-family:Arial;font-size:12px;font-weight:bold;float: right;margin-right: 22px;padding: 3px 4px;"></div>
	    			<div class="panel5_scaling" id="widget-head-scaling" style="font-family:Arial;font-size:12px;font-weight:bold;float: right;margin-right: 22px;padding: 3px 4px;"></div>
				  </div>
		          <div id="panel5_content" class="widget-content"></div>  
		    </div>

		</div>
	</div>
	<!-- Rightpanel --->
 </form>
 
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;margin-right:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title">&nbsp;</span>
	</div>
	<div class="slidingDiv" style="display: block;height:500px;"></div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
</div>

<script type="text/javascript">

	document.getElementById('dialog').style.display='none';
	document.getElementById('dialog_overlay').style.display='none';
	
	$(document).ready(function(){
	  
	  var promptString1 = document.getElementById('txtPromptString1').value;
	  if(stringHasValue(promptString1)){
		 $('.log2contentprompt').html(promptString1);
	  }else{
	   	$('.log2contentprompt').html('<b style="color:#15428b;">Legal Vehicle : </b>'+defPromptDesc+'');
	   	document.getElementById('txtPromptString1').value=defPrompt;
	  }
	  
	  if(sessionStorage.getItem("isHomeScreen")=="1"){
		document.getElementById('dialog').style.display='block';
		document.getElementById('dialog_overlay').style.display='block';
		$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	  }
	  if(document.getElementById('frmWidgetsConfiguration')){
	  }else{
	 	widgetPanelHeightTrig();
	  }
	  if(sessionStorage.getItem("isHomeScreen")=="1"){
		document.getElementById('dialog').style.display='none';
		document.getElementById('dialog_overlay').style.display='none';
	  }
	});
	
  function widgetPanelHeightTrig(){
	
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-135;
	var target=minusHeight/3;
	var sep=target*65/100;
	var assignsep=(target-sep)/2;
	var assignscroll=target+assignsep-60;
	var widgetItemHeight=target+assignsep;
	var widgetPanelHeight=target+assignsep-35;
	
	for (var i = 1; i < 5; i++){
		var heightflag=$('#panel'+i+'_header > a.ui-link').attr('data-widgetheightflag');
		var widthflag=$('#panel'+i+'_header > a.ui-link').attr('data-widgetwidthflag');
	    if(heightflag=="Y"){
			$('#item'+i+'').height(((widgetItemHeight)*2)+12);
			$('#panel'+i+'_content').height(((widgetItemHeight)*2)-24);
			$('#panel'+i+'_content > #dddd').height(((widgetItemHeight)*2)-24);
		}else{
			$('#sortable > div#item'+i+'').height(target+assignsep);
			$('#panel'+i+'_content').height(widgetPanelHeight);
			$('#panel'+i+'_content > #dddd').height(widgetPanelHeight);
		}
	}
	$('#sortable > div#item5').height(sep);
	$('#panel5_content').height($('#sortable > div#item5').height()-35);

	var rightPaneHeight=$('#rightPane').height();
	var sortableHeight=$('#sortable').height();
	
	$('.panel-content').height(rightPaneHeight-27);
	if(sessionStorage.getItem("isFirstTimeLogin")=="1"){
		if(userPrefWidgetsList>0){ 
	 		userPrefWidgets();
		}else{
			$('#show_split img').trigger('click');
		}
	}
}
var widgetPanel1 = 0;
var widgetPanel1Collection =new Array();
var widgetPanel2 = 0;
var widgetPanel2Collection =new Array();
var widgetPanel3 = 0;
var widgetPanel3Collection =new Array();
var widgetPanel4 = 0;
var widgetPanel4Collection =new Array();
var widgetPanel5 = 0;
var widgetPanel5Collection =new Array();

function userPrefWidgets(){
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-135;
	var target=minusHeight/3;
	var sep=target*65/100;
	var assignsep=(target-sep)/2;
	var assignscroll=target+assignsep-60;
	var widgetItemHeight=target+assignsep;
	var widgetPanelHeight=target+assignsep-35;
	<%
	userPrefWidgetsList = (ArrayList)httpses.getAttribute("userPrefWidgets");
	if(userPrefWidgetsList != null && !userPrefWidgetsList.isEmpty()){
		HashMap<String,Object> hashMap = (HashMap) httpses.getAttribute("userPrefWidgetsData");
		userPrefWidgetDataSize = hashMap != null ? hashMap.size():0;
	for (int i=0; i<hashMap.size(); i++) {
	%>
		var value='<%=userPrefWidgetsList.get(i).getDataColumn1()%>';
		var widgetid='<%=userPrefWidgetsList.get(i).getDataColumn1()%>';
		var methodtitle='<%=userPrefWidgetsList.get(i).getDataColumn2()%>';
		var widthflag='<%=userPrefWidgetsList.get(i).getDataColumn6()%>';
		var heightflag='<%=userPrefWidgetsList.get(i).getDataColumn7()%>';
		var seq='<%=userPrefWidgetsList.get(i).getDataColumn10()%>';
		var methodname='<%=userPrefWidgetsList.get(i).getDataColumn14()%>';
		var displaytype='<%=userPrefWidgetsList.get(i).getDataColumn12()%>';
		var dateFormat='<%=userPrefWidgetsList.get(i).getDataColumn13()%>';
		var scalingFactor='<%=userPrefWidgetsList.get(i).getDataColumn16()%>';

		<%if("M_MONYYYY".equalsIgnoreCase(userPrefWidgetsList.get(i).getDataColumn13())){%>
			dateFormat=dateFmtM_MONYYYY;
		<%}else if("D_DDMONYYYY".equalsIgnoreCase(userPrefWidgetsList.get(i).getDataColumn13())){%>
			dateFormat=dateFmtD_DDMONYYYY;
		<%}else if("D_MONYYYY".equalsIgnoreCase(userPrefWidgetsList.get(i).getDataColumn13())){%>
			dateFormat=dateFmtD_MONYYYY;
		<%}else if("NA".equalsIgnoreCase(userPrefWidgetsList.get(i).getDataColumn13())){%>
			dateFormat="";
		<%}else{%>
			dateFormat="";
		<%}%>
			
		$('.panel'+seq+'_content').html(methodtitle);
		$('.panel'+seq+'_datecontent').html(dateFormat);
		$('.panel'+seq+'_scaling').html(scalingFactor);

		if(seq=="1" || seq=="4"){
			$('.panel'+seq+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+seq+'_datecontent').css('color','#6BAA01');
		}
		$('#panel'+seq+'_content > #dddd').height($('#panel'+seq+'_content').height());
		$('#panel'+seq+'_content > #dddd').width($('#panel'+seq+'_content').width());
		$('#panel'+seq+'_header > a.ui-link').attr('data-widgetheightflag',heightflag);
		$('#panel'+seq+'_header > a.ui-link').attr('data-widgetwidthflag',widthflag);
		$('#panel'+seq+'_header > a.ui-link').attr('data-widgetmethodname',methodname);
		$('#panel'+seq+'_header > a.ui-link').attr('data-widgetmethodtitle',methodtitle);
		$('#panel'+seq+'_header > a.ui-link').attr('data-widgetmethoddate',dateFormat);
		$('#panel'+seq+'_header > a.ui-link').attr('data-widgetmethodscaling',scalingFactor);
		
		$('#panel'+seq+'_header > a.ui-link').attr('id',widgetid);
	if(document.getElementById('item'+seq+'')){
		document.getElementById('item'+seq+'').style.visibility='visible';
		document.getElementById('item'+seq+'').style.display='block';
	}	
	<%if("C".equalsIgnoreCase(userPrefWidgetsList.get(i).getDataColumn12())){%>

		if(heightflag=="Y"){
			$('#item'+seq+'').height(((widgetItemHeight)*2)+11);
			$('#panel'+seq+'_content').height(((widgetItemHeight)*2)-24);
			 	if(seq =="2" || seq=="4"){
			    $('#item2').css('float','right');
				$('#item2').css('margin-right','14px');
				$('#item4').css('float','right');
				$('#item4').css('margin-right','14px');
				if(document.getElementById('item4')){
					document.getElementById('item4').style.visibility='hidden';
				    document.getElementById('item4').style.display='none';
				}    
			}
		 	if(document.getElementById('item3') && (seq =="1" || seq=="3")){
				document.getElementById('item3').style.visibility='hidden';
			    document.getElementById('item3').style.display='none';
			}
		}
		
		var chartData = '<%=hashMap.get(userPrefWidgetsList.get(i).getDataColumn1()).toString().replaceAll("'", "\"")%>';
		var chartProcedure = '<%=userPrefWidgetsList.get(i).getDataColumn3()%>';
			 if(chartData != null && chartData != '' && chartData.trim()!="" && chartData.trim()!="0"){
				 if(chartProcedure == "NONE"){
					 //setTimeout(function(){
					 	eval("WidgetVC("+seq+",'"+methodtitle+"','"+methodname+"','"+chartData+"','')");
					 	/* if(displaytype == "C"){
					 		eval("WidgetVC("+seq+",'"+methodtitle+"','"+methodname+"','','')");
				        }else{
				    	   eval("WidgetVCList("+dropidlevel+",'"+methodtitle+"','"+methodname+"','','"+methoddate+"', '')");
				        } */
					 //},1000);
					 
				 }else{
					 eval("Widget"+methodname+"("+seq+",'"+methodtitle+"','"+methodname+"','"+chartData+"')");					 
				 }
			 }else{
				 $('#panel'+seq+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		 	 }
	<%}else{%>

		 var data<%=userPrefWidgetsList.get(i).getDataColumn1()%> ="<%=hashMap.get(userPrefWidgetsList.get(i).getDataColumn1()).toString().replaceAll("\\r\\n", "").replaceAll("\"", "\\\\'")%>";
	 	
		  if(data<%=userPrefWidgetsList.get(i).getDataColumn1()%> != null && data<%=userPrefWidgetsList.get(i).getDataColumn1()%> != '' && data<%=userPrefWidgetsList.get(i).getDataColumn1()%>.trim()!="" && data<%=userPrefWidgetsList.get(i).getDataColumn1()%>.trim()!="0"){
			$('#panel'+seq+'_content').html(data<%=userPrefWidgetsList.get(i).getDataColumn1()%>);
		  }else{
			  $('#panel'+seq+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		  }
		  
		 <%if("WIDG0088".equalsIgnoreCase(userPrefWidgetsList.get(i).getDataColumn1())){%>
		 		var output=$('#panel'+seq+'_content').html();
		  		var dataCont= output.split("$$$$$");
		 		var lstBusinessDate  = dataCont[1];
		 			output = dataCont[0];
			 		$('.panel'+seq+'_datecontent').html(lstBusinessDate);
			 		$('#panel'+seq+'_content > #spanFunded').remove();
			 		$('#panel'+seq+'_content > #lstbusinessDate').remove();
			 		$('#lstbusinessDate option:last').attr('selected','selected');
		 <% }%>
		  
		$('#panel'+seq+'_content > #dddd').height($('#panel'+seq+'_content').height());
		$('#panel'+seq+'_content > #dddd').width($('#panel'+seq+'_content').width());
		$('#panel'+seq+'_content').append('<input type="hidden" id="widgetname" value="'+methodtitle+'"/>');
		$('#panel'+seq+'_content').append('<input type="hidden" id="widgetmethodname" value="'+methodname+'"/>');
			reinitializeDataTable();
	<%}%>
			/*Rekha -Start*/
	    if(widthflag == "Y"){
	    	if(seq=="1" || seq=="2"){
	    		$('#item'+seq+'').css('width','calc(100% - 20px)');
	    		if(seq="1"){
					document.getElementById('item2').style.display='none';
	    		}else{
	    			document.getElementById('item1').style.display='none';
	    		}
	    	}else if(seq=="3" || seq=="4"){
	    		$('#item'+seq+'').css('width','calc(100% - 20px)');
	    		if(seq="3"){
					document.getElementById('item4').style.display='none';
	    		}else{
	    			document.getElementById('item3').style.display='none';
	    		}
	    	}
	    }
	    /*Rekha -End*/
	<%}}%>
}
$(window).resize(function(){
	if(document.getElementById('frmWidgetsConfiguration')){
	}else{
		widgetExportPanelHeightTrig();
		reinitializeDataTable();
	}
});

function reinitializeDataTable(){

	/* if($('#table-example-1-wrapper').length){
		var myHeight=window.innerHeight;
		if(myHeight<=800){
			$('#table-example-1 th').css('padding','0.3em');
			$('#table-example-1 th, #table-example-1 td').css('padding','0.1rem 1rem');
			$('#table-example-1 td').css('font-size','14px');
		}else{
			$('#table-example-1 th').css('padding','0.5em');
			$('#table-example-1 th, #table-example-1 td').css('padding','0.5rem 1rem');
			$('#table-example-1 td').css('font-size','16px');
		} 
	}
	if($('#loa').length){
		var myHeight=window.innerHeight;
		if(myHeight<=800){
			$('#loa tbody tr td').css('font-size','12px');
			$('#loa tbody tr td').css('padding','2px');
		}else{
			$('#loa tbody tr td').css('font-size','18px');
			$('#loa tbody tr td').css('padding','5px');
		} 
	} */
	if($('#demoLoansAdv').length){
		  $('#demoLoansAdv').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
			var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var tabSpanH=$('.intAssetCls').height()+7;
 			var assignscroll=target+assignsep-60-tabSpanH+"px";
			$('#demoLoansAdv_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
 	        $('#demoLoansAdv_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);

 	    	if(myHeight<=800){
 	    		$('table#demoLoansAdv tbody th, table#demoLoansAdv tbody td').css('padding-top','2px');
 	    		$('table#demoLoansAdv tbody th, table#demoLoansAdv tbody td').css('padding-bottom','2px');
 	    	}else{
 	    		$('table#demoLoansAdv tbody th, table#demoLoansAdv tbody td').css('padding-top','4px');
 	    		$('table#demoLoansAdv tbody th, table#demoLoansAdv tbody td').css('padding-bottom','4px');
 	    	}  
 	   }
	if($('#demo5').length){
		  $('#demo5').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
			var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var tabSpanH=$('.intAssetCls').height()+7;
 			var assignscroll=target+assignsep-60-tabSpanH+"px";
			$('#demo5_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
 	        $('#demo5_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);

 	    	if(myHeight<=800){
 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-top','2px');
 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-bottom','2px');
 	    	}else{
 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-top','4px');
 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-bottom','4px');
 	    	}  
 	   }
	if($('#demo1').length){
		  $('#demo1').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
 			var minusHeight=myHeight-135;
 			var target=minusHeight/3;
 			var sep=target*65/100;
 			var assignsep=(target-sep)/2;
 			var assignscroll=target+assignsep-60+"px";
 			
 			  $('#demo1_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
 	          $('#demo1_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
 	    	 if(myHeight<=800){
 	    		$('table#demo1 tbody td').css('padding-top','2px');
 	    		$('table#demo1 tbody td').css('padding-bottom','2px');
 	    	 }else{
 	    		$('table#demo1 tbody td').css('padding-top','4px');
 	    		$('table#demo1 tbody td').css('padding-bottom','4px');
 	    	} 
	}

	if($('#demo2').length){
		  $('#demo2').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
 			var minusHeight=myHeight-135;
 			var target=minusHeight/3;
 			var sep=target*65/100;
 			var assignsep=(target-sep)/2;
 			var assignscroll=target+assignsep-60+"px";
 			
 			  $('#demo2_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
 	          $('#demo2_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
 	    	 if(myHeight<=800){
 	    		$('.imgRed').css('width','14px');
 	    		$('.imgRed').css('height','14px');
 	    		$('table#demo2 tbody td').css('padding-top','2px');
 	    		$('table#demo2 tbody td').css('padding-bottom','2px');
 	    	 }else{
 	    		$('.imgRed').css('width','22px');
 	    		$('.imgRed').css('height','18px');
 	    		$('table#demo2 tbody td').css('padding-top','4px');
 	    		$('table#demo2 tbody td').css('padding-bottom','4px');
 	    	}
	}
	if($('#demo4').length){
	   $('#demo4').dataTable({
	        "scrollY": 200,
	        "scrollX": true,
	        "paging":   false,
	        "ordering": false,
	        "info":     false,
	        "searchable": false,
	        "destroy":true
	    });
	  	$('.dataTables_filter').css('display','none');
	  		var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var tabSpanH=$('.intAnlysisCls').height()+7;
			var assignscroll=target+assignsep-60-tabSpanH+"px";
 			
		  $('#demo4_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
          $('#demo4_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
	}
	
	if($('#demo8').length){
		   $('#demo8').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
 			var minusHeight=myHeight-135;
 			var target=minusHeight/3;
 			var sep=target*65/100;
 			var assignsep=(target-sep)/2;
 			var tabSpanH=$('.intDepositComp').height()+7;
 			var assignscroll=target+assignsep-60-tabSpanH+"px";
 		
 			  $('#demo8_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
 	          $('#demo8_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
 	       
	    	if(myHeight<=800){
	    		$('table#demo8 tbody td').css('font-size','16px');
	    		$('table#demo8 tbody th, table#demo8 tbody td').css('padding-top','2px');
	    		$('table#demo8 tbody th, table#demo8 tbody td').css('padding-bottom','2px');
	    	}else{
	    		$('table#demo8 tbody th, table#demo8 tbody td').css('font-size','18px');
	    		$('table#demo8 tbody th, table#demo8 tbody td').css('padding-top','4px');
	    		$('table#demo8 tbody th, table#demo8 tbody td').css('padding-bottom','4px');
	    	}
	}
	if($('#demo9').length){
		  $('#demo9').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
 			var minusHeight=myHeight-135;
 			var target=minusHeight/3;
 			var sep=target*65/100;
 			var assignsep=(target-sep)/2;
 			var tabSpanH=$('.intInvestmentComp').height()+7;
 			var assignscroll=target+assignsep-60-tabSpanH+"px";
 		
 			  $('#demo9_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
 	          $('#demo9_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);

 	    	if(myHeight<=800){
 	    		$('table#demo9 tbody td').css('font-size','16px');
 	    		$('table#demo9 tbody th, table#demo9 tbody td').css('padding-top','2px');
 	    		$('table#demo9 tbody th, table#demo9 tbody td').css('padding-bottom','2px');
 	    	}else{
 	    		$('table#demo9 tbody th, table#demo9 tbody td').css('font-size','18px');
 	    		$('table#demo9 tbody th, table#demo9 tbody td').css('padding-top','4px');
 	    		$('table#demo9 tbody th, table#demo9 tbody td').css('padding-bottom','4px');
 	    	}
	}
	if($('#demo10').length){
		  $('#demo10').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
 			var minusHeight=myHeight-135;
 			var target=minusHeight/3;
 			var sep=target*65/100;
 			var assignsep=(target-sep)/2;
 			var assignscroll=target+assignsep-60+"px";
          
            $('#demo10_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	        $('#demo10_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
          
	 	   	if(myHeight<=800){
	 	   		$('table#demo10 tbody th').css('font-size','18px');
	 	   		$('table#demo10 tbody td').css('font-size','16px');
	 	   		$('table#demo10 tbody th, table#demo10 tbody td').css('padding-top','2px');
	 	   		$('table#demo10 tbody th, table#demo10 tbody td').css('padding-bottom','2px');
	 	   	}else{
	 	   		$('table#demo10 tbody th, table#demo10 tbody td').css('font-size','18px');
	 	   		$('table#demo10 tbody th, table#demo10 tbody td').css('padding-top','4px');
	 	   		$('table#demo10 tbody th, table#demo10 tbody td').css('padding-bottom','4px');
	 	   	}
	}
	if($('#demo11').length){
		  $('#demo11').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var tabSpanH=$('.sbuAnlysisCls').height()+5;
 			var assignscroll=target+assignsep-60-tabSpanH+"px";

			  $('#demo11_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	          $('#demo11_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);

	    	if(myHeight<=800){
	    		$('table#demo11 tbody td').css('font-size','14px');
	    		$('table#demo11 tbody th, table#demo11 tbody td').css('padding-top','2px');
	    		$('table#demo11 tbody th, table#demo11 tbody td').css('padding-bottom','2px');
	    	}else{
	    		$('table#demo11 tbody th, table#demo11 tbody td').css('font-size','14px');
	    		$('table#demo11 tbody th, table#demo11 tbody td').css('padding-top','2px');
	    		$('table#demo11 tbody th, table#demo11 tbody td').css('padding-bottom','2px');
	    	}
	}
	if($('#demo12').length){
		  $('#demo12').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var assignscroll=target+assignsep-60+"px";

			  $('#demo12_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	          $('#demo12_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
	       
	    	if(myHeight<=800){
	    		$('table#demo12 tbody td').css('font-size','16px');
	    		$('table#demo12 tbody th, table#demo12 tbody td').css('padding-top','4px');
	    		$('table#demo12 tbody th, table#demo12 tbody td').css('padding-bottom','4px');
	    	}else{
	    		$('table#demo12 tbody th, table#demo12 tbody td').css('font-size','16px');
	    		$('table#demo12 tbody th, table#demo12 tbody td').css('padding-top','6px');
	    		$('table#demo12 tbody th, table#demo12 tbody td').css('padding-bottom','6px');
	    	}
	}
	if($('#demo13').length){
		  $('#demo13').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var tabSpanH=$('.depositGrowthCls').height()+17;
 			var assignscroll=target+assignsep-60-tabSpanH+"px";
			  $('#demo13_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	          $('#demo13_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
	       
	    	if(myHeight<=800){
	    		$('table#demo13 tbody td').css('font-size','12px');
	    		$('table#demo13 tbody th, table#demo13 tbody td').css('padding-top','2px');
	    		$('table#demo13 tbody th, table#demo13 tbody td').css('padding-bottom','2px');
	    	}else{
	    		$('table#demo13 tbody th, table#demo13 tbody td').css('font-size','12px');
	    		$('table#demo13 tbody th, table#demo13 tbody td').css('padding-top','3px');
	    		$('table#demo13 tbody th, table#demo13 tbody td').css('padding-bottom','3px');
	    	}
	}
	if($('#demo14').length){
		  $('#demo14').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var tabSpanH=$('.channelGrowthCls').height()+5;
 			var assignscroll=target+assignsep-60-tabSpanH+"px";

			  $('#demo14_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	          $('#demo14_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
	       
	    	if(myHeight<=800){
	    		$('table#demo14 tbody td').css('font-size','12px');
	    		$('table#demo14 tbody th, table#demo14 tbody td').css('padding-top','2px');
	    		$('table#demo14 tbody th, table#demo14 tbody td').css('padding-bottom','2px');
	    	}else{
	    		$('table#demo14 tbody th, table#demo14 tbody td').css('font-size','12px');
	    		$('table#demo14 tbody th, table#demo14 tbody td').css('padding-top','2px');
	    		$('table#demo14 tbody th, table#demo14 tbody td').css('padding-bottom','2px');
	    	}
	}
	if($('#demoRM').length){
		   $('#demoRM').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
 			var minusHeight=myHeight-135;
 			var target=minusHeight/3;
 			var sep=target*65/100;
 			var assignsep=(target-sep)/2;
 			var assignscroll=target+assignsep-60+"px";
 			$('#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	        $('#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
          
	}
	if($('#demoMostExpensive').length){
		  $('#demoMostExpensive').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
 			var minusHeight=myHeight-135;
 			var target=minusHeight/3;
 			var sep=target*65/100;
 			var assignsep=(target-sep)/2;
 			var assignscroll=target+assignsep-60+"px";
 			
 			$('#demoMostExpensive_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	        $('#demoMostExpensive_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
         
 	    	if(myHeight<=800){
 	    		$('.imgRed').css('width','16px');
 	    		$('.imgRed').css('height','16px');
 	    		$('table#demoMostExpensive tbody td').css('padding-top','1px');
 	    		$('table#demoMostExpensive tbody td').css('padding-bottom','1px');
 	    	}else{
 	    		$('.imgRed').css('width','22px');
 	    		$('.imgRed').css('height','18px');
 	    		$('table#demoMostExpensive tbody td').css('padding-top','4px');
 	    		$('table#demoMostExpensive tbody td').css('padding-bottom','4px');
 	    	}
 	    	
	}
	if($('#demo22').length){
		  $('#demo22').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var tabSpanH=$('.channelGrowthCls').height()+5;
			var assignscroll=target+assignsep-60-tabSpanH+"px";

			  $('#demo22_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	          $('#demo22_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
	       
	    	if(myHeight<=800){
	    		$('table#demo22 tbody td').css('font-size','12px');
	    		$('table#demo22 tbody th, table#demo22 tbody td').css('padding-top','2px');
	    		$('table#demo22 tbody th, table#demo22 tbody td').css('padding-bottom','2px');
	    	}else{
	    		$('table#demo22 tbody th, table#demo22 tbody td').css('font-size','12px');
	    		$('table#demo22 tbody th, table#demo22 tbody td').css('padding-top','2px');
	    		$('table#demo22 tbody th, table#demo22 tbody td').css('padding-bottom','2px');
	    	}
	}

	if($('#demoPerformingLoans').length){
		  $('#demoPerformingLoans').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var tabSpanH=$('.PerformingLoansCls').height()+5;
			var assignscroll=target+assignsep-60-tabSpanH+"px";

			  $('#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	          $('#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);

	    	if(myHeight<=800){
	    		$('table#demoPerformingLoans tbody td').css('font-size','14px');
	    		$('table#demoPerformingLoans tbody th, table#demoPerformingLoans tbody td').css('padding-top','2px');
	    		$('table#demoPerformingLoans tbody th, table#demoPerformingLoans tbody td').css('padding-bottom','2px');
	    	}else{
	    		$('table#demoPerformingLoans tbody th, table#demoPerformingLoans tbody td').css('font-size','14px');
	    		$('table#demoPerformingLoans tbody th, table#demoPerformingLoans tbody td').css('padding-top','2px');
	    		$('table#demoPerformingLoans tbody th, table#demoPerformingLoans tbody td').css('padding-bottom','2px');
	    	}
	}
	if($('#demoSnapShotLoans').length){
		  $('#demoSnapShotLoans').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var tabSpanH=$('.SnapShotLoansCls').height()+5;
			var assignscroll=target+assignsep-60-tabSpanH+"px";

			  $('#demoSnapShotLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	          $('#demoSnapShotLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);

	    	if(myHeight<=800){
	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-top','2px');
	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-bottom','2px');
	    	}else{
	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('font-size','14px');
	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-top','2px');
	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-bottom','2px');
	    	}
	}
	if($('#demoSnapShotDeposits').length){
		  $('#demoSnapShotDeposits').dataTable( {
		        "scrollY": 200,
		        "scrollX": true,
		        "paging":   false,
		        "ordering": false,
		        "info":     false,
		        "searchable": false,
		        "destroy":true
		    } );
		  	$('.dataTables_filter').css('display','none');
		  	var myHeight=window.innerHeight;
			var minusHeight=myHeight-135;
			var target=minusHeight/3;
			var sep=target*65/100;
			var assignsep=(target-sep)/2;
			var tabSpanH=$('.SnapShotDepositsCls').height()+5;
			var assignscroll=target+assignsep-60-tabSpanH+"px";

			  $('#demoSnapShotDeposits_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	          $('#demoSnapShotDeposits_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);

	    	if(myHeight<=800){
	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-top','2px');
	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-bottom','2px');
	    	}else{
	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('font-size','14px');
	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-top','2px');
	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-bottom','2px');
	    	}
	}
}
</script>

<style type="text/css">
.promptwowwindow-title{
    color: #FFF;
    text-shadow: 1px 1px #000000;
    font-family: Arial;
    font-size: 12px;
    font-weight: bold;
    float: left;
    margin-left: 5px;
}
.widgetSearch{
    padding:3px 0px 0px 20px !important;
	margin:3px; 
	background: url('images/widgetSearch.png') no-repeat 4px 6px !important;
}
.ui-input-text, .ui-input-search{
	margin:0px !important;
	padding: 0px 2px;
    background-color: #fff !important;
}
#side-menu{
    background-color: #fff !important;
}
.panel1_datecontent,.panel4_datecontent{
	color:#008EE4 !important;
}
.panel2_datecontent,.panel3_datecontent{
	color:#6BAA01 !important;
}
#dialog_overlay{
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.3;
    position: absolute;
    top: 0;
    width: 100%;
    z-index: 1001;
}
#dialog{
    height: 180px;
    left: 38%;
    position: absolute;
    top: 42%;
    width: 300px;
    z-index: 1002;
    text-align:center;
}
.ajax-loader1{
 	margin-top: 80px;
}
.Capital{
    float: left;
    display: inline-block; 
    width: 33%;
}
#dispText{
	color:#008ee4;
	font-size:12px;
	font-weight:bold;
}
#dark{
 	background-color: #ffffff;
    background-image: linear-gradient(to right bottom, #0c50a8 0%, #0bd0de 100%);
    border: 1px solid #ccc;
    border-radius: 5px;
    color: #fff;
    display: block;
    font-family: Arial;
    font-size: 12px;
    padding: 15px 10px;
    text-align: center;
    text-decoration: none;
}
.ui-helper{
      background-image: url('images/GrowthRatios.png') !important;
	  background-repeat:no-repeat
}
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#mychartIdWidgetWaterFallRatio,#mychartIdWidgetTop10Customers,#mychartIdWidgetProfitPyramid,#myMapIdWidgetAssetUnderManagement,#myMapIdWidgetCustomerLiabilityAnalysis,#myChartIdWidgetRevenueBySBU,#myChartIdWidgetTop10Deals,#myChartIdWidgetDirectExpensesTrendAnalysis,#myChartIdWidgetDepositTrendAnalysis,#myChartIdWidgetRevenueTrendAnalysisActualVsBudget,#myChartIdWidgetRevenueVsExpenseTrendAnalysis,#mychartIdWidgetLoanExposurebySector{
	width:100% !important;
	text-align:center !important;
}
.widget-content{
    width: calc(100% - 20px);
 }
 #leftcontainer > table > tbody > tr > td > a.button:before {
 	margin-left: -25px !important;
 }
 #leftcontainer > table > tbody > tr > td > a.button {
 	margin: 5px auto !important;
 }

</style>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
		<input id="resulterror" name="resulterror" value="<%=strResult%>"/>
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true'/>",
			    content:"<%=strResult%>"
			});
		</script>
		<input id="resultsuccess" name="resultsuccess" value="<%=strResult%>"/>
<%}}%>
<style>
.white_overlaycontent{
	margin:0 auto !important;
}
.wowwindow-controlbar{
	width:100% !important;
	padding:0px !important;
}
.wowwindow-title{
	margin-left:5px;
}
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#tbcon{
   color: #e3853a;
   float: right;
}
#Exp4 > td,#Exp9 > td{
	cursor:none !important;
}
#Exp4{
	border-bottom:4px solid #DCE6F2 !important;
	color:#01B0F0 !important;
	font-weight:bold !important;
	cursor:none !important;
}
#Exp9{
	border-bottom:4px solid #DCE6F2 !important;
	color:#FF2A2A !important;
	font-weight:bold !important;
	cursor:none !important;
}
#demoCustDrillDown tbody tr td{
 	border: 1px solid #CCC !important;
}
#demoCustDrillDown tbody tr.even {
    background-color: #f0f0f2 !important;
}
#demoLoanDrillDown tbody tr td{
 	border: 1px solid #CCC !important;
}
#demoLoanDrillDown tbody tr.even {
    background-color: #f0f0f2 !important;
}
#commonOverlay{
	opacity:0.6 !important;
}
.slidingDiv{
	border:none !important;
	box-shadow: 5px 7px 0 0 #cccccc;
}
.grower {width:0; height:0; background:red; position:absolute; top:150px; left:150px;opacity: 0}

#demoRevenueDrillDown tbody tr td{
 	border: 1px solid #00B2A4 !important;
}
#demoRevenueDrillDown tbody tr.even {
    background-color: #f0f0f2 !important;
}
</style>
<script type="text/javascript">
if($('#EXp1 > td').length>0){
	$('#EXp1 > td').removeAttr('onClick')
}
if($('#EXp4 > td').length>0){
	$('#EXp4 > td').removeAttr('onClick')
}

function fnPopWidgetPromptDrag(){
	var w=$('#center').parent().width();
	var aw=(w-400)/2;
	$('.white_overlaycontentreview').css('left',aw);
	$('.white_overlaycontentreview').css('right',aw);
	$('.white_overlaycontentreview').css('top','');
	$('.white_overlaycontentreview').removeClass("top");
}	
function fngetPromptData(){
	var queryString='';
		queryString=queryString+'promptId1=PR067';
	
		document.getElementById('lightcontentreview').style.display='block';
		document.getElementById('fadecontentreview').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    ajx_req1= $.ajax({ url: 'WidgetPrompts.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontentreview').style.display='none';
					document.getElementById('fadecontentreview').style.display='none';	
          		    showProgressBar();
       	 	  },complete: function (){
       	 	  		fnPopWidgetPromptDrag();
		          	hideProgressBar();
		        	document.getElementById('lightcontentreview').style.display='block';
					document.getElementById('fadecontentreview').style.display='block';	
					$('#show_split img').trigger('click');
					$('#splitterContainer').append('<div id="commonOverlay"></div>');
					var activeNode = document.getElementById('txtPromptString1').value;
					if(stringHasValue(activeNode)){
						var node = $("#PR067").fancytree("getActiveNode");
						 $("#PR067").fancytree("getTree").getNodeByKey(activeNode).setActive();
					}
      	      },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview > .slidingDivreview').html(output);
			      }else{
			 		  $('#lightcontentreview > .slidingDivreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function checkItems(){
 	for(var k =1;k<5;k++){
		var c1=$('#panel'+k+'_content').html();
		if(!stringHasValue(c1)){
		    document.getElementById('item'+k+'').style.visibility='hidden';
		    document.getElementById('item'+k+'').style.display='none';
    	}
	}
}
function overlayClose(){
	$('#splitterContainer > #commonOverlay').remove();
}
function promptOk(){
	document.getElementById('txtPromptString1').value="";
	var node = $("#PR067").fancytree("getActiveNode");
	
    if( node ){
        document.getElementById('txtPromptString1').value=node.data.field1;
        var title=node.title;
		//var nodeTitle=title.split(" - ");
		//var oucDesc=nodeTitle[1]; 
		if(node.hasChildren() ==true){
			if(node.getLevel() == "1"){
				$('.log2contentprompt').html('<b style="color:#15428b;">Legal Vehicle : </b>'+title+'');
			}else{
				$('.log2contentprompt').html('<b style="color:#15428b;">Legal Entity : </b>'+title+'');
			}
		}else{
			if (title.indexOf("-") >= 0) {	
				$('.log2contentprompt').html('<b style="color:#15428b;">Vision OUC : </b>'+title+'');
			}else{
				$('.log2contentprompt').html('<b style="color:#15428b;">Legal Entity : </b>'+title+'');
			}
		}
		
    }
    for(var pr=1; pr<=5; pr++){
    	if(document.getElementById('item'+pr).style.visibility=="visible"){
		    var mt=$('#panel'+pr+'_header > a.ui-link').attr('data-widgetmethodtitle');
		    var mn=$('#panel'+pr+'_header > a.ui-link').attr('data-widgetmethodname');
		    var date=$('#panel'+pr+'_header > a.ui-link').attr('data-widgetmethoddate');
		    var scaling=$('#panel'+pr+'_header > a.ui-link').attr('data-widgetmethodscaling');
				eval("Widget"+mn+"('"+pr+"','"+mt+"','"+mn+"','','"+date+"','"+scaling+"')",''); 
			}
    }
    return false;
}
function lightclosereviewprompt(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	$('body > #commonOverlay').remove();
}
function fundedAssetIncome(obj){
	var cl=$(obj).parent().attr('class');
	var outputcon=cl.split("_");
	var level=outputcon[0].slice(-1); 
	var name= $('#panel'+level+'_header > a.ui-link').attr('data-widgetmethodtitle');
	var method= $('#panel'+level+'_header > a.ui-link').attr('data-widgetmethodname');
	var date= $('#panel'+level+'_header > a.ui-link').attr('data-widgetmethoddate');
	var scaling= $('#panel'+level+'_header > a.ui-link').attr('data-widgetmethodscaling');
 	WidgetFundedAssetIncome(level,name,method,"",date,scaling);
}

function WidgetFundedAssetIncome(level,name,method,pref,date,scaling){
	
	var promptString2 ="";
	if(document.getElementById('lstbusinessDate')){
		promptString2 = document.getElementById('lstbusinessDate').value;
	}
	$('.panel'+level+'_content').html(name);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	
	document.getElementById('item'+level+'').style.visibility='visible';

	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var promptString1 = document.getElementById('txtPromptString1').value;
		
	var queryString='';
	queryString=queryString+'level='+level;
	queryString=queryString+'&reportId='+reportId;
	queryString=queryString+'&promptString1='+promptString1;
	queryString=queryString+'&promptString2='+promptString2;
	
	ajx_req1= $.ajax({ url: 'WidgetFundedAssetIncome.html?'+queryString,
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  beforeSend: function (){
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
     },complete: function (){
		if(!stringHasValue(promptString2)){
 	  		$('#lstbusinessDate option:last').attr('selected','selected');
 	  	}else{
 	  	 	$('#lstbusinessDate option[value='+promptString2+']').prop('selected',true);
 	  	 	$('#lstbusinessDate').trigger("liszt:updated");
 	  	}
 	  },success: function(output) {
 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	if(output.trim()!="" && output.trim()!="0"){
		 			var dataCont= output.split("$$$$$");
			 		var lstBusinessDate  = dataCont[1];
			 			output = dataCont[0];
			 			$('.panel'+level+'_datecontent').html(lstBusinessDate);
				 	//	$('.panel'+level+'_content').append(lstBusinessDate);
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 		   $("#demoFundedAssetIncome").dataTable( {
	 			        "scrollY": 200,
	 			        "scrollX": true,
	 			        "paging":   false,
	 			        "ordering": false,
	 			        "info":     false,
	 			        "searchable": false,
	 			        "destroy":true
		 			} );
		 			$(".dataTables_filter").css("display","none");
		 			var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('.intAssetCls').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH-10+"px";
		 			if(level=="5"){
		 				var assignscroll=target+assignsep-60-tabSpanH-250+"px";
		 			}
		 			  $('#demoFundedAssetIncome_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoFundedAssetIncome_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
	 	           var myHeight=window.innerHeight;
	 	           if(myHeight<=800){
		 	    		$('table#demoFundedAssetIncome_wrapper tbody th, table#demoFundedAssetIncome_wrapper tbody td').css('padding-top','2px');
		 	    		$('table#demoFundedAssetIncome_wrapper tbody th, table#demoFundedAssetIncome_wrapper tbody td').css('padding-bottom','2px');
		 	    	}else{
		 	    		$('table#demoFundedAssetIncome_wrapper tbody th, table#demoFundedAssetIncome_wrapper tbody td').css('padding-top','4px');
		 	    		$('table#demoFundedAssetIncome_wrapper tbody th, table#demoFundedAssetIncome_wrapper tbody td').css('padding-bottom','4px');
		 	    	} 
		 	}else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		    }
 	  	}
		}
  	});
}
function WidgetNonFundedIncome(level,name,method,pref,date,scaling){
	$('.panel'+level+'_content').html(name);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	
	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');

	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	
	var queryString='';
	queryString=queryString+'level='+level;
	queryString=queryString+'&reportId='+reportId;
		
	ajx_req1= $.ajax({ url: 'WidgetNonFundedIncome.html?'+queryString,
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  success: function(output) {
 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 		   $("#demoNonFundedIncome").dataTable( {
	 			        "scrollY": 200,
	 			        "scrollX": true,
	 			        "paging":   false,
	 			        "ordering": false,
	 			        "info":     false,
	 			        "searchable": false,
	 			        "destroy":true
		 			} );
		 			$(".dataTables_filter").css("display","none");
		 			var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('.intAssetCls').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH+"px";
		 			
		 			  $('#demoNonFundedIncome_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoNonFundedIncome_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
	 	           var myHeight=window.innerHeight;
	 	         if(myHeight<=800){
		 	    		$('table#demoNonFundedIncome tbody th, table#demoNonFundedIncome tbody td').css('padding-top','2px');
		 	    		$('table#demoNonFundedIncome tbody th, table#demoNonFundedIncome tbody td').css('padding-bottom','2px');
		 	    	}else{
		 	    		$('table#demoNonFundedIncome tbody th, table#demoNonFundedIncome tbody td').css('padding-top','2px');
		 	    		$('table#demoNonFundedIncome tbody th, table#demoNonFundedIncome tbody td').css('padding-bottom','2px');
		 	    	} 
		 	}else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		    }
 	  	}
		}
  	});
}
function WidgetDepositBorrowings(level,name,method,pref,date,scaling){
	$('.panel'+level+'_content').html(name);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	
	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');

	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
		queryString=queryString+'level='+level;
		queryString=queryString+'&promptString1='+promptString1;
		queryString=queryString+'&reportId='+reportId;
	
	ajx_req1= $.ajax({ url: 'WidgetDepositBorrowings.html?'+queryString,
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  success: function(output) {
 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 		   $("#demoDepositBorrowings").dataTable( {
	 			        "scrollY": 200,
	 			        "scrollX": true,
	 			        "paging":   false,
	 			        "ordering": false,
	 			        "info":     false,
	 			        "searchable": false,
	 			        "destroy":true
		 			} );
		 			$(".dataTables_filter").css("display","none");
		 			var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('.intAssetCls').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH+"px";
		 			
		 			  $('#demoDepositBorrowings_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoDepositBorrowings_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
	 	           var myHeight=window.innerHeight;
	 	           if(myHeight<=800){
		 	    		$('table#demoDepositBorrowings tbody th, table#demo5 tbody td').css('padding-top','2px');
		 	    		$('table#demoDepositBorrowings tbody th, table#demo5 tbody td').css('padding-bottom','2px');
		 	    	}else{
		 	    		$('table#demoDepositBorrowings tbody th, table#demo5 tbody td').css('padding-top','4px');
		 	    		$('table#demoDepositBorrowings tbody th, table#demo5 tbody td').css('padding-bottom','4px');
		 	    	} 
		 	}else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		    }
 	  	}
		}
  	});
}
function WidgetTop10Deposits(level,name,method,pref,date,scaling){
	$('.panel'+level+'_content').html(name);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	
	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');

	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
		queryString=queryString+'level='+level;
		queryString=queryString+'&promptString1='+promptString1;
		queryString=queryString+'&reportId='+reportId;
	
	ajx_req1= $.ajax({ url: 'WidgetTop10Deposit.html?'+queryString,
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  success: function(output) {
 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 		   $("#demoTop10Deposit").dataTable( {
	 			        "scrollY": 200,
	 			        "scrollX": 'auto',
	 			        "paging":   false,
	 			        "ordering": false,
	 			        "info":     false,
	 			        "searchable": false,
	 			        "destroy":true
		 			} );
		 			$(".dataTables_filter").css("display","none");
		 			var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('.intAssetCls').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH+12+"px";
		 			
		 			  $('#demoTop10Deposit_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoTop10Deposit_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
	 	           var myHeight=window.innerHeight;
	 	           if(myHeight<=800){
		 	    		$('table#demoTop10Deposit tbody th, table#demoTop10Deposit tbody td').css('padding-top','2px');
		 	    		$('table#demoTop10Deposit tbody th, table#demoTop10Deposit tbody td').css('padding-bottom','2px');
		 	    	}else{
		 	    		$('table#demoTop10Deposit tbody th, table#demoTop10Deposit tbody td').css('padding-top','4px');
		 	    		$('table#demoTop10Deposit tbody th, table#demoTop10Deposit tbody td').css('padding-bottom','4px');
		 	    	} 
		 	}else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		    }
 	  	}
		}
  	});
}
function WidgetTodaysFinMovement(level,name,method,pref,date,scaling){
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
		queryString=queryString+'level='+level;
		queryString=queryString+'&promptString1='+promptString1;
		queryString=queryString+'&reportId='+reportId;
	
	
	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		 FusionCharts.setCurrentRenderer('javascript');
 		 if  ( FusionCharts( "mychartIdWidgetTodaysFinMovement" ) )  FusionCharts( "mychartIdWidgetTodaysFinMovement" ).dispose();
 		 var mychartIdWidgetTodaysFinMovement = new FusionCharts( "FusionCharts/Bar2D.swf",  "mychartIdWidgetTodaysFinMovement", "100%", "100%", "0", "0" );
 			mychartIdWidgetTodaysFinMovement.setXMLData(pref);
 			mychartIdWidgetTodaysFinMovement.render("panel"+level+"_content");
 			$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	}else{	
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		  ajx_req1= $.ajax({ url: 'WidgetTodaysFinMovement.html?'+queryString,
		  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		  success: function(output) {
			if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	 if(output.trim()!="" && output.trim()!="0"){
		 		 FusionCharts.setCurrentRenderer('javascript');
		 		 if  ( FusionCharts( "mychartIdWidgetTodaysFinMovement" ) )  FusionCharts( "mychartIdWidgetTodaysFinMovement" ).dispose();
		 		 var mychartIdWidgetTodaysFinMovement = new FusionCharts( "FusionCharts/Bar2D.swf",  "mychartIdWidgetTodaysFinMovement", "100%", "100%", "0", "0" );
		 		  mychartIdWidgetTodaysFinMovement.setXMLData(output);
		 			mychartIdWidgetTodaysFinMovement.render("panel"+level+"_content");
		  		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	 	      }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
			}
		  }
		});
   }
}

function WidgetTodaysDepMovement(level,name,method,pref,date,scaling){
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	
	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
	
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
		queryString=queryString+'level='+level;
		queryString=queryString+'&promptString1='+promptString1;
		queryString=queryString+'&reportId='+reportId;
	
	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		 FusionCharts.setCurrentRenderer('javascript');
 		 if  ( FusionCharts( "mychartIdWidgetTodaysDepMovement" ) )  FusionCharts( "mychartIdWidgetTodaysDepMovement" ).dispose();
 		 var mychartIdWidgetTodaysDepMovement = new FusionCharts( "FusionCharts/Bar2D.swf",  "mychartIdWidgetTodaysDepMovement", "100%", "100%", "0", "0" );
 			mychartIdWidgetTodaysDepMovement.setXMLData(pref);
 			mychartIdWidgetTodaysDepMovement.render("panel"+level+"_content");
 			$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	}else{	
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		  ajx_req1= $.ajax({ url: 'WidgetTodaysDepMovement.html?'+queryString,
		  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		  success: function(output) {
			if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	 if(output.trim()!="" && output.trim()!="0"){
		 		 FusionCharts.setCurrentRenderer('javascript');
		 		 if  ( FusionCharts( "mychartIdWidgetTodaysDepMovement" ) )  FusionCharts( "mychartIdWidgetTodaysDepMovement" ).dispose();
		 		 var mychartIdWidgetTodaysDepMovement = new FusionCharts( "FusionCharts/Bar2D.swf",  "mychartIdWidgetTodaysDepMovement", "100%", "100%", "0", "0" );
		 		  mychartIdWidgetTodaysDepMovement.setXMLData(output);
		 			mychartIdWidgetTodaysDepMovement.render("panel"+level+"_content");
		  		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		 $('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	 	      }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
			}
		  }
		});
   }
}

function WidgetYtdCostOfFunds(level,name,method,pref,date,scaling){
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
		queryString=queryString+'level='+level;
		queryString=queryString+'&promptString1='+promptString1;
		queryString=queryString+'&reportId='+reportId;
			
	ajx_req1= $.ajax({ url: 'WidgetYtdCostOfFunds.html?'+queryString,
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  success: function(output) {
 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 		   $("#demoYtdCostOfFunds").dataTable( {
	 			        "scrollY": 200,
	 			        "scrollX": 'auto',
	 			        "paging":   false,
	 			        "ordering": false,
	 			        "info":     false,
	 			        "searchable": false,
	 			        "destroy":true
		 			} );
		 			$(".dataTables_filter").css("display","none");
		 			var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('.intAssetCls').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH+12+"px";
		 			
		 			  $('#demoYtdCostOfFunds_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoYtdCostOfFunds_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
	 	           var myHeight=window.innerHeight;
	 	           if(myHeight<=800){
		 	    		$('table#demoYtdCostOfFunds tbody th, table#demoYtdCostOfFunds tbody td').css('padding-top','2px');
		 	    		$('table#demoYtdCostOfFunds tbody th, table#demoYtdCostOfFunds tbody td').css('padding-bottom','2px');
		 	    	}else{
		 	    		$('table#demoYtdCostOfFunds tbody th, table#demoYtdCostOfFunds tbody td').css('padding-top','4px');
		 	    		$('table#demoYtdCostOfFunds tbody th, table#demoYtdCostOfFunds tbody td').css('padding-bottom','4px');
		 	    	} 
		 	}else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		    }
 	  	}
		}
  	});
}
function WidgetBranchPerfomance(level,name,method,pref,date,scaling){
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
		queryString=queryString+'level='+level;
		queryString=queryString+'&promptString1='+promptString1;
		queryString=queryString+'&reportId='+reportId;
		
	ajx_req1= $.ajax({ url: 'WidgetBranchPerfomance.html?'+queryString,
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  success: function(output) {
 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 		   $("#demoBranchPerfomance").dataTable( {
	 			        "scrollY": 200,
	 			        "scrollX": 'auto',
	 			        "paging":   false,
	 			        "ordering": false,
	 			        "info":     false,
	 			        "searchable": false,
	 			        "destroy":true
		 			} );
		 			$(".dataTables_filter").css("display","none");
		 			var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('.intAssetCls').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH+7+"px";
		 			
		 			  $('#demoBranchPerfomance_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoBranchPerfomance_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
	 	           var myHeight=window.innerHeight;
	 	           if(myHeight<=800){
		 	    		$('table#demoBranchPerfomance tbody th, table#demoBranchPerfomance tbody td').css('padding-top','2px');
		 	    		$('table#demoBranchPerfomance tbody th, table#demoBranchPerfomance tbody td').css('padding-bottom','2px');
		 	    	}else{
		 	    		$('table#demoBranchPerfomance tbody th, table#demoBranchPerfomance tbody td').css('padding-top','4px');
		 	    		$('table#demoBranchPerfomance tbody th, table#demoBranchPerfomance tbody td').css('padding-bottom','4px');
		 	    	} 
		 	}else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		    }
 	  	}
		}
  	});
}
//IPE widget
function WidgetIncomeWiseRevLeakage(level,name,method,pref,date,scaling){
  $('.panel'+level+'_content').html(name);
  $('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
  if(level=="1" || level=="4"){
   $('.panel'+level+'_datecontent').css('color','#008EE4');
  }else{
   $('.panel'+level+'_datecontent').css('color','#6BAA01');
  }
  var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
  var promptString1 = document.getElementById('txtPromptString1').value;
  var queryString='';
  queryString=queryString+'level='+level;
  queryString=queryString+'&reportId='+reportId;
  queryString=queryString+'&promptString1='+promptString1;

  document.getElementById('item'+level+'').style.visibility='visible';
  $('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
   ajx_req1= $.ajax({ url: 'WidgetIncomeWiseRevLeakage.html?'+queryString,
      type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
       success: function(output) {
      if(document.getElementById('item'+level+'').style.visibility=="visible"){
     if(output.trim()!="" && output.trim()!="0"){
      $('#panel'+level+'_content').html(output);
      $('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
      $('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
      $('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
      $('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
         $('#incExp').dataTable( {
             "scrollY": 200,
             "scrollX": true,
             "paging":   false,
             "ordering": false,
             "info":     false,
             "searchable": false
         } );
        $('.dataTables_filter').css('display','none');
        var myHeight=window.innerHeight;
       var minusHeight=myHeight-135;
       var target=minusHeight/3;
       var sep=target*65/100;
       var assignsep=(target-sep)/2;
       var tabSpanH=$('#panel'+level+'_content > #dddd > table').height()+7;
       var assignscroll=target+assignsep-60-tabSpanH+"px";
          $('#incExp_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
                $('#incExp_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);  
      }else{
        $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
         }
    }
    }
    });
 }
 
function WidgetVC(level,name,method,pref,date,scaling){
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var promptString1 = document.getElementById('txtPromptString1').value;
	//var promptString2 = document.getElementById('txtWidgetPromptDate').value;
	setTimeout(function(){
		var scalingFactor= $('#panel'+level+'_header > a.ui-link').attr('data-widgetmethodsfactor');
	 	scalingFactor = ((scalingFactor !== undefined && scalingFactor != "") ? scalingFactor :"1");
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		//queryString=queryString+'&promptString2='+promptString2;
		queryString=queryString+'&scalingFactor='+scalingFactor;
		queryString=queryString+'&requestType=Widget';
		queryString=queryString+'&reportType=C';
		queryString=queryString+'&subReportId='+method;
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
			  var outputArr =  pref.split("|WIDGETVC|");
			  output = outputArr[0];
			if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	 if(output.trim()!="" && output.trim()!="0"){
		 		FusionCharts.setCurrentRenderer('javascript');
		 		if  ( FusionCharts( "myChartIdVCWidget"+level ) )  FusionCharts( "myChartIdVCWidget"+level ).dispose();
		 		var myChartIdVCWidget = new FusionCharts( "FusionCharts/"+outputArr[1]+".swf",  "myChartIdVCWidget"+level, "100%", "100%", "0", "0" );
		 		myChartIdVCWidget.setXMLData(output);
		 		myChartIdVCWidget.render("panel"+level+"_content");
				$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		      }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
			}			
/* 			FusionCharts.setCurrentRenderer('javascript');
	 		if  ( FusionCharts( "myChartIdVCWidget" ) )  FusionCharts( "myChartIdVCWidget" ).dispose();
	 		var myChartIdVCWidget = new FusionCharts( "FusionCharts/Pie3D.swf",  "myChartIdVCWidget", "100%", "100%", "0", "0" );
	 		myChartIdVCWidget.setXMLData(pref);
	 		myChartIdVCWidget.render("panel"+level+"_content");
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>'); */
		}else{
			$('.panel'+level+'_content').html(name);
			document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'getReportDataForList.html?'+queryString,
				  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				  success: function(output) {
					  var outputArr =  output.split("|WIDGETVC|");
					  output = outputArr[0];
					if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 	 if(output.trim()!="" && output.trim()!="0"){
				 		FusionCharts.setCurrentRenderer('javascript');
				 		if  ( FusionCharts( "myChartIdVCWidget"+level ) )  FusionCharts( "myChartIdVCWidget"+level ).dispose();
				 		var myChartIdVCWidget = new FusionCharts( "FusionCharts/"+outputArr[1]+".swf",  "myChartIdVCWidget"+level, "100%", "100%", "0", "0" );
				 		myChartIdVCWidget.setXMLData(output);
				 		myChartIdVCWidget.render("panel"+level+"_content");
						$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
				 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				      }else{
				 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
					}
				  }
			}); 
		}
		/* var ScalingStr = numToString(scalingFactor);
	 		var ScalingPlsDate ="<span style='padding-right:15px; color:#008EE4; font-weight:normal; '>"+ScalingStr+"</span>"+date+""; */ 
	 		var ScalingPlsDate =""+promptString2+"";
		$('.panel'+level+'_datecontent').html(ScalingPlsDate);
	  },500);
}


function WidgetVCList(level,name,method,pref,date, varOutPut){
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	$('.panel'+level+'_datecontent').html(date);scaling = ((scaling !== undefined && scaling != "") ? scaling :"1");scaling = ((scaling == "1") ? "" :scaling); if(scaling == "1000"){ scaling= "in Thousands"; } if(scaling!= "in Thousands"  && scaling !=""){ scaling= "in Millions"; }$('.panel'+level+'_scaling').html(scaling);
	
	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');

	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var promptString1 = document.getElementById('txtPromptString1').value;
	if(varOutPut!=null || varOutPut!=""){
		var scalingFactor= $('#panel'+level+'_header > a.ui-link').attr('data-widgetmethodsfactor');
	 	scalingFactor = ((scalingFactor !== undefined && scalingFactor != "") ? scalingFactor :"1");		
		var queryString='';
		queryString=queryString+'level='+level;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&promptString1='+promptString1;
		//queryString=queryString+'&promptString2='+promptString2;
		queryString=queryString+'&scalingFactor='+scalingFactor;
		queryString=queryString+'&requestType=Widget';
		queryString=queryString+'&reportType=L';
		queryString=queryString+'&subReportId='+method;
		document.getElementById('item'+level+'').style.visibility='visible';
		ajx_req1= $.ajax({ url: 'getReportDataForList.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
	 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	if(output.trim()!="" && output.trim()!="0"){
			 		$('#panel'+level+'_content').html(output);
			 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
			 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
			 		   $("#demo5").dataTable( {
		 			        "scrollY": 200,
		 			        "scrollX": true,
		 			        "paging":   false,
		 			        "ordering": false,
		 			        "info":     false,
		 			        "searchable": false,
		 			        "destroy":true
			 			} );
			 			$(".dataTables_filter").css("display","none");
			 			var myHeight=window.innerHeight;
			 			var minusHeight=myHeight-135;
			 			var target=minusHeight/3;
			 			var sep=target*65/100;
			 			var assignsep=(target-sep)/2;
			 			var tabSpanH=$('.intAssetCls').height()+7;
			 			var assignscroll=target+assignsep-60-tabSpanH+"px";
			 			
			 			  $('#demo5_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
			 	          $('#demo5_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
		 	           var myHeight=window.innerHeight;
		 	           if(myHeight<=800){
			 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-top','2px');
			 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-bottom','2px');
			 	    	}else{
			 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-top','4px');
			 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-bottom','4px');
			 	    	} 
			 	}else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			    }
	 	  	}
			}
	  	});
	}else{
		output = varOutPut;
		if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 		   $("#demo5").dataTable( {
	 			        "scrollY": 200,
	 			        "scrollX": true,
	 			        "paging":   false,
	 			        "ordering": false,
	 			        "info":     false,
	 			        "searchable": false,
	 			        "destroy":true
		 			} );
		 			$(".dataTables_filter").css("display","none");
		 			var myHeight=window.innerHeight;
		 			var minusHeight=myHeight-135;
		 			var target=minusHeight/3;
		 			var sep=target*65/100;
		 			var assignsep=(target-sep)/2;
		 			var tabSpanH=$('.intAssetCls').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH+"px";
		 			
		 			  $('#demo5_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demo5_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
	 	           var myHeight=window.innerHeight;
	 	           if(myHeight<=800){
		 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-top','2px');
		 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-bottom','2px');
		 	    	}else{
		 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-top','4px');
		 	    		$('table#demo5 tbody th, table#demo5 tbody td').css('padding-bottom','4px');
		 	    	} 
		 	}else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		    }
 	  	}
		
	}
}

</script>

<div id="lightcontentreview" class="white_overlaycontentreview" style="min-width:400px !important;width:400px !important;border:3px solid #29A2D7 !important">
		<div class="wowwindow-controlbar"  style="background:#29A2D7 !important;line-height:20px !important;">
		<div onclick="lightclosereviewprompt();overlayClose();" title="<message:message code="clickToClose"/>" 
			style="margin-right: 2px;cursor:pointer;width: 16px;height: 16px;background: url(images/rsz_prompt_close.png);background-position: 0px !important;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
    	<div onclick="promptOk();lightclosereviewprompt();overlayClose();" id="show_hide" title="<message:message code="clickToMinimize"/>"
    		 style="margin-right: 2px;cursor:pointer;width: 16px;height: 16px;background: url(images/rsz_prompt_tick.png);background-position: 0px !important;" class="x-tool x-tool-toggle "></div>
        <div  id="expand" title="<message:message code="expandAll"/>" 
			style="margin-right: 2px;cursor:pointer;width: 16px;height: 16px;background: url(images/ExpandAllIcon.png);background-position: 0px !important;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
        <div  id="collapse" title="<message:message code="collapseAll"/>" 
			style="margin-right: 2px;cursor:pointer;width: 16px;height: 16px;background: url(images/CollapseAllIcon.png);background-position: 0px !important;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="promptwowwindow-title"><message:message code="prompts" /></span></div>
		<div class="slidingDivreview" style="width:auto !important;display: block;background-color:#FFF;border: none !important;box-shadow: none !important;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
