/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.TransactionCodeGroupsDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TransactionCodeGroupsVb;

/**
 * @author Kiran-Kumar.Karra
 *
 */
public class TransactionCodeGroupsWb extends AbstractWorkerBean<TransactionCodeGroupsVb>{
	
	private TransactionCodeGroupsDao transactionCodeGroupsDao;
	public static Logger logger = Logger.getLogger(TransactionCodeGroupsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("TRANSACTION_CODE_GROUPS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<TransactionCodeGroupsVb> approvedCollection, List<TransactionCodeGroupsVb> pendingCollection) {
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
		ReviewResultVb lTransactionCodeGroupDesc = new ReviewResultVb(rsb.getString("transCodeGroupDesc"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransCodeGroupDesc(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransCodeGroupDesc());
		lResult.add(lTransactionCodeGroupDesc);
		ReviewResultVb lCurrency = new ReviewResultVb(rsb.getString("currency"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
		lResult.add(lCurrency);
		ReviewResultVb lFixedUnitCost = new ReviewResultVb(rsb.getString("FixedUnitCost"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedUnitCost(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedUnitCost());
		lResult.add(lFixedUnitCost);
		ReviewResultVb lDynamicUnitCost = new ReviewResultVb(rsb.getString("DynamicUnitCost"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDynamicUnitCost(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDynamicUnitCost());
		lResult.add(lDynamicUnitCost);
		ReviewResultVb lCost1 = new ReviewResultVb(rsb.getString("Cost1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCost1(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCost1());
		lResult.add(lCost1);
		ReviewResultVb lCost2 = new ReviewResultVb(rsb.getString("Cost2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCost2(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCost2());
		lResult.add(lCost2);
		ReviewResultVb lTransCodeGroupStatus = new ReviewResultVb(rsb.getString("transCodeGroupStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getTransCodeGroupStatus()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getTransCodeGroupStatus()));
		lResult.add(lTransCodeGroupStatus);   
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
	protected void setVerifReqDeleteType(TransactionCodeGroupsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("TRANSACTION_CODE_GROUPS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));		
	}
	public TransactionCodeGroupsDao getTransactionCodeGroupsDao() {
		return transactionCodeGroupsDao;
	}
	public void setTransactionCodeGroupsDao(TransactionCodeGroupsDao transactionCodeGroupsDao) {
		this.transactionCodeGroupsDao = transactionCodeGroupsDao;
	}
	@Override
	protected void setAtNtValues(TransactionCodeGroupsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setTransCodeGroupStatusNt(1);
	}
	@Override
	protected AbstractDao<TransactionCodeGroupsVb> getScreenDao() {
		return transactionCodeGroupsDao;
	}
	@Override
	protected void doFormateData(TransactionCodeGroupsVb vObject){
		if(ValidationUtil.isValid(vObject.getFixedUnitCost())){
			vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getDynamicUnitCost())){
			vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost1())){
			vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost2())){
			vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		}
	}
}