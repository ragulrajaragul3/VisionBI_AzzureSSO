<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.PoolRatesVb"%>
<%@page import="com.vision.vb.GLCodesVb"%>
<%@page import="com.vision.vb.CurrenciesVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.FinAdjDetailsVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.FinAdjHeadersWb"%>
<%@page import="com.vision.vb.FinAdjHeadersVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.FinAdjPostingsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.LeBookVb"%>
<%@page import="com.vision.vb.CommonVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int currentPageTmp = 1;
  	int pageSize = 20;
  	ArrayList arrTemp = new ArrayList();
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	String actionType = "Clear";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	int amount1 = 0;
	int amount2 = 0;
	int result = 0;
	Boolean isBsGlReverseCode = false;
	String poolCodeTmp = "";
	int interestBasisCur = 0;
	String reserveCode = "";
	String debitPoolRateTmp = "";
	String creditPoolRateTmp = "";
	String bsgldebitPoolRateTmp = "";
	String bsglcreditPoolRateTmp = "";
	Boolean isDrCrPoolRate = false;
	Boolean isdbIntBasis = false;
	Boolean  isBsGlDrCrPoolRate = false;
	FinAdjHeadersVb finAdjHeadersVb = null;
	String htxtCompleteSequenceFm="";
	FinAdjPostingsVb finAdjPostingsVb = null;
	FinAdjPostingsVb vObjPendStaticData = new FinAdjPostingsVb();
	FinAdjPostingsVb vObjCurrPendStaticData = new FinAdjPostingsVb();
	String currentYearMonth = "";
	FinAdjPostingsVb vObjAdj = new FinAdjPostingsVb();
	FinAdjPostingsVb vObjOrg = new FinAdjPostingsVb();
	FinAdjPostingsVb vObjPend = new FinAdjPostingsVb();
	ArrayList<FinAdjDetailsVb> finAdjDetailsAC = new ArrayList(); 
	ArrayList<AlphaSubTabVb> revFlagAC = new ArrayList();
	ArrayList<AlphaSubTabVb> calcAC = new ArrayList();
	CurrenciesVb currenciesVb = new CurrenciesVb();
	GLCodesVb glCodesVb = new GLCodesVb();
	PoolRatesVb poolRatesVb = new PoolRatesVb(); 
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList days= null;
	ArrayList finAdjHeadersStatus= null;
	ArrayList finAdjSource= null;
	ArrayList finAdjReason = null;
	ArrayList finAdjDatatype= null;
	ArrayList visionSbuArrayC= null;
	ArrayList accrualStatusArrayC= null;
	ArrayList sourceIdArrayC= null;
	ArrayList recordTypeArrayC= null;
	String offsetRecordType = null;
	LeBookVb leBookVb = new LeBookVb(); 
	String periodControlsReporingDate = null;
	int periodContrNoOfDaysInMonth = 0;
	int periodContrNoOfDaysInYear = 0;
	String defaultCountry = "";
	String defaultLeBook = "";
	String displayMessage = null;
	ArrayList<LeBookVb> leBookTmpVb = new ArrayList();
	ArrayList<FinAdjHeadersVb> statusReportAC = new ArrayList();	
	HttpSession httpses = request.getSession();
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	
	if(httpses.getAttribute("pageLoadValuesPosting") != null){
		arrListMain = (ArrayList)httpses.getAttribute("pageLoadValuesPosting");
		if (arrListMain != null && arrListMain.size()>0){
			offsetRecordType = 	(String) arrListMain.get(0);
			leBookVb = (LeBookVb)arrListMain.get(1);
			finAdjPostingsVb = (FinAdjPostingsVb)arrListMain.get(2);
		}		
	}
	if(httpses.getAttribute("pageLoadValuesPeriodControlData") != null){
		arrListMain = (ArrayList)httpses.getAttribute("pageLoadValuesPeriodControlData");
		if (arrListMain != null && arrListMain.size()>0){
			periodControlsReporingDate = (String) arrListMain.get(0);
			periodContrNoOfDaysInMonth = (Integer) arrListMain.get(1);
			periodContrNoOfDaysInYear = (Integer) arrListMain.get(2);	
		}
		actionType = "Clear";		
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		finAdjPostingsVb = (FinAdjPostingsVb)exceptionCode.getOtherInfo();
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			finAdjSource = (ArrayList) list.get(1);
			finAdjReason = (ArrayList) list.get(2);
			finAdjDatatype = (ArrayList) list.get(3);
			visionSbuArrayC = (ArrayList) list.get(5);
			accrualStatusArrayC = (ArrayList) list.get(6);
			sourceIdArrayC = (ArrayList) list.get(7);
			recordTypeArrayC = (ArrayList) list.get(8);
			currentYearMonth  = (String) list.get(9);
			defaultCountry = (String) list.get(10);
			defaultLeBook = (String) list.get(11);
		}		
	}
	AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("Yes");
	alphaSubTabVb.setAlphaSubTab("Y");
	revFlagAC.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("No");
	alphaSubTabVb.setAlphaSubTab("N");
	revFlagAC.add(alphaSubTabVb);
	AlphaSubTabVb alphaSubTabVb2 = new AlphaSubTabVb();
	alphaSubTabVb2.setDescription("Corresponding Pool");
	alphaSubTabVb2.setAlphaSubTab("C");
	calcAC.add(alphaSubTabVb2);
	alphaSubTabVb2 = new AlphaSubTabVb();
	alphaSubTabVb2.setDescription("Floating Pool");
	alphaSubTabVb2.setAlphaSubTab("F");
	calcAC.add(alphaSubTabVb2);
	alphaSubTabVb2 = new AlphaSubTabVb();
	alphaSubTabVb2.setDescription("No Pool");
	alphaSubTabVb2.setAlphaSubTab("N");
	calcAC.add(alphaSubTabVb2);
	//Fin Adj Posting Search Result Handler
	if(request.getAttribute("ExceptionCodeSearch") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCodeSearch");
		if(exceptionCode != null){
			finAdjPostingsVb = (FinAdjPostingsVb) exceptionCode.getOtherInfo();
			ArrayList finAdjArrayList = (ArrayList)exceptionCode.getResponse();
			htxtCompleteSequenceFm = (String)exceptionCode.getRequest();
			vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(0);
			vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(1);
			vObjAdj = (FinAdjPostingsVb)finAdjArrayList.get(2);
			if(finAdjArrayList.size() > 3){
				vObjPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(3);
				vObjCurrPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(4);
			}
		}
		actionType = "Search";		
	}
	//Fin Adj Posting Retrieve Result Handler
	if(request.getAttribute("ExceptionCodeRetrieve") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCodeRetrieve");
		if(exceptionCode != null){
			finAdjPostingsVb = (FinAdjPostingsVb) exceptionCode.getOtherInfo();
			ArrayList finAdjArrayList = (ArrayList)exceptionCode.getResponse();
			htxtCompleteSequenceFm = (String)exceptionCode.getRequest();
			vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(1);
			vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(2);
			vObjAdj = (FinAdjPostingsVb)finAdjArrayList.get(0);
		}
		actionType = "Retrieve";		
	}
	//Delete REsult Handler
	if(request.getAttribute("ExceptionCodeDelete")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCodeDelete");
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
		finAdjPostingsVb = (FinAdjPostingsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	//Apply All Result handler
	if(request.getAttribute("QueryResultsApplyAll")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("QueryResultsApplyAll");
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
		finAdjHeadersVb = (FinAdjHeadersVb)exceptionCode.getOtherInfo();
		finAdjPostingsVb = (FinAdjPostingsVb)exceptionCode.getResponse();
		vObjAdj = (FinAdjPostingsVb)exceptionCode.getResponse();
		List finAdjArrayList = null;
		if(httpses.getAttribute("finAdjBalance") != null){
			finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalance");
			vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(0);
			vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(1);
			if(finAdjArrayList.size() > 3){
				vObjPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(3);
				vObjCurrPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(4);
			}
		}
		if(httpses.getAttribute("finAdjBalanceRetrieve") != null){
			finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalanceRetrieve");
			vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(1);
			vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(2);
			vObjAdj = (FinAdjPostingsVb)finAdjArrayList.get(0);
		}
		actionType = exceptionCode.getActionType();
		actionType = "applyAll";
	}
	if(request.getAttribute("dbIntBasisResultHandler")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("dbIntBasisResultHandler");
		currenciesVb = (CurrenciesVb)exceptionCode.getOtherInfo();
		interestBasisCur =currenciesVb.getInterestBasis();
		arrTemp = (ArrayList)exceptionCode.getRequest();
		vObjAdj = (FinAdjPostingsVb)arrTemp.get(0);
		finAdjPostingsVb = (FinAdjPostingsVb)arrTemp.get(0);
		htxtCompleteSequenceFm = (String)arrTemp.get(1);
		List finAdjArrayList = null;
		if(!finAdjPostingsVb.getSequenceFa().equalsIgnoreCase("0") || !finAdjPostingsVb.getSequenceFm().equalsIgnoreCase("0")){
			if(httpses.getAttribute("finAdjBalance") != null){
				finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalance");
				vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(0);
				vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(1);
				if(finAdjArrayList.size() > 3){
					vObjPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(3);
					vObjCurrPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(4);
				}
			}
			if(httpses.getAttribute("finAdjBalanceRetrieve") != null){
				finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalanceRetrieve");
				vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(1);
				vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(2);
				vObjAdj = (FinAdjPostingsVb)finAdjArrayList.get(0);
			}
		}
		if(exceptionCode.getErrorCode() != 1){
			strSeverity = "F";
			strResult = "Invalid Currency or Interest Basis not maintained in Currencies table for Currency "+vObjAdj.getCurrency();
			return;
		}
		actionType = "SaveDate";
	}
	if(request.getAttribute("bsglReserveCodeResultHandler")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("bsglReserveCodeResultHandler");
		arrTemp = (ArrayList)exceptionCode.getRequest();
		finAdjPostingsVb = (FinAdjPostingsVb)arrTemp.get(0);
		htxtCompleteSequenceFm = (String)arrTemp.get(1);
		vObjAdj = (FinAdjPostingsVb)arrTemp.get(0);
		glCodesVb = (GLCodesVb)exceptionCode.getOtherInfo();
		reserveCode =glCodesVb.getReserveCode();
		isBsGlReverseCode = true; 
		String bsglCode = null;
		List finAdjArrayList = null;
		if(!finAdjPostingsVb.getSequenceFa().equalsIgnoreCase("0") || !finAdjPostingsVb.getSequenceFm().equalsIgnoreCase("0")){
			if(httpses.getAttribute("finAdjBalance") != null){
				finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalance");
				vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(0);
				vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(1);
				if(finAdjArrayList.size() > 3){
					vObjPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(3);
					vObjCurrPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(4);
				}
			}
			if(httpses.getAttribute("finAdjBalanceRetrieve") != null){
				finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalanceRetrieve");
				vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(1);
				vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(2);
				vObjAdj = (FinAdjPostingsVb)finAdjArrayList.get(0);
			}
		}
		if(ValidationUtil.isValid(vObjAdj.getBsGl())){
			bsglCode = vObjAdj.getBsGl();
		}else{
			bsglCode = vObjOrg.getBsGl();
		}
		if(exceptionCode.getErrorCode() != 1){
			strSeverity = "F";
			strResult = "Invalid BS GL ["+bsglCode+"] for Country ["+vObjAdj.getCountry()+"] and LE Book ["+vObjAdj.getLeBook()+"] or Reserve Code not maintained in GL Codes";
		}
		actionType = "SaveDate";
	}
	if(request.getAttribute("drCrPoolRateResultHandler")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("drCrPoolRateResultHandler");
		arrTemp = (ArrayList)exceptionCode.getRequest();
		finAdjPostingsVb = (FinAdjPostingsVb)arrTemp.get(0);
		htxtCompleteSequenceFm = (String)arrTemp.get(1);
		vObjAdj = (FinAdjPostingsVb)arrTemp.get(0);
		poolRatesVb = (PoolRatesVb)exceptionCode.getOtherInfo();
		debitPoolRateTmp = poolRatesVb.getDebitPoolRate();
		creditPoolRateTmp = poolRatesVb.getCreditPoolRate();
		isDrCrPoolRate = true;
		String poolCode = null;
		List finAdjArrayList = null;
		if(!finAdjPostingsVb.getSequenceFa().equalsIgnoreCase("0") || !finAdjPostingsVb.getSequenceFm().equalsIgnoreCase("0")){
			if(httpses.getAttribute("finAdjBalance") != null){
				finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalance");
				vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(0);
				vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(1);
				if(finAdjArrayList.size() > 3){
					vObjPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(3);
					vObjCurrPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(4);
				}
			}
			if(httpses.getAttribute("finAdjBalanceRetrieve") != null){
				finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalanceRetrieve");
				vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(1);
				vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(2);
				vObjAdj = (FinAdjPostingsVb)finAdjArrayList.get(0);
			}
		}
		if(ValidationUtil.isValid(vObjAdj.getPoolCode())){
			poolCode = vObjAdj.getPoolCode();
		}else{
			poolCode = vObjOrg.getPoolCode();
		}
		if(exceptionCode.getErrorCode() != 1){
			strSeverity = "F";
			strResult = "Dr/Cr Pool Rate not maintained in Pool Rates table for Country ["+finAdjPostingsVb.getCountry()+"] LE Book ["+finAdjPostingsVb.getLeBook()+"] Year ["+poolRatesVb.getYear()+"] Month ["+poolRatesVb.getMonth()+"] Currency ["+finAdjPostingsVb.getCurrency()+"] Pool Code ["+poolCode+"]";
		}
		actionType = "SaveDate";
	}
	if(request.getAttribute("bsglDrCrQueryResultsResultHandler")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("drCrPoolRateResultHandler");
		arrTemp = (ArrayList)exceptionCode.getRequest();
		finAdjPostingsVb = (FinAdjPostingsVb)arrTemp.get(0);
		htxtCompleteSequenceFm = (String)arrTemp.get(1);
		vObjAdj = (FinAdjPostingsVb)arrTemp.get(0);
		poolRatesVb = (PoolRatesVb)exceptionCode.getOtherInfo();
		bsgldebitPoolRateTmp = poolRatesVb.getDebitPoolRate();
		bsglcreditPoolRateTmp = poolRatesVb.getCreditPoolRate();
		isBsGlDrCrPoolRate = true;
		String poolCode = null;
		List finAdjArrayList = null;
		if(!finAdjPostingsVb.getSequenceFa().equalsIgnoreCase("0") || !finAdjPostingsVb.getSequenceFm().equalsIgnoreCase("0")){
			if(httpses.getAttribute("finAdjBalance") != null){
				finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalance");
				vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(0);
				vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(1);
				if(finAdjArrayList.size() > 3){
					vObjPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(3);
					vObjCurrPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(4);
				}
			}
			if(httpses.getAttribute("finAdjBalanceRetrieve") != null){
				finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalanceRetrieve");
				vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(1);
				vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(2);
				vObjAdj = (FinAdjPostingsVb)finAdjArrayList.get(0);
			}
		}
		if(ValidationUtil.isValid(vObjAdj.getPoolCode())){
			poolCode = vObjAdj.getPoolCode();
		}else{
			poolCode = vObjOrg.getPoolCode();
		}
		if(exceptionCode.getErrorCode() != 1){
			strSeverity = "F";
			strResult = "Dr/Cr Pool Rate not maintained in Pool Rates table for Country ["+finAdjPostingsVb.getCountry()+"] LE Book ["+finAdjPostingsVb.getLeBook()+"] Year ["+poolRatesVb.getYear()+"] Month ["+poolRatesVb.getMonth()+"] Currency ["+finAdjPostingsVb.getCurrency()+"] Pool Code ["+poolCode+"]";
		}
		actionType = "SaveDate";
	}
	//Save Result Handler
	if(request.getAttribute("ExceptionCodeSave")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCodeSave");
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
		finAdjHeadersVb = (FinAdjHeadersVb)exceptionCode.getOtherInfo();
		vObjAdj = (FinAdjPostingsVb)exceptionCode.getRequest();
		if(strSeverity.equalsIgnoreCase("F") && vObjAdj.getSequenceFa().equalsIgnoreCase("0")){
			vObjAdj.setSequenceFa("");
		}
		finAdjPostingsVb = (FinAdjPostingsVb)exceptionCode.getRequest();
		List finAdjArrayList = null;
		if(!finAdjPostingsVb.getSequenceFa().equalsIgnoreCase("0") || !finAdjPostingsVb.getSequenceFm().equalsIgnoreCase("0")){
			if(httpses.getAttribute("finAdjBalance") != null){
				finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalance");
				vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(0);
				vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(1);
				if(finAdjArrayList.size() > 3){
					vObjPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(3);
					vObjCurrPendStaticData = (FinAdjPostingsVb)finAdjArrayList.get(4);
				}
			}
			if(httpses.getAttribute("finAdjBalanceRetrieve") != null){
				finAdjArrayList = (ArrayList)httpses.getAttribute("finAdjBalanceRetrieve");
				vObjOrg = (FinAdjPostingsVb)finAdjArrayList.get(1);
				vObjPend = (FinAdjPostingsVb)finAdjArrayList.get(2);
				/* vObjAdj = (FinAdjPostingsVb)finAdjArrayList.get(0); */
			}
		}
		actionType = "Save";
		
	}
	long totalRows = finAdjPostingsVb.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (finAdjPostingsVb.getInternalStatus()==0 ? 1: finAdjPostingsVb.getInternalStatus());
 	
 	ResourceBundle rsb = CommonUtils.getResourceManger();
 	displayMessage = finAdjPostingsVb.getCurrentPage()+"    "+CommonUtils.getErrorMsg("of ",rsb) +"    "+ finAdjPostingsVb.getTotalRows();
 	
 	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		finAdjHeadersVb = (FinAdjHeadersVb)arrListMain.get(0);
 	}
	
%>

<script>

$( "#dialog2" ).draggable({ handle: ".wowwindow-controlbar" });

function fnClearPosting(){
	fnOpenPostings();
}
function fnAppValidToSubmit(){
	var intCount =document.frmFinAdjPostings.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmFinAdjPostings.elements[intLoop].checked == true &&
			document.frmFinAdjPostings.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function fnClose(){
	showProgressBar();
	fnQueryHeaders();
	if ($('body > #commonOverlay')) {
		$('body > #commonOverlay').remove();
	}
	if ($('body > #commonOverlayBody')) {
		$('body > #commonOverlayBody').remove();
	}
	$('#uniqueOverlay').remove();
	if ($('body > #uniqueOverlay')) {
		$('body > #uniqueOverlay').remove();
	}
	disableKeyFields(true);
	document.getElementById('dialog2').style.display='none';
	document.getElementById('fadecontentdialog1Pop').style.display='none';
	hideProgressBar();
}
function fnQueryHeaders(){
	 var c=$('#lightcontent').attr('class');
     if(c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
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
     } 
		var queryString='';
		queryString=queryString+'yearMonth='+document.getElementById('txtYearMonth').value;
		queryString=queryString+'&country='+document.getElementById('txtCountry').value;
		queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
		queryString=queryString+'&adjSource='+document.getElementById('lstAdjSourcePosting').value;
		queryString=queryString+'&adjReference='+document.getElementById('txtAdjReference').value;
		queryString=queryString+'&adjId='+document.getElementById('txtAdjId').value;
		/* queryString = $("#frmFinAdjPostings").serialize(); */
		document.getElementById('lightcontent').style.display='none';
		document.getElementById('fadecontent').style.display='none';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupfinAdjHeaders.html?'+queryString,
		 	  	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 	beforeSend: function (){
	       			/* showProgressBar(); */
	    	  	},complete: function (){
	  	          	/* hideProgressBar(); */
	   		  	},
		 	  	success: function(output) {
		 	 		if(output!="" && output!="0"){
		 				document.getElementById('dialog2').style.display='none';
			 	  		$('#lightcontent').html(output); 
		      		}else{
		 		  		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      		}
	 			}
		});
}
function fnCopyPosting(){
	$('#txtInterestRate').css('background-color','#EEE6CD');
	$('#txtCalcPoolRate').css('background-color','#EEE6CD');
	$('#txtAdjCurrency').css('background-color','white');
	$('#txtAdjCustomerId').val($('#txtOrgCustomerId').val());
	$('#txtOrgCustomerId').val("");
	$('#txtAdjContractId').val($('#txtOrgContractId').val());
	$('#txtOrgContractId').val("");
	$('#txtAdjCustomerIdMgt').val($('#txtOrgCustomerIdMgt').val());
	$('#txtOrgCustomerIdMgt').val("");
	$('#txtAdjOfficeAccount').val($('#txtOrgOfficeAccount').val());
	$('#txtOrgOfficeAccount').val("");
	$('#txtAdjBsGl').val($('#txtOrgBsGl').val());
	$('#txtOrgBsGl').val("");
	$('#txtAdjPlGl').val($('#txtOrgPlGl').val());
	$('#txtOrgPlGl').val("");
	$('#txtAdjGlEnrichId').val($('#txtOrgGlEnrichId').val());
	$('#txtOrgGlEnrichId').val("");
	$('#txtAdjPoolCode').val($('#txtOrgPoolCode').val());
	$('#txtOrgPoolCode').val("");
	$('#lstAdjVisionSbu').val($('#lstOrgVisionSbu').val());
	$('#lstOrgVisionSbu').val("-1");
	$('#txtAdjVisionOuc').val($('#txtOrgVisionOuc').val());
	$('#txtOrgVisionOuc').val("");
	$('#txtAdjOriginalOuc').val($('#txtOrgOriginalOuc').val());
	$('#txtOrgOriginalOuc').val("");
	$('#txtAdjAccountOfficer').val($('#txtOrgAccountOfficer').val());
	$('#txtOrgAccountOfficer').val("");
	$('#txtAdjCostCenter').val($('#txtOrgCostCenter').val());
	$('#txtOrgCostCenter').val("");
	$('#txtAdjCurrency').val($('#txtOrgCurrency').val());
	$('#txtOrgCurrency').val("");
	$('#txtAdjMisCurrency').val($('#txtOrgMisCurrency').val());
	$('#txtOrgMisCurrency').val("");
	$('#lstAdjAccrualStatus').val($('#lstOrgAccrualStatus').val());
	$('#lstOrgAccrualStatus').val("-1");
	$('#txtAdjCreditLine').val($('#txtOrgCreditLine').val());
	$('#txtOrgCreditLine').val("");
	$('#lstAdjSourceId').val($('#lstOrgSourceId').val());
	$('#lstOrgSourceId').val("-1");
	$('#lstAdjRecordType').val($('#lstOrgRecordType').val());
	$('#lstOrgRecordType').val("-1");
	$('#txtAdjFinancialAttribute1').val($('#txtOrgFinancialAttribute1').val());
	$('#txtOrgFinancialAttribute1').val("");
	$('#txtAdjFinancialAttribute2').val($('#txtOrgFinancialAttribute2').val());
	$('#txtOrgFinancialAttribute2').val("");
	$('#txtAdjFinancialAttribute3').val($('#txtOrgFinancialAttribute3').val());
	$('#txtOrgFinancialAttribute3').val("");
	$('#txtSequenceFm').val(0);
	$('#aftRetrieveOneRec').css('display','none');
	fnCopyBalance();
	fnInsert('Insert');
	$('#aftSearchOneRec').attr('hidden','hidden');
	$('#aftSearchOneRec').css('display','none');
	$('#bfrInsert').attr('hidden','hidden');
	$('#bfrInsert').css('display','none');
	$('#aftInsert').attr('hidden','hidden');
	$('#aftInsert').css('display','none');
	$('#copyFunc').removeAttr('hidden');
	$('#copyFunc').css('display','block');
	$('#txtCurrentAction').val('Copy');
	$('#aftRetrieveOneRec').attr('hidden','hidden');
	$('#aftRetrieveOneRec').css('display','none');
}
function fnCopyBalance(){
	$('#txtAdjEopBalanceLcy').val($('#txtOrgEopBalanceLcy').val());
	$('#txtOrgEopBalanceLcy').val("");
	$('#txtAdjProfitLossLcy').val($('#txtOrgProfitLossLcy').val());
	$('#txtOrgProfitLossLcy').val("");
	$('#txtAdjAvgBalanceDrLcy').val($('#txtOrgAvgBalanceDrLcy').val());
	$('#txtOrgAvgBalanceDrLcy').val("");
	$('#txtAdjAvgBalanceCrLcy').val($('#txtOrgAvgBalanceCrLcy').val());
	$('#txtOrgAvgBalanceCrLcy').val("");
	$('#txtAdjFloatingPoolCrLcy').val($('#txtOrgFloatingPoolCrLcy').val());
	$('#txtOrgFloatingPoolCrLcy').val("");
	$('#txtAdjFloatingPoolDrLcy').val($('#txtOrgFloatingPoolDrLcy').val());
	$('#txtOrgFloatingPoolDrLcy').val("");
	$('#txtAdjCorresPoolDrLcy').val($('#txtOrgCorresPoolDrLcy').val());
	$('#txtOrgCorresPoolDrLcy').val("");
	$('#txtAdjCorresPoolCrLcy').val($('#txtOrgCorresPoolCrLcy').val());
	$('#txtOrgCorresPoolCrLcy').val("");
	$('#txtAdjReserveAssetCostLcy').val($('#txtOrgReserveAssetCostLcy').val());
	$('#txtOrgReserveAssetCostLcy').val("");
	$('#txtPendEopBalanceLcy').val("");
	$('#txtPendProfitLossLcy').val("");
	$('#txtPendAvgBalanceDrLcy').val("");
	$('#txtPendAvgBalanceCrLcy').val("");
	$('#txtPendFloatingPoolCrLcy').val("");
	$('#txtPendFloatingPoolDrLcy').val("");
	$('#txtPendCorresPoolDrLcy').val("");
	$('#txtPendCorresPoolCrLcy').val("");
	$('#txtPendReserveAssetCostLcy').val("");
	$('#txtNewEopBalanceLcy').val("");
	$('#txtNewProfitLossLcy').val("");
	$('#txtNewAvgBalanceDrLcy').val("");
	$('#txtNewAvgBalanceCrLcy').val("");
	$('#txtNewFloatingPoolCrLcy').val("");
	$('#txtNewFloatingPoolDrLcy').val("");
	$('#txtNewCorresPoolDrLcy').val("");
	$('#txtNewCorresPoolCrLcy').val("");
	$('#txtNewReserveAssetCostLcy').val("");
	$('#aftSearchOneRec').attr('hidden','hidden');
	$('#aftSearchOneRec').css('display','none');
	$('#bfrInsert').attr('hidden','hidden');
	$('#bfrInsert').css('display','none');
	$('#aftInsert').attr('hidden','hidden');
	$('#aftInsert').css('display','none');
	$('#copyFunc').removeAttr('hidden');
	$('#copyFunc').css('display','block');
	$('#txtCurrentAction').val('Copy');
}
function enableIntrestRate(){
	if($("#txtAssociatedGl").val()!=''){
		$("#txtInterestRate").removeAttr('readonly');
		$('#txtInterestRate').css('background-color','white');
	}else if($("#txtAssociatedGl").val()==''){
		$("#txtInterestRate").attr('readonly','readonly');
		$("#txtInterestRate").css('background-color','#EEE6CD');
		$("#txtInterestRate").val("");
	}
}
function enableRate(){
	if($("#lstCalcPool").val()=='C'){
		$("#txtCalcPoolRate").removeAttr('readonly');
		$("#txtCalcPoolRate").val("");
		$("#txtCalcPoolRate").css('background-color','white');
	}else{
		$("#txtCalcPoolRate").attr("readonly","readonly");
		$("#txtCalcPoolRate").val("");
		$("#txtCalcPoolRate").css('background-color','#EEE6CD');
	}
	if($("#lstCalcPool").val()=='N' && $("#txtValueDate").val()==''){
		$("#txtAdjFloatingPoolCrLcy").css('background-color','white');
		$("#txtAdjFloatingPoolDrLcy").css('background-color','white');
		$("#txtAdjCorresPoolDrLcy").css('background-color','white');
		$("#txtAdjCorresPoolCrLcy").css('background-color','white');
		$('#txtAdjFloatingPoolCrLcy').removeAttr('readonly');
		$('#txtAdjFloatingPoolDrLcy').removeAttr('readonly');
		$('#txtAdjCorresPoolDrLcy').removeAttr('readonly');
		$('#txtAdjCorresPoolCrLcy').removeAttr('readonly');
	}
	if($("#lstCalcPool").val()=='F' && $("#txtValueDate").val()==''){
		$('#txtAdjFloatingPoolCrLcy').removeAttr('readonly');
		$('#txtAdjFloatingPoolDrLcy').removeAttr('readonly');
		$("#txtAdjFloatingPoolCrLcy").css('background-color','white');
		$("#txtAdjFloatingPoolDrLcy").css('background-color','white');
		$('#txtAdjCorresPoolCrLcy').attr('readonly','readonly');
		$('#txtAdjCorresPoolDrLcy').attr('readonly','readonly');
		$("#txtAdjCorresPoolDrLcy").css('background-color','#EEE6CD');
		$("#txtAdjCorresPoolCrLcy").css('background-color','#EEE6CD');
	}
	if($("#lstCalcPool").val()=='C' && $("#txtValueDate").val()==''){
		$('#txtAdjFloatingPoolCrLcy').attr('readonly','readonly');
		$('#txtAdjFloatingPoolDrLcy').attr('readonly','readonly');
		$("#txtAdjFloatingPoolCrLcy").css('background-color','#EEE6CD');
		$("#txtAdjFloatingPoolDrLcy").css('background-color','#EEE6CD');
		$('#txtAdjCorresPoolDrLcy').removeAttr('readonly');
		$('#txtAdjCorresPoolCrLcy').removeAttr('readonly');
		$("#txtAdjCorresPoolDrLcy").css('background-color','white');
		$("#txtAdjCorresPoolCrLcy").css('background-color','white');
	}
	$('#txtAdjFloatingPoolCrLcy').val('0.00000');
	$('#txtAdjFloatingPoolDrLcy').val('0.00000');
	$('#txtAdjCorresPoolDrLcy').val('0.00000');
	$('#txtAdjCorresPoolCrLcy').val('0.00000');
	if($('#txtActionType').val() != 'Clear' && $('#txtActionType').val() != 'SaveDate'){
		fnCaculateNewBalance('ALL');
	}
}
function fnCaculateNewBalance(varType){
	if($('#txtValueDate').val() != '' && $('#txtValueDate').val() != 'N'){
		fnCalcNewBalForValueDate($('#txtValueDate').val(),$('#txtValueDate').val());
		varType = "ALL";
	}
	if(varType == 'ALL' || varType == 'EOP'){
		if($('#txtAdjEopBalanceLcy').val() == '' || $('#txtOrgEopBalanceLcy').val() == ''){
			$('#txtNewEopBalanceLcy').val('0.00000');
		}else{
			amount1 = $('#txtAdjEopBalanceLcy').val();
			amount2 = $('#txtOrgEopBalanceLcy').val();
			var amount3 = 0.00000;
			if($('#txtPendEopBalanceLcy').val() != '' && Number($('#txtPendEopBalanceLcy').val()) != 0){
				amount3 = $('#txtPendEopBalanceLcy').val();
			}
			
			amount1 = replaceCommaInValue(amount1);
			amount2 = replaceCommaInValue(amount2);
			amount3 = replaceCommaInValue(amount3);
			result =  parseFloat(amount1) + parseFloat(amount2) + parseFloat(amount3);
			var result1 = result+"";
			if((Number(result1) > 0 && Number($('#txtOrgEopBalanceLcy').val()) < 0)
				|| (Number(result1) < 0 &&  Number($('#txtOrgEopBalanceLcy').val()) > 0)){
				showAlert("<message:message code='eopBalance' javaScriptEscape='true' />", "<message:message code='alertCannotchangethesignoftheEOPBalance' javaScriptEscape='true' />", "error", 'txtAdjEopBalanceLcy');
				$('#txtAdjEopBalanceLcy').val('0.00000');
			}else{
				$('#txtNewEopBalanceLcy').val(result.toFixed(5));
			}
			$('#txtNewEopBalanceLcy').val(commaSeparateNumber($('#txtNewEopBalanceLcy').val()));
			$('#txtOrgEopBalanceLcy').val(commaSeparateNumber($('#txtOrgEopBalanceLcy').val()));
			var nEopPend = replaceCommaInValue($('#txtPendEopBalanceLcy').val());
			nEopPend = parseFloat(nEopPend).toFixed(5);
			$('#txtPendEopBalanceLcy').val(commaSeparateNumber(nEopPend));
		}
	}	
	if(varType == 'ALL' || varType == 'AVGDB'){
		fnClculateAvgBalanceDR();
	}
	if(varType == 'ALL' || varType == 'AVGCR'){
		fnCalculateAvgBalanceCR();
	}
	if(varType == 'ALL' || varType == 'PL'){
	//PROFit AND LOSS LCY
			if($('#txtAdjProfitLossLcy').val() == '' || $('#txtOrgProfitLossLcy').val() == ''){
				$('#txtNewProfitLossLcy').val('0.00000');
			}else{
				amount1 = 0;
				amount2 = 0;
				result = 0;
				amount1 = $('#txtAdjProfitLossLcy').val();
				amount2 = $('#txtOrgProfitLossLcy').val();
				var amount22 = 0.00000;
				if($('#txtPendProfitLossLcy').val() == '' || Number($('#txtPendProfitLossLcy').val()) != 0){
					amount22 = $('#txtPendProfitLossLcy').val();
				}
				amount1 = replaceCommaInValue(amount1);
				amount2 = replaceCommaInValue(amount2);
				amount22 = replaceCommaInValue(amount22);
				result = parseFloat(amount1) + parseFloat(amount2) + parseFloat(amount22);
				$('#txtNewProfitLossLcy').val(result.toFixed(5));
				$('#txtNewProfitLossLcy').val(commaSeparateNumber($('#txtNewProfitLossLcy').val()));
				$('#txtOrgProfitLossLcy').val(parseFloat($('#txtOrgProfitLossLcy').val()).toFixed(5));
				$('#txtOrgProfitLossLcy').val(commaSeparateNumber($('#txtOrgProfitLossLcy').val()));
				var nEopPend = replaceCommaInValue($('#txtPendProfitLossLcy').val());
				nEopPend = parseFloat(nEopPend).toFixed(5);
				$('#txtPendProfitLossLcy').val(commaSeparateNumber(nEopPend));
			}
	}
	if (varType == 'ALL' || varType == 'FPDB'){
		//FLOATING POOL DB LCY
		fnCalcFlootPoolDR();
	}
	if (varType == 'ALL' || varType == 'FPCR'){
		//FLOATING POOL CR LCY
		fnCalcFlootPoolCR();
	}
	if (varType == 'ALL' || varType == 'CPDB'){
		//CORRES POOL DB LCY
		fnCalcCorresPoolDR();
	}
	if (varType == 'ALL' || varType == 'CPCR'){
		//CORRES POOL CR LCY
		fnCalcCorresPoolCR();
	}
	if (varType == 'ALL' || varType == 'RAC'){
		//REVERSE ASSET COST LCY
		fnCalcRAC();
	}
}
 function fnClculateAvgBalanceDR(){
 	if ($('#txtAdjAvgBalanceDrLcy').val() == '' || $('#txtOrgAvgBalanceDrLcy').val() == ''){
		$('#txtNewAvgBalanceDrLcy').val('0.00000');
	}else{
		amount1 = 0.00000;
		amount2 = 0.00000;
		result  = 0.00000;
		amount1 = $('#txtAdjAvgBalanceDrLcy').val();
		amount2 = $('#txtOrgAvgBalanceDrLcy').val();
		var amount3 = 0.00000;
		if($('#txtPendAvgBalanceDrLcy').val() != '' && 
		 $('#txtPendAvgBalanceDrLcy').val() !=0 ){
		 	amount3 = $('#txtPendAvgBalanceDrLcy').val();
		}
		amount1 = replaceCommaInValue(amount1);
		amount2 = replaceCommaInValue(amount2);
		amount3 = replaceCommaInValue(amount3);
		result = parseFloat(amount1) + parseFloat(amount2) + parseFloat(amount3);
		var result1 = result+"";
		if((Number(result1) > 0 &&  Number($('#txtOrgAvgBalanceDrLcy').val()) < 0)
		 || (Number(result1) < 0 &&  Number($('#txtOrgAvgBalanceDrLcy').val()) > 0) ){
		 	showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertCannotchangethesignoftheAVGBalance' javaScriptEscape='true' />", "error", 'txtAdjAvgBalanceDrLcy');
			$('#txtAdjAvgBalanceDrLcy').val('0.00000');
		}else{
			$('#txtNewAvgBalanceDrLcy').val(result.toFixed(5));
		}
		$('#txtOrgAvgBalanceDrLcy').val(commaSeparateNumber($('#txtOrgAvgBalanceDrLcy').val()));
		$('#txtNewAvgBalanceDrLcy').val(commaSeparateNumber($('#txtNewAvgBalanceDrLcy').val()));
		var nEopPend = replaceCommaInValue($('#txtPendAvgBalanceDrLcy').val());
		nEopPend = parseFloat(nEopPend).toFixed(5);
		$('#txtPendAvgBalanceDrLcy').val(commaSeparateNumber(nEopPend));
	}
}
function fnCalculateAvgBalanceCR(){
//AVG BALANCE CR LCY
	if ($('#txtAdjAvgBalanceCrLcy').val() == '' || $('#txtOrgAvgBalanceCrLcy').val() == ''){
		$('#txtNewAvgBalanceCrLcy').val('0.00000');
	}else{
		amount1 = 0.00000;
		amount2 = 0.00000;
		result  = 0.00000;
		amount1 = $('#txtAdjAvgBalanceCrLcy').val();
		amount2 = $('#txtOrgAvgBalanceCrLcy').val();
		var amount3 = 0.00000;
		if($('#txtPendAvgBalanceCrLcy').val() != '' && 
		 $('#txtPendAvgBalanceCrLcy').val() !=0 ){
		 	amount3 = $('#txtPendAvgBalanceCrLcy').val();
		}
		amount1 = replaceCommaInValue(amount1);
		amount2 = replaceCommaInValue(amount2);
		amount3 = replaceCommaInValue(amount3);	
		result = parseFloat(amount1) + parseFloat(amount2) + parseFloat(amount3);
		var result1 = result+"";
 		if((Number(result1) > 0 &&  Number($('#txtOrgAvgBalanceCrLcy').val()) < 0)
		 || (Number(result1) < 0 &&  Number($('#txtOrgAvgBalanceCrLcy').val()) > 0) ){
		 	showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertCannotchangethesignoftheAVGBalance' javaScriptEscape='true' />", "error", 'txtAdjAvgBalanceCrLcy');
			$('#txtAdjAvgBalanceCrLcy').val('0.00000');
		}else{
			$('#txtNewAvgBalanceCrLcy').val(result.toFixed(5));
		}
		$('#txtOrgAvgBalanceCrLcy').val(commaSeparateNumber($('#txtOrgAvgBalanceCrLcy').val()));
		$('#txtNewAvgBalanceCrLcy').val(commaSeparateNumber($('#txtNewAvgBalanceCrLcy').val()));
		var nEopPend = replaceCommaInValue($('#txtPendAvgBalanceCrLcy').val());
		nEopPend = parseFloat(nEopPend).toFixed(5);
		$('#txtPendAvgBalanceCrLcy').val(commaSeparateNumber(nEopPend));
	}
}
function fnCalcNewBalForValueDate(valueDate,calcPool){
	var poolCode = $('#txtAdjPoolCode').val();
	 if(poolCode == ''){
	 	poolCode = $('#txtOrgPoolCode').val();
	 }
	 var currency = $('#txtAdjCurrency').val();
	 if(currency == ''){
	 	currency = $('#txtOrgCurrency').val();
	 }
	 var seqFMValue = $('#txtSequenceFm').val();
	if(poolCode != '' && currency != '' && (valueDate != '' || calcPool != 'N')){
	 	var country = $('#txtCountry').val();
	 	var leBook = $('#txtLeBook').val();
	 	var tmpYearMonth = $('#txtYearMonth').val();
	 	var tmpYear = tmpYearMonth.substring(0,4);
	 	var tmpMonth = tmpYearMonth.substring(4,6);
	 	var year = tmpYear;
	 	var month = tmpMonth;
	 	if(month.length == 2 && month.substring(0,1) == 0){
	 		month = month.substring(1,2);
	 	}
	 	if(poolCode != 'NOPOOL' && calcPool == 'F'){
			getDrCRPoolRate(country,leBook,year,month,currency,poolCode);
			if(isDrCrPoolRate == false){
					return;
			}
		}
		getDBIntBasis(currency);
		var strPlGl = $('#txtAdjPlGl').val();
		if(strPlGl == ''){
			strPlGl = $('#txtOrgPlGl').val();
		}
		if(strPlGl == "" || strPlGl =="0"){
			showAlert("<message:message code='plGL' javaScriptEscape='true' />", "<message:message code='PleaseenteravalidPLGLPLGLcannotbesetto0' javaScriptEscape='true' />", "error", 'txtAdjPlGl');
			return;
		}
		if(valueDate != ''){ 
			var bsGl = $('#txtAdjBsGl').val();
			if(bsGl == ''){
				var bsGl = $('#txtOrgBsGl').val();
			}
			if(bsGl != ''){
				getBSGLReserveCode(bsGl,country,leBook);
				if($('#txtReserveCode').val() != '' && $('#txtReserveCode').val() == 'NORAC'){
					getBSGLDrCRPoolRate(country,leBook,year,month,currency, $('#txtReserveCode').val());
				}
			}
			if($('#txtAdjEopBalanceLcy').val() != ''){
				var avgBalCrLcy = 0.00000;
				var avgBalDrLcy = 0.00000;
				if($('#txtLeBAssetPlStart').val() <= strPlGl && strPlGl <= $('#txtLeBAssetPlEnd').val()){
					avgBalDrLcy = fnCalcAvgBalforValDate(valueDate);
					$('#txtAdjAvgBalanceCrLcy').val(avgBalDrLcy);
					$('#txtNewAvgBalanceCrLcy').val('0.00000');
					$('#txtNewAvgBalanceDrLcy').val('0.00000');
					$('#txtAdjAvgBalanceDrLcy').val('0.00000');
					if(calcPool == 'C'){
						if(fnValidatePoolCalc(currency,$('#txtCalcPoolRate').val()) == false){
							return;
						}
						$('#txtNewCorresPoolCrLcy').val(0.00000);
						var tempCorrPoolCrLcy = fnCalculateCorrPool(Number(avgBalCrLcy),Number($('#txtCalcPoolRate').val()));
						$('#txtAdjCorresPoolCrLcy').val(tempCorrPoolCrLcy.toString());
						$('#txtAdjCorresPoolDrLcy').val(0.00000);
						$('#txtNewCorresPoolDrLcy').val(0.00000);
						fnCalcFlootPoolDR();
						fnCalcFlootPoolCR();
					}else if(calcPool == 'F'){
						if($('#txtAdjPoolCode').val() != '' && seqFMValue != '' && seqFMValue !='0'){
							var newAvg = avgBalDrLcy !=0.00000 ? avgBalDrLcy : 0;
							var orgAvg = Number($('#txtOrgAvgBalanceDrLcy').val())!=0.00000 ? Number($('#txtOrgAvgBalanceDrLcy').val()) : 0.00000;
							var sum = newAvg+orgAvg;
							var orgFPool = Number($('#txtOrgFloatingPoolDrLcy').val())!=0.00000? Number($('#txtOrgFloatingPoolDrLcy').val()):0.00000;
							if($('#txtAdjPoolCode').val() != 'NOPOOL'){
								if(fnValidatePoolCalc(currency,$('txtDrPoolRate').val()) == false){
									return;
								}
								if(sum!= 0){
									var calcPoolTemp = fnCalculateCorrPool(sum,Number($('txtDrPoolRate').val()));
									$('#txtAdjFloatingPoolDrLcy').val() = (calcPoolTemp - orgFPool).toString();
								}else{
									$('#txtAdjFloatingPoolDrLcy').val('0.00000');
								}
							}else{
								var tempCalValue = 0-orgFPool;
								$('#txtAdjFloatingPoolDrLcy').val(tempCalValue.toString());
							}
						}else{
							if(poolCode != 'NOPOOL'){
								if(fnValidatePoolCalc(currency,$('#txtDrPoolRate').val()) == false){
									 //fnAddAllComma(); 
									return;
								}
								var tempCalcCorrPool = fnCalculateCorrPool(avgBalDrLcy,Number($('#txtDrPoolRate').val()));
								$('#txtAdjFloatingPoolDrLcy').val(tempCalcCorrPool.toString()); 	
							}else{
									$('#txtAdjFloatingPoolDrLcy').val('0.00000');							
							}
						}
						$('#txtNewFloatingPoolDrLcy').val('0.00000');
						$('#txtNewFloatingPoolCrLcy').val('0.00000');
						$('#txtAdjFloatingPoolCrLcy').val('0.00000');
						fnCalcCorresPoolDR();
						fnCalcCorresPoolCR();
					}else{
						fnCalcFlootPoolDR();
						fnCalcFlootPoolCR();
						fnCalcCorresPoolDR();
						fnCalcCorresPoolCR();
					}
					if($('#txtReserveCode').val() != '' && $('#txtReserveCode').val() != 'NORAC'
						&& $('#txtAdjAvgBalanceCrLcy').val() != ''){
						if($('#txtInterestBasis').val() == ''){
							return;
						}
						$('#txtNewReserveAssetCostLcy').val('0.00000');
						var tempReserveCost = fnCalculateRAC(Number($('#txtNewReserveAssetCostLcy').val()),Number($('#txtBsGlCrPoolRate').val()))
						$('#txtAdjReserveAssetCostLcy').val(tempReserveCost.toString());
					}else{
						$('#txtAdjReserveAssetCostLcy').val('0.00000');
						$('#txtNewReserveAssetCostLcy').val('0.00000');
					}
				}else if($('#txtLeBLiabilityPlStart').val() <= strPlGl && strPlGl <=  $('#txtLeBLiabilityPlEnd').val()){
					avgBalCrLcy = fnCalcAvgBalforValDate(valueDate);
					$('#txtAdjAvgBalanceCrLcy').val(avgBalCrLcy);
					$('#txtNewAvgBalanceCrLcy').val('0.00000');
					$('#txtNewAvgBalanceDrLcy').val('0.00000');
					$('#txtAdjAvgBalanceDrLcy').val('0.00000');
					if(calcPool == 'C'){
						if(fnValidatePoolCalc(currency,$('#txtCalcPoolRate').val()) == false){
							// fnAddAllComma();
							return;
						}
						$('#txtNewCorresPoolCrLcy').val('0.00000');
						var tempCorrPoolCrLcy = fnCalculateCorrPool(Number(avgBalCrLcy),$('#txtCalcPoolRate').val());
						$('#txtAdjCorresPoolCrLcy').val(tempCorrPoolCrLcy.toString()); 
						$('#txtAdjCorresPoolDrLcy').val('0.00000');
						$('#txtNewCorresPoolDrLcy').val('0.00000');
						fnCalcFlootPoolDR();
						fnCalcFlootPoolCR();
					}else if(calcPool == 'F'){
						if($('#txtAdjPoolCode').val() != '' && seqFMValue != '' && seqFMValue !='0'){
							var newAvgTemp = Number(avgBalCrLcy) !=0.00000 ? Number(avgBalCrLcy) : 0.00000;
							var orgAvgTemp= Number($('#txtOrgAvgBalanceCrLcy').val()) !=0.00000 ? Number($('#txtOrgAvgBalanceCrLcy').val()) : 0.00000;
							var sumTemp = newAvgTemp+orgAvgTemp;
							var orgFPoolTemp =  Number($('#txtOrgFloatingPoolCrLcy').val()) != 0.00000 ? Number($('#txtOrgFloatingPoolCrLcy').val()) : 0.00000;
							if($('#txtAdjPoolCode').val() != 'NOPOOL'){
								if(fnValidatePoolCalc(currency,$('#txtCrPoolRate').val()) == false){
									return;
								}
								if(sumTemp != 0){
									var calcPoolTemps3 =  fnCalculateCorrPool(Number(sumTemp),Number($('#txtCrPoolRate').val()));
									$('#txtAdjFloatingPoolCrLcy').val() = (calcPoolTemps3 - orgFPool).toString();
								}else{
									$('#txtAdjFloatingPoolCrLcy').val() ='0.00000';
								}
							}else{
								$('#txtAdjFloatingPoolCrLcy').val((0-orgFPool).toString());
							}
						}else{
							if(poolCode != 'NOPOOL'){
								if(fnValidatePoolCalc(currency,$('#txtCrPoolRate').val()) == false){
									return;
								}
								$('#txtAdjFloatingPoolCrLcy').val() = fnCalculateCorrPool(avgBalCrLcy,Number($('#txtCrPoolRate').val())).toString();
							}else{
								$('#txtAdjFloatingPoolCrLcy').val('0.00000');
							}
						}
						$('#txtNewFloatingPoolCrLcy').val('0.00000');
						$('#txtNewFloatingPoolDrLcy').val('0.00000');
						$('#txtAdjFloatingPoolDrLcy').val('0.00000');
						fnCalcCorresPoolDR();
						fnCalcCorresPoolCR();
					} else{
						fnCalcFlootPoolDR();
						fnCalcFlootPoolCR();
						fnCalcCorresPoolDR();
						fnCalcCorresPoolCR();
					}
					if($('txtReserveCode').val() != '' && $('#txtReserveCode').val() != 'NORAC'
						&& $('#txtAdjAvgBalanceCrLcy').val() != '' ){
						if($('#txtInterestBasis').val() == ''){
							return;
						}
						var tempAdjReserveAssCostLcy = fnCalculateRAC(avgBalCrLcy,Number($('#txtBsGlCrPoolRate').val()))
						$('#txtAdjReserveAssetCostLcy').val(tempAdjReserveAssCostLcy);
						$('#txtNewReserveAssetCostLcy').val('0.00000');
					}else{
						$('#txtAdjReserveAssetCostLcy').val('0.00000');
						$('#txtNewReserveAssetCostLcy').val('0.00000');
					}
				}else{
					showAlert("<message:message code='plGL' javaScriptEscape='true' />", "<message:message code='alertPleaseenteravalidPLGLisnotAssetorLiabilityPLGL' javaScriptEscape='true' />", "error", '');
					return;
				}	
			}
		} else if(calcPool == 'C'){
			if($('#txtLeBAssetPlStart').val() <= strPlGl && strPlGl <= $('#txtLeBAssetPlEnd').val()){
				if($('#txtAdjAvgBalanceDrLcy').val() != '' && parseFloat($('txtAdjAvgBalanceDrLcy').val()) != 0){
					if(fnValidatePoolCalc(currency,$('#txtCalcPoolRate').val()) == false){
						return;
					}
					$('#txtAdjCorresPoolDrLcy').val() = fnCalculateCorrPool(Number($('#txtAdjCorresPoolDrLcy').val()),Number($('#txtCalcPoolRate').val())).toString();
					$('#txtNewCorresPoolDrLcy').val('0.00000');
					$('#txtNewCorresPoolCrLcy').val('0.00000');
					$('#txtAdjCorresPoolCrLcy').val('0.00000');
					$('#txtNewAvgBalanceDrLcy').val('0.00000');
					$('#txtNewAvgBalanceCrLcy').val('0.00000');
				}else{
					$('#txtAdjCorresPoolDrLcy').val('0.00000');
					$('#txtNewCorresPoolDrLcy').val('0.00000');
					$('#txtNewCorresPoolCrLcy').val('0.00000');
					$('#txtAdjCorresPoolCrLcy').val('0.00000');
					$('#txtNewAvgBalanceDrLcy').val('0.00000');
					$('#txtNewAvgBalanceCrLcy').val('0.00000');
				}
				fnCalcFlootPoolDR();
				fnCalcFlootPoolCR();
				fnCalcRAC();
			}else if($('#txtLeBLiabilityPlStart').val() <= strPlGl && strPlGl <=  $('#txtLeBLiabilityPlEnd').val()){
				if($('#txtAdjAvgBalanceCrLcy').val() != '' && parseFloat($('#txtAdjAvgBalanceCrLcy').va()) != 0){
					if(fnValidatePoolCalc(currency,$('#txtCalcPoolRate').val()) == false){
						return;
					}
					$('#txtAdjCorresPoolCrLcy').val() = fnCalculateCorrPool(Number($('#txtAdjAvgBalanceCrLcy').val()),Number($('#txtCalcPoolRate').val())).toString();
					
					$('#txtNewCorresPoolDrLcy').val('0.00000');
					$('#txtNewCorresPoolCrLcy').val('0.00000');
					$('#txtAdjCorresPoolCrLcy').val('0.00000');
					$('#txtNewAvgBalanceDrLcy').val('0.00000');
					$('#txtNewAvgBalanceCrLcy').val('0.00000');
				}else{
					$('#txtAdjCorresPoolDrLcy').val('0.00000');
					$('#txtNewCorresPoolDrLcy').val('0.00000');
					$('#txtNewCorresPoolCrLcy').val('0.00000');
					$('#txtAdjCorresPoolCrLcy').val('0.00000');
					$('#txtNewAvgBalanceDrLcy').val('0.00000');
					$('#txtNewAvgBalanceCrLcy').val('0.00000');
				}
				fnCalcFlootPoolDR();
				fnCalcFlootPoolCR();
				fnCalcRAC();
			}else{
				showAlert("<message:message code='plGL' javaScriptEscape='true' />", "<message:message code='alertPleaseenteravalidPLGLisnotAssetorLiabilityPLGL' javaScriptEscape='true' />", "error", 'txtAdjPlGl');
				return;
			}
		}else if(calcPool == 'F'){
			if($('#txtLeBAssetPlStart').val() <= strPlGl && strPlGl <= $('#txtLeBAssetPlEnd').val()){
				if($('#txtAdjPoolCode').val() != '' && seqFMValue != '' && seqFMValue !='0'){
					var newAvgTemp1 = Number($('#txtAdjAvgBalanceDrLcy').val()) !=0.00000 ? Number($('#txtAdjAvgBalanceDrLcy').val()) : 0.00000;
					var orgAvgTemp1 =  Number($('#txtOrgAvgBalanceDrLcy').val()) !=0.00000 ? Number($('#txtOrgAvgBalanceDrLcy').val()) : 0.00000;
					var sumTemp1 = newAvgTemp1+orgAvgTemp1;
					var orgFPoolTemp2 =  Number($('#txtOrgFloatingPoolDrLcy').val()) != 0.00000 ? Number($('#txtOrgFloatingPoolDrLcy').val()) : 0.00000;
					if($('#txtAdjPoolCode').val() != 'NOPOOL'){
						if(fnValidatePoolCalc(currency,$('#txtDrPoolRate').val()) == false){
							return;
						}
						if(sumTemp1 != 0){
						var calcPooltemp =  fnCalculateCorrPool(Number(sum),Number($('#txtDrPoolRate').val()));
						$('#txtAdjFloatingPoolDrLcy').val((calcPooltemp - orgFPoolTemp2).toString()); 
						}else{
							$('#txtAdjFloatingPoolDrLcy').val('0.00000');
						}
					}else{
						$('#txtAdjFloatingPoolDrLcy').val((0-orgFPoolTemp2).toString());
					}
				}else{
					if(poolCode != 'NOPOOL' && $('#txtAdjAvgBalanceDrLcy').val() != '' && parseFloat($('#txtAdjAvgBalanceDrLcy').val()) != 0){
						if(fnValidatePoolCalc(currency,$('#txtDrPoolRate').val()) == false){
							return;
						}
						var tempFloatingPoolDrLcy =fnCalculateCorrPool(Number($('#txtAdjAvgBalanceDrLcy').val()),Number($('#txtDrPoolRate').val())) 
						$('#txtAdjFloatingPoolDrLcy').val(tempFloatingPoolDrLcy.toString());
					}else{
						$('#txtAdjFloatingPoolDrLcy').val(0.00000);
					}
				}
				$('#txtNewFloatingPoolDrLcy').val('0.00000');
				$('#txtNewFloatingPoolCrLcy').val('0.00000');
				$('#txtAdjFloatingPoolCrLcy').val('0.00000');
				$('#txtNewAvgBalanceDrLcy').val('0.00000');
				$('#txtNewAvgBalanceCrLcy').val('0.00000');
				fnCalcCorresPoolDR();
				fnCalcCorresPoolCR(); 
				fnCalcRAC();
			}else if($('#txtLeBLiabilityPlStart').val() <= strPlGl && strPlGl <=  $('#txtLeBLiabilityPlEnd').val()){
				if($('#txtAdjPoolCode').val() != '' && seqFMValue != "" && seqFMValue !="0"){
						var newAvg1 = Number($('#txtAdjAvgBalanceCrLcy').val()) !=0.00000 ? Number($('#txtAdjAvgBalanceCrLcy').val()) : 0.00000;
						var orgAvg1 =  Number($('#txtOrgAvgBalanceCrLcy').val()) !=0.00000 ? Number($('#txtOrgAvgBalanceCrLcy').val()) : 0.00000;
						var sum1 = newAvg1+orgAvg1;
						var orgFPool1 =  Number($('#txtOrgFloatingPoolCrLcy').val()) != 0.00000 ? Number($('#txtOrgFloatingPoolCrLcy').val()) : 0.00000;
						if($('#txtAdjPoolCode').val() != 'NOPOOL'){
							if(fnValidatePoolCalc(currency,$('#txtCrPoolRate').val()) == false){
								return;
							}
							if(sum1 != 0){
								var calcPooltemp1 =  fnCalculateCorrPool(Number(sum1),Number($('#txtCrPoolRate').val()));
								$('#txtAdjFloatingPoolCrLcy').val((calcPooltemp1 - orgFPool1).toString());
							}else{
								$('#txtAdjFloatingPoolCrLcy').val('0.00000');
							}
						}else{
							$('#txtAdjFloatingPoolCrLcy').val((0-orgFPool1).toString());
						}
				}else{
						if(poolCode != 'NOPOOL' && $('#txtAdjAvgBalanceCrLcy').val() != '' && parseFloat($('#txtAdjAvgBalanceCrLcy').val()) != 0){
							if(fnValidatePoolCalc(currency,$('#txtCrPoolRate').val()) == false){
								return;
							}
							var tempCalcPoolValue1 = fnCalculateCorrPool(Number($('#txtAdjAvgBalanceCrLcy').val()),Number($('#txtCrPoolRate').val()));
							$('#txtAdjFloatingPoolCrLcy').val(tempCalcPoolValue1.toString());  
						}else{
							$('#txtAdjFloatingPoolCrLcy').val('0.00000');
						}
				}
					$('#txtNewFloatingPoolDrLcy').val('0.00000');
					$('#txtNewFloatingPoolCrLcy').val('0.00000');
					$('#txtAdjFloatingPoolCrLcy').val('0.00000');
					$('#txtNewAvgBalanceDrLcy').val('0.00000');
					$('#txtNewAvgBalanceCrLcy').val('0.00000');
					
					fnCalcCorresPoolDR();
					fnCalcCorresPoolCR();
					fnCalcRAC();
			}else{
				showAlert("<message:message code='plGL' javaScriptEscape='true' />", "<message:message code='alertPleaseenteravalidPLGLisnotAssetorLiabilityPLGL' javaScriptEscape='true' />", "error", 'txtAdjPlGl');
				return;
			}
		}
	 }
} 
function fnCalcRAC(){
	if ($('#txtAdjReserveAssetCostLcy').val() == '' || $('#txtOrgReserveAssetCostLcy').val() == ''){
		$('#txtNewReserveAssetCostLcy').val('0.00000');
	}else{
		amount1 = 0;
		amount2 = 0;
		result  = 0;
		amount1 = $('#txtAdjReserveAssetCostLcy').val();
		amount2 = $('#txtOrgReserveAssetCostLcy').val();
		var amount3 = 0.0;
		if($('#txtPendReserveAssetCostLcy').val() != "" &&
		 $('#txtPendReserveAssetCostLcy').val() !=0){
		 	amount3 = $('#txtPendReserveAssetCostLcy').val();
		}
		amount1 = replaceCommaInValue(amount1);
		amount2 = replaceCommaInValue(amount2);
		amount3 = replaceCommaInValue(amount3);		
		result = parseFloat(amount1) + parseFloat(amount2) + parseFloat(amount3);
		$('#txtNewReserveAssetCostLcy').val(result.toFixed(5));
		$('#txtNewReserveAssetCostLcy').val(commaSeparateNumber($('#txtNewReserveAssetCostLcy').val()));
		$('#txtOrgReserveAssetCostLcy').val(parseFloat($('#txtOrgReserveAssetCostLcy').val()).toFixed(5));
		$('#txtOrgReserveAssetCostLcy').val(commaSeparateNumber($('#txtOrgReserveAssetCostLcy').val()));
		var nEopPend = replaceCommaInValue($('#txtPendReserveAssetCostLcy').val());
		nEopPend = parseFloat(nEopPend).toFixed(5);
		$('#txtPendReserveAssetCostLcy').val(commaSeparateNumber(nEopPend));
	}
} 

function getComputedIntBasis(pIntBasis,pNoOfDays,pNumOfDayInYear){
	var	lCompIntBasis = 0.00000;
	if(pIntBasis == 1) /* Actual / Actual Days */
			lCompIntBasis =  Number(( pNoOfDays / pNumOfDayInYear));
	else if(pIntBasis == 2 ) /* Actual / 360 Days */
			lCompIntBasis =  Number(( pNoOfDays / 360 ));
	else if(pIntBasis == 3 ) /* Actual / 365 Days */
		lCompIntBasis =  Number(( pNoOfDays / 365 ));
	else if(pIntBasis == 4 ) /* 30 / 360 Days */
		lCompIntBasis =  Number(( 30 / 360 ));
	else if(pIntBasis == 5 )  /* 30E / 360 Days */
		lCompIntBasis =   1; /* Requested by SD */
	else if(pIntBasis == 6 )  /* 30 / 365  Days */
		lCompIntBasis =   Number(( 30 / 365 ));
	else if(pIntBasis == 7 )  /* Actual / 365.25 Days */
		lCompIntBasis =   Number(( pNoOfDays / 365.25 ));
	else if(pIntBasis == 8 )  /* (Actual+1) / 360 Days */
		lCompIntBasis =   Number(( ( pNoOfDays + 1 ) / 360 ));
	else if(pIntBasis == 9 )  /* (Actual+1) / 365 Days */
		lCompIntBasis =   Number(( ( pNoOfDays + 1 ) / 365 ));
	else if(pIntBasis == 10 )  /* 30 / Actual Days */
		lCompIntBasis =   Number(( 30 / pNumOfDayInYear));
	else if(pIntBasis == 11 )  /* Actual / Nactual Days */
		lCompIntBasis =   1; /* Requested by SD */
	else if(pIntBasis == 12 )  /* Actual / 365-366 Days */
		lCompIntBasis =   1; /* Requested by SD */
	else if(pIntBasis == 13 )  /* 365 / 360 Days */
		lCompIntBasis =   Number(( 365 / 360 ));
	else if(pIntBasis == 8888 )  /* Requested by SD */
		lCompIntBasis =   Number(( (pNoOfDays) / (360) ));
	else if(pIntBasis == 9999 ) /* Requested by SD */
		lCompIntBasis =   Number(( (pNoOfDays) / (360) ));
	else 
		return 0.00000;
		
	return lCompIntBasis;		
}
function fnCalcCorresPoolDR(){
	if ($('#txtAdjCorresPoolDrLcy').val() == '' || $('#txtOrgCorresPoolDrLcy').val() == ''){
		$('#txtNewCorresPoolDrLcy').val('0.00000');
	}else{
		amount1 = 0;
		amount2 = 0;
		result  = 0;
		amount1 = $('#txtAdjCorresPoolDrLcy').val();
		amount2 = $('#txtOrgCorresPoolDrLcy').val();
		var amount3 = 0.00000;
		if($('#txtPendCorresPoolDrLcy').val() != '' &&
		 Number($('#txtPendCorresPoolDrLcy').val()) !=0 ){
		 	amount3 = $('#txtPendCorresPoolDrLcy').val();
		}
		amount1 = replaceCommaInValue(amount1);
		amount2 = replaceCommaInValue(amount2);
		amount3 = replaceCommaInValue(amount3);
		result = parseFloat(amount1) + parseFloat(amount2) + parseFloat(amount3);
		$('#txtNewCorresPoolDrLcy').val(result.toFixed(5));
		$('#txtNewCorresPoolDrLcy').val(commaSeparateNumber($('#txtNewCorresPoolDrLcy').val()));
		$('#txtOrgCorresPoolDrLcy').val(parseFloat($('#txtOrgCorresPoolDrLcy').val()).toFixed(5));
		$('#txtOrgCorresPoolDrLcy').val(commaSeparateNumber($('#txtOrgCorresPoolDrLcy').val()));
		var nEopPend = replaceCommaInValue($('#txtPendCorresPoolDrLcy').val());
		nEopPend = parseFloat(nEopPend).toFixed(5);
		$('#txtPendCorresPoolDrLcy').val(commaSeparateNumber(nEopPend));
	}
}
function fnCalcCorresPoolCR(){
	if ($('#txtAdjCorresPoolCrLcy').val() == '' || $('#txtOrgCorresPoolCrLcy').val() == ''){
		$('#txtNewCorresPoolCrLcy').val('0.00000');
	}else{
		amount1 = 0;
		amount2 = 0;
		result  = 0;
		amount1 = $('#txtAdjCorresPoolCrLcy').val();
		amount2 = $('#txtOrgCorresPoolCrLcy').val();
		var amount3 = 0.00000;
		if($('#txtPendCorresPoolCrLcy').val() != '' &&
		 Number($('#txtPendCorresPoolCrLcy').val()) !=0 ){
		 	amount3 = $('#txtPendCorresPoolCrLcy').val();
		}
		amount1 = replaceCommaInValue(amount1);
		amount2 = replaceCommaInValue(amount2);
		amount3 = replaceCommaInValue(amount3);		
		result = parseFloat(amount1) + parseFloat(amount2) + parseFloat(amount3);
		$('#txtNewCorresPoolCrLcy').val(result.toFixed(5));
		$('#txtNewCorresPoolCrLcy').val(commaSeparateNumber($('#txtNewCorresPoolCrLcy').val()));
		$('#txtOrgCorresPoolCrLcy').val(parseFloat($('#txtOrgCorresPoolCrLcy').val()).toFixed(5));
		$('#txtOrgCorresPoolCrLcy').val(commaSeparateNumber($('#txtOrgCorresPoolCrLcy').val()));
		var nEopPend = replaceCommaInValue($('#txtPendCorresPoolCrLcy').val());
		nEopPend = parseFloat(nEopPend).toFixed(5);
		$('#txtPendCorresPoolCrLcy').val(commaSeparateNumber(nEopPend));
	}
}
function fnCalcFlootPoolDR(){
	if ($('#txtAdjFloatingPoolDrLcy').val() == '' || $('#txtOrgFloatingPoolDrLcy').val() == ''){
		$('#txtNewFloatingPoolDrLcy').val('0.00000');
	}else{
		amount1 = 0.00000;
		amount2 = 0.00000;
		result  = 0.00000;
		amount1 = $('#txtAdjFloatingPoolDrLcy').val();
		amount2 = $('#txtOrgFloatingPoolDrLcy').val();
		var amount3 = 0.00000;
		if($('#txtPendFloatingPoolDrLcy').val() != '' && $('#txtPendFloatingPoolDrLcy').val() !=0){
		 	amount3 = $('#txtPendFloatingPoolDrLcy').val();
		}
		amount1 = replaceCommaInValue(amount1);
		amount2 = replaceCommaInValue(amount2);
		amount3 = replaceCommaInValue(amount3);
		result = parseFloat(amount1) + parseFloat(amount2) + parseFloat(amount3);
		$('#txtNewFloatingPoolDrLcy').val(result.toFixed(5));
		$('#txtNewFloatingPoolDrLcy').val(commaSeparateNumber($('#txtNewFloatingPoolDrLcy').val()));
		$('#txtOrgFloatingPoolDrLcy').val(parseFloat($('#txtOrgFloatingPoolDrLcy').val()).toFixed(5));
		$('#txtOrgFloatingPoolDrLcy').val(commaSeparateNumber($('#txtOrgFloatingPoolDrLcy').val()));
		var nEopPend = replaceCommaInValue($('#txtPendFloatingPoolDrLcy').val());
		nEopPend = parseFloat(nEopPend).toFixed(5);
		$('#txtPendFloatingPoolDrLcy').val(commaSeparateNumber(nEopPend));
	}
}
function fnCalcFlootPoolCR(){
	if ($('#txtAdjFloatingPoolCrLcy').val() == '' || $('#txtOrgFloatingPoolCrLcy').val() == ''){
		$('#txtNewFloatingPoolCrLcy').val('0.00000');
	}else{
		amount1 = 0.00000;
		amount2 = 0.00000;
		result  = 0.00000;
		amount1 = $('#txtAdjFloatingPoolCrLcy').val();
		amount2 = $('#txtOrgFloatingPoolCrLcy').val();
		var amount3 = 0.00000;
		if($('#txtPendFloatingPoolCrLcy').val() != '' &&
		 $('#txtPendFloatingPoolCrLcy').val() !=0){
		 	amount3 = $('#txtPendFloatingPoolCrLcy').val();
		}
		amount1 = replaceCommaInValue(amount1);
		amount2 = replaceCommaInValue(amount2);
		amount3 = replaceCommaInValue(amount3);
		result = parseFloat(amount1) + parseFloat(amount2) + parseFloat(amount3);
		$('#txtNewFloatingPoolCrLcy').val(result.toFixed(5));
		$('#txtNewFloatingPoolCrLcy').val(commaSeparateNumber($('#txtNewFloatingPoolCrLcy').val()));
		$('#txtOrgFloatingPoolCrLcy').val(parseFloat($('#txtOrgFloatingPoolCrLcy').val()).toFixed(5));
		$('#txtOrgFloatingPoolCrLcy').val(commaSeparateNumber($('#txtOrgFloatingPoolCrLcy').val()));
		var nEopPend = replaceCommaInValue($('#txtPendFloatingPoolCrLcy').val());
		nEopPend = parseFloat(nEopPend).toFixed(5);
		$('#txtPendFloatingPoolCrLcy').val(commaSeparateNumber(nEopPend));
	}
}
function fnValidatePoolCalc(currency,rate){
	var dbIntrestBasis = '0.00000';
	if(rate == ''){
		showAlert("<message:message code='rate' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalidRate' javaScriptEscape='true' />", "error", 'txtCalcPoolRate');
		return false;
	}
	getDBIntBasis(currency);
	if(isdbIntBasis == false){
		return false;
	}
	dbIntrestBasis = $('#txtInterestBasis').val();
	if(dbIntrestBasis == ''){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertInterestBasisnotsetforCurrency' javaScriptEscape='true' />", "error", '');
		return false;
	}
	return true;
}
function fnCalcAvgBalforValDate(valueDate){
	var amountAdj = 0.00000;
	var resAmt = 0.00000;
	amountAdj = $('#txtAdjEopBalanceLcy').val();
	var repDate = parseInt($('#txtPeriodControlsReporingDate').val().substring(0,2));
	var noDaysInMonth = parseInt($('#txtPeriodContrNoOfDaysInMonth').val());
	var valDate = parseInt(valueDate.substring(0,2));
	var diffDays = repDate - valDate;
	resAmt = (amountAdj * (diffDays+1))/noDaysInMonth; 
	return resAmt;
}
function fnCalculateCorrPool(avgLcy,rate){
	var dbInterestBasis;
	var interesrBasis= 0.00000;
	var result=0.00;
	dbInterestBasis = Number($('#txtInterestBasis').val());
	interesrBasis = getComputedIntBasis(dbInterestBasis,parseInt($('#txtPeriodContrNoOfDaysInMonth').val()), parseInt($('#txtPeriodContrNoOfDaysInYear').val()));
	result =  (avgLcy * rate * interesrBasis)/100;
	return result;
}
function fnCalculateRAC(avgLcy,rate){
	var dbInterestBasis;
	var interesrBasis= 0.00000;
	var result=0.00000;
	dbInterestBasis = Number($('#txtInterestBasis').val());
	interesrBasis = getComputedIntBasis(dbInterestBasis,parseInt($('#txtPeriodContrNoOfDaysInMonth').val()),parseInt($('#txtPeriodContrNoOfDaysInYear').val()));
	result=  (avgLcy * rate * -1 * interesrBasis)/100;
	return result;
}
function commaSeparateNumber(nStr){
	/* if(val!='undefined' && val!=undefined && val!=null){
	    while (/(\d+)(\d{3})/.test(val.toString())){
	      val = val.toString().replace(/(\d+)(\d{3})/, '$1'+','+'$2');
	    }
	}
    return val; */
    nStr += '';
	x = nStr.split('.');
	x1 = x[0];
	x2 = x.length > 1 ? '.' + x[1] : '';
	var rgx = /(\d+)(\d{3})/;
	while (rgx.test(x1)) {
		x1 = x1.replace(rgx, '$1' + ',' + '$2');
	}
	return x1 + x2;
    
}
function getDBIntBasis(currency){
	var queryString='';
	$('#txtCurrenciesTmp').val(currency);
	queryString = $("#frmFinAdjPostings").serialize();
	document.getElementById('dialog2').style.display='block';
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
	// $('.dialog2').html('<img class="ajax-loader" src="images/loading.png"/>');
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dbIntBasis.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 async:false,
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#dialog2').html(output);
 				 	}else{
 			 		 $('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 	}); 
}
function getBSGLReserveCode(bsGl,country,leBook){
	var queryString='';
	$('#txtBsglTmp').val(bsGl);
	queryString = $("#frmFinAdjPostings").serialize();
	document.getElementById('dialog2').style.display='block';
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
	$('.dialog2').html('<img class="ajax-loader" src="images/loading.png"/>');
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'bsglReserveCode.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 async:false,
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
  				 	 $('#dialog2').html(output);
  					tabs = new Ext.TabPanel({
  				        renderTo: 'tabs1',
  				        width:'100%',
  				        activeTab: 0,
  				        margin:'10 0 0 10',
  				        frame:true,
  				        defaults:{autoHeight: true},
  				        items:[
  				            {contentEl:'detailsFunction', title: '<message:message code="details"/>',id:'tab1'},
  				            {contentEl:'balanceFunction', title: '<message:message code="balances"/>',id:'tab2'},
  				        ]
  				    });
 			      }else{
 			 		 $('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 	}); 
 	 	
}
function getDrCRPoolRate(country,leBook,year,month,currency,poolCode){
	var queryString='';
	$('#txtCurrenciesTmp').val(currency);
	$('#txtPoolCodeTmp').val(poolCode);
	$('#txtPoolCodeYear').val(year);
	$('#txtPoolCodeMonth').val(month);
	queryString = $("#frmFinAdjPostings").serialize();
	document.getElementById('dialog2').style.display='block';
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
	 $('.dialog2').html('<img class="ajax-loader" src="images/loading.png"/>');
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'drCrPoolRate.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 async:false,
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#dialog2').html(output);
 			      }else{
 			 		 $('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 	}); 
}
function getBSGLDrCRPoolRate(country,leBook,year,month,currency,poolCode){
	var queryString='';
	$('#txtCurrenciesTmp').val(currency);
	$('#txtPoolCodeTmp').val(poolCode);
	$('#txtPoolCodeYear').val(year);
	$('#txtPoolCodeMonth').val(month);
	queryString = $("#frmFinAdjPostings").serialize();
	document.getElementById('dialog2').style.display='block';
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
	 $('.dialog2').html('<img class="ajax-loader" src="images/loading.png"/>');
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'bsglDrCrPoolRate.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 async:false,
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#dialog2').html(output);
 			      }else{
 			 		 $('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 	});  
}
function fnSearch(){
		var queryString='';
		queryString=queryString+'yearMonth='+document.getElementById('txtYearMonth').value;
		queryString=queryString+'&country='+document.getElementById('txtCountry').value;
		queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
		queryString=queryString+'&adjSource='+document.getElementById('lstAdjSourcePosting').value;
		queryString=queryString+'&adjReference='+document.getElementById('txtAdjReference').value;
		queryString=queryString+'&adjId='+document.getElementById('txtAdjId').value;
		if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finAdjPostingsSearch.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
		 		document.getElementById('dialog1Pop').style.display='none';
				document.getElementById('fadecontentdialog1Pop').style.display='none';
	    		 showProgressBar();
	 	  }, complete: function (){
	          	hideProgressBar();
	          	document.getElementById('dialog1Pop').style.display='block';
	    		document.getElementById('fadecontentdialog1Pop').style.display='block';
	    		var innerHeight=$('#innerDiv').height();
	    		var innerTabHeight=$('#frmFinAdjPostingsSearch > #tableID').height()+70;
	    		var actulH =innerHeight-innerTabHeight+"px";
	    		if( (actulH=="0px") || (innerHeight<=innerTabHeight) || (actulH<="80px")){
	    			actulH="auto";
	    		}
	    		buildScheduleDetailsDataT= $('#frmFinAdjPostingsSearch > #gridtableID').dataTable( {
					"scrollY":""+actulH+"",
		    		"paging": false,
		    		"searching": false,
		    		"info": false,
		    		"ordering": false,
		    		"destroy": false,
		    		"bAutoWidth": false,
		    		"sScrollX": "170%",
		    	    "sScrollXInner": "190%",
		            "columns": [
		                      { width: "1%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "4%" },
		                      { width: "4%" },
		                      { width: "8%" },
		                      { width: "4%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" }
		                  ]
		    	     });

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
	 			   $('#dialog2').append('<div id="commonOverlay"></div>');
	 			   
		  },
		 	  success: function(output) {
				 	 if(output!="" && output!="0"){
				 		 $('#dialog1Pop').html(output);
				      }else{
				 		 $('#dialog1Pop').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
				      }
	 			}
		  });
}
function fnValidateValueDate(){
	if($('#txtValueDate').val() == ""){
		return true;
	}
	if($('#txtPeriodControlsReporingDate').val() == ""){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertReportingDatenotsetyearmonthPeriodControls' javaScriptEscape='true' />", "error", '');
		return false;
	}
	var str1 = $('#txtPeriodControlsReporingDate').val();
	var str2 = $('#txtValueDate').val();
	var dt1 = parseInt(str1.substring(0,2),10);
	var mon1 = parseInt(str1.substring(3,5),10);
	var yr1 = parseInt(str1.substring(6,10),10);
	var dt2 = parseInt(str2.substring(0,2),10);
	var mon2 = parseInt(str2.substring(3,5),10);
	var yr2 = parseInt(str2.substring(6,10),10);

	var date1 = new Date(yr1, mon1, dt1);
	var date2 = new Date(yr2, mon2, dt2);
	if(date2 > date1){
		showAlert("<message:message code='valueDate' javaScriptEscape='true' />", "<message:message code='alertValuedateshouldnotgreaterthanPeriodControlReportingDate' javaScriptEscape='true' />", "error", 'txtValueDate');
		return false;
	}
	if(mon2 != mon1 || yr1 != yr2 || dt2 > dt1){
		showAlert("<message:message code='valueDate' javaScriptEscape='true' />", "<message:message code='alertValuedateshouldfromofmonthPeriodControlReportingDateFirst' javaScriptEscape='true' />", "error", 'txtValueDate');
		return false;
	}
	return true;
}
function fnBlock(){
	$('#dialog2').append('<div id="uniqueOverlay"></div>');
	if ($('body > #commonOverlayBody')) {
		$('body > #commonOverlayBody').remove();
	}
	$('body').append('<div id="commonOverlayBody"></div>');
}
function fnInsert(action){
	$('#txtCurrentAction').val(action);
	if($('#txtCurrentAction').val()!='Update'){
		if(action!='InsertSave'){
			$("#txtSequenceFm").attr("value","0");
			$("#txtSequenceFa").attr("value","");
		}
		$("#bfrInsert").attr("hidden","hidden");
		$("#bfrInsert").css('display','none');
		if(document.getElementById('txtTotalRowsAft').value <= 1){
			$("#aftInsert").removeAttr('hidden');
			$("#aftInsert").css('display','block');
		}
	}
	$('#txtValueDate').css('background-color','white');
	$('#txtValueDate').datepick();
	$("#lstReversalPosting").removeAttr('disabled');
	$('#lstReversalPosting').trigger("liszt:updated");
	$("#lstCalcPool").removeAttr('disabled');
	$('#lstCalcPool').trigger("liszt:updated");
	$("#txtAssociatedGl").removeAttr('readonly');
	$('#txtImgAssociatedGl').css('cursor','pointer');
	$("#txtImgAssociatedGl").attr("onclick","fnBlock();fnGlCodes('txtAssociatedGl','','txtCountry','txtLeBook','<message:message code='associatedGL' />')");
	$("#txtAdjContractId").removeAttr('readonly');
	$("#txtAdjCustomerId").removeAttr('readonly');
	$("#txtAdjImgCustomerId").attr("onclick","fnBlock();fnCustomers('txtAdjCustomerId','','txtCountry','txtLeBook','<message:message code='customerId' />')");
	$("#txtAdjCustomerIdMgt").removeAttr('readonly');
	$("#txtAdjImgCustomerIdMgt").attr("onclick","fnBlock();fnCustomers('txtAdjCustomerIdMgt','','txtCountry','txtLeBook','<message:message code='customerIdMgt' />')");
	$("#txtAdjOfficeAccount").removeAttr('readonly');
	$("#txtAdjBsGl").removeAttr('readonly');
	$("#txtAdjImgBsGl").attr("onclick","fnBlock();fnGlCodes('txtAdjBsGl','','txtCountry','txtLeBook','<message:message code='bsGL' />')");
	$("#txtAdjPlGl").removeAttr('readonly');
	$("#txtAdjImgPlGl").attr("onclick","fnBlock();fnGlCodes('txtAdjPlGl','','txtCountry','txtLeBook','<message:message code='plGL' />')");
	$("#txtAdjGlEnrichId").removeAttr('readonly');
	$("#txtAdjImgGlEnrichId").attr("onclick","fnBlock();fnGlEnrichId('txtAdjGlEnrichId','','<message:message code='glEnrichId' />')");
	$("#txtAdjPoolCode").removeAttr('readonly');
	$("#txtAdjImgPoolCode").attr("onclick","fnBlock();fnPoolCodes('txtAdjPoolCode','','txtCountry','txtLeBook','<message:message code='poolCodes' />')");
	$("#lstAdjVisionSbu").removeAttr('disabled');
	$('#lstAdjVisionSbu').trigger("liszt:updated");
	$("#txtAdjVisionOuc").removeAttr('readonly');
	$("#txtAdjImgVisionOuc").attr("onclick","fnBlock();fnVisionOuc('txtAdjVisionOuc','','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')");
	$("#txtAdjOriginalOuc").removeAttr('readonly');
	$("#txtAdjImgOriginalOuc").attr("onclick","fnBlock();fnVisionOucLocal('txtAdjOriginalOuc','','txtCountry','txtLeBook','<message:message code='originalOUC' />')");
	$("#txtAdjAccountOfficer").removeAttr('readonly');
	$("#txtAdjImgAccountOfficer").attr("onclick","fnBlock();fnAccountOfficer('txtAdjAccountOfficer', '', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')");
	$("#txtAdjCostCenter").removeAttr('readonly');
	$("#txtAdjImgCostCenter").attr("onclick","fnBlock();fnCostCenter('txtAdjCostCenter', '', '<message:message code='costCenter' />')");
	if($('#txtCurrentAction').val()!='Update' && $('#txtCurrentAction').val()!='Search' && $('#txtCurrentAction').val()!='Retrieve'){
		$("#txtAdjCurrency").removeAttr('readonly');
		$("#txtAdjImgCurrency").attr("onclick","fnBlock();fnCurrency('txtAdjCurrency','','<message:message code='currency' />')");
	}
	$("#txtAdjMisCurrency").removeAttr('readonly');
	$("#txtAdjImgMisCurrency").attr("onclick","fnBlock();fnCurrency('txtAdjMisCurrency','','<message:message code='misCurrency' />')");
	$("#lstAdjAccrualStatus").removeAttr('disabled');
	$('#lstAdjAccrualStatus').trigger("liszt:updated");
	$("#txtAdjCreditLine").removeAttr('readonly');
	$("#lstAdjSourceId").removeAttr('disabled');
	$('#lstAdjSourceId').trigger("liszt:updated");
	$("#lstAdjRecordType").removeAttr('disabled');
	$('#lstAdjRecordType').trigger("liszt:updated");
	$("#txtAdjFinancialAttribute1").removeAttr('readonly');
	$("#txtAdjFinancialAttribute2").removeAttr('readonly');
	$("#txtAdjFinancialAttribute3").removeAttr('readonly');
	
	$("#txtAdjEopBalanceLcy").removeAttr('readonly');
	$("#txtAdjProfitLossLcy").removeAttr('readonly');
	$("#txtAdjAvgBalanceDrLcy").removeAttr('readonly');
	$("#txtAdjAvgBalanceCrLcy").removeAttr('readonly');
	$("#txtAdjFloatingPoolDrLcy").removeAttr('readonly');
	$("#txtAdjFloatingPoolCrLcy").removeAttr('readonly');
	$("#txtAdjCorresPoolDrLcy").removeAttr('readonly');
	$("#txtAdjCorresPoolCrLcy").removeAttr('readonly');
	$("#txtAdjReserveAssetCostLcy").removeAttr('readonly');
		
	if($('#txtValueDate').val() != '' && $('#txtValueDate').val() != null && $('#txtValueDate').val() != 'null'){
		fnDisableValueDatesFields();
	}
}
function fnDisableValueDatesFields(){
	if($('#txtActionType').val()!="Clear"){
		if($('#txtValueDate').val() != '' && $('#txtValueDate').val() != null && $('#txtValueDate').val() != 'null'){
			$('#txtAdjAvgBalanceDrLcy').val('0.00000');
			$('#txtAdjAvgBalanceCrLcy').val('0.00000');
			$('#txtAdjReserveAssetCostLcy').val('0.00000');
			$('#txtAdjReserveAssetCostLcy').attr('readonly','readonly');
			$('#txtAdjAvgBalanceDrLcy').attr('readonly','readonly');
			$('#txtAdjAvgBalanceCrLcy').attr('readonly','readonly');
			$('#txtAdjReserveAssetCostLcy').attr('readonly','readonly');
			$("#txtAdjAvgBalanceDrLcy").css('background-color','#EEE6CD');
			$("#txtAdjAvgBalanceCrLcy").css('background-color','#EEE6CD');
			$("#txtAdjReserveAssetCostLcy").css('background-color','#EEE6CD');
			$("#txtAdjFloatingPoolCrLcy").css('background-color','#EEE6CD');
			$("#txtAdjFloatingPoolDrLcy").css('background-color','#EEE6CD');
			$("#txtAdjCorresPoolDrLcy").css('background-color','#EEE6CD');
			$("#txtAdjCorresPoolCrLcy").css('background-color','#EEE6CD');
			$('#txtAdjFloatingPoolCrLcy').attr('readonly','readonly');
			$('#txtAdjFloatingPoolDrLcy').attr('readonly','readonly');
			$('#txtAdjCorresPoolDrLcy').attr('readonly','readonly');
			$('#txtAdjCorresPoolCrLcy').attr('readonly','readonly');
		}else{
			$('#txtAdjAvgBalanceDrLcy').attr('readonly','readonly');
			$('#txtAdjAvgBalanceCrLcy').attr('readonly','readonly');
			$('#txtAdjReserveAssetCostLcy').attr('readonly','readonly');
			$("#txtAdjAvgBalanceDrLcy").css('background-color','white');
			$("#txtAdjAvgBalanceDrLcy").removeAttr('readonly');
			$("#txtAdjAvgBalanceCrLcy").css('background-color','white');
			$("#txtAdjAvgBalanceCrLcy").removeAttr('readonly');
			$("#txtAdjReserveAssetCostLcy").css('background-color','white');
			$("#txtAdjReserveAssetCostLcy").removeAttr('readonly');
			if($('#lstCalcPool').val() == "N"){
				$("#txtAdjFloatingPoolCrLcy").css('background-color','white');
				$("#txtAdjFloatingPoolCrLcy").removeAttr('readonly');
				$("#txtAdjFloatingPoolDrLcy").css('background-color','white');
				$("#txtAdjFloatingPoolDrLcy").removeAttr('readonly');
				$("#txtAdjCorresPoolDrLcy").css('background-color','white');
				$("#txtAdjCorresPoolDrLcy").removeAttr('readonly');
				$("#txtAdjCorresPoolCrLcy").css('background-color','white');
				$("#txtAdjCorresPoolCrLcy").removeAttr('readonly');
				$('#txtAdjFloatingPoolCrLcy').attr('readonly','readonly');
				$('#txtAdjFloatingPoolDrLcy').attr('readonly','readonly');
				$('#txtAdjCorresPoolDrLcy').attr('readonly','readonly');
				$('#txtAdjCorresPoolCrLcy').attr('readonly','readonly');
			}
			if($('#lstCalcPool').val() == "C"){
				$("#txtAdjFloatingPoolCrLcy").css('background-color','white');
				$("#txtAdjFloatingPoolCrLcy").attr('readonly','readonly');
				$("#txtAdjFloatingPoolDrLcy").css('background-color','white');
				$("#txtAdjFloatingPoolDrLcy").attr('readonly','readonly');
			}
			if($('#lstCalcPool').val() == "F"){
				$("#txtAdjCorresPoolCrLcy").css('background-color','white');
				$("#txtAdjCorresPoolCrLcy").attr('readonly','readonly');
				$("#txtAdjCorresPoolDrLcy").css('background-color','white');
				$("#txtAdjCorresPoolDrLcy").attr('readonly','readonly');
			}
		}
		if($('#txtActionType').val() != 'SaveDate')
		fnCaculateNewBalance("ALL");
	}
}
function fnRetrive(){
		var queryString='';
		queryString=queryString+'yearMonth='+document.getElementById('txtYearMonth').value;
		queryString=queryString+'&country='+document.getElementById('txtCountry').value;
		queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
		queryString=queryString+'&adjSource='+document.getElementById('lstAdjSourcePosting').value;
		queryString=queryString+'&adjReference='+document.getElementById('txtAdjReference').value;
		queryString=queryString+'&adjId='+document.getElementById('txtAdjId').value;
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finAdjPostingsRetrieve.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
			 		document.getElementById('dialog1Pop').style.display='none';
					document.getElementById('fadecontentdialog1Pop').style.display='none';
		    		showProgressBar();
		 	  }, complete: function (){
		          	hideProgressBar();
		          	document.getElementById('dialog1Pop').style.display='block';
		    		document.getElementById('fadecontentdialog1Pop').style.display='block';
		    		var innerHeight=$('#innerDiv').height();
		    		var innerTabHeight=$('#frmFinAdjPostingsRetrive > #tableID').height()+105;
		    		var actulH =innerHeight-innerTabHeight+"px";
		    		if( (actulH=="0px") || (innerHeight<=innerTabHeight) || (actulH<="80px")){
		    	        actulH="auto";
		    	       }
		    		buildScheduleDetailsDataT= $('#frmFinAdjPostingsRetrive > #gridtableID').dataTable( {
						"scrollY":""+actulH+"",
			   			"paging": false,
			    		"searching": false,
			    		"info": false,
			    		"ordering": false,
			    		"destroy": false,
			    		"bAutoWidth": false,
			    		"sScrollX": "170%",
			    	    "sScrollXInner": "195%",
			            "columns": [
			                  { width: "2%" },
		                      { width: "6%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "4%" },
		                      { width: "4%" },
		                      { width: "4%" },
		                      { width: "6%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "8%" },
		                      { width: "15%" }
		                  ]
		    	     });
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
	    		 	buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
	 				var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
		 			$('#dialog2').append('<div id="commonOverlay"></div>');
		 				
			  },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
			 		  $('#dialog1Pop').html(output);
			      }else{
			 		  $('#dialog1Pop').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
		 	  }
		  });
}
function fnDeleteRecord(){
	if(!fnValidate())
	return;
	$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordwillbedeletedPermanently' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmDelete();
			        }
			    }
	});
	
}
function fnConfirmDelete(){
	var queryString;
	queryString = $("#frmFinAdjPostings").serialize();
	if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'deletePostingsRecord.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
	       		 showProgressBar();
	    	 	}, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('dialog2').style.display='block';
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
				 		 $('#dialog2').html(output);
				      }else{
				 		 $('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
				      }
	 			}
	});
}
function fnValidate(){
	if(updateRestriction == "Y"){
		if($('#txtCountry').val() != $('#txtDefaultCountry').val()){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertMaintenanceAllowedOnlyForTheCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
		}
	}
	if(($('#txtYearMonth').val()) > ($('#txtCurrentYearMonth').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertFutureMonthsPostingsarenotallowed' javaScriptEscape='true' />", "error", 'txtYearMonth');
		return false;
	}
	if($('#lstAdjSourcePosting').val() != 'DC'){
		showAlert("<message:message code='adjustmentSource' javaScriptEscape='true' />", "<message:message code='selectedAdjSourceisnotvalidforthisoperation' javaScriptEscape='true' />", "error", 'lstAdjSourcePosting');
		return false;	
	}
	if(validatePostingFields() == false)
		return false;
	
	if(validateAmounts() == false)
		return false;
	
	return true;		
}
 function validatePostingFields(){
	if($('#txtAdjPlGl').val() == "0"){
		showAlert("<message:message code='plGL' javaScriptEscape='true' />", "<message:message code='alertZeroisnotallowedforPLGL' javaScriptEscape='true' />", "error", 'lstAdjSourcePosting');
		return false;
	}
	if($('#txtAssociatedGl').val() != ''){
		if($('#txtSequenceFm').val() !='' && $('#txtSequenceFm').val() !='0'){
			showAlert("<message:message code='associatedGL' javaScriptEscape='true' />", "<message:message code='alertRFI/IENCGLisnotallowedforFinancialMonthlyRecords' javaScriptEscape='true' />", "error", 'txtAssociatedGl');
			return false
		}else if($('#txtInterestRate').val() == ''){
			showAlert("<message:message code='interestRate' javaScriptEscape='true' />", "<message:message code='alertAssociated(RFI/IENC)GLisentered.InterestRateismandatory' javaScriptEscape='true' />", "error", 'txtInterestRate');
			return false
		}
	}
	if ($('#txtInterestRate').val() != "" && ($('#txtSequenceFm').val() != "" && $('#txtSequenceFm').val() != "0")){
		showAlert("<message:message code='interestRate' javaScriptEscape='true' />", "<message:message code='alertAssociated(RFI/IENC)GLisnotallowedforFinancialMonthlyRecords' javaScriptEscape='true' />", "error", 'txtInterestRate');
		return false;
	}
	if(stringHasValue($('#txtInterestRate').val())){
		if(!stringHasValue($('#txtAssociatedGl').val())){
			showAlert("<message:message code='associatedGL' javaScriptEscape='true' />", "<message:message code='alertInterestRateisentered.Associated(RFI/IENC)GLismandatory' javaScriptEscape='true' />", "error", 'txtAssociatedGl');
			return false;
		}	 
	}
	if($('#txtValueDate').val() != ''){
		if($('#lstCalcPool').val() == '-1'){
			showAlert("<message:message code='calcPool' javaScriptEscape='true' />", "<message:message code='alertValuedateisenteredCalcPoolismandatory' javaScriptEscape='true' />", "error", 'lstCalcPool');
			return false;
		}
	 }
	 if($('#txtCalcPoolRate').val() != ''){
	 	if($('#lstCalcPool').val() != 'C'){
	 		showAlert("<message:message code='calcPool' javaScriptEscape='true' />", "<message:message code='alertRateisallowedonlyforCorrespondingPool' javaScriptEscape='true' />", "error", 'lstCalcPool');
			return false;
	 	}
	 }
	if($('#lstCalcPool').val() != 'C'){
		if($('#txtCalcPoolRate').val() != ''){
			showAlert("<message:message code='calcPool' javaScriptEscape='true' />", "<message:message code='alertRateisallowedonlyforCorrespondingPool' javaScriptEscape='true' />", "error", 'lstCalcPool');
			return false;
		}
	}
	return true;
}
function validateAmounts(){
	if($('#txtAdjAvgBalanceDrLcy').val() != '' && parseFloat($('#txtAdjAvgBalanceDrLcy').val()) != 0 &&
		($('#txtAdjAvgBalanceCrLcy').val() != '' && parseFloat($('#txtAdjAvgBalanceCrLcy').val()) != 0)){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtomaintainbothCreditandDebitAmount' javaScriptEscape='true' />", "error", 'txtAdjAvgBalanceDrLcy');
		return false;
	}
	if($('#txtAdjFloatingPoolDrLcy').val() != '' && parseFloat($('#txtAdjFloatingPoolDrLcy').val()) != 0 &&
		($('#txtAdjFloatingPoolCrLcy').val() != '' && parseFloat($('#txtAdjFloatingPoolCrLcy').val()) != 0)){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtomaintainbothCreditandDebitAmount' javaScriptEscape='true' />", "error", 'txtAdjFloatingPoolDrLcy');
		return false;
	}
	if($('#txtAdjCorresPoolDrLcy').val() != '' && parseFloat($('#txtAdjCorresPoolDrLcy').val()) != 0 &&
		($('#txtAdjCorresPoolCrLcy').val() != '' && parseFloat($('#txtAdjCorresPoolCrLcy').val()) != 0)){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtomaintainbothCreditandDebitAmount' javaScriptEscape='true' />", "error", 'txtAdjCorresPoolDrLcy');
		return false;
	}
	if(($('#lstCalcPool').val() == 'C' && (($('txtAdjFloatingPoolDrLcy').val() != '' && $('#txtAdjFloatingPoolDrLcy').val() != 0) ||
	($('#txtAdjFloatingPoolCrLcy').val() != '' && $('#txtAdjFloatingPoolCrLcy').val() != 0))) 
	||
	($('#lstCalcPool').val() == 'C' && (($('txtAdjCorresPoolDrLcy').val() != '' && $('#txtAdjCorresPoolDrLcy').val() != 0) ||
	($('#txtAdjCorresPoolCrLcy').val() != '' && $('#txtAdjCorresPoolCrLcy').val() != 0)))
	||
	(($('#txtAdjFloatingPoolDrLcy').val() != '' && $('#txtAdjFloatingPoolDrLcy').val() != 0) &&
	($('#txtAdjCorresPoolDrLcy').val() != '' && $('#txtAdjCorresPoolDrLcy').val() != 0))
	||
	(($('#txtAdjFloatingPoolCrLcy').val() != '' && $('#txtAdjFloatingPoolCrLcy').val() != 0) &&
	($('#txtAdjCorresPoolCrLcy').val() != '' && $('#txtAdjCorresPoolCrLcy').val() != 0))
	)
	/* {
	$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDuplicationofFloationData' javaScriptEscape='true' /> "+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	if(alertListenerValidation()==true){
			        		return true;
			        	}
			        }
			    }
			});
	return false;		
	} */
	return true; 
}
function fnErrorRecord(){
	var queryString='';
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	var adjReference = document.getElementById('txtAdjReference').value;
	var adjSource = document.getElementById('lstAdjSourcePosting').value;
	var yearMonth = document.getElementById('txtYearMonth').value;
	
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&yearMonth='+yearMonth;
	queryString=queryString+'&adjReference='+adjReference;
	queryString=queryString+'&adjSource='+adjSource;
	
    if(ajx_req1){
 	  	ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finAdjHeaderValidationErrors.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
 		 		document.getElementById('lightcontentreview').style.display='none';
 		 	 	document.getElementById('fadecontentreview').style.display='none';
 		 		document.getElementById('lightcontent').style.display='none';
 		 	 	document.getElementById('fadecontent').style.display='none';
   		        showProgressBar();
	 	 	 },complete: function (){
		        hideProgressBar();
		        document.getElementById('lightcontentSelection').style.display='block';
		        document.getElementById('fadecontentSelection').style.display='block';
		        $('#lightcontentSelection').css('left','24%');
		        $('#lightcontentSelection').css('width','42%');
	 	 	 },success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentSelection').html(output);
 			      }else{
 			 		 $('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}
function alertListenerValidation(){
	if($('#txtValueDate').val() != ''){
	 var intAmountExist = 0; 
		if($('#txtAdjAvgBalanceDrLcy').val() != '' && $('#txtAdjAvgBalanceDrLcy').val() != 0){
			intAmountExist = 1;
			$('#txtAdjAvgBalanceDrLcy').val('0.00000');
		}
		if($('#txtAdjAvgBalanceCrLcy').val() != '' && $('#txtAdjAvgBalanceCrLcy').val() != 0){
			intAmountExist = 1;
			$('#txtAdjAvgBalanceCrLcy').val('0.00000');
		}
		if($('#txtAdjFloatingPoolDrLcy').val() != '' && $('#txtAdjFloatingPoolDrLcy').val() != 0){
			intAmountExist = 1;
			$('#txtAdjFloatingPoolDrLcy').val('0.00000');
		}
		if($('#txtAdjFloatingPoolCrLcy').val() != '' && $('#txtAdjFloatingPoolCrLcy').val() != 0){
			intAmountExist = 1;
			$('#txtAdjFloatingPoolCrLcy').val('0.00000');
		}
		if($('#txtAdjCorresPoolDrLcy').val() != '' && $('#txtAdjCorresPoolDrLcy').val() != 0){
			intAmountExist = 1;
			$('#txtAdjCorresPoolDrLcy').val('0.00000');
		}
		if($('#txtAdjCorresPoolCrLcy').val() != '' && $('#txtAdjCorresPoolCrLcy').val() != 0){
			intAmountExist = 1;
			$('#txtAdjCorresPoolCrLcy').val('0.00000');
		}
		if($('#txtAdjReserveAssetCostLcy').val() != '' && $('#txtAdjReserveAssetCostLcy').val() != 0){
			intAmountExist = 1;
			$('#txtAdjReserveAssetCostLcy').val('0.00000');
		}
		if($('#txtAdjEopBalanceLcy').val()=='' || $('#txtAdjEopBalanceLcy').val() == 0){
			if(intAmountExist == '1'){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertValuedateenteredEOPBalanceismandatory' javaScriptEscape='true' />", "error", 'txtAdjEopBalanceLcy');
			
			}
		}
		if(intAmountExist == '1'){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertAvg/Pool/RACAmountswillberecomputed' javaScriptEscape='true' />", "error", '');		
		}
	}
	return true;
}
function stringHasValueLocal(s){
	return (s != null && s !="null" && trim(s).length > 0);
}
function fnApplyAll(){
	if(!fnValidate()){
		return;
	}
	if($('#htxtCompleteSequenceFm').val() == ""){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNoSequenceFMhasbeenselected' javaScriptEscape='true' />", "error", '');
		return;
	}
	if ($('#htxtCompleteSequenceFm').val() == "UNCHECKED"){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertRecordtobecheckedinpopuptouseApplyAll' javaScriptEscape='true' />", "error", '');
		return;
	}
	if ($('#htxtCompleteSequenceFm').val() == "IGNORE"){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertApplyAllisnotallowed' javaScriptEscape='true' />", "error", '');
		return;
	}
	if ($('#txtAdjEopBalanceLcy').val() != "" && $('#htxtAdjEopBalanceLcy').val() != "" && 
		parseFloat($('#txtAdjEopBalanceLcy').val()) != parseFloat($('#htxtAdjEopBalanceLcy').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtoChangeAmountFields' javaScriptEscape='true' />", "error", 'txtAdjEopBalanceLcy');
		return;
	}
	if ($('#txtAdjAvgBalanceDrLcy').val() != "" && $('#htxtAdjAvgBalanceDrLcy').val() != "" && 
		parseFloat($('#txtAdjAvgBalanceDrLcy').val()) != parseFloat($('#htxtAdjAvgBalanceDrLcy').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtoChangeAmountFields' javaScriptEscape='true' />", "error", 'txtAdjAvgBalanceDrLcy');
		return;
	}
	if ($('#txtAdjAvgBalanceCrLcy').val() != "" && $('#htxtAdjAvgBalanceCrLcy').val() != "" && 
		parseFloat($('#txtAdjAvgBalanceCrLcy').val()) != parseFloat($('#htxtAdjAvgBalanceCrLcy').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtoChangeAmountFields' javaScriptEscape='true' />", "error", 'txtAdjAvgBalanceCrLcy');
		return;
	}
	if ($('#txtAdjProfitLossLcy').val() != "" && $('#htxtAdjProfitLossLcy').val() != "" && 
		parseFloat($('#txtAdjProfitLossLcy').val()) != parseFloat($('#htxtAdjProfitLossLcy').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtoChangeAmountFields' javaScriptEscape='true' />", "error", 'txtAdjProfitLossLcy');
		return;
	}
	if ($('#txtAdjFloatingPoolDrLcy').val() != "" && $('#htxtAdjFloatingPoolDrLcy').val() != "" && 
		parseFloat($('#txtAdjFloatingPoolDrLcy').val()) != parseFloat($('#htxtAdjFloatingPoolDrLcy').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtoChangeAmountFields' javaScriptEscape='true' />", "error", 'txtAdjFloatingPoolDrLcy');
		return;
	}
	if ($('#txtAdjFloatingPoolCrLcy').val() != "" && $('#htxtAdjFloatingPoolCrLcy').val() != "" && 
		parseFloat($('#txtAdjFloatingPoolCrLcy').val()) != parseFloat($('#htxtAdjFloatingPoolCrLcy').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtoChangeAmountFields' javaScriptEscape='true' />", "error", 'txtAdjFloatingPoolCrLcy');
		return;
	}
	if ($('#txtAdjCorresPoolCrLcy').val() != "" && $('#htxtAdjCorresPoolCrLcy').val() != "" && 
		parseFloat($('#txtAdjCorresPoolCrLcy').val()) != parseFloat($('#htxtAdjCorresPoolCrLcy').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtoChangeAmountFields' javaScriptEscape='true' />", "error", 'txtAdjCorresPoolCrLcy');
		return;
	}
	if ($('#txtAdjReserveAssetCostLcy').val() != "" && $('#htxtAdjReserveAssetCostLcy').val() != "" && 
		parseFloat($('#txtAdjReserveAssetCostLcy').val()) != parseFloat($('#htxtAdjReserveAssetCostLcy').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtoChangeAmountFields' javaScriptEscape='true' />", "error", 'txtAdjReserveAssetCostLcy');
		return;
	}
	if ($('#txtAdjCurrency').val() != ""){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtochangeCurrencyField' javaScriptEscape='true' />", "error", 'txtAdjCurrency');
		return;
	}
	if ($('#txtAdjOriginalOuc').val() != ""){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtochangeOriginalOUCField' javaScriptEscape='true' />", "error", 'txtAdjOriginalOuc');
		return;
	}
	if ($('#lstAdjRecordType').val() != '-1'){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtochangeRecordTypeField' javaScriptEscape='true' />", "error", 'lstAdjRecordType');
		return;
	}
	if ($('#lstAdjSourceId').val() != '-1'){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtochangeSourceIdField' javaScriptEscape='true' />", "error", 'lstAdjSourceId');
		return;
	}
	if ($('#lstCalcPool').val() != 'N'){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtochangeCalculatePoolField' javaScriptEscape='true' />", "error", 'lstAdjSourceId');
		return;
	}
	if ($('#txtValueDate').val() != ""){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtochangeValueDateField' javaScriptEscape='true' />", "error", 'lstAdjSourceId');
		return;
	}
	if ($('#txtAssociatedGl').val() != ""){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtochangeAssociatedGLField' javaScriptEscape='true' />", "error", 'txtAssociatedGl');
		return;
	}
	if ($('#txtInterestRate').val() != ""){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtochangeInterestRateField' javaScriptEscape='true' />", "error", 'txtInterestRate');
		return;
	}
	if ($('#txtCalcPoolRate').val() != ""){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNotallowedtochangeRateField' javaScriptEscape='true' />", "error", 'txtCalcPoolRate');
		return;
	}
	var checkStaticField = "N";
	if ($('#txtAdjContractId').val() != ""){
		if(stringHasValueLocal($('#htxtPendContractId').val())){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjContractId');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjBsGl').val() != ""){
		if(stringHasValueLocal($('#htxtPendBsGl').val())){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjBsGl');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjPlGl').val() != ""){
		if($('#txtAdjPlGl').val() == "0"){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertCannotsetPLGLtozero' javaScriptEscape='true' />", "error", 'txtAdjPlGl');
			return;
		}
		if($('#htxtPendPlGl').val() == "0"){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjPlGl');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjGlEnrichId').val() != ""){
		if($('#htxtPendGlenrichId').val()!="" && $('#htxtPendGlenrichId').val()!=null && $('#htxtPendGlenrichId').val()!="null"){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjGlEnrichId');
			return;
		}
		checkStaticField = "Y";
	}
	 if ($('#txtAdjCustomerId').val() != ""){
		if(stringHasValueLocal($('#htxtPendCustomerId').val())){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjCustomerId');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjCustomerIdMgt').val() != ""){
		if(stringHasValueLocal($('#htxtPendCustomerIdMgt').val())){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjCustomerIdMgt');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjVisionOuc').val() != ""){
		if(stringHasValueLocal($('#htxtPendVisionOuc').val())){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjVisionOuc');
			return;
		}
		checkStaticField = "Y";
	} 
	if (stringHasValueLocal($('#txtAdjMisCurrency').val())){
		var bsGl = $('#txtAdjBsGl').val();
		if(bsGl == ""){
			bsGl = $('#txtOrgBsGl').val();
		}
		if( bsGl != "" && parseInt(bsGl) > 0
			&& (($('#txtOrgEopBalanceLcy').val() != "" && parseFloat($('#txtOrgEopBalanceLcy').val()) != 0) 
			|| ($('txtOrgAvgBalanceDrLcy').va() != "" &&  parseFloat($('#txtOrgAvgBalanceDrLcy').val()) != 0)
			|| ($('#txtOrgAvgBalanceCrLcy').val() != "" &&  parseFloat($('#txtOrgAvgBalanceCrLcy').val()) != 0)
			|| ($('#txtOrgFloatingPoolDrLcy').val() != "" &&   parseFloat($('#txtOrgFloatingPoolDrLcy').val()) != 0)
			|| ($('#txtOrgFloatingPoolCrLcy').val() != "" &&   parseFloat($('#txtOrgFloatingPoolCrLcy').val()) != 0))){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='NotallowedtochangeCurrencywhereBSGLisgreaterthanzeroandEOPorAVGORPOOLfieldsarenonzero' javaScriptEscape='true' />", "error", 'txtAdjMisCurrency');
			return;
		}
		if(stringHasValueLocal($('#htxtPendMisCurrency').val())){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'htxtPendMisCurrency');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjFinancialAttribute1').val() != ""){
		if(stringHasValueLocal($('#htxtPendFinancialAttribute1').val())){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjFinancialAttribute1');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjFinancialAttribute2').val() != ""){
		if(stringHasValueLocal($('#htxtPendFinancialAttribute2').val())){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjFinancialAttribute2');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjFinancialAttribute3').val() != ""){
		if(stringHasValueLocal($('#htxtPendFinancialAttribute3').val())){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjFinancialAttribute3');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjPoolCode').val() != ""){
		if(stringHasValueLocal($('#htxtPendPoolCode').val())){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjPoolCode');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#lstAdjAccrualStatus').val() != "-1"){
		if($('#hlstPendAccrualStatus').val() != "-1"){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'lstAdjAccrualStatus');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjCreditLine').val() != ""){
		if($('#htxtPendCreditLine').val() != ""){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjCreditLine');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjOfficeAccount').val() != ""){
		if($('#htxtPendOfficeAccount').val() != ""){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjOfficeAccount');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#lstAdjVisionSbu').val() != "-1"){
		if($('#htxtPendVisionSbu').val() != "-1"){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'lstAdjVisionSbu');
			return;
		}
		checkStaticField = "Y";
	}
	if ($('#txtAdjCostCenter').val() != ""){
		if($('#htxtPendCostCenter').val() != ""){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertUnauthorizedrequestforthesamefieldasbeingmodified' javaScriptEscape='true' />", "error", 'txtAdjCostCenter');
			return;
		}
		checkStaticField = "Y";
	}
	if(checkStaticField == 'N'){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNoStaticfieldhavingvaluestoprocessApplyAll' javaScriptEscape='true' />", "error", '');
		return;
	}
	var queryString='';
	queryString = $("#frmFinAdjPostings").serialize();
	document.getElementById('dialog2').style.display='block';
	
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'applyAllFinAdjPostings.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	beforeSend: function (){
	       		 showProgressBar();
	    	 	}, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('dialog2').style.display='block';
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
 				 	 $('#dialog2').html(output);
 				 	 hideProgressBar();
 			      }else{
 			 		 $('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			 		 hideProgressBar();
 			      }
 	 			}
 	}); 
	
}
function fnSave(){
	if(!fnValidate()){
		return;
	}
	if($('#txtCurrentAction').val() == "Insert" || $('#txtCurrentAction').val() == "Copy"){
		if($('#lstAdjRecordType').val() == '-1'){
			$('#lstAdjRecordType').val('7');
			$('#lstAdjRecordType').trigger("liszt:updated");
		}
		if($('#txtAdjCustomerIdMgt').val() == ''){
			$('#txtAdjCustomerIdMgt').val($('#txtAdjCustomerId').val());
		}
		if($('#txtAdjPoolCode').val() == ''){
			$('#txtAdjPoolCode').val('NOPOOL');
		}
		if($('#lstAdjSourceId').val() == '-1'){
			$('#lstAdjSourceId').val('990');
			$('#lstAdjSourceId').trigger("liszt:updated");
		}
		if($('#lstReversalPosting').val() == '-1'){
			$('#lstReversalPosting').val('N');
			$('#lstReversalPosting').trigger("liszt:updated");
		}
		if(validatePostingStaticFields() == false)
			return;
		if(checkAmtValueExist() == 'false'){
			tabs.setActiveTab(1);
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertAtleastOneamountfieldmustbeentered' javaScriptEscape='true' />", "error", '');
			return;
		}
		if($('#txtValueDate').val() != ''){
			if(fnValidateValueDate() == false)
			return;
		}
		if(($('#txtInterestRate').val() != '' && $('#txtAssociatedGl').val() == '') ||
			($('#txtInterestRate').val() == '' && $('#txtAssociatedGl').val() != '')){
			showAlert("<message:message code='associatedGL' javaScriptEscape='true' />", "<message:message code='alertPleaseentervaluesforAssociatedGLandInterestRate' javaScriptEscape='true' />", "error", 'txtAssociatedGl');
			return;	
		}
		if($('#lstCalcPool').val() != 'N' && $('#txtCalcPoolRate').val() == ''){
			showAlert("<message:message code='rate' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforRate' javaScriptEscape='true' />", "error", 'txtCalcPoolRate');
			return;
		}
		if(parseFloat($('#txtCalcPoolRate').val()) > 100){
			showAlert("<message:message code='rate' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalidvalueforRate' javaScriptEscape='true' />", "error", 'txtCalcPoolRate');
			return;
		}
		if(parseFloat($('#txtInterestRate').val()) > 100){
			showAlert("<message:message code='interestRate' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalidvalueforInterestRate' javaScriptEscape='true' />", "error", 'txtInterestRate');
			return;
		}
	}else{
		if($('#txtSequenceFm').val() != '' && $('#txtSequenceFm').val() != '0'){
			if($('#txtAdjCurrency').val() == $('#txtOrgCurrency').val()){
				if($('#txtAdjCurrency').val() != ''){
					showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertCannotchangeCurrencyformodificationofFinMthBalances' javaScriptEscape='true' />", "error", 'txtAdjCurrency');
					return;
				}
			}
			if($('#txtCalcPoolRate').val() != ''){
				showAlert("<message:message code='rate' javaScriptEscape='true' />", "<message:message code='alertRateisnotallowedforrecordmodification' javaScriptEscape='true' />", "error", 'txtCalcPoolRate');
				return;
			}
			if(checkFieldValueExist() == false){
				showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertAtleastonefieldhastobeenteredfortosave' javaScriptEscape='true' />", "error", '');
				return;
			}
			if(fnValidateMisCurrency() == false){
				return;
			}
			if($('#txtValueDate').val() != ''){
				if(fnValidateValueDate() == false)
				return;
			}
			if($('txtAdjPlGl').val() != ''){
				if($('txtAdjPlGl').val() == '0'){
				showAlert("<message:message code='plGL' javaScriptEscape='true' />", "<message:message code='alertCannotsetPLGLtozero' javaScriptEscape='true' />", "error", 'txtAdjPlGl');
				return;
				}
			}
			if($('#txtAdjMisCurrency').val() != ''){
				if($('#txtAdjBsGl').val() != ''){
					$('#txtAdjBsGl').val($('#txtOrgBsGl').val());
				}
				if($('#txtAdjBsGl').val() != '' && $('#txtAdjBsGl').val() > '0'
					&& ($('#txtOrgEopBalanceLcy').val() != '' && parseFloat($('#txtOrgEopBalanceLcy').val() != '0'))
					||($('#txtOrgAvgBalanceDrLcy').val() != '' && parseFloat($('#txtOrgAvgBalanceDrLcy').val() != '0'))
					||($('#txtOrgAvgBalanceCrLcy').val() != '' && parseFloat($('#txtOrgAvgBalanceCrLcy').val() != '0'))
					||($('#txtOrgFloatingPoolDrLcy').val() != '' && parseFloat($('#txtOrgFloatingPoolDrLcy').val() != '0'))
					||($('#txtOrgFloatingPoolCrLcy').val() != '' && parseFloat($('#txtOrgFloatingPoolCrLcy').val() != '0'))){
					showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertNotallowedtochangeCurrencywhereBSGLisgreater' javaScriptEscape='true' />", "error", 'txtAdjMisCurrency');
					return;
				}
			}
		}else{
			if (validatePostingStaticFields() == false)
			return;
		}
		var strScreenRecordType = $('#lstAdjRecordType').val();
		if($('#lstAdjRecordType').val() == '4'){
			showAlert("<message:message code='recordType' javaScriptEscape='true' />", "<message:message code='alertRegulatoryRecordtypesnotallowedforSave' javaScriptEscape='true' />", "error", 'lstAdjRecordType');
			return false;
		}
		if($('#txtValueDate').val() != ''){
			if(fnValidateValueDate() == false)
			return;
		}
	}
	$('#txtAdjCountry').val($('#txtCountry').val());
	$('#txtAdjLeBook').val($('#txtLeBook').val());
	$('#txtAdjAdjReference').val($('#txtAdjReference').val());
	$('#txtAdjAdjSource').val($('#lstAdjSourcePosting').val());
	$('#txtAdjAdjId').val($('#txtAdjId').val());
	$('#txtAdjYearMonth').val($('#txtYearMonth').val());
	$('#txtAdjReversalPosting').val($('#lstReversalPosting').val());
	$('#txtAdjCalcPool').val($('#lstCalcPool').val());
	$('#txtCurrentAction').val('SAVE');
	var queryString='';
	queryString=queryString+'adjSource='+document.getElementById('lstAdjSourcePosting').value;
	queryString = $("#frmFinAdjPostings").serialize();
	document.getElementById('dialog2').style.display='block';
	
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'saveFinAdjPostings.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	beforeSend: function (){
       		 showProgressBar();
    	 	}, complete: function (){
	          	hideProgressBar();
	        	document.getElementById('dialog2').style.display='block';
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
 				 	 $('#dialog2').html(output);
 			      }else{
 			 		 $('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 	}); 	
}
function replaceCommaInValue(text){
	if(text && text.indexOf(",")>= 0 ){
 		text = text.replace(/,/g,"");
 	}
	return text;
}
function checkFieldValueExist(){
	if ($('#txtAdjEopBalanceLcy').val() != "" && $('#txtAdjEopBalanceLcy').val() != '0.00000'){
		return true
	}
	if ($('#txtAdjProfitLossLcy').val() != "" && $('#txtAdjProfitLossLcy').val() != '0.00000'){
		return true
	}
	if ($('#txtAdjAvgBalanceDrLcy').val() != "" && $('#txtAdjAvgBalanceDrLcy').val() != '0.00000'){
		return true
	}
	if ($('#txtAdjAvgBalanceCrLcy').val() != "" && $('#txtAdjAvgBalanceCrLcy').val() != '0.00000'){
		return true
	}
	if ($('#txtAdjFloatingPoolDrLcy').val() != "" && $('#txtAdjFloatingPoolDrLcy').val() != '0.00000'){
		return true
	}
	if ($('#txtAdjFloatingPoolCrLcy').val() != "" && $('#txtAdjFloatingPoolCrLcy').val() != '0.00000'){
		return true
	}
	if ($('#txtAdjCorresPoolDrLcy').val() != "" && $('#txtAdjCorresPoolDrLcy').val() != '0.00000'){
		return true
	}
	if ($('#txtAdjCorresPoolCrLcy').val() != "" && $('#txtAdjCorresPoolCrLcy').val() != '0.00000'){
		return true
	}
	if ($('#txtAdjReserveAssetCostLcy').val() != "" && $('#txtAdjReserveAssetCostLcy').val() != '0.00000'){
		return true
	}
	if ($('#txtAdjContractId').val() != ''){
		return true
	}
	if ($('#txtAdjCustomerId').val() != ""){
		return true
	}
	if ($('#txtAdjCustomerIdMgt').val() != ""){
		return true
	}
	if ($('#txtAdjOfficeAccount').val() != ""){
		return true
	}
	if ($('#txtAdjBsGl').val() != ""){
		return true
	}
	if ($('#txtAdjPlGl').val() != ""){
		return true
	}
	if ($('#txtAdjGlEnrichId').val() != ""){
		return true
	}
	if ($('#txtAdjPoolCode').val() != ""){
		return true
	}
	if ($('#lstAdjVisionSbu').val() != "-1"){
		return true
	}
	if ($('#txtAdjVisionOuc').val() != ""){
		return true
	}
	if ($('#txtAdjOriginalOuc').val() != ""){
		return true
	}
	if ($('#txtAdjAccountOfficer').val() != ""){
		return true
	}
	if ($('#txtAdjCostCenter').val() != ""){
		return true
	}
	if ($('#txtAdjCurrency').val() != ""){
		return true
	}
	if ($('#txtAdjMisCurrency').val() != ""){
		return true
	}
	if ($('#lstAdjAccrualStatus').val() != '-1'){
		return true
	}
	if ($('#txtAdjCreditLine').val() != ""){
		return true
	}
	if ($('#lstAdjRecordType').val() != "-1"){
		return true
	}
	if ($('#txtAdjFinancialAttribute1').val() != ""){
		return true
	}
	if ($('#txtAdjFinancialAttribute2').val() != ""){
		return true
	}
	if ($('#txtAdjFinancialAttribute3').val() != ""){
		return true
	}
	return false;
}
function navPagePostings(d,move){
	var index = $('#txtCurrentPagePostings').val();
	if(index == 0)
		index = index + 1;
		
	index =parseInt(d) + parseInt($('#txtCurrentPagePostings').val());
	refreshDataProvider(index,move);	
}
function refreshDataProvider(start,move){
	document.getElementById("txtCurrentPagePostings").value = start;
	document.getElementById("txtInternalStatusPostings").value = start;
	$('#txtMoveOperation').val(move);
	if($('#txtActionType').val() == 'Search'){
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   	var queryString = '';
	   	document.getElementById("txtInternalStatusPostings").value = start;  
		queryString = $("#frmFinAdjPostings").serialize();
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'selectedFMSearch.html?'+queryString,
			 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 	 beforeSend: function (){
		 		 		document.getElementById('dialog2').style.display='none';
		 		 		document.getElementById('fadecontentdialog1').style.display='none';
				        showProgressBar();
			 	 	 },complete: function (){
			 	 		document.getElementById('dialog2').style.display='block';
		 		 		document.getElementById('fadecontentdialog1').style.display='block';
				        hideProgressBar();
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
				 	 if(output!=""){
					 	$('#dialog2').html(output);
					 	hideProgressBar();
				      }else{
				 		$('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
		 			}
		});
	}
	if($('#txtActionType').val() == 'Retrieve' || $('#txtActionType').val() == 'SaveDate'){
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   	var queryString = '';
	   	document.getElementById("txtInternalStatusPostings").value = start;
		queryString = $("#frmFinAdjPostings").serialize();
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'selectedFmRetrieve.html?'+queryString,
			 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 	 beforeSend: function (){
				        showProgressBar();
			 	 	 },complete: function (){
				        hideProgressBar();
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
				 	 if(output!=""){
					 	$('#dialog2').html(output);
				      }else{
				 		$('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
		 			}
		});
	}
}
function fnValidateMisCurrency(){
	if ($('#txtAdjMisCurrency').val() != ""){
		var BSGL = "";
		if($('#txtAdjBsGl').val() != ""){
			BSGL = $('#txtAdjBsGl').val();
		}else{
			BSGL = $('#txtOrgBsGl').val();
		}
		if (parseInt(BSGL) > 0){
				var isBalanceExist = false;
				replaceCommaInValue($('#txtAdjAvgBalanceDrLcy').val());
				replaceCommaInValue($('#txtAdjAvgBalanceCrLcy').val());
				replaceCommaInValue($('#txtAdjEopBalanceLcy').val());
				replaceCommaInValue($('#txtAdjFloatingPoolDrLcy').val());
				replaceCommaInValue($('#txtAdjFloatingPoolCrLcy').val());
				replaceCommaInValue($('#txtAdjCorresPoolDrLcy').val());
				replaceCommaInValue($('#txtAdjCorresPoolCrLcy').val());
				if($('#txtAdjAvgBalanceDrLcy').val() != ""
					&& parseFloat($('#txtAdjAvgBalanceDrLcy').val()) !=0 ){
					isBalanceExist = true;
				} else if($('#txtAdjAvgBalanceCrLcy').val() != ""
					&& parseFloat($('#txtAdjAvgBalanceCrLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtAdjEopBalanceLcy').val() != "" 
					&& parseFloat($('#txtAdjEopBalanceLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtAdjFloatingPoolDrLcy').val() != ""
					&& parseFloat($('#txtAdjFloatingPoolDrLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtAdjFloatingPoolCrLcy').val() != ""
					&& parseFloat($('#txtAdjFloatingPoolCrLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtAdjCorresPoolDrLcy').val() != ""
					&& parseFloat($('#txtAdjCorresPoolDrLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtAdjCorresPoolCrLcy').val() != ""
					&& parseFloat($('#txtAdjCorresPoolCrLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtOrgAvgBalanceDrLcy').val() != ""
					&& parseFloat($('#txtOrgAvgBalanceDrLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtOrgAvgBalanceDrLcy').val() != ""
					&& parseFloat($('#txtOrgAvgBalanceDrLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtAdjEopBalanceLcy').val() != "" 
					&& parseFloat($('#txtAdjEopBalanceLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtOrgFloatingPoolDrLcy').val() != ""
					&& parseFloat($('#txtOrgFloatingPoolDrLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtOrgFloatingPoolCrLcy').val() != ""
					&& parseFloat($('#txtOrgFloatingPoolCrLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtOrgCorresPoolDrLcy').val() != ""
					&& parseFloat($('#txtOrgCorresPoolDrLcy').val()) !=0 ){
					isBalanceExist = true;
				}else if($('#txtOrgCorresPoolCrLcy').val() != ""
					&& parseFloat($('#txtOrgCorresPoolCrLcy').val()) !=0 ){
					isBalanceExist = true;
				}
				if(isBalanceExist == true){
					showAlert("<message:message code='misCurrencyMIS' javaScriptEscape='true' />", "<message:message code='alertCannotchangeCurrencywhereBSGL>0' javaScriptEscape='true' />", "error", 'txtAdjMisCurrency');
					return false;
				}
			}
		}
		return true;
}
function validatePostingStaticFields(){
	if($('#txtAdjContractId').val() == ''){
		showAlert("<message:message code='contractId' javaScriptEscape='true' />", "<message:message code='alertContractId' javaScriptEscape='true' />", "error", 'txtAdjContractId');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#txtAdjCustomerId').val() == ''){
		showAlert("<message:message code='customerId' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforCustomerId' javaScriptEscape='true' />", "error", 'txtAdjCustomerId');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#txtAdjOfficeAccount').val() == ''){
		showAlert("<message:message code='officeAccount' javaScriptEscape='true' />", "<message:message code='alertOfficeAccount' javaScriptEscape='true' />", "error", 'txtAdjOfficeAccount');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#txtAdjBsGl').val() == ''){
		showAlert("<message:message code='bsGL' javaScriptEscape='true' />", "<message:message code='alertBsGl' javaScriptEscape='true' />", "error", 'txtAdjBsGl');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#txtAdjPlGl').val() == ''){
		showAlert("<message:message code='plGL' javaScriptEscape='true' />", "<message:message code='alertPlGl' javaScriptEscape='true' />", "error", 'txtAdjPlGl');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#txtAdjPlGl').val() == ''){
		showAlert("<message:message code='plGL' javaScriptEscape='true' />", "<message:message code='alertZeroisnotallowedforPLGL' javaScriptEscape='true' />", "error", 'txtAdjPlGl');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#txtAdjGlEnrichId').val() == ''){
		showAlert("<message:message code='glEnrichId' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueForGLEnrichId' javaScriptEscape='true' />", "error", 'txtAdjGlEnrichId');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#lstAdjVisionSbu').val() == '-1'){
		showAlert("<message:message code='visionSBU' javaScriptEscape='true' />", "<message:message code='alertvisionSbu' javaScriptEscape='true' />", "error", 'lstAdjVisionSbu');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#txtAdjVisionOuc').val() == ''){
		showAlert("<message:message code='visionOuc' javaScriptEscape='true' />", "<message:message code='alertvisionOuc' javaScriptEscape='true' />", "error", 'txtAdjVisionOuc');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#txtAdjOriginalOuc').val() == ''){
		showAlert("<message:message code='originalOUC' javaScriptEscape='true' />", "<message:message code='alertOrginalOuc' javaScriptEscape='true' />", "error", 'txtAdjOriginalOuc');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#txtAdjAccountOfficer').val() == ''){
		showAlert("<message:message code='accountOfficer' javaScriptEscape='true' />", "<message:message code='alertaccountOfficer' javaScriptEscape='true' />", "error", 'txtAdjAccountOfficer');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#txtAdjCostCenter').val() == ''){
		showAlert("<message:message code='costCenter' javaScriptEscape='true' />", "<message:message code='alertCostCenter' javaScriptEscape='true' />", "error", 'txtAdjCostCenter');
		tabs.setActiveTab(0);
		return false;
	}
	$('#txtAdjCurrency').val($('#txtAdjCurrency').val().toUpperCase());
	if($('#txtAdjCurrency').val() == ''){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertCurrency' javaScriptEscape='true' />", "error", 'txtAdjCurrency');
		tabs.setActiveTab(0);
		return false;
	}
	$('#txtAdjMisCurrency').val($('#txtAdjMisCurrency').val().toUpperCase());
	if($('#txtAdjMisCurrency').val() == ''){
		showAlert("<message:message code='misCurrencyMIS' javaScriptEscape='true' />", "<message:message code='alertMISCurrency' javaScriptEscape='true' />", "error", 'txtAdjMisCurrency');
		tabs.setActiveTab(0);
		return false;
	}
	if($('#lstAdjAccrualStatus').val() == '-1'){
		showAlert("<message:message code='accrualStatus' javaScriptEscape='true' />", "<message:message code='alertAccrualStatus' javaScriptEscape='true' />", "error", 'lstAdjAccrualStatus');
		tabs.setActiveTab(0);
		return false;
	}
	var strScreenRecordType = $('#lstAdjRecordType').val();
	if($('#lstAdjRecordType').val() == '4'){
		showAlert("<message:message code='recordType' javaScriptEscape='true' />", "<message:message code='alertRegulatoryRecordtypeisnotallowedforSave' javaScriptEscape='true' />", "error", 'lstAdjRecordType');
		return false;
	}
	/* if( offsetRecordType != ""){
		var recTypes:Array = offsetRecordType.split(",");
		for(var i:int=0;i<recTypes.length;i++){
			if(recTypes[i] == strScreenRecordType){
				lstAdjRecordType.setFocus();
				VisionAlert.show("Offset Record Type is not allowed for Save",Operations.ERROR);
				return false;
			}
		}
	} */
	return true;
} 
function validateinterestRate(){
	var intNumber =  new Array();
	intNumber = ($('#txtInterestRate').val()).split(".");
	if(intNumber[1].length > 7){
		showAlert("<message:message code='interestRate' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalidnumbershouldbetween' javaScriptEscape='true' /> 0.00001 - 999.9999999", "error", 'txtInterestRate');	
		$('#txtInterestRate').val("");
	}
}
function checkAmtValueExist(){
	var amountExist='false';
	if($('#txtAdjEopBalanceLcy').val() != ''){
		amountExist = 'true';
	}
	if($('#txtAdjAvgBalanceDrLcy').val() != ''){
		amountExist = 'true';
	}
	if($('#txtAdjAvgBalanceCrLcy').val() != ''){
		amountExist = 'true';
	}
	if($('#txtAdjProfitLossLcy').val() != ''){
		amountExist = 'true';
	}
	if($('#txtAdjFloatingPoolDrLcy').val() != ''){
		amountExist = 'true';
	}
	if($('#txtAdjFloatingPoolCrLcy').val() != ''){
		amountExist = 'true';
	}
	if($('#txtAdjCorresPoolDrLcy').val() != ''){
		amountExist = 'true';
	}
	if($('#txtAdjCorresPoolCrLcy').val() != ''){
		amountExist = 'true';
	}
	if($('#txtAdjReserveAssetCostLcy').val() != ''){
		amountExist = 'true';
	}
	return amountExist; 
}
var tabs
$(document).ready(function(){
	/* if(tabs === undefined){
		tabs = new Ext.TabPanel({
	        renderTo: 'tabs1',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'detailsFunction', title: 'Details',id:'tab1'},
	            {contentEl:'balanceFunction', title: 'Balance',id:'tab2'},
	        ]
	    });
	} */
	if($('#txtActionType').val() == 'Clear' || $('#txtActionType').val() == 'Search' || $('#txtActionType').val() == 'Retrieve' || $('#txtActionType').val() == 'Delete' || $('#txtActionType').val() == 'applyAll' || $('#txtActionType').val() == 'Save'){
		tabs = new Ext.TabPanel({
	        renderTo: 'tabs1',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'detailsFunction', title: 'Details',id:'tab1'},
	            {contentEl:'balanceFunction', title: 'Balance',id:'tab2'},
	        ]
	    });
	}
	document.getElementById('tabs1').style.display='block';
	enableIntrestRate();
	if(($('#txtActionType').val() == 'Search' || $('#txtActionType').val() == 'Retrieve') && $('#txtActionType').val() !='SaveDate'){
		fnCaculateNewBalance('ALL');
		/* enableRate(); */
	}
	if($('#txtActionType').val() == 'Search'){
		$('#aftSearchOneRec').removeAttr('hidden');
		$('#aftSearchOneRec').css('display','block');
		$('#bfrInsert').attr('hidden','hidden');
		$('#bfrInsert').css('display','none');
		$('#btnTableSearch').css('width','500px');
		if(document.getElementById('txtTotalRowsAft').value > 1){
			$('#tdApplyAll').removeAttr('hidden');
			$('#tdApplyAll').css('display','block');
			$('#btnTableSearch').css('width','620px');
		}
		if($('#txtSequenceFa').val()!=null || $('#txtSequenceFa').val()!=''){
			$('#tdDelete').removeAttr('hidden');
			$('#tdDelete').css('display','block');
		}
		fnInsert('Update');
		$("#txtAdjCurrency").attr("readonly","readonly");
		$("#txtAdjCurrency").css('background-color','#EEE6CD');
	}
	if($('#txtActionType').val() == 'Retrieve'){
		$('#aftRetrieveOneRec').removeAttr('hidden');
		$('#aftRetrieveOneRec').css('display','block');
		$('#bfrInsert').attr('hidden','hidden');
		$('#bfrInsert').css('display','none');
		$('#copyTd').css('width','0%');
		if($('#txtSequenceFa').val()!=null || $('#txtSequenceFa').val()!=''){
			$('#tdDeleteRet').removeAttr('hidden');
			$('#tdDeleteRet').css('display','block');
		}
		if($('#txtOrgAccountOfficer').val() != ""){
			$('#tdRetCopy').removeAttr('hidden');
			$('#tdRetCopy').css('display','block');
			$('#copyTd').css('width','10%');
			$('#retSp').removeAttr('hidden');
			$('#retSp').css('display','block');
			$('#btnTableRetriev').css('width','500px');
		}
		fnInsert('Update');
		$("#txtAdjCurrency").attr("readonly","readonly");
		$("#txtAdjCurrency").css('background-color','#EEE6CD');
	}
	if($('#txtActionType').val() == 'SaveDate'){
		$('#aftRetrieveOneRec').removeAttr('hidden');
		$('#aftRetrieveOneRec').css('display','block');
		$('#copyTd').css('width','0%');
		$('#bfrInsert').attr('hidden','hidden');
		$('#bfrInsert').css('display','none');
		if($('#txtSequenceFa').val()!=null || $('#txtSequenceFa').val()!=''){
			$('#tdDeleteRet').removeAttr('hidden');
			$('#tdDeleteRet').css('display','block');
		}
		if($('#txtOrgAccountOfficer').val() != ""){
			$('#tdRetCopy').removeAttr('hidden');
			$('#tdRetCopy').css('display','block');
			/* $('#retSp').removeAttr('hidden'); */
			/* $('#retSp').css('display','block'); */
			$('#btnTableRetriev').css('width','500px');
		}
		fnInsert('Update');
		$("#txtAdjCurrency").attr("readonly","readonly");
		$("#txtAdjCurrency").css('background-color','#EEE6CD');
	}
	if($('#txtSeverity').val()=="S" && $('#txtActionType').val() == 'Save' || $('#txtActionType').val() == 'Delete' || $('#txtActionType').val() == 'applyAll'){
		$('#aftSearchOneRec').attr('hidden','hidden');
		$('#aftSearchOneRec').css('display','none');
		$('#bfrInsert').attr('hidden','hidden');
		$('#bfrInsert').css('display','none');
		$('#aftInsert').attr('hidden','hidden');
		$('#aftInsert').css('display','none');
		$('#saveFunc').removeAttr('hidden');
		$('#copyTd').css('width','0%');
		$('#saveFunc').css('display','block');
		if($('#txtActionType').val() == 'Delete'){
			$('#btnTableSave').css('width','230px');
		}
		if($('#txtSequenceFa').val()!=null && $('#txtSequenceFa').val()!='' && $('#txtSequenceFa').val()!="null"){
			$('#tdDeleteSave').removeAttr('hidden');
			$('#tdDeleteSave').css('display','block');
			$('#btnTableSave').css('width','320px');
		}
	}
	if($('#txtSeverity').val()!="S" && ($('#txtActionType').val() == 'Save' || $('#txtActionType').val() == 'applyAll')){
		$('#aftInsert').attr('hidden','hidden');
		$('#aftInsert').css('display','none');
		$('#saveFunc').attr('hidden','hidden');
		$('#saveFunc').css('display','none');
		$('#aftSearchOneRec').removeAttr('hidden');
		$('#aftSearchOneRec').css('display','block');
		$('#bfrInsert').attr('hidden','hidden');
		$('#bfrInsert').css('display','none');
		$('#btnTableSearch').css('width','500px');
		$('#copyTd').css('width','0%');
		if(document.getElementById('txtTotalRowsAft').value > 1){
			$('#tdApplyAll').removeAttr('hidden');
			$('#btnTableSearch').css('width','620px');
		}
		if($('#txtSequenceFa').val()!=null || $('#txtSequenceFa').val()!=''){
			$('#tdDelete').removeAttr('hidden');
			$('#tdDelete').css('display','block');
		}
	}
	if($('#txtActionType').val() == 'applyAll' && $('#txtSeverity').val()=="S"){
		$('#aftSearchOneRec').attr('hidden','hidden');
		$('#aftSearchOneRec').css('display','none');
		$('#bfrInsert').attr('hidden','hidden');
		$('#bfrInsert').css('display','none');
		$('#aftInsert').attr('hidden','hidden');
		$('#aftInsert').css('display','none');
		$('#saveFunc').removeAttr('hidden');
		$('#saveFunc').css('display','block');
		$('#tdDeleteSave').attr('hidden','hidden');
		$('#tdDeleteSave').css('display','none');
		$('#btnTableSave').css('width','230px');
	}
	if($('#txtActionType').val() =='SaveDate'){
		if($('#txtOrgAccountOfficer').val() != ""){
			$('#tdRetCopy').removeAttr('hidden');
			$('#tdRetCopy').css('display','block');
			$('#copyTd').css('width','10%');
			$('#retSp').removeAttr('hidden');
			$('#retSp').css('display','block');
			$('#btnTableRetriev').css('width','500px');
		}
		enableRate();
	}
	if($('#txtActionType').val() =='Save' && $('#txtSeverity').val()!="S"){
		if(document.getElementById('txtTotalRowsAft').value <= 1){
			$('#aftSearchOneRec').attr('hidden','hidden');
			$('#aftSearchOneRec').css('display','none');
		}else{
			$('#aftInsert').attr('hidden','hidden');
			$('#aftInsert').css('display','none');
		}
		
	}
});
$(document).ready(function() {
	if(actionType=='Clear'){
		sessionStorage.setItem("popup",'');
		sessionStorage.setItem("popupSelection",'');
	}
	var cen=$('#center').parent().height();
	var divCen=cen+"px";
	$('#innerDiv').css('height',divCen);
	var divinner = 0;
	if($('#txtActionType').val() == "Clear"){
		divinner=$('#innerDiv').height()-(275)+"px";
	}else{
		divinner=$('#innerDiv').height()-(320)+"px";
	}
	$('#balanceFunction').css('height',divinner);
	$('#detailsFunction').css('height',divinner);

	
});
</script>

<div class="wowwindow-controlbar" style="width: 99.3% !important">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="finAdjPostings"/></th></div>
 </div>
 <div class="slidingDivdialog1" style="display: block;height: 500px;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;padding-top:0px !important;">
	<div id="innerDiv" style="height: 470px;overflow: auto;">
	 <form name="frmFinAdjPostings" method="POST" id="frmFinAdjPostings">
		<input type="hidden" id="txtActionType" name="actionType" value="<%=actionType%>"/>
		<input type="hidden" name="currentPage" id="txtCurrentPagePostings" value="<%=finAdjPostingsVb.getCurrentPage()%>"/>
		<input type="hidden" name="totalRows" id="txtTotalRowsAft" value="<%=finAdjPostingsVb.getTotalRows()%>"/>
		<input type="hidden" name="internalStatus" id="txtInternalStatusPostings" value="<%=finAdjPostingsVb.getCurrentPage()%>"/>
		<input type="hidden" name="txtMoveOperation" id="txtMoveOperation"/>
		<input type="hidden" name="htxtCompleteSequenceFm" id="htxtCompleteSequenceFm"  value="<%=htxtCompleteSequenceFm%>"/>
		<input type="hidden" name="txtCurrenciesTmp" id="txtCurrenciesTmp"/>
		<input type="hidden" name="txtBsglTmp" id="txtBsglTmp"/>
		<input type="hidden" name="txtReserveCode" id="txtReserveCode" value="<%=reserveCode%>"/>
		<input type="hidden" name="txtPoolCodeTmp" id="txtPoolCodeTmp" value="<%=poolCodeTmp%>"/>
		<input type="hidden" name="txtPoolCodeYear" id="txtPoolCodeYear"/>
		<input type="hidden" name="txtPoolCodeMonth" id="txtPoolCodeMonth"/>
		<input type="hidden" id="txtSeverity" value="<%=strSeverity%>"/>
		<input type="hidden" name="txtDefaultCountry" value="<%=defaultCountry%>"/>
		<input type="hidden" name="txtDefaultLeBook" value="<%=defaultLeBook%>"/>
		<input type="hidden" name="txtCurrentYearMonth" value="<%=currentYearMonth%>"/>
		<input type="hidden" id="txtCurrentAction"  name="currentAction" value="<%=actionType%>"/>
		<input type="hidden" id="offsetRecordType" name="offSetRecordType" value="<%=offsetRecordType%>"/>
		<%-- <input type="hidden" name="customerId" value="<%=finAdjHeadersVb.getAdjReference()%>"/> --%>
		<input type="hidden" id="txtAdjCountry" value="<%=vObjAdj.getCountry()%>"/>
		<input type="hidden" id="txtAdjLeBook" value="<%=vObjAdj.getLeBook()%>"/>
		<input type="hidden" id="txtAdjAdjReference" value="<%=vObjAdj.getAdjReference()%>"/>
		<input type="hidden" id="txtAdjAdjSource" value="<%=vObjAdj.getAdjSource()%>"/>
		<input type="hidden" id="txtAdjAdjId" value="<%=vObjAdj.getAdjId()%>"/>
		<input type="hidden" id="txtAdjReversalPosting" value="<%=vObjAdj.getReversalPosting()%>"/>
		<input type="hidden" id="txtAdjCalcPool" value="<%=vObjAdj.getCalcPool()%>"/>
		<input type="hidden" id="enableApplyAll" value="<%=vObjAdj.isEnableApplyAll()%>"/>
		<input type="hidden" id="txtLeBAssetPlStart" value="<%=leBookVb.getAssetPlStart()%>"/>
		<input type="hidden" id="txtLeBAssetPlEnd" value="<%=leBookVb.getAssetPlEnd()%>"/>
		<input type="hidden" id="txtLeBLiabilityPlStart" value="<%=leBookVb.getLiabilityPlStart()%>"/>
		<input type="hidden" id="txtLeBLiabilityPlEnd" value="<%=leBookVb.getLiabilityPlEnd()%>"/>
		
		<input type="hidden" id="txtInterestBasis"  value="<%=interestBasisCur == 0?"":interestBasisCur%>"/>
		<input type="hidden" id="txtDrPoolRate"  value="<%=debitPoolRateTmp%>"/>
		<input type="hidden" id="txtCrPoolRate"  value="<%=creditPoolRateTmp%>"/>
		
		<input type="hidden" id="txtBsGlDrPoolRate"  value="<%=bsgldebitPoolRateTmp%>"/>
		<input type="hidden" id="txtBsGlCrPoolRate"  value="<%=bsglcreditPoolRateTmp%>"/>
		
		<input type="hidden" id="txtPeriodControlsReporingDate"  value="<%=periodControlsReporingDate%>"/>
		<input type="hidden" id="txtPeriodContrNoOfDaysInMonth"  value="<%=periodContrNoOfDaysInMonth%>>"/>
		<input type="hidden" id="txtPeriodContrNoOfDaysInYear"  value="<%=periodContrNoOfDaysInYear%>"/>
		
		<input type="hidden" id="htxtPendContractId" value="<%=vObjCurrPendStaticData.getContractId()%>"/>
		<input type="hidden" id="htxtPendCustomerId" value="<%=vObjCurrPendStaticData.getCustomerId()%>"/>
		<input type="hidden" id="htxtPendCustomerIdMgt" value="<%=vObjCurrPendStaticData.getCustomerIdMgt()%>"/>
		<input type="hidden" id="htxtPendOfficeAccount" value="<%=vObjCurrPendStaticData.getOfficeAccount()%>"/>
		<input type="hidden" id="htxtPendBsGl" value="<%=vObjCurrPendStaticData.getBsGl()%>"/>
		<input type="hidden" id="htxtPendPlGl" value="<%=vObjCurrPendStaticData.getPlGl()%>"/>
		<input type="hidden" id="htxtPendGlenrichId" value="<%=vObjCurrPendStaticData.getGlEnrichId()%>"/>
		<input type="hidden" id="htxtPendPoolCode" value="<%=vObjCurrPendStaticData.getPoolCode()%>"/>
		<input type="hidden" id="htxtPendVisionSbu" value="<%=vObjCurrPendStaticData.getVisionSbu()%>"/>
		<input type="hidden" id="htxtPendVisionOuc" value="<%=vObjCurrPendStaticData.getVisionOuc()%>"/>
		<input type="hidden" id="htxtPendAccountOfficer" value="<%=vObjCurrPendStaticData.getAccountOfficer()%>"/>
		<input type="hidden" id="htxtPendCostCenter" value="<%=vObjCurrPendStaticData.getCostCenter()%>"/>
		<input type="hidden" id="htxtPendMisCurrency" value="<%=vObjCurrPendStaticData.getMisCurrency()%>"/>
		<input type="hidden" id="hlstPendAccrualStatus" value="<%=vObjCurrPendStaticData.getAccrualStatus()%>"/>
		<input type="hidden" id="htxtPendCreditLine" value="<%=vObjCurrPendStaticData.getCreditLine()%>"/>
		<input type="hidden" id="htxtPendFinancialAttribute1" value="<%=vObjCurrPendStaticData.getFinancialAttribute1()%>"/>
		<input type="hidden" id="htxtPendFinancialAttribute2" value="<%=vObjCurrPendStaticData.getFinancialAttribute2()%>"/>
		<input type="hidden" id="htxtPendFinancialAttribute3" value="<%=vObjCurrPendStaticData.getFinancialAttribute3()%>"/>	
		
		<input type="hidden" id="htxtCurrPendContractId" value="<%=vObjCurrPendStaticData.getContractId()%>"/>
		<input type="hidden" id="htxtCurrPendCustomerId" value="<%=vObjCurrPendStaticData.getCustomerId()%>"/>
		<input type="hidden" id="htxtCurrPendCustomerIdMgt" value="<%=vObjCurrPendStaticData.getCustomerIdMgt()%>"/>
		<input type="hidden" id="htxtCurrPendOfficeAccount" value="<%=vObjCurrPendStaticData.getOfficeAccount()%>"/>
		<input type="hidden" id="htxtCurrPendBsGl" value="<%=vObjCurrPendStaticData.getBsGl()%>"/>
		<input type="hidden" id="htxtCurrPendPlGl" value="<%=vObjCurrPendStaticData.getPlGl()%>"/>
		<input type="hidden" id="htxtCurrPendGlenrichId" value="<%=vObjCurrPendStaticData.getGlEnrichId()%>"/>
		<input type="hidden" id="htxtCurrPendPoolCode" value="<%=vObjCurrPendStaticData.getPoolCode()%>"/>
		<input type="hidden" id="htxtCurrPendVisionSbu" value="<%=vObjCurrPendStaticData.getVisionSbu()%>"/>
		<input type="hidden" id="htxtCurrPendVisionOuc" value="<%=vObjCurrPendStaticData.getVisionOuc()%>"/>
		<input type="hidden" id="htxtCurrPendAccountOfficer" value="<%=vObjCurrPendStaticData.getAccountOfficer()%>"/>
		<input type="hidden" id="htxtCurrPendCostCenter" value="<%=vObjCurrPendStaticData.getCostCenter()%>"/>
		<input type="hidden" id="htxtCurrPendMisCurrency" value="<%=vObjCurrPendStaticData.getMisCurrency()%>"/>
		<input type="hidden" id="hlstCurrPendAccrualStatus" value="<%=vObjCurrPendStaticData.getAccrualStatus()%>"/>
		<input type="hidden" id="htxtCurrPendCreditLine" value="<%=vObjCurrPendStaticData.getCreditLine()%>"/>
		<input type="hidden" id="htxtCurrPendFinancialAttribute1" value="<%=vObjCurrPendStaticData.getFinancialAttribute1()%>"/>
		<input type="hidden" id="htxtCurrPendFinancialAttribute2" value="<%=vObjCurrPendStaticData.getFinancialAttribute2()%>"/>
		<input type="hidden" id="htxtCurrPendFinancialAttribute3" value="<%=vObjCurrPendStaticData.getFinancialAttribute3()%>"/>
		
		<input type="hidden" id="AdjSource" name="adjSource" value="<%=finAdjPostingsVb.getAdjSource()%>"/>
		<input type="hidden" id="txtStrResult" value="<%=strResult%>"/>
		
		
<% if (finAdjPostingsVb.getTotalRows() >= 1){%>
	<table border="0" id="tableID" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;padding-top:0px">
   	<tr class="row1">
    	<td width="90%" style="visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(finAdjPostingsVb.getCurrentPage() > 1 && actionType!="applyAll"){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPagePostings(-1,'MovePrevious')" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if (finAdjPostingsVb.getCurrentPage() < totalRows && actionType!="applyAll"){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPagePostings(1,'MoveNext');" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (finAdjPostingsVb.getTotalRows() > intDisplaySize)
    		finAdjPostingsVb.setTotalRows(intDisplaySize);%>
   </tr>
   <tr>
			<td colspan="8" id="tdID" style="padding-top:0px"><div id="hrcol"></div></td>
	</tr>
 </table>
<%}%>		
		
  <table width="100%" id="tableID">
	<tbody>
	<tr>
		<td nowrap ><message:message code="yearMonth" />&nbsp;<span style="color:red;">*</span></td>
		 <td >
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=finAdjPostingsVb.getYearMonth()%>"  id="txtYearMonth" name="yearMonth" class=" x-form-text x-form-field">
		<%if(actionType == "Save"){%>
				<%if(finAdjHeadersVb.getStatus().equalsIgnoreCase("E")){ %>
					<a onclick="fnErrorRecord()" style="color: red;text-decoration: underline;cursor: pointer;"><message:message code="errors" /></a>
				<%}else if(finAdjHeadersVb.getStatus().equalsIgnoreCase("W")){%>
					<a onclick="fnErrorRecord()" style="color: blue;text-decoration: underline;cursor: pointer;"><message:message code="warnings" /></a>	
		<%}}%>
		</td>
		<td nowrap><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td >
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getCountry()%>" name="country" id="txtCountry"  class=" x-form-text x-form-field">
		</td>
		<td nowrap><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" readonly="readonly"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="adjustmentSource" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
	       <select class="chosen-select" name="adjSources" id="lstAdjSourcePosting" style="width:191px;" disabled="true">
	      	 <option value="-1"><message:message code="select" /></option>
	       		<% 
	       			for (Ctr = 0; Ctr < finAdjSource.size(); Ctr++){
	    	   			vObjAlphaTab = (AlphaSubTabVb) finAdjSource.get(Ctr);
							if (finAdjPostingsVb.getAdjSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="adjustmentReference" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=finAdjPostingsVb.getAdjReference()%>"  id="txtAdjReference" name="adjReference" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="adjustmentId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;text-align:right" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getAdjId()%>" id="txtAdjId" name="adjId" class=" x-form-text x-form-field">
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="supplement" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" readonly="readonly"
			value="<%=finAdjPostingsVb.getSupplement()%>" id="txtSupplement" name="supplement" class=" x-form-text x-form-field">
		</td>
	</tr>   
	</tbody>
</table>
  <table width="100%" id="tableID" style="padding-top: 0px">
	<tbody>  
	<tr>
		<td colspan="8" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
		<td colspan="4"><h1 style="font-size:12px;color: #29ABE1 !important"><message:message code="postingDetails"/></h1></td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="sequenceFA" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="6"  value="<%=vObjAdj.getSequenceFa()%>"  id="txtSequenceFa" name="sequenceFa" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="sequenceFM" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;text-align: right;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=vObjAdj.getSequenceFm()%>" id="txtSequenceFm" name="sequenceFm" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="reversalPosting" /></td>
		<td id="tdID">
	       <select class='chosen-select'  name="reversalPosting" id="lstReversalPosting" style="width:188px;" disabled="true">
	      <% for (Ctr = 0; Ctr < revFlagAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) revFlagAC.get(Ctr);
				if (vObjAdj.getReversalPosting() == vObjAlphaTab.getAlphaSubTab()){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option Selected value = "N" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="valueDate" /></td>
		<td id="tdID" nowrap> 
		<input class=" x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" style="width: 180px;" value="<%=vObjAdj.getValueDate()%>"
		 name="valueDate" id="txtValueDate" maxlength=10>
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="associatedGL" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="12"  value="<%=vObjAdj.getAssociatedGl()!=null?vObjAdj.getAssociatedGl():""%>"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			onblur ="enableIntrestRate()" onfocus="enableIntrestRate()" id="txtAssociatedGl" name="associatedGl" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" style="cursor: default;" class="magimg" id="txtImgAssociatedGl"/>
		</td>
		<td nowrap id="tdID"><message:message code="interestRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"
			onfocus="replaceingComma(event);enableIntrestRate()" onblur="extractNumber(this,3,7,false);fnAddComma(this, 7);validateinterestRate();"  
			onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,3,7,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
			maxlength="12"  value="<%=vObjAdj.getInterestRate()!=null?vObjAdj.getInterestRate():""%>" id="txtInterestRate" name="interestRate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="calcPool" /></td>
		<td  id="tdID">
	       <select class='chosen-select'  name="calcPool" id="lstCalcPool" style="width:188px;" disabled="disabled" onchange="enableRate();">
	       	   <% for (Ctr = 0; Ctr < calcAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) calcAC.get(Ctr);
				if (vObjAdj.getCalcPool().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="rate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align: right;" autocomplete="off" size="25" readonly="readonly"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,3,7,false);fnAddComma(this, 7);" 
			onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,3,7,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
			maxlength="12" value="<%=vObjAdj.getCalcPoolRate()!=null?vObjAdj.getCalcPoolRate():""%>" id="txtCalcPoolRate" name="calcPoolRate" class=" x-form-text x-form-field">
		</td>
		
	</tr>     
	<tr>
		<td colspan="8" id="tdID"><div id="hrcol"></div></td>
	</tr>
	</tbody>
 </table>
	<div id="tabs1" style="margin-top:6px;margin-left:10px;">
		<div id="detailsFunction" class="x-hide-display" style="width: 55%;">
	
			<table width="100%" id="tableID">
				<tbody> 
					<tr class="txt" >
		     			<td style="width:1.7%" class="txt">&nbsp;</td>
				        <td class="centerheading" width="5%" height="19px"><b><message:message code="adjustments" /></b></td>
				        <td class="centerheading" width="5%" height="19px"><b><message:message code="original" /></b></td>
	  				</tr>
	  			</tbody>
  			</table>
		  	<div style="height: 88%;overflow: auto;">
			<div style="height:200px">
				<table width="100%" id="tableID" style="padding-top: 0px">
				<tbody>
				<tr>
					<td nowrap id="tdID"><message:message code="ContractId" />&nbsp;</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
						onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
						maxlength="20" value="<%=vObjAdj.getContractId()!=null?vObjAdj.getContractId():""%>" id="txtAdjContractId" name="contractId" class=" x-form-text x-form-field">
					 </td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
						maxlength="20"  value="<%=vObjOrg.getContractId()!=null?vObjOrg.getContractId():""%>"  id="txtOrgContractId" class=" x-form-text x-form-field">
					 </td>
				</tr>
						
				<tr>
					<td nowrap id="tdID"><message:message code="customerId" /></td>
					<td id="tdID">
						<input type="text" readonly="readonly" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="14" style="width: 200px;text-transform: uppercase;" 
						autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCustomerId()!=null?vObjAdj.getCustomerId():""%>" name="customerId" id="txtAdjCustomerId">
						<img src="resources/themes/images/nav_screen_23.png" id="txtAdjImgCustomerId" class="magimg"/>
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right;text-transform: uppercase;" autocomplete="off" size="25"  readonly="readonly"
						maxlength="14"  value="<%=vObjOrg.getCustomerId()!=null?vObjOrg.getCustomerId():""%>"  id="txtOrgCustomerId"  class=" x-form-text x-form-field">
					</td>
				</tr>
				
				<tr>
					<td nowrap id="tdID" style="padding-top: 10Px;"><message:message code="customerIdMgt" /></td>
						<td id="tdID">
						<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 200px;text-transform: uppercase;" 
						autocomplete="off" readonly="readonly" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCustomerIdMgt()!=null?vObjAdj.getCustomerIdMgt():""%>" id="txtAdjCustomerIdMgt" name="customerIdMgt">
						<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="txtAdjImgCustomerIdMgt"/>
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right;text-transform: uppercase;" autocomplete="off" size="25"  readonly="readonly"
						maxlength="14"  value="<%=vObjOrg.getCustomerIdMgt()!=null?vObjOrg.getCustomerIdMgt():""%>"  id="txtOrgCustomerIdMgt"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="officeAccount" />&nbsp;</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
						onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
						maxlength="20" value="<%=vObjAdj.getOfficeAccount()!=null?vObjAdj.getOfficeAccount():""%>" id="txtAdjOfficeAccount" name="officeAccount" class=" x-form-text x-form-field">
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right;text-transform: " autocomplete="off" size="25"  readonly="readonly"
						maxlength="20"  value="<%=vObjOrg.getOfficeAccount()!=null?vObjOrg.getOfficeAccount():""%>"  id="txtOrgOfficeAccount"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdBsGl" style="padding-top: 10Px;"><message:message code="bsGL" /></td>
					<td id="tdID">
						<input type="text" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" style="width: 200px;text-transform: uppercase;" 
						autocomplete="off" readonly="readonly" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getBsGl()!=null?vObjAdj.getBsGl():""%>" id="txtAdjBsGl" name="bsGl">
						<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="txtAdjImgBsGl"/>
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right;text-transform: uppercase;" autocomplete="off" size="25"  readonly="readonly"
						maxlength="12"  value="<%=vObjOrg.getBsGl()!=null?vObjOrg.getBsGl():""%>"  id="txtOrgBsGl"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdPlGl" style="padding-top: 10Px;"><message:message code="plGL" /></td>
					<td id="tdID">
						<input type="text" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" style="width: 200px;" 
						autocomplete="off" readonly="readonly" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getPlGl()!=null?vObjAdj.getPlGl():""%>" id="txtAdjPlGl" name="plGl">
						<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="txtAdjImgPlGl"/>
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
						maxlength="12"  value="<%=vObjOrg.getPlGl()!=null?vObjOrg.getPlGl():""%>"  id="txtOrgPlGl"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="glEnrichId" />&nbsp;</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
						onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
						maxlength="4" value="<%=vObjAdj.getGlEnrichId()!=null?vObjAdj.getGlEnrichId():""%>" id="txtAdjGlEnrichId" name="glEnrichId" class=" x-form-text x-form-field">
					<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="txtAdjImgGlEnrichId"/>
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
						maxlength="4"  value="<%=vObjOrg.getGlEnrichId()!=null?vObjOrg.getGlEnrichId():""%>"  id="txtOrgGlEnrichId"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="poolCode" /></td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-transform: uppercase" autocomplete="off" size="25" 
						onblur="fnEnterAlphaNumber(event, this);" readonly="readonly" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
						maxlength="6" value="<%=vObjAdj.getPoolCode()!=null?vObjAdj.getPoolCode():""%>" id="txtAdjPoolCode" name="poolCode" class=" x-form-text x-form-field">
						<img src="resources/themes/images/nav_screen_23.png" id="txtAdjImgPoolCode" class="magimg" />
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
						maxlength="6"  value="<%=vObjOrg.getPoolCode()!=null?vObjOrg.getPoolCode():""%>"  id="txtOrgPoolCode"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="visionSBU" /></td>
					<td id="tdID">
				      <select class='chosen-select'  name="visionSbu" id="lstAdjVisionSbu" style="width:208px;" disabled="disabled">
					       <option  value="-1"><message:message code="select"/></option>
					    <% for (Ctr = 0; Ctr < visionSbuArrayC.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) visionSbuArrayC.get(Ctr);
							if(ValidationUtil.isValid(vObjAdj.getVisionSbu())){%>
								<option <%if (vObjAdj.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
						</select>
					</td>
					<td id="tdID">
				       <select class='chosen-select' name="" id="lstOrgVisionSbu" style="width:208px;" disabled="disabled">
					       <option  value="-1"><message:message code="select"/></option>
				      <% for (Ctr = 0; Ctr < visionSbuArrayC.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) visionSbuArrayC.get(Ctr);
							if (vObjOrg.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
						</select>
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="visionOUC" /></td>
					<td id="tdID">
						<input class="x-form-text x-form-field" type="text"  autocomplete="off" name="visionOuc" style="width: 200px;text-transform: uppercase;" 
						maxlength="10" readonly="readonly" id="txtAdjVisionOuc" value="<%=vObjAdj.getVisionOuc()!=null?vObjAdj.getVisionOuc():""%>" 
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);">
						<img src="images/nav_screen_23.png" id="txtAdjImgVisionOuc" class="magimg"/>
					</td>
					
					
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
						maxlength="10"  value="<%=vObjOrg.getVisionOuc()!=null?vObjOrg.getVisionOuc():""%>"  id="txtOrgVisionOuc"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdOriginalOuc" style="padding-top: 10Px;"><message:message code="originalOUC" /></td>
					<td id="tdID">
						<input type="text" readonly="readonly" style="width: 200px;text-transform: uppercase" autocomplete="off" size="25" 
						onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" 
						maxlength="10" value="<%=vObjAdj.getOriginalOuc()!=null?vObjAdj.getOriginalOuc():""%>" id="txtAdjOriginalOuc" name="originalOuc" class=" x-form-text x-form-field">
						<img src="resources/themes/images/nav_screen_23.png" id='txtAdjImgOriginalOuc' class="magimg"/>
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
						maxlength="10"  value="<%=vObjOrg.getOriginalOuc()!=null?vObjOrg.getOriginalOuc():""%>"  id="txtOrgOriginalOuc"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="accountOfficer" /></td>
					<td id="tdID">
						<input type="text" readonly="readonly" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 200px;text-transform: uppercase;" 
						autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getAccountOfficer()!=null?vObjAdj.getAccountOfficer():""%>" id="txtAdjAccountOfficer" name="accountOfficer">
						<img src="resources/themes/images/nav_screen_23.png" id='txtAdjImgAccountOfficer' class="magimg"/>
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
						maxlength="15"  value="<%=vObjOrg.getAccountOfficer()!=null?vObjOrg.getAccountOfficer():""%>"  id="txtOrgAccountOfficer"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="costCenter" /></td>
					<td id="tdID">
						<input type="text" readonly="readonly" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 200px;text-transform: uppercase;" 
						autocomplete="off" maxlength="10" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getCostCenter()!=null?vObjAdj.getCostCenter():""%>" id="txtAdjCostCenter" name="costCenter">
						<img src="resources/themes/images/nav_screen_23.png" id='txtAdjImgCostCenter' class="magimg"/>
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right;text-transform: uppercase;" autocomplete="off" size="25"  readonly="readonly"
						maxlength="10"  value="<%=vObjOrg.getCostCenter()!=null?vObjOrg.getCostCenter():""%>"  id="txtOrgCostCenter"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="currency" /></td>
					<td id="tdID">
						<input type="text" readonly="readonly" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" maxlength="3" style="width: 200px;text-transform: uppercase;" autocomplete="off" size="20" 
						class=" x-form-text x-form-field" value="<%=vObjAdj.getCurrency()!=null?vObjAdj.getCurrency():""%>" name="currency" id="txtAdjCurrency">
						<img src="resources/themes/images/nav_screen_23.png" id="txtAdjImgCurrency" class="magimg"/>
					</td>
					
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right;text-transform: uppercase;" autocomplete="off" size="25"  readonly="readonly"
						maxlength="3"  value="<%=vObjOrg.getCurrency()!=null?vObjOrg.getCurrency():""%>"  id="txtOrgCurrency"  class=" x-form-text x-form-field">
					</td>
				</tr>
				
				<tr>
					<td nowrap id="tdID"><message:message code="misCurrencyMIS" /></td>
					<td id="tdID">
						<input type="text" readonly="readonly" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event, this);" maxlength="3"
						style="width: 200px;text-transform: uppercase;" autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=vObjAdj.getMisCurrency()!=null?vObjAdj.getMisCurrency():""%>" 
						name="misCurrency" id="txtAdjMisCurrency">
						<img src="resources/themes/images/nav_screen_23.png" id="txtAdjImgMisCurrency" class="magimg" />
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right;text-transform: uppercase;" autocomplete="off" size="25"  readonly="readonly"
						maxlength="3"  value="<%=vObjOrg.getMisCurrency()!=null?vObjOrg.getMisCurrency():""%>"  id="txtOrgMisCurrency"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="accrualStatus" /></td>
					<td id="tdID">
				       <select class='chosen-select' name="accrualStatus" id="lstAdjAccrualStatus" style="width:208px;" disabled="true">
				       <option  value="-1"><message:message code="select"/></option>
				      <% for (Ctr = 0; Ctr < accrualStatusArrayC.size(); Ctr++){
						vObjNumTab = (NumSubTabVb) accrualStatusArrayC.get(Ctr);
						if(ValidationUtil.isValid(vObjAdj.getAccrualStatus()) && Integer.parseInt(vObjAdj.getAccrualStatus()) != -1){%>
							<option <%if (Integer.parseInt(vObjAdj.getAccrualStatus()) == vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					  <%}}%>
							</select>
					</td>
					  <td id="tdID">
				       <select class='chosen-select' name="" id="lstOrgAccrualStatus" style="width:208px;" disabled="true">
				       <option  value="-1"><message:message code="select"/></option>
					      <% for (Ctr = 0; Ctr < accrualStatusArrayC.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) accrualStatusArrayC.get(Ctr);
							if(ValidationUtil.isValid(vObjOrg.getAccrualStatus()) && Integer.parseInt(vObjOrg.getAccrualStatus())!=-1){%>
							<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						  <%}}%>
					</select>
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="creditLine" />&nbsp;</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
						onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);"
						maxlength="11" value="<%=vObjAdj.getCreditLine()!=null?vObjAdj.getCreditLine():""%>" id="txtAdjCreditLine"  class=" x-form-text x-form-field">
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
						maxlength="11"  value="<%=vObjOrg.getCreditLine()!=null?vObjOrg.getCreditLine():""%>"  id="txtOrgCreditLine"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="sourceId" /></td>
					<td id="tdID">
				        <select class='chosen-select' name="sourceId" id="lstAdjSourceId" style="width:208px;" disabled="disabled">
				       <option  value="-1"><message:message code="select"/></option>
				     		<% for (Ctr = 0; Ctr < sourceIdArrayC.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) sourceIdArrayC.get(Ctr);
							if(ValidationUtil.isValid(vObjAdj.getSourceId()) && Integer.parseInt(vObjAdj.getSourceId()) != -1){%>
							<option <%if (Integer.parseInt(vObjAdj.getSourceId()) == vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}}%>
						</select>
					</td>
					 <td id="tdID">
				       <select class='chosen-select'  name="" id="lstOrgSourceId" style="width:208px;" disabled="disabled">
				       <option  value="-1"><message:message code="select"/></option>
				     		<% for (Ctr = 0; Ctr < sourceIdArrayC.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) sourceIdArrayC.get(Ctr);
							if(ValidationUtil.isValid(vObjOrg.getSourceId()) && Integer.parseInt(vObjOrg.getSourceId()) != -1){%>
							<option <%if (Integer.parseInt(vObjOrg.getSourceId()) == vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}}%>
						</select>
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="recordType" /></td>
					<td id="tdID">
				       <select class='chosen-select' name="recordType" id="lstAdjRecordType" style="width:208px;" disabled="disabled">
				       <option  value="-1"><message:message code="select"/></option>
				     	<% for (Ctr = 0; Ctr < recordTypeArrayC.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) recordTypeArrayC.get(Ctr);
							if(ValidationUtil.isValid(vObjAdj.getRecordType()) && Integer.parseInt(vObjAdj.getRecordType()) != -1){%>
							<option <%if (Integer.parseInt(vObjAdj.getRecordType()) == vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
					</td>
					<td id="tdID">
				       <select class='chosen-select'  name="" id="lstOrgRecordType" style="width:208px;" disabled="disabled">
				       <option value="-1"><message:message code="select"/></option>
				     	<% for (Ctr = 0; Ctr < recordTypeArrayC.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) recordTypeArrayC.get(Ctr);
							if(ValidationUtil.isValid(vObjOrg.getRecordType()) && Integer.parseInt(vObjOrg.getRecordType()) != -1){%>
								<option <%if (Integer.parseInt(vObjOrg.getRecordType()) == vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="finAttr1" />&nbsp;</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
						onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" name="financialAttribute1"
						maxlength="12" value="<%=vObjAdj.getFinancialAttribute1()!=null?vObjAdj.getFinancialAttribute1():""%>" id="txtAdjFinancialAttribute1"  class=" x-form-text x-form-field">
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
						maxlength="12"  value="<%=vObjOrg.getFinancialAttribute1()!=null?vObjOrg.getFinancialAttribute1():""%>"  id="txtOrgFinancialAttribute1"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="finAttr2" />&nbsp;</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
						onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" name="financialAttribute2"
						maxlength="12" value="<%=vObjAdj.getFinancialAttribute2()!=null?vObjAdj.getFinancialAttribute2():""%>" id="txtAdjFinancialAttribute2"  class=" x-form-text x-form-field">
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly" 
						maxlength="12"  value="<%=vObjOrg.getFinancialAttribute2()!=null?vObjOrg.getFinancialAttribute2():""%>"  id="txtOrgFinancialAttribute2"  class=" x-form-text x-form-field">
					</td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="finAttr3" />&nbsp;</td>
					 <td id="tdID">
						<input type="text"  style="width: 200px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
						onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" name="financialAttribute3"
						maxlength="12" value="<%=vObjAdj.getFinancialAttribute3()!=null?vObjAdj.getFinancialAttribute3():""%>" id="txtAdjFinancialAttribute3"  class=" x-form-text x-form-field">
					</td>
					 <td id="tdID">
						<input type="text" style="width: 200px;text-align:right" autocomplete="off" size="25"  readonly="readonly"
						maxlength="12"  value="<%=vObjOrg.getFinancialAttribute3()!=null?vObjOrg.getFinancialAttribute3():""%>"  id="txtOrgFinancialAttribute3"  class=" x-form-text x-form-field">
					</td>
				</tr>
						</tbody>
					</table>
				</div>
				</div>
				</div>
	
	    <div id="balanceFunction" class="x-hide-display" style="width: 100%;">
			<table width="85%" id="tableID">
			<tbody>
				<tr class="txt" >
	     			<td style="width:1.8%" class="txt">&nbsp;</td>
			        <td class="centerheading" width="4%" height="19px"><b><message:message code="adjustments" /></b></td>
			        <td class="centerheading" width="4%" height="19px"><b><message:message code="newBalances" /></b></td>
			        <td class="centerheading" width="4%" height="19px"><b><message:message code="originalBalances" /></b></td>
			        <td class="centerheading" width="4%" height="19px"><b><message:message code="pendingAuthorisation" /></b></td>
  				</tr>	 
		<tr>
		</tbody>
		</table>
		<div style="height: 82%;overflow: auto;">
		<div style="height:200px">
		<table width="86%" id="tableID" style="padding-top: 0px">
			<tbody>
			
		<tr>
		<td nowrap id="tdID"><message:message code="eopBalance" />&nbsp;</td>
		 <td id="tdID">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25" readonly="readonly"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,18,5,false);fnAddComma(this, 5);fnCaculateNewBalance('EOP');" onchange="fnCaculateNewBalance('EOP');" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onKeyUp="extractNumber(this,18,5,true);blockNonNumbers(this, event, true, true);addZeroDecimal(this)"
			maxlength="24" value="<%=vObjAdj.getEopBalanceLcy()%>" id="txtAdjEopBalanceLcy" name="eopBalanceLcy" class=" x-form-text x-form-field">
			<input type="hidden" id="htxtAdjEopBalanceLcy" value="<%=vObjAdj.getEopBalanceLcy()%>"/>
		</td>
		 <td id="tdID">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=finAdjPostingsVb.getEopBalanceLcy()%>"  id="txtNewEopBalanceLcy" name="newEopBalanceLcy" class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=vObjOrg.getEopBalanceLcy()%>"  id="txtOrgEopBalanceLcy" name="orgEopBalanceLcy" class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=!vObjPend.getEopBalanceLcy().equalsIgnoreCase("0")?vObjPend.getEopBalanceLcy():"0.00000"%>"  id="txtPendEopBalanceLcy" name="pendEopBalanceLcy" class=" x-form-text x-form-field">
		</td>
		
	</tr>
	
	<tr>
		<td nowrap id="tdID" style="padding-top: 1px"><message:message code="profit/loss" />&nbsp;</td>
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25" readonly="readonly"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,18,5,false);fnAddComma(this, 5);fnCaculateNewBalance('PL');" onchange="fnCaculateNewBalance('PL');" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onKeyUp="extractNumber(this,18,5,true);blockNonNumbers(this, event, true, true);addZeroDecimal(this)"
			maxlength="24" value="<%=vObjAdj.getProfitLossLcy()%>" id="txtAdjProfitLossLcy" name="profitLossLcy" class=" x-form-text x-form-field">
			<input type="hidden" style="display: none;" id="htxtAdjProfitLossLcy" value="<%=vObjAdj.getProfitLossLcy()%>"/>	
		</td>
		
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=finAdjPostingsVb.getProfitLossLcy()%>"  id="txtNewProfitLossLcy" name="newProfitLossLcy" class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=vObjOrg.getProfitLossLcy()%>"  id=txtOrgProfitLossLcy name="orgProfitLossLcy" class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=!vObjPend.getProfitLossLcy().equalsIgnoreCase("0")?vObjPend.getProfitLossLcy():"0.00000"%>"  id="txtPendProfitLossLcy" name="pendProfitLossLcy" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID" style="padding-top: 7px"><message:message code="avgDr" />&nbsp;</td>
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25" readonly="readonly"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,18,5,false);fnAddComma(this, 5);fnCaculateNewBalance('AVGDB');" onchange="fnCaculateNewBalance('AVGDB');" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onKeyUp="extractNumber(this,18,5,true);blockNonNumbers(this, event, true, true);addZeroDecimal(this)"
			maxlength="24" value="<%=vObjAdj.getAvgBalanceDrLcy()%>" id="txtAdjAvgBalanceDrLcy" name="avgBalanceDrLcy" class=" x-form-text x-form-field">
			<input hidden="hidden" style="display: none;" value="<%=vObjAdj.getAvgBalanceDrLcy()%>" id="htxtAdjAvgBalanceDrLcy">
		</td>
		
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=finAdjPostingsVb.getAvgBalanceDrLcy()%>"  id="txtNewAvgBalanceDrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=vObjOrg.getAvgBalanceDrLcy()%>"  id="txtOrgAvgBalanceDrLcy"  class=" x-form-text x-form-field">
		</td>
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=!vObjPend.getAvgBalanceDrLcy().equalsIgnoreCase("0")?vObjPend.getAvgBalanceDrLcy():"0.00000"%>"  id="txtPendAvgBalanceDrLcy"  class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-top: 7px"><message:message code="avgCr" />&nbsp;</td>
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25" readonly="readonly"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,18,5,false);fnAddComma(this, 5);fnCaculateNewBalance('AVGCR');" onchange="fnCaculateNewBalance('AVGCR');" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onKeyUp="extractNumber(this,18,5,true);blockNonNumbers(this, event, true, true);addZeroDecimal(this)"
			maxlength="24" value="<%=vObjAdj.getAvgBalanceCrLcy()%>" id="txtAdjAvgBalanceCrLcy" name="avgBalanceCrLcy" class=" x-form-text x-form-field">
			<input hidden="hidden" style="display: none;" value="<%=vObjAdj.getAvgBalanceCrLcy()%>" id="htxtAdjAvgBalanceCrLcy">
		</td>
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=finAdjPostingsVb.getAvgBalanceCrLcy()%>"  id="txtNewAvgBalanceCrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=vObjOrg.getAvgBalanceCrLcy()%>"  id="txtOrgAvgBalanceCrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=!vObjPend.getAvgBalanceCrLcy().equalsIgnoreCase("0")?vObjPend.getAvgBalanceCrLcy():"0.00000"%>"  id="txtPendAvgBalanceCrLcy"  class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-top: 7px"><message:message code="floatingPoolDr" />&nbsp;</td>
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25" readonly="readonly" name="floatingPoolDrLcy"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,18,5,false);fnAddComma(this, 5);fnCaculateNewBalance('FPDB');" onchange="fnCaculateNewBalance('FPDB');" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onKeyUp="extractNumber(this,18,5,true);blockNonNumbers(this, event, true, true);addZeroDecimal(this)"
			maxlength="24" value="<%=vObjAdj.getFloatingPoolDrLcy()%>" id="txtAdjFloatingPoolDrLcy"  class=" x-form-text x-form-field">
		<input hidden="hidden" style="display: none;" value="<%=vObjAdj.getFloatingPoolDrLcy()%>" id="htxtAdjFloatingPoolDrLcy">	
		</td>
		
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=finAdjPostingsVb.getFloatingPoolDrLcy()%>"  id="txtNewFloatingPoolDrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=vObjOrg.getFloatingPoolDrLcy()%>"  id="txtOrgFloatingPoolDrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=!vObjPend.getFloatingPoolDrLcy().equalsIgnoreCase("0")?vObjPend.getFloatingPoolDrLcy():"0.00000"%>"  id="txtPendFloatingPoolDrLcy"  class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID" style="padding-top: 7px"><message:message code="floatingPoolCr" />&nbsp;</td>
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25" readonly="readonly" name="floatingPoolCrLcy"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,18,5,false);fnAddComma(this, 5);fnCaculateNewBalance('FPCR');" onchange="fnCaculateNewBalance('FPCR');" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onKeyUp="extractNumber(this,18,5,true);blockNonNumbers(this, event, true, true);addZeroDecimal(this)"
			maxlength="24" value="<%=vObjAdj.getFloatingPoolCrLcy()%>" id="txtAdjFloatingPoolCrLcy" name="floatingPoolCrLcy" class=" x-form-text x-form-field">
			<input hidden="hidden" style="display: none;" value="<%=vObjAdj.getFloatingPoolCrLcy()%>" id="htxtAdjFloatingPoolCrLcy">	
		</td>
		
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=finAdjPostingsVb.getFloatingPoolCrLcy()%>"  id="txtNewFloatingPoolCrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=vObjOrg.getFloatingPoolCrLcy()%>"  id="txtOrgFloatingPoolCrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=!vObjPend.getFloatingPoolCrLcy().equalsIgnoreCase("0")?vObjPend.getFloatingPoolCrLcy():"0.00000"%>"  id="txtPendFloatingPoolCrLcy"  class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-top: 7px"><message:message code="corresPoolDr" />&nbsp;</td>
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25" readonly="readonly" name="corresPoolDrLcy"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,18,5,false);fnAddComma(this, 5);fnCaculateNewBalance('CPDB');" onchange="fnCaculateNewBalance('CPDB');" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onKeyUp="extractNumber(this,18,5,true);blockNonNumbers(this, event, true, true);addZeroDecimal(this)"
			maxlength="24" value="<%=vObjAdj.getCorresPoolDrLcy()%>" id="txtAdjCorresPoolDrLcy"  class=" x-form-text x-form-field">
			<input hidden="hidden" style="display: none;" value="<%=vObjAdj.getCorresPoolDrLcy()%>" id="htxtAdjCorresPoolDrLcy">
		</td>
		
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=finAdjPostingsVb.getCorresPoolDrLcy()%>"  id="txtNewCorresPoolDrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=vObjOrg.getCorresPoolDrLcy()%>"  id="txtOrgCorresPoolDrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=!vObjPend.getCorresPoolDrLcy().equalsIgnoreCase("0")?vObjPend.getCorresPoolDrLcy():"0.00000"%>"  id="txtPendCorresPoolDrLcy"  class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID" style="padding-top: 7px"><message:message code="corresPoolCr" />&nbsp;</td>
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25" readonly="readonly" name="corresPoolCrLcy"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,18,5,false);fnAddComma(this, 5);fnCaculateNewBalance('CPCR');" onchange="fnCaculateNewBalance('CPCR');"
			onkeypress="return blockNonNumbers(this, event, true, true);" onKeyUp="extractNumber(this,18,5,true);blockNonNumbers(this, event, true, true);addZeroDecimal(this)"
			maxlength="24" value="<%=vObjAdj.getCorresPoolCrLcy()%>" id="txtAdjCorresPoolCrLcy"  class=" x-form-text x-form-field">
			<input hidden="hidden" style="display: none;" value="<%=vObjAdj.getCorresPoolCrLcy()%>" id="htxtAdjCorresPoolCrLcy">
		</td>
		
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=finAdjPostingsVb.getCorresPoolCrLcy()%>"  id="txtNewCorresPoolCrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=vObjOrg.getCorresPoolCrLcy()%>"  id="txtOrgCorresPoolCrLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=!vObjPend.getCorresPoolCrLcy().equalsIgnoreCase("0")?vObjPend.getCorresPoolCrLcy():"0.00000"%>"  id="txtPendCorresPoolCrLcy"  class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-top: 7px"><message:message code="reserveAssetCost" />&nbsp;</td>
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25" readonly="readonly" name="reserveAssetCostLcy"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,18,5,false);fnAddComma(this, 5);fnCaculateNewBalance('RAC');" onchange="fnCaculateNewBalance('RAC');" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onKeyUp="extractNumber(this,18,5,true);blockNonNumbers(this, event, true, true);addZeroDecimal(this)"
			maxlength="24" value="<%=vObjAdj.getReserveAssetCostLcy()%>" id="txtAdjReserveAssetCostLcy"  class=" x-form-text x-form-field">
			<input hidden="hidden" style="display: none;" value="<%=vObjAdj.getReserveAssetCostLcy()%>" id="htxtAdjReserveAssetCostLcy">
		</td>
		
		 <td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=finAdjPostingsVb.getReserveAssetCostLcy()%>"  id="txtNewReserveAssetCostLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  value="<%=vObjOrg.getReserveAssetCostLcy()%>"  id="txtOrgReserveAssetCostLcy"  class=" x-form-text x-form-field">
		</td>
		
		<td id="tdID" style="padding-top: 7px">
			<input type="text" style="width: 200px;text-align:right;padding-right:4px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="24"  data-ck="<%=vObjPend.getReserveAssetCostLcy().trim()%>" value="<%=!vObjPend.getReserveAssetCostLcy().equalsIgnoreCase("0")?vObjPend.getReserveAssetCostLcy():"0.00000"%>"  id="txtPendReserveAssetCostLcy"  class=" x-form-text x-form-field">
		</td>
	</tr>
	</tbody>
</table>
</div>
</div>
</div>

</div>
<% if (finAdjPostingsVb.getTotalRows() >= 1){%>
	<table border="0" id="tableID" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;padding-top: 5px">
   	<tr>
			<td colspan="8" id="tdID" style="padding-top: 0px"><div id="hrcol"></div></td>
	</tr>
   	<tr class="row1">
    	<td width="90%" style="visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(finAdjPostingsVb.getCurrentPage() > 1 &&actionType!="applyAll"){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPagePostings(-1,'MovePrevious')" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if (finAdjPostingsVb.getCurrentPage() < totalRows && actionType!="applyAll"){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPagePostings(1,'MoveNext');" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (finAdjPostingsVb.getTotalRows() > intDisplaySize)
    		finAdjPostingsVb.setTotalRows(intDisplaySize);%>
   </tr>
 </table>
<%}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmFinAdjPostings.elements.length;
				for (i=0;i<limit;i++) {
					if(actionType=="applyAll" || actionType=="Delete"){
						document.frmFinAdjPostings.elements[i].disabled = true;
					}
					else if(actionType!="applyAll" || actionType!="Delete"){
						document.frmFinAdjPostings.elements[i].disabled = false;
					}
				}
			</script>
<%}}%>
<%if("Save".equalsIgnoreCase(actionType) && "F".equalsIgnoreCase(strSeverity)){%>
<script>
	 fnInsert('InsertSave');
</script>
<%}%>
<!-- </div> -->
</form>
 </div>
	</div>
<div style="background-color: #D4EEF9 !important">	
<div id="bfrInsert">	
<table id="btnTable" border="0" width="550" align="center">
 <tr>
	<td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button clear" title="<message:message code="clear" />" onclick="fnClearPosting()"><message:message code="clear" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button query" title="<message:message code="query" />" onclick="fnSearch()"><message:message code="search" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button query" title="<message:message code="retrive" />" onclick="fnRetrive()"><message:message code="retrive" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button add" title="<message:message code="insert" />" onclick="fnInsert('Insert')"><message:message code="insert" /></a>
      </div>
    </td>
 </tr>
</table>
</div>
<div id="aftInsert" hidden="hidden" style="display: none">
<table id="btnTable" border="0" width="300" align="center">
 <tr>
	<td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button clear" title="<message:message code="clear" />" onclick="fnClearPosting()"><message:message code="clear" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button add" title="<message:message code="save" />" onclick="fnSave()"><message:message code="save" /></a>
      </div>
    </td>
</tr>
</table>
</div>
<%-- <%if(actionType == "Search"){%> --%>
<div id="aftSearchOneRec" hidden="hidden" style="display: none">
<table id="btnTableSearch" border="0" align="center">
 <tr>
	<td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button clear" title="<message:message code="clear" />" onclick="fnClearPosting()"><message:message code="clear" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgCopy" >
       <a href="#" class="button copy" title="<message:message code="copy" />" onclick="fnCopyPosting()"><message:message code="copy" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
   <td style="width:10%"></td>
    <td width="70" id="tdDelete" hidden="hidden" style="display: none"> 
      <div align="center" id="imgClose" >
       <a href="#" class="button delete" title="<message:message code="delete" />" onclick="fnDeleteRecord()"><message:message code="delete" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button add" title="<message:message code="save" />" onclick="fnSave()"><message:message code="save" /></a>
      </div>
    </td>
    <%if(finAdjPostingsVb.getTotalRows() > 1){%>
    <td style="width:10%"></td>
    <td width="90" id="tdApplyAll"> 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 52px" class="button query" title="<message:message code="applyAll" />" onclick="fnApplyAll()"><message:message code="applyAll" /></a>
      </div>
    </td>
    <%}%>
</tr>
</table>
</div>
<div id="copyFunc" hidden="hidden" style="display: none">
<table id="btnTable" border="0" width="300" align="center">
 <tr>
	<td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button clear" title="<message:message code="clear" />" onclick="fnClearPosting()"><message:message code="clear" /></a>
      </div>
    </td>
     <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button add" title="<message:message code="save" />" onclick="fnSave()"><message:message code="save" /></a>
      </div>
    </td>
  </tr>
</table>
</div>
<div id="saveFunc" hidden="hidden" style="display: none">
<table id="btnTableSave" border="0" width="270" align="center">
	<tr>
		<td style="width: 10%"></td>
		<td width="70" id="tdRejectrec">
			<div align="center" id="imgClose">
				<a href="#" style="width: 35px" class="button clear"
					title="<message:message code="clear" />"
					onclick="fnClearPosting()"><message:message code="clear" /></a>
			</div>
		</td>
		<td style="width: 10%"></td>
		<td width="70" id="tdRejectrec">
			<div align="center" id="imgClose">
				<a href="#" style="width: 35px" class="button reject"
					title="<message:message code="close" />" onclick="fnClose()"><message:message
						code="close" /></a>
			</div>
		</td>
		<td style="width: 10%"></td>
		<td width="70" id="tdDeleteSave" hidden="hidden"
			style="display: none">
			<div align="center" id="imgClose">
				<a href="#" style="width: 35px" class="button delete"
					title="<message:message code="delete" />"
					onclick="fnDeleteRecord()"><message:message code="delete" /></a>
				</div>
			</td>
		</tr>
	</table>
</div>
<div id="aftRetrieveOneRec" hidden="hidden" style="display: none">
	<table id="btnTableRetriev" border="0" width="400" align="center">
	 <tr>
		<td style="width:10%"></td>
	    <td width="70" id="tdRejectrec" > 
	      <div align="center" id="imgClose" >
       <a href="#" class="button clear" title="<message:message code="clear" />" onclick="fnClearPosting()"><message:message code="clear" /></a>
      </div>
    </td>
   <td style="width:10%" id="copyTd"></td>
    <td width="70" id="tdRetCopy" hidden="hidden" style="display: none;">
      <div align="center" id="imgCopy" >
       <a href="#" class="button copy" title="<message:message code="copy" />" onclick="fnCopyPosting()"><message:message code="copy" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button add" title="<message:message code="save" />" onclick="fnSave()"><message:message code="save" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdDeleteRet" hidden="hidden" style="display: none;"> 
      <div align="center" id="imgClose" >
       <a href="#" class="button delete" title="<message:message code="delete" />" onclick="fnDeleteRecord()"><message:message code="delete" /></a>
      </div>
    </td>
</tr>
</table>
</div>
</div>
<div id="SearchPopupdiv" class='x-hidden'></div>
<div id="RetrivePopupdiv" class='x-hidden'></div>
<style> 
 .centerheading {
  background-color:#CCC; 
  text-align: center;
 }
 #SearchPopupdiv{
  	background:#fff;
  	border:1px solid #999;
  	overflow: auto;
  	width:85%;
 }    
 #RetrivePopupdiv{
  	background:#fff;
  	border:1px solid #999;
  	overflow: auto;
  	height:100%;
  }
 .PopupWindow{
width:85%;
height:90%;
}
.slidingDiv1{
	z-index: 999;
}
#detailsFunction,#balanceFunction{
	height:200px;
	/*overflow:auto;*/
}
#dialog1Pop{
    background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 0%;
    width: 93%;
    z-index: 25;
    left:3%;
    border-right:6px solid #005a89;
    border-left:6px solid #005a89;
    border-bottom:6px solid #005a89;
	 border-top:none;    
}
input:disabled {
color:#CCC !important
}
ul.x-tab-strip-top{
background-image:none !important;
background-color:#FFFFFF !important;
border-bottom:0px solid #8db2e3;
}
#tab1 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
.x-tab-panel-header{
border:none !important;
}
.txtHighlight {
   color: #000000; 
   font-family:Arial;
   font-size: 12px;
   background-color:#EEE6CD;
}
.txt {
    color: #000000; 
   font-family:Arial;
   font-size: 12px;
}
ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
}
#hdID{
background-color: Red;
    margin: auto;
    padding-top: 2px;
    text-align: center;
    width: 200px;
}
#commonOverlayBody{
	background-color:#000;
	opacity:0.3;
	position: absolute;
	top:0;
	left:0;
	width: 100%;
	height:100%;
	z-index:22;
}
</style>
<script type="text/javascript">
hideProgressBar();
</script>
