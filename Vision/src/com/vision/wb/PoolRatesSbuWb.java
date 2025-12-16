package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.PoolRatesSbuDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.PoolRatesVb;
import com.vision.vb.ReviewResultVb;

public class PoolRatesSbuWb extends AbstractDynaWorkerBean<PoolRatesVb>{
	private PoolRatesSbuDao poolRatesSbuDao;
	public static Logger logger = Logger.getLogger(PoolRatesSbuWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("POOL_RATES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<PoolRatesVb> approvedCollection, List<PoolRatesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lDataSource = new ReviewResultVb(rsb.getString("dataSource"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getDataSource()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getDataSource()));
		lResult.add(lDataSource);
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());
		lResult.add(lYear);
		ReviewResultVb lMonth = new ReviewResultVb(rsb.getString("month"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMonth(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMonth());
		lResult.add(lMonth);
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lCurrency = new ReviewResultVb(rsb.getString("currency"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
		lResult.add(lCurrency);
		ReviewResultVb lVisionSbu = new ReviewResultVb(rsb.getString("visionSBU"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lVisionSbu);
		ReviewResultVb lintRateStart = new ReviewResultVb(rsb.getString("interestRateStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInterestRateStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestRateStart());
		lResult.add(lintRateStart);
		ReviewResultVb lintRateEnd = new ReviewResultVb(rsb.getString("interestRateEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInterestRateEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestRateEnd());
		lResult.add(lintRateEnd);
		ReviewResultVb lavgStart = new ReviewResultVb(rsb.getString("averageStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAvgStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAvgEnd());
		lResult.add(lavgStart);
		ReviewResultVb lavgEnd = new ReviewResultVb(rsb.getString("averageEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAvgEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAvgEnd());
		lResult.add(lavgEnd);
		ReviewResultVb lPoolCode = new ReviewResultVb(rsb.getString("poolCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPoolCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPoolCode());
		lResult.add(lPoolCode);
		ReviewResultVb lDebitPoolRate = new ReviewResultVb(rsb.getString("debitPoolRate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDebitPoolRate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDebitPoolRate());
		lResult.add(lDebitPoolRate);
		ReviewResultVb lCreditPoolRate = new ReviewResultVb(rsb.getString("creditPoolRate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCreditPoolRate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCreditPoolRate());
		lResult.add(lCreditPoolRate);
		ReviewResultVb lPoolRateStatus = new ReviewResultVb(rsb.getString("poolRateStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getPoolRateStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getPoolRateStatus()));
		lResult.add(lPoolRateStatus);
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
	protected AbstractDao<PoolRatesVb> getScreenDao() {
		return poolRatesSbuDao;
	}
	@Override
	protected void setAtNtValues(PoolRatesVb vObject) {
		vObject.setDataSourceAt(10);
		vObject.setPoolRateStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setVisionSbuAt(3);
		
	}
	@Override
	protected void setVerifReqDeleteType(PoolRatesVb object) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("POOL_RATES");
		object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		object.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void doSetDesctiptionsAfterQuery(PoolRatesVb vObject){
		List<PoolRatesVb> lResult = getPoolRatesSbuDao().getPoolCodeDescription(vObject);
		if(lResult != null && !lResult.isEmpty()){
			vObject.setPoolCodeDesc(lResult.get(0).getPoolCodeDesc());
		}
	}
	@Override
	protected void doFormateData(PoolRatesVb vObject){
		if(ValidationUtil.isValid(vObject.getAvgStart())){
			vObject.setAvgStart(vObject.getAvgStart().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getAvgEnd())){
			vObject.setAvgEnd(vObject.getAvgEnd().replaceAll(",", ""));
		}
	}
	public PoolRatesSbuDao getPoolRatesSbuDao() {
		return poolRatesSbuDao;
	}
	public void setPoolRatesSbuDao(PoolRatesSbuDao poolRatesSbuDao) {
		this.poolRatesSbuDao = poolRatesSbuDao;
	}	
}
