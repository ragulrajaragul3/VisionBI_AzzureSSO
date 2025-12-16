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
import com.vision.util.Constants;
import com.vision.vb.KpiFunctionsVb;

public class KpiFunctionsDao extends AbstractDao<KpiFunctionsVb>{

	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public KpiFunctionsVb callProcedureOperationCOPY(KpiFunctionsVb vObject){
    	setServiceDefaults();
    	strCurrentOperation = "Copy";
		CallableStatementCreator creator = new MyCallableCopyStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		KpiFunctionsVb kpiFunctionsVb = (KpiFunctionsVb) getJdbcTemplate().execute(creator, callBack);
		if(!"C".equalsIgnoreCase(kpiFunctionsVb.getCopySuccessStatus())){
			strErrorDesc = kpiFunctionsVb.getStrError();
			ExceptionCode exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
    	return kpiFunctionsVb;
	}
	class MyCallableCopyStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private KpiFunctionsVb vObject = null;
		public MyCallableCopyStatementCreator(KpiFunctionsVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_KPI_FUNCTIONS_COPY(?, ?, ?, ?, ?, ?, ?)}");
			cs.setString(1,vObject.getCountry());
			cs.setString(2,vObject.getLeBook());
			cs.setString(3,vObject.getVersionid());
			cs.setString(4,vObject.getCopyNewVersion());
		    cs.registerOutParameter(5, java.sql.Types.VARCHAR);
		    cs.registerOutParameter(6,java.sql.Types.VARCHAR);
			cs.registerOutParameter(7, java.sql.Types.VARCHAR);
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
            /*ResultSet rs = cs.executeQuery();*/
			cs.execute();
            vObject.setCopySuccessStatus(cs.getString(5));
            vObject.setStrError(cs.getString(6));
            vObject.setStrTableList(cs.getString(7));
 	        /*rs.close();*/
            return vObject;
		}
	}
	protected void setServiceDefaults(){
		serviceName = "KPIFunctions";
		serviceDesc = "KPI Functions";
		tableName = "KPI_FUNCTIONS";
		childTableName = "KPI_FUNCTIONS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}