package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.LeBookOffsetsDao;
import com.vision.vb.CommonVb;
import com.vision.vb.LeBookOffsetsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ReviewResultVb;

public class LeBookOffsetsWb extends AbstractDynaWorkerBean<LeBookOffsetsVb> {

	private LeBookOffsetsDao leBookOffsetsDao;
	
	@Override
	protected AbstractDao<LeBookOffsetsVb> getScreenDao() {
		return leBookOffsetsDao;
	}
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(32);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("LE_BOOK_OFFSETS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected void setAtNtValues(LeBookOffsetsVb leBookOffsetsVb) {
		leBookOffsetsVb.setVisionSbuAt(3);
		leBookOffsetsVb.setOffsetTypeNt(32);
		leBookOffsetsVb.setRecordTypeNt(22);
		leBookOffsetsVb.setLebOffsetStatusNt(1);
		leBookOffsetsVb.setRecordIndicatorNt(7);
	}

	@Override
	protected void setVerifReqDeleteType(LeBookOffsetsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("LE_BOOK");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<LeBookOffsetsVb> approvedCollection, List<LeBookOffsetsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb("Country",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb("LE Book",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lOffsetType = new ReviewResultVb("Offset Type",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getOffsetType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getOffsetType()));
		lResult.add(lOffsetType);
		ReviewResultVb lContractId = new ReviewResultVb("Contract Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getContractId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getContractId());
		lResult.add(lContractId);
		ReviewResultVb lCustomerId = new ReviewResultVb("Customer Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerId());
		lResult.add(lCustomerId);
		ReviewResultVb lBsGl = new ReviewResultVb("BS GL",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBsGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBsGl());
		lResult.add(lBsGl);
		ReviewResultVb lPlGl = new ReviewResultVb("PL GL",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlGl());
		lResult.add(lPlGl);
		ReviewResultVb lVisionOuc = new ReviewResultVb("Vision OUC",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);
		ReviewResultVb lVisionSbu = new ReviewResultVb("Vision SBU",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lVisionSbu);
		ReviewResultVb lAccountOfficer = new ReviewResultVb("Account Officer",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOfficer(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOfficer());
		lResult.add(lAccountOfficer);
		ReviewResultVb lOfficeAccount = new ReviewResultVb("Office Account",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOfficeAccount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOfficeAccount());
		lResult.add(lOfficeAccount);
		ReviewResultVb lRecordType = new ReviewResultVb("Record Type",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getRecordType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getRecordType()));
		lResult.add(lRecordType);
		ReviewResultVb lLeBStatus = new ReviewResultVb("LEB Offset Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getLebOffsetStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getLebOffsetStatus()));
		lResult.add(lLeBStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	public LeBookOffsetsDao getLeBookOffsetsDao() {
		return leBookOffsetsDao;
	}

	public void setLeBookOffsetsDao(LeBookOffsetsDao leBookOffsetsDao) {
		this.leBookOffsetsDao = leBookOffsetsDao;
	}

}
