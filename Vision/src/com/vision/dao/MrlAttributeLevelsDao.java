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
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.MrlAttributesVb;

public class MrlAttributeLevelsDao extends AbstractDao<MrlAttributeLevelsVb> {
	private MrlAttributesDao mrlAttributesDao;
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlAttributeLevelsVb mrlAttributeLevelsVb = new MrlAttributeLevelsVb();
				mrlAttributeLevelsVb.setMrlAttributeLevel(rs.getString("MRL_ATTRIBUTE_LEVEL"));
				mrlAttributeLevelsVb.setMrlAttrLevelDesc(rs.getString("MRL_ATTRIBUTE_LEVEL_DESC"));
				return mrlAttributeLevelsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlAttributeLevelsVb mrlAttributeLevelsVb = new MrlAttributeLevelsVb();
				mrlAttributeLevelsVb.setMrlAttributeLevel(rs.getString("MRL_ATTRIBUTE_LEVEL"));
				mrlAttributeLevelsVb.setMrlAttributeLevelDesc(rs.getString("MRL_ATTRIBUTE_LEVEL_DESC"));
				mrlAttributeLevelsVb.setMrlAttLevelStatusNt(rs.getInt("MRL_ATTRIBUTE_LEVEL_STATUS_NT"));
				mrlAttributeLevelsVb.setMrlAttLevelStatus(rs.getInt("MRL_ATTRIBUTE_LEVEL_STATUS"));
				mrlAttributeLevelsVb.setDbStatus(rs.getInt("MRL_ATTRIBUTE_LEVEL_STATUS"));
				mrlAttributeLevelsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mrlAttributeLevelsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mrlAttributeLevelsVb.setMaker(rs.getInt("MAKER"));
				mrlAttributeLevelsVb.setVerifier(rs.getInt("VERIFIER"));
				mrlAttributeLevelsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mrlAttributeLevelsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mrlAttributeLevelsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mrlAttributeLevelsVb;
			}
		};
		return mapper;
	}

	public List<MrlAttributeLevelsVb> getQueryPopupResults(MrlAttributeLevelsVb dObj){
		Vector<Object> vect = new Vector<Object>();
	      MrlAttributesVb dObjVb = dObj.getMrlAttributesList().get(0);
	      StringBuffer strLevelApprove = new StringBuffer(" SELECT ATTL.MRL_ATTRIBUTE_LEVEL, ATTL.MRL_ATTRIBUTE_LEVEL_STATUS , ATTL.MRL_ATTRIBUTE_LEVEL_DESC FROM MRL_ATTRIBUTE_LEVELS ATTL ");
	      StringBuffer strLevelPend = new StringBuffer(" SELECT ATTL.MRL_ATTRIBUTE_LEVEL, ATTL.MRL_ATTRIBUTE_LEVEL_STATUS , ATTL.MRL_ATTRIBUTE_LEVEL_DESC FROM MRL_ATTRIBUTE_LEVELS_PEND ATTL ");
	      StringBuffer strAttApprove = new StringBuffer(" ");
	      StringBuffer strAttPend = new StringBuffer("  ");
	      String strAttAppFromCond = "SELECT DISTINCT ATT.MRL_ATTRIBUTE_LEVEL, X.MRL_ATTRIBUTE_LEVEL_DESC  FROM MRL_ATTRIBUTES ATT";
	      String strAttPendFromCond = "SELECT DISTINCT ATT.MRL_ATTRIBUTE_LEVEL, X.MRL_ATTRIBUTE_LEVEL_DESC  FROM MRL_ATTRIBUTES_PEND ATT";
	      String strLevelNotExists = " NOT EXISTS (SELECT 'X' FROM MRL_ATTRIBUTE_LEVELS_PEND P WHERE P.MRL_ATTRIBUTE_LEVEL=ATTL.MRL_ATTRIBUTE_LEVEL) ";
	      String strAttNotExists = " NOT EXISTS (SELECT 'X' FROM MRL_ATTRIBUTES_PEND P WHERE P.MRL_ATTRIBUTE=ATT.MRL_ATTRIBUTE) ";
	      String strSubQryJoinCond = " ATT.MRL_ATTRIBUTE_LEVEL=X.MRL_ATTRIBUTE_LEVEL";
	      
	      String orderBy=" ORDER BY MRL_ATTRIBUTE_LEVEL";		
		try
		{

            if (dObj.getMrlAttLevelStatus() != -1){
				vect.addElement(new Integer(dObj.getMrlAttLevelStatus()));
				CommonUtils.addToQuery("ATTL.MRL_ATTRIBUTE_LEVEL_STATUS = ?", strLevelApprove);
				CommonUtils.addToQuery("ATTL.MRL_ATTRIBUTE_LEVEL_STATUS = ?", strLevelPend);
	        }
	        //check if the column [MRL_ATTRIBUTE_LEVEL] should be included in the query
            if (ValidationUtil.isValid(dObj.getMrlAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getMrlAttributeLevel())){
					vect.addElement(new Integer(dObj.getMrlAttributeLevel()));
					CommonUtils.addToQuery("ATTL.MRL_ATTRIBUTE_LEVEL = ?", strLevelApprove);
					CommonUtils.addToQuery("ATTL.MRL_ATTRIBUTE_LEVEL = ?", strLevelPend);
	        } 
	        //check if the column [MRL_ATTRIBUTE_LEVEL_DESC] should be included in the query
			if (ValidationUtil.isValid(dObj.getMrlAttributeLevelDesc())){
					vect.addElement("%" + dObj.getMrlAttributeLevelDesc().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATTL.MRL_ATTRIBUTE_LEVEL_DESC) LIKE ?", strLevelApprove);
					CommonUtils.addToQuery("UPPER(ATTL.MRL_ATTRIBUTE_LEVEL_DESC) LIKE ?", strLevelPend);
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
	        //check if the column [MRL_ATTRIBUTE] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getMrlAttribute())){
					vect.addElement("%" + dObjVb.getMrlAttribute().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATT.MRL_ATTRIBUTE) LIKE ?", strAttApprove);
					CommonUtils.addToQuery("UPPER(ATT.MRL_ATTRIBUTE) LIKE ?", strAttPend);
	        }
	        if (dObjVb.getMrlAttrStatus() != -1){
					vect.addElement(new Integer(dObjVb.getMrlAttrStatus()));
					CommonUtils.addToQuery("ATT.MRL_ATTRIBUTE_STATUS = ?", strAttApprove);
					CommonUtils.addToQuery("ATT.MRL_ATTRIBUTE_STATUS = ?", strAttPend);
	        }
	        //check if the column [MRL_ATTRIBUTE_DESCRIPTION] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getMrlAttrDescription())){
					vect.addElement("%" + dObjVb.getMrlAttrDescription().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATT.MRL_ATTRIBUTE_DESCRIPTION) LIKE ?", strAttApprove);
					CommonUtils.addToQuery("UPPER(ATT.MRL_ATTRIBUTE_DESCRIPTION) LIKE ?", strAttPend);
	        }
	        //check if the column [MRL_ATTRIBUTE_SHORT_DESC] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getMrlAttrShortDesc())){
	        		vect.addElement("%" + dObjVb.getMrlAttrShortDesc().toUpperCase() + "%");
	        		CommonUtils.addToQuery("UPPER(ATT.MRL_ATTRIBUTE_SHORT_DESC) LIKE ?", strAttApprove);
	        		CommonUtils.addToQuery("UPPER(ATT.MRL_ATTRIBUTE_SHORT_DESC) LIKE ?", strAttPend);
	        }
	        //check if the column [MRL_ATTRIBUTE_TYPE] should be included in the query
	        if (dObjVb.getMrlAttrType() != -1){
					vect.addElement(new Integer(dObjVb.getMrlAttrType()));
	        		CommonUtils.addToQuery("ATT.MRL_ATTRIBUTE_TYPE = ?", strAttApprove);
	        		CommonUtils.addToQuery("ATT.MRL_ATTRIBUTE_TYPE = ?", strAttPend);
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
	public List<MrlAttributeLevelsVb> getQueryResults(MrlAttributeLevelsVb dObj, int intStatus){
		setServiceDefaults();
		List<MrlAttributeLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_ATTRIBUTE_LEVEL, " + 
			"TAppr.MRL_ATTRIBUTE_LEVEL_DESC,TAppr.MRL_ATTRIBUTE_LEVEL_STATUS_NT,TAppr.MRL_ATTRIBUTE_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_ATTRIBUTE_LEVELS TAppr " + 
			"Where TAppr.MRL_ATTRIBUTE_LEVEL = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_ATTRIBUTE_LEVEL, " + 
			"TPend.MRL_ATTRIBUTE_LEVEL_DESC,TPend.MRL_ATTRIBUTE_LEVEL_STATUS_NT,TPend.MRL_ATTRIBUTE_LEVEL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_ATTRIBUTE_LEVELS_PEND TPend " + 
			"Where TPend.MRL_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getMrlAttributeLevel());	//[MRL_ATTRIBUTE_LEVEL]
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
	public List<MrlAttributeLevelsVb> getMrlAttributeLevels(){
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_ATTRIBUTE_LEVEL, " + 
				"TAppr.MRL_ATTRIBUTE_LEVEL_DESC,TAppr.MRL_ATTRIBUTE_LEVEL_STATUS_NT,TAppr.MRL_ATTRIBUTE_LEVEL_STATUS, " + 
				"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, " + 
				" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From MRL_ATTRIBUTE_LEVELS TAppr order by TAppr.MRL_ATTRIBUTE_LEVEL ");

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
	public List<MrlAttributeLevelsVb> getQueryResultsForReview(MrlAttributeLevelsVb dObj, int intStatus){

		List<MrlAttributeLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_ATTRIBUTE_LEVEL, " + 
			"TAppr.MRL_ATTRIBUTE_LEVEL_DESC,TAppr.MRL_ATTRIBUTE_LEVEL_STATUS_NT,TAppr.MRL_ATTRIBUTE_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_ATTRIBUTE_LEVELS TAppr " + 
			"Where TAppr.MRL_ATTRIBUTE_LEVEL = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_ATTRIBUTE_LEVEL, " + 
			"TPend.MRL_ATTRIBUTE_LEVEL_DESC,TPend.MRL_ATTRIBUTE_LEVEL_STATUS_NT,TPend.MRL_ATTRIBUTE_LEVEL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_ATTRIBUTE_LEVELS_PEND TPend " + 
			"Where TPend.MRL_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getMrlAttributeLevel());	//[MRL_ATTRIBUTE_LEVEL]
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
	protected List<MrlAttributeLevelsVb> selectApprovedRecord(MrlAttributeLevelsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MrlAttributeLevelsVb> doSelectPendingRecord(MrlAttributeLevelsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "MrlAttributeLevels";
		serviceDesc = CommonUtils.getResourceManger().getString("mrlAttributeLevels");
		tableName = "MRL_ATTRIBUTE_LEVELS";
		childTableName = "MRL_ATTRIBUTE_LEVELS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(MrlAttributeLevelsVb records){return records.getMrlAttLevelStatus();}

	@Override
	protected void setStatus(MrlAttributeLevelsVb vObject,int status){vObject.setMrlAttLevelStatus(status);}

	@Override
	protected int doInsertionAppr(MrlAttributeLevelsVb vObject){
		String query = "Insert Into MRL_ATTRIBUTE_LEVELS( " + 
		"MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE_LEVEL_DESC, MRL_ATTRIBUTE_LEVEL_STATUS_NT, " + 
			" MRL_ATTRIBUTE_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlAttributeLevel(), vObject.getMrlAttributeLevelDesc(),
			 vObject.getMrlAttLevelStatusNt(), vObject.getMrlAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MrlAttributeLevelsVb vObject){
		String query = "Insert Into MRL_ATTRIBUTE_LEVELS_PEND( " + 
		"MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE_LEVEL_DESC, MRL_ATTRIBUTE_LEVEL_STATUS_NT, " + 
			" MRL_ATTRIBUTE_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlAttributeLevel(), vObject.getMrlAttributeLevelDesc(),
			 vObject.getMrlAttLevelStatusNt(), vObject.getMrlAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUpl(MrlAttributeLevelsVb vObject){
		String query = "Insert Into MRL_ATTRIBUTE_LEVELS_UPL( " + 
		"MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE_LEVEL_DESC, MRL_ATTRIBUTE_LEVEL_STATUS_NT, " + 
			" MRL_ATTRIBUTE_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlAttributeLevel(), vObject.getMrlAttributeLevelDesc(),
			 vObject.getMrlAttLevelStatusNt(), vObject.getMrlAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(MrlAttributeLevelsVb vObject){
		String query = "Insert Into MRL_ATTRIBUTE_LEVELS_PEND( " + 
		"MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE_LEVEL_DESC, MRL_ATTRIBUTE_LEVEL_STATUS_NT, " + 
			" MRL_ATTRIBUTE_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getMrlAttributeLevel(), vObject.getMrlAttributeLevelDesc(), 
			 vObject.getMrlAttLevelStatusNt(), vObject.getMrlAttLevelStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(MrlAttributeLevelsVb vObject){
		String query = "Update MRL_ATTRIBUTE_LEVELS Set " + 
		"MRL_ATTRIBUTE_LEVEL_DESC = ?, MRL_ATTRIBUTE_LEVEL_STATUS_NT = ?, MRL_ATTRIBUTE_LEVEL_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_ATTRIBUTE_LEVEL = ? ";

		Object args[] = {vObject.getMrlAttributeLevelDesc(), vObject.getMrlAttLevelStatusNt(),
		 vObject.getMrlAttLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MrlAttributeLevelsVb vObject){
		String query = "Update MRL_ATTRIBUTE_LEVELS_PEND Set " + 
		"MRL_ATTRIBUTE_LEVEL_DESC = ?, MRL_ATTRIBUTE_LEVEL_STATUS_NT = ?, MRL_ATTRIBUTE_LEVEL_STATUS = ?," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_ATTRIBUTE_LEVEL = ? ";

		Object args[] = {vObject.getMrlAttributeLevelDesc(), vObject.getMrlAttLevelStatusNt(),  
		 vObject.getMrlAttLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MrlAttributeLevelsVb vObject){
		String query = "Delete From MRL_ATTRIBUTE_LEVELS Where " + 
		"MRL_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getMrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MrlAttributeLevelsVb vObject){
		String query = "Delete From MRL_ATTRIBUTE_LEVELS_PEND Where " + 
		"MRL_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getMrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(MrlAttributeLevelsVb vObject){
		String query = "Delete From MRL_ATTRIBUTE_LEVELS_UPL Where " + 
		"MRL_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getMrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(MrlAttributeLevelsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " MRL_ATTRIBUTE_LEVEL:" + vObject.getMrlAttributeLevel();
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
	protected String getAuditString(MrlAttributeLevelsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getMrlAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getMrlAttributeLevelDesc() != null)
				strAudit.append(vObject.getMrlAttributeLevelDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMrlAttLevelStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlAttLevelStatus());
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
	protected ExceptionCode doUpdateApprRecordForNonTrans(MrlAttributeLevelsVb vObject) throws RuntimeCustomException  {
		List<MrlAttributeLevelsVb> collTemp = null;
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		ExceptionCode exceptionCode = null;
		MrlAttributeLevelsVb vObjectlocal = null;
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
		vObjectlocal = ((ArrayList<MrlAttributeLevelsVb>)collTemp).get(0);	
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		vObject.setVerifier(vObjectlocal.getVerifier());
		vObject.setDateLastModified(vObjectlocal.getDateLastModified());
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
		for(MrlAttributesVb lObject : vObject.getMrlAttributesList()){
			if(lObject.isChecked()){
				if(lObject.isNewRecord()){
					exceptionCode = getMrlAttributesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("MRL Attributes - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MRL Attributes - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getMrlAttributesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("MRL Attributes - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MRL Attributes - Modify - Failed -", "-");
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
		exceptionCode.setResponse(vObject.getMrlAttributesList());
		return exceptionCode;
	}
	public MrlAttributesDao getMrlAttributesDao() {
		return mrlAttributesDao;
	}
	public void setMrlAttributesDao(MrlAttributesDao mrlAttributesDao) {
		this.mrlAttributesDao = mrlAttributesDao;
	}
	public boolean compare(MrlAttributeLevelsVb dbObject,MrlAttributeLevelsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(!"-1".equalsIgnoreCase(scrnObject.getMrlAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getMrlAttributeLevel()) && (scrnObject.getMrlAttributeLevel().equalsIgnoreCase(dbObject.getMrlAttributeLevel())))
		if(dbObject.getMrlAttributeLevelDesc().equalsIgnoreCase(scrnObject.getMrlAttributeLevelDesc()))
		if(dbObject.getMrlAttLevelStatus() == scrnObject.getMrlAttLevelStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(MrlAttributeLevelsVb vObject) throws RuntimeCustomException  {
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		List<MrlAttributeLevelsVb> collTemp = null;
		MrlAttributeLevelsVb vObjectlocal = null;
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
			vObjectlocal = ((ArrayList<MrlAttributeLevelsVb>)collTemp).get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			vObject.setVerifier(vObjectlocal.getVerifier());
			vObject.setDateLastModified(vObjectlocal.getDateLastModified());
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
				vObjectlocal = ((ArrayList<MrlAttributeLevelsVb>)collTemp).get(0);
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
		for(MrlAttributesVb lObject : vObject.getMrlAttributesList()){
			if(lObject.isChecked()){
				if(lObject.isNewRecord()){
					exceptionCode = getMrlAttributesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("MRL Attributes - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MRL Attributes - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal =  exceptionCode.getErrorCode();
				}else{
					exceptionCode = getMrlAttributesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("MRL Attributes - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MRL Attributes - Add - Failed -", "-");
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
		exceptionCode.setResponse(vObject.getMrlAttributesList());			
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(MrlAttributeLevelsVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		ExceptionCode exceptionCode = null;
		for(MrlAttributesVb lObject : vObject.getMrlAttributesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getMrlAttributesDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("MRL Attributes - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MRL Attributes - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		exceptionCode.setResponse(vObject.getMrlAttributesList());
		return exceptionCode;
	}

	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(MrlAttributeLevelsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		for(MrlAttributesVb lObject : vObject.getMrlAttributesList()){
			if(lObject.isChecked()){
				exceptionCode = getMrlAttributesDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("MRL Attributes - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MRL Attributes - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		exceptionCode.setResponse(vObject.getMrlAttributesList());		
		return exceptionCode;
	}
	@Override 
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doRejectForTransaction(MrlAttributeLevelsVb vObject)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Reject";
		setServiceDefaults();
		ExceptionCode exceptionCode;
		boolean isChildSelected = false;
		for(MrlAttributesVb lObject :vObject.getMrlAttributesList()){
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
			exceptionCode.setResponse(vObject.getMrlAttributesList());
			return exceptionCode;
		}else{
			exceptionCode = doRejectRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getMrlAttributesList());			
			return exceptionCode;
		}
	}
	@Override
	public ExceptionCode doRejectRecord(MrlAttributeLevelsVb vObject)throws RuntimeCustomException {
		MrlAttributeLevelsVb vObjectlocal = null;
		List<MrlAttributeLevelsVb> collTemp = null;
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
			vObjectlocal = ((ArrayList<MrlAttributeLevelsVb>)collTemp).get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			MrlAttributesVb dObj = new MrlAttributesVb();
			dObj.setMrlAttributeLevel(vObject.getMrlAttributeLevel());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			List<MrlAttributesVb> paObject =  vObject.getMrlAttributesList();
			paObject = (List<MrlAttributesVb>) getMrlAttributesDao().getQueryPopupResults(dObj);			
			for(MrlAttributesVb lObject : paObject){
				exceptionCode = getMrlAttributesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("MRL Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MRL Attributes - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChild(lObject, (List<MrlAttributesVb>) vObject.getMrlAttributesList());					
			}			
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setResponse(vObject.getMrlAttributesList());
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
	private ExceptionCode doRejectChildRecord(MrlAttributeLevelsVb vObject)
	{
		ExceptionCode exceptionCode = null;
		try
		{
			for(MrlAttributesVb lObject : vObject.getMrlAttributesList()){
				if(lObject.isChecked()){
					exceptionCode = getMrlAttributesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("MRL Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MRL Attributes - Reject - Failed -", "-");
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
	public ExceptionCode doApproveForTransaction(MrlAttributeLevelsVb vObject, boolean staticDelete)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Approve";
		setServiceDefaults();
		ExceptionCode exceptionCode;
		boolean isChildSelected = false;
		for(MrlAttributesVb lObject :vObject.getMrlAttributesList()){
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
			exceptionCode.setResponse(vObject.getMrlAttributesList());
			return exceptionCode;
		}else{
			exceptionCode = doApproveRecord(vObject,staticDelete,isChildSelected);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getMrlAttributesList());			
			return exceptionCode;
		}
	}
	public ExceptionCode doApproveRecord(MrlAttributeLevelsVb vObject, boolean staticDelete,boolean isChildSelected) throws RuntimeCustomException {
		MrlAttributeLevelsVb oldContents = null;
		MrlAttributeLevelsVb vObjectlocal = null;
		List<MrlAttributeLevelsVb> collTemp = null;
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

			vObjectlocal = ((ArrayList<MrlAttributeLevelsVb>)collTemp).get(0);

			if (vObjectlocal.getMaker() == this.intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			List<MrlAttributesVb> paObject =  vObject.getMrlAttributesList();
			if(!isChildSelected){
				MrlAttributesVb dObj = new MrlAttributesVb();
				dObj.setMrlAttributeLevel(vObject.getMrlAttributeLevel());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setRecordIndicator(4);
				paObject = (List<MrlAttributesVb>) getMrlAttributesDao().getQueryPopupResults(dObj);
			}
			
			for(MrlAttributesVb lObject : paObject){
				if(lObject.isChecked() || isChildSelected ==false ){
					exceptionCode = getMrlAttributesDao().doApproveRecord(lObject, staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("MRL Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MRL Attributes - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					if(!isChildSelected){					
						updateRIofChild(lObject, (List<MrlAttributesVb>) vObject.getMrlAttributesList());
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
				oldContents = ((ArrayList<MrlAttributeLevelsVb>)collTemp).get(0);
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
	private ExceptionCode doApproveChildRecord(MrlAttributeLevelsVb vObject,boolean staticDelete)
	{
		ExceptionCode exceptionCode = null;
		try
		{
			for(MrlAttributesVb lObject : vObject.getMrlAttributesList()){
				if(lObject.isChecked()){
					exceptionCode = getMrlAttributesDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("MRL Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MRL Attributes - Approve - Failed -", "-");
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
	private void updateRIofChild(MrlAttributesVb lObject , List<MrlAttributesVb>pObject ){
		if(lObject == null || pObject.size() == 0 ||  pObject == null || pObject.isEmpty()  )
		{
			return;
		}
		for(MrlAttributesVb aObject : pObject){
		  if(aObject.getMrlAttribute().equalsIgnoreCase(lObject.getMrlAttribute()))
		  {
			  aObject.setRecordIndicator(lObject.getRecordIndicator());
			  aObject.setMrlAttrStatus(lObject.getMrlAttrStatus());
			  aObject.setMaker(lObject.getMaker());
			  aObject.setVerifier(lObject.getVerifier());
		  }
		}
	}	
	public ExceptionCode insertUplRecord(MrlAttributeLevelsVb vObject)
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
	public void doDeleteUplRecords(MrlAttributeLevelsVb vObject) {
		try {
			deleteUplRecord(vObject);
			getMrlAttributesDao().deleteUplRecord(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(MrlAttributeLevelsVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			retVal = doInsertionUpl(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			//insertIntoUplTables
			if(vObject.getMrlAttributesList() != null){
				for (MrlAttributesVb vObjectlocal: vObject.getMrlAttributesList()) {
					if(!vObjectlocal.isChecked())continue;
					retVal = getMrlAttributesDao().doInsertionUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			List<MrlAttributesVb> objCollection = null;
			if("Approve".equalsIgnoreCase(strCurrentOperation) && !isAttributeChecked(vObject.getMrlAttributesList())){
				objCollection = getMrlAttributesDao().getPendingRecordsByAttrLevel(vObject);
				if(objCollection != null && objCollection.size()>0){
					for (MrlAttributesVb object: objCollection) {
						object.setChecked(true);
						retVal = getMrlAttributesDao().doInsertionUplRecord(object);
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
	private boolean isAttributeChecked(List<MrlAttributesVb> collection){
		if(collection==null|| collection.size()==0)return false;
		for (MrlAttributesVb object:collection) {
			if(object.isChecked())return true;			
		}
		return false;
	}	
	
}
