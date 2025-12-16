package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPFrlMemoMappingsDao;
import com.vision.dao.ProductAttributeLevelsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.DBPFrlMemoMappingsVb;
import com.vision.vb.ProductAttributeLevelsVb;

public class DBPFrlMemoMappingsWb extends AbstractDBPWorkerBean<DBPFrlMemoMappingsVb>{
	private DBPFrlMemoMappingsDao dbpFrlMemoMappingsDao;
	private ProductAttributeLevelsDao productAttributeLevelsDao;
	public ProductAttributeLevelsDao getProductAttributeLevelsDao() {
		return productAttributeLevelsDao;
	}
	public void setProductAttributeLevelsDao(
			ProductAttributeLevelsDao productAttributeLevelsDao) {
		this.productAttributeLevelsDao = productAttributeLevelsDao;
	}

	public static Logger logger = Logger.getLogger(DBPFrlMemoMappingsWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(24);
			arrListLocal.add(collTemp);			
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getDetailsPageLoadValues(DBPFrlMemoMappingsVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndNumSubTab(24,new int[]{1,2,3,4,11,12,15,60,90});//Bal_Type_NT - 24
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(24);//Source_Bal_Type_NT - 24
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(41, new int[]{0,2}, "ALPHA_SUBTAB_DESCRIPTION");//CB_Org_Code_AT -	41
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(42, new int[]{0,2}, "ALPHA_SUBTAB_DESCRIPTION");//CB_Economic_Act_Code_AT - 42
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndStatus(23, new int[]{0,2});//Source_Id_NT	- 23
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(82, new int[]{0,2}, "");//Issue_Category_AT	- 82
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(98, new int[]{0,2}, "");//Issue_Type_AT	- 98
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(84, new int[]{0,2}, "");//Issue_Portfolio_Type_AT - 84
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(83, new int[]{0,2}, "");//Quoted_Unquoted_AT - 83
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(85, new int[]{0,2}, "");//Issue_Govt_Nongov_AT - 85
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(86, new int[]{0,2}, "");//Issue_Market_Type_AT	- 86
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(90, new int[]{0,2}, "");//Fixed_Floating_Ind_AT	- 90
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(93, new int[]{0,2}, "");//Option_Type_AT -	93
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(94, new int[]{0,2}, "");//Put_Call_Ind_AT - 94
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(95, new int[]{0,2}, "");//Hedge_Trading_Ind_AT - 95
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(96, new int[]{0,2}, "");//Portfolio_Type_AT	- 96
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(31, new int[]{0,2}, "");//Contract_Attribute_1_AT - 31
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(32, new int[]{0,2}, "");//Contract_Attribute_2_AT - 32
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(33, new int[]{0,2}, "");//Contract_Attribute_3_AT - 33
			arrListLocal.add(collTemp);
			List<AlphaSubTabVb> currencyOperandAC = new ArrayList<AlphaSubTabVb>(2);
			AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("=");
			alphaSubTabVb.setAlphaSubTab("=");
			currencyOperandAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("!=");
			alphaSubTabVb.setAlphaSubTab("!=");
			currencyOperandAC.add(alphaSubTabVb);
			arrListLocal.add(currencyOperandAC);
			List<AlphaSubTabVb> domicleOperandAC = new ArrayList<AlphaSubTabVb>(2);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("=");
			alphaSubTabVb.setAlphaSubTab("=");
			domicleOperandAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("!=");
			alphaSubTabVb.setAlphaSubTab("!=");
			domicleOperandAC.add(alphaSubTabVb);
			arrListLocal.add(domicleOperandAC);
			List<AlphaSubTabVb> nationalityOperandAC = new ArrayList<AlphaSubTabVb>(2);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("=");
			alphaSubTabVb.setAlphaSubTab("=");
			nationalityOperandAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("!=");
			alphaSubTabVb.setAlphaSubTab("!=");
			nationalityOperandAC.add(alphaSubTabVb);
			arrListLocal.add(nationalityOperandAC);
			List<AlphaSubTabVb> residencyOperandAC = new ArrayList<AlphaSubTabVb>(2);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("=");
			alphaSubTabVb.setAlphaSubTab("=");
			residencyOperandAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("!=");
			alphaSubTabVb.setAlphaSubTab("!=");
			residencyOperandAC.add(alphaSubTabVb);
			arrListLocal.add(residencyOperandAC);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<ProductAttributeLevelsVb> list  = getProductAttributeLevelsDao().getProductAttributeLevels();
			for(ProductAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getProductAttributeLevel());
				vObject.setDescription(lObject.getProductAttributeLevel()+" - "+lObject.getProductAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(172); 
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(173);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(174); 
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
	public ExceptionCode getQueryResultsForErrors(DBPFrlMemoMappingsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPFrlMemoMappingsVb> collTemp = getDbpFrlMemoMappingsDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP FRL Memo Mappings Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP FRL Memo Mappings Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultsForFrlMemoMappings(DBPFrlMemoMappingsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPFrlMemoMappingsVb> collTemp = getDbpFrlMemoMappingsDao().getQueryResultsForFrlMemoMappings(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP FRL Memo Mappings Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP FRL Memo Mappings Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	@Override
	protected AbstractDao<DBPFrlMemoMappingsVb> getScreenDao() {
		return dbpFrlMemoMappingsDao;
	}

	@Override
	protected void setAtNtValues(DBPFrlMemoMappingsVb object) {}

	@Override
	protected void setVerifReqDeleteType(DBPFrlMemoMappingsVb object) {
		object.setVerificationRequired(false);
	}

	public DBPFrlMemoMappingsDao getDbpFrlMemoMappingsDao() {
		return dbpFrlMemoMappingsDao;
	}

	public void setDbpFrlMemoMappingsDao(DBPFrlMemoMappingsDao dbpFrlMemoMappingsDao) {
		this.dbpFrlMemoMappingsDao = dbpFrlMemoMappingsDao;
	}

}
