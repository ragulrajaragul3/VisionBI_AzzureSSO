/* Clicking on Report Prompts Ok button calls $('#ok').on('click',function(){ -----------
 * Intern it calls handleDataChange()
 * Intern it calls loadReport
 * */

/*scheBtn - Click Function, exeBtn - Click Function, Report Type - C */
function clickHandler(event, data){
   $("#activeNODE").val(data.node.data.reportid);
   document.getElementById('hiddenGetReportType').value = data.node.data.reporttype;
   document.getElementById('hiddtxtSfactorPromt').value = data.node.data.sfactor;
   
   if (data.node.hasChildren() == false){
	   /*Report Type - C*/
	   var ajx_req1;  
       if (data.node.data.reporttype != 'C'){
           $('#scheBtn').removeAttr('disabled');
           $("#scheBtn").css("opacity", "1");
           $("#scheBtn").css("cursor", "pointer");

  		   $('#scheBtn').on( "click", function() {
				 if(ajx_req1){
			     	ajx_req1.abort();
			     }
		         var node = $("#tree").fancytree("getActiveNode");
				 var reportID=node.data.reportid;
					 document.getElementById('hiddtxtburstFlag').value = node.data.burstflag; 
		         var queryString = 'reportId='+ reportID +'&userId='+userID;
				 var PromptID1Label=node.data.promptlabel1;
				 var PromptID2Label=node.data.promptlabel2;
				 var PromptID3Label=node.data.promptlabel3;
				 var PromptID4Label=node.data.promptlabel4;
				 var PromptID5Label=node.data.promptlabel5;
				 var PromptID6Label=node.data.promptlabel6;
					 queryString  = queryString+'&promptLabel1=' +PromptID1Label+'&promptLabel2=' +PromptID2Label+'&promptLabel3=' +PromptID3Label+'&promptLabel4=' +PromptID4Label+'&promptLabel5=' +PromptID5Label+'&promptLabel6=' +PromptID6Label;
					 					         
				 	 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'ScheduleReportPop.html?' + queryString,
				      		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
						    beforeSend: function (){
						         showProgressBar();
						    },complete: function (){
						          hideProgressBar();
						          var node = $("#tree").fancytree("getActiveNode");		            
								  var reportNodetitle = node.title.replace("&amp;", "&");
								  
						          $('#lightcontentSelection > .wowwindow-controlbar > .wowwindow-title').text(reportNodetitle); 			       
						          document.getElementById('lightcontentSelection').style.display='block';
						     	  document.getElementById('fadecontentSelection').style.display='block';      
						     	  if ($(window).width() > 1280){
						     		$('#lightcontentSelection').css('width','50%');
							      }else{
							     	$('#lightcontentSelection').css('width','54%');
								  }
						     	  $('#lightcontentSelection').css('left','24%');
						     	  $('#lightcontentSelection').css('top','5%');
						     	  $('#lightcontentSelection').css('border','4px solid #125D84');
						     	  $('body').append('<div id="commonOverlay"></div>');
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
						       		 $('#lightcontentSelection').html(output);
						         }else{ 			           
						         	$('#lightcontentSelection').html('<p style="padding:5px;color:red;border-bottom:0px !important;">'+msgNoRecords+'</p>');
						         }
				     		 }
				     });
			});			                 
       }else{			        
           $('#scheBtn').attr('disabled', true);
           $("#scheBtn").off("click");
           $("#scheBtn[disabled]").css("opacity", "0.5");
           $("#scheBtn[disabled]").css("cursor", "default"); 
       }

	   $('#exeBtn').unbind().click(function() {
			 var node = $("#tree").fancytree("getActiveNode");
			 var reportID=node.data.reportid;
			 var PromptID1=node.data.promptid1;
			 var PromptID2=node.data.promptid2;
			 var PromptID3=node.data.promptid3;
			 var PromptID4=node.data.promptid4;
			 var PromptID5=node.data.promptid5;
			 var PromptID6=node.data.promptid6;
	
			 var PromptID1Label=node.data.promptlabel1;
			 var PromptID2Label=node.data.promptlabel2;
			 var PromptID3Label=node.data.promptlabel3;
			 var PromptID4Label=node.data.promptlabel4;
			 var PromptID5Label=node.data.promptlabel5;
			 var PromptID6Label=node.data.promptlabel6;
			 
			 if (node.data.promptid1 != null && $.trim(node.data.promptid1) != ''){
			 	var queryString = 'reportId='+ reportID +'&promptId1='+PromptID1+'&promptId2='+(PromptID2 == null ? '' : PromptID2)+ '&promptId3='+(PromptID3 == null ? '' : PromptID3)+ '&promptId4='+(PromptID4 == null ? '' : PromptID4)+'&promptId5='+(PromptID5 == null ? '' : PromptID5)+'&promptId6=' +(PromptID6 == null ? '' : PromptID6);
			 	    queryString  = queryString+'&promptLabel1=' +PromptID1Label+'&promptLabel2=' +PromptID2Label+'&promptLabel3=' +PromptID3Label+'&promptLabel4=' +PromptID4Label+'&promptLabel5=' +PromptID5Label+'&promptLabel6=' +PromptID6Label
			 	
			 	   fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
		                url: 'ReportPrompts.html?' + queryString,
		                type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		                async: false,
		                cache: false,
		                beforeSend: function (){
			                showProgressBar();			                
		                },complete: function (){  
		                	if(node.data.reporttype == 'X'){
				               document.getElementById('hidtxtReporttypeXBRL').value=node.data.reporttype;
				               $('input#hidtxtReporttypeXBRL').attr('class',data.node.data.reporttitle);
					        }
		                	if($.browser.msie  && parseInt($.browser.version, 10) == 9){
			                   if($('#rept_bottom > #rept_bottom_left > .popupTreeArea').length > 0){
			                	  $('#rept_bottom > #rept_bottom_left > .popupTreeArea').css({'background':'url(images/TreeGradientBg20x20.png) repeat'});
			                   }
			                } // End IE9
				   			var Winwidth = $(window).width();
				   			    if(Winwidth > 1280){
				   					 $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > .rptPromtLabel').css({"width":"auto","min-width":"33%","max-width":"40%"});
				   				}		
			                	if ($('#scalingFactor_chosen').length > 0){	
					           		$('#scalingFactorTable').css('width', '200px');
					           		$('#scalingFactor_chosen').css('width', '100px');
					           		if (GetIEVersion() > 0){
					           			if(Winwidth == 1366){
					           				$('#rept_top').css('height', '26px');
							           		$('#scalingFactorTable').css('width', '180px');
						   				  }	
						        	 }
					           	  }
		                		  $('.promptPopupWindow').css('position','absolute');
		    			          $('.promptPopupWindow').css('z-index','9993');
		    			          $('.promptPopupWindow').css('text-align','center');
		    			          $('.promptPopupWindow').css('top','17%');
			    			      if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
			   						 && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0 
			   						 && document.getElementById('rept_bottom_left').style.display != 'none'
			   						 && document.getElementById('rept_bottom_right').style.display != 'none'){
			   				           $('.promptPopupWindow').css('left','8%');
			   				           $('.promptPopupWindow').css('min-width','50%');
			   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
			   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
			   						        && (document.getElementById('rept_bottom_left').style.display == 'none'
			   						        || document.getElementById('rept_bottom_right').style.display == 'none')){
			   				    	   $(".promptPopupWindow").addClass("width50Percnt");
			   				    	   $('#rept_bottom_left').addClass("width100Percnt");
			   				    	   $('#rept_bottom_right').addClass("width100Percnt");
			   				    	   $(".promptPopupWindow").addClass("left25Percnt");
			   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
			   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
			   						        && (document.getElementById('rept_bottom_left').style.display != 'none'
			   						        || document.getElementById('rept_bottom_right').style.display == 'none')){
			   				    	   $(".promptPopupWindow").addClass("width50Percnt");
			   				    	   $('#rept_bottom_left').addClass("width100Percnt");
			   				    	   $(".promptPopupWindow").addClass("left25Percnt");
			   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
			   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
			   						        && (document.getElementById('rept_bottom_left').style.display == 'none'
			   						        || document.getElementById('rept_bottom_right').style.display != 'none')){
		   				    	   		$(".promptPopupWindow").addClass("width50Percnt");
		   				    	   		$('#rept_bottom_right').addClass("width100Percnt");
		   				    	   		$(".promptPopupWindow").addClass("left25Percnt");
			   			           }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0){
			   					       $(".promptPopupWindow").addClass("width50Percnt");
			   				    	   $('#rept_bottom_right').addClass("width100Percnt");
			   				    	   $(".promptPopupWindow").addClass("left25Percnt");
			   				       }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0){
			   				    	   $(".promptPopupWindow").addClass("width50Percnt");
			   				    	   $('#rept_bottom_left').addClass("width100Percnt");
			   				    	   $(".promptPopupWindow").addClass("left25Percnt");
			   					   }else{
			   						   $(".promptPopupWindow").addClass("width50Percnt");
			   				    	   $(".promptPopupWindow").addClass("left25Percnt");
			   					   }
			   			           if ($(window).height() < 960){
			   	                	   $('.promptPopupWindow').css('top','20%');
			   		               }
					           	   setTimeout(function(){
					           			if($('div.msgBox').length > 0){
					           			 	 document.getElementById('dialog_overlay').style.display = 'block';
									    	 $('.promptPopupWindow').css('z-index','100');
									    	 $('input.msgButton').on('click',function(){
									    		 $('.promptPopupWindow').css('z-index','9993');
									    		 document.getElementById('dialog').style.display = 'none';
												 document.getElementById('dialog_overlay').style.display = 'none';
									    	 });
									    }
						   				setIpWidth();
						           }, 100);
			                	   hideProgressBar();						                	 
			                },success: function (output){ 
			                    if (output != "" && output != "0"){	 
			                    	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
			                        $('#rept_popup').html(output);
			                    }else{
			                    	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
			                        $('#rept_popup').html('<p style="padding:5px;color:red;border-bottom:0px !important;">'+msgNoRecords+'</p>');
			                    } 
			                }
			            });
					    winPrompt = new Ext.Window({
						    constrain:true,
			                closeAction: 'hide',
			                title: data.node.title,
			                contentEl: "rept_popup",
			                resizable: false,
			                cls :'promptPopupWindow',
			                bodyStyle:'padding:10px;',
			                height:675,
			                layout: 'fit',
			                plain: true,
			                modal: true,
			                hideMode:"offsets",
			                listeners:{
				            	hide:function(){// Prompt Close event
					            	winPrompt.destroy();
				            		document.getElementById('hidtxtReporttypeXBRL').value ="";
					            	}
							}
			            });
			            //scaling factor show/hide
			            if (node.data.reporttype == 'L'){			            		            	 
			                $("#scalingFactorTable").css('display', 'none');
			            }else{		           		
			                $("#scalingFactorTable").css('display', 'block'); 
			            }
			            //show popup
			            winPrompt.show(this);
			           /* $('#cancel').on('click', function (){
			            	winPrompt.hide(this);
			            	winPrompt.destroy(); 
			            	document.getElementById('hidtxtReporttypeXBRL').value ="";
			            });*/
			               var REPPROMCONID=$('#rept_popup').parent().attr('id');
				     	   $('#'+REPPROMCONID+'').css('background-color','red');
				     	   //$('.promptPopupWindow').removeAttr('style');
				     	   $('.promptPopupWindow').css('position','absolute');
				           $('.promptPopupWindow').css('z-index','9993');
				           $('.promptPopupWindow').css('text-align','center');
				           $('.promptPopupWindow').css('top','17%');
				           if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
	   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0 
	   						        && document.getElementById('rept_bottom_left').style.display != 'none'
	   						        && document.getElementById('rept_bottom_right').style.display != 'none'){
	   				           $('.promptPopupWindow').css('left','9%');
	   				           $('.promptPopupWindow').css('min-width','50%');
	   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
	   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
	   						        && (document.getElementById('rept_bottom_left').style.display == 'none'
	   						        || document.getElementById('rept_bottom_right').style.display == 'none')){
	   				    	   $(".promptPopupWindow").addClass("width50Percnt");
	   				    	   $('#rept_bottom_left').addClass("width100Percnt");
	   				    	   $('#rept_bottom_right').addClass("width100Percnt");
	   				    	   $(".promptPopupWindow").addClass("left25Percnt");
	   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
	   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
	   						        && (document.getElementById('rept_bottom_left').style.display != 'none'
	   						        || document.getElementById('rept_bottom_right').style.display == 'none')){
	   				    	   $(".promptPopupWindow").addClass("width50Percnt");
	   				    	   $('#rept_bottom_left').addClass("width100Percnt");
	   				    	   $(".promptPopupWindow").addClass("left25Percnt");
	   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
	   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
	   						        && (document.getElementById('rept_bottom_left').style.display == 'none'
	   						        || document.getElementById('rept_bottom_right').style.display != 'none')){
	   				    	   $(".promptPopupWindow").addClass("width50Percnt");
	   				    	   $('#rept_bottom_right').addClass("width100Percnt");
	   				    	   $(".promptPopupWindow").addClass("left25Percnt");
	   			           }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0){
	   					       $(".promptPopupWindow").addClass("width50Percnt");
	   				    	   $('#rept_bottom_right').addClass("width100Percnt");
	   				    	   $(".promptPopupWindow").addClass("left25Percnt");
	   				       }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0){
	   				    	   $(".promptPopupWindow").addClass("width50Percnt");
	   				    	   $('#rept_bottom_left').addClass("width100Percnt");
	   				    	   $(".promptPopupWindow").addClass("left25Percnt");
	   					   }else{
	   						   $(".promptPopupWindow").addClass("width50Percnt");
	   				    	   $(".promptPopupWindow").addClass("left25Percnt");
	   						   }
	   			           if ($(window).height() < 960){
	   	                	   $('.promptPopupWindow').css('top','20%');
	   		               }
				     	   $('#'+REPPROMCONID+'').css('height','auto');
			        }else{
			            handleDataChange('REPORTVIEW', data);
			        } 		
	 });
   }else{
       $('#scheBtn').attr('disabled', true);
   }
}

/*lightcloserptPage, lightDailogPopClose, lightcloseXBRL*/
function lightcloserptPage(){ 
   document.getElementById('lightcontentSelection').style.display='none';
   document.getElementById('fadecontentSelection').style.display='none';
   $('body > #commonOverlay').remove();
}
function lightDailogPopClose(){ 
   document.getElementById('lightcontentSelection').style.display='none';
   document.getElementById('fadecontentSelection').style.display='none';  
}
function lightcloseXBRL(){ 
   document.getElementById('lightcontentXBRL').style.display='none';
   document.getElementById('fadecontentXBRL').style.display='none'; 
   $('body > .promptPopupWindow > .x-window-bwrap > .ext-el-mask').remove(); 
}

/*IE Version*/
function GetIEVersion() {
   var sAgent = window.navigator.userAgent;
   var Idx = sAgent.indexOf("MSIE");
 	   if(Idx > 0) 
  		 return parseInt(sAgent.substring(Idx+ 5, sAgent.indexOf(".", Idx)));
 	   else if (!!navigator.userAgent.match(/Trident\/7\./)) 
 		 return 11;
 	   else
  		 return 0; //It is not IE
}

/*Refresh fancy tree - Expand, Collapse, Filter*/
function refreshTree(){
   var tree = $("#tree").fancytree("getTree");
   fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 =$.ajax({
	    url: "ReportWriter.htm", 
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    cache: false,
	    beforeSend: function (){
	     	showProgressBar();
	    },complete: function (){
	        hideProgressBar();
		    var tree = $("#tree").fancytree("getTree");
		    //for expand function of tree
		    $("#expand").on('click', function (e){
		        e.preventDefault();
		        tree.visit(function (node){
		            node.setExpanded(true);
		        });
			    setTimeout(function(){
			    	DestroyTreeColorFun();
			    },100); 			    
			    setTimeout(function(){
				    treeColorFun();
			    },200); 
		    });
		    //for collapse function of a tree
		    $("#collapse").on('click', function (e){
		        e.preventDefault();
		        tree.visit(function (node){
		            node.setExpanded(false);
		        });
			    setTimeout(function(){
			    	DestroyTreeColorFun();
			    },100); 			    
			    setTimeout(function(){
				    treeColorFun();
			    },200); 
		    });
		    //for filter function of tree
		    $("input[name=filterString]").keyup(function (e){
		        var n;
		        match = $(this).val();
		        if (e && e.which === $.ui.keyCode.ESCAPE || $.trim(match) === ""){
		            tree.clearFilter();
		            $("input[name=filterString]").val("");
		            tree.reload();
					    DestroyTreeColorFun();
					    setTimeout(function(){
						    treeColorFun();
					    },100); 
		            return;
		        }
		        tree.visit(function (node){
		            node.setExpanded(true);
		        });
		        $('.fancytree-hide').parent().css("display","block");
		        n = tree.filterNodes(match, true);
		        $('.fancytree-hide').parent().css("display","none");
			    setTimeout(function(){
			    	DestroyTreeColorFun();
			    },100); 			    
			    setTimeout(function(){
				    treeColorFun();
			    },200); 
		    });
		    $("#tree").css("display","none");
		    tree.visit(function (node){
	            node.setExpanded(true);
	        });
		    tree.visit(function (node){
	            node.setExpanded(false);
	        });
		    setTimeout(function(){
		    	DestroyTreeColorFun();
		    },400);
			setTimeout(function(){
			    treeColorFun();
			    $("#tree").css("display","block");
		    },500);
	    },success: function (output){
			 var el = document.createElement( 'div' );
                 el.innerHTML = output;
            var out1 = $(el).find('#tree').html();
            
            	$('#tree').html(out1);
		        $(":ui-fancytree").fancytree("destroy");
                $("#tree").fancytree({
			        extensions: ["filter"],
			        activate: function (event, data){
					   clickHandler(event, data)		      
			        },filter: {
			           mode: "hide",
			           autoApply: true
			        },dblclick: function (event, data){
					    setTimeout(function(){
					    	DestroyTreeColorFun();
					    },100); 			    
					    setTimeout(function(){
						    treeColorFun();
					    },200);         	        
			        	dblClickHandler(event, data) 	
			        }
			    });
	     }   
	});
}

/*Double Click handler*/
function dblClickHandler(event, data){	
    if (data.node.hasChildren() == false){
        if (data.node.data.promptid1 != null && $.trim(data.node.data.promptid1) != '') {
           	 var PromptID1Label=data.node.data.promptlabel1;
			 var PromptID2Label=data.node.data.promptlabel2;
			 var PromptID3Label=data.node.data.promptlabel3;
			 var PromptID4Label=data.node.data.promptlabel4;
			 var PromptID5Label=data.node.data.promptlabel5;
			 var PromptID6Label=data.node.data.promptlabel6;

			 var PromptPosition1=data.node.data.promptposition1;
			 var PromptPosition2=data.node.data.promptposition2;
			 var PromptPosition3=data.node.data.promptposition3;
			 var PromptPosition4=data.node.data.promptposition4;
			 var PromptPosition5=data.node.data.promptposition5;
			 var PromptPosition6=data.node.data.promptposition6;
			 
			 var DependentPrompt1=data.node.data.dependentprompt1;
			 var DependentPrompt2=data.node.data.dependentprompt2;
			 var DependentPrompt3=data.node.data.dependentprompt3;
			 var DependentPrompt4=data.node.data.dependentprompt4;
			 var DependentPrompt5=data.node.data.dependentprompt5;
			 var DependentPrompt6=data.node.data.dependentprompt6;
		
			 var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			 var queryString = 'reportId='+ data.node.data.reportid +'&promptId1='+data.node.data.promptid1+'&promptId2='+(data.node.data.promptid2 == null ? '' : data.node.data.promptid2)+ '&promptId3='+(data.node.data.promptid3 == null ? '' : data.node.data.promptid3)+ '&promptId4='+(data.node.data.promptid4 == null ? '' : data.node.data.promptid4)+'&promptId5='+(data.node.data.promptid5 == null ? '' : data.node.data.promptid5)+'&promptId6=' +(data.node.data.promptid6 == null ? '' : data.node.data.promptid6)+'&templateName='+data.node.data.templatename;
			 	 queryString  = queryString+'&promptLabel1=' +PromptID1Label+'&promptLabel2=' +PromptID2Label+'&promptLabel3=' +PromptID3Label+'&promptLabel4=' +PromptID4Label+'&promptLabel5=' +PromptID5Label+'&promptLabel6=' +PromptID6Label+'&promptPosition1=' +PromptPosition1+'&promptPosition2=' +PromptPosition2+'&promptPosition3=' +PromptPosition3+'&promptPosition4=' +PromptPosition4+'&promptPosition5=' +PromptPosition5+'&promptPosition6=' +PromptPosition6;
			 	 queryString  = queryString+'&dependentPrompts1='+DependentPrompt1+'&dependentPrompts2='+DependentPrompt2+'&dependentPrompts3='+DependentPrompt3+'&dependentPrompts4='+DependentPrompt4+'&dependentPrompts5='+DependentPrompt5+'&dependentPrompts6='+DependentPrompt6+'&csrfPreventionSalt='+saltToken;;
			 	

			 	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
                url: 'ReportPrompts.html?' + queryString,
                type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
                async: false,
                cache: false,
                beforeSend: function (){
	                showProgressBar();
                },complete: function (){
	                if(data.node.data.reporttype == 'X'){
	                   document.getElementById('hidtxtReporttypeXBRL').value=data.node.data.reporttype;
	                   $('input#hidtxtReporttypeXBRL').attr('class',data.node.data.reporttitle);
		            }
                	if($.browser.msie  && parseInt($.browser.version, 10) == 9){
                	   if($('#rept_bottom > #rept_bottom_left > .popupTreeArea').length > 0){
                		  $('#rept_bottom > #rept_bottom_left > .popupTreeArea').css({'background':'url(images/TreeGradientBg20x20.png) repeat'});
                	   }
                	} 
	   			   	var Winwidth = $(window).width();
	   				if(Winwidth > 1280){
	   				   $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > .rptPromtLabel').css({"width":"auto","min-width":"33%","max-width":"40%"});
	   				}	
	   				if ($('#scalingFactor_chosen').length > 0){	
		           		$('#scalingFactorTable').css('width', '200px');
		           		$('#scalingFactor_chosen').css('width', '100px');
		           		if (GetIEVersion() > 0){
		           			if(Winwidth == 1366){
		           				$('#rept_top').css('height', '26px');
				           		$('#scalingFactorTable').css('width', '180px');
			   				  }	
			        	 }
		           	  }
	   				setIpWidth();
                	hideProgressBar();
                },success: function (output){
                    if (output != "" && output != "0"){	 
                    	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
                        $('#rept_popup').html(output);
                    }else{
                    	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
                        $('#rept_popup').html('<p style="padding:5px;color:red;border-bottom:0px !important;">'+msgNoRecords+'</p>');
                    }
                }
            });

            winPrompt = new Ext.Window({
            	constrain:true,
                closeAction: 'hide',
                title: data.node.title,
                contentEl: "rept_popup",
                resizable: false,
                cls :'promptPopupWindow',
                bodyStyle:'padding:10px;',
                height:675,
                layout: 'fit',
                plain: true,
                modal: true,
                hideMode:"offsets",
                listeners:{
	            	hide:function(){ // Prompt Close event
		            	winPrompt.destroy();
		            	document.getElementById('hidtxtReporttypeXBRL').value ="";
		            	}
				}
            });
            if (data.node.data.reporttype == 'L'){			            		            	 
                $("#scalingFactorTable").css('display', 'none');
            }else{		           		
                $("#scalingFactorTable").css('display', 'block'); 
            }
            winPrompt.show(this);
           /* $('#cancel').on('click', function (){
            	winPrompt.hide(this);
            	winPrompt.destroy(); 
            	document.getElementById('hidtxtReporttypeXBRL').value ="";
            });*/
	        var REPPROMCONID=$('#rept_popup').parent().attr('id');
	     	    $('#'+REPPROMCONID+'').css('background-color','red');
	     	    $('.promptPopupWindow').css('position','absolute');
	            $('.promptPopupWindow').css('z-index','9993');
	            $('.promptPopupWindow').css('text-align','center');
	            $('.promptPopupWindow').css('top','17%');
	            if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
				   && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0 
				   && document.getElementById('rept_bottom_left').style.display != 'none'
				   && document.getElementById('rept_bottom_right').style.display != 'none'){
			           $('.promptPopupWindow').css('left','9%');
			           $('.promptPopupWindow').css('min-width','50%');
			    }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
				        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
				        && (document.getElementById('rept_bottom_left').style.display == 'none'
				        || document.getElementById('rept_bottom_right').style.display == 'none')){
			    	   $(".promptPopupWindow").addClass("width50Percnt");
			    	   $('#rept_bottom_left').addClass("width100Percnt");
			    	   $('#rept_bottom_right').addClass("width100Percnt");
			    	   $(".promptPopupWindow").addClass("left25Percnt");
			    }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
				        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
				        && (document.getElementById('rept_bottom_left').style.display != 'none'
					    || document.getElementById('rept_bottom_right').style.display == 'none')){
			    	   $(".promptPopupWindow").addClass("width50Percnt");
			    	   $('#rept_bottom_left').addClass("width100Percnt");
			    	   $(".promptPopupWindow").addClass("left25Percnt");
			    }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
					    && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
					    && (document.getElementById('rept_bottom_left').style.display == 'none'
					    || document.getElementById('rept_bottom_right').style.display != 'none')){
		    	       $(".promptPopupWindow").addClass("width50Percnt");
		    	       $('#rept_bottom_right').addClass("width100Percnt");
		    	       $(".promptPopupWindow").addClass("left25Percnt");
		        }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0){
				       $(".promptPopupWindow").addClass("width50Percnt");
			    	   $('#rept_bottom_right').addClass("width100Percnt");
			    	   $(".promptPopupWindow").addClass("left25Percnt");
			    }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0){
			    	   $(".promptPopupWindow").addClass("width50Percnt");
			    	   $('#rept_bottom_left').addClass("width100Percnt");
			    	   $(".promptPopupWindow").addClass("left25Percnt");
				}else{
					  $(".promptPopupWindow").addClass("width50Percnt");
			    	  $(".promptPopupWindow").addClass("left25Percnt");
				}
		        if ($(window).height() < 960){
              	    $('.promptPopupWindow').css('top','20%');
	            }
	     	    	$('#'+REPPROMCONID+'').css('height','auto');
	     	    	setTimeout(function(){
	           			if($('div.msgBox').length > 0){
	           			 	 document.getElementById('dialog_overlay').style.display = 'block';
					    	 $('.promptPopupWindow').css('z-index','100');
					    	 $('input.msgButton').on('click',function(){
					    		 document.getElementById('dialog').style.display = 'none';
								 document.getElementById('dialog_overlay').style.display = 'none';
					    		 $('.promptPopupWindow').css('z-index','9993');
					    	 });
					    }
		   				setIpWidth();
	     	    	},100);
        }else{
            handleDataChange('REPORTVIEW', data);
        }
    }
 }

function fnDownload(repData){
	var queryString='';
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
   	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'ReportSuiteXLDownloadList.html?reportId='+repData.reportId+'&groupBy='+""+"&downloadType="+3+'&csrfPreventionSalt='+saltToken,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:repData,
	 	beforeSend: function (){
    		 showProgressBar();
	 	},complete: function (){
	 		hideProgressBar();
	 	}, success: function(response, status, xhr){ 
	    	var getType=  response.split(".");
	    	if(stringHasValue(getType)){
	    		var fileName = getType[0]+"."+getType[1];
	        	if (getType[1] == "txt" || getType[1] == "TXT"){
		    		fileName = getType[0]+"_"+currentMaker+".TypeEtxt";
	        	}
	        	var fileType = "."+getType[1];
		        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
				var myWindow =window.open("ExportXlsServlet?fileType="+fileType+"&fileName="+fileName+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    	}else{
	    		$.msgBox({
					title:msgTitle,
				    content:"Unable to perform the requested operation, please try again later.",
				    type:"error",
				    afterClose: function() { hideProgressBar(); }
				});
	    	}
	    },error: function (response, status, xhr) {
	    	if(!stringHasValue(response.responseText)){
	    		$.msgBox({
					title:msgTitle,
				    content:"Unable to perform the requested operation, please try again later.",
				    type:"error",
				    afterClose: function() { hideProgressBar(); }
				});
	    	}else{
		        $.msgBox({
					title:msgTitle,
				    content:response.responseText,
				    type:"error",
				    afterClose: function() { hideProgressBar(); }
				});
	    	}
	    }  
	});
    return;
}

isNoOpsProfile = true;
function handleDataChange(eventType, data){
	console.log("Inisde Data Changes");
	if(document.getElementById('hiddtxtSfactor').value ==""){
		document.getElementById('hiddtxtSfactor').value ="1";
	}
	if(eventType == "REPORTVIEW" ){
		ajaxData={};
		reportData={};
		ajaxData['reportType']=data.node.data.reporttype;
		reportData['reportId']=data.node.data.reportid;
		reportData['drillDownId'] = data.node.data.ddid;
		reportData['scalingFactor']=document.getElementById('hiddtxtSfactor').value;
		reportData['procedure1']=data.node.data.procedure1;
		reportData['reportTitle']=data.node.data.reporttitle;
		reportData['labelRowCount']=data.node.data.labelrowcount;
		reportData['labelColCount']=data.node.data.labelcolcount;
		reportData['templateName']=data.node.data.templatename;
		reportData['csrfPreventionSalt']=saltToken;
		ajaxData['reportData']=reportData;
	}else if (eventType == "PROMPTDATA"){
		ajaxData=data;
		node=$('#tree').fancytree('getActiveNode');
		ajaxData['reportType']=node.data.reporttype;
		ajaxData.reportData['reportId']=node.data.reportid.trim();
		ajaxData.reportData['drillDownId'] = node.data.ddid;
		ajaxData.reportData['procedure1']=node.data.procedure1;
		ajaxData.reportData['reportTitle']=node.data.reporttitle;
		ajaxData.reportData['orientation']=node.data.orientation;
		ajaxData.reportData['labelRowCount']=node.data.labelrowcount;
		ajaxData.reportData['labelColCount']=node.data.labelcolcount;
		ajaxData.reportData['templateName']=node.data.templatename;
		ajaxData.reportData['csrfPreventionSalt']=saltToken;
		ajaxData.reportData['scalingFactor']=document.getElementById('hiddtxtSfactor').value;
	}
	console.log(eventType);
	if(ajaxData.reportType == 'L'){
		ajaxData['reportUrl']="ListReport.html";	
	}else if (ajaxData.reportType == 'R'){
		ajaxData['reportUrl']="ReportsDisplay.html";
	}else if (ajaxData.reportType == 'D'){
		ajaxData['reportUrl']="Dashboard.html";	
	}else if(ajaxData.reportType == 'C'){
		var repData=ajaxData.reportData;
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 =$.ajax({
			    url: "CreateCBKReport.html",
			    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			    cache: false,
			    data:ajaxData.reportData,
			    beforeSend: function() {
			        showProgressBar();
			    },complete: function (){
			    	hideProgressBar();
			    },success: function (data, textStatus,XMLHttpRequest ){
					var msg = data;
					var fileName = ajaxData.reportData.templateName;
			        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
					var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+fileName+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no"); 
			    },error: function (XMLHttpRequest, textStatus, errorThrown) {
				    var strResult = "";
					  	strResult = XMLHttpRequest.responseText;
						strResult = strResult.replace("'", "");
						strResult = strResult.replace('"', ' ');
						strResult = strResult.replace("<", "");
						strResult = strResult.replace(">", "");
				        if(!stringHasValue(strResult)){
				        	strResult="Error on Template : Please contact the Vision Administrator";
				        }
				        $.msgBox({
							title:msgTitle,
						    content:strResult,
						    type:"error"
						});
				        if($('div.msgBox').length > 0){
					    	 document.getElementById('dialog_overlay').style.display = 'block';
					    	 $('.promptPopupWindow').css('z-index','100');
					    	 $('input.msgButton').on('click',function(){
					    		 $('.promptPopupWindow').css('z-index','9993');
					    		 document.getElementById('dialog').style.display = 'none';
								 document.getElementById('dialog_overlay').style.display = 'none';
					    	 });
				        }
			    } 
		   });  
		return;
	}else if(ajaxData.reportType == 'E'){
		var repData=ajaxData.reportData;
		fnDownload(repData);
		return;
	}
	loadReport(ajaxData);
}

function loadReport(ajaxData1){
	var reptTableVar;
    var promptsReportPageLoadValues = "";
	window['data'+ajaxData1.reportData.reportId] = $.extend( true, {}, ajaxData1 );
	
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: ajaxData1.reportUrl,
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        cache: false,
        data:ajaxData1.reportData,
        beforeSend: function (){
          showProgressBar(); 
        },complete: function (output){
	      if (output != "" && output != "0"){
        	 var el = document.createElement( 'div' );
             el.innerHTML = output;
	         if($(el).find('#promptsReportPageLoadValues').length>0){
	         	 promptsReportPageLoadValues = $(el).find('#promptsReportPageLoadValues').val();
	         }
	      }
	      if(stringHasValue(promptsReportPageLoadValues)){
     		loadReport(ajaxData);
	      }else{
	       	  if ($('.dPanelRight').length > 0){	
	       		setTimeout(function(){
	           		$('.dPanelRight').css('height', 'auto');
	           	}, 1000);
	       	  }		            	
	       	  if ($('.dPanelLeft').length > 0){	
	       		setTimeout(function(){
	           		$('.dPanelLeft').css('height', 'auto');
	           	}, 1000);
	       	  }
        		reptWin.show(this);
        		var layerWidth=$('.viewRept_bottom').width();
		  	    var layerHeight=$('.viewRept_bottom').height();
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
		  		var REPCONID=$('.reptChildPopup').parent().attr('id')
		        	 $('#'+REPCONID+'').css('height',REPCONHT);
			  		
		  		  if(ajaxData1.reportType == 'D'){
			  	    
				  }else if(ajaxData1.reportType == 'L'){
					  listReportPromptAlignment(ajaxData1.reportData.reportId);
					  alignedTable(ajaxData1.reportData.reportId);
					  
				  }else if(ajaxData1.reportType == 'R'){
					 if($('#hidtxtNewLogicType').val() == "true" || $('#hidtxtNewLogicType').val() == true){
			  		    if(document.getElementById('hiddLabelRowCount')){
				  		    if(document.getElementById('hiddLabelRowCount').value == 2){
					  		}else if(document.getElementById('hiddLabelRowCount').value >= 3){
				  		    }
			  		    }
			  		    regularReportPromptAlignment(ajaxData1.reportData.reportId);
			  		    alignedTable(ajaxData1.reportData.reportId);
				  	}else{
				  		fnDataTableRegulitoryReport();
				  	}
		  		  }
		  		
		          var REPPROMCONID=$('#rept_popup').parent().attr('id');
		          	  $('#'+REPPROMCONID+'').css('height','auto');
		     		  setTimeout(function(){
		     			 if($('div.msgBox').length > 0){
		     				$('.reptsd').css('z-index','200');
		     				$('.promptPopupWindow').css('z-index','100');
		     				$('input.msgButton').on('click',function(){
			     				if(document.getElementById('dialog').length > 0){
			     					document.getElementById('dialog').style.display = 'none';
									document.getElementById('dialog_overlay').style.display = 'none';
				     			 }
		     					$('.reptsd').css('z-index','9993');
		     					$('.promptPopupWindow').css('z-index','9993');
		     				 });
		     			   } 
		     	   	  }, 500);
		     		 setTimeout(function(){hideProgressBar();},1000);
              }
          },success: function (output){
             if (output != "" && output != "0"){
              	 var el = document.createElement( 'div' );
		             el.innerHTML = output;
			         if($(el).find('#promptsReportPageLoadValues').length>0){
			         	 promptsReportPageLoadValues = $(el).find('#promptsReportPageLoadValues').val();
			         }
		    	  	 if(stringHasValue(promptsReportPageLoadValues) && promptsReportPageLoadValues == "Error"){
			    	 }else{
                    	$('#popupDivs').append("<div id='"+ajaxData1.reportData.reportId+"' class='reptChildPopup x-hidden'></div>");
                   		$("#"+ajaxData1.reportData.reportId).html(output);
                   		
                   		if(ajaxData1.reportUrl=="Dashboard.html"){
			    			if($(el).find('#missedDiv').length>0){
			    				$('#reptPanelDashboard div#DashboardContainer:last').append($(el).find('#missedDiv').html());
		                    	$('#reptPanelDashboard > #missedDiv').remove();
			    			}
			    		}
			    	 }
              }else{
                	$('#popupDivs').append("<div id='"+ajaxData1.reportData.reportId+"' class='reptChildPopup x-hidden'></div>");
                	$("#"+ajaxData1.reportData.reportId).html('<p style="padding:5px;color:red;border-bottom:0px !important;">'+msgNoRecords+'</p>');
              }
         }
     });
	
     if((screen.availHeight || screen.height-30) <= window.innerHeight) {
 		 var myHeight=screen.availHeight-100;
  	 }else{
	     var myHeight=screen.availHeight-200;
  	 }
		var headerHeight=$('#adminheader').height();
		var minusHeight=myHeight-headerHeight;
			reptWin = new Ext.Window({
	  			constrain:true,
	            closeAction: 'hide',
	            title: ajaxData1.reportData.reportTitle,
	            contentEl: ajaxData1.reportData.reportId,
	            resizable: false,
	            cls :'reptsd',
	            height:minusHeight+"px",
	            bodyStyle:'padding:10px;',
	            layout: 'fit',
	            plain: true,
	            modal: true,
	            hideMode:"offsets",
	            listeners:{
            	beforeshow : function(){
            		var myHeightPOP=window.innerHeight;
          			var minusHeightPOP1=myHeightPOP-100;
          			var viewRept_topPOP1=$("div#"+ajaxData1.reportData.reportId+">div.viewRept_top").height();
          			var exportButtonsHboxPOP1=$("div#"+ajaxData1.reportData.reportId+">div.exportButtonsHbox").height();
					var viewRept_bottomPOP1=minusHeightPOP1-viewRept_topPOP1-exportButtonsHboxPOP1-50+"px";
          			$("div#"+ajaxData1.reportData.reportId+">div.viewRept_bottom").height(viewRept_bottomPOP1);
          			 if(ajaxData1.reportType == 'R'){
		            	if ($('#reptTable'+ajaxData1.reportData.reportId+'').length > 0){
	
		            	}
		             }else if(ajaxData1.reportType == 'D'){
	            		 if ($(".dashboardTable").length > 0){
							var heightA = $('#panel11').height();
							var heightB = $('#panel12').height();
							var heightC = $('#panel21').height();
							var heightD = $('#panel22').height();
							if(heightA>heightB){
										$("#panel11,#panel12").height(heightA);
									}else if(heightB>heightA){
										$("#panel11,#panel12").height(heightB);
									}
							if(heightC > heightD){
										$("#panel21,#panel22").height(heightC);
									}else if(heightD > heightC){
										$("#panel21,#panel22").height(heightD);
									}	
						} 
					 }	
					},hide:function(){ // Report Screen close btn
	            		if(document.getElementById('hiddtxtDDExport').value=='1'){
	            			if(document.getElementById('hiddtxtErrorCodeR').value != '1'){
	            			    document.getElementById('hiddtxtErrorCodeR').value ='1';
		            			if($('img#btnPdf').length > 0){
		            				$('img#btnPdf').removeAttr('disabled');
		            				$('img#btnPdf').css('cursor','pointer');
		            				$("img#btnPdf").css("opacity", "1.0");
		            				$('img#btnPdf').addClass("PdfClass");
			            		 }
		            			$('img#btnExl').removeAttr('disabled');	
		            			$('img#btnCsv').removeAttr('disabled');
		            			$('img#btnExl').css('cursor','pointer');	
		            			$('img#btnCsv').css('cursor','pointer');
		            			$("img#btnExl").css("opacity", "1.0");
		            			$("img#btnCsv").css("opacity", "1.0");
		            			
		            			$('img#btnExl').addClass("ExlClass");	
		            			$('img#btnCsv').addClass("CsvClass");
		            		}
		            	 }
	            		var reptWinid=$(this).attr('id');
		            	reptWin.destroy();
		            	$('#'+reptWinid+'').remove();
		            	$('#'+ajaxData1.reportData.reportId).remove();
		            	eval("delete data"+ajaxData1.reportData.reportId);
		            	if(ajaxData1.reportData.drillDownId != "null"){
			            	eval("delete drillDownData"+ajaxData1.reportData.reportId); 
			            }
		          }
			}
        });	    	
}

function toUSD(number) {
    var number = number.toString(), 
    dollars = number.split('.')[0], 
    cents = (number.split('.')[1] || '') +'00';
    dollars = dollars.split('').reverse().join('')
        .replace(/(\d{3}(?!$))/g, '$1,')
        .split('').reverse().join('');
    return '' + dollars + '.' + cents.slice(0, 2);
}

/* Table alignment - Fixed header*/
function alignedTable(reportId){
	
	var fixDataArr =[];
	var fixDataArrHt =[];
	var scrollDataArr =[];
	var scrollDataArrHt =[];
	
	var contentReportId="#content"+reportId+"";

	var mainDivHeight =$('.viewRept_bottom').height();
	var exactHeight = mainDivHeight-10;
	 	$(contentReportId+' .scrollContent').css('max-height',exactHeight);
	 	$(contentReportId+' .fixedContent').css('max-height',exactHeight);
	 	
	var fixedWidth = $(contentReportId+" .fixedContent").width();
	var scrollWidth = $(contentReportId+" .scrollContent").width();
	var LRWidth=fixedWidth + scrollWidth;
		$(contentReportId+" .scrollHandle").width(scrollWidth);
	
	var clonedBhead = $(contentReportId+" .scrollData thead").html();	
		$(contentReportId+" .clonedThead thead").html(clonedBhead);
	
	var clonedFBhead = $(contentReportId+" .fixedData thead").html();	
		$(contentReportId+" .clonedFThead thead").html(clonedFBhead);
		
	var scrollDataCellHt = $(contentReportId+" .scrollable").outerHeight(true);
	$(contentReportId+" table th[rowspan=0]").each(function(){
		$(this).removeAttr("rowspan");
	});
	$(contentReportId).height(mainDivHeight-10);
	//get width of all scrollable td width from particular row
	$(contentReportId+" .scrollData tbody tr:eq(1) td").each(function(){
		scrollDataArr.push(parseFloat($(this).outerWidth()));								
	});	
	$(contentReportId+" .fixedData tbody tr:eq(1) td").each(function(){
		fixDataArr.push(parseFloat($(this).outerWidth()));								
	});
	
	//set equal width&height for all th and td from the array
	for(i=0; i<scrollDataArr.length; i++){
		$(contentReportId+" .clonedThead th").eq(i).outerWidth(scrollDataArr[i]);
		$(contentReportId+" #scrollData th").eq(i).outerWidth(scrollDataArr[i]);
	}
	for(i=0; i<fixDataArr.length; i++){
		$(contentReportId+" .clonedFThead th").eq(i).outerWidth(fixDataArr[i]);
	}
	$(contentReportId+" .fixed").outerHeight(scrollDataCellHt);
	
	var clonedThead =$(contentReportId+" .scrollData tbody").width() + 1;
		$(contentReportId+" .clonedThead").width(clonedThead);
		
	var leftContWidth = $(contentReportId+" .left-content").width();
	var lrParentContainerwid = $(contentReportId).width();
	var totRightContWidth = lrParentContainerwid - (leftContWidth);
	var rightContWidth = $(contentReportId+" .right-content").width();
	var tableWidth = $(contentReportId+" .right-content #scrollData").width();
	
	if( ($(".right-content").width() <= $(".scrollContent").width()) && ($(contentReportId+" .fixedContent").height() < $(contentReportId+" .scrollDivF").height()) ){
		$(contentReportId+" .right-content").width(tableWidth + 19);
	}else{
		$(contentReportId+" .right-content").width(tableWidth+1);
	}
		
	if((leftContWidth+rightContWidth)>lrParentContainerwid){
		$(contentReportId+" .right-content").css({"max-width": totRightContWidth});
	}
	
	if($(contentReportId+" .scrollData").width()>$(contentReportId+" .scrollDiv").width()){
		$(contentReportId+" .scrollDivF").css({"margin-bottom":"17px"});
	}else{
		$(contentReportId+" .scrollDivF").css({"margin-bottom":"0"});
	}
			
	$(contentReportId+" .scrollContent").on("scroll", function(){
		var scrollLeft = $(contentReportId+" .scrollDiv").position().left;
		$(contentReportId+" .clonedThead").css({"position":"absolute", "left": scrollLeft});
	});
	
	var isSyncingLeftScroll = false;
	var isSyncingRightScroll = false;
	var leftDiv = document.getElementById('fixedContent'+reportId);
	var rightDiv = document.getElementById('scrollContent'+reportId);
	
	//for colspan and rowspan starts
	var scrollHeadRowCount = $(".scrollData th").length;  
	var scrollFHeadRowCount = $(".fixedData th").length; 
	var scrollHeadRowArrWd = [];
	var scrollFHeadRowArrWd = []; 
	var scrollHeadRowArrHgt = [];
	
	$(".scrollData thead th").each(function(){
		scrollHeadRowArrWd.push(parseFloat($(this).outerWidth()));
	});	
	
	$(".fixedData thead th").each(function(){
		scrollFHeadRowArrWd.push(parseFloat($(this).outerWidth()));
	});
	
	for(i=0; i<scrollHeadRowCount; i++){   //set equal width&height for all th and td from the array   //today
		$(".clonedThead th").eq(i).outerWidth(scrollHeadRowArrWd[i]);
	}
	
	for(i=0; i<scrollFHeadRowCount; i++){   //set equal width&height for all th and td from the array   //today
		$(".clonedFThead th").eq(i).outerWidth(scrollFHeadRowArrWd[i]);
	}

	/*Setting height for TR - we have br tag concept also*/
	var lHead = $(contentReportId+" .clonedFThead").height();
	var rHead = $(contentReportId+" .clonedThead").height();

	if($(contentReportId+" .clonedFThead tr th").attr('rowspan')>1){
		lHead = $(contentReportId+" .clonedFThead tr").height();
		rHead = $(contentReportId+" .clonedThead tr").height();
	}
	var temp=rHead;
	if(lHead>rHead){
	   temp=lHead;
	}
	$(contentReportId+" .clonedFThead tr").height(temp);
	if($(contentReportId+" .clonedFThead tr th").attr('rowspan')>1){
		$(contentReportId+" .clonedFThead tr:eq(0)").height(temp+1);
	}
	
	$(contentReportId+" .clonedThead tr").height(temp);
	$(contentReportId+" .fixedData thead tr").height(temp);
	$(contentReportId+" .scrollData thead tr").height(temp);
	
	/*End -Setting height for TR - we have br tag concept also*/
	
	var leftContentWidth = $(contentReportId+" .left-content").width();
	var rightContentWidth = $(contentReportId+" .right-content").width();
	
	$(contentReportId).width(leftContentWidth+rightContentWidth+3);
	if($("#"+reportId+" .contentHold").width()==rightContentWidth){
		$("#"+reportId+" .contentHold").css("overflow", "hidden");
	}

	//for colspan and rowspan ends
	if(stringHasValue(leftDiv)){
		leftDiv.onscroll = function() {
			if (!isSyncingLeftScroll) {
				isSyncingRightScroll = true;
				rightDiv.scrollTop = this.scrollTop;
			}
			isSyncingLeftScroll = false;
		}
	}
	if(stringHasValue(rightDiv)){
		rightDiv.onscroll = function() {
			if (!isSyncingRightScroll) {
				isSyncingLeftScroll = true;
				leftDiv.scrollTop = this.scrollTop;
			}
			isSyncingRightScroll = false;
		}
	}
	var setMarginForRightCont = $(contentReportId+" .fixedContent").outerWidth()-$(contentReportId+" .scrollDivF").outerWidth(true);
	
	if($(contentReportId+" .fixedContent").height() >= $(contentReportId+" .scrollDivF").height()){
			$(contentReportId+" .right-content").css({"margin-left": "-3px"});
	}else{
		$(contentReportId+" .right-content").css({"margin-left": "-"+setMarginForRightCont + "px"});
	}
	if($.browser.mozilla && $(contentReportId+" .fixedContent").height() < $(contentReportId+" .scrollDivF").height()){
		$(contentReportId+" .scrollDivF").css({"margin-right": "17px"});
		$(contentReportId+" .right-content").css({"margin-left": "-"+ setMarginForRightCont +"px" });
	}
	if($.browser.msie && $(contentReportId+" .fixedContent").height() < $(contentReportId+" .scrollDivF").height()){
		$(contentReportId+" .scrollDivF").css({"margin-right": "0"});
	}
	if (navigator.appName == 'Microsoft Internet Explorer' ||  !!(navigator.userAgent.match(/Trident/) || navigator.userAgent.match(/rv:11/)) || (typeof $.browser !== "undefined" && $.browser.msie == 1))
	{
		$(contentReportId+" .scrollDivF").css({"margin-right": "0"});
	}
	$("#"+reportId+" .viewRept_bottom").css({"border-width":"1px", "height": $("#"+reportId+" .viewRept_bottom").height()});
	$(contentReportId+" .scrollDivF tr").css({"height": "22px", "max-height": "22px"});
	$(contentReportId+" .scrollDiv tr").css({"height": "22px", "max-height": "22px"});
	$(contentReportId+" .clonedFThead tr").css({"height": "22px", "max-height": "22px"});
	$(contentReportId).width(leftContentWidth+rightContentWidth+4);
	if($(contentReportId+" .scrollData td").length<1){
		$(contentReportId+" .scrollContent").css({"overflow":"hidden"});
	}
	if($(contentReportId+" .scrollData th").length<1){
		$(contentReportId+" .clonedThead").css({"background":"none"});
		$(contentReportId+" .right-content").css({"margin-left":"0"});
	}
	$(window).resize( function () {
		if($("#"+reportId+" .contentHold").width()==rightContentWidth){
			$("#"+reportId+" .contentHold").css("overflow", "hidden");
		}
    });
}
/*Report Prompts - Ok button click*/
function fnOkClick(){
	data= {};
	reportData={};
	console.log("inSide double Click on JSP");
	for (loopcount=0;loopcount<prompts.length;loopcount++){
		var loopCountTemp = parseInt(loopcount)+1;
		console.log("12345");
		if("TREE"==prompts[loopcount].promptType){
			var node = $("#"+prompts[loopcount].promptId).fancytree("getActiveNode");
			var promptString = $("#"+prompts[loopcount].promptId).data('promptstring');
			var promptPosition = $("#"+prompts[loopcount].promptId).data('promptposition');
			if(node != null ||node!= ""){
				reportData["promptId"+loopCountTemp+""]= node.data.promptid;
				reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']=node.data.field1;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=node.title;
			}
		}else if("COMBO" == prompts[loopcount].promptType){
			value = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			if(value!= null ||value != "" || value != "-1" ){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= value;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=$("."+prompts[loopcount].promptId+"_"+loopcount+" option:selected").text();
			 }
		}else if("RANGE" == prompts[loopcount].promptType){
			textBoxFrom = $(".textBoxFrom"+prompts[loopcount].promptId+"_"+loopcount).val();
			textBoxTo = $(".textBoxTo"+prompts[loopcount].promptId+"_"+loopcount).val();
			
			var promptString = $(".textBoxFrom"+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $(".textBoxFrom"+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			reportData["promptString"+loopCountTemp+""]= promptString;
			reportData["promptPosition"+loopCountTemp+""]= promptPosition;
			if(textBoxFrom != null ||textBoxFrom != ""){
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxFrom;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxFrom;	
			}
			if(textBoxTo != null ||textBoxTo != ""){
				reportData['promptId'+loopCountTemp+'.selectedValue2.field1']= textBoxTo;
				reportData['promptId'+loopCountTemp+'.selectedValue2.field2']=textBoxTo;
			}
		}else if("TEXT" ==prompts[loopcount].promptType){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;

			textBoxValue = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}else if("LABEL"){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			
			textBoxValue = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}else if("HIDDEN"){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			
			textBoxValue = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}else if("CALENDAR"){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			
			textBoxValue = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}else if("MAGNIFIER"){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			
			textBoxValue = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}
	}
	console.log("Here");
	reportData['htxtoffset'] =prompts.length;
	console.log("2121");
	data['reportData']=reportData;
	data.reportData['scalingFactor']= $('#scalingFactor').val();
	document.getElementById('hiddtxtSfactor').value=$('#scalingFactor').val();
	console.log("Before Data Change");
	handleDataChange("PROMPTDATA", data);
}// End OK click
var row1val = [];
var row2val = [];
var row3val = [];
var lblmaxWdt1=0;

/*List Report Prompt alignment*/
function listReportPromptAlignment(reportID){
	row1val = [];
	row2val = [];
	row3val = [];
	lblmaxWdt1=0;
	var noOfprompts = $("#rept_bottom_right .reptPromtRow").length;
	var promptsCount = noOfprompts + 1;
	var promptDetailsLength = $(".reptTableHeader"+reportID+" .promptDetails").length;
	var promptHldTblWidth = $(".reptTableHeader"+reportID).width();
	var individualCellWidth = promptHldTblWidth/3;
	$(".reptTableHeader"+reportID+" td div").width(individualCellWidth);
	
	//get the html values of each prompt
	gridCellContent=[];
	$(".reptTableHeader"+reportID+" .promptDetails").each(function(){
		gridCellContent.push($(this).html());		
	});
	
	var promptLength =  promptDetailsLength; //[1, 2, 3, 4, 5, 6]; //prompt values
		promptPos=[];
	  $(".reptPromtRow select").each(function(){ //get prompt positions
	  	var dataAttr = parseInt($(this).attr("data-promptposition"));
  		if(isNaN(dataAttr)==false) {
  			promptPos.push(dataAttr);
	  	}
	  });
	  
  	var promptFromLeft = parseInt($("#rept_bottom_left").find("div[data-promptposition]").attr("data-promptposition"));
  	if(isNaN(promptFromLeft)==false) {
  		promptPos.unshift(promptFromLeft);
  	}
	var promptLengthLength = promptLength.length;
	var promptPosLength = promptPos.length;
	
	//find maximum number in prompt position
	if(promptPos.length>0){
		var maxInPosition = promptPos.reduce(function(a, b) {
		    return Math.max(a, b);
		});
		
		var hiddenGridCell = (maxInPosition - promptLength);
		if(promptLength ==promptPosLength){
			if(maxInPosition>promptLength){
				for(i=0; i<hiddenGridCell; i++){
					$(".reptTableHeader"+reportID+" .promptDetails:last-child").before("<div class='promptDetails'></div>");
				}
				$(".reptTableHeader"+reportID+" .promptDetails").html('');
				for(i=0; i<promptPos.length; i++){
					$(".reptTableHeader"+reportID+" .promptDetails").eq(promptPos[i]-1).html(gridCellContent[i]);
				}
			}else{
				$(".reptTableHeader"+reportID+" .promptDetails").html('');
				for(i=0; i<promptPos.length; i++){
					$(".reptTableHeader"+reportID+" .promptDetails").eq(promptPos[i]-1).html(gridCellContent[i]);
				}
			}
		}
	}	
	//set equal weight for all the span elements in grid cell
	var lblmaxWdt=0
	var contmaxWdt=0;
	$(".lbl").each(function(){
		var thisWdt1=Math.ceil($(this).outerWidth(true)+2);
		if(lblmaxWdt<thisWdt1){
			lblmaxWdt=thisWdt1;
		}
	});				
	$(".cont").each(function(){
		var thisWdt=Math.ceil($(this).outerWidth(true)+2);
		if(contmaxWdt<thisWdt){
			contmaxWdt=thisWdt;
		}
	});
	var gridCellWd = contmaxWdt + lblmaxWdt;
	$(".reptTableHeader"+reportID+" .promptDetails").width(gridCellWd);
	if(promptDetailsLength<3){
		$(".reptTableHeader"+reportID).width($(".reptTableHeader"+reportID+" .promptDetails").outerWidth()*promptDetailsLength+12);
		individualCellWidth = promptHldTblWidth/promptDetailsLength;
	}
	else{
		$(".reptTableHeader"+reportID).css("width", ($(".reptTableHeader"+reportID+" .promptDetails").outerWidth()*3+12));
	}
	
	for(i=0; i<$(".promptRowL .promptDetails").length; i++){
		if(i<3){
			$(".promptRowL .promptDetails").eq(i).addClass("promptrow1");
		}else if(i>2 && i<6){
			$(".promptRowL .promptDetails").eq(i).addClass("promptrow2");
		}else if(i>5){
			$(".promptRowL .promptDetails").eq(i).addClass("promptrow3");
		}
	}
	$(".promptRowL .promptrow1").each(function(){
		row1val.push($(this).height());
	});
	$(".promptRowL .promptrow2").each(function(){
		row2val.push($(this).height());
	});
	$(".promptRowL .promptrow3").each(function(){
		row3val.push($(this).height());
	});	
	$(".promptRowL .lbl").each(function(){
		var thisWdt1=$(this).width();
		if(lblmaxWdt1<thisWdt1){
			lblmaxWdt1=thisWdt1;
		}				
	});	
	
	var row1MaxHgt = Math.max.apply(Math, row1val);
	var row2MaxHgt = Math.max.apply(Math, row2val);
	var row3MaxHgt = Math.max.apply(Math, row3val); 
	var lTypeContWd = $(".reptTableHeader"+reportID+" .promptDetails").width()-$(".lbl").width()-19;
	$(".reptTableHeader"+reportID+" .promptrow1").outerHeight(row1MaxHgt);
	$(".reptTableHeader"+reportID+" .promptrow2").outerHeight(row2MaxHgt);
	$(".reptTableHeader"+reportID+" .promptrow3").outerHeight(row3MaxHgt);	
	$(".promptRowL .cont").css("width", lTypeContWd);
	$(".promptRowL .lbl").width((lblmaxWdt1+1));
	if(promptDetailsLength>2){
		$(".reptTableHeader"+reportID).css("width", ($(".reptTableHeader"+reportID+" .promptDetails").outerWidth()*3+12));
	}
}

/*Regular Report Prompt alignment*/
function regularReportPromptAlignment(reportID){
	
	var noOfprompts = $("#rept_bottom_right .reptPromtRow").length;
	var promptsCount = noOfprompts + 1;
	var promptDetailsLength = $(".reptTableHeader"+reportID+" .promptDetails").length;
	var promptHldTblWidth = $(".reptTableHeader"+reportID).width();
	var individualCellWidth = promptHldTblWidth/3;
	$(".reptTableHeader"+reportID+" td div").width(individualCellWidth);
	
	//get the html values of each prompt
	gridCellContent=[];
	$(".reptTableHeader"+reportID+" .promptDetails").each(function(){
		gridCellContent.push($(this).html());		
	});
	var promptLength =  promptDetailsLength; //[1, 2, 3, 4, 5, 6]; //prompt values
		promptPos=[];
	  $(".reptPromtRow select").each(function(){ //get prompt positions
	  	var dataAttr = parseInt($(this).attr("data-promptposition"));
	  	/*if(dataAttr !="NAN" || dataAttr !=""){
	  		promptPos.push(dataAttr);
	  	}*/
	  	if(isNaN(dataAttr)==false) {
  			promptPos.push(dataAttr);
	  	}
	  });
  	var promptFromLeft = parseInt($("#rept_bottom_left").find("div[data-promptposition]").attr("data-promptposition"));
  	if(isNaN(promptFromLeft)==false){
  		promptPos.unshift(promptFromLeft);
  	}
	var promptLengthLength = promptLength.length;
	var promptPosLength = promptPos.length;
	//find maximum number in prompt position
	if(promptPos.length>0){
		var maxInPosition = promptPos.reduce(function(a, b) {
		    return Math.max(a, b);
		});
		var hiddenGridCell = (maxInPosition - promptLength);
		if(promptLength ==promptPosLength){
			if(maxInPosition>promptLength){
				for(i=0; i<hiddenGridCell; i++){
					$(".reptTableHeader"+reportID+" .promptDetails:last-child").before("<div class='promptDetails'></div>");
				}
				$(".reptTableHeader"+reportID+" .promptDetails").html('');
				for(i=0; i<promptPos.length; i++){
					$(".reptTableHeader"+reportID+" .promptDetails").eq(promptPos[i]-1).html(gridCellContent[i]);
				}
			}else{
				$(".reptTableHeader"+reportID+" .promptDetails").html('');
				for(i=0; i<promptPos.length; i++){
					$(".reptTableHeader"+reportID+" .promptDetails").eq(promptPos[i]-1).html(gridCellContent[i]);
				}
			}
		}
	}	
	var lblmaxWdt=0
	var contmaxWdt=0;
	$(".lbl").each(function(){
		var thisWdt1=Math.ceil($(this).outerWidth(true)+2);
		if(lblmaxWdt<thisWdt1){
			lblmaxWdt=thisWdt1;
		}
	});				
	$(".cont").each(function(){
		var thisWdt=Math.ceil($(this).outerWidth(true)+2);
		if(contmaxWdt<thisWdt){
			contmaxWdt=thisWdt;
		}
	});
	var gridCellWd = contmaxWdt + lblmaxWdt + 10;
	$(".reptTableHeader"+reportID+" .promptDetails").width(gridCellWd);
	if(promptDetailsLength<3){
		$(".reptTableHeader"+reportID).width($(".reptTableHeader"+reportID+" .promptDetails").outerWidth()*promptDetailsLength+12);
	}
	else{
		$(".reptTableHeader"+reportID).width(328*3+12);
		$(".reptTableHeader"+reportID+" .promptDetails").width(326);
	}
	row1val = [];
	row2val = [];
	row3val = [];
	lblWidth = [];
	for(i=0; i<$(".promptRowR .promptDetails").length; i++){
		if(i<3){
			$(".promptRowR .promptDetails").eq(i).addClass("promptrow1");
		}else if(i>2 && i<6){
			$(".promptRowR .promptDetails").eq(i).addClass("promptrow2");
		}
		else if(i>5){
			$(".promptRowR .promptDetails").eq(i).addClass("promptrow3");
		}
	}
	$(".promptRowR .promptrow1").each(function(){
		row1val.push($(this).height());
	});
	$(".promptRowR .promptrow2").each(function(){
		row2val.push($(this).height());
	});
	$(".promptRowR .promptrow3").each(function(){
		row3val.push($(this).height());
	});
	$(".promptRowR .promptDetails .lbl").each(function(){
		lblWidth.push($(this).width());
	});
	var row1MaxHgt = Math.max.apply(Math, row1val);
	var row2MaxHgt = Math.max.apply(Math, row2val);
	var row3MaxHgt = Math.max.apply(Math, row3val);
	var lblMaxWdt = Math.max.apply(Math, lblWidth);	
	var rTypeContWd = $(".promptRowR .promptDetails").width()-$(".lbl").width()-19;
	$(".promptRowR .promptrow1").outerHeight(row1MaxHgt);
	$(".promptRowR .promptrow2").outerHeight(row2MaxHgt);
	$(".promptRowR .promptrow3").outerHeight(row3MaxHgt);
	$(".promptRowR .cont").css("width", rTypeContWd);
	$(".promptRowR .lbl").width(lblMaxWdt+1);
}

function isNumber(evt) {
  evt = (evt) ? evt : window.event;
  var charCode = (evt.which) ? evt.which : evt.keyCode;
  if (charCode < 58 && charCode > 47) {
      return true;
  }
  return false;
}

function isFloat(evt) {
  evt = (evt) ? evt : window.event;
  var charCode = (evt.which) ? evt.which : evt.keyCode;
  if (charCode == 8  ||charCode == 46 ||(charCode < 58 && charCode > 47)) {
      return true;
  }
  return false;
}

function isAlphaNumber(e,vfield) {
	try {
	    if (window.event) {
	        var charCode = e.keyCode;
	    }
	    else if (e) {
	        var charCode = e.which;
	    }
	    else { return true; }
	    if ((charCode > 64 && charCode < 91) || (charCode > 96 && charCode < 123) || (charCode == 8 && charCode != 46) || (charCode > 47 && charCode < 58) || (charCode == 0)){
	    	var start = vfield.selectionStart,
	        end = vfield.selectionEnd;
	    	vfield.value = vfield.value.toUpperCase()
	    	vfield.setSelectionRange(start, end);
	        return true;
	    }
	    else{
	        return false;
		}
	}
	catch (err) {
//	    alert(err.Description);
	    console.log("err.Description:"+err.Description);
	}
}

function isValidNumberAlpha(e,vfield){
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
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789").indexOf(keychar) > -1))
		return true;
	else
		return false;
}

function getDependentPrompts(promptId){
	var dependentPromptsTmp = new Array();  
	for(loopCount in prompts){
		if(prompts[loopCount].dependentPromptId != null && prompts[loopCount].dependentPromptId !="" && prompts[loopCount].dependentPromptId !="undefined"){
			if(prompts[loopCount].dependentPromptId.indexOf(",") >= 0){ 
				 var PromptIDArray = prompts[loopCount].dependentPromptId.split(',');
				 for(var i = 0; i < PromptIDArray.length; i++) {
					 PromptIDArray[i] = PromptIDArray[i].replace(/^\s*/, "").replace(/\s*$/, "");
					 if(PromptIDArray[i]==promptId){ 
						 dependentPromptsTmp.push(prompts[loopCount]);
					 }	 
				 }
			 }else if(prompts[loopCount].dependentPromptId==promptId){
				dependentPromptsTmp.push(prompts[loopCount]);
			}
		}
	}
	return dependentPromptsTmp;
}
function comboCIdFocusOutEventHandlerForPR50(event, comboInput){
	var comboId = comboInput.id.split("_")[1];
	var post =$(comboInput).attr('data-position');
	var promptLogic= $('#'+comboId).attr('data-promptlogic');
	textInputValue = $('#'+comboId).val();
	if(textInputValue != null && textInputValue.length >=4){
		prevValue= textInputValue;
		var field1 = textInputValue;
		var data={node:{data:{promptid:comboId,field1:field1}}};
		treePromptClickHandler(event,data,comboId,post);
	}else{
		chkEnableOk();
		var promptLogic= $('#'+comboId).attr('data-promptlogic');
		cascadePromptDataPopulation(comboId,post);
	}
}
function comboCIdFocusOutEventHandler(event, comboInput){
	var comboId = $(comboInput).attr('id');
	var post =$(comboInput).attr('data-promtorder');
	var promptLogic= $('#'+comboId).attr('data-promptlogic');
		textInputValue = $('#'+comboId).val();
		
	if(textInputValue != null && textInputValue.length >0){
		prevValue= textInputValue;
		var field1 = textInputValue;
		var data={node:{data:{promptid:comboId,field1:field1}}};
		treePromptClickHandler(event,data,comboId,post);
	}else{
		chkEnableOk();
		cascadePromptDataPopulation(comboId,post);
	}
	var widh=$(".custom-combobox input").width() + $(".custom-combobox a").width();
		$(".ui-autocomplete").width(widh+8);
}
function txtCIdChangeEventHandler(event, textInput){
	textInput = textInput.value;
	if(textInput != null && textInput.length >=4 && prevValue != textInput){
		resultsReceived= false;
	}else{
		resultsReceived=true;
	}
}
var prevValue="";
function txtCIdFocusOutEventHandler(event, textInput){
	textInputValue = textInput.value;
	if(textInputValue != null && textInputValue.length >=4 && prevValue != textInputValue ){
		prevValue= textInputValue;
		var promptid = new Object();
		promptid['promptScript'] = $('#PR050').attr('data-promptscript');
		promptid['promptId']='PR050';
		var node= $("#"+ prompts[0].promptId).fancytree('getActiveNode');
		data = node.data.field1;
		data = data.split('!|#')[0];
		var field1 = data+'!|#'+ textInputValue;
		pr050TextInputHandler(promptid,field1);
	}else{
		chkEnableOk();
	}
}
function chkEnableOk(){
	for (var loopcount in prompts){
		if("TREE"==prompts[loopcount].promptType){
			if($("#"+prompts[loopcount].promptId).fancytree("getActiveNode")== null ||$("#"+prompts[loopcount].promptId).fancytree("getActiveNode")== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}else if("COMBO" == prompts[loopcount].promptType){
			if($("."+prompts[loopcount].promptId+"_"+loopcount).val()== null ||$("."+prompts[loopcount].promptId+"_"+loopcount).val()== "" || $("."+prompts[loopcount].promptId+"_"+loopcount).val()== "-1" ){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}else if("RANGE" == prompts[loopcount].promptType){
			if($("#textBoxFrom"+prompts[loopcount].promptId).val()== null ||$("#textBoxFrom"+prompts[loopcount].promptId).val()== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
			if($("#textBoxTo"+prompts[loopcount].promptId).val()== null ||$("#textBoxTo"+prompts[loopcount].promptId).val()== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}else if("TEXT"==prompts[loopcount].promptType){
			if($("#"+prompts[loopcount].promptId).val()== null ||$("#"+prompts[loopcount].promptId).val()== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}else if("UNTEXT"==prompts[loopcount].promptType){
			if($("#"+prompts[loopcount].promptId).val()== null ||$("#"+prompts[loopcount].promptId).val()== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}
	}
	if($('#rept_bottom > #rept_bottom_left').length > 0 || $('#rept_bottom > #rept_bottom_right').length > 0 ){
		$('#ok').removeClass('disabled');
		$('#ok').removeAttr('disabled');
	}else{
		$('#lightcontentQueryPropmtPop').css('width','50%');
		$('#lightcontentQueryPropmtPop').css('left','25%');
		$('#rept_bottom_right').css('width','97%');
	}
	
}

function cascadePromptDataPopulation(currentId,currentPosition){
	/*Cascade Prompt -  Start*/
	var cascadePrompt = document.getElementById('cascadePrompt').value;
	 	if(cascadePrompt==true|| cascadePrompt=="true"){
	 		   var currentPosition =currentPosition;
	 		   var currentId =currentId;
	 	       var promptsLength = $('#cascadePrompt').attr('data-promptsize');
	 		   var reportId= $('#cascadePrompt').attr('data-reportID');
	 		   cascadepromptID=[];
			   cascadepromptVal=[];
			   cascadepromptStatus=[];
			   cascadepromptScript=[];
			   cascadepromptSortOrder=[];
			   cascadepromptPlaceOrder=[];
			   var promptOrder = parseInt("0");
			   
			   if($('.popupTreeArea').length>0){
				   var treePromptId	= $(".popupTreeArea > div:last-child").attr('id');  
			       var treeNode = $("#"+treePromptId).fancytree("getActiveNode");
			       if(stringHasValue(treeNode)){
				       cascadepromptID.push(treePromptId);
				       cascadepromptVal.push(treeNode.data.field1);
				       cascadepromptStatus.push(treeNode.data.promptcascade);
				       cascadepromptScript.push(treeNode.data.promptscript);
				       cascadepromptSortOrder.push(treeNode.data.promptsortorder);
			  		   cascadepromptPlaceOrder.push(treeNode.data.promptorder);
				       promptsLength =promptsLength-1;
			       }else{
			    	  cascadepromptID.push("");
				       cascadepromptVal.push("");
				       cascadepromptStatus.push("");
				       cascadepromptScript.push("");
				       cascadepromptSortOrder.push("");
			  		   cascadepromptPlaceOrder.push("");
			       }
			   }
			   var noOfprompts = $("#rept_bottom_right .reptPromtRow").length;
			   
			   pIDs=[];
			   pIDCls=[];
				   $(".reptPromtRow select").each(function(i){ //get prompt positions
				  		var dataAttr = $(this).attr("id");
				  			cascadepromptID.push(dataAttr);
				 		var dataAttrVal = $(this).val();
				 			cascadepromptVal.push(dataAttrVal);
				 		var dataAttrOrder = $(this).attr("data-promptsortorder");
				 			cascadepromptSortOrder.push(dataAttrOrder);
				 		var dataAttrStat = $(this).attr("data-promptcascade");
				  			cascadepromptStatus.push(dataAttrStat);
				  			if($('.popupTreeArea').length>0){
							  	promptOrder =parseInt(i)+2;
				  			}else{
							  	promptOrder =parseInt(i)+1;
				  			}
				  			cascadepromptPlaceOrder.push(promptOrder);
					 	var dataAttrScr = $(this).attr("data-promptscript");
						    cascadepromptScript.push(dataAttrScr);
						    if(dataAttrStat ==true || dataAttrStat =="true"){
						    	pIDs.push(dataAttr);
						    	pIDCls.push($(this).attr("class"));
						    }
					});
				   fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req2 = $.ajax({ 
						url: 'CascadePromptData.html',
			 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 		 	async:false,
			 		 	data: { currentPosition:currentPosition, currentId:currentId, promptsLength: promptsLength, reportId:reportId,cascadepromptPlaceOrder:cascadepromptPlaceOrder, cascadepromptSortOrder:cascadepromptSortOrder, cascadepromptScript: cascadepromptScript, cascadepromptStatus: cascadepromptStatus, cascadepromptID: cascadepromptID ,cascadepromptVal:cascadepromptVal},
			 		 	beforeSend:function(){
				 		 	showProgressBar();
				 		},complete:function(){
					 		hideProgressBar();
					 	},success: function(output1, status, xhr) {
				  			if(output1!="" && output1!="0" && output1.trim()!=""){
				  				var el = document.createElement( 'div' );
				  					el.innerHTML = output1;
				  				var datalength=	$(el).find("div").length;
				  				for(var h=0;h<datalength;h++){
				  					var divId=$(el).find("div:eq("+h+")").attr('id');
				  					var cls=$('#'+divId).attr('class');
				  					var prId= divId;	
						  			var prCls=cls;
							  		$("#"+divId+"").empty();		 
					  			 	$("#"+divId+"").append($(el).find("div#"+divId+"").html());
					  			 	$("#"+divId+">option:eq(0)").attr('selected', true);
					  			 	$("#"+divId+"").removeAttr("disabled");
					  			 	$("#"+divId+"").trigger("liszt:updated");
				  				}
					  		 }
				 		},error: function (response, status, xhr) {
					    		$.msgBox({
									title:msgTitle,
								    content:"Report Prompts - Procedure Issue.",
								    type:"error",
								    afterClose: function() { hideProgressBar(); }
								});
				 		}
			 		}); 
				   return;
	 		}    
	  	 /* Cascade Prompt -  End*/ 	
}
function parseHTML(html) {
    var el = document.createElement("div");
    el.innerHTML = html;

    return el.childNodes;
}

var nodes = parseHTML("<span>Text</span>");
function remove_duplicates(arr) {
    var obj = {};
    var ret_arr = [];
    for (var i = 0; i < arr.length; i++) {
        obj[arr[i]] = true;
    }
    for (var key in obj) {
        ret_arr.push(key);
    }
    return ret_arr;
}
$(".reptPromtRow > #bx1 > input").focus(function() {
	var ElementID2 = this.id;
	if(ElementID2 !='textInputTCmb' && ElementID2 !='PR059'){
		var TextVal2 = $(".reptPromtRow > #bx1 > input#"+ElementID2+"").val();
		if(TextVal2.length > 0){
			TextVal2 = TextVal2.replace(/\,/g,"");
			$(".reptPromtRow > #bx1 > input#"+ElementID2+"").val(TextVal2);
			return false;
	 	}
 	}
});

function fnChosenConfig(){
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
} 

function pr050TextInputHandler(promptsTemp,field1){
	 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req2 = $.ajax({ 
			url: 'ComboPromptData.html',
 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	async:false,
 		 	data: { promptId: promptsTemp.promptId, promptScript: promptsTemp.promptScript, field1:field1},
 		 	beforeSend:function(){
 	 		 	showProgressBar();
 		 	},complete:function(){
 	 		 	hideProgressBar();
 		 	},success: function(output1) {
	  			if(output1!="" && output1!="0"){
	  			    sessionStorage.setItem("popup",output1);
	  				$("#"+promptsTemp.promptId+"").empty();		 
	  			 	$("#"+promptsTemp.promptId+"").append(output1);
	  			 	$("#"+promptsTemp.promptId+"").removeAttr("disabled");
	  			 	$("#input_"+promptsTemp.promptId+"").removeAttr("disabled");
	  			 	$("#button_"+promptsTemp.promptId+"").removeAttr("disabled");
	  			 	$("#button_"+promptsTemp.promptId+"").removeClass("ui-button-disabled ui-state-disabled");
	  			}
 		 	}
	 });
 }

function treePromptClickHandler(event,data,checkData,post){
 	var treeObj = true;
 	try {
 	   data.node.hasChildren();
 	}catch(err) {
 	    treeObj = false;
 	} 
 	if(treeObj  && data.node.hasChildren() == true){
		var field1 = data.node.data.field1;
		var tempVal=field1.split("-");
		var countryLeBook= tempVal[1]+"-"+tempVal[2];
		var queryString='';
		
			queryString=queryString+'&countryId='+countryLeBook;
			
			fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req2 = $.ajax({ 
				url: 'BusinessPromptData.html?'+queryString,
	 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 		 	async:false,
	 		 	data: {countryId:countryLeBook},
	 		 	beforeSend:function(){
	 	 		 	showProgressBar();
	 	 		},complete:function(){
	 	 	 		hideProgressBar();
	 	 	 	},success: function(output1) {
		  		   if(output1!="" && output1!="0"){
			  		  if(stringHasValue(output1.trim())){
				  		 if($('#PR083').attr('data-promptstring') == "Day"){
				  		 	var val=output1.trim();
				  			var length =$("select#PR083").find("[value='" + val + "']").length;
				  				if(length > 0){
				  					$("#input_PR083").val(output1.trim());
				  					$("select#PR083").find("[value='" + val + "']").attr('selected', true);
				  				}
				  			}
			  			}
		  			}
	 		 	}
 	    }); 
    } 
 	//Below script is only for NIC Bank
    if(treeObj  && data.node.hasChildren() == false){
		if($('#input_PR084')){
			$('#input_PR084').removeAttr('disabled');
			$('#button_PR084').removeClass("disabled");
		}
 	}else{
		if($('#input_PR084')){
			var comboEl = "PR084";
       		$(function() {
           		$('#PR084').removeAttr('selected');
				$("#PR084 > option:eq(1)").attr('selected',true);
       		});
	       	if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0){
				if(data.node.getLevel !== undefined){
	       			if(data.node.getLevel() =="1" || data.node.getLevel() == 1){
	    				$('#input_PR084').attr("disabled","disabled");
	    				$('#button_PR084').addClass("disabled");
	       			}else{
	    				$('#input_PR084').removeAttr('disabled');
	    				$('#button_PR084').removeClass("disabled");
					}
				}
	       	}
		}
 	}
 	var promptsTemp = "";
 	var dblPromptID1 = "";
 	var dblPromptID2 = "";

 	chkEnableOk();
	/*Cascade Prompt -  Start*/
 	if(!stringHasValue(checkData)){
		  var node = $("#tree").fancytree("getActiveNode");
		  if(stringHasValue(node) && stringHasValue(data)){
			  checkData=data.node.data.promptid;
		  }
	}
	cascadePromptDataPopulation(checkData,post);
  	/* Cascade Prompt -  End*/
  	
  	
 	promptsTemp = getDependentPrompts(data.node.data.promptid);
 	for(var i=0;i<promptsTemp.length;i++){
 		if(promptsTemp[i].promptId=='PR050'){
 			if($('#textInputTCmb').val().length >=4){
 				var field1 = data.node.data.field1 +"!|#"+ $('#textInputTCmb').val();
 				pr050TextInputHandler(promptsTemp[i],field1);
 			}
 		}else if(promptsTemp[i].promptType=='COMBO'){ 		
 			 if(promptsTemp[i].dependentPromptId != null && promptsTemp[i].dependentPromptId !="" && promptsTemp[i].dependentPromptId !="undefined"){
 				if(promptsTemp[i].dependentPromptId.indexOf(",") >= 0){ 
 					 var dptPromptIDArray = promptsTemp[i].dependentPromptId.split(',');
 					  for(var j = 0; j < dptPromptIDArray.length; j++) {
 						 dptPromptIDArray[j] = dptPromptIDArray[j].replace(/^\s*/, "").replace(/\s*$/, "");
 						 if(dptPromptIDArray[j] != null && dptPromptIDArray[j] !="" && dptPromptIDArray[j] !="undefined"){ 
 							 if(j == 0){
 								 dblPromptID1 = dptPromptIDArray[j];
 							 }else if(j == 1){
 								 dblPromptID2 = dptPromptIDArray[j];
 							 }
 						}	 
 					 } 
 				 }
 			} 
	 		if(dblPromptID1 != null && dblPromptID1 !="" && dblPromptID1 !="undefined"){
	 			var dblPromptValue1 = "";
	 			var dblPromptValue2 = "";
	 				dblPromptValue1 = $("#promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > #bx2 input#input_"+dblPromptID1+"").val();
	 				dblPromptValue2 = $("#promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > #bx2 input#input_"+dblPromptID2+"").val();
	 			 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req2 = $.ajax({ 
	 					url: 'ComboPromptData.html',
			 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 		 	async:false,
			 		 	data: {promptId: promptsTemp[i].promptId, promptScript: promptsTemp[i].promptScript, field1:dblPromptValue1, field2:dblPromptValue2},
			 		 	beforeSend:function(){
				 		 	showProgressBar();
				 		},complete:function(){
					 		hideProgressBar();
					 	},success: function(output1) {
				  			if(output1!="" && output1!="0"){
	 				  			sessionStorage.setItem("popup",output1);
				  				$("#"+promptsTemp[i].promptId+"").empty();		 
				  			 	$("#"+promptsTemp[i].promptId+"").append(output1);
				  			 	$("#"+promptsTemp[i].promptId+">option:eq(0)").attr('selected', true);
				  			 	$("#"+promptsTemp[i].promptId+"").removeAttr("disabled");
				  			 	$("#input_"+promptsTemp[i].promptId+"").removeAttr("disabled");
				  			 	$("#input_"+promptsTemp[i].promptId+"").val($("#"+promptsTemp[i].promptId+">option:eq(0)").text());
				  			 	$("#button_"+promptsTemp[i].promptId+"").removeAttr("disabled");
				  			 	$("#button_"+promptsTemp[i].promptId+"").removeClass("ui-button-disabled ui-state-disabled");
				  			 	$("#button_"+promptsTemp[i].promptId+"").removeClass("disabled");
	 				  		 }
	 			 		}
	 		 		});
	 		}else{
	 			 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req2 = $.ajax({ 
	 				url: 'ComboPromptData.html',
		 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 		 	async:false,
		 		 	data: { promptId: promptsTemp[i].promptId, promptScript: promptsTemp[i].promptScript, field1:data.node.data.field1},
		 		 	beforeSend:function(){
			 		 	showProgressBar();
			 		},complete:function(){
				 		hideProgressBar();
				 	},success: function(output1) {
			  			if(output1!="" && output1!="0"){
			  				sessionStorage.setItem("popup",output1);
			  				$("#"+promptsTemp[i].promptId+"").empty();		 
			  			 	$("#"+promptsTemp[i].promptId+"").append(output1);
			  			 	$("#"+promptsTemp[i].promptId+">option:eq(0)").attr('selected', true);
			  			 	$("#"+promptsTemp[i].promptId+"").removeAttr("disabled");
			  			 	$("#input_"+promptsTemp[i].promptId+"").removeAttr("disabled");
			  			 	$("#input_"+promptsTemp[i].promptId+"").val($("#"+promptsTemp[i].promptId+">option:eq(0)").text());
			  			 	$("#button_"+promptsTemp[i].promptId+"").removeAttr("disabled");
			  			 	$("#button_"+promptsTemp[i].promptId+"").removeClass("ui-button-disabled ui-state-disabled");
			  			 	$("#button_"+promptsTemp[i].promptId+"").removeClass("disabled");
			  			}
		 		    }
	 		 	}); 
	 		}
 		}else{
 			if(promptsTemp[i].promptType=="RANGE"){
 				$('#textBoxFrom'+promptsTemp[i].promptId).removeAttr('disabled');
 				$('#textBoxTo'+promptsTemp[i].promptId).removeAttr('disabled');
 			}else{
 				$('#'+promptsTemp[i].promptId).removeAttr('disabled');
 			}	
 		}	
   	}
 }
function setIpWidth(){
 	if($(".promptPopupWindow").is(":visible")==true){
 			//widh=$(".custom-combobox input").width() + $(".custom-combobox a").width();
 			//$("#bx1 input[type=text],.ui-autocomplete").width(widh);
	}
}

function dblVCClickHandler(event, data){
    if (data.node.hasChildren() == false){
    		var reportId = data.node.data.reportid;
    		var reportTitle = data.node.data.reporttitle;
    		var reportDesc = data.node.data.reportdesc;
    		var queryXml = data.node.data.queryxml;
    		var conditionalFormatting = data.node.data.conditionalxml;
    		var callOkWithOutPrompt = false;
    		var queryString='';
    			queryString=queryString+'&reportId='+reportId;
    			queryString=queryString+'&queryXml='+queryXml;
    			queryString=queryString+'&conditionalFormatting='+conditionalFormatting;
    			queryString=queryString+'&reportTitle='+reportTitle;
    			queryString=queryString+'&reportDescription='+reportDesc;
    		    if(ajx_req1){
    		    	ajx_req1.abort();
    		   	}
    		   	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getVcGencreatePrompts.html',
    			 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
    			 	  data:queryString,
    			 	  beforeSend: function (){
    		      			showProgressBar();
    		   	 	  },complete: function (){
    		   	 		  if(callOkWithOutPrompt){
    		   	 			  fnOkClickVCWithNoPrompts(reportId);
    		   	 		  }else{
    		   	 			if($('.msgBoxBackGround').length==0){
     			   	           $('#lightcontentQueryPropmtPop').fadeIn("fast");
     			   	 			var mainDivH = $("#lightcontentQueryPropmtPop").height();
     			   	 			var mainWH = $("#lightcontentQueryPropmtPop .wowwindow-controlbarQuery").height();
     		   	 	  			$("#lightcontentQueryPropmtPop .slidingDivQueryPromptPop").height(mainDivH-mainWH);
     		
     			   	 	  	    var slidingDivHgt = $("#lightcontentQueryPropmtPop .slidingDivQueryPromptPop").outerHeight();
     			   	 	  		var footHeight = $("#lightcontentQueryPropmtPop #rept_footer").outerHeight();
     		   	   	 	  		
     			   	 	  		$("#lightcontentQueryPropmtPop #rept_popup").height(slidingDivHgt - footHeight -20);
     			   	 	  		
     			   	 	  		var headHgt = $("#lightcontentQueryPropmtPop #rept_top").outerHeight();
     			   	 	  		
     			   	 	  		$("#lightcontentQueryPropmtPop #rept_bottom").height($("#lightcontentQueryPropmtPop #rept_popup").outerHeight() - headHgt -20);
     			   	 	  		
     			   	 	  		var bottomHgt = $("#lightcontentQueryPropmtPop #rept_bottom").height();
     			   	 	  		var popup_tree_header_hgt = $("#popup_tree_header").height();
     			   	 	  		if($('.popupTreeArea').length>0){
     			   	 	  			var headerTop = $("#lightcontentQueryPropmtPop .popupTreeArea").position().top;
     				   	 	  		$("#lightcontentQueryPropmtPop .popupTreeArea").height(bottomHgt-(popup_tree_header_hgt + headerTop));
     			   	 	  		}
     			   	 	    }
    		   	 			$('body').append('<div id="commonOverlay" style="z-index:23 !important;opacity:0.7"></div>');
    		   	 			hideProgressBar();
    		   	 		  }
    		  	  	  },success: function(output) {
    		  	  		if(output!="" && output!="0"){
    		   			 	 var el = document.createElement( 'div' );
    		   	             el.innerHTML = output;
    		   	             var errorCode = $(el).find('#htxtErrorCode').val();
    		   	             if(errorCode=="404"){
    		   	            	callOkWithOutPrompt=true;
    		   	            	$('#lightcontentQueryPropmtPop').html(output);
    		   	             }else{
       		   	             	$('#lightcontentQueryPropmtPop').html(output);
    		   	             }
    		   		      }
    		 			}
    			  });
    }
 }
function fnOkClickVCWithNoPrompts(reportId){
	hashArr = [];
	hashValArr = [];
	hashDisplayValArr = [];
	promptsLabels = [];
	promptsValue = [];
	longestDivArr = [];
	reportStyle = []; 
	reportTitle1 = []; 
	reportType = [];
	reportSubReportId = [];
	reportSubReportTabId = [];
	reportPanelTitleOption = [];
	reportPanelBorderOption = [];
	reportPanelTitleColor = [];
	
	ajx_req1 = $.ajax({
		url: 'vcReportGeneration.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: {reportId:reportId,scalingFactorValue:"1"},
		cache: false,
		beforeSend: function (){
			showProgressBar(); 
			if($('.slidingDivReportGenPop #txtreportId').length>0){
				$('.grid-stack').html('');
			}
		},complete: function (output){
			setTimeout(function(){
				if($('#frmVrdReportDesign .grid-stack-item').length>0){
					if(reportStyle.length==1){
						if(reportType[0] == 'L'){
							$('#frmVrdReportDesign #btnExl').css('display','block');
							$('#frmVrdReportDesign #btnPdf').css('display','block');
							$('#frmVrdReportDesign #btnCsv').css('display','block');
							
							$('#frmVrdReportDesign #btnExl').attr('onclick','fnExport("'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Excel","'+0+'")');
							$('#frmVrdReportDesign #btnPdf').attr('onclick','fnExport("'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Pdf","'+0+'")');
							$('#frmVrdReportDesign #btnCsv').attr('onclick','fnExport("'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Csv","'+0+'")');
						}else if(reportType[0] == 'C'){
							$('#frmVrdReportDesign #btnPdf').css('display','block');
							$('#frmVrdReportDesign #btnPdf').attr('onclick','fnExport("'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Pdf","'+0+'")');
						}						
					}else{
						$('#frmVrdReportDesign #btnPdfWholePage').css('display','block');
					}
					for(var k=0; k<reportStyle.length; k++){
						if(stringHasValue(reportStyle[k])){
							var repStsData=reportStyle[k].split(";");
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').attr('data-gs-height',repStsData[0].replace("height:",""));
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').attr('data-gs-y',repStsData[1].replace("left:",""));
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').attr('data-gs-x',repStsData[2].replace("top:",""));
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').attr('data-gs-width',repStsData[3].replace("width:",""));
						}
						$('#frmVrdReportDesign .grid-stack-item:eq('+k+') .headLeft .head span').text(reportTitle1[k]);
						/*if(reportType[k] != 'C'){
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+') #btnExl').css('display','block');
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+') #btnPdf').css('display','block');
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+') #btnCsv').css('display','block');
							
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+') #btnExl').attr('onclick','fnExport("'+reportId+'","'+reportSubReportId[k]+'","'+reportType[k]+'", "Excel","'+k+'")');
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+') #btnPdf').attr('onclick','fnExport("'+reportId+'","'+reportSubReportId[k]+'","'+reportType[k]+'", "Pdf","'+k+'")');
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+') #btnCsv').attr('onclick','fnExport("'+reportId+'","'+reportSubReportId[k]+'","'+reportType[k]+'", "Csv","'+k+'")');
						}else{
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+') #btnPdf').css('display','block');
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+') #btnPdf').attr('onclick','fnExport("'+reportId+'","'+reportSubReportId[k]+'","'+reportType[k]+'", "Pdf","'+k+'")');
						}*/
						$('#frmVrdReportDesign .grid-stack:eq('+k+')').show();
						VcListdataDisplay(reportSubReportId[k], k, reportSubReportTabId[k]);
						var dataStyle= reportStyle[k];
						dataStyle =dataStyle.replace("height:","");
						var dat= dataStyle.split("px;");
						var panHgt = $('#frmVrdReportDesign .grid-stack-item:eq('+k+')').height();
						var panTitleHgt = $('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".grid-panel-title").height();
					    var panelItemh=panHgt-28-2;
					    if(typeof reportPanelTitleOption[k]!=='undefined'){
							if(reportPanelTitleOption[k]!='true'){
								$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".grid-panel-title").hide();
							    $('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea').height(panHgt-2);
						    	$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".reportContentArea").css({"margin-top":"0"});
						    	$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".grid-stack-item-content").css({"border":"none"});
							}else{
								$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".grid-panel-title").show();
								
								$('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea').height(panelItemh);
						    	$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".reportContentArea").css({"margin-top":"28px", "border": "1px solid #004e78;"});
							}
						}
					    if(typeof reportPanelBorderOption[k]!=='undefined'){
							if(reportPanelBorderOption[k]=='true'){
							    $('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea').css({"border":"none !important"});
							}
						}
					    if(typeof reportPanelTitleColor[k]!=='undefined'){
						   $('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea th').css({"background-color":reportPanelTitleColor[k]+" !important"});
						}
					}
			   }
			   $('#lightcontentReportGenPop .wowwindow-titleQuery').text($('.reportTitle').text());
		   	   $("#lightcontentReportGenPop").show();
			   $("#frmVrdReportDesign .reportContentArea").each(function(i){
				var $this = $(this);
					if(i<3){
					    if($('#VcListgridtableID').is('top')){
							var tableOffset = $(this).find("#VcListgridtableID").offset().top;
						}
						var tableHeadHeight = $(this).find("#VcListgridtableID > thead").height();
						var $header = $(this).find("#VcListgridtableID > thead").clone();
						var $headerWidth = $(this).find("#VcListgridtableID > thead").width();
						var $fixedHeader = $(this).find(".header-fixed").append($header);
						$(this).find(".display thead th").each(function(j){
							var thisWidth = $(this).outerWidth(true);
							$this.find(".header-fixed th").eq(j).outerWidth(thisWidth);
						});
					}
				});
				$("#lightcontentReportGenPop").css("visibility", "visible");
				$("#frmVrdReportDesign .reportContentArea").bind("scroll", function(e) {
				    var offset = $(this).scrollTop();
				    var left = $(this).scrollLeft();
				    var thisWidth = $(this).width();
				    var thisHgt = $(this).height()
				    var thisTblHgt = $(this).find("#VcListgridtableID").height();
				    if (offset >= 25 && $(this).find(".header-fixed").is(":hidden")) {
					    if(thisHgt<thisTblHgt){
			          		$(this).find(".header-fixed-hold").width(thisWidth-17);
			          	}else{
				    		$(this).find(".header-fixed-hold").width(thisWidth-1);
				    	}
				    	$(this).find(".header-fixed").width($(this).find("#VcListgridtableID > thead").width()+1);
				        $(this).find(".header-fixed-hold").show();
				    }
				    else if (offset < 25) {
				        $(this).find(".header-fixed-hold").hide();
				    }
	          		$(this).find(".header-fixed-hold").scrollLeft(left);
				});
				
				var lblmaxWdt=0;
				var contmaxWdt=0;
				$(".lbl").each(function(){
					var thisWdt1=Math.ceil($(this).outerWidth(true)+2);
					if(lblmaxWdt<thisWdt1){
						lblmaxWdt=thisWdt1;
					}
				});				
				$(".cont").each(function(){
					var thisWdt=Math.ceil($(this).outerWidth(true)+2);
					if(contmaxWdt<thisWdt){
						contmaxWdt=thisWdt;
					}
				});
				var gridCellWd = contmaxWdt + lblmaxWdt;
				$(".promptDetails").width(gridCellWd);
				var promptDetailsWd = $(".promptDetails").outerWidth();
				var promptDetailsLength = $(".promptDetails").length;
				if(promptDetailsLength>=3){
					$(".promptRowL").width(promptDetailsWd*3);
				}else{
					$(".promptRowL").width(promptDetailsWd*promptDetailsLength);
				}
				$("#reptTableHeader .promptRowL").css({"margin":"0 auto"});
				$("#reptTableHeader .promptDetails").css({ "clear":"both", "float":"none", "margin-left":"-4px"});
				var reportGenPopHgt = $("#lightcontentReportGenPop .slidingDivReportGenPop").outerHeight();
				var headHgt = $("#lightcontentReportGenPop .repGenPromptHead").height();
				var exportSecHgt = $("#lightcontentReportGenPop .exportButtonsHbox").outerHeight();
				var finalPanelHgt = reportGenPopHgt -(headHgt+exportSecHgt);
				var marPadHgt = 70;
				$("#lightcontentReportGenPop .panelFluid").height(finalPanelHgt-marPadHgt);
				$("#lightcontentReportGenPop .exportButtonsHbox").css({"height":"33px"});
				hideProgressBar();
				fnMergeGridTables();
				$(".grid-panel-title").each(function(){
					var thisWidth = $(this).parent().width();
					$(this).outerWidth(thisWidth);
				});
			},2000);
			
		},success: function (output){
			if(output!="" && output!="0"){
				var el = document.createElement( 'div' );
				el.innerHTML = output;
				var mainLayoutVal =$(el).find('#hTxtMainLayout').val();
				reportId = $(el).find('#txtreportId').val();
				reportTitle = $(el).find('#txtpageTitle').val();
				
				$(".repGenPromptHead").html($(el).find('.repGenPromptHead').html());
				$(".exportButtonsHbox").html($(el).find('.exportButtonsHbox').html());
				$("#txtCnt").html($(el).find('#txtCnt').html());
					
    			if(stringHasValue(mainLayoutVal)){
				    var xml="<Container>"+mainLayoutVal+"</Container>";
					var parser = new DOMParser();
					var xmlDoc = parser.parseFromString(xml,"text/xml");
					var x = xmlDoc.getElementsByTagName("reportContent");
					for (var i = 0; i <x.length; i++) {
					  	for (var k = 0; k <x[i].childNodes.length; k++) {
						  	var nodeName =x[0].childNodes[k].nodeName;
							if(nodeName=="style"){
								reportStyle.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="type"){
								reportType.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="text"){
								reportTitle1.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="subReportId"){
								reportSubReportId.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="tab"){
								reportSubReportTabId.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="titleOption"){
								reportPanelTitleOption.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="borderOption"){
								reportPanelBorderOption.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="titleColor"){
								reportPanelTitleColor.push(x[i].childNodes[k].textContent);
							}
						}
						$('#addNewWidget').trigger('click');
					}	
				}
			}
		}
	});
}

function fnDataTableRegulitoryReport(){
	    if(document.getElementById('hiddLabelRowCount')){
		    if(document.getElementById('hiddLabelRowCount').value == 2){
		    	reptTableVar = $('#reptTable'+ajaxData1.reportData.reportId+'').dataTable({
       		    "scrollX": "100%",
       			"scrollY":""+$("div#"+ajaxData1.reportData.reportId+">div.viewRept_bottom").height()-50+"px",
                "scrollCollapse": true,
                "paging": false,
                "searching": false,
                "destroy": true,
        		"info": false,
        		"ordering": false
       		});
  		 }else if(document.getElementById('hiddLabelRowCount').value >= 3){
  			reptTableVar = $('#reptTable'+ajaxData1.reportData.reportId+'').dataTable({
       		    "scrollX": "100%",
       			"scrollY":""+$("div#"+ajaxData1.reportData.reportId+">div.viewRept_bottom").height()-75+"px",
                "scrollCollapse": true,
                "paging": false,
                "searching": false,
                "destroy": true,
        		"info": false,
        		"ordering": false
       		});
	  	 }
		 }else{
			reptTableVar = $('#reptTable'+ajaxData1.reportData.reportId+'').dataTable({
   		    "scrollX": "100%",
   			"scrollY":""+$("div#"+ajaxData1.reportData.reportId+">div.viewRept_bottom").height()-22+"px",
            "scrollCollapse": true,
            "paging": false,
            "searching": false,
            "destroy": true,
    		"info": false,
    		"ordering": false
   		});
   }
	  	reptTableVar.fnAdjustColumnSizing(false);
		var tblWidthBigg  = ""; 
		var tblHeightBigg  = "";
		var tblHeightDefVar  = ""; 
		setTimeout(function () { 
		  	var TableOuterDivWidth = $('#reptTableOuter').width();
  		var layerWidth=$('.viewRept_bottom').width();
  		var layerHeight=$('.viewRept_bottom').height();
  		var iColumnsL = reptTableVar.fnSettings().aoColumns.length;
	 	if(iColumnsL >0){
	 		var TotalTblWidth=0;
	 		for(var k=1;k<=iColumnsL;k++){
				 var MaxTdTextVal = 0;
				 $('#reptTable'+ajaxData1.reportData.reportId+' tr > :nth-child('+k+')').each(function(){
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
	 	if(TotalTblWidth < layerWidth){
	 		 //if(GetIEVersion() > 0){
	 		//	 TotalTblWidth=TotalTblWidth+18;
	 		//	 $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width',TotalTblWidth+ "px");
			//	 $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width()+2+ "px");
	 		// }else{
	 			 $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width',TotalTblWidth+ "px");
				 $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width()+2+ "px");
	 		// }
		   	   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width',TotalTblWidth + "px");
			   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('float','left');
			   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',TotalTblWidth + "px");
			   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',TotalTblWidth + "px");
			   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',TotalTblWidth + "px");
			   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width() + "px");
			   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()+ "px");
		 }else{
			 tblWidthBigg ="Y";
		 }
		 var tblBodyContentHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').height();
		 var tblHeaderContentHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
		 var curTblBodyHeight = (layerHeight - 20) - tblHeaderContentHeight;
		 if(curTblBodyHeight < tblBodyContentHeight){
			   tblHeightBigg = "Y";
			   var TblHeightDeff = tblBodyContentHeight - curTblBodyHeight;
			   if(TblHeightDeff <= 10){
				   tblHeightDefVar ="Deff";
				}
		 }
		},200);
		setTimeout(function (){ 
			reptTableVar.fnAdjustColumnSizing(false);
		},400); 
		 setTimeout(function (){
			 if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
  			var FinalWidthSet = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width();
				FinalWidthSet = FinalWidthSet+18;
				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width',FinalWidthSet + "px");
			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width()+2+ "px");
			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width() + "px");
  		}else{
  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+ "px !important");
	  		}
			reptTableVar.fnAdjustColumnSizing();
		},600); 
		setTimeout(function (){ 
			reptTableVar.fnAdjustColumnSizing(false);
  			if(tblWidthBigg != "Y"){
	  			if($('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+2 > $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()){
	  				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
				   	   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width','auto');
					   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
					   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
					   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width','auto');
					   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
					   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width','auto');
					   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
			  	 }
		  	 }
  			if( tblHeightBigg != "Y"){
  				console.log("EEEE");
  			    $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height','auto'); 
		  	}

			if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
				var tblHedrHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
				var MaindivHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().parent().height();
				var FixedBodyHeight = MaindivHeight - tblHedrHeight -5;
			    $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',FixedBodyHeight+"px");
			    if(tblHeightDefVar =="Deff"){
			    	 $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').height()+"px");
				}
		  	}else if(tblHeightBigg == "Y" && tblWidthBigg == "Y"){
				var tblHedrHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
				var MaindivHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().parent().height();
				var FixedBodyHeight = MaindivHeight - tblHedrHeight -5;
			    $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',FixedBodyHeight+"px");
		  	}
			if(tblWidthBigg == "Y"){
		  		 new $.fn.dataTable.FixedColumns( reptTableVar, {
		                leftColumns: ajaxData1.reportData.labelColCount
		            });
		  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper').height()-1+"px");
		  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').height()-1+"px");     
	  		}
			            
		}, 700); 

		setTimeout(function (){ 
			reptTableVar.fnAdjustColumnSizing(false);
			if(tblWidthBigg != "Y"){
  			if($('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+2 > $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()){
  				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
			   	   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width','auto');
				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width','auto');
				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width','auto');
				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
		  	 }
	  	   }
  			if(tblHeightBigg != "Y"){
  				console.log("RRR");
  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height','auto');
		  	}
			if(tblHeightBigg == "Y"){
		  	  if($("div#Above1000rows").length>0 && tblWidthBigg != "Y"){
		  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody').height()-25+"px");
			  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').height()-25+"px");
			  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper').height()-25+"px");     
		  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
		  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
		  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner table').css('width','auto');
		       }else if($("div#Above1000rows").length>0 && tblWidthBigg == "Y"){
		  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody').height()-25+"px");
			  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').height()-25+"px");
			  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper').height()-25+"px");     
		       }
	  	   }

			if(tblHeightBigg == "Y" && tblWidthBigg == "Y"){
	  			reptTableVar.fnAdjustColumnSizing(false);
			}else if(tblHeightBigg != "Y" && tblWidthBigg == "Y"){
	  			reptTableVar.fnAdjustColumnSizing(false);
			}else if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
				 reptTableVar.fnAdjustColumnSizing(false);
				 layerWidth = $('.viewRept_bottom').width();
                 var TotalTblWidthPer = (90/100)*layerWidth;
                 TotalTblWidth = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width();

                 if(GetIEVersion() > 0 && TotalTblWidth < TotalTblWidthPer && tblWidthBigg != "Y"){
			 			TotalTblWidth=TotalTblWidth+14;
			 			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width',TotalTblWidth+ "px");
					$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width()+"px");
					$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()+"px");
					$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll  > .dataTables_scrollBody').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()+ "px");
					$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll  > .dataTables_scrollBody > table').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()-18+ "px");
					$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll  > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()-18+ "px");
					$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll  > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()-18+ "px");
			 		} 
			}
		}, 800);
} 