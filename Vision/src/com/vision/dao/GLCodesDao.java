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
import com.vision.vb.GLCodesVb;

public class GLCodesDao extends AbstractDao<GLCodesVb> {
	
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				GLCodesVb glCodesVb = new GLCodesVb();
				glCodesVb.setCountry(rs.getString("COUNTRY"));
				glCodesVb.setLeBook(rs.getString("LE_BOOK"));
				glCodesVb.setVisionGl(rs.getString("VISION_GL"));
				glCodesVb.setDropAccountDetailsNt(rs.getInt("DROP_ACCOUNT_DETAILS_NT"));
				glCodesVb.setDropAccountDetails(rs.getInt("DROP_ACCOUNT_DETAILS"));
				glCodesVb.setGlDescription(rs.getString("GL_DESCRIPTION"));
				glCodesVb.setGlTypeNt(rs.getInt("GL_TYPE_NT"));
				glCodesVb.setGlType(rs.getInt("GL_TYPE"));
				glCodesVb.setInterestBasisNT(rs.getInt("INTEREST_BASIS_NT"));
				glCodesVb.setInterestBasis(rs.getInt("INTEREST_BASIS"));
				glCodesVb.setDefaultPoolCode(rs.getString("DEFAULT_POOL_CODE"));
				glCodesVb.setGlSignReversal(rs.getInt("GL_SIGN_REVERSAL"));
				glCodesVb.setDrCrMapInd(rs.getString("DR_CR_MAP_IND"));
				glCodesVb.setGlStatusNt(rs.getInt("GL_STATUS_NT"));
				glCodesVb.setGlStatus(rs.getInt("GL_STATUS"));
				glCodesVb.setDbStatus(rs.getInt("GL_STATUS"));
				glCodesVb.setGlStatusDate(rs.getString("GL_STATUS_DATE"));
				glCodesVb.setGlAttribute1At(rs.getInt("GL_ATTRIBUTE_1_AT"));
				glCodesVb.setGlAttribute1(rs.getString("GL_ATTRIBUTE_1"));
				glCodesVb.setGlAttribute2At(rs.getInt("GL_ATTRIBUTE_2_AT"));
				glCodesVb.setGlAttribute2(rs.getString("GL_ATTRIBUTE_2"));
				glCodesVb.setGlAttribute3At(rs.getInt("GL_ATTRIBUTE_3_AT"));
				glCodesVb.setGlAttribute3(rs.getString("GL_ATTRIBUTE_3"));
				glCodesVb.setReserveCode(rs.getString("RESERVE_CODE"));
				glCodesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				glCodesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				glCodesVb.setMaker(rs.getLong("MAKER"));
				glCodesVb.setVerifier(rs.getLong("VERIFIER"));
				glCodesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				glCodesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				glCodesVb.setDateCreation(rs.getString("DATE_CREATION"));
				glCodesVb.setDefaultPoolCodeDesc(rs.getString("DEFAULT_POOL_CODE_DESCRIPTION"));
				glCodesVb.setReserveCodeDesc(rs.getString("RESERVE_CODE_DESCRIPTION"));
				return glCodesVb;
			}
		};
		return mapper;
	}
	
	public List<GLCodesVb> getQueryPopupResults(GLCodesVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.VISION_GL, TAppr.GL_DESCRIPTION, TAppr.DROP_ACCOUNT_DETAILS_NT, TAppr.DROP_ACCOUNT_DETAILS, " +
				"TAppr.GL_TYPE_NT, TAppr.GL_TYPE, TAppr.INTEREST_BASIS_NT, TAppr.INTEREST_BASIS , TAppr.DEFAULT_POOL_CODE, " +
				"(Select POOL_CODE_DESCRIPTION From POOL_CODES Where POOL_CODE = TAppr.DEFAULT_POOL_CODE AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS DEFAULT_POOL_CODE_DESCRIPTION, " +
				"TAppr.GL_SIGN_REVERSAL, TAppr.DR_CR_MAP_IND, TAppr.GL_STATUS_NT," +
				"TAppr.GL_STATUS, Format(TAppr.GL_STATUS_DATE, 'dd-MM-yyyy') GL_STATUS_DATE," +
				"TAppr.GL_ATTRIBUTE_1_AT, TAppr.GL_ATTRIBUTE_1, TAppr.GL_ATTRIBUTE_2_AT, TAppr.GL_ATTRIBUTE_2," +
				"TAppr.GL_ATTRIBUTE_3_AT, TAppr.GL_ATTRIBUTE_3," +
				"TAppr.RESERVE_CODE, (Select POOL_CODE_DESCRIPTION From POOL_CODES Where POOL_CODE = TAppr.RESERVE_CODE AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS RESERVE_CODE_DESCRIPTION, " +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From GL_CODES TAppr  ");
			
			String strWhereNotExists = new String( "  Not Exists (Select 'X' From GL_CODES_PEND TPend " +
				 " Where TPend.COUNTRY = TAppr.COUNTRY And TPend.LE_BOOK = TAppr.LE_BOOK And TPend.VISION_GL = TAppr.VISION_GL) ");
			
			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.VISION_GL, TPend.GL_DESCRIPTION, TPend.DROP_ACCOUNT_DETAILS_NT, TPend.DROP_ACCOUNT_DETAILS, " +
				"TPend.GL_TYPE_NT, TPend.GL_TYPE, TPend.INTEREST_BASIS_NT, TPend.INTEREST_BASIS , TPend.DEFAULT_POOL_CODE," +
				"(Select POOL_CODE_DESCRIPTION From POOL_CODES Where POOL_CODE = TPend.DEFAULT_POOL_CODE AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS DEFAULT_POOL_CODE_DESCRIPTION, " +
				"TPend.GL_SIGN_REVERSAL, TPend.DR_CR_MAP_IND, TPend.GL_STATUS_NT," +
				"TPend.GL_STATUS, Format(TPend.GL_STATUS_DATE, 'dd-MM-yyyy') GL_STATUS_DATE," +
				"TPend.GL_ATTRIBUTE_1_AT, TPend.GL_ATTRIBUTE_1, TPend.GL_ATTRIBUTE_2_AT, TPend.GL_ATTRIBUTE_2," +
				"TPend.GL_ATTRIBUTE_3_AT, TPend.GL_ATTRIBUTE_3," +
				"TPend.RESERVE_CODE, (Select POOL_CODE_DESCRIPTION From POOL_CODES Where POOL_CODE = TPend.RESERVE_CODE AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS RESERVE_CODE_DESCRIPTION, " +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From GL_CODES_PEND TPend ");
		try
		{
			
			//check if the column [GL_STATUS] should be included in the query
			if (dObj.getGlStatus() != -1)
			{
				params.addElement(new Integer(dObj.getGlStatus()));
				CommonUtils.addToQuery("TAppr.GL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_STATUS = ?", strBufPending);
			}

			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry().toUpperCase());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook().toUpperCase());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}

			//check if the column [VISION_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionGl()))
			{
				params.addElement("%" + dObj.getVisionGl().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.VISION_GL) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VISION_GL) LIKE ?", strBufPending);
			}

			//check if the column [DEFAULT_POOL_CODE_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlDescription()))
			{
				params.addElement("%" + dObj.getGlDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.GL_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GL_DESCRIPTION) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getDropAccountDetails()) && -1 !=dObj.getDropAccountDetails())
			{
				params.addElement(new Integer(dObj.getDropAccountDetails()));
				CommonUtils.addToQuery("TAppr.DROP_ACCOUNT_DETAILS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DROP_ACCOUNT_DETAILS = ?", strBufPending);
			}

			//check if the column [GL_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlType()) && -1 !=dObj.getGlType())
			{
				params.addElement(new Integer(dObj.getGlType()));
				CommonUtils.addToQuery("TAppr.GL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getInterestBasis())&& -1 !=dObj.getInterestBasis())
			{
				params.addElement(new Integer(dObj.getInterestBasis()));
				CommonUtils.addToQuery("TAppr.INTEREST_BASIS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_BASIS = ?", strBufPending);
			}

			//check if the column [ACCOUNT_STATUS_DATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlStatusDate()))
			{
				String endDate=dObj.getGlStatusDate();
				if(endDate.trim().indexOf(" ")>-1){
					params.addElement(dObj.getGlStatusDate());
					CommonUtils.addToQuery("TAppr.GL_STATUS_DATE = CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.GL_STATUS_DATE = CONVERT(date, ?, 103) ", strBufPending);
				}else{
					params.addElement(endDate.trim());
					params.addElement(endDate.trim());
					CommonUtils.addToQuery("TAppr.GL_STATUS_DATE BETWEEN CONVERT(date, ?, 103) AND CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.GL_STATUS_DATE BETWEEN CONVERT(date, ?, 103) AND CONVERT(date, ?, 103) ", strBufPending);
				}
			}
			
			//check if the column [DEFAULT_POOL_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getDefaultPoolCode()))
			{
				params.addElement("%" + dObj.getDefaultPoolCode() + "%");
				CommonUtils.addToQuery("TAppr.DEFAULT_POOL_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DEFAULT_POOL_CODE LIKE ?", strBufPending);
			}
			//check if the column [GL_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlAttribute1()) && !"-1".equalsIgnoreCase(dObj.getGlAttribute1()))
			{
				params.addElement(dObj.getGlAttribute1());
				CommonUtils.addToQuery("TAppr.GL_ATTRIBUTE_1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_ATTRIBUTE_1 = ?", strBufPending);
			}

			//check if the column [GL_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlAttribute2()) &&  !"-1".equalsIgnoreCase(dObj.getGlAttribute2()))
			{
				params.addElement(dObj.getGlAttribute2());
				CommonUtils.addToQuery("TAppr.GL_ATTRIBUTE_2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_ATTRIBUTE_2 = ?", strBufPending);
			}

			//check if the column [GL_ATTRIBUTE_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlAttribute3()) && !"-1".equalsIgnoreCase(dObj.getGlAttribute3()))
			{
				params.addElement(dObj.getGlAttribute3());
				CommonUtils.addToQuery("TAppr.GL_ATTRIBUTE_3 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_ATTRIBUTE_3 = ?", strBufPending);
			}
			//check if the column [RESERVE_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getReserveCode()))
			{
				params.addElement("%" + dObj.getReserveCode().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.RESERVE_CODE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RESERVE_CODE) LIKE ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, VISION_GL";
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
	public List<GLCodesVb> getQueryResults(GLCodesVb dObj, int intStatus){

		List<GLCodesVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.VISION_GL, TAppr.GL_DESCRIPTION, TAppr.DROP_ACCOUNT_DETAILS_NT, TAppr.DROP_ACCOUNT_DETAILS, " +
				"TAppr.GL_TYPE_NT, TAppr.GL_TYPE, TAppr.INTEREST_BASIS_NT, TAppr.INTEREST_BASIS , TAppr.DEFAULT_POOL_CODE," +
				"(Select POOL_CODE_DESCRIPTION From POOL_CODES Where POOL_CODE = TAppr.DEFAULT_POOL_CODE AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS DEFAULT_POOL_CODE_DESCRIPTION, " +
				"TAppr.GL_SIGN_REVERSAL, TAppr.DR_CR_MAP_IND, TAppr.GL_STATUS_NT," +
				"TAppr.GL_STATUS, Format(TAppr.GL_STATUS_DATE, 'dd-MM-yyyy') GL_STATUS_DATE," +
				"TAppr.GL_ATTRIBUTE_1_AT, TAppr.GL_ATTRIBUTE_1, TAppr.GL_ATTRIBUTE_2_AT, TAppr.GL_ATTRIBUTE_2," +
				"TAppr.GL_ATTRIBUTE_3_AT, TAppr.GL_ATTRIBUTE_3," +
				"TAppr.RESERVE_CODE, (Select POOL_CODE_DESCRIPTION From POOL_CODES Where POOL_CODE = TAppr.RESERVE_CODE AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS RESERVE_CODE_DESCRIPTION, " +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From GL_CODES TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.VISION_GL = ?");


			String strQueryPend = new String("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.VISION_GL, TPend.GL_DESCRIPTION, TPend.DROP_ACCOUNT_DETAILS_NT, TPend.DROP_ACCOUNT_DETAILS, " +
				"TPend.GL_TYPE_NT, TPend.GL_TYPE, TPend.INTEREST_BASIS_NT, TPend.INTEREST_BASIS , TPend.DEFAULT_POOL_CODE," +
				"(Select POOL_CODE_DESCRIPTION From POOL_CODES Where POOL_CODE = TPend.DEFAULT_POOL_CODE AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS DEFAULT_POOL_CODE_DESCRIPTION, " +
				"TPend.GL_SIGN_REVERSAL, TPend.DR_CR_MAP_IND, TPend.GL_STATUS_NT," +
				"TPend.GL_STATUS, Format(TPend.GL_STATUS_DATE, 'dd-MM-yyyy') GL_STATUS_DATE," +
				"TPend.GL_ATTRIBUTE_1_AT, TPend.GL_ATTRIBUTE_1, TPend.GL_ATTRIBUTE_2_AT, TPend.GL_ATTRIBUTE_2," +
				"TPend.GL_ATTRIBUTE_3_AT, TPend.GL_ATTRIBUTE_3, " +
				"TPend.RESERVE_CODE, (Select POOL_CODE_DESCRIPTION From POOL_CODES Where POOL_CODE = TPend.RESERVE_CODE AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS RESERVE_CODE_DESCRIPTION, " +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From GL_CODES_PEND TPend " + 
				"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.VISION_GL = ?");

			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
			objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
			objParams[2] = new String(dObj.getVisionGl());	//[VISION_GL]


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
	protected List<GLCodesVb> selectApprovedRecord(GLCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<GLCodesVb> doSelectPendingRecord(GLCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(GLCodesVb records){return records.getGlStatus();}
	@Override
	protected void setStatus(GLCodesVb vObject,int status){vObject.setGlStatus(status);}
	@Override
	protected int doInsertionAppr(GLCodesVb vObject){
		String query = "Insert Into GL_CODES ( COUNTRY, LE_BOOK, VISION_GL, GL_DESCRIPTION, GL_TYPE_NT," +
			"GL_TYPE, INTEREST_BASIS_NT, INTEREST_BASIS, DEFAULT_POOL_CODE, GL_SIGN_REVERSAL, DR_CR_MAP_IND, GL_STATUS_NT, GL_STATUS," +
			"GL_STATUS_DATE, GL_ATTRIBUTE_1_AT, GL_ATTRIBUTE_1, GL_ATTRIBUTE_2_AT, GL_ATTRIBUTE_2," +
			"GL_ATTRIBUTE_3_AT, GL_ATTRIBUTE_3, RESERVE_CODE, RECORD_INDICATOR_NT, RECORD_INDICATOR, DROP_ACCOUNT_DETAILS_NT, DROP_ACCOUNT_DETAILS, " +
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?,GetDate(), GetDate()) ";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl(), vObject.getGlDescription(), vObject.getGlTypeNt(), vObject.getGlType(),
			vObject.getInterestBasisNT(), vObject.getInterestBasis(), vObject.getDefaultPoolCode(), vObject.getGlSignReversal(), vObject.getDrCrMapInd(),
			vObject.getGlStatusNt(),vObject.getGlStatus(), vObject.getGlStatusDate(), vObject.getGlAttribute1At(),vObject.getGlAttribute1(),vObject.getGlAttribute2At(),vObject.getGlAttribute2(),
			vObject.getGlAttribute3At(),vObject.getGlAttribute3(), vObject.getReserveCode(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
			vObject.getDropAccountDetailsNt(), vObject.getDropAccountDetails(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(GLCodesVb vObject){
		String query = "Insert Into GL_CODES_PEND ( COUNTRY, LE_BOOK, VISION_GL, GL_DESCRIPTION, GL_TYPE_NT," +
			"GL_TYPE, INTEREST_BASIS_NT, INTEREST_BASIS, DEFAULT_POOL_CODE, GL_SIGN_REVERSAL, DR_CR_MAP_IND, GL_STATUS_NT, GL_STATUS," +
			"GL_STATUS_DATE, GL_ATTRIBUTE_1_AT, GL_ATTRIBUTE_1, GL_ATTRIBUTE_2_AT, GL_ATTRIBUTE_2," +
			"GL_ATTRIBUTE_3_AT, GL_ATTRIBUTE_3, RESERVE_CODE, RECORD_INDICATOR_NT, RECORD_INDICATOR, DROP_ACCOUNT_DETAILS_NT, DROP_ACCOUNT_DETAILS, " +
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?,GetDate(), GetDate()) ";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl(), vObject.getGlDescription(), vObject.getGlTypeNt(), vObject.getGlType(),
			vObject.getInterestBasisNT(), vObject.getInterestBasis(), vObject.getDefaultPoolCode(), vObject.getGlSignReversal(), vObject.getDrCrMapInd(),
			vObject.getGlStatusNt(),vObject.getGlStatus(), vObject.getGlStatusDate(), vObject.getGlAttribute1At(),vObject.getGlAttribute1(),vObject.getGlAttribute2At(),vObject.getGlAttribute2(),
			vObject.getGlAttribute3At(),vObject.getGlAttribute3(), vObject.getReserveCode(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
			vObject.getDropAccountDetailsNt(), vObject.getDropAccountDetails(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(GLCodesVb vObject){
		String query = "Insert Into GL_CODES_PEND ( COUNTRY, LE_BOOK, VISION_GL, GL_DESCRIPTION, GL_TYPE_NT," +
			"GL_TYPE, INTEREST_BASIS_NT, INTEREST_BASIS, DEFAULT_POOL_CODE, GL_SIGN_REVERSAL, DR_CR_MAP_IND, GL_STATUS_NT, GL_STATUS," +
			"GL_STATUS_DATE, GL_ATTRIBUTE_1_AT, GL_ATTRIBUTE_1, GL_ATTRIBUTE_2_AT, GL_ATTRIBUTE_2," +
			"GL_ATTRIBUTE_3_AT, GL_ATTRIBUTE_3, RESERVE_CODE, RECORD_INDICATOR_NT, RECORD_INDICATOR, DROP_ACCOUNT_DETAILS_NT, DROP_ACCOUNT_DETAILS, " +
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?,GetDate(), CONVERT(datetime, ?, 103)) ";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl(), vObject.getGlDescription(), vObject.getGlTypeNt(), vObject.getGlType(),
			vObject.getInterestBasisNT(), vObject.getInterestBasis(), vObject.getDefaultPoolCode(), vObject.getGlSignReversal(), vObject.getDrCrMapInd(),
			vObject.getGlStatusNt(),vObject.getGlStatus(), vObject.getGlStatusDate(), vObject.getGlAttribute1At(),vObject.getGlAttribute1(),vObject.getGlAttribute2At(),vObject.getGlAttribute2(),
			vObject.getGlAttribute3At(),vObject.getGlAttribute3(), vObject.getReserveCode(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
			vObject.getDropAccountDetailsNt(), vObject.getDropAccountDetails(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(GLCodesVb vObject){
		String query = "Update GL_CODES Set GL_DESCRIPTION = ?, GL_TYPE_NT = ?, GL_TYPE = ?, INTEREST_BASIS_NT = ?, INTEREST_BASIS = ?, "+
			"DEFAULT_POOL_CODE = ?, GL_SIGN_REVERSAL = ?, DR_CR_MAP_IND = ?, GL_STATUS_NT = ?, "+
			"GL_STATUS = ?, GL_STATUS_DATE = CONVERT(datetime, ?, 103), GL_ATTRIBUTE_1_AT = ?, "+
			"GL_ATTRIBUTE_1 = ?, GL_ATTRIBUTE_2_AT = ?, GL_ATTRIBUTE_2 = ?, GL_ATTRIBUTE_3_AT = ?, "+
			"GL_ATTRIBUTE_3 = ?, RESERVE_CODE = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, DROP_ACCOUNT_DETAILS_NT = ?, DROP_ACCOUNT_DETAILS = ? , "+
			"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND VISION_GL = ?";
		Object[] args = { vObject.getGlDescription(), vObject.getGlTypeNt(), vObject.getGlType(),
			vObject.getInterestBasisNT(), vObject.getInterestBasis(), vObject.getDefaultPoolCode(), vObject.getGlSignReversal(), vObject.getDrCrMapInd(),
			vObject.getGlStatusNt(),vObject.getGlStatus(), vObject.getGlStatusDate(), vObject.getGlAttribute1At(),vObject.getGlAttribute1(),vObject.getGlAttribute2At(),vObject.getGlAttribute2(),
			vObject.getGlAttribute3At(),vObject.getGlAttribute3(), vObject.getReserveCode(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
			vObject.getDropAccountDetailsNt(), vObject.getDropAccountDetails(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(GLCodesVb vObject){
		String query = "Update GL_CODES_PEND Set GL_DESCRIPTION = ?, GL_TYPE_NT = ?, GL_TYPE = ?, INTEREST_BASIS_NT = ?, INTEREST_BASIS = ?, "+
			"DEFAULT_POOL_CODE = ?, GL_SIGN_REVERSAL = ?, DR_CR_MAP_IND = ?, GL_STATUS_NT = ?, "+
			"GL_STATUS = ?, GL_STATUS_DATE = CONVERT(datetime, ?, 103), GL_ATTRIBUTE_1_AT = ?, "+
			"GL_ATTRIBUTE_1 = ?, GL_ATTRIBUTE_2_AT = ?, GL_ATTRIBUTE_2 = ?, GL_ATTRIBUTE_3_AT = ?, "+
			"GL_ATTRIBUTE_3 = ?, RESERVE_CODE = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, DROP_ACCOUNT_DETAILS_NT = ?, DROP_ACCOUNT_DETAILS = ? , "+
			"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND VISION_GL = ?";
		Object[] args = { vObject.getGlDescription(), vObject.getGlTypeNt(), vObject.getGlType(),
			vObject.getInterestBasisNT(), vObject.getInterestBasis(), vObject.getDefaultPoolCode(), vObject.getGlSignReversal(), vObject.getDrCrMapInd(),
			vObject.getGlStatusNt(),vObject.getGlStatus(), vObject.getGlStatusDate(), vObject.getGlAttribute1At(),vObject.getGlAttribute1(),vObject.getGlAttribute2At(),vObject.getGlAttribute2(),
			vObject.getGlAttribute3At(),vObject.getGlAttribute3(), vObject.getReserveCode(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
			vObject.getDropAccountDetailsNt(), vObject.getDropAccountDetails(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(GLCodesVb vObject){
		String query = "Delete From GL_CODES Where COUNTRY = ? AND LE_BOOK = ? AND VISION_GL = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(GLCodesVb vObject){
		String query = "Delete From GL_CODES_PEND Where COUNTRY = ? AND LE_BOOK = ? AND VISION_GL = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(GLCodesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",VISION_GL:" + vObject.getVisionGl();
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
	protected String getAuditString(GLCodesVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getCountry() != null && !vObject.getCountry().equalsIgnoreCase(""))
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLeBook() != null && !vObject.getLeBook().equalsIgnoreCase(""))
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getVisionGl() != null && !vObject.getVisionGl().equalsIgnoreCase(""))
				strAudit.append(vObject.getVisionGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGlDescription() != null && !vObject.getGlDescription().equalsIgnoreCase(""))
				strAudit.append(vObject.getGlDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getGlTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getGlType());
			strAudit.append("!|#");
			strAudit.append(vObject.getDropAccountDetailsNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getDropAccountDetails());
			strAudit.append("!|#");
			if(vObject.getDefaultPoolCode() != null && !vObject.getDefaultPoolCode().equalsIgnoreCase(""))
				strAudit.append(vObject.getDefaultPoolCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getGlSignReversal());
			strAudit.append("!|#");
			if(vObject.getDrCrMapInd() != null && !vObject.getDrCrMapInd().equalsIgnoreCase(""))
				strAudit.append(vObject.getDrCrMapInd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getGlStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getGlStatus());
			strAudit.append("!|#");
			if(vObject.getGlStatusDate() != null && !vObject.getGlStatusDate().equalsIgnoreCase(""))
				strAudit.append(vObject.getGlStatusDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getGlAttribute1At());
			strAudit.append("!|#");
			if(vObject.getGlAttribute1() != null && !vObject.getGlAttribute1().equalsIgnoreCase(""))
				strAudit.append(vObject.getGlAttribute1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getGlAttribute2At());
			strAudit.append("!|#");
			if(vObject.getGlAttribute2() != null && !vObject.getGlAttribute2().equalsIgnoreCase(""))
				strAudit.append(vObject.getGlAttribute2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getGlAttribute3At());
			strAudit.append("!|#");
			if(vObject.getGlAttribute3() != null && !vObject.getGlAttribute3().equalsIgnoreCase(""))
				strAudit.append(vObject.getGlAttribute3().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getReserveCode() != null && !vObject.getReserveCode().equalsIgnoreCase(""))
				strAudit.append(vObject.getReserveCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getInterestBasisNT());
			strAudit.append("!|#");
			
			if(vObject.getInterestBasis() != 0)
				strAudit.append(vObject.getInterestBasis());
			else
				strAudit.append("NULL");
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
			if(vObject.getDateLastModified() != null && !vObject.getDateLastModified().equalsIgnoreCase(""))
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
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
	protected void setServiceDefaults(){
		serviceName = "GLCodes";
		serviceDesc = CommonUtils.getResourceManger().getString("glCodes");//"GL Codes";
		tableName = "GL_CODES";
		childTableName = "GL_CODES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(GLCodesVb glCodesVb){
		return getBuildModuleStatus(glCodesVb.getCountry(), glCodesVb.getLeBook());
	}
}