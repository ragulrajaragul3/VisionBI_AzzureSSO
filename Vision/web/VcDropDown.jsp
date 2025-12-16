<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.MagnifierResultVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0; 
	String actionType = "Clear"; 
  	int Ctr =0;
  	int pageSize = 20;
  	HttpSession httpses = request.getSession();
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	MagnifierResultVb vObjMagTab   = null;
	int queryPopupLength = -1;
	ArrayList<MagnifierResultVb> arrListMain  = null;
	int intDisplaySize     = 20;
	String popUpSelectedDesc="";
	String currMagnifier ="";
	MagnifierResultVb magnifierResultVb = new MagnifierResultVb(); 
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		magnifierResultVb = (MagnifierResultVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
		currMagnifier =exceptionCode.getActionType();
	}
%>
<FORM NAME="frm_magpopup" METHOD="POST" id="frm_magpopup">
	<input type="hidden" name="dynIndex" id="dynIndex" value=""/>
	<input type="hidden" name="currMag" id="txtCurrMag" value=<%=currMagnifier%> />
	<input type="hidden"  id="trIDdropHash" value="<%=magnifierResultVb.getColumnEight()%>" />
	<input type="hidden" name="columnSeven" id="txtDropColumnSeven" value='<%=magnifierResultVb.getColumnSeven()%>' />
	
	<select name="dropDownlist" id="vcDropDownlist"
						style="width: 145px;display:block" class='chosen-select'>
						<option value="-1"><message:message code="select" /></option>
						  <%
							for (Ctr = 1; Ctr < arrListMain.size(); Ctr++) {
								vObjMagTab = (MagnifierResultVb) arrListMain.get(Ctr);
					    	%>
					    	<option value="<%=vObjMagTab.getColumnOne()%>">
							 <%=vObjMagTab.getColumnThree().trim()%></option>
						<%}%>
		 </select>	
</FORM>