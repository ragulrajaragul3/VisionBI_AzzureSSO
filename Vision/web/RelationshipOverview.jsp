<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.vb.RelationshipPortfolioVb"%>
<%@page import="com.vision.vb.AccountOfficersVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
	ArrayList<AlphaSubTabVb> branchManagers = null;
	ArrayList<AccountOfficersVb> accountOfficerAC = null;
	RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
	ArrayList<ReportStgVb> arrayListReportStg = null;
	ArrayList<String> dataForGrid1 = new ArrayList();
	ArrayList<String> dataForGrid2 = new ArrayList();
	ReportStgVb reportStgVb = new ReportStgVb();
	ExceptionCode exceptionCode = null;
	String currentYear = "";
	String currentQuarter = "";
	String msColumn3DLineDYData = "";
	String msColumn3dData = "";
	boolean loadFirstTime = false;
	HttpSession httpses = request.getSession();
	String screenLoad = "Y";
	if(request.getAttribute("ScreeFirstTime")!=null){
		screenLoad = (String)request.getAttribute("ScreeFirstTime");
		if("Y".equalsIgnoreCase(screenLoad)){
			loadFirstTime = false;
		}else{
			loadFirstTime = true;
		}
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
			if (list != null && list.size()>0){
				accountOfficerAC = (ArrayList) list.get(0);
				if(accountOfficerAC.get(0).getAccountOfficer()!=""){
					AccountOfficersVb accountOfficersVb = new AccountOfficersVb();
					accountOfficersVb.setAccountOfficer("");
					accountOfficersVb.setAoName("");
					accountOfficersVb.setAoAttribute2("");
					accountOfficerAC.add(0, accountOfficersVb);
				}				
				currentYear = (String) list.get(1);
				currentQuarter = (String) list.get(2);
				branchManagers = (ArrayList) list.get(3);
				if(!loadFirstTime){
				arrayListReportStg = (ArrayList) list.get(4);
				if(arrayListReportStg !=null && arrayListReportStg.size()>0){
					reportStgVb = getEntryByYearQuter(arrayListReportStg, currentYear, Integer.parseInt(currentQuarter));
					ArrayList<ReportStgVb> dataGrid1Data = (ArrayList) list.get(7);
					updateGrid1Data(dataGrid1Data, currentYear, Integer.parseInt(currentQuarter), dataForGrid1);
					ArrayList<ReportStgVb> dataGrid2Data = (ArrayList) list.get(9);
					updateGrid2Data(dataGrid2Data, currentYear, Integer.parseInt(currentQuarter), dataForGrid2);
					msColumn3dData = (String)list.get(10);
					msColumn3DLineDYData = (String)list.get(11);
				}
			}
		}
	}
	if(request.getAttribute("ChangeDivisionHeadAo")!=null){
	 	List list = (ArrayList)request.getAttribute("ChangeDivisionHeadAo");
	 	relationshipPortfolioVb = (RelationshipPortfolioVb)list.get(0);
	 	List list1 = (ArrayList)list.get(1);
	 	arrayListReportStg = (ArrayList) list1.get(0);
		if(arrayListReportStg !=null && arrayListReportStg.size()>0){
			reportStgVb = getEntryByYearQuter(arrayListReportStg, currentYear, Integer.parseInt(currentQuarter));
			
			msColumn3dData = (String)list1.get(6);
			
			ArrayList<ReportStgVb> dataGrid1Data = (ArrayList) list1.get(3);
			
			updateGrid1Data(dataGrid1Data, currentYear, Integer.parseInt(currentQuarter), dataForGrid1);

			msColumn3DLineDYData = (String)list1.get(7);
			
			ArrayList<ReportStgVb> dataGrid2Data = (ArrayList) list1.get(5);
			
			updateGrid2Data(dataGrid2Data, currentYear, Integer.parseInt(currentQuarter), dataForGrid2);
			
		}
	}
	if(request.getAttribute("ChangeYearAndQuarter")!=null){
	 	List list = (ArrayList)request.getAttribute("ChangeYearAndQuarter");
	 	relationshipPortfolioVb = (RelationshipPortfolioVb)list.get(0);
	 	List list1 = (ArrayList)list.get(1);
	 	arrayListReportStg = (ArrayList) list1.get(0);
		if(arrayListReportStg !=null && arrayListReportStg.size()>0){
			reportStgVb = getEntryByYearQuter(arrayListReportStg, relationshipPortfolioVb.getSelectYear(), Integer.parseInt(relationshipPortfolioVb.getSelectMonth()));
			
			ArrayList<ReportStgVb> dataGrid1Data = (ArrayList) list1.get(1);
			updateGrid1Data(dataGrid1Data, relationshipPortfolioVb.getSelectYear(), Integer.parseInt(relationshipPortfolioVb.getSelectMonth()), dataForGrid1);
			
			ArrayList<ReportStgVb> dataGrid2Data = (ArrayList) list1.get(2);
			updateGrid2Data(dataGrid2Data, relationshipPortfolioVb.getSelectYear(), Integer.parseInt(relationshipPortfolioVb.getSelectMonth()), dataForGrid2);
			
			msColumn3dData = (String)list1.get(3);

			msColumn3DLineDYData = (String)list1.get(4);
			
			
		}
	}
	ArrayList<AccountOfficersVb> accountOfficerACTemp = new ArrayList();
	String alphaSubTab = relationshipPortfolioVb.getDivisionalHead();
	AlphaSubTabVb alphaSubTabVb1  = branchManagers.get(0);
	if("-1".equalsIgnoreCase(alphaSubTab))
		alphaSubTab = alphaSubTabVb1.getAlphaSubTab();
	for(AccountOfficersVb accountOffVb: accountOfficerAC){
		if("".equalsIgnoreCase(accountOffVb.getAoAttribute2()) || accountOffVb.getAoAttribute2().indexOf(alphaSubTab)>-1){
			accountOfficerACTemp.add(accountOffVb);
		}
	}
	accountOfficerAC = accountOfficerACTemp;
	%>
<%!	public ReportStgVb getEntryByYearQuter(ArrayList<ReportStgVb> result, String tbbYear, int tbbQSelIndex){
	for(ReportStgVb reportsStgVbTmp : result){
		//var localIndex:int = tbbYear.selectedIndex == -1? 1:tbbYear.selectedIndex;
		//var tbQIndex:int =  tbbQ.selectedIndex == -1? tbbQSelIndex: tbbQ.selectedIndex;
		if(tbbYear.equalsIgnoreCase(reportsStgVbTmp.getCaptionColumn1())
				&& Integer.parseInt(reportsStgVbTmp.getCaptionColumn2()) == (tbbQSelIndex)){
			return reportsStgVbTmp;
		}
	}
	return new ReportStgVb();
} %>
<%!	public void updateGrid1Data(ArrayList<ReportStgVb> result,String tbbYear, int tbbQSelIndex,ArrayList dataForGrid1){
	int loopCount = 0;
	for(ReportStgVb reportsStgVbTmp : result){
		if(tbbYear.equalsIgnoreCase(reportsStgVbTmp.getCaptionColumn1())
				&& Integer.parseInt(reportsStgVbTmp.getCaptionColumn2()) == (tbbQSelIndex)){
			dataForGrid1.add(loopCount, reportsStgVbTmp.getCaptionColumn3());
			dataForGrid1.add((loopCount+1), reportsStgVbTmp.getDataColumn1());
			dataForGrid1.add((loopCount+2), reportsStgVbTmp.getDataColumn2());
			dataForGrid1.add((loopCount+3), reportsStgVbTmp.getDataColumn3());
			if(loopCount >= 20)return;
			loopCount = loopCount+4;
		}
	}
} %>
<%!	public void updateGrid2Data(ArrayList<ReportStgVb> result,String tbbYear, int tbbQSelIndex,ArrayList dataForGrid2){
	int loopCount = 0;
	for(ReportStgVb reportsStgVbTmp : result){
		if(tbbYear.equalsIgnoreCase(reportsStgVbTmp.getCaptionColumn1())
				&& Integer.parseInt(reportsStgVbTmp.getCaptionColumn2()) == (tbbQSelIndex)){
			dataForGrid2.add(loopCount, reportsStgVbTmp.getCaptionColumn4());
			loopCount++;
			for(int cnt=1;cnt <5;cnt++){
				if(cnt==1){
					dataForGrid2.add(loopCount, (reportsStgVbTmp.getDataColumn1() == null? "":reportsStgVbTmp.getDataColumn1()));
				}else if(cnt==2){
					dataForGrid2.add(loopCount, (reportsStgVbTmp.getDataColumn2() == null? "":reportsStgVbTmp.getDataColumn2()));
				}else if(cnt==3){
					dataForGrid2.add(loopCount, (reportsStgVbTmp.getDataColumn3() == null? "":reportsStgVbTmp.getDataColumn3()));
				}else if(cnt==4){
					dataForGrid2.add(loopCount, (reportsStgVbTmp.getDataColumn4() == null? "":reportsStgVbTmp.getDataColumn4()));
				}
				loopCount++;
			}
		}
	}
} %>
<script type="text/javascript" src="FusionCharts/FusionCharts.js"></script>
<script>
isNoOpsProfile = true;
function fnSelectCurrentYear(clickedYear){
	$('#tdYear'+clickedYear).css('background-color','#339933');
	$('#tdYear'+(parseInt(clickedYear)-1)).css('background-color','#0099FF');
	document.getElementById("selectYear").value = clickedYear;	
	document.getElementById("AccountOfficer").value = "Y";
	fnSubmitForm("changeYearQuarterRSOverview.html","frmRelationshipOverview");
}
function fnSelectPreviousYear(clickedYear){
	$('#tdYear'+clickedYear).css('background-color','#339933');
	$('#tdYear'+(parseInt(clickedYear)+1)).css('background-color','#0099FF');
	document.getElementById("selectYear").value = clickedYear;
	document.getElementById("AccountOfficer").value = "Y";
	fnSubmitForm("changeYearQuarterRSOverview.html","frmRelationshipOverview");
}
function changeDivisionalHead(){
	fnSubmitForm("changeDivisionalHeadAORSOverview.html","frmRelationshipOverview");	
}
function fnSelectMonth(clickMonth){
	for(var month=1; month<=5; month++){
		if(month<10) month = "0"+month;
		if(month == clickMonth){
			$('#td'+month).css('background-color','#339933');
		}else{
			$('#td'+month).css('background-color','#0099FF');
		}
	}
	document.getElementById("selectMonth").value = clickMonth;
	document.getElementById("AccountOfficer").value = "Y";
	fnSubmitForm("changeYearQuarterRSOverview.html","frmRelationshipOverview");
}
var ajx_req1;
function fnShowPoupup(type){
	var queryString='';
	var accountOfficer = document.getElementById("lstAccountOfficer").value;
	var divisionalHead = document.getElementById("lstDivisionalHead").value;
	var caption = (!stringHasValue(accountOfficer))? divisionalHead: accountOfficer;
	queryString=queryString+'captionColumn1='+caption;
	queryString=queryString+'&formatType='+type;
	document.getElementById('lightcontentSelection').style.display='block';
	document.getElementById('fadecontentSelection').style.display='block';
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'openRelationShipOverviewChild.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 async:false,
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});	
}
function fnClickOnCharts(chartValue){
	var tmpParams = new Array();
	tmpParams = chartValue.split("-");
	if(tmpParams.length != 2){
		return;
	}
	showProgressBar();
	var queryString = '';
	queryString=queryString+'captionColumn1='+document.getElementById("selectYear").value;
	queryString=queryString+'&captionColumn2='+document.getElementById("selectMonth").value;
	queryString=queryString+'&captionColumn3='+document.getElementById("lstDivisionalHead").value;
	queryString=queryString+'&captionColumn4='+document.getElementById("lstAccountOfficer").value;
	queryString=queryString+'&captionColumn5='+(tmpParams[1] == 1? 100: tmpParams[1] ==2? 75: tmpParams[1]== 3? 50:25);
	queryString=queryString+'&formatType=4';
	document.getElementById('lightcontentSelection').style.display='block';
	document.getElementById('fadecontentSelection').style.display='block';
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'openRelationShipOverviewChild.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 async:false,
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});	
}
</script>
<style>
.gridHeaderTD{
	text-align: center; border-right: 2px double white;
}
.grid2HeaderTD{
	text-align: right; border-left: 2px double #8DAACB;
}
.grid2HeaderTD1{
	text-align: right; border-left: 2px double #BBE1F9; background-color: #BBE1F9;
}
.grid2HeaderTD2{
	text-align: center; border-left: 2px double #8DAACB;
}
.grid1HeaderLabels{
	font-size: 16px; color: #575757; font-weight: bold;
}
.grid1HeaderLabels{
	font-size: 16px; color: #575757; font-weight: bold;
}
.grid1Lable{
	font-size: 14px; color: #6E6E6E; font-weight: bold;
}
.grid2Lable{
	font-size: 12px; color: #030303; font-weight: normal;
}
.grid2Lable3{
	font-size: 14px; color: #6E6E6E; font-weight: bold; border-right: 2px double #FFFFFF;
}
.grid2Lable4{
	font-size: 14px; color: #363636; font-weight: bold;
}
.buttons{
	padding-left: 15px; padding-right: 15px; padding-top: 7px; padding-bottom: 7px; text-align:center; background: #0099FF; width: 150px; border-radius: 5px; cursor: pointer; height: 30px;
}
.quartersLables{
	text-align: center; border-radius: 5px; width: 30px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;
}
.yearsLables{
	text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;
}
</style>
<form  name="frmRelationshipOverview" id="frmRelationshipOverview">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="selectYear" name="selectYear" value="<%=ValidationUtil.isValid(relationshipPortfolioVb.getSelectYear())?relationshipPortfolioVb.getSelectYear():currentYear%>"/>
<input type="hidden" id="selectMonth" name="selectMonth" value="<%=ValidationUtil.isValid(relationshipPortfolioVb.getSelectMonth())?relationshipPortfolioVb.getSelectMonth():currentQuarter%>"/>
<input type="hidden" id="AccountOfficer" name="AccountOfficer" value="N"/>
<input type="hidden" id="ScreeLoadFirstTime" name="ScreeLoadFirstTime" value="<%=screenLoad%>"/>


<table border="0" id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap  width="10%"><img src="resources/themes/images/vision.png"></td>
		<td nowrap  width="10%" style="padding-left: 10px; padding-right: 10px;"><label style="font-size: 24px; font-weight: bold; color: #8DAACB; "><message:message code="relationshipOverview"/></label></td>
		<td nowrap  width="5%" style="padding-left: 80px; padding-right: 10px;"><message:message code="divisionalHead"/></td>
		<td  width="35%">
	       <select class='chosen-select' name="divisionalHead" id="lstDivisionalHead" onchange="changeDivisionalHead()" style="width:200px;">
			<%if(branchManagers !=null && branchManagers.size()>0){ for (AlphaSubTabVb alphaSubTabVb: branchManagers){
				if (alphaSubTabVb.getAlphaSubTab().equalsIgnoreCase(relationshipPortfolioVb.getDivisionalHead())){%>
				<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
			<%}else{%>
				<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
			<%}}}%>
			</select>
		</td>
		<td id="tdID" nowrap  width="5%" style="padding-left: 10px; padding-right: 10px;"><message:message code="relationshipManager"/></td>
		<td id="tdID"  width="35%">
			<select class='chosen-select' name="relationShipManager" id="lstAccountOfficer" onchange="changeDivisionalHead()"  style="width:200px;">
			<% if(accountOfficerAC!=null && accountOfficerAC.size()>0){ for (AccountOfficersVb accountOfficersVb : accountOfficerAC){
			if (accountOfficersVb.getAccountOfficer().equalsIgnoreCase(relationshipPortfolioVb.getRelationShipManager())){%>
				<option Selected value = "<%=accountOfficersVb.getAccountOfficer()%>" >  <%=accountOfficersVb.getAoName().trim()%></option>
			<%}else{%>
				<option value = "<%=accountOfficersVb.getAccountOfficer()%>" >  <%=accountOfficersVb.getAoName().trim()%></option>
			<%}}}%>
			</select>
		</td>
	</tr>
</table>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td width="100%">
			<div style="background: #dddddd; width: 100%; border-radius: 5px;">
			<table width="100%" border="0">
				<tr height="60px;">
					<td width="15%" style="border-right: 2px double #FFFFFF;">
						<div style="font: arial; font-size: 14px; color: #808080; text-align: center; font-weight: bold; padding-bottom: 5px;"><label><message:message code="actual"/></label></div>
						<div style="font: arial; font-size: 20px; text-align: center; font-weight: bold;"><label><%=reportStgVb.getDataColumn1() %></label></div>
					</td>
					<td width="15%" style="border-right: 2px double #FFFFFF;">
						<div style="font: arial; font-size: 14px; color: #808080; text-align: center; font-weight: bold; padding-bottom: 5px;"><label><message:message code="budget"/></label></div>
						<div style="font: arial; font-size: 20px; text-align: center; font-weight: bold;"><label><%=reportStgVb.getDataColumn2() %></label></div>
					</td>
					<td width="15%" style="border-right: 2px double #FFFFFF;">
						<div style="font: arial; font-size: 14px; color: #808080; text-align: center; font-weight: bold; padding-bottom: 5px;"><label><message:message code="groups"/></label></div>
						<div style="font: arial; font-size: 20px; text-align: center; font-weight: bold;"><label><%=reportStgVb.getDataColumn3() %></label></div>
					</td>
					<td width="15%" style="border-right: 2px double #FFFFFF;">
						<div style="font: arial; font-size: 14px; color: #808080; text-align: center; font-weight: bold; padding-bottom: 5px;"><label><message:message code="accounts"/></label></div>
						<div style="font: arial; font-size: 20px; text-align: center; font-weight: bold;"><label><%=reportStgVb.getDataColumn4() %></label></div>
					</td>
					<td width="40%">
						<div style="font: arial; font-size: 14px; color: #808080; text-align: center; font-weight: bold; padding-left: 10px; padding-right: 10px;"><label><message:message code="time"/></label></div>
						<table width="100%">
							<tr>
								<td id="tdYear<%=Integer.parseInt(currentYear)-1%>" onclick="fnSelectPreviousYear('<%=Integer.parseInt(currentYear)-1 %>')" height="100%" class="yearsLables"><label style="cursor: pointer;"><%=Integer.parseInt(currentYear)-1 %></label></td>
								<td id="tdYear<%=currentYear%>" height="100%" onclick="fnSelectCurrentYear('<%=currentYear%>')" class="yearsLables"><label style="cursor: pointer;"><%=currentYear %></label></td>
								<td width="20px"/>
								<td id="td1" onclick="fnSelectMonth('1')" height="100%" class="quartersLables">
									<label style="cursor: pointer;">Q1</label>
								</td>
								<td id="td2" onclick="fnSelectMonth('2')" height="100%" class="quartersLables">
									<label style="cursor: pointer;">Q2</label>
								</td>
								<td id="td3" onclick="fnSelectMonth('3')" height="100%" class="quartersLables">
									<label style="cursor: pointer;">Q3</label>
								</td>
								<td id="td4" onclick="fnSelectMonth('4')" height="100%" class="quartersLables">
									<label style="cursor: pointer;">Q4</label>
								</td>
								<td id="td5" onclick="fnSelectMonth('5')" height="100%" class="quartersLables">
									<label style="cursor: pointer;">FY</label>
								</td>								
							</tr>
						</table>						
					</td>
				</tr>
			</table>
			</div>
		</td>
	</tr>
</table>
<table border="0"  id="tableID"  width="100%" style="height: 400px;" cellpadding="0">
	<tr height="30%">
		<td width="50%">
			<div><label style="font-size: 16px; color: #62AC1E; font-weight: bold;"><message:message code="totalRevenue"/></label></div>
			<div id="divMsColumn3d" style="height: 275px; width: 550px;"></div>
		</td>
		<td width="50%" style="vertical-align: top;">
			<!-- <table  width="100%"> -->
			<TABLE width="95%" BORDER=0 RULES=COLS RULES=rows style="padding-left: 10px;">			
				<tr height="30px;">
					<td width="40%" colspan="2" style="text-align: left; border-right: 2px double white;"><label style="font-size: 16px; color: #62AC1E; font-weight: bold;">Income Details</label></td>
					<td width="15%" class="gridHeaderTD"><label class="grid1HeaderLabels"><message:message code="actual"/></label></td>
					<td width="15%" class="gridHeaderTD"><label class="grid1HeaderLabels"><message:message code="budget"/></label></td>
					<td width="15%" class="gridHeaderTD"><label class="grid1HeaderLabels"><message:message code="variance"/></label></td>
				</tr>
				<tr height="30px;" style="border-top: 2px double #8DAACB;">
					<td width="5%" style="text-align: left; border-right: 2px double white; border-top: 2px double white;"></td>
					<td style="text-align: left;"><label style="font-size: 14px; color: #6E6E6E; font-weight: bold; padding-left: 10px;"><%=dataForGrid1.get(0) %></label></td>
					<td class="grid2HeaderTD"><label class="grid1Lable"><%=dataForGrid1.get(1) %>&nbsp;&nbsp;</label></td>
					<td class="grid2HeaderTD"><label class="grid1Lable"><%=dataForGrid1.get(2) %>&nbsp;&nbsp;</label></td>
					<td class="grid2HeaderTD"><label class="grid1Lable"><%=dataForGrid1.get(3) %>&nbsp;&nbsp;</label></td>
				</tr>
				<tr height="30px;">
					<td width="10%" style="text-align: left; border-right: 2px double white;"></td>
					<td style="text-align: left;"><label style="font-size: 14px; color: #6E6E6E; font-weight: bold; padding-left: 10px;"><%=dataForGrid1.get(4) %></label></td>
					<td class="grid2HeaderTD"><label class="grid1Lable"><%=dataForGrid1.get(5) %>&nbsp;&nbsp;</label></td>
					<td class="grid2HeaderTD"><label class="grid1Lable"><%=dataForGrid1.get(6) %>&nbsp;&nbsp;</label></td>
					<td class="grid2HeaderTD"><label class="grid2Lable3"><%=dataForGrid1.get(7) %>&nbsp;&nbsp;</label></td>
				</tr>
				<tr height="30px;">
					<td width="10%" style="text-align: left; border-right: 2px double white;"></td>
					<td style="text-align: left;"><label style="font-size: 14px; color: #6E6E6E; font-weight: bold; padding-left: 10px;"><%=dataForGrid1.get(8) %></label></td>
					<td class="grid2HeaderTD"><label class="grid1Lable"><%=dataForGrid1.get(9) %>&nbsp;&nbsp;</label></td>
					<td class="grid2HeaderTD"><label class="grid1Lable"><%=dataForGrid1.get(10) %>&nbsp;&nbsp;</label></td>
					<td class="grid2HeaderTD"><label class="grid2Lable3"><%=dataForGrid1.get(11) %>&nbsp;&nbsp;</label></td>
				</tr>
				<tr height="30px;">
					<td width="10%" style="text-align: left; border-right: 2px double white;"></td>
					<td style="text-align: left;"><label style="font-size: 14px; color: #6E6E6E; font-weight: bold; padding-left: 10px;"><%=dataForGrid1.get(12) %></label></td>
					<td class="grid2HeaderTD"><label class="grid1Lable"><%=dataForGrid1.get(13) %>&nbsp;&nbsp;</label></td>
					<td class="grid2HeaderTD"><label class="grid1Lable"><%=dataForGrid1.get(14) %>&nbsp;&nbsp;</label></td>
					<td class="grid2HeaderTD"><label class="grid2Lable3"><%=dataForGrid1.get(15) %>&nbsp;&nbsp;</label></td>
				</tr>
				<tr height="30px;">
					<td width="10%" style="text-align: left; border-right: 2px double white;"></td>
					<td style="text-align: left;"><label style="font-size: 14px; color: #363636; font-weight: bold; padding-left: 10px;"><%=dataForGrid1.get(16) %></label></td>
					<td class="grid2HeaderTD"><label class="grid2Lable4"><%=dataForGrid1.get(17) %>&nbsp;&nbsp;</label></td>
					<td class="grid2HeaderTD"><label class="grid2Lable4"><%=dataForGrid1.get(18) %>&nbsp;&nbsp;</label></td>
					<td class="grid2HeaderTD"><label class="grid2Lable4"><%=dataForGrid1.get(19) %>&nbsp;&nbsp;</label></td>
				</tr>
			</table>
		</td>
	</tr>
	<tr height="2px;"><td colspan="2"><hr id="hrcol"></td></tr>
	<tr height="70%">
		<td>
			<div><label style="font-size: 16px; color: #62AC1E; font-weight: bold;"><message:message code="businessOverview"/></label></div>
			<div style="text-align: center; height: 30px;"><label style="font-size: 14px; color: #18B8E9; font-weight: bold;"><message:message code="averageAssets"/></label></div>
				<TABLE width="95%" BORDER=0 RULES=COLS RULES=rows style="padding-left: 10px;">
					<tr height="35px;" style="border-top: 2px double #8DAACB;">
						<td width="45" style="text-align: center;"><label class="grid1Lable"><message:message code="DIP"/>&nbsp;%</label></td>
						<td width="115" class="grid2HeaderTD2"><label class="grid1Lable"><message:message code="DIP"/>&nbsp;<message:message code="amount"/></label></td>
						<td width="115" class="grid2HeaderTD2"><label class="grid1Lable"><message:message code="YTD"/>&nbsp;<message:message code="actual"/></label></td>
						<td width="115" class="grid2HeaderTD2"><label class="grid1Lable"><message:message code="YTD"/>&nbsp;<message:message code="budget"/></label></td>
						<td width="115" class="grid2HeaderTD2"><label class="grid1Lable"><message:message code="FY"/>&nbsp;<message:message code="budget"/></label></td>
					</tr>
					<tr  style="border-top: 2px double #8DAACB;"  height="25px;">
						<td width="45"><label class="grid2Lable">&nbsp;&nbsp;<%=dataForGrid2.get(0) %></label></td>
						<td width="110" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(1) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(2) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(3) %>&nbsp;&nbsp;</label></td>
						<td width="110" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(4) %>&nbsp;&nbsp;</label></td>
					</tr>
					<tr height="25px;">
						<td width="45"><label id="lblGrid226" class="grid2Lable">&nbsp;&nbsp;<%=dataForGrid2.get(5) %></label></td>
						<td width="110" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(6) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(7) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(8) %>&nbsp;&nbsp;</label></td>
						<td width="110" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(9) %>&nbsp;&nbsp;</label></td>
					</tr>
					<tr height="25px;">
						<td width="45"><label class="grid2Lable">&nbsp;&nbsp;<%=dataForGrid2.get(10) %></label></td>
						<td width="110" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(11) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(12) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(13) %>&nbsp;&nbsp;</label></td>
						<td width="110" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(14) %>&nbsp;&nbsp;</label></td>
					</tr>
					<tr height="25px;">
						<td width="45"><label class="grid2Lable">&nbsp;&nbsp;<%=dataForGrid2.get(15) %></label></td>
						<td width="110" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(16) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(17) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(18) %>&nbsp;&nbsp;</label></td>
						<td width="110" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(19) %>&nbsp;&nbsp;</label></td>
					</tr>
					<tr height="40px;" style="border-top: 2px double #8DAACB;">
						<td colspan="5" style="text-align: center;">
							<label style="font-size: 14px; color: #18B8E9; font-weight: bold;"><message:message code="averageRevenues"/></label>
						</td>
					</tr>
					<tr height="25px;" style="border-top: 2px double #8DAACB;">
						<td width="45"><label class="grid2Lable">&nbsp;&nbsp;<%=dataForGrid2.get(20) %></label></td>
						<td width="110" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(21) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(22) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(23) %>&nbsp;&nbsp;</label></td>
						<td width="110" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(24) %>&nbsp;&nbsp;</label></td>
					</tr>
					<tr height="25x;">
						<td width="45"><label class="grid2Lable">&nbsp;&nbsp;<%=dataForGrid2.get(25) %></label></td>
						<td width="110" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(26) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(27) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(28) %>&nbsp;&nbsp;</label></td>
						<td width="110" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(29) %>&nbsp;&nbsp;</label></td>
					</tr>
					<tr height="25px;">
						<td width="45"><label class="grid2Lable">&nbsp;&nbsp;<%=dataForGrid2.get(30) %></label></td>
						<td width="110" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(31) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(32) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(33) %>&nbsp;&nbsp;</label></td>
						<td width="110" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(34) %>&nbsp;&nbsp;</label></td>
					</tr>
					<tr height="25px;">
						<td width="45"><label class="grid2Lable">&nbsp;&nbsp;<%=dataForGrid2.get(35) %></label></td>
						<td width="110" class="grid2HeaderTD"><label class="grid2Lable"><%=dataForGrid2.get(36) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(37) %>&nbsp;&nbsp;</label></td>
						<td width="115" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(38) %>&nbsp;&nbsp;</label></td>
						<td width="110" class="grid2HeaderTD1"><label class="grid2Lable"><%=dataForGrid2.get(39) %>&nbsp;&nbsp;</label></td>
					</tr>
					<tr height="70px;" style="vertical-align: middle;">
						<td colspan="5" height="100%"><div style="text-align: center;">
							<label class="buttons" onclick="fnShowPoupup('2')"><message:message code="personal"/></label>
							<label class="buttons" onclick="fnShowPoupup('1')"><message:message code="callMemos"/></label>
							<label class="buttons" onclick="fnShowPoupup('3')"><message:message code="creditAdmin"/></label></div>
						</td>
						</tr>
				</table>
			</div>
		</td>
		<td>
			<div><label style="font-size: 16px; color: #62AC1E; font-weight: bold;"><message:message code="dealsinPipeline"/></label></div>
			<div id="divStackColumnChart" style="height: 350px;"></div>
		</td>
	</tr>	
</table>
</form>
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="left: 25%">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 150px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
<script>
var selectedYear = "<%=ValidationUtil.isValid(relationshipPortfolioVb.getSelectYear())?relationshipPortfolioVb.getSelectYear():currentYear%>";
var selectedQuarter = "<%=ValidationUtil.isValid(relationshipPortfolioVb.getSelectMonth())?relationshipPortfolioVb.getSelectMonth():currentQuarter%>";
//alert("selectedYear 1 : "+document.getElementById("selectYear").value+" selectedQuarter 1 : "+document.getElementById("selectMonth").value);
//alert("selectedYear : "+selectedYear+" selectedQuarter : "+selectedQuarter);
$('#tdYear'+selectedYear).css('background-color','#339933');
$('#td'+selectedQuarter).css('background-color','#339933');
function disableKeyFields(value1){}
var msColumn3dData = "<%=msColumn3dData%>";
function loadMsColumn3d(){
	 FusionCharts.setCurrentRenderer('javascript');
	 if( FusionCharts( "MSColumn3D" ) )  FusionCharts( "MSColumn3D" ).dispose();
	 var MSColumn3D = new FusionCharts("FusionCharts/MSColumn3D.swf", "MSColumn3D", "550px", "350px", "0","0");
	 MSColumn3D.setXMLData(msColumn3dData);	
	 MSColumn3D.render("divMsColumn3d");
}
loadMsColumn3d();
var msColumn3DLineDYData = "<%=msColumn3DLineDYData%>"
function loadCreatmsColumn3DLineDY(){
	FusionCharts.setCurrentRenderer('javascript');
	if( FusionCharts( "stackColumnChart" ) )  FusionCharts( "stackColumnChart" ).dispose();
	var stackColumnChart = new FusionCharts("FusionCharts/MSColumn3DLineDY.swf", "stackColumnChart", "550px", "350px", "0","0");
	stackColumnChart.setXMLData(msColumn3DLineDYData);	
	stackColumnChart.render("divStackColumnChart");
}
loadCreatmsColumn3DLineDY();
hideProgressBar();
</script>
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