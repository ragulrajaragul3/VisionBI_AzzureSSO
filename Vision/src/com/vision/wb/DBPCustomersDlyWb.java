package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPCustomersDlyDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.DeepCopy;
import com.vision.vb.DBPCustomersDlyVb;

public class DBPCustomersDlyWb extends AbstractDynaWorkerBean<DBPCustomersDlyVb>{
	private DBPCustomersDlyDao dbpCustomersDlyDao; 
	public DBPCustomersDlyDao getDbpCustomersDlyDao() {
		return dbpCustomersDlyDao;
	}
	public void setDbpCustomersDlyDao(DBPCustomersDlyDao dbpCustomersDlyDao) {
		this.dbpCustomersDlyDao = dbpCustomersDlyDao;
	}
	public static Logger logger = Logger.getLogger(DBPCustomersDlyWb.class);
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
	public ExceptionCode getQueryResults(DBPCustomersDlyVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPCustomersDlyVb> collTemp = getDbpCustomersDlyDao().getQueryResults(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Customers", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(collTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Customers", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ArrayList getDetailsPageLoadValues(DBPCustomersDlyVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1); //  status
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3); // Vision Sbu
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(41,"ALPHA_SUBTAB_DESCRIPTION"); // CB Org Code
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(42,"ALPHA_SUBTAB_DESCRIPTION"); // CB Eco Act Code
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(43); // Customer Id Type
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(40); // Customer Sex
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(44); // Credit Classification
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(45); // External Risk rating
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(46); // Obligor Risk Rating
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(49); // Related Party
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(47); // Customer Tiring
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(48); // Sales Acquisiontion Channel
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(51); // Customer Indicator
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(38); // Common city
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(39); // Common state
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
	public ExceptionCode getQueryResultsForErrors(DBPCustomersDlyVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPCustomersDlyVb> collTemp = getDbpCustomersDlyDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Customers Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Customers Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultsForCustomer(DBPCustomersDlyVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPCustomersDlyVb> collTemp = getDbpCustomersDlyDao().getQueryResultsForCustomer(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Customers", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Customers", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	@Override
	protected AbstractDao<DBPCustomersDlyVb> getScreenDao() {
		return dbpCustomersDlyDao;
	}

	@Override
	protected void setAtNtValues(DBPCustomersDlyVb object) {}

	@Override
	protected void setVerifReqDeleteType(DBPCustomersDlyVb object) {
		object.setVerificationRequired(false);
	}

	@Override
	protected  ExceptionCode doValidate(List<DBPCustomersDlyVb> vObjects){
		ExceptionCode exceptionCode = new ExceptionCode();
		for(DBPCustomersDlyVb vObject : vObjects){
			if(vObject.isChecked()){
				if("223".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAccountOfficer(vObject)> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ACCOUNT_OFFICERS] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("628".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateMAXIMOUC(vObject)> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [OUC_CODES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("250".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateNAICS(vObject)> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [NAICS_CODES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("003-DOM".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateCBDomicile(vObject.getCorrectvalue())> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [COUNTRIES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("003-NAT".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateCBDomicile(vObject.getCorrectvalue())> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [COUNTRIES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("003-RES".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateCBDomicile(vObject.getCorrectvalue())> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [COUNTRIES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("249-GLOB".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateGlobelCustomerId(vObject)> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("074-PRIM".equalsIgnoreCase(vObject.getErrorCode())){
					if((getDbpCustomersDlyDao().validatePrimaryCID(vObject) == 0) ){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMERS] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("074-PAR".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateParentCID(vObject)> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMERS] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("074-ULT".equalsIgnoreCase(vObject.getErrorCode())){
					if(!vObject.getCustomerId().equals(vObject.getUltimateParent()) && (getDbpCustomersDlyDao().validateUltimateParent(vObject)<= 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMERS] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("249-H1".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateCustomerHierarchys(vObject.getCorrectvalue())> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("249-H2".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateCustomerHierarchys(vObject.getCorrectvalue())> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("249-H3".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateCustomerHierarchys(vObject.getCorrectvalue())> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("249-ATT1".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateCustomerAttributes(vObject.getCorrectvalue())> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("249-ATT2".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateCustomerAttributes(vObject.getCorrectvalue())> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("249-ATT3".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateCustomerAttributes(vObject.getCorrectvalue())> 0)){
						String msg = "Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES] for the Customer Id ["+vObject.getCustomerId()+"]";
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;
					}
				}else if("005-MSU".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAlphaSubTab(vObject,3) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getCustomerId()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}else if("005-ORC".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAlphaSubTab(vObject,41) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getCustomerId()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}else if("005-EAC".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAlphaSubTab(vObject,42) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getCustomerId()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}else if("005-CIT".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAlphaSubTab(vObject,43) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getCustomerId()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}else if("005-CCL".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAlphaSubTab(vObject,44) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getCustomerId()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}else if("005-ERR".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAlphaSubTab(vObject,45) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getCustomerId()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}else if("005-ORR".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAlphaSubTab(vObject,46) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getCustomerId()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}else if("005-CTR".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAlphaSubTab(vObject,47) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getCustomerId()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}else if("005-SAC".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAlphaSubTab(vObject,48) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getCustomerId()+"]";			
						exceptionCode.setErrorMsg(msg);
						return exceptionCode;				
					}
				}else if("005-RPT".equalsIgnoreCase(vObject.getErrorCode())){
					if(!(getDbpCustomersDlyDao().validateAlphaSubTab(vObject,49) > 0)){
						String msg ="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB] for the Account No ["+vObject.getCustomerId()+"]";			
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
	public ExceptionCode modifyRecordAll(ExceptionCode pRequestCode, List<DBPCustomersDlyVb> vObjects){
		ExceptionCode exceptionCode  = null;
		DeepCopy<DBPCustomersDlyVb> deepCopy = new DeepCopy<DBPCustomersDlyVb>();
		List<DBPCustomersDlyVb> clonedObject = null;
		DBPCustomersDlyVb vObject = null;
		try{
			setAtNtValues(vObjects);
			vObject = (DBPCustomersDlyVb) pRequestCode.getOtherInfo();
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copyCollection(vObjects);
			doFormateData(vObjects);
			if(vObject.isUpdateAll())
				exceptionCode = getDbpCustomersDlyDao().bulkUpdate(vObjects.get(0));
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
