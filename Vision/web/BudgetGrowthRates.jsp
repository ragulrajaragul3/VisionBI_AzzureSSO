<%@page import="org.apache.derby.impl.sql.compile.GetCurrentConnectionNode"%>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="org.dom4j.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.wb.BudgetGrowthRatesWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.BudgetGrowthRatesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%
	/* JSP Variables Initialisation */
	int intRecCount = 0;
	String actionType = "Clear";
	String strMakerName = "";
	String strResult = ""; 
	String strSeverity = "S";
	int Ctr = 0;
	int pageSize = 20;
	String strVerifierName = "";
	BudgetGrowthRatesVb budgetGrowthRatesVb = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
  	ArrayList<BudgetGrowthRatesVb> hRLedgerList = null;
	ArrayList arrListMenuGroup = null;
	ArrayList arrListUploadGroup = null;
	ArrayList statusArrayList = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList<NumSubTabVb> balTypeAL = null;
	ArrayList dataSourceAL = null;
	String defaultDataSource = null;
	ArrayList visionSbuAL = null;
	String defaultAccountOfficer = null;
	String defaultMGTLine = null;
	ArrayList verificationRequired = null;
	String defaultYear = null;
	String defaultCountry = null;
	String defaultLEBook = null;
	String defaultProduct = null;
	String accountOfficerName = null;
	String productDescription = null;
	String currency = null;
	ArrayList pillar3AL = null;
	ArrayList arrListBackUpFreq = null;
	ArrayList arrListDeletType = null;
	ExceptionCode exceptionCode = null;
	//	VisionTablesWb visionTablesWb = (VisionTablesWb)SpringBeanFinder.lookUp("visionTablesWb");
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if (session.getAttribute("QueryPopupResult") != null) {
		String listResult = (String) session
				.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			statusArrayList = (ArrayList)list.get(0);
			arrListRecordIndicator = (ArrayList)list.get(1);
			balTypeAL = (ArrayList)list.get(2);
			dataSourceAL = (ArrayList)list.get(3);
			visionSbuAL = (ArrayList)list.get(4);
			defaultAccountOfficer = (String)list.get(5);
			defaultMGTLine=(String)list.get(6);
			verificationRequired=(ArrayList)list.get(7);
			defaultYear=(String)list.get(8);
			defaultDataSource=(String)list.get(9);
			defaultCountry=(String)list.get(10);
			defaultLEBook=(String)list.get(11);
			defaultProduct=(String)list.get(12);
			accountOfficerName=(String)list.get(13);
			productDescription=(String)list.get(14);
			currency=(String)list.get(15);
			pillar3AL=(ArrayList)list.get(16);
		}
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		budgetGrowthRatesVb = new BudgetGrowthRatesVb();
		budgetGrowthRatesVb.setAccountOfficer(defaultAccountOfficer);
		budgetGrowthRatesVb.setProduct(defaultProduct);
	}
	if (request.getAttribute("ExceptionCode") != null) {
		exceptionCode = (ExceptionCode) request
				.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if (exceptionCode.getErrorCode() == 1) 
		{
			strSeverity = "S";
		} 
		else 
		{
			strSeverity = "F";
			if (strResult.indexOf("]; ORA-") > 0)
				strResult = strResult.substring(0,
						strResult.indexOf("]; ORA-"));
		}
		budgetGrowthRatesVb = (BudgetGrowthRatesVb) exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if (request.getAttribute("QueryResults") != null) 
	{
		List queryList = (ArrayList) request
				.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		exceptionCode = (ExceptionCode) queryList.get(1);
		budgetGrowthRatesVb = (BudgetGrowthRatesVb) exceptionCode.getOtherInfo();
		if (exceptionCode.getErrorCode() == 16) 
		{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup = "";
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>

var dbStatus = '<%=budgetGrowthRatesVb.getDbStatus()%>';
screenVerificationReqd = '<%=budgetGrowthRatesVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=budgetGrowthRatesVb.getMaker()%>';
recordIndicator = '<%=budgetGrowthRatesVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmBudgetGrowthRates.txtCountry.value = updateRestCountry;
			document.frmBudgetGrowthRates.txtCountry.disabled = true;
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmBudgetGrowthRates.txtLeBook.value = updateRestLeBook;
			document.frmBudgetGrowthRates.txtLeBook.disabled = true;
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue)
{
	document.frmBudgetGrowthRates.txtCountry.disabled = disableValue;
	document.frmBudgetGrowthRates.txtLeBook.disabled = disableValue;	
	document.frmBudgetGrowthRates.txtYear.disabled = disableValue;	
	document.frmBudgetGrowthRates.lstDataSource.disabled = disableValue;	
	document.frmBudgetGrowthRates.txtBaltype.disabled = disableValue;	
	document.frmBudgetGrowthRates.txtMgtline.disabled = disableValue;	
	document.frmBudgetGrowthRates.txtVisionOuc.disabled = disableValue;	
	if(disableValue == true)
	{
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").css('cursor','default');
	}
if(disableValue == false)
	{
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
	}
document.frmBudgetGrowthRates.lstRecordIndicator.disabled = disableValue;
$('#lstRecordIndicator').trigger("liszt:updated");
$('#txtBaltype').trigger("liszt:updated");
$('#lstDataSource').trigger("liszt:updated");
}
function fnClear()
{
	fnSubmitForm("clearBudgetGrowthRates.html","frmBudgetGrowthRates");
}
function fnCopy()
{
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1"))
		{
		document.getElementById("divMakerVerifier1").style.display='none';
		}
	fnSetProfile('<%=budgetGrowthRatesVb.getRecordIndicator() == -1 ? 0 : budgetGrowthRatesVb.getRecordIndicator()%>','Copy','<%=budgetGrowthRatesVb.isVerificationRequired()%>','<%=budgetGrowthRatesVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';		
	
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryBudgetGrowthRates.html","frmBudgetGrowthRates");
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
		queryString = $("#frmBudgetGrowthRates").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupBudgetGrowthRates.html?'+queryString,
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

function fnReview()
{
	isReviewWindowOpen=true;
	var year = '';
	var country= '';
	var baltype= '';
	var mgtline= '';
	var datasource= '';
	var visionouc= '';
	var lebook= '';
	if(document.getElementById('txtYear'))
		{
		year=document.getElementById('txtYear').value;
		}
	if(document.getElementById('lstDataSource'))
		{
		dataSource=document.getElementById('lstDataSource').value;
		}
	if(document.getElementById('txtCountry'))
		{
		country=document.getElementById('txtCountry').value;
		}
	if(document.getElementById('txtLeBook'))
		{
		leBook=document.getElementById('txtLeBook').value;
		}
	if(document.getElementById('txtBaltype'))
		{
		balType=document.getElementById('txtBaltype').value;
		}
	if(document.getElementById('txtMgtline'))
		{
		mgtLine=document.getElementById('txtMgtline').value;
		}
	if(document.getElementById('txtVisionOuc'))
		{
		visionOuc=document.getElementById('txtVisionOuc').value;
		}
	var queryString='';
	queryString=queryString+'&year='+year;
	queryString=queryString+'&dataSource='+dataSource;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&balType='+balType;
	queryString=queryString+'&mgtLine='+mgtLine;
	queryString=queryString+'&visionOuc='+visionOuc;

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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewBudgetGrowthRates.html?'+queryString,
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
function fnKeyValidate(){
	 
	var strSYear = document.getElementById("txtYear").value;
	if(!stringHasValue(strSYear)){		
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />", 'error', 'txtYear');
		return false;
	}
	if(strSYear.length != 4){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYear' javaScriptEscape='true' />", 'error', 'txtYear');
		return false;
	}
	if(parseInt(strSYear) < 1900 || parseInt(strSYear) > 2100){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertYearMustBeWithin' javaScriptEscape='true' />", 'error', 'txtYear');		
		return false;
	}		
	 
	if(document.getElementById('lstDataSource').value == "-1")
		{
		$.msgBox({
			title:"<message:message code='dataSource' javaScriptEscape='true' />",
		    content:"<message:message code='alertDataSource' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('lstDataSource').focus(); }
		});
		return false;
		}
	 
	if(!stringHasValue(document.getElementById('txtCountry').value))
		{
		$.msgBox({
			title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCountry').focus(); }
		});
		return false;
		}
	 
	if(!stringHasValue(document.getElementById('txtLeBook').value))
		{
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertLEBook' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	 
	if(document.getElementById('txtBaltype').value == "-1")
		{
		$.msgBox({
			title:"<message:message code='balType' javaScriptEscape='true' />",
		    content:"<message:message code='alertBalType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	 $('#txtBaltype').chosen().trigger("liszt:activate"); 
			    document.getElementById('txtBaltype').focus(); }
		});
		return false;
		}
	 
	if(!stringHasValue(document.getElementById('txtMgtline').value))
		{
		$.msgBox({
			title:"<message:message code='mgtLine' javaScriptEscape='true' />",
		    content:"<message:message code='alertmgtLine' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtMgtline').focus(); }
		});
		return false;
		}
	 
	if(!stringHasValue(document.getElementById('txtVisionOuc').value))
		{
		$.msgBox({
			title:"<message:message code='visionOUC' javaScriptEscape='true' />",
		    content:"<message:message code='alertvisionOuc' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtVisionOuc').focus(); }
		});
		return false;
		}
	if(document.getElementById('lstStatus').value =='-1')
	{
	document.getElementById('lstStatus').value = '0';
	$('#lstStatus').trigger("liszt:updated");
	}
return true;
}
function fnValidate(){
	var strSYear = document.getElementById("txtYear").value;
	if(!stringHasValue(strSYear)){		
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />", 'error', 'txtYear');
		return false;
	}
	if(strSYear.length != 4){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYear' javaScriptEscape='true' />", 'error', 'txtYear');
		return false;
	}
	if(parseInt(strSYear) < 1900 || parseInt(strSYear) > 2100){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertYearMustBeWithin' javaScriptEscape='true' />", 'error', 'txtYear');		
		return false;
	}
	 
	if(document.getElementById('lstDataSource').value == "-1")
		{
		$.msgBox({
			title:"<message:message code='dataSource' javaScriptEscape='true' />",
		    content:"<message:message code='alertDataSource' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('lstDataSource').focus(); }
		});
		return false;
		}
	 
	if(!stringHasValue(document.getElementById('txtCountry').value))
		{
		$.msgBox({
			title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCountry').focus(); }
		});
		return false;
		}
	 
	if(!stringHasValue(document.getElementById('txtLeBook').value))
		{
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertLEBook' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	 
	if(document.getElementById('txtBaltype').value == "-1")
		{
		$.msgBox({
			title:"<message:message code='balType' javaScriptEscape='true' />",
		    content:"<message:message code='alertBalType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	 $('#txtBaltype').chosen().trigger("liszt:activate"); 
			    document.getElementById('txtBaltype').focus(); }
		});
		return false;
		}
	 
	if(!stringHasValue(document.getElementById('txtMgtline').value))
		{
		$.msgBox({
			title:"<message:message code='mgtLine' javaScriptEscape='true' />",
		    content:"<message:message code='alertmgtLine' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtMgtline').focus(); }
		});
		return false;
		}
	 
	if(!stringHasValue(document.getElementById('txtVisionOuc').value))
		{
		$.msgBox({
			title:"<message:message code='visionOUC' javaScriptEscape='true' />",
		    content:"<message:message code='alertvisionOuc' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtVisionOuc').focus(); }
		});
		return false;
		}
	 
	if(document.getElementById('lstVisionSbu').value == "-1")
		{
		$.msgBox({
		    title:"<message:message code='visionSBU' javaScriptEscape='true' />",
		    content:"<message:message code='alertvisionSbu' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstVisionSbu').chosen().trigger("liszt:activate");   
			    document.getElementById('lstVisionSbu').focus(); }
		});
		return false;
		} 
	
	if(!stringHasValue(document.getElementById('txtCurrency').value))
		{
		$.msgBox({
		    title:"<message:message code='currency' javaScriptEscape='true' />",
		    content:"<message:message code='alertCurrency' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCurrency').focus(); }
		});
		return false;
		} 
	  
	 if(!stringHasValue(document.getElementById('txtAccountOfficer').value))
	 	{
		$.msgBox({
		    title:"<message:message code='accountOfficer' javaScriptEscape='true' />",
		    content:"<message:message code='alertaccountOfficer' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAccountOfficer').focus(); }
		});
		return false;
		} 
	
	/* if(!stringHasValue(document.getElementById('txtPYDecBal').value))
		{
		$.msgBox({
		    title:"<message:message code='PyDecBal' javaScriptEscape='true' />",
		    content:"<message:message code='alertPyDecBal' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtPYDecBal').focus(); }
		});
		return false;
		} */ 
	
/* 	if(document.getElementById('lstPillar3').value == "-1")
	{
	$.msgBox({
	    title:"<message:message code='pillar' javaScriptEscape='true' />",
	    content:"<message:message code='alertPillars3' javaScriptEscape='true' />",
	    type:"error",
	    afterClose: function() { 
	    	$('#lstPillar3').chosen().trigger("liszt:activate");
		    document.getElementById('lstPillar3').focus(); }
	});
	return false;
	}  */
	
	if(!stringHasValue(document.getElementById('txtgrowthRate01').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate1' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate1' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	tabs.setActiveTab(0);
			    	document.getElementById('txtgrowthRate01').focus(); }
			});
			return false;
			}
	}
		
	if(!stringHasValue(document.getElementById('txtgrowthRate02').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate2' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	tabs.setActiveTab(0);
			    document.getElementById('txtgrowthRate02').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtgrowthRate03').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate3' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(0); 
			    document.getElementById('txtgrowthRate03').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtgrowthRate04').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate4' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	tabs.setActiveTab(0);
			    document.getElementById('txtgrowthRate04').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtgrowthRate05').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate5' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate5' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	tabs.setActiveTab(0);
			    document.getElementById('txtgrowthRate05').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtgrowthRate06').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate6' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate6' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	tabs.setActiveTab(0);
			    document.getElementById('txtgrowthRate06').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtgrowthRate07').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate7' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate7' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	tabs.setActiveTab(0);
			    document.getElementById('txtgrowthRate07').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtgrowthRate08').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate8' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate8' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	tabs.setActiveTab(0);
			    document.getElementById('txtgrowthRate08').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtgrowthRate09').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate9' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate9' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(0); 
			    document.getElementById('txtgrowthRate09').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtgrowthRate10').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate10' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate10' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(0); 
			    document.getElementById('txtgrowthRate10').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtgrowthRate11').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate11' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate11' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(0); 
			    document.getElementById('txtgrowthRate11').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		if(!stringHasValue(document.getElementById('txtfixedAmount01').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount02').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount03').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount04').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount05').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount06').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount07').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount08').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount09').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount10').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount11').value)&&
				!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		$.msgBox({
		    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate12' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='growth' javaScriptEscape='true' /> <message:message code='rate12' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(0); 
			    document.getElementById('txtgrowthRate12').focus(); }
		});
		return false;
		}
	}
	
	if(!stringHasValue(document.getElementById('txtprofitRate01').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate1' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
				tabs.setActiveTab(1);
			    document.getElementById('txtprofitRate01').focus();
			     }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate02').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate2' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(1); 
			    document.getElementById('txtprofitRate02').focus(); 
			    }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate03').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate3' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(1); 
			    document.getElementById('txtprofitRate03').focus(); 
			    }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate04').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate4' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(1); 
			    document.getElementById('txtprofitRate04').focus(); 
			    }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate05').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate5' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate5' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(1); 
			    document.getElementById('txtprofitRate05').focus(); 
			    }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate06').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate6' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate6' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(1); 
			    document.getElementById('txtprofitRate06').focus(); 
			    }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate07').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate7' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate7' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(1); 
			    document.getElementById('txtprofitRate07').focus(); 
			    }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate08').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate8' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate8' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(1); 
			    document.getElementById('txtprofitRate08').focus(); 
			    }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate09').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate9' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate9' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	tabs.setActiveTab(1); 
			    document.getElementById('txtprofitRate09').focus(); 
			    }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate10').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate10' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate10' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(1);document.getElementById('txtprofitRate10').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate11').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate11' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate11' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(1);document.getElementById('txtprofitRate11').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtprofitRate12').value)){
		if(stringHasValue(document.getElementById('txtprofitRate01').value)||
				stringHasValue(document.getElementById('txtprofitRate02').value)||
				stringHasValue(document.getElementById('txtprofitRate03').value)||
				stringHasValue(document.getElementById('txtprofitRate04').value)||
				stringHasValue(document.getElementById('txtprofitRate05').value)||
				stringHasValue(document.getElementById('txtprofitRate06').value)||
				stringHasValue(document.getElementById('txtprofitRate07').value)||
				stringHasValue(document.getElementById('txtprofitRate08').value)||
				stringHasValue(document.getElementById('txtprofitRate09').value)||
				stringHasValue(document.getElementById('txtprofitRate10').value)||
				stringHasValue(document.getElementById('txtprofitRate11').value)||
				stringHasValue(document.getElementById('txtprofitRate12').value)){
		$.msgBox({
		    title:"<message:message code='profit' javaScriptEscape='true' /> <message:message code='rate12' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='profit' javaScriptEscape='true' /> <message:message code='rate12' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(1);document.getElementById('txtprofitRate12').focus(); }
		});
		return false;
		}
	}

	if(stringHasValue(document.getElementById('txtprofitRate01').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate02').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate03').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate04').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate05').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate06').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate07').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate08').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate09').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate10').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate11').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}
	if(stringHasValue(document.getElementById('txtprofitRate12').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)||
				!stringHasValue(document.getElementById('txtgrowthRate02').value)||
				!stringHasValue(document.getElementById('txtgrowthRate03').value)||
				!stringHasValue(document.getElementById('txtgrowthRate04').value)||
				!stringHasValue(document.getElementById('txtgrowthRate05').value)||
				!stringHasValue(document.getElementById('txtgrowthRate06').value)||
				!stringHasValue(document.getElementById('txtgrowthRate07').value)||
				!stringHasValue(document.getElementById('txtgrowthRate08').value)||
				!stringHasValue(document.getElementById('txtgrowthRate09').value)||
				!stringHasValue(document.getElementById('txtgrowthRate10').value)||
				!stringHasValue(document.getElementById('txtgrowthRate11').value)||
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='growth' javaScriptEscape='true' /> <message:message code='rate' javaScriptEscape='true' />",
			    content:"<message:message code='alertYouAreSupposedToEnterProfitRateAlongWithGrowthRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    	tabs.setActiveTab(0); 
				    /* document.getElementById('txtgrowthRate01').focus(); */ }
			});
		return false;
		}
	}

	if(!stringHasValue(document.getElementById('txtfixedAmount01').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate1' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount01').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount02').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate2' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount02').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount03').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate3' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount03').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount04').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate4' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount04').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount05').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate5' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate5' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount05').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount06').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate6' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate6' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount06').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount07').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate7' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate7' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount07').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount08').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate8' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate8' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount08').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount09').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate9' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate9' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount09').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount10').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate10' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate10' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount10').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount11').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate11' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate11' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount11').focus(); }
		});
		return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtfixedAmount12').value)){
		if(!stringHasValue(document.getElementById('txtgrowthRate01').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate02').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate03').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate04').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate05').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate06').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate07').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate08').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate09').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate10').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate11').value)&&
				!stringHasValue(document.getElementById('txtgrowthRate12').value)){
		$.msgBox({
		    title:"<message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate12' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='fixedaccount' javaScriptEscape='true' /> <message:message code='rate12' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount12').focus(); }
		});
		return false;
		}
	}  

	if(stringHasValue(document.getElementById('txtfixedAmount01').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount01').focus(); }
			});
			return false;
			}
		}
	if(stringHasValue(document.getElementById('txtfixedAmount02').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount02').focus(); }
			});
			return false;
			}
		} 
	if(stringHasValue(document.getElementById('txtfixedAmount03').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount03').focus(); }
			});
			return false;
			}
		} 
	if(stringHasValue(document.getElementById('txtfixedAmount04').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount04').focus(); }
			});
			return false;
			}
		} 
	if(stringHasValue(document.getElementById('txtfixedAmount05').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount05').focus(); }
			});
			return false;
			}
		} 
	if(stringHasValue(document.getElementById('txtfixedAmount06').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount06').focus(); }
			});
			return false;
			}
		} 
	if(stringHasValue(document.getElementById('txtfixedAmount07').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount07').focus(); }
			});
			return false;
			}
		} 
	if(stringHasValue(document.getElementById('txtfixedAmount08').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount08').focus(); }
			});
			return false;
			}
		} 
	if(stringHasValue(document.getElementById('txtfixedAmount09').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount09').focus(); }
			});
			return false;
			}
		} 
	if(stringHasValue(document.getElementById('txtfixedAmount10').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount10').focus(); }
			});
			return false;
			}
		} 
	if(stringHasValue(document.getElementById('txtfixedAmount11').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount11').focus(); }
			});
			return false;
			}
		} 
	if(stringHasValue(document.getElementById('txtfixedAmount12').value)){
		if(stringHasValue(document.getElementById('txtgrowthRate01').value)||
				stringHasValue(document.getElementById('txtgrowthRate02').value)||
				stringHasValue(document.getElementById('txtgrowthRate03').value)||
				stringHasValue(document.getElementById('txtgrowthRate04').value)||
				stringHasValue(document.getElementById('txtgrowthRate05').value)||
				stringHasValue(document.getElementById('txtgrowthRate06').value)||
				stringHasValue(document.getElementById('txtgrowthRate07').value)||
				stringHasValue(document.getElementById('txtgrowthRate08').value)||
				stringHasValue(document.getElementById('txtgrowthRate09').value)||
				stringHasValue(document.getElementById('txtgrowthRate10').value)||
				stringHasValue(document.getElementById('txtgrowthRate11').value)||
				stringHasValue(document.getElementById('txtgrowthRate12').value)){
			$.msgBox({
			    title:"<message:message code='fixedaccount' javaScriptEscape='true' />",
			    content:"<message:message code='alertAllowedToEnterEitherGrowthRatesOrFixedAmount' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { tabs.setActiveTab(2);document.getElementById('txtfixedAmount12').focus(); }
			});
			return false;
			}
		}
			
	if(document.getElementById('lstStatus').value =='-1')
		{
		document.getElementById('lstStatus').value = '0';
		$('#lstStatus').trigger("liszt:updated");
		}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    $('#lstStatus').chosen().trigger("liszt:activate"); 
			    document.getElementById('lstStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addBudgetGrowthRates.html","frmBudgetGrowthRates");
	}
}
function fnModify()
{
	if(fnValidate()&&fnKeyValidate())
		{
		if(dbStatus == 9 && document.getElementById('lstStatus').value == 9)
			{
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() 
			    { 
			    $('#lstStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStatus').focus(); 
			    }
			});			
			return false;
			}
		if(document.getElementById('lstRecordIndicator').value == 3)
			{
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() 
			    { 
			    $('#lstStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStatus').focus(); 
			    }
			});
			return false;
			}
		if(document.getElementById('lstStatus').value == 9)
			{
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() 
			    { 
			    $('#lstStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStatus').focus(); 
			    }
			});
			return false;
			}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstStatus').value == 0)))
			{
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() 
			    { 
			    $('#lstStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStatus').focus(); 
			    }
			});
			return false;
			}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstStatus').selectedItem && (document.getElementById('lstStatus').value == 1 
						|| document.getElementById('lstStatus').value == 9 || document.getElementById('lstStatus').value == 2))
			{
			document.getElementById('lstStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() 
			    { 
			    $('#lstStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStatus').focus(); 
			    }
			});
			return false;
			}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstStatus').value != 0)
			{
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() 
			    { 
			    $('#lstStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStatus').focus(); 
			    }
			});
			return false;
			}
		fnSubmitForm("modifyBudgetGrowthRates.html","frmBudgetGrowthRates");
	}
}
function fnDelete()
{
	if(fnKeyValidate())
		{
		if (dbStatus == 9)
			{
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
			}
		fnSubmitForm("deleteBudgetGrowthRates.html","frmBudgetGrowthRates");
		}
}
function fnApprove()
{
	if(fnKeyValidate())
		{
		fnSubmitForm("approveBudgetGrowthRates.html","frmBudgetGrowthRates");
		}
}
function fnReject()
{
	if(fnKeyValidate())
		{
		fnSubmitForm("rejectBudgetGrowthRates.html","frmBudgetGrowthRates");
		}
}
function fnMgtLinesLocal(txtMgtline, txtMgtLineDesc, txtMgtLineLevel,title){
	if(document.getElementById('txtBaltype').value == "-1")
	{
			$.msgBox({
				title:"<message:message code='balType' javaScriptEscape='true' />",
			    content:"<message:message code='alertBalType' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			     	$('#txtBaltype').chosen().trigger("liszt:activate");
					document.getElementById('txtBaltype').focus(); 
				}
			});
			return false;
	}
	if(document.getElementById('txtBaltype').value == '1')
		 txtMgtLineLevel = '3';
	else  
		txtMgtLineLevel = '2';
	var mgtLine = document.getElementById(txtMgtline).value;
	var query = "SELECT MGT_LINE, MGT_LINE_DESCRIPTION AS DESCRIPTION FROM MGT_LINES WHERE MGT_STATUS = 0";
	if(stringHasValue(txtMgtLineLevel)){
		query =  query+" AND MGT_LINE_LEVEL = "+txtMgtLineLevel;
	}
	if(stringHasValue(mgtLine)){
		query =  query+" AND MGT_LINE LIKE ___"+mgtLine+"---! ";
	}
	query = query + " ORDER BY MGT_LINE";
	fnQueryString(txtMgtline, '', txtMgtLineDesc, "<message:message code='mgtLine'/>", "<message:message code='description'/>", '', title, query, 2,"MGT_LINE_DESCRIPTION");	
}
function fnSubmitVT()
{
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryBudgetGrowthRates.html","frmBudgetGrowthRates");
}
function fnProduct(){
	if(!stringHasValue(document.getElementById('txtProduct').value)){
		document.getElementById('txtProductDesc').value = "";	
	}
}
function fnClearAccountOfficers(){
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
		document.getElementById('txtAccountOfficerName').value = "";	
	}
}
var tabs;

$(document).ready(function(){
	     tabs = new Ext.TabPanel({
         renderTo: 'TabsContainer',
         width:'100%',
         activeTab: 0,
         margin:'10 0 0 10',
         frame:true,
         defaults:{autoHeight: true},
         items:[
             {contentEl:'growthrates', title: '<message:message code="growthrates"/>',id:'tab1'},
             {contentEl:'profitrates', title: '<message:message code="profitrates"/>',id:'tab2'},
             {contentEl:'fixedaccount', title: '<message:message code="fixedaccount"/>',id:'tab3'}
         	   ]
     });
	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0)
	{
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);
});
/* function changeBalType(){
	if($('#txtBaltype').val() == '-1')){
	}
} */

 $('#txtBaltype').on( "change", function() {
	$('#txtMgtline').val("");
	$('#txtMgtLineDesc').val("");
	$('#txtMrlLine').val("");
});  
</script>
<div id="mainDiv">
	<form action="post" name="frmBudgetGrowthRates" id="frmBudgetGrowthRates">
		<input type="hidden" id="popup" name="popup" /> 
		<input type="hidden" id="idPreviousActionType" name="previousActionType" /> 
		<input type="hidden" name="dateCreation" value="<%=budgetGrowthRatesVb.getDateCreation()%>" /> 
		<input type="hidden" name="dateLastModified" value="<%=budgetGrowthRatesVb.getDateLastModified()%>" />
		<input type="hidden" name="mrlLine" id ="txtMrlLine" value="<%=budgetGrowthRatesVb.getMrlLine()%>" />
		<input type="hidden" name="maker" value="<%=budgetGrowthRatesVb.getMaker()%>" />
		<input type="hidden" name="verifier" value="<%=budgetGrowthRatesVb.getVerifier()%>" />
		
		<table border="0" id="tableID" width="100%" cellpadding="0" cellspacing="1">
			<tr>
				<td nowrap style="width:8%"><message:message code="recordIndicator" /></td>
				<td>
					<select name="recordIndicator" id="lstRecordIndicator" style="width: 317px;" class='chosen-select'>
						<option name="recordIndicator" value="-1"><message:message code="select" /></option>
						<%
							for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++) 
							{
								vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
								if (budgetGrowthRatesVb.getRecordIndicator() == vObjNumTab.getNumSubTab()) 
								{
						%>
						<option name="recordIndicator" Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
								} 
								else 
								{
						%>
						<option name="recordIndicator" value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
								}
							}
						%>
					</select>
				</td>
				<td nowrap style="width:8%"><message:message code="status" /></td>
				<td>
					<select name="budgetRateStatus" id="lstStatus"
					style="width: 317px;" class='chosen-select'>
						<option name="budgetRateStatus" value="-1"><message:message code="select" /></option>
						<%
							for (Ctr = 0; Ctr < statusArrayList.size(); Ctr++) 
							{
								vObjNumTab = (NumSubTabVb) statusArrayList.get(Ctr);
								if (budgetGrowthRatesVb.getBudgetRateStatus() == vObjNumTab.getNumSubTab()) 
								{
						%>
						<option name="budgetRateStatus" Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
								} 
								else 
								{
						%>
						<option name="budgetRateStatus" value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
								}
							}
						%>
					  </select>
				</td>
			</tr>
			<tr>
				<td id="tdID" nowrap style="width:8%"><message:message code="year" />&nbsp;<font color="#FF0000">*</font></td>
				<td id="tdID">
					<input class=" x-form-text x-form-field" type="text"
					id="txtYear" name="year" size="4" maxlength="4"
					onkeypress="return blockNonNumbers(this, event, false, false);"
					onKeyUp="blockNonNumbers(this, event, false, false);"
					style="text-align: right; width: 308px"
					value="<%=defaultYear%>">
				</td>
				<td id="tdID" nowrap style="width:8%"><message:message code="dataSource" />&nbsp;<font
					color="#FF0000">*</font></td>
				<td id="tdID">
					<select class="chosen-select" name="dataSource" 
					id="lstDataSource" style="width: 317px;">
						<%
							for (Ctr = 0; Ctr < dataSourceAL.size(); Ctr++) 
							{
								vObjAlphaTab = (AlphaSubTabVb) dataSourceAL.get(Ctr);
								if (budgetGrowthRatesVb.getDataSource() == vObjAlphaTab.getAlphaSubTab()) 
								{
						%>
						<option name="dataSource" Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">
							<%=vObjAlphaTab.getDescription().trim()%></option>
						<%
								} 
								else 
								{
						%>
						<option name="dataSource" value="<%=vObjAlphaTab.getAlphaSubTab()%>">
							<%=vObjAlphaTab.getDescription().trim()%></option>
						<%
								}
							}
						%>
					</select>
				</td>
			</tr>
			<tr>
				<td id="tdID" nowrap style="width: 8%"><message:message code="country" />&nbsp;<span style="color: red;">*</span></td>
				<td id="tdID" nowrap style="width: 28%">
					<input type="text"
					style="width: 308px; text-transform: uppercase" autocomplete="off"
					size="25" onblur="fnEnterOnlyAlpha(event, this);"
					onkeyup="return fnEnterOnlyAlpha(event,this);"
					onkeypress="return fnEnterOnlyAlpha(event,this);" maxlength="2"
					value="<%=defaultCountry%>"
					id="txtCountry"
					name="country" class=" x-form-text x-form-field"> 
					<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg"
					onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
				</td>
				<td  id="tdID" nowrap style="width:8%"><message:message code="leBook" />&nbsp;<span style="color: red;">*</span></td>
				<td id="tdID" nowrap style="width: 28%">
					<input type="text"
					style="width: 308px; text-transform: uppercase ;text-align: right" autocomplete="off"
					size="25"
					onkeypress="return blockNonNumbers(this, event, false, false);"
					onKeyUp="blockNonNumbers(this, event, false, false);" maxlength="2"
					value="<%=defaultLEBook%>" id="txtLeBook"
					name="leBook" class=" x-form-text x-form-field">
					<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg"
					onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
				</td>
			</tr>
			<tr>
				<td id="tdID" style="width:8%"><message:message code="balType" />&nbsp;<span style="color: red;">*</span></td>
				<td id="tdID">
					<select class="chosen-select" name="balType" id="txtBaltype" style="width:317px;" maxlength="4" >
						<option name="balType" value="-1"><message:message code="select" /></option>
						<%
							for (NumSubTabVb numSubTabVb : balTypeAL) {
								if (budgetGrowthRatesVb.getBalType() == numSubTabVb.getNumSubTab()) {
						%>
						<option name="balType" Selected value="<%=numSubTabVb.getNumSubTab()%>"><%=numSubTabVb.getDescription().trim()%></option>
						<%
							} else {
						%>
						<option name="balType" value="<%=numSubTabVb.getNumSubTab()%>"><%=numSubTabVb.getDescription().trim()%></option>
						<%
							}
							}
						%>
					</select>
				</td>
			</tr>
			<tr>
				<td id="tdID" style="width:8%"><message:message code="mgtLine" />&nbsp;<span style="color: red;">*</span></td>
				<td id="tdID" style="width: 28%">
					<input class=" x-form-text x-form-field" type="text"  autocomplete="off" 
					name="mgtLine" style="width: 308px; text-transform: uppercase" 
					maxlength="7" id="txtMgtline" value="<%=budgetGrowthRatesVb.getMgtLine() %>" 
					onkeyup="return fnEnterAlphaNumber(event, this);" 
					onkeypress="return fnEnterAlphaNumber(event, this);" 
					onBlur="fnEnterAlphaNumber(event, this);">
					<img src="resources/themes/images/nav_screen_23.png" id='imgMgtline' class="magimg"
					onclick="fnMgtLinesLocal('txtMgtline','txtMgtLineDesc','','<message:message code='mgtLine' />')" />
				</td>
				<td id="tdID"><message:message code="mgtDesc" /></td>
				<td id="tdID">
					<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="mrlLineDesc" style="width: 308px;text-align: left;padding-right:4px"
					id="txtMgtLineDesc" value="<%=budgetGrowthRatesVb.getMrlLineDesc() %> " readonly="readonly">
				</td>	
			</tr>
			<tr>
				<td id="tdID" style="width:8%"><message:message code="visionOUC" />&nbsp;<span style="color: red;">*</span></td>
				<td id="tdID" style="width: 28%">
					<input class=" x-form-text x-form-field" type="text"  autocomplete="off" 
					name="visionOuc" style="width: 308px; text-transform: uppercase" 
					maxlength="10" id="txtVisionOuc" value="<%=budgetGrowthRatesVb.getVisionOuc()%>" 
					onkeyup="return fnEnterAlphaNumber(event, this);" 
					onkeypress="return fnEnterAlphaNumber(event, this);" 
					onBlur="fnEnterAlphaNumber(event, this);">
					<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' 
					onclick="fnVisionOuc('txtVisionOuc', 'txtVisionOUCDescription', 'txtCountry', 'txtLeBook', '<message:message code='visionOUC' />')"/>
				</td>
				<td id="tdID"><message:message code="voucdescription" /></td>
				<td id="tdID">
					<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOucDesc" style="width: 308px;text-align: left;padding-right:4px"
					id="txtVisionOUCDescription" value="<%=budgetGrowthRatesVb.getVisionOucDesc() %>" readonly="readonly">
				</td>
			</tr>
			<tr>
				<td id="tdID" style="width:8%"><message:message code="visionSBU" /></td>
				<td id="tdID">
				<select class="chosen-select" name="visionSbu" id="lstVisionSbu" style="width:317px;" maxlength="10">
				<option name="visionSbu" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < visionSbuAL.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) visionSbuAL.get(Ctr);
					if (budgetGrowthRatesVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
				</td>
				<td id="tdID" style="width:8%"><message:message code="currency" /></td>
				<td nowrap id="tdID"><input class=" x-form-text x-form-field" type="text" autocomplete="off" name="currency"
					style="width: 308px; text-transform: uppercase" 
					maxlength="3"
					id="txtCurrency" value="<%=budgetGrowthRatesVb.getCurrency() %>"
					onkeyup="return fnEnterOnlyAlpha(event,this);"
					onkeypress="return fnEnterOnlyAlpha(event,this);"> 
					<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" id='imgCurrency'
					onclick="fnCurrency('txtCurrency','','<message:message code='currency' />')" />
				</td>
			</tr>
			<tr>
				<td id="tdID" nowrap style="width:8%"><message:message code="accountOfficer" /></td>
				<td id="tdID" nowrap style="width: 28%">
					<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="accountOfficer"  
					  style="width: 308px;"
					  maxlength="15"
					  id="txtAccountOfficer" value="<%=budgetGrowthRatesVb.getAccountOfficer()%>"
					  onkeypress="fnEnterAlphaNumber(event, this);fnClearAccountOfficers()"  
					  onblur="fnEnterAlphaNumber(event, this);">
					 <img src="images/nav_screen_23.png" class="magimg" id='imgtxtAccountOfficer' 
					 onclick="fnAccountOfficer('txtAccountOfficer', 'txtAccountOfficerName','txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')"/>
				</td>
				<td nowrap id="tdID" style="width:8%"><message:message code="name" /></td>
				<td id="tdID">
					<input type="text" style="width: 308px;"
					autocomplete="off" readonly="readonly" size="25" maxlength="45"
					<%if("Clear".equalsIgnoreCase(actionType)){%> value = "<%=budgetGrowthRatesVb.getName() %>" 
					<%}else{%>
					value="<%=accountOfficerName%>" <%}%> id="txtAccountOfficerName" name="name" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr> 
				<td id="tdID" nowrap style="width:8%"><message:message code="product" /></td>
				<td id="tdID" style="width: 28%">
					<input class=" x-form-text x-form-field" type="text" style="width: 308px;text-transform: uppercase" autocomplete="off" size="8" 
					onblur="fnEnterAlphaNumber(event, this);fnProduct()" 
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
					maxlength="8" value="<%=budgetGrowthRatesVb.getProduct()%>" id="txtProduct" name="product" class=" x-form-text x-form-field"/>
					<img src="images/nav_screen_23.png" class="magimg" id='imgtxtProduct'
					onclick="fnProducts('txtProduct', 'txtProductDesc','<message:message code='product' />','0')" />

				</td>
				<td nowrap id="tdID" style="width:8%"><message:message code="ProductDesc" /></td>
				<td id="tdID">
					<input type="text" style="width: 308px;"
					autocomplete="off" readonly="readonly" size="25" maxlength="45"
					value="<%=budgetGrowthRatesVb.getProductDesc()%>" 
					id="txtProductDesc" name="productDesc" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID" style="width:8%"><message:message code="PyDecBal" /></td>
				<td id="tdID"><input type="text" style="width: 308px;text-align: right"
					autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
					onKeyPress="return blockNonNumbers(this, event, true, false);" 
					onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
					onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
					value="<%=budgetGrowthRatesVb.getPyDecBal() %>" id="txtPYDecBal"
					name="pyDecBal" class=" x-form-text x-form-field">
				</td>
				<%-- <td id="tdID" nowrap style="width:8%"><message:message code="pillar" />	</td>
				<td id="tdID">
					<select class="chosen-select" name="pillars3" id="lstPillar3" style="width:317px;">
						<option name="pillars3" value="-1"><message:message code="select" /></option>
						<%for (Ctr = 0; Ctr < pillar3AL.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) pillar3AL.get(Ctr);
							if (budgetGrowthRatesVb.getpillars3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option name="pillars3" Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
							<option name="pillars3" value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td> --%>
			</tr>
			</table>
			<br>
<div id="TabsContainer">
	<div id="growthrates" class="x-hide-display" style="width: 100%">
		<table border="0"  id="tableID"  width="95%" cellpadding="0" cellspacing="1" style="padding-bottom: 10px">
		<tbody>
		<tr>
			<td nowrap id="tdID"><message:message code="rate1" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate01()==null ? "" : budgetGrowthRatesVb.getGrowthRate01()%>"
			id="txtgrowthRate01" name="growthRate01"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate2" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate02()==null ? "" : budgetGrowthRatesVb.getGrowthRate02()%>"
			id="txtgrowthRate02" name="growthRate02"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="rate3" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate03()==null ? "" : budgetGrowthRatesVb.getGrowthRate03()%>"
			id="txtgrowthRate03" name="growthRate03"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate4" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate04()==null ? "" : budgetGrowthRatesVb.getGrowthRate04()%>"
			id="txtgrowthRate04" name="growthRate04"
			class=" x-form-text x-form-field">
			</td>
		</tr>	
		<tr>
			<td nowrap id="tdID"><message:message code="rate5" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate05()==null ? "" : budgetGrowthRatesVb.getGrowthRate05()%>"
			id="txtgrowthRate05" name="growthRate05"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate6" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate06()==null ? "" : budgetGrowthRatesVb.getGrowthRate06()%>"
			id="txtgrowthRate06" name="growthRate06"
			class=" x-form-text x-form-field">
			</td>
		</tr>	
		<tr>
			<td nowrap id="tdID"><message:message code="rate7" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate07()==null ? "" : budgetGrowthRatesVb.getGrowthRate07()%>"
			id="txtgrowthRate07" name="growthRate07"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate8" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate08()==null ? "" : budgetGrowthRatesVb.getGrowthRate08()%>"
			id="txtgrowthRate08" name="growthRate08"
			class=" x-form-text x-form-field">
			</td>
		</tr>	
		<tr>
			<td nowrap id="tdID"><message:message code="rate9" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate09()==null ? "" : budgetGrowthRatesVb.getGrowthRate09()%>"
			id="txtgrowthRate09" name="growthRate09"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate10" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate10()==null ? "" : budgetGrowthRatesVb.getGrowthRate10()%>"
			id="txtgrowthRate10" name="growthRate10"
			class=" x-form-text x-form-field">
			</td>
		</tr>	
		<tr>
			<td nowrap id="tdID"><message:message code="rate11" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate11()==null ? "" : budgetGrowthRatesVb.getGrowthRate11()%>"
			id="txtgrowthRate11" name="growthRate11"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate12" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getGrowthRate12()==null ? "" : budgetGrowthRatesVb.getGrowthRate12()%>"
			id="txtgrowthRate12" name="growthRate12"
			class=" x-form-text x-form-field">
			</td>
		</tr>	
		</tbody>
		</table>
	</div>
	<div id="profitrates" class="x-hide-display">
	<table border="0"  id="tableID"  width="95%" cellpadding="0" cellspacing="1" style="padding-bottom: 10px">
		<tbody>
		<tr>
			<td nowrap id="tdID"><message:message code="rate1" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate01()==null ? "" : budgetGrowthRatesVb.getProfitRate01() %>"
			id="txtprofitRate01" name="profitRate01"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate2" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate02()==null ? "" : budgetGrowthRatesVb.getProfitRate02() %>"
			id="txtprofitRate02" name="profitRate02"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="rate3" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate03()==null ? "" : budgetGrowthRatesVb.getProfitRate03() %>"
			id="txtprofitRate03" name="profitRate03"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate4" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate04()==null ? "" : budgetGrowthRatesVb.getProfitRate04() %>"
			id="txtprofitRate04" name="profitRate04"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="rate5" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate05()==null ? "" : budgetGrowthRatesVb.getProfitRate05() %>"
			id="txtprofitRate05" name="profitRate05"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate6" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate06()==null ? "" : budgetGrowthRatesVb.getProfitRate06() %>"
			id="txtprofitRate06" name="profitRate06"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="rate7" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate07()==null ? "" : budgetGrowthRatesVb.getProfitRate07() %>"
			id="txtprofitRate07" name="profitRate07"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate8" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate08()==null ? "" : budgetGrowthRatesVb.getProfitRate08() %>"
			id="txtprofitRate08" name="profitRate08"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="rate9" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate09()==null ? "" : budgetGrowthRatesVb.getProfitRate09() %>"
			id="txtprofitRate09" name="profitRate09"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate10" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate10()==null ? "" : budgetGrowthRatesVb.getProfitRate10() %>"
			id="txtprofitRate10" name="profitRate10"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="rate11" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate11()==null ? "" : budgetGrowthRatesVb.getProfitRate11() %>"
			id="txtprofitRate11" name="profitRate11"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="rate12" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="12" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			onKeyUp="extractNumber(this,4,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getProfitRate12()==null ? "" : budgetGrowthRatesVb.getProfitRate12() %>"
			id="txtprofitRate12" name="profitRate12"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		</tbody>
		</table>
	</div>
	<div id="fixedaccount" class="x-hide-display">
		<table border="0"  id="tableID"  width="95%" cellpadding="0" cellspacing="1" style="padding-bottom: 10px">
		<tbody>
		<tr>
			<td nowrap id="tdID"><message:message code="january" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount01()==null ? "" : budgetGrowthRatesVb.getFixedAmount01() %>"
			id="txtfixedAmount01" name="fixedAmount01"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="february" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount02()==null ? "" : budgetGrowthRatesVb.getFixedAmount02() %>"
			id="txtfixedAmount02" name="fixedAmount02"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="march" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount03()==null ? "" : budgetGrowthRatesVb.getFixedAmount03() %>"
			id="txtfixedAmount03" name="fixedAmount03"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="april" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount04()==null ? "" : budgetGrowthRatesVb.getFixedAmount04() %>"
			id="txtfixedAmount04" name="fixedAmount04"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="may" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount05()==null ? "" : budgetGrowthRatesVb.getFixedAmount05() %>"
			id="txtfixedAmount05" name="fixedAmount05"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="june" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount06()==null ? "" : budgetGrowthRatesVb.getFixedAmount06() %>"
			id="txtfixedAmount06" name="fixedAmount06"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="july" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount07()==null ? "" : budgetGrowthRatesVb.getFixedAmount07() %>"
			id="txtfixedAmount07" name="fixedAmount07"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="august" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount08()==null ? "" : budgetGrowthRatesVb.getFixedAmount08() %>"
			id="txtfixedAmount08" name="fixedAmount08"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="september" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount09()==null ? "" : budgetGrowthRatesVb.getFixedAmount09() %>"
			id="txtfixedAmount09" name="fixedAmount09"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="october" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount10()==null ? "" : budgetGrowthRatesVb.getFixedAmount10() %>"
			id="txtfixedAmount10" name="fixedAmount10"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="november" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount11()==null ? "" : budgetGrowthRatesVb.getFixedAmount11() %>"
			id="txtfixedAmount11" name="fixedAmount11"
			class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="december" /></td>
			<td id="tdID"><input type="text" style="width: 308px;text-align: right"
			autocomplete="off" size="25" maxlength="24" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" 
			onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" 
			onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)"
			value="<%=budgetGrowthRatesVb.getFixedAmount12()==null ? "" : budgetGrowthRatesVb.getFixedAmount12() %>"
			id="txtfixedAmount12" name="fixedAmount12"
			class=" x-form-text x-form-field">
			</td>
		</tr>
		</tbody>
		</table>
	</div>
</div>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(budgetGrowthRatesVb.getPreviousActionType())? budgetGrowthRatesVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmBudgetGrowthRates.elements.length;
				for (i=0;i<limit;i++) {
					document.frmBudgetGrowthRates.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType) && ("F".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
	});
	fnUpdateRestrication();
	document.getElementById('idPreviousActionType').value = actionType;
	</script>
</form>
</div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
	<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (budgetGrowthRatesVb.getMaker() != 0){%> <%=budgetGrowthRatesVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=budgetGrowthRatesVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (budgetGrowthRatesVb.getMaker() != 0){%> <%=budgetGrowthRatesVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=budgetGrowthRatesVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=budgetGrowthRatesVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=budgetGrowthRatesVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (budgetGrowthRatesVb.getVerifier() != 0){%> <%=budgetGrowthRatesVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=budgetGrowthRatesVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (budgetGrowthRatesVb.getVerifier() != 0){%> <%=budgetGrowthRatesVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=budgetGrowthRatesVb.getVerifierName()%> "/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=budgetGrowthRatesVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=budgetGrowthRatesVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>

<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="budgetGrowthRatesQuery"/></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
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
  <style>
  ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
}
.ext-el-mask{
	background-color:transparent;
}
.x-tab-panel-header{
border:none !important;
}
  </style>
  
 