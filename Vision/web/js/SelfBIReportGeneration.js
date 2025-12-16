var drillDownaddNewWidget = "addNewWidget";
var drillDownFormId = "";
var lightcontentReportGenPopId = "";
var lightcontentReportGenPopLength = "";
var strLightcontentReportGenPopLength = "";
var reportTitle = "";
var reportId = "";
var ddHashValArr = [];
var ddHashDisplayValArr = [];
var drillDownProp = "";
var prevReportPrompt = ""
hashArr = [];
hashValArr = [];
hashDisplayValArr = [];
function drillDownClick(object){
	var renderValue = $(object).text();
	drillDownProp = $(object).attr('data-drilldownprop'); 
	prevReportPrompt = $(object).parents(".white_overlaycontentReportGenPop").find(".ipHdnPromptval").val();
	var prevReportPromptManipulated = "";
	var regExe = /{(.*?):#(.*?)\$@!(.*?)#}/g;
	var match = regExe.exec(prevReportPrompt);
	while(match!=null){
		prevReportPromptManipulated = prevReportPromptManipulated + "{" + match[1].toUpperCase() + ":#" + match[2] + "$@!" + match[3] +"#}";
		match = regExe.exec(prevReportPrompt); 
	}
	var match = regExe.exec(drillDownProp);
	var isReportTitleFetched = false;
	var ddHashArr = [];
	var ddHashTypeArr = [];
	ddHashValArr = [];
	ddHashDisplayValArr = [];
	var ddRunTimeHashArr = [];
	while(match!=null){
		if(isReportTitleFetched){
			var hashType = match[2];
			if(hashType == 1){
				ddHashArr.push(match[1]);
				ddHashTypeArr.push(hashType);
				ddHashValArr.push(match[3]);
				ddHashDisplayValArr.push(match[3]);
			}else if(hashType == 2){
				ddHashArr.push(match[1]);
				ddHashTypeArr.push(hashType);
				ddHashValArr.push(renderValue);
				ddHashDisplayValArr.push(renderValue);
			}else if(hashType == 3){
				ddHashArr.push(match[1]);
				ddHashTypeArr.push(hashType);
				var regExeForMainReportPrompt = new RegExp("{"+match[3].toUpperCase()+":#(.*?)\\$@!(.*?)#}","g");
				var matchFormainReoprtPrompt = regExeForMainReportPrompt.exec(prevReportPromptManipulated);
				ddHashValArr.push(matchFormainReoprtPrompt[1]);
				ddHashDisplayValArr.push(matchFormainReoprtPrompt[2]);
			}else if(hashType == 4){
				ddRunTimeHashArr.push(match[1]);
			}
		}else{
			reportId = match[3];
			isReportTitleFetched = true;
		}
		match = regExe.exec(drillDownProp);
	}
	if(ddRunTimeHashArr.length>0){
		var ddRunTimeHashArr = ddRunTimeHashArr;
		$("#runtimePopup, #runtimePopUpOverlay").show();
	    $("#runtimePopup #runtimePopupBody").empty();
	    var ddRunTimeHashArrLength = ddRunTimeHashArr.length;
	    for(let i=0; i<ddRunTimeHashArrLength; i++){
	    	$("#runtimePopup #runtimePopupBody").append("<div class='runtimePromptHold'><span class='runtimePrompt'>"+ddRunTimeHashArr[i]+"</span><span class=''><input type='text' class='getRuntimePromptValue' /></span></div>")
	    }
	    ddHashArr = ddHashArr.concat(ddRunTimeHashArr);
	    var ddHashArrLength = ddHashArr.length;
	    hashArr = [];
	    for(let i=0; i<ddHashArrLength; i++){
	    	var currentValue = ddHashArr[i];
	    	currentValue = currentValue + " : ";
	    	hashArr.push(currentValue);
	    }
	    var runtimePopupHeadHgt = $("#runtimePopupHead").outerHeight(true);
	    var runtimePopupBodyHgt = $("#runtimePopupBody").outerHeight(true);
	    var runtimePopupFootHgt = $("#runtimePopupFoot").outerHeight(true);
	    var padding = 10;
	    var runtimePopupHgt = runtimePopupHeadHgt + runtimePopupBodyHgt + runtimePopupFootHgt + padding;
	    $("#runtimePopup").height(runtimePopupHgt);
	}else{
		$("#runtimePopup, #runtimePopUpOverlay").hide();
		drillDownPromptFormation();
	}
}
function fnCloseGetRealTimeValuePop(){
	$("#runtimePopup, #runtimePopUpOverlay").hide();
}
function fnSaveRealTimeValue(){
	hashValArr = [];
	hashDisplayValArr = [];
	var ddHashValConctArr = [];
	var ddHashDisplayValConcatArr = [];
	$(".runtimePromptHold").each(function(){
		var runtimeValue = $(this).find(".getRuntimePromptValue").val();
		ddHashValConctArr.push(runtimeValue);
		ddHashDisplayValConcatArr.push(runtimeValue);
	});
	ddHashValArr = ddHashValArr.concat(ddHashValConctArr);
	ddHashDisplayValArr = ddHashDisplayValArr.concat(ddHashDisplayValConcatArr);
	hashValArr = hashValArr.concat(ddHashValArr);
	hashDisplayValArr = hashDisplayValArr.concat(ddHashDisplayValArr);
    drillDownPromptFormation();
	$("#runtimePopup, #runtimePopUpOverlay").hide();
}
function drillDownPromptFormation(){
	lightcontentReportGenPopLength = $(".white_overlaycontentReportGenPop").length;
	strLightcontentReportGenPopLength = lightcontentReportGenPopLength.toString();
	if(lightcontentReportGenPopLength > 0){
		var popupHtml = $(".white_overlaycontentReportGenPop").eq(lightcontentReportGenPopLength-1).prop("outerHTML");
		drilDownId = "lightcontentReportGenPop"+lightcontentReportGenPopLength;
		drillDownFormId = 'frmVrdReportDesign' + lightcontentReportGenPopLength;
		var drillDownaddNewWidget  = "addNewWidget" + lightcontentReportGenPopLength;
		lightcontentReportGenPopId = "lightcontentReportGenPop" + lightcontentReportGenPopLength;
		$(".white_overlaycontentReportGenPop").eq(lightcontentReportGenPopLength-1).after(popupHtml);
		$(".white_overlaycontentReportGenPop").eq(lightcontentReportGenPopLength).attr("id", drilDownId);
		
		$(".white_overlaycontentReportGenPop").eq(lightcontentReportGenPopLength).find("form").attr("id", drillDownFormId).attr("name", drillDownFormId);
		$("#"+drillDownFormId+ " .grid-stack").html("");
		$("#" + lightcontentReportGenPopId).draggable();
		$("#" + drilDownId).css({"display":"block", "z-index": 333+lightcontentReportGenPopLength});
	}
	fnDrillDownReportLayout(reportId);
}
function fnDrillDownReportLayout(){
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
	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		url: 'vcReportGeneration.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: {reportId: reportId,scalingFactorValue: "1", hashArr , hashValArr, hashDisplayValArr,csrfPreventionSalt:saltToken},
		cache: false,
		beforeSend: function (){
			showProgressBar(); 
			if($('#' + drillDownFormId+ ' .slidingDivReportGenPop #txtreportId').length>0){
				$('#' + drillDownFormId+ ' .grid-stack').html('');
			}
		},complete: function (output){
			setTimeout(function(){
				if($('#' + drillDownFormId+ ' .grid-stack-item').length>0){
					if(reportStyle.length==1){
						if(reportType[0] == 'L'){
							$('#' + drillDownFormId+ ' #btnExl').css('display','block');
							$('#' + drillDownFormId+ ' #btnPdf').css('display','block');
							$('#' + drillDownFormId+ ' #btnCsv').css('display','block');
							
							$('#' + drillDownFormId+ ' #btnExl').attr('onclick','fnExport(this, "'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Excel","'+0+'")');
							$('#' + drillDownFormId+ ' #btnPdf').attr('onclick','fnExport(this, "'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Pdf","'+0+'")');
							$('#' + drillDownFormId+ ' #btnCsv').attr('onclick','fnExport(this, "'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Csv","'+0+'")');
						}if(reportType[0] == 'G'){
							$('#' + drillDownFormId+ ' #btnExl').css('display','block');
							$('#' + drillDownFormId+ ' #btnExl').attr('onclick','fnExport(this, "'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Excel","'+0+'")');
						}else if(reportType[0] == 'C'){
							$('#' + drillDownFormId+ ' #btnPdf').css('display','block');
							$('#' + drillDownFormId+ ' #btnPdf').attr('onclick','fnExport(this, "'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Pdf","'+0+'")');
						}						
					}else{
						$('#' + drillDownFormId+ ' #btnPdfWholePage').css('display','block');
					}
					for(var k=0; k<reportStyle.length; k++){
						if(stringHasValue(reportStyle[k])){
							var repStsData=reportStyle[k].split(";");
							$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').attr('data-gs-height',repStsData[0].replace("height:",""));
							$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').attr('data-gs-y',repStsData[1].replace("left:",""));
							$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').attr('data-gs-x',repStsData[2].replace("top:",""));
							$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').attr('data-gs-width',repStsData[3].replace("width:",""));
						}
						$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+') .headLeft .head span').text(reportTitle1[k]);
						$('#' + drillDownFormId+ ' .grid-stack:eq('+k+')').show();
						fnDrillDownReportPanelData(reportSubReportId[k], k, reportSubReportTabId[k]);
						var dataStyle= reportStyle[k];
						dataStyle =dataStyle.replace("height:","");
						var dat= dataStyle.split("px;");
						var panHgt = $('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').height();
						var panTitleHgt = $('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').find(".grid-panel-title").height();
					    var panelItemh=panHgt-28-2;
					    if(typeof reportPanelTitleOption[k]!=='undefined'){
							if(reportPanelTitleOption[k]!='true'){
								$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').find(".grid-panel-title").hide();
							    $('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+') .reportContentArea').height(panHgt-2);
						    	$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').find(".reportContentArea").css({"margin-top":"0"});
						    	$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').find(".grid-stack-item-content").css({"border":"none"});
							}else{
								$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').find(".grid-panel-title").show();
								
								$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+') .reportContentArea').height(panelItemh);
						    	$('#' + drillDownFormId+ ' .grid-stack-item:eq('+k+')').find(".reportContentArea").css({"margin-top":"28px", "border": "1px solid #004e78;"});
							}
						}
					    
					    if(typeof reportPanelBorderOption[k]!=='undefined'){
							if(reportPanelBorderOption[k]=='true'){
							    $('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea').css({"border":"none !important"});
							}
						}
					    if(typeof reportPanelTitleColor[k]!=='undefined'){
					    	if(reportPanelTitleColor[k].indexOf("#")=="-1"){
					    		reportPanelTitleColor[k]="#"+reportPanelTitleColor[k];
					    	}
						   $('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea th').css({"background-color":reportPanelTitleColor[k]+" !important"});
						}
					}
			   }
			   $('#' + lightcontentReportGenPopId + ' .wowwindow-titleQuery').text(reportTitle);
		   	   $('#' + lightcontentReportGenPopId).show();
			   $('#' + drillDownFormId+ ' .reportContentArea').each(function(i){
				var $this = $(this);
					    if($('#VcListgridtableID').is('top')){
							var tableOffset = $(this).find("#VcListgridtableID").offset().top;
						}
						var tableHeadHeight = $(this).find("#VcListgridtableID > thead").height();
						var $header = $(this).find("#VcListgridtableID > thead").prop("outerHTML");
						var $headerWidth = $(this).find("#VcListgridtableID > thead").width();
						var $fixedHeader = $(this).find(".header-fixed").append($header);
						$(this).find(".display thead th").each(function(j){
							var thisWidth = $(this).outerWidth(true);
							$this.find(".header-fixed th").eq(j).outerWidth(thisWidth);
						});
				});
				$('#' + lightcontentReportGenPopId).css("visibility", "visible");
				$('#' + drillDownFormId+ ' .reportContentArea').bind("scroll", function(e) {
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
				var reportGenPopHgt = $('#' + lightcontentReportGenPopId + ' .slidingDivReportGenPop').outerHeight();
				var headHgt = $('#' + lightcontentReportGenPopId + ' .repGenPromptHead').height();
				var exportSecHgt = $('#' + lightcontentReportGenPopId + ' .exportButtonsHbox').outerHeight();
				var finalPanelHgt = reportGenPopHgt -(headHgt+exportSecHgt);
				var marPadHgt = 30;
				$('#' + lightcontentReportGenPopId + ' .panelFluid').height(finalPanelHgt-marPadHgt);
				$('#' + lightcontentReportGenPopId + ' .exportButtonsHbox').css({"height":"33px"});
				fnMergeGridTables();
				$('#' + lightcontentReportGenPopId + ' .grid-panel-title').each(function(){
					var thisWidth = $(this).parent().width();
					$(this).outerWidth(thisWidth);
				});
				$("div.white_overlaycontentReportGenPop").each(function(i) {
				    var $this = $(this);
				    $this.resizable({
				        handles: { 'n': $this.find("div.ui-resizable-handle"), 'e': $this.find("div.ui-resizable-handle"), 's': $this.find("div.ui-resizable-handle"), 'w': $this.find("div.ui-resizable-handle"), 'se': $this.find("div.ui-resizable-handle") },
				        resize: function( event, ui ) {
							var elementWidth = ui.size.width;
							if(elementWidth < 768)  {
								$(ui.element).find(".grid-stack-item").addClass("mobile-grid-stack-item");
							}else{
								$(ui.element).find(".grid-stack-item").removeClass("mobile-grid-stack-item");
							}
							var reportGenPopHgt = $this.find('.slidingDivReportGenPop').outerHeight();
							var headHgt = $this.find('.repGenPromptHead').height();
							var exportSecHgt = $this.find('.exportButtonsHbox').outerHeight();
							var finalPanelHgt = reportGenPopHgt -(headHgt+exportSecHgt);
							var marPadHgt = 30;
							$this.find('.panelFluid').height(finalPanelHgt-marPadHgt);
							$this.find('.exportButtonsHbox').css({"height":"33px"});
				  		}
				    });
				    $this.draggable();
				    var reportGenPopHgt = $this.find('.slidingDivReportGenPop').outerHeight();
					var headHgt = $this.find('.repGenPromptHead').height();
					var exportSecHgt = $this.find('.exportButtonsHbox').outerHeight();
					var finalPanelHgt = reportGenPopHgt -(headHgt+exportSecHgt);
					var marPadHgt = 30;
					$this.find('.panelFluid').height(finalPanelHgt-marPadHgt);
					$this.find('.exportButtonsHbox').css({"height":"33px"});
				});
				var elementWidth = $('#' + lightcontentReportGenPopId).width();
				if(elementWidth < 768)  {
					$('#' + lightcontentReportGenPopId).find(".grid-stack-item").addClass("mobile-grid-stack-item");
				}else{
					$('#' + lightcontentReportGenPopId).find(".grid-stack-item").removeClass("mobile-grid-stack-item");
				}
				var reportGenPopHgt = $('#' + lightcontentReportGenPopId + ' .slidingDivReportGenPop').outerHeight();
				var headHgt = $('#' + lightcontentReportGenPopId + ' .repGenPromptHead').height();
				var exportSecHgt = $('#' + lightcontentReportGenPopId + ' .exportButtonsHbox').outerHeight();
				var finalPanelHgt = reportGenPopHgt -(headHgt+exportSecHgt);
				var marPadHgt = 30;
				$('#' + lightcontentReportGenPopId + ' .panelFluid').height(finalPanelHgt-marPadHgt);
				$('#' + lightcontentReportGenPopId + ' .exportButtonsHbox').css({"height":"33px"});
			},2000);
			hideProgressBar();
			$("#dialog_overlay").hide();
		},success: function (output){
			if(output!="" && output!="0"){
				var el = document.createElement( 'div' );
				el.innerHTML = output;
				var mainLayoutVal =$(el).find('#hTxtMainLayout').val();
				var promptScript = $(el).find('#hTxtPromptScript').val();
				reportId = $(el).find('#txtreportId').val();
				//reportTitle1 = $(el).find('#txtpageTitle').val();
				reportTitle = $(el).find(".reportTitle").text();
				$('#' + drilDownId).find(".ipHdnPromptval").val(promptScript);
				$('#' + lightcontentReportGenPopId + ' .repGenPromptHead').html($(el).find('.repGenPromptHead').html());
				$('#' + lightcontentReportGenPopId + ' .exportButtonsHbox').html($(el).find('.exportButtonsHbox').html());
				$("#txtCnt").html($(el).find('#txtCnt').html());
				$('#' + lightcontentReportGenPopId + ' .wowwindow-titleQuery').text('');
    			if(stringHasValue(mainLayoutVal)){
    				var drillDownGridTemplate = '<div class="grid-stack-item" >'+
    					' <div class="grid-stack-item-content">'+
    						'<div class="grid-panel-title clear">'+
    							'<div class="headLeft fl">'+
    							'</div>'+
    							'<div class="headRight fr">'+
    								'<div class="objIcon">'+
    								'</div>'+
    								'<div class="del">'+
    								'</div>'+
    							'</div>'+
    						'</div>'+
   							'<div class="ctn"></div>'+
    					'</div>'+
    					'</div>'+
    				'</div> ';
				    var xml="<Container>"+mainLayoutVal+"</Container>";
					var parser = new DOMParser();
					var xmlDoc = parser.parseFromString(xml,"text/xml");
					var x = xmlDoc.getElementsByTagName("reportContent");
					for (var i = 0; i <x.length; i++) {
						$('#' + drillDownFormId + ' .grid-stack').append(drillDownGridTemplate);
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
					}	
				}
			}
		}
	});
}
function fnDrillDownReportPanelData(Id , index, tabId){
	var arr = [];
	var queryString ="";
	queryString=queryString+'reportId='+$('#txtreportId').val();
	queryString=queryString+'&subReportId='+Id;
	queryString=queryString+'&tabId='+tabId;
	queryString=queryString+'&pageId='+$('#txtpageId').val();
	  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		url: 'getReportDataForList.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		cache: false,
		async: false,
		data:queryString,
		beforeSend: function (){
			$('.ajax-loader1').show(); 
		},complete: function (){
			var curRowDataArr = [];
	 		var firstRow=true;
	 		$('#' + drillDownFormId + ' .reportContentArea #VcListgridtableID').eq(index).find('tr').each(function (r, tr) {
	 			if(!firstRow){
	 				for(var arrIndex=0;arrIndex<curRowDataArr.length;arrIndex++){
	 					arr[arrIndex] = curRowDataArr[arrIndex];
	 				}
			 	}
		 		firstRow = false;
		 		
		 		$(this).find('td').each(function (d, td) {
		 			var validForSpan = true;
			 		var $td = $(td);
			 		var v_data = $td.html();
			 		var attributeType =$(this).attr("data-id");
			 		var groupBy = $(this).attr("data-groupBy");
			 		if(typeof arr[d] != 'undefined' && 'data' in arr[d]) {
			 			curRowDataArr[d] = {data: v_data, elem: $td, attrType: attributeType};
				 		if(attributeType !="M" && groupBy == "Y"){
					 		if(arr[d].data == v_data){
						 		for(var i=(parseInt(d));i>=0;i--){
							 		if(validForSpan && arr[i].data!=curRowDataArr[i].data){
								 		if(arr[i].attrType!="M"){
							 				validForSpan=false;
								 		}
							 		}
							 	}
							 	if(validForSpan){
							 		var rs = arr[d].elem.data('rowspan');
							 		if(rs == 'undefined' || isNaN(rs)) 
								 		rs = 1;
							 		arr[d].elem.data('rowspan', parseInt(rs) + 1).addClass('rowspan-combine');
							 		curRowDataArr[d].elem = arr[d].elem;
							 		$td.addClass('rowspan-remove');
								}
						 	}
					 	}
				 	}else{
				 		arr[d] = {data: v_data, elem: $td, attrType: attributeType};
				 	}
			 	});
		 	});
	 		$('.rowspan-combine').each(function (r, tr) {
		 		var $this = $(this);
		 		$this.attr('rowspan', $this.data('rowspan')).css({'vertical-align':'center'});
		 	});
	 		$('.rowspan-remove').remove();
	 		$('.ajax-loader1').hide();
	      },success: function(output) {
		 	 if(output!="" && output!="0"){
		 		var el1 = document.createElement('div');
		 		el1.innerHTML = output;
		 		var ErrorStatus =$(el1).find('#txtErrorStatus').val();
		 		var ErrorDesc =$(el1).find('#txtErrorDesc').val();
		 		if(ErrorStatus !="F"){
		 			var displayData=$(el1).find('.slidingDivreview').html();
		 			var chartData=$(el1).find('#frmVrdReportDisplay #chartDiv').html();
		 			var gridLevelCount = $(el1).find('#htxtReportDisplayAlSize').val();
		 			var gridDisplayDiv = $(el1).find('.gridDisplayDiv').prop('outerHTML');
					if(stringHasValue(gridLevelCount)){
						$('#' + drillDownFormId + ' .grid-stack-item:eq('+index+') .grid-stack-item-content').append(gridDisplayDiv);
						fnMergeGridTables();
					}else if(stringHasValue(chartData)){
				 		$('#' + drillDownFormId + ' .grid-stack-item:eq('+index+') .grid-stack-item-content').append("<div id='reportPanelContent"+ (strLightcontentReportGenPopLength + index) +"' class='reportContentArea'></div>");
						FusionCharts.setCurrentRenderer('javascript');
						var swfFileName = $(el1).find('#txtSwfFileName').val();
						if  ( FusionCharts( "myChartIdConsoleChart"+(strLightcontentReportGenPopLength + index) ) )  FusionCharts( "myChartIdConsoleChart"+(strLightcontentReportGenPopLength + index)).dispose();
						var myChartIdConsoleChart = new FusionCharts( "FusionCharts/"+swfFileName+".swf",  "myChartIdConsoleChart"+(strLightcontentReportGenPopLength + index), "100%", "100%", "0", "0" );
						myChartIdConsoleChart.setXMLData(chartData);
						myChartIdConsoleChart.render('reportPanelContent'+(strLightcontentReportGenPopLength + index));
	    			}else{
	    				$('#' + drillDownFormId + ' .grid-stack-item:eq('+index+') .grid-stack-item-content').append("<div id='reportPanelContent"+(strLightcontentReportGenPopLength + index) +"' class='reportContentArea'>"+displayData+"</div>");
	    			}
		 		}else{
		 			$('#' + drillDownFormId + ' .grid-stack-item:eq('+index+') .grid-stack-item-content').append("<div id='reportPanelContent"+(strLightcontentReportGenPopLength + index) +"' class='reportContentArea'><p style='padding:5px;color:red;'>"+ErrorDesc+"</p></div>");
		 		}
			}
			}
		});
}
function fnReturnHashArrayOnExprt(thisObj){
	hashArr = [];
	hashValArr = [];
	hashDisplayValArr = [];
	var drillDownProp1 = $(thisObj).parents('.white_overlaycontentReportGenPop').find('.ipHdnPromptval').val();
	var prevReportPromptManipulated1 = "";
	var regExe = /{(.*?):#(.*?)\$@!(.*?)#}/g;
	var match = regExe.exec(drillDownProp1);
	while(match!=null){
		prevReportPromptManipulated1 = prevReportPromptManipulated1 + "{" + match[1].toUpperCase() + ":#" + match[2] + "$@!" + match[3] +"#}";
		var hashArrFinalVal = match[1].toUpperCase() + " : ";
		var hashValArrFinalVal = match[2].toUpperCase();
		var hashDisplayValArrFinalVal = match[3].toUpperCase();
		hashArr.push(hashArrFinalVal);
		hashValArr.push(hashValArrFinalVal);
		hashDisplayValArr.push(hashDisplayValArrFinalVal);
		match = regExe.exec(drillDownProp1); 
		console.log("****************************************************");
	}
}