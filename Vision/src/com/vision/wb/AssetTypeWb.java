/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.AssetTypeDao;
import com.vision.dao.KpiDefinitionsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.AssetTypeVb;
import com.vision.vb.KpiDefinitionsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class AssetTypeWb extends AbstractWorkerBean<AssetTypeVb>{
	
	private AssetTypeDao assetTypeDao;
	
	public AssetTypeDao getAssetTypeDao() {
		return assetTypeDao;
	}
	public void setAssetTypeDao(AssetTypeDao assetTypeDao) {
		this.assetTypeDao = assetTypeDao;
	}
	public static Logger logger = Logger.getLogger(KpiDefinitionsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(503);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ASSET_TYPES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<AssetTypeVb> approvedCollection, List<AssetTypeVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lAssetType = new ReviewResultVb(rsb.getString("assetType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAssettype(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAssettype());
		lResult.add(lAssetType);
		ReviewResultVb lDesc = new ReviewResultVb(rsb.getString("description"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDescription());
		lResult.add(lDesc);
		ReviewResultVb lType = new ReviewResultVb("Asset Category LCY",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getAssetCategory()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getAssetCategory()));
		lResult.add(lType);
		ReviewResultVb lTypeFcy = new ReviewResultVb("Asset Category FCY",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getAssetCategoryFcy()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getAssetCategoryFcy()));
		lResult.add(lTypeFcy);
		ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("glEnrichId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichId(),
						(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichId());
		lResult.add(lGlEnrichId);
		ReviewResultVb lglDesc= new ReviewResultVb(rsb.getString("description"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichIdDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichIdDescription());
		lResult.add(lglDesc);
		ReviewResultVb lErrorCodeStatus = new ReviewResultVb(rsb.getString("status"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getAssetStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getAssetStatus()));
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
	protected void setVerifReqDeleteType(AssetTypeVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ASSET_TYPES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(AssetTypeVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setAssetStatusNt(1);
		vObject.setAssetCategoryAt(503);
	}
	@Override
	protected AbstractDao<AssetTypeVb> getScreenDao() {
		return assetTypeDao;
	}
	
}