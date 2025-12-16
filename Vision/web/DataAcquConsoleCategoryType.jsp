<%@page import="com.vision.vb.DataAcquConsoleVb"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<!-- <script type="text/javascript" src="js/StringUtils.js"></script> -->
<%@include file="StringUtils.jsp" %>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	
	int PopCtr=0;
	int pageSize = 20;
	int popCategoryRecCount= 0;
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows =0;
	int index =0;
	String categoryTypedisplayMessage = "";
	String actionType = "Clear";
	String strResult          = "";
  	String strCategoryTypeSeverity        = "";
	DataAcquConsoleVb vObjMain = null;
	List<DataAcquConsoleVb> acqList = null;
	ArrayList<Object> acqListData = new ArrayList<Object>();
  	HttpSession httpses = request.getSession();
  	ExceptionCode exceptionCode = null;
  	int intRecCount=0;
  	int seq=0;
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new DataAcquConsoleVb();
	}
	if (request.getAttribute("dataAcqDrillDownPageLoadValues") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("dataAcqDrillDownPageLoadValues");
		vObjMain = (DataAcquConsoleVb)exceptionCode.getOtherInfo();
		acqList = (List<DataAcquConsoleVb>)exceptionCode.getRequest();
		if(exceptionCode.getErrorCode() == 1){
			strCategoryTypeSeverity = "S";
			popCategoryRecCount =acqList.size();
		}else{
			strCategoryTypeSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
	}
	if(popCategoryRecCount > 0){
		 vObjMain.setTotalRows(popCategoryRecCount);
		 totalRows = vObjMain.getTotalRows();
		 index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
		 seq=((index-1) * pageSize);
		 ResourceBundle rsb = CommonUtils.getResourceManger();
	 	 categoryTypedisplayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
	}
%>
<%if(exceptionCode.getErrorCode() !=1){
  	strResult = exceptionCode.getErrorMsg();
	strResult = strResult.replace("'", "");
	strResult = strResult.replace('"', ' ');
	strResult = strResult.replaceAll("  ", "");
	strResult = strResult.trim();
	if(strResult.indexOf(" ORA-")>0)
		strResult = strResult.substring(0, strResult.indexOf(" ORA-"));
%>
<script>
	 getErrorMsg ='<%=strResult%>'; 
	$.msgBox({
		title:"<message:message code='error' javaScriptEscape='true' />", 
		    content:getErrorMsg,
		    type:"error",
		     afterClose: function() { 
		    	document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
				$('body > #commonOverlay').remove();
		    }
		});
</script>
<%}%>
<%if(acqList != null){%>
	<script>
	$( "#lightcontentreview" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
	});
	function setHeightPop1(){
		var w=$('#center').parent().width();
		var Cw=(w*96)/100;
		var Lw= (w*2)/100;
		$('.white_overlaycontentreview').css('left',Lw);
		$('.white_overlaycontentreview').css('width',Cw);
		$('.white_overlaycontentreview').css('max-width',Cw);
		$('.white_overlaycontentreview').css('top','');
		$('.white_overlaycontentreview').removeClass("top");
		
		var h=$('#center').parent().height();
		var Ch=(h*95)/100;
		var barHeight=$('#lightcontentreview > .wowwindow-controlbar').height();
		$('#lightcontentreview').css('height',Ch);
		$('.slidingDiv1').css('height',Ch-barHeight);
	}
	setHeightPop1();
	$(window).resize( function () {
		tablePop1.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { tablePop1.fnAdjustColumnSizing(false);}, 100);
     });
     
     function addControlsCategoryType(intIndex,enableA,enableAdd){
     
		var tableObj = $(".slidingDiv1 > #gridtableID");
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
	    
	    if(intIndex % 2==0)
			e1.className  = 'row1';
	    else
	    	e1.className  = 'row2';
		
	    td1.align='center';
	    td2.align='left';
	    td3.align='right';
	    td4.align='right';
	    td5.align='right';
	    td6.align='right';
	    td7.align='right';
	    td8.align='right';
	    td9.align='right';
	    td10.align='right';
	    td11.align='right';
	    td12.align='right';
	    
	    td1.innerHTML=<%=seq%>+intIndex;     
	    td2.innerHTML= "<label type=text style='text-align:left !important;color:blue;cursor:pointer;white-space: nowrap;' class='CategoryReports" + intIndex + "' name='txtStakeholder" + intIndex + "' id='txtStakeholder" + intIndex + "'/><input type='hidden' name='leBook" + intIndex + "' id='txtLeBook" + intIndex + "' value=''><input type='hidden' name='country" + intIndex + "' id='txtCountry" + intIndex + "' value=''>";
		td3.innerHTML= "<label type=text style='text-align:left;color:#000;' name='txtDataColumn1_" + intIndex + "' id='txtDataColumn1_" + intIndex + "'/>";
	    td4.innerHTML= "<label type=text style='text-align:right;width: 50px;color:#000;' name='txtDataColumn2_" + intIndex + "' id='txtDataColumn2_" + intIndex + "'/>";
	    td5.innerHTML= "<label type=text style='text-align:right;width: 50px;color:#000;' name='txtDataColumn3_" + intIndex + "' id='txtDataColumn3_" + intIndex + "'/>";
		td6.innerHTML= "<label type=text style='text-align:right;width: 50px;color:#000;' name='txtDataColumn4_" + intIndex + "' id='txtDataColumn4_" + intIndex + "'/>";
		td7.innerHTML= "<label type=text style='text-align:right;width: 50px;' name='txtDataColumn5_" + intIndex + "' id='txtDataColumn5_" + intIndex + "'/><img id='txtimgDataColumn5_" + intIndex + "' src='images/Reports.png' width='12' height='12' style='cursor:pointer;'/>";
		td8.innerHTML= "<label type=text style='text-align:right;width: 50px;color:#000;' name='txtDataColumn6_" + intIndex + "' id='txtDataColumn6_" + intIndex + "'/>";
	    td9.innerHTML= "<label type=text style='text-align:right;width: 50px;color:#000;' name='txtDataColumn7_" + intIndex + "' id='txtDataColumn7_" + intIndex + "'/>";
	    td10.innerHTML= "<label type=text style='text-align:right;width: 50px;color:#000;' name='txtDataColumn8_" + intIndex + "' id='txtDataColumn8_" + intIndex + "'/>";
		td11.innerHTML= "<label type=text style='text-align:right;width: 50px;color:#000;' name='txtDataColumn9_" + intIndex + "' id='txtDataColumn9_" + intIndex + "'/>";
		td12.innerHTML= "<label type=text style='text-align:right;width: 50px;' name='txtDataColumn10_" + intIndex + "' id='txtDataColumn10_" + intIndex + "'/><img id='txtimgDataColumn10_" + intIndex + "'src='images/Reports.png' width='12' height='12' style='cursor:pointer;'/>";
		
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
			$(".slidingDiv1 > #gridtableID > tbody")[0].appendChild(e1);
		}else{
			if($('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').length > 0){
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').html(td1);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td2);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td3);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td4);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td5);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td6);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td7);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td8);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td9);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td10);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td11);
				$('.slidingDiv1 > #gridtableID > tbody > tr#'+intIndex+'').append(td12);
			}else{
				$(".slidingDiv1 > #gridtableID > tbody")[0].appendChild(e1);
		}
	 }
	}
	
	function createControlsCategoryType(intVal, profileAdd){
	    for(intIndex = 0; intIndex < intVal; intIndex++){
	        if(intIndex==0){
	        	 addControlsCategoryType(intIndex,false,profileAdd);
	        }else{
	        	 var cls="row2";
	             if(intIndex%2 ==0){
	                 cls="row1";
	             }
				$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	        }
	    }
	}
	
	function navPageCategoryType(d){
		var index = parseInt(document.getElementById("txtInternalStatus").value);
		if(index == 0)
			index = index + 1;
		index +=d;
		refreshDataProviderCategoryType(index);	
	}
	function refreshDataProviderCategoryType(start){
	
		document.getElementById("txtCurrentPage").value = start;
		document.getElementById("txtInternalStatus").value = start;
		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   	var queryString = '';
	   	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	    queryString=queryString+'currentPage='+start;
	   	queryString=queryString+'&internalStatus='+start;
		queryString=queryString+'&reportId=ACQ_CON_EN';
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		
	   	queryString = $("#frmDataAcquConsoleCategoryType").serialize();
	   	
    	var categoryType='';
    	if(document.getElementById('categoryType')){
    	   categoryType=document.getElementById('categoryType').value;
    	}
    	var spanVal=$('#labelPop1 > span').html();
	
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'drillDownCategoryType.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
				showProgressBar();
   	 	 	 },complete: function (){
	          	hideProgressBar();
	          	if(stringHasValue(getErrorMsg)){
	          		getErrorMsg=null;
	          		return false;
	          	}
	        	document.getElementById('lightcontentreview').style.display='block';
				document.getElementById('fadecontentreview').style.display='block';
				document.getElementById('categoryType').value=categoryType;
				$('#labelPop1 > span').html(spanVal);
				/*Setting Datatable Height*/				
				var lightcontentreviewH=$('#lightcontentreview').height();
				var barHeight=$('#lightcontentreview > .wowwindow-controlbar').height();
				$('.slidingDiv1').css('height',lightcontentreviewH-barHeight-10);
				var slidingDiv1H=$('.slidingDiv1').height();
				var slidingDiv1TableH=(slidingDiv1H*80)/100-20;
				
				tablePop1=$('.slidingDiv1 > .display').dataTable( {
					"scrollY":""+slidingDiv1TableH+"px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"bAutoWidth": false,
      				"columns": [
	                  { width: "3%" },
	                  { width: "17%"},
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" }
               		]
			 	});
  	         },success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentreview').html(output);
 			      }else{
 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
			  
	}

	function getCategoryChartData(CurTxt,objId,YTP,INP,FAIL,COMP,TOT){

		$('body').append('<div id="commonOverlay" style="z-index:1 !important;"></div>');
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';	
		var w=$('#center').parent().width();
			var aw=(w-386)/2;
			$('.white_overlaycontent').css('left',aw);
			$('.white_overlaycontent').css('right',aw);
			$('.white_overlaycontent').css('top','');
			$('.white_overlaycontent').removeClass("top");
	  	    $('#lightcontent .slidingDiv').css("height","300px");
	  	    
		var catalogDesc=$('.CategoryReports'+objId).html();
		$('#lightcontent > .wowwindow-controlbar > .wowwindow-title').html(CurTxt+" - "+catalogDesc);
			var pref="";
				FusionCharts.setCurrentRenderer('javascript');
		 		if  ( FusionCharts( "myChartIdConsoleChart" ) )  FusionCharts( "myChartIdConsoleChart" ).dispose();
		 		var myChartIdConsoleChart = new FusionCharts( "FusionCharts/Pie3D.swf",  "myChartIdConsoleChart", "100%", "100%", "0", "0" );
		 		var pref="";
		 		pref="<chart theme='fint' numberprefix='' showLegend='1' legendPosition='BOTTOM' showLabels='0'>"+
	    				"<set label='Yet To Proces' value='"+YTP+"'/> "+
	    				"<set label='In Progress' value='"+INP+"' />"+
	   					"<set label='Failed' value='"+FAIL+"' />"+
	  					"<set label='Completed' value='"+COMP+"' />"+
	 					"<set label='Total' value='"+TOT+"' />"+
					"</chart>";
		 		myChartIdConsoleChart.setXMLData(pref);
		 		myChartIdConsoleChart.render(slidingDiv);
	}
	</script>
	<div class="wowwindow-controlbar">
		<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightclosereview();" ></div>
		<span class="wowwindow-title"><message:message code="dataAcquisitionsBusinessCategoryWise" /></span>
		</div>
		<form  action="post" name="frmDataAcquConsoleCategoryType" id="frmDataAcquConsoleCategoryType">
			<input type="hidden" name="reportId" id="reportId" value="ACQ_CON_V1"/>
			<input type="hidden" name="categoryType" id="categoryType" value=""/>
			<input type="hidden" name="leBook" id="leBook" value=""/>
			<input type="hidden" name="htxtoffset" id="htxtoffset" value="<%=acqList.size()%>>"/>
			<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
			<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
			<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
			<div class="slidingDiv1" style="display: block;padding-bottom:0px !important;width:auto !important;">
				<label id="labelDataPop1" class="labelData"><message:message code="businessDate"/>&nbsp;&nbsp;:&nbsp;&nbsp;<span></span></label>
				<label id="labelDataPop2" class="labelData"><message:message code="frequency"/>&nbsp;&nbsp;:&nbsp;&nbsp;<span></span></label>
				<label id="labelDataPop3" class="labelData"><message:message code="businessCategoryInternalSystem"/>&nbsp;&nbsp;:&nbsp;&nbsp;<span></span></label>
		
				<table class="display" id="gridtableID">
					<thead>
						<tr>
							<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="SNO"/></th>
			      			<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="stakeHolder"/></th>
			      			<th class="ui-state-default" nowrap colspan="5"><message:message code="aDF"/></th>
      						<th class="ui-state-default" nowrap colspan="5"><message:message code="excelUpload"/></th>
			            </tr>
			            <tr>
							<th class="ui-state-default" nowrap><message:message code="yetToProcess"/></th>
      						<th class="ui-state-default" nowrap><message:message code="inProgress"/></th>
      						<th class="ui-state-default" nowrap><message:message code="failed"/></th>
      						<th class="ui-state-default" nowrap><message:message code="complete"/></th>
			      			<th class="ui-state-default" nowrap><message:message code="total"/></th>
			      			<th class="ui-state-default" nowrap><message:message code="yetToProcess"/></th>
      						<th class="ui-state-default" nowrap><message:message code="inProgress"/></th>
      						<th class="ui-state-default" nowrap><message:message code="failed"/></th>
      						<th class="ui-state-default" nowrap><message:message code="complete"/></th>
			      			<th class="ui-state-default" nowrap><message:message code="total"/></th>
			            </tr>
					</thead>
					<tbody></tbody>
					<script>
					<%int intidx=0;
						if (popCategoryRecCount > 0 ){%>
						document.frmDataAcquConsoleCategoryType.htxtoffset.value = <%=acqList.size()%>
						<%
							for (int i = 0; i < acqList.size(); i++) {
								intidx++;%>
							 	 addControlsCategoryType(<%=intidx%>,false,true);
							 	 $("#txtStakeholder<%=intidx%>").attr("onClick","drillDownStakeHolder('<%=acqList.get(i).getCategoryType()%>','<%=intidx%>','<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>',this)");
								 document.getElementById("txtStakeholder<%=intidx%>").innerHTML = "<%=acqList.get(i).getCategoryDesc()%>";
								 document.getElementById("txtLeBook<%=intidx%>").value="<%=acqList.get(i).getCategoryType()%>";
									
								  <%if(acqList.get(i).getDataColumn1()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn1()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn1())){%>
									$('#txtDataColumn1_<%=intidx%>').css("color","#29ABE1");
									$('#txtDataColumn1_<%=intidx%>').css("font-weight","bold");
									$('#txtDataColumn1_<%=intidx%>').css("cursor","pointer");
									$('#txtDataColumn1_<%=intidx%>').attr("onClick","drillDownCategoryDataWise('<%=acqList.get(i).getCategoryType()%>','<%=intidx%>','<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','ADF','YTP')");
								  <%}%>

								  <%if(acqList.get(i).getDataColumn2()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn2()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn2())){%>
									$('#txtDataColumn2_<%=intidx%>').css("color","#FF7C22");
									$('#txtDataColumn2_<%=intidx%>').css("font-weight","bold");
									$('#txtDataColumn2_<%=intidx%>').css("cursor","pointer");
									$('#txtDataColumn2_<%=intidx%>').attr("onClick","drillDownCategoryDataWise('<%=acqList.get(i).getCategoryType()%>','<%=intidx%>','<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','ADF','UPLIP')");
								  <%}%>

								  <%if(acqList.get(i).getDataColumn3()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn3()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn3())){%>
									$('#txtDataColumn3_<%=intidx%>').css("color","#8C0400");
									$('#txtDataColumn3_<%=intidx%>').css("font-weight","bold");
									$('#txtDataColumn3_<%=intidx%>').css("cursor","pointer");
									$('#txtDataColumn3_<%=intidx%>').attr("onClick","drillDownCategoryDataWise('<%=acqList.get(i).getCategoryType()%>','<%=intidx%>','<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','ADF','UPLERR')");
								  <%}%>
								  
								  <%if(acqList.get(i).getDataColumn4()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn4()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn4())){%>
									$('#txtDataColumn4_<%=intidx%>').css("color","#20BF00");
									$('#txtDataColumn4_<%=intidx%>').css("font-weight","bold");
									$('#txtDataColumn4_<%=intidx%>').css("cursor","pointer");
									$('#txtDataColumn4_<%=intidx%>').attr("onClick","drillDownCategoryDataWise('<%=acqList.get(i).getCategoryType()%>','<%=intidx%>','<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','ADF','COMP')");
								  <%}%>

								  <%if(acqList.get(i).getDataColumn5()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn5()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn5())){%>
									$('#txtDataColumn5_<%=intidx%>').css("color","deeppink");
									$('#txtDataColumn5_<%=intidx%>').css("font-weight","bold");
									$('#txtimgDataColumn5_<%=intidx%>').attr("onClick","getCategoryChartData('ADF','<%=intidx%>','<%=acqList.get(i).getDataColumn1()%>','<%=acqList.get(i).getDataColumn2()%>','<%=acqList.get(i).getDataColumn3()%>','<%=acqList.get(i).getDataColumn4()%>','<%=acqList.get(i).getDataColumn5()%>');");
								  <%}else{%>
									$('#txtimgDataColumn5_<%=intidx%>').css("display","none");
								  <%}%>

								  <%if(acqList.get(i).getDataColumn6()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn6()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn6())){%>
									$('#txtDataColumn6_<%=intidx%>').css("color","#29ABE1");
									$('#txtDataColumn6_<%=intidx%>').css("font-weight","bold");
									$('#txtDataColumn6_<%=intidx%>').css("cursor","pointer");
									$('#txtDataColumn6_<%=intidx%>').attr("onClick","drillDownCategoryDataWise('<%=acqList.get(i).getCategoryType()%>','<%=intidx%>','<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','XLS','YTP')");
								  <%}%>

								  <%if(acqList.get(i).getDataColumn7()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn7()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn7())){%>
									$('#txtDataColumn7_<%=intidx%>').css("color","#FF7C22");
									$('#txtDataColumn7_<%=intidx%>').css("font-weight","bold");
									$('#txtDataColumn7_<%=intidx%>').css("cursor","pointer");
									$('#txtDataColumn7_<%=intidx%>').attr("onClick","drillDownCategoryDataWise('<%=acqList.get(i).getCategoryType()%>','<%=intidx%>','<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','XLS','UPLIP')");
								  <%}%>

								  <%if(acqList.get(i).getDataColumn8()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn8()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn8())){%>
									$('#txtDataColumn8_<%=intidx%>').css("color","#8C0400");
									$('#txtDataColumn8_<%=intidx%>').css("font-weight","bold");
									$('#txtDataColumn8_<%=intidx%>').css("cursor","pointer");
									$('#txtDataColumn8_<%=intidx%>').attr("onClick","drillDownCategoryDataWise('<%=acqList.get(i).getCategoryType()%>','<%=intidx%>','<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','XLS','UPLERR')");
								  <%}%>
								  
								  <%if(acqList.get(i).getDataColumn9()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn9()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn9())){%>
									$('#txtDataColumn9_<%=intidx%>').css("color","#20BF00");
									$('#txtDataColumn9_<%=intidx%>').css("font-weight","bold");
									$('#txtDataColumn9_<%=intidx%>').css("cursor","pointer");
									$('#txtDataColumn9_<%=intidx%>').attr("onClick","drillDownCategoryDataWise('<%=acqList.get(i).getCategoryType()%>','<%=intidx%>','<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','XLS','COMP')");
								  <%}%>

								  <%if(acqList.get(i).getDataColumn10()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn10()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn10())){%>
									$('#txtDataColumn10_<%=intidx%>').css("color","deeppink");
									$('#txtDataColumn10_<%=intidx%>').css("font-weight","bold");
									$('#txtimgDataColumn10_<%=intidx%>').attr("onClick","getCategoryChartData('Excel Upload','<%=intidx%>','<%=acqList.get(i).getDataColumn6()%>','<%=acqList.get(i).getDataColumn7()%>','<%=acqList.get(i).getDataColumn8()%>','<%=acqList.get(i).getDataColumn9()%>','<%=acqList.get(i).getDataColumn10()%>');");
								   <%}else{%>
									$('#txtimgDataColumn10_<%=intidx%>').css("display","none");
								  <%}%>
									
						 		 document.getElementById("txtDataColumn1_<%=intidx%>").innerHTML = "<%=acqList.get(i).getDataColumn1()%>";
						 		 document.getElementById("txtDataColumn2_<%=intidx%>").innerHTML = "<%=acqList.get(i).getDataColumn2()%>";
						 		 document.getElementById("txtDataColumn3_<%=intidx%>").innerHTML = "<%=acqList.get(i).getDataColumn3()%>";
						 		 document.getElementById("txtDataColumn4_<%=intidx%>").innerHTML = "<%=acqList.get(i).getDataColumn4()%>";
						 		 document.getElementById("txtDataColumn5_<%=intidx%>").innerHTML = "<%=acqList.get(i).getDataColumn5()%>";
						 		 document.getElementById("txtDataColumn6_<%=intidx%>").innerHTML = "<%=acqList.get(i).getDataColumn6()%>";
						 		 document.getElementById("txtDataColumn7_<%=intidx%>").innerHTML = "<%=acqList.get(i).getDataColumn7()%>";
						 		 document.getElementById("txtDataColumn8_<%=intidx%>").innerHTML = "<%=acqList.get(i).getDataColumn8()%>";
						 		 document.getElementById("txtDataColumn9_<%=intidx%>").innerHTML = "<%=acqList.get(i).getDataColumn9()%>";
						 		 document.getElementById("txtDataColumn10_<%=intidx%>").innerHTML = "<%=acqList.get(i).getDataColumn10()%>";
							<%}%>
								
						<%intidx++;
						 if(popCategoryRecCount < 20){
						 	for (; intidx < intDisplaySize; intidx++) {
						 %>
							 $('.slidingDiv1 > #gridtableID > tbody').append('<tr id="<%=intidx%>" <%if (intidx % 2 == 0) {%> class="row1" <%} else {%> class="row2" <%}%> ><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>'); 
						<%}}
					}else {%>
						createControlsCategoryType(20, addProfile);
					<%}%>
					</script>
				</table>
				
				<%if (popCategoryRecCount >= 1  && "S".equalsIgnoreCase(strCategoryTypeSeverity)){%>
				 	<hr id="hrcol">
				 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
				   	<tr>
				    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
				     	<message:message code="displayingRecords" /> <%=categoryTypedisplayMessage%>
				    	</td>
				    	<%if(index > 1){%>
				    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
				    		<img id = "imgprevious" onclick="navPageCategoryType(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
				    		</td>
				    	<%}else{%>
				    		<td width="100" class="rgt" style="visibility:visible;" >
				    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
				    		</td>
				    	<%}if ((index * pageSize) < totalRows){%>
				    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
				    		<img id = "imgprevious" onclick="navPageCategoryType(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
				    		</td>
				    	<%}else{%>
				    		<td width="100" class="left" style="visibility:visible;" >
				    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
				    		</td>
				    	<%}if (popCategoryRecCount > intDisplaySize)
						popCategoryRecCount = intDisplaySize ;%>
				   </tr>
				 </table>
				<%}%>
			</div>		
		</form>
	
	<script>
	var tablePop2=null;
	function drillDownStakeHolder(leBook,loopCnt, date,frequency,obj){
		if(ajx_req1){
 	  		ajx_req1.abort();
    	}
    	var queryString='';
    	var categoryType='';
    	if(document.getElementById('categoryType')){
    	   categoryType=document.getElementById('categoryType').value;
    	}
    	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		queryString=queryString+'categoryType='+categoryType;
		queryString=queryString+'&leBook='+leBook;
		queryString=queryString+'&frequency='+frequency;
		queryString=queryString+'&businessDate1='+date;
		queryString=queryString+'&logicFlag=A';
		queryString=queryString+'&reportId=ACQCON001';
		queryString=queryString+'&csrfPreventionSalt='+saltToken;

 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'drillDownStakeHolder.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
	 	  		document.getElementById('lightcontentreviewDataAcq').style.display='none';
				document.getElementById('fadecontentreviewDataAcq').style.display='none';	
     		    showProgressBar();
   	 	 	 },complete: function (){
	          	hideProgressBar();
	          	if(stringHasValue(getErrorMsg)){
	          		getErrorMsg=null;
	          		return false;
	          	}
	        	document.getElementById('lightcontentreviewDataAcq').style.display='block';
				document.getElementById('fadecontentreviewDataAcq').style.display='block';		
				$('#frmDataAcquConsoleStakeHolder > #categoryType').val(categoryType);	
				$('#frmDataAcquConsoleStakeHolder > #leBook').val(leBook);	
				$('#frmDataAcquConsoleStakeHolder > #txtStakeHolderFrequency').val(frequency);	
				$('#frmDataAcquConsoleStakeHolder > #txtStakeHolderBusinessDate').val(date);	

				$('#labelDataPop1 > span').html($('#labelDataPop1 > span').html());
				$('#labelDataPop2 > span').html($('#labelDataPop2 > span').html());
				$('#labelDataPop3 > span').html($('#labelDataPop3 > span').html());
				$('#labelDataPop4 > span').html($(obj).html());
		
				/*Setting Datatable Height*/	
				var lightcontentreviewH=$('#lightcontentreviewDataAcq').height();
				var barHeight=$('#lightcontentreviewDataAcq > .wowwindow-controlbar').height();
				$('.slidingDivDataAcq').css('height',lightcontentreviewH-barHeight-10);
				var slidingDiv1H=$('.slidingDivDataAcq').height();
				var slidingDiv1TableH=(slidingDiv1H*80)/100-20;
	
				document.getElementById('leBook').value=leBook;			
				 tablePop2=$('.slidingDivDataAcq > .display').dataTable( {
					"scrollY":""+slidingDiv1TableH+"px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"destroy": false
			 	  }); 
				  $('#lightcontentreview').append('<div id="commonOverlay"></div>');
  	         },success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentreviewDataAcq').html(output);
 			      }else{
 			 		 $('#lightcontentreviewDataAcq').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 		},failure: function(output) {
 	 		}
 		  });
	}

	function drillDownCategoryDataWise(leBook, loopCnt, date,frequency,freqProcess,acqProcess,acqStatus){
		
		var queryString='';
		var categoryType='';
    	if(document.getElementById('categoryType')){
    	   categoryType=document.getElementById('categoryType').value;
    	}
    	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		queryString=queryString+'categoryType='+categoryType;
		queryString=queryString+'&leBook='+leBook;
		queryString=queryString+'&frequency='+frequency;
		queryString=queryString+'&businessDate1='+date;
		queryString=queryString+'&logicFlag=C';
		queryString=queryString+'&acqProcessType='+acqProcess;
		queryString=queryString+'&acquisitionStatus='+acqStatus;
		queryString=queryString+'&reportId=ACQCON001';
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		if(ajx_req1){
 	  		ajx_req1.abort();
    	}
	
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'drillDownAcquistionData.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
	 	  		document.getElementById('lightcontentreviewDataAcq').style.display='none';
				document.getElementById('fadecontentreviewDataAcq').style.display='none';	
				showProgressBar();
   	 	 	 },complete: function (){
	          	hideProgressBar();
	          	if(stringHasValue(getErrorMsg)){
	          		getErrorMsg=null;
	          		return false;
	          	}
	        	document.getElementById('lightcontentreviewDataAcq').style.display='block';
				document.getElementById('fadecontentreviewDataAcq').style.display='block';	
				
				$('#frmDataAcquConsoleStakeHolder > #categoryType').val(categoryType);	
				$('#frmDataAcquConsoleStakeHolder > #txtStakeHolderFrequency').val(frequency);	
				$('#frmDataAcquConsoleStakeHolder > #txtStakeHolderBusinessDate').val(date);	
				$('#frmDataAcquConsoleStakeHolder > #txtStakeHolderProcessType').val(acqProcess);	
				$('#frmDataAcquConsoleStakeHolder > #txtStakeHolderProcessStatus').val(acqStatus);
				document.getElementById('categoryType').value=categoryType;
				var leBookDesc=document.getElementById('leBookDesc').value;
				
				 $('#labelDataPop1 > span').html(date);
				 $('#labelDataPop2 > span').html(freqProcess);
				 $('.slidingDivDataAcq > #labelDataPop3').html('<message:message code="leBook"/>&nbsp;&nbsp;:&nbsp;&nbsp;<span></span>');
				 $('#labelDataPop3 > span').html(leBookDesc);
				 $('#labelDataPop4 > span').html(acqProcess);
		
				 var cType=$('#buc'+loopCnt).text();
				 $('#lightcontentreviewDataAcq > .wowwindow-controlbar > .wowwindow-title').append(" - "+leBookDesc+" - "+freqProcess+" - "+acqProcess+" <message:message code='details' />");
				
				/*Setting Datatable Height*/				
				var lightcontentreviewH=$('#lightcontentreviewDataAcq').height();
				var barHeight=$('#lightcontentreviewDataAcq > .wowwindow-controlbar').height();
				$('.slidingDivDataAcq').css('height',lightcontentreviewH-25-10);
				var slidingDiv1H=$('.slidingDivDataAcq').height();
				var slidingDiv1TableH=(slidingDiv1H*80)/100-20;
				
				tablePopData=$('.slidingDivDataAcq > .display').dataTable( {
               		"scrollY":""+slidingDiv1TableH+"px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"destroy": false
			 	});
			 	$('body').append('<div id="commonOverlay"></div>');
  	         },success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentreviewDataAcq').html(output);
 			      }else{
 			 		 $('#lightcontentreviewDataAcq').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
	}
</script>
</div>
<%}%>