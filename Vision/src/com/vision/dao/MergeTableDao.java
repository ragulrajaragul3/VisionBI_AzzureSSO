package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.MergeTableVb;

public class MergeTableDao extends AbstractDao<MergeTableVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MergeTableVb mergeTableVb = new MergeTableVb();
				mergeTableVb.setCountry(rs.getString("COUNTRY"));
				mergeTableVb.setLeBook(rs.getString("LE_BOOK"));
				mergeTableVb.setBsGl(rs.getString("BS_GL"));
				return mergeTableVb;
			}
		};
		return mapper;
	}
	public RowMapper getDesciptionMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MergeTableVb mergeTableVb = new MergeTableVb();
				mergeTableVb.setBsGlDescription(rs.getString("GL_DESCRIPTION"));
				return mergeTableVb;
			}
		};
		return mapper;
	}	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MergeTableVb mergeTableVb = new MergeTableVb();
				mergeTableVb.setCountry(rs.getString("COUNTRY"));
				mergeTableVb.setLeBook(rs.getString("LE_BOOK"));
				mergeTableVb.setBsGl(rs.getString("BS_GL"));
				mergeTableVb.setDrCrMapping(rs.getString("DR_CR_MAPPING"));
				mergeTableVb.setPlGlStart(rs.getString("PL_GL_START"));
				mergeTableVb.setPlGlEnd(rs.getString("PL_GL_END"));
				mergeTableVb.setAccrualStatusNt(rs.getInt("ACCRUAL_STATUS_NT"));
				mergeTableVb.setAccrualStatus(rs.getInt("ACCRUAL_STATUS"));
				mergeTableVb.setSequenceMt(rs.getString("SEQUENCE_MT"));
				mergeTableVb.setMergeStatusNt(rs.getInt("MERGE_STATUS_NT"));
				mergeTableVb.setMergeStatus(rs.getInt("MERGE_STATUS"));
				mergeTableVb.setDbStatus(rs.getInt("MERGE_STATUS"));
				mergeTableVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mergeTableVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mergeTableVb.setMaker(rs.getInt("MAKER"));
				mergeTableVb.setVerifier(rs.getInt("VERIFIER"));
				mergeTableVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mergeTableVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mergeTableVb.setDateCreation(rs.getString("DATE_CREATION"));
				mergeTableVb.setBsGlDescription(rs.getString("GL_DESCRIPTION"));
				return mergeTableVb;
			}
		};
		return mapper;
	}

	public List<MergeTableVb> getQueryPopupResults(MergeTableVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.COUNTRY, TAppr.LE_BOOK, " + 
			" TAppr.BS_GL" + 
			" From MERGE_TABLE TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MERGE_TABLE_PEND TPend Where " + 
			"TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.BS_GL = TPend.BS_GL " + 
			"And TAppr.DR_CR_MAPPING = TPend.DR_CR_MAPPING " + 
			"And TAppr.ACCRUAL_STATUS = TPend.ACCRUAL_STATUS " + 
			"And TAppr.SEQUENCE_MT = TPend.SEQUENCE_MT)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.COUNTRY, TPend.LE_BOOK, " + 
			" TPend.BS_GL" + 
			" From MERGE_TABLE_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LE_BOOK) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBsGl()))
			{
				params.addElement("%" + dObj.getBsGl().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.BS_GL) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BS_GL) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDrCrMapping()) && !"-1".equalsIgnoreCase(dObj.getDrCrMapping()))
			{
				params.addElement(dObj.getDrCrMapping().toUpperCase());
				CommonUtils.addToQuery("TAppr.DR_CR_MAPPING = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DR_CR_MAPPING = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPlGlStart()))
			{
				params.addElement("%" + dObj.getPlGlStart().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PL_GL_START) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PL_GL_START) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPlGlEnd()))
			{
				params.addElement("%" + dObj.getPlGlEnd().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PL_GL_END) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PL_GL_END) like ?", strBufPending);
			}
			if(dObj.getAccrualStatus() != -1){
				params.addElement(dObj.getAccrualStatus());
				CommonUtils.addToQuery("TAppr.ACCRUAL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCRUAL_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSequenceMt()))
			{
				params.addElement(dObj.getSequenceMt());
				CommonUtils.addToQuery("TAppr.SEQUENCE_MT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SEQUENCE_MT = ?", strBufPending);
			}
			if (dObj.getMergeStatus() != -1)
			{
				params.addElement(dObj.getMergeStatus());
				CommonUtils.addToQuery("TAppr.MERGE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MERGE_STATUS = ?", strBufPending);
			}
			//check if the column [RECORD_INDICATOR] should be included in the query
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
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}

		String orderBy = " Order By COUNTRY, LE_BOOK, BS_GL";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<MergeTableVb> getQueryResults(MergeTableVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.BS_GL,TAppr.DR_CR_MAPPING,TAppr.PL_GL_START,TAppr.PL_GL_END,TAppr.ACCRUAL_STATUS_NT, " + 
			"TAppr.ACCRUAL_STATUS,TAppr.SEQUENCE_MT,TAppr.MERGE_STATUS_NT,TAppr.MERGE_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, GC.GL_DESCRIPTION From MERGE_TABLE TAppr LEFT JOIN GL_CODES GC ON GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.BS_GL");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MERGE_TABLE_PEND TPend Where " + 
			"TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.BS_GL = TPend.BS_GL " + 
			"And TAppr.DR_CR_MAPPING = TPend.DR_CR_MAPPING " + 
			"And TAppr.ACCRUAL_STATUS = TPend.ACCRUAL_STATUS " + 
			"And TAppr.SEQUENCE_MT = TPend.SEQUENCE_MT) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY,TPend.LE_BOOK, " + 
			"TPend.BS_GL,TPend.DR_CR_MAPPING,TPend.PL_GL_START,TPend.PL_GL_END,TPend.ACCRUAL_STATUS_NT, " + 
			"TPend.ACCRUAL_STATUS,TPend.SEQUENCE_MT,TPend.MERGE_STATUS_NT,TPend.MERGE_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, GC.GL_DESCRIPTION From MERGE_TABLE_PEND TPend LEFT JOIN GL_CODES GC ON GC.COUNTRY = TPend.COUNTRY AND GC.LE_BOOK = TPend.LE_BOOK AND GC.VISION_GL = TPend.BS_GL");

		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBsGl()))
			{
				params.addElement(dObj.getBsGl());
				CommonUtils.addToQuery("TAppr.BS_GL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BS_GL = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDrCrMapping()) && !"-1".equalsIgnoreCase(dObj.getDrCrMapping()))
			{
				params.addElement(dObj.getDrCrMapping().toUpperCase());
				CommonUtils.addToQuery("TAppr.DR_CR_MAPPING = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DR_CR_MAPPING = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPlGlStart()))
			{
				params.addElement("%" + dObj.getPlGlStart().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PL_GL_START) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PL_GL_START) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPlGlEnd()))
			{
				params.addElement("%" + dObj.getPlGlEnd().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PL_GL_END) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PL_GL_END) like ?", strBufPending);
			}
			if(dObj.getAccrualStatus() != -1){
				params.addElement(dObj.getAccrualStatus());
				CommonUtils.addToQuery("TAppr.ACCRUAL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCRUAL_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSequenceMt()))
			{
				params.addElement(dObj.getSequenceMt());
				CommonUtils.addToQuery("TAppr.SEQUENCE_MT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SEQUENCE_MT = ?", strBufPending);
			}
			if (dObj.getMergeStatus() != -1)
			{
				params.addElement(dObj.getMergeStatus());
				CommonUtils.addToQuery("TAppr.MERGE_STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MERGE_STATUS like ?", strBufPending);
			}
			//check if the column [RECORD_INDICATOR] should be included in the query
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

			String orderBy = " Order By COUNTRY, LE_BOOK, BS_GL, SEQUENCE_MT, DR_CR_MAPPING, ACCRUAL_STATUS";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}

	public List<MergeTableVb> getQueryResultsForReview(MergeTableVb dObj, int intStatus){

		List<MergeTableVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.BS_GL,TAppr.DR_CR_MAPPING,TAppr.PL_GL_START,TAppr.PL_GL_END,TAppr.ACCRUAL_STATUS_NT, " + 
			"TAppr.ACCRUAL_STATUS,TAppr.SEQUENCE_MT,TAppr.MERGE_STATUS_NT,TAppr.MERGE_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, GC.GL_DESCRIPTION " +
			" From MERGE_TABLE TAppr LEFT JOIN GL_CODES GC ON GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.BS_GL " + 
			"Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.BS_GL = ?  And TAppr.DR_CR_MAPPING = ?  And TAppr.ACCRUAL_STATUS = ?  And TAppr.SEQUENCE_MT = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.COUNTRY,TPend.LE_BOOK, " + 
			"TPend.BS_GL,TPend.DR_CR_MAPPING,TPend.PL_GL_START,TPend.PL_GL_END,TPend.ACCRUAL_STATUS_NT, " + 
			"TPend.ACCRUAL_STATUS,TPend.SEQUENCE_MT,TPend.MERGE_STATUS_NT,TPend.MERGE_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, GC.GL_DESCRIPTION " +
			" From MERGE_TABLE_PEND TPend LEFT JOIN GL_CODES GC ON GC.COUNTRY = TPend.COUNTRY AND GC.LE_BOOK = TPend.LE_BOOK AND GC.VISION_GL = TPend.BS_GL " + 
			"Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ?  And TPend.BS_GL = ?  And TPend.DR_CR_MAPPING = ?  And TPend.ACCRUAL_STATUS = ?  And TPend.SEQUENCE_MT = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getBsGl());	//[BS_GL]
		objParams[3] = new String(dObj.getDrCrMapping());	//[DR_CR_MAPPING]
		objParams[4] = new Integer(dObj.getAccrualStatus());	//[ACCRUAL_STATUS]
		objParams[5] = new Integer(dObj.getSequenceMt());	//[SEQUENCE_MT]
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
	protected List<MergeTableVb> selectApprovedRecord(MergeTableVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MergeTableVb> doSelectPendingRecord(MergeTableVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "MergeTable";
		serviceDesc = CommonUtils.getResourceManger().getString("mergeTable");
		tableName = "MERGE_TABLE";
		childTableName = "MERGE_TABLE";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(MergeTableVb records){return records.getMergeStatus();}

	@Override
	protected void setStatus(MergeTableVb vObject,int status){vObject.setMergeStatus(status);}

	@Override
	protected int doInsertionAppr(MergeTableVb vObject){
		String query = "Insert Into MERGE_TABLE( " + 
		"COUNTRY, LE_BOOK, BS_GL, DR_CR_MAPPING, PL_GL_START, PL_GL_END, ACCRUAL_STATUS_NT, " + 
			" ACCRUAL_STATUS, SEQUENCE_MT, MERGE_STATUS_NT, MERGE_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getBsGl(),
			 vObject.getDrCrMapping(), vObject.getPlGlStart(), vObject.getPlGlEnd(), vObject.getAccrualStatusNt(),
			 vObject.getAccrualStatus(), vObject.getSequenceMt(), vObject.getMergeStatusNt(),
			 vObject.getMergeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MergeTableVb vObject){
		String query = "Insert Into MERGE_TABLE_PEND( " + 
		"COUNTRY, LE_BOOK, BS_GL, DR_CR_MAPPING, PL_GL_START, PL_GL_END, ACCRUAL_STATUS_NT, " + 
			" ACCRUAL_STATUS, SEQUENCE_MT, MERGE_STATUS_NT, MERGE_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getBsGl(),
			 vObject.getDrCrMapping(), vObject.getPlGlStart(), vObject.getPlGlEnd(), vObject.getAccrualStatusNt(),
			 vObject.getAccrualStatus(), vObject.getSequenceMt(), vObject.getMergeStatusNt(),
			 vObject.getMergeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(MergeTableVb vObject){
		String query = "Insert Into MERGE_TABLE_PEND( " + 
		"COUNTRY, LE_BOOK, BS_GL, DR_CR_MAPPING, PL_GL_START, PL_GL_END, ACCRUAL_STATUS_NT, " + 
			" ACCRUAL_STATUS, SEQUENCE_MT, MERGE_STATUS_NT, MERGE_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getBsGl(), 
			 vObject.getDrCrMapping(), vObject.getPlGlStart(), vObject.getPlGlEnd(), vObject.getAccrualStatusNt(), 
			 vObject.getAccrualStatus(), vObject.getSequenceMt(), vObject.getMergeStatusNt(), 
			 vObject.getMergeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(MergeTableVb vObject){
		String query = "Update MERGE_TABLE Set " + 
		"PL_GL_START = ?, PL_GL_END = ?, ACCRUAL_STATUS_NT = ?, MERGE_STATUS_NT = ?, MERGE_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And BS_GL = ? " +
		" And DR_CR_MAPPING = ? " +
		" And ACCRUAL_STATUS = ? " +
		" And SEQUENCE_MT = ? ";

		Object args[] = {vObject.getPlGlStart(), vObject.getPlGlEnd(), vObject.getAccrualStatusNt(),
		vObject.getMergeStatusNt(), vObject.getMergeStatus(), vObject.getRecordIndicatorNt(),
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		vObject.getCountry(), vObject.getLeBook(), vObject.getBsGl(), vObject.getDrCrMapping(), vObject.getAccrualStatus(), vObject.getSequenceMt()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MergeTableVb vObject){
		String query = "Update MERGE_TABLE_PEND Set " + 
		"PL_GL_START = ?, PL_GL_END = ?, ACCRUAL_STATUS_NT = ?, MERGE_STATUS_NT = ?, MERGE_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And BS_GL = ? " +
		" And DR_CR_MAPPING = ? " +
		" And ACCRUAL_STATUS = ? " +
		" And SEQUENCE_MT = ? ";

		Object args[] = {vObject.getPlGlStart(), vObject.getPlGlEnd(), vObject.getAccrualStatusNt(),
		vObject.getMergeStatusNt(), vObject.getMergeStatus(), vObject.getRecordIndicatorNt(),
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		vObject.getCountry(), vObject.getLeBook(), vObject.getBsGl(), vObject.getDrCrMapping(), vObject.getAccrualStatus(), vObject.getSequenceMt()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MergeTableVb vObject){
		String query = "Delete From MERGE_TABLE Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"BS_GL = ? AND " + 
		"DR_CR_MAPPING = ? AND " + 
		"ACCRUAL_STATUS = ? AND " + 
		"SEQUENCE_MT = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getBsGl(), 
			 vObject.getDrCrMapping(), vObject.getAccrualStatus(), vObject.getSequenceMt()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MergeTableVb vObject){
		String query = "Delete From MERGE_TABLE_PEND Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"BS_GL = ? AND " +
		"DR_CR_MAPPING = ? AND " + 
		"ACCRUAL_STATUS = ? AND " + 
		"SEQUENCE_MT = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getBsGl(), 
			 vObject.getDrCrMapping(), vObject.getAccrualStatus(), vObject.getSequenceMt()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(MergeTableVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " BS_GL:" + vObject.getBsGl();
			strErrMsg =  strErrMsg + " DR_CR_MAPPING:" + vObject.getDrCrMapping();
			strErrMsg =  strErrMsg + " ACCRUAL_STATUS:" + vObject.getAccrualStatus();
			strErrMsg =  strErrMsg + " SEQUENCE_MT:" + vObject.getSequenceMt();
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
	protected String getAuditString(MergeTableVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getCountry() != null)
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLeBook() != null)
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getBsGl() != null)
				strAudit.append(vObject.getBsGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDrCrMapping() != null)
				strAudit.append(vObject.getDrCrMapping().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPlGlStart() != null)
				strAudit.append(vObject.getPlGlStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPlGlEnd() != null)
				strAudit.append(vObject.getPlGlEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAccrualStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAccrualStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getSequenceMt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMergeStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMergeStatus());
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
	public List<MergeTableVb> getBsGlDesc(MergeTableVb dObj)
	{
		List<MergeTableVb> collTemp = null;
		String query = "select GL_DESCRIPTION from GL_CODES where COUNTRY = '"+dObj.getCountry()+"' AND LE_BOOK = '"+dObj.getLeBook()+"' AND VISION_GL = '"+dObj.getBsGl()+"'";			
		try
		{
			collTemp = getJdbcTemplate().query(query, getDesciptionMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}
}
