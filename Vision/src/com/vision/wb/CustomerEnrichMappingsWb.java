package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.CustomerEnrichMappingsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.CustomerEnrichMappingsVb;
import com.vision.vb.ReviewResultVb;

public class CustomerEnrichMappingsWb extends AbstractWorkerBean<CustomerEnrichMappingsVb>{
	private CustomerEnrichMappingsDao customerEnrichMappingsDao;
	public static Logger logger = Logger.getLogger(CustomerEnrichMappingsWb .class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("CUSTOMER_ENRICH_MAPPINGS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<CustomerEnrichMappingsVb> approvedCollection, List<CustomerEnrichMappingsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);

		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		
		ReviewResultVb lSourceId = new ReviewResultVb(rsb.getString("sourceId"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),Integer.parseInt(pendingCollection.get(0).getSourceId())),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),Integer.parseInt(approvedCollection.get(0).getSourceId())));
		lResult.add(lSourceId);
		
		ReviewResultVb lDealType = new ReviewResultVb(rsb.getString("DealType"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDealType(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDealType());
		lResult.add(lDealType);
		
		ReviewResultVb lDealSubType = new ReviewResultVb(rsb.getString("DealSubType"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDealSubType(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDealSubType());
		lResult.add(lDealSubType);
		
		ReviewResultVb lBsGl = new ReviewResultVb (rsb.getString("BsGl"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBsGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBsGl());
		lResult.add(lBsGl);
		
		ReviewResultVb lPlGl = new ReviewResultVb(rsb.getString("PlGl"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlGl());
		lResult.add(lPlGl);
		
		ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("GlEnrichId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichId());
		lResult.add(lGlEnrichId);
		
		ReviewResultVb lCustomerId = new ReviewResultVb(rsb.getString("CustomerId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerId());
		lResult.add(lCustomerId);
		
		ReviewResultVb lContractId = new ReviewResultVb(rsb.getString("contractId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getContractId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getContractId());
		lResult.add(lContractId);
		
		ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOUC"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);
		
		ReviewResultVb lVisionSbu = new ReviewResultVb(rsb.getString("visionSBU"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lVisionSbu);
		
		ReviewResultVb lAccountOfficer = new ReviewResultVb(rsb.getString("accountOfficer"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOfficer(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOfficer());
		lResult.add(lAccountOfficer);
		
		ReviewResultVb lRecordType = new ReviewResultVb(rsb.getString("recordType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),Integer.parseInt(pendingCollection.get(0).getRecordType())),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),Integer.parseInt(approvedCollection.get(0).getRecordType())));
		lResult.add(lRecordType);
		
		ReviewResultVb lPoolCode = new ReviewResultVb(rsb.getString("poolCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPoolCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPoolCode());
		lResult.add(lPoolCode);
		ReviewResultVb lCustomerEnrichMapStatus = new ReviewResultVb(rsb.getString("customerEMStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getCustomerEmStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getCustomerEmStatus()));
		lResult.add(lCustomerEnrichMapStatus);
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
	public CustomerEnrichMappingsDao getCustomerEnrichMappingsDao() {
		return customerEnrichMappingsDao;
	}
	public void setCustomerEnrichMappingsDao(
			CustomerEnrichMappingsDao customerEnrichMappingsDao) {
		this.customerEnrichMappingsDao = customerEnrichMappingsDao;
	}
	@Override
	protected AbstractDao<CustomerEnrichMappingsVb> getScreenDao() {
		return customerEnrichMappingsDao;
	}
	@Override
	protected void setVerifReqDeleteType(CustomerEnrichMappingsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("CUSTOMER_ENRICH_MAPPINGS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}	
	@Override
	protected void setAtNtValues(CustomerEnrichMappingsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setCustomerEmStatusNt(1);
		vObject.setRecordTypeNt(22);
		vObject.setSourceIdNt(23);
		vObject.setVisionSbuAt(3);
	}
	
	
}
