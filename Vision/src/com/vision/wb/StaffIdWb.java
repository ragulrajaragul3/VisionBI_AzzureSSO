package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.StaffIdDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.StaffIdVb;

public class StaffIdWb extends AbstractWorkerBean<StaffIdVb>{
	private StaffIdDao staffIdDao;
	public static Logger logger = Logger.getLogger(StaffIdWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(601); // Role Code 
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(602); // Vendor Code
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(151); // Attribute 1
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(152); // Attribute 2
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(153); // Attribute 3
			arrListLocal.add(collTemp);			
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("STAFF_ID");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<StaffIdVb> approvedCollection, List<StaffIdVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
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
        ReviewResultVb lStaffId = new ReviewResultVb(rsb.getString("staffId"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStaffId(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStaffId());
        lResult.add(lStaffId);
        ReviewResultVb lStaffName = new ReviewResultVb(rsb.getString("stafName"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStaffName(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStaffName());
        lResult.add(lStaffName);
        ReviewResultVb lDateOfEmployement = new ReviewResultVb(rsb.getString("dateOfEmployment"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateOfEmployment(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateOfEmployment());
        lResult.add(lDateOfEmployement);        
        ReviewResultVb lGradeCode = new ReviewResultVb(rsb.getString("gradeCode"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGradeCode(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGradeCode());
        lResult.add(lGradeCode);  
        ReviewResultVb lRoleCode = new ReviewResultVb(rsb.getString("roleCode"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getRoleCode()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getRoleCode()));
        lResult.add(lRoleCode); 
        ReviewResultVb lReportingLine = new ReviewResultVb(rsb.getString("reportingLine"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReportingLine(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReportingLine());
        lResult.add(lReportingLine);
        ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOUC"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
        lResult.add(lVisionOuc);
        ReviewResultVb lCostCenter = new ReviewResultVb(rsb.getString("costCenter"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCostCenter(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCostCenter());
        lResult.add(lCostCenter);
        ReviewResultVb lVendorCode = new ReviewResultVb(rsb.getString("vendorCode"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getVendorCode()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getVendorCode()));
        lResult.add(lVendorCode);
        ReviewResultVb lCbaUserId = new ReviewResultVb(rsb.getString("cbaUserId"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCbaUserId(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCbaUserId());
        lResult.add(lCbaUserId);        
        ReviewResultVb lStfAttribute1 = new ReviewResultVb(rsb.getString("StaffAttribute1"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getStfAttribute1()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getStfAttribute1()));
        lResult.add(lStfAttribute1);
        ReviewResultVb lStfAttribute2 = new ReviewResultVb(rsb.getString("StaffAttribute2"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),pendingCollection.get(0).getStfAttribute2()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),approvedCollection.get(0).getStfAttribute2()));
        lResult.add(lStfAttribute2);        
        ReviewResultVb lStfAttribute3 = new ReviewResultVb(rsb.getString("StaffAttribute3"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(6),pendingCollection.get(0).getStfAttribute3()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(6),approvedCollection.get(0).getStfAttribute3()));
        lResult.add(lStfAttribute3);        
        ReviewResultVb lStaffStatus = new ReviewResultVb(rsb.getString("StaffIdStatus"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getStfStatus()),
        		(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getStfStatus()));
        lResult.add(lStaffStatus);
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
	protected void setVerifReqDeleteType(StaffIdVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("STAFF_ID");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(StaffIdVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setStfStatusNt(1);
		vObject.setRoleCodeAt(601);
		vObject.setVendorCodeAt(602);
		vObject.setStfAttribute1At(151);
		vObject.setStfAttribute2At(152);
		vObject.setStfAttribute3At(153);
	}
	public StaffIdDao getStaffIdDao() {
		return staffIdDao;
	}
	public void setStaffIdDao(StaffIdDao staffIdDao) {
		this.staffIdDao = staffIdDao;
	}
	@Override
	protected AbstractDao<StaffIdVb> getScreenDao() {
		return staffIdDao;
	}
}
