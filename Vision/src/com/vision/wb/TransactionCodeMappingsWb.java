package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.TransactionCodeMappingsDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TransactionCodeMappingsVb;

public class TransactionCodeMappingsWb extends AbstractWorkerBean<TransactionCodeMappingsVb>{
	private TransactionCodeMappingsDao transactionCodeMappingsDao;
	public static Logger logger = Logger.getLogger(TransactionCodeMappingsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("TRANSACTION_CODE_MAPPINGS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<TransactionCodeMappingsVb> approvedCollection, List<TransactionCodeMappingsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
        ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
        ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
        lResult.add(lCountry);
        ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
        lResult.add(lLeBook);
        ReviewResultVb lTransactionCodeGroup = new ReviewResultVb(rsb.getString("transactionCodeGroup"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransactionCodeGroup(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransactionCodeGroup());
        lResult.add(lTransactionCodeGroup);
        ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("glEnrichId"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichId(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichId());
        lResult.add(lGlEnrichId); 
        ReviewResultVb lTaxAllowable = new ReviewResultVb(rsb.getString("taxAllowable"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTaxAllowable(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTaxAllowable());
        lResult.add(lTaxAllowable);
        ReviewResultVb lMrlLineDr = new ReviewResultVb(rsb.getString("MrlLineDr"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlLineDr(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlLineDr());
        lResult.add(lMrlLineDr);
        ReviewResultVb lMrlLineCr = new ReviewResultVb(rsb.getString("MrlLineCr"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlLineCr(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlLineCr());
        lResult.add(lMrlLineCr);
        ReviewResultVb lProduct = new ReviewResultVb(rsb.getString("product"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProduct(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProduct());
        lResult.add(lProduct);
        ReviewResultVb lProcessOuc = new ReviewResultVb(rsb.getString("ProcessOuc"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProcessOuc(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProcessOuc());
        lResult.add(lProcessOuc);
        ReviewResultVb lOucOverride = new ReviewResultVb(rsb.getString("OucOverride"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucOverride(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucOverride());
        lResult.add(lOucOverride);
        ReviewResultVb lTransCodeMappingsStatus = new ReviewResultVb(rsb.getString("transCodeMappingsStatus"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getTransCodeMappingsStatus()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getTransCodeMappingsStatus()));
        lResult.add(lTransCodeMappingsStatus);   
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
	public TransactionCodeMappingsDao getTransactionCodeMappingsDao() {
		return transactionCodeMappingsDao;
	}
	public void setTransactionCodeMappingsDao(
			TransactionCodeMappingsDao transactionCodeMappingsDao) {
		this.transactionCodeMappingsDao = transactionCodeMappingsDao;
	}
	@Override
	protected void setVerifReqDeleteType(TransactionCodeMappingsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("TRANSACTION_CODE_MAPPINGS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(TransactionCodeMappingsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setTransCodeMappingsStatusNt(1);
	}
	@Override
	protected AbstractDao<TransactionCodeMappingsVb> getScreenDao() {
		return transactionCodeMappingsDao;
	}
	@Override
	protected void doFormateData(TransactionCodeMappingsVb vObject){
		if(!ValidationUtil.isValid(vObject.getTaxAllowable())){
			vObject.setTaxAllowable("0");
		}
	}
}

