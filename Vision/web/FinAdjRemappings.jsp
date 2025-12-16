<%@page import="com.vision.vb.FinAdjOffsetsVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.FinAdjRemapsWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.FinAdjRemapsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<%
	/* JSP Variables Initialisation */
	String actionType = "Clear";
	Boolean errorLable = false; 
	String strMakerName = "";
	String strResult = "";
	String strSeverity = "S";
	VisionUsersVb visionUsersVb = new VisionUsersVb();
	int Ctr = 0;
	String strVerifierName = "";
	ExceptionCode exceptionCode = null;
	FinAdjRemapsVb finAdjRemapsVb = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList faReasonCodeAC = null;
	ArrayList accrualStatusAC = null;
	ArrayList sourceIdAC = null;
	ArrayList recordTypeAC = null;
	ArrayList geoSubConcentrationCodeAC = null;
	ArrayList finAdjRemapStatusAC = null;
	ArrayList recordIAC = null;
	ArrayList visionSbuAC = null;
	ArrayList cbOrgCodeAC = null;
	ArrayList cbEcoActCodeAC = null;
	ArrayList relatedPartyAC = null;
	ArrayList countryAttribute1AC = null;
	ArrayList countryAttribute2AC = null;
	ArrayList naicsAttribute1AC = null;
	ArrayList naicsAttribute2AC = null;
	ArrayList portFolioTypeAC = null;
	ArrayList putCallIndAC = null;
	ArrayList hedgeTradeIndAC = null;
	ArrayList issueCatagryAC = null;
	ArrayList issueTypeAC = null;
	ArrayList issuePortFolioTypeAC = null;
	ArrayList quotedUnquotedAC = null;
	ArrayList optionTypeAC = null;
	ArrayList contractAttribute1AC = null;
	ArrayList contractAttribute2AC = null;
	ArrayList contractAttribute3AC = null;
	ArrayList postedStatusAC = null;
	ArrayList cbMajorPartyIndAC = null;
	ArrayList mrlAttrLevelAC = null;
	ArrayList frlAttrLevelAC = null;
	ArrayList productAttributeLevelsAC = null;
	ArrayList oucAttributeLevelsAC = null;

	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			faReasonCodeAC = (ArrayList) list.get(0);
			accrualStatusAC = (ArrayList) list.get(1);
			sourceIdAC = (ArrayList) list.get(2);
			recordTypeAC = (ArrayList) list.get(3);
			geoSubConcentrationCodeAC = (ArrayList) list.get(4);
			statusArrayC = (ArrayList) list.get(5);
			visionSbuAC = (ArrayList) list.get(7);
			cbOrgCodeAC = (ArrayList) list.get(8);
			cbEcoActCodeAC = (ArrayList) list.get(9);
			relatedPartyAC = (ArrayList) list.get(10);
			countryAttribute1AC = (ArrayList) list.get(11);
			countryAttribute2AC = (ArrayList) list.get(12);
			naicsAttribute1AC = (ArrayList) list.get(13);
			naicsAttribute2AC = (ArrayList) list.get(14);
			portFolioTypeAC = (ArrayList) list.get(15);
			putCallIndAC = (ArrayList) list.get(16);
			hedgeTradeIndAC = (ArrayList) list.get(17);
			issueCatagryAC = (ArrayList) list.get(18);
			issueTypeAC = (ArrayList) list.get(19);
			issuePortFolioTypeAC = (ArrayList) list.get(20);
			quotedUnquotedAC = (ArrayList) list.get(21);
			optionTypeAC = (ArrayList) list.get(22);
			contractAttribute1AC = (ArrayList) list.get(23);
			contractAttribute2AC = (ArrayList) list.get(24);
			contractAttribute3AC = (ArrayList) list.get(25);
			postedStatusAC = (ArrayList) list.get(26);
			mrlAttrLevelAC = (ArrayList) list.get(27);
			frlAttrLevelAC = (ArrayList) list.get(28);
			productAttributeLevelsAC = (ArrayList) list.get(29);
			oucAttributeLevelsAC = (ArrayList) list.get(30);
		}
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		finAdjRemapsVb = new FinAdjRemapsVb();
	}
	if (request.getAttribute("ExceptionCode") != null) {
		exceptionCode = (ExceptionCode) request
				.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if (exceptionCode.getErrorCode() == 1) {
			strSeverity = "S";
		} else {
			strSeverity = "F";
			if (strResult.indexOf("]; ORA-") > 0)
				strResult = strResult.substring(0,
						strResult.indexOf("]; ORA-"));
		}
		finAdjRemapsVb = (FinAdjRemapsVb) exceptionCode
				.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if (request.getAttribute("pageLoadSelection") != null) {
		finAdjRemapsVb = (FinAdjRemapsVb) request.getAttribute("pageLoadSelection");
	}
	String popup = "";
%>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
$( "#lightcontentreview" ).draggable({ handle: ".wowwindow-controlbar" });
var dbStatus = '<%=finAdjRemapsVb.getDbStatus()%>';
screenVerificationReqd = '<%=finAdjRemapsVb.isVerificationRequired()%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmFinAdjRemaps.txtCountry.value = updateRestCountry;
			document.frmFinAdjRemaps.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmFinAdjRemaps.txtLeBook.value = updateRestLeBook;
			document.frmFinAdjRemaps.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		
	}
}
function disableKeyFields(disableValue){
	document.frmFinAdjRemaps.txtCountry.disabled = disableValue;
	document.frmFinAdjRemaps.txtLeBook.disabled = disableValue;	
	document.frmFinAdjRemaps.txtAdjReference.disabled = disableValue;
	document.frmFinAdjRemaps.lstPostedStatus.disabled = disableValue;
}
function fnClear(){
	fnSubmitForm("clearFinAdjRemaps.html","frmFinAdjRemaps");
	
	document.getElementById("lightcontentreview").style.display='none';
}
var ajx_req1;
function fnValidateSelection(){
	if(document.getElementById('lstFrlAttributeLevel').value =='-1'){
		document.getElementById('lstFrlAttributeLevel').value ==''
	}	
	if((document.getElementById('lstFrlAttributeLevel').value !='') && (!stringHasValue(document.getElementById('txtFrlAttribute').value))){
		if(!stringHasValue(document.getElementById('txtFrlAttribute').value)){
			showAlert("<message:message code='frlAttribute' javaScriptEscape='true' />", "<message:message code='alertFRLAttr' javaScriptEscape='true' />", "error", 'txtFrlAttribute');
			return false;	
			}
		return false;
	}
	if((document.getElementById('lstMrlAttributeLevel').value !='') && (!stringHasValue(document.getElementById('txtMrlAttribute').value))){
		if(!stringHasValue(document.getElementById('txtMrlAttribute').value)){
			showAlert("<message:message code='mrlAttribute' javaScriptEscape='true' />", "<message:message code='alertMRLAttr' javaScriptEscape='true' />", "error", 'txtMrlAttribute');
			return false;
			}
		return false;
	}
	if((document.getElementById('lstOucAttributeLevel').value !='') && (!stringHasValue(document.getElementById('txtOucAttribute').value))){
		if(!stringHasValue(document.getElementById('txtOucAttribute').value)){
			showAlert("<message:message code='oucAttribute' javaScriptEscape='true' />", "<message:message code='alertOUCAttr' javaScriptEscape='true' />", "error", 'txtOucAttribute');
			return false;
			}
		return false;
	}
	if((document.getElementById('lstProductAttributeLevel').value !='') && (!stringHasValue(document.getElementById('txtProductAttribute').value))){
		if(!stringHasValue(document.getElementById('txtProductAttribute').value)){
			showAlert("<message:message code='productAttribute' javaScriptEscape='true' />", "<message:message code='alertProductAttr' javaScriptEscape='true' />", "error", 'txtProductAttribute');
			return false;
			}
		return false;
	}
	if(!stringHasValue(document.frm_windowpopup.txtContractId.value) && 
			!stringHasValue(document.frm_windowpopup.txtOfficeAccountStart.value)&&
			!stringHasValue(document.frm_windowpopup.txtOfficeAccountEnd.value) && 
			!stringHasValue(document.frm_windowpopup.txtCustomerId.value) && 
			!stringHasValue(document.frm_windowpopup.txtCustomerIdMgt.value) &&
			!stringHasValue(document.frm_windowpopup.txtPrimaryCid.value) && 
			!stringHasValue(document.frm_windowpopup.txtParentCid.value) && 
			!stringHasValue(document.frm_windowpopup.txtUltimateParent.value) &&
			!stringHasValue(document.frm_windowpopup.txtGlEnrichId.value) && 
			!stringHasValue(document.frm_windowpopup.txtBsGlStart.value) && 
			!stringHasValue(document.frm_windowpopup.txtBsGlEnd.value) && 
			!stringHasValue(document.frm_windowpopup.txtPlGlStart.value) && 
			!stringHasValue(document.frm_windowpopup.txtPlGlEnd.value) && 
			!stringHasValue(document.frm_windowpopup.txtCurrency.value) && 
			!stringHasValue(document.frm_windowpopup.txtPoolCode.value) &&
			!stringHasValue(document.frm_windowpopup.txtFrlAttribute.value) &&
			!stringHasValue(document.frm_windowpopup.txtMrlAttribute.value) &&
			!stringHasValue(document.frm_windowpopup.txtOriginalOuc.value) &&
			!stringHasValue(document.frm_windowpopup.txtAccountOfficer.value) &&
			!stringHasValue(document.frm_windowpopup.txtCostCenter.value) &&
			!stringHasValue(document.frm_windowpopup.txtFinancialAttribute1.value) &&
			!stringHasValue(document.frm_windowpopup.txtFinancialAttribute2.value) &&
			!stringHasValue(document.frm_windowpopup.txtFinancialAttribute3.value) &&
			!stringHasValue(document.frm_windowpopup.txtNaicsCode.value) &&
			!stringHasValue(document.frm_windowpopup.txtCbResidence.value) &&
			!stringHasValue(document.frm_windowpopup.txtCbDomicile.value) &&
			!stringHasValue(document.frm_windowpopup.txtCbNationality.value) &&
			!stringHasValue(document.frm_windowpopup.txtCustomerAttribute1.value) &&
			!stringHasValue(document.frm_windowpopup.txtCustomerAttribute2.value) &&
			!stringHasValue(document.frm_windowpopup.txtCustomerAttribute3.value) &&
			!stringHasValue(document.frm_windowpopup.txtDealType.value) &&
			!stringHasValue(document.frm_windowpopup.txtDealSubType.value) &&
			!stringHasValue(document.frm_windowpopup.txtDaysRemainingMatStart.value) &&
			!stringHasValue(document.frm_windowpopup.txtDaysRemainingMatEnd.value) &&
			!stringHasValue(document.frm_windowpopup.txtDaysStartMatStart.value) &&
			!stringHasValue(document.frm_windowpopup.txtDaysStartMatEnd.value) &&
			!stringHasValue(document.frm_windowpopup.txtIssueId.value) &&
			!stringHasValue(document.frm_windowpopup.txtIssuerCode.value)&&
			(document.frm_windowpopup.lstAccrualStatus.value =='') &&
			(document.frm_windowpopup.lstSourceId.value =='') &&
			(document.frm_windowpopup.lstRecordType.value =='') &&
			(document.frm_windowpopup.lstMrlAttributeLevel.value =='') &&
			(document.frm_windowpopup.lstProductAttributeLevel.value =='') &&
			(document.frm_windowpopup.lstOucAttributeLevel.value =='') &&
			(document.frm_windowpopup.lstCbOrgCode.value =='') &&
			(document.frm_windowpopup.lstCbEconomicActCode.value =='') &&
			(document.frm_windowpopup.lstCbMajorPartyIndicator.value =='') &&
			(document.frm_windowpopup.lstRelatedParty.value =='') &&
			(document.frm_windowpopup.lstGeogSubConcenCodeDom.value =='') &&
			(document.frm_windowpopup.lstGeogSubConcenCodeNat.value =='') &&
			(document.frm_windowpopup.lstCountryAttribute1.value =='') &&
			(document.frm_windowpopup.lstCountryAttribute2.value =='') &&
			(document.frm_windowpopup.lstNaicsAttribute1.value =='') &&
			(document.frm_windowpopup.lstNaicsAttribute2.value =='') &&
			(document.frm_windowpopup.lstOptionType.value =='') &&
			(document.frm_windowpopup.lstPutCallInd.value =='') &&
			(document.frm_windowpopup.lstHedgeTradingInd.value =='') &&
			(document.frm_windowpopup.lstQuotedUnquoted.value =='') &&
			(document.frm_windowpopup.lstPortfolioType.value =='') &&
			(document.frm_windowpopup.lstIssueCategory.value =='') &&
			(document.frm_windowpopup.lstIssueType.value =='') &&
			(document.frm_windowpopup.lstIssuePortfolioType.value =='') &&
			(document.frm_windowpopup.lstContractAttribute1.value =='') &&
			(document.frm_windowpopup.lstContractAttribute2.value =='') &&
			(document.frm_windowpopup.lstContractAttribute3.value =='')){
		showAlert("<message:message code='finAdjRemapsSelection' javaScriptEscape='true' />", "<message:message code='alertSelection' javaScriptEscape='true' />", "error", '');
		return false;
	}
	document.frmFinAdjRemaps.txtContractId0.value = document.frm_windowpopup.txtContractId.value;
	document.frmFinAdjRemaps.txtCustomerId0.value = document.frm_windowpopup.txtCustomerId.value;
	document.frmFinAdjRemaps.txtParentCid0.value = document.frm_windowpopup.txtParentCid.value;
	document.frmFinAdjRemaps.txtOfficeAccountStart0.value = document.frm_windowpopup.txtOfficeAccountStart.value;
	document.frmFinAdjRemaps.txtOfficeAccountEnd0.value = document.frm_windowpopup.txtOfficeAccountEnd.value;
	document.frmFinAdjRemaps.txtCustomerIdMgt0.value = document.frm_windowpopup.txtCustomerIdMgt.value;        
	document.frmFinAdjRemaps.txtPrimaryCid0.value = document.frm_windowpopup.txtPrimaryCid.value;          
	document.frmFinAdjRemaps.txtUltimateParent0.value = document.frm_windowpopup.txtUltimateParent.value;       
	document.frmFinAdjRemaps.txtGlEnrichId0.value = document.frm_windowpopup.txtGlEnrichId.value;
	document.frmFinAdjRemaps.txtBsGlStart0.value = document.frm_windowpopup.txtBsGlStart.value;            
	document.frmFinAdjRemaps.txtBsGlEnd0.value = document.frm_windowpopup.txtBsGlEnd.value;              
	document.frmFinAdjRemaps.txtPlGlStart0.value = document.frm_windowpopup.txtPlGlStart.value;            
	document.frmFinAdjRemaps.txtPlGlEnd0.value = document.frm_windowpopup.txtPlGlEnd.value;              
	document.frmFinAdjRemaps.txtCurrency0.value = document.frm_windowpopup.txtCurrency.value;             
	document.frmFinAdjRemaps.txtMisCurrency0.value = document.frm_windowpopup.txtMisCurrency.value;
	document.frmFinAdjRemaps.lstAccrualStatus0.value = document.frm_windowpopup.lstAccrualStatus.value;        
	document.frmFinAdjRemaps.txtPoolCode0.value = document.frm_windowpopup.txtPoolCode.value;             
	document.frmFinAdjRemaps.lstSourceId0.value = document.frm_windowpopup.lstSourceId.value;            
	document.frmFinAdjRemaps.lstRecordType0.value = document.frm_windowpopup.lstRecordType.value;           
	document.frmFinAdjRemaps.lstFrlAttributeLevel0.value = document.frm_windowpopup.lstFrlAttributeLevel.value;    
	document.frmFinAdjRemaps.txtFrlAttribute0.value = document.frm_windowpopup.txtFrlAttribute.value;         
	document.frmFinAdjRemaps.lstMrlAttributeLevel0.value = document.frm_windowpopup.lstMrlAttributeLevel.value;    
	document.frmFinAdjRemaps.txtMrlAttribute0.value = document.frm_windowpopup.txtMrlAttribute.value;         
	document.frmFinAdjRemaps.lstProductAttributeLevel0.value = document.frm_windowpopup.lstProductAttributeLevel.value;
	document.frmFinAdjRemaps.txtProductAttribute0.value = document.frm_windowpopup.txtProductAttribute.value;     
	document.frmFinAdjRemaps.lstOucAttributeLevel0.value = document.frm_windowpopup.lstOucAttributeLevel.value;    
	document.frmFinAdjRemaps.txtOucAttribute0.value = document.frm_windowpopup.txtOucAttribute.value;         
	document.frmFinAdjRemaps.txtOriginalOuc0.value = document.frm_windowpopup.txtOriginalOuc.value;          
	document.frmFinAdjRemaps.lstVisionSbu0.value = document.frm_windowpopup.lstVisionSbu.value;            
	document.frmFinAdjRemaps.txtAccountOfficer0.value = document.frm_windowpopup.txtAccountOfficer.value;       
	document.frmFinAdjRemaps.txtCostCenter0.value = document.frm_windowpopup.txtCostCenter.value;           
	document.frmFinAdjRemaps.txtFinancialAttribute10.value = document.frm_windowpopup.txtFinancialAttribute1.value;  
	document.frmFinAdjRemaps.txtFinancialAttribute20.value = document.frm_windowpopup.txtFinancialAttribute2.value;  
	document.frmFinAdjRemaps.txtFinancialAttribute30.value = document.frm_windowpopup.txtFinancialAttribute3.value; 
	document.frmFinAdjRemaps.txtNaicsCode0.value = document.frm_windowpopup.txtNaicsCode.value;            
	document.frmFinAdjRemaps.lstCbOrgCode0.value = document.frm_windowpopup.lstCbOrgCode.value;           
	document.frmFinAdjRemaps.txtCbResidence0.value = document.frm_windowpopup.txtCbResidence.value;          
	document.frmFinAdjRemaps.lstCbEconomicActCode0.value = document.frm_windowpopup.lstCbEconomicActCode.value;    
	document.frmFinAdjRemaps.txtCbDomicile0.value = document.frm_windowpopup.txtCbDomicile.value;
	document.frmFinAdjRemaps.txtCbNationality0.value = document.frm_windowpopup.txtCbNationality.value;        
	document.frmFinAdjRemaps.lstCbMajorPartyIndicator0.value = document.frm_windowpopup.lstCbMajorPartyIndicator.value;
	document.frmFinAdjRemaps.lstRelatedParty0.value = document.frm_windowpopup.lstRelatedParty.value;        
	document.frmFinAdjRemaps.lstGeogSubConcenCodeDom0.value = document.frm_windowpopup.lstGeogSubConcenCodeDom.value; 
	document.frmFinAdjRemaps.lstGeogSubConcenCodeNat0.value = document.frm_windowpopup.lstGeogSubConcenCodeNat.value; 
	document.frmFinAdjRemaps.lstCountryAttribute10.value = document.frm_windowpopup.lstCountryAttribute1.value;    
	document.frmFinAdjRemaps.lstCountryAttribute20.value = document.frm_windowpopup.lstCountryAttribute2.value;    
	document.frmFinAdjRemaps.lstNaicsAttribute10.value = document.frm_windowpopup.lstNaicsAttribute1.value;      
	document.frmFinAdjRemaps.lstNaicsAttribute20.value = document.frm_windowpopup.lstNaicsAttribute2.value;      
	document.frmFinAdjRemaps.txtCustomerAttribute10.value = document.frm_windowpopup.txtCustomerAttribute1.value;   
	document.frmFinAdjRemaps.txtCustomerAttribute20.value = document.frm_windowpopup.txtCustomerAttribute2.value;   
	document.frmFinAdjRemaps.txtCustomerAttribute30.value = document.frm_windowpopup.txtCustomerAttribute3.value;   
	document.frmFinAdjRemaps.txtDealType0.value = document.frm_windowpopup.txtDealType.value;             
	document.frmFinAdjRemaps.txtDealSubType0.value = document.frm_windowpopup.txtDealSubType.value;
	document.frmFinAdjRemaps.txtDaysRemainingMatStart0.value = document.frm_windowpopup.txtDaysRemainingMatStart.value;
	document.frmFinAdjRemaps.txtDaysRemainingMatEnd0.value = document.frm_windowpopup.txtDaysRemainingMatEnd.value;  
	document.frmFinAdjRemaps.txtDaysStartMatStart0.value = document.frm_windowpopup.txtDaysStartMatStart.value;    
	document.frmFinAdjRemaps.txtDaysStartMatEnd0.value = document.frm_windowpopup.txtDaysStartMatEnd.value;      
	document.frmFinAdjRemaps.lstOptionType0.value = document.frm_windowpopup.lstOptionType.value;           
	document.frmFinAdjRemaps.lstPutCallInd0.value = document.frm_windowpopup.lstPutCallInd.value;           
	document.frmFinAdjRemaps.lstHedgeTradingInd0.value = document.frm_windowpopup.lstHedgeTradingInd.value;      
	document.frmFinAdjRemaps.lstQuotedUnquoted0.value = document.frm_windowpopup.lstQuotedUnquoted.value;       
	document.frmFinAdjRemaps.lstPortfolioType0.value = document.frm_windowpopup.lstPortfolioType.value;       
	document.frmFinAdjRemaps.txtIssueId0.value = document.frm_windowpopup.txtIssueId.value;              
	document.frmFinAdjRemaps.txtIssuerCode0.value = document.frm_windowpopup.txtIssuerCode.value;           
	document.frmFinAdjRemaps.lstIssueCategory0.value = document.frm_windowpopup.lstIssueCategory.value;        
	document.frmFinAdjRemaps.lstIssueType0.value = document.frm_windowpopup.lstIssueType.value;            
	document.frmFinAdjRemaps.lstIssuePortfolioType0.value = document.frm_windowpopup.lstIssuePortfolioType.value;   
	document.frmFinAdjRemaps.lstContractAttribute10.value = document.frm_windowpopup.lstContractAttribute1.value;   
	document.frmFinAdjRemaps.lstContractAttribute20.value = document.frm_windowpopup.lstContractAttribute2.value;  
	document.frmFinAdjRemaps.lstContractAttribute30.value = document.frm_windowpopup.lstContractAttribute3.value;
	fnClose();
	return true;
}
function fnFrlAttr(txtFrlAttr,Title){
	if (document.getElementById('lstFrlAttributeLevel').value ==''){
	showAlert("<message:message code='frlAttrLevel' javaScriptEscape='true' />", "<message:message code='alertFrlAttrLevel' javaScriptEscape='true' />", "error", 'lstFrlAttributeLevel');
	return false;
}
	frlAttrLevel = document.getElementById('lstFrlAttributeLevel').value;
	fnFrlAttribute(txtFrlAttr,'',[frlAttrLevel],Title);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnMrlAttr(txtMrlAttribute,Title){
	if (document.getElementById('lstMrlAttributeLevel').value ==''){
	showAlert("<message:message code='mrlAttrLevel' javaScriptEscape='true' />", "<message:message code='alertMrlAttrLevel' javaScriptEscape='true' />", "error", 'lstMrlAttributeLevel');
	return false;
}
	mrlAttrLevel = document.getElementById('lstMrlAttributeLevel').value;
	fnMrlAttribute(txtMrlAttribute,'',[mrlAttrLevel],Title);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	sessionStorage.setItem("popupSelection",'');
	$('#commonOverlay').remove();
	$('#uniqueOverlay').remove();
}
function fnProductAttr(txtProductAttribute,title){
	if (document.getElementById('lstProductAttributeLevel').value ==''){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", "error", 'lstProductAttributeLevel');
		return false;
	}
	productAttrLevel = document.getElementById('lstProductAttributeLevel').value;
	fnProductAttribute(txtProductAttribute,'',[productAttrLevel],title);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnCustomersDetails(txtCustomerId, txtCustomerIdDesc,txtCountry,txtLeBook,title){
	var customerId = document.getElementById(txtCustomerId).value;
	var query = "SELECT CUSTOMER_ID, CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_STATUS = 0";
	if(stringHasValue(txtLeBook)){
		query =  query+" AND LE_BOOK = ___"+txtLeBook+"--- ";
	} 
	if(stringHasValue(txtCountry)){
		query =  query+" AND COUNTRY = ___"+txtCountry+"--- "; 
	}
	if(stringHasValue(customerId)){
		query =  query+" AND CUSTOMER_ID LIKE ___"+customerId+"---! ";
	}
	query = query + " ORDER BY CUSTOMER_ID";
	fnQueryString(txtCustomerId,'',txtCustomerIdDesc, "<message:message code='customerId'/>", "<message:message code='customerName'/>", '', title, query, 0);		
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnPoolCodesLocal(txtPoolCode, txtPoolCodeDesc, txtCountry, txtLeBook,title){
	var query = "SELECT POOL_CODE, POOL_CODE_DESCRIPTION FROM POOL_CODES WHERE POOL_CODE_STATUS = 0";
	var poolCode = document.getElementById(txtPoolCode).value;
	if(stringHasValue(txtLeBook)){
		query =  query+" AND LE_BOOK = ___"+txtLeBook+"--- ";
	} 
	if(stringHasValue(txtCountry)){
		query =  query+" AND COUNTRY = ___"+txtCountry+"--- "; 
	}	
	if(stringHasValue(poolCode)){
		query =  query+" AND POOL_CODE LIKE ___"+poolCode+"---! ";
	}
	query = query + " ORDER BY POOL_CODE";
	fnQueryString(txtPoolCode,'', txtPoolCodeDesc, "<message:message code='poolCode'/>", "<message:message code='description'/>", '', title, query, 0);	
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnOucAttr(txtOucAttribute,title){
	if (document.getElementById('lstOucAttributeLevel').value ==''){
		showAlert("<message:message code='oucAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertOucAttributeLevel' javaScriptEscape='true' />", "error", 'lstOucAttributeLevel');
		return false;
	}
	oucAttrLevel = document.getElementById('lstOucAttributeLevel').value;
	fnOucAttribute(txtOucAttribute,'',[oucAttrLevel],title);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnAccountsLocal(txtAccountNo, txtAccountName, txtCountry, txtLeBook,title){
	var accountNo = document.getElementById(txtAccountNo).value;
	var query = "SELECT ACCOUNT_NO, ACCOUNT_NAME FROM ACCOUNTS WHERE ACCOUNT_STATUS = 0";
	if(stringHasValue(txtLeBook)){
		query =  query+" AND LE_BOOK = ___"+txtLeBook+"--- ";
	} 
	if(stringHasValue(txtCountry)){
		query =  query+" AND COUNTRY = ___"+txtCountry+"--- "; 
	}
	if(stringHasValue(accountNo)){
		query =  query+" AND ACCOUNT_NO LIKE ___"+accountNo+"---! ";
	}
	query = query + " ORDER BY ACCOUNT_NO";
	fnQueryString(txtAccountNo, '' , txtAccountName, "<message:message code='accountNo'/>", "<message:message code='accountName'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnCurrencyLocal(txtCurrency, txtCurrencyDesc,title){
	var query = "SELECT CURRENCY, CCY_DESCRIPTION FROM CURRENCIES WHERE CCY_STATUS = 0";
	var currency = document.getElementById(txtCurrency).value;
	if(stringHasValue(currency)){
		query =  query+" AND CURRENCY LIKE ___"+currency+"---! ";
	}
	query = query + " ORDER BY CURRENCY";
	fnQueryString(txtCurrency,'', txtCurrencyDesc, "<message:message code='currency'/>", "<message:message code='description'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnGlCodesLocal(txtVisionGl, txtVisionGlDesc,txtCountry,txtLeBook,title){
	var visionGl = document.getElementById(txtVisionGl).value;
	var query = "SELECT VISION_GL, GL_DESCRIPTION FROM GL_CODES WHERE GL_STATUS = 0";
	if(stringHasValue(txtLeBook)){
		query =  query+" AND LE_BOOK = ___"+txtLeBook+"--- ";
	} 
	if(stringHasValue(txtCountry)){
		query =  query+" AND COUNTRY = ___"+txtCountry+"--- "; 
	}
	if(stringHasValue(visionGl)){
		query =  query+" AND VISION_GL LIKE ___"+visionGl+"---!";
	}
	query = query + " ORDER BY VISION_GL";
	fnQueryString(txtVisionGl,'', txtVisionGlDesc, "<message:message code='visionGL'/>", "<message:message code='description'/>", '', title, query, 0);	
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnAllCustomerAttributesLocal(txtCustomerAttribute, txtCustomerAttributeName,title){
	var customerAttribute = document.getElementById(txtCustomerAttribute).value;
	var query = "SELECT CUSTOMER_ATTRIBUTE, CUSTOMER_ATTRIBUTE_NAME FROM CUSTOMER_ATTRIBUTES ";
	if(stringHasValue(customerAttribute)){
		query =  query+" WHERE CUSTOMER_ATTRIBUTE LIKE ___"+customerAttribute+"---! ";
	}
	query = query + " ORDER BY CUSTOMER_ATTRIBUTE";
	fnQueryString(txtCustomerAttribute, '', txtCustomerAttributeName, "<message:message code='customerAttribute'/>", "<message:message code='attributeName'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');	
	fnBlock();
}
function fnCountryLocal(txtCurrentCountry, txtCurrentCountryDesc,title){
	var query = "SELECT COUNTRY, COUNTRY_DESCRIPTION FROM COUNTRIES WHERE COUNTRY_STATUS = 0";
	var currentCountry = document.getElementById(txtCurrentCountry).value;
	if(stringHasValue(currentCountry)){
		query =  query+" AND COUNTRY LIKE ___"+currentCountry+"---! ";
	}
	query = query + " ORDER BY COUNTRY";
	fnQueryString(txtCurrentCountry, '' , txtCurrentCountryDesc, "<message:message code='country'/>", "<message:message code='description'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');	
	fnBlock();
}
function fnDealTypeLocal(txtDealType, txtDealSubType,title){
	var dealType = document.getElementById(txtDealType).value;
	var query = "SELECT DISTINCT DEAL_TYPE,DEAL_SUB_TYPE FROM CONTRACTS WHERE CONTRACT_STATUS = 0";
	if(stringHasValue(dealType)){
		query =  query+" AND DEAL_TYPE LIKE ___"+dealType+"---! ";
	}
	query = query + " ORDER BY DEAL_TYPE";
	fnQueryString(txtDealType, '', txtDealSubType, "<message:message code='dealType'/>", "<message:message code='accountName'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnNaicsCodesLocal(txtNaicsCode, txtNaicsCodeDesc,title){
	var query = "SELECT NAICS_CODE, NAICS_DESCRIPTION FROM NAICS_CODES WHERE NAICS_STATUS = 0";
	var naicsCode = document.getElementById(txtNaicsCode).value;
	if(stringHasValue(naicsCode)){
		query =  query+" AND NAICS_CODE LIKE ___"+naicsCode+"---! ";
	}
	query = query + " ORDER BY NAICS_CODE";
	fnQueryString(txtNaicsCode, '', txtNaicsCodeDesc, "<message:message code='naicsCode'/>", "<message:message code='description'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');	
	fnBlock();
}
function fnVisionOucLocalLocal(txtVisionOuc, txtVisionOucDesc, txtCountry, txtLeBook,title){
	var query = "SELECT VISION_OUC, OUC_DESCRIPTION FROM OUC_CODES";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var visionOuc = document.getElementById(txtVisionOuc).value;		
	var isFirst = true;
	if(stringHasValue(leBook)){
		if(isFirst){
			query =  query+" WHERE LE_BOOK = ___"+leBook+"--- ";
			isFirst = false;
		}else{
			query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
		}
	} 
	if(stringHasValue(country)){
		if(isFirst){
			isFirst = false;
			query =  query+" WHERE COUNTRY = ___"+country+"--- ";
		}else{
			query =  query+" AND COUNTRY = ___"+country+"--- ";
		}
	}
	if(stringHasValue(visionOuc)){
		if(isFirst){
			query =  query+" WHERE VISION_OUC LIKE ___"+visionOuc+"---! ";	
		}else{
			query =  query+" AND VISION_OUC LIKE ___"+visionOuc+"---! ";
		}
	}
	query = query + " ORDER BY VISION_OUC";
	fnQueryString(txtVisionOuc, txtVisionOucDesc, '', "<message:message code='visionOUC'/>", "<message:message code='description'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');
	fnBlock();
}
function fnCostCenterLocal(txtCostCenter, txtCostCenterDesc,title){
	var costCenter = document.getElementById(txtCostCenter).value;
	var query = "SELECT COST_CENTER, COST_CENTER_DESCRIPTION FROM COST_CENTERS WHERE COST_CENTER_STATUS = 0";
	if(stringHasValue(costCenter)){
		query =  query+" AND COST_CENTER LIKE ___"+costCenter+"---! ";
	}
	query = query + " ORDER BY COST_CENTER";
	fnQueryString(txtCostCenter, '', txtCostCenterDesc, "<message:message code='costCenter'/>", "<message:message code='accountName'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');	
	fnBlock();
}
function fnAccountOfficerLocal(txtAccountOfficer, txtAccountOfficerName, txtCountry, txtLeBook, title){
	var query = "SELECT ACCOUNT_OFFICER, AO_NAME FROM ACCOUNT_OFFICERS WHERE AO_STATUS = 0";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var accountOfficer = document.getElementById(txtAccountOfficer).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}
	if(stringHasValue(accountOfficer)){
		query =  query+" AND ACCOUNT_OFFICER LIKE ___"+accountOfficer+"---! ";
	}
	query = query + " ORDER BY ACCOUNT_OFFICER";
	fnQueryString(txtAccountOfficer, '', txtAccountOfficerName, "<message:message code='accountOfficer'/>", "<message:message code='name'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','999');
	$('#lightcontentreview').css('left','26%');
	$('#lightcontentreview').css('top','6%');	
	fnBlock();
}
$(document).ready(function() {
	if(actionType=='Clear'){
		sessionStorage.setItem("popup",'');
		sessionStorage.setItem("popupSelection",'');
	}
	var cen=$('#center').parent().height();
	var divCen=cen-(100)+"px";
	$('#innerDiv').css('height',divCen);
});
function fnBlock(){
	if(document.getElementById('uniqueOverlay')){
	}else{
    	$('#lightcontentSelection').append('<div id="uniqueOverlay"></div>');
	} 
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="finAdjRemapsSelection" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;height: 500px;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;padding-top:0px !important;">
	<div id="innerDiv" style="height: 470px;overflow: auto;">
		<form action="post" name="frm_windowpopup" id="frm_windowpopup">
			<input type="hidden" id="popup" name="popup" /> 
			<input type="hidden" id="idPreviousActionType" name="previousActionType" />
			<table border="0" id="tableID" width="100%" cellpadding="0" cellspacing="1" style="overflow: auto;">
					<tbody>
						<tr>
							<td colspan="4"><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="generalSelections"/></label></td>
						</tr>
						<tr>
							<td nowrap id="tdContractId"><message:message code="ContractId" /></td>
							<td id="tdID">
								<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
								style="width: 240px;text-transform: uppercase;" autocomplete="off" size="25" 
								maxlength="20" value="<%=finAdjRemapsVb.getContractId()%>" id="txtContractId" name="contractId" class=" x-form-text x-form-field">
							</td>
							<td nowrap id="tdCustomerId" style="padding-top: 10px;"><message:message code="customerId" /></td>
							<td id="tdID">
								<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 240px;text-transform: uppercase;" 
								autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getCustomerId()%>" id="txtCustomerId" name="customerId">
								<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnCustomersDetails('txtCustomerId','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='customerId' />')"/>
							</td>
						</tr>
						<tr>
							<td nowrap id="tdI"><message:message code="officeAccountStart" /></td>
							<td id="tdID">
								<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
								maxlength="20" value="<%=finAdjRemapsVb.getOfficeAccountStart()%>" id="txtOfficeAccountStart" name="officeAccountStart" class=" x-form-text x-form-field">
								<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnAccountsLocal('txtOfficeAccountStart','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='officeAccount' />')"/>
							</td>
							<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="officeAccountEnd" /></td>
							<td id="tdID">
								<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 240px;text-transform: uppercase;" 
								autocomplete="off" maxlength="20" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getOfficeAccountEnd()%>" id="txtOfficeAccountEnd" name="officeAccountEnd">
								<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnAccountsLocal('txtOfficeAccountEnd','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='officeAccount' />')"/>
							</td>
						</tr>			
						<tr>
							<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="customerIdMgt" /></td>
							<td id="tdID">
								<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 240px;text-transform: uppercase;" 
								autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getCustomerIdMgt()%>" id="txtCustomerIdMgt" name="customerIdMgt">
								<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnCustomersDetails('txtCustomerIdMgt','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='customerIdMgt' />')"/>
							</td>
						</tr>
						<tr>
							<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="primaryCustomerId" /></td>
							<td id="tdID">
								<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 240px;text-transform: uppercase;" 
								autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getPrimaryCid()%>" id="txtPrimaryCid" name="primaryCid">
								<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnCustomersDetails('txtPrimaryCid','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='primaryCustomerId' />')"/>
							</td>
							<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="parentCustomerId" /></td>
							<td id="tdID">
								<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 240px;text-transform: uppercase;" 
								autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getParentCid()%>" id="txtParentCid" name="parentCid">
								<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnCustomersDetails('txtParentCid','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='parentCustomerId' />')"/>
							</td>
						</tr>
						<tr>
							<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="ultimateParent" /></td>
							<td id="tdID">
								<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 240px;text-transform: uppercase;" 
								autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getUltimateParent()%>" id="txtUltimateParent" name="ultimateParent">
								<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnCustomersDetails('txtUltimateParent','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='ultimateParent' />')"/>
							</td>
							<td nowrap id="tdID"><message:message code="glEnrichId" /></td>
							<td id="tdID"><input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="4"
								style="width: 240px;text-transform: uppercase;" autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getGlEnrichId()%>" name="glEnrichId"
								id="txtGlEnrichId">
								<img src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId" class="magimg" onclick="fnGlEnrichId('txtGlEnrichId','','<message:message code='glEnrichId' />')" />
							</td>
						</tr>
						<tr>
							<td nowrap id="tdID"><message:message code="bsGLStart" /></td>
							<td id="tdID"><input type="text"
								onblur="fnEnterAlphaNumber(event, this);"
								onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="12"
								style="width: 240px;text-transform: uppercase;" autocomplete="off" size="20"
								class=" x-form-text x-form-field"
								value="<%=finAdjRemapsVb.getBsGlStart()%>" name="bsGlStart"
								id="txtBsGlStart"> <img
								src="resources/themes/images/nav_screen_23.png" id="imgBsGlStart"
								class="magimg"
								onclick="fnGlCodesLocal('txtBsGlStart','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='bsGLStart' />')" />
							</td>
							<td nowrap id="tdID"><message:message code="bsGLEnd" /></td>
							<td id="tdID"><input type="text"
								onblur="fnEnterAlphaNumber(event, this);"
								onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="12"
								style="width: 240px;text-transform: uppercase;" autocomplete="off" size="20"
								class=" x-form-text x-form-field"
								value="<%=finAdjRemapsVb.getBsGlEnd()%>" name="bsGlEnd"
								id="txtBsGlEnd"> <img
								src="resources/themes/images/nav_screen_23.png" id="imgBsGlEnd"
								class="magimg"
								onclick="fnGlCodesLocal('txtBsGlEnd','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='bsGLEnd' />')" />
							</td>
						</tr>
						<tr>
							<td nowrap id="tdID"><message:message code="plGlStart" /></td>
							<td id="tdID"><input type="text"
								onblur="fnEnterAlphaNumber(event, this);"
								onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="12"
								style="width: 240px;text-transform: uppercase;" autocomplete="off" size="20"
								class=" x-form-text x-form-field"
								value="<%=finAdjRemapsVb.getPlGlStart()%>" name="plGlStart"
								id="txtPlGlStart"> <img
								src="resources/themes/images/nav_screen_23.png" id="imgBsGlEnd"
								class="magimg"
								onclick="fnGlCodesLocal('txtPlGlStart','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='plGlStart' />')" />
							</td>
							<td nowrap id="tdID"><message:message code="plGlEnd" /></td>
							<td id="tdID"><input type="text"
								onblur="fnEnterAlphaNumber(event, this);"
								onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="12"
								style="width: 240px;text-transform: uppercase;" autocomplete="off" size="20"
								class=" x-form-text x-form-field"
								value="<%=finAdjRemapsVb.getPlGlEnd()%>" name="plGlEnd"
								id="txtPlGlEnd"> <img
								src="resources/themes/images/nav_screen_23.png" id="imgBsGlEnd"
								class="magimg"
								onclick="fnGlCodesLocal('txtPlGlEnd','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='plGlEnd' />')" />
							</td>
						</tr>
						<tr>
							<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="currency" /></td>
							<td id="tdID">
								<input type="text" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" style="width: 240px;text-transform: uppercase;" 
								autocomplete="off" maxlength="3" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getCurrency()%>" id="txtCurrency" name="currency">
								<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnCurrencyLocal('txtCurrency','','<message:message code='currency' />')"/>
							</td>
							<td nowrap id="tdID"><message:message code="misCurrencyMIS" /></td>
							<td id="tdID"><input type="text" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" maxlength="3"
								style="width: 240px;text-transform: uppercase;" autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getMisCurrency()%>" name="misCurrency"
								id="txtMisCurrency">
								<img src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId" class="magimg" onclick="fnCurrencyLocal('txtMisCurrency','','<message:message code='misCurrency' />')" />
							</td>
						</tr>
						<tr>
							<td nowrap id="tdAccrualStatus" style="padding-top: 10Px;"><message:message code="accrualStatus" /></td>
							<td id="tdID">
							<select class='chosen-select' class='chosen-select' name="accrualStatus" id="lstAccrualStatus" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < accrualStatusAC.size(); Ctr++){
								vObjNumTab = (NumSubTabVb) accrualStatusAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getAccrualStatus())){%>
									<option <%if (Integer.parseInt(finAdjRemapsVb.getAccrualStatus())== vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
								<%}}%>
							</select>
							</td>
						<td nowrap id="tdID"><message:message code="poolCode" /></td>
							 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase" autocomplete="off" size="25" 
							onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="6" value="<%=finAdjRemapsVb.getPoolCode()%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnPoolCodesLocal('txtPoolCode','','<%=finAdjRemapsVb.getCountry()%>','<%=finAdjRemapsVb.getLeBook()%>','<message:message code='poolCodes' />')"/>
						</td>
					</tr>
					<tr>
						<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="sourceId" /></td>
						<td id="tdID">
							<select class='chosen-select'  name="sourceId" id="lstSourceId" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < sourceIdAC.size(); Ctr++){
								vObjNumTab = (NumSubTabVb) sourceIdAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getSourceId())){%>
									<option <%if (Integer.parseInt(finAdjRemapsVb.getSourceId())== vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="recordType" /></td>
						<td id="tdID">
							<select class='chosen-select'  name="recordType" id="lstRecordType" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
								vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getRecordType())){%>
									<option <%if (Integer.parseInt(finAdjRemapsVb.getRecordType())== vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="frlAttributeLevel" /></td>
						<td id="tdID">
							<select class='chosen-select'  name="frlAttributeLevel" id="lstFrlAttributeLevel" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < frlAttrLevelAC.size(); Ctr++){
					    	 vObjAlphaTab = (AlphaSubTabVb) frlAttrLevelAC.get(Ctr);
			     			if(ValidationUtil.isValid(finAdjRemapsVb.getFrlAttributeLevel())){%>
			     		 		<option <%if (finAdjRemapsVb.getFrlAttributeLevel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			     			<%}else{%>
			          			<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			     			<%}}%>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="frlAttribute" /></td>
							<td id="tdID"><input class=" x-form-text x-form-field"
								type="text" autocomplete="off" name="frlAttribute"
								style="width: 240px;text-transform: uppercase;" maxlength="8" id="txtFrlAttribute"
								value="<%=finAdjRemapsVb.getFrlAttribute()%>"
								onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
								onBlur="fnEnterAlphaNumber(event, this);"> <img
								src="images/nav_screen_23.png" id="imgMrlAttributeStart"
								class="magimg"
								onclick="fnFrlAttr('txtFrlAttribute','<message:message code='frlAttribute'/>')" />
						</td>
					</tr>
					<tr>
						<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="mrlAttributeLevel" /></td>
						<td id="tdID">
						<select class='chosen-select'  name="mrlAttributeLevel" id="lstMrlAttributeLevel" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < mrlAttrLevelAC.size(); Ctr++){
					    	 vObjAlphaTab = (AlphaSubTabVb) mrlAttrLevelAC.get(Ctr);
			     			if(ValidationUtil.isValid(finAdjRemapsVb.getMrlAttributeLevel())){%>
			     		 		<option <%if (finAdjRemapsVb.getMrlAttributeLevel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			     			<%}else{%>
			          			<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			     			<%}}%>
						</select>
						</td>
						<td nowrap id="tdID"><message:message code="mrlAttribute" /></td>
							<td id="tdID"><input class=" x-form-text x-form-field"
								type="text" autocomplete="off" name="mrlAttribute"
								style="width: 240px;text-transform: uppercase;" maxlength="7" id="txtMrlAttribute"
								value="<%=finAdjRemapsVb.getMrlAttribute()%>"
								onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
								onBlur="fnEnterAlphaNumber(event, this);"> <img
								src="images/nav_screen_23.png" id="imgMrlAttributeStart"
								class="magimg"
								onclick="fnMrlAttr('txtMrlAttribute','<message:message code='mrlAttribute'/>')" />
						</td>
					</tr>
					<tr>
						<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="productAttributeLevel" /></td>
						<td id="tdID">
							<select class='chosen-select'  name="productAttributeLevel" id="lstProductAttributeLevel" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < productAttributeLevelsAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) productAttributeLevelsAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getProductAttributeLevel())){%>
									<option <%if (finAdjRemapsVb.getProductAttributeLevel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="productAttribute" /></td>
							<td id="tdID"><input class=" x-form-text x-form-field"
								type="text" autocomplete="off" name="productAttribute"
								style="width: 240px;text-transform: uppercase;" maxlength="8" id="txtProductAttribute"
								value="<%=finAdjRemapsVb.getProductAttribute()%>"
								onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
								onBlur="fnEnterAlphaNumber(event, this);"> <img
								src="images/nav_screen_23.png" id="imgMrlAttributeStart"
								class="magimg"
								onclick="fnProductAttr('txtProductAttribute','<message:message code='productAttribute'/>')" />
						</td>
					</tr>
					<tr>
						<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="oucAttributeLevel" /></td>
						<td id="tdID">
							<select class='chosen-select'  name="oucAttributeLevel" id="lstOucAttributeLevel" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < oucAttributeLevelsAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) oucAttributeLevelsAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getOucAttributeLevel())){%>
									<option <%if (finAdjRemapsVb.getOucAttributeLevel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="oucAttribute" /></td>
							<td id="tdID"><input class=" x-form-text x-form-field"
								type="text" autocomplete="off" name="oucAttribute"
								style="width: 240px;text-transform: uppercase;" maxlength="10" id="txtOucAttribute"
								value="<%=finAdjRemapsVb.getProductAttribute()%>"
								onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
								onBlur="fnEnterAlphaNumber(event, this);"> <img
								src="images/nav_screen_23.png" id="imgMrlAttributeStart"
								class="magimg"
								onclick="fnOucAttr('txtOucAttribute','<message:message code='oucAttribute'/>')" />
						</td>
					</tr>
					<tr>
						<td nowrap id="tdOriginalOuc" style="padding-top: 10Px;"><message:message code="originalOUC" /></td>
							<td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase" autocomplete="off" size="25" 
							onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="10" value="<%=finAdjRemapsVb.getOriginalOuc()%>" id="txtOriginalOuc" name="originalOuc" class=" x-form-text x-form-field">
							<img src="resources/themes/images/nav_screen_23.png" id='imgtxtVisionOuc' class="magimg" onclick="fnVisionOucLocalLocal('txtOriginalOuc','','txtCountry','txtLeBook','<message:message code='originalOUC' />')"/>
						</td>
						<td nowrap id="tdID"><message:message code="visionSBU" /></td>
							<td id="tdID">
							<select class='chosen-select'  name="visionSbu" id="lstVisionSbu" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < visionSbuAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) visionSbuAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getVisionSbu()) && (finAdjRemapsVb.getVisionSbu()!="-1")){%>
									<option <%if (finAdjRemapsVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="accountOfficer" /></td>
						 	<td id="tdID">
							<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 240px;text-transform: uppercase;" 
							autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnAccountOfficerLocal('txtAccountOfficer', '', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')"/>
						</td>
						<td nowrap id="tdID"><message:message code="costCenter" /></td>
						 	<td id="tdID">
							<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 240px;text-transform: uppercase;" 
							autocomplete="off" maxlength="10" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getCostCenter()%>" id="txtCostCenter" name="costCenter">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCostCenterLocal('txtCostCenter', '', '<message:message code='costCenter' />')"/>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdFinancialAttribute1" style="padding-top: 10Px;"><message:message code="financialAttribute1"/></td>
						<td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase" autocomplete="off" size="25" 
							onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="12" value="<%=finAdjRemapsVb.getFinancialAttribute1()%>" id="txtFinancialAttribute1" name="FinancialAttribute1" class=" x-form-text x-form-field">
						</td>
						<td nowrap id="tdFinancialAttribute2" style="padding-top: 10Px;"><message:message code="financialAttribute2"/></td>
						<td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase" autocomplete="off" size="25" 
							onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="12" value="<%=finAdjRemapsVb.getFinancialAttribute2()%>" id="txtFinancialAttribute2" name="FinancialAttribute2" class=" x-form-text x-form-field">
						</td>
					</tr>
					<tr>	
						<td nowrap id="tdFinancialAttribute3" style="padding-top: 10Px;"><message:message code="financialAttribute3"/></td>
						<td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase" autocomplete="off" size="25" 
							onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="12" value="<%=finAdjRemapsVb.getFinancialAttribute3()%>" id="txtFinancialAttribute3" name="FinancialAttribute3" class=" x-form-text x-form-field">
						</td>
					</tr>	
					<tr>
						<td colspan="6" id="tdID"><hr id="hrcol"></td>
					</tr>
					<tr>
						<td colspan="4" id="tdID"><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="customerSelections"/></label></td>
					</tr>
					<tr>
						<td nowrap id="tdContractId"><message:message code="naicsCode" /></td>
						 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase;text-align:right" autocomplete="off" size="25" 
							onkeypress="return blockNonNumbers(this, event, false, false);" onblur="fnOnlyInt(event, this);"
							maxlength="6" value="<%=finAdjRemapsVb.getNaicsCode()%>" id="txtNaicsCode" name="naicsCode" class=" x-form-text x-form-field">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnNaicsCodesLocal('txtNaicsCode','','<message:message code='naicsCode' />')"/>
						</td>
						<td nowrap id="tdID"><message:message code="cbOrgCode"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="cbOrgCode" id="lstCbOrgCode" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < cbOrgCodeAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) cbOrgCodeAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getCbOrgCode())){%>
									<option <%if (finAdjRemapsVb.getCbOrgCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="cbResidence" /></td>
							 <td id="tdID">
								<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" 
								size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
								maxlength="2" value="<%=finAdjRemapsVb.getCbResidence()%>" id="txtCbResidence" name="cbResidence" class=" x-form-text x-form-field">
								<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLocal('txtCbResidence', '', '<message:message code='cbResidence' />')"/>
							</td>
								<td nowrap id="tdID"><message:message code="cbEconomicAccountCode"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="cbEconomicActCode" id="lstCbEconomicActCode" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < cbEcoActCodeAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) cbEcoActCodeAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getCbEconomicActCode())){%>
									<option <%if (finAdjRemapsVb.getCbEconomicActCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>	
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="cbDomicile" /></td>
						 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" 
							size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
							maxlength="2" value="<%=finAdjRemapsVb.getCbDomicile()%>" id="txtCbDomicile" name="cbDomicile" class=" x-form-text x-form-field">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLocal('txtCbDomicile', '', '<message:message code='cbDomicile' />')"/>
						</td>
						<td nowrap id="tdID"><message:message code="cbNationality" /></td>
						 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" 
							size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
							maxlength="2" value="<%=finAdjRemapsVb.getCbNationality()%>" id="txtCbNationality" name="cbNationality" class=" x-form-text x-form-field">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLocal('txtCbNationality', '', '<message:message code='cbNationality'/>')"/>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="cbMajorPartyIndicator"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="cbMajorPartyIndicator" id="lstCbMajorPartyIndicator" style="width:248px;">
								<option value=""><message:message code="select" /></option>
								<option <% if("Y".equalsIgnoreCase(finAdjRemapsVb.getCbMajorPartyIndicator())){%> selected<% }%> value="Y">Yes</option>
					         	<option <% if("N".equalsIgnoreCase(finAdjRemapsVb.getCbMajorPartyIndicator())){ %> selected <% }%> value="N">No</option>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="relatedParty"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="relatedParty" id="lstRelatedParty" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < relatedPartyAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) relatedPartyAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getRelatedParty())){%>
									<option <%if (finAdjRemapsVb.getRelatedParty().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
					<td nowrap id="tdID"><message:message code="geogSubConCodeDom"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="geogSubConcenCodeDom" id="lstGeogSubConcenCodeDom" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < geoSubConcentrationCodeAC.size(); Ctr++){
								vObjNumTab = (NumSubTabVb) geoSubConcentrationCodeAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getGeogSubConcenCodeDom())){%>
									<option <%if ((Integer.parseInt(finAdjRemapsVb.getGeogSubConcenCodeDom()))==vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="geogSubConCodeNat"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="geogSubConcenCodeNat" id="lstGeogSubConcenCodeNat" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < geoSubConcentrationCodeAC.size(); Ctr++){
								vObjNumTab = (NumSubTabVb) geoSubConcentrationCodeAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getGeogSubConcenCodeNat())){%>
									<option <%if ((Integer.parseInt(finAdjRemapsVb.getGeogSubConcenCodeNat()))==vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="countryAttribute1"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="countryAttribute1" id="lstCountryAttribute1" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < countryAttribute1AC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) countryAttribute1AC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getCountryAttribute1())){%>
									<option <%if (finAdjRemapsVb.getCountryAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="countryAttribute2"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="countryAttribute2" id="lstCountryAttribute2" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < countryAttribute2AC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) countryAttribute2AC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getCountryAttribute2())){%>
									<option <%if (finAdjRemapsVb.getCountryAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="naicsAttribute1"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="naicsAttribute1" id="lstNaicsAttribute1" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < naicsAttribute1AC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) naicsAttribute1AC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getNaicsAttribute1())){%>
									<option <%if (finAdjRemapsVb.getNaicsAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="naicsAttribute2"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="naicsAttribute2" id="lstNaicsAttribute2" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < naicsAttribute2AC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) naicsAttribute2AC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getNaicsAttribute2())){%>
									<option <%if (finAdjRemapsVb.getNaicsAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="customerAttribute1" /></td>
						 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" 
							size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="11" value="<%=finAdjRemapsVb.getCustomerAttribute1()%>" id="txtCustomerAttribute1" name="customerAttribute1" class=" x-form-text x-form-field">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnAllCustomerAttributesLocal('txtCustomerAttribute1', '', '<message:message code='customerAttribute1' />')"/>
						</td>
						<td nowrap id="tdID"><message:message code="customerAttribute2" /></td>
						 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" 
							size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="11" value="<%=finAdjRemapsVb.getCustomerAttribute2()%>" id="txtCustomerAttribute2" name="customerAttribute2" class=" x-form-text x-form-field">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnAllCustomerAttributesLocal('txtCustomerAttribute2', '', '<message:message code='customerAttribute2' />')"/>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="customerAttribute3" /></td>
						 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" 
							size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="11" value="<%=finAdjRemapsVb.getCustomerAttribute3()%>" id="txtCustomerAttribute3" name="customerAttribute3" class=" x-form-text x-form-field">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnAllCustomerAttributesLocal('txtCustomerAttribute3', '', '<message:message code='customerAttribute3' />')"/>
						</td>
					</tr>
					<tr>
						<td colspan="6" id="tdID"><hr id="hrcol"></td>
					</tr>
					<tr>
						<td colspan="4" id="tdID"><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="contractsSelections"/></label></td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="dealType" /></td>
						 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" 
							size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="20" value="<%=finAdjRemapsVb.getDealType()%>" id="txtDealType" name="dealType" class=" x-form-text x-form-field">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnDealTypeLocal('txtDealType', '', '<message:message code='dealType' />')"/>
						</td>
						<td nowrap id="tdID"><message:message code="DealSubType" /></td>
						 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" 
							size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="40" value="<%=finAdjRemapsVb.getDealSubType()%>" id="txtDealSubType" name="dealSubType" class=" x-form-text x-form-field">
							<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnDealTypeLocal('txtDealSubType', '', '<message:message code='DealSubType' />')"/>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="daysRemainingMatStart" /></td>
							<td id="tdID"><input type="text" style="width: 240px;text-align: right;"
								autocomplete="off" size="25" maxlength="6"
								value="<%=finAdjRemapsVb.getDaysRemainingMatStart()%>" id="txtDaysRemainingMatStart"
								onkeypress="return blockNonNumbers(this, event, false, false);"
							    name="daysRemainingMatStart" class=" x-form-text x-form-field">
						</td>
						<td nowrap id="tdID"><message:message code="daysRemainingMatEnd" /></td>
							<td id="tdID"><input type="text" style="width: 240px;text-align: right;"
								autocomplete="off" size="25" maxlength="6"
								onkeypress="return blockNonNumbers(this, event, false, false);"
								value="<%=finAdjRemapsVb.getDaysRemainingMatEnd()%>" id="txtDaysRemainingMatEnd"
							    name="daysRemainingMatEnd" class=" x-form-text x-form-field">
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="daysStartMatStart" /></td>
							<td id="tdID"><input type="text" style="width: 240px;text-align: right;"
								autocomplete="off" size="25" maxlength="6"
								onkeypress="return blockNonNumbers(this, event, false, false);"
								value="<%=finAdjRemapsVb.getDaysStartMatStart()%>" id="txtDaysStartMatStart"
							    name="daysStartMatStart" class=" x-form-text x-form-field">
						</td>
						<td nowrap id="tdID"><message:message code="daysStartMatEnd" /></td>
							<td id="tdID"><input type="text" style="width: 240px;text-align: right;"
								autocomplete="off" size="25" maxlength="6"
								onkeypress="return blockNonNumbers(this, event, false, false);"
								value="<%=finAdjRemapsVb.getDaysStartMatEnd()%>" id="txtDaysStartMatEnd"
							    name="daysStartMatEnd" class=" x-form-text x-form-field">
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="optionType"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="optionType" id="lstOptionType" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < optionTypeAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) optionTypeAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getOptionType())){%>
									<option <%if (finAdjRemapsVb.getOptionType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="putCallIndicator"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="putCallInd" id="lstPutCallInd" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < putCallIndAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) putCallIndAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getPutCallInd())){%>
									<option <%if (finAdjRemapsVb.getPutCallInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="hedgeTradingIndicator"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="hedgeTradingInd" id="lstHedgeTradingInd" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < hedgeTradeIndAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) hedgeTradeIndAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getHedgeTradingInd())){%>
									<option <%if (finAdjRemapsVb.getHedgeTradingInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="quotedUnquoted"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="quotedUnquoted" id="lstQuotedUnquoted" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < quotedUnquotedAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) quotedUnquotedAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getQuotedUnquoted())){%>
									<option <%if (finAdjRemapsVb.getQuotedUnquoted().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="portfolioType"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="portfolioType" id="lstPortfolioType" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < portFolioTypeAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) portFolioTypeAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getPortfolioType())){%>
									<option <%if (finAdjRemapsVb.getPortfolioType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="issueId" /></td>
						 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" 
							size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="15" value="<%=finAdjRemapsVb.getIssueId()%>" id="txtIssueId" name="issueId" class=" x-form-text x-form-field">
						</td>
						<td nowrap id="tdID"><message:message code="issuerCode" /></td>
						 <td id="tdID">
							<input type="text" style="width: 240px;text-transform: uppercase;" autocomplete="off" 
							size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
							maxlength="11" value="<%=finAdjRemapsVb.getIssuerCode()%>" id="txtIssuerCode" name="issuerCode" class=" x-form-text x-form-field">
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="issueCategory"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="issueCategory" id="lstIssueCategory" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < issueCatagryAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) issueCatagryAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getIssueCategory())){%>
									<option <%if (finAdjRemapsVb.getIssueCategory().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="issueType"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="issueType" id="lstIssueType" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < issueTypeAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) issueTypeAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getIssueType())){%>
									<option <%if (finAdjRemapsVb.getIssueType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
					<td nowrap id="tdID"><message:message code="issuePortfolioType"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="issuePortfolioType" id="lstIssuePortfolioType" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < issuePortFolioTypeAC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) issuePortFolioTypeAC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getIssuePortfolioType())){%>
									<option <%if (finAdjRemapsVb.getIssuePortfolioType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="contractAttribute1"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="contractAttribute1" id="lstContractAttribute1" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < contractAttribute1AC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) contractAttribute1AC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getContractAttribute1())){%>
									<option <%if (finAdjRemapsVb.getContractAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td nowrap id="tdID"><message:message code="contractAttribute2"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="contractAttribute2" id="lstContractAttribute2" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < contractAttribute2AC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) contractAttribute2AC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getContractAttribute2())){%>
									<option <%if (finAdjRemapsVb.getContractAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					<tr>
						<td nowrap id="tdID"><message:message code="contractAttribute3"/></td>
						<td id="tdID">
							<select class='chosen-select'  name="contractAttribute3" id="lstContractAttribute3" style="width:248px;">
							<option value=""><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr < contractAttribute3AC.size(); Ctr++){
								vObjAlphaTab = (AlphaSubTabVb) contractAttribute2AC.get(Ctr);
								if(ValidationUtil.isValid(finAdjRemapsVb.getContractAttribute3())){%>
									<option <%if (finAdjRemapsVb.getContractAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
					</tr>
					</tbody>
		</table>
		</form>
	</div>
	<%
	if(strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			if(sessionStorage.getItem("CheckOperation")=='Yes'){
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<%=strResult%>",
				    type:"error"
				});
			}
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
			if(sessionStorage.getItem("CheckOperation")=='Yes'){
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true' />",
				    content:"<%=strResult%>"
				});
			}
						
			</script>
	<%}}%>
	</div>
	
	<div style="background-color: #D4EEF9 !important;border-color: #252525;border-width: 3px">
				<%@include file="buttonSaveClose.jsp" %>
	</div>