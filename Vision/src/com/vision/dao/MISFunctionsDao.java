package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.transaction.annotation.Transactional;




import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.MISFunctionsVb;

public class MISFunctionsDao extends AbstractDao<MISFunctionsVb>{

	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public MISFunctionsVb callProcedureOperationMOVE(MISFunctionsVb vObject){
		setServiceDefaults();
    	strCurrentOperation = "Move";
		CallableStatementCreator creator = new MyCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		MISFunctionsVb misFunctionsVb = (MISFunctionsVb) getJdbcTemplate().execute(creator, callBack);
		if(!"C".equalsIgnoreCase(misFunctionsVb.getSuccessStatus())){
			strErrorDesc = misFunctionsVb.getStrError();
			ExceptionCode exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
    	return misFunctionsVb;
	}
	class MyCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private MISFunctionsVb vObject = null;
		public MyCallableStatementCreator(MISFunctionsVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_MIS_FUNCTIONS_MOVE(?, ?, ?, ?, ?, ?, ? )}");
		    cs.setString(1,vObject.getYear());
		    cs.setString(2,vObject.getFromMgtRef());
		    cs.setString(3,vObject.getToMgtRef());
		    cs.setString(4,vObject.getStrAll());
			cs.registerOutParameter(5, java.sql.Types.VARCHAR);
		    cs.registerOutParameter(6, java.sql.Types.VARCHAR);
		    cs.registerOutParameter(7,java.sql.Types.VARCHAR);

			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
			cs.execute();
		    vObject.setSuccessStatus(cs.getString(5));
		    vObject.setStrError(cs.getString(6));
		    vObject.setStrTableList(cs.getString(7));
            return vObject;
		}
	}	
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public MISFunctionsVb callProcedureOperationDELETE(MISFunctionsVb vObject){
		setServiceDefaults();
    	strCurrentOperation = "Delete";
		CallableStatementCreator creator = new MyCallableDeleteStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		MISFunctionsVb misFunctionsVb = (MISFunctionsVb) getJdbcTemplate().execute(creator, callBack);
		if(!"C".equalsIgnoreCase(misFunctionsVb.getDeleteSuccessStatus())){
			strErrorDesc = misFunctionsVb.getStrError();
			ExceptionCode exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
    	return misFunctionsVb;
	}
	class MyCallableDeleteStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private MISFunctionsVb vObject = null;
		public MyCallableDeleteStatementCreator(MISFunctionsVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_MIS_FUNCTIONS_DELETE(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
		    cs.setString(1,vObject.getYear());
		    cs.setString(2,vObject.getFromMgtRef());
		    cs.setString(3,vObject.getToMgtRef());
		    cs.setString(4,vObject.getStrAll());
		    cs.setString(5,vObject.getDeleteTableMode());
		    cs.setString(6,vObject.getBalMode());
		    cs.setString(7,vObject.getFromBal());
		    cs.setString(8,vObject.getToBal());
		    cs.registerOutParameter(9, java.sql.Types.VARCHAR);
		    cs.registerOutParameter(10,java.sql.Types.VARCHAR);
		    cs.registerOutParameter(11, java.sql.Types.VARCHAR);
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
			cs.execute();
		    vObject.setDeleteSuccessStatus(cs.getString(9));
		    vObject.setStrError(cs.getString(10));
		    vObject.setStrTableList(cs.getString(11));
            return vObject;
		}
	}

    @Transactional(rollbackForClassName={"java.lang.Exception"})
	public MISFunctionsVb callProcedureOperationCOPY(MISFunctionsVb vObject){
    	setServiceDefaults();
    	strCurrentOperation = "Copy";
		CallableStatementCreator creator = new MyCallableCopyStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		MISFunctionsVb misFunctionsVb = (MISFunctionsVb) getJdbcTemplate().execute(creator, callBack);
		if(!"C".equalsIgnoreCase(misFunctionsVb.getCopySuccessStatus())){
			strErrorDesc = misFunctionsVb.getStrError();
			ExceptionCode exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
    	return misFunctionsVb;
	}
	class MyCallableCopyStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private MISFunctionsVb vObject = null;
		public MyCallableCopyStatementCreator(MISFunctionsVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_MIS_FUNCTIONS_COPY(?, ?, ?, ?, ?, ?, ?, ?)}");
		    cs.setString(1,vObject.getYear());
		    cs.setString(2,vObject.getCopyNewYear());
		    cs.setString(3,vObject.getFromMgtRef());
		    cs.setString(4,vObject.getToMgtRef());
		    cs.setString(5,vObject.getStrAll());
		    cs.registerOutParameter(6, java.sql.Types.VARCHAR);
		    cs.registerOutParameter(7,java.sql.Types.VARCHAR);
			cs.registerOutParameter(8, java.sql.Types.VARCHAR);
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
			cs.execute();
            vObject.setCopySuccessStatus(cs.getString(6));
            vObject.setStrError(cs.getString(7));
            vObject.setStrTableList(cs.getString(8));
            return vObject;
		}
	}
	protected void setServiceDefaults(){
		serviceName = CommonUtils.getResourceManger().getString("misFunctions");
		serviceDesc = CommonUtils.getResourceManger().getString("misFunctions");
		tableName = "MIS_FUNCTIONS";
		childTableName = "MIS_FUNCTIONS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}