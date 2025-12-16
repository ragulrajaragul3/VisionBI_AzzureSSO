package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.ProductAttributeLevelsDao;
import com.vision.dao.ProductAttributesDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ProductAttributesVb;
import com.vision.vb.ReviewResultVb;

public class ProductAttributeLevelsWb extends AbstractWorkerBean<ProductAttributeLevelsVb>{
	private ProductAttributeLevelsDao productAttributeLevelsDao;
	private ProductAttributesDao productAttributesDao;
	public static Logger logger = Logger.getLogger(TenorBucketsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(33);
			arrListLocal.add(collTemp);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<ProductAttributeLevelsVb> list = getProductAttributeLevelsDao().getProductAttributeLevels();
			for(ProductAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getProductAttributeLevel());
				vObject.setDescription(lObject.getProductAttributeLevel()+" - "+lObject.getProductAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("PRODUCT_CODES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getPageLoadValues(ProductAttributesVb vobjVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getProductAttributesDao().getQueryResultsForReview(vobjVb,1);
			if(collTemp == null || collTemp.size() == 0)
				collTemp = getProductAttributesDao().getQueryResultsForReview(vobjVb,0);
			if(collTemp == null || collTemp.size() == 0){
				collTemp = new ArrayList();
				collTemp.add(new ProductAttributesVb());
			}
			arrListLocal.add(collTemp);
			ProductAttributeLevelsVb levelsVb = new ProductAttributeLevelsVb();
			levelsVb.setProductAttributeLevel(vobjVb.getProductAttributeLevel());
			collTemp = getProductAttributeLevelsDao().getQueryResultsForReview(levelsVb,1);
			if(collTemp == null || collTemp.size() == 0)
				collTemp = getProductAttributeLevelsDao().getQueryResultsForReview(levelsVb,0);
			if(collTemp == null || collTemp.size() == 0){
				collTemp = new ArrayList();
				collTemp.add(new ProductAttributeLevelsVb());
			}
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<ProductAttributeLevelsVb> approvedCollection, List<ProductAttributeLevelsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lProductAttributeLevel = new ReviewResultVb(rsb.getString("productAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getProductAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getProductAttributeLevel()));
		lResult.add(lProductAttributeLevel);
		ReviewResultVb lProductAttributeLevelDesc = new ReviewResultVb(rsb.getString("productAttributeLevelDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttributeLevelDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttributeLevelDesc());
		lResult.add(lProductAttributeLevelDesc);
		ReviewResultVb lProductAttributeLevelStatus = new ReviewResultVb(rsb.getString("productAttLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getProductAttLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getProductAttLevelStatus()));
		lResult.add(lProductAttributeLevelStatus);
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
	public List<ReviewResultVb> transformAttributesToReviewResults(List<ProductAttributesVb> approvedCollection, List<ProductAttributesVb> pendingCollection) {
		ResourceBundle rs = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getProductAttributesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getProductAttributesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lProductAttributeLevel = new ReviewResultVb(rs.getString("productAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getProductAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getProductAttributeLevel()));
		lResult.add(lProductAttributeLevel);
		ReviewResultVb lProductAttribute = new ReviewResultVb(rs.getString("productAttribute"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute());
		lResult.add(lProductAttribute);		
		ReviewResultVb lProductAttrDesc = new ReviewResultVb(rs.getString("productAttrDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttrDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttrDescription());
		lResult.add(lProductAttrDesc);
		ReviewResultVb lProductAttrShortDesc = new ReviewResultVb(rs.getString("productAttrShortDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttrShortDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttrShortDesc());
		lResult.add(lProductAttrShortDesc);
		ReviewResultVb lProductAttrType = new ReviewResultVb(rs.getString("productAttrType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getProductAttrType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getProductAttrType()));
		lResult.add(lProductAttrType);
		ReviewResultVb lProductAttrStatus = new ReviewResultVb(rs.getString("productAttrStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getProductAttrStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getProductAttrStatus()));
		lResult.add(lProductAttrStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rs.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb(rs.getString("maker"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb(rs.getString("verifier"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb(rs.getString("dateLastModified"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb(rs.getString("dateCreation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}	
	public ProductAttributeLevelsDao getProductAttributeLevelsDao() {
		return productAttributeLevelsDao;
	}

	public void setProductAttributeLevelsDao(
			ProductAttributeLevelsDao productAttributeLevelsDao) {
		this.productAttributeLevelsDao = productAttributeLevelsDao;
	}

	@Override
	protected AbstractDao<ProductAttributeLevelsVb> getScreenDao() {
		return productAttributeLevelsDao;
	}

	@Override
	protected void setAtNtValues(ProductAttributeLevelsVb object) {
		object.setProductAttLevelStatusNt(1);
		object.setRecordIndicatorNt(7);
		for(ProductAttributesVb lObject : object.getProductAttributesList()){
			lObject.setProductAttrTypeNt(33);
			lObject.setProductAttrStatusNt(1);
			lObject.setRecordIndicatorNt(7);
		}
	}

	@Override
	protected void setVerifReqDeleteType(ProductAttributeLevelsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("PRODUCT_CODES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public ExceptionCode getQueryResults(ProductAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		List<ProductAttributeLevelsVb> vResultTemp;
		setVerifReqDeleteType(vObject);
		vResultTemp = getProductAttributeLevelsDao().getQueryResultsForReview(vObject,1);
		if(vResultTemp == null || vResultTemp.isEmpty())
			vResultTemp = getProductAttributeLevelsDao().getQueryResultsForReview(vObject,0);		
		if(vResultTemp == null){
			exceptionCode = CommonUtils.getResultObject("Product Attribute Levels", Constants.NO_RECORDS_FOUND, "Query", "");
			exceptionCode.setOtherInfo(vObject);
		}else{
			ProductAttributesVb attrTempVb = vObject.getProductAttributesList().get(0);
			attrTempVb.setMaxRecords(vObject.getMaxRecords());
			attrTempVb.setTotalRows(vObject.getTotalRows());
			attrTempVb.setCurrentPage(vObject.getCurrentPage());
			attrTempVb.setInternalStatus(vObject.getInternalStatus());
			attrTempVb.setProductAttributeLevel(vObject.getProductAttributeLevel());
			attrTempVb.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductAttributesVb> collTemp = getProductAttributesDao().getQueryResults(attrTempVb,1);
			exceptionCode = CommonUtils.getResultObject("Product Attributes", Constants.SUCCESSFUL_OPERATION, "Query", "");
			if(collTemp.size()!= 0){
				collTemp.get(0).setTotalRows(attrTempVb.getTotalRows());
			}
			exceptionCode.setResponse(collTemp);
			ProductAttributeLevelsVb vObjectTemp = vResultTemp.get(0);
			vObjectTemp.setTotalRows(attrTempVb.getTotalRows());
			vObjectTemp.setCurrentPage(attrTempVb.getCurrentPage());
			vObjectTemp.setInternalStatus(attrTempVb.getInternalStatus());
			vObjectTemp.setMaxRecords(attrTempVb.getMaxRecords());
			vObjectTemp.getProductAttributesList().add(vObject.getProductAttributesList().get(0));
			getScreenDao().fetchMakerVerifierNames(((ArrayList<ProductAttributeLevelsVb>)vResultTemp).get(0));
			((ArrayList<ProductAttributeLevelsVb>)vResultTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<ProductAttributeLevelsVb>)vResultTemp).get(0).setStaticDelete(vObject.isStaticDelete());			
			exceptionCode.setOtherInfo(vObjectTemp);
		}
		return exceptionCode;
	}

	@Override
	protected ExceptionCode doValidate(ProductAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			getProductAttributeLevelsDao().doDeleteUplRecords(vObject);
			exceptionCode = getProductAttributeLevelsDao().doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getProductAttributeLevelsDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getProductAttributeLevelsDao().doDeleteUplRecords(vObject);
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
	public ExceptionCode approve(ProductAttributeLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<ProductAttributeLevelsVb> deepCopy = new DeepCopy<ProductAttributeLevelsVb>();
		ProductAttributeLevelsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			getProductAttributeLevelsDao().setStrCurrentOperation("Approve");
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
	public ProductAttributesDao getProductAttributesDao() {
		return productAttributesDao;
	}

	public void setProductAttributesDao(ProductAttributesDao productAttributesDao) {
		this.productAttributesDao = productAttributesDao;
	}
	public List<ReviewResultVb> reviewForRecordProductAttribute(ProductAttributesVb vObject){
		try{
			List<ProductAttributesVb> approvedCollection = getProductAttributesDao().getQueryResultsForReview(vObject,1);
			List<ProductAttributesVb> pendingCollection = getProductAttributesDao().getQueryResultsForReview(vObject,0);
			return transformAttributesToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}	
}