/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.ProductBusinessRemapsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ProductBusinessRemapsVb;
import com.vision.vb.ReviewResultVb;

/**
 * @author Kiran-Kumar.Karra
 *
 */
public class ProductBusinessRemapsWb extends AbstractWorkerBean<ProductBusinessRemapsVb>{
	
	private ProductBusinessRemapsDao productBusinessRemapsDao;
	public static Logger logger = Logger.getLogger(ProductBusinessRemapsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("PRODUCT_BUSINESS_REMAPS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<ProductBusinessRemapsVb> approvedCollection, List<ProductBusinessRemapsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lGlProduct = new ReviewResultVb(rsb.getString("GlProduct"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlProduct(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlProduct());
		lResult.add(lGlProduct);
		ReviewResultVb lOucProduct = new ReviewResultVb(rsb.getString("BusinessGroup"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBusinessGroup(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBusinessGroup());
		lResult.add(lOucProduct);
		ReviewResultVb lProduct = new ReviewResultVb(rsb.getString("product"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProduct(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProduct());
		lResult.add(lProduct);
		ReviewResultVb lProdRemapStatus = new ReviewResultVb(rsb.getString("ProdBusmapStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getProdBusmapStatus()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getProdBusmapStatus()));
		lResult.add(lProdRemapStatus);  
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
	protected void setVerifReqDeleteType(ProductBusinessRemapsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("PRODUCT_BUSINESS_REMAPS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	
	public ProductBusinessRemapsDao getProductBusinessRemapsDao() {
		return productBusinessRemapsDao;
	}
	public void setProductBusinessRemapsDao(ProductBusinessRemapsDao productBusinessRemapsDao) {
		this.productBusinessRemapsDao = productBusinessRemapsDao;
	}
	@Override
	protected void setAtNtValues(ProductBusinessRemapsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setProdBusmapStatusNt(1);
	}
	@Override
	protected AbstractDao<ProductBusinessRemapsVb> getScreenDao() {
		return productBusinessRemapsDao;
	}
}