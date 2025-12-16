package com.vision.dao;

import java.io.Reader;
import java.io.StringReader;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.BurstFlagVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;


public class BurstFlagDao extends AbstractDao<BurstFlagVb> {
	private final String Separator="!|#";
	protected void setServiceDefaults(){
		serviceName = "RS_BURST_ID";
		serviceDesc = "RS Burst";
		tableName = "RS_BURST_ID";
		childTableName = "RS_BURST_ID";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	
	
		protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BurstFlagVb burstFlagVb = new BurstFlagVb();
				burstFlagVb.setReportId(rs.getString("REPORT_ID"));
				burstFlagVb.setBurstId(rs.getString("BURST_ID"));
				burstFlagVb.setBurstIdDesc(rs.getString("BURSTID_DESCRIPTION"));
				burstFlagVb.setSerialNo(rs.getString("SEQUENCE_NO"));
				burstFlagVb.setPromptvalue1(rs.getString("PROMPT_VALUE_1"));
				burstFlagVb.setPromptvalue2(rs.getString("PROMPT_VALUE_2"));
				burstFlagVb.setPromptvalue3(rs.getString("PROMPT_VALUE_3"));
				burstFlagVb.setPromptvalue4(rs.getString("PROMPT_VALUE_4"));
				burstFlagVb.setPromptvalue5(rs.getString("PROMPT_VALUE_5"));
				burstFlagVb.setPromptvalue6(rs.getString("PROMPT_VALUE_6"));
				burstFlagVb.setPromptdesc1(rs.getString("PROMPT_VALUE_1_DESC"));
				burstFlagVb.setPromptdesc2(rs.getString("PROMPT_VALUE_2_DESC"));
				burstFlagVb.setPromptdesc3(rs.getString("PROMPT_VALUE_3_DESC"));
				burstFlagVb.setPromptdesc4(rs.getString("PROMPT_VALUE_4_DESC"));
				burstFlagVb.setPromptdesc5(rs.getString("PROMPT_VALUE_5_DESC"));
				burstFlagVb.setPromptdesc6(rs.getString("PROMPT_VALUE_6_DESC"));
				burstFlagVb.setEmailto(rs.getString("EMAIL_TO"));
				burstFlagVb.setEmailsubject(rs.getString("EMAIL_SUBJECT"));
				burstFlagVb.setEmailstatus(rs.getString("EMAIL_STATUS"));	
				burstFlagVb.setRsbstatusNt(rs.getInt("RSB_STATUS_NT"));
				burstFlagVb.setRsbStatus(rs.getInt("RSB_STATUS"));
				burstFlagVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				burstFlagVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				burstFlagVb.setMaker(rs.getInt("MAKER"));
				burstFlagVb.setVerifier(rs.getInt("VERIFIER"));
				burstFlagVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				burstFlagVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				burstFlagVb.setDateCreation(rs.getString("DATE_CREATION"));
				if(ValidationUtil.isValid(rs.getString("EMAIL_BODY")))
					burstFlagVb.setEmailbody(rs.getString("EMAIL_BODY").replaceAll("\n","").replaceAll("\r","").replaceAll("\""," "));
					else
					burstFlagVb.setEmailbody(rs.getString("EMAIL_BODY"));
				return burstFlagVb;
			}
		};
		return mapper;
}
	private RowMapper getPromptIdsMapper() {
	RowMapper mapper = new RowMapper() {
		public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
			PromptIdsVb promptIdsVb = new PromptIdsVb();
			promptIdsVb.setPromptId(rs.getString("PROMPT_ID"));
			promptIdsVb.setPromptDesc(rs.getString("PROMPT_DESC"));
			promptIdsVb.setPromptString(rs.getString("PROMPT_STRING"));
			promptIdsVb.setPromptScript(rs.getString("PROMPT_SCRIPT"));
			promptIdsVb.setPromptType(rs.getString("PROMPT_TYPE"));
			promptIdsVb.setPromptTypeAt(rs.getInt("PROMPT_TYPE_AT"));
			promptIdsVb.setDependentPromptId(rs.getString("DEPENDENT_PROMPT_ID"));
			promptIdsVb.setSortStr(rs.getString("SORT_STRING"));
			promptIdsVb.setPromptStatusNt(rs.getInt("PROMPT_STATUS_NT"));
			promptIdsVb.setPromptStatus(rs.getInt("PROMPT_STATUS"));
			promptIdsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
			promptIdsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
			promptIdsVb.setMaker(rs.getLong("MAKER"));
			promptIdsVb.setVerifier(rs.getLong("VERIFIER"));
			promptIdsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
			promptIdsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
			promptIdsVb.setDateCreation(rs.getString("DATE_CREATION"));
			promptIdsVb.setScheduleScript(rs.getString("SCHEDULE_SCRIPT"));
			promptIdsVb.setScheduleSortOrder(rs.getString("SCHEDULE_SCRIPT_ORDER"));
			return promptIdsVb;
		}
	};
	return mapper;
}
private RowMapper getPromptTreeMapper() {
	RowMapper mapper = new RowMapper() {
		public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
			PromptTreeVb promptTreeVb = new PromptTreeVb();
			promptTreeVb.setField1(rs.getString("FIELD_1"));
			promptTreeVb.setField2(rs.getString("FIELD_2"));
			promptTreeVb.setField3(rs.getString("FIELD_3"));
			promptTreeVb.setField4(rs.getString("FIELD_4"));
			promptTreeVb.setPromptId(rs.getString("PROMPT_ID"));
			return promptTreeVb;
		}
	};
	return mapper;
}
	@SuppressWarnings("unchecked")
public List<BurstFlagVb> getPromptsId(BurstFlagVb  burstFlagVb) throws DataAccessException {
		
		String sql = "SELECT REPORT_ID,REPORT_DESCRIPTION,PROMPT_ID_1,PROMPT_ID_2,PROMPT_ID_3,PROMPT_ID_4,PROMPT_ID_5,PROMPT_ID_6 FROM REPORT_SUITE T1 WHERE REPORT_ID = ?";
		Object[] lParams = new Object[1];
		lParams[0] = burstFlagVb.getReportId();
		return  getJdbcTemplate().query(sql, lParams, getPromptMapper());
		
	}
	protected RowMapper<BurstFlagVb> getPromptMapper(){
		RowMapper<BurstFlagVb> mapper = new RowMapper<BurstFlagVb>() {
			public BurstFlagVb mapRow(ResultSet rs, int rowNum) throws SQLException {
				BurstFlagVb burstFlagVb = new BurstFlagVb();
				burstFlagVb.setReportId(rs.getString("REPORT_ID"));
				burstFlagVb.setDescription(rs.getString("REPORT_DESCRIPTION"));
				burstFlagVb.setPromptvalue1(rs.getString("PROMPT_ID_1"));
				burstFlagVb.setPromptvalue2(rs.getString("PROMPT_ID_2"));
				burstFlagVb.setPromptvalue3(rs.getString("PROMPT_ID_3"));
				burstFlagVb.setPromptvalue4(rs.getString("PROMPT_ID_4"));
				burstFlagVb.setPromptvalue5(rs.getString("PROMPT_ID_5"));
				burstFlagVb.setPromptvalue6(rs.getString("PROMPT_ID_6"));
				return burstFlagVb;
			}

		};
		return mapper;
	}
	public List<PromptIdsVb> getQueryForPrompts(String string) {
		setServiceDefaults();
		int intKeyFieldsCount = 1;
		String query = new String("SELECT PROMPT_ID, PROMPT_DESC, PROMPT_STRING, PROMPT_SCRIPT, PROMPT_TYPE_AT, PROMPT_TYPE, " +
				"DEPENDENT_PROMPT_ID, PROMPT_STATUS_NT, PROMPT_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, " +
				"RECORD_INDICATOR_NT, RECORD_INDICATOR, SORT_STRING,SCHEDULE_SCRIPT,SCHEDULE_SCRIPT_ORDER FROM PROMPT_IDS WHERE PROMPT_ID = ?");
		try{
			Object params[] = new Object[intKeyFieldsCount];
			params[0] = string;
			return getJdbcTemplate().query(query, params, getPromptIdsMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public List<PromptTreeVb> getTreePromptData(PromptIdsVb prompt){
		setServiceDefaults();
		String query = "SELECT FIELD_1, FIELD_2, FIELD_3, FIELD_4, PROMPT_ID FROM " +
				"PROMPTS_STG WHERE VISION_ID = ? AND SESSION_ID= ? AND PROMPT_ID = ? ";
		String sessionId = String.valueOf(System.currentTimeMillis());
		CallableStatementCreator creator = new TreePromptCallableStatement(prompt, sessionId, String.valueOf(intCurrentUserId));
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		PromptTreeVb result = (PromptTreeVb) getJdbcTemplate().execute(creator, callBack);
		if(result != null && "0".equalsIgnoreCase(result.getStatus())){
			String[] params = new String[3];
			params[0] = String.valueOf(intCurrentUserId);
			params[1] = sessionId;
			params[2] = prompt.getPromptId();
			prompt.setFilterStr(result.getFilterString());
			if(ValidationUtil.isValid(prompt.getSortStr())){
				query = query+ " " + prompt.getSortStr();
			}
			return getJdbcTemplate().query(query, params, getPromptTreeMapper());
		}else if(result != null && "1".equalsIgnoreCase(result.getStatus())){
			return new ArrayList<PromptTreeVb>(0);
		}
		throw new RuntimeCustomException(result.getErrorMessage());
	}
	class TreePromptCallableStatement implements CallableStatementCreator,CallableStatementCallback  {
		private PromptIdsVb vObject = null;
		private String currentTimeAsSessionId = null;
		private String visionId = null; 
		public TreePromptCallableStatement(PromptIdsVb vObject,String currentTimeAsSessionId,String visionId){
			this.vObject = vObject;
			this.currentTimeAsSessionId = currentTimeAsSessionId;
			this.visionId = visionId;
		}
	public List<PromptTreeVb> getComboPromptData(PromptIdsVb prompt, PromptTreeVb promptInputVb){
		setServiceDefaults();
		String query = "SELECT FIELD_1, FIELD_2, FIELD_3, FIELD_4, PROMPT_ID FROM PROMPTS_STG WHERE VISION_ID = ? AND SESSION_ID= ? AND PROMPT_ID = ?";
		Connection con = null;
		strCurrentOperation = "Prompts";
		CallableStatement cs =  null;
		try{
			if(!ValidationUtil.isValid(prompt.getPromptScript())){
				strErrorDesc = "Invalid prompt script in Prompt Ids table for Prompt Id["+prompt.getPromptId()+"].";
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
			}
			String sessionId = String.valueOf(System.currentTimeMillis());
			con = getConnection();
			cs = con.prepareCall("{call "+prompt.getPromptScript()+"}");
			int parameterCount = prompt.getPromptScript().split("\\?").length -1;

			if(parameterCount != 7 && parameterCount > 6){
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
	        	if(promptInputVb == null){
		        	cs.setString(4, "");//Filter Condition	        		
	        	}else{
		        	cs.setString(4, promptInputVb.getField1());//Filter Condition
	        	}
	        	cs.registerOutParameter(5, java.sql.Types.VARCHAR);//filterString
		        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(7, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
			}else if(parameterCount == 7){
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
	        	if(promptInputVb == null){
		        	cs.setString(4, "");//Filter Condition	
		        	cs.setString(5, "");//Filter Condition	        		
	        	}else{
		        	cs.setString(4, promptInputVb.getField1());//Filter Condition
		        	cs.setString(5, promptInputVb.getField2());//Filter Condition
	        	}
		        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(7, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
			}else if(parameterCount == 6){
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
	        	if(promptInputVb == null){
		        	cs.setString(4, "");//Filter Condition	        		
	        	}else{
		        	cs.setString(4, promptInputVb.getField1());//Filter Condition
	        	}
		        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(6, java.sql.Types.VARCHAR);  //Error Message
			}else{
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
		        cs.registerOutParameter(4, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Error Message
			}
//			ResultSet rs = cs.executeQuery();
			cs.execute();
			PromptTreeVb promptTreeVb = new PromptTreeVb();
	        if(parameterCount != 7 && parameterCount > 6){
	            promptTreeVb.setFilterString(cs.getString(5));
	            prompt.setFilterStr(cs.getString(5));
	            promptTreeVb.setStatus(cs.getString(6));
	            promptTreeVb.setErrorMessage(cs.getString(7));
	        }else if(parameterCount ==7){
	            promptTreeVb.setStatus(cs.getString(6));
	            promptTreeVb.setErrorMessage(cs.getString(7));
	        }else if(parameterCount ==6){
	            promptTreeVb.setStatus(cs.getString(5));
	            promptTreeVb.setErrorMessage(cs.getString(6));
	        }else{
	        	promptTreeVb.setStatus(cs.getString(4));
	            promptTreeVb.setErrorMessage(cs.getString(5));
	        }
		    cs.close();
			if(promptTreeVb != null && "0".equalsIgnoreCase(promptTreeVb.getStatus())){
				String[] params = new String[3];
				params[0] = String.valueOf(intCurrentUserId);
				params[1] = sessionId;
				params[2] = prompt.getPromptId();
				if(ValidationUtil.isValid(prompt.getSortStr())){
					query = query+ " " + prompt.getSortStr();
				}
				return getJdbcTemplate().query(query, params, getPromptTreeMapper());
			}else if(promptTreeVb != null && "1".equalsIgnoreCase(promptTreeVb.getStatus())){
				return new ArrayList<PromptTreeVb>(0);
			}
			throw new RuntimeCustomException(promptTreeVb.getErrorMessage());
		}catch(SQLException ex){
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException("","",ex));
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
	@Override
	public CallableStatement createCallableStatement(Connection connection) throws SQLException {
		CallableStatement cs = connection.prepareCall("{call "+vObject.getPromptScript()+"}");
		cs.setString(1, visionId);//VisionId
        cs.setString(2, currentTimeAsSessionId);//Session Id
    	cs.setString(3, vObject.getPromptId());//Prompt Id
    	cs.registerOutParameter(4, java.sql.Types.VARCHAR);//filterString
        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status 
        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
		p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
		p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
        cs.registerOutParameter(6, java.sql.Types.VARCHAR);  //Error Message
		return cs;
	}
	@Override
	public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
//        ResultSet rs = cs.executeQuery();
		cs.execute();
        PromptTreeVb promptTreeVb = new PromptTreeVb();
        promptTreeVb.setFilterString(cs.getString(4));
        promptTreeVb.setStatus(cs.getString(5));
        promptTreeVb.setErrorMessage(cs.getString(6));
	        cs.close();
        return promptTreeVb;
	}
 }
	public List<PromptTreeVb> getComboPromptData(PromptIdsVb prompt, PromptTreeVb promptInputVb){
		setServiceDefaults();
		String query = "SELECT FIELD_1, FIELD_2, FIELD_3, FIELD_4, PROMPT_ID FROM PROMPTS_STG WHERE VISION_ID = ? AND SESSION_ID= ? AND PROMPT_ID = ?";
		Connection con = null;
		strCurrentOperation = "Prompts";
		CallableStatement cs =  null;
		try{
			if(!ValidationUtil.isValid(prompt.getPromptScript())){
				strErrorDesc = "Invalid prompt script in Prompt Ids table for Prompt Id["+prompt.getPromptId()+"].";
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
			}
			String sessionId = String.valueOf(System.currentTimeMillis());
			con = getConnection();
			cs = con.prepareCall("{call "+prompt.getPromptScript()+"}");
			int parameterCount = prompt.getPromptScript().split("\\?").length -1;

			if(parameterCount != 7 && parameterCount > 6){
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
	        	if(promptInputVb == null){
		        	cs.setString(4, "");//Filter Condition	        		
	        	}else{
		        	cs.setString(4, promptInputVb.getField1());//Filter Condition
	        	}
	        	cs.registerOutParameter(5, java.sql.Types.VARCHAR);//filterString
		        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(7, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
			}else if(parameterCount == 7){
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
	        	if(promptInputVb == null){
		        	cs.setString(4, "");//Filter Condition	
		        	cs.setString(5, "");//Filter Condition	        		
	        	}else{
		        	cs.setString(4, promptInputVb.getField1());//Filter Condition
		        	cs.setString(5, promptInputVb.getField2());//Filter Condition
	        	}
		        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(7, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
			}else if(parameterCount == 6){
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
	        	if(promptInputVb == null){
		        	cs.setString(4, "");//Filter Condition	        		
	        	}else{
		        	cs.setString(4, promptInputVb.getField1());//Filter Condition
	        	}
		        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(6, java.sql.Types.VARCHAR);  //Error Message
			}else{
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
		        cs.registerOutParameter(4, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Error Message
			}
//			ResultSet rs = cs.executeQuery();
			cs.execute();
			PromptTreeVb promptTreeVb = new PromptTreeVb();
	        if(parameterCount != 7 && parameterCount > 6){
	            promptTreeVb.setFilterString(cs.getString(5));
	            prompt.setFilterStr(cs.getString(5));
	            promptTreeVb.setStatus(cs.getString(6));
	            promptTreeVb.setErrorMessage(cs.getString(7));
	        }else if(parameterCount ==7){
	            promptTreeVb.setStatus(cs.getString(6));
	            promptTreeVb.setErrorMessage(cs.getString(7));
	        }else if(parameterCount ==6){
	            promptTreeVb.setStatus(cs.getString(5));
	            promptTreeVb.setErrorMessage(cs.getString(6));
	        }else{
	        	promptTreeVb.setStatus(cs.getString(4));
	            promptTreeVb.setErrorMessage(cs.getString(5));
	        }
		    cs.close();
			if(promptTreeVb != null && "0".equalsIgnoreCase(promptTreeVb.getStatus())){
				String[] params = new String[3];
				params[0] = String.valueOf(intCurrentUserId);
				params[1] = sessionId;
				params[2] = prompt.getPromptId();
				if(ValidationUtil.isValid(prompt.getSortStr())){
					query = query+ " " + prompt.getSortStr();
				}
				return getJdbcTemplate().query(query, params, getPromptTreeMapper());
			}else if(promptTreeVb != null && "1".equalsIgnoreCase(promptTreeVb.getStatus())){
				return new ArrayList<PromptTreeVb>(0);
			}
			throw new RuntimeCustomException(promptTreeVb.getErrorMessage());
		}catch(SQLException ex){
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException("","",ex));
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
	public List<PromptTreeVb> getBusrtComboPromptData(PromptIdsVb prompt, PromptTreeVb promptInputVb){
		setServiceDefaults();
		String query = "SELECT FIELD_1, FIELD_2, FIELD_3, FIELD_4, PROMPT_ID FROM PROMPTS_STG WHERE VISION_ID = ? AND SESSION_ID= ? AND PROMPT_ID = ?";
		Connection con = null;
		strCurrentOperation = "Prompts";
		CallableStatement cs =  null;
		try{
			if(!ValidationUtil.isValid(prompt.getScheduleScript())){
				strErrorDesc = "Invalid Procedure";
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
			}
				
			String sessionId = String.valueOf(System.currentTimeMillis());
			con = getConnection();
			cs = con.prepareCall("{call "+prompt.getScheduleScript()+"}");
			int parameterCount = prompt.getScheduleScript().split("\\?").length -1;
			if(parameterCount > 6){
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
	        	if(promptInputVb == null){
		        	cs.setString(4, "");//Filter Condition
	        	}else{
		        	cs.setString(4, promptInputVb.getField1());//Filter Condition
	        	}
	        	cs.registerOutParameter(5, java.sql.Types.VARCHAR);//filterString
		        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(7, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
			}else if(parameterCount == 6){
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
	        	if(promptInputVb == null){
		        	cs.setString(4, "");//Filter Condition
	        	}else{
		        	cs.setString(4, promptInputVb.getField1());//Filter Condition
	        	}
		        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(6, java.sql.Types.VARCHAR);  //Error Message
			}else{
				cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
		        cs.setString(2, sessionId);//Session Id
	        	cs.setString(3, prompt.getPromptId());//Prompt Id
		        cs.registerOutParameter(4, java.sql.Types.VARCHAR); //Status 
		        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
  				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
  				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
		        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Error Message
			}
//			ResultSet rs = cs.executeQuery();
			cs.execute();
			PromptTreeVb promptTreeVb = new PromptTreeVb();
	        if(parameterCount > 6){
	            promptTreeVb.setFilterString(cs.getString(5));
	            prompt.setFilterStr(cs.getString(5));
	            promptTreeVb.setStatus(cs.getString(6));
	            promptTreeVb.setErrorMessage(cs.getString(7));
	        }else if(parameterCount ==6){
	            promptTreeVb.setStatus(cs.getString(5));
	            promptTreeVb.setErrorMessage(cs.getString(6));
	        }else{
	        	promptTreeVb.setStatus(cs.getString(4));
	            promptTreeVb.setErrorMessage(cs.getString(5));
	        }
		    cs.close();
			if(promptTreeVb != null && "0".equalsIgnoreCase(promptTreeVb.getStatus())){
				String[] params = new String[3];
				params[0] = String.valueOf(intCurrentUserId);
				params[1] = sessionId;
				params[2] = prompt.getPromptId();
				if(ValidationUtil.isValid(prompt.getScheduleSortOrder())){ 
					query = query+ " " + prompt.getScheduleSortOrder();
				}
				return getJdbcTemplate().query(query, params, getPromptTreeMapper());
			}else if(promptTreeVb != null && "1".equalsIgnoreCase(promptTreeVb.getStatus())){
				return new ArrayList<PromptTreeVb>(0);
			}
			throw new RuntimeCustomException(promptTreeVb.getErrorMessage());
		}catch(SQLException ex){
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException("","",ex));
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BurstFlagVb burstFlagVb = new BurstFlagVb();
				burstFlagVb.setReportId(rs.getString("REPORT_ID"));
				burstFlagVb.setDescription(ValidationUtil.isValid(rs.getString("REPORT_DESCRIPTION"))?rs.getString("REPORT_DESCRIPTION").replaceAll(",",""):"");
				burstFlagVb.setBurstId(rs.getString("BURST_ID"));
				burstFlagVb.setBurstIdDesc(ValidationUtil.isValid(rs.getString("BURSTID_DESCRIPTION"))?rs.getString("BURSTID_DESCRIPTION"):"");
				return burstFlagVb;
			}
		};
		return mapper;
	}
public List<BurstFlagVb> getQueryResults(BurstFlagVb dObj, int intStatus){
	  
	//String CalLeBook = removeDescLeBook(dObj.getLeBook());
	Vector<Object> params = new Vector<Object>();
	
	StringBuffer strBufApprove = new StringBuffer("SELECT TAppr.REPORT_ID, TAppr.BURST_ID ,TAppr.BURSTID_DESCRIPTION ,TAppr.SEQUENCE_NO, TAppr.PROMPT_VALUE_1, TAppr.PROMPT_VALUE_2, "+
			" TAppr.PROMPT_VALUE_3, TAppr.PROMPT_VALUE_4, TAppr.PROMPT_VALUE_5, TAppr.PROMPT_VALUE_6, TAppr.PROMPT_VALUE_1_DESC, TAppr.PROMPT_VALUE_2_DESC, "+
			" TAppr.PROMPT_VALUE_3_DESC, TAppr.PROMPT_VALUE_4_DESC, TAppr.PROMPT_VALUE_5_DESC ,TAppr.PROMPT_VALUE_6_DESC ,TAppr.EMAIL_TO, TAppr.EMAIL_STATUS, "+
			" TAppr.EMAIL_SUBJECT, TAppr.EMAIL_BODY,  TAppr.RSB_STATUS_NT, "+
			" TAppr.RSB_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR , TAppr.MAKER , TAppr.VERIFIER, TAppr.INTERNAL_STATUS, "+
			" format(TAppr.DATE_LAST_MODIFIED,'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, format(TAppr.DATE_CREATION,'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
			" FROM RS_BURST_ID TAppr ");   
	
	String strWhereNotExists = new String(" Not Exists (Select 'X' From RS_BURST_PEND TPend Where TPend.REPORT_ID = TAppr.REPORT_ID "
			+ "AND TPend.BURST_ID = TAppr.BURST_ID AND TPEND.SEQUENCE_NO = TAPPR.SEQUENCE_NO )");
	
	StringBuffer strBufPending = new StringBuffer("SELECT TPend.REPORT_ID, TPend.BURST_ID, TPEND.BURSTID_DESCRIPTION ,TPend.SEQUENCE_NO, TPend.PROMPT_VALUE_1, TPend.PROMPT_VALUE_2, "+
			" TPend.PROMPT_VALUE_3, TPend.PROMPT_VALUE_4, TPend.PROMPT_VALUE_5, TPend.PROMPT_VALUE_6, TPend.PROMPT_VALUE_1_DESC, TPend.PROMPT_VALUE_2_DESC, "+
			" TPend.PROMPT_VALUE_3_DESC, TPend.PROMPT_VALUE_4_DESC, TPend.PROMPT_VALUE_5_DESC ,TPend.PROMPT_VALUE_6_DESC ,TPend.EMAIL_TO, TPend.EMAIL_STATUS, "+
			" TPend.EMAIL_SUBJECT, TPend.EMAIL_BODY , TPend.RSB_STATUS_NT, "+
			" TPend.RSB_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR , TPend.MAKER , TPend.VERIFIER, TPend.INTERNAL_STATUS, "+
			" format(TPend.DATE_LAST_MODIFIED,'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, format(TPend.DATE_CREATION,'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
			" FROM RS_BURST_ID TPend ");
	try
	{
		if (ValidationUtil.isValid(dObj.getReportId())){
			params.addElement(new String(dObj.getReportId()));
			CommonUtils.addToQuery("TAppr.REPORT_ID = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.REPORT_ID = ?", strBufPending);
		}
		
		if (ValidationUtil.isValid(dObj.getBurstId())){
			params.addElement(new String(dObj.getBurstId()));
			CommonUtils.addToQuery("TAppr.BURST_ID = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.BURST_ID = ?", strBufPending);
		}
		
		if (ValidationUtil.isValid(dObj.getSerialNo())){
			params.addElement(new String(dObj.getSerialNo()));
			CommonUtils.addToQuery("TAppr.SEQUENCE_NO = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.SEQUENCE_NO = ?", strBufPending);
		}
		
		if (ValidationUtil.isValid(dObj.getEmailstatus())){
			params.addElement(new String(dObj.getEmailstatus()));
			CommonUtils.addToQuery("TAppr.EMAIL_STATUS = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.EMAIL_STATUS = ?", strBufPending);
		}
		if (ValidationUtil.isValid(dObj.getEmailto())){
			params.addElement("%" + dObj.getEmailto().toUpperCase() + "%");
			CommonUtils.addToQuery("UPPER(TAppr.EMAIL_TO) LIKE ?", strBufApprove);
			CommonUtils.addToQuery("UPPER(TPend.EMAIL_TO) LIKE ?", strBufPending);
		}
		if (dObj.getRsbStatus() != -1){
			params.addElement(new Integer(dObj.getRsbStatus()));
			CommonUtils.addToQuery("TAppr.RSB_STATUS = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.RSB_STATUS = ?", strBufPending);
		}
		if (dObj.getRecordIndicator() != -1){
			if (dObj.getRecordIndicator() > 3){
				params.addElement(new Integer(0));
				CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
			}else{
				params.addElement(new Integer(dObj.getRecordIndicator()));
				CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
			}
		}
		String orderBy=" Order By REPORT_ID, BURST_ID, SEQUENCE_NO ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
		
	}catch(Exception ex){
		
		ex.printStackTrace();
		logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
		logger.error("UNION");
		logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

		if (params != null)
			for(int i=0 ; i< params.size(); i++)
				logger.error("objParams[" + i + "]" + params.get(i).toString());
		return null;

	}
}

public List<BurstFlagVb> getQueryPopupResults(BurstFlagVb dObj){
	    Vector<Object> params = new Vector<Object>();
			
		StringBuffer strBufApprove = new StringBuffer("SELECT DISTINCT TAPPR.REPORT_ID, (SELECT REPORT_DESCRIPTION FROM REPORT_SUITE RS WHERE TAPPR.REPORT_ID = RS.REPORT_ID) REPORT_DESCRIPTION, TAPPR.BURST_ID ,TAPPR.BURSTID_DESCRIPTION FROM RS_BURST_ID TAPPR ");
		
		String strWhereNotExists = new String(" Not Exists (Select 'X' From RS_BURST_PEND TPend Where TPend.REPORT_ID = TAppr.REPORT_ID "
				+ "AND TPend.BURST_ID = TAppr.BURST_ID AND TPEND.SEQUENCE_NO = TAPPR.SEQUENCE_NO )");
		
		StringBuffer strBufPending = new StringBuffer("SELECT DISTINCT TPEND.REPORT_ID, (SELECT REPORT_DESCRIPTION FROM REPORT_SUITE RS WHERE TPEND.REPORT_ID = RS.REPORT_ID) REPORT_DESCRIPTION, TPEND.BURST_ID ,TPEND.BURSTID_DESCRIPTION FROM RS_BURST_ID TPEND ");
				
		try
		{
			
			if (ValidationUtil.isValid(dObj.getReportId())){
				params.addElement(new String(dObj.getReportId()));
				CommonUtils.addToQuery("TAppr.REPORT_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REPORT_ID = ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getBurstId())){
				params.addElement(new String(dObj.getBurstId()));
				CommonUtils.addToQuery("TAppr.BURST_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BURST_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBurstIdDesc())){
				params.addElement(new String(dObj.getBurstIdDesc()));
				CommonUtils.addToQuery("TAppr.BURSTID_DESCRIPTION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BURSTID_DESCRIPTION = ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getSerialNo())){
				params.addElement(new String(dObj.getSerialNo()));
				CommonUtils.addToQuery("TAppr.SEQUENCE_NO = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SEQUENCE_NO = ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getEmailstatus())){
				params.addElement(new String(dObj.getEmailstatus()));
				CommonUtils.addToQuery("TAppr.EMAIL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.EMAIL_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEmailto())){
				params.addElement("%" + dObj.getEmailto().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.EMAIL_TO) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.EMAIL_TO) LIKE ?", strBufPending);
			}
			if (dObj.getRsbStatus() != -1){
				params.addElement(new Integer(dObj.getRsbStatus()));
				CommonUtils.addToQuery("TAppr.RSB_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RSB_STATUS = ?", strBufPending);
			}
			
			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}else{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
			String orderBy=" Order By REPORT_ID, BURST_ID";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
@Override
protected int getStatus(BurstFlagVb records){return records.getRsbStatus();}
@Override
protected void setStatus(BurstFlagVb vObject,int status){vObject.setRsbStatus(status);}

protected int doInsertionAppr(BurstFlagVb vObject){
	PreparedStatement ps= null;
	    int result=0;
		try {
	  String query =" INSERT INTO RS_BURST_ID (REPORT_ID, BURST_ID, BURSTID_DESCRIPTION,SEQUENCE_NO, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3, PROMPT_VALUE_4, PROMPT_VALUE_5, PROMPT_VALUE_6, "+
		            " PROMPT_VALUE_1_DESC, PROMPT_VALUE_2_DESC, PROMPT_VALUE_3_DESC, PROMPT_VALUE_4_DESC, PROMPT_VALUE_5_DESC,PROMPT_VALUE_6_DESC, EMAIL_TO, EMAIL_SUBJECT, "+
		            " RSB_STATUS_NT, RSB_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
		            " DATE_LAST_MODIFIED,DATE_CREATION, EMAIL_BODY, NEXT_SCHEDULE_DATE) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, GetDate())";

		Object[] args = {vObject.getReportId(),vObject.getBurstId().toUpperCase(),vObject.getBurstIdDesc(),vObject.getSerialNo(), vObject.getPromptvalue1(), vObject.getPromptvalue2(),vObject.getPromptvalue3(), vObject.getPromptvalue4(), vObject.getPromptvalue5(), vObject.getPromptvalue6(), 
		vObject.getPromptdesc1(), vObject.getPromptdesc2(), vObject.getPromptdesc3(), vObject.getPromptdesc4(), vObject.getPromptdesc5(), vObject.getPromptdesc6(), vObject.getEmailto(), vObject.getEmailsubject(),  
	    vObject.getRsbstatusNt(), vObject.getRsbStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus() }; 
					
			ps= getConnection().prepareStatement(query);
			for(int i=1;i<=args.length;i++){
				ps.setObject(i,args[i-1]);	
			}
			
			String Emailbody = vObject.getEmailbody();
			try{
				if(Emailbody.equalsIgnoreCase(null))
					Emailbody="";
			}catch(Exception e){
				Emailbody="";
			}
			Reader reader = new StringReader(Emailbody);
			ps.setCharacterStream(args.length+1, reader, Emailbody.length());
			result = ps.executeUpdate();
			
		 if(ValidationUtil.isValid(vObject.getEmailbody())){
			vObject.setEmailbody(vObject.getEmailbody().replaceAll("\n","").replaceAll("\r","").replaceAll("\""," "));
			}
			
	  }catch (Exception e){
			System.out.println(e.getMessage());
			strErrorDesc = e.getMessage();
			logger.error("Update Error : "+e.getMessage());
		}finally{
			if (ps != null) {
				try {
					ps.close();
					ps=null;
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return result;
    }	
protected int doInsertionPend(BurstFlagVb vObject){	  
    int result=0;
	try {
  String query =" Insert Into RS_BURST_PEND (REPORT_ID, BURST_ID, BURSTID_DESCRIPTION,SEQUENCE_NO, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3, PROMPT_VALUE_4, PROMPT_VALUE_5, PROMPT_VALUE_6, "+
	            " PROMPT_VALUE_1_DESC, PROMPT_VALUE_2_DESC, PROMPT_VALUE_3_DESC, PROMPT_VALUE_4_DESC, PROMPT_VALUE_5_DESC,PROMPT_VALUE_6_DESC, EMAIL_TO, EMAIL_SUBJECT, EMAIL_BODY, "+
	            " RSB_STATUS_NT, RSB_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
	            " DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

	Object[] args = {vObject.getReportId(), vObject.getBurstId().toUpperCase(),vObject.getBurstIdDesc(),vObject.getSerialNo(), vObject.getPromptvalue1(), vObject.getPromptvalue2(),vObject.getPromptvalue3(), vObject.getPromptvalue4(), vObject.getPromptvalue5(), vObject.getPromptvalue6(), 
	vObject.getPromptdesc1(), vObject.getPromptdesc2(), vObject.getPromptdesc3(), vObject.getPromptdesc4(), vObject.getPromptdesc5(), vObject.getPromptdesc6(), vObject.getEmailto(), vObject.getEmailsubject(),  
	vObject.getRsbstatusNt(), vObject.getRsbStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()}; 

		
		PreparedStatement ps= getConnection().prepareStatement(query);
		for(int i=1;i<=args.length;i++){
			ps.setObject(i,args[i-1]);	
		}
		
		String Emailbody = vObject.getEmailbody();
		try{
			if(Emailbody.equalsIgnoreCase(null))
				Emailbody="";
		}catch(Exception e){
			Emailbody="";
		}
		Reader reader = new StringReader(Emailbody);
		ps.setCharacterStream(args.length+1, reader, Emailbody.length());
		
  }catch (Exception e){
		System.out.println(e.getMessage());
		strErrorDesc = e.getMessage();
		logger.error("Update Error : "+e.getMessage());
	}
	return result;
}
protected int doInsertionPendWithDc(BurstFlagVb vObject){	  
    int result=0;
	try {
  String query =" Insert Into RS_BURST_PEND (REPORT_ID, BURST_ID, BURSTID_DESCRIPTION, SEQUENCE_NO, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3, PROMPT_VALUE_4, PROMPT_VALUE_5, PROMPT_VALUE_6, "+
	            " PROMPT_VALUE_1_DESC, PROMPT_VALUE_2_DESC, PROMPT_VALUE_3_DESC, PROMPT_VALUE_4_DESC, PROMPT_VALUE_5_DESC,PROMPT_VALUE_6_DESC, EMAIL_TO, EMAIL_SUBJECT, EMAIL_BODY, "+
	            " RSB_STATUS_NT, RSB_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
	            " DATE_LAST_MODIFIED,DATE_CREATION, NEXT_SCHEDULE_DATE ) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103), GetDate())";

	Object[] args = {vObject.getReportId(),vObject.getBurstId().toUpperCase(),vObject.getBurstIdDesc(),vObject.getSerialNo(), vObject.getPromptvalue1(), vObject.getPromptvalue2(),vObject.getPromptvalue3(), vObject.getPromptvalue4(), vObject.getPromptvalue5(), vObject.getPromptvalue6(), 
	vObject.getPromptdesc1(), vObject.getPromptdesc2(), vObject.getPromptdesc3(), vObject.getPromptdesc4(), vObject.getPromptdesc5(), vObject.getPromptdesc6(), vObject.getEmailto(), vObject.getEmailsubject(),  
	vObject.getRsbstatusNt(), vObject.getRsbStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()}; 

		
		PreparedStatement ps= getConnection().prepareStatement(query);
		for(int i=1;i<=args.length;i++){
			ps.setObject(i,args[i-1]);	
		}
		
		String Emailbody = vObject.getEmailbody();
		try{
			if(Emailbody.equalsIgnoreCase(null))
				Emailbody="";
		}catch(Exception e){
			Emailbody="";
		}
		Reader reader = new StringReader(Emailbody);
		ps.setCharacterStream(args.length+1, reader, Emailbody.length());
		
  }catch (Exception e){
		System.out.println(e.getMessage());
		strErrorDesc = e.getMessage();
		logger.error("Update Error : "+e.getMessage());
	}
	return result;
}
protected int doUpdateAppr(BurstFlagVb vObject){
	PreparedStatement ps= null;
	String query = " UPDATE RS_BURST_ID SET  PROMPT_VALUE_1 =?, PROMPT_VALUE_2 = ?, PROMPT_VALUE_3 =?, PROMPT_VALUE_4 =?,	PROMPT_VALUE_5 = ?, "+
	               " PROMPT_VALUE_6 =?, PROMPT_VALUE_1_DESC = ?, PROMPT_VALUE_2_DESC = ?, PROMPT_VALUE_3_DESC = ?, PROMPT_VALUE_4_DESC = ?, PROMPT_VALUE_5_DESC = ?,"+
			       " PROMPT_VALUE_6_DESC =?, EMAIL_TO = ?, EMAIL_SUBJECT =? ,RSB_STATUS_NT =?, RSB_STATUS = ?, "+
			       " RECORD_INDICATOR_NT =?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ? ,INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()  "+
			       " WHERE REPORT_ID = ? AND BURST_ID = ? AND BURSTID_DESCRIPTION = ? AND SEQUENCE_NO = ? ";
	
	Object[] args = {vObject.getPromptvalue1(), vObject.getPromptvalue2(), vObject.getPromptvalue3(), vObject.getPromptvalue4(), vObject.getPromptvalue5(), vObject.getPromptvalue6(),
			         vObject.getPromptdesc1(), vObject.getPromptdesc2(), vObject.getPromptdesc3(), vObject.getPromptdesc4(), vObject.getPromptdesc5(),vObject.getPromptdesc6(),
			         vObject.getEmailto() ,vObject.getEmailsubject() , vObject.getRsbstatusNt(), vObject.getRsbStatus(),
			         vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(), vObject.getReportId(),vObject.getBurstId().toUpperCase(),vObject.getBurstIdDesc(),vObject.getSerialNo()};
	
	int result = getJdbcTemplate().update(query,args);
	 try {
		 if(result == Constants.SUCCESSFUL_OPERATION){
				query = "UPDATE RS_BURST_ID SET EMAIL_BODY = ? "+
						" where REPORT_ID = ? AND BURST_ID = ? AND BURSTID_DESCRIPTION = ? AND SEQUENCE_NO = ?";
				ps= getConnection().prepareStatement(query);
				String emailBody = vObject.getEmailbody();
				try{
					if(emailBody.equalsIgnoreCase(null))
						emailBody="";
				}catch(Exception e){
					emailBody="";
				}
				Reader reader = new StringReader(emailBody);
				ps.setCharacterStream(1, reader, emailBody.length());
				ps.setString(2, vObject.getReportId());
				ps.setString(3, vObject.getBurstId().toUpperCase().toUpperCase());
				ps.setString(4, vObject.getBurstIdDesc());
				ps.setString(5, vObject.getSerialNo());
				result = ps.executeUpdate();
			}
		 if(ValidationUtil.isValid(vObject.getEmailbody())){
			 vObject.setEmailbody(vObject.getEmailbody().replaceAll("\n","").replaceAll("\r","").replaceAll("\""," "));
		 }
	 }catch (Exception e) {
		System.out.println(e.getMessage());
		strErrorDesc = e.getMessage();
		logger.error("Update Error : "+e.getMessage());
	 } finally{
			if (ps != null) {
				try {
					ps.close();
					ps=null;
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	return result;
}
@Override
protected int doUpdatePend(BurstFlagVb vObject){
	PreparedStatement ps= null;
	String query = " UPDATE RS_BURST_ID SET  PROMPT_VALUE_1 =?, PROMPT_VALUE_2 = ?, PROMPT_VALUE_3 =?, PROMPT_VALUE_4 =?,	PROMPT_VALUE_5 = ?, "+
                   " PROMPT_VALUE_6 =?, PROMPT_VALUE_1_DESC = ?, PROMPT_VALUE_2_DESC = ?, PROMPT_VALUE_3_DESC = ?, PROMPT_VALUE_4_DESC = ?, PROMPT_VALUE_5_DESC = ?,"+
		           " PROMPT_VALUE_6_DESC =?, EMAIL_TO = ?, EMAIL_SUBJECT =? , RSB_STATUS_NT =?, RSB_STATUS =?, "+
		           " RECORD_INDICATOR_NT =?, RECORD_INDICATOR = ?, MAKER =?, VERIFIER = ? ,INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+
		           " WHERE REPORT_ID = ? AND BURST_ID = ? AND BURSTID_DESCRIPTION = ? AND SEQUENCE_NO = ? ";
	
	Object[] args = {vObject.getPromptvalue1(), vObject.getPromptvalue2(), vObject.getPromptvalue3(), vObject.getPromptvalue4(), vObject.getPromptvalue5(), vObject.getPromptvalue6(),
	         vObject.getPromptdesc1(), vObject.getPromptdesc2(), vObject.getPromptdesc3(), vObject.getPromptdesc4(), vObject.getPromptdesc5(),vObject.getPromptdesc6(),
	         vObject.getEmailto() , vObject.getEmailsubject() , vObject.getRsbstatusNt(), vObject.getRsbStatus(),
	         vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),vObject.getReportId(),vObject.getBurstId().toUpperCase(),vObject.getBurstIdDesc(),vObject.getSerialNo() };

	int result = getJdbcTemplate().update(query,args);
	 try {
		 if(result == Constants.SUCCESSFUL_OPERATION){
				query = "UPDATE RS_BURST_ID SET EMAIL_BODY = ? "+
						" WHERE REPORT_ID = ? AND BURST_ID = ? AND SEQUENCE_NO = ?";
				ps= getConnection().prepareStatement(query);
				String emailBody = vObject.getEmailbody();
				try{
					if(emailBody.equalsIgnoreCase(null))
						emailBody="";
				}catch(Exception e){
					emailBody="";
				}
				Reader reader = new StringReader(emailBody);
				ps.setCharacterStream(1, reader, emailBody.length());
				ps.setString(2, vObject.getReportId());
				ps.setString(3, vObject.getBurstId().toUpperCase().toUpperCase());
				ps.setString(4, vObject.getSerialNo());
				result = ps.executeUpdate();
			}
	 }catch (Exception e) {
		System.out.println(e.getMessage());
		strErrorDesc = e.getMessage();
		logger.error("Update Error : "+e.getMessage());
	 }finally{
			if (ps != null) {
				try {
					ps.close();
					ps=null;
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	 
	return result;
}@Override
protected int doDeleteAppr(BurstFlagVb vObject){
		
	String query = "Delete From RS_BURST_ID Where REPORT_ID = ? AND BURST_ID = ? AND BURSTID_DESCRIPTION = ? AND SEQUENCE_NO = ? ";
	Object[] args = {vObject.getReportId(),vObject.getBurstId().toUpperCase() ,vObject.getBurstIdDesc(),vObject.getSerialNo()};
	return getJdbcTemplate().update(query,args);
}
@Override
protected int deletePendingRecord(BurstFlagVb vObject){
	
	String query = "Delete From RS_BURST_ID Where REPORT_ID = ? AND BURST_ID = ? AND BURSTID_DESCRIPTION = ? AND SEQUENCE_NO = ? ";
	Object[] args = {vObject.getReportId(), vObject.getBurstId().toUpperCase().toUpperCase(),vObject.getBurstIdDesc(),vObject.getSerialNo()};
	return getJdbcTemplate().update(query,args);
}
protected String frameErrorMessage(BurstFlagVb vObject, String strOperation){
	// specify all the key fields and their values first
	String strErrMsg = new String("");
	try{
		strErrMsg =  strErrMsg + "REPORT_ID:" + vObject.getReportId();
		strErrMsg =  strErrMsg + "BURST_ID:" + vObject.getBurstId().toUpperCase().toUpperCase();
		strErrMsg =  strErrMsg + "SEQUENCE_NO:" + vObject.getSerialNo();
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

public List<BurstFlagVb> getQueryResultsForReview(BurstFlagVb dObj, int intStatus){
	
	List<BurstFlagVb> collTemp = null;
	final int intKeyFieldsCount = 4;
	
	String strQueryAppr = new String("SELECT TAppr.REPORT_ID, TAppr.BURST_ID ,TAppr.BURSTID_DESCRIPTION ,TAppr.SEQUENCE_NO, TAppr.PROMPT_VALUE_1, TAppr.PROMPT_VALUE_2, "+
			" TAppr.PROMPT_VALUE_3, TAppr.PROMPT_VALUE_4, TAppr.PROMPT_VALUE_5, TAppr.PROMPT_VALUE_6, TAppr.PROMPT_VALUE_1_DESC, TAppr.PROMPT_VALUE_2_DESC, "+
			" TAppr.PROMPT_VALUE_3_DESC, TAppr.PROMPT_VALUE_4_DESC, TAppr.PROMPT_VALUE_5_DESC ,TAppr.PROMPT_VALUE_6_DESC ,TAppr.EMAIL_TO, TAppr.EMAIL_STATUS, "+
			" TAppr.EMAIL_SUBJECT, TAppr.EMAIL_BODY, TAppr.RSB_STATUS_NT, "+
			" TAppr.RSB_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR , TAppr.MAKER , TAppr.VERIFIER, TAppr.INTERNAL_STATUS, "+
			" format(TAppr.DATE_LAST_MODIFIED,'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, format(TAppr.DATE_CREATION,'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
			" FROM RS_BURST_ID TAppr WHERE TAppr.REPORT_ID = ? AND TAppr.BURST_ID = ? AND TAppr.BURSTID_DESCRIPTION = ? AND TAppr.SEQUENCE_NO = ? ");   


	String strQueryPend = new String(" SELECT TPend.REPORT_ID, TPend.BURST_ID,TPend.BURSTID_DESCRIPTION ,TPend.SEQUENCE_NO, TPend.PROMPT_VALUE_1, TPend.PROMPT_VALUE_2, "+
			" TPend.PROMPT_VALUE_3, TPend.PROMPT_VALUE_4, TPend.PROMPT_VALUE_5, TPend.PROMPT_VALUE_6, TPend.PROMPT_VALUE_1_DESC, TPend.PROMPT_VALUE_2_DESC, "+
			" TPend.PROMPT_VALUE_3_DESC, TPend.PROMPT_VALUE_4_DESC, TPend.PROMPT_VALUE_5_DESC ,TPend.PROMPT_VALUE_6_DESC ,TPend.EMAIL_TO, TPend.EMAIL_STATUS, "+
			" TPend.EMAIL_SUBJECT, TPend.EMAIL_BODY , TPend.RSB_STATUS_NT, "+
			" TPend.RSB_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR , TPend.MAKER , TPend.VERIFIER, TPend.INTERNAL_STATUS, "+
			" format(TPend.DATE_LAST_MODIFIED,'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, format(TPend.DATE_CREATION,'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
			" FROM RS_BURST_ID TPend WHERE TPend.REPORT_ID = ? AND TPend.BURST_ID = ? AND TPend.BURSTID_DESCRIPTION = ? AND TPend.SEQUENCE_NO = ? ");   
	
	     Object objParams[] = new Object[intKeyFieldsCount];
	     objParams[0] = new String(dObj.getReportId());
	     objParams[1] = new String(dObj.getBurstId());
	     objParams[2] = new String(dObj.getBurstIdDesc());
	     objParams[3] = new String(dObj.getSerialNo());

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
}
@Override
protected List<BurstFlagVb> selectApprovedRecord(BurstFlagVb vObject){
	return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
}
@Override
protected List<BurstFlagVb> doSelectPendingRecord(BurstFlagVb vObject){
	return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
}

protected String getAuditString(BurstFlagVb vObject){
	final String auditDelimiter = vObject.getAuditDelimiter();
	final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
	StringBuffer strAudit = new StringBuffer("");
	
	if(ValidationUtil.isValid(vObject.getReportId()))
		strAudit.append("REPORT_ID"+auditDelimiterColVal+vObject.getReportId().trim());
	else
		strAudit.append("REPORT_ID"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getBurstId()))
		strAudit.append("BURST_ID"+auditDelimiterColVal+vObject.getBurstId().trim());
	else
		strAudit.append("BURST_ID"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getBurstId()))
		strAudit.append("BURST_ID"+auditDelimiterColVal+vObject.getBurstId().trim());
	else
		strAudit.append("BURST_ID"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getSerialNo()))
		strAudit.append("SEQUENCE_NO"+auditDelimiterColVal+vObject.getSerialNo().trim());
	else
		strAudit.append("SEQUENCE_NO"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptvalue1()))
		strAudit.append("PROMPT_VALUE_1"+auditDelimiterColVal+vObject.getPromptvalue1().trim());
	else
		strAudit.append("PROMPT_VALUE_1"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptvalue2()))
		strAudit.append("PROMPT_VALUE_2"+auditDelimiterColVal+vObject.getPromptvalue2().trim());
	else
		strAudit.append("PROMPT_VALUE_2"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptvalue3()))
		strAudit.append("PROMPT_VALUE_3"+auditDelimiterColVal+vObject.getPromptvalue3().trim());
	else
		strAudit.append("PROMPT_VALUE_3"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptvalue4()))
		strAudit.append("PROMPT_VALUE_4"+auditDelimiterColVal+vObject.getPromptvalue4().trim());
	else
		strAudit.append("PROMPT_VALUE_4"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptvalue5()))
		strAudit.append("PROMPT_VALUE_5"+auditDelimiterColVal+vObject.getPromptvalue5().trim());
	else
		strAudit.append("PROMPT_VALUE_5"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptvalue6()))
		strAudit.append("PROMPT_VALUE_6"+auditDelimiterColVal+vObject.getPromptvalue6().trim());
	else
		strAudit.append("PROMPT_VALUE_6"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptdesc1()))
		strAudit.append("PROMPT_VALUE_1_DESC"+auditDelimiterColVal+vObject.getPromptdesc1().trim());
	else
		strAudit.append("PROMPT_VALUE_1_DESC"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptdesc2()))
		strAudit.append("PROMPT_VALUE_2_DESC"+auditDelimiterColVal+vObject.getPromptdesc2().trim());
	else
		strAudit.append("PROMPT_VALUE_2_DESC"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptdesc3()))
		strAudit.append("PROMPT_VALUE_3_DESC"+auditDelimiterColVal+vObject.getPromptdesc3().trim());
	else
		strAudit.append("PROMPT_VALUE_3_DESC"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptdesc4()))
		strAudit.append("PROMPT_VALUE_4_DESC"+auditDelimiterColVal+vObject.getPromptdesc4().trim());
	else
		strAudit.append("PROMPT_VALUE_4_DESC"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptdesc5()))
		strAudit.append("PROMPT_VALUE_5_DESC"+auditDelimiterColVal+vObject.getPromptdesc5().trim());
	else
		strAudit.append("PROMPT_VALUE_5_DESC"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getPromptdesc6()))
		strAudit.append("PROMPT_VALUE_6_DESC"+auditDelimiterColVal+vObject.getPromptdesc6().trim());
	else
		strAudit.append("PROMPT_VALUE_6_DESC"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getEmailto()))
		strAudit.append("EMAIL_TO"+auditDelimiterColVal+vObject.getEmailto().trim());
	else
		strAudit.append("EMAIL_TO"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getEmailsubject()))
		strAudit.append("EMAIL_SUBJECT"+auditDelimiterColVal+vObject.getEmailsubject().trim());
	else
		strAudit.append("EMAIL_SUBJECT"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getEmailbody()))
		strAudit.append("EMAIL_BODY"+auditDelimiterColVal+vObject.getEmailbody().trim());
	else
		strAudit.append("EMAIL_BODY"+auditDelimiterColVal+"NULL");
	strAudit.append(auditDelimiter);
	
	strAudit.append("RSB_STATUS_NT"+auditDelimiterColVal+vObject.getRsbstatusNt());
	strAudit.append(auditDelimiter);
	
	strAudit.append("RSB_STATUS"+auditDelimiterColVal+vObject.getRsbStatus());
	strAudit.append(auditDelimiter);
	
	strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
	strAudit.append(auditDelimiter);
	
	if(vObject.getRecordIndicator() == -1){vObject.setRecordIndicator(0);}
	strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
	strAudit.append(auditDelimiter);
	
	strAudit.append("MAKER"+auditDelimiterColVal+vObject.getMaker());
	strAudit.append(auditDelimiter);
	
	strAudit.append("VERIFIER"+auditDelimiterColVal+vObject.getVerifier());
	strAudit.append(auditDelimiter);
	
	strAudit.append("INTERNAL_STATUS"+auditDelimiterColVal+vObject.getInternalStatus());
	strAudit.append(auditDelimiter);
	
	if(ValidationUtil.isValid(vObject.getDateLastModified()))
		strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+vObject.getDateLastModified().trim());                                    
	else                                                                                      
		strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+"NULL");                                                                
	strAudit.append(auditDelimiter);     
	
	if(ValidationUtil.isValid(vObject.getDateCreation()))
		strAudit.append("DATE_CREATION"+auditDelimiterColVal+vObject.getDateCreation().trim());                                    
	else                                                                                      
		strAudit.append("DATE_CREATION"+auditDelimiterColVal+"NULL");                                                                
	strAudit.append(auditDelimiter); 
	return strAudit.toString();
 }


}
