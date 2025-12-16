<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.vb.FileInfoVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script src="js/jquery-ui.js"></script>
<script src="js/jquery.fancytree-all.js"></script>
<link href="css/ui.fancytree.css" rel="stylesheet"></link>
<%	/* JSP Variables Initialisation */
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "S";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	String strMakerName       = "";
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> groupByAc = new ArrayList();
	List<FileInfoVb> downloaFilesList = new ArrayList();
	int queryPopupLength = -1;
	FileInfoVb fileInfoVb = new FileInfoVb();	
	if(ValidationUtil.isValid(httpses.getAttribute("childPageLoadValues"))){
		List list = (ArrayList)httpses.getAttribute("childPageLoadValues");
		fileInfoVb = (FileInfoVb)list.get(0);
		exceptionCode = (ExceptionCode)list.get(1);		
		if (exceptionCode.getErrorCode() == 1){
			downloaFilesList = (ArrayList)exceptionCode.getResponse();
			if(downloaFilesList.size()<=0){
				strSeverity = "W";
			}
		}else{
			strSeverity = "F";
			strResult  = exceptionCode.getErrorMsg();
		}
	}else if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		actionType = "FileDownload";
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			actionType = "QueryResults";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
	}   
	AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("D");
	alphaSubTabVb.setDescription("Date");
	groupByAc.add(alphaSubTabVb);

	if(fileInfoVb.getDownloadType() == 2){
		alphaSubTabVb = new AlphaSubTabVb();
		alphaSubTabVb.setAlphaSubTab("B");
		alphaSubTabVb.setDescription("Buiild Name");
		groupByAc.add(alphaSubTabVb);
	}else{
		alphaSubTabVb = new AlphaSubTabVb();
		alphaSubTabVb.setAlphaSubTab("T");
		alphaSubTabVb.setDescription("Table Name");
		groupByAc.add(alphaSubTabVb);
	}
	StringBuffer htmlData = new StringBuffer();
	int idex = 0;
%>
<%!
private StringBuffer constructTreeData(List<FileInfoVb> vObjects, StringBuffer htmlData, int idex){
	htmlData.append("<ul>");
	for (int Ctr = 0; Ctr < vObjects.size(); Ctr++){
		FileInfoVb dataObject = (FileInfoVb) vObjects.get(Ctr);
		    if (dataObject.getChildren() != null && dataObject.getChildren().size() > 0){
		    	htmlData.append("<li class='folder' style='height:50px !important;' id='"+dataObject.getDescription()+"'>").append(dataObject.getDescription());
		    	constructTreeData(dataObject.getChildren(),htmlData, idex);
		    }else{
		    	htmlData.append("<li style='height:50px !important;' id='"+dataObject.getDescription()+"'>").append(dataObject.getDescription());
		    }
		    htmlData.append("</li>");
		idex++;
	}
	htmlData.append("</ul>");
	return htmlData;
}
%>
<script>
window.history.forward(-1);
$(document).ready(function() {
	//tree
	//$("#tree").fancytree({checkbox:false, selectMode: 2});
	 $("#tree").fancytree({
            checkbox: true,
            selectMode: 3,
            select: function(event, data) {
            	 var selKeys =
                     $.map(data.tree.getSelectedNodes(), function(node) {
                        if(node.key != 0){
                         if (node.hasChildren() == false)
                      {
                        return node.key;
                      }
                   }
                     });
            	 var rootstructures =
                     $.map(selKeys, function(item){
                        var tempnode = data.tree.getNodeByKey(item);
                        var tempstructure = [];
                        tempstructure.push(data.tree.getNodeByKey(item).title);  
                        while(tempnode.getParent().getParent()){
                           tempstructure.push(tempnode.getParent().title);
                           tempnode = tempnode.getParent();
                        }
                        tempstructure.reverse();
                        return tempstructure.join('/');
                     });

               // WRITE DEBUG OUTPUT TO DIVS

                  //$("#divSelectedValue").text(rootstructures);
                  //$("#divSelectedValue").text(selKeys.join(" @- "));
                  document.getElementById("txtSelecteFiles").value = selKeys.join(" @- ");
              },
         });
	var tree = $("#tree").fancytree("getTree");
    $("#tree").css("display","none");
    tree.visit(function (node){
        node.setExpanded(true);
    });
    tree.visit(function (node){
        node.setExpanded(false);
    });
    setTimeout(function(){
	    $("#tree").css("display","block");
	    DestroyTreeColorFun();
    },500);
	setTimeout(function(){
	    treeColorFun();
    },600);
    
	$("#expand").on('click',function(e){
		e.preventDefault();
		  // Expand all tree nodes
		  tree.visit(function(node){
		    node.setExpanded(true);
		  });
		    setTimeout(function(){
		    	DestroyTreeColorFun();
		    },100); 			    
		    setTimeout(function(){
			    treeColorFun();
		    },200);
		});
	$("#collapse").on('click',function(e){
		e.preventDefault();
		  // Expand all tree nodes
		  tree.visit(function(node){
		    node.setExpanded(false);
		  });
		    setTimeout(function(){
		    	DestroyTreeColorFun();
		    },100); 			    
		    setTimeout(function(){
			    treeColorFun();
		    },200);
		});
});
var ajx_req1;
function fnChangeGroupBy(){
	showProgressBar();
	var queryString='';
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
  	document.getElementById('lightcontentSelection').style.display='block';
	document.getElementById('fadecontentSelection').style.display='block';
	var queryString='';
	queryString=queryString+'groupBy='+document.getElementById('lstGroupBy').value;
	queryString=queryString+'&downloadType='+document.getElementById('txtDownloadType').value;
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'listFilesFromFtp.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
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
 			}
	});	
}
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}
$('#buttonDownload').on('click',function(){
    if (!stringHasValue(document.getElementById('txtSelecteFiles').value)){
    	showAlert("<message:message code='download' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectAtleastOneFile' javaScriptEscape='true' />", 'error', '');        
		return false;
    }
    var queryString = $("form#frmVisionDownload").serialize();
	//eval("console.log(data"+$(this).data('reportid')+")"); //pass the dataFIN000001.reportData to ajax call FIN00001 is reportid that is getting from data attribute
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "downloadFilesFromFtp.html",
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    cache: false,
	    beforeSend: function (){
    		 showProgressBar();
	 	}, complete: function (){
          	hideProgressBar();
          	document.getElementById('lightcontentSelection').style.display='block';
        	document.getElementById('fadecontentSelection').style.display='block';		
		},
    data:queryString,
    success: function (data, textStatus ){
    	var fileNames = document.getElementById('txtSelecteFiles').value;
    	var count = fileNames.match(/ @- /g);
        var fileName = '';
        var fileType = '';
        if(count !=null && count.length>0){
        	fileName = "logs.tar";
        	fileType = ".tar";
        }else{
        	//fileNames = fileNames.substring(0, fileNames.length-4);
        	fileName = fileNames+".txt";
        	fileType = ".txt";
        }
        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
        var myWindow =window.open("ExportXlsServlet?fileType="+fileType+"&fileName="+fileName+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
    },error: function (XMLHttpRequest, textStatus, errorThrown) {
       $.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
		    type:"error"
		});
    }  
	 });
});
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<%if(fileInfoVb.getDownloadType()==1){%>
		<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="downloadFiles" /></div>
	<%}else{ %>
		<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="buildSchedulesErrorLogs" /></div>
	<%}%>
 </div>
 <div class="slidingDivSelection" style="width:100%;display: block;height: 100%;position: 5px;overflow: auto;border:none">
<form method="POST" name="frmVisionDownload" id="frmVisionDownload" width="100%">
<input type="hidden" name="downloadType" id="txtDownloadType" value="<%=fileInfoVb.getDownloadType() %>"/>
<input type="hidden" name="txtSelecteFiles" id="txtSelecteFiles"/>
<div id="divSelectedValue" style="display: none;"></div>
<table width="100%" id="tableID">
	<tr>
	<td nowrap width="12%"><message:message code="groupBy" /></td>
	<td>
       <select class='chosen-select' id="lstGroupBy" name="groupBy" style="width:213px;" onchange="fnChangeGroupBy()">
		<% for (AlphaSubTabVb alphaSubTabVb1: groupByAc){
			if (alphaSubTabVb1.getAlphaSubTab().equalsIgnoreCase(fileInfoVb.getGroupBy())){%>
				<option Selected value = "<%=alphaSubTabVb1.getAlphaSubTab()%>" >  <%=alphaSubTabVb1.getDescription().trim()%></option>
			<%}else{%>
				<option value = "<%=alphaSubTabVb1.getAlphaSubTab()%>" >  <%=alphaSubTabVb1.getDescription().trim()%></option>
			<%}}%>
			</select>
	</td>
	</tr>
</table>
<table width="100%">
	<tr>
	<td>
		<div class="expandCollapseArea" style="margin-right:10px;">
			<span><input type="image" id="expand" src="images/ExpandAllIcon.png" title="<message:message code='expandAll' />"/></span>
			<span><input type="image" id="collapse" src="images/CollapseAllIcon.png" title="<message:message code='collapseAll' />"/></span>
		</div>
	</td>
	</tr>
	<tr>
	<td>
		<div class="popupTreeArea" style="margin-top:0px !important;">
			<div id="tree">
				<%=constructTreeData(downloaFilesList,htmlData, idex)%>
			</div>
		</div>
	</td>
	</tr>
</table>
<% if("F".equalsIgnoreCase(strSeverity)){%>
	<script>
		<%-- showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", ''); --%>
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<%=strResult.trim()%>",
		    type:"error"
		});
	</script>	
<%}else if("W".equalsIgnoreCase(strSeverity)){%>
	<script>
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNoLogFilesFoundOnRemoteServer' javaScriptEscape='true' />", 'error', '');
	</script>
<%}%>
<table id="btnSaveClose" border="0" width="200" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
      	<a href="#" class="button download" id="buttonDownload" title="<message:message code="download" />" ><message:message code="download" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<script type="text/javascript">
hideProgressBar();
</script>
</form>
</div>
<style>
span.fancytree-node{
 margin-top: 0px;
}
.popupTreeArea{
	/* background: repeating-linear-gradient(#ffffff, #ffffff 20px, #eeeeee 20px, #eeeeee 40px) repeat scroll 0 0 rgba(0, 0, 0, 0); */
} 
span.fancytree-title{
	padding-top: 0px;
}
span.fancytree-icon, span.fancytree-checkbox, span.fancytree-radio, span.fancytree-custom-icon{
	margin-top: 0px;
}
.fancytree-exp-e span.fancytree-expander, .fancytree-exp-ed span.fancytree-expander{
	margin-top: 0px;
}
ul.fancytree-container{
	font-size:12px;
}
</style>