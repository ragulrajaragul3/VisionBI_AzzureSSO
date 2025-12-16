package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.LeBookVariablesDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.LEBookVariablesVb;
import com.vision.vb.ReviewResultVb;
public class LeBookVariablesWb extends AbstractDynaWorkerBean<LEBookVariablesVb> {
		private LeBookVariablesDao leBookVariablesDao;
		public static Logger logger = Logger.getLogger(LeBookVariablesWb.class);

		public ArrayList getPageLoadValues(){
			List collTemp = null;
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			try{
				collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
				arrListLocal.add(collTemp);
				collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
				arrListLocal.add(collTemp);
				collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("LE_BOOK_VARIABLES");
				arrListLocal.add(collTemp);
				return arrListLocal;
			}catch(Exception ex){
				ex.printStackTrace();
				logger.error("Exception in getting the Page load values.", ex);
				return null;
			}
		}
		@Override
		protected List<ReviewResultVb> transformToReviewResults(List<LEBookVariablesVb> approvedCollection, List<LEBookVariablesVb> pendingCollection) {
			ResourceBundle rsb = CommonUtils.getResourceManger();
			ArrayList collTemp = getPageLoadValues();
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
			ReviewResultVb lCurrency = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());
			lResult.add(lCurrency);
			ReviewResultVb lExternalCcy = new ReviewResultVb(rsb.getString("lastBusinessDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLastBusinessDate(),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLastBusinessDate());
			lResult.add(lExternalCcy);
			ReviewResultVb lCcyConvStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getLevStatus()),
					(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getLevStatus()));
			lResult.add(lCcyConvStatus);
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
		protected void setAtNtValues(LEBookVariablesVb vObject) {
			vObject.setLevStatusNt(1);
			vObject.setRecordIndicatorNt(7);	
		}
		@Override
		protected AbstractDao<LEBookVariablesVb> getScreenDao() {
			return leBookVariablesDao;
		}
		@Override
		protected void setVerifReqDeleteType(LEBookVariablesVb vObject) {
			ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("LE_BOOK_VARIABLES");
			vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
			vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
			
		}
		public LeBookVariablesDao getLeBookVariablesDao() {
			return leBookVariablesDao;
		}
		public void setLeBookVariablesDao(LeBookVariablesDao leBookVariablesDao) {
			this.leBookVariablesDao = leBookVariablesDao;
		}
		
	}
//}
