<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.VisionUploadVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.vb.FileInfoVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<html>
<%	/* JSP Variables Initialisation */
	String strSeverity        = "F";
  	String actionType         = "QueryResults";
  	String strResult          = "";
  	HttpSession httpses       = request.getSession();
	VisionUploadVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		actionType = "FileUpload";
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			actionType = "QueryResults";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
	}
	
%>
<style type="text/css">
div.upload {
    width: 109px;
    height: 33px;
    background: url(images/browse.png);
    cursor:pointer;
    overflow: hidden;
    margin-top:5px;
}

div.upload input {
    display: block !important;
    width: 109px !important;
    height: 33px !important;
    opacity: 0 !important;
    overflow: hidden !important;
}

.file {
	position: absolute;
	text-align: right;
	-moz-opacity:0;
    filter:alpha(opacity: 0);
	opacity: 0;
	z-index: 2;
	border: 0px;
	height: 23px;
	width: 100px;
	font-family: Arial;
	font-size: -2;
	text-decoration:none;
	color:black;
}
</style>
<script type="text/javascript">

$(document).ready(function() {
	 hideProgressBar();
	 document.getElementById('btnSaveCloseUpload').style.display='block';
	 document.getElementById('btnClose').style.display='none';
}); 
function formatFileSize(numSize){
    var strReturn;
    numSize = Number(numSize / 1000);
    strReturn = String(numSize.toFixed(1) + " KB");
    if (numSize > 1000) {
        numSize = numSize / 1000;
        strReturn = String(numSize.toFixed(1) + " MB");
        if (numSize > 1000) {
            numSize = numSize / 1000;
            strReturn = String(numSize.toFixed(1) + " GB");
        }
    }                
    return strReturn;
}
var i = 1;
function add_file(file,j,size) {
	var p=1
	//var j = p - 1;
	var box = document.getElementById('file_list');
	var flag1=false;
	var num = box.length;
	var file_exists = 0;
	for (x = 0; x < num; x++) {
		if (box.options[x].text == file && stringHasValue(box.options[x].text)) {
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertThisfilehasalreadybeenaddedtotheUploadList' javaScriptEscape='true' />", "error", '');
			document.getElementById('file_' + j).value = "";
			file_exists = 1;
			flag1 =true;
			break;
		}
	}
	strExt = file.substring(file.lastIndexOf('.'),file.length);
	if(stringHasValue(strExt)){
		//if(".txt" == strExt  || ".TXT" == strExt){
		  if(".txt" == strExt  || ".TXT" == strExt || ".xlsx" == strExt  || ".XLSX" == strExt){
			var arrayFiles = file.split(",");
			var sizeArrayFiles = arrayFiles.length;
			for(var x=0;x<arrayFiles.length;x++){
				for(var i=0;i < 15;i++){
					var s=i+1;
						if((document.getElementById('file'+i).innerHTML == "" || document.getElementById('file'+i).innerHTML =="Click Here to choose a File") && flag1==false){
							document.getElementById('file'+i).innerHTML = arrayFiles[x];
							document.getElementById('fileSize'+i).innerHTML = formatFileSize(size);
							
							document.getElementById('img'+i).innerHTML = '<img style="text-align: center;" onClick="fnRemoveCurFile('+i+')" height="15px" width="15px" src="images/icon_delete.png">';
							$('#file'+i).removeAttr('onClick');
							$('#file'+i).css("cursor","default");
							$('#file'+i).removeAttr("title");
							$('#img'+i).attr("title","Remove File");
							$('#img'+i).css("cursor","pointer");
							//document.getElementById('file'+s).innerHTML = "Click Here to choose a File";
							//$('#file'+s).attr("onClick","fnUPloaFile("+s+")");
							//$('#file'+s).css("cursor","pointer");
							//$('#file'+s).attr("title","Click Here to choose a File");
							break; 
						}
				}
			}
		}else{
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectavalidtxtfile' javaScriptEscape='true' />", "error", '');
			document.getElementById('file_' + j).value = "";
			file_exists = 1;
			return;
		}
	}
	if (file_exists == 0) {
		// For Internet Explorer
		try {
			el = document.createElement('<input type="file" class="file" style="cursor: hand;" name="filename" id="file_' + i + '" size="50" onChange="javascript:add_file(this.value);">');
		}
		// For other browsers
		catch (e) {
			el = document.createElement('input');
			el.setAttribute('type', 'file');
			el.setAttribute('name', 'filename'+ i);
			el.setAttribute('id', 'file_' + i);
			el.setAttribute('size', '50');
			el.setAttribute('class', 'file');
			el.setAttribute('onChange', 'javascript:add_file(this.value);');
		}
		document.getElementById('file_' + j).style.display = 'none';
		document.getElementById('files_div').appendChild(el);
		$('#file_list').append('<option value="file_'+j+'">'+file+'</option>');
		//box.options[num] = new Option(file, 'file_' + j);
		//fnEnableDiv('imgRemoveFiles','Remove All','javascript:remove_all_files();');
		if(file_exists >= 0){
			document.getElementById('btnSaveCloseUpload').style.display='block';
			document.getElementById('btnClose').style.display='none';
		}
		i++;
	}
}

function fnRemoveCurFile(i){
	var box = document.getElementById('file_list');
	var num = box.length;
	for (x = 0; x < num; x++){
		if(box.options[x].text == document.getElementById('file'+i).innerHTML){
			box.options[x].text = "";
		}
		
	}
	$('#file_'+i).val("");
	$('#fileSize'+i).val("");
	document.getElementById('file'+i).innerHTML = "";
	document.getElementById('img'+i).innerHTML = "";
	document.getElementById('fileSize'+i).innerHTML = "";
	for(var k=0;k<15;k++){
		var j = k+1;
		if(document.getElementById('file'+k).innerHTML == ""){
			if(document.getElementById('file'+j) && document.getElementById('file'+j).innerHTML !=""){
				document.getElementById('file'+k).innerHTML = document.getElementById('file'+j).innerHTML;
				document.getElementById('fileSize'+k).innerHTML = document.getElementById('fileSize'+j).innerHTML;
				if(document.getElementById('file'+j).innerHTML != "Click Here to choose a File"){
					document.getElementById('img'+k).innerHTML = '<img style="text-align: center;cursor:pointer" onClick="fnRemoveCurFile('+k+')" height="15px" width="15px" src="images/icon_delete.png">';
				}else{
					document.getElementById('img'+k).innerHTML = "";
				}
				document.getElementById('file'+j).innerHTML = "";
				document.getElementById('img'+j).innerHTML = "";
				document.getElementById('fileSize'+j).innerHTML = "";
			}
		}
		
	}
}
$( "#dialog1" ).draggable({ handle: ".wowwindow-controlbar" });

function enableRemoveSel(SelObj){
   SelObj.focus();
   selIndex = SelObj.selectedIndex;
   if(SelObj.selectedIndex != -1){
   	//fnEnableDiv('imgRemoveFile','Remove Sel','javascript:remove_file();');
		
   }
}
function closeWind(){
 window.close();
}
function browseClick(){
	var tmp = i-1;
	tmp = "file_"+tmp;
	var el = document.getElementById(tmp);
	el.click();
}
function fnClose(){
	document.getElementById('dialog1').style.display='none';
	document.getElementById('fadecontentdialog1').style.display='none';
	$('#commonOverlay').remove();
}

//File Upload
    $('#buttonUpload').on('click',function(){
         //$('#result').html('');
       var queryString = '';
       var flag=false;	
     	for(var a=0;a<15;a++){
	      	if(document.getElementById('file'+a).innerHTML != "Click Here to choose a File" && document.getElementById('file'+a).innerHTML != ""){
	      		flag=true;
	      		break;
	      	}
    	}
     	if(flag == false){
     		$.msgBox({
  				title:"<message:message code='error' javaScriptEscape='true' />",
  			    content:"Please select a valid file to upload",
  			    type:"error"
  			});
   		return false;
   	}
   var oMyForm = new FormData();
	var inputs = $("#frmFilesUpload input");
	var inp = document.getElementById('fileElementId');
	for(var i = 0; i < inp.files.length; ++i) {
	  var file = inp.files.item(i);
	  var name = "file_"+i;
      oMyForm.append(name, file);
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString="";
	queryString=queryString+'csrfPreventionSalt='+saltToken;

      	 showProgressBar();
      	 if(ajx_req1){
 		  	ajx_req1.abort();
 	   	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
         url: 'uploadFilesToFtp.html?'+queryString,
         data: oMyForm,
         dataType: 'text',
         processData: false,
         contentType: false,
         type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
         success: function(output){
         	if(output!=""){
         		hideProgressBar();
         		var el = document.createElement( 'div' );
               el.innerHTML = output;
               var out = $(el).find('#divResult').html();
   			if(out.indexOf("Success")>0){
    			$.msgBox({
    				title:"<message:message code='success' javaScriptEscape='true' />",
    			    content:out
    			});		        			
   				document.getElementById('btnSaveCloseUpload').style.display='none';
   				document.getElementById('topButtons').style.display='none';
   				document.getElementById('btnClose').style.display='block';
   				document.getElementById('file_list').diasabled = true;
   				for(var idc=0;idc<15;idc++){
    				$('#file'+(idc+1)).removeAttr('onClick');
    				$('#file'+(idc+1)).css('cursor','default');
    				$('#img'+(idc+1)).removeAttr('onclick');
    				$('#img'+(idc+1)).css('cursor','default');
    				
    			}
    		}else{
    			$.msgBox({
    				title:"<message:message code='error' javaScriptEscape='true' />",
    			    content:out,
    			    type:"error"
    			});
   				document.getElementById('btnSaveCloseUpload').style.display='block';
   				document.getElementById('btnClose').style.display='none';	        				
     	}		              	
      }else{
 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
      }
      
         }
       });
     });    	


function fnUPloaFile(idx){
	$('#file_'+idx).trigger('click');
}
function getFileData(myFile,idx){
	var inp = document.getElementById('fileElementId');
	for (var i = 0; i < inp.files.length; ++i) {
	  var name = inp.files.item(i).name;
	  var size = inp.files.item(i).size;
	  console.log(inp.files.item(i));
	  add_file(name,i,size);
	 }
}	              	
</script>
</head>
<body onLoad="window.focus()">
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="uploadFiles" /></div>	
 </div>
 <div class="slidingDivdialog1" style="display: block;position: 5px;overflow: none;border-color: #34549A;border-width: 2px;border-bottom-width: 2px";>
<FORM NAME="frmFilesUpload" METHOD="POST" id="frmFilesUpload" encoding ="multipart/form-data" enctype="multipart/form-data">
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<%if("QueryResults".equalsIgnoreCase(actionType)){%>
<div id="topButtons">
<table style="display:none" border="0" width="90%" align="center">
  <tr>
    <td id="tdApproverec" width="30%">
		<div align="right" id="files_div" style="cursor:hand; z-index: 1;">
	 		<%for(int ctr1=0;ctr1<15;ctr1++){ %>		
				<input type="file" class="file" id='file_<%=ctr1%>' name="myFile" style="display:none"  onChange="javascript:add_file(this.value);"/>
			<%}%>
		</div>
    </td>
</tr>
</table>
</div>
<%}%>
<br>
<table class="display1" id="gridtableID" style="width:96%;table-layout: fixed; overflow: hidden;">
<colgroup>
	        <col width="25%">
	        <col width="12%">
	        <col width="5%">
   		 </colgroup>
            <thead>
                <tr>
					<th class="ui-state-default" nowrap>File Name</th>
					<th class="ui-state-default" nowrap>File Size</th>
					<th class="ui-state-default" nowrap>Remove</th>
                </tr>
            </thead>
	        <tbody>
	        <%for(int ctr=0;ctr < 15;ctr++){%>
		        <tr id='<%=ctr%>n' <%if(ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				   <td id='file<%=ctr%>' style="padding-left:10px;font-family:Arial;font-size:10px;"></td>
				   <td id='fileSize<%=ctr%>' style="padding-right:50px;font-family:Arial;font-size:10px;" align="right"></td>
				   <td id='img<%=ctr%>' align="center"></td>
				</tr>
			<%} %>
	        </tbody>
</table>
<table width="100%" align="center">
	<tr>
		<td colspan="2"  align="center">
			<select name="file_list" id="file_list" size="10" style="width: 90%; height: 100px;display:none" onclick="enableRemoveSel(this);"  onfocus="enableRemoveSel(this);"></select>
	    </td>
	</tr>
</table>
</form>
<div id="btnSaveCloseUpload" style="display:none;background-color: #D4EEF9 !important">
<table border="0" width="340" align="center">
  <tr>
  <td width="70" id="tdRejectrec" > 
     <div class="upload">
        <input type="file" class="" id="fileElementId" name="files[]" size="20" multiple onchange="getFileData(this,'');">
    </div>
    </td>
    <td style="width:10%"></td>
	<td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
      	<a href="#" style="width:36px" class="button upload" id="buttonUpload" title="<message:message code="upload" />"  > <message:message code="upload" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width:36px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
</div>
<div id="btnClose" style="display:none;background-color: #D4EEF9 !important">
<table border="0" width="340" align="center">
    <tr>
  <td width="70" id="tdRejectrec" > 
     <div class="upload">
        <input type="file" class="" id="fileElementId" name="files[]" size="20" multiple onchange="getFileData(this,'');">
    </div>
    </td>
   <td style="width:10%"></td>
  <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width:30px" class="button clear" title="<message:message code="clear" />" onclick="fnUpload()"><message:message code="clear" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width:30px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
</div>
</div>
</body>
<script type="text/javascript">
hideProgressBar();
</script>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
		</script>
<%}}%>
<div id="divResult"><%=strResult%></div>
</html>