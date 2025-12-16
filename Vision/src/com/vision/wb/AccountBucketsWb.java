package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.AccountBucketsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AccountBucketsVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class AccountBucketsWb extends AbstractDynaWorkerBean<AccountBucketsVb>{

	private AccountBucketsDao accountBucketsDao;
	public static Logger logger = Logger.getLogger(AccountBucketsWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(9);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ACCOUNT_BUCKETS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<AccountBucketsVb> approvedCollection, List<AccountBucketsVb> pendingCollection){
		ResourceBundle bundle = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lABApplicationCode = new ReviewResultVb(bundle.getString("acBucketApplicationCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), pendingCollection.get(0).getAcBucketApplicationCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), approvedCollection.get(0).getAcBucketApplicationCode()));
		lResult.add(lABApplicationCode);
		ReviewResultVb lAccountBucketsCode = new ReviewResultVb(bundle.getString("acBucketCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAcBucketCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAcBucketCode());
		lResult.add(lAccountBucketsCode);
		ReviewResultVb lACBucketDesc = new ReviewResultVb(bundle.getString("acBucketDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAcBucketDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAcBucketDescription());
		lResult.add(lACBucketDesc);
		ReviewResultVb lAmountStart = new ReviewResultVb(bundle.getString("amountStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAmountStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAmountStart());
		lResult.add(lAmountStart);
		ReviewResultVb lAmountEnd = new ReviewResultVb(bundle.getString("amountEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAmountEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAmountEnd());
		lResult.add(lAmountEnd);
		ReviewResultVb lAcBucketStatus = new ReviewResultVb(bundle.getString("acBucketStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getAcBucketStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getAcBucketStatus()));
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
	public List<ReviewResultVb> reviewRecord(AccountBucketsVb vObject){
		try{
			List<AccountBucketsVb> approvedCollection = getScreenDao().getQueryResultsForReview(vObject,1);
			List<AccountBucketsVb> pendingCollection = getScreenDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	@Override
	protected void setAtNtValues(AccountBucketsVb vObject) {
		vObject.setAcBucketApplicationCodeNt(9);
		vObject.setAcBucketStatusNt(1);
		vObject.setRecordIndicatorNt(7);
	}

	@Override
	protected void setVerifReqDeleteType(AccountBucketsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ACCOUNT_BUCKETS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		
	}

	@Override
	protected AbstractDao<AccountBucketsVb> getScreenDao() {
		return accountBucketsDao;
	}

	public AccountBucketsDao getAccountBucketsDao() {
		return accountBucketsDao;
	}

	public void setAccountBucketsDao(AccountBucketsDao accountBucketsDao) {
		this.accountBucketsDao = accountBucketsDao;
	}
}
