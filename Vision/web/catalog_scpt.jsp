<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script>
function fnCatEditQuery(){
	editText=true;
	
	$("#tree").fancytree({
	    disabled: true 
	});
	$("#column1-wrap > #column2 > div > #gridtableID1").attr( "disabled", "disabled").css( "background-color", "#fff" );
	$("#column1-wrap > #column2 > div > #gridtableID1").find("input,checkbox,select,img").attr("disabled", true);
	$("#gridtableID1 *").attr("disabled",true);
	$("#column1-wrap > #column2 > div > #gridtableID1").find("select[name='dropDownlist']").trigger("liszt:updated");
	$("#column1-wrap > #column2 > div > #gridtableID1").find("input[name='groupBy']").attr("disabled", true);

	document.getElementById('dialog1Pop').style.display='block';
	var msgEditQuery="<message:message code='editQuery' javaScriptEscape='true' />";
	$('#dialog1Pop .wowwindow-controlbar > .wowwindow-title').html(msgEditQuery);
	$('#txtCustomeQuery').attr('disabled',false);

	var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
 	if(dpHierarchy >0){
 		var custQuery=document.getElementById('txtCustomeQuery').value;
 		if(stringHasValue(custQuery)){
 			 $('#navcontainer ul  li#imgCatEditQuery a').removeAttr('disabled');
 			 $('#navcontainer ul  li#imgCatEditQuery a').css('color', '#FFF');
 			 $('#navcontainer ul  li#imgCatEditQuery a').css('opacity', '');
 			 $('#navcontainer ul  li#imgCatEditQuery a').attr('onClick','fnCatEditQuery()');
 		}else if(validateQuery('EditQuery') == false){
			return;
		}
		currentAction = "EditQuery";
	    $('#navcontainer ul li#imgCatDiscard a').removeAttr('disabled');
	    $('#navcontainer ul li#imgCatDiscard a').css('color', '#FFF');
	    $('#navcontainer ul li#imgCatDiscard a').css('opacity', '');
	    $('#navcontainer ul li#imgCatDiscard a').attr('onClick', 'fnCatDiscard()');
	}

   $('#navcontainer ul li#imgCatEditQuery a').attr('disabled','disabled');
   $('#navcontainer ul li#imgCatEditQuery a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatEditQuery a').css('opacity', '0.4');
   $('#navcontainer ul li#imgCatEditQuery a').removeAttr('onClick');
 
   $('#navcontainer ul li#imgCatLoad a').attr('disabled','disabled');
   $('#navcontainer ul li#imgCatLoad a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatLoad a').css('opacity','0.4');
   $('#navcontainer ul li#imgCatLoad a').removeAttr('onClick');

   $('#navcontainer ul  li#imgCatShowQuery a').attr('disabled','disabled');
   $('#navcontainer ul  li#imgCatShowQuery a').css('color', '#CCC');
   $('#navcontainer ul  li#imgCatShowQuery a').css('opacity', '0.4');
   $('#navcontainer ul  li#imgCatShowQuery a').removeAttr('onClick');
   
   $('#navcontainer ul li#imgCatClear a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatClear a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatClear a').css('opacity','');
   $('#navcontainer ul li#imgCatClear a').attr('onClick', 'fnCatClear()');
   
   $('#navcontainer ul li#imgCatSchedule a').attr('disabled','disabled');
   $('#navcontainer ul li#imgCatSchedule a').css('color', '#CCC');
   $('#navcontainer ul li#imgCatSchedule a').css('opacity','0.4');
   $('#navcontainer ul li#imgCatSchedule a').removeAttr('onClick');
   
   return false;
}

function fnTextQuery(e,vfield){ //While editing edit query popup
   $('#navcontainer ul li#imgCatExecute a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatExecute a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatExecute a').css('opacity', '');
   $('#navcontainer ul li#imgCatExecute a').attr('onClick', 'fnCatExecute()');
	    
   $('#navcontainer ul li#imgCatSave a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatSave a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatSave a').css('opacity', '');
   $('#navcontainer ul li#imgCatSave a').attr('onClick', 'fnSaveReport("SaveReport")');

   $('#navcontainer ul li#imgCatClear a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatClear a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatClear a').css('opacity', '');
   $('#navcontainer ul li#imgCatClear a').attr('onClick', 'fnCatClear()');

   $('#navcontainer ul li#imgCatSchedule a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatSchedule a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatSchedule a').css('opacity', '');
   $('#navcontainer ul li#imgCatSchedule a').attr('onClick', 'fnCatEmailSchedule("New")');

   var custQuery=document.getElementById('txtCustomeQuery').value;
   if(stringHasValue(custQuery)){
	   editText =true;
   }
}
function overlay(){
	document.getElementById('dialog').style.display='block';
	document.getElementById('dialog_overlay').style.display='block';
	$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	$('#dialog').css('z-index','9999');
	$('#dialog_overlay').css('z-index','9999');
}

function dTable(reportId){
	
	uploadReportID=reportId;
	var myHeightPOP=window.innerHeight;
    var minusHeightPOP1=myHeightPOP-100;
    var viewRept_topPOP1=$("div#"+reportId+" > div.viewRept_top").height();
    var exportButtonsHboxPOP1=$("div#"+reportId+" > div.exportButtonsHbox").height();
    if($('.dataTables_scrollBody > #reptTable > tbody > tr').length =="1000"){
  	   var viewRept_bottomPOP1=minusHeightPOP1-viewRept_topPOP1-exportButtonsHboxPOP1-45+"px";
    }else{
  	  var viewRept_bottomPOP1=minusHeightPOP1-viewRept_topPOP1-exportButtonsHboxPOP1-50+"px";
    }
	$("div#"+reportId+" >div.viewRept_bottom").height(viewRept_bottomPOP1);
    var myHeight=window.innerHeight;
    var minusHeight=myHeight-60;
    var minusHeight1=myHeight-100;
    var REPID=$('.reptsd').attr('id');
    var REPHT=minusHeight+"px";
      	$('#'+REPID+'').removeAttr('style');
        $('.reptsd').css('left','0px');
        $('.reptsd').css('top','20px');
        $('.reptsd').css('position','absolute');
        $('.reptsd').css('z-index','9993');
        $('.reptsd').css('width','96%');
        $('.reptsd').css('margin','0 2%');
        $('.reptsd').css('text-align','center');
        $('.reptsd').css('height',REPHT);
      var minusHeight1=myHeight-100;
      var REPCONHT=minusHeight1+"px";
      var REPCONID=$('.reptChildPopup').parent().attr('id');
           $('#'+REPCONID+'').css('height',REPCONHT);
 		   $('#dialog').css('z-index','9999');
 		   $('#dialog_overlay').css('z-index','9999');
 		   if(ie <= 9){
 			 $("div#"+reportId+" >div.viewRept_bottom").css('height', $("div#"+reportId+" >div.viewRept_bottom").height()-10+'px');
		   }
           var reptTableVarEx = $('#'+reportId+' > .viewRept_bottom > #reptTableOuter > #reptTable').dataTable({
       		    "scrollX": "100%",
       		 	"scrollY":""+$("div#"+reportId+">div.viewRept_bottom").height()-22+"px",
                "scrollCollapse": true,
                "paging": false,
                "searching": false,
                "destroy": true,
        		"info": false,
        		"ordering": false
       		});
			reptTableVarEx.fnAdjustColumnSizing(false);
 		    $('#dialog').css('z-index','9999');
 		    $('#dialog_overlay').css('z-index','9999');
			var tblWidthBigg  = ""; 
			var tblHeightBigg  = ""; 
			setTimeout(function () {
	  		var layerWidth=$('.viewRept_bottom').width();
	  		var layerHeight=$('.viewRept_bottom').height();
	  		var iColumnsL = reptTableVarEx.fnSettings().aoColumns.length; 
		 	if(iColumnsL >0){
		 		var TotalTblWidth=0;
		 		for(var k=1;k<=iColumnsL;k++){
					 var MaxTdTextVal = 0;
					 $('#reptTable tr > :nth-child('+k+')').each(function(){
						 var thisText =  $(this).text();
						 var thisFsize = $(this).css('font-size');
						 var thisFfamily = $(this).css('font-family');
						 var tdTextVal =  $.fn.textWidth(thisText, ""+thisFsize+" "+thisFfamily+"");
						 if (tdTextVal > MaxTdTextVal){
							 MaxTdTextVal = tdTextVal;
							 } 
					 });
					 TotalTblWidth = TotalTblWidth + MaxTdTextVal + 20; // For Extra space td content
				 }
			}
			layerWidth = layerWidth-20; // padding top,bottom 20px reduced
		 	if(ie <= 9){
	  			var expr = new RegExp('>[ \t\r\n\v\f]*<', 'g');
	        	var BodyContent = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').html();
	        		BodyContent = BodyContent.replace(expr, '><');
	        	  	$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').html(BodyContent);
			}
		 	if(TotalTblWidth < layerWidth){
			   	   $('#reptTable_wrapper').css('width',TotalTblWidth+ "px");
				   $('#reptTable_wrapper > .dataTables_scroll').css('width',$('#reptTable_wrapper').width()+2+ "px");
				   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width',TotalTblWidth + "px");
				   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('float','left');
				   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',TotalTblWidth + "px");
				   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',TotalTblWidth + "px");
				   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',TotalTblWidth + "px");
				   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width',$('#reptTable_wrapper').width() + "px");
				   $('#reptTable_wrapper').parent().css('width',$('#reptTable_wrapper > .dataTables_scroll').width()+ "px");
			 }else{
				 tblWidthBigg ="Y";
			 }
			 var tblBodyContentHeight = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').height();
			 var tblHeaderContentHeight = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
			 var curTblBodyHeight = (layerHeight - 22) - tblHeaderContentHeight;
			 if(curTblBodyHeight < tblBodyContentHeight){
				   tblHeightBigg = "Y";
			 }
			},200);
  			setTimeout(function () { 
	  			reptTableVarEx.fnAdjustColumnSizing();
  			},300);
  			setTimeout(function (){
	  		   if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
		  		   if(ie <= 9){
			  			 if($("div#Above1000rows").length>0){
			  				var fixedbodyheight;
						  	var MainDivHeight = $('.viewRept_bottom').height();
						  	var headerHeight = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
						  	fixedbodyheight = MainDivHeight - headerHeight -25;
					  		   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height',fixedbodyheight+"px");
					  		   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',fixedbodyheight+"px");
				  		 }
		  			   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead ').css('width','auto');
		  			   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > table ').css('width','auto');
		  			   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
		  			   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
			  		}
		  			var FinalWidthSet = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width();
	  				FinalWidthSet = FinalWidthSet+18;
	  				$('#reptTable_wrapper').css('width',FinalWidthSet + "px");
					$('#reptTable_wrapper > .dataTables_scroll').css('width',$('#reptTable_wrapper').width()+2+ "px");
					$('#reptTable_wrapper').parent().css('width',$('#reptTable_wrapper > .dataTables_scroll').width() + "px");
		  		}else{
		  			$('#reptTable_wrapper').parent().css('width',$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+ "px !important");
			  	}
	  		    reptTableVarEx.fnAdjustColumnSizing(); 
  			},600);
  			setTimeout(function (){ 
	  			reptTableVarEx.fnAdjustColumnSizing(false);
	  			if(tblWidthBigg != "Y"){
		  			if($('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+2 > $('#reptTable_wrapper > .dataTables_scroll').width()){
		  				   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
					   	   $('#reptTable_wrapper').css('width','auto');
						   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
						   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
						   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width','auto');
						   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
						   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width','auto');
						   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
				  	 }
			  	   }
		  		 if(tblHeightBigg != "Y"){
		  			$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height','auto');
				 }
				 if(tblHeightBigg == "Y"){
					var isChromium = window.chrome,
		  		    vendorName = window.navigator.vendor;
			  		if(isChromium !== null && isChromium !== undefined && vendorName === "Google Inc.") {
			  		   // is Google chrome 
			  		   var wid=$('.reptChildPopup  > .viewRept_bottom > #reptTableOuter').width()+8+"px";
			  			       $('.reptChildPopup  > .viewRept_bottom > #reptTableOuter').css('width',wid);
			  			       $('.reptChildPopup  > .viewRept_bottom > #reptTableOuter > #reptTable_wrapper > .dataTables_scroll').css('width',wid);
			  	  	} 
				  	if($("div#Above1000rows").length>0){
				  	   var MainDivHeight = $('.viewRept_bottom').height();
				  	   var headerHeight = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
					   var fixedbodyheight = MainDivHeight - headerHeight -25;
			  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height',fixedbodyheight+"px");
			  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',fixedbodyheight+"px");
			  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
			  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
			  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner table').css('width','auto');
			        }
			  	   }
				   if(tblHeightBigg == "Y" && tblWidthBigg == "Y"){
						reptTableVarEx.fnAdjustColumnSizing(false);
				   } 
  			}, 800);
}

function fnCatExecute(){
	if(editText =="true" || editText == true){
	   var custQuery=document.getElementById('txtCustomeQuery').value;
	   var loadcatalogueId=document.getElementById('loadcatalogueId').value;
	   var queryString="";
	   if(!stringHasValue(custQuery)){
		    $.msgBox({
		        type:"error",
		        title:"<message:message code='error' javaScriptEscape='true'/>",
		        content:"Invalid Query"
		     });
		}
	   if(stringHasValue(custQuery)){
		    var countRepFields=0;
		    var queryType="C";
		    
			queryString=queryString+'countRepFields='+countRepFields;
			queryString=queryString+'&queryType='+queryType;
			queryString=queryString+'&queryString='+custQuery;
			queryString=queryString+'&catalogueId='+loadcatalogueId;
			queryString=queryString+'&userId='+userId;
			if( (screen.availHeight || screen.height-30) <= window.innerHeight) {
				var myHeight=screen.availHeight-100;
			}else{
			    var myHeight=screen.availHeight-200;
			}

			var headerHeight=$('#adminheader').height();
			var minusHeight=myHeight-headerHeight;
			overlay();
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); ajx_req1 = $.ajax({
		        url: 'executecatalog.html',
		        data: {countRepFields:countRepFields,queryType:queryType,queryString:custQuery,catalogueId:loadcatalogueId,userId:userId,csrfPreventionSalt:saltToken},
		        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            cache: false,
		        beforeSend: function (){
		            showProgressBar();
	            },success: function (output){
		           var reportId=loadcatalogueId+userId;
		           if (output != "" && output != "0" && output.trim()!=""){
		        		 var el = document.createElement( 'div' );
		 	             el.innerHTML = output;
		 	             var topLength = $(el).find('.viewRept_top').length;
		 	             if(topLength=="0"){
		 	            	 if(document.getElementById(reportId)){
		 	            		 $('#partitle > #'+reportId+'').remove();
		 	            	 }
				          	  $('#partitle').append('<div class="reptChildPopup " id='+reportId+' style="display:none;">'+output+'</div>');
				              document.getElementById(reportId).style.display='block';
		 	             }else{
		 	            	 if(document.getElementById(reportId)){
		 	            		 $('#partitle > #'+reportId+'').remove();
		 	            	 }
				          	 $('#partitle').append('<div class="reptChildPopup " id='+reportId+' style="display:none;">'+output+'</div>');
				             winPrompt = new Ext.Window({
				            	   constrain:true,
				                   closeAction: 'hide',
				                   title: '',
				                   contentEl: reportId,
				                   resizable: false,
				                   cls :'reptsd',
				                   bodyStyle:'padding:10px;width:98.5%',
				                   height:minusHeight+"px",
				                   layout: 'fit',
				                   plain: true,
				                   modal: true,
				                   hideMode:"offsets",
				                   listeners:{
				                 	 hide:function(){
				                 		 var txtCustomeQuery=document.getElementById('txtCustomeQuery').value;
				                 		 if(stringHasValue(txtCustomeQuery)){
				                 			 document.getElementById('dialog1Pop').style.display='block';
				                 		 }
				                 		 winPrompt.destroy();}
				      		 		}
				              });
				              winPrompt.show(this);
				              document.getElementById(reportId).style.display='block';
				              dTable(reportId);
		 	             }
			     }else{
		       	 	  $.msgBox({
		       	        title:msgTitle,
		       	           content:msgNoRecords,
		       	           type:"error"
		       	       });
	      	  	 }
	         },complete: function (output){
	       	 	 setTimeout(function (){
	       	 		hideProgressBar();
	       	 	 }, 100);
	       	     $('.x-window-plain .x-window-body').css('border','none'); 
	       		 setTimeout(function (){ 
	       			hideProgressBar();
	     		 }, 1000);
	         }
	       });
	   }
	}else{
		   var custQuery=document.getElementById('txtCustomeQuery').value;
		   if(!stringHasValue(custQuery)){
			   validateQuery('ExecuteQuery');
			   custQuery =document.getElementById('queryString').value;
		   }
		   var loadcatalogueId=document.getElementById('loadcatalogueId').value;
		   var queryString="";
		   if(stringHasValue(custQuery)){
			   
			   var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
			   var countRepColType=dpHierarchy;
			   var colTypebasket = new Array();
			   for(var i=0;i< dpHierarchy;i++){
					var displayFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch > input[type=checkbox]').is(':checked');
					if(displayFlag==true){
						colTypebasket[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
					}
			   }
			   var  cleanArray = colTypebasket.filter(function () { return true });
			   colTypebasket =cleanArray;
			   	var queryType="C";
			   	
			   	var countRepFields=0;
				queryString=queryString+'&countRepFields=0';
				queryString=queryString+'&queryType=C';
				queryString=queryString+'&queryString='+escape(custQuery);
				queryString=queryString+'&catalogueId='+loadcatalogueId;
				queryString=queryString+'&userId='+userId;
				var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
				
				if( (screen.availHeight || screen.height-30) <= window.innerHeight) {
					var myHeight=screen.availHeight-100;
				}else{
				    var myHeight=screen.availHeight-200;
				}
				var headerHeight=$('#adminheader').height();
				var minusHeight=myHeight-headerHeight;
				overlay();

				
				if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); ajx_req1 = $.ajax({
			        url: 'executecatalog.html',
			        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			        data: {countRepColType:countRepColType,colTypebasket:colTypebasket,countRepFields:countRepFields,queryType:queryType,queryString:custQuery,catalogueId:loadcatalogueId,userId:userId,csrfPreventionSalt:saltToken},
		            cache: false,
			        beforeSend: function (){
			            showProgressBar();
		            },success: function (output){
			           var reportId=loadcatalogueId+userId;
			           if (output != "" && output != "0" && output.trim()!=""){
			        		 var el = document.createElement( 'div' );
			 	             el.innerHTML = output;
			 	             var topLength = $(el).find('.viewRept_top').length;
			 	             if(topLength=="0"){
			 	            	 if(document.getElementById(reportId)){
			 	            		 $('#partitle > #'+reportId+'').remove();
			 	            	 }
					          	  $('#partitle').append('<div class="reptChildPopup " id='+reportId+' style="display:none;">'+output+'</div>');
					              document.getElementById(reportId).style.display='block';
			 	             }else{
			 	            	 if(document.getElementById(reportId)){
			 	            		 $('#partitle > #'+reportId+'').remove();
			 	            	 }
					          	 $('#partitle').append('<div class="reptChildPopup " id='+reportId+' style="display:none;">'+output+'</div>');
					             winPrompt = new Ext.Window({
					            	   constrain:true,
					                   closeAction: 'hide',
					                   title: '',
					                   contentEl: reportId,
					                   resizable: false,
					                   cls :'reptsd',
					                   bodyStyle:'padding:10px;width:98.5%',
					                   height:minusHeight+"px",
					                   layout: 'fit',
					                   plain: true,
					                   modal: true,
					                   hideMode:"offsets",
					                   listeners:{
					                 	 hide:function(){
					                 		var txtCustomeQuery=document.getElementById('txtCustomeQuery').value;
					                 		 if(stringHasValue(txtCustomeQuery)){
					                 			 document.getElementById('dialog1Pop').style.display='block';
					                 		 }
					                 		 winPrompt.destroy();}
					      		 		}
					              });
					              winPrompt.show(this);
					              document.getElementById(reportId).style.display='block';
					              dTable(reportId);
			 	             }
				     }else{
			       	 	  $.msgBox({
			       	        title:msgTitle,
			       	           content:msgNoRecords,
			       	           type:"error"
			       	       });
		      	  	 }
		         },complete: function (output){
		       	 	 setTimeout(function (){
		       	 		hideProgressBar();
		       	 	 }, 100);
		       	     $('.x-window-plain .x-window-body').css('border','none'); 
		       		 setTimeout(function (){ 
		       			hideProgressBar();
		     		 }, 1000);
		         }
		       });
		   }
	}	
	return false;	
	//validateQuery('ExecuteQuery');
}

function fnSaveReport(currentAction){
	 var reportName=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportName').val();
     var reportDescription=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportDescription').val();
     var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
     if(document.getElementById('promptErrorCode')){
    	 var promptErrorCode=document.getElementById('promptErrorCode').value;
     }
  	 if(editText =="true" || editText == true){
	   var custQuery=document.getElementById('txtCustomeQuery').value;
	   var loadcatalogueId=document.getElementById('loadcatalogueId').value;
	   var queryString="";
	   var action ="catalogSaveReport.html";
	   var reportId="";
	   
	   if(loadPop=="true" || loadPop==true){
		  if(document.getElementById('editrepId')){
			  var repID = document.getElementById('editrepId').value;
 				/* if(stringHasValue(repID)){
						   var datrepID= $("input[id*='popnumberOfRepFields']").attr('id');
						   var dt=datrepID.split("popnumberOfRepFields");
						   repID = dt[1];
					  } */
			  reportId=repID;
			  var reportDescription=document.getElementById('editRepDesc'+repID+'').value;
			  var queryType=document.getElementById('editRepQuery'+repID+'').value;
			  var reportName=document.getElementById('editRepId'+repID+'').value;
			  var editQueryType=document.getElementById('editQueryType'+repID+'').value;
			  queryString=queryString+'&reportId='+repID;
			  queryString=queryString+'&reportName='+reportName;
			  queryString=queryString+'&reportDescription='+reportDescription;
			  action ="catalogSave.html";
		  }
		}
	   if(!stringHasValue(custQuery)){
			 $.msgBox({
				 type:"error",
			     title:"<message:message code='error' javaScriptEscape='true'/>",
			     content:"Invalid Query"
          	});
		 }
	   if(stringHasValue(custQuery)){
			queryString=queryString+'txtRecodCount=0';
			queryString=queryString+'&queryType=C';
			queryString=queryString+'&queryString='+escape(custQuery);
			queryString=queryString+'&catalogueId='+loadcatalogueId;
			queryString=queryString+'&userId='+userId;
			if(document.getElementById('promptErrorCode')){
				if((editText =="true" || editText == true) && (stringHasValue(promptErrorCode) && stringHasValue(reportName) && stringHasValue(reportDescription))){
					queryString=queryString+'&reportId='+reportName;
					queryString=queryString+'&reportName='+reportName;
					queryString=queryString+'&reportDescription='+reportDescription;
					reportId=reportName;
					action ="catalogSave.html";
				}
			}
			if(catCopy=="true" || catCopy==true){
				reportName="";
				action ="catalogSaveReport.html";
			}
			var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
	        var txtRecodCount=$('#gridtableID1 > tbody > tr').length;
			var queryType="C";
		    var tmpAlias =new Array();
			var tmpCatalogId =new Array();
			var tmpColDisplayType =new Array();
			var tmpColName =new Array();
			var tmpColType =new Array();
			var tmpJoinCondition =new Array();
			var tmpConditionOperator =new Array();
			var tmpOperator =new Array();
			var tmpValue1 =new Array();
			var tmpValue2 =new Array();
			var tmpDisplayFlag =new Array();
			var tmpFormatType =new Array();
			var tmpGroupBy =new Array();
			var tmpTableId =new Array();
			var tmpSortType =new Array();
			
			for(var i=0;i< dpHierarchy;i++){
				tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
				tmpCatalogId[i]=document.getElementById('catalogueId').value;
				tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
				tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
				tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
				tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
				tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
				tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
				tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val();
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownlist'+i+'').length=="1"){
					tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownlist'+i+'').val();
				}	
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownSecond'+i+'').length=="1"){
					tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownSecond'+i+'').val();
				}
				tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
				tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
				tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
				tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
				tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
				tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
					tmpOperator[i]="";
				}else{
					tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
				}
			}
			if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); ajx_req1 = $.ajax({
		        url: action,
		        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		        data: {reportId:reportId,reportDescription:reportDescription,reportName:reportName,txtRecodCount:txtRecodCount,queryString:custQuery,userId:userId,catalogueId:loadcatalogueId,queryType:queryType,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId,csrfPreventionSalt:saltToken},
	            cache: false,
		        beforeSend: function (){
		            showProgressBar();
	            },success: function (output){
		           if (output != "" && output != "0" && output.trim()!=""){
		        	   if((editText =="true" || editText == true) && (stringHasValue(promptErrorCode) && stringHasValue(reportName) && stringHasValue(reportDescription))){
		        		   var el = document.createElement( 'div' );
			 	             el.innerHTML = output;
			 	             var result = $(el).find('#result').val();
			 	             var errorCode = $(el).find('#errorCode').val();
		 	            	 	 editSaveResult=result;
		 	            	     editSaveErrorCode=errorCode;
		 	            	     document.getElementById('promptErrorCode').value=errorCode;
		        		      if(errorCode=="1"){
			 	            	$.msgBox({
			 					    title:"<message:message code='success' javaScriptEscape='true'/>",
			 					    content:result,
			 					    afterClose: function() { 
			 					    	document.getElementById('dialog1Pop1').style.display='none';
			 					    	$('#dialog1 > #commonOverlay').remove();
			 					    	$('#dialog1 > #commonOverlay').remove();
			 					    }
			 	            	});
			 	              }else{
			 	            	 $.msgBox({
			 						title:msgTitle,
			 					    content:result,
			 					    type:"error"
			 					});
			 	              }
						}else{
							var el = document.createElement( 'div' );
				 	            el.innerHTML = output;
							 var result = $(el).find('#result').val();
			 	             var errorCode = $(el).find('#errorCode').val();
			 	             var resultLength = $(el).find('#promptErrorCode').length;
		 	            	 	 editSaveResult=result;
		 	            	     editSaveErrorCode=errorCode;
		        		      if(errorCode=="1"){
			 	            	$.msgBox({
			 					    title:"<message:message code='success' javaScriptEscape='true'/>",
			 					    content:result,
			 					    afterClose: function() { 
			 					    	document.getElementById('dialog1Pop1').style.display='none';
			 					    	$('#dialog1 > #commonOverlay').remove();
			 					    	$('#dialog1 > #commonOverlay').remove();
			 					    }
			 	            	});
			 	              }else{
			 	            	if(stringHasValue(result)){
				 	            	 $.msgBox({
				 						title:msgTitle,
				 					    content:result,
				 					    type:"error"
				 					});
			 	            	}
			 	              }
				 	       if(resultLength == "0"){
				        	  $('#dialog1Pop1').html(output);
				 	       }else{
				 	    	  $('#dialog1').append('<div id="commonOverlay"></div>');
				        	  document.getElementById('dialog1Pop1').style.display='block';
				        	  $('#dialog1Pop1').html(output);				 	    	   
				 	       }
						}
			       }
	         },complete: function (output){
	       	 	 setTimeout(function (){
	       	 		hideProgressBar();
	       	 	 }, 100);
	       	     $('.x-window-plain .x-window-body').css('border','none'); 
	       		 setTimeout(function (){ 
	       			hideProgressBar();
	     		 }, 1000);
	       		catCopy=false;
	         }
	       });
	   }
	}else{
		if(validateQuery("saveReport")){
			  var custQuery=document.getElementById('queryString').value;
			  var loadcatalogueId=document.getElementById('loadcatalogueId').value;
			  var reportName=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportName').val();
			  var reportDescription=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportDescription').val();
			  var reportId="";
			  var queryType="D";
			  var action ="catalogSaveReport.html";
			  if((loadPop=="true" || loadPop==true) && (catCopy=="false" || catCopy==false)){
				  custQuery=custQuery;
				  if(document.getElementById('editrepId')){
					  var repID = document.getElementById('editrepId').value;
 					/* if(stringHasValue(repID)){
						   var datrepID= $("input[id*='popnumberOfRepFields']").attr('id');
						   var dt=datrepID.split("popnumberOfRepFields");
						   repID = dt[1];
					  } */
					  reportId=repID;
					  var reportDescription=document.getElementById('editRepDesc'+repID+'').value;
					  var queryType=document.getElementById('editRepQuery'+repID+'').value;
					  var reportName=document.getElementById('editRepId'+repID+'').value;
					  var editQueryType=document.getElementById('editQueryType'+repID+'').value;
					  action ="catalogSave.html";
				  }
			  }
			  if(stringHasValue(custQuery)){
					if(document.getElementById('promptErrorCode')){
						if((editText =="false" || editText == false) && (stringHasValue(promptErrorCode) && stringHasValue(reportName) && stringHasValue(reportDescription))){
							var reportName=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportName').val();
							reportId=reportName;
							var reportDescription=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportDescription').attr('data-value');
							action ="catalogSave.html";
						}
					}else if(loadPop=="true" || loadPop==true){
						action ="catalogSave.html";
					}
					if(catCopy=="true" || catCopy==true){
						reportName="";
						action ="catalogSaveReport.html";
					}
					var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
			        var txtRecodCount=$('#gridtableID1 > tbody > tr').length;
					var queryType="D";
				    var tmpAlias =new Array();
					var tmpCatalogId =new Array();
					var tmpColDisplayType =new Array();
					var tmpColName =new Array();
					var tmpColType =new Array();
					var tmpJoinCondition =new Array();
					var tmpConditionOperator =new Array();
					var tmpOperator =new Array();
					var tmpValue1 =new Array();
					var tmpValue2 =new Array();
					var tmpDisplayFlag =new Array();
					var tmpFormatType =new Array();
					var tmpGroupBy =new Array();
					var tmpTableId =new Array();
					var tmpSortType =new Array();
					
					for(var i=0;i< dpHierarchy;i++){
						tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
						tmpCatalogId[i]=document.getElementById('catalogueId').value;
						tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
						tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
						tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
						tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
						tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
						tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
						tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val();
						if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownlist'+i+'').length=="1"){
							tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownlist'+i+'').val();
						}	
						if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownSecond'+i+'').length=="1"){
							tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownSecond'+i+'').val();
						}
						tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
						tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
						tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
						tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
						tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
						tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
						if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
							tmpOperator[i]="";
						}else{
							tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
						}
					}
					 if(ajx_req1){
						  	ajx_req1.abort();
					   	}
					    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
				        url: action,
				        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				        data: {reportId:reportId,reportDescription:reportDescription,reportName:reportName,txtRecodCount:txtRecodCount,queryString:custQuery,userId:userId,catalogueId:loadcatalogueId,queryType:queryType,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId,csrfPreventionSalt:saltToken},
			            cache: false,
				        beforeSend: function (){
				            showProgressBar();
			            },success: function (output){
				           if (output != "" && output != "0" && output.trim()!=""){
				        	   if((editText =="false" || editText == false) && (stringHasValue(promptErrorCode) && stringHasValue(reportName) && stringHasValue(reportDescription))){
				        		   var el = document.createElement( 'div' );
					 	             el.innerHTML = output;
					 	             var result = $(el).find('#result').val();
					 	             var errorCode = $(el).find('#errorCode').val();
				 	            	 	 editSaveResult=result;
				 	            	     editSaveErrorCode=errorCode;
				 	            	     document.getElementById('promptErrorCode').value=errorCode;
				        		     if(errorCode=="1"){
					 	            	$.msgBox({
					 					    title:"<message:message code='success' javaScriptEscape='true'/>",
					 					    content:result,
					 					    afterClose: function() { 
					 					    	document.getElementById('dialog1Pop1').style.display='none';
					 					    	$('#dialog1 > #commonOverlay').remove();
					 					    	$('#dialog1 > #commonOverlay').remove();
					 					    }
					 	            	});
					 	             }else{
					 	            	 $.msgBox({
					 						title:msgTitle,
					 					    content:result,
					 					    type:"error"
					 					});
					 	             }
								}else{
					        		 var el = document.createElement( 'div' );
					 	             el.innerHTML = output;
					 	             var resultLength = $(el).find('#result').length;
					 	             var result = $(el).find('#result').val();
					 	             var errorCode = $(el).find('#errorCode').val();
				 	            	 	 editSaveResult=result;
				 	            	     editSaveErrorCode=errorCode;
				 	            	 if(resultLength != "0"){    
					        		     if(errorCode=="1"){
						 	            	$.msgBox({
						 					    title:"<message:message code='success' javaScriptEscape='true'/>",
						 					    content:result,
						 					    afterClose: function() { 
						 					    	document.getElementById('dialog1Pop1').style.display='none';
						 					    	$('#dialog1 > #commonOverlay').remove();
						 					    	$('#dialog1 > #commonOverlay').remove();
						 					    }
						 	            	});
						 	             }else{
						 	            	 $.msgBox({
						 						title:msgTitle,
						 					    content:result,
						 					    type:"error"
						 					});
						 	             }
				 	            	 }else{
				 	            		 /*if(errorCode=="1"){
							 	            	$.msgBox({
							 					    title:"<message:message code='success' javaScriptEscape='true'/>",
							 					    content:result,
							 					    afterClose: function() { 
							 					    	document.getElementById('dialog1Pop1').style.display='none';
							 					    	$('#dialog1 > #commonOverlay').remove();
							 					    	$('#dialog1 > #commonOverlay').remove();
							 					    }
							 	            	});
							 	             }else{
							 	            	 $.msgBox({
							 						title:msgTitle,
							 					    content:result,
							 					    type:"error"
							 					});
							 	             }*/
				 	            		$('#dialog1').append('<div id="commonOverlay"></div>');
						        		document.getElementById('dialog1Pop1').style.display='block';
						        		$('#dialog1Pop1').html(output);
									}
				 	             }
					       }
			         },complete: function (output){
			       	 	 setTimeout(function (){
			       	 		hideProgressBar();
			       	 	 }, 100);
			       	     $('.x-window-plain .x-window-body').css('border','none'); 
			       		 setTimeout(function (){ 
			       			hideProgressBar();
			     		 }, 1000);
			       		 catCopy=false;
			         }
			       });
			   }
			return false;
		}
	}
}
function catalogPromptDisplayClose(){
	document.getElementById('reportName').value=""; 
	document.getElementById('reportDescription').value="";
	document.getElementById('dialog1Pop1').style.display='none';
	var txtCustomeQuery=document.getElementById('txtCustomeQuery').value;
	 if(stringHasValue(txtCustomeQuery)){
		 document.getElementById('dialog1Pop').style.display='block';
	 }
	$('#dialog1 > #commonOverlay').remove();
	return false;
}

function fnPopSaveReport(){

	if(editText =="true" || editText == true){
	   var custQuery=document.getElementById('txtCustomeQuery').value;
	   var loadcatalogueId=document.getElementById('loadcatalogueId').value;
	   var reportName=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportName').val();
	   var reportDescription=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportDescription').val();
	   var promptErrorCode=document.getElementById('promptErrorCode').value;
	   var reportId="";
	   var queryString="";
	   if(stringHasValue(custQuery)){
			queryString=queryString+'txtRecodCount=0';
			queryString=queryString+'&queryType=C';
			queryString=queryString+'&queryString='+custQuery;
			queryString=queryString+'&catalogueId='+loadcatalogueId;
			queryString=queryString+'&userId='+userId;
			queryString=queryString+'&reportName='+reportName;
			queryString=queryString+'&reportDescription='+reportDescription;
			if((editText =="true" || editText == true) && (stringHasValue(promptErrorCode) && stringHasValue(reportName) && stringHasValue(reportDescription))){
				queryString=queryString+'&reportId='+reportName;
				reportId=reportName;
			}
			
			var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
			var txtRecodCount=$('#gridtableID1 > tbody > tr').length;
			var queryType="C";
		    var tmpAlias =new Array();
			var tmpCatalogId =new Array();
			var tmpColDisplayType =new Array();
			var tmpColName =new Array();
			var tmpColType =new Array();
			var tmpJoinCondition =new Array();
			var tmpConditionOperator =new Array();
			var tmpOperator =new Array();
			var tmpValue1 =new Array();
			var tmpValue2 =new Array();
			var tmpDisplayFlag =new Array();
			var tmpFormatType =new Array();
			var tmpGroupBy =new Array();
			var tmpTableId =new Array();
			var tmpSortType =new Array();
			
			for(var i=0;i< dpHierarchy;i++){
				tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
				tmpCatalogId[i]=document.getElementById('catalogueId').value;
				tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
				tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
				tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
				tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
				tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
				tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
				tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val();
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownlist'+i+'').length=="1"){
					tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownlist'+i+'').val();
				}	
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownSecond'+i+'').length=="1"){
					tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownSecond'+i+'').val();
				}	
				tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
				tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
				tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
				tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
				tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
				tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
					tmpOperator[i]="";
				}else{
					tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
				}
			}
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); ajx_req1 = $.ajax({
		        url: 'catalogSave.html',
		        data: {reportId:reportId,reportDescription:reportDescription,reportName:reportName,txtRecodCount:dpHierarchy,queryString:custQuery,userId:userId,catalogueId:loadcatalogueId,queryType:queryType,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId,csrfPreventionSalt:saltToken},
		        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            cache: false,
		        beforeSend: function (){
		            showProgressBar();
	            },success: function (output){
	        		$('#dialog1').append('<div id="commonOverlay"></div>');
	        		 var el = document.createElement( 'div' );
	 	             el.innerHTML = output;
	 	             var result = $(el).find('#result').val();
	 	             var errorCode = $(el).find('#errorCode').val();
 	            	 	 editSaveResult=result;
 	            	     editSaveErrorCode=errorCode;
 	            	     document.getElementById('promptErrorCode').value=errorCode;
	 	             if(errorCode=="1"){
	 	            	$.msgBox({
	 					    title:"<message:message code='success' javaScriptEscape='true'/>",
	 					    content:result,
	 					    afterClose: function() { 
	 					    	document.getElementById('dialog1Pop1').style.display='none';
	 					    	$('#dialog1 > #commonOverlay').remove();
	 					    	$('#dialog1 > #commonOverlay').remove();
	 					    }
	 	            	});
	 	              }else{
	 	            	 $.msgBox({
	 						title:msgTitle,
	 					    content:result,
	 					    type:"error"
	 					});
	 	              }
	         },complete: function (output){
	       	 	 setTimeout(function (){
	       	 		hideProgressBar();
	       	 	 }, 100);
	       	     $('.x-window-plain .x-window-body').css('border','none'); 
	       		 setTimeout(function (){ 
	       			hideProgressBar();
	     		 }, 1000);
	         }
	       });
	   }
	}else{
	   var custQuery=document.getElementById('queryString').value;
	   var loadcatalogueId=document.getElementById('loadcatalogueId').value;
	   var reportName=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportName').val();
	   var reportDescription=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportDescription').val();
	   var promptErrorCode=document.getElementById('promptErrorCode').value;
	   var reportId="";
	   var queryString="";
	   if(stringHasValue(custQuery)){
			queryString=queryString+'txtRecodCount=0';
			queryString=queryString+'&queryType=D';
			queryString=queryString+'&queryString='+custQuery;
			queryString=queryString+'&catalogueId='+loadcatalogueId;
			queryString=queryString+'&userId='+userId;
			queryString=queryString+'&reportName='+reportName;
			queryString=queryString+'&reportDescription='+reportDescription;
			if((editText =="true" || editText == true) && (stringHasValue(promptErrorCode) && stringHasValue(reportName) && stringHasValue(reportDescription))){
				queryString=queryString+'&reportId='+reportName;
				reportId=reportName;
			}
		
				var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
				var queryType="D";
			    var tmpAlias =new Array();
				var tmpCatalogId =new Array();
				var tmpColDisplayType =new Array();
				var tmpColName =new Array();
				var tmpColType =new Array();
				var tmpJoinCondition =new Array();
				var tmpConditionOperator =new Array();
				var tmpOperator =new Array();
				var tmpValue1 =new Array();
				var tmpValue2 =new Array();
				var tmpDisplayFlag =new Array();
				var tmpFormatType =new Array();
				var tmpGroupBy =new Array();
				var tmpTableId =new Array();
				var tmpSortType =new Array();
				
				for(var i=0;i< dpHierarchy;i++){
					tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
					tmpCatalogId[i]=document.getElementById('catalogueId').value;
					tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
					tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
					tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
					tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
					tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
					tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
					tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val();
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownlist'+i+'').length=="1"){
						tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownlist'+i+'').val();
					}	
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownSecond'+i+'').length=="1"){
						tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#vcDropDownSecond'+i+'').val();
					}	
					tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
					tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
					tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
					tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
					tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
					tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
						tmpOperator[i]="";
					}else{
						tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
					}
				}
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); ajx_req1 = $.ajax({
		        url: 'catalogSave.html',
		        data: {reportId:reportId,reportDescription:reportDescription,reportName:reportName,txtRecodCount:dpHierarchy,queryString:custQuery,userId:userId,catalogueId:loadcatalogueId,queryType:queryType,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId,csrfPreventionSalt:saltToken},
		        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            cache: false,
		        beforeSend: function (){
		            showProgressBar();
	            },success: function (output){
	        		$('#dialog1').append('<div id="commonOverlay"></div>');
	        		 var el = document.createElement( 'div' );
	 	             el.innerHTML = output;
	 	             var result = $(el).find('#result').val();
	 	             var errorCode = $(el).find('#errorCode').val();
 	            	 	 editSaveResult=result;
 	            	     editSaveErrorCode=errorCode;
 	            	     document.getElementById('promptErrorCode').value=errorCode;
	 	             if(errorCode=="1"){
	 	            	$.msgBox({
	 					    title:"<message:message code='success' javaScriptEscape='true'/>",
	 					    content:result,
	 					    afterClose: function() { 
	 					    	document.getElementById('dialog1Pop1').style.display='none';
	 					    	$('#dialog1 > #commonOverlay').remove();
	 					    	$('#dialog1 > #commonOverlay').remove();
	 					        $('#navcontainer ul  li#imgCatCopy a').removeAttr('disabled');
	 					        $('#navcontainer ul  li#imgCatCopy a').css('color', '#FFF');
	 					        $('#navcontainer ul  li#imgCatCopy a').css('opacity', '');
	 						    $('#navcontainer ul  li#imgCatCopy a').attr('onClick', 'fnCatCopy()'); 
	 					    }
	 	            	});
	 	              }else{
	 	            	 $.msgBox({
	 						title:msgTitle,
	 					    content:result,
	 					    type:"error"
	 					});
	 	              }
	         },complete: function (output){
	             var reportDescription=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportDescription').val();
	        	 $('#dialog1Pop1 table > tbody > tr > td').find('input#reportDescription').attr('data-value',reportDescription);
	       	 	 setTimeout(function (){
	       	 		hideProgressBar();
	       	 	 }, 100);
	       	     $('.x-window-plain .x-window-body').css('border','none'); 
	       		 setTimeout(function (){ 
	       			hideProgressBar();
	     		 }, 1000);
	         }
	       });
	   }
		
	}
	return false;
}
//Vc magnifier Query 
var selectedTable;
function fnVcMagQuery(val, trID, magArg) {
	var query = $('#gridtableID1 > tbody > tr.' + trID + ' > td').attr(
			'data-magqueryid');
	/* var headerOne = $('#gridtableID1 > tbody > tr.' + trID + ' > td').attr(
			'data-magusecolumn');
	var headertwo = $('#gridtableID1 > tbody > tr.' + trID + ' > td').attr(
			'data-magdisplaycolumn');
	var hashScript = $(
			'#gridtableID1 > tbody > tr.' + trID
					+ ' > td > #criteria1HiddenScript').val();
 */
	var criteria = $('#gridtableID1 > tbody > tr.' + trID + ' > td > #criteria').val();
	var SelectionType = $('#gridtableID1 > tbody > tr.' + trID + ' > td').attr('data-magselectiontype');

	if(criteria == "in" || criteria == "not in"){
		SelectionType="MULTIPLE";
	}else{
		SelectionType="SINGLE";
	}
	var strSeverityMag = "";
	var header1 = "ID";
	var header2 = "";
	var header3 = "Description";
	var numberOfCol = "2";
	var des = "Description";
	var useColumnVal = "";

	var useColumnVal = $(
			'#gridtableID1 > tbody > tr.' + trID + ' > td >#criteria1')
			.val();

	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString = queryString + 'useColumnDetials=' + useColumnVal;

	queryString = queryString + '&header1=' + header1;
	if (stringHasValue(header2)) {
		queryString = queryString + '&header2=' + header2;
	}
	queryString = queryString + '&header3=' + header3;
	if (parseInt(numberOfCol) > 0) {
		queryString = queryString + '&numberOfCols=' + numberOfCol;
	}
	queryString = queryString + '&columnSix=' + SelectionType;
	if (des != '')
		queryString = queryString + '&description=' + des;

	queryString = queryString + '&txtMagArg=' + magArg;
	/* queryString = queryString + '&hashScrpt=' + hashScript;
	queryString = queryString + '&hashIndex=' + trID; */
	queryString = queryString + '&query=' + query;
	queryString = queryString + '&csrfPreventionSalt=' + saltToken;
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); ajx_req1 = $.ajax({
				url : 'queryPopupVcMagnifier.html',
				type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				data : queryString,
				beforeSend : function() {
					document.getElementById('lightcontentvalidreview').style.display = 'none';
					document.getElementById('fadecontentvalidreview').style.display = 'none';
					showProgressBar();
				},
				complete : function() {
					hideProgressBar();
					document.getElementById('lightcontentvalidreview').style.display = 'block';
					document.getElementById('fadecontentvalidreview').style.display = 'block';
					if (document.getElementById('trID')) {
						document.getElementById('trID').value = trID;
					}
					var w = $('#center').parent().width();
					var aw = (w - 845) / 2;
					if ($('#hTxtHashArrayCount').length)
						$('#lightcontentvalidreview').css('width', '40%');
					else
						$('#lightcontentvalidreview').css('width', '90%');

					$('#lightcontentvalidreview').css('max-width', '90%');

					$('#lightcontentvalidreview').css('margin', '0 auto');
					$('#lightcontentvalidreview').css('left', '');
					$('#lightcontentvalidreview').css('right', '');
					$('#lightcontentvalidreview').css('border',
							'3px solid #34549A');
					$('.slidingDiv1').css('width', '100%');

					var width = $('.slidingDiv1').width();
					var w1 = (width / 2) - 10;
					var w2 = 30;

					$('.slidingDiv1 #Column:nth-child(1)').css('width',
							(w1 - 10) + 'px');
					$('.slidingDiv1 #Column:nth-child(2)').css('width',
							w2 + 'px');
					$('.slidingDiv1 #Column:nth-child(3)').css('width',
							(w1 - 10) + 'px');

					$('.slidingDiv1 > #Column > .display1').dataTable({
						"scrollY" : "450px",
						"scrollCollapse" : true,
						"paging" : false,
						"searching" : false,
						"info" : false,
						"ordering" : false,
						"destroy" : false,
						"bAutoWidth" : false,
						"columns" : [ {
							width : "25%"
						}, {
							width : "75%"
						} ]
					});
					selectedTable = $(
							'.slidingDiv1 > #Column:last > .display1')
							.dataTable({
								"scrollY" : "450px",
								"scrollCollapse" : true,
								"paging" : false,
								"searching" : false,
								"info" : false,
								"ordering" : false,
								"destroy" : false,
								"bAutoWidth" : false,
								"columns" : [ {
									width : "25%"
								}, {
									width : "75%"
								} ]
							});
					
					if ($('.dataTables_scrollBody').length > 0) {
						$('.slidingDiv1 > #Column:nth-child(1) > #gridtableIDMag_wrapper .dataTables_scroll .dataTables_scrollBody')
								.css('height', "450px");
						$('.slidingDiv1 > #Column:nth-child(1) > #gridtableIDMag_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('ma-height', "450px");
						
						$('.slidingDiv1 > #Column:nth-child(3) > #gridtableIDMag_wrapper .dataTables_scroll .dataTables_scrollBody')
								.css('height', "450px");
						$('.slidingDiv1 > #Column:nth-child(3) > #gridtableIDMag_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('max-height', "450px");
						
						$('.slidingDiv1 > #Column:nth-child(1) > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('height', "450px");
						$('.slidingDiv1 > #Column:nth-child(1) > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('max-height', "450px");
						
						$('.slidingDiv1 > #Column:nth-child(3) > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('height', "450px");
						$('.slidingDiv1 > #Column:nth-child(3) > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('max-height', "450px");
					}

					if (document.getElementById('txtCurrMag').value == "First") {
						$("#gridtableIDMag tr")
								.each(
										function(i) {
											var useColum = $(
													'#dynamic' + i + '')
													.find('td:eq(0)')
													.text();
											var displayColumn = $(
													'#dynamic' + i + '')
													.find('td:eq(1)')
													.text();
											var magIdValue = $(
													'#gridtableID1 > tbody > tr.'
															+ trID
															+ ' > td >#criteria1')
													.val();
											magIdValue = magIdValue
													.split(",");
											$
													.each(
															magIdValue,
															function(i) {
																if (magIdValue[i] == useColum) {
																	var Count = 0;
																	if (useColum != "") {
																		$(
																				'#test')
																				.append(
																						"<tr data-name='' id='remove"+Count+"'><td id='t' style='color:#000;' class='balchk3'>"
																								+ useColum
																								+ "</td><td id='t'><a id='aID' style='cursor:default !important;' title='"
																								+ displayColumn
																								+ "' href='#'>"
																								+ displayColumn
																								+ "</a></td></tr>");
																		Count++;
																	}
																}
															});
										});
						if ($('#txtColumnSix').val() == "SINGLE")
							$('.slidingDiv1 > #Column:last label').css(
									'visibility', 'hidden');
					}

					if (document.getElementById('txtCurrMag').value == "Second") {
						$("#gridtableIDMag tr")
								.each(
										function(i) {
											var useColum = $(
													'#dynamic' + i + '')
													.find('td:eq(0)')
													.text();
											var displayColumn = $(
													'#dynamic' + i + '')
													.find('td:eq(1)')
													.text();
											var magIdValue = $(
													'#gridtableID1 > tbody > tr.'
															+ trID
															+ ' > td >#criteria2')
													.val();
											magIdValue = magIdValue
													.split(",");
											$
													.each(
															magIdValue,
															function(i) {
																if (magIdValue[i] == useColum) {
																	var Count = 0;
																	if (useColum != "") {
																		$(
																				'#test')
																				.append(
																						"<tr data-name='' id='remove"+Count+"'><td id='t' style='color:#000;' class='balchk3'>"
																								+ useColum
																								+ "</td><td id='t'><a id='aID' style='cursor:default !important;' title='"
																								+ displayColumn
																								+ "' href='#'>"
																								+ displayColumn
																								+ "</a></td></tr>");
																		Count++;
																	}
																}
															});
										});
						if ($('#txtColumnSix').val() == "SINGLE")
							$('.slidingDiv1 > #Column:last label').css(
									'visibility', 'hidden');
					}

					$('tbody#test > tr').each(
							function(i) {
								$(this)
										.attr(
												'onClick',
												"fnRemoveSelect('remove"
														+ i + "')");
							});
					$("tbody#confirmtest > tr:odd").attr("class", "vcRow1");
					$("tbody#confirmtest > tr:even")
							.attr("class", "vcRow2");

					$(
							'.slidingDiv1 > #Column:last  .dataTables_scroll .dataTables_scrollBody')
							.css('background', 'transparent');

					$("tbody#test > tr:odd").attr("class", "vcRow1");
					$("tbody#test > tr:even").attr("class", "vcRow2");
					$('body')
							.append(
									'<div id="commonOverlay" style="z-index:22 !important;"></div>');
					$('#txtMagnifierQuery').val(query);

				},
				success : function(output) {
					if (output != "" && output != "0") {
						var el = document.createElement('div');
						el.innerHTML = output;
						/* Based on action Severity Flag output response is placed inside the div */
						$('#lightcontentvalidreview').html(output);
					} else {
						/*if output response id failure or output response is empty */
						$('#lightcontentvalidreview')
								.html(
										'<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
					}
				}
			});
}
function fnVcDropDownQuery(val, trID, magArg, loadval1,loadval2) {

	var query = $('#gridtableID1 > tbody > tr.' + trID + ' > td').attr(
			'data-magqueryid');
	var headerOne = $('#gridtableID1 > tbody > tr.' + trID + ' > td').attr(
			'data-magusecolumn');
	var headertwo = $('#gridtableID1 > tbody > tr.' + trID + ' > td').attr(
			'data-magdisplaycolumn');
	var hashScript = $(
			'#gridtableID1 > tbody > tr.' + trID
					+ ' > td > #criteria1HiddenScript').val();
	var header1 = headerOne;
	var header2 = "";
	var header3 = headertwo;
	var numberOfCol = "2";
	var des = headertwo;
	var strSeverity = "";

	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString = queryString + '&header1=' + header1;
	if (stringHasValue(header2)) {
		queryString = queryString + '&header2=' + header2;
	}
	queryString = queryString + '&header3=' + header3;
	if (parseInt(numberOfCol) > 0) {
		queryString = queryString + '&numberOfCols=' + numberOfCol;
	}
	if (des != '')
		queryString = queryString + '&description=' + des;

	queryString = queryString + '&txtMagArg=' + magArg;
	queryString = queryString + '&hashDropScript=' + hashScript;
	queryString = queryString + '&columnEight=' + trID;
	queryString = queryString + '&query=' + query;
	queryString = queryString + '&csrfPreventionSalt=' + saltToken;

	/* if (ajx_req1) {
		ajx_req1.abort();
	} */
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); ajx_req1 = $.ajax({
				url : 'queryPopupDropDownVcMagnifier.html',
				type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				data : queryString,
				beforeSend : function() {
				},
				complete : function() {

					/*Styling properties  of the output  in Corresponding div Id*/
					var w = $('#center').parent().width();
					var aw = (w - 845) / 2;

					if ($('#hTxtHashArrayCount').length)
						$('#lightcontentvalidreview').css('width', '40%');
					else
						$('#lightcontentvalidreview').css('width', '90%');

					$('#lightcontentvalidreview').css('max-width', '90%');

					$('#lightcontentvalidreview').css('margin', '0 auto');
					$('#lightcontentvalidreview').css('left', '');
					$('#lightcontentvalidreview').css('right', '');
					$('#lightcontentvalidreview').css('border',
							'3px solid #34549A');
					$('.slidingDiv1').css('width', '100%');

					var width = $('.slidingDiv1').width();
					var w1 = (width / 2) - 10;
					var w2 = 30;


					 if(stringHasValue(loadval1)){
							$('#gridtableID1 > tbody > tr.' + trID	+ ' > td > #vcDropDownlist' + trID+'').val(loadval1);
							$('#gridtableID1 > tbody > tr.' + trID	+ ' > td > #vcDropDownlist' + trID+'').trigger("liszt:updated");
							//$('#gridtableID1 > tbody > tr.' + trID	+ ' > td > #vcDropDownlist' + trID+'').attr('disabled','disabled');
							$('#gridtableID1 > tbody > tr.' + trID	+ ' > img#vcMagnifier').attr('onClick','fnVcMagQuery(this,'+trID+','+First+')');
					 }
					 if(stringHasValue(loadval2)){
							$('#gridtableID1 > tbody > tr.' + trID	+ ' > td > #vcDropDownSecond' + trID+'').val(loadval2);
							$('#gridtableID1 > tbody > tr.' + trID	+ ' > td > #vcDropDownSecond' + trID+'').trigger("liszt:updated");
							//$('#gridtableID1 > tbody > tr.' + trID	+ ' > td > #vcDropDownSecond' + trID+'').attr('disabled','disabled');
							$('#gridtableID1 > tbody > tr.' + trID	+ ' > img#vcMagnifier1').attr('onClick','fnVcMagQuery(this,'+trID+','+Second+')');
					 }
					/* to enable the jQuery chosen dropdown in Criteria1 textField and Criteria2Field */
					var config = {
						'.chosen-select' : {},
						'.chosen-select-deselect' : {
							allow_single_deselect : true
						},
						'.chosen-select-no-single' : {
							disable_search_threshold : 10
						},
						'.chosen-select-no-results' : {
							no_results_text : 'Oops, nothing found!'
						},
						'.chosen-select-width' : {
							width : "95%"
						}
					}
					for ( var selector in config) {
						$(selector).chosen(config[selector]);
					}
					/* applying the styling to the choosen dropdown */
					$('#vcDropDownlist' + trID + '_chosen').css('border',
							'1px solid #6DB9FF');
					$('#vcDropDownlist' + trID + '_chosen').css(
							'border-radius', '4px');
					$(
							'#gridtableID1 > tbody > tr.' + trID
									+ ' > td >#vcDropDownlist' + trID
									+ '_chosen').css('display', 'block');
					$('#vcDropDownSecond' + trID + '_chosen').css('border',
							'1px solid #6DB9FF');
					$('#vcDropDownSecond' + trID + '_chosen').css(
							'border-radius', '4px');

				},
				success : function(output) {
					if (output != "" && output != "0") {
						var el = document.createElement('div');
						el.innerHTML = output;
						/* output Content response from the vcDrownDownList  id name ia changed  with row Index*/
						$(el).find('#frm_magpopup > select#vcDropDownlist')
								.attr('id', 'vcDropDownlist' + trID);
						var HashPopOtp = $(el).find('#vcDropHashListPop')
								.prop("outerHTML");

						/*For DropDown in creteria1 text Field  */
						var DropDown = $(el).find('#vcDropDownlist' + trID)
								.prop("outerHTML");
						$(
								'#gridtableID1 > tbody > tr.' + trID
										+ ' > td >#criteria1').replaceWith(
								DropDown);

						/*For DropDown in creteria2 text Field when Criteria 2 is visible */
						if ($(
								'#gridtableID1 > tbody > tr.' + trID
										+ ' > td >#criteria2').css(
								'visibility') == 'visible') {
							var DropDown1 = $(el).find(
									'#vcDropDownlist' + trID).prop(
									"outerHTML");
							DropDown1 = $(el)
									.find('#vcDropDownlist' + trID)
									.attr('id', 'vcDropDownSecond' + trID);
							$(
									'#gridtableID1 > tbody > tr.' + trID
											+ ' > td >#criteria2')
									.replaceWith(DropDown1);
							$('#vcDropDownSecond' + trID).css('border',
									'1px solid #6DB9FF');
							$('#vcDropDownSecond' + trID).css(
									'border-radius', '4px');
							$(
									'#gridtableID1 > tbody > tr.' + trID
											+ ' > td >#vcDropDownSecond'
											+ trID).css('display', 'block');
						}
						/* checking for  hash Pop form id existence and output is placed on corresponding div */
						if ($(el).find('#vcDropHashListPop').length > 0) {
							$('#lightcontentvalidreview').html(output);
							document
									.getElementById('lightcontentvalidreview').style.display = 'block';
							document
									.getElementById('fadecontentvalidreview').style.display = 'block';
						}

					} else {
						/*Failure in Output response or Output reponse is empty*/
						$(
								'#gridtableID1 > tbody > tr.' + trID
										+ ' > td >#criteria1')
								.html(
										'<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
					}
				}
			});
}

</script>