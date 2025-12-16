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
import com.vision.vb.OucAttributeLevelsVb;
import com.vision.vb.OucAttributesVb;

public class OucAttributeLevelsDao extends AbstractDao<OucAttributeLevelsVb> {
	private OucAttributesDao oucAttributesDao;
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				OucAttributeLevelsVb oucAttributeLevelsVb = new OucAttributeLevelsVb();
				oucAttributeLevelsVb.setOucAttributeLevel(rs.getString("OUC_ATTRIBUTE_LEVEL"));
				oucAttributeLevelsVb.setOucAttrLevelDesc(rs.getString("OUC_ATTRIBUTE_LEVEL_DESC"));
				return oucAttributeLevelsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				OucAttributeLevelsVb oucAttributeLevelsVb = new OucAttributeLevelsVb();
				oucAttributeLevelsVb.setOucAttributeLevel(rs.getString("OUC_ATTRIBUTE_LEVEL"));
				oucAttributeLevelsVb.setOucAttributeLevelDesc(rs.getString("OUC_ATTRIBUTE_LEVEL_DESC"));
				oucAttributeLevelsVb.setOucAttLevelStatusNt(rs.getInt("OUC_ATT_LEVEL_STATUS_NT"));
				oucAttributeLevelsVb.setOucAttLevelStatus(rs.getInt("OUC_ATT_LEVEL_STATUS"));
				oucAttributeLevelsVb.setDbStatus(rs.getInt("OUC_ATT_LEVEL_STATUS"));
				oucAttributeLevelsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				oucAttributeLevelsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				oucAttributeLevelsVb.setMaker(rs.getInt("MAKER"));
				oucAttributeLevelsVb.setVerifier(rs.getInt("VERIFIER"));
				oucAttributeLevelsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				oucAttributeLevelsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				oucAttributeLevelsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return oucAttributeLevelsVb;
			}
		};
		return mapper;
	}

	public List<OucAttributeLevelsVb> getQueryPopupResults(OucAttributeLevelsVb dObj){
		Vector<Object> vect = new Vector<Object>();
		OucAttributesVb dObjVb = dObj.getOucAttributesList().get(0);
		StringBuffer strLevelApprove = new StringBuffer(" SELECT ATTL.OUC_ATTRIBUTE_LEVEL, ATTL.OUC_ATT_LEVEL_STATUS , ATTL.OUC_ATTRIBUTE_LEVEL_DESC FROM OUC_ATTRIBUTE_LEVELS ATTL ");
		StringBuffer strLevelPend = new StringBuffer(" SELECT ATTL.OUC_ATTRIBUTE_LEVEL, ATTL.OUC_ATT_LEVEL_STATUS , ATTL.OUC_ATTRIBUTE_LEVEL_DESC FROM OUC_ATTRIBUTE_LEVELS_PEND ATTL ");
		StringBuffer strAttApprove = new StringBuffer(" ");
		StringBuffer strAttPend = new StringBuffer("  ");
		String strAttAppFromCond = "SELECT DISTINCT ATT.OUC_ATTRIBUTE_LEVEL, X.OUC_ATTRIBUTE_LEVEL_DESC  FROM OUC_ATTRIBUTES ATT";
		String strAttPendFromCond = "SELECT DISTINCT ATT.OUC_ATTRIBUTE_LEVEL, X.OUC_ATTRIBUTE_LEVEL_DESC  FROM OUC_ATTRIBUTES_PEND ATT";
		String strLevelNotExists = " NOT EXISTS (SELECT 'X' FROM OUC_ATTRIBUTE_LEVELS_PEND P WHERE P.OUC_ATTRIBUTE_LEVEL=ATTL.OUC_ATTRIBUTE_LEVEL) ";
		String strAttNotExists = " NOT EXISTS (SELECT 'X' FROM OUC_ATTRIBUTES_PEND P WHERE P.OUC_ATTRIBUTE=ATT.OUC_ATTRIBUTE) ";
		String strSubQryJoinCond = " ATT.OUC_ATTRIBUTE_LEVEL=X.OUC_ATTRIBUTE_LEVEL";
		String orderBy=" ORDER BY OUC_ATTRIBUTE_LEVEL";
		try
		{

            if (dObj.getOucAttLevelStatus() != -1){
				vect.addElement(new Integer(dObj.getOucAttLevelStatus()));
				CommonUtils.addToQuery("ATTL.OUC_ATT_LEVEL_STATUS = ?", strLevelApprove);
				CommonUtils.addToQuery("ATTL.OUC_ATT_LEVEL_STATUS = ?", strLevelPend);
	        }
	        //check if the column [OUC_ATTRIBUTE_LEVEL] should be included in the query
            if (ValidationUtil.isValid(dObj.getOucAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getOucAttributeLevel())){
					vect.addElement(new Integer(dObj.getOucAttributeLevel()));
					CommonUtils.addToQuery("ATTL.OUC_ATTRIBUTE_LEVEL = ?", strLevelApprove);
					CommonUtils.addToQuery("ATTL.OUC_ATTRIBUTE_LEVEL = ?", strLevelPend);
	        } 
	        //check if the column [OUC_ATTRIBUTE_LEVEL_DESC] should be included in the query
			if (ValidationUtil.isValid(dObj.getOucAttributeLevelDesc())){
					vect.addElement("%" + dObj.getOucAttributeLevelDesc().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATTL.OUC_ATTRIBUTE_LEVEL_DESC) LIKE ?", strLevelApprove);
					CommonUtils.addToQuery("UPPER(ATTL.OUC_ATTRIBUTE_LEVEL_DESC) LIKE ?", strLevelPend);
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
	        //check if the column [OUC_ATTRIBUTE] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getOucAttribute())){
					vect.addElement("%" + dObjVb.getOucAttribute().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATT.OUC_ATTRIBUTE) LIKE ?", strAttApprove);
					CommonUtils.addToQuery("UPPER(ATT.OUC_ATTRIBUTE) LIKE ?", strAttPend);
	        }
	        if (dObjVb.getOucAttrStatus() != -1){
					vect.addElement(new Integer(dObjVb.getOucAttrStatus()));
					CommonUtils.addToQuery("ATT.OUC_ATT_STATUS = ?", strAttApprove);
					CommonUtils.addToQuery("ATT.OUC_ATT_STATUS = ?", strAttPend);
	        }
	        //check if the column [OUC_ATT_SHORT_DESC] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getOucAttrDescription())){
					vect.addElement("%" + dObjVb.getOucAttrDescription().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(ATT. OUC_ATT_DESCRIPTION) LIKE ?", strAttApprove);
					CommonUtils.addToQuery("UPPER(ATT. OUC_ATT_DESCRIPTION) LIKE ?", strAttPend);
	        }
	        //check if the column [OUC_ATT_SHORT_DESC] should be included in the query
	        if (ValidationUtil.isValid(dObjVb.getOucAttrShortDesc())){
	        		vect.addElement("%" + dObjVb.getOucAttrShortDesc().toUpperCase() + "%");
	        		CommonUtils.addToQuery("UPPER(ATT.OUC_ATT_SHORT_DESC) LIKE ?", strAttApprove);
	        		CommonUtils.addToQuery("UPPER(ATT.OUC_ATT_SHORT_DESC) LIKE ?", strAttPend);
	        }
	        //check if the column [OUC_ATTRIBUTE_TYPE] should be included in the query
	        if (dObjVb.getOucAttrType() != -1){
					vect.addElement(new Integer(dObjVb.getOucAttrType()));
	        		CommonUtils.addToQuery("ATT.OUC_ATTRIBUTE_TYPE = ?", strAttApprove);
	        		CommonUtils.addToQuery("ATT.OUC_ATTRIBUTE_TYPE = ?", strAttPend);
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
	public List<OucAttributeLevelsVb> getQueryResults(OucAttributeLevelsVb dObj, int intStatus){
		setServiceDefaults();
		List<OucAttributeLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.OUC_ATTRIBUTE_LEVEL, " + 
			"TAppr.OUC_ATTRIBUTE_LEVEL_DESC,TAppr.OUC_ATT_LEVEL_STATUS_NT,TAppr.OUC_ATT_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From OUC_ATTRIBUTE_LEVELS TAppr " + 
			"Where TAppr.OUC_ATTRIBUTE_LEVEL = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.OUC_ATTRIBUTE_LEVEL, " + 
			"TPend.OUC_ATTRIBUTE_LEVEL_DESC,TPend.OUC_ATT_LEVEL_STATUS_NT,TPend.OUC_ATT_LEVEL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From OUC_ATTRIBUTE_LEVELS_PEND TPend " + 
			"Where TPend.OUC_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getOucAttributeLevel());	//[OUC_ATTRIBUTE_LEVEL]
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
	public List<OucAttributeLevelsVb> getOucAttributeLevels(){
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.OUC_ATTRIBUTE_LEVEL, " + 
				"TAppr.OUC_ATTRIBUTE_LEVEL_DESC,TAppr.OUC_ATT_LEVEL_STATUS_NT,TAppr.OUC_ATT_LEVEL_STATUS, " + 
				"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, " + 
				" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From OUC_ATTRIBUTE_LEVELS TAppr order by TAppr.OUC_ATTRIBUTE_LEVEL");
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
	public List<OucAttributeLevelsVb> getQueryResultsForReview(OucAttributeLevelsVb dObj, int intStatus){

		List<OucAttributeLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.OUC_ATTRIBUTE_LEVEL, " + 
			"TAppr.OUC_ATTRIBUTE_LEVEL_DESC,TAppr.OUC_ATT_LEVEL_STATUS_NT,TAppr.OUC_ATT_LEVEL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From OUC_ATTRIBUTE_LEVELS TAppr " + 
			"Where TAppr.OUC_ATTRIBUTE_LEVEL = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.OUC_ATTRIBUTE_LEVEL, " + 
			"TPend.OUC_ATTRIBUTE_LEVEL_DESC,TPend.OUC_ATT_LEVEL_STATUS_NT,TPend.OUC_ATT_LEVEL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From OUC_ATTRIBUTE_LEVELS_PEND TPend " + 
			"Where TPend.OUC_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getOucAttributeLevel());	//[OUC_ATTRIBUTE_LEVEL]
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
	protected List<OucAttributeLevelsVb> selectApprovedRecord(OucAttributeLevelsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<OucAttributeLevelsVb> doSelectPendingRecord(OucAttributeLevelsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "OucAttributeLevels";
		serviceDesc = CommonUtils.getResourceManger().getString("oucAttributeLevels");
		tableName = "OUC_ATTRIBUTE_LEVELS";
		childTableName = "OUC_ATTRIBUTE_LEVELS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(OucAttributeLevelsVb records){return records.getOucAttLevelStatus();}

	@Override
	protected void setStatus(OucAttributeLevelsVb vObject,int status){vObject.setOucAttLevelStatus(status);}

	@Override
	protected int doInsertionAppr(OucAttributeLevelsVb vObject){
		String query = "Insert Into OUC_ATTRIBUTE_LEVELS( " + 
		"OUC_ATTRIBUTE_LEVEL, OUC_ATTRIBUTE_LEVEL_DESC, OUC_ATT_LEVEL_STATUS_NT, " + 
			" OUC_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getOucAttributeLevelDesc(),
			 vObject.getOucAttLevelStatusNt(), vObject.getOucAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(OucAttributeLevelsVb vObject){
		String query = "Insert Into OUC_ATTRIBUTE_LEVELS_PEND( " + 
		"OUC_ATTRIBUTE_LEVEL, OUC_ATTRIBUTE_LEVEL_DESC, OUC_ATT_LEVEL_STATUS_NT, " + 
			" OUC_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getOucAttributeLevelDesc(),
			 vObject.getOucAttLevelStatusNt(), vObject.getOucAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(OucAttributeLevelsVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			retVal = doInsertionUpl(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			//insertIntoUplTables
			if(vObject.getOucAttributesList() != null){
				for (OucAttributesVb vObjectlocal: vObject.getOucAttributesList()) {
					if(!vObjectlocal.isChecked())continue;
					retVal = getOucAttributesDao().doInsertionUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			List<OucAttributesVb> objCollection = null;
			if("Approve".equalsIgnoreCase(strCurrentOperation) && !isAttributeChecked(vObject.getOucAttributesList())){
				objCollection = getOucAttributesDao().getPendingRecordsByAttrLevel(vObject);
				if(objCollection != null && objCollection.size()>0){
					for (OucAttributesVb object: objCollection) {
						object.setChecked(true);
						retVal = getOucAttributesDao().doInsertionUplRecord(object);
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
	private boolean isAttributeChecked(List<OucAttributesVb> collection){
		if(collection==null|| collection.size()==0)return false;
		for (OucAttributesVb object:collection) {
			if(object.isChecked())return true;			
		}
		return false;
	}
	public int doInsertionUpl(OucAttributeLevelsVb vObject){
		String query = "Insert Into OUC_ATTRIBUTE_LEVELS_UPL( " + 
		"OUC_ATTRIBUTE_LEVEL, OUC_ATTRIBUTE_LEVEL_DESC, OUC_ATT_LEVEL_STATUS_NT, " + 
			" OUC_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getOucAttributeLevelDesc(),
			 vObject.getOucAttLevelStatusNt(), vObject.getOucAttLevelStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(OucAttributeLevelsVb vObject){
		String query = "Insert Into OUC_ATTRIBUTE_LEVELS_PEND( " + 
		"OUC_ATTRIBUTE_LEVEL, OUC_ATTRIBUTE_LEVEL_DESC, OUC_ATT_LEVEL_STATUS_NT, " + 
			" OUC_ATT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getOucAttributeLevelDesc(), 
			 vObject.getOucAttLevelStatusNt(), vObject.getOucAttLevelStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(OucAttributeLevelsVb vObject){
		String query = "Update OUC_ATTRIBUTE_LEVELS Set " + 
		"OUC_ATTRIBUTE_LEVEL_DESC = ?, OUC_ATT_LEVEL_STATUS_NT = ?, OUC_ATT_LEVEL_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where OUC_ATTRIBUTE_LEVEL = ? ";

		Object args[] = {vObject.getOucAttributeLevelDesc(), vObject.getOucAttLevelStatusNt(),
		 vObject.getOucAttLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getOucAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(OucAttributeLevelsVb vObject){
		String query = "Update OUC_ATTRIBUTE_LEVELS_PEND Set " + 
		"OUC_ATTRIBUTE_LEVEL_DESC = ?, OUC_ATT_LEVEL_STATUS_NT = ?, OUC_ATT_LEVEL_STATUS = ?," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where OUC_ATTRIBUTE_LEVEL = ? ";

		Object args[] = {vObject.getOucAttributeLevelDesc(), vObject.getOucAttLevelStatusNt(),  
		 vObject.getOucAttLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getOucAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(OucAttributeLevelsVb vObject){
		String query = "Delete From OUC_ATTRIBUTE_LEVELS Where " + 
		"OUC_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getOucAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(OucAttributeLevelsVb vObject){
		String query = "Delete From OUC_ATTRIBUTE_LEVELS_PEND Where " + 
		"OUC_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getOucAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(OucAttributeLevelsVb vObject){
		String query = "Delete From OUC_ATTRIBUTE_LEVELS_UPL Where " + 
		"OUC_ATTRIBUTE_LEVEL = ? " ;

		Object args[] = {vObject.getOucAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(OucAttributeLevelsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " OUC_ATTRIBUTE_LEVEL:" + vObject.getOucAttributeLevel();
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
	protected String getAuditString(OucAttributeLevelsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getOucAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getOucAttributeLevelDesc() != null)
				strAudit.append(vObject.getOucAttributeLevelDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getOucAttLevelStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getOucAttLevelStatus());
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
	protected ExceptionCode doUpdateApprRecordForNonTrans(OucAttributeLevelsVb vObject) throws RuntimeCustomException  {
		List<OucAttributeLevelsVb> collTemp = null;
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		ExceptionCode exceptionCode = null;
		OucAttributeLevelsVb vObjectlocal = null;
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
		vObjectlocal = ((ArrayList<OucAttributeLevelsVb>)collTemp).get(0);		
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
		for(OucAttributesVb lObject : vObject.getOucAttributesList()){
			if(lObject.isChecked()){
				if(lObject.isNewRecord()){
					exceptionCode = getOucAttributesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getOucAttributesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Modify - Failed -", "-");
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
		exceptionCode.setResponse(vObject.getOucAttributesList());
		return exceptionCode;
	}
	public OucAttributesDao getOucAttributesDao() {
		return oucAttributesDao;
	}
	public void setOucAttributesDao(OucAttributesDao oucAttributesDao) {
		this.oucAttributesDao = oucAttributesDao;
	}
	public boolean compare(OucAttributeLevelsVb dbObject,OucAttributeLevelsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(!"-1".equalsIgnoreCase(scrnObject.getOucAttributeLevel()) && !"-1".equalsIgnoreCase(scrnObject.getOucAttributeLevel()) && (scrnObject.getOucAttributeLevel().equalsIgnoreCase(dbObject.getOucAttributeLevel())))
		if(dbObject.getOucAttributeLevelDesc().equalsIgnoreCase(scrnObject.getOucAttributeLevelDesc()))
		if(dbObject.getOucAttLevelStatus() == scrnObject.getOucAttLevelStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(OucAttributeLevelsVb vObject) throws RuntimeCustomException  {
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		List<OucAttributeLevelsVb> collTemp = null;
		OucAttributeLevelsVb vObjectlocal = null;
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
			vObjectlocal = ((ArrayList<OucAttributeLevelsVb>)collTemp).get(0);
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
				vObjectlocal = ((ArrayList<OucAttributeLevelsVb>)collTemp).get(0);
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
		for(OucAttributesVb lObject : vObject.getOucAttributesList()){
			if(lObject.isChecked()){
				if(lObject.isNewRecord()){
					exceptionCode = getOucAttributesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal =  exceptionCode.getErrorCode();
				}else{
					exceptionCode = getOucAttributesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Add - Failed -", "-");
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
		exceptionCode.setResponse(vObject.getOucAttributesList());			
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(OucAttributeLevelsVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		ExceptionCode exceptionCode = null;
		for(OucAttributesVb lObject : vObject.getOucAttributesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getOucAttributesDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		exceptionCode.setResponse(vObject.getOucAttributesList());
		return exceptionCode;
	}

	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(OucAttributeLevelsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		for(OucAttributesVb lObject : vObject.getOucAttributesList()){
			if(lObject.isChecked()){
				exceptionCode = getOucAttributesDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		exceptionCode.setResponse(vObject.getOucAttributesList());		
		return exceptionCode;
	}
	@Override 
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doRejectForTransaction(OucAttributeLevelsVb vObject)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Reject";
		setServiceDefaults();
		ExceptionCode exceptionCode;
		boolean isChildSelected = false;
		for(OucAttributesVb lObject :vObject.getOucAttributesList()){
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
			exceptionCode.setResponse(vObject.getOucAttributesList());
			return exceptionCode;
		}else{
			exceptionCode = doRejectRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setResponse(vObject.getOucAttributesList());			
			return exceptionCode;
		}
	}
	@Override
	public ExceptionCode doRejectRecord(OucAttributeLevelsVb vObject)throws RuntimeCustomException {
		OucAttributeLevelsVb vObjectlocal = null;
		List<OucAttributeLevelsVb> collTemp = null;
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
			vObjectlocal = ((ArrayList<OucAttributeLevelsVb>)collTemp).get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			OucAttributesVb dObj = new OucAttributesVb();
			dObj.setOucAttributeLevel(vObject.getOucAttributeLevel());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			List<OucAttributesVb> paObject =  vObject.getOucAttributesList();
			paObject = (List<OucAttributesVb>) getOucAttributesDao().getQueryPopupResults(dObj);			
			for(OucAttributesVb lObject : paObject){
				exceptionCode = getOucAttributesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChild(lObject, (List<OucAttributesVb>) vObject.getOucAttributesList());					
			}
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setResponse(vObject.getOucAttributesList());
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
	private ExceptionCode doRejectChildRecord(OucAttributeLevelsVb vObject)
	{
		ExceptionCode exceptionCode = null;
		try
		{
			for(OucAttributesVb lObject : vObject.getOucAttributesList()){
				if(lObject.isChecked()){
					exceptionCode = getOucAttributesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Reject - Failed -", "-");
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
	public ExceptionCode doApproveForTransaction(OucAttributeLevelsVb vObject, boolean staticDelete)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Approve";
		setServiceDefaults();
		ExceptionCode exceptionCode;
		boolean isChildSelected = false;
		for(OucAttributesVb lObject :vObject.getOucAttributesList()){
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
			exceptionCode.setResponse(vObject.getOucAttributesList());
			return exceptionCode;
		}else{
			exceptionCode = doApproveRecord(vObject,staticDelete,isChildSelected);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode.setResponse(vObject.getOucAttributesList());			
			return exceptionCode;
		}
	}
	public ExceptionCode doApproveRecord(OucAttributeLevelsVb vObject, boolean staticDelete,boolean isChildSelected) throws RuntimeCustomException {
		OucAttributeLevelsVb oldContents = null;
		OucAttributeLevelsVb vObjectlocal = null;
		List<OucAttributeLevelsVb> collTemp = null;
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

			vObjectlocal = ((ArrayList<OucAttributeLevelsVb>)collTemp).get(0);

			if (vObjectlocal.getMaker() == this.intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			List<OucAttributesVb> paObject =  vObject.getOucAttributesList();
			if(!isChildSelected){
				OucAttributesVb dObj = new OucAttributesVb();
				dObj.setOucAttributeLevel(vObject.getOucAttributeLevel());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setRecordIndicator(4);
				paObject = (List<OucAttributesVb>) getOucAttributesDao().getQueryPopupResults(dObj);
			}
			
			for(OucAttributesVb lObject : paObject){
				if(lObject.isChecked() || isChildSelected ==false ){
					exceptionCode = getOucAttributesDao().doApproveRecord(lObject, staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					if(!isChildSelected){					
						updateRIofChild(lObject, (List<OucAttributesVb>) vObject.getOucAttributesList());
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
				oldContents = ((ArrayList<OucAttributeLevelsVb>)collTemp).get(0);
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
	private ExceptionCode doApproveChildRecord(OucAttributeLevelsVb vObject,boolean staticDelete)
	{
		ExceptionCode exceptionCode = null;
		try
		{
			for(OucAttributesVb lObject : vObject.getOucAttributesList()){
				if(lObject.isChecked()){
					exceptionCode = getOucAttributesDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Approve - Failed -", "-");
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
	private void updateRIofChild(OucAttributesVb lObject , List<OucAttributesVb>pObject ){
		if(lObject == null || pObject.size() == 0 ||  pObject == null || pObject.isEmpty()  )
		{
			return;
		}
		for(OucAttributesVb aObject : pObject){
		  if(aObject.getOucAttribute().equalsIgnoreCase(lObject.getOucAttribute()))
		  {
			  aObject.setRecordIndicator(lObject.getRecordIndicator());
			  aObject.setOucAttrStatus(lObject.getOucAttrStatus());
			  aObject.setMaker(lObject.getMaker());
			  aObject.setVerifier(lObject.getVerifier());
		  }
		}
	}	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(OucAttributeLevelsVb vObject) {
		try {
			deleteUplRecord(vObject);
			getOucAttributesDao().deleteUplRecord(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}
}