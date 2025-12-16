package com.vision.wb;

import java.util.List;
import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.CurrencyRatesDailyDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.CurrencyRatesDailyVb;

public class CurrencyRatesDailyWb extends AbstractDynaWorkerBean<CurrencyRatesDailyVb>{
	CurrencyRatesDailyDao currencyRatesDailyDao = null;
	public static Logger logger = Logger.getLogger(CurrencyRatesMonthlyWb.class);
	
	public CurrencyRatesDailyDao getCurrencyRatesDailyDao() {
		return currencyRatesDailyDao;
	}
	public void setCurrencyRatesDailyDao(CurrencyRatesDailyDao currencyRatesDailyDao) {
		this.currencyRatesDailyDao = currencyRatesDailyDao;
	}
	@Override
	protected AbstractDao<CurrencyRatesDailyVb> getScreenDao() {
		return currencyRatesDailyDao;
	}
	@Override
	protected void setAtNtValues(CurrencyRatesDailyVb object) {
		// TODO Auto-generated method stub
		
	}
	@Override
	protected void setVerifReqDeleteType(CurrencyRatesDailyVb object) {
		// TODO Auto-generated method stub
		object.setVerificationRequired(false);
	}
	public ExceptionCode getQueryResultsByCurrency(CurrencyRatesDailyVb dobj){
		List<CurrencyRatesDailyVb> collTemp = getCurrencyRatesDailyDao().getQueryResultsByCurrency(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(collTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
}
