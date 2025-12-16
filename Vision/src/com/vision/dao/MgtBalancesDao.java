package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.MgtBalancesVb;
import com.vision.vb.MgtDetailsVb;
import com.vision.vb.MgtHeadersVb;
public class MgtBalancesDao extends AbstractDao<MgtBalancesVb> {
	@Override
	protected void setServiceDefaults(){
		serviceName = "MgtBalances";
		serviceDesc = CommonUtils.getResourceManger().getString("mgtBalances");
		tableName = "MGT_HEADERS";
		childTableName = "MGT_BALANCES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MgtBalancesVb mgtBalancesVb = new MgtBalancesVb();
				mgtBalancesVb.setYear(rs.getString("YEAR"));
				mgtBalancesVb.setMgtReference(rs.getString("MGT_REFERENCE"));
				mgtBalancesVb.setMaSequence(rs.getString("MA_SEQUENCE"));
				mgtBalancesVb.setMonth(rs.getString("MONTH"));
				if(rs.getString("EOP_AMOUNT_LCY")!=null)
					mgtBalancesVb.setEopAmountLcy(rs.getString("EOP_AMOUNT_LCY"));
				else
					mgtBalancesVb.setEopAmountLcy("");
				if(rs.getString("AVG_AMOUNT_LCY") != null)
					mgtBalancesVb.setAvgAmountLcy(rs.getString("AVG_AMOUNT_LCY"));
				else
					mgtBalancesVb.setAvgAmountLcy("");
				if(rs.getString("PL_AMOUNT_LCY") != null)
					mgtBalancesVb.setPlAmountLcy(rs.getString("PL_AMOUNT_LCY"));
				else
					mgtBalancesVb.setPlAmountLcy("");
				if(rs.getString("POOL_AMOUNT_LCY") != null)
					mgtBalancesVb.setPoolAmountLcy(rs.getString("POOL_AMOUNT_LCY"));
				else
					mgtBalancesVb.setPoolAmountLcy("");
				if(rs.getString("TAX_AMOUNT_LCY")!=null)
					mgtBalancesVb.setTaxAmountLcy(rs.getString("TAX_AMOUNT_LCY"));
				else
					mgtBalancesVb.setTaxAmountLcy("");
				mgtBalancesVb.setEopAmount(rs.getString("EOP_AMOUNT"));
				mgtBalancesVb.setAvgAmount(rs.getString("AVG_AMOUNT"));
				mgtBalancesVb.setPlAmount(rs.getString("PL_AMOUNT"));
				mgtBalancesVb.setPoolAmount(rs.getString("POOL_AMOUNT"));
				mgtBalancesVb.setTaxAmount(rs.getString("TAX_AMOUNT"));
				mgtBalancesVb.setMgtBalancesStatusNt(rs.getInt("MGT_BALANCES_STATUS_NT"));
				mgtBalancesVb.setMgtBalancesStatus(rs.getInt("MGT_BALANCES_STATUS"));
				mgtBalancesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mgtBalancesVb.setMaker(rs.getInt("MAKER"));
				mgtBalancesVb.setVerifier(rs.getInt("VERIFIER"));
				mgtBalancesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mgtBalancesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mgtBalancesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mgtBalancesVb;
			}
		};
		return mapper;
	}
	public RowMapper getPgnRowMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MgtBalancesVb mgtBalancesVb = new MgtBalancesVb();
				mgtBalancesVb.setActionId(rs.getString("ACTION_ID"));
				mgtBalancesVb.setYear(rs.getString("YEAR"));
				mgtBalancesVb.setMgtReference(rs.getString("MGT_REFERENCE"));
				mgtBalancesVb.setMaSequence(rs.getString("MA_SEQUENCE"));
				mgtBalancesVb.setMonth(rs.getString("MONTH"));
				if(rs.getString("EOP_AMOUNT_LCY")!=null)
					mgtBalancesVb.setEopAmountLcy(rs.getString("EOP_AMOUNT_LCY"));
				else
					mgtBalancesVb.setEopAmountLcy("");
				if(rs.getString("AVG_AMOUNT_LCY") != null)
					mgtBalancesVb.setAvgAmountLcy(rs.getString("AVG_AMOUNT_LCY"));
				else
					mgtBalancesVb.setAvgAmountLcy("");
				if(rs.getString("PL_AMOUNT_LCY") != null)
					mgtBalancesVb.setPlAmountLcy(rs.getString("PL_AMOUNT_LCY"));
				else
					mgtBalancesVb.setPlAmountLcy("");
				if(rs.getString("POOL_AMOUNT_LCY") != null)
					mgtBalancesVb.setPoolAmountLcy(rs.getString("POOL_AMOUNT_LCY"));
				else
					mgtBalancesVb.setPoolAmountLcy("");
				if(rs.getString("TAX_AMOUNT_LCY")!=null)
					mgtBalancesVb.setTaxAmountLcy(rs.getString("TAX_AMOUNT_LCY"));
				else
					mgtBalancesVb.setTaxAmountLcy("");
				mgtBalancesVb.setEopAmount(rs.getString("EOP_AMOUNT"));
				mgtBalancesVb.setAvgAmount(rs.getString("AVG_AMOUNT"));
				mgtBalancesVb.setPlAmount(rs.getString("PL_AMOUNT"));
				mgtBalancesVb.setPoolAmount(rs.getString("POOL_AMOUNT"));
				mgtBalancesVb.setTaxAmount(rs.getString("TAX_AMOUNT"));
				mgtBalancesVb.setMgtBalancesStatusNt(rs.getInt("MGT_BALANCES_STATUS_NT"));
				mgtBalancesVb.setMgtBalancesStatus(rs.getInt("MGT_BALANCES_STATUS"));
				mgtBalancesVb.setMaker(rs.getInt("MAKER"));
				mgtBalancesVb.setVerifier(rs.getInt("VERIFIER"));
				mgtBalancesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mgtBalancesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mgtBalancesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws java.sql.SQLException {
				MgtBalancesVb mgtBalancesVb = new MgtBalancesVb();
				mgtBalancesVb.setYear(rs.getString("YEAR"));
				mgtBalancesVb.setMgtReference(rs.getString("MGT_REFERENCE"));
				mgtBalancesVb.setMaSequence(rs.getString("MA_SEQUENCE"));
				mgtBalancesVb.setMonth(rs.getString("MONTH"));
				if(rs.getString("EOP_AMOUNT_LCY")!=null)
					mgtBalancesVb.setEopAmountLcy(rs.getString("EOP_AMOUNT_LCY"));
				else
					mgtBalancesVb.setEopAmountLcy("");
				if(rs.getString("AVG_AMOUNT_LCY") != null)
					mgtBalancesVb.setAvgAmountLcy(rs.getString("AVG_AMOUNT_LCY"));
				else
					mgtBalancesVb.setAvgAmountLcy("");
				if(rs.getString("PL_AMOUNT_LCY") != null)
					mgtBalancesVb.setPlAmountLcy(rs.getString("PL_AMOUNT_LCY"));
				else
					mgtBalancesVb.setPlAmountLcy("");
				if(rs.getString("POOL_AMOUNT_LCY") != null)
					mgtBalancesVb.setPoolAmountLcy(rs.getString("POOL_AMOUNT_LCY"));
				else
					mgtBalancesVb.setPoolAmountLcy("");
				if(rs.getString("TAX_AMOUNT_LCY")!=null)
					mgtBalancesVb.setTaxAmountLcy(rs.getString("TAX_AMOUNT_LCY"));
				else
					mgtBalancesVb.setTaxAmountLcy("");
				mgtBalancesVb.setEopAmount(rs.getString("EOP_AMOUNT"));
				mgtBalancesVb.setAvgAmount(rs.getString("AVG_AMOUNT"));
				mgtBalancesVb.setPlAmount(rs.getString("PL_AMOUNT"));
				mgtBalancesVb.setPoolAmount(rs.getString("POOL_AMOUNT"));
				mgtBalancesVb.setTaxAmount(rs.getString("TAX_AMOUNT"));
				mgtBalancesVb.setMgtBalancesStatusNt(rs.getInt("MGT_BALANCES_STATUS_NT"));
				mgtBalancesVb.setMgtBalancesStatus(rs.getInt("MGT_BALANCES_STATUS"));
				mgtBalancesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mgtBalancesVb.setMaker(rs.getInt("MAKER"));
				mgtBalancesVb.setVerifier(rs.getInt("VERIFIER"));
				mgtBalancesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mgtBalancesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mgtBalancesVb;
			}
		};
		return mapper;
	}
	public List<MgtBalancesVb> getQueryResultsForReview(MgtBalancesVb dObj, int intStatus){
		List<MgtBalancesVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select TAppr.YEAR," +
			"TAppr.MGT_REFERENCE, TAppr.MA_SEQUENCE, TAppr.MONTH," +
			"TAppr.EOP_AMOUNT_LCY, TAppr.AVG_AMOUNT_LCY, TAppr.PL_AMOUNT_LCY," +
			"TAppr.POOL_AMOUNT_LCY, TAppr.TAX_AMOUNT_LCY, TAppr.EOP_AMOUNT," +
			"TAppr.AVG_AMOUNT, TAppr.PL_AMOUNT, TAppr.POOL_AMOUNT," +
			"TAppr.TAX_AMOUNT, TAppr.MGT_BALANCES_STATUS_NT," +
			"TAppr.MGT_BALANCES_STATUS," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS,0 AS RECORD_INDICATOR," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_BALANCES TAppr WHERE TAppr.YEAR = ? AND TAppr.MGT_REFERENCE = ? AND TAppr.MA_SEQUENCE = ? AND TAppr.MONTH = ?");
		String strQueryPend = new String("Select TPend.YEAR," +
			"TPend.MGT_REFERENCE, TPend.MA_SEQUENCE, TPend.MONTH," +
			"TPend.EOP_AMOUNT_LCY, TPend.AVG_AMOUNT_LCY, TPend.PL_AMOUNT_LCY," +
			"TPend.POOL_AMOUNT_LCY, TPend.TAX_AMOUNT_LCY, TPend.EOP_AMOUNT," +
			"TPend.AVG_AMOUNT, TPend.PL_AMOUNT, TPend.POOL_AMOUNT," +
			"TPend.TAX_AMOUNT, TPend.MGT_BALANCES_STATUS_NT," +
			"TPend.MGT_BALANCES_STATUS, CASE WHEN (SELECT COUNT(1) FROM MGT_BALANCES WHERE YEAR = TPend.YEAR AND MGT_REFERENCE = TPend.MGT_REFERENCE AND MA_SEQUENCE=TPend.MA_SEQUENCE AND MONTH=TPend.MONTH)=1 THEN 1"+
			" ELSE 2 END AS RECORD_INDICATOR,"+
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, " +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_BALANCES_PEND TPend WHERE TPend.YEAR = ? AND TPend.MGT_REFERENCE = ? AND TPend.MA_SEQUENCE = ? AND TPend.MONTH = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());
		objParams[1] = new String(dObj.getMgtReference());
		objParams[2] = new Integer(dObj.getMaSequence());
		objParams[3] = new String(dObj.getMonth());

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
			logger.error("Error: getQueryResultsForReview Exception :   ");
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
	public List<MgtBalancesVb> getQueryResultsForBalances(MgtBalancesVb dObj, String startSeq, String endSeq)
	{

		List<MgtBalancesVb> collTemp = null;
		Vector<Object> vect = new Vector<Object>();
		Object objParams[] = null;
		int Ctr = 0;
		int Ctr2 = 0;
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
			"TAppr.MGT_REFERENCE, TAppr.MA_SEQUENCE, TAppr.MONTH," +
			"TAppr.EOP_AMOUNT_LCY, TAppr.AVG_AMOUNT_LCY, TAppr.PL_AMOUNT_LCY," +
			"TAppr.POOL_AMOUNT_LCY, TAppr.TAX_AMOUNT_LCY,RTRIM(LTRIM(format(TAppr.EOP_AMOUNT,'N2'))) EOP_AMOUNT," +
			"RTRIM(LTRIM(format(TAppr.AVG_AMOUNT,'N2'))) AVG_AMOUNT, RTRIM(LTRIM(format(TAppr.PL_AMOUNT,'N2'))) PL_AMOUNT, RTRIM(LTRIM(format(TAppr.POOL_AMOUNT,'N2'))) POOL_AMOUNT," +
			"RTRIM(LTRIM(format(TAppr.TAX_AMOUNT,'N2'))) TAX_AMOUNT, TAppr.MGT_BALANCES_STATUS_NT," +
			"TAppr.MGT_BALANCES_STATUS," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS,0 AS RECORD_INDICATOR," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_BALANCES TAppr  Where Not Exists (Select 'X' From MGT_BALANCES_PEND TPend Where TPend.YEAR = TAppr.YEAR" +
			" And TPend.MGT_REFERENCE = TAppr.MGT_REFERENCE And TPend.MA_SEQUENCE = TAppr.MA_SEQUENCE And TPend.MONTH = TAppr.MONTH) AND NOT EXISTS" +
			" (Select 'X' From MGT_BALANCES_PGN TPgn Where TPgn.YEAR = TAppr.YEAR" +
			" And TPgn.MGT_REFERENCE = TAppr.MGT_REFERENCE And TPgn.MA_SEQUENCE = TAppr.MA_SEQUENCE And TPgn.MONTH = TAppr.MONTH AND TPgn.ACTION_ID = ?) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
			"TPend.MGT_REFERENCE, TPend.MA_SEQUENCE, TPend.MONTH," +
			"TPend.EOP_AMOUNT_LCY, TPend.AVG_AMOUNT_LCY, TPend.PL_AMOUNT_LCY," +
			"TPend.POOL_AMOUNT_LCY, TPend.TAX_AMOUNT_LCY,RTRIM(LTRIM(format(TPend.EOP_AMOUNT,'N2'))) EOP_AMOUNT," +
			"RTRIM(LTRIM(format(TPend.AVG_AMOUNT,'N2'))) AVG_AMOUNT, RTRIM(LTRIM(format(TPend.PL_AMOUNT,'N2'))) PL_AMOUNT, RTRIM(LTRIM(format(TPend.POOL_AMOUNT,'N2'))) POOL_AMOUNT," +
			"RTRIM(LTRIM(format(TPend.TAX_AMOUNT,'N2'))) TAX_AMOUNT, TPend.MGT_BALANCES_STATUS_NT," +
			"TPend.MGT_BALANCES_STATUS," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"CASE WHEN (SELECT COUNT(1) FROM MGT_BALANCES WHERE YEAR = TPend.YEAR AND MGT_REFERENCE = TPend.MGT_REFERENCE AND MA_SEQUENCE=TPend.MA_SEQUENCE AND MONTH=TPend.MONTH)=1 THEN 1"+
			" ELSE 2"+
			" END AS RECORD_INDICATOR,"+
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_BALANCES_PEND TPend WHERE NOT EXISTS (Select 'X' From MGT_BALANCES_PGN TPgn Where TPgn.YEAR = TPend.YEAR" +
			" And TPgn.MGT_REFERENCE = TPend.MGT_REFERENCE And TPgn.MA_SEQUENCE = TPend.MA_SEQUENCE And TPgn.MONTH = TPend.MONTH AND TPgn.ACTION_ID = ? ) ");
		StringBuffer strBufferPgn = new StringBuffer("Select TPgn.YEAR," +
			"TPgn.MGT_REFERENCE, TPgn.MA_SEQUENCE, TPgn.MONTH," +
			"TPgn.EOP_AMOUNT_LCY, TPgn.AVG_AMOUNT_LCY, TPgn.PL_AMOUNT_LCY," +
			"TPgn.POOL_AMOUNT_LCY, TPgn.TAX_AMOUNT_LCY,RTRIM(LTRIM(format(TPgn.EOP_AMOUNT,'N2'))) EOP_AMOUNT," +
			"RTRIM(LTRIM(format(TPgn.AVG_AMOUNT,'N2'))) AVG_AMOUNT, RTRIM(LTRIM(format(TPgn.PL_AMOUNT,'N2'))) PL_AMOUNT, RTRIM(LTRIM(format(TPgn.POOL_AMOUNT,'N2'))) POOL_AMOUNT," +
			"RTRIM(LTRIM(format(TPgn.TAX_AMOUNT,'N2'))) TAX_AMOUNT, TPgn.MGT_BALANCES_STATUS_NT," +
			"TPgn.MGT_BALANCES_STATUS," +
			"TPgn.MAKER, TPgn.VERIFIER, 0 AS INTERNAL_STATUS," +
			"0 AS RECORD_INDICATOR,"+
			"Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_BALANCES_PGN TPgn  Where TPgn.ACTION_ID = ?");
		try
		{

			vect.addElement(dObj.getActionId());
			//check if the column [MGT_BALANCES_STATUS] should be included in the query

			//check if the column [YEAR] should be included in the query
			vect.addElement(new Integer(dObj.getYear()));
			CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			CommonUtils.addToQuery("TPgn.YEAR = ?", strBufferPgn);
			

			//check if the column [MGT_REFERENCE] should be included in the query

			vect.addElement(dObj.getMgtReference());
			CommonUtils.addToQuery("TAppr.MGT_REFERENCE = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.MGT_REFERENCE = ?", strBufPending);
			CommonUtils.addToQuery("TPgn.MGT_REFERENCE = ?", strBufferPgn);

			//check if the column [MA_SEQUENCE] should be included in the query
			CommonUtils.addToQuery("TAppr.MA_SEQUENCE BETWEEN "+startSeq+" AND "+endSeq+"", strBufApprove);
			CommonUtils.addToQuery("TPend.MA_SEQUENCE BETWEEN "+startSeq+" AND "+endSeq+"", strBufPending);
			CommonUtils.addToQuery("TPgn.MA_SEQUENCE BETWEEN "+startSeq+" AND "+endSeq+"", strBufferPgn);

			// Now the vector is ready with the values.  Create an object array and insert the values into it
			objParams = new Object[vect.size()*3];
			for(Ctr=0; Ctr < vect.size(); Ctr++)
				objParams[Ctr] = (Object) vect.elementAt(Ctr);

			//Same set of parameters are needed for the Pending table query too
			//So add another set of similar values to the objects array

			strBufferPgn.append(" Order By YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH");
			
					
			//Same set of parameters are needed for the Pending table query too
			//So add another set of similar values to the objects array
			for(Ctr2=0 ; Ctr2 < vect.size(); Ctr2++, Ctr++)
				objParams[Ctr] = (Object) vect.elementAt(Ctr2);
			for(Ctr2=0 ; Ctr2 < vect.size(); Ctr2++, Ctr++)
				objParams[Ctr] = (Object) vect.elementAt(Ctr2);
				
			logger.info("Executing pending query");
			collTemp = getJdbcTemplate().query(strBufApprove.toString() + " Union " + strBufPending.toString() + " Union " + strBufferPgn.toString(),objParams,getQueryPopupMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strBufApprove == null) ? "Approve query is Null" : strBufApprove));
			logger.error(((strBufPending == null) ? "Pending query is Null" : strBufPending));
			logger.error(((strBufferPgn == null) ? "PGN query is Null" : strBufferPgn));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	
	protected List<MgtBalancesVb> selectPgnRecord(MgtBalancesVb vObject){
		Vector vect = new Vector();
		StringBuffer strBufferPgn = new StringBuffer("Select ACTION_ID, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY,"
				+" AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT,"
				+" PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS,"
				+" MAKER, VERIFIER, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') AS DATE_LAST_MODIFIED, "
				+" Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') AS DATE_CREATION " 
				+" From MGT_BALANCES_PGN Where ACTION_ID=? AND YEAR = ? AND MGT_REFERENCE = ? AND MA_SEQUENCE = ? AND MONTH = ?");
		try
		{
			vect.addElement(vObject.getActionId());
			vect.addElement(new Integer(vObject.getYear()));
			vect.addElement(vObject.getMgtReference());
			vect.addElement(vObject.getMaSequence());
			vect.addElement(new Integer(vObject.getMonth()));
			return getJdbcTemplate().query(strBufferPgn.toString(), (Object[])vect.toArray(new Object[vect.size()]) , getPgnRowMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufferPgn==null)? "strBufferPgn is Null":strBufferPgn.toString()));
			if (vect != null)
				for(int i=0 ; i< vect.size(); i++)
					logger.error("objParams[" + i + "]" + vect.get(i).toString());
			return null;
		}
	}
	public int getCountOfUnauthorizedBalances(MgtHeadersVb vObject) {
		setServiceDefaults();
		String query = "SELECT COUNT('X') FROM MGT_BALANCES_PEND WHERE YEAR = ? AND MGT_REFERENCE = ?";
		Object objParams[] = {vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().queryForInt(query, objParams);
	}

	public int countOfBalancesByMaker(MgtHeadersVb vObject) {
		setServiceDefaults();
		String query = "SELECT COUNT('X') FROM MGT_BALANCES_PEND TPEND WHERE  TPEND.YEAR =? AND TPEND.MGT_REFERENCE=? AND TPEND.MAKER=?";
		Object objParams[] = {vObject.getYear(), vObject.getMgtReference(), getIntCurrentUserId()};
		return getJdbcTemplate().queryForInt(query, objParams);
	}
	public int countOfAuthorizedBalances(MgtHeadersVb vObject) {
		setServiceDefaults();
		String query = "SELECT COUNT('X') FROM MGT_BALANCES TAPPR WHERE TAPPR.YEAR =? AND TAPPR.MGT_REFERENCE=? AND NOT EXISTS" +
				" (SELECT 'X' FROM MGT_BALANCES_PEND TPEND WHERE TAPPR.YEAR = TPEND.YEAR AND TAPPR.MGT_REFERENCE = TPEND.MGT_REFERENCE " +
				"AND TPEND.MONTH = TAPPR.MONTH)";
		Object objParams[] = {vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().queryForInt(query, objParams);
	}
	public int countTotalBalances(MgtHeadersVb vObject) {
		setServiceDefaults();
		String query = "SELECT sum(fci.CNT) FROM (SELECT count_big('X') AS CNT FROM MGT_BALANCES  AS TAPPR"+
				" WHERE TAPPR.YEAR = ? AND TAPPR.MGT_REFERENCE = ? AND NOT EXISTS (SELECT 'X' AS expr"+
				" 	FROM MGT_BALANCES_PEND  AS TPEND WHERE TPEND.YEAR = TAPPR.YEAR AND TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE AND"+ 
				" TPEND.MA_SEQUENCE = TAPPR.MA_SEQUENCE AND TPEND.MONTH = TAPPR.MONTH)"+
				" UNION SELECT count_big('X') AS CNT FROM MGT_BALANCES_PEND  AS TPEND"+ 
				" WHERE TPEND.YEAR = ? AND TPEND.MGT_REFERENCE = ? )  AS fci ";
		Object objParams[] = {vObject.getYear(), vObject.getMgtReference(),vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().queryForInt(query, objParams);
	}
	protected int doInsertPendAndAppRecordsToPgn(MgtDetailsVb vObject){
		String query = "INSERT INTO MGT_BALANCES_PGN SELECT ACTION_ID, YEAR, MGT_REFERENCE, MA_SEQUENCE,MONTH, EOP_AMOUNT_LCY, AVG_AMOUNT_LCY," +
				"PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT," +
				"MGT_BALANCES_STATUS, MAKER, VERIFIER, DATE_LAST_MODIFIED, DATE_CREATION FROM (SELECT ? AS ACTION_ID, YEAR, MGT_REFERENCE, " +
				"MA_SEQUENCE,MONTH,EOP_AMOUNT_LCY,AVG_AMOUNT_LCY,PL_AMOUNT_LCY,POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT," +
				"PL_AMOUNT,POOL_AMOUNT,TAX_AMOUNT,MGT_BALANCES_STATUS_NT ,MGT_BALANCES_STATUS,? AS MAKER, VERIFIER, GetDate() AS DATE_LAST_MODIFIED," +
				"DATE_CREATION FROM MGT_BALANCES_PEND TPEND WHERE TPEND.YEAR = ? AND TPEND.MGT_REFERENCE = ? AND TPEND.MA_SEQUENCE  = ? "+
				"UNION ALL SELECT ? AS ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,MONTH,EOP_AMOUNT_LCY,AVG_AMOUNT_LCY,PL_AMOUNT_LCY,POOL_AMOUNT_LCY, "+
				"TAX_AMOUNT_LCY,EOP_AMOUNT,AVG_AMOUNT,PL_AMOUNT,POOL_AMOUNT,TAX_AMOUNT,MGT_BALANCES_STATUS_NT ,MGT_BALANCES_STATUS, ? AS MAKER, "+
				"VERIFIER, GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION FROM MGT_BALANCES TAPPR WHERE NOT EXISTS " +
				"(SELECT 'X' FROM MGT_BALANCES_PEND TPEND WHERE TAPPR.YEAR = TPEND.YEAR AND TAPPR.MGT_REFERENCE = TPEND.MGT_REFERENCE " +
				"AND TAPPR.MA_SEQUENCE  = TPEND.MA_SEQUENCE AND TAPPR.MONTH = TPEND.MONTH) AND TAPPR.YEAR = ? AND TAPPR.MGT_REFERENCE = ? " +
				"AND TAPPR.MA_SEQUENCE  = ? ) TPEND WHERE  NOT EXISTS (SELECT 'X' FROM MGT_BALANCES_PGN TPGN WHERE TPEND.YEAR = TPGN.YEAR " +
				"AND TPEND.MGT_REFERENCE = TPGN.MGT_REFERENCE AND TPEND.MA_SEQUENCE  = TPGN.MA_SEQUENCE AND TPEND.MONTH = TPGN.MONTH " +
				"AND TPGN.ACTION_ID=?)  AND TPEND.YEAR = ? AND TPEND.MGT_REFERENCE = ? AND TPEND.MA_SEQUENCE  = ?";
		Object args[] = {vObject.getActionId(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence(), 
				vObject.getActionId(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence(),   
				vObject.getActionId(), vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}
	
	public List<String> getDistinctMonthsHavingBalForSeq(MgtDetailsVb vObjHeadersVb, String maSequence){
		List<String> collTemp = new ArrayList<String>(0);
		final int intKeyFieldsCount = 4;
		String strQuery = new String("SELECT DISTINCT MONTH "+
		" FROM MGT_BALANCES TAPPR WHERE TAPPR.MGT_REFERENCE = ? AND TAPPR.YEAR=? AND TAPPR.MA_SEQUENCE IN ("+maSequence+") AND NOT EXISTS " +
		" (SELECT 'X' FROM MGT_BALANCES_PEND TPEND WHERE TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE AND TPEND.YEAR=TAPPR.YEAR AND TPEND.MA_SEQUENCE=TAPPR.MA_SEQUENCE" +
		" AND TAPPR.MONTH=TPEND.MONTH)"+
		" UNION SELECT DISTINCT MONTH FROM MGT_BALANCES_PEND TPEND WHERE TPEND.MGT_REFERENCE = ? AND TPEND.YEAR=? AND TPEND.MA_SEQUENCE IN ("+maSequence+")");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObjHeadersVb == null ){
			return collTemp;
		}
		objParams[0] = vObjHeadersVb.getMgtReference();
		objParams[1] = vObjHeadersVb.getYear();
		objParams[2] = vObjHeadersVb.getMgtReference();
		objParams[3] = vObjHeadersVb.getYear();
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return rs.getString("MONTH");
			}
		};
		List<String> lResult = getJdbcTemplate().query(strQuery, objParams, mapper);
		if(collTemp == null)
			return collTemp;
		return  lResult;
	}
	public List<String> getSequencesFromBalForMonth(MgtBalancesVb lDetailsVb, String strMonths){
		List<String> collTemp = new ArrayList<String>(0);
		final int intKeyFieldsCount = 4;
		String strQuery = new String("SELECT DISTINCT MA_SEQUENCE FROM MGT_BALANCES TAPPR WHERE TAPPR.MGT_REFERENCE = ? AND TAPPR.YEAR=? AND" +
			" TAPPR.MONTH IN ("+strMonths+") AND NOT EXISTS " +
			" (SELECT 'X' FROM MGT_BALANCES_PEND TPEND WHERE TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE AND TPEND.YEAR=TAPPR.YEAR " +
			" AND TPEND.MA_SEQUENCE = TAPPR.MA_SEQUENCE AND TAPPR.MONTH = TPEND.MONTH)"+
			" UNION SELECT DISTINCT MA_SEQUENCE FROM MGT_BALANCES_PEND TPEND WHERE TPEND.MGT_REFERENCE = ? AND TPEND.YEAR = ? AND TPEND.MONTH IN ("+strMonths+")");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(lDetailsVb == null || strMonths == null || strMonths.isEmpty()){
			return collTemp;
		}
		objParams[0] =lDetailsVb.getMgtReference();
		objParams[1] =lDetailsVb.getYear();
		objParams[2] =lDetailsVb.getMgtReference();
		objParams[3] =lDetailsVb.getYear();
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return rs.getString("MA_SEQUENCE");
			}
		};
		List<String> lResult = getJdbcTemplate().query(strQuery, objParams, mapper);
		if(collTemp == null)
			return collTemp;
		return  lResult;
	}
	public List<MgtBalancesVb> getAuthorizationStatusAndVerifier(MgtHeadersVb vObDlyVb){
		List<MgtBalancesVb> collTemp = new ArrayList<MgtBalancesVb>(0);
		final int intKeyFieldsCount = 2;
		String strQuery = new String("SELECT MGT_BALANCES_STATUS,MONTH,VERIFIER FROM MGT_BALANCES TAPPR WHERE YEAR =? AND MGT_REFERENCE=? AND NOT EXISTS " +
				"(SELECT 'X' FROM MGT_BALANCES_PEND TPEND WHERE TPEND.YEAR = TAPPR.YEAR AND TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE " +
				"AND TPEND.MA_SEQUENCE=TAPPR.MA_SEQUENCE AND TPEND.MONTH=TAPPR.MONTH) GROUP BY MONTH,MGT_BALANCES_STATUS,VERIFIER ORDER BY MONTH,MGT_BALANCES_STATUS,VERIFIER");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(!ValidationUtil.isValidId(vObDlyVb.getYear()) || "0".equalsIgnoreCase(vObDlyVb.getYear()) || !ValidationUtil.isValid(vObDlyVb.getMgtReference()))
			return collTemp;
  
		objParams[0] = vObDlyVb.getYear();
		objParams[1] = vObDlyVb.getMgtReference();
		RowMapper lRowMapper = new RowMapper(){
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					MgtBalancesVb mgtBalances = new MgtBalancesVb();
					mgtBalances.setMgtBalancesStatus(rs.getInt("MGT_BALANCES_STATUS"));
					mgtBalances.setMonth(rs.getString("MONTH"));
					mgtBalances.setVerifier(rs.getInt("VERIFIER"));
					return mgtBalances;
				}
			};
			
		List<MgtBalancesVb> lResult = getJdbcTemplate().query(strQuery, objParams, lRowMapper);
		if(lResult == null)
			return collTemp;
		return lResult;
	}
	public Map<String, String> countOfBalancesByMakerOnMonth(MgtHeadersVb vObject){
		
		Map<String, String> collTemp = new HashMap<String, String>(0);
		final int intKeyFieldsCount = 3;
		setServiceDefaults();
		String strQuery = new String("SELECT COUNT(1) AS COUNT,MONTH FROM MGT_BALANCES_PEND TPEND WHERE YEAR =? AND MGT_REFERENCE=? AND MAKER !=? " +
				" GROUP BY YEAR,MGT_REFERENCE,MONTH ");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(!ValidationUtil.isValidId(vObject.getYear()) || "0".equalsIgnoreCase(vObject.getYear()) 
					|| !ValidationUtil.isValidId(vObject.getMgtReference()) || getIntCurrentUserId() == 0){
			return collTemp;
		}
		objParams[0] = vObject.getYear();
		objParams[1] = vObject.getMgtReference();
		objParams[2] = getIntCurrentUserId();
		
		ResultSetExtractor lRse = new ResultSetExtractor(){
			public Object extractData(ResultSet rs) throws SQLException, DataAccessException {
				Map<String,String> result = new HashMap<String, String>(30);
				while(rs.next()){
					result.put("KEY_"+rs.getString("MONTH"), rs.getString("COUNT"));
				}
				return result;
			}
		};
		Map<String, String> lResult = (Map<String, String>) getJdbcTemplate().query(strQuery, objParams, lRse);
		if(lResult == null || lResult.isEmpty())
			return collTemp;
		return lResult;
		//SELECT COUNT(1) FROM MGT_BALANCES_PEND WHERE MAKER=1007 AND YEAR =2008 AND MGT_REFERENCE='M001'
	}
	public Map<String, String> countOfUnauthorizedBalancesByMonth(MgtHeadersVb vObject){
		Map<String, String> collTemp = new HashMap<String, String>(0);
		final int intKeyFieldsCount = 2;
		String strQuery = new String("SELECT MONTH,COUNT(1) AS COUNT FROM MGT_BALANCES_PEND TPEND WHERE YEAR =? AND MGT_REFERENCE=? " +
				"  GROUP BY MONTH ");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(!ValidationUtil.isValidId(vObject.getYear()) || "0".equalsIgnoreCase(vObject.getYear()) 
				|| !ValidationUtil.isValidId(vObject.getMgtReference())){
			return collTemp;
		}

		objParams[0] = vObject.getYear();
		objParams[1] = vObject.getMgtReference();

		ResultSetExtractor lRse = new ResultSetExtractor(){
			public Object extractData(ResultSet rs) throws SQLException, DataAccessException {
				Map<String,String> result = new HashMap<String, String>(30);
				while(rs.next()){
					result.put("KEY_"+rs.getString("MONTH"), rs.getString("COUNT"));
				}
				return result;
			}
		};
		Map<String, String> lResult = (Map<String, String>) getJdbcTemplate().query(strQuery, objParams, lRse);
		if(lResult == null || lResult.isEmpty())
			return collTemp;
		return lResult;
	}
	public Map<String, String> getCurrentYearAndMonth()
	{
		Map<String, String> collTemp = new HashMap<String, String>(0);
		final int intKeyFieldsCount = 0; // LegalVehicleDesc  LV_DESCRIPTION
		String strQuery = new String("SELECT VARIABLE,VALUE FROM VISION_VARIABLES WHERE VARIABLE = 'CURRENT_YEAR' OR VARIABLE = 'CURRENT_MONTH'"); // Legal_Vehicles   LEGAL_VEHICLE  LV_DESCRIPTION 
		Object objParams[] = new Object[intKeyFieldsCount];

		ResultSetExtractor lRse = new ResultSetExtractor(){
			public Object extractData(ResultSet rs) throws SQLException, DataAccessException {
				Map<String,String> result = new HashMap<String, String>(30);
				while(rs.next()){
					result.put(rs.getString("VARIABLE"), rs.getString("VALUE"));
				}
				return result;
			}
		};
		Map<String, String> lResult = (Map<String, String>) getJdbcTemplate().query(strQuery, objParams, lRse);
		if(lResult == null || lResult.isEmpty())
			return collTemp;
		return lResult;
	}
	protected int insertPendAndAppBalToPgnByMonths(MgtBalancesVb  vObject){
		String query = "INSERT INTO MGT_BALANCES_PGN  SELECT ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,MONTH,EOP_AMOUNT_LCY," +
			"AVG_AMOUNT_LCY,PL_AMOUNT_LCY,POOL_AMOUNT_LCY, TAX_AMOUNT_LCY,EOP_AMOUNT,AVG_AMOUNT,PL_AMOUNT,POOL_AMOUNT,TAX_AMOUNT," +
			"MGT_BALANCES_STATUS_NT, MGT_BALANCES_STATUS,MAKER, VERIFIER,DATE_LAST_MODIFIED,DATE_CREATION  FROM " +
			"(SELECT ? AS ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,MONTH,EOP_AMOUNT_LCY,AVG_AMOUNT_LCY,PL_AMOUNT_LCY,POOL_AMOUNT_LCY, "+
			"TAX_AMOUNT_LCY,EOP_AMOUNT,AVG_AMOUNT,PL_AMOUNT,POOL_AMOUNT,TAX_AMOUNT,MGT_BALANCES_STATUS_NT, MGT_BALANCES_STATUS,? AS MAKER, VERIFIER, " +
			"GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION FROM MGT_BALANCES_PEND TPEND WHERE TPEND.YEAR = ? AND TPEND.MGT_REFERENCE  = ? " +
			"AND  TPEND.MONTH  = ? UNION ALL SELECT  ? AS ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,MONTH,EOP_AMOUNT_LCY,AVG_AMOUNT_LCY," +
			"PL_AMOUNT_LCY,POOL_AMOUNT_LCY, TAX_AMOUNT_LCY,EOP_AMOUNT,AVG_AMOUNT,PL_AMOUNT,POOL_AMOUNT,TAX_AMOUNT,MGT_BALANCES_STATUS_NT," +
			"MGT_BALANCES_STATUS,? AS MAKER,VERIFIER, GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION  FROM  MGT_BALANCES TAPPR WHERE NOT EXISTS " +
			"(SELECT  'X'  FROM MGT_BALANCES_PEND  TPEND  WHERE TAPPR.YEAR  =  TPEND.YEAR AND TAPPR.MGT_REFERENCE = TPEND.MGT_REFERENCE " +
			"AND TAPPR.MA_SEQUENCE = TPEND.MA_SEQUENCE  AND  TAPPR.MONTH  =  TPEND.MONTH)  AND  TAPPR.YEAR  =  ? AND TAPPR.MGT_REFERENCE  = ? " +
			"AND TAPPR.MONTH   = ?  ) TPEND WHERE NOT EXISTS (SELECT  'X' FROM MGT_BALANCES_PGN TPGN WHERE TPEND.YEAR = TPGN.YEAR AND " +
			"TPEND.MGT_REFERENCE = TPGN.MGT_REFERENCE AND TPEND.MA_SEQUENCE = TPGN.MA_SEQUENCE AND TPEND.MONTH = TPGN.MONTH AND TPGN.ACTION_ID=?) AND "+
			"TPEND.YEAR = ? AND TPEND.MGT_REFERENCE = ? AND TPEND.MONTH  = ?";
		Object args[] = {vObject.getActionId(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(), vObject.getMonth(), 
			vObject.getActionId(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(), vObject.getMonth(),   
			vObject.getActionId(), vObject.getYear(), vObject.getMgtReference(), vObject.getMonth()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertPendAndAppBalancesToUPL(MgtBalancesVb  vObject){
		String query = "INSERT INTO MGT_BALANCES_UPL(ACTION_ID,LINE_NUMBER, YEAR,MGT_REFERENCE,MA_SEQUENCE,MONTH,EOP_AMOUNT_LCY,AVG_AMOUNT_LCY,PL_AMOUNT_LCY,POOL_AMOUNT_LCY, "+
			" TAX_AMOUNT_LCY,EOP_AMOUNT,AVG_AMOUNT,PL_AMOUNT,POOL_AMOUNT,TAX_AMOUNT,MGT_BALANCES_STATUS_NT, MGT_BALANCES_STATUS,MAKER, "+
			" VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED,DATE_CREATION)  SELECT ACTION_ID,LINE_NUMBER, YEAR,MGT_REFERENCE,MA_SEQUENCE,MONTH,EOP_AMOUNT_LCY,AVG_AMOUNT_LCY,PL_AMOUNT_LCY,POOL_AMOUNT_LCY,  "+
			" TAX_AMOUNT_LCY,EOP_AMOUNT,AVG_AMOUNT,PL_AMOUNT,POOL_AMOUNT,TAX_AMOUNT,MGT_BALANCES_STATUS_NT, MGT_BALANCES_STATUS,MAKER, "+
			" VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED,DATE_CREATION  FROM (SELECT ? AS ACTION_ID,1 AS LINE_NUMBER, YEAR,MGT_REFERENCE,MA_SEQUENCE,MONTH, EOP_AMOUNT_LCY,AVG_AMOUNT_LCY, "+
			" PL_AMOUNT_LCY,POOL_AMOUNT_LCY, TAX_AMOUNT_LCY,EOP_AMOUNT,AVG_AMOUNT,PL_AMOUNT,POOL_AMOUNT,TAX_AMOUNT,MGT_BALANCES_STATUS_NT,  "+
			" MGT_BALANCES_STATUS,? AS MAKER, VERIFIER,INTERNAL_STATUS, GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION FROM MGT_BALANCES_PEND TPEND  "+
			" WHERE TPEND.YEAR = ? AND TPEND.MGT_REFERENCE  = ? AND  TPEND.MONTH  = ? UNION ALL SELECT  ? AS ACTION_ID, 1 AS LINE_NUMBER, YEAR, "+
			" MGT_REFERENCE,MA_SEQUENCE,MONTH,EOP_AMOUNT_LCY,AVG_AMOUNT_LCY,PL_AMOUNT_LCY,POOL_AMOUNT_LCY, "+
			" TAX_AMOUNT_LCY,EOP_AMOUNT,AVG_AMOUNT,PL_AMOUNT,POOL_AMOUNT,TAX_AMOUNT,MGT_BALANCES_STATUS_NT,MGT_BALANCES_STATUS, ? AS MAKER, VERIFIER, "+
			" INTERNAL_STATUS, GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION  FROM  MGT_BALANCES  TAPPR  WHERE  NOT EXISTS  "+
			" (SELECT 'X' FROM MGT_BALANCES_PEND  TPEND  WHERE TAPPR.YEAR  =  TPEND.YEAR AND "+
			" TAPPR.MGT_REFERENCE  = TPEND.MGT_REFERENCE AND TAPPR.MA_SEQUENCE = TPEND.MA_SEQUENCE AND  "+
			" TAPPR.MONTH  =  TPEND.MONTH)  AND  TAPPR.YEAR  =  ?  AND TAPPR.MGT_REFERENCE = ?  AND TAPPR.MONTH = ?) TPEND  "+
			" WHERE  NOT  EXISTS (SELECT  'X'  FROM  MGT_BALANCES_UPL  TPGN  WHERE  TPEND.YEAR  =  TPGN.YEAR  AND "+
			" TPEND.MGT_REFERENCE = TPGN.MGT_REFERENCE AND TPEND.MA_SEQUENCE = TPGN.MA_SEQUENCE  AND  "+
			" TPEND.MONTH  =  TPGN.MONTH  AND TPGN.ACTION_ID=?) AND TPEND.YEAR = ? AND TPEND.MGT_REFERENCE = ? AND TPEND.MONTH  = ?";

		Object args[] = {vObject.getActionId(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(), vObject.getMonth(), 
			vObject.getActionId(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(), vObject.getMonth(),   
			vObject.getActionId(), vObject.getYear(), vObject.getMgtReference(), vObject.getMonth()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertPgnRecord(MgtBalancesVb  vObject){
		String query = "Insert Into MGT_BALANCES_PGN (ACTION_ID, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, "+
			"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, "+
			"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, "+
			"MAKER, VERIFIER, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,  GetDate(), CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getActionId(), vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence(), vObject.getMonth(), 
			vObject.getEopAmountLcy(), vObject.getAvgAmountLcy(), vObject.getPlAmountLcy(), vObject.getPoolAmountLcy(), vObject.getTaxAmountLcy(),   
			vObject.getEopAmount(), vObject.getAvgAmount(), vObject.getPlAmount(), vObject.getPoolAmount(), vObject.getTaxAmount(), 
			vObject.getMgtBalancesStatusNt(), vObject.getMgtBalancesStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	protected int updatePgnRecord(MgtBalancesVb  vObject){
		String query = "Update MGT_BALANCES_PGN Set EOP_AMOUNT_LCY = ?, AVG_AMOUNT_LCY = ?, PL_AMOUNT_LCY = ?, "+
			"POOL_AMOUNT_LCY = ?, TAX_AMOUNT_LCY = ?, EOP_AMOUNT = ?, AVG_AMOUNT = ?, PL_AMOUNT = ?, "+
			"POOL_AMOUNT = ?, TAX_AMOUNT = ?, MGT_BALANCES_STATUS_NT = ?,  "+
			"MGT_BALANCES_STATUS = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate() "+
			"Where ACTION_ID= ? AND YEAR = ? AND MGT_REFERENCE = ? AND MA_SEQUENCE = ? AND MONTH = ?";

		Object args[] = { vObject.getEopAmountLcy(), vObject.getAvgAmountLcy(), vObject.getPlAmountLcy(), vObject.getPoolAmountLcy(), 
			vObject.getTaxAmountLcy(), vObject.getEopAmount(), vObject.getAvgAmount(), vObject.getPlAmount(), vObject.getPoolAmount(), 
			vObject.getTaxAmount(), vObject.getMgtBalancesStatusNt(), vObject.getMgtBalancesStatus(), vObject.getMaker(), vObject.getVerifier(), 
			vObject.getActionId(), vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence(), vObject.getMonth()};
		return getJdbcTemplate().update(query,args);
	}
	
	protected int doDeleteUpl(MgtBalancesVb vObject){
		String query = "Delete From MGT_BALANCES_UPL Where ACTION_ID like ?" ;
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doDeletePgn(MgtBalancesVb vObject){
		String query = "Delete From MGT_BALANCES_PGN Where ACTION_ID like ?" ;
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	protected ExceptionCode insertPgnToUplRecord(MgtBalancesVb vObject, String currentOperation) {
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = currentOperation;
		setServiceDefaults();
		try
		{	
			retVal = doInsertPgnToUplRecord(vObject);
			return getResultObject(retVal);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}
	protected int doInsertPgnToUplRecord(MgtBalancesVb  vObject){
		String query = "Insert Into MGT_BALANCES_UPL (ACTION_ID,LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, "+
			"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, "+
			"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Select ACTION_ID,1 AS LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, AVG_AMOUNT_LCY, PL_AMOUNT_LCY, "+
			"POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, "+
			"MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, MAKER, VERIFIER,0 As INTERNAL_STATUS,	DATE_LAST_MODIFIED,DATE_CREATION "+
			"From MGT_BALANCES_PGN Where ACTION_ID = ? AND YEAR = ? AND MGT_REFERENCE = ?";
		Object args[] = {vObject.getActionId(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	protected void insertPendBalancesToUpl(String actionId , String year, String pMgtreference,String lModifiedMonths) throws Exception{
		String query = "Insert Into MGT_BALANCES_UPL (ACTION_ID,LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY,"+
				"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT,"+
				"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS,"+
				"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
				"(SELECT ? AS ACTION_ID,? AS LINE_NUMBER ,YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY,"+
				"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT,"+
				"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS,"+
				"MAKER, VERIFIER, INTERNAL_STATUS, GetDate(),"+
				"DATE_CREATION FROM MGT_BALANCES_PEND PEND WHERE YEAR = ? AND MGT_REFERENCE = ? AND MONTH IN ("+lModifiedMonths+") AND NOT EXISTS " +
				"(SELECT 'X' FROM MGT_BALANCES_PGN PGN WHERE PGN.YEAR=PEND.YEAR AND PEND.MGT_REFERENCE=PGN.MGT_REFERENCE AND PEND.MONTH=PGN.MONTH " +
				"AND PGN.ACTION_ID=?))";
		Object args[] = {actionId, 1, year, pMgtreference, actionId};
		getJdbcTemplate().update(query,args);
	}
	protected void insertApprBalancesToUpl(String actionId , String year, String pMgtreference,String lModifiedMonths) throws Exception{
		
		String query = "Insert Into MGT_BALANCES_UPL (ACTION_ID,LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY,"+
					"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT,"+
					"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS,"+
					"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
					"(SELECT ? AS ACTION_ID,? AS LINE_NUMBER ,YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY,"+
					"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT,"+
					"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS,"+
					"MAKER, VERIFIER, INTERNAL_STATUS, GetDate(),"+
					"DATE_CREATION FROM MGT_BALANCES APPR WHERE YEAR = ? AND MGT_REFERENCE = ? AND MONTH IN ("+lModifiedMonths+") AND NOT EXISTS " +
					"(SELECT 'X' FROM MGT_BALANCES_PGN PGN WHERE PGN.YEAR=APPR.YEAR AND APPR.MGT_REFERENCE=PGN.MGT_REFERENCE AND APPR.MONTH=PGN.MONTH " +
					"AND PGN.ACTION_ID=?) AND NOT EXISTS (SELECT 'X' FROM MGT_BALANCES_PEND PEND WHERE PEND.YEAR=APPR.YEAR AND APPR.MGT_REFERENCE=PEND.MGT_REFERENCE " +
					"AND APPR.MONTH=PEND.MONTH))";
		Object args[] = {actionId, 1, year, pMgtreference, actionId};
		getJdbcTemplate().update(query,args);
	}
	protected ExceptionCode deletePendingRecordsBySequence(MgtDetailsVb vObject){
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Delete";
		setServiceDefaults();
		try{
			MgtBalancesVb balancesVb = new MgtBalancesVb();
			balancesVb.setMgtReference(vObject.getMgtReference());
			balancesVb.setYear(vObject.getYear());
			balancesVb.setMaSequence(vObject.getMaSequence());
			deletePendingRecord(balancesVb);
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		catch(Exception ex)	{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	protected ExceptionCode deleteApprovedRecordsBySequence(MgtDetailsVb vObject){
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Delete";
		setServiceDefaults();
		try{
			MgtBalancesVb balancesVb = new MgtBalancesVb();
			balancesVb.setMgtReference(vObject.getMgtReference());
			balancesVb.setYear(vObject.getYear());
			balancesVb.setMaSequence(vObject.getMaSequence());
			doDeleteAppr(balancesVb);
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		catch(Exception ex)	{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	@Override
	protected int doDeleteAppr(MgtBalancesVb vObject){
		String query = "Delete From MGT_BALANCES Where YEAR = ? AND MGT_REFERENCE = ? AND MA_SEQUENCE = ? ";
		Object args[] = {vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MgtBalancesVb vObject){
		String query = "Delete From MGT_BALANCES_PEND Where YEAR = ? AND MGT_REFERENCE = ? AND MA_SEQUENCE = ?";
		Object args[] = {vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}
	protected int  deletePendingRecordsByHeader(MgtHeadersVb vObject){
		String query = "Delete From MGT_BALANCES_PEND Where YEAR = ? AND MGT_REFERENCE = ?";
		Object args[] = {vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	public List<String> getDistinctModifiedMonths(MgtHeadersVb vObjHeadersVb){
		List<String> collTemp = new ArrayList<String>();
		final int intKeyFieldsCount = 3;
		String strQuery = new String("SELECT DISTINCT MONTH "+
		" FROM MGT_BALANCES_PGN TPend WHERE ACTION_ID = ? AND MGT_REFERENCE = ? AND YEAR=?");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObjHeadersVb == null || vObjHeadersVb.getActionId() == null || vObjHeadersVb.getActionId().isEmpty()){
			return collTemp;
		}
		objParams[0] =vObjHeadersVb.getActionId();
		objParams[1] =vObjHeadersVb.getMgtReference();
		objParams[2] =vObjHeadersVb.getYear();
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					return rs.getString("MONTH");
				}
			};
			collTemp =  getJdbcTemplate().query(strQuery, objParams, mapper);
			if(collTemp == null)
				return collTemp;
			return  collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			return collTemp;
		}
	}
	protected int countOfBalancesByMaker(MgtHeadersVb vObject, long makerId){
		final int intKeyFieldsCount = 3;
		String strQuery = new String("SELECT COUNT(1) AS CNT FROM MGT_BALANCES_PEND TPEND WHERE  TPEND.YEAR =? AND TPEND.MGT_REFERENCE=? AND TPEND.MAKER=? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(!ValidationUtil.isValidId(vObject.getYear()) || !ValidationUtil.isValid(vObject.getMgtReference()) || makerId == 0){
			return 0;
		}
		objParams[0] = vObject.getYear();
		objParams[1] = vObject.getMgtReference();
		objParams[2] = makerId;
		try
		{
			return getJdbcTemplate().queryForInt(strQuery, objParams);
		}catch(Exception ex){
			return 0;
		}
	}
	protected int countOfBalancesByMakerAndMonth(MgtHeadersVb vObject, long makerId, String month){
		final int intKeyFieldsCount = 4;
		String strQuery = new String("SELECT COUNT(1) AS CNT FROM MGT_BALANCES_PEND TPEND WHERE  YEAR =? AND MGT_REFERENCE=? AND MAKER=? AND MONTH =? ") ;
		Object objParams[] = new Object[intKeyFieldsCount];
		if(!ValidationUtil.isValidId(vObject.getYear()) || !ValidationUtil.isValid(vObject.getMgtReference()) || makerId == 0 || !ValidationUtil.isValidId(month)){
			return 0;
		}
		objParams[0] = vObject.getYear();
		objParams[1] = vObject.getMgtReference();
		objParams[2] = makerId;
		objParams[3] = month;
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery, objParams);
		}catch(Exception ex){
			return 0;
		}//SELECT COUNT(1) FROM MGT_BALANCES_PEND WHERE MAKER=1007 AND YEAR =2008 AND MGT_REFERENCE='M001'
	}
	protected int insertPendingToUpl(MgtHeadersVb vObject){
		String query = "Insert Into MGT_BALANCES_UPL (ACTION_ID,LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, "+
			"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, "+
			"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"(SELECT ? AS ACTION_ID,? AS LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, "+
			"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, "+
			"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, GetDate(), "+
			"GetDate() FROM MGT_BALANCES_PEND WHERE YEAR = ? AND MGT_REFERENCE = ? )";
		Object args[] = {vObject.getActionId(), vObject.getLineNumber(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertPendingToUplByMonth(MgtHeadersVb vObject){
		String query = "Insert Into MGT_BALANCES_UPL (ACTION_ID,LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, "+
			"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, "+
			"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"(SELECT ? AS ACTION_ID,? AS LINE_NUMBER ,YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, "+
			"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, "+
			"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, GetDate(), "+
			"GetDate() FROM MGT_BALANCES_PEND WHERE YEAR = ? AND MGT_REFERENCE = ? AND MONTH = ?)";
		Object args[] = {vObject.getActionId(), vObject.getLineNumber(), vObject.getYear(), vObject.getMgtReference(), vObject.getMonth()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertApprovedToUpl(MgtHeadersVb vObject){
		String query = "Insert Into MGT_BALANCES_UPL (ACTION_ID,LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, "+
			"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, "+
			"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"(SELECT ? AS ACTION_ID,? AS LINE_NUMBER ,YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, "+
			"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, "+
			"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, GetDate(), "+
			"GetDate() FROM MGT_BALANCES TAPPR WHERE YEAR = ? AND MGT_REFERENCE = ? "+ 
			"AND NOT EXISTS (SELECT * FROM MGT_BALANCES_PEND TPEND WHERE TPEND.YEAR = TAPPR.YEAR AND TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE "+ 
			"AND TPEND.MA_SEQUENCE=TAPPR.MA_SEQUENCE AND TPEND.MONTH=TAPPR.MONTH))";
		Object args[] = {vObject.getActionId(), vObject.getLineNumber(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertApprovedToUplByMonth(MgtHeadersVb vObject){
		String query = "Insert Into MGT_BALANCES_UPL (ACTION_ID,LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, "+
			"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, "+
			"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"(SELECT ? AS ACTION_ID,? AS LINE_NUMBER ,YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, EOP_AMOUNT_LCY, "+
			"AVG_AMOUNT_LCY, PL_AMOUNT_LCY, POOL_AMOUNT_LCY, TAX_AMOUNT_LCY, EOP_AMOUNT, AVG_AMOUNT, "+
			"PL_AMOUNT, POOL_AMOUNT, TAX_AMOUNT, MGT_BALANCES_STATUS_NT,  MGT_BALANCES_STATUS, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, GetDate(), "+
			"GetDate() FROM MGT_BALANCES TAPPR WHERE YEAR = ? AND MGT_REFERENCE = ? "+ 
			"AND NOT EXISTS (SELECT * FROM MGT_BALANCES_PEND TPEND WHERE TPEND.YEAR = TAPPR.YEAR AND TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE "+ 
			"AND TPEND.MA_SEQUENCE=TAPPR.MA_SEQUENCE AND TPEND.MONTH=TAPPR.MONTH))";
		Object args[] = {vObject.getActionId(), vObject.getLineNumber(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
}