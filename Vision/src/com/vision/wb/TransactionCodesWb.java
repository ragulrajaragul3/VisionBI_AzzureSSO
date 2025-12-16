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
import com.vision.dao.TransactionCodesDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TransactionCodeGroupsVb;
import com.vision.vb.TransactionCodesVb;

/**
 * @author Kiran-Kumar.Karra
 *
 */
public class TransactionCodesWb extends AbstractWorkerBean<TransactionCodesVb>{
	
	private TransactionCodesDao transactionCodesDao;
	private TransactionCodeGroupsDao transactionCodeGroupsDao;
	public static Logger logger = Logger.getLogger(TransactionCodesWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(251);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(252);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(253);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(254);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("TRANSACTION_CODES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<TransactionCodesVb> approvedCollection, List<TransactionCodesVb> pendingCollection) {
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
		ReviewResultVb lSourceId = new ReviewResultVb(rsb.getString("sourceId"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSourceId() == ""?"":String.valueOf(pendingCollection.get(0).getSourceId()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSourceId() == ""?"":String.valueOf(approvedCollection.get(0).getSourceId()));
			lResult.add(lSourceId);
		ReviewResultVb lTransactionCode = new ReviewResultVb(rsb.getString("TransactionCode"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransactionCode(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransactionCode());
			lResult.add(lTransactionCode);
		ReviewResultVb lTransactionCodeDescription = new ReviewResultVb(rsb.getString("transCodeDescription"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransCodeDescription(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransCodeDescription());
			lResult.add(lTransactionCodeDescription);
		ReviewResultVb lTransactionCodeGroup = new ReviewResultVb(rsb.getString("transactionCodeGroup"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransactionCodeGroup(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransactionCodeGroup());
			lResult.add(lTransactionCodeGroup);
		ReviewResultVb lTransactionChannel = new ReviewResultVb(rsb.getString("TransactionChannel"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getTransactionChannel()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getTransactionChannel()));
			lResult.add(lTransactionChannel);
		ReviewResultVb lCurrency = new ReviewResultVb(rsb.getString("currency"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
			lResult.add(lCurrency);
		ReviewResultVb lIncludeCount = new ReviewResultVb(rsb.getString("includeCount"),"Y".equalsIgnoreCase(pendingCollection.get(0).getIncludeCount())?rsb.getString("yes"):rsb.getString("no"),
				("Y".equalsIgnoreCase(approvedCollection.get(0).getIncludeCount())?rsb.getString("yes"):rsb.getString("no")));
			lResult.add(lIncludeCount);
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
		ReviewResultVb lTcAttribute1 = new ReviewResultVb(rsb.getString("tcAttribute1"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getTcAttribute1()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getTcAttribute1()));
			lResult.add(lTcAttribute1); 
		ReviewResultVb lTcAttribute2 = new ReviewResultVb(rsb.getString("tcAttribute2"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),pendingCollection.get(0).getTcAttribute2()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),approvedCollection.get(0).getTcAttribute2()));
			lResult.add(lTcAttribute2); 
		ReviewResultVb lTcAttribute3 = new ReviewResultVb(rsb.getString("tcAttribute3"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(6),pendingCollection.get(0).getTcAttribute3()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(6),approvedCollection.get(0).getTcAttribute3()));
			lResult.add(lTcAttribute3); 
		ReviewResultVb lTransCodeStatus = new ReviewResultVb(rsb.getString("transCodeStatus"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getTransCodeStatus()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getTransCodeStatus()));
			lResult.add(lTransCodeStatus);   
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
	protected void setVerifReqDeleteType(TransactionCodesVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("TRANSACTION_CODES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));
		vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		
		vObject.setGroupFixedUnitCost(vObject.getGroupFixedUnitCost().replaceAll(",", ""));
		vObject.setGroupCost1(vObject.getGroupCost1().replaceAll(",", ""));
		vObject.setGroupCost2(vObject.getGroupCost2().replaceAll(",", ""));
		vObject.setGroupDynamicUnitCost(vObject.getGroupDynamicUnitCost().replaceAll(",", ""));		
	}
	public TransactionCodesDao getTransactionCodesDao() {
		return transactionCodesDao;
	}
	public void setTransactionCodesDao(TransactionCodesDao transactionCodesDao) {
		this.transactionCodesDao = transactionCodesDao;
	}
	@Override
	protected void setAtNtValues(TransactionCodesVb vObject){
		vObject.setSourceIdNt(23);
		vObject.setTransactionChannelAt(251);
		vObject.setTcAttribute1At(252);
		vObject.setTcAttribute2At(253);
		vObject.setTcAttribute3At(254);
		vObject.setTransCodeStatusNt(1);
		vObject.setRecordIndicatorNt(7);
	}
	@Override
	protected AbstractDao<TransactionCodesVb> getScreenDao() {
		return transactionCodesDao;
	}
	@Override
	protected void doSetDesctiptionsAfterQuery(TransactionCodesVb vObject) {
		if(ValidationUtil.isValid(vObject.getCountry()) && ValidationUtil.isValid(vObject.getLeBook()) && ValidationUtil.isValid(vObject.getTransactionCodeGroup())){
			TransactionCodeGroupsVb lTransactionCodeGroupsVb = new TransactionCodeGroupsVb();
			lTransactionCodeGroupsVb.setCountry(vObject.getCountry());
			lTransactionCodeGroupsVb.setLeBook(vObject.getLeBook());
			lTransactionCodeGroupsVb.setTransactionCodeGroup(vObject.getTransactionCodeGroup());
			List<TransactionCodeGroupsVb> lTranCodeGrps = getTransactionCodeGroupsDao().getQueryResults(lTransactionCodeGroupsVb, 0);
			if(lTranCodeGrps != null && !lTranCodeGrps.isEmpty()){
				vObject.setGroupFixedUnitCost(lTranCodeGrps.get(0).getFixedUnitCost());
				vObject.setGroupDynamicUnitCost(lTranCodeGrps.get(0).getDynamicUnitCost());
				vObject.setGroupCost1(lTranCodeGrps.get(0).getCost1());
				vObject.setGroupCost2(lTranCodeGrps.get(0).getCost2());
			}
		}
	}
	@Override
	protected void doFormateData(TransactionCodesVb vObject){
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
	public TransactionCodeGroupsDao getTransactionCodeGroupsDao() {
		return transactionCodeGroupsDao;
	}
	public void setTransactionCodeGroupsDao(
			TransactionCodeGroupsDao transactionCodeGroupsDao) {
		this.transactionCodeGroupsDao = transactionCodeGroupsDao;
	}
}