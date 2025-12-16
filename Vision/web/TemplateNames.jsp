<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.TemplateNameVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	TemplateNameVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList<NumSubTabVb> arrListNAICSStatus = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	ArrayList<AlphaSubTabVb> defaultAcquProcessTypeArrayC = null; 
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
	Date date = new Date();
   
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			arrListNAICSStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			defaultAcquProcessTypeArrayC = (ArrayList) list.get(2);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new TemplateNameVb();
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
		vObjMain = (TemplateNameVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (TemplateNameVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var currentDate ='<%=dateFormat.format(date)%>';
var dbstatus = '<%=vObjMain.getTemplateStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';

function disableKeyFields(disableValue){
	document.frmTemplateNames.txtTemplateName.disabled = disableValue;
	document.frmTemplateNames.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	document.frmTemplateNames.txtCurrVersionNo.disabled = disableValue;
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearTemplateNames.html","frmTemplateNames");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryTemplateNames.html","frmTemplateNames");	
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
			queryString = $("#frmTemplateNames").serialize();
			
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupTemplateNames.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
	      			showProgressBar();
	   	 	  },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
	  	  	  },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnReview(){
	isReviewWindowOpen=true;
	
	var templateName = '';
	if(document.getElementById('txtTemplateName')){
		templateName=document.getElementById('txtTemplateName').value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
    queryString=queryString+'templateName='+templateName;
    queryString=queryString+'&csrfPreventionSalt='+saltToken;

	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
	    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
	        	$(".slidingDiv").slideToggle();
	            $(this).toggleClass("expanded");
	            if(screen.height<=768){
	            	$('.white_overlaycontent').toggleClass("expand1");
	            }else{
	            	$('.white_overlaycontent').toggleClass("expand");
	            }
	    	}
	 }	
     if(ajx_req1){
 	  	ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewTemplateNames.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
		 	  		document.getElementById('lightcontentreview').style.display='none';
					document.getElementById('fadecontentreview').style.display='none';	
         		    showProgressBar();
      	 	  },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentreview').style.display='block';
					document.getElementById('fadecontentreview').style.display='block';
					 $('.slidingDiv1 > .display1').dataTable( {
				 		"scrollY":"450px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false
				 	  });			
     	      },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentreview').html(output);
 			      }else{
 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}
function fnValidate(){
	if(!stringHasValue(document.getElementById('txtTemplateName').value)){
		$.msgBox({
		    title:"<message:message code='templateName' javaScriptEscape='true' />",
		    content:"<message:message code='alertTemplateName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtTemplateName').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGeneralDescription').value)){
		$.msgBox({
		    title:"<message:message code='description' javaScriptEscape='true' />",
		    content:"<message:message code='alertDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtGeneralDescription').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFeedCategory').value)){
		$.msgBox({
		    title:"<message:message code='feedCategory' javaScriptEscape='true' />",
		    content:"<message:message code='alertFeedCategory' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtFeedCategory').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFeedStgName').value)){
		$.msgBox({
		    title:"<message:message code='stagingName' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /> <message:message code='stagingName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtFeedStgName').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProgram').value)){
		$.msgBox({
		    title:"<message:message code='program' javaScriptEscape='true' />",
		    content:"<message:message code='alertProgram' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProgram').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProcessSequence').value)){
		$.msgBox({
		    title:"<message:message code='processSequence' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='processSequence' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProcessSequence').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstDefaultAcquProcessType').value =='-1'){
		$.msgBox({
		    title:"<message:message code='defaultAcquProcessType' javaScriptEscape='true' />",
		    content:"<message:message code='alertlstDefaultAcquProcessType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstDefaultAcquProcessType').chosen().trigger("liszt:activate");
		    document.getElementById('lstDefaultAcquProcessType').focus(); }
		});
		return false;
	}
	var defaultAcquProcessType=document.getElementById('lstDefaultAcquProcessType').value;
	if(defaultAcquProcessType == "XLS"){
		if(!stringHasValue(document.getElementById('txtExcelTemplateId').value)){
			$.msgBox({
			    title:"<message:message code='excelTemplateId' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='excelTemplateId' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtExcelTemplateId').focus(); }
			});
			return false;
		}
		if(!stringHasValue(document.getElementById('txtExcelFilePattern').value)){
			$.msgBox({
			    title:"<message:message code='excelFilePattern' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='excelFilePattern' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtExcelFilePattern').focus(); }
			});
			return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtFilePattern').value)){
		$.msgBox({
		    title:"<message:message code='filePattern' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='filePattern' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtFilePattern').focus(); }
		});
		return false;
	} 
	if(!stringHasValue(document.getElementById('txtSubAdfNumber').value)){
		$.msgBox({
		    title:"<message:message code='subAdfNumber' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='subAdfNumber' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtSubAdfNumber').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstTemplateStatus').value =='-1'){
		document.getElementById('lstTemplateStatus').value = '0';
		$('#lstTemplateStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstTemplateStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    $('#lstTemplateStatus').chosen().trigger("liszt:activate"); 
			    document.getElementById('lstTemplateStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addTemplateNames.html","frmTemplateNames");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbstatus == 9 && document.getElementById('lstTemplateStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTemplateStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTemplateStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTemplateStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTemplateStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstTemplateStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTemplateStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTemplateStatus').focus(); }
			});
			return false;
		}
		if ((!(dbstatus == 0)) && (!(document.getElementById('lstTemplateStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTemplateStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTemplateStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstTemplateStatus').selectedItem && (document.getElementById('lstTemplateStatus').value == 1 
				|| document.getElementById('lstTemplateStatus').value == 9 || document.getElementById('lstTemplateStatus').value == 2)){
			document.getElementById('lstTemplateStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTemplateStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTemplateStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstTemplateStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTemplateStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTemplateStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyTemplateNames.html","frmTemplateNames");
	}
}
function fnDelete(){
	if(fnValidate()){
		if (dbstatus == 9){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		fnSubmitForm("deleteTemplateNames.html","frmTemplateNames");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveTemplateNames.html","frmTemplateNames");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectTemplateNames.html","frmTemplateNames");
	}
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryTemplateNames.html","frmTemplateNames");
}
function fnProgram(txtProgram,txtProgramDesc,title){
	var program = $('#txtProgram').val();
	var query = " Select PROGRAM, PROGRAM_DESCRIPTION from ( "+
				" SELECT Distinct PROGRAM, PROGRAM_DESCRIPTION FROM PROGRAMS WHERE PROGRAM_STATUS = 0 AND PROGRAM_TYPE='MODULE' "+
				" Union "+
				" Select Distinct Program, (Program)' - Generic Internal' From Generic_Build_Mappings t1 where EXECUTION_TYPE = 'PRCMAIN' "+
				" and not exists (select 'x' from programs t2 where t2.program = t1.program)) t1";
		if(program!= null && stringHasValue(program)){
			query =  query+" Where PROGRAM LIKE ___"+program+"---!";
		}
		query =  query+" ORDER BY PROGRAM ";
	fnQueryString(txtProgram,'',txtProgramDesc, "<message:message code='program'/>", "<message:message code='description'/>", '', title, query, 2,'PROGRAM_DESCRIPTION');
}
function fnClearDescription(){
	
 if(!stringHasValue(document.getElementById('txtProgram').value)){
	  document.getElementById('txtProgramDesc').value = ""; 
 }
}
function fnStagingName(txtFeedStgName, title){
	var tableName = document.getElementById(txtFeedStgName).value;
	var query = "SELECT TABLE_NAME, TABLE_DESCRIPTION FROM VISION_TABLES WHERE TABLE_STATUS = 0 ";
	if(stringHasValue(tableName)){
		query =  query+" AND TABLE_NAME LIKE ___"+tableName+"---! ";
	}
	query = query + " ORDER BY TABLE_NAME";
	fnQueryString(txtFeedStgName, '', '', "<message:message code='tableName'/>", "<message:message code='description'/>", '', title, query, 2,'TABLE_DESCRIPTION');	
}
function fnQueryString(targetField1, targetField2, targetField3, header1, header3, header2, title, query, numberOfCol,Des){
	queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'header1='+header1;
	if(stringHasValue(header2)){
		queryString=queryString+'&header2='+header2;
	}
	queryString=queryString+'&header3='+header3;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetFieldDesc='+targetField3;
	if(stringHasValue(targetField2)){
		queryString=queryString+'&targetField2='+targetField2;
	}
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	
		
	if(Des != '')
		queryString=queryString+'&description='+Des;	

	queryString=queryString+'&query='+query;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	fnMagnifierContents(numberOfCol);
}

function fnMagnifierContents(numberOfCol){
	var c=$('#lightcontent').attr('class');
	if(c=='white_overlaycontent ui-draggable'){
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
	 if(ajx_req1){
		ajx_req1.abort();
	 }
     fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
        beforeSend: function (){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
   		    showProgressBar();
	  	},complete: function (){
          	hideProgressBar();
			if(numberOfCol==2 || numberOfCol==0){
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
    					{ width: '20%'},{ width: '80%' }
                          ]
     		 	  }); 
          	}else if(numberOfCol==3){
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
		    					{ width: '15%'},{width: '15%'},{ width: '70%' }
                          ]
     		 	  }); 
          	}else{
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
		    					{ width: '10%'},{width: '10%'},{width: '10%'},{ width: '70%' }
                          ]
     		 	  }); 
          	} 
        },success: function(output) {
        	var el = document.createElement( 'div' );
		    el.innerHTML = output;
		    var errorMsg = $(el).find('#txtErrorMsg').val();
	        	if(errorMsg != 'Resend'){
		        	if(output!="" && output!="0"){
				 		$('#lightcontentreview').html(output);
			    	}else{
				 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
			    	}
	        	}else{
	        		fnMagnifierContents(numberOfCol);
	        	}
		}
	  });
}

function fnViewName(){
	var templateName = document.getElementById('txtTemplateName').value;
	if(stringHasValue(templateName)){
		document.getElementById('txtViewName').value=templateName;
	}else{
		document.getElementById('txtViewName').value="";
	}
	return false;
}

function fnPlusMinusProgram(txtProgram,txtCurrVersionNo){
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
	    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
	        	$(".slidingDiv").slideToggle();
	            $(this).toggleClass("expanded");
	            if(screen.height<=768){
	            	$('.white_overlaycontent').toggleClass("expand1");
	            }else{
	            	$('.white_overlaycontent').toggleClass("expand");
	            }
	    	}
	    }	
    
    if("1"==document.getElementById('txtCurrVersionNo').value){ 
    }else{
      document.getElementById('imgTemplateName').style.display = "inline-block";
      document.getElementById('imgPlusMinusProgram').style.display = "inline-block";
    }
	if(document.getElementById('txtProgram').value!=null && document.getElementById('txtProgram').value!=""){
		var queryString='';
			queryString=queryString+'txtProgram='+document.getElementById('txtProgram').value;
	    		queryString=queryString+'&csrfPreventionSalt='+saltToken
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   	var programCheck=true;
	   	console.log(queryString);
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'programScreenPop.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){ 
		 	  		document.getElementById('lightcontentPop').style.display='none';
					document.getElementById('fadecontentPop').style.display='none';	
	      			showProgressBar();
	   	 	  },complete: function (){ 
		          	hideProgressBar();
		          	if(programCheck ==true){
			        	document.getElementById('lightcontentPop').style.display='block';
						document.getElementById('fadecontentPop').style.display='block';		
						var w=$('#center').parent().width();
						var aw=(w-746)/2;
						$('.white_overlaycontentPop').css('left','10%');
						$('.white_overlaycontentPop').css('right','30%');
						$('.white_overlaycontentPop').css('top','5% !important');
		          	}
	  	  	  },success: function(output) {
			 	 if(output!="" && output!="0"){
			 		 var el = document.createElement( 'div' );
		             	 el.innerHTML = output;
			         if($(el).find('#txtProgramCheck').length>0){
						if($(el).find('#txtProgramCheck').val()==false || $(el).find('#txtProgramCheck').val()=="false"){
							 $.msgBox({
							    title:"<message:message code='program' javaScriptEscape='true' />",
							    content:"Program does not exist in Generic_Build_Mappings Table",
							    type:"error",
							    afterClose: function() {
									document.getElementById('txtProgram').focus();
								}
							}); 
							programCheck =false;
							return false;
						}else{
							$('#lightcontentPop').html(output);
						 	$('body').append('<div id="commonOverlay" style="z-index:20 !important;"></div>');
			         	}
			         }
			      }else{
			 		  $('#lightcontentPop').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			 		 $('body').append('<div id="commonOverlay" style="z-index:20 !important;"></div>');
			      }
	 			}
		  });
	}else{
		$.msgBox({
		    title:"<message:message code='program' javaScriptEscape='true' />",
		    content:"Please select existing program",
		    type:"error",
		    afterClose: function() {
				document.getElementById('txtProgram').focus();
			}
		});
		return false;
	}
}

function fnTemplateName(txtTemplateName,txtCurrVersionNo,type){
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
    if("1"==document.getElementById('txtCurrVersionNo').value){ 
   }else{
      document.getElementById('imgTemplateName').style.display = "inline-block";
       document.getElementById('imgPlusMinusProgram').style.display = "inline-block";
   }
	if(document.getElementById('txtTemplateName').value!=null && document.getElementById('txtTemplateName').value!=""){
		var queryString='';
			queryString=queryString+'txtTemplateName='+document.getElementById('txtTemplateName').value;
		if(type=="mag"){
			queryString=queryString+'&txtCurrVersionNo='+document.getElementById('txtCurrVersionNo').value;
		}else{
			queryString=queryString+'&txtCurrVersionNo='+document.getElementById('txtVersionNo').value;
		}
			queryString=queryString+'&csrfPreventionSalt='+saltToken
	   	if(ajx_req1){
	   		
	  		ajx_req1.abort();
	  	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'templateNameScreenPop.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
	         	showProgressBar();
	         	document.getElementById('lightcontentSelection').style.display='none';
				document.getElementById('fadecontentSelection').style.display='none';
	      	 }, complete: function (){
		      	 if(document.getElementById('frm_winpopup_TempDesign')){
		      		$('body').append('<div id="commonOverlay"></div>');
			       	hideProgressBar();
			       	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';
	
		 	        var w=$('#center').parent().width();
		 			var Cw=(w*98)/100;
		 			var Lw= (w*2)/100-10;
		 			$('#lightcontentSelection').css('left',Lw);
		 			$('#lightcontentSelection').css('width',Cw);
		 			$('#lightcontentSelection').css('max-width',Cw);
		 			$('#lightcontentSelection').css('top','-10%');
		      	 }
			     if(type!="mag"){
					document.getElementById('txtCurrVersionNo').value=document.getElementById('txtVersionNo').value;
				 }
			     var mainVersionNo="";
			 		var currVersionNo ="";
			 
			 		 if(document.getElementById('txtCurrVersionNo')){
			 			 mainVersionNo = document.getElementById('txtCurrVersionNo').value;
			 		 }
			 	 	//var mainVersionNo = document.getElementById('txtCurrVersionNo').value;
			 		 if(document.getElementById('txtVersionNo')){
			 			  currVersionNo = document.getElementById('txtVersionNo').value;
				 	 }
	      		//	var currVersionNo = document.getElementById('txtVersionNo').value;
			     if(mainVersionNo != currVersionNo){
					$('#dragText > div > ul > li#imgMod').css('display', 'none');
					$('#dragText > div > ul > li#imgDel').css('display', 'none');
				 } 
	     	 },success: function(output) { 
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentSelection').html(output);
			      }
	 		 }
		});
	}else{
		$.msgBox({
		    title:"<message:message code='templateName' javaScriptEscape='true' />",
		    content:"Please enter Existing Template Name value",
		    type:"error",
		    afterClose: function() { }
		});
		return false;
	}
}

$(document).ready(function() {
	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);
	
});
</script>

<div id="mainDiv">
  <form  action="post" name="frmTemplateNames" id="frmTemplateNames">
	<input type="hidden" id="popup" name="popup"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="makerName" value="<%=vObjMain.getMakerName()%>"/>
	<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	  <tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
			<select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:384px;">
				<option selected value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
					if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap><message:message code="status" /></td>
		<td>
			<select class='chosen-select'  name="templateStatus" id="lstTemplateStatus" style="width:384px;">
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < arrListNAICSStatus.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) arrListNAICSStatus.get(Ctr);
					if (vObjMain.getTemplateStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="templateName" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="templateName" id="txtTemplateName" value="<%=vObjMain.getTemplateName()%>" 
			maxlength=45   onblur="fnViewName();return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
		    type="text" size="25" autocomplete="off" style="width: 375px;text-transform: uppercase;" >
		   <img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgTemplateName" class="magimg" onclick="fnTemplateName('txtTemplateName','txtCurrVersionNo','mag')" />
		</td>
		<td id="tdID" nowrap><message:message code="generalDescription" /></td>
		<td id="tdID"   >
			<input class=" x-form-text x-form-field" type="text" autocomplete="off" style="width: 375px;" 
			name="generalDescription" id="txtGeneralDescription" value="<%=vObjMain.getGeneralDescription()%>" size="80" maxlength=80>
		</td>
	</tr>
	<tr>
	    <td nowrap="nowrap" id="tdID"><message:message code="feedCategory" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 375px; text-transform: uppercase" value="<%=vObjMain.getFeedCategory()%>"
			 onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
		    name="feedCategory" id="txtFeedCategory" maxlength=45>
		</td>
		<td id="tdID" nowrap><message:message code="stagingName" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="feedStgName" id="txtFeedStgName" value="<%=vObjMain.getFeedStgName()%>" 
			maxlength=30 onBlur="fnEnterAlphaNumberSpecialChars(event, this,'_');fnTrimText()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumberSpecialChars(event, this,'_');" 
		   type="text" size="25" autocomplete="off" style="width: 375px;text-transform: uppercase;" >
		   <img src="images/nav_screen_23.png" id="imgFeedStgName" class="magimg" 
			onclick="fnStagingName('txtFeedStgName','<message:message code='stagingName' />')"/>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="viewName" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="viewName" id="txtViewName" value="<%=vObjMain.getViewName()%>"  readonly="readonly"
			maxlength=30   onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
		   type="text" size="25" autocomplete="off" style="width: 375px;text-transform: uppercase;" >
		</td>
		<td nowrap id="tdID"><message:message code="defaultAcquProcessType" /></td>
		<td id="tdID">
			<select  name="defaultAcquProcessType" id="lstDefaultAcquProcessType" style="width:384px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < defaultAcquProcessTypeArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) defaultAcquProcessTypeArrayC.get(Ctr);
				if (vObjMain.getDefaultAcquProcessType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID"><message:message code="program" /></td>
		<td id="tdID">
			<input type="text" style="width:375px;text-transform: uppercase" autocomplete="off" size="25" 
			onBlur="fnEnterAlphaNumberSpecialChars(event, this,'_');fnTrimText()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumberSpecialChars(event, this,'_');"
			maxlength="20" value="<%=vObjMain.getProgram()%>" id="txtProgram" name="program" class=" x-form-text x-form-field">
			<img src="images/nav_screen_23.png" id="imgProgram" class="magimg" onclick="fnProgram('txtProgram','txtProgramDesc', '<message:message code='program' />')"/>
			<!-- <img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgPlusMinusProgram" class="magimg" onclick="fnPlusMinusProgram('txtProgram','txtCurrVersionNo')" /> -->
			<img  id="imgPlusMinusProgram" /> 
		</td>
		<td id="tdID" nowrap><message:message code="description" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="programDesc" id="txtProgramDesc" value="<%=vObjMain.getProgramDesc()%>" readonly="readonly"
			maxlength=30   onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
		   type="text" size="25" autocomplete="off" style="width: 375px;text-transform: uppercase;" >
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID"><message:message code="processSequence" /></td>
		<td id="tdID">
			<input type="text" style="width:375px;text-align: right;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="3" value="<%=vObjMain.getProcessSequence()%>" id="txtProcessSequence" name="ProcessSequence" class=" x-form-text x-form-field">
	 	</td>
		<td nowrap id="tdID"><message:message code="excelTemplateId" /></td>
	    	<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 375px;text-transform: uppercase" value="<%=vObjMain.getExcelTemplateId()%>"
				 onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				 name="excelTemplateId" id="txtExcelTemplateId" maxlength=45>
			</td>	
	</tr>		
	<tr>
		<td nowrap="nowrap" id="tdID"><message:message code="filePattern" /></td>
			<td id="tdID"><textarea name="filePattern" onblur="fnTrimText()" class="txt" 
			style="width :375px;height:50px;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" 
			id="txtFilePattern" cols="85" rows="12" maxlength="150"><%=vObjMain.getFilePattern()!=null?vObjMain.getFilePattern():""%></textarea>
			</td>
		<td nowrap="nowrap" id="tdID"><message:message code="excelFilePattern" /></td>
			<td id="tdID"><textarea name="excelFilePattern" onblur="fnTrimText()" class="txt" 
			style="width :375px;height:50px;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" 
			id="txtExcelFilePattern" cols="85" rows="12" maxlength="150"><%=vObjMain.getExcelFilePattern()!=null?vObjMain.getExcelFilePattern():""%></textarea>
			</td>	
    </tr>
    <tr>
		<td nowrap="nowrap" id="tdID"><message:message code="curVersionNo" /></td>
		<td id="tdID">
			<input type="text" style="width:375px;text-align: right;text-transform: uppercase"  autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, true, false);" onkeyup="extractNumber(this,3,6,false);blockNonNumbers(this, event, true, false);""
			maxlength="6" value="<%=vObjMain.getCurrVersionNo() !=null?vObjMain.getCurrVersionNo():""%>" id="txtCurrVersionNo" name="currVersionNo" class=" x-form-text x-form-field">
	 	 </td>
    	<td nowrap id="tdID"><message:message code="effectiveDate" /></td>
			<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 375px;background-color:white" value="<%=vObjMain.getEffectiveDate()!=null?vObjMain.getEffectiveDate():""%>"
			 name="effectiveDate"  id="txtEffectiveDate" maxlength=10>
		   </td>
    </tr>	
    <tr>
		<td nowrap="nowrap" id="tdID"><message:message code="subAdfNumber" /></td>
		<td id="tdID">
			<input type="text" style="width:375px;text-align: right;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=vObjMain.getSubAdfNumber() !=-1?vObjMain.getSubAdfNumber():""%>" id="txtSubAdfNumber" name="subAdfNumber" class=" x-form-text x-form-field">
	  </td>
	</tr>
</table>
</form>
</div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
	<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMaker()%> 
							<input type="hidden" name="htxtmainmaker" id="htxtmainmaker" value="<%=vObjMain.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=vObjMain.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=vObjMain.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier"  id="htxtmainverifier" value="<%=vObjMain.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=vObjMain.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=vObjMain.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" id="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>'; 
			<%if(exceptionCode.getErrorCode()==16){%>
			actionType = 'Delete';
		     <%}%>
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<%=strResult%>",
				    type:"error"
				});
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmTemplateNames.elements.length;
				for (i=0;i<limit;i++) {
					document.frmTemplateNames.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
<script type="text/javascript">
	$(function() {
		var currentDate = '<%=dateFormat.format(date)%>'; 
		var date = currentDate.split("-");
		$('#txtEffectiveDate').datepick({minDate: new Date(date[2], date[1]-1, date[0] )});
	});
</script>
<script type="text/javascript">
	  $(function() {
		$('#txtDateLastBackup').datepick();
      });
	  document.getElementById('idPreviousActionType').value = actionType;
	  if("1"==document.getElementById('txtCurrVersionNo').value){
      }else{
        document.getElementById('imgTemplateName').style.display = "inline-block";
        document.getElementById('imgPlusMinusProgram').style.display = "inline-block";
      }
	  function isValidTableName(e,vfield){
			var key;
			var keychar;
			if (window.event)
				key = window.event.keyCode;
			else if (e)
				key = e.which;
			else
				return true;
			keychar = String.fromCharCode(key);
			keychar = keychar.toUpperCase();
			if ((key==null) || (key==0) || (key==8) || 
				(key==9) || (key==27) )
				return true;
			else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ#_0123456789").indexOf(keychar) > -1))
				return true;
			else
				return false;
		}
</script>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review"/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	<div id="lightcontentSelection" class="white_overlaycontentselection" style="left: 6%;">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" 
				style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
				class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="frlAttributes" /></span>
		</div>
		<div class="slidingDivSelection"
			style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
		</div>
	</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>

<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="query"/></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>


<div id="lightcontentPop" class="white_overlaycontentPop">
	<div class="wowwindow-controlbar">
		<div onclick="lightcloseProPopup();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="query"/></span>
	</div>
	<div class="slidingDivPop" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontentPop" class="black_overlaycontentPop"></div>


<div id="lightcontentPop1" class="white_overlaycontentPop1">
	<div class="wowwindow-controlbar">
		<div onclick="lightcloseProPopup1();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="query"/></span>
	</div>
	<div class="slidingDivPop1" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontentPop1" class="black_overlaycontentPop1"></div>

<div id="lightcontentPop2" class="white_overlaycontentPop2">
	<div class="wowwindow-controlbar">
		<div onclick="lightcloseProPopup2();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
	</div>
	<div class="slidingDivPop2" style="display: block;background-color:#000;height:500px;width:560px;"></div>
</div>
<div id="fadecontentPop2" class="black_overlaycontentPop2"></div>

<div id="lightcontentPop3" class="white_overlaycontentPop3">
	<div class="wowwindow-controlbar">
		<div onclick="lightcloseProPopup3();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
	</div>
	<div class="slidingDivPop3" style="display: block;background-color:#000;height:500px;width:560px;"></div>
</div>
<div id="fadecontentPop3" class="black_overlaycontentPop3"></div>

<div id="lightcontentPop4" class="white_overlaycontentPop4">
	<div class="wowwindow-controlbar">
		<div onclick="lightcloseProPopup4();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
	</div>
	<div class="slidingDivPop4" style="display: block;background-color:#000;height:500px;width:560px;"></div>
</div>
<div id="fadecontentPop4" class="black_overlaycontentPop4"></div>

<div id="lightcontentPop5" class="white_overlaycontentPop5">
	<div class="wowwindow-controlbar">
		<div onclick="lightcloseProPopup5();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
	</div>
	<div class="slidingDivPop5" style="display: block;background-color:#000;height:500px;width:560px;"></div>
</div>
<div id="fadecontentPop5" class="black_overlaycontentPop5"></div>

<div id="lightcontentreviewMapping" class="white_overlaycontentreviewMapping">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereviewMapping();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"> <span id="dynTitle"> </span> - <message:message code="guidelines" /> </span>
		</div>
		<div class="slidingDivreviewMapping" style="display: block;">
			<table width="100%" border="0" cellspacing="0" cellpadding="0" id="tableID" style="padding:0px 0px 0px 10px !important;font-weight:normal;">
			   	<tbody>
				 	<tr id="tdIDGray">
			   			<td id="tdID" nowrap  style="color:#29abe1 !important;">REF_TABLE &nbsp;&nbsp;&nbsp;</td>
			   			<td id="tdID"  nowrap> 
				   			<input class=" x-form-text x-form-field" name="refTable" id="txtRefTable" value="" 
							   maxlength=30 onkeypress="return isValidTableName(event,this)" onkeyup="return isValidTableName(event,this)" onblur="isValidTableName(event,this)"
							   type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase;">
							   <img src="images/nav_screen_23.png" id="imgRefTable" class="magimg" 
								onclick="fnMagRefTable('txtRefTable','REF_TABLE');"/>
			   			</td>
			   		</tr>
			   		<tr id="tdIDGray">
			   			<td id="tdID" nowrap style="color:#29abe1 !important;">REF_COLUMN &nbsp;&nbsp;&nbsp;</td>
			   			<td id="tdID" nowrap>
			   				<input type='hidden' name="refColumn" id="txtRefColumn" value="" >
							<div id="refeDataColumnContainer"> </div> 
			   			</td>
			   		</tr>
			   		<tr id="tdIDGray">
			   			<td id="tdID" nowrap style="color:#29abe1 !important;">REF_COLUMNDESC &nbsp;&nbsp;&nbsp;</td>
			   			<td id="tdID" nowrap>
				   			<input type='hidden' name="refColumnDesc" id="txtRefColumnDesc" value="">
				   			<div id="refeDataColumnContainerDesc"> </div>
			   			 </td>
			   		</tr>
			   		<tr>
			   			<td id="tdID" nowrap style="color:#29abe1 !important;">REF_FILTER &nbsp;&nbsp;&nbsp;</td>
			   			<td id="tdID" nowrap>   
			   			<input class=" x-form-text x-form-field" name="refFilter" id="txtRefFilter" value="" 
						   maxlength='30' 
						   type="text" size="30" autocomplete="off" style="width:375px;text-transform: uppercase;">
			   			</td>
			   		</tr>
				</tbody>
			</table>
		    <table border="0" width="350" align="center" style="width: 99%;border: 1px solid #ccc; padding:2px 0px 5px 0px; margin:7px auto 5px;">
			  <tr>
			    <td id="tdApproverec" width="70">
			      <div align="center" id="imgApproverec1" >
			      	<a href="#" style="width:auto;" class="button large approve" title="<message:message code="confirm" />" onclick="fnUpdateGuideline()"><message:message code="confirm" /></a>
			      </div>
			    </td>
			  </tr>
		</table>
		</div>
	</div>
<div id="fadecontentreviewMapping" class="black_overlaycontentreview"></div>
<%if(queryPopupLength >2){%>
	<script>
	if(sessionStorage.getItem("popup")!=''){
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';
		$("#lightcontent").html(sessionStorage.getItem("popup"));
		$(".slidingDiv").slideToggle();
	    $(this).toggleClass("expanded");
	    if(screen.height<=768){
	    	$('.white_overlaycontent').toggleClass("expand1");
	    }else{
	    	$('.white_overlaycontent').toggleClass("expand");
	    }
	}
	</script>
<%}%>

<script type="text/javascript">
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
<style type="text/css">
.white_overlaycontentreviewMapping {
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    z-index: 1002;
    left: 0;
    position: absolute;
    right: 0;
    top: 5%;
}
#lightcontentreviewMapping {
    background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 5%;
    z-index: 9999;
}
.black_overlaycontentreviewMapping {
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
.slidingDivreviewMapping {
    border: 3px solid #34549A;
    border-top: none;
}
.black_overlaycontentselection {
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
.white_overlaycontentselection {
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    z-index: 1002;
    left: 0;
    max-width: 856px;
    min-width: 33%;
    position: absolute;
    right: 0;
    top: 5%;
    width: 586px;
}
.white_overlaycontentPop {
    z-index: 22 !important;
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    left: 0;
    position: absolute;
    right: 0;
    width: 80% !important;
}
.black_overlaycontentPop {
    display: none;
    height: 100%;
    left: 0;
    top: 0;
    width: 100%;
}
.slidingDivPop {
    border: 3px solid #005a89;
    border-top: none;
    padding-top: 10px;
    width: 740px;
    padding-bottom: 10px;
    position: relative;
    width: fit-content;
}
.white_overlaycontentPop1 {
    z-index: 22 !important;
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    left: 0;
    position: absolute;
    right: 0;
    top: -10%;
    width: 786px;
}
.white_overlaycontentPop2 {
    z-index: 22 !important;
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    left: 0;
    position: absolute;
    right: 0;
    top: -10%;
    width: 786px;
}
.white_overlaycontentPop3 {
    z-index: 22 !important;
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    left: 0;
    position: absolute;
    right: 0;
    top: -10%;
    width: 786px;
}
.white_overlaycontentPop4 {
    z-index: 22 !important;
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    left: 0;
    position: absolute;
    right: 0;
    width: 786px;
}
.white_overlaycontentPop5 {
    z-index: 22 !important;
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    left: 0;
    position: absolute;
    right: 0;
    top: -10%;
    width: 786px;
}
.black_overlaycontentPop1 {
    display: none;
    height: 100%;
    left: 0;
    top: 0;
    width: 100%;
}
.black_overlaycontentPop2 {
    display: none;
    height: 100%;
    left: 0;
    top: 0;
    width: 100%;
}
.black_overlaycontentPop3 {
    display: none;
    height: 100%;
    left: 0;
    top: 0;
    width: 100%;
}
.slidingDivPop1 {
    border: 3px solid #005a89;
    border-top: none;
    padding-top: 10px;
    width: 740px;
    padding-bottom: 10px;
    position: relative;
    width: fit-content;
}
.slidingDivPop2 {
    border: 3px solid #005a89;
    border-top: none;
    padding-top: 10px;
    width: 740px;
    padding-bottom: 10px;
    position: relative;
    width: fit-content;
}
.slidingDivPop3 {
    border: 3px solid #005a89;
    border-top: none;
    padding-top: 10px;
    width: 740px;
    padding-bottom: 10px;
    position: relative;
    width: fit-content;
}
.slidingDivPop4 {
    border: 3px solid #005a89;
    border-top: none;
    padding-top: 10px;
    width: 740px;
    padding-bottom: 10px;
    position: relative;
    width: fit-content;
}
.slidingDivPop5 {
    border: 3px solid #005a89;
    border-top: none;
    padding-top: 10px;
    width: 99.3%;
    padding-bottom: 10px;
    position: relative;
    width: fit-content;
}
.dataTables_scrollHeadInner, .display1.dataTable{
	width:100% !important;
}
</style>