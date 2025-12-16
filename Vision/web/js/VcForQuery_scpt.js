function fnCatEditQuery(){
	editText=true;
	
	$("#tree").fancytree({
	    disabled: true 
	});
	$("#column1-wrap > #column2 > div > #gridtableID1").attr( "disabled", "disabled").css( "background-color", "#fff" );
	$("#column1-wrap > #column2 > div > #gridtableID1").find("input,checkbox,select,img").attr("disabled", true);
	$("#gridtableID1 *").attr("disabled",true);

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
   
   return false;
}

function fnTextQuery(e,vfield){ //While editing edit query popup
   $('#navcontainer ul li#imgCatExecute a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatExecute a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatExecute a').css('opacity', '');
   $('#navcontainer ul li#imgCatExecute a').attr('onClick', 'fnGetHashList("CatalogExecute")');
	    
   $('#navcontainer ul li#imgCatSave a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatSave a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatSave a').css('opacity', '');
   $('#navcontainer ul li#imgCatSave a').attr('onClick', 'fnGetHashList("SaveReport")');

   $('#navcontainer ul li#imgCatClear a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatClear a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatClear a').css('opacity', '');
   $('#navcontainer ul li#imgCatClear a').attr('onClick', 'fnCatClear()');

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
	var tableHierarchyIndexForExe=$('#gridtableID1 > tbody > tr').length;
	var tmpCatalogIdForExe = document.getElementById('catalogueId').value;
	var tmpTableIdForExe = new Array();
	var tmpVcColIdForExe = new Array();

	for(var i=0;i< tableHierarchyIndexForExe;i++){
		tmpTableIdForExe[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
		tmpVcColIdForExe[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colid');
	}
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
			var saltToken = $("#txtCsrfPreventionSalt").val();
			if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		        url: 'executeVcForQuery.html',
		        data: {countRepFields:countRepFields,queryType:queryType,queryString:custQuery,catalogueId:loadcatalogueId,userId:userId,hashArr:hashArr,hashValArr:hashValArr,csrfPreventionSalt:saltToken,tmpTableId:tmpTableIdForExe,tmpVcColId:tmpVcColIdForExe,catalogId:tmpCatalogIdForExe},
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
		   
		   var querySelectString =document.getElementById('htxtQuerySelectString').value;
		   var queryFromString =document.getElementById('htxtQueryFromString').value;
		   var queryWhereString =document.getElementById('htxtQueryWhereString').value;
		   var queryJoinString =document.getElementById('htxtQueryJoinString').value;
		   var queryGroupString =document.getElementById('htxtQueryGroupString').value;
		   var querySortString =document.getElementById('htxtQuerySortString').value;
		   
		   var loadcatalogueId=document.getElementById('loadcatalogueId').value;
		   var queryString="";
		   if(stringHasValue(custQuery)){
			   
			   var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
			   var countRepColType=dpHierarchy;
			   var colTypebasket = new Array();
			   for(var i=0;i< dpHierarchy;i++){
					colTypebasket[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
			   }
			   	var queryType="C";
			   	var countRepFields=0;
				queryString=queryString+'&countRepFields=0';
				queryString=queryString+'&queryType=C';
				queryString=queryString+'&queryString='+escape(custQuery);
				queryString=queryString+'&catalogueId='+loadcatalogueId;
				queryString=queryString+'&userId='+userId;
				queryString=queryString+'&querySelectString='+escape(querySelectString);
				queryString=queryString+'&queryFromString='+escape(queryFromString);
				queryString=queryString+'&queryWhereString='+escape(queryWhereString);
				queryString=queryString+'&queryJoinString='+escape(queryJoinString);
				queryString=queryString+'&queryGroupString='+escape(queryGroupString);
				queryString=queryString+'&querySortString='+escape(querySortString);

				if( (screen.availHeight || screen.height-30) <= window.innerHeight) {
					var myHeight=screen.availHeight-100;
				}else{
				    var myHeight=screen.availHeight-200;
				}
				var headerHeight=$('#adminheader').height();
				var minusHeight=myHeight-headerHeight;
				overlay();
				var saltToken = $("#txtCsrfPreventionSalt").val();
				if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
			        url: 'executeVcForQuery.html',
			        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			        data: {countRepColType:countRepColType,colTypebasket:colTypebasket,countRepFields:countRepFields,queryType:queryType,queryString:custQuery,catalogueId:loadcatalogueId,userId:userId,hashArr:hashArr,hashValArr:hashValArr,csrfPreventionSalt:saltToken,tmpTableId:tmpTableIdForExe,tmpVcColId:tmpVcColIdForExe,catalogId:tmpCatalogIdForExe,querySelectString:querySelectString,queryFromString:queryFromString,queryWhereString:queryWhereString,queryJoinString:queryJoinString,queryGroupString:queryGroupString,querySortString:querySortString},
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
	var vcqdQueryXml = "<"+reportName+">";
	var reportDescription=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportDescription').val();
    if(document.getElementById('promptErrorCode')){
    	var promptErrorCode=document.getElementById('promptErrorCode').value;
	}
	if(editText =="true" || editText == true){
		var custQuery=document.getElementById('txtCustomeQuery').value;
		var loadcatalogueId=document.getElementById('loadcatalogueId').value;
		var queryString="";
		var action ="VcForQuerySaveReport.html";
		var reportId="";
		if(loadPop=="true" || loadPop==true){
			if(document.getElementById('editrepId')){
				var repID = document.getElementById('editrepId').value;
				reportId=repID;
				var reportDescription=document.getElementById('editRepDesc'+repID+'').value;
				var queryType=document.getElementById('editRepQuery'+repID+'').value;
				var reportName=document.getElementById('editRepId'+repID+'').value;
				var editQueryType=document.getElementById('editQueryType'+repID+'').value;
				queryString=queryString+'&reportId='+repID;
				queryString=queryString+'&reportName='+reportName;
				queryString=queryString+'&reportDescription='+reportDescription;
				action ="VcForQuerySave.html";
			}
		}
		if(!stringHasValue(custQuery)){
			$.msgBox({
				type:"error",
				title:"<message:message code='error' javaScriptEscape='true'/>",
				content:"Invalid Query"
			});
		}
		var vcqdQueryXml = "<"+reportName+">";
		   var whereCond = "";
		   if(reportName!="undefined"){
			   var tableHierarchyIndex=$('#gridtableID1 > tbody > tr').length;
			   for(var i=0;i< tableHierarchyIndex;i++){
					var tmpTblId=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
					var tmpTblName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablename');
					var tmpTblAliasName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablealias');
					var tmpColId=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colid');
					var tmpColName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
					var tmpColAliasName=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
					var displayFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#chk').attr('checked');
					if(displayFlag == "checked")
						displayFlag="Y";
					else
						displayFlag="N";
					var groupFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#groupBy').attr('checked');
					if(groupFlag == "checked")
						groupFlag="Y";
					else
						groupFlag="N";
					
					var conditionOperator=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
					conditionOperator = (conditionOperator == "A")?conditionOperator:(conditionOperator == "R")?conditionOperator:"";
					var criteria=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
					if(criteria=="-1"){
						criteria="";
					}
					if( (criteria=="=") ||
							(criteria==">") ||
							(criteria=="<=") ||
							(criteria=="<") ||
							(criteria==">=") ||
							(criteria=="!=") ||
							(criteria=="in") ||
							(criteria=="not in") ||
							(criteria=="like")||
							(criteria=="not like")) {
						if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val()==""){
						 	$.msgBox({
							    title:"<message:message code='error' javaScriptEscape='true'/>",
							    content:"Please enter value for Criteria",
							    type:"error",
							    afterClose: function() {
								      $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').focus(); 
									}
							});	
							return false;			
						}
					}
					if(criteria=="between"){
						if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val()==""){
							$.msgBox({
							    title:"<message:message code='error' javaScriptEscape='true'/>",
							    content:"Please enter value for Criteria",
							    type:"error",
							    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').focus(); }
							});	
							return false;	
						}
						if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()==""){
							$.msgBox({
							    title:"<message:message code='error' javaScriptEscape='true'/>",
							    content:"Please enter value for Criteria",
							    type:"error",
							    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').focus(); }
							});	
							return false;	
						}
					}
					if(stringHasValue(criteria) && !isAggrigateFunction(criteria)){
						/*if(whereCond!=""){
							whereCond = whereCond +' AND ';
						}*/
						var value1=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria1').val();
						var value2=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria2').val();
						var value1 = stringHasValue(value1)?trim(value1):'';
						var value2 = stringHasValue(value2)?trim(value2):'';
						whereCond = whereCond +' '+ tmpTblName+'.'+tmpColName + " " + criteria + " ";
						
						if(isBetweenCondition(criteria)){
							whereCond = whereCond + "  " + appendQuots(value1) + " AND " + appendQuots(value2)+ " ";
						}else if(isMultiValueCondition(criteria)){
							if(value1.charAt(0) != "("){
								whereCond = whereCond + " (";
							}
							if(value1.indexOf("','") <0 && (value1.split(',')).length > 0){
								value1 = value1.split(",").join("','");
							}
							whereCond = whereCond + appendQuots(value1);
							if(value1.charAt(value1.length) != ")"){
								whereCond = whereCond + " )";
							}
						}else if(!isNoValueCondition(criteria)){
							whereCond = whereCond + appendQuots(value1);
						}
						
						if((i != (tableHierarchyIndex)) && stringHasValue(conditionOperator)){
							whereCond = whereCond + " "+ (conditionOperator == "A" ? "AND" :conditionOperator == "R" ? "OR" : "") + " ";
						}
					}
					
					
					vcqdQueryXml = vcqdQueryXml + "<Column>";
					vcqdQueryXml = vcqdQueryXml + "<TableId>"+tmpTblId+"</TableId>";
					vcqdQueryXml = vcqdQueryXml + "<TableName>"+tmpTblName+"</TableName>";
					vcqdQueryXml = vcqdQueryXml + "<TableAliasName>"+tmpTblAliasName+"</TableAliasName>";
					vcqdQueryXml = vcqdQueryXml + "<ColumnId>"+tmpColId+"</ColumnId>";
					vcqdQueryXml = vcqdQueryXml + "<ColumnName>"+tmpColName+"</ColumnName>";
					vcqdQueryXml = vcqdQueryXml + "<ColumnAliasName>"+tmpColAliasName+"</ColumnAliasName>";
					vcqdQueryXml = vcqdQueryXml + "<ColumnDisplay>"+displayFlag+"</ColumnDisplay>";
					vcqdQueryXml = vcqdQueryXml + "<ColumnGroupBy>"+groupFlag+"</ColumnGroupBy>";
					vcqdQueryXml = vcqdQueryXml + "<ConditionOperator>"+conditionOperator+"</ConditionOperator>";
					if(stringHasValue(criteria))
						vcqdQueryXml = vcqdQueryXml + "<ColumnAggrigateFun>"+criteria+"</ColumnAggrigateFun>";
					else
						vcqdQueryXml = vcqdQueryXml + "<ColumnAggrigateFun></ColumnAggrigateFun>";
					var criteriaValue1=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria1').val();
					vcqdQueryXml = vcqdQueryXml + "<ColumnCriteriaValue1>"+criteriaValue1+"</ColumnCriteriaValue1>";
					var criteriaValue2=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria2').val();
					vcqdQueryXml = vcqdQueryXml + "<ColumnCriteriaValue2>"+criteriaValue2+"</ColumnCriteriaValue2>";
					vcqdQueryXml = vcqdQueryXml + "</Column>";
				}
			   var indexForGroupBy = custQuery.indexOf("GROUP BY");
			    var groupByString = "";
			    if(indexForGroupBy>0)
			    	groupByString = custQuery.substring(indexForGroupBy, custQuery.length);
			   
			    vcqdQueryXml = vcqdQueryXml + "<GroupByString>" + groupByString + "</GroupByString>";
				vcqdQueryXml = vcqdQueryXml + "<where>" + whereCond + "</where>" + "</"+reportName+">";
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
					action ="VcForQuerySave.html";
				}
			}
			if(catCopy=="true" || catCopy==true){
				reportName="";
				action ="VcForQuerySaveReport.html";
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
			var tmpVcColId =new Array();
			
			for(var i=0;i< dpHierarchy;i++){
				tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
				tmpCatalogId[i]=document.getElementById('catalogueId').value;
				tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
				tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
				tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
				tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
				tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
				tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
				tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()
				tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
				tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
				tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
				tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
				tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
				tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
				tmpVcColId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colid');
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
					tmpOperator[i]="";
				}else{
					tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
				}
			}
			
			var saltToken = $("#txtCsrfPreventionSalt").val();
			
			var querySelectString =document.getElementById('htxtQuerySelectString').value;
			var queryFromString =document.getElementById('htxtQueryFromString').value;
			var queryWhereString =document.getElementById('htxtQueryWhereString').value;
			var queryJoinString =document.getElementById('htxtQueryJoinString').value;
			var queryGroupString =document.getElementById('htxtQueryGroupString').value;
			var querySortString =document.getElementById('htxtQuerySortString').value;			
			if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		        url: action,
		        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		        data: {reportId:reportId,reportDescription:reportDescription,reportName:reportName,txtRecodCount:txtRecodCount,queryString:custQuery,userId:userId,catalogueId:loadcatalogueId,queryType:queryType,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId,vcqdQueryXml:vcqdQueryXml,hashArr:hashArr,hashValArr:hashValArr,tmpVcColId:tmpVcColId,csrfPreventionSalt:saltToken,querySelectString:querySelectString,queryFromString:queryFromString,queryWhereString:queryWhereString,queryJoinString:queryJoinString,queryGroupString:queryGroupString,querySortString:querySortString},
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
			var vcqdQueryXml = "<"+reportName+">";
			   var whereCond = "";
			   if(reportName!="undefined"){
				   var tableHierarchyIndex=$('#gridtableID1 > tbody > tr').length;
				   for(var i=0;i< tableHierarchyIndex;i++){
						var tmpTblId=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
						var tmpTblName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablename');
						var tmpTblAliasName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablealias');
						var tmpColId=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colid');
						var tmpColName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
						var tmpColAliasName=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
						var displayFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#chk').attr('checked');
						if(displayFlag == "checked")
							displayFlag="Y";
						else
							displayFlag="N";
						var groupFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#groupBy').attr('checked');
						if(groupFlag == "checked")
							groupFlag="Y";
						else
							groupFlag="N";
			
						var conditionOperator=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
						conditionOperator = (conditionOperator == "A")?conditionOperator:(conditionOperator == "R")?conditionOperator:"";
						var criteria=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
						if(criteria=="-1"){
							criteria="";
						}
						if( (criteria=="=") ||
								(criteria==">") ||
								(criteria=="<=") ||
								(criteria=="<") ||
								(criteria==">=") ||
								(criteria=="!=") ||
								(criteria=="in") ||
								(criteria=="not in") ||
								(criteria=="like")||
								(criteria=="not like")) {
							if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val()==""){
							 	$.msgBox({
								    title:"<message:message code='error' javaScriptEscape='true'/>",
								    content:"Please enter value for Criteria",
								    type:"error",
								    afterClose: function() {
									      $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').focus(); 
										}
								});	
								return false;			
							}
						}
						if(criteria=="between"){
							if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val()==""){
								$.msgBox({
								    title:"<message:message code='error' javaScriptEscape='true'/>",
								    content:"Please enter value for Criteria",
								    type:"error",
								    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').focus(); }
								});	
								return false;	
							}
							if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()==""){
								$.msgBox({
								    title:"<message:message code='error' javaScriptEscape='true'/>",
								    content:"Please enter value for Criteria",
								    type:"error",
								    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').focus(); }
								});	
								return false;	
							}
						}
						if(stringHasValue(criteria) && !isAggrigateFunction(criteria)){
							/*if(whereCond!=""){
								whereCond = whereCond +' AND ';
							}*/
							var value1=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria1').val();
							var value2=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria2').val();
							var value1 = stringHasValue(value1)?trim(value1):'';
							var value2 = stringHasValue(value2)?trim(value2):'';
							whereCond = whereCond +' '+ tmpTblName+'.'+tmpColName + " " + criteria + " ";
							
							if(isBetweenCondition(criteria)){
								whereCond = whereCond + "  " + appendQuots(value1) + " AND " + appendQuots(value2)+ " ";
							}else if(isMultiValueCondition(criteria)){
								if(value1.charAt(0) != "("){
									whereCond = whereCond + " (";
								}
								if(value1.indexOf("','") <0 && (value1.split(',')).length > 0){
									value1 = value1.split(",").join("','");
								}
								whereCond = whereCond + appendQuots(value1);
								if(value1.charAt(value1.length) != ")"){
									whereCond = whereCond + " )";
								}
							}else if(!isNoValueCondition(criteria)){
								whereCond = whereCond + appendQuots(value1);
							}
							
							if((i != (tableHierarchyIndex)) && stringHasValue(conditionOperator)){
								whereCond = whereCond + " "+ (conditionOperator == "A" ? "AND" :conditionOperator == "R" ? "OR" : "") + " ";
							}
						}
						
						vcqdQueryXml = vcqdQueryXml + "<Column>";
						vcqdQueryXml = vcqdQueryXml + "<TableId>"+tmpTblId+"</TableId>";
						vcqdQueryXml = vcqdQueryXml + "<TableName>"+tmpTblName+"</TableName>";
						vcqdQueryXml = vcqdQueryXml + "<TableAliasName>"+tmpTblAliasName+"</TableAliasName>";
						vcqdQueryXml = vcqdQueryXml + "<ColumnId>"+tmpColId+"</ColumnId>";
						vcqdQueryXml = vcqdQueryXml + "<ColumnName>"+tmpColName+"</ColumnName>";
						vcqdQueryXml = vcqdQueryXml + "<ColumnAliasName>"+tmpColAliasName+"</ColumnAliasName>";
						vcqdQueryXml = vcqdQueryXml + "<ColumnDisplay>"+displayFlag+"</ColumnDisplay>";
						vcqdQueryXml = vcqdQueryXml + "<ColumnGroupBy>"+groupFlag+"</ColumnGroupBy>";
						vcqdQueryXml = vcqdQueryXml + "<ConditionOperator>"+conditionOperator+"</ConditionOperator>";
						if(stringHasValue(criteria))
							vcqdQueryXml = vcqdQueryXml + "<ColumnAggrigateFun>"+criteria+"</ColumnAggrigateFun>";
						else
							vcqdQueryXml = vcqdQueryXml + "<ColumnAggrigateFun></ColumnAggrigateFun>";
						var criteriaValue1=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria1').val();
						vcqdQueryXml = vcqdQueryXml + "<ColumnCriteriaValue1>"+criteriaValue1+"</ColumnCriteriaValue1>";
						var criteriaValue2=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria2').val();
						vcqdQueryXml = vcqdQueryXml + "<ColumnCriteriaValue2>"+criteriaValue2+"</ColumnCriteriaValue2>";
						vcqdQueryXml = vcqdQueryXml + "</Column>";
					}
				   var indexForGroupBy = custQuery.indexOf("GROUP BY");
				    var groupByString = "";
				    if(indexForGroupBy>0)
				    	groupByString = custQuery.substring(indexForGroupBy, custQuery.length);
				   
				    vcqdQueryXml = vcqdQueryXml + "<GroupByString>" + groupByString + "</GroupByString>";
					vcqdQueryXml = vcqdQueryXml + "<where>" + whereCond + "</where>" + "</"+reportName+">";
				}
			var reportDescription=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportDescription').val();
			var reportId="";
			var queryType="D";
			var action ="VcForQuerySaveReport.html";
			if((loadPop=="true" || loadPop==true) && (catCopy=="false" || catCopy==false)){
				custQuery=custQuery;
				if(document.getElementById('editrepId')){
					var repID = document.getElementById('editrepId').value;
					reportId=repID;
					var reportDescription=document.getElementById('editRepDesc'+repID+'').value;
					var queryType=document.getElementById('editRepQuery'+repID+'').value;
					var reportName=document.getElementById('editRepId'+repID+'').value;
					var editQueryType=document.getElementById('editQueryType'+repID+'').value;
					action ="VcForQuerySave.html";
				}
			}
			  if(stringHasValue(custQuery)){
					if(document.getElementById('promptErrorCode')){
						if((editText =="false" || editText == false) && (stringHasValue(promptErrorCode) && stringHasValue(reportName) && stringHasValue(reportDescription))){
							var reportName=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportName').val();
							reportId=reportName;
							var reportDescription=$('#dialog1Pop1 table > tbody > tr > td').find('input#reportDescription').attr('data-value');
							action ="VcForQuerySave.html";
						}
					}else if(loadPop=="true" || loadPop==true){
						action ="VcForQuerySave.html";
					}
					if(catCopy=="true" || catCopy==true){
						reportName="";
						action ="VcForQuerySaveReport.html";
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
					var tmpVcColId =new Array();
					
					for(var i=0;i< dpHierarchy;i++){
						tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
						tmpCatalogId[i]=document.getElementById('catalogueId').value;
						tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
						tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
						tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
						tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
						tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
						tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
						tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()
						tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
						tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
						tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
						tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
						tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
						tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
						tmpVcColId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colid');
						if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
							tmpOperator[i]="";
						}else{
							tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
						}
					}
					var saltToken = $("#txtCsrfPreventionSalt").val();
					var querySelectString =document.getElementById('htxtQuerySelectString').value;
					var queryFromString =document.getElementById('htxtQueryFromString').value;
					var queryWhereString =document.getElementById('htxtQueryWhereString').value;
					var queryJoinString =document.getElementById('htxtQueryJoinString').value;
					var queryGroupString =document.getElementById('htxtQueryGroupString').value;
					var querySortString =document.getElementById('htxtQuerySortString').value;
					if(ajx_req1){
					  	ajx_req1.abort();
				   	}
				    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
				        url: action,
				        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				        data: {reportId:reportId,reportDescription:reportDescription,reportName:reportName,txtRecodCount:txtRecodCount,queryString:custQuery,userId:userId,catalogueId:loadcatalogueId,queryType:queryType,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId,vcqdQueryXml:vcqdQueryXml,hashArr:hashArr,hashValArr:hashValArr,tmpVcColId:tmpVcColId,csrfPreventionSalt:saltToken,querySelectString:querySelectString,queryFromString:queryFromString,queryWhereString:queryWhereString,queryJoinString:queryJoinString,queryGroupString:queryGroupString,querySortString:querySortString},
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

function regExReturn(tmpString){
	var regExAmp = new RegExp('\&', 'g');
	tmpString = tmpString.replace(regExAmp, '&amp;');
	var regExLessThan = new RegExp('<', 'g');
	tmpString = tmpString.replace(regExLessThan, '&lt;');
	var regExGreaterThan = new RegExp('>', 'g');
	tmpString = tmpString.replace(regExGreaterThan, '&gt;');
	var regExQuot = new RegExp('\"', 'g');
	tmpString = tmpString.replace(regExQuot, '&quot;');
	var regExApos = new RegExp('\'', 'g');
	tmpString = tmpString.replace(regExApos, '&apos;');
	return tmpString;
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
	   var vcqdQueryXml = "<"+reportName+">";
	   
	   var vcqdQueryXml = "<"+reportName+">";
	   var whereCond = "";
	   if(reportName!="undefined"){
		   var tableHierarchyIndex=$('#gridtableID1 > tbody > tr').length;
		   for(var i=0;i< tableHierarchyIndex;i++){
				var tmpTblId=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
				var tmpTblName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablename');
				var tmpTblAliasName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablealias');
				var tmpColId=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colid');
				var tmpColName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
				var tmpColAliasName=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
				var displayFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#chk').attr('checked');
				if(displayFlag == "checked")
					displayFlag="Y";
				else
					displayFlag="N";
				var groupFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#groupBy').attr('checked');
				if(groupFlag == "checked")
					groupFlag="Y";
				else
					groupFlag="N";
	
				var conditionOperator=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
				conditionOperator = (conditionOperator == "A")?conditionOperator:(conditionOperator == "R")?conditionOperator:"";
				var criteria=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
				if(criteria=="-1"){
					criteria="";
				}
				if( (criteria=="=") ||
						(criteria==">") ||
						(criteria=="<=") ||
						(criteria=="<") ||
						(criteria==">=") ||
						(criteria=="!=") ||
						(criteria=="in") ||
						(criteria=="not in") ||
						(criteria=="like")||
						(criteria=="not like")) {
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val()==""){
					 	$.msgBox({
						    title:"<message:message code='error' javaScriptEscape='true'/>",
						    content:"Please enter value for Criteria",
						    type:"error",
						    afterClose: function() {
							      $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').focus(); 
								}
						});	
						return false;			
					}
				}
				if(criteria=="between"){
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val()==""){
						$.msgBox({
						    title:"<message:message code='error' javaScriptEscape='true'/>",
						    content:"Please enter value for Criteria",
						    type:"error",
						    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').focus(); }
						});	
						return false;	
					}
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()==""){
						$.msgBox({
						    title:"<message:message code='error' javaScriptEscape='true'/>",
						    content:"Please enter value for Criteria",
						    type:"error",
						    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').focus(); }
						});	
						return false;	
					}
				}
				if(stringHasValue(criteria) && !isAggrigateFunction(criteria)){
					/*if(whereCond!=""){
						whereCond = whereCond +' AND ';
					}*/
					var value1=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria1').val();
					var value2=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria2').val();
					var value1 = stringHasValue(value1)?trim(value1):'';
					var value2 = stringHasValue(value2)?trim(value2):'';
					whereCond = whereCond +' '+ tmpTblName+'.'+tmpColName + " " + criteria + " ";
					
					if(isBetweenCondition(criteria)){
						whereCond = whereCond + "  " + appendQuots(value1) + " AND " + appendQuots(value2)+ " ";
					}else if(isMultiValueCondition(criteria)){
						if(value1.charAt(0) != "("){
							whereCond = whereCond + " (";
						}
						if(value1.indexOf("','") <0 && (value1.split(',')).length > 0){
							value1 = value1.split(",").join("','");
						}
						whereCond = whereCond + appendQuots(value1);
						if(value1.charAt(value1.length) != ")"){
							whereCond = whereCond + " )";
						}
					}else if(!isNoValueCondition(criteria)){
						whereCond = whereCond + appendQuots(value1);
					}
					
					if((i != (tableHierarchyIndex)) && stringHasValue(conditionOperator)){
						whereCond = whereCond + " "+ (conditionOperator == "A" ? "AND" :conditionOperator == "R" ? "OR" : "") + " ";
					}
				}
				
				vcqdQueryXml = vcqdQueryXml + "<Column>";
				vcqdQueryXml = vcqdQueryXml + "<TableId>"+tmpTblId+"</TableId>";
				vcqdQueryXml = vcqdQueryXml + "<TableName>"+tmpTblName+"</TableName>";
				vcqdQueryXml = vcqdQueryXml + "<TableAliasName>"+tmpTblAliasName+"</TableAliasName>";
				vcqdQueryXml = vcqdQueryXml + "<ColumnId>"+tmpColId+"</ColumnId>";
				vcqdQueryXml = vcqdQueryXml + "<ColumnName>"+tmpColName+"</ColumnName>";
				vcqdQueryXml = vcqdQueryXml + "<ColumnAliasName>"+tmpColAliasName+"</ColumnAliasName>";
				vcqdQueryXml = vcqdQueryXml + "<ColumnDisplay>"+displayFlag+"</ColumnDisplay>";
				vcqdQueryXml = vcqdQueryXml + "<ColumnGroupBy>"+groupFlag+"</ColumnGroupBy>";
				vcqdQueryXml = vcqdQueryXml + "<ConditionOperator>"+conditionOperator+"</ConditionOperator>";
				if(stringHasValue(criteria))
					vcqdQueryXml = vcqdQueryXml + "<ColumnAggrigateFun>"+criteria+"</ColumnAggrigateFun>";
				else
					vcqdQueryXml = vcqdQueryXml + "<ColumnAggrigateFun></ColumnAggrigateFun>";
				var criteriaValue1=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria1').val();
				vcqdQueryXml = vcqdQueryXml + "<ColumnCriteriaValue1>"+criteriaValue1+"</ColumnCriteriaValue1>";
				var criteriaValue2=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria2').val();
				vcqdQueryXml = vcqdQueryXml + "<ColumnCriteriaValue2>"+criteriaValue2+"</ColumnCriteriaValue2>";
				vcqdQueryXml = vcqdQueryXml + "</Column>";
			}
		   var indexForGroupBy = custQuery.indexOf("GROUP BY");
		    var groupByString = "";
		    if(indexForGroupBy>0)
		    	groupByString = custQuery.substring(indexForGroupBy, custQuery.length);
		   
		    vcqdQueryXml = vcqdQueryXml + "<GroupByString>" + groupByString + "</GroupByString>";
			vcqdQueryXml = vcqdQueryXml + "<where>" + whereCond + "</where>" + "</"+reportName+">";
		}
	   
	   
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
			var tmpVcColId =new Array();
			
			for(var i=0;i< dpHierarchy;i++){
				tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
				tmpCatalogId[i]=document.getElementById('catalogueId').value;
				tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
				tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
				tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
				tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
				tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
				tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
				tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()
				tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
				tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
				tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
				tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
				tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
				tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
				tmpVcColId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colid');
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
					tmpOperator[i]="";
				}else{
					tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
				}
			}
			var saltToken = $("#txtCsrfPreventionSalt").val();
			if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		        url: 'VcForQuerySave.html',
		        data: {reportId:reportId,reportDescription:reportDescription,reportName:reportName,txtRecodCount:dpHierarchy,queryString:custQuery,userId:userId,catalogueId:loadcatalogueId,queryType:queryType,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId,vcqdQueryXml:vcqdQueryXml,hashArr:hashArr,hashValArr:hashValArr,tmpVcColId:tmpVcColId,csrfPreventionSalt:saltToken},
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
	   
	   var vcqdQueryXml = "<"+reportName+">";
	   var whereCond = "";
	   if(reportName!="undefined"){
		   var tableHierarchyIndex=$('#gridtableID1 > tbody > tr').length;
		   for(var i=0;i< tableHierarchyIndex;i++){
				var tmpTblId=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
				var tmpTblName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablename');
				var tmpTblAliasName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablealias');
				var tmpColId=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colid');
				var tmpColName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
				var tmpColAliasName=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
				var displayFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#chk').attr('checked');
				if(displayFlag == "checked")
					displayFlag="Y";
				else
					displayFlag="N";
				var groupFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#groupBy').attr('checked');
				if(groupFlag == "checked")
					groupFlag="Y";
				else
					groupFlag="N";
	
				var conditionOperator=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
				conditionOperator = (conditionOperator == "A")?conditionOperator:(conditionOperator == "R")?conditionOperator:"";
				var criteria=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
				if(criteria=="-1"){
					criteria="";
				}
				if( (criteria=="=") ||
						(criteria==">") ||
						(criteria=="<=") ||
						(criteria=="<") ||
						(criteria==">=") ||
						(criteria=="!=") ||
						(criteria=="in") ||
						(criteria=="not in") ||
						(criteria=="like")||
						(criteria=="not like")) {
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val()==""){
					 	$.msgBox({
						    title:"<message:message code='error' javaScriptEscape='true'/>",
						    content:"Please enter value for Criteria",
						    type:"error",
						    afterClose: function() {
							      $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').focus(); 
								}
						});	
						return false;			
					}
				}
				if(criteria=="between"){
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val()==""){
						$.msgBox({
						    title:"<message:message code='error' javaScriptEscape='true'/>",
						    content:"Please enter value for Criteria",
						    type:"error",
						    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').focus(); }
						});	
						return false;	
					}
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()==""){
						$.msgBox({
						    title:"<message:message code='error' javaScriptEscape='true'/>",
						    content:"Please enter value for Criteria",
						    type:"error",
						    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').focus(); }
						});	
						return false;	
					}
				}
				if(stringHasValue(criteria) && !isAggrigateFunction(criteria)){
					/*if(whereCond!=""){
						whereCond = whereCond +' AND ';
					}*/
					var value1=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria1').val();
					var value2=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria2').val();
					var value1 = stringHasValue(value1)?trim(value1):'';
					var value2 = stringHasValue(value2)?trim(value2):'';
					whereCond = whereCond +' '+ tmpTblName+'.'+tmpColName + " " + criteria + " ";
					
					if(isBetweenCondition(criteria)){
						whereCond = whereCond + "  " + appendQuots(value1) + " AND " + appendQuots(value2)+ " ";
					}else if(isMultiValueCondition(criteria)){
						if(value1.charAt(0) != "("){
							whereCond = whereCond + " (";
						}
						if(value1.indexOf("','") <0 && (value1.split(',')).length > 0){
							value1 = value1.split(",").join("','");
						}
						whereCond = whereCond + appendQuots(value1);
						if(value1.charAt(value1.length) != ")"){
							whereCond = whereCond + " )";
						}
					}else if(!isNoValueCondition(criteria)){
						whereCond = whereCond + appendQuots(value1);
					}
					
					if((i != (tableHierarchyIndex)) && stringHasValue(conditionOperator)){
						whereCond = whereCond + " "+ (conditionOperator == "A" ? "AND" :conditionOperator == "R" ? "OR" : "") + " ";
					}
				}
				   
				vcqdQueryXml = vcqdQueryXml + "<Column>";
				vcqdQueryXml = vcqdQueryXml + "<TableId>"+regExReturn(tmpTblId)+"</TableId>";
				vcqdQueryXml = vcqdQueryXml + "<TableName>"+regExReturn(tmpTblName)+"</TableName>";
				vcqdQueryXml = vcqdQueryXml + "<TableAliasName>"+regExReturn(tmpTblAliasName)+"</TableAliasName>";
				vcqdQueryXml = vcqdQueryXml + "<ColumnId>"+regExReturn(tmpColId)+"</ColumnId>";
				vcqdQueryXml = vcqdQueryXml + "<ColumnName>"+regExReturn(tmpColName)+"</ColumnName>";
				vcqdQueryXml = vcqdQueryXml + "<ColumnAliasName>"+regExReturn(tmpColAliasName)+"</ColumnAliasName>";
				vcqdQueryXml = vcqdQueryXml + "<ColumnDisplay>"+regExReturn(displayFlag)+"</ColumnDisplay>";
				vcqdQueryXml = vcqdQueryXml + "<ColumnGroupBy>"+regExReturn(groupFlag)+"</ColumnGroupBy>";
				vcqdQueryXml = vcqdQueryXml + "<ConditionOperator>"+regExReturn(conditionOperator)+"</ConditionOperator>";
				if(stringHasValue(regExReturn(criteria)))
					vcqdQueryXml = vcqdQueryXml + "<ColumnAggrigateFun>"+regExReturn(criteria)+"</ColumnAggrigateFun>";
				else
					vcqdQueryXml = vcqdQueryXml + "<ColumnAggrigateFun></ColumnAggrigateFun>";
				var criteriaValue1=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria1').val();
				vcqdQueryXml = vcqdQueryXml + "<ColumnCriteriaValue1>"+regExReturn(criteriaValue1)+"</ColumnCriteriaValue1>";
				var criteriaValue2=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria2').val();
				vcqdQueryXml = vcqdQueryXml + "<ColumnCriteriaValue2>"+regExReturn(criteriaValue2)+"</ColumnCriteriaValue2>";
				vcqdQueryXml = vcqdQueryXml + "</Column>";
		   }
		   var indexForGroupBy = custQuery.indexOf("GROUP BY");
		    var groupByString = "";
		    if(indexForGroupBy>0)
		    	groupByString = custQuery.substring(indexForGroupBy, custQuery.length);
		   
		    vcqdQueryXml = vcqdQueryXml + "<GroupByString>" + groupByString + "</GroupByString>";
		   vcqdQueryXml = vcqdQueryXml + "<where>" + regExReturn(whereCond) + "</where>" + "</"+reportName+">";
		}
	   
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
				var tmpVcColId =new Array();
				
				for(var i=0;i< dpHierarchy;i++){
					tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
					tmpCatalogId[i]=document.getElementById('catalogueId').value;
					tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
					tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
					tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
					tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
					tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
					tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
					tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()
					tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
					tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
					tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
					tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
					tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
					tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
					tmpVcColId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colid');
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
						tmpOperator[i]="";
					}else{
						tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
					}
				}
				var saltToken = $("#txtCsrfPreventionSalt").val();
				var querySelectString =document.getElementById('htxtQuerySelectString').value;
				var queryFromString =document.getElementById('htxtQueryFromString').value;
				var queryWhereString =document.getElementById('htxtQueryWhereString').value;
				var queryJoinString =document.getElementById('htxtQueryJoinString').value;
				var queryGroupString =document.getElementById('htxtQueryGroupString').value;
				var querySortString =document.getElementById('htxtQuerySortString').value;
				
				if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		        url: 'VcForQuerySave.html',
		        data: {reportId:reportId,reportDescription:reportDescription,reportName:reportName,txtRecodCount:dpHierarchy,queryString:custQuery,userId:userId,catalogueId:loadcatalogueId,queryType:queryType,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId,vcqdQueryXml:vcqdQueryXml,hashArr:hashArr,hashValArr:hashValArr,tmpVcColId:tmpVcColId,csrfPreventionSalt:saltToken,querySelectString:querySelectString,queryFromString:queryFromString,queryWhereString:queryWhereString,queryJoinString:queryJoinString,queryGroupString:queryGroupString,querySortString:querySortString},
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
