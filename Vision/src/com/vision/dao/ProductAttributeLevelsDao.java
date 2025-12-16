package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ProductAttributesVb;
public class ProductAttributeLevelsDao extends AbstractDao<ProductAttributeLevelsVb> {
	private ProductAttributesDao productAttributesDao;
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProductAttributeLevelsVb productAttributeLevelsVb = new ProductAttributeLevelsVb();
				productAttributeLevelsVb.setProductAttributeLevel(rs.getString("PRODUCT_ATTRIBUTE_LEVEL"));
				productAttributeLevelsVb.setProductAttrLevelDesc(rs.getString("PRODUCT_ATTRIBUTE_LEVEL_DESC"));
				return productAttributeLevelsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProductAttributeLevelsVb productAttributeLevelsVb = new ProductAttributeLevelsVb();
				productAttributeLevelsVb.setProductAttributeLevel(rs.getString("PRODUCT_ATTRIBUTE_LEVEL"));
				productAttributeLevelsVb.setProductAttributeLevelDesc(rs.getString("PRODUCT_ATTRIBUTE_LEVEL_DESC"));
				productAttributeLevelsVb.setProductAttLevelStatusNt(rs.getInt("PRODUCT_ATT_LEVEL_STATUS_NT"));
				productAttributeLevelsVb.setProductAttLevelStatus(rs.getInt("PRODUCT_ATT_LEVEL_STATUS"));
				productAttributeLevelsVb.setDbStatus(rs.getInt("PRODUCT_ATT_LEVEL_STATUS"));
				productAttributeLevelsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				productAttributeLevelsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				productAttributeLevelsVb.setMaker(rs.getInt("MAKER"));
				productAttributeLevelsVb.setVerifier(rs.getInt("VERIFIER"));
				productAttributeLevelsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				productAttributeLevelsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				productAttributeLevelsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return productAttributeLevelsVb;
			}
		};
		return mapper;
	}

	public List<ProductAttributeLevelsVb> getQueryPopupResults(ProductAttributeLevelsVb dObj){
		Vector<Object> vect = new Vector<Object>();
	      ProductAttributesVb dObjVb = dObj.getProductAttributesList().get(0);
	      StringBuffer strLevelApprove = new StringBuffer(" SELECT ATTL.PRODUCT_ATTRIBUTE_LEVEL, ATTL.PRODUCT_ATT_LEVEL_STATUS , ATTL.PRODUCT_ATTRIBUTE_LEVEL_DESC FROM PRODUCT_ATTRIBUTE_LEVELS ATTL ");
	      StringBuffer strLevelPend = new StringBuffer(" SELECT ATTL.PRODUCT_ATTRIBUTE_LEVEL, ATTL.PRODUCT_ATT_LEVEL_STATUS , ATTL.PRODUCT_ATTRIBUTE_LEVEL_DESC FROM PRODUCT_ATTRIBUTE_LEVELS_PEND ATTL ");
	      StringBuffer strAttApprove = new StringBuffer(" ");
	      StringBuffer strAttPend = new StringBuffer("  ");
	      String strAttAppFromCond = "SELECT DISTINCT ATT.PRODUCT_ATTRIBUTE_LEVEL, X.PRODUCT_ATTRIBUTE_LEVEL_DESC  FROM PRODUCT_ATTRIBUTES ATT";
	      String strAttPendFromCond = "SELECT DISTINCT ATT.PRODUCT_ATTRIBUTE_LEVEL, X.PRODUCT_ATTRIBUTE_LEVEL_DESC  FROM PRODUCT_ATTRIBUTES_PEND ATT";
	      String strLevelNotExists = " NOT EXISTS (SELECT 'X' FROM PRODUCT_ATTRIBUTE_LEVELS_PEND P WHERE P.PRODUCT_ATTRIBUTE_LEVEL=ATTL.PRODUCT_ATTRIBUTE_LEVEL) ";
	      String strAttNotExists = " NOT EXISTS (SELECT 'X' FROM PRODUCT_ATTRIBUTES_PEND P WHERE P.PRODUCT_ATTRIBUTE=ATT.PRODUCT_ATTRIBUTE) ";
	      String strSubQryJoinCond = " ATT.PRODUCT_ATTRIBUTE_LEVEL=X.PRODUCT_ATTRIBUTE_LEVEL";
	      
	      String orderBy=" ORDER BY PRODUCT_ATTRIBUTE_LEVEL";		
		try
		{

            if (dObj.getProductAttLevelStatus() != -1){
				vect.addElement(new Integer(dObj.getProductAttLevelStatus()));
				CommonUtils.addToQuery("ATTL.PRODUCT_ATT_LEVEL_STATUS = ?", strLevelApprove);
				CommonUtils.addToQuery("ATTL.PRODUCT_ATT_LEVEL_STATUS = ?", strLevelPend);
	        }
	        //check if the column [PRODUCT_ATTRIBUTE_LEVEL] should be included in the query
            if (ValidationUtil.isValid(dObj.getProductAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getProductAttributeLevel())){
					vect.addElement(new Integer(dObj.getProductAttributeLevel()));
					CommonUtils.addToQuery("ATTL.PRODUCT_ATTRIBUTE_LEVEL = ?", strLevelApprove);
					CommonUtils.addToQuery("ATTL.PRODUCT_ATTRIBUTE_LEVEL = ?", strLevelPend);
	        } 
	        //check if the column [PRODUCT_ATTRIBUTE_LEVEL_DESC] should be included in the query
			if (ValidationUtil.isValid(dObj.getProductAttributeLevelDesc())){
					vect.addElement("%" + dObj.getProductAttributeLevelDesc().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATTL.PRODUCT_ATTRIBUTE_LEVEL_DESC) LIKE ?", strLevelApprove);
					CommonUtils.addToQuery("UPPER(ATTL.PRODUCT_ATTRIBUTE_LEVEL_DESC) LIKE ?", strLevelPend);
	        }
	        
	        if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					vect.addElement(new Integer(0));
					CommonUtils.addToQuery("ATTL.RECORD_INDICATOR > ?", strLevelApprove);
					CommonUtils.addToQuery("ATTL.RECORD_INDICATOR > ?", strLevelPend);
				}else{
					vect.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("ATTL.RECORD_INDICATOR = ?", strLevelApprove);
					CommonUtils.addToQuery("ATTL.RECORD_INDICATOR = ?", strLevelPend);
				}
	        }
	        //check if the column [PRODUCT_ATTRIBUTE] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getProductAttribute())){
					vect.addElement("%" + dObjVb.getProductAttribute().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATT.PRODUCT_ATTRIBUTE) LIKE ?", strAttApprove);
					CommonUtils.addToQuery("UPPER(ATT.PRODUCT_ATTRIBUTE) LIKE ?", strAttPend);
	        }
	        if (dObjVb.getProductAttrStatus() != -1){
					vect.addElement(new Integer(dObjVb.getProductAttrStatus()));
					CommonUtils.addToQuery("ATT.PRODUCT_ATTR_STATUS = ?", strAttApprove);
					CommonUtils.addToQuery("ATT.PRODUCT_ATTR_STATUS = ?", strAttPend);
	        }
	        //check if the column [PRODUCT_ATTR_DESCRIPTION] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getProductAttrDescription())){
					vect.addElement("%" + dObjVb.getProductAttrDescription().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATT.PRODUCT_ATTR_DESCRIPTION) LIKE ?", strAttApprove);
					CommonUtils.addToQuery("UPPER(ATT.PRODUCT_ATTR_DESCRIPTION) LIKE ?", strAttPend);
	        }
	        //check if the column [PRODUCT_ATTR_SHORT_DESC] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getProductAttrShortDesc())){
	        		vect.addElement("%" + dObjVb.getProductAttrShortDesc().toUpperCase() + "%");
	        		CommonUtils.addToQuery("UPPER(ATT.PRODUCT_ATTR_SHORT_DESC) LIKE ?", strAttApprove);
	        		CommonUtils.addToQuery("UPPER(ATT.PRODUCT_ATTR_SHORT_DESC) LIKE ?", strAttPend);
	        }
	        //check if the column [PRODUCT_ATTR_TYPE] should be included in the query
	        if (dObjVb.getProductAttrType() != -1){
					vect.addElement(new Integer(dObjVb.getProductAttrType()));
	        		CommonUtils.addToQuery("ATT.PRODUCT_ATTR_TYPE = ?", strAttApprove);
	        		CommonUtils.addToQuery("ATT.PRODUCT_ATTR_TYPE = ?", strAttPend);
	        }
	        if (dObjVb.getRecordIndicator() != -1){
	              if (dObjVb.getRecordIndicator() > 3){
	                    vect.addElement(new Integer(0));
	            		CommonUtils.addToQuery("ATT.RECORD_INDICATOR > ?", strAttApprove);
	            		CommonUtils.addToQuery("ATT.RECORD_INDICATOR > ?", strAttPend);
	              }else{
	            	  	vect.addElement(new Integer(dObjVb.getRecordIndicator()));
	            		CommonUtils.addToQuery("ATT.RECORD_INDICATOR = ?", strAttApprove);
	            		CommonUtils.addToQuery("ATT.RECORD_INDICATOR = ?", strAttPend);
	              }
	        }
		}
		catch(Exception ex){
			ex.printStackTrace();
			if (vect != null)
				for(int i=0 ; i< vect.size(); i++)
					logger.error("objParams[" + i + "]" + vect.get(i).toString());
			return null;
		}
        if(dObj.isVerificationRequired()){
           CommonUtils.addToQuery(strLevelNotExists, strLevelApprove);
           StringBuffer lPendQuery1 = new StringBuffer(strAttAppFromCond +" ,("+ strLevelApprove +") X " + strAttApprove);
           CommonUtils.addToQuery(strAttNotExists, lPendQuery1);
           CommonUtils.addToQuery(strSubQryJoinCond, lPendQuery1);
           
           StringBuffer lPendQuery2 = new StringBuffer(strAttAppFromCond +" ,("+ strLevelPend +") X " + strAttApprove);
           CommonUtils.addToQuery(strAttNotExists, lPendQuery2);
           CommonUtils.addToQuery(strSubQryJoinCond, lPendQuery2);
           
           StringBuffer lPendQuery3 = new StringBuffer(strAttPendFromCond +" ,("+ strLevelApprove +") X " + strAttPend);
           CommonUtils.addToQuery(strSubQryJoinCond, lPendQuery3);

           StringBuffer lPendQuery4 = new StringBuffer(strAttPendFromCond +" ,("+ strLevelPend +") X " + strAttPend);
           CommonUtils.addToQuery(strSubQryJoinCond, lPendQuery4);
           StringBuffer lPendQuery = new StringBuffer(lPendQuery1+" UNION "+lPendQuery2);
           StringBuffer lAppoveQuery = new StringBuffer(lPendQuery3 + " UNION " + lPendQuery4);
           vect.addAll(vect);
           return getQueryPopupResultsGroup(dObj,lPendQuery, lAppoveQuery, new String(), orderBy, vect, getQueryPopupMapper());
      }else{
			//Main Select + Attribute From Cond + (Level Query) + 'Alias Name' + Join Cond + Approve Where Cond + Order
			StringBuffer lApproveQuery = new StringBuffer(strAttAppFromCond +" ,("+ strLevelApprove +") X " + strAttApprove);
			CommonUtils.addToQuery(strSubQryJoinCond, lApproveQuery);
			 return getQueryPopupResults(dObj,new StringBuffer(), lApproveQuery, null, orderBy, vect, getQueryPopupMapper());
      }
	}
	public List<ProductAttributeLevelsVb> getQueryResults(ProductAttributeLevelsVb dObj, int intStatus){
		setServiceDefaults();
		List<ProductAttributeLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.PRODUCT_ATTRIBUTE_LEVEL, " + 
			"TAppr.PRODUCT_ATTRIBUTE_LEVEL_DESC,TAppr.PRODUCT_ATT_LEVEL_STATUS_NT,TAppr.PRODUCT_ATT_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_ATTRIBUTE_LEVELS TAppr " + 
			"Where TAppr.PRODUCT_ATTRIBUTE_LEVEL = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.PRODUCT_ATTRIBUTE_LEVEL, " + 
			"TPend.PRODUCT_ATTRIBUTE_LEVEL_DESC,TPend.PRODUCT_ATT_LEVEL_STATUS_NT,TPend.PRODUCT_ATT_LEVEL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_ATTRIBUTE_LEVELS_PEND TPend " + 
			"Where TPend.PRODUCT_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getProductAttributeLevel());	//[PRODUCT_ATTRIBUTE_LEVEL]
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}	
	public List<ProductAttributeLevelsVb> getProductAttributeLevels(){
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.PRODUCT_ATTRIBUTE_LEVEL, " + 
			"TAppr.PRODUCT_ATTRIBUTE_LEVEL_DESC,TAppr.PRODUCT_ATT_LEVEL_STATUS_NT,TAppr.PRODUCT_ATT_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_ATTRIBUTE_LEVELS TAppr order by TAppr.PRODUCT_ATTRIBUTE_LEVEL");
		try
		{ 
			return getJdbcTemplate().query(strQueryAppr.toString(),getMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}	
	public List<ProductAttributeLevelsVb> getQueryResultsForReview(ProductAttributeLevelsVb dObj, int intStatus){

		List<ProductAttributeLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.PRODUCT_ATTRIBUTE_LEVEL, " + 
			"TAppr.PRODUCT_ATTRIBUTE_LEVEL_DESC,TAppr.PRODUCT_ATT_LEVEL_STATUS_NT,TAppr.PRODUCT_ATT_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_ATTRIBUTE_LEVELS TAppr " + 
			"Where TAppr.PRODUCT_ATTRIBUTE_LEVEL = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.PRODUCT_ATTRIBUTE_LEVEL, " + 
			"TPend.PRODUCT_ATTRIBUTE_LEVEL_DESC,TPend.PRODUCT_ATT_LEVEL_STATUS_NT,TPend.PRODUCT_ATT_LEVEL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_ATTRIBUTE_LEVELS_PEND TPend " + 
			"Where TPend.PRODUCT_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getProductAttributeLevel());	//[PRODUCT_ATTRIBUTE_LEVEL]
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	@Override
	protected List<ProductAttributeLevelsVb> selectApprovedRecord(ProductAttributeLevelsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<ProductAttributeLevelsVb> doSelectPendingRecord(ProductAttributeLevelsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "ProductAttributeLevels";
		serviceDesc = CommonUtils.getResourceManger().getString("productAttributeLevels");
		tableName = "PRODUCT_ATTRIBUTE_LEVELS";
		childTableName = "PRODUCT_ATTRIBUTE_LEVELS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(ProductAttributeLevelsVb records){return records.getProductAttLevelStatus();}

	@Override
	protected void setStatus(ProductAttributeLevelsVb vObject,int status){vObject.setProductAttLevelStatus(status);}

	@Override
	protected int doInsertionAppr(ProductAttributeLevelsVb vObject){
		String query = "Insert Into PRODUCT_ATTRIBUTE_LEVELS( " + 
		"PRODUCT_ATTRIBUTE_LEVEL, PRODUCT_ATTRIBUTE_LEVEL_DESC, PRODUCT_ATT_LEVEL_STATUS_NT, " + 
			" PRODUCT_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getProductAttributeLevel(), vObject.getProductAttributeLevelDesc(),
			 vObject.getProductAttLevelStatusNt(), vObject.getProductAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(ProductAttributeLevelsVb vObject){
		String query = "Insert Into PRODUCT_ATTRIBUTE_LEVELS_PEND( " + 
		"PRODUCT_ATTRIBUTE_LEVEL, PRODUCT_ATTRIBUTE_LEVEL_DESC, PRODUCT_ATT_LEVEL_STATUS_NT, " + 
			" PRODUCT_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getProductAttributeLevel(), vObject.getProductAttributeLevelDesc(),
			 vObject.getProductAttLevelStatusNt(), vObject.getProductAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(ProductAttributeLevelsVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			retVal = doInsertionUpl(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			//insertIntoUplTables
			if(vObject.getProductAttributesList() != null){
				for (ProductAttributesVb vObjectlocal: vObject.getProductAttributesList()) {
					if(!vObjectlocal.isChecked())continue;
					retVal = getProductAttributesDao().doInsertionUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			List<ProductAttributesVb> objCollection = null;
			if("Approve".equalsIgnoreCase(strCurrentOperation) && !isAttributeChecked(vObject.getProductAttributesList())){
				objCollection = getProductAttributesDao().getPendingRecordsByAttrLevel(vObject);
				if(objCollection != null && objCollection.size()>0){
					for (ProductAttributesVb object: objCollection) {
						object.setChecked(true);
						retVal = getProductAttributesDao().doInsertionUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
				
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	private boolean isAttributeChecked(List<ProductAttributesVb> collection){
		if(collection==null|| collection.size()==0)return false;
		for (ProductAttributesVb object:collection) {
			if(object.isChecked())return true;			
		}
		return false;
	}
	public int doInsertionUpl(ProductAttributeLevelsVb vObject){
		String query = "Insert Into PRODUCT_ATTRIBUTE_LEVELS_UPL( " + 
		"PRODUCT_ATTRIBUTE_LEVEL, PRODUCT_ATTRIBUTE_LEVEL_DESC, PRODUCT_ATT_LEVEL_STATUS_NT, " + 
			" PRODUCT_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getProductAttributeLevel(), vObject.getProductAttributeLevelDesc(),
			 vObject.getProductAttLevelStatusNt(), vObject.getProductAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(ProductAttributeLevelsVb vObject){
		String query = "Insert Into PRODUCT_ATTRIBUTE_LEVELS_PEND( " + 
		"PRODUCT_ATTRIBUTE_LEVEL, PRODUCT_ATTRIBUTE_LEVEL_DESC, PRODUCT_ATT_LEVEL_STATUS_NT, " + 
			" PRODUCT_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getProductAttributeLevel(), vObject.getProductAttributeLevelDesc(), 
			 vObject.getProductAttLevelStatusNt(), vObject.getProductAttLevelStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(ProductAttributeLevelsVb vObject){
		String query = "Update PRODUCT_ATTRIBUTE_LEVELS Set " + 
		"PRODUCT_ATTRIBUTE_LEVEL_DESC = ?, PRODUCT_ATT_LEVEL_STATUS_NT = ?, PRODUCT_ATT_LEVEL_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where PRODUCT_ATTRIBUTE_LEVEL = ? ";

		Object args[] = {vObject.getProductAttributeLevelDesc(), vObject.getProductAttLevelStatusNt(),
		 vObject.getProductAttLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getProductAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(ProductAttributeLevelsVb vObject){
		String query = "Update PRODUCT_ATTRIBUTE_LEVELS_PEND Set " + 
		"PRODUCT_ATTRIBUTE_LEVEL_DESC = ?, PRODUCT_ATT_LEVEL_STATUS_NT = ?, PRODUCT_ATT_LEVEL_STATUS = ?," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where PRODUCT_ATTRIBUTE_LEVEL = ? ";

		Object args[] = {vObject.getProductAttributeLevelDesc(), vObject.getProductAttLevelStatusNt(),  
		 vObject.getProductAttLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getProductAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(ProductAttributeLevelsVb vObject){
		String query = "Delete From PRODUCT_ATTRIBUTE_LEVELS Where " + 
		"PRODUCT_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getProductAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(ProductAttributeLevelsVb vObject){
		String query = "Delete From PRODUCT_ATTRIBUTE_LEVELS_PEND Where " + 
		"PRODUCT_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getProductAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(ProductAttributeLevelsVb vObject){
		String query = "Delete From PRODUCT_ATTRIBUTE_LEVELS_UPL Where " + 
		"PRODUCT_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getProductAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(ProductAttributeLevelsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " PRODUCT_ATTRIBUTE_LEVEL:" + vObject.getProductAttributeLevel();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}


	@Override
	protected String getAuditString(ProductAttributeLevelsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getProductAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getProductAttributeLevelDesc() != null)
				strAudit.append(vObject.getProductAttributeLevelDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getProductAttLevelStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getProductAttLevelStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicator());
			strAudit.append("!|#");
			strAudit.append(vObject.getMaker());
			strAudit.append("!|#");
			strAudit.append(vObject.getVerifier());
			strAudit.append("!|#");
			strAudit.append(vObject.getInternalStatus());
			strAudit.append("!|#");
			if(vObject.getDateLastModified() != null)
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateCreation() != null)
				strAudit.append(vObject.getDateCreation().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(ProductAttributeLevelsVb vObject) throws RuntimeCustomException  {
		List<ProductAttributeLevelsVb> collTemp = null;
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		ExceptionCode exceptionCode = null;
		ProductAttributeLevelsVb vObjectlocal = null;
		setServiceDefaults();
		boolean headerUpdate = false;
		vObject.setMaker(intCurrentUserId);
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<ProductAttributeLevelsVb>)collTemp).get(0);		
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(!compare(vObject,vObjectlocal)){
			headerUpdate = true;
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(intCurrentUserId);
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(ProductAttributesVb lObject : vObject.getProductAttributesList()){
			if(lObject.isChecked()){
				if(lObject.isNewRecord()){
					exceptionCode = getProductAttributesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getProductAttributesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}	
			}
		}
		if(headerUpdate){
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			exceptionCode = writeAuditLog(vObject, vObjectlocal);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		exceptionCode.setResponse(vObject.getProductAttributesList());
		return exceptionCode;
	}
	public ProductAttributesDao getProductAttributesDao() {
		return productAttributesDao;
	}
	public void setProductAttributesDao(ProductAttributesDao productAttributesDao) {
		this.productAttributesDao = productAttributesDao;
	}
	public boolean compare(ProductAttributeLevelsVb dbObject,ProductAttributeLevelsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(!"-1".equalsIgnoreCase(scrnObject.getProductAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getProductAttributeLevel()) && (scrnObject.getProductAttributeLevel().equalsIgnoreCase(dbObject.getProductAttributeLevel())))
		if(dbObject.getProductAttributeLevelDesc().equalsIgnoreCase(scrnObject.getProductAttributeLevelDesc()))
		if(dbObject.getProductAttLevelStatus() == scrnObject.getProductAttLevelStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(ProductAttributeLevelsVb vObject) throws RuntimeCustomException  {
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		List<ProductAttributeLevelsVb> collTemp = null;
		ProductAttributeLevelsVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
			vObjectlocal = ((ArrayList<ProductAttributeLevelsVb>)collTemp).get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());	
			// Check if the record is pending for deletion. If so return the error
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
				vObject.setVerifier(0);
				vObject.setInternalStatus(Constants.STATUS_INSERT);
				retVal = doUpdatePend(vObject);
			}else{
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				retVal = doUpdatePend(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}else{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);

			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			//This is required for Audit Trail.
			if (collTemp.size() > 0){
				vObjectlocal = ((ArrayList<ProductAttributeLevelsVb>)collTemp).get(0);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
			}
		    vObject.setDateCreation(vObjectlocal.getDateCreation());
		 // Record is there in approved, but not in pending.  So add it to pending
			if(!compare(vObject,vObjectlocal)){
			    vObject.setVerifier(0);
			    vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				retVal = doInsertionPendWithDc(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}			
		}
		for(ProductAttributesVb lObject : vObject.getProductAttributesList()){
			if(lObject.isChecked()){
				if(lObject.isNewRecord()){
					exceptionCode = getProductAttributesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal =  exceptionCode.getErrorCode();
				}else{
					exceptionCode = getProductAttributesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal =  exceptionCode.getErrorCode();
				}
			}
		}
		exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		exceptionCode.setResponse(vObject.getProductAttributesList());			
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(ProductAttributeLevelsVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		ExceptionCode exceptionCode = null;
		for(ProductAttributesVb lObject : vObject.getProductAttributesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getProductAttributesDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		exceptionCode.setResponse(vObject.getProductAttributesList());
		return exceptionCode;
	}

	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(ProductAttributeLevelsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		for(ProductAttributesVb lObject : vObject.getProductAttributesList()){
			if(lObject.isChecked()){
				exceptionCode = getProductAttributesDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		exceptionCode.setResponse(vObject.getProductAttributesList());		
		return exceptionCode;
	}
	@Override 
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doRejectForTransaction(ProductAttributeLevelsVb vObject)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Reject";
		setServiceDefaults();
		ExceptionCode exceptionCode;
		boolean isChildSelected = false;
		for(ProductAttributesVb lObject :vObject.getProductAttributesList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		if(isChildSelected){
			exceptionCode = doRejectChildRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getProductAttributesList());
			return exceptionCode;
		}else{
			exceptionCode = doRejectRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getProductAttributesList());			
			return exceptionCode;
		}
	}
	@Override
	public ExceptionCode doRejectRecord(ProductAttributeLevelsVb vObject)throws RuntimeCustomException {
		ProductAttributeLevelsVb vObjectlocal = null;
		List<ProductAttributeLevelsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		if ("Bulk Rejection".equalsIgnoreCase(strCurrentOperation) != true){
			strErrorDesc  = "";
			strCurrentOperation = "Reject";
		}
		try {
			if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 )
			    vObject.setRecordIndicator(0);
			    else
				   vObject.setRecordIndicator(-1);
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = ((ArrayList<ProductAttributeLevelsVb>)collTemp).get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			ProductAttributesVb dObj = new ProductAttributesVb();
			dObj.setProductAttributeLevel(vObject.getProductAttributeLevel());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductAttributesVb> paObject =  vObject.getProductAttributesList();
			paObject = (List<ProductAttributesVb>) getProductAttributesDao().getQueryPopupResults(dObj);			
			for(ProductAttributesVb lObject : paObject){
				exceptionCode = getProductAttributesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChild(lObject, (List<ProductAttributesVb>) vObject.getProductAttributesList());					
			}			
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setResponse(vObject.getProductAttributesList());
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}	
	private ExceptionCode doRejectChildRecord(ProductAttributeLevelsVb vObject)
	{
		ExceptionCode exceptionCode = null;
		try
		{
			for(ProductAttributesVb lObject : vObject.getProductAttributesList()){
				if(lObject.isChecked()){
					exceptionCode = getProductAttributesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
				return getResultObject(retVal);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage().trim();
			ex.printStackTrace();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}
	@Override 
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doApproveForTransaction(ProductAttributeLevelsVb vObject, boolean staticDelete)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Approve";
		setServiceDefaults();
		ExceptionCode exceptionCode;
		boolean isChildSelected = false;
		for(ProductAttributesVb lObject :vObject.getProductAttributesList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		if(isChildSelected){
			exceptionCode = doApproveChildRecord(vObject,staticDelete);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getProductAttributesList());
			return exceptionCode;
		}else{
			exceptionCode = doApproveRecord(vObject,staticDelete,isChildSelected);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getProductAttributesList());			
			return exceptionCode;
		}
	}
	public ExceptionCode doApproveRecord(ProductAttributeLevelsVb vObject, boolean staticDelete,boolean isChildSelected) throws RuntimeCustomException {
		ProductAttributeLevelsVb oldContents = null;
		ProductAttributeLevelsVb vObjectlocal = null;
		List<ProductAttributeLevelsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		if (strCurrentOperation.equalsIgnoreCase("Bulk Approval") != true){
			strErrorDesc  = "";
			strCurrentOperation = "Approve";
		}
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// See if such a pending request exists in the pending table
			vObject.setVerifier(this.intCurrentUserId);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}

			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = ((ArrayList<ProductAttributeLevelsVb>)collTemp).get(0);

			if (vObjectlocal.getMaker() == this.intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			List<ProductAttributesVb> paObject =  vObject.getProductAttributesList();
			if(!isChildSelected){
				ProductAttributesVb dObj = new ProductAttributesVb();
				dObj.setProductAttributeLevel(vObject.getProductAttributeLevel());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setRecordIndicator(4);
				paObject = (List<ProductAttributesVb>) getProductAttributesDao().getQueryPopupResults(dObj);
			}
			
			for(ProductAttributesVb lObject : paObject){
				if(lObject.isChecked() || isChildSelected ==false ){
					exceptionCode = getProductAttributesDao().doApproveRecord(lObject, staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					if(!isChildSelected){					
						updateRIofChild(lObject, (List<ProductAttributesVb>) vObject.getProductAttributesList());
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
			// If it's NOT addition, collect the existing record contents from the
			// Approved table and keep it aside, for writing audit information later.
			if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT){
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null || collTemp.isEmpty()){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				oldContents = ((ArrayList<ProductAttributeLevelsVb>)collTemp).get(0);
			}

			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){  // Add authorization
				// Write the contents of the Pending table record to the Approved table
				vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
				vObjectlocal.setVerifier(intCurrentUserId);
				retVal = doInsertionAppr(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}

				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				vObject.setDateCreation(systemDate);
				strApproveOperation = "Add";
			}else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_UPDATE){ // Modify authorization
			
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null || collTemp.isEmpty()){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}	

				// If record already exists in the approved table, reject the addition
				if (collTemp.size() > 0 ){
					//retVal = doUpdateAppr(vObjectlocal, MISConstants.ACTIVATE);
					vObjectlocal.setVerifier(this.intCurrentUserId);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					retVal = doUpdateAppr(vObjectlocal);
				}
				// Modify the existing contents of the record in Approved table
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Modify";
			}
			else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
				if(staticDelete){
					// Update the existing record status in the Approved table to delete 
					setStatus(vObjectlocal, Constants.PASSIVATE);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(intCurrentUserId);
					retVal = doUpdateAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					setStatus(vObject, Constants.PASSIVATE);
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);

				}else{
					// Delete the existing record from the Approved table 
					retVal = doDeleteAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}
				// Set the current operation to write to audit log
				strApproveOperation = "Delete";
			}
			else{
				exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
				throw buildRuntimeCustomException(exceptionCode);
			}	

			// Delete the record from the Pending table
			retVal = deletePendingRecord(vObjectlocal);

			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Set the internal status to Approved
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()){
				exceptionCode = writeAuditLog(null, oldContents);
				vObject.setRecordIndicator(-1);
			}
			else
				exceptionCode = writeAuditLog(vObjectlocal, oldContents);

			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	private ExceptionCode doApproveChildRecord(ProductAttributeLevelsVb vObject,boolean staticDelete)
	{
		ExceptionCode exceptionCode = null;
		try
		{
			for(ProductAttributesVb lObject : vObject.getProductAttributesList()){
				if(lObject.isChecked()){
					exceptionCode = getProductAttributesDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
				return getResultObject(retVal);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage().trim();
			ex.printStackTrace();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}
	private void updateRIofChild(ProductAttributesVb lObject , List<ProductAttributesVb>pObject ){
		if(lObject == null || pObject.size() == 0 ||  pObject == null || pObject.isEmpty()  )
		{
			return;
		}
		for(ProductAttributesVb aObject : pObject){
		  if(aObject.getProductAttribute().equalsIgnoreCase(lObject.getProductAttribute()))
		  {
			  aObject.setRecordIndicator(lObject.getRecordIndicator());
			  aObject.setProductAttrStatus(lObject.getProductAttrStatus());
			  aObject.setMaker(lObject.getMaker());
			  aObject.setVerifier(lObject.getVerifier());
		  }
		}
	}	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(ProductAttributeLevelsVb vObject) {
		try {
			deleteUplRecord(vObject);
			getProductAttributesDao().deleteUplRecord(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}
}