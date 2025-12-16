package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.MrlAttributeLevelsDao;
import com.vision.dao.MrlAttributesDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.MrlAttributesVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class MrlAttributeLevelsWb extends AbstractWorkerBean<MrlAttributeLevelsVb>{
	private MrlAttributeLevelsDao mrlAttributeLevelsDao;
	private MrlAttributesDao mrlAttributesDao;
	public static Logger logger = Logger.getLogger(TenorBucketsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(28);
			arrListLocal.add(collTemp);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<MrlAttributeLevelsVb> list = getMrlAttributeLevelsDao().getMrlAttributeLevels();
			for(MrlAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getMrlAttributeLevel());
				vObject.setDescription(lObject.getMrlAttributeLevel()+" - "+lObject.getMrlAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);	
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("MRL_LINES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getPageLoadValues(MrlAttributesVb vobjVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getMrlAttributesDao().getQueryResultsForReview(vobjVb,1);
			if(collTemp==null || collTemp.size() == 0)
				collTemp = getMrlAttributesDao().getQueryResultsForReview(vobjVb,0);
			if(collTemp==null || collTemp.size() == 0){
				MrlAttributesVb vObj= new MrlAttributesVb();
				vObj.setNewRecord(true);
				collTemp.add(vObj);
			}
			((MrlAttributesVb)collTemp.get(0)).setMakerName(vobjVb.getMakerName());
			((MrlAttributesVb)collTemp.get(0)).setVerifierName(vobjVb.getVerifierName());
			arrListLocal.add(collTemp);
			MrlAttributeLevelsVb levelsVb = new MrlAttributeLevelsVb();
			levelsVb.setMrlAttributeLevel(vobjVb.getMrlAttributeLevel());
			collTemp = getMrlAttributeLevelsDao().getQueryResultsForReview(levelsVb,1);
			if(collTemp==null || collTemp.size() == 0)
				collTemp = getMrlAttributeLevelsDao().getQueryResultsForReview(levelsVb,0);
			if(collTemp==null || collTemp.size() == 0)
				collTemp.add(new MrlAttributeLevelsVb());			
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<MrlAttributeLevelsVb> approvedCollection, List<MrlAttributeLevelsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lMrlAttributeLevel = new ReviewResultVb(rsb.getString("mrlAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getMrlAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getMrlAttributeLevel()));
		lResult.add(lMrlAttributeLevel);
		ReviewResultVb lMrlAttributeLevelDesc = new ReviewResultVb(rsb.getString("mrlAttributeLevelDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlAttributeLevelDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlAttributeLevelDesc());
		lResult.add(lMrlAttributeLevelDesc);
		ReviewResultVb lMrlAttributeLevelStatus = new ReviewResultVb(rsb.getString("mrlAttLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getMrlAttLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getMrlAttLevelStatus()));
		lResult.add(lMrlAttributeLevelStatus);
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
	public List<ReviewResultVb> transformAttributesToReviewResults(List<MrlAttributesVb> approvedCollection, List<MrlAttributesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getMrlAttributesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getMrlAttributesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lMrlAttributeLevel = new ReviewResultVb(rsb.getString("mrlAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getMrlAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getMrlAttributeLevel()));
		lResult.add(lMrlAttributeLevel);
		ReviewResultVb lMrlAttribute = new ReviewResultVb(rsb.getString("mrlAttribute"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlAttribute(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlAttribute());
		lResult.add(lMrlAttribute);		
		ReviewResultVb lMrlAttrDesc = new ReviewResultVb(rsb.getString("mrlAttrDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlAttrDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlAttrDescription());
		lResult.add(lMrlAttrDesc);
		ReviewResultVb lMrlAttrShortDesc = new ReviewResultVb(rsb.getString("mrlAttrShortDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlAttrShortDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlAttrShortDesc());
		lResult.add(lMrlAttrShortDesc);
		ReviewResultVb lMrlAttrType = new ReviewResultVb(rsb.getString("mrlAttrType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getMrlAttrType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getMrlAttrType()));
		lResult.add(lMrlAttrType);
		ReviewResultVb lMrlAttrStatus = new ReviewResultVb(rsb.getString("mrlAttrStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getMrlAttrStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getMrlAttrStatus()));
		lResult.add(lMrlAttrStatus);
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
	public MrlAttributeLevelsDao getMrlAttributeLevelsDao() {
		return mrlAttributeLevelsDao;
	}

	public void setMrlAttributeLevelsDao(
			MrlAttributeLevelsDao mrlAttributeLevelsDao) {
		this.mrlAttributeLevelsDao = mrlAttributeLevelsDao;
	}

	@Override
	protected AbstractDao<MrlAttributeLevelsVb> getScreenDao() {
		return mrlAttributeLevelsDao;
	}

	@Override
	protected void setAtNtValues(MrlAttributeLevelsVb object) {
		object.setMrlAttLevelStatusNt(1);
		object.setRecordIndicatorNt(7);
		for(MrlAttributesVb lObject : object.getMrlAttributesList()){
			lObject.setMrlAttrTypeNt(28);
			lObject.setMrlAttrStatusNt(1);
			lObject.setRecordIndicatorNt(7);
		}
	}

	@Override
	protected void setVerifReqDeleteType(MrlAttributeLevelsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("MRL_LINES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public ExceptionCode getQueryResults(MrlAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		List<MrlAttributeLevelsVb> vResultTemp;
		setVerifReqDeleteType(vObject);
		vResultTemp = getMrlAttributeLevelsDao().getQueryResultsForReview(vObject,1);
		if(vResultTemp == null || vResultTemp.isEmpty())
			vResultTemp = getMrlAttributeLevelsDao().getQueryResultsForReview(vObject,0);		
		if(vResultTemp == null){
			exceptionCode = CommonUtils.getResultObject("Mrl Attribute Levels", Constants.NO_RECORDS_FOUND, "Query", "");
			exceptionCode.setOtherInfo(vObject);
		}else{
			MrlAttributesVb attrTempVb = vObject.getMrlAttributesList().get(0);
			attrTempVb.setMaxRecords(vObject.getMaxRecords());
			attrTempVb.setTotalRows(vObject.getTotalRows());
			attrTempVb.setCurrentPage(vObject.getCurrentPage());
			attrTempVb.setMrlAttributeLevel(vObject.getMrlAttributeLevel());
			attrTempVb.setVerificationRequired(vObject.isVerificationRequired());
			List<MrlAttributesVb> collTemp = getMrlAttributesDao().getQueryResults(attrTempVb,1);
			exceptionCode = CommonUtils.getResultObject("Mrl Attributes", Constants.SUCCESSFUL_OPERATION, "Query", "");
			collTemp.get(0).setTotalRows(attrTempVb.getTotalRows());
			exceptionCode.setResponse(collTemp);
			MrlAttributeLevelsVb vObjectTemp = vResultTemp.get(0);
			vObjectTemp.setTotalRows(attrTempVb.getTotalRows());
			vObjectTemp.setCurrentPage(attrTempVb.getCurrentPage());
			vObjectTemp.setMaxRecords(attrTempVb.getMaxRecords());
			vObjectTemp.getMrlAttributesList().add(vObject.getMrlAttributesList().get(0));
			getScreenDao().fetchMakerVerifierNames(((ArrayList<MrlAttributeLevelsVb>)vResultTemp).get(0));
			((ArrayList<MrlAttributeLevelsVb>)vResultTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<MrlAttributeLevelsVb>)vResultTemp).get(0).setStaticDelete(vObject.isStaticDelete());			
			exceptionCode.setOtherInfo(vObjectTemp);
		}
		return exceptionCode;
	}

	public MrlAttributesDao getMrlAttributesDao() {
		return mrlAttributesDao;
	}

	public void setMrlAttributesDao(MrlAttributesDao mrlAttributesDao) {
		this.mrlAttributesDao = mrlAttributesDao;
	}
	@Override
	protected ExceptionCode doValidate(MrlAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			getMrlAttributeLevelsDao().doDeleteUplRecords(vObject);
			exceptionCode = getMrlAttributeLevelsDao().doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getMrlAttributeLevelsDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getMrlAttributeLevelsDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getMrlAttributesList());
			return exceptionCode;
		}
		return null;
	}	
	public List<ReviewResultVb> reviewForRecordMrlAttribute(MrlAttributesVb vObject){
		try{
			List<MrlAttributesVb> approvedCollection = getMrlAttributesDao().getQueryResultsForReview(vObject,1);
			List<MrlAttributesVb> pendingCollection = getMrlAttributesDao().getQueryResultsForReview(vObject,0);
			return transformAttributesToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
}