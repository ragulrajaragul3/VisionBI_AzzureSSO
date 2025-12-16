<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.BudgetForecastVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.VisionPlanningDataEntryVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.AccountOfficersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%
	/* JSP Variables Initialisation */
  	String strResult       = "";
	String actionType = "Clear";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	int intTabCount        = 0;
	String noOfDaysInYear="";
	int cols=0;
	int colsflag=0;
	NumSubTabVb vObjTab= null;
	AlphaSubTabVb vObjAlphaTab = null;
	AccountOfficersVb vObjAccountOfficers = null;
	VisionPlanningDataEntryVb vObjDataEntry = null;
	VisionPlanningDataEntryVb vObjTabDataEntry = null;
	BudgetForecastVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	ArrayList<AlphaSubTabVb> monthAC = new ArrayList();
	ArrayList<VisionPlanningDataEntryVb> temAC = new ArrayList();
	ArrayList<VisionPlanningDataEntryVb> tabsArrayC = new ArrayList();
	ArrayList<NumSubTabVb> balanceTypeAC = new ArrayList();
	ArrayList planningDataAC = new ArrayList();
	ArrayList<VisionPlanningDataEntryVb> vObjTemplate = new ArrayList();
	ArrayList<VisionPlanningDataEntryVb> vObjmrlTabTempVal = new ArrayList();
	ArrayList<VisionPlanningDataEntryVb> vObjmrlTabTemp2 = new ArrayList();
	ArrayList<VisionPlanningDataEntryVb> vObjmrlTabTemp3 = new ArrayList();
	ArrayList<VisionPlanningDataEntryVb> vObjmrlprodTab = new ArrayList();
	ArrayList labelsAC = new ArrayList();
	ArrayList dataSourceAC = new ArrayList();
	ArrayList visionSbuAC = new ArrayList();
	ArrayList accountOfficersAC = new ArrayList();
	ArrayList tabAC = new ArrayList();
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new BudgetForecastVb();
	}
	if(session.getAttribute("pageLoadValues") != null){
		List queryList = (ArrayList)session.getAttribute("pageLoadValues");
		exceptionCode = (ExceptionCode)queryList.get(0);
		if( (exceptionCode.getErrorCode()==1) && (exceptionCode.getOtherInfo()!=null) && (!"MODIFY".equalsIgnoreCase(exceptionCode.getActionType())) && (!"Submit".equalsIgnoreCase(exceptionCode.getActionType())) && (!"APPROVE".equalsIgnoreCase(exceptionCode.getActionType())) && (!"REJECT".equalsIgnoreCase(exceptionCode.getActionType())) ){
			arrListMain = (ArrayList)exceptionCode.getOtherInfo();
			intRecCount = arrListMain.size();
			dataSourceAC = (ArrayList) arrListMain.get(0);
			monthAC = (ArrayList) arrListMain.get(1);
			labelsAC = (ArrayList) arrListMain.get(2);
			balanceTypeAC = (ArrayList) arrListMain.get(3);	
			temAC = (ArrayList) arrListMain.get(4);	
			tabsArrayC= (ArrayList) arrListMain.get(5);	
			planningDataAC= (ArrayList) arrListMain.get(6);	
			tabAC = (ArrayList) arrListMain.get(7);	
			intTabCount=tabAC.size();
			noOfDaysInYear = (String) arrListMain.get(8);	
			visionSbuAC= (ArrayList) arrListMain.get(9);	
			accountOfficersAC= (ArrayList) arrListMain.get(10);	
			vObjMain = (BudgetForecastVb) exceptionCode.getRequest();
			intRecCount = arrListMain.size();
			if(planningDataAC.size()>=1){
				for (Ctr = 0; Ctr < planningDataAC.size(); Ctr++){
					vObjmrlTabTempVal = (ArrayList) planningDataAC.get(Ctr);
					vObjmrlTabTempVal.get(0).getTabId();
					vObjmrlTabTempVal.get(0).getTemplateId();
					if(vObjmrlTabTempVal.get(0).getTemplateId()==3){
						vObjmrlTabTemp2 = (ArrayList) planningDataAC.get(Ctr);
					}else if(vObjmrlTabTempVal.get(0).getTemplateId()==2){
						vObjmrlTabTemp3 = (ArrayList) planningDataAC.get(Ctr);
					}else if(vObjmrlTabTempVal.get(0).getTemplateId()==1){
						vObjmrlprodTab = (ArrayList) planningDataAC.get(Ctr);
					}
				}
			}
			for (Ctr = 0; Ctr < labelsAC.size(); Ctr++){
				vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC.get(Ctr);
			}
		}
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
	}
	if(session.getAttribute("userDetails")!=null){
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	}
%>

<%!
private String appendZero(int id){
	return id<=9? "0"+id:""+id;
}
private ArrayList getTabsData(ArrayList  planningFullData, int templateId, int tabId){
	ArrayList tabsData = new  ArrayList();
	for(int idx= 0; idx<planningFullData.size(); idx++){
		ArrayList temList = (ArrayList)planningFullData.get(idx);
		if(temList!=null && !temList.isEmpty()){
			VisionPlanningDataEntryVb tempVb = (VisionPlanningDataEntryVb)temList.get(0);
			if(tempVb.getTemplateId() == templateId && tempVb.getTabId() == tabId){
				return temList;
			}
		}	
	}
	return tabsData;
}
%>
<script type="text/javascript" src="js/PlanningTemplateTabA.js"></script>
<script type="text/javascript" src="js/PlanningTemplateTabBC.js"></script>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script type="text/javascript" src="js/dataTables.fixedColumns.min.js"></script>
<script>

	var tmpCollection =new Array();
	<%for(int i = 0; i < labelsAC.size(); i++) {
	%>
		var tmp =new Object();
		tmp.templateId =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).getTemplateId()%>"; 
		tmp.isCustRateFlag =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).isCustRateFlag()%>"; 
		tmp.isPoolRateFlag =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).isPoolRateFlag()%>"; 
		tmp.isSpreadFlag =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).isSpreadFlag()%>"; 
		tmp.calcType =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).getCalcType()%>"; 
		tmp.calcFormala =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).getCalcFormala()%>"; 
		tmp.columnNames =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).getColumnNames()%>"; 
		tmp.startMonth =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).getStartMonth()%>"; 
		tmp.endMonth =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).getEndMonth()%>"; 
		tmp.products =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).getProducts()%>";
		tmp.ytd =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).getYtd()%>";
		tmp.sesYtd =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).getSesYtd()%>";
		tmp.labelMonth =  "<%=((VisionPlanningDataEntryVb)labelsAC.get(i)).getLabelMonth()%>";
		tmpCollection[<%= i %>] = tmp;
	<%}%>
	var visionPlanDataACSize=<%=labelsAC.size()%>;
	var noOfDaysInYear="<%=noOfDaysInYear%>";
	var tabsArrayC=<%=tabsArrayC.size()%>;

	
function lightclose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('.slidingDivSelection').html('');
	$('body > #commonOverlay').remove();
}
function fnAddComma1(varObj, maxafter){
	var maxafter = 2;
	var strAmount = varObj;
	if(strAmount == "null"){
		strAmount='';
	}
	if(!stringHasValue(strAmount)){return varObj;}
	if (strAmount.length > 0 &&  strAmount.indexOf(".") < 0 ){
		strAmount  = strAmount + "." + addZeros1(maxafter);
		varObj = strAmount;
	}
	if (strAmount.length > 0 &&  strAmount.indexOf(".") >= 0 && strAmount.substring(strAmount.indexOf(".")+1,strAmount.length).length <5){
		strAmount = strAmount.substring(0,strAmount.indexOf(".")) + strAmount.substring(strAmount.indexOf("."),strAmount.length) 
			+ addZeros1(maxafter - strAmount.substring(strAmount.indexOf(".")+1,strAmount.length).length);
		varObj = strAmount;
	}
	varObj = Number(varObj).toFixed(2);
	return commaSplitMinus1(varObj);
}
function lightPopCloseSelection(){
 $.msgBox({
    title:"<message:message code='vision' javaScriptEscape='true' />",
    content:"<message:message code='doYouWantToCloseTheWindow' javaScriptEscape='true' />",
    type: "confirm",
    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
    success: function (result) {
        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
     	   document.getElementById('lightcontentSelection').style.display='none';
     	   document.getElementById('fadecontentSelection').style.display='none';
     	   $('.slidingDivSelection').html('');
     	   $('body > #commonOverlay').remove();
        }
    }
  });
}

var tabs;
var tabObj=new Array(10);
function tabGrid(gridID,templateID){
	var tabCount=<%=intTabCount%>;
	var table1=null;
	if(tabCount>0){
		var popH=$('.slidingDivSelection').height();
		var tabH=$('.slidingDivSelection > #tableID').height();
		var tabH1=$('.slidingDivSelection > div > #btnSaveClose').height();;
		var dataH=popH - (tabH + tabH1 + 100);
		
		if($("#tab"+gridID+" >  #gridtableID_wrapper").length>0){
			 tabObj[gridID].fnAdjustColumnSizing(false);
			 var t = setTimeout(function () {
				 tabObj[gridID].fnAdjustColumnSizing(false);
				 }, 10);  
		}else{
		 	table1= $('#tab'+gridID+' > .x-panel-bwrap > .x-panel-body > #tab'+gridID+' > #gridtableID').dataTable( {
				"scrollY":""+dataH+"px",
				"scrollX":"230%",
				"scrollCollapse": true,
				"paging": false,
				"searching": false,
				"info": false,
				"ordering": false,
				"destroy": false, 
	            "bAutoWidth":false
				
			  });
		 	tabObj[gridID] = table1;
		 	
		 	if(templateID=="1" || templateID=="2"){
		 		 new $.fn.dataTable.FixedColumns( tabObj[gridID], {
			       leftColumns: 2
			     });
		 	}else{
		 		 new $.fn.dataTable.FixedColumns( tabObj[gridID], {
			       leftColumns: 1
			     });
		 	}
		 	
		}
			
	}	
}
$(window).resize(function(){
	var activeTab = tabs.getActiveTab();
	var idx = tabs.items.indexOf(activeTab);
	 if(tabObj[idx]!=null){
	 	 tabObj[idx].fnAdjustColumnSizing(false);
	 	var t = setTimeout(function () { tabObj[idx].fnAdjustColumnSizing(false);}, 10); 
	 }
});

/*******************************************************************************************************************************************************************************************************************************************************************************************************************************/

function submitRecord(){
	 $.msgBox({
	       title:"Submit",
	       content:"<message:message code='doYouWantToSubmit' javaScriptEscape='true' />",
	       type: "confirm",
	       buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	       success: function (result) {
	           if (result == "<message:message code='yes' javaScriptEscape='true' />") {
	        	 doSubmitApp();
	           }
	       }
	  });
}	

function doSubmitApp(){
	if(ajx_req1){
	  	ajx_req1.abort();
   	 }
   	var operation = "Submit";
   	var planYear ='';
    var planOuc ='';
   	var planDataSource ='';
   	var accountOfficer ='';
   	var visionSbu ='';
    var field1 ='';
   	var oucStatus ='';
   	
	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	var queryString='';
	queryString=queryString+'planYear='+planYear;
	queryString=queryString+'&planOuc='+planOuc;
	queryString=queryString+'&planDataSource='+planDataSource;
	queryString=queryString+'&accountOfficer='+accountOfficer;
	queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'submitForecastPlanningModule.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
       		showProgressBar();
    	  },complete: function (){
          	hideProgressBar();
          	addButtons(operation,oucStatus);
   	      },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	  var el = document.createElement( 'div' );
	             	  el.innerHTML = output;
                  var suc = $(el).find('#strSResult').val();
	              var fail = $(el).find('#strEResult').val();
	              var date = $(el).find('#tmpDate').val();
	              var mkr = $(el).find('#tmpMaker').val();
	              if(mkr==0)
	            	  mkr='';
	              var vrf = $(el).find('#tmpVerifier').val();
	              if(vrf==0)
	            	  vrf='';
	              var planOuc = document.getElementById('planOuc').value;
	             
	              if (stringHasValue(suc)){
	            		
		             	$('.'+planOuc+'').find('td:eq(1)').html('<img src="images/subforApproval.png">Submitted for Approval');
		             	$('.'+planOuc+'').find('td:eq(1)').attr('id','30');
		             	
		             	$('.'+planOuc+'').find('td:eq(2)').html(mkr);
		             	$('.'+planOuc+'').find('td:eq(2)').attr('id','makr30');

		             	$('.'+planOuc+'').find('td:eq(3)').html(vrf);
		             	$('.'+planOuc+'').find('td:eq(3)').attr('id','verf30');

		             	$('.'+planOuc+'').find('td:eq(4)').html('<td>'+date+'<td>');
		             	$('.'+planOuc+'').attr('onclick','fnVisionPlanningPop(this,30)');

		             	$('#getHeadContent').find('td:eq(2)').html(mkr);
		             	$('#getHeadContent').find('td:eq(3)').html(vrf);
		             	$('#getHeadContent').find('td:eq(4)').html(date);
			             
	            		$.msgBox({
	    				    title:"<message:message code='success' javaScriptEscape='true'/>",
	    				    content:suc
	    				});
	    				
	    				$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td').css('display','none'); 
	    				  <%for (Ctr = 0; Ctr < tabAC.size(); Ctr++){
				       			vObjTab = (NumSubTabVb) tabAC.get(Ctr);%>
				       			tabs.getItem('tab<%=Ctr+1%>').disable();
						<%}%> 
	    				addButtons('SUCCESS',oucStatus);
	           	  }else{
	    				showAlert("<message:message code='error' javaScriptEscape='true' />", fail, "error", '');
	    				addButtons('ERROR',oucStatus);
	              }
		      }
 			}
	  });
}  

function rejectRecord(){
 	if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var operation = "REJECT";
   	var planYear ='';
    var planOuc ='';
   	var planDataSource ='';
   	var accountOfficer ='';
   	var visionSbu ='';
   	var oucStatus ='';
   	var field1 ='';
   	
	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	var queryString='';
	queryString=queryString+'planYear='+planYear;
	queryString=queryString+'&planOuc='+planOuc;
	queryString=queryString+'&planDataSource='+planDataSource;
	queryString=queryString+'&accountOfficer='+accountOfficer;
	queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'rejectForecastPlanningModule.html?'+queryString,
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  beforeSend: function (){
       	showProgressBar();
      },complete: function (){
        hideProgressBar();
        addButtons(operation,oucStatus);
   	  },success: function(output) {
	 	 if(output!="" && output!="0"){
		 	  var el = document.createElement( 'div' );
             	  el.innerHTML = output;
              var suc = $(el).find('#strSResult').val();
              var fail = $(el).find('#strEResult').val()
              var date = $(el).find('#tmpDate').val();
              var mkr = $(el).find('#tmpMaker').val();
              if(mkr==0)
            	  mkr='';
              var vrf = $(el).find('#tmpVerifier').val();
              if(vrf==0)
            	  vrf='';
              var planOuc = document.getElementById('planOuc').value;
              if (stringHasValue(suc)){

	             	$('.'+planOuc+'').find('td:eq(1)').html('<img src="images/inProgress.png">Work in Progress');
	             	$('.'+planOuc+'').find('td:eq(1)').attr('id','20');
	             	
	             	$('.'+planOuc+'').find('td:eq(2)').html(mkr);
	             	$('.'+planOuc+'').find('td:eq(2)').attr('id','makr20');

	             	$('.'+planOuc+'').find('td:eq(3)').html(vrf);
	             	$('.'+planOuc+'').find('td:eq(3)').attr('id','verf20');

	            	$('#getHeadContent').find('td:eq(2)').html(mkr);
	             	$('#getHeadContent').find('td:eq(3)').html(vrf);
	             	$('#getHeadContent').find('td:eq(4)').html(date);
		        
	             	$('.'+planOuc+'').find('td:eq(4)').html('<td>'+date+'<td>');
	             	$('.'+planOuc+'').attr('onclick','fnVisionPlanningPop(this,20)');
	             	
            		$.msgBox({
    				    title:"<message:message code='success' javaScriptEscape='true'/>",
    				    content:suc
    				});
    				$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td').css('display','none'); 
    				  <%for (Ctr = 0; Ctr < tabAC.size(); Ctr++){
			       			vObjTab = (NumSubTabVb) tabAC.get(Ctr);%>
			       			tabs.getItem('tab<%=Ctr+1%>').disable();
					<%}%> 
					addButtons('SUCCESS',oucStatus);
           	  }else{
    				showAlert("<message:message code='error' javaScriptEscape='true' />", fail, "error", '');
    				addButtons('ERROR',oucStatus);
              }
	      }
		}
	  });
}

function approveRecord(){
 	if(ajx_req1){
	  	ajx_req1.abort();
   	 }
   	var operation = "APPROVE";
    var planYear ='';
    var planOuc ='';
   	var planDataSource ='';
   	var accountOfficer ='';
   	var visionSbu ='';
   	var oucStatus ='';
   	var field1 ='';
   	
	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	var queryString='';
	queryString=queryString+'planYear='+planYear;
	queryString=queryString+'&planOuc='+planOuc;
	queryString=queryString+'&planDataSource='+planDataSource;
	queryString=queryString+'&accountOfficer='+accountOfficer;
	queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'approveForecastPlanningModule.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
        	 showProgressBar();
     	  },complete: function (){
	       	hideProgressBar();
    	  },success: function(output) {
	 	    if(output!="" && output!="0"){
		 	  var el = document.createElement( 'div' );
             	  el.innerHTML = output;
              var suc = $(el).find('#strSResult').val();
              var fail = $(el).find('#strEResult').val();
              var date = $(el).find('#tmpDate').val();
              var mkr = $(el).find('#tmpMaker').val();
              if(mkr==0)
            	  mkr='';
              var vrf = $(el).find('#tmpVerifier').val();
              if(vrf==0)
            	  vrf='';
              var planOuc = document.getElementById('planOuc').value;
              if (stringHasValue(suc)){

	            	$('.'+planOuc+'').find('td:eq(1)').html('<img src="images/inComplete.gif">Approved and Locked');
	             	$('.'+planOuc+'').find('td:eq(1)').attr('id','40');
	             	
	             	$('.'+planOuc+'').find('td:eq(2)').html(mkr);
	             	$('.'+planOuc+'').find('td:eq(2)').attr('id','makr40');

	             	$('.'+planOuc+'').find('td:eq(3)').html(vrf);
	             	$('.'+planOuc+'').find('td:eq(3)').attr('id','verf40');

	            	$('#getHeadContent').find('td:eq(2)').html(mkr);
	             	$('#getHeadContent').find('td:eq(3)').html(vrf);
	             	$('#getHeadContent').find('td:eq(4)').html(date);
		        
	             	$('.'+planOuc+'').find('td:eq(4)').html('<td>'+date+'<td>');
	             	$('.'+planOuc+'').attr('onclick','fnVisionPlanningPop(this,40)');
	             	
            		$.msgBox({
    				    title:"<message:message code='success' javaScriptEscape='true'/>",
    				    content:suc
    				});
           	  }else if(stringHasValue(fail)){
    				showAlert("<message:message code='error' javaScriptEscape='true' />", fail, "error", '');
    				<%-- $('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td').css('display','none'); 
    				  <%for (Ctr = 0; Ctr < tabAC.size(); Ctr++){
			       			vObjTab = (NumSubTabVb) tabAC.get(Ctr);%>
			       			tabs.getItem('tab<%=Ctr+1%>').disable();
					<%}%> 
    				addButtons('SUCCESS',oucStatus); --%>
              }else{
              	    showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='systemerrorContactSystemAdmin' javaScriptEscape='true'/>", "error", '');
    				addButtons('ERROR',oucStatus);
              }
	      }
		}
	  });
}

function saveRecord(){
 	if(ajx_req1){
	  	ajx_req1.abort();
   	 }
	/* var cnt=0; 
	$("#gridtableID > tbody > tr > td").find(':input').each(function() {
	    switch(this.type) {
	        case 'text':
	            var text=$(this).val();
            	if(stringHasValue(text)){
                	cnt=1;
            		break;
            	}else{
            		cnt=0;
					//break;
            	}
	    }
	  });
	  if(cnt=="0"){
   	 	$.msgBox({
		    title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter data",
		    type:"error"
		});
		return;
	 }
	   */
    var operation = "MODIFY";
   	var planYear ='';
    var planOuc ='';
   	var planDataSource ='';
   	var accountOfficer ='';
   	var visionSbu ='';
   	var oucStatus ='';
    var field1 ='';
   	var monthCount='';
   	var mrlCount='';
    var country='';
   	var leBook='';
    var mrlTemp2Count='';
   	
	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	if(document.getElementById('leBook')){
		leBook=document.getElementById('leBook').value;
	}
	if(document.getElementById('country')){
		country=document.getElementById('country').value;
	}
	monthCount=visionPlanDataACSize;
	 
	var queryString='';
	queryString=queryString+'planYear='+planYear;
	queryString=queryString+'&planOuc='+planOuc;
	queryString=queryString+'&planDataSource='+planDataSource;
	queryString=queryString+'&accountOfficer='+accountOfficer;
	queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;
	queryString=queryString+'&oucStatus='+oucStatus;
	queryString=queryString+'&monthCount='+monthCount;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&noOfDaysInYear='+noOfDaysInYear;
	queryString=queryString+'&months='+visionPlanDataACSize;
	queryString=queryString+'&tabsArrayC='+tabsArrayC;
	queryString=queryString+'&'+$("#frmBudgetForecastModule").serialize();

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'modifyForecastPlanningModule.html',
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  data:queryString,
 	  beforeSend: function (){
       	 showProgressBar();
      },complete: function (){
         hideProgressBar();
   	  },success: function(output) {
 		 if(output!="" && output!="0"){
		 	  var el = document.createElement( 'div' );
             	  el.innerHTML = output;
              var suc = $(el).find('#strSResult').val();
              var fail = $(el).find('#strEResult').val();
              var date = $(el).find('#tmpDate').val();
              var mkr = $(el).find('#tmpMaker').val();
              if(mkr==0)
            	  mkr='';
              var vrf = $(el).find('#tmpVerifier').val();
              if(vrf==0)
            	  vrf='';
              var planOuc = document.getElementById('planOuc').value;
              if (stringHasValue(suc)){

           	    $('.'+planOuc+'').find('td:eq(1)').html('<img src="images/inProgress.png">Work in Progress');
             	$('.'+planOuc+'').find('td:eq(1)').attr('id','20');
             	
             	$('.'+planOuc+'').find('td:eq(2)').html(mkr);
             	$('.'+planOuc+'').find('td:eq(2)').attr('id','makr20');

             	$('.'+planOuc+'').find('td:eq(3)').html(vrf);
             	$('.'+planOuc+'').find('td:eq(3)').attr('id','verf20');

            	$('#getHeadContent').find('td:eq(2)').html(mkr);
             	$('#getHeadContent').find('td:eq(3)').html(vrf);
             	$('#getHeadContent').find('td:eq(4)').html(date);
	        
             	$('.'+planOuc+'').find('td:eq(4)').html('<td>'+date+'<td>');
             	$('.'+planOuc+'').attr('onclick','fnVisionPlanningPop(this,20)');
             	
           		$.msgBox({
   				    title:"<message:message code='success' javaScriptEscape='true'/>",
   				    content:suc
   				});
           		$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td').css('display','none'); 
   				  <%for (Ctr = 0; Ctr < tabAC.size(); Ctr++){
		       			vObjTab = (NumSubTabVb) tabAC.get(Ctr);%>
		       			tabs.getItem('tab<%=Ctr+1%>').disable();
				<%}%> 
   				addButtons('SUCCESS',oucStatus);
           	  }else if(stringHasValue(fail)){
   				showAlert("<message:message code='error' javaScriptEscape='true' />", fail, "error", '');
   				<%-- $('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td').css('display','none'); 
   				  <%for (Ctr = 0; Ctr < tabAC.size(); Ctr++){
		       			vObjTab = (NumSubTabVb) tabAC.get(Ctr);%>
		       			tabs.getItem('tab<%=Ctr+1%>').disable();
				<%}%>  --%>
   				addButtons('SUCCESS',oucStatus);
              }else{
             	showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='systemerrorContactSystemAdmin' javaScriptEscape='true'/>", "error", '');
   				addButtons('ERROR',oucStatus);
              }
	        }
	      }
	  });
}

function sbuChangeHandler(){

   	var planYear ='';
    var planOuc ='';
   	var planDataSource ='';
   	var accountOfficer ='';
   	var visionSbu ='';
   	var oucStatus ='';
    var field1 ='';
   	var monthCount='';
   	var mrlCount='';
    var country='';
   	var leBook='';
   	var planDataSourceVal='';
   	var visionId='';
   	
	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	if(document.getElementById('leBook')){
		leBook=document.getElementById('leBook').value;
	}
	if(document.getElementById('country')){
		country=document.getElementById('country').value;
	}
	if(document.getElementById('planDataSourceVal')){
		planDataSourceVal=document.getElementById('planDataSourceVal').value;
	}
	if(document.getElementById('visionId')){
		visionId=document.getElementById('visionId').value;
	}
    var visionOUCDesc= document.getElementById('planOucDesc').value;
	
	monthCount=visionPlanDataACSize;
	
	var queryString='';
	queryString=queryString+'planYear='+planYear;
	queryString=queryString+'&planOuc='+planOuc;
	queryString=queryString+'&planDataSource='+planDataSource;
	queryString=queryString+'&accountOfficer='+accountOfficer;
	queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;
	queryString=queryString+'&oucStatus='+oucStatus;
	queryString=queryString+'&monthCount='+monthCount;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&noOfDaysInYear='+noOfDaysInYear;
	queryString=queryString+'&months='+visionPlanDataACSize;
	queryString=queryString+'&tabsArrayC='+tabsArrayC;
	queryString=queryString+'&planDataSourceVal='+planDataSourceVal;
	queryString=queryString+'&visionId='+visionId;
	queryString=queryString+'&'+$("#frmBudgetForecastModule").serialize();
	
	var Ouc = document.getElementById('Ouc').value;
    var oucStatus = document.getElementById('oucStatus').value;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'saveRetriveForecastPlanningModule.html',
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  data: queryString,
	 	  beforeSend: function (){
      		 showProgressBar();
      	  },complete: function (){
	         hideProgressBar();
              var suc = document.getElementById('strSResult').value;
              var fail = document.getElementById('strEResult').value;
              if (stringHasValue(suc)){
               	 var cenH=$('#center').parent().height();
			     var dataH=cenH  + (50);
			     $('.slidingDivSelection').css('height',dataH+"px");
			     document.getElementById('Ouc').value=Ouc;
			     document.getElementById('oucStatus').value=oucStatus;
			     document.getElementById('planOucDesc').value=visionOUCDesc;
			     addButtons('CLEAR',oucStatus);
				     tabGrid(1,'');
				     if(oucStatus== "40" || oucStatus== "30"){
			    		if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").length>0){
					    	$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").find("input,checkbox,select,img").attr("disabled", true);
						}
						if($("#tab2 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").length>0){
					    	$("#tab2 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").find("input,checkbox,select,img").attr("disabled", true);
						}
						if($("#tab3 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").length>0){
					    	$("#tab3 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").find("input,checkbox,select,img").attr("disabled", true);
						}
				     }
              }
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
		 	 	  var el = document.createElement( 'div' );
	             	  el.innerHTML = output;
	              var suc = $(el).find('#strSResult').val();
	              var fail = $(el).find('#strEResult').val();
	              if (stringHasValue(suc)){
	    				$('#lightcontentSelection').html(output);
	           	  }else{
	    				showAlert("<message:message code='error' javaScriptEscape='true' />", fail, "error", '');
	              }
			}	
 		}
	  });
}

function isValidYTD(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("0123456789.-").indexOf(keychar) > -1))
		return true;
	else
		return false;
}

function isValidData(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("0123456789.%<>-").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
/*******************************************************************************************************************************************************************************************************************************************************************************************************************************/
</script>

<style type="text/css">
#tab2 >#gridtableID_wrapper>.dataTables_scroll>.dataTables_scrollBody>.display>tbody>tr:hover
{
	background-color: rgb(108, 197, 234);
}
#tab3 > #gridtableID_wrapper>.dataTables_scroll>.dataTables_scrollBody>.display>tbody>tr:hover
{
	background-color: rgb(108, 197, 234);
}

#tab1>#gridtableID_wrapper>.dataTables_scroll>.dataTables_scrollBody>.display>tbody>tr:hover
{
	background-color: rgb(108, 197, 234);
}
.ext-el-mask {
	background-color: transparent;
}
div.msgBoxContent {
	width: 100% !important;
}
ul.x-tab-strip-top {
	background-image: none !important;
	background-color: #FFFFFF !important;
	border-bottom: 0px solid #8db2e3;
}
tr,th {
	white-space: nowrap;
}
.x-tab-panel-header {
	border: none !important;
}
.odd {
	background-color: #ffffff;
	background-position: bottom;
	background-repeat: repeat-x;
	color: #000000;
	font-family: Arial;
	height: 22px !important;
	font-size: 12px !important;
}
.even {
	background-color: #e3f1f8;
	background-position: bottom;
	background-repeat: repeat-x;
	color: #000000;
	font-family: Arial;
	font-size: 12px !important;
	height: 22px !important;
}
.display>tbody>tr>td>input {
	border: medium none !important;
	padding: 0 !important;
}
div#gridtableID_wrapper {
	margin: 0 auto;
}
.display>tbody>tr>td {
	padding-right: 5px !important;
	padding-left: 5px !important;
}
.slidingDivSelection>#tableID>tbody>tr>td>select {
	color: blue !important;
}
.slidingDivSelection>#tableID {
	width: 80%;
	margin: auto;
}
td {
	color: #000;
}
select {
	height: 20px !important;
	padding-bottom: 0px !important;
	padding-top: 0px !important;
}
</style>

<input type="hidden" name="strSResult" id="strSResult"	<%if (strResult.trim().length() > 0) { 	if ("S".equalsIgnoreCase(strSeverity)) {%>	value="<%=strResult%>" <%} else {%> value="" <%} }%> />
<input type="hidden" name="strEResult" id="strEResult" 	<%if (strResult.trim().length() > 0) {	if ("F".equalsIgnoreCase(strSeverity)) {%>	value="<%=strResult%>" <%} else {%> value="" <%} }%> />
<input type="hidden" name="tmpDate" id="tmpDate" <%if ((!"SAVERETRIEVE".equalsIgnoreCase(exceptionCode.getActionType())) && (!"Success".equalsIgnoreCase(exceptionCode.getActionType())) && ("S".equalsIgnoreCase(strSeverity))) { vObjMain = (BudgetForecastVb) exceptionCode.getOtherInfo();%> value="<%=vObjMain.getDateLastModified()%>" <%} else {%> value="" <%}%> />
<input type="hidden" name="tmpMaker" id="tmpMaker" <%if ((!"SAVERETRIEVE".equalsIgnoreCase(exceptionCode.getActionType())) && (!"Success".equalsIgnoreCase(exceptionCode.getActionType())) && ("S".equalsIgnoreCase(strSeverity))) { vObjMain = (BudgetForecastVb) exceptionCode.getOtherInfo();%> value="<%=vObjMain.getMaker()%>" <%} else {%> value="" <%}%> />
<input type="hidden" name="tmpVerifier" id="tmpVerifier" <%if ((!"SAVERETRIEVE".equalsIgnoreCase(exceptionCode.getActionType())) && (!"Success".equalsIgnoreCase(exceptionCode.getActionType())) && ("S".equalsIgnoreCase(strSeverity))) {	vObjMain = (BudgetForecastVb) exceptionCode.getOtherInfo();%> value="<%=vObjMain.getVerifier()%>" <%} else {%> value="" <%}%> />

<div class="wowwindow-controlbar">
    <div class="close" title="<message:message code="clickToClose"/>" style="cursor: pointer; margin-top: 5px;"	onClick="lightPopCloseSelection();"></div>
	<div class="wowwindow-title"><message:message code="visionBudgetPlanningModule" /></div>
</div>

<div class="slidingDivSelection" style="display: block; width: 100%; padding-top: 0px !important; border: none !important;">
	<table border="0" id="tableID" width="100%" cellspacing=0>
		<tr>
			<td nowrap><message:message code="year" /></td>
			<td>
				<%if (intRecCount > 0) {%>
				<input type="text" name="planYear" id="planYear"
				value="<%=vObjMain.getPlanYear()%>" readonly
				style="color: blue; border: none !important; background: none !important;" />
				
				<input type="hidden" name="visionId" id="visionId"
				value="<%=vObjMain.getVisionId()%>" readonly
				style="color: blue; border: none !important; background: none !important;" />
				
				<input type="hidden" name="country" id="country"
				value="<%=vObjMain.getCountry()%>" readonly
				style="color: blue; border: none !important; background: none !important;" />
				
				<input type="hidden" name="leBook" id="leBook"
				value="<%=vObjMain.getLeBook()%>" readonly
				style="color: blue; border: none !important; background: none !important;" />
				
				<input type="hidden" name="dateLastModified" id="dateLastModified"
				value="<%=vObjMain.getDateLastModified()%>" readonly
				style="color: blue; border: none !important; background: none !important;" />
				
				<input type="hidden" name="maker" id="maker"
				value="<%=vObjMain.getMaker()%>" readonly
				style="color: blue; border: none !important; background: none !important;" />
				
				<input type="hidden" name="verifier" id="verifier"
				value="<%=vObjMain.getVerifier()%>" readonly
				style="color: blue; border: none !important; background: none !important;" />
				<%}%>
			</td>
			
			<td nowrap><message:message code="dataSource" /></td>
			<td style="color: blue;">
				<%
				  for (Ctr = 0; Ctr < dataSourceAC.size(); Ctr++) {
					  vObjAlphaTab = (AlphaSubTabVb) dataSourceAC.get(Ctr);
					  if (vObjMain.getPlanDataSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())) {
				%>
				<input type="text" name="planDataSource" id="planDataSource"
				value="<%=vObjAlphaTab.getDescription().trim()%>" readonly
				style="color: blue; border: none !important; background: none !important;" />
				
				<input type="hidden" name="planDataSourceVal" id="planDataSourceVal"
				value="<%=vObjAlphaTab.getAlphaSubTab().trim()%>" readonly
				style="color: blue; border: none !important; background: none !important;" />
				<%
				   }
 				 }
 				%>
			</td>
			
			<td nowrap><message:message code="visionOuc" /></td>
			<td style="color: blue;">
				<%
				   if (intRecCount > 0) {
				%> 
				<input type="hidden" name="planOuc" id="planOuc"
				value="<%=vObjMain.getField1()%>" readonly
				style="color: blue; border: none !important; background: none !important;" />
				<%}%>
				
				<input type="text" name="planOucDesc" id="planOucDesc" 
				value="" readonly 
				style="color: blue; border: none !important; background: none !important; width: 375px;" />
				
				<input type="hidden" name="Ouc" id="Ouc" value="" readonly
				style="color: blue; border: none !important; background: none !important;" />
				
				<input type="hidden" name="oucStatus" id="oucStatus" value=""
				readonly
				style="color: blue; border: none !important; background: none !important;" />
			</td>
		</tr>
		
		<tr>
			<td nowrap id="tdID"><message:message code="visionSBU" /></td>
			<td id="tdID">
				<select class="chosen-select" name="visionSbu" id="visionSbu" onChange="sbuChangeHandler();" style="width: 188px;">
					<%
					 for (Ctr = 0; Ctr < visionSbuAC.size(); Ctr++) {
					 	 vObjAlphaTab = (AlphaSubTabVb) visionSbuAC.get(Ctr);
						 if (vObjMain.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())) {		
					 %>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%
					   }
					  }
					%>
				</select>
			</td>
			
			<td nowrap id="tdID"><message:message code="accountOfficer" /></td>
			<td id="tdID">
				<select class="chosen-select" name="accountOfficer" id="accountOfficer" onChange="sbuChangeHandler();" style="width: 188px;">
					<%
					  for (Ctr = 0; Ctr < accountOfficersAC.size(); Ctr++) {
						   vObjAccountOfficers = (AccountOfficersVb) accountOfficersAC.get(Ctr);
						if (vObjMain.getAccountOfficer().equalsIgnoreCase(vObjAccountOfficers.getAccountOfficer())) {
					%>
					<option Selected value="<%=vObjAccountOfficers.getAccountOfficer()%>"><%=vObjAccountOfficers.getAoName().trim()%></option>
					<%
					   }else{
					%>
					<option value="<%=vObjAccountOfficers.getAccountOfficer()%>"><%=vObjAccountOfficers.getAoName().trim()%></option>
					<%
					    }
					  }
					%>
				</select>
			</td>
		</tr>
	</table>
	
	<form name="frmBudgetForecastModule" method="POST" id="frmBudgetForecastModule">
		<%
		  for (int i = 0; i < tabsArrayC.size(); i++) {
			   ArrayList tmpArrayList = (ArrayList) planningDataAC.get(i);
		%>
		<input type="hidden" id="sessionId" name="sessionId" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).getSessionId()%>" />
		<input type="hidden" id="tabtemplateId<%=i%>" name="tabtemplateId<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).getTemplateId()%>" />
		<input type="hidden" id="tabisCustRateFlag<%=i%>" name="tabisCustRateFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isCustRateFlag()%>" />
		<input type="hidden" id="tabisPoolRateFlag<%=i%>" name="tabisPoolRateFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isPoolRateFlag()%>" />
		<input type="hidden" id="tabisSpreadFlag<%=i%>" name="tabisSpreadFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isSpreadFlag()%>" />
		<input type="hidden" id="tabyear<%=i%>" name="tabyear<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).getYear()%>" />
		<input type="hidden" id="tabdataSource<%=i%>" name="tabdataSource<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).getDataSource()%>" />
		<input type="hidden" id="tabtabId<%=i%>" name="tabtabId<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).getTabId()%>" />
		<input type="hidden" id="tabVisionSbu<%=i%>" name="tabVisionSbu<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).getVisionSbu()%>" />
		<input type="hidden" id="tabAccountOfficer<%=i%>" name="tabAccountOfficer<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).getAccountOfficer()%>" />
		<input type="hidden" id="tabCountry<%=i%>" name="tabCountry<%=i%>" value="<%=((VisionPlanningDataEntryVb) tabsArrayC.get(0)).getCountry()%>" />
		<input type="hidden" id="tabLeBook<%=i%>" name="tabLeBook<%=i%>" value="<%=((VisionPlanningDataEntryVb) tabsArrayC.get(0)).getLeBook()%>" />
		<input type="hidden" id="tabVisionOuc<%=i%>" name="tabVisionOuc<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).getVisionOuc()%>" />
		<input type="hidden" id="tabSessionId<%=i%>" name="tabSessionId<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).getSessionId()%>" />
		<input type="hidden" name="eopFlag<%=i%>" id="eopFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isEopFlag()%>" />
		<input type="hidden" name="avgFlag<%=i%>" id="avgFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isAvgFlag()%>" />
		<input type="hidden" name="pnlFlag<%=i%>" id="pnlFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isPnlFlag()%>" />
		<input type="hidden" name="poolFlag<%=i%>" id="poolFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isPoolFlag()%>" />
		<input type="hidden" name="transCountFlag<%=i%>" id="transCountFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isTransCountFlag()%>" />
		<input type="hidden" name="tvFlag<%=i%>" id="tvFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isTvFlag()%>" />
		<input type="hidden" name="custRateFlag<%=i%>" id="custRateFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isCustRateFlag()%>" />
		<input type="hidden" name="spreadFlag<%=i%>" id="spreadFlag<%=i%>" value="<%=((VisionPlanningDataEntryVb) tmpArrayList.get(0)).isSpreadFlag()%>" />
		<input type="hidden" name="verificationRequired" id="verificationRequired" value="false" /> 
		<input type="hidden" name="newRecord" id="newRecord" value="false" /> 
		<input type="hidden" name="checked" id="checked" value="true" />
		<%
		  }
		%>

		<div id="tabs1" style="display: block; padding: 10px; height: auto;">
		<%
			int CtrTab = 1;
			for (VisionPlanningDataEntryVb tabsVb : tabsArrayC) {
		%>
			<div id="tab<%=CtrTab%>" class="x-hide-display">
				<%
				   ArrayList tabsData = getTabsData(planningDataAC,tabsVb.getTemplateId(), tabsVb.getTabId());
					 if(tabsVb.getTemplateId() == 2) {
						if(tabsData.size() > 0) {
							vObjmrlTabTemp3 = tabsData;
							vObjTabDataEntry = (VisionPlanningDataEntryVb) vObjmrlTabTemp3.get(0);
						}
				%>
				<input type="hidden" id="tabmrlCount<%=vObjTabDataEntry.getTabId()%>" name="tabmrlCount<%=vObjTabDataEntry.getTabId()%>" value="<%=vObjmrlTabTemp3.size()%>" />
				
				<table id="gridtableID" data-temp="<%=vObjTabDataEntry.getTemplateId()%>" class="display" cellspacing="0" width="100%">
					<thead>
						<tr>
							<th class="ui-state-default" nowrap="nowrap"><message:message code="mrlDescription"/></th>
							<th class="ui-state-default" nowrap="nowrap"><message:message code="productDescription"/></th>
							<%
								for (Ctr = 0; Ctr < labelsAC.size(); Ctr++) {
									vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC.get(Ctr);
									Map<Integer, String> months = new HashMap<Integer, String>();
									months.put(1, "Jan");
									months.put(2, "Feb");
									months.put(3, "Mar");
									months.put(4, "Apr");
									months.put(5, "May");
									months.put(6, "Jun");
									months.put(7, "Jul");
									months.put(8, "Aug");
									months.put(9, "Sep");
									months.put(10, "Oct");
									months.put(11, "Nov");
									months.put(12, "Dec");
									String mnth = "";
									int searchKeyMnth = vObjDataEntry.getLabelMonth();
									if (months.containsKey(searchKeyMnth)) {
										mnth = (String) months.get(searchKeyMnth);
									}
							%>
							<th class="ui-state-default" nowrap="nowrap" data-period="<%=vObjDataEntry.getPeriod()%>"><%=mnth%> - <%=vObjDataEntry.getLableYear()%></th>
							<%
								}
							%>
							<th class="ui-state-default" nowrap="nowrap"><message:message code="ytd"/></th>
						</tr>
					</thead>
				<tbody>
					<%
					  for (Ctr = 0; Ctr < vObjmrlTabTemp3.size(); Ctr++) {
						   VisionPlanningDataEntryVb dataObject = (VisionPlanningDataEntryVb) vObjmrlTabTemp3.get(Ctr);
				 	%>
					<tr id="mrlTemplate<%=CtrTab%><%=Ctr%>" data-rownum="<%=Ctr%>">
						<td data-calcType="<%=dataObject.getCalcType()%>" data-calcformala="<%=dataObject.getCalcFormala()%>" <%if ("C".equalsIgnoreCase(dataObject.getCalcType())) {%> style="color: #000; font-weight: bold;" <%} else {%> style="color:blue;" <%}%>> 	
							<%=dataObject.getMrlDesc()%>
							<input  type="hidden" id="mrlLineTemp<%=vObjTabDataEntry.getTabId()%><%=Ctr%>" name="mrlLineTemp<%=vObjTabDataEntry.getTabId()%><%=Ctr%>" value="<%=dataObject.getColumnNames()%>"/>
						    <input  type="hidden" id="pdtLineTemp<%=vObjTabDataEntry.getTabId()%><%=Ctr%>" name="pdtLineTemp<%=vObjTabDataEntry.getTabId()%><%=Ctr%>" value="<%=dataObject.getProducts()%>"/>
						</td>
						<td <%if("C".equalsIgnoreCase(dataObject.getCalcType())){ %> style="color:#000;font-weight:bold;" <%}else{%> style="color:blue;" <%}%>><%=dataObject.getProductsDesc()%></td>
							<%
								BigDecimal dataColumnYTD = new BigDecimal(0.0d);
									for (int MCtr = 0; MCtr < labelsAC.size(); MCtr++) {
										vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC
												.get(MCtr);
										Map<Integer, String> monthsVal = new HashMap<Integer, String>();
										Map<Integer, String> period = new HashMap<Integer, String>();
										monthsVal.put(0, dataObject.getColumn1());
										monthsVal.put(1, dataObject.getColumn2());
										monthsVal.put(2, dataObject.getColumn3());
										monthsVal.put(3, dataObject.getColumn4());
										monthsVal.put(4, dataObject.getColumn5());
										monthsVal.put(5, dataObject.getColumn6());
										monthsVal.put(6, dataObject.getColumn7());
										monthsVal.put(7, dataObject.getColumn8());
										monthsVal.put(8, dataObject.getColumn9());
										monthsVal.put(9, dataObject.getColumn10());
										monthsVal.put(10, dataObject.getColumn11());
										monthsVal.put(11, dataObject.getColumn12());
										monthsVal.put(12, dataObject.getColumn13());
										monthsVal.put(13, dataObject.getColumn14());
										monthsVal.put(14, dataObject.getColumn15());
										monthsVal.put(15, dataObject.getColumn16());
										monthsVal.put(16, dataObject.getColumn17());
										monthsVal.put(17, dataObject.getColumn18());
										period.put(0, dataObject.getPeriod1());
										period.put(1, dataObject.getPeriod2());
										period.put(2, dataObject.getPeriod3());
										period.put(3, dataObject.getPeriod4());
										period.put(4, dataObject.getPeriod5());
										period.put(5, dataObject.getPeriod6());
										period.put(6, dataObject.getPeriod7());
										period.put(7, dataObject.getPeriod8());
										period.put(8, dataObject.getPeriod9());
										period.put(9, dataObject.getPeriod10());
										period.put(10, dataObject.getPeriod11());
										period.put(11, dataObject.getPeriod12());
										period.put(12, dataObject.getPeriod13());
										period.put(13, dataObject.getPeriod14());
										period.put(14, dataObject.getPeriod15());
										period.put(15, dataObject.getPeriod16());
										period.put(16, dataObject.getPeriod17());
										period.put(17, dataObject.getPeriod18());

										String dataColumn = "";
										int searchKeyMnth = MCtr;
										if(monthsVal.containsKey(searchKeyMnth)) {
											dataColumn = (String) monthsVal.get(searchKeyMnth);
										}
										String periodMth = "";
										int searchPerKeyMnth = MCtr;
										if(period.containsKey(searchPerKeyMnth)) {
											periodMth = (String) period.get(searchPerKeyMnth);
										}
										if(ValidationUtil.isNumericDecimal(dataColumn)) {
											dataColumnYTD = dataColumnYTD.add(new BigDecimal(dataColumn));
										}
							%>
							<td><input type="text" onkeypress='return isValidData(event,this)'
								<%if ("C".equalsIgnoreCase(dataObject.getCalcType())) {%>
								readonly="readonly" disabled="disabled"
								style="text-align: right; font-weight: bold !important;color:blue !important; width: 100%;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								data-calcType="<%=dataObject.getCalcType()%>"
								data-calcformala="<%=dataObject.getCalcFormala()%>"
								id="Month<%=CtrTab%><%=MCtr%><%=Ctr%>" data-rownum="<%=MCtr%>"
								name="Month<%=CtrTab%><%=MCtr%><%=Ctr%>"
								onblur="Template2(<%=CtrTab%>,'Month','#tab<%=CtrTab%>',<%=labelsAC.size()%>,<%=MCtr%>,this,<%=Ctr%>,'',<%=vObjmrlTabTemp3.size()%>);"
								value="<%=dataColumn%>" /> <input type="hidden"
								id="sesMonth<%=CtrTab%><%=MCtr%><%=Ctr%>" name="sesMonth<%=CtrTab%><%=MCtr%><%=Ctr%>"
								value="<%=dataColumn%>" /> <input type="hidden"
								id="period<%=MCtr%>" name="period<%=MCtr%>"
								value="<%=periodMth%>" /></td>
							<%}%>
							<td><input type="text"
								onkeypress='return isValidYTD(event,this)'
								<%if ("C".equalsIgnoreCase(dataObject.getCalcType())) {%>
								readonly="readonly" disabled="disabled"
								style="text-align: right; font-weight: bold !important;color:blue !important; width: 100%;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthYtd<%=CtrTab%><%=Ctr%>" name="MonthYtd<%=CtrTab%><%=Ctr%>"
								data-calcType="<%=dataObject.getCalcType()%>"
								data-calcformala="<%=dataObject.getCalcFormala()%>"
								onblur="Template2(<%=CtrTab%>,'MonthYtd','#tab<%=CtrTab%>',<%=labelsAC.size()%>,<%=Ctr%>,this,<%=Ctr%>,'YTD',<%=vObjmrlTabTemp3.size()%>);"
								value="<%=dataColumnYTD.compareTo(BigDecimal.ZERO) == 0 ? ""
								: dataColumnYTD%>" />
								<input type="hidden" id="sesMonthYtd<%=CtrTab%><%=Ctr%>"
								name="sesMonthYtd<%=CtrTab%><%=Ctr%>"
								value="<%=dataColumnYTD.compareTo(BigDecimal.ZERO) == 0 ? ""
								: dataColumnYTD%>" />
							</td>
						</tr>
						<%}%>
						<tr>
							<td style="font-weight: bold;"><message:message code="mrlTotal"/></td>
							<td>&nbsp;</td>
							<%
							  for(int MCtr = 0; MCtr < labelsAC.size(); MCtr++) {
								  vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC.get(MCtr);
							%>
							<td><input type="text"
							    onkeypress='return isValidData(event,this)'
								style="text-align: right; font-weight: bold !important; width: 100%;"
								id="MonthMrl<%=CtrTab%><%=MCtr%><%=Ctr%>" name="MonthMrl<%=CtrTab%><%=MCtr%><%=Ctr%>"
								onblur="Template2(<%=CtrTab%>,'MonthMrl','#tab<%=CtrTab%>',<%=vObjmrlTabTemp3.size()%>,<%=MCtr%>,this,<%=Ctr%>,'MRL',<%=vObjmrlTabTemp3.size()%>);" />
								<input type="hidden" id="sesMonthMrl<%=CtrTab%><%=MCtr%><%=Ctr%>"
								name="sesMonthMrl<%=CtrTab%><%=MCtr%><%=Ctr%>" /></td>
							<%}%>
							<td><input type="text"
								onkeypress='return isValidYTD(event,this)'
								style="text-align: right; font-weight: bold !important; width: 100%;"
								id="MonthYtd<%=CtrTab%><%=Ctr%>" name="MonthYtd<%=CtrTab%><%=Ctr%>"
								onblur="Template2(<%=CtrTab%>,'MonthYtd','#tab<%=CtrTab%>',<%=labelsAC.size()%>,<%=Ctr%>,this,<%=Ctr%>,'YTDCal',<%=vObjmrlTabTemp3.size()%>);" />
								<input type="hidden" id="sesMonthYtd<%=CtrTab%><%=Ctr%>"
								name="sesMonthYtd<%=CtrTab%><%=Ctr%>" /></td>
						</tr>
						    <%
							if(vObjmrlTabTemp3.size() < 25) {
							  for(Ctr = vObjmrlTabTemp3.size(); Ctr < 24; Ctr++) {
						    %>
						<tr>
							<td>&nbsp;</td>
							<td>&nbsp;</td>
							<%
							  for(int MCtr = 0; MCtr < labelsAC.size(); MCtr++) {
								vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC.get(MCtr);
							%>
							<td>&nbsp;</td>
							<%}%>
							<td>&nbsp;</td>
						</tr>
							<%}%>
						<%}%>
					</tbody>
				</table>
				<script>
    	       	 	 addMrlColums(<%=CtrTab%>,<%=vObjmrlTabTemp3.size()%>,'#tab<%=CtrTab%>','default');   
			     </script>
			     
				<%}else if(tabsVb.getTemplateId() == 3){
					if(tabsData.size() > 0) {
					   vObjmrlTabTemp2 = tabsData;
					   vObjTabDataEntry = (VisionPlanningDataEntryVb) vObjmrlTabTemp2.get(0);
					}
				%>
				<input type="hidden" id="tabmrlCount<%=vObjTabDataEntry.getTabId()%>" name="tabmrlCount<%=vObjTabDataEntry.getTabId()%>" value="<%=vObjmrlTabTemp2.size()%>" />
				
				<table id="gridtableID" class="display"	data-temp="<%=vObjTabDataEntry.getTemplateId()%>" cellspacing="0" width="100%">
					<thead>
					  <tr>
						 <th class="ui-state-default" nowrap="nowrap"><message:message code="mrlDescription"/></th>
							<%for(Ctr = 0; Ctr < labelsAC.size(); Ctr++) {
								vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC.get(Ctr);
								Map<Integer, String> months = new HashMap<Integer, String>();
								months.put(1, "Jan");
								months.put(2, "Feb");
								months.put(3, "Mar");
								months.put(4, "Apr");
								months.put(5, "May");
								months.put(6, "Jun");
								months.put(7, "Jul");
								months.put(8, "Aug");
								months.put(9, "Sep");
								months.put(10, "Oct");
								months.put(11, "Nov");
								months.put(12, "Dec");
								String mnth = "";
								int searchKeyMnth = vObjDataEntry.getLabelMonth();
								if (months.containsKey(searchKeyMnth)) {
									mnth = (String) months.get(searchKeyMnth);
								}
							%>
							<th class="ui-state-default" nowrap="nowrap" data-period="<%=vObjDataEntry.getPeriod()%>"><%=mnth%> - <%=vObjDataEntry.getLableYear()%></th>
							<%}%>
							<th class="ui-state-default" nowrap="nowrap"><message:message code="ytd" /></th>
						</tr>
					</thead>
				 <tbody>
				    	<%for(Ctr = 0; Ctr < vObjmrlTabTemp2.size(); Ctr++) {
							 VisionPlanningDataEntryVb dataObject = (VisionPlanningDataEntryVb) vObjmrlTabTemp2.get(Ctr);
						%>
						<tr id="mrlTemplate<%=CtrTab%><%=Ctr%>" data-rownum="<%=Ctr%>">
							<td data-calcType="<%=dataObject.getCalcType()%>" data-calcformala="<%=dataObject.getCalcFormala()%>" <%if ("C".equalsIgnoreCase(dataObject.getCalcType())) {%> style="color: #000; font-weight: bold;" <%} else {%> style="color:blue;" <%}%>> 	
								<%=dataObject.getMrlDesc()%>
								<input  type="hidden" id="mrlLineTemp<%=vObjTabDataEntry.getTabId()%><%=Ctr%>" name="mrlLineTemp<%=vObjTabDataEntry.getTabId()%><%=Ctr%>" value="<%=dataObject.getColumnNames()%>"/>
							</td>
							<%
								BigDecimal dataColumnYTD = new BigDecimal(0.0d);
								for (int MCtr = 0; MCtr < labelsAC.size(); MCtr++) {
									vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC.get(MCtr);
									Map<Integer, String> monthsVal = new HashMap<Integer, String>();
									Map<Integer, String> period = new HashMap<Integer, String>();

									monthsVal.put(0, dataObject.getColumn1());
									monthsVal.put(1, dataObject.getColumn2());
									monthsVal.put(2, dataObject.getColumn3());
									monthsVal.put(3, dataObject.getColumn4());
									monthsVal.put(4, dataObject.getColumn5());
									monthsVal.put(5, dataObject.getColumn6());
									monthsVal.put(6, dataObject.getColumn7());
									monthsVal.put(7, dataObject.getColumn8());
									monthsVal.put(8, dataObject.getColumn9());
									monthsVal.put(9, dataObject.getColumn10());
									monthsVal.put(10, dataObject.getColumn11());
									monthsVal.put(11, dataObject.getColumn12());
									monthsVal.put(12, dataObject.getColumn13());
									monthsVal.put(13, dataObject.getColumn14());
									monthsVal.put(14, dataObject.getColumn15());
									monthsVal.put(15, dataObject.getColumn16());
									monthsVal.put(16, dataObject.getColumn17());
									monthsVal.put(17, dataObject.getColumn18());
									period.put(0, dataObject.getPeriod1());
									period.put(1, dataObject.getPeriod2());
									period.put(2, dataObject.getPeriod3());
									period.put(3, dataObject.getPeriod4());
									period.put(4, dataObject.getPeriod5());
									period.put(5, dataObject.getPeriod6());
									period.put(6, dataObject.getPeriod7());
									period.put(7, dataObject.getPeriod8());
									period.put(8, dataObject.getPeriod9());
									period.put(9, dataObject.getPeriod10());
									period.put(10, dataObject.getPeriod11());
									period.put(11, dataObject.getPeriod12());
									period.put(12, dataObject.getPeriod13());
									period.put(13, dataObject.getPeriod14());
									period.put(14, dataObject.getPeriod15());
									period.put(15, dataObject.getPeriod16());
									period.put(16, dataObject.getPeriod17());
									period.put(17, dataObject.getPeriod18());

									String dataColumn = "";
									int searchKeyMnth = MCtr;
									if (monthsVal.containsKey(searchKeyMnth)) {
										dataColumn = (String) monthsVal.get(searchKeyMnth);
									}
									String periodMth = "";
									int searchPerKeyMnth = MCtr;
									if (period.containsKey(searchPerKeyMnth)) {
										periodMth = (String) period.get(searchPerKeyMnth);
									}
									if (ValidationUtil.isNumericDecimal(dataColumn)) {
										dataColumnYTD = dataColumnYTD.add(new BigDecimal(dataColumn));
									}
							%>
							<td><input type="text"
								onkeypress='return isValidData(event,this)'
								<%if ("C".equalsIgnoreCase(dataObject.getCalcType())) {%>
								readonly="readonly" disabled="disabled"
								style="text-align: right; font-weight: bold !important;color:blue !important; width: 100%;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								data-calcType="<%=dataObject.getCalcType()%>"
								data-calcformala="<%=dataObject.getCalcFormala()%>"
								id="Month<%=CtrTab%><%=MCtr%><%=Ctr%>" data-rownum="<%=MCtr%>"
								name="Month<%=CtrTab%><%=MCtr%><%=Ctr%>"
								onblur="Template2(<%=CtrTab%>,'Month','#tab<%=CtrTab%>',<%=labelsAC.size()%>,<%=MCtr%>,this,<%=Ctr%>,'',<%=vObjmrlTabTemp2.size()%>);"
								value="<%=dataColumn%>" /> <input type="hidden"
								id="sesMonth<%=CtrTab%><%=MCtr%><%=Ctr%>" name="sesMonth<%=CtrTab%><%=MCtr%><%=Ctr%>"
								value="<%=dataColumn%>" /> <input type="hidden"
								id="period<%=MCtr%>" name="period<%=MCtr%>"
								value="<%=periodMth%>" /></td>
							<%}%>
							<td><input type="text"
								onkeypress='return isValidYTD(event,this)'
								<%if ("C".equalsIgnoreCase(dataObject.getCalcType())) {%>
								readonly="readonly" disabled="disabled"
								style="text-align: right; font-weight: bold !important;color:blue !important; width: 100%;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>	
								id="MonthYtd<%=CtrTab%><%=Ctr%>" name="MonthYtd<%=CtrTab%><%=Ctr%>"
								data-calcType="<%=dataObject.getCalcType()%>"
								data-calcformala="<%=dataObject.getCalcFormala()%>"
								onblur="Template2(<%=CtrTab%>,'MonthYtd','#tab<%=CtrTab%>',<%=labelsAC.size()%>,<%=Ctr%>,this,<%=Ctr%>,'YTD',<%=vObjmrlTabTemp2.size()%>);"
								value="<%=dataColumnYTD.compareTo(BigDecimal.ZERO) == 0 ? ""
								: dataColumnYTD%>" />
								<input type="hidden" id="sesMonthYtd<%=CtrTab%><%=Ctr%>"
								name="sesMonthYtd<%=CtrTab%><%=Ctr%>"
								value="<%=dataColumnYTD.compareTo(BigDecimal.ZERO) == 0 ? ""
								: dataColumnYTD%>"/>
							</td>
						</tr>
						<%}%>
						<tr>
							<td style="font-weight: bold;"><message:message code="mrlTotal" /></td>
							<%for(int MCtr = 0; MCtr < labelsAC.size(); MCtr++) {
								  vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC.get(MCtr);
							%>
							<td><input type="text"
								onkeypress='return isValidData(event,this)'
								style="text-align: right; font-weight: bold !important; width: 100%;"
								id="MonthMrl<%=CtrTab%><%=MCtr%><%=Ctr%>" name="MonthMrl<%=CtrTab%><%=MCtr%><%=Ctr%>"
								onblur="Template2(<%=CtrTab%>,'MonthMrl','#tab<%=CtrTab%>',<%=vObjmrlTabTemp2.size()%>,<%=MCtr%>,this,<%=Ctr%>,'MRL',<%=vObjmrlTabTemp2.size()%>);" />
								<input type="hidden" id="sesMonthMrl<%=CtrTab%><%=MCtr%><%=Ctr%>"
								name="sesMonthMrl<%=CtrTab%><%=MCtr%><%=Ctr%>" /></td>
							<%}%>
							<td><input type="text"
								onkeypress='return isValidYTD(event,this)'
								style="text-align: right; font-weight: bold !important; width: 100%;"
								id="MonthYtd<%=CtrTab%><%=Ctr%>" name="MonthYtd<%=CtrTab%><%=Ctr%>"
								onblur="Template2(<%=CtrTab%>,'MonthYtd','#tab<%=CtrTab%>',<%=labelsAC.size()%>,<%=Ctr%>,this,<%=Ctr%>,'YTDCal',<%=vObjmrlTabTemp2.size()%>);" />
								<input type="hidden" id="sesMonthYtd<%=CtrTab%><%=Ctr%>"
								name="sesMonthYtd<%=CtrTab%><%=Ctr%>" /></td>
						</tr>
						<%if(vObjmrlTabTemp2.size() < 25) {
							for (Ctr = vObjmrlTabTemp2.size(); Ctr < 24; Ctr++) {
						%>
						<tr>
							<td>&nbsp;</td>
							<%for(int MCtr = 0; MCtr < labelsAC.size(); MCtr++) {
								  vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC.get(MCtr);
							%>
							<td>&nbsp;</td>
							<%}%>
							<td>&nbsp;</td>
						</tr>
						<%}%>
						<%}%>
					</tbody>
				 </table>
				<script>
				 	var planning<%=CtrTab%><%=tabsVb.getTemplateId()%>=<%=vObjmrlTabTemp3.size()%>;
 				    	addMrlColums(<%=CtrTab%>,<%=vObjmrlTabTemp2.size()%>,'#tab<%=CtrTab%>','default');   
				 </script>

				<%}else if(tabsVb.getTemplateId() == 1) {
					if (tabsData.size() > 0) {
						vObjmrlprodTab = tabsData;
						cols=0;
						vObjDataEntry = (VisionPlanningDataEntryVb) vObjmrlprodTab.get(0);
						if(vObjmrlprodTab.size()>0){
							if((vObjmrlprodTab.get(0).isEopFlag() ==true)){
			             	  cols =cols+1;
							}if((vObjmrlprodTab.get(0).isAvgFlag() ==true)){ 
							  cols =cols+1;
							}if((vObjmrlprodTab.get(0).isPnlFlag() ==true)){ 
							   cols =cols+1;
							}if((vObjmrlprodTab.get(0).isPoolFlag() ==true)){ 
						  	   cols =cols+1;
							}if((vObjmrlprodTab.get(0).isTransCountFlag() ==true) ){
							   cols =cols+1;
							}if((vObjmrlprodTab.get(0).isTvFlag() ==true)){ 
							   cols =cols+1;
							}if((vObjmrlprodTab.get(0).isCustRateFlag() ==true)){
			             	   cols =cols+1;
							}if((vObjmrlprodTab.get(0).isPoolRateFlag() ==true)){ 
							   cols =cols+1;
							}if((vObjmrlprodTab.get(0).isSpreadFlag() ==true)){ 
							   cols =cols+1;
							}
						}
					}
				%>
				<input type="hidden" id="tabmrlCount<%=CtrTab%>" name="tabmrlCount<%=CtrTab%>" value="<%=vObjmrlprodTab.size()%>" />
				
				<table id="gridtableID" class="display" data-temp="" cellspacing="0" width="100%">
					<thead>
						<tr>
							<th class="ui-state-default" rowspan="2" nowrap><message:message code="mrlDescription"/></th>
							<th class="ui-state-default" rowspan="2" nowrap><message:message code="productDescription"/></th>
							<%for(Ctr = 0; Ctr < labelsAC.size(); Ctr++) {
								vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC.get(Ctr);
								Map<Integer, String> months = new HashMap<Integer, String>();
								months.put(1, "Jan");
								months.put(2, "Feb");
								months.put(3, "Mar");
								months.put(4, "Apr");
								months.put(5, "May");
								months.put(6, "Jun");
								months.put(7, "Jul");
								months.put(8, "Aug");
								months.put(9, "Sep");
								months.put(10, "Oct");
								months.put(11, "Nov");
								months.put(12, "Dec");
								String mnth = "";
								int searchKeyMnth = vObjDataEntry.getLabelMonth();
								if (months.containsKey(searchKeyMnth)) {
									mnth = (String) months.get(searchKeyMnth);
								}
								vObjDataEntry = (VisionPlanningDataEntryVb) labelsAC.get(Ctr);
								Map<Integer, String> daysInmonths = new HashMap<Integer, String>();
								Map<Integer, String> period = new HashMap<Integer, String>();
								String dayMnth = "";
								String periodMth = "";

								if(vObjmrlprodTab.size()> Ctr){
									daysInmonths.put(1, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor1()));
									daysInmonths.put(2, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor2()));
									daysInmonths.put(3, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor3()));
									daysInmonths.put(4, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor4()));
									daysInmonths.put(5, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor5()));
									daysInmonths.put(6, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor6()));
									daysInmonths.put(7, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor7()));
									daysInmonths.put(8, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor8()));
									daysInmonths.put(9, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor9()));
									daysInmonths.put(10, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor10()));
									daysInmonths.put(11, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor11()));
									daysInmonths.put(12, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor12()));
									daysInmonths.put(13, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor13()));
									daysInmonths.put(14, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor14()));
									daysInmonths.put(15, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor15()));
									daysInmonths.put(16, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor16()));
									daysInmonths.put(17, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor17()));
									daysInmonths.put(18, Integer.toString(vObjmrlprodTab.get(Ctr).getNumOfDaysFor18()));
	
									period.put(0, vObjmrlprodTab.get(Ctr).getPeriod1());
									period.put(1, vObjmrlprodTab.get(Ctr).getPeriod2());
									period.put(2, vObjmrlprodTab.get(Ctr).getPeriod3());
									period.put(3, vObjmrlprodTab.get(Ctr).getPeriod4());
									period.put(4, vObjmrlprodTab.get(Ctr).getPeriod5());
									period.put(5, vObjmrlprodTab.get(Ctr).getPeriod6());
									period.put(6, vObjmrlprodTab.get(Ctr).getPeriod7());
									period.put(7, vObjmrlprodTab.get(Ctr).getPeriod8());
									period.put(8, vObjmrlprodTab.get(Ctr).getPeriod9());
									period.put(9, vObjmrlprodTab.get(Ctr).getPeriod10());
									period.put(10, vObjmrlprodTab.get(Ctr).getPeriod11());
									period.put(11, vObjmrlprodTab.get(Ctr).getPeriod12());
									period.put(12, vObjmrlprodTab.get(Ctr).getPeriod13());
									period.put(13, vObjmrlprodTab.get(Ctr).getPeriod14());
									period.put(14, vObjmrlprodTab.get(Ctr).getPeriod15());
									period.put(15, vObjmrlprodTab.get(Ctr).getPeriod16());
									period.put(16, vObjmrlprodTab.get(Ctr).getPeriod17());
									period.put(17, vObjmrlprodTab.get(Ctr).getPeriod18());
	
									int searchPerKeyMnth = Ctr + 1;
									if (period.containsKey(searchPerKeyMnth)) {
										periodMth = (String) period.get(searchPerKeyMnth);
									}
									int searchKeyDayMnth = Ctr + 1;
									if (daysInmonths.containsKey(searchKeyDayMnth)) {
										dayMnth = (String) daysInmonths.get(searchKeyDayMnth);
									}
							}
							%>
							<th class="ui-state-default" data-period="<%=periodMth%>" data-noOfmnth="<%=Ctr%>" data-noOfDaysInMnth="<%=dayMnth%>" colspan="<%=cols%>" nowrap><%=mnth%> - <%=vObjMain.getPlanYear()%></th>
							<%}%>
							<th class="ui-state-default" colspan="<%=cols%>" nowrap><message:message code="ytd" /></th>
						</tr>
						<tr>
							<%for (int Ctr8 = 0; Ctr8 < labelsAC.size() + 1; Ctr8++) {
								for(int Ctr12 = 0; Ctr12 < balanceTypeAC.size(); Ctr12++) {
								   if(("Eop".equalsIgnoreCase(balanceTypeAC.get(Ctr12).getDescription()))	&& (vObjmrlprodTab.get(0).isEopFlag() == true)) {
							%>
							<th class="ui-state-default" data-eop="eop" nowrap><%=balanceTypeAC.get(Ctr12).getDescription().trim()%></th>
							<%}
							    if(("Average".equalsIgnoreCase(balanceTypeAC.get(Ctr12).getDescription())) && (vObjmrlprodTab.get(0).isAvgFlag() == true)) {
							%>
							<th class="ui-state-default" data-avg="avg" nowrap><%=balanceTypeAC.get(Ctr12).getDescription().trim()%></th>
							<%}
								if (("P & L".equalsIgnoreCase(balanceTypeAC.get(Ctr12).getDescription())) && (vObjmrlprodTab.get(0).isPnlFlag() == true)) {
							%>
							<th class="ui-state-default" data-pnl="pnl" nowrap><%=balanceTypeAC.get(Ctr12).getDescription().trim()%></th>
							<%}
								if (("Pool".equalsIgnoreCase(balanceTypeAC.get(Ctr12).getDescription())) && (vObjmrlprodTab.get(0).isPoolFlag() == true)) {
							%>
							<th class="ui-state-default" data-TvFlag="TvFlag" nowrap><%=balanceTypeAC.get(Ctr12).getDescription().trim()%></th>
							<%}
								if (("Tran Cnt".equalsIgnoreCase(balanceTypeAC.get(Ctr12).getDescription())) && (vObjmrlprodTab.get(0).isTransCountFlag() == true)) {
							%>
							<th class="ui-state-default" data-TransCountFlag="TransCountFlag" nowrap><%=balanceTypeAC.get(Ctr12).getDescription().trim()%></th>
							<%}
								if (("Tran Vol".equalsIgnoreCase(balanceTypeAC.get(Ctr12).getDescription())) && (vObjmrlprodTab.get(0).isTvFlag() == true)) {
							%>
							<th class="ui-state-default" nowrap><%=balanceTypeAC.get(Ctr12).getDescription().trim()%></th>
							<%
							    }
							 }
							%>
							<%if (vObjmrlprodTab.get(0).isCustRateFlag() == true) {%>
								<th class="ui-state-default" nowrap><message:message code="custRate"/>(%)</th>
							<%}%>
							<%if(vObjmrlprodTab.get(0).isPoolRateFlag() == true){%>
								<th class="ui-state-default" nowrap><message:message code="poolRate"/>(%)</th>
							<%}%>
							<%if(vObjmrlprodTab.get(0).isSpreadFlag() == true) {%>
								<th class="ui-state-default" nowrap><message:message code="spread"/>(%)</th>
							<%
							   }
							 }
							%>
						</tr>
					</thead>
				<tbody>
					<%for (Ctr = 0; Ctr < vObjmrlprodTab.size(); Ctr++) {%>
					<tr>
				    	<td id="mrlProductType<%=Ctr%>"
							<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr)
							.getCalcType())) {%>
							readonly="readonly" disabled="disabled"
							style="font-weight: bold !important; color: blue;" <%} else {%>
							style="color:blue;" <%}%>
							data-calcFormala="<%=vObjmrlprodTab.get(Ctr).getCalcFormala()%>"
							data-rownum="<%=Ctr%>"
							data-calctype="<%=vObjmrlprodTab.get(Ctr).getCalcType()%>"
							data-daysinyear="<%=vObjmrlprodTab.get(Ctr).getNoOfDaysInYear()%>"
							data-mrlType="<%=vObjmrlprodTab.get(Ctr).getMrlType()%>"><%=vObjmrlprodTab.get(Ctr).getMrlDesc()%>
						</td>
							<input type="hidden" id="mrlLine<%=CtrTab%><%=Ctr%>" name="mrlLine<%=CtrTab%><%=Ctr%>" value="<%=vObjmrlprodTab.get(Ctr).getColumnNames()%>"/>
							<input type="hidden" id="pdtLine<%=CtrTab%><%=Ctr%>" name="pdtLine<%=CtrTab%><%=Ctr%>" value="<%=vObjmrlprodTab.get(Ctr).getProducts()%>"/>
							<input type="hidden" id="period<%=CtrTab%>0" name="period<%=CtrTab%>0" value="<%=vObjmrlprodTab.get(Ctr).getPeriod1()%>" />
							<input type="hidden" id="period<%=CtrTab%>1" name="period<%=CtrTab%>1" value="<%=vObjmrlprodTab.get(Ctr).getPeriod2()%>" />
							<input type="hidden" id="period<%=CtrTab%>2" name="period<%=CtrTab%>2" value="<%=vObjmrlprodTab.get(Ctr).getPeriod3()%>" />
							<input type="hidden" id="period<%=CtrTab%>3" name="period<%=CtrTab%>3" value="<%=vObjmrlprodTab.get(Ctr).getPeriod4()%>" />
							<input type="hidden" id="period<%=CtrTab%>4" name="period<%=CtrTab%>4" value="<%=vObjmrlprodTab.get(Ctr).getPeriod5()%>" />
							<input type="hidden" id="period<%=CtrTab%>5" name="period<%=CtrTab%>5" value="<%=vObjmrlprodTab.get(Ctr).getPeriod6()%>" />
							<input type="hidden" id="period<%=CtrTab%>6" name="period<%=CtrTab%>6" value="<%=vObjmrlprodTab.get(Ctr).getPeriod7()%>" />
							<input type="hidden" id="period<%=CtrTab%>7" name="period<%=CtrTab%>7" value="<%=vObjmrlprodTab.get(Ctr).getPeriod8()%>" />
							<input type="hidden" id="period<%=CtrTab%>8" name="period<%=CtrTab%>8" value="<%=vObjmrlprodTab.get(Ctr).getPeriod9()%>" />
							<input type="hidden" id="period<%=CtrTab%>9" name="period<%=CtrTab%>9" value="<%=vObjmrlprodTab.get(Ctr).getPeriod10()%>" />
							<input type="hidden" id="period<%=CtrTab%>10" name="period<%=CtrTab%>10" value="<%=vObjmrlprodTab.get(Ctr).getPeriod11()%>" />
							<input type="hidden" id="period<%=CtrTab%>11" name="period<%=CtrTab%>11" value="<%=vObjmrlprodTab.get(Ctr).getPeriod12()%>" />
							<input type="hidden" id="period<%=CtrTab%>12" name="period<%=CtrTab%>12" value="<%=vObjmrlprodTab.get(Ctr).getPeriod13()%>" />
							<input type="hidden" id="period<%=CtrTab%>13" name="period<%=CtrTab%>13" value="<%=vObjmrlprodTab.get(Ctr).getPeriod14()%>" />
							<input type="hidden" id="period<%=CtrTab%>14" name="period<%=CtrTab%>14" value="<%=vObjmrlprodTab.get(Ctr).getPeriod15()%>" />
							<input type="hidden" id="period<%=CtrTab%>15" name="period<%=CtrTab%>15" value="<%=vObjmrlprodTab.get(Ctr).getPeriod16()%>" />
							<input type="hidden" id="period<%=CtrTab%>16" name="period<%=CtrTab%>16" value="<%=vObjmrlprodTab.get(Ctr).getPeriod17()%>" />
							<input type="hidden" id="period<%=CtrTab%>17" name="period<%=CtrTab%>17" value="<%=vObjmrlprodTab.get(Ctr).getPeriod18()%>" />
							<input type="hidden" id="eopFlag<%=CtrTab%><%=Ctr%>" name="eopFlag<%=CtrTab%><%=Ctr%>" value="<%=vObjmrlprodTab.get(Ctr).isEopFlag()%>" />
							<input type="hidden" id="avgFlag<%=CtrTab%><%=Ctr%>" name="avgFlag<%=CtrTab%><%=Ctr%>" value="<%=vObjmrlprodTab.get(Ctr).isAvgFlag()%>" />
							<input type="hidden" id="pnlFlag<%=CtrTab%><%=Ctr%>" name="pnlFlag<%=CtrTab%><%=Ctr%>" value="<%=vObjmrlprodTab.get(Ctr).isPnlFlag()%>" />
							<input type="hidden" id="poolFlag<%=CtrTab%><%=Ctr%>" name="poolFlag<%=CtrTab%><%=Ctr%>" value="<%=vObjmrlprodTab.get(Ctr).isPoolFlag()%>" />
							<input type="hidden" id="transCountFlag<%=CtrTab%><%=Ctr%>" name="transCountFlag<%=CtrTab%><%=Ctr%>" value="<%=vObjmrlprodTab.get(Ctr).isTransCountFlag()%>" />
							<input type="hidden" id="tvFlag<%=CtrTab%><%=Ctr%>" name="tvFlag<%=CtrTab%><%=Ctr%>" value="<%=vObjmrlprodTab.get(Ctr).isTvFlag()%>" />
							<input type="hidden" id="custRateFlag<%=CtrTab%><%=Ctr%>" name="custRateFlag<%=CtrTab%><%=Ctr%>" value="<%=vObjmrlprodTab.get(Ctr).isCustRateFlag()%>" />
							<input type="hidden" id="spreadFlag<%=CtrTab%><%=Ctr%>" name="spreadFlag<%=CtrTab%><%=Ctr%>" value="<%=vObjmrlprodTab.get(Ctr).isSpreadFlag()%>" />
						<td
							<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								readonly="readonly" disabled="disabled"	style="font-weight: bold !important;" <%}%>>
								<%=vObjmrlprodTab.get(Ctr).getProductsDesc()%></td>
							<%for(int Ctr8 = 0; Ctr8 < labelsAC.size() + 1; Ctr8++) {%>
							
							<%for(int Ctr1 = 0; Ctr1 < balanceTypeAC.size(); Ctr1++) {
								Map<Integer, String> eopVal = new HashMap<Integer, String>();
								eopVal.put(0, vObjmrlprodTab.get(Ctr).getEop1());
								eopVal.put(1, vObjmrlprodTab.get(Ctr).getEop2());
								eopVal.put(2, vObjmrlprodTab.get(Ctr).getEop3());
								eopVal.put(3, vObjmrlprodTab.get(Ctr).getEop4());
								eopVal.put(4, vObjmrlprodTab.get(Ctr).getEop5());
								eopVal.put(5, vObjmrlprodTab.get(Ctr).getEop6());
								eopVal.put(6, vObjmrlprodTab.get(Ctr).getEop7());
								eopVal.put(7, vObjmrlprodTab.get(Ctr).getEop8());
								eopVal.put(8, vObjmrlprodTab.get(Ctr).getEop9());
								eopVal.put(9, vObjmrlprodTab.get(Ctr).getEop10());
								eopVal.put(10, vObjmrlprodTab.get(Ctr).getEop11());
								eopVal.put(11, vObjmrlprodTab.get(Ctr).getEop12());
								eopVal.put(12, vObjmrlprodTab.get(Ctr).getEop13());
								eopVal.put(13, vObjmrlprodTab.get(Ctr).getEop14());
								eopVal.put(14, vObjmrlprodTab.get(Ctr).getEop15());
								eopVal.put(15, vObjmrlprodTab.get(Ctr).getEop16());
								eopVal.put(16, vObjmrlprodTab.get(Ctr).getEop17());
								eopVal.put(17, vObjmrlprodTab.get(Ctr).getEop18());
								String eopMnthVal = "";
								int searchKeyEopMnth = Ctr8;
								if (eopVal.containsKey(searchKeyEopMnth)) {
									eopMnthVal = (String) eopVal.get(searchKeyEopMnth);
								}
								Map<Integer, String> avgVal = new HashMap<Integer, String>();
								avgVal.put(0, vObjmrlprodTab.get(Ctr).getAvg1());
								avgVal.put(1, vObjmrlprodTab.get(Ctr).getAvg2());
								avgVal.put(2, vObjmrlprodTab.get(Ctr).getAvg3());
								avgVal.put(3, vObjmrlprodTab.get(Ctr).getAvg4());
								avgVal.put(4, vObjmrlprodTab.get(Ctr).getAvg5());
								avgVal.put(5, vObjmrlprodTab.get(Ctr).getAvg6());
								avgVal.put(6, vObjmrlprodTab.get(Ctr).getAvg7());
								avgVal.put(7, vObjmrlprodTab.get(Ctr).getAvg8());
								avgVal.put(8, vObjmrlprodTab.get(Ctr).getAvg9());
								avgVal.put(9, vObjmrlprodTab.get(Ctr).getAvg10());
								avgVal.put(10, vObjmrlprodTab.get(Ctr).getAvg11());
								avgVal.put(11, vObjmrlprodTab.get(Ctr).getAvg12());
								avgVal.put(12, vObjmrlprodTab.get(Ctr).getAvg13());
								avgVal.put(13, vObjmrlprodTab.get(Ctr).getAvg14());
								avgVal.put(14, vObjmrlprodTab.get(Ctr).getAvg15());
								avgVal.put(15, vObjmrlprodTab.get(Ctr).getAvg16());
								avgVal.put(16, vObjmrlprodTab.get(Ctr).getAvg17());
								avgVal.put(17, vObjmrlprodTab.get(Ctr).getAvg18());
								String avgMnthVal = "";
								int searchKeyAvgMnth = Ctr8;
								if (avgVal.containsKey(searchKeyAvgMnth)) {
									avgMnthVal = (String) avgVal.get(searchKeyAvgMnth);
								}
								Map<Integer, String> poolVal = new HashMap<Integer, String>();
								poolVal.put(0, vObjmrlprodTab.get(Ctr).getPool1());
								poolVal.put(1, vObjmrlprodTab.get(Ctr).getPool2());
								poolVal.put(2, vObjmrlprodTab.get(Ctr).getPool3());
								poolVal.put(3, vObjmrlprodTab.get(Ctr).getPool4());
								poolVal.put(4, vObjmrlprodTab.get(Ctr).getPool5());
								poolVal.put(5, vObjmrlprodTab.get(Ctr).getPool6());
								poolVal.put(6, vObjmrlprodTab.get(Ctr).getPool7());
								poolVal.put(7, vObjmrlprodTab.get(Ctr).getPool8());
								poolVal.put(8, vObjmrlprodTab.get(Ctr).getPool9());
								poolVal.put(9, vObjmrlprodTab.get(Ctr).getPool10());
								poolVal.put(10, vObjmrlprodTab.get(Ctr).getPool11());
								poolVal.put(11, vObjmrlprodTab.get(Ctr).getPool12());
								poolVal.put(12, vObjmrlprodTab.get(Ctr).getPool13());
								poolVal.put(13, vObjmrlprodTab.get(Ctr).getPool14());
								poolVal.put(14, vObjmrlprodTab.get(Ctr).getPool15());
								poolVal.put(15, vObjmrlprodTab.get(Ctr).getPool16());
								poolVal.put(16, vObjmrlprodTab.get(Ctr).getPool17());
								poolVal.put(17, vObjmrlprodTab.get(Ctr).getPool18());
								String poolMnthVal = "";
								int searchKeyPoolMnth = Ctr8;
								if (poolVal.containsKey(searchKeyPoolMnth)) {
									poolMnthVal = (String) poolVal.get(searchKeyPoolMnth);
								}
								Map<Integer, String> pnlVal = new HashMap<Integer, String>();
								pnlVal.put(0, vObjmrlprodTab.get(Ctr).getPnl1());
								pnlVal.put(1, vObjmrlprodTab.get(Ctr).getPnl2());
								pnlVal.put(2, vObjmrlprodTab.get(Ctr).getPnl3());
								pnlVal.put(3, vObjmrlprodTab.get(Ctr).getPnl4());
								pnlVal.put(4, vObjmrlprodTab.get(Ctr).getPnl5());
								pnlVal.put(5, vObjmrlprodTab.get(Ctr).getPnl6());
								pnlVal.put(6, vObjmrlprodTab.get(Ctr).getPnl7());
								pnlVal.put(7, vObjmrlprodTab.get(Ctr).getPnl8());
								pnlVal.put(8, vObjmrlprodTab.get(Ctr).getPnl9());
								pnlVal.put(9, vObjmrlprodTab.get(Ctr).getPnl10());
								pnlVal.put(10, vObjmrlprodTab.get(Ctr).getPnl11());
								pnlVal.put(11, vObjmrlprodTab.get(Ctr).getPnl12());
								pnlVal.put(12, vObjmrlprodTab.get(Ctr).getPnl13());
								pnlVal.put(13, vObjmrlprodTab.get(Ctr).getPnl14());
								pnlVal.put(14, vObjmrlprodTab.get(Ctr).getPnl15());
								pnlVal.put(15, vObjmrlprodTab.get(Ctr).getPnl16());
								pnlVal.put(16, vObjmrlprodTab.get(Ctr).getPnl17());
								pnlVal.put(17, vObjmrlprodTab.get(Ctr).getPnl18());
								String pnlMnthVal = "";
								int searchKeyPnlMnth = Ctr8;
								if (pnlVal.containsKey(searchKeyPnlMnth)) {
									pnlMnthVal = (String) pnlVal.get(searchKeyPnlMnth);
								}
								Map<Integer, String> tcountVal = new HashMap<Integer, String>();
								tcountVal.put(0, vObjmrlprodTab.get(Ctr).getTcount1());
								tcountVal.put(1, vObjmrlprodTab.get(Ctr).getTcount2());
								tcountVal.put(2, vObjmrlprodTab.get(Ctr).getTcount3());
								tcountVal.put(3, vObjmrlprodTab.get(Ctr).getTcount4());
								tcountVal.put(4, vObjmrlprodTab.get(Ctr).getTcount5());
								tcountVal.put(5, vObjmrlprodTab.get(Ctr).getTcount6());
								tcountVal.put(6, vObjmrlprodTab.get(Ctr).getTcount7());
								tcountVal.put(7, vObjmrlprodTab.get(Ctr).getTcount8());
								tcountVal.put(8, vObjmrlprodTab.get(Ctr).getTcount9());
								tcountVal.put(9, vObjmrlprodTab.get(Ctr).getTcount10());
								tcountVal.put(10, vObjmrlprodTab.get(Ctr).getTcount11());
								tcountVal.put(11, vObjmrlprodTab.get(Ctr).getTcount12());
								tcountVal.put(12, vObjmrlprodTab.get(Ctr).getTcount13());
								tcountVal.put(13, vObjmrlprodTab.get(Ctr).getTcount14());
								tcountVal.put(14, vObjmrlprodTab.get(Ctr).getTcount15());
								tcountVal.put(15, vObjmrlprodTab.get(Ctr).getTcount16());
								tcountVal.put(16, vObjmrlprodTab.get(Ctr).getTcount17());
								tcountVal.put(17, vObjmrlprodTab.get(Ctr).getTcount18());
								String tcountMnthVal = "";
								int searchKeytcountMnth = Ctr8;
								if (tcountVal.containsKey(searchKeytcountMnth)) {
									tcountMnthVal = (String) tcountVal.get(searchKeytcountMnth);
								}
								Map<Integer, String> tvolumeVal = new HashMap<Integer, String>();
								tvolumeVal.put(0, vObjmrlprodTab.get(Ctr).getTvolume1());
								tvolumeVal.put(1, vObjmrlprodTab.get(Ctr).getTvolume2());
								tvolumeVal.put(2, vObjmrlprodTab.get(Ctr).getTvolume3());
								tvolumeVal.put(3, vObjmrlprodTab.get(Ctr).getTvolume4());
								tvolumeVal.put(4, vObjmrlprodTab.get(Ctr).getTvolume5());
								tvolumeVal.put(5, vObjmrlprodTab.get(Ctr).getTvolume6());
								tvolumeVal.put(6, vObjmrlprodTab.get(Ctr).getTvolume7());
								tvolumeVal.put(7, vObjmrlprodTab.get(Ctr).getTvolume8());
								tvolumeVal.put(8, vObjmrlprodTab.get(Ctr).getTvolume9());
								tvolumeVal.put(9, vObjmrlprodTab.get(Ctr).getTvolume10());
								tvolumeVal.put(10, vObjmrlprodTab.get(Ctr).getTvolume11());
								tvolumeVal.put(11, vObjmrlprodTab.get(Ctr).getTvolume12());
								tvolumeVal.put(12, vObjmrlprodTab.get(Ctr).getTvolume13());
								tvolumeVal.put(13, vObjmrlprodTab.get(Ctr).getTvolume14());
								tvolumeVal.put(14, vObjmrlprodTab.get(Ctr).getTvolume15());
								tvolumeVal.put(15, vObjmrlprodTab.get(Ctr).getTvolume16());
								tvolumeVal.put(16, vObjmrlprodTab.get(Ctr).getTvolume17());
								tvolumeVal.put(17, vObjmrlprodTab.get(Ctr).getTvolume18());
								String tvolumeMnthVal = "";
								int searchKeytvolumeMnth = Ctr8;
								if (tvolumeVal.containsKey(searchKeytvolumeMnth)) {
									tvolumeMnthVal = (String) tvolumeVal.get(searchKeytvolumeMnth);
								}
							%>
							<%
							  if(("Eop".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription()))	&& (vObjmrlprodTab.get(Ctr).isEopFlag() == true)) {
							%>
							<td><input class=" x-form-text x-form-field" type="text"
								<%if (Ctr8 == labelsAC.size()) {%>
								onkeypress='return isValidYTD(event,this)' <%} else {%>
								onkeypress='return isValidData(event,this)' <%}%>
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								readonly="readonly" disabled="disabled"
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthEop<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>" name="MonthEop<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (labelsAC.size() == Ctr8) {%>
								onblur="fnEopCalc(<%=vObjmrlprodTab.get(0).getTabId()%>,this,<%=Ctr%>,<%=labelsAC.size()%>,<%=Ctr8%>,'EopYTD');"
								<%} else {%>
								onblur="fnEopCalc(<%=vObjmrlprodTab.get(0).getTabId()%>,this,<%=Ctr%>,<%=labelsAC.size()%>,<%=Ctr8%>,'');"
								<%}%> <%if (ValidationUtil.isValid(eopMnthVal)) {%>
								value="<%=eopMnthVal%>" <%} else {%> value="" <%}%> /> <input
								type="hidden" id="sesMonthEop<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthEop<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(eopMnthVal)) {%>
								value="<%=eopMnthVal%>" <%} else {%> value="" <%}%> />
							</td>
								<%}else if(("Average".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(Ctr).isAvgFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								<%if (Ctr8 == labelsAC.size()) {%>
								onkeypress='return isValidYTD(event,this)' <%} else {%>
								onkeypress='return isValidData(event,this)' <%}%>
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								readonly="readonly" disabled="disabled"
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthAverage<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthAverage<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (balanceTypeAC.size() == Ctr8 - 1) {%>
								onblur="fnAverageCalc(<%=vObjmrlprodTab.get(0).getTabId()%>,this,<%=Ctr%>,<%=labelsAC.size()%>,<%=Ctr8%>,'AvgYTD');"
								<%} else {%>
								onblur="fnAverageCalc(<%=vObjmrlprodTab.get(0).getTabId()%>,this,<%=Ctr%>,<%=labelsAC.size()%>,<%=Ctr8%>,'');"
								<%}%> <%if (ValidationUtil.isValid(avgMnthVal)) {%>
								value="<%=avgMnthVal%>" <%} else {%> value="" <%}%> /> <input
								type="hidden" id="sesMonthAverage<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthAverage<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(avgMnthVal)) {%>
								value="<%=avgMnthVal%>" <%} else {%> value="" <%}%> />
							</td>
							<%} else if (("P & L".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(Ctr).isPnlFlag() == true)) {%>
							
							
							<td><input class=" x-form-text x-form-field" type="text"
								<%if (Ctr8 == labelsAC.size()) {%>
								onkeypress='return isValidYTD(event,this)' <%} else {%>
								onkeypress='return isValidData(event,this)' <%}%>
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								readonly="readonly" disabled="disabled"
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPL<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>" name="MonthPL<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (balanceTypeAC.size() == Ctr8 - 1) {%>
								onblur="fnPAndLCalc(<%=vObjmrlprodTab.get(0).getTabId()%>,this,<%=Ctr%>,<%=labelsAC.size()%>,<%=Ctr8%>,'PnlYTD');"
								<%} else {%>
								onblur="fnPAndLCalc(<%=vObjmrlprodTab.get(0).getTabId()%>,this,<%=Ctr%>,<%=labelsAC.size()%>,<%=Ctr8%>,'');"
								<%}%> <%if (ValidationUtil.isValid(pnlMnthVal)) {%>
								value="<%=pnlMnthVal%>" <%} else {%> value="" <%}%> /> <input
								type="hidden" id="sesMonthPL<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPL<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(pnlMnthVal)) {%>
								value="<%=pnlMnthVal%>" <%} else {%> value="" <%}%> />
							</td>
							<%} else if (("Pool".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(Ctr).isPoolFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								<%if (Ctr8 == labelsAC.size()) {%>
								onkeypress='return isValidYTD(event,this)' <%} else {%>
								onkeypress='return isValidData(event,this)' <%}%>
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPool<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPool<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(poolMnthVal)) {%>
								value="<%=poolMnthVal%>" <%} else {%> value="" <%}%> /> <input
								type="hidden" id="sesMonthPool<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPool<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(poolMnthVal)) {%>
								value="<%=poolMnthVal%>" <%} else {%> value="" <%}%> />
							</td>
							<%} else if (("Tran Cnt".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(Ctr).isTransCountFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								<%if (Ctr8 == labelsAC.size()) {%>
								onkeypress='return isValidYTD(event,this)' <%} else {%>
								onkeypress='return isValidData(event,this)' <%}%>
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								readonly="readonly" disabled="disabled"
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthTranCnt<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthTranCnt<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (balanceTypeAC.size() == Ctr8 - 1) {%>
								onblur="fnTCountCalc(<%=vObjmrlprodTab.get(0).getTabId()%>,this,<%=Ctr%>,<%=labelsAC.size()%>,<%=Ctr8%>,'TCountYTD');"
								<%} else {%>
								onblur="fnTCountCalc(<%=vObjmrlprodTab.get(0).getTabId()%>,this,<%=Ctr%>,<%=labelsAC.size()%>,<%=Ctr8%>,'');"
								<%}%> <%if (ValidationUtil.isValid(tcountMnthVal)) {%>
								value="<%=tcountMnthVal%>" <%} else {%> value="" <%}%> /> <input
								type="hidden" id="sesMonthTranCnt<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthTranCnt<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(tcountMnthVal)) {%>
								value="<%=tcountMnthVal%>" <%} else {%> value="" <%}%> />
							</td>
							<%} else if (("Tran Vol".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(Ctr).isTvFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								<%if (Ctr8 == labelsAC.size()) {%>
								onkeypress='return isValidYTD(event,this)' <%} else {%>
								onkeypress='return isValidData(event,this)' <%}%>
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								readonly="readonly" disabled="disabled"
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthTranVol<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthTranVol<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (balanceTypeAC.size() == Ctr8 - 1) {%>
								onblur="fnTVolumeCalc(<%=vObjmrlprodTab.get(0).getTabId()%>,this,<%=Ctr%>,<%=labelsAC.size()%>,<%=Ctr8%>,'TVolumeYTD');"
								<%} else {%>
								onblur="fnTVolumeCalc(<%=vObjmrlprodTab.get(0).getTabId()%>,this,<%=Ctr%>,<%=labelsAC.size()%>,<%=Ctr8%>,'');"
								<%}%> <%if (ValidationUtil.isValid(tvolumeMnthVal)) {%>
								value="<%=tvolumeMnthVal%>" <%} else {%> value="" <%}%> /> <input
								type="hidden" id="sesMonthTranVol<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthTranVol<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(tvolumeMnthVal)) {%>
								value="<%=tvolumeMnthVal%>" <%} else {%> value="" <%}%> />
							</td>
							<%}%>
							<%}%>

							<%Map<Integer, String> custRateVal = new HashMap<Integer, String>();
								custRateVal.put(0, vObjmrlprodTab.get(Ctr).getCustRate1());
								custRateVal.put(1, vObjmrlprodTab.get(Ctr).getCustRate2());
								custRateVal.put(2, vObjmrlprodTab.get(Ctr).getCustRate3());
								custRateVal.put(3, vObjmrlprodTab.get(Ctr).getCustRate4());
								custRateVal.put(4, vObjmrlprodTab.get(Ctr).getCustRate5());
								custRateVal.put(5, vObjmrlprodTab.get(Ctr).getCustRate6());
								custRateVal.put(6, vObjmrlprodTab.get(Ctr).getCustRate7());
								custRateVal.put(7, vObjmrlprodTab.get(Ctr).getCustRate8());
								custRateVal.put(8, vObjmrlprodTab.get(Ctr).getCustRate9());
								custRateVal.put(9, vObjmrlprodTab.get(Ctr).getCustRate10());
								custRateVal.put(10, vObjmrlprodTab.get(Ctr).getCustRate11());
								custRateVal.put(11, vObjmrlprodTab.get(Ctr).getCustRate12());
								custRateVal.put(12, vObjmrlprodTab.get(Ctr).getCustRate13());
								custRateVal.put(13, vObjmrlprodTab.get(Ctr).getCustRate14());
								custRateVal.put(14, vObjmrlprodTab.get(Ctr).getCustRate15());
								custRateVal.put(15, vObjmrlprodTab.get(Ctr).getCustRate16());
								custRateVal.put(16, vObjmrlprodTab.get(Ctr).getCustRate17());
								custRateVal.put(17, vObjmrlprodTab.get(Ctr).getCustRate18());
								String custRateMnthVal = "";
								int searchKeycustRateMnth = Ctr8;
								if (custRateVal.containsKey(searchKeycustRateMnth)) {
									custRateMnthVal = (String) custRateVal.get(searchKeycustRateMnth);
								}
							%>
							
							<%if (vObjmrlprodTab.get(0).isCustRateFlag() == true) {%>
							<td><input class=" x-form-text x-form-field" type="text"
								<%if (Ctr8 == labelsAC.size()) {%>
								onkeypress='return isValidYTD(event,this)' <%} else {%>
								onkeypress='return isValidData(event,this)' <%}%>
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthcustRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthcustRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(custRateMnthVal)) {%>
								value="<%=custRateMnthVal%>" <%} else {%> value="" <%}%> /> <input
								type="hidden" id="sesMonthcustRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthcustRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(custRateMnthVal)) {%>
								value="<%=custRateMnthVal%>" <%} else {%> value="" <%}%> />
							</td>
							<%}%>

							<%if ((Ctr8 == 0)	&& (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate1())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate1()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate1())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate1()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 1) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate2())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate2()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate2())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate2()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 2) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate3())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate3()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate3())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate3()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 3) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate4())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate4()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate4())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate4()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 4) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {	%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate5())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate5()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate5())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate5()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 5) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate6())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate6()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate6())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate6()%>"
								<%} else {%> value="" <%}%> /></td>
							<%} else if ((Ctr8 == 6) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate7())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate7()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate7())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate7()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 7) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {	%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate8())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate8()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate8())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate8()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 8) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate9())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate9()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate9())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate9()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 9) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate10())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate10()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate10())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate10()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 10) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate11())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate11()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate11())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate11()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 11) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate12())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate12()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate12())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate12()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 12) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate13())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate13()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate13())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate13()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 13) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate14())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate14()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate14())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate14()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 14) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate15())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate15()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate15())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate15()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 15) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate16())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate16()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate16())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate16()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 16) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate17())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate17()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate17())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate17()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else if ((Ctr8 == 17) && (vObjmrlprodTab.get(0).isPoolRateFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="MonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate18())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate18()%>"
								<%} else {%> value="" <%}%> /> <input type="hidden"
								id="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthPoolRate<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								<%if (ValidationUtil.isValid(vObjmrlprodTab.get(Ctr).getPoolRate18())) {%>
								value="<%=vObjmrlprodTab.get(Ctr).getPoolRate18()%>"
								<%} else {%> value="" <%}%> />
							</td>
							<%} else {%>
							
							<%if (vObjmrlprodTab.get(0).isPoolRateFlag() == true) {%>
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="MonthPoolRate<%=Ctr%><%=labelsAC.size()%>"
								name="MonthPoolRate<%=Ctr%><%=labelsAC.size()%>" value="" /> <input
								type="hidden" id="sesMonthPoolRate<%=Ctr%><%=labelsAC.size()%>"
								name="sesMonthPoolRate<%=Ctr%><%=labelsAC.size()%>" value="" />
							</td>
							<%}%>
							<%}%>
							
							<%if (vObjmrlprodTab.get(0).isSpreadFlag() == true) {%>
							<td><input class=" x-form-text x-form-field" type="text"
								readonly="readonly" disabled="disabled"
								<%if ("C".equalsIgnoreCase(vObjmrlprodTab.get(Ctr).getCalcType())) {%>
								style="font-weight: bold !important; text-align: right;"
								<%} else {%> style="text-align:right;width:100%;" <%}%>
								id="Monthspread<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="Monthspread<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>" /> <input type="hidden"
								id="sesMonthspread<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>"
								name="sesMonthspread<%=vObjmrlprodTab.get(0).getTabId()%><%=appendZero(Ctr8)%><%=appendZero(Ctr)%>" /></td>
							<%}%>
							<%}%>
						</tr>
							<%}%>
						<tr>
							<td style="font-weight: bold;"><message:message code="mrlTotal"/></td>
							<td></td>
							<%for (int Ctr81 = 0; Ctr81 < labelsAC.size() + 1; Ctr81++) {
								  for (int Ctr1 = 0; Ctr1 < balanceTypeAC.size(); Ctr1++) {
								    if (("Eop".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isEopFlag() == true)) {
							%>
							<td><input class=" x-form-text x-form-field" type="text"
								onkeypress='return isValidData(event,this)'
								<%if (Ctr81 == labelsAC.size()) {%> <%}%>
								style="font-weight: bold !important; text-align: right;"
								id="EopMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="EopMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								<%if (Ctr81 == labelsAC.size()) {%> onblur="mrlEopTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'EopYTD','');"
								<%}else{%>
									onblur="mrlEopTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'Eop','');" 
								<%}%>
								/>
								<input type="hidden" id="sesEopMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="sesEopMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>" />
							</td>
							<%} else if (("Average".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isAvgFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								onkeypress='return isValidData(event,this)'
								style="font-weight: bold !important; text-align: right;"
								id="AvgMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="AvgMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								<%if (Ctr81 == labelsAC.size()) {%> onblur="mrlAvgTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'AvgYTD','');"
								<%}else{%>
									onblur="mrlAvgTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'Avg','');" 
								<%}%>
								/>
								<input type="hidden" id="sesAvgMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="sesAvgMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>" />
							</td>
							<%} else if (("P & L".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isPnlFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								onkeypress='return isValidData(event,this)'
								style="font-weight: bold !important; text-align: right;"
								id="PLMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="PLMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								<%if (Ctr81 == labelsAC.size()) {%> onblur="mrlPLTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'PLYTD','');"
								<%}else{%>
									onblur="mrlPLTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'PL','');" 
								<%}%>
								/>
								<input type="hidden" id="sesPLMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="sesPLMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>" />
							</td>
							<%} else if (("Pool".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isPoolFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								onkeypress='return isValidData(event,this)'
								style="font-weight: bold !important; text-align: right;"
								readonly="readonly" disabled="disabled"
								id="PoolMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="PoolMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								<%if (Ctr81 == labelsAC.size()) {%> onblur="mrlTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'Pool','');"
								<%}else{%>
									onblur="mrlTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'Pool','');" 
								<%}%>
								/>
								<input type="hidden" id="sesPoolMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="sesPoolMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>" />
							</td>
							<%} else if (("Tran Cnt".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isTransCountFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								onkeypress='return isValidData(event,this)'
								style="font-weight: bold !important; text-align: right;"
								id="TcntMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="TcntMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								<%if (Ctr81 == labelsAC.size()) {%> onblur="mrlTcntTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'TcntYTD','');"
								<%}else{%>
									onblur="mrlTcntTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'Tcnt','');" 
								<%}%>
								/>
								<input type="hidden" id="sesTcntMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="sesTcntMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>" />
							</td>
							<%} else if (("Tran Vol".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isTvFlag() == true)) {%>
							
							<td><input class=" x-form-text x-form-field" type="text"
								onkeypress='return isValidData(event,this)'
								style="font-weight: bold !important; text-align: right;"
								id="TvolMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="TvolMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								<%if (Ctr81 == labelsAC.size()) {%> onblur="mrlTvolTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'TvolYTD','');"
								<%}else{%>
									onblur="mrlTvolTotal(this,<%=vObjmrlprodTab.size()%>,<%=vObjmrlprodTab.get(0).getTabId()%>,<%=Ctr81%>,'Tvol','');" 
								<%}%>
								/>
								<input type="hidden" id="sesTvolMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>"
								name="sesTvolMonthmrl<%=vObjmrlprodTab.get(0).getTabId()%><%=Ctr81%><%=vObjmrlprodTab.size()%>" />
							</td>
							<%}%>
							<%}%>

							<%if (vObjmrlprodTab.get(0).isCustRateFlag() == true) {%>
								<td>&nbsp;</td>
							<%}%>
							<%if (vObjmrlprodTab.get(0).isPoolRateFlag() == true) {%>
								<td>&nbsp;</td>
							<%}%>
							<%if (vObjmrlprodTab.get(0).isSpreadFlag() == true) {%>
								<td>&nbsp;</td>
							<% }
							 }
							%>
						</tr>
						   <%
							if(vObjmrlprodTab.size() < 20) {
							  for(Ctr = vObjmrlprodTab.size(); Ctr < 19; Ctr++) {
						    %>
						 <tr>
							<td>&nbsp;</td>
							<td>&nbsp;</td>
							<%for (int Ctr81 = 0; Ctr81 < labelsAC.size() + 1; Ctr81++) {
							   for (int Ctr1 = 0; Ctr1 < balanceTypeAC.size(); Ctr1++) {
								if (("Eop".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isEopFlag() == true)) {
							%>
							<td>&nbsp;</td>
							<%} else if (("Average".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isAvgFlag() == true)) {%>
							<td>&nbsp;</td>
							<%} else if (("P & L".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isPnlFlag() == true)) {%>
							<td>&nbsp;</td>
							<%} else if (("Pool".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isPoolFlag() == true)) {%>
							<td>&nbsp;</td>
							<%} else if (("Tran Cnt".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isTransCountFlag() == true)) {%>
							<td>&nbsp;</td>
							<%} else if (("Tran Vol".equalsIgnoreCase(balanceTypeAC.get(Ctr1).getDescription())) && (vObjmrlprodTab.get(0).isTvFlag() == true)) {%>
							<td>&nbsp;</td>
							<%}%>
							<%}%>
							<%if (vObjmrlprodTab.get(0).isCustRateFlag() == true) {%>
								<td>&nbsp;</td>
							<%}%>
							<%if (vObjmrlprodTab.get(0).isPoolRateFlag() == true) {%>
								<td>&nbsp;</td>
							<%}%>
							<%if (vObjmrlprodTab.get(0).isSpreadFlag() == true) {%>
								<td>&nbsp;</td>
							<% }
							 }
							%>
						</tr>
							<%}%>
						<%}%>
				</table>
				<script>
				 	Computecalc(<%=vObjmrlprodTab.size()%>,<%=labelsAC.size()%>,<%=CtrTab%>);
			    </script>
			    <%}%>
			</div>

			<%CtrTab++;
			  }
			%>
			<script type="text/javascript">
		
				var tabCount=<%=intTabCount%>;
				if(tabCount>0){
				  tabs = new Ext.TabPanel({
			        renderTo: 'tabs1',
			        width:'100%',
			        activeTab: 0,
			        margin:'10 0 0 10',
			        frame:true,
			        defaults:{autoHeight: true},
			        listeners: {
			    		beforetabchange: function(tabpanel, newTab, oldTab){
			    			  showProgressBar();
			    		},
			    		tabchange: function(tabpanel, tab){
			    			hideProgressBar();
			    		},
			    	},
			        items:[
				         <%for (Ctr = 0; Ctr < tabAC.size(); Ctr++) {
							vObjTab = (NumSubTabVb) tabAC.get(Ctr);
							int tabID=Ctr + 1;%>
					      	{contentEl:'tab<%=tabID%>', title: '<%=vObjTab.getDescription().trim()%>',id:'tab<%=tabID%>'}<%if (Ctr != (tabAC.size() - 1)) {%>,<%}%>
 						<%}%> 
			           ]
				   });

				<%for (Ctr = 0; Ctr < tabAC.size(); Ctr++) {
					  vObjTemplate = (ArrayList) planningDataAC.get(Ctr);
					  int tabID=Ctr + 1;%>
					  
 		  			  tabs.getItem('tab<%=tabID%>').on('activate', function(){
		    			  showProgressBar();
			  			  tabGrid(<%=tabID%>,<%=vObjTemplate.get(0).getTemplateId()%>);
				  		  var oucStatus= document.getElementById('oucStatus').value;
							 if(oucStatus== "40" || oucStatus== "30"){
							 	if($("#tab"+<%=tabID%>+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").length>0){
							      $("#tab"+<%=tabID%>+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").find("input,checkbox,select,img").attr("disabled", true);
								}
						   	 }
			  		 });
 		  			
			  	<%}%> 
			}
		</script>
	</div>
</form>
	
<%if (strResult.trim().length() > 0) {
	if ("F".equalsIgnoreCase(strSeverity)) {
%>
<script>
	$.msgBox({
		title:"<message:message code='error' javaScriptEscape='true' />",
	    content:"<%=strResult%>",
	    type:"error"
	});
	document.getElementById('strEResult').value="<%=strResult%>";
</script>
<%} else if ("S".equalsIgnoreCase(strSeverity)) {%>
<script>
 <%if ((!"SAVERETRIEVE".equalsIgnoreCase(exceptionCode.getActionType())) && (!"Success".equalsIgnoreCase(exceptionCode.getActionType()))) {%>
 	$.msgBox({
	    title:"<message:message code='success' javaScriptEscape='true' />",
	    content:"<%=strResult%>"
	});
<%}%>
document.getElementById('strSResult').value="<%=strResult%>";
</script>
<%
	}
}
%>
<div style="width: 100%; position: absolute; bottom: 0; text-align: center; background-color: #D4EEF9 !important">
  <table id="btnSaveClose" style="width: 100%;" cellpadding="" cellspacing="">
	<tr>
		<td style="padding-right: 35px; display: none;" id="imgSave">
			<a href="#" title="<message:message code="save" />" class="button save" onclick="saveRecord()"><message:message code="save" /></a>
		</td>
		<td style="padding-right: 35px; display: none;" id="imgClose">
			<a href="#" title="<message:message code="close" />" class="button reject" onclick="lightPopCloseSelection()"><message:message code="close" /></a>
		</td>
		<td style="padding-right: 35px; display: none;" id="imgApproverec">
			<a href="#" title="<message:message code="approve" />" class="button approve" onclick="approveRecord()"><message:message code="approve" /></a>
		</td>
		<td style="padding-right: 35px; display: none;" id="imgSubmit">
			<a href="#" title="<message:message code="submit" />" class="button save" onclick="submitRecord()"><message:message code="submit" /></a>
		</td>
		<td style="padding-right: 35px; display: none;" id="imgRejectrec">
			<a href="#" title="<message:message code="reject" />" class="button reject" onclick="rejectRecord()"><message:message code="reject" /></a>
		</td>
	 </tr>
  </table>
</div>
</div>