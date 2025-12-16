package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.ProductAttributeLevelsDao;
import com.vision.dao.ProductCodesDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ProductLevelVb;
import com.vision.vb.ProductLevelsVb;
import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ProductCodesVb;
import com.vision.vb.ReviewResultVb;

public class ProductCodesWb extends AbstractWorkerBean<ProductCodesVb>{
	private ProductCodesDao productCodesDao;
	private ProductLevelsWb productLevelsWb;
	private ProductAttributeLevelsDao productAttributeLevelsDao; 
	public static Logger logger = Logger.getLogger(ProductCodesWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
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
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(33);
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
	protected  List<ReviewResultVb> transformToReviewResults(List<ProductCodesVb> approvedCollection, List<ProductCodesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lProduct = new ReviewResultVb(rsb.getString("productCodes"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProduct(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProduct());
		lResult.add(lProduct);
		ReviewResultVb lProductShortDesc = new ReviewResultVb(rsb.getString("productShortDesc"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductShortDesc(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductShortDesc());
		lResult.add(lProductShortDesc);
		ReviewResultVb lProductDescription = new ReviewResultVb(rsb.getString("description"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductDescription(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductDescription());
		lResult.add(lProductDescription);
		ReviewResultVb lProductAttribute1 = new ReviewResultVb(rsb.getString("attribute1"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute01(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute01());
		lResult.add(lProductAttribute1);
		ReviewResultVb lProductAttribute2 = new ReviewResultVb(rsb.getString("attribute2"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute02(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute02());
		lResult.add(lProductAttribute2);
		ReviewResultVb lProductAttribute3 = new ReviewResultVb(rsb.getString("attribute3"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute03(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute03());
		lResult.add(lProductAttribute3);
		ReviewResultVb lProductAttribute4 = new ReviewResultVb(rsb.getString("attribute4"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute04(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute04());
		lResult.add(lProductAttribute4);
		ReviewResultVb lProductAttribute5 = new ReviewResultVb(rsb.getString("attribute5"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute05(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute05());
		lResult.add(lProductAttribute5);
		ReviewResultVb lProductAttribute6 = new ReviewResultVb(rsb.getString("attribute6"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute06(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute06());
		lResult.add(lProductAttribute6);
		ReviewResultVb lProductAttribute7 = new ReviewResultVb(rsb.getString("attribute7"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute07(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute07());
		lResult.add(lProductAttribute7);
		ReviewResultVb lProductAttribute8 = new ReviewResultVb(rsb.getString("attribute8"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute08(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute08());
		lResult.add(lProductAttribute8);
		ReviewResultVb lProductAttribute9 = new ReviewResultVb(rsb.getString("attribute9"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute09(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute09());
		lResult.add(lProductAttribute9);
		ReviewResultVb lProductAttribute10 = new ReviewResultVb(rsb.getString("attribute10"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute10(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute10());
			lResult.add(lProductAttribute10);
		ReviewResultVb lProductLevel1 = new ReviewResultVb(rsb.getString("productlevel01"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductLevel01(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductLevel01());
		lResult.add(lProductLevel1);
		ReviewResultVb lProductSuperGroup = new ReviewResultVb(rsb.getString("productSuperGroup"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductSuperGroup(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductSuperGroup());
		lResult.add(lProductSuperGroup);
		ReviewResultVb lProductCodeStatus = new ReviewResultVb(rsb.getString("status"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getProductStatus()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getProductStatus()));
		lResult.add(lProductCodeStatus);  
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
	public ProductCodesDao getProductCodesDao() {
		return productCodesDao;
	}
	public void setProductCodesDao(ProductCodesDao productCodesDao) {
		this.productCodesDao = productCodesDao;
	}
	@Override
	protected AbstractDao<ProductCodesVb> getScreenDao() {
		return productCodesDao;
	}
	@Override
	protected void setAtNtValues(ProductCodesVb vObject) {
		vObject.setRecordIndicatorNt(7);
		vObject.setProductStatusNt(1);
	}
	@Override
	protected void setVerifReqDeleteType(ProductCodesVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("PRODUCT_CODES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}
	@Override
	protected void doSetDesctiptionsAfterQuery(ProductCodesVb vObject){
		ProductLevelsVb oucLevelsVb = new ProductLevelsVb();
		ProductLevelVb tempProductLevel = new ProductLevelVb();
		tempProductLevel.setProductCurrentLevel(vObject.getProductLevel01());
		oucLevelsVb.setProductLevel01Vb(tempProductLevel);
		ExceptionCode exceptionCode = getProductLevelsWb().getQueryResults(oucLevelsVb);
		if(exceptionCode != null && exceptionCode.getErrorCode()==1){
			ProductLevelsVb oucLevelsTempVb = (ProductLevelsVb) exceptionCode.getOtherInfo();
			vObject.setProductLevel1Desc(oucLevelsTempVb.getProductLevel01Vb().getProductCurrentLevelDesc());
			vObject.setProductLevel2Desc(oucLevelsTempVb.getProductLevel02Vb().getProductCurrentLevelDesc());
			vObject.setProductLevel3Desc(oucLevelsTempVb.getProductLevel03Vb().getProductCurrentLevelDesc());
			vObject.setProductLevel4Desc(oucLevelsTempVb.getProductLevel04Vb().getProductCurrentLevelDesc());
			vObject.setProductLevel5Desc(oucLevelsTempVb.getProductLevel04Vb().getProductNextLevelDesc());
			
			vObject.setProductLevel01(oucLevelsTempVb.getProductLevel01Vb().getProductCurrentLevel());
			vObject.setProductLevel02(oucLevelsTempVb.getProductLevel02Vb().getProductCurrentLevel());
			vObject.setProductLevel03(oucLevelsTempVb.getProductLevel03Vb().getProductCurrentLevel());
			vObject.setProductLevel04(oucLevelsTempVb.getProductLevel04Vb().getProductCurrentLevel());
			vObject.setProductLevel05(oucLevelsTempVb.getProductLevel04Vb().getProductNextLevel());
		}		
/*		List<ProductCodesVb> lResult = null;
		lResult = getProductCodesDao().getQuertyLevels(vObject,0);
		if(lResult==null || lResult.size()==0)
			lResult = getProductCodesDao().getQuertyLevels(vObject,1);
		if(lResult != null && !lResult.isEmpty()){
			vObject.setProductLevel1Desc(lResult.get(0).getProductLevel1Desc());
			vObject.setProductLevel2Desc(lResult.get(0).getProductLevel2Desc());
			vObject.setProductLevel3Desc(lResult.get(0).getProductLevel3Desc());
			vObject.setProductLevel4Desc(lResult.get(0).getProductLevel4Desc());
			vObject.setProductLevel5Desc(lResult.get(0).getProductLevel5Desc());
			vObject.setProductLevel02(lResult.get(0).getProductLevel02());
			vObject.setProductLevel03(lResult.get(0).getProductLevel03());
			vObject.setProductLevel04(lResult.get(0).getProductLevel04());
			vObject.setProductLevel05(lResult.get(0).getProductLevel05());
		}*/
	}
	public ProductAttributeLevelsDao getProductAttributeLevelsDao() {
		return productAttributeLevelsDao;
	}
	public void setProductAttributeLevelsDao(
			ProductAttributeLevelsDao productAttributeLevelsDao) {
		this.productAttributeLevelsDao = productAttributeLevelsDao;
	}
	public ProductLevelsWb getProductLevelsWb() {
		return productLevelsWb;
	}
	public void setProductLevelsWb(ProductLevelsWb productLevelsWb) {
		this.productLevelsWb = productLevelsWb;
	}
}
