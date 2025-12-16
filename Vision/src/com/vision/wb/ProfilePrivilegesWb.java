package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.ProfilePrivilegesDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ProfileData;
import com.vision.vb.ReviewResultVb;

public class ProfilePrivilegesWb extends AbstractDynaWorkerBean<ProfileData>{
	private ProfilePrivilegesDao profilePrivilegesDao;
	public static Logger logger = Logger.getLogger(ProfilePrivilegesWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(176);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(2);
			arrListLocal.add(collTemp);				
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("PROFILE_PRIVILEGES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	protected List<ReviewResultVb> transformToReviewResults(List<ProfileData> approvedCollection, List<ProfileData> pendingCollection) {	
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lUserGroup = new ReviewResultVb(rsb.getString("userGroup"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getUserGroup()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getUserGroup()));
		lResult.add(lUserGroup);
		ReviewResultVb lUserProfile = new ReviewResultVb(rsb.getString("userProfile"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),pendingCollection.get(0).getUserProfile()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),approvedCollection.get(0).getUserProfile()));
		lResult.add(lUserProfile);
		ReviewResultVb lMenuIcon = new ReviewResultVb(rsb.getString("menuIcon"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMenuIcon(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMenuIcon());
		lResult.add(lMenuIcon);		
		ReviewResultVb lMenuGroup = new ReviewResultVb(rsb.getString("menuGroup"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getMenuGroup()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getMenuGroup()));
		lResult.add(lMenuGroup);ReviewResultVb lPAdd = new ReviewResultVb("P "+rsb.getString("add"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":"Y".equalsIgnoreCase(pendingCollection.get(0).getProfileAdd())?"Yes":"No",
						("Y".equalsIgnoreCase(approvedCollection.get(0).getProfileAdd())?"Yes":"No"));
		lResult.add(lPAdd);
		ReviewResultVb lPModify = new ReviewResultVb("P "+rsb.getString("modify"),"Y".equalsIgnoreCase(pendingCollection.get(0).getProfileModify())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getProfileModify())?"Yes":"No"));
		lResult.add(lPModify);		
		ReviewResultVb lPDelete = new ReviewResultVb("P "+rsb.getString("delete"),"Y".equalsIgnoreCase(pendingCollection.get(0).getProfileDelete())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getProfileDelete())?"Yes":"No"));
		lResult.add(lPDelete);		
		ReviewResultVb lPInQuery = new ReviewResultVb("P "+rsb.getString("inquiry"),"Y".equalsIgnoreCase(pendingCollection.get(0).getProfileInquiry())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getProfileInquiry())?"Yes":"No"));
		lResult.add(lPInQuery);
		ReviewResultVb lPVerifiction = new ReviewResultVb("P "+rsb.getString("verification"),"Y".equalsIgnoreCase(pendingCollection.get(0).getProfileVerification())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getProfileVerification())?"Yes":"No"));
		lResult.add(lPVerifiction);			
		ReviewResultVb lPUpload = new ReviewResultVb(rsb.getString("excelUpload"),"Y".equalsIgnoreCase(pendingCollection.get(0).getProfileUpload())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getProfileUpload())?"Yes":"No"));
		lResult.add(lPUpload);
		ReviewResultVb lPrrofileStatus = new ReviewResultVb(rsb.getString("profileStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getProfileStatus()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getProfileStatus()));
		lResult.add(lPrrofileStatus);  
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
	public ProfilePrivilegesDao getProfilePrivilegesDao() {
		return profilePrivilegesDao;
	}

	public void setProfilePrivilegesDao(ProfilePrivilegesDao profilePrivilegesDao) {
		this.profilePrivilegesDao = profilePrivilegesDao;
	}
	@Override
	protected void setAtNtValues(ProfileData vObject) {
		vObject.setMenuGroupNt(176);
		vObject.setProfileStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setUserGroupAt(1);
		vObject.setUserProfileAt(2);
	}

	@Override
	protected void setVerifReqDeleteType(ProfileData vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("PROFILE_PRIVILEGES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		
	}

	@Override
	protected AbstractDao<ProfileData> getScreenDao() {
		return profilePrivilegesDao;
	}
}
