package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.AccountsDlyDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountsDlyVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class AccountsDlyWb extends AbstractWorkerBean<AccountsDlyVb>{
	private AccountsDlyDao accountsDlyDao;
	public static Logger logger = Logger.getLogger(AccountsDlyWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(5);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3); // Visin Sbu
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(6); 
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(48);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(47);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(34);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(50);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(51);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(34);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(35);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(36);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(37);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(59);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(60);
			arrListLocal.add(collTemp);			
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ACCOUNTS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<AccountsDlyVb> approvedCollection, List<AccountsDlyVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lAStatusDate = new ReviewResultVb("Account Status Date",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountStatusDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountStatusDate());
		lResult.add(lAStatusDate);		
		ReviewResultVb lAOpenDate = new ReviewResultVb("Account Open Date",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOpenDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOpenDate());
		lResult.add(lAOpenDate);		
		ReviewResultVb lCountry = new ReviewResultVb("Country",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb("LE Book",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lAccountNo = new ReviewResultVb("Account No",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountNo(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountNo());
		lResult.add(lAccountNo);
		ReviewResultVb lAccountName = new ReviewResultVb("Account Name",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountName());
		lResult.add(lAccountName);	
		ReviewResultVb lAccountType = new ReviewResultVb("Account Type",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(7),pendingCollection.get(0).getAccountType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(7),approvedCollection.get(0).getAccountType()));
		lResult.add(lAccountType);
		ReviewResultVb lFreezeStatus = new ReviewResultVb("Freeze Status",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(12),pendingCollection.get(0).getFreezeStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(12),approvedCollection.get(0).getFreezeStatus()));
		lResult.add(lFreezeStatus);
		ReviewResultVb lIBan = new ReviewResultVb("IBAN",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStrIBan(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStrIBan());
		lResult.add(lIBan);
		ReviewResultVb lAccountInd = new ReviewResultVb("Account Indicator",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),pendingCollection.get(0).getAccountIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),approvedCollection.get(0).getAccountIndicator()));
		lResult.add(lAccountInd);
		ReviewResultVb lAccountOfficer = new ReviewResultVb("Account Officer",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOfficer(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOfficer());
		lResult.add(lAccountOfficer);
		ReviewResultVb lCustomerId = new ReviewResultVb("Customer Id",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerId());
		lResult.add(lCustomerId);
		ReviewResultVb lVisionOuc = new ReviewResultVb("Vision OUC",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);		
		ReviewResultVb lVisionSbu = new ReviewResultVb("Vision SBU",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lVisionSbu);
		ReviewResultVb lVisionGlDebit = new ReviewResultVb("Vision GL Debit",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionGlDr(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionGlDr());
		lResult.add(lVisionGlDebit);
		ReviewResultVb lVisionGlCredit = new ReviewResultVb("Vision GL Credit",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionGlCr(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionGlCr());
		lResult.add(lVisionGlCredit);		
		ReviewResultVb lGlEnrichId = new ReviewResultVb("GL Enrich Id",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichId());
		lResult.add(lGlEnrichId);		
		ReviewResultVb lCurrency = new ReviewResultVb("Currency",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
		lResult.add(lCurrency);		
		ReviewResultVb lGenericOfficeAccount = new ReviewResultVb("Generic Office Account","Y".equalsIgnoreCase(pendingCollection.get(0).getGenericOfficeAccount())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getGenericOfficeAccount())?"Yes":"No"));
		lResult.add(lGenericOfficeAccount);		
		ReviewResultVb lOucStartPosition = new ReviewResultVb("OUC Start Position",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucStartPosition(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucStartPosition());
		lResult.add(lOucStartPosition);		
		ReviewResultVb lOucNumOfChar = new ReviewResultVb("OUC Num Of Char",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucNumOfChar(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucNumOfChar());
		lResult.add(lOucNumOfChar);		
		ReviewResultVb lPoolCode = new ReviewResultVb("Pool Code",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPoolCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPoolCode());
		lResult.add(lPoolCode); 
		ReviewResultVb lInterestBasisDr = new ReviewResultVb("Interest Basis Dr",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getInterestBasisDr()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getInterestBasisDr()));
		lResult.add(lInterestBasisDr);	
		ReviewResultVb lInterestBasisCr = new ReviewResultVb("Interest Basis Cr",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getInterestBasisCr()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getInterestBasisCr()));
		lResult.add(lInterestBasisCr);
		ReviewResultVb lInterestRateDr = new ReviewResultVb("Interest Rate Dr",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInterestRateDr(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestRateDr());
		lResult.add(lInterestRateDr); 
		ReviewResultVb lInterestRateCr = new ReviewResultVb("Interest Rate Cr",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInterestRateCr(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestRateCr());
		lResult.add(lInterestRateCr); 
		ReviewResultVb lCreditLine = new ReviewResultVb("Credit Line",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCreditLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCreditLine());
		lResult.add(lCreditLine); 
		ReviewResultVb lInternalAcid = new ReviewResultVb("Internal ACID",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInternalAcid(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInternalAcid());
		lResult.add(lInternalAcid);		
		ReviewResultVb lMarketingCamp = new ReviewResultVb("Marketing Campaign",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMarketingCampaign(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMarketingCampaign());
		lResult.add(lMarketingCamp);		 
		ReviewResultVb lSalesAquisitionChannel = new ReviewResultVb("Sales Acquisition Channel",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getSalesAcquisitionChannel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getSalesAcquisitionChannel()));
		lResult.add(lSalesAquisitionChannel);			
		ReviewResultVb lCrossReferalId = new ReviewResultVb("Crosssale Refer Id",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCrosssaleReferId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCrosssaleReferId());
		lResult.add(lCrossReferalId);		
		ReviewResultVb lCustomerTiring = new ReviewResultVb("Customer Tiering",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),pendingCollection.get(0).getCustomerTiering()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),approvedCollection.get(0).getCustomerTiering()));
		lResult.add(lCustomerTiring);
		ReviewResultVb lAccrualStatus = new ReviewResultVb("Accrual Status",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>)collTemp.get(6),pendingCollection.get(0).getAccrualStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>)collTemp.get(6),approvedCollection.get(0).getAccrualStatus()));
		lResult.add(lAccrualStatus);
		ReviewResultVb lAccrualFlag = new ReviewResultVb("Account Accrual Flag","C".equalsIgnoreCase(pendingCollection.get(0).getAccountAccrualFlag())?"Copy":"Open",
				("C".equalsIgnoreCase(approvedCollection.get(0).getAccountAccrualFlag())?"Copy":"Open"));
		lResult.add(lAccrualFlag);
		ReviewResultVb lAccrualStatusDate = new ReviewResultVb("Accrual Status Date",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccrualStatusDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccrualStatusDate());
		lResult.add(lAccrualStatusDate);				
		ReviewResultVb lAccrualLimitDate = new ReviewResultVb("Account Accrual Limit Date",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountAccrualLimitDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountAccrualLimitDate());
		lResult.add(lAccrualLimitDate);
		ReviewResultVb lSectorCode = new ReviewResultVb("Sector Code",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(13),pendingCollection.get(0).getSectorCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(13),approvedCollection.get(0).getSectorCode()));
		lResult.add(lSectorCode);
		ReviewResultVb lSubSectorCode = new ReviewResultVb("Sub Sector Code",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(14),pendingCollection.get(0).getSubSectorCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(14),approvedCollection.get(0).getSubSectorCode()));
		lResult.add(lSubSectorCode);
		ReviewResultVb lScanMandate = new ReviewResultVb("Scan Mandate","Y".equalsIgnoreCase(pendingCollection.get(0).getScanMandate())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getScanMandate())?"Yes":"No"));
		lResult.add(lScanMandate);
		ReviewResultVb lAAttribute1 = new ReviewResultVb("Account Attribute 1",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(9),pendingCollection.get(0).getAccountAttribute1()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(9),approvedCollection.get(0).getAccountAttribute1()));
		lResult.add(lAAttribute1);
		ReviewResultVb lAAttribute2 = new ReviewResultVb("Account Attribute 2",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(10),pendingCollection.get(0).getAccountAttribute2()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(10),approvedCollection.get(0).getAccountAttribute2()));
		lResult.add(lAAttribute2);
		ReviewResultVb lAAttribute3 = new ReviewResultVb("Account Attribute 3",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(11),pendingCollection.get(0).getAccountAttribute3()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(11),approvedCollection.get(0).getAccountAttribute3()));
		lResult.add(lAAttribute3);
		ReviewResultVb lAccountsStatus = new ReviewResultVb("Account Status",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getAccountStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getAccountStatus()));
		lResult.add(lAccountsStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	@Override
	protected void setVerifReqDeleteType(AccountsDlyVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ACCOUNTS_DLY");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(AccountsDlyVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setAccountStatusNt(5);
		vObject.setVisionSbuAT(3);
		vObject.setInterestBasisNt(6);
		vObject.setSalesAcquisitionChannelAt(48);
		vObject.setCustomerTieringAt(47);
		vObject.setAccrualStatusNt(34);
		vObject.setAccountTypeAt(50);
		vObject.setAccountIndicatorAt(51);
		vObject.setAccountAttribute1At(34);
		vObject.setAccountAttribute2At(35);
		vObject.setAccountAttribute3At(36);
		vObject.setFreezeStatusAt(37);
	}
	@Override
	protected AbstractDao<AccountsDlyVb> getScreenDao() {
		return accountsDlyDao;
	}
	@Override
	protected void doFormateData(AccountsDlyVb vObject){
		if(ValidationUtil.isValid(vObject.getGenericOfficeAccount()) &&"N".equalsIgnoreCase(vObject.getGenericOfficeAccount())){
			vObject.setOucStartPosition("");
			vObject.setOucNumOfChar("");
		}
		if(ValidationUtil.isValid(vObject.getGenericOfficeAccount()) && "-1".equalsIgnoreCase(vObject.getGenericOfficeAccount()))
			vObject.setGenericOfficeAccount("N");
		if(ValidationUtil.isValid(vObject.getAccountAccrualFlag()) && "-1".equalsIgnoreCase(vObject.getAccountAccrualFlag()))
			vObject.setAccountAccrualFlag("");
		if(!ValidationUtil.isValid(vObject.getPoolCode()))
			vObject.setPoolCode("NOTSET");
		if(ValidationUtil.isValid(vObject.getSalesAcquisitionChannel()) &&"-1".equalsIgnoreCase(vObject.getSalesAcquisitionChannel()))
			vObject.setSalesAcquisitionChannel("");
		if(ValidationUtil.isValid(vObject.getAccountAttribute1()) &&"-1".equalsIgnoreCase(vObject.getAccountAttribute1()))
			vObject.setAccountAttribute1("");		
		if(ValidationUtil.isValid(vObject.getAccountAttribute2()) &&"-1".equalsIgnoreCase(vObject.getAccountAttribute2()))
			vObject.setAccountAttribute2("");
		if(ValidationUtil.isValid(vObject.getAccountAttribute3()) &&"-1".equalsIgnoreCase(vObject.getAccountAttribute3()))
			vObject.setAccountAttribute3("");
		if(ValidationUtil.isValid(vObject.getAccountIndicator()) &&"-1".equalsIgnoreCase(vObject.getAccountIndicator()))
			vObject.setAccountIndicator("");
		if(ValidationUtil.isValid(vObject.getCustomerTiering()) &&"-1".equalsIgnoreCase(vObject.getCustomerTiering()))
			vObject.setCustomerTiering("");		
		if(ValidationUtil.isValid(vObject.getFreezeStatus()) &&"-1".equalsIgnoreCase(vObject.getFreezeStatus()))
			vObject.setFreezeStatus("NA");		
		if(ValidationUtil.isValid(vObject.getSectorCode()) &&"-1".equalsIgnoreCase(vObject.getSectorCode()))
			vObject.setSectorCode("NA");		
		if(ValidationUtil.isValid(vObject.getSubSectorCode()) &&"-1".equalsIgnoreCase(vObject.getSubSectorCode()))
			vObject.setSubSectorCode("NA");
		if(ValidationUtil.isValid(vObject.getScanMandate()) &&"-1".equalsIgnoreCase(vObject.getScanMandate()))
			vObject.setScanMandate("N");
		if(ValidationUtil.isValid(vObject.getInterestRateCr()))
			vObject.setInterestRateCr(vObject.getInterestRateCr().replaceAll(",", ""));
		if(ValidationUtil.isValid(vObject.getInterestRateDr()))
			vObject.setInterestRateDr(vObject.getInterestRateDr().replaceAll(",", ""));		
	}
	public AccountsDlyDao getAccountsDlyDao() {
		return accountsDlyDao;
	}
	public void setAccountsDlyDao(AccountsDlyDao accountsDlyDao) {
		this.accountsDlyDao = accountsDlyDao;
	}	
	@Override
	protected  ExceptionCode doValidate(AccountsDlyVb vObject){
		ExceptionCode exceptionCode = new ExceptionCode(); 
		if(! (getAccountsDlyDao().validateAccountOfficer(vObject) > 0)){
			String msg ="Country["+vObject.getCountry()+"] LE Book["+vObject.getLeBook()+"] Account Officer["+vObject.getAccountOfficer()+"] Combination does not exists in ACCOUNT_OFFICERS table."; 
			exceptionCode.setErrorMsg(msg);
			return exceptionCode;
		}
		if(!(getAccountsDlyDao().validateVisionGl(vObject, vObject.getVisionGlDr()) > 0)){
			String msg ="Country["+vObject.getCountry()+"] LE Book["+vObject.getLeBook()+"] Vision GL Debit["+vObject.getVisionGlDr()+"] Combination does not exists in GL_CODES table.";			
			exceptionCode.setErrorMsg(msg);
			return exceptionCode;
		}
		if(!(getAccountsDlyDao().validateVisionGl(vObject, vObject.getVisionGlCr()) > 0)){
			String msg ="Country["+vObject.getCountry()+"] LE Book["+vObject.getLeBook()+"] Vision GL Credit["+vObject.getVisionGlCr()+"] Combination does not exists in GL_CODES table.";			
			exceptionCode.setErrorMsg(msg);
			return exceptionCode;
		}
		if(ValidationUtil.isValid(vObject.getPoolCode()) && !(getAccountsDlyDao().validatePoolCode(vObject) > 0)){
			String msg ="Country["+vObject.getCountry()+"] LE Book["+vObject.getLeBook()+"] Pool Code["+vObject.getPoolCode()+"] combination does not exists in POOL_CODES table.";			
			exceptionCode.setErrorMsg(msg);
			return exceptionCode;
		}
		if(!(getAccountsDlyDao().validateCustomer(vObject) > 0)){
			String msg ="Country["+vObject.getCountry()+"] LE Book["+vObject.getLeBook()+"] Customer Id["+vObject.getCustomerId()+"] combination does not exists in CUSTOMERS table.";			
			exceptionCode.setErrorMsg(msg);
			return exceptionCode;
		}
		if(!(getAccountsDlyDao().validateCurrency(vObject) > 0)){
			String msg ="Currency["+vObject.getCurrency()+"] does not exists in Currencies table.";			
			exceptionCode.setErrorMsg(msg);
			return exceptionCode;			
		}
		if(ValidationUtil.isValid(vObject.getGlEnrichId())&& !(getAccountsDlyDao().validateGlEnrichId(vObject) > 0)){
				String msg ="GL Enrich Id["+vObject.getGlEnrichId()+"] combination does not exists in GL_ENRICH_IDS table.";			
				exceptionCode.setErrorMsg(msg);
				return exceptionCode;				
		}
		return exceptionCode;
	}
}
