<%@page import="com.itextpdf.text.log.SysoLogger"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.itextpdf.text.Document"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AdfSchedulesVb"%>
<%@page import="com.vision.vb.AdfSchedulesDetailsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@page import="java.util.Date"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="java.text.DateFormat"%>

<script src="js/jquery-ui.js"></script>
<script type="text/javascript" src="js/AdfReportWriter.js"></script>
<%@include file="StringUtils.jsp"%>
<link href="css/style.css" rel="stylesheet"></link>
<%
	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String logDataStatus    = "";
	String reportDataStatus    = "";
	String strCategory        = "";
  	String actionType         = "QueryResults";
  	String strResult          = "";
  	String strSeverity        = "S";
  	String currentNodeCheck = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<AdfSchedulesVb> adfSchedulesList     = new ArrayList<AdfSchedulesVb>();
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	String strDEFAULTCTRYLEBOOK   = "";
	String defCountry="";
	AdfSchedulesVb adfSchedulesVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> statusAC = null;
	ArrayList recurringFrequencyArrayC = null;
	ArrayList recurringFrequencyAC = new ArrayList();
	ArrayList<AdfSchedulesDetailsVb> majorBuildAC = null;
	ArrayList<AlphaSubTabVb> reInitiateAC = null;
	ArrayList frequencyProcessAC = null;
	ArrayList acquisitionProcessTypeAC = null;
	ArrayList adfScheduleStatusAC = null;
	ArrayList categoryTypeAC =new ArrayList();
	int queryPopupLength = -1;
	String buildRunningStatus = "";
	String autoRefresh="N";
	String formattedDate = "";
	String formattedDateNew = "";
	int autoRefreshSec = 5;
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC  = (ArrayList) list.get(0);
			recurringFrequencyArrayC = (ArrayList) list.get(1);
			for(int x=0; x < recurringFrequencyArrayC.size(); x++){
				if(x == 0){
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(1));
				}else if(x == 1){
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(0));
				}else{
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(x));
				}
			}
			exceptionCode = (ExceptionCode)list.get(2);
			adfSchedulesVb = (AdfSchedulesVb)exceptionCode.getOtherInfo();
			adfSchedulesList = (ArrayList) exceptionCode.getResponse();
			majorBuildAC=(ArrayList)list.get(4);
			reInitiateAC=(ArrayList)list.get(5);
			frequencyProcessAC=(ArrayList)list.get(6);
			acquisitionProcessTypeAC=(ArrayList)list.get(7);
			adfScheduleStatusAC=(ArrayList)list.get(8);
			logDataStatus=(String)list.get(9);
			reportDataStatus=(String)list.get(10);
			categoryTypeAC=(ArrayList)list.get(11);
			String autoRefreshTimer = (String)list.get(12);
			autoRefreshSec = Integer.parseInt(autoRefreshTimer);
		}
		autoRefresh ="N";
	}
	
	if(request.getAttribute("QueryResults") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("QueryResults");
		adfSchedulesVb = (AdfSchedulesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			adfSchedulesList = (ArrayList) exceptionCode.getResponse();			
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		autoRefresh = adfSchedulesVb.getMakerName();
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
		adfSchedulesVb = (AdfSchedulesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		adfSchedulesList = (ArrayList)exceptionCode.getResponse();
	}
	if(adfSchedulesList != null){
		intRecCount = adfSchedulesList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = adfSchedulesVb.getTotalRows();
	int index = (adfSchedulesVb.getCurrentPage()==0 ? 1: adfSchedulesVb.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = ""+ adfSchedulesVb.getTotalRows();
%>
<%!
private String getSubTabDescription(ArrayList<AlphaSubTabVb> statusAC, String value){
	for (AlphaSubTabVb alphaSubTabVb : statusAC){
		if(value.equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) return alphaSubTabVb.getDescription().trim();
	}
	return "In Valid";
}
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var refreshMainPageRate = <%=autoRefreshSec%>;
screenVerificationReqd = '<%=adfSchedulesVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isAdfScheduleProfile = true;
dynamicRowsSize=0;
var adfSchedulesList = <%=adfSchedulesList.size()%>; 
console.log(adfSchedulesList);
if(adfSchedulesList != null){
	dynamicRowsSize = '<%=adfSchedulesList.size()%>';
}
var logDataStatus="<%=logDataStatus%>";
var reportDataStatus="<%=reportDataStatus%>";
var intInitIndex = <%if(intRecCount<=0){%>0<%}else{%><%=intRecCount > intDisplaySize ? intDisplaySize : intRecCount-1 %><%}%>;
window.history.forward(-1);

function createControls(intVal, profileAdd,Cnt){
	for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControls(intIndex,profileAdd,'N');
        }else{
			var cls="row2";
			if(intIndex%2 ==0){
				cls="row1";
			}
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
    if(Cnt=="0"){
		document.getElementById('imgCustomerId0').style.display='none';
		document.getElementById('imgErrorLog0').style.display='none';
		document.getElementById('imgReportLog0').style.display='none';
    }
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
function addControls(intIndex, buildStatus, eodFlag){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableID");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    var td9 = document.createElement('td');
    var td10 = document.createElement('td');
    var td11 = document.createElement('td');
    var td12 = document.createElement('td');
    var td13 = document.createElement('td');
    var td14 = document.createElement('td');
    var td15 = document.createElement('td');
    
    if(intIndex % 2==0){
    	if(eodFlag=='N' || eodFlag=='n')
    		e1.className  = 'row1';
    	else 
    		e1.className  = 'row1Red';
    }else{
    	if(eodFlag=='N' || eodFlag=='n')
    		e1.className  = 'row2';
    	else
    		e1.className  = 'row1Red';
    }
    td1.align='center';
    td2.align='center';
    td3.align='center';
    td4.align='right';
    td5.align='left';
    td6.align='left';
    td7.align='left';
    td8.align='left';
    td9.align='left';
    td10.align='left';
    td11.align='left';
    td12.align='left';
    td13.align='center';
    td14.align='center';
    td15.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";
    td2.innerHTML= "<label  type=text style='padding-left:4px' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtAdfNo" + intIndex + "' id='txtAdfNo" + intIndex + "'></label>";
    td3.innerHTML= "<label  type=text style='padding-left:4px' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtNode" + intIndex + "' id='txtNode" + intIndex + "'></label>";
    td4.innerHTML= "<label  type=text style='text-align:center;width: 50px;padding-right:10px;' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtSubmitterId" + intIndex + "' id='txtSubmitterId" + intIndex + "'></label>";


	td5.innerHTML= "<label  type=text style='text-align:left;width: 50px;padding-right:10px;' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtCountry" + intIndex + "' id='txtCountry" + intIndex + "'></label>";
    
    strInnerHtml = "<label  type=text style='padding-left:4px;display:none;' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtLeBook" + intIndex + "' id='txtLeBook" + intIndex + "'></label>";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtLeBookwthCountry" + intIndex + "' id = 'txtLeBookwthCountry" + intIndex + "'> ";
    td6.innerHTML= strInnerHtml + "<label  type=text style='padding-left:4px;' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtDisplayLeBook" + intIndex + "' id='txtDisplayLeBook" + intIndex + "'></label>";
    
    
    td7.innerHTML= "<label  type=text style='padding-left:4px' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtMajorBuild" + intIndex + "' id='txtMajorBuild" + intIndex + "'></label>";
   
    strInnerHtml = " <input  type = hidden name = 'htxtADFType" + intIndex + "' id = 'htxtADFType" + intIndex + "'> ";
    td8.innerHTML= strInnerHtml + "<label  type=text style='padding-left:4px' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtADFType" + intIndex + "' id='txtADFType" + intIndex + "'></label>";
    td9.innerHTML= "<label  type=text style='padding-left:4px' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtScheduleDate" + intIndex + "' id='txtScheduleDate" + intIndex + "'></label>";
    
    strInnerHtml = " <input  type = hidden name = 'htxtBusinessDate" + intIndex + "' id = 'htxtBusinessDate" + intIndex + "'> ";
    td10.innerHTML= strInnerHtml +"<label type=text style='padding-left:4px' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtBusinessDate" + intIndex + "' id='txtBusinessDate" + intIndex + "'></label>";
    
    strInnerHtml = " <input  type = hidden name = 'htxtFeedDate" + intIndex + "' id = 'htxtFeedDate" + intIndex + "'> ";
    td11.innerHTML= strInnerHtml +"<label type=text style='padding-left:4px' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtFeedDate" + intIndex + "' id='txtFeedDate" + intIndex + "'></label>";
    
    strInnerHtml = "<input  type = hidden onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='lstAdfScheduleStatus" + intIndex + "' id='lstAdfScheduleStatus" + intIndex + "'>";
    strInnerHtml = strInnerHtml + "<input type = hidden name = 'hlstAdfCustomStatus" + intIndex + "' id = 'hlstAdfCustomStatus" + intIndex + "'> ";
    td12.innerHTML= strInnerHtml + "<label  type=text style='text-align:center;width: 50px;padding-left:4px' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='lstAdfCustomStatus" + intIndex + "' id='lstAdfCustomStatus" + intIndex + "'></label>";

    strInnerHtml = "<img src='images/builddetails.png' class='magimg' id='imgCustomerId"+intIndex+"' onClick=\"fnShowDetails("+ intIndex +")\" style='cursor:pointer; height:15px;' >";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSupportContact" + intIndex + "' id = 'htxtSupportContact" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtNotify" + intIndex + "' id = 'htxtNotify" + intIndex + "'> "; 
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtParallelProcsCount" + intIndex + "' id = 'htxtParallelProcsCount" + intIndex + "'> "; 
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtStartTime" + intIndex + "' id = 'htxtStartTime" + intIndex + "'> "; 
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtEndTime" + intIndex + "' id = 'htxtEndTime" + intIndex + "'> "; 
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDuration" + intIndex + "' id = 'htxtDuration" + intIndex + "'> "; 
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreation" + intIndex + "' id = 'htxtDateCreation" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtAdfScheduleStatus" + intIndex + "' id = 'htxtAdfScheduleStatus" + intIndex + "'> "; 
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> "; 
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtRecurringFrequency" + intIndex + "' id = 'htxtRecurringFrequency" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtAdfNo" + intIndex + "' id = 'htxtAdfNo" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtCountry" + intIndex + "' id = 'htxtCountry" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLeBook" + intIndex + "' id = 'htxtLeBook" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMajorBuild" + intIndex + "' id = 'htxtMajorBuild" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFrequencyProcess" + intIndex + "' id = 'htxtFrequencyProcess" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtScheduleDate" + intIndex + "' id = 'htxtScheduleDate" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtRecurringFrequency" + intIndex + "' id = 'htxtRecurringFrequency" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSubmitterId" + intIndex + "' id = 'htxtSubmitterId" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtNode" + intIndex + "' id = 'htxtNode" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtEodModifyFlag" + intIndex + "' id = 'htxtEodModifyFlag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtAcquisitionProcessType" + intIndex + "' id = 'htxtAcquisitionProcessType" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLogStartTime" + intIndex + "' id = 'htxtLogStartTime" + intIndex + "'> ";
    td13.innerHTML = strInnerHtml;
	var logstatusIndex =logDataStatus.split(",").indexOf(buildStatus);
	if(logstatusIndex != -1){
    	td14.innerHTML= "<img src='images/logdetails.gif' class='magimg' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" id='imgErrorLog"+intIndex+"' onClick=\"fnDownloadBuildFile("+ intIndex + ")\" title='Log' style='cursor:pointer; height:15px;' >";
	}else{
    	td14.innerHTML= "<img src='images/logdetails.gif' class='magimg' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" id='imgErrorLog"+intIndex+"' style='height:15px;cursor:default;opacity: 0.3;'>";
	}
	 var reportstatusIndex =reportDataStatus.split(",").indexOf(buildStatus);
	if(reportstatusIndex != -1){
		td15.innerHTML= "<img src='images/Reports_D.png' class='magimg' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" id='imgReportLog"+intIndex+"' title='Report' onClick=\"fnAcquisitionReport('txtLeBookwthCountry" + intIndex + "','htxtFrequencyProcess" + intIndex + "','txtBusinessDate" + intIndex + "','txtFeedDate" + intIndex + "','"+ intIndex +"')\" style='cursor:pointer; height:15px;' >";   
	}else{
		td15.innerHTML= "<img src='images/Reports_D.png' class='magimg' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" id='imgReportLog"+intIndex+"'  style='cursor:default; height:15px;opacity: 0.3;'>";
	}
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	e1.appendChild(td9);
	e1.appendChild(td10);
	e1.appendChild(td11);
	e1.appendChild(td12);
	e1.appendChild(td13);
	e1.appendChild(td14);
	e1.appendChild(td15);
	
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#'+intIndex+'').length > 0){
			$('#gridtableID > tbody > tr#'+intIndex+'').html(td1);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td2);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td3);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td4);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td5);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td6);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td7);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td8);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td9);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td10);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td11);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td12);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td13);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td14);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td15);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}
function navPage(d){
	var index = parseInt(document.getElementById("txtCurrentPageTmp").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtCurrentPageTmp").value = start;
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	fnSubmitForm("queryAdfSchedules.html","frmAdfSchedules");
}
function fnQuery(){
	stopRefresh();
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearAdfSchedule.html","frmAdfSchedules");
}
function fnCheckAll(chkAllName){
	stopRefresh();
	var eles =document.getElementsByTagName('input');
	var flag=false;
	for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,3) !='chk' || eles[i].name == 'chkAll'){
			continue;
		}
		eles[i].checked=document.getElementById(chkAllName).checked;
	}
	var tottalRowCount =document.frmAdfSchedules.htxtoffset.value;
}
function disableKeyFields(v){}
function fnClear(){
	stopRefresh();
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	document.getElementById("txtAdfNumber").value="";
	document.getElementById("txtMajorBuild").value="";
	document.getElementById("lstAcquisitionProcessType").value="";
	document.getElementById("txtCountry").value="";
	document.getElementById("txtLeBook").value="";
	document.getElementById("lstFrequencyProcess").value="";
	document.getElementById("lstAdfScheduleStatus").value="";
	document.getElementById("txtCurrentPageTmp").value = 1;
	fnSubmitForm("clearAdfSchedule.html","frmAdfSchedules");
}
function fnClearForDetails(){
	fnSubmitForm("clearAdfSchedule.html","frmAdfSchedules");
}
var ajx_req1;
function fnShowDetails(index){
	stopRefresh();
	var displayLeBook = document.getElementById("txtLeBook"+index).innerHTML;
	if(displayLeBook.includes("&amp;")){
		displayLeBook=displayLeBook.replace("&amp;","amp;");
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		queryString=queryString+'adfNumber='+document.getElementById("txtAdfNo" + index).innerHTML;
		queryString=queryString+'&country='+document.getElementById("htxtCountry"+index).value;
		queryString=queryString+'&leBook='+displayLeBook;
		queryString=queryString+'&node='+document.getElementById("txtNode" + index).innerHTML;
		queryString=queryString+'&businessDate='+document.getElementById("txtBusinessDate" + index).innerHTML;
		queryString=queryString+'&feedDate='+document.getElementById("txtFeedDate" + index).innerHTML;
		queryString=queryString+'&majorBuild='+document.getElementById("txtMajorBuild" + index).innerHTML;
		queryString=queryString+'&frequencyProcess='+document.getElementById("htxtFrequencyProcess" + index).value;
		queryString=queryString+'&scheduledDate='+document.getElementById("txtScheduleDate" + index).innerHTML;
		queryString=queryString+'&submitterId='+document.getElementById("txtSubmitterId" + index).innerHTML;
		queryString=queryString+'&adfScheduleStatus='+document.getElementById("htxtAdfScheduleStatus" + index).value;
		queryString=queryString+'&supportContact='+document.getElementById("htxtSupportContact" + index).value;
		queryString=queryString+'&notify='+document.getElementById("htxtNotify" + index).value;
		queryString=queryString+'&parallelProcsCount='+document.getElementById("htxtParallelProcsCount" + index).value;
		queryString=queryString+'&startTime='+document.getElementById("htxtStartTime" + index).value;
		queryString=queryString+'&endTime='+document.getElementById("htxtEndTime" + index).value;
		queryString=queryString+'&duration='+document.getElementById("htxtDuration" + index).value;
		queryString=queryString+'&recurringFrequency='+document.getElementById("htxtRecurringFrequency" + index).value;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'AdfScheduleDetails.html?',
    	 data :queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
		 		document.getElementById('lightcontentSelection').style.display='none';
		 		document.getElementById('fadecontentSelection').style.display='none';	
				showProgressBar();
		 }, complete: function (){
	          	hideProgressBar();
			    $('body').append('<div id="commonOverlay"></div>');
				$('#lightcontentSelection').css('width','95%');
	        	$('#lightcontentSelection').css('left','2%');	
				var cenH=$('#center').parent().height();
				var tabH=220;
				var dataH=cenH - (tabH)-50;
				buildScheduleDetailsDataT= $('#frmAdfScheduleDetails > #detailsGridtableID').dataTable( {
					    "scrollY":""+dataH+"px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false,
						"bAutoWidth": false,
				        "columns": [
				                  { width: "35%" },
				                  { width: "20%" },
				                  { width: "5%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "5%" },
				                  { width: "5%" }
				              ]
					     });
	  		 },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
		 		document.getElementById('lightcontentSelection').style.display='block';
				document.getElementById('fadecontentSelection').style.display='block';
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	})
}
function fnErrorLog(){
	stopRefresh();
	var cronCount=document.getElementById('txtCronCount').value;
	if(cronCount<2){
		var cronNameDelimited=document.getElementById('txtCronNameDelimited').value;
		var checkTerm = cronNameDelimited.substring(cronNameDelimited.length, (cronNameDelimited.length-2));
			currentNodeCheck = checkTerm;
			fnClickYes();
	}else{
		document.getElementById('lightcontentreview').style.display='none';
		document.getElementById('fadecontentreview').style.display='none';
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
			content:"Choose a server <%if(adfSchedulesVb.getCronStatus().length()>0 && adfSchedulesVb.getCronStatus().contains(",")){String cronStatusArr[]=adfSchedulesVb.getCronStatus().split(",");String cronNameArr[]=adfSchedulesVb.getCronName().split(",");%><select class='chosen-select' name='node' id='lstNode' size=1 style='width: 150px;'><option value='-1'><message:message code='select' /> </option><%for(int i=0;i<cronNameArr.length;i++){%><option value = '<%=cronNameArr[i].substring(cronNameArr[i].length()-2)%>' > <%=cronNameArr[i]%> </option><%}%></select><%}%>",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	fnClickYes();
		        }else{
		        	fnClickNo();
		        }
		    }
		});
		return;
	}
}

function fnClickYes(){
	var cronCount=document.getElementById('txtCronCount').value;
		if(cronCount<2){
		}else{
			currentNodeCheck=document.getElementById('lstNode').value
		}
	
	if(currentNodeCheck =='-1'){
		$.msgBox({
			title:"<message:message code='node' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='node' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
		    	fnErrorLog() }
		});
		return false;
	}
	var currNode=currentNodeCheck;
	var queryString='';
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
  	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'listFilesFromFtpAdfSchedule.html?groupBy='+"Date"+"&downloadType="+2+"&name="+currNode+'&csrfPreventionSalt='+saltToken,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
	 		document.getElementById('lightcontentSelection').style.display='none';
	 		document.getElementById('fadecontentSelection').style.display='none';	
 		    showProgressBar();
	 	 },complete: function (){
          	hideProgressBar();
          	document.getElementById('lightcontentSelection').style.display='block';
        	document.getElementById('fadecontentSelection').style.display='block';
        	$('#lightcontentSelection').css('width','500px');
        	var w=$('#center').parent().width();
    		var aw=(w-503)/2;
    		$('#lightcontentSelection').css('left',aw);
    		$('#lightcontentSelection').css('right',aw);
    		$('body').append('<div id="commonOverlay"></div>');
        	var config = {
        		      '.chosen-select'           : {},
        		      '.chosen-select-deselect'  : {allow_single_deselect:true},
        		      '.chosen-select-no-single' : {disable_search_threshold:10},
        		      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
        		      '.chosen-select-width'     : {width:"95%"}
        		    }
        		    for (var selector in config) {
        		      $(selector).chosen(config[selector]);
        		    }
	 	  }, success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}

function fnAdd(){
	stopRefresh();
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
   	var cronCount=document.getElementById('txtCronCount').value;
	var cronNameDelimited=document.getElementById('txtCronNameDelimited').value;
   	var cronStatusDelimited=document.getElementById('txtCronStatus').value;
   	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
   	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'AdfSchedulesAdd.html?screenName=Add&cronCount='+cronCount+'&cronName='+cronNameDelimited+'&cronStatus='+cronStatusDelimited+'&csrfPreventionSalt='+saltToken,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
	 		document.getElementById('lightcontentSelection').style.display='none';
	 		document.getElementById('fadecontentSelection').style.display='none';	
			showProgressBar();
	  	 }, complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';
			var w=$('#center').parent().width()-150;
			var Cw=(w*96)/100;
			var Lw= (w*2)/100;
			$('.white_overlaycontentreviewselection').css('left',Lw);
			$('.white_overlaycontentreviewselection').css('right',Lw);
			$('.white_overlaycontentreviewselection').css('width',Cw);
			$('.white_overlaycontentreviewselection').css('max-width',Cw);
			$('.white_overlaycontentreviewselection').css('top','');
			$('.white_overlaycontentreviewselection').removeClass("top");
			$('body').append('<div id="commonOverlay"></div>');
		    var config = {
        		      '.chosen-select'           : {},
        		      '.chosen-select-deselect'  : {allow_single_deselect:true},
        		      '.chosen-select-no-single' : {disable_search_threshold:10},
        		      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
        		      '.chosen-select-width'     : {width:"95%"}
        		    }
        		    for (var selector in config) {
        		      $(selector).chosen(config[selector]);
        		    }
	  	},success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmAdfSchedules.txtCountry.value = updateRestCountry;
			document.frmAdfSchedules.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(varUpdateRestrictLeBook)){
			document.getElementById("txtURLeBook").value = varUpdateRestrictLeBook;
		}
	}
}
var pageLoadTime = new Date();
var DBDate = "<%=adfSchedulesVb.getDbDateTime()%>"; 
<%String time =adfSchedulesVb.getDbDateTime();
//d1="22-04-2022 13:52:44";
DateFormat formatter = new SimpleDateFormat("dd-M-yyyy hh:mm:ss"); 
Date date11 = (Date)formatter.parse(time);
//SimpleDateFormat newFormat = new SimpleDateFormat("dd MMM yyyy HH:mm:ss z");
SimpleDateFormat newFormat = new SimpleDateFormat("E MMM dd yyyy HH:mm:ss z");
formattedDate = newFormat.format(date11);
System.out.println("Formatted Date: "+formattedDate);
%>
var DBDate1 = "<%=formattedDate%>";
console.log("DBDate1:"+DBDate1);
function fnTerminate(){
	stopRefresh();
	var recordCnt = document.frmAdfSchedules.htxtoffset.value;
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			var currentNode=document.getElementById("htxtNode"+index).value;
			var checkTerm = currentNode.substring(currentNode.length, (currentNode.length-1));
			var cronCount =document.getElementById('txtCronCount').value;
			var CronStatusArr=document.getElementById('txtCronStatus').value.split(",");
			for(var i=1;i<=cronCount;i++){
				if(i==checkTerm){
					if(CronStatusArr[i-1].indexOf("STOPPED") > -1){
						showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCorrespondingBuildEngineIsNotRunning' javaScriptEscape='true' />", 'error', '');
						return;
					}
				}
			}
		}
	}
	var flag = false;
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			flag = true;
			var adfScheduleStatus = document.getElementById("htxtAdfScheduleStatus"+index).value;
			if(adfScheduleStatus  != "I"){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertYouCanOnlyTerminateRunningBuilds' javaScriptEscape='true' />", 'error', '');
				return;
			}
		}
	}
	if(!flag){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return;
	}
	fnSubmitForm("terminateAdf.html","frmAdfSchedules");
}
function fnDelete(){
	stopRefresh();
	var flag = false;
	var recordCnt = document.frmAdfSchedules.htxtoffset.value;
	
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			flag = true;
			var currentTime = new Date();
			var diff = currentTime -  pageLoadTime;
			//var dbDate = parseDateAndTime(DBDate);
			var dbDate = DBDate1;
			var dateAndTime = document.getElementById("txtScheduleDate" + index).innerHTML;
			var valueq= dateAndTime.substring(0,4);
			var schDate = "";
			/* if(valueq.indexOf("-") >0){
				schDate = parseDateAndTime(dateAndTime);
			 }else{
			 	schDate = parseDateAndTimeYearMonthDay(dateAndTime);
			 } */
			//var schDate = parseDateAndTime();
				//var str = "2016-11-22T17:14:00";
				var dt = new Date(dateAndTime + "Z");
				/* console.log("UTC string:");
				console.log(dt.toUTCString());
				console.log("Local string");
				console.log(dt.toString());
				console.log("Hours UTC:   " + dt.getUTCHours());
				console.log("Hours local: " + dt.getHours()); */
				schDate=dt.toString();
				console.log("schDate:"+schDate);
				console.log("dbDate:"+dbDate);
			if(((schDate - dbDate) + diff) <  (2*60*1000) && !"E" == document.getElementById("htxtAdfScheduleStatus" + index).value){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotDeleteBuildScheduledToRunInLessThanMinutes' javaScriptEscape='true' />", 'error', '');
				return; 
			}
		}
	}
	if(!flag){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return;
	}
	$.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
	    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> <message:message code='delete' javaScriptEscape='true' />  selected records ?", 
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
	        	fnSubmitForm("deleteAdf.html","frmAdfSchedules"); 
	        }
	    }
	});
}
function fnTransfer(){
	stopRefresh();
	var flag = false;
	var recordCnt = document.frmAdfSchedules.htxtoffset.value;
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			flag = true;
			var adfScheduleStatus = document.getElementById("htxtAdfScheduleStatus"+index).value;
			if(!(adfScheduleStatus == "K" || adfScheduleStatus == "E")){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertYouCanReInitiateBuildsWithStatusErroredOrTerminated' javaScriptEscape='true' />", 'error', '');
				return;
			}
		}
	}
	if(!flag){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return;
	}
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	$.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
		content:"Choose a server <%if(adfSchedulesVb.getCronStatus().length()>0 && adfSchedulesVb.getCronStatus().contains(",")){String cronStatusArr[]=adfSchedulesVb.getCronStatus().split(",");String cronNameArr[]=adfSchedulesVb.getCronName().split(",");%><select class='chosen-select' name='node' id='lstNode' size=1 style='width: 150px;'><option value='-1'><message:message code='select' /> </option><%for(int i=0;i<cronNameArr.length;i++){%><option value = '<%=cronNameArr[i].substring(cronNameArr[i].length()-2)%>' > <%=cronNameArr[i]%> </option><%}%></select><%}%>",
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
	        	fnClickYesForTransfer();
	        }else{
	        	fnClickNo();
	        }
	    }
	});
	return;
}
function fnClickYesForTransfer(){
	if(document.getElementById('lstNode').value =='-1'){
		$.msgBox({
			title:"<message:message code='node' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='node' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
		    	fnClickYesForTransfer() }
		});
		return false;
	}
	document.getElementById("txtStartCronNode").value=document.getElementById("lstNode").value;
	fnSubmitForm("transferAdf.html","frmAdfSchedules");
}
function fnReInitiate(){
	stopRefresh();
	var flag = false;
	var recordCnt = document.frmAdfSchedules.htxtoffset.value;
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			flag = true;
			var adfScheduleStatus = document.getElementById("htxtAdfScheduleStatus"+index).value;
			var eodflagStatus = document.getElementById("htxtEodModifyFlag"+index).value;
			var adfNumber = document.getElementById("txtAdfNo" +index).innerHTML;
			if(!(adfScheduleStatus == "K" || adfScheduleStatus == "E" || adfScheduleStatus == "C" || adfScheduleStatus == "R" )){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertYouCanReInitiateBuildsWithStatusErroredOrTerminated' javaScriptEscape='true' />", 'error', '');
				return;
			}
			if(eodflagStatus == "Y" || eodflagStatus == "y"){
				showAlert("<message:message code='error' javaScriptEscape='true' />", "EOD already processed. Cannot Reinitiate the records for the given ADF Number ["+adfNumber+"].", 'error', '');
				return;
			}
		}
	}
	if(!flag){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return;
	}
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	$.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
		content:"\n Update all available Template Status : <input id='allTemplateStatus' name='allTemplateStatus' type='checkbox' /> \n\n Reinitiate to <select class='chosen-select' name='popSelect' id='lstPopSelect' size=1 style='width: 150px;'><option value='-1'><message:message code='select' /> </option><option value = 'IS' > Nearest Status </option><option value = 'PS' > Particular Status </option></select>",
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
	        	fnReInitiatePop();
	        }else{
	        	fnClickNo();
	        }
	    }
	});
	return;
}
function fnReInitiatePop(){
	stopRefresh();
 	var checkValue = document.getElementById('allTemplateStatus').checked;
	document.getElementById('txtUpdateAllAvailableTemplateStatus').value = checkValue;  
	if(document.getElementById('lstPopSelect').value =='-1'){
		$.msgBox({
			title:"<message:message code='node' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='reInitiate' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
		    	$.msgBox({
		    	    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    	    content:"\n Update all available Template Status : <input id='allTemplateStatus' name='allTemplateStatus' type='checkbox' /> \n\n Reinitiate to <select class='chosen-select' name='popSelect' id='lstPopSelect' size=1 style='width: 150px;'><option value='-1'><message:message code='select' /> </option><option value = 'IS' > Nearest Status </option><option value = 'PS' > Particular Status </option></select>",
		    	    type: "confirm",
		    	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    	    success: function (result) {
		    	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		    	        	fnReInitiatePop();
		    	        }else{
		    	        	fnClickNo();
		    	        }
		    	    }
		    	});
		    	return;
		    	 $('#lstPopSelect').chosen().trigger("liszt:activate");
			    document.getElementById('lstPopSelect').focus();
			   }
		});
		return false;
	}
	var flag = false;
	var recordCnt = document.frmAdfSchedules.htxtoffset.value;
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			flag = true;
			var adfScheduleStatus = document.getElementById("htxtAdfScheduleStatus"+index).value;
			if(!(adfScheduleStatus == "K" || adfScheduleStatus == "E" || adfScheduleStatus == "C" || adfScheduleStatus == "R")){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertYouCanReInitiateBuildsWithStatusErroredOrTerminated' javaScriptEscape='true' />", 'error', '');
				return;
			}
		}
	}
	if(!flag){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return;
	}
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	if(document.getElementById('lstPopSelect').value == "PS"){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
			content:"Reinitiate to <select name='parStatus' id='lstparStatus' style='width: 150px;' class='chosen-select' ><option value='-1'><message:message code='select' /></option><%for (Ctr = 0; Ctr < reInitiateAC.size(); Ctr++) {vObjAlphaTab = (AlphaSubTabVb) reInitiateAC.get(Ctr);%><option value='<%=vObjAlphaTab.getAlphaSubTab()%>'><%=vObjAlphaTab.getDescription().trim()%></option><%}%></select>",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	fnReInitiateForParticularStatus();
		        }else{
		        	fnClickNo();
		        }
		    }
		});
	}else{
		fnReInitiateForImmidiateStatus();
	}
	return;
}
function fnReInitiateForParticularStatus(){
	stopRefresh();
	var flag = false;
	var recordCnt = document.frmAdfSchedules.htxtoffset.value;
	var chosenStatus = document.getElementById('lstparStatus').value;
	if(document.getElementById('lstparStatus').value =='-1'){
		$.msgBox({
			title:"<message:message code='node' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='reInitiate' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() {
		    	$.msgBox({
				    title:"<message:message code='confirm' javaScriptEscape='true' />",
					content:"Reinitiate to <select name='parStatus' id='lstparStatus' style='width: 150px;' class='chosen-select' ><option value='-1'><message:message code='select' /></option><%for (Ctr = 0; Ctr < reInitiateAC.size(); Ctr++) {vObjAlphaTab = (AlphaSubTabVb) reInitiateAC.get(Ctr);%><option value='<%=vObjAlphaTab.getAlphaSubTab()%>'><%=vObjAlphaTab.getDescription().trim()%></option><%}%></select>",
				    type: "confirm",
				    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
				    success: function (result) {
				        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
				        	fnReInitiateForParticularStatus();
				        }else{
				        	fnClickNo();
				        }
				    }
				});
			return; 
		    	 $('#lstparStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstparStatus').focus();
			   }
		});
		return false;
	}
	
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			flag = true;
			var adfScheduleStatus = document.getElementById("htxtAdfScheduleStatus"+index).value;
			if(!(adfScheduleStatus == "K" || adfScheduleStatus == "E" || adfScheduleStatus == "C" || adfScheduleStatus == "R")){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertYouCanReInitiateBuildsWithStatusErroredOrTerminated' javaScriptEscape='true' />", 'error', '');
				return;
			}
		}
	}
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			var currentNode=document.getElementById("htxtNode"+index).value;
			var checkTerm = currentNode.substring(currentNode.length, (currentNode.length-1));
			var cronCount =document.getElementById('txtCronCount').value;
			var CronStatusArr=document.getElementById('txtCronStatus').value.split(",");
			for(var i=1;i<=cronCount;i++){
				if(i==checkTerm){
					if(CronStatusArr[i-1].indexOf("STOPPED") > -1){
						showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCorrespondingBuildEngineIsNotRunning' javaScriptEscape='true' />", 'error', '');
						return;
					}
				}
			}
		}
	}
	if(!flag){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return;
	}
	document.getElementById('txtReInitiateOperation').value = "ParticularStatus";
	document.getElementById('txtReInitiateStatus').value = chosenStatus;
	fnSubmitForm("reInitiateAdfForParticularStatus.html","frmAdfSchedules");
}
function fnReInitiateForImmidiateStatus(){
	stopRefresh();
	var flag = false;
	var recordCnt = document.frmAdfSchedules.htxtoffset.value;
	
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			flag = true;
			var adfScheduleStatus = document.getElementById("htxtAdfScheduleStatus"+index).value;
		}
	}
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			var currentNode=document.getElementById("htxtNode"+index).value;
			var checkTerm = currentNode.substring(currentNode.length, (currentNode.length-1));
			var cronCount =document.getElementById('txtCronCount').value;
			var CronStatusArr=document.getElementById('txtCronStatus').value.split(",");
			for(var i=1;i<=cronCount;i++){
				if(i==checkTerm){
					if(CronStatusArr[i-1].indexOf("STOPPED") > -1){
						showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCorrespondingBuildEngineIsNotRunning' javaScriptEscape='true' />", 'error', '');
						return;
					}
				}
			}
		}
	}
	if(!flag){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return;
	}
	document.getElementById('txtReInitiateOperation').value = "ImmidateStatus";
	fnSubmitForm("reInitiateAdfForImmidiateStatus.html","frmAdfSchedules");
}
function fnModify(){
	stopRefresh();
	var selectedCount = 0;
	var selectedRecord = 0;
	var recordCnt = document.frmAdfSchedules.htxtoffset.value;
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			selectedCount++;
			selectedRecord = index; 
			var adfScheduleStatus = document.getElementById("htxtAdfScheduleStatus"+index).value;
			var eodModifyFlag = document.getElementById("htxtEodModifyFlag"+index).value;
			var adfNumber = document.getElementById("txtAdfNo" +index).innerHTML;
			var adfType  = document.getElementById("htxtADFType" +index).value;
			var re = /.*-(.*)-*/;
			adfType = adfType.replace(re, "$1");
			if(eodModifyFlag == "Y" || eodModifyFlag == "y"){
				showAlert("<message:message code='error' javaScriptEscape='true' />", "EOD already processed. Cannot modify the records for the given ADF Number ["+adfNumber+"].", 'error', '');
				return;
			}
			if(adfType.includes("Real Time")){
				showAlert("<message:message code='error' javaScriptEscape='true' />", "You cannot modify Real-Time builds. ["+adfNumber+"].", 'error', '');
				return;
			}
			if(!(adfScheduleStatus == "E")){
				var currentTime = new Date();
				var diff = currentTime -  pageLoadTime;
				var dbDate = parseDateAndTime(DBDate);
				var schDate = parseDateAndTime(document.getElementById("txtScheduleDate" + index).innerHTML);
			}
		}
	}
	if(selectedCount > 1){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectOnlyOneRowForModification' javaScriptEscape='true' />", 'error', '');		
		return;
	}else if(selectedCount <=0){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');		
		return;
	}
	document.getElementById('lightcontentSelection').style.display='block';
	document.getElementById('fadecontentSelection').style.display='block';
	var displayLeBook = document.getElementById("txtLeBook"+selectedRecord).innerHTML;
	if(displayLeBook.includes("&amp;")){
		displayLeBook=displayLeBook.replace("&amp;","amp;");
	}
	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		queryString=queryString+'adfNumber='+document.getElementById("txtAdfNo" + selectedRecord).innerHTML;
		queryString=queryString+'&country='+document.getElementById("htxtCountry"+selectedRecord).value;
		queryString=queryString+'&leBook='+displayLeBook;
		queryString=queryString+'&node='+document.getElementById("txtNode" + selectedRecord).innerHTML;
		queryString=queryString+'&businessDate='+document.getElementById("txtBusinessDate" + selectedRecord).innerHTML;
		queryString=queryString+'&feedDate='+document.getElementById("txtFeedDate" + selectedRecord).innerHTML;
		queryString=queryString+'&majorBuild='+document.getElementById("txtMajorBuild" + selectedRecord).innerHTML;
		queryString=queryString+'&frequencyProcess='+document.getElementById("htxtFrequencyProcess" + selectedRecord).value;
		queryString=queryString+'&scheduledDate='+document.getElementById("txtScheduleDate" + selectedRecord).innerHTML;
		queryString=queryString+'&submitterId='+document.getElementById("txtSubmitterId" + selectedRecord).innerHTML;
		queryString=queryString+'&adfScheduleStatus='+document.getElementById("htxtAdfScheduleStatus" + selectedRecord).value;
		queryString=queryString+'&supportContact='+document.getElementById("htxtSupportContact" + selectedRecord).value;
		queryString=queryString+'&notify='+document.getElementById("htxtNotify" + selectedRecord).value;
		queryString=queryString+'&parallelProcsCount='+document.getElementById("htxtParallelProcsCount" + selectedRecord).value;
		queryString=queryString+'&startTime='+document.getElementById("htxtStartTime" + selectedRecord).value;
		queryString=queryString+'&endTime='+document.getElementById("htxtEndTime" + selectedRecord).value;
		queryString=queryString+'&duration='+document.getElementById("htxtDuration" + selectedRecord).value;
		queryString=queryString+'&recurringFrequency='+document.getElementById("htxtRecurringFrequency" + selectedRecord).value;
		queryString=queryString+'&screenName='+"Modify";
		queryString=queryString+'&cronCount='+document.getElementById('txtCronCount').value;
		queryString=queryString+'&cronName='+document.getElementById('txtCronNameDelimited').value;
		queryString=queryString+'&cronStatus='+document.getElementById('txtCronStatus').value;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		queryString=queryString+'&acquisitionProcessType='+document.getElementById('htxtAcquisitionProcessType'+selectedRecord).value;
		
		
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'AdfSchedulesAdd.html?'+queryString, 
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 async:false,
	 	 beforeSend: function (){
	 		document.getElementById('lightcontentSelection').style.display='none';
	 		document.getElementById('fadecontentSelection').style.display='none';	
			showProgressBar();
	  	 }, complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';	
			$('#lightcontentSelection').css('width','95%');
        	$('#lightcontentSelection').css('left','3%');	
			$('body').append('<div id="commonOverlay"></div>');
		    var config = {
        		      '.chosen-select'           : {},
        		      '.chosen-select-deselect'  : {allow_single_deselect:true},
        		      '.chosen-select-no-single' : {disable_search_threshold:10},
        		      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
        		      '.chosen-select-width'     : {width:"95%"}
        		    }
        		    for (var selector in config) {
        		      $(selector).chosen(config[selector]);
        		    }
	  	  }, success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentSelection').html(output);
			      }
	 			}
		});	
}
function parseDateAndTimeYearMonthDay(dateAndTime){
	var dbDate  = new Date();
	dbDate.setFullYear(parseInt(dateAndTime.substring(0,4),10));
	dbDate.setMonth(parseInt(dateAndTime.substring(6,7),10)-1);
	dbDate.setDate(parseInt(dateAndTime.substring(9,10),10));
	dbDate.setHours(parseInt(dateAndTime.substring(11,13),10)); 
	dbDate.setMinutes(parseInt(dateAndTime.substring(14,16),10));
	dbDate.setSeconds(parseInt(dateAndTime.substring(17,19),10));
	return dbDate;
}
function parseDateAndTime(dateAndTime){
	var dbDate  = new Date();
		dbDate.setDate(parseInt(dateAndTime.substring(0,2),10));
		dbDate.setMonth(parseInt(dateAndTime.substring(3,5),10)-1);
		dbDate.setFullYear(parseInt(dateAndTime.substring(6,10),10));
		dbDate.setHours(parseInt(dateAndTime.substring(11,13),10)); 
		dbDate.setMinutes(parseInt(dateAndTime.substring(14,16),10));
		dbDate.setSeconds(parseInt(dateAndTime.substring(17,19),10));
	return dbDate;
}
function fnDownloadBuildFile(idx){
	stopRefresh();
	var recordCnt = document.frmAdfSchedules.htxtoffset.value;
	if(recordCnt<=0){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertFileNotFoundOnTheRemoteServer' javaScriptEscape='true' />", 'error', '');
		return;
	}
	$('#txtBuildNoLog').val(document.getElementById("txtAdfNo" + idx).innerHTML);
	$('#txtBuildNameLog').val(document.getElementById("txtMajorBuild" + idx).innerHTML);
	$('#txtNodeLog').val(document.getElementById("txtNode" + idx).innerHTML);
	$('#txtScheduleTime').val(document.getElementById("htxtStartTime" + idx));
	
	var queryString = $("form#frmAdfSchedules").serialize();
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "downloadAdfError.html",
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    cache: false,
	    data:queryString,
	    beforeSend: function (){
    		showProgressBar();
	 	}, complete: function (){
	 		if($('#gridtableID_wrapper').length>0){
 	 			if(table){
 	 				if(table.length>0){
 	 					table.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 			if(buildScheduleDetailsDataT){
 	 				if(buildScheduleDetailsDataT.length>0){
 	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 		}
	 		if(!Ext.getCmp('west-panel').collapsed){
	 			Ext.getCmp('west-panel').toggleCollapse();
	 		}
      		hideProgressBar();
		},success: function (data, textStatus ){
	    	var fileNames = document.getElementById("txtNode" + idx).innerHTML;
	    	var buildName = document.getElementById("txtMajorBuild" + idx).innerHTML;
	    	var buildCountry = document.getElementById("htxtCountry" + idx).value;
	    	var buildLeBook =  document.getElementById("txtLeBook" + idx).innerHTML;
		    	buildLeBook =buildLeBook.split("-");
		    	buildLeBook =buildLeBook[0].trim();
		    var startTime = document.getElementById("htxtLogStartTime" + idx).value;
		    	if(startTime.indexOf(" ") >0){
		    		startTime = startTime.substring(0,startTime.indexOf(" "));
		    	}
				if(buildLeBook.includes("-") && buildLeBook.indexOf("-") != buildLeBook.lastIndexOf("-")){
					 buildLeBook =buildLeBook.substring(buildLeBook.indexOf("-")+2,buildLeBook.length());
				}
				startTime = startTime.substring(6)+ "-" + startTime.substring(3, 5) + "-" +  startTime.substring(0 , 2);
	       // fileName = fileNames+"_"+"ADF"+buildName+"_"+buildCountry+"_"+buildLeBook+"_"+startTime+".log.txt";
	        fileName = "ADF_"+buildName+"_"+buildCountry+""+buildLeBook+"_"+startTime+".log.txt";
	        fileType = ".txt";
fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");
	        var myWindow =window.open("ExportXlsServlet?fileType="+fileType+"&fileName="+fileName+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
		       $.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
				    type:"error"
				});
    	}  
	 });
}
function startCron(){
	stopRefresh();
	var selected=false;
	for(var i=1;i<6;i++){
		if(document.getElementById('chkNode'+i)){
			if(document.getElementById('chkNode'+i).checked){
				selected=true;
			}			
		}
	}
	if(selected==false){
		showAlert("<message:message code='buildEngine' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectOneBuildEngine' javaScriptEscape='true' />", 'error', '');
		return false;		
	}
	fnSubmitForm("startAdfCron.html","frmAdfSchedules");
}
function stopCron(){
	stopRefresh();
	fnSubmitForm("stopAdfCron.html","frmAdfSchedules");
}
function disableOtherCheckBox(chkObj){
	var id = chkObj.id;
	var name = chkObj.name;
	var checkTerm = id.substring(id.length, (id.length-1));
	var cronCount =document.getElementById('txtCronCount').value;
	var assignValue = name.substring(name.length, (name.length-2));
	if (document.getElementById(id).checked) {
		for(var i=1;i<=cronCount;i++){
			if(i==checkTerm){
				document.getElementById('txtStartCronNode').value=assignValue;
				if(document.getElementById('chkNode'+i))
					document.getElementById('chkNode'+i).disabled= false;
			}else{
				if(document.getElementById('chkNode'+i))				
					document.getElementById('chkNode'+i).disabled= true;
			}
		}
	}else{
		for(var i=1;i<=cronCount;i++){
			if(document.getElementById('chkNode'+i))			
			document.getElementById('chkNode'+i).disabled= false;
		}
	}
}
function checkBoxDisableNo(chkObj){
   var name = chkObj.id;
   document.getElementById(name).value="";
   document.getElementById(name).value="Y";
}

function callDataTable(){
	var cenH=$('#center').parent().height();
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	
	if($('#frmAdfSchedules > #tableID').length>0){
		tabH=$('#frmAdfSchedules > #tableID').height()+22;
	}
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	if($('#divMakerVerifier')){
		pagH=$('#divMakerVerifier').height();
	}
	if($('.display > thead > tr').length>0){
		disTabH=$('.display > thead > tr').height();
	}
	var dataH=cenH - (tabH + pagH + mvH + disTabH+15); 
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH-40;
	
	table=$('.display').dataTable( {
		"scrollY":""+dataH+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false, 
		/* "sScrollX" : "100%",
		"scrollY" : "400", */
	    "columns": [
	                  { width: "2%" },
	                  { width: "2%" },
	                  { width: "3%" },
	                  { width: "5%" },
	                  { width: "5%" },
	                  { width: "5%" },
	                  { width: "12%" },
	                  { width: "12%" },
	                  { width: "11%" },
	                  { width: "4%" },
	                  { width: "5%" },
	                  { width: "16%" },
	                  { width: "2%" },
	                  { width: "2%" },
	                  { width: "2%" }
	              ]
	     });
	if($('.dataTables_scrollBody').length>0){
    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
    }
}

function fnAcquisitionReport(StakeHolder,frequencyprocess,BusinessDate,FeedDate,index) {
	stopRefresh();
	var legalvehicle = document.getElementById(StakeHolder).textContent;
		legalvehicle =legalvehicle.replace(/\s+/g, "");
	var freqprocess =document.getElementById(frequencyprocess).value;
	var businessDate = document.getElementById(BusinessDate).innerHTML;
	var feedDate = document.getElementById(FeedDate).innerHTML;
	var reportId =$('#partitle .x-panel-header-text').html();
	var adfMonth =$('#htxtADFType'+index).val();
	var Month = adfMonth.substring(adfMonth.lastIndexOf("-") + 1, adfMonth.length);
	var country =document.getElementById('htxtCountry'+index).value;
	var htxtLeBook =document.getElementById('htxtLeBook'+index).value;
	var displayName= country+htxtLeBook+"_"+freqprocess+"_"+businessDate;
	var queryString="";
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		queryString=queryString+'leBook='+legalvehicle;
		queryString=queryString+'&frequencyProcess='+freqprocess;
		queryString=queryString+'&businessDate='+businessDate;
		queryString=queryString+'&feedDate='+feedDate;
		queryString=queryString+'&reportId=ACQALERT12';
		queryString=queryString+'&procedure1=PR_RS_ACQALERT12';
		queryString=queryString+'&drillDownId=ACQALERT11';
		queryString=queryString+'&caption2='+Month;
		queryString=queryString+'&displayName='+displayName;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		
	  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'AdfReportDisplay.html', 
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	      cache: false,
	      data: {leBook:legalvehicle,frequencyProcess:freqprocess,businessDate:businessDate,feedDate:feedDate,reportId:'ACQALERT12',procedure1:'PR_RS_ACQALERT12',drillDownId:'ACQALERT11',caption2:Month,displayName:displayName,csrfPreventionSalt:saltToken},
	 	  beforeSend: function (){
	     	showProgressBar();							     			
 	 	  },complete: function (){
 	 	 	 if ($('.dPanelRight').length > 0){	
	       		setTimeout(function(){
	           		$('.dPanelRight').css('height', 'auto');
	           	}, 1000);
	       	  }		            	
	       	  if ($('.dPanelLeft').length > 0){	
	       		setTimeout(function(){
	           		$('.dPanelLeft').css('height', 'auto');
	           	}, 1000);
	       	  }
	       	reptWin.show(this);
	       	
	       	var layerWidth=$('.viewRept_bottom').width();
	  	    var layerHeight=$('.viewRept_bottom').height();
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
	  		var REPCONID=$('.reptChildPopup').parent().attr('id')
	       		$('#'+REPCONID+'').css('height',REPCONHT);
	  		    listReportPromptAlignment('ACQALERT12');
			    alignedTable('ACQALERT12');
	   	    var REPPROMCONID=$('#rept_popup').parent().attr('id');
         		$('#'+REPPROMCONID+'').css('height','auto');
    		  setTimeout(function(){
    			 if($('div.msgBox').length > 0){
    				$('.reptsd').css('z-index','200');
    				$('.promptPopupWindow').css('z-index','100');
    				$('input.msgButton').on('click',function(){
	     				if(document.getElementById('dialog').length > 0){
	     					document.getElementById('dialog').style.display = 'none';
							document.getElementById('dialog_overlay').style.display = 'none';
		     			 }
    					$('.reptsd').css('z-index','9993');
    					$('.promptPopupWindow').css('z-index','9993');
    				 });
    			   } 
    	   	  }, 500);
    		  setTimeout(function(){hideProgressBar();},1000);
		  },success: function (output){
	         if (output != "" && output != "0"){
	        	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             	 
             	$('#popupDivs').append("<div id='ACQALERT12' class='reptChildPopup x-hidden'></div>");
	            $('#ACQALERT12').html(output);
	         }else{
	         	$('#popupDivs').append("<div id='ACQALERT12' class='reptChildPopup x-hidden'></div>");
	             $('#ACQALERT12').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	         }
			}
		}); 
		if((screen.availHeight || screen.height-30) <= window.innerHeight) {
	 		 var myHeight=screen.availHeight-100;
	  	 }else{
		     var myHeight=screen.availHeight-200;
	  	 }
		var headerHeight=$('#adminheader').height();
		var minusHeight=myHeight-headerHeight;	
		 reptWin = new Ext.Window({
	   	   constrain:true,
	       closeAction: 'hide',
	       title: reportId,
	       contentEl: "ACQALERT12",
	       resizable: false,
	       cls :'reptsd',
	       height:minusHeight+"px",
	       bodyStyle:'padding:10px;',
	       layout: 'fit',
	       plain: true,
	       modal: true,
	       hideMode:"offsets",
	       listeners:{
	    	   beforeshow : function(){
           		var myHeightPOP=window.innerHeight;
         			var minusHeightPOP1=myHeightPOP-100;
         			var viewRept_topPOP1=$("div#ACQALERT12 >div.viewRept_top").height();
         			var exportButtonsHboxPOP1=$("div#ACQALERT12 >div.exportButtonsHbox").height();
					var viewRept_bottomPOP1=minusHeightPOP1-viewRept_topPOP1-exportButtonsHboxPOP1-50+"px";
         			$("div#ACQALERT12 >div.viewRept_bottom").height(viewRept_bottomPOP1);
	    	   },hide:function(){ 
	    		   var reptWinid=$(this).attr('id');
	            	reptWin.destroy();
	            	$('#'+reptWinid+'').remove();
	            	$('#ACQALERT12').remove();
	            	eval("delete data"+"ACQALERT12");
	            	if('ACQALERT11' != "null"){
		            	eval("delete drillDownData"+"ACQALERT11"); 
		            }
		    }
	      }
	 }); 
}

$(document).ready(function(){
	$('#txtbusinessDate').datepick();
	var t = setTimeout(function () { callDataTable();}, 100);
	$(window).resize( function () {
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
		if(buildScheduleDetailsDataT){
			if(buildScheduleDetailsDataT.length>0){
				buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
				var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
			}
		}
       });
		if(document.getElementById('frmAdfSchedules')){
			if($("#frmAdfSchedules").length>0 && $('#txtAutoRefreshMain').val() == 'Y'){
				setTimeout("doRefreshMainPage()",parseInt(1000*refreshMainPageRate));	
			}
		}
		var autoRef = '<%=autoRefresh%>';
		if(autoRef == 'N'){
			$('#imgRefStopMain').css('display','block');
			$('#imgRefStartMain').css('display','none');
		}else{
			$('#imgRefStopMain').css('display','none');
			$('#imgRefStartMain').css('display','block');
		}
});
function doRefreshMainPage(){
	if(document.getElementById("west-panel").style.display == "none"){
	}else{
		stopRefresh();
	}
	if(document.getElementById('frmAdfSchedules')){
		if($("#frmAdfSchedules").length>0 && $('#txtAutoRefreshMain').val() == 'Y'){
				fnSubmitForm("clearAdfSchedule.html","frmAdfSchedules");	
		}
	}
}
function fnStartStopRefreshMain(){
	if($('#txtAutoRefreshMain').val() == 'Y'){
		 $('#txtAutoRefreshMain').val('N');
		 $('#imgRefStartMain').css('display','none');
		 $('#imgRefStopMain').css('display','block');
	 }else{
		 $('#txtAutoRefreshMain').val('Y');
		 $('#imgRefStartMain').css('display','block');
		 $('#imgRefStopMain').css('display','none');
		 setTimeout("doRefreshMainPage()",parseInt(1000*refreshMainPageRate));
	 }
}
function stopRefresh(){
	$('#txtAutoRefreshMain').val('N');
	$('#imgRefStartMain').css('display','none');
	$('#imgRefStopMain').css('display','block');
}
</script>
<form method="POST" name="frmAdfSchedules" id="frmAdfSchedules">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=adfSchedulesVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=adfSchedulesVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=adfSchedulesVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" id="htxtoffset" value="<%=intRecCount%>">
	<input type="hidden" id="txtCronStatus" name="cronStatus" value="<%=adfSchedulesVb.getCronStatus()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="currentPage" id="txtCurrentPageTmp" value="<%=adfSchedulesVb.getCurrentPage() %>"/>
	
	<input type="hidden" name="cronCount" id="txtCronCount" value="<%=adfSchedulesVb.getCronCount() %>"/>
	<input type="hidden" name="cronName" id="txtCronNameDelimited" value="<%=adfSchedulesVb.getCronName() %>"/>
	<input type="hidden" name="checkedCron" id="txtCheckedCron" value=""/>
	
	<input type="hidden" id="txtBuildNoLog" name="txtBuildNoLog"/>
	<input type="hidden" id="txtBuildNameLog" name="txtBuildNameLog"/>
	<input type="hidden" id="txtNodeLog" name="txtNodeLog"/>
	<input type="hidden" id="txtScheduleTime" name="txtScheduleTime"/>
	<input type="hidden" id="txtStartCronNode" name="startCronNode" value="<%=adfSchedulesVb.getStartCronNode()%>"/>
	<input type="hidden" name="reInitiateOperation" id="txtReInitiateOperation" />
	<input type="hidden" name="reInitiateStatus" id="txtReInitiateStatus" />
	<input type="hidden" name="feedDate" id="htxtFeedDate" />
	<input type="hidden" name="updateAllAvailableTemplateStatus" id="txtUpdateAllAvailableTemplateStatus" />
	<input type="hidden"  id="hiddtxtDDExport" />
	<input type="hidden"  id="hiddtxtErrorCodeR"/>
	<input type="hidden"  id="hiddtxtErrorCodeR"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<input type="hidden" name="autoRefreshMain" id="txtAutoRefreshMain" value="<%=autoRefresh%>"/>
	<div id="popupDivs"></div>	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td nowrap><message:message code="adfNumber" /></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="adfNumber" style="width:183px;text-align: right;"
				maxlength="6" id="txtAdfNumber" value="<%=adfSchedulesVb.getAdfNumber()%>" onkeypress="return blockNonNumbers(this, event, false, false);">
			</td>
			<td nowrap><message:message code="country" /></td>
			<td>
			 <input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 182px;text-transform: uppercase"
				maxlength="2" id="txtCountry" value="<%=adfSchedulesVb.getCountry()%>"  
				onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="resources/themes/images/nav_screen_23.png" id='imgCountry' class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
		    </td>
			<td nowrap><message:message code="leBook" /></td>
			<td>
				<%-- <input class=" x-form-text x-form-field" type="hidden"  autocomplete="off" name="country" style="text-transform: uppercase"
					maxlength="2" id="txtCountry" value="<%=adfSchedulesVb.getCountry()%>"  
					onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" onBlur="fnEnterOnlyAlpha(event, this);"> --%>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width:182px;"
					maxlength="3" id="txtLeBook" value="<%=adfSchedulesVb.getLeBook()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" 
					onkeypress="return fnEnterAlphaNumber(event, this);">
					<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td nowrap style="width: 6%;">Auto Refresh</td>
			<td nowrap>
			<img src="images/subforApproval.png" title="click to Stop Auto-Refresh" style="display: none;" id="imgRefStartMain" class="magimg" onclick="fnStartStopRefreshMain();" />
			<img src="images/inComplete.gif" title="click to Start Auto-Refresh" style="display: block;" id="imgRefStopMain" class="magimg" onclick="fnStartStopRefreshMain();" />
			</td>
		</tr>
		<tr>
			<td nowrap><message:message code="acquisitionProcessType" /></td>
			<td id="tdID">
				<select class='chosen-select' name="acquisitionProcessType" id="lstAcquisitionProcessType" style="width: 190px;">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < acquisitionProcessTypeAC.size(); Ctr++) {
					      vObjAlphaTab = (AlphaSubTabVb) acquisitionProcessTypeAC.get(Ctr);
						  if (adfSchedulesVb.getAcquisitionProcessType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
				</select>
			</td>
			<td nowrap><message:message code="businessDate" /></td>
			<td id="tdID">
			<input class="x-form-text x-form-field" type="text" autocomplete="off" style="width:183px;background-color:white" value="<%=adfSchedulesVb.getBusinessDate()!=null?adfSchedulesVb.getBusinessDate():""%>" name="businessDate" id="txtbusinessDate" maxlength="10">
		   </td>
		   <td nowrap id="tdID"><message:message code="categoryType" /></td>
			<td id="tdID">
				<select class='chosen-select' name="categoryType" id="lstCategoryType" style="width: 190px;">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < categoryTypeAC.size(); Ctr++) {
					      vObjAlphaTab = (AlphaSubTabVb) categoryTypeAC.get(Ctr);
						  if (adfSchedulesVb.getCategoryType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="adfName" /></td>
			<td id="tdID">
				<select class='chosen-select' name="majorBuild" id="txtMajorBuild" size=1 style="width: 190px;">
					<option selected='selected' value="-1"><message:message code="select" /></option>
			         <% for(AdfSchedulesDetailsVb adfSchedulesDetailsVb: majorBuildAC){
						if (adfSchedulesVb.getMajorBuild().equalsIgnoreCase(adfSchedulesDetailsVb.getAssociatedBuild())){%>
						<option Selected value = "<%=adfSchedulesDetailsVb.getAssociatedBuild()%>" ><%=adfSchedulesDetailsVb.getAssociatedBuild().trim()%></option>
					<%}else{%>
						<option value = "<%=adfSchedulesDetailsVb.getAssociatedBuild()%>" >  <%=adfSchedulesDetailsVb.getAssociatedBuild().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="frequencyprocess" /></td>
			<td id="tdID">
				<select class='chosen-select' name="frequencyProcess" id="lstFrequencyProcess" style="width:190px;">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < frequencyProcessAC.size(); Ctr++) {
					      vObjAlphaTab = (AlphaSubTabVb) frequencyProcessAC.get(Ctr);
						  if (adfSchedulesVb.getFrequencyProcess().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="status" /></td>
			<td id="tdID">
				<select class='chosen-select' name="adfScheduleStatus" id="lstAdfScheduleStatus" style="width: 190px;">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < adfScheduleStatusAC.size(); Ctr++) {
					      vObjAlphaTab = (AlphaSubTabVb) adfScheduleStatusAC.get(Ctr);
						  if (adfSchedulesVb.getAdfScheduleStatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
				</select>
			</td>
		</tr>
		</table>
		<div style="width: 100%;">
		<table cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td id="tdID" style="width: 150px;">ADF/Non-ADF Engine</td>
			<%if(adfSchedulesVb.getCronStatus().length()>0){ %>
				<%if(adfSchedulesVb.getCronStatus().contains(",")){
					String cronStatusArr[]=adfSchedulesVb.getCronStatus().split(",");
					String cronNameArr[]=adfSchedulesVb.getCronName().split(",");
					for(int i=0;i<cronStatusArr.length;i++){%>
						<%if(i==0){%>
							<td id="tdID" valign="top" style="padding-right: 10px;padding-left: 10px;">
						 <%}else{ %>
						 	<td id="tdID" valign="top" style="padding-right: 10px;">
						 <%} %>
						<div id="tdTest"> <label><%=cronNameArr[i]%> </label> -  <%-- <input style="vertical-align:middle;margin:0px 0px 0px 10px" type="checkbox" onClick="checkBoxDisableNo(this);" <%if(cronStatusArr[i].indexOf("STOPPED") >-1){ %>  <%}else{%>disabled="true"<%}%> onChange="checkBoxDisableNo(this);disableOtherCheckBox(this);" name="<%=cronNameArr[i]%>" id="chkNode<%=i+1%>" > --%> 
						<%if(cronStatusArr[i].indexOf("STOPPED") >-1){ %>
								<label style="color: Red;" id="buildCron"><message:message code="stopped" /></label>
							<%}else if(cronStatusArr[i].indexOf("STOPPING") >-1){%>
								<label style="color: #FF8000;" id="buildCron"><message:message code="stopping" /></label>
							<%}else if(cronStatusArr[i].indexOf("RUNNING") >-1){%>
								<label style="color: green;" id="buildCron"><message:message code="running" /></label>
							<%}else if(cronStatusArr[i].indexOf("NOT RESPONDING") >-1){%>
								<label style="color: #5F04B4;" id="buildCron"><message:message code="notResponding" /></label>
							<%}%>
						</div>
						</td> 
				<%}}else{%>  
					<td id="tdID">
					<%=adfSchedulesVb.getCronName()%> - <%-- <input type="checkbox" onClick="checkBoxDisableNo(this);" <%if(adfSchedulesVb.getCronStatus().indexOf("STOPPED") >-1){ %>  <%}else{%>disabled="true"<%}%> onChange="checkBoxDisableNo(this);disableOtherCheckBox(this);" name="<%=adfSchedulesVb.getCronName()%>" id="chkNode1"> --%>
					<%if(adfSchedulesVb.getCronStatus().indexOf("STOPPED") >-1){ %>
							<label style="color: Red;" id="buildCron"><message:message code="stopped" /></label>
						<%}else if(adfSchedulesVb.getCronStatus().indexOf("STOPPING") >-1){%>
							<label style="color: #FF8000;" id="buildCron"><message:message code="stopping" /></label>
						<%}else if(adfSchedulesVb.getCronStatus().indexOf("RUNNING") >-1){%>
							<label style="color: green;" id="buildCron"><message:message code="running" /></label>
						<%}else if(adfSchedulesVb.getCronStatus().indexOf("NOT RESPONDING") >-1){%>
							<label style="color: #5F04B4;" id="buildCron"><message:message code="notResponding" /></label>
						<%}%>
					</td>  
				<%}%>
			<%}%>
		</tr>	
	</table>
	</div>
	
	<table class="display" id="gridtableID" style="widht:120%">
		<thead>
			<tr>
				<th style="width: 2%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
		        <th style="width: 2%" class="ui-state-default" nowrap><message:message code="aDF" /></th>
		        <th style="width: 3%" class="ui-state-default" nowrap><message:message code="node" /></th>
		        <th style="width: 3%" class="ui-state-default" nowrap><message:message code="submitter" /></th>
		        <th style="width: 3%" class="ui-state-default" nowrap><message:message code="country" /></th>
		        <th style="width: 3%" class="ui-state-default" nowrap><message:message code="leBook" /></th> 
		        <th style="width: 19%" class="ui-state-default" nowrap><message:message code="adfName" /></th>
		        <th style="width: 19%" class="ui-state-default" nowrap><message:message code="adfType" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="starttime" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="businessDate" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="feedDate" /></th>
		        <th style="width: 20%" class="ui-state-default" nowrap><message:message code="status" /></th>
		        <th style="width: 3%" class="ui-state-default" nowrap><message:message code="details" /></th>
		        <th style="width: 3%" class="ui-state-default" nowrap><message:message code="logs" /></th>
		        <th style="width: 3%" class="ui-state-default" nowrap>Report</th>
          	</tr>
		</thead>
		<tbody></tbody>
	</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && intRecCount > 0 ){%>
	document.frmAdfSchedules.htxtoffset.value = <%=intRecCount%>
	<%int intidx = 0;
	for(AdfSchedulesVb adfSchedulesTempVb : adfSchedulesList){
	String coutnryLeBook = adfSchedulesTempVb.getCountry()+""+adfSchedulesTempVb.getLeBook();
	%>
			addControls(<%=intidx%>, '<%=adfSchedulesTempVb.getAdfScheduleStatus()%>', '<%=adfSchedulesTempVb.getEodModifyFlag()%>');
         	document.getElementById("txtAdfNo" + <%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getAdfNumber()%>";
			document.getElementById("txtLeBook"+<%=intidx%>).innerHTML = "<%=ValidationUtil.isValid(adfSchedulesTempVb.getLeBook())?adfSchedulesTempVb.getLeBook().contains("-")?(adfSchedulesTempVb.getLeBook().indexOf("-")==adfSchedulesTempVb.getLeBook().lastIndexOf("-"))?adfSchedulesTempVb.getLeBook():adfSchedulesTempVb.getLeBook().substring((adfSchedulesTempVb.getLeBook().indexOf("-")+2), adfSchedulesTempVb.getLeBook().length()):adfSchedulesTempVb.getLeBook():""%>";
			document.getElementById("txtCountry"+<%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getCountry()%>";
			document.getElementById("txtLeBookwthCountry"+<%=intidx%>).innerHTML = "<%=coutnryLeBook%>";
			document.getElementById("txtDisplayLeBook"+<%=intidx%>).innerHTML = "<%=ValidationUtil.isValid(adfSchedulesTempVb.getLeBook())?adfSchedulesTempVb.getLeBook().contains("-")?(adfSchedulesTempVb.getLeBook().indexOf("-")==adfSchedulesTempVb.getLeBook().lastIndexOf("-"))?adfSchedulesTempVb.getLeBook():adfSchedulesTempVb.getLeBook().substring((adfSchedulesTempVb.getLeBook().indexOf("-")+2), 7):adfSchedulesTempVb.getLeBook():""%>";
			document.getElementById("txtNode"+<%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getNode()%>";
			document.getElementById("htxtADFType"+<%=intidx%>).value = "<%=adfSchedulesTempVb.getAdfType()%>";
			document.getElementById("txtADFType"+<%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getAdfType()%>";
			document.getElementById("txtBusinessDate" + <%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getBusinessDate()%>";
			document.getElementById("txtFeedDate" + <%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getFeedDate()%>";
         	document.getElementById("txtMajorBuild" + <%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getMajorBuild()%>";
         	document.getElementById("htxtFrequencyProcess" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getFrequencyProcess()%>";
         	document.getElementById("txtScheduleDate" + <%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getStartTime()%>";
         	document.getElementById("txtSubmitterId" + <%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getSubmitterId()%>";
         	document.getElementById("lstAdfScheduleStatus" + <%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getAdfScheduleStatus()%>";
         	document.getElementById("hlstAdfCustomStatus" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getAdfCustomStatus()%>";
         	document.getElementById("lstAdfCustomStatus" + <%=intidx%>).innerHTML = "<%=adfSchedulesTempVb.getAdfCustomStatus()%>";
         	document.getElementById("htxtAdfScheduleStatus" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getAdfScheduleStatus()%>";
         	document.getElementById("htxtSupportContact" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getSupportContact()%>";
         	document.getElementById("htxtNotify" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getNotify()%>";
         	document.getElementById("htxtParallelProcsCount" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getParallelProcsCount()%>";
         	document.getElementById("htxtStartTime" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getStartTime()%>";
         	document.getElementById("htxtEndTime" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getEndTime()%>";
         	document.getElementById("htxtDuration" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getDuration()%>";
         	document.getElementById("htxtDateCreation" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getDateCreation()%>";
         	document.getElementById("htxtDateLastModified" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getDateLastModified()%>";
         	document.getElementById("htxtRecurringFrequency" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getRecurringFrequency()%>";
         	document.getElementById("htxtAdfNo" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getAdfNumber()%>";
			document.getElementById("htxtCountry"+<%=intidx%>).value = "<%=adfSchedulesTempVb.getCountry()%>";
			document.getElementById("htxtLeBook"+<%=intidx%>).value = "<%=adfSchedulesTempVb.getLeBook()%>";
         	document.getElementById("htxtMajorBuild" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getMajorBuild()%>";
         	document.getElementById("htxtScheduleDate" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getScheduledDate()%>";
         	document.getElementById("htxtSubmitterId" + <%=intidx%>).value = "<%=adfSchedulesTempVb.getSubmitterId()%>";
         	document.getElementById("htxtNode"+<%=intidx%>).value = "<%=adfSchedulesTempVb.getNode()%>";
         	document.getElementById("htxtEodModifyFlag"+<%=intidx%>).value = "<%=adfSchedulesTempVb.getEodModifyFlag()%>";
         	document.getElementById("htxtAcquisitionProcessType"+<%=intidx%>).value = "<%=adfSchedulesTempVb.getAcquisitionProcessType()%>";
         	document.getElementById("htxtBusinessDate"+<%=intidx%>).value = "<%=adfSchedulesTempVb.getBusinessDate()%>";
         	document.getElementById("htxtFeedDate"+<%=intidx%>).value = "<%=adfSchedulesTempVb.getFeedDate()%>";
         	document.getElementById("htxtLogStartTime"+<%=intidx%>).value = "<%=adfSchedulesTempVb.getLogStartTime()%>";
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile,<%=intRecCount%>);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
fnUpdateRestrication();
</script>
<div width="100%" id="divMakerVerifier">
<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
	   	<tr>
	    	<td width="100%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
	     		<message:message code="displayingRecords" /> : <%=displayMessage%>
	    	</td>
	    	<%-- <%if(index > 1){%>
	    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
	    			<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
	    		</td>
	    	<%}else{%>
	    		<td width="100" class="rgt" style="visibility:visible;" >
	    			<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
	    		</td>
	    	<%}if ((index * pageSize) < totalRows){%>
	    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
	    			<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
	    		</td>
	    	<%}else{%>
	    		<td width="100" class="left" style="visibility:visible;" >
	    			<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
	    		</td>
	    	<%} --%>
	    	<%if (intRecCount > intDisplaySize)
			intRecCount = intDisplaySize ;%>
	   </tr>
 </table>
<%}%>
</div>
</form>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=adfSchedulesVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmAdfSchedules.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		</script>
<%}}%>

	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="mrlTolerance" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	<div id="lightcontent" class="white_overlaycontent">
		<div class="wowwindow-controlbar">
			<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
			<span class="wowwindow-title"><message:message code="mrlTolerance" />&nbsp;&nbsp; <message:message code="query" /></span>
		</div>
		<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontent" class="black_overlaycontent"></div>
	
	<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #006599 !important;left: 3%;top:5%;width:95%;margin:auto !important;">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
				style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
				class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"></span>
		</div>
		<div class="slidingDivSelection"
			style="display: block; background-color: #000; height: 500px; width: 560px;padding-bottom:0px !important;">
		</div>
	</div>
	<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
	
	
	
	<div id="lightcontentreviewAlert" class="white_overlaycontentreviewAlert" style="z-index: 999 !important;">
	  <div class="wowwindow-controlbar">
	   <div onclick="lightclosereviewAlert();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
	   <span class="wowwindow-title"><message:message code="alertSmsForBusinessDate" /></span>
	  </div>
	  <div class="slidingDivreviewAlert" style="display: block;background-color:#000;height:500px;width:560px;">
	  </div>
	 </div>
	 <div id="fadecontentreviewAlert" class="black_overlaycontentreviewAlert"></div>
<%if (queryPopupLength>2) { %>
	<script>
	if( sessionStorage.getItem("popup")!=''){
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';
		$("#lightcontent").html(sessionStorage.getItem("popup"));
		
		$(".slidingDiv").slideToggle();
	    $(this).toggleClass("expanded");
	    if(screen.height<=768){
	    	$('.white_overlaycontent').toggleClass("expand1");
	    }else{
	    	$('.white_overlaycontent').toggleClass("expand");
	    }
	}
	</script>
<%}%>

<script type="text/javascript">
    var config = {
      '.chosen-select'           : {},
      '.chosen-select-deselect'  : {allow_single_deselect:true},
      '.chosen-select-no-single' : {disable_search_threshold:10},
      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
      '.chosen-select-width'     : {width:"95%"}
    }
    for (var selector in config) {
      $(selector).chosen(config[selector]);
    }
  </script>
  
<style>
.row1Red{
  background-color:lightgreen;
  background-position: bottom;
  background-repeat:repeat-x;color: #000000; 
  font-family:Arial; 
  font-size: 10px !important; 
  height: 18px;
  font-weight: bold;
}
.row2Red{
  background-color:#ffffff;  
  background-position: bottom;
  background-repeat:repeat-x;color: #000000; 
  font-family:Arial; 
  font-size: 10px !important; 
  height: 18px;
  color:#196619;
}
td {
  vertical-align: middle;
}
#frmAdfSchedules .ui-state-default {
	border:1px solid #50B1FE;
	font-weight:bold;
	color:#fff;
	background:url('../images/arrow_bottom.png') no-repeat center;
}
#frmAdfSchedulesAdd .ui-state-default{
	border:1px solid #50B1FE;
	font-weight:bold;
	color:#fff;
	background:linear-gradient(rgba(99, 158, 189, 1), #004E78) repeat scroll 0% 0% transparent;
}
#frmAdfScheduleDetails .ui-state-default{
	border:1px solid #50B1FE;
	font-weight:bold;
	color:#fff;
	background:linear-gradient(rgba(99, 158, 189, 1), #004E78) repeat scroll 0% 0% transparent;
}
#mag_winpopup .ui-state-default{
	border:1px solid #50B1FE !important;
	font-weight:bold;
	color:#fff;
	background:linear-gradient(rgba(99, 158, 189, 1), #004E78) repeat scroll 0% 0% transparent; 
}
#frmAdfSchedules #lightcontentSelection{
	z-index:26;
}
.dataTables_scrollHeadInner{
	background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#639EBD', endColorstr='#004E78');
	color:#ffffff;
}
#lightcontentreviewAlert{
   background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 5%;
    z-index: 27;
}
 </style>