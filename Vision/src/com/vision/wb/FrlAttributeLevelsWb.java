package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.FrlAttributeLevelsDao;
import com.vision.dao.FrlAttributesDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.MrlAttributesVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.FrlAttributeLevelsVb;
import com.vision.vb.FrlAttributesVb;
import com.vision.vb.ReviewResultVb;

public class FrlAttributeLevelsWb extends AbstractWorkerBean<FrlAttributeLevelsVb>{
	private FrlAttributeLevelsDao frlAttributeLevelsDao;
	private FrlAttributesDao frlAttributesDao;
	public static Logger logger = Logger.getLogger(TenorBucketsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(26);
			arrListLocal.add(collTemp);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<FrlAttributeLevelsVb> list = getFrlAttributeLevelsDao().getFrlAttributeLevels();
			for(FrlAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getFrlAttributeLevel());
				vObject.setDescription(lObject.getFrlAttributeLevel()+" - "+lObject.getFrlAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);		
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FRL_LINES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getPageLoadValues(FrlAttributesVb vobjVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getFrlAttributesDao().getQueryResultsForReview(vobjVb,1);
			if(collTemp==null || collTemp.size() == 0)
				collTemp = getFrlAttributesDao().getQueryResultsForReview(vobjVb,0);
			if(collTemp==null || collTemp.size() == 0){
				FrlAttributesVb vObj= new FrlAttributesVb();
				vObj.setNewRecord(true);
				collTemp.add(vObj);
			}
			((FrlAttributesVb)collTemp.get(0)).setMakerName(vobjVb.getMakerName());
			((FrlAttributesVb)collTemp.get(0)).setVerifierName(vobjVb.getVerifierName());			
			arrListLocal.add(collTemp);
			FrlAttributeLevelsVb vobjLevelsVb = new FrlAttributeLevelsVb();
			vobjLevelsVb.setFrlAttributeLevel(vobjVb.getFrlAttributeLevel());
			collTemp = getFrlAttributeLevelsDao().getQueryResultsForReview(vobjLevelsVb,1);
			if(collTemp==null || collTemp.size() == 0)
				collTemp = getFrlAttributeLevelsDao().getQueryResultsForReview(vobjLevelsVb,0);
			if(collTemp==null || collTemp.size() == 0)
				collTemp.add(new FrlAttributesVb());
			arrListLocal.add(collTemp);
			
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<FrlAttributeLevelsVb> approvedCollection, List<FrlAttributeLevelsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lFrlAttributeLevel = new ReviewResultVb(rsb.getString("frlAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getFrlAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getFrlAttributeLevel()));
		lResult.add(lFrlAttributeLevel);
		ReviewResultVb lFrlAttributeLevelDesc = new ReviewResultVb(rsb.getString("description"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlAttributeLevelDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlAttributeLevelDesc());
		lResult.add(lFrlAttributeLevelDesc);
		ReviewResultVb lFrlAttributeLevelStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFrlAttLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFrlAttLevelStatus()));
		lResult.add(lFrlAttributeLevelStatus);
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
	public List<ReviewResultVb> transformAttributesToReviewResults(List<FrlAttributesVb> approvedCollection, List<FrlAttributesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getFrlAttributesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getFrlAttributesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lFrlAttributeLevel = new ReviewResultVb(rsb.getString("frlAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getFrlAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getFrlAttributeLevel()));
		lResult.add(lFrlAttributeLevel);
		ReviewResultVb lFrlAttribute = new ReviewResultVb(rsb.getString("frlAttribute"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlAttribute(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlAttribute());
		lResult.add(lFrlAttribute);		
		ReviewResultVb lFrlAttrDesc = new ReviewResultVb(rsb.getString("frlAttrDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlAttrDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlAttrDescription());
		lResult.add(lFrlAttrDesc);
		ReviewResultVb lFrlAttrShortDesc = new ReviewResultVb(rsb.getString("frlAttrShortDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlAttrShortDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlAttrShortDesc());
		lResult.add(lFrlAttrShortDesc);
		ReviewResultVb lFrlAttrType = new ReviewResultVb(rsb.getString("frlAttrType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getFrlAttrType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getFrlAttrType()));
		lResult.add(lFrlAttrType);
		ReviewResultVb lFrlAttrStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFrlAttrStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFrlAttrStatus()));
		lResult.add(lFrlAttrStatus);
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
	public FrlAttributeLevelsDao getFrlAttributeLevelsDao() {
		return frlAttributeLevelsDao;
	}

	public void setFrlAttributeLevelsDao(
			FrlAttributeLevelsDao frlAttributeLevelsDao) {
		this.frlAttributeLevelsDao = frlAttributeLevelsDao;
	}

	@Override
	protected AbstractDao<FrlAttributeLevelsVb> getScreenDao() {
		return frlAttributeLevelsDao;
	}

	@Override
	protected void setAtNtValues(FrlAttributeLevelsVb object) {
		object.setFrlAttLevelStatusNt(1);
		object.setRecordIndicatorNt(7);
		for(FrlAttributesVb lObject : object.getFrlAttributesList()){
			lObject.setFrlAttrTypeNt(26);
			lObject.setFrlAttrStatusNt(1);
			lObject.setRecordIndicatorNt(7);
		}
	}

	@Override
	protected void setVerifReqDeleteType(FrlAttributeLevelsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("FRL_LINES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public ExceptionCode getQueryResults(FrlAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		List<FrlAttributeLevelsVb> vResultTemp;
		setVerifReqDeleteType(vObject);
		vResultTemp = getFrlAttributeLevelsDao().getQueryResultsForReview(vObject,1);
		if(vResultTemp == null || vResultTemp.isEmpty())
			vResultTemp = getFrlAttributeLevelsDao().getQueryResultsForReview(vObject,0);		
		if(vResultTemp == null){
			exceptionCode = CommonUtils.getResultObject("Frl Attribute Levels", Constants.NO_RECORDS_FOUND, "Query", "");
			exceptionCode.setOtherInfo(vObject);
		}else{
			FrlAttributesVb attrTempVb = vObject.getFrlAttributesList().get(0);
			attrTempVb.setMaxRecords(vObject.getMaxRecords());
			attrTempVb.setTotalRows(vObject.getTotalRows());
			attrTempVb.setCurrentPage(vObject.getCurrentPage());
			attrTempVb.setFrlAttributeLevel(vObject.getFrlAttributeLevel());
			attrTempVb.setVerificationRequired(vObject.isVerificationRequired());
			List<FrlAttributesVb> collTemp = getFrlAttributesDao().getQueryResults(attrTempVb,1);
			exceptionCode = CommonUtils.getResultObject("Frl Attributes", Constants.SUCCESSFUL_OPERATION, "Query", "");
			collTemp.get(0).setTotalRows(attrTempVb.getTotalRows());
			exceptionCode.setResponse(collTemp);
			FrlAttributeLevelsVb vObjectTemp = vResultTemp.get(0);
			vObjectTemp.setTotalRows(attrTempVb.getTotalRows());
			vObjectTemp.setCurrentPage(attrTempVb.getCurrentPage());
			vObjectTemp.setMaxRecords(attrTempVb.getMaxRecords());
			vObjectTemp.getFrlAttributesList().add(vObject.getFrlAttributesList().get(0));
			getScreenDao().fetchMakerVerifierNames(((ArrayList<FrlAttributeLevelsVb>)vResultTemp).get(0));
			((ArrayList<FrlAttributeLevelsVb>)vResultTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<FrlAttributeLevelsVb>)vResultTemp).get(0).setStaticDelete(vObject.isStaticDelete());			
			exceptionCode.setOtherInfo(vObjectTemp);
		}
		return exceptionCode;
	}

	public FrlAttributesDao getFrlAttributesDao() {
		return frlAttributesDao;
	}

	public void setFrlAttributesDao(FrlAttributesDao frlAttributesDao) {
		this.frlAttributesDao = frlAttributesDao;
	}
	@Override
	protected ExceptionCode doValidate(FrlAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			getFrlAttributeLevelsDao().doDeleteUplRecords(vObject);
			exceptionCode = getFrlAttributeLevelsDao().doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getFrlAttributeLevelsDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getFrlAttributeLevelsDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return null;
	}	
	public List<ReviewResultVb> reviewForRecordFrlAttribute(FrlAttributesVb vObject){
		try{
			List<FrlAttributesVb> approvedCollection = getFrlAttributesDao().getQueryResultsForReview(vObject,1);
			List<FrlAttributesVb> pendingCollection = getFrlAttributesDao().getQueryResultsForReview(vObject,0);
			return transformAttributesToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
}