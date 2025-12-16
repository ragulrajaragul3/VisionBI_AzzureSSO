/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.TransactionIdMappingsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TransactionIdMappingsVb;

/**
 * @author Kiran-Kumar.Karra
 *
 */
public class TransactionIdMappingsWb extends AbstractWorkerBean<TransactionIdMappingsVb>{
	
	private TransactionIdMappingsDao transactionIdMappings;
	public static Logger logger = Logger.getLogger(TransactionIdMappingsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(27);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(251);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("TRANS_ID_MAPPINGS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<TransactionIdMappingsVb> approvedCollection, List<TransactionIdMappingsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lSourceSystem = new ReviewResultVb(rsb.getString("SourceSystem"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getSourceSystem()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getSourceSystem()));
		lResult.add(lSourceSystem);
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lProcessSequence = new ReviewResultVb(rsb.getString("ProcessSequence"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProcessSequence(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProcessSequence());
		lResult.add(lProcessSequence);
		ReviewResultVb lTransactionChannel = new ReviewResultVb(rsb.getString("TransactionChannel"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getTransactionChannel()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getTransactionChannel()));
		lResult.add(lTransactionChannel);
		ReviewResultVb lTransactionCode = new ReviewResultVb(rsb.getString("TransactionCode"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransactionCode(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransactionCode());
		lResult.add(lTransactionCode);
		ReviewResultVb lFetchCriteria1 = new ReviewResultVb(rsb.getString("FetchCriteria1"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFetchCriteria1(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFetchCriteria1());
		lResult.add(lFetchCriteria1);
		ReviewResultVb lFetchCriteria2 = new ReviewResultVb(rsb.getString("FetchCriteria2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFetchCriteria2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFetchCriteria2());
			lResult.add(lFetchCriteria2);
		ReviewResultVb lFetchCriteria3 = new ReviewResultVb(rsb.getString("FetchCriteria3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFetchCriteria3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFetchCriteria3());
			lResult.add(lFetchCriteria3);
			ReviewResultVb lFetchCriteria4 = new ReviewResultVb(rsb.getString("FetchCriteria4"),
					(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFetchCriteria4(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFetchCriteria4());
				lResult.add(lFetchCriteria4);
		ReviewResultVb lTransIdMapStatus = new ReviewResultVb(rsb.getString("transIdMapStatus"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getTransIdMapStatus()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getTransIdMapStatus()));
		lResult.add(lTransIdMapStatus); 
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
	@Override
	protected void setVerifReqDeleteType(TransactionIdMappingsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("TRANS_ID_MAPPINGS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public TransactionIdMappingsDao getTransactionIdMappingsDao() {
		return transactionIdMappings;
	}
	public void setTransactionIdMappingsDao(TransactionIdMappingsDao transactionIdMappings) {
		this.transactionIdMappings = transactionIdMappings;
	}
	@Override
	protected void setAtNtValues(TransactionIdMappingsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setTransIdMapStatusNt(1);
		vObject.setSourceSystemAt(27);
		vObject.setTransactionChannelAt(251);
	}
	@Override
	protected AbstractDao<TransactionIdMappingsVb> getScreenDao() {
		return transactionIdMappings;
	}
}