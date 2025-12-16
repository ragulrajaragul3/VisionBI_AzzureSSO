var tabs;
document.getElementById('tabsMpr').style.display='block';
//document.getElementById('topDiv').style.height = (document.getElementById('partitle').style.height-100);
$(document).ready(function() {
	var cenH=$('#center').parent().height()-40;
	var top =$('#mrlFunction table').outerHeight();
    var rem= (cenH-top)-50;
    $('.innerDiv').css('height',rem + "px");
	tabs = new Ext.TabPanel({
       renderTo: 'tabsMpr',
       activeTab: 0,
       margin:'10 0 0 10',
       frame:true,
       defaults:{autoHeight: true},
       items:[
           	{contentEl:'divTab1', title: '1',id:'tab1'},
           	{contentEl:'divTab2', title: '2',id:'tab2'},
           	{contentEl:'divTab3', title: '3',id:'tab3'},
	        {contentEl:'divTab4', title: '4',id:'tab4'},
	        {contentEl:'divTab5', title: '5',id:'tab5'},
	        {contentEl:'divTab6', title: '6',id:'tab6'},
	        {contentEl:'divTab7', title: '7',id:'tab7'},
	        {contentEl:'divTab8', title: '8',id:'tab8'},
	        {contentEl:'divTab9', title: '9',id:'tab9'},
	        {contentEl:'divTab10', title: '10',id:'tab10'},
	        {contentEl:'divTab11', title: '11',id:'tab11'},
	        {contentEl:'divTab12', title: '12',id:'tab12'},
	        {contentEl:'divTab13', title: '13',id:'tab13'},
	        {contentEl:'divTab14', title: '14',id:'tab14'},
	        {contentEl:'divTab15', title: '15',id:'tab15'},
	        {contentEl:'divTab16', title: '16',id:'tab16'},
	        {contentEl:'divTab17', title: '17',id:'tab17'},
	        {contentEl:'divTab18', title: '18',id:'tab18'},
	        {contentEl:'divTab19', title: '19',id:'tab19'},
	        {contentEl:'divTab20', title: '20',id:'tab20'},
	        {contentEl:'divTab21', title: '21',id:'tab21'},
	        {contentEl:'divTab22', title: '22',id:'tab22'},
	        {contentEl:'divTab23', title: '23',id:'tab23'}
       ]
   });
	
	var defalutMinusHeight = 35;
	tabs.getItem('tab1').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID1_1 > thead > tr').length>0){
		  disTabH=$('#gridtableID1_1 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;	
		var table01=$('#gridtableID1_1').dataTable( {
			//"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
	     	"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]  
		 });
		if($('#gridtableID_wrapper')){
			  gridTabH=$('#gridtableID_wrapper').height();
		 }	
		var t = setTimeout(function () { table01.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table01.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table01.fnAdjustColumnSizing(false);}, 100);
	    });
		
		
/*		var table02=$('#gridtableID1_2').dataTable( {
			//"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "50%",
	     	"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]  
		 });
		if($('#gridtableID_wrapper')){
			  gridTabH=$('#gridtableID_wrapper').height();
		 }	
		var t = setTimeout(function () { table02.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table02.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table02.fnAdjustColumnSizing(false);}, 100);
	    });*/
		
		var table03=$('#gridtableID1_3').dataTable( {
			//"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
	     	"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]  
		 });
		if($('#gridtableID_wrapper')){
			  gridTabH=$('#gridtableID_wrapper').height();
		 }	
		var t = setTimeout(function () { table03.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table03.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table03.fnAdjustColumnSizing(false);}, 100);
	    });
		
		var table04=$('#gridtableID1_4').dataTable( {
			//"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
	     	"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]  
		 });
		if($('#gridtableID_wrapper')){
			  gridTabH=$('#gridtableID_wrapper').height();
		 }	
		var t = setTimeout(function () { table04.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table04.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table04.fnAdjustColumnSizing(false);}, 100);
	    });		
		
		
		var table05=$('#gridtableID1_5').dataTable( {
			//"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
	     	"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]  
		 });
		if($('#gridtableID_wrapper')){
			  gridTabH=$('#gridtableID_wrapper').height();
		 }	
		var t = setTimeout(function () { table05.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table05.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table05.fnAdjustColumnSizing(false);}, 100);
	    });
		
	}); // Tab 1 on click end here

	tabs.getItem('tab2').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID2 > thead > tr').length>0){
		  disTabH=$('#gridtableID2 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID2').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});	
	
/*	tabs.getItem('tab3').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID3_1 > thead > tr').length>0){
		  disTabH=$('#gridtableID3_1 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID3_1').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "90%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
		
		
		var table2 = $('#gridtableID3_2').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "90%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table2.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
	   });

	}); // Active 3 Tab ends here	
*/	
	tabs.getItem('tab4').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID4 > thead > tr').length>0){
		  disTabH=$('#gridtableID4 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-140;
		var table1 = $('#gridtableID4').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});
	
	tabs.getItem('tab5').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID5 > thead > tr').length>0){
		  disTabH=$('#gridtableID5 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID5').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});
	
	tabs.getItem('tab6').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID6 > thead > tr').length>0){
		  disTabH=$('#gridtableID6 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID6').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});
	
	tabs.getItem('tab7').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID7 > thead > tr').length>0){
		  disTabH=$('#gridtableID7 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID7').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});
	
	tabs.getItem('tab8').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID8 > thead > tr').length>0){
		  disTabH=$('#gridtableID8 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID8').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});
	
	tabs.getItem('tab9').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID9 > thead > tr').length>0){
		  disTabH=$('#gridtableID9 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID9').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});
	
	tabs.getItem('tab10').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID10 > thead > tr').length>0){
		  disTabH=$('#gridtableID10 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID10').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});
	tabs.getItem('tab11').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID11 > thead > tr').length>0){
		  disTabH=$('#gridtableID11 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID11').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});
	tabs.getItem('tab12').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID12 > thead > tr').length>0){
		  disTabH=$('#gridtableID12 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID12').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});
	tabs.getItem('tab18').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID18 > thead > tr').length>0){
		  disTabH=$('#gridtableID18 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID18').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});

	tabs.getItem('tab19').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID19 > thead > tr').length>0){
		  disTabH=$('#gridtableID19 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID19').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});

	tabs.getItem('tab22').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID22 > thead > tr').length>0){
		  disTabH=$('#gridtableID22 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID22').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});
	tabs.getItem('tab23').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID23 > thead > tr').length>0){
		  disTabH=$('#gridtableID23 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID23').dataTable( {
			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
	});

	tabs.getItem('tab13').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID13_1 > thead > tr').length>0){
		  disTabH=$('#gridtableID13_1 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID13_1').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
		
		
		var table2 = $('#gridtableID13_2').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table2.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
	   });

		var table2 = $('#gridtableID13_3').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table3.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
	   });
		var table4 = $('#gridtableID13_4').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table4.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table4.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table4.fnAdjustColumnSizing(false);}, 100);
	   });
	}); // Active 13 Tab ends here

	tabs.getItem('tab14').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID14_1 > thead > tr').length>0){
		  disTabH=$('#gridtableID14_1 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID14_1').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
		
		
		var table2 = $('#gridtableID14_2').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table2.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
	   });

		var table2 = $('#gridtableID14_3').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table3.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
	   });
		var table4 = $('#gridtableID14_4').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table4.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table4.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table4.fnAdjustColumnSizing(false);}, 100);
	   });
	}); // Active 14 Tab ends here

	tabs.getItem('tab15').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID15_1 > thead > tr').length>0){
		  disTabH=$('#gridtableID15_1 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID15_1').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
		
		
		var table2 = $('#gridtableID15_2').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table2.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
	   });

		var table2 = $('#gridtableID15_3').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table3.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
	   });
		var table4 = $('#gridtableID15_4').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table4.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table4.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table4.fnAdjustColumnSizing(false);}, 100);
	   });
	}); // Active 15 Tab ends here
	
	tabs.getItem('tab16').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID16_1 > thead > tr').length>0){
		  disTabH=$('#gridtableID16_1 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID16_1').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
		
		
		var table2 = $('#gridtableID16_2').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table2.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
	   });

		var table2 = $('#gridtableID16_3').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table3.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
	   });
		var table4 = $('#gridtableID16_4').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table4.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table4.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table4.fnAdjustColumnSizing(false);}, 100);
	   });
		
		var table5 = $('#gridtableID16_5').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table5.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table5.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table5.fnAdjustColumnSizing(false);}, 100);
	   });
		
		var table6 = $('#gridtableID16_6').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "80%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table6.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table6.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table6.fnAdjustColumnSizing(false);}, 100);
	   });
		var table7 = $('#gridtableID16_7').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table7.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table7.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table7.fnAdjustColumnSizing(false);}, 100);
	   });		
		
		
	}); // Active 16 Tab ends here
	
	tabs.getItem('tab17').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID17_1 > thead > tr').length>0){
		  disTabH=$('#gridtableID17_1 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID17_1').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
		
		
		var table2 = $('#gridtableID17_2').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table2.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
	   });

		var table3 = $('#gridtableID17_3').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table3.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
	   });
		var table4 = $('#gridtableID17_4').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table4.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table4.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table4.fnAdjustColumnSizing(false);}, 100);
	   });
	}); // Active 17 Tab ends here	
	
	tabs.getItem('tab20').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID20_1 > thead > tr').length>0){
		  disTabH=$('#gridtableID20_1 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID20_1').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });
		
		
		var table2 = $('#gridtableID20_2').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table2.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table2.fnAdjustColumnSizing(false);}, 100);
	   });

		var table3 = $('#gridtableID20_3').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "100%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table3.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table3.fnAdjustColumnSizing(false);}, 100);
	   });
	}); // Active 20 Tab ends here	

/*	tabs.getItem('tab21').on('activate', function(){
		var cenH=$('#center').parent().height()-parseInt(defalutMinusHeight);
		 var mvH=0;
		 var pagH=0;
		 var disTabH=0;
		 var tabH=0;
		 var actH=0;
		 var gridTabH=0;
		if($('#gridtableID21_1 > thead > tr').length>0){
		  disTabH=$('#gridtableID21_1 > thead > tr').height();
		 }
		 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
		 var maxH=(dataH/cenH)*100;
		 var maxDataH=(maxH/100)*cenH-120;
		var table1 = $('#gridtableID21_1').dataTable( {
//			"scrollY":maxDataH+"px",
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": maxDataH+"px",
			"sScrollXInner": "70%",
			"columnDefs":[
	    	              {"width" : "10%"}
	    	              ]
		 });
		var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table1.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table1.fnAdjustColumnSizing(false);}, 100);
	   });

	}); // Active 21 Tab ends here	
*/
	
	
	
});  	// Ready function ends here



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
    if(action!="Clear"){
    	document.getElementById('PR001_0').value = '<%=reportsWriterTempVb.getMakerName()%>';
    	$('#PR001_0').trigger("liszt:updated");
    	document.getElementById('PR083_1').value = '<%=reportsWriterTempVb.getVerifierName()%>';
    	$('#PR083_1').trigger("liszt:updated");
    	document.getElementById('btnExl').style.display = 'none';
    }else{
    	document.getElementById('btnExl').style.display = 'none';
    }
  