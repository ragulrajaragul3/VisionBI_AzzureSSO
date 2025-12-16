package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.BuildControlsStatsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.BuildControlsStatsVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ReviewResultVb;
public class BuildControlsStatsWb extends AbstractDynaWorkerBean<BuildControlsStatsVb>    {
	private BuildControlsStatsDao buildControlsStatsDao; 
	public static Logger logger = Logger.getLogger(BuildControlsStatsWb.class);
	
	 public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("BUILD_CONTROLS_STATS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	} 
	public List<ReviewResultVb> transformToReviewResults(List<BuildControlsStatsVb> approvedCollection, List<BuildControlsStatsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lBuildmodule = new ReviewResultVb(rsb.getString("year"),
		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
		(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());
		lResult.add(lBuildmodule);
		ReviewResultVb lDataSource = new ReviewResultVb(rsb.getString("dataSource"),
		(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(1),pendingCollection.get(0).getDataSource()),
		(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(1),approvedCollection.get(0).getDataSource()));
		lResult.add(lDataSource);
		ReviewResultVb lBuildModule = new ReviewResultVb(rsb.getString("buildModule"),
		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBuildModule(),
		(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBuildModule());
		lResult.add(lBuildModule);
		ReviewResultVb lLastBuildDate = new ReviewResultVb(rsb.getString("lastBuildDate"),
		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLastBuildDate(),
		(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLastBuildDate());
		lResult.add(lLastBuildDate);
		ReviewResultVb lBcStatsStatus = new ReviewResultVb(rsb.getString("status"),
		(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getBcStatsStatus()),
		(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getBcStatsStatus()));
		lResult.add(lBcStatsStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getRecordIndicator()),
		(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getRecordIndicator()));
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
	protected AbstractDao<BuildControlsStatsVb> getScreenDao() {
		return buildControlsStatsDao;
	}
	@Override
	protected void setAtNtValues(BuildControlsStatsVb vObject) {
		vObject.setDataSourceAt(10);
		vObject.setRecordIndicatorNt(7);			
	}
	@Override
	protected void setVerifReqDeleteType(BuildControlsStatsVb object) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("BUILD_CONTROLS_STATS");
		object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		object.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public BuildControlsStatsDao getBuildControlsStatsDao() {
		return buildControlsStatsDao;
	}
	public void setBuildControlsStatsDao(BuildControlsStatsDao buildControlsStatsDao) {
		this.buildControlsStatsDao = buildControlsStatsDao;
	}
}
