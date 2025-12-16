<%@page import="com.vision.vb.MenuVb"%>
<%@page import="java.util.ArrayList"%>
<%
ArrayList arrListSubMenu1 = null;
ArrayList arrListTemp1 = null;
if(session.getAttribute("menuDetails") != null){
	arrListTemp1 = (ArrayList)session.getAttribute("menuDetails");
	arrListSubMenu1 = (ArrayList)arrListTemp1.get(1);
}
%>
<div  id="accord">
 <div id="accesscontrol">
	<% for(int idx = 0; idx < arrListSubMenu1.size(); idx++){
			MenuVb menuVb = (MenuVb)arrListSubMenu1.get(idx);
			int subIdx = 0;
	%>
	   <ul class="topnav" id="menuDiv<%=menuVb.getMenuGroup()%>" style="display:none;">
			<%for(MenuVb menuVb1:menuVb.getChildren()){
				int subSubIdx = 0;
				if("N".equalsIgnoreCase(menuVb1.getSeparator())){
					if(menuVb1.getChildren().size() > 0){%>
						<li><a href="#" id="aulDiv<%=subIdx%>" ><%=menuVb1.getMenuName() %></a>
						<ul id="navtext" class="ulDiv<%=subIdx%>">
							<% 
							for(MenuVb menuVb2:menuVb1.getChildren()){
								if("N".equalsIgnoreCase(menuVb2.getSeparator())){%>
									<li><a id="anchorulDiv<%=subSubIdx%>" onclick="fnLoadScreen('anchorulDiv<%=subSubIdx%>','ulDiv<%=subIdx%>','<%=idx%>','<%=menuVb2.getMenuProgram() %>.htm','ulDiv<%=subIdx%>tr<%=subSubIdx%>','<%=menuVb2.getMenuName() %>','<%=menuVb2.getMenuGroup() %>')" style="cursor: pointer;"><%=menuVb2.getMenuName() %></a></li>
								<%}
									subSubIdx++;	
								} %>
							</ul>
							</li>
						<%}else{%>
							<li><a class='acc-normal' id='ulDiv<%=subIdx%>tr<%=subSubIdx%>' onclick="fnLoadScreen('ulDiv<%=subIdx%>tr<%=subSubIdx%>','ulDiv<%=subIdx%>','<%=idx%>','<%=menuVb1.getMenuProgram() %>.htm','ulDiv<%=subIdx%>tr<%=subSubIdx%>','<%=menuVb1.getMenuName() %>','<%=menuVb1.getMenuGroup() %>')" style="cursor: pointer;"><%=menuVb1.getMenuName() %></a></li>						
						<%
						}
						subIdx++;
					}
				}%>
			</ul>
		<%} %>
	</div>			
	</div>
	<script type="text/javascript">
		$(".topnav").accordion({
			accordion:true,
			speed: 500,
			closedSign: '<img src="images/arrow_right_white.png"/>',
			id:'1',
			openedSign: '<img src="images/arrow_bottom_white.png"/>'
		});
	</script>