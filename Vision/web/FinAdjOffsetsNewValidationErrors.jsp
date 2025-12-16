<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.FinAdjOffsetsNewVb"%>
<%@page import="com.vision.vb.FinAdjPostingsVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.vb.FinAdjOffsetsNewVb"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount = 0;
	int Ctr                = 0;
	FinAdjOffsetsNewVb vObjMain = null;
	ExceptionCode exceptionCode= null;
	ArrayList<FinAdjOffsetsNewVb> arrListMain = null;
	if (request.getAttribute("errorList") != null){
		ArrayList  tempAC= (ArrayList) request.getAttribute("errorList");
		exceptionCode = (ExceptionCode)tempAC.get(0);
		vObjMain = (FinAdjOffsetsNewVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
	}else
		arrListMain = new ArrayList();
	    int intDisplaySize     = 20;
%>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
function fnCloseSel(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
}
</script>
<div class="wowwindow-controlbar">
	<div class="x-tool x-tool-toggle x-tool-collapse-west" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="fnCloseSel();" title="<message:message code="clickToClose"/>"></div>
	<span class="wowwindow-title"><message:message code="finAdjOffsetsErrors" /></span>
	</div>
	<div class="slidingDivSelection" style="display: block;width: 100% !important;height: 100%;position: 5px;overflow: auto;border:none !important;padding-top: 0px;padding-bottom: 0px">
	<form action="post">
		<table border="0" id="tableID" width="60%" cellpadding="0"	cellspacing="1" style="padding-top: 0px;padding-bottom: 10px">
				   <thead>
						<tr>
							<td nowrap id="tdID"><message:message code="country"/>&nbsp;</td>
							<td nowrap id="tdID" style="color: #29ABE1"><%=vObjMain.getCountry()%></td>
							<td nowrap id="tdID"><message:message code="leBook"/>&nbsp;</td>
							<td nowrap id="tdID" style="color: #29ABE1"><%=vObjMain.getLeBook()%></td>
						</tr>
						<tr><td nowrap id="tdID"><message:message code="adjReference"/>&nbsp;</td>
						<td nowrap id="tdID" style="color: #29ABE1"><%=vObjMain.getAdjReference()%></td>
							<td nowrap id="tdID"><message:message code="offsetType"/>&nbsp;</td>
							<td nowrap id="tdID" style="color: #29ABE1"><%=vObjMain.getOffsetType()%></td>
						</tr>
		            </thead>
		</table>
    </form>
	 <table class="display1" id="gridtableID" width="97%" style="margin-bottom: 20px;table-layout: fixed; overflow: hidden;">
		<colgroup>
	        <col width="35px">
	        <col width="200px">
	     </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="type" /></th>
		        <th class="ui-state-default" nowrap><message:message code="errorDescription" /></th>
                </tr>
            </thead>	       
			<tbody>
			<%if (intRecCount >= 1){
				int i=0;
				for(FinAdjOffsetsNewVb finAdjOffsetsVb : arrListMain){
				Ctr++; %>
			<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<td id="t" style="text-align:center;">
				<a id="aID" title="<%=finAdjOffsetsVb.getErrorDesc()%>"><img style="text-align: center;" height="15px" width="15px" src="images/Error.gif"></a>
				</td>
				<td id="t">
					<a id="aID" title="<%=finAdjOffsetsVb.getErrorDesc()%>"><%=finAdjOffsetsVb.getErrorDesc()%></a>
				</td>
			</tr>			
			<%i++;} %>		
			<%}else{
				Ctr = Ctr+2;
				%>
			<tr style="height: 22px !important">
				 <td width="100%" colspan=2 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
			</tr>
		<%}%>
		
		<!-- For Grid -->
		<%if(intRecCount<15){
		  //Ctr = Ctr+2;
 			 for(; Ctr<=15; Ctr++){%>
		  	<tr <%if(Ctr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
		  	<td id="t">&nbsp;</td>
		    <td id="t">&nbsp;</td>
		   </tr>
		 <%}
		  } %>
  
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