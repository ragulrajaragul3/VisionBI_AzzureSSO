package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.AccountsDlyGLDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountsDlyGLVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class AccountsDlyGLWb extends AbstractWorkerBean<AccountsDlyGLVb>{
	private AccountsDlyGLDao accountsDlyGLDao;
	public static Logger logger = Logger.getLogger(AccountsDlyGLWb.class);
	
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
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(171);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(172);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(173);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(174);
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
	protected List<ReviewResultVb> transformToReviewResults(List<AccountsDlyGLVb> approvedCollection, List<AccountsDlyGLVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lAStatusDate = new ReviewResultVb(rsb.getString("accountStatusDate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountStatusDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountStatusDate());
		lResult.add(lAStatusDate);		
		ReviewResultVb lAOpenDate = new ReviewResultVb(rsb.getString("accountOpenDate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOpenDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOpenDate());
		lResult.add(lAOpenDate);		
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lAccountNo = new ReviewResultVb(rsb.getString("accountNo"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountNo(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountNo());
		lResult.add(lAccountNo);
		ReviewResultVb lAccountName = new ReviewResultVb(rsb.getString("accountName"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountName());
		lResult.add(lAccountName);	
		ReviewResultVb lAccountType = new ReviewResultVb(rsb.getString("accountType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(7),pendingCollection.get(0).getAccountType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(7),approvedCollection.get(0).getAccountType()));
		lResult.add(lAccountType);
		ReviewResultVb lFreezeStatus = new ReviewResultVb(rsb.getString("freezeStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(12),pendingCollection.get(0).getFreezeStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(12),approvedCollection.get(0).getFreezeStatus()));
		lResult.add(lFreezeStatus);
		ReviewResultVb lIBan = new ReviewResultVb(rsb.getString("iban"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStrIBan(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStrIBan());
		lResult.add(lIBan);
		ReviewResultVb lAccountInd = new ReviewResultVb(rsb.getString("accountIndicator"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),pendingCollection.get(0).getAccountIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),approvedCollection.get(0).getAccountIndicator()));
		lResult.add(lAccountInd);
		ReviewResultVb lAccountOfficer = new ReviewResultVb(rsb.getString("accountOfficer"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOfficer(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOfficer());
		lResult.add(lAccountOfficer);
		ReviewResultVb lCustomerId = new ReviewResultVb(rsb.getString("customerId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerId());
		lResult.add(lCustomerId);
		ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOUC"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);		
		ReviewResultVb lVisionSbu = new ReviewResultVb(rsb.getString("visionSBU"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lVisionSbu);
		ReviewResultVb lVisionGlDebit = new ReviewResultVb(rsb.getString("visionGL"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionGl());
		lResult.add(lVisionGlDebit);
		ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("glEnrichId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichId());
		lResult.add(lGlEnrichId);		
		ReviewResultVb lCurrency = new ReviewResultVb(rsb.getString("currency"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
		lResult.add(lCurrency);		
		ReviewResultVb lGenericOfficeAccount = new ReviewResultVb(rsb.getString("genericOfficeAccount"),"Y".equalsIgnoreCase(pendingCollection.get(0).getGenericOfficeAccount())?rsb.getString("yes"):rsb.getString("no"),
				("Y".equalsIgnoreCase(approvedCollection.get(0).getGenericOfficeAccount())?rsb.getString("yes"):rsb.getString("no")));
		lResult.add(lGenericOfficeAccount);		
		ReviewResultVb lOucStartPosition = new ReviewResultVb(rsb.getString("oucstartPosition"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucStartPosition(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucStartPosition());
		lResult.add(lOucStartPosition);		
		ReviewResultVb lOucNumOfChar = new ReviewResultVb(rsb.getString("oucNumOfChar"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucNumOfChar(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucNumOfChar());
		lResult.add(lOucNumOfChar);		
		ReviewResultVb lPoolCode = new ReviewResultVb(rsb.getString("poolCode"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPoolCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPoolCode());
		lResult.add(lPoolCode); 
		ReviewResultVb lInterestBasisDr = new ReviewResultVb(rsb.getString("interestBasisDr"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getInterestBasisDr()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getInterestBasisDr()));
		lResult.add(lInterestBasisDr);	
		ReviewResultVb lInterestBasisCr = new ReviewResultVb(rsb.getString("interestBasisCr"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getInterestBasisCr()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getInterestBasisCr()));
		lResult.add(lInterestBasisCr);
		ReviewResultVb lInterestRateDr = new ReviewResultVb(rsb.getString("interestRateDr"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInterestRateDr(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestRateDr());
		lResult.add(lInterestRateDr); 
		ReviewResultVb lInterestRateCr = new ReviewResultVb(rsb.getString("interestRateCr"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInterestRateCr(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestRateCr());
		lResult.add(lInterestRateCr); 
		ReviewResultVb lCreditLine = new ReviewResultVb(rsb.getString("creditLine"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCreditLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCreditLine());
		lResult.add(lCreditLine); 
		ReviewResultVb lInternalAcid = new ReviewResultVb(rsb.getString("internalACID"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInternalAcid(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInternalAcid());
		lResult.add(lInternalAcid);		
		ReviewResultVb lMarketingCamp = new ReviewResultVb(rsb.getString("marketingCampaign"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMarketingCampaign(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMarketingCampaign());
		lResult.add(lMarketingCamp);		 
		ReviewResultVb lSalesAquisitionChannel = new ReviewResultVb(rsb.getString("salesAcquisitionChannel"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getSalesAcquisitionChannel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getSalesAcquisitionChannel()));
		lResult.add(lSalesAquisitionChannel);			
		ReviewResultVb lCrossReferalId = new ReviewResultVb(rsb.getString("crosssaleReferId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCrosssaleReferId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCrosssaleReferId());
		lResult.add(lCrossReferalId);		
		ReviewResultVb lCustomerTiring = new ReviewResultVb(rsb.getString("customerTiering"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),pendingCollection.get(0).getCustomerTiering()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),approvedCollection.get(0).getCustomerTiering()));
		lResult.add(lCustomerTiring);
		ReviewResultVb lAccrualStatus = new ReviewResultVb(rsb.getString("accrualStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>)collTemp.get(6),pendingCollection.get(0).getAccrualStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>)collTemp.get(6),approvedCollection.get(0).getAccrualStatus()));
		lResult.add(lAccrualStatus);
		ReviewResultVb lAccrualFlag = new ReviewResultVb(rsb.getString("accountAccrualFlag"),"C".equalsIgnoreCase(pendingCollection.get(0).getAccountAccrualFlag())?"Copy":"Open",
				("C".equalsIgnoreCase(approvedCollection.get(0).getAccountAccrualFlag())?"Copy":"Open"));
		lResult.add(lAccrualFlag);
		ReviewResultVb lAccrualStatusDate = new ReviewResultVb(rsb.getString("accrualStatusDate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccrualStatusDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccrualStatusDate());
		lResult.add(lAccrualStatusDate);				
		ReviewResultVb lAccrualLimitDate = new ReviewResultVb(rsb.getString("accountAccrualLimitDate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountAccrualLimitDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountAccrualLimitDate());
		lResult.add(lAccrualLimitDate);
		ReviewResultVb lSectorCode = new ReviewResultVb(rsb.getString("sectorCode"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(13),pendingCollection.get(0).getSectorCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(13),approvedCollection.get(0).getSectorCode()));
		lResult.add(lSectorCode);
		ReviewResultVb lSubSectorCode = new ReviewResultVb(rsb.getString("subSectorCode"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(14),pendingCollection.get(0).getSubSectorCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(14),approvedCollection.get(0).getSubSectorCode()));
		lResult.add(lSubSectorCode);
		ReviewResultVb lScanMandate = new ReviewResultVb(rsb.getString("scanMandate"),"Y".equalsIgnoreCase(pendingCollection.get(0).getScanMandate())?rsb.getString("yes"):rsb.getString("no"),
				("Y".equalsIgnoreCase(approvedCollection.get(0).getScanMandate())?rsb.getString("yes"):rsb.getString("no")));
		lResult.add(lScanMandate);
		ReviewResultVb lSchemeCode = new ReviewResultVb(rsb.getString("schemeCode"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(15),pendingCollection.get(0).getSchemeCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(15),approvedCollection.get(0).getSchemeCode()));
		lResult.add(lSchemeCode);
		ReviewResultVb lCbOrgCode1 = new ReviewResultVb(rsb.getString("cbOrgCOde1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(15),pendingCollection.get(0).getCbOrgCode1()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(15),approvedCollection.get(0).getCbOrgCode1()));
		lResult.add(lCbOrgCode1);
		ReviewResultVb lCbOrgCode2 = new ReviewResultVb(rsb.getString("cbOrgCOde2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(15),pendingCollection.get(0).getCbOrgCode2()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(15),approvedCollection.get(0).getCbOrgCode2()));
		lResult.add(lCbOrgCode2);
		ReviewResultVb lCbOrgCode3 = new ReviewResultVb(rsb.getString("cbOrgCOde3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(17),pendingCollection.get(0).getCbOrgCode3()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(17),approvedCollection.get(0).getCbOrgCode3()));
		lResult.add(lCbOrgCode3);
		ReviewResultVb lAAttribute1 = new ReviewResultVb(rsb.getString("accountAttribute1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(9),pendingCollection.get(0).getAccountAttribute1()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(9),approvedCollection.get(0).getAccountAttribute1()));
		lResult.add(lAAttribute1);
		ReviewResultVb lAAttribute2 = new ReviewResultVb(rsb.getString("accountAttribute2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(10),pendingCollection.get(0).getAccountAttribute2()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(10),approvedCollection.get(0).getAccountAttribute2()));
		lResult.add(lAAttribute2);
		ReviewResultVb lAAttribute3 = new ReviewResultVb(rsb.getString("accountAttribute3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(11),pendingCollection.get(0).getAccountAttribute3()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(11),approvedCollection.get(0).getAccountAttribute3()));
		lResult.add(lAAttribute3);
		ReviewResultVb lAccountsStatus = new ReviewResultVb(rsb.getString("accountStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getAccountStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getAccountStatus()));
		lResult.add(lAccountsStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb(rsb.getString("maker"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb(rsb.getString("verifier"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb(rsb.getString("dateLastModified"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb(rsb.getString("dateCreation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	@Override
	protected void setVerifReqDeleteType(AccountsDlyGLVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ACCOUNTS_DLY");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(AccountsDlyGLVb vObject){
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
		vObject.setSchemeCodeAt(171);
		vObject.setCbOrgCode1At(172);
		vObject.setCbOrgCode2At(172);
		vObject.setCbOrgCode3At(172);
	}
	@Override
	protected AbstractDao<AccountsDlyGLVb> getScreenDao() {
		return accountsDlyGLDao;
	}
	@Override
	protected void doFormateData(AccountsDlyGLVb vObject){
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
		if("-1".equalsIgnoreCase(vObject.getSchemeCode()))
			vObject.setSchemeCode("NA");
		if("-1".equalsIgnoreCase(vObject.getCbOrgCode1()))
			vObject.setCbOrgCode1("NA");
		if("-1".equalsIgnoreCase(vObject.getCbOrgCode2()))
			vObject.setCbOrgCode2("NA");
		if("-1".equalsIgnoreCase(vObject.getCbOrgCode3()))
			vObject.setCbOrgCode3("NA");
	}
	@Override
	protected  ExceptionCode doValidate(AccountsDlyGLVb vObject){
		ExceptionCode exceptionCode = new ExceptionCode(); 
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(! (getAccountsDlyGLDao().validateAccountOfficer(vObject) > 0)){
			String msg = rsb.getString("country")+"["+vObject.getCountry()+"] "+ rsb.getString("leBook")+"["+vObject.getLeBook()+"] "+rsb.getString("accountOfficer")+"["+vObject.getAccountOfficer()+"] "+rsb.getString("combinationdoesnotexistsin")+" ACCOUNT_OFFICERS "+rsb.getString("table")+"."; 
			exceptionCode.setErrorMsg(msg);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		if(!(getAccountsDlyGLDao().validateVisionGl(vObject, vObject.getVisionGl()) > 0)){
			String msg = rsb.getString("country")+"["+vObject.getCountry()+"] "+ rsb.getString("leBook")+"["+vObject.getLeBook()+"] "+rsb.getString("visionGLDebit")+"["+vObject.getVisionGl()+"] "+rsb.getString("combinationdoesnotexistsin")+" GL_CODES "+rsb.getString("table")+".";		
			exceptionCode.setErrorMsg(msg);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		if(ValidationUtil.isValid(vObject.getPoolCode()) && !(getAccountsDlyGLDao().validatePoolCode(vObject) > 0)){
			String msg =rsb.getString("country")+"["+vObject.getCountry()+"] "+ rsb.getString("leBook")+"["+vObject.getLeBook()+"] "+rsb.getString("poolCode")+"["+vObject.getPoolCode()+"] "+rsb.getString("combinationdoesnotexistsin")+" POOL_CODES "+rsb.getString("table")+".";			
			exceptionCode.setErrorMsg(msg);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		if(!(getAccountsDlyGLDao().validateCustomer(vObject) > 0)){
			String msg =rsb.getString("country")+"["+vObject.getCountry()+"] "+ rsb.getString("leBook")+"["+vObject.getLeBook()+"] "+rsb.getString("customerId")+"["+vObject.getCustomerId()+"] "+rsb.getString("combinationdoesnotexistsin")+" CUSTOMERS "+rsb.getString("table")+".";			
			exceptionCode.setErrorMsg(msg);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		if(!(getAccountsDlyGLDao().validateCurrency(vObject) > 0)){
			String msg =rsb.getString("currency")+"["+vObject.getCurrency()+"] "+ rsb.getString("doesnotexistsin")+" Currencies "+rsb.getString("table")+".";			
			exceptionCode.setErrorMsg(msg);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;			
		}
		if(ValidationUtil.isValid(vObject.getGlEnrichId())&& !(getAccountsDlyGLDao().validateGlEnrichId(vObject) > 0)){
				String msg =rsb.getString("glEnrichId")+"["+vObject.getGlEnrichId()+"] "+rsb.getString("combinationdoesnotexistsin")+" GL_ENRICH_IDS "+rsb.getString("table")+".";			
				exceptionCode.setErrorMsg(msg);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;				
		}
		return exceptionCode;
	}
	public AccountsDlyGLDao getAccountsDlyGLDao() {
		return accountsDlyGLDao;
	}
	public void setAccountsDlyGLDao(AccountsDlyGLDao accountsDlyGLDao) {
		this.accountsDlyGLDao = accountsDlyGLDao;
	}
}
