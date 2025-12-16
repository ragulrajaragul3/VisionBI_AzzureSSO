<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="../../taglib_includes.jsp" %>
<%@page import="com.vision.wb.WidgetWb"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.WidgetConfigurationVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page session="true" import="com.*, java.util.*, java.text.*"%>
<%@include file="MagnifierFunction.jsp"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
	int Ctr =0;
	int userPrefWidgetDataSize=0;
	int userPrefWidgetSize=0;
	ExceptionCode exceptionCode = null;
  	String strResult       = "";
  	String strSeverity = "";
  	WidgetConfigurationVb vObjMain = null;
  	WidgetConfigurationVb widgetConfigurationVb = new WidgetConfigurationVb();
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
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
		widgetConfigurationVb = (WidgetConfigurationVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		widgetConfigurationVb = (WidgetConfigurationVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	List<ReportStgVb> list = null;
	HttpSession httpses = request.getSession();
	if(httpses.getAttribute("pageLoadValues") != null){
		 list = (ArrayList)httpses.getAttribute("pageLoadValues");
	}
	VisionUsersVb context = (VisionUsersVb) httpses.getAttribute("userDetails");
%>
<script type="text/javascript" src="js/jquery-ui.js"></script>
<style>
.slidingDiv1{
	width:auto !important;
}
#partitle > .x-panel-bwrap > .x-panel-body{
	overflow:hidden !important;
}
#contentSpan{
	width:97%;
	display:block;
	text-align:left;
	border-bottom:1px solid #e3f1f8;
	padding:3px 0 3px 5px;
	padding-left:10px;
}
#sortable > div {
    background-color: #ffffff;
    float: left;
    margin: 5px;
    height: auto !important;
    box-shadow:5px 5px 0 #e3f1f8;
}
.panel {
    background-color: #ffffff;
    float: left;
    width: 48.5%;
}
.panel .widget-head {
    cursor: move;
    color: #62ac6e;
    width: 100%;
    height: 25px;
    position: relative;
    text-transform: none;
    width: 100%;
    z-index: 2;
	background: #e3f1f8 none repeat scroll 0 0;
	background-repeat: repeat-x !important;    
}
.panel .widget-content {
    background: none repeat scroll 0 0 #fff;
    color: #000;
    overflow: hidden;
    text-align: center;
}
.widget-content {
    width: calc(100% - 20px);
}
.widget-content {
    margin: 0 0 0 10px !important;
}
#configLeftDiv{
	background: blue repeating-linear-gradient(#e3f1f8, #e3f1f8 20px, white 20px, white 40px) repeat scroll 0 0;
    border: 1px solid #005a89;
    bottom: 10px;
    float: left;
    left: 10px;
    top: 60px;
    width: 22%;
    margin: 10px !important;
}
#current-files{
 	overflow:auto !important;
    position: inherit;
}
#configLeftDiv li {
    overflow-x: hidden !important;
    width: auto !important;
}
#item5 {
    width: 72.5%;
    float:left;
    height: 230px;
}	
.panel .widget-head h3 {
    color: #004e78 !important;
    float: left;
    padding: 3px 7px;
}
#contentSpan > a{
	text-decoration:none !important;
	color:#000;
	cursor:default;
}
#current-files li a{
    display: block;
    padding: 7px 0 7px 5px;
    text-decoration: none;
    color:#000;
    white-space:nowrap;
}
#configLeftDiv ul li:nth-child(odd){
	background:#e3f1f8;
}
#configLeftDiv ul li:nth-child(even){
	background:#FFF;
}
#sortable{
	border: 1px solid #005a89;
    float: left;
    margin-top:10px;
    width: 75%;
}
</style>
<script>
var dbStatus = '<%=widgetConfigurationVb.getDbStatus()%>';
screenVerificationReqd = 'false';
actionType = '<%=actionType%>';
recordMaker = '<%=widgetConfigurationVb.getMaker()%>';
recordIndicator = '0';
actionSeverity = '<%=strSeverity%>';

function WidgetData(){
	var panel1Array=new Array();
 	var panel2Array=new Array();
 	var panel3Array=new Array();
 	var panel4Array=new Array();
 	var panel5Array=new Array();

    for(var indx=1; indx<=5; indx++){
     	$('#panel'+indx+'_content > #contentSpan > a').each(function(){
		 var dataID =  $(this).attr('data-id');
		 if(indx == 1){
		 	panel1Array.push(dataID);
		 }else if(indx == 2){
			 panel2Array.push(dataID);
		 }else if(indx == 3){
	    	 panel3Array.push(dataID);
		 }else if(indx == 4){
			 panel4Array.push(dataID);
		 }else{
			 panel5Array.push(dataID);
		 }
		});
    }
     document.getElementById('panel1Widgets').value=panel1Array;
     document.getElementById('panel2Widgets').value=panel2Array;
     document.getElementById('panel3Widgets').value=panel3Array;
     document.getElementById('panel4Widgets').value=panel4Array;
     document.getElementById('panel5Widgets').value=panel5Array;
 }

 $(function () {
    $('#current-files li').draggable({
        containment: "#sortable",
        snap: true,
        snapMode: 'inner',
        snapTolerance: 32,
    	placeholder: 'placeholder',
		forcePlaceholderSize: true,
        revert: 'invalid',
        helper: function(ev, ui) {
	      var dragid=$(this).attr('id');
		  var methodname=$("#configLeftDiv ul li#"+dragid+"").attr('data-procedure');
		  if(dragid=='item1' || dragid=='item2' || dragid=='item3' || dragid=='item4' || dragid=='item5'){
	      		return $(this).clone();
	      	}else{
				return $(this).clone();
	      	}
	  	}
	});
	$("ul#current-files li").draggable({ handle: ".leftmenu",cursor: 'move'});
	
	$('#sortable div.panel,ul#current-files li').droppable({
 	     revert: 'invalid',
 	      drop: function (event, ui) {
 	    	  var _drop = $(this), 
	           _drag = $(ui.draggable),
	           _dropChildren = _drop.children(), //original drop children
	           _dragChilden = _drag.children(); //original drag children
	           var el = document.createElement( 'div' );
					 el.innerHTML = _drag.html();
			   var dragid=$(ui.draggable).attr('id');
	           var dropid=$(this).attr('id');
			   var dropidlevel=dropid.slice(-1); 

			   /*Condition for Double Width Flag*/
			   var widthDataID=$('a#'+dragid+'').attr('data-width');
			   if((dropid=="item1" || dropid=="item2" || dropid=="item3" || dropid=="item4") && (widthDataID=="Y")){
				   showAlert("<message:message code='error' javaScriptEscape='true' />", "It is a double width widget allowed only in panel 5", "error", '');
				   return false;
				}
 		       /*Condition for Double Height Flag*/
			   if((dropid=="item5") && (widthDataID=="N")){
				 showAlert("<message:message code='error' javaScriptEscape='true' />", "It is not a double width widget allowed only in panel 1,2,3,4", "error", '');
				 return false;
			   } 
			   /*Condition for allowing 5 widgets in each panel*/
			   if($('#panel'+dropidlevel+'_content > #contentSpan').length >=5){
				   showAlert("<message:message code='error' javaScriptEscape='true' />", "Only 5 widgets allowed in each panel", "error", '');
				   return false;
			    }	
	            /*check whether widget already exists*/
	             var availWidgetArray=new Array();
	             for(var indx=1; indx<=5; indx++){
	             	$('#panel'+indx+'_content > #contentSpan > a').each(function(){
	    				 var dataID =  $(this).attr('data-id');
	    				 availWidgetArray.push(dataID);
	    			});
	    	      }
				  var dropDataID=$('a#'+dragid+'').attr('data-id');
				  if(availWidgetArray.indexOf(dropDataID)>-1){
					showAlert("<message:message code='error' javaScriptEscape='true' />", "Widget Already exists", "error", '');
					return false;
				  } 
				   /*Append drag to drop panel*/	 
				   var dragHTML="<span id='contentSpan' >"+_drag.html()+"<img style='float:right;cursor:pointer;' id="+dropidlevel+" onClick='fnRemove("+dropidlevel+");' src='images/icon_delete.png'/></span>";
				   $('#panel'+dropidlevel+'_content').append(dragHTML);
				   $('#panel'+dropidlevel+'_content > span').each(function(i){
						$(this).attr('class',"contentSpan"+i+"");
					});
				   $('#panel'+dropidlevel+'_content > span > img').each(function(i){
						$(this).attr('onClick','fnRemove('+dropidlevel+','+i+')');
				   });
				   if(dropidlevel==5){
				    $('#panel'+dropidlevel+'_content > span').each(function(i){
						$(this).find('a').removeAttr('style');
					});
				   }
				   WidgetData();
	 	     }
	    });
 });

function fnRemove(panelLevel,rmID){
   $('#panel'+panelLevel+'_content > .contentSpan'+rmID+'').remove();
   WidgetData();
   return false;
}
function fnClear(){
	fnSubmitForm("clearWidgetConfiguration.html","frmWidgetsConfiguration");
}
function disableKeyFields(disableValue){
	document.frmWidgetsConfiguration.txtVisionId.disabled = disableValue;
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryWidgetConfiguration.html","frmWidgetsConfiguration");
}
function fnVisionIdLocal(txtUserId, txtUserIdDescription,title){
	var userId = document.getElementById(txtUserId).value;
	var query = "SELECT VISION_ID, USER_NAME FROM Vision_Users_New WHERE USER_STATUS = 0 AND ENABLE_WIDGETS = 'Y'";
	if(stringHasValue(userId)){
		query =  query+" AND VISION_ID LIKE ___"+userId+"---! ";
	}
	width1 = 100;
	width3 = 360;
	query = query + " ORDER BY VISION_ID";
	fnQueryString(txtUserId, '', txtUserIdDescription, "<message:message code='visionId'/>", "<message:message code='userName'/>", '', title, query, 0);
}
function fnAdd(){
	var panelString1 = document.getElementById("panel1Widgets").value;
	var panelString2 = document.getElementById("panel2Widgets").value;
	var panelString3 = document.getElementById("panel3Widgets").value;
	var panelString4 = document.getElementById("panel4Widgets").value;
	var panelString5 = document.getElementById("panel5Widgets").value;
	if(!stringHasValue(document.getElementById('txtVisionId').value)){
		showAlert("<message:message code='visionId' javaScriptEscape='true' />", "<message:message code='alertVisionId' javaScriptEscape='true' />", "error", 'txtVisionId');
		return;
	}
	if(!stringHasValue(panelString1) && !stringHasValue(panelString2) &&
		!stringHasValue(panelString3) && !stringHasValue(panelString4) 
		&& !stringHasValue(panelString5)){
		alert("select atlease one report ");
		return;
	}
	fnSubmitForm("addWidgetConfiguration.html","frmWidgetsConfiguration");
}
function fnModify(){
	var panelString1 = document.getElementById("panel1Widgets").value;
	var panelString2 = document.getElementById("panel2Widgets").value;
	var panelString3 = document.getElementById("panel3Widgets").value;
	var panelString4 = document.getElementById("panel4Widgets").value;
	var panelString5 = document.getElementById("panel5Widgets").value;
	if(!stringHasValue(document.getElementById('txtVisionId').value)){
		showAlert("<message:message code='visionId' javaScriptEscape='true' />", "<message:message code='alertVisionId' javaScriptEscape='true' />", "error", 'txtVisionId');
		return;
	}
	if(!stringHasValue(panelString1) && !stringHasValue(panelString2) &&
		!stringHasValue(panelString3) && !stringHasValue(panelString4) 
		&& !stringHasValue(panelString5)){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "Select atlease one report", "error", '');
		return;
	}	
	fnSubmitForm("modifyWidgetConfiguration.html","frmWidgetsConfiguration");
}
function fnDelete(){
	fnSubmitForm("deleteWidgetConfiguration.html","frmWidgetsConfiguration");
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryWidgetConfiguration.html","frmWidgetsConfiguration");	
	<%}else{%>
	if(stringHasValue(sessionStorage.getItem("popup"))){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertDoyouwanttorefreshthepopup' javaScriptEscape='true' />",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	fnClickYes();
		        }else{
		        	fnClickNo();
		        }
		    }
		});
		return;
	}else{
		fnClickYes();
	}
<%}%>
}
function fnClickYes(){
	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontent').removeAttr('style');
        $('#lightcontent').css('display','block');
        $('#lightcontent').css('cursor','move');
        $('#lightcontent').css('z-index','1002');
        var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
    }
	var queryString='';
	queryString = $("#frmWidgetsConfiguration").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupWidgetConfiguration.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
 	  		document.getElementById('lightcontent').style.display='none';
			document.getElementById('fadecontent').style.display='none';	
          		showProgressBar();
        	  }, complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontent').style.display='block';
			document.getElementById('fadecontent').style.display='block';		
       	  }, success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 sessionStorage.setItem("popup",output);
			 	 $('#lightcontent').html(output);
		      }else{
		 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>"/></p>');
		      }
 			}
	  });
}

function loadWidgetsData(){
	 for(var indx=1; indx<=5; indx++){
		 var panelVal=document.getElementById('panel'+indx+'Widgets').value;
		 var actualPanelVal=panelVal.split(",");
		 var len=actualPanelVal.length;
		 for(var idx=0;idx<len;idx++){
			if(stringHasValue(actualPanelVal[idx])){
				var widgetDesc = document.getElementById('txtReport'+actualPanelVal[idx]+'').value;
				if(indx == 1){
				   /*Append drag to drop panel*/
				   var dragHTML="<span id='contentSpan' ><a style='color:blue;' data-id="+actualPanelVal[idx]+">"+widgetDesc+"</a><img style='float:right;' id="+indx+" onClick='fnRemove("+indx+");' src='images/icon_delete.png'/></span>";
				   $('#panel'+indx+'_content').append(dragHTML);
				   $('#panel'+indx+'_content > span').each(function(i){
						$(this).attr('class',"contentSpan"+i+"");
					});
				   $('#panel'+indx+'_content > span > img').each(function(i){
						$(this).attr('onClick','fnRemove('+indx+','+i+')');
					});
				}else if(indx == 2){
					var dragHTML="<span id='contentSpan' ><a style='color:blue;' data-id="+actualPanelVal[idx]+">"+widgetDesc+"</a><img style='float:right;' id="+indx+" onClick='fnRemove("+indx+");' src='images/icon_delete.png'/></span>";
					$('#panel'+indx+'_content').append(dragHTML);
					$('#panel'+indx+'_content > span').each(function(i){
						$(this).attr('class',"contentSpan"+i+"");
					});
					$('#panel'+indx+'_content > span > img').each(function(i){
						$(this).attr('onClick','fnRemove('+indx+','+i+')');
					});
				}else if(indx == 3){
					var dragHTML="<span id='contentSpan' ><a style='color:blue;' data-id="+actualPanelVal[idx]+">"+widgetDesc+"</a><img style='float:right;' id="+indx+" onClick='fnRemove("+indx+");' src='images/icon_delete.png'/></span>";
					$('#panel'+indx+'_content').append(dragHTML);
					$('#panel'+indx+'_content > span').each(function(i){
						$(this).attr('class',"contentSpan"+i+"");
					});
					$('#panel'+indx+'_content > span > img').each(function(i){
						$(this).attr('onClick','fnRemove('+indx+','+i+')');
					});
				}else if(indx == 4){
					var dragHTML="<span id='contentSpan' ><a style='color:blue;' data-id="+actualPanelVal[idx]+">"+widgetDesc+"</a><img style='float:right;' id="+indx+" onClick='fnRemove("+indx+");' src='images/icon_delete.png'/></span>";
					$('#panel'+indx+'_content').append(dragHTML);
					$('#panel'+indx+'_content > span').each(function(i){
						$(this).attr('class',"contentSpan"+i+"");
					});
					$('#panel'+indx+'_content > span > img').each(function(i){
						$(this).attr('onClick','fnRemove('+indx+','+i+')');
					});
				}else{
					var dragHTML="<span id='contentSpan' ><a style='color:blue;' data-id="+actualPanelVal[idx]+">"+widgetDesc+"</a><img style='float:right;' id="+indx+" onClick='fnRemove("+indx+");' src='images/icon_delete.png'/></span>";
					$('#panel'+indx+'_content').append(dragHTML);
					$('#panel'+indx+'_content > span').each(function(i){
						$(this).attr('class',"contentSpan"+i+"");
					});
					$('#panel'+indx+'_content > span > img').each(function(i){
						$(this).attr('onClick','fnRemove('+indx+','+i+')');
					});
				}
			}
		}
	}
}
$(document).ready(function(){
	var partitleheight=$('#partitle > .x-panel-bwrap > .x-panel-body').height();
	var centerheight=$('#center').height();
	var tabheight=$('#frmWidgetsConfiguration > #tableID').height();
	var actPartitleheight=partitleheight-tabheight-30+"px";
	$('#current-files').height(actPartitleheight);
	 
	setTimeout(function(){
		var partitleheight=$('#partitle > .x-panel-bwrap > .x-panel-body').height();
		var centerheight=$('#center').height();
		var tabheight=$('#frmWidgetsConfiguration > #tableID').height();
		var actPartitleheight=partitleheight-tabheight-30+"px";
		$('#current-files').height(actPartitleheight);
		$('#sortable').height(actPartitleheight);
		var configLeftDivHeight=$('#configLeftDiv').height();
		var sortable=$('#sortable').height();
		var sortabletarget=sortable/3-37;
		$('.panel .widget-content').height(sortabletarget+"px");
	}, 1000);
});

$(window).resize(function(){
	var partitleheight=$('#partitle > .x-panel-bwrap > .x-panel-body').height();
	var centerheight=$('#center').height();
	var tabheight=$('#frmWidgetsConfiguration > #tableID').height();
	var actPartitleheight=partitleheight-tabheight-30+"px";
	$('#current-files').height(actPartitleheight);
	$('#sortable').height(actPartitleheight);
	var configLeftDivHeight=$('#configLeftDiv').height();
	var sortable=$('#sortable').height();
	var sortabletarget=sortable/3-37;
	$('.panel .widget-content').height(sortabletarget+"px");
});

</script>
<form  action="post" name="frmWidgetsConfiguration" id="frmWidgetsConfiguration">
	<input type='hidden' name="panel1Widgets" id="panel1Widgets" value="<%=widgetConfigurationVb.getPanel1Widgets()%>"/>
	<input type='hidden' name="panel2Widgets" id="panel2Widgets" value="<%=widgetConfigurationVb.getPanel2Widgets()%>"/>
	<input type='hidden' name="panel3Widgets" id="panel3Widgets" value="<%=widgetConfigurationVb.getPanel3Widgets()%>"/>
	<input type='hidden' name="panel4Widgets" id="panel4Widgets" value="<%=widgetConfigurationVb.getPanel4Widgets()%>"/>
	<input type='hidden' name="panel5Widgets" id="panel5Widgets" value="<%=widgetConfigurationVb.getPanel5Widgets()%>"/>
	
	<input type='hidden' name="panel1WidgetsNames" id="panel1WidgetsNames" value="<%=widgetConfigurationVb.getPanel1WidgetsName()%>"/>
	<input type='hidden' name="panel2WidgetsNames" id="panel2WidgetsNames" value="<%=widgetConfigurationVb.getPanel2WidgetsName()%>"/>
	<input type='hidden' name="panel3WidgetsNames" id="panel3WidgetsNames" value="<%=widgetConfigurationVb.getPanel3WidgetsName()%>"/>
	<input type='hidden' name="panel4WidgetsNames" id="panel4WidgetsNames" value="<%=widgetConfigurationVb.getPanel4WidgetsName()%>"/>
	<input type='hidden' name="panel5WidgetsNames" id="panel5WidgetsNames" value="<%=widgetConfigurationVb.getPanel5WidgetsName()%>"/>

<table border="0" id="tableID" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap><message:message code='visionId'/>&nbsp;</td>
		<td>
			<input class=" x-form-text x-form-field"  maxlength="6" value="<%=widgetConfigurationVb.getVisionId()==0?"": widgetConfigurationVb.getVisionId()%>"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			id="txtVisionId" type="text" autocomplete="off" name="visionId" style="width: 150px;text-align: right;" >
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnVisionIdLocal('txtVisionId', 'txtVisionName', '', '<message:message code='visionId' />')" />
		</td>
		<td nowrap  style="padding-left:20px;"><message:message code='name'/>&nbsp;</td>
		<td>
			<input readonly="readonly" class=" x-form-text x-form-field"  id="txtVisionName" value="<%=widgetConfigurationVb.getUserName()== null?"": widgetConfigurationVb.getUserName()%>" type="text" autocomplete="off" name="userName" style="width: 300px;" >
		</td>		
	</tr>
</table>

<div id="configLeftDiv">
	<ul id="current-files" data-theme="d" data-animate="true" data-icon="false" data-divider-theme="d" data-inset="true"  data-role="listview" style="overflow:auto; ">
	 	<% if (list != null && list.size()>0){
	   		 for (Ctr = 0; Ctr < list.size(); Ctr++){
				  ReportStgVb	vObjWidget = (ReportStgVb) list.get(Ctr);
		 %>
		<li id="side<%=Ctr%>" data-id='<%=vObjWidget.getDataColumn1()%>' data-title='<%=vObjWidget.getDataColumn2()%>' data-height='<%=vObjWidget.getDataColumn7()%>' data-width='<%=vObjWidget.getDataColumn6()%>' data-procedure='<%=vObjWidget.getDataColumn3()%>'   class="<%=vObjWidget.getDataColumn6()%>"><a id="side<%=Ctr%>" data-height='<%=vObjWidget.getDataColumn7()%>' data-width='<%=vObjWidget.getDataColumn6()%>'  data-id='<%=vObjWidget.getDataColumn1()%>' <%if("Y".equalsIgnoreCase(vObjWidget.getDataColumn6())){%>	style="background-image: linear-gradient(to right bottom, #29abe1 0%, #29abe1 100%) !important;background-image: -ms-linear-gradient(to right bottom, #0bd0de 0%, #0bd0de 100%) !important;background-image: -ms-linear-gradient(top left, #0bd0de 0%, #0bd0de 100%);background-image: -moz-linear-gradient(top left, #0bd0de 0%, #0bd0de 100%);background-image: -o-linear-gradient(top left, #0bd0de 0%, #0bd0de 100%);background-image: -webkit-gradient(linear, left top, right bottom, color-stop(0, #0bd0de), color-stop(1, #0BD0DE));background-image: -webkit-linear-gradient(top left, #0bd0de 0%, #0BD0DE 100%);background-image: linear-gradient(to bottom right, 0bd0de 0%, #0BD0DE 100%);filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#0bd0de', endColorstr='#0BD0DE');" <%}%>
 			href="#" class="leftmenu"><%=vObjWidget.getDataColumn2()%></a><span class="icon" id="<%=vObjWidget.getDataColumn7()%>" style="display:none;"><%=vObjWidget.getDataColumn3()%></span></li>
		<input type="hidden" name="txtReportside<%=Ctr%>" id="txtReportside<%=Ctr%>" value="<%=vObjWidget.getDataColumn1()%>"/>
		<input type="hidden" name="txtReport<%=vObjWidget.getDataColumn1()%>" id="txtReport<%=vObjWidget.getDataColumn1()%>" value="<%=vObjWidget.getDataColumn3()%>"/>
			<%}
		 }%>  
	</ul>
</div>
<div id="sortable">
	 <div id="item1" class="panel" style="display:block;">
		<div class="widget-head" id="panel1_header">
			<h3 class="panel1_content" id="widget-head-content" >Panel 1</h3>
	 	</div>
	 	<div id="panel1_content" class="widget-content" style="height: 100px; overflow: auto;"></div>
	</div>
	<div id="item2" class="panel" style="display:block;">
		<div class="widget-head" id="panel2_header">
			<h3 class="panel2_content" id="widget-head-content" >Panel 2</h3>
	 	</div>
	 	<div id="panel2_content" class="widget-content" style="height: 100px; overflow: auto;"></div>
	</div>
	<div id="item3" class="panel" style="display:block;">
		<div class="widget-head" id="panel3_header">
			<h3 class="panel3_content" id="widget-head-content" >Panel 3</h3>
	 	</div>
	 	<div id="panel3_content" class="widget-content" style="height: 100px; overflow: auto;"></div>
	</div>
	<div id="item4" class="panel" style="display:block;">
		<div class="widget-head" id="panel4_header">
			<h3 class="panel4_content" id="widget-head-content" >Panel 4</h3>
	 	</div>
	 	<div id="panel4_content" class="widget-content" style="height: 100px; overflow: auto;"></div>
	</div>
	<div id="item5" class="panel" style="display:block;width:98%;">
		<div class="widget-head" id="panel5_header">
			<h3 class="panel5_content" id="widget-head-content" >Panel 5</h3>
	 	</div>
	 	<div id="panel5_content" class="widget-content" style="height: 100px; overflow: auto;"></div>
	</div> 
</div>
</form>
<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>


<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
				<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="widgetConfiguration" />&nbsp;<message:message code="query" /></span>
	</div>
	<div class="slidingDiv"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if (!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0) {
		if ("F".equalsIgnoreCase(strSeverity)) {%>
		<script>
			actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
			<%if(exceptionCode.getErrorCode()==16){%>
				actionType = 'Delete';
			<%}%>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>
	<%} else if ("S".equalsIgnoreCase(strSeverity)) {%>
		<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmWidgetsConfiguration.elements.length;
				for (i = 0; i < limit; i++) {
					document.frmWidgetsConfiguration.elements[i].disabled = true;
				}
				loadWidgetsData();
		</script>
	<%}}
	
	if("QueryResults".equalsIgnoreCase(actionType)){%>
		<script>
			loadWidgetsData();
		</script>
	<%} %>
