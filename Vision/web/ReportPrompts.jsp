<%@page import="com.vision.vb.PromptTreeVb"%>
<%@page import="com.vision.vb.PromptIdsVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="org.apache.commons.lang.Validate"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%
	int treeFlag=0;
	int loopCount=0;
	boolean resultsReceived = false;
	ReportsWriterVb reportsWriterVb = null;
	ExceptionCode exceptionCode = null;
	List<PromptIdsVb> prompts = null;
	List<List<PromptTreeVb>> promptData = null;
	StringBuffer htmlData = new StringBuffer();
	if (request.getAttribute("promptsPageLoadValues") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("promptsPageLoadValues");
		reportsWriterVb = (ReportsWriterVb)exceptionCode.getOtherInfo();
		prompts = (ArrayList)exceptionCode.getRequest();
		promptData = (ArrayList)exceptionCode.getResponse();
	}
%>

<%!private StringBuffer constructTreeData(List<PromptTreeVb> vObjects, StringBuffer htmlData, PromptIdsVb promptIdsVb){
	 	htmlData.append("<ul>");
		for (int Ctr = 0; Ctr < vObjects.size(); Ctr++){
			PromptTreeVb dataObject = (PromptTreeVb) vObjects.get(Ctr);
		    if (dataObject.getChildren() != null && dataObject.getChildren().size() > 0){
		    	htmlData.append("<li class='folder' data-field1='" + dataObject.getField1()+"' data-promptorder='1' data-promptlogic='"+promptIdsVb.getPromptLogic()+"' data-promptscript='"+promptIdsVb.getPromptScript()+"' data-promptcascade='"+promptIdsVb.isCascadePrompt()+"' data-promptsortorder='"+promptIdsVb.getSortStr()+"'  data-promptid='"+promptIdsVb.getPromptId()+"'>").append(dataObject.getField2());
		    	constructTreeData(dataObject.getChildren(),htmlData, promptIdsVb);
		    }else{
		    	htmlData.append("<li data-field1='"+ dataObject.getField1()+"' data-promptorder='1'  data-promptlogic='"+promptIdsVb.getPromptLogic()+"'  data-promptscript='"+promptIdsVb.getPromptScript()+"' data-promptcascade='"+promptIdsVb.isCascadePrompt()+"' data-promptsortorder='"+promptIdsVb.getSortStr()+"' data-promptid='"+promptIdsVb.getPromptId()+"'>").append(dataObject.getField2());
		    }
		    htmlData.append("</li>");
		}
		htmlData.append("</ul>");
		return htmlData;
}
%>
<%if(exceptionCode.getErrorCode() !=1){
  	String strResult = "";
  	strResult = exceptionCode.getErrorMsg();
	strResult = strResult.replace("'", "");
	strResult = strResult.replace('"', ' ');
	strResult = strResult.replaceAll("  ", "");
	strResult = strResult.trim();
	if(strResult.indexOf(" ORA-")>0)
		//strResult = strResult.substring(0, strResult.indexOf(" ORA-"));
		strResult = strResult.substring(0, strResult.indexOf(":"));
%>
     <script>
    	 $('#ok').addClass('disabled');
		 $('#ok').attr('disabled', true);
		 var getErrorMsg ='<%=strResult%>'; 
		 	 $.msgBox({
			   title:"<message:message code='error' javaScriptEscape='true' />", 
			   content:getErrorMsg,
			   type:"error"
			 });
	 </script>
<%}%>

<script>
//<!--
	var prompts = new Array();

	 $(function(){
	 	   var ScalingFactorVl=document.getElementById('hiddtxtSfactorPromt').value;
	 	    if(ScalingFactorVl=="1"){
	 	    	$('#scalingFactor option[value="1"]').prop('selected', true);
	 	    }else if(ScalingFactorVl=="1000"){
	 	    	$('#scalingFactor option[value="1000"]').prop('selected', true);
	 	    }else if(ScalingFactorVl=="1000000"){ 
	 	    	$('#scalingFactor option[value="1000000"]').prop('selected', true); 
	 	    }
	 	  /*   $.widget( "custom.combobox", {
	 			_create: function() {
	 				this.wrapper = $( "<span>" ).addClass( "custom-combobox" ).insertAfter( this.element );
	 				this.element.hide();
	 				this._createAutocomplete();
	 				this._createShowAllButton();
	 			},
	 			_createAutocomplete: function() {
		 			var getClass= $(this.element).attr('class');
		 			var checkClass=getClass.split("_");
	 				var selected = this.element.children( ":selected" );
	 				value = selected.val() ? selected.text() : "";
	 				disabled2=$(this.element).prop('disabled') ? "disabled" : "nothing";
	 				this.input = $("<input id='input_"+$(this.element).attr('id')+"'   class='input_"+$(this.element).attr('class')+"'   >" )
	 					.appendTo( this.wrapper )
	 					.val( value )
	 					.attr( "data-position", $(this.element).attr('data-promtorder'))
	 					.attr( "title", "" )
	 					 .attr('onblur',$(this.element).attr('onblur')) 
	 					.attr('onchange',$(this.element).attr('onchange'))
	 					.attr(disabled2,disabled2)
	 					.addClass( "custom-combobox-input ui-widget ui-widget-content ui-corner-left" )
	 					.autocomplete({
	 						delay: 0,
	 						minLength: 0,
	 						source: $.proxy( this, "_source" )
	 					})
	 					.tooltip({
	 						tooltipClass: "reptPromtRow"
	 					});
	 					this._on( this.input, {
	 						autocompleteselect: function( event, ui ) {
	 							ui.item.option.selected = true;
	 							this._trigger( "select", event, {
	 									item: ui.item.option
	 							});
	 						},
	 						autocompletechange: "_removeIfInvalid"
	 					});
	 				},
	 				_createShowAllButton: function(){
	 					var input = this.input;
	 					var getClass= $(this.element).attr('class');
			 			var checkClass=getClass.split("_");
	 					wasOpen = false;
	 					$( "<a id='button_"+$(this.element).attr('id')+"' class='button_"+$(this.element).attr('class')+"' >" )
	 						.attr( "tabIndex", -1 )
	 						 .attr( "data-position", $(this.element).attr('data-promtorder'))
	 						.attr( "title", "Show All Items" )
	 						.attr( "aria-disabled", "false" )
	 						.attr( "nothing", "nothing" )
	 						//.attr(disabled2,disabled2)
	 						.appendTo( this.wrapper )
	 						.button({
	 							icons: {
	 								primary: "ui-icon-triangle-1-s"
	 							},
	 							text: false
	 						})
	 						.removeClass( "ui-corner-all" )
	 						.addClass( "custom-combobox-toggle ui-corner-right" )
	 						.mousedown(function() {
	 							wasOpen = input.autocomplete( "widget" ).is( ":visible" );
	 						})
	 						.click(function() {
	 								input.focus();
	 								// Close if already visible
	 								if ( wasOpen ) {
	 									return;
	 								}
	 								// Pass empty string as value to search for, displaying all results
	 								input.autocomplete( "search", "" );
	 							});
	 				},
	 				_source: function( request, response ) {
	 					var matcher = new RegExp( $.ui.autocomplete.escapeRegex(request.term), "i" );
	 					response( this.element.children( "option" ).map(function() {
	 							var text = $( this ).text();
	 							if ( this.value && ( !request.term || matcher.test(text) ) )
	 								return {
	 									label: text,
	 									value: text,
	 									option: this
	 								};
	 					}));
	 					var widh=$(".custom-combobox input").width() + $(".custom-combobox a").width();
	 					$(".ui-autocomplete").width(widh-13);
	 				},
	 				_removeIfInvalid: function( event, ui ) {
	 					// Selected an item, nothing to do
	 					if ( ui.item ) {
	 						return;
	 					}
	 					// Search for a match (case-insensitive)
	 					var value = this.input.val(),
	 					valueLowerCase = value.toLowerCase(),
	 					valid = false;
	 					this.element.children( "option" ).each(function() {
	 						if ( $( this ).text().toLowerCase() === valueLowerCase ) {
	 							this.selected = valid = true;
	 							return false;
	 						}
	 					});
	 					// Found a match, nothing to do
	 					if ( valid ) {
	 							return;
	 					}
	 					// Remove invalid value
	 					this.input.val('<message:message code="select" />');
	 					this.element.val('<message:message code="select" />');
	 					this.input.autocomplete( "instance" ).term = "";
	 				},
	 				_destroy: function() {
	 					this.wrapper.remove();
	 					this.element.show();
	 				}
	 		}); */
	 	});
	 //-->
</script>
<script type="text/javascript" src="js/jquery.datepick.js"></script>
<form id="promptForm">
	<input type="hidden" name="cascadePrompt" id="cascadePrompt" data-promptsize="<%=prompts != null?prompts.size():""%>"  data-reportID="<%=reportsWriterVb != null?reportsWriterVb.getReportId():""%>" value="<%=reportsWriterVb != null?reportsWriterVb.isCascadePrompt():""%>"/>
	<input type="hidden" name="reportId" id="reportId" value="<%=reportsWriterVb.getReportId()%>"/>	
	<input type="hidden" name="reportType" id="reportType" value="<%=reportsWriterVb.getReportType()%>"/>
	<%-- Enable this code if value needs to be supplied dynamically
	<input type="hidden" name="frlMemoMapSampleFrlLine" id="hTxtFrlMemoMapSampleFrlLine" value="<%=(reportsWriterVb!=null)?reportsWriterVb.getFrlMemoMapSampleFrlLine():""%>" />
	<input type="hidden" name="frlMemoMapSampleBalType" id="hTxtFrlMemoMapSampleBalType" value="<%=(reportsWriterVb!=null)?reportsWriterVb.getFrlMemoMapSampleBalType():""%>" /> --%>
	
	<div id="rept_top" align="right">
		 <table id="scalingFactorTable" border="0">
 			<tr>
  	  		   <td nowrap><message:message code="scalingfactor" /> :</td>
			   <td>
				 <select class="chosen-select" id="scalingFactor">
					<option value="1">1</option>
					<option value="1000">1,000</option>
					<option value="1000000">1,000,000</option>
					<option value="1000000000">1,000,000,000</option>
					<option value="1000000000000">1,000,000,000,000</option>
				</select>
			  </td>
			</tr>
		</table>
	</div>
	
	<div id="rept_bottom" onmouseover="chkEnableOk();">
		<%if(prompts != null && prompts.size() > 0 && "TREE".equalsIgnoreCase(prompts.get(0).getPromptType())){ 
			PromptIdsVb promptIdsVb = prompts.get(0);
			loopCount = 1;
			treeFlag = 1;
		%>
		<script>
		prompts[0] = {promptId:'<%=promptIdsVb.getPromptId()%>',
					  promptScript:'<%=promptIdsVb.getPromptScript()%>',
					  promptLogic:'<%=promptIdsVb.getPromptLogic()%>',
					  promptCascade:'<%=promptIdsVb.isCascadePrompt()%>',
					  promptSortOrder:'<%=promptIdsVb.getSortStr()%>',
					  promptPosition:'<%=promptIdsVb.getPromptPosition()%>',
					  dependentPromptId:'<%=promptIdsVb.getDependentPromptId() == null ?"":promptIdsVb.getDependentPromptId()%>',
					  promptType:'<%=promptIdsVb.getPromptType()%>'
					};
		</script>	
				<div id="rept_bottom_left">
				  <div id="popup_tree_header">
				  <div id="treePromptDesc"><%=promptIdsVb.getPromptString()%></div>
				  </div>
				  <div style="width: 65%;display: none;" id="legalVehicleDiv">
					<input type="text" id="txtOucLevelDesc" class= "txtOucLevelDesc" style="width: 150px;height: 18px;font-size: 10px;"/>
					<input hidden="hidden" id="txtOucLevel" class= "txtOucLevel"/>
					<img src="resources/themes/images/nav_screen_23.png" id="imgOucLevel" class="magimg" onclick="fnOUCLevel('txtOucLevel','txtOucLevelDesc','OUC Levels')" />
				  	
				  	<input type="text" id="txtLegalVehicleVal" class= "legalVehiclePrompt" style="width: 150px;height: 18px;font-size: 10px;"/>
				  	<input hidden="hidden" id="txtCountryLeBook" class= "countryLeBook"/>
				  	<input hidden="hidden" id="txtVisionCode" class= "visionCode"/>
				  	<img src="resources/themes/images/nav_screen_23.png" id="imgLegalVehicle" class="magimg" onclick="fnLegalVehicleOUC('txtCountryLeBook','txtLegalVehicleVal','txtVisionCode','Legal Vehicle Prompt')" />
				  	<img src="images/tree.png" id="genTree" title="Generate Tree" class="magimg" onclick="generateTree();" />
				  </div> 
				  <div class="popupTreeArea">
				  <div class="expandCollapseArea">
				  <span><input type="image" id="expandPromptTree" src="images/ExpandAllIcon.png" title="<message:message code='expandAll' />"/></span>
				  <span><input type="image" id="collapsePromptTree" src="images/CollapseAllIcon.png" title="<message:message code='collapseAll' />"/></span>
				  </div>
				  <div id="<%=promptIdsVb.getPromptId()%>" data-promptstring="<%=promptIdsVb.getPromptString()%>">
				  		<%=constructTreeData(promptData.get(0),htmlData, promptIdsVb)%>	
				  </div>
				 </div>
<script>


$(document).ready(function(){
	 $("#<%=promptIdsVb.getPromptId()%>").fancytree({
	     activate: function(event,data){
	       treePromptClickHandler(event, data,"","");
		}
	 });
});

var treePrompt = $("#<%=promptIdsVb.getPromptId()%>").fancytree("getTree");
 
	 $(".reptPromtRow > #bx1 > input").blur(function(){
		 var promptsTemp = "";
			 chkEnableOk();
	  	 var node = $("#<%=promptIdsVb.getPromptId()%>").fancytree("getActiveNode");
	  	 
	  	 if(node != null && node != "null"){ 
			var data = node.data;
	   			promptsTemp = getDependentPrompts(node.data.promptid);
	   		for(var i=0; i<promptsTemp.length; i++){
		   		
		    	if(promptsTemp[i].promptId=='PR050'){
		     		if($('#textInputTCmb').val().length >=4){
				      var field1 = node.data.field1 +"!|#"+ $('#textInputTCmb').val();
				          pr050TextInputHandler(promptsTemp[i],field1);
		     		}
		    	}else if(promptsTemp[i].promptType=='COMBO'){
		    		 if(ajx_req2){
		    			 ajx_req2.abort();
		    		   	}
		    		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req2= $.ajax({ 
				      		   url: 'ComboPromptData.html',
						       type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
						       async:false,
						       data: { promptId: promptsTemp[i].promptId, promptScript: promptsTemp[i].promptScript, field1:node.data.field1},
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
						          }else{
						             //$('#rept_popup').html('<p style="padding:5px;color:red;">No Records Found.</p>');
						          }
				         	  }
				     });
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
	 /*Refresh Combo box data*/    
	 /* var ElementID = this.id;
		if(ElementID !='textInputTCmb' && ElementID !='PR059'){
			var TextVal = $(".reptPromtRow > #bx1 > input#"+ElementID+"").val();
				TextVal = TextVal.replace(/\,/g,"");
				if(TextVal.length > 0){
					if(TextVal.length > 18){
		            $.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:"<message:message code='alertPleaseentervalidnumbershouldbetween' javaScriptEscape='true' /> +/- 0 - 999,999,999,999,999,999.99",
					    type:"error",
					    afterClose: function() { 
					   	   document.getElementById(ElementID).value= "";
					   	   document.getElementById(ElementID).focus(); 
					   	}
					});
		        	if($('div.msgBox').length > 0){
		        		$('.promptPopupWindow').css('z-index','100');
		        		$('input.msgButton').on('click',function(){
		        			$('.promptPopupWindow').css('z-index','9993');
		            	});
		        	} 
					return false;
				}else{
					if(promptsTemp[i].promptType =="TEXT"){
					  TextVal = $(".reptPromtRow > #bx1 > input#"+ElementID+"").val((TextVal));
					}else{
					  TextVal = $(".reptPromtRow > #bx1 > input#"+ElementID+"").val(toUSD(TextVal));
					}
				}
			 }
		 } */

	});
		
//for expand function of tree
$("#expandPromptTree").on('click', function (e) {
   e.preventDefault();
     treePrompt.visit(function (node) {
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
$("#collapsePromptTree").on('click', function (e) {
     e.preventDefault();
     // Expand all tree nodes
     treePrompt.visit(function (node) {
         node.setExpanded(false);
     });
     setTimeout(function(){
	  	DestroyTreeColorFun();
	 },100); 			    
	 setTimeout(function(){
	    treeColorFun();
	 },200);
});
			     	function fnLegalVehicleOUC(txtCountryLeBook,txtVisionOuc,txtVisionDesc,title){
			     		var visionOuc = document.getElementById(txtVisionOuc).value;
			     		var level = 0;
			     		var query = "";
			     		/* if(! $('#txtOucLevelDesc').val()){
			     	        showAlert("<message:message code='error' javaScriptEscape='true' />", "Please Select value for OUC Level", "error", 'txtOucLevelDesc');
			     			return false;
			     		} */
			     		if(!stringHasValue($('#txtOucLevelDesc').val())){
			     			query = "SELECT DISTINCT LEGAL_VEHICLE||'-'||COUNTRY||'-'||LE_BOOK,LOWER('ZZZZ') OUC_LEVEL_01,LEB_DESCRIPTION OUC_DESCRIPTION FROM LE_BOOK ";
			     		}else{
			     			level = $('#txtOucLevel').val();
			     			if(level == 0){
			     				query = "Select Legal_Vehicle||'-'||Country||'-'||LE_Book,Vision_OUC,OUC_Description from OUC_Codes where OUC_Status = 0 ";
			     				if(visionOuc!= null && stringHasValue(visionOuc)){
			     					query =  query+" AND (Vision_OUC LIKE ___"+visionOuc+"---! OR UPPER(OUC_Description) LIKE UPPER(___"+visionOuc+"---!) )  "; 
			     				}
			     				query = query + " ORDER BY COUNTRY, LE_BOOK";
			     			}else if(level == 1){
			     				query = "select distinct Legal_Vehicle||'-'||Country||'-'||LE_Book,ouc_Level_01,ouc_Level_01_short_desc from Ouc_Expanded";
			     				query = query + " ORDER BY Ouc_Level_01";
			     			}else if(level == 2){
			     				query = "select distinct Legal_Vehicle||'-'||Country||'-'||LE_Book,ouc_Level_02,ouc_Level_02_short_desc from Ouc_Expanded";
			     				query = query + " ORDER BY Ouc_Level_02";
			     			}else if(level == 3){
			     				query = "select distinct Legal_Vehicle||'-'||Country||'-'||LE_Book,ouc_Level_03,ouc_Level_03_short_desc from Ouc_Expanded";
			     				query = query + " ORDER BY Ouc_Level_03";
			     			}else if(level == 4){
			     				query = "select distinct Legal_Vehicle||'-'||Country||'-'||LE_Book,ouc_Level_04,ouc_Level_04_short_desc from Ouc_Expanded";
			     				query = query + " ORDER BY Ouc_Level_04";
			     			}else if(level == 5){
			     				query = "select distinct Legal_Vehicle||'-'||Country||'-'||LE_Book,ouc_Level_05,ouc_Level_05_short_desc from Ouc_Expanded";
			     				query = query + " ORDER BY Ouc_Level_05";
			     			}
			     		}
			     		fnQueryString(txtCountryLeBook, txtVisionDesc,txtVisionOuc, "Legal Vehicle", "<message:message code='description'/>", "Vision OUC", title, query, 3,"DESCRIPTION");
			     	}
			     	function fnOUCLevel(oucLevel,description,title){
			     		var query = "Select OUC_ATTRIBUTE_LEVEL,OUC_ATTRIBUTE_LEVEL_DESC from OUC_ATTRIBUTE_LEVELS WHERE OUC_ATTRIBUTE_LEVEL BETWEEN 0 AND 5";
			     		query = query + " ORDER BY OUC_ATTRIBUTE_LEVEL";
			     		fnQueryString(oucLevel,'', description, "OUC Level", "<message:message code='description'/>", '', title, query, 2,"OUC_ATTRIBUTE_LEVEL_DESC");
			     	}
var ajx_req2;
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
			
			 if(ajx_req2){
				 ajx_req2.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");  ajx_req2= $.ajax({ 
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
				/* $("#PR084").combobox(); */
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

	if(!stringHasValue(checkData)){
		  var node = $("#tree").fancytree("getActiveNode");
		  if(stringHasValue(node) && stringHasValue(data)){
			  checkData=data.node.data.promptid;
			  post=data.node.data.promptorder;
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
	 				if(ajx_req2){
	 					 ajx_req2.abort();
	 				   	}
	 				    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");ajx_req2= $.ajax({ 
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
	 				  		 }else{
	 				  		   //$('#rept_popup').html('<p style="padding:5px;color:red;">No Records Found.</p>');
	 				  		 }
	 			 		}
	 		 		});
	 		}else{
	 			if(ajx_req2){
					 ajx_req2.abort();
				   	}
				    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); ajx_req2= $.ajax({ 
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
			  			}else{
			  				  //$('#rept_popup').html('<p style="padding:5px;color:red;">No Records Found.</p>');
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

 </script>
	</div>
<%}%>

<%if(treeFlag == 0 || prompts.size() == 1){%><script>$('#seperator').hide()</script><%}%>
		  
<%if(prompts != null &&( (prompts.size()>1 && treeFlag == 1) || (prompts.size()> 0 && treeFlag == 0)) ){%>

	<div id="seperator" class="borderHalfSize"></div>
		<div id="rept_bottom_right" style="float: right !important;" onmouseover="chkEnableOk();" onmouseout="chkEnableOk()">
		  <% int promptloopCount=loopCount;
			 for(;loopCount<prompts.size();loopCount++){
				 if(treeFlag == 1){
					 promptloopCount=loopCount+1;
				 }else{
					 promptloopCount=loopCount+1;
				 }
				PromptIdsVb promptIdVb = prompts.get(loopCount);
				%>
				<script type="text/javascript">
					<!--
					prompts[<%=loopCount%>] = {
					promptId:'<%=promptIdVb.getPromptId()%>',
					promptScript:'<%=promptIdVb.getPromptScript()%>',
					promptPosition:'<%=promptIdVb.getPromptPosition()%>',
					dependentPromptId:'<%=promptIdVb.getDependentPromptId() == null ?"":promptIdVb.getDependentPromptId()%>',
					promptType:'<%=promptIdVb.getPromptType()%>'};
					//-->
				</script>
				
				<%if("PR050".equalsIgnoreCase(promptIdVb.getPromptId())){ %>
					 <div class="reptPromtRow">
					 	  <div id="lbl1" class="rptPromtLabel"><message:message code="customerId" />/<message:message code="name" /> : </div><div id="bx1"><input id="textInputTCmb" name="textInputTCmb"  onchange="chkEnableOk();" class=" x-form-text x-form-field" type="text" size="20" maxlength=30 autocomplete="off" style="width: 250px;"></div></div>
					 <div class="reptPromtRow">
					 	  <div id="lbl2" class="rptPromtLabel"><%=promptIdVb.getPromptString()%> : </div>
					 <div id="bx2">
						 <%if(promptIdVb.getDependentPromptId()!= null ){ %>
				       		  <select class="chosen-select <%=promptIdVb.getPromptId()%>_<%=loopCount%>" name="<%=promptIdVb.getPromptId() %>" id="<%=promptIdVb.getPromptId()%>" data-promtorder="<%=promptloopCount%>" data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" onchange="chkEnableOk();comboCIdFocusOutEventHandlerForPR50(event, this);" style="width:220px;" disabled="disabled">
				       			<%if(ValidationUtil.isValid(promptIdVb.getFilterStr())){
				       				 String[] filterStringParts = promptIdVb.getFilterStr().split("!\\|#");
				       				 if(filterStringParts.length > 1 ){%>
				       					<option value="-1"><message:message code="select" /></option>
						  				<option selected="selected" value="<%=filterStringParts[0]%>"><%=filterStringParts[1]%></option> 
				       				 <%}else{%>
				       					<option selected="selected" value="<%=filterStringParts[0]%>" ><%=filterStringParts[0]%></option> 
				       				<%}%>
				       			<%}else{%>
				       				    <option selected="selected" value="-1"><message:message code="select" /></option>
				       		    <%}%>
				       		</select>
				       	<%}else{%>
				       		<select class="chosen-select <%=promptIdVb.getPromptId()%>_<%=loopCount%>" name="<%=promptIdVb.getPromptId() %>" id="<%=promptIdVb.getPromptId() %>" data-promtorder="<%=promptloopCount%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" style="width:220px;">
						       	<option value="-1"><message:message code="select" /></option>
				       			<%for(PromptTreeVb promptId:promptData.get(loopCount)) {%>
				       				<option value="<%=promptId.getField1()%>"><%=promptId.getField2()%></option>
				       			<%}%>
				       		</select>
				        <%}%>
				        <script>
					        $(document).ready(function(){
					         	$('.reptPromtRow > #bx2 > select').each(function(){
				        			$(this).find('option:eq(0)').attr('selected', true);
				        			/* $(this).combobox(); */
				        		});	
							});
					    </script>
						</div>
					</div>
				
				<%}else if("PR084".equalsIgnoreCase(promptIdVb.getPromptId())){ %>
					<div class="reptPromtRow"><div id="lbl2" class="rptPromtLabel"><%=promptIdVb.getPromptString()%> : </div>
						<div id="bx2">
							<%if(promptIdVb.getDependentPromptId()!= null ){ %>
					       		<select class="chosen-select <%=promptIdVb.getPromptId()%>_<%=loopCount%>" name="<%=promptIdVb.getPromptId() %>" data-promtorder="<%=promptloopCount%>" id="<%=promptIdVb.getPromptId()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" onchange="chkEnableOk();comboCIdFocusOutEventHandler(event, this);" style="width:220px;" disabled="disabled">
						       		<%if(ValidationUtil.isValid(promptIdVb.getFilterStr())){
						       			String[] filterStringParts = promptIdVb.getFilterStr().split("!\\|#");
						       			if(filterStringParts.length > 1 ){%>
						       				<option value="-1"><message:message code="select" /></option>
								  			<option selected="selected" value="<%=filterStringParts[0]%>"><%=filterStringParts[1]%></option> 
						       			<%}else{%>
						       				<option selected="selected" value="<%=filterStringParts[0]%>" ><%=filterStringParts[0]%></option> 
						       			<%}%>
						       		<%}else{%>
						       				<option selected="selected" value="-1"><message:message code="select" /></option>
						       		<%}%>
						       	</select>
				        	<%}else{%>
					       		<select class="chosen-select <%=promptIdVb.getPromptId()%>_<%=loopCount%>" disabled="disabled" name="<%=promptIdVb.getPromptId() %>" data-promtorder="<%=promptloopCount%>" id="<%=promptIdVb.getPromptId() %>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" style="width:220px;">
					       			<option value="-1"><message:message code="select" /></option>
					       			<%for(PromptTreeVb promptId:promptData.get(loopCount)) {%>
					       				<option value="<%=promptId.getField1()%>"><%=promptId.getField2()%></option>
					       			<%}%>
					       		</select>
					        <%}%>
					        <script >
						        $(document).ready(function(){
						        	$('.reptPromtRow > #bx2 > select').each(function(){
						        		$(this).find('option:eq(1)').attr('selected', true);
						        		/* $(this).combobox(); */
						        	});	
						        });
					       </script>
						</div>
					</div>
					
				<%}else if("COMBO".equalsIgnoreCase(promptIdVb.getPromptType())){%>
					<div class="reptPromtRow"><div id="lbl2" class="rptPromtLabel"><%=promptIdVb.getPromptString()%> : </div>
						<div id="bx2">
					       <%if(promptIdVb.getDependentPromptId()!= null){%>
						       	<%if(ValidationUtil.isValid(promptIdVb.getFilterStr())){%>
						       		<select class="<%=promptIdVb.getPromptId()%>_<%=loopCount%>" name="<%=promptIdVb.getPromptId() %>" data-promtorder="<%=promptloopCount%>" id="<%=promptIdVb.getPromptId() %>_<%=loopCount%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" onchange="chkEnableOk(); comboCIdFocusOutEventHandler(event, this);"  style="width:220px;" disabled="disabled">
						       			<% String[] filterStringParts = promptIdVb.getFilterStr().split("!\\|#");
						       				if(filterStringParts.length > 1 ){%>
						       					<option value="-1"><message:message code="select" /></option>
								  				<option selected="selected" value="<%=filterStringParts[0]%>"><%=filterStringParts[1]%></option> 
						       				<%}else{%>
						       					<option selected="selected" value="<%=filterStringParts[0]%>" ><%=filterStringParts[0]%></option> 
						       				<%}%>
						       		  </select>
						       	<%}else{%>
					       			<select class="chosen-select <%=promptIdVb.getPromptId()%>_<%=loopCount%>" name="<%=promptIdVb.getPromptId() %>" data-promtorder="<%=promptloopCount%>" id="<%=promptIdVb.getPromptId() %>_<%=loopCount%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" onchange="chkEnableOk(); comboCIdFocusOutEventHandler(event, this);" style="width:220px;">
					       				<option selected="selected" value="-1"><message:message code="select" /></option>
					       			</select>
					       		<%}%>
					      <%}else{%>
					       		<select class="chosen-select <%=promptIdVb.getPromptId() %>_<%=loopCount%>" name="<%=promptIdVb.getPromptId() %>" data-promtorder="<%=promptloopCount%>" id="<%=promptIdVb.getPromptId() %>_<%=loopCount%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" onchange="chkEnableOk(); comboCIdFocusOutEventHandler(event, this);" style="width:220px;">
					      	 		<option value="-1"><message:message code="select" /></option>
					       			<%for(PromptTreeVb promptId:promptData.get(loopCount)) {%>
					       				<option value="<%=promptId.getField1()%>"><%=promptId.getField2()%></option>
					       			<%}%>
					       		</select>
					      <%}%>
					    <script>
					        $(document).ready(function(){
					        	$('.reptPromtRow > #bx2 > select').each(function(){
					        		$(this).find('option:eq(1)').attr('selected', true);
					        		/* $(this).combobox(); */
					        	});	
					        });
						</script>
					</div>
				</div>
				 
				<%}else if("RANGE".equalsIgnoreCase(promptIdVb.getPromptType())){ %>
						<div class="reptPromtRow">
								<div id="lbl1" style="font-weight:bold;" class="rptPromtLabel"><%=promptIdVb.getPromptString() %></div>
						</div>
						<div class="reptPromtRow">
							<div id="lbl1" class="rptPromtLabel"><message:message code="from" /> : </div><div id="bx1"><input data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>"id="textBoxFrom<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>" onkeypress="return isFloat(event)" onchange="chkEnableOk();" onblur="chkEnableOk();"  class=" x-form-text x-form-field textBoxFrom<%=promptIdVb.getPromptId() %>_<%=loopCount%>" type="text" size="20" maxlength=27 autocomplete="off" style="width: 211px; text-align:right;"></div></div>
						<div class="reptPromtRow">
							<div id="lbl1" class="rptPromtLabel"><message:message code="to" /> : </div><div id="bx1"><input data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" id="textBoxTo<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>" onkeypress="return isFloat(event)" onchange="chkEnableOk();" onblur="chkEnableOk();"  class=" x-form-text x-form-field textBoxTo<%=promptIdVb.getPromptId() %>_<%=loopCount%>" type="text" size="20" maxlength=27 autocomplete="off" style="width: 211px; text-align:right;"></div></div>
						<%if(promptIdVb.getDependentPromptId()!= null ){%>
				       		<script>
								$("#textBoxFrom<%=promptIdVb.getPromptId()%>").attr('disabled','true');
								$("#textBoxTo<%=promptIdVb.getPromptId()%>").attr('disabled','true');
				       		</script>
						<%}%>
						
				<%}else if("TEXT".equalsIgnoreCase(promptIdVb.getPromptType())){%>
					<div class="reptPromtRow"><div id="labelTxt"  class="rptPromtLabel"><%=promptIdVb.getPromptString()%> : </div><div id="bx1"><input data-loopcount="<%=loopCount%>" id="<%=promptIdVb.getPromptId()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>"  data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" data-prompttype="<%=promptIdVb.getPromptType()%>" onpaste="return false" onCopy="return false" onkeypress="return isValidNumberAlpha(event,this)" onkeyup="return isValidNumberAlpha(event,this);" name="<%=promptIdVb.getPromptId() %>" value="" onchange="chkEnableOk();" onblur="chkEnableOk();"   class=" x-form-text x-form-field <%=promptIdVb.getPromptId() %>_<%=loopCount%>" type="text" size="20" maxlength=27 autocomplete="off" style="width: 211px; text-align:right;"></div></div>
						 <%if(promptIdVb.getDependentPromptId()!= null ){%>
							<script>
								$("#<%=promptIdVb.getPromptId()%>").attr('disabled','true');
							</script>
						<%}%>
						
				<%}else if(promptIdVb.getPromptType().indexOf("TEXT")>= 0){%>
					<div class="reptPromtRow"><div id="labelTxt" class="rptPromtLabel"><%=promptIdVb.getPromptString() %> : </div><div id="bx1">
						<% if("NTEXT".equalsIgnoreCase(promptIdVb.getPromptType())){%>
							 <input id="<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" class=" x-form-text x-form-field <%=promptIdVb.getPromptId() %>_<%=loopCount%>" onchange="chkEnableOk();" onblur="chkEnableOk();" onkeypress="return isNumber(event)" type="text" size="20" maxlength=20 autocomplete="off" style="width:211px; text-align:right;">
						<%}else if("UNTEXT".equalsIgnoreCase(promptIdVb.getPromptType())){%>
							 <input id="<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" class=" x-form-text x-form-field <%=promptIdVb.getPromptId() %>_<%=loopCount%>" onchange="chkEnableOk();" onblur="chkEnableOk();isAlphaNumber(event,this);" onkeypress="return isAlphaNumber(event,this)" onkeyup="return isAlphaNumber(event,this);" type="text" size="20" maxlength=20 autocomplete="off" style="width: 211px; text-align:left;text-transform: uppercase;">
						<%}else{%>
							<input id="<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>"  data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" class=" x-form-text x-form-field <%=promptIdVb.getPromptId() %>_<%=loopCount%>" onchange="chkEnableOk();" onblur="chkEnableOk();" type="text" size="20" maxlength=20 autocomplete="off" style="width: 211px; text-align:right;">
						<%}%>
					</div>
					</div>
					<%if(promptIdVb.getDependentPromptId()!= null ){%>
						<script>
							$("#<%=promptIdVb.getPromptId()%>").attr('disabled','true');
						</script>
					<%}%>
					
				<%}else if("LABEL".equalsIgnoreCase(promptIdVb.getPromptType())){ %>
					<%if((prompts.size()== 2 && treeFlag == 1)||(prompts.size()== 1 && treeFlag == 0)) {%>
						<script>
							$('#rept_bottom_right,#seperator').hide();
						</script>
						<input id="<%=promptIdVb.getPromptId()%>" class="<%=promptIdVb.getPromptId() %>_<%=loopCount%>" value="<%=promptIdVb.getSelectedValue1().getField1()%>" name="<%=promptIdVb.getPromptId()%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" type="hidden" autocomplete="off">
					<%}%>
					<div class="reptPromtRow"><div id="labelTxt1" style="display:none" class="rptPromtLabel"><%=promptIdVb.getPromptString()%> : </div><div id="bx1"><input class="<%=promptIdVb.getPromptId() %>_<%=loopCount%>" id="<%=promptIdVb.getPromptId()%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" name="<%=promptIdVb.getPromptId()%>"  class=" x-form-text x-form-field" type="hidden" value="<%=promptIdVb.getSelectedValue1().getField1()%>" size="20" maxlength=27 autocomplete="off" style="width: 211px;"></div></div>
					
				<%}else if("HIDDEN".equalsIgnoreCase(promptIdVb.getPromptType())){%>
					<%if((prompts.size()== 2 && treeFlag == 1)||(prompts.size()== 1 && treeFlag == 0)) {%>
						<script>
							$('#rept_bottom_right,#seperator').hide();
						</script>
					<%}%>
					<input class="<%=promptIdVb.getPromptId() %>_<%=loopCount%>" id="<%=promptIdVb.getPromptId()%>"  name="<%=promptIdVb.getPromptId()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  data-promptposition="<%=promptIdVb.getPromptPosition()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" type="hidden" autocomplete="off">
				<%}else if("CALENDAR".equalsIgnoreCase(promptIdVb.getPromptType())){%>
						<div class="reptPromtRow"><div id="labelTxt"  class="rptPromtLabel"><%=promptIdVb.getPromptString()%> : </div><div id="bx1">
						<input data-loopcount="<%=loopCount%>" data-promptstring="<%=promptIdVb.getPromptString()%>" 
						data-promptposition="<%=promptIdVb.getPromptPosition()%>"  data-promptscript="<%=promptIdVb.getPromptScript()%>" 
						data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" 
						data-prompttype="<%=promptIdVb.getPromptType()%>"
						id="<%=promptIdVb.getPromptId() %>_<%=loopCount%>" name="<%=promptIdVb.getPromptId() %>_<%=loopCount%>" value="" onchange="chkEnableOk();" onblur="chkEnableOk();"  
							 class=" x-form-text x-form-field <%=promptIdVb.getPromptId() %>_<%=loopCount%>" type="text" 
							 size="20" maxlength=11 autocomplete="off" style="width: 211px; ">
							 </div></div>
						<script>
							$("#<%=promptIdVb.getPromptId()%>_<%=loopCount%>").datepick({
					  			dateFormat: 'dd-M-yyyy',
					  			minDate: new Date("<%=promptIdVb.getSelectedValue1().getField1()%>"),
					  			maxDate: new Date("<%=promptIdVb.getSelectedValue1().getField2()%>"),
					        });
						</script>
				<%} else if("MAGNIFIER".equalsIgnoreCase(promptIdVb.getPromptType())){ %>
						 <div class="reptPromtRow" id="<%=promptIdVb.getPromptPosition()%>"><div id="lbl2" class="rptPromtLabel <%=promptIdVb.getPromptId()%>_<%=loopCount%>Lbl"><%=promptIdVb.getPromptString()%> : </div>
							 <div id="bx1">
							 		<%-- <input data-type='<%=promptIdVb.getPromptType()%>' id="<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>"  class=" x-form-text x-form-field <%=promptIdVb.getPromptId() %>_<%=loopCount%>" onchange="chkEnableOk();" onblur="chkEnableOk();" type="text" style="width: 211px;"> --%>
							<input data-loopcount="<%=loopCount%>" data-promptstring="<%=promptIdVb.getPromptString()%>" 
								data-promptposition="<%=promptIdVb.getPromptPosition()%>"  data-promptscript="<%=promptIdVb.getPromptScript()%>" 
								data-promptsortorder="<%=promptIdVb.getSortStr()%>" data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" 
								data-prompttype="<%=promptIdVb.getPromptType()%>"
								id="<%=promptIdVb.getPromptId() %>_<%=loopCount%>" name="<%=promptIdVb.getPromptId() %>_<%=loopCount%>" value="" onchange="chkEnableOk();" onblur="chkEnableOk();"  
							 class=" x-form-text x-form-field <%=promptIdVb.getPromptId() %>_<%=loopCount%>" type="text" 
							 size="20" maxlength=11 autocomplete="off" style="width: 211px; ">							 		
							 		<img src="images/nav_screen_23.png" id="imgMag" class="magimg" onclick="fngetMagData('<%=promptIdVb.getPromptId()%>',<%=loopCount%>, '<%=promptIdVb.getPromptString()%>');" />
							 		
							 		<div class="<%=loopCount%>table<%=promptIdVb.getPromptId()%>" data-displayCol="<%=promptIdVb.getPromptString()%>"  style='display:none;'>
								 		<table id='promptTbl' cellpadding="0" cellspacing="0" border="1">
								 			<tbody>
									 			<% int d=0;
									 				for(PromptTreeVb promptId:promptData.get(loopCount)) {
									 				d=d+1;
									 				%>
										 			<tr>
										 				<td onclick="fnSelect(this)" data-id="<%=promptId.getField1()%>"><%=promptId.getField2()%></td>
										 			</tr>
									 			<%}%>
								 			</tbody>
								 		</table>
							 		</div>
							</div>
						</div>						
				<%}%>
		<%}%>
		</div>
	<%}%>
</div>

	<div id="rept_footer" align="center" onmouseover="chkEnableOk();" onmouseout="chkEnableOk()">
	
	<table>
		<tr>
			<td style="padding-right:15px"><a href="#" title="<message:message code="ok" />" id="ok" onClick="fnOkClick();" class="button approve" ><message:message code="ok" /></a></td>
			<td style="padding-left:15px"><a href="#" title="<message:message code="cancel" />" id="cancel" class="button reject"><message:message code="cancel" /></a></td>
		</tr>
	</table>

  </div>
<style type="text/css">
.datepick-popup {
    z-index: 9999 !important;
}
</style>  
</form>

<script>
function fngetMagData(prID, seq, promptDescription){
	$('#magPromptId').attr('data-seq',seq);
	$('#magPromptId').val(prID);
	$('.slidingDivreview .midCol1').html("<div class='sidebar-widget mb0'><h6 class='mb0 queryTit'>"+$('.'+seq+'table'+prID).attr('data-displayCol')+"</h6></div><div id='query1' class='tabContentTable' style='display: block;'>"+$('.'+seq+'table'+prID).html()+"</div>");
	$('.slidingDivreview .midCol2').html("<div class='sidebar-widget mb0'><h6 class='mb0 queryTit'>"+promptDescription+" :  Selection</h6></div><div id='query2' class='tabContentTable' style='display: block;'><table><tbody></tbody></table></div>");
	//$('.slidingDivreview .midCol2').html("<div class='sidebar-widget mb0'><h6 class='mb0 queryTit'>Selection</h6></div><div id='query2' class='tabContentTable' style='display: block;'><table><tbody></tbody></table></div>");
	
	$('#lightcontentQueryPropmtPop').append('<div id="commonOverlay" style="z-index:52 !important;"></div>');
	$('#lightcontentMagreview').fadeIn("fast");
	
	var height = $('.slidingDivQueryPromptPop').height();
	//$('#lightcontentreview').height($('.slidingDivQueryPromptPop').height());
	//$('#lightcontentreview .slidingDivreview').outerHeight($('#lightcontentreview').height()-$('#lightcontentreview .wowwindow-controlbar').height());
	//$('#lightcontentreview .slidingDivreview').outerHeight(410);
	
	$('#lightcontentMagreview .wowwindow-title').html($('.'+prID+seq+'Lbl').html());
	
	var cHeight=$('.slidingDivreview .confirmTable').height();
	if(($('.slidingDivreview').height()-cHeight)<500){
		$('.Column').height($('.slidingDivreview').height()-cHeight);
	}else{
		$('.Column').height(450);
	}
	if(($('.midCol1').height()-$('.sidebar-widget').height())<500){
 		$('.midCol1 #query1').height($('.midCol1').height()-$('.sidebar-widget').height()-10);
		$('.midCol2 #query2').height($('.midCol1').height()-$('.sidebar-widget').height()-10); 
	}else{
		$('.midCol1 #query1').height(400);
		$('.midCol2 #query2').height(400);
	}	
	$('.midCol1').width('272px');
	$('.midCol2').css('width','calc(100% - 349px)');
	
	
	var existingColID = new Array();
	 	existingColID =$('.'+prID+'_'+seq).val().split(",");
		for(var e=0; e<existingColID.length; e++){
			$(".tabContentTable #promptTbl tbody tr").each(function(i){
			 	  var d=i+1;
			 	  $(this).attr('id','dynamic'+d);
				  $(this).find('td').attr('id','dynamic'+d);
				  if(existingColID[e] == $(this).find('td').attr('data-id')){
				 	 $('#query2 table tbody').append('<tr><td data-id='+existingColID[e]+'>'+$(this).find('td').html()+'</td><td><img src="images/reject.png" onclick="fnremove('+(d)+')"/ style="cursor:pointer;"></td></tr>');
				  }
			 });
		}
		if(existingColID.length==0 || existingColID.length=="0"){
			$(".tabContentTable #promptTbl tbody tr").each(function(i){
				var d=i+1;
				$(this).attr('id','dynamic'+d);
				$(this).find('td').attr('id','dynamic'+d);
			});
		}
		$('#lightcontentMagreview .wowwindow-title').html($('.'+seq+prID+'Lbl').html());

		if($('#lightcontentMagreview div#query2.tabContentTable > table  tbody > tr').length > 0){
				$('#lightcontentMagreview div.confirmTable  table  tbody  tr  td #magOk').removeClass('disabled');
				$('#lightcontentMagreview div.confirmTable  table  tbody  tr  td #magOk').removeAttr('disabled');
		 }else{
			 $('#lightcontentMagreview div.confirmTable  table  tbody  tr  td #magOk').addClass('disabled');
			 $('#lightcontentMagreview div.confirmTable  table  tbody  tr  td #magOk').attr('disabled');

		 }
}
	var gridCellContent=[];
	var row1val = [];
	var row2val = [];
	var row3val = [];
	var lblWidth = [];
	var lblmaxWdt=0
	var contmaxWdt=0;
	$(document).ready(function(){
		$("#ok").addClass('disabled');
		$('#ok').attr('disabled', true);
		// for mag ok button
		$("#magOk").addClass('disabled');
		$('#magOk').attr('disabled', true);
		chkEnableOk();
		if ($('.disabled').length > 0){
			$('#ok').attr('disabled', true);
			$("#ok").off("click");
		}else{
			$('#ok').attr('disabled', false);
		}
		$('#cancel').on('click', function (){
			//alert("cancel 1");
			winPrompt.hide(this);
			winPrompt.destroy(); 
			//document.getElementById('hidtxtReporttypeXBRL').value ="";
		});
	});
	fnChosenConfig();
	$( "#lightcontentXBRL" ).draggable({ handle: ".wowwindow-controlbar" });
 	$( "#lightcontentXBRL" ).attr('style','z-index: 99999 !important');
   
 	function lightclose(){ 
		document.getElementById('lightcontentXBRL').style.display='none';
	 	document.getElementById('lightcontentXBRL').style.display='none';
	 	$('.slidingDivSelection').html('');
	 	$('body > #commonOverlay').remove();
	} 
	/*added for prompt misalignment issue on 10/13/2017*/
 	$(window).resize(function(){	
 		setIpWidth();
 	});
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

 	   function fnMagSave(){
 			var colID = new Array();
 			$('#query2 > table > tbody > tr').each(function() {
 				var dataID=$(this).find('td').attr('data-id');
 				colID.push(dataID);
 			});	
 			var id=$('#magPromptId').val();
 			var seq=$('#magPromptId').attr('data-seq');
 			$('.'+id+'_'+seq).val(colID);
 			fnMagClose();
 		}

 		function fnMagClose(){
 			$('#lightcontentMagreview').fadeOut('fast');
 			$('.slidingDivreview .midCol1').html('');
 			$('.slidingDivreview .midCol2').html('');
 			if($('#lightcontentQueryPropmtPop > #commonOverlay').length>0) {
 				$('#lightcontentQueryPropmtPop #commonOverlay').remove();
 			}
 		}
 		function fnSelect(obj){
 			var objId= $(obj).attr('id');
 			var dataname=$('.tabContentTable #promptTbl tbody > tr#'+objId).attr('data-name');
 			if(dataname == "selected"){
 				$('.tabContentTable #promptTbl tbody > tr#'+objId).removeAttr('style');
 				$('.tabContentTable #promptTbl tbody > tr#'+objId).attr('data-name','');
 			}else{
 				$('.tabContentTable #promptTbl tbody > tr#'+objId).css('background-color','rgb(41, 171, 225)');
 				$('.tabContentTable #promptTbl tbody > tr#'+objId).attr('data-name','selected');
 			}
 		}
 		function lightcloseQueryPromptPop($this){
 			$($this).parents(".white_overlaycontentQuery").fadeOut("fast");
 			$('body > #commonOverlay').remove();
 		}

 		function fnConfirmSelected(){
 			var colID = new Array();
 			$('#query2 table tbody > tr').each(function(){
 				colID.push($(this).find('td:first-child').text());
 			});
 			$('.tabContentTable > table > tbody > tr').each(function(i) {
 				var dataname=$(this).attr('data-name');
 				var exists=$(this).find('td').html();
 				var tmpCheck = colID.indexOf(exists);
 					if(tmpCheck == '-1'){
 						if(dataname == "selected"){
 							var colName=$(this).find('td').text();
 							var colDataAtt=$(this).find('td').attr('data-id');
 							$('#query2 table tbody').append('<tr><td data-id='+colDataAtt+'>'+colName+'</td><td><img src="images/reject.png" onclick="fnremove()" title="Remove" style="cursor:pointer;"></td></tr>');
 							$('#query2 table tbody').find('tr').removeAttr('onClick');
 							$('#query2 table tbody').find('tr').attr('data-name','');
 						}
 					}
 			});
 			
 			$('#query2 table tbody > tr').each(function(i){
 			    var d=i+1;
 			    $(this).attr('id','remove'+d+'');
 				$(this).find('td img').attr('onclick','fnremove('+d+')');
 			});
 			$('.tabContentTable > table > tbody > tr').each(function() {
 				var dataname=$(this).attr('data-name');
 				if(dataname == "selected"){
 					$(this).attr('data-name','');
 					$(this).removeAttr('style');
 				}
 			});
 			if($('div.confirmTable  table  tbody  tr  td').length > 0){
 				$('div.confirmTable  table  tbody  tr  td #magOk').removeClass('disabled');
 				$('div.confirmTable  table  tbody  tr  td #magOk').removeAttr('disabled');
 			}	
 		}
 		function fnremove(i){
 			$('#remove'+i).remove();
 			$('#query2 table tbody > tr').each(function(i){
 			    var d=i+1;
 			    $(this).attr('id','remove'+d+'');
 				$(this).find('td img').attr('onclick','fnremove('+d+')');
 			});
 			if($('div#query2.tabContentTable > table  tbody > tr').length == 0){
                  if($('div.confirmTable  table  tbody  tr  td').length > 0){
                	  $('div.confirmTable  table  tbody  tr  td #magOk').addClass('disabled');
                	  $('div.confirmTable  table  tbody  tr  td #magOk').attr('disabled', true);
                      }

 	 			}
 		}
 		$('#reportType').val('<%=reportsWriterVb.getReportType()%>');
</script>
