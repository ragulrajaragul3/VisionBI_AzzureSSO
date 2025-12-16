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
import com.vision.vb.FrlAttributeLevelsVb;
import com.vision.vb.FrlAttributesVb;

public class FrlAttributeLevelsDao extends AbstractDao<FrlAttributeLevelsVb> {
	private FrlAttributesDao frlAttributesDao;
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlAttributeLevelsVb frlAttributeLevelsVb = new FrlAttributeLevelsVb();
				frlAttributeLevelsVb.setFrlAttributeLevel(rs.getString("FRL_ATTRIBUTE_LEVEL"));
				frlAttributeLevelsVb.setFrlAttrLevelDesc(rs.getString("FRL_ATTRIBUTE_LEVEL_DESC"));
				return frlAttributeLevelsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlAttributeLevelsVb frlAttributeLevelsVb = new FrlAttributeLevelsVb();
				frlAttributeLevelsVb.setFrlAttributeLevel(rs.getString("FRL_ATTRIBUTE_LEVEL"));
				frlAttributeLevelsVb.setFrlAttributeLevelDesc(rs.getString("FRL_ATTRIBUTE_LEVEL_DESC"));
				frlAttributeLevelsVb.setFrlAttLevelStatusNt(rs.getInt("FRL_ATTRIBUTE_LEVEL_STATUS_NT"));
				frlAttributeLevelsVb.setFrlAttLevelStatus(rs.getInt("FRL_ATTRIBUTE_LEVEL_STATUS"));
				frlAttributeLevelsVb.setDbStatus(rs.getInt("FRL_ATTRIBUTE_LEVEL_STATUS"));
				frlAttributeLevelsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				frlAttributeLevelsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				frlAttributeLevelsVb.setMaker(rs.getInt("MAKER"));
				frlAttributeLevelsVb.setVerifier(rs.getInt("VERIFIER"));
				frlAttributeLevelsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				frlAttributeLevelsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				frlAttributeLevelsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return frlAttributeLevelsVb;
			}
		};
		return mapper;
	}

	public List<FrlAttributeLevelsVb> getQueryPopupResults(FrlAttributeLevelsVb dObj){
		Vector<Object> vect = new Vector<Object>();
	      FrlAttributesVb dObjVb = dObj.getFrlAttributesList().get(0);
	      StringBuffer strLevelApprove = new StringBuffer(" SELECT ATTL.FRL_ATTRIBUTE_LEVEL, ATTL.FRL_ATTRIBUTE_LEVEL_STATUS , ATTL.FRL_ATTRIBUTE_LEVEL_DESC FROM FRL_ATTRIBUTE_LEVELS ATTL ");
	      StringBuffer strLevelPend = new StringBuffer(" SELECT ATTL.FRL_ATTRIBUTE_LEVEL, ATTL.FRL_ATTRIBUTE_LEVEL_STATUS , ATTL.FRL_ATTRIBUTE_LEVEL_DESC FROM FRL_ATTRIBUTE_LEVELS_PEND ATTL ");
	      StringBuffer strAttApprove = new StringBuffer(" ");
	      StringBuffer strAttPend = new StringBuffer("  ");
	      String strAttAppFromCond = "SELECT DISTINCT ATT.FRL_ATTRIBUTE_LEVEL, X.FRL_ATTRIBUTE_LEVEL_DESC  FROM FRL_ATTRIBUTES ATT";
	      String strAttPendFromCond = "SELECT DISTINCT ATT.FRL_ATTRIBUTE_LEVEL, X.FRL_ATTRIBUTE_LEVEL_DESC  FROM FRL_ATTRIBUTES_PEND ATT";
	      String strLevelNotExists = " NOT EXISTS (SELECT 'X' FROM FRL_ATTRIBUTE_LEVELS_PEND P WHERE P.FRL_ATTRIBUTE_LEVEL=ATTL.FRL_ATTRIBUTE_LEVEL) ";
	      String strAttNotExists = " NOT EXISTS (SELECT 'X' FROM FRL_ATTRIBUTES_PEND P WHERE P.FRL_ATTRIBUTE=ATT.FRL_ATTRIBUTE) ";
	      String strSubQryJoinCond = " ATT.FRL_ATTRIBUTE_LEVEL=X.FRL_ATTRIBUTE_LEVEL";
	      
	      String orderBy=" ORDER BY FRL_ATTRIBUTE_LEVEL";
		try
		{

            if (dObj.getFrlAttLevelStatus() != -1){
				vect.addElement(new Integer(dObj.getFrlAttLevelStatus()));
				CommonUtils.addToQuery("ATTL.FRL_ATTRIBUTE_LEVEL_STATUS = ?", strLevelApprove);
				CommonUtils.addToQuery("ATTL.FRL_ATTRIBUTE_LEVEL_STATUS = ?", strLevelPend);
	        }
	        //check if the column [FRL_ATTRIBUTE_LEVEL] should be included in the query
            if (ValidationUtil.isValid(dObj.getFrlAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getFrlAttributeLevel())){
					vect.addElement(new Integer(dObj.getFrlAttributeLevel()));
					CommonUtils.addToQuery("ATTL.FRL_ATTRIBUTE_LEVEL = ?", strLevelApprove);
					CommonUtils.addToQuery("ATTL.FRL_ATTRIBUTE_LEVEL = ?", strLevelPend);
	        } 
	        //check if the column [FRL_ATTRIBUTE_LEVEL_DESC] should be included in the query
			if (ValidationUtil.isValid(dObj.getFrlAttributeLevelDesc())){
					vect.addElement("%" + dObj.getFrlAttributeLevelDesc().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATTL.FRL_ATTRIBUTE_LEVEL_DESC) LIKE ?", strLevelApprove);
					CommonUtils.addToQuery("UPPER(ATTL.FRL_ATTRIBUTE_LEVEL_DESC) LIKE ?", strLevelPend);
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
	        //check if the column [FRL_ATTRIBUTE] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getFrlAttribute())){
					vect.addElement("%" + dObjVb.getFrlAttribute().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATT.FRL_ATTRIBUTE) LIKE ?", strAttApprove);
					CommonUtils.addToQuery("UPPER(ATT.FRL_ATTRIBUTE) LIKE ?", strAttPend);
	        }
	        if (dObjVb.getFrlAttrStatus() != -1){
					vect.addElement(new Integer(dObjVb.getFrlAttrStatus()));
					CommonUtils.addToQuery("ATT.FRL_ATTRIBUTE_STATUS = ?", strAttApprove);
					CommonUtils.addToQuery("ATT.FRL_ATTRIBUTE_STATUS = ?", strAttPend);
	        }
	        //check if the column [FRL_ATTRIBUTE_DESCRIPTION] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getFrlAttrDescription())){
					vect.addElement("%" + dObjVb.getFrlAttrDescription().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATT.FRL_ATTRIBUTE_DESCRIPTION) LIKE ?", strAttApprove);
					CommonUtils.addToQuery("UPPER(ATT.FRL_ATTRIBUTE_DESCRIPTION) LIKE ?", strAttPend);
	        }
	        //check if the column [FRL_ATTRIBUTE_SHORT_DESC] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getFrlAttrShortDesc())){
	        		vect.addElement("%" + dObjVb.getFrlAttrShortDesc().toUpperCase() + "%");
	        		CommonUtils.addToQuery("UPPER(ATT.FRL_ATTRIBUTE_SHORT_DESC) LIKE ?", strAttApprove);
	        		CommonUtils.addToQuery("UPPER(ATT.FRL_ATTRIBUTE_SHORT_DESC) LIKE ?", strAttPend);
	        }
	        //check if the column [FRL_ATTRIBUTE_TYPE] should be included in the query
	        if (dObjVb.getFrlAttrType() != -1){
					vect.addElement(new Integer(dObjVb.getFrlAttrType()));
	        		CommonUtils.addToQuery("ATT.FRL_ATTRIBUTE_TYPE = ?", strAttApprove);
	        		CommonUtils.addToQuery("ATT.FRL_ATTRIBUTE_TYPE = ?", strAttPend);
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
	public List<FrlAttributeLevelsVb> getQueryResults(FrlAttributeLevelsVb dObj, int intStatus){
		setServiceDefaults();
		List<FrlAttributeLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.FRL_ATTRIBUTE_LEVEL, " + 
			"TAppr.FRL_ATTRIBUTE_LEVEL_DESC,TAppr.FRL_ATTRIBUTE_LEVEL_STATUS_NT,TAppr.FRL_ATTRIBUTE_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_ATTRIBUTE_LEVELS TAppr " + 
			"Where TAppr.FRL_ATTRIBUTE_LEVEL = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.FRL_ATTRIBUTE_LEVEL, " + 
			"TPend.FRL_ATTRIBUTE_LEVEL_DESC,TPend.FRL_ATTRIBUTE_LEVEL_STATUS_NT,TPend.FRL_ATTRIBUTE_LEVEL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_ATTRIBUTE_LEVELS_PEND TPend " + 
			"Where TPend.FRL_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getFrlAttributeLevel());	//[FRL_ATTRIBUTE_LEVEL]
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
	public List<FrlAttributeLevelsVb> getFrlAttributeLevels(){
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.FRL_ATTRIBUTE_LEVEL, " + 
				"TAppr.FRL_ATTRIBUTE_LEVEL_DESC,TAppr.FRL_ATTRIBUTE_LEVEL_STATUS_NT,TAppr.FRL_ATTRIBUTE_LEVEL_STATUS, " + 
				"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, " + 
				" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FRL_ATTRIBUTE_LEVELS TAppr order by TAppr.FRL_ATTRIBUTE_LEVEL");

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
	public List<FrlAttributeLevelsVb> getQueryResultsForReview(FrlAttributeLevelsVb dObj, int intStatus){

		List<FrlAttributeLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.FRL_ATTRIBUTE_LEVEL, " + 
			"TAppr.FRL_ATTRIBUTE_LEVEL_DESC,TAppr.FRL_ATTRIBUTE_LEVEL_STATUS_NT,TAppr.FRL_ATTRIBUTE_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_ATTRIBUTE_LEVELS TAppr " + 
			"Where TAppr.FRL_ATTRIBUTE_LEVEL = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.FRL_ATTRIBUTE_LEVEL, " + 
			"TPend.FRL_ATTRIBUTE_LEVEL_DESC,TPend.FRL_ATTRIBUTE_LEVEL_STATUS_NT,TPend.FRL_ATTRIBUTE_LEVEL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_ATTRIBUTE_LEVELS_PEND TPend " + 
			"Where TPend.FRL_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getFrlAttributeLevel());	//[FRL_ATTRIBUTE_LEVEL]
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
	protected List<FrlAttributeLevelsVb> selectApprovedRecord(FrlAttributeLevelsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FrlAttributeLevelsVb> doSelectPendingRecord(FrlAttributeLevelsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "FrlAttributeLevels";
		serviceDesc = CommonUtils.getResourceManger().getString("frlAttributeLevels");
		tableName = "FRL_ATTRIBUTE_LEVELS";
		childTableName = "FRL_ATTRIBUTE_LEVELS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(FrlAttributeLevelsVb records){return records.getFrlAttLevelStatus();}

	@Override
	protected void setStatus(FrlAttributeLevelsVb vObject,int status){vObject.setFrlAttLevelStatus(status);}

	@Override
	protected int doInsertionAppr(FrlAttributeLevelsVb vObject){
		String query = "Insert Into FRL_ATTRIBUTE_LEVELS( " + 
		"FRL_ATTRIBUTE_LEVEL, FRL_ATTRIBUTE_LEVEL_DESC, FRL_ATTRIBUTE_LEVEL_STATUS_NT, " + 
			" FRL_ATTRIBUTE_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlAttributeLevel(), vObject.getFrlAttributeLevelDesc(),
			 vObject.getFrlAttLevelStatusNt(), vObject.getFrlAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(FrlAttributeLevelsVb vObject){
		String query = "Insert Into FRL_ATTRIBUTE_LEVELS_PEND( " + 
		"FRL_ATTRIBUTE_LEVEL, FRL_ATTRIBUTE_LEVEL_DESC, FRL_ATTRIBUTE_LEVEL_STATUS_NT, " + 
			" FRL_ATTRIBUTE_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlAttributeLevel(), vObject.getFrlAttributeLevelDesc(),
			 vObject.getFrlAttLevelStatusNt(), vObject.getFrlAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUpl(FrlAttributeLevelsVb vObject){
		String query = "Insert Into FRL_ATTRIBUTE_LEVELS_UPL( " + 
		"FRL_ATTRIBUTE_LEVEL, FRL_ATTRIBUTE_LEVEL_DESC, FRL_ATTRIBUTE_LEVEL_STATUS_NT, " + 
			" FRL_ATTRIBUTE_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlAttributeLevel(), vObject.getFrlAttributeLevelDesc(),
			 vObject.getFrlAttLevelStatusNt(), vObject.getFrlAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(FrlAttributeLevelsVb vObject){
		String query = "Insert Into FRL_ATTRIBUTE_LEVELS_PEND( " + 
		"FRL_ATTRIBUTE_LEVEL, FRL_ATTRIBUTE_LEVEL_DESC, FRL_ATTRIBUTE_LEVEL_STATUS_NT, " + 
			" FRL_ATTRIBUTE_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getFrlAttributeLevel(), vObject.getFrlAttributeLevelDesc(), 
			 vObject.getFrlAttLevelStatusNt(), vObject.getFrlAttLevelStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(FrlAttributeLevelsVb vObject){
		String query = "Update FRL_ATTRIBUTE_LEVELS Set " + 
		"FRL_ATTRIBUTE_LEVEL_DESC = ?, FRL_ATTRIBUTE_LEVEL_STATUS_NT = ?, FRL_ATTRIBUTE_LEVEL_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where FRL_ATTRIBUTE_LEVEL = ? ";

		Object args[] = {vObject.getFrlAttributeLevelDesc(), vObject.getFrlAttLevelStatusNt(),
		 vObject.getFrlAttLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getFrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(FrlAttributeLevelsVb vObject){
		String query = "Update FRL_ATTRIBUTE_LEVELS_PEND Set " + 
		"FRL_ATTRIBUTE_LEVEL_DESC = ?, FRL_ATTRIBUTE_LEVEL_STATUS_NT = ?, FRL_ATTRIBUTE_LEVEL_STATUS = ?," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where FRL_ATTRIBUTE_LEVEL = ? ";

		Object args[] = {vObject.getFrlAttributeLevelDesc(), vObject.getFrlAttLevelStatusNt(),  
		 vObject.getFrlAttLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getFrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(FrlAttributeLevelsVb vObject){
		String query = "Delete From FRL_ATTRIBUTE_LEVELS Where " + 
		"FRL_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getFrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(FrlAttributeLevelsVb vObject){
		String query = "Delete From FRL_ATTRIBUTE_LEVELS_PEND Where " + 
		"FRL_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getFrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(FrlAttributeLevelsVb vObject){
		String query = "Delete From FRL_ATTRIBUTE_LEVELS_UPL Where " + 
		"FRL_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getFrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(FrlAttributeLevelsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " FRL_ATTRIBUTE_LEVEL:" + vObject.getFrlAttributeLevel();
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
	protected String getAuditString(FrlAttributeLevelsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getFrlAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getFrlAttributeLevelDesc() != null)
				strAudit.append(vObject.getFrlAttributeLevelDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getFrlAttLevelStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlAttLevelStatus());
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
	protected ExceptionCode doUpdateApprRecordForNonTrans(FrlAttributeLevelsVb vObject) throws RuntimeCustomException  {
		List<FrlAttributeLevelsVb> collTemp = null;
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		ExceptionCode exceptionCode = null;
		FrlAttributeLevelsVb vObjectlocal = null;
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
		vObjectlocal = ((ArrayList<FrlAttributeLevelsVb>)collTemp).get(0);		
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		vObject.setVerifier(vObjectlocal.getVerifier());
		vObject.setDateLastModified(vObjectlocal.getDateLastModified());		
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
		for(FrlAttributesVb lObject : vObject.getFrlAttributesList()){
			if(lObject.isChecked()){
				if(lObject.isNewRecord()){
					exceptionCode = getFrlAttributesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("FRL Attributes - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("FRL Attributes - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						retVal = exceptionCode.getErrorCode();
						break;
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getFrlAttributesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("FRL Attributes - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("FRL Attributes - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						retVal =  exceptionCode.getErrorCode();
						break;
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
		exceptionCode.setResponse(vObject.getFrlAttributesList());
		return exceptionCode;
	}
	public FrlAttributesDao getFrlAttributesDao() {
		return frlAttributesDao;
	}
	public void setFrlAttributesDao(FrlAttributesDao frlAttributesDao) {
		this.frlAttributesDao = frlAttributesDao;
	}
	public boolean compare(FrlAttributeLevelsVb dbObject,FrlAttributeLevelsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(!"-1".equalsIgnoreCase(scrnObject.getFrlAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getFrlAttributeLevel()) && (scrnObject.getFrlAttributeLevel().equalsIgnoreCase(dbObject.getFrlAttributeLevel())))
		if(dbObject.getFrlAttributeLevelDesc().equalsIgnoreCase(scrnObject.getFrlAttributeLevelDesc()))
		if(dbObject.getFrlAttLevelStatus() == scrnObject.getFrlAttLevelStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(FrlAttributeLevelsVb vObject) throws RuntimeCustomException  {
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		List<FrlAttributeLevelsVb> collTemp = null;
		FrlAttributeLevelsVb vObjectlocal = null;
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
			vObjectlocal = ((ArrayList<FrlAttributeLevelsVb>)collTemp).get(0);

			// Check if the record is pending for deletion. If so return the error
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			vObject.setVerifier(vObjectlocal.getVerifier());
			vObject.setDateLastModified(vObjectlocal.getDateLastModified());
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
				vObjectlocal = ((ArrayList<FrlAttributeLevelsVb>)collTemp).get(0);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
			}
		    vObject.setDateCreation(vObjectlocal.getDateCreation());
		    vObject.setDateLastModified(vObjectlocal.getDateLastModified());
		    vObject.setVerifier(vObjectlocal.getVerifier());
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
		for(FrlAttributesVb lObject : vObject.getFrlAttributesList()){
			if(lObject.isChecked()){
				if(lObject.isNewRecord()){
					exceptionCode = getFrlAttributesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("FRL Attributes - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("FRL Attributes - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal =  exceptionCode.getErrorCode();
				}else{
					exceptionCode = getFrlAttributesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("FRL Attributes - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("FRL Attributes - Add - Failed -", "-");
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
		exceptionCode.setResponse(vObject.getFrlAttributesList());			
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(FrlAttributeLevelsVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		ExceptionCode exceptionCode = null;
		for(FrlAttributesVb lObject : vObject.getFrlAttributesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFrlAttributesDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("FRL Attributes - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("FRL Attributes - Delete - Failed -", "-");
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
		exceptionCode.setResponse(vObject.getFrlAttributesList());
		return exceptionCode;
	}

	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(FrlAttributeLevelsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		for(FrlAttributesVb lObject : vObject.getFrlAttributesList()){
			if(lObject.isChecked()){
				exceptionCode = getFrlAttributesDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("FRL Attributes - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("FRL Attributes - Delete - Failed -", "-");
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
		exceptionCode.setResponse(vObject.getFrlAttributesList());		
		return exceptionCode;
	}
	@Override 
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doRejectForTransaction(FrlAttributeLevelsVb vObject)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Reject";
		setServiceDefaults();
		ExceptionCode exceptionCode;
		boolean isChildSelected = false;
		for(FrlAttributesVb lObject :vObject.getFrlAttributesList()){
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
			exceptionCode.setResponse(vObject.getFrlAttributesList());
			return exceptionCode;
		}else{
			exceptionCode = doRejectRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getFrlAttributesList());			
			return exceptionCode;
		}
	}
	@Override
	public ExceptionCode doRejectRecord(FrlAttributeLevelsVb vObject)throws RuntimeCustomException {
		FrlAttributeLevelsVb vObjectlocal = null;
		List<FrlAttributeLevelsVb> collTemp = null;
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
			vObjectlocal = ((ArrayList<FrlAttributeLevelsVb>)collTemp).get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			FrlAttributesVb dObj = new FrlAttributesVb();
			dObj.setFrlAttributeLevel(vObject.getFrlAttributeLevel());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			List<FrlAttributesVb> paObject =  vObject.getFrlAttributesList();
			paObject = (List<FrlAttributesVb>) getFrlAttributesDao().getQueryPopupResults(dObj);			
			for(FrlAttributesVb lObject : paObject){
				exceptionCode = getFrlAttributesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("FRL Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("FRL Attributes - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChild(lObject, (List<FrlAttributesVb>) vObject.getFrlAttributesList());					
			}			
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setResponse(vObject.getFrlAttributesList());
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
	private ExceptionCode doRejectChildRecord(FrlAttributeLevelsVb vObject)
	{
		ExceptionCode exceptionCode = null;
		try
		{
			for(FrlAttributesVb lObject : vObject.getFrlAttributesList()){
				if(lObject.isChecked()){
					exceptionCode = getFrlAttributesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("FRL Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("FRL Attributes - Reject - Failed -", "-");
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
	public ExceptionCode doApproveForTransaction(FrlAttributeLevelsVb vObject, boolean staticDelete)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Approve";
		setServiceDefaults();
		ExceptionCode exceptionCode;
		boolean isChildSelected = false;
		for(FrlAttributesVb lObject :vObject.getFrlAttributesList()){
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
			exceptionCode.setResponse(vObject.getFrlAttributesList());
			return exceptionCode;
		}else{
			exceptionCode = doApproveRecord(vObject,staticDelete,isChildSelected);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getFrlAttributesList());			
			return exceptionCode;
		}
	}
	public ExceptionCode doApproveRecord(FrlAttributeLevelsVb vObject, boolean staticDelete,boolean isChildSelected) throws RuntimeCustomException {
		FrlAttributeLevelsVb oldContents = null;
		FrlAttributeLevelsVb vObjectlocal = null;
		List<FrlAttributeLevelsVb> collTemp = null;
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

			vObjectlocal = ((ArrayList<FrlAttributeLevelsVb>)collTemp).get(0);

			if (vObjectlocal.getMaker() == this.intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			List<FrlAttributesVb> paObject =  vObject.getFrlAttributesList();
			if(!isChildSelected){
				FrlAttributesVb dObj = new FrlAttributesVb();
				dObj.setFrlAttributeLevel(vObject.getFrlAttributeLevel());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setRecordIndicator(4);
				paObject = (List<FrlAttributesVb>) getFrlAttributesDao().getQueryPopupResults(dObj);
			}
			
			for(FrlAttributesVb lObject : paObject){
				if(lObject.isChecked() || isChildSelected ==false ){
					exceptionCode = getFrlAttributesDao().doApproveRecord(lObject, staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("FRL Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("FRL Attributes - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					if(!isChildSelected){					
						updateRIofChild(lObject, (List<FrlAttributesVb>) vObject.getFrlAttributesList());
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
				oldContents = ((ArrayList<FrlAttributeLevelsVb>)collTemp).get(0);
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
	private ExceptionCode doApproveChildRecord(FrlAttributeLevelsVb vObject,boolean staticDelete)
	{
		ExceptionCode exceptionCode = null;
		try
		{
			for(FrlAttributesVb lObject : vObject.getFrlAttributesList()){
				if(lObject.isChecked()){
					exceptionCode = getFrlAttributesDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("FRL Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("FRL Attributes - Approve - Failed -", "-");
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
	private void updateRIofChild(FrlAttributesVb lObject , List<FrlAttributesVb>pObject ){
		if(lObject == null || pObject.size() == 0 ||  pObject == null || pObject.isEmpty()  )
		{
			return;
		}
		for(FrlAttributesVb aObject : pObject){
		  if(aObject.getFrlAttribute().equalsIgnoreCase(lObject.getFrlAttribute()))
		  {
			  aObject.setRecordIndicator(lObject.getRecordIndicator());
			  aObject.setFrlAttrStatus(lObject.getFrlAttrStatus());
			  aObject.setMaker(lObject.getMaker());
			  aObject.setVerifier(lObject.getVerifier());
		  }
		}
	}	
	public ExceptionCode insertUplRecord(FrlAttributeLevelsVb vObject)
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
	public void doDeleteUplRecords(FrlAttributeLevelsVb vObject) {
		try {
			deleteUplRecord(vObject);
			getFrlAttributesDao().deleteUplRecord(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(FrlAttributeLevelsVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			retVal = doInsertionUpl(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			//insertIntoUplTables
			if(vObject.getFrlAttributesList() != null){
				for (FrlAttributesVb vObjectlocal: vObject.getFrlAttributesList()) {
					if(!vObjectlocal.isChecked())continue;
					retVal = getFrlAttributesDao().doInsertionUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			List<FrlAttributesVb> objCollection = null;
			if("Approve".equalsIgnoreCase(strCurrentOperation) && !isAttributeChecked(vObject.getFrlAttributesList())){
				objCollection = getFrlAttributesDao().getPendingRecordsByAttrLevel(vObject);
				if(objCollection != null && objCollection.size()>0){
					for (FrlAttributesVb object: objCollection) {
						object.setChecked(true);
						retVal = getFrlAttributesDao().doInsertionUplRecord(object);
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
	private boolean isAttributeChecked(List<FrlAttributesVb> collection){
		if(collection==null|| collection.size()==0)return false;
		for (FrlAttributesVb object:collection) {
			if(object.isChecked())return true;			
		}
		return false;
	}	
	
}
