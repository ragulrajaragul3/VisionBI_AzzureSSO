/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.ScheduleReportDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.CommonVb;
import com.vision.vb.ScheduleReportVb;
import com.vision.vb.VcReportGenerationVb;

public class ScheduleReportWb extends AbstractWorkerBean<ScheduleReportVb>{
	
	private ScheduleReportDao scheduleReportDao;
	String strCurrentOperation ="";
	String strApproveOperation ="";
	String strErrorDesc = "";
	String serviceDesc = "";
	public static Logger logger = Logger.getLogger(ScheduleReportWb.class);
	
	public ExceptionCode getPageLoadValues(ScheduleReportVb vObject){
		ExceptionCode exceptionCode= null; 
		try{
			exceptionCode = getScheduleResults(vObject);
			exceptionCode.setResponse(SessionContextHolder.getContext().getUserEmailId());
			return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected void setVerifReqDeleteType(ScheduleReportVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("RS_SCHEDULE");
		vObject.setStaticDelete(true);
		vObject.setVerificationRequired(false);
	}
	
	@Override
	protected void setAtNtValues(ScheduleReportVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setRsScheduleStatusNt(1);
	}
	@Override
	protected AbstractDao<ScheduleReportVb> getScreenDao() {
		return scheduleReportDao;
	}

	public ScheduleReportDao getScheduleReportDao() {
		return scheduleReportDao;
	}

	public void setScheduleReportDao(ScheduleReportDao scheduleReportDao) {
		this.scheduleReportDao = scheduleReportDao;
	}
	public ExceptionCode getScheduleResults(ScheduleReportVb vObject){
		int intStatus = 0;
		setVerifReqDeleteType(vObject);
		List<ScheduleReportVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(collTemp.get(0));
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(collTemp.get(0));
			return exceptionCode;
		}
	}
	public void doSetDesctiptionsAfterQuery(VcReportGenerationVb vObject) {}
	public RuntimeCustomException buildRuntimeCustomException(ExceptionCode rObject){
		RuntimeCustomException lException = new RuntimeCustomException(rObject);
		return lException;
	}
	public ExceptionCode getResultObject(int intErrorId){
		if (intErrorId == Constants.WE_HAVE_ERROR_DESCRIPTION)
			return CommonUtils.getResultObject(serviceDesc, intErrorId, strCurrentOperation, strErrorDesc);
		else
			return CommonUtils.getResultObject(serviceDesc, intErrorId, strCurrentOperation, "");
	}
	public int getStatus(VcReportGenerationVb records){return records.getRsScheduleStatus();}

	public List<ScheduleReportVb> getSequenceList(ScheduleReportVb vObject){
		List<ScheduleReportVb> collTemp = getScheduleReportDao().getScheduleList(vObject);
		return collTemp;
		
	}
	public ExceptionCode getScheduleListValues(ScheduleReportVb vObject){
		ExceptionCode exceptionCode= null;
		ArrayList arrListLocal = new ArrayList();
		List colTempList =null;
		try{
			exceptionCode = getScheduleListResults(vObject);
			exceptionCode.setResponse(SessionContextHolder.getContext().getUserEmailId());
			exceptionCode.setRequest(getScheduleReportDao().getCountOfRsBurst(vObject.getReportId()));
			return exceptionCode;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getScheduleListResults(ScheduleReportVb vObject){
		int intStatus = 0;
		setVerifReqDeleteType(vObject);
		List<ScheduleReportVb> collTemp = getScheduleReportDao().getScheduleListQueryResults(vObject,intStatus);
		if(collTemp !=null && collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(collTemp.get(0));
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(collTemp.get(0));
			return exceptionCode;
		}
	}
	public  int  getburstCount(ScheduleReportVb vObject){
		int burstCnt=0;
		burstCnt =getScheduleReportDao().getCountOfRsBurst(vObject.getReportId());
		return burstCnt;
	}	
	public  int  getRsCount(ScheduleReportVb vObject){
		int rsScheduleCnt=0;
		rsScheduleCnt =getScheduleReportDao().getCountOofRsSchedule(vObject.getReportId(),(int) vObject.getUserId());
		return rsScheduleCnt;
	}

}