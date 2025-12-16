package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.ContractDpdDao;
import com.vision.dao.ContractLoansDao;
import com.vision.dao.ContractOdsDao;
import com.vision.dao.ContractSchedulesDao;
import com.vision.dao.ContractTreasuryDao;
import com.vision.dao.ContractsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ContractExtrasVb;
import com.vision.vb.ContractIssuesVb;
import com.vision.vb.ContractLegsVb;
import com.vision.vb.ContractLoansVb;
import com.vision.vb.ContractOdsVb;
import com.vision.vb.ContractSchedulesVb;
import com.vision.vb.ContractTreasuryVb;
import com.vision.vb.ContractsDpdVb;
import com.vision.vb.ContractsVb;
import com.vision.vb.ReviewResultVb;

public class ContractsWb extends AbstractWorkerBean<ContractsVb>{
	private ContractsDao contractsDao;
	private ContractTreasuryDao contractTreasuryDao; 
	private ContractLoansDao contractLoansDao;
	private ContractSchedulesDao contractSchedulesDao;
	private ContractDpdDao contractDpdDao; 
	private ContractOdsDao contractOdsDao; 
	public static Logger logger = Logger.getLogger(ContractsWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(5);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(34);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(18);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(8);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("CONTRACTS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	public ArrayList getContractExtrasPageLoadValues(ContractExtrasVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(93);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(94);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(95);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(96);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(97);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(61);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(62);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(63);
			arrListLocal.add(collTemp);				
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(64);
			arrListLocal.add(collTemp);				
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(65);
			arrListLocal.add(collTemp);				
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(58);
			arrListLocal.add(collTemp);				
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(31);
			arrListLocal.add(collTemp);				
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(32);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(33);
			arrListLocal.add(collTemp);
			collTemp = getContractsDao().getQueryResultsForExtras(dObj);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public ArrayList getContractIssuePageLoadValues(ContractIssuesVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(81);
			arrListLocal.add(collTemp);				
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(98);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(82);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(83);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(84);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(85);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(86);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(87);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(88);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(89);
			arrListLocal.add(collTemp);			
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(6); 
			arrListLocal.add(collTemp);
			collTemp = getContractsDao().getQueryResultsForIssues(dObj);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public ArrayList getContractLegsPageLoadValues(ContractLegsVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(90);
			arrListLocal.add(collTemp);				
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(91);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(92);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(6);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(61);
			arrListLocal.add(collTemp);			
			collTemp = getContractsDao().getQueryResultsLegs(dObj);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public ExceptionCode getQueryResultsForContractTreasury(ContractTreasuryVb dobj){
		dobj.setVerificationRequired(false);
		List<ContractTreasuryVb> collTemp = getContractTreasuryDao().getQueryResultsfoTreasury(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Contract Treasury", 41, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Contract Treasury", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultsForContractSchedules(ContractSchedulesVb dobj){
		dobj.setVerificationRequired(false);
		List<ContractSchedulesVb> collTemp = getContractSchedulesDao().getQueryResultsfoSchedules(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Contract Schedules", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Contract Schedules", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ExceptionCode getQueryResultsForContractOds(ContractOdsVb dobj){
		dobj.setVerificationRequired(false);
		List<ContractOdsVb> collTemp = getContractOdsDao().getQueryResultsforContractOds(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Contract ODs", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Contract ODs", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ArrayList getContractLoansPageLoadValues(ContractLoansVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			dObj.setVerificationRequired(false);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(99); 
			arrListLocal.add(collTemp);		
			ExceptionCode eCode = getQueryResultsForContractLoans(dObj);
			arrListLocal.add(eCode);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public ExceptionCode getQueryResultsForContractLoans(ContractLoansVb dobj){
		dobj.setVerificationRequired(false);
		List<ContractLoansVb> collTemp = getContractLoansDao().getQueryResultsForLoans(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Contract Loans", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Contract Loans", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ArrayList getContractsDpdPageLoadValues(ContractsDpdVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			dObj.setVerificationRequired(false);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(8); 
			arrListLocal.add(collTemp);		
			ExceptionCode eCode = getQueryResultsForContractsDpd(dObj);
			arrListLocal.add(eCode);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getQueryResultsForContractsDpd(ContractsDpdVb dobj){
		dobj.setVerificationRequired(false);
		List<ContractsDpdVb> collTemp = getContractDpdDao().getQueryResultsForContractDpd(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Contract DPD", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Contract DPD", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<ContractsVb> approvedCollection, List<ContractsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lContractSeqNo = new ReviewResultVb(rsb.getString("contractSequenceNo"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getContractSequenceNumber(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getContractSequenceNumber());
		lResult.add(lContractSeqNo);
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lCustomerId = new ReviewResultVb(rsb.getString("CustomerId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerId());
		lResult.add(lCustomerId);
		ReviewResultVb lContractId = new ReviewResultVb(rsb.getString("contractId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getContractId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getContractId());
		lResult.add(lContractId);
		ReviewResultVb lRecordType = new ReviewResultVb(rsb.getString("recordType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getRecordType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getRecordType()));
		lResult.add(lRecordType);
		ReviewResultVb lSourceId = new ReviewResultVb(rsb.getString("sourceId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getSourceId()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getSourceId()));
		lResult.add(lSourceId);		
		ReviewResultVb lPrincipalGl = new ReviewResultVb(rsb.getString("principalGL"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPrincipalGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPrincipalGl());
		lResult.add(lPrincipalGl);
		ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("glEnrichId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichId());
		lResult.add(lGlEnrichId);
		ReviewResultVb lPoolCode = new ReviewResultVb(rsb.getString("poolCode"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPoolCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPoolCode());
		lResult.add(lPoolCode);
		ReviewResultVb lMisCurrency = new ReviewResultVb(rsb.getString("misCurrencyMIS"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMisCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMisCurrency());
		lResult.add(lMisCurrency); 		
		ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOuc"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);
		ReviewResultVb lVisionSbu = new ReviewResultVb(rsb.getString("visionSBU"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(6),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(6),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lVisionSbu);
		ReviewResultVb lAccountOfficer = new ReviewResultVb(rsb.getString("accountOfficer"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOfficer(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOfficer());
		lResult.add(lAccountOfficer);
		ReviewResultVb lDealType = new ReviewResultVb(rsb.getString("dealType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDealType(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDealType());
		lResult.add(lDealType);
		ReviewResultVb lDealSubType = new ReviewResultVb(rsb.getString("DealSubType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDealSubType(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDealSubType());
		lResult.add(lDealSubType);		
		ReviewResultVb lStartDate = new ReviewResultVb(rsb.getString("startDate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStartDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStartDate());
		lResult.add(lStartDate);		
		ReviewResultVb lMaturityDate = new ReviewResultVb(rsb.getString("maturityDate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaturityDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaturityDate());
		lResult.add(lMaturityDate);		
		ReviewResultVb lDaysRemainingMat = new ReviewResultVb(rsb.getString("daysRemainingMat"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDaysRemainingMat(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDaysRemainingMat());
		lResult.add(lDaysRemainingMat);		
		ReviewResultVb lDaysStartMat = new ReviewResultVb(rsb.getString("daysStartMat"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDaysStartMat(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDaysStartMat());
		lResult.add(lDaysStartMat);
		ReviewResultVb lInterestRate = new ReviewResultVb(rsb.getString("interestRate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInterestRate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestRate());
		lResult.add(lInterestRate);		
		ReviewResultVb lCostOfRate = new ReviewResultVb(rsb.getString("costOfFundsRate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCostOfFundsRate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCostOfFundsRate());
		lResult.add(lCostOfRate);		
		ReviewResultVb lIssueId = new ReviewResultVb(rsb.getString("issueId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIssueId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIssueId());
		lResult.add(lIssueId);		
		ReviewResultVb lAccrualStatus = new ReviewResultVb(rsb.getString("accrualStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getAccrualStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getAccrualStatus()));
		lResult.add(lAccrualStatus);		
		ReviewResultVb lSettlementDate = new ReviewResultVb(rsb.getString("settlementDate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSettlementDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSettlementDate());
		lResult.add(lSettlementDate);		
		ReviewResultVb lPrincipalAmount = new ReviewResultVb(rsb.getString("principalAmount"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPrincipalAmt(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPrincipalAmt());
		lResult.add(lPrincipalAmount);		
		ReviewResultVb lContractStatus = new ReviewResultVb(rsb.getString("contractStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(5),pendingCollection.get(0).getContractStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(5),approvedCollection.get(0).getContractStatus()));
		lResult.add(lContractStatus);
		ReviewResultVb lStatus = new ReviewResultVb(rsb.getString("status"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getStatus()));
		lResult.add(lStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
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
	protected void setVerifReqDeleteType(ContractsVb vObject){
		//verification on Contracts is always Y. So hard coding the value.
		vObject.setStaticDelete(true);
		vObject.setVerificationRequired(true);
	}
	@Override
	protected void setAtNtValues(ContractsVb vObject){
		vObject.setStatusNt(5);
		vObject.setRecordIndicatorNt(7);
		vObject.setVisionSbuAt(3);
		vObject.setRecordTypeNt(22);
		vObject.setAccrualStatusNt(34);
		vObject.setSourceIdNt(23);
		vObject.setContractStatusNt(18);
	}
	@Override
	protected AbstractDao<ContractsVb> getScreenDao() {
		return contractsDao;
	}
	public ContractsDao getContractsDao() {
		return contractsDao;
	}
	public void setContractsDao(ContractsDao contractsDao) {
		this.contractsDao = contractsDao;
	}
	@Override
	protected void doFormateData(ContractsVb vObject){
		if(ValidationUtil.isValid(vObject.getPrincipalAmt())){
			vObject.setPrincipalAmt(vObject.getPrincipalAmt().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getInterestRate())){
			vObject.setInterestRate(vObject.getInterestRate().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCostOfFundsRate())){
			vObject.setCostOfFundsRate(vObject.getCostOfFundsRate().replaceAll(",", ""));
		}
	}	
	@Override
	protected void doSetDesctiptionsAfterQuery(ContractsVb vObject){
		List<ContractsVb> lResult = getContractsDao().getCustomeName(vObject);
		if(lResult != null && !lResult.isEmpty()){
			vObject.setCustomerIdDesc(lResult.get(0).getCustomerIdDesc());
		}		
		List<ContractsVb> lResult1 = getContractsDao().getAccountOfficerName(vObject);
		if(lResult1 != null && !lResult1.isEmpty()){
			vObject.setAccountOfficerDesc(lResult1.get(0).getAccountOfficerDesc());
		}		
		List<ContractsVb> lResult2 = getContractsDao().getGlDescription(vObject);
		if(lResult2 != null && !lResult2.isEmpty()){
			vObject.setPrincipalGlDesc(lResult2.get(0).getPrincipalGlDesc());
		}
		List<ContractsVb> lResult3 = getContractsDao().getVisionOucDescription(vObject);
		if(lResult3 != null && !lResult3.isEmpty()){
			vObject.setVisionOucDesc(lResult3.get(0).getVisionOucDesc());
		}		
		vObject.setLegsCount(getContractsDao().getCountLegs(vObject));
		vObject.setExtrasCount(getContractsDao().getCountExtras(vObject));
		vObject.setSchedulesCount(getContractsDao().getCountSchudles(vObject));
		vObject.setDoCount(getContractsDao().getCountOds(vObject));
		vObject.setLoansCount(getContractsDao().getCountLoans(vObject));
		vObject.setDpdCount(getContractsDao().getCountDpd(vObject));
	}
	public ContractTreasuryDao getContractTreasuryDao() {
		return contractTreasuryDao;
	}
	public void setContractTreasuryDao(ContractTreasuryDao contractTreasuryDao) {
		this.contractTreasuryDao = contractTreasuryDao;
	}
	public ContractLoansDao getContractLoansDao() {
		return contractLoansDao;
	}
	public void setContractLoansDao(ContractLoansDao contractLoansDao) {
		this.contractLoansDao = contractLoansDao;
	}
	public ContractSchedulesDao getContractSchedulesDao() {
		return contractSchedulesDao;
	}
	public void setContractSchedulesDao(ContractSchedulesDao contractSchedulesDao) {
		this.contractSchedulesDao = contractSchedulesDao;
	}
	public ContractDpdDao getContractDpdDao() {
		return contractDpdDao;
	}
	public void setContractDpdDao(ContractDpdDao contractDpdDao) {
		this.contractDpdDao = contractDpdDao;
	}
	public ContractOdsDao getContractOdsDao() {
		return contractOdsDao;
	}
	public void setContractOdsDao(ContractOdsDao contractOdsDao) {
		this.contractOdsDao = contractOdsDao;
	}
}
