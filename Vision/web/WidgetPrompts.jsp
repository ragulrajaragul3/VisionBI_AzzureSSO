<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="org.apache.commons.lang.Validate"%>
<%@page import="com.vision.vb.PromptTreeVb"%>
<%@page import="com.vision.vb.PromptIdsVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	ReportsWriterVb reportsWriterVb = null;
	ExceptionCode exceptionCode = null;
	List<PromptIdsVb> prompts = null;
	List<List<PromptTreeVb>> promptData = null;
	if (request.getAttribute("promptsPageLoadValues") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("promptsPageLoadValues");
		reportsWriterVb = (ReportsWriterVb)exceptionCode.getOtherInfo();
		prompts = (ArrayList)exceptionCode.getRequest();
		promptData = (ArrayList)exceptionCode.getResponse();
	}
	StringBuffer htmlData = new StringBuffer();
	int loopCount=0;
	int treeFlag=0;
	boolean resultsReceived = false;
%>
<%!
private StringBuffer constructTreeData(List<PromptTreeVb> vObjects, StringBuffer htmlData, PromptIdsVb promptIdsVb){
	htmlData.append("<ul>");
	for (int Ctr = 0; Ctr < vObjects.size(); Ctr++){
			PromptTreeVb dataObject = (PromptTreeVb) vObjects.get(Ctr);
		    if (dataObject.getChildren() != null && dataObject.getChildren().size() > 0){
		    	htmlData.append("<li id='"+dataObject.getField1()+"' class='folder' data-field1='" + dataObject.getField1()+"' data-promptid='"+promptIdsVb.getPromptId()+"'>").append(dataObject.getField2());
		    	constructTreeData(dataObject.getChildren(),htmlData, promptIdsVb);
		    }else{
		    	htmlData.append("<li id='"+dataObject.getField1()+"' data-field1='"+ dataObject.getField1()+"' data-promptid='"+promptIdsVb.getPromptId()+"'>").append(dataObject.getField2());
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
		strResult = strResult.substring(0, strResult.indexOf(" ORA-"));
%>
     <script>
				var getErrorMsg ='<%=strResult%>'; 
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />", 
					    content:getErrorMsg,
					    type:"error"
					});
	 </script>
 <%}%>
<form id="promptForm">
		<%if(prompts != null && prompts.size() > 0 && "TREE".equalsIgnoreCase(prompts.get(0).getPromptType())){ 
			PromptIdsVb promptIdsVb = prompts.get(0);
			loopCount = 1;
			treeFlag = 1;
		%>
		<div id="rept_bottom_left">
		  <div id="popup_tree_header">
		  	<div id="treePromptDesc"></div>
		  </div>
		  <div class="popupTreeArea">
			  <div id="<%=promptIdsVb.getPromptId()%>" data-promptstring="<%=promptIdsVb.getPromptString()%>">
			  	<%=constructTreeData(promptData.get(0),htmlData, promptIdsVb)%>
			  </div>
		  </div>
 <script>
 $(document).ready(function(){
	 //initiating the tree
	 $("#<%=promptIdsVb.getPromptId()%>").fancytree({
	 });
 });
 var treePrompt = $("#<%=promptIdsVb.getPromptId()%>").fancytree("getTree");
 var tree = $("#<%=promptIdsVb.getPromptId()%>").fancytree("getTree");
 
 $("#expand").on('click', function (e){
    e.preventDefault();
    // Expand all tree nodes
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
    // Expand all tree nodes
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
 </script>
</div>
	<%}%>
</form>