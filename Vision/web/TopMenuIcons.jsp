<%@include file="taglib_includes.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.FinAdjRemapsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.ProfileData"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<%
	String popup = "";
	ProfileData vObjMain = new ProfileData();
	int rowNo = 0;
if(request.getAttribute("ExceptionCode")!=null){
	ExceptionCode exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
	vObjMain = (ProfileData)exceptionCode.getOtherInfo();
	rowNo = exceptionCode.getErrorCode();
}
%>

<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });


var ajx_req1;

$(document).ready(function() {
	var cen=$('#center').parent().height();
	var divCen=cen-(100)+"px";
	$('#innerDiv').css('height','230px');
});
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	sessionStorage.setItem("popupSelection",'');
	$('#commonOverlay').remove();
	$('#uniqueOverlay').remove();
}
function fnValidateClose(){
	var selImage = document.getElementById('txtMenuIconValue').value;
	if(!stringHasValue(selImage))
	{
		showAlert("<message:message code='menuIcon' javaScriptEscape='true' />", "<message:message code='alertMenuIcon' javaScriptEscape='true' />", "error", '');
		return false;	
	}
	fnSaveImagePop(<%=rowNo%>,selImage);
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	sessionStorage.setItem("popupSelection",'');
	$('#commonOverlay').remove();
	$('#uniqueOverlay').remove();
}
function checkBoxEnable(chkObj,updateField){
	$('#imgAdjustments').css('box-shadow','');
	$('#imgReports').css('box-shadow','');
	$('#imgParameters').css('box-shadow','');
	$('#imgDB_Patrol').css('box-shadow','');
	$('#imgFinancials').css('box-shadow','');
	$('#imgFin-Mgmt_Structures').css('box-shadow','');
	$('#imgSystem_Admin').css('box-shadow','');
	$('#'+chkObj+'').css('box-shadow','2px 2px 2px 2px #999');
	document.getElementById('txtMenuIconValue').value=updateField;
	<%-- fnSaveImagePop(<%=rowNo%>,updateField); --%>
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="menuIcon" />s</div>
 </div>
 <div class="slidingDivSelection" style="display: block;height: 500px;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;padding-top:0px !important;">
	<div id="innerDiv" style="height: 230px;overflow: auto;margin:10px">
		<form action="post" name="frm_windowpopup" id="frm_windowpopup">
			<input type="hidden" id="popup" name="popup" />
			<input type="hidden" id="txtMenuIconValue" name="txtMenuIconValue" value="<%=vObjMain.getMenuIcon()%>" /> 
			<input type="hidden" id="idPreviousActionType" name="previousActionType" />
			<table id="tableID"  width="100%" cellpadding="0" cellspacing="1" style="margin-top:10px">
			<tr>
			<td id="imgAdjustments" <%if("Adjustments".equalsIgnoreCase(vObjMain.getMenuIcon())){ %> style="box-shadow: 2px 2px 2px 2px #999" <%}%>>
			<label style="text-align: center;">
  				<%-- <input type="radio" id="Adjustments" onClick="checkBoxEnable(this,'Adjustments');" onChange="checkBoxEnable(this,'Adjustments');" name="Adjustments" value="Adjustments" <%if("Adjustments".equalsIgnoreCase(vObjMain.getMenuIcon())){ %>checked="checked" <%}%> style="display:block" /> --%>
  				<img style="padding-left:35px;padding-top: 10px;padding-bottom: 10px" src="images/Adjustments.png" onClick="checkBoxEnable('imgAdjustments','Adjustments');">
			</label>
			</td>
			<td  id="imgReports" <%if("Reports".equalsIgnoreCase(vObjMain.getMenuIcon())){ %> style="box-shadow: 2px 2px 2px 2px #999" <%}%>>
			<label>
  				<%-- <input type="radio" id="Reports" name="Reports" onClick="checkBoxEnable(this,'Reports');" onChange="checkBoxEnable(this,'Reports');" <%if("Reports".equalsIgnoreCase(vObjMain.getMenuIcon())){ %>checked="checked" <%}%> value="Reports" style="display:block" /> --%>
  				<img style="padding-left:35px;padding-top: 10px;padding-bottom: 10px" src="images/Reports.png" onClick="checkBoxEnable('imgReports','Reports');" style="">
			</label>
			</td>
			<td id="imgParameters" <%if("Parameters".equalsIgnoreCase(vObjMain.getMenuIcon())){ %> style="box-shadow: 2px 2px 2px 2px #999" <%}%>>
			<label>
  				<%-- <input type="radio" id="Parameters" name="Parameters" onClick="checkBoxEnable(this,'Parameters');" onChange="checkBoxEnable(this,'Parameters');" <%if("Parameters".equalsIgnoreCase(vObjMain.getMenuIcon())){ %>checked="checked" <%}%> value="Parameters" style="display:block" /> --%>
  				<img style="padding-left:35px;padding-top: 10px;padding-bottom: 10px" src="images/Parameters.png" onClick="checkBoxEnable('imgParameters','Parameters');" style="">
  			</label>
			</td>
			<td id="imgDB_Patrol" <%if("DB_Patrol".equalsIgnoreCase(vObjMain.getMenuIcon())){ %> style="box-shadow: 2px 2px 2px 2px #999" <%}%>>
			<label>
  				<%-- <input type="radio" id="DB_Patrol" name="DB_Patrol" onClick="checkBoxEnable(this,'DB_Patrol');" onChange="checkBoxEnable(this,'DB_Patrol');" value="DB_Patrol" <%if("DB_Patrol".equalsIgnoreCase(vObjMain.getMenuIcon())){ %>checked="checked" <%}%> style="display:block" /> --%>
  				<img style="padding-left:35px;padding-top: 10px;padding-bottom: 10px" src="images/DB_Patrol.png" onClick="checkBoxEnable('imgDB_Patrol','DB_Patrol');" style="">
  				</label>
			</td>
			</tr>
			<tr></tr>
			<tr></tr>
			<tr></tr>
			<tr></tr>
			<tr>
			<td id="imgFinancials" <%if("Financials".equalsIgnoreCase(vObjMain.getMenuIcon())){ %> style="box-shadow: 2px 2px 2px 2px #999" <%}%>>
			<label>
  				<%-- <input type="radio" id="Financials" name="Financials" onClick="checkBoxEnable(this,'Financials');" onChange="checkBoxEnable(this,'Financials');" value="Financials"  <%if("Financials".equalsIgnoreCase(vObjMain.getMenuIcon())){ %>checked="checked" <%}%> style="display:block" /> --%>
  				<img style="padding-left:35px;padding-top: 10px;padding-bottom: 10px" src="images/Financials.png" onClick="checkBoxEnable('imgFinancials','Financials');" style="">
  				</label>
			</td>
			<td id="imgFin-Mgmt_Structures" <%if("Fin-Mgmt_Structures".equalsIgnoreCase(vObjMain.getMenuIcon())){ %> style="box-shadow: 2px 2px 2px 2px #999" <%}%>>
			<label>
  				<%-- <input type="radio" id="Fin-Mgmt_Structures" onClick="checkBoxEnable(this,'Fin-Mgmt_Structures');" onChange="checkBoxEnable(this,'Fin-Mgmt_Structures');" name="Fin-Mgmt_Structures" <%if("Fin-Mgmt_Structures".equalsIgnoreCase(vObjMain.getMenuIcon())){ %>checked="checked" <%}%> value="Fin-Mgmt_Structures" style="display:block" /> --%>
  				<img style="padding-left:35px;padding-top: 10px;padding-bottom: 10px" src="images/Fin-Mgmt_Structures.png" onClick="checkBoxEnable('imgFin-Mgmt_Structures','Fin-Mgmt_Structures');" style="">
  			</label>	
			</td>
			<td id="imgSystem_Admin" <%if("System_Admin".equalsIgnoreCase(vObjMain.getMenuIcon())){ %> style="box-shadow: 2px 2px 2px 2px #999" <%}%>>
			<label>
  				<%-- <input type="radio" id="System_Admin" name="System_Admin" onClick="checkBoxEnable(this,'System_Admin');" onChange="checkBoxEnable(this,'System_Admin');" value="System_Admin" <%if("System_Admin".equalsIgnoreCase(vObjMain.getMenuIcon())){ %>checked="checked" <%}%> style="display:block" /> --%>
  				<img style="padding-left:35px;padding-top: 10px;padding-bottom: 10px" src="images/System_Admin.png" onClick="checkBoxEnable('imgSystem_Admin','System_Admin');" style="">
			</label>
			</td>
			</tr>
			</table>
			
		</form>
	</div>
</div>
<div style="background-color: #D4EEF9 !important;border-color: #252525;border-width: 3px">
	<table border="0" width="200" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
      	<a href="#" style="width: 35px" class="button validate" id="buttonSave" title="<message:message code="ok" />" onclick="fnValidateClose()"><message:message code="ok" /></a>
      </div>
    </td>
 </tr>
</table>
</div>
<style>
#imgSystem_Admin,#imgFin-Mgmt_Structures,#imgFinancials,#imgDB_Patrol,#imgParameters,#imgReports,#imgAdjustments{
width: 62px;
margin: 20px;
padding: 10px;
/* border: 1px solid #29abe1; */
}
</style>