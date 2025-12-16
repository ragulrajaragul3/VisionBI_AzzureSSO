package com.vision.wb;

import java.util.List;

import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.wb.AbstractDynaWorkerBean;

public abstract class AbstractDBPWorkerBean<E extends CommonVb> extends AbstractDynaWorkerBean<E> {
	@Override
	public ExceptionCode getQueryResults(E vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<E> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 48, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(collTemp);
			doSetDesctiptionsAfterQuery(vObject);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
}
