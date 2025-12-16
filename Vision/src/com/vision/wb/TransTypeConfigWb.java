package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.ProductAttributeLevelsDao;
import com.vision.dao.TransTypeConfigDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TransTypeConfigVb;

public class TransTypeConfigWb extends AbstractDynaWorkerBean<TransTypeConfigVb>{
	private TransTypeConfigDao transTypeConfigDao;
	public static Logger logger = Logger.getLogger(TransTypeConfigWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			List<AlphaSubTabVb> listProduct = getTransTypeConfigDao().getProductLevel1();
			arrListLocal.add(listProduct);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(251);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("TRANS_TYPE_CONFIG");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<TransTypeConfigVb> approvedCollection, List<TransTypeConfigVb> pendingCollection){
		ResourceBundle bundle = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lTransTypeConfigCode = new ReviewResultVb(bundle.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lTransTypeConfigCode);
		ReviewResultVb lACBucketDesc = new ReviewResultVb(bundle.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lACBucketDesc);
		ReviewResultVb lProductAttrLevel = new ReviewResultVb(bundle.getString("productGroup"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttributeLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttributeLevel());
		lResult.add(lProductAttrLevel);		
		ReviewResultVb lAmountStart = new ReviewResultVb(bundle.getString("productCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductCode());
		lResult.add(lAmountStart);
		ReviewResultVb lAmountEnd = new ReviewResultVb(bundle.getString("transactionTypeCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransactionTypeCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransactionTypeCode());
		lResult.add(lAmountEnd);
		ReviewResultVb lDescription = new ReviewResultVb(bundle.getString("description"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransactionTypeDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransactionTypeDescription());
		lResult.add(lDescription);
		ReviewResultVb lChargeId = new ReviewResultVb(bundle.getString("chargeId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getChargeId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getChargeId());
		lResult.add(lChargeId);
		ReviewResultVb lSourceId = new ReviewResultVb(bundle.getString("sourceId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>)collTemp.get(3),Integer.parseInt(pendingCollection.get(0).getSourceId())),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>)collTemp.get(3),Integer.parseInt(approvedCollection.get(0).getSourceId())));
		lResult.add(lSourceId);
		ReviewResultVb lTransactionChannel = new ReviewResultVb(bundle.getString("TransactionChannel"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getTransactionChannel()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getTransactionChannel()));
		lResult.add(lTransactionChannel);
		ReviewResultVb lTransactionCode = new ReviewResultVb(bundle.getString("transactionCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransactionCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransactionCode());
		lResult.add(lTransactionCode);
		ReviewResultVb lIncomeCode = new ReviewResultVb(bundle.getString("incomeCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIncomeCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIncomeCode());
		lResult.add(lIncomeCode);
		ReviewResultVb lAcBucketStatus = new ReviewResultVb(bundle.getString("acBucketStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getTransTypeConfigStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getTransTypeConfigStatus()));
		lResult.add(lAcBucketStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(bundle.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb(bundle.getString("maker"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb(bundle.getString("verifier"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb(bundle.getString("dateLastModified"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb(bundle.getString("dateCreation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	@Override
	public List<ReviewResultVb> reviewRecord(TransTypeConfigVb vObject){
		try{
			List<TransTypeConfigVb> approvedCollection = getScreenDao().getQueryResultsForReview(vObject,1);
			List<TransTypeConfigVb> pendingCollection = getScreenDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	@Override
	protected void setAtNtValues(TransTypeConfigVb vObject) {
		vObject.setTransTypeConfigStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setSourceIdNt(23);
		vObject.setTransactionChannelAt(251);
		
	}

	@Override
	protected void setVerifReqDeleteType(TransTypeConfigVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("TRANS_TYPE_CONFIG");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		
	}

	@Override
	protected AbstractDao<TransTypeConfigVb> getScreenDao() {
		return transTypeConfigDao;
	}
	public TransTypeConfigDao getTransTypeConfigDao() {
		return transTypeConfigDao;
	}
	public void setTransTypeConfigDao(TransTypeConfigDao transTypeConfigDao) {
		this.transTypeConfigDao = transTypeConfigDao;
	}
}
