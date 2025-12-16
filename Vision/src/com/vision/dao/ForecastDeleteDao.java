package com.vision.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCallback;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;

import com.vision.util.ValidationUtil;
import com.vision.vb.ForecastDeleteVb;

public class ForecastDeleteDao extends AbstractDao<ForecastDeleteVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ForecastDeleteVb errorCodesVb = new ForecastDeleteVb();
				errorCodesVb.setYear(rs.getString("YEAR"));
				errorCodesVb.setDataSource(rs.getString("DATA_SOURCE"));
				return errorCodesVb;
			}
		};
		return mapper;
	}	
	public List<ForecastDeleteVb> getQueryResultForForcast(ForecastDeleteVb dObj) {
		Vector<Object> params = new Vector<Object>();
		dObj.setVerificationRequired(false);
		StringBuffer strQuery = new StringBuffer("Select  YEAR, DATA_SOURCE  From FORECAST_HEADERS TAppr ");
		try
		{		
			if (ValidationUtil.isValid(dObj.getYear())){
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strQuery);
			}
			//check if the column [YEAR] should be included in the query
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource())){
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strQuery);
			}
			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement( dObj.getCountry().toUpperCase() );
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strQuery);
			}
	
			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement( dObj.getLeBook().toUpperCase() );
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strQuery);
			}
			//check if the column [ACCOUNT_OFFICER] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountOfficer())){
				params.addElement(dObj.getAccountOfficer().toUpperCase());
				CommonUtils.addToQuery("UPPER(TAppr.ACCOUNT_OFFICER) = ?", strQuery);
			}
			//check if the column [VISION_SBU] should be included in the query
			if (ValidationUtil.isValid(dObj.getSbuCode()) && !"-1".equalsIgnoreCase(dObj.getSbuCode())){
				params.addElement( dObj.getSbuCode().toUpperCase());
				CommonUtils.addToQuery("UPPER(TAppr.VISION_SBU) = ?", strQuery);
			}
			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getOucAttribute())){
				params.addElement(dObj.getOucAttribute().toUpperCase());
				params.addElement(dObj.getOucAttribute().toUpperCase());
				CommonUtils.addToQuery("(TAppr.VISION_OUC = ? AND TAppr.CUSTOMER_OUC = ?) ", strQuery);
			}
			//check if the column [PRODUCT_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getProductAttribute())){
				params.addElement(dObj.getProductAttribute().toUpperCase());
				params.addElement(dObj.getProductAttribute().toUpperCase());
				params.addElement(dObj.getProductAttribute().toUpperCase());
				CommonUtils.addToQuery("((TAppr.PRODUCT = ? AND TAppr.OUC_PRODUCT = ?)  OR (TAppr.PRODUCT = ? AND TAppr.OUC_PRODUCT IS NULL)) ", strQuery);
			}
			if("All".equalsIgnoreCase(dObj.getDeleteSource())){
				CommonUtils.addToQuery("(TAppr.SOURCE_ID IN (801,802) OR TAppr.RESULT_SOURCE ='MGTALLOC')", strQuery);
			}else if("SYSGEN".equalsIgnoreCase(dObj.getDeleteSource())){
				CommonUtils.addToQuery("TAppr.RESULT_SOURCE ='MGTALLOC'", strQuery);
			}else if("COGNOS".equalsIgnoreCase(dObj.getDeleteSource())){
				CommonUtils.addToQuery("TAppr.SOURCE_ID = 801", strQuery);
			}else{
				CommonUtils.addToQuery("TAppr.SOURCE_ID = 802", strQuery);
			}
			return getQueryPopupResults(dObj,new StringBuffer(), strQuery, "", "", params);
			
		}catch(Exception ex){
			ex.printStackTrace();
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
	
		}
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(ForecastDeleteVb dObj){
		Vector<Object> vect = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select 'X' From FORECAST_HEADERS TAppr WHERE " +
				"(FB.YEAR = TAppr.YEAR AND FB.DATA_SOURCE = TAppr.DATA_SOURCE AND FB.SEQUENCE_FC = TAppr.SEQUENCE_FC) ");
		StringBuffer strDeleteHeader = new StringBuffer("DELETE FROM  FORECAST_HEADERS TAppr");
		StringBuffer strDeleteBalances = new StringBuffer("DELETE FROM FORECAST_BALANCES FB WHERE EXISTS ");
		logger.info("Forming Dynamic query ");
		
		//check if the column [YEAR] should be included in the query
		if (ValidationUtil.isValid(dObj.getYear())){
			vect.addElement(dObj.getYear()+ "");
			CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
			CommonUtils.addToQuery("TAppr.YEAR = ?", strDeleteHeader);
		}
		//check if the column [YEAR] should be included in the query
		if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource())){
			vect.addElement(dObj.getDataSource());
			CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strBufApprove);
			CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strDeleteHeader);
		}
		
		//check if the column [COUNTRY] should be included in the query
		if (ValidationUtil.isValid(dObj.getCountry()))
		{
			vect.addElement(dObj.getCountry().toUpperCase());
			CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) = ?", strBufApprove);
			CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) = ?", strDeleteHeader);
			
		}
		//check if the column [LE_BOOK] should be included in the query
		if (ValidationUtil.isValid(dObj.getLeBook()))
		{
			vect.addElement(dObj.getLeBook().toUpperCase());
			CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) = ?", strBufApprove);
			CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) = ?", strDeleteHeader);
		}
		//check if the column [ACCOUNT_OFFICER] should be included in the query
		if (ValidationUtil.isValid(dObj.getAccountOfficer())){
			vect.addElement(dObj.getAccountOfficer().toUpperCase());
			CommonUtils.addToQuery("UPPER(TAppr.ACCOUNT_OFFICER) = ?", strBufApprove);
			CommonUtils.addToQuery("UPPER(TAppr.ACCOUNT_OFFICER) = ?", strDeleteHeader);
		}
		//check if the column [VISION_SBU] should be included in the query
		if (ValidationUtil.isValid(dObj.getSbuCode()) && !"-1".equalsIgnoreCase(dObj.getSbuCode())){
			vect.addElement( dObj.getSbuCode().toUpperCase());
			CommonUtils.addToQuery("UPPER(TAppr.VISION_SBU) = ?", strBufApprove);
			CommonUtils.addToQuery("UPPER(TAppr.VISION_SBU) = ?", strDeleteHeader);
		}
		//check if the column [VISION_OUC] should be included in the query
		if (ValidationUtil.isValid(dObj.getOucAttribute())){
			vect.addElement(dObj.getOucAttribute().toUpperCase());
			vect.addElement(dObj.getOucAttribute().toUpperCase());
			CommonUtils.addToQuery("(TAppr.VISION_OUC = ? AND TAppr.CUSTOMER_OUC = ?) ", strBufApprove);
			CommonUtils.addToQuery("(TAppr.VISION_OUC = ? AND TAppr.CUSTOMER_OUC = ?) ", strDeleteHeader);
		}
		//check if the column [PRODUCT_CODE] should be included in the query
		if (ValidationUtil.isValid(dObj.getProductAttribute())){
			vect.addElement(dObj.getProductAttribute().toUpperCase());
			vect.addElement(dObj.getProductAttribute().toUpperCase());
			vect.addElement(dObj.getProductAttribute().toUpperCase());
			CommonUtils.addToQuery("((TAppr.PRODUCT = ? AND TAppr.OUC_PRODUCT = ?) OR (TAppr.PRODUCT = ? AND TAppr.OUC_PRODUCT IS NULL)) ", strBufApprove);
			CommonUtils.addToQuery("((TAppr.PRODUCT = ? AND TAppr.OUC_PRODUCT = ?) OR (TAppr.PRODUCT = ? AND TAppr.OUC_PRODUCT IS NULL)) ", strDeleteHeader);
		}
		if("All".equalsIgnoreCase(dObj.getDeleteSource())){
			CommonUtils.addToQuery("(TAppr.SOURCE_ID IN (801,802) OR TAppr.RESULT_SOURCE ='MGTALLOC')", strBufApprove);
			CommonUtils.addToQuery("(TAppr.SOURCE_ID IN (801,802) OR TAppr.RESULT_SOURCE ='MGTALLOC')", strDeleteHeader);
		}else if("SYSGEN".equalsIgnoreCase(dObj.getDeleteSource())){
			CommonUtils.addToQuery("TAppr.RESULT_SOURCE ='MGTALLOC'", strBufApprove);
			CommonUtils.addToQuery("TAppr.RESULT_SOURCE ='MGTALLOC'", strDeleteHeader);
		}else if("COGNOS".equalsIgnoreCase(dObj.getDeleteSource())){
			CommonUtils.addToQuery("TAppr.SOURCE_ID = 801", strBufApprove);
			CommonUtils.addToQuery("TAppr.SOURCE_ID = 801", strDeleteHeader);
		}else{
			CommonUtils.addToQuery("TAppr.SOURCE_ID = 802", strBufApprove);
			CommonUtils.addToQuery("TAppr.SOURCE_ID = 802", strDeleteHeader);
		}
		final String deleteBalances =  strDeleteBalances+"("+strBufApprove.toString()+")";
		final Vector<Object> lBalancesParams = new Vector<Object>(vect);
		getJdbcTemplate().execute(new PreparedStatementCreator(){
			public PreparedStatement createPreparedStatement(Connection connection)
					throws SQLException {
				return connection.prepareStatement(deleteBalances);
			}
		}, new PreparedStatementCallback(){
			public Object doInPreparedStatement(PreparedStatement stmt)
					throws SQLException, DataAccessException {
				for(int loopCount = 0;loopCount< lBalancesParams.size();loopCount++){
					stmt.setString(loopCount+1, (String) lBalancesParams.get(loopCount));
				}
				return stmt.executeUpdate();
			}
		});
		final String deleteHeader =  strDeleteHeader.toString();
		final Vector<Object> lParams = new Vector<Object>(vect);
		getJdbcTemplate().execute(new PreparedStatementCreator(){
			public PreparedStatement createPreparedStatement(Connection connection)
					throws SQLException {
				return connection.prepareStatement(deleteHeader);
			}
		}, new PreparedStatementCallback(){
			public Object doInPreparedStatement(PreparedStatement stmt)
					throws SQLException, DataAccessException {
				for(int loopCount = 0;loopCount< lParams.size();loopCount++){
					stmt.setString(loopCount+1, (String) lParams.get(loopCount));
				}
				return stmt.executeUpdate();
			}
		});
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "ForecastDelete";
		serviceDesc = CommonUtils.getResourceManger().getString("foreCastDeleteQuery");
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
}
