/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.KpiDefinitionsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.KpiDefinitionsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class KpiDefinitionsWb extends AbstractWorkerBean<KpiDefinitionsVb>{
	
	private KpiDefinitionsDao kpiDefinitionsDao;
	public static Logger logger = Logger.getLogger(KpiDefinitionsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(603);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(209);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(210);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("KPI_DEFINITIONS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<KpiDefinitionsVb> approvedCollection, List<KpiDefinitionsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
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
		ReviewResultVb lKpiId = new ReviewResultVb(rsb.getString("kpiId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getKPIId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getKPIId());
		lResult.add(lKpiId);
		ReviewResultVb lDesc = new ReviewResultVb(rsb.getString("description"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getKPIIdDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getKPIIdDesc());
		lResult.add(lDesc);
		ReviewResultVb lType = new ReviewResultVb(rsb.getString("type"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getType()));
		lResult.add(lType);
		ReviewResultVb lTemplateId = new ReviewResultVb(rsb.getString("ratingTemplateId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTemplateId(),
						(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTemplateId());
		lResult.add(lTemplateId);
		ReviewResultVb lQuery1= new ReviewResultVb(rsb.getString("query"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getQuery1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getQuery1());
		lResult.add(lQuery1);
		ReviewResultVb lWeighatge= new ReviewResultVb(rsb.getString("defaultWeightage"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDefaultWeightage(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDefaultWeightage());
		lResult.add(lWeighatge);
		ReviewResultVb lCategory = new ReviewResultVb(rsb.getString("category"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3), pendingCollection.get(0).getCategory()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3), approvedCollection.get(0).getCategory()));
		lResult.add(lCategory);
		ReviewResultVb lSubCategory = new ReviewResultVb(rsb.getString("subCategory"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4), pendingCollection.get(0).getSubCategory()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4), approvedCollection.get(0).getSubCategory()));
		lResult.add(lSubCategory);
		ReviewResultVb lBudgetQuery= new ReviewResultVb(rsb.getString("budgetQuery"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBudgetQuery(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBudgetQuery());
		lResult.add(lBudgetQuery);
		ReviewResultVb lErrorCodeStatus = new ReviewResultVb(rsb.getString("kpiStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getKPIStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getKPIStatus()));
		lResult.add(lErrorCodeStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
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
	protected void setVerifReqDeleteType(KpiDefinitionsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("KPI_DEFINITIONS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public KpiDefinitionsDao getKpiDefinitionsDao() {
		return kpiDefinitionsDao;
	}
	public void setKpiDefinitionsDao(KpiDefinitionsDao kpiDefinitionsDao) {
		this.kpiDefinitionsDao = kpiDefinitionsDao;
	}
	@Override
	protected void setAtNtValues(KpiDefinitionsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setKPIStatusNt(1);
		vObject.setTypeAt(603);
	}
	@Override
	protected AbstractDao<KpiDefinitionsVb> getScreenDao() {
		return kpiDefinitionsDao;
	}
}