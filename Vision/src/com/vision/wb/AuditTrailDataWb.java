package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.AuditTrailDataDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.AuditTrailDataVb;
import com.vision.vb.ReviewResultVb;

public class AuditTrailDataWb extends AbstractDynaWorkerBean<AuditTrailDataVb> {

	private AuditTrailDataDao auditTrailDataDao;
	@Override
	protected AbstractDao<AuditTrailDataVb> getScreenDao() {
		return auditTrailDataDao;
	}

	@Override
	protected void setAtNtValues(AuditTrailDataVb object) {

	}

	@Override
	protected void setVerifReqDeleteType(AuditTrailDataVb object) {
		object.setVerificationRequired(false);
		object.setStaticDelete(true);
	}

	public AuditTrailDataDao getAuditTrailDataDao() {
		return auditTrailDataDao;
	}

	public void setAuditTrailDataDao(AuditTrailDataDao auditTrailDataDao) {
		this.auditTrailDataDao = auditTrailDataDao;
	}
	public ExceptionCode getAuditTrailData(AuditTrailDataVb pAuditTrailDataVb){
		ExceptionCode exceptionCode = null;
		List<AuditTrailDataVb> lAuditTrails = getScreenDao().getQueryResultsForReview(pAuditTrailDataVb, 0);
		if(lAuditTrails == null || lAuditTrails.isEmpty()){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 46, "Query", "");
			exceptionCode.setOtherInfo(pAuditTrailDataVb);
			return exceptionCode;
		}
		AuditTrailDataVb lAuditTrailData = lAuditTrails.get(0);
		String[] tableColumns = lAuditTrailData.getTablecolumns().split("!\\|#");
		String[] newAudits = lAuditTrailData.getAuditDataNew().split("!\\|#");
		String[] oldAutits = lAuditTrailData.getAuditDataOld().split("!\\|#");
		ArrayList<ReviewResultVb> lResults = new ArrayList<ReviewResultVb>();
		for(int loopCount=0;loopCount < tableColumns.length; loopCount++){
			String newAuditData = null;
			String oldAuditData = null;
			if(loopCount < newAudits.length){
				newAuditData = newAudits[loopCount];
			}
			if(newAuditData == null || newAuditData.isEmpty() || "NULL".equalsIgnoreCase(newAuditData)){
				newAuditData = "";
			}
			if(loopCount < oldAutits.length){
				oldAuditData = oldAutits[loopCount];
			}
			if(oldAuditData == null || oldAuditData.isEmpty() || "NULL".equalsIgnoreCase(oldAuditData)){
				oldAuditData = "";
			}
			ReviewResultVb lReviewVb = new ReviewResultVb(tableColumns[loopCount],newAuditData,oldAuditData);
			lResults.add(lReviewVb);
		}
		exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 1, "Query", "");
		exceptionCode.setOtherInfo(pAuditTrailDataVb);
		exceptionCode.setResponse(lResults);
		return exceptionCode;
	}
	@Override
	public ExceptionCode getQueryResults(AuditTrailDataVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<AuditTrailDataVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(collTemp);
			doSetDesctiptionsAfterQuery(vObject);
			doSetSerialNo(collTemp,vObject);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 1, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	
	private void doSetSerialNo(List<AuditTrailDataVb> vObjectList, AuditTrailDataVb vObjectRequest) {
		if(vObjectList == null || vObjectList.isEmpty()){return;}
		for(int loopCount=0;loopCount < vObjectList.size(); loopCount++){
			AuditTrailDataVb vObject = vObjectList.get(loopCount);
			vObject.setSerialNo(String.valueOf(loopCount+1+((vObjectRequest.getCurrentPage()-1)*vObjectRequest.getMaxRecords())));
		}
	}
}
