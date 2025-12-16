package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.CustomerAttributeLevelsDao;
import com.vision.dao.CustomerAttributesDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.CustomerAttributeLevelsVb;
import com.vision.vb.CustomerAttributesVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class  CustomerAttributeLevelsWb extends AbstractWorkerBean<CustomerAttributeLevelsVb>{
	private CustomerAttributeLevelsDao customerAttributeLevelsDao;
	private CustomerAttributesDao customerAttributesDao;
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
			List<CustomerAttributeLevelsVb> list = getCustomerAttributeLevelsDao().getCustomerAttributeLevels();
			for(CustomerAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getCustomerAttributeLevel());
				vObject.setDescription(lObject.getCustomerAttributeLevel()+" - "+lObject.getCustomerAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);	
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("CUSTOMER_ATTRIBUTES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getPageLoadValues(CustomerAttributesVb vobjVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getCustomerAttributesDao().getQueryResultsForReview(vobjVb,1);
			if(collTemp==null || collTemp.size() == 0)
				collTemp = getCustomerAttributesDao().getQueryResultsForReview(vobjVb,0);
			if(collTemp==null || collTemp.size() == 0){
				CustomerAttributesVb vObj= new CustomerAttributesVb();
				vObj.setNewRecord(true);
				collTemp.add(vObj);
			}
			((CustomerAttributesVb)collTemp.get(0)).setMakerName(vobjVb.getMakerName());
			((CustomerAttributesVb)collTemp.get(0)).setVerifierName(vobjVb.getVerifierName());
			arrListLocal.add(collTemp);
			CustomerAttributeLevelsVb levelsVb = new CustomerAttributeLevelsVb();
			levelsVb.setCustomerAttributeLevel(vobjVb.getCustomerAttributeLevel());
			collTemp = getCustomerAttributeLevelsDao().getQueryResultsForReview(levelsVb,1);
			if(collTemp==null || collTemp.size() == 0)
				collTemp = getCustomerAttributeLevelsDao().getQueryResultsForReview(levelsVb,0);
			if(collTemp==null || collTemp.size() == 0)
				collTemp.add(new CustomerAttributeLevelsVb());			
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<CustomerAttributeLevelsVb> approvedCollection, List<CustomerAttributeLevelsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCustomerAttributeLevel = new ReviewResultVb(rsb.getString("customerAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getCustomerAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getCustomerAttributeLevel()));
		lResult.add(lCustomerAttributeLevel);
		ReviewResultVb lCustomerAttributeLevelDesc = new ReviewResultVb(rsb.getString("customerAttributeLevelDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerAttributeLevelDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerAttributeLevelDesc());
		lResult.add(lCustomerAttributeLevelDesc);
		ReviewResultVb lCustomerAttributeLevelStatus = new ReviewResultVb(rsb.getString("customerAttLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getCustomerAttLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getCustomerAttLevelStatus()));
		lResult.add(lCustomerAttributeLevelStatus);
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
	public List<ReviewResultVb> transformAttributesToReviewResults(List<CustomerAttributesVb> approvedCollection, List<CustomerAttributesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getCustomerAttributesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getCustomerAttributesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCustomerAttributeLevel = new ReviewResultVb(rsb.getString("customerAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getCustomerAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getCustomerAttributeLevel()));
		lResult.add(lCustomerAttributeLevel);
		ReviewResultVb lCustomerAttribute = new ReviewResultVb(rsb.getString("customerAttribute"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerAttribute(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerAttribute());
		lResult.add(lCustomerAttribute);		
		ReviewResultVb lCustomerAttrDesc = new ReviewResultVb(rsb.getString("customerAttrDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerAttrDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerAttrDescription());
		lResult.add(lCustomerAttrDesc);
			ReviewResultVb lCustomerAttrStatus = new ReviewResultVb(rsb.getString("customerAttrStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getCustomerAttrStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getCustomerAttrStatus()));
		lResult.add(lCustomerAttrStatus);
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
	
	public CustomerAttributeLevelsDao getCustomerAttributeLevelsDao() {
		return customerAttributeLevelsDao;
	}
	public void setCustomerAttributeLevelsDao(
			CustomerAttributeLevelsDao customerAttributeLevelsDao) {
		this.customerAttributeLevelsDao = customerAttributeLevelsDao;
	}
	@Override
	protected AbstractDao<CustomerAttributeLevelsVb> getScreenDao() {
		return customerAttributeLevelsDao;
	}

	@Override
	protected void setAtNtValues(CustomerAttributeLevelsVb object) {
		object.setCustomerAttLevelStatusNt(1);
		object.setRecordIndicatorNt(7);
		for(CustomerAttributesVb lObject : object.getCustomerAttributesList()){
			lObject.setCustomerAttrTypeNt(28);
			lObject.setCustomerAttrStatusNt(1);
			lObject.setRecordIndicatorNt(7);
		}
	}

	@Override
	protected void setVerifReqDeleteType(CustomerAttributeLevelsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("CUSTOMER_ATTRIBUTES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public ExceptionCode getQueryResults(CustomerAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		List<CustomerAttributeLevelsVb> vResultTemp;
		setVerifReqDeleteType(vObject);
		vResultTemp = getCustomerAttributeLevelsDao().getQueryResultsForReview(vObject,1);
		if(vResultTemp == null || vResultTemp.isEmpty())
			vResultTemp = getCustomerAttributeLevelsDao().getQueryResultsForReview(vObject,0);		
		if(vResultTemp == null){
			exceptionCode = CommonUtils.getResultObject("Customer Attribute Levels", Constants.NO_RECORDS_FOUND, "Query", "");
			exceptionCode.setOtherInfo(vObject);
		}else{
			CustomerAttributesVb attrTempVb = vObject.getCustomerAttributesList().get(0);
			attrTempVb.setMaxRecords(vObject.getMaxRecords());
			attrTempVb.setTotalRows(vObject.getTotalRows());
			attrTempVb.setCurrentPage(vObject.getCurrentPage());
			attrTempVb.setCustomerAttributeLevel(vObject.getCustomerAttributeLevel());
			attrTempVb.setVerificationRequired(vObject.isVerificationRequired());
			List<CustomerAttributesVb> collTemp = getCustomerAttributesDao().getQueryResults(attrTempVb,1);
			exceptionCode = CommonUtils.getResultObject("Customer Attributes", Constants.SUCCESSFUL_OPERATION, "Query", "");
			collTemp.get(0).setTotalRows(attrTempVb.getTotalRows());
			exceptionCode.setResponse(collTemp);
			CustomerAttributeLevelsVb vObjectTemp = vResultTemp.get(0);
			vObjectTemp.setTotalRows(attrTempVb.getTotalRows());
			vObjectTemp.setCurrentPage(attrTempVb.getCurrentPage());
			vObjectTemp.setMaxRecords(attrTempVb.getMaxRecords());
			vObjectTemp.getCustomerAttributesList().add(vObject.getCustomerAttributesList().get(0));
			getScreenDao().fetchMakerVerifierNames(((ArrayList<CustomerAttributeLevelsVb>)vResultTemp).get(0));
			((ArrayList<CustomerAttributeLevelsVb>)vResultTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<CustomerAttributeLevelsVb>)vResultTemp).get(0).setStaticDelete(vObject.isStaticDelete());			
			exceptionCode.setOtherInfo(vObjectTemp);
		}
		return exceptionCode;
	}

	public CustomerAttributesDao getCustomerAttributesDao() {
		return customerAttributesDao;
	}
	public void setCustomerAttributesDao(CustomerAttributesDao customerAttributesDao) {
		this.customerAttributesDao = customerAttributesDao;
	}
	@Override
	protected ExceptionCode doValidate(CustomerAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			getCustomerAttributeLevelsDao().doDeleteUplRecords(vObject);
			exceptionCode = getCustomerAttributeLevelsDao().doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getCustomerAttributeLevelsDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getCustomerAttributeLevelsDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getCustomerAttributesList());
			return exceptionCode;
		}
		return null;
	}	
	public List<ReviewResultVb> reviewForRecordCustomerAttribute(CustomerAttributesVb vObject){
		try{
			List<CustomerAttributesVb> approvedCollection = getCustomerAttributesDao().getQueryResultsForReview(vObject,1);
			List<CustomerAttributesVb> pendingCollection = getCustomerAttributesDao().getQueryResultsForReview(vObject,0);
			return transformAttributesToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
}