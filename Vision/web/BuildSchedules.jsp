<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.BuildSchedulesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.BuildSchedulesVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script src="js/jquery-ui.js"></script>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "QueryResults";
  	String strResult          = "";
  	String strSeverity        = "S";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<BuildSchedulesVb> buildSchedulesList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	BuildSchedulesVb buildSchedulesVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> statusAC = null;
	ArrayList recurringFrequencyArrayC = null;
	ArrayList recurringFrequencyAC = new ArrayList();
	int queryPopupLength = -1;
	String buildRunningStatus = "";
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
			buildSchedulesVb = (BuildSchedulesVb)exceptionCode.getOtherInfo();
			buildSchedulesList = (ArrayList) exceptionCode.getResponse();
		}
	}
	if(request.getAttribute("QueryResults") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("QueryResults");
		buildSchedulesVb = (BuildSchedulesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			buildSchedulesList = (ArrayList) exceptionCode.getResponse();			
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = buildSchedulesList.size();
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
		buildSchedulesVb = (BuildSchedulesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		buildSchedulesList = (ArrayList)exceptionCode.getResponse();
		intRecCount = buildSchedulesList.size();
	}
	intRecCount = buildSchedulesList.size();
	String strLastMove     = "";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = buildSchedulesVb.getTotalRows();
	int index = (buildSchedulesVb.getCurrentPage()==0 ? 1: buildSchedulesVb.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > buildSchedulesVb.getTotalRows() ? buildSchedulesVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ buildSchedulesVb.getTotalRows();
	
	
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
screenVerificationReqd = '<%=buildSchedulesVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isBuildScheduleProfile = true;
dynamicRowsSize = '<%=buildSchedulesList.size()%>';
var intInitIndex = <%if(buildSchedulesList.size()<=0){%>0<%}else{%><%=buildSchedulesList.size() > intDisplaySize ? intDisplaySize : buildSchedulesList.size()-1 %><%}%>;
window.history.forward(-1);
function createControls(intVal, profileAdd,Cnt){
	for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
    if(Cnt=="0"){
		document.getElementById('imgCustomerId0').style.display='none';
		document.getElementById('imgErrorLog0').style.display='none';
    }
}
function addControls(intIndex, buildStatus){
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
	    if(intIndex % 2==0)
			e1.className  = 'row1';
	    else
	    	e1.className  = 'row2';
	    td1.align='center';
	    td2.align='left';
	    td3.align='left';
	    td4.align='left';
	    td5.align='left';
	    td6.align='left';
	    td7.align='center';
	    td8.align='left';
	    td9.align='center';
	    td10.align='center';

	    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";
	    td2.innerHTML= "<label type=text style='color:#000;padding-left:4px' name='txtBuildNo" + intIndex + "' id='txtBuildNo" + intIndex + "'></label>";
	    td3.innerHTML= "<label type=text style='color:#000;padding-left:4px' name='txtCountry" + intIndex + "' id='txtCountry" + intIndex + "'></label>";
	    td4.innerHTML= "<label type=text style='color:#000;padding-left:4px' name='txtLeBook" + intIndex + "' id='txtLeBook" + intIndex + "'></label>";
	    td5.innerHTML= "<label type=text style='color:#000;padding-left:4px' name='txtBuild" + intIndex + "' id='txtBuild" + intIndex + "'></label>";
	    td6.innerHTML= "<label type=text style='color:#000;padding-left:4px' name='txtScheduleDate" + intIndex + "' id='txtScheduleDate" + intIndex + "'></label>";
	    td7.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtSubmitterId" + intIndex + "' id='txtSubmitterId" + intIndex + "'></label>";
	    td8.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;padding-left:4px' name='lstBuildScheduleStatus" + intIndex + "' id='lstBuildScheduleStatus" + intIndex + "'></label>";

	    if(buildStatus == "C"){
		    strInnerHtml ="<img src='images/builddetails.png' class='magimg' id='imgCustomerId"+intIndex+"' style='cursor:default; height:15px;' >";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSupportContact" + intIndex + "' id = 'htxtSupportContact" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtNotify" + intIndex + "' id = 'htxtNotify" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtParallelProcsCount" + intIndex + "' id = 'htxtParallelProcsCount" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtStartTime" + intIndex + "' id = 'htxtStartTime" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtEndTime" + intIndex + "' id = 'htxtEndTime" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDuration" + intIndex + "' id = 'htxtDuration" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreation" + intIndex + "' id = 'htxtDateCreation" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtBuildScheduleStatus" + intIndex + "' id = 'htxtBuildScheduleStatus" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtRecurringFrequency" + intIndex + "' id = 'htxtRecurringFrequency" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtBuildNo" + intIndex + "' id = 'htxtBuildNo" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtCountry" + intIndex + "' id = 'htxtCountry" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLeBook" + intIndex + "' id = 'htxtLeBook" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtBuild" + intIndex + "' id = 'htxtBuild" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtScheduleDate" + intIndex + "' id = 'htxtScheduleDate" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtRecurringFrequency" + intIndex + "' id = 'htxtRecurringFrequency" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSubmitterId" + intIndex + "' id = 'htxtSubmitterId" + intIndex + "'> ";
		    td9.innerHTML = strInnerHtml;
	    }else{
	    	strInnerHtml = "<img src='images/builddetails.png' class='magimg' id='imgCustomerId"+intIndex+"' onClick=\"fnShowDetails("+ intIndex +")\" style='cursor:pointer; height:15px;' >";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSupportContact" + intIndex + "' id = 'htxtSupportContact" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtNotify" + intIndex + "' id = 'htxtNotify" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtParallelProcsCount" + intIndex + "' id = 'htxtParallelProcsCount" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtStartTime" + intIndex + "' id = 'htxtStartTime" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtEndTime" + intIndex + "' id = 'htxtEndTime" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDuration" + intIndex + "' id = 'htxtDuration" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreation" + intIndex + "' id = 'htxtDateCreation" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtBuildScheduleStatus" + intIndex + "' id = 'htxtBuildScheduleStatus" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> "; 
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtRecurringFrequency" + intIndex + "' id = 'htxtRecurringFrequency" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtBuildNo" + intIndex + "' id = 'htxtBuildNo" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtCountry" + intIndex + "' id = 'htxtCountry" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLeBook" + intIndex + "' id = 'htxtLeBook" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtBuild" + intIndex + "' id = 'htxtBuild" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtScheduleDate" + intIndex + "' id = 'htxtScheduleDate" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtRecurringFrequency" + intIndex + "' id = 'htxtRecurringFrequency" + intIndex + "'> ";
		    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSubmitterId" + intIndex + "' id = 'htxtSubmitterId" + intIndex + "'> ";
		    td9.innerHTML = strInnerHtml;
		    }
	    
		if(buildStatus == "E" || buildStatus == "I"){
	    	td10.innerHTML= "<img src='images/logdetails.gif' class='magimg' id='imgErrorLog"+intIndex+"' onClick=\"fnDownloadBuildFile("+ intIndex + ")\" style='cursor:pointer; height:15px;' >";
		}else{
	    	td10.innerHTML= "<img src='images/logdetails.gif' class='magimg' id='imgErrorLog"+intIndex+"' style='height:15px;cursor:default;' >";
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
	fnSubmitForm("queryBuildSchedules.html","frmBuildSchedules");
}
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearBuildSchedule.html","frmBuildSchedules");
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
function disableKeyFields(v){}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	document.getElementById("txtCountry").value="";
	document.getElementById("txtLeBook").value="";
	document.getElementById("txtBuildNumber").value="";
	document.getElementById("txtBuildName").value="";
	document.getElementById("txtCurrentPageTmp").value = 1;
	fnSubmitForm("clearBuildSchedule.html","frmBuildSchedules");
}
var ajx_req1;
function fnShowDetails(index){
		var queryString='';
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		showProgressBar();
		queryString=queryString+'buildNumber='+document.getElementById("txtBuildNo" + index).innerHTML;
		queryString=queryString+'&country='+document.getElementById("txtCountry"+index).innerHTML;
		queryString=queryString+'&leBook='+document.getElementById("txtLeBook"+index).innerHTML;
		queryString=queryString+'&build='+document.getElementById("txtBuild" + index).innerHTML;
		queryString=queryString+'&scheduledDate='+document.getElementById("txtScheduleDate" + index).innerHTML;
		queryString=queryString+'&submitterId='+document.getElementById("txtSubmitterId" + index).innerHTML;
		queryString=queryString+'&buildScheduleStatus='+document.getElementById("htxtBuildScheduleStatus" + index).value;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'BuildScheduleDetails.html?',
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
					var dataH=cenH - (tabH);
					buildScheduleDetailsDataT= $('#frmBuildScheduleDetails > #detailsGridtableID').dataTable( {
						    "scrollY":"280px",
					 		"scrollCollapse": true,
					 		"paging": false,
					 		"searching": false,
					 		"info": false,
					 		"ordering": false,
					 		"destroy": false,
							"bAutoWidth": false,
					        "columns": [
					                  { width: "5%" },
					                  { width: "5%" },
					                  { width: "12%" },
					                  { width: "12%" },
					                  { width: "30%" },
					                  { width: "8%" },
					                  { width: "35%" }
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
		});
}
function fnErrorLog(){
	var queryString='';
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'listFilesFromFtp.html?groupBy='+"Date"+"&downloadType="+2,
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
	 	  },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function fnAdd(){
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'BuildSchedulesAdd.html?screenName='+"Add",
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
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
	  	},
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmBuildSchedules.txtCountry.value = updateRestCountry;
			document.frmBuildSchedules.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmBuildSchedules.txtLeBook.value = updateRestLeBook;
			document.frmBuildSchedules.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}
var pageLoadTime = new Date();
var DBDate = "<%=buildSchedulesVb.getDbDateTime()%>";
/* function fnSubmitForm(){
	document.frmBuildSchedules.method="POST";
	document.frmBuildSchedules.submit();
	showProgressBar();
} */
function fnTerminate(){
	if(document.getElementById("buildCron").innerHTML.indexOf("Running")<0){
		showAlert("<message:message code='build' javaScriptEscape='true' />", "<message:message code='alertBuildEngineIsNotRunning' javaScriptEscape='true' />", 'error', '');
		return;
	}
	var flag = false;
	var recordCnt = document.frmBuildSchedules.htxtoffset.value;
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			flag = true;
			var buildScheduleStatus = document.getElementById("htxtBuildScheduleStatus"+index).value;
			if(buildScheduleStatus  != "I"){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertYouCanOnlyTerminateRunningBuilds' javaScriptEscape='true' />", 'error', '');
				return;
			}
		}
	}
	if(!flag){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return;
	}
	fnSubmitForm("terminateBuild.html","frmBuildSchedules");
}
function fnDelete(){
	var flag = false;
	var recordCnt = document.frmBuildSchedules.htxtoffset.value;
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			flag = true;
			var currentTime = new Date();
			var diff = currentTime -  pageLoadTime;
			var dbDate = parseDateAndTime(DBDate);
			var schDate = parseDateAndTime(document.getElementById("txtScheduleDate" + index).innerHTML);
			if(((schDate - dbDate) + diff) <  (2*60*1000) && !"E" == document.getElementById("htxtBuildScheduleStatus" + index).value){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotDeleteBuildScheduledToRunInLessThanMinutes' javaScriptEscape='true' />", 'error', '');
				return; 
			}
		}
	}
	if(!flag){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return;
	}
	fnSubmitForm("deleteBuild.html","frmBuildSchedules");
}
function fnReInitiate(){
	var flag = false;
	var recordCnt = document.frmBuildSchedules.htxtoffset.value;
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			flag = true;
			var buildScheduleStatus = document.getElementById("htxtBuildScheduleStatus"+index).value;
			if(!(buildScheduleStatus == "K" || buildScheduleStatus == "E")){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertYouCanReInitiateBuildsWithStatusErroredOrTerminated' javaScriptEscape='true' />", 'error', '');
				return;
			}
		}
	}
	if(!flag){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return;
	}
	fnSubmitForm("reInitiateBuild.html","frmBuildSchedules");
}
function fnModify(){
	var selectedCount = 0;
	var selectedRecord = 0;
	var recordCnt = document.frmBuildSchedules.htxtoffset.value;
   	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	for(var index=0; index< recordCnt; index++){
		if(document.getElementById("chk"+index).checked){
			selectedCount++;
			selectedRecord = index; 
			var buildScheduleStatus = document.getElementById("htxtBuildScheduleStatus"+index).value;
			if(!(buildScheduleStatus == "P" || buildScheduleStatus == "E")){
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertYouCanModifyBuildsWithStatusPendingOrError' javaScriptEscape='true' />", 'error', '');
				return;
			}
			if(!(buildScheduleStatus == "E")){
				var currentTime = new Date();
				var diff = currentTime -  pageLoadTime;
				var dbDate = parseDateAndTime(DBDate);
				var schDate = parseDateAndTime(document.getElementById("txtScheduleDate" + index).innerHTML);
				if( ((schDate - dbDate) + diff) <  (2*60*1000) ){
					showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotModifyBuildScheduledToRunInLessThanMinutes' javaScriptEscape='true' />", 'error', '');
					return; 
				}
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
	showProgressBar();
	document.getElementById('lightcontentSelection').style.display='block';
	document.getElementById('fadecontentSelection').style.display='block';
	var queryString = '';
	queryString=queryString+'buildNumber='+document.getElementById("txtBuildNo" + selectedRecord).innerHTML;
	queryString=queryString+'&country='+document.getElementById("txtCountry"+selectedRecord).innerHTML;
	queryString=queryString+'&leBook='+document.getElementById("txtLeBook"+selectedRecord).innerHTML;
	queryString=queryString+'&build='+document.getElementById("txtBuild" + selectedRecord).innerHTML;
	queryString=queryString+'&scheduledDate='+document.getElementById("txtScheduleDate" + selectedRecord).innerHTML;
	queryString=queryString+'&submitterId='+document.getElementById("txtSubmitterId" + selectedRecord).innerHTML;
	queryString=queryString+'&buildScheduleStatus='+document.getElementById("htxtBuildScheduleStatus" + selectedRecord).value;
	queryString=queryString+'&supportContact='+document.getElementById("htxtSupportContact" + selectedRecord).value;
	queryString=queryString+'&notify='+document.getElementById("htxtNotify" + selectedRecord).value;
	queryString=queryString+'&parallelProcsCount='+document.getElementById("htxtParallelProcsCount" + selectedRecord).value;
	queryString=queryString+'&startTime='+document.getElementById("htxtStartTime" + selectedRecord).value;
	queryString=queryString+'&endTime='+document.getElementById("htxtEndTime" + selectedRecord).value;
	queryString=queryString+'&duration='+document.getElementById("htxtDuration" + selectedRecord).value;
	queryString=queryString+'&recurringFrequency='+document.getElementById("htxtRecurringFrequency" + selectedRecord).value;
	queryString=queryString+'&screenName='+"Modify";
		
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'BuildSchedulesAdd.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 async:false,
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});	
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
	var recordCnt = document.frmBuildSchedules.htxtoffset.value;
	if(recordCnt<=0){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertFileNotFoundOnTheRemoteServer' javaScriptEscape='true' />", 'error', '');
		return;
	}
	$('#txtBuildNoLog').val(document.getElementById("txtBuildNo" + idx).innerHTML);
	$('#txtBuildNameLog').val(document.getElementById("txtBuild" + idx).innerHTML);
	var queryString = $("form#frmBuildSchedules").serialize();
	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	    url: "downloadBuildError.html",
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    cache: false,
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
		},
    data:queryString,
    success: function (data, textStatus ){
    	var fileNames = document.getElementById("txtBuild" + idx).innerHTML;
    	var buildCountry = document.getElementById("txtCountry" + idx).innerHTML;
    	var buildLeBook =  document.getElementById("txtLeBook" + idx).innerHTML;
    	var startTime = document.getElementById("txtScheduleDate" + idx).innerHTML;
    	if(startTime.indexOf(" ") >0){
    		startTime = startTime.substring(0,startTime.indexOf(" "));
    	}
    	startTime = startTime.substring(6)+ "-" + startTime.substring(3, 5) + "-" +  startTime.substring(0 , 2);
        fileName = fileNames+"_"+buildCountry+"_"+buildLeBook+"_"+startTime+".log.txt";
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
	fnSubmitForm("startBuildCron.html","frmBuildSchedules");
}

$(document).ready(function(){
	var cenH=$('#center').parent().height();
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	
	if($('#tableID').length>0){
		tabH=$('#tableID').height()+22;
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
	
	var dataH=cenH - (tabH + pagH + mvH + disTabH+5); 
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;
	table=$('.display').dataTable( {
		"scrollY":""+dataH+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
        "columns": [
                  { width: "3%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "12%" },
                  { width: "15%" },
                  { width: "10%" },
                  { width: "30%" },
                  { width: "8%" },
                  { width: "8%" }
              ]
	     });
	if($('.dataTables_scrollBody').length>0){
    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
    }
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
});
</script>
<form method="POST" name="frmBuildSchedules" id="frmBuildSchedules">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=buildSchedulesVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=buildSchedulesVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=buildSchedulesVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" id="htxtoffset" value="<%=buildSchedulesList.size()%>">
	<input type="hidden" id="txtCronStatus" name="cronStatus" value="<%=buildSchedulesVb.getCronStatus()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="currentPage" id="txtCurrentPageTmp" value="<%=buildSchedulesVb.getCurrentPage() %>"/>
	
	<input type="hidden" id="txtBuildNoLog" name="txtBuildNoLog"/>
	<input type="hidden" id="txtBuildNameLog" name="txtBuildNameLog"/>
		
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td nowrap><message:message code="buildNo" /></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="buildNumber" style="width: 300px; text-align: right;"
				maxlength="6" id="txtBuildNumber" value="<%=buildSchedulesVb.getBuildNumber()%>" onkeypress="return blockNonNumbers(this, event, false, false);">
			</td>
			<td nowrap><message:message code="buildName" /></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="build" style="width: 300px;text-align: left;text-transform: uppercase"
				maxlength="20" id="txtBuildName" value="<%=buildSchedulesVb.getBuild()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterOnlyAlpha(event, this); ">
				<img src="images/nav_screen_23.png" class='magimg' id='imgMrlAttribute' onclick="fnProgram('txtBuildName', '', '<message:message code='buildName' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="country" /></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 300px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=buildSchedulesVb.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td id="tdID"><message:message code="leBook" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 300px;"
				maxlength="2" id="txtLeBook" value="<%=buildSchedulesVb.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="buildEngine" /></td>
			<td id="tdID">
				<%if(buildSchedulesVb.getCronStatus().indexOf("Stopped") >-1){ %>
					<label style="color: Red;" id="buildCron"><message:message code="stopped" /></label>
				<%}else if(buildSchedulesVb.getCronStatus().indexOf("Stopping") >-1){%>
					<label style="color: #FF8000;" id="buildCron"><message:message code="stopping" /></label>
				<%}else if(buildSchedulesVb.getCronStatus().indexOf("Running") >-1){%>
					<label style="color: green;" id="buildCron"><message:message code="running" /></label>
				<%}else if(buildSchedulesVb.getCronStatus().indexOf("Not Responding") >-1){%>
					<label style="color: #5F04B4;" id="buildCron"><message:message code="notResponding" /></label>
				<%}%>
			</td>
			<%if(buildSchedulesVb.getCronStatus().indexOf("Stopped") > -1){%>
				<td>
					<a href="#" class="button corn" style="width: 60px !important;" title="<message:message code="startCron" />" onclick="startCron()"><message:message code="startCron" /></a>				
				</td>
			<%}%>
		</tr>		
	</table>
	  	   <table class="display" id="gridtableID">
            <thead>
                 <tr>
					<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
			        <th style="width:6%" class="ui-state-default" nowrap><message:message code="buildNo" /></th>
			        <th style="width:6%" class="ui-state-default" nowrap><message:message code="country" /></th>
			        <th style="width:6%" class="ui-state-default" nowrap><message:message code="leBook" /></th> 
			        <th style="width:12%" class="ui-state-default" nowrap><message:message code="buildName" /></th>
			        <th style="width:15%" class="ui-state-default" nowrap><message:message code="scheduleDataAndTime" /></th>  
			        <th style="width:10%" class="ui-state-default" nowrap><message:message code="submitterId" /></th>
			        <th style="width:30%" class="ui-state-default" nowrap><message:message code="status" /></th>
			        <th style="width:8%" class="ui-state-default" nowrap><message:message code="details" /></th>
			        <th style="width:8%" class="ui-state-default" nowrap><message:message code="logs" /></th>
	           </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && buildSchedulesList.size() > 0 ){%>
	document.frmBuildSchedules.htxtoffset.value = <%=buildSchedulesList.size()%>
	<%int intidx = 0;
	for(BuildSchedulesVb buildSchedulesTempVb : buildSchedulesList){%>
			addControls(<%=intidx%>, '<%=buildSchedulesTempVb.getBuildScheduleStatus()%>');
         	document.getElementById("txtBuildNo" + <%=intidx%>).innerHTML = "<%=buildSchedulesTempVb.getBuildNumber()%>";
			document.getElementById("txtCountry"+<%=intidx%>).innerHTML = "<%=buildSchedulesTempVb.getCountry()%>";
			document.getElementById("txtLeBook"+<%=intidx%>).innerHTML = "<%=buildSchedulesTempVb.getLeBook()%>";
         	document.getElementById("txtBuild" + <%=intidx%>).innerHTML = "<%=buildSchedulesTempVb.getBuild()%>";
         	document.getElementById("txtScheduleDate" + <%=intidx%>).innerHTML = "<%=buildSchedulesTempVb.getScheduledDate()%>";
         	document.getElementById("txtSubmitterId" + <%=intidx%>).innerHTML = "<%=buildSchedulesTempVb.getSubmitterId()%>";
         	document.getElementById("lstBuildScheduleStatus" + <%=intidx%>).innerHTML = "<%=getSubTabDescription(statusAC, buildSchedulesTempVb.getBuildScheduleStatus())%>";
         	document.getElementById("htxtBuildScheduleStatus" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getBuildScheduleStatus()%>";
         	document.getElementById("htxtSupportContact" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getSupportContact()%>";
         	document.getElementById("htxtNotify" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getNotify()%>";
         	document.getElementById("htxtParallelProcsCount" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getParallelProcsCount()%>";
         	document.getElementById("htxtStartTime" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getStartTime()%>";
         	document.getElementById("htxtEndTime" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getEndTime()%>";
         	document.getElementById("htxtDuration" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getDuration()%>";
         	document.getElementById("htxtDateCreation" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getDateCreation()%>";
         	document.getElementById("htxtDateLastModified" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getDateLastModified()%>";
         	document.getElementById("htxtRecurringFrequency" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getRecurringFrequency()%>";
         	document.getElementById("htxtBuildNo" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getBuildNumber()%>";
			document.getElementById("htxtCountry"+<%=intidx%>).value = "<%=buildSchedulesTempVb.getCountry()%>";
			document.getElementById("htxtLeBook"+<%=intidx%>).value = "<%=buildSchedulesTempVb.getLeBook()%>";
         	document.getElementById("htxtBuild" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getBuild()%>";
         	document.getElementById("htxtScheduleDate" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getScheduledDate()%>";
         	document.getElementById("htxtSubmitterId" + <%=intidx%>).value = "<%=buildSchedulesTempVb.getSubmitterId()%>";
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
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
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
</form>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=buildSchedulesVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmBuildSchedules.txtMainPageTotalRows.value = 0;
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
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #34549A !important;left: 3%;top:5%;width:95%;margin:auto !important;">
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