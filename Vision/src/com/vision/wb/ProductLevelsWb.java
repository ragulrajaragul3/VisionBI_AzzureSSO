package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.ProductLevel01Dao;
import com.vision.dao.ProductLevel02Dao;
import com.vision.dao.ProductLevel03Dao;
import com.vision.dao.ProductLevel04Dao;
import com.vision.dao.ProductLevelsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ProductLevelVb;
import com.vision.vb.ProductLevelsVb;
import com.vision.vb.ReviewResultVb;

public class ProductLevelsWb extends AbstractWorkerBean<ProductLevelsVb>{
	private ProductLevelsDao productLevelsDao;
	private ProductLevel01Dao productLevel01Dao;
	private ProductLevel02Dao productLevel02Dao;
	private ProductLevel03Dao productLevel03Dao;
	private ProductLevel04Dao productLevel04Dao;
	public static Logger logger = Logger.getLogger(ProductLevelsWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("PRODUCT_CODES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected AbstractDao<ProductLevelsVb> getScreenDao() {
		return productLevelsDao;
	}

	@Override
	protected void setAtNtValues(ProductLevelsVb object) {
		ProductLevelVb level01Vb = object.getProductLevel01Vb();
		ProductLevelVb level02Vb = object.getProductLevel02Vb();
		ProductLevelVb level03Vb = object.getProductLevel03Vb();
		ProductLevelVb level04Vb = object.getProductLevel04Vb();
		
		level01Vb.setRecordIndicatorNt(7);
		level01Vb.setProductLevelStatusNt(1);
		
		level02Vb.setRecordIndicatorNt(7);
		level02Vb.setProductLevelStatusNt(1);
		
		level03Vb.setRecordIndicatorNt(7);
		level03Vb.setProductLevelStatusNt(1);
		
		level04Vb.setRecordIndicatorNt(7);
		level04Vb.setProductLevelStatusNt(1);
	}
	public List<ReviewResultVb> reviewRecord(ProductLevelVb vObject,int level){
		try{
			List<ProductLevelVb> approvedCollection = null;
			List<ProductLevelVb> pendingCollection = null;
			if(level == 1){
				approvedCollection = getProductLevel01Dao().getQueryResults(vObject,1);
				pendingCollection = getProductLevel01Dao().getQueryResults(vObject,0);
				return transformToReviewResults12(approvedCollection,pendingCollection);
			}
			if(level == 2){
				approvedCollection = getProductLevel02Dao().getQueryResults(vObject,1);
				pendingCollection = getProductLevel02Dao().getQueryResults(vObject,0);
				return transformToReviewResults23(approvedCollection,pendingCollection);
			}			
			if(level == 3){
				approvedCollection = getProductLevel03Dao().getQueryResults(vObject,1);
				pendingCollection = getProductLevel03Dao().getQueryResults(vObject,0);
				return transformToReviewResults34(approvedCollection,pendingCollection);
			}			
			if(level == 4){
				approvedCollection = getProductLevel04Dao().getQueryResults(vObject,1);
				pendingCollection = getProductLevel04Dao().getQueryResults(vObject,0);
				return transformToReviewResults45(approvedCollection,pendingCollection);
			}			
		}catch(Exception ex){
			return null;
		}
		return null;
	}	
	public List<ReviewResultVb> transformToReviewResults12(List<ProductLevelVb> approvedCollection, List<ProductLevelVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getProductLevel01Dao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getProductLevel01Dao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lPLevel1 = new ReviewResultVb(rsb.getString("productlevel01"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductCurrentLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductCurrentLevel());
		lResult.add(lPLevel1);
		ReviewResultVb lPLevel2 = new ReviewResultVb(rsb.getString("productlevel02"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductNextLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductNextLevel());
		lResult.add(lPLevel2);
		ReviewResultVb lProductLevelStatus = new ReviewResultVb(rsb.getString("productLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getProductLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getProductLevelStatus()));
		lResult.add(lProductLevelStatus);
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
	public List<ReviewResultVb> transformToReviewResults23(List<ProductLevelVb> approvedCollection, List<ProductLevelVb> pendingCollection) {
		if(pendingCollection != null)
			getProductLevel02Dao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getProductLevel02Dao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lPLevel2 = new ReviewResultVb(rsb.getString("productlevel02"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductCurrentLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductCurrentLevel());
		lResult.add(lPLevel2);
		ReviewResultVb lPLevel3 = new ReviewResultVb(rsb.getString("productlevel03"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductNextLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductNextLevel());
		lResult.add(lPLevel3);
		ReviewResultVb lProductLevelStatus = new ReviewResultVb(rsb.getString("productLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getProductLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getProductLevelStatus()));
		lResult.add(lProductLevelStatus);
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
	public List<ReviewResultVb> transformToReviewResults34(List<ProductLevelVb> approvedCollection, List<ProductLevelVb> pendingCollection) {
		if(pendingCollection != null)
			getProductLevel03Dao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getProductLevel03Dao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lPLevel3 = new ReviewResultVb(rsb.getString("productlevel03"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductCurrentLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductCurrentLevel());
		lResult.add(lPLevel3);
		ReviewResultVb lPLevel4 = new ReviewResultVb(rsb.getString("productlevel04"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductNextLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductNextLevel());
		lResult.add(lPLevel4);
		ReviewResultVb lProductLevelStatus = new ReviewResultVb(rsb.getString("productLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getProductLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getProductLevelStatus()));
		lResult.add(lProductLevelStatus);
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
	public List<ReviewResultVb> transformToReviewResults45(List<ProductLevelVb> approvedCollection, List<ProductLevelVb> pendingCollection) {
		if(pendingCollection != null)
			getProductLevel04Dao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getProductLevel04Dao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lPLevel4 = new ReviewResultVb(rsb.getString("productlevel04"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductCurrentLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductCurrentLevel());
		lResult.add(lPLevel4);
		ReviewResultVb lPLevel5 = new ReviewResultVb(rsb.getString("productlevel05"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductNextLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductNextLevel());
		lResult.add(lPLevel5);
		ReviewResultVb lProductLevelStatus = new ReviewResultVb(rsb.getString("productLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getProductLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getProductLevelStatus()));
		lResult.add(lProductLevelStatus);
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
	protected void setVerifReqDeleteType(ProductLevelsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("PRODUCT_CODES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public ExceptionCode  getQueryResults(ProductLevelsVb vObject,int level){
		try{
			ExceptionCode exceptionCode = null;
			List<ProductLevelVb> collTempLevel1 = null;
			List<ProductLevelVb> collTempLevel2 = null;
			List<ProductLevelVb> collTempLevel3 = null;
			List<ProductLevelVb> collTempLevel4 = null;	
			if(level==1){
				collTempLevel1 = getProductLevel01Dao().getQueryResults(vObject.getProductLevel01Vb(),1);
				if (collTempLevel1 == null || collTempLevel1.size() == 0)
					collTempLevel1 = getProductLevel01Dao().getQueryResults(vObject.getProductLevel01Vb(),0);
				if(collTempLevel1 != null && collTempLevel1.size() != 0)
					vObject.setProductLevel01Vb(collTempLevel1.get(0));
				if(collTempLevel1 == null || collTempLevel1.size() == 0){
					exceptionCode = CommonUtils.getResultObject("Product Level 01", 16, "Query", "");
					exceptionCode.setOtherInfo(vObject);
					return exceptionCode;
				}
			}
			if(level==2){
				collTempLevel2 = getProductLevel02Dao().getQueryResults(vObject.getProductLevel02Vb(),1);
				if (collTempLevel2 == null || collTempLevel2.size() == 0)
					collTempLevel2 = getProductLevel02Dao().getQueryResults(vObject.getProductLevel02Vb(),0);
				if(collTempLevel2 != null && collTempLevel2.size() != 0)
					vObject.setProductLevel02Vb(collTempLevel2.get(0));
				if(collTempLevel2 == null || collTempLevel2.size() == 0){
					exceptionCode = CommonUtils.getResultObject("Product Level 02", 16, "Query", "");
					exceptionCode.setOtherInfo(vObject);
					return exceptionCode;
				}
			}
			if(level==3){
				collTempLevel3 = getProductLevel03Dao().getQueryResults(vObject.getProductLevel03Vb(),1);
				if (collTempLevel3 == null || collTempLevel3.size() == 0)
					collTempLevel3 = getProductLevel03Dao().getQueryResults(vObject.getProductLevel03Vb(),0);
				if(collTempLevel3 != null && collTempLevel3.size() != 0)
					vObject.setProductLevel03Vb(collTempLevel3.get(0));
				if(collTempLevel3 == null || collTempLevel3.size() == 0){
					exceptionCode = CommonUtils.getResultObject("Product Level 03", 16, "Query", "");
					exceptionCode.setOtherInfo(vObject);
					return exceptionCode;
				}
			}
			if(level==4){
				collTempLevel4 = getProductLevel04Dao().getQueryResults(vObject.getProductLevel04Vb(),1);
				if (collTempLevel4 == null || collTempLevel4.size() == 0)
					collTempLevel4 = getProductLevel04Dao().getQueryResults(vObject.getProductLevel04Vb(),0);
				if(collTempLevel4 != null && collTempLevel4.size() != 0)
					vObject.setProductLevel04Vb(collTempLevel4.get(0));
				if(collTempLevel4 == null || collTempLevel4.size() == 0){
					exceptionCode = CommonUtils.getResultObject("Product Level 04", 16, "Query", "");
					exceptionCode.setOtherInfo(vObject);
					return exceptionCode;
				}
			}
			exceptionCode = CommonUtils.getResultObject(getProductLevel01Dao().getServiceName(), 1, "Query", "");			
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(Exception ex){
			return null;
		}
	}
	@Override
	public ExceptionCode getQueryResults(ProductLevelsVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		ProductLevelVb level01Vb = new ProductLevelVb();
		ProductLevelVb level02Vb = new ProductLevelVb();
		ProductLevelVb level03Vb = new ProductLevelVb();
		ProductLevelVb level04Vb = new ProductLevelVb();
		List<ProductLevelVb> collTempLevel3 = null;
		List<ProductLevelVb> collTempLevel4 = null;
		List<ProductLevelVb> collTempLevel2 = null;
		level01Vb.setVerificationRequired(vObject.isVerificationRequired());
		level01Vb.setProductCurrentLevel(vObject.getProductLevel01Vb().getProductCurrentLevel());
		List<ProductLevelVb> collTemp = getProductLevel01Dao().getQueryResults(level01Vb,intStatus);
		if (collTemp == null || collTemp.size() == 0){
			intStatus = 0;
			collTemp = getProductLevel01Dao().getQueryResults(level01Vb,intStatus);
		}
		if(collTemp == null || collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getProductLevel01Dao().getServiceName(), 1, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else if(collTemp != null && collTemp.size() != 0){
			vObject.setProductLevel01Vb(collTemp.get(0));
			level02Vb.setProductCurrentLevel(vObject.getProductLevel01Vb().getProductNextLevel());
			level02Vb.setVerificationRequired(vObject.isVerificationRequired());
			intStatus = 1;
			collTempLevel2 = getProductLevel02Dao().getQueryResults(level02Vb,intStatus);
			if (collTempLevel2 == null || collTempLevel2.size() == 0){
				intStatus = 0;
				collTempLevel2 = getProductLevel02Dao().getQueryResults(level02Vb,intStatus);
			}
			if(collTempLevel2 == null || collTempLevel2.size() == 0){
				ExceptionCode exceptionCode = CommonUtils.getResultObject(getProductLevel01Dao().getServiceName(), 1, "Query", "");
				getProductLevel01Dao().fetchMakerVerifierNames(collTemp.get(0));
				collTemp.get(0).setVerificationRequired(vObject.isVerificationRequired());
				collTemp.get(0).setStaticDelete(vObject.isStaticDelete());
				ProductLevelVb level2 = new ProductLevelVb();
				level2.setProductCurrentLevel(vObject.getProductLevel01Vb().getProductNextLevel());
				level2.setProductCurrentLevelDesc(vObject.getProductLevel01Vb().getProductNextLevelDesc());
				vObject.setProductLevel02Vb(level2);
				vObject.setProductLevel03Vb(new ProductLevelVb());
				vObject.setProductLevel04Vb(new ProductLevelVb());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			if(collTempLevel2 != null && collTempLevel2.size() != 0){
				vObject.setProductLevel02Vb(collTempLevel2.get(0));
				level03Vb.setProductCurrentLevel(vObject.getProductLevel02Vb().getProductNextLevel());
				level03Vb.setVerificationRequired(vObject.isVerificationRequired());
				intStatus = 1;
				collTempLevel3 = getProductLevel03Dao().getQueryResults(level03Vb,intStatus);
			}
			if(collTempLevel3 == null || collTempLevel3.size() == 0){
				intStatus = 0;
				collTempLevel3 = getProductLevel03Dao().getQueryResults(level03Vb,intStatus);
			}
			if(collTempLevel3 == null || collTempLevel3.size() == 0){
				ExceptionCode exceptionCode = CommonUtils.getResultObject(getProductLevel01Dao().getServiceName(), 1, "Query", "");
				getProductLevel01Dao().fetchMakerVerifierNames(collTemp.get(0));
				collTemp.get(0).setVerificationRequired(vObject.isVerificationRequired());
				collTemp.get(0).setStaticDelete(vObject.isStaticDelete());
				ProductLevelVb level3 = new ProductLevelVb();
				level3.setProductCurrentLevel(vObject.getProductLevel02Vb().getProductNextLevel());
				level3.setProductCurrentLevelDesc(vObject.getProductLevel02Vb().getProductNextLevelDesc());
				vObject.setProductLevel03Vb(level3);
				vObject.setProductLevel04Vb(new ProductLevelVb());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			if(collTempLevel3 != null && collTempLevel3.size() != 0){
				vObject.setProductLevel03Vb(collTempLevel3.get(0));
				level04Vb.setProductCurrentLevel(vObject.getProductLevel03Vb().getProductNextLevel());
				level04Vb.setVerificationRequired(vObject.isVerificationRequired());
				intStatus = 1;
				collTempLevel4 = getProductLevel04Dao().getQueryResults(level04Vb,intStatus);
			}
			if(collTempLevel4 == null || collTempLevel4.size() == 0){
				intStatus = 0;
				collTempLevel4 = getProductLevel04Dao().getQueryResults(level04Vb,intStatus);
			}
			if(collTempLevel4 == null || collTempLevel4.size() == 0){
				ExceptionCode exceptionCode = CommonUtils.getResultObject(getProductLevel01Dao().getServiceName(), 1, "Query", "");
				getProductLevel01Dao().fetchMakerVerifierNames(((ArrayList<ProductLevelVb>)collTemp).get(0));
				collTemp.get(0).setVerificationRequired(vObject.isVerificationRequired());
				collTemp.get(0).setStaticDelete(vObject.isStaticDelete());
				ProductLevelVb level4 = new ProductLevelVb();
				level4.setProductCurrentLevel(vObject.getProductLevel03Vb().getProductNextLevel());
				level4.setProductCurrentLevelDesc(vObject.getProductLevel03Vb().getProductNextLevelDesc());
				vObject.setProductLevel04Vb(level4);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			if(collTempLevel3 != null && collTempLevel3.size() != 0){
				vObject.setProductLevel04Vb(collTempLevel4.get(0));
			}
		}
		ExceptionCode exceptionCode = CommonUtils.getResultObject(getProductLevel01Dao().getServiceName(), 1, "Query", "");
		getProductLevel01Dao().fetchMakerVerifierNames(collTemp.get(0));
		collTemp.get(0).setVerificationRequired(vObject.isVerificationRequired());
		collTemp.get(0).setStaticDelete(vObject.isStaticDelete());
		exceptionCode.setOtherInfo(vObject);
		return exceptionCode;
	}
	public ProductLevelsDao getProductLevelsDao() {
		return productLevelsDao;
	}
	public void setProductLevelsDao(ProductLevelsDao productLevelsDao) {
		this.productLevelsDao = productLevelsDao;
	}
	public ProductLevel01Dao getProductLevel01Dao() {
		return productLevel01Dao;
	}
	public void setProductLevel01Dao(ProductLevel01Dao productLevel01Dao) {
		this.productLevel01Dao = productLevel01Dao;
	}
	public ProductLevel02Dao getProductLevel02Dao() {
		return productLevel02Dao;
	}
	public void setProductLevel02Dao(ProductLevel02Dao productLevel02Dao) {
		this.productLevel02Dao = productLevel02Dao;
	}
	public ProductLevel03Dao getProductLevel03Dao() {
		return productLevel03Dao;
	}
	public void setProductLevel03Dao(ProductLevel03Dao productLevel03Dao) {
		this.productLevel03Dao = productLevel03Dao;
	}
	public ProductLevel04Dao getProductLevel04Dao() {
		return productLevel04Dao;
	}
	public void setProductLevel04Dao(ProductLevel04Dao productLevel04Dao) {
		this.productLevel04Dao = productLevel04Dao;
	}
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode insertRecord(ProductLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<ProductLevelsVb> deepCopy = new DeepCopy<ProductLevelsVb>();
		ProductLevelsVb clonedObject = null;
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
		        if(vObject.getProductLevel04Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getProductLevel04Dao().doInsertApprRecord(vObject.getProductLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
		        if(vObject.getProductLevel03Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getProductLevel03Dao().doInsertApprRecord(vObject.getProductLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
		        if(vObject.getProductLevel02Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getProductLevel02Dao().doInsertApprRecord(vObject.getProductLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
		        if(vObject.getProductLevel01Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getProductLevel01Dao().doInsertApprRecord(vObject.getProductLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }		        
			}else{
		        if(vObject.getProductLevel04Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getProductLevel04Dao().doInsertRecord(vObject.getProductLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }				
		        if(vObject.getProductLevel03Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getProductLevel03Dao().doInsertRecord(vObject.getProductLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
		        if(vObject.getProductLevel02Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getProductLevel02Dao().doInsertRecord(vObject.getProductLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
		        if(vObject.getProductLevel01Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getProductLevel01Dao().doInsertRecord(vObject.getProductLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		 	     }
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			vObject.getProductLevel01Vb().setMakerName(vObject.getMakerName());
			vObject.getProductLevel01Vb().setVerifierName(vObject.getVerifierName());
			vObject.getProductLevel01Vb().setDateCreation(vObject.getDateCreation());
			vObject.getProductLevel01Vb().setDateLastModified(vObject.getDateLastModified());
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
	public ExceptionCode modifyRecord(ProductLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<ProductLevelsVb> deepCopy = new DeepCopy<ProductLevelsVb>();
		ProductLevelsVb clonedObject = null;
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
		        if(vObject.getProductLevel04Vb().isChecked() && vObject.getProductLevel04Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getProductLevel04Dao().doInsertApprRecord(vObject.getProductLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getProductLevel04Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getProductLevel04Dao().doUpdateApprRecord(vObject.getProductLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getProductLevel03Vb().isChecked() && vObject.getProductLevel03Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getProductLevel03Dao().doInsertApprRecord(vObject.getProductLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getProductLevel03Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getProductLevel03Dao().doUpdateApprRecord(vObject.getProductLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getProductLevel02Vb().isChecked() && vObject.getProductLevel02Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getProductLevel02Dao().doInsertApprRecord(vObject.getProductLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getProductLevel02Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getProductLevel02Dao().doUpdateApprRecord(vObject.getProductLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getProductLevel01Vb().isChecked() && vObject.getProductLevel01Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getProductLevel01Dao().doInsertApprRecord(vObject.getProductLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getProductLevel01Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getProductLevel01Dao().doUpdateApprRecord(vObject.getProductLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
			}else{
		        if(vObject.getProductLevel04Vb().isChecked() && vObject.getProductLevel04Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getProductLevel04Dao().doInsertRecord(vObject.getProductLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getProductLevel04Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,4);
		        	exceptionCode = getProductLevel04Dao().doUpdateRecord(vObject.getProductLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getProductLevel03Vb().isChecked() && vObject.getProductLevel03Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getProductLevel03Dao().doInsertRecord(vObject.getProductLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getProductLevel03Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,3);
		        	exceptionCode = getProductLevel03Dao().doUpdateRecord(vObject.getProductLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getProductLevel02Vb().isChecked() && vObject.getProductLevel02Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getProductLevel02Dao().doInsertRecord(vObject.getProductLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getProductLevel02Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,2);
		        	exceptionCode = getProductLevel02Dao().doUpdateRecord(vObject.getProductLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getProductLevel01Vb().isChecked() && vObject.getProductLevel01Vb().isNewRecord()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getProductLevel01Dao().doInsertRecord(vObject.getProductLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }else if(vObject.getProductLevel01Vb().isChecked()){
		        	exceptionCode = insertUPLData(vObject,1);
		        	exceptionCode = getProductLevel01Dao().doUpdateRecord(vObject.getProductLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
			}
			if(vObject.getProductLevel01Vb().isChecked()){
				vObject.setMaker(vObject.getProductLevel01Vb().getMaker());
				vObject.setVerifier(vObject.getProductLevel01Vb().getVerifier());
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			vObject.getProductLevel01Vb().setMakerName(vObject.getMakerName());
			vObject.getProductLevel01Vb().setVerifierName(vObject.getVerifierName());
			vObject.getProductLevel01Vb().setDateCreation(vObject.getDateCreation());
			vObject.getProductLevel01Vb().setDateLastModified(vObject.getDateLastModified());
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
	public ExceptionCode reject(ProductLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<ProductLevelsVb> deepCopy = new DeepCopy<ProductLevelsVb>();
		ProductLevelsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
	        if(vObject.getProductLevel04Vb().isChecked()){
	        	exceptionCode = getProductLevel04Dao().doRejectForTransaction(vObject.getProductLevel04Vb());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }			
	        if(vObject.getProductLevel03Vb().isChecked()){
	        	exceptionCode = getProductLevel03Dao().doRejectForTransaction(vObject.getProductLevel03Vb());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getProductLevel02Vb().isChecked()){
	        	exceptionCode = getProductLevel02Dao().doRejectForTransaction(vObject.getProductLevel02Vb());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getProductLevel01Vb().isChecked()){
	        	exceptionCode = getProductLevel01Dao().doRejectForTransaction(vObject.getProductLevel01Vb());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getProductLevel01Vb().isChecked()){
				vObject.setMaker(vObject.getProductLevel01Vb().getMaker());
				vObject.setVerifier(vObject.getProductLevel01Vb().getVerifier());
			}
	        getScreenDao().fetchMakerVerifierNames(vObject);
			vObject.getProductLevel01Vb().setMakerName(vObject.getMakerName());
			vObject.getProductLevel01Vb().setVerifierName(vObject.getVerifierName());
			vObject.getProductLevel01Vb().setDateCreation(vObject.getDateCreation());
			vObject.getProductLevel01Vb().setDateLastModified(vObject.getDateLastModified());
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
	public ExceptionCode deleteRecord(ProductLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<ProductLevelsVb> deepCopy = new DeepCopy<ProductLevelsVb>();
		ProductLevelsVb clonedObject = null;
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
		        if(vObject.getProductLevel04Vb().isChecked()){
		        	if(!vObject.isStaticDelete()){
		        		vObject.getProductLevel04Vb().setStaticDelete(false);
		        	}
		        	exceptionCode = getProductLevel04Dao().doDeleteApprRecord(vObject.getProductLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }			
		        if(vObject.getProductLevel03Vb().isChecked()){
		        	if(!vObject.isStaticDelete()){
		        		vObject.getProductLevel03Vb().setStaticDelete(false);
		        	}
		        	exceptionCode = getProductLevel03Dao().doDeleteApprRecord(vObject.getProductLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }			
		        if(vObject.getProductLevel02Vb().isChecked()){
		        	if(!vObject.isStaticDelete()){
		        		vObject.getProductLevel02Vb().setStaticDelete(false);
		        	}
		        	exceptionCode = getProductLevel02Dao().doDeleteApprRecord(vObject.getProductLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getProductLevel01Vb().isChecked()){
		        	if(!vObject.isStaticDelete()){
		        		vObject.getProductLevel01Vb().setStaticDelete(false);
		        	}
		        	exceptionCode = getProductLevel01Dao().doDeleteApprRecord(vObject.getProductLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }				
			}else{
		        if(vObject.getProductLevel04Vb().isChecked()){
		        	exceptionCode = getProductLevel04Dao().doDeleteRecord(vObject.getProductLevel04Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }		
		        if(vObject.getProductLevel03Vb().isChecked()){
		        	exceptionCode = getProductLevel03Dao().doDeleteRecord(vObject.getProductLevel03Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getProductLevel02Vb().isChecked()){
		        	exceptionCode = getProductLevel02Dao().doDeleteRecord(vObject.getProductLevel02Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
		        if(vObject.getProductLevel01Vb().isChecked()){
		        	exceptionCode = getProductLevel01Dao().doDeleteRecord(vObject.getProductLevel01Vb());
					if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
						return exceptionCode;
					}
		        }
			}
			if(vObject.getProductLevel01Vb().isChecked()){
				vObject.setMaker(vObject.getProductLevel01Vb().getMaker());
				vObject.setVerifier(vObject.getProductLevel01Vb().getVerifier());
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			vObject.getProductLevel01Vb().setMakerName(vObject.getMakerName());
			vObject.getProductLevel01Vb().setVerifierName(vObject.getVerifierName());
			vObject.getProductLevel01Vb().setDateCreation(vObject.getDateCreation());
			vObject.getProductLevel01Vb().setDateLastModified(vObject.getDateLastModified());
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
	public ExceptionCode approve(ProductLevelsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<ProductLevelsVb> deepCopy = new DeepCopy<ProductLevelsVb>();
		ProductLevelsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
	        if(vObject.getProductLevel01Vb().isChecked()){
	        	exceptionCode = insertUPLData(vObject,1);
	        	exceptionCode = getProductLevel01Dao().doApproveForTransaction(vObject.getProductLevel01Vb(),vObject.isStaticDelete());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }			
	        if(vObject.getProductLevel02Vb().isChecked()){
	        	exceptionCode = insertUPLData(vObject,2);
	        	exceptionCode = getProductLevel02Dao().doApproveForTransaction(vObject.getProductLevel02Vb(),vObject.isStaticDelete());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getProductLevel03Vb().isChecked()){
	        	exceptionCode = insertUPLData(vObject,3);
	        	exceptionCode = getProductLevel03Dao().doApproveForTransaction(vObject.getProductLevel03Vb(),vObject.isStaticDelete());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getProductLevel04Vb().isChecked()){
	        	exceptionCode = insertUPLData(vObject,4);
	        	exceptionCode = getProductLevel04Dao().doApproveForTransaction(vObject.getProductLevel04Vb(),vObject.isStaticDelete());
				if(exceptionCode!=null && exceptionCode.getErrorMsg()!="" && exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					return exceptionCode;
				}
	        }
	        if(vObject.getProductLevel01Vb().isChecked()){
				vObject.setMaker(vObject.getProductLevel01Vb().getMaker());
				vObject.setVerifier(vObject.getProductLevel01Vb().getVerifier());
			}
	        getScreenDao().fetchMakerVerifierNames(vObject);
			vObject.getProductLevel01Vb().setMakerName(vObject.getMakerName());
			vObject.getProductLevel01Vb().setVerifierName(vObject.getVerifierName());
			vObject.getProductLevel01Vb().setDateCreation(vObject.getDateCreation());
			vObject.getProductLevel01Vb().setDateLastModified(vObject.getDateLastModified());
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	
	private ExceptionCode insertUPLData(ProductLevelsVb vObject, int level){
		ExceptionCode exceptionCode = null;
	
		try{
			getProductLevelsDao().doDeleteUplRecords(vObject, level);
			exceptionCode=getProductLevelsDao().doInsertRecordUpl(vObject, level);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getProductLevelsDao().doDeleteUplRecords(vObject, level);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getProductLevelsDao().doDeleteUplRecords(vObject, level);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return null;
	}	
}
