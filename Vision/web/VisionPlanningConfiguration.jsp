<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp"%>
<%@include file="MagnifierFunction.jsp"%>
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
<%@page import="com.vision.vb.BudgetForecastVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script src="js/jquery-ui.js"></script>
<script src="js/jquery.fancytree-all.js"></script>
<link href="css/ui.fancytree.css" rel="stylesheet"></link>
<script type="text/javascript" src="js/popBox1.3.0.js"></script>
<%	/* JSP Variables Initialisation */
	int intRecCount  = 0;
	String actionType = "Clear";
	Boolean errorLable = false; 
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	int pageSize = 10;
  	int vpRecordCount = 0;
  	 AlphaSubTabVb alphaTabVb=null;
  	HttpSession httpses = request.getSession();
  	ArrayList<PlanningTabsVb> planningTabsAC = null;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	VisionPlanningConfigurationVb visionPlanningConfigurationVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	PlanningLinesVb selectPlanningLineVb = null;
	PlanningOucVb tmpPlanningOucVb = null;
	PlanningTabsVb planningTabTempVb = null;
	BudgetForecastVb tempBFVb = null;
	ArrayList budgetForecastAC = null;
	ArrayList statusArrayC1 = null;
	ArrayList recordIArrayC1 = null;
	ArrayList dataSourceArrayC = null;
	ArrayList monthArrayC = null;
	ArrayList<AlphaSubTabVb> startYearAC = new ArrayList();
	ArrayList endYearAC = new ArrayList();
	String stYear="";
	ArrayList<NumSubTabVb> templateArrayC = null;
	ArrayList statusAC = null;
	ArrayList recordAC = null;
	ArrayList balTypeArrayC = null;
	ArrayList oucTypeArrayC = null;
	ArrayList mrlAttrLevelArrayC = null;
	int intBalPopRecCount =0;
	int intOucPopRecCount =0;
	int intMrlPopRecCount =0;
	int intPopDisplaySize= 11;
	int queryPopupLength = -1;
	StringBuffer htmlData = new StringBuffer();
    htmlData.append("[");
	int idex = 1 ;
	String[] OucTypesValDetails = new String[1000];
	int id=0;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusArrayC1 = (ArrayList) list.get(0);
			recordIArrayC1 = (ArrayList) list.get(1);
			dataSourceArrayC = (ArrayList) list.get(2);
			monthArrayC = (ArrayList) list.get(3);
			stYear = (String) list.get(4);
			templateArrayC = (ArrayList) list.get(6);
			statusAC = (ArrayList) list.get(9);
			recordAC = (ArrayList) list.get(10);
			mrlAttrLevelArrayC = (ArrayList) list.get(5);
			intMrlPopRecCount = mrlAttrLevelArrayC.size();
	     	balTypeArrayC = (ArrayList) list.get(7);
			intBalPopRecCount = balTypeArrayC.size();
			oucTypeArrayC = (ArrayList) list.get(8);
			intOucPopRecCount = oucTypeArrayC.size();
		    budgetForecastAC = (ArrayList) list.get(12);
		 	for (int i= Integer.parseInt(stYear); i < Integer.parseInt(stYear)+5;i++){
				vObjAlphaTab = new AlphaSubTabVb();
				vObjAlphaTab.setDescription(i+"");
				vObjAlphaTab.setAlphaSubTab(i+"");
				startYearAC.add(vObjAlphaTab);
				endYearAC.add(vObjAlphaTab);
			}
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		visionPlanningConfigurationVb = new VisionPlanningConfigurationVb();
		planningTabsAC = new ArrayList();
		PlanningTabsVb planningTabsVb= new PlanningTabsVb();
		planningTabsAC.add(planningTabsVb);
		visionPlanningConfigurationVb.setPlanningTabsList(planningTabsAC);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		visionPlanningConfigurationVb = (VisionPlanningConfigurationVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){ 
			strSeverity = "S";
			planningTabsAC = (ArrayList)visionPlanningConfigurationVb.getPlanningTabsList();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = planningTabsAC.size();
		  for(PlanningOucVb planOucVb: visionPlanningConfigurationVb.getPlanningOucList()){
			   OucTypesValDetails[id]=planOucVb.getVisionOuc();
			   id++;   
		  }
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if(exceptionCode.getErrorCode() != 1){
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));
		}else{
			strSeverity = "S";
		}
		visionPlanningConfigurationVb = (VisionPlanningConfigurationVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		ArrayList listTmp = (ArrayList)exceptionCode.getRequest();
		if(listTmp != null){
			planningTabsAC = (ArrayList)listTmp.get(0); 
		}
		if(planningTabsAC != null){
			intRecCount = planningTabsAC.size();
		}
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = visionPlanningConfigurationVb.getTotalRows();
	int index = (visionPlanningConfigurationVb.getCurrentPage()==0 ? 1: visionPlanningConfigurationVb.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > visionPlanningConfigurationVb.getTotalRows() ? visionPlanningConfigurationVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ visionPlanningConfigurationVb.getTotalRows();
%>
<%!   
 private StringBuffer constructTreeData(List<BudgetForecastVb> vObjects, StringBuffer htmlData, int idex,String[] OucTypesValDetails){
	 int parentcnt = 1;
	 for (int Ctr = 0; Ctr < vObjects.size(); Ctr++){
	  BudgetForecastVb dataObject = (BudgetForecastVb) vObjects.get(Ctr);
	     if (dataObject.getChildren() != null && dataObject.getChildren().size() > 0){
			   htmlData.append("{"+"title"+"").append(":\""+dataObject.getField2()+"\",").append(""+"folder"+":").append("true");
			   htmlData.append(",");
			   htmlData.append("\n");
			   htmlData.append("children"+":").append("[");
			   htmlData.append("\n");
			   constructTreeData(dataObject.getChildren(),htmlData, idex++,OucTypesValDetails);
			   htmlData.append("]}");
		     if(Ctr != vObjects.size()-1){
		    	   htmlData.append(",");
		     }
	     }else{
	      String alloucTypes  = "";
	      String[] OucFieldValDetails = new String[100];
	            alloucTypes=dataObject.getField2();
	            OucFieldValDetails = alloucTypes.split(" -");
	            String oucVal=OucFieldValDetails[0];
			    if(Arrays.asList(OucTypesValDetails).contains(oucVal)==true){
			        htmlData.append("{"+"title"+"").append(":\""+dataObject.getField2()+"\",").append(""+"folder"+":").append("false").append(",").append(""+"selected"+":").append("true");
			    }else{
			       htmlData.append("{"+"title"+"").append(":\""+dataObject.getField2()+"\",").append(""+"folder"+":").append("false");
			    }
	      	htmlData.append("}");
	      if(Ctr != vObjects.size()-1 ){htmlData.append(",");}
	      	parentcnt++;
	     }
	  idex++;
	 }
 return htmlData;
}
%>

<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
<%StringBuffer result= constructTreeData(budgetForecastAC, htmlData, idex,OucTypesValDetails); 
 result = result.append("];");
%>
var treeData=<%=result%>;
var dbStatus = '<%=visionPlanningConfigurationVb.getDbStatus()%>';
status = <%=visionPlanningConfigurationVb.getVpStatus()%>;
oldStatus = dbStatus;
dynamicRowsSize = '<%=planningTabsAC.size()%>';
revEnable = <%=visionPlanningConfigurationVb.isReviewEnable()%>;
screenVerificationReqd = '<%=visionPlanningConfigurationVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
isPlanningProfile=true;

countofUnAuthLines = <%=visionPlanningConfigurationVb.getCountOfUnauthorizedLine()%>;
countofUnAuthOuc = <%=visionPlanningConfigurationVb.getCountOfUnauthorizedOuc()%>;
countofUnAuthTab = <%=visionPlanningConfigurationVb.getCountOfUnauthorizedTabs()%>;



recordMaker = '<%=visionPlanningConfigurationVb.getMaker()%>';
recordIndicator = '<%=visionPlanningConfigurationVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>'; 
var intInitIndex = <%if(planningTabsAC.size()<=0){%>0<%}else{%><%=planningTabsAC.size() > intDisplaySize ? intDisplaySize : planningTabsAC.size()-1 %><%}%>;


function disableKeyFields(disableValue){
	document.frmVisionPlanningConfiguration.txtYear.disabled = disableValue;
	document.frmVisionPlanningConfiguration.lstDataSource.disabled = disableValue;
	$('#lstDataSource').trigger("liszt:updated");
	document.frmVisionPlanningConfiguration.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	var cnt = document.frmVisionPlanningConfiguration.htxtoffset.value;
	for( i=0;i< cnt; i++){
		if(document.getElementById("txtTabSeq"+i).value != "")
			document.getElementById("txtTabSeq"+i).disabled = disableValue;
		if(document.getElementById("lstRecordIndicator"+i).value != ""){
			document.getElementById("lstRecordIndicator"+i).disabled = disableValue;
			$('#lstRecordIndicator'+i).trigger("liszt:updated");
		}
	}
} 

function fnValidYear(){
    var yr=document.getElementById("txtYear").value;
  	if(yr.length!=4){
	  showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalidYear' javaScriptEscape='true' />", "error", '');
		return false;
	}
  	if(parseInt("txtYear") < 1900 || parseInt("txtYear") > 2100){
	  showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertYearrangemustbebetween1900and2100' javaScriptEscape='true' />", "error", '');	
		return false;
	}
	var assignedRoleId = new Array();
    $('#lstStartYear option').each(function(){
            assignedRoleId.push(this.value);
    });
    var tmpYear = assignedRoleId.indexOf(document.getElementById("txtYear").value);
	if(tmpYear == '-1'){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertYearmustbeequaltoStartYearorEndYearorBoth' javaScriptEscape='true' />", "error", '');
		return false;	
	}
	return true;
}
function fnSubmitPP(){
	 disableKeyFields(false);
	 enableFormItems(false);
	 sessionStorage.removeItem("popup");
	 var output=document.getElementById('lightcontent').innerHTML;
	 sessionStorage.setItem("popup",output);
	 document.frmVisionPlanningConfiguration.txtMainPageTotalRows.value = 0;
	 document.frmVisionPlanningConfiguration.txtMainPageInternalStatus.value = 0;
	 fnSubmitFormPlanning("queryVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	document.getElementById("divMakerVerifier1").style.display='none';
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
	fnSetProfile('<%=visionPlanningConfigurationVb.getRecordIndicator() == -1 ? 0 : visionPlanningConfigurationVb.getRecordIndicator()%>','Copy','<%=visionPlanningConfigurationVb.isVerificationRequired()%>','<%=visionPlanningConfigurationVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	var intCount = document.frmVisionPlanningConfiguration.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		document.getElementById("txtMaker" +intidx).innerHTML = "";
		document.getElementById("txtVerifier" +intidx).innerHTML = "";
	}
	$('#gridtableID > tbody > tr').each(function(i){
		var name=$(this).find('td > a').attr('name');
		if(name===undefined){
		}else{
			$(this).find('td > a').removeAttr('onClick');
			$(this).find('td > a').removeAttr('href');
			$(this).find('td > a').css('color','gray');
		}
		});
}

function fnValidStartEndYrMnth(){
     if(document.getElementById('lstStartYear').value > document.getElementById('lstEndYear').value){
  	   showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEndYearshouldnotbelesserthanStartYear' javaScriptEscape='true' />", "error", 'lstEndYear');
	   return false;
     }
     if(document.getElementById('lstStartYear').value == document.getElementById('lstEndYear').value){
  	    if(document.getElementById('lstStartMonth').value > document.getElementById('lstEndMonth').value){
  		   showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertStartYearandEndYearareequal,StartMonthshouldbelesserthanEndMonth' javaScriptEscape='true' />", "error", 'lstEndYear');
 		   return false;
        }else if(document.getElementById('lstStartMonth').value == document.getElementById('lstEndMonth').value){
  		   showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertStartYearandEndYearareequal,EndMonthshouldbegreaterthanStartMonth' javaScriptEscape='true' />", "error", 'lstEndYear');
 		   return false;
      	}
     }
     var startYear=parseInt(document.getElementById('lstStartYear').value);
     var endYear=parseInt(document.getElementById('lstEndYear').value);
     var startMonth=parseInt(document.getElementById('lstStartMonth').value);
     var endMonth=parseInt(document.getElementById('lstEndMonth').value);
     if((endYear-startYear)>1){
  	   showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertStarYearandEndYeardifferenceshouldbebetween1and2Years' javaScriptEscape='true' />", "error", '');
	   return false;
     }
      if(endYear != startYear && countOfMonths()>18){
  	    showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertStarMonthandEndMonthdifferenceshouldbebetween1and18Months' javaScriptEscape='true' />", "error", '');
		return false;
     }
     return true;
 }

function checkIfArrayIsUnique(myArray){
    for(var i = 0; i < myArray.length; i++){
       if (myArray.indexOf(myArray[i]) !== myArray.lastIndexOf(myArray[i])) { 
            return false; 
       } 
    } 
    return true;
}
function countOfMonths(){

    var years = document.getElementById('lstStartYear').value+","+document.getElementById('lstEndYear').value;
    var startMonth=parseInt(document.getElementById('lstStartMonth').value);
    var endMonth=parseInt(document.getElementById('lstEndMonth').value);
	var arry = years.split(",");
	var countMonths =0 ;
	for(var idx=0; idx<arry.length; idx++){
		if(idx==0)
			for(var i= startMonth; i<=12; i++)
				countMonths++;
		if(idx == 1)
			for(var cnt = 1; cnt<=endMonth; cnt++)
				countMonths++;			
	}
	return countMonths;
}
function fnValidate(operation){

	if(!stringHasValue(document.getElementById('txtYear').value)){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertYear' javaScriptEscape='true' />", "error", 'txtYear');
		return false;	
	}
	if(fnValidYear() == false){
		return false;
	}
	if (document.getElementById('lstDataSource').value =='-1'){
		showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForDataSource' javaScriptEscape='true' />", "error", 'lstDataSource');
		return false;
	}
	if (document.getElementById('lstStartYear').value =='-1'){
		showAlert("<message:message code='startYear' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForStartYear' javaScriptEscape='true' />", "error", 'lstStartYear');
		return false;
	}
	if (document.getElementById('lstStartMonth').value =='-1'){
		showAlert("<message:message code='startMonth' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForStartMonth' javaScriptEscape='true' />", "error", 'lstStartMonth');
		return false;
	}
	if (document.getElementById('lstEndYear').value =='-1'){
		showAlert("<message:message code='endYear' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForEndYear' javaScriptEscape='true' />", "error", 'lstEndYear');
		return false;
	}
	if (document.getElementById('lstEndMonth').value =='-1'){
		showAlert("<message:message code='endMonth' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForEndMonth' javaScriptEscape='true' />", "error", 'lstEndMonth');
		return false;
	}
	if(fnValidStartEndYrMnth() == false){
		return false;
	}

	var flag = false;
	var intCount = document.frmVisionPlanningConfiguration.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx,operation)){return false;};
		}
	}
	if(operation == "Add"){	
	if(flag == false){
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertatleastonerow' javaScriptEscape='true' />",
		    type:"error"
		});
		return false;
	}
}
	if(operation == "Approve"){
		for (intidx=0 ; intidx < intCount ; intidx++){
			if(currentMaker == $('#txtMaker'+intidx).html()){
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertMakercannotapprovependingRecords' javaScriptEscape='true' />",
				    type:"error"
				});
				return false;
				}
		}
		if(!flag && document.getElementById("txtPendingRecordsCount").value>0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertApproveAllTheData' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejAppr(operation);
			        }
			    }
			});
			return;
		}
	}
	if(operation == "Reject"){
		if(!flag && document.getElementById("txtPendingRecordsCount").value>0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertRejectAllTheData' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejAppr(operation);
			        }
			    }
			});
			return;
		}
	}

	if(operation == "Delete"){
		if(!flag && document.getElementById("txtPendingRecordsCount").value>0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteAllTheData' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejAppr(operation);
			        }
			    }
			});
			return;
		}
	}
	
	return true;
}

function fnDoValidate(intidx,operation){

	var intCount = document.frmVisionPlanningConfiguration.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
		    flag = true;
        	if(!stringHasValue(document.getElementById('txtTabSeq'+intidx).value)){
         			showAlert("<message:message code='tabSeq' javaScriptEscape='true' />", "<message:message code='alertTabSeq' javaScriptEscape='true' />", "error", 'txtTabSeq'+ intidx);
         			return false;
         		}
         		if(!stringHasValue(document.getElementById('txtCaption'+ intidx).value)){
         			showAlert("<message:message code='caption' javaScriptEscape='true' />", "<message:message code='alertCaptionvisionplanning' javaScriptEscape='true' />", "error", 'txtCaption'+ intidx);
         			return false;
         		}
         		if (document.getElementById('txtTemplate'+ intidx).value =='-1'){
         			showAlert("<message:message code='template' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForTemplate' javaScriptEscape='true' />", "error", 'txtTemplate'+ intidx);
         			return false;
         		}
         		if($('#txtBalTypes'+ intidx).prop('checked') == false){
         			showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueforBalTypes' javaScriptEscape='true' />", "error",'txtBalTypes'+ intidx);
         			return false;
         		}
         		if($('#txtOUCType'+ intidx).prop('checked') == false){
         			showAlert("<message:message code='oucType' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueforOUCType' javaScriptEscape='true' />", "error",'txtOUCType'+ intidx);
         			return false;
         		}
         		if($('#txtMRLLines'+ intidx).prop('checked') == false){
         			showAlert("<message:message code='mRLLines' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueforMRLLines' javaScriptEscape='true' />", "error",'txtMRLLines'+ intidx);
         			 return false;
         		}	
         		if (document.getElementById('txtStatus'+ intidx).value =='-1'){
         			document.getElementById('txtStatus'+ intidx).value = 0;
         			$('#txtStatus').trigger("liszt:updated");
         		}
    			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'txtStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
	   }

		   if(operation=="newadd"){
				if(!stringHasValue(document.getElementById('txtTabSeq'+intidx).value)){
         			showAlert("<message:message code='tabSeq' javaScriptEscape='true' />", "<message:message code='alertTabSeq' javaScriptEscape='true' />", "error", 'txtTabSeq'+ intidx);
         			return false;
         		}
         		if(!stringHasValue(document.getElementById('txtCaption'+ intidx).value)){
         			showAlert("<message:message code='caption' javaScriptEscape='true' />", "<message:message code='alertCaptionvisionplanning' javaScriptEscape='true' />", "error", 'txtCaption'+ intidx);
         			return false;
         		}
         		if (document.getElementById('txtTemplate'+ intidx).value =='-1'){
         			showAlert("<message:message code='template' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForTemplate' javaScriptEscape='true' />", "error", 'txtTemplate'+ intidx);
         			return false;
         		}
         		if($('#txtBalTypes'+ intidx).prop('checked') == false){
         			showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueforBalTypes' javaScriptEscape='true' />", "error",'txtBalTypes'+ intidx);
         			return false;
         		}
         		if($('#txtOUCType'+ intidx).prop('checked') == false){
         			showAlert("<message:message code='oucType' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueforOUCType' javaScriptEscape='true' />", "error",'txtOUCType'+ intidx);
         			return false;
         		}
         		if($('#txtMRLLines'+ intidx).prop('checked') == false){
         			showAlert("<message:message code='mRLLines' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueforMRLLines' javaScriptEscape='true' />", "error",'txtMRLLines'+ intidx);
         			 return false;
         		}
        		if (document.getElementById('txtStatus'+ intidx).value =='-1'){
         			document.getElementById('txtStatus'+ intidx).value = 0;
         			$('#txtStatus').trigger("liszt:updated");
         		}
    			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'txtStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
  }
	    if(document.getElementById('lstStatus').value =='-1'){
			document.getElementById('lstStatus').value = '0';
		}
	   		 var myArray = new Array();
    	     $('#gridtableID > tbody > tr').each(function(){
        	     if( ($(this).find('td:eq(1) > input[type=text]').val()=="") || ($(this).find('td:eq(1) > input[type=text]').val()===undefined) ){
        	     }else{
        	    	 myArray.push($(this).find('td:eq(1) > input[type=text]').val());
        	     }
    	     });
    	    for (var i = 0;i<myArray.length;i++){
  	          if (myArray.indexOf(myArray[i]) !== myArray.lastIndexOf(myArray[i])) { 
  	  			  showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alerttabSeqAlreadyPresent' javaScriptEscape='true' />", "error", '');
  	              return false; 
  	          } 
    	    } 
	 }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitFormPlanning("addVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
 	}
}
function fnModify(){
 if(fnValidate('Modify')){
	fnSubmitFormPlanning("modifyVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
  }
}

function fnDelete(){
  if(fnValidate('Delete')){
		fnSubmitFormPlanning("deleteVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
  }
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitFormPlanning("approveVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
	}
}
function validate(){
	if(fnValidate('Validate')){
		fnSubmitFormPlanning("validateVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitFormPlanning("rejectVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
	}
}
function fnConfirmRejAppr(operation){
	if(operation == 'Reject')
		fnSubmitFormPlanning("rejectVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
	else if(operation == 'Approve')
		fnSubmitFormPlanning("approveVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
	else
		fnSubmitFormPlanning("deleteVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}

function fnChangedTemplate(intRecordno) {
	var template=document.getElementById('txtTemplate'+intRecordno+'').value;
	if(template=="" || template=="-1" || template=="1" || template=="2" || template=="3"){
			$('#txtBalTypes'+intRecordno+'').prop('checked',false);
			document.getElementById('htxtBalTypes'+intRecordno+'').value="";
			document.getElementById('htxtSelectedBalTypes'+intRecordno+'').value="";
			document.getElementById('htxtIntRateFlag'+intRecordno+'').value="";
			document.getElementById('htxtPoolRateFlag'+intRecordno+'').value="";
			document.getElementById('htxtSpreadFlag'+intRecordno+'').value="";
			
	}
	//document.getElementById('txtMRLLinesLevel'+intRecordno+'').value=template;
}
function lightclosereviewpopup(){
	document.getElementById('lightcontentreviewpopup').style.display='none';
	document.getElementById('fadecontentreviewpopup').style.display='none';
}
function fnErrorRecord(){

	var datasource = '';
	var year = '';
	if(document.getElementById('lstDataSource')){
		datasource=document.getElementById('lstDataSource').value;
	}
	if(document.getElementById('txtYear')){
		year=document.getElementById('txtYear').value;
	}
	var queryString='';
	queryString=queryString+'dataSource='+datasource;
	queryString=queryString+'&year='+year;

	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
    	if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
        	$(".slidingDiv").slideToggle();
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }
		
 	 if(ajx_req1){
 	  	ajx_req1.abort();
     }
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'errorsVisionPlanningConfiguration.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
      		    document.getElementById('lightcontentSelection').style.display='none';
				document.getElementById('fadecontentSelection').style.display='none';	
    			showProgressBar();
    			
	   	 	  },complete: function (){
				hideProgressBar();
 	        	document.getElementById('lightcontentSelection').style.display='block';
 				document.getElementById('fadecontentSelection').style.display='block';
 				$('body').append('<div id="commonOverlay"></div>');
 				 var w=$('#center').parent().width();
				 var aw=(w-586)/2;
				 $('.white_overlaycontentreviewselection').css('top','5%');
				 $('.white_overlaycontentreviewselection').css('left',aw);
				 $('.white_overlaycontentreviewselection').css('right',aw);
		 		 $('#lightcontentSelection').css('width','586px');
		  	  },success: function(output) {
 			 	 if(output!="" && output!="0"){
 			 		$('#lightcontentSelection').html(output);
				 	 $('#lightcontentSelection').css('width','50%');
				 	 $('#lightcontentSelection').css('left','24%');
 			      }else{
 			    	 $('#fadecontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}

var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		fnSubmitFormPlanning("queryVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
	<%}else{%>
		if(stringHasValue(sessionStorage.getItem("popup"))){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwanttorefreshthepopup' javaScriptEscape='true' />",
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
		}else{
			fnClickYes();
		}
    <%}%>
}
function fnClickYes(){
	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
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
    }
    var queryString='';
	document.getElementById("txtYear").value;
	document.getElementById("lstDataSource").value;
	queryString = $("#frmVisionPlanningConfiguration").serialize();
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
     fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupVisionPlanningConfiguration.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
	 	  	document.getElementById('lightcontent').style.display='none';
			document.getElementById('fadecontent').style.display='none';	
   		    showProgressBar();
	 	  },complete: function (){
		     hideProgressBar();
		     document.getElementById('lightcontent').style.display='block';
			 document.getElementById('fadecontent').style.display='block';	
	      },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
		 		   sessionStorage.setItem("popup",output);
			 	   $('#lightcontent').html(output);
		      }else{
		 		    $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
			}
	  });
}

function fnClear(){
	fnSubmitFormPlanning("clearVisionPlanningConfiguration.html","frmVisionPlanningConfiguration");
}
function fnLevel(){
	var level=document.getElementById('lstMrlAttrLevel').value;
	var balanceTypes=document.getElementById('lstMrlAttrLevel').value;
	var query = '';
	var orderBy = '';
	if(level == 0){
		query = "SELECT distinct T1.MRL_LINE, T1.MRL_DESCRIPTION FROM MRL_LINES T1, MRL_BALANCE_TYPES T2 WHERE MRL_STATUS = 0 " + 
				"AND T1.MRL_LINE = T2.MRL_LINE and T1.MRL_TYPE != 9999 " +
				"AND T2.BAL_TYPE IN("+balanceTypes+") ";
		orderBy = " order by MRL_LINE"
	}else{
		query = "select distinct mrl_attribute," +
		"(select MRL_ATTRIBUTE_SHORT_DESC from mrl_attributes t2 where t2.mrl_attribute = t1.mrl_attribute and t2.mrl_attribute_level = t1.mrl_attribute_level )" + 
		"mrl_attribute_desc from mrl_narrow t1 where mrl_attribute_level ="+level+" and T1.source_type = 0 and T1.source_bal_type IN("+balanceTypes+") ";
		orderBy = " order by MRL_ATTRIBUTE"
	}
	var queryString ="";
	queryString=queryString+'targetField1='+level;
	queryString=queryString+'&orderByCond='+orderBy;
		 if(ajx_req1){
		  	ajx_req1.abort();
	   	 }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: '.htm?'+queryString,
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			beforeSend: function (){
		 	  	document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
	   		    showProgressBar();
		 	  },complete: function (){
			     hideProgressBar();
			     document.getElementById('lightcontentreview').style.display='block';
				 document.getElementById('fadecontentreview').style.display='block';	
		      },
			  success: function(output){
				if(output!="" && output!="0"){
					$('#lightcontentreview').html(output);
				}else{
					$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
				}
			}
	  });
}

function fnCheckAll(chkAllName){
	
	var eles =document.getElementsByTagName('input');
	var flag=false;
	for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,3) !='chk' || eles[i].name == 'chkAll'){
			continue;
		}
		eles[i].checked=document.getElementById(chkAllName).checked;
	} 	
}

function createControls(intVal, profileAdd){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}

function fnReview(){
	var year = '';
	var dataSource = '';	
	if(document.getElementById('txtYear')){
		year=document.getElementById('txtYear').value;
	}
	if(document.getElementById('lstDataSource')){
		dataSource=document.getElementById('lstDataSource').value;
	}
	var queryString='';
	queryString=queryString+'year='+year;
	queryString=queryString+'&dataSource='+dataSource;

	  if(document.getElementById('lightcontent')){
	        var c=$('#lightcontent').attr('class');
	    	if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
	        	$(".slidingDiv").slideToggle();
	            $(this).toggleClass("expanded");
	            if(screen.height<=768){
	            	$('.white_overlaycontent').toggleClass("expand1");
	            }else{
	            	$('.white_overlaycontent').toggleClass("expand");
	            }
	    	}
	    }
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewVisionPlanningConfiguration.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
	 	  		document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
      		    showProgressBar();
   	 	 	 },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentreview').style.display='block';
					document.getElementById('fadecontentreview').style.display='block';	
					$('body').append('<div id="commonOverlay"></div>');
					var w=$('#center').parent().width();
					  var aw1=(w-200);
					  var aw=(w-aw1)/2;
					  $( "#lightcontentreview" ).css('top','-2%');
					  $( "#lightcontentreview" ).css('left',aw);
					  $( "#lightcontentreview" ).css('right',aw);
					  $( "#lightcontentreview" ).css('width',aw1);
					  $( "#lightcontentreview" ).css('max-width',w);
					  $( "#lightcontentreview" ).css('border','3px solid #34549A');
					  $( "#lightcontentreview" ).css('border-top','none');

					  $('#gridtableidAppr,#gridtableidPend').dataTable( {
					  	"scrollY":"350px",
					  	"scrollCollapse": true,
					  	"paging": false,
					  	"searching": false,
					  	"info": false,
					  	"ordering": false,
					  	"destroy": false
					    });
  	     	 },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview').html(output);
				 	 var d= $('#gridtableidAppr > #tbodyIDApprove > tr').length;
				 	 if(d<16){
					 	 var conp=15-d;
					 	 for(var i=0;i<conp;i++){
				 		 $('#gridtableidAppr > #tbodyIDApprove').append('<tr><td id="Eop" bgcolor="#FFFFFF" rowspan="1" style="color:black;text-align: left">&nbsp;</td></tr>');
					 	 }
					 	}	
				 	 var e= $('#gridtableidPend > #tbodyIDPending > tr').length;
				 	 if(e<16){
					 	 var cona1=15-e;
					 	 for(var i=0;i<cona1;i++){
				 		 $('#gridtableidPend > #tbodyIDPending').append('<tr><td id="Eop" bgcolor="#FFFFFF" rowspan="1" style="color:black;text-align: left">&nbsp;</td></tr>');
					 	 }
					 	}
				 	
			      }else{
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });

	    $( "#lightcontentreview" ).draggable({ handle: ".wowwindow-controlbar" }); 
}

function fnReviewView(intIndex){
	var year = '';
	var dataSource = '';
	var tabSequence = '';	
	if(document.getElementById('txtYear')){
		year=document.getElementById('txtYear').value;
	}
	if(document.getElementById('lstDataSource')){
		dataSource=document.getElementById('lstDataSource').value;
	}
	if(document.getElementById('txtTabSeq'+intIndex)){
		tabSequence=document.getElementById('txtTabSeq'+intIndex).value;
	}
	var queryString='';
	queryString=queryString+'year='+year;
	queryString=queryString+'&dataSource='+dataSource;
	queryString=queryString+'&tabSequence='+tabSequence;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
    	if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
        	$(".slidingDiv").slideToggle();
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewVisionPlanning.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
	 	  		document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
      		    showProgressBar();
   	 	     },complete: function (){
		         hideProgressBar();
		         document.getElementById('lightcontentreview').style.display='block';
				 document.getElementById('fadecontentreview').style.display='block';
				 $('body').append('<div id="commonOverlay"></div>');	
				  var w=$('#center').parent().width();
				  var aw1=(w-200);
				  var aw=(w-aw1)/2;
				  $( "#lightcontentreview" ).css('top','-2%');
				  $( "#lightcontentreview" ).css('left',aw);
				  $( "#lightcontentreview" ).css('right',aw);
				  $( "#lightcontentreview" ).css('width',aw1);
				  $( "#lightcontentreview" ).css('max-width',w);
				  $( "#lightcontentreview" ).css('border','3px solid #34549A');
				  $( "#lightcontentreview" ).css('border-top','none');

				  $('#gridtableidAppr,#gridtableidPend,#gridtableidAppr1,#gridtableidPend1,#gridtableidAppr2,#gridtableidPend2').dataTable( {
				  	"scrollY":"126px",
				  	"scrollCollapse": true,
				  	"paging": false,
				  	"searching": false,
				  	"info": false,
				  	"ordering": false,
				  	"destroy": false
				    });
				    
  	         },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview').html(output);
				 	   var c= $('#gridtableidAppr > #tbodyIDApproveBalanceTypes > tr').length;
					 	 if(c<6){
						 	 var cona=5-c;
						 	 for(var i=0;i<cona;i++){
					 		 $('#gridtableidAppr > #tbodyIDApproveBalanceTypes').append('<tr><td id="Eop" bgcolor="#FFFFFF" rowspan="1" style="color:black;text-align: left">&nbsp;</td></tr>');
						 	 }
						 	}
					 	 var d= $('#gridtableidPend > #tbodyIDPendingBalanceTypes > tr').length;
					 	 if(d<6){
						 	 var conp=5-d;
						 	 for(var i=0;i<conp;i++){
					 		 $('#gridtableidPend > #tbodyIDPendingBalanceTypes').append('<tr><td id="Eop" bgcolor="#FFFFFF" rowspan="1" style="color:black;text-align: left">&nbsp;</td></tr>');
						 	 }
						 	}	
					 	
					 	 var e= $('#gridtableidAppr1 > #tbodyIDApproveOucTypes > tr').length;
					 	 if(e<6){
						 	 var cona1=5-e;
						 	 for(var i=0;i<cona1;i++){
					 		 $('#gridtableidAppr1 > #tbodyIDApproveOucTypes').append('<tr><td id="Eop" bgcolor="#FFFFFF" rowspan="1" style="color:black;text-align: left">&nbsp;</td></tr>');
						 	 }
						 	}
					 	 
					 	 var f= $('#gridtableidPend1 > #tbodyIDPendingOucTypes > tr').length;
					 	 if(f<6){
						 	 var conp1=5-f;
						 	 for(var i=0;i<conp1;i++){
					 		 $('#gridtableidPend1 > #tbodyIDPendingOucTypes').append('<tr><td id="Eop" bgcolor="#FFFFFF" rowspan="1" style="color:black;text-align: left">&nbsp;</td></tr>');
						 	 }
						 	}	
					 	
					 	 var g= $('#gridtableidAppr2  > #tbodyIDApprove > tr').length;
					 	 if(g<6){
						 	 var cona2=5-g;
						 	 for(var i=0;i<cona2;i++){
					 		 $('#gridtableidAppr2 > #tbodyIDApprove').append('<tr><td id="Eop" bgcolor="#FFFFFF" rowspan="1" style="color:black;text-align: left">&nbsp;</td></tr>');
						 	 }
						 	}
					 	
					 	 var h= $('#gridtableidPend2 > #tbodyIDPending > tr').length;
					 	 if(h<6){
						 	 var conp2=5-h;
						 	 for(var i=0;i<conp2;i++){
					 		 $('#gridtableidPend2 > #tbodyIDPending').append('<tr><td id="Eop" bgcolor="#FFFFFF" rowspan="1" style="color:black;text-align: left">&nbsp;</td></tr>');
						 	 }
						 	} 
					 	
			      }else{
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
	    $( "#lightcontentreview" ).draggable({ handle: ".wowwindow-controlbar" }); 	
}

function addControls(intIndex,enableA,enableAdd){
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
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='center';
    td6.align='center';
    td7.align='center';
    td8.align='left';
    td9.align='left';
    td10.align='center';
    td11.align='center';
    td12.align='center';
    td13.align='center';
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";
    td2.innerHTML="<input class='x-form-text x-form-field' type='text' name='tabSequence"+ intIndex + "' id='txtTabSeq"+ intIndex + "' value='' style='width:93%;text-align:right' size=150 maxlength=4 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='return blockNonNumbers(this, event, false, false);onChange=fnChangedRecord("+ intIndex +");'>"
    td3.innerHTML="<input class='x-form-text x-form-field' type='text' name='txtCaption"+ intIndex + "' id='txtCaption"+ intIndex + "' value='' style='width:96%' size=150 maxlength=25 onBlur='fnChangedRecord("+ intIndex +");'>";
  	strInnerHtml ="<select  class='chosen-select' style='width:100%' name='txtTemplate"+ intIndex + "' id='txtTemplate"+ intIndex + "' size=1 onChange='fnChangedTemplate("+ intIndex +");fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml + " <option value='-1'>- Select -</option>";
     <% for (NumSubTabVb frNumTab : templateArrayC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
 	 <%}%>
		 strInnerHtml = strInnerHtml + " </select>";
		td4.innerHTML= strInnerHtml;	

    td5.innerHTML="<input class=checkbox type=checkbox name='txtBalTypes" + intIndex + "' id='txtBalTypes" + intIndex + "' onClick='balTypes("+intIndex+");onChange=fnChangedRecord("+ intIndex +");'>";
    td6.innerHTML="<input class='checkbox' type='checkbox' name='txtOUCType" + intIndex + "' id='txtOUCType" + intIndex + "' onClick='oucType("+intIndex+");onChange=fnChangedRecord("+ intIndex +");'>";
    td7.innerHTML="<input class=checkbox type=checkbox name='txtMRLLines" + intIndex + "' id='txtMRLLines" + intIndex + "' onClick='mrlTypes("+intIndex+");onChange=fnChangedRecord("+ intIndex +");'><input type='hidden' id='txtMRLLinesLevel" + intIndex + "' name='txtMRLLinesLevel" + intIndex + "'/>";
    strInnerHtml ="<select class='chosen-select' style='width:102%' name='txtStatus"+ intIndex + "'  id='txtStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'>- Select -</option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + "<input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + "<input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + "<input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + "<input type='hidden' name='txtOUCType" + intIndex + "' id='txtOUCType" + intIndex + "' >";    
    td8.innerHTML= strInnerHtml;
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'>- Select -</option>";
    <% for (int intidx = 0; intidx < recordAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtBalTypes" + intIndex + "' id = 'htxtBalTypes" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtOUCType" + intIndex + "' id = 'htxtOUCType" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtIntRateFlag" + intIndex + "' id = 'htxtIntRateFlag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtPoolRateFlag" + intIndex + "' id = 'htxtPoolRateFlag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSpreadFlag" + intIndex + "' id = 'htxtSpreadFlag" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";

    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSelectedBalTypes" + intIndex + "' id = 'htxtSelectedBalTypes" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSelectedOucTypes" + intIndex + "' id = 'htxtSelectedOucTypes" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSelectedMrlLines" + intIndex + "' id = 'htxtSelectedMrlLines" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSelectedMrlLinesCl" + intIndex + "' id = 'htxtSelectedMrlLinesCl" + intIndex + "'> ";

	td9.innerHTML= strInnerHtml;

	td10.innerHTML= "<label style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'></label>";
	td11.innerHTML= "<label style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "'></label>";
	if(enableA == true || enableA =="true"){
		td12.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+")' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td12.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}

function fnUnCheckAll(){
	document.getElementById('txtBalTypes0').checked = false;
}
function removeLastRows(table, n) {
	  if (!table || !n) return;
	  var row, rows = table.rows;
	  while (n--) {
	    row = rows[rows.length];
	    row.parentNode.removeChild(row);
	  }
}
function balTypes(level){

	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
        	$(".slidingDiv").slideToggle();
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }
	var queryString='';
	var template=document.getElementById('txtTemplate'+level+'').value;
		if(template=="" || template=="-1"){
			showAlert("<message:message code='template' javaScriptEscape='true' />", "<message:message code='alertTemplate' javaScriptEscape='true' />", "error", 'txtTemplate'+level+'');
			fnUnCheckAll();
			return false;
		}
		if(template=="1"){
			queryString=queryString+'pageData='+template; 
		}else{
			queryString=queryString+'pageData=0';
		}
			queryString=queryString+'&template='+document.getElementById('txtTemplate'+level).value;
			queryString=queryString+'&planningBalType='+document.getElementById('htxtBalTypes'+level).value;
			queryString=queryString+'&spreadFlag='+document.getElementById('htxtSpreadFlag'+level).value;
			queryString=queryString+'&poolRateFlag='+document.getElementById('htxtPoolRateFlag'+level).value;
			queryString=queryString+'&interestRateFlag='+document.getElementById('htxtIntRateFlag'+level).value;
			
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryBalVisionPlanningConfiguration.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontentreviewpopup').style.display='none';
					document.getElementById('fadecontentreviewpopup').style.display='none';	
	      		    showProgressBar();
	   	 	  },complete: function (){
			          	hideProgressBar();
			        	document.getElementById('lightcontentreviewpopup').style.display='block';
						document.getElementById('fadecontentreviewpopup').style.display='block';
						$('body').append('<div id="commonOverlay"></div>');	
					  	 var w=$('#center').parent().width();
						 var aw=(w-380)/2;
						 $('.white_overlaycontentreviewpopup').css('top','5%');
						 $('.white_overlaycontentreviewpopup').css('left',aw);
						 $('.white_overlaycontentreviewpopup').css('right',aw);
				 		 $('#lightcontentreviewpopup').css('width','380px');
	  	      },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreviewpopup').html(output);
				 	 $('#lightcontentreviewpopup > .wowwindow-controlbar > div').attr('onClick','lightclosereviewbalpopup('+level+')');
				 	 $('#lightcontentreviewpopup > #popballevel').val(level);
				 	 $('#lightcontentreviewpopup > .slidingDivreviewpopup > #btnOnlyClose > tbody > tr > td > a').attr('onClick','fnBalClose('+level+')');

					 var val =document.getElementById('htxtSelectedBalTypes'+level+'').value;
					 	 if(val.indexOf(',')!== -1){
							 	 var mainStr= val.split(',');
							 	 var len=(val.match(/,/g) || []).length;
							 	 if(len=="0"){
								 	 len="-1";
							 	 }
							 	  for(var i=0;i<=len;i++){
								 	 $('#gridtableID > #balTypes > tr > td#t').each(function() {
										var tex=$(this).text();
										if(mainStr[i]=="NA-I"){
											$('.slidingDivreviewpopup > #gridtableID > #balTypes > tr#0n > td#ch input[type="checkbox"]').prop('checked',true);
										}else if(mainStr[i]=="NA-P"){
											$('.slidingDivreviewpopup > #gridtableID > #balTypes > tr#1n > td#ch input[type="checkbox"]').prop('checked',true);
										}else if(mainStr[i]=="NA-S"){
											$('.slidingDivreviewpopup > #gridtableID > #balTypes > tr#2n > td#ch input[type="checkbox"]').prop('checked',true);
										}else if(mainStr[i] == tex){
											var trID=$(this).parent('tr').attr('id');
											$('.slidingDivreviewpopup > #gridtableID > #balTypes > tr#'+trID+' > td#ch input[type="checkbox"]').prop('checked',true);
										}
									  });
						 	 		 }
					 	 }else{
						 	 len="1";
						 	 var val =document.getElementById('htxtSelectedBalTypes'+level+'').value;
						 	 $('.slidingDivreviewpopup > #gridtableID > #balTypes > tr > td#t').each(function() {
								var tex=$(this).text();
								if(tex==val){
									var trID=$(this).parent('tr').attr('id');	
									$('.slidingDivreviewpopup > #gridtableID > #balTypes > tr#'+trID+' > td#ch input[type="checkbox"]').prop('checked',true);
									}
						 	 });
					 	 }
					 	 if(document.getElementById("htxtIntRateFlag"+level).value=="Y"){
							$('.slidingDivreviewpopup > #gridtableID > #balTypes > tr#0n > td#ch input[type="checkbox"]').prop('checked',true);
						 }
					 	 if(document.getElementById("htxtPoolRateFlag"+level).value=="Y"){
							$('.slidingDivreviewpopup > #gridtableID > #balTypes > tr#1n > td#ch input[type="checkbox"]').prop('checked',true);
						 }
					 	 if(document.getElementById("htxtSpreadFlag"+level).value=="Y"){
							$('.slidingDivreviewpopup > #gridtableID > #balTypes > tr#2n > td#ch input[type="checkbox"]').prop('checked',true);
						 }
				   }else{
			 		  $('#lightcontentreviewpopup').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
	 return false;
}

function oucType(level){
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
        	$(".slidingDiv").slideToggle();
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }
	var queryString='';
	queryString=queryString+'&pageData=';
	queryString=queryString+'&=oucType'+document.getElementById('htxtOUCType'+level).value;

	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryOucVisionPlanningConfiguration.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
		 	  		document.getElementById('lightcontentreviewpopup').style.display='none';
					document.getElementById('fadecontentreviewpopup').style.display='none';	
	      		    showProgressBar();
	   	 	  },complete: function (){
			          	hideProgressBar();
			        	document.getElementById('lightcontentreviewpopup').style.display='block';
						document.getElementById('fadecontentreviewpopup').style.display='block';
						$('body').append('<div id="commonOverlay"></div>');
						 var w=$('#center').parent().width();
						 var aw=(w-380)/2;
						 $('.white_overlaycontentreviewpopup').css('top','5%');
						 $('.white_overlaycontentreviewpopup').css('left',aw);
						 $('.white_overlaycontentreviewpopup').css('right',aw);
				 		 $('#lightcontentreviewpopup').css('width','380px');
				 		 	
	  	      },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreviewpopup').html(output);
				 	 $('#lightcontentreviewpopup > .wowwindow-controlbar > div').attr('onClick','lightclosereviewoucpopup('+level+')');
				 	 $('#lightcontentreviewpopup > #popouclevel').val(level);
				 	 $('#lightcontentreviewpopup > .slidingDivreviewpopup > #btnOnlyClose > tbody > tr > td > a').attr('onClick','fnOUCClose('+level+')');
				 	  var val =document.getElementById('htxtSelectedOucTypes'+level+'').value;
				 	  var mainStr= val.split(',');
				 	  var len=(val.match(/,/g) || []).length;
				 	  for(var i=0;i<=len;i++){
						 	 $('.slidingDivreviewpopup > #gridtableID > #oucType > tr > td#t').each(function() {
								var tex=$(this).text();
								if(mainStr[i] == tex){
									var trID=$(this).parent('tr').attr('id');	
									$('.slidingDivreviewpopup > #gridtableID > #oucType > tr#'+trID+' > td#ch input[type="checkbox"]').prop('checked',true);
								}
						      });
				 	  }
			      }else{
			 		  $('#lightcontentreviewpopup').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function removeNum(string, val){
   var arr = string.split(',');
   for(var i in arr){
      if(arr[i] == val){
         arr.splice(i, 1);
         i--;
      }
  }            
 return arr.join(',');
}

function mrlTypes(level){
	
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
        	$(".slidingDiv").slideToggle();
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }
	
	if($('#txtBalTypes'+level).prop('checked') == false)
	{
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertBalType' javaScriptEscape='true' />", "error", 'txtBalTypes'+level+'');
		$('#txtMRLLines'+level).removeAttr('checked');
		return false;
	}
	var queryString='';
	var balTypeTemp=$('#htxtSelectedBalTypes'+level+'').val();
	var str = removeNum(balTypeTemp,'NA-I');    
	var str1 = removeNum(str,'NA-P');    
	var balType = removeNum(str1,'NA-S');    
	queryString=queryString+'&pageData='+level;
	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryMrlVisionPlanningConfiguration.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
		 	  		document.getElementById('lightcontentreviewpopup').style.display='none';
					document.getElementById('fadecontentreviewpopup').style.display='none';	
	      		    showProgressBar();
	   	 	  },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentreviewpopup').style.display='block';
					document.getElementById('fadecontentreviewpopup').style.display='block';
					$('body').append('<div id="commonOverlay"></div>');	
					 var w=$('#center').parent().width();
					 var aw=(w-586)/2;
					 $('.white_overlaycontentreviewpopup').css('top','5%');
					 $('.white_overlaycontentreviewpopup').css('left',aw);
					 $('.white_overlaycontentreviewpopup').css('right',aw);
			 		 $('#lightcontentreviewpopup').css('width','586px');
	  	      },success: function(output) {
		  	      
			 	 if(output!="" && output!="0"){
					 $('#lightcontentreviewpopup').html(output);
				 	 $('#lightcontentreviewpopup > .wowwindow-controlbar > div').attr('onClick','lightclosereviewmrlpopup('+level+')');
						 	 
						var mrlrowLevel="0";
						if(document.getElementById('lstMrl'+level+'').value=="0"){
							document.getElementById('lstMrl'+level+'').value="0";
							$('lstMrl'+level+'').trigger("liszt:updated");
						}else{
						    var mrlrowLevel=document.getElementById('txtMRLLinesLevel'+level+'').value;
							document.getElementById('lstMrl'+level+'').value=mrlrowLevel;
							$('#lstMrl'+mrlrowLevel+'').trigger("liszt:updated");
						}
										
						var balrowLevel=document.getElementById('htxtSelectedBalTypes'+level+'').value;
						var balrowLevelTemp=$('#htxtSelectedBalTypes'+level+'').val();
						var bal = removeNum(balTypeTemp,'NA-I');    
						var bal1 = removeNum(bal,'NA-P');    
						var balrowLevel = removeNum(bal1,'NA-S');
							balrowLevel= balrowLevel.replace("5", "11"); 
							balrowLevel= balrowLevel.replace("6", "12"); 
			 				
							mrlrowLevel=document.getElementById('txtMRLLinesLevel'+level+'').value;
							if(!stringHasValue(mrlrowLevel)){
								mrlrowLevel="0";
							}
							document.getElementById('lstMrl'+level+'').value = mrlrowLevel;
							$('lstMrl'+level+'').trigger("liszt:updated");
							
						if(!stringHasValue(mrlrowLevel)){
							mrlrowLevel="0";
						}
					 	if(mrlrowLevel=="0"){
							var query = "SELECT distinct T1.MRL_LINE, T1.MRL_DESCRIPTION FROM MRL_LINES T1, MRL_BALANCE_TYPES T2 WHERE MRL_STATUS = 0 AND T1.MRL_TYPE != 9999 AND T1.MRL_LINE = T2.MRL_LINE and T2.BAL_TYPE IN("+balrowLevel+") ";
							var orderBy=" order by MRL_LINE";
						}else{
							var query = "select distinct mrl_attribute,(select MRL_ATTRIBUTE_SHORT_DESC from mrl_attributes t2 where t2.mrl_attribute = t1.mrl_attribute and t2.mrl_attribute_level = t1.mrl_attribute_level ) mrl_attribute_desc from mrl_narrow t1 where mrl_attribute_level = "+mrlrowLevel+" and T1.source_type = 0 and T1.source_bal_type IN("+balrowLevel+") ";
							var orderBy=" order by MRL_ATTRIBUTE";
						}
					queryString=queryString+'&query='+query;
					queryString=queryString+'&orderByCond='+orderBy;
				 	 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryMrlLevelVisionPlanningConfiguration.html?'+queryString,
					 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
					 	  async:false,
					 	  success: function(output) {
						 	 if(output!="" && output!="0"){
							 	  var out= output.split('@-:@');
								 	 $('#lightcontentreviewpopup > .slidingDivreviewpopup').append('<input type="hidden" name="mrlPopLevel" id="mrlPopLevel" value='+level+'>');
							 		 $('#lightcontentreviewpopup > .slidingDivreviewpopup > #gridtableID > #mrlLines').append(out[0]);
							 		 $('#pag').append(out[1]);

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
						      }
							}
					  });

				 	
					$('#lightcontentreviewpopup > .slidingDivreviewpopup > #btnOnlyClose > tbody > tr > td > a').attr('data-click',level);
				 	$('#lightcontentreviewpopup > .slidingDivreviewpopup > #btnOnlyClose > tbody > tr > td > a').attr('onClick','fnMRLClose('+level+')');
				 	  var val =document.getElementById('htxtSelectedMrlLines'+level+'').value;
				 	  var mainStr= val.split(',');
				 	  var len=(val.match(/,/g) || []).length;
				 	  for(var i=0;i<=len;i++){
						 	 $('.slidingDivreviewpopup > #gridtableID > #mrlLines > tr > td#t').each(function() {
								var tex=$(this).text();
								if(mainStr[i] == tex){
									var trID=$(this).parent('tr').attr('id');	
									$('.slidingDivreviewpopup > #gridtableID > #mrlLines > tr#'+trID+' > td#ch input[type="checkbox"]').prop('checked',true);
								}
						      });
				 	  }
				 	 
			      }else{
			 		  $('#lightcontentreviewpopup').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmVisionPlanningConfiguration.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		if(!fnDoValidate(intidx,'newadd')){return false;};
	}
	 intidx = intidx + 1;
     addControls(intidx-1,false,true);
	 document.frmVisionPlanningConfiguration.htxtoffset.value = intidx ;
	 elename = "htxtrecordflag" + (intidx-1);
	 document.getElementById(elename).value = '0';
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
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
}
var tabs;
$(document).ready(function() {
	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);

	 $("#tree").fancytree({
		  checkbox:true,
		  selectMode: 3,
		  source:treeData,
	 	  select: function(event, data) {
	         // Display list of selected nodes
	         var selNodes = data.tree.getSelectedNodes();
	         // convert to title/key array
	         var selKeys = $.map(selNodes, function(node){
	        	 if(node.hasChildren() == false){
				      var ouc = node.title;
		        	  var sel=ouc.split(" -");
		              var key=sel[0];
		              return key;
	        	 }
	           });
	         document.getElementById("echoSelection2").value=selKeys.join(", ");
	       },
	 });
	
	 	tabs = new Ext.TabPanel({
        renderTo: 'tabs1',
        width:'100%',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
            {contentEl:'tabs', title: 'Tabs',id:'tab1'},
            {contentEl:'divOuc', title: 'OUCs',id:'tab2'},
        ]
    });

	 tabs.getItem('tab1').on('activate', function(){
		 document.getElementById('addRowGrid').style.display='block';
		});
	 tabs.getItem('tab2').on('activate', function(){
		 document.getElementById('addRowGrid').style.display='none';
	 });
	document.getElementById('tabs1').style.display='block';
	$('#txtComments').popBox();
	
	    var tree = $("#tree").fancytree("getTree");
	    //for expand function of tree
	    $("#expandtree").on('click', function (e){
	        e.preventDefault();
	        tree.visit(function (node){
	            node.setExpanded(true);
	        });
		    setTimeout(function(){
		    	DestroyTreeColorFun();
		    },100); 			    
		    setTimeout(function(){
			    treeColorFun();
		    },200);
	    });
	  //for collapse function of a tree
	    $("#collapsetree").on('click', function (e){
	        e.preventDefault();
	        tree.visit(function (node){
	            node.setExpanded(false);
	        });
		    setTimeout(function(){
		    	DestroyTreeColorFun();
		    },100); 			    
		    setTimeout(function(){
			    treeColorFun();
		    },200);
	    });
         $("#btnToggleSelect").change(function(){
        	var prop = $(this).checked;
        	  $("#tree").fancytree("getRootNode").visit(function(node){
            	  
	           	  if($("#btnToggleSelect").is(':checked'))
	           	  {
	           	    node.setSelected(true);
	           	  }
	           	  else
	           	  {
	           		  node.setSelected(false);
	           	  }                   
              });
              
              return false;
         });

     	 var cenH=$('#center').parent().height();
    	 var mvH=0;
    	 var pagH=0;
    	 var disTabH=0;
    	 var tabH=0;
    	 var actH=0;
    	 var gridTabH=0;
    	 
    		 if($('#tableID').length>0){
    		  tabH=$('#tableID').height()+22;
    		 }
    		 if($('#divMakerVerifierInner').length>0){
    		  mvH=$('#divMakerVerifierInner').height()+50;
    		 }
    		 if($('#divMakerVerifier')){
    		  pagH=$('#divMakerVerifier').height();
    		 }
    		 if($('.display > thead > tr').length>0){
    		  disTabH=$('.display > thead > tr').height();
    		 }
    	 
    	 var dataH=cenH - (tabH + pagH + mvH + disTabH); 
    	 var maxH=(dataH/cenH)*100;
    	 var maxDataH=(maxH/100)*cenH;

    		table=$('.display').dataTable( {
    			"scrollY":"auto",
    			"paging": false,
    			"searching": false,
    			"info": false,
    			"ordering": false,
    			"destroy": false,
    			"sScrollX": "100%",
    			"sScrollXInner": "140%",
    	     	"columns": [
    	                  { width: "3%" },
    	                  { width: "6%" },
    	                  { width: "15%" },
    	                  { width: "20%" },
    	                  { width: "8%" },
    	                  { width: "8%" },
    	                  { width: "8%" },
    	                  { width: "8%" },
    	                  { width: "10%" },
    	                  { width: "8%" },
    	                  { width: "10%" },
    	                  { width: "10%" }
    	              ]   
    			    
    		 });

    		if($('#gridtableID_wrapper')){
    			  gridTabH=$('#gridtableID_wrapper').height();
    		}	
    		 	table.fnAdjustColumnSizing(false);
    			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
    		 
    		 $(window).resize( function () {
    				table.fnAdjustColumnSizing(false);
    				var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
    	    });

 if($('#txtActionType').val() != 'Clear' && $('#txtActionType').val() != 'QueryResults' && $('#txtActionType').val() != 'Validate' && $('#txtSeverity').val()!='F'){
    	$('#lstStatus').attr('disabled','disabled');
    	$('#lstStatus').trigger("liszt:updated");
    	$('#lstStartYear').attr('disabled','disabled');
    	$('#lstStartYear').trigger("liszt:updated");
    	$('#lstStartMonth').attr('disabled','disabled');
    	$('#lstStartMonth').trigger("liszt:updated");
    	$('#lstEndYear').attr('disabled','disabled');
    	$('#lstEndYear').trigger("liszt:updated");
    	$('#lstEndMonth').attr('disabled','disabled');
    	$('#lstEndMonth').trigger("liszt:updated");
    	$('#lstRecordIndicator').attr('disabled','disabled');
    	$('#lstRecordIndicator').trigger("liszt:updated");
    	document.getElementById('addRowGrid').style.display='none';
    	


    	tabs.setActiveTab(0);
    	tabs.getItem('tab1').disable();
    	tabs.getItem('tab2').disable();
    	 	for(var a = 0;a < document.frmVisionPlanningConfiguration.htxtoffset.value;a++){
    			$('#lstStatus'+a).attr('disabled','disabled');
    		} 	
    	}
});

function enableFormItems(booleanValue){
	var limit = document.frmVisionPlanningConfiguration.elements.length;
	for (i=0;i<limit;i++) {
		document.frmVisionPlanningConfiguration.elements[i].disabled = booleanValue;
	}
}
function changeAddImage(index){
}
</script>
<div id="mainDiv">
<form action="post" name="frmVisionPlanningConfiguration"
	id="frmVisionPlanningConfiguration">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus"value="<%=visionPlanningConfigurationVb.getInternalStatus()%>" /> 
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage"	value="<%=visionPlanningConfigurationVb.getCurrentPage()%>" /> 
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows"	value="<%=visionPlanningConfigurationVb.getTotalRows()%>" /> 
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>" /> 
	<input type="hidden" name="isPagination" id="isPagination" value="false" /> 
	<input type="hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1 : intRecCount%>"> 
	<input type="hidden" name="vpDataSource" id="lstVpDataSource" value="<%=visionPlanningConfigurationVb.getDataSource()%>" /> 
	<input type="hidden" name="vpYear" id="lstVpYear" value="<%=visionPlanningConfigurationVb.getYear()%>" /> 
	<input type="hidden" name="vpRecordIndicator" id="lstVpRecordIndicator" value="<%=visionPlanningConfigurationVb.getRecordIndicator()%>" /> 
	<input type="hidden" id="idPreviousActionType" name="previousActionType" />
	<input type="hidden" name="dateCreation" value="<%=visionPlanningConfigurationVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=visionPlanningConfigurationVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=visionPlanningConfigurationVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=visionPlanningConfigurationVb.getVerifier()%>"/>
	<input type="hidden" id="txtActionType" value="<%= actionType%>"/>
	<input type="hidden" id="txtSeverity" value="<%= strSeverity%>"/>
	<input type ="hidden" id="echoSelection2" name="echoSelection2"/>
	<input type ="hidden" id="reviewEnable" name="reviewEnable" value="<%= visionPlanningConfigurationVb.isReviewEnable()%>"/>
	<input type="hidden" id="txtPendingRecordsCount" value="<%= visionPlanningConfigurationVb.getCountOfUnauthorizedTabs()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td nowrap><message:message code="recordIndicator" /></td>
			<td>
					<select class="chosen-select" name="recordIndicator" id="lstRecordIndicator"
						style="width: 188px;">
						<option name="recordIndicator" value="-1"><message:message
								code="select" /></option>
						<%
							for (Ctr = 0; Ctr < recordIArrayC1.size(); Ctr++) {
								vObjNumTab = (NumSubTabVb) recordIArrayC1.get(Ctr);
								if (visionPlanningConfigurationVb.getRecordIndicator() == vObjNumTab
										.getNumSubTab()) {
						%>
						<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
							} else {
						%>
						<option value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
							}
							}
						%>
					</select>
					<%
						if (visionPlanningConfigurationVb.getVpStatus() == 20) {%>
						
					<%if(actionType=="QueryResults" || actionType=="Validate"){ %>
					
					<%errorLable = true;%>
					<%}}%>
					<%if (errorLable == true) {%>
					<a onclick="fnErrorRecord()" style="color: red; text-decoration: underline; cursor: pointer;">Errors</a>
					<%
						}%>
				</td>

			<td nowrap><message:message code="status" /></td>
			<td>
					<select class="chosen-select" name="vpStatus" id="lstStatus" style="width: 188px;">
						<option name="vpStatus" value="-1"><message:message
								code="select" /></option>
						<%
							for (Ctr = 0; Ctr < statusArrayC1.size(); Ctr++) {
								vObjNumTab = (NumSubTabVb) statusArrayC1.get(Ctr);
								if (visionPlanningConfigurationVb.getVpStatus() == vObjNumTab
										.getNumSubTab()) {
						%>
						<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
							} else {
						%>
						<option value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
							}
							}
						%>
					</select>
			</td>
		</tr>
		<tr>
			<td nowrap="" id="tdID"><message:message code="year" />&nbsp;<span
				style="color: red;">*</span></td>
			<td id="tdID"><input type="text"
				style="width: 180px; text-align: right;" autocomplete="off"
				size="25" value="<%=visionPlanningConfigurationVb.getYear()%>"
				onkeypress="return blockNonNumbers(this, event, false, false);"
				onblur="blockNonNumbers(this, event, false, false);" maxlength="4"
				value="" id="txtYear" name="year" class=" x-form-text x-form-field">
			</td>

			<td nowrap="" id="tdID"><message:message code="dataSource" />&nbsp;<span
				style="color: red;">*</span></td>
			<td id="tdID">
					<select class="chosen-select" name="dataSource" id="lstDataSource" style="width: 188px;">
						<option name="dataSource" value="-1"><message:message
								code="select" /></option>
						<%
							for (Ctr = 0; Ctr < dataSourceArrayC.size(); Ctr++) {
								vObjAlphaTab = (AlphaSubTabVb) dataSourceArrayC.get(Ctr);
								if (visionPlanningConfigurationVb.getDataSource()
										.equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())) {
						%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">
							<%=vObjAlphaTab.getDescription().trim()%></option>
						<%
							} else {
						%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">
							<%=vObjAlphaTab.getDescription().trim()%></option>
						<%
							}
							}
						%>
					</select>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="startYear" /></td>
			<td id="tdID">
					<select class="chosen-select" name="startYear" id="lstStartYear" style="width: 188px;">
						<option value="-1"><message:message code="select" />
							<%
								for (int i = Integer.parseInt(stYear); i < Integer.parseInt(stYear) + 5; i++) {
									if (Integer.parseInt(visionPlanningConfigurationVb
											.getStartYear()) == i) {
							%>
							<option Selected value="<%=i%>"><%=i%></option>
	    <%
	    	} else {
	    %>
		<option value="<%=i%>">  <%=i%></option>
				<%
					}
					}
				%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="startMonth" /></td>
		<td id="tdID">
				<select class="chosen-select" name="startMonth" id="lstStartMonth" style="width:188px;">
				<option value="-1"><message:message code="select" /></option>
				<%
					for (Ctr = 0; Ctr < monthArrayC.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) monthArrayC.get(Ctr);
						if (visionPlanningConfigurationVb.getStartMonth()
								.equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())) {
				%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%
					} else {
				%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%
					}
					}
				%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="endYear" /></td>
		<td id="tdID">
				<select class="chosen-select" name="endYear" id="lstEndYear" style="width:188px;">
				<option value="-1"><message:message code="select" /></option>
	<%
		for (int i = Integer.parseInt(stYear); i < Integer.parseInt(stYear) + 5; i++) {
			if (Integer
					.parseInt(visionPlanningConfigurationVb.getEndYear()) == i) {
	%>
		<option Selected value="<%=i%>"><%=i%></option>
	<%
		} else {
	%>
		<option value="<%=i%>">  <%=i%></option>
				<%
					}
					}
				%>
				</select>
		</td>
		
		<td id="tdID" nowrap><message:message code="endMonth" /></td>
		<td id="tdID">
				<select  class="chosen-select" name="endMonth" id="lstEndMonth" style="width:188px;">
				<option name="endMonth" value="-1"><message:message
								code="select" /></option>
						<%
							for (Ctr = 0; Ctr < monthArrayC.size(); Ctr++) {
								vObjAlphaTab = (AlphaSubTabVb) monthArrayC.get(Ctr);
								if (visionPlanningConfigurationVb.getEndMonth()
										.equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())) {
						%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%
					} else {
				%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%
					}
					}
				%>
				</select>
		</td>
	</tr>
	</table>

	<div id="tabs1" style="display:none;margin-top:10px;" >
	<div id="tabs" class="x-hide-display" style="width: 100%">
		   <table class="display" id="gridtableID">

	  <thead>
	  <tr>
	  
	 			    
		    <th style="width:3%" class="ui-state-default" nowrap><input class=checkbox
							type="checkbox" name="chkAll" id="chkAll"
							onClick="javascript:fnCheckAll('chkAll')" /></th>
	  	<th style="width:6%" class="ui-state-default" nowrap><message:message
								code="tabSeq" />&nbsp;<span style="color:red;">*</span></th>
       	<th style="width:15%" class="ui-state-default" nowrap><message:message
								code="caption" /></th>
		<th style="width:20%" class="ui-state-default" nowrap><message:message
								code="template" /></th>
		<th style="width:8%" class="ui-state-default" nowrap><message:message
								code="balTypes" /></th>
		<th style="width:8%" class="ui-state-default" nowrap><message:message
								code="oUCTypes" /></th>
		<th style="width:8%" class="ui-state-default" nowrap><message:message
								code="mRLLines" /></th>
		<th style="width:8%" class="ui-state-default" nowrap><message:message
								code="status" /></th>
		<th style="width:10%" class="ui-state-default" nowrap><message:message
								code="recordIndicator" /></th>
		<th style="width:8%" class="ui-state-default" nowrap><message:message
								code="maker" /></th>
		<th style="width:10%" class="ui-state-default" nowrap><message:message
								code="verifier" /></th>
		<th style="width:10%" class="ui-state-default" nowrap><message:message
								code="review" /></th>
		
		
	
    			    
 	 </tr>
 	 </thead>
 	 <tbody></tbody>
 	 </table>
</div>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false
					&& visionPlanningConfigurationVb.getPlanningTabsList().size() > 0) {%>
 	document.frmVisionPlanningConfiguration.htxtoffset.value = <%=visionPlanningConfigurationVb.getPlanningTabsList().size()%>
<%-- 	document.frmVisionPlanningConfiguration.htxtoffset.value = <%=planningTabsAC.size()%>; --%>
	
	
	<%int intidx = 0;
 				for (PlanningTabsVb planningTabsVb : visionPlanningConfigurationVb.getPlanningTabsList()) {
 					// for(PlanningTabsVb planningTabsVb : planningTabsAC){
					if (intidx > 0) {%> 
					
			<%-- changeAddImage('<%=intidx - 1%>');  --%>
		<%}%>
		<%if (planningTabsVb.getRecordIndicator() == 1) {
						if ("S".equalsIgnoreCase(strSeverity)
								&& !"QueryResults".equalsIgnoreCase(actionType)) {%>
				addControls(<%=intidx%>,false,false);
			<%} else {%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%} else {%>
			addControls(<%=intidx%>,false,true);
		<%}
					if (planningTabsVb.isChecked()) {%>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
         document.getElementById("txtTabSeq"+<%=intidx%>).value="<%=planningTabsVb.getTabSequence()%>";
         document.getElementById("txtCaption"+<%=intidx%>).value="<%=planningTabsVb.getCaption()%>";
         document.getElementById("txtTemplate"+<%=intidx%>).value="<%=planningTabsVb.getTemplate()%>";
	     <%if (planningTabsVb.getMrlLinesAC().size() != 0) {%>
			<%String mrlLines = "";
						String mrlLinesVal = "";
						for (int i = 0; i < planningTabsVb.getMrlLinesAC()
								.size(); i++) {
							/* NumSubTabVb frNumTab = (NumSubTabVb) planningTabsVb.getOucTypesAC().get(i); */
							mrlLines = mrlLines
									+ planningTabsVb.getMrlLinesAC().get(i)
											.getMrlAttribute() + ",";
							//mrlLinesVal=mrlLinesVal+planningTabsVb.getMrlLinesAC().get(i).getMrlAttributeLevel()+",";
						}

						for (int i = 0; i < 1; i++) {
							mrlLinesVal = mrlLinesVal
									+ planningTabsVb.getMrlLinesAC().get(i)
											.getMrlAttributeLevel() + ",";
						}
						mrlLines = mrlLines.substring(0, mrlLines.length() - 1);
						mrlLinesVal = mrlLinesVal.substring(0,
								mrlLinesVal.length() - 1);%>
		document.getElementById("htxtSelectedMrlLines"+<%=intidx%>).value="<%=mrlLines%>";
		if(document.getElementById("htxtSelectedMrlLines"+<%=intidx%>).value!=""){
			$('#txtMRLLines<%=intidx%>').prop('checked',true);
		}
      	document.getElementById("htxtSelectedMrlLines"+<%=intidx%>).value="<%=mrlLines%>";
      	document.getElementById("htxtSelectedMrlLinesCl"+<%=intidx%>).value="<%=mrlLines%>";
      	
      	document.getElementById("txtMRLLinesLevel"+<%=intidx%>).value="<%=mrlLinesVal%>";
      	
      <%}%>
        <%--  document.getElementById("txtMRLLines"+<%=intidx%>).value="<%=planningTabsVb.getMrlLinesAC()%>"; --%>
         document.getElementById("txtStatus"+<%=intidx%>).value="<%=planningTabsVb.getPtStatus()%>";
         document.getElementById("lstRecordIndicator"+<%=intidx%>).value="<%=planningTabsVb.getRecordIndicator()%>";
     	document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=planningTabsVb.getMaker()!=0?""+planningTabsVb.getMaker():""%>";
		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=planningTabsVb.getVerifier()!=0?""+planningTabsVb.getVerifier():""%>";
         
         document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=planningTabsVb.getDateCreation()%>";
     	 document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=planningTabsVb.getMaker() != 0 ? ""
							+ planningTabsVb.getMaker()
							: ""%>";
 		 document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=planningTabsVb.getVerifier() != 0 ? ""
							+ planningTabsVb.getVerifier()
							: ""%>";
   		 document.getElementById("htxtBalTypes"+<%=intidx%>).value = "<%=planningTabsVb.getPlanningBalType()%>";
   		 document.getElementById("htxtOUCType"+<%=intidx%>).value = "<%=planningTabsVb.getOucType()%>";
		 document.getElementById("htxtSpreadFlag"+<%=intidx%>).value = "<%=planningTabsVb.getSpreadFlag()%>";
		 document.getElementById("htxtPoolRateFlag"+<%=intidx%>).value = "<%=planningTabsVb.getPoolRateFlag()%>";
		 document.getElementById("htxtIntRateFlag"+<%=intidx%>).value = "<%=planningTabsVb.getInterestRateFlag()%>";
 		 document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=planningTabsVb.getDateLastModified()%>";
 		 document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=planningTabsVb.getRecordIndicator()%>";
 		 document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=planningTabsVb.getPtStatus()%>";
		 document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=visionPlanningConfigurationVb.isNewRecord()%>";
		 document.getElementById("htxtSelectedBalTypes" + <%=intidx%>).value="<%=planningTabsVb.getPlanningBalType()%>";
		 document.getElementById("htxtSelectedOucTypes" + <%=intidx%>).value="<%=planningTabsVb.getOucType()%>";
		 var balTypeSize=<%=planningTabsVb.getPlanningBalType().length()%>;
		 if(balTypeSize>0){
	       	document.getElementById("txtBalTypes" + <%=intidx%>).checked = true;
		 }
		 if(document.getElementById("htxtIntRateFlag"+<%=intidx%>).value=="Y"){
			 document.getElementById("htxtSelectedBalTypes" + <%=intidx%>).value =document.getElementById("htxtSelectedBalTypes" + <%=intidx%>).value+","+'NA-I';
			 document.getElementById("htxtBalTypes" + <%=intidx%>).value =document.getElementById("htxtBalTypes" + <%=intidx%>).value+","+'NA-I';
			 
		 }
		 if(document.getElementById("htxtSpreadFlag"+<%=intidx%>).value=="Y"){
			 document.getElementById("htxtSelectedBalTypes" + <%=intidx%>).value =document.getElementById("htxtSelectedBalTypes" + <%=intidx%>).value+","+'NA-S';
			 document.getElementById("htxtBalTypes" + <%=intidx%>).value =document.getElementById("htxtBalTypes" + <%=intidx%>).value+","+'NA-S';
			 
		 }
		 if(document.getElementById("htxtPoolRateFlag"+<%=intidx%>).value=="Y"){
			 document.getElementById("htxtSelectedBalTypes" + <%=intidx%>).value =document.getElementById("htxtSelectedBalTypes" + <%=intidx%>).value+","+'NA-P';
			 document.getElementById("htxtBalTypes" + <%=intidx%>).value =document.getElementById("htxtBalTypes" + <%=intidx%>).value+","+'NA-P';

			 }
		 
		 var oucTypeSize=<%=planningTabsVb.getOucType().length()%>;
		 if(oucTypeSize>0){
	       	document.getElementById("txtOUCType" + <%=intidx%>).checked = true;
		 }
	<%intidx++;
		}
 		if("Validate".equalsIgnoreCase(actionType)){
 			intRecCount = visionPlanningConfigurationVb.getPlanningTabsList().size();
 		}
		if(intRecCount < 10){
			for(intRecCount=intRecCount+1;intRecCount<11;intRecCount++){
			%>
			$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
		<%}}
	}else {%>
		createControls(10, addProfile);
	<%}%>
/* document.getElementById('idPreviousActionType').value = actionType; */

	</script>
	<div id="divOuc" class="x-hide-display"	style="width: 100%; height: auto; overflow: auto;">
 <table width="100%">
	<tr>
	<td style="padding-left:8px">
			<span><input type="image" id="expandtree" src="images/ExpandAllIcon.png" title="<message:message code='expandAll' />"/></span>
			<span><input type="image" id="collapsetree" src="images/CollapseAllIcon.png" title="<message:message code='collapseAll' />"/></span>
			<%-- <span><input type="image" id="btnToggleSelecttree" src="images/CollapseAllIcon.png" title="<message:message code='collapseAll' />"/></span> --%>
			<span><input class="checkbox" type="checkbox" id="btnToggleSelect" /></span>
	</td>
	</tr>
	<tr>
	<td>
		<div class="popupTreeArea">
			<div id="tree">
			</div>
		</div>
	</td>
	</tr>
 </table>
</div>

</div>
<div width="100%" id="divMakerVerifier">
		<div id="addRowGrid">
			<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
		</div>
	  </div>
 </form>
</div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
		<div id="divMakerVerifier1">
 		<div id="divMakerVerifierInner">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (visionPlanningConfigurationVb.getMaker() != 0){%> <%=visionPlanningConfigurationVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=visionPlanningConfigurationVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (visionPlanningConfigurationVb.getMaker() != 0){%> <%=visionPlanningConfigurationVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=visionPlanningConfigurationVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=visionPlanningConfigurationVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=visionPlanningConfigurationVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (visionPlanningConfigurationVb.getVerifier() != 0){%> <%=visionPlanningConfigurationVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=visionPlanningConfigurationVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (visionPlanningConfigurationVb.getVerifier() != 0){%> <%=visionPlanningConfigurationVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=visionPlanningConfigurationVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=visionPlanningConfigurationVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=visionPlanningConfigurationVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
	</div>
	</div>
<%}%>
<%
	if (!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0) {
		if ("F".equalsIgnoreCase(strSeverity)) {
%>
		<script>
		actionType = '<%=ValidationUtil.isValid(visionPlanningConfigurationVb.getPreviousActionType())? visionPlanningConfigurationVb.getPreviousActionType() : actionType%>';
		<% 
		if(exceptionCode.getErrorCode() != 26 && (exceptionCode.getActionType() == "Validate" || exceptionCode.getActionType() == "Approve")){ %>
			actionType = '<%=visionPlanningConfigurationVb.getPreviousActionType()%>';
		<%}%>
		<% if(exceptionCode.getErrorCode() == 26 && exceptionCode.getActionType() == "Approve"){ %>
				actionType = 'QueryResults';
		<%}%>
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
			</script>	
<%
		} else if ("S".equalsIgnoreCase(strSeverity)) {
	%>
		<script>
		$.msgBox({
		    title:"<message:message code='success' javaScriptEscape='true'/>",
		    content:"<%=strResult%>"
		});
		var limit = document.frmVisionPlanningConfiguration.elements.length;
		for (i=0;i<limit;i++) {
			if(actionType=="Validate"){
				document.frmVisionPlanningConfiguration.elements[i].disabled = false;
			
				
			}
			else if(actionType!="Validate"){
				document.frmVisionPlanningConfiguration.elements[i].disabled = true;
				tabs.getItem('tab2').disable();
			}
		}
		if(actionType!="Validate"){
			document.getElementById("divMakerVerifier").style.display='none';
		}
		</script>
<%
	}
	}
	if (!"Clear".equalsIgnoreCase(actionType)
			&& "S".equalsIgnoreCase(strSeverity)) {
%>

<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%
	}
%>
<style>
ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
}
.x-tab-panel-header{
	border:none !important;
}
#header li {
	display: inline;
	border: solid;
	border-width: 1px 1px 0 1px;
	margin: 0 0.5em 0 0;
}
</style>
<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>

<div id="lightcontentreviewpopup" class="white_overlaycontentreviewpopup" style="z-index: 25">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereviewpopup();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"></span>
		</div>
		<div class="slidingDivreviewpopup" style="display: block;background-color:#FFF;width:560px;">
		</div>
	</div>
	<div id="fadecontentreviewpopup" class="black_overlaycontentreviewpopup"></div>
<div id="lightcontentreview" class="white_overlaycontentreview" style="z-index: 25;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px ;  "
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>

<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="visionPlanningConfigurationErrors" /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent" style="z-index: 3;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top: 5px; cursor: pointer;"
			class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message
				code="query" /></span>
	</div>
	<div class="slidingDiv"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>

<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #34549A !important;left: 3%;top:3%;">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>

<%
	if (queryPopupLength > 2) {
%>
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

 $(function(){
	var tree = $("#tree").fancytree("getTree");
	  tree.visit(function(node){
	      var selNodes = tree.getSelectedNodes();
	         // convert to title/key array
	         var selKeys = $.map(selNodes, function(node){
	        	 if(node.hasChildren() == false){
		             var ouc = node.title;
		        	  var sel=ouc.split(" -");
		              var key=sel[0];
		              return key;
	        	 }
	           });
	         document.getElementById("echoSelection2").value=selKeys.join(", ");
	});
}); 
</script>
<%
	}
%>
<style>
span.fancytree-node{
 	margin-top: 0px;
}
.popupTreeArea{
	/* background: repeating-linear-gradient(#eeeeee, #eeeeee 25px, white 25px, white 50px) repeat scroll 0 0 rgba(0, 0, 0, 0); */
}
span.fancytree-title{
	padding-top: 0px;
}
span.fancytree-icon, span.fancytree-checkbox, span.fancytree-radio, span.fancytree-custom-icon{
	margin-top: 0px;
}
.fancytree-exp-e span.fancytree-expander, .fancytree-exp-ed span.fancytree-expander{
	margin-top: 0px;
}
ul.fancytree-container{
	font-size:12px;
}
#lightcontentSelection{
    background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 0%;
    z-index: 25;
    left:5%;
}
.black_overlaycontentselection{
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
</style>
<style>
ul.x-tab-strip-top{
 background-image:none !important;
 background-color:#FFFFFF !important;
 border-bottom:0px solid #8db2e3;
}
.ext-el-mask{
	background-color:transparent;
}
</style>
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
    function fnSubmitFormPlanning(action, formId){
		disableKeyFields(false);
    	var queryString='';
    	queryString = $("#"+formId).serialize();
    	if(ajx_req1){
    		ajx_req1.abort();
    	}
        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
    	 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
    	 	data:queryString,
    	 	beforeSend: function (){
    		 	showProgressBar();
    	 	},complete: function (){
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
    		 },success: function(output) {
    		 	 if(output!="" && output!="0"){
    			 	 var el = document.createElement( 'div' );
    	             el.innerHTML = output;
    	             var out1 = $(el).find('#center').html();
    	             var out2 = $(el).find('#footer').html();
    	             var out3 = $(el).find('#getScript').html();
    	   	      	 $('#getScript').html(out3);
    	             document.getElementById('partfooter').style.display='block';
    	             $('#center').html(out1);
    	   	    	 testScript(); 
    	   	      	 document.getElementById('north').style.display='block';
    	   	      	 document.getElementById('partitle').style.display='block';
    		      }
    			} 
    	  });
    }
    hideProgressBar();
  </script>