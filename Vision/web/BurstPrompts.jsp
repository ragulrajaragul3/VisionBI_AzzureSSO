<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="org.apache.commons.lang.Validate"%>
<%@page import="com.vision.vb.PromptTreeVb"%>
<%@page import="com.vision.vb.PromptIdsVb"%>
<%@page import="com.vision.vb.BurstFlagVb"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.ScheduleReportVb"%>
<%@page import="com.vision.util.CommonUtils"%>

<%	/* JSP Variables Initialisation */ 
	BurstFlagVb burstFlagVb = null;
	ExceptionCode exceptionCode = null;
	List<PromptIdsVb> prompts = null;
	ScheduleReportVb scheduleReportVb = null;
	String strResult = "";
  	String strSeverity = "S";
  	String actionType = "Clear";
	List<List<PromptTreeVb>> promptData = null;
	if (request.getAttribute("BurstpromptsPageLoadValues") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("BurstpromptsPageLoadValues");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));
		}
			
		/* scheduleReportVb = (ScheduleReportVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType(); */
		burstFlagVb = (BurstFlagVb)exceptionCode.getOtherInfo();
		prompts = (ArrayList)exceptionCode.getRequest();
		promptData = (ArrayList)exceptionCode.getResponse();
	}
	StringBuffer htmlData = new StringBuffer();
	int loopCount=0;
	int treeFlag=0;
	boolean resultsReceived = false;
	VisionUsersVb visionUsersVb = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");	
	
%>
<script>
actionType = '<%=actionType%>';
actionSeverity = '<%=strSeverity%>';
</script>
<%!
private StringBuffer constructTreeData(List<PromptTreeVb> vObjects, StringBuffer htmlData, PromptIdsVb promptIdsVb){
	htmlData.append("<ul>");
	for (int Ctr = 0; Ctr < vObjects.size(); Ctr++){
			PromptTreeVb dataObject = (PromptTreeVb) vObjects.get(Ctr);
		    if (dataObject.getChildren() != null && dataObject.getChildren().size() > 0){
		    	htmlData.append("<li class='folder' data-field1='" + dataObject.getField1()+"' data-promptid='"+promptIdsVb.getPromptId()+"'>").append(dataObject.getField2());
		    	constructTreeData(dataObject.getChildren(),htmlData, promptIdsVb);
		    }else{
		    	htmlData.append("<li data-field1='"+ dataObject.getField1()+"' data-promptid='"+promptIdsVb.getPromptId()+"'>").append(dataObject.getField2());
		    }
		    htmlData.append("</li>");
	}
	htmlData.append("</ul>");
	return htmlData;
}
%>
<style type="text/css">
#scalingFactorTable{
	margin-top:1px;
}
#bx1,#bx2{
	float:left;
	width:60%;
	margin-top:10px;
}
.rptPromtLabel{
	float:left;
	width:30%;
	margin-top:10px;
}
.reptPromtRow{
	float:left;
	width:100%;
}
</style>
<script type="text/javascript">
<!--
var prompts = new Array();
var selectedIndex = document.getElementById('txtPromptSelectedIndex').value;
(function($) {
	var promptValue1Vl="";
	var promptValue2Vl="";
	var promptValue3Vl="";
	var promptValue4Vl="";
	var promptValue5Vl="";
	var promptValue6Vl="";

	var promptValue1DescVl="";
	var promptValue2DescVl="";
	var promptValue3DescVl="";
	var promptValue4DescVl="";
	var promptValue5DescVl="";
	var promptValue6DescVl="";

	if(document.getElementById('hiddtxtpromptValueOne'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueOne'+selectedIndex).value != null && document.getElementById('hiddtxtpromptValueOneDesc'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueOneDesc'+selectedIndex).value != null)
	  {
		promptValue1Vl = document.getElementById('hiddtxtpromptValueOne'+selectedIndex).value;
		promptValue1DescVl = document.getElementById('hiddtxtpromptValueOneDesc'+selectedIndex).value;
	  }else{
		promptValue1Vl="";
		promptValue1DescVl="";
	 }

	if(document.getElementById('hiddtxtpromptValueTwo'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueTwo'+selectedIndex).value != null && document.getElementById('hiddtxtpromptValueTwoDesc'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueTwoDesc'+selectedIndex).value != null)
	  {
		promptValue2Vl = document.getElementById('hiddtxtpromptValueTwo'+selectedIndex).value;
		promptValue2DescVl = document.getElementById('hiddtxtpromptValueTwoDesc'+selectedIndex).value;
	  }else{
		promptValue2Vl="";
		promptValue2DescVl="";
	 }	
	if(document.getElementById('hiddtxtpromptValueThree'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueThree'+selectedIndex).value != null && document.getElementById('hiddtxtpromptValueThreeDesc'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueThreeDesc'+selectedIndex).value != null)
	  {
		promptValue3Vl = document.getElementById('hiddtxtpromptValueThree'+selectedIndex).value;
		promptValue3DescVl = document.getElementById('hiddtxtpromptValueThreeDesc'+selectedIndex).value;
	  }else{
		promptValue3Vl="";
		promptValue3DescVl="";
	 }	
	if(document.getElementById('hiddtxtpromptValueFour'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueFour'+selectedIndex).value != null && document.getElementById('hiddtxtpromptValueFourDesc'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueFourDesc'+selectedIndex).value != null)
	  {
		promptValue4Vl = document.getElementById('hiddtxtpromptValueFour'+selectedIndex).value;
		promptValue4DescVl = document.getElementById('hiddtxtpromptValueFourDesc'+selectedIndex).value;
	  }else{
		promptValue4Vl="";
		promptValue4DescVl="";
	 }	
	if(document.getElementById('hiddtxtpromptValueFive'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueFive'+selectedIndex).value != null && document.getElementById('hiddtxtpromptValueFiveDesc'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueFiveDesc'+selectedIndex).value != null)
	  {
		promptValue5Vl = document.getElementById('hiddtxtpromptValueFive'+selectedIndex).value;
		promptValue5DescVl = document.getElementById('hiddtxtpromptValueFiveDesc'+selectedIndex).value;
	  }else{
		promptValue5Vl="";
		promptValue5DescVl="";
	 }
	if(document.getElementById('hiddtxtpromptValueSix'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueSix'+selectedIndex).value != null && document.getElementById('hiddtxtpromptValueSixDesc'+selectedIndex).value != "" && document.getElementById('hiddtxtpromptValueSixDesc'+selectedIndex).value != null)
	  {
		promptValue6Vl = document.getElementById('hiddtxtpromptValueSix'+selectedIndex).value;
		promptValue6DescVl = document.getElementById('hiddtxtpromptValueSixDesc'+selectedIndex).value;
	  }else{
		promptValue6Vl="";
		promptValue6DescVl="";
	 }  
	 
	   var PromptCount = 0; 
 $.widget( "custom.combobox", {
			_create: function() {
					this.wrapper = $( "<span>" ).addClass( "custom-combobox" ).insertAfter( this.element );
					this.element.hide();
					this._createAutocomplete();
					this._createShowAllButton();
			},
			_createAutocomplete: function() {
					PromptCount += 1;
					var selected = this.element.children( ":selected" );
					value = selected.val() ? selected.text() : "";
					disabled2=$(this.element).prop('disabled') ? "disabled" : "nothing";
					this.input = $("<input id='input_"+$(this.element).attr('id')+"'>" )
								.appendTo( this.wrapper )
								.val( value )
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

						        document.getElementById('hiddtxtPromptCount').value = PromptCount;
						        var thisId = this.input.attr('id');
						      <%if(prompts != null && prompts.size() > 0 && "COMBO".equalsIgnoreCase(prompts.get(0).getPromptType())){ %>
						        if(promptValue1Vl != "" || promptValue2Vl != "" || promptValue3Vl != "" ||promptValue4Vl != "" ||promptValue5Vl != "" || promptValue6Vl != "")
							     {	
								     if(PromptCount =="1"){
									      if(promptValue1Vl){
											  this.input.val(promptValue1DescVl);
										  }
									  }else if(PromptCount =="2"){
										 if(promptValue1Vl){
											  this.input.val(promptValue1DescVl);
										 }
										 if(promptValue2Vl){ 
											 this.input.val(promptValue2DescVl);									 
										 }
									  }else if(PromptCount =="3"){
										  if(promptValue1Vl){
											 this.input.val(promptValue1DescVl);
										 }
										 if(promptValue2Vl){ 
											 this.input.val(promptValue2DescVl);									 
										 }
										 if(promptValue3Vl){
											 this.input.val(promptValue3DescVl); 
										 }
									  }else if(PromptCount =="4"){
										  if(promptValue1Vl){
												 this.input.val(promptValue1DescVl);
											 }
											 if(promptValue2Vl){ 
												 this.input.val(promptValue2DescVl);									 
											 }
											 if(promptValue3Vl){
												 this.input.val(promptValue3DescVl); 
											 }
											 if(promptValue4Vl){
												 this.input.val(promptValue4DescVl); 
											 } 
									  }else if(PromptCount =="5"){
											 if(promptValue1Vl){
											  this.input.val(promptValue1DescVl);
											 }
											 if(promptValue2Vl){ 
												 this.input.val(promptValue2DescVl);									 
											 }
											 if(promptValue3Vl){
												 this.input.val(promptValue3DescVl); 
											 }
											 if(promptValue4Vl){
												 this.input.val(promptValue4DescVl); 
											 }
											 if(promptValue5Vl){
												 this.input.val(promptValue5DescVl); 
											 }
											 
									 }else{
										 if(promptValue1Vl){
											  this.input.val(promptValue1DescVl);
											 }
											 if(promptValue2Vl){ 
												 this.input.val(promptValue2DescVl);									 
											 }
											 if(promptValue3Vl){
												 this.input.val(promptValue3DescVl); 
											 }
											 if(promptValue4Vl){
												 this.input.val(promptValue4DescVl); 
											 }
											 if(promptValue5Vl){
												 this.input.val(promptValue5DescVl); 
											 }
											 if(promptValue6Vl){
												 this.input.val(promptValue6DescVl); 
											 }
									 }	 
								     
						        }
						      <%}%>
						      <%if(prompts != null && prompts.size() > 0 && "TREE".equalsIgnoreCase(prompts.get(0).getPromptType())){ %>
						      if(promptValue2Vl != "" || promptValue3Vl != "" ||promptValue4Vl != "" ||promptValue5Vl != "" || promptValue6Vl != "")
							     {		
								     if(PromptCount =="1"){
									      if(promptValue2Vl){
											  this.input.val(promptValue2DescVl);
										  }
									  }else if(PromptCount =="2"){
										 if(promptValue2Vl){
											  this.input.val(promptValue2DescVl);
										 }
										 if(promptValue3Vl){ 
											 this.input.val(promptValue3DescVl);									 
										 }
									  }else if(PromptCount =="3"){
										  if(promptValue2Vl){
											 this.input.val(promptValue2DescVl);
										 }
										 if(promptValue3Vl){ 
											 this.input.val(promptValue3DescVl);									 
										 }
										 if(promptValue4Vl){
											 this.input.val(promptValue4DescVl); 
										 }
									  }else if(PromptCount =="4"){
											 if(promptValue2Vl){
											  this.input.val(promptValue2DescVl);
											 }
											 if(promptValue3Vl){ 
												 this.input.val(promptValue3DescVl);									 
											 }
											 if(promptValue4Vl){
												 this.input.val(promptValue4DescVl); 
											 }
											 if(promptValue5Vl){
												 this.input.val(promptValue5DescVl); 
											 }
									 } else{
										 if(promptValue2Vl){
											  this.input.val(promptValue2DescVl);
											 }
											 if(promptValue3Vl){ 
												 this.input.val(promptValue3DescVl);									 
											 }
											 if(promptValue4Vl){
												 this.input.val(promptValue4DescVl); 
											 }
											 if(promptValue5Vl){
												 this.input.val(promptValue5DescVl); 
											 }
											 if(promptValue6Vl){
												 this.input.val(promptValue6DescVl); 
											 }

										 }
								     
						        }      

						      <%}%>
						      <%if(prompts != null && prompts.size() > 0 && "TEXT".equalsIgnoreCase(prompts.get(1).getPromptType())){ %>
						      if(promptValue2Vl != "" || promptValue3Vl != "" ||promptValue4Vl != "" ||promptValue5Vl != "" || promptValue6Vl != "")
						      {	
								     if(PromptCount =="1"){
									      if(promptValue3Vl){
											  this.input.val(promptValue3DescVl);
										  }
									  }else if(PromptCount =="2"){
										 if(promptValue3Vl){
											  this.input.val(promptValue3DescVl);
										 }
										 if(promptValue4Vl){ 
											 this.input.val(promptValue4DescVl);									 
										 }
									  }else if(PromptCount =="3"){
										  if(promptValue3Vl){
											 this.input.val(promptValue3DescVl);
										 }
										 if(promptValue4Vl){ 
											 this.input.val(promptValue4DescVl);									 
										 }
										 if(promptValue5Vl){
											 this.input.val(promptValue5DescVl); 
										 }
									   } else{
										 if(promptValue3Vl){
											  this.input.val(promptValue3DescVl);
											 }
											 if(promptValue4Vl){ 
												 this.input.val(promptValue4DescVl);									 
											 }
											 if(promptValue5Vl){
												 this.input.val(promptValue5DescVl); 
											 }
											 if(promptValue6Vl){
												 this.input.val(promptValue6DescVl); 
											 }

										 }
								     
						        }      

						      <%}%>
						      						      	      
						      	      						      
							      
							         									 
				},
				_createShowAllButton: function() {
					var input = this.input;
					wasOpen = false;
					$( "<a id='button_"+$(this.element).attr('id')+"'>" )
															.attr( "tabIndex", -1 )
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
		});
 
	})( jQuery );
//-->
</script>

<%if(exceptionCode.getErrorCode() !=1){
  	strResult = exceptionCode.getErrorMsg();
	strResult = strResult.replace("'", "");
	strResult = strResult.replace('"', ' ');
	strResult = strResult.replaceAll("  ", "");
	strResult = strResult.trim();
	if(strResult.indexOf(" ORA-")>0)
		strResult = strResult.substring(0, strResult.indexOf(" ORA-"));
%>
	<%if(exceptionCode.getErrorCode()==20){%>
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
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				</script>
 <%}%>
<form id="promptForm">
<div id="rept_top" align="right">

<input type="hidden" name="htxtnewflagPrompt" id="htxtnewflagPrompt" value="">
<input type="hidden" id="htxtRowIndex" name="htxtRowIndex" value="">
<input type="hidden" id="htxtPromptType" name="htxtPromptType" value="">
<%-- <table id="scalingFactorTable" border="0">
 	<tr>
  			<td nowrap><message:message code="scalingfactor" /> :</td>
		<td>
		<select id="scalingFactor" class='chosen-select' style="width:100px;">
		<option value="1">1</option>
		<option value="1000">1,000</option>
		<option value="1000000">1,000,000</option>
		</select>
		</td>
</tr>
</table> --%>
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
					  dependentPromptId:'<%=promptIdsVb.getDependentPromptId() == null ?"":promptIdsVb.getDependentPromptId()%>',
					  promptType:'<%=promptIdsVb.getPromptType()%>'
					};
		</script>	
				  <div id="rept_bottom_left">
				  <div id="popup_tree_header">
				  <div id="treePromptDesc"><%=promptIdsVb.getPromptString()%></div>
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
	   var ScalingFactorVl=document.getElementById('hiddtxtScalingfactor').value;
	    if(ScalingFactorVl=="1"){
	    	$('#scalingFactor option[value="1"]').prop('selected', true);
	    }else if(ScalingFactorVl=="1000"){
	    	$('#scalingFactor option[value="1000"]').prop('selected', true);
	    }else if(ScalingFactorVl=="1000000"){ 
	    	$('#scalingFactor option[value="1000000"]').prop('selected', true);
	    }
	   	    
	 //initiating the tree
	 $("#<%=promptIdsVb.getPromptId()%>").fancytree({
		    selectMode:1,
	     activate: function(event,data){treePromptClickHandler(event, data);
	     data.node.setSelected(true)}
	 });

	
 });
 var treePrompt = $("#<%=promptIdsVb.getPromptId()%>").fancytree("getTree");
 $(".reptPromtRow > #bx1 > input").blur(function(){
	 /*Refresh Combo box data*/
	 var promptsTemp = "";
	  chkEnableOk();
	  var node = $("#<%=promptIdsVb.getPromptId()%>").fancytree("getActiveNode");
	 if(node != null && node != "null"){ 
	  var data = node.data;
	   promptsTemp = getDependentPrompts(node.data.promptid);
	   for(var i=0;i<promptsTemp.length;i++){
		    if(promptsTemp[i].promptId=='PR050'){
		     if($('#textInputTCmb').val().length >=4){
		      var field1 = node.data.field1 +"!|#"+ $('#textInputTCmb').val();
		      pr050TextInputHandler(promptsTemp[i],field1);
		     }
		    }else if(promptsTemp[i].promptType=='COMBO'){
		    	 if(ajx_req1){
		 		  	ajx_req1.abort();
		 	   	}
		 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
		      url: 'ComboPromptData.html',
		         type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		         async:false,
		         data: { promptId: promptsTemp[i].promptId, promptScript: promptsTemp[i].promptScript, field1:node.data.field1},
		         beforeSend:function(){showProgressBar();},
		         complete:function(){hideProgressBar();},
		         success: function(output1) {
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
	} // data is not null
	/*Refresh Combo box data*/    
		var ElementID = this.id;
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
					/*restring comma separator for TEXT type*/
					if(promptsTemp[i].promptType =="TEXT"){
					  TextVal = $(".reptPromtRow > #bx1 > input#"+ElementID+"").val((TextVal));
					}else{
					  TextVal = $(".reptPromtRow > #bx1 > input#"+ElementID+"").val(toUSD(TextVal));
					}
			      /*restring comma separator for TEXT type*/
				}
			 }
		 }

	});
 //for expand function of tree
 $("#expandPromptTree").on('click', function (e) {
     e.preventDefault();
     // Expand all tree nodes
     treePrompt.visit(function (node) {
         node.setExpanded(true);
     });
 });
 //for collapse function of a tree
 $("#collapsePromptTree").on('click', function (e) {
     e.preventDefault();
     // Expand all tree nodes
     treePrompt.visit(function (node) {
         node.setExpanded(false);
     });
 });
 function pr050TextInputHandler(promptsTemp,field1){
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
			url: 'ComboPromptData.html',
	 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 		 	async:false,
	 		 	data: { promptId: promptsTemp.promptId, promptScript: promptsTemp.promptScript, field1:field1},
	 		 	beforeSend:function(){showProgressBar();},
	 		 	complete:function(){hideProgressBar();},
	 		 	success: function(output1) {
		  			if(output1!="" && output1!="0"){
		  				 sessionStorage.setItem("popup",output1);
		  				$("#"+promptsTemp.promptId+"").empty();		 
		  			 	$("#"+promptsTemp.promptId+"").append(output1);
		  			 	$("#"+promptsTemp.promptId+"").removeAttr("disabled");
		  			 	$("#input_"+promptsTemp.promptId+"").removeAttr("disabled");
		  			 	$("#button_"+promptsTemp.promptId+"").removeAttr("disabled");
		  			 	$("#button_"+promptsTemp.promptId+"").removeClass("ui-button-disabled ui-state-disabled");
		  			}else{
		  				  //$('#rept_popup').html('<p style="padding:5px;color:red;">No Records Found.</p>');
		  			}
	 		 	}
	 		});
 }	 
 function treePromptClickHandler(event,data){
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
				queryString=queryString+'&countryId'+countryLeBook;
				 if(ajx_req1){
					  	ajx_req1.abort();
				   	}
				    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
					url: 'BusinessPromptData.html?'+queryString,
			 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 		 	async:false,
			 		 	data: { countryId:countryLeBook},
			 		 	beforeSend:function(){showProgressBar();},
			 		 	complete:function(){hideProgressBar();},
			 		 	success: function(output1) {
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
	 	 
	var promptsTemp = "";
	var dblPromptID1 = "";
	var dblPromptID2 = "";
	chkEnableOk();
	promptsTemp = getDependentPrompts(data.node.data.promptid);
	for(var i=0;i<promptsTemp.length;i++){
		if(promptsTemp[i].promptId=='PR050'){
			if($('#textInputTCmb').val().length >=4){
				var field1 = data.node.data.field1 +"!|#"+ $('#textInputTCmb').val();
				consp;e.log("field1"+ field1);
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
						 if(ajx_req1){
							  	ajx_req1.abort();
						   	}
						    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
							url: 'ComboPromptData.html',
					 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
					 		 	async:false,
					 		 	data: { promptId: promptsTemp[i].promptId, promptScript: promptsTemp[i].promptScript, field1:dblPromptValue1, field2:dblPromptValue2},
					 		 	beforeSend:function(){showProgressBar();},
					 		 	complete:function(){hideProgressBar();},
					 		 	success: function(output1) {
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
					 if(ajx_req1){
						  	ajx_req1.abort();
					   	}
					    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({ 
				url: 'ComboPromptData.html',
		 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 		 	async:false,
		 		 	data: { promptId: promptsTemp[i].promptId, promptScript: promptsTemp[i].promptScript, field1:data.node.data.field1},
		 		 	beforeSend:function(){showProgressBar();},
		 		 	complete:function(){hideProgressBar();},
		 		 	success: function(output1) {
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
<%if( prompts != null &&( (prompts.size()>1 && treeFlag == 1) || (prompts.size()> 0 && treeFlag == 0)) ){%>
<div id="seperator" class="borderHalfSize"></div>
<div id="rept_bottom_right">
<%for(;loopCount<prompts.size();loopCount++){ 
		PromptIdsVb promptIdVb = prompts.get(loopCount);
		%>
<script type="text/javascript">
<!--
prompts[<%=loopCount%>] = {
promptId:'<%=promptIdVb.getPromptId()%>',
promptScript:'<%=promptIdVb.getPromptScript()%>',
dependentPromptId:'<%=promptIdVb.getDependentPromptId() == null ?"":promptIdVb.getDependentPromptId()%>',
promptType:'<%=promptIdVb.getPromptType()%>'};
//-->
</script>
<%if("PR050".equalsIgnoreCase(promptIdVb.getPromptId())){ %>
<%--  <div class="reptPromtRow"><div id="lbl1" class="rptPromtLabel"><message:message code="customerId" />/<message:message code="name" /> : </div><div id="bx1"><input id="textInputTCmb" name="textInputTCmb" onblur="txtCIdFocusOutEventHandler(event, this);" onkeypress="txtCIdChangeEventHandler(event, this)" onchange="chkEnableOk();"  class=" x-form-text x-form-field" type="text" size="20" maxlength=30 autocomplete="off" style="width: 270px;"></div></div>
 --%> 
 <div class="reptPromtRow"><div id="lbl2" class="rptPromtLabel"><%=promptIdVb.getPromptString()%> : </div>
 <div id="bx2">
 			<%if(promptIdVb.getDependentPromptId()!= null ){ %>
	       	<select name="<%=promptIdVb.getPromptId() %>" id="<%=promptIdVb.getPromptId()%>" data-promptscript="<%=promptIdVb.getPromptScript()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" onchange="chkEnableOk();" onblur="chkEnableOk();comboCIdFocusOutEventHandler(event, this);" style="width:270px;" disabled="disabled">
	       	<%if(ValidationUtil.isValid(promptIdVb.getFilterStr())){
	       		String[] filterStringParts = promptIdVb.getFilterStr().split("!\\|#");
	       		if(filterStringParts.length > 1 ){%>
	       			<option value="-1"><message:message code="select" /></option>
			  		<option selected="selected" value="<%=filterStringParts[0]%>"><%=filterStringParts[1]%></option> 
	       		<%}else{%>
	       			<option selected="selected" value="<%=filterStringParts[0]%>" ><%=filterStringParts[0]%></option> 
	       		<%}}else{%><option selected="selected" value="-1"><message:message code="select" /></option><% }%>
	       		</select>
	       	<%}else{ %>
	       		<select name="<%=promptIdVb.getPromptId() %>" id="<%=promptIdVb.getPromptId() %>" data-promptstring="<%=promptIdVb.getPromptString()%>" style="width:270px;">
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
	        		$(this).combobox();
	        		
	        	});	
	        	
		        var comboEl = "<%=promptIdVb.getPromptId()%>";
		        $(function() {
		        $("#"+comboEl+">option:eq(1)").attr('selected', true);
				 $("#" + comboEl).combobox();
		        }); 
	        });
	
	       </script>
 			</div>
 			</div>

<script type="text/javascript">

</script>
<%}else if("COMBO".equalsIgnoreCase(promptIdVb.getPromptType())){%>
<div class="reptPromtRow"><div id="lbl2" class="rptPromtLabel"><%=promptIdVb.getPromptString()%> : </div>
 <div id="bx2">
	       <%if(promptIdVb.getDependentPromptId()!= null ){ %>
	       		<select name="<%=promptIdVb.getPromptId() %>" id="<%=promptIdVb.getPromptId() %>" data-promptstring="<%=promptIdVb.getPromptString()%>" onblur="chkEnableOk(); comboCIdFocusOutEventHandler(event, this);"  onchange="chkEnableOk();  comboCIdFocusOutEventHandler(event, this);"  style="width:270px;" disabled="disabled">
	       		<%if(ValidationUtil.isValid(promptIdVb.getFilterStr())){
	       			String[] filterStringParts = promptIdVb.getFilterStr().split("!\\|#");
	       			if(filterStringParts.length > 1 ){%>
	       			<option value="-1"><message:message code="select" /></option>
			  		<option selected="selected" value="<%=filterStringParts[0]%>"><%=filterStringParts[1]%></option> 
	       		<%}else{%>
	       			<option selected="selected" value="<%=filterStringParts[0]%>" ><%=filterStringParts[0]%></option> 
	       		<%}}else{%><option selected="selected" value="-1"><message:message code="select" /></option><% }%>
	       		 </select>
	       	<%}else{%>
	       		<select name="<%=promptIdVb.getPromptId() %>" id="<%=promptIdVb.getPromptId() %>" data-promptstring="<%=promptIdVb.getPromptString()%>" onblur="chkEnableOk(); comboCIdFocusOutEventHandler(event, this);"  onchange="chkEnableOk(); comboCIdFocusOutEventHandler(event, this);"  style="width:270px;">
	       		<option value="-1"><message:message code="select" /></option>	       		
	       		<%for(PromptTreeVb promptId:promptData.get(loopCount)) {%>       		
	       		 <option value="<%=promptId.getField1()%>"><%=promptId.getField2()%></option>  
	       		<%}%>
	       		</select>
	        <%}%>
	        <script>
	        $(document).ready(function(){
		        var comboEl = "<%=promptIdVb.getPromptId()%>";
		        var promptType= prompts[0].promptType
		        document.getElementById('htxtPromptType').value =promptType;
		        debugger;
		        var PrmtVal1 =  document.getElementById('hiddtxtpromptValueOne'+selectedIndex).value;
		        var PrmtVal2 =  document.getElementById('hiddtxtpromptValueTwo'+selectedIndex).value;
		        var PrmtVal3 =  document.getElementById('hiddtxtpromptValueThree'+selectedIndex).value;
		        var PrmtVal4 =  document.getElementById('hiddtxtpromptValueFour'+selectedIndex).value;
		        var PrmtVal5 =  document.getElementById('hiddtxtpromptValueFive'+selectedIndex).value;
		        var PrmtVal6 =  document.getElementById('hiddtxtpromptValueSix'+selectedIndex).value;

		        var PrmtVal1desc =  document.getElementById('hiddtxtpromptValueOneDesc'+selectedIndex).value;
		        var PrmtVal2desc =  document.getElementById('hiddtxtpromptValueTwoDesc'+selectedIndex).value;
		        var PrmtVal3desc =  document.getElementById('hiddtxtpromptValueThreeDesc'+selectedIndex).value;
		        var PrmtVal4desc =  document.getElementById('hiddtxtpromptValueFourDesc'+selectedIndex).value;
		        var PrmtVal5desc =  document.getElementById('hiddtxtpromptValueFiveDesc'+selectedIndex).value;
		        var PrmtVal6desc =  document.getElementById('hiddtxtpromptValueSixDesc'+selectedIndex).value;
		         
		       if(PrmtVal1==""){ 
                	$('#'+comboEl+' option[value="'+PrmtVal1+'"]').attr('selected', true);
	    		 	 $('#'+comboEl+' option[text="'+PrmtVal1desc+'"]').attr('selected', true);
					 $("#" + comboEl).combobox();
		       }else{
					$('#'+comboEl+' option[value="'+PrmtVal1+'"]').attr('selected', true);
					$('#'+comboEl+' option[text="'+PrmtVal1desc+'"]').attr('selected', true);
					$("#" + comboEl).combobox();
					$("#" + comboEl).trigger("liszt:updated");
			    }		        
		        if(PrmtVal2==""){ 
			        $("#"+comboEl+">option:eq(1)").attr('selected', true);
					 $("#" + comboEl).combobox();
			    }else{
	    		 	 $('#'+comboEl+' option[value="'+PrmtVal2+'"]').attr('selected', true);
	    		 	 $('#'+comboEl+' option[text="'+PrmtVal2desc+'"]').attr('selected', true);
					 $("#" + comboEl).combobox();
					 $("#" + comboEl).trigger("liszt:updated");
				}		        
		        if(PrmtVal3==""){
				        $("#"+comboEl+">option:eq(1)").attr('selected', true);
						 $("#" + comboEl).combobox();
			    }else{
	    		 	$('#'+comboEl+' option[value="'+PrmtVal3+'"]').attr('selected', true);
	    		 	 $('#'+comboEl+' option[text="'+PrmtVal3desc+'"]').attr('selected', true);
					 $("#" + comboEl).combobox();
					 $("#" + comboEl).trigger("liszt:updated");
				    }			        
		        if(PrmtVal4==""){
				        $("#"+comboEl+">option:eq(1)").attr('selected', true);
						 $("#" + comboEl).combobox();
			    }else{
	    		 	$('#'+comboEl+' option[value="'+PrmtVal4+'"]').attr('selected', true);
	    		 	 $('#'+comboEl+' option[text="'+PrmtVal4desc+'"]').attr('selected', true);
					 $("#" + comboEl).combobox();
					 $("#" + comboEl).trigger("liszt:updated");
				    }			        
		        if(PrmtVal5==""){
				        $("#"+comboEl+">option:eq(1)").attr('selected', true);
						 $("#" + comboEl).combobox();
			    }else{
	    		 	$('#'+comboEl+' option[value="'+PrmtVal5+'"]').attr('selected', true);
	    		 	 $('#'+comboEl+' option[text="'+PrmtVal5desc+'"]').attr('selected', true);
					 $("#" + comboEl).combobox();
					 $("#" + comboEl).trigger("liszt:updated");
				    }
		        if(PrmtVal6==""){
				        $("#"+comboEl+">option:eq(1)").attr('selected', true);
						 $("#" + comboEl).combobox();
			    }else{
		    		 	$('#'+comboEl+' option[value="'+PrmtVal6+'"]').attr('selected', true);
		    		 	 $('#'+comboEl+' option[text="'+PrmtVal6desc+'"]').attr('selected', true);
						 $("#" + comboEl).combobox();
						 $("#" + comboEl).trigger("liszt:updated");
				    }		        

	        });  
			</script>
 </div>
</div> 
<%}else if("RANGE".equalsIgnoreCase(promptIdVb.getPromptType())){ %>
	<div class="reptPromtRow " style="font-weight:bold;"><%=promptIdVb.getPromptString() %></div>
	<div class="reptPromtRow"><div id="lbl1" class="rptPromtLabel"><message:message code="from" /> : </div><div id="bx1"><input id="textBoxFrom<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>" onkeypress="return isFloat(event)" onblur="chkEnableOk();" onchange="chkEnableOk();" class=" x-form-text x-form-field" type="text" size="20" maxlength=27 autocomplete="off" style="width: 270px; text-align:right;"></div></div>
	<div class="reptPromtRow"><div id="lbl1" class="rptPromtLabel"><message:message code="to" /> : </div><div id="bx1"><input id="textBoxTo<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>" onkeypress="return isFloat(event)" onblur="chkEnableOk();" onchange="chkEnableOk();" class=" x-form-text x-form-field" type="text" size="20" maxlength=27 autocomplete="off" style="width: 270px; text-align:right;"></div></div>
	<%if(promptIdVb.getDependentPromptId()!= null ){ %>
       <script>
		$("#textBoxFrom<%=promptIdVb.getPromptId()%>").attr('disabled','true');
		$("#textBoxTo<%=promptIdVb.getPromptId()%>").attr('disabled','true');
       </script>
	<%}%>
<%}else if("TEXT".equalsIgnoreCase(promptIdVb.getPromptType())){%>
	<div class="reptPromtRow"><div id="labelTxt"  class="rptPromtLabel"><%=promptIdVb.getPromptString()%> : </div><div id="bx1"><input id="<%=promptIdVb.getPromptId()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" onkeypress="return isFloat(event)" name="<%=promptIdVb.getPromptId() %>" onchange="chkEnableOk();" onblur="chkEnableOk();"  class=" x-form-text x-form-field" type="text" size="20" maxlength=27 autocomplete="off" style="width: 270px; text-align:right;"></div></div>
	<%if(promptIdVb.getDependentPromptId()!= null ){%>
		<script>
			$("#<%=promptIdVb.getPromptId()%>").attr('disabled','true');
		</script>
	<%}%>
<%}else if(promptIdVb.getPromptType().indexOf("TEXT")>= 0){%>
	<div class="reptPromtRow"><div id="labelTxt" class="rptPromtLabel"><%=promptIdVb.getPromptString() %> : </div>  <div id="bx1">
	<%if("NTEXT".equalsIgnoreCase(promptIdVb.getPromptType())){%>
		<input id="<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>" data-promptstring="<%=promptIdVb.getPromptString()%>"  class=" x-form-text x-form-field" onchange="chkEnableOk();" onblur="chkEnableOk();" onkeypress="return isNumber(event)" type="text" size="20" maxlength=20 autocomplete="off" style="width: 270px; text-align:right;">
	<%}else if("UNTEXT".equalsIgnoreCase(promptIdVb.getPromptType())){%>
		<input id="<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>" data-promptstring="<%=promptIdVb.getPromptString()%>"  class=" x-form-text x-form-field" onchange="chkEnableOk();" onblur="chkEnableOk();" onkeypress="return isAlphaNumber(event)" type="text" size="20" maxlength=20 autocomplete="off" style="width: 270px; text-align:right;">
	<%}else{%>
		<input id="<%=promptIdVb.getPromptId()%>" name="<%=promptIdVb.getPromptId()%>" data-promptstring="<%=promptIdVb.getPromptString()%>"  class=" x-form-text x-form-field" onchange="chkEnableOk();" onblur="chkEnableOk();" type="text" size="20" maxlength=20 autocomplete="off" style="width: 270px; text-align:right;">
	<%}%>
	</div>  
	</div>
	<%if(promptIdVb.getDependentPromptId()!= null ){%>
		<script>
			$("#<%=promptIdVb.getPromptId()%>").attr('disabled','true');
		</script>
	<%}%>
<%}else if("LABEL".equalsIgnoreCase(promptIdVb.getPromptType())){ %>
	<% if((prompts.size()== 2 && treeFlag == 1)||(prompts.size()== 1 && treeFlag == 0)) {%>
		<script>$('#rept_bottom_right,#seperator').hide();</script>
		<input id="<%=promptIdVb.getPromptId()%>" value="<%=promptIdVb.getSelectedValue1().getField1()%>" name="<%=promptIdVb.getPromptId()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" type="hidden" autocomplete="off">
	<%}%>
	<div class="reptPromtRow"><div id="labelTxt1" style="display:none" class="rptPromtLabel"><%=promptIdVb.getPromptString()%> : </div><div id="bx1"><input id="textInput12" name="<%=promptIdVb.getPromptId()%>"  class=" x-form-text x-form-field" type="hidden" value="<%=promptIdVb.getSelectedValue1().getField1()%>" size="20" maxlength=27 autocomplete="off" style="width: 270px;"></div></div>
<%}else if("HIDDEN".equalsIgnoreCase(promptIdVb.getPromptType())){%>
	<%if((prompts.size()== 2 && treeFlag == 1)||(prompts.size()== 1 && treeFlag == 0)) {%>
		<script>$('#rept_bottom_right,#seperator').hide();</script>
	<%}%>
	<input id="<%=promptIdVb.getPromptId()%>"  name="<%=promptIdVb.getPromptId()%>" data-promptstring="<%=promptIdVb.getPromptString()%>" type="hidden" autocomplete="off">
<%}%>
<%}%>
</div>
<%}%>
</div>
<div id="rept_footer" align="center" onmouseover="chkEnableOk();">
<table>
<tr>
<td style="padding-right:15px"><a href="#" title="<message:message code="ok" />" id="ok" class="button approve" style="width: 35px;"><message:message code="ok" /></a></td>
<td style="padding-left:15px"><a href="#" title="<message:message code="cancel" />" id="cancel" class="button reject"><message:message code="cancel" /></a></td>
</tr>
</table>
</div>
</form>

<div style="clear:both;"></div>

<div id="lightcontentSelection"  class="white_overlaycontentreviewselection" style="border:3px solid #004e78 !important;  left:34%; top:-5%; width:30% !important; margin:auto !important;">

</div>
<div id="fadecontentSelection" class="black_overlaycontentselection">  </div>

<script>
$(document).ready(function(){
	 var Winwidth = $(window).width();
	 if(Winwidth >= 1366){
		 $('.rptPromtLabel').css({"width":"auto","min-width":"28%","max-width":"40%"});
	  }
	setTimeout(function(){
		   $('#rept_popup').parent().css('height','auto');
		},100);

	$("#ok").addClass('disabled');
	$('#ok').attr('disabled', true);
	chkEnableOk();
	if ($('.fancytree-checkbox').length > 0){
		$('#ok').attr('disabled', true);
		$("#ok").off("click");
	}else{
		$('#ok').attr('disabled', false);
	}
});
/* $("body").on("click", ".fancytree-checkbox", function(){
	if($(this).parents("span.fancytree-node").hasClass("fancytree-selected")==true){
		$('#ok').attr('disabled',false);
		$('#ok').css({'pointer-events':'auto','opacity' : '1'});
	}else{
		$('#ok').attr('disabled',true);
		$('#ok').css({'pointer-events':'none','opacity' : '0.7'});
	} 
}); */
function getDependentPrompts(promptId){
	var dependentPromptsTmp = new Array();
	for(loopCount in prompts){
		if(prompts[loopCount].dependentPromptId==promptId){
			dependentPromptsTmp.push(prompts[loopCount]);
		}
	}
		return dependentPromptsTmp;
}
function comboCIdFocusOutEventHandler(event, comboInput){
	var comboId = comboInput.id.split("_")[1];
	textInputValue = $('#'+comboId).val();
	if(textInputValue != null && textInputValue.length >=4){
		prevValue= textInputValue;
		var field1 = textInputValue;
		var data={node:{data:{promptid:comboId,field1:field1}}};
		treePromptClickHandler(event,data);
		
	}else{
		chkEnableOk();
	}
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

//to allow numbers only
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

function isAlphaNumber(evt) {
    evt = (evt) ? evt : window.event;
    var charCode = (evt.which) ? evt.which : evt.keyCode;
    if ((charCode < 58 && charCode > 47)||(charCode < 123 && charCode > 96)||(charCode < 91 && charCode > 64)) {
        return true;
    }
    return false;
}

//chk enable ok
function chkEnableOk(){

	for (var loopcount in prompts){
		if("TREE"==prompts[loopcount].promptType){
			if($("#"+prompts[loopcount].promptId).fancytree("getActiveNode")== null ||$("#"+prompts[loopcount].promptId).fancytree("getActiveNode")== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}else if("COMBO" == prompts[loopcount].promptType){
			if($("#"+prompts[loopcount].promptId).val()== null ||$("#"+prompts[loopcount].promptId).val()== "" || $("#"+prompts[loopcount].promptId).val()== "-1" ){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
			if($("#input_"+prompts[loopcount].promptId).val()== null ||$("#input_"+prompts[loopcount].promptId).val()== "" || $("#input_"+prompts[loopcount].promptId).val()== "- Select -" ){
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
		}
	}
	 if($('#rept_bottom > #rept_bottom_left').length > 0 || $('#rept_bottom > #rept_bottom_right').length > 0 ){
			$('#ok').removeClass('disabled');
			$('#ok').removeAttr('disabled');
	}	
}

$(".reptPromtRow > #bx1 > input").blur(function(){
	var ElementID = this.id;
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
   			 	if($('.promptPopupWindow').length > 0){
   					$('.promptPopupWindow').css('z-index','100');
    			 }
        		 $('input.msgButton').on('click',function(){
	        			if($('.promptPopupWindow').length > 0){
	        				 $('.promptPopupWindow').css('z-index','9993');
	            			 }
            	 }); 
        	}  
			 return false;
		}else{
			TextVal = $(".reptPromtRow > #bx1 > input#"+ElementID+"").val(toUSD(TextVal));
			}
	 }
});

$(".reptPromtRow > #bx1 > input").focus(function() {
		var ElementID2 = this.id;
		var TextVal2 = $(".reptPromtRow > #bx1 > input#"+ElementID2+"").val();
		if(TextVal2.length > 0){
			TextVal2 = TextVal2.replace(/\,/g,"");
			$(".reptPromtRow > #bx1 > input#"+ElementID2+"").val(TextVal2);
			return false;
	 	}

});

function toUSD(number) {
    var number = number.toString(), 
    dollars = number.split('.')[0], 
    cents = (number.split('.')[1] || '') +'00';
    dollars = dollars.split('').reverse().join('')
        .replace(/(\d{3}(?!$))/g, '$1,')
        .split('').reverse().join('');
    return '' + dollars + '.' + cents.slice(0, 2);
}

//ok click
$('#ok').on('click',function(){ 
	data= {};
	reportData={};
	for (loopcount=0;loopcount<prompts.length;loopcount++){
		var loopCountTemp = parseInt(loopcount)+1;
		
		if("TREE"==prompts[loopcount].promptType){
			var node = $("#"+prompts[loopcount].promptId).fancytree("getActiveNode");
			var promptString = $("#"+prompts[loopcount].promptId).data('promptstring');
			if(node != null ||node!= ""){
				var activePromptTitle = node.title.replace("&amp;", "&");
				reportData["promptId"+loopCountTemp+""]= node.data.promptid;
				reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']=node.data.field1;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=activePromptTitle;

			}
		}else if("COMBO" == prompts[loopcount].promptType){
			value = $("#"+prompts[loopcount].promptId).val();
			var promptString = $("#"+prompts[loopcount].promptId).data('promptstring');
			if(value!= null ||value != "" || value != "-1" ){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= value;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=$("#"+prompts[loopcount].promptId+" option:selected").text();

				}
		}else if("RANGE" == prompts[loopcount].promptType){
			textBoxFrom = $("#textBoxFrom"+prompts[loopcount].promptId).val();
			textBoxTo = $("#textBoxTo"+prompts[loopcount].promptId).val();
			reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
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
			textBoxValue = $("#"+prompts[loopcount].promptId).val();
			var promptString = $("#"+prompts[loopcount].promptId).data('promptstring');
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}else if("LABEL"){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			textBoxValue = $("#"+prompts[loopcount].promptId).val();
			var promptString = $("#"+prompts[loopcount].promptId).data('promptstring');
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
			
		}else if("HIDDEN"){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			textBoxValue = $("#"+prompts[loopcount].promptId).val();
			var promptString = $("#"+prompts[loopcount].promptId).data('promptstring');
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}
}

reportData['htxtoffset'] =prompts.length;  
data['reportData']=reportData;  
reportData['rowIndex'] =document.getElementById('htxtRowIndex').value;
data.reportData['scalingFactor']= $('#scalingFactor').val();
handleDataChange("SCHEDULEPROMPTDATA", data);
}); // end Ok click

/* function handleDataChangesche(eventType, data){	
			if (eventType == "SCHEDULEPROMPTDATA"){
					ajaxData=data;
					node=$('#tree').fancytree('getActiveNode');
					var activeNodeTitle = node.data.reporttitle.replace("&amp;", "&");
					ajaxData['reportType']=node.data.reporttype;
					ajaxData.reportData['reportId']=node.data.reportid.trim();
					ajaxData.reportData['drillDownId'] = node.data.ddid;
					ajaxData.reportData['procedure1']=node.data.procedure1;
					ajaxData.reportData['reportTitle']=activeNodeTitle;
					ajaxData.reportData['orientation']=node.data.orientation;
					ajaxData.reportData['labelRowCount']=node.data.labelrowcount;
					ajaxData.reportData['labelColCount']=node.data.labelcolcount; 
				}  				
				var scheduleStartDate = '';
				var scheduleEndDate = '';	
				var formatType = '';
				var emailTo = '';
				var emailCc ='';
				var scheduleType ='';
				var scheduleStatus ='';
				var burstFlag ='';
				var userID ='';	
				var newRecord ='';
				var scallingFactor = '';
				var blankReportFlag  = '';
				var rsScheduleStatus ='0';
				if(document.getElementById('htxtnewflagPrompt')){
					newRecord=document.getElementById('htxtnewflagPrompt').value; 
				}
				if(document.getElementById('hiddVisonUserId')){
					userID=document.getElementById('hiddVisonUserId').value; 
				}
				if(document.getElementById('hiddtxtscheduleStartDate')){
					scheduleStartDate=document.getElementById('hiddtxtscheduleStartDate').value; 
				}
				if(document.getElementById('hiddtxtendDate')){
					scheduleEndDate=document.getElementById('hiddtxtendDate').value; 
				}
				if(document.getElementById('hiddtxtformatType')){
					formatType=document.getElementById('hiddtxtformatType').value; 
				}
				if(document.getElementById('hiddtxtReportEmptyFlag')){
					blankReportFlag=document.getElementById('hiddtxtReportEmptyFlag').value; 
				}
				if(document.getElementById('hiddtxtemailTo')){
					emailTo=document.getElementById('hiddtxtemailTo').value; 
				}
				if(document.getElementById('hiddtxtemailCC')){
					emailCc=document.getElementById('hiddtxtemailCC').value; 
				}
				if(document.getElementById('hiddtxtScheduleType')){
					scheduleType=document.getElementById('hiddtxtScheduleType').value; 
				}
				if(document.getElementById('hiddtxtScheduleStatus')){
					scheduleStatus=document.getElementById('hiddtxtScheduleStatus').value; 
				}
				if(document.getElementById('hiddtxtburstFlag')){
					burstFlag=document.getElementById('hiddtxtburstFlag').value; 
				}
				if(document.getElementById('hiddtxtburstFlag')){
					burstFlag=document.getElementById('hiddtxtburstFlag').value; 
				}
				if (node.data.reporttype == 'L'){			            		            	 
					scallingFactor ='';
	            }else{
	            	scallingFactor = data.reportData['scalingFactor'];
		            } 
				var queryString='';
				queryString=queryString+'scheduleStartDate='+scheduleStartDate;
				queryString=queryString+'&newRecord='+newRecord;
				queryString=queryString+'&userID='+userID;
				queryString=queryString+'&scheduleEndDate='+scheduleEndDate;
				queryString=queryString+'&formatType='+formatType;
				queryString=queryString+'&emailTo='+emailTo;
				queryString=queryString+'&emailCc='+emailCc;
				queryString=queryString+'&scheduleType='+scheduleType;
				queryString=queryString+'&scheduleStatus='+scheduleStatus; 
				queryString=queryString+'&rsScheduleStatus='+rsScheduleStatus; 
				queryString=queryString+'&burstFlag='+burstFlag;
				queryString=queryString+'&blankReportFlag='+blankReportFlag; 
		 		queryString = queryString+'&userId='+userID+'&scallingFactor='+scallingFactor+'&promptId1='+activeNode.data.promptid1+'&promptId2='+(activeNode.data.promptid2 == null ? '' : activeNode.data.promptid2)+ '&promptId3='+(activeNode.data.promptid3 == null ? '' : activeNode.data.promptid3)+ '&promptId4='+(activeNode.data.promptid4 == null ? '' : activeNode.data.promptid4)+'&promptId5='+(activeNode.data.promptid5 == null ? '' : activeNode.data.promptid5)+'&promptId6=' +(activeNode.data.promptid6 == null ? '' : activeNode.data.promptid6);
				ajaxData['reportUrl']='SchduleReportSuccessPopup.html?' + queryString;
				loadReportSche(ajaxData);
 }
 
 function loadReportSche(ajaxData1){ 
			window['data'+ajaxData1.reportData.reportId] = $.extend( true, {}, ajaxData1 ); 
			 if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		            url: ajaxData1.reportUrl,
		            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		            //async: false,
		            cache: false,
		            beforeSend: function (){
		            	showProgressBar(); 
		            },
		            complete: function (){
		            	hideProgressBar(); 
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
										// for old prompt close										
										document.getElementById('hiddtxtscheduleStartDate').value = ""; 
										document.getElementById('hiddtxtendDate').value = ""; 
										document.getElementById('hiddtxtformatType').value = "";
										document.getElementById('hiddtxtReportEmptyFlag').value = "";
										document.getElementById('hiddtxtemailTo').value = "";  
										document.getElementById('hiddtxtemailCC').value = ""; 
										document.getElementById('hiddtxtScheduleType').value = "";
										document.getElementById('htxtnewflag').value ="false"; 
										document.getElementById('hiddtxtburstFlag').value =""; 
										
										document.getElementById('hiddtxtpromptValueTwo'+selectedIndex).value = "";
								        document.getElementById('hiddtxtpromptValueThree'+selectedIndex).value = "";
								        document.getElementById('hiddtxtpromptValueFour'+selectedIndex).value = "";
								        document.getElementById('hiddtxtpromptValueFive'+selectedIndex).value = "";										
										document.getElementById('hiddtxtpromptValueTwoDesc'+selectedIndex).value = "";
								        document.getElementById('hiddtxtpromptValueThreeDesc'+selectedIndex).value = "";
								        document.getElementById('hiddtxtpromptValueFourDesc'+selectedIndex).value = "";
								        document.getElementById('hiddtxtpromptValueFiveDesc'+selectedIndex).value = "";
								        
								        document.getElementById('hiddtxtScalingfactor').value = "1";
								        $('#hiddenPromptArrayVal').text("");
										scheduleStatus="";
										winPrompt.hide(this);
						            	winPrompt.destroy();
						            	
							            $.msgBox({
										    title:"<message:message code='success' javaScriptEscape='true'/>",
										    content:"<message:message code='report-Scheduled-Successful' javaScriptEscape='true'/>",
										    afterClose: function() { 
										    	 if($('div#commonOverlay').length > 0){
														$('div#commonOverlay').css('display','none');
								            			 }					
								       			    if($('#fadecontentSelection').length > 0){
								           				$('#fadecontentSelection').css('display','none');
								           				
								            		 }
										   	   }
										  });    // report-Scheduled-Successful
										      	    
		            },
		            data:ajaxData1.reportData,
		            success: function (output){
		               if(output!="" && output!="0"){			        		       		        
						   $('#lightcontentSelection').html(output);
						 }else{ 			           
						   $('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
						 }
		            }
		        });
		        
		 
	}
 */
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

</script>
 <% 
	strResult = exceptionCode.getErrorMsg();
	strResult = strResult.replace("'", "");
	strResult = strResult.replace('"', ' ');
	strResult = strResult.replaceAll("  ", "");
	strResult = strResult.trim();
	if(strResult.indexOf("ORA-")>0)
		strResult = strResult.substring(0, strResult.indexOf("ORA-"));

 if(strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){
		%>
		  <script>	
			 $.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />", 
				    content:"<%=strResult%>",
				    type:"error"
				});  
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
			</script>  
		<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			 <script>	
			  /* $.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<message:message code='success' javaScriptEscape='true'/>"
				});  */
			</script> 
	<%}}%>
  
  
<style type="text/css">
.popupTreeArea{
	/* background: repeating-linear-gradient(#FFFFFF,#FFFFFF 20px,#EEEEEE 20px,#EEEEEE 40px); */
	position:relative;
}
.expandCollapseArea {
	position:absolute;
	right:0px;
}
.ui-autocomplete {
width:276px !important;
}
</style>  