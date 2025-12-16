package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;
import org.springframework.jdbc.UncategorizedSQLException;

import com.vision.dao.AbstractDao;
import com.vision.dao.TableColumnsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TableColumnsVb;

public class TableColumnsWb extends AbstractDynaWorkerBean<TableColumnsVb> {
	
	protected String strErrorDesc = "";
	protected String strCurrentOperation = ""; 
	protected String strApproveOperation = "";//Current operation for Audit purpose
	
	public TableColumnsDao getTableColumnsDao() {
		return tableColumnsDao;
	}
	public void setTableColumnsDao(TableColumnsDao tableColumnsDao) {
		this.tableColumnsDao = tableColumnsDao;
	}
	private TableColumnsDao tableColumnsDao;
	
	public static Logger logger = Logger.getLogger(TableColumnsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1013);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1088); 
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1115);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1183);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("Vision_DBP_COLUMNS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getQueryResultsrowcol(TableColumnsVb vObject) {
		ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(),
				Constants.SUCCESSFUL_OPERATION, "Query", "");
		DeepCopy<TableColumnsVb> deepCopy = new DeepCopy<TableColumnsVb>();
		TableColumnsVb clonedObject = null;
		try {
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			List<TableColumnsVb> rowcoldatalist = getTableColumnsDao().doResultsrowcolForTransaction(vObject);
			exceptionCode.setResponse(rowcoldatalist);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		} catch (RuntimeCustomException rex) {
			logger.error("Exception in getting the rowcol " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	@Override
	protected  List<ReviewResultVb> transformToReviewResults(List<TableColumnsVb> approvedCollection, List<TableColumnsVb> pendingCollection) {
		ResourceBundle rsb=CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb ltableName = new ReviewResultVb(rsb.getString("tableName"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTableName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTableName());
		lResult.add(ltableName);
		ReviewResultVb lColSeq = new ReviewResultVb(rsb.getString("sequence"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getColSeq(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getColSeq());
		lResult.add(lColSeq);
		ReviewResultVb lColName = new ReviewResultVb(rsb.getString("columnName"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getColName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getColName());
		lResult.add(lColName);
		ReviewResultVb lColDesc = new ReviewResultVb(rsb.getString("description"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getColDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getColDesc());
		lResult.add(lColDesc);
		ReviewResultVb lPrimaryKey = new ReviewResultVb(rsb.getString("primaryKey"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPrimaryKey(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPrimaryKey());
		lResult.add(lPrimaryKey);
		ReviewResultVb lManFlag = new ReviewResultVb(rsb.getString("mandatory"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), pendingCollection.get(0).getManFlag()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), approvedCollection.get(0).getManFlag()));
		lResult.add(lManFlag);
		ReviewResultVb lValRuleId = new ReviewResultVb(rsb.getString("valRuleId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getValRuleId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getValRuleId());
		lResult.add(lValRuleId);
		ReviewResultVb lMacMap = new ReviewResultVb(rsb.getString("macroMappings"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getHidMacMap(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getHidMacMap());
		lResult.add(lMacMap);
		ReviewResultVb lLookUpTable = new ReviewResultVb(rsb.getString("lookUpTable"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLookUpTable(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLookUpTable());
		lResult.add(lLookUpTable);
		ReviewResultVb lLookUpDataLoad = new ReviewResultVb(rsb.getString("lookUpDataLoading"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getLookUpDataLoad()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getLookUpDataLoad()));
		lResult.add(lLookUpDataLoad);
		ReviewResultVb lDefValue = new ReviewResultVb(rsb.getString("defaultValue"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDefValue(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDefValue());
		lResult.add(lDefValue);
		ReviewResultVb lInValValue = new ReviewResultVb(rsb.getString("invalidValue"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInValValue(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInValValue());
		lResult.add(lInValValue);
		ReviewResultVb lValueTrimFlag = new ReviewResultVb(rsb.getString("valueTrimFlag"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),pendingCollection.get(0).getValueTrim()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),approvedCollection.get(0).getValueTrim()));
		lResult.add(lValueTrimFlag);
		ReviewResultVb lEffectiveDate = new ReviewResultVb(rsb.getString("effectiveDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEffectiveDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEffectiveDate());
		lResult.add(lEffectiveDate);
		ReviewResultVb lEnableAudit = new ReviewResultVb(rsb.getString("txtEnableAudit"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEnableAudit(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEnableAudit());
		lResult.add(lEnableAudit);
		ReviewResultVb lTableColumnStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getTableColumnStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getTableColumnStatus()));
		lResult.add(lTableColumnStatus);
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
	protected void setAtNtValues(TableColumnsVb vObject) {
		vObject.setTableColumnStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setLookUpDataLoadAt(1088);
		vObject.setValueTrimAt(1183);
	}
	@Override
	protected void setVerifReqDeleteType(TableColumnsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("Vision_DBP_COLUMNS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected AbstractDao<TableColumnsVb> getScreenDao() {
		return tableColumnsDao;
	}
	public ArrayList getColumnList(TableColumnsVb tableColumnsVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getTableColumnsDao().findTableColumns(tableColumnsVb);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getMacroMappingsParam(TableColumnsVb tableColumnsVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getTableColumnsDao().findMacroMappingsParam(tableColumnsVb);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	public List getValidationRuleIdDesc(TableColumnsVb tableColumnsVb){
		List collTemp = null;
		try{
			collTemp = getTableColumnsDao().findValidationRuleIdDesc(tableColumnsVb);
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
}
