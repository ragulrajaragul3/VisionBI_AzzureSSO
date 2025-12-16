package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.DataAcquConsoleVb;

public class DataAcquConsoleDao extends AbstractDao<DataAcquConsoleVb> {

	public  List<DataAcquConsoleVb> getAcqData(DataAcquConsoleVb dataAcquConsoleVb){
		setServiceDefaults();
		String query = " SELECT  FREQUENCY_PROCESS, FREQUENCY, LE_CATEGORY, CATEGORY_TYPE,  BUSINESS_DATE, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE1,  "+
		                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='ADF' THEN YET_TO_PROCESS END) YTP_ADF,  "+
		                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='ADF' THEN IN_PROGRESS END)  INP_ADF,    "+
		                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='ADF' THEN FAILED END)  FAIL_ADF,        "+
		                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='ADF' THEN COMPLETED END)  COMP_ADF,     "+
		                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='ADF' THEN TOTAL END)  TOT_ADF,          "+
		                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='XLS' THEN YET_TO_PROCESS END) YTP_XLS,  "+
		                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='XLS' THEN IN_PROGRESS END)  INP_XLS,    "+
		                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='XLS' THEN FAILED END)  FAIL_XLS,        "+
		                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='XLS' THEN COMPLETED END)  COMP_XLS,     "+
		                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='XLS' THEN TOTAL END)  TOT_XLS           "+
		                " FROM                                                                            "+
		                " ? GROUP BY  FREQUENCY_PROCESS, FREQUENCY, LE_CATEGORY, CATEGORY_TYPE, BUSINESS_DATE order by 5";
        
		Connection con = null;
		strCurrentOperation = "Prompts";
		CallableStatement cs =  null;
		try{
			String sessionId = String.valueOf(System.currentTimeMillis());
			con = getConnection();
			
			cs = con.prepareCall("{call PR_ACQ_CON_SUMMARY(?,?,?,?,?,?)}");
			
			cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
	        cs.setString(2, dataAcquConsoleVb.getReportId());//Report Id
	        cs.setString(3, sessionId);//Session Id
        	cs.registerOutParameter(4, java.sql.Types.VARCHAR);//outputTab
		    cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status 
		    cs.registerOutParameter(6, java.sql.Types.VARCHAR); //ErrorMsg
		    
		 	ResultSet rs = cs.executeQuery();
		 	
		 	dataAcquConsoleVb.setOutputTab(cs.getString(4));
		 	dataAcquConsoleVb.setStatus(cs.getString(5));
		 	dataAcquConsoleVb.setErrorMessage(cs.getString(6));
	            
		    rs.close();
		    
		    if("1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
		    	strErrorDesc = dataAcquConsoleVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if("-1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
		    	strErrorDesc = dataAcquConsoleVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if(dataAcquConsoleVb != null && "0".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
				if(ValidationUtil.isValid(dataAcquConsoleVb.getOutputTab())){
					query = query.replace("?", dataAcquConsoleVb.getOutputTab());
				}
				return getJdbcTemplate().query(query, getMapperDataV1());
			}else if(dataAcquConsoleVb != null && "1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
				return new ArrayList<DataAcquConsoleVb>(0);
			}
			throw new RuntimeCustomException(dataAcquConsoleVb.getErrorMessage());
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
	
	public  List<DataAcquConsoleVb> getDrillDownAcqData(DataAcquConsoleVb dataAcquConsoleVb){
		setServiceDefaults();
		String query = " SELECT  FREQUENCY_PROCESS, FREQUENCY, LE_BOOK, LEB_DESCRIPTION,  BUSINESS_DATE, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE1,  "+
                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='ADF' THEN YET_TO_PROCESS END) YTP_ADF,  "+
                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='ADF' THEN IN_PROGRESS END)  INP_ADF,    "+
                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='ADF' THEN FAILED END)  FAIL_ADF,        "+
                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='ADF' THEN COMPLETED END)  COMP_ADF,     "+
                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='ADF' THEN TOTAL END)  TOT_ADF,          "+
                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='XLS' THEN YET_TO_PROCESS END) YTP_XLS,  "+
                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='XLS' THEN IN_PROGRESS END)  INP_XLS,    "+
                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='XLS' THEN FAILED END)  FAIL_XLS,        "+
                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='XLS' THEN COMPLETED END)  COMP_XLS,     "+
                " SUM(CASE WHEN ACQUISITION_PROCESS_TYPE='XLS' THEN TOTAL END)  TOT_XLS           "+
                " FROM                                                                            "+
                " ? GROUP BY  FREQUENCY_PROCESS, FREQUENCY, LE_BOOK, LEB_DESCRIPTION, BUSINESS_DATE order by 5";

		Connection con = null;
		strCurrentOperation = "Prompts";
		CallableStatement cs =  null;
		try{
			String sessionId = String.valueOf(System.currentTimeMillis());
			con = getConnection();
			
			cs = con.prepareCall("{call PR_ACQ_CON_ENTITY_LVL(?,?,?,?,?,?,?,?,?)}");
			
			cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
	        cs.setString(2, dataAcquConsoleVb.getReportId());//Report Id
	        cs.setString(3, dataAcquConsoleVb.getCategoryType());//Category Type
	        cs.setString(4, dataAcquConsoleVb.getBusinessDate1());//Business Date
	        cs.setString(5, dataAcquConsoleVb.getFrequency());//Frequency
	        cs.setString(6, sessionId);//Session Id
        	cs.registerOutParameter(7, java.sql.Types.VARCHAR);//outputTab
		    cs.registerOutParameter(8, java.sql.Types.VARCHAR); //Status 
		    cs.registerOutParameter(9, java.sql.Types.VARCHAR); //ErrorMsg
		    
		 	ResultSet rs = cs.executeQuery();
		 	
		 	dataAcquConsoleVb.setOutputTab(cs.getString(7));
		 	dataAcquConsoleVb.setStatus(cs.getString(8));
		 	dataAcquConsoleVb.setErrorMessage(cs.getString(9));
	            
		    rs.close();
		    
		    if("1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
		    	strErrorDesc = dataAcquConsoleVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if("-1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
		    	strErrorDesc = dataAcquConsoleVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if(dataAcquConsoleVb != null && "0".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
				if(ValidationUtil.isValid(dataAcquConsoleVb.getOutputTab())){
					query = query.replace("?", dataAcquConsoleVb.getOutputTab());
				}
				return getJdbcTemplate().query(query, getMapperDataV2());
			}else if(dataAcquConsoleVb != null && "1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
				return new ArrayList<DataAcquConsoleVb>(0);
			}
			throw new RuntimeCustomException(dataAcquConsoleVb.getErrorMessage());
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
	
	public  List<DataAcquConsoleVb> getDrillDownAcqDataStakeHolder(DataAcquConsoleVb dataAcquConsoleVb){
		setServiceDefaults();
		String query = "SELECT COUNTRY, LE_BOOK, LEB_DESCRIPTION, TEMPLATE, LOAD, FREQUENCY, STATUS, SMS, EMAIL, AUD FROM ?";
		Connection con = null;
		strCurrentOperation = "Prompts";
		CallableStatement cs =  null;
		try{
			String sessionId = String.valueOf(System.currentTimeMillis());
			con = getConnection();
			
			cs = con.prepareCall("{call PR_ACQ_CON_TEMPLATE_LVL(?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			
			cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
			cs.setString(2, dataAcquConsoleVb.getReportId());//Report Id
			if("A".equalsIgnoreCase(dataAcquConsoleVb.getLogicFlag()) || "B".equalsIgnoreCase(dataAcquConsoleVb.getLogicFlag())){
		        cs.setString(3, dataAcquConsoleVb.getCategoryType());//Category Type
	        }else if("C".equalsIgnoreCase(dataAcquConsoleVb.getLogicFlag())){
		        cs.setString(3, null);//Category Type
	        }
	        
	        if("A".equalsIgnoreCase(dataAcquConsoleVb.getLogicFlag()) || "C".equalsIgnoreCase(dataAcquConsoleVb.getLogicFlag())){
		        cs.setString(4, dataAcquConsoleVb.getLeBook());//LE Book
	        }else if("B".equalsIgnoreCase(dataAcquConsoleVb.getLogicFlag())){
		        cs.setString(4, null);//LE Book
	        }
	        cs.setString(5, dataAcquConsoleVb.getBusinessDate1());//Business Date
	        cs.setString(6, dataAcquConsoleVb.getFrequency());//Frequency
	        cs.setString(7, dataAcquConsoleVb.getLogicFlag());//Logic Flag
	        
	        if("A".equalsIgnoreCase(dataAcquConsoleVb.getLogicFlag())){
	        	cs.setString(8, null);// Process Type
	        	cs.setString(9, null);//Status
	        }else if("B".equalsIgnoreCase(dataAcquConsoleVb.getLogicFlag()) || "C".equalsIgnoreCase(dataAcquConsoleVb.getLogicFlag())){
	        	cs.setString(8, dataAcquConsoleVb.getAcqProcessType());//ACQ Process Type
	        	cs.setString(9, dataAcquConsoleVb.getAcquisitionStatus());//ACQ Status
	        }
	        cs.setString(10, sessionId);//Session Id
	        
        	cs.registerOutParameter(11, java.sql.Types.VARCHAR);//outputTab
		    cs.registerOutParameter(12, java.sql.Types.VARCHAR); //Status 
		    cs.registerOutParameter(13, java.sql.Types.VARCHAR); //ErrorMsg
		    
		 	ResultSet rs = cs.executeQuery();
		 	
		 	dataAcquConsoleVb.setOutputTab(cs.getString(11));
		 	dataAcquConsoleVb.setStatus(cs.getString(12));
		 	dataAcquConsoleVb.setErrorMessage(cs.getString(13));
	            
		    rs.close();
		    
		    if("1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
		    	strErrorDesc = dataAcquConsoleVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if("-1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
		    	strErrorDesc = dataAcquConsoleVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if(dataAcquConsoleVb != null && "0".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
				if(ValidationUtil.isValid(dataAcquConsoleVb.getOutputTab())){
					query = query.replace("?", dataAcquConsoleVb.getOutputTab());
					dataAcquConsoleVb.setQuery(query);
					String orderBy=" Order By 1 ";
					return getQueryPopupResults(dataAcquConsoleVb);
				}
				//return getJdbcTemplate().query(query, getMapper());
			}else if(dataAcquConsoleVb != null && "1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
				return new ArrayList<DataAcquConsoleVb>(0);
			}
			throw new RuntimeCustomException(dataAcquConsoleVb.getErrorMessage());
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
	
	public  List<DataAcquConsoleVb> getDrillDownAcqAlertData(DataAcquConsoleVb dataAcquConsoleVb){
		setServiceDefaults();
		String query="";
		if("sms".equalsIgnoreCase(dataAcquConsoleVb.getAlertType())){
			query = "SELECT SEQUENCE_ID, DATE_STAMP, MOBILE_NUMBER, MESSAGE_TEXT, STATUS FROM ?";
			dataAcquConsoleVb.setSms("1");
		}else if("email".equalsIgnoreCase(dataAcquConsoleVb.getAlertType())){
			query = "SELECT SEQUENCE_ID, DATE_STAMP, EMAIL_ID, MESSAGE_TEXT, STATUS FROM ?";
			dataAcquConsoleVb.setEmail("1");
		}else{
			query = "SELECT SEQUENCE_ID, DATE_STAMP, DESCRIPTION, ALERT_TYPE, STATUS, ACTION_STATUS, DESCRIPTION_DETAIL FROM ?";
			dataAcquConsoleVb.setAudit("1");
		}
		Connection con = null;
		strCurrentOperation = "Prompts";
		CallableStatement cs =  null;
		try{
			String sessionId = String.valueOf(System.currentTimeMillis());
			con = getConnection();
			
			cs = con.prepareCall("{call PR_ACQ_ALERT(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			
			cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
			cs.setString(2, dataAcquConsoleVb.getReportId());//Report Id
	        cs.setString(3, sessionId);//Session Id
	        cs.setString(4, dataAcquConsoleVb.getCategoryType());//Category Type
	        cs.setString(5, dataAcquConsoleVb.getLeBook());//LE Book
	        cs.setString(6, dataAcquConsoleVb.getTemplate());//Template
	        cs.setString(7, dataAcquConsoleVb.getSms());//SMS
	        cs.setString(8, dataAcquConsoleVb.getEmail());//Email
	        cs.setString(9, dataAcquConsoleVb.getAudit());//Audit
	        cs.setString(10, dataAcquConsoleVb.getBusinessDate1());//Business Date
	        cs.setString(11, dataAcquConsoleVb.getBusinessDate1());//Feed Date
	        cs.setString(12, null);//Prompt1
	        cs.setString(13, null);//Prompt2
	        cs.setString(14, null);//Prompt3

        	cs.registerOutParameter(15, java.sql.Types.VARCHAR);//outputTab
		    cs.registerOutParameter(16, java.sql.Types.VARCHAR); //Status 
		    cs.registerOutParameter(17, java.sql.Types.VARCHAR); //ErrorMsg
		    
		 	ResultSet rs = cs.executeQuery();
		 	
		 	dataAcquConsoleVb.setOutputTab(cs.getString(15));
		 	dataAcquConsoleVb.setStatus(cs.getString(16));
		 	dataAcquConsoleVb.setErrorMessage(cs.getString(17));
	            
		    rs.close();
		    
		    if("1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
		    	strErrorDesc = dataAcquConsoleVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if("-1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
		    	strErrorDesc = dataAcquConsoleVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if(dataAcquConsoleVb != null && "0".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
				Vector<Object> params = new Vector<Object>();
				String strWhereNotExists = new String( "");	
				if(ValidationUtil.isValid(dataAcquConsoleVb.getOutputTab())){
					query = query.replace("?", dataAcquConsoleVb.getOutputTab());
					dataAcquConsoleVb.setQuery(query);
					String orderBy=" Order By 1 ";
					if("sms".equalsIgnoreCase(dataAcquConsoleVb.getAlertType())){
						return getQueryPopupResults(dataAcquConsoleVb);
					}else if("email".equalsIgnoreCase(dataAcquConsoleVb.getAlertType())){
						return getQueryPopupResults(dataAcquConsoleVb);
					}else{
						return getQueryPopupResults(dataAcquConsoleVb);
					}
				}
				
			}else if(dataAcquConsoleVb != null && "1".equalsIgnoreCase(dataAcquConsoleVb.getStatus())){
				return new ArrayList<DataAcquConsoleVb>(0);
			}
			throw new RuntimeCustomException(dataAcquConsoleVb.getErrorMessage());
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
	
	
	public List<DataAcquConsoleVb> getQueryPopupResults(DataAcquConsoleVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("");
		String strWhereNotExists = "";
		StringBuffer strBufPending =  new StringBuffer(dObj.getQuery());
		String orderBy= " Order By 1";
		try{
			if("CategoryType".equalsIgnoreCase(dObj.getDescription())){
				return getQueryPopupResults(dObj,strBufPending, null, strWhereNotExists, orderBy, params,getMapper());	
			}else if("sms".equalsIgnoreCase(dObj.getAlertType())){
				return getQueryPopupResults(dObj,strBufPending, null, strWhereNotExists, orderBy, params,getMapperSms());
			}else if("email".equalsIgnoreCase(dObj.getAlertType())){
				return getQueryPopupResults(dObj,strBufPending, null, strWhereNotExists, orderBy, params,getMapperEmail());
			}else if("audit".equalsIgnoreCase(dObj.getAlertType())){
				return getQueryPopupResults(dObj,strBufPending, null, strWhereNotExists, orderBy, params,getMapperAudit());
			}else if("dataStatus".equalsIgnoreCase(dObj.getDescription())){
				return getQueryPopupResults(dObj,strBufPending, null, strWhereNotExists, orderBy, params,getMapperDataStatus());
			}else {
				return getQueryPopupResults(dObj,strBufPending, null, strWhereNotExists, orderBy, params,getMapper());
			}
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
	
	protected RowMapper getMapperDataV1(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquConsoleVb dataAcquConsoleVb = new DataAcquConsoleVb();
					dataAcquConsoleVb.setFrequencyProcess(rs.getString("FREQUENCY_PROCESS"));
					dataAcquConsoleVb.setFrequency(rs.getString("FREQUENCY"));
					dataAcquConsoleVb.setCategoryType(rs.getString("CATEGORY_TYPE"));
					dataAcquConsoleVb.setCategoryDesc(rs.getString("LE_CATEGORY"));
					dataAcquConsoleVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					dataAcquConsoleVb.setBusinessDate1(rs.getString("BUSINESS_DATE1"));
					dataAcquConsoleVb.setDataColumn1(rs.getString("YTP_ADF"));
					dataAcquConsoleVb.setDataColumn2(rs.getString("INP_ADF"));
					dataAcquConsoleVb.setDataColumn3(rs.getString("FAIL_ADF"));
					dataAcquConsoleVb.setDataColumn4(rs.getString("COMP_ADF"));
					dataAcquConsoleVb.setDataColumn5(rs.getString("TOT_ADF"));
					dataAcquConsoleVb.setDataColumn6(rs.getString("YTP_XLS"));
					dataAcquConsoleVb.setDataColumn7(rs.getString("INP_XLS"));
					dataAcquConsoleVb.setDataColumn8(rs.getString("FAIL_XLS"));
					dataAcquConsoleVb.setDataColumn9(rs.getString("COMP_XLS"));
					dataAcquConsoleVb.setDataColumn10(rs.getString("TOT_XLS"));
				return dataAcquConsoleVb;
			}
		};
		return mapper;
	}
	
	protected RowMapper getMapperDataV2(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquConsoleVb dataAcquConsoleVb = new DataAcquConsoleVb();
					dataAcquConsoleVb.setFrequencyProcess(rs.getString("FREQUENCY_PROCESS"));
					dataAcquConsoleVb.setFrequency(rs.getString("FREQUENCY"));
					dataAcquConsoleVb.setCategoryType(rs.getString("LE_BOOK"));
					dataAcquConsoleVb.setCategoryDesc(rs.getString("LEB_DESCRIPTION"));
					dataAcquConsoleVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					dataAcquConsoleVb.setBusinessDate1(rs.getString("BUSINESS_DATE1"));
					dataAcquConsoleVb.setDataColumn1(rs.getString("YTP_ADF"));
					dataAcquConsoleVb.setDataColumn2(rs.getString("INP_ADF"));
					dataAcquConsoleVb.setDataColumn3(rs.getString("FAIL_ADF"));
					dataAcquConsoleVb.setDataColumn4(rs.getString("COMP_ADF"));
					dataAcquConsoleVb.setDataColumn5(rs.getString("TOT_ADF"));
					dataAcquConsoleVb.setDataColumn6(rs.getString("YTP_XLS"));
					dataAcquConsoleVb.setDataColumn7(rs.getString("INP_XLS"));
					dataAcquConsoleVb.setDataColumn8(rs.getString("FAIL_XLS"));
					dataAcquConsoleVb.setDataColumn9(rs.getString("COMP_XLS"));
					dataAcquConsoleVb.setDataColumn10(rs.getString("TOT_XLS"));
				return dataAcquConsoleVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquConsoleVb dataAcquConsoleVb = new DataAcquConsoleVb();
				dataAcquConsoleVb.setCountry(rs.getString("COUNTRY"));
				dataAcquConsoleVb.setLeBook(rs.getString("LE_BOOK"));
				dataAcquConsoleVb.setLeBookDesc(rs.getString("LEB_DESCRIPTION"));
				dataAcquConsoleVb.setTemplate(rs.getString("TEMPLATE"));
				dataAcquConsoleVb.setAdfUpload(rs.getString("LOAD"));
				dataAcquConsoleVb.setFrequency(rs.getString("FREQUENCY"));
				dataAcquConsoleVb.setStatus(rs.getString("STATUS"));
				dataAcquConsoleVb.setSms(rs.getString("SMS"));
				dataAcquConsoleVb.setEmail(rs.getString("EMAIL"));
				dataAcquConsoleVb.setAudit(rs.getString("AUD"));
				return dataAcquConsoleVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapperSms(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquConsoleVb dataAcquConsoleVb = new DataAcquConsoleVb();
				dataAcquConsoleVb.setSequenceID(rs.getString(1));
				dataAcquConsoleVb.setDateStamp(rs.getString(2));
				dataAcquConsoleVb.setMobileNumber(rs.getString(3));
				dataAcquConsoleVb.setMessageText(rs.getString(4));
				dataAcquConsoleVb.setStatus(rs.getString(5));
				return dataAcquConsoleVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapperEmail(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquConsoleVb dataAcquConsoleVb = new DataAcquConsoleVb();
				dataAcquConsoleVb.setSequenceID(rs.getString(1));
				dataAcquConsoleVb.setDateStamp(rs.getString(2));
				dataAcquConsoleVb.setEmailID(rs.getString(3));
				dataAcquConsoleVb.setMessageText(rs.getString(4));
				dataAcquConsoleVb.setEmailStatus(rs.getString(5));
				return dataAcquConsoleVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapperAudit(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquConsoleVb dataAcquConsoleVb = new DataAcquConsoleVb();
				dataAcquConsoleVb.setSequenceID(rs.getString(1));
				dataAcquConsoleVb.setDateStamp(rs.getString(2));
				dataAcquConsoleVb.setDescription(rs.getString(3));
				dataAcquConsoleVb.setMessageText(rs.getString(4));
				dataAcquConsoleVb.setStatus(rs.getString(5));
				dataAcquConsoleVb.setAuditStatus(rs.getString(6));
				dataAcquConsoleVb.setDataColumn1(rs.getString(7));
				return dataAcquConsoleVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapperDataStatus(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquConsoleVb dataAcquConsoleVb = new DataAcquConsoleVb();
				dataAcquConsoleVb.setLeBook(rs.getString(1)+"-"+rs.getString(2));
				dataAcquConsoleVb.setTemplate(rs.getString(3));
				dataAcquConsoleVb.setAdfUpload(rs.getString(4));
				dataAcquConsoleVb.setFrequency(rs.getString(5));
				dataAcquConsoleVb.setStatus(rs.getString(6));
				dataAcquConsoleVb.setSmsStatus(rs.getString(7));
				dataAcquConsoleVb.setEmailStatus(rs.getString(8));
				dataAcquConsoleVb.setAuditStatus(rs.getString(9));
				return dataAcquConsoleVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapperPreviousBusinessDate(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquConsoleVb dataAcquConsoleVb = new DataAcquConsoleVb();
				dataAcquConsoleVb.setCountry(rs.getString("COUNTRY"));
				dataAcquConsoleVb.setLeBook(rs.getString("LE_BOOK"));
				dataAcquConsoleVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
				/*dataAcquConsoleVb.setTemplateDescription(rs.getString("TEMPLATE_DESCRIPTION"));*/
				dataAcquConsoleVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
				/*dataAcquConsoleVb.setStagingName(rs.getString("FEED_STG_NAME"));*/
				dataAcquConsoleVb.setNextProcessTime(rs.getString("NEXT_PROCESS_TIME"));
				dataAcquConsoleVb.setTypeOfProcessAt(rs.getInt("ACQUISITION_PROCESS_TYPE_AT"));
				dataAcquConsoleVb.setTypeOfProcess(rs.getString("ACQUISITION_PROCESS_TYPE"));
				dataAcquConsoleVb.setConnectivityTypeAt(rs.getInt("CONNECTIVITY_TYPE_AT"));
				dataAcquConsoleVb.setConnectivityType(rs.getString("CONNECTIVITY_TYPE"));
				dataAcquConsoleVb.setConnectivityDetails(rs.getString("CONNECTIVITY_DETAILS"));
				dataAcquConsoleVb.setDatabaseTypeAt(rs.getInt("DATABASE_TYPE_AT"));
				dataAcquConsoleVb.setDatabaseType(rs.getString("DATABASE_TYPE"));
				dataAcquConsoleVb.setDatabaseConnectivityType(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
				dataAcquConsoleVb.setServerFolderDetails(rs.getString("SERVER_FOLDER_DETAILS"));
				dataAcquConsoleVb.setSourceScriptTypeAt(rs.getInt("SOURCE_SCRIPT_TYPE_AT"));
				dataAcquConsoleVb.setSourceScriptType(rs.getString("SOURCE_SCRIPT_TYPE"));
				dataAcquConsoleVb.setSourceServerScript(rs.getString("SOURCE_SERVER_SCRIPTS"));
				dataAcquConsoleVb.setTargetServerScript(rs.getString("TARGET_SERVER_SCRIPTS"));
				dataAcquConsoleVb.setAcquisitionReadinessScript(rs.getString("ACQUISITION_READINESS_SCRIPTS"));
				dataAcquConsoleVb.setProcessFrequencyat(rs.getInt("FREQUENCY_PROCESS_AT"));
				dataAcquConsoleVb.setProcessFrequency(rs.getString("FREQUENCY_PROCESS"));
				dataAcquConsoleVb.setProcessStartTime(rs.getString("START_TIME"));
				dataAcquConsoleVb.setProcessEndTime(rs.getString("END_TIME"));
				dataAcquConsoleVb.setProcessSequence(rs.getString("PROCESS_SEQUENCE"));
				dataAcquConsoleVb.setAccessPermission(rs.getString("ACCESS_PERMISSION"));
				dataAcquConsoleVb.setEodFlag(rs.getString("ACQUISITION_READINESS_FLAG"));
				dataAcquConsoleVb.setRecordCount(rs.getString("RECORDS_FETCHED_COUNT"));
				dataAcquConsoleVb.setAcquisitionStatusAt(rs.getInt("ACQUISITION_STATUS_AT"));
				dataAcquConsoleVb.setAcquisitionStatus(rs.getString("ACQUISITION_STATUS"));
				dataAcquConsoleVb.setIntegrityScriptName(rs.getString("INTEGRITY_SCRIPT_NAME"));
				dataAcquConsoleVb.setTimeSlotL1(rs.getString("ALERT1_TIMESLOT"));
				dataAcquConsoleVb.setAlertEmailIDL1(rs.getString("ALERT1_EMAIL_IDS"));
				dataAcquConsoleVb.setAlertMobNoL1(rs.getString("ALERT1_MOBILE_NO"));
				dataAcquConsoleVb.setTimeSlotL2(rs.getString("ALERT2_TIMESLOT"));
				dataAcquConsoleVb.setAlertEmailIDL2(rs.getString("ALERT2_EMAIL_IDS"));
				dataAcquConsoleVb.setAlertMobNoL2(rs.getString("ALERT2_MOBILE_NO"));
				dataAcquConsoleVb.setTimeSlotL3(rs.getString("ALERT3_TIMESLOT"));
				dataAcquConsoleVb.setAlertEmailIDL3(rs.getString("ALERT3_EMAIL_IDS"));
				dataAcquConsoleVb.setAlertMobNoL3(rs.getString("ALERT3_MOBILE_NO"));
				dataAcquConsoleVb.setEmailIdCompletion(rs.getString("ADF_SUCCESSFUL_EMAIL_IDS"));
				dataAcquConsoleVb.setEmailIdFailed(rs.getString("ADF_FAILED_EMAIL_IDS"));
				dataAcquConsoleVb.setAutoAuthorizationTime(rs.getString("AUTOAUTH_TIME"));
				dataAcquConsoleVb.setAcquControlstatusnt(rs.getInt("ACQU_PROCESSCONTROL_STATUS_NT"));
				dataAcquConsoleVb.setAcquControlstatus(rs.getInt("ACQU_PROCESSCONTROL_STATUS"));
				dataAcquConsoleVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				dataAcquConsoleVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				dataAcquConsoleVb.setMaker(rs.getLong("MAKER"));
				dataAcquConsoleVb.setVerifier(rs.getLong("VERIFIER"));
				dataAcquConsoleVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				dataAcquConsoleVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				dataAcquConsoleVb.setDateCreation(rs.getString("DATE_CREATION"));
				dataAcquConsoleVb.setExcelTemplateId(rs.getString("EXCEL_TEMPLATE_ID"));
				dataAcquConsoleVb.setTargetScriptsTypeAt(rs.getInt("TARGET_SCRIPT_TYPE_AT"));
				dataAcquConsoleVb.setTargetScriptsType(rs.getString("TARGET_SCRIPT_TYPE"));
				dataAcquConsoleVb.setReadinessScriptsTypeAt(rs.getInt("READINESS_SCRIPTS_TYPE_AT"));
				dataAcquConsoleVb.setReadinessScriptsType(rs.getString("READINESS_SCRIPTS_TYPE"));
				dataAcquConsoleVb.setPreactivityScriptTypeAt(rs.getInt("PREACTIVITY_SCRIPT_TYPE_AT"));
				dataAcquConsoleVb.setPreactivityScriptType(rs.getString("PREACTIVITY_SCRIPT_TYPE"));
				dataAcquConsoleVb.setFilePattern(rs.getString("FILE_PATTERN"));
				
				dataAcquConsoleVb.setAlertSendFlag1(rs.getString("ALERT1_SEND_FLAG"));
				dataAcquConsoleVb.setAlertSendFlag2(rs.getString("ALERT2_SEND_FLAG"));
				dataAcquConsoleVb.setAlertSendFlag3(rs.getString("ALERT3_SEND_FLAG"));
				dataAcquConsoleVb.setSuccessEmailFlag(rs.getString("ADF_SUCCESSFUL_EMAIL_FLAG"));
				dataAcquConsoleVb.setFailEmailFlag(rs.getString("ADF_FAILED_EMAIL_FLAG"));
				dataAcquConsoleVb.setEodInitiatedFlag(rs.getString("EOD_INITIATED_FLAG"));
				dataAcquConsoleVb.setDateLastExtraction(rs.getString("DATE_LAST_EXTRACTION"));
				dataAcquConsoleVb.setDebugMode(rs.getString("DEBUG_MODE"));
				dataAcquConsoleVb.setExtIterationCount(rs.getInt("EXT_ITERATION_COUNT"));
				if(rs.getString("MANDATORY_FLAG") != null){
					dataAcquConsoleVb.setMandatoryFlag(rs.getString("MANDATORY_FLAG"));
				}else{
					dataAcquConsoleVb.setMandatoryFlag("");
				}
                dataAcquConsoleVb.setAuthId(rs.getLong("AUTH_ID"));
                if(rs.getString("AUTH_TIME") != null){
					dataAcquConsoleVb.setAuthTime(rs.getString("AUTH_TIME"));
				}else{
					dataAcquConsoleVb.setAuthTime("");
				}
                if(rs.getString("NODE_REQUEST") != null){
					dataAcquConsoleVb.setNodeRequest(rs.getString("NODE_REQUEST"));
				}else{
					dataAcquConsoleVb.setNodeRequest("");
				}
                if(rs.getString("NODE_OVERRIDE") != null){
					dataAcquConsoleVb.setNodeOverride(rs.getString("NODE_OVERRIDE"));
				}else{
					dataAcquConsoleVb.setNodeOverride("");
				}
                if(rs.getString("NODE_REQUEST_TIME") != null){
					dataAcquConsoleVb.setNodeRequestTime(rs.getString("NODE_REQUEST_TIME"));
				}else{
					dataAcquConsoleVb.setNodeRequestTime("");
				}
                if(rs.getString("NODE_OVERRIDE_TIME") != null){
					dataAcquConsoleVb.setNodeOverrideTime(rs.getString("NODE_OVERRIDE_TIME"));
				}else{
					dataAcquConsoleVb.setNodeOverrideTime("");
				}
                
                if(ValidationUtil.isValid(dataAcquConsoleVb.getProcessStartTime())){
					String[] AdfTempStartDay=dataAcquConsoleVb.getProcessStartTime().split("\\s+");
					dataAcquConsoleVb.setProcessStartDay(AdfTempStartDay[0]);
					dataAcquConsoleVb.setProcessStartTime(AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "+AdfTempStartDay[3]);
				}
				
				if(ValidationUtil.isValid(dataAcquConsoleVb.getProcessEndTime())){
					String[] AdfTempEndDay=dataAcquConsoleVb.getProcessEndTime().split("\\s+");
					dataAcquConsoleVb.setProcessEndDay(AdfTempEndDay[0]);
					dataAcquConsoleVb.setProcessEndTime(AdfTempEndDay[1]+" "+AdfTempEndDay[2]+" "+AdfTempEndDay[3]);
				}
				 if(ValidationUtil.isValid(dataAcquConsoleVb.getAuthTime())){
						String[] AdfTempAuthDay=dataAcquConsoleVb.getAuthTime().split("\\s+");
						dataAcquConsoleVb.setAuthDay(AdfTempAuthDay[0]);
						dataAcquConsoleVb.setAuthTime(AdfTempAuthDay[1]+" "+AdfTempAuthDay[2]+" "+AdfTempAuthDay[3]);
					}
				 if(ValidationUtil.isValid(dataAcquConsoleVb.getNodeRequestTime())){
						String[] AdfNodeRequestTime=dataAcquConsoleVb.getNodeRequestTime().split("\\s+");
						dataAcquConsoleVb.setNodeRequestDay(AdfNodeRequestTime[0]);
						dataAcquConsoleVb.setNodeRequestTime(AdfNodeRequestTime[1]+" "+AdfNodeRequestTime[2]+" "+AdfNodeRequestTime[3]);
					}
				 if(ValidationUtil.isValid(dataAcquConsoleVb.getNodeOverrideTime())){
						String[] AdfNodeRequestTime=dataAcquConsoleVb.getNodeOverrideTime().split("\\s+");
						dataAcquConsoleVb.setNodeOverrideday(AdfNodeRequestTime[0]);
						dataAcquConsoleVb.setNodeOverrideTime(AdfNodeRequestTime[1]+" "+AdfNodeRequestTime[2]+" "+AdfNodeRequestTime[3]);
					}
                  
             if(ValidationUtil.isValid(dataAcquConsoleVb.getTimeSlotL1())){
					String[] AdfTempSlotDay1=dataAcquConsoleVb.getTimeSlotL1().split("\\s+");
					dataAcquConsoleVb.setTimeslotDay1(AdfTempSlotDay1[0]);
					dataAcquConsoleVb.setTimeSlotL1(AdfTempSlotDay1[1]+" "+AdfTempSlotDay1[2]+" "+AdfTempSlotDay1[3]);
				}
             if(ValidationUtil.isValid(dataAcquConsoleVb.getTimeSlotL2())){
					String[] AdfTempSlotDay2=dataAcquConsoleVb.getTimeSlotL2().split("\\s+");
					dataAcquConsoleVb.setTimeslotDay2(AdfTempSlotDay2[0]);
					dataAcquConsoleVb.setTimeSlotL2(AdfTempSlotDay2[1]+" "+AdfTempSlotDay2[2]+" "+AdfTempSlotDay2[3]);
				}
             if(ValidationUtil.isValid(dataAcquConsoleVb.getTimeSlotL3())){
					String[] AdfTempSlotDay2=dataAcquConsoleVb.getTimeSlotL3().split("\\s+");
					dataAcquConsoleVb.setTimeslotDay3(AdfTempSlotDay2[0]);
					dataAcquConsoleVb.setTimeSlotL3(AdfTempSlotDay2[1]+" "+AdfTempSlotDay2[2]+" "+AdfTempSlotDay2[3]);
				}
             if(ValidationUtil.isValid(dataAcquConsoleVb.getAutoAuthorizationTime())){
					String[] AdfTempSlotDay2=dataAcquConsoleVb.getAutoAuthorizationTime().split("\\s+");
					dataAcquConsoleVb.setAutoAuthorizationDay(AdfTempSlotDay2[0]);
					dataAcquConsoleVb.setAutoAuthorizationTime(AdfTempSlotDay2[1]+" "+AdfTempSlotDay2[2]+" "+AdfTempSlotDay2[3]);
				}
            
				return dataAcquConsoleVb;
			}
		};
		return mapper;
	}
	public List<DataAcquConsoleVb> getQueryResults(DataAcquConsoleVb dObj, int intStatus){

		List<DataAcquConsoleVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.COUNTRY, T1.LE_BOOK, To_Char(TAppr.BUSINESS_DATE, 'DD-MM-YYYY') BUSINESS_DATE, TAppr.TEMPLATE_NAME,   To_Char(TAppr.NEXT_PROCESS_TIME, 'DD-MM-YYYY HH24 : MI') NEXT_PROCESS_TIME,"
				+" TAppr.ACQUISITION_PROCESS_TYPE_AT, TAppr.ACQUISITION_PROCESS_TYPE, TAppr.CONNECTIVITY_TYPE_AT, TAppr.CONNECTIVITY_TYPE, TAppr.CONNECTIVITY_DETAILS, TAppr.INTEGRITY_SCRIPT_TYPE_AT, TAppr.INTEGRITY_SCRIPT_TYPE,"
				+" TAppr.DATABASE_TYPE_AT, TAppr.DATABASE_TYPE, TAppr.DATABASE_CONNECTIVITY_DETAILS, TAppr.SERVER_FOLDER_DETAILS, TAppr.SOURCE_SCRIPT_TYPE_AT, TAppr.SOURCE_SCRIPT_TYPE,"
				+" TAppr.SOURCE_SERVER_SCRIPTS, TAppr.TARGET_SERVER_SCRIPTS, TAppr.ACQUISITION_READINESS_SCRIPTS, TAppr.FREQUENCY_PROCESS_AT, TAppr.FREQUENCY_PROCESS,  To_Char(TAppr.START_TIME, 'DD-MM-YYYY HH24 : MI') START_TIME,"
				+"  To_Char(TAppr.END_TIME, 'DD-MM-YYYY HH24 : MI') END_TIME, TAppr.PROCESS_SEQUENCE, TAppr.ACCESS_PERMISSION, TAppr.ACQUISITION_READINESS_FLAG, TAppr.RECORDS_FETCHED_COUNT, TAppr.ACQUISITION_STATUS_AT, TAppr.ACQUISITION_STATUS,"
				+" TAppr.INTEGRITY_SCRIPT_NAME, To_Char(TAppr.ALERT1_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT1_TIMESLOT, TAppr.ALERT1_EMAIL_IDS, TAppr.ALERT1_MOBILE_NO, To_Char(TAppr.ALERT2_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT2_TIMESLOT,"
				+" TAppr.ALERT2_EMAIL_IDS, TAppr.ALERT2_MOBILE_NO, To_Char(TAppr.ALERT3_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT3_TIMESLOT, TAppr.ALERT3_EMAIL_IDS, TAppr.ALERT3_MOBILE_NO, TAppr.ADF_SUCCESSFUL_EMAIL_IDS,"
				+" TAppr.ADF_FAILED_EMAIL_IDS, To_Char(TAppr.AUTOAUTH_TIME, 'DD-MM-YYYY HH24 : MI')AUTOAUTH_TIME, TAppr.ACQU_PROCESSCONTROL_STATUS_NT, TAppr.ACQU_PROCESSCONTROL_STATUS, TAppr.RECORD_INDICATOR_NT,"
				+" TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,"
				+" To_Char(TAppr.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION,TAppr.EXCEL_TEMPLATE_ID,TAppr.TARGET_SCRIPT_TYPE_AT, TAppr.TARGET_SCRIPT_TYPE, TAppr.READINESS_SCRIPTS_TYPE_AT, TAppr.READINESS_SCRIPTS_TYPE, TAppr.PREACTIVITY_SCRIPT_TYPE_AT, TAppr.PREACTIVITY_SCRIPT_TYPE, TAppr.FILE_PATTERN,"
				+" TAppr.ALERT1_SEND_FLAG, TAppr.ALERT2_SEND_FLAG, TAppr.ALERT3_SEND_FLAG, TAppr.ADF_SUCCESSFUL_EMAIL_FLAG, TAppr.ADF_FAILED_EMAIL_FLAG, TAppr.EOD_INITIATED_FLAG, To_Char(TAppr.DATE_LAST_EXTRACTION, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_EXTRACTION, TAppr.DEBUG_MODE,"
				+"TAppr.MANDATORY_FLAG ,TAppr.AUTH_ID ,To_Char(TAppr.AUTH_TIME, 'DD-MM-RRRR HH24 : MI')AUTH_TIME ,TAppr.NODE_REQUEST ,TAppr.NODE_OVERRIDE ,To_Char(TAppr.NODE_REQUEST_TIME, 'DD-MM-RRRR HH24 : MI')NODE_REQUEST_TIME  ,"
	            + "To_Char(TAppr.NODE_OVERRIDE_TIME, 'DD-MM-RRRR HH24 : MI')NODE_OVERRIDE_TIME ,TAppr.EXT_ITERATION_COUNT  "
				+" From (select LE_BOOK as DEF,LE_BOOK||' - '||LEB_DESCRIPTION as LE_BOOK from LE_BOOK where  Country ||'-'||LE_Book =?) T1, ADF_PROCESS_CONTROL  TAppr"
				+" where  TAppr.Country ||'-'||TAppr.LE_Book =? And upper(TAppr.TEMPLATE_NAME)=upper(?)");
		String strQueryPend = new String("Select TAppr.COUNTRY, T1.LE_BOOK, To_Char(TAppr.BUSINESS_DATE, 'DD-MM-YYYY') BUSINESS_DATE, TAppr.TEMPLATE_NAME,   To_Char(TAppr.NEXT_PROCESS_TIME, 'DD-MM-YYYY HH24 : MI') NEXT_PROCESS_TIME,"
				+" TAppr.ACQUISITION_PROCESS_TYPE_AT, TAppr.ACQUISITION_PROCESS_TYPE, TAppr.CONNECTIVITY_TYPE_AT, TAppr.CONNECTIVITY_TYPE, TAppr.CONNECTIVITY_DETAILS, TAppr.INTEGRITY_SCRIPT_TYPE_AT, TAppr.INTEGRITY_SCRIPT_TYPE, "
				+" TAppr.DATABASE_TYPE_AT, TAppr.DATABASE_TYPE, TAppr.DATABASE_CONNECTIVITY_DETAILS, TAppr.SERVER_FOLDER_DETAILS, TAppr.SOURCE_SCRIPT_TYPE_AT, TAppr.SOURCE_SCRIPT_TYPE,"
				+" TAppr.SOURCE_SERVER_SCRIPTS, TAppr.TARGET_SERVER_SCRIPTS, TAppr.ACQUISITION_READINESS_SCRIPTS, TAppr.FREQUENCY_PROCESS_AT, TAppr.FREQUENCY_PROCESS,  To_Char(TAppr.START_TIME, 'DD-MM-YYYY HH24 : MI') START_TIME,"
				+"  To_Char(TAppr.END_TIME, 'DD-MM-YYYY HH24 : MI') END_TIME, TAppr.PROCESS_SEQUENCE, TAppr.ACCESS_PERMISSION, TAppr.ACQUISITION_READINESS_FLAG, TAppr.RECORDS_FETCHED_COUNT, TAppr.ACQUISITION_STATUS_AT, TAppr.ACQUISITION_STATUS,"
				+" TAppr.INTEGRITY_SCRIPT_NAME, To_Char(TAppr.ALERT1_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT1_TIMESLOT, TAppr.ALERT1_EMAIL_IDS, TAppr.ALERT1_MOBILE_NO, To_Char(TAppr.ALERT2_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT2_TIMESLOT,"
				+" TAppr.ALERT2_EMAIL_IDS, TAppr.ALERT2_MOBILE_NO, To_Char(TAppr.ALERT3_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT3_TIMESLOT, TAppr.ALERT3_EMAIL_IDS, TAppr.ALERT3_MOBILE_NO, TAppr.ADF_SUCCESSFUL_EMAIL_IDS,"
				+" TAppr.ADF_FAILED_EMAIL_IDS, To_Char(TAppr.AUTOAUTH_TIME, 'DD-MM-YYYY HH24 : MI')AUTOAUTH_TIME, TAppr.ACQU_PROCESSCONTROL_STATUS_NT, TAppr.ACQU_PROCESSCONTROL_STATUS, TAppr.RECORD_INDICATOR_NT,"
				+" TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,"
				+" To_Char(TAppr.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION,TAppr.EXCEL_TEMPLATE_ID,TAppr.TARGET_SCRIPT_TYPE_AT, TAppr.TARGET_SCRIPT_TYPE, TAppr.READINESS_SCRIPTS_TYPE_AT ,TAppr.READINESS_SCRIPTS_TYPE, TAppr.PREACTIVITY_SCRIPT_TYPE_AT, TAppr.PREACTIVITY_SCRIPT_TYPE, TAppr.FILE_PATTERN,"
				+" TAppr.ALERT1_SEND_FLAG, TAppr.ALERT2_SEND_FLAG, TAppr.ALERT3_SEND_FLAG, TAppr.ADF_SUCCESSFUL_EMAIL_FLAG, TAppr.ADF_FAILED_EMAIL_FLAG, TAppr.EOD_INITIATED_FLAG, To_Char(TAppr.DATE_LAST_EXTRACTION, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_EXTRACTION, TAppr.DEBUG_MODE,"
				+"TAppr.MANDATORY_FLAG ,TAppr.AUTH_ID ,To_Char(TAppr.AUTH_TIME, 'DD-MM-RRRR HH24 : MI')AUTH_TIME  ,TAppr.NODE_REQUEST ,TAppr.NODE_OVERRIDE ,To_Char(TAppr.NODE_REQUEST_TIME, 'DD-MM-RRRR HH24 : MI')NODE_REQUEST_TIME ,"
	            +"To_Char(TAppr.NODE_OVERRIDE_TIME, 'DD-MM-RRRR HH24 : MI')NODE_OVERRIDE_TIME,TAppr.EXT_ITERATION_COUNT  "
				+" From (select LE_BOOK as DEF,LE_BOOK||' - '||LEB_DESCRIPTION as LE_BOOK from LE_BOOK where  Country ||'-'||LE_Book =?) T1, ADF_PROCESS_CONTROL  TAppr"
			    +" where TAppr.Country ||'-'||TAppr.LE_Book =? And upper(TAppr.TEMPLATE_NAME)=upper(?)");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getLeBook().toUpperCase());
		objParams[1] = new String(dObj.getLeBook().toUpperCase());
		objParams[2] = new String(dObj.getTemplateName().toUpperCase());

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperPreviousBusinessDate());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapperPreviousBusinessDate());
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
	protected void setServiceDefaults(){
		serviceName = "AcquisitionConsole";
		serviceDesc = CommonUtils.getResourceManger().getString("acquisitionConsole");
		tableName = "ADF_PROCESS_CONTROL";
		childTableName = "ADF_PROCESS_CONTROL";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}