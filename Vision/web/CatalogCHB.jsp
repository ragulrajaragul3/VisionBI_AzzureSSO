<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.util.PDFExportUtil"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.CatalogVb"%>
<%@page import="com.vision.vb.RCColumnsVb"%>
<%@page import="com.vision.vb.RCReportVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.RCReleationsVb"%>
<%@page import="com.vision.vb.RCTreeVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.RCReportFieldsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<link href="css/catalog.css" rel="stylesheet"></link>
<%/* JSP Variables Initialisation */
	int intRecCount        = 0;
	int intPromptRecCount = 0;
	int intRelationsCount =0;
	int errorCode =0;
	String reportId ="";
	String reportName="";
  	String actionType = "Clear";
  	String strMakerName = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	String data="";
	String strVerifierName    = "";
  	HttpSession httpses       = request.getSession();
  	ArrayList<RCColumnsVb> accountBucketsList1     = null;
  	ArrayList<RCTreeVb> accountBucketsList     = null;
	ExceptionCode exceptionCode = null;
	CatalogVb catalogVb = null;
	RCReportVb rcReportVb=null;
	RCTreeVb rcTreeVb = null;
	NumSubTabVb vObjNumTab   = null;
	RCColumnsVb rcColumnsVb = null;
	ArrayList arrListcatalogReportType = null;
	ArrayList joinTypes = null;
	ArrayList formatTypes = null;
	List<RCReleationsVb> relations =null;
	List<RCTreeVb> promptsTree =null;
	int queryPopupLength = -1;
	VisionUsersVb visionUsersVb = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			arrListcatalogReportType = (ArrayList) list.get(0);
		}		
	}
	if(httpses.getAttribute("catalogDisplayPageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("catalogDisplayPageLoadValues");
		if (list != null && list.size()>0){
			joinTypes = (ArrayList) list.get(0);
			formatTypes = (ArrayList) list.get(1);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		catalogVb = new CatalogVb();
		accountBucketsList = new ArrayList();
		rcReportVb = new RCReportVb();
		accountBucketsList.add(rcTreeVb);
		accountBucketsList1 = new ArrayList();
		rcColumnsVb = new RCColumnsVb();
		accountBucketsList1.add(rcColumnsVb);
		catalogVb = new CatalogVb();
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));
		}
		errorCode=exceptionCode.getErrorCode();
		data=exceptionCode.getResponse().toString();
		intRecCount = accountBucketsList.size();
		rcReportVb = (RCReportVb)exceptionCode.getOtherInfo();
		reportName=rcReportVb.getReportName();
		reportId=rcReportVb.getReportId();
		actionType = exceptionCode.getActionType();
		relations = (ArrayList)exceptionCode.getRequest();
		intRelationsCount=relations.size();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		accountBucketsList = (ArrayList)exceptionCode.getResponse();
		for(RCTreeVb rcTreeVb1 : accountBucketsList){
			rcTreeVb1.getAlias();
			if(rcTreeVb1.getChildren().size()>0){
				accountBucketsList1 = (ArrayList)accountBucketsList;
			}
		}
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	boolean isQueryModified = true;
	%>
<link href="css/ui.fancytree.css" rel="stylesheet"></link>
<script src="js/jquery-ui.js" type="text/javascript"></script>
<script src="js/jquery.fancytree-all.js"></script>
<script src="js/jquery.dataTables.js" type="text/javascript"></script>
<script>
var dbStatus = '<%=catalogVb.getDbStatus()%>';
screenVerificationReqd = '<%=catalogVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=catalogVb.getMaker()%>';
recordIndicator = '<%=catalogVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
isNoOpsProfile = true;
updateRestriction= '<%=visionUsersVb.getUpdateRestriction()%>';
country= '<%=visionUsersVb.getCountry()%>';
leBook= '<%=visionUsersVb.getLeBook()%>';
legalVehicle= '<%=visionUsersVb.getLegalVehicle()%>';
regionProvince= '<%=visionUsersVb.getRegionProvince()%>';
businessGroup= '<%=visionUsersVb.getBusinessGroup()%>';
productSuperGroup= '<%=visionUsersVb.getProductSuperGroup()%>';
oucAttribute= '<%=visionUsersVb.getOucAttribute()%>';
sbuCode= '<%=visionUsersVb.getSbuCode()%>';
productAttribute= '<%=visionUsersVb.getProductAttribute()%>';
accountOfficer= '<%=visionUsersVb.getAccountOfficer()%>';
isQueryModified= '<%=isQueryModified%>';
userId='<%=visionUsersVb.getVisionId()%>';

function lookupDescription(item,type){
	if(type=="format"){
		<% for (Ctr = 0; Ctr < formatTypes.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) formatTypes.get(Ctr);
		%>		
		   if (item== <%=vObjNumTab.getNumSubTab()%>){
			   return "<%=vObjNumTab.getDescription()%>";
		   }
		<%}%>   
	}else{
		<% for (Ctr = 0; Ctr < joinTypes.size(); Ctr++){
			vObjNumTab = (NumSubTabVb) joinTypes.get(Ctr);
		%>		
		   if (item== <%=vObjNumTab.getNumSubTab()%>){
			   return "<%=vObjNumTab.getDescription()%>";
		   }
		<%}%>   
	}
	return "";
}
</script>

<FORM NAME="frm_catalogue" id="frm_catalogue" METHOD="POST">
  	    <input type="hidden" name="existsrepId" id="existsrepId" value=""/>
  	    <input type="hidden" name="existsrepName" id="existsrepName" value=""/>
  	    <input type="hidden" name="reptDescExt" id="reptDescExt" value=""/>

	<div class="aligncatalogtoolleft">
	  <table>
		<tr>
			<td style="margin-left:10px;">
				<img src="images/refresh_icon.png" title="<message:message code="refresh"/>" style="border:none;cursor:pointer;" onClick="fnRefresh();"/>
			</td>
			<td>&nbsp;</td>
			<td style="padding-left: 5px;">
			    <img src="images/edit_Ico.png" title="<message:message code="editCatalogue"/>" style="border:none;"/>
			</td>
		</tr>
	  </table>
	</div>
	
	<div class="aligncatalogtoolright">
	   <table>
		 <tr>
			<td style="margin-left:10px;padding-right:7px;">
			   <div class="table-filter-container"><label for="table-filter" style="font-weight:bold;"><message:message code="filterReportWriter"/> </label>
			   <input type="search" id="input-filter" placeholder="<message:message code="search" />" style="width:150px; margin-left: 5px;" class=" x-form-text x-form-field" onkeyup="fnFilterTextQuery(event,this);" onkeypress="fnFilterTextQuery(event,this);"></div>
			</td>
			<td style="padding-right:10px;">
				<img src="images/refresh_icon.png" title="<message:message code="clear"/>" style="border:none;" onClick="fnCatalogRightRefresh();" />
			</td>
			<td style="margin-left:10px;">
				<img src="images/execute.png" title="<message:message code="execute"/>"  style="border:none;"/>
			</td>
			<td>&nbsp;</td>
			<td>
				<img src="images/icon_delete.png" title="<message:message code="delete"/>" style="border:none;"/>
			</td>
			<td>&nbsp;</td>
			<td>
				<img src="images/share.png" title="<message:message code="shareReport"/>" style="border:none;"/>
			</td>
			</tr>
		</table> 
    </div>
    
 	<div id="textbox">
 		<div style="clear:both;"></div>
		<div class="aligncatalogleft">
	 		 <div class="catalog-head">
		   		 <h3 class="panel1_content" id="widget-head-content"><message:message code="catalogue"/></h3>
			 </div>
			 <div style="clear: both;"></div>
			 <div id="aligncataloglefttab">
				  <table class="display1" id="gridtableID" style="margin-left: 0px !important;border:0px !important;width:100%;">
					  <%for (Ctr = 0; Ctr < arrListcatalogReportType.size(); Ctr++){
						  CatalogVb	catalogObjReportType = (CatalogVb) arrListcatalogReportType.get(Ctr);
					  %>
			  			<tr style="color: #000000;height: 22px !important;" <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%> id="Cat<%=Ctr%>">
				  			 <td id="tcatalog" class="Cat<%=Ctr%>" data-dbCId='<%=catalogObjReportType.getCatalogueId()%>' data-dbId='Cat<%=Ctr%>' ><%=catalogObjReportType.getCatalogueDescription()%></td> 
				  		</tr>		
		 			  <%}%>
			 			<input type="hidden" name="catalogueId" id="catalogueId" value=""/>
				  	    <input type="hidden" name="queryString" id="queryString" value=""/>
				  	    <input type="hidden" name="queryType" id="queryType" value=""/>
				  	    <input type="hidden" name="loadcatalogueId" id="loadcatalogueId" value=""/>
				  	    <input type="hidden" name="reportId" id="reportId" value=""/>
				  	    <input type="hidden" name="editrepId" id="editrepId" value=""/>
				  	    <input type="hidden" name="repId" id="repId" value=""/>
				  	    <input type="hidden" name="repName" id="repName" value=""/>
				  	    <input type="hidden" name="hidDragstart" id="hidDragstart" value=""/>
		  		  </table>
	  		</div>	
 		</div>
 		
    	<div class="aligncatalogright">
	  		<div class="catalog-head">
				<h3 class="panel1_content" id="widget-head-content"><message:message code="reports"/></h3>
			 </div>
			 <div style="clear: both;"></div>
			 <div id="aligncatalogrighttab">
				  <table class="display1" id="gridtableID" style="margin-left: 0px !important;border:0px !important;width:100%;">
			  		<tbody></tbody>
		  		</table>
  			 </div>	
		</div>
		<div style="clear: both;"></div>
	</div>
	
	<div id="dialog1">
		<div class="wowwindow-controlbar">
			<div onclick="lightDailogClose();" title="<message:message code="close"/>" style="cursor:pointer;margin-top:5px;" class="close"></div>
			<div class="wowwindow-title"></div>
 		</div>
 		<div id="column1-wrap">
			<div id="context">
				 <input type="hidden" name="relationSize" id="relationSize" value="<%=intRelationsCount%>"/>
				 <input type="hidden" name="countfromtableId" id="countfromtableId" <%if(intRelationsCount >0){%> value="<%=relations.get(0).getFromTableId()%> <%}else{%> value="" <%}%>"/>
				 <input type="hidden" name="promptSize" id="promptSize" value="<%=intRelationsCount%>"/>
			<div style="clear:both;"></div>
		</div>
	    <div id="column1">
			<div id="tree"></div>
		</div>
	    <div id="column2">
		 	<div class="resize" >
				 <table class="display" id="gridtableID1" style="margin-top:0px !important;">
           		    <thead>
              		  <tr>
				          <th class="ui-state-default" style="padding:0px !important;" nowrap><message:message code="field"/></th>
				      	  <th class="ui-state-default" style="padding:0px !important;" nowrap><message:message code="alias"/></th>
  				      	  <th class="ui-state-default" style="padding-top:3px !important;padding-bottom:3px !important;" nowrap><message:message code="display"/><br/><input type="checkbox" id="chkAll" name="chkAll" onClick="fnCheckAll();"/></th>
  				      	  <th class="ui-state-default" style="padding:0px !important;" nowrap><message:message code="sortType"/></th>
  				      	  <th class="ui-state-default" style="padding:0px !important;" nowrap colspan="3"><message:message code="criteria"/></th>
  				      	  <th class="ui-state-default" style="padding:0px !important;" nowrap><message:message code="group"/></th>
    				      <th class="ui-state-default" style="padding:0px !important;" nowrap><message:message code="join"/></th>
    				      <th class="ui-state-default" style="padding:0px !important;" nowrap>&nbsp;</th>
				      </tr>
				      <tr>
		                  <td nowrap></td>
				      	  <td nowrap></td>
  				      	  <td nowrap></td>
  				      	  <td nowrap></td>
  				      	  <td nowrap></td>
   				      	  <td nowrap></td>
   				      	  <td nowrap></td>
  				      	  <td nowrap></td>
    				      <td nowrap></td>
    				      <td nowrap></td>
		                </tr>
	          	  </thead>
	  			  <tbody></tbody>
 			  </table> 			  			
		  </div>	
		  <div id="dragText">
			 <div id="navcontainer">
				<ul style="background-color:#FFF !important;">
					<li id="imgCatLoad" style="display:inline-block"><a href="#" title="<message:message code="load"/>" class="button upload" onclick="fnCatLoad()" style="width:20px !immportant;margin-left: 25px !important;"><message:message code="load"/></a></li>
					<li id="imgCatShowQuery" style="display:inline-block"><a href="#" title="<message:message code="showQuery"/>" class="button large query" onclick="fnCatShowQuery()" style="width:80px !important;margin-left: 25px !important;" nowrap><message:message code="showQuery"/></a></li>
					<li id="imgCatExecute" style="display:inline-block"><a href="#" title="<message:message code="execute"/>" class="button add" onclick="fnCatExecute()" style="width:38px !important;margin-left: 25px !important;"><message:message code="execute"/></a></li>
					<li id="imgCatSave" style="display:inline-block"><a href="#" title="<message:message code="save"/>" class="button save" onclick="fnSaveReport('SaveReport')" style="width:20px !immportant;margin-left: 25px !important;"><message:message code="save"/></a></li>
				    <%-- <li id="imgCatEditQuery" style="display:inline-block"><a href="#" title="<message:message code="editQuery"/>" class="button large edit" onclick="fnCatEditQuery()" style="width:70px !important;margin-left: 25px !important;"><message:message code="editQuery"/></a></li> --%>   
					<li id="imgCatDiscard" style="display:inline-block"><a href="#" title="<message:message code="discard"/>" class="button reject" onclick="fnCatDiscard()" style="width:38px !important;margin-left: 25px !important;"><message:message code="discard"/></a></li>
					<li id="imgCatCopy" style="display:inline-block"><a href="#" title="<message:message code="copy"/>" class="button copy" onclick="fnCatCopy()" style="width:20px !immportant;margin-left: 25px !important;"><message:message code="copy"/></a></li>
					<li id="imgCatClear" style="display:inline-block"><a href="#" title="<message:message code="clear"/>" class="button clear" onclick="fnCatClear()" style="width:20px !immportant;margin-left: 25px !important;"><message:message code="clear"/></a></li>
				</ul>
			</div>
		 </div>
      </div>
	</div>
    <div id="clear"></div>
  </div>

   <div id="dialog1Pop">
		<div class="wowwindow-controlbar">
			<div onclick="lightDailogPopClose();" title="<message:message code="close"/>" style="cursor:pointer;margin-top:5px;" class="close"></div>
			<div class="wowwindow-title"><message:message code="showQuery"/></div>
 		</div>
	 	<textarea style="min-height:300px;background-color:#FFF !important;color:#000 !important;width:99.8% !important;overflow:auto;font-size:12px !important;border: medium none !important;height: 91%;resize: none;" id="txtCustomeQuery" name="txtCustomeQuery" disabled="true" enabled="false" wordWrap="true" onkeypress="fnTextQuery(event,this);" onkeyup="fnTextQuery(event,this);"></textarea>
   </div>
  
   <div id="dialog1Pop1" class="ui-widget-content">
		<div class="wowwindow-controlbar">
				<div onclick="lightDailog1PopClose();" title="<message:message code="close"/>" style="cursor:pointer;margin-top:5px;" class="close"></div>
				<div class="wowwindow-title"><message:message code="visionCatalog"/></div>
	 	</div>
 		<table border="0" width="100%" cellspacing=0 id="tableID" style="font-family:Arial !important;font-size:12px; !important;font-weight:normal !important;">
	 		<tr>
			  <td><message:message code="reportName"/></td>
			  <td style="text-align: left;"><input type="text" class=" x-form-text x-form-field" autocomplete="off" style="width: 350px;" name="reportName" id="reportName" value="" size="80" maxlength="10" disabled></td>
		 	</tr>
	 		<tr><td>&nbsp;</td></tr>
	 		<tr>
			  <td><message:message code="reportDescription"/>&nbsp;</td>
			  <td>
				 <input type="text" maxlength="45" size="80" value="" id="reportDescription" name="reportDescription" style="width: 350px;" autocomplete="off" class=" x-form-text x-form-field">		 	
			  </td>	
	 		</tr>
		</table>
		<div id="btnSaveClose">
			<table border="0" width="200" align="center">
			  <tr>
			    <td id="tdApproverec" width="70">
			      <div align="center" id="imgSave1">
			      	<a href="#" class="button save" id="buttonSave" title="<message:message code="save"/>" onClick="fnPopSaveReport()"><message:message code="save" /></a>
			      </div>
			    </td>
			    <td style="width:10%"></td>
			    <td width="70" id="tdRejectrec" > 
			      <div align="center" id="imgClose" >
			       <a href="#" class="button reject" title="<message:message code="reject"/>" onclick="lightDailog1PopClose()"><message:message code="reject" /></a>
			      </div>
			    </td>
		 	  </tr>
		    </table>
		</div>	
   </div>
</FORM>
	
<%
if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
		</script>
<%}}%>

<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar" style="padding:5px 5px !important;">
		<div onclick="lightclose();" title="<message:message code="close"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;margin-bottom:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>

<div id="lightcontentreview" class="white_overlaycontentreview" style="z-index: 1002;"> 
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="close"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;margin-bottom:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>

<script type="text/javascript">
function isValidTableName(e,vfield){
	 try {
	        if (window.event) {
	            var charCode = e.keyCode;
	        }
	        else if (e) {
	            var charCode = e.which;
	        }
	        else { return true; }
	        if ((charCode > 64 && charCode < 91) || (charCode > 96 && charCode < 123) || (charCode == 8 && charCode != 46) || (charCode > 47 && charCode < 58) || (charCode == 0) ) {
	            return true;
	        }
	        else {
	            return false;
	        }
	    }
	    catch (err) {
	        alert(err.Description);
	    }
}
(function($) {
   $.fn.hasScrollBarHeight = function() {
       return this.get(0).scrollHeight > this.height();
   }
   $.fn.hasScrollBarWidth = function() {
       return this.get(0).scrollWidth > this.width();
   }
})(jQuery);

var ajx_req1;
var ajx_req2;
function fnSelectCriteria1(criteria,trID){
	var cnt=0;
	var cntJoin=0;
	
	$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria').find('option').each(function( i, opt ) {
	    if( opt.value === criteria ) {
	        $(opt).attr('selected', 'selected');
	    }else{
	    	$(opt).removeAttr('selected');
	    }
	});

	 $('#gridtableID1 > tbody > tr > td > select#criteria').each(function(i){
		  	var crit=$(this).val();
		 	if((crit=="=") ||
				(crit==">") ||
				(crit=="<=") ||
				(crit=="<") ||
				(crit==">=") ||
				(crit=="!=") ||
				(crit=="in") ||
				(crit=="not in") ||
				(crit=="like") ||
       (crit=="not like") ||
				(crit=="between") ||
				(crit=="is not null") ||
				(crit=="is null")){
		 			cnt=cnt+1;
		 	}
		});

	 
	 $('#gridtableID1 > tbody > tr > td#join').each(function(i){
			if($(this).find('select').length > 0){
				cntJoin=cntJoin+1;
			}
		});
	
	if( (criteria=="is not null") ||
		(criteria=="is null")) {
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('visibility','hidden');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').attr('data-value','');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('visibility','hidden');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').attr('data-value','');
	}
	if( (criteria=="=") ||
			(criteria==">") ||
			(criteria=="<=") ||
			(criteria=="<") ||
			(criteria==">=") ||
			(criteria=="!=") ||
			(criteria=="in") ||
			(criteria=="not in") ||
			(criteria=="like") ||
		  (criteria=="not like")) {
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('visibility','visible');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('background-color','#FFF');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('visibility','hidden');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').attr('data-value','');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('width','130px');
	}
	if(criteria=="between"){
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('visibility','visible');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('background-color','#FFF');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('visibility','visible');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('background-color','#FFF');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').attr('width','130px');
	}
	var maxSet=0;
		$('#gridtableID1 > tbody > tr > td > select#criteria').each(function(i){
  		  	var crit=$(this).val();
  		 	if((crit=="=") ||
  				(crit==">") ||
  				(crit=="<=") ||
  				(crit=="<") ||
  				(crit==">=") ||
  				(crit=="!=") ||
  				(crit=="in") ||
  				(crit=="not in") ||
  				(crit=="like") ||
  				(crit=="not like") ||
  				(crit=="between") ||
  				(crit=="is not null") ||
  				(crit=="is null")){
  		 			maxSet=i;
  		 			if(cnt>1){
  	   		 			var checkVal=cnt-1;
  	   		 			if(checkVal!=cntJoin){
  							var dataselect= $(this).attr('data-select');
  							if($('#gridtableID1 > tbody > tr.'+dataselect+' > td#join > select').length == "0"){
  		 						$('#gridtableID1 > tbody > tr.'+dataselect+' > td#join').html('<select style="min-width:50px !important;margin-left:2px;margin-left:2px;" name="join'+dataselect+'" id="join'+dataselect+'" onChange="fnJoin(this,'+dataselect+');"><option value="A" selected="selected">AND</option><option value="O">OR</option></select>');
  								cntJoin=cntJoin+1;
  							}
  	   		 			}else{
  	   		 				$('#gridtableID1 > tbody > tr.'+dataselect+' > td#join').html('');
  	   		 			}
  		 			}
  		 	}
  		});
  		cntJoin=0;
		if(criteria=="-1"){
			if($('#gridtableID1 > tbody > tr.'+trID+' > td#join > select').length > 0){
				$('#gridtableID1 > tbody > tr.'+trID+' > td#join').html('');
			}
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('visibility','hidden');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').attr('data-value','');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('visibility','hidden');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').attr('data-value','');
			$('#gridtableID1 > tbody > tr > td#join').each(function(i){
				if($(this).find('select').length > 0){
					cntJoin=cntJoin+1;
				}
			});
			var clVal="";
			if(cnt==cntJoin){
				$('#gridtableID1 > tbody > tr').each(function(i){
					if($(this).find('td#join > select').length > 0){
						clVal=$(this).attr('class');
						
					}
				});
				if(clVal>=0){
					$('#gridtableID1 > tbody > tr.'+clVal+' > td#join').html('');
				}
			}
				return false;
		}

  		cntJoin=0;
		if(	(criteria=="SUM") ||
				(criteria=="AVG") ||
				(criteria=="MIN") ||
				(criteria=="MAX") ||
				(criteria=="COUNT")) {
				$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('visibility','hidden');
				$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').attr('data-value','');
				$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('visibility','hidden');
				$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').attr('data-value','');
				$('#gridtableID1 > tbody > tr > td#join').each(function(i){
					if($(this).find('select').length > 0){
						cntJoin=cntJoin+1;
					}
				});
				var clVal="";
				if(cnt==cntJoin){
					$('#gridtableID1 > tbody > tr').each(function(i){
						if($(this).find('td#join > select').length > 0){
							clVal=$(this).attr('class');
							
						}
					});
					if(clVal>=0){
						$('#gridtableID1 > tbody > tr.'+clVal+' > td#join').html('');
					}
				}
					return false;
			}
}

function CheckCriteria(){
	var rowCount=$('#gridtableID1 > tbody > tr').length;
	var lessrowCount=rowCount-1;
	var	data1='<tr id="row1" class="'+lessrowCount+'"><td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td><td align="center"><select size="1" style="float:left;margin-left: 2px;width: 96%;" id="criteria" name="criteria" onchange="fnSelectCriteria(this,7)" data-select="7"> <option value="-1"></option> <option value="=" selected="selected">=</option></select></td><td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td></tr>';
   $('#gridtableID1 > tbody').append(data1);
   fnSelectCriteria1("=",rowCount);
   $('#gridtableID1 > tbody > tr:last').remove();
	 for(var col = rowCount; col >= 0; col--){
		if($('#gridtableID1 > tbody > tr.'+col+'')){
			var cnt=0;
			var crit=$('#gridtableID1 > tbody > tr.'+col+' > td > select#criteria').val();
		 	 	if((crit=="=") ||
					(crit==">") ||
					(crit=="<=") ||
					(crit=="<") ||
					(crit==">=") ||
					(crit=="!=") ||
					(crit=="in") ||
					(crit=="not in") ||
					(crit=="like") ||
					(crit=="not like") ||
					(crit=="between") ||
					(crit=="is not null") ||
					(crit=="is null")){
			 			cnt=cnt+1;
			 	}
			if(cnt==1){
				$('#gridtableID1 > tbody > tr.'+col+' > td#join').html('');
				return false;
			}
		}
	} 
  
	return false; 
}
function fnCommon1(){
	var rowCount=$('#gridtableID1 > tbody > tr').length;
	   if(rowCount>0){
			$('#gridtableID1 > tbody > tr').each(function(i){
				$(this).attr('class',i);
			});
		    $( "#gridtableID1 > tbody > tr:odd" ).attr( "id", "row2");
			$( "#gridtableID1 > tbody > tr:even" ).attr( "id", "row1");
			
		    $('#gridtableID1 > tbody > tr').each(function(){
		       if($(this).attr('id')=="row2"){
		        $(this).find('td:eq(1) > #alias').css('background-color','#EEEEEE');
		       }
		       if($(this).attr('id')=="row1"){
		        $(this).find('td:eq(1) > #alias').css('background-color','#ffffff');
		       }
		    });
			$('#gridtableID1 > tbody > tr > td > select#criteria').each(function(i){
			  	$(this).attr('onchange','fnSelectCriteria(this,'+i+')');
			 	$(this).attr('data-select',''+i+'');
			});
			$('#gridtableID1 > tbody > tr > td#join').each(function(i){
	   			if(stringHasValue($(this).html())){
	   				$(this).find('select').attr('onchange','fnJoin(this,'+i+')');
	   				$(this).find('select').attr('id','join'+i);
	   				$(this).find('select').attr('name','join'+i);
	   			}
	   		});
			$('#gridtableID1 > tbody > tr > td > select#sortType').each(function(i){
			  	$(this).attr('onchange','fnSortType(this,'+i+')');
			 	$(this).attr('data-select',''+i+'');
			});
			$('#gridtableID1 > tbody > tr > td > input[name="displayFlag"]').each(function(i){
			  	$(this).attr('onClick','fnDisplayFlag(this,'+i+')');
			});
			$('#gridtableID1 > tbody > tr > td > input[name="groupBy"]').each(function(i){
			  	$(this).attr('onClick','fnGroupBy(this,'+i+')');
			});
			$('#gridtableID1 > tbody > tr > td > img').each(function(i){
			  	$(this).attr('onclick','fnRemove(this,'+i+')');
			});
			
	    $('#gridtableID1 > tbody > tr').each(function(){
	  	    if(stringHasValue($(this).find('td:eq(1)').attr('data-value'))){
	      	    var aliasVal=$(this).find('td:eq(1)').attr('data-value');
	      	    $('.resize > #gridtableID1 > tbody > tr > td:eq(1) > #alias').val(aliasVal);
	  	    }
	  	    if(stringHasValue($(this).find('td:eq(5)').attr('data-value'))){
	      	    var criteria1Val=$(this).find('td:eq(5)').attr('data-value');
	      	    $('.resize > #gridtableID1 > tbody > tr > td:eq(5) > #criteria1').val(criteria1Val);
	  	    }
	  	  	if(stringHasValue($(this).find('td:eq(6)').attr('data-value'))){
	      	    var criteria2Val=$(this).find('td:eq(6)').attr('data-value');
	      	    $('.resize > #gridtableID1 > tbody > tr > td:eq(6) > #criteria2').val(criteria2Val);
	  	    }
	    });
	    $('#gridtableID1 > tbody > tr').each(function(i){
	    	 if($('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td > input[name="displayFlag"]').prop('checked')==false){
	    		 $('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td > input[name="displayFlag"]').prop('checked',false);
	    	 }
	    	 if($('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td > input[name="groupBy"]').prop('checked')==false){
	    		 $('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td > input[name="groupBy"]').prop('checked',false);
	    	 }
	   });   	
	}
}		

(function($){
    //make new jQuery selector :containsCI, which is a case insensitive :contains
    $.extend($.expr[":"],{"containsCI": function(elem, i, match, array)
    {
            return(elem.textContent||elem.innerText||"").toLowerCase().indexOf((match[3]||"").toLowerCase())>=0;
    }});
    //searchtable plugin.
    //Parameter o: options object.
    //          o.className: style class for input field. Not required.
    //          o.text: text appearing as hint in text box. Only supported by modern browsers. Not required
    $.fn.searchtable = function(o)
    {
            o=$.extend({},o);
            this.each(function()
            {
                    var tableSe = $(this);
                    var allRows = tableSe.find('tr');
                    var txt = $('<input type="text" onkeypress="fnFilterTextQuery(event,this);" onkeyup="fnFilterTextQuery(event,this);" class=" x-form-text x-form-field" style="width:150px; margin-left: 5px;" placeholder="search" id="input-filter">');
                    if(typeof o.className === 'string')
                            txt.addClass(o.className);
                    if(typeof o.text === 'string')
                            txt.attr('placeholder',o.text);
                    txt.keyup(function()
                    {
                            var d = txt.val();
                            if(d === '')
                                allRows.show();
                            else
                            {
                                    allRows.hide();
                                    allRows.filter(function()
                                    {
                                            var r = $(this);
                                            if (r.is(":containsCI('"+d+"')"))
                                                    return true;
                                            return false;
                                    }).show();
                            }
                    });
                    tableSe.wrap('<div>');
                    $('#input-filter').remove();
                    $('.table-filter-container').append(txt);
            });
	  };
})(jQuery);


function resizeDatatable(){
	if($('.resize > #gridtableID1_wrapper').length > 0){
	    var tblHeadHeight = $('.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
	    var tblBodyHeight = $('.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollBody').height();
	    var mainDivHeight = $('div.resize').height();
	    var mainDivWidth  = $('div.resize').width();
	    var tblBodyHeightFinal = mainDivHeight - tblHeadHeight;
	    $('.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollBody').css("height",tblBodyHeightFinal+"px");
	    $('.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollBody').css("min-height",tblBodyHeightFinal+"px");
	    $('.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollBody').css("width",mainDivWidth+"px");
	    $('.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',$('.dataTables_scroll > .dataTables_scrollBody').width()+"px");
	    $('.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',$('.dataTables_scroll > .dataTables_scrollHead').width()+"px");
	    $('.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',$('.dataTables_scroll > .dataTables_scrollBody').width()+"px");
	    if(table != undefined){
		    if(table.length>0){
				table.fnAdjustColumnSizing(false);
				var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
			}
		}
	}else if($('.viewRept_bottom > #reptTableOuter > #reptTable_wrapper').length > 0){
	    if(table != undefined){
			if(table.length>0){
				table.fnAdjustColumnSizing(); 
					setTimeout(function (){ 
					  table.fnAdjustColumnSizing(false);
					    if($("div#Above1000rows").length>0){
							var mainDivHeight = $('.viewRept_bottom').height();
							var mainDivwidth = $('.viewRept_bottom').width();
							var bodyDivwidth = $('#reptTableOuter > #reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').width();
							var tblHeadHeight = $('#reptTableOuter > #reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
							var SetTblBodyHeight = (mainDivHeight - 15) - tblHeadHeight;
							$('#reptTableOuter > #reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',SetTblBodyHeight-25+"px");
							if(mainDivwidth > bodyDivwidth){
								$('#reptTableOuter > #reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
								$('#reptTableOuter > #reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
								$('#reptTableOuter > #reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width','auto');
								$('#reptTableOuter > #reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
								$('#reptTableOuter > #reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width','auto');
							} 
			             }
					}, 500);
				}
		}
	}
}

$(window).resize(function(){
	var partitleheight=$('#partitle').height();
	var actPartitleheight=partitleheight+40+"px";
	$('#column2').height(actPartitleheight);
	$('#column1').height(actPartitleheight);
	resizeDatatable();
	setTimeout(function(){
		  $('div#tree > ul.fancytree-container').css('height',actPartitleheight);
		  $('div#tree > ul.fancytree-container').css('min-height',actPartitleheight);
	},200);		
	setTimeout(function(){
		 $('div#tree > ul.fancytree-container').css('height',$('div#tree > ul.fancytree-container').height()-2+"px");
		 $('div#tree > ul.fancytree-container').css('min-height',$('div#tree > ul.fancytree-container').height()-2+"px");
	},300);
	setTimeout(function(){
		resizeDatatable();
   },500);
});


$(function(){
	if ($.browser.msie  && parseInt($.browser.version, 10) == 9){
		if($('.x-panel-body > div > #frm_catalogue > #textbox > .aligncatalogleft > #aligncataloglefttab').length > 0){
			$('.x-panel-body > div > #frm_catalogue > #textbox > .aligncatalogleft > #aligncataloglefttab').css({'background':'url(images/TreeGradientBg22x22.png) repeat'});
			$('.x-panel-body > div > #frm_catalogue > #textbox > .aligncatalogright > #aligncatalogrighttab').css({'background':'url(images/TreeGradientBg22x22.png) repeat'});
			$('.x-panel-body > div > #frm_catalogue > #textbox > .aligncatalogleft').css({'background':'url(images/TreeGradientBg22x22.png) repeat'});
			$('.x-panel-body > div > #frm_catalogue > #textbox > .aligncatalogleft').css({'background':'url(images/TreeGradientBg22x22.png) repeat'});
		 }
		if($('#column1').length > 0){
			$('#column1').css({'background':'url(images/TreeGradientBg20x20.png) repeat'});
		 }
		if($('.resize').length > 0){
			$('.resize').css({'background':'url(images/TreeGradientBg25x25.png) repeat'});
		 }
		if($('.resize >  #gridtableID1_wrapper').length > 0){
			$('.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollBody').css({'background':'url(images/TreeGradientBg30x30.png) repeat'});
		 }
		
	} // End IE9

	$.fn.textWidth = function(text, font) { // Text width calculation
	     if (!$.fn.textWidth.fakeEl) $.fn.textWidth.fakeEl = $('<span>').hide().appendTo(document.body);
	     $.fn.textWidth.fakeEl.text(text || this.val() || this.text()).css('font', font || this.css('font'));
	     return $.fn.textWidth.fakeEl.width();
	 };
	$("#gridtableID1 tbody").sortable({
		cursor: "move",
		  placeholder: "ui-state-highlight",
		start:function(event, ui){
			start = ui.item.prevAll().length + 1;
		},
		update: function(event, ui) {
			end = ui.item.prevAll().length + 1;
	         var tr = $(ui.item.context);
			 var id = ui.item.context.children[0].innerHTML;
			 fnCommon1();
		 }
	});   		
	var start;
	var end;
	var indexVal;
		
	var outside = 0;
	$(".resize").droppable({
	  hoverClass: "drophover",
	  addClasses: true,
	  placeholder: "ui-state-highlight",
	  forcePlaceholderSize: true,
     hoverClass: 'droppable-hover',
     over: function(event,ui) {
         var $this = $(this);
     },
	  drop: function(event,ui) {
         $("#gridtableID1 > tbody > tr").mouseover(function(){
     	     $(this).css("background","none");
	       });
         $("#gridtableID1 > tbody > tr").mousemove(function(){
      	     $(this).css("background","none");
	       });			  
		  var sourceNode = $(ui.helper).data("ftSourceNode");
		  if(sourceNode=== undefined){
				var start;
				var end;
				$("#gridtableID1 tbody").sortable({
					cursor: "move",
					  placeholder: "ui-state-highlight",
					start:function(event, ui){
						start = ui.item.prevAll().length + 1;
					},
					update: function(event, ui) {
						end = ui.item.prevAll().length + 1;
				         var tr = $(ui.item.context);
						 var id = ui.item.context.children[0].innerHTML;
						fnCommon1();
						CheckCriteria();
					 }
				});   	
		  }else{
			  var rowCount="0";
			  if(($('#gridtableID1 tbody').html()=="") || ($('#gridtableID1 tbody').html()===undefined) || ($('#gridtableID1 tbody').html()==null)){
			  }else{
				   rowCount=$('#gridtableID1 > tbody > tr').length;
			  }		
			  document.getElementById('txtCustomeQuery').value='';
			  var data1="";
			  var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
				if(dpHierarchy=="0"){
				  document.getElementById('editrepId').value="";
					isQueryModified = true;
				}
			  document.getElementById('queryString').value="";
			  document.getElementById('queryType').value="";
				  
		  if((sessionStorage.getItem("nodechilddrag")===undefined ) || (sessionStorage.getItem("nodechilddrag")=="") || (sessionStorage.getItem("nodechilddrag")==null)){
			  //If we drag parent table 
			  var tempstructure= sessionStorage.getItem("nodeparentdrag");
			  var str_array = tempstructure.split(',');
			  for(var i = 0; i < str_array.length; i++) {
					 var rowCount="0";
					 if(($('#gridtableID1 tbody').html()=="") || ($('#gridtableID1 tbody').html()===undefined) || ($('#gridtableID1 tbody').html()==null)){
					 }else{
						 rowCount=$('#gridtableID1 > tbody > tr').length;
					 }	
			 		 str_array[i] = str_array[i].replace(/^\s*/, "").replace(/\s*$/, "");
			 		 var datarownum=0;
			 	     $('#tree > ul > li').each(function(i){
			              if($(this).attr('data-basetablealias')==sessionStorage.getItem("nodeparenttitle")){
				               datarownum=$(this).attr('data-rownum')
				            }
		          	  });
		          	 var dnum="0";
			 	     $('#tree > ul > li').each(function(i){
			              if($(this).attr('data-basetablealias')==sessionStorage.getItem("nodeparenttitle")){
				               datarownum=$(this).attr('data-rownum');
				                  dnum=i;
				 	            }
		          	  });
			    }
			      $('#tree > ul > li:eq('+dnum+')').children("ul").find("li").each(function(i){
		 	    	  var colType=$(this).attr('data-coltype');
	                  var colName=$(this).attr('data-colName');
	 				  var alias=$(this).attr('data-alias');
					  var tableid=$(this).attr('data-tableid');
					  var tablename=$(this).attr('data-tablename');
					  var tablealias=$(this).attr('data-tablealias');
					  var formattype=$(this).attr('data-formattype');
					  var joincondition=$(this).attr('data-joincondition');
			          var colDisplayType=$(this).attr('data-coldisplaytype');

			         
			        if(stringHasValue(alias) && colType=="D"){
		        	 	 data1=data1+'<tr id="row1"><td style="text-align: left !important; padding-left: 5px;padding-right: 5px;" data-coldisplaytype="'+colDisplayType+'" data-joincondition="'+joincondition+'" data-formattype='+formattype+' data-tablealias='+tablealias+' data-tablename='+tablename+' data-tableid='+tableid+' data-coltype='+colType+' data-colname='+colName+' data-alias='+alias+' >'+colName+'</td><td align="left" ><input type="text"  maxlength="30"   size="100" style="border:none !important;width:93%;text-align:left;" value="'+alias+'" id="alias" name="alias" class="x-form-text x-form-field"></td><td align="center" id="ch"><input type="checkbox" id="chk" name="displayFlag" class="checkbox" checked="checked" onClick="fnDisplayFlag(this);"></td><td align="center" ><select size="1"  id="sortType" name="sortType" onChange="fnSortType(this);"><option value="-1"></option><option value="A">Ascending</option><option value="D">Descending</option></select></td><td align="center"><select size="1" style="float:left;margin-left: 2px;width: 96%;" id="criteria" name="criteria" onChange="fnSelectCriteria(this);" disabled="disabled"> <option value="-1"></option> <option value="=">=</option><option value=">">></option><option value="<="><=</option><option value="<"><</option><option value=">=">>=</option><option value="!=">!=</option><option value="like">like</option><option value="not like">not like</option><option value="in">in</option><option value="not in">not in</option><option value="between">between</option><option value="is not null">is not null</option><option value="is null">is null</option><option value="SUM">SUM</option><option value="AVG">AVG</option><option value="MIN">MIN</option><option value="MAX">MAX</option><option value="COUNT">COUNT</option></select></td><td><input type="text" maxlength="255" size="100" style="visibility: hidden;width:130px !important;margin-top: 2px;" value="" id="criteria1" name="criteria1" class="x-form-text x-form-field"></td><td align="center"><input type="text" maxlength="255" size="100" style="visibility: hidden;width:130px !important;" value="" id="criteria2" name="criteria2" class="x-form-text x-form-field"></td><td align="center" ><input type="checkbox" id="groupBy" name="groupBy" class="checkbox" onClick="fnGroupBy(this);"></td><td align="center" id="join"></td><td align="center" ><img title="Remove" style="cursor:pointer;" src="images/icon_delete.png"/></td></tr>';
		        	  }else{
		        		 data1=data1+'<tr id="row1"><td style="text-align: left !important;  padding-left: 5px;padding-right: 5px;" data-coldisplaytype="'+colDisplayType+'" data-joincondition="'+joincondition+'" data-formattype='+formattype+' data-tablealias='+tablealias+' data-tablename='+tablename+' data-tableid='+tableid+' data-coltype='+colType+' data-colname='+colName+' data-alias='+alias+' >'+colName+'</td><td align="left" ><input type="text" maxlength="30"   size="100" style="border:none !important;width:93%;text-align:left;" value="'+alias+'" id="alias" name="alias" class="x-form-text x-form-field"></td><td align="center" id="ch"><input type="checkbox" id="chk" name="displayFlag" class="checkbox" checked="checked" onClick="fnDisplayFlag(this);"></td><td align="center" ><select size="1"  id="sortType" name="sortType" onChange="fnSortType(this);"><option value="-1"></option><option value="A">Ascending</option><option value="D">Descending</option></select></td><td align="center"><select size="1" style="float:left;margin-left: 2px;width: 96%;" id="criteria" name="criteria" onChange="fnSelectCriteria(this);"> <option value="-1"></option> <option value="=">=</option><option value=">">></option><option value="<="><=</option><option value="<"><</option><option value=">=">>=</option><option value="!=">!=</option><option value="like">like</option><option value="not like">not like</option><option value="in">in</option><option value="not in">not in</option><option value="between">between</option><option value="is not null">is not null</option><option value="is null">is null</option><option value="SUM">SUM</option><option value="AVG">AVG</option><option value="MIN">MIN</option><option value="MAX">MAX</option><option value="COUNT">COUNT</option></select></td><td><input type="text" maxlength="255" size="100" style="visibility: hidden;width:130px !important;margin-top: 2px;" value="" id="criteria1" name="criteria1" class="x-form-text x-form-field"></td><td align="center"><input type="text" maxlength="255" size="100" style="visibility: hidden;width:130px !important;" value="" id="criteria2" name="criteria2" class="x-form-text x-form-field"></td><td align="center" ><input type="checkbox" id="groupBy" name="groupBy" class="checkbox"  onClick="fnGroupBy(this);"></td><td align="center" id="join"></td><td align="center" ><img title="Remove" style="cursor:pointer;" src="images/icon_delete.png"/></td></tr>';
		        	  }
			      });

		  }else{
				  //If we drag child 
				 var d=sessionStorage.getItem("nodechilddrag");
	        	 var colType=sessionStorage.getItem("colType");
	        	 var colName=sessionStorage.getItem("colName");
	        	 var alias=sessionStorage.getItem("alias");
	        	 var tableid=sessionStorage.getItem("tableid");
	        	 var tablename=sessionStorage.getItem("tablename");
	        	 var tablealias=sessionStorage.getItem("tablealias");
	        	 var formattype=sessionStorage.getItem("formattype");
	        	 var joincondition=sessionStorage.getItem("joincondition");
	        	 var colDisplayType=sessionStorage.getItem("colDisplaytype");
	        	 if(stringHasValue(alias) && colType=="D"){
	        		data1='<tr id="row1"><td style="text-align: left !important; padding-left: 5px;padding-right: 5px;" data-coldisplaytype="'+colDisplayType+'" data-joincondition="'+joincondition+'" data-formattype='+formattype+' data-tablealias='+tablealias+' data-tablename='+tablename+' data-tableid='+tableid+' data-coltype='+colType+' data-colname='+colName+' data-alias='+alias+' >'+colName+'</td><td align="left" ><input type="text"  maxlength="30"   size="100" style="border:none !important;width:93%;text-align:left;" value="'+alias+'" id="alias" name="alias" class="x-form-text x-form-field"></td><td align="center" id="ch"><input type="checkbox" id="chk" name="displayFlag" class="checkbox" checked="checked" onClick="fnDisplayFlag(this);"></td><td align="center" ><select size="1"  id="sortType" name="sortType" onChange="fnSortType(this);"><option value="-1"></option><option value="A">Ascending</option><option value="D">Descending</option></select></td><td align="center"><select size="1" style="float:left;margin-left: 2px;width: 96%;" id="criteria" name="criteria" onChange="fnSelectCriteria(this);" disabled="disabled"> <option value="-1"></option> <option value="=">=</option><option value=">">></option><option value="<="><=</option><option value="<"><</option><option value=">=">>=</option><option value="!=">!=</option><option value="like">like</option><option value="not like">not like</option><option value="in">in</option><option value="not in">not in</option><option value="between">between</option><option value="is not null">is not null</option><option value="is null">is null</option><option value="SUM">SUM</option><option value="AVG">AVG</option><option value="MIN">MIN</option><option value="MAX">MAX</option><option value="COUNT">COUNT</option></select></td><td><input type="text"  maxlength="255" size="100"  style="visibility:hidden;width:130px !important;" value="" id="criteria1" name="criteria1" class="x-form-text x-form-field"></td><td align="center"><input type="text" maxlength="255" size="100" style="visibility: hidden;width:130px !important;" value="" id="criteria2" name="criteria2" class="x-form-text x-form-field"></td><td align="center" ><input type="checkbox" id="groupBy" name="groupBy" class="checkbox" onClick="fnGroupBy(this);"></td><td align="center" id="join"></td><td align="center" ><img title="Remove" style="cursor:pointer;" src="images/icon_delete.png"/></td></tr>';
	        	 }else{
	        		data1='<tr id="row1"><td style="text-align: left !important; padding-left: 5px;padding-right: 5px;" data-coldisplaytype="'+colDisplayType+'" data-joincondition="'+joincondition+'" data-formattype='+formattype+' data-tablealias='+tablealias+' data-tablename='+tablename+' data-tableid='+tableid+' data-coltype='+colType+' data-colname='+colName+' data-alias='+alias+' >'+colName+'</td><td align="left" ><input type="text"  maxlength="30"   size="100" style="border:none !important;width:93%;text-align:left;" value="'+alias+'" id="alias" name="alias" class="x-form-text x-form-field"></td><td align="center" id="ch"><input type="checkbox" id="chk" name="displayFlag" class="checkbox" checked="checked" onClick="fnDisplayFlag(this);"></td><td align="center" ><select size="1"  id="sortType" name="sortType" onChange="fnSortType(this);"><option value="-1"></option><option value="A">Ascending</option><option value="D">Descending</option></select></td><td align="center"><select size="1" style="float:left;margin-left: 2px;width: 96%;" id="criteria" name="criteria" onChange="fnSelectCriteria(this);"> <option value="-1"></option> <option value="=">=</option><option value=">">></option><option value="<="><=</option><option value="<"><</option><option value=">=">>=</option><option value="!=">!=</option><option value="like">like</option><option value="not like">not like</option><option value="in">in</option><option value="not in">not in</option><option value="between">between</option><option value="is not null">is not null</option><option value="is null">is null</option><option value="SUM">SUM</option><option value="AVG">AVG</option><option value="MIN">MIN</option><option value="MAX">MAX</option><option value="COUNT">COUNT</option></select></td><td><input type="text"  maxlength="255" size="100" style="visibility:hidden;width:130px !important;" value="" id="criteria1" name="criteria1" class="x-form-text x-form-field"></td><td align="center"><input type="text" maxlength="255" size="100" style="visibility: hidden;width:130px !important;" value="" id="criteria2" name="criteria2" class="x-form-text x-form-field"></td><td align="center" ><input type="checkbox" id="groupBy" name="groupBy" class="checkbox" onClick="fnGroupBy(this);"></td><td align="center" id="join"></td><td align="center" ><img title="Remove" style="cursor:pointer;" src="images/icon_delete.png"/></td></tr>';
	        	 }

		  }
			     $('.resize > #gridtableID1').removeAttr('class');
			     $('.resize > #gridtableID1').attr("class","gridView");
		     	 var len=$('.dataTables_scrollBody > #gridtableID1 > tbody > tr').length;
				 if(len=="0"){
			         $('#gridtableID1 > tbody').append(data1);
			    	  table = $('.resize > #gridtableID1').dataTable( {
		            		"scrollX": "100%",
		            		"scrollY":""+($(".resize").height() - 40)+"px",
			                "scrollCollapse": true,
			                "paging": false,
			                "searching": false,
			        		"info": false,
			        		"ordering": false,
			        		"bAutoWidth": false,
				            "destroy": true,
				            "columns": [
			                            { width: "10%" },
			                            { width: "19%" },
			                            { width: "10%" },
			                            { width: "10%" },
			                            { width: "10%" },
			                            { width: "10%" },
			                            { width: "10%" },
			                            { width: "8%" },
			                            { width: "8%" },
			                            { width: "5%" }
			                        ]
		      	 		 });
			    	    var tblHeadHeight = $('div.resize > #gridtableID1').height(); // before DataTble call Header Height
						var mainDivHeight = $('div.resize').height();
						var tblBodyHeightFinal = mainDivHeight - tblHeadHeight;
						$('div.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollBody').css("min-height",tblBodyHeightFinal+"px");
						if(table.length>0){
							table.fnAdjustColumnSizing(false);
							var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
						}
						$('#chk').prop('checked', true);  

				 }else{
					    $('#gridtableID1 > tbody > tr').each(function(i){
				      	    if(stringHasValue($('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(1) > #alias').val())){
					      	    var aliasVal=$('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(1) > #alias').val();
					      	    $('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(1) > #alias').attr('data-value',aliasVal);
				      	    }
				      	    if(stringHasValue($('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(5) > #criteria1').val())){
					      	    var criteria1Val=$('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(5) > #criteria1').val();
					      	    $('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(5) > #criteria1').attr('data-value',criteria1Val);
				      	    }
				      	  	if(stringHasValue($('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(6) > #criteria2').val())){
					      	    var criteria2Val=$('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(6) > #criteria2').val();
					      	    $('.dataTables_scrollBody > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(6) > #criteria2').attr('data-value',criteria2Val);
				      	    }
					   });
						if(document.getElementById('hidDragstart').value !="" && document.getElementById('hidDragstart').value != null){
							indexVal = document.getElementById('hidDragstart').value;
							  	if(indexVal==""){
							  		indexVal="undefined";
								}
							  	if(indexVal=="0" || indexVal==0){
								  	$("#gridtableID1 > tbody > tr").eq(indexVal).after(data1);
								}else if(indexVal===undefined || indexVal=="undefined"){
									$("#gridtableID1 > tbody").append(data1);
						        	indexVal="";
								}else{
									$("#gridtableID1 > tbody > tr").eq(indexVal).after(data1);
							    }
							  	document.getElementById('hidDragstart').value ="";
						}else{
							  indexVal ="";
							  $("#gridtableID1 > tbody > tr").mouseover(function(){
						             indexVal = $(this).attr('class');
						      });
							  	if(indexVal==""){
							  		indexVal="undefined";
								}
							  	if(indexVal=="0" || indexVal==0){
								  	$("#gridtableID1 > tbody > tr").eq(indexVal).after(data1);
								}else if(indexVal===undefined || indexVal=="undefined"){
									$("#gridtableID1 > tbody").append(data1);
						        	indexVal="";
								}else{
									$("#gridtableID1 > tbody > tr").eq(indexVal).after(data1);
							    }
							  	indexVal ="";
						 }
					  $('#gridtableID1 > tbody > tr').each(function(i){
				      	    if(stringHasValue($('.resize > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(1) > #alias').attr('data-value'))){
					      	    var aliasVal=$('.resize > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(1) > #alias').attr('data-value');
					      	    $('.resize > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(1) > #alias').val(aliasVal);
				      	    }
				      	    if(stringHasValue($('.resize > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(5) > #criteria1').attr('data-value'))){
					      	    var criteria1Val=$('.resize > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(5) > #criteria1').attr('data-value');
					      	    $('.resize > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(5) > #criteria1').val(criteria1Val);
				      	    }
				      	  	if(stringHasValue($('.resize > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(6) > #criteria2').attr('data-value'))){
					      	    var criteria2Val=$('.resize > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(6) > #criteria2').attr('data-value');
					      	  $('.resize > #gridtableID1 > tbody > tr:eq('+i+') > td:eq(6) > #criteria2').val(criteria2Val);
				      	    }
					   });
				 }
	        	   var rowCount=$('#gridtableID1 > tbody > tr').length;
				   if(rowCount>0){
					   $( "#gridtableID1 > tbody > tr:odd" ).attr( "id", "row2" );
					   $('#chkAll').prop('checked', true);  
						$('#gridtableID1 > tbody > tr').each(function(i){
				   		  	$(this).attr('class',i);
				   		});
				   		$('#gridtableID1 > tbody > tr > td > select#criteria').each(function(i){
				   		  	$(this).attr('onchange','fnSelectCriteria(this,'+i+')');
				   		 	$(this).attr('data-select',''+i+'');
				   		});
				   		$('#gridtableID1 > tbody > tr > td#join').each(function(i){
				   			if(stringHasValue($(this).html())){
				   				$(this).find('select').attr('onchange','fnJoin(this,'+i+')');
				   				$(this).find('select').attr('id','join'+i);
				   				$(this).find('select').attr('name','join'+i);
				   			}
				   		});
				   		$('#gridtableID1 > tbody > tr > td > select#sortType').each(function(i){
				   		  	$(this).attr('onchange','fnSortType(this,'+i+')');
				   		 	$(this).attr('data-select',''+i+'');
				   		});
				   		$('#gridtableID1 > tbody > tr > td > input[name="displayFlag"]').each(function(i){
				   		  	$(this).attr('onClick','fnDisplayFlag(this,'+i+')');
				   		});
				   		$('#gridtableID1 > tbody > tr > td > input[name="groupBy"]').each(function(i){
				   		  	$(this).attr('onClick','fnGroupBy(this,'+i+')');
				   		});
				  		$('#gridtableID1 > tbody > tr > td > img').each(function(i){
				   		  	$(this).attr('onclick','fnRemove(this,'+i+')');
				   		});   	
				   }
				   $('#gridtableID1 > tbody > tr').each(function(){
			      	    if($(this).attr('id')=="row2"){
			      	    	$(this).find('td:eq(1) > #alias').css('background-color','#EEEEEE');
			      	    }
				   });
				   resizeDatatable();
				   	var start;
					var end;
					$("#gridtableID1 tbody").sortable({
						cursor: "move",
						start:function(event, ui){
						// 0 based array, add one
						start = ui.item.prevAll().length + 1;
						},
						update: function(event, ui) {
						// 0 based array, add one
							end = ui.item.prevAll().length + 1;
							var id = ui.item.context.children[0].innerHTML;
						}
					}); 
				 	 $('#navcontainer ul  li#imgCatLoad a').attr('disabled','disabled');
				     $('#navcontainer ul  li#imgCatLoad a').css('color', '#CCC');
				     $('#navcontainer ul  li#imgCatLoad a').css('opacity', '0.4');
				     $('#navcontainer ul  li#imgCatLoad a').removeAttr('onClick');
				     
				     $('#navcontainer ul  li#imgCatShowQuery a').removeAttr('disabled');
				     $('#navcontainer ul  li#imgCatShowQuery a').css('color', '#FFF');
				     $('#navcontainer ul  li#imgCatShowQuery a').css('opacity', '');
				     $('#navcontainer ul  li#imgCatShowQuery a').attr('onClick', 'fnCatShowQuery()');
				     
				     $('#navcontainer ul  li#imgCatExecute a').removeAttr('disabled');
				     $('#navcontainer ul  li#imgCatExecute a').css('color', '#FFF');
				     $('#navcontainer ul  li#imgCatExecute a').css('opacity', '');
				     $('#navcontainer ul  li#imgCatExecute a').attr('onClick', 'fnCatExecute()');
				     
				     $('#navcontainer ul  li#imgCatSave a').removeAttr('disabled');
				     $('#navcontainer ul  li#imgCatSave a').css('color', '#FFF');
				     $('#navcontainer ul  li#imgCatSave a').css('opacity', '');
				     $('#navcontainer ul  li#imgCatSave a').attr('onClick', 'fnSaveReport("SaveReport")');

				     $('#navcontainer ul  li#imgCatDiscard a').attr('disabled','disabled');
				     $('#navcontainer ul  li#imgCatDiscard a').css('color', '#CCC');
				     $('#navcontainer ul  li#imgCatDiscard a').css('opacity', '0.4');
				     $('#navcontainer ul  li#imgCatDiscard a').attr('onClick', 'fnCatDiscard()');
				     
				   /*   $('#navcontainer ul  li#imgCatCopy a').attr('disabled','disabled');
				     $('#navcontainer ul  li#imgCatCopy a').css('color', '#CCC');
				     $('#navcontainer ul  li#imgCatCopy a').css('opacity', '0.4');
				     $('#navcontainer ul  li#imgCatCopy a').attr('onClick', 'fnCatCopy()'); */
				     
				     $('#navcontainer ul  li#imgCatClear a').removeAttr('disabled');
				     $('#navcontainer ul  li#imgCatClear a').css('color', '#FFF');
				     $('#navcontainer ul  li#imgCatClear a').css('opacity', '');
				     $('#navcontainer ul  li#imgCatClear a').attr('onClick', 'fnCatClear()');

				     $('#gridtableID1 > tbody > tr').each(function(){
				      	    if(stringHasValue($(this).find('td:eq(1)').attr('data-value'))){
					      	    var aliasVal=$(this).find('td:eq(1)').attr('data-value');
					      	    $('.resize > #gridtableID1 > tbody > tr > td:eq(1) > #alias').val(aliasVal);
				      	    }
				      	    if(stringHasValue($(this).find('td:eq(5)').attr('data-value'))){
					      	    var criteria1Val=$(this).find('td:eq(5)').attr('data-value');
					      	    $('.resize > #gridtableID1 > tbody > tr > td:eq(5) > #criteria1').val(criteria1Val);
				      	    }
				      	  	if(stringHasValue($(this).find('td:eq(6)').attr('data-value'))){
					      	    var criteria2Val=$(this).find('td:eq(6)').attr('data-value');
					      	    $('.resize > #gridtableID1 > tbody > tr > td:eq(6) > #criteria2').val(criteria2Val);
				      	    }
					   });
				      
				       var rowCount=$('#gridtableID1 > tbody > tr').length;
					   if(rowCount>0){
						   $('.dataTables_scrollBody > #gridtableID1 > tbody > tr').each(function(i){
							   if($(this).find('td > input[name="displayFlag"]').prop('checked')=="true"){
						    	   $(this).find('td > input[name="displayFlag"]').prop('checked',"checked");
						    	   $(this).find('td > input[name="displayFlag"]').prop('checked',true);
						       }
							   if($(this).find('td > input[name="groupBy"]').prop('checked')=="true"){
						    	   $(this).find('td > input[name="groupBy"]').prop('checked',"checked");
						    	   $(this).find('td > input[name="groupBy"]').prop('checked',true);
						       }
						   });
					   	 	
					   }  
					   document.getElementById('result').value="";
					   document.getElementById('repName').value="";
					   document.getElementById('repId').value="";
			fnCommon1();
			setTimeout(function () { 
				$("#gridtableID1 > tbody > tr").mouseover(function(){$(this).css('background','none');});
			}, 100);
		  }
		  /* if(document.getElementById('result')){
			  var res= document.getElementById('result').value;
				if(res=="Catalog - Save - Successful !!"){
					isQueryModified = true;
				}else{
					document.getElementById('result').value="";
				}
		  } */
		  if(document.getElementById('existsrepId')){
			  var res= document.getElementById('existsrepId').value;
				if(stringHasValue(res)){
					isQueryModified = true;
				}
		  }
		 }//drop: function(event,ui)
	});

});

function fnTextQuery(e,vfield){
	$('#navcontainer ul li#imgCatExecute a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatExecute a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatExecute a').css('opacity', '');
   $('#navcontainer ul li#imgCatExecute a').attr('onClick', 'fnCatExecute()');
	    
   $('#navcontainer ul li#imgCatSave a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatSave a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatSave a').css('opacity', '');
   $('#navcontainer ul li#imgCatSave a').attr('onClick', 'fnSaveReport("SaveReport")');

   $('#navcontainer ul li#imgCatClear a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatClear a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatClear a').css('opacity', '');
   $('#navcontainer ul li#imgCatClear a').attr('onClick', 'fnCatClear()');
}

function fnCatExecute(){
	validateQuery('ExecuteQuery');
}

function fnExecuteReport(){
	var queryString='';
	var loadcatalogueId=document.getElementById('loadcatalogueId').value;
	var reportId=document.getElementById('reportId').value;
	var queryType=$('#tcatalog'+reportId+'').attr('data-querytype');
	var reportQuery=$('#tcatalog'+reportId+'').attr('data-reportquery');
	var reportDesc=$('#tcatalog'+reportId+'').html();
	var mydata = $("form#frm_winpopup").serialize();
	if(document.getElementById('numberOfRepFields'+reportId+'')){
		var countRepFields=document.getElementById('numberOfRepFields'+reportId+'').value;
	}else{
		var countRepFields="0";
	}
	var reptmpColName =new Array();
	var reptmpreportId =new Array();
	var reptmpCatalogId =new Array();
	var reptmpuserId =new Array();
	var reptmpSortType =new Array();
	var reptmpDisplayFlag =new Array();
	var reptmpGroupBy =new Array();
	var reptmpColDisplayType =new Array();
	var reptmptableId =new Array();
	var reptmpcolId =new Array();
	var reptmpalias =new Array();
	var reptmpvalue1 =new Array();
	var reptmpvalue2 =new Array();
	var reptmpoperator =new Array();
	var reptmpconoperator =new Array();
	var reptmpagfun =new Array();
	var reptmpcolType =new Array();
	var reptmpforType =new Array();
	var reptmpjoinCnd =new Array();
	
	for(var i = 0; i < countRepFields; i++) {
		var Reptmp =new Object();
		reptmpColName[i] = document.getElementById('data-repf-colName'+i+reportId+'').value;
		reptmpreportId[i] = document.getElementById('data-repf-reportId'+i+reportId+'').value;
		reptmpCatalogId[i] = document.getElementById('data-repf-catId'+i+reportId+'').value;
		reptmpuserId[i] = document.getElementById('data-repf-userId'+i+reportId+'').value;
		reptmpSortType[i] = document.getElementById('data-repf-SortType'+i+reportId+'').value;
		reptmpDisplayFlag[i] = document.getElementById('data-repf-DisplayFlag'+i+reportId+'').value;
		reptmpGroupBy[i] = document.getElementById('data-repf-GroupBy'+i+reportId+'').value;
		reptmpColDisplayType[i] = document.getElementById('data-repf-ColDisplayType'+i+reportId+'').value;
		reptmptableId[i] = document.getElementById('data-repf-tableId'+i+reportId+'').value;
		reptmpcolId[i] = document.getElementById('data-repf-colId'+i+reportId+'').value;
		reptmpalias[i] = document.getElementById('data-repf-alias'+i+reportId+'').value;
		reptmpvalue1[i] = document.getElementById('data-repf-value1'+i+reportId+'').value;
		reptmpvalue2[i] = document.getElementById('data-repf-value2'+i+reportId+'').value;
		reptmpoperator[i] = document.getElementById('data-repf-operator'+i+reportId+'').value;
		reptmpconoperator[i] = document.getElementById('data-repf-conoperator'+i+reportId+'').value;
		reptmpagfun[i] = document.getElementById('data-repf-agfun'+i+reportId+'').value;
		reptmpcolType[i] = document.getElementById('data-repf-colType'+i+reportId+'').value;
		reptmpforType[i] = document.getElementById('data-repf-forType'+i+reportId+'').value;
		reptmpjoinCnd[i] = document.getElementById('data-repf-joinCnd'+i+reportId+'').value;
	}
		queryString=queryString+'countRepFields='+countRepFields;
		queryString=queryString+'&queryType='+queryType;
		queryString=queryString+'&queryString='+escape(reportQuery);
		queryString=queryString+'&reportDescription='+reportDesc;
		queryString=queryString+'&catalogueId='+loadcatalogueId;
		queryString=queryString+'&userId='+userId;
		queryString=queryString+'&reportId='+reportId;

		 if( (screen.availHeight || screen.height-30) <= window.innerHeight) {
			var myHeight=screen.availHeight-100;
		 }else{
			 var myHeight=screen.availHeight-200;
		 }
			var headerHeight=$('#adminheader').height();
			var minusHeight=myHeight-headerHeight;
			document.getElementById('dialog').style.display='block';
		    document.getElementById('dialog_overlay').style.display='block';
		    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
		    $('#dialog').css('z-index','9999');
		    $('#dialog_overlay').css('z-index','9999');
		  
		    if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	        url: 'executecatalog.html',
	        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	        async: false,
           cache: false,
	        data:{reportDescription:reportDesc,catalogueId:loadcatalogueId,userId:userId,reportId:reportId,countRepFields:countRepFields,queryType:queryType,queryString:reportQuery,reptmpcolType:reptmpcolType,reptmpforType:reptmpforType,reptmpjoinCnd:reptmpjoinCnd,reptmpColName:reptmpColName,reptmpreportId:reptmpreportId,reptmpCatalogId:reptmpCatalogId,reptmpuserId:reptmpuserId,reptmpSortType:reptmpSortType,reptmpDisplayFlag:reptmpDisplayFlag,reptmpGroupBy:reptmpGroupBy,reptmpColDisplayType:reptmpColDisplayType,reptmptableId:reptmptableId,reptmpcolId:reptmpcolId,reptmpalias:reptmpalias,reptmpvalue1:reptmpvalue1,reptmpvalue2:reptmpvalue2,reptmpoperator:reptmpoperator,reptmpconoperator:reptmpconoperator,reptmpagfun:reptmpagfun},
	        beforeSend: function (){
	        	document.getElementById('dialog').style.display='block';
	 		    document.getElementById('dialog_overlay').style.display='block';
	 		    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	 		    $('#dialog').css('z-index','9999');
	 		    $('#dialog_overlay').css('z-index','9999');
           },
	        success: function (output){

	 		    $('#dialog').css('z-index','9999');
	 		    $('#dialog_overlay').css('z-index','9999');
	 		    
	           if (output != "" && output != "0" && output.trim()!=""){
	           $('#partitle').append('<div class="reptChildPopup " id='+reportId+' style="display:none;">'+output+'</div>');
	            winPrompt = new Ext.Window({
	            		constrain:true,
	                   closeAction: 'hide',
	                   title: '',
	                   contentEl: reportId,
	                   resizable: false,
	                   cls :'reptsd',
	                   bodyStyle:'padding:10px;width:98.5%',
	                   height:minusHeight+"px",
	                   layout: 'fit',
	                   plain: true,
	                   modal: true,
	                   hideMode:"offsets",
	                   listeners:{
	                 	 hide:function(){winPrompt.destroy();}
	      		 		}
	            });
	             winPrompt.show(this);
	            document.getElementById(reportId).style.display='block';
	            var myHeightPOP=window.innerHeight;
	            var minusHeightPOP1=myHeightPOP-100;
	            var viewRept_topPOP1=$("div#"+reportId+" > div.viewRept_top").height();
	            var exportButtonsHboxPOP1=$("div#"+reportId+" > div.exportButtonsHbox").height();
	              if($('.dataTables_scrollBody > #reptTable > tbody > tr').length =="1000"){
			  		  var viewRept_bottomPOP1=minusHeightPOP1-viewRept_topPOP1-exportButtonsHboxPOP1-45+"px";
			      }else{
			  		  var viewRept_bottomPOP1=minusHeightPOP1-viewRept_topPOP1-exportButtonsHboxPOP1-50+"px";
	              }
	  			$("div#"+reportId+" >div.viewRept_bottom").height(viewRept_bottomPOP1);
	            var myHeight=window.innerHeight;
	            var minusHeight=myHeight-60;
	            var minusHeight1=myHeight-100;
	            var REPID=$('.reptsd').attr('id');
	            var REPHT=minusHeight+"px";
	              	$('#'+REPID+'').removeAttr('style');
	                $('.reptsd').css('left','0px');
	                $('.reptsd').css('top','20px');
	                $('.reptsd').css('position','absolute');
	                $('.reptsd').css('z-index','9993');
	                $('.reptsd').css('width','96%');
	                $('.reptsd').css('margin','0 2%');
	                $('.reptsd').css('text-align','center');
	                $('.reptsd').css('height',REPHT);
		          var minusHeight1=myHeight-100;
	              var REPCONHT=minusHeight1+"px";
	              var REPCONID=$('.reptChildPopup').parent().attr('id');
	                   $('#'+REPCONID+'').css('height',REPCONHT);
	                   
			 		    $('#dialog').css('z-index','9999');
			 		    $('#dialog_overlay').css('z-index','9999');
			 		  if(ie <= 9){
			 			 $("div#"+reportId+" >div.viewRept_bottom").css('height', $("div#"+reportId+" >div.viewRept_bottom").height()-10+'px');
						}
	                    var reptTableVarEx = $('#reptTable'+reportId+'').dataTable({
		           		    "scrollX": "100%",
		           		 	"scrollY":""+$("div#"+reportId+">div.viewRept_bottom").height()-22+"px",
			                "scrollCollapse": true,
			                "paging": false,
			                "searching": false,
			                "destroy": true,
			        		"info": false,
			        		"ordering": false
		           		});
		  			  	reptTableVarEx.fnAdjustColumnSizing(false);
		  			  	
			 		    $('#dialog').css('z-index','9999');
			 		    $('#dialog_overlay').css('z-index','9999');
			 		    
	  					var tblWidthBigg  = ""; 
	  					var tblHeightBigg  = ""; 
		  				setTimeout(function () {
					  		var layerWidth=$('.viewRept_bottom').width();
					  		var layerHeight=$('.viewRept_bottom').height();

					  		var iColumnsL = reptTableVarEx.fnSettings().aoColumns.length; 
						 	if(iColumnsL >0){
						 		var TotalTblWidth=0;
						 		for(var k=1;k<=iColumnsL;k++){
									 var MaxTdTextVal = 0;
									 $('#reptTable'+reportId+' tr > :nth-child('+k+')').each(function(){
										 var thisText =  $(this).text();
										 var thisFsize = $(this).css('font-size');
										 var thisFfamily = $(this).css('font-family');
										 var tdTextVal =  $.fn.textWidth(thisText, ""+thisFsize+" "+thisFfamily+"");
										 if (tdTextVal > MaxTdTextVal){
											 MaxTdTextVal = tdTextVal;
											 } 
									 });
									 TotalTblWidth = TotalTblWidth + MaxTdTextVal + 20; // For Extra space td content
								 }
							}
						 	layerWidth = layerWidth-20; // padding top,bottom 20px reduced
						 	if(ie <= 9){
					  			var expr = new RegExp('>[ \t\r\n\v\f]*<', 'g');
					        	var BodyContent = $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').html();
					        		BodyContent = BodyContent.replace(expr, '><');
					        	  	$('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').html(BodyContent);
							}

						 	if(TotalTblWidth < layerWidth){
							   	   $('#reptTable'+reportId+'_wrapper').css('width',TotalTblWidth+ "px");
								   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+reportId+'_wrapper').width()+2+ "px");
								   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width',TotalTblWidth + "px");
								   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('float','left');
								   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',TotalTblWidth + "px");
								   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',TotalTblWidth + "px");
								   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',TotalTblWidth + "px");
								   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width',$('#reptTable'+reportId+'_wrapper').width() + "px");
								   $('#reptTable'+reportId+'_wrapper').parent().css('width',$('#reptTable'+reportId+'_wrapper > .dataTables_scroll').width()+ "px");
							 }else{
								 tblWidthBigg ="Y";
							 }
							 var tblBodyContentHeight = $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').height();
							 var tblHeaderContentHeight = $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
							 var curTblBodyHeight = (layerHeight - 22) - tblHeaderContentHeight;
							 if(curTblBodyHeight < tblBodyContentHeight){
								   tblHeightBigg = "Y";
							 }
		  				},200);
			  			setTimeout(function () { 
				  			reptTableVarEx.fnAdjustColumnSizing();
			  			},300);
			  			setTimeout(function (){
					  		   if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
						  		   if(ie <= 9){
							  			 if($("div#Above1000rows").length>0){
							  				var fixedbodyheight;
										  	var MainDivHeight = $('.viewRept_bottom').height();
										  	var headerHeight = $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
										  	fixedbodyheight = MainDivHeight - headerHeight -25;
									  		   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height',fixedbodyheight+"px");
									  		   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',fixedbodyheight+"px");
								  		 }
						  			   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead ').css('width','auto');
						  			   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > table ').css('width','auto');
						  			   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
						  			   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
							  		}
						  			var FinalWidthSet = $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width();
					  				FinalWidthSet = FinalWidthSet+18;
					  				$('#reptTable'+reportId+'_wrapper').css('width',FinalWidthSet + "px");
									$('#reptTable'+reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+reportId+'_wrapper').width()+2+ "px");
									$('#reptTable'+reportId+'_wrapper').parent().css('width',$('#reptTable'+reportId+'_wrapper > .dataTables_scroll').width() + "px");
						  		}else{
						  			$('#reptTable'+reportId+'_wrapper').parent().css('width',$('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+ "px !important");
							  		}
				  		 reptTableVarEx.fnAdjustColumnSizing(); 
			  			},600);
			  			setTimeout(function (){ 
				  			  reptTableVarEx.fnAdjustColumnSizing(false);
				  			
				  			if(tblWidthBigg != "Y"){
					  			if($('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+2 > $('#reptTable'+reportId+'_wrapper > .dataTables_scroll').width()){
   				  				   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
								   	   $('#reptTable'+reportId+'_wrapper').css('width','auto');
									   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
									   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
									   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width','auto');
									   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
									   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width','auto');
									   $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
							  	 }
						  	   }
					  			if(tblHeightBigg != "Y"){
					  				$('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height','auto');
							  	}
								if(tblHeightBigg == "Y"){
									var isChromium = window.chrome,
					  			    vendorName = window.navigator.vendor;
						  			if(isChromium !== null && isChromium !== undefined && vendorName === "Google Inc.") {
						  			   // is Google chrome 
						  			    var wid=$('.reptChildPopup  > .viewRept_bottom > #reptTableOuter').width()+8+"px";
						  				$('.reptChildPopup  > .viewRept_bottom > #reptTableOuter').css('width',wid);
						  				$('.reptChildPopup  > .viewRept_bottom > #reptTableOuter > #reptTable'+reportId+'_wrapper > .dataTables_scroll').css('width',wid);
						  			} 
							  	   if($("div#Above1000rows").length>0){
								  	   var MainDivHeight = $('.viewRept_bottom').height();
								  	   var headerHeight = $('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
									   var fixedbodyheight = MainDivHeight - headerHeight -25;
							  				$('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height',fixedbodyheight+"px");
							  				$('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',fixedbodyheight+"px");
							  				$('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
							  				$('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
							  				$('#reptTable'+reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner table').css('width','auto');
							       }
						  	   }
								if(tblHeightBigg == "Y" && tblWidthBigg == "Y"){
									reptTableVarEx.fnAdjustColumnSizing(false);
								} 
			  			}, 800);
		     }else{
	       	 	  $.msgBox({
	       	        title:"<message:message code='error' javaScriptEscape='true' />",
	       	           content:"<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />",
	       	           type:"error"
	       	       });
      	 	}

	 		    $('#dialog').css('z-index','9999');
	 		    $('#dialog_overlay').css('z-index','9999');
	 		    
         },complete: function (output){
       	  setTimeout(function (){
       		document.getElementById('dialog').style.display='block';
		 		document.getElementById('dialog_overlay').style.display='block';
	 		    $('#dialog').css('z-index','9999');
	 		    $('#dialog_overlay').css('z-index','9999');
       	  }, 100);
       	    $('.x-window-plain .x-window-body').css('border','none'); 
       		setTimeout(function (){ 
   				document.getElementById('dialog').style.display='none';
   		   	 	document.getElementById('dialog_overlay').style.display='none';
     			}, 1000);
         }
       });
}

function shareReport(){
	fnRevDrag();
	var query = "select VISION_ID, USER_NAME FROM Vision_Users_New WHERE VISION_ID !="+userId+" AND UPDATE_RESTRICTION = 'N' ORDER BY VISION_ID";
	var queryString = '';
	queryString=queryString+'&query='+query;
	queryString=queryString+'&numberOfCols=2';
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
       url: 'usercatalog.html?'+queryString,
       type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
       async: true,
       beforeSend: function (){
       	document.getElementById('dialog').style.display='block';
       	document.getElementById('dialog_overlay').style.display='block';
       	$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
       },
       complete: function (output){
       	document.getElementById('dialog').style.display='none';
		    document.getElementById('dialog_overlay').style.display='none';
       	$('body').append('<div id="commonOverlay"></div>');
       },
       success: function (output){
			document.getElementById('dialog1Pop1').style.display='none';
 			document.getElementById('lightcontentreview').style.display='block';
 			document.getElementById('lightcontentreview').style.display='block';		
              if (output != "" && output != "0"){
			 	 $('#lightcontentreview').html(output);
	            }else{
			 	  $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
	            }
        }
       });
}
	
function deleteReport(){
 $.msgBox({
      title:"<message:message code='deleteReport' javaScriptEscape='true'/>",
      content:"<message:message code='areyousureyouwanttodeletethereport' javaScriptEscape='true'/>",
      type: "confirm",
      buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
      success: function (result) {
          if (result == "<message:message code='yes' javaScriptEscape='true' />") {
          	fnDoDeleteReport();
          }
      }
 });
}

function fnDoDeleteReport(){

	var loadcatalogueId=document.getElementById('loadcatalogueId').value;
	var reportId=document.getElementById('reportId').value;
	
	if(stringHasValue(loadcatalogueId) && stringHasValue(reportId)){
		var queryString='';
		queryString=queryString+'&catalogueId='+loadcatalogueId;
		queryString=queryString+'&userId='+userId;
		queryString=queryString+'&reportId='+reportId;
		queryString=queryString+'&maxRecords=500';
		 if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	        url: 'deletecatalog.html?'+queryString,
	        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	        beforeSend: function (){
		    	document.getElementById('dialog').style.display='block';
		    	document.getElementById('dialog_overlay').style.display='block';
		    	$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	        },complete: function (){
	        	$('.aligncatalogtoolright > table > tbody > tr > td:eq(4) > img').removeAttr('style');
	        	$('.aligncatalogtoolright > table > tbody > tr > td:eq(4) > img').removeAttr('onclick');
	        	
	        	$('.aligncatalogtoolright > table > tbody > tr > td:eq(6) > img').removeAttr('style');
	        	$('.aligncatalogtoolright > table > tbody > tr > td:eq(6) > img').removeAttr('onclick');

	        	$('.aligncatalogtoolright > table > tbody > tr > td:eq(2) > img').removeAttr('style');
	        	$('.aligncatalogtoolright > table > tbody > tr > td:eq(2) > img').removeAttr('onclick');

	        	$('.aligncatalogtoolright > table > tbody > tr > td:eq(1) > img').removeAttr('style');
	        	$('.aligncatalogtoolright > table > tbody > tr > td:eq(1) > img').removeAttr('onclick');
	        	
	        	document.getElementById('dialog').style.display='none';
			    document.getElementById('dialog_overlay').style.display='none';
	        },success: function (output){
 			    document.getElementById('dialog1Pop1').style.display='none';
               if (output != "" && output != "0"){
               	$('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody').html(output);
               	document.getElementById('reportId').value="";
	            }
	        	document.getElementById('dialog').style.display='none';
			    document.getElementById('dialog_overlay').style.display='none';
	       	 }
	        });
	}
}

function dialogReportPop(cat,id){
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(4) > img').css('cursor','pointer');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(4) > img').attr('onclick',"deleteReport()");
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(6) > img').css('cursor','pointer');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(6) > img').attr('onclick',"shareReport()");
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(2) > img').css('cursor','pointer');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(2) > img').attr('onclick',"fnExecuteReport()");
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(1) > img').css('cursor','pointer');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(1) > img').attr('onclick',"fnCatalogRightRefresh()");
	$('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody > tr').removeAttr('style');
	$('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody > tr#'+cat+'').css('background-color','#80CCFE');
	$('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody > tr').css('color','#000000');
	$('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody > tr').css('height','22px');
	document.getElementById('reportId').value=id;
}

function fnRefresh(){
	$('.aligncatalogtoolleft > table > tbody > tr > td:eq(2) > img').removeAttr('style');
	$('.aligncatalogtoolleft > table > tbody > tr > td:eq(2) > img').removeAttr('onclick');
	$('.aligncatalogtoolleft > table > tbody > tr > td:eq(2) > img').css('border','none');
	document.getElementById('loadcatalogueId').value="";
	if($('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody').length > 0){
	   $('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody').remove();
	   $('.aligncatalogright > #aligncatalogrighttab > div > #gridtableID').append('<tbody></tbody>');
	   $('.aligncatalogright > #aligncataloglefttab > div').remove();
	   $('.aligncatalogright > #aligncatalogrighttab').html('<table id="gridtableID" class="display1" style="margin-left: 0px !important;border:0px !important;width:100%;"><tbody></tbody></table>');
	}
	if($('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody').length > 0){
		$('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody > tr').removeAttr('style');
	}
	if($('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody').length > 0){
		$('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody > tr').attr('style','color: #000000;height: 22px !important;');
	 }
}

function fnCatalogRightRefresh(){

	document.getElementById('reportId').value="";
	if($('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody > tr').length > 0){
	    $('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody > tr').removeAttr('style');
		$('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody > tr').css('color','#000000');
		$('.aligncatalogright > #aligncatalogrighttab >  div > #gridtableID > tbody > tr').css('height','22px');
	}
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(4) > img').removeAttr('style');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(4) > img').removeAttr('onclick');
	
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(6) > img').removeAttr('style');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(6) > img').removeAttr('onclick');

	$('.aligncatalogtoolright > table > tbody > tr > td:eq(2) > img').removeAttr('style');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(2) > img').removeAttr('onclick');

	$('.aligncatalogtoolright > table > tbody > tr > td:eq(1) > img').removeAttr('style');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(1) > img').removeAttr('onclick');
	document.getElementById('input-filter').value="";
   var allRows = $('#aligncatalogrighttab > div > #gridtableID').find('tr');
   allRows.show();
}

function fnFilterTextQuery(e,vfield){
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(1) > img').css('cursor','pointer');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(1) > img').attr('onclick',"fnCatalogRightRefresh()");
}


function loadCatalogueReports(cat,id,checkDbc){
	document.getElementById('loadcatalogueId').value="";
	document.getElementById('reportId').value="";
   document.getElementById('input-filter').value="";
	$('.aligncatalogright > #aligncatalogrighttab').html('<table id="gridtableID" class="display1" style="margin-left: 0px !important;border:0px !important;width:100%;"><tbody></tbody></table>');
   
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(4) > img').removeAttr('style');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(4) > img').removeAttr('onclick');
	
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(6) > img').removeAttr('style');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(6) > img').removeAttr('onclick');

	$('.aligncatalogtoolright > table > tbody > tr > td:eq(2) > img').removeAttr('style');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(2) > img').removeAttr('onclick');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(2) > img').removeAttr('ondblclick');

	$('.aligncatalogtoolright > table > tbody > tr > td:eq(1) > img').removeAttr('style');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(1) > img').removeAttr('onclick');
	
	document.getElementById('loadcatalogueId').value=id;
	$('.aligncatalogtoolleft > table > tbody > tr > td:eq(2) > img').css('cursor','pointer');
	$('.aligncatalogtoolleft > table > tbody > tr > td:eq(2) > img').attr('onclick',"dialogPop('','')");
	$('.aligncatalogtoolleft > table > tbody > tr > td:eq(2) > img').attr('ondblclick',"dialogPop('','')");
		
	 if($('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody').length > 0){
		$('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody > tr').removeAttr('style');
	 }

	 if($('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody').length > 0){
		$('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody > tr').attr('style','color: #000000;height: 22px !important;');
	 }
	 
	$('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody > tr#'+cat+'').css('background-color','#80CCFE');

	document.getElementById('catalogueId').value=id;
	document.getElementById('loadcatalogueId').value=id;
	
	var queryString='';
	queryString=queryString+'catalogueId='+id;
	queryString=queryString+'&userId='+userId;
	queryString=queryString+'&maxRecords=500';
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
       url: 'queryResultscatalog.html?'+queryString,
       type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
       beforeSend:function(){
       	document.getElementById('dialog').style.display='block';
           document.getElementById('dialog_overlay').style.display='block';
           $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
       },complete:function(){
           if(!stringHasValue(checkDbc)){
           	document.getElementById('dialog').style.display='none';
   		    document.getElementById('dialog_overlay').style.display='none';
           }
       	if($('.aligncatalogright > #aligncatalogrighttab > div > #gridtableID > tbody').length>0){
		    	 $('#aligncatalogrighttab > div > table#gridtableID').searchtable({ // apply filterTable to all tables on this page
		                inputSelector: '#input-filter' // use the existing input instead of creating a new one
		            });
           }else{
           	 $('#aligncatalogrighttab > table#gridtableID').searchtable({ // apply filterTable to all tables on this page
                    inputSelector: '#input-filter' // use the existing input instead of creating a new one
                });
           }
		    $("#aligncatalogrighttab > div > #gridtableID > tbody > tr:odd").attr( "class", "row1");
			$("#aligncatalogrighttab > div > #gridtableID > tbody > tr:even").attr( "class", "row2");
  
		    setTimeout(function(){
			    DestroyTreeColorFun();
		    },400);
			setTimeout(function(){
			    treeColorFun();
		    },500);
       },
       success: function (output){
           if (output != "" && output != "0"){
               if($('.aligncatalogright > #aligncatalogrighttab > div > #gridtableID > tbody').length>0){
                   $('.aligncatalogright > #aligncatalogrighttab > div > #gridtableID > tbody').html(output);
                 }else{
                   $('.aligncatalogright > #aligncatalogrighttab > #gridtableID > tbody').html(output);
               }
             }
        	 }
       });
	  document.getElementById('editrepId').value="";
	  document.getElementById('queryString').value="";
	  document.getElementById('queryType').value="";
}

function fnCatLoad(){
	$('#existsrepId').val('');
	$('#existsrepName').val('');
	fnPopDrag();
	var catalogueId = document.getElementById('catalogueId').value;
	document.getElementById('loadcatalogueId').value=catalogueId;
   var cat="";
	var catalogueId = document.getElementById('catalogueId').value;
	var queryString='';
	queryString=queryString+'catalogueId='+catalogueId;
	queryString=queryString+'&userId='+userId;
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
       url: 'queryPopupcatalog.html?'+queryString,
       type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
       beforeSend: function (){
   		$('#dialog1').append('<div id="uniqueOverlay"></div>');
       	showProgressBar(); 
       },
       success: function (output){
 			    document.getElementById('dialog1Pop1').style.display='none';
	  			document.getElementById('lightcontent').style.display='block';
	  			document.getElementById('fadecontent').style.display='block';		
               if (output != "" && output != "0"){
				 	 $('#lightcontent').html(output);
				 	 $('#lightcontent > #frm_winpopup1 > .wowwindow-controlbar > .wowwindow-title').text(cat);
	            }else{
			 		 $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true"/></p>');
	            }
      	 },complete: function (){
      		document.getElementById('dialog').style.display='none';
		    document.getElementById('dialog_overlay').style.display='none';
		 
      	 }
       });
}

function fnSaveReport(currentAction){
	//Validate the query before saving.
	if(stringHasValue(document.getElementById('txtCustomeQuery').value) && stringHasValue(document.getElementById('reportName').value)){
		fnDoSaveReport();
	}else if(isQueryModified){
		validateQuery(currentAction);
	}else{
		fnDoBeforeSave();
	}
}

function fnDoBeforeSave(){
	/* var res=document.getElementById('result').value;
	if(res=="Catalog - Save - Successful !!"){
		document.getElementById('re').value=="";
	} */
	
	if(stringHasValue(document.getElementById('existsrepId').value)){
		fnDoSaveReport();
	}else if(stringHasValue(document.getElementById('editrepId').value)){
		fnDoSaveReport();
	}else{
		document.getElementById('dialog').style.display='none';
	    document.getElementById('dialog_overlay').style.display='none';
	    var repId=document.getElementById('repId').value;
	    var result=$('#demoResult > #result').val();
	    var repName=document.getElementById('repName').value;
	    if(stringHasValue(repName)){
            $('#dialog1Pop1 > #tableID > tbody > tr > td').find('input#reportName').val(repName);
        }
	   /*  if( (repId==null || repId=="null" || repId=="") && (result=="Catalog - Save - Successful !!") ){
	    	$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true'/>",
			    content:result
			});
	    }else{
		    document.getElementById('dialog1Pop1').style.display='block';
			$('#dialog1').append('<div id="commonOverlay"></div>');
	    } */
	    document.getElementById('dialog1Pop1').style.display='block';
		$('#dialog1').append('<div id="commonOverlay"></div>');
	}
}

function fnDoSaveReport(){
	var repd=document.getElementById('reportDescription').value;
	var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
	var edrepId=document.getElementById('editrepId').value;

	if(stringHasValue(document.getElementById('existsrepId').value)){
		var reportName=document.getElementById('existsrepId').value;
		var reportDescription=document.getElementById('existsrepName').value;
		var queryType=document.getElementById('queryType').value;
	}else if(document.getElementById('editRepId'+edrepId+'')){
		var reportName=document.getElementById('editRepId'+edrepId+'').value;
		var reportDescription=document.getElementById('editRepDesc'+edrepId+'').value;
		var queryType=document.getElementById('editQueryType'+edrepId+'').value;
		if($('#gridtableID1 > tbody').attr('disabled')=="disabled"){
			 queryType="C";
		}
	}else{
		var reportName = document.getElementById('reportName').value;
		var reportDescription = document.getElementById('reportDescription').value;
		if($('#gridtableID1 > tbody').attr('disabled')=="disabled"){
			var queryType="C";
		}else if(dpHierarchy=="0"){
			var queryType="A";
		}else{
			 if(document.getElementById('queryType')){
	                if(stringHasValue(document.getElementById('queryType').value)){
	                	var queryType=document.getElementById('queryType').value;
	                }else{
	                	var queryType="D";
	                }
            }else{
            	var queryType="D";
            }
		}
		if(dpHierarchy=="0"){
			var queryType="A";
		}
	} 
	    var tmpAlias =new Array();
		var tmpCatalogId =new Array();
		var tmpColDisplayType =new Array();
		var tmpColName =new Array();
		var tmpColType =new Array();
		var tmpJoinCondition =new Array();
		var tmpConditionOperator =new Array();
		var tmpOperator =new Array();
		var tmpValue1 =new Array();
		var tmpValue2 =new Array();
		var tmpDisplayFlag =new Array();
		var tmpFormatType =new Array();
		var tmpGroupBy =new Array();
		var tmpTableId =new Array();
		var tmpSortType =new Array();
		
		for(var i=0;i< dpHierarchy;i++){
			tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
			tmpCatalogId[i]=document.getElementById('catalogueId').value;
			tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
			tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
			tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
			tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
			tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
			tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
			tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()
			tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
			tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
			//tmpGroupBy[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#groupBy').is(':checked');
			tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
			tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
			tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
			tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
			if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
				tmpOperator[i]="";
			}else{
				tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
			}
		}
		var queryString='';
		var catalogueId = document.getElementById('catalogueId').value;
		var queryString1='';
		if(stringHasValue(document.getElementById('txtCustomeQuery').value)){
			queryString1 =  document.getElementById('txtCustomeQuery').value;
		}else{
			queryString1 =  document.getElementById('queryString').value;
		}
		queryString=queryString+'queryType='+queryType;
		queryString=queryString+'&catalogueId='+catalogueId;
		queryString=queryString+'&userId='+userId;
		queryString=queryString+'&txtRecodCount='+dpHierarchy;
		queryString=queryString+'&queryString='+escape(queryString1);
		queryString=queryString+'&reportName='+reportName;
		queryString=queryString+'&reportId='+reportName;
		queryString=queryString+'&reportDescription='+reportDescription;
		 if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		        url: 'catalogSave.html',
		        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		        async: true,
		        data: {reportId:reportName,reportDescription:reportDescription,reportName:reportName,txtRecodCount:dpHierarchy,queryString:queryString1,userId:userId,catalogueId:catalogueId,queryType:queryType,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId},
		        beforeSend: function (){
		    		document.getElementById('dialog').style.display='block';
		    	    document.getElementById('dialog_overlay').style.display='block';
		    	    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
      	 	    },
		        success: function (output){
		        	 var el = document.createElement( 'div' );
		             el.innerHTML = output;
		             var out1 = $(el).find('#result').val();
		             var out2 = $(el).find('#demoResult').html();
		             var errorCode = $(el).find('#errorCode').val();
		             var repId = $(el).find('#repId').val();
		             var repName = $(el).find('#repName').val();
		             document.getElementById('repName').value=repName;
		             document.getElementById('repId').value=repId;
		             
		             document.getElementById('demoResult').innerHTML="";
		             $('#demoResult').append(out2);
		  			 document.getElementById('dialog1Pop1').style.display='none';
		             if(errorCode=="1" && repId!=""){
			             if (out1 != "" && out1 != "0"){
		            		$.msgBox({
		    				    title:"<message:message code='success' javaScriptEscape='true'/>",
		    				    content:out1
		    				});
		    				document.getElementById('reportDescription').value="";
			             }
		            }else{
		    			showAlert("<message:message code='error' javaScriptEscape='true' />", out1, "error", '');
		            }
		        	document.getElementById('dialog').style.display='none';
				    document.getElementById('dialog_overlay').style.display='none';
				    $('#dialog1 > #commonOverlay').remove();
		        }
		      });
}
$( "#dialog1Pop1" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});

function getCatalogReportDataResultHandler(currentAction,errorCode,reportName,errorCodeText){
   if(errorCode != 1){
       if(!(currentAction == "SaveReport" && errorCode == 41)){
           if(!stringHasValue(reportName)){
               document.getElementById('reportName').value=reportName;
           }
           $.msgBox({
               title:"<message:message code='error' javaScriptEscape='true' />",
               content:errorCodeText,
               type:"error"
           });
           
           document.getElementById('dialog').style.display='none';
		    document.getElementById('dialog_overlay').style.display='none';
           return;
       }
   }
   if(currentAction == "ExecuteQuery"){
       if(stringHasValue(reportName)){
           document.getElementById('reportName').value=reportName;
       }
       fnExecuteReportPop();
   }else if(currentAction == "SaveReport"){
       document.getElementById('reportName').value=reportName;
       fnDoBeforeSave();
   }
   isQueryModified = false;
}

function fnCatClear(){
	//$('.resize').html('<table class="display" id="gridtableID1" style="margin-top:0px !important;"><thead><tr><th style="padding:0px !important;" class="ui-state-default" nowrap>Field</th><th style="padding:0px !important;" class="ui-state-default" nowrap>Alias</th><th style="padding:0px !important;" class="ui-state-default" nowrap>Display <br/><input type="checkbox" style="margin-top:3px" id="chkAll" name="chkAll" onClick="fnCheckAll();"/></th><th style="padding:0px !important;" class="ui-state-default" nowrap>Sort Type</th>    	  <th class="ui-state-default" nowrap colspan="3" >Criteria</th><th style="padding:0px !important;" class="ui-state-default" nowrap>Group</th><th style="padding:0px !important;" class="ui-state-default" nowrap>Join</th><th style="padding:0px !important;" class="ui-state-default" nowrap></th></tr><tr><th nowrap></th><th nowrap></th><th nowrap></th><th nowrap> </th><th nowrap></th><th nowrap></th><th nowrap></th><th nowrap></th><th nowrap></th><th nowrap></th></tr></thead><tbody></tbody></table>');
	$('#existsrepId').val('');
	$('#existsrepName').val('');
	$('.resize').html('<table class="display" id="gridtableID1" style="margin-top:0px !important;"><thead><tr><th style="padding:0px !important;" class="ui-state-default" nowrap><message:message code="field"/></th><th style="padding:0px !important;" class="ui-state-default" nowrap><message:message code="alias"/></th><th style="padding-top:3px !important;padding-bottom:3px !important;" class="ui-state-default" nowrap><message:message code="display"/><br/><input type="checkbox" style="margin-top:3px;margin-bottom:5px;" id="chkAll" name="chkAll" onClick="fnCheckAll();"/></th><th style="padding:0px !important;" class="ui-state-default" nowrap><message:message code="sortType"/></th>       <th class="ui-state-default" nowrap colspan="3" ><message:message code="criteria"/></th><th style="padding:0px !important;" class="ui-state-default" nowrap><message:message code="group"/></th><th style="padding:0px !important;" class="ui-state-default" nowrap><message:message code="join"/></th><th style="padding:0px !important;" class="ui-state-default" nowrap></th></tr><tr><td nowrap></td><td nowrap></td><td nowrap></td><td nowrap> </td><td nowrap></td><td nowrap></td><td nowrap></td><td nowrap></td><td nowrap></td><td nowrap></td></tr></thead><tbody></tbody></table>');
	fnDefaultbut();
	document.getElementById('dialog1Pop').style.display='none';
	document.getElementById('txtCustomeQuery').innerHTML='';
	$('#txtCustomeQuery').attr('disabled',true);
	 $("#tree").fancytree({
		    disabled: false
	 });
	 document.getElementById('txtCustomeQuery').value='';
}

function fnCatShowQuery(){
	if(document.getElementById('existsrepId') && document.getElementById('existsrepName')){
		  var repID= document.getElementById('existsrepId').value;
		  var repName= document.getElementById('existsrepName').value;
		  if(stringHasValue(repID) && stringHasValue(repID)){
				return false;
		  }
	  }
	document.getElementById('txtCustomeQuery').value='';
	document.getElementById('dialog').style.display='block';
   document.getElementById('dialog_overlay').style.display='block';
   $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
	if(validateQuery("ShowQuery")){
		document.getElementById('dialog1Pop').style.display='block';
		var msgShowQuery="<message:message code='showQuery' javaScriptEscape='true' />";
		$('#dialog1Pop .wowwindow-controlbar > .wowwindow-title').html(msgShowQuery);
		$('#txtCustomeQuery').attr('disabled',true);
	}
	document.getElementById('dialog').style.display='none';
   document.getElementById('dialog_overlay').style.display='none';
}

function isAggrigateFunction(criteria){
	if((criteria=="SUM") ||
			(criteria=="AVG") ||
			(criteria=="MIN") ||
			(criteria=="MAX") ||
			(criteria=="COUNT")) {
		return true;
	}
	return false;
}
function isNoValueCondition(criteria){
	if((criteria=="is null") ||
			(criteria=="is not null")) {
		return true;
	}
	return false;
}
function isBetweenCondition(criteria){
	if((criteria=="between")) {
		return true;
	}
	return false;
}
function isMultiValueCondition(criteria){
	if((criteria=="not in") ||
			(criteria=="in")) {
		return true;
	}
	return false;
}
function isMoreThanOneTableSelected(){
	var selectTable=new Array();
	$('#gridtableID1 > tbody > tr').each(function(){
		if(selectTable.indexOf($(this).find('td:first').attr("data-tablename"))){
			selectTable.push($(this).find('td:first').attr("data-tablename"));
		}
	});
	if(selectTable.length >1){
		return true;
	}
	return false;
}
function isAggrigateFunctionExists(){
	var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
	if(dpHierarchy == null || dpHierarchy <=0 ){
		$.msgBox({
		    title:"<message:message code='error' javaScriptEscape='true'/>",
		    content:"<message:message code='pleasedraganddropatleastonecolumn' javaScriptEscape='true'/>",
		    type:"error"
		});
		return false;
	}
	var total = 0;
	$('#gridtableID1 > tbody > tr > td').find('select#criteria option:selected').each(function(i){
			var vlCriteria=$(this).val();
			if(vlCriteria=="SUM" || vlCriteria=="AVG" || vlCriteria=="MIN"  || vlCriteria=="MAX" || vlCriteria=="COUNT"){
				 return true;
			}
 });
	for(var i=0;i< dpHierarchy;i++){
		var ch="1";
		if($('#gridtableID1 > tbody > tr:eq('+i+') > td > input#groupBy').is(':checked')==true){
			total +=parseInt(ch);
		}
	}   
	if(total>=1){
		return true;
	}else{
		return false;
	}
}
function appendQuots(value){
	if(stringHasValue(value)){
		value = trim(value);
		if(value.charAt(0) != "'"){
			value = "'"+value;
		}
		if(value.charAt(value.length-1) != "'"){
			value = value+"'";
		}
	}
	return value;
}
function formUpdateRestString(toTableVB, cUser, tblAlName,prevCondSet, whereCond,appLevel){
	var level=0;
	 $('#tree > ul > li').each(function(i){
		  	var basetableid=$(this).attr('data-basetableid');
		  	if(basetableid==appLevel){
		  		level=i;
		  	}
	 });
	 var dataaccountOfficerFlag=$('#tree > ul > li:eq('+level+')').attr('data-accountOfficerFlag');
	 var dataproductAttributeFlag=$('#tree > ul > li:eq('+level+')').attr('data-productAttributeFlag');
	 var datasbuCodeFlag=$('#tree > ul > li:eq('+level+')').attr('data-sbuCodeFlag');
	 var dataoucAttributeFlag=$('#tree > ul > li:eq('+level+')').attr('data-oucAttributeFlag');
	 var dataproductSuperGroupFlag=$('#tree > ul > li:eq('+level+')').attr('data-productSuperGroupFlag');
	 var databusinessGroupFlag=$('#tree > ul > li:eq('+level+')').attr('data-businessGroupFlag');
	 var dataregionProvinceFlag=$('#tree > ul > li:eq('+level+')').attr('data-regionProvinceFlag');
	 var datalegalVehiclesFlag=$('#tree > ul > li:eq('+level+')').attr('data-legalVehiclesFlag');
	 var datacountryFlag=$('#tree > ul > li:eq('+level+')').attr('data-countryFlag');
	 var dataleBookFlag=$('#tree > ul > li:eq('+level+')').attr('data-leBookFlag');
	 
	if(datacountryFlag=="Y" && stringHasValue(country)){
		if(prevCondSet)
			whereCond = whereCond +' AND '
		whereCond = whereCond +" "+ tblAlName+".COUNTRY='"+country+"' ";
		prevCondSet = true
	}
	if(dataleBookFlag=="Y" && stringHasValue(leBook)){
		if(prevCondSet)
			whereCond = whereCond +' AND '
		whereCond = whereCond +" "+ tblAlName+".LE_BOOK='"+leBook+"' ";
		prevCondSet = true
	}
	if(datalegalVehiclesFlag=="Y" && stringHasValue(legalVehicle)){
		if(prevCondSet)
			whereCond = whereCond +' AND '
		whereCond = whereCond +" "+ tblAlName+".LEGAL_VEHICLE='"+legalVehicle+"' ";
		prevCondSet = true
	}
	if(dataregionProvinceFlag=="Y" && stringHasValue(regionProvince)){
		if(prevCondSet)
			whereCond = whereCond +' AND '
		whereCond = whereCond +" "+ tblAlName+".REGION_PROVINCE='"+regionProvince+"' ";
		prevCondSet = true
	}
	if(databusinessGroupFlag=="Y" && stringHasValue(businessGroup)){
		if(prevCondSet)
			whereCond = whereCond +' AND '
		whereCond = whereCond +" "+ tblAlName+".BUSINESS_GROUP='"+businessGroup+"' ";
		prevCondSet = true
	}
	if(dataproductSuperGroupFlag=="Y" && stringHasValue(productSuperGroup)){
		if(prevCondSet)
			whereCond = whereCond +' AND '
		whereCond = whereCond +" "+ tblAlName+".PRODUCT_SUPER_GROUP='"+productSuperGroup+"' ";
		prevCondSet = true
	}
	if(dataoucAttributeFlag=="Y" && stringHasValue(oucAttribute)){
		if(prevCondSet)
			whereCond = whereCond +' AND '
		whereCond = whereCond +" "+ tblAlName+".VISION_OUC='"+oucAttribute+"' ";
		prevCondSet = true
	}
	if(datasbuCodeFlag=="Y" && stringHasValue(sbuCode)){
		if(prevCondSet)
			whereCond = whereCond +' AND '
		whereCond = whereCond +" "+ tblAlName+".VISION_SBU='"+sbuCode+"' ";
		prevCondSet = true
	}
	if(dataproductAttributeFlag=="Y" && stringHasValue(productAttribute)){
		if(prevCondSet)
			whereCond = whereCond +' AND '
		whereCond = whereCond +" "+ tblAlName+".PRODUCT='"+productAttribute+"' ";
		prevCondSet = true
	}
	if(dataaccountOfficerFlag=="Y" && stringHasValue(accountOfficer)){
		if(prevCondSet)
			whereCond = whereCond +' AND '
		whereCond = whereCond +" "+ tblAlName+".ACCOUNT_OFFICER='"+accountOfficer+"' ";
		prevCondSet = true
	}
	return whereCond;
}


function getTableRelation(toTableId, fromTableId, result){
	var arrayLength = tmpCollection.length;
	var frmId = Number(fromTableId) > Number(toTableId) ? toTableId : fromTableId;
	var toId =  Number(fromTableId) < Number(toTableId) ? toTableId : fromTableId;
	//Look for exact match
	var tmpCollection1=new Array();
	tmpCollection.filter(function (el,index) {
		 if(el.fromTableId == frmId && el.toTableId == toId){
			 tmpCollection1.push(tmpCollection[index]);	
		 }
		  return el.fromTableId == frmId &&
	         el.toTableId == toId;   
		});
	
	var size=tmpCollection1.length;
	if(size == 1){
		result.push(tmpCollection1[0]);	
		return result;
	}
	//if length is not 1 indicates that there is no direct relation
	var tmpCollection1=new Array();
	tmpCollection.filter(function (el,index) {
		 if(el.toTableId == toId){
			 tmpCollection1.push(tmpCollection[index]);	
		 }
		  return el.toTableId == toId;   
		});

	var size1=tmpCollection1.length;
	if(size1 > 0){
		result.push(tmpCollection1[0]);		
		getTableRelation(frmId, tmpCollection1[0]['fromTableId'], result);
	}
	return result;
}
function sortByStart(a, b){
	  return a.fromTableId - b.fromTableId;
}
function sortByStart1(a, b){
 return a.toTableId - b.toTableId;
}

function getAllTablesreleations(baseTableId,currentTableId){
	var rcRelationsTmp1 = new Array();
	var prevtableId = null;
	var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
	if(dpHierarchy != null && dpHierarchy >0 ){
		for(var i=0;i< dpHierarchy;i++){
			var fldsVbTtabelId=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
			if(baseTableId != fldsVbTtabelId){
				if(prevtableId == null){
					prevtableId  = fldsVbTtabelId;
					getTableRelation(baseTableId,fldsVbTtabelId, rcRelationsTmp1);
				}else if(fldsVbTtabelId!=prevtableId){
					getTableRelation(baseTableId,fldsVbTtabelId, rcRelationsTmp1);
				}
			}
		}
	}
	keys = {};

	rcRelationsTmp1 = rcRelationsTmp1.filter( function( item, index, inputArray ) {
       return inputArray.indexOf(item) == index;
	 });
	 
	//Sort By FromTableId	
	rcRelationsTmp1=rcRelationsTmp1.sort(sortByStart);
	var rcRelationsTmpFinal= new Array();
	for (var lpCnt = 0; lpCnt < rcRelationsTmp1.length; lpCnt++) {
		 rcRelationsTmpFinal.push(rcRelationsTmp1[lpCnt]['fromTableId']);
	}
	//Get distinct FromTableId
	rcRelationsTmpFinal = rcRelationsTmpFinal.filter( function( item, index, inputArray ) {
       return inputArray.indexOf(item) == index;
	 });

	var rcRelationsMain= new Array();

	for(var i=0;i<rcRelationsTmpFinal.length;i++){
	    var rcRelationsTmpFinalTmp= new Array();
	    rcRelationsTmp1.filter(function (el,index) {
			 if(el.fromTableId == rcRelationsTmpFinal[i]){
				rcRelationsTmpFinalTmp.push(rcRelationsTmp1[index]);
			 }
		});
	   rcRelationsTmpFinalTmp= rcRelationsTmpFinalTmp.sort(sortByStart1);
	    
	    for(var idx=0; idx<rcRelationsTmpFinalTmp.length; idx++){    
	        rcRelationsMain.push(rcRelationsTmpFinalTmp[idx]);
	    }
	}
	return rcRelationsMain;
}

function predicate() {
   var fields = [],
     n_fields = arguments.length,
     field, name, reverse, cmp;

   var default_cmp = function (a, b) {
       if (a === b) return 0;
       return a < b ? -1 : 1;
     },
     getCmpFunc = function (primer, reverse) {
       var dfc = default_cmp,
         // closer in scope
         cmp = default_cmp;
       if (primer) {
         cmp = function (a, b) {
           return dfc(primer(a), primer(b));
         };
       }
       if (reverse) {
         return function (a, b) {
           return -1 * cmp(a, b);
         };
       }
       return cmp;
     };

   // preprocess sorting options
   for (var i = 0; i < n_fields; i++) {
     field = arguments[i];
     if (typeof field === 'string') {
       name = field;
       cmp = default_cmp;
     } else {
       name = field.name;
       cmp = getCmpFunc(field.primer, field.reverse);
     }
     fields.push({
       name: name,
       cmp: cmp
     });
   }

   // final comparison function
   return function (A, B) {
     var a, b, name, result;
     for (var i = 0; i < n_fields; i++) {
       result = 0;
       field = fields[i];
       name = field.name;

       result = field.cmp(A[name], B[name]);
       if (result !== 0) break;
     }
     return result;
   };
 }
function getRCTree(tableId){
	var size=prompttmpCollection.length;
	var prompttmpCollection1=new Array();
	for(var i=0;i< size;i++){
		if(prompttmpCollection[i]['tableId']==tableId){
			prompttmpCollection1.push(prompttmpCollection[i]);
			return prompttmpCollection1;
		}
	}
	return null;
}

var sourceAC=new Array();
function getColumnCount(source, name){
	var result="0";
	sourceAC.push(name);
	 var counts = {};
	 for(var i = 0; i< sourceAC.length; i++) {
	     var num = sourceAC[i];
	     counts[num] = counts[num] ? counts[num]+1 : 1;
	 }
	 if ($.inArray(name , sourceAC) > -1) {
		return result=counts[name];
    }else{
   	 return result=0;
    }
	return result;
}

function validateQuery(currentAction){
	if(stringHasValue(document.getElementById('txtCustomeQuery').value)){
		if(!stringHasValue(document.getElementById('txtCustomeQuery').value)){
				document.getElementById('txtCustomeQuery').focus();
				$.msgBox({
				    title:"<message:message code='error' javaScriptEscape='true'/>",
				    content:"Please enter the Query",
				    type:"error"
				});
				return false;
		}
		if(trim(document.getElementById('txtCustomeQuery').value).toLocaleLowerCase().indexOf('select') <0){
			document.getElementById('txtCustomeQuery').focus();
			$.msgBox({
			    title:"<message:message code='error' javaScriptEscape='true'/>",
			    content:"Only Select statements are allowed",
			    type:"error"
			});
			return false;
		}
		if(currentAction=="EditQuery"){
			return true;
			}
		document.getElementById('dialog').style.display='block';
	    document.getElementById('dialog_overlay').style.display='block';
	    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
		var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
		var erroCodeTmp="";
		var repNameTmp="";
		var repDescTmp="";
		var erroCodeTextTmp="";
	
		var tmpAlias =new Array();
		var tmpCatalogId =new Array();
		var tmpColDisplayType =new Array();
		var tmpColName =new Array();
		var tmpColType =new Array();
		var tmpJoinCondition =new Array();
		var tmpConditionOperator =new Array();
		var tmpOperator =new Array();
		var tmpValue1 =new Array();
		var tmpValue2 =new Array();
		var tmpDisplayFlag =new Array();
		var tmpFormatType =new Array();
		var tmpGroupBy =new Array();
		var tmpTableId =new Array();
		var tmpSortType =new Array();
		for(var i=0;i< dpHierarchy;i++){
			tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
			tmpCatalogId[i]=document.getElementById('catalogueId').value;
			tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
			tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
			tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
			tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
			tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
			tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
			tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()
			tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
			tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
			tmpGroupBy[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#groupBy').is(':checked');
			tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
			tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
			if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
				tmpOperator[i]="";
			}else{
				tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
			}
		}
		var errorCode;
		var queryString='';
		var queryString1='';
		if(stringHasValue(document.getElementById('txtCustomeQuery').value)){
			queryString1 =  document.getElementById('txtCustomeQuery').value;
		}else{
			queryString1 =  document.getElementById('queryString').value;
		}
		if(stringHasValue(document.getElementById('editrepId').value)){
			var editrepId=document.getElementById('editrepId').value;
			var queryType=document.getElementById('editQueryType'+editrepId+'').value;
			var reportName=document.getElementById('editRepId'+editrepId+'').value;
			
		}else{
			var reportName=document.getElementById('reportName').value;
				if($('#gridtableID1 > tbody').attr('disabled')=="disabled"){
					var queryType="C";
				}else if(dpHierarchy=="0"){
					var queryType="A";
				}else{
					var queryType="D";
				}
				if(dpHierarchy=="0"){
					var queryType="A";
				}
		}
		var catalogueId = document.getElementById('catalogueId').value;
		queryString=queryString+'queryType='+queryType;
		queryString=queryString+'&catalogueId='+catalogueId;
		queryString=queryString+'&userId='+userId;
		queryString=queryString+'&txtRecodCount='+dpHierarchy;
		queryString=queryString+'&queryString='+escape(queryString1);
		queryString=queryString+'&reportName='+reportName;

		ajx_req1 = if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	        url: 'catalogSaveReport.html',
	        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	     	async: false,
	        beforeSend: function (){
	        	document.getElementById('dialog').style.display='block';
	    	    document.getElementById('dialog_overlay').style.display='block';
	    	    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
  	 	    },complete: function (){
  	 			if(stringHasValue(errorCode) && errorCode=="41"){
	            	document.getElementById('dialog').style.display='none';
			    	document.getElementById('dialog_overlay').style.display='none';
  	 			} 
  	 	 	},
	         data: {txtRecodCount:dpHierarchy,queryString:queryString1,reportName:reportName,queryType:queryType,catalogueId:catalogueId,userId:userId,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId},
	         success: function (output){
	        	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#result').val();
	             var out2 = $(el).find('#demoResult').html();
	             errorCode = $(el).find('#errorCode').val();
	             var repId = $(el).find('#repId').val();
	             var repName = $(el).find('#repName').val();
	             document.getElementById('repName').value=repName;
	             document.getElementById('repId').value=repId;
	             erroCodeTmp=erroCodeTmp+errorCode;
	             repNameTmp=repNameTmp+repName;
	             erroCodeTextTmp=erroCodeTextTmp+out1;
	        }
	      });
		getCatalogReportDataResultHandler(currentAction,erroCodeTmp,repNameTmp,erroCodeTextTmp);
		
	}else{
			//Rules for validating Derived reports.
			//1) if any aggrigate function selected then all other non derived columns should be in group by
			//2) AND / OR Condition Prompt
			//3) if in criteria condition selected the prompt for values
			//4) If Agg function then prompt for alias name
			var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
			sourceAC.splice(0);
			if(dpHierarchy == null || dpHierarchy <=0 ){
				$.msgBox({
				    title:"<message:message code='error' javaScriptEscape='true'/>",
				    content:"Please drag and drop atleast one column",
				    type:"error"
				});
				return false;
			}
			var length =$('#gridtableID1 > tbody > tr > td#ch input[type="checkbox"]:checked').length;
			if(length <=0){
				$.msgBox({
				    title:"<message:message code='error' javaScriptEscape='true'/>",
				    content:"Please select atleast one Display Column",
				    type:"error"
				});	
				return false;	
			}
			
			var baseTable = $('#tree > ul > li#Y').length;
			if(baseTable <=0){
				$.msgBox({
				    title:"<message:message code='error' javaScriptEscape='true'/>",
				    content:"Invalid Catalog Configuration. Missing base table.\n Please contact System admin",
				    type:"error"
				});	
				return false;	
			}
		var tablesListT=new Array();	
		var stack = [];
		var displayColumCount = 0;
		var query = 'SELECT ';
		var fromCond = ' FROM ';
		var orderBy = '';
		var orderByCount = 1;
		var groupByCount = 0;
		var groupBy = '';
		var whereCond = '';
		var isFilterSet = false;
		var isAggFunctionExists = isAggrigateFunctionExists();
		var condCount = 0;
		var manyTablesSelected = isMoreThanOneTableSelected();
		var displayColsList=new Array();
		var distinct=' ';
		var defaultGroup="unchecked";
		var defaultCriteria="unchecked";
		var defaultgroupBy = '';

		  
		for(var i=0;i< dpHierarchy;i++){
			var colType=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
			var colalias=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
			var dataalias=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-alias');
			var currentTablealias=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablealias');
			var currentTablename=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablename');
			var colName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
			var formattype=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
			var joincondition=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
			var colDisplayType=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colDisplayType');

			if(colType =='D' && !stringHasValue(colalias)){
				$.msgBox({
				    title:"<message:message code='error' javaScriptEscape='true'/>",
				    content:"Please enter Alias value",
				    type:"error",
				    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#alias').focus(); }
				});	
				return false;
			}
			var criteria=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
			if(criteria=="-1"){
				criteria="";
			}
			if( (criteria=="=") ||
					(criteria==">") ||
					(criteria=="<=") ||
					(criteria=="<") ||
					(criteria==">=") ||
					(criteria=="!=") ||
					(criteria=="in") ||
					(criteria=="not in") ||
					(criteria=="like")||
					(criteria=="not like")) {
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val()==""){
				 	$.msgBox({
					    title:"<message:message code='error' javaScriptEscape='true'/>",
					    content:"Please enter value for Criteria",
					    type:"error",
					    afterClose: function() {
						      $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').focus(); 
							}
					});	
					return false;			
				}
			}
			if(criteria=="between"){
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val()==""){
					$.msgBox({
					    title:"<message:message code='error' javaScriptEscape='true'/>",
					    content:"Please enter value for Criteria",
					    type:"error",
					    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').focus(); }
					});	
					return false;	
				}
				if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()==""){
					$.msgBox({
					    title:"<message:message code='error' javaScriptEscape='true'/>",
					    content:"Please enter value for Criteria",
					    type:"error",
					    afterClose: function() { $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').focus(); }
					});	
					return false;	
				}
			}
			if(stringHasValue(criteria) && !isAggrigateFunction(criteria) ){
				condCount++;
			}
			var currentTable=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
			
			if(currentTable == null){
				$.msgBox({
				    title:"<message:message code='error' javaScriptEscape='true'/>",
				    content:"Invalid Catalog Configuration. Missing table.\n Please contact System admin",
				    type:"error"
				});	
				return false;
			}
			var tblName= (stringHasValue(currentTablealias) ? currentTablealias : currentTablename);
			//Columns for Selection
			var displayFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch > input[type=checkbox]').is(':checked');
			if(displayFlag==true){
				displayColumCount++;
				var col = '';
				var alias = (stringHasValue(colalias) ? colalias : colName);
				var alias1 = '';

				var colCount = getColumnCount(displayColsList, alias.toLocaleLowerCase());
				if(colCount >0){
					colCount=colCount-1;
				}
				if(colCount > 0){
					//colCount="1";
					alias1 = alias+"_"+colCount;
				}else{
					alias1 =alias;
				}
				displayColsList.push(alias.toLocaleLowerCase());
					 
				alias = ' AS '+ alias1 +' ';
				if(colType == 'D'){
					col = " ("+joincondition+") ";
				}else if(isAggrigateFunction(criteria)){
					col =  criteria + "("+ tblName+'.'+ colName +") ";
					$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('input#alias').val(colName);
				}else{
					col = tblName+'.'+ colName;
				}
				if(formattype != -1){
					var formatType = lookupDescription(formattype,"format");
					if(stringHasValue(formatType)){
						col = "TRIM(TO_CHAR("+col+",'"+formatType+"'))";
					}
				}
				col = col + alias;
				if($('#distinct').prop('checked')==false){
				    	distinct="";
				}
				if((i != (dpHierarchy)) && i > 0 && 'SELECT ' != query) query = query + ',';
				if(i == 0){
					query = query + distinct + col;
				}else{
					query = query + col;
				}
			}
			//From Cond
			var cur=currentTablealias.toLowerCase();
			if(tablesListT.indexOf(currentTablealias.toLowerCase())=="-1"){
				var currentTableId=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
				var basetabelId=$('#tree > ul > li').attr('data-baseTableId');
				 if((currentTableId!=basetabelId) && manyTablesSelected){
						var rcRelationsTmp=new Array();
						rcRelationsTmp= getAllTablesreleations(basetabelId,currentTableId);
						rcRelationsTmp = rcRelationsTmp.filter( function( item, index, inputArray ) {
					           return inputArray.indexOf(item) == index;
					    });
						if(rcRelationsTmp == null || rcRelationsTmp.length <=0){
							$.msgBox({
							    title:"<message:message code='error' javaScriptEscape='true'/>",
							    content:"Invalid Catalog Configuration. Missing relation from "+ basetabelId+" to "+  currentTableId+" .\n Please contact System admin",
							    type:"error"
							});	
							return false;
						}
						if(i == 0){
							 var baseTableName=$('#tree > ul > li').attr('data-baseTableName');
							 var baseTableAlias=$('#tree > ul > li').attr('data-baseTableAlias');
							fromCond = fromCond + ' ' + baseTableName +' ' + baseTableAlias;
							tablesListT.push(baseTableAlias.toLowerCase());
							if((updateRestriction=='Y')){
							var whereCond1 = formUpdateRestString(baseTable,cUser,tblName,isFilterSet,whereCond,i);
								if(whereCond != whereCond1){
									whereCond = whereCond1;
									isFilterSet = true;
								} 
							}
						}	
				 }else{
					 
					fromCond = fromCond + ' ' + currentTablename +'  ' + tblName;
					tablesListT.push(tblName.toLowerCase());
					if(updateRestriction =="N"){
						var cUser="";
						var whereCond2 = formUpdateRestString(baseTable,cUser,tblName,isFilterSet,whereCond,i);
						if(whereCond != whereCond2){
							whereCond = whereCond2;
							isFilterSet = true;
						} 
					}
				}
					if(rcRelationsTmp != null){
						var arrayLength = tmpCollection.length;
						
						for (var lpCnt = 0; lpCnt < rcRelationsTmp.length; lpCnt++) {
							var toTableVB=new Array();
							 toTableVB = getRCTree(rcRelationsTmp[lpCnt]['toTableId']);
						     if (toTableVB[0] !== undefined) {
							 if(tablesListT.indexOf(toTableVB[0]['alias'].toLowerCase())=="-1"){
								var tblAlName = (stringHasValue(toTableVB[0]['alias']) ? toTableVB[0]['alias'] : toTableVB[0]['tableName']);
								tablesListT.push(toTableVB[0]['alias'].toLowerCase());

								var joinCond = (stringHasValue(rcRelationsTmp[lpCnt]['joinString1']) ? rcRelationsTmp[lpCnt]['joinString1'] : '')
								+ (stringHasValue(rcRelationsTmp[lpCnt]['joinString2']) ? ' AND '+rcRelationsTmp[lpCnt]['joinString2']:'')
								+ (stringHasValue(rcRelationsTmp[lpCnt]['joinString3']) ? ' AND '+rcRelationsTmp[lpCnt]['joinString3']:'')
								+ (stringHasValue(rcRelationsTmp[lpCnt]['joinString4']) ? ' AND '+rcRelationsTmp[lpCnt]['joinString4']:'')
								+ (stringHasValue(rcRelationsTmp[lpCnt]['joinString5']) ? ' AND '+rcRelationsTmp[lpCnt]['joinString5']:'');

								var joinDesc  = lookupDescription(String(rcRelationsTmp[lpCnt]['joinType']),"join");
								fromCond = fromCond + '\n ' + joinDesc + ' ' + toTableVB[0]['tableName'] +'  ' + toTableVB[0]['alias'] + ( stringHasValue(joinCond)? ' ON '+ joinCond : '');

								var filterCondition = (stringHasValue(rcRelationsTmp[lpCnt]['filterCondition1']) ? rcRelationsTmp[lpCnt]['filterCondition1'] : '')
								+ (stringHasValue(rcRelationsTmp[lpCnt]['filterCondition2']) ? ' AND '+rcRelationsTmp[lpCnt]['filterCondition2']:'')
								+ (stringHasValue(rcRelationsTmp[lpCnt]['filterCondition3']) ? ' AND '+rcRelationsTmp[lpCnt]['filterCondition3']:'')
								+ (stringHasValue(rcRelationsTmp[lpCnt]['filterCondition4']) ? ' AND '+rcRelationsTmp[lpCnt]['filterCondition4']:'')
								+ (stringHasValue(rcRelationsTmp[lpCnt]['filterCondition5']) ? ' AND '+rcRelationsTmp[lpCnt]['filterCondition5']:'');

								if(stringHasValue(filterCondition)){
									if(stringHasValue(whereCond)){
										whereCond = whereCond + ' AND ';
									}
									whereCond = whereCond + " "+filterCondition
									isFilterSet = true;
								}
								var myStr2 = whereCond.trim();  
								if(stringHasValue(whereCond) && !stringHasValue(filterCondition) && !myStr2.endsWith("AND")){
									isFilterSet = true;
								}
								if((updateRestriction=='Y')){
									var whereCond3 = formUpdateRestString(toTableVB,cUser,tblAlName,isFilterSet,whereCond,rcRelationsTmp[lpCnt]['toTableId']);
									if(whereCond != whereCond3){
										whereCond = whereCond3;
										isFilterSet = true;
									} 
								  }
								}
							}
							}
					}
				}
			//Where Cond
			var conditionOperator=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
			if(stringHasValue(criteria) && !isAggrigateFunction(criteria)){
				if(isFilterSet){
					whereCond = whereCond +' AND '
					isFilterSet = false;
				}
				var value1=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria1').val();
				var value2=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#criteria2').val();
				
				var value1 = stringHasValue(value1) ? trim(value1):'';
				var value2 = stringHasValue(value2)? trim(value2):'';
				whereCond = whereCond +' '+ tblName+'.'+colName + " " + criteria + " ";
				
				if(isBetweenCondition(criteria)){
					whereCond = whereCond + "  " + appendQuots(value1) + " AND " + appendQuots(value2)+ " ";
				}else if(isMultiValueCondition(criteria)){
					if(value1.charAt(0) != "("){
						whereCond = whereCond + " (";
					}
					if(value1.indexOf("','") <0 && (value1.split(',')).length > 0){
						value1 = value1.split(",").join("','");
					}
					whereCond = whereCond + appendQuots(value1);
					if(value1.charAt(value1.length) != ")"){
						whereCond = whereCond + " )";
					}
				}else if(!isNoValueCondition(criteria)){
					whereCond = whereCond + appendQuots(value1);
				}
				
				if((i != (dpHierarchy)) && stringHasValue(conditionOperator)){
					whereCond = whereCond + " "+ (conditionOperator == "A" ? "AND" : "OR") + " ";
				}
			}
			var colgroupBy=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#groupBy').is(':checked');
			//GROUP BY
			if(((colgroupBy==true) || (isAggFunctionExists && displayFlag==true)) 
						&& colType !='D' && !isAggrigateFunction(criteria)){
				if(groupByCount > 0) groupBy = groupBy +',';
				groupBy = groupBy + ' '+ tblName+'.'+colName;
				groupByCount++;
			} 

			//Order By
			var sortType=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
			if(sortType=="-1"){
				sortType="";
			}
			if(stringHasValue(sortType) && displayFlag==true){
				if(orderByCount > 1) orderBy = orderBy+',';
				if(isAggrigateFunction(criteria)){
					orderBy = orderBy + ' '+ criteria + "("+ tblName+'.'+ colName +") " + ' ' +(sortType == 'A'? "ASC": "DESC");
				}else{
					orderBy = orderBy + ' '+ tblName+'.'+colName + ' ' +(sortType == 'A'? "ASC": "DESC");
				}
				orderByCount++;
			}
		}
		$('#gridtableID1 > tbody > tr').each(function(i){
			 if($(this).find('td:eq(7) > input[type="checkbox"]').prop('checked')==true){
				defaultGroup="checked";
			}
  		});

		$('#gridtableID1 > tbody > tr > td').find('select#criteria option:selected').each(function(i){
			var vlCriteria=$(this).val();
			if(vlCriteria=="SUM" || vlCriteria=="AVG" || vlCriteria=="MIN"  || vlCriteria=="MAX" || vlCriteria=="COUNT"){
				defaultCriteria="checked";
			}
  		});
  		if(defaultGroup=="unchecked" && defaultCriteria=="checked"){
  			$('#gridtableID1 > tbody > tr > td').find('select#criteria option:selected').each(function(i){
  				var vlCriteria=$(this).val();
  				if(vlCriteria=="SUM" || vlCriteria=="AVG" || vlCriteria=="MIN"  || vlCriteria=="MAX" || vlCriteria=="COUNT"){
  				}else{
  					var currentTablealias=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablealias');
  					var currentTablename=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablename');
  					var colName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
  					var colType=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
  					var displayFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch > input[type=checkbox]').is(':checked');
  					
  					var tblName= (stringHasValue(currentTablealias) ? currentTablealias : currentTablename);
	   					groupByCount="1";
	   					if(displayFlag==true){
	   	   					if(groupByCount>0 && colType!='D'){
	   							defaultgroupBy = defaultgroupBy;
	   	   						defaultgroupBy = defaultgroupBy + ' '+ tblName+'.'+colName + ' '+',';
	   	 	   					groupByCount++;
	   	   					}
	   					}
  				}
  	   		});
  		}else if(defaultGroup=="checked" && defaultCriteria=="unchecked"){
  			$('#gridtableID1 > tbody > tr').each(function(i){
  				var vlCriteria=$(this).find('td:eq(4) > select#criteria option:selected').val();
  				var groupBY=$(this).find('td:eq(7) > input#groupBy').is(':checked');
  				if(vlCriteria!="SUM" && vlCriteria!="AVG" && vlCriteria!="MIN"  && vlCriteria!="MAX" && vlCriteria!="COUNT"){
  					var currentTablealias=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablealias');
  					var currentTablename=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablename');
  					var colName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
  					var colType=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
  					var displayFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch > input[type=checkbox]').is(':checked');
  					var tblName= (stringHasValue(currentTablealias) ? currentTablealias : currentTablename);
	   					groupByCount="1";
	   					if(displayFlag==true){
	   	   					if(groupByCount>0 && colType!='D'){
	   							defaultgroupBy = defaultgroupBy;
	   	   						defaultgroupBy = defaultgroupBy + ' '+ tblName+'.'+colName + ' '+',';
	   	 	   					groupByCount++;
	   	   					}
	   					}
  				}
  	   		});
  		}else if(defaultGroup=="checked" && defaultCriteria=="checked"){
  			$('#gridtableID1 > tbody > tr').each(function(i){
  				var vlCriteria=$(this).find('td:eq(4) > select#criteria option:selected').val();
  				var groupBY=$(this).find('td:eq(7) > input#groupBy').is(':checked');
  				if(vlCriteria!="SUM" && vlCriteria!="AVG" && vlCriteria!="MIN"  && vlCriteria!="MAX" && vlCriteria!="COUNT"){
  					var currentTablealias=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablealias');
  					var currentTablename=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tablename');
  					var colName=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
  					var colType=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
  					var displayFlag=$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch > input[type=checkbox]').is(':checked');
  					var tblName= (stringHasValue(currentTablealias) ? currentTablealias : currentTablename);
	   					groupByCount="1";
	   					if(displayFlag==true){
	   	   					if(groupByCount>0 && colType!='D'){
	   							defaultgroupBy = defaultgroupBy;
	   	   						defaultgroupBy = defaultgroupBy + ' '+ tblName+'.'+colName + ' '+',';
	   	 	   					groupByCount++;
	   	   					}
	   					}
  				}
  	   		});
  		}
  		
  		if(defaultgroupBy.length >0 ){
  			defaultgroupBy = defaultgroupBy.substring(0, defaultgroupBy.length - 1);
  		}else if(groupByCount >0  && groupBy.length > 0){
  				if(groupBy.indexOf(",") > -1){
  					defaultgroupBy = groupBy.substring(0, groupBy.length - 1);
	   			}else{
	   				defaultgroupBy = groupBy;
	   			}	
  		}	
  		
		    if(currentAction == "ShowQuery" && currentAction == "EditQuery"){
				document.getElementById('txtCustomeQuery').value = query+fromCond+ (stringHasValue(whereCond) ? ' \nWHERE '+whereCond:'')
					+  (stringHasValue(defaultgroupBy) ? ' \nGROUP BY '+defaultgroupBy:'')
					+ (stringHasValue(orderBy) ? ' \nORDER BY '+orderBy:'');
				
			}else{
				document.getElementById('queryType').value = 'D';
				document.getElementById('queryString').value= query+fromCond+ (stringHasValue(whereCond) ? ' \nWHERE '+whereCond:'')
					+  (stringHasValue(defaultgroupBy) ? ' \nGROUP BY '+defaultgroupBy:'')
					+ (stringHasValue(orderBy) ? ' \nORDER BY '+orderBy:'');
			}
			query = null; ;
			fromCond = null;
			orderBy = null;
			groupBy = null;
			whereCond = null;
			tablesListT = null;

			var erroCodeTmp="";
			var repNameTmp="";
			var repDescTmp="";
			var erroCodeTextTmp="";
			if(currentAction != "ShowQuery" && currentAction != "EditQuery"){

				document.getElementById('dialog').style.display='block';
			    document.getElementById('dialog_overlay').style.display='block';
			    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');

				var tmpAlias =new Array();
				var tmpCatalogId =new Array();
				var tmpColDisplayType =new Array();
				var tmpColName =new Array();
				var tmpColType =new Array();
				var tmpJoinCondition =new Array();
				var tmpConditionOperator =new Array();
				var tmpOperator =new Array();
				var tmpValue1 =new Array();
				var tmpValue2 =new Array();
				var tmpDisplayFlag =new Array();
				var tmpFormatType =new Array();
				var tmpGroupBy =new Array();
				var tmpTableId =new Array();
				var tmpSortType =new Array();
				var queryType="D";
				for(var i=0;i< dpHierarchy;i++){
					tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
					tmpCatalogId[i]=document.getElementById('catalogueId').value;
					tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
					tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
					tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
					tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
					tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
					tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
					tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()
					tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
					tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
					//tmpGroupBy[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#groupBy').is(':checked');
					tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
					tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
					tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
					if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
						tmpOperator[i]="";
					}else{
						tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
					}
				}
				var queryString='';
				var queryString1='';
				if(stringHasValue(document.getElementById('txtCustomeQuery').value)){
					queryString1 =  document.getElementById('txtCustomeQuery').value;
				}else{
					queryString1 =  document.getElementById('queryString').value;
				}
				var reportName=document.getElementById('reportName').value;
				
				var queryType=document.getElementById('queryType').value;
				var catalogueId = document.getElementById('catalogueId').value;
				queryString=queryString+'queryType='+queryType;
				queryString=queryString+'&catalogueId='+catalogueId;
				queryString=queryString+'&userId='+userId;
				queryString=queryString+'&txtRecodCount='+dpHierarchy;
				queryString=queryString+'&queryString='+escape(queryString1);
				queryString=queryString+'&reportName='+reportName;
				queryString=queryString+'&reportDesc='+document.getElementById('reptDescExt').value;
				 if(ajx_req1){
					  	ajx_req1.abort();
				   	}
				    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
			        url: 'catalogSaveReport.html',
			        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			        async: true,
		            beforeSend: function (){
		            	showProgressBar(); 
		            },
			        data: {queryString:queryString1,reportName:reportName,queryType:queryType,catalogueId:catalogueId,userId:userId,txtRecodCount:dpHierarchy,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId},
			         success: function (output){
			        	 var el = document.createElement( 'div' );
			             el.innerHTML = output;
			             var out1 = $(el).find('#result').val();
			             var out2 = $(el).find('#demoResult').html();
			             var errorCode = $(el).find('#errorCode').val();
			             var repId = $(el).find('#repId').val();
			             var repName = $(el).find('#repName').val();
			             document.getElementById('repName').value=repName;
			             document.getElementById('repId').value=repId;
			             erroCodeTmp=erroCodeTmp+errorCode;
			             repNameTmp=repNameTmp+repName;
			             erroCodeTextTmp=erroCodeTextTmp+out1;
			          },error: function (){
						 if(erroCodeTextTmp=="" || erroCodeTextTmp=="undefined" || erroCodeTextTmp===undefined || erroCodeTextTmp==null){
							 $.msgBox({
			 						title:"<message:message code='error' javaScriptEscape='true' />",
			 					    content:"Network Error",
			 					    type:"error"
			 					});
			          	 }
			          },complete: function (){
			        	  if(stringHasValue(erroCodeTextTmp)){
				        	  getCatalogReportDataResultHandler(currentAction,erroCodeTmp,repNameTmp,erroCodeTextTmp);
		        		  }
			        	  document.getElementById('dialog').style.display='none';
						  document.getElementById('dialog_overlay').style.display='none';
						  
			          }
			      });
				
			}
			if(currentAction == "ShowQuery"){
	           	document.getElementById('dialog1Pop').style.display='block';
	        	    document.getElementById('txtCustomeQuery').value =document.getElementById('queryString').value;
	        	    $('#txtCustomeQuery').attr('disabled',true);
				}
			if(currentAction == "EditQuery"){
           	document.getElementById('dialog1Pop').style.display='block';
        	    document.getElementById('txtCustomeQuery').value =document.getElementById('queryString').value;
        	    $('#txtCustomeQuery').attr('disabled',false);
			}
		return true;		
	}
}

function fnExecuteReportPop(){

	var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
	//if(dpHierarchy>0){
		var reptmpalias =new Array();
		var reptmpCatalogId =new Array();
		var reptmpColDisplayType =new Array();
		var reptmpColName =new Array();
		var reptmpcolType =new Array();
		var reptmpjoinCnd =new Array();
		var reptmpconoperator =new Array();
		var reptmpvalue1 =new Array();
		var reptmpvalue2 =new Array();
		var reptmpDisplayFlag =new Array();
		var reptmpforType =new Array();
		var reptmpGroupBy =new Array();
		var reptmptableId =new Array();
		var reptmpSortType =new Array();

		for(var i=0;i< dpHierarchy;i++){
			reptmpalias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
			reptmpCatalogId[i]=document.getElementById('catalogueId').value;
			reptmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
			reptmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
			reptmpcolType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
			reptmpjoinCnd[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
			reptmpconoperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
			reptmpvalue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
			reptmpvalue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()
			reptmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
			reptmpforType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
			reptmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
			reptmptableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
			reptmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
		}
		var queryString='';
		var queryString1 ='';
		var catalogueId = document.getElementById('catalogueId').value;
		var queryType=document.getElementById('queryType').value;

		if(stringHasValue(document.getElementById('txtCustomeQuery').value)){
			queryString1 =  document.getElementById('txtCustomeQuery').value;
		}else{
			queryString1 =  document.getElementById('queryString').value;
		}
		if(stringHasValue(document.getElementById('editrepId').value)){
			var editrepId=document.getElementById('editrepId').value;
			var queryType=document.getElementById('editQueryType'+editrepId+'').value;
			var reportName=document.getElementById('editRepId'+editrepId+'').value;
			
		}else{
			var reportName=document.getElementById('reportName').value;
				if($('#gridtableID1 > tbody').attr('disabled')=="disabled"){
					var queryType="C";
				}else if(dpHierarchy=="0"){
					var queryType="A";
				}else{
					var queryType="D";
				}
				if(dpHierarchy=="0"){
					var queryType="A";
				}
		}
		queryString=queryString+'queryType:'+queryType;
		queryString=queryString+',catalogueId:'+catalogueId;
		queryString=queryString+',userId:'+userId;
		queryString=queryString+',countRepFields:'+dpHierarchy;
	//	queryString=queryString+',queryString:'+escape(queryString1);
		var catuse=catalogueId+userId;
			if( (screen.availHeight || screen.height-30) <= window.innerHeight) {
				var myHeight=screen.availHeight-100;
			}else{
				 var myHeight=screen.availHeight-200;
			}
			var headerHeight=$('#adminheader').height();
			var minusHeight=myHeight-headerHeight;
			document.getElementById('dialog').style.display='block';
		    document.getElementById('dialog_overlay').style.display='block';
		    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
		    $('#dialog').css('z-index','9999');
		    $('#dialog_overlay').css('z-index','9999');
		    
		    if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		        url: 'executecatalog.html',  // Report display Page shh
		        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
               async: false,
               cache: false,
				data:{queryString:queryString1,countRepFields:dpHierarchy,queryType:queryType,catalogueId:catalogueId,userId:userId,reptmpcolType:reptmpcolType,reptmpforType:reptmpforType,reptmpjoinCnd:reptmpjoinCnd,reptmpColName:reptmpColName,reptmpCatalogId:reptmpCatalogId,reptmpSortType:reptmpSortType,reptmpDisplayFlag:reptmpDisplayFlag,reptmpGroupBy:reptmpGroupBy,reptmpColDisplayType:reptmpColDisplayType,reptmptableId:reptmptableId,reptmpalias:reptmpalias,reptmpvalue1:reptmpvalue1,reptmpvalue2:reptmpvalue2,reptmpconoperator:reptmpconoperator},
				beforeSend: function (){
					document.getElementById('dialog').style.display='block';
		 		    document.getElementById('dialog_overlay').style.display='block';
		 		    $('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
		 		    $('#dialog').css('z-index','9999');
		 		    $('#dialog_overlay').css('z-index','9999');
				},
		        success: function (output){
		 		    $('#dialog').css('z-index','9999');
		 		    $('#dialog_overlay').css('z-index','9999');
		           if (output != "" && output != "0" && output.trim()!=""){
		           $('#partitle').append('<div class="reptChildPopup " id='+catuse+' style="display:none;">'+output+'</div>');
		            winPrompt = new Ext.Window({
		            	   constrain:true,
		                   closeAction: 'hide',
		                   title: '',
		                   contentEl: catuse,
		                   resizable: false,
		                   cls :'reptsd',
		                   bodyStyle:'padding:10px;width:98.5%',
		                   height:minusHeight+"px",
		                   layout: 'fit',
		                   plain: true,
		                   modal: true,
		                   hideMode:"offsets",
		                   listeners:{
		                 	 hide:function(){winPrompt.destroy();}
		      		 		}
		            });
		             winPrompt.show(this);
		            document.getElementById(catuse).style.display='block';
		            var myHeightPOP=window.innerHeight;
		            var minusHeightPOP1=myHeightPOP-100;
		            var viewRept_topPOP1=$("div#"+catuse+" > div.viewRept_top").height();
		            var exportButtonsHboxPOP1=$("div#"+catuse+" > div.exportButtonsHbox").height();
		              if($('.dataTables_scrollBody > #reptTable > tbody > tr').length =="1000"){
				  		  var viewRept_bottomPOP1=minusHeightPOP1-viewRept_topPOP1-exportButtonsHboxPOP1-45+"px";
				      }else{
				  		  var viewRept_bottomPOP1=minusHeightPOP1-viewRept_topPOP1-exportButtonsHboxPOP1-50+"px";
		              }
		  			$("div#"+catuse+" >div.viewRept_bottom").height(viewRept_bottomPOP1);

					if(document.getElementById('editrepId')){
						var reportTtitleID=document.getElementById('editrepId').value;
						if(document.getElementById('editRepDesc'+reportTtitleID+'')){
							var reportTtitleDesc=document.getElementById('editRepDesc'+reportTtitleID+'').value;
								$('.reportTitle').text(reportTtitleDesc);							
						}	
					}
		  			
		            var myHeight=window.innerHeight;
		            var minusHeight=myHeight-60;
		            var minusHeight1=myHeight-100;
		            var REPID=$('.reptsd').attr('id');
		            var REPHT=minusHeight+"px";
		              	$('#'+REPID+'').removeAttr('style');
		                $('.reptsd').css('left','0px');
		                $('.reptsd').css('top','20px');
		                $('.reptsd').css('position','absolute');
		                $('.reptsd').css('z-index','9993');
		                $('.reptsd').css('width','96%');
		                $('.reptsd').css('margin','0 2%');
		                $('.reptsd').css('text-align','center');
		                $('.reptsd').css('height',REPHT);
			          var minusHeight1=myHeight-100;
		              var REPCONHT=minusHeight1+"px";
		              var REPCONID=$('.reptChildPopup').parent().attr('id');
		                   $('#'+REPCONID+'').css('height',REPCONHT);
		                   
				 		    $('#dialog').css('z-index','9999');
				 		    $('#dialog_overlay').css('z-index','9999');
				 		  if(ie <= 9){
				 			 $("div#"+catuse+" >div.viewRept_bottom").css('height', $("div#"+catuse+" >div.viewRept_bottom").height()-10+'px');
							}
		                   var reptTableVar = $('#reptTable').dataTable({
			           		    "scrollX": "100%",
			           		 	"scrollY":""+$("div#"+catuse+">div.viewRept_bottom").height()-22+"px",
				                "scrollCollapse": true,
				                "paging": false,
				                "searching": false,
				                "destroy": true,
				        		"info": false,
				        		"ordering": false
			           		});
			  			  	reptTableVar.fnAdjustColumnSizing(false);
			  			  	
				 		    $('#dialog').css('z-index','9999');
				 		    $('#dialog_overlay').css('z-index','9999');
				 		    
		  					var tblWidthBigg  = ""; 
		  					var tblHeightBigg  = ""; 
			  				setTimeout(function () {
						  		var layerWidth=$('.viewRept_bottom').width();
						  		var layerHeight=$('.viewRept_bottom').height();

						  		var iColumnsL = reptTableVar.fnSettings().aoColumns.length; 
							 	if(iColumnsL >0){
							 		var TotalTblWidth=0;
							 		for(var k=1;k<=iColumnsL;k++){
										 var MaxTdTextVal = 0;
										 $('#reptTable tr > :nth-child('+k+')').each(function(){
											 var thisText =  $(this).text();
											 var thisFsize = $(this).css('font-size');
											 var thisFfamily = $(this).css('font-family');
											 var tdTextVal =  $.fn.textWidth(thisText, ""+thisFsize+" "+thisFfamily+"");
											 if (tdTextVal > MaxTdTextVal){
												 MaxTdTextVal = tdTextVal;
												 } 
										 });
										 TotalTblWidth = TotalTblWidth + MaxTdTextVal + 20; // For Extra space td content
									 }
								}
							 	layerWidth = layerWidth-20; // padding top,bottom 20px reduced
							 	if(ie <= 9){
						  			var expr = new RegExp('>[ \t\r\n\v\f]*<', 'g');
						        	var BodyContent = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').html();
						        		BodyContent = BodyContent.replace(expr, '><');
						        	  	$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').html(BodyContent);
								}

							 	if(TotalTblWidth < layerWidth){
								   	   $('#reptTable_wrapper').css('width',TotalTblWidth+ "px");
									   $('#reptTable_wrapper > .dataTables_scroll').css('width',$('#reptTable_wrapper').width()+2+ "px");
									   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width',TotalTblWidth + "px");
									   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('float','left');
									   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',TotalTblWidth + "px");
									   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',TotalTblWidth + "px");
									   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',TotalTblWidth + "px");
									   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width',$('#reptTable_wrapper').width() + "px");
									   $('#reptTable_wrapper').parent().css('width',$('#reptTable_wrapper > .dataTables_scroll').width()+ "px");
								 }else{
									 tblWidthBigg ="Y";
								 }
								 var tblBodyContentHeight = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').height();
								 var tblHeaderContentHeight = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
								 var curTblBodyHeight = (layerHeight - 22) - tblHeaderContentHeight;
								 if(curTblBodyHeight < tblBodyContentHeight){
									   tblHeightBigg = "Y";
								 }
			  				},200);
				  			setTimeout(function () { 
					  			reptTableVar.fnAdjustColumnSizing();
				  			},300);
				  			setTimeout(function (){
						  		   if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
							  		   if(ie <= 9){
								  			 if($("div#Above1000rows").length>0){
								  				var fixedbodyheight;
											  	var MainDivHeight = $('.viewRept_bottom').height();
											  	var headerHeight = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
											  	fixedbodyheight = MainDivHeight - headerHeight -25;
										  		   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height',fixedbodyheight+"px");
										  		   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',fixedbodyheight+"px");
									  		 }
							  			   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead ').css('width','auto');
							  			   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > table ').css('width','auto');
							  			   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
							  			   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
								  		}
							  			var FinalWidthSet = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width();
						  				FinalWidthSet = FinalWidthSet+18;
						  				$('#reptTable_wrapper').css('width',FinalWidthSet + "px");
										$('#reptTable_wrapper > .dataTables_scroll').css('width',$('#reptTable_wrapper').width()+2+ "px");
										$('#reptTable_wrapper').parent().css('width',$('#reptTable_wrapper > .dataTables_scroll').width() + "px");
							  		}else{
							  			$('#reptTable_wrapper').parent().css('width',$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+ "px !important");
								  		}
					  		 reptTableVar.fnAdjustColumnSizing(); 
				  			},600);
				  			setTimeout(function (){ 
					  			  reptTableVar.fnAdjustColumnSizing(false);
					  			
					  			if(tblWidthBigg != "Y"){
						  			if($('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+2 > $('#reptTable_wrapper > .dataTables_scroll').width()){
	    				  				   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
									   	   $('#reptTable_wrapper').css('width','auto');
										   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
										   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
										   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width','auto');
										   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
										   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width','auto');
										   $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
								  	 }
							  	   }
						  			if(tblHeightBigg != "Y"){
						  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height','auto');
								  	}
									if(tblHeightBigg == "Y"){
										var isChromium = window.chrome,
						  			    vendorName = window.navigator.vendor;
							  			if(isChromium !== null && isChromium !== undefined && vendorName === "Google Inc.") {
							  			   // is Google chrome 
							  			    var wid=$('.reptChildPopup  > .viewRept_bottom > #reptTableOuter').width()+8+"px";
							  				$('.reptChildPopup  > .viewRept_bottom > #reptTableOuter').css('width',wid);
							  				$('.reptChildPopup  > .viewRept_bottom > #reptTableOuter > #reptTable_wrapper > .dataTables_scroll').css('width',wid);
							  			} 
								  	   if($("div#Above1000rows").length>0){
									  	   var MainDivHeight = $('.viewRept_bottom').height();
									  	   var headerHeight = $('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
										   var fixedbodyheight = MainDivHeight - headerHeight -25;
								  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('max-height',fixedbodyheight+"px");
								  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',fixedbodyheight+"px");
								  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
								  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
								  				$('#reptTable_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner table').css('width','auto');
								       }
							  	   }
									if(tblHeightBigg == "Y" && tblWidthBigg == "Y"){
							  			reptTableVar.fnAdjustColumnSizing(false);
									} 
				  			}, 800);
			     }else{
		       	 	  $.msgBox({
		       	        title:"<message:message code='error' javaScriptEscape='true' />",
		       	           content:"<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />",
		       	           type:"error"
		       	       });
	       	 	}

		 		    $('#dialog').css('z-index','9999');
		 		    $('#dialog_overlay').css('z-index','9999');
		 		    
	          },complete: function (output){
	        	  setTimeout(function (){
	        		document.getElementById('dialog').style.display='block';
			 		document.getElementById('dialog_overlay').style.display='block';
		 		    $('#dialog').css('z-index','9999');
		 		    $('#dialog_overlay').css('z-index','9999');
	        	  }, 100);
	        	    $('.x-window-plain .x-window-body').css('border','none'); 
	        		setTimeout(function (){ 
	    				document.getElementById('dialog').style.display='none';
	    		   	 	document.getElementById('dialog_overlay').style.display='none';
	      			}, 1000);
	          }
	        });
//	}
}

function fnPopSaveReport(){
	document.getElementById('existsrepId').value=document.getElementById('reportName').value;
	document.getElementById('existsrepName').value=document.getElementById('reportDescription').value;
	
	var repd=document.getElementById('reportDescription').value;
	var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
	var edrepId=document.getElementById('editrepId').value;
	if(stringHasValue(document.getElementById('editrepId').value)){
		if(document.getElementById('editRepId'+edrepId+'')){
			var editrepId=document.getElementById('editrepId').value;
			var editrepDesc=document.getElementById('editRepDesc'+editrepId+'').value;
			var editrepQueryType=document.getElementById('editQueryType'+editrepId+'').value;
	
			if(!stringHasValue(document.getElementById('editRepId'+edrepId+'').value)){
				if(!stringHasValue(document.getElementById('reportDescription').value)){
					$.msgBox({
						title:"<message:message code='reportDescription' javaScriptEscape='true' />",
					    content:"Please enter value for Report Description",
					    type:"error",
					    afterClose: function() { document.getElementById('reportDescription').focus(); }
					});
					return false;
				}
			}
		}
	}
	var queryString='';
   var queryString1 ='';
   var catalogueId = document.getElementById('catalogueId').value;

   if(stringHasValue(document.getElementById('txtCustomeQuery').value)){
       queryString1 =  document.getElementById('txtCustomeQuery').value;
   }else{
       queryString1 =  document.getElementById('queryString').value;
   }
   if(stringHasValue(document.getElementById('editrepId').value)){
       var editrepId=document.getElementById('editrepId').value;
       var queryType=document.getElementById('editQueryType'+editrepId+'').value;
       var reportDescription=document.getElementById('editRepDesc'+editrepId+'').value;
       var reportId=document.getElementById('editRepId'+editrepId+'').value;
       var reportName=document.getElementById('editrepId').value;
   }else{
       var reportName=document.getElementById('reportName').value;
       var reportDescription=document.getElementById('reportDescription').value;
       if(!stringHasValue(document.getElementById('reportDescription').value)){
			$.msgBox({
				title:"<message:message code='reportDescription' javaScriptEscape='true' />",
			    content:"Please enter value for Report Description",
			    type:"error",
			    afterClose: function() { document.getElementById('reportDescription').focus(); }
			});
			return false;
		}
           if($('#gridtableID1 > tbody').attr('disabled')=="disabled"){
               var queryType="C";
           }else if(dpHierarchy=="0"){
               var queryType="A";
           }else{
               if(document.getElementById('queryType')){
	                if(stringHasValue(document.getElementById('queryType').value)){
	                	var queryType=document.getElementById('queryType').value;
	                }else{
	                	var queryType="D";
	                }
               }else{
               	var queryType="D";
               }
           }
           if(dpHierarchy=="0"){
               var queryType="A";
           }
   }
		var tmpAlias =new Array();
		var tmpCatalogId =new Array();
		var tmpColDisplayType =new Array();
		var tmpColName =new Array();
		var tmpColType =new Array();
		var tmpJoinCondition =new Array();
		var tmpConditionOperator =new Array();
		var tmpOperator =new Array();
		var tmpValue1 =new Array();
		var tmpValue2 =new Array();
		var tmpDisplayFlag =new Array();
		var tmpFormatType =new Array();
		var tmpGroupBy =new Array();
		var tmpTableId =new Array();
		var tmpSortType =new Array();

		for(var i=0;i< dpHierarchy;i++){
			tmpAlias[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td > input#alias').val();
			tmpCatalogId[i]=document.getElementById('catalogueId').value;
			tmpColDisplayType[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coldisplaytype');
			tmpColName[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-colname');
			tmpColType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-coltype');
			tmpJoinCondition[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-joincondition');
			tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
			tmpValue1[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria1').val();
			tmpValue2[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('#criteria2').val()
			tmpDisplayFlag[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td#ch input[type="checkbox"]:checked').length;
			tmpFormatType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-formattype');
 			tmpGroupBy[i] =$('#gridtableID1 > tbody > tr:eq('+i+') > td input[name="groupBy"]:checked').length;
			tmpTableId[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').attr('data-tableid');
			tmpSortType[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#sortType option:selected').val();
			tmpConditionOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#criteria option:selected').val();
			if($('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()=="" || $('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val()===undefined){
				tmpOperator[i]="";
			}else{
				tmpOperator[i]=$('#gridtableID1 > tbody > tr:eq('+i+') > td').find('select#join'+i+' option:selected').val();
			}
		}
		var catalogueId = document.getElementById('catalogueId').value;
		queryString=queryString+'queryType='+queryType;
		queryString=queryString+'&catalogueId='+catalogueId;
		queryString=queryString+'&userId='+userId;
		queryString=queryString+'&txtRecodCount='+dpHierarchy;
		queryString=queryString+'&reportName='+reportName;
		queryString=queryString+'&reportDescription='+reportDescription;
		queryString=queryString+'&queryString='+escape(queryString1);

		 if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	 	        url: 'catalogSave.html',
	 	        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	        async: true,
		        data: {queryString:queryString1,userId:userId,txtRecodCount:dpHierarchy,reportName:reportName,reportDescription:reportDescription,queryType:queryType,catalogueId:catalogueId,tmpOperator:tmpOperator,tmpSortType:tmpSortType,tmpAlias:tmpAlias,tmpCatalogId:tmpCatalogId,tmpColDisplayType:tmpColDisplayType,tmpColName:tmpColName,tmpColType:tmpColType,tmpJoinCondition:tmpJoinCondition,tmpConditionOperator:tmpConditionOperator,tmpValue1:tmpValue1,tmpValue2:tmpValue2,tmpDisplayFlag:tmpDisplayFlag,tmpFormatType:tmpFormatType,tmpGroupBy:tmpGroupBy,tmpTableId:tmpTableId},
		        beforeSend: function (){
			    	document.getElementById('dialog').style.display='block';
			    	document.getElementById('dialog_overlay').style.display='block';
			    	$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
		        },
		        complete: function (){
		        	 $('#navcontainer ul  li#imgCatShowQuery a').removeAttr('disabled');
		        	 $('#navcontainer ul  li#imgCatShowQuery a').css('color', '#FFF');
		        	 $('#navcontainer ul  li#imgCatShowQuery a').css('opacity', '');
		        	 $('#navcontainer ul  li#imgCatShowQuery a').attr('onClick', 'fnCatShowQuery()');
		        },
	 	        success: function (output){
	 	        	 var el = document.createElement( 'div' );
	 	             el.innerHTML = output;
	 	             var out1 = $(el).find('#result').val();
	 	             var out2 = $(el).find('#demoResult').html();
	 	             var errorCode = $(el).find('#errorCode').val();
	 	             var repId = $(el).find('#repId').val();
	 	             var repName = $(el).find('#repName').val();
	 	             document.getElementById('repId').value=repId;
	 	             document.getElementById('repName').value=repName;
	 	             
	 	             document.getElementById('demoResult').innerHTML="";
	 	             $('#demoResult').append(out2);
	 	  			 document.getElementById('dialog1Pop1').style.display='none';
	 	  			  
	 	             if(errorCode=="1" && repId!=""){
	 		             if (out1 != "" && out1 != "0"){
	 	            		$.msgBox({
	 	    				    title:"<message:message code='success' javaScriptEscape='true'/>",
	 	    				    content:out1
	 	    				});
	 	    				 document.getElementById('reportDescription').value="";
		 	    			 if(document.getElementById('queryType').value=="A"){
	 	    				 }else{
	 	    					 $('#navcontainer ul  li#imgCatCopy a').removeAttr('disabled');
			    			     $('#navcontainer ul  li#imgCatCopy a').css('color', '#FFF');
			    			     $('#navcontainer ul  li#imgCatCopy a').css('opacity', '');
							     $('#navcontainer ul  li#imgCatCopy a').attr('onClick', 'fnCatCopy()');
	 	    				 }
	 		             }
	 	            }else{
	 	    			     showAlert("<message:message code='error' javaScriptEscape='true' />", out1, "error", '');
	 	            }
	 	        	document.getElementById('dialog').style.display='none';
	 			    document.getElementById('dialog_overlay').style.display='none';
	 			    $('#dialog1 > #commonOverlay').remove();
	 	        }
	 	      });
	 		isQueryModified=true;
}

function fnDefaultbut(){
	 $('#navcontainer ul  li#imgCatLoad a').removeAttr('disabled');
    $('#navcontainer ul  li#imgCatLoad a').css('color', '#FFF');
    $('#navcontainer ul  li#imgCatLoad a').css('opacity', '');
	 $('#navcontainer ul  li#imgCatLoad a').attr('onClick','fnCatLoad()');
    
	 $('#navcontainer ul  li#imgCatShowQuery a').attr('disabled','disabled');
    $('#navcontainer ul  li#imgCatShowQuery a').css('color', '#CCC');
    $('#navcontainer ul  li#imgCatShowQuery a').css('opacity', '0.4');
	 $('#navcontainer ul  li#imgCatShowQuery a').removeAttr('onClick');
    
    $('#navcontainer ul li#imgCatExecute a').attr('disabled','disabled');
    $('#navcontainer ul li#imgCatExecute a').css('color', '#CCC');
    $('#navcontainer ul li#imgCatExecute a').css('opacity', '0.4');
	 $('#navcontainer ul li#imgCatExecute a').removeAttr('onClick');
    
    $('#navcontainer ul li#imgCatSave a').attr('disabled','disabled');
    $('#navcontainer ul li#imgCatSave a').css('color', '#CCC');
    $('#navcontainer ul li#imgCatSave a').css('opacity', '0.4');
	 $('#navcontainer ul li#imgCatSave a').removeAttr('onClick');
    
    $('#navcontainer ul li#imgCatDiscard a').attr('disabled','disabled');
    $('#navcontainer ul li#imgCatDiscard a').css('color', '#CCC');
    $('#navcontainer ul li#imgCatDiscard a').css('opacity', '0.4');
	 $('#navcontainer ul li#imgCatDiscard a').removeAttr('onClick');
    
    $('#navcontainer ul li#imgCatCopy a').attr('disabled','disabled');
    $('#navcontainer ul li#imgCatCopy a').css('color', '#CCC');
    $('#navcontainer ul li#imgCatCopy a').css('opacity', '0.4');
	 $('#navcontainer ul li#imgCatCopy a').removeAttr('onClick');
    
    $('#navcontainer ul li#imgCatClear a').attr('disabled','disabled');
    $('#navcontainer ul li#imgCatClear a').css('color', '#CCC');
    $('#navcontainer ul li#imgCatClear a').css('opacity', '0.4');
	 $('#navcontainer ul li#imgCatClear a').removeAttr('onClick');

	 $('#navcontainer ul  li#imgCatEditQuery a').removeAttr('disabled');
    $('#navcontainer ul  li#imgCatEditQuery a').css('color', '#FFF');
    $('#navcontainer ul  li#imgCatEditQuery a').css('opacity', '');
	 $('#navcontainer ul  li#imgCatEditQuery a').attr('onClick','fnCatEditQuery()');
}

function checkEdit(){
	$('#navcontainer ul li#imgCatShowQuery a').attr('disabled','disabled');
   $('#navcontainer ul li#imgCatShowQuery a').css('color', '#CCC');
   $('#navcontainer ul li#imgCatShowQuery a').css('opacity', '0.4');
	$('#navcontainer ul li#imgCatShowQuery a').removeAttr('onClick');
	    
   $('#navcontainer ul li#imgCatExecute a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatExecute a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatExecute a').css('opacity', '');
   $('#navcontainer ul li#imgCatExecute a').attr('onClick', 'fnCatExecute()');
	    
   $('#navcontainer ul li#imgCatSave a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatSave a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatSave a').css('opacity', '');
   $('#navcontainer ul li#imgCatSave a').attr('onClick', 'fnSaveReport("SaveReport")');

   $('#navcontainer ul li#imgCatEditQuery a').attr('disabled','disabled');
   $('#navcontainer ul li#imgCatEditQuery a').css('color', '#CCC');
   $('#navcontainer ul li#imgCatEditQuery a').css('opacity', '0.4');
	$('#navcontainer ul li#imgCatEditQuery a').removeAttr('onClick');
   
   $('#navcontainer ul li#imgCatDiscard a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatDiscard a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatDiscard a').css('opacity', '');
   $('#navcontainer ul li#imgCatDiscard a').attr('onClick', 'fnCatDiscard()');
   
   $('#navcontainer ul li#imgCatClear a').removeAttr('disabled');
   $('#navcontainer ul li#imgCatClear a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatClear a').css('opacity','');
   $('#navcontainer ul li#imgCatClear a').attr('onClick', 'fnCatClear()');
   $('#txtCustomeQuery').attr('disabled',false);
}

function fnCatEditQuery(){
	var dpHierarchy=$('#gridtableID1 > tbody > tr').length;
	if(dpHierarchy>0){

	}else{
		if(document.getElementById('lightcontent')){
			document.getElementById('lightcontent').innerHTML="";
		}
	}
	 $("#tree").fancytree({
		    disabled: true 
	 	});
	  $("#column1-wrap > #column2 > div > #gridtableID1").attr( "disabled", "disabled").css( "background-color", "#fff" );
	  $("#column1-wrap > #column2 > div > #gridtableID1").find("input,checkbox,select,img").attr("disabled", true);
	  $("#gridtableID1 *").attr("disabled",true);
		
 	if(dpHierarchy >0){
		if(validateQuery('EditQuery') == false){
			return;
		}
		currentAction = "EditQuery";
	    $('#navcontainer ul li#imgCatDiscard a').removeAttr('disabled');
	    $('#navcontainer ul li#imgCatDiscard a').css('color', '#FFF');
	    $('#navcontainer ul li#imgCatDiscard a').css('opacity', '');
	    $('#navcontainer ul li#imgCatDiscard a').attr('onClick', 'fnCatDiscard()');
	}
   document.getElementById('dialog1Pop').style.display='block';
   var msgEditQuery="<message:message code='editQuery' javaScriptEscape='true' />";
   $('#dialog1Pop .wowwindow-controlbar > .wowwindow-title').html(msgEditQuery);
   $('#txtCustomeQuery').attr('disabled',false);

   $('#navcontainer ul li#imgCatEditQuery a').attr('disabled','disabled');
   $('#navcontainer ul li#imgCatEditQuery a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatEditQuery a').css('opacity', '0.4');
   $('#navcontainer ul li#imgCatEditQuery a').removeAttr('onClick');
 
   $('#navcontainer ul li#imgCatLoad a').attr('disabled','disabled');
   $('#navcontainer ul li#imgCatLoad a').css('color', '#FFF');
   $('#navcontainer ul li#imgCatLoad a').css('opacity','0.4');
   $('#navcontainer ul li#imgCatLoad a').removeAttr('onClick');

   $('#navcontainer ul  li#imgCatShowQuery a').attr('disabled','disabled');
   $('#navcontainer ul  li#imgCatShowQuery a').css('color', '#CCC');
   $('#navcontainer ul  li#imgCatShowQuery a').css('opacity', '0.4');
   $('#navcontainer ul  li#imgCatShowQuery a').removeAttr('onClick');
}

$( "#dialog1Pop" ).draggable({
   containment: "body",
   cursor: "move",
   handle:".wowwindow-controlbar"
});
function lightDailogPopClose(){
	document.getElementById('dialog1Pop').style.display='none';
	 $("#tree").fancytree({
		    disabled: false
	 });
	 $("#column1-wrap > #column2 > div > #gridtableID1 > tbody").html('');
	 document.getElementById('gridtableID1').disabled = false;
    $('#txtCustomeQuery').attr('disabled',true);
	 document.getElementById('txtCustomeQuery').innerHTML='';
	 document.getElementById('txtCustomeQuery').value='';

	 var tbodyVal=$('.resize > #gridtableID1_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID1 > tbody > tr').length;
	 if(tbodyVal>0){
		 $('#navcontainer ul li#imgCatEditQuery a').removeAttr('disabled');
		 $('#navcontainer ul li#imgCatEditQuery a').css('color', '#FFF');
		 $('#navcontainer ul li#imgCatEditQuery a').css('opacity', '');
		 $('#navcontainer ul li#imgCatEditQuery a').attr('onClick', 'fnCatEditQuery()');
	 }else{
		 fnDefaultbut(); 
	}
}

function lightDailog1PopClose(){
	document.getElementById('reportName').value=""; 
	document.getElementById('reportDescription').value="";
	document.getElementById('dialog1Pop1').style.display='none';
	$('#dialog1 > #commonOverlay').remove();
}
function lightDailogClose(){
 	$('#existsrepId').val('');
	$('#existsrepName').val('');
	document.getElementById('dialog1').style.display='none';
	document.getElementById('repId').value='';
	document.getElementById('result').value='';
	document.getElementById('repName').value='';
	$('#tree').html('');
	$('#dialog1').removeAttr('style');
	$('#dialog1').attr('class','');
	$('#commonOverlay').remove();
}
function fnCheckAll(){
	if($('#chkAll').is(':checked')==true){
	     $('#gridtableID1 > tbody > tr td#ch input[type="checkbox"]').prop('checked',true);
	}else{
	    $('#gridtableID1 > tbody > tr td#ch input[type="checkbox"]').prop('checked',false);
	}
}
function fnSortType(val,trID){
	var sortType=val.value;
	$('#gridtableID1 > tbody > tr.'+trID+' > td > #sortType').find('option').each(function( i, opt ) {
	    if( opt.value === sortType ) {
	        $(opt).attr('selected', 'selected');
	    }else{
	    	$(opt).removeAttr('selected');
	    }
	});	
	$('#gridtableID1 > tbody > tr.'+trID+' > td > #sortType option[value="'+sortType+'"]').attr('selected','selected');
}
function fnJoin(val,trID){
	var joinType=val.value;
	$('#gridtableID1 > tbody > tr.'+trID+' > td > #join'+trID+'').find('option').each(function( i, opt ) {
	    if( opt.value === joinType ) {
	        $(opt).attr('selected', 'selected');
	    }else{
	    	$(opt).removeAttr('selected');
	    }
	});	
	$('#gridtableID1 > tbody > tr.'+trID+' > td > #join'+trID+' option[value="'+joinType+'"]').attr('selected','selected');
}
function fnDisplayFlag(val,trID){

	if($('#gridtableID1 > tbody > tr.'+trID+' > td > input[name="displayFlag"]').is(":checked")==true) {
		$('#gridtableID1 > tbody > tr.'+trID+' > td > input[name="displayFlag"]').prop('checked','checked');
	}else{
		$('#gridtableID1 > tbody > tr.'+trID+' > td > input[name="displayFlag"]').removeAttr('checked');
	}
}
function fnGroupBy(val,trID){

	if($('#gridtableID1 > tbody > tr.'+trID+' > td > input[name="groupBy"]').is(":checked")==true) {
		$('#gridtableID1 > tbody > tr.'+trID+' > td > input[name="groupBy"]').prop('checked','checked');
	}else{
		$('#gridtableID1 > tbody > tr.'+trID+' > td > input[name="groupBy"]').removeAttr('checked');
	}
}
function fnSelectCriteria(val,trID){
	var criteria=val.value;
	$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').val('');
	$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').val('');
	var cnt=0;
	var cntJoin=0;
	
	$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria').find('option').each(function( i, opt ) {
	    if( opt.value === criteria ) {
	        $(opt).attr('selected', 'selected');
	    }else{
	    	$(opt).removeAttr('selected');
	    }
	});

	 $('#gridtableID1 > tbody > tr > td > select#criteria').each(function(i){
		  	var crit=$(this).val();
		 	if((crit=="=") ||
				(crit==">") ||
				(crit=="<=") ||
				(crit=="<") ||
				(crit==">=") ||
				(crit=="!=") ||
				(crit=="in") ||
				(crit=="not in") ||
				(crit=="like") ||
				(crit=="not like") ||
				(crit=="between") ||
				(crit=="is not null") ||
				(crit=="is null")){
		 			cnt=cnt+1;
		 	}
		});

	 $('#gridtableID1 > tbody > tr > td#join').each(function(i){
			if($(this).find('select').length > 0){
				cntJoin=cntJoin+1;
			}
		});
	
	if( (criteria=="is not null") ||
		(criteria=="is null")) {
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('visibility','hidden');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').attr('data-value','');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('visibility','hidden');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').attr('data-value','');
	}
	if( (criteria=="=") ||
			(criteria==">") ||
			(criteria=="<=") ||
			(criteria=="<") ||
			(criteria==">=") ||
			(criteria=="!=") ||
			(criteria=="in") ||
			(criteria=="not in") ||
			(criteria=="like")||
			(criteria=="not like")) {
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('visibility','visible');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('background-color','#FFF');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('visibility','hidden');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').attr('data-value','');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('width','130px');
	}
	if(criteria=="between"){
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('visibility','visible');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('background-color','#FFF');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('visibility','visible');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('background-color','#FFF');
		$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').attr('width','130px');
	}
	var maxSet=0;
		$('#gridtableID1 > tbody > tr > td > select#criteria').each(function(i){
  		  	var crit=$(this).val();
  		 	if((crit=="=") ||
  				(crit==">") ||
  				(crit=="<=") ||
  				(crit=="<") ||
  				(crit==">=") ||
  				(crit=="!=") ||
  				(crit=="in") ||
  				(crit=="not in") ||
  				(crit=="like") ||
  				(crit=="not like") ||
  				(crit=="between") ||
  				(crit=="is not null") ||
  				(crit=="is null")){
  		 			maxSet=i;
  		 			if(cnt>1){
  	   		 			var checkVal=cnt-1;
  	   		 			if(checkVal!=cntJoin){
  							var dataselect= $(this).attr('data-select');
  							if($('#gridtableID1 > tbody > tr.'+dataselect+' > td#join > select').length == "0"){
  		 						$('#gridtableID1 > tbody > tr.'+dataselect+' > td#join').html('<select style="min-width:50px !important;margin-left:2px;margin-left:2px;" name="join'+dataselect+'" id="join'+dataselect+'" onChange="fnJoin(this,'+dataselect+');"><option value="A" selected="selected">AND</option><option value="O">OR</option></select>');
  								cntJoin=cntJoin+1;
  							}
  	   		 			}else{
  	   		 				$('#gridtableID1 > tbody > tr.'+dataselect+' > td#join').html('');
  	   		 			}
  		 			}
  		 	}
  		});
  		cntJoin=0;
		if(criteria=="-1"){
			if($('#gridtableID1 > tbody > tr.'+trID+' > td#join > select').length > 0){
				$('#gridtableID1 > tbody > tr.'+trID+' > td#join').html('');
			}
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('visibility','hidden');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').attr('data-value','');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('visibility','hidden');
			$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').attr('data-value','');
			$('#gridtableID1 > tbody > tr > td#join').each(function(i){
				if($(this).find('select').length > 0){
					cntJoin=cntJoin+1;
				}
			});
			var clVal="";
			if(cnt==cntJoin){
				$('#gridtableID1 > tbody > tr').each(function(i){
					if($(this).find('td#join > select').length > 0){
						clVal=$(this).attr('class');
						
					}
				});
				if(clVal>=0){
					$('#gridtableID1 > tbody > tr.'+clVal+' > td#join').html('');
				}
			}
				return false;
		}

  		cntJoin=0;
		if(	(criteria=="SUM") ||
				(criteria=="AVG") ||
				(criteria=="MIN") ||
				(criteria=="MAX") ||
				(criteria=="COUNT")) {
				$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').css('visibility','hidden');
				$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria1').attr('data-value','');
				$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').css('visibility','hidden');
				$('#gridtableID1 > tbody > tr.'+trID+' > td > #criteria2').attr('data-value','');
				$('#gridtableID1 > tbody > tr > td#join').each(function(i){
					if($(this).find('select').length > 0){
						cntJoin=cntJoin+1;
					}
				});
				var clVal="";
				if(cnt==cntJoin){
					$('#gridtableID1 > tbody > tr').each(function(i){
						if($(this).find('td#join > select').length > 0){
							clVal=$(this).attr('class');
							
						}
					});
					if(clVal>=0){
						$('#gridtableID1 > tbody > tr.'+clVal+' > td#join').html('');
					}
				}
					return false;
			}
		resizeDatatable();
}

function fnRemove(val,trID){
	$('.'+trID+'').remove();
	var rowCount=$('#gridtableID1 > tbody > tr').length;
	   if(rowCount>0){
			$('#gridtableID1 > tbody > tr').each(function(i){
	   		  	$(this).attr('class',i);
	   		});
	   		$('#gridtableID1 > tbody > tr > td > select#criteria').each(function(i){
	   		  	$(this).attr('onchange','fnSelectCriteria(this,'+i+')');
	   		  	$(this).attr('data-select',''+i+'');
	   		});
	   		$('#gridtableID1 > tbody > tr > td#join').each(function(i){
	   			if(stringHasValue($(this).html())){
	   				$(this).find('select').attr('onchange','fnJoin(this,'+i+')');
	   				$(this).find('select').attr('id','join'+i);
	   				$(this).find('select').attr('name','join'+i);
	   			}
	   		});
	   		$('#gridtableID1 > tbody > tr > td > select#sortType').each(function(i){
	   		  	$(this).attr('onchange','fnSortType(this,'+i+')');
	   		  	$(this).attr('data-select',''+i+'');
	   		});
	   		$('#gridtableID1 > tbody > tr > td > input[name="displayFlag"]').each(function(i){
	            $(this).attr('onClick','fnDisplayFlag(this,'+i+')');
	         });
	   		$('#gridtableID1 > tbody > tr > td > input[name="groupBy"]').each(function(i){
	            $(this).attr('onClick','fnGroupBy(this,'+i+')');
	         });
	   		$('#gridtableID1 > tbody > tr > td > img').each(function(i){
	   		  	$(this).attr('onclick','fnRemove(this,'+i+')');
	   		});
	   		$( "#gridtableID1 > tbody > tr:odd" ).attr( "id", "row2");
	   		$( "#gridtableID1 > tbody > tr:even" ).attr( "id", "row1");
	   }
	   var rowCount=$('#gridtableID1 > tbody > tr').length;
   if(rowCount>0){
       $( "#gridtableID1 > tbody > tr:odd" ).attr( "id", "row2" );
	       $('#gridtableID1 > tbody > tr').each(function(i){
	            $(this).attr('class',i);
	         });
  $('#gridtableID1 > tbody > tr').each(function(){
 		$( "#gridtableID1 > tbody > tr:odd" ).attr( "id", "row2");
	   		$( "#gridtableID1 > tbody > tr:even" ).attr( "id", "row1");
	
            if($(this).attr('id')=="row2"){
             $(this).find('td:eq(1) > #alias').css('background-color','#EEEEEE');
            }
            if($(this).attr('id')=="row1"){
             $(this).find('td:eq(1) > #alias').css('background-color','#ffffff');
            }
         });
   }
	var cnt=0;
	var cntJoin=0;
	var maxSet=0;

	 $('#gridtableID1 > tbody > tr > td > select#criteria').each(function(i){
	  	var crit=$(this).val();
	 	if((crit=="=") ||
			(crit==">") ||
			(crit=="<=") ||
			(crit=="<") ||
			(crit==">=") ||
			(crit=="!=") ||
			(crit=="in") ||
			(crit=="not in") ||
			(crit=="like") ||
			(crit=="not like") ||
			(crit=="between") ||
			(crit=="is not null") ||
			(crit=="is null")){
	 			cnt=cnt+1;
	 	}
	 });
	 $('#gridtableID1 > tbody > tr > td#join').each(function(i){
			if($(this).find('select').length > 0){
				cntJoin=cntJoin+1;
			}
		});
	var clVal="";
	$('#gridtableID1 > tbody > tr > td > select#criteria').each(function(i){
	  	var crit=$(this).val();
	 	if((crit=="=") ||
			(crit==">") ||
			(crit=="<=") ||
			(crit=="<") ||
			(crit==">=") ||
			(crit=="!=") ||
			(crit=="in") ||
			(crit=="not in") ||
			(crit=="like") ||
			(crit=="not like") ||
			(crit=="between") ||
			(crit=="is not null") ||
			(crit=="is null")){
	 			maxSet=i;
	 			if(cnt>1){
  		 			var checkVal=cnt-1;
  		 			var clVal="";
 		 		 }else{
					var dataselect= $(this).attr('data-select');
		 			$('#gridtableID1 > tbody > tr.'+dataselect+' > td#join').html('');
 		 		}
  		 	}
  		});
		if(cnt==cntJoin){
			$('#gridtableID1 > tbody > tr').each(function(i){
				if($(this).find('td#join > select').length > 0){
					clVal=$(this).attr('class');
				}
			});
			if(clVal>=0){
				if(stringHasValue(clVal)){
					$('#gridtableID1 > tbody > tr.'+clVal+' > td#join').html('');
				}
			}
		}
			var tblBodyHeight = $('.dataTables_scroll > .dataTables_scrollBody').height();
			var tblBodyinnerTblHeight =  $('.dataTables_scroll > .dataTables_scrollBody > table').height();
			if(tblBodyHeight > tblBodyinnerTblHeight){
				$('.dataTables_scroll > .dataTables_scrollHead').css('width',$('.dataTables_scroll > .dataTables_scrollBody').width()+"px");
				$('.dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',$('.dataTables_scroll > .dataTables_scrollHead').width()+"px");
				$('.dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',$('.dataTables_scroll > .dataTables_scrollHead').width()+"px");
			} 
}
function fnCatDiscard(){
	 $("#tree").fancytree({
		    disabled: false
	 });
	document.getElementById('dialog1Pop').style.display='none';

	var edrepId=document.getElementById('editrepId').value;

	if(document.getElementById('editRepId'+edrepId+'')){
		var editrepId=document.getElementById('editrepId').value;
		var editrepDesc=document.getElementById('editRepDesc'+editrepId+'').value;
		var editrepQueryType=document.getElementById('editQueryType'+editrepId+'').value;
		document.getElementById('editQueryType'+editrepId+'').value="C";
		
	}else{
		document.getElementById('txtCustomeQuery').value='';
		document.getElementById('txtCustomeQuery').innerHTML='';
	}
	$('#txtCustomeQuery').attr('disabled',true);
   $("#column1-wrap > #column2 > div > #gridtableID1").attr( "disabled", "disabled").css( "background-color", "#fff" );
   $("#column1-wrap > #column2 > div > #gridtableID1").find("input,checkbox,select,img").attr("disabled", false);
   $("#gridtableID1 *").attr("disabled",false);

   
	 $('#navcontainer ul  li#imgCatLoad a').attr('disabled','disabled');
    $('#navcontainer ul  li#imgCatLoad a').css('color', '#CCC');
    $('#navcontainer ul  li#imgCatLoad a').css('opacity', '0.4');
    $('#navcontainer ul  li#imgCatLoad a').removeAttr('onClick');
    
    $('#navcontainer ul  li#imgCatShowQuery a').removeAttr('disabled');
    $('#navcontainer ul  li#imgCatShowQuery a').css('color', '#FFF');
    $('#navcontainer ul  li#imgCatShowQuery a').css('opacity', '');
    $('#navcontainer ul  li#imgCatShowQuery a').attr('onClick', 'fnCatShowQuery()');
    
    $('#navcontainer ul  li#imgCatExecute a').removeAttr('disabled');
    $('#navcontainer ul  li#imgCatExecute a').css('color', '#FFF');
    $('#navcontainer ul  li#imgCatExecute a').css('opacity', '');
    $('#navcontainer ul  li#imgCatExecute a').attr('onClick', 'fnCatExecute()');

    $('#navcontainer ul  li#imgCatEditQuery a').removeAttr('disabled');
    $('#navcontainer ul  li#imgCatEditQuery a').css('color', '#FFF');
    $('#navcontainer ul  li#imgCatEditQuery a').css('opacity', '');
    $('#navcontainer ul  li#imgCatEditQuery a').attr('onClick', 'fnCatEditQuery()');
    
    $('#navcontainer ul  li#imgCatSave a').removeAttr('disabled');
    $('#navcontainer ul  li#imgCatSave a').css('color', '#FFF');
    $('#navcontainer ul  li#imgCatSave a').css('opacity', '');
    $('#navcontainer ul  li#imgCatSave a').attr('onClick', 'fnSaveReport("SaveReport")');

    $('#navcontainer ul  li#imgCatDiscard a').attr('disabled','disabled');
    $('#navcontainer ul  li#imgCatDiscard a').css('color', '#CCC');
    $('#navcontainer ul  li#imgCatDiscard a').css('opacity', '0.4');
    $('#navcontainer ul  li#imgCatDiscard a').removeAttr('onClick');

    $('#navcontainer ul  li#imgCatCopy a').attr('disabled','disabled');
    $('#navcontainer ul  li#imgCatCopy a').css('color', '#CCC');
    $('#navcontainer ul  li#imgCatCopy a').css('opacity', '0.4');
    $('#navcontainer ul  li#imgCatCopy a').removeAttr('onClick');
	 
    $('#navcontainer ul  li#imgCatClear a').removeAttr('disabled');
    $('#navcontainer ul  li#imgCatClear a').css('color', '#FFF');
    $('#navcontainer ul  li#imgCatClear a').css('opacity', '');
    $('#navcontainer ul  li#imgCatClear a').attr('onClick', 'fnCatClear()');
}

function fnCatCopy(){
	$('#existsrepId').val('');
	$('#existsrepName').val('');
	document.getElementById('editrepId').value='';
	document.getElementById('reportName').value='';
	document.getElementById('reportDescription').value='';
	isQueryModified = true;

	$('#navcontainer ul  li#imgCatCopy a').attr('disabled','disabled');
   $('#navcontainer ul  li#imgCatCopy a').css('color', '#CCC');
   $('#navcontainer ul  li#imgCatCopy a').css('opacity', '0.4');
   $('#navcontainer ul  li#imgCatCopy a').removeAttr('onClick');
}

$(function(){
	$("#aligncataloglefttab > #gridtableID > tbody > tr > td").click(function (e) {
	    var $this = $(this);
	    if ($this.hasClass('clicked')){
	        $this.removeClass('clicked'); 
           var cat=$this.attr('data-dbCId');
       	var id=$this.attr('data-dbId');
	        showProgressBar();
        	loadCatalogueReports(id,cat,'dbc');
       	dialogPop(id,cat);     
	    }else{
	         $this.addClass('clicked');
	         setTimeout(function() { 
	             if ($this.hasClass('clicked')){
	                 $this.removeClass('clicked'); 
	                var cat=$this.attr('data-dbCId');
	             	var id=$this.attr('data-dbId');
	             	loadCatalogueReports(id,cat,'');
	             }
	         }, 500);          
	    }
	});
});

var gridtableID1;
function dialogPop(cat,id){
	if(stringHasValue(document.getElementById('txtCustomeQuery').value)){
		document.getElementById('txtCustomeQuery').value="";
	}
	if(document.getElementById('gridtableID1_wrapper')){
	    $('#gridtableID1').dataTable().fnDestroy();
	}else{
		$('.resize > #gridtableID1 > tbody').html('');
	}
	Ext.getCmp('west-panel').collapsed = false;
	Ext.getCmp('west-panel').toggleCollapse();
	
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(4) > img').removeAttr('style');
	$('.aligncatalogtoolright > table > tbody > tr > td:eq(4) > img').removeAttr('onclick');
	if(!stringHasValue(cat) && !stringHasValue(id)){
	 	var loadcatalogueId=document.getElementById('loadcatalogueId').value;
	      $('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody > tr').each(function () {
	          if($(this).css("background-color") == "rgb(128, 204, 254)")
	          {
	        	  cat=$(this).attr('id');
	          }
	     }); 
	}
	if(ajx_req2){
		ajx_req2.abort();
	}
	 var queryString='';
	 if(!stringHasValue(loadcatalogueId)){
		// id=document.getElementById('catalogueId').value;
		 queryString=queryString+'catalogueId='+id;
	 }else{
		 document.getElementById('catalogueId').value=loadcatalogueId;
		 queryString=queryString+'catalogueId='+loadcatalogueId;
	 }
  	 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'catalogReport.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function() {
		         showProgressBar();
	 	  },	  
	 	  complete: function(output) {
	 		 if($('ul.fancytree-container').length > 0) {
	 			 $('ul.fancytree-container').css('min-height',$('#column1-wrap > #column1').height()-2+"px"); 
	 		 }
	 		 $('#dialog1').css('height','auto');
			   $('body').append('<div id="commonOverlay"></div>');
			    setTimeout(function(){
				    DestroyTreeColorFun();
			    },400);
				setTimeout(function(){
				    treeColorFun();
			    },500); 			   
		        hideProgressBar();
	 	  },
	 	  success: function(output) {
	 		 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	              var out = $(el).find('#demo').html();
	              var out1 = $(el).find('#demoTe').html();
	              var out2 = $(el).find('#demoResult').html();
		 	  if(out!=""){
		 		  $('#dialog1').append('<div id="demoTe">'+out1+'</div>');
		 		  $('#dialog1').append('<div id="demoResult">'+out2+'</div>');
		 		  $('#demoTe').insertBefore('#column1-wrap');
		 		  $('#demoResult').insertBefore('#column1-wrap');
	              $('#demo').remove();
	              $(":ui-fancytree").fancytree("destroy");
		 		  $('#tree').html(out);
			 	  $("#tree").fancytree({
			 		 extensions: ["dnd"],
			 		 dnd: {
				 	    draggable: { // modify default jQuery draggable options
				 	      //zIndex: 1000,
				 	      scroll: false,
						  revert: "invalid"
				 	    },
			 	        focusOnClick: true,
			 	        preventVoidMoves: true, // Prevent dropping nodes 'before self', etc.
			 	        preventRecursiveMoves: true,
			 	        dragStart: function(node, data) {  // dragStart
						         document.getElementById('repId').value="";
						         if(document.getElementById('existsrepId')){
									  var res= document.getElementById('existsrepId').value;
										if(stringHasValue(res)){
											isQueryModified = true;
										}
								  }						         document.getElementById('hidDragstart').value="";
					 	           $("#gridtableID1 > tbody > tr").mouseover(function(){
					 	        	     $(this).css("background","url('images/treeHoverimg.png') no-repeat scroll left bottom transparent");
							             indexVal = $(this).attr('class');
							             document.getElementById('hidDragstart').value = indexVal;
							       });
					 	          $("#gridtableID1 > tbody > tr").mousemove(function(){
					 	        	 $(this).css("background","url('images/treeHoverimg.png') no-repeat scroll left bottom transparent");
					 	 	       });	
					 	           $("#gridtableID1 > tbody > tr").mouseout(function(){
					 	        	     $(this).css("background","none");
							       });
					 	          var tempstructure = [];
					 	          var chil = [];
					 	        	if(data.node.hasChildren() == true){
					 	        		tempstructure= data.node.getChildren();
				 	        		  for(i=0, l=tempstructure.length; i<l; i++ ){
					 	        		    node = tempstructure[i];
					 	        		    node= node.title;
					 	        		    chil.push(node);
					 	        		}
					 	        	}
					 	            if(data.node.hasChildren() == false){
								 	   sessionStorage.setItem("nodeparentdrag","");
							 	       sessionStorage.setItem("nodechilddrag",node.title);
							 	       sessionStorage.setItem("colType",node.data.coltype);
									   sessionStorage.setItem("colName",node.data.colname);
									   sessionStorage.setItem("alias",node.data.alias);
									   sessionStorage.setItem("tableid",node.data.tableid);
									   sessionStorage.setItem("tablename",node.data.tablename);
									   sessionStorage.setItem("tablealias",node.data.tablealias);
									   sessionStorage.setItem("formattype",node.data.formattype);
									   sessionStorage.setItem("joincondition",node.data.joincondition);
									   sessionStorage.setItem("colDisplaytype",node.data.coldisplaytype);
					 	            }else{
									   sessionStorage.setItem("nodechilddrag","");
							 	       sessionStorage.setItem("nodeparentdrag",chil);
							 	       sessionStorage.setItem("nodeparenttitle",data.node.title);
							 	    }
					 	           return true;
			 	        },
			 	        dragEnter: function(node, data) {
		    				return true;
			 	        },
			 	       dragDrop: function(node, data) {
			 	        }
			 		 },
				    });

			 	  var cH=$('#column1').height();
				  var dataH=cH-2+"px";
	 	           $('.fancytree-container').css('height',dataH);
	 	        	var partitleheight=$('#partitle').height();
		 	 		var actPartitleheight=partitleheight+40+"px";
		 	 		$('#column2').height(actPartitleheight);
		 	 		$('#column1').height(actPartitleheight);
					$( "#dialog1" ).draggable({
				   	    containment: "body",
				   	    cursor: "move",
				   	    handle:".wowwindow-controlbar"
					});
				  }else{
			 		$('#tree').html('');
			}
	 	  }
	  });	
  	$('#dialog1 > .wowwindow-controlbar > .wowwindow-title').html($('.'+cat+'').html());
	document.getElementById('dialog1').style.display='block';
	var colhieght=$('#column1').height();
	$('#column2').height(colhieght-33);
	 $('#dialog1').css('height','auto');
	$('.resize > #gridtableID1 > tbody').html('');
	$('.resize > #gridtableID1 > thead > tr > th').attr('class','ui-state-default');
  	fnDefaultbut();
	document.getElementById('editrepId').value="";
	document.getElementById('queryString').value="";
	document.getElementById('queryType').value="";
}


$('#reportDescription').keyup(function(){
	var val=document.getElementById('reportDescription').value;
	if(val.length>0){
		$('#buttonSave').removeAttr('disabled');
	    $('#buttonSave').css('color', '#FFF');
	    $('#buttonSave').css('opacity', '');
	}else{
		 $('#buttonSave').attr('disabled','disabled');
	     $('#buttonSave').css('color', '#CCC');
	     $('#buttonSave').css('opacity', '0.4');
	}
});


var ie = (function(){
var undef,
    v = 3,
    div = document.createElement('div'),
    all = div.getElementsByTagName('i');
while (
    div.innerHTML = '<!--[if gt IE ' + (++v) + ']><i></i><![endif]-->',
    all[0]
);
return v > 4 ? v : undef;
}());
</script>
