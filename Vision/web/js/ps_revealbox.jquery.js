/*!
 * PS_RevealBox
 * custom draggable/slidable/html lightbox
 * 
 * Author:		PStevenson
 * Author URL:	P-Stevenson.com
 * Copyright:	Copyright (c) 2012 PStevenson
 * License:		http://www.opensource.org/licenses/mit-license.php
 */

(function($){
$.fn.ps_revealbox = function(options){ 
	
	$.fn.ps_revealbox.defaultOptions={
		introType		: 'fade', // fade or slide
		introDirection	: 'top', // 'top', 'bottom', 'left', 'right'
		introSpeed		: 750,
		introEase		: 'easeInOutSine',
		bgOpacity		: 0.50,
		bgClickClose	: true,
		bgSlideDelay	: 0, // time delay for content after BG slides onto screen
		
		dragOn			: false,
		dragHandle		: false, //if false, whole box is draggable
		
		flipOn			: false,
		flipSpeed		: 350,
		flipEase		: 'easeInOutSine',
		
		introFinished	: function(){}
		}
	options = $.extend({}, $.fn.ps_revealbox.defaultOptions, options);
	
	$('html, body').css({'height':'100%'}); // fix html and body height so that the draggable 'containment' works correctly in all browsers
	
	this.each(function(index){
		var ps_item = $(this);
		var ps_open = false;
		var ps_open_active = false;
		
		ps_item.click(function(){
			ps_open_active = true;
			
			//LOGIC
			function CenterItem(theItem){
				var winWidth=$(window).width();
				var winHeight=$(window).height();
				var windowCenter=winWidth/2;
				var itemCenter=$(theItem).width()/2;
				var theCenter=windowCenter-itemCenter;
				var windowMiddle=winHeight/2;
				var itemMiddle=$(theItem).height()/2;
				var theMiddle=windowMiddle-itemMiddle;
				if(winWidth>$(theItem).width()){$(theItem).css('left',theCenter);}
				else{$(theItem).css('left','0');}
				if(winHeight>$(theItem).height()){$(theItem).css('top',theMiddle);}
				else{$(theItem).css('top','0');}
				}//END CNETER
				
			//make sure not open
			if(ps_open==false){
				
				///////////////////
				// INITIAL SETUP //
				///////////////////
				
				var ps_link = ps_item.attr('href'); // get link
				var ps_orgin_id = $(ps_link); // set original link name
				var ps_link_trunc = ps_link.replace('#', ''); // find link's matching element on page
				
				var ps_check_anim = '#ps_'+ps_link_trunc;
				if($(ps_check_anim).length==0){//make sure object called isn't already open
					ps_open = true;
					
					//CREATE flip box
					$('body').append('<div class="ps_flipBox" id="ps_'+ps_link_trunc+'"><div class="ps_flipBox_fixed_top" style="position:fixed;top:0;"></div></div>');
					var ps_flipBox = '#ps_'+ps_link_trunc; ps_flipBox = $(ps_flipBox);
					var ps_flipBox_fixed_top = ps_flipBox.children('.ps_flipBox_fixed_top');
					ps_flipBox.css({'position':'fixed','display':'block','opacity':'0'});
					//CREATE wrapper area
					ps_flipBox.append('<div class="ps_wrapArea"></div').children('.ps_wrapArea').css({'height':'100%','width':'100%','overflow':'hidden'});;
					ps_flipBox.children('.ps_wrapArea').append('<div class="ps_wrap"></div').children('.ps_wrap').css({'height':'100%','width':'100%'});
					var ps_flipBox_wrap = ps_flipBox.children('.ps_wrapArea').children('.ps_wrap');
					
					//ADD content areas
					ps_flipBox_wrap.append('<div class="ps_cont01"></div>');
					if(options.flipOn==true){ps_flipBox_wrap.append('<div class="ps_cont02"></div>');}
					
					var ps_cont01 = ps_flipBox_wrap.children('.ps_cont01');
					var ps_cont02 = ''; if(options.flipOn==true){ps_cont02 = ps_flipBox_wrap.children('.ps_cont02');}
					ps_cont01.css({'float':'left'});
					if(options.flipOn==true){ps_cont02.css({'float':'left'});}
					//ADD content to their relative areas
					var ps_visCont = ps_orgin_id.children('.visContent');
					var ps_hidCont = ''; if(options.flipOn==true){ps_hidCont = ps_orgin_id.children('.hidContent');}
					ps_cont01.html(ps_orgin_id.children('.visContent').html());
					if(options.flipOn==true){ps_cont02.html(ps_hidCont.html());}
					//Correct flip box widths
					if(options.flipOn==true){ps_flipBox_wrap.css({'width':ps_cont01.width()+ps_cont02.width()});}
					else{ps_flipBox_wrap.css({'width':ps_cont01.width()});}
					ps_flipBox.css({'width':ps_cont01.width()});
					
					//CREATE draggable
					var ps_BG = '';
					if(options.dragOn==true){
						//CREATE handle
						var ps_handle = '';
						if(options.dragHandle==true){
							ps_flipBox_wrap.prepend('<div class="ps_handle"></div>');
							ps_handle = ps_flipBox_wrap.children('.ps_handle');
							//set draggable
							ps_flipBox.draggable({handle:'.ps_handle',containment:'body'});
							ps_handle.addClass('ps_draggable');
							}
						else{
							//set draggable
							ps_flipBox.draggable({handle:'.ps_wrap',containment:'body'});
							ps_flipBox_wrap.addClass('ps_draggable');
							}
						}
					// use background color if not draggable
					else{
						$('body').append('<div class="ps_BG" id="ps_BG'+ps_link_trunc+'"></div>');
						ps_BG = '#ps_BG'+ps_link_trunc; ps_BG = $(ps_BG);
						ps_BG.css({'position':'fixed','top':'0','left':'0','width':'100%','height':'100%','opacity':0});
						}
					//CREATE close button
					ps_flipBox.append('<div class="ps_close"></div>');
					var ps_close = ps_flipBox.children('.ps_close');
					
					ps_close.click(function(){ps_closeClickFunc();});
					
					if(options.bgClickClose==true&&options.dragOn!=true){ps_BG.click(function(){ps_closeClickFunc();});}
					
					function ps_closeClickFunc(){
						if(ps_open_active==false){
							if(options.introType=='slide'){
								// correct positioning
								var ps_closeOffset = ps_flipBox_fixed_top.offset();
								ps_pageOffset = ps_flipBox.offset();
								ps_flipBox.css({'position':'fixed','top':(ps_pageOffset.top-ps_closeOffset.top)});
								
								// close type
								switch(options.introDirection){
									case 'left':
										if(options.dragOn!=true){ps_BG.delay(options.bgSlideDelay).animate({'left':-$(window).width()},options.introSpeed,options.introEase,function(){ps_BG.remove()});}
										ps_flipBox.animate({'left':-ps_flip_width*2},options.introSpeed,options.introEase,function(){
											ps_open = false;
											$(ps_flipBox).remove();
											});
										break;
									case 'right':
										if(options.dragOn!=true){ps_BG.delay(options.bgSlideDelay).animate({'left':$(window).width()},options.introSpeed,options.introEase,function(){ps_BG.remove()});}
										ps_flipBox.animate({'left':($(window).width()+ps_flip_width)},options.introSpeed,options.introEase,function(){
											ps_open = false;
											$(ps_flipBox).remove();
											});
										break;
									case 'bottom':
										if(options.dragOn!=true){ps_BG.delay(options.bgSlideDelay).animate({'top':$(window).height()},options.introSpeed,options.introEase,function(){ps_BG.remove()});}
										ps_flipBox.animate({'top':($(window).height()+ps_flip_height)},options.introSpeed,options.introEase,function(){
											ps_open = false;
											$(ps_flipBox).remove();
											});
										break;
									default: //top
										if(options.dragOn!=true){ps_BG.delay(options.bgSlideDelay).animate({'top':-$(window).height()},options.introSpeed,options.introEase,function(){ps_BG.remove()});}
										ps_flipBox.animate({'top':-ps_flip_height*2},options.introSpeed,options.introEase,function(){
											ps_open = false;
											$(ps_flipBox).remove();
											});
									}
								}
							else{
								if(options.dragOn!=true){ps_BG.animate({'opacity':'0'},options.introSpeed,function(){ps_BG.remove();});}
								ps_flipBox.animate({'opacity':'0'},options.introSpeed,options.introEase,function(){
									ps_open = false;
									$(ps_flipBox).remove();
									});
								}
							} // end if active
						}
					//CREATE flip button
					var ps_flipBTN = ''
					if(options.flipOn==true){ //create flipBTN
						ps_flipBox.append('<div class="ps_flipBTN"></div>');
						ps_flipBTN = ps_flipBox.children('.ps_flipBTN');
						var ps_flip_open = false;
						var ps_flip_active = false;
						ps_flipBTN.click(function(){
							if(ps_flip_active==false){
								ps_flip_active = true;
								if(ps_flip_open==false){
									ps_flip_open = true;
									ps_cont01.animate({'margin-left':-ps_cont01.width()},options.flipSpeed,options.flipEase,function(){ps_flip_active = false;});
									}
								else{
									ps_flip_open = false;
									ps_cont01.animate({'margin-left':0},options.flipSpeed,options.flipEase,function(){ps_flip_active = false;});
									}
								}
							});
						}
					
					//center flip box location
					CenterItem(ps_flipBox);
					if(options.dragOn!=true){$(window).resize(function(){CenterItem(ps_flipBox);});}
					
					var ps_pageOffset = '';
					if(options.introType=='slide'){
						ps_flipBox.css({'opacity':'1'});
						if(options.dragOn!=true){ps_BG.css({'opacity':options.bgOpacity});}
						var ps_flip_height = ps_flipBox.height();
						var ps_flip_width = ps_flipBox.width();
						var ps_flip_top = ps_flipBox.css('top');
						var ps_flip_left = ps_flipBox.css('left');
						switch(options.introDirection){
							case 'left':
								ps_flipBox.css({'left':-ps_flip_width*2});
								if(options.dragOn!=true){ps_BG.css({'left':-$(window).width()});}
								break;
							case 'right':
								ps_flipBox.css({'left':($(window).width()+ps_flip_height)});
								if(options.dragOn!=true){ps_BG.css({'left':$(window).width()});}
								break;
							case 'bottom':
								ps_flipBox.css({'top':($(window).height()+ps_flip_height)});
								if(options.dragOn!=true){ps_BG.css({'top':$(window).height()});}
								break;
							default: //top
								ps_flipBox.css({'top':-ps_flip_height*2});
								if(options.dragOn!=true){ps_BG.css({'top':-$(window).height()});}
							}
						if(options.dragOn!=true){ps_BG.animate({'top':'0','left':'0'},options.introSpeed,options.introEase);}
						ps_flipBox.delay(options.bgSlideDelay).animate({'top':ps_flip_top,'left':ps_flip_left},options.introSpeed,options.introEase,function(){
							ps_pageOffset = ps_flipBox.offset(); // find flipbox offset
							ps_flipBox.css({'position':'absolute','top':ps_pageOffset.top}); // correct positioning
							ps_open_active = false; // end active state
							options.introFinished.call(this);
							});
						}
					else{
						if(options.dragOn!=true){ps_BG.animate({'opacity':options.bgOpacity},options.introSpeed);}
						ps_flipBox.animate({'opacity':'1'},options.introSpeed,options.introEase,function(){
							ps_pageOffset = ps_flipBox.offset(); // find flipbox offset
							ps_flipBox.css({'position':'absolute','top':ps_pageOffset.top}); // correct positioning
							ps_open_active = false; // end active state
							options.introFinished.call(this);
							});
						}
					
					///////////////////////
					// END INITIAL SETUP //
					///////////////////////
					
					}
				else{
					console.log('element already open');
					}
				} // end click
			});
		});


}
})(jQuery);