<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.ProductLevelsWb"%>
<%@page import="com.vision.vb.ProductLevelsVb"%>
<%@page import="com.vision.vb.ProductLevelVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList queryResult  = null;
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	ProductLevelsVb productLevel01Vb = new ProductLevelsVb();
	 ProductLevelsVb productLevel02Vb = new ProductLevelsVb();
	 ProductLevelsVb productLevel03Vb = new ProductLevelsVb();
	 ProductLevelsVb productLevel04Vb= new ProductLevelsVb();
	
	ExceptionCode exceptionCode = null;
	ProductLevelVb productLevelsVb = new ProductLevelVb();
	ProductLevelsVb   vObjMain= new ProductLevelsVb();
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
     if(request.getAttribute("queryPopupList") != null){
 		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		vObjMain = (ProductLevelsVb)arrListMain.get(0);
 	}
 	if(request.getAttribute("ExceptionCode")!=null){
 		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
 		arrListMain = (ArrayList)exceptionCode.getOtherInfo();
 		strResult = exceptionCode.getErrorMsg();
 		intRecCount = arrListMain.size();
 		vObjMain = (ProductLevelsVb)arrListMain.get(0);
 	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
 %>
<script>
$(function(){ // DOM READY shorthand

	$('#show_hide').click(function( e ){
        e.preventDefault();
       	if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        }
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
    });
});

$( "#lightcontent" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});


function fnAppValidToSubmit(){
	var intCount =document.frm_winpopup.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frm_winpopup.elements[intLoop].checked == true &&
			document.frm_winpopup.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}

function fnSubmit(strcategoryvalue){
	showProgressBar();
	$( ".display1 tr" ).each(function() {
		 if( ($(this).css("background-color") == "rgb(77, 96, 150)") || ($(this).css("background-color") == "#4d6096")) {
				sessionStorage.setItem("CheckOperation",'Yes');
	 	 }
 	 }); 	
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';		

	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	  var mydata = $("form#frm_winpopup").serialize();
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            beforeSend: function (){
           		    showProgressBar();
        	  	},complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
       	  		},success: function(response, textStatus, xhr) {
	               $('#lightcontent').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}

function fnClose(){
	top.opener.document.frmProductLevels.htxtshowpopup.value = "false";
}
function displayDetails(varproductCurrentLevel,varproductNextLevel,highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmProductLevels.txtProductLevel01.disabled = false;
	document.frmProductLevels.txtProductLevel01.value = varproductCurrentLevel;
	document.frmProductLevels.txtProductLevel02.disabled = false;
	document.frmProductLevels.txtProductLevel02.value = varproductNextLevel;
	document.frmProductLevels.txtProductLevel03.disabled = false;
	document.frmProductLevels.txtProductLevel03.value = "";
	document.frmProductLevels.txtProductLevel04.disabled = false;
	document.frmProductLevels.txtProductLevel04.value = "";
	document.frmProductLevels.txtProductLevel05.disabled = false;
	document.frmProductLevels.txtProductLevel05.value = "";
	fnSubmitVT();
	
}
function navPage(d){
	var index = parseInt(document.getElementById("txtInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
function refreshDataProvider(start){
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	document.getElementById("txtInternalStatus").value = start;  
   	queryString = $("#frm_winpopup").serialize()+"&"+$("#frmOucLevels").serialize();
   	 

   		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupProductLevels.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
	         	    showProgressBar();
	      	  },complete: function (){
			       	hideProgressBar();
			       	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
	     	  },success: function(output) {
			 	 if(output!=""){
				 	$('#lightcontent').html(output);
				 	sessionStorage.setItem("popup",output);
			      }else{
			 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}

</script>
<FORM NAME="frm_winpopup" METHOD="POST" id="frm_winpopup">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<!-- Query Based on main page fields -->
<input type="hidden" name="productLevel01Vb.productCurrentLevel" id="txtProductLevel01" value="<%=vObjMain.getProductLevel01Vb().getProductCurrentLevel()%>"/>
<input type="hidden" name="productLevel01Vb.productNextLevel" id="txtProductLevel02" value="<%=vObjMain.getProductLevel01Vb().getProductNextLevel()%>"/>
<input type="hidden" name="productLevel01Vb.productCurrentLevelDesc" id="txtProductLevel01Desc" value="<%=vObjMain.getProductLevel01Vb().getProductCurrentLevelDesc()%>"/>
<input type="hidden" name="productLevel01Vb.productLevelStatus" id="lstProductLevelStatus1" value="<%=vObjMain.getProductLevel01Vb().getProductLevelStatus()%>"/>          
<input type="hidden" name="productLevel01Vb.recordIndicator" id="lstRecordIndicator1" value="<%=vObjMain.getProductLevel01Vb().getRecordIndicator()%>"/>

<input type="hidden" name="productLevel02Vb.productCurrentLevel"id="txtProductLevel02" value="<%=vObjMain.getProductLevel02Vb().getProductCurrentLevel()%>"/>
<input type="hidden" name="productLevel02Vb.productNextLevel" id="txtProductLevel03" value="<%=vObjMain.getProductLevel02Vb().getProductNextLevel()%>"/>
<input type="hidden" name="productLevel02Vb.productCurrentLevelDesc" id="txtProductLevel02Desc" value="<%=vObjMain.getProductLevel02Vb().getProductCurrentLevelDesc()%>"/>
<input type="hidden" name="productLevel02Vb.productLevelStatus" id="lstProductLevelStatus2"  value="<%=vObjMain.getProductLevel02Vb().getProductLevelStatus()%>"/>          
<input type="hidden" name="productLevel02Vb.recordIndicator" id="lstRecordIndicator2" value="<%=vObjMain.getProductLevel02Vb().getRecordIndicator()%>"/>

<input type="hidden" name="productLevel03Vb.productCurrentLevel" id="txtProductLevel03"value="<%=vObjMain.getProductLevel03Vb().getProductCurrentLevel()%>"/>
<input type="hidden" name="productLevel03Vb.productNextLevel" id="txtProductLevel04" value="<%=vObjMain.getProductLevel03Vb().getProductNextLevel()%>"/>
<input type="hidden" name="productLevel03Vb.productCurrentLevelDesc" id="txtProductLevel03Desc" value="<%=vObjMain.getProductLevel03Vb().getProductCurrentLevelDesc()%>"/>
<input type="hidden" name="productLevel03Vb.productLevelStatus" id="lstProductLevelStatus3"  value="<%=vObjMain.getProductLevel03Vb().getProductLevelStatus()%>"/>          
<input type="hidden" name="productLevel03Vb.recordIndicator" id="lstRecordIndicator3" value="<%=vObjMain.getProductLevel03Vb().getRecordIndicator()%>"/>

<input type="hidden" name="productLevel04Vb.productCurrentLevel" id="txtProductLevel04" value="<%=vObjMain.getProductLevel04Vb().getProductCurrentLevel()%>"/>
<input type="hidden" name="productLevel04Vb.productNextLevel" id="txtProductLevel05" value="<%=vObjMain.getProductLevel04Vb().getProductNextLevel()%>"/>
<input type="hidden" name="productLevel04Vb.productCurrentLevelDesc" id="txtProductLevel04Desc"  value="<%=vObjMain.getProductLevel04Vb().getProductCurrentLevelDesc()%>"/>
<input type="hidden" name="productLevel04Vb.productLevelStatus" id="lstProductLevelStatus4"   value="<%=vObjMain.getProductLevel04Vb().getProductLevelStatus()%>"/>          
<input type="hidden" name="productLevel04Vb.recordIndicator" id="lstRecordIndicator4"  value="<%=vObjMain.getProductLevel04Vb().getRecordIndicator()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="productlevelsquery" /></div>
 </div>
	<div class="slidingDiv" style="display: block;">
	
		 <table class="display1" id="gridtableID" style="width:560px;table-layout: fixed; overflow: hidden;">
		 <colgroup>
	       <col width="100px">
	       <col width="320px">
	       <col width="100px">
   		 </colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="productLevel01" /></th>
				<th class="ui-state-default" nowrap><message:message code="level1description" /></th>
				<th class="ui-state-default" nowrap><message:message code="productLevel02" /></th>
                </tr>
            </thead>
	        <tbody>
	        
	        <%if ((intRecCount  == 2) && ("".equalsIgnoreCase(strSeverity)) && index==1 ){%>
			<%productLevelsVb= (ProductLevelVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				displayDetails('<%=productLevelsVb.getProductCurrentLevel()%>','<%=productLevelsVb.getProductNextLevel()%>',0);
			</script>	
			<%} else if (intRecCount > 1){
				for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
					
					/*if (intDisplaySize != 0){
						// If the total record is > display range, then remove the Last record from the array List
						if (Ctr == intDisplaySize){
							break;
						}
					}*/%>
<!-- 					All the Key to be Added Here -->
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%productLevelsVb = (ProductLevelVb) arrListMain.get(Ctr);%>
		<td id="t">
			<a id="aID" title="<%=((productLevelsVb.getProductCurrentLevel().length()>=23)?productLevelsVb.getProductCurrentLevel():"")%>" href="javascript:displayDetails('<%=productLevelsVb.getProductCurrentLevel()%>','<%=productLevelsVb.getProductNextLevel()%>','<%=Ctr %>n');"> <%=((productLevelsVb.getProductCurrentLevel().length()>23)?productLevelsVb.getProductCurrentLevel().substring(0, 23)+"..":productLevelsVb.getProductCurrentLevel())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((productLevelsVb.getProductCurrentLevelDesc().length()>=23)?productLevelsVb.getProductCurrentLevelDesc():"")%>" href="javascript:displayDetails('<%=productLevelsVb.getProductCurrentLevel()%>','<%=productLevelsVb.getProductNextLevel()%>','<%=Ctr %>n');"><%=((productLevelsVb.getProductCurrentLevelDesc().length()>45)?productLevelsVb.getProductCurrentLevelDesc().substring(0, 45)+"..":productLevelsVb.getProductCurrentLevelDesc())%></a>
			
		</td>
		<td id="t">
			<a id="aID" title="<%=((productLevelsVb.getProductNextLevel().length()>=23)?productLevelsVb.getProductNextLevel():"")%>" href="javascript:displayDetails('<%=productLevelsVb.getProductCurrentLevel()%>','<%=productLevelsVb.getProductNextLevel()%>','<%=Ctr %>n');"><%=((productLevelsVb.getProductNextLevel().length()>23)?productLevelsVb.getProductNextLevel().substring(0, 23)+"..":productLevelsVb.getProductNextLevel())%></a>
		
		    <input type="hidden" name="txtProductLevel01<%=Ctr%>" value="<%=vObjMain.getProductLevel04Vb().getProductCurrentLevel()%>"/>
		    <input type="hidden" name="txtProductLevel02<%=Ctr%>" value="<%=vObjMain.getProductLevel02Vb().getProductCurrentLevel()%>"/>
		    <input type="hidden" name="txtProductLevel03<%=Ctr%>" value="<%=vObjMain.getProductLevel03Vb().getProductCurrentLevel()%>"/>
		    <input type="hidden" name="txtProductLevel04<%=Ctr%>" value="<%=vObjMain.getProductLevel04Vb().getProductCurrentLevel()%>"/>
			<input type="hidden" name="txtProductLevel05<%=Ctr%>" value="<%=productLevelsVb.getProductNextLevel()%>"/>
			<input type="hidden" name="htxtmaker<%=Ctr%>" id="htxtmaker<%=Ctr%>"value="<%=vObjMain.getMaker()%>"/>
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=3 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>

<!-- For Grid -->
<%if(intRecCount<21){
  //Ctr = Ctr+2;
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
  	
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}
  } %>		 
	</tbody>
	</table>
<% if (intRecCount > 1){%>
	<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}
 if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		}
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
		}
					
		</script>
<%}}%>
<%if (intApproveEnabling == 1){%>
<%@include file="buttonsbulk.jsp"%>
<%}else if (intRecCount > 0){%>
 	<script>
  		
 	</script>
<%}%>
</div>
</FORM>
	
	