package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.LeBookDao;
import com.vision.dao.LeBookOffsetsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.LeBookOffsetsVb;
import com.vision.vb.LeBookVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class LeBookWb extends AbstractDynaWorkerBean<com.vision.vb.LeBookVb> {
	
	
	public static Logger logger = Logger.getLogger(LeBookWb.class);
	private LeBookDao leBookDao;
	private LeBookOffsetsDao leBookOffsetsDao;
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(39);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(24);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(25);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(26);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(32);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("LE_BOOK");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	@Override
	protected AbstractDao<LeBookVb> getScreenDao() {
		return leBookDao;
	}

	@Override
	protected void setAtNtValues(LeBookVb vObject) {
		vObject.setLebAttribute1At(24);
		vObject.setLebAttribute2At(25);
		vObject.setLebAttribute3At(26);
		vObject.setLebStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setMonthEndConversionNt(39);
		if(vObject.getLeBookOffsets() != null){
			for(LeBookOffsetsVb leBookOffsetsVb: vObject.getLeBookOffsets()){
				leBookOffsetsVb.setVisionSbuAt(3);
				leBookOffsetsVb.setOffsetTypeNt(32);
				leBookOffsetsVb.setRecordTypeNt(22);
				leBookOffsetsVb.setLebOffsetStatusNt(1);
				leBookOffsetsVb.setRecordIndicatorNt(7);
			}
		}
		
	}
	@Override
	public ExceptionCode getQueryResults(LeBookVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<LeBookVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()  && vObject.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			LeBookOffsetsVb offsetsVb = new LeBookOffsetsVb();
			offsetsVb.setTotalRows(vObject.getTotalRows());
			offsetsVb.setCurrentPage(vObject.getCurrentPage());
			offsetsVb.setCountry(vObject.getCountry());
			offsetsVb.setLeBook(vObject.getLeBook());
			offsetsVb.setVerificationRequired(vObject.isVerificationRequired());
			List<LeBookOffsetsVb> offsets = getLeBookOffsetsDao().getQueryResults(offsetsVb,1);
			LeBookVb vObjectTemp = collTemp.get(0);
			vObjectTemp.setTotalRows(offsetsVb.getTotalRows());
			vObjectTemp.setCurrentPage(offsetsVb.getCurrentPage());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			getLeBookOffsetsDao().setPendingRecordCount(vObjectTemp);
			getLeBookOffsetsDao().setOffsetRecordCount(vObjectTemp);
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(offsets);
			return exceptionCode;
		}
	}
	@Override
	protected void setVerifReqDeleteType(LeBookVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("LE_BOOK");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(LeBookVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LeBookVb> deepCopy = new DeepCopy<LeBookVb>();
		LeBookVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doUpdateApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doUpdateRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getLeBookOffsets());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getLeBookOffsets());
			return exceptionCode;
		}
	}
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	@Override
	public ExceptionCode insertRecord(LeBookVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LeBookVb> deepCopy = new DeepCopy<LeBookVb>();
		LeBookVb clonedObject = null;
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
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doInsertApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doInsertRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getLeBookOffsets());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getLeBookOffsets());
			return exceptionCode;
		}
	}
	/**
	 * Delete the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	@Override
	public ExceptionCode deleteRecord(LeBookVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LeBookVb> deepCopy = new DeepCopy<LeBookVb>();
		LeBookVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doDeleteApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doDeleteRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getLeBookOffsets());
			exceptionCode.setResponse(clonedObject.getLeBookOffsets());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(LeBookVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LeBookVb> deepCopy = new DeepCopy<LeBookVb>();
		LeBookVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getLeBookOffsets());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getLeBookOffsets());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(LeBookVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LeBookVb> deepCopy = new DeepCopy<LeBookVb>();
		LeBookVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getLeBookOffsets());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getLeBookOffsets());
			return exceptionCode;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<LeBookVb> approvedCollection, List<LeBookVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lLegalVehicle = new ReviewResultVb(rsb.getString("legalVehicle"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLegalVehicle(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLegalVehicle());
		lResult.add(lLegalVehicle);
		ReviewResultVb lLeBookDesc = new ReviewResultVb(rsb.getString("lebDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLebDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLebDescription());
		lResult.add(lLeBookDesc);
		ReviewResultVb lMapSourceLeBook = new ReviewResultVb(rsb.getString("mappingSourceLeBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMappingSourceLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMappingSourceLeBook());
		lResult.add(lMapSourceLeBook);
		ReviewResultVb lMeConversion = new ReviewResultVb(rsb.getString("meConversion"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getMonthEndConversion()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getMonthEndConversion()));
		lResult.add(lMeConversion);
		ReviewResultVb lMapTargetLeBook = new ReviewResultVb(rsb.getString("mappingTargetLEBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMappingTargetLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMappingTargetLeBook());
		lResult.add(lMapTargetLeBook);
		ReviewResultVb lLocalCcy = new ReviewResultVb(rsb.getString("localCcy"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLocalCcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLocalCcy());
		lResult.add(lLocalCcy);
		ReviewResultVb lLocalCcy2 = new ReviewResultVb(rsb.getString("localCcy")+" 2",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLocalCcy2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLocalCcy2());
		lResult.add(lLocalCcy2);
		ReviewResultVb lBookCcy = new ReviewResultVb(rsb.getString("bookCCY"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBookCcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBookCcy());
		lResult.add(lBookCcy);
		ReviewResultVb lReportingCcy = new ReviewResultVb(rsb.getString("reportingCCY"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReportingCcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReportingCcy());
		lResult.add(lReportingCcy);
		ReviewResultVb lDefaultOuc = new ReviewResultVb(rsb.getString("defaultOUC"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDefaultOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDefaultOuc());
		lResult.add(lDefaultOuc);
		ReviewResultVb lOucPrefix = new ReviewResultVb(rsb.getString("oucPrefix"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucPrefix(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucPrefix());
		lResult.add(lOucPrefix);
		ReviewResultVb lBsGlStart = new ReviewResultVb(rsb.getString("bsGLStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBsGlStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBsGlStart());
		lResult.add(lBsGlStart);
		ReviewResultVb lBsGlEnd = new ReviewResultVb(rsb.getString("bsGLEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBsGlEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBsGlEnd());
		lResult.add(lBsGlEnd);
		ReviewResultVb lPlGlStart = new ReviewResultVb(rsb.getString("plGlStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlGlStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlGlStart());
		lResult.add(lPlGlStart);
		ReviewResultVb lPlGlEnd = new ReviewResultVb(rsb.getString("plGlEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlGlEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlGlEnd());
		lResult.add(lPlGlEnd);
		ReviewResultVb lContGlStart = new ReviewResultVb(rsb.getString("contGLStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getContGlStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getContGlStart());
		lResult.add(lContGlStart);
		ReviewResultVb lContGlEnd = new ReviewResultVb(rsb.getString("contGLEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getContGlEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getContGlEnd());
		lResult.add(lContGlEnd);
		ReviewResultVb lAssetPlStart = new ReviewResultVb(rsb.getString("assetPLStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAssetPlStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAssetPlStart());
		lResult.add(lAssetPlStart);
		ReviewResultVb lAssetPlEnd = new ReviewResultVb(rsb.getString("assetPLEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAssetPlEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAssetPlEnd());
		lResult.add(lAssetPlEnd);
		ReviewResultVb lLiabilityPlStart = new ReviewResultVb(rsb.getString("liabilityPLStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLiabilityPlStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLiabilityPlStart());
		lResult.add(lLiabilityPlStart);
		ReviewResultVb lLiabilityPlEnd = new ReviewResultVb(rsb.getString("liabilityPLEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLiabilityPlEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLiabilityPlEnd());
		lResult.add(lLiabilityPlEnd);
		ReviewResultVb lGenericAssetPlGl = new ReviewResultVb(rsb.getString("genericAssetPLGL"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGenericAssetPlGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGenericAssetPlGl());
		lResult.add(lGenericAssetPlGl);
		ReviewResultVb lGenericLiabilityPlGl = new ReviewResultVb(rsb.getString("genericLiabilityPLGL"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGenericLiabilityPlGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGenericLiabilityPlGl());
		lResult.add(lGenericLiabilityPlGl);
		ReviewResultVb lMinorityInterestPercent = new ReviewResultVb(rsb.getString("minorityInterestPercent"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMinorityInterestPercent(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMinorityInterestPercent());
		lResult.add(lMinorityInterestPercent);
		ReviewResultVb lYearEndYtdPlGl = new ReviewResultVb(rsb.getString("yearEndYTDPLGL"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYearEndYtdPlGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYearEndYtdPlGl());
		lResult.add(lYearEndYtdPlGl);
		ReviewResultVb lMiYtdPlGl = new ReviewResultVb(rsb.getString("misYTDPLGL"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMiYtdPlGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMiYtdPlGl());
		lResult.add(lMiYtdPlGl);
		ReviewResultVb lYtdPlGl = new ReviewResultVb(rsb.getString("ytdPLGL"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYtdPlGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYtdPlGl());
		lResult.add(lYtdPlGl);
		ReviewResultVb lDataLoad = new ReviewResultVb(rsb.getString("dataLoad"),"Y".equalsIgnoreCase(pendingCollection.get(0).getDataLoad())?rsb.getString("yes"):rsb.getString("no"),
				("Y".equalsIgnoreCase(approvedCollection.get(0).getDataLoad())?rsb.getString("yes"):rsb.getString("no")));
		lResult.add(lDataLoad);
		ReviewResultVb lDinDataRequired = new ReviewResultVb(rsb.getString("financialDataRequired"),"Y".equalsIgnoreCase(pendingCollection.get(0).getFinancialDataRequired())?rsb.getString("yes"):rsb.getString("no"),
				("Y".equalsIgnoreCase(approvedCollection.get(0).getFinancialDataRequired())?rsb.getString("yes"):rsb.getString("no")));
		lResult.add(lDinDataRequired);
		ReviewResultVb lGenericOfficeAccount = new ReviewResultVb(rsb.getString("genericOfficeAccount"),"Y".equalsIgnoreCase(pendingCollection.get(0).getGenericOfficeAccount())?rsb.getString("yes"):rsb.getString("no"),
				("Y".equalsIgnoreCase(approvedCollection.get(0).getGenericOfficeAccount())?rsb.getString("yes"):rsb.getString("no")));
		lResult.add(lGenericOfficeAccount);
		ReviewResultVb lOucStartPosition = new ReviewResultVb(rsb.getString("oucstartPosition"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucStartPosition(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucStartPosition());
		lResult.add(lOucStartPosition);
		ReviewResultVb lOucNumOfChar = new ReviewResultVb(rsb.getString("oucNumOfChar"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOucNumOfChar(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOucNumOfChar());
		lResult.add(lOucNumOfChar);
		ReviewResultVb lLeBAttribute1 = new ReviewResultVb(rsb.getString("lebAttribute")+" 1",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getLebAttribute1()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getLebAttribute1()));
		lResult.add(lLeBAttribute1);
		ReviewResultVb lLeBAttribute2 = new ReviewResultVb(rsb.getString("lebAttribute")+" 2",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),pendingCollection.get(0).getLebAttribute2()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),approvedCollection.get(0).getLebAttribute2()));
		lResult.add(lLeBAttribute2);
		ReviewResultVb lLeBAttribute3 = new ReviewResultVb(rsb.getString("lebAttribute")+" 3",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(5),pendingCollection.get(0).getLebAttribute3()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(5),approvedCollection.get(0).getLebAttribute3()));
		lResult.add(lLeBAttribute3);
		ReviewResultVb lLeBStatus = new ReviewResultVb(rsb.getString("lebStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getLebStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getLebStatus()));
		lResult.add(lLeBStatus);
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
	public LeBookDao getLeBookDao() {
		return leBookDao;
	}

	public void setLeBookDao(LeBookDao leBookDao) {
		this.leBookDao = leBookDao;
	}

	public LeBookOffsetsDao getLeBookOffsetsDao() {
		return leBookOffsetsDao;
	}

	public void setLeBookOffsetsDao(LeBookOffsetsDao leBookOffsetsDao) {
		this.leBookOffsetsDao = leBookOffsetsDao;
	}
	public List<ReviewResultVb> reviewRecordChild(LeBookOffsetsVb vObject){
		try{
			List<LeBookOffsetsVb> approvedCollection = getLeBookOffsetsDao().getQueryResultsForReview(vObject,1);
			List<LeBookOffsetsVb> pendingCollection = getLeBookOffsetsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsChild(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	private List<ReviewResultVb> transformToReviewResultsChild(List<LeBookOffsetsVb> approvedCollection, List<LeBookOffsetsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getLeBookOffsetsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getLeBookOffsetsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lOffsetType = new ReviewResultVb(rsb.getString("offsetType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),pendingCollection.get(0).getOffsetType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),approvedCollection.get(0).getOffsetType()));
		lResult.add(lOffsetType);
		ReviewResultVb lContractId = new ReviewResultVb(rsb.getString("ContractId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getContractId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getContractId());
		lResult.add(lContractId);
		ReviewResultVb lCustomerId = new ReviewResultVb(rsb.getString("CustomerId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerId());
		lResult.add(lCustomerId);
		ReviewResultVb lBsGl = new ReviewResultVb(rsb.getString("bsGl"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBsGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBsGl());
		lResult.add(lBsGl);
		ReviewResultVb lPlGl = new ReviewResultVb(rsb.getString("plGL"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlGl());
		lResult.add(lPlGl);
		ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOUC"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);
		ReviewResultVb lVisionSbu = new ReviewResultVb(rsb.getString("visionSBU"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(7),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(7),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lVisionSbu);
		ReviewResultVb lAccountOfficer = new ReviewResultVb(rsb.getString("accountOfficer"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOfficer(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOfficer());
		lResult.add(lAccountOfficer);
		ReviewResultVb lOfficeAccount = new ReviewResultVb(rsb.getString("officeAccount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOfficeAccount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOfficeAccount());
		lResult.add(lOfficeAccount);
		ReviewResultVb lRecordType = new ReviewResultVb(rsb.getString("recordType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(8),pendingCollection.get(0).getRecordType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(8),approvedCollection.get(0).getRecordType()));
		lResult.add(lRecordType);
		ReviewResultVb lLeBStatus = new ReviewResultVb(rsb.getString("lebOffsetStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getLebOffsetStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getLebOffsetStatus()));
		lResult.add(lLeBStatus);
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
}
