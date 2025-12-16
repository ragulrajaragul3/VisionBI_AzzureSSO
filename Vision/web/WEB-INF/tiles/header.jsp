<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.ProfileData"%>
<%@page import="com.vision.vb.MenuVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
	ArrayList arrListTemp = null;
	ArrayList arrListTopMenu = null;
	ArrayList arrListSubMenu = null;
	String profileAdd  = "N";
	String profileDelete = "N";
	String profileInquiry = "N";
	String profileVerification = "N"; 
	String profileModify = "N";
	String profileUpload = "N";
	VisionUsersVb visionUsersVb = null;
	String screenName  ="";
	String home = "home";
	String logout = "logout";
	String locale = "";
	Boolean skipAuthentication=false;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	else
		visionUsersVb = new VisionUsersVb();
	if(session.getAttribute("menuDetails") != null){
		arrListTemp = (ArrayList)session.getAttribute("menuDetails");
		arrListTopMenu = (ArrayList)arrListTemp.get(0);
		arrListSubMenu = (ArrayList)arrListTemp.get(1);
	}
	int selMenuGroup = -1;
	if(session.getAttribute("selectedMenuGroup") != null){
		String menuGrop = (String)session.getAttribute("selectedMenuGroup");
		selMenuGroup = Integer.parseInt(menuGrop);
		for(int loopCnt = 0; loopCnt<arrListTopMenu.size(); loopCnt++){ 
			ProfileData profileData = (ProfileData)arrListTopMenu.get(loopCnt);
			if(profileData.getMenuGroup() == selMenuGroup){
				profileAdd  = profileData.getProfileAdd();
				profileDelete = profileData.getProfileDelete();
				profileInquiry = profileData.getProfileInquiry();
				profileVerification = profileData.getProfileVerification();
				profileModify = profileData.getProfileModify();
				profileUpload = profileData.getProfileUpload();
			}
		}
	}
	String childMenu  ="";
	if(session.getAttribute("selectedChildMenu") != null){
		childMenu = (String)session.getAttribute("selectedChildMenu");
	}
	if(session.getAttribute("selectedScreenName") != null){
		screenName = (String)session.getAttribute("selectedScreenName");
	}
	if(session.getAttribute("skipAuthentication") != null){
		skipAuthentication = (Boolean)session.getAttribute("skipAuthentication");
	}
	String userRole = visionUsersVb.getUserGroup();
	userRole = userRole.substring(0, 1).toUpperCase()+userRole.substring(1, userRole.length()).toLowerCase();
	locale = (String)session.getAttribute("locale");
	Boolean ssoFlag = (Boolean)session.getAttribute("ssoFlag");
	String ssoBiAppUrl = (String)session.getAttribute("ssoBiAppUrl");
	String ssoSelfbiUrl = (String)session.getAttribute("ssoSelfbiUrl");
	String ssoMdmUrl = (String)session.getAttribute("ssoMdmUrl");
	String ssoDomain = (String)session.getAttribute("ssoDomain");
	String ssoRaUrl = (String)session.getAttribute("ssoRaUrl");
	String ssoDqUrl = (String)session.getAttribute("ssoDqUrl");
	String[] appGlobalProductlst = null; 
	String[] appProductlst = null; 
	Boolean ssbiAvail = false;
	Boolean mdmAvail = false;
	Boolean biAvail = false;
	Boolean dqAvail = false;
	Boolean raAvail = false;
	
	Boolean ssbiEnable = false;
	Boolean mdmEnable = false;
	Boolean biEnable = false;
	Boolean dqEnable = false;
	Boolean raEnable = false;
    if(session.getAttribute("globalProductList") != null){
    	appGlobalProductlst = (String[])session.getAttribute("globalProductList");
    	if(appGlobalProductlst!=null){
			for (int Ctr = 0; Ctr < appGlobalProductlst.length; Ctr++){
				if("BI".equalsIgnoreCase(appGlobalProductlst[Ctr])){
					biAvail = true;
				}else if("MDM".equalsIgnoreCase(appGlobalProductlst[Ctr])){
					mdmAvail = true;
				}else if("SSBI".equalsIgnoreCase(appGlobalProductlst[Ctr])){
					ssbiAvail = true;
				}else if("RA".equalsIgnoreCase(appGlobalProductlst[Ctr])){
					raAvail = true;
				}else if("DQ".equalsIgnoreCase(appGlobalProductlst[Ctr])){
					dqAvail = true;
				}
			}
		}
    }

    if(session.getAttribute("productList") != null){
		appProductlst = (String[])session.getAttribute("productList");
		if(appProductlst!=null){
			for (int Ctr = 0; Ctr < appProductlst.length; Ctr++){
				if("BI".equalsIgnoreCase(appProductlst[Ctr]) && biAvail){
					biEnable = true;
				}else if("MDM".equalsIgnoreCase(appProductlst[Ctr]) && mdmAvail){
					mdmEnable = true;
				}else if("SSBI".equalsIgnoreCase(appProductlst[Ctr]) && ssbiAvail){
					ssbiEnable = true;
				}else if("RA".equalsIgnoreCase(appProductlst[Ctr])  && raAvail){
					raEnable = true;
				}else if("DQ".equalsIgnoreCase(appProductlst[Ctr]) && dqAvail){
					dqEnable = true;
				}
			}
		}
    }
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" 	"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
	<title>Vision</title>
	<meta http-equiv="X-UA-Compatible" content="IE=edge" />
	<meta name="apple-mobile-web-app-capable" content="yes">
	<meta name="mobile-web-app-capable" content="yes">
	<link type="icon" href="images/favicon.ico" rel="shortcut icon">
	<script type="text/javascript" src="js/ext-base.js"></script>
    <script type="text/javascript" src="js/ext-all.js"></script>
	<script type="text/javascript" src="js/jquery-1.9.1.js"></script>
	<script type="text/javascript" src="js/scriptbreaker-multiple-accordion-1.js"></script>
    <script type="text/javascript" src="js/jquery.msgBox.js" ></script>
	<script type="text/javascript" src="js/jquery.corner.js"></script>
	<script type="text/javascript" src="js/StringUtils.js"></script>
	<script type="text/javascript" src="js/jquery.tooltip.js"></script>
	<script type="text/javascript" src="js/jquery.freezeheader.js"></script>
	<script type="text/javascript" src="js/jquery.filtertable.min.js"></script>
	<script type="text/javascript" src="js/jquery-migrate-1.0.0.js"></script>
    <script type="text/javascript" src="js/chosen.jquery.js" ></script>
	<script type="text/javascript" src="js/jquery.dataTables.js"></script>
	<script type="text/javascript" src="js/profilesetup.js"></script>
	<script type="text/javascript" src="js/jquery.datepick.js"></script>
    <script type="text/javascript" src="js/persianDatepicker.js"></script>
	<script type="text/javascript" src="js/JQuery.ui.touch-punch.js"></script>
  <!--   <link href='css/normalize.css' rel='stylesheet' />
        <link href='persian-css/fontawesome/css/font-awesome.min.css' rel='stylesheet' />
        <link href="persian-css/vertical-responsive-menu.min.css" rel="stylesheet" />
        <link href="persian-css/style.css" rel="stylesheet" />
        <link href="persian-css/prism.css" rel="stylesheet" />
 -->
        <link rel="stylesheet" href="persian-css/persianDatepicker-default.css" />
 <!--        <link rel="stylesheet" href="persian-css/persianDatepicker-dark.css" />
        <link rel="stylesheet" href="persian-css/persianDatepicker-latoja.css" />
        <link rel="stylesheet" href="persian-css/persianDatepicker-melon.css" />
        <link rel="stylesheet" href="persian-css/persianDatepicker-lightorang.css" />  -->
	<script type="text/javascript">
	var ssoFlagVar = "<%=ssoFlag%>"
	function fnPersianClose(){
		$('.pdp-default').css('display','none');
	}
	function fnPersianClear(){
		$('.pdp-el').val('');
		$('.pdp-default').css('display','none');
	}

	if ((typeof Range !== "undefined") && !Range.prototype.createContextualFragment)
	{
	    Range.prototype.createContextualFragment = function(html)
	    {
	        var frag = document.createDocumentFragment(),
	        div = document.createElement("div");
	        frag.appendChild(div);
	        div.outerHTML = html;
	        return frag;
	    };
	}
	if (isIE () == 9) {
		$('.x-form-text').css('padding-right','3px');
		$('textarea.x-form-field').css('padding-right','3px');
	}
	if (screen.height <= 768){
		  document.write("<link href='css/vision_768.css' rel='stylesheet' type='text/css'>");
		  document.write("<link href='css/chosen_768.css' rel='stylesheet' type='text/css'>");
	}else{
		  document.write("<link href='css/vision.css' rel='stylesheet' type='text/css'>");
		  document.write("<link href='css/chosen.css' rel='stylesheet' type='text/css'>");
	}

	var nIntervId1;
	var nIntervId2;
	var nIntervId3;
	var nIntervId4;
	var nIntervId5;
	var table=null;
	var buildScheduleDetailsDataT=null;
	$(document).ready(function() {
	     $(document).on("keydown", disableF5);
		  var viewport = new Ext.Viewport({
	         layout:'border',
	         items:[{
	        	   region:'south',
	               contentEl: 'north',
	               id:'partfooter',
	               height: 50,
	               border:false,
	               minSize: 100,
	               maxSize: 200,
	               margins:'5 5 0 5', 
	               cmargins:'5 5 0 5' 
	            }, {
					region:'west',
					id:'west-panel',
					title:'dasdsa',
					contentEl: 'accord',
					split:true,
					width: 200,
					minSize: 175,
					maxSize: 400,
					autoScroll:true,
					collapsible: true,
					margins:'105 0 0 15',
					cmargins:'105 5 0 5',
                    listeners: {
                    	 click: {
                             element: 'el', //bind to the underlying el property on the panel
                             fn: function(){ 
                            	 if(document.getElementById('west-panel')){
             						document.getElementById('west-panel').style.visibility='visible';
             			    	}
                      		 }
                         },
                        collapse: function () {
                            toogleWest();
                        },
                        expand: function () {
                            toogleWest();
                            if(document.getElementById('west-panel')){
          						document.getElementById('west-panel').style.visibility='visible';
          			    	}
                        }
                     }
				},{
					region:'center',
					contentEl: 'center',
					title:screenName,
					id:'partitle',
					split:true,
					autoScroll:true,
					margins:'105 15 0 0',
					cmargins:'105 15 0 0'
	         }]
	     });	

				var panel = Ext.getCmp('west-panel'),
			    region = panel.ownerCt.layout[panel.region];
				region.getCollapsedEl().on('click', function(){
			    if (!panel.collapsed) {
			        region.slideOut();
			    }else{
			    	if(document.getElementById('west-panel-xcollapsed')){
						if(document.getElementById('west-panel-xcollapsed').style.display=="block"){
							document.getElementById('west-panel').style.visibility='hidden';
						}
			    	}
			    }
			});
			
		 var westpanelWidth=$('#west-panel').width();
		 var westpanelConWidth=$('#west-panel > .x-panel-bwrap > .x-panel-body').width();
			if(document.getElementById('west-panel')){
				sessionStorage.setItem("westpanelWidth",westpanelWidth);
				sessionStorage.setItem("westpanelConWidth",westpanelConWidth);
			}
	 if(actionType=="Clear" && sessionStorage.getItem("arg1") ==null){
		 document.getElementById('west-panel').style.display='none';
		 document.getElementById('partitle').style.display='none';
	     $(document).on("keydown", disableF5);
 		 if(document.getElementById('west-panel-xcollapsed')){
			document.getElementById('west-panel-xcollapsed').style.display='none';
		 }
	 }else{
		var child=sessionStorage.getItem("arg1");
		var main=sessionStorage.getItem("arg2");
		var index=sessionStorage.getItem("arg3");
		var currentAction=sessionStorage.getItem("arg4");
		var sel=sessionStorage.getItem("arg5");
		var menuName=sessionStorage.getItem("arg6");
		var menuGroup=sessionStorage.getItem("arg7");
		var tit=sessionStorage.getItem("arg8");

			$('#arrsp1').html('<img src="images/arrow_right_white.png"/>');
			$('#arrsp1').attr('id','');
			$('#arrsp').html('<img src="images/arrow_bottom_white.png"/>');
			
			$( "#accord > #accesscontrol > .topnav" ).each(function() {
				var id=$(this).attr('id');
				$('#'+id+'').css('display','none');
				$('#'+id+' > li > ul').css('display','none');
			});
			$('.grid > ul > li > a#'+index+'').css('display','block');
			document.getElementById('menuDiv'+index).style.display='block';
			
			 $('#west-panel > .x-panel-header > .x-panel-header-text').text(tit); 
			 if(document.getElementById('arrsp')){
				$('#arrsp').html('<img src="images/arrow_right_white.png"/>');
				$('#arrsp').attr('id','arrsp1');
			 }
			document.getElementById('log2content').innerHTML=tit;
			if(selectMenuGroup!=null && selectMenuGroup!="null" && selectMenuGroup.length>0 && varChildMenu!=null && varChildMenu!="null" && varChildMenu.length>0){
				$('ul#menuDiv'+selectMenuGroup+' li a#'+varChildMenu+'').removeAttr('class');
				$('ul#menuDiv'+selectMenuGroup+' li a#'+varChildMenu+'').addClass('acc-normal');
			}
			if(document.getElementById('sp')){
				document.getElementById('sp').innerHTML="";
				$('#sp').remove();
			}
			if(document.getElementById('sp1')){
				document.getElementById('sp1').innerHTML="<img src='images/arrow_right_white.png'/>";
			}
			var name =  $('#menuDiv'+index+' > li > a#a'+main+'').html();
			if(name!='' && name !=undefined){
				if (isIE () == 8) {
					var val=name.split('<SPAN id="arrsp">');
				}else{
					var val=name.split('<span id="arrsp">');
				}
				document.getElementById('log2content').innerHTML=tit+" > "+val[0]+" > " +menuName;
			}else{
				var val=$('#'+child+'').text();
				document.getElementById('log2content').innerHTML=tit+" > "+menuName;
			}
			$('#log2content > span').remove();
	
			var getStyle=$('#partitle').attr('style');
			if(document.getElementById('sp')){
				$('#sp').remove();
			}

			selectMenuGroup=index;
			var cl=	$('ul.grid li a#'+selectMenuGroup+'').attr('class');
			$( "ul.grid li a" ).each(function() {
				var id=$( this ).attr( "id" );
				if(selectMenuGroup==id){
			    	var cl=$('ul.grid li a#'+selectMenuGroup+'').attr('class');
					var src = 'images/'+cl+'_hvr.png';
					$('ul.grid li a#'+selectMenuGroup+'').css('border-radius','3px');
			    	$('ul.grid li a#'+selectMenuGroup+'').css('background-image','url(' + src + ')');
			    	$('ul.grid li a#'+selectMenuGroup+'').css('box-shadow','2px 2px 2px 2px #999');
			    }else{
			    	var cl=$('ul.grid li a#'+id+'').attr('class');
			    	var src = 'images/'+cl+'.png';
			    	$('ul.grid li a#'+id+'').css('background-image','url(' + src + ')');
			    	$('ul.grid li a#'+id+'').css('box-shadow','none');
			    	$('ul.grid li a#'+id+'').css('border-radius','none');
			    }
			});
			
			$('#accesscontrol > ul#menuDiv'+menuGroup+' > li > ul.'+main+'').css("display","block");
			$('#accesscontrol > ul#menuDiv'+menuGroup+' > li > ul.'+main+' > li >a#'+child+'').addClass('active');
			$('#accesscontrol > ul#menuDiv'+menuGroup+' > li > ul.'+main+' > li >a#'+child+'').append('<span  id="sp" style="margin-left: -30px;"><img src="images/diamond.png"/></span>');
			document.getElementById('north').style.display='block';
			if(sessionStorage.getItem("isHomeScreen")!="1"){
			 	Ext.getCmp('west-panel').collapsed = false;
			 	Ext.getCmp('west-panel').toggleCollapse();
			}else{
				document.getElementById('log2content').innerHTML="Home";
			}
	 }
	 if(sessionStorage.getItem("isHomeScreen")=="1"){
		if(document.getElementById('partitle')){
			document.getElementById('partitle').style.display="block";
		}
	    if(document.getElementById('west-panel-xcollapsed')){
		   document.getElementById('west-panel-xcollapsed').style.display='none';
	    }
		sessionStorage.removeItem("isHomeScreen");
	 }
 
	   $(window).resize(function(){
			var cenH=$('#center').parent().height();
			var mvH=0;
			 if($('#divMakerVerifierInner').length>0){
				mvH=$('#divMakerVerifierInner').height();
			}else{
				mvH=65;
			} 
			var dataH=cenH - mvH+"px";
			$('#mainDiv').css('height',dataH);
		});  
	});	

	function disableF5(e) { if ((e.which || e.keyCode) == 116) e.preventDefault(); };
	//function disableF5(e) { if ((e.which || e.keyCode) == 0 || (e.which || e.keyCode) == 0) e.preventDefault(); };

	function toogleWest(){
		if($('#gridtableID_wrapper').length>0){
			if(table){
				if(table.length>0){
					table.fnAdjustColumnSizing(false);
					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
				}
			}
			if(buildScheduleDetailsDataT){
				if(buildScheduleDetailsDataT.length>0){
					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
				}
			}
		}
	}
	var timeoutID;
	var timeoutID2;
	function setup() {
	    this.addEventListener("mousedown", resetTimer, false);
	    this.addEventListener("keypress", resetTimer, false);
	    startTimer();
	}
	setup();
	function startTimer() {
		<%HttpSession httpses = request.getSession();
			int sessionTime = 30;
			if(ValidationUtil.isValid(httpses.getAttribute("SessionTime"))){
				sessionTime = Integer.parseInt((String)httpses.getAttribute("SessionTime"));
			}
			sessionTime = sessionTime * 60 * 1000;
		%>
	    timeoutID = window.setTimeout(fnLogOutSession, <%=sessionTime - 60000%>);
	}
	var counter = 60;
	function fnLogOutSession(){
		counter = 60;
		$.msgBox({
			title: 'Session Expiration Warning',
		    content:"<message:message code='yourSessionHasBeenExpired'/>",
		    type: "warning",
		    afterShow: function () {
		    	$('.msgBoxContent > p > span > #sessionTimeoutCountdown').html(counter);
		    	timeoutID2=setTimeout(doLogOut,1000);
		    },
		    buttons: [{ value: "<message:message code='ok' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='ok' javaScriptEscape='true' />") {
		        	resetTimer();
		        }
		    }
		});
	}
    function doLogOut() { 
        if (counter == 1) {
        	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
        	$('#frmHeader #csrfPreventionSalt').val(saltToken);
    		document.frmHeader.action='welcome.htm?logout=true&csrfPreventionSalt='+saltToken;
			document.frmHeader.method="POST";
			document.frmHeader.submit();
			if(<%=skipAuthentication%> == true){
				if(ssoFlagVar== true || ssoFlagVar=="true"){
    				clearRedirectSso();
    			}else{
    				window.close();
    			}
        	}else{
        		setTimeout(function () { 
        			if(ssoFlagVar== true || ssoFlagVar=="true"){
    					clearRedirectSso();
	    			}else{
	    				window.close();
	    			}
        		}, 1000);
	        }
      		return;
        }
    	$('.msgBoxContent > p > span > #sessionTimeoutCountdown').html(counter);
        timeoutID2=setTimeout(doLogOut,1000);
        counter--;
    }
    function clearRedirectSso(){
    	sessionStorage.setItem("isFirstTimeLogin","");
    	sessionStorage.setItem("isHomeScreen","");
    	sessionStorage.setItem("ssoFlagVar","");
    	sessionStorage.setItem("ssoFallBackUrlVar","");
    	sessionStorage.setItem("ssoBiAppUrlVar","");
    	delete_cookie('accessToken');
        delete_cookie('refreshToken');
        redirectSSO();
    }
	function resetTimer(){
	    window.clearTimeout(timeoutID);
	    window.clearTimeout(timeoutID2);
	    startTimer();
	}
	
</script>
</head>
<body>
	<div id="getScript">
    <script type="text/javascript">
	    var dynamicRowsSize = 0;
	    var actionType = "Clear";
	    var previousActionType = "";
	    var screenVerificationReqd = 'N';
	    var currentMaker = '<%=visionUsersVb.getVisionId()%>'
	    var pAdd  = '<%= profileAdd %>';
	    var pDelete = '<%= profileDelete %>';
	    var pInquiry ='<%= profileInquiry %>';
	    var pVerification = '<%= profileVerification %>';
	    var pModify = '<%= profileModify %>';
	    var pUpload = '<%= profileUpload %>';
	    var selectMenuGroup = '<%=selMenuGroup%>';
	    var varChildMenu  = '<%= childMenu %>';
	    var screenName = '<%= screenName %>';
	    var ssoDomain = '<%=ssoDomain%>';
	    var recordMaker = 0;
	    var recordIndicator = 0;
	    var actionSeverity = 'S';
	    var isReviewWindowOpen = false;
	    var isSpecialScreen = false;
	    var isReadOnlyScreen = false;
	    var isReadonly = false;
	    var isTabScreen = false;
	    var isForecastTabScreen = false;
	    var isScreenSpecific=false;
	    var isSpecialTabScreen=false;
	    var isGroupScreen = false;
	    var isNoOpsProfile = false;
        var isComReadOnlyScreen=false;
	    var mainMaker = 0;
	    var status = 0;
	    var revEnable = false;
	    var isDbpScreen = false;
	    var isKpiProcessScreen = false;
	    var oldStatus = 0;
	    var userStaffId = "";
	    var currentStaffId = "";
	    var postCount = 0;
	    var pendCount = 0;
	    var isDataCorrectionScreenProfile = false;
	    var adjSource = 0;
	    var unAuthDetCount = 0;
	    var count=0;
	    var PendingDetailCount = 0;
	    var isAllocationProfile = false;
	    var isBuildScheduleProfile = false;
	    var isAdfScheduleProfile = false;
	    var isGenericBuildProfile = false;
	    if(screenName==''){
	    	screenName='&nbsp;';
	    }
	    var addProfile = (pAdd == 'Y'? true : false);
	    // Update Restrictions 
	    var updateRestriction = "<%=visionUsersVb.getUpdateRestriction()%>";
		var updateRestLegalVehicle = "<%=visionUsersVb.getLegalVehicle()%>";
    	var updateRestCountry = "<%=visionUsersVb.getCountry()%>";
    	var updateRestLeBook = "<%=visionUsersVb.getLeBook()%>";
    	var updateRestRegionProvince  = "<%=visionUsersVb.getRegionProvince()%>";
    	var updateRestBusinessGroup  = "<%=visionUsersVb.getBusinessGroup()%>";
    	var updateRestVisionSbu  = "<%=visionUsersVb.getSbuCode()%>";
    	var updateRestOucAttribute  = "<%=visionUsersVb.getOucAttribute()%>";
    	var updateRestProductSuperGroup = "<%=visionUsersVb.getProductSuperGroup()%>";
    	var updateRestProductAttribute = "<%=visionUsersVb.getProductAttribute()%>";
    	var updateRestAccountOfficer = "<%=visionUsersVb.getAccountOfficer()%>";
    	var visionOuc = "<%=visionUsersVb.getOucAttribute()%>";
    	var enableWidgets = "<%=visionUsersVb.getEnableWidgets()%>";
    	var mappingsAllowed = true;
    	var isGroupSpecialScreen = false;
    	var isVisionUploadProfile = false;
    	var pendingExits = false;
    	var approveExits = false;
    	var isRemapScreen = false;
    	var isAppraisalReport = false;
    	var isPlanningProfile = false;
    	var countofUnAuthLines = 0;
    	var countofUnAuthOuc = 0;
    	var countofUnAuthTab = 0;
    	var isKpiFunctionScreen = false;
    	var isSurveyFormScreen = false;
    	var isSelfAppraisalScreen = false;
	</script>
	</div>
<script>

var size1 = <%=arrListTopMenu.size()%>;
function fnSetTitle(string, index){
 	var seswestpanelWidth=sessionStorage.getItem("westpanelWidth");
	var seswestpanelConWidth=sessionStorage.getItem("westpanelConWidth");
	var westpanelWidth=$('#west-panel').width();
	if(westpanelWidth==0){
		document.getElementById('west-panel').style.width=seswestpanelWidth+"px";
		$('#west-panel').width(seswestpanelWidth+"px");
		$('#west-panel > .x-panel-bwrap > .x-panel-body').width(seswestpanelConWidth+"px");
	} 
	
	sessionStorage.removeItem("arg1");
	sessionStorage.removeItem("arg2");
	sessionStorage.removeItem("arg3");
	sessionStorage.removeItem("arg4");
	sessionStorage.removeItem("arg5");
	sessionStorage.removeItem("arg6");
	sessionStorage.removeItem("arg7");
	
	$('#arrsp1').html('<img src="images/arrow_right_white.png"/>');
	$('#arrsp1').attr('id','');
	$('#arrsp').html('<img src="images/arrow_bottom_white.png"/>');
	
	$( "#accord > #accesscontrol > .topnav" ).each(function() {
		var id=$(this).attr('id');
		$('#'+id+'').css('display','none');
		$('#'+id+' > li > ul').css('display','none');
	});
	$('.grid > ul > li > a#'+index+'').css('display','block');
	document.getElementById('menuDiv'+index).style.display='block';

	 $('#west-panel > .x-panel-header > .x-panel-header-text').text(string); 
	 if(document.getElementById('arrsp')){
		$('#arrsp').html('<img src="images/arrow_right_white.png"/>');
		$('#arrsp').attr('id','arrsp1');
	 }
	document.getElementById('log2content').innerHTML=string;
	if(selectMenuGroup!=null && selectMenuGroup!="null" && selectMenuGroup.length>0 && varChildMenu!=null && varChildMenu!="null" && varChildMenu.length>0){
		$('ul#menuDiv'+selectMenuGroup+' li a#'+varChildMenu+'').removeAttr('class');
		$('ul#menuDiv'+selectMenuGroup+' li a#'+varChildMenu+'').addClass('acc-normal');
	}
	if(document.getElementById('sp')){
		document.getElementById('sp').innerHTML="";
		$('#sp').remove();
	}
	if(document.getElementById('sp1')){
		document.getElementById('sp1').innerHTML="<img src='images/arrow_right_white.png'/>";
	}
	 document.getElementById('center').innerHTML="";
	 document.getElementById('west-panel').style.display='block';
	 document.getElementById('partitle').style.display='none';
	 document.getElementById('partfooter').style.display='none';
	 
	 if(document.getElementById('west-panel-xcollapsed')){
		document.getElementById('west-panel-xcollapsed').style.display='none';
	 }
	 if(document.getElementById("west-panel")){
			if(document.getElementById('west-panel').style.visibility=='' ){
				if(document.getElementById("west-panel-xcollapsed")){
					if(document.getElementById('west-panel-xcollapsed').style.visibility=='' ){
					}else{
						if(document.getElementById('west-panel').style.visibility=='visible'){
							Ext.getCmp('west-panel').toggleCollapse();
						}
					}
				 }else{
				 }
			}	
		}
		document.getElementById('setMenu').value="Menu"; 
		selectMenuGroup=index;
		var cl=	$('ul.grid li a#'+selectMenuGroup+'').attr('class');
		$( "ul.grid li a" ).each(function() {
			var id=$( this ).attr( "id" );
			if(selectMenuGroup==id){
			    	var cl=$('ul.grid li a#'+selectMenuGroup+'').attr('class');
					var src = 'images/'+cl+'_hvr.png';
					$('ul.grid li a#'+selectMenuGroup+'').css('border-radius','3px');
			    	$('ul.grid li a#'+selectMenuGroup+'').css('background-image','url(' + src + ')');
			    	$('ul.grid li a#'+selectMenuGroup+'').css('box-shadow','2px 2px 2px 2px #999');
			    }else{
			    	var cl=$('ul.grid li a#'+id+'').attr('class');
			    	var src = 'images/'+cl+'.png';
			    	$('ul.grid li a#'+id+'').css('background-image','url(' + src + ')');
			    	$('ul.grid li a#'+id+'').css('box-shadow','none');
			    	$('ul.grid li a#'+id+'').css('border-radius','none');
			    }
		});
		  if(document.getElementById('west-panel')){
				document.getElementById('west-panel').style.visibility='visible';
				document.getElementById('west-panel').style.display='block';
		    	document.getElementById('west-panel-xcollapsed').style.display='none';
			    setTimeout(function () {
			    	 if(document.getElementById('partitle')){
			    		 if(document.getElementById('partitle').style.display=='block'){
						    	document.getElementById('west-panel-xcollapsed').style.display='block';
				    			 document.getElementById('west-panel').style.display='none';
				    			 if(document.getElementById('west-panel-xcollapsed')){
						 		 	 var width=$('#west-panel-xcollapsed').width();
						 		 	 if(width==0){
						 		 		var width=$('#partitle').width();
						 		 		var actWidth=width-20+"px";
						 		 		$('#partitle').css('width',actWidth);
						 		 	 }
					 		    }
			    		 }else{
			    			 document.getElementById('west-panel').style.display='block';
						    	document.getElementById('west-panel-xcollapsed').style.display='none';
			    		 }
			    	   }
				},1000);
		 }
		  $('.log2contentprompt').css('display','none');
	     return false; 
}

function fnLanding(){
	selectMenuGroup="0";
	 if(document.getElementById('west-panel-xcollapsed')){
		 document.getElementById('west-panel-xcollapsed').style.display='none';
	   }
	   
	sessionStorage.setItem("isHomeScreen","1");
	$( "ul.grid li a" ).each(function() {
		var id=$( this ).attr( "id" );
    	var cl=$('ul.grid li a#'+id+'').attr('class');
    	var src = 'images/'+cl+'.png';
    	$('ul.grid li a#'+id+'').css('background-image','url(' + src + ')');
    	$('ul.grid li a#'+id+'').css('box-shadow','none');
    	$('ul.grid li a#'+id+'').css('border-radius','none');
	});
	
	var c=$('ul.grid li a#hom').attr( 'class' );
 	var src = 'images/'+c+'_hvr.png';
	$('ul.grid li a#hom').css('box-shadow','2px 2px 2px 2px #999');
	
	document.getElementById('log1').style.display='none';
	document.getElementById('log2').style.display='block';
	document.getElementById('log2content').innerHTML='Home';

	if(document.getElementById('partitle')){
		document.getElementById('partitle').style.display='none';
	}
	if(document.getElementById('west-panel')){
		document.getElementById('west-panel').style.display='none';
	}
	if(document.getElementById('partfooter')){
		document.getElementById('partfooter').style.display='none';
	}
	if(document.getElementById('west-panel-xsplit')){
		document.getElementById('west-panel-xsplit').style.display='none';
	}
	sessionStorage.setItem("isFirstTimeLogin","1");
	document.getElementById('center').innerHTML="";
	/* document.getElementById('dialog').style.display='block';
    document.getElementById('dialog_overlay').style.display='block';
    document.frmHeader.action="loadWidgetData.html";
	document.frmHeader.method="POST";
	document.frmHeader.submit();
    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	document.getElementById('center').style.display='block'; */
	
	 var reqString= $("#frmHeader").serialize();
     $.ajax({ url: 'loadWidgetData.html',
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 data:reqString,
		 	 headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
		 		document.getElementById('dialog').style.display='block';
			  	document.getElementById('dialog_overlay').style.display='block';
	 		 	document.getElementById('center').style.display='block';
				sessionStorage.setItem("isFirstTimeLogin","1"); 
  	 	 	 },complete: function (){
  	 	 	 	$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
				document.getElementById('center').style.display='block';
 	         },success: function(output) {
			 	var newHTML = document.open("text/html", "replace"); 
          			newHTML.write(output); 
          			newHTML.close(); 
	 		 }
		 }); 

}

var ajx_req1;
function fnScreenAudit(currentAction, menuName, menuGroup){
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
  	var queryString='';
    queryString=queryString+'menuGroup='+menuGroup;
	queryString=queryString+'&menuProgram='+currentAction;
	queryString=queryString+'&menuName='+menuName;
	    ajx_req1= $.ajax({ url: 'insertScreenClickAudit.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 		headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 		beforeSend: function (){
      	 	  },complete: function (){
     	      },
		 	  success: function(output) {
			 	// alert("output : "+output);
	 			}
		  });

}
function fnLoadScreen(child,main,index, currentAction,sel, menuName, menuGroup){
	fnScreenAudit(currentAction, menuName, menuGroup);
	sessionStorage.setItem("screenTitle",""+menuName);
	var syn=child.substring(0,6);
	if(syn!="anchor"){
		if(document.getElementById('arrsp')){
			$('#arrsp').parent().attr('id');
			var getPar=$('#arrsp').parent().attr('id');
			getPar.substring(1);
			$('#menuDiv'+index+' > li  > ul.'+getPar.substring(1)+'').css('display','none');
			$('#arrsp').html('<img src="images/arrow_right_white.png"/>');
			$('#arrsp').attr('id','');
		 }
	}
	var tit=$('#west-panel > .x-panel-header > .x-panel-header-text').text();
	var name =  $('#menuDiv'+index+' > li > a#a'+main+'').html();
	if(name!='' && name !=undefined){
		if (isIE () == 8) {
			var val=name.split('<SPAN id="arrsp">');
		}else{
			var val=name.split('<span id="arrsp">');
		}
		document.getElementById('log2content').innerHTML=tit+" > "+val[0]+" > " +menuName;
	}else{
		var val=$('#'+child+'').text();
		document.getElementById('log2content').innerHTML=tit+" > "+menuName;
	}
	$('#log2content > span').remove();
	var getStyle=$('#partitle').attr('style');
	if(document.getElementById('sp')){
		$('#sp').remove();
		if($('#'+child+'').attr('class')!="acc-normal"){
			$('#'+child+'').attr('class','');
		}
	}
	if($('#accesscontrol > ul#menuDiv'+menuGroup+' > li > ul.'+main+' > li >a#'+child+'').length>0){
		$('#accesscontrol > ul#menuDiv'+menuGroup+' > li > ul.'+main+' > li >a#'+child+'').addClass('active');
		$('#accesscontrol > ul#menuDiv'+menuGroup+' > li > ul.'+main+' > li >a#'+child+'').append('<span  id="sp" style="margin-left: -30px;"><img src="images/diamond.png"/></span>');
	}else{
		var cl=$('#accesscontrol > ul#menuDiv'+menuGroup+' > li >a#'+child+'').attr('class');
		if(cl=="" || cl===undefined){
			$('#accesscontrol > ul#menuDiv'+menuGroup+' > li >a#'+child+'').addClass('acc-normal active');
		}else{
			$('#accesscontrol > ul#menuDiv'+menuGroup+' > li >a#'+child+'').addClass('active');
		}
		$('#accesscontrol > ul#menuDiv'+menuGroup+' > li >a#'+child+'').append('<span  id="sp" style="margin-left: -20px;"><img src="images/diamond.png"/></span>');
		
	}
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		  	var queryString='';
		    queryString=queryString+'selectedMenuGroup='+menuGroup;
			queryString=queryString+'&selectedChildMenu='+sel;
			queryString=queryString+'&selectedScreenName='+menuName;
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
			
			 if(ajx_req1){
		 	  	ajx_req1.abort();
		     }
		    ajx_req1= $.ajax({ url: currentAction,
 		 		 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 		 data:queryString,
 		 		 headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 		 beforeSend: function (){
 	 		 		 $(this).addClass('active');
 	 		 		 $('#partitle > .x-panel-header > .x-panel-header-text').html(menuName);
       		   		 showProgressBar();
	 	 		 },complete: function (){
	 	 			$('#partfooter > .x-panel-bwrap > .x-panel-body').css('height','50px');
	 		 		var cenH=$('#west-panel > .x-panel-bwrap >.x-panel-body').height();
		 		 	Ext.getCmp('west-panel').collapsed = false;
		 		 	Ext.getCmp('west-panel').toggleCollapse();
		 		  if(document.getElementById('west-panel-xcollapsed')){
			 		 	 var width=$('#west-panel-xcollapsed').width();
			 		 	 if(width==0){
			 		 		var width=$('#partitle').width();
			 		 		var actWidth=width-20+"px";
			 		 		$('#partitle').css('width',actWidth);
			 		 	 }
		 		    } 
			 		 
		 	 		if($('#gridtableID_wrapper').length>0){
		 	 			if(table){
		 	 				if(table.length>0){
		 	 					table.fnAdjustColumnSizing(false);
		 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
		 	 				}
		 	 			}
		 	 			if(buildScheduleDetailsDataT){
		 	 				if(buildScheduleDetailsDataT.length>0){
		 	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		 	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
		 	 				}
		 	 			}
		 	 		}
		 	 		var w=$('#center').parent().width();
			 		var actW=w-40;
			 		var aw=(actW)/2;
			 		if(document.getElementById('divPieChart')){	
			 			$('#divPieChart').css('width',aw);
			 			loadCreatPi3d();
			 	 	}
				 	if(document.getElementById('divStackColumnChart')){	
						$('#divStackColumnChart').css('width',aw);
						loadCreatStackColumn3d();
				 	}
					//Enable Below Lines for Resize Window
		 	 		var cenH=$('#center').parent().height();
					var mvH=0;
					 if($('#divMakerVerifierInner').length>0){
						mvH=$('#divMakerVerifierInner').height();
					}else{
						mvH=10;
					} 
					var dataH=cenH - mvH+"px";
					$('#mainDiv').css('height',dataH);
		          	hideProgressBar();
	 	 	  	    sessionStorage.setItem("popup","");
		 	 	  	if (isIE () == 9) {
		 	 			$('.x-form-text').css('padding-right','3px');
		 	 			$('textarea.x-form-field').css('padding-right','3px');
		 	 		}
			 },success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 var el = document.createElement( 'div' );
 	 	             el.innerHTML = output;
 	 	             var out1 = $(el).find('#center').html();
 	 	             var out2 = $(el).find('#footer').html();
 	 	             var out3 = $(el).find('#getScript').html();
 	 	   	      	 $('#getScript').html(out3);
 	 	             document.getElementById('partfooter').style.display='block';
 	 	   	      	 $('#center').html(out1);
	 	   	    	 testScript(); 
	 	   	      	 document.getElementById('north').style.display='block';
 	 	   	      	 document.getElementById('partitle').style.display='block';
 			      }
 	 			},error: function (jqXHR, status, err) {
	 	   	      	 document.getElementById('partitle').style.display='block';
 	 				 $('#center').html("");
 	 				 if(err == "Not Found"){
 	 				 	showAlert("Info", "Invalid Menu", "info", '');
 	 				 }else{
 	 					showAlert("Error", "Network Error", "error", '');
 	 	 			 }
 	 				 
 	 	 		} 
 		  }); 
}

function fnLogout(){
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	$.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
	    content:"<message:message code='alertDoYouWantToCloseThisApplication' javaScriptEscape='true' />?",
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
	        	ajx_req1= $.ajax({ url: 'welcome.htm?logout=true&csrfPreventionSalt='+saltToken,
			   	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			   	 	 beforeSend: function (){
			   		     showProgressBar();
			   	 	 },complete: function (){
			         		hideProgressBar();
			   		 },success: function(output) {
			   		 	 if(output!="" && output!="0"){
			   			 	 var el = document.createElement( 'div' );
			   	             el.innerHTML = output;
			   		      }
			   			} 
			   	  }); 
		        	/* document.frmHeader.action='welcome.htm?logout=true';
		        	document.frmHeader.method="POST";
		        	document.frmHeader.submit(); */
	        	if(<%=skipAuthentication%> == true){
	        		if(ssoFlagVar== true || ssoFlagVar=="true"){
        				clearRedirectSso();
        			}else{
        				window.close();
        			}
	        	}else{
	        		setTimeout(function () {
	        			if(ssoFlagVar== true || ssoFlagVar=="true"){
	        				clearRedirectSso();
	        			}else{
	        				window.close();
	        			}
	        			}, 1000);
		        }
	        }
	    }
	});	
    return false;
}

function changeLanguage() {
	var lang = document.getElementById("locale");
	self.location = "welcome.htm?locale=" + lang.value;
}
</script>
<form  method="post" name="frmHeader">
<input type="hidden" id="menuGroup" name="selectedMenuGroup"/>
<input type="hidden" id="childMenu" name="selectedChildMenu"/>
<input type="hidden" id="screenName" name="selectedScreenName"/>
<input type="hidden" id="setMenu" name="setMenu" value=""/>
<input type="hidden" name="csrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
		
<script type="text/javascript" src="js/examples.js"></script>
	<div id="dialog" style="display:none;">
	</div>
	<div id="dialog_overlay" style="display:none;">
	</div>
	
	<div id="adminheader"  style="display:none;">
			<div id="log" style="display:none;"><p id="logtext"><img src="images/logo.png" style="margin-top:5px"/></p></div>
			<div id="tew">
				<div class="alignleft"  style="position: relative;">
					<div class="container">
						<ul class="grid" >
							<li style="border-right:0px !important;">
								<a id="Logo" class="Logo" title="Vision" href="#" style="cursor: pointer; width:190px; margin-left:15px;margin-top:5px;box-shadow:0;!important"></a>
							</li>
								<li><a id="hom" class="Home" title="Home" onclick="fnLanding();" style="cursor:pointer;"></a></li>				
									<%for(int idx = 0; idx<arrListTopMenu.size(); idx++){ 
										ProfileData profileData = (ProfileData)arrListTopMenu.get(idx);
										String tilte = profileData.getMenuItem();//.replaceAll(" ", "_");
									 %>
								<li>
								<a class="<%=profileData.getMenuIcon()%>" id='<%=profileData.getMenuGroup()%>' title='<%=profileData.getMenuItem()%>' style="cursor:pointer;" onclick="fnSetTitle('<%=tilte%>',<%=profileData.getMenuGroup()%>)"></a>
								<%-- <% if(profileData.getMenuGroup() == 0){%>
									<a class="<%=profileData.getMenuIcon()%>" id='<%=profileData.getMenuGroup()%>' title='<%=profileData.getMenuItem()%>' style="cursor:pointer;" onclick="fnSetTitle('<%=tilte%>',<%=profileData.getMenuGroup()%>)"></a>
								<%} else if(profileData.getMenuGroup() == 1){ %>
									<a class="<%=profileData.getMenuIcon()%>" id='<%=profileData.getMenuGroup()%>' title='<%=profileData.getMenuItem()%>' style="cursor:pointer;" onclick="fnSetTitle('<%=tilte%>',<%=profileData.getMenuGroup()%>)"></a>
								<%} else if(profileData.getMenuGroup() == 2){ %>
									<a class="<%=profileData.getMenuIcon()%>" id='<%=profileData.getMenuGroup()%>' title='<%=profileData.getMenuItem()%>' style="cursor:pointer;"  onclick="fnSetTitle('<%=tilte%>',<%=profileData.getMenuGroup()%>)"></a>
								<%} else if(profileData.getMenuGroup() == 3){ %>
									<a  class="<%=profileData.getMenuIcon()%>" id='<%=profileData.getMenuGroup()%>' title='<%=profileData.getMenuItem()%>' style="cursor:pointer;" onclick="fnSetTitle('<%=tilte%>',<%=profileData.getMenuGroup()%>)"></a>
								<%} else if(profileData.getMenuGroup() == 4){ %>
									<a class="<%=profileData.getMenuIcon()%>" id='<%=profileData.getMenuGroup()%>' title='<%=profileData.getMenuItem()%>' style="cursor:pointer;"  onclick="fnSetTitle('<%=tilte%>',<%=profileData.getMenuGroup()%>)"></a>
								<%}else if(profileData.getMenuGroup() == 5){ %>
									<a class="<%=profileData.getMenuIcon()%>" id='<%=profileData.getMenuGroup()%>' title='<%=profileData.getMenuItem()%>' style="cursor:pointer;"  onclick="fnSetTitle('<%=tilte%>',<%=profileData.getMenuGroup()%>)"></a>
								<%} else if(profileData.getMenuGroup() == 6){ %>
									<a class="<%=profileData.getMenuIcon()%>" id='<%=profileData.getMenuGroup()%>' title='<%=profileData.getMenuItem()%>' style="cursor:pointer;"  onclick="fnSetTitle('<%=tilte%>',<%=profileData.getMenuGroup()%>)"></a>
								<%} else if(profileData.getMenuGroup() == 7){ %>
									<a class="<%=profileData.getMenuIcon()%>" id='<%=profileData.getMenuGroup()%>' title='<%=profileData.getMenuItem()%>' style="cursor:pointer;"  onclick="fnSetTitle('<%=tilte%>',<%=profileData.getMenuGroup()%>)"></a>
								<%} %> --%>
								</li>
							<%} %>
						</ul>
					</div>
				</div>
				<div class="alignright" style="position: relative;">
					 <table border="0" cellpadding="5" style=" margin-top: 6px;">
					 <%if(ssoFlag==true){ %>
					 <tr>
						 <td>
							 <div class="dropdown"> 
			           			 <button class="dropbtn">
			           			 <a href="#" title="Vision Suite">
			           			 <svg xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" version="1.1" id="Capa_1" x="0px" y="0px" viewBox="0 0 309.023 309.023" style="enable-background:new 0 0 309.023 309.023;" xml:space="preserve">
									<g>
										<path d="M221.621,50.647c-0.276-2.496-1.837-4.716-4.11-5.867L157.901,14.58c-2.131-1.08-4.648-1.08-6.779,0L91.51,44.778   c-2.521,1.277-4.11,3.863-4.11,6.69v0.001v0.001v50.312L4.28,142.215c-2.496,1.187-4.138,3.65-4.272,6.411   c-0.134,2.762,1.262,5.372,3.632,6.794l52.411,31.449v54.938c0,2.83,1.593,5.419,4.118,6.694l90.96,45.946   c1.063,0.537,2.223,0.806,3.382,0.806c1.159,0,2.318-0.269,3.382-0.806l90.959-45.946c2.525-1.275,4.118-3.864,4.118-6.694v-54.938   l52.411-31.449c2.371-1.422,3.767-4.032,3.633-6.794c-0.134-2.761-1.775-5.224-4.271-6.41l-83.122-40.438V50.647z M228.855,122.3   l-7.233,3.632v-7.317L228.855,122.3z M154.512,29.678l43.014,21.792l-43.014,21.791l-43.016-21.793L154.512,29.678z    M87.399,118.616v7.314l-7.23-3.63L87.399,118.616z M23.356,149.758l40.104-19.061l76.048,38.18l-40.302,26.395L23.356,149.758z    M147.012,275.563l-75.96-38.37V195.87l24.471,14.684c1.189,0.714,2.525,1.069,3.859,1.069c1.433,0,2.863-0.41,4.109-1.226   l43.521-28.503V275.563z M154.512,159.624l-52.112-26.163V63.675l48.723,24.684c1.065,0.54,2.227,0.81,3.39,0.81   c1.162,0,2.324-0.27,3.39-0.81l48.72-24.682v69.785L154.512,159.624z M237.971,237.193l-75.959,38.37v-93.668l43.519,28.503   c1.246,0.816,2.677,1.226,4.109,1.226c1.334,0,2.67-0.355,3.859-1.069l24.472-14.685V237.193z M209.814,195.272l-40.301-26.395   l76.048-38.181l40.105,19.061L209.814,195.272z"/>
									</g>
									</svg>
			           			 </a></button> 
					             <div class="dropdown-content">
					             	<div class="flex-row">
								         <span>
								            <a class=""  href={{visionSuiteUrl}} target="_blank">
								               <svg class="svg-icon-align" id="light" enable-background="new 0 0 24 24" height="512" viewBox="0 0 24 24" width="512" xmlns="http://www.w3.org/2000/svg">
								                  <g>
								                     <path d="m21.5 21h-19c-1.378 0-2.5-1.122-2.5-2.5v-13c0-1.378 1.122-2.5 2.5-2.5h19c1.378 0 2.5 1.122 2.5 2.5v13c0 1.378-1.122 2.5-2.5 2.5zm-19-17c-.827 0-1.5.673-1.5 1.5v13c0 .827.673 1.5 1.5 1.5h19c.827 0 1.5-.673 1.5-1.5v-13c0-.827-.673-1.5-1.5-1.5z"/>
								                  </g>
								                  <g>
								                     <path d="m7.5 12c-1.378 0-2.5-1.122-2.5-2.5s1.122-2.5 2.5-2.5 2.5 1.122 2.5 2.5-1.122 2.5-2.5 2.5zm0-4c-.827 0-1.5.673-1.5 1.5s.673 1.5 1.5 1.5 1.5-.673 1.5-1.5-.673-1.5-1.5-1.5z"/>
								                  </g>
								                  <g>
								                     <path d="m11.5 17c-.276 0-.5-.224-.5-.5v-1c0-.827-.673-1.5-1.5-1.5h-4c-.827 0-1.5.673-1.5 1.5v1c0 .276-.224.5-.5.5s-.5-.224-.5-.5v-1c0-1.378 1.122-2.5 2.5-2.5h4c1.378 0 2.5 1.122 2.5 2.5v1c0 .276-.224.5-.5.5z"/>
								                  </g>
								                  <g>
								                     <path d="m20.5 9h-6c-.276 0-.5-.224-.5-.5s.224-.5.5-.5h6c.276 0 .5.224.5.5s-.224.5-.5.5z"/>
								                  </g>
								                  <g>
								                     <path d="m20.5 13h-6c-.276 0-.5-.224-.5-.5s.224-.5.5-.5h6c.276 0 .5.224.5.5s-.224.5-.5.5z"/>
								                  </g>
								                  <g>
								                     <path d="m20.5 17h-6c-.276 0-.5-.224-.5-.5s.224-.5.5-.5h6c.276 0 .5.224.5.5s-.224.5-.5.5z"/>
								                  </g>
								               </svg>
								            </a>
								            <p class="productNameContent">Accounts</p>
								         </span>
											 
											   <%if(biAvail){ %> 
												<span <%if(!biEnable){ %>  class="disabled" <%}%>>
																						<a target="_blank" <%if(biAvail){ %> href="<%=ssoBiAppUrl%>" <%}else{%> href="#" <%}%>>
												<svg class="svg-icon-align" height="512" viewBox="0 0 64 64" width="512" xmlns="http://www.w3.org/2000/svg"><g id="Analysis-report-document-develop-infromation"><path d="m61.71 13.29-11-11a1.033 1.033 0 0 0 -.71-.29h-25a3.009 3.009 0 0 0 -3 3v6.05a20.973 20.973 0 0 0 0 41.9v6.05a3.009 3.009 0 0 0 3 3h34a3.009 3.009 0 0 0 3-3v-45a1.033 1.033 0 0 0 -.29-.71zm-10.71-7.88 7.59 7.59h-6.59a1 1 0 0 1 -1-1zm-47 26.59a19.023 19.023 0 0 1 18-18.97v18.56l-13.1 13.1a18.879 18.879 0 0 1 -4.9-12.69zm6.31 14.1 13.1-13.1h18.56a18.963 18.963 0 0 1 -31.66 13.1zm49.69 12.9a1 1 0 0 1 -1 1h-34a1 1 0 0 1 -1-1v-6.05a21.014 21.014 0 0 0 20-20.95 1 1 0 0 0 -1-1h-19v-26a1 1 0 0 1 1-1h24v8a3.009 3.009 0 0 0 3 3h8z"></path><path d="m27 7a1 1 0 0 0 -1 1v20a1 1 0 0 0 1 1h20a1 1 0 0 0 1-1 21.023 21.023 0 0 0 -21-21zm1 20v-17.97a19.017 19.017 0 0 1 17.97 17.97z"></path><path d="m49 40a9 9 0 1 0 9 9 9.014 9.014 0 0 0 -9-9zm0 16a7 7 0 1 1 7-7 7.008 7.008 0 0 1 -7 7z"></path><path d="m47 50.586-2.293-2.293-1.414 1.414 3 3a1 1 0 0 0 1.414 0l6-6-1.414-1.414z"></path><path d="m50 19h8v2h-8z"></path><path d="m50 25h8v2h-8z"></path><path d="m50 31h8v2h-8z"></path></g></svg>
																								</a>
												<p class="productNameContent">Banking BI</p>
												</span>	
											  <%} %>
									
									 <%if(mdmAvail){ %>  
								         <span <%if(!mdmEnable){ %>  class="disabled" <%}%>>
											<a target="_blank" <%if(mdmAvail){ %> href="<%=ssoMdmUrl%>" <%}else{%> href="#" <%}%>>
											<svg class="svg-icon-align" version="1.1" id="Capa_1"
							                  xmlns="http://www.w3.org/2000/svg"
							                  xmlns:xlink="http://www.w3.org/1999/xlink" x="0px" y="0px"
							                  viewBox="0 0 383.756 383.756"
							                  style="enable-background:new 0 0 383.756 383.756;" xml:space="preserve">
							                  <g>
							                     <path
							                        d="M352.686,157.351C339.168,94.324,289.432,44.588,226.405,31.069C224.574,13.634,209.789,0,191.877,0
							                        s-32.696,13.634-34.527,31.069C94.324,44.588,44.588,94.324,31.069,157.351C13.634,159.182,0,173.967,0,191.879
							                        c0,17.91,13.634,32.694,31.069,34.525c13.519,63.027,63.254,112.765,126.282,126.283c1.831,17.435,16.616,31.068,34.528,31.068
							                        c17.912,0,32.696-13.634,34.527-31.068c63.027-13.519,112.763-63.256,126.282-126.283c17.435-1.831,31.069-16.615,31.069-34.526
							                        C383.756,173.966,370.122,159.182,352.686,157.351z M191.877,11.878c12.616,0,22.843,10.226,22.843,22.843
							                        c0,12.616-10.227,22.842-22.843,22.842c-12.616,0-22.842-10.226-22.842-22.842C169.035,22.104,179.262,11.878,191.877,11.878z
							                        M11.878,191.879c0-12.616,10.226-22.843,22.843-22.843c12.616,0,22.842,10.228,22.842,22.843
							                        c0,12.615-10.226,22.841-22.842,22.841C22.104,214.72,11.878,204.494,11.878,191.879z M191.878,371.878
							                        c-12.616,0-22.843-10.227-22.843-22.842c0-12.616,10.228-22.844,22.843-22.844c12.616,0,22.842,10.227,22.842,22.844
							                        C214.721,361.651,204.494,371.878,191.878,371.878z M224.814,338.071c-4.602-13.787-17.622-23.757-32.936-23.757
							                        c-15.314,0-28.335,9.97-32.937,23.757c-56.232-12.662-100.595-57.025-113.256-113.258c13.786-4.602,23.756-17.622,23.756-32.934
							                        c0-15.314-9.97-28.335-23.756-32.937C58.347,102.71,102.709,58.347,158.941,45.686c4.602,13.786,17.623,23.756,32.936,23.756
							                        c15.314,0,28.335-9.97,32.937-23.756c56.232,12.661,100.595,57.024,113.256,113.256c-13.786,4.602-23.756,17.623-23.756,32.936
							                        s9.97,28.334,23.756,32.936C325.409,281.046,281.047,325.409,224.814,338.071z M349.035,214.72
							                        c-12.616,0-22.842-10.227-22.842-22.842c0-12.616,10.226-22.843,22.842-22.843c12.617,0,22.843,10.227,22.843,22.843
							                        C371.878,204.493,361.652,214.72,349.035,214.72z" />
							                     <path
							                        d="M251.266,133.266c0-17.98-30.6-27.679-59.39-27.679c-28.79,0-59.389,9.699-59.389,27.681l0.014,14.259l0.031,0.306
							                        c0.682,3.299,2.446,6.275,5.033,8.924c-3.223,3.403-5.079,7.32-5.079,11.739l0.014,14.264l0.031,0.302
							                        c0.682,3.301,2.446,6.276,5.033,8.929c-3.223,3.398-5.079,7.317-5.079,11.737l0.014,14.259l0.031,0.308
							                        c0.682,3.3,2.446,6.275,5.033,8.927c-3.223,3.397-5.079,7.315-5.079,11.738l0.014,14.263l0.031,0.302
							                        c3.34,16.18,32.382,24.645,59.343,24.645c26.962,0,56.052-8.465,59.392-24.645l-0.002-14.564c0-4.414-1.852-8.32-5.063-11.709
							                        c2.603-2.66,4.382-5.646,5.065-8.956l-0.002-14.568c0-4.412-1.852-8.315-5.063-11.708c2.603-2.661,4.382-5.642,5.065-8.956
							                        l-0.002-14.566c0-4.41-1.852-8.317-5.063-11.708c2.603-2.66,4.382-5.645,5.065-8.956L251.266,133.266z M191.876,253.556
							                        c-28.721,0-46.304-9.451-46.304-14.596c0-1.246,1.044-2.736,3.003-4.29c11.6,5.461,27.791,8.271,43.301,8.271
							                        c15.499,0,31.704-2.809,43.314-8.26c1.95,1.544,2.992,3.036,2.992,4.278C238.182,244.105,220.599,253.556,191.876,253.556z
							                        M191.876,218.327c-28.721,0-46.304-9.451-46.304-14.601c0-1.242,1.044-2.737,3.003-4.286c11.6,5.459,27.791,8.271,43.301,8.271
							                        c15.499,0,31.704-2.808,43.314-8.265c1.95,1.55,2.992,3.039,2.992,4.279C238.182,208.876,220.599,218.327,191.876,218.327z
							                        M191.876,183.092c-28.721,0-46.304-9.451-46.304-14.596c0-1.242,1.044-2.736,3.003-4.288c11.6,5.463,27.791,8.27,43.301,8.27
							                        c15.499,0,31.704-2.804,43.314-8.259c1.95,1.547,2.992,3.039,2.992,4.277C238.182,173.642,220.599,183.092,191.876,183.092z
							                        M191.876,147.862c-28.721,0-46.304-9.45-46.304-14.596c0-5.143,17.583-14.595,46.304-14.595c28.723,0,46.306,9.452,46.306,14.595
							                        C238.182,138.412,220.599,147.862,191.876,147.862z" />
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							                  <g>
							                  </g>
							               </svg>
							               </a>
							                <p class="productNameContent">MDM</p>
									</span>
									<%}%>
									<%if(ssbiAvail){ %>  
								         <span <%if(!ssbiEnable){ %>  class="disabled" <%}%>>
											<a target="_blank" <%if(ssbiAvail){ %> href="<%=ssoSelfbiUrl%>" <%}else{%> href="#" <%}%>>
								         		<svg class="svg-icon-align" height="165.000000pt" preserveAspectRatio="xMidYMid meet" version="1.0" viewBox="0 0 186.000000 165.000000" width="186.000000pt" xmlns="http://www.w3.org/2000/svg"><g stroke="none" transform="translate(0.000000,165.000000) scale(0.100000,-0.100000)"><path d="M373 1475 c-85 -42 -144 -103 -185 -190 -27 -58 -36 -124 -15 -117 4
			                                       1 81 2 172 2 l165 0 0 170 0 170 -34 0 c-18 0 -65 -16 -103 -35z"></path><path d="M590 1327 c0 -182 -1 -186 -24 -214 l-24 -28 -192 -3 -192 -3 5 -39
			                                       c20 -148 186 -294 350 -307 113 -9 228 31 313 109 46 42 99 136 110 194 5 28
			                                       9 32 20 23 11 -9 14 -49 14 -180 0 -93 -3 -169 -6 -169 -3 0 -23 14 -44 30
			                                       -21 17 -52 33 -69 36 -96 20 -158 -92 -93 -168 90 -106 162 -236 217 -392 l43
			                                       -121 249 -3 250 -2 33 77 c67 161 75 220 63 476 -8 161 -10 168 -34 193 -17
			                                       16 -42 28 -70 31 -31 4 -52 15 -71 35 -22 24 -34 28 -78 28 -37 0 -59 6 -77
			                                       20 -17 13 -41 20 -68 20 -45 0 -55 10 -55 55 0 53 12 55 266 55 l234 0 0 39 0
			                                       39 -62 7 c-35 4 -120 5 -191 3 -125 -3 -127 -3 -127 19 0 12 6 25 13 30 6 4
			                                       91 8 187 8 l175 0 0 45 0 45 -185 5 c-182 5 -185 5 -188 27 l-3 23 188 2 188
			                                       3 3 38 c3 32 0 38 -23 47 -15 6 -123 10 -243 10 -172 0 -226 4 -262 16 -84 30
			                                       -199 -5 -251 -76 l-22 -29 -46 39 c-60 49 -120 79 -176 87 l-45 6 0 -186z
			                                       m576 118 c64 -38 104 -106 104 -180 0 -61 -83 -185 -108 -160 -3 3 0 36 7 73
			                                       23 115 20 140 -22 178 -32 29 -44 34 -88 34 -45 0 -55 -4 -86 -35 -33 -33 -35
			                                       -37 -29 -87 15 -124 17 -168 9 -168 -12 0 -68 59 -80 85 -36 73 -21 157 40
			                                       222 73 77 164 90 253 38z m-57 -238 c7 -9 12 -97 13 -253 3 -218 5 -239 21
			                                       -242 15 -3 17 6 17 88 0 109 9 130 53 130 50 0 57 -13 57 -116 0 -100 5 -124
			                                       26 -124 10 0 14 23 16 92 3 88 4 93 29 107 24 13 29 13 53 -2 25 -17 26 -20
			                                       26 -127 0 -103 1 -110 20 -110 18 0 20 7 20 78 0 104 25 128 84 81 l28 -22 -4
			                                       -236 -3 -236 -33 -80 c-18 -43 -38 -85 -44 -92 -8 -10 -61 -13 -219 -13 -188
			                                       0 -209 2 -218 17 -5 10 -26 63 -46 118 -62 166 -138 298 -209 364 -32 30 -33
			                                       57 -4 88 32 34 58 28 120 -27 54 -48 57 -53 60 -103 2 -34 7 -52 16 -52 10 0
			                                       13 71 15 326 2 259 5 329 16 342 16 20 74 22 90 4z"></path></g></svg>
								         	</a>
								         	<p class="productNameContent">Self-Service BI</p>
									</span>
								<%}%>
							</span>
								 <span class="d-flex  ssoIcon" style="margin-bottom:10px;">
								 <%if(raAvail){ %> 
								         <span <%if(!raEnable){ %>  class="disabled" <%}%>>
											<a target="_blank" <%if(raAvail){ %> href="<%=ssoRaUrl%>" <%}else{%> href="#" <%}%>>
								         		<svg class="svg-icon-align" id="Capa_1" enable-background="new 0 0 512 512"
								                  height="512" viewBox="0 0 512 512" width="512"
								                  xmlns="http://www.w3.org/2000/svg">
								                  <g id="XMLID_300_">
								                     <path id="XMLID_306_"
								                        d="m231.022 235.609c-2.343-.828-4.734-1.69-7.125-2.583v-43c6.222 1.912 10.353 4.859 10.53 4.988 4.399 3.293 10.639 2.418 13.962-1.968 3.335-4.402 2.471-10.675-1.932-14.01-.566-.428-9.47-7.031-22.561-9.612v-9.315c0-5.523-4.478-10-10-10s-10 4.477-10 10v9.234c-1.552.307-3.125.694-4.717 1.172-13.704 4.117-23.946 15.833-26.73 30.574-2.544 13.471 1.78 26.471 11.284 33.925 5.083 3.986 11.421 7.627 20.163 11.484v55.339c-7.686-.519-12.4-2.302-20.604-7.668-4.622-3.025-10.819-1.727-13.843 2.894-3.023 4.622-1.729 10.819 2.894 13.843 12.3 8.047 20.661 10.382 31.554 10.955v9.638c0 5.523 4.478 10 10 10s10-4.477 10-10v-10.695c20.647-4.65 32.726-21.936 35.445-38.112 3.574-21.257-7.542-39.739-28.32-47.083zm-34.944-16.33c-3.55-2.784-5.11-8.466-3.975-14.477 1.041-5.514 4.689-12.14 11.794-14.77v34.243c-2.945-1.597-5.607-3.261-7.819-4.996zm43.541 60.099c-1.347 8.011-6.685 16.496-15.722 20.417v-45.494c.156.055.302.109.459.164 17.037 6.022 15.99 20.591 15.263 24.913z" />
								                     <path id="XMLID_780_"
								                        d="m420 257.671v-155.671c0-3.905-2.273-7.453-5.821-9.085l-200-92c-2.652-1.22-5.705-1.22-8.357 0l-200 92c-3.549 1.632-5.822 5.18-5.822 9.085v150.48c0 .076.001.153.003.229 1.063 46.381 4.112 88.16 30.771 129.767 29.682 46.323 85.301 87.188 175.035 128.604 1.329.614 2.76.92 4.19.92s2.861-.307 4.19-.92c27.864-12.86 52.822-25.91 74.319-38.847 23.659 24.502 56.824 39.767 93.492 39.767 71.683 0 130-58.318 130-130 0-58.467-38.799-108.036-92-124.329zm-210.001 233.303c-83.649-39.06-135.303-77.022-162.385-119.289-23.882-37.271-26.584-74.516-27.614-119.319v-143.959l190-87.4 190 87.4v144.845c-5.885-.819-11.893-1.252-18-1.252-3.364 0-6.699.129-10 .381v-119.626c0-3.905-2.273-7.453-5.821-9.085l-152-69.92c-2.652-1.22-5.705-1.22-8.357 0l-152 69.92c-3.548 1.632-5.821 5.18-5.821 9.085v119.173c0 .077.001.153.003.229.817 35.646 1.59 69.316 22.307 102.976 21.921 35.615 64.911 68.252 135.293 102.711 1.388.679 2.893 1.019 4.397 1.019s3.01-.34 4.397-1.019c17.535-8.585 33.536-17.152 47.73-25.547 3.633 8.627 8.174 16.78 13.498 24.344-19.196 11.407-41.211 22.926-65.627 34.333zm45.706-78.136c-13.48 8.135-28.805 16.477-45.705 24.875-64.209-31.892-103.248-61.528-122.658-93.063-17.86-29.016-18.557-58.595-19.342-92.837v-112.651l142-65.32 142 65.32v116.338c-57.267 13.579-100 65.14-100 126.5 0 10.623 1.29 20.948 3.705 30.838zm126.295 79.162c-60.654 0-110-49.346-110-110s49.346-110 110-110 110 49.346 110 110-49.346 110-110 110z" />
								                     <path id="XMLID_858_"
								                        d="m369.673 374.861-26.276-26.276-31.112 31.113 57.388 57.388 83.629-83.629-31.112-31.112z" />
								                  </g>
								               </svg>
								         	</a>
								         	<p class="productNameContent">Revenue Assurance</p>
									</span>
									<%}%>
								    <%if(dqAvail){ %> 
								         <span <%if(!dqEnable){ %>  class="disabled" <%}%>>
											<a target="_blank" <%if(dqAvail){ %> href="<%=ssoDqUrl%>" <%}else{%> href="#" <%}%>>
								         		<svg class="svg-icon-align" version="1.0" xmlns="http://www.w3.org/2000/svg"
								                  width="570.000000pt" height="594.000000pt"
								                  viewBox="0 0 570.000000 594.000000" preserveAspectRatio="xMidYMid meet">
								                  <metadata>
								                     Created by potrace 1.16, written by Peter Selinger 2001-2019
								                  </metadata>
								                  <g transform="translate(0.000000,594.000000) scale(0.100000,-0.100000)"
								                     stroke="none">
								                     <path d="M1865 5555 c-580 -58 -1054 -228 -1298 -463 -66 -64 -139 -175 -162
								                        -247 -19 -58 -20 -97 -20 -1450 0 -1579 -8 -1440 86 -1580 204 -303 712 -512
								                        1409 -580 298 -30 719 -20 1023 24 64 9 117 16 117 15 0 0 -29 -182 -65 -402
								                        -36 -221 -65 -420 -65 -443 0 -49 27 -91 70 -109 69 -28 83 -20 507 286 219
								                        158 410 296 424 306 l26 19 399 -292 c219 -161 413 -300 429 -311 19 -11 49
								                        -18 81 -18 47 0 55 3 83 35 24 28 31 45 31 78 0 23 -49 354 -108 734 l-109
								                        691 72 75 c365 383 445 943 202 1412 -142 273 -422 506 -717 596 l-70 21 0
								                        393 c0 218 -4 416 -10 446 -36 193 -231 392 -514 524 -259 121 -592 204 -970
								                        240 -195 18 -664 18 -851 0z m920 -259 c328 -42 618 -122 835 -231 149 -76
								                        270 -178 312 -264 27 -56 36 -157 18 -204 -88 -223 -522 -428 -1075 -507 -553
								                        -80 -1196 -37 -1648 111 -291 95 -504 235 -574 377 -22 45 -25 62 -21 115 7
								                        77 34 134 101 204 180 191 604 344 1112 404 248 29 688 26 940 -5z m-1971
								                        -1055 c320 -193 796 -303 1376 -318 736 -18 1418 145 1716 410 l54 49 0 -201
								                        0 -201 -64 0 c-149 0 -370 -58 -535 -140 -270 -136 -477 -359 -576 -622 l-17
								                        -46 -97 -9 c-150 -13 -681 -10 -801 5 -574 71 -987 221 -1192 435 l-48 50 0
								                        364 0 365 51 -46 c28 -25 88 -68 133 -95z m3305 -527 c282 -58 537 -257 667
								                        -521 131 -269 132 -586 1 -848 -159 -318 -475 -525 -827 -542 -452 -22 -860
								                        284 -982 736 -31 113 -31 333 0 456 44 175 151 357 283 479 235 218 544 304
								                        858 240z m-3226 -421 c243 -121 546 -204 907 -249 159 -19 657 -29 810 -16 63
								                        6 116 10 117 9 1 -1 -5 -45 -13 -97 -27 -180 -12 -364 44 -538 l29 -90 -36 -5
								                        c-109 -17 -396 -29 -561 -24 -689 23 -1267 196 -1509 452 l-51 54 0 335 0 335
								                        81 -58 c44 -31 126 -80 182 -108z m-190 -751 c335 -254 1020 -410 1702 -389
								                        168 6 363 20 420 31 16 3 32 -14 75 -81 30 -47 90 -123 134 -169 l78 -85 -24
								                        -152 -23 -152 -46 -11 c-244 -61 -788 -85 -1124 -49 -629 66 -1106 261 -1236
								                        506 -23 43 -24 52 -27 322 -2 152 -1 277 2 277 3 0 34 -22 69 -48z m2742 -896
								                        c301 -132 671 -126 983 15 44 20 64 25 67 16 5 -13 153 -961 151 -964 0 0
								                        -136 98 -301 219 -380 279 -379 278 -431 278 -46 0 -26 13 -530 -352 -111 -80
								                        -200 -138 -198 -129 4 19 154 951 154 958 0 3 6 3 13 0 6 -3 48 -22 92 -41z" />
								                     <path d="M1007 3873 c-4 -3 -7 -62 -7 -130 l0 -124 43 -18 c23 -10 79 -31 125
								                        -47 82 -28 84 -29 98 -10 10 14 14 50 14 128 0 127 7 118 -143 173 -100 36
								                        -119 40 -130 28z m148 -112 l50 -19 3 -61 c2 -34 -1 -61 -5 -61 -5 0 -36 10
								                        -68 23 l-60 23 -3 63 c-3 70 -10 68 83 32z" />
								                     <path d="M3878 3378 c-9 -7 -46 -103 -81 -213 l-65 -200 -223 -5 -224 -5 -9
								                        -26 c-18 -52 -3 -69 173 -197 l169 -122 -64 -192 c-35 -106 -64 -202 -64 -214
								                        0 -29 31 -54 66 -54 22 0 66 26 165 98 74 53 148 108 166 120 l32 23 167 -121
								                        c180 -131 211 -144 246 -100 10 12 18 27 18 34 0 6 -29 99 -64 206 -35 107
								                        -62 198 -60 201 2 3 68 52 146 109 178 128 198 147 198 180 0 55 -16 59 -250
								                        62 l-214 3 -62 190 c-34 105 -70 200 -79 213 -18 25 -61 30 -87 10z m87 -406
								                        c32 -93 45 -119 65 -129 16 -8 70 -13 145 -13 111 -1 118 -2 98 -16 -141 -99
								                        -188 -141 -191 -169 -1 -17 15 -82 37 -147 l39 -116 -110 79 c-60 43 -118 79
								                        -128 79 -16 0 -73 -36 -185 -118 -25 -18 -45 -28 -45 -22 0 6 16 60 36 121 21
								                        67 33 120 30 135 -4 15 -43 49 -108 96 l-103 73 131 5 c79 3 137 10 145 17 8
								                        6 32 66 54 132 21 66 41 118 44 115 3 -3 24 -58 46 -122z" />
								                     <path d="M1013 2993 c-10 -3 -13 -39 -13 -128 0 -86 4 -125 13 -132 17 -14
								                        210 -83 230 -83 9 0 21 9 27 19 15 28 13 213 -2 234 -11 13 -221 98 -238 96
								                        -3 0 -11 -3 -17 -6z m193 -133 c2 0 4 -29 4 -64 l0 -64 -70 26 -70 27 0 62 0
								                        63 66 -25 c37 -14 68 -25 70 -25z" />
								                     <path d="M1007 2163 c-4 -3 -7 -61 -7 -129 0 -107 2 -123 18 -129 92 -36 209
								                        -75 227 -75 13 0 26 7 29 16 12 30 7 220 -6 236 -14 17 -203 88 -235 88 -11 0
								                        -23 -3 -26 -7z m203 -189 l0 -64 -66 25 c-37 14 -68 25 -70 25 -2 0 -4 29 -4
								                        64 l0 63 70 -25 70 -25 0 -63z" />
								                  </g>
								               </svg>
								         	</a>
								         	<p class="productNameContent">Data Quality</p>
									</span>
									<%} %>
								</span>
								</div> 
		         		   </div>  
			       	  </div> 
					   </td>
					 </tr>
					<%}%>
						<tr width="200">
							<td width="50" height="25" align="left">
								<%if(ValidationUtil.isValid(visionUsersVb.getFileNmae())) {%>
									<img src="images/<%=visionUsersVb.getFileNmae()%>"  width="37" height=37/>
								<%}else{ %>
									<img src="images/profile_image.png">
								<%}%>
							 </td>
								<input type="hidden" name="loggeeduserid" id="loggeeduserid" value ="<%=visionUsersVb.getVisionId()%>"/>
							 <td height="25" align="left" >
								 <strong id="admin_text" style="font-weight: bold ! important; font-size: 12px; font-family: Arial; margin-right: 10px;">
										<%=visionUsersVb.getUserName() %>
								 </strong>
								 <br/>
								 <strong id="admin_text" style="color:#999 !important;"><%= userRole%></strong></td>
							 <td width="25" height="25" align="left"><a href="#" class="Export" title="<message:message code="logout" />" onclick="fnLogout()" style="cursor: pointer;"></a></td>
						</tr>
					 </table>
				</div>	
				<div style="clear: both;"></div>
			</div>
			<div id="dev"></div>
				<div id="log1" style="display:none;">  
					<nav></nav>
				</div>	
				<div id="log2" style="display:block;">  
					<a id="log2content" href="#" style="margin-left: 11px; color: #B12B37; text-decoration: none;"></a>
					<a id="log2content" class="log2contentprompt" href="#" style="float: right;margin-right: 20px; color: #B12B37; text-decoration: none;" onClick="fngetPromptData();"></a>
				</div>	
			</div>				
	</form>

<div id="corn" style="display:none;">
 <div class="splash_center">
    <div class="splash_langbar">
	    <div class="splash_select-style">
	    	<select id="locale" name="locale" onchange="changeLanguage()">
		         <%if("en_US".equalsIgnoreCase(locale))%><option selected value="en_US">English US</option><%else%><option value="en_US">English US</option>
		         <%if("rs_RS".equalsIgnoreCase(locale))%><option selected value="rs_RS">Russian RS</option><%else%><option value="rs_RS">Russian RS</option>
		         <%if("pr_PR".equalsIgnoreCase(locale))%><option selected value="pr_PR">Persian PR</option><%else%><option value="pr_PR">Persian PR</option>
		    </select>
	    </div>
    </div>
	 <div class="splash_sideoverlay">
		 <div class="splash_sidetop">
			  <img style="height: 55; width: 150px;" src="images/splash_vision_logo.png" />
			  <br/>
			 <!--  <span>Banking Business Intelligence</span> -->
		 </div>
	    <div class="splash_sidebottom">
	    	<img style="height: 50px; width: 140px; margin-bottom: -10px" src="images/sunoida.png" />
	    </div>
	 </div>
	 <div class="splash_bottomoverlay">
	    <div class="splash_bottomleft" style="height: 75%">
		    <table width="100%">
			  <tr>
				    <td class="splash_label"><message:message code="lastSuccessfulLoginDate" /></td>
				    <td class="splash_value"><%=visionUsersVb.getLastSuccessfulLoginDate()%></td>
			  </tr>
			  <tr>
				    <td class="splash_label"><message:message code="lastUnsuccessfulLoginDate" /></td>
				    <td class="splash_value"><%=visionUsersVb.getLastUnsuccessfulLoginDate()%></td>
			  </tr>
			  <tr>
				    <td class="splash_label"><message:message code="unsuccessfulLoginAttempt" /></td>
				    <td class="splash_value"><%=visionUsersVb.getLastUnsuccessfulLoginAttempts()%></td>
			  </tr>
			</table>
	    </div>
	    <div class="splash_bottomright" style="height: 75%">
	    	<span>
	    		<img src="images/splash_user_icon.png" />
	    	</span>
	      	<%=visionUsersVb.getUserName()%>
	    	<br/>
	    	<br/>
	    	<a href="#" onClick="butenable()" ><message:message code="enter"/> ></a>
	    </div>
	     <div id="splash_footer">
	     	<div style="clear:both;"></div>
			<span style="font-size: 10px;display: block;color: #333333;text-align:center;" id="splash_foot_text">Copyright &copy; 2014 <message:message code="sunoidaSolutionsJLT" />. <message:message code="copyrightSunoidaTechnologiesLtd" /></span>
		</div>
	 </div>
 </div>
</div>
<style type="text/css">
#partfooter > .x-panel-bwrap > .x-panel-body{
	background-color: #d4eef9 !important;
}
#sessionTimeoutCountdown{
	display:inline;
}

  .dropbtn { 
           /*  background-color: #4CAF50;  */
            /* color: #15428b; */ 
         /*   padding-left : 70px; */
            /* font-size: 14px;  */
            border: none; 
            background:white;
                border: 0px !important;
		    background: none !important;
		    border:0px !important;
		    background:none !important;
		    width:35px;"
        } 
  
        .dropdown { 
            position: absolute; 
            display: inline-block; 
            margin-left: -60px;
            margin-top:5px;
            border:0px !important;
        } 
  
        .dropdown-content { 
            display: none; 
            position: absolute; 
            background-color: #FFF; 
            min-width: 120px; 
          /*   box-shadow: 0px 8px 16px  
                0px rgba(0, 0, 0, 0.2);  */
            z-index: 999; 
            border: 1px solid #29abe1;
   			border-radius: 5px;
   			width:200px;
   			right:0px;
        } 
  		#prdId{
		    font-weight: bold;
		    font-size: 14px;
		    padding-left: 15px;
		    display: inline-block;
  		}
        .dropdown-content a { 
            color: #15428b; 
            padding: 12px 16px; 
            text-decoration: none; 
            display: block; 
            /* border-bottom: 1px solid #CCC; */
            text-align:center;
        } 
  
      /*   .dropdown-content a:hover { 
            background-color: #29abe1; 
        }  */
  
        .dropdown:hover .dropdown-content { 
            display: block; 
        } 
  
        /* .dropdown:hover .dropbtn { 
            background-color: #d4eef9; 
        } 
        
 */
 .ssoIcon p{
 	text-align:center;
 }
 .dropdown-content a{
 background-color: #FFF !important;
 }
 .disabled a {
 cursor:not-allowed;
 }
 .flex-col{
 display: flex;
    justify-content: center;
    align-items: center;
    flex: 1;
    flex-direction: column;
    box-sizing: border-box;
    }
    .flex-row{
    display: flex;
    flex: 1;
    flex-direction: row;
    flex-wrap: wrap;
    justify-content: space-around;
    margin: 10px 0px;
    }
    .productNameContent{
    	text-align:center;
    }
</style>
