<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.SurveyDefinitionWb"%>
<%@page import="com.vision.vb.SurveyAssignmentVb"%>
<%@page import="com.vision.vb.StaffIdVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.MagnifierResultVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
	ArrayList checkedList = new ArrayList();
  	String checkedSelStaff = "";
  	String checkedSelStaffName = "";
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	MagnifierResultVb magnifierResultVb = new MagnifierResultVb(); 
	ArrayList roleCodeAC = null;
	ArrayList gradeCodeAC = null;
	ArrayList staffAttributeAC = null;
	SurveyAssignmentVb vObjMain = null;
	MagnifierResultVb vObjMagTab   = null;
	StaffIdVb staffIdVb = null;
	ExceptionCode exceptionCode = null;
	
	
	
	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			roleCodeAC = (ArrayList) list.get(4);
			gradeCodeAC = (ArrayList) list.get(5);
			staffAttributeAC = (ArrayList) list.get(6);
		}		
	}
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	
	
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		magnifierResultVb = (MagnifierResultVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
	}
 	long totalRows = magnifierResultVb.getTotalRows();
	int index = (magnifierResultVb.getCurrentPage()==0 ? 1: magnifierResultVb.getCurrentPage());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > magnifierResultVb.getTotalRows() ? magnifierResultVb.getTotalRows() : (index * pageSize)) + " of " + magnifierResultVb.getTotalRows();
	
%>

 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
		vObjMagTab = (MagnifierResultVb) arrListMain.get(Ctr);
	%>
		<%if(vObjMagTab.getColumnSeven()!=""){ %> 
	
     	<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
			<td align="center" id="chApp">
				<input onClick="fnEachselectallLocal('<%=Ctr %>n');removeUncheckedStaff('chkSelected<%=vObjMagTab.getColumnNine()%>','<%=Ctr%>')" class="<%=Ctr%>" type="checkbox" name="chkSelected<%=Ctr%>" id="chkSelected<%=((vObjMagTab.getColumnNine().length()>23)?vObjMagTab.getColumnNine().substring(0, 23)+"..":vObjMagTab.getColumnNine())%>">
			</td>
			<td id="t">
				<a id="aID" title="<%=((vObjMagTab.getColumnSeven().length()>=23)?vObjMagTab.getColumnSeven():"")%>"><%=((vObjMagTab.getColumnSeven().length()>23)?vObjMagTab.getColumnSeven().substring(0, 23)+"..":vObjMagTab.getColumnSeven())%></a>
			</td>
			<td id="t">
				<a id="aID" title="<%=((vObjMagTab.getColumnEight().length()>=23)?vObjMagTab.getColumnEight():"")%>"><%=((vObjMagTab.getColumnEight().length()>23)?vObjMagTab.getColumnEight().substring(0, 23)+"..":vObjMagTab.getColumnEight())%></a>
			</td>
			<td id="t">
				<a id="aID" title="<%=((vObjMagTab.getColumnNine().length()>=23)?vObjMagTab.getColumnNine():"")%>"><%=((vObjMagTab.getColumnNine().length()>23)?vObjMagTab.getColumnNine().substring(0, 23)+"..":vObjMagTab.getColumnNine())%></a>
			</td>
			<td id="t">
				<a id="aID" title="<%=vObjMagTab.getColumnTen()%>"><%=vObjMagTab.getColumnTen()%></a>
				<input type="hidden" name="txtCountry<%=Ctr%>" id="txSelectedtCountry<%=Ctr%>" value="<%=vObjMagTab.getColumnSeven()%>">
				<input type="hidden" name="txtLeBook<%=Ctr%>" id="txSelectedtLeBook<%=Ctr%>" value="<%=vObjMagTab.getColumnEight()%>"> 
				<input type="hidden" name="txtStaffId<%=Ctr%>" id="txtSelectedtStaffId<%=Ctr%>" value="<%=vObjMagTab.getColumnNine()%>">
				<input type="hidden" name="txtStaffName<%=Ctr%>" id="txtSelectedStaffName<%=Ctr%>" value="<%=vObjMagTab.getColumnTen()%>">
		
			<%if(Ctr==1){ %>
				<input type="hidden" name="currentPage" id="txtCurrentPopPage" value="<%=magnifierResultVb.getCurrentPage() %>"/>
				<input type="hidden" name="totalRows" id="txtPopUpTotalrows" value="<%=magnifierResultVb.getTotalRows() %>"/>
				<input type="hidden" name="internalStatus" id="txtPopUpInternalStatus" value="<%=magnifierResultVb.getInternalStatus() %>"/>
				<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
			<%}%>
			</tr>
		
		<%}%>		
	<%}%>
	
	 
	 <%if(intRecCount<21){
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
  	 <%if(intRecCount<=1){ %>
		<input type="hidden" name="totalRows" id="txtPopUpTotalrows" value="<%=magnifierResultVb.getInternalStatus() %>"/>
	 <%}%> 
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}
  } %>




	
 <% if (intRecCount > 1){%>
	 @-:@
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
<script>
$(document).ready(function(){
	fnCheckedSelectedStaffs();
});
</script>
