function drillDownExport(obj){
	var reportId=$(obj).attr('data-reportid');
	var promptString1=$(obj).attr('data-promptString1');
	var promptString2=$(obj).attr('data-promptString2');
	var userid=document.getElementById('loggeeduserid').value;
	
	var queryString='';
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+promptString2;
	queryString=queryString+'&reportId='+reportId;

	var ajaxflag=true;
			$.ajax({
		    url: "xlsExportDrillDownWidget.html?"+queryString,
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    cache: false,
		    beforeSend: function (){
		     showProgressBar();
		    },
		    complete: function (){
		     hideProgressBar();
		    },
			success: function (data, textStatus ){
		        var fileName = reportId+"1.xlsx";
		        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
		    },error: function (XMLHttpRequest, textStatus, errorThrown) {
			        $.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
					    type:"error"
					});
	    	}  
	 	});
}
var grower = $('#lightcontent');
var flag=0;
function closeCustDrillDownPanel(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (flag == 0) {
	        /* grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (flag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');	    
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}


var drillTable;
function fnClickOnCharts(customerID,Name,Aoname){
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#mychartIdWidgetTop10Customers').parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");

	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+customerID;
	queryString=queryString+'&reportId='+reportId;

	var ajaxflag=true;
	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownTop10Customers.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (flag == 0) {
		  	        /* grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (flag == 1) {
		  	       /*  grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#008EE4 !important;'>"+msgCustomer+" :</h3><h3>"+customerID+" - "+Name+" </h3></div><div style='float:right;margin-right:30px;'><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+customerID+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#008EE4 !important;'>"+msgRelationshipManager+": </h3><h3>"+Aoname+"</h3><h3></h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#008EE4 !important;'>"+msgCustomer+" :</h3><h3>"+customerID+" - "+Name+" </h3></div><div style='float:right;margin-right:30px;'><h3 style='color:#008EE4 !important;'>"+msgRelationshipManager+": </h3><h3>"+Aoname+"</h3><h3></h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoCustDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoCustDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoCustDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
}

var Revflag=0;
function closeRevDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (Revflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ Revflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (Revflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ Revflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTable;
function fnClickOnRevCharts(selPeriod,displayPeriod){
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#myChartIdWidgetRevenueVsExpenseTrendAnalysis').parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;

	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+displayPeriod;
	queryString=queryString+'&reportId='+reportId;
	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownRevenueVsExpenseTrendAnalysis.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (Revflag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ Revflag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (Revflag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ Revflag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#00B2A4 !important;'>"+tit+"</h3><h3></h3></div><div style='float:right;margin-right:30px;'><h3> </h3> <img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+displayPeriod+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#00B2A4 !important;'>"+msgPeriod+" : </h3><h3>"+displayPeriod+"</h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#00B2A4 !important;'>"+tit+"</h3><h3></h3></div><div style='float:right;margin-right:30px;'><h3> </h3><h3 style='color:#00B2A4 !important;'>"+msgPeriod+" : </h3><h3>"+displayPeriod+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoRevenueVsExpenseTrendAnalysisDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoRevenueVsExpenseTrendAnalysisDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoRevenueVsExpenseTrendAnalysisDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
}
varAssetflag=0;
function closeAssetDrillDownPanel(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (Revflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (Revflag == 1) {
	        /* grower
	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTable;
function fnClickOnAssetCharts(){
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demoCust_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w-50;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");

	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'&reportId='+reportId;
	
	var ajaxflag=true;
	ajx_req1= $.ajax({ url: 'WidgetDrillDownAssetLiabilityDistribution.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 75;
		  	    var top = windowHeight / 2 - 75;
		  	    var w = 150;
		  	    var h = 150;

		  	    if (Revflag == 0) {
		  	        /* grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (Revflag == 1) {
		  	       /*  grower
		  	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoAssetDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoAssetDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoAssetDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
}

/* Revenue Trend Analysis- Actual Vs Budget - Drilldown Click Event */
function fnClickOnRevenueTrendActualVsBudgetCharts(selPeriod,displayPeriod){
	if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#myChartIdWidgetRevenueTrendAnalysisActualVsBudget').parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w-100;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	
	var ajaxError=false;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+displayPeriod;
	queryString=queryString+'&reportId='+reportId;
	
	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownRevenueTrendAnalysisActualVsBudget.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
	 		 if(ajaxError!=true){ 	  
			 		 document.getElementById('dialog').style.display='none';
					 document.getElementById('dialog_overlay').style.display='none';
					 if(ajaxflag==true){
						var windowWidth = $(window).width();
				  	    var windowHeight = $(window).height();
		
				  	    var left = windowWidth / 2 - 50;
				  	    var top = windowHeight / 2 - 50;
				  	    var w = 100;
				  	    var h = 100;
		
				  	    if (Revflag == 0) {
				  	        /* grower.css({
				  	            opacity: 0
				  	        }); */
				  	        grower
				  	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
				  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
				  	    }
				  	    else if (Revflag == 1) {
				  	        /* grower
				  	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
				  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
				  	    }
				  	 	 $('lightcontent').css({'opacity':'1'});
				  	 	 document.getElementById('lightcontent').style.display='block';
					  	 document.getElementById('fadecontent').style.display='block';
		
					  	 drillTable.fnAdjustColumnSizing(); 
					     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
					      
					    setTimeout(function (){ 
					       drillTable.fnAdjustColumnSizing(); 
					      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
					    }, 500);
					 }
	 		 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#4A8062 !important;'>"+tit+"</h3><h3></h3></div><div style='float:right;margin-right:30px;'><h3> </h3> <img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+displayPeriod+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#4A8062 !important;'>"+msgPeriod+" : </h3><h3>"+displayPeriod+"</h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#4A8062 !important;'>"+tit+"</h3><h3></h3></div><div style='float:right;margin-right:30px;'><h3></h3><h3 style='color:#4A8062 !important;'>"+msgPeriod+" : </h3><h3>"+displayPeriod+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoRevenueTrendAnalysisActVsBudDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoRevenueTrendAnalysisActVsBudDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoRevenueTrendAnalysisActVsBudDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			} 
	  }); 	
}

var Assetflag=0;
function closeRevActualVsBudgetDrillDown(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (Revflag == 0) {
	        /* grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (Revflag == 1) {
	        /* grower
	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');    
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
/* Direct Expenses - Trend Analysis - Drilldown Click Event */
function fnClickOnDrillDownDirectExpensesTrendAnalysis(selPeriod){
	if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#myChartIdWidgetDirectExpensesTrendAnalysis').parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	var ajaxError=false;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
	queryString=queryString+'&promptString2='+selPeriod;
	queryString=queryString+'&reportId='+reportId;
	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownDirectExpensesTrendAnalysis.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
	 		 if(ajaxError!=true){ 	  
			 		 document.getElementById('dialog').style.display='none';
					 document.getElementById('dialog_overlay').style.display='none';
					 if(ajaxflag==true){
						var windowWidth = $(window).width();
				  	    var windowHeight = $(window).height();
		
				  	    var left = windowWidth / 2 - 50;
				  	    var top = windowHeight / 2 - 50;
				  	    var w = 100;
				  	    var h = 100;
		
				  	    if (Revflag == 0) {
				  	        /* grower.css({
				  	            opacity: 0
				  	        }); */
				  	        grower
				  	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
				  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
				  	    }
				  	    else if (Revflag == 1) {
				  	        /* grower
				  	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
				  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
				  	    }
				  	 	 $('lightcontent').css({'opacity':'1'});
				  	 	 document.getElementById('lightcontent').style.display='block';
					  	 document.getElementById('fadecontent').style.display='block';
		
					  	 drillTable.fnAdjustColumnSizing(); 
					     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
					      
					    setTimeout(function (){ 
					       drillTable.fnAdjustColumnSizing(); 
					      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
					    }, 500);
					 }
	 		 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#B8E33C !important;'>"+tit+"</h3></div><div style='float:right;margin-right:30px;'><h3> </h3><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+selPeriod+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#B8E33C !important;'>"+msgPeriod+"  : </h3><h3>"+selPeriod+"</h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#B8E33C !important;'>"+tit+"</h3></div><div style='float:right;margin-right:30px;'><h3> </h3><h3 style='color:#B8E33C !important;'>"+msgPeriod+"  : </h3><h3>"+selPeriod+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoDirectExpenseTrendAnalysisDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoDirectExpenseTrendAnalysisDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoDirectExpenseTrendAnalysisDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			} 
	  }); 	
}

var Assetflag=0;
function closeDirectExpensesTrendAnalysisDrillDown(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (Revflag == 0) {
	        /* grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (Revflag == 1) {
	        /* grower
	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
	$('#lightcontent').html('');    
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}

/* Revenue by SBU - Drilldown Click Event */
function fnClickOnRevenuebySBU(SBU,SBUDesc){
	if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#myChartIdWidgetRevenueBySBU').parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;

	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+SBU;
	queryString=queryString+'&reportId='+reportId;
	
	
	var ajaxflag=true;
	ajx_req1= $.ajax({ url: 'WidgetDrillDownRevenueBySBU.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;
		  	    if (flag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (flag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);			 	 
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#935593 !important;'>"+tit+" :</h3><h3>"+SBUDesc+" </h3></div><div style='float:right;margin-right:30px;'><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+SBU+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3> </h3> <h3 style='color:#935593 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");			 	 
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#935593 !important;'>"+tit+" :</h3><h3>"+SBUDesc+" </h3></div><div style='float:right;margin-right:30px;'><h3> </h3> <h3 style='color:#935593 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoRevenueBySBUDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoRevenueBySBUDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoRevenueBySBUDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
}

var Assetflag=0;
function closeRevenuebySBUDrillDown(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (Revflag == 0) {
	        /* grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (Revflag == 1) {
	        /* grower
	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
	$('#lightcontent').html('');    
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}

/* Asset Under Management - Drilldown Click Event */
function fnClickOnAssetUnderMgtCharts(MGTLine,MGTLineDesc){
	if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#myMapIdWidgetAssetUnderManagement').parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w-150;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
	queryString=queryString+'&promptString2='+MGTLine;
	queryString=queryString+'&reportId='+reportId;
	
	
	var ajaxflag=true;
	ajx_req1= $.ajax({ url: 'WidgetDrillDownAssetUnderManagement.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 150;
		  	    var top = windowHeight / 2 - 150;
		  	    var w = 300;
		  	    var h = 300;
		  	    if (flag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (flag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
				$('#lightcontent').css('width','90%');
				$('#lightcontent').css('max-width','90%');
			 	$('#lightcontent').html(output);
			 	//$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#008EE4 !important;'>"+tit+" :</h3><h3>"+MGTLineDesc+" </h3></div><div style='float:right;margin-right:30px;'><h3> </h3> <img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+MGTLine+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#008EE4 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#008EE4 !important;'>"+tit+" :</h3><h3>"+MGTLineDesc+" </h3></div><div style='float:right;margin-right:30px;'><h3> </h3><h3 style='color:#008EE4 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
                $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoAssetUnderManagemetDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoAssetUnderManagemetDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoAssetUnderManagemetDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
	
}

var Assetflag=0;
function closeAssetUnderMgtDrillDown(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (Revflag == 0) {
	        /* grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (Revflag == 1) {
	        /* grower
	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');    
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
/* Customer Liability Analysis - Drilldown Click Event */
function fnClickOnCustomerLiabilityCharts(MGTLine,MGTLineDesc){
	if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#myMapIdWidgetCustomerLiabilityAnalysis').parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w-150;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
	queryString=queryString+'&promptString2='+MGTLine;
	queryString=queryString+'&reportId='+reportId;
	
	var ajaxflag=true;
	ajx_req1= $.ajax({ url: 'WidgetDrillDownCustomerLiabilityAnalysis.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 150;
		  	    var top = windowHeight / 2 - 150;
		  	    var w = 300;
		  	    var h = 300;
		  	    if (flag == 0) {
		  	        /* grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (flag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#008EE4 !important;'>"+tit+" :</h3><h3>"+MGTLineDesc+" </h3></div><div style='float:right;margin-right:30px;'><h3> </h3><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+MGTLine+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/> <h3 style='color:#008EE4 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#008EE4 !important;'>"+tit+" :</h3><h3>"+MGTLineDesc+" </h3></div><div style='float:right;margin-right:30px;'><h3> </h3><h3 style='color:#008EE4 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoCustomerLiabilityDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
	 			  	 var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoCustomerLiabilityDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoCustomerLiabilityDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
	
}

var Assetflag=0;
function closeCustomerLiabilityDrillDown(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (Revflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (Revflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');  
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}

if($('#EXp1 > td').length>0){
	$('#EXp1 > td').removeAttr('onClick')
}
if($('#EXp4 > td').length>0){
	$('#EXp4 > td').removeAttr('onClick')
}

var grower = $('#lightcontent');
var flag=0;
function closeDrillDownAssetPanel(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 150;
	    var top = windowHeight / 2 - 150;
	    var w = 300;
	    var h = 300;
	    if (flag == 0) {
	        grower.css({
	            opacity: 0
	        });
	        grower
	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (flag == 1) {
	        grower
	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false});
	    }

   $('#lightcontent > .slidingDiv').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTable;
function fnExpAssetPop(obj){
	var mgtDesc=$(obj).parent().find('td:eq(0)').text();
	var frlCat=$(obj).attr('data-param');
	var outputcon=defaultCCountryLeBook.split("-");
	var country=outputcon[0];
	
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demo5_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
		$('.white_overlaycontent').css('max-width',lightw);

	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var promptString1 = document.getElementById('txtPromptString1').value;

	var queryString='';
	queryString=queryString+'&reportId='+reportId;
	queryString=queryString+'&promptString1='+promptString1;
	queryString=queryString+'&promptString2='+frlCat;

	var ajaxflag=true;
	ajx_req1= $.ajax({ url: 'WidgetDrillDownAssetLiabilityDistribution.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
			 	var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();
		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (flag == 0) {
		  	        /* grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (flag == 1) {
		  	       /*  grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';
			  	 
			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
	 	 	}
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);	
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<h3 style='color:#6BAA01 !important;'>"+tit+" :</h3><h3 style='color:#000 !important;'>"+mgtDesc+"</h3><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+frlCat+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3> </h3>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<h3 style='color:#6BAA01 !important;'>"+tit+" :</h3><h3 style='color:#000 !important;'>"+mgtDesc+"</h3><h3> </h3>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	  drillTable=$('#demo5DrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demo5DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demo5DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);  
			  }else{
				  $.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
} 
var drillTable;
function fnBranchTopBottomPop(obj,visionOuc,visionOucDesc){
	var visionOuc=$(obj).parent().attr('data-name');
	var visionOucDesc=$(obj).parent().attr('data-title');
	
	var mgtDesc=$(obj).parent().find('td:eq(1)').text()
	  if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demo2_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width','100%');
	$('.white_overlaycontent').css('max-width','100%');
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	
	var ajaxflag=true;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+visionOuc;
	queryString=queryString+'&reportId='+reportId;
	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownBranchTopBottomPerfomers.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
			 	var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (flag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (flag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';
			  	 
			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
	 	 	}
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#00B2A4 !important;'>"+tit+" :</h3><h3>"+visionOucDesc+"</h3></div><div style='float:right;margin-right:30px;'><h3> </h3> <img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+visionOuc+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#FE7E83 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#00B2A4 !important;'>"+tit+" :</h3><h3>"+visionOucDesc+"</h3></div><div style='float:right;margin-right:30px;'><h3> </h3><h3 style='color:#FE7E83 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	  drillTable=$('#demoBranchTopBottomDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoBranchTopBottomDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoBranchTopBottomDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);  
			  }else{
				  $.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
}
if($('#EXp1 > td').length>0){
	$('#EXp1 > td').removeAttr('onClick')
}
if($('#EXp4 > td').length>0){
	$('#EXp4 > td').removeAttr('onClick')
}

var grower = $('#lightcontent');
var flag=0;
function closeDrillDownPanel(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 150;
	    var top = windowHeight / 2 - 150;
	    var w = 300;
	    var h = 300;
	    if (flag == 0) {
	      /*   grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (flag == 1) {
	        /* grower
	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTable;
function fnExpPop(obj){
	var mgtDesc=$(obj).parent().attr('data-name');
	var ddKey=$(obj).attr('data-param');
	var mgtDescTit=mgtDesc;
	   
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demo4_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w-150;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	
	var ajaxflag=true;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+ddKey;
	queryString=queryString+'&reportId='+reportId;
	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownIntExpAnalysis.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
			    var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 150;
		  	    var top = windowHeight / 2 - 150;
		  	    var w = 300;
		  	    var h = 300;

		  	    if (flag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (flag == 1) {
		  	     /*    grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';
			  	 
			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<h3 style='color:#008ee4 !important;margin-left:3px;'>"+tit+" :</h3><h3 style='color:#000000 !important;'>"+mgtDescTit+"</h3><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+ddKey+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<h3 style='color:#008ee4 !important;margin-left:3px;'>"+tit+" :</h3><h3 style='color:#000000 !important;'>"+mgtDescTit+"</h3>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	drillTable=$('#demo4DrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demo4DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demo4DrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);  
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
}

/* var myHeight=window.innerHeight;
if(myHeight<=800){
	$('#loa tbody tr td').css('font-size','12px');
	$('#loa tbody tr td').css('padding','2px');
	$('.loanetd').css('padding','0px');
}else{
	$('#loa tbody tr td').css('font-size','18px');
	$('#loa tbody tr td').css('padding','5px');
	$('.loanetd').css('padding','2px');
} 
if(myHeight<=800){
	$('#table-example-1 th').css('padding','0.3em');
	$('#table-example-1 th, #table-example-1 td').css('padding','0.1rem 1rem');
	$('#table-example-1 td').css('font-size','14px');
}else{
	$('#table-example-1 th').css('padding','0.5em');
	$('#table-example-1 th, #table-example-1 td').css('padding','0.5rem 1rem');
	$('#table-example-1 td').css('font-size','16px');
}  */

function widgetExportPanelHeightTrig(){
	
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
	 		/*userPrefWidgets();*/
		}else{
			$('#show_split img').trigger('click');
		}
	}
}

//End Multiple charts Export
function fnRemoveDataTable(){
	if($("#rightPane").length > 0 ){
		for(var items=1; items <= 4; items++){
			var tableID_wrapper = $("#rightPane > #sortable > #item"+items+" > .widget-content div.dataTables_wrapper").attr('id');
			if(tableID_wrapper !="" && tableID_wrapper !=undefined && tableID_wrapper !="undefined"){
				tableID_wrapper =  tableID_wrapper.toString();
				var tableID = tableID_wrapper.toString().split("_")[0];
				if($("#"+tableID+"").length > 0 ){
					var bodyHeight = $('#'+tableID_wrapper+' > .dataTables_scroll > .dataTables_scrollBody').outerHeight();
					var insidebodyHeight = $('#'+tableID_wrapper+' > .dataTables_scroll > .dataTables_scrollBody > table.gridView').outerHeight();
					if(bodyHeight < insidebodyHeight){
						$("#"+tableID+"").dataTable().fnDestroy();
						$("#"+tableID+" > thead th").css('font-size','9px');
						$("#"+tableID+" > tbody td").css('font-size','9px');
					 }
			     }
			}
		}//End For
	 }
} // End fnRemoveDataTable

function fnCallDataTable(){
 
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
			var tabSpanH=$('.intAssetCls').height()+7;
			var assignscroll=target+assignsep-60-tabSpanH+"px";
			$('#demoSnapShotLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	        $('#demoSnapShotLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);

	    	if(myHeight<=800){
	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-top','2px');
	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-bottom','2px');
	    	}else{
	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-top','4px');
	    		$('table#demoSnapShotLoans tbody th, table#demoSnapShotLoans tbody td').css('padding-bottom','4px');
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
			var tabSpanH=$('.intAssetCls').height()+7;
			var assignscroll=target+assignsep-60-tabSpanH+"px";
			$('#demoSnapShotDeposits_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
	        $('#demoSnapShotDeposits_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);

	    	if(myHeight<=800){
	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-top','2px');
	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-bottom','2px');
	    	}else{
	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-top','4px');
	    		$('table#demoSnapShotDeposits tbody th, table#demoSnapShotDeposits tbody td').css('padding-bottom','4px');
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
	 			 $("#demo5_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
	 			 $("#demo5_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px'); 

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
		 			 $("#demo1_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
		 			 $("#demo1_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px'); 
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
		 			 $("#demo2_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
		 			 $("#demo2_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px'); 
		 			 $("#demo2_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td img").css('height','20px'); 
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
	 			 $("#demo4_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
	 			 $("#demo4_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px'); 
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
		 			 $("#demo8_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','18px');
		 			 $("#demo8_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','18px');  
	 	       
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
			    });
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
		 			 /* $("#demo9_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','18px');
		 			 $("#demo9_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','18px'); */ 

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
		 			 $("#demo11_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
		 			 $("#demo11_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px');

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
		 			 $("#demo12_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
		 			 $("#demo12_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px');
		       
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
		 			 $("#demo13_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
		 			 $("#demo13_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px');
		       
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
		 			 $("#demo14_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
		 			 $("#demo14_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px');
		       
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
	 			 $("#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollBody > table#demoRM > thead > tr > th").css('font-size','12px');
	 			 $("#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollBody > table#demoRM > tbody > tr > td").css('font-size','12px');
	 			 $("#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollBody > table#demoRM > tbody > tr > td img").css('height','18px');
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
	 			 $("#demoMostExpensive_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
	 			 $("#demoMostExpensive_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px');
	         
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
		 			 $("#demo22_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
		 			 $("#demo22_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px');
		       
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
				var tabSpanH=$('.sbuAnlysisCls').height()+5;
	 			var assignscroll=target+assignsep-60-tabSpanH+"px";

				  $('#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		          $('#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
		 		  $("#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
		 		  $("#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px');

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
		if($('#demoAssetLiabilities').length){
			  $('#demoAssetLiabilities').dataTable( {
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
				  $('#demoAssetLiabilities > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		          $('#demoAssetLiabilities_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
		 			 $("#demoAssetLiabilities_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > thead th").css('font-size','12px');
		 			 $("#demoAssetLiabilities_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody td").css('font-size','12px');
		    	if(myHeight<=800){
		    		$('table#demoAssetLiabilities tbody td').css('font-size','12px');
		    		$('table#demoAssetLiabilities tbody th, table#demoAssetLiabilities tbody td').css('padding-top','2px');
		    		$('table#demoAssetLiabilities tbody th, table#demoAssetLiabilities tbody td').css('padding-bottom','2px');
		    	}else{
		    		$('table#demoAssetLiabilities tbody th, table#demoAssetLiabilities tbody td').css('font-size','12px');
		    		$('table#demoAssetLiabilities tbody th, table#demoAssetLiabilities tbody td').css('padding-top','2px');
		    		$('table#demoAssetLiabilities tbody th, table#demo22 tbody td').css('padding-bottom','2px');
		    	}
		}
	} // End fnCallDataTable

	function WidgetChannelGrowthNew(level,name,method,pref,date){
		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetChannelGrowthNew.html?',
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
			   if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 if(output.trim()!="" && output.trim()!="0"){
			 		$('#panel'+level+'_content').html(output);
			 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
			 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
					  $('#demo22').dataTable( {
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
				 	
				 		$('#demo22_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
				 	    $('#demo22_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			 	        var myHeight=window.innerHeight;
			 	        if(myHeight<=800){
				    		$('table#demo22 tbody td').css('font-size','12px');
				    		$('table#demo22 tbody th, table#demo22 tbody td').css('padding-top','2px');
				    		$('table#demo22 tbody th, table#demo22 tbody td').css('padding-bottom','2px');
				    	}else{
				    		$('table#demo22 tbody th, table#demo22 tbody td').css('font-size','12px');
				    		$('table#demo22 tbody th, table#demo22 tbody td').css('padding-top','2px');
				    		$('table#demo22 tbody th, table#demo22 tbody td').css('padding-bottom','2px');
				    	}
			      }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;">'+msgNoRecords+'</p>');
			      }
			   }
			}
	  	});
	}

	function WidgetPerformingLoans(level,name,method,pref,date){

		$('.panel'+level+'_content').html(name);
		$('.panel'+level+'_datecontent').html(date);
		if(level=="1" || level=="4"){
			$('.panel'+level+'_datecontent').css('color','#008EE4');
		}else{
			$('.panel'+level+'_datecontent').css('color','#6BAA01');
		}
		var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
		var queryString='';
		queryString=queryString+'reportId='+reportId;
		
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetPerformingLoans.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		   if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				  $('#demoPerformingLoans').dataTable( {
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
			 			  $('#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
			 	          $('#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
		 	         var myHeight=window.innerHeight;
		 	        if(myHeight<=800){
			    		$('table#demoPerformingLoans tbody td').css('font-size','14px');
			    		$('table#demoPerformingLoans tbody th, table#demoPerformingLoans tbody td').css('padding-top','2px');
			    		$('table#demoPerformingLoans tbody th, table#demoPerformingLoans tbody td').css('padding-bottom','2px');
			    	}else{
			    		$('table#demoPerformingLoans tbody th, table#demoPerformingLoans tbody td').css('font-size','14px');
			    		$('table#demoPerformingLoans tbody th, table#demoPerformingLoans tbody td').css('padding-top','2px');
			    		$('table#demoPerformingLoans tbody th, table#demoPerformingLoans tbody td').css('padding-bottom','2px');
			    	}
		      }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;">'+msgNoRecords+'</p>');
		      }
		   }
			}
	  	});
}

var RevPerformingLoansflag=0;
function closePerformingLoansDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (RevPerformingLoansflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ RevPerformingLoansflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (RevPerformingLoansflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ RevPerformingLoansflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTablePerformingLoans;
function fnPerformingLoans(selPeriod,tenorCodes){
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demoPerformingLoans_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'tenorCodes='+tenorCodes;
	queryString=queryString+'&reportId='+reportId;
	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownPerformingLoans.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (RevPerformingLoansflag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ RevPerformingLoansflag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (RevPerformingLoansflag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ RevPerformingLoansflag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTablePerformingLoans.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTablePerformingLoans.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTablePerformingLoans.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTablePerformingLoans.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#4A8062 !important;'>"+tit+"</h3></div><div style='float:right;margin-right:30px;'><h3 style='color:#4A8062 !important;'>"+msgPeriod+"  : </h3><h3>"+selPeriod+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTablePerformingLoans=$('#demoPerformingLoansDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoPerformingLoansDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoPerformingLoansDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
	}

var RevNonInterestIncomeflag=0;
function closeNonInterestIncomeDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (RevNonInterestIncomeflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ RevNonInterestIncomeflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (RevNonInterestIncomeflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ RevNonInterestIncomeflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTableNonInterestIncome;
function fnDrillDownNonInterestIncome(selPeriod,mgtLine,desc,curMnth,prevMnth){
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demo10_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
  	var lightw=w-170;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
	queryString=queryString+'&promptString2='+mgtLine;
	queryString=queryString+'&reportId='+reportId;
	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownNonInterestIncome.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (RevNonInterestIncomeflag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ RevNonInterestIncomeflag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (RevNonInterestIncomeflag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ RevNonInterestIncomeflag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTableNonInterestIncome.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTableNonInterestIncome.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTableNonInterestIncome.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTableNonInterestIncome.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#00B2A4 !important;'>"+tit+":</h3><h3>"+desc+"</h3></div><div style='float:right;margin-right:30px;'><h3 style='color:#00B2A4 !important;'></h3><h3></h3><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+mgtLine+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#00B2A4 !important;'>"+tit+":</h3><h3>"+desc+"</h3></div><div style='float:right;margin-right:30px;'><h3 style='color:#00B2A4 !important;'></h3><h3></h3></div></div>");
			 	 $('#demoNonInterestIncomeDrillDownCurrentMonth').html(curMnth);
			 	 $('#demoNonInterestIncomeDrillDownPreviousMonth').html(prevMnth);			 	 
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTableNonInterestIncome=$('#demoNonInterestIncomeDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoNonInterestIncomeDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoNonInterestIncomeDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
	}

var RevTop10Dealsflag=0;
function closeTop10DealsDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (RevTop10Dealsflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ RevTop10Dealsflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (RevTop10Dealsflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ RevTop10Dealsflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTableTop10Deals;
function fnDrillDownTop10Deals(contractId,name){
	
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	
 	var level=$('#myChartIdWidgetTop10Deals').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w-150;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var ajaxflag=true;
	
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+contractId;
	queryString=queryString+'&reportId='+reportId;
	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownTop10Deals.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (RevTop10Dealsflag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ RevTop10Dealsflag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (RevTop10Dealsflag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ RevTop10Dealsflag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTableTop10Deals.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTableTop10Deals.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTableTop10Deals.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTableTop10Deals.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);         
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#008EE4 !important;'>"+tit+" :</h3><h3>"+name+" </h3></div><div style='float:right;margin-right:30px;'><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+contractId+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#008EE4 !important;'>"+msgPeriod+": </h3><h3>"+datetit+"</h3><h3></h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#008EE4 !important;'>"+tit+" :</h3><h3>"+name+" </h3></div><div style='float:right;margin-right:30px;'><h3 style='color:#008EE4 !important;'>"+msgPeriod+": </h3><h3>"+datetit+"</h3><h3></h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTableTop10Deals=$('#demoTop10DealsDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoTop10DealsDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoTop10DealsDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
	}	

var RevRMTopBottomPerformersflag=0;
         
function closeRmTopBottomPerformersDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (RevRMTopBottomPerformersflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ RevRMTopBottomPerformersflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (RevRMTopBottomPerformersflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ RevRMTopBottomPerformersflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}




var drillTableRMTopBottomPerformers;
function fnDrillDownRMTopBottomPerformers(staffId,titleName){
  
	if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demoRM_wrapper').parent().parent().attr('id');
 	
 	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();

	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/1.5;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+staffId;
	queryString=queryString+'&reportId='+reportId;

	ajx_req1= $.ajax({ url: 'WidgetDrillDownRMTopBottomPerformers.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (RevRMTopBottomPerformersflag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ RevRMTopBottomPerformersflag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	      
		  	    }
		  	    else if (RevRMTopBottomPerformersflag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ RevRMTopBottomPerformersflag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTableRMTopBottomPerformers.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTableRMTopBottomPerformers.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTableRMTopBottomPerformers.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTableRMTopBottomPerformers.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#6c006b !important;'>"+tit+" :</h3><h3> "+titleName+"</h3> </div><div style='float:right;margin-right:30px;'><h3></h3><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+staffId+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/> <h3 style='color:#6c006b !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#6c006b !important;'>"+tit+" :</h3><h3> "+titleName+"</h3> </div><div style='float:right;margin-right:30px;'><h3></h3><h3 style='color:#6c006b !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTableRMTopBottomPerformers=$('#demoRMTopBottomPerformersDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoRMTopBottomPerformersDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoRMTopBottomPerformersDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
	}

var RevBranchEfficiencyflag=0;
function closeBranchEfficiencyDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (RevBranchEfficiencyflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ RevBranchEfficiencyflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (RevBranchEfficiencyflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ RevBranchEfficiencyflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTableBranchEfficiency;
function fnDrillDownBranchEfficiency(obj,visionOuc,visionOucDesc){	
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demo1_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+visionOuc;
	queryString=queryString+'&reportId='+reportId;

	ajx_req1= $.ajax({ url: 'WidgetDrillDownBranchEfficiency.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (RevBranchEfficiencyflag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ RevBranchEfficiencyflag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (RevBranchEfficiencyflag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ RevBranchEfficiencyflag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTableBranchEfficiency.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTableBranchEfficiency.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTableBranchEfficiency.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTableBranchEfficiency.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
				 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#319A65 !important;'>"+tit+" :</h3><h3>"+visionOucDesc+"</h3></div><div style='float:right;margin-right:30px;'><h3> </h3> <img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+visionOuc+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#008EE4 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#319A65 !important;'>"+tit+" :</h3><h3>"+visionOucDesc+"</h3></div><div style='float:right;margin-right:30px;'><h3> </h3><h3 style='color:#008EE4 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTableBranchEfficiency=$('#demoBranchEfficiencyDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoBranchEfficiencyDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoBranchEfficiencyDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
	}
var RevMostExpensiveBranchesflag=0;
function closeMostExpensiveBranchesDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (RevMostExpensiveBranchesflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ RevMostExpensiveBranchesflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (RevMostExpensiveBranchesflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ RevMostExpensiveBranchesflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTableMostExpensiveBranches;
function fnDrillDownMostExpensiveBranches(obj,visionOuc,visionOucDesc){
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demoMostExpensive_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+visionOuc;
	queryString=queryString+'&reportId='+reportId;

	ajx_req1= $.ajax({ url: 'WidgetDrillDownMostExpensiveBranches.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (RevMostExpensiveBranchesflag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ RevMostExpensiveBranchesflag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (RevMostExpensiveBranchesflag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ RevMostExpensiveBranchesflag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTableMostExpensiveBranches.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTableMostExpensiveBranches.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTableMostExpensiveBranches.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTableMostExpensiveBranches.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#319A65 !important;'>"+tit+" :</h3><h3>"+visionOucDesc+"</h3></div><div style='float:right;margin-right:30px;'><h3> </h3><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+visionOuc+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/> <h3 style='color:#319A65 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#319A65 !important;'>"+tit+" :</h3><h3>"+visionOucDesc+"</h3></div><div style='float:right;margin-right:30px;'><h3> </h3><h3 style='color:#319A65 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTableMostExpensiveBranches=$('#demoMostExpensiveBranchesDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoMostExpensiveBranchesDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoMostExpensiveBranchesDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
	}	

var RevDepositCompositionflag=0;
function closeDepositCompositionDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (RevDepositCompositionflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ RevDepositCompositionflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (RevDepositCompositionflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ RevDepositCompositionflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTableDepositComposition;
function fnDrillDownDepositComposition(obj,mgtLine,desc){
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demo8_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
var datetit=$('.'+d1[0]+"_datecontent"+'').text();	
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
   	//var aw=(w)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+mgtLine;
	queryString=queryString+'&reportId='+reportId;
	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownDepositComposition.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (RevDepositCompositionflag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ RevDepositCompositionflag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (RevDepositCompositionflag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ RevDepositCompositionflag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTableDepositComposition.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTableDepositComposition.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTableDepositComposition.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTableDepositComposition.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#76943C !important;'>"+tit+":</h3><h3>"+desc+"</h3></div><div style='float:right;margin-right:30px;'><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+mgtLine+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#76943C !important;'></h3><h3></h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#76943C !important;'>"+tit+":</h3><h3>"+desc+"</h3></div><div style='float:right;margin-right:30px;'><h3 style='color:#76943C !important;'>"+msgPeriod+" :</h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTableDepositComposition=$('#demoDepositCompositionDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoDepositCompositionDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoDepositCompositionDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
	}

function fnClickOnDepositTrendAnalysisCharts(selPeriod){
	if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#myChartIdWidgetDepositTrendAnalysis').parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	var ajaxError=false;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
	queryString=queryString+'&promptString2='+selPeriod;
	queryString=queryString+'&reportId='+reportId;
	
	var per=selPeriod.split("-");
	ajx_req1= $.ajax({ url: 'WidgetDrillDownDepositTrendAnalysis.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
	 		 if(ajaxError!=true){ 	  
			 		 document.getElementById('dialog').style.display='none';
					 document.getElementById('dialog_overlay').style.display='none';
					 if(ajaxflag==true){
						var windowWidth = $(window).width();
				  	    var windowHeight = $(window).height();
		
				  	    var left = windowWidth / 2 - 50;
				  	    var top = windowHeight / 2 - 50;
				  	    var w = 100;
				  	    var h = 100;
		
				  	    if (Revflag == 0) {
				  	        /* grower.css({
				  	            opacity: 0
				  	        }); */
				  	        grower
				  	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
				  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
				  	    }
				  	    else if (Revflag == 1) {
				  	        /* grower
				  	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
				  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
				  	    }
				  	 	 $('lightcontent').css({'opacity':'1'});
				  	 	 document.getElementById('lightcontent').style.display='block';
					  	 document.getElementById('fadecontent').style.display='block';
		
					  	 drillTable.fnAdjustColumnSizing(); 
					     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
					      
					    setTimeout(function (){ 
					       drillTable.fnAdjustColumnSizing(); 
					      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
					    }, 500);
					 }
	 		 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#DDB74E !important;'>"+tit+"</h3></div><div style='float:right;margin-right:30px;'><h3> </h3><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+selPeriod+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#DDB74E !important;'>"+msgPeriod+"  : </h3><h3>"+per[1]+"</h3></div></div>");
				 var peri=per[2].replace("_"," ");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#DDB74E !important;'>"+tit+"</h3></div><div style='float:right;margin-right:30px;'><h3> </h3><h3 style='color:#DDB74E !important;'>"+msgPeriod+"  : </h3><h3>"+peri+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoDepositTrendAnalysisDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoDepositTrendAnalysisDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoDepositTrendAnalysisDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			} 
	  }); 	
}

var Assetflag=0;
function closeDepositTrendAnalysisDrillDown(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (Revflag == 0) {
	        /* grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (Revflag == 1) {
	        /* grower
	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');    
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}		

var Assetflag=0;
function closeRevenuebyRegionProvinceDrillDown(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (Revflag == 0) {
	        /* grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){Assetflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (Revflag == 1) {
	        /* grower
	            .hide('scale', {percent: 50}, 500, function(){Assetflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');    
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}	

/* Revenue by Region - Drilldown Click Event */
function fnDrillDownRevenuebyRegionCharts(regionProvince,regionProvinceDesc){		
	if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#myMapIdWidgetRevenuebyRegionProvince').parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
	queryString=queryString+'&promptString2='+regionProvince;
	queryString=queryString+'&reportId='+reportId;
	
	var ajaxflag=true;
	ajx_req1= $.ajax({ url: 'WidgetDrillDownRevenuebyRegionProvince.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;
		  	    if (flag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (flag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#e96e32 !important;'>"+tit+" :</h3><h3>"+regionProvinceDesc+" </h3></div><div style='float:right;margin-right:30px;'><h3> </h3> <h3 style='color:#e96e32 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoRevenuebyRegionProvinceDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoRevenuebyRegionProvinceDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoRevenuebyRegionProvinceDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
}

var RevInvestmentCompositionflag=0;
function closeInvestmentCompositionDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (RevInvestmentCompositionflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ RevInvestmentCompositionflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (RevInvestmentCompositionflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ RevInvestmentCompositionflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTableInvestmentComposition;
function fnDrillDownInvestmentComposition(obj,mrlLine,desc){
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
     
 	$('#rightPane').append('<div id="commonOverlay"></div>');
 	var level=$('#demo9_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	
	
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();
	
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
   	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");
	var ajaxflag=true;
	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'&promptString1='+promptString1;
	queryString=queryString+'&promptString2='+mrlLine;
	queryString=queryString+'&reportId='+reportId;

	
	ajx_req1= $.ajax({ url: 'WidgetDrillDownInvestmentcomposition.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (RevInvestmentCompositionflag == 0) {
		  	       /*  grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ RevInvestmentCompositionflag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (RevInvestmentCompositionflag == 1) {
		  	        /* grower
		  	            .hide('scale', {percent: 50}, 500, function(){ RevInvestmentCompositionflag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTableInvestmentComposition.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTableInvestmentComposition.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTableInvestmentComposition.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTableInvestmentComposition.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {	 		 
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#B2A2C6 !important;'>"+tit+":</h3><h3>"+desc+"</h3></div><div style='float:right;margin-right:30px;'><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+mrlLine+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#B2A2C6 !important;'></h3><h3></h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#B2A2C6 !important;'>"+tit+":</h3><h3>"+desc+"</h3></div><div style='float:right;margin-right:30px;'><h3 style='color:#B2A2C6 !important;'>"+msgPeriod+" :</h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTableInvestmentComposition=$('#demoInvestmentCompositionDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoInvestmentCompositionDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoInvestmentCompositionDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 	
	}
function closeLoanExposurebySectorDrillDownPanel(){
	   var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (flag == 0) {
	        /* grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (flag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
$('#lightcontent').html('');	    
document.getElementById('lightcontent').style.display='none';
document.getElementById('fadecontent').style.display='none';
$('#rightPane > #commonOverlay').remove();
}

var drillTable;
function fnClickOnLoanExposurebySector(cborgcode,cborgcodeDesc){
 if(toggled == true){
		$('#show_split img').trigger('click');
 }
	document.getElementById('dialog').style.display='block';
 document.getElementById('dialog_overlay').style.display='block';
 $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
  
	$('#rightPane').append('<div id="commonOverlay"></div>');
	var level=$('#mychartIdWidgetLoanExposurebySector').parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();
	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-318;
	var w=$('#center').parent().width();
	var lightw=w;
	var aw=(w-lightw)/2;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");

	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var queryString='';
	var promptString1 = document.getElementById('txtPromptString1').value;
	queryString=queryString+'promptString1='+promptString1;
    queryString=queryString+'&promptString2='+cborgcode;
	queryString=queryString+'&reportId='+reportId;
	
	var ajaxflag=true;
	ajx_req1= $.ajax({ url: 'WidgetDrillDownLoanExposurebySector.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },
	 	  complete:function(output){
		 	  
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (flag == 0) {
		  	        /* grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (flag == 1) {
		  	       /*  grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	 drillTable.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			       drillTable.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTable.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 //$('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#A35107 !important;'>"+tit+" :</h3><h3>"+cborgcodeDesc+" </h3></div><div style='float:right;margin-right:30px;'><img style='padding-left:5px;cursor:pointer;' data-reportid='"+reportId+"' data-promptString1='"+promptString1+"' data-promptString2='"+cborgcode+"' onClick='drillDownExport(this)' id='btnExl' title='"+msgTitleExcel+"' class='excel' src='images/excel_icon.gif' title='"+msgTitleExcel+"'/><h3 style='color:#A35107 !important;'> Period : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#A35107 !important;'>"+tit+" :</h3><h3>"+cborgcodeDesc+" </h3></div><div style='float:right;margin-right:30px;'><h3 style='color:#A35107 !important;'> Period : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	 drillTable=$('#demoLoanExposurebySectorDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoLoanExposurebySectorDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoLoanExposurebySectorDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
}

function WidgetLoanDepositValue(level,name,method,pref,date){

	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'reportId='+reportId;
	
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		FusionCharts.setCurrentRenderer('javascript');
 		if  ( FusionCharts( "myChartIdWidgetLoanDepositValue" ) )  FusionCharts( "myChartIdWidgetLoanDepositValue" ).dispose();
 		var myChartIdWidgetLoanDepositValue = new FusionCharts( "FusionCharts/MSColumn3D.swf",  "myChartIdWidgetLoanDepositValue", "100%", "100%", "0", "0" );
 		myChartIdWidgetLoanDepositValue.setXMLData(pref);
 		myChartIdWidgetLoanDepositValue.render("panel"+level+"_content");
		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	}else{	
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetLoanDepositValue.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 success: function(output) {
			  if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 if(output.trim()!="" && output.trim()!="0"){
			 		FusionCharts.setCurrentRenderer('javascript');
			 		if  ( FusionCharts( "myChartIdWidgetLoanDepositValue" ) )  FusionCharts( "myChartIdWidgetLoanDepositValue" ).dispose();
			 		var myChartIdWidgetLoanDepositValue = new FusionCharts( "FusionCharts/MSColumn3D.swf",  "myChartIdWidgetLoanDepositValue", "100%", "100%", "0", "0" );
			 		myChartIdWidgetLoanDepositValue.setXMLData(output);
			 		myChartIdWidgetLoanDepositValue.render("panel"+level+"_content");
					$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				    }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;">'+msgNoRecords+'</p>');
			      }
				}
			  }
		});
 	}
}	

function WidgetLoanDepositRatio(level,name,method,pref,date){

	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'reportId='+reportId;
	
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		FusionCharts.setCurrentRenderer('javascript');
 		if  ( FusionCharts( "myChartIdWidgetLoanDepositRatio" ) )  FusionCharts( "myChartIdWidgetLoanDepositRatio" ).dispose();
 		var myChartIdWidgetLoanDepositRatio = new FusionCharts( "FusionCharts/MSColumn3D.swf",  "myChartIdWidgetLoanDepositRatio", "100%", "100%", "0", "0" );
 		myChartIdWidgetLoanDepositRatio.setXMLData(pref);
 		myChartIdWidgetLoanDepositRatio.render("panel"+level+"_content");
		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	}else{	
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetLoanDepositRatio.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 success: function(output) {
			  if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 if(output.trim()!="" && output.trim()!="0"){
			 		FusionCharts.setCurrentRenderer('javascript');
			 		if  ( FusionCharts( "myChartIdWidgetLoanDepositRatio" ) )  FusionCharts( "myChartIdWidgetLoanDepositRatio" ).dispose();
			 		var myChartIdWidgetLoanDepositRatio = new FusionCharts( "FusionCharts/MSColumn3D.swf",  "myChartIdWidgetLoanDepositRatio", "100%", "100%", "0", "0" );
			 		myChartIdWidgetLoanDepositRatio.setXMLData(output);
			 		myChartIdWidgetLoanDepositRatio.render("panel"+level+"_content");
					$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
			 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				    }else{
			 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;">'+msgNoRecords+'</p>');
			      }
				}
			  }
		});
 	}
}

function fnExcelExport(obj){
	var queryString='';
	var reportTitle=$(obj).attr('data-title');
	var reportId=$(obj).attr('data-id');
	
	queryString=queryString+'reportId='+reportId;
	queryString=queryString+'&reportTitle='+reportTitle;
	
	$.ajax({
		    url: "xlsExportDrillDownWidget.html?"+queryString,
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    cache: false,
		    data:{},
		    beforeSend: function (){
		     showProgressBar();
		    },
		    complete: function (){
		     hideProgressBar();
		    },
			success: function (data, textStatus ){
		        var fileName = reportTitle+".xlsx";
		        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
		    },error: function (XMLHttpRequest, textStatus, errorThrown) {
			    $.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
					content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
					type:"error"
				});
	    	}  
 	});
}


function WidgetAssetLiabilities(level,name,method,pref,date){
	$('.panel'+level+'_content').html(name);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	$('.panel'+level+'_datecontent').html(date);
	
	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');

	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	
	var queryString='';
	queryString=queryString+'level='+level;
	queryString=queryString+'&reportId='+reportId;
		
	ajx_req1= $.ajax({ url: 'WidgetAssetLiabilities.html?'+queryString,
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  success: function(output) {
 		if(document.getElementById('item'+level+'').style.visibility=="visible"){
		 	if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
		 		   $("#demoAssetLiabilities").dataTable( {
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
		 			var tabSpanH=$('.intAssetLiabilities').height()+7;
		 			var assignscroll=target+assignsep-60-tabSpanH+"px";
		 			
		 			  $('#demoAssetLiabilities_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoAssetLiabilities_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll); 
	 	           var myHeight=window.innerHeight;
	 	           if(myHeight<=800){
		 	    		$('table#demoAssetLiabilities tbody th, table#demoAssetLiabilities tbody td').css('padding-top','2px');
		 	    		$('table#demoAssetLiabilities tbody th, table#demoAssetLiabilities tbody td').css('padding-bottom','2px');
		 	    	}else{
		 	    		$('table#demoAssetLiabilities tbody th, table#demoAssetLiabilities tbody td').css('padding-top','4px');
		 	    		$('table#demoAssetLiabilities tbody th, table#demoAssetLiabilities tbody td').css('padding-bottom','4px');
		 	    	} 
		 	}else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		    }
 	  	}
		}
  	});
}

function WidgetIncExpAnalysis(level,name,method,pref,date){
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'reportId='+reportId;

	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetIncExpAnalysis.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	   success: function(output) {
		   if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 if(output.trim()!="" && output.trim()!="0"){
		 		$('#panel'+level+'_content').html(output);
		 		$('#panel'+level+'_content > #dddd').height($('#panel'+level+'_content').height());
		 		$('#panel'+level+'_content > #dddd').width($('#panel'+level+'_content').width());
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
		 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
				    $('#demoIncExpAnalysis').dataTable( {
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
			 			  $('#demoIncExpAnalysis_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
			 	          $('#demoIncExpAnalysis_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);  
			  }else{
		 		  $('#panel'+level+'_content').html('<p style="padding:5px;color:red;border-bottom:0px !important;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
			}
			}
	  });
}

function WidgetIncomeDerivedFromAssets(level,name,method,pref,date){
	
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'reportId='+reportId;
	
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		FusionCharts.setCurrentRenderer('javascript');
 		if  ( FusionCharts( "myChartIdWidgetIncomeDerivedFromAssets" ) )  FusionCharts( "myChartIdWidgetIncomeDerivedFromAssets" ).dispose();
 		var myChartIdWidgetIncomeDerivedFromAssets = new FusionCharts( "FusionCharts/StackedColumn2D.swf",  "myChartIdWidgetIncomeDerivedFromAssets", "100%", "100%", "0", "0");
 		myChartIdWidgetIncomeDerivedFromAssets.setXMLData(pref);
 		myChartIdWidgetIncomeDerivedFromAssets.render("panel"+level+"_content");
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	}else{		
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetIncomeDerivedFromAssets.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
			   if(document.getElementById('item'+level+'').style.visibility=="visible"){
				 if(output.trim()!="" && output.trim()!="0"){
			 		FusionCharts.setCurrentRenderer('javascript');
			 		if  ( FusionCharts( "myChartIdWidgetIncomeDerivedFromAssets" ) )  FusionCharts( "myChartIdWidgetIncomeDerivedFromAssets" ).dispose();
			 		var myChartIdWidgetIncomeDerivedFromAssets = new FusionCharts( "FusionCharts/StackedColumn2D.swf",  "myChartIdWidgetIncomeDerivedFromAssets", "100%", "100%", "0", "0");
			 		myChartIdWidgetIncomeDerivedFromAssets.setXMLData(output);
			 		myChartIdWidgetIncomeDerivedFromAssets.render("panel"+level+"_content");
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
function WidgetRevenueByBusinessSegments(level,name,method,pref,date){
	
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'reportId='+reportId;
	
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		 FusionCharts.setCurrentRenderer('javascript');
 		 if  ( FusionCharts( "myMapIdWidgetRevenueByBusinessSegments" ) )  FusionCharts( "myMapIdWidgetRevenueByBusinessSegments" ).dispose();
	 	 var myMapIdWidgetRevenueByBusinessSegments = new FusionCharts("FusionCharts/Pie3D.swf", "myMapIdWidgetRevenueByBusinessSegments", "100%", "100%", "0","0");
	 		 myMapIdWidgetRevenueByBusinessSegments.setXMLData(pref);		   
	 	     myMapIdWidgetRevenueByBusinessSegments.render("panel"+level+"_content");
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
	 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	}else{
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
			$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
			ajx_req1= $.ajax({ url: 'WidgetRevenueByBusinessSegments.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
				  if(output.trim()!="" && output.trim()!="0"){
					  FusionCharts.setCurrentRenderer('javascript');
				 	  if  ( FusionCharts( "myMapIdWidgetRevenueByBusinessSegments" ) )  FusionCharts( "myMapIdWidgetRevenueByBusinessSegments" ).dispose();
					 	 var myMapIdWidgetRevenueByBusinessSegments = new FusionCharts("FusionCharts/Pie3D.swf", "myMapIdWidgetRevenueByBusinessSegments", "100%", "100%", "0","0");
					  		 myMapIdWidgetRevenueByBusinessSegments.setXMLData(output);		   
					 	     myMapIdWidgetRevenueByBusinessSegments.render("panel"+level+"_content");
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

function WidgetEquityUnderwritingGrossSpread(level,name,method,pref,date){

	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'reportId='+reportId;
	
	document.getElementById('item'+level+'').style.visibility='visible';
	$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		FusionCharts.setCurrentRenderer('javascript');
 		if  ( FusionCharts( "myChartIdWidgetEquityUnderwritingGrossSpread" ) )  FusionCharts( "myChartIdWidgetEquityUnderwritingGrossSpread" ).dispose();
 		var myChartIdWidgetEquityUnderwritingGrossSpread = new FusionCharts( "FusionCharts/MSColumn3DLineDY.swf",  "myChartIdWidgetEquityUnderwritingGrossSpread", "100%", "100%", "0", "0" );
 		myChartIdWidgetEquityUnderwritingGrossSpread.setXMLData(pref);
 		myChartIdWidgetEquityUnderwritingGrossSpread.render("panel"+level+"_content");
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	}else{
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetEquityUnderwritingGrossSpread.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		FusionCharts.setCurrentRenderer('javascript');
			 		if  ( FusionCharts( "myChartIdWidgetEquityUnderwritingGrossSpread" ) )  FusionCharts( "myChartIdWidgetEquityUnderwritingGrossSpread" ).dispose();
			 		var myChartIdWidgetEquityUnderwritingGrossSpread = new FusionCharts( "FusionCharts/MSColumn3DLineDY.swf",  "myChartIdWidgetEquityUnderwritingGrossSpread", "100%", "100%", "0", "0" );
			 		myChartIdWidgetEquityUnderwritingGrossSpread.setXMLData(output);
			 		myChartIdWidgetEquityUnderwritingGrossSpread.render("panel"+level+"_content");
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

function WidgetNetRevenueActualVsPlan(level,name,method,pref,date){
	
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'reportId='+reportId;
	
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		FusionCharts.setCurrentRenderer('javascript');
 		if  ( FusionCharts( "myChartIdWidgetNetRevenueActualVsPlan" ) )  FusionCharts( "myChartIdWidgetNetRevenueActualVsPlan" ).dispose();
 		var myChartIdWidgetNetRevenueActualVsPlan = new FusionCharts( "FusionCharts/MultiLevelPie.swf",  "myChartIdWidgetNetRevenueActualVsPlan", "100%", "100%", "0", "0" );
 		myChartIdWidgetNetRevenueActualVsPlan.setXMLData(pref);
 		myChartIdWidgetNetRevenueActualVsPlan.render("panel"+level+"_content");
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
  	}else{		
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetNetRevenueActualVsPlan.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
			   if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		FusionCharts.setCurrentRenderer('javascript');
			 		if  ( FusionCharts( "myChartIdWidgetNetRevenueActualVsPlan" ) )  FusionCharts( "myChartIdWidgetNetRevenueActualVsPlan" ).dispose();
			 		var myChartIdWidgetNetRevenueActualVsPlan = new FusionCharts( "FusionCharts/MultiLevelPie.swf",  "myChartIdWidgetNetRevenueActualVsPlan", "100%", "100%", "0", "0" );
			 		myChartIdWidgetNetRevenueActualVsPlan.setXMLData(output);
			 		myChartIdWidgetNetRevenueActualVsPlan.render("panel"+level+"_content");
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
function WidgetLeagueTable(level,name,method,pref,date){
	
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'reportId='+reportId;
	
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		FusionCharts.setCurrentRenderer('javascript');
 		if  ( FusionCharts( "myChartIdWidgetLeagueTable" ) )  FusionCharts( "myChartIdWidgetLeagueTable" ).dispose();
 		var myChartIdWidgetLeagueTable = new FusionCharts( "FusionCharts/MSColumn2D.swf",  "myChartIdWidgetLeagueTable", "100%", "100%", "0", "0" );
 		myChartIdWidgetLeagueTable.setXMLData(pref);
 		myChartIdWidgetLeagueTable.render("panel"+level+"_content");
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	}else{		
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetLeagueTable.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		FusionCharts.setCurrentRenderer('javascript');
			 		if  ( FusionCharts( "myChartIdWidgetLeagueTable" ) )  FusionCharts( "myChartIdWidgetLeagueTable" ).dispose();
			 		var myChartIdWidgetLeagueTable = new FusionCharts( "FusionCharts/MSColumn2D.swf",  "myChartIdWidgetLeagueTable", "100%", "100%", "0", "0" );
			 		myChartIdWidgetLeagueTable.setXMLData(output);
			 		myChartIdWidgetLeagueTable.render("panel"+level+"_content");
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
function WidgetAccountsPayablebyAging(level,name,method,pref,date){
	
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'reportId='+reportId;
	
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		FusionCharts.setCurrentRenderer('javascript');
 		if  ( FusionCharts( "myChartIdWidgetAccountsPayablebyAging" ) )  FusionCharts( "myChartIdWidgetAccountsPayablebyAging" ).dispose();
 		var myChartIdWidgetAccountsPayablebyAging = new FusionCharts( "FusionCharts/Column2D.swf",  "myChartIdWidgetAccountsPayablebyAging", "100%", "100%", "0", "0" );
 		myChartIdWidgetAccountsPayablebyAging.setXMLData(pref);
 		myChartIdWidgetAccountsPayablebyAging.render("panel"+level+"_content");
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	}else{		
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetAccountsPayablebyAging.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		FusionCharts.setCurrentRenderer('javascript');
			 		if  ( FusionCharts( "myChartIdWidgetAccountsPayablebyAging" ) )  FusionCharts( "myChartIdWidgetAccountsPayablebyAging" ).dispose();
			 		var myChartIdWidgetAccountsPayablebyAging = new FusionCharts( "FusionCharts/Column2D.swf",  "myChartIdWidgetAccountsPayablebyAging", "100%", "100%", "0", "0" );
			 		myChartIdWidgetAccountsPayablebyAging.setXMLData(output);
			 		myChartIdWidgetAccountsPayablebyAging.render("panel"+level+"_content");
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
function WidgetAccountReceivablebyAging(level,name,method,pref,date){
	
	$('.panel'+level+'_content').html(name);
	$('.panel'+level+'_datecontent').html(date);
	if(level=="1" || level=="4"){
		$('.panel'+level+'_datecontent').css('color','#008EE4');
	}else{
		$('.panel'+level+'_datecontent').css('color','#6BAA01');
	}
	var reportId= $('#panel'+level+'_header > a.ui-link').attr('id');
	var queryString='';
	queryString=queryString+'reportId='+reportId;
	
	if(pref != null && pref != '' && pref.trim()!="" && pref.trim()!="0"){
		FusionCharts.setCurrentRenderer('javascript');
 		if  ( FusionCharts( "myChartIdWidgetAccountReceivablebyAging" ) )  FusionCharts( "myChartIdWidgetAccountReceivablebyAging" ).dispose();
 		var myChartIdWidgetAccountReceivablebyAging = new FusionCharts( "FusionCharts/Column3D.swf",  "myChartIdWidgetAccountReceivablebyAging", "100%", "100%", "0", "0" );
 		myChartIdWidgetAccountReceivablebyAging.setXMLData(pref);
 		myChartIdWidgetAccountReceivablebyAging.render("panel"+level+"_content");
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetname" value="'+name+'"/>');
 		$('#panel'+level+'_content').append('<input type="hidden" id="widgetmethodname" value="'+method+'"/>');
	}else{		
		$('.panel'+level+'_content').html(name);
		document.getElementById('item'+level+'').style.visibility='visible';
		$('#panel'+level+'_content').html('<img src="images/loadtext.gif"/>');
		ajx_req1= $.ajax({ url: 'WidgetAccountReceivablebyAging.html?'+queryString,
			  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			  success: function(output) {
				if(document.getElementById('item'+level+'').style.visibility=="visible"){
			 	 if(output.trim()!="" && output.trim()!="0"){
			 		FusionCharts.setCurrentRenderer('javascript');
			 		if  ( FusionCharts( "myChartIdWidgetAccountReceivablebyAging" ) )  FusionCharts( "myChartIdWidgetAccountReceivablebyAging" ).dispose();
			 		var myChartIdWidgetAccountReceivablebyAging = new FusionCharts( "FusionCharts/Column3D.swf",  "myChartIdWidgetAccountReceivablebyAging", "100%", "100%", "0", "0" );
			 		myChartIdWidgetAccountReceivablebyAging.setXMLData(output);
			 		myChartIdWidgetAccountReceivablebyAging.render("panel"+level+"_content");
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

var SnapShotLoansflag=0;
function closeSnapShotLoansDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (SnapShotLoansflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ SnapShotLoansflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (SnapShotLoansflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ RevRMTopBottomPerformersflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTableSnapShotLoans;
function fnDrillDownSnapShotLoans(obj){
	var mgtLine=$(obj).parent().attr('data-name');
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
 	$('#rightPane').append('<div id="commonOverlay"></div>');
    
 	var titleName=$(obj).text();
	var level=$('#demoSnapShotLoans_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();

	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
	var lightw=w;
	var aw=(w-lightw)/1.5;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");

	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var promptString1 = document.getElementById('txtPromptString1').value;
	var queryString='';
	queryString=queryString+'promptString2='+mgtLine;
	queryString=queryString+'&promptString1='+promptString1;
	queryString=queryString+'&reportId='+reportId;
	
	var ajaxflag=true;
	ajx_req1= $.ajax({ url: 'WidgetDrillDownSnapShotLoans.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },complete:function(output){
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (SnapShotLoansflag == 0) {
		  	        /* grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (SnapShotLoansflag == 1) {
		  	       /*  grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	drillTableSnapShotLoans.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTableSnapShotLoans.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			    	drillTableSnapShotLoans.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTableSnapShotLoans.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#376091 !important;'>"+tit+" :</h3><h3> "+titleName+"</h3> </div><div style='float:right;margin-right:30px;'><h3></h3> <h3 style='color:#376091 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	drillTableSnapShotLoans=$('#demoSnapShotLoansDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoSnapShotLoansDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoSnapShotLoansDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
}

var SnapShotDepositsflag=0;
function closeSnapShotDepositsDrillDownPanel(){
	    var windowWidth = $(window).width();
	    var windowHeight = $(window).height();
	    var left = windowWidth / 2 - 100;
	    var top = windowHeight / 2 - 100;
	    var w = 200;
	    var h = 200;
	    if (SnapShotDepositsflag == 0) {
	       /*  grower.css({
	            opacity: 0
	        }); */
	        grower
	            .show('scale', {percent: 100}, 500, function(){ SnapShotDepositsflag = 1; })
	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
	    }
	    else if (SnapShotDepositsflag == 1) {
	       /*  grower
	            .hide('scale', {percent: 50}, 500, function(){ RevRMTopBottomPerformersflag = 0; })
	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
	    }
   $('#lightcontent').html('');
   document.getElementById('lightcontent').style.display='none';
   document.getElementById('fadecontent').style.display='none';
   $('#rightPane > #commonOverlay').remove();
}
var drillTableSnapShotDeposits;
function fnDrillDownSnapShotDeposits(obj){
	var mgtLine=$(obj).parent().attr('data-name');
    if(toggled == true){
		$('#show_split img').trigger('click');
    }
	document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
 	$('#rightPane').append('<div id="commonOverlay"></div>');
    
 	var titleName=$(obj).text();
	var level=$('#demoSnapShotDeposits_wrapper').parent().parent().attr('id');
	var tit=$('.'+level+'').text();
	var d1=level.split("_");
	var datetit=$('.'+d1[0]+"_datecontent"+'').text();

	$('.wowwindow-title').html(tit);
	var myHeight=window.innerHeight;
	var minusHeight=myHeight-235+"px";
	var minusDataHeight=myHeight-300;
   	var w=$('#center').parent().width();
	var lightw=w;
	var aw=(w-lightw)/1.5;
	$('.white_overlaycontent').css('width',lightw);
	$('.white_overlaycontent').css('max-width',lightw);
	$('.white_overlaycontent').css('left',aw);
	$('.white_overlaycontent').css('right',aw);
	$('.white_overlaycontent').css('top','');
	$('.white_overlaycontent').removeClass("top");

	var reportId= $('#panel'+d1[0].substring(5)+'_header > a.ui-link').attr('id');
	var promptString1 = document.getElementById('txtPromptString1').value;
	var queryString='';
	queryString=queryString+'promptString2='+mgtLine;
	queryString=queryString+'&promptString1='+promptString1;
	queryString=queryString+'&reportId='+reportId;

	
	var ajaxflag=true;
	ajx_req1= $.ajax({ url: 'WidgetDrillDownSnapShotDeposits.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend:function(output){
	 		 document.getElementById('dialog').style.display='block';
	 	     document.getElementById('dialog_overlay').style.display='block';
	 	     $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 	  },complete:function(output){
	 		 document.getElementById('dialog').style.display='none';
			 document.getElementById('dialog_overlay').style.display='none';
			 if(ajaxflag==true){
				var windowWidth = $(window).width();
		  	    var windowHeight = $(window).height();

		  	    var left = windowWidth / 2 - 50;
		  	    var top = windowHeight / 2 - 50;
		  	    var w = 100;
		  	    var h = 100;

		  	    if (SnapShotDepositsflag == 0) {
		  	        /* grower.css({
		  	            opacity: 0
		  	        }); */
		  	        grower
		  	            .show('scale', {percent: 100}, 500, function(){ flag = 1; })
		  	            .animate({'opacity':'1'} , { duration: 500, queue: false, easing: 'easeInCubic'});
		  	    }
		  	    else if (SnapShotDepositsflag == 1) {
		  	       /*  grower
		  	            .hide('scale', {percent: 50}, 500, function(){ flag = 0; })
		  	            .animate({'opacity':'0'} , { duration: 500, queue: false}); */
		  	    }
		  	 	 document.getElementById('lightcontent').style.display='block';
			  	 document.getElementById('fadecontent').style.display='block';

			  	drillTableSnapShotDeposits.fnAdjustColumnSizing(); 
			     var t = setTimeout(function () { drillTableSnapShotDeposits.fnAdjustColumnSizing(false);}, 100);
			      
			    setTimeout(function (){ 
			    	drillTableSnapShotDeposits.fnAdjustColumnSizing(); 
			      var t = setTimeout(function () { drillTableSnapShotDeposits.fnAdjustColumnSizing(false);}, 100);
			    }, 500);
			 }
	 	  },success: function(output) {
			 if(output.trim()!="" && output.trim()!="0"){
			 	 $('#lightcontent').html(output);
			 	 $('.slidingDiv > #panel2_header > .panel2_content').html("<div><div style='margin-left:10px;'><h3 style='color:#376091 !important;'>"+tit+" :</h3><h3> "+titleName+"</h3> </div><div style='float:right;margin-right:30px;'><h3></h3> <h3 style='color:#376091 !important;'>"+msgPeriod+" : </h3><h3>"+datetit+"</h3></div></div>");
			 	 $('.slidingDiv').css('height',minusHeight);
			 	drillTableSnapShotDeposits=$('#demoSnapShotDepositsDrillDown').dataTable( {
				        "scrollY": ""+minusDataHeight+"px",
				        "scrollX": true,
				        "paging":   false,
				        "ordering": false,
				        "info":     false,
				        "searchable": false,
						"destroy": false
				    } );
		 			  var assignscroll=minusDataHeight+"px";
				  	  $('.dataTables_filter').css('display','none');
		 			  $('#demoSnapShotDepositsDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height', 'auto'); 
		 	          $('#demoSnapShotDepositsDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height', assignscroll);
			  }else{
					$.msgBox({
						title:msgTitle,
					    content:msgNoRecords,
					    type:"error"
					});
					$('#commonOverlay').remove();
					ajaxflag=false;  
					return false;
		      }
			}
	  }); 
}