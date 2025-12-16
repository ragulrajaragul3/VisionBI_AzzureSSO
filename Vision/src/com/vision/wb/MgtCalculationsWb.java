package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.MgtCalculationsDao;
import com.vision.vb.CommonVb;
import com.vision.vb.MgtCalculationsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class MgtCalculationsWb extends AbstractDynaWorkerBean<MgtCalculationsVb> {
	private MgtCalculationsDao mgtCalculationsDao;
	@Override
	protected AbstractDao<MgtCalculationsVb> getScreenDao() {
		return mgtCalculationsDao;
	}
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("MGT_CALCULATIONS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<MgtCalculationsVb> approvedCollection, List<MgtCalculationsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lMgtLineLevel = new ReviewResultVb("MGT Line Level",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineLevel() == -1?"":String.valueOf(pendingCollection.get(0).getMgtLineLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineLevel() == -1?"":String.valueOf(approvedCollection.get(0).getMgtLineLevel()));
		lResult.add(lMgtLineLevel);
		ReviewResultVb lMgtLine = new ReviewResultVb("MGT Line",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLine());
		lResult.add(lMgtLine);
		ReviewResultVb lMgtSequence = new ReviewResultVb("MGT Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineLevel() == -1?"":String.valueOf(pendingCollection.get(0).getMgtSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineLevel() == -1?"":String.valueOf(approvedCollection.get(0).getMgtSequence()));
		lResult.add(lMgtSequence);
		ReviewResultVb lMgtOperand = new ReviewResultVb("Operand",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOperand(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOperand());
		lResult.add(lMgtOperand);
		ReviewResultVb lMGTLineStart = new ReviewResultVb("MGT Line Start",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineStart());
		lResult.add(lMGTLineStart);
		ReviewResultVb lMGTLineEnd = new ReviewResultVb("MGT Line End",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineEnd());
		lResult.add(lMGTLineEnd);
		ReviewResultVb lMgtStatus = new ReviewResultVb("MGT Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getMgtCalcStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getMgtCalcStatus()));
		lResult.add(lMgtStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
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
	@Override
	protected void setAtNtValues(MgtCalculationsVb vObject) {
		vObject.setMgtCalcStatusNt(1);
		vObject.setRecordIndicatorNt(7);
	}

	public MgtCalculationsDao getMgtCalculationsDao() {
		return mgtCalculationsDao;
	}

	public void setMgtCalculationsDao(MgtCalculationsDao mgtCalculationsDao) {
		this.mgtCalculationsDao = mgtCalculationsDao;
	}

	@Override
	protected void setVerifReqDeleteType(MgtCalculationsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("MGT_CALCULATIONS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}
}

	