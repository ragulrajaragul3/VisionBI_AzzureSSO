package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.BuildDependenciesDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.BuildDependenciesVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
public class BuildDependenciesWb extends AbstractDynaWorkerBean<BuildDependenciesVb>{
	private BuildDependenciesDao buildDependenciesDao; 
	public static Logger logger = Logger.getLogger(BuildDependenciesWb.class);
	
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(208);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(209);
			arrListLocal.add(collTemp);			
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("BUILD_DEPENDENCIES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<BuildDependenciesVb> approvedCollection, List<BuildDependenciesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
        ArrayList collTemp = getPageLoadValues();
        ReviewResultVb lBuildmodule = new ReviewResultVb(rsb.getString("buildModule"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBuildModule(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBuildModule());
        lResult.add(lBuildmodule);
        ReviewResultVb lDependentbuild = new ReviewResultVb(rsb.getString("dependentBuild"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDependentBuild(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDependentBuild());
        lResult.add(lDependentbuild);
        ReviewResultVb lDependencytype = new ReviewResultVb(rsb.getString("dependencyType"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDependencyType() == ""?"":String.valueOf(pendingCollection.get(0).getDependencyType()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDependencyType() == ""?"":String.valueOf(approvedCollection.get(0).getDependencyType()));
        lResult.add(lDependencytype);
        ReviewResultVb lErrortype = new ReviewResultVb(rsb.getString("errorType"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getErrorType() == ""?"":String.valueOf(pendingCollection.get(0).getErrorType()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getErrorType() == ""?"":String.valueOf(approvedCollection.get(0).getErrorType()));
        lResult.add(lErrortype);
        ReviewResultVb lWaittime = new ReviewResultVb(rsb.getString("waitTime"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getWaitTime(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getWaitTime());
        lResult.add(lWaittime);	        
        ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getRecordIndicator()),
                    (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getRecordIndicator()));
        lResult.add(lRecordIndicator);
        ReviewResultVb lMaker = new ReviewResultVb(rsb.getString("maker"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":String.valueOf(pendingCollection.get(0).getMaker()),
                    (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":String.valueOf(approvedCollection.get(0).getMaker()));
        lResult.add(lMaker);
        ReviewResultVb lVerifier = new ReviewResultVb(rsb.getString("verifier"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":String.valueOf(pendingCollection.get(0).getVerifier()),
                    (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":String.valueOf(approvedCollection.get(0).getVerifier()));
        lResult.add(lVerifier);
        ReviewResultVb lDateLastModified = new ReviewResultVb(rsb.getString("dateLastModified"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
                    (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
        lResult.add(lDateLastModified);
        ReviewResultVb lDateCreation = new ReviewResultVb(rsb.getString("dateCreation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
                    (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
        lResult.add(lDateCreation);
        return lResult;
	  }
	public BuildDependenciesDao getBuildDependenciesDao() {
		return buildDependenciesDao;
	}
	public void setBuildDependenciesDao(BuildDependenciesDao buildDependenciesDao) {
		this.buildDependenciesDao = buildDependenciesDao;
	}
	@Override
	protected AbstractDao<BuildDependenciesVb> getScreenDao() {
		return buildDependenciesDao;
	}
	@Override
	protected void setAtNtValues(BuildDependenciesVb vObject) {
		vObject.setErrorTypeAt(209);
		vObject.setDependencyTypeAt(208);
		vObject.setRecordIndicatorNt(7);			
	}
	@Override
	protected void setVerifReqDeleteType(BuildDependenciesVb object) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("BUILD_DEPENDENCIES");
		object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		object.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void doSetDesctiptionsAfterQuery(BuildDependenciesVb vObject){
		List<BuildDependenciesVb> lResult = getBuildDependenciesDao().getBuildModuleDesc(vObject);
		if(lResult != null && !lResult.isEmpty()){
			vObject.setBuildModuleDesc(lResult.get(0).getBuildModuleDesc());
		}
	}
}
