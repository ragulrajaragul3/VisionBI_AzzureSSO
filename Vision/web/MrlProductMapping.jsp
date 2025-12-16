<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.MrlProductMappingVb"%>
<%@page import="com.vision.vb.LvOffsetsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "QueryResults";
  	String strResult          = "";
  	String strSeverity        = "S";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<LvOffsetsVb> lvOffsetsAC     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	ExceptionCode exceptionCode = null;
	ArrayList<MrlProductMappingVb> mrlLinesAc = null;
	ArrayList<MrlProductMappingVb> productsAC = null;
	ArrayList<MrlProductMappingVb> mrlProductMappingAC = null;
	int queryPopupLength = -1;
	VisionUsersVb visionUserVb = null;
	if(session.getAttribute("userDetails")!=null)
		visionUserVb = (VisionUsersVb)session.getAttribute("userDetails");
	else
		visionUserVb = new VisionUsersVb();
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(session.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)session.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			mrlLinesAc = (ArrayList) list.get(0);
			productsAC = (ArrayList) list.get(1);

		}
	}
	if(request.getAttribute("loadMrlProductMapData") != null){
		mrlProductMappingAC = (ArrayList)request.getAttribute("loadMrlProductMapData");	
	}
	
	if("Clear".equalsIgnoreCase(actionType)){
		lvOffsetsAC = new ArrayList();
		LvOffsetsVb lvOffsetsVb = new LvOffsetsVb();
		lvOffsetsAC.add(lvOffsetsVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			lvOffsetsAC = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = lvOffsetsAC.size();
	}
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
		actionType = exceptionCode.getActionType();
		mrlProductMappingAC = (ArrayList)exceptionCode.getResponse(); 
	}
	boolean approveEnable = false;
	boolean pendinRecor = false;
	int recordCount = 0;
	for (MrlProductMappingVb parentVb:  mrlProductMappingAC){
		if(parentVb.getChildren() != null && parentVb.getChildren().size() > 0){
			for (MrlProductMappingVb childVb: parentVb.getChildren()){
				recordCount++;
				if(childVb.getMaker() != visionUserVb.getVisionId() 
					&& childVb.getMrlLine().lastIndexOf("999") != (childVb.getMrlLine().length()-3)){
					approveEnable =  true;
				}
			}
		}
	}
	for (MrlProductMappingVb parentVb:  mrlProductMappingAC){
		if(parentVb.getChildren() != null && parentVb.getChildren().size() > 0){
			for(MrlProductMappingVb childVb: parentVb.getChildren()){
				if(childVb.getRecordIndicator() != 0){
					pendinRecor =  true;
				}
			}
		}
	}
	String strLastMove     = "";
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>

<style>
table#demoRates tbody tr td{
	padding:2px;
}
table#demoRates tbody tr th{
	padding:2px;
}
</style>
<script>
var pendingExits = '<%=pendinRecor%>';
var approveExits = '<%=approveEnable%>';
screenVerificationReqd = true;
actionType = '<%=actionType%>';
dynamicRowsSize = 0;
isSpecialScreen = true;
window.history.forward(-1);
function fnSubmitPP(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryMrlProductMapping.html","frmMrlProductMappings");
	/* var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	document.frmMrlProductMappings.action="queryMrlProductMapping.html";
	document.frmMrlProductMappings.method="POST";
	document.frmMrlProductMappings.submit(); */
}
var ajx_req1;
function fnReview(){
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
       fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMrlProductMapping.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
	 	  	 document.getElementById('lightcontentreview').style.display='none';
			 document.getElementById('fadecontentreview').style.display='none';	
        	 showProgressBar();
     	  },complete: function (){
	         hideProgressBar();
	         document.getElementById('lightcontentreview').style.display='block';
			 document.getElementById('fadecontentreview').style.display='block';	
			 $('#lightcontentreview').css('width','97%');
			 $('#lightcontentreview').css('left','1%');
		     $('body').append('<div id="commonOverlay"></div>');
    	  },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentreview').html(output);
		      }else{
		 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
 		  }
	  });
}
function disableKeyFields(booleanValue){
	
}
function fnReject(){
	fnSubmitForm("rejectMrlProductMapping.html","frmMrlProductMappings");
}
function fnApprove(){
	fnSubmitForm("approveMrlProductMapping.html","frmMrlProductMappings");
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("MrlProductMapping.htm","frmMrlProductMappings");
}
function fnSave(){
	fnSubmitForm("modifyMrlProductMapping.html","frmMrlProductMappings");
}
function buttAssociate(){
	 var count1 = $("#mrlLines :selected").length;
     var count = $("#mrlProduct :selected").length;
	    if(count==0 || count1==0){
			if(count1==0){
				showAlert("<message:message code='mrlLine' javaScriptEscape='true' />", "<message:message code='alertMRLLinesrecord' javaScriptEscape='true' />", 'error', '');
				return false;
			}else if(count==0){
				showAlert("<message:message code='product' javaScriptEscape='true' />", "<message:message code='alertProductRecord' javaScriptEscape='true' />", 'error', '');
				return false;
			}
      }
	  var recCnt = document.getElementById('htxtCount').value
	  var mrl=document.getElementById('mrlLines').value;
	  var val=mrl.split("-");
	  		  mrlid=val[0];
      var i=0;
	  var mrlProduct1 = "";
      var mrlProduct = "";
	  var foo = []; 
		$('select#mrlProduct option:selected').each(function(i, selected){ 
		  foo[i] = $(selected).text(); 
		  var cnt = parseInt(recCnt) + parseInt(i);
		  var mrlpr= $(selected).text();
		  var val=mrlpr.split("-");
			mrlprid=val[0];
		  
		  if(i==0){
			   if(document.getElementById(mrlid+'-'+mrlprid)){
			  }else{
				mrlProduct1 +='<td style="color:black;"  bgcolor=" #F6F6F6" class="'+mrlid+'-'+mrlprid+'"  onClick="removeMRLProduct(\''+mrlid+'-'+mrlprid+'\')"><input type="hidden" name="htxtNewFlag'+cnt+'" value="true"/><input type="hidden" class="'+mrlid+'-'+mrlprid+'" id="'+mrlid+'-'+mrlprid+'" name="mrlLine'+cnt+'" value="'+mrlid+'-'+mrlprid+'"/>'+foo[0]+'</td>';
			  }
		  }else{
			  if(document.getElementById(mrlid+'-'+mrlprid)){
			  }else{
		        mrlProduct += '<tr class="'+mrlid+'" id="'+mrlid+'"><td  class="'+mrlid+'-'+mrlprid+'"  onClick="removeMRLProduct(\''+mrlid+'-'+mrlprid+'\')" style="color:black;" bgcolor=" #F6F6F6"><input type="hidden" name="htxtNewFlag'+cnt+'" value="true"/><input type="hidden" class="'+mrlid+'-'+mrlprid+'"  name="mrlLine'+cnt+'" value="'+mrlid+'-'+mrlprid+'" id="'+mrlid+'-'+mrlprid+'"/>'+$( selected ).text()+'</td></tr>';
			  }
				
			}
	});
	var checkid=$("#demoRates > #tbodyID > #"+mrlid+"").length;
   if(checkid==0){
	   var recordCount = parseInt(document.getElementById('htxtCount').value);
	   document.getElementById('htxtCount').value = recordCount+parseInt(count);
    	$('#tbodyID').append('<tr class="'+mrlid+'"  id="'+mrlid+'" onClick="removeMRL(\''+mrlid+'\')"><td id="'+mrlid+'" bgcolor="#FFFFFF" style="color:black;text-align: left" rowspan="'+count+'">'+$('#mrlLines :selected').text()+'</td>'+mrlProduct1+''+mrlProduct+'</tr>');    
	}else if(mrlProduct1 != '' || mrlProduct != ''){
		var al=$('th#'+mrlid+'').attr('rowspan');
		var updaterowspan;
		updaterowspan = +al+count;
		$('th#'+mrlid+'').attr('rowspan',updaterowspan);
		var k='<tr id='+mrlid+'>'+mrlProduct1+''+mrlProduct+'</tr>';
		$(k).insertAfter('tr#'+mrlid+':first');
	   var recordCount = parseInt(document.getElementById('htxtCount').value);
	   document.getElementById('htxtCount').value = recordCount+parseInt(count);
	 }
   }
function removeMRL(id){
	var oldId= document.getElementById('val').value;
	document.getElementById('val').value=id;
	$('#mrlProduct option').removeAttr('selected');
    $("th").css('background-color', '');
    $("td").css('background-color', '');
	$("#demoRates").find("tbody tr#" + id + " td:eq(1)").each(function () {
        var sep = $(this).attr('class');
        var val = sep.split("-");
        mrid = val[0];
        proid = val[1];
        $('#mrlLines option.' + mrid + '').attr('selected', 'selected');
        $('#mrlProduct option.' + proid + '').prop('selected', true);
        $("th#" + mrid + "").css('background-color', 'lightblue');
        $("td." + sep + "").css('background-color', 'lightblue');

    });
}
function removeMRLProduct(id){

	$("#demoRates tbody tr td").css('background-color', '');
	$("#demoRates tbody tr th").css('background-color', '');
	
	var val=id.split("-");
	document.getElementById('mrlLines').value = val[0];
	document.getElementById('mrlProduct').value = val[1];
	document.getElementById('val').value=id;
	$("#demoRates tbody tr td#"+ val[0] + "").css('background-color', 'lightblue');
	$("#demoRates tbody tr td."+ id + "").css('background-color', 'lightblue');
	$("#demoRates tbody tr th#" + val[0] + "").css('background-color', 'lightblue');
}
function deleteMRL(){
	if(document.getElementById('val').value!=''){
		var id=document.getElementById('val').value;
		var rowSpanCont = 1;
		var recordCount = (document.getElementById('htxtCount').value == ""? 0 : document.getElementById('htxtCount').value);
		var val = id.split("-");
	    var mrlid = val[0];
		if(id.indexOf('-')>0){
			var al=$('th#'+mrlid+'').attr('rowspan');
			rowSpanCont = parseInt(al)-parseInt(rowSpanCont)
			$('th#'+mrlid+'').attr('rowspan',rowSpanCont);
		}
		var rSpan=$('#'+mrlid+' > td').attr('rowspan');
		if(id.indexOf('-') === -1)
		{
		}else{
			id=mrlid;
		}
		
		$("#demoRates").find("tbody tr#" + id + " td:eq(1)").each(function () {
	        var sep = $(this).attr('class');
	        if(rSpan==1){
				$('#'+mrlid+'').remove();
	        }else{
	    		var id=document.getElementById('val').value;
	        	$('#'+mrlid+' > .'+id+'').remove();
	        }
	    });
		/* alert('#'+mrlid+' > .'+id+'')
		$('#'+mrlid+' > .'+id+'').remove(); */
		document.getElementById('val').value = '';
	}
}
	
$(document).ready(function(){
	
	var cenH=$('#center').parent().height();
	var mrlH=(cenH/2)-70;
	var gH=(cenH/2)+10;
	$('.display').css('border-collapse','');
	$('#mrlLines').css('height',""+mrlH+"px");
	$('#mrlProduct').css('height',""+mrlH+"px");
	$('#gridH').css('height',""+gH+"px");
	var gH1=(cenH/2)-20;

	var i = 0;
	<% for(MrlProductMappingVb mrlProductVb : mrlProductMappingAC){ %>
		var mrlLine= "<%= mrlProductVb.getMrlDescription()%>";
		var productDesc = '';
		var mrlid = '<%=mrlProductVb.getMrlLine()%>';
		var mrlProduct1 = "";
		var mrlProduct = "";
		var j = 0;
		var count = '<%=mrlProductVb.getChildren().size()%>';
		<% int count = 0; for(MrlProductMappingVb childVb : mrlProductVb.getChildren()){%>
		  var mrlprid = '<%=childVb.getProduct()%>';
		  if(i==0 || j==0){
				mrlProduct1 +='<td style="color:black;height:20px;" <%if(count%2 ==0){%> bgcolor="#FFFFFF" <%}else{%> bgcolor=" #F6F6F6" <%}%> class="'+mrlid+'-'+mrlprid+'"  onClick="removeMRLProduct(\''+mrlid+'-'+mrlprid+'\')"><input type="hidden" name="htxtDateCreated'+i+'" value="<%=childVb.getDateCreation()%>"/><input type="hidden" name="txtMaker'+i+'" value="<%=childVb.getMaker()%>"/><input type="hidden" name="txtVerifier'+i+'" value="<%=childVb.getVerifier()%>"/><input type="hidden" name="lstRecordIndicator'+i+'" value="<%=childVb.getRecordIndicator()%>"/><input type="hidden" name="htxtDateLastModified'+i+'" value="<%=childVb.getDateLastModified()%>"/><input type="hidden" class="'+mrlid+'-'+mrlprid+'" id="'+mrlid+'-'+mrlprid+'" name="mrlLine'+i+'" value="'+mrlid+'-'+mrlprid+'"/>'+'<%=childVb.getProductDescription()%>'+'</td>';
		  }else{
		        mrlProduct += '<tr class="'+mrlid+'" id="'+mrlid+'"><td  class="'+mrlid+'-'+mrlprid+'"  onClick="removeMRLProduct(\''+mrlid+'-'+mrlprid+'\')" style="color:black; height:20px;" <%if(count%2 ==0){%> bgcolor=" #FFFFFF" <%}else{%> bgcolor=" #F6F6F6" <%}%> ><input type="hidden" name="txtMaker'+i+'" value="<%=childVb.getMaker()%>"/><input type="hidden" name="txtVerifier'+i+'" value="<%=childVb.getVerifier()%>"/><input type="hidden" name="htxtDateCreated'+i+'" value="<%=childVb.getDateCreation()%>"/><input type="hidden" name="lstRecordIndicator'+i+'" value="<%=childVb.getRecordIndicator()%>"/><input type="hidden" name="htxtDateLastModified'+i+'" value="<%=childVb.getDateLastModified()%>"/><input type="hidden" class="'+mrlid+'-'+mrlprid+'"  name="mrlLine'+i+'" value="'+mrlid+'-'+mrlprid+'" id="'+mrlid+'-'+mrlprid+'"/>'+'<%=childVb.getProductDescription()%>'+'</td></tr>';
			}	
		   i++;
		   j++;
		<%count++;}%>
		$('#tbodyID').append("<tr class='"+mrlid+"'  id='"+mrlid+"' onClick='removeMRL(\""+mrlid+"\")'><td id='"+mrlid+"' bgcolor='#FFFFFF' style='color:black;text-align: left;width:50%;' rowspan='"+count+"'>"+"<%=mrlProductVb.getMrlDescription()%>"+"</td>"+mrlProduct1+""+mrlProduct+"</tr>");
	<%} %>
	 if($('#demoRates').length){
		  var table= $('#demoRates').dataTable( {
				   "scrollY":""+gH1+"px",
			        "scrollX": false,
			        "paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"destroy": false
					
			    } );
	   }
	
});
</script>
<form method="POST" name="frmMrlProductMappings" id="frmMrlProductMappings">
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
    <table width="100%" cellspacing="1" cellpadding="0" border="0" id="tableID">
        <tbody>
             <tr>
               <td nowrap style="color : #29ABE1;"><message:message code="mrlLines"/></td>
               <td></td>
               <td nowrap style="color : #29ABE1;"><message:message code="products"/></td>
              </tr> 
          		<td id="tdID" style="width:44%;">
		           <table style="cursor:text;"> 
		         		 <input type="hidden" id="val" value=""/>
		         		 <input type="hidden" id="htxtCount" name="htxtCount" value="<%=recordCount %>"/>
		         		<tr>
		         			<select size="39%" style= "height:150px;width:100%;border-radius:0px !important;" name="mrlLines" id="mrlLines" >  
								<%int index = 0; 
									for(MrlProductMappingVb mrlLinesVb:mrlLinesAc){ %>
				 					<option <%if(index%2 ==0){%> style="background-color:#F6F6F6;" <%}else{%> style="background-color:#FFFFFF;" <%}%> class="<%=mrlLinesVb.getMrlLine().trim() %>" value="<%=mrlLinesVb.getMrlLine() %>"><%=mrlLinesVb.getMrlDescription() %></option>
				 				<% index++;} %>
		             		</select>
		             	</tr>
		         </table>  
           		 <td style="text-align: center;">
           		 	<table style="margin:0 auto;padding-left:20px;">
           		 		<tr>
           		 			<td>
	        					<a href="#" title="<message:message code="associate"/>" style="margin-bottom: 5px !important;width: 58px;" class="button add" onclick="buttAssociate()"> <message:message code="associate" /></a>
	        					<a href="#" title="<message:message code="delete" />" style="width: 58px; " class="button delete" onclick="deleteMRL()"><message:message code="delete" /></a>
	        				</td>
	        			</tr>
	        		</table>
	        	 </td>            
          		 <td id="tdID" style="width:44%;">
           			<table style="cursor:text;"> 
            			<tr>
	            			 <select size="39%" style="height:150px;width:100%;border-radius:0px !important;" name="mrlProduct" id="mrlProduct" multiple>  
	 							<%int index1 = 0; for(MrlProductMappingVb productVb : productsAC){ %>
	 								  <option <%if(index1%2 ==0){%> style="background-color:#F6F6F6;" <%}else{%> style="background-color:#FFFFFF;" <%}%> class="<%=productVb.getProduct().trim() %>"  value="<%=productVb.getProduct() %>"><%=productVb.getProductDescription() %></option>
	 							<%index1++; } %>
	            			 </select>
            			 </tr>       
            		</table>
            		</tbody>
            </table>
            <div id="gridH" style="padding:10px 10px 0;">
		  	   <table width="100%" class="gridView" id="demoRates" cellspacing="0" cellpadding="0">
			            <thead>
			            	<tr>          
				                <th class="ui-state-default" nowrap><message:message code="mrlLines"/></th>
				                <th class="ui-state-default" nowrap><message:message code="products"/></th>  
				             </tr>
				         </thead>                     
	       				 <tbody id="tbodyID"></tbody>
	        	 </table>
	       </div> 	 
</form>


<div id="lightcontentreview" class="white_overlaycontentreview" style="left: 2%;border:3px solid #34549A !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="mrlProductMappings" />&nbsp;<message:message code="review" /></span>
	</div>
	<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:1100px !important;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="fadecontent" class="black_overlaycontent"></div>


<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", 'success', '');
		</script>
<%}}%>
<style type="text/css">
#tableID{
	padding:10px 10px 0 !important;
}
select option{
	 padding: 5px 2px !important;
}
.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	font-weight:bold !important;
}
caption, th{
	font-weight:normal !important;
}
.display{
	border-collapse:none !important;
}
</style>

<style type="text/css">
#demoRates_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-image: linear-gradient(rgba(99, 158, 189, 1), #004e78);
	background-image: none !important;
}
#demoRates_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid #29abe1 !important;
	border-bottom:1px solid #29abe1 !important;
}
#demoRates_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:rgb(36,64,98) !important;
}
#demoRates_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	 width:100% !important;
 	 background-image: linear-gradient(rgba(99, 158, 189, 1), #004e78);
}
#demoRates_wrapper{
 	width:100% !important;
}
.dataTables_scrollBody{
	overflow-y:auto !important;
	overflow-x:hidden !important;
}
table.gridView {
  width: 100% !important;
  margin: 0 auto;
  clear: both;
  border-collapse: separate;
  border-spacing: 0;
}
table.gridView thead th,
table.gridView tfoot th {
  font-weight: bold;
}
table.gridView thead th:active,
table.gridView thead td:active {
  outline: none;
}
table.gridView tfoot th,
table.gridView tfoot td {
  padding: 4px 18px 6px 18px;
  border-top: 1px solid #111111;
}
table.gridView thead .sorting_asc,
table.gridView thead .sorting_desc,
table.gridView thead .sorting {
  cursor: pointer;
  *cursor: hand;
}
table.gridView tbody tr {
  background-color: white;
}
table.gridView tbody tr.selected {
  background-color: #b0bed9;
}
table.gridView tbody th,
table.gridView tbody td {
  padding: 4px 10px;
  border: 1px solid #eee;
}
table.gridView th.center,
table.gridView td.center,
table.gridView td.gridViews_empty {
  text-align: center;
}
table.gridView th.right,
table.gridView td.right {
  text-align: right;
}
table.gridView.row-border tbody th, table.gridView.row-border tbody td, table.gridView.display tbody th, table.gridView.display tbody td {
  border-top: 1px solid #dddddd;
}
table.gridView.row-border tbody tr:first-child th,
table.gridView.row-border tbody tr:first-child td, table.gridView.display tbody tr:first-child th,
table.gridView.display tbody tr:first-child td {
  border-top: none;
}
table.gridView.cell-border tbody th, table.gridView.cell-border tbody td {
  border-top: 1px solid #dddddd;
  border-right: 1px solid #dddddd;
}
table.gridView.cell-border tbody tr th:first-child,
table.gridView.cell-border tbody tr td:first-child {
  border-left: 1px solid #dddddd;
}
table.gridView.cell-border tbody tr:first-child th,
table.gridView.cell-border tbody tr:first-child td {
  border-top: none;
}
table.gridView.stripe tbody tr.odd, table.gridView.display tbody tr.odd {
  background-color: #F6F6F6;
}
table.gridView.stripe tbody tr.odd.selected, table.gridView.display tbody tr.odd.selected {
  background-color: #abb9d3;
}
table.gridView.hover tbody tr:hover,
table.gridView.hover tbody tr.odd:hover,
table.gridView.hover tbody tr.even:hover, table.gridView.display tbody tr:hover,
table.gridView.display tbody tr.odd:hover,
table.gridView.display tbody tr.even:hover {
  background-color: whitesmoke;
}
table.gridView.hover tbody tr:hover.selected,
table.gridView.hover tbody tr.odd:hover.selected,
table.gridView.hover tbody tr.even:hover.selected, table.gridView.display tbody tr:hover.selected,
table.gridView.display tbody tr.odd:hover.selected,
table.gridView.display tbody tr.even:hover.selected {
  background-color: #a9b7d1;
}
table.gridView.order-column tbody tr > .sorting_1,
table.gridView.order-column tbody tr > .sorting_2,
table.gridView.order-column tbody tr > .sorting_3, table.gridView.display tbody tr > .sorting_1,
table.gridView.display tbody tr > .sorting_2,
table.gridView.display tbody tr > .sorting_3 {
  background-color: #F6F6F6;
}
table.gridView.order-column tbody tr.selected > .sorting_1,
table.gridView.order-column tbody tr.selected > .sorting_2,
table.gridView.order-column tbody tr.selected > .sorting_3, table.gridView.display tbody tr.selected > .sorting_1,
table.gridView.display tbody tr.selected > .sorting_2,
table.gridView.display tbody tr.selected > .sorting_3 {
  background-color: #acbad4;
}
table.gridView.display tbody tr.odd > .sorting_1, table.gridView.order-column.stripe tbody tr.odd > .sorting_1 {
  background-color: #f1f1f1;
}
table.gridView.display tbody tr.odd > .sorting_2, table.gridView.order-column.stripe tbody tr.odd > .sorting_2 {
  background-color: #f3f3f3;
}
table.gridView.display tbody tr.odd > .sorting_3, table.gridView.order-column.stripe tbody tr.odd > .sorting_3 {
  background-color: whitesmoke;
}
table.gridView.display tbody tr.odd.selected > .sorting_1, table.gridView.order-column.stripe tbody tr.odd.selected > .sorting_1 {
  background-color: #a6b3cd;
}
table.gridView.display tbody tr.odd.selected > .sorting_2, table.gridView.order-column.stripe tbody tr.odd.selected > .sorting_2 {
  background-color: #a7b5ce;
}
table.gridView.display tbody tr.odd.selected > .sorting_3, table.gridView.order-column.stripe tbody tr.odd.selected > .sorting_3 {
  background-color: #a9b6d0;
}
table.gridView.display tbody tr.even > .sorting_1, table.gridView.order-column.stripe tbody tr.even > .sorting_1 {
  background-color: #F6F6F6;
}
table.gridView.display tbody tr.even > .sorting_2, table.gridView.order-column.stripe tbody tr.even > .sorting_2 {
  background-color: #fbfbfb;
}
table.gridView.display tbody tr.even > .sorting_3, table.gridView.order-column.stripe tbody tr.even > .sorting_3 {
  background-color: #fdfdfd;
}
table.gridView.display tbody tr.even.selected > .sorting_1, table.gridView.order-column.stripe tbody tr.even.selected > .sorting_1 {
  background-color: #acbad4;
}
table.gridView.display tbody tr.even.selected > .sorting_2, table.gridView.order-column.stripe tbody tr.even.selected > .sorting_2 {
  background-color: #adbbd6;
}
table.gridView.display tbody tr.even.selected > .sorting_3, table.gridView.order-column.stripe tbody tr.even.selected > .sorting_3 {
  background-color: #afbdd8;
}
table.gridView.display tbody tr:hover > .sorting_1,
table.gridView.display tbody tr.odd:hover > .sorting_1,
table.gridView.display tbody tr.even:hover > .sorting_1, table.gridView.order-column.hover tbody tr:hover > .sorting_1,
table.gridView.order-column.hover tbody tr.odd:hover > .sorting_1,
table.gridView.order-column.hover tbody tr.even:hover > .sorting_1 {
  background-color: #eaeaea;
}
table.gridView.display tbody tr:hover > .sorting_2,
table.gridView.display tbody tr.odd:hover > .sorting_2,
table.gridView.display tbody tr.even:hover > .sorting_2, table.gridView.order-column.hover tbody tr:hover > .sorting_2,
table.gridView.order-column.hover tbody tr.odd:hover > .sorting_2,
table.gridView.order-column.hover tbody tr.even:hover > .sorting_2 {
  background-color: #ebebeb;
}
table.gridView.display tbody tr:hover > .sorting_3,
table.gridView.display tbody tr.odd:hover > .sorting_3,
table.gridView.display tbody tr.even:hover > .sorting_3, table.gridView.order-column.hover tbody tr:hover > .sorting_3,
table.gridView.order-column.hover tbody tr.odd:hover > .sorting_3,
table.gridView.order-column.hover tbody tr.even:hover > .sorting_3 {
  background-color: #F6F6F6;
}
table.gridView.display tbody tr:hover.selected > .sorting_1,
table.gridView.display tbody tr.odd:hover.selected > .sorting_1,
table.gridView.display tbody tr.even:hover.selected > .sorting_1, table.gridView.order-column.hover tbody tr:hover.selected > .sorting_1,
table.gridView.order-column.hover tbody tr.odd:hover.selected > .sorting_1,
table.gridView.order-column.hover tbody tr.even:hover.selected > .sorting_1 {
  background-color: #a1aec7;
}
table.gridView.display tbody tr:hover.selected > .sorting_2,
table.gridView.display tbody tr.odd:hover.selected > .sorting_2,
table.gridView.display tbody tr.even:hover.selected > .sorting_2, table.gridView.order-column.hover tbody tr:hover.selected > .sorting_2,
table.gridView.order-column.hover tbody tr.odd:hover.selected > .sorting_2,
table.gridView.order-column.hover tbody tr.even:hover.selected > .sorting_2 {
  background-color: #a2afc8;
}
table.gridView.display tbody tr:hover.selected > .sorting_3,
table.gridView.display tbody tr.odd:hover.selected > .sorting_3,
table.gridView.display tbody tr.even:hover.selected > .sorting_3, table.gridView.order-column.hover tbody tr:hover.selected > .sorting_3,
table.gridView.order-column.hover tbody tr.odd:hover.selected > .sorting_3,
table.gridView.order-column.hover tbody tr.even:hover.selected > .sorting_3 {
  background-color: #a4b2cb;
}
table.gridView,
table.gridView th,
table.gridView td {
  -webkit-box-sizing: content-box;
  -moz-box-sizing: content-box;
  box-sizing: content-box;
}
.gridViews_wrapper {
  position: relative;
  clear: both;
  *zoom: 1;
  zoom: 1;
}
.gridViews_wrapper .gridViews_length {
  float: left;
}
.gridViews_wrapper .gridViews_filter {
  float: right;
  text-align: right;
}
.gridViews_wrapper .gridViews_filter input {
  margin-left: 0.5em;
}
.gridViews_wrapper .gridViews_info {
  clear: both;
  float: left;
  padding-top: 0.755em;
}
.gridViews_wrapper .gridViews_paginate {
  float: right;
  text-align: right;
  padding-top: 0.25em;
}
.gridViews_wrapper .gridViews_paginate .paginate_button {
  box-sizing: border-box;
  display: inline-block;
  min-width: 1.5em;
  padding: 0.5em 1em;
  margin-left: 2px;
  text-align: center;
  text-decoration: none !important;
  cursor: pointer;
  *cursor: hand;
  color: #333333 !important;
  border: 1px solid transparent;
}
.gridViews_wrapper .gridViews_paginate .paginate_button.current, .gridViews_wrapper .gridViews_paginate .paginate_button.current:hover {
  color: #333333 !important;
  border: 1px solid #cacaca;
  background-color: white;
  background: -webkit-gradient(linear, left top, left bottom, color-stop(0%, white), color-stop(100%, gainsboro));
  /* Chrome,Safari4+ */
  background: -webkit-linear-gradient(top, white 0%, gainsboro 100%);
  /* Chrome10+,Safari5.1+ */
  background: -moz-linear-gradient(top, white 0%, gainsboro 100%);
  /* FF3.6+ */
  background: -ms-linear-gradient(top, white 0%, gainsboro 100%);
  /* IE10+ */
  background: -o-linear-gradient(top, white 0%, gainsboro 100%);
  /* Opera 11.10+ */
  background: linear-gradient(to bottom, white 0%, gainsboro 100%);
  /* W3C */
}
.gridViews_wrapper .gridViews_paginate .paginate_button.disabled, .gridViews_wrapper .gridViews_paginate .paginate_button.disabled:hover, .gridViews_wrapper .gridViews_paginate .paginate_button.disabled:active {
  cursor: default;
  color: #666 !important;
  border: 1px solid transparent;
  background: transparent;
  box-shadow: none;
}
.gridViews_wrapper .gridViews_paginate .paginate_button:hover {
  color: white !important;
  border: 1px solid #111111;
  background-color: #585858;
  background: -webkit-gradient(linear, left top, left bottom, color-stop(0%, #585858), color-stop(100%, #111111));
  /* Chrome,Safari4+ */
  background: -webkit-linear-gradient(top, #585858 0%, #111111 100%);
  /* Chrome10+,Safari5.1+ */
  background: -moz-linear-gradient(top, #585858 0%, #111111 100%);
  /* FF3.6+ */
  background: -ms-linear-gradient(top, #585858 0%, #111111 100%);
  /* IE10+ */
  background: -o-linear-gradient(top, #585858 0%, #111111 100%);
  /* Opera 11.10+ */
  background: linear-gradient(to bottom, #585858 0%, #111111 100%);
  /* W3C */
}
.gridViews_wrapper .gridViews_paginate .paginate_button:active {
  outline: none;
  background-color: #2b2b2b;
  background: -webkit-gradient(linear, left top, left bottom, color-stop(0%, #2b2b2b), color-stop(100%, #0c0c0c));
  /* Chrome,Safari4+ */
  background: -webkit-linear-gradient(top, #2b2b2b 0%, #0c0c0c 100%);
  /* Chrome10+,Safari5.1+ */
  background: -moz-linear-gradient(top, #2b2b2b 0%, #0c0c0c 100%);
  /* FF3.6+ */
  background: -ms-linear-gradient(top, #2b2b2b 0%, #0c0c0c 100%);
  /* IE10+ */
  background: -o-linear-gradient(top, #2b2b2b 0%, #0c0c0c 100%);
  /* Opera 11.10+ */
  background: linear-gradient(to bottom, #2b2b2b 0%, #0c0c0c 100%);
  /* W3C */
  box-shadow: inset 0 0 3px #111;
}
.gridViews_wrapper .gridViews_processing {
  position: absolute;
  top: 50%;
  left: 50%;
  width: 100%;
  height: 40px;
  margin-left: -50%;
  margin-top: -25px;
  padding-top: 20px;
  text-align: center;
  font-size: 1.2em;
  background-color: white;
  background: -webkit-gradient(linear, left top, right top, color-stop(0%, rgba(255, 255, 255, 0)), color-stop(25%, rgba(255, 255, 255, 0.9)), color-stop(75%, rgba(255, 255, 255, 0.9)), color-stop(100%, rgba(255, 255, 255, 0)));
  /* Chrome,Safari4+ */
  background: -webkit-linear-gradient(left, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.9) 25%, rgba(255, 255, 255, 0.9) 75%, rgba(255, 255, 255, 0) 100%);
  /* Chrome10+,Safari5.1+ */
  background: -moz-linear-gradient(left, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.9) 25%, rgba(255, 255, 255, 0.9) 75%, rgba(255, 255, 255, 0) 100%);
  /* FF3.6+ */
  background: -ms-linear-gradient(left, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.9) 25%, rgba(255, 255, 255, 0.9) 75%, rgba(255, 255, 255, 0) 100%);
  /* IE10+ */
  background: -o-linear-gradient(left, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.9) 25%, rgba(255, 255, 255, 0.9) 75%, rgba(255, 255, 255, 0) 100%);
  /* Opera 11.10+ */
  background: linear-gradient(to right, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.9) 25%, rgba(255, 255, 255, 0.9) 75%, rgba(255, 255, 255, 0) 100%);
  /* W3C */
}
.gridViews_wrapper .gridViews_length,
.gridViews_wrapper .gridViews_filter,
.gridViews_wrapper .gridViews_info,
.gridViews_wrapper .gridViews_processing,
.gridViews_wrapper .gridViews_paginate {
  color: #333333;
}
.gridViews_wrapper .gridViews_scroll {
  clear: both;
}
.gridViews_wrapper .gridViews_scroll div.gridViews_scrollBody {
  *margin-top: -1px;
  -webkit-overflow-scrolling: touch;
}
.gridViews_wrapper .gridViews_scroll div.gridViews_scrollBody th > div.gridViews_sizing,
.gridViews_wrapper .gridViews_scroll div.gridViews_scrollBody td > div.gridViews_sizing {
  height: 0;
  overflow: hidden;
  margin: 0 !important;
  padding: 0 !important;
}
.gridViews_wrapper.no-footer .gridViews_scrollBody {
  border-bottom: 1px solid #111111;
}
.gridViews_wrapper.no-footer div.gridViews_scrollHead table,
.gridViews_wrapper.no-footer div.gridViews_scrollBody table {
  border-bottom: none;
}
.gridViews_wrapper:after {
  visibility: hidden;
  display: block;
  content: "";
  clear: both;
  height: 0;
}

@media screen and (max-width: 767px) {
  .gridViews_wrapper .gridViews_info,
  .gridViews_wrapper .gridViews_paginate {
    float: none;
    text-align: center;
  }
  .gridViews_wrapper .gridViews_paginate {
    margin-top: 0.5em;
  }
}
@media screen and (max-width: 640px) {
  .gridViews_wrapper .gridViews_length,
  .gridViews_wrapper .gridViews_filter {
    float: none;
    text-align: center;
  }
  .gridViews_wrapper .gridViews_filter {
    margin-top: 0.5em;
  }
}
.gridView td#t{
 border:1px solid #CCC;
}

div.dataTables_wrapper {
    width: auto;
    margin: 0 auto;
    border-right: 1px solid #29abe1;
}
table#demoRates tbody tr th{
	text-indent:3px !important;
}
select option{
	text-indent:3px !important;
}
div#dddd {
   	display:table-cell;
    vertical-align:middle;
    cursor:auto;
}

.dataTables_scrollBody { 
	  width: auto !important;
}
.dataTables_scrollHeadInner {
	 background-color: #ECE9D8;
}

div.dataTablePanels_wrapper {
    width: auto;
    margin: 0 auto;
}
.dataTablePanels_scrollBody { 
	border: 1px solid #CCC !important;
	  width: auto;
}
.dataTablePanels_scrollHeadInner {
	 background-color: #ECE9D8;
}
.white_overlaycontentreview{
	max-width:97% !important;
}
#lightcontentreview{
	top:3% !important;
}
</style>