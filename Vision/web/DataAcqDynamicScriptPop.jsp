<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.DataAcquisitionDynamicVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	String actionType = "Clear";
	String strMakerName       = "";
	String strResult = "";
	String strSeverity = "S";
	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	String paramVarName = "";
	String paramVarMes = "";
	ArrayList paramConTypeArr = null;
	DataAcquisitionDynamicVb  dataAcqVb  = null;
	ArrayList<DataAcquisitionDynamicVb> paramsAC = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(httpses.getAttribute("QueryPopupScriptMacro")!=null){
		List list = (ArrayList) httpses.getAttribute("QueryPopupScriptMacro");
		if (list != null && list.size()>0){
		paramVarName=(String)list.get(0);
		paramVarMes=(String)list.get(1);
	  }
	}
   if("Clear".equalsIgnoreCase(actionType)){
		dataAcqVb  = new DataAcquisitionDynamicVb ();
	} %>
<script> 
   $(document).ready(function() {
		var cenH=$('#center').parent().height();
		var mvH=0;
		if($('#divMakerVerifierInner').length>0){
			mvH=$('#divMakerVerifierInner').height();
		}	
		var dataH=cenH - mvH+"px";
		$('#mainDiv').css('height',dataH);

		if(!stringHasValue(document.getElementById('txtPreactDetPop').value)){
			$('#txtScriptprePop').html("");
		}
		if(!stringHasValue(document.getElementById('txtReadDetPop').value)){
			$('#txtScriptredPop').html("");
		}
		 if(!stringHasValue(document.getElementById('txtsourceDetPop').value)){
			$('#txtScriptsrcPop').html("");
		} 
		if(!stringHasValue(document.getElementById('txttargetDetPop').value)){
				$('#txtScripttrgtPop').html("");
			}
		if(!stringHasValue(document.getElementById('txtintegrityDetPop').value)){
			$('#txtScriptintPop').html("");
		}
	});	
   function lightclosereviewMappingWindow(){
	   $('#lightcontentreviewMapping').css('display','none');
   }
</Script>
<form  action="post" name="frmScriptPop" id="frmScriptPop">
<div id="lightScripts" class="" style="display: block;top: 5%;border: 3px solid #005a89;border-top: none;z-index: 35">
<div class="wowwindow-controlbar">
  <div class="close" style="cursor: pointer; margin-top: 5px;" onClick="lightclosereviewMappingWindow();"></div>
     <div class="wowwindow-title"><message:message code="<%=paramVarMes%>"/></div>
     </div>
	     <div class="slidingDivScriptMapping" style="display: block;padding-top:0px !important;">
	     <table border="0" width="100%" cellspacing=0 id="tableID">
	   <tr>
	  <%if(paramVarMes.equalsIgnoreCase("preactivityScripts")){%>
		<center><textarea name="txtScriptprePop"  id="txtScriptprePop" class="txt" maxlength="4000" readonly="readonly"   style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;" cols="85" rows="10"><%=paramVarName %></textarea></center> 
      <%}
      else if(paramVarMes.equalsIgnoreCase("acquisitionReadinessScripts")){%>
       <center><textarea name="txtScriptredPop"  id="txtScriptredPop" class="txt" maxlength="4000" readonly="readonly" style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;" cols="85" rows="10"><%=paramVarName %></textarea></center> 
       <%}
       else if(paramVarMes.equalsIgnoreCase("sourceServerScript")){%>
       <center><textarea name="txtScriptsrcPop"  id="txtScriptsrcPop" class="txt" maxlength="4000" readonly="readonly" style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;" cols="85" rows="10"><%=paramVarName %></textarea></center>
       <%}
       else if(paramVarMes.equalsIgnoreCase("targetServerScript")){%>
       <center><textarea name="txtScripttrgtPop"  id="txtScripttrgtPop" class="txt" maxlength="4000" readonly="readonly" style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;" cols="85" rows="10"><%=paramVarName %></textarea></center>
       <%}
       else if(paramVarMes.equalsIgnoreCase("integrityScriptName")){%>
       <center><textarea name="txtScriptintPop"  id="txtScriptintPop" class="txt" maxlength="4000" readonly="readonly" style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;" cols="85" rows="10"><%=paramVarName %></textarea></center>
       <%}%>       
       </tr>
     </table>
   </div>
 </div>
</form>
