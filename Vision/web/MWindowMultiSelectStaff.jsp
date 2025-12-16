<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.SurveyDefinitionWb"%>
<%@page import="com.vision.vb.SurveyAssignmentVb"%>
<%@page import="com.vision.vb.StaffIdVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.MagnifierResultVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
	ArrayList checkedList = new ArrayList();
  	String checkedSelStaff = "";
  	String checkedSelStaffName = "";
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
	ArrayList roleCodeAC = null;
	ArrayList gradeCodeAC = null;
	ArrayList staffAttributeAC = null;
	SurveyAssignmentVb vObjMain = null;
	StaffIdVb staffIdVb = null;
	ExceptionCode exceptionCode = null;
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			roleCodeAC = (ArrayList) list.get(4);
			gradeCodeAC = (ArrayList) list.get(5);
			staffAttributeAC = (ArrayList) list.get(6);
		}		
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		magnifierResultVb = (MagnifierResultVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
	}
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	
	if(request.getAttribute("multiSelectStaff") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("multiSelectStaff");
		if(exceptionCode.getResponse() != null){
			arrListMain = (ArrayList)exceptionCode.getResponse();  
			intRecCount = arrListMain.size();
	 	}
		vObjMain = (SurveyAssignmentVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getRequest() != null)
			checkedList = (ArrayList)exceptionCode.getRequest();
		if(checkedList.size() > 0){
			checkedSelStaff = (String)checkedList.get(0);
			checkedSelStaffName = (String)checkedList.get(1);
		}
 	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getCurrentPage()==0 ? 1: vObjMain.getCurrentPage());
 	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>
<script>
if(document.getElementById('lightcontent')){
    var c=$('#lightcontent').attr('class');
    if( (c=='white_overlaycontent ui-draggable expand1') && (c=='white_overlaycontent expand1')){
        c='white_overlaycontent ui-draggable expand';
    }
    if( (c!='white_overlaycontent ui-draggable expand') && (c!='white_overlaycontent expand')){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
	}
} 
$( "#lightcontentselect1" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});



function fnAppValidToSubmit(){
	var intCount =document.frmMultiStaff.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmMultiStaff.elements[intLoop].checked == true &&
			document.frmMultiStaff.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}

function fnSelectedStaff(){
	fnSelectStaffMax();
 	document.frmMultiStaff.chkAll.checked = false;
 	fnSelectedStaffDetails();
 	tabs.setActiveTab(1);
	document.getElementById('lightcontentselect1').style.display='none';
	document.getElementById('fadecontentselect1').style.display='none';
	$('#commonOverlay').remove();
}

function navPage(d){
	fnSelectStaffMax();
	var roleCode = document.getElementById("lstFieldValue1").value;
	var gradeCode = document.getElementById("lstFieldValue2").value;
	var staffAttribute3 = document.getElementById("lstFieldValue3").value;
	if((roleCode!="-1") || (gradeCode!="-1") || (staffAttribute3!="-1")){
		var index = parseInt(document.getElementById("txtCurrentPopPage").value);
	}else{
		var index = parseInt(document.getElementById("txtStaffCurrentPage").value);
	}
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}

var staffId=new Array();
var staffName = new Array();

function checkedStaffs(id,level){
  var StaffSelected =  document.getElementById('txtSelectedtStaffId'+level+'').value;
  var StaffNameSelected =  document.getElementById('txtSelectedStaffName'+level+'').value;
	   if(StaffSelected!=""){
	   	var list = $('#htxtStaffChecked').val();
	   	var values = list.split(',');
		    staffId.push(StaffSelected);
		    staffName.push(StaffNameSelected);
		   if(!stringHasValue(document.getElementById('htxtStaffChecked').value)){
		   	  	document.getElementById('htxtStaffChecked').value=staffId;
		   	  	document.getElementById('htxtStaffNameChecked').value=staffName;
		   }else{
	 		 var getSTAFF=new Array();
			 getSTAFF.push($('#htxtStaffChecked').val());
			 getSTAFF=getSTAFF.join(',').split(',');
			 var checkSTAFF = getSTAFF.indexOf(StaffSelected);
			if(checkSTAFF == '-1'){
		   		$('#htxtStaffChecked').val($('#htxtStaffChecked').val()+','+StaffSelected);
		   		$('#htxtStaffNameChecked').val($('#htxtStaffNameChecked').val()+','+StaffNameSelected);
		   }
	   }
  }
}

function removeUncheckedStaff(id,level){
	if($('#'+id+'').prop('checked')==false){
		var list = $('#htxtStaffChecked').val();
		var desc = $('#htxtStaffNameChecked').val();
		var value = $('#txtSelectedtStaffId'+level).val();
	  	var values = list.split(',');
	  	var descs = desc.split(',');
	  	var disps = disTarget.split(',');
		 for(var i = 0 ; i < values.length ; i++) {
		    if(values[i] == value) {
		      values.splice(i, 1);
		      descs.splice(i, 1);
		      disps.splice(i, 1);
		      $('#htxtStaffChecked').val(values.join(','));
		      $('#htxtStaffNameChecked').val(descs.join(','));
		      
		    }
		  }
	  	return list;
		}
}

function fnStaffList(){
	fnSelectStaffMax();
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		$.msgBox({
			title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCountry').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertlebook' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	var query = "SELECT COUNTRY ,LE_BOOK , STAFF_ID,  STAFF_NAME  FROM STAFF_ID WHERE STF_STATUS = 0 "; 
	
	var country = '';
	var leBook = '';	
	
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = '"+country+"' "; 
	}
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = '"+leBook+"' ";
	} 
	var roleCode = document.getElementById("lstFieldValue1").value;
	var gradeCode = document.getElementById("lstFieldValue2").value;
	var staffAttribute3 = document.getElementById("lstFieldValue3").value;
	if(roleCode!="-1"){
		query =  query+" AND ROLE_CODE LIKE ___"+roleCode+"--- ";
	}
	if(gradeCode!="-1"){
		query =  query+" AND GRADE_CODE LIKE ___"+gradeCode+"--- ";
	}
	if(staffAttribute3!="-1"){
		query =  query+" AND STF_ATTRIBUTE_3 LIKE ___"+staffAttribute3+"---!"; 
	}
	var orderBy = " ORDER BY STAFF_ID ";
	var queryString='';
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&query='+query;
	queryString=queryString+'&orderByCond='+orderBy;
	queryString=queryString+'&htxtStaffChecked='+$('#htxtStaffChecked').val(); 
	document.getElementById('lightcontentselect1').style.display='block';
	document.getElementById('fadecontentselect1').style.display='block';
	     if(ajx_req1){
	 	  	ajx_req1.abort();
	    	}
	 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'StaffQuery.html?'+queryString,
	 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 		 	beforeSend: function (){
  		     		showProgressBar();
    	 	  	},complete: function (){
		          	hideProgressBar();
   	      		},
	 		 	  success: function(output) {
	 			 	 if(output!="" && output!="0"){
		 			 		var out= output.split('@-:@');
		 			 		$('#staffPopupId').html(out[0]);
		 			 		if(document.getElementById('txtPopUpTotalrows').value=="0"){
						 		$('#staffPopupId').html(out[0]);
						 		$('#pag').html('');
		 			 			$.msgBox({
		 						    title:"<message:message code='error' javaScriptEscape='true'/>",
		 						    content:"<message:message code='sorryNoRecordsFound'/>",
		 						    type:"error"
		 						});
		 			 		}else{
						 		$('#staffPopupId').html(out[0]);
						 		$('#pag').html(out[1]);
		 			 		}
	 			      }else{
	 			 		 $('#staffPopupId').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
	 			      }
	 	 			}
	 		  });
}

function refreshDataProvider(start){
	document.getElementById("txtStaffCurrentPage").value = start;
	document.getElementById("txtStaffInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='none';
	document.getElementById('fadecontent').style.display='none';
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';

	var query = "SELECT COUNTRY ,LE_BOOK , STAFF_ID,  STAFF_NAME  FROM STAFF_ID WHERE STF_STATUS = 0 "; 
	
	var country = '';
	var leBook = '';	
	var staffid = '';	
	
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}

	/* if(document.getElementById('txtStaffId0')){
		staffid=document.getElementById('txtStaffId0').value;
	} */
	
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = '"+country+"' "; 
	}
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = '"+leBook+"' ";
	} 

	/* if(stringHasValue(staffid)){
		query =  query+" AND STAFF_ID LIKE ___"+staffid+"---! ";
	} */ 
	var roleCode = document.getElementById("lstFieldValue1").value;
	var gradeCode = document.getElementById("lstFieldValue2").value;
	var staffAttribute3 = document.getElementById("lstFieldValue3").value;
	if(roleCode!="-1"){
		query =  query+" AND ROLE_CODE LIKE ___"+roleCode+"--- ";
	}
	if(gradeCode!="-1"){
		query =  query+" AND GRADE_CODE LIKE ___"+gradeCode+"--- ";
	}
	if(staffAttribute3!="-1"){
		query =  query+" AND STF_ATTRIBUTE_3 LIKE ___"+staffAttribute3+"---!"; 
	}
		var orderBy = " ORDER BY STAFF_ID "
		/* document.getElementById('query').value=query; */
		queryString=queryString+'country='+country;
		queryString=queryString+'&leBook='+leBook;
		queryString=queryString+'&query='+query;
		queryString=queryString+'&internalStatus='+start;
	   	queryString=queryString+'&currentPage='+start;
	   	queryString=queryString+'&orderByCond='+orderBy; 
	   	queryString = queryString+'&'+$("#frmMultiStaff").serialize();	
  
   		if((roleCode!="-1") || (gradeCode!="-1") || (staffAttribute3!="-1")){
   		   	queryString=queryString+'&totalRows='+$('#txtPopUpTotalrows').val();
   		}else{
   		   	queryString=queryString+'&totalRows='+$('#frmMultiStaff > #txtTotalRows').val();
   		}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'StaffQuery.html?',
		    data :queryString,
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 beforeSend: function (){
           		 showProgressBar();
         },complete: function (){
	          	hideProgressBar();
	         	var countchecked = $("#frmMultiStaff > table > tbody > tr > td#chApp > input[type=checkbox]:checked").length;
	         	if(countchecked=="20"){
	         		$("#frmMultiStaff > table.display1 > thead > tr > th > input[type=checkbox]").prop("checked",true);
	         	}else{
	         		$("#frmMultiStaff > table.display1 > thead > tr > th > input[type=checkbox]").prop("checked",false);
	         	}
	        	document.getElementById('lightcontentselect1').style.display='block';
		    	document.getElementById('fadecontentselect1').style.display='block';
         },
		 	  success: function(output) {
			 	 if(output!=""){
				 	var out= output.split('@-:@');
				 	$('#staffPopupId').html(out[0]);
				 	$('#pag').html(out[1]);
					var array = $('#htxtStaffChecked').val().split(",");
				   	  $("#frmMultiStaff > table.display1 > tbody > tr").each(function() {
				   		 	var val=$(this).find('td:eq(3) > a').html();
				   		 	var trId=$(this).attr('id');
					   	        if ($.inArray(val, array) < 0) {
							    }else {
						 		    $("#frmMultiStaff > table.display1 > tbody > tr#"+trId+"").css('background-color','#29abe1');
						 			$('#chkSelected'+val).prop('checked','true');
						        }
			  	});

			      }else{
			 		$('#staffPopupId').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}

function fnSelectallLocalStaff(ctrlName){
		 $("#frmMultiStaff > table.display1 > tbody > tr").removeAttr('style');
		 $("#frmMultiStaff > table.display1 > tbody > tr td a").css('color','#000');
 var checkSelect= $("#frmMultiStaff > #gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked");
	 if(checkSelect == true){
		 $("#frmMultiStaff > #gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked", true);
     }else{
		 $("#frmMultiStaff > #gridtableID >  thead > tr > th > input[type='checkbox']").prop("checked", false);
    }
     $('#frmMultiStaff > #gridtableID > tbody > tr td#chApp input[type="checkbox"]').each(function() {
        if(checkSelect ==true){
			$(this).prop("checked", true);
        }else{
        	$(this).prop("checked", false);
        }
	});
    $("#frmMultiStaff > table.display1 > tbody > tr td#chApp input[type='checkbox']:checked").each(function() {
			var highid=$(this).closest('tr').attr('id');
		   	$("#frmMultiStaff > table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
		   	$("#frmMultiStaff > table.display1 > tbody > tr#"+highid+" a").css('color','#000');
    });
}

function fnSelectStaffMax(){
	$("#frmMultiStaff > table.display1 > tbody > tr td#chApp input[type='checkbox']:checked").each(function() {
			var lev=$(this).closest('tr > td > input').attr('class');
			var id =$(this).closest('tr > td > input').attr('id');
			var tmpSe = document.getElementById('txtSelectedtStaffId'+lev).value;
			checkedStaffs(id,lev);
    });
}

function fnCheckedSelectedStaffs(){
	$('#txtStaffArray').val($('#StaffArray').val());
	$('#txtStaffNameArray').val($('#StaffNameArray').val());
	if(stringHasValue($('#StaffArray').val())){
		$('#htxtStaffChecked').val($('#StaffArray').val());
		$('#htxtStaffNameChecked').val($('#StaffNameArray').val());
	}
	var array = $('#txtStaffArray').val().split(",");
	$.each(array,function(i){
   		for(var s=0;s < $('#txtAppCount').val();s++){
 			if($('#txtSelectedtStaffId'+s).val() == array[i]){
 				$('#chkSelected'+$('#txtSelectedtStaffId'+s).val()).prop('checked','true');
 				$("#frmMultiStaff > table.display1 > tbody > tr#"+s+"").css('background-color','#29abe1');
 			}  		
   		}
	});
}

function fnEachselectallLocalStaff(highid){
	 $("#frmMultiStaff > table.display1 > tbody > tr").removeAttr('style');
	 $("#frmMultiStaff > table.display1 > tbody > tr td a").css('color','#000');
	 $("#frmMultiStaff > table.display1 > tbody > tr td#chApp input[type='checkbox']:checked").each(function() {
			var highid=$(this).closest('tr').attr('id');
		   	$("#frmMultiStaff > table.display1 > tbody > tr#"+highid+"").css('background-color','##29abe1');
		   	$("#frmMultiStaff > table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	 });
}

$(document).ready(function(){
	fnCheckedSelectedStaffs();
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
});
</script>
<FORM NAME="frmMultiStaff" METHOD="POST" id="frmMultiStaff">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtStaffCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtStaffInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" id="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" id="txtStaffArray" value="">
<input type="hidden" id="txtStaffNameArray" value="">
<input type="hidden" name="htxtStaffChecked" id="htxtStaffChecked" value="<%=checkedSelStaff%>">
<input type="hidden" name="htxtStaffNameChecked" id="htxtStaffNameChecked" value="<%=checkedSelStaffName%>">
<input type="hidden" name="txtAppCount" id="txtAppCount" value="<%=arrListMain.size()%>"/>

		<table border="0" id="tableID" width="100%" cellpadding="0"	cellspacing="1" style="!important;padding-bottom: 10px">
			<tbody>
				<tr>
			<td nowrap><message:message code="roleCode" /></td>
			<td>
				<select class="chosen-select" name="fieldValue1" id="lstFieldValue1" size=1 onchange="fnStaffList()" style="width: 300px;">
				<option selected='selected' value="-1"><message:message code="select" /></option>
			         <% for(int i = 0; i< roleCodeAC.size(); i++){
			        	 AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb)roleCodeAC.get(i);
						%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}%> 
				</select>			
			</td>
			<td><message:message code="gradeCode" />&nbsp;<span style="color:red;">*</span></td>
			<td>
				<select class="chosen-select" name="fieldValue2" id="lstFieldValue2" size=1 onchange="fnStaffList()" style="width: 300px;" >
					<option selected='selected' value="-1"><message:message code="select" /></option>
			      <% for(int i = 0; i< gradeCodeAC.size(); i++){
			        	 AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb)gradeCodeAC.get(i);
						%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}%> 
				</select>
			</td>			
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="staffAttribute3" /></td>
			<td id="tdID">
				<select class="chosen-select" name="fieldValue3" id="lstFieldValue3" size=1 onchange="fnStaffList()" style="width: 300px;">
				<option selected='selected' value="-1"><message:message code="select" /></option>
			          <% for(int i = 0; i< staffAttributeAC.size(); i++){
			        	 AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb)staffAttributeAC.get(i);
						%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}%> 
				</select>			
			</td>
		</tr>
		</tbody>
		</table>
		 <table class="display1" id="gridtableID" style="width:97%;table-layout: fixed; overflow: hidden;">
		 <colgroup>
	        <col width="5px">
	        <col width="15px">
	        <col width="15px">
	        <col width="25px">
	        <col width="85px">
	       	</colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectallLocalStaff('chkAll')"/></th>
		 		<th class="ui-state-default" nowrap><message:message code="country" /></th>
				<th class="ui-state-default" nowrap><message:message code="leBook" /></th> 
				<th class="ui-state-default" nowrap><message:message code="staffId" /></th>
				<th class="ui-state-default" nowrap><message:message code="name" /></th>
				</tr>
            </thead>
	        <tbody id="staffPopupId">
	        <%if ((intRecCount  == -1) && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (SurveyAssignmentVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
			</script>	
			<%}else if (intRecCount > 0){
				for(Ctr=0; Ctr < arrListMain.size(); Ctr++){
				%>
		
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (SurveyAssignmentVb) arrListMain.get(Ctr);%>
		<td align="center" id="chApp">
			<input onClick="fnEachselectallLocalStaff('<%=Ctr %>n');removeUncheckedStaff('chkSelected<%=vObjMain.getStaffId()%>','<%=Ctr%>')" class="<%=Ctr%>" type="checkbox" name="chkSelected<%=Ctr%>" id="chkSelected<%=((vObjMain.getStaffId().length()>23)?vObjMain.getStaffId().substring(0, 23)+"..":vObjMain.getStaffId())%>">
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getCountry().length()>=23)?vObjMain.getCountry():"")%>"><%=((vObjMain.getCountry().length()>23)?vObjMain.getCountry().substring(0, 23)+"..":vObjMain.getCountry())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getLeBook().length()>=23)?vObjMain.getLeBook():"")%>"><%=((vObjMain.getLeBook().length()>23)?vObjMain.getLeBook().substring(0, 23)+"..":vObjMain.getLeBook())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getStaffId().length()>=23)?vObjMain.getStaffId():"")%>"><%=((vObjMain.getStaffId().length()>23)?vObjMain.getStaffId().substring(0, 23)+"..":vObjMain.getStaffId())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=vObjMain.getStaffName()%>"><%=vObjMain.getStaffName()%></a>
			<input type="hidden" name="txtCountry<%=Ctr%>" id="txSelectedtCountry<%=Ctr%>" value="<%=vObjMain.getCountry()%>">
			<input type="hidden" name="txtLeBook<%=Ctr%>" id="txSelectedtLeBook<%=Ctr%>" value="<%=vObjMain.getLeBook()%>"> 
			<input type="hidden" name="txtStaffId<%=Ctr%>" id="txtSelectedtStaffId<%=Ctr%>" value="<%=vObjMain.getStaffId()%>">
			<input type="hidden" name="txtStaffName<%=Ctr%>" id="txtSelectedStaffName<%=Ctr%>" value="<%=vObjMain.getStaffName()%>">
			<%-- <input type="hidden" name="txtSequence<%=Ctr%>" value="<%=vObjMain.getDetSeq()%>"> --%>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=5 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>

<!-- For Grid -->
<%if(intRecCount<21){
  //Ctr = Ctr+2;
  for(; Ctr<=intDisplaySize-1; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
  	<td id="chApp">&nbsp;</td>
    <td id="t">&nbsp;</td>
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
	<div id="pag">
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
 </div>
<%}%>
<div id="btnOnlyClose">
  <tr>
    <td style="width:10%"></td>
    <td width="30" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <% if (intRecCount >0){%>
       <a href="#" style="width: 30px" class="button approve" onclick="fnSelectedStaff()" title="<message:message code="ok" />"><message:message code="ok" /></a>
      <% }else{%>
         	 <a href="#" style="width: 30px" class="button approve" onclick="lightclosereview()" title="<message:message code="ok" />"><message:message code="ok" /></a>
       <%}%>
      </div>
    </td>
</tr>
</div>
<script>
/* fnCheckedSelectedStaffs(); */
</script>
</FORM>

 <div id="Popupdiv1">
</div>

<style>
ul.x-tab-strip-top{
background-image:none !important;
background-color:#FFFFFF !important;
}


.x-tab-panel-header{
border:none !important;
}
.bgWhite{
	background:#fff;
	height:100%;
	overflow:auto;
	
}
.x-tab-panel{overflow:hidden;
width: 50%
}
</style>
