package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.StringJoiner;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.VisionUsersDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.VisionUsersVb;

public class VisionUsersWb extends AbstractWorkerBean<VisionUsersVb>{
	private VisionUsersDao visionUsersDao;
	public static Logger logger = Logger.getLogger(VisionUsersWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(2);
			arrListLocal.add(collTemp);
			collTemp = getVisionUsersDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			String value = getCommonDao().findVisionVariableValue("EMAIL_DOMAIN");
			if(!ValidationUtil.isValid(value)){
				value = "@sunoida.com";
			}else{
				if(value.indexOf('@') < 0){
					value = "@"+value;
				}
			}
			arrListLocal.add(value);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("VISION_USERS");
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(4000);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<VisionUsersVb> approvedCollection, List<VisionUsersVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ReviewResultVb lVisionId = new ReviewResultVb(rsb.getString("visionId"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getVisionId()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getVisionId()));
		lResult.add(lVisionId);
		ReviewResultVb lUserName = new ReviewResultVb(rsb.getString("userName"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getUserName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getUserName());
		lResult.add(lUserName);
		ReviewResultVb lUserLoginId = new ReviewResultVb(rsb.getString("userLoginId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getUserLoginId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getUserLoginId());
		lResult.add(lUserLoginId);
		ReviewResultVb lUserEmailId = new ReviewResultVb(rsb.getString("userMailId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getUserEmailId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getUserEmailId());
		lResult.add(lUserEmailId);
		ReviewResultVb lLastActivityDate = new ReviewResultVb(rsb.getString("lastActivityDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLastActivityDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLastActivityDate());
		lResult.add(lLastActivityDate);
		ReviewResultVb lUserStatusDate = new ReviewResultVb(rsb.getString("userStatusDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getUserStatusDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getUserStatusDate());
		lResult.add(lUserStatusDate);
		ReviewResultVb lUserGroup = new ReviewResultVb(rsb.getString("userGroup"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getUserGroup()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getUserGroup()));
		lResult.add(lUserGroup);
		ReviewResultVb lUserProfile = new ReviewResultVb(rsb.getString("userProfile"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getUserProfile()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getUserProfile()));
		lResult.add(lUserProfile);
		ReviewResultVb lUpdateRestriction = new ReviewResultVb(rsb.getString("accessControl"),"Y".equalsIgnoreCase(pendingCollection.get(0).getUpdateRestriction())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getUpdateRestriction())?"Yes":"No"));
		lResult.add(lUpdateRestriction);	
		ReviewResultVb lLegalVehicle = new ReviewResultVb(rsb.getString("legalVehicle"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLegalVehicle(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLegalVehicle());
		lResult.add(lLegalVehicle);
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);		
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);		
		ReviewResultVb lRegionProvince = new ReviewResultVb(rsb.getString("regionProvince"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRegionProvince(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRegionProvince());
		lResult.add(lRegionProvince);		
		ReviewResultVb lBusinessGroup = new ReviewResultVb(rsb.getString("businessGroup"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBusinessGroup(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBusinessGroup());
		lResult.add(lBusinessGroup);		
		ReviewResultVb lProdutSuperGroup = new ReviewResultVb(rsb.getString("productSuperGroup"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductSuperGroup(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductSuperGroup());
		lResult.add(lProdutSuperGroup);		
		ReviewResultVb lOucAttribute = new ReviewResultVb(rsb.getString("oucAttr"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucAttribute(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucAttribute());
		lResult.add(lOucAttribute);		
		ReviewResultVb lSbuCode = new ReviewResultVb(rsb.getString("subuCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getSbuCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getSbuCode()));
		lResult.add(lSbuCode);
		ReviewResultVb lProductAttribute = new ReviewResultVb(rsb.getString("productAttribute"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute());
		lResult.add(lProductAttribute);		
		ReviewResultVb lAccountOfficer = new ReviewResultVb(rsb.getString("accountOfficer"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOfficer(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOfficer());
		lResult.add(lAccountOfficer);
		ReviewResultVb lGcidAccess = new ReviewResultVb(rsb.getString("gcidAccess"),"Y".equalsIgnoreCase(pendingCollection.get(0).getGcidAccess())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getGcidAccess())?"Yes":"No"));
		lResult.add(lGcidAccess);
		ReviewResultVb lAppAccess = new ReviewResultVb("Application Access",ValidationUtil.isValid(pendingCollection.get(0).getPrdAppAccess())?pendingCollection.get(0).getPrdAppAccess():"",
				(ValidationUtil.isValid(approvedCollection.get(0).getPrdAppAccess())?approvedCollection.get(0).getPrdAppAccess():""));
		lResult.add(lAppAccess);
		ReviewResultVb lUserStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getUserStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getUserStatus()));
		lResult.add(lUserStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb(rsb.getString("maker"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lDateLastModified = new ReviewResultVb(rsb.getString("dateLastModified"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb(rsb.getString("dateCreation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	public VisionUsersDao getVisionUsersDao() {
		return visionUsersDao;
	}
	public void setVisionUsersDao(VisionUsersDao visionUsersDao) {
		this.visionUsersDao = visionUsersDao;
	}
	@Override
	protected void setVerifReqDeleteType(VisionUsersVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("VISION_USERS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}	
	@Override
	protected void setAtNtValues(VisionUsersVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setUserStatusNt(1);
		vObject.setUserGroupAt(1);
		vObject.setUserProfileAt(2);
		vObject.setSbuCodeAt(3);
	}
	@Override
	protected AbstractDao<VisionUsersVb> getScreenDao() {
		return visionUsersDao;
	}
	@Override
	protected void doFormateData(VisionUsersVb vObject){
		if(!ValidationUtil.isValid(vObject.getLastActivityDate()))
			vObject.setLastActivityDate("01/01/1900");
		if(!ValidationUtil.isValid(vObject.getUserStatusDate()))
			vObject.setUserStatusDate("01/01/1900");
		if("-1".equalsIgnoreCase(vObject.getSbuCode()))
			vObject.setSbuCode("");
		if(!ValidationUtil.isValid(vObject.getGcidAccess()) || "-1".equalsIgnoreCase(vObject.getGcidAccess()))
			vObject.setGcidAccess("N");
		if(ValidationUtil.isValid(vObject.getUpdateRestriction()) && "N".equalsIgnoreCase(vObject.getUpdateRestriction())){
			vObject.setOucAttribute("");
			vObject.setAccountOfficer("");
			vObject.setProductAttribute("");
			vObject.setSbuCode("");
			vObject.setProductSuperGroup("");
			vObject.setBusinessGroup("");
			vObject.setRegionProvince("");
			vObject.setLeBook("");
			vObject.setCountry("");
			vObject.setLegalVehicle("");
		}
	}
	public ExceptionCode unlockUser(VisionUsersVb vObject){
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			int retVal = getVisionUsersDao().doUnlockUserAppr(vObject);
			if(retVal == Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setErrorMsg("User Unlocked Successfully");
				exceptionCode.setErrorSevr("S");
			}else{
				exceptionCode.setErrorMsg("User is not unlocked");
				exceptionCode.setErrorSevr("F");
			}
			return exceptionCode;
		}catch(Exception e){
			e.printStackTrace();
			exceptionCode.setErrorMsg(e.getMessage());
			exceptionCode.setErrorSevr("F");
			return exceptionCode;
		}
	}		
	public ExceptionCode getQueryResults(VisionUsersVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		Boolean pendFlag = true;
		List<VisionUsersVb> userAccesslst = new ArrayList<VisionUsersVb>();
		
		List<VisionUsersVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if (collTemp.size() == 0){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
			pendFlag = false;
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			if(!pendFlag) {
				userAccesslst = getVisionUsersDao().getQueryResultsAppAccess(vObject,Constants.STATUS_ZERO);
			}else {
				userAccesslst = getVisionUsersDao().getQueryResultsAppAccess(vObject,Constants.STATUS_DELETE);
			}
			if(userAccesslst != null && userAccesslst.size() > 0) {
				StringJoiner accessJoiner = new StringJoiner(",");
				userAccesslst.forEach(accessPend -> {
					accessJoiner.add(accessPend.getPrdAppAccess());
				});
				collTemp.get(0).setPrdAppAccess(accessJoiner.toString());
			}
			
			doSetDesctiptionsAfterQuery(((ArrayList<VisionUsersVb>)collTemp).get(0));
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			getScreenDao().fetchMakerVerifierNames(((ArrayList<VisionUsersVb>)collTemp).get(0));
			((ArrayList<VisionUsersVb>)collTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<VisionUsersVb>)collTemp).get(0).setStaticDelete(vObject.isStaticDelete());
			exceptionCode.setOtherInfo(((ArrayList<VisionUsersVb>)collTemp).get(0));
			return exceptionCode;
		}
	}
}
