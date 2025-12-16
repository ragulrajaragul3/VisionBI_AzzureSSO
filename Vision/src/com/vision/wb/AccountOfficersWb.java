package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.AccountOfficersDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class AccountOfficersWb extends AbstractWorkerBean<AccountOfficersVb>{
	
	private AccountOfficersDao accountOfficersDao;
	public static Logger logger = Logger.getLogger(AccountOfficersWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(52);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(53);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ACCOUNT_OFFICERS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<AccountOfficersVb> approvedCollection, List<AccountOfficersVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
        ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
        ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
        lResult.add(lCountry);
        ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
        lResult.add(lLeBook);
        ReviewResultVb lAccountOfficer = new ReviewResultVb(rsb.getString("accountOfficer"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOfficer(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOfficer());
        lResult.add(lAccountOfficer);
        ReviewResultVb lAOName = new ReviewResultVb(rsb.getString("Aoname"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAoName(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAoName());
        lResult.add(lAOName);
        ReviewResultVb lAOBackUp = new ReviewResultVb(rsb.getString("backUpAccountOfficer"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAoBackUp(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAoBackUp());
        lResult.add(lAOBackUp);        
        ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOUC"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOUC(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOUC());
        lResult.add(lVisionOuc);        
        ReviewResultVb lAoAttribute1 = new ReviewResultVb(rsb.getString("aoAttribute1"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getAoAttribute1()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getAoAttribute1()));
        lResult.add(lAoAttribute1);
        ReviewResultVb lAoAttribute2 = new ReviewResultVb(rsb.getString("aoAttribute2"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getAoAttribute2()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getAoAttribute2()));
        lResult.add(lAoAttribute2);
        ReviewResultVb lVariableStatus = new ReviewResultVb(rsb.getString("aoStatus"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getAoStatus()),
        		(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getAoStatus()));
        lResult.add(lVariableStatus);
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
	protected void setVerifReqDeleteType(AccountOfficersVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ACCOUNT_OFFICERS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(AccountOfficersVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setAoStatusNt(1);
		vObject.setAoAttribute1AT(52);
		vObject.setAoAttribute2AT(53);
	}
	public AccountOfficersDao getAccountOfficersDao() {
		return accountOfficersDao;
	}
	public void setAccountOfficersDao(AccountOfficersDao accountOfficersDao) {
		this.accountOfficersDao = accountOfficersDao;
	}
	@Override
	protected AbstractDao<AccountOfficersVb> getScreenDao() {
		return accountOfficersDao;
	}
}