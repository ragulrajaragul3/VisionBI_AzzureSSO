package com.vision.dao;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.vb.MrlProductMappingVb;


public class MrlProductMappingDao extends AbstractDao<MrlProductMappingVb>{
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlProductMappingVb mrlProductMappingVb = new MrlProductMappingVb();
				mrlProductMappingVb.setMrlLine(rs.getString("MRL_LINE"));
				mrlProductMappingVb.setProduct(rs.getString("PRODUCT"));
				mrlProductMappingVb.setMpmStatusNt(rs.getInt("MPM_STATUS_NT"));
				mrlProductMappingVb.setMpmStatus(rs.getInt("MPM_STATUS"));
				mrlProductMappingVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mrlProductMappingVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mrlProductMappingVb.setMaker(rs.getLong("MAKER"));
				mrlProductMappingVb.setVerifier(rs.getLong("VERIFIER"));
				mrlProductMappingVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mrlProductMappingVb.setDateCreation(rs.getString("DATE_CREATION"));
				mrlProductMappingVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return mrlProductMappingVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperDesc(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlProductMappingVb mrlProductMappingVb = new MrlProductMappingVb();
				mrlProductMappingVb.setMrlLine(rs.getString("MRL_LINE"));
				mrlProductMappingVb.setMrlDescription(rs.getString("MRL_LINE")+" - "+rs.getString("MRL_LINE_DESC"));
				mrlProductMappingVb.setProduct(rs.getString("PRODUCT"));
				mrlProductMappingVb.setProductDescription(rs.getString("PRODUCT")+" - "+rs.getString("PRODUCT_DESC"));
				mrlProductMappingVb.setMpmStatusNt(rs.getInt("MPM_STATUS_NT"));
				mrlProductMappingVb.setMpmStatus(rs.getInt("MPM_STATUS"));
				mrlProductMappingVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mrlProductMappingVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mrlProductMappingVb.setMaker(rs.getLong("MAKER"));
				mrlProductMappingVb.setVerifier(rs.getLong("VERIFIER"));
				mrlProductMappingVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mrlProductMappingVb.setDateCreation(rs.getString("DATE_CREATION"));
				mrlProductMappingVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return mrlProductMappingVb;
			}
		};
		return mapper;
	}
	private ResultSetExtractor getExtractor(){
		ResultSetExtractor mapper = new ResultSetExtractor() {
			public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
				Map<String,MrlProductMappingVb> lResultMap = new TreeMap<String, MrlProductMappingVb>();
				MrlProductMappingVb mrlProductMappingVb = null;
				while(rs.next()){
					String mrlLine = rs.getString("MRL_LINE");
					String mrlLineDesc = rs.getString("MRL_LINE_DESC");					
					if(!lResultMap.containsKey(mrlLine)){
						mrlProductMappingVb = new MrlProductMappingVb();
						mrlProductMappingVb.setMrlLine(mrlLine);
						mrlProductMappingVb.setMrlDescription(mrlLine + " - "+ mrlLineDesc);
						lResultMap.put(mrlLine, mrlProductMappingVb);
					}else{
						mrlProductMappingVb = lResultMap.get(mrlLine);
					}
					MrlProductMappingVb tempVb = (MrlProductMappingVb) getMapper().mapRow(rs, 1);
					tempVb.setProductDescription(tempVb.getProduct()+" - "+rs.getString("PRODUCT_DESC"));
					if(mrlProductMappingVb.getChildren() == null) mrlProductMappingVb.setChildren(new ArrayList<MrlProductMappingVb>());
					mrlProductMappingVb.getChildren().add(tempVb);
				}
				return new ArrayList(lResultMap.values());
			}
		};
		return mapper;
	}
	public RowMapper getMrlDescMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlProductMappingVb mrlLinesVb = new MrlProductMappingVb();
				mrlLinesVb.setMrlLine(rs.getString("MRL_LINE"));
				mrlLinesVb.setMrlDescription(rs.getString("MRL_LINE")+" - "+rs.getString("MRL_DESCRIPTION"));
				return mrlLinesVb;
			}
		};
		return mapper;
	}	
	public RowMapper getProductDescMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlProductMappingVb mrlLinesVb = new MrlProductMappingVb();
				mrlLinesVb.setProduct(rs.getString("PRODUCT"));
				mrlLinesVb.setProductDescription(rs.getString("PRODUCT")+" - "+rs.getString("PRODUCT_DESCRIPTION"));
				return mrlLinesVb;
			}
		};
		return mapper;
	}	
	public List<MrlProductMappingVb> getMrlLineAndDescription(){
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_LINE, " + 
				"TAppr.MRL_DESCRIPTION From MRL_LINES TAppr WHERE SOURCE_TYPE=0 and mrl_type != 9999 order by TAppr.MRL_LINE ");
		try
		{ 
			return getJdbcTemplate().query(strQueryAppr.toString(),getMrlDescMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<MrlProductMappingVb> getProductCodesAndDescription(){
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.PRODUCT, " + 
				"TAppr.PRODUCT_DESCRIPTION From PRODUCT_CODES TAppr WHERE PRODUCT != 'P0000000' ORDER BY TAppr.PRODUCT ");
		try
		{ 
			return getJdbcTemplate().query(strQueryAppr.toString(),getProductDescMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<MrlProductMappingVb> getAllRecords(int status){
		String strBufApprove = new String("Select TAppr.MRL_LINE, T1.MRL_DESCRIPTION AS MRL_LINE_DESC, " +
				"TAppr.PRODUCT, T2.PRODUCT_DESCRIPTION AS PRODUCT_DESC, " +
				"TAppr.MPM_STATUS_NT, " +
				"TAppr.MPM_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, " +
				"TAppr.MAKER, TAppr.VERIFIER," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS " +
				" From MRL_PRODUCT_MAPS TAppr,MRL_LINES T1, PRODUCT_CODES T2 " +
				" WHERE TAppr.MRL_LINE = T1.MRL_LINE and T2.PRODUCT = TAppr.PRODUCT " +
				"Order By MRL_LINE, PRODUCT");
		String strBufPend = new String("Select TPend.MRL_LINE, T1.MRL_DESCRIPTION AS MRL_LINE_DESC, " +
				"TPend.PRODUCT, T2.PRODUCT_DESCRIPTION AS PRODUCT_DESC, " +
				"TPend.MPM_STATUS_NT, " +
				"TPend.MPM_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, " +
				"TPend.MAKER, TPend.VERIFIER," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS " +
				" From MRL_PRODUCT_MAPS_PEND TPend,MRL_LINES T1, PRODUCT_CODES T2 " +
				" WHERE TPend.MRL_LINE = T1.MRL_LINE and T2.PRODUCT = TPend.PRODUCT Order By MRL_LINE, PRODUCT");
		try
		{
			
			if(status == Constants.STATUS_ZERO){
				return (List<MrlProductMappingVb>) getJdbcTemplate().query(strBufApprove, getExtractor());
			}else{
				return (List<MrlProductMappingVb>) getJdbcTemplate().query(strBufPend, getExtractor());
			}
			
		}
		catch(Exception ex){
			
			ex.printStackTrace();
			return null;

		}
	}
	private List<MrlProductMappingVb> getApprRecordsForDelete(){
		String strBufApprove = new String("Select TAppr.MRL_LINE, T1.MRL_DESCRIPTION AS MRL_LINE_DESC, " +
				"TAppr.PRODUCT, T2.PRODUCT_DESCRIPTION AS PRODUCT_DESC, " +
				"TAppr.MPM_STATUS_NT, " +
				"TAppr.MPM_STATUS, TAppr.RECORD_INDICATOR_NT, 3 AS RECORD_INDICATOR, " +
				"TAppr.MAKER, TAppr.VERIFIER," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS " +
				" From MRL_PRODUCT_MAPS TAppr,MRL_LINES T1, PRODUCT_CODES T2 " +
				" WHERE TAppr.mrl_line = T1.mrl_line and T2.product = TAppr.product and " +
				"Not Exists (Select 'X' From MRL_PRODUCT_MAPS_PEND TPend Where TPend.MRL_LINE = TAppr.MRL_LINE AND TPend.PRODUCT = TAppr.PRODUCT) " +
				"Order By MRL_LINE, PRODUCT");
		try
		{
			return (List<MrlProductMappingVb>) getJdbcTemplate().query(strBufApprove, getExtractor());
		}
		catch(Exception ex){
			
			ex.printStackTrace();
			return null;

		}
	}
	public List<MrlProductMappingVb> getQueryResults(MrlProductMappingVb dObj, int intStatus){
		setServiceDefaults();
		List<MrlProductMappingVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		String strQueryAppr = new String("Select TAppr.MRL_LINE, " +
				"TAppr.PRODUCT, TAppr.MPM_STATUS_NT, " +
				"TAppr.MPM_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, " +
				"TAppr.MAKER, TAppr.VERIFIER," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS " +
				" From MRL_PRODUCT_MAPS TAppr " +
				"Where TAppr.MRL_LINE = ? AND TAppr.PRODUCT = ?");
			String strQueryPend = new String("Select TPend.MRL_LINE," +
				"TPend.PRODUCT, TPend.MPM_STATUS_NT, " +
				"TPend.MPM_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, " +
				"TPend.MAKER, TPend.VERIFIER, " +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS " +
				"From MRL_PRODUCT_MAPS_PEND TPend "+
				"Where TPend.MRL_LINE = ? AND TPend.PRODUCT = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());//[MRL_LINE]
		objParams[1] = new String(dObj.getProduct());//[PRODUCT]; 

		try
		{if(!dObj.isVerificationRequired()){intStatus = 0;}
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
	protected List<MrlProductMappingVb> selectApprovedRecord(MrlProductMappingVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<MrlProductMappingVb> doSelectPendingRecord(MrlProductMappingVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	/*@Override
	protected int getStatus(MrlProductMappingVb records){return records.getMpmStatus();}
	@Override
	protected void setStatus(MrlProductMappingVb vObject,int status){vObject.setMpmStatus(status);}*/
	@Override
	protected int doInsertionAppr(MrlProductMappingVb vObject){
		String query = "Insert Into MRL_PRODUCT_MAPS (MRL_LINE, PRODUCT, MPM_STATUS_NT, MPM_STATUS, "+
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		
		Object[] args = {vObject.getMrlLine(),vObject.getProduct(), vObject.getMpmStatusNt(), vObject.getMpmStatus(), vObject.getRecordIndicatorNt(),
			vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(MrlProductMappingVb vObject){
		String query = "Insert Into MRL_PRODUCT_MAPS_PEND (MRL_LINE, PRODUCT, MPM_STATUS_NT, MPM_STATUS, "+
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		
		Object[] args = {vObject.getMrlLine(),vObject.getProduct(), vObject.getMpmStatusNt(), vObject.getMpmStatus(), vObject.getRecordIndicatorNt(),
			vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertionPendWithDCandLM(MrlProductMappingVb vObject){
		String query = "Insert Into MRL_PRODUCT_MAPS_PEND (MRL_LINE, PRODUCT, MPM_STATUS_NT, MPM_STATUS, "+
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103))";
		
		Object[] args = {vObject.getMrlLine(),vObject.getProduct(), vObject.getMpmStatusNt(), vObject.getMpmStatus(), vObject.getRecordIndicatorNt(),
			vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateLastModified(), vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(MrlProductMappingVb vObject){
		String query = "Update MRL_PRODUCT_MAPS Set MRL_LINE = ?, PRODUCT = ?, MPM_STATUS_NT = ?, "+
			"MPM_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where MRL_LINE = ? AND PRODUCT = ?";

		Object[] args = {vObject.getMrlLine(),vObject.getProduct(), vObject.getMpmStatusNt(), vObject.getMpmStatus(), vObject.getRecordIndicatorNt(),
			vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(MrlProductMappingVb vObject){
		String query = "Update MRL_PRODUCT_MAPS_PEND Set MRL_LINE = ?, PRODUCT = ?,MPM_STATUS_NT = ?, "+
			"MPM_STATUS = ?,RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?,"+
			" MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where MRL_LINE = ? AND PRODUCT = ?";
		
		Object[] args = {vObject.getMrlLine(),vObject.getProduct(), vObject.getMpmStatusNt(), vObject.getMpmStatus(), vObject.getRecordIndicatorNt(),
			vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(MrlProductMappingVb vObject){
		String query = "Delete From MRL_PRODUCT_MAPS Where MRL_LINE = ? AND PRODUCT = ?";
		
		Object[] args = {vObject.getMrlLine(), vObject.getProduct()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(MrlProductMappingVb vObject){
		String query = "Delete From MRL_PRODUCT_MAPS_PEND Where MRL_LINE = ? AND PRODUCT = ?";
		
		Object[] args = {vObject.getMrlLine(), vObject.getProduct()};
		return getJdbcTemplate().update(query,args);
	}
	private int deletePendingRecords(){
		String query = "Delete From MRL_PRODUCT_MAPS_PEND";
		return getJdbcTemplate().update(query);
	}
	public List<MrlProductMappingVb> getQueryResultsForReview(MrlProductMappingVb dObj, int intStatus){
		return getAllRecords(intStatus);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecord(List<MrlProductMappingVb> vObjects) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		strCurrentOperation = "Save";
		setServiceDefaults();
		try {
				//Delete data from pend table before inserting new data.
				deletePendingRecords();
				
				for(MrlProductMappingVb vObject : vObjects){
					if(vObject.isNewRecord()){
						exceptionCode = super.doInsertRecordForNonTrans(vObject);
						if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION ){
							throw buildRuntimeCustomException(exceptionCode);
						}
					}else{
						exceptionCode = doInsertRecordForNonTrans(vObject);
						if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION ){
							throw buildRuntimeCustomException(exceptionCode);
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
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(MrlProductMappingVb vObject) throws RuntimeCustomException{
		List<MrlProductMappingVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Save";
		strErrorDesc  = "";
		strCurrentOperation = "Save";
		setServiceDefaults();
		
		collTemp = doSelectPendingRecord(vObject);
		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
			//Do nothing
		}else{
			// Try inserting the record
			//vObject.setVerifier(0);
			//vObject.setRecordIndicator(Constants.STATUS_INSERT);
			collTemp = selectApprovedRecord(vObject);
			if(collTemp != null && collTemp.size() <=0 ){
				vObject.setRecordIndicator(Constants.STATUS_INSERT);
			}else{
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
			}
			retVal = doInsertionPendWithDCandLM(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(retVal);
			return exceptionCode;
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode bulkApprove(List<MrlProductMappingVb> vObjects,boolean staticDelete)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Approve";
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		try {
			boolean foundFlag = false;
			//Select the records from Approved table which does not exists in PEND table with STATUS  Constants.STATUS_DELETE
			//and pass the static delete flag as false. This will handle the AUdit also.
			List<MrlProductMappingVb>  recsToDel = getApprRecordsForDelete();
			if(recsToDel != null && !recsToDel.isEmpty()){
				vObjects.addAll(recsToDel);
			}
			for(MrlProductMappingVb tempVb:vObjects){
				if (tempVb.getRecordIndicator() != 0){
					foundFlag = true;
					strErrorDesc = frameErrorMessage(tempVb, "Approve");
					exceptionCode = doApproveRecord(tempVb,false);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(serviceDesc+" - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(serviceDesc+" - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						break;
					}
				}else{
					//Delete the Record with RI 0 from the pend table.
					deletePendingRecord(tempVb);
				}
			}
			if (foundFlag == false){
				logger.error("No Records To Approve");
				exceptionCode = getResultObject(Constants.NO_RECORDS_TO_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// When it has come out of the loop, check whether it has exited successfully or with error
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				logger.error("Error in Bulk Approve. "+exceptionCode.getErrorMsg());
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return exceptionCode;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Bulk Approve.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	public ExceptionCode doApproveRecord(MrlProductMappingVb vObject, boolean staticDelete) throws RuntimeCustomException {
		MrlProductMappingVb oldContents = null;
		MrlProductMappingVb vObjectlocal = null;
		List<MrlProductMappingVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if(vObject.getRecordIndicator() != Constants.STATUS_DELETE){
				if (collTemp.size() == 0){
					exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// See if such a pending request exists in the pending table
				vObject.setVerifier(getIntCurrentUserId());
				vObject.setRecordIndicator(Constants.STATUS_ZERO);
				vObjectlocal = collTemp.get(0);

				if (vObjectlocal.getMaker() == getIntCurrentUserId()){
					exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
					throw buildRuntimeCustomException(exceptionCode);
				}

				// If it's NOT addition, collect the existing record contents from the
				// Approved table and keep it aside, for writing audit information later.
				if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT){
					collTemp = selectApprovedRecord(vObject);
					if (collTemp == null || collTemp.isEmpty()){
						exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					oldContents = collTemp.get(0);
				}

				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){  // Add authorization
					// Write the contents of the Pending table record to the Approved table
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(getIntCurrentUserId());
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
						//vObjectlocal.setVerifier(getIntCurrentUserId());
						//vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
						retVal = 1;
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
				if (vObjectlocal.getRecordIndicator() != Constants.STATUS_DELETE){
					// Delete the record from the Pending table
					retVal = deletePendingRecord(vObjectlocal);

					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
				// Set the internal status to Approved
				vObject.setInternalStatus(0);
				vObject.setRecordIndicator(Constants.STATUS_ZERO);
				if (vObjectlocal.getRecordIndicator() != Constants.STATUS_UPDATE){
					exceptionCode = writeAuditLog(vObjectlocal, oldContents);					
				}else{
					exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
				}
			}else if (vObject.getRecordIndicator() == Constants.STATUS_DELETE){
				// Delete the existing record from the Approved table 
				retVal = doDeleteAppr(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				strApproveOperation = "Delete";
				exceptionCode = writeAuditLog(null, vObject);
				// Set the internal status to Approved
				vObject.setInternalStatus(0);
				vObject.setRecordIndicator(-1);
			}
			else{
				exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
				throw buildRuntimeCustomException(exceptionCode);
			}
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
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doBulkReject(List<MrlProductMappingVb> vObjects) throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Reject";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		try {
			int recCount = deletePendingRecords();
			if (recCount <=0 ){
				logger.error("No Records To Reject");
				exceptionCode = getResultObject(Constants.NO_RECORDS_TO_REJECT);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return  getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Bulk Reject.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected String frameErrorMessage(MrlProductMappingVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + " MRL_LINE:" + vObject.getMrlLine();
			strErrMsg =  strErrMsg + " PRODUCT:" + vObject.getProduct();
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
	protected String getAuditString(MrlProductMappingVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getMrlLine() != null)
			strAudit.append(vObject.getMrlLine().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getProduct() != null)
			strAudit.append(vObject.getProduct().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getMpmStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getMpmStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator() == -1)
			vObject.setRecordIndicator(0);
		strAudit.append(vObject.getRecordIndicator());
		strAudit.append("!|#");
		strAudit.append(vObject.getMaker());
		strAudit.append("!|#");
		strAudit.append(vObject.getVerifier());
		strAudit.append("!|#");
		strAudit.append(vObject.getInternalStatus());
		strAudit.append("!|#");
		if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateLastModified().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateCreation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "MRLProductMappings";
		serviceDesc = "MRL Product Mappings";
		tableName = "MRL_PRODUCT_MAPS";
		childTableName = "MRL_PRODUCT_MAPS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public MrlProductMappingVb callProcedureCalcLines(MrlProductMappingVb vObject){
		CallableStatementCreator creator = new MyCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		return  (MrlProductMappingVb) getJdbcTemplate().execute(creator, callBack);
	}
	class MyCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private MrlProductMappingVb vObject = null;
		public MyCallableStatementCreator(MrlProductMappingVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall(" EXEC PR_PL_GETPRODSFORCALCLINES ?, ?, ?, ?, ?, ? ");
			cs.setString(1, vObject.getYear());     //Country
			cs.setString(2, vObject.getDataSource());     //LE Book
			cs.setString(3, vObject.getVisionId());     //Offset_type
			cs.setString(4, vObject.getSessionId());     //Adj_Reference
			cs.registerOutParameter(5, java.sql.Types.VARCHAR); // (C-Completed, E-Error, P-Partial Completed(warning), F-Fatal(if table not available etc.))
			cs.registerOutParameter(6, java.sql.Types.VARCHAR); // Fatel Error Message
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
            cs.execute();
        	vObject.setErrorStatus(cs.getString(5));
 	        vObject.setErrorDescription(cs.getString(6));
            return vObject;
		}
	}	
}