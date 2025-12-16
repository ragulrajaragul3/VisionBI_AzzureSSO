package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPAccountsDlyDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPAccountsDlyVb;

public class DBPAccountsDlyWb extends AbstractDBPWorkerBean<DBPAccountsDlyVb>{
	private DBPAccountsDlyDao dbpAccountsDlyDao;
	public static Logger logger = Logger.getLogger(DBPAccountsDlyWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getDetailsPageLoadValues(DBPAccountsDlyVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(5);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(6); 
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(48);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(47);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(34);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(50);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(51);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(34);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(35);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(36);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(37);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(59);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(60);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(171);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(172);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(173);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(174);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);			
			ExceptionCode eCode = getQueryResultsForErrors(dObj);
			arrListLocal.add(eCode);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getQueryResultsForErrors(DBPAccountsDlyVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPAccountsDlyVb> collTemp = getDbpAccountsDlyDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Accounts Dly Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Accounts Dly Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultsForAccountsDly(DBPAccountsDlyVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPAccountsDlyVb> collTemp = getDbpAccountsDlyDao().getQueryResultsForAccountsDly(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Accounts Dly", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Accounts Dly", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ExceptionCode getQueryResults(DBPAccountsDlyVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPAccountsDlyVb> collTemp = getDbpAccountsDlyDao().getQueryResults(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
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
	@Override
	protected AbstractDao<DBPAccountsDlyVb> getScreenDao() {
		return dbpAccountsDlyDao;
	}

	@Override
	protected void setAtNtValues(DBPAccountsDlyVb object) {}

	@Override
	protected void setVerifReqDeleteType(DBPAccountsDlyVb object) {
		object.setVerificationRequired(false);
	}

	public DBPAccountsDlyDao getDbpAccountsDlyDao() {
		return dbpAccountsDlyDao;
	}

	public void setDbpAccountsDlyDao(DBPAccountsDlyDao dbpAccountsDlyDao) {
		this.dbpAccountsDlyDao = dbpAccountsDlyDao;
	}
	@Override
	protected  ExceptionCode doValidate(List<DBPAccountsDlyVb> vObjects){
		ExceptionCode exceptionCode = new ExceptionCode();
		for(DBPAccountsDlyVb vObject : vObjects){
			if(vObject.isChecked()){
				if("222".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAccountOfficer(vObject) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ACCOUNT_OFFICERS] for the Account No ["+vObject.getAccountNo()+"]"; 
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}
				if("170".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateVisionGl(vObject) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [GL_CODES] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}
				if("155".equalsIgnoreCase(vObject.getErrorCode())){
					if(ValidationUtil.isValid(vObject.getPoolCode()) && !(getDbpAccountsDlyDao().validatePoolCode(vObject) > 0)){
						String msg ="Country["+vObject.getCountry()+"] LE Book["+vObject.getLeBook()+"] Pool Code["+vObject.getPoolCode()+"] combination does not exists in POOL_CODES table.";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}
				if("074".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateCustomer(vObject) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMERS] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}
				if("032".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateCurrency(vObject) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CURRENCIES] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;			
					}
				}
				if("252".equalsIgnoreCase(vObject.getErrorCode())){
					if(ValidationUtil.isValid(vObject.getGlEnrichId())&& !(getDbpAccountsDlyDao().validateGlEnrichId(vObject) > 0)){
							String msg ="GL Enrich Id["+vObject.getGlEnrichId()+"] combination does not exists in GL_ENRICH_IDS table.";			
							exceptionCode.setErrorMsg(msg);
							return exceptionCode;				
					}
				}
				if("008-IBC".equalsIgnoreCase(vObject.getErrorCode())){		
					if(!(getDbpAccountsDlyDao().validateInterestBasis(vObject) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [NUM_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
				if("008-IBD".equalsIgnoreCase(vObject.getErrorCode())){		
					if(!(getDbpAccountsDlyDao().validateInterestBasis(vObject) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [NUM_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}		
				if("617".equalsIgnoreCase(vObject.getErrorCode())){		
					if(!(getDbpAccountsDlyDao().validateVisionOuc(vObject) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [OUC_CODES] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}		
				if("005-SAC".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,48) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
				if("005-MSU".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,3) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}		
				if("005-ACT".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,50) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}		
				if("384".equalsIgnoreCase(vObject.getErrorCode())){
					DBPAccountsDlyVb vDbObj = getDbpAccountsDlyDao().getAccountByAccNoAndCountryAndLebook(vObject).get(0);
					if("Y".equalsIgnoreCase(vDbObj.getGenericOfficeAccount())){
						if(Integer.parseInt(vObject.getCorrectvalue()) <= vDbObj.getAccountNo().length()){
							int startPos = Integer.parseInt(vObject.getCorrectvalue())-1;
							int endPos = 0;
							if(vDbObj.getOucNumOfChar() != null && (endPos = startPos + Integer.parseInt(vDbObj.getOucNumOfChar())) <= vDbObj.getAccountNo().length()){
								String trimmedAccountNo = vDbObj.getAccountNo().substring(startPos, endPos);
								if(!trimmedAccountNo.equals(vDbObj.getVisionOuc().substring(vDbObj.getVisionOuc().length()-4))){
									String msg ="Validation Failed for the Account No ["+vObject.getAccountNo()+"]. Calculated Value is not equal to last 4 characters of Vision OUC.";
									exceptionCode.setErrorMsg(msg);
									return exceptionCode;
								}else{
									
								}
							}else{							
								String msg ="Validation Failed for the Account No ["+vObject.getAccountNo()+"]. Ouc Number Of Characters should be less than or equal to Account Number characters Length.";
								exceptionCode.setErrorMsg(msg);
								return exceptionCode;
							}
						}else{
							String msg ="Validation Failed for the Account No ["+vObject.getAccountNo()+"]. Correct Value should be less than or equal to Account Number characters Length.";
							exceptionCode.setErrorMsg(msg);
							return exceptionCode;
						}
					}else{
						String msg ="Validation Failed for the Account No ["+vObject.getAccountNo()+"]. Genric Office Account should be 'Y'.";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}
				if("005-CUT".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,47) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}		
				if("005-AA1".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,34) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
				if("005-AA2".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,35) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
				if("005-AA3".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,36) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
				if("005_SCH".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,171) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
				if("005_CBOC1".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,172) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
				if("005_CBOC2".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,173) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
				if("005_CBOC3".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,174) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}if("005_SECC".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,59) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
				if("005_SSECC".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateAlphaSubTab(vObject,60) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
				if("617_COUC".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpAccountsDlyDao().validateVisionOuc(vObject) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [OUC_CODES] for the Account No ["+vObject.getAccountNo()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}
			}
		}
		return exceptionCode;
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecordAll(ExceptionCode pRequestCode, List<DBPAccountsDlyVb> vObjects){
		ExceptionCode exceptionCode  = null;
		DeepCopy<DBPAccountsDlyVb> deepCopy = new DeepCopy<DBPAccountsDlyVb>();
		List<DBPAccountsDlyVb> clonedObject = null;
		DBPAccountsDlyVb vObject = null;
		try{
			setAtNtValues(vObjects);
			vObject = (DBPAccountsDlyVb) pRequestCode.getOtherInfo();
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copyCollection(vObjects);
			doFormateData(vObjects);
			if(vObject.isUpdateAll())
				exceptionCode = getDbpAccountsDlyDao().bulkUpdate(vObjects.get(0));
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObjects);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}	
}
