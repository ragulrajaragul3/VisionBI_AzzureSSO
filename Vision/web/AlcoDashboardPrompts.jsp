<%@page import="com.vision.vb.PromptTreeVb"%>
<%@page import="com.vision.vb.PromptIdsVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="org.apache.commons.lang.Validate"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%
	int treeFlag=0;
	boolean resultsReceived = false;
	ReportsWriterVb reportsWriterVb = null;
	ExceptionCode exceptionCode = null;
	List<PromptIdsVb> prompts = null;
	List<List<PromptTreeVb>> promptData = null;
	StringBuffer htmlData = new StringBuffer();
	PromptIdsVb promptIdsVb = new PromptIdsVb();
	HttpSession httpses1 = request.getSession();

	if (httpses1.getAttribute("MPRPromptsValues") != null) {
		exceptionCode = (ExceptionCode)httpses1.getAttribute("MPRPromptsValues");
		reportsWriterVb = (ReportsWriterVb)exceptionCode.getOtherInfo();
		prompts = (ArrayList<PromptIdsVb>)exceptionCode.getRequest();
		promptData = (ArrayList<List<PromptTreeVb>>)exceptionCode.getResponse();
		promptIdsVb = prompts.get(0);
	}
%>
<%!private StringBuffer constructTreeData(List<PromptTreeVb> vObjects, StringBuffer htmlData, PromptIdsVb promptIdsVb){
	 	htmlData.append("<ul>");
		for (int Ctr = 0; Ctr < vObjects.size(); Ctr++){
			PromptTreeVb dataObject = (PromptTreeVb) vObjects.get(Ctr);
		    if (dataObject.getChildren() != null && dataObject.getChildren().size() > 0){
		    	htmlData.append("<li class='folder' data-field1='" + dataObject.getField1()+"' data-field2='"+ dataObject.getField2()+"' data-promptorder='1' data-promptlogic='"+promptIdsVb.getPromptLogic()+"' data-promptscript='"+promptIdsVb.getPromptScript()+"' data-promptcascade='"+promptIdsVb.isCascadePrompt()+"' data-promptsortorder='"+promptIdsVb.getSortStr()+"'  data-promptid='"+promptIdsVb.getPromptId()+"'>").append(dataObject.getField2());
		    	constructTreeData(dataObject.getChildren(),htmlData, promptIdsVb);
		    }else{
		    	htmlData.append("<li data-field1='"+ dataObject.getField1()+"' data-field2='"+ dataObject.getField2()+"' data-promptorder='1'  data-promptlogic='"+promptIdsVb.getPromptLogic()+"'  data-promptscript='"+promptIdsVb.getPromptScript()+"' data-promptcascade='"+promptIdsVb.isCascadePrompt()+"' data-promptsortorder='"+promptIdsVb.getSortStr()+"' data-promptid='"+promptIdsVb.getPromptId()+"'>").append(dataObject.getField2());
		    }
		    htmlData.append("</li>");
		}
		htmlData.append("</ul>");
		return htmlData;
}
%>
<script type="text/javascript">
var prompts = new Array();
$(document).ready(function(){
	 $("#<%=promptIdsVb.getPromptId()%>").fancytree({
	     activate: function(event,data){
	       treePromptClickHandler(event, data,"","");
		}
	 });
});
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
var treePrompt = $("#<%=promptIdsVb.getPromptId()%>").fancytree("getTree");
var fancytreeSelID = $("#PR001_0").val();
$("#<%=promptIdsVb.getPromptId()%>").fancytree("getTree").visit(function(node){
       var Obj=node.data;
			var PromptID=$(Obj).attr('field1');
	        if(PromptID==fancytreeSelID){
		       node.toggleExpanded();
		       node.setActive();
		       node.setSelected(true);
	        }
	 });
	 
function treePromptClickHandler(event,data,checkData,post){
 	var treeObj = true;
 	try {
 	   data.node.hasChildren();
 	}catch(err) {
 	    treeObj = false;
 	} 
 	//if(treeObj  && data.node.hasChildren() == true){
 		var selectedValue = data.node.data.field1;
 		var selectedDesc = data.node.data.field2;
     	$("#PR001_0").val(selectedValue);
     	$("#Desc_PR001_0").val(selectedDesc);
     	lightclose();
		var tempVal=selectedValue.split("-");
		var countryLeBook= tempVal[1]+"-"+tempVal[2];
		var queryString='';
			queryString=queryString+'&countryId='+countryLeBook;
			
			 if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
				url: 'BusinessPromptData.html?'+queryString,
	 		 	type: 'post',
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
    //} 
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

 	//chkEnableOk();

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
	 				dblPromptValue1 = $(".mprDashboardPromtRow > input#input_"+dblPromptID1+"").val();
	 				dblPromptValue2 = $(".mprDashboardPromtRow > input#input_"+dblPromptID2+"").val();
	 				 if(ajx_req1){
	 				  	ajx_req1.abort();
	 			   	}
	 			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
	 					url: 'ComboPromptData.html',
			 		 	type: 'post',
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
	 			 if(ajx_req1){
	 			  	ajx_req1.abort();
	 		   	}
	 		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
	 				url: 'ComboPromptData.html',
		 		 	type: 'post',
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
 
$(function(){
	$('#genTree').click(function( e ){
     	e.preventDefault();
     	fnPopDrag();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';
   });
});


</script>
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
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
				<div onclick="lightclose();"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide"  style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title">Legal Vehicle</span>
	</div>
	<div class="slidingDiv"
		style="display: block; height: 500px; width: 580px;">
		<div class="popupTreeArea">
		<div class="expandCollapseArea">
		 <span><input type="image" id="expandPromptTree" src="images/ExpandAllIcon.png" title="<message:message code='expandAll' />"/></span>
			<span><input type="image" id="collapsePromptTree" src="images/CollapseAllIcon.png" title="<message:message code='collapseAll' />"/></span>
		</div>
		<div id="<%=promptIdsVb.getPromptId()%>" data-promptstring="<%=promptIdsVb.getPromptString()%>">
				<%=constructTreeData(promptData.get(0),htmlData, promptIdsVb)%>	
		 </div>
		</div>
		
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div>
<style type="text/css">
.rptPromtLabelPrompts{
	width:100px !important;
	text-align:left !important;
}
</style>
	<table border="0" id="tableID" width="100%" cellpadding="0" cellspacing="1">
	<tr>
	<%
	int loopCountMain = 0;
	for(int index = 0; index<prompts.size(); index++){
		PromptIdsVb promptIdVb = prompts.get(index);
		
		if(index != 0 ){%>
		<script type="text/javascript">
			prompts[<%=index%>] = {
			promptId:'<%=promptIdVb.getPromptId()%>',
			promptScript:'<%=promptIdVb.getPromptScript()%>',
			promptPosition:'<%=promptIdVb.getPromptPosition()%>',
			dependentPromptId:'<%=promptIdVb.getDependentPromptId() == null ?"":promptIdVb.getDependentPromptId()%>',
			promptType:'<%=promptIdVb.getPromptType()%>'};
		</script>
		<%} if(index == 0 ){%>
<%-- 		<td><%=promptIdVb.getPromptString()%> : </td> --%>
		<%} %>
		<% if("TREE".equalsIgnoreCase(promptIdVb.getPromptType())){%>
			<td id="tdID">
				<div id="lbl2" class="rptPromtLabelPrompts" ><%=promptIdVb.getPromptString()%> : </div>
				<input type="hidden" style="width: 120px;" autocomplete="off" size="25"  
				value="<%=vObjMain.getField1()%>" readonly="readonly" id="<%=promptIdVb.getPromptId() %>_<%=index%>"
				name="<%=promptIdVb.getPromptId() %>_<%=index%>"
				class=" x-form-text x-form-field">
				
				<input type="text" style="width: 150px;" autocomplete="off" size="25"  
				readonly="readonly" id="Desc_<%=promptIdVb.getPromptId() %>_<%=index%>"
				class=" x-form-text x-form-field">
				
				<img src="images/tree.png" id="genTree" title="Generate Tree" class="magimg" />
			</td>
		<%}else if("COMBO".equalsIgnoreCase(promptIdVb.getPromptType())){
			int width = 180;
			if(index == 3 ){%>
				</tr><tr>
			<%}
		%>
			<td id="tdID" ><div class="mprDashboardPromtRow">
			<%if(index != 0 ){ %>
				<div id="lbl2" class="rptPromtLabelPrompts" ><%=promptIdVb.getPromptString()%> : </div>
			<%} %>
		     <%if(promptIdVb.getDependentPromptId()!= null){%>
			       	<%if(ValidationUtil.isValid(promptIdVb.getFilterStr())){%>
			       		<select class="<%=promptIdVb.getPromptId()%>_<%=loopCountMain%>" 
			       		name="<%=promptIdVb.getPromptId() %>" 
			       		data-promtorder="<%=loopCountMain%>" 
			       		id="<%=promptIdVb.getPromptId() %>_<%=loopCountMain%>" 
			       		data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  
			       		data-promptsortorder="<%=promptIdVb.getSortStr()%>" 
			       		data-promptstring="<%=promptIdVb.getPromptString()%>" 
			       		data-promptposition="<%=promptIdVb.getPromptPosition()%>" 
			       		data-promptscript="<%=promptIdVb.getPromptScript()%>" 
			       		data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" 
			       		onchange="comboCIdFocusOutEventHandler(event, this);"  
			       		style="width:<%=width%>px;" disabled="disabled">
			       			<% String[] filterStringParts = promptIdVb.getFilterStr().split("!\\|#");
			       				if(filterStringParts.length > 1 ){%>
					  				<option selected="selected" value="<%=filterStringParts[0]%>"><%=filterStringParts[1]%></option> 
			       				<%}else{%>
			       					<option selected="selected" value="<%=filterStringParts[0]%>" ><%=filterStringParts[0]%></option> 
			       				<%}%>
			       		  </select>
			       	<%}else{%>
		       			<select class="chosen-select <%=promptIdVb.getPromptId()%>_<%=loopCountMain%>" 
		       			name="<%=promptIdVb.getPromptId() %>" data-promtorder="<%=loopCountMain%>" 
		       			id="<%=promptIdVb.getPromptId() %>_<%=loopCountMain%>" 
		       			data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  
		       			data-promptsortorder="<%=promptIdVb.getSortStr()%>" 
		       			data-promptstring="<%=promptIdVb.getPromptString()%>" 
		       			data-promptposition="<%=promptIdVb.getPromptPosition()%>" 
		       			data-promptscript="<%=promptIdVb.getPromptScript()%>" 
		       			data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" 
		       			onchange="comboCIdFocusOutEventHandler(event, this);" style="width:<%=width%>px;">
		       				<option selected="selected" value="-1"><message:message code="select" /></option>
		       			</select>
		       		<%}%>
		      <%}else{%>
		       		<select class="chosen-select <%=promptIdVb.getPromptId() %>_<%=loopCountMain%>" 
		       		name="<%=promptIdVb.getPromptId() %>" data-promtorder="<%=loopCountMain%>" 
		       		id="<%=promptIdVb.getPromptId() %>_<%=loopCountMain%>" 
		       		data-promptlogic="<%=promptIdVb.getPromptLogic()%>"  
		       		data-promptsortorder="<%=promptIdVb.getSortStr()%>" 
		       		data-promptstring="<%=promptIdVb.getPromptString()%>" 
		       		data-promptposition="<%=promptIdVb.getPromptPosition()%>" 
		       		data-promptscript="<%=promptIdVb.getPromptScript()%>" 
		       		data-promptcascade="<%=promptIdVb.isCascadePrompt()%>" 
		       		onchange="comboCIdFocusOutEventHandler(event, this);" style="width:<%=width%>px;">
		       			<%for(PromptTreeVb promptId:promptData.get(index)) {%>
		       				<option value="<%=promptId.getField1()%>"><%=promptId.getField2()%></option>
		       			<%}%>
		       		</select>
		      <%}%>
		    <script>
		        $(document).ready(function(){
		        	$('.mprDashboardPromtRow > > select').each(function(){
		        		$(this).find('option:eq(1)').attr('selected', true);
		        		/* $(this).combobox(); */
		        	});	
		        });
			</script>
	<%}%>
		</div>
		</td>
	<%loopCountMain++;}%>
	<td id="tdID" > 
	<img style='padding-top:10px; padding-left:120px; cursor:pointer;' id='btnExl' onclick='fnExportExcel("")'  class='excel' src='images/excel_icon.gif'  />'
	</td>
	</tr>
	</table>
</div>
	<input type="hidden" name="cascadePrompt" id="cascadePrompt" data-promptsize="<%=prompts != null?prompts.size():""%>"  data-reportID="<%=reportsWriterVb != null?reportsWriterVb.getReportId():""%>" value="<%=reportsWriterVb != null?reportsWriterVb.isCascadePrompt():""%>"/>
	<input type="hidden" name="reportId" id="reportId" value="<%=reportsWriterVb.getReportId()%>"/>	
	<input type="hidden" name="reportType" id="reportType" value="<%=reportsWriterVb.getReportType()%>"/>
<script>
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
			   var noOfprompts = $(".mprDashboardPromtRow").length;
			   
			   pIDs=[];
			   pIDCls=[];
				   $(".mprDashboardPromtRow select").each(function(i){ //get prompt positions
				  		var dataAttr = $(this).attr("id");
				  			cascadepromptID.push(dataAttr);
				 		var dataAttrVal = $(this).val();
				 		if(!stringHasValue(dataAttrVal)){
				 			dataAttrVal="ALL";
				 		}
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
				   if(ajx_req1){
					  	ajx_req1.abort();
				   	}
				    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
						url: 'CascadePromptData.html',
			 		 	type: 'post',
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
function comboCIdFocusOutEventHandler(event, comboInput){

	var comboId = $(comboInput).attr('id');
	var post =$(comboInput).attr('data-promtorder');
	var promptLogic= $('#'+comboId).attr('data-promptlogic');
	textInputValue = $('#'+comboId).val();
	var textInputValue1 = $("#PR001_0").val();
	var textInputValueDescc = $("#Desc_PR001_0").val();
	if(textInputValue != null && textInputValue.length >0){
		prevValue= textInputValue1;
		var field1 = textInputValue1;
		var data={node:{data:{promptid:comboId,field1:field1, field2:textInputValueDescc}}};
		treePromptClickHandler(event,data,comboId,post);
	}else{
//		chkEnableOk();
		cascadePromptDataPopulation(comboId,post);
	}
	var widh=$(".custom-combobox input").width() + $(".custom-combobox a").width();
		$(".ui-autocomplete").width(widh+8);
}
</script>