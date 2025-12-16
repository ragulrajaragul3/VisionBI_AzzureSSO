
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
import com.vision.vb.CustomerAttributeLevelsVb;
import com.vision.vb.CustomerAttributesVb;

public class CustomerAttributeLevelsDao extends AbstractDao<CustomerAttributeLevelsVb> {
	private CustomerAttributesDao customerAttributesDao;
	
	public CustomerAttributesDao getCustomerAttributesDao() {
		return customerAttributesDao;
	}
	public void setCustomerAttributesDao(CustomerAttributesDao customerAttributesDao) {
		this.customerAttributesDao = customerAttributesDao;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CustomerAttributeLevelsVb customerAttributeLevelsVb = new CustomerAttributeLevelsVb();
				customerAttributeLevelsVb.setCustomerAttributeLevel(rs.getString("CUSTOMER_ATTRIBUTE_LEVEL"));
				customerAttributeLevelsVb.setCustomerAttrLevelDesc(rs.getString("CUSTOMER_ATTRIBUTE_LEVEL_DESC"));
				return customerAttributeLevelsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CustomerAttributeLevelsVb customerAttributeLevelsVb = new CustomerAttributeLevelsVb();
				customerAttributeLevelsVb.setCustomerAttributeLevel(rs.getString("CUSTOMER_ATTRIBUTE_LEVEL"));
				customerAttributeLevelsVb.setCustomerAttributeLevelDesc(rs.getString("CUSTOMER_ATTRIBUTE_LEVEL_DESC"));
				customerAttributeLevelsVb.setCustomerAttLevelStatusNt(rs.getInt("CUSTOMER_ATT_LEVEL_STATUS_NT"));
				customerAttributeLevelsVb.setCustomerAttLevelStatus(rs.getInt("CUSTOMER_ATT_LEVEL_STATUS"));
				customerAttributeLevelsVb.setDbStatus(rs.getInt("CUSTOMER_ATT_LEVEL_STATUS"));
				customerAttributeLevelsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				customerAttributeLevelsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				customerAttributeLevelsVb.setMaker(rs.getInt("MAKER"));
				customerAttributeLevelsVb.setVerifier(rs.getInt("VERIFIER"));
				customerAttributeLevelsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				customerAttributeLevelsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				customerAttributeLevelsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return customerAttributeLevelsVb;
			}
		};
		return mapper;
	}

	public List<CustomerAttributeLevelsVb> getQueryPopupResults(CustomerAttributeLevelsVb dObj){
		Vector<Object> vect = new Vector<Object>();
	      CustomerAttributesVb dObjVb = dObj.getCustomerAttributesList().get(0);
	      StringBuffer strLevelApprove = new StringBuffer(" SELECT ATTL.CUSTOMER_ATTRIBUTE_LEVEL, ATTL.CUSTOMER_ATT_LEVEL_STATUS , ATTL.CUSTOMER_ATTRIBUTE_LEVEL_DESC FROM CUSTOMER_ATTRIBUTE_LEVELS ATTL ");
	      StringBuffer strLevelPend = new StringBuffer(" SELECT ATTL.CUSTOMER_ATTRIBUTE_LEVEL, ATTL.CUSTOMER_ATT_LEVEL_STATUS , ATTL.CUSTOMER_ATTRIBUTE_LEVEL_DESC FROM CUSTOMER_ATTRIBUTE_LEVELS_PEND ATTL ");
	      StringBuffer strAttApprove = new StringBuffer(" ");
	      StringBuffer strAttPend = new StringBuffer("  ");
	      String strAttAppFromCond = "SELECT DISTINCT ATT.CUSTOMER_ATTRIBUTE_LEVEL, X.CUSTOMER_ATTRIBUTE_LEVEL_DESC  FROM CUSTOMER_ATTRIBUTES ATT";
	      String strAttPendFromCond = "SELECT DISTINCT ATT.CUSTOMER_ATTRIBUTE_LEVEL, X.CUSTOMER_ATTRIBUTE_LEVEL_DESC  FROM CUSTOMER_ATTRIBUTES_PEND ATT";
	      String strLevelNotExists = " NOT EXISTS (SELECT 'X' FROM CUSTOMER_ATTRIBUTE_LEVELS_PEND P WHERE P.CUSTOMER_ATTRIBUTE_LEVEL=ATTL.CUSTOMER_ATTRIBUTE_LEVEL) ";
	      String strAttNotExists = " NOT EXISTS (SELECT 'X' FROM CUSTOMER_ATTRIBUTES_PEND P WHERE P.CUSTOMER_ATTRIBUTE=ATT.CUSTOMER_ATTRIBUTE) ";
	      String strSubQryJoinCond = " ATT.CUSTOMER_ATTRIBUTE_LEVEL=X.CUSTOMER_ATTRIBUTE_LEVEL";
	      
	      String orderBy=" ORDER BY CUSTOMER_ATTRIBUTE_LEVEL";		
		try
		{

            if (dObj.getCustomerAttLevelStatus() != -1){
				vect.addElement(new Integer(dObj.getCustomerAttLevelStatus()));
				CommonUtils.addToQuery("ATTL.CUSTOMER_ATT_LEVEL_STATUS = ?", strLevelApprove);
				CommonUtils.addToQuery("ATTL.CUSTOMER_ATT_LEVEL_STATUS = ?", strLevelPend);
	        }
	        //check if the column [CUSTOMER_ATTRIBUTE_LEVEL] should be included in the query
            if (ValidationUtil.isValid(dObj.getCustomerAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getCustomerAttributeLevel())){
					vect.addElement(new Integer(dObj.getCustomerAttributeLevel()));
					CommonUtils.addToQuery("ATTL.CUSTOMER_ATTRIBUTE_LEVEL = ?", strLevelApprove);
					CommonUtils.addToQuery("ATTL.CUSTOMER_ATTRIBUTE_LEVEL = ?", strLevelPend);
	        } 
	        //check if the column [CUSTOMER_ATTRIBUTE_LEVEL_DESC] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerAttributeLevelDesc())){
					vect.addElement("%" + dObj.getCustomerAttributeLevelDesc().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATTL.CUSTOMER_ATTRIBUTE_LEVEL_DESC) LIKE ?", strLevelApprove);
					CommonUtils.addToQuery("UPPER(ATTL.CUSTOMER_ATTRIBUTE_LEVEL_DESC) LIKE ?", strLevelPend);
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
	        //check if the column [CUSTOMER_ATTRIBUTE] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getCustomerAttribute())){
					vect.addElement("%" + dObjVb.getCustomerAttribute().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATT.CUSTOMER_ATTRIBUTE) LIKE ?", strAttApprove);
					CommonUtils.addToQuery("UPPER(ATT.CUSTOMER_ATTRIBUTE) LIKE ?", strAttPend);
	        }
	        if (dObjVb.getCustomerAttrStatus() != -1){
					vect.addElement(new Integer(dObjVb.getCustomerAttrStatus()));
					CommonUtils.addToQuery("ATT.CUSTOMER_ATT_STATUS = ?", strAttApprove);
					CommonUtils.addToQuery("ATT.CUSTOMER_ATT_STATUS = ?", strAttPend);
	        }
	        //check if the column [CUSTOMER_ATTRIBUTE_DESCRIPTION] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getCustomerAttrDescription())){
					vect.addElement("%" + dObjVb.getCustomerAttrDescription().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATT.CUSTOMER_ATTRIBUTE_NAME) LIKE ?", strAttApprove);
					CommonUtils.addToQuery("UPPER(ATT.CUSTOMER_ATTRIBUTE_NAME) LIKE ?", strAttPend);
	        }
	        //check if the column [CUSTOMER_ATTRIBUTE_SHORT_DESC] should be included in the query
	        /*if (ValidationUtil.isValid(dObjVb.getCustomerAttrShortDesc())){
	        		vect.addElement("%" + dObjVb.getCustomerAttrShortDesc().toUpperCase() + "%");
	        		CommonUtils.addToQuery("UPPER(ATT.CUSTOMER_ATTRIBUTE_SHORT_DESC) LIKE ?", strAttApprove);
	        		CommonUtils.addToQuery("UPPER(ATT.CUSTOMER_ATTRIBUTE_SHORT_DESC) LIKE ?", strAttPend);
	        }*/
	        //check if the column [CUSTOMER_ATTRIBUTE_TYPE] should be included in the query
	        if (dObjVb.getCustomerAttrType() != -1){
					vect.addElement(new Integer(dObjVb.getCustomerAttrType()));
	        		CommonUtils.addToQuery("ATT.CUSTOMER_ATTRIBUTE_TYPE = ?", strAttApprove);
	        		CommonUtils.addToQuery("ATT.CUSTOMER_ATTRIBUTE_TYPE = ?", strAttPend);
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
	public List<CustomerAttributeLevelsVb> getQueryResults(CustomerAttributeLevelsVb dObj, int intStatus){
		setServiceDefaults();
		List<CustomerAttributeLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.CUSTOMER_ATTRIBUTE_LEVEL, " + 
			"TAppr.CUSTOMER_ATTRIBUTE_LEVEL_DESC,TAppr.CUSTOMER_ATT_LEVEL_STATUS_NT,TAppr.CUSTOMER_ATT_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CUSTOMER_ATTRIBUTE_LEVELS TAppr " + 
			"Where TAppr.CUSTOMER_ATTRIBUTE_LEVEL = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.CUSTOMER_ATTRIBUTE_LEVEL, " + 
			"TPend.CUSTOMER_ATTRIBUTE_LEVEL_DESC,TPend.CUSTOMER_ATT_LEVEL_STATUS_NT,TPend.CUSTOMER_ATT_LEVEL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CUSTOMER_ATTRIBUTE_LEVELS_PEND TPend " + 
			"Where TPend.CUSTOMER_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getCustomerAttributeLevel());	//[CUSTOMER_ATTRIBUTE_LEVEL]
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
	public List<CustomerAttributeLevelsVb> getCustomerAttributeLevels(){
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.CUSTOMER_ATTRIBUTE_LEVEL, " + 
				"TAppr.CUSTOMER_ATTRIBUTE_LEVEL_DESC,TAppr.CUSTOMER_ATT_LEVEL_STATUS_NT,TAppr.CUSTOMER_ATT_LEVEL_STATUS, " + 
				"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, " + 
				" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From CUSTOMER_ATTRIBUTE_LEVELS TAppr order by TAppr.CUSTOMER_ATTRIBUTE_LEVEL ");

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
	public List<CustomerAttributeLevelsVb> getQueryResultsForReview(CustomerAttributeLevelsVb dObj, int intStatus){

		List<CustomerAttributeLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.CUSTOMER_ATTRIBUTE_LEVEL, " + 
			"TAppr.CUSTOMER_ATTRIBUTE_LEVEL_DESC,TAppr.CUSTOMER_ATT_LEVEL_STATUS_NT,TAppr.CUSTOMER_ATT_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CUSTOMER_ATTRIBUTE_LEVELS TAppr " + 
			"Where TAppr.CUSTOMER_ATTRIBUTE_LEVEL = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.CUSTOMER_ATTRIBUTE_LEVEL, " + 
			"TPend.CUSTOMER_ATTRIBUTE_LEVEL_DESC,TPend.CUSTOMER_ATT_LEVEL_STATUS_NT,TPend.CUSTOMER_ATT_LEVEL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CUSTOMER_ATTRIBUTE_LEVELS_PEND TPend " + 
			"Where TPend.CUSTOMER_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getCustomerAttributeLevel());	//[CUSTOMER_ATTRIBUTE_LEVEL]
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
	protected List<CustomerAttributeLevelsVb> selectApprovedRecord(CustomerAttributeLevelsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<CustomerAttributeLevelsVb> doSelectPendingRecord(CustomerAttributeLevelsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "CustomerAttributeLevels";
		serviceDesc = CommonUtils.getResourceManger().getString("customerAttributeLevel");
		tableName = "CUSTOMER_ATTRIBUTE_LEVELS";
		childTableName = "CUSTOMER_ATTRIBUTE_LEVELS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(CustomerAttributeLevelsVb records){return records.getCustomerAttLevelStatus();}

	@Override
	protected void setStatus(CustomerAttributeLevelsVb vObject,int status){vObject.setCustomerAttLevelStatus(status);}

	@Override
	protected int doInsertionAppr(CustomerAttributeLevelsVb vObject){
		String query = "Insert Into CUSTOMER_ATTRIBUTE_LEVELS( " + 
		"CUSTOMER_ATTRIBUTE_LEVEL, CUSTOMER_ATTRIBUTE_LEVEL_DESC, CUSTOMER_ATT_LEVEL_STATUS_NT, " + 
			" CUSTOMER_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCustomerAttributeLevel(), vObject.getCustomerAttributeLevelDesc(),
			 vObject.getCustomerAttLevelStatusNt(), vObject.getCustomerAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(CustomerAttributeLevelsVb vObject){
		String query = "Insert Into CUSTOMER_ATTRIBUTE_LEVELS_PEND( " + 
		"CUSTOMER_ATTRIBUTE_LEVEL, CUSTOMER_ATTRIBUTE_LEVEL_DESC, CUSTOMER_ATT_LEVEL_STATUS_NT, " + 
			" CUSTOMER_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCustomerAttributeLevel(), vObject.getCustomerAttributeLevelDesc(),
			 vObject.getCustomerAttLevelStatusNt(), vObject.getCustomerAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUpl(CustomerAttributeLevelsVb vObject){
		String query = "Insert Into CUSTOMER_ATTRIBUTE_LEVELS_UPL( " + 
		    "CUSTOMER_ATTRIBUTE_LEVEL, CUSTOMER_ATTRIBUTE_LEVEL_DESC, CUSTOMER_ATT_LEVEL_STATUS_NT, " + 
			" CUSTOMER_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCustomerAttributeLevel(), vObject.getCustomerAttributeLevelDesc(),
			 vObject.getCustomerAttLevelStatusNt(), vObject.getCustomerAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(CustomerAttributeLevelsVb vObject){
		String query = "Insert Into CUSTOMER_ATTRIBUTE_LEVELS_PEND( " + 
		"CUSTOMER_ATTRIBUTE_LEVEL, CUSTOMER_ATTRIBUTE_LEVEL_DESC, CUSTOMER_ATT_LEVEL_STATUS_NT, " + 
			" CUSTOMER_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getCustomerAttributeLevel(), vObject.getCustomerAttributeLevelDesc(), 
			 vObject.getCustomerAttLevelStatusNt(), vObject.getCustomerAttLevelStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(CustomerAttributeLevelsVb vObject){
		String query = "Update CUSTOMER_ATTRIBUTE_LEVELS Set " + 
		"CUSTOMER_ATTRIBUTE_LEVEL_DESC = ?, CUSTOMER_ATT_LEVEL_STATUS_NT = ?, CUSTOMER_ATT_LEVEL_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where CUSTOMER_ATTRIBUTE_LEVEL = ? ";

		Object args[] = {vObject.getCustomerAttributeLevelDesc(), vObject.getCustomerAttLevelStatusNt(),
		 vObject.getCustomerAttLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCustomerAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(CustomerAttributeLevelsVb vObject){
		String query = "Update CUSTOMER_ATTRIBUTE_LEVELS_PEND Set " + 
		"CUSTOMER_ATTRIBUTE_LEVEL_DESC = ?, CUSTOMER_ATT_LEVEL_STATUS_NT = ?, CUSTOMER_ATT_LEVEL_STATUS = ?," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where CUSTOMER_ATTRIBUTE_LEVEL = ? ";

		Object args[] = {vObject.getCustomerAttributeLevelDesc(), vObject.getCustomerAttLevelStatusNt(),  
		 vObject.getCustomerAttLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCustomerAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(CustomerAttributeLevelsVb vObject){
		String query = "Delete From CUSTOMER_ATTRIBUTE_LEVELS Where " + 
		"CUSTOMER_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getCustomerAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(CustomerAttributeLevelsVb vObject){
		String query = "Delete From CUSTOMER_ATTRIBUTE_LEVELS_PEND Where " + 
		"CUSTOMER_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getCustomerAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(CustomerAttributeLevelsVb vObject){
		String query = "Delete From CUSTOMER_ATTRIBUTE_LEVELS_UPL Where " + 
		"CUSTOMER_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getCustomerAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(CustomerAttributeLevelsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " CUSTOMER_ATTRIBUTE_LEVEL:" + vObject.getCustomerAttributeLevel();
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
	protected String getAuditString(CustomerAttributeLevelsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getCustomerAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getCustomerAttributeLevelDesc() != null)
				strAudit.append(vObject.getCustomerAttributeLevelDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCustomerAttLevelStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getCustomerAttLevelStatus());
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
	protected ExceptionCode doUpdateApprRecordForNonTrans(CustomerAttributeLevelsVb vObject) throws RuntimeCustomException  {
		List<CustomerAttributeLevelsVb> collTemp = null;
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		ExceptionCode exceptionCode = null;
		CustomerAttributeLevelsVb vObjectlocal = null;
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
		vObjectlocal = ((ArrayList<CustomerAttributeLevelsVb>)collTemp).get(0);	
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
		for(CustomerAttributesVb lObject : vObject.getCustomerAttributesList()){
			if(lObject.isChecked()){
				if(lObject.isNewRecord()){
					exceptionCode = getCustomerAttributesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("CUSTOMER Attributes - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("CUSTOMER Attributes - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getCustomerAttributesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("CUSTOMER Attributes - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("CUSTOMER Attributes - Modify - Failed -", "-");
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
		exceptionCode.setResponse(vObject.getCustomerAttributesList());
		return exceptionCode;
	}
	
	public boolean compare(CustomerAttributeLevelsVb dbObject,CustomerAttributeLevelsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(!"-1".equalsIgnoreCase(scrnObject.getCustomerAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getCustomerAttributeLevel()) && (scrnObject.getCustomerAttributeLevel().equalsIgnoreCase(dbObject.getCustomerAttributeLevel())))
		if(dbObject.getCustomerAttributeLevelDesc().equalsIgnoreCase(scrnObject.getCustomerAttributeLevelDesc()))
		if(dbObject.getCustomerAttLevelStatus() == scrnObject.getCustomerAttLevelStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(CustomerAttributeLevelsVb vObject) throws RuntimeCustomException  {
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		List<CustomerAttributeLevelsVb> collTemp = null;
		CustomerAttributeLevelsVb vObjectlocal = null;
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
			vObjectlocal = ((ArrayList<CustomerAttributeLevelsVb>)collTemp).get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			// Check if the record is pending for deletion. If so return the error
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_INSERT);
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
				vObjectlocal = ((ArrayList<CustomerAttributeLevelsVb>)collTemp).get(0);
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
		for(CustomerAttributesVb lObject : vObject.getCustomerAttributesList()){
			if(lObject.isChecked()){
				if(lObject.isNewRecord()){
					exceptionCode = getCustomerAttributesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("CUSTOMER Attributes - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("CUSTOMER Attributes - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal =  exceptionCode.getErrorCode();
				}else{
					exceptionCode = getCustomerAttributesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("CUSTOMER Attributes - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("CUSTOMER Attributes - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);					}
					retVal =  exceptionCode.getErrorCode();
				}
			}
		}
		exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		exceptionCode.setResponse(vObject.getCustomerAttributesList());			
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(CustomerAttributeLevelsVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		ExceptionCode exceptionCode = null;
		for(CustomerAttributesVb lObject : vObject.getCustomerAttributesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getCustomerAttributesDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("CUSTOMER Attributes - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("CUSTOMER Attributes - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		exceptionCode.setResponse(vObject.getCustomerAttributesList());
		return exceptionCode;
	}

	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(CustomerAttributeLevelsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		for(CustomerAttributesVb lObject : vObject.getCustomerAttributesList()){
			if(lObject.isChecked()){
				exceptionCode = getCustomerAttributesDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("CUSTOMER Attributes - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("CUSTOMER Attributes - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		exceptionCode.setResponse(vObject.getCustomerAttributesList());		
		return exceptionCode;
	}
	@Override 
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doRejectForTransaction(CustomerAttributeLevelsVb vObject)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Reject";
		setServiceDefaults();
		ExceptionCode exceptionCode;
		boolean isChildSelected = false;
		for(CustomerAttributesVb lObject :vObject.getCustomerAttributesList()){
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
			exceptionCode.setResponse(vObject.getCustomerAttributesList());
			return exceptionCode;
		}else{
			exceptionCode = doRejectRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getCustomerAttributesList());			
			return exceptionCode;
		}
	}
	@Override
	public ExceptionCode doRejectRecord(CustomerAttributeLevelsVb vObject)throws RuntimeCustomException {
		CustomerAttributeLevelsVb vObjectlocal = null;
		List<CustomerAttributeLevelsVb> collTemp = null;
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
			vObjectlocal = ((ArrayList<CustomerAttributeLevelsVb>)collTemp).get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			CustomerAttributesVb dObj = new CustomerAttributesVb();
			dObj.setCustomerAttributeLevel(vObject.getCustomerAttributeLevel());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			List<CustomerAttributesVb> paObject =  vObject.getCustomerAttributesList();
			paObject = (List<CustomerAttributesVb>) getCustomerAttributesDao().getQueryPopupResults(dObj);			
			for(CustomerAttributesVb lObject : paObject){
				exceptionCode = getCustomerAttributesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("CUSTOMER Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("CUSTOMER Attributes - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChild(lObject, (List<CustomerAttributesVb>) vObject.getCustomerAttributesList());					
			}			
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setResponse(vObject.getCustomerAttributesList());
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
	private ExceptionCode doRejectChildRecord(CustomerAttributeLevelsVb vObject)
	{
		ExceptionCode exceptionCode = null;
		try
		{
			for(CustomerAttributesVb lObject : vObject.getCustomerAttributesList()){
				if(lObject.isChecked()){
					exceptionCode = getCustomerAttributesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("CUSTOMER Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("CUSTOMER Attributes - Reject - Failed -", "-");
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
	public ExceptionCode doApproveForTransaction(CustomerAttributeLevelsVb vObject, boolean staticDelete)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Approve";
		setServiceDefaults();
		ExceptionCode exceptionCode;
		boolean isChildSelected = false;
		for(CustomerAttributesVb lObject :vObject.getCustomerAttributesList()){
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
			exceptionCode.setResponse(vObject.getCustomerAttributesList());
			return exceptionCode;
		}else{
			exceptionCode = doApproveRecord(vObject,staticDelete,isChildSelected);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getCustomerAttributesList());			
			return exceptionCode;
		}
	}
	public ExceptionCode doApproveRecord(CustomerAttributeLevelsVb vObject, boolean staticDelete,boolean isChildSelected) throws RuntimeCustomException {
		CustomerAttributeLevelsVb oldContents = null;
		CustomerAttributeLevelsVb vObjectlocal = null;
		List<CustomerAttributeLevelsVb> collTemp = null;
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

			vObjectlocal = ((ArrayList<CustomerAttributeLevelsVb>)collTemp).get(0);

			if (vObjectlocal.getMaker() == this.intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			List<CustomerAttributesVb> paObject =  vObject.getCustomerAttributesList();
			if(!isChildSelected){
				CustomerAttributesVb dObj = new CustomerAttributesVb();
				dObj.setCustomerAttributeLevel(vObject.getCustomerAttributeLevel());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setRecordIndicator(4);
				paObject = (List<CustomerAttributesVb>) getCustomerAttributesDao().getQueryPopupResults(dObj);
			}
			
			for(CustomerAttributesVb lObject : paObject){
				if(lObject.isChecked() || isChildSelected ==false ){
					exceptionCode = getCustomerAttributesDao().doApproveRecord(lObject, staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("CUSTOMER Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("CUSTOMER Attributes - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					if(!isChildSelected){					
						updateRIofChild(lObject, (List<CustomerAttributesVb>) vObject.getCustomerAttributesList());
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
				oldContents = ((ArrayList<CustomerAttributeLevelsVb>)collTemp).get(0);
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
	private ExceptionCode doApproveChildRecord(CustomerAttributeLevelsVb vObject,boolean staticDelete)
	{
		ExceptionCode exceptionCode = null;
		try
		{
			for(CustomerAttributesVb lObject : vObject.getCustomerAttributesList()){
				if(lObject.isChecked()){
					exceptionCode = getCustomerAttributesDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("CUSTOMER Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("CUSTOMER Attributes - Approve - Failed -", "-");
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
	private void updateRIofChild(CustomerAttributesVb lObject , List<CustomerAttributesVb>pObject ){
		if(lObject == null || pObject.size() == 0 ||  pObject == null || pObject.isEmpty()  )
		{
			return;
		}
		for(CustomerAttributesVb aObject : pObject){
		  if(aObject.getCustomerAttribute().equalsIgnoreCase(lObject.getCustomerAttribute()))
		  {
			  aObject.setRecordIndicator(lObject.getRecordIndicator());
			  aObject.setCustomerAttrStatus(lObject.getCustomerAttrStatus());
			  aObject.setMaker(lObject.getMaker());
			  aObject.setVerifier(lObject.getVerifier());
		  }
		}
	}	
	public ExceptionCode insertUplRecord(CustomerAttributeLevelsVb vObject)
	{
		
		try
		{	
			if (doInsertionUpl(vObject) > 0)
				return getResultObject(Constants.SUCCESSFUL_OPERATION);
			else
				return getResultObject(Constants.ERRONEOUS_OPERATION);
			
		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage().trim();
			ex.printStackTrace();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}
	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(CustomerAttributeLevelsVb vObject) {
		try {
			deleteUplRecord(vObject);
			getCustomerAttributesDao().deleteUplRecord(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(CustomerAttributeLevelsVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			retVal = doInsertionUpl(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			//insertIntoUplTables
			if(vObject.getCustomerAttributesList() != null){
				for (CustomerAttributesVb vObjectlocal: vObject.getCustomerAttributesList()) {
					if(!vObjectlocal.isChecked())continue;
					retVal = getCustomerAttributesDao().doInsertionUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			List<CustomerAttributesVb> objCollection = null;
			if("Approve".equalsIgnoreCase(strCurrentOperation) && !isAttributeChecked(vObject.getCustomerAttributesList())){
				objCollection = getCustomerAttributesDao().getPendingRecordsByAttrLevel(vObject);
				if(objCollection != null && objCollection.size()>0){
					for (CustomerAttributesVb object: objCollection) {
						object.setChecked(true);
						retVal = getCustomerAttributesDao().doInsertionUplRecord(object);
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
	private boolean isAttributeChecked(List<CustomerAttributesVb> collection){
		if(collection==null|| collection.size()==0)return false;
		for (CustomerAttributesVb object:collection) {
			if(object.isChecked())return true;			
		}
		return false;
	}	
	
}
