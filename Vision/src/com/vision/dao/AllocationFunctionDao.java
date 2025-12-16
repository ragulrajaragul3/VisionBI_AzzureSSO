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
import com.vision.vb.AllocationFunctionVb;

public class AllocationFunctionDao extends AbstractDao<AllocationFunctionVb>{
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public AllocationFunctionVb callProcedureOperationMOVE(AllocationFunctionVb vObject){
    	setServiceDefaults();
    	strCurrentOperation = "Move";
		CallableStatementCreator creator = new MyCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		AllocationFunctionVb allocationFunctionVb = (AllocationFunctionVb) getJdbcTemplate().execute(creator, callBack);
		if(!"C".equalsIgnoreCase(allocationFunctionVb.getSuccessStatus())){
			strErrorDesc = allocationFunctionVb.getStrError();
			ExceptionCode exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return allocationFunctionVb;
	}
	class MyCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private AllocationFunctionVb vObject = null;
		public MyCallableStatementCreator(AllocationFunctionVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_ALLOC_FUNCTIONS_MOVE(?, ?, ?, ?, ?, ?, ? )}");
			cs.setString(1,vObject.getYear());
			cs.setString(2,vObject.getFromAllocationSeq());
			cs.setString(3,vObject.getToAllocationSeq());
			cs.setString(4,vObject.getStrAll());   //setYear  setStrAll  setStrFrom setStrTo
			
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
	public AllocationFunctionVb callProcedureOperationDELETE(AllocationFunctionVb vObject){
    	setServiceDefaults();
    	strCurrentOperation = "Delete";
		CallableStatementCreator creator = new MyCallableDeleteStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		AllocationFunctionVb allocationFunctionVb = (AllocationFunctionVb) getJdbcTemplate().execute(creator, callBack);
		if(!"C".equalsIgnoreCase(allocationFunctionVb.getDeleteSuccessStatus())){
			strErrorDesc = allocationFunctionVb.getStrError();
			ExceptionCode exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return allocationFunctionVb;
	}
	class MyCallableDeleteStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private AllocationFunctionVb vObject = null;
		public MyCallableDeleteStatementCreator(AllocationFunctionVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_ALLOC_FUNCTIONS_DELETE(?, ?, ?, ?, ?, ?, ?, ?, ?)}");
			cs.setString(1,vObject.getYear());
			if(vObject.getDataSource() == null || "-1".equalsIgnoreCase(vObject.getDataSource())){
				cs.setString(2,null);
			}else{
				cs.setString(2,vObject.getDataSource());
			}
			cs.setString(3,vObject.getFromAllocationSeq());
			cs.setString(4,vObject.getToAllocationSeq());
			cs.setString(5,vObject.getStrAll());
			cs.setString(6,vObject.getStrTableList());

			cs.registerOutParameter(7, java.sql.Types.VARCHAR);
		    cs.registerOutParameter(8, java.sql.Types.VARCHAR);
		    cs.registerOutParameter(9,java.sql.Types.VARCHAR);

			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
			cs.execute();
		    vObject.setDeleteSuccessStatus(cs.getString(7));
		    vObject.setStrError(cs.getString(8));
		    vObject.setStrTableList(cs.getString(9));
            return vObject;
		}
	}

    @Transactional(rollbackForClassName={"java.lang.Exception"})
	public AllocationFunctionVb callProcedureOperationCOPY(AllocationFunctionVb vObject){
    	setServiceDefaults();
    	strCurrentOperation = "Copy";
		CallableStatementCreator creator = new MyCallableCopyStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		AllocationFunctionVb allocationFunctionVb = (AllocationFunctionVb) getJdbcTemplate().execute(creator, callBack);
		if(!"C".equalsIgnoreCase(allocationFunctionVb.getCopySuccessStatus())){
			strErrorDesc = allocationFunctionVb.getStrError();
			ExceptionCode exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
    	return allocationFunctionVb;
	}
	class MyCallableCopyStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private AllocationFunctionVb vObject = null;
		public MyCallableCopyStatementCreator(AllocationFunctionVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_ALLOC_FUNCTIONS_COPY(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
			cs.setString(1,vObject.getYear());
			cs.setString(2,vObject.getCopyNewYear());
			if(vObject.getDataSource() == null || "-1".equalsIgnoreCase(vObject.getDataSource())){
				cs.setString(3,null);
			}else{
				cs.setString(3,vObject.getDataSource());
			}
			if(vObject.getCopyNewDataSource() == null || "".equalsIgnoreCase(vObject.getCopyNewDataSource())){
				cs.setString(4,null);
			}else{
				cs.setString(4,vObject.getCopyNewDataSource());
			}
			
			cs.setString(5,vObject.getFromAllocationSeq());
			cs.setString(6,vObject.getToAllocationSeq());
			cs.setString(7,vObject.getStrAll());
			
			cs.registerOutParameter(8, java.sql.Types.VARCHAR);
		    cs.registerOutParameter(9, java.sql.Types.VARCHAR);
		    cs.registerOutParameter(10,java.sql.Types.VARCHAR);
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
			cs.execute();
		    vObject.setCopySuccessStatus(cs.getString(8));
		    vObject.setStrError(cs.getString(9));
		    vObject.setStrTableList(cs.getString(10));
            return vObject;
		}
	}
	protected void setServiceDefaults(){
		serviceName = "AllocationFunctions";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationFunctions");
		tableName = "ALLOC_FUNCTIONS";
		childTableName = "ALLOC_FUNCTIONS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}
