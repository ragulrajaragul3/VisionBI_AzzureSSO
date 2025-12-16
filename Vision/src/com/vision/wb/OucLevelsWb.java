package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;



import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.OucLevel01Dao;
import com.vision.dao.OucLevel02Dao;
import com.vision.dao.OucLevel03Dao;
import com.vision.dao.OucLevel04Dao;
import com.vision.dao.OucLevelsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.OucLevelVb;
import com.vision.vb.OucLevelsVb;
import com.vision.vb.ReviewResultVb;

public class OucLevelsWb extends AbstractWorkerBean<OucLevelsVb>{
	private OucLevelsDao oucLevelsDao;
	private OucLevel01Dao oucLevel01Dao;
	private OucLevel02Dao oucLevel02Dao;
	private OucLevel03Dao oucLevel03Dao;
	private OucLevel04Dao oucLevel04Dao;
	public static Logger logger = Logger.getLogger(OucLevelsWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("OUC_CODES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected AbstractDao<OucLevelsVb> getScreenDao() {
		return oucLevelsDao;
	}

	@Override
	protected void setAtNtValues(OucLevelsVb object) {
		OucLevelVb level01Vb = object.getOucLevel01Vb();
		OucLevelVb level02Vb = object.getOucLevel02Vb();
		OucLevelVb level03Vb = object.getOucLevel03Vb();
		OucLevelVb level04Vb = object.getOucLevel04Vb();
		
		level01Vb.setRecordIndicatorNt(7);
		level01Vb.setOucLevelStatusNt(1);
		
		level02Vb.setRecordIndicatorNt(7);
		level02Vb.setOucLevelStatusNt(1);
		
		level03Vb.setRecordIndicatorNt(7);
		level03Vb.setOucLevelStatusNt(1);
		
		level04Vb.setRecordIndicatorNt(7);
		level04Vb.setOucLevelStatusNt(1);
	}
	public List<ReviewResultVb> reviewRecord(OucLevelVb vObject,int level){
		try{
			List<OucLevelVb> approvedCollection = null;
			List<OucLevelVb> pendingCollection = null;
			if(level==1){
				approvedCollection = getOucLevel01Dao().getQueryResults(vObject,1);
				pendingCollection = getOucLevel01Dao().getQueryResults(vObject,0);
				return transformToReviewResults12(approvedCollection,pendingCollection);
			}
			if(level==2){
				approvedCollection = getOucLevel02Dao().getQueryResults(vObject,1);
				pendingCollection = getOucLevel02Dao().getQueryResults(vObject,0);
				return transformToReviewResults23(approvedCollection,pendingCollection);
			}			
			if(level==3){
				approvedCollection = getOucLevel03Dao().getQueryResults(vObject,1);
				pendingCollection = getOucLevel03Dao().getQueryResults(vObject,0);
				return transformToReviewResults34(approvedCollection,pendingCollection);
			}			
			if(level==4){
				approvedCollection = getOucLevel04Dao().getQueryResults(vObject,1);
				pendingCollection = getOucLevel04Dao().getQueryResults(vObject,0);
				return transformToReviewResults45(approvedCollection,pendingCollection);
			}			
		}catch(Exception ex){
			return null;
		}
		return null;
	}
	public List<ReviewResultVb> transformToReviewResults12(List<OucLevelVb> approvedCollection, List<OucLevelVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getOucLevel01Dao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getOucLevel01Dao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lPLevel1 = new ReviewResultVb(rsb.getString("ouclevel01"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucCurrentLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucCurrentLevel());
		lResult.add(lPLevel1);
		ReviewResultVb lPLevel2 = new ReviewResultVb(rsb.getString("ouclevel02"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucNextLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucNextLevel());
		lResult.add(lPLevel2);
		ReviewResultVb lOucLevelStatus = new ReviewResultVb(rsb.getString("oucLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getOucLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getOucLevelStatus()));
		lResult.add(lOucLevelStatus);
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
	public List<ReviewResultVb> transformToReviewResults23(List<OucLevelVb> approvedCollection, List<OucLevelVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getOucLevel02Dao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getOucLevel02Dao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lPLevel2 = new ReviewResultVb(rsb.getString("ouclevel02"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucCurrentLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucCurrentLevel());
		lResult.add(lPLevel2);
		ReviewResultVb lPLevel3 = new ReviewResultVb(rsb.getString("ouclevel03"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucNextLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucNextLevel());
		lResult.add(lPLevel3);
		ReviewResultVb lOucLevelStatus = new ReviewResultVb(rsb.getString("oucLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getOucLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getOucLevelStatus()));
		lResult.add(lOucLevelStatus);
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
	public List<ReviewResultVb> transformToReviewResults34(List<OucLevelVb> approvedCollection, List<OucLevelVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getOucLevel03Dao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getOucLevel03Dao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lPLevel3 = new ReviewResultVb(rsb.getString("ouclevel03"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucCurrentLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucCurrentLevel());
		lResult.add(lPLevel3);
		ReviewResultVb lPLevel4 = new ReviewResultVb(rsb.getString("ouclevel04"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucNextLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucNextLevel());
		lResult.add(lPLevel4);
		ReviewResultVb lOucLevelStatus = new ReviewResultVb(rsb.getString("oucLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getOucLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getOucLevelStatus()));
		lResult.add(lOucLevelStatus);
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
	public List<ReviewResultVb> transformToReviewResults45(List<OucLevelVb> approvedCollection, List<OucLevelVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getOucLevel04Dao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getOucLevel04Dao().fetchMakerVerifierNames(approvedCollection.get(0));
		if(pendingCollection != null)
			getOucLevel02Dao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getOucLevel02Dao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lPLevel4 = new ReviewResultVb(rsb.getString("ouclevel04"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucCurrentLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucCurrentLevel());
		lResult.add(lPLevel4);
		ReviewResultVb lPLevel5 = new ReviewResultVb(rsb.getString("ouclevel05"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucNextLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucNextLevel());
		lResult.add(lPLevel5);
		ReviewResultVb lOucLevelStatus = new ReviewResultVb(rsb.getString("oucLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getOucLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getOucLevelStatus()));
		lResult.add(lOucLevelStatus);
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
	protected void setVerifReqDeleteType(OucLevelsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("OUC_CODES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	
	@Override
	public ExceptionCode getQueryResults(OucLevelsVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		OucLevelVb level01Vb = new OucLevelVb();
		OucLevelVb level02Vb = new OucLevelVb();
		OucLevelVb level03Vb = new OucLevelVb();
		OucLevelVb level04Vb = new OucLevelVb();
		List<OucLevelVb> collTempLevel3 = null;
		List<OucLevelVb> collTempLevel4 = null;
		List<OucLevelVb> collTempLevel2 = null;
		level01Vb.setVerificationRequired(vObject.isVerificationRequired());
		level01Vb.setOucCurrentLevel(vObject.getOucLevel01Vb().getOucCurrentLevel());
		List<OucLevelVb> collTemp = getOucLevel01Dao().getQueryResults(level01Vb,intStatus);
		if (collTemp == null || collTemp.size() == 0){
			intStatus = 0;
			collTemp = getOucLevel01Dao().getQueryResults(level01Vb,intStatus);
		}
		if(collTemp == null || collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getOucLevel01Dao().getServiceName(), 1, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else if(collTemp != null && collTemp.size() != 0){
			vObject.setOucLevel01Vb(collTemp.get(0));
			level02Vb.setOucCurrentLevel(vObject.getOucLevel01Vb().getOucNextLevel());
			level02Vb.setVerificationRequired(vObject.isVerificationRequired());
			intStatus = 1;
			collTempLevel2 = getOucLevel02Dao().getQueryResults(level02Vb,intStatus);
			if (collTempLevel2 == null || collTempLevel2.size() == 0){
				intStatus = 0;
				collTempLevel2 = getOucLevel02Dao().getQueryResults(level02Vb,intStatus);
			}
			if(collTempLevel2 == null || collTempLevel2.size() == 0){
				ExceptionCode exceptionCode = CommonUtils.getResultObject(getOucLevel01Dao().getServiceName(), 1, "Query", "");
				getOucLevel01Dao().fetchMakerVerifierNames(collTemp.get(0));
				collTemp.get(0).setVerificationRequired(vObject.isVerificationRequired());
				collTemp.get(0).setStaticDelete(vObject.isStaticDelete());
				OucLevelVb oucLevel2Vb = new OucLevelVb();
				oucLevel2Vb.setOucCurrentLevel(vObject.getOucLevel01Vb().getOucNextLevel());
				oucLevel2Vb.setOucCurrentLevelDesc(vObject.getOucLevel01Vb().getOucNextLevelDesc());
				vObject.setOucLevel02Vb(oucLevel2Vb);
				vObject.setOucLevel03Vb(new OucLevelVb());
				vObject.setOucLevel04Vb(new OucLevelVb());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			if(collTempLevel2 != null && collTempLevel2.size() != 0){
				vObject.setOucLevel02Vb(collTempLevel2.get(0));
				level03Vb.setOucCurrentLevel(vObject.getOucLevel02Vb().getOucNextLevel());
				level03Vb.setVerificationRequired(vObject.isVerificationRequired());
				intStatus = 1;
				collTempLevel3 = getOucLevel03Dao().getQueryResults(level03Vb,intStatus);
			}
			if(collTempLevel3 == null || collTempLevel3.size() == 0){
				intStatus = 0;
				collTempLevel3 = getOucLevel03Dao().getQueryResults(level03Vb,intStatus);
			}
			if(collTempLevel3 == null || collTempLevel3.size() == 0){
				ExceptionCode exceptionCode = CommonUtils.getResultObject(getOucLevel01Dao().getServiceName(), 1, "Query", "");
				getOucLevel01Dao().fetchMakerVerifierNames(collTemp.get(0));
				collTemp.get(0).setVerificationRequired(vObject.isVerificationRequired());
				collTemp.get(0).setStaticDelete(vObject.isStaticDelete());
				OucLevelVb oucLevel3Vb = new OucLevelVb();
				oucLevel3Vb.setOucCurrentLevel(vObject.getOucLevel02Vb().getOucNextLevel());
				oucLevel3Vb.setOucCurrentLevelDesc(vObject.getOucLevel02Vb().getOucNextLevelDesc());
				vObject.setOucLevel03Vb(oucLevel3Vb);
				vObject.setOucLevel04Vb(new OucLevelVb());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			if(collTempLevel3 != null && collTempLevel3.size() != 0){
				vObject.setOucLevel03Vb(collTempLevel3.get(0));
				level04Vb.setOucCurrentLevel(vObject.getOucLevel03Vb().getOucNextLevel());
				level04Vb.setVerificationRequired(vObject.isVerificationRequired());
				intStatus = 1;
				collTempLevel4 = getOucLevel04Dao().getQueryResults(level04Vb,intStatus);
			}
			if(collTempLevel4 == null || collTempLevel4.size() == 0){
				intStatus = 0;
				collTempLevel4 = getOucLevel04Dao().getQueryResults(level04Vb,intStatus);
			}
			if(collTempLevel4 == null || collTempLevel4.size() == 0){
				ExceptionCode exceptionCode = CommonUtils.getResultObject(getOucLevel01Dao().getServiceName(), 1, "Query", "");
				getOucLevel01Dao().fetchMakerVerifierNames(collTemp.get(0));
				collTemp.get(0).setVerificationRequired(vObject.isVerificationRequired());
				collTemp.get(0).setStaticDelete(vObject.isStaticDelete());
				OucLevelVb oucLevel4Vb = new OucLevelVb();
				oucLevel4Vb.setOucCurrentLevel(vObject.getOucLevel03Vb().getOucNextLevel());
				oucLevel4Vb.setOucCurrentLevelDesc(vObject.getOucLevel03Vb().getOucNextLevelDesc());
				vObject.setOucLevel04Vb(oucLevel4Vb);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			if(collTempLevel3 != null && collTempLevel3.size() != 0){
				vObject.setOucLevel04Vb(collTempLevel4.get(0));
			}
		}
		ExceptionCode exceptionCode = CommonUtils.getResultObject(getOucLevel01Dao().getServiceName(), 1, "Query", "");
		getOucLevel01Dao().fetchMakerVerifierNames(collTemp.get(0));
		collTemp.get(0).setVerificationRequired(vObject.isVerificationRequired());
		collTemp.get(0).setStaticDelete(vObject.isStaticDelete());
		exceptionCode.setOtherInfo(vObject);
		return exceptionCode;
	}
	public OucLevelsDao getOucLevelsDao() {
		return oucLevelsDao;
	}
	public void setOucLevelsDao(OucLevelsDao oucLevelsDao) {
		this.oucLevelsDao = oucLevelsDao;
	}
	public OucLevel01Dao getOucLevel01Dao() {
		return oucLevel01Dao;
	}
	public void setOucLevel01Dao(OucLevel01Dao oucLevel01Dao) {
		this.oucLevel01Dao = oucLevel01Dao;
	}
	public OucLevel02Dao getOucLevel02Dao() {
		return oucLevel02Dao;
	}
	public void setOucLevel02Dao(OucLevel02Dao oucLevel02Dao) {
		this.oucLevel02Dao = oucLevel02Dao;
	}
	public OucLevel03Dao getOucLevel03Dao() {
		return oucLevel03Dao;
	}
	public void setOucLevel03Dao(OucLevel03Dao oucLevel03Dao) {
		this.oucLevel03Dao = oucLevel03Dao;
	}
	public OucLevel04Dao getOucLevel04Dao() {
		return oucLevel04Dao;
	}
	public void setOucLevel04Dao(OucLevel04Dao oucLevel04Dao) {
		this.oucLevel04Dao = oucLevel04Dao;
	}
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode insertRecord(OucLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<OucLevelsVb> deepCopy = new DeepCopy<OucLevelsVb>();
		OucLevelsVb clonedObject = null;
		try
		{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if(!vObject.isVerificationRequired()){
		        if(vObject.getOucLevel04Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getOucLevel04Dao().doInsertApprRecord(vObject.getOucLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
		        if(vObject.getOucLevel03Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getOucLevel03Dao().doInsertApprRecord(vObject.getOucLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
		        if(vObject.getOucLevel02Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getOucLevel02Dao().doInsertApprRecord(vObject.getOucLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
		        if(vObject.getOucLevel01Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getOucLevel01Dao().doInsertApprRecord(vObject.getOucLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
			}else{
		        if(vObject.getOucLevel04Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getOucLevel04Dao().doInsertRecord(vObject.getOucLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }				
		        if(vObject.getOucLevel03Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getOucLevel03Dao().doInsertRecord(vObject.getOucLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
		        if(vObject.getOucLevel02Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getOucLevel02Dao().doInsertRecord(vObject.getOucLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
		        if(vObject.getOucLevel01Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getOucLevel01Dao().doInsertRecord(vObject.getOucLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			vObject.getOucLevel01Vb().setMakerName(vObject.getMakerName());
			vObject.getOucLevel01Vb().setVerifierName(vObject.getVerifierName());
			vObject.getOucLevel01Vb().setDateCreation(vObject.getDateCreation());
			vObject.getOucLevel01Vb().setDateLastModified(vObject.getDateLastModified());
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(OucLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<OucLevelsVb> deepCopy = new DeepCopy<OucLevelsVb>();
		OucLevelsVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if(!vObject.isVerificationRequired()){
		        if(vObject.getOucLevel04Vb().isChecked() && vObject.getOucLevel04Vb().isNewRecord()) {
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getOucLevel04Dao().doInsertApprRecord(vObject.getOucLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getOucLevel04Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getOucLevel04Dao().doUpdateApprRecord(vObject.getOucLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}		        	
		        }
		        if(vObject.getOucLevel03Vb().isChecked() && vObject.getOucLevel03Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getOucLevel03Dao().doInsertApprRecord(vObject.getOucLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getOucLevel03Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getOucLevel03Dao().doUpdateApprRecord(vObject.getOucLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}		        	
		        }
		        if(vObject.getOucLevel02Vb().isChecked() && vObject.getOucLevel02Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getOucLevel02Dao().doInsertApprRecord(vObject.getOucLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getOucLevel02Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getOucLevel02Dao().doUpdateApprRecord(vObject.getOucLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}		        	
		        }
		        if(vObject.getOucLevel01Vb().isChecked() && vObject.getOucLevel01Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getOucLevel01Dao().doInsertApprRecord(vObject.getOucLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getOucLevel01Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getOucLevel01Dao().doUpdateApprRecord(vObject.getOucLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}		        	
		        }
			}else{
		        if(vObject.getOucLevel04Vb().isChecked() && vObject.getOucLevel04Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getOucLevel04Dao().doInsertRecord(vObject.getOucLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}		        	
		        }else if(vObject.getOucLevel04Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getOucLevel04Dao().doUpdateRecord(vObject.getOucLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getOucLevel03Vb().isChecked() && vObject.getOucLevel03Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getOucLevel03Dao().doInsertRecord(vObject.getOucLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getOucLevel03Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getOucLevel03Dao().doUpdateRecord(vObject.getOucLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}		        	
		        }
		        if(vObject.getOucLevel02Vb().isChecked() && vObject.getOucLevel02Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getOucLevel02Dao().doInsertRecord(vObject.getOucLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getOucLevel02Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getOucLevel02Dao().doUpdateRecord(vObject.getOucLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}		        	
		        }
		        if(vObject.getOucLevel01Vb().isChecked() && vObject.getOucLevel01Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getOucLevel01Dao().doInsertRecord(vObject.getOucLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getOucLevel01Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getOucLevel01Dao().doUpdateRecord(vObject.getOucLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}		        	
		        }
			}
			if(vObject.getOucLevel01Vb().isChecked()){
				vObject.setMaker(vObject.getOucLevel01Vb().getMaker());
				vObject.setVerifier(vObject.getOucLevel01Vb().getVerifier());
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			vObject.getOucLevel01Vb().setMakerName(vObject.getMakerName());
			vObject.getOucLevel01Vb().setVerifierName(vObject.getVerifierName());
			vObject.getOucLevel01Vb().setDateCreation(vObject.getDateCreation());
			vObject.getOucLevel01Vb().setDateLastModified(vObject.getDateLastModified());
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(OucLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<OucLevelsVb> deepCopy = new DeepCopy<OucLevelsVb>();
		OucLevelsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
	        if(vObject.getOucLevel04Vb().isChecked()){
	        	exceptionCode = getOucLevel04Dao().doRejectForTransaction(vObject.getOucLevel04Vb());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getOucLevel03Vb().isChecked()){
	        	exceptionCode = getOucLevel03Dao().doRejectForTransaction(vObject.getOucLevel03Vb());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getOucLevel02Vb().isChecked()){
	        	exceptionCode = getOucLevel02Dao().doRejectForTransaction(vObject.getOucLevel02Vb());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getOucLevel01Vb().isChecked()){
	        	exceptionCode = getOucLevel01Dao().doRejectForTransaction(vObject.getOucLevel01Vb());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getOucLevel01Vb().isChecked()){
				vObject.setMaker(vObject.getOucLevel01Vb().getMaker());
				vObject.setVerifier(vObject.getOucLevel01Vb().getVerifier());
			}
	        getScreenDao().fetchMakerVerifierNames(vObject);
			vObject.getOucLevel01Vb().setMakerName(vObject.getMakerName());
			vObject.getOucLevel01Vb().setVerifierName(vObject.getVerifierName());
			vObject.getOucLevel01Vb().setDateCreation(vObject.getDateCreation());
			vObject.getOucLevel01Vb().setDateLastModified(vObject.getDateLastModified());
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	/**
	 * Delete the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode deleteRecord(OucLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<OucLevelsVb> deepCopy = new DeepCopy<OucLevelsVb>();
		OucLevelsVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if(!vObject.isVerificationRequired()){
		        if(vObject.getOucLevel04Vb().isChecked()){
		        	if(!vObject.isStaticDelete()){
		        		vObject.getOucLevel04Vb().setStaticDelete(false);
		        	}
		        	exceptionCode = getOucLevel04Dao().doDeleteApprRecord(vObject.getOucLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }			
		        if(vObject.getOucLevel03Vb().isChecked()){
		        	if(!vObject.isStaticDelete()){
		        		vObject.getOucLevel03Vb().setStaticDelete(false);
		        	}
		        	exceptionCode = getOucLevel03Dao().doDeleteApprRecord(vObject.getOucLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }			
		        if(vObject.getOucLevel02Vb().isChecked()){
		        	if(!vObject.isStaticDelete()){
		        		vObject.getOucLevel02Vb().setStaticDelete(false);
		        	}
		        	exceptionCode = getOucLevel02Dao().doDeleteApprRecord(vObject.getOucLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getOucLevel01Vb().isChecked()){
		        	if(!vObject.isStaticDelete()){
		        		vObject.getOucLevel01Vb().setStaticDelete(false);
		        	}
		        	exceptionCode = getOucLevel01Dao().doDeleteApprRecord(vObject.getOucLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }				
			}else{
		        if(vObject.getOucLevel04Vb().isChecked()){
		        	exceptionCode = getOucLevel04Dao().doDeleteRecord(vObject.getOucLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }		
		        if(vObject.getOucLevel03Vb().isChecked()){
		        	exceptionCode = getOucLevel03Dao().doDeleteRecord(vObject.getOucLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getOucLevel02Vb().isChecked()){
		        	exceptionCode = getOucLevel02Dao().doDeleteRecord(vObject.getOucLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getOucLevel01Vb().isChecked()){
		        	exceptionCode = getOucLevel01Dao().doDeleteRecord(vObject.getOucLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
			}
			if(vObject.getOucLevel01Vb().isChecked()){
				vObject.setMaker(vObject.getOucLevel01Vb().getMaker());
				vObject.setVerifier(vObject.getOucLevel01Vb().getVerifier());
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			vObject.getOucLevel01Vb().setMakerName(vObject.getMakerName());
			vObject.getOucLevel01Vb().setVerifierName(vObject.getVerifierName());
			vObject.getOucLevel01Vb().setDateCreation(vObject.getDateCreation());
			vObject.getOucLevel01Vb().setDateLastModified(vObject.getDateLastModified());
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(OucLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<OucLevelsVb> deepCopy = new DeepCopy<OucLevelsVb>();
		OucLevelsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
	        if(vObject.getOucLevel01Vb().isChecked()){
	        	exceptionCode = insertUPLData(vObject,1);
	        	exceptionCode = getOucLevel01Dao().doApproveForTransaction(vObject.getOucLevel01Vb(),vObject.isStaticDelete());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }			
	        if(vObject.getOucLevel02Vb().isChecked()){
	        	exceptionCode = insertUPLData(vObject,2);
	        	exceptionCode = getOucLevel02Dao().doApproveForTransaction(vObject.getOucLevel02Vb(),vObject.isStaticDelete());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getOucLevel03Vb().isChecked()){
	        	exceptionCode = insertUPLData(vObject,3);
	        	exceptionCode = getOucLevel03Dao().doApproveForTransaction(vObject.getOucLevel03Vb(),vObject.isStaticDelete());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getOucLevel04Vb().isChecked()){
	        	exceptionCode = insertUPLData(vObject,4);
	        	exceptionCode = getOucLevel04Dao().doApproveForTransaction(vObject.getOucLevel04Vb(),vObject.isStaticDelete());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getOucLevel01Vb().isChecked()){
				vObject.setMaker(vObject.getOucLevel01Vb().getMaker());
				vObject.setVerifier(vObject.getOucLevel01Vb().getVerifier());
			}
	        getScreenDao().fetchMakerVerifierNames(vObject);
			vObject.getOucLevel01Vb().setMakerName(vObject.getMakerName());
			vObject.getOucLevel01Vb().setVerifierName(vObject.getVerifierName());
			vObject.getOucLevel01Vb().setDateCreation(vObject.getDateCreation());
			vObject.getOucLevel01Vb().setDateLastModified(vObject.getDateLastModified());
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	
	private ExceptionCode insertUPLData(OucLevelsVb vObject, int level){
		ExceptionCode exceptionCode = null;
	
		try{
			getOucLevelsDao().doDeleteUplRecords(vObject, level);
			exceptionCode=getOucLevelsDao().doInsertRecordUpl(vObject, level);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getOucLevelsDao().doDeleteUplRecords(vObject, level);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getOucLevelsDao().doDeleteUplRecords(vObject, level);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return null;
	}
	public ExceptionCode  getQueryResults(OucLevelsVb vObject,int level){
		try{
			ExceptionCode exceptionCode = null;
			List<OucLevelVb> collTempLevel1 = null;
			List<OucLevelVb> collTempLevel2 = null;
			List<OucLevelVb> collTempLevel3 = null;
			List<OucLevelVb> collTempLevel4 = null;	
			if(level==1){
				collTempLevel1 = getOucLevel01Dao().getQueryResults(vObject.getOucLevel01Vb(),1);
				if (collTempLevel1 == null || collTempLevel1.size() == 0)
					collTempLevel1 = getOucLevel01Dao().getQueryResults(vObject.getOucLevel01Vb(),0);
				if(collTempLevel1 != null && collTempLevel1.size() != 0)
					vObject.setOucLevel01Vb(collTempLevel1.get(0));
				if(collTempLevel1 == null || collTempLevel1.size() == 0){
					exceptionCode = CommonUtils.getResultObject("OUC Level 01", 16, "Query", "");
					exceptionCode.setOtherInfo(vObject);
					return exceptionCode;
				}
			}
			if(level==2){
				collTempLevel2 = getOucLevel02Dao().getQueryResults(vObject.getOucLevel02Vb(),1);
				if (collTempLevel2 == null || collTempLevel2.size() == 0)
					collTempLevel2 = getOucLevel02Dao().getQueryResults(vObject.getOucLevel02Vb(),0);
				if(collTempLevel2 != null && collTempLevel2.size() != 0)
					vObject.setOucLevel02Vb(collTempLevel2.get(0));
				if(collTempLevel2 == null || collTempLevel2.size() == 0){
					exceptionCode = CommonUtils.getResultObject("OUC Level 02", 16, "Query", "");
					exceptionCode.setOtherInfo(vObject);
					return exceptionCode;
				}
			}
			if(level==3){
				collTempLevel3 = getOucLevel03Dao().getQueryResults(vObject.getOucLevel03Vb(),1);
				if (collTempLevel3 == null || collTempLevel3.size() == 0)
					collTempLevel3 = getOucLevel03Dao().getQueryResults(vObject.getOucLevel03Vb(),0);
				if(collTempLevel3 != null && collTempLevel3.size() != 0)
					vObject.setOucLevel03Vb(collTempLevel3.get(0));
				if(collTempLevel3 == null || collTempLevel3.size() == 0){
					exceptionCode = CommonUtils.getResultObject("OUC Level 03", 16, "Query", "");
					exceptionCode.setOtherInfo(vObject);
					return exceptionCode;
				}
			}
			if(level==4){
				collTempLevel4 = getOucLevel04Dao().getQueryResults(vObject.getOucLevel04Vb(),1);
				if (collTempLevel4 == null || collTempLevel4.size() == 0)
					collTempLevel4 = getOucLevel04Dao().getQueryResults(vObject.getOucLevel04Vb(),0);
				if(collTempLevel4 != null && collTempLevel4.size() != 0)
					vObject.setOucLevel04Vb(collTempLevel4.get(0));
				if(collTempLevel4 == null || collTempLevel4.size() == 0){
					exceptionCode = CommonUtils.getResultObject("OUC Level 04", 16, "Query", "");
					exceptionCode.setOtherInfo(vObject);
					return exceptionCode;
				}
			}
			exceptionCode = CommonUtils.getResultObject(getOucLevel01Dao().getServiceName(), 1, "Query", "");			
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(Exception ex){
			return null;
		}
	}	
}
