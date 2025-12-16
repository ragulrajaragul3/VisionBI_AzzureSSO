<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.ProfileData"%>
<%@page import="com.vision.vb.MenuVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@ page language="java" 
	contentType="text/html; charset=ISO-8859-1"
  	pageEncoding="ISO-8859-1"
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" 
	"http://www.w3.org/TR/html4/loose.dtd">
<%
	ArrayList arrListTemp = null;
	ArrayList arrListTopMenu = null;
	ArrayList arrListSubMenu = null;
	HttpSession httpses       = request.getSession();
	VisionUsersVb visionUsersVb = null;
	String home = "home";
	String logout = "logout";
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	else
		visionUsersVb = new VisionUsersVb();
	if(session.getAttribute("menuDetails") != null){
		arrListTemp = (ArrayList)session.getAttribute("menuDetails");
		arrListTopMenu = (ArrayList)arrListTemp.get(0);
		arrListSubMenu = (ArrayList)arrListTemp.get(1);
	}

%>
<html>
<head>
  <title>Administrative Task | Table Maintenance</title>
	<link rel="stylesheet" type="text/css" href="css/ext-all.css" />
	<link rel="stylesheet" type="text/css" href="css/landing.css" />
    <script type="text/javascript" src="js/ext-base.js"></script>
    <script type="text/javascript" src="js/ext-all.js"></script>
    <script type="text/javascript" src="js/jquery-1.9.1.js"></script>
	<script type="text/javascript" src="js/examples.js"></script>
	<script type="text/javascript" src="js/scriptbreaker-multiple-accordion-1.js"></script>
       
	<style type="text/css">
	.styleSelect,.x-form-text{
		box-shadow:none !important;
				border: 1px solid #7EADD9 !important;

	}	
	.x-form-element{
  padding-left:145px !important;
 }
	.x-form-text, textarea.x-form-field, textarea {
		border: 1px solid #7EADD9 !important;
	}
	</style>
	<script type="text/javascript">
	
		 /*Top Menu Bar Hover*/
		$(function(){    
			$("ul.grid li a").hover(function(){
				$("ul.grid li a#active").removeAttr("style");
			var cl=$(this).attr('title');
					$(this).attr( "id",'active');
					$(this).css( "background",'url("images/'+cl+'_hvr1.png") no-repeat scroll 0 0 transparent');
					if(cl=='admin_task'){
							document.getElementById('log1').style.display='block';
					}else{
						document.getElementById('log1').style.display='none';
					}
					if(cl=='report'){
						document.getElementById('log2').style.display='block';
					}else{
						document.getElementById('log2').style.display='none';
					}
			});
		});
	
	
	  	 /*Accordion*/
		$(function(){    
			$("ul.topnav li a").click(function(){
				$("ul.topnav li a.active").removeClass("active");
				   $(this).addClass('active');
				});
		});
		
		 /*Top Menu Bar*/
		$(function(){    
			$("ul.grid li a").click(function(){
				$("ul.grid li a#active").removeAttr("style");
			var cl=$(this).attr('title');
					$(this).attr( "id",'active');
					$(this).css( "background",'url("images/'+cl+'_hvr1.png") no-repeat scroll 0 0 transparent');
					if(cl=='admin_task'){
							document.getElementById('log1').style.display='block';
					}else{
						document.getElementById('log1').style.display='none';
					}
					if(cl=='report'){
						document.getElementById('log2').style.display='block';
					}else{
						document.getElementById('log2').style.display='none';
					}					

			});
		});
	
	 /*Layout*/
    Ext.onReady(function(){

       Ext.state.Manager.setProvider(new Ext.state.CookieProvider());

       var viewport = new Ext.Viewport({
				layout:'anchor',
                anchorSize: {width:800, height:600},
                items:[{
                    title:'Item 1',
                    html:'wtf',
                    width:800,
                    anchor:'right 20%'
                }],
            layout:'border',
            items:[{
                region:'west',
                id:'west-panel',
                title:'Administrative Task ',
                split:true,
                width: 200,
                minSize: 175,
                maxSize: 400,
                collapsible: true,
                margins:'120 0 5 5',
                cmargins:'120 5 5 5',
                layout:'accordion',
				layoutConfig: {
					// layout-specific configs go here
					animate: true,
					activeOnTop: true
				},
             	contentEl: 'accesscontrol',
            },{
                region:'center',
                margins:'120 5 5 0',
                layout:'column',
				title:'Table Maintenance',
                autoScroll:true,
                contentEl: 'mainPage',
                items:[{
                    columnWidth:.99,
                    baseCls:'x-plain',
                    bodyStyle:'padding:5px',
                },{ 
                }]
                 },{  
					region:'south',
                    contentEl: 'south',
                    split:true,
					border:false,
                    height: 55,
                    minSize: 100,
                    maxSize: 200,
                    collapsible: true,
                    title:'South',
                    margins:'5 5 5 5'
                     
					},{ 
            }]
        });
		$("#ext-gen50").remove();
	    $("#ext-gen55").remove();

		$("#ext-gen52").css('border','1px solid #99BBE8');
		$("#ext-gen52").removeAttr('class');
		$("#ext-gen27").remove();
		$('.img2').css( "background",'url("images/admin_task_hvr1.png") no-repeat scroll 0 0 transparent');
		$('.img2').attr( 'id','active');

		$(".topnav").accordion({
					accordion:true,
					speed: 500,
					closedSign: '[+]',
					id:'1',
					openedSign: '[-]'
				});
				
		jQuery("#accesscontrol > ul > li > ul:first").css('display', 'block');

    });
	</script>
</head>
<body>
<script type="text/javascript" src="../examples.js"></script><!-- EXAMPLES -->
<script>
var size1 = <%=arrListTopMenu.size()%>;
function fnSetTitle(string, index){
	document.getElementById('ext-gen15').innerHTML = string;
	for( loopCnt=0; loopCnt < size1; loopCnt++){
		if(parseInt(loopCnt) != parseInt(index)){
			document.getElementById('menuDiv'+loopCnt).style.display='none';
		}else{
			document.getElementById('menuDiv'+loopCnt).style.display='block';
		}
	}
}
function fnLoadScreen(menuProgram){
}
function fnLoadReports(){
	document.getElementById('log1').style.display='none';
	document.getElementById('log2').style.display='block';
}
</script>
<!---------- Admin Header Starts--------------------------------------------------------------------------------->
  <div id="adminheader" >
		<div id="log"><p> Vision - Enterprise Risk Management</p></div>
<!-- 				<div class="alignleft">
					<div class="container">
						<ul class="grid">
						   <li><a href="home.html" class="img1" title="home"></a></li>
						   <li></li>
						   <li><a href="#" class="img4" title="capital"></a></li>
						   <li><a href="#" class="img3" title="toolkit"></a></li>
						   <li><a href="reportlanding.html" class="img5" title="report"></a></li>
						   <li><a href="#" class="img6" title="work_space"></a></li>
						</ul>
					</div>
				</div> -->
				<div class="alignleft">
					<div class="container">
						<ul class="grid">
							<li><a class="img1" title="home"></a></li>				
							<% for(int idx = 0; idx<arrListTopMenu.size(); idx++){ 
								ProfileData profileData = (ProfileData)arrListTopMenu.get(idx);%>
								<li>
								<% if(profileData.getMenuGroup() == 0){ %>
									<a href="#" class="img2" title="admin_task" onclick="fnSetTitle('<%=profileData.getMenuItem()%>',<%=idx%>)"></a>
								<%} else if(profileData.getMenuGroup() == 1){ %>
									<a href="#" class="img4" title="capital" onclick="fnSetTitle('<%=profileData.getMenuItem()%>',<%=idx%>)"></a>
								<%} else if(profileData.getMenuGroup() == 2){ %>
									<a href="#" class="img3" title="toolkit" onclick="fnSetTitle('<%=profileData.getMenuItem()%>',<%=idx%>)"></a>
								<%} else if(profileData.getMenuGroup() == 3){ %>
									<a href="#" class="img5" title="report" onclick="fnLoadReports()"></a>
								<%} else if(profileData.getMenuGroup() == 4){ %>
									<a href="#" class="img6" title="work_space" onclick="fnSetTitle('<%=profileData.getMenuItem()%>',<%=idx%>)"></a>
								<%}%>
								</li>
							<%} %>
						</ul>
					</div>
				</div>
				<div class="alignright" style="margin-top: -5px;">
						<table border="0" cellpadding="5" id="TableID">
							<tr width="200">
							<td width="50" height="25" align="left"><img src="images/<%=visionUsersVb.getUserName().replaceAll(" ", "") %>.png"></td>
							<td width="120" height="25" align="left"><%=visionUsersVb.getUserName() %><br/><strong  style="color:#CCC; font-size: 10px;"><%=visionUsersVb.getUserGroup() %></strong></td>							
							<td width="25" height="25" align="left"><img src="images/export.jpg"/></td>
							</tr>
						</table>
				</div>	
					<div style="clear: both;"></div>
				<div id="df" style="background-image: url('images/blue-bar.jpg');background-repeat: repeat-x;border-bottom:1px solid #CCC;"></div>
					<div style="clear: both;"></div>
				<div id="log1" style="display:block;" > 
						<table border="0" cellpadding="5" id="TableID" style="margin-left: 20px;">
								<tr width="200">
								<td width="10%" height="25" align="left" style="color:#787878;font:Arial; font-size: 11px; font-weight: normal;">Administrative Task > Access Control > Table Maintenance</td>
								</tr></table>
				</div>
				<div id="log2" style="display:none;" > 
					<table border="0" cellpadding="5" id="TableID" style="   margin-left: 20px;">
							<tr width="200">
							<%MenuVb vObject = (MenuVb)arrListSubMenu.get(3);
								for(MenuVb menuVb1:vObject.getChildren()){
								if("N".equalsIgnoreCase(menuVb1.getSeparator())){%>
									<td <%if(menuVb1.getMenuName().length()<15){ %> width="100" <%}else{ %> width="150" <%} %> height="25" align="left"  style="color:#273270;"><%=menuVb1.getMenuName() %></td>
								<%}}%>
						</tr>
					</table>
				<div id="df" style="border-bottom:2px solid #9B9B9B;margin-bottom:10px;"></div>
				</div>
				</div>				
		</div>
	  <!---------- Admin Header Ends--------------------------------------------------------------------------------->
	
	
	<!---------- Button Starts--------------------------------------------------------------------------------->

		<div id="south">
			   <div id="navcontainer">
				<ul>
					<li><img src="images/add.png" height="30" width="57"/></li>
					<li><img src="images/query.png" height="30" width="57"/></li>
					<li><img src="images/copy.png" height="30" width="57"/></li>
					<li><img src="images/clear.png" height="30" width="57"/></li>
					<li><img src="images/modify.png" height="30" width="57"/></li>
					<li><img src="images/delete.png" height="30" width="57"/></li>
				</ul>
				</div>  
			  </div>
			  
	<!---------- Button Ends--------------------------------------------------------------------------------->
		  
	<div id="mainPage">
	</div>
		  
	<!---------- apanel and bpanel Starts--------------------------------------------------------------------------------->
		

	  <!---------- bpanel Ends--------------------------------------------------------------------------------->

<!-- 	<div id="accesscontrol">
	   <ul class="topnav">
			<li><a href="#">Access Control 1</a>
			<ul>
				<li><a href="usersetup.html" >User Setup 1</a></li>
				<li><a href="#" >Profile Setup 1</a></li>
				<li><a href="#">Menu Maintanance 1</a></li>
				<li><a href="tablemaintenance.html" class="active">Table Maintanance 1</a></li>
			</ul>
		</li>
        <li ><a   href="#">Parameters</a>
		<ul>
		</ul>
		</li>
		<li ><a   href="#">Definitions</a>
		<ul>
			</ul>
		</li>	
		<li ><a class='acc-normal' href="#">Daily Price</a></li>	
		<li ><a class='acc-normal' href="#">Export Rates & Return Series</a></li>	
		<li ><a class='acc-normal' href="#">Balance</a></li>	
		<li ><a class='acc-normal'  href="#">Reporting Balance Sheet</a></li>	
		<li ><a class='acc-normal' href="#">View Audit Data</a></li>	
		</ul>
	</div> -->
	<div id="accesscontrol">
		<% for(int idx = 0; idx < arrListSubMenu.size(); idx++){
			MenuVb menuVb = (MenuVb)arrListSubMenu.get(idx);
			if(menuVb.getMenuGroup() != 3)
		%>
	   <ul class="topnav" id="menuDiv<%=idx%>" style="display:none;">
			<% 
			for(MenuVb menuVb1:menuVb.getChildren()){
			if("N".equalsIgnoreCase(menuVb1.getSeparator())){
				if(menuVb1.getChildren().size() > 0){%>
					<li><a href="#" ><%=menuVb1.getMenuName() %></a>
					<ul>
						<% for(MenuVb menuVb2:menuVb1.getChildren()){
							if("N".equalsIgnoreCase(menuVb2.getSeparator())){%>
							<li><a href="#" onclick="fnLoadScreen('<%=menuVb2.getMenuProgram()%>')"><%=menuVb2.getMenuName() %></a></li>
						<%}} %>
					</ul>
					</li>
				<%}else{%>
					<li ><a class='acc-normal' href="#"><%=menuVb1.getMenuName() %></a></li>						
				<%}
			}
		}%>
		</ul>
		<%} %>
	</div>	
  </body>
</html>