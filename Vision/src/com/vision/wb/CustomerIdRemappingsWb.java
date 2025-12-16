package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.CustomerIdRemappingsDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.CustomerIdRemappingsVb;
import com.vision.vb.ReviewResultVb;
public class CustomerIdRemappingsWb extends AbstractWorkerBean<CustomerIdRemappingsVb>{

	private CustomerIdRemappingsDao customerIdRemappingsDao;
	public static Logger logger = Logger.getLogger(CustomerIdRemappingsWb.class);

	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(3, new int[]{0,1,2,9}, "");
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("CUSTOMER_ID_REMAPPINGS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
		@Override
		protected List<ReviewResultVb> transformToReviewResults(List<CustomerIdRemappingsVb> approvedCollection, List<CustomerIdRemappingsVb> pendingCollection) {
			ArrayList collTemp = getPageLoadValues();
			ResourceBundle rsb = CommonUtils.getResourceManger();
			if(pendingCollection != null) 
				getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
			if(approvedCollection != null)
				getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
			ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
			ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
			lResult.add(lCountry);
			ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
			lResult.add(lLeBook);
			ReviewResultVb lCustomerId = new ReviewResultVb(rsb.getString("customerId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerId(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerId());
			lResult.add(lCustomerId);
			ReviewResultVb lNewCustomerId = new ReviewResultVb(rsb.getString("newCustomerId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNewCustomerId(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNewCustomerId());
			lResult.add(lNewCustomerId);
			ReviewResultVb lCidRemapSequence = new ReviewResultVb(rsb.getString("CIDRemapSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCidRemapSequence(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCidRemapSequence());
			lResult.add(lCidRemapSequence);
			ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOUC"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
			lResult.add(lVisionOuc);
			ReviewResultVb lNewVisionOuc = new ReviewResultVb(rsb.getString("newVisionOuc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNewVisionOuc(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNewVisionOuc());
			lResult.add(lNewVisionOuc);
			ReviewResultVb lVisionSbu = new ReviewResultVb(rsb.getString("visionSBU"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getVisionSbu()),
					(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getVisionSbu()));
			lResult.add(lVisionSbu);
			ReviewResultVb lNewVisionSbu = new ReviewResultVb(rsb.getString("newVisionSbu"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getNewVisionSbu()),
					(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getNewVisionSbu()));
			lResult.add(lNewVisionSbu);
			ReviewResultVb lAccountOfficer = new ReviewResultVb("Account Officer",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOfficer(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOfficer());
			lResult.add(lAccountOfficer);
			ReviewResultVb lNewAccountOfficer = new ReviewResultVb(rsb.getString("accountOfficer"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNewAccountOfficer(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNewAccountOfficer());
			lResult.add(lNewAccountOfficer);
			ReviewResultVb lPostedFlag = new ReviewResultVb(rsb.getString("postedFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getPostedFlag())?"Yes":"No",
					("Y".equalsIgnoreCase(approvedCollection.get(0).getPostedFlag())?"Yes":"No"));
			lResult.add(lPostedFlag);
			ReviewResultVb lPostedDate = new ReviewResultVb(rsb.getString("postedDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPostedDate(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPostedDate());
			lResult.add(lPostedDate);
			ReviewResultVb lEffectiveDate = new ReviewResultVb(rsb.getString("effectiveDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEffectiveDate(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEffectiveDate());
			lResult.add(lEffectiveDate);
			ReviewResultVb lCidRemapStatus = new ReviewResultVb(rsb.getString("CIDRemapStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getCidRemapStatus()),
					(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getCidRemapStatus()));
			lResult.add(lCidRemapStatus);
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
		public CustomerIdRemappingsDao getCustomerIdRemappingsDao() {
			return customerIdRemappingsDao;
		}
		public void setCustomerIdRemappingsDao(
				CustomerIdRemappingsDao customerIdRemappingsDao) {
			this.customerIdRemappingsDao = customerIdRemappingsDao;
		}
		@Override
		protected void setVerifReqDeleteType(CustomerIdRemappingsVb vObject){
			ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("CUSTOMER_ID_REMAPPINGS");
			vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
			vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		}
		@Override
		protected void setAtNtValues(CustomerIdRemappingsVb vObject){
			vObject.setRecordIndicatorNt(7);
			vObject.setCidRemapStatusNt(1);
			vObject.setVisionSbuAt(3);
		}		
		@Override
		protected AbstractDao<CustomerIdRemappingsVb> getScreenDao() {
			return customerIdRemappingsDao;
		}
		protected void doFormateData(CustomerIdRemappingsVb vObject){
			if(ValidationUtil.isValid(vObject.getVisionSbu()) &&"-1".equalsIgnoreCase(vObject.getVisionSbu()))
				vObject.setVisionSbu("");
			if(ValidationUtil.isValid(vObject.getNewVisionSbu()) &&"-1".equalsIgnoreCase(vObject.getNewVisionSbu()))
				vObject.setNewVisionSbu("");
			if(!ValidationUtil.isValid(vObject.getPostedDate()))
				vObject.setPostedDate("01-01-1900");
		}
}
