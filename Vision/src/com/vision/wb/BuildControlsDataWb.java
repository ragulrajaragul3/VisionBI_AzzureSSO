package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.BuildControlsDataDao;
import com.vision.util.CommonUtils;
import com.vision.vb.BuildControlsDataVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ReviewResultVb;
public class BuildControlsDataWb extends AbstractDynaWorkerBean<BuildControlsDataVb>{
	private BuildControlsDataDao buildControlsDataDao; 
	public static Logger logger = Logger.getLogger(BuildControlsDataWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("BUILD_CONTROLS_DATA");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<BuildControlsDataVb> approvedCollection, List<BuildControlsDataVb> pendingCollection) {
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
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(1),pendingCollection.get(0).getDataSource()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(1),approvedCollection.get(0).getDataSource()));
        lResult.add(lDataSource);
        ReviewResultVb lBuild = new ReviewResultVb(rsb.getString("build"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBuild(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBuild());
        lResult.add(lBuild);
        ReviewResultVb lBuildNumber = new ReviewResultVb(rsb.getString("buildNumber"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBuildNumber(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBuildNumber());
        lResult.add(lBuildNumber);
        ReviewResultVb lRunIt = new ReviewResultVb(rsb.getString("runIt"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRunIt() == ""?"":String.valueOf(pendingCollection.get(0).getRunIt()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRunIt() == ""?"":String.valueOf(approvedCollection.get(0).getRunIt()));
        lResult.add(lRunIt);
        ReviewResultVb lLastBuildDate = new ReviewResultVb(rsb.getString("lastBuildDate"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLastBuildDate(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLastBuildDate());
        lResult.add(lLastBuildDate);
        ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>)collTemp.get(0),pendingCollection.get(0).getRecordIndicator()),
                    (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>)collTemp.get(0),approvedCollection.get(0).getRecordIndicator()));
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
	public BuildControlsDataDao getBuildControlsDataDao() {
		return buildControlsDataDao;
	}
	public void setBuildControlsDataDao(BuildControlsDataDao buildControlsDataDao) {
		this.buildControlsDataDao = buildControlsDataDao;
	}
	@Override
	protected AbstractDao<BuildControlsDataVb> getScreenDao() {
		return buildControlsDataDao;
	}
	@Override
	protected void setAtNtValues(BuildControlsDataVb vObject) {
		vObject.setDataSourceAt(10);
		vObject.setRecordIndicatorNt(7);			
	}
	@Override
	protected void setVerifReqDeleteType(BuildControlsDataVb object) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("BUILD_CONTROLS_DATA");
		object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		object.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
}
