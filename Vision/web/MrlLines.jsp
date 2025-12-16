<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.MrlCalculationsVb"%>
<%@page import="com.vision.vb.MrlMappingsVb"%>
<%@page import="com.vision.vb.MrlBalanceTypesVb"%>
<%@page import="com.vision.vb.MrlBalanceTypesVb"%>
<%@page import="com.vision.vb.MrlBalanceTypesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.MrlLinesVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	int intRecCount1        = 0;
	int intRecCount2        = 0;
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
	NumSubTabVb vObjNumTab   = null;
	MrlLinesVb mrlLinesVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	ArrayList<NumSubTabVb> sourceTypeAC = null;
	ArrayList<NumSubTabVb> balTypeAC = null;
	ArrayList<NumSubTabVb> ytdCalAC = null;
	ArrayList<NumSubTabVb> signChangeAC = null;
	ArrayList<NumSubTabVb> betterWorseIndAC = null;
	ArrayList<NumSubTabVb> conversionAC = null;
	ArrayList<NumSubTabVb> mrlTypeAC  = null;
	ArrayList<MrlBalanceTypesVb> balancesAC  = null;
	ArrayList<MrlMappingsVb> mrlMappingsAC  = null;
	ArrayList<ArrayList<MrlCalculationsVb>> mrlCalculationsAC  = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIAC = (ArrayList) list.get(1);
			sourceTypeAC = (ArrayList) list.get(2);
			mrlTypeAC = (ArrayList) list.get(3);
			balTypeAC = (ArrayList) list.get(4);
			ytdCalAC = (ArrayList) list.get(5);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		mrlLinesVb = new MrlLinesVb();
		balancesAC = new ArrayList();
		MrlBalanceTypesVb lvOffsetsVb = new MrlBalanceTypesVb();
		balancesAC.add(lvOffsetsVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		mrlLinesVb = (MrlLinesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			balancesAC = (ArrayList)exceptionCode.getResponse();
			mrlMappingsAC = (ArrayList)mrlLinesVb.getMrlMappingList();
			mrlCalculationsAC = (ArrayList)exceptionCode.getRequest();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = balancesAC.size();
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
		mrlLinesVb = (MrlLinesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		balancesAC = (ArrayList)exceptionCode.getResponse();
		mrlMappingsAC = (ArrayList)mrlLinesVb.getMrlMappingList();
		mrlCalculationsAC = (ArrayList)exceptionCode.getRequest();
		intRecCount = balancesAC.size();
		if(mrlCalculationsAC!= null && mrlCalculationsAC.size()>0)
			intRecCount1 = mrlCalculationsAC.size();
		intRecCount2 = mrlMappingsAC.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = mrlLinesVb.getTotalRows();
	int index = (mrlLinesVb.getInternalStatus()==0 ? 1: mrlLinesVb.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > mrlLinesVb.getTotalRows() ? mrlLinesVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ mrlLinesVb.getTotalRows();
	
%>
<script>
recordMaker = '<%=mrlLinesVb.getMaker()%>';
isGroupScreen = true;
var dbStatus = '<%=mrlLinesVb.getDbStatus()%>';
var dbSourceType = '<%=mrlLinesVb.getSourceType()%>';
screenVerificationReqd = '<%=mrlLinesVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>';
mainMaker = '<%=mrlLinesVb.getMaker()%>';
var intInitIndex = <%if(balancesAC.size()<=0){%>0<%}else{%><%=balancesAC.size() > intDisplaySize ? intDisplaySize : balancesAC.size()-1 %><%}%>;
window.history.forward(-1);

function disableKeyFields(booleanValue){
	document.frmMrlLines.txtMrlLine.disabled = booleanValue;
	document.frmMrlLines.lstRecordIndicator.disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("lstMrlBalType"+i).disabled = booleanValue;
			$('#lstMrlBalType'+i).trigger("liszt:updated");
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstRecordIndicator'+i).trigger("liszt:updated");
		}
		if(document.getElementById("lstMrlMapRecordIndicator"+i)){
			document.getElementById("lstMrlMapRecordIndicator"+i).disabled = booleanValue;
			$('#lstMrlMapRecordIndicator'+i).trigger("liszt:updated");
		}
		if(document.getElementById('htxtcountCalculations'+i)){
			var count=document.getElementById('htxtcountCalculations'+i).value;
			for(var intLoop = 0; intLoop < count; intLoop++){
				if(document.getElementById("htxtCalcnewflag"+i+intLoop).value != "true"){
					document.getElementById("lstMrlCalcRecordIndicator"+i+intLoop).disabled = booleanValue;
					$('#lstMrlCalcRecordIndicator'+i+intLoop).trigger("liszt:updated");
					document.getElementById("txtSequence"+i+intLoop).disabled = booleanValue;
				}
			}
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	fnSubmitForm("queryMrlLines.html","frmMrlLines");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	document.getElementById("divMakerVerifier1").style.display='none';
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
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
	queryString = $("#frmMrlLines").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupMrlLines.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
         		 showProgressBar();
         		 document.getElementById('lightcontent').style.display='none';
				 document.getElementById('fadecontent').style.display='none';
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
function fnQuery(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryMrlLines.html","frmMrlLines");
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
function fnReview(){
	var varMrlLine = document.getElementById('txtMrlLine').value;
	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'mrlLine='+varMrlLine;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMrlLines.html?'+queryString,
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
function fnReviewView(intIndex){
	var varMrlLine = document.getElementById('txtMrlLine').value;
	var varBalType = document.getElementById('lstMrlBalType'+intIndex).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'mrlLine='+varMrlLine;
	queryString=queryString+'&balType='+varBalType;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMrlLinesBalType.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
     		 showProgressBar();
     		 document.getElementById('lightcontentreview').style.display='none';
			 document.getElementById('fadecontentreview').style.display='none';
  	     },complete: function (){
          	 hideProgressBar();
        	 document.getElementById('lightcontentreview').style.display='block';
			 document.getElementById('fadecontentreview').style.display='block';		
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
function fnViewApprovedCalculations(count, intIndex){
	var varMrlLine = document.getElementById('txtMrlLine').value;
	var varBalType = document.getElementById('htxtdatabasebaltype'+count).value;
	var varSequence = document.getElementById('txtSequence'+intIndex).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'mrlLine='+varMrlLine;
	queryString=queryString+'&balType='+varBalType;
	queryString=queryString+'&mrlSequence='+varSequence;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMrlLinesCalculations.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
     		 showProgressBar();
     		 document.getElementById('lightcontentreview').style.display='none';
			 document.getElementById('fadecontentreview').style.display='none';
  	     },complete: function (){
          	 hideProgressBar();
        	 document.getElementById('lightcontentreview').style.display='block';
			 document.getElementById('fadecontentreview').style.display='block';		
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
function fnViewApprovedMappings(intIndex){
	var varMrlLine = document.getElementById('txtMrlLine').value;
	var varBalType = document.getElementById('lstMapBalanceType'+intIndex).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'mrlLine='+varMrlLine;
	queryString=queryString+'&balType='+varBalType;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMrlLinesMappings.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
     		 showProgressBar();
     		 document.getElementById('lightcontentreview').style.display='none';
			 document.getElementById('fadecontentreview').style.display='none';
  	     },complete: function (){
          	 hideProgressBar();
        	 document.getElementById('lightcontentreview').style.display='block';
			 document.getElementById('fadecontentreview').style.display='block';		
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
function fnClear(){
	fnSubmitForm("clearMrlLines.html","frmMrlLines");
}
var array1;
var array2;
var balTypeChecked = false;
var calculationChecked = false;
var mappingChecked = false;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtMrlLine').value)){		
		showAlert("<message:message code='mrlLine' javaScriptEscape='true' />", "<message:message code='alertMrlLine' javaScriptEscape='true' />", 'error', 'txtMrlLine');
		return false;
	}
	if (!stringHasValue(document.getElementById('txtMrlShortDesc').value)){
		showAlert("<message:message code='shortDescription' javaScriptEscape='true' />", "<message:message code='alertMRLLineShortDescription' javaScriptEscape='true' />", 'error', 'txtMrlShortDesc');
		return false;
	}
	if (!stringHasValue(document.getElementById('txtMrlDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertMRLLineDescription' javaScriptEscape='true' />", 'error', 'txtMrlDescription');
		return false;
	}
	if(document.getElementById('lstSourceType').value == "-1"){
		showAlert("<message:message code='sourceType' javaScriptEscape='true' />", "<message:message code='alertSourceType' javaScriptEscape='true' />", 'error', 'lstSourceType');
		return false;
	}
	if(document.getElementById('lstMrlType').value == "-1"){
		showAlert("<message:message code='mrlType' javaScriptEscape='true' />", "<message:message code='alertMRLType' javaScriptEscape='true' />", 'error', 'lstMrlType');
		return false;
	}
	if (!stringHasValue(document.getElementById('txtMrlControlLineBs').value)){		
		showAlert("<message:message code='mrlControlLineBs' javaScriptEscape='true' />", "<message:message code='alertMRLControlLineBS' javaScriptEscape='true' />", 'error', 'txtMrlControlLineBs');
		return false;
	}
	if (!stringHasValue(document.getElementById('txtMrlControlLinePl').value)){		
		showAlert("<message:message code='mrlControlLinePl' javaScriptEscape='true' />", "<message:message code='alertMRLControlLinePL' javaScriptEscape='true' />", 'error', 'txtMrlControlLinePl');
		return false;
	}
    if (document.getElementById('lstMrlStatus').value == -1){
    	document.getElementById('lstMrlStatus').value = 0;
    	$('#lstMrlStatus').trigger("liszt:updated");
    }
    var intCount = document.frmMrlLines.htxtBalanceTypes.value;
	for (var intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked) balTypeChecked = true;
		if(document.getElementById("chkMapping"+intidx)!=null)if(document.getElementById("chkMapping"+intidx).checked) mappingChecked = true;
		if(document.getElementById('lstSourceType').value == 1 || 
				document.getElementById('lstSourceType').value == 2 || 
				document.getElementById('lstSourceType').value == 3 || 
				document.getElementById('lstSourceType').value == 4){
			if(document.getElementById('htxtcountCalculations'+intidx)){
				var calCont = document.getElementById('htxtcountCalculations'+intidx).value
				for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
					var idx = intidx+""+calcIdx;
					if(document.getElementById('chkCalc'+idx).checked) calculationChecked = true;
				}
			}
		}
	}
    if(operation == "Add"){
		if(document.getElementById('lstMrlStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstMrlStatus');			
			return false;
		}
	}else if(operation == "Modify"){
		if(dbStatus == 9 && document.getElementById('lstMrlStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstMrlStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', '');			
			return false;
		}		
		if(document.getElementById('lstMrlStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstMrlStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstMrlStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstMrlStatus');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstMrlStatus').value == 1 || document.getElementById('lstMrlStatus').value == 9 || document.getElementById('lstMrlStatus').value == 2) && commonVb.verificationRequired){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstMrlStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstMrlStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstMrlStatus');			
			return false;
		}
	}else if(operation == "Approve"){
		if((!balTypeChecked && !calculationChecked && !mappingChecked) && document.getElementById('lstRecordIndicator').value == 0){
			showAlert("<message:message code='approve' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeApproved' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if((!balTypeChecked && !calculationChecked && !mappingChecked) && mainMaker == currentMaker){
			showAlert("<message:message code='approve' javaScriptEscape='true' />", "<message:message code='alertMakercannotapprove' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstMrlStatus').value == 1 || document.getElementById('lstMrlStatus').value == 9 || document.getElementById('lstMrlStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstMrlStatus');
			return false;
		}
	}else if(operation == "Delete"){
		if(dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstMrlStatus');			
			return false;
		}
		if((!(dbStatus == 0)) && (!(document.getElementById('lstMrlStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstMrlStatus');			
			return false;
		}
		if((!balTypeChecked && !calculationChecked && !mappingChecked) && document.getElementById('lstRecordIndicator').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertPendingrecordscannotbedeleted' javaScriptEscape='true' />", 'error', '');
			return false;
		}
	}else if(operation == "Reject"){
		if((!balTypeChecked && !calculationChecked && !mappingChecked) && document.getElementById('lstRecordIndicator').value == 0){
			showAlert("<message:message code='reject' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeRejected' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstMrlStatus').value == 0))){
			showAlert("<message:message code='reject' javaScriptEscape='true' />", "<message:message code='alertRejectallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstMrlStatus');
			return false;
		}
	}
    array1= new Array();
	var flag = false;
	var pendingRecordCount = 0;
	var intCount = document.frmMrlLines.htxtBalanceTypes.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstMrlBalanceStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		if(document.getElementById("lstRecordIndicator" + intidx).value != 0)
			pendingRecordCount++;
		array1.push(document.getElementById("lstMrlBalType" + intidx).value);
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(array1[i]==array1[j]){
				showAlert("<message:message code='balanceType' javaScriptEscape='true' />", "<message:message code='alertBalanceTypeIsAlreadySelectedPleaseselectCalidBalanceType' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	if(!flag && operation == "Add"){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertSelectAtleastOneBalanceType' javaScriptEscape='true' />", 'error', '');
		tabs.setActiveTab(1);
		return false;
	}
	if(operation == "Delete" && (document.getElementById('lstSourceType').value == 1 || document.getElementById('lstSourceType').value == 4) && balTypeChecked){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletionOfBalanceTypeWillDeleteAllChildCalculations' javaScriptEscape='true' /> "+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejApprDeleteModify(operation);
			        }
			    }
			});
			return false;
	}
	if(operation == "Modify"){
		if(dbSourceType >0 && dbSourceType<5){
			if(!balTypeChecked && !(document.getElementById('lstSourceType').value >0 && document.getElementById('lstSourceType').value<5)){
				$.msgBox({
				    title:"<message:message code='confirm' javaScriptEscape='true' />",
				    content:"<message:message code='alertModifyingTheMRLSourceTypeWillRemoveAllTheCalculations' javaScriptEscape='true' /> "+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
				    type: "confirm",
				    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
				    success: function (result) {
				        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
				        	fnConfirmRejApprDeleteModify(operation);
				        }
				    }
				});
				return false;
			}
		}
	}
	if(operation == "Add" || operation == "Modify" || operation == "Delete" || operation == "Approve" || operation == "Reject"){
		for (var intidx1=0 ; intidx1 < intCount ; intidx1++){
			if(document.getElementById('htxtcountCalculations'+intidx1)){
				var calCont = document.getElementById('htxtcountCalculations'+intidx1).value
				array2= new Array();
				for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
					var idx = intidx1+""+calcIdx;
					if(document.getElementById('chkCalc'+idx).checked){
						calculationChecked = true;
						if(!fnDoValidateCalc(idx)){return false;};
						if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstMrlCalcStatus'+ idx, "lstMrlCalcRecordIndicator"+ idx, "htxtdatabasestatus_"+ idx, "txtmkr_"+ idx)){return false;};
						array2.push(document.getElementById("txtSequence" + idx).value);
						//break;					
					}
				}
				for(var i=0;i<array2.length;i++){
					for(var j=i+1;j<array2.length;j++){
						if(array2[i]==array2[j]){
							showAlert("<message:message code='balanceType' javaScriptEscape='true' />", "<message:message code='alertBalanceTypeIsAlreadySelectedPleaseselectCalidBalanceType' javaScriptEscape='true' />", 'error', '');
							return false;
						}
					}
				}			
			}
		}
		if(operation == "Modify"){
			if( document.getElementById('lstSourceType').value == 1 || 
				document.getElementById('lstSourceType').value == 2 || 
				document.getElementById('lstSourceType').value == 3 || 
				document.getElementById('lstSourceType').value == 4){
				var modflag = false;
				for (var intidx2=0 ; intidx2 < intCount ; intidx2++){
					if(document.getElementById('lstMrlBalType'+intidx2).value != -1){
						tabs.setActiveTab(2);
						tabs.setActiveTab(1);
						if(document.getElementById('htxtcountCalculations'+intidx2)){
							var calCont = document.getElementById('htxtcountCalculations'+intidx2).value;
							for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
								var idx = intidx2+""+calcIdx;
								if (document.getElementById('lstMrlCalcStatus'+idx).value == -1){
									modflag=true;
								}
							}
						}
					}
				}
				if(modflag){
					showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectAtleastOneRowOfCalculations' javaScriptEscape='true' />", 'error', '');
					tabs.setActiveTab(2);
					return false;
				}
			}
		}
		if(operation == "Add"){
			if( document.getElementById('lstSourceType').value == 1 || 
					document.getElementById('lstSourceType').value == 2 || 
					document.getElementById('lstSourceType').value == 3 || 
					document.getElementById('lstSourceType').value == 4){
				for (intidx3=0 ; intidx3 < intCount ; intidx3++){
					if(document.getElementById('htxtcountCalculations'+intidx3)){
						var calCont = document.getElementById('htxtcountCalculations'+intidx3).value
						var checkCount = 0;
						var intCountCalc = calCont;
						for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
							var idx = intidx3+""+calcIdx;
							if((document.getElementById('chkCalc'+idx).checked == true && intCountCalc <=0) 
									|| (intCountCalc >0  && document.getElementById('chkCalc'+idx).checked == false)){
									showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectAtleastOneCalculationForEachBalancetype' javaScriptEscape='true' />", 'error', '');
									tabs.setActiveTab(2);
									return false;
							}
							if(document.getElementById('chkCalc'+idx).checked){checkCount = checkCount + 1;break;}
						}
					}
			  	}
		  	}
		}
	}
	if(operation == "Add" || operation == "Modify" || operation == "Delete" || operation == "Approve" || operation == "Reject"){
		for (intidx=0 ; intidx < intCount ; intidx++){
			if(!fnDoValidateMappings(operation,intidx)){
				return false;
			}
		}
	}
	if(!isDeleteAll(operation)){
		showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertCannotDeleteAllTheCalculatonsForBalanceType' javaScriptEscape='true' />", 'error', '');
		return false;	
	}
	if(operation != "Add" && operation != "Modify"){
		if((document.getElementById('lstRecordIndicator').value != 0) && !balTypeChecked && !calculationChecked && !mappingChecked &&
			(checkRIForNValueLocal(intCount,0, 'lstRecordIndicator', 1) || 
			(checkRIForNValueLocal(intCount, 0, 'lstMrlCalcRecordIndicator', 2))
			||(checkRIForNValueLocal(intCount, 0, 'lstMrlMapRecordIndicator', 3)))){
			var content = '';
			if(operation == 'Reject'){
				content = "<message:message code='reject' javaScriptEscape='true' /> ";
			}else if(operation == 'Approve'){
				content = "<message:message code='approve' javaScriptEscape='true' /> ";
			}else if(operation == 'Delete'){
				content = "<message:message code='delete' javaScriptEscape='true' /> ";
			}
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='alertAllRheData' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejApprDeleteModify(operation);
			        }
			    }
			});
			return false;
		}
	}
	if(document.getElementById('lstRecordIndicator').value == 0 && operation == "Delete" && 
			(!balTypeChecked && !calculationChecked && !mappingChecked &&(checkRIForNValueLocal(intCount,0, 'lstRecordIndicator', 1) || 
			(checkRIForNValueLocal(intCount, 0, 'lstMrlCalcRecordIndicator', 2))
			||(checkRIForNValueLocal(intCount, 0, 'lstMrlMapRecordIndicator', 3))))){
		showAlert("<message:message code='delete' javaScriptEscape='true' />", "<message:message code='alertApprovedEecordsNotFoundForSelectedMRLLineDeleteOperationCannotProceed' javaScriptEscape='true' />", 'error', '');		
		return false;
	}
	if(document.getElementById('lstRecordIndicator').value == 0 && operation == "Delete" && !balTypeChecked && !calculationChecked && !mappingChecked){
			var content = '';
			if(operation == 'Delete'){
				content = "<message:message code='delete' javaScriptEscape='true' /> ";
			}		
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='alertAllRheData' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejApprDeleteModify(operation);
			        }
			    }
			});
			return false;
	} 
	if(document.getElementById('lstRecordIndicator').value == 3 && operation == "Modify"){
		showAlert("<message:message code='modify' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', '');
		return false;
	}

	
	return true;
}
function checkRIForNValueLocal(intCount, value, recordIndicator, tab){
	if(tab != 2){
		for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById(recordIndicator+intidx)){
			if(document.getElementById(recordIndicator+intidx).value != value && document.getElementById(recordIndicator+intidx).value != -1){return true;}
		}
			
		}
	}else{
		for (intidx=0 ; intidx < intCount ; intidx++){
			if(document.getElementById('htxtcountCalculations'+intidx)){
				var calCont = document.getElementById('htxtcountCalculations'+intidx).value
				for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
					var idx = intidx+""+calcIdx;
					if(document.getElementById(recordIndicator+idx).value != value && document.getElementById(recordIndicator+idx).value != -1){return true;}
				}
			}
		}
	}
	return false;
}
function isDeleteAll(strOprMode){
 	if(strOprMode == "Delete"){
	 	var checkCount = 0;
		var sourceType1 = document.getElementById('lstSourceType').value;
		var intCount = document.frmMrlLines.htxtBalanceTypes.value;
		if(sourceType1 == 1 || sourceType1 == 2 || sourceType1 == 3 || sourceType1 == 4){
			for (intidx=0 ; intidx < intCount ; intidx++){
				if(document.getElementById('htxtcountCalculations'+intidx)){
					var calCont = document.getElementById('htxtcountCalculations'+intidx).value
					var checkCount = 0;
					var intCountCalc = calCont;
					for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
						var idx = intidx+""+calcIdx;
						if((intCountCalc<=1) && document.getElementById('chkCalc'+idx).checked){
							return false;
						}
						if(document.getElementById('chkCalc'+idx).checked)
							checkCount = checkCount + 1;
						
						if(checkCount == intCountCalc){
							return false;
						}
					}
				}
			}
		}
 	}
	return true;
}
function fnDoValidate(intidx){
	tabs.setActiveTab(1);
	if(document.getElementById('lstMrlBalType'+ intidx).value == '-1'){
		showAlert("<message:message code='balanceType' javaScriptEscape='true' />", "<message:message code='alertBalanceType' javaScriptEscape='true' />", 'error', 'lstMrlBalType'+ intidx);		
		return false;
	}
	if(document.getElementById('lstYtdCalc'+ intidx).value == '-1'){
		showAlert("<message:message code='ytdCalc' javaScriptEscape='true' />", "<message:message code='alertYtdCalculation' javaScriptEscape='true' />", 'error', 'lstYtdCalc'+ intidx);		
		return false;
	}
	if(document.getElementById('lstSignChange'+ intidx).value == '-2'){
		showAlert("<message:message code='signChange' javaScriptEscape='true' />", "<message:message code='alertSignChange' javaScriptEscape='true' />", 'error', 'lstSignChange'+ intidx);		
		return false;
	}
	if(document.getElementById('lstIndicator'+ intidx).value == '-1'){
		showAlert("<message:message code='indicator' javaScriptEscape='true' />", "<message:message code='alertBetterWorseIndicator' javaScriptEscape='true' />", 'error', 'lstIndicator'+ intidx);		
		return false;
	}
	if(document.getElementById('lstConversion'+ intidx).value == '-1'){
		showAlert("<message:message code='conversion' javaScriptEscape='true' />", "<message:message code='alertConversion' javaScriptEscape='true' />", 'error', 'lstConversion'+ intidx);		
		return false;
	}
    if (document.getElementById('lstMrlBalanceStatus'+ intidx).value == -1){
    	document.getElementById('lstMrlBalanceStatus'+ intidx).value = 0;
    	$('#lstMrlBalanceStatus'+ intidx).trigger("liszt:updated");
    }	
	return true;
}
function fnDoValidateCalc(intidx){
	tabs.setActiveTab(2);
	if(!stringHasValue(document.getElementById('txtSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertCalculationSequence' javaScriptEscape='true' />", 'error', 'txtSequence'+ intidx);		
		return false;
	}
	if(document.getElementById('lstOperand'+ intidx).value == '-1'){
		showAlert("<message:message code='operand' javaScriptEscape='true' />", "<message:message code='alertOperand' javaScriptEscape='true' />", 'error', 'lstOperand'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMRLFrom'+ intidx).value)){
		showAlert("<message:message code='mrlLineStart' javaScriptEscape='true' />", "<message:message code='alertMRLLineStart' javaScriptEscape='true' />", 'error', 'txtMRLFrom'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMRLTo'+ intidx).value)){
		showAlert("<message:message code='mrlLineEnd' javaScriptEscape='true' />", "<message:message code='alertMRLLineEnd' javaScriptEscape='true' />", 'error', 'txtMRLTo'+ intidx);		
		return false;
	}
	if(document.getElementById('txtMRLTo'+ intidx).value < document.getElementById('txtMRLFrom'+ intidx).value){
		showAlert("<message:message code='mrlLineEnd' javaScriptEscape='true' />", "<message:message code='alertSourceMRLLineStartShouldBeLesserThanSourceMRLLineEnd' javaScriptEscape='true' />", 'error', 'txtMRLTo'+ intidx);		
		return false;
	}
	if(document.getElementById('lstCalcSrcBalanceType'+ intidx).value == '-1'){
		showAlert("<message:message code='sourceBalanceType' javaScriptEscape='true' />", "<message:message code='alertSourceBalanceType' javaScriptEscape='true' />", 'error', 'lstCalcSrcBalanceType'+ intidx);		
		return false;
	}
	var varSourceType=document.getElementById('lstSourceType').value;
	if(varSourceType != '-1' && (varSourceType == 2 || varSourceType == 3 || varSourceType == 4)){
		if(!stringHasValue(document.getElementById('txtConstant'+ intidx).value)){
			showAlert("<message:message code='constant' javaScriptEscape='true' />", "<message:message code='alertConstant' javaScriptEscape='true' />", 'error', 'txtConstant'+ intidx);		
			return false;
		}
		if(document.getElementById('lstPeriodYear'+ intidx).value == '-1'){
			showAlert("<message:message code='periodYear' javaScriptEscape='true' />", "<message:message code='alertPeriodYear' javaScriptEscape='true' />", 'error', 'lstPeriodYear'+ intidx);		
			return false;
		}
		if(document.getElementById('lstPeriodMonth'+ intidx).value == '-1'){
			showAlert("<message:message code='periodYear' javaScriptEscape='true' />", "<message:message code='alertPeriodMonth' javaScriptEscape='true' />", 'error', 'lstPeriodMonth'+ intidx);		
			return false;
		}
	}else{
		if(stringHasValue(document.getElementById('txtConstant'+ intidx).value)){
			showAlert("<message:message code='constant' javaScriptEscape='true' />", "<message:message code='alertDoNotConstant' javaScriptEscape='true' />", 'error', 'txtConstant'+ intidx);		
			return false;
		}
		if(document.getElementById('lstPeriodYear'+ intidx).value != '-1'){
			showAlert("<message:message code='periodYear' javaScriptEscape='true' />", "<message:message code='alertDoNotPeriodYear' javaScriptEscape='true' />", 'error', 'lstPeriodYear'+ intidx);		
			return false;
		}
		if(document.getElementById('lstPeriodMonth'+ intidx).value != '-1'){
			showAlert("<message:message code='periodYear' javaScriptEscape='true' />", "<message:message code='alertDoNotPeriodMonth' javaScriptEscape='true' />", 'error', 'lstPeriodMonth'+ intidx);		
			return false;
		}
	}
    if (document.getElementById('lstMrlCalcStatus'+ intidx).value == -1){
    	document.getElementById('lstMrlCalcStatus'+ intidx).value = 0;
    	$('#lstMrlCalcStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}
function fnDoValidateMappings(operation, intidx){
	if(document.getElementById("chkMapping"+intidx)){
		if(document.getElementById("chkMapping"+intidx).checked){
			if(operation == "Add"){
				if(document.getElementById('lstMrlMapStatus'+intidx)){
					tabs.setActiveTab(3);
					if(document.getElementById('lstMrlMapStatus'+intidx).value != 0){
						showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstMrlMapStatus'+intidx);			
						return;
					}
				}
			}
			if(operation == "Modify"){
				tabs.setActiveTab(3);
				if(dbStatus == 9 && document.getElementById('lstMrlMapStatus'+intidx).value == 9){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstMrlMapStatus'+intidx);
					return false;
				}
				if(document.getElementById('lstMrlMapRecordIndicator'+intidx).value == 3){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstMrlMapStatus'+intidx);
					return false;
				}
				if(document.getElementById('lstMrlMapStatus'+intidx).value == 9){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstMrlMapStatus'+intidx);
					return false;
				}
				if ((!(dbStatus == 0)) && (!(document.getElementById('lstMrlMapStatus'+intidx).value == 0))){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstMrlMapStatus'+intidx);
					return false;
				}
				if(document.getElementById('lstMrlMapRecordIndicator'+intidx).selectedItem && document.getElementById('lstMrlMapRecordIndicator'+intidx).value == 2 
						&& document.getElementById('lstMrlMapStatus'+intidx).selectedItem && (document.getElementById('lstMrlMapStatus'+intidx).value == 1 
								|| document.getElementById('lstMrlMapStatus'+intidx).value == 9 || document.getElementById('lstMrlMapStatus'+intidx).value == 2)){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstMrlMapStatus'+intidx);			
					return false;
				}
				if(document.getElementById('lstMrlMapRecordIndicator'+intidx).value == 2 && document.getElementById('lstMrlMapStatus'+intidx).value !=0){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstMrlMapStatus'+intidx);
					return false;
				}
				if(document.getElementById('lstMrlMapRecordIndicator'+intidx).selectedItem && document.getElementById('lstMrlMapRecordIndicator'+intidx).value == -1 
						&& document.getElementById('lstMrlMapStatus'+intidx).value != 0){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstMrlMapStatus'+intidx);
					return false;
				}
			}
			if(operation == "Delete"){
				tabs.setActiveTab(3);
				if (dbStatus == 9){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstMrlMapStatus'+intidx);
					return false;
				}
			}
			if(document.getElementById('lstMrlMapStatus'+intidx).value == -1){
				document.getElementById('lstMrlMapStatus'+intidx).value = 0;
				$('#lstMrlMapStatus'+ intidx).trigger("liszt:updated");
			}		
		}
	}
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstMrlStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstMrlStatus');
			return;
		}
		fnSubmitForm("addMrlLines.html","frmMrlLines");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyMrlLines.html","frmMrlLines");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstMrlStatus');			
			return false;
		}
		fnSubmitForm("deleteMrlLines.html","frmMrlLines");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		var balTypes = document.frmMrlLines.htxtBalanceTypes.value;
		for (count1 = 0 ; count1 < balTypes ; count1++){
			if(document.getElementById("chk"+count1).checked){
				balTypeChecked = true;
			}
			if(document.getElementById("chkMapping"+count1).checked){
				mappingChecked = true;
			}		
			if(document.getElementById('htxtcountCalculations'+count1)){
				var calCont = document.getElementById('htxtcountCalculations'+count1).value
				for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
					if(document.getElementById('chkCalc'+count1+calcIdx).checked){
						calculationChecked = true;
					}
				}
			}
		}
		if((!balTypeChecked && !calculationChecked && !mappingChecked) && document.getElementById('lstRecordIndicator').value == 0){
			showAlert("<message:message code='reject' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeRejected' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if ((!(document.getElementById('htxtMrlLineDbStaus').value == 0)) && (!(document.getElementById('lstMrlStatus').value == 0))){
			showAlert("<message:message code='reject' javaScriptEscape='true' />", "<message:message code='alertRejectallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstMrlStatus');			
			return false;
		}
		
		fnSubmitForm("rejectMrlLines.html","frmMrlLines");
	}
}
function fnConfirmRejApprDeleteModify(operation){
	if(operation == 'Reject')
		fnSubmitForm("rejectMrlLines.html","frmMrlLines");
	else if(operation == 'Approve')
		fnSubmitForm("approveMrlLines.html","frmMrlLines");
	else if(operation == 'Delete')
		fnSubmitForm("deleteMrlLines.html","frmMrlLines");
	else
		fnSubmitForm("modifyMrlLines.html","frmMrlLines");
}
function fnApprove(){
	if(fnValidate('Approve')){
		var balTypes = document.frmMrlLines.htxtBalanceTypes.value;
		for (count1 = 0 ; count1 < balTypes ; count1++){
			if(document.getElementById("chk"+count1).checked){
				balTypeChecked = true;
			}
			if(document.getElementById("chkMapping"+count1).checked){
				mappingChecked = true;
			}		
			if(document.getElementById('htxtcountCalculations'+count1)){
				var calCont = document.getElementById('htxtcountCalculations'+count1).value
				for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
					if(document.getElementById('chkCalc'+count1+calcIdx).checked){
						calculationChecked = true;
					}
				}
			}
		}
		if((!balTypeChecked && !calculationChecked && !mappingChecked) && document.getElementById('lstRecordIndicator').value == 0){
			showAlert("<message:message code='approve' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeApproved' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if((!balTypeChecked && !calculationChecked && !mappingChecked) && recordMaker == currentMaker){
			showAlert("<message:message code='approve' javaScriptEscape='true' />", "<message:message code='alertMakercannotapprove' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstMrlStatus').value == 1 || document.getElementById('lstMrlStatus').value == 9 || document.getElementById('lstMrlStatus').value == 2)){
			showAlert("<message:message code='approve' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstMrlStatus');
			return false;
		}
		fnSubmitForm("approveMrlLines.html","frmMrlLines");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
	var varSourceType=document.getElementById('lstSourceType').value;
	if(varSourceType == 1 || varSourceType == 2 || varSourceType == 3 || varSourceType == 4){	
		tabs.setActiveTab(2);
	}
	tabs.setActiveTab(3);
	tabs.setActiveTab(1);
}
function fnCalcChangedRecord(intRecordno,index) {
	document.getElementById(intRecordno).checked = true;
	 $('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);
	 var t = setTimeout(function () { $('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);},147);
}
function positionCheck(pos){
	if((pos == 0) || (pos == 1) || (pos == 2) || (pos == 3) || (pos == 4) || (pos == 5) || (pos == 6) || (pos == 7) || (pos == 8) || (pos == 9)){
		return false;
	}
	return true;	
}
function createControls(intVal, profileAdd){
    for(intIndex = 0; intIndex < intVal; intIndex++){
       
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}

function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmMrlLines.htxtBalanceTypes.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControls(intidx-1,false,true);
	document.frmMrlLines.htxtBalanceTypes.value = intidx ;
	elename = "htxtrecordflag" + (intidx-1);
	document.getElementById(elename).value = '0';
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
	 		table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
}
function fnExtraRecAdder2(Obj,count){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.getElementById("htxtcountCalculations"+count).value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		var id=count+""+intidx;
		if(!fnDoValidateCalc(id)){return false;};
	}
        intidx = intidx + 1;
        addControls2(intidx-1,false,true, count);
        document.getElementById("htxtcountCalculations"+count).value = intidx ;
		elename = "htxtrecordflag_" +count+ (intidx-1);
		document.getElementById(elename).value = '0';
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
			$('#tabCalculations'+count+' > tbody > tr > td > .chosen-container-single .chosen-single div b').css('display','none');
			$('#tabCalculations'+count+'').dataTable().fnAdjustColumnSizing(false);
		    var t = setTimeout(function () { $('#tabCalculations'+count+'').dataTable().fnAdjustColumnSizing(false);}, 147);
			       if('#tabCalculations'+count+'_info'){
			        	$('#tabCalculations'+count+'_info').remove();
			       }
		           if('#tabCalculations'+count+'_paginate'){
		       		  $('#tabCalculations'+count+'_paginate').remove();
		           }
		           if('#tabCalculations'+count+'_length'){
		        	 $('#tabCalculations'+count+'_length').remove();
		           }
		           if('#tabCalculations'+count+'_filter'){
		        	 $('#tabCalculations'+count+'_filter').remove();
		           }
		    
}
function fnCheckAllCalca(ctrlName,chkAllName,index){
	  if(ctrlName=='chk'){
	  	  var count=document.getElementById('htxtBalanceTypes').value;
		  for(var intLoop = 0; intLoop < count; intLoop++){
		   if (document.getElementById('chk'+intLoop).disabled == false)
		    document.getElementById('chk'+intLoop).checked = document.getElementById(chkAllName).checked;
		  }
	  }else{
	  	  var count=document.getElementById('htxtcountCalculations'+index).value;
		  for(var intLoop = 0; intLoop < count; intLoop++){
		   if (document.getElementById('chkCalc'+index+intLoop).disabled == false)
		    document.getElementById('chkCalc'+index+intLoop).checked = document.getElementById(chkAllName+index).checked;
		  }
	  }	
}
function fnCheckAll(chkAllName){
	 var count=document.getElementById('htxtBalanceTypes').value;	
	 for(var intLoop = 0; intLoop < count; intLoop++){
		if (document.getElementById('chk'+intLoop).disabled == false)
	    	document.getElementById('chk'+intLoop).checked = document.getElementById(chkAllName).checked;
	} 	
}  
function changeAddImage(index){
	/* var Obj =  document.getElementById('imgAddCtrl'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function enableFormItems(booleanValue){
	var limit = document.frmMrlLines.elements.length;
	for (i=0;i<limit;i++) {
		document.frmMrlLines.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmMrlLines.htxtBalanceTypes.value;
	for (intidx=0 ; intidx < intCount ; intidx++){			
		changeAddImage(intidx);
	}

}
function fnCountryMrlLinesLocal(txtMrlLines, txtDescription, title){
	var query = "SELECT COUNTRY, LE_BOOK, LEB_DESCRIPTION FROM LE_BOOK WHERE LEB_STATUS = 0";
	var leBook = document.getElementById(txtMrlLines).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	query = query + " ORDER BY COUNTRY, LE_BOOK";
	fnQueryString('',txtMrlLines, txtDescription, "<message:message code='country'/>", "<message:message code='description'/>", "<message:message code='leBook'/>", title, query, 3);
}
function fnClearMrlBs(){
	if(!stringHasValue(document.getElementById('txtMrlControlLineBs').value)){
		document.getElementById('txtMrlControlLineBsDesc').value = "";	
	}
}
function fnClearMrlPl(){
	if(!stringHasValue(document.getElementById('txtMrlControlLinePl').value)){
		document.getElementById('txtMrlControlLinePlDesc').value = "";	
	}
}
var tabs;
var	buildScheduleDetailsDataT;
$(document).ready(function() {
	 tabs = new Ext.TabPanel({
	        renderTo: 'tabs1',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'divMrlAttributes', title: "<message:message code='mrlAttributes' javaScriptEscape='true'/> ",id:'tab1'},
	            {contentEl:'divBalanceTypes', title: "<message:message code='balanceTypes' javaScriptEscape='true'/>" ,id:'tab2'},
	            {contentEl:'divCalculations', title: "<message:message code='calculations' javaScriptEscape='true'/>" ,id:'tab3'},
	            {contentEl:'divMrlMapping', title: "<message:message code='mrlMapping' javaScriptEscape='true' />" ,id:'tab4'}
	        ]
	       });
	       
			tabs.getItem('tab4').on('activate', function(){
				fnClickMappings();
			});
	    
		document.getElementById('tabs1').style.display='block';

		var cenH=$('#center').parent().height();
		var tabH=0;
		var mvH=0;
		if($('#tableID').length > 0){
			if($('#tableID').height() <= 0){
				tabH = 229;
			}else{
				tabH=$('#tableID').height();
			}
			tabH = tabH + 60; 
		}
		if($('#divMakerVerifierInner').length>0){
			mvH=$('#divMakerVerifierInner').height();
		}
		<% if("Clear".equalsIgnoreCase(actionType)){%>
			var dataH=cenH-tabH-mvH-20;
			$('#divMrlAttributes').css('height',(dataH+10) + "px");
	    	$('#divBalanceTypes').css('height',dataH + "px");
	    	$('#divCalculations').css('height',(dataH+10) + "px");
	    	$('#divMrlMapping').css('height',(dataH+10) + "px");
		<%}else{%>
			var dataH=cenH-tabH-mvH-10;
			$('#divMrlAttributes').css('height',(dataH+3) + "px");
	    	$('#divBalanceTypes').css('height',(dataH-7) + "px");
	    	$('#divCalculations').css('height',(dataH+3) + "px");
	    	$('#divMrlMapping').css('height',(dataH+3) + "px");
		<%}%>
	    	

    	tabs.getItem('tab2').on('activate', function(){
		 	if(document.getElementById('gridtableID_wrapper')){
			 	if(document.getElementById('gridtableID_wrapper').length=="0"){
					activeGrid(2);
			 	}
		 	}else{
				activeGrid(2);
			}
		 	buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
		});


      	tabs.getItem('tab3').on('activate', function(){
        	if(fnClickCalculations()){
        		var numItems=document.getElementById("htxtBalanceTypes").value;
        		$('#divCalculations > #tableMain > .display > tbody > tr > td > .chosen-container-single .chosen-single div b').css('display','none');
    			for(var i=0;i<numItems;i++){
    				activeCalgrid(i);
    			}
            }
    	});

    	$(window).resize( function () {
			if(buildScheduleDetailsDataT){
				if(buildScheduleDetailsDataT.length>0){
					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
				}
			}
    		var numItems=document.getElementById("htxtBalanceTypes").value;
			for(var index=0;index<numItems;index++){
				activeCalgrid(i);
			}
        });
        tabs.getItem('tab4').on('activate', function(){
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
        if($('#txtActionTmp').val() != 'Clear' && $('#txtActionTmp').val() !='QueryResults' && $('#txtSeverity').val() !='F'){
        	tabs.getItem('tab1').disable();
        	tabs.getItem('tab2').disable();
        	tabs.getItem('tab3').disable();
        	tabs.getItem('tab4').disable();
        } 
        
});


function activeGrid(gridID){

	var cenH=$('#center').parent().height();

	if(gridID=="2"){
		gridID="gridtableID";
		var cenH=$('#center').parent().height();
		var tabGH=$('#divBalanceTypes').height();
		var mvH=0;
		var pagH=0;
		
		if($('#divMakerVerifier').length>0){
			pagH=$('#divMakerVerifier').height();
		}
		var dataH=tabGH - 50;
		var maxH=(dataH/cenH)*100;
		var maxDataH=(maxH/100)*cenH;
		buildScheduleDetailsDataT= $('#'+gridID+'').dataTable( {
			"scrollY":""+dataH+"px",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": "99%",
			"sScrollXInner": "125%",
			"bAutoWidth": false,
	        "columns": [
	              { width: "3%" },
	              { width: "20%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "12%" },
	              { width: "8%" },
	              { width: "8%" },
	              { width: "10%" }
	              ]
		});
		  if($('.dataTables_scrollBody').length>0){
		    	$('.dataTables_scrollBody').css('min-height',"auto");
		    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
		  }
		buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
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


function fnClickMappings(){
	var count = document.getElementById("htxtBalanceTypes").value;
	if (count>0){
		for(var i=0;i<count;i++){
			if(document.getElementById("lstMrlBalType"+i).value =='-1'){
				showAlert("<message:message code='balanceType' javaScriptEscape='true' />", "<message:message code='alertBalanceType' javaScriptEscape='true' />", 'error', 'lstMrlBalType'+i);
				tabs.setActiveTab(1);
				return;				
			}
		}
	}
	if(!checkBalanceTypesFMappings()){
		return;
	}
}
function fnClickCalculations(){
	if (!isValidSourceType()){
		showAlert("<message:message code='sourceType' javaScriptEscape='true' />", "<message:message code='alertValidSourceType' javaScriptEscape='true' />", 'error', 'lstSourceType');
		tabs.setActiveTab(0);
		return false;
	}
	var count = document.getElementById("htxtBalanceTypes").value;
	if (count>0){
		for(var i=0;i<count;i++){
			if(document.getElementById("lstMrlBalType"+i).value =='-1'){
				showAlert("<message:message code='balanceType' javaScriptEscape='true' />", "<message:message code='alertBalanceType' javaScriptEscape='true' />", 'error', 'lstMrlBalType'+i);
				tabs.setActiveTab(1);
				return false;
			}
		}
	}
	if(!checkBalanceTypes()){
		tabs.setActiveTab(1);
		return false;
	}
	return true;
}
function isValidSourceType(){
	var varSourceType=document.getElementById("lstSourceType").value;
	if(varSourceType != "-1" && ( varSourceType==1 ||varSourceType==4)){
		return true;
	}
	return false;
}
function checkBalanceTypes(){
	var count=document.getElementById("htxtBalanceTypes").value;
	var flag=true;
	for(var i=0;i<count;i++){
		if(document.getElementById("lstMrlBalType"+i)){
			flag=false;
		   	var BalTypeObj = document.getElementById('lstMrlBalType'+i);
		   	var balTypeDesc = BalTypeObj.options[BalTypeObj.selectedIndex].innerHTML;
			if(document.getElementById("lstCalcBalanceType"+i)==null){
				createTable(i,true);
			   	document.getElementById("lstCalcBalanceType"+i).innerHTML=balTypeDesc;
			   	document.getElementById("htxtdatabasebaltype"+i).value = BalTypeObj.value;
			}else{
			   	document.getElementById("lstCalcBalanceType"+i).innerHTML=balTypeDesc;
			   	document.getElementById("htxtdatabasebaltype"+i).value = BalTypeObj.value;
			}
		}
	}
	if(flag){
		showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertSelectAtleastOneBalanceType' javaScriptEscape='true' />", '', '');
		return false;
	}
	return true;
}
function fnClearAttribute(attrLevel){
	if(attrLevel == 1){
		if(!stringHasValue(document.getElementById('txtMrlAttribute01').value)){
			document.getElementById('txtMrlAttribute01Desc').value = "";	
		}
	}else if(attrLevel == 2){
		if(!stringHasValue(document.getElementById('txtMrlAttribute02').value)){
			document.getElementById('txtMrlAttribute02Desc').value = "";	
		}
	}else if(attrLevel == 3){
		if(!stringHasValue(document.getElementById('txtMrlAttribute03').value)){
			document.getElementById('txtMrlAttribute03Desc').value = "";	
		}
	}else if(attrLevel == 4){
		if(!stringHasValue(document.getElementById('txtMrlAttribute04').value)){
			document.getElementById('txtMrlAttribute04Desc').value = "";	
		}
	}else if(attrLevel == 5){
		if(!stringHasValue(document.getElementById('txtMrlAttribute05').value)){
			document.getElementById('txtMrlAttribute05Desc').value = "";	
		}
	}else if(attrLevel == 6){
		if(!stringHasValue(document.getElementById('txtMrlAttribute06').value)){
			document.getElementById('txtMrlAttribute06Desc').value = "";	
		}
	}else if(attrLevel == 7){
		if(!stringHasValue(document.getElementById('txtMrlAttribute07').value)){
			document.getElementById('txtMrlAttribute07Desc').value = "";	
		}
	}else if(attrLevel == 8){
		if(!stringHasValue(document.getElementById('txtMrlAttribute08').value)){
			document.getElementById('txtMrlAttribute08Desc').value = "";	
		}
	}else if(attrLevel == 9){
		if(!stringHasValue(document.getElementById('txtMrlAttribute09').value)){
			document.getElementById('txtMrlAttribute09Desc').value = "";	
		}
	}else if(attrLevel == 10){
		if(!stringHasValue(document.getElementById('txtMrlAttribute10').value)){
			document.getElementById('txtMrlAttribute10Desc').value = "";	
		}
	} 
}
function isHavingDuplicateBalanceTypes(intIndex){
	var array=new Array();
	var intCount = document.frmMrlLines.htxtBalanceTypes.value;
	for(var i=0;i<intCount;i++){
		if(document.getElementById('lstMrlBalType'+i).value!="-1"){
			array.push(document.getElementById('lstMrlBalType'+i).value);
		}	
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='calculations' javaScriptEscape='true' />", "Duplicate balance type found.Please select valid Balance type.", '', 'lstMrlBalType'+intIndex);
				return true;
			}
		}
	}
	return false;
}
function fnCopyCalculations(index){
	var totRows=document.getElementById("htxtcountCalculations"+index).value;
	var count=document.getElementById("htxtBalanceTypes").value;
	var seq=0;
	for(var l=0;l<totRows;l++){
		if(!validData(index+""+l))continue;
		seq=seq+1;
	}
	seq=seq+1;
	var isSelected=false;
	var multipleSelected=new Array();	
	for(var i=0;i<count;i++){
		if(document.getElementById("htxtcountCalculations"+i)==null || i==index)continue;
		var countCalc=document.getElementById("htxtcountCalculations"+i).value;
		if(multipleSelected.length==2)break;
		for(var j=0;j<countCalc;j++){
			if(document.getElementById("chkCalc"+i+j).checked){
				multipleSelected.push(i+j);
				break;
			}		
		}
	}
	if(multipleSelected.length>=2){
		showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectOnlyOneBalanceTypeCalculationstoCopy' javaScriptEscape='true' />", 'error', '');
		return;
	}
	for(var i=0;i<count;i++){
			if(document.getElementById("htxtcountCalculations"+i)==null || i==index)continue;
			var countCalc=document.getElementById("htxtcountCalculations"+i).value;
			for(var j=0;j<countCalc;j++){
				if(!document.getElementById("chkCalc"+i+j).checked)continue;
				if(!validData(i+""+j)){
					showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertValidDataNotFoundPleaseCheckOneOfTheSelectedrow' javaScriptEscape='true' />", 'error', '');
					return;
				}
				isSelected=true;
				var k=0;
				var flag=false;
				for(k=0;k<totRows;k++){
					if(!validData(index+""+k)){//check on the target table rows,if no valid data, dont create new row
						flag=true;
						break;
					}
				}
				if(!flag){
					//alert('no empty row,creating new. dest:'+index+""+totRows);
					addControls2(totRows,false,true,index);
					document.getElementById("htxtcountCalculations"+index).value=parseInt(totRows)+1;
					insertValues(i+""+j,index+""+totRows,seq,index);
					changeAddImage2((parseInt(totRows)-1),index);
					totRows =parseInt(totRows)+1;
					
				}else{
					//alert('found empty row. dest:'+index+""+k);
					insertValues(i+""+j,index+""+k,seq,index);
				}
				seq=seq+1;
			}
	}
	if(!isSelected){
		if(count==1){
			showAlert("<message:message code='copy' javaScriptEscape='true' />", "<message:message code='alertNoOtherBalanceTypesCalculationsFoundToCopy' javaScriptEscape='true' />", 'error', '');
			return;
		}else{
			showAlert("<message:message code='copy' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectAtleastOneRowOfTheOtherBalanceTypeAndThenClickCopy' javaScriptEscape='true' />", 'error', '');
			return;
		}
		return;
	}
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
function insertValues(srcrow,destrow,seq,destBaltype){
	document.getElementById("txtSequence" + destrow).value =seq;
	document.getElementById("lstOperand" + destrow).value =document.getElementById("lstOperand" + srcrow).value;
	document.getElementById("txtMRLFrom" + destrow).value =document.getElementById("txtMRLFrom" + srcrow).value; 
	document.getElementById("txtMRLTo" + destrow).value =document.getElementById("txtMRLTo" + srcrow).value;
	document.getElementById("lstCalcSrcBalanceType" + destrow).value =document.getElementById("lstCalcSrcBalanceType" + srcrow).value;
	document.getElementById("txtConstant" + destrow).value =document.getElementById("txtConstant" + srcrow).value;
	document.getElementById("lstPeriodYear" + destrow).value =document.getElementById("lstPeriodYear" + srcrow).value;
	document.getElementById("lstPeriodMonth" + destrow).value=document.getElementById("lstPeriodMonth" + srcrow).value;
	document.getElementById("lstPeriodMonth" + destrow).value=document.getElementById("lstPeriodMonth" + srcrow).value;
	document.getElementById("lstMrlCalcStatus" + destrow).value = 0;
}
function validData(intidx){
	if (document.getElementById('lstOperand'+intidx).value == "-1"){
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMRLFrom'+intidx).value)){
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMRLTo'+intidx).value)){
		return false;
	}
	var varSourceType=document.getElementById('lstSourceType').value;
	if(varSourceType != "-1" &&
		( varSourceType==2||varSourceType==3 ||varSourceType==4)){
		if(!stringHasValue(document.getElementById('txtConstant'+intidx).value)){
			return false;
		}
		if (document.getElementById('lstPeriodYear'+intidx).value == "-1"){
			return false;
		}
		if (document.getElementById('lstPeriodMonth'+intidx).value == "-1"){
			return false;
		}
	}else{
		if(stringHasValue(document.getElementById('txtConstant'+ intidx).value)){
			return false;
		}
		if (document.getElementById('lstPeriodYear'+intidx).value != "-1"){
			return false;
		}
		if (document.getElementById('lstPeriodMonth'+intidx).value != "-1"){
			return false;
		}
	}
	return true;
}
function addControls(intIndex,enableA,enableAdd){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableID");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    var td9 = document.createElement('td');
    var td10 = document.createElement('td');
    var td11 = document.createElement('td');
    
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='left';
    td7.align='left';
    td8.align='left';
    td9.align='center';
    td10.align='center';
    td11.align='center';
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";
    strInnerHtml = " <select class='chosen-select'  style='width:100%' name='lstMrlBalType"+ intIndex + "' id='lstMrlBalType"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" onBlur=\"isHavingDuplicateBalanceTypes('"+ intIndex +"');\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : balTypeAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td2.innerHTML= strInnerHtml;

	strInnerHtml = " <select   class='chosen-select'  style='width:100%' name='lstYtdCalc"+ intIndex + "' id='lstYtdCalc"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : ytdCalAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td3.innerHTML= strInnerHtml;
	
    strInnerHtml = " <select   class='chosen-select'  style='width:100%' name='lstSignChange"+ intIndex + "' id='lstSignChange"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-2'><message:message code='select' javaScriptEscape='true'/></option>";
   	strInnerHtml = strInnerHtml + "<option value='1'> 1 </option>";
   	strInnerHtml = strInnerHtml + "<option value='-1'> -1 </option>";
    strInnerHtml = strInnerHtml + " </select>";
	td4.innerHTML= strInnerHtml;

    strInnerHtml = " <select   class='chosen-select'  style='width:100%' name='lstIndicator"+ intIndex + "' id='lstIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
   	strInnerHtml = strInnerHtml + "<option value='B'> <message:message code='better' javaScriptEscape='true'/> </option>";
   	strInnerHtml = strInnerHtml + "<option value='W'> <message:message code='worse' javaScriptEscape='true'/> </option>";
    strInnerHtml = strInnerHtml + " </select>";
	td5.innerHTML= strInnerHtml;

    strInnerHtml = " <select   class='chosen-select'  style='width:100%' name='lstConversion"+ intIndex + "' id='lstConversion"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
   	strInnerHtml = strInnerHtml + "<option value='Y'> <message:message code='yes' javaScriptEscape='true'/> </option>";
   	strInnerHtml = strInnerHtml + "<option value='N'> <message:message code='no' javaScriptEscape='true'/> </option>";
    strInnerHtml = strInnerHtml + " </select>";
	td6.innerHTML= strInnerHtml;
		
    strInnerHtml = " <select   class='chosen-select' style='width:100%' name='lstMrlBalanceStatus"+ intIndex + "'  id='lstMrlBalanceStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";    
    td7.innerHTML= strInnerHtml;
    
    strInnerHtml = " <select   class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (int intidx = 0; intidx < recordIAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
	td8.innerHTML= strInnerHtml;
	    //Maker
    td9.innerHTML= "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td10.innerHTML= "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td11.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td11.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
    }
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	e1.appendChild(td9);
	e1.appendChild(td10);
	e1.appendChild(td11);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#'+intIndex+'').length > 0){
			$('#gridtableID > tbody > tr#'+intIndex+'').html(td1);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td2);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td3);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td4);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td5);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td6);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td7);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td8);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td9);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td10);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td11);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}

function activeCalgrid(index){
	var cenH=$('#center').parent().height();
	var tabGH=$('#divBalanceTypes').height();
	var mvH=0;
	var pagH=0;
	if($('#divMakerVerifier').length>0){
		pagH=$('#divMakerVerifier').height();
	}
	var dataH=tabGH - (pagH+37);
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;

	if(document.getElementById('tabCalculations'+index+'_wrapper')){
 		 $('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);
		 var t = setTimeout(function () { $('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);},147);
	}else{
		table = $('#tabCalculations'+index+'').dataTable( {
			"scrollY":"auto",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": "99%",
			"sScrollXInner": "147%",
			"bAutoWidth": false,
	        "columns": [
	              { width: "3%" },
	              { width: "8%" },
	              { width: "8%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "20%" },
	              { width: "12%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "20%" },
	              { width: "8%" },
	              { width: "8%" },
	              { width: "10%" }
	              ]
		});
		    if($('.dataTables_scrollBody').length>0){
			    $('.dataTables_scrollBody').css('height',"auto");
			    $('.dataTables_scrollBody').css('min-height',"150px");
		    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
		    }
	/* 		 $('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { $('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);}, 100);
	 */}	    
	
   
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
function createTable(index,addRow){
    var tableObj = document.getElementById("tableMain");
 	var strHtml='<table width="50%" id="tableBalType'+index+'">'+	
		  '<tr>'+
		  	'<td colspan="15">&nbsp;</td>'+
		  '</tr>'+	
		  '<tr height="30px" class="txt">'+
	        '<td class="txt" nowrap="nowrap">Balance Type <font color="#FF0000">*</font></td>'+
	        '<td  width="3" width="30px">:</td>'+
	        '<td width="937"  colspan="13">'+
        	'<label type=text style="text-align:center;width: 80px;color:#000; font-weight: bold; padding-left:10px; padding-right:10px;" name="lstCalcBalanceType'+index+'" id="lstCalcBalanceType'+index+'"></label>'+
          '&nbsp;<label onClick="fnCopyCalculations('+index+');" class="msgButton"><message:message code="copy" javaScriptEscape="true"/></label>'+
	          '<input type="hidden" name="htxtcountCalculations'+index+'" id="htxtcountCalculations'+index+'" value="0">'+
	          '<input type="hidden" name="htxtdatabasebaltype'+index+'" id="htxtdatabasebaltype'+index+'" value="-1">'+
	        '</td>'+
	      '</tr>'+
	      '</table>'+
  	      '<table id="tabCalculations'+index+'" class="display">'+
		      '<thead>'+
		      '<tr>'+
				'<th class="ui-state-default" nowrap="nowrap" >'+
					'<input class=checkbox type="checkbox" name="chkCalcAll'+index+'" id="chkCalcAll'+index+'" onClick="javascript:fnCheckAllCalca(\'chkCalc\',\'chkCalcAll\','+index+')" />'+
				'</th>'+      
			        '<th style="width:8%" class="ui-state-default" nowrap="nowrap"><message:message code="sequence" javaScriptEscape="true" /> <font color="#FF0000">*</font></th>'+
			        '<th style="width:8%" class="ui-state-default" nowrap="nowrap"><message:message code="operand" javaScriptEscape="true" /></th>'+
			        '<th style="width:10%" class="ui-state-default" nowrap="nowrap"><message:message code="mrlLineStart" javaScriptEscape="true" /></th>'+
			        '<th style="width:10%" class="ui-state-default" nowrap="nowrap"><message:message code="mrlLineEnd" javaScriptEscape="true" /></th>'+
			        '<th style="width:20%" class="ui-state-default" nowrap="nowrap"><message:message code="sourceBalanceType" javaScriptEscape="true" /></th>'+
			        '<th style="width:12%" class="ui-state-default" nowrap="nowrap"><message:message code="constant" javaScriptEscape="true" /></th>'+
			        '<th style="width:10%" class="ui-state-default" nowrap="nowrap"><message:message code="periodYear" javaScriptEscape="true" /></th>'+
					'<th style="width:10%" class="ui-state-default" nowrap="nowrap"><message:message code="periodMonth" javaScriptEscape="true" /></th>'+
					'<th style="width:10%" class="ui-state-default" nowrap="nowrap"><message:message code="status" javaScriptEscape="true" /></th>'+
					'<th style="width:20%" class="ui-state-default" nowrap="nowrap" style="white-space: nowrap;"><message:message code="recordIndicator" javaScriptEscape="true" /></th>'+	
					'<th style="width:8%" class="ui-state-default" nowrap="nowrap"><message:message code="maker" javaScriptEscape="true" /></th>'+
					'<th style="width:8%" class="ui-state-default" nowrap="nowrap"><message:message code="verifier" javaScriptEscape="true" /></th>'+
					'<th style="width:10%" class="ui-state-default" nowrap="nowrap"><message:message code="review" javaScriptEscape="true" /></th>'+	
				'</tr>'+
				 '</thead>'+
				  '<tbody>'+
				  '</tbody>'+
			'</table>'+			  
			  '<div width="100%" id="divMakerVerifier">'+
			  '<div id="addRowGrid">'+
					'<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder2(this,'+index+');" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>'+
				'</div><br/>';
		if(tableObj.innerHTML==""){
			tableObj.innerHTML=strHtml;
		}else{
			$("#tableMain").append(strHtml);
		}	
	
	if(addRow){
		var count=document.getElementById("htxtcountCalculations"+index).value;
		addControls2(parseInt(count),false,true,index);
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
		document.getElementById("htxtcountCalculations"+index).value=parseInt(count)+1;
	}
}
function checkDuplicateBalType(obj,index){
	if(obj.value=='-1'){
		return;
	}
	var count =document.getElementById("htxtBalanceTypes").value;
	for(var i=0;i<count;i++){
		if(document.getElementById("lstCalcBalanceType"+i)==null || i==index)continue;
		if(obj.value==document.getElementById("lstCalcBalanceType"+i).value){
			showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertDuplicateBalanceTypeFoundPleaseChangeTheBalanceType' javaScriptEscape='true' />", 'error', '');
			obj.value='-1';
			obj.focus();
			return;		
		}
	}
}
function changeAddImage2(index,count){
	/* var Obj =  document.getElementById('imgAddCtrl2'+count+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function addControls2(intIndex,aEnable,enableAddRow,count){
    var strInnerHtml = "";
    var tableObj = document.getElementById("tabCalculations"+count);
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    var td9 = document.createElement('td');
    var td10 = document.createElement('td');
    var td11 = document.createElement('td');
    var td12 = document.createElement('td');
    var td13 = document.createElement('td');
    var td14 = document.createElement('td');
  	var td15 = document.createElement('td');
    td1.align='center';
    td2.align='center';
    td3.align='center';
    td4.align='left';
    td5.align='left';
    td6.align='center';
    td7.align='left';
    td8.align='center';
    td9.align='center';
    td10.align='center';
    td11.align='center';
    td12.align='center';
    td13.align='center';
    td14.align='center';
    td15.align='center'; 
 /*    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2'; */
    
    //checkbox.
    intIndex=count+""+intIndex;
    strInnerHtml ='<input class=checkbox type="checkbox" name="chkCalc'+intIndex+'" id="chkCalc'+intIndex+'" />';
   	var value="";
   	if(document.getElementById('lstCalcBalanceType'+count) && document.getElementById('lstCalcBalanceType'+count).innerHTML != ""){
		value=document.getElementById('lstCalcBalanceType'+count).innerHTML;
	}
	strInnerHtml = strInnerHtml +'<input type="hidden" name="lstCalBalanceType'+intIndex+'" id="lstCalBalanceType'+intIndex+'" value="'+value+'"/>';
    td1.innerHTML=strInnerHtml;
    td2.innerHTML='<input class=" x-form-text x-form-field" type="text" name="txtSequence'+intIndex+'" id="txtSequence'+intIndex+'" style="text-align:right;width:89%" size="5" maxlength="3" value="" onKeyPress="return blockNonNumbers(this, event, false, false);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');insertBalType('+count+');" onBlur="fnOnlyInt(event,this);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');isHavingDuplicateCalculations(\''+intIndex+'\','+count+');">';
    
    strInnerHtml = '<select  class="chosen-select" style="width:100%" name="lstOperand'+intIndex+'" id="lstOperand'+intIndex+'" size="1" onChange="insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
	strInnerHtml = strInnerHtml +'<option value="+">+</option>';
	strInnerHtml = strInnerHtml +'<option value="-" >-</option>';
	strInnerHtml = strInnerHtml +'<option value="*">*</option>';
	strInnerHtml = strInnerHtml +'<option value="/">/</option>';
	strInnerHtml = strInnerHtml +'</select>';
    td3.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:66%" name="txtMRLFrom'+intIndex+'" id="txtMRLFrom'+intIndex+'" size="13" maxlength="7" value="" onKeyPress="return fnEnterAlphaNumber(event, this);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');insertBalType('+count+');" onBlur="fnEnterAlphaNumber(event, this);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'&nbsp;<img src="resources/themes/images/nav_screen_23.png" class="magimg" width="17" height="16" style="cursor:hand" name="1" onClick="fnShowPopup3(\'txtMRLFrom'+intIndex+'\',this);">';        	
    td4.innerHTML=strInnerHtml;
    strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:66%" name="txtMRLTo'+intIndex+'" id="txtMRLTo'+intIndex+'" size="13" maxlength="7" value="" onKeyPress="return fnEnterAlphaNumber(event, this);insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');" onBlur="fnEnterAlphaNumber(event, this);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'&nbsp;<img src="resources/themes/images/nav_screen_23.png" class="magimg" width="17" height="16" style="cursor:hand" name="1" onClick="fnShowPopup3(\'txtMRLTo'+intIndex+'\',this);">';        	
    td5.innerHTML=strInnerHtml;
	strInnerHtml = '<select class="chosen-select" style="width:100%" name="lstCalcSrcBalanceType'+intIndex+'" id="lstCalcSrcBalanceType'+intIndex+'" size="1" onChange="insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    <% for (NumSubTabVb frNumTab : balTypeAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
 	<%}%>
    strInnerHtml = strInnerHtml +'</select>';
    td6.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" name="txtConstant'+intIndex+'" id="txtConstant'+intIndex+'" style="text-align:right;width:95.5%" size="27" maxlength="20" onBlur="extractNumber(this,16,2,false);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');fnAddComma(this, 2);" onKeyUp="extractNumber(this,16,2,false);" onKeyPress="return blockNonNumbers(this, event, true, false);insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
   	td7.innerHTML=strInnerHtml;
    strInnerHtml = '<select   class="chosen-select" style="width:100%" name="lstPeriodYear'+intIndex+'" id="lstPeriodYear'+intIndex+'" size="1" onChange="insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
    strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    strInnerHtml = strInnerHtml +'<option value="-2"> -2</option>';
    strInnerHtml = strInnerHtml +'<option value="-1"> -1</option>';
    strInnerHtml = strInnerHtml +'<option value="0"> 0</option>';
    strInnerHtml = strInnerHtml +'</select>';
    td8.innerHTML=strInnerHtml;
    strInnerHtml = '<select   class="chosen-select" style="width:100%" name="lstPeriodMonth'+intIndex+'" id="lstPeriodMonth'+intIndex+'" size="1" onChange="insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
    strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    strInnerHtml = strInnerHtml +'<option value="-2"> -2</option>';
    strInnerHtml = strInnerHtml +'<option value="-1"> -1</option>';
    strInnerHtml = strInnerHtml +'<option value="0"> 0</option>';
    strInnerHtml = strInnerHtml +'</select>';
	td9.innerHTML=strInnerHtml;
    strInnerHtml = '<select   class="chosen-select" style="width:100%" name="lstMrlCalcStatus'+intIndex+'" id="lstMrlCalcStatus'+intIndex+'" size="1" onChange="insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
 	<%}%>
	strInnerHtml = strInnerHtml +'</select>';
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus_" + intIndex + "' id='htxtdatabasestatus_" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecordindicator_" + intIndex + "' id='htxtdatabaserecordindicator_" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag_" + intIndex + "' id='htxtaddflag_" + intIndex + "' value='-1' >";
	td10.innerHTML=strInnerHtml;
    strInnerHtml = '<select   class="chosen-select" style="width:100%" name="lstMrlCalcRecordIndicator'+intIndex+'" id="lstMrlCalcRecordIndicator'+intIndex+'" size="1" onChange="fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    <% for (int intidx = 0; intidx < recordIAC.size(); intidx++){%>
	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIAC.get(intidx);%>
    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
 	<%}%>
    strInnerHtml = strInnerHtml +'</select>';
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtCalcnewflag" + intIndex + "' id='htxtCalcnewflag" + intIndex + "' value='true'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtrecordflag_" + intIndex + "' id='htxtrecordflag_" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtstatus_" + intIndex + "' id='htxtstatus_" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtDateCreated_" + intIndex + "' id='htxtDateCreated_" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtDateLastModified_" + intIndex + "' id='htxtDateLastModified_" + intIndex + "'> ";
    td11.innerHTML=strInnerHtml;
    //Maker
    td12.innerHTML=  " <input class='txt' type=text style='border:0px;text-align:center' name='txtmkr_" + intIndex + "' id='txtmkr_" + intIndex + "' maxlength=10 size=10 readonly>";
    //Verifier
    td13.innerHTML=   " <input class='txt' type=text style='border:0px;text-align:center' name='txtverifr_" + intIndex + "' id='txtverifr_" + intIndex + "' maxlength=10 size=10 readonly>";
   if(aEnable == true || aEnable == "true")
   		 td14.innerHTML= "<a href='#' style='cursor:hand;color:#4D6096;' onclick='javascript:fnViewApprovedCalculations("+count+",\""+intIndex+"\");fnRevDrag();' name='Review"+intIndex+"' id='Review"+intIndex+"'><message:message code='view'/></a>";
   else
	    td14.innerHTML= "<a style='color: gray;'><message:message code='view'/></a>";
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	e1.appendChild(td9);
	e1.appendChild(td10);
	e1.appendChild(td11);
	e1.appendChild(td12);
	e1.appendChild(td13);
	e1.appendChild(td14);
	
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').length > 0){
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').html(td1);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td2);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td3);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td4);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td5);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td6);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td7);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td8);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td9);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td10);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td11);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td12);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td13);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td14);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}
function fnShowPopup3(element,obj){
	fnMrl(element, '', "<message:message code='mrlLineStart' javaScriptEscape='true' />", 0);
}
function addControlsMap(intIndex,aEnable,enableAddRow){
    var strInnerHtml = "";
	var trChk= document.getElementById('chkMap');
	var trBal= document.getElementById('MappingBalType');
	var tr1= document.getElementById('MgtLine1');
	var tr2= document.getElementById('MgtLine2');
	var tr3= document.getElementById('MgtLine3');
	var tr4= document.getElementById('MgtLine4');
	var tr5= document.getElementById('MgtLine5');
	var tr6= document.getElementById('MgtLine6');
	var tr7= document.getElementById('MgtLine7');
	var tr8= document.getElementById('MgtLine8');
	var tr9= document.getElementById('MgtLine9');
	var tr10= document.getElementById('MgtLine10');
	var tr11= document.getElementById('MgtLine11');
	var tr12= document.getElementById('MgtLine12');
	var tr13= document.getElementById('MgtLine13');
	var tr14= document.getElementById('MgtLine14');
	var tr15= document.getElementById('MgtLine15');
	var tr16= document.getElementById('MgtLine16');
	var tr17= document.getElementById('MgtLine17');
	var tr18= document.getElementById('MgtLine18');
	var tr19= document.getElementById('MgtLine19');
	var tr20= document.getElementById('MgtLine20');
	var tr21= document.getElementById('MgtStatus');
	var tr22= document.getElementById('MgtRecordIndicator');
	var tr23= document.getElementById('MgtMaker');
	var tr24= document.getElementById('MgtVerifier');
	var tr25= document.getElementById('MgtReview');
	var chkTr = document.createElement('td');
	var e = document.createElement('td');
	var e1 = document.createElement('td');
    var e1 = document.createElement('td');
    var e2 = document.createElement('td');
    var e3 = document.createElement('td');
    var e4 = document.createElement('td');
    var e5 = document.createElement('td');
    var e6 = document.createElement('td');
    var e7 = document.createElement('td');
    var e8 = document.createElement('td');
    var e9 = document.createElement('td');
    var e10 = document.createElement('td');
    var e11 = document.createElement('td');
    var e12 = document.createElement('td');
    var e13 = document.createElement('td');
    var e14 = document.createElement('td');
  	var e15 = document.createElement('td');
  	var e16 = document.createElement('td');
  	var e17 = document.createElement('td');
  	var e18 = document.createElement('td');
  	var e19 = document.createElement('td');
  	var e20 = document.createElement('td');
  	var e21 = document.createElement('td');
  	var e22 = document.createElement('td');
  	var e23 = document.createElement('td');
  	var e24 = document.createElement('td');
  	var e25 = document.createElement('td');
	chkTr.align='center';
	e.align='center';
	e1.align='center';
    e1.align='center';
    e2.align='center';
    e3.align='center';
    e4.align='center';
    e5.align='center';
    e6.align='center';
    e7.align='center';
    e8.align='center';
    e9.align='center';
    e10.align='center';
    e11.align='center';
    e12.align='center';
    e13.align='center';
    e14.align='center';
  	e15.align='center';
  	e16.align='center';
  	e17.align='center';
  	e18.align='center';
  	e19.align='center';
  	e20.align='center';
  	e21.align='center';
  	e22.align='center';
  	e23.align='center';
  	e24.align='center';
  	e25.align='center';
  	e25.id='tdMappingReview'+intIndex;
    //checkbox.
    strInnerHtml ='<input class=checkbox type="checkbox" name="chkMapping'+intIndex+'" id="chkMapping'+intIndex+'"/>';
   	 chkTr.innerHTML=strInnerHtml;
     	var value="";
   	var BalTypeObj = document.getElementById('lstMrlBalType'+intIndex);
   	if(!BalTypeObj && document.getElementById('lstMrlBalType'+intIndex).value == "-1"){
   		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertSelectAtleastOneBalanceType' javaScriptEscape='true' />", 'error', '');
   		return false;
	}
	strInnerHtml = BalTypeObj.options[BalTypeObj.selectedIndex].innerHTML;
	value=BalTypeObj.options[BalTypeObj.selectedIndex].value;
	strInnerHtml = strInnerHtml +'<input type="hidden" name="lstMapBalanceType'+intIndex+'" id="lstMapBalanceType'+intIndex+'" value="'+value+'"/>';
    e.innerHTML=strInnerHtml;
    e.id="tdMapBalType"+intIndex;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine01'+intIndex+'" id="txtMgtLine01'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e1.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine02'+intIndex+'" id="txtMgtLine02'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e2.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine03'+intIndex+'" id="txtMgtLine03'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e3.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine04'+intIndex+'" id="txtMgtLine04'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e4.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine05'+intIndex+'" id="txtMgtLine05'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e5.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine06'+intIndex+'" id="txtMgtLine06'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e6.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine07'+intIndex+'" id="txtMgtLine07'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e7.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine08'+intIndex+'" id="txtMgtLine08'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e8.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine09'+intIndex+'" id="txtMgtLine09'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e9.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine10'+intIndex+'" id="txtMgtLine10'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e10.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine11'+intIndex+'" id="txtMgtLine11'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e11.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine12'+intIndex+'" id="txtMgtLine12'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e12.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine13'+intIndex+'" id="txtMgtLine13'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e13.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine14'+intIndex+'" id="txtMgtLine14'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e14.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine15'+intIndex+'" id="txtMgtLine15'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e15.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine16'+intIndex+'" id="txtMgtLine16'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e16.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine17'+intIndex+'" id="txtMgtLine17'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);"  onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e17.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine18'+intIndex+'" id="txtMgtLine18'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e18.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine19'+intIndex+'" id="txtMgtLine19'+intIndex+'" size="10" maxlength="7" value="" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e19.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:128px" name="txtMgtLine20'+intIndex+'" id="txtMgtLine20'+intIndex+'" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');" size="10" maxlength="7" value="" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');" onBlur="fnEnterAlphaNumber(event, this);fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
    e20.innerHTML=strInnerHtml;
    strInnerHtml = '<select   class="chosen-select" style="width:135px" name="lstMrlMapStatus'+intIndex+'" id="lstMrlMapStatus'+intIndex+'" size="1" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
	strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
 	<%}%>
	strInnerHtml = strInnerHtml +'</select>';
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxeatabasestatus_" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddMapflag_" + intIndex + "' value='-1' >";
	e21.innerHTML=strInnerHtml;
	
    strInnerHtml = '<select   class="chosen-select" style="width:135px" name="lstMrlMapRecordIndicator'+intIndex+'" id="lstMrlMapRecordIndicator'+intIndex+'" size="1" onChange="fnChangedMapping(\'chkMapping'+ intIndex +'\');">';
	strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    <% for (int intidx = 0; intidx < recordIAC.size(); intidx++){%>
	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIAC.get(intidx);%>
    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
 	<%}%>
    strInnerHtml = strInnerHtml +'</select>';
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtMappingcnewflag" + intIndex + "' id='htxtMappingcnewflag" + intIndex + "' value='true'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag_" + intIndex + "' id = 'htxtrecordflag_" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMapstatus_" + intIndex + "' id = 'htxtMapstatus_" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaprecordindicator_" + intIndex + "' id = 'htxtMaprecordindicator_" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxDateCreated" + intIndex + "' id = 'htxDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMappingsMaker" + intIndex + "' id = 'htxtMappingsMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMappingsVerifier" + intIndex + "' id = 'htxtMappingsVerifier" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxDateLastModified" + intIndex + "' id = 'htxDateLastModified" + intIndex + "'> ";
    e22.innerHTML=strInnerHtml;
    //Maker
    				 
    e23.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtMappingsMaker" + intIndex + "' id='txtMappingsMaker" + intIndex + "'/>";
    //Verifier
    e24.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtMappingsVerifier" + intIndex + "' id='txtMappingsVerifier" + intIndex + "'/>";
	if(aEnable == true || aEnable =="true")		
    	e25.innerHTML= "<a href='#' style='cursor:hand;color:#4D6096;' onclick='javascript:fnViewApprovedMappings("+intIndex+");' name='mappingReview"+ intIndex +"' id='mappingReview"+ intIndex +"'><message:message code='view' /></a>";
	else
    	e25.innerHTML= "<a  style='color: gray;' name='mappingReview"+ intIndex +"' id='mappingReview"+ intIndex +"'><message:message code='view' /></a>";
  	trChk.insertBefore(chkTr, document.getElementById("mapChk"));
    trBal.insertBefore(e,document.getElementById("balTyp"));
    tr1.insertBefore(e1,document.getElementById("mag1"));
	tr2.insertBefore(e2,document.getElementById("mag2"));
	tr3.insertBefore(e3,document.getElementById("mag3"));
	tr4.insertBefore(e4,document.getElementById("mag4"));
	tr5.insertBefore(e5,document.getElementById("mag5"));
	tr6.insertBefore(e6,document.getElementById("mag6"));
	tr7.insertBefore(e7,document.getElementById("mag7"));
	tr8.insertBefore(e8,document.getElementById("mag8"));
	tr9.insertBefore(e9,document.getElementById("mag9"));
	tr10.insertBefore(e10,document.getElementById("mag10"));
	tr11.insertBefore(e11,document.getElementById("mag11"));
	tr12.insertBefore(e12,document.getElementById("mag12"));
	tr13.insertBefore(e13,document.getElementById("mag13"));
	tr14.insertBefore(e14,document.getElementById("mag14"));
	tr15.insertBefore(e15,document.getElementById("mag15"));
	tr16.insertBefore(e16,document.getElementById("mag16"));
	tr17.insertBefore(e17,document.getElementById("mag17"));
	tr18.insertBefore(e18,document.getElementById("mag18"));
	tr19.insertBefore(e19,document.getElementById("mag19"));
	tr20.insertBefore(e20,document.getElementById("mag20"));
	tr21.insertBefore(e21,document.getElementById("mapStats"));
	tr22.insertBefore(e22,document.getElementById("mapRI"));
	tr23.insertBefore(e23,document.getElementById("mapMaker"));
	tr24.insertBefore(e24,document.getElementById("mapVerifier"));
	tr25.insertBefore(e25,document.getElementById("mapReview"));
}
function fnChangedMapping(intRecordno){
	document.getElementById(intRecordno).checked = true;
}
function addAddImage2(index){
	var tableId=document.getElementById('tabCalculations');
	tableId.rows[index+1].cells[14].innerHTML="<img id = 'imgAddCtrl2" + index + "' width=20 onclick='javascript:fnExtraRecAdder2(this);' src='images/NewRecord.png' style='cursor:hand;'>";	
}
function isHavingDuplicateCalculations(intIndex,count){
	var array=new Array();
	var intCount = document.getElementById('htxtcountCalculations'+count).value;
	for(var i=0;i<intCount;i++){
		if(document.getElementById('htxtdatabasebaltype'+count).value!="-1" && document.getElementById('txtSequence'+count+i).value!=""){
			array.push(document.getElementById('htxtdatabasebaltype'+count).value+'$'+document.getElementById('txtSequence'+count+i).value);
		}	
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertDuplicateBalanceTypeAndSequenceCombinationFoundPleaseModifyTheSequence' javaScriptEscape='true' />", 'error', 'txtSequence'+intIndex);
				calculations();
				if(!document.getElementById('txtSequence'+intIndex).disabled){
					document.getElementById('txtSequence'+intIndex).value="";
					document.getElementById('txtSequence'+intIndex).focus();
				}
				return true;
			}
		}
	}
	return false;
}
function insertBalType(index){
	if(document.getElementById('htxtdatabasebaltype'+index).value == "-1"){
		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertSelectBalanceType' javaScriptEscape='true' />", 'error', '');
		document.getElementById('htxtdatabasebaltype'+index).focus();
	}
}
function minimizeQueryPopup(){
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
}
function fnMrlAttributeAddMod(level, attribute){
	//minimizeQueryPopup();
	if(attribute != 10) attribute = "0"+attribute;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var attributeId = 'txtMrlAttribute'+attribute;
	var attributeDescId = 'txtMrlAttribute'+attribute+'Desc';
	queryString=queryString+'mrlAttribute='+document.getElementById('txtMrlAttribute'+attribute).value;
	queryString=queryString+'&makerName='+attributeId;
	queryString=queryString+'&verifierName='+attributeDescId;
	queryString=queryString+'&mrlAttributeLevel='+level;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'mrlAttributesAddMod.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
         		 showProgressBar();
         		 document.getElementById('lightcontentSelection').style.display='none';
				 document.getElementById('fadecontentSelection').style.display='none';
      	  }, complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontentSelection').style.display='block';
				document.getElementById('fadecontentSelection').style.display='block';
				var w=$('#center').parent().width();
				var aw=(w-540)/2;
				$('#lightcontentSelection').css('width','540px');
				$('.white_overlaycontentreviewselection').css('left',aw);
				$('.white_overlaycontentreviewselection').css('right',aw);
				$('.white_overlaycontentreviewselection').css('top','');
				$('.white_overlaycontentreviewselection').removeClass("top");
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
	 			$('body').append('<div id="commonOverlay"></div>');
     	  },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function checkBalanceTypesFMappings(){
	var count=document.getElementById("htxtBalanceTypes").value;
	var countMapBalType=document.getElementById("htxtMapingBaltypes").value;
	var intIndexBaltyep;
	var flag=true;
	for(var i=0;i<count;i++){
		if(document.getElementById("lstMrlBalType"+i).value!='-1'){
			flag=false;
		}
	}
	if(flag){
		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertSelectAtleastOneBalanceType' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	for(var i=0;i<count;i++){
		var tdObj = document.getElementById("tdMapBalType"+i);
		if(tdObj){
			var BalTypeObj = document.getElementById('lstMrlBalType'+i);
			var strInnerHtml = BalTypeObj.options[BalTypeObj.selectedIndex].innerHTML;
			value=BalTypeObj.options[BalTypeObj.selectedIndex].value;
			strInnerHtml = strInnerHtml +'<input type="hidden" name="lstMapBalanceType'+i+'" id="lstMapBalanceType'+i+'" value="'+value+'"/>';
	    	tdObj.innerHTML=strInnerHtml;
		}
	}
	if(countMapBalType > 0){
		intIndexBaltyep = countMapBalType;
	}
	else{
		intIndexBaltyep = document.getElementById("htxtBalanceTypes").value;
	}
	if(countMapBalType ==0){
          intIndexBaltyep = count;
          document.getElementById("htxtMapingBaltypes").value =count;
          for(var intIndex = 0; intIndex < intIndexBaltyep; intIndex++){
                addControlsMap(intIndex,false,true);
                document.getElementById("htxtCountMappings").value = intIndex;
          }
          return true;
     }
	 if( parseInt(count) > parseInt(intIndexBaltyep) ){
          intIndexBaltyep = count - intIndexBaltyep;
          for(var intIndex = countMapBalType; intIndex < count; intIndex++){
                addControlsMap(intIndex,false,true);
                document.getElementById("htxtCountMappings").value = intIndex;
          }
          intIndexBaltyep  =  parseInt(document.getElementById("htxtMapingBaltypes").value) + intIndexBaltyep ;
          document.getElementById("htxtMapingBaltypes").value =intIndexBaltyep ;
     }else{return true;}
	return true;
}
function enableMappingReviewLink(mappingsIndex){
	var e25 = document.getElementById('tdMappingReview'+mappingsIndex);
	e25.innerHTML= "<a href='#' class='txt' onclick='javascript:fnViewApprovedMappings("+mappingsIndex+");' name='mappingReview"+ mappingsIndex +"' id='mappingReview"+ mappingsIndex +"'> Review </a>";
}
function fnMrlMappings(level, mgtLine){
	var queryString ="";
	var query = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	query = "SELECT MGT_LINE, MGT_LINE_DESCRIPTION FROM MGT_LINES WHERE MGT_STATUS = 0";
	query = query + " AND MGT_LINE_LEVEL = "+level+" ORDER BY MGT_LINE ";
	queryString=queryString+'targetField1='+mgtLine;
	
	// Number of Baltypes created
	queryString=queryString+'&dateCreation='+document.getElementById("htxtBalanceTypes").value;
	queryString=queryString+'&header1='+'<message:message code="mgtLine" javaScriptEscape="true" />'+" "+level;
	queryString=queryString+'&header3='+'<message:message code="description" javaScriptEscape="true" />';
	queryString=queryString+'&makerName='+'<message:message code="mgtLine" javaScriptEscape="true" />';
	queryString=queryString+'&query='+query;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
 	document.getElementById('lightcontentreview').style.display='block';
	document.getElementById('fadecontentreview').style.display='block';		

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindowMgtLines.htm?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		beforeSend: function (){
	 		showProgressBar();
		}, complete: function (){
	       	hideProgressBar();
	       	$('.slidingDiv1 > .display1').dataTable( {
 		 		"scrollY":"450px",
 		 		"scrollCollapse": false,
 		 		"paging": false,
 		 		"searching": false,
 		 		"info": false,
 		 		"ordering": false,
 		 		"destroy": false
 		 	     });
		}, success: function(output){
			if(output!="" && output!="0"){
				$('#lightcontentreview').html(output);
			}else{
				$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			}
	}
  	});
}
function fnSourceTypeChange(){
	var varSourceType=document.getElementById("lstSourceType").value;
	if(varSourceType != "-1" && ( varSourceType != 1 ||varSourceType !=2 || varSourceType !=3 || varSourceType !=4 )){
		tabs.setActiveTab(0);
	}
}
</script>
<form method="POST" name="frmMrlLines" id="frmMrlLines">
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtBalanceTypes" id="htxtBalanceTypes" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type = "hidden" name="htxtMrlLineDbStaus" id="htxtMrlLineDbStaus" value="<%=mrlLinesVb.getMrlStatus()%>">
	<input type = "hidden" name = "htxtMapingBaltypes" id="htxtMapingBaltypes" value="0">
	<input type = "hidden" name="htxtCountMappings" id="htxtCountMappings" value="0">
	<input type="hidden" name="maker" value="<%=mrlLinesVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=mrlLinesVb.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<input type="hidden" id="txtActionTmp" value="<%=actionType%>"/>
	<input type="hidden" id="txtSeverity" value="<%=strSeverity%>"/>
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:383px;">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordIAC.get(Ctr);
					if (mrlLinesVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID" nowrap>
				<select class='chosen-select'  name="mrlStatus" id="lstMrlStatus" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (mrlLinesVb.getMrlStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="mrlLine" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" nowrap> 
				<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" 
				size="25" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="7" value="<%=mrlLinesVb.getMrlLine()%>" id="txtMrlLine" name="mrlLine" class=" x-form-text x-form-field">
			</td>
			<td id="tdID" nowrap><message:message code="shortDescription" /></td>
			<td id="tdID" nowrap>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="mrlShortDesc" style="width: 375px;"
				id="txtMrlShortDesc" value="<%=mrlLinesVb.getMrlShortDesc()%>" maxlength="20">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="description" /></td>
			<td id="tdID" nowrap>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="mrlDescription" style="width: 375px;"
				id="txtMrlDescription" value="<%=mrlLinesVb.getMrlDescription()%>" maxlength="45">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="sourceType" /></td>
			<td id="tdID" nowrap>
				<select class='chosen-select'  name="sourceType" id="lstSourceType" style="width:383px;" onchange="fnSourceTypeChange()">
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : sourceTypeAC){
						if (mrlLinesVb.getSourceType()== numSubTabVb.getNumSubTab()){%>
							<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
						<%}}%>
				</select>
			</td>
			<td id="tdID" nowrap><message:message code="mrlType" /></td>
			<td id="tdID" nowrap>
				<select class='chosen-select'  name="mrlType" id="lstMrlType" style="width:383px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : mrlTypeAC){
						if (mrlLinesVb.getMrlType() == numSubTabVb.getNumSubTab()){%>
							<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
						<%}}%>
				</select>
			</td>			
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="mrlControlLineBs" /></td>
			 <td id="tdID" nowrap>
				<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearMrlBs()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 375px;text-transform: uppercase" 
				autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=mrlLinesVb.getMrlControlLineBs()%>" id="txtMrlControlLineBs" name="mrlControlLineBs">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnMrlWithSourceType('txtMrlControlLineBs','txtMrlControlLineBsDesc','<message:message code='mrlControlLineBs' />')"/>
			</td>
			<td nowrap id="tdID"><message:message code="description" /></td>
			 <td id="tdID" nowrap>
				<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
				maxlength="45" readonly="readonly" value="<%=mrlLinesVb.getMrlControlLineBsDesc()%>" id="txtMrlControlLineBsDesc" name="mrlControlLineBsDesc" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="mrlControlLinePl" /></td>
			 <td id="tdID" nowrap>
				<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearMrlPl()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 375px;text-transform: uppercase" 
				autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=mrlLinesVb.getMrlControlLinePl()%>" id="txtMrlControlLinePl" name="mrlControlLinePl">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnMrlWithSourceType('txtMrlControlLinePl','txtMrlControlLinePlDesc','<message:message code='mrlControlLinePl' />')"/>
			</td>
			<td nowrap id="tdID"><message:message code="description" /></td>
			 <td id="tdID" nowrap>
				<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
				maxlength="45" readonly="readonly" value="<%=mrlLinesVb.getMrlControlLinePlDesc()%>" id="txtMrlControlLinePlDesc" name="mrlControlLinePlDesc" class=" x-form-text x-form-field">
			</td>
		</tr>
	</table>
	<div id="tabs1" style="display:none;padding:10px;margin-top:10px !important;">
		<div id="divMrlAttributes" class="x-hide-display">
			<table style="width: 100%;padding-bottom: 10px;">
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute1" /></td>
					<td id="tdID" nowrap>
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute01" 
						style="width: 120px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute01" value="<%=mrlLinesVb.getMrlAttribute01()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(1);">
						 
						<img src="images/nav_screen_23.png" id="imgMrlAttribute01" class="magimg" 
						onclick="fnMrlAttributePending('txtMrlAttribute01','txtMrlAttribute01Desc', 1,'<message:message code='attribute1'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID" nowrap><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="mrlAttribute01Desc"
						style="width: 375px;" id="txtMrlAttribute01Desc" value="<%=mrlLinesVb.getMrlAttribute01Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgMrlAttributeAddMod" class="magimg" onclick="fnMrlAttributeAddMod(1, 1)" />						
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute2" /></td>
					<td id="tdID" nowrap>
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute02" 
						style="width: 120px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute02" value="<%=mrlLinesVb.getMrlAttribute02()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(2);">
						 
						<img src="images/nav_screen_23.png" id="imgMrlAttribute02" class="magimg" 
						onclick="fnMrlAttributePending('txtMrlAttribute02','txtMrlAttribute02Desc', 2,'<message:message code='attribute2'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID" nowrap><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="mrlAttribute02Desc"
						style="width: 375px;" id="txtMrlAttribute02Desc" value="<%=mrlLinesVb.getMrlAttribute02Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgMrlAttributeAddMod" class="magimg" onclick="fnMrlAttributeAddMod(2, 2)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute3" /></td>
					<td id="tdID" nowrap>
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute03" 
						style="width: 120px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute03" value="<%=mrlLinesVb.getMrlAttribute03()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(3);">
						 
						<img src="images/nav_screen_23.png" id="imgMrlAttribute03" class="magimg" 
						onclick="fnMrlAttributePending('txtMrlAttribute03','txtMrlAttribute03Desc', 3,'<message:message code='attribute3'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID" nowrap><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="mrlAttribute03Desc"
						style="width: 375px;" id="txtMrlAttribute03Desc" value="<%=mrlLinesVb.getMrlAttribute03Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgMrlAttributeAddMod" class="magimg" onclick="fnMrlAttributeAddMod(3, 3)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute4" /></td>
					<td id="tdID" nowrap>
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute04" 
						style="width: 120px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute04" value="<%=mrlLinesVb.getMrlAttribute04()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(4);">
						 
						<img src="images/nav_screen_23.png" id="imgMrlAttribute04" class="magimg" 
						onclick="fnMrlAttributePending('txtMrlAttribute04','txtMrlAttribute04Desc', 4,'<message:message code='attribute4'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID" nowrap><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="mrlAttribute04Desc"
						style="width: 375px;" id="txtMrlAttribute04Desc" value="<%=mrlLinesVb.getMrlAttribute04Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgMrlAttributeAddMod" class="magimg" onclick="fnMrlAttributeAddMod(4, 4)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute5" /></td>
					<td id="tdID" nowrap>
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute05" 
						style="width: 120px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute05" value="<%=mrlLinesVb.getMrlAttribute05()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(5);">
						 
						<img src="images/nav_screen_23.png" id="imgMrlAttribute05" class="magimg" 
						onclick="fnMrlAttributePending('txtMrlAttribute05','txtMrlAttribute05Desc', 5,'<message:message code='attribute5'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID" nowrap><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="mrlAttribute05Desc"
						style="width: 375px;" id="txtMrlAttribute05Desc" value="<%=mrlLinesVb.getMrlAttribute05Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgMrlAttributeAddMod" class="magimg" onclick="fnMrlAttributeAddMod(5, 5)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute6" /></td>
					<td id="tdID" nowrap>
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute06" 
						style="width: 120px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute06" value="<%=mrlLinesVb.getMrlAttribute06()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(6);">
						 
						<img src="images/nav_screen_23.png" id="imgMrlAttribute06" class="magimg" 
						onclick="fnMrlAttributePending('txtMrlAttribute06','txtMrlAttribute06Desc', 6,'<message:message code='attribute6'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID" nowrap><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="mrlAttribute06Desc"
						style="width: 375px;" id="txtMrlAttribute06Desc" value="<%=mrlLinesVb.getMrlAttribute06Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgMrlAttributeAddMod" class="magimg" onclick="fnMrlAttributeAddMod(6, 6)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute7" /></td>
					<td id="tdID" nowrap>
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute07" 
						style="width: 120px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute07" value="<%=mrlLinesVb.getMrlAttribute07()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(7);">
						 
						<img src="images/nav_screen_23.png" id="imgMrlAttribute07" class="magimg" 
						onclick="fnMrlAttributePending('txtMrlAttribute07','txtMrlAttribute07Desc', 7,'<message:message code='attribute7'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID" nowrap><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="mrlAttribute07Desc"
						style="width: 375px;" id="txtMrlAttribute07Desc" value="<%=mrlLinesVb.getMrlAttribute07Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgMrlAttributeAddMod" class="magimg" onclick="fnMrlAttributeAddMod(7, 7)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute8" /></td>
					<td id="tdID" nowrap>
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute08" 
						style="width: 120px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute08" value="<%=mrlLinesVb.getMrlAttribute08()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(8);">
						 
						<img src="images/nav_screen_23.png" id="imgMrlAttribute08" class="magimg" 
						onclick="fnMrlAttributePending('txtMrlAttribute08','txtMrlAttribute08Desc', 8,'<message:message code='attribute8'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID" nowrap><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="mrlAttribute08Desc"
						style="width: 375px;" id="txtMrlAttribute08Desc" value="<%=mrlLinesVb.getMrlAttribute08Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgMrlAttributeAddMod" class="magimg" onclick="fnMrlAttributeAddMod(8, 8)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute9" /></td>
					<td id="tdID" nowrap>
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute09" 
						style="width: 120px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute09" value="<%=mrlLinesVb.getMrlAttribute09()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(9);">
						 
						<img src="images/nav_screen_23.png" id="imgMrlAttribute09" class="magimg" 
						onclick="fnMrlAttributePending('txtMrlAttribute09','txtMrlAttribute09Desc', 9,'<message:message code='attribute9'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID" nowrap><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="mrlAttribute09Desc"
						style="width: 375px;" id="txtMrlAttribute09Desc" value="<%=mrlLinesVb.getMrlAttribute09Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgMrlAttributeAddMod" class="magimg" onclick="fnMrlAttributeAddMod(9, 9)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute10" /></td>
					<td id="tdID" nowrap>
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute10" 
						style="width: 120px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute10" value="<%=mrlLinesVb.getMrlAttribute10()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(10);">
						 
						<img src="images/nav_screen_23.png" id="imgMrlAttribute10" class="magimg" 
						onclick="fnMrlAttributePending('txtMrlAttribute10','txtMrlAttribute10Desc', 10,'<message:message code='attribute10'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID" nowrap><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="mrlAttribute10Desc"
						style="width: 375px;" id="txtMrlAttribute10Desc" value="<%=mrlLinesVb.getMrlAttribute10Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgMrlAttributeAddMod" class="magimg" onclick="fnMrlAttributeAddMod(10, 10)" />
					</td>
				</tr>
			</table>
		</div>
		
		<div id="divBalanceTypes" class="x-hide-display">
			<table class="display" id="gridtableID">
	            <thead>
	             <tr>
					<th style="width: 3%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
					<th style="width: 20%" class="ui-state-default" nowrap><message:message code="balanceType"/>&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="ytdCalc" /></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="signChange" /></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="indicator" /></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="conversion" /></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
			        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
			        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="maker" /></th>
			        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="review" /></th>
	                </tr>
	            </thead>
				<tbody></tbody>
			</table>
			<div width="100%" id="divMakerVerifier">
				<div id="addRowGrid">
					<a href="#" title="<message:message code="addRow"/>" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
				</div>
			</div>	
		</div>
		<script>
		<%if (actionType.equalsIgnoreCase("Clear") == false && balancesAC.size() > 0 ){%>
			document.frmMrlLines.htxtBalanceTypes.value = <%=balancesAC.size()%>
			<%int intidx = 0;
			for(MrlBalanceTypesVb mrlBalanceTypesTempVb : balancesAC){
				if(intidx >0){ %> 
					<%-- changeAddImage('<%=intidx-1%>'); --%> 
				<%}%>
				<%if(mrlBalanceTypesTempVb.getRecordIndicator() == 1){
					if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
						addControls(<%=intidx%>,false,false);
					<%}else{%>
						addControls(<%=intidx%>,true,true);
					<%}%>
				<%}else{%>
					addControls(<%=intidx%>,false,true);
				<%}
				  if(mrlBalanceTypesTempVb.isChecked()){ %>
		        	document.getElementById("chk" + <%=intidx%>).checked = true;
		         <%}%>
					document.getElementById("lstMrlBalType"+<%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getBalType() %>";			
					document.getElementById("lstYtdCalc"+<%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getYtdCalc()%>";
					document.getElementById("lstSignChange"+<%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getSignChange()%>";
					document.getElementById("lstIndicator"+<%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getBetterWorseInd()%>";
					document.getElementById("lstConversion"+<%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getConversion()%>";
					document.getElementById("lstMrlBalanceStatus"+<%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getMrlBalStatus()%>";
					document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getMrlBalStatus()%>";
					document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=mrlBalanceTypesTempVb.isNewRecord()%>";
		            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getRecordIndicator()%>";
		     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=mrlBalanceTypesTempVb.getRecordIndicator()%>";
		     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getDateLastModified()%>";
		     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=mrlBalanceTypesTempVb.getMaker()!=0?""+mrlBalanceTypesTempVb.getMaker():""%>";
		     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=mrlBalanceTypesTempVb.getVerifier()!=0?""+mrlBalanceTypesTempVb.getVerifier():""%>";
		     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getDateCreation()%>";
					document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=mrlBalanceTypesTempVb.getMaker()!=0?""+mrlBalanceTypesTempVb.getMaker():""%>";
					document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=mrlBalanceTypesTempVb.getVerifier()!=0?""+mrlBalanceTypesTempVb.getVerifier():""%>";
			<%intidx++;
			}
			if(intRecCount < 20){
				for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
				%>
				$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
				<%}}
			}else {%>
				createControls(20, addProfile);
			<%}%>
		</script>
		<div id="divCalculations" class="x-hide-display">
 		<div id="tableMain">
		 	<script type="text/javascript">
				<%if (actionType.equalsIgnoreCase("Clear") == false && (mrlCalculationsAC !=null &&  mrlCalculationsAC.size() > 0) ){
					int count=0;
					for(ArrayList<MrlCalculationsVb> list :mrlCalculationsAC){
						if(list != null && list.size()>0){
							int intidx=0;%>
							createTable('<%=count%>',false);
							document.getElementById("htxtcountCalculations<%=count%>").value='<%=list.size()%>';
						<% for(MrlCalculationsVb calcSubVb : list){
						   	if(intidx > 0){%>
								changeAddImage2('<%=intidx-1%>',<%=count%>); 
							<%} if(calcSubVb.getRecordIndicator() == 1){%>
								addControls2(<%=intidx%>,true,true,'<%=count%>');
							<%}else{%>
								addControls2(<%=intidx%>,false,true,'<%=count%>');
							<%} if(calcSubVb.isChecked()){%>
								document.getElementById("chkCalc<%=count%><%=intidx%>").checked = true;
							<%}%>
						document.getElementById("lstCalBalanceType<%=count%><%=intidx%>").value = "<%=calcSubVb.getBalType()%>";
						document.getElementById("htxtdatabasebaltype<%=count%>").value="<%=calcSubVb.getBalType()%>";
						document.getElementById("lstCalcBalanceType<%=count%>").innerHTML= "<%=calcSubVb.getBalTypeDesc()%>";
						document.getElementById("txtSequence<%=count%><%=intidx%>").value = "<%=calcSubVb.getMrlSequence()%>";
						document.getElementById("lstOperand<%=count%><%=intidx%>").value = "<%=calcSubVb.getOperand()%>";
						document.getElementById("txtMRLFrom<%=count%><%=intidx%>").value = "<%=calcSubVb.getSourceMrlLineStart()%>";
						document.getElementById("txtMRLTo<%=count%><%=intidx%>").value = "<%=calcSubVb.getSourceMrlLineEnd()%>";
						document.getElementById("lstCalcSrcBalanceType<%=count%><%=intidx%>").value = "<%=calcSubVb.getSourceBalType()%>";
						document.getElementById("txtConstant<%=count%><%=intidx%>").value = "<%=calcSubVb.getMrlConstant()%>";
						document.getElementById("lstPeriodYear<%=count%><%=intidx%>").value = "<%=calcSubVb.getPeriodYear()%>";
						document.getElementById("lstPeriodMonth<%=count%><%=intidx%>").value="<%=calcSubVb.getPeriodMonth()%>";
						document.getElementById("htxtCalcnewflag<%=count%><%=intidx%>").value="<%=calcSubVb.isNewRecord()%>";
						document.getElementById("lstMrlCalcStatus<%=count%><%=intidx%>").value = "<%=calcSubVb.getMrlCalcStatus()%>";
						document.getElementById("htxtdatabaserecordindicator_<%=count%><%=intidx%>").value="<%=calcSubVb.getRecordIndicator()%>";
						document.getElementById("htxtdatabasestatus_<%=count%><%=intidx%>").value="<%=calcSubVb.getMrlCalcStatus()%>";
						document.getElementById("lstMrlCalcRecordIndicator<%=count%><%=intidx%>").value = "<%=calcSubVb.getRecordIndicator()%>";
						document.getElementById("htxtstatus_<%=count%><%=intidx%>").value = "<%=calcSubVb.getRecordIndicator()%>";
						document.getElementById("txtmkr_<%=count%><%=intidx%>").value = "<%=calcSubVb.getMaker() == 0 ? "" :calcSubVb.getMaker()%>";
						document.getElementById("txtverifr_<%=count%><%=intidx%>").value = "<%=calcSubVb.getVerifier() == 0 ? "" : calcSubVb.getVerifier()%>";
						document.getElementById("htxtDateCreated_<%=count%><%=intidx%>").value = "<%=calcSubVb.getDateCreation()%>";
						document.getElementById("htxtDateLastModified_<%=count%><%=intidx%>").value = "<%=calcSubVb.getDateLastModified()%>";						 
			<%		intidx++;}
				}
			count++;
			}
		}%>
		</script>
		</div>
		</div>
		<div id="divMrlMapping" class="x-hide-display">
			<table id="tableMappingsMain" style="width: 75%">
				<tr height="25px" id="chkMap">
					<td >&nbsp;</td>
				  <td width="100"></td>
				  <td id="mapChk"></td>
				</tr>
				<tr height="25px" id="MappingBalType">
					<td>&nbsp;</td>
				  <td width="100" style="font-weight: bold !important;"><message:message code="balanceType" /></td>
				  <td id="balTyp"></td>
				</tr>
				<tr height="25px" id="MgtLine1">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 1</td>
				  <td id="mag1"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(1, 'txtMgtLine01')"/></td>
				</tr>
				<tr height="25px" id="MgtLine2">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 2</td>
				  <td id="mag2"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(2, 'txtMgtLine02')"/></td>
				</tr>
				<tr height="25px" id="MgtLine3">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 3</td>
				  <td id="mag3"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(3, 'txtMgtLine03')"/></td>
				</tr>
				<tr height="25px" id="MgtLine4">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 4</td>
				  <td id="mag4"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(4, 'txtMgtLine04')"/></td>
				</tr>
				<tr height="25px" id="MgtLine5">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 5</td>
				  <td id="mag5"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(5, 'txtMgtLine05')"/></td>
				</tr>
				<tr height="25px" id="MgtLine6">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 6</td>
				  <td id="mag6"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(6, 'txtMgtLine06')"/></td>
				</tr>
				<tr height="25px" id="MgtLine7">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 7</td>
				  <td id="mag7"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(7, 'txtMgtLine07')"/></td>
				</tr>
				<tr height="25px" id="MgtLine8">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 8</td>
				  <td id="mag8"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(8, 'txtMgtLine08')"/></td>
				</tr>
				<tr height="25px" id="MgtLine9">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 9</td>
				  <td id="mag9"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(9, 'txtMgtLine09')"/></td>
				</tr>
				<tr height="25px" id="MgtLine10">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 10</td>
				  <td id="mag10"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(10, 'txtMgtLine10')"/></td>
				</tr>
				<tr height="25px" id="MgtLine11">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 11</td>
				  <td id="mag11"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(11, 'txtMgtLine11')"/></td>
				</tr>
				<tr height="25px" id="MgtLine12">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 12</td>
				  <td id="mag12"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(12, 'txtMgtLine12')"/></td>
				</tr>
				<tr height="25px" id="MgtLine13">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 13</td>
				  <td id="mag13"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(13, 'txtMgtLine13')"/></td>
				</tr>
				<tr height="25px" id="MgtLine14">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 14</td>
				  <td id="mag14"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(14, 'txtMgtLine14')"/></td>
				</tr>
				<tr height="25px" id="MgtLine15">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 15</td>
				  <td id="mag15"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(15, 'txtMgtLine15')"/></td>
				</tr>
				<tr height="25px" id="MgtLine16">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 16</td>
				  <td id="mag16"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(16, 'txtMgtLine16')"/></td>
				</tr>
				<tr height="25px" id="MgtLine17">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 17</td>
				  <td id="mag17"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(17, 'txtMgtLine17')"/></td>
				</tr>
				<tr height="25px" id="MgtLine18">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 18</td>
				  <td id="mag18"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(18, 'txtMgtLine18')"/></td>
				</tr>
				<tr height="25px" id="MgtLine19">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 19</td>
				  <td id="mag19"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(19, 'txtMgtLine19')"/></td>
				</tr>
				<tr height="25px" id="MgtLine20">
					<td>&nbsp;</td>
				  <td width="100"><message:message code="mgtLine" /> 20</td>
				  <td id="mag20"><img src="images/nav_screen_23.png" class="magimg" onclick="fnRevDrag();fnMrlMappings(20, 'txtMgtLine20')"/></td>
				</tr>
				<tr height="25px" id="MgtStatus">
					<td>&nbsp;</td>
					<td width="100"><message:message code="status" /></td>
					<td id="mapStats"></td>    
 				</tr>
 				<tr height="25px"  id="MgtRecordIndicator">
   					<td>&nbsp;</td>
   					<td width="100"><message:message code="recordIndicator" /></td>
					<td id="mapRI"></td>
 				</tr>
 				<tr height="25px" id="MgtMaker">
 					<td>&nbsp;</td>
   					<td width="100"><message:message code="maker" /></td>
   					<td id="mapMaker"></td>
 				</tr>
 				<tr height="25px" id="MgtVerifier">
   					<td>&nbsp;</td>
   					<td width="100"><message:message code="verifier" /></td>
   					<td id="mapVerifier"></td>
 				</tr>
 				<tr height="25px" id="MgtReview">
 					<td>&nbsp;</td>
   					<td><message:message code="review" /></td>
   					<td id="mapReview"></td>
			  </tr>
			</table>
		</div>
</div>
<script type="text/javascript">
<%if(mrlMappingsAC != null){
	if (actionType.equalsIgnoreCase("Clear") == false && mrlMappingsAC.size() > 0 ){
		int count1 = 0;%>
		checkBalanceTypesFMappings();
		document.frmMrlLines.htxtCountMappings.value = <%=mrlMappingsAC.size()%>	
		<%for(MrlMappingsVb mrlMappingsTempVb : mrlMappingsAC){%>
			if(document.getElementById("lstMapBalanceType"+'<%=count1%>'))
				document.getElementById("lstMapBalanceType"+'<%=count1%>').value ="<%=mrlMappingsTempVb.getBalType()%>";
			<%if(mrlMappingsTempVb.getRecordIndicator() == 1){%>
				enableMappingReviewLink(<%=count1%>);
			<%}
			if(mrlMappingsTempVb.isChecked()){%>
			       document.getElementById("chkMapping" + <%=count1%>).checked = true;
			<%}%>
			if(document.getElementById("txtMgtLine01"+<%=count1%>)){
				document.getElementById("txtMgtLine01"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine01()!=null?mrlMappingsTempVb.getMgtLine01():"" %>";
				document.getElementById("txtMgtLine02"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine02()!=null?mrlMappingsTempVb.getMgtLine02():"" %>";
				document.getElementById("txtMgtLine03"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine03()!=null?mrlMappingsTempVb.getMgtLine03():"" %>";
				document.getElementById("txtMgtLine04"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine04()!=null?mrlMappingsTempVb.getMgtLine04():"" %>";
				document.getElementById("txtMgtLine05"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine05()!=null?mrlMappingsTempVb.getMgtLine05():"" %>";
				document.getElementById("txtMgtLine06"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine06()!=null?mrlMappingsTempVb.getMgtLine06():"" %>";
				document.getElementById("txtMgtLine07"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine07()!=null?mrlMappingsTempVb.getMgtLine07():"" %>";
				document.getElementById("txtMgtLine08"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine08()!=null?mrlMappingsTempVb.getMgtLine08():"" %>";
				document.getElementById("txtMgtLine09"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine09()!=null?mrlMappingsTempVb.getMgtLine09():"" %>";
				document.getElementById("txtMgtLine10"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine10()!=null?mrlMappingsTempVb.getMgtLine10():"" %>";
				document.getElementById("txtMgtLine11"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine11()!=null?mrlMappingsTempVb.getMgtLine11():"" %>";
				document.getElementById("txtMgtLine12"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine12()!=null?mrlMappingsTempVb.getMgtLine12():"" %>";
				document.getElementById("txtMgtLine13"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine13()!=null?mrlMappingsTempVb.getMgtLine13():"" %>";
				document.getElementById("txtMgtLine14"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine14()!=null?mrlMappingsTempVb.getMgtLine14():"" %>";
				document.getElementById("txtMgtLine15"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine15()!=null?mrlMappingsTempVb.getMgtLine15():"" %>";
				document.getElementById("txtMgtLine16"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine16()!=null?mrlMappingsTempVb.getMgtLine16():"" %>";
				document.getElementById("txtMgtLine17"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine17()!=null?mrlMappingsTempVb.getMgtLine17():"" %>";
				document.getElementById("txtMgtLine18"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine18()!=null?mrlMappingsTempVb.getMgtLine18():"" %>";
				document.getElementById("txtMgtLine19"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine19()!=null?mrlMappingsTempVb.getMgtLine19():"" %>";
				document.getElementById("txtMgtLine20"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMgtLine20()!=null?mrlMappingsTempVb.getMgtLine20():"" %>";
				document.getElementById("lstMrlMapStatus"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMrlMapStatus()%>";
				document.getElementById("lstMrlMapRecordIndicator"+<%=count1%>).value = "<%=mrlMappingsTempVb.getRecordIndicator()%>";
				document.getElementById("htxtMappingcnewflag"+<%=count1%>).value = "<%=mrlMappingsTempVb.isNewRecord()%>";
				document.getElementById("htxDateCreated"+<%=count1%>).value = "<%=mrlMappingsTempVb.getDateCreation()%>";
				document.getElementById("htxDateLastModified"+<%=count1%>).value = "<%=mrlMappingsTempVb.getDateLastModified()%>";
				document.getElementById("htxtMappingsMaker"+<%=count1%>).value = "<%=mrlMappingsTempVb.getMaker()%>";
				document.getElementById("htxtMappingsVerifier"+<%=count1%>).value = "<%=mrlMappingsTempVb.getVerifier()%>";
				document.getElementById("txtMappingsMaker" + <%=count1%>).innerHTML = "<%=mrlMappingsTempVb.getMaker()!=0?""+mrlMappingsTempVb.getMaker():""%>";
				document.getElementById("txtMappingsVerifier" + <%=count1%>).innerHTML = "<%=mrlMappingsTempVb.getVerifier()!=0?""+mrlMappingsTempVb.getVerifier():""%>";
			}	
		<%count1++;}}
}%>
</script>
<%
if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
 <div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (mrlLinesVb.getMaker() != 0){%> <%=mrlLinesVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=mrlLinesVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (mrlLinesVb.getMaker() != 0){%> <%=mrlLinesVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=mrlLinesVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=mrlLinesVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=mrlLinesVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (mrlLinesVb.getVerifier() != 0){%> <%=mrlLinesVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=mrlLinesVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (mrlLinesVb.getVerifier() != 0){%> <%=mrlLinesVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=mrlLinesVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=mrlLinesVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=mrlLinesVb.getDateLastModified()%>"/>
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
			actionType = '<%=mrlLinesVb.getPreviousActionType()%>';		
 			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javascript">
document.getElementById('idPreviousActionType').value = actionType;
</script>
</form>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="mrlLines" />&nbsp;&nbsp; <message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="left: 6%;border:3px solid #34549A !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" 
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="mrlAttributes" /></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block;height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
<%if (queryPopupLength>2) { %>
<script>
if( sessionStorage.getItem("popup")!=''){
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
<style type="text/css">
.ext-el-mask{
	background-color:transparent;
}
.x-item-disabled *{
	color :black !important;
}
 	.msgButton{
 	background: linear-gradient(#32b3e5, #23a0cc) repeat scroll 0 0 transparent;
 	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#32b3e5', endColorstr='#23a0cc');
    border: 1px solid #afafaf;
    border-radius: 5px;
    color: #ffffff !important;
    cursor: pointer;
    font-family: Arial;
    font-size: 12px;
    font-weight: bold;
    margin: 2px;
    padding: 3px 5px;
    background-color: #32b3e5;
    }
ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
}
.x-tab-panel-header{
border:none !important;
}
#tab1 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab3{
	width:100% !important;
}
#tab2 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: hidden;
}
#tab3 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab3 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab4 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab4{
	width:100% !important;
}
#tab4 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
.display > tbody > tr > td > .chosen-container-single .chosen-single div b{
   display:none;
}
#tableMain > div > .dataTables_scroll > .dataTables_scrollBody{
	background: rgba(0, 0, 0, 0) repeating-linear-gradient(#ffffff, #ffffff 25px, #e3f1f8 25px, #e3f1f8 50px) repeat scroll 0 0;
}
.odd{
	background-color: #ffffff;
}
.even{
	background-color: #e3f1f8;
}

.display > tbody > tr.row1 {
    background-color: #fff !important;
}
#divBalanceTypes > div > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr.row1{
	background-color: #e3f1f8 !important;
}
#divBalanceTypes > div > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr.row2{
	background-color: #ffffff !important;
}
</style>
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
   