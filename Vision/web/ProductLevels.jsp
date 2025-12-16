<%@page import="org.apache.activemq.kaha.MapContainer"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="java.util.Map"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ProductLevelsVb "%>
<%@page import="com.vision.vb.FinDlyAuditVb"%>
<%@page import="com.vision.vb.ProductLevelVb"%>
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
	ProductLevelsVb  productLevelsVb  = null;
	ProductLevelVb productLevelVb= null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList productLevelStatusAC= null;
	ArrayList recordTypeAC= null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
     ProductLevelsVb productLevel01Vb = new ProductLevelsVb();
	 ProductLevelsVb productLevel02Vb = new ProductLevelsVb();
	 ProductLevelsVb productLevel03Vb = new ProductLevelsVb();
	 ProductLevelsVb productLevel04Vb = new ProductLevelsVb();
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			productLevelStatusAC = (ArrayList) list.get(0);
			recordTypeAC = (ArrayList) list.get(1);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		productLevelsVb  = new ProductLevelsVb ();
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
		productLevelsVb  = (ProductLevelsVb )exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		
				
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		productLevelsVb= (ProductLevelsVb )exceptionCode.getOtherInfo();
		map = (HashMap)exceptionCode.getResponse();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script>
var dbStatusLevel1 = '<%=productLevelsVb.getProductLevel01Vb().getDbStatus()%>';
var dbStatusLevel2 = '<%=productLevelsVb.getProductLevel02Vb().getDbStatus()%>';
var dbStatusLevel3 = '<%=productLevelsVb.getProductLevel03Vb().getDbStatus()%>';
var dbStatusLevel4 = '<%=productLevelsVb.getProductLevel04Vb().getDbStatus()%>';
var verificationReq ='<%=productLevelsVb.isVerificationRequired()%>'; 
actionType = '<%=actionType%>';
actionSeverity = 'S';
var dateCreation = '<%=productLevelsVb.getDateCreation()%>';

var recordIndicator1 = '<%=productLevelsVb.getProductLevel01Vb().getRecordIndicator()%>';
var recordIndicator2 = '<%=productLevelsVb.getProductLevel02Vb().getRecordIndicator()%>';
var recordIndicator3 = '<%=productLevelsVb.getProductLevel03Vb().getRecordIndicator()%>';
var recordIndicator4 = '<%=productLevelsVb.getProductLevel04Vb().getRecordIndicator()%>';
var pVerify = '<%=productLevelsVb.getVerifier()%>';

var maker1='<%=productLevelsVb.getProductLevel01Vb().getMaker()%>';
var maker2='<%=productLevelsVb.getProductLevel02Vb().getMaker()%>';
var maker3='<%=productLevelsVb.getProductLevel03Vb().getMaker()%>';
var maker4='<%=productLevelsVb.getProductLevel04Vb().getMaker()%>';

var verifier1='<%=productLevelsVb.getProductLevel01Vb().getVerifier()%>';
var verifier2='<%=productLevelsVb.getProductLevel02Vb().getVerifier()%>';
var verifier3='<%=productLevelsVb.getProductLevel03Vb().getVerifier()%>';
var verifier4='<%=productLevelsVb.getProductLevel04Vb().getVerifier()%>';

var dateCreation1 ='<%=productLevelsVb.getProductLevel01Vb().getDateCreation()%>';
var dateCreation2 ='<%=productLevelsVb.getProductLevel02Vb().getDateCreation()%>';
var dateCreation3 ='<%=productLevelsVb.getProductLevel03Vb().getDateCreation()%>';
var dateCreation4 ='<%=productLevelsVb.getProductLevel04Vb().getDateCreation()%>';
actionSeverity = '<%=strSeverity%>';
var isScreenSpecific = true;
function fnUpdateRestrication(){
	if(stringHasValue(updateRestOucAttribute)){
		document.frmProductLevels.txtProductLevel01.value = updateRestOucAttribute;
		document.frmProductLevels.txtProductLevel01.disabled = true;
		$("#imgtxtProductLevel01").removeAttr('onclick');
		$("#imgtxtProductLevel01").css('cursor','default');
	}
}
function disableKeyFields(disableValue){
	document.frmProductLevels.txtProductLevel01.disabled = disableValue;
if(disableValue == true){
	$("#imgtxtProductLevel01").removeAttr('onclick');
	$("#imgtxtProductLevel01").css('cursor','default');
	
}
if(disableValue == false){
	$("#imgtxtProductLevel01").css('cursor','pointer');
	$("#imgtxtProductLevel01").attr( "onclick", "fnProductLevels('txtProductLevel01','txtProductLevel01Desc','txtProductLevel02','txtProductLevel02Desc','txtProductLevel03','txtProductLevel03Desc','txtProductLevel04','txtProductLevel04Desc','txtProductLevel05','txtProductLevel05Desc','1','<message:message code='productlevel1' />')");
}
	
	document.frmProductLevels.lstRecordIndicator1.disabled = disableValue;
	document.frmProductLevels.lstRecordIndicator2.disabled = disableValue;
	document.frmProductLevels.lstRecordIndicator3.disabled = disableValue;
	document.frmProductLevels.lstRecordIndicator4.disabled = disableValue;
	$('#lstRecordIndicator1').trigger("liszt:updated");
	$('#lstRecordIndicator2').trigger("liszt:updated");
	$('#lstRecordIndicator3').trigger("liszt:updated");
	$('#lstRecordIndicator4').trigger("liszt:updated");
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearProductLevels.html","frmProductLevels");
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
	doSetScreenSpecificProfile('<%=productLevelsVb.getProductLevel01Vb().getRecordIndicator() == -1 ? 0 : productLevelsVb.getProductLevel01Vb().getRecordIndicator()%>',
			'<%=productLevelsVb.getProductLevel02Vb().getRecordIndicator() == -1 ? 0 : productLevelsVb.getProductLevel02Vb().getRecordIndicator()%>',
			'<%=productLevelsVb.getProductLevel03Vb().getRecordIndicator() == -1 ? 0 : productLevelsVb.getProductLevel03Vb().getRecordIndicator()%>',
			'<%=productLevelsVb.getProductLevel04Vb().getRecordIndicator() == -1 ? 0 : productLevelsVb.getProductLevel04Vb().getRecordIndicator()%>','Copy','<%=productLevelsVb.isVerificationRequired()%>',
			'<%=productLevelsVb.getProductLevel01Vb().getMaker()%>','<%=productLevelsVb.getProductLevel02Vb().getMaker()%>',
			'<%=productLevelsVb.getProductLevel03Vb().getMaker()%>',
			'<%=productLevelsVb.getProductLevel04Vb().getMaker()%>',txtView1,txtView2,txtView3,txtView4,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);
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
		fnSubmitForm("queryProductLevels.html","frmProductLevels");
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
		queryString = $("#frmProductLevels").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupProductLevels.html?'+queryString,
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
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });
}
function fnReview(level){
	var productCurrentLevel1 = '';
	var productCurrentLevel2 = '';
	var productCurrentLevel3 = '';
	var productCurrentLevel4 = '';	
	var productNextLevel = '';	
	if(document.getElementById('txtProductLevel01')){
		productCurrentLevel1=document.getElementById('txtProductLevel01').value;
	}
	if(document.getElementById('txtProductLevel02')){
		productCurrentLevel2=document.getElementById('txtProductLevel02').value;
	}
	if(document.getElementById('txtProductLevel03')){
		productCurrentLevel3=document.getElementById('txtProductLevel03').value;
	}
	if(document.getElementById('txtProductLevel04')){
		productCurrentLevel4=document.getElementById('txtProductLevel04').value;
	}
	if(document.getElementById('txtProductLevel05')){
		productNextLevel=document.getElementById('txtProductLevel05').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	if(level==1 ){
		 if((document.getElementById('lstRecordIndicator1').value != 0)){
				isReviewWindowOpen=true;
		     }
		 else{
	    	 isReviewWindowOpen=false;
	         }
	  if(document.getElementById('txtProductLevel01')){
		queryString=queryString+'&productCurrentLevel='+productCurrentLevel1;
		queryString=queryString+'&productNextLevel='+productCurrentLevel2;
		queryString=queryString+'&productNextLevelDesc='+level;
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
	   
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProductLevels.html?'+queryString, 
		 	   	    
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
				 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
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
	  if(document.getElementById('txtProductLevel02')){
			queryString=queryString+'&productCurrentLevel='+productCurrentLevel2;
			queryString=queryString+'&productNextLevel='+productCurrentLevel3;
			queryString=queryString+'&productNextLevelDesc='+level;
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
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProductLevels.html?'+queryString, 
		 	   	    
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
				 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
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
	  if(document.getElementById('txtProductLevel03')){
			queryString=queryString+'&productCurrentLevel='+productCurrentLevel3;
			queryString=queryString+'&productNextLevel='+productCurrentLevel4;
			queryString=queryString+'&productNextLevelDesc='+level;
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
	    
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProductLevels.html?'+queryString, 
		 	   	    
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
				 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
				 		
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
	  if(document.getElementById('txtProductLevel04')){
			queryString=queryString+'&productCurrentLevel='+productCurrentLevel4;
			queryString=queryString+'&productNextLevel='+productNextLevel;
			queryString=queryString+'&productNextLevelDesc='+level;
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
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProductLevels.html?'+queryString, 
		 	   	    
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
				 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
				 		 
				      }
		 			}
			  });
		  }
	     }
      }
function fnAdd(){
	if(fnValidate('Add')){	
		if(document.getElementById('lstProductLevelStatus1').value!=0 && document.getElementById('chk1').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level1' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstProductLevelStatus1').focus(); }
			});
			return;
		}
		if(document.getElementById('lstProductLevelStatus2').value!=0 && document.getElementById('chk2').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level2' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstProductLevelStatus2').focus(); }
			});
			return;
		}
		if(document.getElementById('lstProductLevelStatus3').value!=0 &&document.getElementById('chk3').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level3' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstProductLevelStatus3').focus(); }
			});
			return;
		}
		if(document.getElementById('lstProductLevelStatus4').value!=0 &&document.getElementById('chk4').checked == true){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level4' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstProductLevelStatus4').focus(); }
			});
			return;
		}
		fnSubmitForm("addProductLevels.html","frmProductLevels");
	}
}
function fnValidateStatusReordInd1(){
	if(dbStatusLevel1 == 9 && document.getElementById('lstProductLevelStatus1').value == 9 && document.getElementById('chk1').checked == true){
			
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertCannotmodifyadeletedrecord-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus1').focus(); }
		});
		return false;
		}

	if(document.getElementById('lstRecordIndicator1').value == 3 && document.getElementById('chk1').checked == true){

		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeletePendingrecordscannotbemodified-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator1').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstProductLevelStatus1').value == 9 && document.getElementById('chk1').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus1').focus(); }
		});
		return false;
	}
	if ((!(dbStatusLevel1 == 0)) && (!(document.getElementById('lstProductLevelStatus1').value == 0)) && (document.getElementById('chk1').checked == true)){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertModifyallowedonlyforActiveRecord-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus1').focus(); }
		});
		return false;
	}

	if(document.getElementById('lstRecordIndicator1').selectedItem && document.getElementById('lstRecordIndicator1').value == 2 
			&& document.getElementById('lstProductLevelStatus1').selectedItem && (document.getElementById('lstProductLevelStatus1').value == 1 
					|| document.getElementById('lstProductLevelStatus1').value == 9 || document.getElementById('lstProductLevelStatus1').value == 2)){
		document.getElementById('lstProductLevelStatus1').focus();
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus1').focus(); }
		});
		return false;
	}

	if((document.getElementById('lstRecordIndicator1').selectedItem)   && (document.getElementById('lstRecordIndicator1').value == 2 )&& (document.getElementById('lstProductLevelStatus1').value !=0)){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator1').focus(); }
		});
		return false;
	}
	
	if((document.getElementById('lstRecordIndicator1').selectedItem) &&( document.getElementById('lstRecordIndicator1').value == -1 )
			&& (document.getElementById('lstProductLevelStatus1').value != 0)){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus1').focus(); }
		});
		return false;
	}
	
	return true;	
}
function fnValidateStatusReordInd2(){
	if(dbStatusLevel2 == 9 && document.getElementById('lstProductLevelStatus2').value == 9 && document.getElementById('chk2').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertCannotmodifyadeletedrecord-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus2').focus(); }
		});
		return false;
		}
	if(document.getElementById('lstRecordIndicator2').value == 3 && document.getElementById('chk2').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeletePendingrecordscannotbemodified-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator2').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstProductLevelStatus2').value == 9 && document.getElementById('chk2').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus2').focus(); }
		});
		return false;
	}
	if ((!(dbStatusLevel2 == 0)) && (!(document.getElementById('lstProductLevelStatus2').value == 0)) && document.getElementById('chk2').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertModifyallowedonlyforActiveRecord-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus2').focus(); }
		});
		return false;
	}

	if(document.getElementById('lstRecordIndicator2').selectedItem && document.getElementById('lstRecordIndicator2').value == 2 
			&& document.getElementById('lstProductLevelStatus2').selectedItem && (document.getElementById('lstProductLevelStatus2').value == 1 
					||document.getElementById('lstProductLevelStatus2').value == 9 || document.getElementById('lstProductLevelStatus2').value == 2)){
		document.getElementById('lstProductLevelStatus2').focus();
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus2').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator1').selectedItem   && document.getElementById('lstRecordIndicator2').value == 2 && document.getElementById('lstProductLevelStatus1').value !=0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator2').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator2').selectedItem && document.getElementById('lstRecordIndicator2').value == -1 
			&& document.getElementById('lstProductLevelStatus2').value != 0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus2').focus(); }
		});
		return false;
	}
	
	return true;	
	
}
function fnValidateStatusReordInd3(){
	if(dbStatusLevel3 == 9 && document.getElementById('lstProductLevelStatus3').value == 9 && document.getElementById('chk3').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertCannotmodifyadeletedrecord-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus3').focus(); }
		});
		return false;
		}
	if((document.getElementById('lstRecordIndicator3').value == 3) &&( document.getElementById('chk3').checked == true)){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeletePendingrecordscannotbemodified-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator3').focus(); }
		});
		return false;
	}
	if((document.getElementById('lstProductLevelStatus3').value == 9) && (document.getElementById('chk3').checked == true)){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus3').focus(); }
		});
		return false;
	}
	if ((!(dbStatusLevel3 == 0)) && (!(document.getElementById('lstProductLevelStatus3').value == 0)) && document.getElementById('chk3').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertModifyallowedonlyforActiveRecord-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus3').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator3').selectedItem && document.getElementById('lstRecordIndicator3').value == 2 
			&& document.getElementById('lstProductLevelStatus3').selectedItem && (document.getElementById('lstProductLevelStatus3').value == 1 
					|| document.getElementById('lstProductLevelStatus3').value == 9 || document.getElementById('lstProductLevelStatus3').value == 2)){
		document.getElementById('lstProductLevelStatus3').focus();
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus3').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator3').selectedItem   && document.getElementById('lstRecordIndicator3').value ==3 && document.getElementById('lstProductLevelStatus3').value !=0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator3').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator3').selectedItem && document.getElementById('lstRecordIndicator3').value == -1 
			&& document.getElementById('lstProductLevelStatus3').value != 0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus3').focus(); }
		});
		return false;
	}
	
	return true;	
	
}
function fnValidateStatusReordInd4(){
	if(dbStatusLevel4 == 9 && document.getElementById('lstProductLevelStatus4').value == 9 && document.getElementById('chk4').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertCannotmodifyadeletedrecord-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus4').focus(); }
		});
		return false;
		}
	if((document.getElementById('lstRecordIndicator4').value == 3 )&& (document.getElementById('chk4').checked == true)){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeletePendingrecordscannotbemodified-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator3').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstProductLevelStatus4').value == 9 && (document.getElementById('chk4').checked == true) ){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus4').focus(); }
		});
		return false;
	}
	if ((!(dbStatusLevel4 == 0)) && (!(document.getElementById('lstProductLevelStatus4').value == 0)) && document.getElementById('chk4').checked == true){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertModifyallowedonlyforActiveRecord-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus4').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator4').selectedItem && document.getElementById('lstRecordIndicator4').value == 2 
			&& document.getElementById('lstProductLevelStatus4').selectedItem && (document.getElementById('lstProductLevelStatus4').value == 1 
					|| document.getElementById('lstProductLevelStatus4').value == 9 || document.getElementById('lstProductLevelStatus4').value == 2)){
		document.getElementById('lstProductLevelStatus4').focus();
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level4' javaScriptEscape='true' />",
		    type:"error", 
		    afterClose: function() { document.getElementById('lstProductLevelStatus4').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator4').selectedItem   && document.getElementById('lstRecordIndicator4').value ==3 && document.getElementById('lstProductLevelStatus4').value !=0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstRecordIndicator4').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordIndicator4').selectedItem && document.getElementById('lstRecordIndicator4').value == -1 
			&& document.getElementById('lstProductLevelStatus4').value != 0){
		$.msgBox({
			title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertAdditionofonlyactiverecordisallowed-Level4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('lstProductLevelStatus4').focus(); }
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
		    	fnSubmitForm("modifyProductLevels.html","frmProductLevels");
		    }
		}
		if(document.getElementById('chk2').checked == true) {
			if(!fnValidateStatusReordInd2()){
				return false;
				}
			else{
				fnSubmitForm("modifyProductLevels.html","frmProductLevels");
			
			}
		}
		if(document.getElementById('chk3').checked == true) {
			if(!fnValidateStatusReordInd3()){
				return false;
			}
			else{
				fnSubmitForm("modifyProductLevels.html","frmProductLevels");
			
			}
		}
		if(document.getElementById('chk4').checked == true) {
		    if(!fnValidateStatusReordInd4()){	
			    return false;
		    }
		    else{
		    	fnSubmitForm("modifyProductLevels.html","frmProductLevels");
			
		    }
		}
		
        }
	}

function fnDelete(){
	
	if(fnValidate('Delete')){
		if((document.getElementById('lstRecordIndicator1').value != 0) && (document.getElementById('chk1').checked == true) ){
					$.msgBox({
					    title:"<message:message code='status' javaScriptEscape='true' />",
					    content:"<message:message code='alertPendingrecordscannotbedeleted-Level1' javaScriptEscape='true' />",
					    type:"error"
					});			
					return false;
				}
		if ((dbStatusLevel1 == 9 ) && (document.getElementById('chk1').checked == true) ){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted-Level1' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if((document.getElementById('lstRecordIndicator2').value != 0)  
				&& (document.getElementById('chk2').checked == true) ){
					$.msgBox({
					    title:"<message:message code='status' javaScriptEscape='true' />",
					    content:"<message:message code='alertPendingrecordscannotbedeleted-Level2' javaScriptEscape='true' />",
					    type:"error"
					});			
					return false;
				}
		if ((dbStatusLevel2 == 9) && (document.getElementById('chk2').checked == true) ){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted-Level2' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if( (document.getElementById('lstRecordIndicator3').value != 0  )
				&& (document.getElementById('chk3').checked == true) ){
					$.msgBox({
					    title:"<message:message code='status' javaScriptEscape='true' />",
					    content:"<message:message code='alertPendingrecordscannotbedeleted-Level3' javaScriptEscape='true' />",
					    type:"error"
					});			
					return false;
				}
		if ((dbStatusLevel3 == 9 ) && (document.getElementById('chk3').checked == true) ){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted-Level3' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if((document.getElementById('lstRecordIndicator4').value != 0)  
				&& (document.getElementById('chk4').checked == true) ){
					$.msgBox({
					    title:"<message:message code='status' javaScriptEscape='true' />",
					    content:"<message:message code='alertPendingrecordscannotbedeleted-Level4' javaScriptEscape='true' />",
					    type:"error"
					});			
					return false;
				}
		if ((dbStatusLevel4 == 9) && (document.getElementById('chk4').checked == true) ){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted-Level4' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		fnSubmitForm("deleteProductLevels.html","frmProductLevels");
	}
}

function fnApprove(){
	if(fnValidate('Approve')){
	     if((document.getElementById('txtMaker1').value == <%=visionUserVb.getVisionId()%>) && (document.getElementById('chk1').checked == true) ){
	    	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertMakercannotapprove-Level1' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;   
           }
	     if((document.getElementById('txtMaker2').value == <%=visionUserVb.getVisionId()%>) && (document.getElementById('chk2').checked == true)  ){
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
         
         if(( document.getElementById('lstRecordIndicator1').value == 0 ) && (document.getElementById('chk1').checked == true)){
        	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlypendingrecordscanbeApproved-Level1' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;  
         }
         if(( document.getElementById('lstRecordIndicator2').value == 0 ) && (document.getElementById('chk2').checked == true)){
        	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlypendingrecordscanbeApproved-Level2' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;  
         }
         if(( document.getElementById('lstRecordIndicator3').value == 0 )  && (document.getElementById('chk3').checked == true) ){
        	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlypendingrecordscanbeApproved-Level3' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;  
         }
         if(( document.getElementById('lstRecordIndicator4').value == 0 )  && (document.getElementById('chk4').checked == true)){
        	 $.msgBox({
				    title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlypendingrecordscanbeApproved-Level4' javaScriptEscape='true' />",
				    type:"error"
				});			
				return false;  
         }
		fnSubmitForm("approveProductLevels.html","frmProductLevels");
	}
}
function fnReject(){
	
	if(fnValidate('Reject')){
		if((document.getElementById('lstRecordIndicator1').value == 0) && (document.getElementById('chk1').checked == true)){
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
		if((document.getElementById('lstRecordIndicator3').value== 0) && (document.getElementById('chk3').checked == true)){
				
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlypendingrecordscanbeRejected-Level3' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if((document.getElementById('lstRecordIndicator4').value== 0) && (document.getElementById('chk4').checked == true)){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlypendingrecordscanbeRejected-Level4' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		
		fnSubmitForm("rejectProductLevels.html","frmProductLevels");
	}
}	
function fnValidate(checkaction){
	var flag = false;
	if((document.getElementById('chk1').checked == true) || (document.getElementById('chk2').checked == true) || (document.getElementById('chk3').checked == true) || (document.getElementById('chk4').checked == true)){
	}else{	
        if(!flag){
		     $.msgBox({
				    title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertErrorproductlevel' javaScriptEscape='true' />",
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
	if(document.getElementById('imgtxtProductLevel01').checked == true) {
		document.getElementById('chk1').checked = "checked";
	}
	if(!stringHasValue(document.getElementById('txtProductLevel01').value)){
		$.msgBox({
			title:"<message:message code='productLevel01' javaScriptEscape='true' />",
		    content:"<message:message code='alertProductLevel01' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function(){ document.getElementById('txtProductLevel01').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductLevel02').value)){
		$.msgBox({
			title:"<message:message code='productLevel02' javaScriptEscape='true' />",
		    content:"<message:message code='alertProductLevel02' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProductLevel02').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductLevel03').value)){
		$.msgBox({
			title:"<message:message code='productLevel03' javaScriptEscape='true' />",
		    content:"<message:message code='alertProductLevel03' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProductLevel03').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductLevel04').value)){
		$.msgBox({
			title:"<message:message code='productLevel04' javaScriptEscape='true' />",
		    content:"<message:message code='alertProductLevel04' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProductLevel04').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductLevel05').value)){
			$.msgBox({
				title:"<message:message code='productLevel05' javaScriptEscape='true' />",
			    content:"<message:message code='alertProductLevel05' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtProductLevel05').focus(); }
			});
			return false;
	}
	if(document.getElementById('lstProductLevelStatus1').value =='-1'){
		document.getElementById('lstProductLevelStatus1').value = '0';
		$('#lstProductLevelStatus1').trigger("liszt:updated");
	}
	
	if(document.getElementById('lstProductLevelStatus2').value =='-1'){
		document.getElementById('lstProductLevelStatus2').value = '0';
		$('#lstProductLevelStatus2').trigger("liszt:updated");
	}
	
	if(document.getElementById('lstProductLevelStatus3').value =='-1'){
		document.getElementById('lstProductLevelStatus3').value = '0';
		$('#lstProductLevelStatus3').trigger("liszt:updated");
	}
	if(document.getElementById('lstProductLevelStatus4').value =='-1'){
		document.getElementById('lstProductLevelStatus4').value = '0';
		$('#lstProductLevelStatus4').trigger("liszt:updated");
	}
	return true;
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryProductLevels.html","frmProductLevels");
}
function fnProductLevels(txtProductLevel01,txtProductLevel01Desc,txtProductLevel02,txtProductLevel02Desc,txtProductLevel03,txtProductLevel03Desc,txtProductLevel04,txtProductLevel04Desc,txtProductLevel05,txtProductLevel05Desc,level,title){
	  var saltToken = "<c:out value='${csrfPreventionSalt}'/>";  
      var productLevel01 = document.getElementById('txtProductLevel01').value;
	  var productLevel02 = document.getElementById('txtProductLevel02').value;
	  var productLevel03 = document.getElementById('txtProductLevel03').value;
	  var productLevel04 = document.getElementById('txtProductLevel04').value;
	  var query="";
	  var queryString ="";
	  if(level == 1){
	  query = "select pa.PRODUCT_ATTRIBUTE as PRODUCT_LEVEL_01,pa.PRODUCT_ATTR_DESCRIPTION as level1Desc,l1.PRODUCT_LEVEL_02,(select PRODUCT_ATTR_DESCRIPTION from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE=l1.PRODUCT_LEVEL_02) as level2Desc,l2.PRODUCT_LEVEL_03,(select PRODUCT_ATTR_DESCRIPTION from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE=l2.PRODUCT_LEVEL_03) as level3Desc,l3.PRODUCT_LEVEL_04,(select PRODUCT_ATTR_DESCRIPTION from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE=l3.PRODUCT_LEVEL_04) as level4Desc,l4.product_level_05,(select PRODUCT_ATTR_DESCRIPTION from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE=l4.product_level_05) as level5Desc,Product_attr_Description from PRODUCT_ATTRIBUTES pa left join PRODUCT_LEVEL_01 l1 on pa.PRODUCT_ATTRIBUTE = l1.PRODUCT_level_01 Left Join PRODUCT_LEVEL_02 l2 on l1.PRODUCT_LEVEL_02 = l2.PRODUCT_LEVEL_02 Left Join PRODUCT_LEVEL_03 l3 on l2.PRODUCT_LEVEL_03 = l3.PRODUCT_LEVEL_03 Left Join PRODUCT_LEVEL_04 l4 on l3.PRODUCT_LEVEL_04 = l4.PRODUCT_LEVEL_04 where PRODUCT_ATTRIBUTE_LEVEL=1 AND pa.PRODUCT_ATTR_STATUS = 0";
	  }
	  else if(level == 2){
	  query = "select pa.PRODUCT_ATTRIBUTE as PRODUCT_LEVEL_02,pa.PRODUCT_ATTR_DESCRIPTION as level2Desc,l2.PRODUCT_LEVEL_03,(select PRODUCT_ATTR_DESCRIPTION from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE=l2.PRODUCT_LEVEL_03) as level3Desc,l3.PRODUCT_LEVEL_04,(select PRODUCT_ATTR_DESCRIPTION from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE=l3.PRODUCT_LEVEL_04) as level4Desc,l4.product_level_05,(select PRODUCT_ATTR_DESCRIPTION from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE=l4.product_level_05) as level5Desc from PRODUCT_ATTRIBUTES pa  Left Join PRODUCT_LEVEL_02 l2 on pa.PRODUCT_ATTRIBUTE = l2.PRODUCT_LEVEL_02 Left Join PRODUCT_LEVEL_03 l3 on l2.PRODUCT_LEVEL_03 = l3.PRODUCT_LEVEL_03 Left Join PRODUCT_LEVEL_04 l4 on l3.PRODUCT_LEVEL_04 = l4.PRODUCT_LEVEL_04 where PRODUCT_ATTRIBUTE_LEVEL=2 AND pa.PRODUCT_ATTR_STATUS =0";
	  }
	  else if(level==3){
	  query = "select pa.PRODUCT_ATTRIBUTE as PRODUCT_LEVEL_03,pa.PRODUCT_ATTR_DESCRIPTION as level3Desc,l3.PRODUCT_LEVEL_04,(select PRODUCT_ATTR_DESCRIPTION from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE=l3.PRODUCT_LEVEL_04) as level4Desc,l4.product_level_05,(select PRODUCT_ATTR_DESCRIPTION from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE=l4.product_level_05) as level5Desc from PRODUCT_ATTRIBUTES pa Left Join PRODUCT_LEVEL_03 l3 on pa.PRODUCT_ATTRIBUTE = l3.PRODUCT_LEVEL_03 Left Join PRODUCT_LEVEL_04 l4 on l3.PRODUCT_LEVEL_04 = l4.PRODUCT_LEVEL_04 where PRODUCT_ATTRIBUTE_LEVEL=3 AND pa.PRODUCT_ATTR_STATUS =0";
	  }
	  else {
	  query = "select pa.PRODUCT_ATTRIBUTE as PRODUCT_LEVEL_04,pa.PRODUCT_ATTR_DESCRIPTION as level4Desc,l4.product_level_05,(select PRODUCT_ATTR_DESCRIPTION from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE=l4.product_level_05) as level5Desc from PRODUCT_ATTRIBUTES pa  Left Join PRODUCT_LEVEL_04 l4 on pa.PRODUCT_ATTRIBUTE = l4.PRODUCT_LEVEL_04 where PRODUCT_ATTRIBUTE_LEVEL=4 AND pa.PRODUCT_ATTR_STATUS =0";
	  }
	   if(stringHasValue(productLevel01) && level==1){
			query =  query+" And PRODUCT_ATTRIBUTE LIKE ___"+productLevel01+"---! "  ;
		}
	    if(stringHasValue(productLevel02) && level==2){
			query =  query+" And PRODUCT_ATTRIBUTE LIKE ___"+productLevel02+"---! ";
		}
	   if(stringHasValue(productLevel03) && level==3){
			query =  query+" And PRODUCT_ATTRIBUTE LIKE ___"+productLevel03+"---! ";
			
		}if(stringHasValue(productLevel04) && level==4){
			query =  query+" And PRODUCT_ATTRIBUTE LIKE ___"+productLevel04+"---! ";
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
		query = query + " ORDER BY PRODUCT_LEVEL_01";
		queryString=queryString+'&header1=Level 1';
		queryString=queryString+'&header3=Description';
		queryString=queryString+'&numberOfCols=10';
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		}
		else if(level == 2){
		query = query + " ORDER BY PRODUCT_LEVEL_02";
		queryString=queryString+'&header1=Level 2';
		queryString=queryString+'&header3=Description';
		queryString=queryString+'&numberOfCols=8';
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		}
		else if(level == 3){
		query = query + " ORDER BY PRODUCT_LEVEL_03";
		queryString=queryString+'&header1=Level 3';
		queryString=queryString+'&header3=Description';
		queryString=queryString+'&numberOfCols=6';
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		}
		else{
		query = query + " ORDER BY PRODUCT_LEVEL_04";
		queryString=queryString+'&header1=Level 4';
		queryString=queryString+'&header3=Description';
		queryString=queryString+'&numberOfCols=4';
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		}
		
		queryString=queryString+'&targetField1=txtProductLevel01';
		queryString=queryString+'&targetField2=txtProductLevel01Desc';
		queryString=queryString+'&targetField3=txtProductLevel02';
		queryString=queryString+'&targetField4=txtProductLevel02Desc';
		queryString=queryString+'&targetField5=txtProductLevel03';
		queryString=queryString+'&targetField6=txtProductLevel03Desc';
		queryString=queryString+'&targetField7=txtProductLevel04';
		queryString=queryString+'&targetField8=txtProductLevel04Desc';
		queryString=queryString+'&targetField9=txtProductLevel05';
		queryString=queryString+'&targetField10=txtProductLevel05Desc';
		queryString=queryString+'&makerName= <message:message code='productLevel' javaScriptEscape='true' /> '+level;
		queryString=queryString+'&query='+query;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;

     	   	 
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
		document.getElementById('chk1').checked = true;
	else if(check == 2)
		document.getElementById('chk1').checked = true;
	else if(check == 3)
		document.getElementById('chk2').checked = true;
		
	else if(check == 4)	
		document.getElementById('chk3').checked = true;
		
	else if(check == 5)	
		document.getElementById('chk4').checked = true;
		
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

function fnClearProductLevel01(){
	if(!stringHasValue(document.getElementById('txtProductLevel01').value)){
		document.getElementById('txtProductLevel01Desc').value = "";	
	}
}
function fnClearProductLevel02(){
	if(!stringHasValue(document.getElementById('txtProductLevel02').value)){
		document.getElementById('txtProductLevel02Desc').value = "";	
	}
}
function fnClearProductLevel03(){
	if(!stringHasValue(document.getElementById('txtProductLevel03').value)){
		document.getElementById('txtProductLevel03Desc').value = "";	
	}
}
function fnClearProductLevel04(){
	if(!stringHasValue(document.getElementById('txtProductLevel04').value)){
		document.getElementById('txtProductLevel04Desc').value = "";	
	}
}
function fnClearProductLevel05(){
	if(!stringHasValue(document.getElementById('txtProductLevel05').value)){
		document.getElementById('txtProductLevel05Desc').value = "";	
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
<form  action="post" name="frmProductLevels" id="frmProductLevels">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="maker" value="<%=productLevelsVb.getProductLevel02Vb().getMaker()!=0?""+productLevelsVb.getProductLevel02Vb().getMaker():""%>"/>
<input type="hidden" name="verifier" value="<%=productLevelsVb.getProductLevel02Vb().getVerifier()!=0?""+productLevelsVb.getProductLevel02Vb().getVerifier():""%>"/>
<input type="hidden" name="dateCreation" id="iddateCreation1" value="<%=productLevelsVb.getProductLevel02Vb().getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=productLevelsVb.getProductLevel02Vb().getDateLastModified()%>"/>
<input type="hidden"  id="iddateCreation2" value="<%=productLevelsVb.getProductLevel02Vb().getDateCreation()%>"/>
<input type="hidden"  id="iddateCreation3" value="<%=productLevelsVb.getProductLevel03Vb().getDateCreation()%>"/>
<input type="hidden"  id="iddateCreation4" value="<%=productLevelsVb.getProductLevel04Vb().getDateCreation()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>


   <table   class="display" cellspacing="1" cellpadding="0" border="0" style="width:100%!important ;border-spacing:1px 0px;margin-top:10px" id="gridtableID">
            <thead>
                <tr style="padding-top:10px">
                  		<th class="ui-state-default" nowrap style='width:3%'><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
  					    <th nowrap class="ui-state-default" colspan="2" style='width:15%'><message:message code="level"/></th>                           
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
		   <td colspan="2" style="color:#000;font-weight: bold;padding-left:15px" nowrap><message:message code="productLevel01"/>&nbsp;<span style="color:red;">*</span>
	    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<input type="text" style="width: 80px;text-transform: uppercase;" autocomplete="off" size="25"  	
			onblur="fnEnterAlphaNumber(event, this);fnClearProductLevel01();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onfocus="selectChecBox(1);"
			maxlength="8" value="<%=productLevelsVb.getProductLevel01Vb().getProductCurrentLevel()%>" id="txtProductLevel01" name="productLevel01Vb.productCurrentLevel" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"class="magimg" id="imgtxtProductLevel01" onclick="selectChecBox(1);fnProductLevels('txtProductLevel01','txtProductLevel01Desc','txtProductLevel02','txtProductLevel02Desc','txtProductLevel03','txtProductLevel03Desc','txtProductLevel04','txtProductLevel04Desc','txtProductLevel05','txtProductLevel05Desc','1','<message:message code='productlevel1' />')"/>
        </td>
        <td align="left">
			<input type="text" style="width: 97.8%" autocomplete="off" size="25" readonly="readonly"
			 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);" 
			maxlength="45" value="<%=productLevelsVb.getProductLevel01Vb().getProductCurrentLevelDesc()%>" id="txtProductLevel01Desc" name="productLevel01Vb.productCurrentLevelDesc" class=" x-form-text x-form-field"/>
		</td>
		<td align="left">
				<select class='chosen-select' name="productLevel01Vb.productLevelStatus" id="lstProductLevelStatus1" style="width:99.3%;" onclick="fnChangedRecord(1);">
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr <productLevelStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) productLevelStatusAC.get(Ctr);
					if (productLevelsVb.getProductLevel01Vb().getProductLevelStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		  </td>
		   <td align="left">
	       <select class='chosen-select' name="productLevel01Vb.recordIndicator" id="lstRecordIndicator1" style="width:99%;">
	       <option name="productLevel01Vb.recordIndicator" value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
				if (productLevelsVb.getProductLevel01Vb().getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		    </td>
		    <td align="center">
		    	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly" id="txtMaker1" name="productLevel01Vb.maker" 
		    	  onFocus="blur();" value="<%=productLevelsVb.getProductLevel01Vb().getMaker()!=0?""+productLevelsVb.getProductLevel01Vb().getMaker():""%>"/>
			</td>
			 <td align="center">
			 	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly"  id="txtVerifier1" name="productLevel01Vb.verifier" 
			 	 onFocus="blur();" value="<%=	productLevelsVb.getProductLevel01Vb().getVerifier()!=0?""+productLevelsVb.getProductLevel01Vb().getVerifier():""%>"/>
			</td>
		   
			 <%if(productLevelsVb.getProductLevel01Vb().getRecordIndicator()!= 1){%>
			 <td align="center">
					<a href="#" onclick="fnReview(1);fnRevDrag();" name="txtView1"  id="txtView1" style=" text-decoration: none;color: gray; cursor: default;">View</a>
			</td>
			<%}else{ %>
			<td align="center">
					<a href="#" onclick="fnReview(1);fnRevDrag();" name="txtView1" id="txtView1" style="cursor:hand;color:#4D6096;" href='#'>View</a>
			</td>
			<%}%>
	     </tr>
	      <tr  class="row1"> 
	    <td align="center"nowrap><input class=checkbox type="checkbox" name="chk2" id="chk2"/></td>
		   <td colspan="2" style="color:#000;font-weight: bold;padding-left:15px" nowrap><message:message code="productLevel02"/>&nbsp;<span style="color:red;">*</span>
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<input type="text" style="width: 80px;text-transform: uppercase;" autocomplete="off" size="25"  	
			onblur="fnEnterAlphaNumber(event, this);fnClearProductLevel02();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onfocus="selectChecBox(2);" 
			maxlength="8" value="<%=productLevelsVb.getProductLevel02Vb().getProductCurrentLevel()%>" id="txtProductLevel02" name="productLevel02Vb.productCurrentLevel" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="selectChecBox(2);fnProductLevels('','','txtProductLevel02','txtProductLevel02Desc','txtProductLevel03','txtProductLevel03Desc','txtProductLevel04','txtProductLevel04Desc','txtProductLevel05','txtProductLevel05Desc','2', '<message:message code='productlevel2' />')" />
        </td>
		<td align="left">
			<input type="text" style="width:97.8%;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=productLevelsVb.getProductLevel02Vb().getProductCurrentLevelDesc()%>" id="txtProductLevel02Desc" name="productLevel02Vb.productCurrentLevelDesc" class=" x-form-text x-form-field"/>
		</td>
		<td align="left">
				<select class='chosen-select' name="productLevel02Vb.productLevelStatus" id="lstProductLevelStatus2" style="width: 99.3%;" onclick="fnChangedRecord(2);">
				<option name="productLevel02Vb.productLevelStatus" value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr <productLevelStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) productLevelStatusAC.get(Ctr);
					if (productLevelsVb.getProductLevel02Vb().getProductLevelStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		  </td>
		  <td align="left">
	       <select class='chosen-select'  name="productLevel02Vb.recordIndicator" id="lstRecordIndicator2" style="width: 99%;">
	       <option name="productLevel02Vb.recordIndicator" value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
				if (productLevelsVb.getProductLevel02Vb().getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		    </td>
		     <td align="center">
		    	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;"  readonly="readonly" id="txtMaker2" name="productLevel02Vb.maker" 
		    	 onFocus="blur();" value="<%=	productLevelsVb.getProductLevel02Vb().getMaker()!=0?""+productLevelsVb.getProductLevel02Vb().getMaker():""%>"/>
			</td>
			 <td align="center">
			 	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly" id="txtVerifier2" name="productLevel02Vb.verifier"
			 	  onFocus="blur();" value="<%=	productLevelsVb.getProductLevel02Vb().getVerifier()!=0?""+productLevelsVb.getProductLevel02Vb().getVerifier():""%>"/>
			</td>
		   <%if(productLevelsVb.getProductLevel02Vb().getRecordIndicator()!= 1){%>
			 <td align="center">
					<a href="#" onclick="fnReview(2);fnRevDrag();" name="txtView2" id="txtView2" style=" text-decoration: none; color: gray; cursor: default;">View</a>
			</td>
			<%}else{ %>
			<td align="center">
					<a href="#" onclick="fnReview(2);fnRevDrag();" name="txtView2" id="txtView2" style="cursor:hand;color:#4D6096;" href='#'>View</a>
			</td>
			<%}%> 
	     </tr>
	     <tr  class="row2">
	    <td nowrap align="center"><input class=checkbox type="checkbox" name="chk3" id="chk3" /></td>
		   <td colspan="2" nowrap style="color:#000;font-weight: bold;padding-left:15px"><message:message code="productLevel03"/>&nbsp;<span style="color:red;">*</span>
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<input type="text" style="width: 80px;text-transform: uppercase;" autocomplete="off" size="25"  	
			onblur="fnEnterAlphaNumber(event, this);fnClearProductLevel03();"onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onfocus="selectChecBox(3);" 
			maxlength="8" value="<%=productLevelsVb.getProductLevel03Vb().getProductCurrentLevel()%>" id="txtProductLevel03" name="productLevel03Vb.productCurrentLevel" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="selectChecBox(3);fnProductLevels('','','','','txtProductLevel03','txtProductLevel03Desc','txtProductLevel04','txtProductLevel04Desc','txtProductLevel05','txtProductLevel05Desc','3', '<message:message code='productlevel3' />')" />
        </td>
		<td nowrap align="left">
			<input type="text" style="width: 97.8%;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=productLevelsVb.getProductLevel03Vb().getProductCurrentLevelDesc()%>" id="txtProductLevel03Desc" name="productLevel03Vb.productCurrentLevelDesc" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap align="left">
				<select class='chosen-select' name="productLevel03Vb.productLevelStatus"  id="lstProductLevelStatus3" style="width: 99.3%;" onclick="fnChangedRecord(3);">
				<option name="productLevel03Vb.productLevelStatus" value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr <productLevelStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) productLevelStatusAC.get(Ctr);
					if (productLevelsVb.getProductLevel03Vb().getProductLevelStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		  </td>
		  <td nowrap align="left">
	       <select class='chosen-select' name="productLevel03Vb.recordIndicator" id="lstRecordIndicator3" style="width: 99%;">
	       <option name="productLevel03Vb.recordIndicator" value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
				if (productLevelsVb.getProductLevel03Vb().getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		    </td>
		     
		     <td align="center">
		    	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly" id="txtMaker3" name="productLevel03Vb.maker" 
		    	 onFocus="blur();" value="<%=productLevelsVb.getProductLevel03Vb().getMaker()!=0?""+productLevelsVb.getProductLevel03Vb().getMaker():""%>"/>
			</td>
			 <td align="center">
			 	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;"readonly="readonly"  id="txtVerifier3" name="productLevel03Vb.verifier" 
			 	 onFocus="blur();" value="<%=productLevelsVb.getProductLevel03Vb().getVerifier()!=0?""+productLevelsVb.getProductLevel03Vb().getVerifier():""%>"/>
			</td>
			 <%if(productLevelsVb.getProductLevel03Vb().getRecordIndicator()!= 1){%>
			 <td align="center">
					<a href="#" onclick="fnReview(3);fnRevDrag();" name="txtView3" id="txtView3" style=" text-decoration: none; color: gray; cursor: default;">View</a>
			</td>
			<%}else{ %>
			<td align="center">
					<a href="#" onclick="fnReview(3);fnRevDrag();" name="txtView3" id="txtView3" style="cursor:hand;color:#4D6096;" href='#'>View</a>
			</td>
			<%}%>
	     </tr>
	       <tr  class="row1">
	    <td nowrap align="center"><input class=checkbox type="checkbox" name="chk4" id="chk4" /></td>
		   <td colspan="2" nowrap style="color:#000;font-weight: bold;padding-left:15px"><message:message code="productLevel04"/>&nbsp;<span style="color:red;">*</span>
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<input type="text" style="width: 80px;text-transform: uppercase" autocomplete="off" size="25"  	
			onblur="fnEnterAlphaNumber(event, this);fnClearProductLevel04();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onfocus="selectChecBox(4);"
			maxlength="8" value="<%=productLevelsVb.getProductLevel04Vb().getProductCurrentLevel()%>" id="txtProductLevel04" name="productLevel04Vb.productCurrentLevel" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="selectChecBox(4);fnProductLevels('','','','','','','txtProductLevel04','txtProductLevel04Desc','txtProductLevel05','txtProductLevel05Desc','4', '<message:message code='productlevel4' />')" />
        </td>
		<td nowrap align="left">
			<input type="text" style="width: 97.8%;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=productLevelsVb.getProductLevel04Vb().getProductCurrentLevelDesc()%>" id="txtProductLevel04Desc" name="productLevel04Vb.productCurrentLevelDesc" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap align="left">
				<select class='chosen-select' name="productLevel04Vb.productLevelStatus" id="lstProductLevelStatus4" style="width: 99.3%;" onclick="fnChangedRecord(4);">
				<option name="productLevel04Vb.productLevelStatus" value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr <productLevelStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) productLevelStatusAC.get(Ctr);
					if (productLevelsVb.getProductLevel04Vb().getProductLevelStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		  </td>
		  <td nowrap align="left">
	       <select class='chosen-select' name="productLevel04Vb.recordIndicator" id="lstRecordIndicator4" style="width: 99%;">
	       <option name="productLevel04Vb.recordIndicator" value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
				if (productLevelsVb.getProductLevel04Vb().getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		    </td>
		    <td align="center">
		    	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;"readonly="readonly"  id="txtMaker4" name="productLevel04Vb.maker" 
		    	 onFocus="blur();" value="<%=productLevelsVb.getProductLevel04Vb().getMaker()!=0?""+productLevelsVb.getProductLevel04Vb().getMaker():""%>"/>
			</td>
			 <td align="center">
			 	<input type="text" style="text-align:center;width: 50px;color:#000;border:0px !important;" readonly="readonly" id="txtVerifier4" name="productLevel04Vb.verifier" 
			 	 onFocus="blur();" value="<%=productLevelsVb.getProductLevel04Vb().getVerifier()!=0?""+productLevelsVb.getProductLevel04Vb().getVerifier():""%>"/>
			</td>
		   
			<%if(productLevelsVb.getProductLevel04Vb().getRecordIndicator()!= 1){%>
			 <td align="center">
					<a href="#" onclick="fnReview(4);fnRevDrag();" name="txtView4" id="txtView4" style=" text-decoration: none; color: gray; cursor: default;">View</a>
			</td>
			<%}else{ %>
			<td align="center">
					<a href="#" onclick="fnReview(4);fnRevDrag();" name="txtView4" id="txtView4" style="cursor:hand;color:#4D6096;" href='#'>View</a>
			</td>
			<%}%>
	     </tr>
	     <tr class="row2">
	    <td nowrap align="center"></td>
		   <td colspan="2" nowrap   style="color:#000;font-weight: bold;padding-left:15px"><message:message code="productLevel05"/>&nbsp;&nbsp;&nbsp;
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<input type="text" style="width: 80px;text-transform: uppercase;" autocomplete="off" size="25"  	
			onblur="fnEnterAlphaNumber(event, this);fnClearProductLevel05();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onfocus="selectChecBox(5);"
			maxlength="8" value="<%=productLevelsVb.getProductLevel04Vb().getProductNextLevel()%>" id="txtProductLevel05" name="productLevel04Vb.productNextLevel" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="fnProductAttribute('txtProductLevel05','txtProductLevel05Desc','5','<message:message code='productlevel5'/>')" />
        </td>
		<td nowrap align="left">
			<input type="text" style="width:  97.8%;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=productLevelsVb.getProductLevel04Vb().getProductNextLevelDesc()%>" id="txtProductLevel05Desc" name="productLevel04Vb.productNextLevelDesc" class=" x-form-text x-form-field"/>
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
			actionType = '<%=ValidationUtil.isValid(productLevelsVb.getPreviousActionType())? productLevelsVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmProductLevels.elements.length;
				for (i=0;i<limit;i++) {
					document.frmProductLevels.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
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
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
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
							<% if (productLevelsVb.getProductLevel01Vb().getMaker() != 0){%> <%=productLevelsVb.getProductLevel01Vb().getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=productLevelsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (productLevelsVb.getProductLevel01Vb().getMaker() != 0){%> <%=productLevelsVb.getProductLevel01Vb().getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=productLevelsVb.getProductLevel01Vb().getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=productLevelsVb.getProductLevel01Vb().getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=productLevelsVb.getProductLevel01Vb().getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (productLevelsVb.getProductLevel01Vb().getVerifier() != 0){%> <%=productLevelsVb.getProductLevel01Vb().getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=productLevelsVb.getProductLevel01Vb().getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (productLevelsVb.getProductLevel01Vb().getVerifier() != 0){%> <%=productLevelsVb.getProductLevel01Vb().getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=productLevelsVb.getProductLevel01Vb().getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=productLevelsVb.getProductLevel01Vb().getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=productLevelsVb.getProductLevel01Vb().getDateLastModified()%>"/>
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