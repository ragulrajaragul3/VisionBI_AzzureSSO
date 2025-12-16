var highestTblId= "";
var getTblIds = [];
var finalLeftTreeChangedString ="";
var finalRelDsStr = "";
var finalDelRelations = "";
var finalDelTbls = "";
var finalDelCols= "";
var finalFolderStr = "";
var finalDelFolderId = "";
var finalFolderDelCols = "";
var finalHashString = "";
var tabstree="";
var tabstreemanual="";
var relDelObj = {};
var deletedRelations = [];
var delColObj = {};
var delColArr = [];
var delTblArr = [];
var delFolderArr = [];
var curFolVal = "";
var getThisLabel = "";
var tableNameForDuplicateTree = "";
var getDataType  = "";
var getHiddenIpVal="";
var getEqualentRightTree = "";
var TfinalStr = "";
var TfinalCols = "";
var VfinalStr = "";
var VfinalCols = "";
var listOfTblIds = [];
var relTblFromToIds = [];
var reldatasourceStr = "";
var folderDataSourceStr = "";
var getActDbIndex = "";
var activeDB="";
var treeUl = "";
var viewUl = "";
var value = {"node":[]};
var valueView = {"node":[]};
var checkedDataSrc = [];
var numberOfCheckbox = 0;
var numberOfCheckboxChkd = 0;
var tableName = [];
var columnName = [];
var newFolderName="";
var VcRight1Hgt = 0;
var VcRight1HeadHgt = 0;
var VcRight1FootHgt = 0;
var treeTableName = [];
var viewColumnName=[];
var folderTableName = [];
var folderColumnName=[];
var manualQtblNme="";
var sql = "";
var stg1 = "";
var stg2 = "";
var stg3 = "";
var pstExe = "";
var tabs="";
var initialRightScrHgt ="";

$.expr[":"].contains_ci = $.expr.createPseudo(function(arg) {
	   return function( elem ) {
	     return $(elem).text().toUpperCase().indexOf(arg.toUpperCase()) >= 0;
	   };
	 });
$('#searchSource').on('keyup', function(event) {
	// Prevent the original click for not reloading the whole page
	event.preventDefault();
	// Get value from search input
	var searchInputValue = $('#searchSource').val();
	// Search the list and if it matches display it, else hide it
	$('.dataSourceUl li').hide().find('label:contains_ci(' + searchInputValue + ')').parents('.dataSourceUl li').show();
});

$(".showR1").on("click", "img, span", function(){
	$("#rightPropSec").hide();
	$("#rightContSec").css({"height":"100%"});
	$(".selDataTreeList>li>.subList").stop().slideUp("fast");
	setTimeout(function(){
		var rContHgt = $("#rightContSec").height();
		var treeSrcTop = $(".treeSourceUlHld").position().top;
		var tabs3Top = $("#tabs3").position().top;
		var metaTop1 = $("#clsMetaData").position().top;
		var metaTop2 = $("#clsManualQuery").position().top;
		var propSecHgt = 42;
		var paddinGMargin = 30;
		var marginValue = 20;
		if($("#clsMetaData").is(":visible")){
			$("#clsMetaData").height((rContHgt+12)-(treeSrcTop + metaTop1));
			$(".treeSourceUlHld").height((rContHgt)-(treeSrcTop + metaTop1 + paddinGMargin));
		}
		if($("#clsManualQuery").is(":visible")){
			//$("#clsManualQuery").height((rContHgt+25)-(tabs3Top + metaTop2));
			$("#clsManualQuery").height((rContHgt)-(metaTop2+marginValue));
		}
		if($(".folderScreen").is(":visible")){
			var headHgt = $(".r1folderHld.contai .VcRight1Head").height();
			$(".chooseColForFolder.VcRight1Body").height(rContHgt -(headHgt+20));
		}
		var topPosition = $("#clsSqlQuery").position().top;
		var rContHgt = $("#rightContSec").height();
		var paddingMargin = 20;
		$("#clsSqlQuery").height(rContHgt-(topPosition+paddingMargin));
		var clsSqlQryHgt = $("#clsSqlQuery").height();
		var clsSqlQryHeadHgt = $("#clsSqlQuery .VcRight1Head").height();
		var margin = 10;
		$(".dataSourceUlHld").height(clsSqlQryHgt - (clsSqlQryHeadHgt+margin));
		$("#clsStagingQuery1").height(rContHgt-(topPosition+paddingMargin));
	}, 500);
	if($(this).parents("h3").next("div.ui-accordion-content").find(".subList").length){
		$(this).parents("h3").next("div.ui-accordion-content").find(".placeholderText").hide();
	}
	if(!$(".selDataTreeList li").length){
		$(".selDataTreeListHld").hide()
	}else{
		$(".selDataTreeListHld").show()
	}
});

$(".dataSrcList").on("click", function(){
	var leftBody =$('.VcBodyLeft').outerHeight();
	var accCnt =$('.VcBodyLeft > #accordion > div').length;
	var accHeader =$('.VcBodyLeft > #accordion > h3').height();
	var actual = leftBody - (accHeader*accCnt)+"px";
	$('.VcBodyLeft #accordion > div').height(actual);
	if($(".selDataSourceList>li").length){
		$(".selData").hide();
	}
});
var selecteddsarr = [];
$(".SapplyBtn").on("click", function(){
	if(!$(".dataSrcChk:checked").length){
		$.msgBox({
			title:"Data Source",
			content:"Please select Data Source",
			type:"error"
		});
	}else{
		selecteddsarr = [];
		$(".addDataSource").hide();
		$(".dataSourceList").show();
		$(".selDataSourceList .dataSrc").each(function(){
			var thisText = $(this).find(".dbIcon").text();
			selecteddsarr.push(thisText);
		});
		$(".selDataSourceList li").remove();
		$(".dataSourceUl input[type='checkbox']:checked").each(function(i){
			var thisVal = $(this).parent("label").find(".dbNme").text();
				$(".selDataSourceList").append("<li class='dataSrc treeLi' id='ds_"+$.trim(thisVal)+"' ><a href='javascript:;' class='dbIcon treeA'><i class='fa fa-database' aria-hidden='true'></i>"+$.trim(thisVal)+"<i class='delCol fa fa-times' aria-hidden='true'></i></a></li>");
		});
		
		if($(".dataSrc").length){
			$("#selData").hide();
		}else{
			$("#selData").show();
		}
		$(".metaDataSrc option").remove();
		$(".selDataSourceList>li").each(function(i, e){
			var thisVal = $(this).find(".dbIcon").text();
			if ($.inArray(thisVal, selecteddsarr) == -1) selecteddsarr.push(thisVal);	
			$(".metaDataSrc").append("<option value="+$.trim(thisVal)+">"+$.trim(thisVal)+"</option>");
		});
	}
});

treeUl = $('.treeSourceUl');
viewUl = $('.viewSourceUl');
function fnEnterAlphaNumbersplLocal(e,vfield){
	try {
	    if (window.event) {
	        var charCode = e.keyCode;
	    }else if (e) {
	        var charCode = e.which;
	    }else { return true; }
	    if ((charCode > 64 && charCode < 91) || (charCode > 96 && charCode < 123) || (charCode == 8 && charCode != 46) || (charCode > 47 && charCode < 58) || (charCode == 0) || (charCode == 95)||(charCode == 46) ){
	    	var start = vfield.selectionStart,
	        end = vfield.selectionEnd;
	    	vfield.value = vfield.value.toUpperCase()
	    	vfield.setSelectionRange(start, end);
	        return true;
	    }else{
	        return false;
		}
	}catch (err) {
	    alert(err.Description);
	}
}
function afterLoad(index){
	$(".rightScreen").hide();
	$(".rightScreen.treeScreen").show();
	$(".dbIcon:eq("+index+")").addClass("activeDs");

	getActDbIndex = $(".activeDs").parent().index();
	activeDB= $(".dbIcon.activeDs").text();
	$(".metaDataSrc option").remove();
	$(".selDataSourceList>li").each(function(i){
		var thisVal = $(this).find(".dbIcon").text();	
		$(".metaDataSrc").append("<option value="+$.trim(thisVal)+">"+$.trim(thisVal)+"</option>");
	});
	$(".metaDataSrc option").eq(getActDbIndex).attr("selected", true);
}

$(".selDataSourceList").on("click", ".dataSrc .dbIcon", function(){
	$(".dbIcon").removeClass("activeDs");
	$(this).addClass("activeDs");
	getActDbIndex = $(".activeDs").parent().index();
	activeDB= $(".dbIcon.activeDs").text();
	$("#clsManualQuery textarea").val('');
	dataSourceOnChange('');
	$(".metaDataSrc").trigger("liszt:updated");
});

$(".folderHld").on("click", ".collapseUl", function(e){
	var slideUl = $(this).parent("h4.setFolder").next("ul");
	if($(slideUl).is(":visible")){
		$(slideUl).stop().slideUp();
	}else{
		$(slideUl).stop().slideDown();
	}
	return false;
});
$(".treeSourceUl, .viewSourceUl, .manualQueryUl").on("click", "li>ul>li>label>.treeSrcChk", function(){
	numberOfCheckbox = 0;
	numberOfCheckboxChkd = 0;
	if($(this).is(":checked")){
		$(this).parent(".chkcontainer").siblings("ul.subList").find(".treeSrcChk").attr("checked", true);
	}else{
		$(this).parent(".chkcontainer").siblings("ul.subList").find(".treeSrcChk").attr("checked", false);
	}
});
//populate relation fields from the data attribute
$(".relationList").on("click", ".fromToTblLblHld>li", function(){
	$(".data-fromtable").val($(this).attr("data-fromtable"));
	$(".data-totable").val($(this).attr("data-totable"));
	$(".data-jointype").val($(this).attr("data-jointype"));
	$(".data-vcrstatus").val($(this).attr("data-vcrstatus"));
	$(".data-joinstr").val($(this).attr("data-joinstr"));
	$(".data-filtercnd").val($(this).attr("data-filtercnd"));
	$('.relationshipHld select').trigger("liszt:updated");
});

function checkClassExistance(tempAliasName){
	if($(".selDataTreeListHld").find(".tbl_"+tempAliasName).length){
		return 0;
	}else{
		return 1;
	}
}

$(".duplicateBtnHld").on("click", ".addExiColBtn", function(){
	buildTableTree();
	if($(".selDataTreeList li").length<=0){
		$(".selDataTreeListHld").hide();
	}
	var duplicateTableName = $(".duplicateTreeUl>li>label:eq(1)>a").text().trim();
	$.msgBox({
		title: duplicateTableName,
	    content:"Update successful",
	    type:"success"
	});
});

//add remove active class for folder tree
//build folder structure in left pan
$(".r1folderHld").on("click", ".fApplyBtn", function(){
	$(".selFolderTree.actFolder").parent().next(".folderUl").remove();
	$(".selFolderTree.actFolder").parent().after("<ul class='folderUl'></ul>");
	buildFolderLTree();
	$(".selFolderTree.actFolder").parent().next(".folderUl").show();
});
$(".selDataTreeList").on("click", ".checkedTable a", function(){
	$(this).next(".treeSubList").stop().slideToggle("400");
	$(".propSec, .VcRight2").stop().fadeOut("fast");
	$(".propSec.treeProp").stop().fadeIn("fast");
});
$("tabs2").on("click", "ul.x-tab-strip.x-tab-strip-top li:eq(1)", function(){
	$("#rightPropSec").hide();
	$("#rightContSec").css({"height":"100%"});
	setTimeout(function(){
		var tabContHgt = $(".tabcontent:visible").height();
		var tabPanHdrHgt = $(".x-tab-panel-header.x-unselectable:visible").outerHeight();
		var dropDownHldHgt = $(".VcRight1Head:visible").outerHeight();
		var rightScreenHgt = $(".rightScreen:visible").outerHeight();
		$(".tabcontent:visible").outerHeight(initialRightScrHgt-(dropDownHldHgt-11));
		$(".VcRight1Body:visible").outerHeight(initialRightScrHgt - (tabPanHdrHgt+dropDownHldHgt+30));
	}, 1000)
});

$(".treeList").on("click", ".tabTableName", function(){
		showProgressBar();
		var that = $(this);
		getDataType = $(this).parent().parent().attr("data-datatype");
		getDataColXml = $(this).parent().parent().attr("data-columnxml");
		getThisLabel = $(this).parent().parent().attr("data-tablename");
		getThisDataSrc = $(this).parent().parent().attr("data-datasource");
		tableNameForDuplicateTree = $(this).parent().parent().attr("data-aliasname");
		var vcqdQueryId = $(this).parent().parent().attr("data-queryid");
		var inx= $(this).parent().parent().index();

		var currentLeftTreeArray = [];
		if(getDataType=='T'){
			getHiddenIpVal = "hTxt_"+getThisDataSrc+"_TreeUlLi";
		}else if(getDataType=='V'){
			getHiddenIpVal = "hTxt_"+getThisDataSrc+"_ViewUlLi";
		}else{
			getHiddenIpVal = "hTxt_"+getThisDataSrc+"_MqUlLi";
		}
		$(".rightScreen").hide();
		//showProgressBar();
		setTimeout(function(){
			if($("#"+getHiddenIpVal).length && $("#"+getHiddenIpVal).val() !="" &&  $("#"+getHiddenIpVal).val() !="undefined"){
				$(".duplicateTree").append("<div class='dupHiddn hiddenDiv'>"+$("#"+getHiddenIpVal).val()+"</div>");
				getEqualentRightTree = $(".dupHiddn.hiddenDiv").find("#"+getThisLabel).prop("outerHTML");
				$(".duplicateTreeUl li").remove();
				$(".duplicateTreeUl").attr('id',inx);
				$(".duplicateTreeUl").append(getEqualentRightTree);
				$(".duplicateTreeUl > li").attr('data-columnxml',getDataColXml);
				$(".dupHiddn.hiddenDiv").remove();
				//hideProgressBar1();
			}else{
				if(getDataType == "M"){
					//fnToggleMetaandManualQuery();
					$("#tabs2 ul.x-tab-strip.x-tab-strip-top>li:eq(1)").trigger("click");
					$('#manualQryId').val(vcqdQueryId);
					$("#manualQueryTable").val(getThisLabel);
					$('#htxtTrigger1').val('Y');
					setTimeout(function(){
						fnQueryManualQueryOp();
					}, 500);
					currentLeftTreeArray = [];
					setTimeout(function(){
						that.parent().next().children("li").each(function(){
							var currentColName = $(this).attr("data-colaliasname");
							$("li#"+getThisLabel).find("li#"+currentColName).find(".treeSrcChk").prop("checked", true);
						});
						
					}, 5000);
					
					
				}else{
					$(".duplicateTreeUl li").remove();
					fngetTableList(getThisDataSrc,'');
					$(".duplicateTree").append("<div class='dupHiddn hiddenDiv'>"+$("#"+getHiddenIpVal).val()+"</div>");
					getEqualentRightTree = $(".dupHiddn.hiddenDiv").find("#"+getThisLabel).prop("outerHTML");
					$(".duplicateTreeUl li").remove();
					
					$(".duplicateTreeUl").attr('id',inx);							
					$(".duplicateTreeUl").append(getEqualentRightTree);
					$(".duplicateTreeUl > li").attr('data-columnxml',getDataColXml);
					$(".treeSource, .viewSource").hide()
					$(".duplicateTreeHold").show();
				}
				//hideProgressBar1();
			}
		}, 10);
			fnToggleMetaandManualQuery();
			$(".treeScreen").show();
			$(".metaDataSrc option").remove();
			$(".selDataSourceList>li").each(function(i){ 
				var thisVal = $(this).find(".dbIcon").text();	
				$(".metaDataSrc").append("<option value="+$.trim(thisVal)+">"+$.trim(thisVal)+"</option>");
			});
			$(".selDataTreeList :not(this)").removeClass("curTbl");
			$(this).addClass("curTbl");
			$(".selDataTreeList .tabColumnName").removeClass("actSubTLst");
			$(".propSec").stop().fadeOut("fast");
			$(".propSec.treeProp").stop().fadeIn("fast");
			$(".propSec.treeProp").css({"opacity": "1", "display":"block"});
			$(".treeSource, .viewSource").hide()
			$(".duplicateTreeHold").show();
			$(".duplicateTreeUl>li>label>.collapseUl").text(tableNameForDuplicateTree);
			$(".treeProp .ipHld").val("");
			$(".colProp .ipHld").val("");
			var thisParPar = $(this).parent().parent();
			$("#data-tableid").val($(thisParPar).attr("data-tableid"));
			$("#data-tablename").val($(thisParPar).attr("data-tablename"));
			$("#data-aliasname").val($(thisParPar).attr("data-aliasname"));
			$("#data-basetableflag").val($(thisParPar).attr("data-basetableflag"));
			$("#data-queryid").val($(thisParPar).attr("data-queryid"));
			$("#data-sorttree").val($(thisParPar).attr("data-sorttree"));
			$("#data-vctstatus").val($(thisParPar).attr("data-vctstatus"));
			$("#data-columnxml").val($(thisParPar).attr("data-columnxml"));

			//$(".propLblHld .SrcChk[value=N]").prop("checked", false);
			$(".treeProp .SrcChk").each(function(){
				if($(this).val()=="Y"){
					$(this).attr("checked", true);
					$(this).prop("checked", true);
				}else{
					$(this).attr("checked", false);
					$(this).prop("checked", false);
				}
			});
			$(".TapplyBtn").hide();
			$(".CloneApplyBtn").show();
		
			/* $(".duplicateTreeHold .duplicateTree .duplicateTreeUl > li > ul > li").each(function(){
				$(this).find(".treeSrcChk").attr("checked", false);
			}); */
			$(".duplicateTreeHold .treeSrcChk").attr("checked", false);
			$(".treeProp .ipHld").each(function(i){
				if($(this).val()=="null" || $(this).val()=="NULL"){
					$(this).val("");
				}
			});
			if($(this).parent().parent().attr("data-datatype")=='M'){
				fnManualQueryIdResult();
			}
			var thisDataSrc = $(this).parents("li").attr("data-datasource");
			$("#rightPropSec").show();
			$("#rightContSec").css({"height":"90%"});
			var metaHgt = $("#clsMetaData").height();
			$("#rightPropSec").height(36);
			$(".VcBodyRight .overlay").fadeOut("500");
			$(".expandIcon").removeClass("hiddenArw");
			$(".collapseIcon").addClass("hiddenArw");
			$("#data-vctstatus").val('0');
			$("#data-vctstatus").trigger("liszt:updated");
			setTimeout(function(){
				var rContHgt = $("#rightContSec").height();
				var treeSrcTop = $(".treeSourceUlHld").position().top;
				var tabs3Top = $("#tabs3").position().top;
				var metaTop1 = $("#clsMetaData").position().top;
				var metaTop2 = $("#clsManualQuery").position().top;
				var tab3HeadHgt = $("#tabs3 .x-tab-panel-header.x-unselectable").height();
				var tabContHeadHgt = $("#clsManualQuery .VcRight1Head").outerHeight();
				var propSecHgt = 42;
				var paddinGMargin = 30;
				if($("#clsMetaData").is(":visible")){
					$("#clsMetaData").height((rContHgt+12)-(treeSrcTop + metaTop1));
					$(".treeSourceUlHld").height((rContHgt+10)-(treeSrcTop + metaTop1 + propSecHgt));
				}
				if($("#clsManualQuery").is(":visible")){
					$("#clsManualQuery").height((rContHgt+propSecHgt)-(tabs3Top + metaTop2 + paddinGMargin - 12));
					$("#clsManualSqlQuery").height((rContHgt+propSecHgt)-(tabContHeadHgt + tabs3Top + metaTop2 + paddinGMargin + 63));
				}
				$(thisParPar).find("ul.subList li").each(function(i){
					var getThisColName = $(this).attr("data-colname");
					$(".duplicateTreeHold li#"+getThisColName).children().find(".treeColChk").prop("checked", true);
				});
				hideProgressBar();
			}, 500);
});
$("#rightPropSec").on("change", "#data-coldisplaytype", function(){
	var getColAttrDisplayType = $("#data-coldisplaytype").val();
	if(getColAttrDisplayType=="N"){
		$("#data-coldisplaytype").val("N");
		$("#data-colattributetype").val("M");
		$("#data-colformattype").val("3");
		$("#data-colformattype option").each(function(){
			if($(this).val() != "3" && $(this).val() != "4"){
				$(this).attr("disabled", true);
			}else{
				$(this).attr("disabled", false);
			}
		});
	}else if(getColAttrDisplayType=="D"){
		$("#data-coldisplaytype").val("D");
		$("#data-colattributetype").val("A");
		$("#data-colformattype").val("25");
		$("#data-colformattype option").each(function(){
			if($(this).val() == "3" || $(this).val() == "4"){
				$(this).attr("disabled", true);
			}else{
				$(this).attr("disabled", false);
			}
		});
		$("#data-colformattype option").each(function(){
			if($(this).val() == "A" || $(this).val() == "I"){
				$(this).attr("disabled", false);
			}else{
				$(this).attr("disabled", true);
			}
		});
	}else if(getColAttrDisplayType=="T"){
		$("#data-coldisplaytype").val("T");
		$("#data-colattributetype").val("A");
		$("#data-colformattype").val("1");
		$("#data-colformattype option").each(function(){
			$(this).attr("disabled", false);
		});
	}else if(getColAttrDisplayType=="Y"){
		$("#data-coldisplaytype").val("Y");
		$("#data-colattributetype").val("A");
		$("#data-colformattype option").attr("disabled", false);
		$("#data-colformattype").val("-1");
	}else{
		$("#data-colformattype option").attr("disabled", false);
		$("#data-colformattype").val("-1");
	}
});

/*28-8-2018 changes starts*/
/*$("#rightPropSec").on("change", "#data-colType", function(){
	if($("#data-colType").val()=="T"){
		$("#data-colexperssiontype").val("DBCOL");
		$("#data-colexperssiontype option").each(function(){
			if($(this).val() == "DBSQL" || $(this).val() == "EXP"){
				$(this).attr("disabled", true);
			}else{
				$(this).attr("disabled", false);
			}
		});
	}else{
		$("#data-colexperssiontype").val("DBSQL");
		$("#data-colexperssiontype option").each(function(){
			if($(this).val() == "DBSQL" || $(this).val() == "EXP"){
				$(this).attr("disabled", false);
			}else{
				$(this).attr("disabled", true);
			}
		});
	}
});*/

/*$("#rightPropSec").on("change", "#data-coldisplaytype", function(){
	if($("#data-coldisplaytype").val()=="T" || $("#data-coldisplaytype").val()=="D"){
		$("#data-colattributetype option").each(function(){
			if($(this).val() == "A" || $(this).val() == "I"){
				$(this).attr("disabled", false);
			}else{
				$(this).attr("disabled", true);
			}
		});
	}else{
		$("#data-colattributetype option").each(function(){
			$(this).attr("disabled", false);
		});
	}
});
*/
/*28-8-2018 changes ends*/

function showPropSection(){
	setTimeout(function(){
		var rightContTreTop = "";
		var tabTopPosition = $(".tabcontent").position().top;
		var headHgt = $(".VcRight1Head:visible").outerHeight(true);
		var propSecHgt = $("#rightPropSec").height();
		var rightContHgt = $("#rightContSec").outerHeight();
		var headPanHgt = $("#tabs2 .x-tab-panel-header.x-unselectable").outerHeight();
		var rightContTreHgt = $(".VcRight1Head:visible").outerHeight();
		$(".tabcontent").height((rightContHgt+5)-(tabTopPosition + propSecHgt + headHgt));
		var visibleTabContHgt = $(".tabcontent:visible").height();
		var rightBodyTop = $(".VcRight1Body:visible").position().top;
		$(".VcRight1Body:visible").height(visibleTabContHgt-(rightBodyTop+ headHgt + 10));
		$("#tabs3").height(visibleTabContHgt-rightBodyTop)

		var propsecHgt = $("#rightPropSec").height();
		var rightContHgt = $("#rightContSec").height();
		var headerHeight = $(".r1folderHld.contai .VcRight1Head").height();
		$("#rightContSec").height(rightContHgt - (propsecHgt + 10));
		$(".chooseColForFolder.VcRight1Body").height(rightContHgt-(headerHeight+propsecHgt + rightBodyTop));
	}, 1000);
	
};
var clickCount="";
$(".folderList1").on("click", ".addFolderSrc", function(){
	clickCount=clickCount+1;
	if(tableName.length<=0){
		$(".r1folderHld").hide();
		$(".propSec.folderProp").stop().fadeOut("fast");
		return false;
	}
	else{
		$(".propSec").stop().fadeOut("fast");
		$(".propSec").append("<div class='loaderHld'><div class='ajxLoading'></div><div class='loader'></div></div>");
		$(".propSec.folderProp").stop().fadeIn("fast");
		$(".loaderHld").remove();
	}
	$(".folderHld").show();
	$(".folderHld").append("<h4 class='setFolder'><a href='javascript:;' class='selFolderTree collapseUl' data-folderId='' data-folderSort='' data-fldrVcfStatus=''>New Folder</a></h4>");
});
$("select#relFrmTblId").change(function(e){
	$("select#relToTablId option").removeAttr("disabled");
    $("select#relFrmTblId").each(function(i,s){
    	$("select#relToTablId").not(s).find("option[value="+$(s).val().trim()+"]").attr('disabled','disabled');
    	$("#relToTablId, #relFrmTblId").chosen();
    	$("#relToTablId, #relFrmTblId").trigger("liszt:updated");
    });
});
var getAllSelectedTblAlsNme = [];
var tabsRelationList="";
$(".relationList").on("click", ".addRelSrc", function(){
	getAllSelectedTblAlsNme = [];
	$(".propSec").stop().fadeOut("fast");
	//showPropLoader();
	$(".propSec.relationsProp").stop().fadeIn("fast");
	$(".selDataTreeList>li").each(function(){
		var thisTblAlsName = $(this).attr("data-aliasname");
		getAllSelectedTblAlsNme.push(thisTblAlsName);
	});
	$("#relFrmTblId, #relToTablId").empty();
	$("#relFrmTblId").append("<option value='-1'>-Select-</option>");
	$("#relToTablId").append("<option value='-1'>-Select-</option>");
	for(i=0; i<getAllSelectedTblAlsNme.length; i++){
		$("#relFrmTblId").append("<option value='"+getAllSelectedTblAlsNme[i]+"'>"+getAllSelectedTblAlsNme[i]+"</option>");
		$("#relToTablId").append("<option value='"+getAllSelectedTblAlsNme[i]+"'>"+getAllSelectedTblAlsNme[i]+"</option>");
	}
	$("#relToTablId, #relFrmTblId").chosen();
	$("#relToTablId, #relFrmTblId").trigger("liszt:updated");
	
	/* $("#relToTablId").chosen().trigger("liszt:activate");
	$("#relToTablId").trigger("chosen:updated"); */
	if($(".fromToTblLblHld>li").length){
		$(".fromToTblLblHld").prev(".placeholderText").hide();
	}
	var getRightContHgt = $("#rightContSec").height();
    setTimeout(function(){
    	$(".relationshipHld.VcRight1Body").outerHeight(getRightContHgt-43);	
    }, 300);
	//hidePropLoader();
    if(!stringHasValue(tabsRelationList)){
		tabsRelationList = new Ext.TabPanel({
		    renderTo: 'tabsRelationList',
		       width:'100%',
		       activeTab: 0,
		       margin:'10 0 0 10',
		       frame:true,
		       defaults:{autoHeight: true},
		       items:[
		           {contentEl:'clsRelation', title: 'Realtionship',id:'tabRelation'},
		       ]
		   });
  	}
  	document.getElementById('tabsRelationList').style.display="block";
  	$("#relVcrStatus").val("0");
  	$('#relVcrStatus').trigger("liszt:updated");
});
$(".hashList").on("click", ".addHashSrc", function(){
	$(".propSec").stop().fadeOut("fast");
	//showPropLoader();
	$(".propSec.hashProp").stop().fadeIn("fast");
	$(".loaderHld").remove();
	//hidePropLoader();
});
//add new folder
$("input.folderName").on("blur", function(){
	newFolderName = "";
	newFolderName = $(".folderName").val();
	if(newFolderName!=""){
		$(".folderHld").append("<div class='newFl'><h4 class='setFolder'><a href='javascript:;' class='selFolderTree collapseUl' data-folderId='' data-folderSort='' data-fldrVcfStatus=''>"+ newFolderName +"</a><i class='addCol fa fa-plus' aria-hidden='true' title='Add Columns'></i><i class='delCol fa fa-times' aria-hidden='true'></i><input type='text' class='renameFolder' maxlength='30' /></h4></div>");
		$(".folderHld").show();
		$(".folderList1 .placeholderText").hide();
	}
	var thisFldrLength = $(".folderHld .newFl").length;
	$(".newFl:last-child a").attr("data-folderId", thisFldrLength);
	$(".folderName").val("");
});

var DELAY = 700, clicks = 0, timer = null;
	$(".folderList1").on("click", ".addCol", function(e){
		var getThisName = $(this).text();
		$(".folderList1 a").removeClass("actFolder");
		$(this).prev().addClass("actFolder");
		var $this = $(this);
       clicks++;  //count clicks
       if(clicks === 1) {
           timer = setTimeout(function() {
        		var vcRBodyHgt = $(".VcBodyRight").outerHeight();
        		var vcRHeadHgt = $(".selectedFolder").outerHeight();
        		var propSecHgt = "";
        		var footHgt = $(".r1folderHld .VcRight1Foot").outerHeight();
        		
        		if($("#rightPropSec").is(":visible")==false){
        			propSecHgt=66;
        			$("#rightContSec").outerHeight(vcRBodyHgt);
        		}else{
        			propSecHgt = $("#rightPropSec").outerHeight();
        			$("#rightContSec").outerHeight(vcRBodyHgt);
        		}
        		
        		buildRightFolderTable();
        		$(".r1folderHld").fadeIn("fast");
        		$this.parent().next("ul.folderUl").find("li").each(function(i){
        			var getThisAliasName = $this.attr("data-colaliasname");
        			var tblAlsName = $this.attr("data-tablealsname");
        			$(".folderSourceUl li[data-aliasname="+tblAlsName+"] .subList li[data-colaliasname="+getThisAliasName+"]>label .SrcChk").trigger("click");
        		});
        		$("ul.folderUl").hide();
        		$this.parent().next("ul.folderUl").show();
        		$(".chooseColForFolder.VcRight1Body").outerHeight(vcRBodyHgt - (vcRHeadHgt+30 + footHgt+propSecHgt));
        		$(".selectedFolder span").text(getThisName);
        		$(".propSec").hide();
        		$("#data-folderId").val($this.attr("data-folderId"));
        		$("#data-folderSort").val($this.attr("data-folderSort"));
        		$("#data-fldrVcfStatus").val($this.attr("data-fldrVcfStatus"));
        		$("#rightPropSec, .propSec.folderProp").show();
        		$(".selectedFolder .fApplyBtn, .chooseColForFolder").css({"visibility":"visible"});
        		showPropSection();
               clicks = 0;             //after action performed, reset counter
           }, DELAY);
       } else {
           	clearTimeout(timer);    //prevent single-click action
           	$(".renameFolder").hide();
           	$this.parent().find(".renameFolder").show();
          	$(".r1folderHld").fadeIn("fast");
          	curFolVal = $this.text();
          	$(".renameFolder").val(curFolVal);
           clicks = 0;             //after action performed, reset counter
       }
   })
   .on("dblclick", function(e){
       e.preventDefault();  //cancel system double-click event
	});
	$(".rightScreen #tabs2").on("click", ".x-tab-strip-text", function(){ 
		setTimeout(function(){
			 var tabRight = $("#rightContSec").outerHeight();
			 var tab3Top = $('#tabs3').position().top;
			 var tab2Top = $('#tabs2').position().top;
			 var tab3Strip = $('#tabs3 .x-tab-panel-header').outerHeight(true);
			 var tab2Strip = $('#tabs2 .x-tab-panel-header.x-unselectable').outerHeight(true);
			 var treeFoot = $('#treeFoot').outerHeight(true);
			 var treeSrcheadHgt = 42;
			 var padding = 16;
			 var marginTopBottom = 32;
			 $('#clsManualSqlQuery, #clsManualStagingQuery1, #clsManualStagingQuery2, #clsManualStagingQuery3, #clsManualPostQuery').outerHeight(tabRight -(tab3Top+tab3Strip+150-64));
			 //$("#clsManualQuery").height((tabRight +  padding) - (tab3Top + tab3Strip));
			 $("#clsManualQuery").height((tabRight) - (tab3Strip + marginTopBottom));
			 $("#clsMetaData").height((tabRight +  padding) - (tab2Top + tab2Strip + treeSrcheadHgt));
			 $(".treeSourceUlHld").height((tabRight) - (tab2Top + tab2Strip + treeSrcheadHgt + padding + 10));
		}, 100);
	});
$(".folderHld ").on("blur", ".renameFolder", function(){
	var newFolderName = $(this).val();
	$(".renameFolder").hide();
	$(this).parent().find(".selFolderTree").text(newFolderName);
})
$( ".folderHld" ).on("mouseover", "h4.setFolder", function() {
	$(this).find(".delCol").css("display", "inline-block");
});
$( ".folderHld" ).on("mouseout", "h4.setFolder", function() {
	$(this).find(".delCol").css("display", "none");
});
//Master select for right folder tree
$(".folderSourceUl").on("click", ".folderTblChk", function(){
	if($(this).is(":checked")){
		$(this).parents(".chkFolder").find(".folSubList").find(".folderColChk").attr("checked", true);
		$(this).parent().find(".partialCheck").remove();
	}else{
		$(this).parents(".chkFolder").find(".folSubList").find(".folderColChk").attr("checked", false);
		$(this).parent().find(".partialCheck").remove();
	}
});
//master select checkbox
$(".treeSourceUlHld").on("click", ".treeSourceUl>li>label>.treeSrcChk", function(){
	if($(this).is(":checked")==true){
		$(this).parent().parent().find(".treeSrcChk").attr("checked", true);
		$(this).parent().parent().find(".partialCheck").remove();
	}else{
		$(this).parent().parent().find(".treeSrcChk").attr("checked", false);
		$(this).parent().parent().find(".partialCheck").remove();
	}
});
$(".treeSourceUlHld").on("click", ".viewSourceUl>li>label>.treeSrcChk", function(){
	if($(this).is(":checked")==true){
		$(this).parent().parent().find(".treeSrcChk").attr("checked", true);
		$(this).parent().parent().find(".partialCheck").remove();
	}else{
		$(this).parent().parent().find(".treeSrcChk").attr("checked", false);
		$(this).parent().parent().find(".partialCheck").remove();
	}
});

$(".chooseColForFolder").on("click", ".folderSourceUl>li>label>.treeSrcChk", function(){
	if($(this).is(":checked")==true){
		$(this).parent().parent().find(".treeSrcChk").attr("checked", true);
	}else{
		$(this).parent().parent().find(".treeSrcChk").attr("checked", false);
	}
});
$(".chooseColForFolder").on("click", ".folSubList .treeSrcChk", function(){
	if($(this).is(":checked")==true){
		$(this).parents(".folSubList").prev().find(".treeSrcChk").attr("checked", true);
	}else{
		$(this).parents(".folSubList").prev().find(".treeSrcChk").attr("checked", false);
	}
});
//Check uncheck parent table
$(".treeview, .selDataViewListHld, .selDataTreeListHld, .duplicateTreeUl, .manualQueryUl, .folderSourceUl").on("click", ".subList .treeColChk", function(){
	var checkedBoxLgth = $(this).parent().parent().parent().find(".treeColChk:checked").length;
	var totalChkBoxLeng = $(this).parent().parent().parent().find(".treeColChk").length;
	var thisParentsPrevPrev = $(this).parents(".subList").prev().prev();
	if($(this).parents(".subList").find(".treeColChk:checked").length){
		$(thisParentsPrevPrev).find(".treeTblChk").attr("checked", true);
	}else{
		$(thisParentsPrevPrev).find(".treeTblChk").attr("checked", false);
	}
	if(totalChkBoxLeng>checkedBoxLgth){
		if(!$(thisParentsPrevPrev).find(".treeTable").parent().find(".partialCheck").length){
			$(thisParentsPrevPrev).find(".treeTable").next("span").after("<div class='partialCheck'></div>");
		}else if(!$(thisParentsPrevPrev).find(".treeView").parent().find(".partialCheck").length){
			$(thisParentsPrevPrev).find(".treeView").next("span").after("<div class='partialCheck'></div>");
		}
		
	}
	else if(totalChkBoxLeng==checkedBoxLgth){
		$(thisParentsPrevPrev).find(".treeTable").parent().find(".partialCheck").remove();
		$(thisParentsPrevPrev).find(".treeTable").parent().find(".treeTblChk").attr("checked", true);
		$(this).parents(".treeview").find(".Table").attr("checked", true);
		$(this).parents(".treeview").find(".View").attr("checked", true);
	}
	if(checkedBoxLgth==0){
		$(thisParentsPrevPrev).find(".treeTable").parent().find(".partialCheck").remove();
		$(thisParentsPrevPrev).find(".treeTable").parent().find(".treeTblChk").attr("checked", false);
		$(this).parents(".treeview").find(".View").attr("checked", false);
		$(this).parents(".treeview").find(".Table").attr("checked", false);
	}
});

//Add check partial check for the master(Table/View) checkbox in the Tree--left menu

$(".treeview").on("click", ".subList .subList .treeColChk", function(){
	if($(this).parents("#viewTreeParent").length){
		var viewTreeParentPartialCheckedLength = $("#viewTreeParent").children(".subList").children("li").find(".partialCheck").length;
		var viewTreeParentCheckedLength = $("#viewTreeParent").children(".subList").children("li").find(".treeTblChk:checked").length;
		var viewTreeParentOverallCheckBoxLength = $("#viewTreeParent").children(".subList").children("li").find(".treeTblChk").length
		if(viewTreeParentOverallCheckBoxLength>viewTreeParentPartialCheckedLength){
			if(!$("#viewTreeParent>label").find(".partialCheck").length){
				$("#viewTreeParent>label .parentTable").next("span").after("<div class='partialCheck'></div>");
			}
		}if(viewTreeParentOverallCheckBoxLength==viewTreeParentCheckedLength && viewTreeParentPartialCheckedLength==0){
			$("#viewTreeParent>label .treeSrcChk").prop("checked", true);
			$("#viewTreeParent>label").find(".partialCheck").remove();
			$("#viewTreeParent>label").find(".View").attr("checked", true);

		}else if(viewTreeParentOverallCheckBoxLength>viewTreeParentCheckedLength && viewTreeParentCheckedLength != 0){
			if(!$("#viewTreeParent>label").find(".partialCheck").length){
				$("#viewTreeParent>label .parentTable").next("span").after("<div class='partialCheck'></div>");
			}
			$("#viewTreeParent>label .treeSrcChk").prop("checked", true);
		}else if(viewTreeParentPartialCheckedLength==0){
			$("#viewTreeParent>label .treeSrcChk").prop("checked", false);
			$("#viewTreeParent>label").find(".partialCheck").remove();
			$("#viewTreeParent>label").find(".View").attr("checked", false);
		}
	}
	if($(this).parents("#tableTreeParent").length){
		var tableTreeParentPartialCheckedLength = $("#tableTreeParent").children(".subList").children("li").find(".partialCheck").length;
		var tableTreeParentCheckedLength = $("#tableTreeParent").children(".subList").children("li").find(".treeTblChk:checked").length;
		var tableTreeParentOverallCheckBoxLength = $("#tableTreeParent").children(".subList").children("li").find(".treeTblChk").length;

		if(tableTreeParentOverallCheckBoxLength > tableTreeParentPartialCheckedLength){
			if(!$("#tableTreeParent>label").find(".partialCheck").length){
				$("#tableTreeParent>label .parentTable").next("span").after("<div class='partialCheck'></div>");
			}
		}else if(tableTreeParentOverallCheckBoxLength == tableTreeParentPartialCheckedLength && tableTreeParentPartialCheckedLength == 0){
			$("#tableTreeParent>label .treeSrcChk").prop("checked", true);
			$("#tableTreeParent>label").find(".partialCheck").remove();
			$("#tableTreeParent>label").find(".Table").attr("checked", true);
		}else if(tableTreeParentOverallCheckBoxLength>tableTreeParentCheckedLength && tableTreeParentCheckedLength !=0){
			if(!$("#tableTreeParent>label").find(".partialCheck").length){
				$("#tableTreeParent>label .parentTable").next("span").after("<div class='partialCheck'></div>");
			}
			$("#tableTreeParent>label .treeSrcChk").prop("checked", true);

		}else if(tableTreeParentPartialCheckedLength == 0){
			$("#tableTreeParent>label .treeSrcChk").prop("checked", false);
			$("#tableTreeParent>label").find(".partialCheck").remove();
			$("#tableTreeParent>label").find(".Table").attr("checked", false);
		}
	}
})

//Partial check for parent table
$(".treeSourceUlHld").on("click", ".treeTblChk", function(){
	var checkedBoxLgth = $(this).parents("ul.subList").find(".treeTblChk:checked").length;
	var totalChkBoxLeng = $(this).parents("ul.subList").find(".treeTblChk").length;
	if($(this).is(":checked")==false){
		$(this).parent().find(".partialCheck").remove();
	}
	if(totalChkBoxLeng>checkedBoxLgth){
		$(this).parents(".treeview").find(".parentTable").next("span").after("<div class='partialCheck'></div>");
		$(this).parents(".treeview").find(".parentView").next("span").after("<div class='partialCheck'></div>");
		
	}
	if(totalChkBoxLeng==checkedBoxLgth){
		$(this).parents(".treeview").find(".parentTable").parent().find(".partialCheck").remove();
		$(this).parents(".treeview").find(".parentView").parent().find(".partialCheck").remove();
		$(this).parents(".treeview").find(".parentTable").prev(".treeSrcChk").prop("checked", true);
		$(this).parents(".treeview").find(".parentView").prev(".treeSrcChk").prop("checked", true);
	}
	if(checkedBoxLgth==0){
		/* $(this).parents(".treeview").find(".parentTable").parent().find(".partialCheck").remove();
		$(this).parents(".treeview").find(".parentView").parent().find(".partialCheck").remove(); */
		$("#tableTreeParent").find(".partialCheck").remove();
		$("#viewTreeParent").find(".partialCheck").remove();
		$(this).parents(".treeview").find(".parentTable").prev(".treeSrcChk").prop("checked", false);
		$(this).parents(".treeview").find(".parentView").prev(".treeSrcChk").prop("checked", false);
	}
});
//master check for left table and view table
$(".selDataViewListHld, .selDataTreeListHld, .duplicateTreeUl, .manualQueryUl, .folderSourceUl").on("click", ".treeTblChk", function(){
	if($(this).is(":checked")==true){
		$(this).parents("li").find(".treeColChk").attr("checked", true);
		$(this).parent().find(".partialCheck").remove();
	}
	else{
		$(this).parents("li").find(".treeColChk").attr("checked", false);
		$(this).parent().find(".partialCheck").remove();
	}
});
$(".treItm").on("click", function(){
	var thisIndex = $(this).parent().index();
	$(".treeHld .treItm").removeClass("actTreItm");
	$(this).addClass("actTreItm");
	$(".treeHld .treeRightContent").hide();
	$(".treeHld .treeRightContent").eq(thisIndex).show();
});
$(".r2TreeTabsItm").on("click", function(){
	var thisIndex = $(this).index();
	$(".r2TreeTabsItm").removeClass("actSubTtab");
	$(this).addClass("actSubTtab");
	$(".treeHld .subTtab").hide();
	$(".treeHld .subTtab").eq(thisIndex).show();
});
//Remove relations
$(".fromToTblLblHld").on("click", ".delRelations", function(){
	var getFrmTblId = $(this).parent("li").attr("data-fromtableid");
	var getToTbllId = $(this).parent("li").attr("data-totableid");
	deletedRelations.push(getFrmTblId+","+getToTbllId);
	$(this).parent("li").remove();
});
//Show hide delete icon in relations section
$( ".fromToTblLblHld" ).on("mouseover", "li", function() {
	$(this).find(".delRelations").css("display", "inline-block");
});
$( ".fromToTblLblHld" ).on("mouseout", "li", function() {
	$(this).find(".delRelations").css("display", "none");
});
$(".treeProp, .colProp").on("click", "input[type=checkbox]", function(){
	if($(this).is(":checked")){
		$(this).attr("value", "Y");
	}
	else{
		$(this).attr("value", "N");
	}
});
//show hide delete icon in folder screen
$(".folderHld").on("mouseover", "li", function() {
	$(this).find(".delCol").css("display", "inline-block");
});
$(".folderHld").on("mouseout", "li", function() {
	$(this).find(".delCol").css("display", "none");
});

//detect onchange on table and column input fields
var getCurTblName = "";
$(".treeProp .ipHld").on("change", function(){
	var getThisId = $(this).attr("id");
	getCurTblName = $(this).parents(".propSec").find("#data-aliasname").val();
});
var getCurColName = "";
$(".colProp .ipHld").on("change", function(){
	var getThisId = $(this).attr("id");
	getCurColName = $(this).parents(".propSec").find("#data-colaliasname").val();
});

//Remove active datasource class while selecting through select box
$(".treeRightContentHead").on("change", ".metaDataSrc", function(){
	getActDbIndex = "";
	$(".selDataSourceList .dbIcon").removeClass("activeDs");
})
//enable disable mag input fields based on mag checkbox value
$("#data-colmagenableflag").on("click", function(){
	if($(this).is(":checked")){
		$(".colProp .magGroup").attr("disabled", false);
	}else{
		$(".colProp .magGroup").attr("disabled", true);
	}
});
//rename functionality for duplicate tree
$(".duplicateTreeUl").on("dblclick", ".collapseUl", function(){
	$(this).attr("contenteditable", true);
});
$(".duplicateTreeUl").on("mouseleave", ".collapseUl", function(){
	$(this).attr("contenteditable", false);
});
//clone functionality
$(".duplicateBtn").on("click", function(){
	var colchecked = new Boolean(false); 
	$('.duplicateTreeUl > li:eq(0)').find('ul.subList li').each(function(i){
		/*var tbName =$('.duplicateTreeUl > li:eq(0)').attr("id");
		var colName =$(this).find('label a.collapseUl').text();
		if($(this).find($('.col_'+tbName+'_'+colName+'')).is( ":checked" )==true){
			 colchecked = new Boolean(true); 
		}*/
		if($(this).find('.chkcontainer > .treeSrcChk').is( ":checked" )==true){
			 colchecked = new Boolean(true); 
		}
	});
	
	if(colchecked == false){
		var tbName =$('.duplicateTreeUl > li:eq(0)').attr("id");
		$.msgBox({
		    title:tbName,
		    content:"Choose atleast one column to clone",
		    type:"error",
		    afterClose: function() {}
		});
		return false;
	}
	
	if(colchecked == true){
	
		var renameAppendVal = 0;
		var tblIconSrc = "";
		var getTblIds = [];
		var highestTblId= "";
		$(".selDataTreeList>li").each(function(i){
			var thisId = $(this).attr("data-tableid");
			getTblIds.push(thisId);
			highestTblId = Math.max(...getTblIds);
		});
		var tableName = $(".duplicateTreeUl>li>label .collapseUl").text();
		var perTblName = $(".duplicateTreeUl>li").attr("id");
		var tType = "<i class='fa fa-table' aria-hidden='true'></i>";
		var vType = "<input type='radio' id='treeTab' name='treeTab' style='position: absolute;top: 1px;left:-3px'>";
		var dataType = "T";
		if($(".viewSourceUl>li>ul.subList>li#"+perTblName).length>0){
			dataType = "V";
			tblIconSrc = vType;
		}else if($(".treeSourceUl>li>ul.subList>li#"+perTblName).length>0){
			dataType = "T";
			tblIconSrc = tType;
		}else{
			dataType = "M";
		}
		var tempAliasName = tableName;
		var done = false;
		var returnVal = 0;
		while(!done){
			returnVal = checkClassExistance(tempAliasName);
			if(returnVal==1){
				done = true;
			}else{
				renameAppendVal = renameAppendVal + 1;
				tempAliasName=tempAliasName+renameAppendVal;
			}
		}
		var aliasName = tempAliasName;
		var tblClass = "tbl_"+aliasName;
		var tableStr = "<li title='"+perTblName+"' data-columnxml ='' data-Datatype='"+dataType+"' data-TableId='"+(highestTblId+10)+"' data-TableName='"+perTblName+"' data-AliasName='"+aliasName+"' data-BaseTableFlag='N'  data-QueryID='' data-SortTree='' data-VctStatus='' data-datasource='"+getThisDataSrc+"' data-tblprop='null,"+perTblName+","+aliasName+",N,N,N,N,N,N,N,N,N,N,N,null,null,null,"+dataType+"'><label class='chkcontainer'><input type='checkbox' class='treeSrcChk SrcChk treeTblChk'><span class='itemType'><input type='radio' id='treeTab' name='treeTab' style='position: absolute;top: 1px;left:-3px'/></span><span class='checkmark'></span></label><label class='tbl_"+aliasName+"'><a class='ib ftreeA collapseUl fTableName' href='#'>"+aliasName+"</a><i class='delTbl fa fa-times' aria-hidden='true'></i></label>";
		var colStr = "<ul class='subList'>";
		$(".duplicateTreeUl>li").children("ul.subList").find(".treeColChk:checked").each(function(i){
			var colNme = $(this).parent().next().text();
			var dataColtype = $(this).parent().parent().attr("data-coltype");
			var colClass = "col_"+aliasName+"_"+colNme;
			colStr = colStr + "<li title='"+colNme+"' data-coltype='T' data-colattributetype='"+dataColtype+"' data-coltableid='' data-colid='"+(i+1)+"' data-colname='"+colNme+"' data-colaliasname='"+colNme+"' data-colsortcolumn='"+(i+1)+"' data-coldisplaytype='' data-colattributetype='' data-colexperssiontype='' data-colexperssiontext='' data-colformattype='' data-colmagenableflag='N' data-colmagtype='' data-colmagselections='' data-colmagdefault='' data-colmagqueryid='' data-colmagdisplaycolumn='' data-colmagusecolumn='' data-colfolderids='' data-colvccstatus='0' data-colprop='' data-colidenqueryid='' data-colidenjointype='' data-colidencond='' data-colidenfilter='' data-colidencnt=''><label class='chkcontainer'><input type='checkbox' class='treeSrcChk SrcChk treeColChk'><span class='itemType'><i class='fa fa-columns' aria-hidden='true'></i></span><span class='checkmark'></span></label><label class='col_"+aliasName+"_"+colNme+"'><a class='ib ftreeA collapseUl tabColumnName' href='#'>"+colNme+"</a><i class='delCol fa fa-times' aria-hidden='true'></i></label></li>";
		});
		colStr = colStr + "</ul>"
		tableStr = tableStr + colStr + "</li>";
		$(".selDataTreeList").find("."+tblClass).parent().remove();
		$(".selDataTreeListHld").show();
		$(".selDataTreeList").append(tableStr);
		hideProgressBar1();
		
		var parentIndex =$(".selDataTreeList > li").length-1;
		var tblColumnMetaData =$(".duplicateTreeUl > li:last").attr('data-columnxml');
		moveColumnxmlCheck(0,parentIndex,tblColumnMetaData,"clone");
		
		var duplicateTableName = $(".duplicateTreeUl>li>label:eq(1)>a").text().trim();
		$.msgBox({
			title: duplicateTableName,
		    content:"Clone successful",
		    type:"success"
		});
	}
});

//Show hide table column remove icon
$(".selDataTreeList, .fromToTblLblHld").on("mouseover", "li", function(){
	$(this).children("label").find(".delCol").css("display", "inline-block");
	$(this).children("label").find(".delTbl").css("display", "inline-block");
});
$(".selDataTreeList, .fromToTblLblHld").on("mouseout", "li", function(){
	$(".delCol, .delTbl").css("display", "none");
});
//Manual query clear
$("#clsManualQuery").on("click", ".clearManualQuery", function(){
	$("#clsManualQuery input[type=text]").val("");
	$("#lookUp, #manualQueryStatus").val("-1");
	$("#clsManualQuery textarea").val("");
});

/******************************************************************/
/***** Populate relation fields from saved data attributes *******/
/****************************************************************/

function fnPopulateRelationsFields(elem){
	var dataFromtable = $(elem).attr("data-fromtable");
	var dataTotable = $(elem).attr("data-totable");
	var dataJointype = $(elem).attr("data-jointype");
	var dataVcrstatus = $(elem).attr("data-vcrstatus");
	var dataJoinstr = $(elem).attr("data-joinstr");
	var dataFiltercnd = $(elem).attr("data-filtercnd");
	dataFiltercnd = dataFiltercnd.replace(/"/g , "'");
	$("#relFrmTblId").val(dataFromtable);
	$("#relToTablId").val(dataTotable);
	$("#relJoinType").val(dataJointype);
	$("#relVcrStatus").val(dataVcrstatus);
	$("#relJoinStr").val(dataJoinstr);
	$("#relFilterCnd").val(dataFiltercnd);
	$("select#relToTablId option").removeAttr("disabled");
    $("select#relFrmTblId").each(function(i,s){
    	$("select#relToTablId").not(s).find("option[value="+$(s).val().trim()+"]").attr('disabled','disabled');
    	$("#relToTablId, #relFrmTblId").chosen();
    	$("#relToTablId, #relFrmTblId").trigger("liszt:updated");
    });
	$("#relFrmTblId, #relToTablId, #relJoinType, #relVcrStatus").trigger("liszt:updated");
}

//show hide meta and manual query section based on data type
function fnToggleMetaandManualQuery(){
	if(getDataType=='T' || getDataType=='V'){
		$(".treeMainNav li:eq(1)").hide();
		$(".treeRightContent:eq(1)").hide();
		$(".treeMainNav li:eq(0)").show();
		$(".treeRightContent:eq(0)").show();
	}
	else if(getDataType=='M'){
		$(".treeMainNav li:eq(0)").hide();
		$(".treeRightContent:eq(0)").hide();
		$(".treeMainNav li:eq(1)").show();
		$(".treeRightContent:eq(1)").show();
	}
}
function treeOperations(opt){
	var action = "";
	var treeString = "";
	if(opt=="Add"){
		action = 'addVcTreesColumns.html';
		treeString = leftTreeString();
	}else if(opt=="Delete"){
		action = 'deleteVcTreesColumns.html';
	}else if(opt=="Modify"){
		action = 'modifyVcTreesColumns.html';
		treeString = leftTreeChangesString();
	}
	var queryString = 'dbScriptString='+treeString;
	queryString = queryString+'&catalogId='+document.getElementById('txtCatalogId').value;
	queryString = queryString+'&vcStatus='+document.getElementById('lstVcStatus').value;
}
//form string for choosen table and view
function leftTreeChangesString(){
	var datasourceStr = datasrcLevelStart;
	var tblStr = "";
	var isChanged = false;
	$(".selDataTreeList>li.tblChanged").each(function(i){
		isChanged = true;
		var tblStrTemp = defSeparator+$(this).attr('data-tablename');
		tblStrTemp = tblStrTemp + prpStart;
		var temp = "";
		temp = (document.getElementById('txtCatalogId').value !="")? document.getElementById('txtCatalogId').value : "NULL";
		tblStrTemp = tblStrTemp + temp;	
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-tableid') !="")? $(this).attr('data-tableid') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-tablename') !="")? $(this).attr('data-tablename') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-aliasname') !="")? $(this).attr('data-aliasname') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-basetableflag') !="")? $(this).attr('data-basetableflag') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-queryid') !="")? $(this).attr('data-queryid') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		tblStrTemp = tblStrTemp + "MACROVAR";
		tblStrTemp = tblStrTemp + defSeparator;
		tblStrTemp = tblStrTemp + activeDB;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-sorttree') !="")? $(this).attr('data-sorttree') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-datatype') !="")? $(this).attr('data-datatype') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-columnxml') !="")? $(this).attr('data-columnxml') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-vctstatus') !="")? $(this).attr('data-vctstatus') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + prpEnd;
		tblStrTemp = tblStrTemp + defSeparator;
		var colStr = "";
		$(".selDataTreeList>li.tblChanged").eq(i).find("ul.subList>li.colChanged").each(function(j){
			var colStrTemp = defSeparator+$(this).attr('data-colname')+defSeparator;
			var tempCol = "";
			colStrTemp = colStrTemp + prpStart;
			tempCol = (document.getElementById('txtCatalogId').value !="")? document.getElementById('txtCatalogId').value : "NULL";
			colStrTemp = colStrTemp + tempCol;	
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-coltableid') !="")? $(this).attr('data-coltableid') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colid') !="")? $(this).attr('data-colid') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colname') !="")? $(this).attr('data-colname') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colaliasname') !="")? $(this).attr('data-colaliasname') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colsortcolumn') !="")? $(this).attr('data-colsortcolumn') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-coldisplaytype') !="")? $(this).attr('data-coldisplaytype') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colattributetype') !="")? $(this).attr('data-colattributetype') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colexperssiontype') !="")? $(this).attr('data-colexperssiontype') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colexperssiontext') !="")? $(this).attr('data-colexperssiontext') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colformattype') !="")? $(this).attr('data-colformattype') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colmagenableflag') !="")? $(this).attr('data-colmagenableflag') : "N";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colmagtype') !="")? $(this).attr('data-colmagtype') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			colStrTemp = colStrTemp + $("#data-colmagselections:checked").parent().prev().text();
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colmagdefault') !="")? $(this).attr('data-colmagdefault') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colmagqueryid') !="")? $(this).attr('data-colmagqueryid') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colmagdisplaycolumn') !="")? $(this).attr('data-colmagdisplaycolumn') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colmagusecolumn') !="")? $(this).attr('data-colmagusecolumn') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-colfolderids') !="")? $(this).attr('data-colfolderids') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			//tempCol = ($(this).attr('data-colvccstatus') !="")? $(this).attr('data-colvccstatus') : "NULL";
			tempCol = $('#data-colvccstatus').val();
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + defSeparator;
			tempCol = ($(this).attr('data-coltype') !="")? $(this).attr('data-coltype') : "NULL";
			colStrTemp = colStrTemp + tempCol;
			colStrTemp = colStrTemp + prpEnd;
			colStr = colStr + columnSeparator + colStrTemp;
		})
		colStr = colStr+colSetStartEnd;
		colStr = colStr.substr(1,colStr.length);
		tblStrTemp = tblStrTemp + colSetStartEnd + colStr;
		tblStr = tblStr + tblStart + tblStrTemp + tblEnd;
	});
	datasourceStr = datasourceStr + tblStr + datasrcLevelEnd;
	if(!isChanged){
		return "undefined";
	}else{
		return datasourceStr;
	}
	
}
//form string for choosen table and view
function leftTreeString(){
	var datasourceStr = datasrcLevelStart;
	var tblStr = "";
	$(".selDataTreeList>li").each(function(i){
		var temp = "";
		var tblStrTemp = defSeparator+$(this).attr('data-tablename');
		tblStrTemp = tblStrTemp + prpStart;
		tblStrTemp = tblStrTemp + document.getElementById('txtCatalogId').value;
		tblStrTemp = tblStrTemp + defSeparator;
		tblStrTemp = tblStrTemp + $(this).attr('data-tableid');
		tblStrTemp = tblStrTemp + defSeparator;
		tblStrTemp = tblStrTemp + $(this).attr('data-tablename');
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-aliasname') !="")? $(this).attr('data-aliasname') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-basetableflag') !="")? $(this).attr('data-basetableflag') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-queryid') !="")? $(this).attr('data-queryid') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		tblStrTemp = tblStrTemp + "MACROVAR";
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-datasource') !="")? $(this).attr('data-datasource') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-sorttree') !="")? $(this).attr('data-sorttree') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-datatype') !="")? $(this).attr('data-datatype') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;
		temp = ($(this).attr('data-vctstatus') !="")? $(this).attr('data-vctstatus') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + defSeparator;		
		temp = ($(this).attr('data-columnxml') !="")? $(this).attr('data-columnxml') : "NULL";
		tblStrTemp = tblStrTemp + temp;
		tblStrTemp = tblStrTemp + prpEnd;
		tblStrTemp = tblStrTemp + defSeparator;
		var colStr = "";
		$(".selDataTreeList>li").eq(i).find("ul.subList>li").each(function(j){
			var colStrTemp = defSeparator+$(this).attr('data-colname')+defSeparator;
			colStrTemp = colStrTemp + prpStart;
			colStrTemp = colStrTemp + document.getElementById('txtCatalogId').value;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-coltableid') !="")? $(this).attr('data-coltableid') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-colid') !="")? $(this).attr('data-colid') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-colname') !="")? $(this).attr('data-colname') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-colaliasname') !="")? $(this).attr('data-colaliasname') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-colsortcolumn') !="")? $(this).attr('data-colsortcolumn') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-coldisplaytype') !="")? $(this).attr('data-coldisplaytype') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-colattributetype') !="")? $(this).attr('data-colattributetype') : "NULL";
			if(temp=="Y"){
				temp="A";
			}
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-colexperssiontype') !="")? $(this).attr('data-colexperssiontype') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('#data-colexperssiontext') !="")? $(this).attr('data-colexperssiontext') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-colformattype') !="")? $(this).attr('data-colformattype') : "-1";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-colmagenableflag') !="")? $(this).attr('data-colmagenableflag') : "N";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			if(temp=="N"){
				temp = "-1";//Mag type
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = "-1";// Mag Selection type
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = "NULL";//Mag default
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = "NULL"; //Mag queryid 
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = "NULL"; //Mag display col
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = "NULL"; //Mag Use col
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
			}else{
				temp = ($(this).attr('data-colmagtype') !="")? $(this).attr('data-colmagtype') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = ($(this).attr('data-colmagselections') !="")? $(this).attr('data-colmagselections') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = ($(this).attr('data-colmagdefault') !="")? $(this).attr('data-colmagdefault') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = ($(this).attr('data-colmagqueryid') !="")? $(this).attr('data-colmagqueryid') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = ($(this).attr('data-colmagdisplaycolumn') !="")? $(this).attr('data-colmagdisplaycolumn') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = ($(this).attr('data-colmagusecolumn') !="")? $(this).attr('data-colmagusecolumn') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
			}
			temp = ($(this).attr('data-colfolderids') !="")? $(this).attr('data-colfolderids') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-colvccstatus') !="")? $(this).attr('data-colvccstatus') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			temp = ($(this).attr('data-colType') !="")? $(this).attr('data-colType') : "NULL";
			colStrTemp = colStrTemp + temp;
			colStrTemp = colStrTemp + defSeparator;
			if($(this).attr('data-colattributetype') =="I"){
				temp = ($(this).attr('data-colidenqueryid') !="")? $(this).attr('data-colidenqueryid') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = ($(this).attr('data-colidenjointype') !="")? $(this).attr('data-colidenjointype') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = ($(this).attr('data-colidencond') !="")? $(this).attr('data-colidencond') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = ($(this).attr('data-colidenfilter') !="")? $(this).attr('data-colidenfilter') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = ($(this).attr('data-colidencnt') !="")? $(this).attr('data-colidencnt') : "NULL";
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				var idenCnt =$(this).attr('data-colidencnt');
				for(var k=0; k<idenCnt; k++){
					var h=k+1;
					temp = ($(this).attr('data-colidencol'+h) !="")? $(this).attr('data-colidencol'+h) : "NULL";
					colStrTemp = colStrTemp + temp;
					colStrTemp = colStrTemp + defSeparator;
					temp = ($(this).attr('data-colidencollabel'+h) !="")? $(this).attr('data-colidencollabel'+h) : "NULL";
					colStrTemp = colStrTemp + temp;
					if(k==9){
						colStrTemp = colStrTemp + prpEnd;
					}
					colStrTemp = colStrTemp + defSeparator;
				}
				for(var k=idenCnt; k<10; k++){
					temp = "NULL";
					colStrTemp = colStrTemp + temp;
					colStrTemp = colStrTemp + defSeparator;
					temp = "NULL";
					colStrTemp = colStrTemp + temp;
					if(k==9){
						colStrTemp = colStrTemp + prpEnd;
					}
					colStrTemp = colStrTemp + defSeparator;
				}
			}else{
				temp = "NULL";//Identifier queryid
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = "NULL";//Identifier jointype
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = "NULL";//Identifier condition
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = "NULL";//Identifier filter
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				temp = "NULL";//Identifier count
				colStrTemp = colStrTemp + temp;
				colStrTemp = colStrTemp + defSeparator;
				for(var k=0; k<10; k++){
					temp = "NULL";//Identifier Col
					colStrTemp = colStrTemp + temp;
					colStrTemp = colStrTemp + defSeparator;
					temp = "NULL";//Identifier col label
					colStrTemp = colStrTemp + temp;
					if(k==9){
						colStrTemp = colStrTemp + prpEnd;
					}
					colStrTemp = colStrTemp + defSeparator;
				}
			}
			colStr = colStr + columnSeparator + colStrTemp;
		})
		colStr = colStr+colSetStartEnd;
		colStr = colStr.substr(1,colStr.length);
		tblStrTemp = tblStrTemp + colSetStartEnd + colStr;
		tblStr = tblStr + tblStart + tblStrTemp + tblEnd;
	});
	datasourceStr = datasourceStr + tblStr + datasrcLevelEnd;
	return datasourceStr;
	
}
//get manual query fields value as string
function getManualQueryString(){
	manualQtblNme=$("#manualQueryTable").val();
	sql = $(".sql").val().trim();
	stg1 = $(".stg1").val().trim();
	stg2 = $(".stg2").val().trim();
	stg3 = $(".stg3").val().trim();
	pstExe = $(".pstExe").val().trim();
}
//set equa height for Right R1 body
function setR1BodyHeight(){
 	/* VcRight1Hgt = $(".contai").outerHeight(); */
 	VcRight1Hgt = $("#rightContSec").outerHeight();
	VcRight1HeadHgt = $(".VcRight1Head").outerHeight();
	VcRight1FootHgt = $(".VcRight1Foot").outerHeight();
	$(".VcRight1Body").outerHeight(VcRight1Hgt-(VcRight1HeadHgt+VcRight1FootHgt)-80);
}
//build table tree left pan
var highestTblId= "";
function buildTableTree(){
	var tableStr = "";
	var getTblIds = [];
	highestTblId= "";
	$(".selDataTreeList>li").each(function(){
		var thisId = $(this).attr("data-tableid");
		getTblIds.push(thisId);
		highestTblId = Math.max(...getTblIds);
	});
	var dupTabId =$('.duplicateTreeUl > li').attr('id');
	$(".selDataTreeListHld > .selDataTreeList>li").each(function(i){
		var thisId = $(this).attr("title");
		if(dupTabId == thisId){
		}
	});
	
	if($(".duplicateTreeHold").is(":visible")){
		if($(".duplicateTreeUl>li>ul>li .treeColChk:checked").length){
			$(".duplicateTreeUl>li>ul>li .treeColChk:checked").each(function(i){
				var dataSrc = $(this).parents("li").attr("data-datasource");
				var tblName = $(this).parent().next().text();
				var dataColtype = $(this).parent().parent().attr("data-coltype");
				var tblClass = "tbl_"+tblName;
				//var liHtml = $(".selDataTreeList").find('.curTbl').prop('outerHTML');
				//var tblId =  $(".selDataTreeList").find('.curTbl').attr("data-tableid");
				var liHtml = $(".selDataTreeList").find("."+tblClass).parent().prop('outerHTML');
				var tblId = $(".selDataTreeList").find("."+tblClass).parent().attr("data-tableid");
				delTblArr.push(tblId);
					var colStr = "";
					var colNme = $(this).parent().next().text();
					var colClass = "col_"+tblName+"_"+colNme;
					var colLiHtml = $(".selDataTreeList").find("."+colClass).parent().prop('outerHTML');
					if(stringHasValue(colLiHtml)){
						colStr = colStr + colLiHtml+"</li>";
						colLiHtml = null;
					}else{
						colStr = colStr + "<li title='"+colNme+"' data-coltype='T' data-colattributetype='"+dataColtype+"' data-coltableid='"+(highestTblId)+"' data-colid='"+(i+1)+"' data-colname='"+colNme+"' data-colaliasname='"+colNme+"' data-colsortcolumn='"+(i+1)+"' data-coldisplaytype='' data-colattributetype='' data-colexperssiontype='' data-colexperssiontext='' data-colformattype='' data-colmagenableflag='' data-colmagtype='' data-colmagselections='' data-colmagdefault='' data-colmagqueryid='' data-colmagdisplaycolumn='' data-colmagusecolumn='' data-colfolderids='' data-colvccstatus='0' data-colprop=''><label class='chkcontainer'><input type='checkbox' class='treeSrcChk SrcChk treeColChk'><span class='itemType'><i class='fa fa-columns' aria-hidden='true'></i></span><span class='checkmark'></span></label><label class='col_"+tblName+"_"+colNme+"'><a class='ib ftreeA collapseUl tabColumnName' href='#'>"+colNme+"</a><i class='delCol fa fa-times' aria-hidden='true'></i></label></li>";
					}
				colStr = colStr;
				$(".curTbl").find("ul").find("li").remove();
				tableStr = tableStr + colStr + "</li>";
			});
			$(".selDataTreeListHld").show();
			$(".curTbl").find("ul.subList").append(tableStr);
			
		}else{
			$(".curTbl").find("ul").find("li").remove();
		}
		var parentIndex="";
		var tabName= $(".duplicateTreeUl > li").attr('id');
		$(".selDataTreeList > li").each(function(i){
			if(tabName==$(this).attr('title')){
				parentIndex=i;		
			}
		});
		if(stringHasValue(parentIndex)){
			 var tblColumnMetaData =$(".duplicateTreeUl > li").attr('data-columnxml');
			 moveColumnxmlCheck(0,parentIndex,tblColumnMetaData,"delete");
		}
	}else{
		$(".treeSourceUl>li>ul>li .treeTblChk:checked").each(function(i){
			var dataSrc = $(this).parents("li").attr("data-datasource");
			var tblName = $(this).parent().next().text();
			var tblcolumnxml = $(this).parents("li").attr("data-columnxml");
			var tblClass = "tbl_"+tblName;
			var liHtml = $(".selDataTreeList").find("."+tblClass).parent().prop('outerHTML');
			var tblId = $(".selDataTreeList").find("."+tblClass).parent().attr("data-tableid");
			delTblArr.push(tblId);
			if(stringHasValue(liHtml)){
				liHtml = liHtml.substring(0, liHtml.indexOf("<ul "));
				tableStr = tableStr + liHtml;
				liHtml = null;
			}else{
				highestTblId = Number(highestTblId)+10;
				tableStr = tableStr + "<li title='"+tblName+"' data-columnxml='"+tblcolumnxml+"' data-Datatype='T' data-TableId='"+(highestTblId)+"' data-TableName='"+tblName+"' data-AliasName='"+tblName+"' data-BaseTableFlag='N' data-QueryID='' data-SortTree='"+(i+1)+"' data-VctStatus='' data-datasource='"+dataSrc+"' data-tblprop='null,"+tblName+","+tblName+",N,N,N,N,N,N,N,N,N,N,N,null,null,null'><label class='chkcontainer'><input type='checkbox' class='treeSrcChk SrcChk treeTblChk'><span class='itemType'><input type='radio' id='treeTab' name='treeTab' style='position: absolute;top: 1px;left:-3px'/></span><span class='checkmark'></span></label><label class='tbl_"+tblName+"'><a class='ib ftreeA collapseUl  fTableName' href='#'>"+tblName+"</a><i class='delTbl fa fa-times' aria-hidden='true'></i></label>";
			}
			var colStr = "<ul class='subList'>";
			$(this).parent().parent().children("ul.subList").find(".treeColChk:checked").each(function(i){
				var colNme = $(this).parent().next().text();
				var colClass = "col_"+tblName+"_"+colNme;
				var dataColtype = $(this).parent().parent().attr("data-coltype");
				var colLiHtml = $(".selDataTreeList").find("."+colClass).parent().prop('outerHTML');
				if(stringHasValue(colLiHtml)){
					colStr = colStr + colLiHtml+"</li>";
					colLiHtml = null;
				}else{
					colStr = colStr + "<li title='"+colNme+"' data-coltype='T' data-colattributetype='"+dataColtype+"' data-coltableid='"+(highestTblId)+"' data-colid='"+(i+1)+"' data-colname='"+colNme+"' data-colaliasname='"+colNme+"' data-colsortcolumn='"+(i+1)+"' data-coldisplaytype='' data-colattributetype='' data-colexperssiontype='' data-colexperssiontext='' data-colformattype='' data-colmagenableflag='N' data-colmagtype='' data-colmagselections='' data-colmagdefault='' data-colmagqueryid='' data-colmagdisplaycolumn='' data-colmagusecolumn='' data-colfolderids='' data-colvccstatus='0' data-colprop=''><label class='chkcontainer'><input type='checkbox' class='treeSrcChk SrcChk treeColChk'><span class='itemType'><i class='fa fa-columns' aria-hidden='true'></i></span><span class='checkmark'></span></label><label class='col_"+tblName+"_"+colNme+"'><a class='ib ftreeA collapseUl tabColumnName' href='#'>"+colNme+"</a><i class='delCol fa fa-times' aria-hidden='true'></i></label></li>";
				}
				
			});
			colStr = colStr + "</ul>"
			tableStr = tableStr + colStr + "</li>";
			$(".selDataTreeList").find("."+tblClass).parent().remove();
		});
		$(".selDataTreeListHld").show();
		$(".selDataTreeList").append(tableStr);
	}
	
}
//build right table tree for folder
function buildRightFolderTable(){
	var tableStr = "";
	var getTblIds = [];
	var highestTblId= "";
	$(".selDataTreeList>li").each(function(){
		var thisId = $(this).attr("data-tableid");
		getTblIds.push(thisId);
		highestTblId = Math.max(...getTblIds);
	});
	$(".folderSourceUl li").remove();
	$(".selDataTreeListHld>ul.selDataTreeList>li").each(function(i){
		var appendLi = $(this).prop("outerHTML");
		$(".folderSourceUl").append(appendLi);
		$(".folderSourceUl .treeTblChk").addClass("treeTable");
	});
}

//build view tree left pan
function buildViewTree(){
	var tableStr = "";
	var tableStr = "";

	highestTblId = "";
	getTblIds=[];
	$(".selDataTreeList>li").each(function(){
		var thisId = $(this).attr("data-tableid");
		getTblIds.push(thisId);
		highestTblId = Math.max(...getTblIds);
	});
	$(".viewSourceUl>li>ul>li .treeTblChk:checked").each(function(i){
		var dataSrc = $(this).parents("li").attr("data-datasource");
		var dataColumnXML = $(this).parents("li").attr("data-columnxml");

		var tblName = $(this).parent().next().text();
		var getAliasSttr = $(this).parent().parent().attr("id");

		tblName = getAliasSttr;
		var tblClass = "tbl_"+tblName;
		var liHtml = $(".selDataTreeList").find("."+tblClass).parent().prop('outerHTML');
		if(stringHasValue(liHtml)){
			liHtml = liHtml.substring(0, liHtml.indexOf("<ul "));
			tableStr = tableStr + liHtml;
			liHtml = null;
		}else{
			highestTblId = Number(highestTblId)+10;
			tableStr = tableStr + "<li title='"+tblName+"' data-columnxml='"+dataColumnXML+"' data-Datatype='V' data-TableId='"+(highestTblId)+"' data-TableName='"+tblName+"' data-AliasName='"+tblName+"' data-BaseTableFlag='N' data-QueryID='' data-SortTree='"+(i+1)+"' data-VctStatus='' data-datasource='"+dataSrc+"' data-tblprop=''><label class='chkcontainer'><input type='checkbox' class='treeSrcChk SrcChk treeTblChk'><span class='itemType'><input type='radio' id='treeTab' name='treeTab' style='position: absolute;top: 1px;left:-3px'></span><span class='checkmark'></span></label><label class='tbl_"+tblName+"'><a class='ib ftreeA collapseUl fTableName' href='#'>"+tblName+"</a><i class='delTbl fa fa-times' aria-hidden='true'></i></label>";
		}
		var colStr = "<ul class='subList'>";
		$(this).parent().parent().children("ul.subList").find(".treeColChk:checked").each(function(i){
			var colNme = $(this).parent().next().text();
			var colClass = "col_"+tblName+"_"+colNme;
			var dataColtype = $(this).parent().parent().attr("data-coltype");
			var colLiHtml = $(".selDataTreeList").find("."+colClass).parent().prop('outerHTML');
			if(stringHasValue(colLiHtml)){
				colStr = colStr + colLiHtml+"</li>";
				colLiHtml = null;
			}else{
				colStr = colStr + "<li title='"+colNme+"' data-coltype='T' data-colattributetype='"+dataColtype+"' data-coltableid='"+(highestTblId)+"' data-colid='"+(i+1)+"' data-colname='"+colNme+"' data-colaliasname='"+colNme+"' data-colsortcolumn='"+(i+1)+"' data-coldisplaytype='' data-colattributetype='' data-colexperssiontype='' data-colexperssiontext='' data-colformattype='' data-colmagenableflag='N' data-colmagtype='' data-colmagselections='' data-colmagdefault='' data-colmagqueryid='' data-colmagdisplaycolumn='' data-colmagusecolumn='' data-colfolderids='' data-colvccstatus='0' data-colprop=''><label class='chkcontainer'><input type='checkbox' class='treeSrcChk SrcChk treeColChk'><span class='itemType'><i class='fa fa-tablet' aria-hidden='true'></i></span><span class='checkmark'></span></label><label class='col_"+tblName+"_"+colNme+"'><a class='ib ftreeA collapseUl tabColumnName' href='#'>"+colNme+"</a><i class='delCol fa fa-times' aria-hidden='true'></i></label></li>";
			}
			
		});
		colStr = colStr + "</ul>"
		tableStr = tableStr + colStr + "</li>";
		$(".selDataTreeList").find("."+tblClass).parent().remove();
	});
	$(".selDataViewListHld, .viewTxt").show();
	$(".selDataTreeList").append(tableStr);
}
//build manual query tree
function buildManualQueryTree(){
	var tableStr = "";
	var getTblIds = [];
	$(".selDataTreeList>li").each(function(){
		var thisId = $(this).attr("data-tableid");
		getTblIds.push(thisId);
		highestTblId = Math.max(...getTblIds);
	});
	$(".manualQueryUl>li").each(function(i){
		var tblName = $(this).attr('id');
		var tblColumnMetaData = $(this).attr('data-columnxml');

		var tblClass = "tbl_"+tblName;
		var liHtml = $(".selDataTreeList").find("."+tblClass).parent().prop('outerHTML');
		var getManQId = $("#manualQryId").val();
		if(stringHasValue(liHtml)){
			liHtml = liHtml.substring(0, liHtml.indexOf("<ul "));
			tableStr = tableStr + liHtml;
			liHtml = null;
		}else{
			highestTblId = Number(highestTblId)+10;	
			tableStr = tableStr + "<li title='"+tblName+"' data-columnxml='' data-dropcolumnxml='"+tblColumnMetaData+"' data-Datatype='M' data-TableId='"+(highestTblId)+"' data-TableName='"+tblName+"' data-AliasName='"+tblName+"' data-BaseTableFlag='N' data-QueryID='"+getManQId+"' data-SortTree='"+(i+1)+"' data-VctStatus='' data-tblprop='null,"+tblName+","+tblName+",N,N,N,N,N,N,N,N,N,N,N,null,null,null'><label class='chkcontainer'><input type='checkbox' class='treeSrcChk SrcChk treeTblChk'><span class='itemType'><input type='radio' id='treeTab' name='treeTab' style='position: absolute;top: 1px;left:-3px'></span><span class='checkmark'></span></label><label class='tbl_"+tblName+"'><a class='ib ftreeA collapseUl fTableName' href='#'>"+tblName+"</a></i></span><i class='delTbl fa fa-times' aria-hidden='true'></i></label>";
		}
		var colStr = "<ul class='subList'>";
		$(this).children("ul.subList").find(".treeColChk:checked").each(function(i){
			var colNme = $(this).parent().next().text();
			var colClass = "col_"+tblName+"_"+colNme;
			var dataColtype = $(this).parent().parent().attr("data-coltype");
			var colLiHtml = $(".selDataTreeList").find("."+colClass).parent().prop('outerHTML');
			if(stringHasValue(colLiHtml)){
				colStr = colStr + colLiHtml+"</li>";
				colLiHtml = null;
			}else{
				colStr = colStr + "<li title='"+colNme+"' data-coltype='T' data-colattributetype='"+dataColtype+"' data-coltableid='"+(highestTblId)+"' data-colid='"+(i+1)+"' data-colname='"+colNme+"' data-colaliasname='"+colNme+"' data-colsortcolumn='"+(i+1)+"' data-coldisplaytype='' data-colattributetype='' data-colexperssiontype='' data-colexperssiontext='' data-colformattype='' data-colmagenableflag='N' data-colmagtype='' data-colmagselections='' data-colmagdefault='' data-colmagqueryid='' data-colmagdisplaycolumn='' data-colmagusecolumn='' data-colfolderids='' data-coltype='' data-colvccstatus='0' data-colprop=''><label class='chkcontainer'><input type='checkbox' class='treeSrcChk SrcChk treeColChk'><span class='itemType'><i class='fa fa-columns' aria-hidden='true'></i></span><span class='checkmark'></span></label><label class='col_"+tblName+"_"+colNme+"'><a class='ib ftreeA collapseUl tabColumnName' href='#'>"+colNme+"</a><i class='delCol fa fa-times' aria-hidden='true'></i></label></li>";
			}
			
		});
		colStr = colStr + "</ul>"
		tableStr = tableStr + colStr + "</li>";
		$(".selDataTreeList").find("."+tblClass).parent().remove();
		buildFolderLTree();
	});
	$(".selDataTreeListHld").show();
	$(".selDataTreeList").append(tableStr);
	var parentIndex =$(".selDataTreeList > li").length-1;
	var tblColumnMetaData =$(".selDataTreeList > li:last").attr('data-dropcolumnxml');
	moveColumnxmlCheck(0,parentIndex,tblColumnMetaData,"apply");
}

var getAllColId = [];
function moveColumnxmlCheck(liIndex,parentIndex,xml,moveaction){
	 
	var thisParPar =$('.selDataTreeList > li:eq('+parentIndex+')');
	var dropcolumnxml="";
	if(!stringHasValue(xml)) {
		dropcolumnxml=$('.selDataTreeList > li:eq('+parentIndex+')').attr('data-dropcolumnxml');	
	}else{
		dropcolumnxml=xml;
	}
		getAllColId =[];
		thisParPar.find("ul.subList li").each(function(i){
			var getThisColName = $(this).attr("data-colname");
			getAllColId.push(getThisColName);
		});
		
		if(moveaction == "apply" && stringHasValue(dropcolumnxml) || moveaction == "clone"){
			var cl="manualQueryUl";
			if(moveaction == "clone"){
				cl="duplicateTreeUl";
			}


			var tabID= $('.'+cl+' > li:eq('+liIndex+')').attr('id');
			$('.'+cl+' > li#'+tabID+'').find('ul.subList li').each(function(i){
				var colName = $(this).attr('id');
				var colClass = "col_"+tabID+"_"+colName;
				if($(this).find($('.col_'+tabID+'_'+colName+'')).is( ":checked" )==false){
					 var myRegExp = new RegExp("<column><name>"+colName+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>","g");
					 var matchGroupXml = myRegExp.exec(dropcolumnxml);
					 if(matchGroupXml!=null){
					     var category = matchGroupXml[2];
						 if(!stringHasValue(matchGroupXml[3])){
					    	 matchGroupXml[3]=="-1";
				         }
				         if(!stringHasValue(matchGroupXml[4])){
				        	 matchGroupXml[4]=="-1";
				         }
					     var mynewRegExp = new RegExp("<column><name>"+colName+"</name><type>"+matchGroupXml[1]+"</type><auth>"+matchGroupXml[2]+"</auth><display>"+matchGroupXml[3]+"</display><format>"+matchGroupXml[4]+"</format></column>","g");
					     dropcolumnxml = dropcolumnxml.replace(mynewRegExp,'');
					 }
				}
			});
			if(moveaction == "clone"){
				$('.selDataTreeList > li:eq('+parentIndex+')').attr('data-columnxml',dropcolumnxml);
			}

			var	columnxml=$('.selDataTreeList > li:eq('+parentIndex+')').attr('data-columnxml');
			if(stringHasValue(dropcolumnxml)) {
				var parser = new DOMParser();
				var xml=dropcolumnxml;
				var xmlDoc = parser.parseFromString(xml,"text/xml");
				var x = xmlDoc.getElementsByTagName('column');
				for (var j = 0; j <x.length; j++) {
					 var len= x[j].childNodes.length;
					 if(len>0){
						 var colName=x[j].childNodes[0].childNodes[0].textContent;
						 if(stringHasValue(columnxml)) {
							 if(columnxml.indexOf("<column><name>"+colName+"</name>")!="-1"){
								 if(x[j].childNodes[2].hasChildNodes()){
									 for(var k = 1; k <x[j].childNodes[2].childNodes.length; k++) {
										var myRegExp = new RegExp("<column><name>"+colName+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>","g");
										var matchGroupXml = myRegExp.exec(dropcolumnxml);
										if(matchGroupXml!=null){
										   var category = matchGroupXml[2];
											 if(!stringHasValue(matchGroupXml[3])){
										    	 matchGroupXml[3]=="-1";
									         }
									         if(!stringHasValue(matchGroupXml[4])){
									        	 matchGroupXml[4]=="-1";
									         }
										   if(columnxml.indexOf("<column><name>"+colName+"</name><type>"+matchGroupXml[1]+"</type><auth>"+matchGroupXml[2]+"</auth><display>"+matchGroupXml[3]+"</display><format>"+matchGroupXml[4]+"</format></column>")=="-1"){
												var myRegExpColumnXML = new RegExp("<column><name>"+colName+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>","g");
												var matchGroupXmlColumnXML = myRegExpColumnXML.exec(columnxml);
												if(matchGroupXmlColumnXML!=null){
													   var category = matchGroupXmlColumnXML[2];
													   if(!stringHasValue(category)) {
															 if(x[j].childNodes[2].hasChildNodes()){
																 for (var k = 1; k <x[j].childNodes[2].childNodes.length; k++) {
																	 var category = x[j].childNodes[2].childNodes[k].textContent;
																     if(getAllColId.indexOf(category)=="-1"){
																		var myRegExp = new RegExp("<column><name>"+colName+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>","g");
																		var matchGroupXml = myRegExp.exec(dropcolumnxml);
																		 if(matchGroupXml!=null){
																			 if(!stringHasValue(matchGroupXml[3])){
																		    	 matchGroupXml[3]=="-1";
																	         }
																	         if(!stringHasValue(matchGroupXml[4])){
																	        	 matchGroupXml[4]=="-1";
																	         }
																			 var mynewRegExp = new RegExp("<column><name>"+colName+"</name><type>"+matchGroupXml[1]+"</type><auth>"+matchGroupXml[2]+"</auth><display>"+matchGroupXml[3]+"</display><format>"+matchGroupXml[4]+"</format></column>","g");
																			 dropcolumnxml = dropcolumnxml.replace(mynewRegExp,'<column><name>'+colName+'</name><type>'+matchGroupXml[1]+'</type><auth></auth><display>'+matchGroupXml[3]+'</display><format>'+matchGroupXml[4]+'</format></column>');
																		 }
																	 }
																 } 
															 }
													   }else{
															var parsercategory = new DOMParser();
															var xmlcategory="<auth>"+category+"</auth>";
															var xmlDoccategory = parsercategory.parseFromString(xmlcategory,"text/xml");
															var xxmlDoccategory = xmlDoccategory.getElementsByTagName('auth');
															var len= xxmlDoccategory[0].childNodes.length;
															if(len>0){
															 for (var k = 1; k <len; k++) {
																 var category = xxmlDoccategory[0].childNodes[k].textContent;
																    var cnt=0;
																    if(getAllColId.indexOf(category)=="-1"){
																		var myRegExp = new RegExp("<column><name>"+colName+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>","g");
																		var matchGroupXml = myRegExp.exec(dropcolumnxml);
																		if(matchGroupXml!=null){
																			if(!stringHasValue(matchGroupXml[3])){
																		    	 matchGroupXml[3]=="-1";
																	         }
																	         if(!stringHasValue(matchGroupXml[4])){
																	        	 matchGroupXml[4]=="-1";
																	         }
																		  var mynewRegExp = new RegExp("<column><name>"+colName+"</name><type>"+matchGroupXml[1]+"</type><auth>"+matchGroupXml[2]+"</auth><display>"+matchGroupXml[3]+"</display><format>"+matchGroupXml[4]+"</format></column>","g");
																		  dropcolumnxml = dropcolumnxml.replace(mynewRegExp,'<column><name>'+colName+'</name><type>'+matchGroupXml[1]+'</type><auth></auth><display>'+matchGroupXml[3]+'</display><format>'+matchGroupXml[4]+'</format></column>');
																		}
																		 cnt++;
																    }
																    if(cnt==0){
																    	if(!stringHasValue(matchGroupXml[3])){
																	    	 matchGroupXml[3]=="-1";
																         }
																         if(!stringHasValue(matchGroupXml[4])){
																        	 matchGroupXml[4]=="-1";
																         }
																    	dropcolumnxml = dropcolumnxml.replace("<column><name>"+colName+"</name><type>"+matchGroupXml[1]+"</type><auth>"+matchGroupXml[2]+"</auth><display>"+matchGroupXml[3]+"</display><format>"+matchGroupXml[4]+"</format></column>",'<column><name>'+colName+'</name><type>'+matchGroupXmlColumnXML[1]+'</type>'+xmlcategory+'<display>'+matchGroupXml[3]+'</display><format>'+matchGroupXml[4]+'</format></column>');
																    }
																 }
															}
													   }
												}
										   } else{
											   if(x[j].childNodes[2].hasChildNodes()){
												 for (var k = 1; k <x[j].childNodes[2].childNodes.length; k++) {
													 var category = x[j].childNodes[2].childNodes[k].textContent;
												     if(getAllColId.indexOf(category)=="-1"){
														var myRegExp = new RegExp("<column><name>"+colName+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>","g");
														var matchGroupXml = myRegExp.exec(dropcolumnxml);
														 if(matchGroupXml!=null){
															 if(!stringHasValue(matchGroupXml[3])){
														    	 matchGroupXml[3]=="-1";
													         }
													         if(!stringHasValue(matchGroupXml[4])){
													        	 matchGroupXml[4]=="-1";
													         }
															 var mynewRegExp = new RegExp("<column><name>"+colName+"</name><type>"+matchGroupXml[1]+"</type><auth>"+matchGroupXml[2]+"</auth><display>"+matchGroupXml[3]+"</display><format>"+matchGroupXml[4]+"</format></column>","g");
															 dropcolumnxml = dropcolumnxml.replace(mynewRegExp,'<column><name>'+colName+'</name><type>'+matchGroupXml[1]+'</type><auth></auth><display>'+matchGroupXml[3]+'</display><format>'+matchGroupXml[4]+'</format></column>');
														 }
												     }
												 }
										   }  
										}
									}
								 }
							   }
							 }
						 }else{
							 if(x[j].childNodes[2].hasChildNodes()){
								 for (var k = 1; k <x[j].childNodes[2].childNodes.length; k++) {
									 var category = x[j].childNodes[2].childNodes[k].textContent;
								     if(getAllColId.indexOf(category)=="-1"){
										var myRegExp = new RegExp("<column><name>"+colName+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>","g");
										var matchGroupXml = myRegExp.exec(dropcolumnxml);
										 if(matchGroupXml!=null){
											 if(!stringHasValue(matchGroupXml[3])){
										    	 matchGroupXml[3]=="-1";
									         }
									         if(!stringHasValue(matchGroupXml[4])){
									        	 matchGroupXml[4]=="-1";
									         }
											 var mynewRegExp = new RegExp("<column><name>"+colName+"</name><type>"+matchGroupXml[1]+"</type><auth>"+matchGroupXml[2]+"</auth><display>"+matchGroupXml[3]+"</display><format>"+matchGroupXml[4]+"</format></column>","g");
											 dropcolumnxml = dropcolumnxml.replace(mynewRegExp,'<column><name>'+colName+'</name><type>'+matchGroupXml[1]+'</type><auth></auth><display>'+matchGroupXml[3]+'</display><format>'+matchGroupXml[4]+'</format></column>');
										 }
									 }
								 } 
							 }
						 }
					 }
				}
			}
			
			if(stringHasValue(parentIndex)) {
				$('ul.selDataTreeList > li:eq('+parentIndex+')').attr('data-columnxml',dropcolumnxml);
			}
			if(moveaction == "clone"){
				$('.selDataTreeList > li:eq('+parentIndex+')').attr('data-dropcolumnxml',dropcolumnxml);
				var getcloneIndx=$(".duplicateTreeUl").attr('id');
				/*$('.selDataTreeList > li').each(function(i){
					if($(this).attr('data-tableid')==$(".duplicateTreeUl").attr('id')){
						getcloneIndx=i;	
					}
				});*/
				var tab=$('.selDataTreeList > li:last').attr('data-aliasname');
				$('.selDataTreeList > li:last').find("ul.subList li").each(function(j, el){
					var getThisColName = $(this).attr("data-colname");
						$('.selDataTreeList > li:eq('+getcloneIndx+')').find("ul.subList li").each(function(i){
							if($(this).attr('data-colname') ==getThisColName){
								var data =$(this).prop('outerHTML');
								$('.selDataTreeList > li:last').find("ul.subList li:eq("+j+")").prop('outerHTML',data);
								var dataCol="col_"+tab+"_"+getThisColName+"";
								$('.selDataTreeList > li:last').find("ul.subList li:eq("+j+") > label:eq(1)").attr('class',dataCol);
							}
						});
				});
				$('.selDataTreeList > li:last').find("ul.subList li").each(function(i){
					var colId=i+1;
					var tableId=$('.selDataTreeList > li:last').attr('data-tableid');
					$(this).attr('data-coltableid',tableId);
					$(this).attr('data-colid',colId);

				});
			}
		 }else if(moveaction == "delete"){
			 getAllColId=[];
			 thisParPar.find("ul.subList li").each(function(i){
				var getThisColName = $(this).attr("data-colname");
				getAllColId.push(getThisColName);
			});
			var	columnxml=$('.selDataTreeList > li:eq('+parentIndex+')').attr('data-columnxml');
			debugger;
			if(stringHasValue(columnxml)) {
				var parser = new DOMParser();
				var xml=columnxml;
				var xmlDoc = parser.parseFromString(xml,"text/xml");
				var x = xmlDoc.getElementsByTagName('column');
				for(var j = 0; j <x.length; j++) {
				 var len= x[j].childNodes.length;
				 if(len>0){
					 var colName=x[j].childNodes[0].childNodes[0].textContent;
					 if(getAllColId.indexOf(colName)=="-1"){
						var myRegExp = new RegExp("<column><name>"+colName+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>","g");
						var matchGroupXml = myRegExp.exec(columnxml);
						if(matchGroupXml!=null){
							if(!stringHasValue(matchGroupXml[3])){
						    	 matchGroupXml[3]=="-1";
					         }
					         if(!stringHasValue(matchGroupXml[4])){
					        	 matchGroupXml[4]=="-1";
					         }
						  var mynewRegExp = new RegExp("<column><name>"+colName+"</name><type>"+matchGroupXml[1]+"</type><auth>"+matchGroupXml[2]+"</auth><display>"+matchGroupXml[3]+"</display><format>"+matchGroupXml[4]+"</format></column>","g");
						  columnxml = columnxml.replace(mynewRegExp,'');
						}
					 }else{
						 if(x[j].childNodes[2].hasChildNodes()){
							 for (var k = 1; k <x[j].childNodes[2].childNodes.length; k++) {
								 var category = x[j].childNodes[2].childNodes[k].textContent;
							     if(getAllColId.indexOf(category)=="-1"){
									var myRegExp = new RegExp("<column><name>"+colName+"</name><type>(.*?)</type><auth>(.*?)</auth><display>(.*?)</display><format>(.*?)</format></column>","g");
									var matchGroupXml = myRegExp.exec(columnxml);
									 if(matchGroupXml!=null){
										 if(!stringHasValue(matchGroupXml[3])){
									    	 matchGroupXml[3]=="-1";
								         }
								         if(!stringHasValue(matchGroupXml[4])){
								        	 matchGroupXml[4]=="-1";
								         }
										 var mynewRegExp = new RegExp("<column><name>"+colName+"</name><type>"+matchGroupXml[1]+"</type><auth>"+matchGroupXml[2]+"</auth><display>"+matchGroupXml[3]+"</display><format>"+matchGroupXml[4]+"</format></column>","g");
										 columnxml = columnxml.replace(mynewRegExp,'<column><name>'+colName+'</name><type>'+matchGroupXml[1]+'</type><auth></auth><display>'+matchGroupXml[3]+'</display><format>'+matchGroupXml[4]+'</format></column>');
									 }
							     }
							 }
						 }
					 }
				  }
				}
				if(stringHasValue(parentIndex)) {
					$('ul.selDataTreeList > li:eq('+parentIndex+')').attr('data-columnxml',columnxml);
				}
				if(moveaction == "clone"){
					$('.selDataTreeList > li:eq('+parentIndex+')').attr('data-dropcolumnxml',columnxml);
				}
			}
		 }
}

//build manual query tree
function buildFolderLTree(){
	var tableStr = "";
	$(".folderSourceUl>li .treeTblChk:checked").each(function(i){
		var tblName = $(this).parent().next().text();
		var tblClass = "tbl_"+tblName;
		var thisAlsName = $(this).parent().parent().attr("data-aliasname");
		var liHtml = $(".folderSourceUl").find("."+tblClass).parent().prop('outerHTML');
		/* if(stringHasValue(liHtml)){
			liHtml = liHtml.substring(0, liHtml.indexOf("<ul "));
			tableStr = tableStr + liHtml;
			liHtml = null;
		}else{
			tableStr = tableStr + "<li title='"+tblName+"' data-Datatype='F' data-TableId='' data-TableName='"+tblName+"' data-AliasName='"+tblName+"' data-BaseTableFlag='' data-QueryID='' data-SortTree='' data-VctStatus='' data-tblprop='null,"+tblName+","+tblName+",N,N,N,N,N,N,N,N,N,N,N,null,null,null'><label class='chkcontainer'><input type='checkbox' class='treeSrcChk SrcChk treeTblChk'><span class='itemType'><input type='radio' id='treeTab' name='treeTab' style='position: absolute;top: 1px;left:-3px'/></span><span class='checkmark'></span></label><label class='tbl_"+tblName+"'><a class='ib ftreeA collapseUl tabTableName' href='#'>"+tblName+"</a><i class='delTbl fa fa-times' aria-hidden='true'></i></label>";
		} */
		var colStrUl = "<ul class='subList'>";
		var colStr = "";
		$(this).parent().parent().children("ul.subList").find(".treeColChk:checked").each(function(i){
			var colNme = $(this).parent().next().text();
			var colClass = "col_"+tblName+"_"+colNme;
			var dataColtype = $(this).parent().parent().attr("data-coltype");
			var colLiHtml = $(".folderSourceUl").find("."+colClass).parent().prop('outerHTML');
			if(stringHasValue(colLiHtml)){
				colStr = colStr + colLiHtml+"</li>";
				colLiHtml = null;
			}else{
				colStr = colStr + "<li title='"+colNme+"' data-coltype='T' data-colattributetype='"+dataColtype+"' data-coltableid='' data-colid='' data-colname='"+colNme+"' data-colaliasname='"+colNme+"'  data-colfolderids='"+(i+1)+"' data-tableAlsName='"+thisAlsName+"'><label><span class='itemType'><i class='fa fa-columns' aria-hidden='true'></i></span></label><label class='col_"+tblName+"_"+colNme+"'><a class='ib ftreeA collapseUl tabColumnName' href='#'>"+colNme+"</a><i class='delCol fa fa-times' aria-hidden='true'></i></label></li>";
				
			}
			
		});
		colStrUl = colStr + "</ul>"
		tableStr = tableStr + colStr + "</li>";
		
	});
	$(".folderHld").show();
	$(".actFolder").parent().next(".folderUl").append(tableStr);
	$(".folderUl .subList").show();
	
}


//build table tree in right pan
function getList(item, $list, htmlDataForTable) {
		$(".treeSourceUl").append(htmlDataForTable);
		$(".treeSourceUl .subList").hide();
		$(".treeSourceUl .treeTable").prev(".treeSrcChk").addClass("treeTblChk");
		$(".treeSourceUl .treeTableColumn").prev(".treeSrcChk").addClass("treeColChk");
}
//build view tree in right pan
function getListView(item, $list, htmlDataForView) {
		$(".viewSourceUl").append(htmlDataForView);
		$(".viewSourceUl .subList").hide();
		$(".viewSourceUl .treeTable").prev(".treeSrcChk").addClass("treeTblChk");
		$(".viewSourceUl .treeTableColumn").prev(".treeSrcChk").addClass("treeColChk");
}

function fnTestDatasource(macroVar){
	if(!stringHasValue(macroVar) && macroVar==""){
		return false;
	}else{
		testConnection(macroVar);
	}
}

function fnRefreshAll(){
	fnQueryResultVcConfigMain();
}

function fnMacroChange(){
	var macroVar = document.getElementById('txtMacroVar').value;
	var macroVarType = document.getElementById('lstMacroVarType').value;

	if(ajx_req1){
		ajx_req1.abort();
	}
	var saltToken = $("#txtCsrfPreventionSalt").val();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getTagListDbCon.html?macroVar='+macroVar+'&macroVarType='+macroVarType+'&csrfPreventionSalt='+saltToken,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		async: true,
		beforeSend: function (){
			showProgressBar1();
		},complete: function (){
			hideProgressBar1();
			if(document.getElementById('lstMacroVarType').value!="-1"){
				$('.dbImg').removeAttr("style");
			}else{
				$('.dbImg').css('display','none');
			}
		},success: function(output) {
			if(output!="" && output!="0"){
				var el = document.createElement( 'div' );
 	            el.innerHTML = output;
				var divHtml = $(el).find('#dbScriptTableIDMain').html();
				$('#dbScriptTableIDMain').html(divHtml);
			}
		}
	});
}

function fnMagQueryId(magQueryId, title){
	var magId = document.getElementById(magQueryId).value;
	var query = "SELECT QUERY_ID, QUERY_DESCRIPTION from VC_QUERIES WHERE VCQ_STATUS = 0 ";
	if(stringHasValue(magId)){
		query =  query+" AND QUERY_ID LIKE ___"+magId+"---! ";
	}
	query = query + " ORDER BY QUERY_ID";
	fnQueryString(magQueryId, 'Y', '', "<message:message code='queryId'/>", "<message:message code='description'/>", '', title, query, 2,"QUERY_DESCRIPTION");	
}
function lightCloseForVcHashScriptPopup(){
	document.getElementById('lightcontentHashScript').style.display='none';
	document.getElementById('fadecontentHashScript').style.display='none';
	$('body > #commonOverlay').remove();
	sessionStorage.setItem("popup",'');
}
var cenH= 0;
var mvH=0;
var vcHeaderHgt = 0;
var dataH = 0;
var vcBdyHgt = 0;
var setVcBodyHgt = 0;
var setPropHgt = 0; 
var setRContHgt = 0;

$(document).ready(function() {
	sessionStorage.setItem("isFirstTimeLogin","4");
	setEqlHgt();
	var flagGrpHldHgt = 1;
   	$(".accordion").accordion();
   	var bHeight =$('.VcBodyLeft').height();
   	var headHeight =$(".accordion > h3:eq(0)").height();
   	var hgt = bHeight-headHeight-75;
   	$('.treeAccordian').height(hgt);   	
   	
   	$('.addDataSrc').trigger('click');
   	$("#rightPropSec").on("click", ".expandIcon", function(){
   	   	$(".VcBodyRight .overlay").fadeIn("500");
   	 	$(this).addClass("hiddenArw");
		$("#rightPropSec .collapseIcon").removeClass("hiddenArw");
		$("#rightPropSec").height($(".propSec:visible").outerHeight()+$(".tblPropHead").outerHeight()+20);
	});
   	$("#rightPropSec").on("click", ".collapseIcon", function(){
   		$(this).addClass("hiddenArw");
		$("#rightPropSec .expandIcon").removeClass("hiddenArw");
		$("#rightPropSec").height(36);
   		$(".VcBodyRight .overlay").fadeOut("500");
		
	});
   	$(".VcBodyRight .overlay").on("click", function(){
   		$("#rightPropSec .collapseIcon").trigger("click");
 	});
	$(".showCheckGrp").on("click", function(){
		$(".flag_grp_hld").slideToggle("100", function(){
			$("#rightPropSec .expandIcon").trigger("click");	
		});
	});
	$(".folderUl").on("mouseover", "li", function() {
		$(this).find(".delCol").css("display", "inline-block");
	});
	$(".folderUl").on("mouseout", "li", function() {
		$(this).find(".delCol").css("display", "none");
	});
	setTimeout(function(){
		var topPosition = $("#clsSqlQuery").position().top;
		var rContHgt = $("#rightContSec").height();
		var paddingMargin = 20;
		$("#clsSqlQuery").height(rContHgt-(topPosition+paddingMargin));
		var clsSqlQryHgt = $("#clsSqlQuery").height();
		var clsSqlQryHeadHgt = $("#clsSqlQuery .VcRight1Head").height();
		var margin = 10;
		$(".dataSourceUlHld").height(clsSqlQryHgt - (clsSqlQryHeadHgt+margin));
		$("#clsStagingQuery1").height(rContHgt-(topPosition+paddingMargin));
	}, 700);
	//function for getting new column
	/*var newColLayout = '<div class="getColNameHld"><input type="text" id="getColName" maxlength="30" onkeyup="return fnEnterAlphaNumbersplLocal(event, this);" onkeypress="return fnEnterAlphaNumbersplLocal(event, this);" placeholder="Enter Derived Column Name" /><a href="javascript:;" class="addNewColumn" title="Add Column"><i class="fa fa-check" aria-hidden="true"></i></a></div>';
	*//*$(".treeList").on("click", ".addColumn", function(){
		$(".selDataTreeList :not(this)").removeClass("curTbl");
		$(this).parent().prev().addClass("curTbl");
		$(".getColNameHld").remove();
		$(".curTbl").parent().append(newColLayout);
	});*/
    var getAllColId = [];
});

function setDataForValidation(parentIndex){
	var columnxml=$('ul.selDataTreeList > li:eq('+parentIndex+')').attr('data-columnxml');
	 if(stringHasValue(columnxml)){
		var parser = new DOMParser();
		var xml=columnxml;
		var xmlDoc = parser.parseFromString(xml,"text/xml");
		var x = xmlDoc.getElementsByTagName('column');
		for (var j = 0; j <x.length; j++) {
			 var len= x[j].childNodes.length;
			 if(len>0){
	   			$("#queryDivConColumnPopValidate tr").each(function(i){
	   				 var colName=x[j].childNodes[0].childNodes[0].textContent;
		   	   		 if($('#txtListColName'+i).val()== colName){
		   	   			var colData=x[j].innerHTML;
					    if(document.getElementById('txtDataRestColPrp'+i)){
					   		document.getElementById('txtDataRestColPrp'+i).value=colData;
					    }
					    var datarestriction =$('#txtDataRestColPrp'+i).val();
						if(stringHasValue(datarestriction) && datarestriction.indexOf("<category>")!="-1"){
						   $('#dataChk'+i).prop('checked',true);	
						}else{
							$('#dataChk'+i).prop('checked',false);
						}
		   	   		}
  	   			});
			 }
		}
	}
}
function isOdd(num) { return num % 2;}

function fnValidateQueryColumns(){
	var trCnt =$('#queryDivConColumnPopValidate tr').length;
	var i=trCnt;
	var intCount = trCnt;
	for (var intidx=0 ; intidx < trCnt ; intidx++){
		if(!fnDoValidate(intidx)){return false;};
	}
	var len=$("#queryDivConColumnPopValidate > tr").length;
	var queryColumnXML="<columns>";
	var k="1";
	var idx =$('#txtTblIdx').val();
	$("#queryDivConColumnPopValidate > tr").each(function(i){
		var h=1+i;
		var clName = $('#txtListColName'+i).val();
		var idx =$('#txtTblIdx').val();
		var tbClName = $('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('title');

		if(clName == tbClName){
			$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-coltype',$('#txtListColType'+i).html());
			$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colname',$('#txtListColName'+i).val());
			$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colaliasname',$('#txtListColName'+i).val());
	
			var colattrType="Y";
			if($('#m_typeSelect'+i).prop("checked")==true){
				colattrType="M";
			}else if($('#i_typeSelect'+i).prop("checked")==true){
				colattrType="I";
			}
			$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colattributetype',colattrType);
			$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-coldisplaytype',$('#lstColDisplayType'+i).val());
			$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colsortcolumn',h);
			$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colattributetype',colattrType);
			
			if($('#lstFormatType'+i).val()=="-1"){
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colformattype',"");
			}else{
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colformattype',$('#lstFormatType'+i).val());
			}
			if($('#txtListColType'+i).html() =="T"){
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colexperssiontype',"DBCOL");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colexperssiontext',"");
			}else{
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colexperssiontype',$('#lstExpressionType'+i).val());
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colexperssiontext',$('#txtExpressionText'+i).val());
			}
		    var magType=$('#txtMagProp'+i).attr('data-type');
		    if(magType=="-1"){
		    	magType="";
		    }
		    var magSel=$('#txtMagProp'+i).attr('data-selection');
		    var magqId=$('#txtMagProp'+i).attr('data-queryId');
		    var maguCl=$('#txtMagProp'+i).attr('data-usedColumn');
		    if(maguCl=="-1"){
		    	maguCl="";
		    }
		    var magdCl=$('#txtMagProp'+i).attr('data-displayColumn');
		    if(magdCl=="-1"){
		    	magdCl="";
		    }
		    var magSts=$('#txtMagProp'+i).attr('data-status');
		    if(magSts=="-1"){
		    	magSts="";
		    }
		    if($('#magChk'+i).prop('checked') ==true){
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagenableflag',"Y");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagtype',magType);
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagselections',magSel);
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagdisplaycolumn',magdCl);
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagdefault',"");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagusecolumn',maguCl);
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colfolderids',"");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colvccstatus',magSts);
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagqueryid',magqId);
		    }else{
		    	$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagenableflag',"");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagtype',"");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagselections',"");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagdisplaycolumn',"");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagdefault',"");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagusecolumn',"");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colfolderids',"");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colvccstatus',"");
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colmagqueryid',"");
		    }
		    
		    if($('#i_typeSelect'+i).prop("checked") ==true){
				var idenqid =$('#i_flagTxt'+i).attr('data-idenQueryId');
				var idenJoinType =$('#i_flagTxt'+i).attr('data-idenJoinType');
				var idenCond =$('#i_flagTxt'+i).attr('data-idenCond');
				var idenFilter =$('#i_flagTxt'+i).attr('data-idenFilter');
				var idenCnt =$('#i_flagTxt'+i).attr('data-idenCnt');
				
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colidenqueryid',idenqid);
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colidenjointype',idenJoinType);
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colidencond',idenCond);
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colidenfilter',idenFilter);
				$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colidencnt',idenCnt);
				for(var k=0;k<idenCnt;k++){
					var h=k+1;
					var col =$('#i_flagTxt'+i).attr('data-colidencol'+h);
					var collabel =$('#i_flagTxt'+i).attr('data-colidencollabel'+h);
					var colsort=$('#i_flagTxt'+i).attr('data-colidencolsort'+h);

					$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colidencol'+h,col);
					$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colidencollabel'+h,collabel);
					$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colidencolsort'+h,colsort);
				}
		    }
			$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-colprop',"");
			
			var val =$('#txtDataRestColPrp'+i).val();
			if(!stringHasValue(val)){
				var display=$('#lstColDisplayType'+i).val();
				var format=$('#lstFormatType'+i).val();
				val="<column><name>"+clName+"</name><type>"+colattrType+"</type><auth></auth><display>"+display+"</display><format>"+format+"</format></column>";
			}
			if(val.indexOf("<column>")!="-1"){
				queryColumnXML = queryColumnXML + val;
			}else{
				queryColumnXML = queryColumnXML + "<column>"+val+"</column>";
			}
	  }else{
		  var idx =$('#txtTblIdx').val();
			var colNme =$('#txtListColName'+i).val();
			var tblId = $('.selDataTreeList > li:eq('+idx+')').attr('data-tableid');
			var tblNme = $('.selDataTreeList > li:eq('+idx+')').attr('data-aliasname');
			var maxColId = $('.selDataTreeList > li:eq('+idx+')').children("ul").children("li").length;
			var coldisplaytype = $('#lstColDisplayType'+i).val();
			var colattrType="Y";
			if($('#m_typeSelect'+i).prop("checked")==true){
				colattrType="M";
			}else if($('#i_typeSelect'+i).prop("checked")==true){
				colattrType="I";
			}
			var colexptype = $('#lstExpressionType'+i).val();
			var colexptxt = $('#txtExpressionText'+i).val();
			var colfmttype = $('#lstFormatType'+i).val();
			if(colfmttype=="-1"){
				colfmttype="";
			}
			
			 var magType=$('#txtMagProp'+i).attr('data-type');
			    if(magType=="-1"){
			    	magType="";
			    }
			    var magSel=$('#txtMagProp'+i).attr('data-selection');
			    var magqId=$('#txtMagProp'+i).attr('data-queryId');
			    var maguCl=$('#txtMagProp'+i).attr('data-usedColumn');
			    if(maguCl=="-1"){
			    	maguCl="";
			    }
			    var magdCl=$('#txtMagProp'+i).attr('data-displayColumn');
			    if(magdCl=="-1"){
			    	magdCl="";
			    }
			    var magSts=$('#txtMagProp'+i).attr('data-status');
			    if(magSts=="-1"){
			    	magSts="";
			    }
				var colIcon = "fa fa-columns";
				if($('.selDataTreeList > li:eq('+idx+')').attr("data-datatype")=="V"){
					colIcon = "fa fa-tablet";
				}
			    if($('#magChk'+i).prop('checked') ==true){
			    	var newCol = '<li title="'+colNme+'" data-coltype="D" data-coltableid="'+tblId+'" data-colid="'+(maxColId+1)+'" data-colname="'+colNme+'" data-colaliasname="'+colNme+'" data-colsortcolumn="'+(maxColId+1)+'" data-coltype="D" data-coldisplaytype="'+coldisplaytype+'" data-colattributetype="'+colattrType+'" data-colexperssiontype="'+colexptype+'" data-colexperssiontext="'+colexptxt+'" data-colformattype="'+colfmttype+'" data-colmagenableflag="Y" data-colmagtype="'+magType+'"	data-colmagselections="'+magSel+'" data-colmagdefault="" data-colmagqueryid="'+magqId+'" data-colmagdisplaycolumn="'+magdCl+'"	data-colmagusecolumn="'+maguCl+'" data-colfolderids="" data-colvccstatus="'+magSts+'" data-colprop=""><label class="chkcontainer"><input type="checkbox" class="treeSrcChk SrcChk treeColChk"><span class="itemType"><i class="'+colIcon+'" aria-hidden="true"></i></span><span class="checkmark"></span></label><label class="col_"'+colNme+'"'+tblNme+'><a class="ib ftreeA collapseUl tabColumnName" href="#">'+colNme+'</a><i class="delCol fa fa-times" aria-hidden="true"></i></label></li>';
			    	$('.selDataTreeList > li:eq('+idx+')').children("ul").append(newCol);
			    }else{
			    	var newCol = '<li title="'+colNme+'" data-coltype="D" data-coltableid="'+tblId+'" data-colid="'+(maxColId+1)+'" data-colname="'+colNme+'" data-colaliasname="'+colNme+'" data-colsortcolumn="'+(maxColId+1)+'" data-coltype="D" data-coldisplaytype="'+coldisplaytype+'" data-colattributetype="'+colattrType+'" data-colexperssiontype="'+colexptype+'" data-colexperssiontext="'+colexptxt+'" data-colformattype="'+colfmttype+'" data-colmagenableflag="N" data-colmagtype="" data-colmagselections="" data-colmagdefault="" data-colmagqueryid="" data-colmagdisplaycolumn="" data-colmagusecolumn="" data-colfolderids="" data-colvccstatus="" data-colprop=""><label class="chkcontainer"><input type="checkbox" class="treeSrcChk SrcChk treeColChk"><span class="itemType"><i class="'+colIcon+'" aria-hidden="true"></i></span><span class="checkmark"></span></label><label class="col_"'+colNme+'"'+tblNme+'><a class="ib ftreeA collapseUl tabColumnName" href="#">'+colNme+'</a><i class="delCol fa fa-times" aria-hidden="true"></i></label></li>';
			    	$('.selDataTreeList > li:eq('+idx+')').children("ul").append(newCol);
			    }
			    
		  	    if($('#i_typeSelect'+i).prop("checked") ==true){
		  	    	$('.selDataTreeList > li:eq('+idx+')').children("ul").find('li:last');
		  	    	
	    	    	var idenqid =$('#i_flagTxt'+i).attr('data-idenQueryId');
					var idenJoinType =$('#i_flagTxt'+i).attr('data-idenJoinType');
					var idenCond =$('#i_flagTxt'+i).attr('data-idenCond');
					var idenFilter =$('#i_flagTxt'+i).attr('data-idenFilter');
					var idenCnt =$('#i_flagTxt'+i).attr('data-idenCnt');
					
					$('.selDataTreeList > li:eq('+idx+')').children("ul").find('li:last').attr('data-idenqueryid',idenqid);
					$('.selDataTreeList > li:eq('+idx+')').children("ul").find('li:last').attr('data-idenjointype',idenJoinType);
					$('.selDataTreeList > li:eq('+idx+')').children("ul").find('li:last').attr('data-idencond',idenCond);
					$('.selDataTreeList > li:eq('+idx+')').children("ul").find('li:last').attr('data-idenfilter',idenFilter);
					$('.selDataTreeList > li:eq('+idx+')').children("ul").find('li:last').attr('data-idencnt',idenCnt);
					 for(var k=0;k<idenCnt;k++){
						var h=k+1;
						var col =$('#i_flagTxt'+i).attr('data-colidencol'+h);
						var collabel =$('#i_flagTxt'+i).attr('data-colidencollabel'+h);
						var colsort=$('#i_flagTxt'+i).attr('data-colidencolsort'+h);
						$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-idencol'+h,col);
						$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-idencollabel'+h,collabel);
						$('.selDataTreeList > li:eq('+idx+') > ul.subList > li:eq('+i+')').attr('data-idencolsort'+h,colsort);
					 } 
	    	    		
	    	    }	
		  	    
	  }
	});
	queryColumnXML = queryColumnXML + "</columns>";
	var parentIndex =$('.slidingDivQueryColumnPop > #mainqueryColumnPop #txtTabPosition').val();
	$('ul.selDataTreeList > li:eq('+idx+')').attr('data-columnxml',queryColumnXML);
	lightcloseQueryColumnPop();
}
function fnDeleteDataRestrictionColumns(){
	var index    =$('#oKColPrp').attr('data-restrictionindex');
    var datarestriction =$('#txtDataRestColPrp'+index).val();
    var colName  =$('#txtListColName'+index).val();
	var type="D";
	if($('#m_typeSelect'+index).prop("checked")==true){
		type="M";
	}else if($('#i_typeSelect'+index).prop("checked")==true){
		type="I";
	}
	var display  =$('#lstColDisplayType'+index).val();
	var format  =$('#lstFormatType'+index).val();
	
	var finalXml = "<column><name>"+colName+"</name><type>"+type+"</type><auth></auth><display>"+display+"</display><format>"+format+"</format></column>";
	$('#txtDataRestColPrp'+index).val(finalXml);
	
	$('#dataChk'+index).prop('checked',false);
	$('#lightcontentreview').css('z-index','25');
	$('#lightcontentQueryColumnPop > #commonOverlay').remove();
	/*$('body').append('<div id="commonOverlay" style="z-index:23 !important;"></div>');*/
	$('#lightcontentreview > .wowwindow-controlbar > .wowwindow-title').html("Review");
	lightclosereview();
}
function lightcloseQueryColumnPop(){
	$('#lightcontentQueryColumnPop').fadeOut("fast");
	 $("#lightcontentQueryColumnPop .wowwindow-titleQueryPropmtPop").html("Table based columns");
	if ($('body > #commonOverlay')) {
		$('body > #commonOverlay').remove();
	}
	if(document.getElementById('txtTabPosition')){
		$('#txtTabPosition').remove();
	}
	$('#queryDivConColumnPopValidate').html('');
	$('#txtTblIdx').val('');
}
function fnDataRestrictionColumns(obj){
	var index    =$('#oKColPrp').attr('data-restrictionindex');
	var colName  =$('#txtListColName'+index).val();
	var type="D";
	if($('#m_typeSelect'+index).prop("checked")==true){
		type="M";
	}else if($('#i_typeSelect'+index).prop("checked")==true){
		type="I";
	}
	var display  =$('#lstColDisplayType'+index).val();
	var format  =$('#lstFormatType'+index).val();
	if(!stringHasValue(display)){
		display=="-1";
	}
	if(!stringHasValue(format)){
		format=="-1";
	}
	var category  =$('#lstDataRestriction').val();
	var finalXml = "";
	    finalXml = finalXml + "<column><name>" + colName + "</name>";
		finalXml = finalXml + "<type>"+type+"</type>";
		if(category=="-1"){
			finalXml = finalXml + "<auth>";
		}else{
			finalXml = finalXml + "<auth><category>" + category + "</category>";
		}
		
	var lab=$('.rem').length;
		for(var k=0; k<lab; k++){
			var h=k+1;
			var tagName = $('#lab'+k).attr('class');
			var labSelText = $('#labSel'+h).val();
			finalXml = finalXml + "<" +tagName+ ">" +labSelText+ "</" +tagName+ ">";
		}
		finalXml = finalXml + "</auth><display>"+display+"</display><format>"+format+"</format></column>";
	document.getElementById('txtDataRestColPrp'+index).value=finalXml;
	var index    =$('#oKColPrp').attr('data-restrictionindex');
    var datarestriction =$('#txtDataRestColPrp'+index).val();
	if(stringHasValue(datarestriction) && datarestriction.indexOf("<category>")!="-1"){
	   $('#dataChk'+index).prop('checked',true);	
	}else{
		$('#dataChk'+index).prop('checked',false);
	}
	lightclosereview();closeIndex();
}
function closeIndex(){
	var index    =$('#oKColPrp').attr('data-restrictionindex');
    var datarestriction =$('#txtDataRestColPrp'+index).val();
	if(stringHasValue(datarestriction) && datarestriction.indexOf("<category>")!="-1"){
	   $('#dataChk'+index).prop('checked',true);	
	}else{
		$('#dataChk'+index).prop('checked',false);
	}
	$('#lightcontentreview').css('z-index','25');
	$('#lightcontentQueryColumnPop > #commonOverlay').remove();
	/*$('body').append('<div id="commonOverlay" style="z-index:23 !important;"></div>');*/
	$('#lightcontentreview > .wowwindow-controlbar > .wowwindow-title').html("Review");
}

function fnDataRestriction(restriction,index){
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
   		if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
        	$(".slidingDiv").slideToggle();
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }	
	var queryString='';
	if(stringHasValue(restriction)){
		var str =$('#lstDataRestriction').val();
		queryString=queryString+'queryString='+str;
	}
	var str =$('#lstDataRestriction').val();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dataRestriction.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		async: false,
		beforeSend: function (){
			document.getElementById('lightcontentreview').style.display='none';
			document.getElementById('fadecontentreview').style.display='none';
			showProgressBar();
		},complete: function (){
			hideProgressBar();
			$('#lightcontentreview').css('z-index','999');
			document.getElementById('lightcontentreview').style.display='block';
			document.getElementById('fadecontentreview').style.display='block';
			$('#oKColPrp').attr('data-restrictionindex',index);
			index = $('#oKColPrp').attr('data-restrictionindex');
			var colName  =$('#txtListColName'+index).val();
			$('#lightcontentreview > .wowwindow-controlbar > .wowwindow-title').html(colName+" Category");
			if ($('#lightcontentQueryColumnPop > #commonOverlay').length==0) {
				$('#lightcontentQueryColumnPop').append('<div id="commonOverlay" style="z-index:23 !important;"></div>');
			}
			var colPrpVal =document.getElementById('txtDataRestColPrp'+index).value;
			if(stringHasValue(colPrpVal)){
				var xml =colPrpVal;
				var matchGroupXmlPattern = new RegExp("<category>(.*?)</category>","g");
					var matchGroupXml = matchGroupXmlPattern.exec(xml);
				    if(matchGroupXml!=null){
					   var category = matchGroupXml[1];
					   $('#lstDataRestriction').val(category);
					   $('#lstDataRestriction').trigger("liszt:updated");
					}
					if(!stringHasValue(restriction)){
					    fnDataRestriction('restriction',index);
					}
					var lab=$('.rem').length;
					for(var k=0; k<lab; k++){
						var tagName = $('#lab'+k+'').attr('class');
						var matchGroupXmlPatternName = new RegExp("<"+tagName+">(.*?)</"+tagName+">","g");
						var matchGroupXmlName = matchGroupXmlPatternName.exec(xml);
						if(matchGroupXmlName!=null){
							 var value = matchGroupXmlName[1];
							 var h=k+1;
								$('#labSel'+h).val(value);
								$('#labSel'+h).trigger("liszt:updated"); 
						}
					}
			}
			if(str=="-1"){
				$('#lstDataRestriction').val("-1");
			   $('#lstDataRestriction').trigger("liszt:updated");
			}
		},success: function(output) {
			 if(output!="" && output!="0"){
				 if(!stringHasValue(restriction)){
			 	 	$('#lightcontentreview').html(output);
				 }else{
					 var el = document.createElement( 'div' );
						 el.innerHTML = output;
						 $('.rem').remove();
				     if($(el).find('#listmacrCont').length=="1"){
					    var res=$(el).find('#listmacrCont').html();
					    $('#listmacrCategory').append(res);
					    var lab=$(el).find('.slidingDiv1 #listmacrCont tr').length;
					    var hSel="";
					    
					    
					    $( '#queryDivConColumnPopValidate tr' ).each(function( index ) {
						    var t=$('#txtListColName'+index).val();
						    hSel= hSel +"<option value="+t+">"+t+"</option>"; 
					    });
					    for(var k=0;k<lab;k++){
						    var h=k+1;
					    	$('.slidingDiv1 #listmacrCategory tr:eq('+h+') td:eq(1)').html($("<select name='labSel"+h+"' id='labSel"+h+"' style='width: 278px;'>"+hSel+"</select>"));
					    }
					    $('.slidingDiv1 #listmacrCont').remove();
				     }
				 }
		      }else{
		 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>"/></p>');
		      }
		}
	});
}
$(window).resize(function(){
	setEqlHgt();
	cenH=$('#center').parent().outerHeight(true);
	setTimeout(function(){
		var contentHeight = $("#rightContSec").height();
		if($(".hashScreen").is(":visible")){
			$(".hashBody.VcRight1Body").outerHeight(contentHeight-43);
		}
		if($(".relationScreen").is(":visible")){
			$(".relationshipHld.VcRight1Body").outerHeight(contentHeight-43);
		}
		if($(".folderScreen").is(":visible")){
			var headHeight = $(".folderScreen .VcRight1Head").height();
			var propSecHgt = $("#rightPropSec").height();
			if($("#rightPropSec").is(":visible")){
				var propSecHgt = $("#rightPropSec").height() + 10;
				$("#rightContSec").height(contentHeight - propSecHgt);
				$(".chooseColForFolder.VcRight1Body").outerHeight(contentHeight-20 - headHeight - propSecHgt);
			}else{
				$("#rightContSec").css({"heihgt":"100%"});
				$(".chooseColForFolder.VcRight1Body").outerHeight(contentHeight-20 - headHeight);
			}
		}
		if($("#clsStagingQuery1").is(":visible")){
			var headHgt = $("#tabs1 .x-tab-panel-header.x-unselectable").outerHeight()
			var marginPadding = 45;
			$("#clsStagingQuery1").outerHeight(contentHeight - 20 - headHgt);
		}
		if($("#clsSqlQuery").is(":visible")){
			var headHgt = $("#tabs1 .x-tab-panel-header.x-unselectable").outerHeight();
			var topPosition = $(".dataSourceUlHld").position().top;
			var marginPadding = 40;
			$("#clsSqlQuery").outerHeight(contentHeight-(20 + headHgt));
			$(".dataSourceUlHld").outerHeight(contentHeight-(marginPadding + headHgt + topPosition));
		}
		if($("#clsMetaData").is(":visible")){
			var headHgt = $("#tabs2 .x-tab-panel-header.x-unselectable").outerHeight();
			var topPosition = $(".treeSourceUlHld").position().top;
			var marginPadding = 40;
			if($("#rightPropSec").is(":visible")){
				var propSecHgt = $("#rightPropSec").height() + 10;
				$("#rightContSec").height(contentHeight - propSecHgt);
				$("#clsMetaData").outerHeight(contentHeight-(20 + headHgt + propSecHgt));
				$(".treeSourceUlHld").outerHeight(contentHeight-(marginPadding + headHgt + topPosition + propSecHgt));
			}else{
				$("#rightContSec").css({"heihgt":"100%"});
				$("#clsMetaData").outerHeight(contentHeight-(20 + headHgt));
				$(".treeSourceUlHld").outerHeight(contentHeight-(marginPadding + headHgt + topPosition));
			}
		}
		if($("#clsManualQuery").is(":visible")){
			var headHgt = $("#tabs2 .x-tab-panel-header.x-unselectable").outerHeight();
			var innerHeadHgt = $("#tabs3 .x-tab-panel-header.x-unselectable").outerHeight();
			var topPosition = $("#clsManualQuery #tabs3").position().top;
			var marginPadding = 40;
			if($("#rightPropSec").is(":visible")){
				var propSecHgt = $("#rightPropSec").height() + 10;
				$("#rightContSec").height(contentHeight - propSecHgt);
				$("#clsManualQuery").outerHeight(contentHeight-(20 + headHgt + propSecHgt));
				$("#tabs3").outerHeight(contentHeight-(marginPadding + headHgt + topPosition + 20 + propSecHgt));
				$("#clsManualSqlQuery").outerHeight(contentHeight-(marginPadding + headHgt + topPosition + innerHeadHgt + 20 + propSecHgt));
			}else{
				$("#rightContSec").css({"heihgt":"100%"});
				$("#clsManualQuery").outerHeight(contentHeight-(20 + headHgt));
				$("#tabs3").outerHeight(contentHeight-(marginPadding + headHgt + topPosition + 20));
				$("#clsManualSqlQuery").outerHeight(contentHeight-(marginPadding + headHgt + topPosition + innerHeadHgt + 20));
			}
		}
	}, 1000);
});
$(document).mouseup(function(e){
    var container = $(".getColNameHld");
    // if the target of the click isn't the container nor a descendant of the container
    if (!container.is(e.target) && container.has(e.target).length === 0){
        container.remove();
    }
});
function setEqlHgt(){
	cenH= 0;
	mvH=0;
	vcHeaderHgt = 0;
	dataH = 0;
	vcBdyHgt = 0;
	setVcBodyHgt = 0;
	setPropHgt = 0; 
	setRContHgt = 0; 
	var cenH=$('#center').parent().height();
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	dataH=cenH - mvH;
	var dataHCheck=cenH+"px";
	
	setTimeout(function(){
		var cenH=$('#center').parent().height();
		var dataHCheck=cenH+"px";
		$('#mainDiv').height(dataHCheck);
		
		if(stringHasValue($('#VcHeader').height()) && $('#VcHeader').height()!="0"){
			$("#VcBody").height($('#mainDiv').height()-$('#VcHeader').height()-30);
		}else{
			$("#VcBody").height($('#mainDiv').height()-65);
		}
		vcBdyHgt = $("#VcBody").height();
		$(".VcBodyLeft").outerHeight(vcBdyHgt);
		$(".VcBodyRight").outerHeight(vcBdyHgt);
		$("#rightContSec").outerHeight(vcBdyHgt);
		
		setPropHgt = $("#rightPropSec").outerHeight(true);;
		setRContHgt = vcBdyHgt - setPropHgt;
	}, 400);
}
function titleCase(string) {
    var sentence = string.toLowerCase().split(" ");
    for(var i = 0; i< sentence.length; i++){
       sentence[i] = sentence[i][0].toUpperCase() + sentence[i].slice(1);
    }
    return sentence;
}
function fnDeletePromptDetails(){
	var idx= $('#hltRow').val();
	$('#txtMagProp'+idx).attr('data-type','');
	$('#txtMagProp'+idx).attr('data-selection','');
	$('#txtMagProp'+idx).attr('data-queryId','');
	$('#txtMagProp'+idx).attr('data-usedColumn','');
	$('#txtMagProp'+idx).attr('data-displayColumn','');
	$('#txtMagProp'+idx).attr('data-status','');
	$('#magChk'+idx).prop('checked',false);
	$('#hltRow').val('');
	lightcloseQueryPromptPop(idx);
	return false;
}
function fnSavePromptDetails(){
	var magType=$('#txtColMagType').val();
	if(document.getElementById('txtColMagType').value =='-1'){
		$.msgBox({
			title:"Maginifier Type",
		    content:"Please select value for Magnifier Type",
		    type:"error",
		    afterClose: function() { 
		    $('#txtColMagType').chosen().trigger("liszt:activate");
		    document.getElementById('txtColMagType').focus(); }
		});
		return false;			
	}
	var queryId=$('#txtMagqueryid').val();
	if(!stringHasValue(queryId)){
		$.msgBox({
			title:"Query ID",
		    content:"Please select value for Query ID",
		    type:"error",
		    afterClose: function() { 
		    document.getElementById('txtMagqueryid').focus(); }
		});
		return false;			
	}
	
	var useCol=$('#txtUsedColumn').val();
	if(document.getElementById('txtUsedColumn').value =='-1'){
		$.msgBox({
			title:"Used Column",
		    content:"Please select value for Used Column",
		    type:"error",
		    afterClose: function() { 
		    $('#txtUsedColumn').chosen().trigger("liszt:activate");
		    document.getElementById('txtUsedColumn').focus(); }
		});
		return false;			
	}
	
	var displayCol=$('#txtDisplayColumn').val();
	if(document.getElementById('txtDisplayColumn').value =='-1'){
		$.msgBox({
			title:"Display Column",
		    content:"Please select value for Display Column",
		    type:"error",
		    afterClose: function() { 
		    $('#txtDisplayColumn').chosen().trigger("liszt:activate");
		    document.getElementById('txtDisplayColumn').focus(); }
		});
		return false;			
	}
	
	var status=$('#lstMagColStatus').val();
	if(document.getElementById('lstMagColStatus').value =='-1'){
		$.msgBox({
			title:"Status",
		    content:"Please select value for Status",
		    type:"error",
		    afterClose: function() { 
		    $('#lstMagColStatus').chosen().trigger("liszt:activate");
		    document.getElementById('lstMagColStatus').focus(); }
		});
		return false;			
	}
	var magSelection ="S";
	if($('#mmag_typeSelect').prop("checked")==true){
		magSelection ="M";
	}
	var idx= $('#hltRow').val();
	$('#txtMagProp'+idx).attr('data-type',magType);
	$('#txtMagProp'+idx).attr('data-selection',magSelection);
	$('#txtMagProp'+idx).attr('data-queryId',queryId);
	$('#txtMagProp'+idx).attr('data-usedColumn',useCol);
	$('#txtMagProp'+idx).attr('data-displayColumn',displayCol);
	$('#txtMagProp'+idx).attr('data-status',status);
	$('#hltRow').val('');
	$('#magChk'+idx).prop('checked',true);
	lightcloseQueryPromptPop(idx);
	return false;
}

function fnAutoMap(){
	var hashArrCnt= "";
	if($('#hTxtHashArrayCount').length>0){
		hashArrCnt= document.getElementById('hTxtHashArrayCount').value;	
	}
	var dataCheck="rel";
	var arryhashArr = [];
	var arryhashValArr = [];
	var hashVarAL="";
	var hashVarValueAL="";
  	if(hashArrCnt>0){
  		hashVarAL=document.getElementById('promtpsHashArr').value;
  		hashVarValueAL=document.getElementById('promtpsHashValArr').value;
  	}
	if($('#lightcontentQueryIdentifierPop').css('display')=="block"){
		dataCheck ="";
		var catalogId=$('#txtCatalogId').val();
		if(!stringHasValue(catalogId)){
			$.msgBox({
				title:"Catalog ID",
			    content:"Please enter value for Catalog ID",
			    type:"error",
			    afterClose: function() { 
			    document.getElementById('txtCatalogId').focus(); }
			});
			return false;			
		}
		var queryId=$('#txtIdentifierqueryid').val();
		if(!stringHasValue(queryId)){
			$.msgBox({
				title:"Query ID",
			    content:"Please select value for Query ID",
			    type:"error",
			    afterClose: function() { 
			    document.getElementById('txtIdentifierqueryid').focus(); }
			});
			return false;			
		}
		var index =$('#identifierColIndex').val();
		var colName =$('#txtListColName'+index).val();
		var colID =$('#txtListColName'+index).parent().attr('data-colid');
		var identifierJoinType = $("#identifierJoinType").val();
		if(identifierJoinType=="-1"){
			var title="Join Type";
			var content="Please select a value for Join Type";
			showAlert(title, content, 'error', 'identifierJoinType');
			return false;
		}
		
		var tableid="";
		var flag=false;
		var fromTableId ="";
		var fromTableAliasName ="";
		$('.selDataTreeList input[type=radio]').each(function(i){
			if($(this).is(':checked') == true && flag==false){
				tableid =$(this).parent().parent().parent().attr('data-tableid');
				flag=true;
				fromTableId = $(this).parent().parent().parent().attr("title");
				fromTableAliasName = $(this).parent().parent().parent().attr("data-aliasname");
			}
		});
		var joinType= document.querySelector('input[name="joinType"]:checked').value; 

		var data=hashVarAL.split("@~@");
	       	for (var d=0;d<data.length;d++) { 
	           	var val=data[d];
	           	if(stringHasValue(val)){
	           		var myString= val.charAt(0);
	       			if(myString==","){
	       				val = val.substr(1);
	       			}
	       			arryhashArr.push(val);
	           	}
	       }
       	var dataVal=hashVarValueAL.split("@~@");
	       	for (var d=0;d<dataVal.length;d++) { 
	   			var val=dataVal[d];
	   			if(stringHasValue(val)){
	   				var myString= val.charAt(0);
	   			if(myString==","){
	   				val = val.substr(1);
	   			}
	   			arryhashValArr.push(val);
	   			}
	       }
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		var queryString='';
		queryString=queryString+'csrfPreventionSalt='+saltToken;
		queryString=queryString+'&colId='+colID;
		queryString=queryString+'&catalogId='+catalogId;
		queryString=queryString+'&queryId='+queryId;
		queryString=queryString+'&fromTableId='+fromTableId;
		queryString=queryString+'&fromTableAliasName='+fromTableAliasName;
		queryString=queryString+'&colAliasName='+colName;
		queryString=queryString+'&tableId='+tableid;
		queryString=queryString+'&identifierJoinType='+identifierJoinType;
		queryString=queryString+'&joinType='+joinType;

	}else{
		var relFrmTblId = $("#relFrmTblId").val();
		if(relFrmTblId=="-1"){
			var title="From Table ID";
			var content="Please select a value for From Table ID";
			showAlert(title, content, 'error', 'relFrmTblId');
			return false;
		}
		var relToTablId = $("#relToTablId").val();
		if(relToTablId=="-1"){
			var title="To Table ID";
			var content="Please select a value for To Table ID";
			showAlert(title, content, 'error', 'relToTablId');
			return false;
		}
		if(relFrmTblId == relToTablId){
			var title="From & To Table ID";
			var content="From & To Table ID should be different";
			showAlert(title, content, 'error', '');
			return false;
		}
		var relJoinType = $("#relJoinType").val();
		if(relJoinType=="-1"){
			var title="Join Type";
			var content="Please select a value for Join Type";
			showAlert(title, content, 'error', 'relJoinType');
			return false;
		}
		var fromTableAliasName="";
		var toTableAliasName="";
		 $('.selDataTreeList>li').each(function() {
			var tabAliasName = $(this).attr("data-aliasname");
			if(tabAliasName == relFrmTblId){
				fromTableAliasName =$(this).attr("data-aliasname");
				relFrmTblId =$(this).attr("title");
			}
			if(tabAliasName == relToTablId){
				toTableAliasName =$(this).attr("data-aliasname");
				relToTablId =$(this).attr("title");
			}
		}); 
		var joinType= document.querySelector('input[name="joinType"]:checked').value; 

		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		var queryString='';
		queryString=queryString+'csrfPreventionSalt='+saltToken;
		queryString=queryString+'&fromTableId='+relFrmTblId;
		queryString=queryString+'&toTableId='+relToTablId;
		queryString=queryString+'&relJoinType='+relJoinType;
		queryString=queryString+'&fromTableAliasName='+fromTableAliasName;
		queryString=queryString+'&toTableAliasName='+toTableAliasName;
		queryString=queryString+'&joinType='+joinType;
	}
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
   		 if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
        	$(".slidingDiv").slideToggle(); 
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }	
     if(ajx_req1){
 	  	ajx_req1.abort();
     }
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getAutoMapList.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 data:{arryhashArr:arryhashArr,arryhashValArr:arryhashValArr},
 		 	 beforeSend: function (){
         		    showProgressBar();
      	 	  },complete: function (){
		          	hideProgressBar();
     	      },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 			 		var el = document.createElement('div');
 					    el.innerHTML = output;
 					  var data = $(el).find('.relJoinStr').html();
 					  if(stringHasValue(data)){
 						  data =data.trim();
 						  if(dataCheck=="rel"){
 							 $('#relJoinStr').val(data);  
 						  }else{
 							 $('#identifierJoinStr').val(data);
 						  }
 					  }else{
 						 $.msgBox({
 	 					    title:"Auto Map",
 	 					    content:"No mapping found",
 	 					    type:"error"
 	 					});
 					  }
 			      }else{
 			    	 $.msgBox({
 					    title:"Auto Map",
 					    content:"No mapping found",
 					    type:"error"
 					});
 			      }
 	 			}
 		  });
}

function fnRestrictTable(){
	var len=$('.selDataTreeList > li').length;
	if(len=="0"){
		$.msgBox({
		    title:"Tree",
		    content:"Please select a table",
		    type:"error"
		});
		return false;
	}
	/* var hgt=$("#rightPropSec").height();
	if(hgt=="36"){
		$("#rightPropSec").show();
	} */
	var table="";
	var flag=false;
	var parentIndex="";
	$('.selDataTreeList input[type=radio]').each(function(i){
		if($(this).is(':checked') == true && flag==false){
			table =$(this).find('label:eq(1) > a').text();
			flag=true;
			parentIndex=i;
		}
	});
	if(!stringHasValue(parentIndex)){
		$.msgBox({
		    title:"Table",
		    content:"Please select a table",
		    type:"error"
		});
		return false;
	}
		var thisParPar = $(".selDataTreeList > li:eq("+parentIndex+")");
		    thisParPar.find("ul.subList li").each(function(i){
				var getThisColName = $(this).attr("data-colname");
				var getThisColType = $(this).attr("data-coltype");
				var getThisColAttrType = $(this).attr("data-colattributetype");
				var getThisColDisplayType = $(this).attr("data-coldisplaytype");
				var getThisFmtType = $(this).attr("data-colformattype");
				var getThisExpType = $(this).attr("data-colexperssiontype");
				var getThisExpTxt = $(this).attr("data-colexperssiontext");
				
				var getThisMType = $(this).attr("data-colmagtype");
				var getThisMSel = $(this).attr("data-colmagselections");
				var getThisDCol = $(this).attr("data-colmagdisplaycolumn");
				var getThisMDef = $(this).attr("data-colmagdefault");
				var getThisUCol = $(this).attr("data-colmagusecolumn");
				var getThisFID = $(this).attr("data-colfolderids");
				var getThisStat = $(this).attr("data-colvccstatus");
				var getThisQID = $(this).attr("data-colmagqueryid");
				var getThisColID = $(this).attr("data-colid");
				var getThisIdenQID = $(this).attr("data-colidenqueryid");
				if(getThisColAttrType =="A"){
					getThisColAttrType ="D";
				}
				//getThisColAttrType //{DATE=D, BLOB=Y, NUMBER=N, CLOB=Y, CHAR=T, VARCHAR2=Y}
				// select * from NUM_SUB_TAB t where NUM_TAB='2004' AND NUM_SUBTAB_DESCRIPTION='ORACLE'
				//select * from ALPHA_SUB_TAB t where ALPHA_TAB='2014' AND INTERNAL_STATUS='1'

				if(getThisColAttrType=="T"){
					type="Y";
				}
				
				var rowIndex="2";
				if(isOdd(i)){
					rowIndex="1";
				}
				addTreeDataListing(i,getThisColType,getThisColName,getThisColDisplayType,getThisExpType,getThisColID);
				fnSeltype(i,getThisColAttrType, getThisColDisplayType, getThisFmtType);
				 
				$('#txtMagProp'+i).attr('data-type',getThisMType);
				$('#txtMagProp'+i).attr('data-selection',getThisMSel);
				$('#txtMagProp'+i).attr('data-displaycolumn',getThisDCol);
				$('#txtMagProp'+i).attr('data-colmagdefault',getThisMDef);
				$('#txtMagProp'+i).attr('data-usedcolumn',getThisUCol);
				$('#txtMagProp'+i).attr('data-colfolderids',getThisFID);
				$('#txtMagProp'+i).attr('data-status',getThisStat);
				$('#txtMagProp'+i).attr('data-queryid',getThisQID);
				
				if(stringHasValue(getThisIdenQID)){
					var getThisIdenQID = $(this).attr("data-colidenqueryid");
					var getThisIdenJType = $(this).attr("data-colidenjointype");
					var getThisIdenCnd = $(this).attr("data-colidencond");
					var getThisIdenFilt = $(this).attr("data-colidenfilter");
					var getThisIdenCnt = $(this).attr("data-colidencnt");
							 
					$('#i_flagTxt'+i).attr('data-idenqueryid',getThisIdenQID);
					$('#i_flagTxt'+i).attr('data-idenjointype',getThisIdenJType);
					$('#i_flagTxt'+i).attr('data-idencond',getThisIdenCnd);
					$('#i_flagTxt'+i).attr('data-idenfilter',getThisIdenFilt);
					$('#i_flagTxt'+i).attr('data-idencnt',getThisIdenCnt);
					
					var idx = i;
					var len=$('#identifyColDiv div').length;
					for(var k=0; k<len; k++){
						var h=k+1;
						var getThisIdenCol = $(this).attr("data-colidencol"+h);
						var getThisIdenColLabel = $(this).attr("data-colidencollabel"+h);
						var getThisIdenColSort = $(this).attr("data-colidencolsort"+h);
					
						$('#i_flagTxt'+i).attr('data-colidencol'+h,getThisIdenCol);
						$('#i_flagTxt'+i).attr('data-colidencollabel'+h,getThisIdenColLabel);
						$('#i_flagTxt'+i).attr('data-colidencolsort'+h,getThisIdenColSort);

					}
				}
				
				/*ColAttrType*/
				$('#m_typeSelect'+i+'').attr("checked",false);
				$('#d_typeSelect'+i+'').attr("checked",false);
				$('#i_typeSelect'+i+'').attr("checked",false);
				
				$('#i_flagblue'+i+'').removeAttr('style');
				$('#i_flaggrey'+i+'').removeAttr('style');
				
				if(getThisColAttrType=="N" || getThisColAttrType=="M"){
					$('#m_typeSelect'+i+'').attr("checked",true);
					$('#i_flagblue'+i+'').css('display','none');
				}else if(getThisColAttrType=="Y" || getThisColAttrType=="D"){
					$('#d_typeSelect'+i+'').attr("checked",true);
					$('#i_flagblue'+i+'').css('display','none');
				}else{
					$('#i_typeSelect'+i+'').attr("checked",true);
					$('#i_typeSelect'+i+'').attr("checked",true);
					$('#i_flaggrey'+i+'').css('display','none');
				}
				/*ColFmtType*/
				if(stringHasValue(getThisFmtType)){
					$('#lstFormatType'+i).val(getThisFmtType);
			    	$('#lstFormatType'+i).attr('disabled', false);
					$('#lstFormatType'+i).trigger("liszt:updated");
				}
				/*ColDispayType*/
				if(stringHasValue(getThisColDisplayType)){
					$('#lstColDisplayType'+i).val(getThisColDisplayType);
					$('#lstColDisplayType'+i).attr('disabled', false);
					$('#lstColDisplayType'+i).trigger("liszt:updated");
				}
				
				if(getThisColType=="T"){
					$('#lstExpressionType'+i).val("DBCOL");
					$('#lstExpressionType'+i).attr('disabled', true);
					$('#lstExpressionType'+i).trigger("liszt:updated");
					$('#txtExpressionText'+i).css('display','none');
				}else{
					var flag=false;
					$('#lstExpressionType'+i+' > option').each(function() {
						if($(this).val()=="DBCOL"){
							$(this).attr('disabled', true ); 
						}else{
							if(flag ==false){
								if(stringHasValue(getThisExpType)){
						    		flag=true;
									$(this).attr('disabled', false );
									$('#lstExpressionType'+i).val(getThisExpType);

								}else{
									$(this).attr('disabled', true );
								}
							}
						}
					});
					$('#txtExpressionText'+i).val(getThisExpTxt);
					$('#lstExpressionType'+i).trigger("liszt:updated");
				}
				
				var dataselection =$('#txtMagProp'+i).attr('data-selection');
				if(stringHasValue(dataselection) && dataselection!="-1"){
				   $('#magChk'+i).prop('checked',true);	
				}else{
					$('#magChk'+i).prop('checked',false);
				}
				var datarestriction =$('#txtDataRestColPrp'+i).val();
				if(stringHasValue(datarestriction) ){
				   $('#dataChk'+i).prop('checked',true);	
				}else{
					$('#dataChk'+i).prop('checked',false);
				}
				$('#txtTblIdx').val(parentIndex);
		    });
		    setDataForValidation(parentIndex);
			$('#lightcontentQueryColumnPop').fadeIn("fast");
		    var mainPopUpDivHgt = $("#lightcontentQueryColumnPop").height();
		    var headHgt = $("#lightcontentQueryColumnPop .wowwindow-controlbar").height();
		    var confirmHgt = $("#lightcontentQueryColumnPop .confirmTable").height();
			var finalHgt = mainPopUpDivHgt - (headHgt + confirmHgt); 
			var titl=$(".selDataTreeList > li:eq("+parentIndex+")").attr('title');
			$("#lightcontentQueryColumnPop #mainqueryColumnPop").height(finalHgt);
			 $("#lightcontentQueryColumnPop .wowwindow-titleQueryPropmtPop").html(titl);
			$('body').append('<div id="commonOverlay" style="z-index:23 !important;"></div>');
	return false;
}
function fnCloneTable(){
	var len=$('.selDataTreeList > li').length;
	if(len=="0"){
		$.msgBox({
		    title:"Tree",
		    content:"Please select a table",
		    type:"error"
		});
		return false;
	}
	/* var hgt=$("#rightPropSec").height();
	if(hgt=="36"){
		$("#rightPropSec").show();
	} */
	var table="";
	var flag=false;
	var parentIndex="";
	$('.selDataTreeList input[type=radio]').each(function(i){
		if($(this).is(':checked') == true && flag==false){
			table =$(this).find('label:eq(1) > a').text();
			flag=true;
			parentIndex=i;
		}
	});
	if(!stringHasValue(parentIndex)){
		$.msgBox({
		    title:"Table",
		    content:"Please select a table",
		    type:"error"
		});
		return false;
	}
	var thisParPar = $(".selDataTreeList > li:eq("+parentIndex+")");
	
	getDataType = thisParPar.attr("data-datatype");
	getDataColXml = thisParPar.attr("data-columnxml");
	getThisLabel = thisParPar.attr("data-tablename");
	getThisDataSrc = thisParPar.attr("data-datasource");
	tableNameForDuplicateTree = thisParPar.attr("data-aliasname");
	var vcqdQueryId = thisParPar.attr("data-queryid");
	var currentLeftTreeArray = [];
	if(getDataType=='T'){
		getHiddenIpVal = "hTxt_"+getThisDataSrc+"_TreeUlLi";
	}else if(getDataType=='V'){
		getHiddenIpVal = "hTxt_"+getThisDataSrc+"_ViewUlLi";
	}else{
		getHiddenIpVal = "hTxt_"+getThisDataSrc+"_MqUlLi";
	}
	$(".rightScreen").hide();
	setTimeout(function(){
		if($("#"+getHiddenIpVal).length && $("#"+getHiddenIpVal).val() !="" &&  $("#"+getHiddenIpVal).val() !="undefined"){
			
			$(".duplicateTree").append("<div class='dupHiddn hiddenDiv'>"+$("#"+getHiddenIpVal).val()+"</div>");
			getEqualentRightTree = $(".dupHiddn.hiddenDiv").find("#"+getThisLabel).prop("outerHTML");
			//return false;
			$(".duplicateTreeUl li").remove();
			
			$(".duplicateTreeUl").attr('id',parentIndex);
			$(".duplicateTreeUl").append(getEqualentRightTree);
			
			var data =$('.treeSourceUl > li#tableTreeParent > ul > li#'+getThisLabel+' > ul').html();
			$(".duplicateTreeUl").attr("id",parentIndex);
			$(".duplicateTreeUl > li").append("<ul class='subList'>"+data+"</ul>");
			$(".duplicateTreeUl > li").attr('data-columnxml',getDataColXml);
			$(".dupHiddn.hiddenDiv").remove();
		}else{
			if(getDataType == "M"){
				$("#tabs2 ul.x-tab-strip.x-tab-strip-top>li:eq(1)").trigger("click");
				$('#manualQryId').val(vcqdQueryId);
				$("#manualQueryTable").val(getThisLabel);
				$('#htxtTrigger1').val('Y');
				setTimeout(function(){
					fnQueryManualQueryOp();
				}, 500);
				currentLeftTreeArray = [];
				setTimeout(function(){
					thisParPar.find('ul').children("li").each(function(){
						var currentColName = $(this).attr("data-colaliasname");
						$("li#"+getThisLabel).find("li#"+currentColName).find(".treeSrcChk").prop("checked", true);
					});
					
				}, 5000);
				
			}else{
				$(".duplicateTreeUl li").remove();
				fngetTableList(getThisDataSrc,'');
				$(".duplicateTree").append("<div class='dupHiddn hiddenDiv'>"+$("#"+getHiddenIpVal).val()+"</div>");
				getEqualentRightTree = $(".dupHiddn.hiddenDiv").find("#"+getThisLabel).prop("outerHTML");
				$(".duplicateTreeUl li").remove();
				$(".duplicateTreeUl").attr("id",parentIndex);
				$(".duplicateTreeUl").append(getEqualentRightTree);
				$(".duplicateTreeUl > li").attr('data-columnxml',getDataColXml);
				$(".treeSource, .viewSource").hide()
				$(".duplicateTreeHold").show();
			}
			//hideProgressBar1();
		}
	}, 10);
		fnToggleMetaandManualQuery();
		$(".treeScreen").show();
		$(".metaDataSrc option").remove();
		$(".selDataSourceList>li").each(function(i){ 
			var thisVal = $(this).find(".dbIcon").text();	
			$(".metaDataSrc").append("<option value="+$.trim(thisVal)+">"+$.trim(thisVal)+"</option>");
		});
		$(".selDataTreeList :not(this)").removeClass("curTbl");
		$(".selDataTreeList > li:eq("+parentIndex+")").addClass("curTbl");
		$(".selDataTreeList .tabColumnName").removeClass("actSubTLst");
		$(".propSec").stop().fadeOut("fast");
		$(".propSec.treeProp").stop().fadeIn("fast");
		$(".propSec.treeProp").css({"opacity": "1", "display":"block"});
		$(".treeSource, .viewSource").hide()
		$(".duplicateTreeHold").show();
		$(".duplicateTreeUl>li>label>.collapseUl").text(tableNameForDuplicateTree);
		$(".treeProp .ipHld").val("");
		$(".colProp .ipHld").val("");
		var thisParPar = $(".selDataTreeList > li:eq("+parentIndex+")");
		$("#data-tableid").val(thisParPar.attr("data-tableid"));
		$("#data-tablename").val(thisParPar.attr("data-tablename"));
		$("#data-aliasname").val(thisParPar.attr("data-aliasname"));
		$("#data-basetableflag").val(thisParPar.attr("data-basetableflag"));
		$("#data-queryid").val(thisParPar.attr("data-queryid"));
		$("#data-sorttree").val(thisParPar.attr("data-sorttree"));
		$("#data-vctstatus").val(thisParPar.attr("data-vctstatus"));
		$("#data-columnxml").val(thisParPar.attr("data-columnxml"));

		//$(".propLblHld .SrcChk[value=N]").prop("checked", false);
		$(".treeProp .SrcChk").each(function(){
			if($(this).val()=="Y"){
				$(this).attr("checked", true);
				$(this).prop("checked", true);
			}else{
				$(this).attr("checked", false);
				$(this).prop("checked", false);
			}
		});
		$(".TapplyBtn").hide();
		$(".CloneApplyBtn").show();
	
		/* $(".duplicateTreeHold .duplicateTree .duplicateTreeUl > li > ul > li").each(function(){
			$(this).find(".treeSrcChk").attr("checked", false);
		}); */
		$(".duplicateTreeHold .treeSrcChk").attr("checked", false);
		$(".treeProp .ipHld").each(function(i){
			if($(this).val()=="null" || $(this).val()=="NULL"){
				$(this).val("");
			}
		});
		if(thisParPar.attr("data-datatype")=='M'){
			fnManualQueryIdResult();
		}
		var thisDataSrc = thisParPar.attr("data-datasource");
		$("#rightPropSec").show();
		$("#rightContSec").css({"height":"90%"});
		var metaHgt = $("#clsMetaData").height();
		$("#rightPropSec").height(36);
		$(".VcBodyRight .overlay").fadeOut("500");
		$(".expandIcon").removeClass("hiddenArw");
		$(".collapseIcon").addClass("hiddenArw");
		$("#data-vctstatus").val('0');
		$("#data-vctstatus").trigger("liszt:updated");
		setTimeout(function(){
			var rContHgt = $("#rightContSec").height();
			var treeSrcTop = $(".treeSourceUlHld").position().top;
			var tabs3Top = $("#tabs3").position().top;
			var metaTop1 = $("#clsMetaData").position().top;
			var metaTop2 = $("#clsManualQuery").position().top;
			var tab3HeadHgt = $("#tabs3 .x-tab-panel-header.x-unselectable").height();
			var tabContHeadHgt = $("#clsManualQuery .VcRight1Head").outerHeight();
			var propSecHgt = 42;
			var paddinGMargin = 30;
			if($("#clsMetaData").is(":visible")){
				$("#clsMetaData").height((rContHgt+12)-(treeSrcTop + metaTop1));
				$(".treeSourceUlHld").height((rContHgt+10)-(treeSrcTop + metaTop1 + propSecHgt));
			}
			if($("#clsManualQuery").is(":visible")){
				$("#clsManualQuery").height((rContHgt+propSecHgt)-(tabs3Top + metaTop2 + paddinGMargin - 12));
				$("#clsManualSqlQuery").height((rContHgt+propSecHgt)-(tabContHeadHgt + tabs3Top + metaTop2 + paddinGMargin + 63));
			}
			$(".duplicateTreeHold li").children().find(".treeColChk").prop("checked", false);
			thisParPar.find("ul.subList li").each(function(i){
				var getThisColName = $(this).attr("data-colname");
				$(".duplicateTreeHold li#"+getThisColName).children().find(".treeColChk").prop("checked", true);
			});
			hideProgressBar();
		}, 500);
	return false;
}
function fnExtraRecAdder(obj){
	var trCnt =$('#queryDivConColumnPopValidate tr').length;
	var i=trCnt;
	var intCount = trCnt;
	for (var intidx=0 ; intidx < trCnt ; intidx++){
		if(!fnDoValidate(intidx)){return false;};
	}
	addTreeDataListing(i,'D','','','');
	fnSeltype(i,"D", "T", "-1");
	/*ColFmtType*/
	$('#lstFormatType'+i).val("-1");
    $('#lstFormatType'+i).attr('disabled', false);
	$('#lstFormatType'+i).trigger("liszt:updated");
	/*ColDispayType*/
	$('#lstColDisplayType'+i).val("T");
	$('#lstColDisplayType'+i).attr('disabled', false);
	$('#lstColDisplayType'+i).trigger("liszt:updated");
	$('#txtListColName'+i).removeAttr('disabled');
	
	$('#lstExpressionType'+i+' > option').each(function() {
		if($(this).val()=="DBCOL"){
			$(this).attr('disabled', true ); 
		}else{
			$(this).attr('disabled', false );
		}
	});
	$('#lstExpressionType'+i).trigger("liszt:updated");
	return false;
}
function fnrejectIdentifierLevel(obj){
	if($('#identifyColDiv > div').length> 1){
		$(obj).parent().remove();
		var h=$(".slidingDivQueryIdentifierPop").height()+50;
		$(".slidingDivQueryIdentifierPop").height(h+"px");
		return false;	
	}
}
function fnAddColLevel(id,label){
	if($('#lightcontentQueryIdentifierPop select').length>10){
		$.msgBox({
		    title:"Identifie r Column Level",
		    content:"Upto 10 levels only allowed",
		    type:"error"
		});
		return false;
	}
	var data =$('#identifyCol').html();
	    $('#identifyColDiv').append("<div class='clear mb10' id='identifyCol'>"+data+"</div>");
	
	
	var len=$('#identifyColDiv div').length;
	var d=len-1;
	for(var k=0; k<len; k++){
		if(d==k){
			$('#identifyColDiv div:eq('+k+')').find("#txtIdentifierUsedColumn").val("-1");
			$('#identifyColDiv div:eq('+k+')').find("#txtIdentifierLabelDesc").val("");
			
			$('#identifyColDiv > div:eq('+d+')').find('#identifyImg').attr('src','images/add_btn_icon.png');
			$('#identifyColDiv > div:eq('+d+')').find('#identifyImg').attr('onclick',"fnAddColLevel('txtIdentifierUsedColumn','Identifier Column')");
		}else{
			$('#identifyColDiv > div:eq('+k+')').find('#identifyImg').attr('src','images/reject.png');
			$('#identifyColDiv > div:eq('+k+')').find('#identifyImg').attr('onclick','fnrejectIdentifierLevel(this);');
		}
		$('#identifyColDiv div:eq('+k+')').find("#txtIdentifierUsedColumn").trigger("liszt:updated");
	}
	return false;
}
function fnSaveIdentifierDetails(){
	var queryId=$('#txtIdentifierqueryid').val();
	if(!stringHasValue(queryId)){
		$.msgBox({
			title:"Query ID",
		    content:"Please select value for Query ID",
		    type:"error",
		    afterClose: function() { 
		    document.getElementById('txtIdentifierqueryid').focus(); }
		});
		return false;			
	}
	var index =$('#identifierColIndex').val();
	var identifierJoinType = $("#identifierJoinType").val();
	if(identifierJoinType=="-1"){
		var title="Join Type";
		var content="Please select a value for Join Type";
		showAlert(title, content, 'error', 'identifierJoinType');
		return false;
	}
	var identifierCnd = $("#identifierJoinStr").val();
	if(!stringHasValue(identifierCnd)){
		var title="Condition";
		var content="Please enter a value for Condition";
		showAlert(title, content, 'error', 'identifierJoinStr');
		return false;
	}
	var identifierFilterStr = $("#identifierFilterStr").val();
	if(!stringHasValue(identifierFilterStr)){
		/*var title="Filter";
		var content="Please enter a value for Filter";
		showAlert(title, content, 'error', 'identifierFilterStr');
		return false;*/
		identifierFilterStr="";
	}
	var idx = $('#identifierColIndex').val();
	var len=$('#identifyColDiv div').length;
	for(var k=0; k<len; k++){
		var h=k+1;
		var identifierCol = $('#identifyColDiv div:eq('+k+')').find("#txtIdentifierUsedColumn").val();
		if(identifierCol=="-1"){
			$.msgBox({
			    title:"Column",
			    content:"Please select a value for Column",
			    type:"error",
			    afterClose: function() {$('#identifyColDiv div:eq('+k+')').find("#txtIdentifierUsedColumn").focus();}
			});
			return false;
		}
		var identifierlabel = $('#identifyColDiv div:eq('+k+')').find("#txtIdentifierLabelDesc").val();
		if(!stringHasValue(identifierlabel)){
			$.msgBox({
			    title:"Column",
			    content:"Please enter a value for Column Label",
			    type:"error",
			    afterClose: function() {$('#identifyColDiv div:eq('+k+')').find("#txtIdentifierLabelDesc").focus();}
			});
			return false;
		}
		$('#i_flagTxt'+idx).attr('data-colidencol'+h,identifierCol);
		$('#i_flagTxt'+idx).attr('data-colidencolsort'+h,h);
		$('#i_flagTxt'+idx).attr('data-colidencollabel'+h,identifierlabel);
	}
	$('#i_flagTxt'+idx).attr('data-idenQueryId',queryId);
	$('#i_flagTxt'+idx).attr('data-idenJoinType',identifierJoinType);
	$('#i_flagTxt'+idx).attr('data-idenCond',identifierCnd);
	$('#i_flagTxt'+idx).attr('data-idenFilter',identifierFilterStr);
	$('#i_flagTxt'+idx).attr('data-idenCnt',len);
	lightcloseQueryIdentifierPop(idx);
	return false;
}
function fnDeleteIdentifierDetails(){
	var idx = $('#identifierColIndex').val();
	$('#i_flagTxt'+idx).attr('data-idenQueryId','');
	$('#i_flagTxt'+idx).attr('data-idenJoinType','');
	$('#i_flagTxt'+idx).attr('data-idenCond','');
	$('#i_flagTxt'+idx).attr('data-idenFilter','');
	$('#i_flagblue'+idx).attr('src','images/flag-grey.png');
	$('#i_flagblue'+idx).removeAttr('onclick');
	$('#i_flagblue'+idx).attr('id','i_flaggrey'+idx);
	for(var k=0;k<10;k++){
		var h=k+1;
		$('#i_flagTxt'+idx).removeAttr('data-colidencol'+h);
		$('#i_flagTxt'+idx).removeAttr('data-colidencolsort'+h);
		$('#i_flagTxt'+idx).removeAttr('data-colidencollabel'+h);
	}
	$('#i_flagTxt'+idx).attr('data-idenCnt','');
	$('#m_typeSelect'+idx+'').attr("checked",false);
	$('#d_typeSelect'+idx+'').attr("checked",true);
	$('#i_typeSelect'+idx+'').attr("checked",false);
	fnSeltype(idx,"D", "T", "-1");
	lightcloseQueryIdentifierPop(idx);
	return false;
}