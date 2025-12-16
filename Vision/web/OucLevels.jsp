<%@page import="org.apache.activemq.kaha.MapContainer"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="java.util.Map"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.OucLevelsVb "%>
<%@page import="com.vision.vb.FinDlyAuditVb"%>
<%@page import="com.vision.vb.OucLevelVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.ProfileData"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
     int intRecCount        = 0;
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	Map map = null;	
  	String strVerifierName    = "";
  	VisionUsersVb visionUserVb = new VisionUsersVb();

	ExceptionCode exceptionCode = null;
	OucLevelsVb  oucLevelsVb  = null;
	OucLevelVb oucLevelVb= null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList oucLevelStatusAC= null;
	ArrayList recordTypeAC= null;
	
	
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
    OucLevelsVb oucLevel01Vb = new OucLevelsVb();
	 OucLevelsVb oucLevel02Vb = new OucLevelsVb();
	 OucLevelsVb oucLevel03Vb = new OucLevelsVb();
	 OucLevelsVb oucLevel04Vb = new OucLevelsVb();
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			oucLevelStatusAC = (ArrayList) list.get(0);
			recordTypeAC = (ArrayList) list.get(1);
			
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		oucLevelsVb  = new OucLevelsVb ();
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
		oucLevelsVb  = (OucLevelsVb )exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		
				
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		oucLevelsVb= (OucLevelsVb )exceptionCode.getOtherInfo();
		map = (HashMap)exceptionCode.getResponse();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script>
var dbStatusLevel1 = '<%=oucLevelsVb.getOucLevel01Vb().getDbStatus()%>';
var dbStatusLevel2 = '<%=oucLevelsVb.getOucLevel02Vb().getDbStatus()%>';
var dbStatusLevel3 = '<%=oucLevelsVb.getOucLevel03Vb().getDbStatus()%>';
var dbStatusLevel4 = '<%=oucLevelsVb.getOucLevel04Vb().getDbStatus()%>';
var verificationReq= '<%=oucLevelsVb .isVerificationRequired()%>'; 
actionType = '<%=actionType%>';
actionSeverity = 'S';
var dateCreation = '<%=oucLevelsVb.getDateCreation()%>';

var recordIndicator1 = '<%=oucLevelsVb.getOucLevel01Vb().getRecordIndicator()%>';
var recordIndicator2 = '<%=oucLevelsVb.getOucLevel02Vb().getRecordIndicator()%>';
var recordIndicator3 = '<%=oucLevelsVb.getOucLevel03Vb().getRecordIndicator()%>';
var recordIndicator4 = '<%=oucLevelsVb.getOucLevel04Vb().getRecordIndicator()%>';
var pVerify = '<%=oucLevelsVb.getVerifier()%>';
var maker1='<%=oucLevelsVb.getOucLevel01Vb().getMaker()%>';
var maker2='<%=oucLevelsVb.getOucLevel02Vb().getMaker()%>';
var maker3='<%=oucLevelsVb.getOucLevel03Vb().getMaker()%>';
var maker4='<%=oucLevelsVb.getOucLevel04Vb().getMaker()%>';
var verifier1='<%=oucLevelsVb.getOucLevel01Vb().getVerifier()%>';
var verifier2='<%=oucLevelsVb.getOucLevel02Vb().getVerifier()%>';
var verifier3='<%=oucLevelsVb.getOucLevel03Vb().getVerifier()%>';
var verifier4='<%=oucLevelsVb.getOucLevel04Vb().getVerifier()%>';
var dateCreation1 ='<%=oucLevelsVb.getOucLevel01Vb().getDateCreation()%>';
var dateCreation2 ='<%=oucLevelsVb.getOucLevel02Vb().getDateCreation()%>';
var dateCreation3 ='<%=oucLevelsVb.getOucLevel03Vb().getDateCreation()%>';
var dateCreation4 ='<%=oucLevelsVb.getOucLevel04Vb().getDateCreation()%>';

var isScreenSpecific = true;
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
		if(stringHasValue(updateRestOucAttribute)){
			document.frmOucLevels.txtOucLevel01.value = updateRestOucAttribute;
			document.frmOucLevels.txtOucLevel01.disabled = true;
			$("#imgtxtOucLevel01").removeAttr('onclick');
			$("#imgtxtOucLevel01").css('cursor','default');
		}
}
function disableKeyFields(disableValue){
	document.frmOucLevels.txtOucLevel01.disabled = disableValue;
	if(disableValue == true){
		$("#imgtxtOucLevel01").removeAttr('onclick');
		$("#imgtxtOucLevel01").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgtxtOucLevel01").css('cursor','pointer');
		$("#imgtxtOucLevel01").attr( "onclick", "fnOucLevels('txtOucLevel01','txtOucLevel01Desc','txtOucLevel02','txtOucLevel02Desc','txtOucLevel03','txtOucLevel03Desc','txtOucLevel04','txtOucLevel04Desc','txtOucLevel05','txtOucLevel05Desc','1','<message:message code='oucLevel1' />') ");
	}
	document.frmOucLevels.lstRecordIndicator1.disabled = disableValue;
	document.frmOucLevels.lstRecordIndicator2.disabled = disableValue;
	document.frmOucLevels.lstRecordIndicator3.disabled = disableValue;
	document.frmOucLevels.lstRecordIndicator4.disabled = disableValue;
	$('#lstRecordIndicator1').trigger("liszt:updated");
	$('#lstRecordIndicator2').trigger("liszt:updated");
	$('#lstRecordIndicator3').trigger("liszt:updated");
	$('#lstRecordIndicator4').trigger("liszt:updated");
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearOucLevels.html","frmOucLevels");
	}

function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
    if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	for(var a=1;a<5;a++){
		if(document.getElementById('txtView'+a))
			document.getElementById('txtView'+a).value =false;
		if(document.getElementById('txtMaker'+a).value)	
			document.getElementById('txtMaker'+a).value ="";
		if(document.getElementById('txtVerifier'+a).value)	
			document.getElementById('txtVerifier'+a).value ="";
		if(document.getElementById('chk'+a))	
			document.getElementById('chk'+a).checked = false;
	}
	document.getElementById('chkAll').checked = false;
	doSetScreenSpecificProfile('<%=oucLevelsVb.getOucLevel01Vb().getRecordIndicator() == -1 ? 0 : oucLevelsVb.getOucLevel01Vb().getRecordIndicator()%>',
			'<%=oucLevelsVb.getOucLevel02Vb().getRecordIndicator() == -1 ? 0 : oucLevelsVb.getOucLevel02Vb().getRecordIndicator()%>',
			'<%=oucLevelsVb.getOucLevel03Vb().getRecordIndicator() == -1 ? 0 : oucLevelsVb.getOucLevel03Vb().getRecordIndicator()%>',
			'<%=oucLevelsVb.getOucLevel04Vb().getRecordIndicator() == -1 ? 0 : oucLevelsVb.getOucLevel04Vb().getRecordIndicator()%>','Copy','<%=oucLevelsVb.isVerificationRequired()%>',
			'<%=oucLevelsVb.getOucLevel01Vb().getMaker()%>','<%=oucLevelsVb.getOucLevel02Vb().getMaker()%>',
			'<%=oucLevelsVb.getOucLevel03Vb().getMaker()%>',
			'<%=oucLevelsVb.getOucLevel04Vb().getMaker()%>',txtView1,txtView2,txtView3,txtView4,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);
	$('#gridtableID > tbody > tr').each(function(i){
		var name=$(this).find('td > a').attr('name');
		if(name===undefined){
		}else{
			$(this).find('td > a').removeAttr('onClick');
			$(this).find('td > a').removeAttr('href');
			$(this).find('td > a').css('color','gray');
		}
		});
	disableKeyFields(false);
}
function fnCheckAll(chkAllName){
	var eles =document.getElementsByTagName('input');
	var flag=false;
	for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,3) !='chk' || eles[i].name == 'chkAll'){
			continue;
		}
		eles[i].checked=document.getElementById(chkAllName).checked;
	}
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryOucLevels.html","frmOucLevels");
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
		queryString = $("#frmOucLevels").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupOucLevels.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
         		 showProgressBar();
      	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
     	  },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnReview(level){
	var oucCurrentLevel1 = '';
	var oucCurrentLevel2 = '';
	var oucCurrentLevel3 = '';
	var oucCurrentLevel4 = '';	
	var oucNextLevel = '';	
	if(document.getElementById('txtOucLevel01')){
		oucCurrentLevel1=document.getElementById('txtOucLevel01').value;
	}
	if(document.getElementById('txtOucLevel02')){
		oucCurrentLevel2=document.getElementById('txtOucLevel02').value;
	}
	if(document.getElementById('txtOucLevel03')){
		oucCurrentLevel3=document.getElementById('txtOucLevel03').value;
	}
	if(document.getElementById('txtOucLevel04')){
		oucCurrentLevel4=document.getElementById('txtOucLevel04').value;
	}
	if(document.getElementById('txtOucLevel05')){
		oucNextLevel=document.getElementById('txtOucLevel05').value;
	}
	var queryString='';
	if(level==1 ){
		 if((document.getElementById('lstRecordIndicator1').value != 0)){
				isReviewWindowOpen=true;
		     }
		 else{
	    	 isReviewWindowOpen=false;
	         }
		 if(document.getElementById('txtOucLevel01')){
				queryString=queryString+'&oucCurrentLevel='+oucCurrentLevel1;
				queryString=queryString+'&oucNextLevel='+oucCurrentLevel2;
				queryString=queryString+'&oucNextLevelDesc='+level;
				queryString=queryString+'&csrfPreventionSalt='+saltToken;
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
	  if(document.getElementById('lstRecordIndicator1').value == 1){
		if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewOucLevels.html?'+queryString, 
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
	 }
	
	if(level==2){
		 if((document.getElementById('lstRecordIndicator2').value == 1)){
					isReviewWindowOpen=true;
			     }
		 else{
	    	 isReviewWindowOpen=false;
	         }
		 if(document.getElementById('txtOucLevel02')){
				queryString=queryString+'&oucCurrentLevel='+oucCurrentLevel2;
				queryString=queryString+'&oucNextLevel='+oucCurrentLevel3;
				queryString=queryString+'&oucNextLevelDesc='+level;
				queryString=queryString+'&csrfPreventionSalt='+saltToken;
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
		  if(document.getElementById('lstRecordIndicator2').value == 1){
		    document.getElementById('lightcontentreview').style.display='block';
			document.getElementById('fadecontentreview').style.display='block';
			if(ajx_req1){
			  	ajx_req1.abort();
		   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewOucLevels.html?'+queryString, 
			 	   	    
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
		 }
	 if(level==3 ){
		 
	     if((document.getElementById('lstRecordIndicator3').value == 1)){
			isReviewWindowOpen=true;
	     }
	     else{
	    	 isReviewWindowOpen=false;
	         }
	     if(document.getElementById('txtOucLevel03')){
				queryString=queryString+'&oucCurrentLevel='+oucCurrentLevel3;
				queryString=queryString+'&oucNextLevel='+oucCurrentLevel4;
				queryString=queryString+'&oucNextLevelDesc='+level;
				queryString=queryString+'&csrfPreventionSalt='+saltToken;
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
		  if(document.getElementById('lstRecordIndicator3').value == 1){
			  document.getElementById('lightcontentreview').style.display='block';
				document.getElementById('fadecontentreview').style.display='block';
		if(ajx_req1){
			  	ajx_req1.abort();
		   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewOucLevels.html?'+queryString, 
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
		 }
	if(level==4 ){
		 if((document.getElementById('lstRecordIndicator4').value == 1)){
					isReviewWindowOpen=true;
			     }
		 else{
	    	 isReviewWindowOpen=false;
	         }
		 if(document.getElementById('txtOucLevel04')){
				queryString=queryString+'&oucCurrentLevel='+oucCurrentLevel4;
				queryString=queryString+'&oucNextLevel='+oucNextLevel;
				queryString=queryString+'&oucNextLevelDesc='+level;
				queryString=queryString+'&csrfPreventionSalt='+saltToken;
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
		  if(document.getElementById('lstRecordIndicator4').value == 1){
			    document.getElementById('lightcontentreview').style.display='block';
				document.getElementById('fadecontentreview').style.display='block';
			if(ajx_req1){
			  	ajx_req1.abort();
		   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewOucLevels.html?'+queryString, 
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
		     }
	      }
function fnAdd(){
	if(fnValidate('Add')){	
		if(document.getElementById('lstoucLevelStatus1').value!=0 &&document.getElementById('chk1').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level1' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstoucLevelStatus1').focus(); }
			});
			return;
		}
		if(document.getElementById('lstoucLevelStatus2').value!=0 &&document.getElementById('chk2').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level2' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstoucLevelStatus2').focus(); }
			});
			return;
		}
		if(document.getElementById('lstoucLevelStatus3').value!=0 &&document.getElementById('chk3').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level3' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstoucLevelStatus3').focus(); }
			});
			return;
		}
		if(document.getElementById('lstoucLevelStatus4').value!=0 &&document.getElementById('chk4').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level4' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstoucLevelStatus4').focus(); }
			});
			return;
		}
		fnSubmitForm("addOucLevels.html","frmOucLevels");
	}
}
function fnValidateStatusReordInd1(){

	if(dbStatusLevel1 == 9 && document.getElementById('lstoucLevelStatus1').value == 9 &&document.getElementById('chk1').checked == true){
			
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertCannotmodifyadeletedrecord-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus1').focus(); }
		});
		return false;
		}

	if(document.getElementById('lstRecordIndicator1').value == 3 &&document.getElementById('chk1').checked == true){

		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeletePendingrecordscannotbemodified-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator1').focus(); }
		});
		return false;
	}

	
	if(document.getElementById('lstoucLevelStatus1').value == 9 && document.getElementById('chk1').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus1').focus(); }
		});
		return false;
	}

	if ((!(dbStatusLevel1 == 0)) && (!(document.getElementById('lstoucLevelStatus1').value == 0)) && (document.getElementById('chk1').checked == true)){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertModifyallowedonlyforActiveRecord-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus1').focus(); }
		});
		return false;
	}

	if(document.getElementById('lstRecordIndicator1').selectedItem && document.getElementById('lstRecordIndicator1').value == 2 
			&& document.getElementById('lstoucLevelStatus1').selectedItem && (document.getElementById('lstoucLevelStatus1').value == 1 
			|| document.getElementById('lstoucLevelStatus1').value == 9 || document.getElementById('lstoucLevelStatus1').value == 2)){
		document.getElementById('lstoucLevelStatus1').focus();
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus1').focus(); }
		});
		return false;
	}

	if((document.getElementById('lstRecordIndicator1').selectedItem)   && (document.getElementById('lstRecordIndicator1').value == 2 )&& (document.getElementById('lstoucLevelStatus1').value !=0)){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator1').focus(); }
		});
		return false;
	}
	
	if(document.getElementById('lstRecordIndicator1').selectedItem && document.getElementById('lstRecordIndicator1').value == -1 
			&& document.getElementById('lstoucLevelStatus1').value != 0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus1').focus(); }
		});
		return false;
	}
	return true;	
}
function fnValidateStatusReordInd2(){
	if(dbStatusLevel2 == 9 && document.getElementById('lstoucLevelStatus2').value == 9 && document.getElementById('chk2').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertCannotmodifyadeletedrecord-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus2').focus(); }
		});
		return false;
		}
	if(document.getElementById('lstRecordIndicator2').value == 3 &&document.getElementById('chk2').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeletePendingrecordscannotbemodified-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator2').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstoucLevelStatus2').value == 9  && document.getElementById('chk2').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus2').focus(); }
		});
		return false;
	}
	if ((!(dbStatusLevel2 == 0)) && (!(document.getElementById('lstoucLevelStatus2').value == 0)) &&document.getElementById('chk2').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertModifyallowedonlyforActiveRecord-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus2').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator2').selectedItem && document.getElementById('lstRecordIndicator2').value == 2 
			&& document.getElementById('lstoucLevelStatus2').selectedItem && (document.getElementById('lstoucLevelStatus2').value == 1 
					|| document.getElementById('lstoucLevelStatus2').value == 9 || document.getElementById('lstoucLevelStatus2').value == 2)){
	      document.getElementById('lstoucLevelStatus2').focus();
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus2').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator1').selectedItem   && document.getElementById('lstRecordIndicator2').value == 2 && document.getElementById('lstoucLevelStatus1').value !=0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator2').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator2').selectedItem && document.getElementById('lstRecordIndicator2').value == -1 
			&& document.getElementById('lstoucLevelStatus2').value != 0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus2').focus(); }
		});
		return false;
	}
	return true;	
}
function fnValidateStatusReordInd3(){
	if(dbStatusLevel3 == 9 && document.getElementById('lstoucLevelStatus3').value == 9 &&document.getElementById('chk3').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertCannotmodifyadeletedrecord-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus3').focus(); }
		});
		return false;
		}
	if(document.getElementById('lstRecordIndicator3').value == 3 &&document.getElementById('chk3').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeletePendingrecordscannotbemodified-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator3').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstoucLevelStatus3').value == 9  && (document.getElementById('chk3').checked == true)){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus3').focus(); }
		});
		return false;
	}
	if ((!(dbStatusLevel3 == 0)) && (!(document.getElementById('lstoucLevelStatus3').value == 0)) &&document.getElementById('chk3').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertModifyallowedonlyforActiveRecord-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus3').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator3').selectedItem && document.getElementById('lstRecordIndicator3').value == 2 
			&& document.getElementById('lstoucLevelStatus3').selectedItem && (document.getElementById('lstoucLevelStatus3').value == 1
					|| document.getElementById('lstoucLevelStatus3').value == 9 || document.getElementById('lstoucLevelStatus3').value == 2)){
		document.getElementById('lstoucLevelStatus3').focus();
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus3').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator3').selectedItem   && document.getElementById('lstRecordIndicator3').value ==3 && document.getElementById('lstoucLevelStatus3').value !=0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator3').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator3').selectedItem && document.getElementById('lstRecordIndicator3').value == -1 
			&& document.getElementById('lstoucLevelStatus3').value != 0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus3').focus(); }
		});
		return false;
	}
	return true;	
	
}
function fnValidateStatusReordInd4(){
	if(dbStatusLevel4 == 9 && document.getElementById('lstoucLevelStatus4').value == 9 &&document.getElementById('chk4').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertCannotmodifyadeletedrecord-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus4').focus(); }
		});
		return false;
		}
	if(document.getElementById('lstRecordIndicator4').value == 3 &&document.getElementById('chk4').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeletePendingrecordscannotbemodified-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator3').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstoucLevelStatus4').value == 9 && (document.getElementById('chk4').checked == true)){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus4').focus(); }
		});
		return false;
	}
	if ((!(dbStatusLevel4 == 0)) && (!(document.getElementById('lstoucLevelStatus4').value == 0)) &&document.getElementById('chk4').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertModifyallowedonlyforActiveRecord-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus4').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator4').selectedItem && document.getElementById('lstRecordIndicator4').value == 2 
			&& document.getElementById('lstoucLevelStatus4').selectedItem && (document.getElementById('lstoucLevelStatus4').value == 1 
					|| document.getElementById('lstoucLevelStatus4').value == 9 || document.getElementById('lstoucLevelStatus4').value == 2)){
		document.getElementById('lstoucLevelStatus4').focus();
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus4').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator4').selectedItem   && document.getElementById('lstRecordIndicator4').value ==3 && document.getElementById('lstoucLevelStatus4').value !=0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator4').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator4').selectedItem && document.getElementById('lstRecordIndicator4').value == -1 
			&& document.getElementById('lstoucLevelStatus4').value != 0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstoucLevelStatus4').focus(); }
		});
		return false;
	}
	return true;	
	
}
function fnModify(){
	if(fnValidate('modify')){
		if((document.getElementById('chk1').checked == true)) {
		    if(!fnValidateStatusReordInd1()){
		    	return false;
			}
		    else{
		    	fnSubmitForm("modifyOucLevels.html","frmOucLevels");
			 }
		}
		if(document.getElementById('chk2').checked == true) {
			if(!fnValidateStatusReordInd2()){
				return false;
				}
			else{
				fnSubmitForm("modifyOucLevels.html","frmOucLevels");
		
			}
		}
		if(document.getElementById('chk3').checked == true) {
			if(!fnValidateStatusReordInd3()){
				return false;
			}
			else{
				fnSubmitForm("modifyOucLevels.html","frmOucLevels");
			
			}
		}
		if(document.getElementById('chk4').checked == true) {
		    if(!fnValidateStatusReordInd4()){	
			    return false;
		    }
		    else{
		    	fnSubmitForm("modifyOucLevels.html","frmOucLevels");
			
		    }
		}
		
        }
	}

function fnDelete(){
	if(fnValidate('Delete')){
		if( document.getElementById('lstRecordIndicator1').value != 0 &&document.getElementById('chk1').checked == true){
					$.msgBox({
					    title:"<message:message code='status' javaScriptEscape='true' />",
					    content:"<message:message code='alertPendingrecordscannotbedeleted-Level1' javaScriptEscape='true' />",
					    type:"error"
					});			
					return false;
				}
		if (dbStatusLevel1 == 9  && document.getElementById('chk1').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted-Level1' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator2').value != 0 && document.getElementById('chk2').checked == true){
					$.msgBox({
					    title:"<message:message code='status' javaScriptEscape='true' />",
					    content:"<message:message code='alertPendingrecordscannotbedeleted-Level2' javaScriptEscape='true' />",
					    type:"error"
					});			
					return false;
				}
		if (dbStatusLevel2 == 9  && document.getElementById('chk2').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted-Level2' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator3').value != 0 && document.getElementById('chk3').checked == true){
					$.msgBox({
					    title:"<message:message code='status' javaScriptEscape='true' />",
					    content:"<message:message code='alertPendingrecordscannotbedeleted-Level3' javaScriptEscape='true' />",
					    type:"error"
					});			
					return false;
				}
		if (dbStatusLevel3 == 9  && document.getElementById('chk3').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted-Level3' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator4').value != 0 && document.getElementById('chk4').checked == true){
					$.msgBox({
					    title:"<message:message code='status' javaScriptEscape='true' />",
					    content:"<message:message code='alertPendingrecordscannotbedeleted-Level4' javaScriptEscape='true' />",
					    type:"error"
					});			
					return false;
				}
		if (dbStatusLevel4 == 9  && document.getElementById('chk4').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted-Level4' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		fnSubmitForm("deleteOucLevels.html","frmOucLevels");
	}
}

function fnApprove(){
if(fnValidate('Approve')){
	     if((document.getElementById('txtMaker1').value == <%=visionUserVb.getVisionId()%>) && (document.getElementById('chk1').checked == true)){
	    	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertMakercannotapprove-Level1' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;   
           }
	     if((document.getElementById('txtMaker2').value == <%=visionUserVb.getVisionId()%>) && (document.getElementById('chk2').checked == true)){
	    	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertMakercannotapprove-Level2' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;   
           }
	     if((document.getElementById('txtMaker3').value == <%=visionUserVb.getVisionId()%>) && (document.getElementById('chk3').checked == true)){
	    	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertMakercannotapprove-Level3' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;   
           }
	     if((document.getElementById('txtMaker4').value == <%=visionUserVb.getVisionId()%>) && (document.getElementById('chk4').checked == true)){
	    	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertMakercannotapprove-Level4' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;   
           }
         
         if(( document.getElementById('lstRecordIndicator1').value == 0 ) && (document.getElementById('chk1').checked == true) ){
        	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlypendingrecordscanbeApproved-Level1' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;  
         }
         if(( document.getElementById('lstRecordIndicator2').value == 0 ) &&  (document.getElementById('chk2').checked == true) ){
        	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlypendingrecordscanbeApproved-Level2' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;  
         }
         if(( document.getElementById('lstRecordIndicator3').value == 0 ) &&  (document.getElementById('chk3').checked == true) ){
        	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlypendingrecordscanbeApproved-Level3' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;  
         }
         if(( document.getElementById('lstRecordIndicator4').value == 0 ) &&  (document.getElementById('chk4').checked == true) ){
        	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlypendingrecordscanbeApproved-Level4' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;  
         }
		fnSubmitForm("approveOucLevels.html","frmOucLevels");
	}

}
function fnReject(){
	if(fnValidate('Reject')){
		
		if((document.getElementById('lstRecordIndicator1').value==0) && (document.getElementById('chk1').checked == true)){
		$.msgBox({
		    title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlypendingrecordscanbeRejected-Level1' javaScriptEscape='true' />",
		    type:"error"
		});			
		return false;
	  
	}
		if((document.getElementById('lstRecordIndicator2').value==0) && (document.getElementById('chk2').checked == true)){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlypendingrecordscanbeRejected-Level2' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if((document.getElementById('lstRecordIndicator3').value==0) && (document.getElementById('chk3').checked == true)){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlypendingrecordscanbeRejected-Level3' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		
		
		if((document.getElementById('lstRecordIndicator4').value==0) && (document.getElementById('chk4').checked == true)){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlypendingrecordscanbeRejected-Level4' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		
		fnSubmitForm("rejectOucLevels.html","frmOucLevels");
	}
}	
function fnValidate(checkaction){
	var flag = false;
	if((document.getElementById('chk1').checked == true) || (document.getElementById('chk2').checked == true) || (document.getElementById('chk3').checked == true) || (document.getElementById('chk4').checked == true)){
	}else{	
        if(!flag){
		     $.msgBox({
				    title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertErroroucLevel' javaScriptEscape='true' />",
				    type:"error",
				});
				return  false;
         }
	}
	if(document.getElementById('chk1').checked == true) {
		document.getElementById('chk1').checked = "checked";
	}
	if(document.getElementById('chk2').checked == true) {
		document.getElementById('chk2').checked = "checked";
	}
	if(document.getElementById('chk3').checked == true) {
		document.getElementById('chk3').checked = "checked";
	}
	if(document.getElementById('chk4').checked == true) {
		document.getElementById('chk4').checked = "checked";
	}
	if(!stringHasValue(document.getElementById('txtOucLevel01').value)){
		$.msgBox({
			title:"<message:message code='oucLevel01' javaScriptEscape='true' />",
		    content:"<message:message code='alertOucLevel01' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function(){ document.getElementById('txtOucLevel01').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOucLevel02').value)){
		$.msgBox({
			title:"<message:message code='oucLevel02' javaScriptEscape='true' />",
		    content:"<message:message code='alertOucLevel02' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtOucLevel02').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOucLevel03').value)){
		$.msgBox({
			title:"<message:message code='oucLevel03' javaScriptEscape='true' />",
		    content:"<message:message code='alertOucLevel03' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtOucLevel03').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOucLevel04').value)){
		$.msgBox({
			title:"<message:message code='oucLevel04' javaScriptEscape='true' />",
		    content:"<message:message code='alertOucLevel04' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtOucLevel04').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOucLevel05').value)){
		$.msgBox({
			title:"<message:message code='oucLevel05' javaScriptEscape='true' />",
		    content:"<message:message code='alertOucLevel05' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtOucLevel05').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstoucLevelStatus1').value =='-1'){
		document.getElementById('lstoucLevelStatus1').value = '0';
	}
	if(document.getElementById('lstoucLevelStatus2').value =='-1'){
		document.getElementById('lstoucLevelStatus2').value = '0';
	}
	if(document.getElementById('lstoucLevelStatus3').value =='-1'){
		document.getElementById('lstoucLevelStatus3').value = '0';
	}
	if(document.getElementById('lstoucLevelStatus4').value =='-1'){
		document.getElementById('lstoucLevelStatus4').value = '0';
	}
	return true;
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryOucLevels.html","frmOucLevels");	
}
function fnOucLevels(txtOucLevel01,txtOucLevel01Desc,txtOucLevel02,txtOucLevel02Desc,txtOucLevel03,txtOucLevel03Desc,txtOucLevel04,txtOucLevel04Desc,txtOucLevel05,txtOucLevel05Desc,level,title){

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
     }var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
      var oucLevel01 = document.getElementById('txtOucLevel01').value;
	  var oucLevel02 = document.getElementById('txtOucLevel02').value;
	  var oucLevel03 = document.getElementById('txtOucLevel03').value;
	  var oucLevel04 = document.getElementById('txtOucLevel04').value;
	  var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	  var query="";
	  var queryString ="";
	  if(level == 1){
			query = "select pa.OUC_ATTRIBUTE as OUC_LEVEL_01,pa.OUC_ATT_DESCRIPTION as level1Desc,l1.OUC_LEVEL_02,(select OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l1.OUC_LEVEL_02) as level2Desc,l2.OUC_LEVEL_03,(select OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l2.OUC_LEVEL_03) as level3Desc,l3.OUC_LEVEL_04,(select OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l3.OUC_LEVEL_04) as level4Desc,l4.ouc_level_05,(select OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l4.ouc_level_05) as level5Desc,OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES pa left join OUC_LEVEL_01 l1 on pa.OUC_ATTRIBUTE = l1.OUC_level_01 Left Join OUC_LEVEL_02 l2 on l1.OUC_LEVEL_02 = l2.OUC_LEVEL_02 Left Join OUC_LEVEL_03 l3 on l2.OUC_LEVEL_03 = l3.OUC_LEVEL_03 Left Join OUC_LEVEL_04 l4 on l3.OUC_LEVEL_04 = l4.OUC_LEVEL_04 where OUC_ATTRIBUTE_LEVEL=1 AND pa.OUC_ATT_STATUS = 0";
	  }
	  else if(level == 2){
			query = "select pa.OUC_ATTRIBUTE as OUC_LEVEL_02,pa.OUC_ATT_DESCRIPTION as level2Desc,l2.OUC_LEVEL_03,(select OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l2.OUC_LEVEL_03) as level3Desc,l3.OUC_LEVEL_04,(select OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l3.OUC_LEVEL_04) as level4Desc,l4.ouc_level_05,(select OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l4.ouc_level_05) as level5Desc from OUC_ATTRIBUTES pa  Left Join OUC_LEVEL_02 l2 on pa.OUC_ATTRIBUTE = l2.OUC_LEVEL_02 Left Join OUC_LEVEL_03 l3 on l2.OUC_LEVEL_03 = l3.OUC_LEVEL_03 Left Join OUC_LEVEL_04 l4 on l3.OUC_LEVEL_04 = l4.OUC_LEVEL_04 where OUC_ATTRIBUTE_LEVEL=2 AND pa.OUC_ATT_STATUS =0";
	  }
	  else if(level==3){
			query = "select pa.OUC_ATTRIBUTE as OUC_LEVEL_03,pa.OUC_ATT_DESCRIPTION as level3Desc,l3.OUC_LEVEL_04,(select OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l3.OUC_LEVEL_04) as level4Desc,l4.ouc_level_05,(select OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l4.ouc_level_05) as level5Desc from OUC_ATTRIBUTES pa Left Join OUC_LEVEL_03 l3 on pa.OUC_ATTRIBUTE = l3.OUC_LEVEL_03 Left Join OUC_LEVEL_04 l4 on l3.OUC_LEVEL_04 = l4.OUC_LEVEL_04 where OUC_ATTRIBUTE_LEVEL=3 AND pa.OUC_ATT_STATUS =0";
	  }
	  else {
			query = "select pa.OUC_ATTRIBUTE as OUC_LEVEL_04,pa.OUC_ATT_DESCRIPTION as level4Desc,l4.ouc_level_05,(select OUC_ATT_DESCRIPTION from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l4.ouc_level_05) as level5Desc from OUC_ATTRIBUTES pa  Left Join OUC_LEVEL_04 l4 on pa.OUC_ATTRIBUTE = l4.OUC_LEVEL_04 where OUC_ATTRIBUTE_LEVEL=4 AND pa.OUC_ATT_STATUS =0";
	  }
	 if(stringHasValue(oucLevel01) && level==1){
			query =  query+" And OUC_ATTRIBUTE LIKE ___"+oucLevel01+"---! "  ;
			
		}
	  if(stringHasValue(oucLevel02) && level==2){
			query =  query+" And OUC_ATTRIBUTE LIKE ___"+oucLevel02+"---! ";
		}
	  if(stringHasValue(oucLevel03)&& level==3){
			query =  query+" And OUC_ATTRIBUTE LIKE ___"+oucLevel03+"---! ";
			
	 }if(stringHasValue(oucLevel04)&& level==4){
			query =  query+" And OUC_ATTRIBUTE LIKE ___"+oucLevel04+"---! ";
		}
if(document.getElementById('chk1').checked == true) {
			document.getElementById('chk1').checked = "checked";
			document.getElementById('chk2').checked = "checked";
			document.getElementById('chk3').checked = "checked";
			document.getElementById('chk4').checked = "checked";
		}
	    if(document.getElementById('chk2').checked == true) {
	    	document.getElementById('chk2').checked = "checked";
			document.getElementById('chk3').checked = "checked";
			document.getElementById('chk4').checked = "checked";
		}
		if(document.getElementById('chk3').checked == true) {
			document.getElementById('chk3').checked = "checked";
			document.getElementById('chk4').checked = "checked";
		}
		if(document.getElementById('chk4').checked == true) {
			document.getElementById('chk4').checked = "checked";
		}
		if(level == 1){
		query = query + " ORDER BY OUC_LEVEL_01";
		queryString=queryString+'&header1=Level 1';
		queryString=queryString+'&header3=Description';
		queryString=queryString+'&numberOfCols=10';
	    var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		}
		else if(level == 2){
		query = query + " ORDER BY OUC_LEVEL_02";
		queryString=queryString+'&header1=Level 2';
		queryString=queryString+'&header3=Description';
		queryString=queryString+'&numberOfCols=8';
	    var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		}
		else if(level == 3){
		query = query + " ORDER BY OUC_LEVEL_03";
		queryString=queryString+'&header1=Level 3';
		queryString=queryString+'&header3=Description';
		queryString=queryString+'&numberOfCols=6';
        var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		}
		else{
		query = query + " ORDER BY OUC_LEVEL_04";
		queryString=queryString+'&header1=Level 4';
		queryString=queryString+'&header3=Description';
		queryString=queryString+'&numberOfCols=4';
	    var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		}
		queryString=queryString+'&targetField1=txtOucLevel01';
		queryString=queryString+'&targetField2=txtOucLevel01Desc';
		queryString=queryString+'&targetField3=txtOucLevel02';
		queryString=queryString+'&targetField4=txtOucLevel02Desc';
		queryString=queryString+'&targetField5=txtOucLevel03';
		queryString=queryString+'&targetField6=txtOucLevel03Desc';
		queryString=queryString+'&targetField7=txtOucLevel04';
		queryString=queryString+'&targetField8=txtOucLevel04Desc';
		queryString=queryString+'&targetField9=txtOucLevel05';
		queryString=queryString+'&targetField10=txtOucLevel05Desc';
		queryString=queryString+'&makerName=<message:message code='oucLevel' javaScriptEscape='true' /> '+level;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;		
		queryString=queryString+'&query='+query;
      
		     if(ajx_req1){
		 	  	ajx_req1.abort();
		    }
		     document.getElementById('lightcontentreview').style.display='block';
		 	 document.getElementById('fadecontentreview').style.display='block';
		 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindowLevels.htm?'+queryString,
		 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 		 	beforeSend: function (){
	         		     showProgressBar();
	     	     	 },complete: function (){
			          	hideProgressBar();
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
 function selectChecBox(check) {
	if(check == 1)
		document.getElementById('chk1').checked=true;
	else if(check == 2)
		document.getElementById('chk1').checked=true;
	else if(check == 3)
		document.getElementById('chk2').checked=true;
	else if(check == 4)	
		document.getElementById('chk3').checked=true;
	else if(check == 5)	
		document.getElementById('chk4').checked=true;
}
 function fnChangedRecord(intRecordno){
	 if(intRecordno !=5){
			var intRecordNum = intRecordno;
			if(intRecordNum == 0)
				intRecordNum = 1;
			if(intRecordNum == 1)
				document.getElementById('chk1').checked=true;
			else if(intRecordNum == 2)
				document.getElementById('chk2').checked=true;
			else if(intRecordNum == 3)
				document.getElementById('chk3').checked=true;
			else if(intRecordNum == 4)	
				document.getElementById('chk4').checked=true;
			}
      }
 
function fnClearOucLevel01(){
	if(!stringHasValue(document.getElementById('txtOucLevel01').value)){
		document.getElementById('txtOucLevel01Desc').value = "";	
	}
}
function fnClearOucLevel02(){
	if(!stringHasValue(document.getElementById('txtOucLevel02').value)){
		document.getElementById('txtOucLevel02Desc').value = "";	
	}
}
function fnClearOucLevel03(){
	if(!stringHasValue(document.getElementById('txtOucLevel03').value)){
		document.getElementById('txtOucLevel03Desc').value = "";	
	}
}
function fnClearOucLevel04(){
	if(!stringHasValue(document.getElementById('txtOucLevel04').value)){
		document.getElementById('txtOucLevel04Desc').value = "";	
	}
}
function fnClearOucLevel05(){
	if(!stringHasValue(document.getElementById('txtOucLevel05').value)){
		document.getElementById('txtOucLevel05Desc').value = "";	
	}
}
$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=65;

	<% if("Clear".equalsIgnoreCase(actionType)){%>
		var dataH=cenH - 10+"px";
	<%}else{%>
		var dataH=cenH - mvH+"px";
		
	<%}%>
	$('#mainDiv').css('height',dataH);
});
</script>
<div id="mainDiv">
<form  action="post" name="frmOucLevels" id="frmOucLevels">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="maker" value="<%=oucLevelsVb.getOucLevel01Vb().getMaker()!=0?""+oucLevelsVb.getOucLevel01Vb().getMaker():""%>"/>
<input type="hidden" name="verifier" value="<%=oucLevelsVb.getOucLevel01Vb().getVerifier()!=0?""+oucLevelsVb.getOucLevel01Vb().getVerifier():""%>"/>
<input type="hidden" name="dateCreation" id="iddateCreation1" value="<%=oucLevelsVb.getOucLevel01Vb().getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=oucLevelsVb.getOucLevel01Vb().getDateLastModified()%>"/>
<input type="hidden"  id="iddateCreation2" value="<%=oucLevelsVb.getOucLevel02Vb().getDateCreation()%>"/>
<input type="hidden"  id="iddateCreation3" value="<%=oucLevelsVb.getOucLevel03Vb().getDateCreation()%>"/>
<input type="hidden"  id="iddateCreation4" value="<%=oucLevelsVb.getOucLevel04Vb().getDateCreation()%>"/>

<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
   <table width="100%"  class="display" cellspacing="1" cellpadding="0" border="0" style="border-spacing:1px 0px;margin-top:10px" id="gridtableID">
            <thead>
                <tr>
                  		<th class="ui-state-default" nowrap style='width:3%'><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
  					    <th nowrap class="ui-state-default" style='width:15%'colspan="2"><message:message code="level"/></th>                           
                        <th nowrap class="ui-state-default" style='width:34%'><message:message code="description"/></th>                        
                        <th nowrap class="ui-state-default" style='width:12%'><message:message code="status"/></th>
                        <th nowrap class="ui-state-default" style='width:12%'><message:message code="recordIndicator"/></th>
                        <th nowrap class="ui-state-default" style='width:8%'><message:message code="maker"/></th>
                        <th nowrap class="ui-state-default" style='width:8%'><message:message code="verifier"/></th>
                        <th nowrap class="ui-state-default" style='width:10%'><message:message code="review"/></th> 
                    </tr>
            </thead>
            <tbody>
       <tr class="row2">
	       <td nowrap align="center"><input class=checkbox type="checkbox" name="chk1" id="chk1"/></td>
		   <td  colspan="2" nowrap   style="color:#000;font-weight: bold;padding-left:15px" nowrap><message:message code="oucLevel01"/>&nbsp;<span style="color:red;">*</span>
	    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<input type="text" style="width: 80px;text-transform: uppercase;" autocomplete="off" size="25"  	onfocus="selectChecBox(1);"
			onblur="fnEnterAlphaNumber(event, this);fnClearOucLevel01();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=oucLevelsVb.getOucLevel01Vb().getOucCurrentLevel()%>" id="txtOucLevel01" name="oucLevel01Vb.oucCurrentLevel" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgtxtOucLevel01" onclick="selectChecBox(1);fnOucLevels('txtOucLevel01','txtOucLevel01Desc','txtOucLevel02','txtOucLevel02Desc','txtOucLevel03','txtOucLevel03Desc','txtOucLevel04','txtOucLevel04Desc','txtOucLevel05','txtOucLevel05Desc','1','<message:message code='oucLevel1' />')"/>
        </td>
        <td align="left">
			<input type="text" style="width: 97.8%;" autocomplete="off" size="25" readonly="readonly"
            onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			maxlength="45" value="<%=oucLevelsVb.getOucLevel01Vb().getOucCurrentLevelDesc()!=null?oucLevelsVb.getOucLevel01Vb().getOucCurrentLevelDesc():""%>" id="txtOucLevel01Desc" name="oucLevel01Vb.oucCurrentLevelDesc" class=" x-form-text x-form-field"/>
		</td>
		<td align="left">
				<select class='chosen-select' name="oucLevel01Vb.oucLevelStatus" id="lstoucLevelStatus1" style="width:99.3%;" onclick="fnChangedRecord(1);">
				<option  value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr <oucLevelStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) oucLevelStatusAC.get(Ctr);
					if (oucLevelsVb.getOucLevel01Vb().getOucLevelStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		  </td>
		   <td align="left">
	       <select class='chosen-select' name="oucLevel01Vb.recordIndicator" id="lstRecordIndicator1" style="width:99%;">
	       <option  value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
				if (oucLevelsVb.getOucLevel01Vb().getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		    </td>
		    <td align="center">
		    	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly"  id="txtMaker1" name="oucLevel01Vb.maker" 
		    	 onFocus="blur();" value="<%=oucLevelsVb.getOucLevel01Vb().getMaker()!=0?""+oucLevelsVb.getOucLevel01Vb().getMaker():""%>"/>
			</td>
			 <td align="center">
			 	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly"   id="txtVerifier1" name="oucLevel01Vb.verifier" 
			 	 onFocus="blur();" value="<%=oucLevelsVb.getOucLevel01Vb().getVerifier()!=0?""+oucLevelsVb.getOucLevel01Vb().getVerifier():""%>"/>
			</td>
			  <%if(oucLevelsVb.getOucLevel01Vb().getRecordIndicator()!= 1 ){%>
			 <td align="center">
					<a href="#" onclick="fnReview(1);fnRevDrag();" name="txtView1" id="txtView1" style=" text-decoration: none;color: gray; cursor: default;">View</a>
			</td>
			<%}else{ %>
			<td align="center">
					<a href="#" onclick="fnReview(1);fnRevDrag();" name="txtView1" id="txtView1" style="cursor:hand;color:#4D6096;' href='#'">View</a>
			</td>
			<%}%>
	     </tr>
	      <tr  class="row1">
	    <td align="center"nowrap><input class=checkbox type="checkbox" name="chk2" id="chk2"/></td>
		   <td colspan="2" nowrap   style="color:#000;font-weight: bold;padding-left:15px" nowrap><message:message code="oucLevel02"/>&nbsp;<span style="color:red;">*</span>
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<input type="text" style="width: 80px; text-transform: uppercase;" autocomplete="off" size="25" 	
			onblur="fnEnterAlphaNumber(event, this);fnClearOucLevel02();"onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onfocus="selectChecBox(2);"
			maxlength="10" value="<%=oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel()%>" id="txtOucLevel02" name="oucLevel02Vb.oucCurrentLevel" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="selectChecBox(2);fnOucLevels('','','txtOucLevel02','txtOucLevel02Desc','txtOucLevel03','txtOucLevel03Desc','txtOucLevel04','txtOucLevel04Desc','txtOucLevel05','txtOucLevel05Desc','2', '<message:message code='oucLevel2' />')" />
        </td>
		<td align="left">
			<input type="text" style="width: 97.8%;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=oucLevelsVb.getOucLevel02Vb().getOucCurrentLevelDesc()!=null?oucLevelsVb.getOucLevel02Vb().getOucCurrentLevelDesc():""%>" id="txtOucLevel02Desc" name="oucLevel02Vb.oucCurrentLevelDesc" class=" x-form-text x-form-field"/>
		</td>
		<td align="left">
				<select class='chosen-select' name="oucLevel02Vb.oucLevelStatus" id="lstoucLevelStatus2" style="width: 99.3%;" onclick="fnChangedRecord(2);">
				<option  value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr <oucLevelStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) oucLevelStatusAC.get(Ctr);
					if (oucLevelsVb.getOucLevel02Vb().getOucLevelStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		  </td>
		  <td align="left">
	       <select class='chosen-select' name="oucLevel02Vb.recordIndicator" id="lstRecordIndicator2" style="width: 99%;" >
	       <option  value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
				if (oucLevelsVb.getOucLevel02Vb().getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		    </td>
		    <td align="center">
		    	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly" id="txtMaker2" name="oucLevel02Vb.maker" 
		    	  onFocus="blur();" value="<%=oucLevelsVb.getOucLevel01Vb().getMaker()!=0?""+oucLevelsVb.getOucLevel01Vb().getMaker():""%>"/>
			</td>
			 <td align="center">
			 	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly"  id="txtVerifier2" name="oucLevel02Vb.verifier" 
			 	 onFocus="blur();" value="<%=oucLevelsVb.getOucLevel02Vb().getVerifier()!=0?""+oucLevelsVb.getOucLevel02Vb().getVerifier():""%>"/>
			</td>
		    <%if(oucLevelsVb.getOucLevel02Vb().getRecordIndicator()!= 1 ){%>
			 <td align="center">
					<a href="#" onclick="fnReview(2);fnRevDrag();"  name="txtView2" id="txtView2" style=" text-decoration: none;color: gray; cursor: default;">View</a>
			</td>
			<%}else{ %>
			<td align="center">
					<a href="#" onclick="fnReview(2);fnRevDrag();"  name="txtView2" id="txtView2" style="cursor:hand;color:#4D6096;' href='#'">View</a>
			</td>
			<%}%>
	     </tr>
	     <tr  class="row2">
	    <td nowrap align="center"><input class=checkbox type="checkbox" name="chk3" id="chk3" /></td>
		   <td nowrap colspan="2" nowrap   style="color:#000;font-weight: bold;padding-left:15px"><message:message code="oucLevel03"/>&nbsp;<span style="color:red;">*</span>
		 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<input type="text" style="width: 80px;text-transform: uppercase;" autocomplete="off" size="25"  onfocus="selectChecBox(3);"	
			onblur="fnEnterAlphaNumber(event, this);fnClearOucLevel03();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=oucLevelsVb.getOucLevel03Vb().getOucCurrentLevel()%>" id="txtOucLevel03" name="oucLevel03Vb.oucCurrentLevel" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="selectChecBox(3);fnOucLevels('','','','','txtOucLevel03','txtOucLevel03Desc','txtOucLevel04','txtOucLevel04Desc','txtOucLevel05','txtOucLevel05Desc','3', '<message:message code='oucLevel3' />')" />
        </td>
		<td nowrap align="left">
			<input type="text" style="width: 97.8%;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=oucLevelsVb.getOucLevel03Vb().getOucCurrentLevelDesc()!=null?oucLevelsVb.getOucLevel03Vb().getOucCurrentLevelDesc():""%>" id="txtOucLevel03Desc" name="oucLevel03Vb.oucCurrentLevelDesc" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap align="left">
				<select class='chosen-select'  name="oucLevel03Vb.oucLevelStatus" id="lstoucLevelStatus3" style="width: 99.3%;" onclick="fnChangedRecord(3);">
				<option  value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr <oucLevelStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) oucLevelStatusAC.get(Ctr);
					if (oucLevelsVb.getOucLevel03Vb().getOucLevelStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		  </td>
		  <td nowrap align="left">
	       <select class='chosen-select' name="oucLevel03Vb.recordIndicator" id="lstRecordIndicator3" style="width: 99%;">
	       <option  value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
				if (oucLevelsVb.getOucLevel03Vb().getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		    </td>
		    <td align="center">
		    	<input type="text" style="text-align:center;  width: 50px;color:#000;border:0px !important;"readonly="readonly" id="txtMaker3" name="oucLevel03Vb.maker" 
		    	  onFocus="blur();" value="<%=oucLevelsVb.getOucLevel01Vb().getMaker()!=0?""+oucLevelsVb.getOucLevel01Vb().getMaker():""%>"/>
			</td>
			 <td align="center">
			 	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly" id="txtVerifier3" name="oucLevel03Vb.verifier" 
			 	 onFocus="blur();" value="<%=oucLevelsVb.getOucLevel03Vb().getVerifier()!=0?""+oucLevelsVb.getOucLevel03Vb().getVerifier():""%>"/>
			</td>
		   
			 <%if(oucLevelsVb.getOucLevel03Vb().getRecordIndicator()!= 1 ){%>
			 <td align="center">
					<a href="#" onclick="fnReview(3);fnRevDrag();"  name="txtView3" id="txtView3" style="text-decoration: none;color: gray; cursor: default;">View</a>
			</td>
			<%}else{ %>
			<td align="center">
					<a href="#" onclick="fnReview(3);fnRevDrag();" name="txtView3" id="txtView3" style="color: #4D6096; cursor: pointer;href='#'">View</a>
			</td>
			<%}%>
	     </tr>
	       <tr  class="row1">
	    <td nowrap align="center"><input class=checkbox type="checkbox" name="chk4" id="chk4" /></td>
		   <td nowrap  colspan="2" nowrap   style="color:#000;font-weight: bold;padding-left:15px"><message:message code="oucLevel04"/>&nbsp;<span style="color:red;">*</span>
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
			<input type="text" style="width: 80px;text-transform: uppercase;" autocomplete="off" size="25"  onfocus="selectChecBox(4);"
			onblur="fnEnterAlphaNumber(event, this);fnClearOucLevel04();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			maxlength="10" value="<%=oucLevelsVb.getOucLevel04Vb().getOucCurrentLevel()%>" id="txtOucLevel04" name="oucLevel04Vb.oucCurrentLevel" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="selectChecBox(4);fnOucLevels('','','','','','','txtOucLevel04','txtOucLevel04Desc','txtOucLevel05','txtOucLevel05Desc','4', '<message:message code='oucLevel4' />')" />
        </td>
		<td nowrap align="left">
			<input type="text" style="width: 97.8%;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=oucLevelsVb.getOucLevel04Vb().getOucCurrentLevelDesc()!=null?oucLevelsVb.getOucLevel04Vb().getOucCurrentLevelDesc():""%>" id="txtOucLevel04Desc" name="oucLevel04Vb.oucCurrentLevelDesc" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap align="left">
				<select class='chosen-select' name="oucLevel04Vb.oucLevelStatus" id="lstoucLevelStatus4" style="width: 99.3%;" onclick="fnChangedRecord(4);">
				<option name="oucLevel04Vb.oucLevelStatus" value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr <oucLevelStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) oucLevelStatusAC.get(Ctr);
					if (oucLevelsVb.getOucLevel04Vb().getOucLevelStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		  </td>
		  <td nowrap align="left">
	       <select class='chosen-select' name="oucLevel04Vb.recordIndicator" id="lstRecordIndicator4" style="width: 99%;">
	       <option value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
				if (oucLevelsVb.getOucLevel04Vb().getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		    </td>
		    <td align="center">
		    	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly" id="txtMaker4" name="oucLevel04Vb.maker" 
		    	  onFocus="blur();" value="<%=oucLevelsVb.getOucLevel04Vb().getMaker()!=0?""+oucLevelsVb.getOucLevel04Vb().getMaker():""%>"/>
			</td>
			 <td align="center">
			 	<input type="text" style="text-align:center;  width: 50px;color:#000;border:0px !important;" readonly="readonly" id="txtVerifier4" name="oucLevel04Vb.verifier" 
			 	 onFocus="blur();" value="<%=oucLevelsVb.getOucLevel04Vb().getVerifier()!=0?""+oucLevelsVb.getOucLevel04Vb().getVerifier():""%>"/>
			</td>
		   
			 <%if(oucLevelsVb.getOucLevel04Vb().getRecordIndicator()!= 1 ){%>
			 <td align="center">
					<a href="#" onclick="fnReview(4);fnRevDrag();" name="txtView4" id="txtView4" style=" text-decoration: none;color: gray; cursor: default;">View</a>
			</td>
			<%}else{ %>
			<td align="center">
					<a href="#" onclick="fnReview(4);fnRevDrag();" name="txtView4" id="txtView4" style="cursor:hand;color:#4D6096;' href='#'">View</a>
			</td>
			<%}%> 
	     </tr>
	     <tr class="row2">
	    <td nowrap align="center"></td>
		   <td nowrap colspan="2" nowrap style="color:#000;font-weight: bold;padding-left:15px"><message:message code="oucLevel05"/>&nbsp;&nbsp;&nbsp;
		 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<input type="text" style="width: 80px;text-transform: uppercase;" autocomplete="off" size="25" onfocus="selectChecBox(5);"	
			onblur="fnEnterAlphaNumber(event, this);fnClearOucLevel05();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="10" value="<%=oucLevelsVb.getOucLevel04Vb().getOucNextLevel()%>" id="txtOucLevel05" name="oucLevel04Vb.oucNextLevel" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick=" fnOucAttribute('txtOucLevel05','txtOucLevel05Desc','5','<message:message code='oucLevel5'/>')" />
        </td>
		<td nowrap align="left">
			<input type="text" style="width:97.8%;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=oucLevelsVb.getOucLevel04Vb().getOucNextLevelDesc()!=null?oucLevelsVb.getOucLevel04Vb().getOucNextLevelDesc():""%>" id="txtOucLevel05Desc" name="oucLevel04Vb.oucNextLevelDesc" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap align="left"></td>
		<td nowrap align="left"></td>
		<td nowrap align="left"></td>
		<td nowrap align="left"></td>
		<td nowrap align="left"></td>
	     </tr>
        </tbody></table>
    <%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script> 
			actionType = '<%=ValidationUtil.isValid(oucLevelsVb.getPreviousActionType())? oucLevelsVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmOucLevels.elements.length;
				for (i=0;i<limit;i++) {
					document.frmOucLevels.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javaScript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
	});
	document.getElementById('idPreviousActionType').value = actionType;
</script>
</form>
</div>
<style> 
   .centerheading {
   background-color:#CCC; 
   text-align: center;
   }    
</style>
<div id="lightcontentreview" class="white_overlaycontentreview">  
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>

<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (oucLevelsVb.getOucLevel01Vb().getMaker() != 0){%> <%=oucLevelsVb.getOucLevel01Vb().getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=oucLevelsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (oucLevelsVb.getOucLevel01Vb().getMaker() != 0){%> <%=oucLevelsVb.getOucLevel01Vb().getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=oucLevelsVb.getOucLevel01Vb().getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=oucLevelsVb.getOucLevel01Vb().getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=oucLevelsVb.getOucLevel01Vb().getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (oucLevelsVb.getOucLevel01Vb().getVerifier() != 0){%> <%=oucLevelsVb.getOucLevel01Vb().getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=oucLevelsVb.getOucLevel01Vb().getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (oucLevelsVb.getOucLevel01Vb().getVerifier() != 0){%> <%=oucLevelsVb.getOucLevel01Vb().getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=oucLevelsVb.getOucLevel01Vb().getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=oucLevelsVb.getOucLevel01Vb().getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=oucLevelsVb.getOucLevel01Vb().getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>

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
    if($(".magimg") && actionType != "QueryResults" && "S" == actionSeverity && actionType != "Clear"){
 		$(".magimg").removeAttr('onclick');
 		$(".magimg").css('cursor','default');
 		$('#txtView1').removeAttr('onClick');
 		$('#txtView2').removeAttr('onClick');
 		$('#txtView3').removeAttr('onClick');
 		$('#txtView4').removeAttr('onClick');
 		$('#txtView1').removeAttr('href');
 		$('#txtView2').removeAttr('href');
 		$('#txtView3').removeAttr('href');
 		$('#txtView4').removeAttr('href');
 		$('#txtView1').css('color','gray');
 		$('#txtView2').css('color','gray');
 		$('#txtView3').css('color','gray');
 		$('#txtView4').css('color','gray');
 		
	}
  </script>
