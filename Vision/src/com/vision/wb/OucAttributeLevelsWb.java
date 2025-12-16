package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.OucAttributeLevelsDao;
import com.vision.dao.OucAttributesDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.OucAttributeLevelsVb;
import com.vision.vb.OucAttributesVb;
import com.vision.vb.ReviewResultVb;

public class OucAttributeLevelsWb extends AbstractWorkerBean<OucAttributeLevelsVb>{
	private OucAttributeLevelsDao oucAttributeLevelsDao;
	private OucAttributesDao oucAttributesDao;
	public static Logger logger = Logger.getLogger(TenorBucketsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(35);
			arrListLocal.add(collTemp);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<OucAttributeLevelsVb> list = getOucAttributeLevelsDao().getOucAttributeLevels();
			for(OucAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getOucAttributeLevel());
				vObject.setDescription(lObject.getOucAttributeLevel()+" - "+lObject.getOucAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("OUC_CODES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getPageLoadValues(OucAttributesVb vobjVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(35);
			arrListLocal.add(collTemp);
			collTemp = getOucAttributesDao().getQueryResultsForReview(vobjVb,1);
			if(collTemp==null || collTemp.size() == 0)
				collTemp = getOucAttributesDao().getQueryResultsForReview(vobjVb,0);
			if(collTemp==null || collTemp.size() == 0)
				collTemp.add(new OucAttributesVb());
			arrListLocal.add(collTemp);
			OucAttributeLevelsVb levelsVb = new OucAttributeLevelsVb();
			levelsVb.setOucAttributeLevel(vobjVb.getOucAttributeLevel());
			collTemp = getOucAttributeLevelsDao().getQueryResultsForReview(levelsVb,1);
			if(collTemp==null || collTemp.size() == 0)
				collTemp = getOucAttributeLevelsDao().getQueryResultsForReview(levelsVb,0);
			if(collTemp==null || collTemp.size() == 0)
				collTemp.add(new OucAttributeLevelsVb());			
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<OucAttributeLevelsVb> approvedCollection, List<OucAttributeLevelsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lOucAttributeLevel = new ReviewResultVb(rsb.getString("oucAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getOucAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getOucAttributeLevel()));
		lResult.add(lOucAttributeLevel);
		ReviewResultVb lOucAttributeLevelDesc = new ReviewResultVb(rsb.getString("oucAttributeLevelDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucAttributeLevelDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucAttributeLevelDesc());
		lResult.add(lOucAttributeLevelDesc);
		ReviewResultVb lOucAttributeLevelStatus = new ReviewResultVb(rsb.getString("oucAttLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getOucAttLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getOucAttLevelStatus()));
		lResult.add(lOucAttributeLevelStatus);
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
	public List<ReviewResultVb> transformAttributesToReviewResults(List<OucAttributesVb> approvedCollection, List<OucAttributesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getOucAttributesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getOucAttributesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lOucAttributeLevel = new ReviewResultVb(rsb.getString("oucAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getOucAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getOucAttributeLevel()));
		lResult.add(lOucAttributeLevel);
		ReviewResultVb lOucAttribute = new ReviewResultVb(rsb.getString("oucAttr"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucAttribute(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucAttribute());
		lResult.add(lOucAttribute);		
		ReviewResultVb lOucAttrDesc = new ReviewResultVb(rsb.getString("oucAttrDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucAttrDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucAttrDescription());
		lResult.add(lOucAttrDesc);
		ReviewResultVb lOucAttrShortDesc = new ReviewResultVb(rsb.getString("oucAttrShortDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucAttrShortDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucAttrShortDesc());
		lResult.add(lOucAttrShortDesc);
		ReviewResultVb lOucAttrType = new ReviewResultVb(rsb.getString("oucAttrType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getOucAttrType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getOucAttrType()));
		lResult.add(lOucAttrType);
		ReviewResultVb lOucAttrStatus = new ReviewResultVb(rsb.getString("oucAttrStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getOucAttrStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getOucAttrStatus()));
		lResult.add(lOucAttrStatus);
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
	public OucAttributeLevelsDao getOucAttributeLevelsDao() {
		return oucAttributeLevelsDao;
	}

	public void setOucAttributeLevelsDao(
			OucAttributeLevelsDao oucAttributeLevelsDao) {
		this.oucAttributeLevelsDao = oucAttributeLevelsDao;
	}

	@Override
	protected AbstractDao<OucAttributeLevelsVb> getScreenDao() {
		return oucAttributeLevelsDao;
	}

	@Override
	protected void setAtNtValues(OucAttributeLevelsVb object) {
		object.setOucAttLevelStatusNt(1);
		object.setRecordIndicatorNt(7);
		for(OucAttributesVb lObject : object.getOucAttributesList()){
			lObject.setOucAttrTypeNt(35);
			lObject.setOucAttrStatusNt(1);
			lObject.setRecordIndicatorNt(7);
		}
	}

	@Override
	protected void setVerifReqDeleteType(OucAttributeLevelsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("OUC_CODES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public ExceptionCode getQueryResults(OucAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		List<OucAttributeLevelsVb> vResultTemp;
		setVerifReqDeleteType(vObject);
		vResultTemp = getOucAttributeLevelsDao().getQueryResultsForReview(vObject,1);
		if(vResultTemp == null || vResultTemp.isEmpty())
			vResultTemp = getOucAttributeLevelsDao().getQueryResultsForReview(vObject,0);		
		if(vResultTemp == null){
			exceptionCode = CommonUtils.getResultObject("OUC Attribute Levels", Constants.NO_RECORDS_FOUND, "Query", "");
			exceptionCode.setOtherInfo(vObject);
		}else{
			OucAttributesVb attrTempVb = vObject.getOucAttributesList().get(0);
			attrTempVb.setMaxRecords(vObject.getMaxRecords());
			attrTempVb.setTotalRows(vObject.getTotalRows());
			attrTempVb.setCurrentPage(vObject.getCurrentPage());
			attrTempVb.setOucAttributeLevel(vObject.getOucAttributeLevel());
			attrTempVb.setVerificationRequired(vObject.isVerificationRequired());
			List<OucAttributesVb> collTemp = getOucAttributesDao().getQueryResults(attrTempVb,1);
			exceptionCode = CommonUtils.getResultObject("OUC Attributes", Constants.SUCCESSFUL_OPERATION, "Query", "");
			collTemp.get(0).setTotalRows(attrTempVb.getTotalRows());
			exceptionCode.setResponse(collTemp);
			OucAttributeLevelsVb vObjectTemp = vResultTemp.get(0);
			vObjectTemp.setTotalRows(attrTempVb.getTotalRows());
			vObjectTemp.setCurrentPage(attrTempVb.getCurrentPage());
			vObjectTemp.setMaxRecords(attrTempVb.getMaxRecords());
			vObjectTemp.getOucAttributesList().add(vObject.getOucAttributesList().get(0));
			getScreenDao().fetchMakerVerifierNames(((ArrayList<OucAttributeLevelsVb>)vResultTemp).get(0));
			((ArrayList<OucAttributeLevelsVb>)vResultTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<OucAttributeLevelsVb>)vResultTemp).get(0).setStaticDelete(vObject.isStaticDelete());			
			exceptionCode.setOtherInfo(vObjectTemp);
		}
		return exceptionCode;
	}

	@Override
	protected ExceptionCode doValidate(OucAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			getOucAttributeLevelsDao().doDeleteUplRecords(vObject);
			exceptionCode = getOucAttributeLevelsDao().doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getOucAttributeLevelsDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getOucAttributeLevelsDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return null;
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	@Override
	public ExceptionCode approve(OucAttributeLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<OucAttributeLevelsVb> deepCopy = new DeepCopy<OucAttributeLevelsVb>();
		OucAttributeLevelsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			getOucAttributeLevelsDao().setStrCurrentOperation("Approve");
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
				return exceptionCode;
			}			
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	public OucAttributesDao getOucAttributesDao() {
		return oucAttributesDao;
	}

	public void setOucAttributesDao(OucAttributesDao oucAttributesDao) {
		this.oucAttributesDao = oucAttributesDao;
	}
	public List<ReviewResultVb> reviewForRecordProductAttribute(OucAttributesVb vObject){
		try{
			List<OucAttributesVb> approvedCollection = getOucAttributesDao().getQueryResultsForReview(vObject,1);
			List<OucAttributesVb> pendingCollection = getOucAttributesDao().getQueryResultsForReview(vObject,0);
			return transformAttributesToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
}