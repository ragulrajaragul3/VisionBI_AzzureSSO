<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.VisionPlanningConfigurationVb"%>
<%@page import="com.vision.vb.PlanningLinesVb"%>
<%@page import="com.vision.vb.PlanningOucVb"%>
<%@page import="com.vision.vb.PlanningTabsVb"%>
<%@page import="com.vision.vb.PlanningTabsVb"%>
<%@page import="com.vision.vb.MagnifierResultVb"%>
<%@page import="com.vision.vb.BudgetForecastVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0; 
	String actionType = "Clear"; 
  	//String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S"; 
  	int Ctr =0;
  	int pageSize = 20;
  	int vpRecordCount = 0;
  	HttpSession httpses = request.getSession();
  	ArrayList<PlanningTabsVb> planningTabsAC = null;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	VisionPlanningConfigurationVb visionPlanningConfigurationVb = null;
	NumSubTabVb vObjNumTab   = null;
	MagnifierResultVb vObjMagTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	//VisionPlanningConfigurationVb vObjMain = null;
	PlanningLinesVb selectPlanningLineVb = null;
	PlanningOucVb tmpPlanningOucVb = null;
	PlanningTabsVb planningTabTempVb = null;
	BudgetForecastVb tempBFVb = null;
	ArrayList budgetForecastAC = null;
	ArrayList statusArrayC1 = null;
	ArrayList recordIArrayC1 = null;
	ArrayList dataSourceArrayC = null;
	ArrayList monthArrayC = null;
	String stYear="";
	String pageData="";
	ArrayList<NumSubTabVb> templateArrayC = null;
	ArrayList statusAC = null;
	ArrayList recordAC = null;
	ArrayList oucTypeArrayC = null;
	ArrayList mrlAttrLevelArrayC = null;
	int intBalPopRecCount =0;
	int intOucPopRecCount =0;
	int intMrlPopRecCount =0;
	int intPopDisplaySize= 11;
	int queryPopupLength = -1;
	VisionPlanningConfigurationVb vObjMain = null;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null ){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
	     	oucTypeArrayC = (ArrayList) list.get(8);
			mrlAttrLevelArrayC = (ArrayList) list.get(5);
			intBalPopRecCount = oucTypeArrayC.size();
			pageData = (String) list.get(15);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		visionPlanningConfigurationVb = new VisionPlanningConfigurationVb();
		planningTabsAC = new ArrayList();
		PlanningTabsVb planningTabsVb= new PlanningTabsVb();
		planningTabsAC.add(planningTabsVb);
		visionPlanningConfigurationVb.setPlanningTabsList(planningTabsAC);
	}
	
	ArrayList arrListMain  = null;
	ArrayList queryResult  = null;
	long intMaker           = 0;
	int intApproveEnabling = 0;
	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	MagnifierResultVb magnifierResultVb = new MagnifierResultVb(); 
	ArrayList arrListMenuGroup = null;
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		magnifierResultVb = (MagnifierResultVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
	}
	long totalRows = magnifierResultVb.getTotalRows();
	int index = (magnifierResultVb.getInternalStatus()==0 ? 1: magnifierResultVb.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > magnifierResultVb.getTotalRows() ? magnifierResultVb.getTotalRows() : (index * pageSize)) + " of " + magnifierResultVb.getTotalRows();
%>	

    <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
		vObjMagTab = (MagnifierResultVb) arrListMain.get(Ctr);
	%>
		<%if(vObjMagTab.getColumnOne()!=""){ %> 
	
     	<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		<td align="center" class="<%=Ctr%>" id="ch">
			<input  class="checkbox" type="checkbox" name="balchk<%=Ctr%>" id="balchk<%=Ctr%>" onClick="fnCheckMRL('balchk<%=Ctr%>','<%=vObjMagTab.getColumnOne()%>');">
		</td>
			<td id="t" class="balchk<%=Ctr%>"><%=vObjMagTab.getColumnOne()%></td>
			<td id="t"><%=vObjMagTab.getColumnThree()!=null?vObjMagTab.getColumnThree():""%></td>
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
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}
  } %>
	 
	 
	 <%if (intRecCount > 1){%>
 @-:@<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="background:#ffffff;font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr  class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPagePop1(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPagePop1(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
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
