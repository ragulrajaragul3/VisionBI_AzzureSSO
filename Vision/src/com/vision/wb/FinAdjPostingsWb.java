package com.vision.wb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.StringTokenizer;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.CurrenciesDao;
import com.vision.dao.FinAdjPostingsDao;
import com.vision.dao.FinMthBalancesDao;
import com.vision.dao.GLCodesDao;
import com.vision.dao.LeBookDao;
import com.vision.dao.PeriodControlsDao;
import com.vision.dao.PoolRatesDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.CurrenciesVb;
import com.vision.vb.FinAdjHeadersVb;
import com.vision.vb.FinAdjPostingsVb;
import com.vision.vb.FinMthBalancesVb;
import com.vision.vb.FinMthMappingsVb;
import com.vision.vb.GLCodesVb;
import com.vision.vb.LeBookVb;
import com.vision.vb.PeriodControlsVb;
import com.vision.vb.PoolRatesVb;

public class FinAdjPostingsWb extends AbstractWorkerBean<FinAdjPostingsVb>{
	private FinAdjPostingsDao finAdjPostingsDao;
	private FinMthBalancesDao finMthBalancesDao;
	private PeriodControlsDao periodControlsDao;
	
	private PoolRatesDao poolRatesDao;
	private CurrenciesDao currenciesDao;
	private GLCodesDao glCodesDao;
	private LeBookDao leBookDao;
	public ArrayList getPageLoadValues(FinAdjPostingsVb vObject){
		String offsetRecordTypes = "";
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			offsetRecordTypes = getCommonDao().findVisionVariableValue("OFFSET_RECORD_TYPES");
			arrListLocal.add(offsetRecordTypes);
			LeBookVb leBookVb = setPLGLStartAndEnd(vObject);
			arrListLocal.add(leBookVb);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	private LeBookVb setPLGLStartAndEnd(FinAdjPostingsVb vObject){
		LeBookVb lLeBookVb = new LeBookVb();
		try{
			lLeBookVb.setCountry(vObject.getCountry());
			lLeBookVb.setLeBook(vObject.getLeBook());
			lLeBookVb.setVerificationRequired(false);
			ArrayList<LeBookVb> collTemp = (ArrayList<LeBookVb>) getLeBookDao().getQueryResults(lLeBookVb,0);
			if(collTemp != null && !collTemp.isEmpty()){
				return collTemp.get(0);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return lLeBookVb;
	}	
	public ArrayList getPeriodControlData(String yearMonth){
		String strReportingDate = "";
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			PeriodControlsVb lPeControlsVb = new PeriodControlsVb();
			lPeControlsVb.setYear(Integer.parseInt(yearMonth.substring(0, 4)));
			lPeControlsVb.setMonth(Integer.parseInt(yearMonth.substring(4, 6)));
			ArrayList<PeriodControlsVb> collTemp = (ArrayList<PeriodControlsVb>) getPeriodControlsDao().getQueryResults(lPeControlsVb, 0);
			if(collTemp != null && !collTemp.isEmpty()){
				strReportingDate = collTemp.get(0).getReportingDate();
				if(strReportingDate != null && !"".equalsIgnoreCase(strReportingDate)){
					arrListLocal.add(strReportingDate);
				}
				arrListLocal.add(collTemp.get(0).getNoOfDays());
				arrListLocal.add(getPeriodControlsDao().getNoOfDaysInYear(lPeControlsVb.getYear()));
			}
			return arrListLocal;
		}catch(Exception e){
			e.printStackTrace();
		}
		return arrListLocal;
	}	
	@Override
	protected AbstractDao<FinAdjPostingsVb> getScreenDao() {
		return finAdjPostingsDao;
	}

	@Override
	protected void setVerifReqDeleteType(FinAdjPostingsVb object) {
		object.setVerificationRequired(false);
		object.setStaticDelete(false);
	}

	public FinAdjPostingsDao getFinAdjPostingsDao() {
		return finAdjPostingsDao;
	}

	public void setFinAdjPostingsDao(FinAdjPostingsDao finAdjPostingsDao) {
		this.finAdjPostingsDao = finAdjPostingsDao;
	}

	public ExceptionCode getQueryResults(FinAdjPostingsVb vObject,String offsetRecordType,String strMapExist){
		setVerifReqDeleteType(vObject);
		ExceptionCode exceptionCode = null;
		vObject.setVerificationRequired(false);
		vObject.setMaxRecords(25);
		List<FinMthBalancesVb> vObjTempList = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		FinMthBalancesVb objFinMthBalanceVb = getFinMthBalance(vObject);
		ArrayList<Integer> lstCheckedFms = getCheckedSequenceFms(offsetRecordType);
		if (strMapExist != null && strMapExist.equals("YES")){
			FinMthMappingsVb vObjectMapp = vObject.getFinMthMappings();
			FinMthBalancesVb vObjectBalances = vObject.getFinMthBalances();
			/*vObjectBalances.setTotalRows(vObject.getTotalRows());
			vObjectMapp.setCurrentPage(vObject.getCurrentPage());
			vObjectMapp.setMaxRecords(vObject.getMaxRecords());*/
			vObjectBalances.setVerificationRequired(false);
			vObjTempList = getFinMthBalancesDao().getBalancesMappingsResults(vObject, vObjectMapp,vObjectBalances, offsetRecordType);
			if(vObjTempList.size() == 0 ){
				exceptionCode = CommonUtils.getResultObject("Fin Adj Posting Search", 41, "Query", "");
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}else if (vObjTempList != null && vObjTempList.size() > 0){
				vObject.setTotalRows(vObjectBalances.getTotalRows());
				vObject.setTotalRows(vObjectBalances.getTotalRows());
				vObject.setMaxRecords(vObjectBalances.getMaxRecords());
				ArrayList arrFinMthBalance  = (ArrayList)vObjTempList;
				exceptionCode = CommonUtils.getResultObject("Fin Adj Posting Search", Constants.SUCCESSFUL_OPERATION, "Query", "");
				// Changing the FinMthBalance Vb as FinAdjPostings Vb Objects
				for (int Ctr=0; Ctr < vObjTempList.size(); Ctr++){
					objFinMthBalanceVb = (FinMthBalancesVb)arrFinMthBalance.get(Ctr);
					FinAdjPostingsVb lPosting = getFinAdjPostings(objFinMthBalanceVb);
					if(lstCheckedFms.contains(lPosting.getSequenceFm())){
						lPosting.setChecked(true);
					}
					arrListLocal.add(lPosting);
				}//Balance for loop
			} //if collTempMap null check
		}else{ //if strMapExist check
			logger.info("No Mapping fields included in search");
			FinMthBalancesVb vObjectBalances = vObject.getFinMthBalances();
			// Selecting Only Balance records for Search
			/*vObjectBalances.setTotalRows(vObject.getTotalRows());
			vObjectBalances.setCurrentPage(vObject.getCurrentPage());
			vObjectBalances.setMaxRecords(vObject.getMaxRecords());*/
			vObjTempList = getFinMthBalancesDao().getBalancesResults(vObject, vObjectBalances, offsetRecordType);
			exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("FinAdjDetails"), Constants.SUCCESSFUL_OPERATION, "Query", "");
			if(vObjTempList.size() == 0 ){
				exceptionCode = CommonUtils.getResultObject("Fin Adj Posting Search", 41, "Query", "");
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}else if (vObjTempList != null && vObjTempList.size() > 0){
				vObject.setTotalRows(vObjectBalances.getTotalRows());
				vObject.setMaxRecords(vObjectBalances.getMaxRecords());
				vObject.setTotalRows(vObjectBalances.getTotalRows());
				for (int Ctr=0; Ctr < vObjTempList.size(); Ctr++){
					objFinMthBalanceVb = (FinMthBalancesVb)vObjTempList.get(Ctr);
					FinAdjPostingsVb lPosting = getFinAdjPostings(objFinMthBalanceVb);
					if(lstCheckedFms.contains(lPosting.getSequenceFm())){
						lPosting.setChecked(true);
					}
					arrListLocal.add(lPosting);
				}
			}
		}if (vObject.getTotalRows() > Constants.FINANCIAL_FETCH_SIZE){
			logger.info("Search returns more than " + Constants.FINANCIAL_FETCH_SIZE + " records. So, Returns error message to screen");
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("Morethan500recordswerefoundPleasenarrowyoursearch"));
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			// Select Posting Records
			ArrayList arrSeqeuenceFM = new ArrayList();
			for (int Ctr=0; Ctr < arrListLocal.size(); Ctr++){
				FinAdjPostingsVb vObjectBal = (FinAdjPostingsVb)arrListLocal.get(Ctr);
				arrSeqeuenceFM.add(new Long(vObjectBal.getSequenceFm()));
			}
			Collection collTempPost = getFinAdjPostingsDao().getPostingsResultsForSequenceFM(vObject, arrSeqeuenceFM);

			// Compare the Balance records with Posting records

			if (collTempPost != null && collTempPost.size() > 0){
				ArrayList arrFinAdjPostings = new ArrayList();

				arrFinAdjPostings = (ArrayList)collTempPost;

				for (int Ctr=0; Ctr < arrFinAdjPostings.size(); Ctr++){
					FinAdjPostingsVb objPostingsVb = (FinAdjPostingsVb)arrFinAdjPostings.get(Ctr);

					for (int Ctr1=0; Ctr1 < arrListLocal.size(); Ctr1++){
						FinAdjPostingsVb vObjectBal = (FinAdjPostingsVb)arrListLocal.get(Ctr1);

						if (vObjectBal.getCountry().equalsIgnoreCase(objPostingsVb.getCountry()) == true &&
						vObjectBal.getLeBook().equalsIgnoreCase(objPostingsVb.getLeBook()) == true &&
						vObjectBal.getYearMonth().equalsIgnoreCase(objPostingsVb.getYearMonth()) == true &&
						vObjectBal.getSequenceFm().equalsIgnoreCase(objPostingsVb.getSequenceFm()) == true ){
							((FinAdjPostingsVb)arrListLocal.get(Ctr1)).setPendExistsForSeqFm(true);//Indicator for Posting Entry
							break;
						}
					}//Balance for loop

				}//Postings for loop

			} //if collTempPost null check

		}
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(arrListLocal);
		return exceptionCode;
	}
	public ExceptionCode getQueryRetrieveResults(FinAdjPostingsVb vObject,String offsetRecordType){
		setVerifReqDeleteType(vObject);
		vObject.setMaxRecords(20);
		ExceptionCode exceptionCode = null;
		List<FinAdjPostingsVb> collTemp = getFinAdjPostingsDao().getRetriveQueryResults(vObject);
		if(collTemp.size() == 0 ){
			exceptionCode = CommonUtils.getResultObject("Fin Adj Posting Retrieve", 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}if (vObject.getTotalRows() > Constants.FINANCIAL_FETCH_SIZE){
			logger.info("Search returns more than " + Constants.FINANCIAL_FETCH_SIZE + " records. So, Returns error message to screen");
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("Morethan500recordswerefoundPleasenarrowyoursearch"));
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
		}
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(collTemp);
		return exceptionCode;
	}	
	public ExceptionCode getSearchPostings(FinAdjPostingsVb vObject,String sequenceFm,String moveStr){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ExceptionCode exceptionCode = null;
		setVerifReqDeleteType(vObject);
		Collection collTemp = null;
		FinMthBalancesVb vObjBalancesVb;
		if("main".equalsIgnoreCase(moveStr)){
			if(sequenceFm.isEmpty() || "UNCHECKED".equalsIgnoreCase(sequenceFm)){
				//Only one record selected no pagenation.
				vObject.setMaxRecords(1);
				vObject.setTotalRows(1);
				vObject.setCurrentPage(1);
				vObject.setMinRecords(1);
			}else{
				//Tokens found .. Check current record index and display.
				StringTokenizer tokSequenceFms = new StringTokenizer(sequenceFm, "|");
				vObject.setTotalRows(tokSequenceFms.countTokens());
				int currentTokenIdx = 1;
				while (tokSequenceFms.hasMoreTokens()){
					String strToken = tokSequenceFms.nextToken();
					if(vObject.getSequenceFm().equalsIgnoreCase(strToken)){
						break;
					}
					currentTokenIdx++;
				}
				vObject.setCurrentPage(currentTokenIdx);
				vObject.setMinRecords(currentTokenIdx);
				vObject.setMaxRecords(currentTokenIdx);
			}
		}
		pagenationForSearchSubmit(vObject, sequenceFm, moveStr);
		if (!"".equalsIgnoreCase(vObject.getSequenceFm()) && !"0".equalsIgnoreCase(vObject.getSequenceFm()))
	   	{
	   		DeepCopy<FinAdjPostingsVb> deepCopy = new DeepCopy<FinAdjPostingsVb>();
			FinAdjPostingsVb lTempVb = deepCopy.copy(vObject);
			vObjBalancesVb = vObject.getFinMthBalances();
			lTempVb.setMaxRecords(20);
			lTempVb.setMinRecords(1);
			collTemp = getFinMthBalancesDao().getBalancesResults(lTempVb,vObjBalancesVb,"");
	   	}else{
	   		logger.info("Original Records is not selected bcaz Sequence FM = " + vObject.getSequenceFm());
	   		collTemp = null;
	   	}
		if (collTemp != null && collTemp.size() > 0){
	   		logger.info("Original Balance Records Count " + collTemp.size());
	   		vObjBalancesVb = (FinMthBalancesVb)((ArrayList)collTemp).get(0);
	   		arrListLocal.add(getFinAdjPostings(vObjBalancesVb)); // OriginalBalanceVb
		}else{
			arrListLocal.add(new FinAdjPostingsVb()); // OriginalBalanceVb
	   	}
		if (!"".equalsIgnoreCase(vObject.getSequenceFm()) && !"0".equalsIgnoreCase(vObject.getSequenceFm())){
	   		collTemp = getFinAdjPostingsDao().getSumOfPendingBalancesForSeqFm(vObject);
	   	}else{
	   		logger.info("Pending Records is not selected bcaz Sequence FM = " + vObject.getSequenceFm());
	   		collTemp = null;
	   	}
		if (collTemp != null && collTemp.size() != 0){
	   		logger.info("Pending Adjustment Records Count " + collTemp.size());
	   		arrListLocal.add((FinAdjPostingsVb)((ArrayList)collTemp).get(0)); // PendingAdjustmentVb
	   	}else{
	   		arrListLocal.add(getFinAdjPostings(new FinAdjPostingsVb()));// PendingAdjustmentVb
	   	}
	   	collTemp = getFinAdjPostingsDao().getPostingsResultsForSequenceFM(vObject, vObject.getSequenceFm());
	   	exceptionCode = CommonUtils.getResultObject("Fin Adj Postings Search ", Constants.SUCCESSFUL_OPERATION, "Query", "");
		String requestedSequenceFa= "";
		String requestedAdjId ="";
		if (collTemp != null && collTemp.size() != 0)
		{
	   		logger.info("Adjustment Records  Count " + collTemp.size());
	   		requestedSequenceFa = ((FinAdjPostingsVb)((ArrayList)collTemp).get(0)).getSequenceFa() +"";
	   		requestedAdjId = ((FinAdjPostingsVb)((ArrayList)collTemp).get(0)).getAdjId() +"";
	   		getScreenDao().fetchMakerVerifierNames(((FinAdjPostingsVb)((ArrayList)collTemp).get(0)));
	   		arrListLocal.add(getFinAdjPostings((FinAdjPostingsVb)((ArrayList)collTemp).get(0))); //AdjustmentPostingVb 
	   	}else{
	   		FinAdjPostingsVb lTempPosting = new FinAdjPostingsVb();
	   		lTempPosting.setCountry(vObject.getCountry());
   			lTempPosting.setLeBook(vObject.getLeBook());
   			lTempPosting.setYearMonth(vObject.getYearMonth());
   			lTempPosting.setAdjReference(vObject.getAdjReference());
   			lTempPosting.setAdjSource(vObject.getAdjSource());
   			lTempPosting.setAdjId(vObject.getAdjId());	   		
   			if (!"".equalsIgnoreCase(vObject.getSequenceFm()) && !"0".equalsIgnoreCase(vObject.getSequenceFm())){
	   			lTempPosting.setSequenceFm(vObject.getSequenceFm());
	   		}
	   		arrListLocal.add(getFinAdjPostings(lTempPosting)); // AdjustmentPostingVb
	   	}
		String htxtCompleteSequenceFm = "";
		htxtCompleteSequenceFm = removeToken(sequenceFm, vObject.getSequenceFa()+"");
		if(htxtCompleteSequenceFm != null && !htxtCompleteSequenceFm.isEmpty() ){
			if("UNCHECKED".equalsIgnoreCase(htxtCompleteSequenceFm)){
				htxtCompleteSequenceFm = vObject.getSequenceFm() +"";
			}
			String sequenceFms = htxtCompleteSequenceFm.replace('|', ',');
			if(sequenceFms.lastIndexOf(",") == htxtCompleteSequenceFm.length()-1){
				sequenceFms = sequenceFms.substring(0,sequenceFms.length()-1);
			}
			if(sequenceFms.split(",").length > 1){
				//For Apply ALL Get All the fields modified for the List of FMS
				vObject.setVerificationRequired(false);
				 collTemp= getFinAdjPostingsDao().getPendingPostingForFms(vObject,sequenceFms,"","");
				 FinAdjPostingsVb vObjPendingPostData = null;
				 if(collTemp!=null && !collTemp.isEmpty())
					 vObjPendingPostData = ((FinAdjPostingsVb)((ArrayList)collTemp).get(0));
				if(vObjPendingPostData == null){
					//Enable Apply All if no pending data exists
					vObject.setEnableApplyAll(true);
					arrListLocal.add(getFinAdjPostings(new FinAdjPostingsVb())); // PendingPostingData
				}else if(vObjPendingPostData != null 
						&& !("".equalsIgnoreCase(vObjPendingPostData.getAvgBalanceCrLcy()) && "0".equalsIgnoreCase(vObjPendingPostData.getAvgBalanceCrLcy()))
						&& !("".equalsIgnoreCase(vObjPendingPostData.getAvgBalanceDrLcy()) && "0".equalsIgnoreCase(vObjPendingPostData.getAvgBalanceDrLcy()))
						&& !("".equalsIgnoreCase(vObjPendingPostData.getCorresPoolCrLcy()) && "0".equalsIgnoreCase(vObjPendingPostData.getCorresPoolCrLcy()))
						&& !("".equalsIgnoreCase(vObjPendingPostData.getCorresPoolDrLcy()) && "0".equalsIgnoreCase(vObjPendingPostData.getCorresPoolDrLcy()))
						&& !("".equalsIgnoreCase(vObjPendingPostData.getEopBalanceFcy()) && "0".equalsIgnoreCase(vObjPendingPostData.getEopBalanceFcy()))
						&& !("".equalsIgnoreCase(vObjPendingPostData.getEopBalanceLcy()) && "0".equalsIgnoreCase(vObjPendingPostData.getEopBalanceLcy()))
						&& !("".equalsIgnoreCase(vObjPendingPostData.getFloatingPoolCrLcy()) && "0".equalsIgnoreCase(vObjPendingPostData.getFloatingPoolCrLcy()))
						&& !("".equalsIgnoreCase(vObjPendingPostData.getFloatingPoolDrLcy()) && "0".equalsIgnoreCase(vObjPendingPostData.getFloatingPoolDrLcy()))
						&& !("".equalsIgnoreCase(vObjPendingPostData.getProfitLossLcy()) && "0".equalsIgnoreCase(vObjPendingPostData.getProfitLossLcy()))){
					vObject.setEnableApplyAll(true);
					arrListLocal.add(getFinAdjPostings(vObjPendingPostData)); // PendingPostingData
				}else if(vObjPendingPostData != null){
					arrListLocal.add(getFinAdjPostings(vObjPendingPostData)); // PendingPostingData
				}
			}else{
				arrListLocal.add(getFinAdjPostings(new FinAdjPostingsVb())); // PendingPostingData
			}
			//For Single Record Update.
			collTemp= getFinAdjPostingsDao().getPendingPostingForFms(vObject,vObject.getSequenceFm()+"",requestedSequenceFa,requestedAdjId);
			FinAdjPostingsVb vObjPendingPostData = null;
			if(collTemp!=null && !collTemp.isEmpty())
				vObjPendingPostData = ((FinAdjPostingsVb)((ArrayList)collTemp).get(0));
			if(vObjPendingPostData != null){
				arrListLocal.add(getFinAdjPostings(vObjPendingPostData)); // CurrPendingPostingData
			}else{
				arrListLocal.add(getFinAdjPostings(new FinAdjPostingsVb())); // CurrPendingPostingData
			}
		}
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(arrListLocal);
		return exceptionCode;
	}
	public ExceptionCode getRetrievePostings(FinAdjPostingsVb vObject,String sequenceFm,String moveStr){
		Collection collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ExceptionCode exceptionCode = null;
	   	setVerifReqDeleteType(vObject);
		if("main".equalsIgnoreCase(moveStr)){
			if(sequenceFm.isEmpty() || "UNCHECKED".equalsIgnoreCase(sequenceFm)){
				//Only one record selected no pagenation.
				vObject.setMaxRecords(1);
				vObject.setTotalRows(1);
				vObject.setCurrentPage(1);
				vObject.setMinRecords(1);
			}else{
				//Tokens found .. Check current record index and display.
				StringTokenizer tokSequenceFms = new StringTokenizer(sequenceFm, "|");
				vObject.setTotalRows(tokSequenceFms.countTokens());
				int currentTokenIdx = 1;
				while (tokSequenceFms.hasMoreTokens()){
					String strToken = tokSequenceFms.nextToken();
					if(vObject.getSequenceFa().equalsIgnoreCase(strToken)){
						break;
					}
					currentTokenIdx++;
				}
				vObject.setCurrentPage(currentTokenIdx);
				vObject.setMinRecords(currentTokenIdx);
				vObject.setMaxRecords(currentTokenIdx);
			}
		}	   	
		pagenationForRetrieveSubmit(vObject, sequenceFm, moveStr);
	 	FinAdjPostingsVb lTempPosting = new FinAdjPostingsVb();
	   	lTempPosting.setCountry(vObject.getCountry());
	   	lTempPosting.setLeBook(vObject.getLeBook());
	   	lTempPosting.setYearMonth(vObject.getYearMonth());
	   	lTempPosting.setAdjReference(vObject.getAdjReference());
	   	lTempPosting.setAdjSource(vObject.getAdjSource());
	   	lTempPosting.setAdjId(vObject.getAdjId());
	   	lTempPosting.setSequenceFa(vObject.getSequenceFa());
	   	lTempPosting.setVerificationRequired(false);
	   	collTemp = getFinAdjPostingsDao().getQueryPopupResults(lTempPosting);
	   	exceptionCode = CommonUtils.getResultObject("Fin Adj Postings Retrieve ", Constants.SUCCESSFUL_OPERATION, "Query", "");
		if (collTemp != null && collTemp.size() != 0)
		{
	   		logger.info("Adjustment Records Count " + collTemp.size());
	   		getScreenDao().fetchMakerVerifierNames(((FinAdjPostingsVb)((ArrayList)collTemp).get(0)));
	   		arrListLocal.add((FinAdjPostingsVb)((ArrayList)collTemp).get(0)); //AdjustmentPostingVb 
			lTempPosting =  (FinAdjPostingsVb)((ArrayList)collTemp).get(0);
	   		if(!"".equalsIgnoreCase(lTempPosting.getSequenceFm())){
	   			vObject.setSequenceFm(lTempPosting.getSequenceFm());
	   		}
	   	}else{
	   		arrListLocal.add(getFinAdjPostings(new FinAdjPostingsVb())); // AdjustmentPostingVb	   		
	   	}
		// Select Balance Records
	   	logger.info("Selecting Original Balance Records for the Sequence FM " + vObject.getSequenceFm());

		FinMthBalancesVb objFinMthBalanceVb = null;
		if (!"".equalsIgnoreCase(vObject.getSequenceFm()) && !"0".equalsIgnoreCase(vObject.getSequenceFm()))
	   	{
			FinAdjPostingsVb lTempVb = vObject;
			FinMthBalancesVb balancesVb = new FinMthBalancesVb();
			balancesVb.setMaxRecords(20);
			balancesVb.setMinRecords(1);
			collTemp = getFinMthBalancesDao().getBalancesResults(lTempVb,balancesVb,"");
	   	}
	   	else
	   	{
	   		logger.info("Original Records is not selected bcaz Sequence FM = " + vObject.getSequenceFm());
	   		collTemp = null;
	   	}
		// Changing the FinMthBalance Vb as FinAdjPostings Vb Objects
		if (collTemp != null && collTemp.size() > 0)
		{
	   		logger.info("Original Balance Records Count " + collTemp.size());
			objFinMthBalanceVb = (FinMthBalancesVb)((ArrayList)collTemp).get(0);
			arrListLocal.add(getFinAdjPostings(objFinMthBalanceVb)); // OriginalBalanceVb
		}
	   	else
	   	{
	   		arrListLocal.add(getFinAdjPostings(new FinAdjPostingsVb())); // OriginalBalanceVb
	   	}
		// Select Postings Records
	   	logger.info("Selecting Pending Records for the Sequence FM " + vObject.getSequenceFm());
	   	if (!"".equalsIgnoreCase(vObject.getSequenceFm()) && !"0".equalsIgnoreCase(vObject.getSequenceFm())){
	   		collTemp = getFinAdjPostingsDao().getSumOfPendingBalancesForSeqFm(vObject);
	   	}else{
	   		logger.info("Pending Records is not selected bcaz Sequence FM = " + vObject.getSequenceFm());
	   		collTemp = null;
	   	}

		if (collTemp != null && collTemp.size() != 0){
	   		logger.info("Pending Adjustment Records Count " + collTemp.size());
	   		arrListLocal.add((FinAdjPostingsVb)((ArrayList)collTemp).get(0)); //PendingAdjustmentVb
	   	}else{
	   		arrListLocal.add(getFinAdjPostings(new FinAdjPostingsVb())); // PendingAdjustmentVb
	   	}
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(arrListLocal);
		return exceptionCode;
	}	
	
	private String removeToken(String htxtCompleteSequenceFm, String strCurSequencefm){
		StringTokenizer tokSequencefm = new StringTokenizer(htxtCompleteSequenceFm, "|");
		String strNewToken = "";
	   	String strToken="";
	   	
	   	
	   	while (tokSequencefm.hasMoreTokens())
	   	{
	   		strToken = tokSequencefm.nextToken();
	   		if (strToken.equals(strCurSequencefm) != true){
	   			strNewToken = strNewToken + strToken+ "|";
	   		}
	   	
	   	}
	   	return strNewToken;
	}	
	private ArrayList<Integer> getCheckedSequenceFms(String searchSeqFM){
		ArrayList<Integer> listChkdFms = new ArrayList<Integer>();
		String htxtCompleteSequenceFm = "";
		if(searchSeqFM != null && searchSeqFM !=""){
			return listChkdFms;
		}else{
			StringTokenizer tokSequenceFms = new StringTokenizer(htxtCompleteSequenceFm, "|");
			while (tokSequenceFms.hasMoreTokens()){
				String strToken = tokSequenceFms.nextToken();
				listChkdFms.add(Integer.parseInt(strToken));
			}
			return listChkdFms;
		}
	}	
	private FinAdjPostingsVb getFinAdjPostings(FinMthBalancesVb vObj)
	{
		
		FinAdjPostingsVb vObjFinAdjPostings = new FinAdjPostingsVb();
		vObjFinAdjPostings.setCountry(vObj.getCountry());
		vObjFinAdjPostings.setLeBook(vObj.getLeBook());
		vObjFinAdjPostings.setYearMonth(vObj.getYearMonth());
		vObjFinAdjPostings.setSequenceFm(vObj.getSequenceFm());
		vObjFinAdjPostings.setCustomerId(vObj.getCustomerId());
		vObjFinAdjPostings.setCustomerIdMgt(vObj.getCustomerIdMgt());
		vObjFinAdjPostings.setGlEnrichId(vObj.getGlEnrichId());
		vObjFinAdjPostings.setContractId(vObj.getContractId());
		vObjFinAdjPostings.setBsGl(vObj.getBsGl());
		vObjFinAdjPostings.setPlGl(vObj.getPlGl());
		vObjFinAdjPostings.setVisionOuc(vObj.getVisionOuc());
		vObjFinAdjPostings.setCurrency(vObj.getCurrency());
		vObjFinAdjPostings.setMisCurrency(vObj.getMisCurrency());
		vObjFinAdjPostings.setAccrualStatus(vObj.getAccrualStatus());
		vObjFinAdjPostings.setCreditLine(vObj.getCreditLine());
		vObjFinAdjPostings.setCostCenter(vObj.getCostCenter());
		vObjFinAdjPostings.setPoolCode(vObj.getPoolCode());
		vObjFinAdjPostings.setSourceIdNt(vObj.getSourceIdNt());
		vObjFinAdjPostings.setSourceId(vObj.getSourceId());
		vObjFinAdjPostings.setVisionSbu(vObj.getVisionSbu());
		vObjFinAdjPostings.setVisionSbuAt(vObj.getVisionSbuAt());
		vObjFinAdjPostings.setRecordTypeNt(vObj.getRecordTypeNt());
		vObjFinAdjPostings.setRecordType(vObj.getRecordType());
		vObjFinAdjPostings.setOriginalOuc(vObj.getOriginalOuc());
		vObjFinAdjPostings.setAccountOfficer(vObj.getAccountOfficer());
		vObjFinAdjPostings.setOfficeAccount(vObj.getOfficeAccount());
		vObjFinAdjPostings.setFinancialAttribute1(vObj.getFinancialAttribute1());
		vObjFinAdjPostings.setFinancialAttribute2(vObj.getFinancialAttribute2());
		vObjFinAdjPostings.setFinancialAttribute3(vObj.getFinancialAttribute3());
		vObjFinAdjPostings.setAccrualStatusNt(vObj.getAccrualStatusNt());
		vObjFinAdjPostings.setProfitLossLcy(vObj.getProfitLossLcy());
		vObjFinAdjPostings.setEopBalanceFcy(vObj.getEopBalanceFcy());
		vObjFinAdjPostings.setEopBalanceLcy(vObj.getEopBalanceLcy());
		vObjFinAdjPostings.setAvgBalanceDrLcy(vObj.getAvgBalanceDrLcy());
		vObjFinAdjPostings.setAvgBalanceCrLcy(vObj.getAvgBalanceCrLcy());
		vObjFinAdjPostings.setFloatingPoolDrLcy(vObj.getFloatingPoolDrLcy());
		vObjFinAdjPostings.setFloatingPoolCrLcy(vObj.getFloatingPoolCrLcy());
		vObjFinAdjPostings.setCorresPoolDrLcy(vObj.getCorresPoolDrLcy());
		vObjFinAdjPostings.setCorresPoolCrLcy(vObj.getCorresPoolCrLcy());
		vObjFinAdjPostings.setReserveAssetCostLcy((vObj.getReserveAssetCostLcy()));
		vObjFinAdjPostings.setDateCreation(vObj.getDateCreation());
		vObjFinAdjPostings.setMaker(vObj.getMaker());
		return vObjFinAdjPostings;
	}
	private FinAdjPostingsVb getFinAdjPostings(FinAdjPostingsVb vObj)
	{
		
		FinAdjPostingsVb vObjFinAdjPostings = new FinAdjPostingsVb();
		vObjFinAdjPostings.setCountry(vObj.getCountry());
		vObjFinAdjPostings.setLeBook(vObj.getLeBook());
		vObjFinAdjPostings.setYearMonth(vObj.getYearMonth());
		vObjFinAdjPostings.setSequenceFm(vObj.getSequenceFm());
		vObjFinAdjPostings.setSequenceFa(vObj.getSequenceFa());
		vObjFinAdjPostings.setCustomerId(vObj.getCustomerId());
		vObjFinAdjPostings.setCustomerIdMgt(vObj.getCustomerIdMgt());
		vObjFinAdjPostings.setGlEnrichId(vObj.getGlEnrichId());
		vObjFinAdjPostings.setContractId(vObj.getContractId());
		vObjFinAdjPostings.setBsGl(vObj.getBsGl());
		vObjFinAdjPostings.setPlGl(vObj.getPlGl());
		vObjFinAdjPostings.setVisionOuc(vObj.getVisionOuc());
		vObjFinAdjPostings.setCurrency(vObj.getCurrency());
		vObjFinAdjPostings.setMisCurrency(vObj.getMisCurrency());
		vObjFinAdjPostings.setAccrualStatus(vObj.getAccrualStatus());
		vObjFinAdjPostings.setCreditLine(vObj.getCreditLine());
		vObjFinAdjPostings.setCostCenter(vObj.getCostCenter());
		vObjFinAdjPostings.setPoolCode(vObj.getPoolCode());
		vObjFinAdjPostings.setSourceIdNt(vObj.getSourceIdNt());
		vObjFinAdjPostings.setSourceId(vObj.getSourceId());
		vObjFinAdjPostings.setVisionSbu(vObj.getVisionSbu());
		vObjFinAdjPostings.setVisionSbuAt(vObj.getVisionSbuAt());
		vObjFinAdjPostings.setRecordTypeNt(vObj.getRecordTypeNt());
		vObjFinAdjPostings.setRecordType(vObj.getRecordType());
		vObjFinAdjPostings.setOriginalOuc(vObj.getOriginalOuc());
		vObjFinAdjPostings.setAccountOfficer(vObj.getAccountOfficer());
		vObjFinAdjPostings.setOfficeAccount(vObj.getOfficeAccount());
		vObjFinAdjPostings.setFinancialAttribute1(vObj.getFinancialAttribute1());
		vObjFinAdjPostings.setFinancialAttribute2(vObj.getFinancialAttribute2());
		vObjFinAdjPostings.setFinancialAttribute3(vObj.getFinancialAttribute3());
		vObjFinAdjPostings.setAccrualStatusNt(vObj.getAccrualStatusNt());		
		vObjFinAdjPostings.setProfitLossLcy(CommonUtils.Round(vObj.getProfitLossLcy(),5));
		vObjFinAdjPostings.setEopBalanceFcy(CommonUtils.Round(vObj.getEopBalanceFcy(),5));
		vObjFinAdjPostings.setEopBalanceLcy(CommonUtils.Round(vObj.getEopBalanceLcy(),5));
		vObjFinAdjPostings.setAvgBalanceDrLcy(CommonUtils.Round(vObj.getAvgBalanceDrLcy(),5));
		vObjFinAdjPostings.setAvgBalanceCrLcy(CommonUtils.Round(vObj.getAvgBalanceCrLcy(),5));
		vObjFinAdjPostings.setFloatingPoolDrLcy(CommonUtils.Round(vObj.getFloatingPoolDrLcy(),5));
		vObjFinAdjPostings.setFloatingPoolCrLcy(CommonUtils.Round(vObj.getFloatingPoolCrLcy(),5));
		vObjFinAdjPostings.setCorresPoolDrLcy(CommonUtils.Round(vObj.getCorresPoolDrLcy(),5));
		vObjFinAdjPostings.setCorresPoolCrLcy(CommonUtils.Round(vObj.getCorresPoolCrLcy(),5));
		vObjFinAdjPostings.setReserveAssetCostLcy(CommonUtils.Round(vObj.getReserveAssetCostLcy(),5));
		vObjFinAdjPostings.setDateCreation(vObj.getDateCreation());
		vObjFinAdjPostings.setMakerName(vObj.getMakerName());
		vObjFinAdjPostings.setVerifier(vObj.getVerifier());
		vObjFinAdjPostings.setVerifierName(vObj.getVerifierName());
		vObjFinAdjPostings.setMaker(vObj.getMaker());		
		return vObjFinAdjPostings;
	}	
	private FinMthBalancesVb getFinMthBalance(FinAdjPostingsVb vObj)
	{
		FinMthBalancesVb vObjFinMthBal = new FinMthBalancesVb();
		vObjFinMthBal.setCountry(vObj.getCountry());
		vObjFinMthBal.setLeBook(vObj.getLeBook());
		vObjFinMthBal.setYearMonth(vObj.getYearMonth());
		vObjFinMthBal.setSequenceFm(String.valueOf(vObj.getSequenceFm()));
		vObjFinMthBal.setCustomerId(vObj.getCustomerId());
		vObjFinMthBal.setCustomerIdMgt(vObj.getCustomerIdMgt());
		vObjFinMthBal.setGlEnrichId(vObj.getGlEnrichId());
		vObjFinMthBal.setContractId(vObj.getContractId());
		vObjFinMthBal.setBsGl(vObj.getBsGl());
		vObjFinMthBal.setPlGl(vObj.getPlGl());
		vObjFinMthBal.setVisionOuc(vObj.getVisionOuc());
		vObjFinMthBal.setCurrency(vObj.getCurrency());
		vObjFinMthBal.setMisCurrency(vObj.getMisCurrency());
		vObjFinMthBal.setAccrualStatus(vObj.getAccrualStatus());
		vObjFinMthBal.setCreditLine(vObj.getCreditLine());
		vObjFinMthBal.setPoolCode(vObj.getPoolCode());
		vObjFinMthBal.setSourceIdNt(vObj.getSourceIdNt());
		vObjFinMthBal.setSourceId(vObj.getSourceId());
		vObjFinMthBal.setVisionSbu(vObj.getVisionSbu());
		vObjFinMthBal.setVisionSbuAt(vObj.getVisionSbuAt());
		vObjFinMthBal.setRecordTypeNt(vObj.getRecordTypeNt());
		vObjFinMthBal.setRecordType(vObj.getRecordType());
		vObjFinMthBal.setOriginalOuc(vObj.getOriginalOuc());
		vObjFinMthBal.setAccountOfficer(vObj.getAccountOfficer());
		vObjFinMthBal.setOfficeAccount(vObj.getOfficeAccount());
		vObjFinMthBal.setFinancialAttribute1(vObj.getFinancialAttribute1());
		vObjFinMthBal.setFinancialAttribute2(vObj.getFinancialAttribute2());
		vObjFinMthBal.setFinancialAttribute3(vObj.getFinancialAttribute3());
		vObjFinMthBal.setAccrualStatusNt(vObj.getAccrualStatusNt());
		vObjFinMthBal.setProfitLossLcy(vObj.getProfitLossLcy());
		vObjFinMthBal.setEopBalanceFcy(vObj.getEopBalanceFcy());
		vObjFinMthBal.setEopBalanceLcy(vObj.getEopBalanceLcy());
		vObjFinMthBal.setAvgBalanceDrLcy(vObj.getAvgBalanceDrLcy());
		vObjFinMthBal.setAvgBalanceCrLcy(vObj.getAvgBalanceCrLcy());
		vObjFinMthBal.setFloatingPoolDrLcy(vObj.getFloatingPoolDrLcy());
		vObjFinMthBal.setFloatingPoolCrLcy(vObj.getFloatingPoolCrLcy());
		vObjFinMthBal.setCorresPoolDrLcy(vObj.getCorresPoolDrLcy());
		vObjFinMthBal.setCorresPoolCrLcy(vObj.getCorresPoolCrLcy());
		vObjFinMthBal.setReserveAssetCostLcy(vObj.getReserveAssetCostLcy());
		vObjFinMthBal.setDateCreation(vObj.getDateCreation());
		vObjFinMthBal.setMaker(vObj.getMaker());
		return vObjFinMthBal;
	}
	public FinMthBalancesDao getFinMthBalancesDao() {
		return finMthBalancesDao;
	}
	public void setFinMthBalancesDao(FinMthBalancesDao finMthBalancesDao) {
		this.finMthBalancesDao = finMthBalancesDao;
	}	
	private void pagenationForSearchSubmit(FinAdjPostingsVb vObject,String seqFM,String moveStr) {
		if (moveStr.equalsIgnoreCase("MoveNext") == true )
		{
			String strCurSequencefm = "" + vObject.getSequenceFm();

		   	StringTokenizer tokSequencefm = new StringTokenizer(seqFM, "|");

		   	String strToken="";
		   	int intCheckFlag = 0;
		   	int currentTokenIdx = 1;
		   	while (tokSequencefm.hasMoreTokens())
		   	{
		   		strToken = tokSequencefm.nextToken();

		   		if (intCheckFlag == 1)
		   			break;

		   		if (strToken.equals(strCurSequencefm) == true)
		   			intCheckFlag = 1;
		   		currentTokenIdx++;
		   	}
		   	if (intCheckFlag == 1){
		   		vObject.setSequenceFm(strToken);
		   		vObject.setCurrentPage(currentTokenIdx);
		   		vObject.setMinRecords(currentTokenIdx);
		   		vObject.setMaxRecords(currentTokenIdx);
		   	}	
		}
		else if (moveStr.equalsIgnoreCase("MovePrevious") == true )
		{

			String strCurSequencefm = "" + vObject.getSequenceFm();

		   	StringTokenizer tokSequencefm = new StringTokenizer(seqFM, "|");

		   	String strCurToken="";
		   	String strPreToken="";
		   	int intCheckFlag = 0;
		   	int currentTokenIdx = 1;
		   	while (tokSequencefm.hasMoreTokens())
		   	{
		   		strPreToken = strCurToken;
		   		strCurToken = tokSequencefm.nextToken();
		   		if (strCurToken.equals(strCurSequencefm) == true)
		   		{
		   			intCheckFlag = 1;
		   			break;
		   		}
		   		currentTokenIdx++;
		   	}
		   	if (intCheckFlag == 1){
		   		if(currentTokenIdx > 1) currentTokenIdx = currentTokenIdx-1;
		   		vObject.setCurrentPage(currentTokenIdx);
		   		vObject.setMinRecords(currentTokenIdx);
		   		vObject.setMaxRecords(currentTokenIdx);
		   		vObject.setSequenceFm(strPreToken);
		   	}
		}
	}
	private void pagenationForRetrieveSubmit(FinAdjPostingsVb vObject,String seqFA,String moveStr) {
		if (moveStr.equalsIgnoreCase("MoveNext") == true )
		{
		   	String strToken="";
		   	int intCheckFlag = 0;
		   	int currentTokenIdx = 1;
			String strCurSequencefm = "" + vObject.getSequenceFa();

		   	StringTokenizer tokSequencefm = new StringTokenizer(seqFA, "|");
		   	String firstToken ="";

		   	String strTmp =seqFA.replace("|", ",");
		   	String strTokens[] = strTmp.split(",");
		   	while (tokSequencefm.hasMoreTokens())
		   	{
		   		strToken = tokSequencefm.nextToken();
		   		if(currentTokenIdx == 1){
		   			firstToken = strToken;
		   		}
		   		if (intCheckFlag == 1)
		   			break;

		   		if (strToken.equals(strCurSequencefm) == true)
		   			intCheckFlag = 1;
		   		currentTokenIdx++;

		   	}
		   	if (intCheckFlag == 1){
		   		vObject.setCurrentPage(currentTokenIdx);
		   		vObject.setMinRecords(currentTokenIdx);
		   		vObject.setMaxRecords(currentTokenIdx);
		   		vObject.setSequenceFa(strToken);
		   		vObject.setTotalRows(strTokens.length);
		   	}else{
		   		vObject.setCurrentPage(1);
		   		vObject.setMinRecords(1);
		   		vObject.setMaxRecords(1);
		   		vObject.setSequenceFa(firstToken);
		   		vObject.setTotalRows(strTokens.length);
		   	}
		}
		else if (moveStr.equalsIgnoreCase("MovePrevious") == true )
		{
			String strCurSequencefm = "" + vObject.getSequenceFa();

		   	StringTokenizer tokSequencefm = new StringTokenizer(seqFA, "|");

		   	String strCurToken="";
		   	String strPreToken="";
		   	String firstToken ="";
		   	int intCheckFlag = 0;
		   	int currentTokenIdx = 1;
		   	String strTmp =seqFA.replace("|", ",");
		   	String strTokens[] = strTmp.split(",");
		   	
		   	while (tokSequencefm.hasMoreTokens())
		   	{
		   		strPreToken = strCurToken;
		   		strCurToken = tokSequencefm.nextToken();
		   		if(currentTokenIdx == 1)
		   			firstToken = strCurToken;
		   		if (strCurToken.equals(strCurSequencefm) == true)
		   		{
		   			intCheckFlag = 1;
		   			break;
		   		}
		   		currentTokenIdx++;
		   	}
		   	if (intCheckFlag == 1){
		   		if(currentTokenIdx > 1) currentTokenIdx = currentTokenIdx-1;
		   		vObject.setCurrentPage(currentTokenIdx);
		   		vObject.setMinRecords(currentTokenIdx);
		   		vObject.setMaxRecords(currentTokenIdx);
		   		vObject.setSequenceFa(strPreToken);
		   		vObject.setTotalRows(strTokens.length);
		   	}else{
		   		vObject.setCurrentPage(1);
		   		vObject.setMinRecords(1);
		   		vObject.setMaxRecords(1);
		   		vObject.setSequenceFa(firstToken);
		   		vObject.setTotalRows(strTokens.length);
		   	}
		}
	}
	public PeriodControlsDao getPeriodControlsDao() {
		return periodControlsDao;
	}
	public void setPeriodControlsDao(PeriodControlsDao periodControlsDao) {
		this.periodControlsDao = periodControlsDao;
	}
	public ExceptionCode saveRecord(FinAdjPostingsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjPostingsVb> deepCopy = new DeepCopy<FinAdjPostingsVb>();
		FinAdjPostingsVb clonedObject = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		ArrayList<FinAdjPostingsVb> arrPostings = new ArrayList<FinAdjPostingsVb>();
		try
		{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if (!"".equalsIgnoreCase(vObject.getSequenceFa())){
				vObject.setNewRecordFlag("N");
				vObject.setActionId("SC"+currentUserId);
				vObject.setBulkUpdateFlag("N");
				vObject.setMaker(currentUserId);
				vObject.setLineNumber("0");
				vObject.setSourceFlag("S");
			}else{
				vObject.setSequenceFa("0");
				vObject.setLineNumber("0");
				vObject.setNewRecordFlag("Y");
				vObject.setBulkUpdateFlag("N");
				vObject.setActionId("SC"+currentUserId);
				vObject.setMaker(currentUserId);
				vObject.setSourceFlag("S");
			}
			arrPostings.add(vObject);
			exceptionCode = getFinAdjPostingsDao().addOrUpdatePORecords(arrPostings,"Save");
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	public ExceptionCode applyAllRecord(FinAdjPostingsVb vObject,String strCheckedSequencefm){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjPostingsVb> deepCopy = new DeepCopy<FinAdjPostingsVb>();
		FinAdjPostingsVb clonedObject = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		ArrayList<FinAdjPostingsVb> arrPostings = new ArrayList<FinAdjPostingsVb>();
		try
		{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if (strCheckedSequencefm.length() > 0){
				StringTokenizer tokSeqfm = new StringTokenizer(strCheckedSequencefm, "|");
				String strSequencefm = "";
				while (tokSeqfm.hasMoreTokens()){
					strSequencefm = tokSeqfm.nextToken();
					if (strSequencefm != null && strSequencefm.length() > 0){
					   	Collection collTemp = getFinAdjPostingsDao().getPostingsResultsForSequenceFM(vObject, strSequencefm);
					   	if (collTemp == null || collTemp.size() == 0){
					   		FinAdjPostingsVb vobjPost = new FinAdjPostingsVb();
					   		copyRecord(vObject,vobjPost);
	   						vobjPost.setSequenceFa("0");
							vobjPost.setSequenceFm(strSequencefm);
							vobjPost.setLineNumber("0");
							vobjPost.setNewRecordFlag("Y");
							vobjPost.setBulkUpdateFlag("Y");
							vobjPost.setReversalPosting("N");
							vobjPost.setMaker(currentUserId);
							vobjPost.setActionId("SC"+currentUserId);
							vobjPost.setSourceFlag("S");
							vobjPost.setCalcPool("N");
							doFormateData(vobjPost);
							arrPostings.add(vobjPost);
					   	}else{
					   		for(int Ctr=0; Ctr<collTemp.size(); Ctr++){
					   			FinAdjPostingsVb vobjPost = (FinAdjPostingsVb)((ArrayList)collTemp).get(Ctr);
					   			copyRecord(vObject,vobjPost);
					   			vobjPost.setMaker(vObject.getMaker());
					   			vobjPost.setLineNumber("0");
					   			vobjPost.setNewRecordFlag("N");
					   			vobjPost.setBulkUpdateFlag("Y");
					   			vobjPost.setActionId("SC"+currentUserId);
					   			vobjPost.setSourceFlag("S");
					   			vobjPost.setMaker(currentUserId);
								arrPostings.add(vobjPost);
					   		}//for loop
					   	}//collTemp else part
					}//if part of sequencefm null check
				}//while loop
			}//if part Checked Sequencefm check
			if (arrPostings.size() > 0){
				logger.info("Updating here for apply all");
				exceptionCode = getFinAdjPostingsDao().addOrUpdatePORecords(arrPostings,"Apply All");
				if (exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
					if(exceptionCode.getOtherInfo() != null ){
						FinAdjHeadersVb lErrorVb = (FinAdjHeadersVb) exceptionCode.getOtherInfo();
						if(!"E".equalsIgnoreCase(lErrorVb.getStatus()) && !"W".equalsIgnoreCase(lErrorVb.getStatus())
								&& !"F".equalsIgnoreCase(lErrorVb.getStatus())){
							exceptionCode.setResponse("");
							vObject.setEnableApplyAll(false);
						}else{
							exceptionCode.setResponse(strCheckedSequencefm);
							vObject.setEnableApplyAll(true);							
						}
					}else{
						exceptionCode.setResponse("");
						vObject.setEnableApplyAll(false);
					}	
				}else{
					FinAdjHeadersVb lErrorVb = (FinAdjHeadersVb) exceptionCode.getOtherInfo();
					if(lErrorVb != null)
					exceptionCode.setResponse(strCheckedSequencefm);
					vObject.setEnableApplyAll(true);
				}
			}			
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	private void copyRecord(FinAdjPostingsVb vSource, FinAdjPostingsVb vDest){
		vDest.setCountry(vSource.getCountry());
		vDest.setLeBook(	vSource.getLeBook());
		vDest.setYearMonth(	vSource.getYearMonth());
		vDest.setAdjReference(	vSource.getAdjReference());
		vDest.setAdjSource(	vSource.getAdjSource());
		vDest.setAdjId(	vSource.getAdjId());
		vDest.setAccrualStatusNt(vSource.getAccrualStatusNt());
		vDest.setAdjSourceAt(vSource.getAdjSourceAt());
		vDest.setRecordTypeNt(vSource.getRecordTypeNt());
		vDest.setSourceIdNt(vSource.getSourceIdNt());
		vDest.setVisionSbuAt(vSource.getVisionSbuAt());
		if (vSource.getContractId() != "")
			vDest.setContractId(vSource.getContractId());
		if (vSource.getBsGl() != "")
			vDest.setBsGl(vSource.getBsGl());
		if (vSource.getPlGl() != "")
			vDest.setPlGl(vSource.getPlGl());
		if (vSource.getCustomerId() != "")
			vDest.setCustomerId(vSource.getCustomerId());
		if (vSource.getCustomerIdMgt() != "")
			vDest.setCustomerIdMgt(vSource.getCustomerIdMgt());
		if (vSource.getGlEnrichId() != "")
			vDest.setGlEnrichId(vSource.getGlEnrichId());
		if (vSource.getVisionOuc() != "")
			vDest.setVisionOuc(vSource.getVisionOuc());
		if (vSource.getMisCurrency() != "")
			vDest.setMisCurrency(vSource.getMisCurrency());
		if ("".equalsIgnoreCase(vSource.getVisionSbu()))
			vDest.setVisionSbu(vSource.getVisionSbu());
		if (vSource.getAccountOfficer() != "")
			vDest.setAccountOfficer(vSource.getAccountOfficer());
		if (vSource.getAccrualStatus() != "")
			vDest.setAccrualStatus(vSource.getAccrualStatus());
		if (vSource.getCreditLine() != "")
			vDest.setCreditLine(vSource.getCreditLine());
		if (vSource.getPoolCode() != "")
			vDest.setPoolCode(vSource.getPoolCode());
		if (vSource.getCostCenter() != "")
			vDest.setCostCenter(vSource.getCostCenter());
		if (vSource.getOfficeAccount() != "")
			vDest.setOfficeAccount(vSource.getOfficeAccount());
		if (vSource.getFinancialAttribute1() != "")
			vDest.setFinancialAttribute1(vSource.getFinancialAttribute1());
		if (vSource.getFinancialAttribute2() != "")
			vDest.setFinancialAttribute2(vSource.getFinancialAttribute2());
		if (vSource.getFinancialAttribute3() != "")
			vDest.setFinancialAttribute3(vSource.getFinancialAttribute3());
		if(vSource.getDateCreation()!= ""){
			vDest.setDateCreation(vSource.getDateCreation());
		}
	}	
	@Override
	protected void setAtNtValues(FinAdjPostingsVb vObject) {
		vObject.setAdjSourceAt(402);
		vObject.setVisionSbuAt(3);
		vObject.setAccrualStatusNt(34);
		vObject.setSourceIdNt(23);
		vObject.setRecordTypeNt(22);		
	}	
	@Override
	protected void doFormateData(FinAdjPostingsVb vObject){
		if("-1".equalsIgnoreCase(vObject.getAccrualStatus())){
			vObject.setAccrualStatus("");
		}
		if("-1".equalsIgnoreCase(vObject.getSourceId())){
			vObject.setSourceId("");
		}
		if("-1".equalsIgnoreCase(vObject.getRecordType())){
			vObject.setRecordType("");
		}
		if("-1".equalsIgnoreCase(vObject.getVisionSbu())){
			vObject.setVisionSbu("");
		}
		if(ValidationUtil.isValid(vObject.getEopBalanceFcy())){
			vObject.setEopBalanceFcy(vObject.getEopBalanceFcy().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getEopBalanceLcy())){
			vObject.setEopBalanceLcy(vObject.getEopBalanceLcy().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getProfitLossLcy())){
			vObject.setProfitLossLcy(vObject.getProfitLossLcy().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getAvgBalanceCrLcy())){
			vObject.setAvgBalanceCrLcy(vObject.getAvgBalanceCrLcy().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getAvgBalanceDrLcy())){
			vObject.setAvgBalanceDrLcy(vObject.getAvgBalanceDrLcy().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getFloatingPoolCrLcy())){
			vObject.setFloatingPoolCrLcy(vObject.getFloatingPoolCrLcy().replaceAll(",", ""));
		}		
		if(ValidationUtil.isValid(vObject.getFloatingPoolDrLcy())){
			vObject.setFloatingPoolDrLcy(vObject.getFloatingPoolDrLcy().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCorresPoolCrLcy())){
			vObject.setCorresPoolCrLcy(vObject.getCorresPoolCrLcy().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCorresPoolDrLcy())){
			vObject.setCorresPoolDrLcy(vObject.getCorresPoolDrLcy().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getReserveAssetCostLcy())){
			vObject.setReserveAssetCostLcy(vObject.getReserveAssetCostLcy().replaceAll(",", ""));
		}
	}
	/**
	 * Delete the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode deleteRecord(FinAdjPostingsVb vObject, String sequenceFM){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjPostingsVb> deepCopy = new DeepCopy<FinAdjPostingsVb>();
		FinAdjPostingsVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			exceptionCode = getScreenDao().doDeleteApprRecord(vObject);
			if(exceptionCode.getErrorCode()==1){
				if(sequenceFM != null && !sequenceFM.isEmpty()){
					sequenceFM = removeToken(sequenceFM, vObject.getSequenceFa()+"");
				}
			}
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(sequenceFM);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	public LeBookDao getLeBookDao() {
		return leBookDao;
	}
	public void setLeBookDao(LeBookDao leBookDao) {
		this.leBookDao = leBookDao;
	}	
	
	public ExceptionCode getDrCrPoolRate(PoolRatesVb vObject){
		int intStatus = 1;
		vObject.setVerificationRequired(false);
		vObject.setMaxRecords(2);
		vObject.setTotalRows(10);
		ExceptionCode exceptionCode = null;
		List<PoolRatesVb> collTemp = getPoolRatesDao().getQueryResults(vObject,intStatus);
		if (collTemp.size() == 0){
			intStatus = 0;
			vObject.setCurrency("ZZZ");
			collTemp = getPoolRatesDao().getQueryResults(vObject,intStatus);
		}if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		if(collTemp != null && !collTemp.isEmpty()){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(((ArrayList<PoolRatesVb>)collTemp).get(0));
			return exceptionCode;
		}
		return exceptionCode;
	}
	public ExceptionCode getBSGLDrCRPoolRate(PoolRatesVb vObject){
		int intStatus = 1;
		vObject.setVerificationRequired(false);
		vObject.setMaxRecords(2);
		vObject.setTotalRows(10);
		ExceptionCode exceptionCode = null;
		List<PoolRatesVb> collTemp = getPoolRatesDao().getQueryResults(vObject,intStatus);
		if (collTemp.size() == 0){
			intStatus = 0;
			vObject.setCurrency("ZZZ");
			collTemp = getPoolRatesDao().getQueryResults(vObject,intStatus);
		}if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		if(collTemp != null && !collTemp.isEmpty()){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(((ArrayList<PoolRatesVb>)collTemp).get(0));
			return exceptionCode;
		}
		return exceptionCode;
	}	
	public ExceptionCode getDBIntBasis(CurrenciesVb vObject){
		int intStatus = 0;
		ExceptionCode exceptionCode = null;
		List<CurrenciesVb> collTemp = getCurrenciesDao().getQueryResults(vObject,intStatus);
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		if(collTemp != null && !collTemp.isEmpty()){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(((ArrayList<CurrenciesVb>)collTemp).get(0));
			return exceptionCode;
		}
		return exceptionCode;
	}
	public ExceptionCode getBSGLReserveCode(GLCodesVb vObject){
		int intStatus = 1;
		ExceptionCode exceptionCode = null;
		List<GLCodesVb> collTemp = getGlCodesDao().getQueryResults(vObject,intStatus);
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		if(collTemp != null && !collTemp.isEmpty()){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(((ArrayList<GLCodesVb>)collTemp).get(0));
			return exceptionCode;
		}
		return exceptionCode;
	}
	
	public PoolRatesDao getPoolRatesDao() {
		return poolRatesDao;
	}
	public void setPoolRatesDao(PoolRatesDao poolRatesDao) {
		this.poolRatesDao = poolRatesDao;
	}
	public CurrenciesDao getCurrenciesDao() {
		return currenciesDao;
	}
	public void setCurrenciesDao(CurrenciesDao currenciesDao) {
		this.currenciesDao = currenciesDao;
	}
	public GLCodesDao getGlCodesDao() {
		return glCodesDao;
	}
	public void setGlCodesDao(GLCodesDao glCodesDao) {
		this.glCodesDao = glCodesDao;
	}
}
