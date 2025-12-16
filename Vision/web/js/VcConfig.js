function fnQueryResultVcConfigMain(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontentVcCatalog').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	var catalogId = document.getElementById('txtCatalogId').value;
	var vcStatus = document.getElementById('lstVcStatus').value;
	var queryString = "";
	var datasourceUlLi = "";
	var mainTreeUlLi = "";
	var mainRelUlLi = "";
	var mainFolderUlLi = "";
	var saltToken = $("#txtCsrfPreventionSalt").val();
	queryString = "catalogId="+catalogId;
	queryString = queryString+"&vcStatus="+vcStatus;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(ajx_req1){
		ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryVcCatalog.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			showProgressBar1();
		},complete: function (){
			hideProgressBar1();
			if("Y" == document.getElementById('htxtPopUpCloseFlag').value){
				document.getElementById('htxtPopUpCloseFlag').value = 'N';
				document.getElementById('lightcontentVcCatalog').style.display='none';
				document.getElementById('fadecontentVcCatalog').style.display='none';
			}else{
				$("#show_hide" ).trigger( "click" );
			}
			$(".selDataSourceList>li").remove();
			if(stringHasValue(datasourceUlLi)){
				$(".selDataSourceList").append(datasourceUlLi);
				$(".selDataSourceList>li:eq(0) .dbIcon").trigger("click");
				$(".plusIcon:eq(1)").trigger("click");
				$("#selData").hide();
			}
			$(".selDataTreeList li").remove();
			if(stringHasValue(mainTreeUlLi)){
				$(".selDataTreeList").append(mainTreeUlLi);
				$(".treeList").prev(".placeholderText").hide();
			}
			
			if(stringHasValue(mainRelUlLi)){
				$(".fromToTblLblHld").append(mainRelUlLi);
			}
			if(stringHasValue(mainFolderUlLi)){
				$(".folderHld").append(mainFolderUlLi);
				$(".folderList1 .placeholderText").hide();
				$(".folderHld").show();
			}
			
			$(".treeList, .selDataTreeListHld").show();
			$("#rightContSec").css("height", "100%");
			
			setVcConfigurationProfile(dynamicRowsSize, actionType, pAdd, pModify, pDelete, pInquiry, pVerification,actionSeverity,vcStatus);
			if((vcStatus==1 || vcStatus==2) && (actionType == 'Clear' || actionType == 'QueryResults')){
				$('#lTreePublishBtn').show();
			}else{
				$('#lTreePublishBtn').hide();
			}
			if (actionType == 'Clear') {
				document.getElementById('imgAdd').style.display = 'inline-block';
				document.getElementById('imgQuery').style.display = 'inline-block';
	
				document.getElementById('imgDel').style.display = 'none';
				document.getElementById('imgMod').style.display = 'none';
			  }else{
				document.getElementById('imgDel').style.display = 'inline-block';
				document.getElementById('imgMod').style.display = 'inline-block';
	
				document.getElementById('imgAdd').style.display = 'none';
				document.getElementById('imgQuery').style.display = 'none';
			 }
			
			var leftBody =$('.VcBodyLeft').outerHeight();
			var accCnt =$('.VcBodyLeft > #accordion > div').length;
			var accHeader =$('.VcBodyLeft > #accordion > h3').height();
			var actual = leftBody - (accHeader*accCnt)+"px";
			$('.VcBodyLeft #accordion > div').height(actual);
		},success: function(output) {
			if(output!="" && output!="0"){
				var el = document.createElement( 'div' );
 	            el.innerHTML = output;
 	           	actionType = $(el).find('#htxtActionType').val();
 	           	var VcHeaderDivHtml = $(el).find('#VcHeader').html();
				$('#VcHeader').html(VcHeaderDivHtml);
 	            var severityCheck = $(el).find('#txtSeverityCheck').val();
				var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
 	           	var catalogId = $(el).find('#txtCatalogId').val();
				var catalogDesc = $(el).find('#txtCatalogDesc').val();
				var baseTableJoinFlag = $(el).find('#htxtBaseTableJoinFlag').val();
				var joinType = $(el).find('#htxtJoinType').val();
				datasourceUlLi = $(el).find('#htxtDatasourceUlLi').val();
				var datasourceUlLiCount = $(el).find('#htxtDatasourceUlLiCount').val();
				mainTreeUlLi = $(el).find('#htxtMainTreeUlLi').val();
				mainRelUlLi = $(el).find('#htxtMainRelUlLi').val();
				mainFolderUlLi = $(el).find('#htxtMainFolderUlLi').val();
				if(severityCheck=="S"){
					document.getElementById("txtCatalogId").value=catalogId;
					document.getElementById("txtCatalogDesc").value=catalogDesc;
					if(baseTableJoinFlag == "Y" || baseTableJoinFlag == "y")
						document.getElementById("chkBaseTableJoinFlag").checked=true;
					else
						document.getElementById("chkBaseTableJoinFlag").checked=false;
					if(joinType=="1")
						$('input[type="radio"][name="joinType"][id="txtAnsiJoinType"]').prop('checked', true);
					else
						$('input[type="radio"][name="joinType"][id="txtStdJoinType"]').prop('checked', true);
					document.getElementById("htxtDatasourceUlLi").value=datasourceUlLi;
					document.getElementById("htxtDatasourceUlLiCount").value=datasourceUlLiCount;
					document.getElementById("htxtMainTreeUlLi").value=mainTreeUlLi;
					document.getElementById("htxtMainRelUlLi").value=mainRelUlLi;
					document.getElementById("htxtMainFolderUlLi").value=mainFolderUlLi;
					disableKeyFields(true);
				}else{
					$.msgBox({
						title:msgVcConfig,
						content:SeverityDescCheck,
						type:"error"
					});
				}
			}else{
				$.msgBox({
					title:msgVcConfig,
					content:msgNoRecords,
					type:"error"
				});
			}
		}
	});
}
function fnAdd(){
	fnVcCatalogOpts('Add');	
/*	if($('#lstVcStatus').val()=="-1"){
		fnVcCatalogOpts('Add');	
	}else{
		fnVcCatalogOpts('Modify');
	}*/
}
function fnModify(){
	fnVcCatalogOpts('Modify');
}
function fnDelete(){
	fnVcCatalogOpts('Delete');
}
function fnQuery(){
	fnVcCatalogQuery();
}
var ajx_req1;
function fnVcCatalogOpts(operation){
	if(fnValidateVcCatalog()){
		
		disableKeyFields(false);
		var catalogId = document.getElementById('txtCatalogId').value;
		var catalogDesc = document.getElementById('txtCatalogDesc').value;
		var baseTableJoinFlag = "N";
		if(document.getElementById("chkBaseTableJoinFlag").checked)
			baseTableJoinFlag = "Y";
		var joinType = document.querySelector('input[name="joinType"]:checked').value;
		var vcStatus = document.getElementById('lstVcStatus').value;
		
		var action = "";
		var strMsgContent = "";
		
		if(operation == "Add"){
			action = "addVcCatalog.html";
			strMsgContent = msgVcConfig+" - "+msgAdd;
		}else if(operation == "Modify"){
			action = "modifyVcCatalog.html";
			strMsgContent = msgVcConfig+" - "+msgMod;
		}else{
			action = "deleteVcCatalog.html";
			strMsgContent = msgVcConfig+" - "+msgDel;
			vcStatus = document.getElementById('htxtVcStatus').value;
		}
		
		var queryString = "";
		var saltToken = $("#txtCsrfPreventionSalt").val();
		queryString = "catalogId="+catalogId;
		queryString = queryString+"&catalogDesc="+catalogDesc;
		queryString = queryString+"&baseTableJoinFlag="+baseTableJoinFlag;
		queryString = queryString+"&joinType="+joinType;
		queryString = queryString+"&vcStatus="+vcStatus;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		
		if(ajx_req1){
			ajx_req1.abort();
		}
		var datasaveallflag=false;
		
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			data: queryString,
			beforeSend: function (){
				showProgressBar();
			},complete: function (){
				 if (actionType == 'Clear') {
					 if($('#lstVcStatus').val()!="-1"){
						 document.getElementById('imgDel').style.display = 'inline-block';
						 document.getElementById('imgMod').style.display = 'inline-block';
				
						 document.getElementById('imgAdd').style.display = 'none';
						 document.getElementById('imgQuery').style.display = 'none';
					 }else{
						document.getElementById('imgAdd').style.display = 'inline-block';
						document.getElementById('imgQuery').style.display = 'inline-block';
			
						document.getElementById('imgDel').style.display = 'none';
						document.getElementById('imgMod').style.display = 'none';
					 }
				  }else{
					document.getElementById('imgDel').style.display = 'inline-block';
					document.getElementById('imgMod').style.display = 'inline-block';
		
					document.getElementById('imgAdd').style.display = 'none';
					document.getElementById('imgQuery').style.display = 'none';
				 }
				 if(baseTableJoinFlag=="Y"){
					 $('#chkBaseTableJoinFlag').prop("checked",true);
				 }else{
					 $('#chkBaseTableJoinFlag').prop("checked",false); 
				 }
				 if(datasaveallflag==true && action != "deleteVcCatalog.html"){
					 if($('.selDataSourceList > li').length>0 && $('.selDataTreeList > li').length>0){
						 fnSaveAll();
					 }
				 }
				hideProgressBar();
			},success: function(output) {
				if(output!="" && output!="0"){
					var el = document.createElement( 'div' );
	 	            el.innerHTML = output;
					var severityCheck = $(el).find('#txtSeverityCheck').val();
					var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
					
					if(severityCheck=="S"){
						var VcHeaderDivHtml = $(el).find('#VcHeader').html();
						$('#VcHeader').html(VcHeaderDivHtml);
						disableKeyFields(true);
						datasaveallflag =true;
						if(($('.selDataSourceList > li').length=="0" && $('.selDataTreeList > li').length=="0") ||  (action == "deleteVcCatalog.html")){
							$.msgBox({
								title:msgVcConfig,
								content:strMsgContent+ " "+msgSuccessCode,
								type:"success"
							});
						}
					}else{
						$.msgBox({
							title:msgVcConfig,
							content:strMsgContent+msgErrorCode+"<br/> '"+SeverityDescCheck+"'",
							type:"error"
						});
					}
				}else{
					$.msgBox({
						title:msgVcConfig,
						content:strMsgContent+msgErrorCode,
						type:"error"
					});
				}
			}
		});
	}
}
function fnValidateVcCatalog(){
	if(!stringHasValue(document.getElementById('txtCatalogId').value)){
		$.msgBox({
		    title:catalogId,
		    content:msgCatalogId,
		    type:"error",
		    afterClose: function() {document.getElementById('txtCatalogId').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCatalogDesc').value)){
		$.msgBox({
		    title:catalogDescription,
		    content:msgCatalogDesc,
		    type:"error",
		    afterClose: function() {document.getElementById('txtCatalogDesc').focus();}
		});
		return false;
	}
	
	return true;
}

function fnVcCatalogQuery(){
	var catalogId = document.getElementById('txtCatalogId').value;
	var catalogDesc = document.getElementById('txtCatalogDesc').value;
	var baseTableJoinFlag = "N";
	if(document.getElementById("chkBaseTableJoinFlag").checked)
		baseTableJoinFlag = "Y";
	var joinType = document.querySelector('input[name="joinType"]:checked').value;
	var vcStatus = document.getElementById('lstVcStatus').value;
	
	
	var c=$('#lightcontentVcCatalog').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontentVcCatalog').removeAttr('style');
        $('#lightcontentVcCatalog').css('display','block');
        $('#lightcontentVcCatalog').css('cursor','move');
        $('#lightcontentVcCatalog').css('z-index','1002');
        var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
    }
    
	var queryString = "";
	var saltToken = $("#txtCsrfPreventionSalt").val();
	queryString = "catalogId="+catalogId;
	queryString = queryString+"&catalogDesc="+catalogDesc;
	queryString = queryString+"&baseTableJoinFlag="+baseTableJoinFlag;
	queryString = queryString+"&joinType="+joinType;
	queryString = queryString+"&vcStatus="+vcStatus;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;

	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopUpVcCatalog.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			document.getElementById('lightcontentVcCatalog').style.display='none';
			document.getElementById('fadecontentVcCatalog').style.display='none';	
			showProgressBar1();
		}, 
		complete: function (){
			document.getElementById('lightcontentVcCatalog').style.display='block';
			document.getElementById('fadecontentVcCatalog').style.display='block';
			$('#lightcontentVcCatalog').removeAttr('style');
	        $('#lightcontentVcCatalog').css('display','block');
	        $('#lightcontentVcCatalog').css('cursor','move');
	        $('#lightcontentVcCatalog').css('z-index','1002');
	        var w=$('#center').parent().width();
			var aw=(w-586)/2;
			$('.white_overlaycontent').css('left',aw);
			$('.white_overlaycontent').css('right',aw);
			 if (actionType == 'Clear') {
				document.getElementById('imgAdd').style.display = 'inline-block';
				document.getElementById('imgQuery').style.display = 'inline-block';
	
				document.getElementById('imgDel').style.display = 'none';
				document.getElementById('imgMod').style.display = 'none';
			  }else{
				document.getElementById('imgDel').style.display = 'inline-block';
				document.getElementById('imgMod').style.display = 'inline-block';
	
				document.getElementById('imgAdd').style.display = 'none';
				document.getElementById('imgQuery').style.display = 'none';
			 }
			hideProgressBar1();
		},
		success: function(output) {
			if(output!="" && output!="0"){
				sessionStorage.setItem("popup",output);
				/****************** Query popup minimize issue fixed (02-Feb-2019)**********************/
				if($("#show_hide").hasClass("expanded")){
					$("#show_hide").removeClass("expanded");
					$("#show_hide" ).trigger( "click" );
				}
				/****************** Query popup minimize issue fixed (02-Feb-2019)**********************/
				$('#lightcontentVcCatalog').html(output);
			}else{
			/****************** Query popup minimize issue fixed (02-Feb-2019)**********************/
				if($("#show_hide").hasClass("expanded")){
					$("#show_hide").removeClass("expanded");
					$("#show_hide" ).trigger( "click" );
				}
				/****************** Query popup minimize issue fixed (02-Feb-2019)**********************/
				$('#lightcontentVcCatalog').html('<p style="padding:5px;color:red;">'+msgNoRecords+'</p>');
			}
		}
	});
}

function fnClearVisionCatalog(){
	fnSubmitForm("clearVcCatalog.html","frmVcConfigMain");
}

function lightCloseForVcConfigMainPopup(){
	document.getElementById('lightcontentVcCatalog').style.display='none';
	document.getElementById('fadecontentVcCatalog').style.display='none';
	sessionStorage.setItem("popup",'');
}

function lightCloseForVcDbScriptPopup(){
	document.getElementById('lightcontentDbScript').style.display='none';
	document.getElementById('fadecontentDbScript').style.display='none';
	sessionStorage.setItem("popup",'');
	if ($('body > #commonOverlay')) {
		$('body > #commonOverlay').remove();
	}
}
function lightCloseForVcManualQueryPopup(){
	document.getElementById('lightcontentManualQuery').style.display='none';
	document.getElementById('fadecontentManualQuery').style.display='none';
	sessionStorage.setItem("popup",'');
	$('body > #commonOverlay').remove();
}

function disableKeyFields(disableValue){
	document.frmVcConfigMain.txtCatalogId.disabled = disableValue;
}
var arrData=[];
function update_list() {
	var datasourceUlLiMetaData = $('#htxtDatasourceUlLiMetaData').val();
	// clear the existing list
	$('.dataSourceUl li').remove();
	
	$(".dataSourceUl").append(datasourceUlLiMetaData);
	 $('.selDataSourceList>li').each(function() {
		dsId = $(this).attr("id");
		$(".dataSourceUl>li."+dsId).find(".dataSrcChk").attr("checked", true);
	}); 
}

function fnDisplayDatasourceDrag(){
	var w=$('#center').parent().width();
	var aw=(w-515)/2;
	$('.white_overlaycontentDbScript').css('width','515px');
	$('.white_overlaycontentDbScript').css('left',aw);
	$('.white_overlaycontentDbScript').css('right',aw);
	$('.white_overlaycontentDbScript').css('top','');
	$('.white_overlaycontentDbScript').removeClass("top");
	if ($('body > #commonOverlay')) {
		$('body > #commonOverlay').remove();
	}
	$('body').append('<div id="commonOverlay" style="z-index:21 !important;"></div>');
	
}
function fnDisplayDatasource(macroVar){
	if(ajx_req1){
		ajx_req1.abort();
	}
	var saltToken = $("#txtCsrfPreventionSalt").val();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dbConnectivityPopUp.html?macroVar='+macroVar+'&csrfPreventionSalt='+saltToken,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		async: true,
		beforeSend: function (){
			document.getElementById('lightcontentDbScript').style.display='none';
			document.getElementById('fadecontentDbScript').style.display='none';
			showProgressBar1();
		},complete: function (){
			hideProgressBar1();
			document.getElementById('lightcontentDbScript').style.display='block';
			document.getElementById('fadecontentDbScript').style.display='block';
			$('#vcDbConnectivityPop .wowwindow-title').html(macroVar+" Config Details");
			$('.dbTableScript').css('max-height',($('#rightContSec').height()-$('.slidingDivDbScript>div:last-child').height()));
			fnDisplayDatasourceDrag();
		},success: function(output) {
			if(output!="" && output!="0"){
			 	$('#lightcontentDbScript').html(output);
			}else{
				$('#lightcontentDbScript').html('<p style="padding:5px;color:red;">'+msgNoRecords+'</p>');
			}
		}
	});
}
function searchDataSrc(){
		// Prevent the original click for not reloading the whole page
		event.preventDefault();
		// Get value from search input
		var searchInputValue = $('#searchSource').val();
		// Search the list and if it matches display it, else hide it
		$('.dataSourceUl li').hide().find('label(' + searchInputValue + ')').parents('.dataSourceUl li').show();
}
function showContLoader(){
	$(".rightScreen").append("<div class='loaderHld'><div class='ajxLoading'></div><div class='loader'></div></div>");
}
function showPropLoader(){
	$("#rightPropSec .propSec").append("<div class='loaderHld'><div class='ajxLoading'></div><div class='loader'></div></div>");
}
function hideContLoader(){
	$(".rightScreen .loaderHld").remove();
}
function hidePropLoader(){
	$("#rightPropSec .loaderHld").remove();
}

function fnDisplayHashListDrag(){
	var w=$('#center').parent().width();
	var aw=(w-586)/2;
	$('.white_overlaycontentHashScript').css('left',aw);
	$('.white_overlaycontentHashScript').css('right',aw);
	$('.white_overlaycontentHashScript').css('top','');
	$('.white_overlaycontentHashScript').removeClass("top");
}
function isValidErroCode(e,vfield){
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
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890_-").indexOf(keychar) > -1))
		return true;
	else
		return false;
} 
function showProgressBar1(){
	$('#rightContSec').append('<div class="rcontOverlay"></div><div class="gifLoader"><img class="ajax-loader1" src="images/ajax-loader.gif"/></div>');
}

function hideProgressBar1(){
	$(".gifLoader").remove();
	$(".rcontOverlay").remove();
}
function dataSourceOnChange(type){
	if(type=="change"){
		var thisDataSrc = $(".metaDataSrc option:selected").val();
		$('.metaDataSrc').trigger("liszt:updated");
		var index=$(".metaDataSrc").prop('selectedIndex');
	}else{
		var thisDataSrc = activeDB;
		var index=getActDbIndex;	
	}
	getActDbIndex=index;
	activeDB=thisDataSrc;
	if($("form#frmVcConfigMain #hTxt_"+thisDataSrc+"_TreeUlLi").length<=0 
			|| !stringHasValue($("form#frmVcConfigMain #hTxt_"+thisDataSrc+"_TreeUlLi").val())
			|| $("form#frmVcConfigMain #hTxt_"+thisDataSrc+"_ViewUlLi").length<=0 
			|| !stringHasValue($("form#frmVcConfigMain #hTxt_"+thisDataSrc+"_ViewUlLi").val())){
		fngetTableList(thisDataSrc,type);
		
	}else if($("form#frmVcConfigMain #hTxt_"+thisDataSrc+"_TreeUlLi").length>0 
			&& stringHasValue($("form#frmVcConfigMain #hTxt_"+thisDataSrc+"_TreeUlLi").val())
			&& $("form#frmVcConfigMain #hTxt_"+thisDataSrc+"_ViewUlLi").length>0 
			&& stringHasValue($("form#frmVcConfigMain #hTxt_"+thisDataSrc+"_ViewUlLi").val())){
			
			showProgressBar1();
			setTimeout(function () { 
				$(".rightScreen.treeScreen").show();
				$(".treeSourceUl>li").remove();
				  $(".viewSourceUl>li").remove();
				 getList(value.node, treeUl, document.getElementById("hTxt_"+thisDataSrc+"_TreeUlLi").value);
				 getListView(valueView.node, viewUl, document.getElementById("hTxt_"+thisDataSrc+"_ViewUlLi").value);
				 $(".treeScreen, .selDataTreeListHld, .treeList").show();
				 if(index != ""){
					$(".metaDataSrc option").eq(index).attr("selected", true);
				 }
				 afterLoad(index);
				 hideProgressBar1();
			}, 200);  
	}
	$("#rightPropSec").hide();
	$("#rightContSec").css({"height":"100%"});
	/*20-8-2018 changes starts*/
	setTimeout(function(){
	var hgt1 = $("#rightContSec").height();
		if(stringHasValue($(".VcRight1Body:visible").position())){
			var topPos = $(".VcRight1Body:visible").position().top; 
			$("#clsMetaData").height((hgt1+10)-(topPos+28));
			$("#clsManualQuery").height((hgt1+10)-(topPos+18));
			var hgt2 = $(".tabcontent:visible").height();
			$(".VcRight1Body:visible").height((hgt2+10)-(topPos+38));
		}
		if($(".metaDataSrc").val()=="undefined" && $(".metaDataSrc option").length<=1){
			$(".metaDataSrc option:selected").text("");
			$(".metaDataSrc option:selected").val("");
		}
	}, 1000);
	/*20-8-2018 changes ends*/
	setTimeout(function(){
		var hgt1 = $("#rightContSec").height();
		if(stringHasValue($(".VcRight1Body:visible").position())){
			var topPos = $(".VcRight1Body:visible").position().top; 
			$("#clsMetaData").height((hgt1+10)-(topPos+28));
			$("#clsManualQuery").height((hgt1+10)-(topPos+18));
			var hgt2 = $(".tabcontent:visible").height();
			$(".VcRight1Body:visible").height((hgt2+10)-(topPos+38));
		}
		if($(".metaDataSrc").val()=="undefined" && $(".metaDataSrc option").length<=1){
			$(".metaDataSrc option:selected").text("");
			$(".metaDataSrc option:selected").val("");
		}
	}, 1000);
	
}

function fnManualQueryOp(operation){
	var action = "";
	if(operation == "Add"){
		action = "addManualQuery.html";
	}else if(operation == "Modify"){
		action = "modManualQuery.html";
	}else if(operation == "Delete"){
		action = "deleteManualQuery.html";
	}else if(operation == "Clear"){
		$('#manualQryId').attr('disabled',false);
		$('#manualQryId').val('');
		$('#manualQueryTable').val('');
		$('#lookUp').text('');
		$('#manualQueryStatus').val('0');
		$('#manualQueryType').val('-1');
		$('.sql, .stg1, .stg2, stg3, .pstExe').val('');
		$(".queryTree, .sqlQuerySec .seperator").hide();
		$(".queryValidate").css({"width":"100%"});
		$("#queryTree").remove();
		$('.dbtab').html('');
		return false;
	}
	document.frmVcConfigMain.manualQryId.disabled = false;
	var manualQueryId = $("#manualQryId").val().trim();
	var tableName = $("#manualQueryTable").val().trim();
//	document.frmVcConfigMain.manualQryId.disabled = true;
	var lookupValue = $("#lookUp").text();
	var manualQryStatus = $("#manualQueryStatus option:selected").val();
	var manualQueryType = $("#manualQueryType option:selected").val();
	var dbTabConnectivity=$('.dbtab').html();
	getManualQueryString();
	if(operation == "Add" || operation == "Modify" || operation == "Delete"){
		if(manualQueryId == ""){
			$.msgBox({
			    title:"Query id",
			    content:"Please enter value for query id",
			    type:"error",
			    afterClose: function() {document.getElementById('manualQryId').focus();}
			});
			return false;
		}
		if(tableName == ""){
			$.msgBox({
			    title:"Table Name",
			    content:"Please enter value for table name",
			    type:"error",
			    afterClose: function() {document.getElementById('manualQueryTable').focus();}
			});
			return false;
		}		
		/*if(lookupValue == "-1"){
			$.msgBox({
			    title:"Data loading methods",
			    content:"Please select value for data loading methods",
			    type:"error",
			    afterClose: function() {document.getElementById('lookUp').focus();}
			});
			return false;
		}*/
	}
	var queryString = "sqlQuery="+sql;
	var saltToken = $("#txtCsrfPreventionSalt").val();
	queryString = queryString+"&stgQuery1="+stg1;
	queryString = queryString+"&stgQuery2="+stg2;
	queryString = queryString+"&stgQuery3="+stg3;
	queryString = queryString+"&postQuery="+pstExe;
	queryString = queryString+"&tableName="+tableName;
	queryString = queryString+"&queryId="+manualQueryId;
	queryString = queryString+"&lookupDataLoading="+lookupValue;
	queryString = queryString+"&vcqStatus="+manualQryStatus;
	queryString = queryString+"&databaseType=MACROVAR";
	queryString = queryString+"&databaseConnectivityDetails="+activeDB;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	queryString=queryString+'&queryType='+manualQueryType;
	queryString=queryString+'&dbConnectivity='+dbTabConnectivity;
	
	if(ajx_req1){
		ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		async: true,
		beforeSend: function (){
			showProgressBar1();
		},complete: function (){
			hideProgressBar1();
		},success: function(output) {
			if(output!="" && output!="0"){
				var el = document.createElement('div');
 	            el.innerHTML = output;
				var severityCheck = $(el).find('#txtSeverityCheck').val();
				var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
				var localActionType = $(el).find('#htxtActionType').val();
				if(severityCheck=="S"){
					document.frmVcConfigMain.manualQryId.disabled = true;
					$.msgBox({
						title:msgManualQuery,
						content:SeverityDescCheck,
						type:"success"
					});
				}else{
					$.msgBox({
						title:msgManualQuery,
						content:SeverityDescCheck,
						type:"error"
					});
				}
			}else{
				$.msgBox({
					title:msgManualQuery,
					content:msgErrorCode,
					type:"error"
				});
			}
		}
	});	
}

function fnDisplayManualQueryDrag(){
	var w=$('#center').parent().width();
	var aw=(w-586)/2;
	$('.white_overlaycontentManualQuery').css('left',aw);
	$('.white_overlaycontentManualQuery').css('right',aw);
	$('.white_overlaycontentManualQuery').css('top','');
	$('.white_overlaycontentManualQuery').removeClass("top");
}

function fnQueryManualQueryOp(){
	document.frmVcConfigMain.manualQryId.disabled = false;
	var manualQueryId = $("#manualQryId").val().trim();
	var lookupValue = $("#lookUp option:selected").val();
	var manualQryStatus = $("#manualQueryStatus option:selected").val();
	getManualQueryString();
	
	var c=$('#lightcontentManualQuery').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
    	$(".slidingDivManualQuery").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontentManualQuery').toggleClass("expand1");
        }else{
        	$('.white_overlaycontentManualQuery').toggleClass("expand");
        }
        $('#lightcontentManualQuery').removeAttr('style');
        $('#lightcontentManualQuery').css('display','block');
        $('#lightcontentManualQuery').css('cursor','move');
        $('#lightcontentManualQuery').css('z-index','1002');
        var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontentManualQuery').css('left',aw);
	 	 $('.white_overlaycontentManualQuery').css('right',aw);
    }
    var queryType=document.getElementById('manualQueryType').value;
    if(stringHasValue(queryType) && queryType=="-1"){
    	queryType="";
    }
    var queryString = "sqlQuery="+sql;
    var saltToken = $("#txtCsrfPreventionSalt").val();
	queryString = queryString+"&stgQuery1="+stg1;
	queryString = queryString+"&stgQuery2="+stg2;
	queryString = queryString+"&stgQuery3="+stg3;
	queryString = queryString+"&postQuery="+pstExe;
	queryString = queryString+"&tableName="+tableName;
	queryString = queryString+"&queryType="+queryType;
	queryString = queryString+"&queryId="+manualQueryId;
	queryString = queryString+"&lookupDataLoading="+lookupValue;
	queryString = queryString+"&vcqStatus="+manualQryStatus;
	queryString = queryString+"&databaseType=MACROVAR";
	queryString = queryString+"&databaseConnectivityDetails="+activeDB;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupManualQuery.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			document.getElementById('lightcontentManualQuery').style.display='none';
			document.getElementById('fadecontentManualQuery').style.display='none';	
			showProgressBar1();
		}, 
		complete: function (){
			if ($('body > #commonOverlay').length == "0") {
				$('body').append('<div id="commonOverlay" style="z-index:52 !important;"></div>');
			}
			document.getElementById('lightcontentManualQuery').style.display='block';
			document.getElementById('fadecontentManualQuery').style.display='block';
			$('#lightcontentManualQuery').removeAttr('style');
	        $('#lightcontentManualQuery').css('display','block');
	        $('#lightcontentManualQuery').css('cursor','move');
	        $('#lightcontentManualQuery').css('z-index','1002');
	        fnDisplayManualQueryDrag();
			hideProgressBar1();
			if($('#htxtTrigger1').val()=="Y"){
				$(".sqlValidate").trigger("click");
				$('#htxtTrigger1').val('N');
				$('#htxtTrigger2').val('Y');
			}
		},
		success: function(output) {
			if(output!="" && output!="0"){
				$('#lightcontentManualQuery').html(output);
				document.frmVcConfigMain.manualQryId.disabled = true;
			}else{
				$('#lightcontentManualQuery').html('<p style="padding:5px;color:red;">'+msgNoRecords+'</p>');
			}
		}
	});
}
function fnQueryResultVcQueries(){
	var manualQueryId = $("#manualQryId").val().trim();
	var queryString = "queryId="+manualQueryId;
	var saltToken = $("#txtCsrfPreventionSalt").val();
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(ajx_req1){
		ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryResultsManualQuery.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			showProgressBar1();
		},complete: function (){
			lightCloseForVcManualQueryPopup();
			hideProgressBar1();
		},success: function(output) {
			if(output!="" && output!="0"){
				var el = document.createElement( 'div' );
 	            el.innerHTML = output;
 	            var severityCheck = $(el).find('#txtSeverityCheck').val();
				var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
				var queryType = $(el).find('#manualQueryType option:selected').val();
				var sqlQuery = $(el).find('.sql').val();
				var stg1Query = $(el).find('.stg1').val();
				var stg2Query = $(el).find('.stg2').val();
				var stg3Query = $(el).find('.stg3').val();
				var postQuery = $(el).find('.postExeQ').val();
				var dbConnectivityDetail = $(el).find('#dbTabDiv').html();	
				var lookUp = $(el).find('#lookUp').text();
				var manualQueryStatus = $(el).find("#manualQueryStatus option:selected").val();
				if(severityCheck=="S"){
					$(".sql").val(sqlQuery);
					$(".stg1").val(stg1Query);
					$(".stg2").val(stg2Query);
					$(".stg3").val(stg3Query);
					$(".pstExe").val(postQuery);
					$("#lookUp").text(lookUp);
					$("#manualQueryStatus").val(manualQueryStatus);
					$("#manualQueryType").val(queryType);
					$('#dbTabDiv').html(dbConnectivityDetail);
					document.frmVcConfigMain.manualQryId.disabled = true;
				}else{
					$.msgBox({
						title:msgManualQuery,
						content:SeverityDescCheck,
						type:"error"
					});
				}
			}else{
				$.msgBox({
					title:msgManualQuery,
					content:msgNoRecords,
					type:"error"
				});
			}
		}
	});
}
function fnManualQueryIdResult(){
		var saltToken = $("#txtCsrfPreventionSalt").val();
		var queryString = "queryId="+$('li[data-datatype="M"]').attr("data-queryid");
		queryString=queryString+'csrfPreventionSalt='+saltToken;
		if(ajx_req1){
			ajx_req1.abort();
		}
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryResultsManualQuery.html',
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			data: queryString,
			beforeSend: function (){
				showProgressBar1();
			},complete: function (){
				hideProgressBar1();
				/* lightCloseForVcManualQueryPopup(); */
			},success: function(output) {
				if(output!="" && output!="0"){
					var el = document.createElement( 'div' );
	 	            el.innerHTML = output;
	 	            var severityCheck = $(el).find('#txtSeverityCheck').val();
					var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
					var queryType = $(el).find('#manualQueryType option:selected').val();
					var sqlQuery = $(el).find('.sql').val();
					var stg1Query = $(el).find('.stg1').val();
					var stg2Query = $(el).find('.stg2').val();
					var stg3Query = $(el).find('.stg3').val();
					var postQuery = $(el).find('.postExeQ').val();
					var dbConnectivityDetail = $(el).find('#dbTabDiv').html();
					var lookUp = $(el).find('#lookUp').text();
					var manualQueryStatus = $(el).find("#manualQueryStatus option:selected").val();
					if(severityCheck=="S"){
						$(".sql").val(sqlQuery);
						$(".stg1").val(stg1Query);
						$(".stg2").val(stg2Query);
						$(".stg3").val(stg3Query);
						$(".pstExe").val(postQuery);
						$("#lookUp").text(lookUp);
						$("#manualQueryStatus").val(manualQueryStatus);
						$("#manualQueryType").val(queryType);
						$('#dbTabDiv').html(dbConnectivityDetail);
						document.frmVcConfigMain.manualQryId.disabled = true;
					}else{
						$.msgBox({
							title:msgManualQuery,
							content:SeverityDescCheck,
							type:"error"
						});
					}
				}else{
					$.msgBox({
						title:msgManualQuery,
						content:msgNoRecords,
						type:"error"
					});
				}
			}
		});
}
function fnPublish(){
	var catalogId = document.getElementById('txtCatalogId').value;
	var saltToken = $("#txtCsrfPreventionSalt").val();
	var queryString = "catalogId="+catalogId;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'publishVcCatalog.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			showProgressBar();
		},complete: function (){
			hideProgressBar();
		},success: function(output) {
			if(output!="" && output!="0"){
				var el = document.createElement( 'div' );
 	            el.innerHTML = output;
 	            var severityCheck = $(el).find('#txtSeverityCheck').val();
				var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
				if(severityCheck=="S"){
					$("#lstVcStatus").val("0");
					$('#lTreePublishBtn').hide();
					document.getElementById('imgPublish').style.display = "none";
					$.msgBox({
						title:alertPublish,
						content:SeverityDescCheck,
						type:"success"
					});
				}else{
					$.msgBox({
						title:alertPublish,
						content:SeverityDescCheck,
						type:"error"
					});
				}
			}else{
				$.msgBox({
					title:alertPublish,
					content:SeverityDescCheck,
					type:"error"
				});
			}
		}
	});
}

function fnForFmtType(i){
	var val = $('#lstFormatType'+i).val();
	var colTypeVal = $('#lstColDisplayType'+i).val();
	if(colTypeVal=="-1"){
		$.msgBox({
		    title:"Col Display Type",
		    content:"Please select a value for display type",
		    type:"error",
		    afterClose: function() {document.getElementById('lstFormatType'+i).focus();}
		});
		return false;
	}
	if(colTypeVal!="D" && (val >200 && val<300)){
    	$('#lstColDisplayType'+i).val("D");
		$('#lstColDisplayType'+i).trigger("liszt:updated");
		$('#i_typeSelect'+i+'').attr("checked",false);
		$('#m_typeSelect'+i+'').attr("checked",false);
		$('#d_typeSelect'+i+'').attr("checked",true);
		
		return false;
	}else if((colTypeVal=="T" || colTypeVal=="Y") && val >0){
		document.getElementById('lstFormatType'+i).value="-1";
		$('#lstFormatType'+i).trigger("liszt:updated");
		return false;
	}else if(colTypeVal=="N" && !(val >0 && val<100)){
		var data=[];
		$('#lstFormatType'+i+' > option').each(function() {
		    if($(this).val()>0 && $(this).val()<100){
		    	data.push($(this).text());
		    }
		});
		$.msgBox({
		    title:"Format Type",
		    content:"Please select a correct format - "+data,
		    type:"error",
		    afterClose: function() {
		    	$('#lstFormatType'+i).val("1");
				$('#lstFormatType'+i).trigger("liszt:updated");
		    }
		});
		return false;
	}else if(colTypeVal=="C" && !(val >100 && val<200)){
		var data=[];
		$('#lstFormatType'+i+' > option').each(function() {
		    if($(this).val()>100 && $(this).val()<200){
		    	data.push($(this).text());
		    }
		});
		$.msgBox({
		    title:"Format Type",
		    content:"Please select a correct format - "+data,
		    type:"error",
		    afterClose: function() {
		    	$('#lstFormatType'+i).val("101");
				$('#lstFormatType'+i).trigger("liszt:updated");
	    	}
		});
		return false;
	}else if(colTypeVal=="D" && !(val >200 && val<300)){
		var data=[];
		$('#lstFormatType'+i+' > option').each(function() {
		    if($(this).val()>200 && $(this).val()<300){
		    	data.push($(this).text());
		    }
		});
		$.msgBox({
		    title:"Format Type",
		    content:"Please select a correct format - "+data,
		    type:"error",
		    afterClose: function() {
		    	$('#lstFormatType'+i).val("201");
				$('#lstFormatType'+i).trigger("liszt:updated");
		    }
		});
		return false;
	}
	
	return false;
}
function fnMagChange(prp){
	if(prp=="S"){
		$('#smag_typeSelect').attr("checked",true);
		$('#mmag_typeSelect').attr("checked",false);
	}else{
		$('#smag_typeSelect').attr("checked",false);
		$('#mmag_typeSelect').attr("checked",true);
	}
	return false;
}	
		
function fnSeltype(i,type, colDisplayType, colFormatType){ //type-- col attribute type -- M/D/I
	/*var colDisplayType =$('#lstColDisplayType'+i).val();
	var colFormatType =$('#lstFormatType'+i).val();
*/
	if(type=="N" || type=="M"){
		type="M";
	}else if(type=="Y" || type=="D"){
		type="D";
	}else{
		type="I";
	}	
	if(type =="M"){
		$('#m_typeSelect'+i+'').attr("checked",true);
		$('#d_typeSelect'+i+'').attr("checked",false);
		$('#i_typeSelect'+i+'').attr("checked",false);
		
		$('#lstColDisplayType'+i+' option:not(:contains("N"))').attr('disabled', true ); 
		$('#lstColDisplayType'+i+' option:contains("N")').attr('disabled', false );
		$('#lstColDisplayType'+i+' option:contains("C")').attr('disabled', false );

		if(!stringHasValue(colDisplayType)){
			colDisplayType="N";
			$('#lstColDisplayType'+i).val(colDisplayType);
			$('#lstColDisplayType'+i).trigger("liszt:updated");
		}
		var flag=false;
		$('#lstFormatType'+i+' > option').each(function() {
		    if($(this).val()>200 || $(this).val()=="-1"){
		    	$(this).attr('disabled', true ); 
		    }else{
		    	 if(flag ==false){
		    		flag=true;
		    		$('#lstFormatType'+i).val($(this).val());
		    	 }
		    	$(this).attr('disabled', false ); 
				$('#lstFormatType'+i).trigger("liszt:updated");
		    }
		});
		if(!stringHasValue(colFormatType) && colDisplayType=="N"){
			colFormatType="1";
			$('#lstFormatType'+i+' > option').each(function() {
			    if($(this).val()>100 || $(this).val()=="-1"){
			    	$(this).attr('disabled', true ); 
			    }else{
			    	$(this).attr('disabled', false ); 
					$('#lstFormatType'+i).trigger("liszt:updated");
			    }
			});
		}else if(!stringHasValue(colFormatType) && colDisplayType=="C"){
			colFormatType="101";
			$('#lstFormatType'+i+' > option').each(function() {
			    if($(this).val()>200 || $(this).val()=="-1" || $(this).val()<100){
			    	$(this).attr('disabled', true ); 
			    }else{
			    	$(this).attr('disabled', false ); 
					$('#lstFormatType'+i).trigger("liszt:updated");
			    }
			});
		}
		$('#lstFormatType'+i).trigger("liszt:updated");
		$('#i_flagblue'+i+'').css('display','none');
		$('#i_flaggrey'+i+'').removeAttr('style');		
	}else if(type =="D"){
		$('#d_typeSelect'+i+'').attr("checked",true);
		$('#m_typeSelect'+i+'').attr("checked",false);
		$('#i_typeSelect'+i+'').attr("checked",false);
		
		$('#lstColDisplayType'+i+' option:not(:contains("T"))').attr('disabled', true ); 
		$('#lstColDisplayType'+i+' option:contains("T")').attr('disabled', false ); 
		$('#lstColDisplayType'+i+' option:contains("D")').attr('disabled', false ); 
		$('#lstColDisplayType'+i+' option[value="Y"]').attr('disabled', true ); 

		if(!stringHasValue(colDisplayType)){
			colDisplayType="T";
			$('#lstColDisplayType'+i).val(colDisplayType);
			$('#lstColDisplayType'+i).trigger("liszt:updated");
		}
		$('#lstFormatType'+i+' > option').each(function() {
		    if($(this).val()!="-1" && $(this).val()<200){
		    	$(this).attr('disabled', true ); 
		    }else{
		    	$(this).attr('disabled', false);
		    }
		});
		$('#i_flagblue'+i+'').css('display','none');
		$('#i_flaggrey'+i+'').removeAttr('style');		
	}else{
		$('#i_typeSelect'+i+'').attr("checked",true);
		$('#m_typeSelect'+i+'').attr("checked",false);
		$('#d_typeSelect'+i+'').attr("checked",false);
		
		$('#lstColDisplayType'+i+' option:not(:contains("N"))').attr('disabled', false ); 
		$('#lstColDisplayType'+i+' option:contains("N")').attr('disabled', true ); 
		$('#lstColDisplayType'+i+' option:contains("C")').attr('disabled', true ); 
		$('#lstColDisplayType'+i+' option[value="D"]').attr('disabled', true ); 

		if(!stringHasValue(colDisplayType)){
			colDisplayType="T";
			$('#lstColDisplayType'+i).val(colDisplayType);
			$('#lstColDisplayType'+i).trigger("liszt:updated");
		}
		$('#lstFormatType'+i+' > option').each(function() {
	    	$(this).attr('disabled', true ); 
			$('#lstFormatType'+i).trigger("liszt:updated");
		});
		
		/*if(!stringHasValue(colFormatType) && colDisplayType=="D"){
			colFormatType="201";
		}*/
		$('#i_flaggrey'+i+'').css('display','none');
		$('#i_flagblue'+i+'').removeAttr('style');
	}
	document.getElementById('lstColDisplayType'+i).value=colDisplayType;
	$('#lstColDisplayType'+i).trigger("liszt:updated");
	
	if(!stringHasValue(colFormatType)){
		colFormatType="-1";
	}
	document.getElementById('lstFormatType'+i).value=colFormatType;
	$('#lstFormatType'+i).trigger("liszt:updated");
	return false;
}

function fnForColDisplayType(i){
	var colDisplayType = $('#lstColDisplayType'+i).val();
	var type="";
	if($('#d_typeSelect'+i).prop('checked')==true){
		type="D";
	}else if($('#m_typeSelect'+i).prop('checked')==true){
		type="M";
	}else{
		type="I";
	}
	var colFormatType="";
	if(type=="T"){
		$('#lstFormatType'+i+' > option').each(function() {
		    if($(this).val()!="-1" && $(this).val()<200){
		    	$(this).attr('disabled', true ); 
		    }
		});
		document.getElementById('lstFormatType'+i).value="-1";
		$('#lstFormatType'+i).trigger("liszt:updated");
		
	}else if(type=="M"){
		var flag=false;
		$('#lstFormatType'+i+' > option').each(function() {
		    if($(this).val()>200 || $(this).val()=="-1"){
		    	$(this).attr('disabled', true ); 
		    }else{
		    	 if(flag ==false){
		    		flag=true;
		    		$('#lstFormatType'+i).val($(this).val());
		    	 }
		    	$(this).attr('disabled', false ); 
				$('#lstFormatType'+i).trigger("liszt:updated");
		    }
		});
		if(colDisplayType=="N"){
			colFormatType="1";
			$('#lstFormatType'+i+' > option').each(function() {
			    if($(this).val()>100 || $(this).val()=="-1"){
			    	$(this).attr('disabled', true ); 
			    }else{
			    	$(this).attr('disabled', false ); 
					$('#lstFormatType'+i).trigger("liszt:updated");
			    }
			});
		}else if(colDisplayType=="C"){
			colFormatType="101";
			$('#lstFormatType'+i+' > option').each(function() {
			    if($(this).val()>200 || $(this).val()=="-1" || $(this).val()<100){
			    	$(this).attr('disabled', true ); 
			    }else{
			    	$(this).attr('disabled', false ); 
					$('#lstFormatType'+i).trigger("liszt:updated");
			    }
			});
		}
		document.getElementById('lstFormatType'+i).value=colFormatType;
		$('#lstFormatType'+i).trigger("liszt:updated");
	}else if(type=="I"){
		$('#lstFormatType'+i+' > option').each(function() {
			$(this).attr('disabled', true ); 
			$('#lstFormatType'+i).trigger("liszt:updated");
		});
		colFormatType="-1";	
		$('#lstFormatType'+i).val(colFormatType);
		$('#lstFormatType'+i).trigger("liszt:updated");
	}
	if(colDisplayType=="T"){
		$('#lstFormatType'+i).val("-1");
		$('#lstFormatType'+i).trigger("liszt:updated");
	}
	if(colDisplayType=="D"){
		$('#lstFormatType'+i).val("201");
		$('#lstFormatType'+i).trigger("liszt:updated");
	}
	return false;
}
function fnDoValidate(intidx){
    if (!stringHasValue(document.getElementById('txtListColName'+ intidx).value)){
		$.msgBox({
		    title:"Column Name",
		    content:"Please enter value for column name",
		    type:"error",
		    afterClose: function() { document.getElementById("txtListColName"+ intidx).focus(); }
		});		
		return false;
    }
    var colName =document.getElementById('txtListColName'+ intidx).value;
 	if($('#i_typeSelect'+intidx+'').prop("checked")==true) {
		if (!stringHasValue($('#i_flagTxt'+intidx).attr('data-idenQueryId'))) {
			$.msgBox({
			    title:"Identifier Column - "+colName,
			    content:"Please select identifier flag for property",
			    type:"error"
			});		
			return false;
	    }
	}
    if($('#txtListColType'+ intidx).text()=="D") {
	    if (document.getElementById('lstExpressionType'+ intidx).value=="-1"){
			$.msgBox({
			    title:"Column Name",
			    content:"Please select value for expression type",
			    type:"error",
			    afterClose: function() { document.getElementById("lstExpressionType"+ intidx).focus(); }
			});		
			return false;
	    }
	    if (!stringHasValue(document.getElementById('txtExpressionText'+ intidx).value)){
			$.msgBox({
			    title:"Column Name",
			    content:"Please enter value for expression text",
			    type:"error",
			    afterClose: function() { document.getElementById("txtExpressionText"+ intidx).focus(); }
			});		
			return false;
	    }
	}
	return true;
}