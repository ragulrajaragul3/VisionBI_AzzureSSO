package com.vision.wb;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import org.apache.commons.io.FileUtils;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.LegalVehiclesDao;
import com.vision.dao.MgtBalancesDao;
import com.vision.dao.MgtDetailsDao;
import com.vision.dao.MgtHeadersDao;
import com.vision.dao.VisionUsersDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.LegalVehiclesVb;
import com.vision.vb.MgtBalancesVb;
import com.vision.vb.MgtDetailsVb;
import com.vision.vb.MgtHeadersResultVb;
import com.vision.vb.MgtHeadersVb;
import com.vision.vb.MgtValidationErrorsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.VisionUsersVb;

public class MgtHeadersWb extends AbstractDynaWorkerBean<MgtHeadersVb> {

	private MgtHeadersDao mgtHeadersDao;
	private MgtDetailsDao mgtDetailsDao;
	private MgtBalancesDao mgtBalancesDao;
	private LegalVehiclesDao legalVehiclesDao;
	private VisionUsersDao visionUsersDao;
	private static final String SERVICE_NAME = "MGT Headers";
	@Override
	protected AbstractDao<MgtHeadersVb> getScreenDao() {
		return mgtHeadersDao;
	}

	@Override
	protected void setAtNtValues(MgtHeadersVb vObject) {
		vObject.setDataTypeAt(301);
		vObject.setMaReasonCodeNt(103);
		vObject.setMgtHeadersStatusNt(101);
		if(vObject.getMgtDetails() != null && !vObject.getMgtDetails().isEmpty()){
			for(MgtDetailsVb mgtDetailsVb: vObject.getMgtDetails()){
				mgtDetailsVb.setVisionSbuAt(3);
			}
		}
		
	}

	@Override
	protected void setVerifReqDeleteType(MgtHeadersVb vObject) {
		//Verification Required is always true for MGT
		vObject.setStaticDelete(true);
		vObject.setVerificationRequired(true);
	}
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(101);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(301);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(103);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(102);
			arrListLocal.add(collTemp);
			CommonVb commonVb = new CommonVb();
			commonVb.setStaticDelete(true);
			commonVb.setVerificationRequired(true);
			List<CommonVb> lResult = new ArrayList<CommonVb>();
			lResult.add(commonVb);
			arrListLocal.add(lResult);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getErrorPageLoadValues(MgtHeadersVb mgtHeadersVb){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			mgtHeadersVb.setActionId("SC"+getCurrentUserId());
			List<MgtValidationErrorsVb> arrList = (List<MgtValidationErrorsVb>) getMgtHeadersDao().selectMgtValidationErrors(mgtHeadersVb);
			arrListLocal.addAll(parseErrorsByTable(arrList));
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values for Error Page.", ex);
			return arrListLocal;
		}
	}
	
	public ExceptionCode getQueryResults(ExceptionCode vRequestObject){
		int intStatus = 1;
		MgtHeadersVb vObject =  (MgtHeadersVb)vRequestObject.getOtherInfo();
		clearDataFromUplForUser();
		clearDataFromPgnForUser();
		setVerifReqDeleteType(vObject);
		List<MgtHeadersVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()  && vObject.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			MgtDetailsVb mgtDetailsVb = new MgtDetailsVb();
			mgtDetailsVb.setTotalRows(vObject.getTotalRows());
			mgtDetailsVb.setMaxRecords(vObject.getMaxRecords());
			mgtDetailsVb.setCurrentPage(vObject.getCurrentPage());
			mgtDetailsVb.setInternalStatus(vObject.getInternalStatus());
			mgtDetailsVb.setYear(vObject.getYear());
			mgtDetailsVb.setMgtReference(vObject.getMgtReference());
			mgtDetailsVb.setVerificationRequired(vObject.isVerificationRequired());
			mgtDetailsVb.setActionId("SC"+getCurrentUserId());
			//Using errormsg field to identify the request type. If 'query' then the below code should be skip.
			//If Data Type is CA no operations are allowed. So no point of saving in PGN tables.
			if(!"query".equalsIgnoreCase(vRequestObject.getErrorMsg()) && !"CA".equalsIgnoreCase(vObject.getDataType())){
				boolean isUpdaterequired = updateRecordModifier(vObject.getMgtDetails(), (List<MgtDetailsVb>)vRequestObject.getRequest());
				if (isUpdaterequired)
					insertIntoPgnDetails(vObject.getMgtDetails());
			}
			vRequestObject.setErrorMsg("");
			List<MgtDetailsVb> mgtDetails = getMgtDetailsDao().getQueryResults(mgtDetailsVb,1);
			MgtHeadersVb vObjectTemp = collTemp.get(0);
			vObjectTemp.setTotalRows(mgtDetailsVb.getTotalRows());
			vObjectTemp.setMaxRecords(mgtDetailsVb.getMaxRecords());
			vObjectTemp.setCurrentPage(mgtDetailsVb.getCurrentPage());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setInternalStatus(vObject.getInternalStatus());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			vObjectTemp.setActionId("SC"+getCurrentUserId());
			doSetDesctiptionsAfterQuery(vObjectTemp);
			vObjectTemp.setCountOfUnauthorizedBalances( getMgtBalancesDao().getCountOfUnauthorizedBalances(vObject));// to enable reject button
			vObjectTemp.setCountOfBalancesByMaker(getMgtBalancesDao().countOfBalancesByMaker(vObject));// to enable authorize button
			vObjectTemp.setCountOfAuthorizedBalances(getMgtBalancesDao().countOfAuthorizedBalances(vObject));// to enable delete button
			vObjectTemp.setCountUnAuthDetailsBySessionUser(getMgtDetailsDao().countUnAuthDetailsBySessionUser(vObject));
			vObjectTemp.setCountUnauthorizedDetails(getMgtDetailsDao().countUnAuthDetails(vObject));
			vObjectTemp.setTotalBalancesCount(getMgtBalancesDao().countTotalBalances(vObject));
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			if(mgtDetails!= null && !mgtDetails.isEmpty() && mgtDetails.size()>0)
				vObjectTemp.setTotalDetailsCount(mgtDetails.size());
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(mgtDetails);
			return exceptionCode;
		}
	}
	public ExceptionCode getResultsForBalances(ExceptionCode vRequestObject){
		List<MgtBalancesVb> collTemp = null;
		ExceptionCode exceptionCode  = null;
		MgtHeadersVb vObject = (MgtHeadersVb)vRequestObject.getOtherInfo();
		setVerifReqDeleteType(vObject);
		DeepCopy<MgtDetailsVb> deepCopy = new DeepCopy<MgtDetailsVb>();
		List<List<MgtBalancesVb>> arrListBalancesResponse = (List<List<MgtBalancesVb>>) vRequestObject.getResponse();
		if(!"CA".equalsIgnoreCase(vObject.getDataType())){
			if (!"viewBalances".equalsIgnoreCase(vRequestObject.getErrorSevr())) {
				vRequestObject.setErrorSevr("");
				List<MgtBalancesVb> arrListBalances = new ArrayList<MgtBalancesVb>();
				List<MgtBalancesVb> arrListSessionBalances = new ArrayList<MgtBalancesVb>();
				copyBalancesFromDetails(vObject.getMgtDetails(),arrListSessionBalances);
				copyBalances(arrListBalancesResponse, arrListBalances);
				boolean isUpdateRequired = updateRecordModifierForBalances(arrListBalances, arrListSessionBalances);
				if (isUpdateRequired) {
					ExceptionCode lResultObject = getMgtDetailsDao().insertPgnBalRecords(arrListBalances);
					if (lResultObject.getErrorCode() > 1) {
						exceptionCode = lResultObject;
						exceptionCode.setErrorMsg(lResultObject.getErrorMsg());
						exceptionCode.setErrorCode(lResultObject.getErrorCode());
						exceptionCode.setErrorSevr(lResultObject.getErrorSevr());
						exceptionCode.setResponse(vRequestObject.getResponse());
						exceptionCode.setRequest(vRequestObject.getRequest());
						exceptionCode.setOtherInfo(vObject);
						return exceptionCode;
					}
				}
			} else {
				vRequestObject.setErrorSevr("");
				boolean isUpdaterequired;
				if(vRequestObject.getRequest() != null){
					isUpdaterequired = updateRecordModifier(vObject.getMgtDetails(), (List<MgtDetailsVb>) vRequestObject.getRequest());	
				}else{
					isUpdaterequired = true;
				}
				if (isUpdaterequired)
					insertIntoPgnDetails(vObject.getMgtDetails());
			}
		}
		collTemp = getQueryResultsForBalances(vObject);
		if (vObject != null && vObject.getMgtDetails() != null && !vObject.getMgtDetails().isEmpty()) {
			
			List<MgtDetailsVb> listMgtDetails = new ArrayList<MgtDetailsVb>();
			for (MgtDetailsVb lObject : vObject.getMgtDetails()) {
				MgtDetailsVb lObjectNew = deepCopy.copy(lObject);
				findBalances(collTemp, lObjectNew);
				listMgtDetails.add(lObjectNew);
				copyDetailsStaticValuesToBalances(lObjectNew);
			}
			vObject.setMgtDetails(listMgtDetails);
		}
		// To Display authorization status and Verfier
		List<MgtBalancesVb> lResult = getMgtBalancesDao().getAuthorizationStatusAndVerifier(vObject);
		if (lResult != null && lResult.size() > 0) {
			Map<String, MgtBalancesVb> map = new HashMap<String, MgtBalancesVb>();
			for (MgtBalancesVb pObject : lResult) {
				map.put(pObject.getMonth(), pObject);
			}
			vObject.setMonthMap(map);
		}
		// Enable/disable authorize button : count of balances by session
		// user on month wise
		Map<String,String> collMonth = getMgtBalancesDao().countOfBalancesByMakerOnMonth(vObject);
		if (collMonth != null && collMonth.size() > 0) {
			vObject.setMapCountByMaker(collMonth);
		}
		Map<String,String> colll = getMgtBalancesDao().countOfUnauthorizedBalancesByMonth(vObject);
		if (colll != null && colll.size() > 0) {
			vObject.setMapUnauthorizedBalsByMonth(colll);
		}

		List listOffsetSequences = getOffsetSequences(vObject.getMgtDetails());
		vObject.setOffsetSequences(listOffsetSequences);
		Map<String,String> collYearMonth = getMgtBalancesDao().getCurrentYearAndMonth();
		if (collYearMonth != null && collYearMonth.size() > 0) {
			vObject.setMapCurrentYearMonth(collYearMonth);
		}
		List<List<MgtBalancesVb>> result = buildResponse(vObject.getMgtDetails());
		
		exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(result);
		return exceptionCode;
		
	}
	private void copyBalancesFromDetails(List<MgtDetailsVb> mgtDetails, List<MgtBalancesVb> arrListSessionBalances) {
		for(MgtDetailsVb mgtDetailsVb: mgtDetails){
			arrListSessionBalances.addAll(mgtDetailsVb.getMgtBalances());
		}
	}
	private void copyBalances(List<List<MgtBalancesVb>> mgtBalancesRequest, List<MgtBalancesVb> arrListBalances) {
		for(List<MgtBalancesVb> mgtBalances: mgtBalancesRequest){
			arrListBalances.addAll(mgtBalances);
		}
	}


	public ExceptionCode saveBalances(ExceptionCode vRequestObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MgtHeadersVb> deepCopy = new DeepCopy<MgtHeadersVb>();
		MgtHeadersVb clonedObject = null;
		try
		{
			clonedObject = deepCopy.copy((MgtHeadersVb) vRequestObject.getOtherInfo());
			List<List<MgtBalancesVb>> arrListBalancesResponse = (List<List<MgtBalancesVb>>) vRequestObject.getResponse();
			List<MgtBalancesVb> arrListBalances = new ArrayList<MgtBalancesVb>();
			List<MgtBalancesVb> arrListSessionBalances = new ArrayList<MgtBalancesVb>();
			copyBalancesFromDetails(clonedObject.getMgtDetails(),arrListSessionBalances);
			copyBalances(arrListBalancesResponse, arrListBalances);
			boolean isUpdateRequired = updateRecordModifierForBalances(arrListBalances, arrListSessionBalances);
			if (isUpdateRequired) {
				ExceptionCode lResultObject = getMgtDetailsDao().insertPgnBalRecords(arrListBalances);
				if (lResultObject.getErrorCode() > 1) {
					exceptionCode = lResultObject;
					exceptionCode.setErrorMsg(lResultObject.getErrorMsg());
					exceptionCode.setErrorCode(lResultObject.getErrorCode());
					exceptionCode.setErrorSevr(lResultObject.getErrorSevr());
					exceptionCode.setResponse(vRequestObject.getResponse());
					exceptionCode.setRequest(vRequestObject.getRequest());
					return exceptionCode;
				}
			}
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Save", "");
			exceptionCode.setOtherInfo(vRequestObject.getOtherInfo());
			exceptionCode.setResponse(vRequestObject.getResponse());
			exceptionCode.setRequest(vRequestObject.getRequest());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(vRequestObject.getResponse());
			exceptionCode.setRequest(vRequestObject.getRequest());
			return exceptionCode;
		}
	}
	private boolean updateRecordModifierForBalances(List<MgtBalancesVb> listBalances, List<MgtBalancesVb> lSessionBalances) {
		ArrayList<MgtBalancesVb> lMgtBalances = new ArrayList<MgtBalancesVb>();
		DeepCopy<MgtBalancesVb> lDeepCopyUtil = new DeepCopy<MgtBalancesVb>();
		// Clone the session data to not to lose the data from session
		if (lSessionBalances != null && !lSessionBalances.isEmpty()) {
			for (MgtBalancesVb lMgtBalancesSessionVb : lSessionBalances) {
				lMgtBalances.add(lDeepCopyUtil.copy(lMgtBalancesSessionVb));
			}
		}
		boolean isUpdateRequired = false;
		if (listBalances == null)
			return isUpdateRequired;
		for (MgtBalancesVb lMgtBalancesVb : listBalances) {
			if (!lMgtBalancesVb.isValidRecord()) {
				boolean flag = true;
				if (lMgtBalances != null && !lMgtBalances.isEmpty()) {
					for (MgtBalancesVb lMgtDetailsSessionVb : lMgtBalances) {
						if (lMgtBalancesVb.compareKeyFields(lMgtDetailsSessionVb) && lMgtBalancesVb.isNonKeyFieldsMod(lMgtDetailsSessionVb)) {
							flag = false;
							break;
						}
					}
				}
				if (flag) {
					lMgtBalancesVb.setRecordModified(false);
					lMgtBalancesVb.setNewRecord(false);
					continue;
				}
			}
			boolean flag = false;
			if (lMgtBalances != null && !lMgtBalances.isEmpty()) {
				for (MgtBalancesVb lMgtDetailsSessionVb : lMgtBalances) {
					if (lMgtBalancesVb.compareKeyFields(lMgtDetailsSessionVb) && lMgtBalancesVb.isNonKeyFieldsMod(lMgtDetailsSessionVb)) {
						lMgtBalancesVb.setRecordModified(true);
						lMgtBalancesVb.setMgtBalancesStatusNt(102);
						isUpdateRequired = true;
						lMgtBalances.remove(lMgtDetailsSessionVb);
						flag = true;
						break;
					} else if (lMgtBalancesVb.compareKeyFields(lMgtDetailsSessionVb)) {
						lMgtBalances.remove(lMgtDetailsSessionVb);
						flag = true;
						break;
					}
				}
			}
			if (!flag) {
				lMgtBalancesVb.setNewRecord(true);
				lMgtBalancesVb.setMgtBalancesStatusNt(102);
				isUpdateRequired = true;
			}
		}
		return isUpdateRequired;
	}
	private List<List<MgtBalancesVb>> buildResponse(List<MgtDetailsVb> mgtDetails) {
		List<List<MgtBalancesVb>> response = new ArrayList<List<MgtBalancesVb>>(12);
		List<MgtBalancesVb> month1Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month2Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month3Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month4Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month5Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month6Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month7Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month8Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month9Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month10Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month11Balances = new ArrayList<MgtBalancesVb>();
		List<MgtBalancesVb> month12Balances = new ArrayList<MgtBalancesVb>();
		
		response.add(month1Balances);response.add(month2Balances);response.add(month3Balances);
		response.add(month4Balances);response.add(month5Balances);response.add(month6Balances);
		response.add(month7Balances);response.add(month8Balances);response.add(month9Balances);
		response.add(month10Balances);response.add(month11Balances);response.add(month12Balances);
		
		for(MgtDetailsVb mgtDetailsVb : mgtDetails){
			for(int i=0;i<12;i++){
				response.get(i).add(mgtDetailsVb.getMgtBalances().get(i));
			}
		}
		
		return response;
	}

	private List<MgtBalancesVb> getQueryResultsForBalances(MgtHeadersVb vObject) {
		List<MgtDetailsVb> collTempDetails = null;
		List<MgtBalancesVb> collTempBalances = null;
		
		MgtDetailsVb mgtDetailsVb = new MgtDetailsVb();
		mgtDetailsVb.setTotalRows(vObject.getTotalRows());
		mgtDetailsVb.setMaxRecords(vObject.getMaxRecords());
		mgtDetailsVb.setCurrentPage(vObject.getCurrentPage());
		mgtDetailsVb.setYear(vObject.getYear());
		mgtDetailsVb.setMgtReference(vObject.getMgtReference());
		mgtDetailsVb.setVerificationRequired(vObject.isVerificationRequired());
		mgtDetailsVb.setActionId("SC"+getCurrentUserId());
		
		collTempDetails = getMgtDetailsDao().getQueryResults(mgtDetailsVb,1);
		if (collTempDetails == null || collTempDetails.size() == 0) {
			vObject.setMgtDetails(vObject.getMgtDetails());
		} else {
			vObject.setMgtDetails(collTempDetails);
		}
		String startSeq = vObject.getMgtDetails().get(0).getMaSequence();
		String endSeq = vObject.getMgtDetails().get(vObject.getMgtDetails().size() - 1).getMaSequence();
		MgtBalancesVb lObjectBalances = new MgtBalancesVb();
		lObjectBalances.setActionId("SC" + getCurrentUserId());
		lObjectBalances.setYear(vObject.getYear());
		lObjectBalances.setMgtReference(vObject.getMgtReference());
		lObjectBalances.setMaxRecords(Constants.PAGE_DISPLAY_SIZE * 12);
		collTempBalances = getMgtBalancesDao().getQueryResultsForBalances(lObjectBalances, startSeq, endSeq);
		if (collTempBalances != null && !collTempBalances.isEmpty()) {
			// Set the balances for Compare and Find If new or Modified
			vObject.setMgtBalances(collTempBalances);
		}
		vObject.setTotalRows(mgtDetailsVb.getTotalRows());
		vObject.setMaxRecords(mgtDetailsVb.getMaxRecords());
		vObject.setCurrentPage(mgtDetailsVb.getCurrentPage());
		vObject.setVerificationRequired(vObject.isVerificationRequired());
		vObject.setStaticDelete(vObject.isStaticDelete());
		vObject.setActionId("SC"+getCurrentUserId());
		return collTempBalances;
	}
	private List<String> getOffsetSequences(List<MgtDetailsVb> listMgtDetails) {
		List<String> list = new ArrayList<String>();
		for (MgtDetailsVb obj : listMgtDetails) {
			if (ValidationUtil.isValid(obj.getOffsetSequence()) && !"0".equalsIgnoreCase(obj.getOffsetSequence()))
				list.add(obj.getOffsetSequence());
		}
		return list;
	}
	private void findBalances(List<MgtBalancesVb> listMgtBalances,	MgtDetailsVb pObjectDetail) {
		if (listMgtBalances == null || listMgtBalances.size() == 0) {
			return;
		}
		for (MgtBalancesVb lObject : listMgtBalances) {
			if (pObjectDetail.getYear().equalsIgnoreCase(lObject.getYear()) && pObjectDetail.getMgtReference().equalsIgnoreCase(lObject.getMgtReference())	
					&& pObjectDetail.getMaSequence().equalsIgnoreCase(lObject.getMaSequence())) {
				lObject.setActionId(pObjectDetail.getActionId());
				if ("1".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(0);
					pObjectDetail.getMgtBalances().add(0, lObject);
				} else if ("2".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(1);
					pObjectDetail.getMgtBalances().add(1, lObject);
				} else if ("3".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(2);
					pObjectDetail.getMgtBalances().add(2, lObject);
				} else if ("4".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(3);
					pObjectDetail.getMgtBalances().add(3, lObject);
				} else if ("5".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(4);
					pObjectDetail.getMgtBalances().add(4, lObject);
				} else if ("6".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(5);
					pObjectDetail.getMgtBalances().add(5, lObject);
				} else if ("7".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(6);
					pObjectDetail.getMgtBalances().add(6, lObject);
				} else if ("8".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(7);
					pObjectDetail.getMgtBalances().add(7, lObject);
				} else if ("9".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(8);
					pObjectDetail.getMgtBalances().add(8, lObject);
				} else if ("10".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(9);
					pObjectDetail.getMgtBalances().add(9, lObject);
				} else if ("11".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(10);
					pObjectDetail.getMgtBalances().add(10, lObject);
				} else if ("12".equalsIgnoreCase(lObject.getMonth())) {
					pObjectDetail.getMgtBalances().remove(11);
					pObjectDetail.getMgtBalances().add(11, lObject);
				}
			}
		}
	}
	private void copyDetailsStaticValuesToBalances(MgtDetailsVb mgtDetailsVb){
		if(mgtDetailsVb != null && mgtDetailsVb.getMgtBalances() != null){
			for(MgtBalancesVb mgtBalancesVb : mgtDetailsVb.getMgtBalances()){
				mgtBalancesVb.setYear(mgtDetailsVb.getYear());
				mgtBalancesVb.setMgtReference(mgtDetailsVb.getMgtReference());
				mgtBalancesVb.setMaSequence(mgtDetailsVb.getMaSequence());
				mgtBalancesVb.setOffsetSequence(mgtDetailsVb.getOffsetSequence());
				mgtBalancesVb.setContractId(mgtDetailsVb.getContractId());
				mgtBalancesVb.setCustomerId(mgtDetailsVb.getCustomerId());
				mgtBalancesVb.setVisionOuc(mgtDetailsVb.getVisionOuc());
				mgtBalancesVb.setMrlLine(mgtDetailsVb.getMrlLine());
				mgtBalancesVb.setProduct(mgtDetailsVb.getProduct());
				mgtBalancesVb.setCountry(mgtDetailsVb.getCountry());
				mgtBalancesVb.setLeBook(mgtDetailsVb.getLeBook());
				mgtBalancesVb.setBalTypes(mgtDetailsVb.getBalTypes());
			}
		}
	}
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	@Override
	public ExceptionCode insertRecord(MgtHeadersVb vObject){
		//Override the method for not allowing the front end access.
		ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.STATUS_ZERO, "Error", "");
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(vObject.getMgtDetails());
		return exceptionCode;
	}
	@Override
	public ExceptionCode modifyRecord(MgtHeadersVb vObject){
		//Override the method for not allowing the front end access.
		ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.STATUS_ZERO, "Error", "");
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(vObject.getMgtDetails());
		return exceptionCode;
	}
	public ExceptionCode insertRecord(ExceptionCode vRequestObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MgtHeadersVb> deepCopy = new DeepCopy<MgtHeadersVb>();
		MgtHeadersVb clonedObject = null;
		try
		{
			MgtHeadersVb vObject =  (MgtHeadersVb)vRequestObject.getOtherInfo();
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			vObject.setActionId("SC"+getCurrentUserId());
			if(vObject.getBatchSequence() != null && vObject.getBatchSequence() == -1){
				vObject.setBatchSequence(null);
			}
			//Chk if any detail records are changed on the screen and insert in PGN table if any. 
			boolean isUpdaterequired = updateRecordModifier(vObject.getMgtDetails(), (List<MgtDetailsVb>)vRequestObject.getRequest());
			if (isUpdaterequired)
				insertIntoPgnDetails(vObject.getMgtDetails());
			//Check if the record already exists in DB
			exceptionCode = getScreenDao().doInsertRecord(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				return exceptionCode;
			}
			//Delete all the UPL records for the user
			getMgtHeadersDao().deleteUplRecordsForUser(vObject);
			//Insert UPL records for Headers, Details, Balances.
			exceptionCode = getMgtHeadersDao().insertUPLData(vObject, "Add");
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				return exceptionCode;
			}
			//Delete error records before calling validate procuder
			getMgtHeadersDao().deleteErrors(vObject);
			//Call Procuders for Validations.
			exceptionCode = getMgtHeadersDao().callProcudersForInsert(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getMgtDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}
	}
	public ExceptionCode modifyRecord(ExceptionCode vRequestObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MgtHeadersVb> deepCopy = new DeepCopy<MgtHeadersVb>();
		MgtHeadersVb clonedObject = null;
		try
		{
			MgtHeadersVb vObject =  (MgtHeadersVb)vRequestObject.getOtherInfo();
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			vObject.setActionId("SC"+getCurrentUserId());
			if(vObject.getBatchSequence() != null && vObject.getBatchSequence() == -1){
				vObject.setBatchSequence(null);
			}
			//Chk if any detail records are changed on the screen and insert in PGN table if any. 
			boolean isUpdaterequired = updateRecordModifier(vObject.getMgtDetails(), (List<MgtDetailsVb>)vRequestObject.getRequest());
			if (isUpdaterequired)
				insertIntoPgnDetails(vObject.getMgtDetails());
			
			//Delete all the UPL records for the user
			getMgtHeadersDao().deleteUplRecordsForUser(vObject);
			//Insert UPL records for Headers, Details, Balances.
			exceptionCode = getMgtHeadersDao().insertUPLData(vObject, "Modify");
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				return exceptionCode;
			}
			//Delete error records before calling validate procuder
			getMgtHeadersDao().deleteErrors(vObject);
			//Call Procuders for Validations.
			exceptionCode = getMgtHeadersDao().callProcudersForUpdate(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getMgtDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}
	}
	public ExceptionCode deleteRecord(ExceptionCode vRequestObject){
		ExceptionCode exceptionCode = null;
		DeepCopy<MgtHeadersVb> deepCopy = new DeepCopy<MgtHeadersVb>();
		MgtHeadersVb clonedObject = null;
		try{
			MgtHeadersVb vObject =  (MgtHeadersVb)vRequestObject.getOtherInfo();
			clonedObject = deepCopy.copy(vObject);
			getMgtHeadersDao().deleteUplRecordsForUser(vObject);
			
			boolean deleteEntireSet = true;
			if(vObject.getMgtDetails()!=null && !vObject.getMgtDetails().isEmpty()){
				for(MgtDetailsVb lMgtDetailsVb:vObject.getMgtDetails()){
					if(lMgtDetailsVb.isChecked()){
						deleteEntireSet = false;
						break;
					}
				}
			}
			if(deleteEntireSet){
				 exceptionCode = getMgtHeadersDao().deleteHeadersDetailsAndBalances(vObject);
				 if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					exceptionCode.setOtherInfo(clonedObject);
					exceptionCode.setResponse(vRequestObject.getRequest());
					return exceptionCode;
				 }else{
					exceptionCode.setOtherInfo(vObject);
					exceptionCode.setResponse(vObject.getMgtDetails());
					return exceptionCode;
				 }
			}
			exceptionCode = getMgtHeadersDao().doDeleteRecord(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				return exceptionCode;
			}
			//Validate No More required BCOZ we do not allow deletion of records if auth bals exists			
			getMgtHeadersDao().callProcedurePostValidationForTrans(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}
	}
	public ExceptionCode authorizeRecord(ExceptionCode vRequestObject)
	{
		ExceptionCode exceptionCode = null;
		DeepCopy<MgtHeadersVb> deepCopy = new DeepCopy<MgtHeadersVb>();
		MgtHeadersVb clonedObject = null;
		try{
			MgtHeadersVb vObject =  (MgtHeadersVb)vRequestObject.getOtherInfo();
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			vObject.setActionId("SC"+getCurrentUserId());
			
			exceptionCode = getMgtHeadersDao().isMakerAuthorizing(vObject,"0");
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				return exceptionCode;
			}
			getMgtHeadersDao().deleteUplRecordsForUser(vObject);
			exceptionCode = getMgtHeadersDao().insertPendingRecordsToUplForValidate(vObject);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				return exceptionCode;
			}
			exceptionCode = getMgtHeadersDao().doApproveForTransaction(vObject, true);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				MgtHeadersResultVb headerResultObject = (MgtHeadersResultVb) exceptionCode.getOtherInfo();
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				if(headerResultObject != null)
					exceptionCode.setErrorSevr(headerResultObject.getStatus());
				return exceptionCode;
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			MgtHeadersResultVb headerResultObject = (MgtHeadersResultVb) exceptionCode.getOtherInfo();
			if(headerResultObject != null)
				exceptionCode.setErrorSevr(headerResultObject.getStatus());
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}
	}
	public ExceptionCode authorizeByMonth(ExceptionCode vRequestObject)
	{
		ExceptionCode exceptionCode = null;
		DeepCopy<MgtHeadersVb> deepCopy = new DeepCopy<MgtHeadersVb>();
		MgtHeadersVb clonedObject = null;
		try{
			MgtHeadersVb vObject =  (MgtHeadersVb)vRequestObject.getOtherInfo();
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			vObject.setActionId("SC"+getCurrentUserId());
			getMgtHeadersDao().deleteUplRecordsForUser(vObject);
			exceptionCode = getMgtHeadersDao().isMakerAuthorizing(vObject, vObject.getMonth());
			if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				return exceptionCode;
			}
			
			exceptionCode = getMgtHeadersDao().insertPendingRecordsToUplByMonth(vObject);
			if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				return exceptionCode;
			}
			exceptionCode = getMgtHeadersDao().approveRecordByMonth(vObject);
			if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				return exceptionCode;
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(ExceptionCode vRequestObject){
		ExceptionCode exceptionCode = null;
		DeepCopy<MgtHeadersVb> deepCopy = new DeepCopy<MgtHeadersVb>();
		MgtHeadersVb clonedObject = null;
		try{
			MgtHeadersVb vObject =  (MgtHeadersVb)vRequestObject.getOtherInfo();
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			if(exceptionCode != null && exceptionCode.getErrorCode() == 1){
				vObject.setMgtHeadersStatus(40);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}
	}
	public ExceptionCode validateRecord(ExceptionCode vRequestObject){
		ExceptionCode exceptionCode = null;
		DeepCopy<MgtHeadersVb> deepCopy = new DeepCopy<MgtHeadersVb>();
		MgtHeadersVb clonedObject = null;
		try
		{
			MgtHeadersVb vObject =  (MgtHeadersVb)vRequestObject.getOtherInfo();
			vObject.setActionId("SC"+getCurrentUserId());
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			getMgtHeadersDao().deleteErrors(vObject);
			getMgtHeadersDao().deleteUplRecordsForUser(vObject);
			exceptionCode = getMgtHeadersDao().insertPendingRecordsToUplForValidate(vObject);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode.setOtherInfo(clonedObject);
				exceptionCode.setResponse(vRequestObject.getRequest());
				return exceptionCode;
			}
			exceptionCode = getMgtHeadersDao().doValidate(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(vRequestObject.getRequest());
			return exceptionCode;
		}
	}
	@Override
	protected void doSetDesctiptionsAfterQuery(MgtHeadersVb vObject) {
		if(ValidationUtil.isValidId(vObject.getLegalVehicle())){
			LegalVehiclesVb lLegalVehiclesVb = new LegalVehiclesVb();
			lLegalVehiclesVb.setRecordIndicator(0);
			lLegalVehiclesVb.setVerificationRequired(false);
			lLegalVehiclesVb.setLegalVehicle(vObject.getLegalVehicle());
			List<LegalVehiclesVb> lResult = getLegalVehiclesDao().getQueryResults(lLegalVehiclesVb, 0);
			if(lResult != null && !lResult.isEmpty()){
				vObject.setLegalVehicleDesc(lResult.get(0).getLvDescription());
			}
			lResult = null;
			lLegalVehiclesVb = null;
		}
		if(ValidationUtil.isValid(vObject.getUserResponsibility()) && !"0".equalsIgnoreCase(vObject.getUserResponsibility())){
			VisionUsersVb lVisionUser = new VisionUsersVb();
			lVisionUser.setRecordIndicator(0);
			lVisionUser.setVerificationRequired(false);
			lVisionUser.setVisionId(Integer.valueOf(vObject.getUserResponsibility()));
			List<VisionUsersVb> lResult = getVisionUsersDao().getQueryResults(lVisionUser, 0);
			if(lResult != null && !lResult.isEmpty()){
				vObject.setUserDesc(lResult.get(0).getUserName());
			}
			lResult = null;
			lVisionUser = null;
		}
	}
	private boolean updateRecordModifier(List<MgtDetailsVb> mgtDetails, List<MgtDetailsVb> sessionMgtDetails) {
		boolean isUpdateRequired = false;
		if (mgtDetails == null || mgtDetails.isEmpty())
			return isUpdateRequired;
		DeepCopy<MgtDetailsVb> lDeepCopy = new DeepCopy<MgtDetailsVb>();
		List<MgtDetailsVb> lMgtDetails = lDeepCopy.copyCollection(sessionMgtDetails);
		for (MgtDetailsVb lMgtDetailsVb : mgtDetails) {
			if (!ValidationUtil.isValidId(lMgtDetailsVb.getMaSequence()) || "0".equalsIgnoreCase(lMgtDetailsVb.getMaSequence())) {
				lMgtDetailsVb.setRecordModified(false);
				lMgtDetailsVb.setNewRecord(false);
				continue;
			}
			if (lMgtDetails == null || lMgtDetails.isEmpty()) {
				lMgtDetailsVb.setRecordModified(true);
				lMgtDetailsVb.setVisionSbuAt(3);
				isUpdateRequired = true;
			} else {
				for (MgtDetailsVb lMgtDetailsSessionVb : lMgtDetails) {
					if (compareKeyFields(lMgtDetailsVb, lMgtDetailsSessionVb) && !compare(lMgtDetailsVb, lMgtDetailsSessionVb)){
						lMgtDetailsVb.setRecordModified(true);
						lMgtDetailsVb.setVisionSbuAt(3);
						lMgtDetails.remove(lMgtDetailsSessionVb);
						isUpdateRequired = true;
						break;
					} else if(compareKeyFields(lMgtDetailsVb, lMgtDetailsSessionVb)) {
						lMgtDetailsVb.setRecordModified(false);
						lMgtDetails.remove(lMgtDetailsSessionVb);
						break;
					}
				}
			}
			if (lMgtDetailsVb.isNewRecord()){
				lMgtDetailsVb.setVisionSbuAt(3);
				isUpdateRequired = true;
			}
		}
		return isUpdateRequired;
	}
	private boolean compareKeyFields(MgtDetailsVb obj1,MgtDetailsVb obj2) {
		if(obj1.getYear() != null && obj1.getYear().equalsIgnoreCase(obj2.getYear()) 
					&& obj1.getMgtReference() !=null && obj1.getMgtReference().equalsIgnoreCase(obj2.getMgtReference())
					&& obj1.getMaSequence() != null && obj1.getMaSequence().equalsIgnoreCase(obj2.getMaSequence())){
			return true;
		}
		return false;
	}
	public boolean compare(MgtDetailsVb obj1, MgtDetailsVb obj2) {
		if(obj1.getYear() == null || !obj1.getYear().equalsIgnoreCase(obj2.getYear()) ||
				obj1.getMgtReference() == null || !obj1.getMgtReference().equalsIgnoreCase(obj2.getMgtReference()) ||
				obj1.getMaSequence() == null || !obj1.getMaSequence().equalsIgnoreCase(obj2.getMaSequence()) ||
				obj1.getVisionOuc()== null || !obj1.getVisionOuc().equalsIgnoreCase(obj2.getVisionOuc()) ||
				obj1.getMrlLine() == null || !obj1.getMrlLine().equalsIgnoreCase(obj2.getMrlLine()) ||
				obj1.getCountry() == null || !obj1.getCountry().equalsIgnoreCase(obj2.getCountry()) ||
				obj1.getLeBook()== null || !obj1.getLeBook().equalsIgnoreCase(obj2.getLeBook()) ||
				obj1.getCustomerId() == null || !obj1.getCustomerId().equalsIgnoreCase(obj2.getCustomerId()) ||
				obj1.getContractId() == null || !obj1.getContractId().equalsIgnoreCase(obj2.getContractId()) ||
				obj1.getProduct() == null || !obj1.getProduct().equalsIgnoreCase(obj2.getProduct()) ||
				obj1.getMisCurrency() == null || !obj1.getMisCurrency().equalsIgnoreCase(obj2.getMisCurrency()) ||
				(obj1.getOffsetSequence() == null && obj2.getOffsetSequence() != null) ||
				(obj1.getOffsetSequence() != null && !obj1.getOffsetSequence().equalsIgnoreCase(obj2.getOffsetSequence())) ||
				obj1.getMaInputType() == null || !obj1.getMaInputType().equalsIgnoreCase(obj2.getMaInputType()) ||
				obj1.getAccountOfficer() == null || !obj1.getAccountOfficer().equalsIgnoreCase(obj2.getAccountOfficer()) ||
				obj1.getVisionSbu() == null || !obj1.getVisionSbu().equalsIgnoreCase(obj2.getVisionSbu())){
			return false;
		}
		return true;
	}
	private void insertIntoPgnDetails(List<MgtDetailsVb> mgtDetails) {
		try {
			getMgtDetailsDao().insertPgnRecordsForUser(mgtDetails);
		} catch (Exception ex) {
			logger.error("Exception " + ex.getMessage());
			ex.printStackTrace();
		}
	}
    public ExceptionCode doUpload(String fileName, byte[] data) {
    	ExceptionCode exceptionCode  = null;
        try{
        	fileName = System.getProperty("java.io.tmpdir") + "/" + fileName;
            File f = new File(fileName);
            FileOutputStream fos = new FileOutputStream(f);  
            fos.write(data);
            fos.close();
        }catch(FileNotFoundException e){
        	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
        }catch(IOException e){
        	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
        }
        exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Upload", "");
		exceptionCode.setOtherInfo(fileName);
        return exceptionCode;
    }
    public ExceptionCode doUpload(MgtHeadersVb vObject) {
    	ExceptionCode exceptionCode  = null;
    	String fileName = vObject.getFileName();
        try{
        	File source = new File(fileName);
        	String fileName1 = fileName.substring(fileName.lastIndexOf("\\")+1, fileName.length());
        	fileName1 = vObject.getYear()+"_"+vObject.getMgtReference()+"_"+fileName1;
        	fileName = System.getProperty("java.io.tmpdir") + "\\" + fileName1;
        	File dest = new File(fileName);
        	FileUtils.copyFile(source, dest);
        }catch(FileNotFoundException e){
        	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
        }catch(IOException e){
        	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
        }
        exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Upload", "");
		exceptionCode.setOtherInfo(fileName);
        return exceptionCode;
    }	
    public MgtHeadersVb doDownload(MgtHeadersVb vObject) throws Exception{
/*		String fileName = System.getProperty("java.io.tmpdir") + "/" + vObject.getFileName();
		File file = new File(fileName);
		if(file.isFile()){
			BufferedReader bufferReader = new BufferedReader(new FileReader(file));
			StringBuilder stringBuilder = new StringBuilder();
			String str = "";
		    while ((str = bufferReader.readLine()) != null) {
		    	stringBuilder.append(str);
		    	stringBuilder.append(System.getProperty("line.separator"));
		    }
		    vObject.setMaAttachments(stringBuilder.toString());
		    bufferReader.close();
		    return vObject;
		}else{
			getMgtHeadersDao().readBlobFromDb(vObject);
		}*/
		getMgtHeadersDao().readBlobFromDb(vObject);		
		return vObject;
    }
    public MgtHeadersVb witeTofile(MgtHeadersVb mgtHeadersVb) throws IOException{
    	InputStream in = null;
		ByteArrayOutputStream out =null;
		OutputStream outputStream = null;
		try{
			String filePath = System.getProperty("java.io.tmpdir");
			String fileName = mgtHeadersVb.getFileName();
		    in = (InputStream) mgtHeadersVb.getFile().getInputStream();
		    out = new ByteArrayOutputStream();  
		    fileName = fileName.substring(fileName.lastIndexOf("\\")+1, fileName.length());
		    fileName = mgtHeadersVb.getYear()+"_"+mgtHeadersVb.getMgtReference()+"_"+fileName;
		    mgtHeadersVb.setFileName(fileName);
		    outputStream = new FileOutputStream(filePath+"\\"+fileName); 
		    int length = (int) fileName.length();  
		    int bufferSize = 1024;  
		    byte[] buffer = new byte[bufferSize];  
		    while ((length = in.read(buffer)) != -1) {  
		        out.write(buffer, 0, length);
		    }
		    out.writeTo(outputStream);
		    outputStream.flush();
		    outputStream.close();
		    out.flush();
		    out.close();
		    in.close();
		    return mgtHeadersVb;
		}catch(Exception ex){
			logger.error("witeTofile Errror : "+ex.getMessage());
			 outputStream.flush();
		    out.flush();
		    out.close();
		    in.close();			
		    return mgtHeadersVb;
		}
	}
    public MgtHeadersVb witeTofile1(MgtHeadersVb mgtHeadersVb) throws IOException{
    	InputStream in = null;
		ByteArrayOutputStream out =null;
		OutputStream outputStream = null;
		try{
			String filePath = System.getProperty("java.io.tmpdir");
			String fileName = mgtHeadersVb.getFile().getOriginalFilename();
		    in = mgtHeadersVb.getFile().getInputStream();
		    out = new ByteArrayOutputStream();  
		    fileName = fileName.substring(fileName.lastIndexOf("\\")+1, fileName.length());
		    fileName = mgtHeadersVb.getYear()+"_"+mgtHeadersVb.getMgtReference()+"_"+fileName;
		    outputStream = new FileOutputStream(filePath+"\\"+fileName); 
		    int length = (int) fileName.length();  
		    int bufferSize = 1024;  
		    byte[] buffer = new byte[bufferSize];  
		    while ((length = in.read(buffer)) != -1) {  
		        out.write(buffer, 0, length);
		    }
		    out.writeTo(outputStream);
		    outputStream.flush();
		    outputStream.close();
		    out.flush();
		    out.close();
		    in.close();
		    return mgtHeadersVb;
		}catch(Exception ex){
			logger.error("witeTofile Errror : "+ex.getMessage());
			 outputStream.flush();
		    out.flush();
		    out.close();
		    in.close();			
		    return mgtHeadersVb;
		}
	}
	public List<ReviewResultVb> reviewDetails(MgtDetailsVb vObject){
		try{
			List<MgtDetailsVb> approvedCollection = getMgtDetailsDao().getQueryResultsForReview(vObject,1);
			List<MgtDetailsVb> pendingCollection = getMgtDetailsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsDetails(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewBalances(MgtBalancesVb vObject){
		try{
			List<MgtBalancesVb> approvedCollection = getMgtBalancesDao().getQueryResultsForReview(vObject,1);
			List<MgtBalancesVb> pendingCollection = getMgtBalancesDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsBalances(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	private List<ReviewResultVb> transformToReviewResultsBalances(List<MgtBalancesVb> approvedCollection, List<MgtBalancesVb> pendingCollection){
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getMgtBalancesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getMgtBalancesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());
		lResult.add(lYear);
		ReviewResultVb lMgtReference = new ReviewResultVb(rsb.getString("mgtReference"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtReference(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtReference());
		lResult.add(lMgtReference);
		ReviewResultVb lMaSequence = new ReviewResultVb(rsb.getString("maSequence"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaSequence());
		lResult.add(lMaSequence);
		ReviewResultVb lMonth = new ReviewResultVb(rsb.getString("month"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMonth(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMonth());
		lResult.add(lMonth);
		ReviewResultVb lEopAmountLcy = new ReviewResultVb(rsb.getString("eopAmountLcy"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEopAmountLcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEopAmountLcy());
		lResult.add(lEopAmountLcy);
		ReviewResultVb lAvgAmountLcy = new ReviewResultVb(rsb.getString("avgAmountLcy"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAvgAmountLcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAvgAmountLcy());
		lResult.add(lAvgAmountLcy);
		ReviewResultVb lPlAmountLcy = new ReviewResultVb(rsb.getString("plAmountLcy"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlAmountLcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlAmountLcy());
		lResult.add(lPlAmountLcy);
		ReviewResultVb lPoolAmountLcy = new ReviewResultVb(rsb.getString("poolAmountLcy"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPoolAmountLcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPoolAmountLcy());
		lResult.add(lPoolAmountLcy);
		ReviewResultVb lTaxAmountLcy = new ReviewResultVb(rsb.getString("taxAmountLcy"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTaxAmountLcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTaxAmountLcy());
		lResult.add(lTaxAmountLcy);
		ReviewResultVb lEopAmount = new ReviewResultVb(rsb.getString("eopAmount"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEopAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEopAmount());
		lResult.add(lEopAmount);
		ReviewResultVb lAvgAmount = new ReviewResultVb(rsb.getString("avgAmount"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAvgAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAvgAmount());
		lResult.add(lAvgAmount);
		ReviewResultVb lPlAmount = new ReviewResultVb(rsb.getString("plAmount"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlAmount());
		lResult.add(lPlAmount);
		ReviewResultVb lPoolAmount = new ReviewResultVb(rsb.getString("poolAmount"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPoolAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPoolAmount());
		lResult.add(lPoolAmount);
		ReviewResultVb lTaxAmount = new ReviewResultVb(rsb.getString("taxAmount"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTaxAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTaxAmount());
		lResult.add(lTaxAmount);
		ReviewResultVb lMgtBalancesStatus = new ReviewResultVb(rsb.getString("mgtBalancesStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),pendingCollection.get(0).getMgtBalancesStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),approvedCollection.get(0).getMgtBalancesStatus()));
		lResult.add(lMgtBalancesStatus);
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
	private List<ReviewResultVb> transformToReviewResultsDetails(List<MgtDetailsVb> approvedCollection, List<MgtDetailsVb> pendingCollection){
		if(pendingCollection != null)
			getMgtDetailsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getMgtDetailsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());
		lResult.add(lYear);
		ReviewResultVb lMgtReference = new ReviewResultVb(rsb.getString("mgtReference"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtReference(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtReference());
		lResult.add(lMgtReference);
		ReviewResultVb lMaSequence = new ReviewResultVb(rsb.getString("maSequence"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaSequence());
		lResult.add(lMaSequence);
		ReviewResultVb lContractId = new ReviewResultVb(rsb.getString("ContractId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getContractId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getContractId());
		lResult.add(lContractId);
		ReviewResultVb lCustomerId = new ReviewResultVb(rsb.getString("customerId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerId());
		lResult.add(lCustomerId);
		ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOUC"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);
		ReviewResultVb lMrlLine = new ReviewResultVb(rsb.getString("mrlLine"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlLine());
		lResult.add(lMrlLine);
		ReviewResultVb lProduct = new ReviewResultVb(rsb.getString("product"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProduct());
		lResult.add(lProduct);
		ReviewResultVb lMisCurrency = new ReviewResultVb(rsb.getString("misCurrency"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMisCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMisCurrency());
		lResult.add(lMisCurrency);
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lOffsetSequence = new ReviewResultVb(rsb.getString("offsetSequence"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOffsetSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOffsetSequence());
		lResult.add(lOffsetSequence);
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
	protected List<ReviewResultVb> transformToReviewResults(List<MgtHeadersVb> approvedCollection, List<MgtHeadersVb> pendingCollection) {
    	ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getMgtHeadersDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getMgtHeadersDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ResourceBundle rsb = CommonUtils.getResourceManger();
    	ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());
		lResult.add(lYear);
		ReviewResultVb lMgtReference = new ReviewResultVb(rsb.getString("mgtReference"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtReference(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtReference());
		lResult.add(lMgtReference);
		ReviewResultVb lDescription = new ReviewResultVb(rsb.getString("description"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaDescription());
		lResult.add(lDescription);
		ReviewResultVb lMaNotes = new ReviewResultVb(rsb.getString("notes"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaNotes(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaNotes());
		lResult.add(lMaNotes);
		ReviewResultVb lFileName = new ReviewResultVb(rsb.getString("fileName"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFileName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFileName());
		lResult.add(lFileName);
		ReviewResultVb lDataType = new ReviewResultVb(rsb.getString("dataType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(1),pendingCollection.get(0).getDataType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(1),approvedCollection.get(0).getDataType()));
		lResult.add(lDataType);
		ReviewResultVb lMaSource = new ReviewResultVb(rsb.getString("maSource"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaSource(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaSource());
		lResult.add(lMaSource);
		ReviewResultVb lCurrency = new ReviewResultVb(rsb.getString("currency"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
		lResult.add(lCurrency);
		ReviewResultVb lUserResponsibility = new ReviewResultVb(rsb.getString("currency"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getUserResponsibility(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getUserResponsibility());
		lResult.add(lUserResponsibility);
		ReviewResultVb lLegalVehicle = new ReviewResultVb(rsb.getString("legalVehicle"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLegalVehicle(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLegalVehicle());
		lResult.add(lLegalVehicle);
		ReviewResultVb lMaReasonCode = new ReviewResultVb(rsb.getString("maReasonCode"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getMaReasonCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getMaReasonCode()));
		lResult.add(lMaReasonCode);
		ReviewResultVb lBatchSequence = new ReviewResultVb(rsb.getString("batchSequence"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBatchSequence() == -1?"":String.valueOf(pendingCollection.get(0).getBatchSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBatchSequence() == -1?"":String.valueOf(approvedCollection.get(0).getBatchSequence()));
		lResult.add(lBatchSequence);
		ReviewResultVb lUploadAllowed = new ReviewResultVb(rsb.getString("uploadAllowed"),"Y".equalsIgnoreCase(pendingCollection.get(0).getUploadAllowed())?rsb.getString("yes"):rsb.getString("no"),
				("Y".equalsIgnoreCase(approvedCollection.get(0).getUploadAllowed())?rsb.getString("yes"):rsb.getString("no")));
		lResult.add(lUploadAllowed);
		ReviewResultVb lMgtHeaderStatus = new ReviewResultVb(rsb.getString("mgtHeadersStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getMgtHeadersStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getMgtHeadersStatus()));
		lResult.add(lMgtHeaderStatus);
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
    private List<List<MgtValidationErrorsVb>> parseErrorsByTable(List<MgtValidationErrorsVb> arrList) {
    	List<List<MgtValidationErrorsVb>> lResult = new ArrayList<List<MgtValidationErrorsVb>>(4);
		List<MgtValidationErrorsVb> listMgtHeader = new ArrayList<MgtValidationErrorsVb>();
		List<MgtValidationErrorsVb> listMgtDetails = new ArrayList<MgtValidationErrorsVb>();
		List<MgtValidationErrorsVb> listMgtBalances = new ArrayList<MgtValidationErrorsVb>();
		List<MgtValidationErrorsVb> listMisc = new ArrayList<MgtValidationErrorsVb>();
		lResult.add(listMgtHeader);
		lResult.add(listMgtDetails);
		lResult.add(listMgtBalances);
		lResult.add(listMisc);
		if (arrList == null || arrList.size() == 0)
			return lResult;
		
		for (MgtValidationErrorsVb vObjectErrors : arrList) {
			if ("H".equalsIgnoreCase(vObjectErrors.getTableFlag())) {
				listMgtHeader.add(vObjectErrors);
			} else if ("D".equalsIgnoreCase(vObjectErrors.getTableFlag())) {
				listMgtDetails.add(vObjectErrors);
			} else if ("B".equalsIgnoreCase(vObjectErrors.getTableFlag())) {
				listMgtBalances.add(vObjectErrors);
			} else {
				listMisc.add(vObjectErrors);
			}
		}
		return lResult;
	}
	private void clearDataFromUplForUser() {
		try {
			MgtHeadersVb lMgtDetailsVb = new MgtHeadersVb();
			lMgtDetailsVb.setActionId("SC" + getCurrentUserId());
			getMgtHeadersDao().deleteUplRecordsForUser(lMgtDetailsVb);
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("MgtHeadersWb - clearDataFromUplForUser",ex);
		}
	}
	private void clearDataFromPgnForUser() {
		try {
			MgtHeadersVb lMgtDetailsVb = new MgtHeadersVb();
			lMgtDetailsVb.setActionId("SC" + getCurrentUserId());
			getMgtHeadersDao().deletePgnRecordsForUser(lMgtDetailsVb);
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("MgtHeadersWb - clearDataFromUplForUser",ex);
		}
	}
	private long getCurrentUserId(){
		return SessionContextHolder.getContext().getVisionId();
	}
	public MgtHeadersDao getMgtHeadersDao() {
		return mgtHeadersDao;
	}

	public void setMgtHeadersDao(MgtHeadersDao mgtHeadersDao) {
		this.mgtHeadersDao = mgtHeadersDao;
	}

	public MgtDetailsDao getMgtDetailsDao() {
		return mgtDetailsDao;
	}

	public void setMgtDetailsDao(MgtDetailsDao mgtDetailsDao) {
		this.mgtDetailsDao = mgtDetailsDao;
	}

	public MgtBalancesDao getMgtBalancesDao() {
		return mgtBalancesDao;
	}

	public void setMgtBalancesDao(MgtBalancesDao mgtBalancesDao) {
		this.mgtBalancesDao = mgtBalancesDao;
	}

	public LegalVehiclesDao getLegalVehiclesDao() {
		return legalVehiclesDao;
	}

	public void setLegalVehiclesDao(LegalVehiclesDao legalVehiclesDao) {
		this.legalVehiclesDao = legalVehiclesDao;
	}

	public VisionUsersDao getVisionUsersDao() {
		return visionUsersDao;
	}

	public void setVisionUsersDao(VisionUsersDao visionUsersDao) {
		this.visionUsersDao = visionUsersDao;
	}
}
