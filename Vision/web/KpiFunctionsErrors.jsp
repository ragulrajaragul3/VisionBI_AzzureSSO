<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.FinAdjOffsetsVb"%>
<%@page import="com.vision.vb.FinAdjPostingsVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.KpiFunctionsVb"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount = 0;
	int Ctr                = 0;
	KpiFunctionsVb vObjMain = null;
	String errors="";
	ExceptionCode exceptionCode= null;
	if (request.getAttribute("errorList") != null){
		errors = (String) request.getAttribute("errorList");
	}
%>
<script>
$(function(){ // DOM READY shorthand

	$('#show_hide').click(function( e ){
        e.preventDefault();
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
        var w=$('#center').parent().width();
		var aw=(w-586)/2;
		$('.white_overlaycontent').css('left',aw);
		$('.white_overlaycontent').css('right',aw);
    });
});

$( "#lightcontent" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
function fnCloseSel(){
	document.getElementById('lightcontent').style.display='none';
	document.getElementById('fadecontent').style.display='none';
}
</script>
<div class="wowwindow-controlbar">
	<div class="x-tool x-tool-toggle x-tool-collapse-west" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="fnCloseSel();" title="<message:message code="clickToClose"/>"></div>
	<span class="wowwindow-title">KPI Functions - Error Logs</span>
	</div>
	<div class="slidingDiv" style="display: block;width: 99% !important;height: 100%;position: 5px;overflow: auto;padding-top: 0px;padding-bottom: 0px">
	 <table style="width:95% !important;margin-top: 10px;margin-bottom: 10px" border="0" cellspacing="0" cellpadding="0" id="gridtableID" align="center" class="display">
	           <thead>
	               <tr>
			        <th style="text-align: left;width: 2%" class="ui-state-default" nowrap><message:message code="siNo"/></th>
			        <th style="width: 4%" class="ui-state-default"><message:message code="type" /></th>
			        <th style="text-align: left;width: 7%" class="ui-state-default" nowrap><message:message code="tableName"/></th>
			        <th style="text-align: left;width: 15%" class="ui-state-default" nowrap><message:message code="status"/></th>
	              </tr>
	           </thead>
	           <tbody>
	        <%
	        if(ValidationUtil.isValid(errors)){
	        	String [] s2 = errors.split("!"); 
				String v = "";
				    for( int i = 0; i < s2.length; i++){
        				v=s2 [i];
           				String[] k=v.split(";");
   					    for( int j = 0; j < 1; j++){%>		
		 		<tr <%if(i%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
					<td id="tdID" style="font-weight:normal;color:#000;text-align:left;padding-left: 6px" nowrap><%=i+1%></td>
					<td id="t">
						<a id="aID"><img style="text-align: center;padding-left:4px" height="15px" width="15px" src="images/Error.gif"></a>
					</td>
					<td id="tdID" style="font-weight:normal;color:#000;text-align:left;padding-left: 6px" nowrap><%=k[0]%></td>
					<td id="tdID" title="<%=k[1]%>" style="font-weight:normal;color:#000;text-align:left;padding-left: 6px" nowrap><%=k[1]%> <message:message code="rowsaffected"/></td>
				</tr>
		    <% }} 
		   }%>
		   </tbody>
		   </table>
</div>
       
<script type="text/javascript">
	var recordSize = <%=intRecCount%>;
	if(recordSize<=20){
		var height1= (parseInt(recordSize)*20);
		$('#similarresults').css('height',height1);
	}else{
		$('#similarresults').css('height',500);
	}
</script>