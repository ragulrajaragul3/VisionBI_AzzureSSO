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
import com.vision.vb.HeadCountVb;

public class HeadCountDao extends AbstractDao<HeadCountVb> {

	@Override
	protected RowMapper getMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				HeadCountVb headCountVb = new HeadCountVb();
				headCountVb = new HeadCountVb();
				headCountVb.setCountry(rst.getString("COUNTRY"));
				headCountVb.setLeBook(rst.getString("LE_BOOK"));
				headCountVb.setDataSourceAt(rst.getInt("DATA_SOURCE_AT"));
				headCountVb.setDataSource(rst.getString("DATA_SOURCE"));
				headCountVb.setSequenceHc(rst.getString("SEQUENCE_HC"));
				headCountVb.setYear(rst.getString("YEAR"));
				headCountVb.setHeadcountTypeNt(rst.getInt("HEADCOUNT_TYPE_NT"));
				headCountVb.setHeadcountType(rst.getInt("HEADCOUNT_TYPE"));
				headCountVb.setJobCode(rst.getString("JOB_CODE"));
				headCountVb.setPositionGradeAt(rst.getInt("POSITION_GRADE_AT"));
				headCountVb.setPositionGrade(rst.getString("POSITION_GRADE"));
				headCountVb.setNationality(rst.getString("NATIONALITY"));
				headCountVb.setVisionOuc(rst.getString("VISION_OUC"));
				headCountVb.setCount01(rst.getString("COUNT_01"));
				headCountVb.setCount02(rst.getString("COUNT_02"));
				headCountVb.setCount03(rst.getString("COUNT_03"));
				headCountVb.setCount04(rst.getString("COUNT_04"));
				headCountVb.setCount05(rst.getString("COUNT_05"));
				headCountVb.setCount06(rst.getString("COUNT_06"));
				headCountVb.setCount07(rst.getString("COUNT_07"));
				headCountVb.setCount08(rst.getString("COUNT_08"));
				headCountVb.setCount09(rst.getString("COUNT_09"));
				headCountVb.setCount10(rst.getString("COUNT_10"));
				headCountVb.setCount11(rst.getString("COUNT_11"));
				headCountVb.setCount12(rst.getString("COUNT_12"));
				headCountVb.setHeadcountStatusNt(rst.getInt("HEADCOUNT_STATUS_NT"));
				headCountVb.setHeadcountStatus(rst.getInt("HEADCOUNT_STATUS"));
				headCountVb.setDbStatus(rst.getInt("HEADCOUNT_STATUS"));
				headCountVb.setRecordIndicatorNt(rst.getInt("RECORD_INDICATOR_NT"));
				headCountVb.setRecordIndicator(rst.getInt("RECORD_INDICATOR"));
				headCountVb.setMaker(rst.getLong("MAKER"));
				headCountVb.setVerifier(rst.getLong("VERIFIER"));
				headCountVb.setInternalStatus(rst.getInt("INTERNAL_STATUS"));
				headCountVb.setDateLastModified(rst.getString("DATE_LAST_MODIFIED"));
				headCountVb.setDateCreation(rst.getString("DATE_CREATION"));
				if(rst.getString("MRL_LINE")!=null){
					headCountVb.setMrlLine(rst.getString("MRL_LINE"));
					headCountVb.setMrlLineDesc(rst.getString("MRL_DESCRIPTION"));
				}else{
					headCountVb.setMrlLine("");
					headCountVb.setMrlLineDesc("");
				}
				if(rst.getString("FRL_LINE")!=null){
					headCountVb.setFrlLine(rst.getString("FRL_LINE"));
					headCountVb.setFrlLineDesc(rst.getString("FRL_DESCRIPTION"));
				}else{
					headCountVb.setFrlLine("");
					headCountVb.setFrlLineDesc("");
				}
				headCountVb.setVisionOucDesc(rst.getString("OUC_DESCRIPTION"));
				return headCountVb;
			}
		};
		return mapper;
	}

	public List<HeadCountVb> getQueryPopupResults(HeadCountVb dObj) {

		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer(" Select  T1Appr.COUNTRY, T1Appr.LE_BOOK, T1Appr.DATA_SOURCE_AT, "+
				" T1Appr.DATA_SOURCE, T1Appr.SEQUENCE_HC, T1Appr.YEAR, "+ 
				" T1Appr.HEADCOUNT_TYPE_NT, T1Appr.HEADCOUNT_TYPE,  T1Appr.JOB_CODE, "+  
				" T1Appr.POSITION_GRADE_AT, T1Appr.POSITION_GRADE, T1Appr.NATIONALITY, "+   
				" T1Appr.VISION_OUC, T6Appr.OUC_DESCRIPTION,   T1Appr.COUNT_01, T1Appr.COUNT_02, "+
				"  T1Appr.COUNT_03, T1Appr.COUNT_04, T1Appr.COUNT_05, "+
				" T1Appr.COUNT_06, T1Appr.COUNT_07, T1Appr.COUNT_08, "+
				" T1Appr.COUNT_09,  T1Appr.COUNT_10, T1Appr.COUNT_11, "+ 
				" T1Appr.COUNT_12, T1Appr.HEADCOUNT_STATUS_NT, T1Appr.HEADCOUNT_STATUS, "+
				" T1Appr.RECORD_INDICATOR_NT,   T1Appr.RECORD_INDICATOR, T1Appr.MAKER,  "+ 
				" T1Appr.VERIFIER, T1Appr.INTERNAL_STATUS,Format(T1Appr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,  "+
				" Format(T1Appr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,T3Appr.MRL_LINE MRL_LINE, T5Appr.MRL_DESCRIPTION MRL_DESCRIPTION,  "+
				" T3Appr.FRL_LINE FRL_LINE, T4Appr.FRL_DESCRIPTION FRL_DESCRIPTION From (Select P1Appr.*, P2Appr.JOB_GROUP  from Headcount P1Appr, "+
				" Job_Codes P2Appr  Where P1Appr.JOB_CODE = P2Appr.JOB_CODE) T1Appr LEFT OUTER JOIN "+ 
				" HEADCOUNT_MAPPINGS T3Appr ON T1Appr.HEADCOUNT_TYPE = T3Appr.HEADCOUNT_TYPE AND "+
				" T1Appr.JOB_GROUP = T3Appr.JOB_GROUP LEFT OUTER JOIN FRL_LINES T4Appr ON "+
				" T3Appr.FRL_LINE = T4Appr.FRL_LINE LEFT OUTER JOIN MRL_LINES T5Appr ON "+
				" T3Appr.MRL_LINE = T5Appr.MRL_LINE LEFT OUTER JOIN OUC_CODES T6Appr ON "+
				" T1Appr.VISION_OUC = T6Appr.VISION_OUC "); 
		
		String strWhereNotExists = new String( " Not Exists (Select 'X' From HEADCOUNT_PEND TPend" +
				" Where TPend.COUNTRY = T1Appr.COUNTRY" +
				" And TPend.LE_BOOK = T1Appr.LE_BOOK" +
				" And TPend.DATA_SOURCE = T1Appr.DATA_SOURCE" +
				" And TPend.SEQUENCE_HC = T1Appr.SEQUENCE_HC" +
				" And TPend.YEAR = T1Appr.YEAR) ");
			
		StringBuffer strBufPending = new StringBuffer("Select  T1Pend.COUNTRY, T1Pend.LE_BOOK, T1Pend.DATA_SOURCE_AT,  T1Pend.DATA_SOURCE, T1Pend.SEQUENCE_HC, "+
				" T1Pend.YEAR,  T1Pend.HEADCOUNT_TYPE_NT, T1Pend.HEADCOUNT_TYPE, "+                                         
				" T1Pend.JOB_CODE,  T1Pend.POSITION_GRADE_AT, T1Pend.POSITION_GRADE, T1Pend.NATIONALITY, T1Pend.VISION_OUC, T6Pend.OUC_DESCRIPTION, "+  
				" T1Pend.COUNT_01, T1Pend.COUNT_02,   T1Pend.COUNT_03, T1Pend.COUNT_04, T1Pend.COUNT_05, "+
				" T1Pend.COUNT_06, T1Pend.COUNT_07, T1Pend.COUNT_08,   T1Pend.COUNT_09, "+ 
				" T1Pend.COUNT_10, T1Pend.COUNT_11,   T1Pend.COUNT_12, T1Pend.HEADCOUNT_STATUS_NT, "+
				" T1Pend.HEADCOUNT_STATUS,  T1Pend.RECORD_INDICATOR_NT, T1Pend.RECORD_INDICATOR, T1Pend.MAKER,   T1Pend.VERIFIER, T1Pend.INTERNAL_STATUS, "+   
				" Format(T1Pend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(T1Pend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, "+    
				" T3Pend.MRL_LINE MRL_LINE, T5Pend.MRL_DESCRIPTION MRL_DESCRIPTION, "+ 
				" T3Pend.FRL_LINE FRL_LINE, T4Pend.FRL_DESCRIPTION FRL_DESCRIPTION  From (Select P1Pend.*, P2Pend.JOB_GROUP  "+
				" from Headcount_Pend P1Pend, Job_Codes P2Pend Where P1Pend.JOB_CODE = P2Pend.JOB_CODE) T1Pend "+
				" LEFT OUTER JOIN  HEADCOUNT_MAPPINGS T3Pend ON T1Pend.HEADCOUNT_TYPE = T3Pend.HEADCOUNT_TYPE AND "+
				" T1Pend.JOB_GROUP = T3Pend.JOB_GROUP LEFT OUTER JOIN FRL_LINES T4Pend ON T3Pend.FRL_LINE = T4Pend.FRL_LINE "+
				" LEFT OUTER JOIN  MRL_LINES T5Pend ON T3Pend.MRL_LINE = T5Pend.MRL_LINE "+
				" LEFT OUTER JOIN OUC_CODES T6Pend ON T1Pend.VISION_OUC = T6Pend.VISION_OUC "); 
 
		try {

			// check if the column [HEADCOUNT_STATUS] should be included in the
			// query
			if (dObj.getHeadcountStatus() != -1) {
				params.addElement(new Integer(dObj.getHeadcountStatus()));
				CommonUtils.addToQuery("T1Appr.HEADCOUNT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.HEADCOUNT_STATUS = ?", strBufPending);
			}

			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry().toUpperCase());
				CommonUtils.addToQuery("T1Appr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook().toUpperCase());
				CommonUtils.addToQuery("T1Appr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.LE_BOOK = ?", strBufPending);
			}

			//check if the column [MRL_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getMrlLine()))
			{
				params.addElement("%" + dObj.getMrlLine() + "%");
				CommonUtils.addToQuery("T3Appr.MRL_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("T3Pend.MRL_LINE LIKE ?", strBufPending);
			}

			//check if the column [FRL_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getFrlLine()))
			{
				params.addElement("%" + dObj.getFrlLine() + "%");
				CommonUtils.addToQuery("T3Appr.FRL_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("T3Pend.FRL_LINE LIKE ?", strBufPending);
			}

			//check if the column [DATA_SOURCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("T1Appr.DATA_SOURCE = ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.DATA_SOURCE = ?", strBufPending);
			}

			//check if the column [SEQUENCE_HC] should be included in the query
			if(ValidationUtil.isValidId(dObj.getSequenceHc()))
			{
				params.addElement(new Integer(dObj.getSequenceHc()));
				CommonUtils.addToQuery("T1Appr.SEQUENCE_HC = ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.SEQUENCE_HC = ?", strBufPending);
			}
			
			//check if the column [YEAR] should be included in the query
			if (ValidationUtil.isValidId(dObj.getYear()))
			{
				params.addElement(new Integer(dObj.getYear()));
				CommonUtils.addToQuery("T1Appr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.YEAR = ?", strBufPending);
			}

			//check if the column [HEADCOUNT_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getHeadcountType()) && dObj.getHeadcountType() != -1)
			{
				params.addElement(new Integer(dObj.getHeadcountType()));
				CommonUtils.addToQuery("T1Appr.HEADCOUNT_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.HEADCOUNT_TYPE = ?", strBufPending);
			}

			//check if the column [JOB_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getJobCode()))
			{
				params.addElement("%" + dObj.getJobCode() + "%");
				CommonUtils.addToQuery("T1Appr.JOB_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.JOB_CODE LIKE ?", strBufPending);
			}

			//check if the column [POSITION_GRADE] should be included in the query
			if (ValidationUtil.isValid(dObj.getPositionGrade()) && !"-1".equalsIgnoreCase(dObj.getPositionGrade()))
			{
				params.addElement(dObj.getPositionGrade());
				CommonUtils.addToQuery("T1Appr.POSITION_GRADE = ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.POSITION_GRADE = ?", strBufPending);
			}

			//check if the column [NATIONALITY] should be included in the query
			if (ValidationUtil.isValid(dObj.getNationality()))
			{
				params.addElement("%" + dObj.getNationality() + "%");
				CommonUtils.addToQuery("T1Appr.NATIONALITY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.NATIONALITY LIKE ?", strBufPending);
			}

			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement("%" + dObj.getVisionOuc() + "%");
				CommonUtils.addToQuery("T1Appr.VISION_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("T1Pend.VISION_OUC LIKE ?", strBufPending);
			}

			// check if the column [RECORD_INDICATOR] should be included in the
			// query
			if (dObj.getRecordIndicator() != -1) {
				if (dObj.getRecordIndicator() > 3) {
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("T1Appr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("T1Pend.RECORD_INDICATOR > ?", strBufPending);
				} else {
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("T1Appr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("T1Pend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
			String orderBy = " Order By COUNTRY, LE_BOOK, DATA_SOURCE, YEAR, SEQUENCE_HC";
			return getQueryPopupResults(dObj, strBufPending, strBufApprove, strWhereNotExists, orderBy, params);

		} catch (Exception ex) {

			ex.printStackTrace();
			logger.error(((strBufApprove == null) ? "strBufApprove is Null" : strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending == null) ? "strBufPending is Null" : strBufPending.toString()));

			if (params != null)
				for (int i = 0; i < params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}

	public List<HeadCountVb> getQueryResults(HeadCountVb dObj, int intStatus) {
		setServiceDefaults();
		List<HeadCountVb> collTemp = null;
		final int intKeyFieldsCount =5;
		String strQueryAppr = new String("Select  T1.COUNTRY, T1.LE_BOOK, T1.DATA_SOURCE_AT,  T1.DATA_SOURCE, T1.SEQUENCE_HC, T1.YEAR,  T1.HEADCOUNT_TYPE_NT, T1.HEADCOUNT_TYPE, "+   
				" T1.JOB_CODE,  T1.POSITION_GRADE_AT, T1.POSITION_GRADE, T1.NATIONALITY,   T1.VISION_OUC, T6.OUC_DESCRIPTION,   "+
				" T1.COUNT_01 , T1.COUNT_02, T1.COUNT_03, T1.COUNT_04, T1.COUNT_05, T1.COUNT_06, "+
				" T1.COUNT_07, T1.COUNT_08, T1.COUNT_09, T1.COUNT_10, T1.COUNT_11, T1.COUNT_12, "+
				" T1.HEADCOUNT_STATUS_NT, T1.HEADCOUNT_STATUS,  T1.RECORD_INDICATOR_NT,   "+
				" T1.RECORD_INDICATOR, T1.MAKER,   T1.VERIFIER, T1.INTERNAL_STATUS, "+    
				" Format(T1.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, "+   
				" Format(T1.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, "+    
				" T3.MRL_LINE MRL_LINE, T5.MRL_DESCRIPTION MRL_DESCRIPTION, T3.FRL_LINE FRL_LINE, T4.FRL_DESCRIPTION FRL_DESCRIPTION "+    
				" From (Select P1.*, P2.JOB_GROUP from Headcount P1, Job_Codes P2 Where P1.JOB_CODE = P2.JOB_CODE) T1 LEFT OUTER JOIN "+
                " HEADCOUNT_MAPPINGS T3 ON T1.HEADCOUNT_TYPE = T3.HEADCOUNT_TYPE AND T1.JOB_GROUP = T3.JOB_GROUP "+
                " LEFT OUTER JOIN FRL_LINES T4 ON T3.FRL_LINE = T4.FRL_LINE LEFT OUTER JOIN MRL_LINES T5 ON "+
                " T3.MRL_LINE = T5.MRL_LINE LEFT OUTER JOIN OUC_CODES T6 ON T1.VISION_OUC = T6.VISION_OUC "+
                " WHERE T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.DATA_SOURCE = ? AND  T1.SEQUENCE_HC = ? AND T1.YEAR = ? "); 
		String strQueryPend = new String("Select T1.COUNTRY, T1.LE_BOOK, T1.DATA_SOURCE_AT,  T1.DATA_SOURCE, T1.SEQUENCE_HC, T1.YEAR,  T1.HEADCOUNT_TYPE_NT, T1.HEADCOUNT_TYPE, "+   
				" T1.JOB_CODE,  T1.POSITION_GRADE_AT, T1.POSITION_GRADE, T1.NATIONALITY,   T1.VISION_OUC, T6.OUC_DESCRIPTION,  "+
				" T1.COUNT_01 , T1.COUNT_02, T1.COUNT_03, T1.COUNT_04, T1.COUNT_05, T1.COUNT_06, "+
				" T1.COUNT_07, T1.COUNT_08, T1.COUNT_09, T1.COUNT_10, T1.COUNT_11, T1.COUNT_12, "+
				" T1.HEADCOUNT_STATUS_NT, T1.HEADCOUNT_STATUS,  T1.RECORD_INDICATOR_NT, "+
				" T1.RECORD_INDICATOR, T1.MAKER,   T1.VERIFIER, T1.INTERNAL_STATUS, "+   
				" Format(T1.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, "+   
				" Format(T1.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, "+   
				" T3.MRL_LINE MRL_LINE, T5.MRL_DESCRIPTION MRL_DESCRIPTION, T3.FRL_LINE FRL_LINE, T4.FRL_DESCRIPTION FRL_DESCRIPTION "+     
				" From (Select P1.*, P2.JOB_GROUP from Headcount_Pend P1, Job_Codes P2 Where P1.JOB_CODE = P2.JOB_CODE) T1 "+
				" LEFT OUTER JOIN HEADCOUNT_MAPPINGS T3 ON T1.HEADCOUNT_TYPE = T3.HEADCOUNT_TYPE AND T1.JOB_GROUP = T3.JOB_GROUP "+ 
                " LEFT OUTER JOIN FRL_LINES T4 ON T3.FRL_LINE = T4.FRL_LINE LEFT OUTER JOIN MRL_LINES T5 ON "+ 
                " T3.MRL_LINE = T5.MRL_LINE LEFT OUTER JOIN OUC_CODES T6 ON T1.VISION_OUC = T6.VISION_OUC "+
                " WHERE T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.DATA_SOURCE = ? AND  T1.SEQUENCE_HC = ? AND T1.YEAR = ?"); 
				
				Object objParams[] = new Object[intKeyFieldsCount];
				objParams[0] = new String(dObj.getCountry());//[COUNTRY]
				objParams[1] = new String(dObj.getLeBook());//[LE_BOOK]
				objParams[2] = new String(dObj.getDataSource());//[DATA_SOURCE]
				objParams[3] = new Integer(dObj.getSequenceHc());//[SEQUENCE_HC]
				objParams[4] = new Integer(dObj.getYear());//[YEAR]

		try {
			if (!dObj.isVerificationRequired()) {
				intStatus = 0;
			}
			if (intStatus == 0) {
				logger.info("Executing approved query");
				collTemp =
						getJdbcTemplate().query(strQueryAppr.toString(), objParams, getMapper());
			} else {
				logger.info("Executing pending query");
				collTemp =
						getJdbcTemplate().query(strQueryPend.toString(), objParams, getMapper());
			}
			return collTemp;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for (int i = 0; i < objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public List<HeadCountVb> queryResults(HeadCountVb dObj, int intStatus) {

		List<HeadCountVb> collTemp = null;
		final int intKeyFieldsCount =5;
		String strQueryAppr = new String("Select "+  
				" T1.COUNTRY, T1.LE_BOOK, T1.DATA_SOURCE_AT,  T1.DATA_SOURCE, T1.SEQUENCE_HC, T1.YEAR,  T1.HEADCOUNT_TYPE_NT, T1.HEADCOUNT_TYPE, "+  
				" T1.JOB_CODE,  T1.POSITION_GRADE_AT, T1.POSITION_GRADE, T1.NATIONALITY,   T1.VISION_OUC, T6.OUC_DESCRIPTION, "+  
				" RTRIM(LTRIM(format(T1.COUNT_01,'N2'))) AS COUNT_01 , "+ 
				" RTRIM(LTRIM(format(T1.COUNT_02 ,'N2'))) AS COUNT_02  , "+
				" RTRIM(LTRIM(format(T1.COUNT_03 ,'N2'))) AS COUNT_03  , "+
				" RTRIM(LTRIM(format(T1.COUNT_04 ,'N2'))) AS COUNT_04  , "+
				" RTRIM(LTRIM(format(T1.COUNT_05 ,'N2'))) AS COUNT_05  , "+
				" RTRIM(LTRIM(format(T1.COUNT_06 ,'N2'))) AS COUNT_06  , "+
				" RTRIM(LTRIM(format(T1.COUNT_07 ,'N2'))) AS COUNT_07  , "+
				" RTRIM(LTRIM(format(T1.COUNT_08 ,'N2'))) AS COUNT_08  , "+
				" RTRIM(LTRIM(format(T1.COUNT_09 ,'N2'))) AS COUNT_09  , "+
				" RTRIM(LTRIM(format(T1.COUNT_10 ,'N2'))) AS COUNT_10 , "+
				" RTRIM(LTRIM(format(T1.COUNT_11 ,'N2'))) AS COUNT_11 , "+
				" RTRIM(LTRIM(format(T1.COUNT_12 ,'N2'))) AS COUNT_12 , "+
				" T1.HEADCOUNT_STATUS_NT, T1.HEADCOUNT_STATUS,  T1.RECORD_INDICATOR_NT,"+  
				" T1.RECORD_INDICATOR, T1.MAKER,   T1.VERIFIER, T1.INTERNAL_STATUS,   "+
				" Format(T1.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+  
				" Format(T1.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,   "+
				" T3.MRL_LINE MRL_LINE, T5.MRL_DESCRIPTION MRL_DESCRIPTION, T3.FRL_LINE FRL_LINE, T4.FRL_DESCRIPTION FRL_DESCRIPTION "+   
				" From (Select P1.*, P2.JOB_GROUP from Headcount P1, Job_Codes P2 Where "+
				" P1.JOB_CODE = P2.JOB_CODE) T1 LEFT OUTER JOIN "+
				" HEADCOUNT_MAPPINGS T3 ON T1.HEADCOUNT_TYPE = T3.HEADCOUNT_TYPE AND T1.JOB_GROUP = T3.JOB_GROUP "+
				" LEFT OUTER JOIN FRL_LINES T4 ON T3.FRL_LINE = T4.FRL_LINE LEFT OUTER JOIN MRL_LINES T5 ON "+
				" T3.MRL_LINE = T5.MRL_LINE LEFT OUTER JOIN OUC_CODES T6 ON T1.VISION_OUC = T6.VISION_OUC "+
				" WHERE T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.DATA_SOURCE = ? AND  T1.SEQUENCE_HC = ? AND T1.YEAR = ? "); 

		String strQueryPend = new String("Select " +  
				" T1.COUNTRY, T1.LE_BOOK, T1.DATA_SOURCE_AT,  T1.DATA_SOURCE, T1.SEQUENCE_HC, T1.YEAR,  T1.HEADCOUNT_TYPE_NT, T1.HEADCOUNT_TYPE, " +  
				" T1.JOB_CODE,  T1.POSITION_GRADE_AT, T1.POSITION_GRADE, T1.NATIONALITY,   T1.VISION_OUC, T6.OUC_DESCRIPTION,  " +
				" RTRIM(LTRIM(format(T1.COUNT_01,'N2'))) AS COUNT_01 , " +  
				" RTRIM(LTRIM(format(T1.COUNT_02 ,'N2'))) AS COUNT_02  , " +
				" RTRIM(LTRIM(format(T1.COUNT_03 ,'N2'))) AS COUNT_03  , " +
				" RTRIM(LTRIM(format(T1.COUNT_04 ,'N2'))) AS COUNT_04  , " +
				" RTRIM(LTRIM(format(T1.COUNT_05 ,'N2'))) AS COUNT_05  , " +
				" RTRIM(LTRIM(format(T1.COUNT_06 ,'N2'))) AS COUNT_06  , " +
				" RTRIM(LTRIM(format(T1.COUNT_07 ,'N2'))) AS COUNT_07  , " +
				" RTRIM(LTRIM(format(T1.COUNT_08 ,'N2'))) AS COUNT_08  , " +
				" RTRIM(LTRIM(format(T1.COUNT_09 ,'N2'))) AS COUNT_09  , " +
				" RTRIM(LTRIM(format(T1.COUNT_10 ,'N2'))) AS COUNT_10 , " +
				" RTRIM(LTRIM(format(T1.COUNT_11 ,'N2'))) AS COUNT_11 , " +
				" RTRIM(LTRIM(format(T1.COUNT_12 ,'N2'))) AS COUNT_12 , " +				
				" T1.HEADCOUNT_STATUS_NT, T1.HEADCOUNT_STATUS,  T1.RECORD_INDICATOR_NT,  " + 
				" T1.RECORD_INDICATOR, T1.MAKER,   T1.VERIFIER, T1.INTERNAL_STATUS,   " + 
				" Format(T1.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +  
				" Format(T1.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,   " + 
				" T3.MRL_LINE MRL_LINE, T5.MRL_DESCRIPTION MRL_DESCRIPTION, T3.FRL_LINE FRL_LINE, T4.FRL_DESCRIPTION FRL_DESCRIPTION " +   
				" From (Select P1.*, P2.JOB_GROUP " + 
				" from Headcount_Pend P1, Job_Codes P2 " + 
				" Where P1.JOB_CODE = P2.JOB_CODE) T1 LEFT OUTER JOIN "+
                " HEADCOUNT_MAPPINGS T3 ON T1.HEADCOUNT_TYPE = T3.HEADCOUNT_TYPE AND T1.JOB_GROUP = T3.JOB_GROUP "+
                " LEFT OUTER JOIN FRL_LINES T4 ON T3.FRL_LINE = T4.FRL_LINE LEFT OUTER JOIN MRL_LINES T5 ON "+
                " T3.MRL_LINE = T5.MRL_LINE LEFT OUTER JOIN OUC_CODES T6 ON T1.VISION_OUC = T6.VISION_OUC "+
                " WHERE T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.DATA_SOURCE = ? AND  T1.SEQUENCE_HC = ? AND T1.YEAR = ? "); 
				
				Object objParams[] = new Object[intKeyFieldsCount];
				objParams[0] = new String(dObj.getCountry());//[COUNTRY]
				objParams[1] = new String(dObj.getLeBook());//[LE_BOOK]
				objParams[2] = new String(dObj.getDataSource());//[DATA_SOURCE]
				objParams[3] = new Integer(dObj.getSequenceHc());//[SEQUENCE_HC]
				objParams[4] = new Integer(dObj.getYear());//[YEAR]

		try {
			if (!dObj.isVerificationRequired()) {
				intStatus = 0;
			}
			if (intStatus == 0) {
				logger.info("Executing approved query");
				collTemp =
						getJdbcTemplate().query(strQueryAppr.toString(), objParams, getMapper());
			} else {
				logger.info("Executing pending query");
				collTemp =
						getJdbcTemplate().query(strQueryPend.toString(), objParams, getMapper());
			}
			return collTemp;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for (int i = 0; i < objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<HeadCountVb> selectApprovedRecord(HeadCountVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<HeadCountVb> doSelectPendingRecord(HeadCountVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected int getStatus(HeadCountVb records) {
		return records.getHeadcountStatus();
	}

	@Override
	protected void setStatus(HeadCountVb vObject, int status) {
		vObject.setHeadcountStatus(status);
	}

	@Override
	protected int doInsertionAppr(HeadCountVb vObject) {
		String query = "Insert Into HEADCOUNT ( COUNTRY, LE_BOOK, DATA_SOURCE_AT, DATA_SOURCE, SEQUENCE_HC, "+
			"YEAR, HEADCOUNT_TYPE_NT, HEADCOUNT_TYPE, JOB_CODE, POSITION_GRADE_AT, POSITION_GRADE, "+
			"NATIONALITY, VISION_OUC, COUNT_01, COUNT_02, COUNT_03, COUNT_04, COUNT_05, COUNT_06, "+
			"COUNT_07, COUNT_08, COUNT_09, COUNT_10, COUNT_11, COUNT_12, HEADCOUNT_STATUS_NT, HEADCOUNT_STATUS, "+
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "+
			"DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getSequenceHc(), vObject.getYear(), 
			vObject.getHeadcountTypeNt(), vObject.getHeadcountType(), vObject.getJobCode(),
			vObject.getPositionGradeAt(), vObject.getPositionGrade(), vObject.getNationality(), vObject.getVisionOuc(), vObject.getCount01(),
			vObject.getCount02(), vObject.getCount03(), vObject.getCount04(), vObject.getCount05(), vObject.getCount06(), vObject.getCount07(),
			vObject.getCount08(), vObject.getCount09(), vObject.getCount10(), vObject.getCount11(), vObject.getCount12(), 
			vObject.getHeadcountStatusNt(), vObject.getHeadcountStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), 
			vObject.getInternalStatus()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doInsertionPend(HeadCountVb vObject) {
		String query = "Insert Into HEADCOUNT_PEND ( COUNTRY, LE_BOOK, DATA_SOURCE_AT, DATA_SOURCE, SEQUENCE_HC, "+
			"YEAR, HEADCOUNT_TYPE_NT, HEADCOUNT_TYPE, JOB_CODE, POSITION_GRADE_AT, POSITION_GRADE, "+
			"NATIONALITY, VISION_OUC, COUNT_01, COUNT_02, COUNT_03, COUNT_04, COUNT_05, COUNT_06, "+
			"COUNT_07, COUNT_08, COUNT_09, COUNT_10, COUNT_11, COUNT_12, HEADCOUNT_STATUS_NT, HEADCOUNT_STATUS, "+
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "+
			"DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getSequenceHc(), vObject.getYear(), 
			vObject.getHeadcountTypeNt(), vObject.getHeadcountType(), vObject.getJobCode(),
			vObject.getPositionGradeAt(), vObject.getPositionGrade(), vObject.getNationality(), vObject.getVisionOuc(), vObject.getCount01(),
			vObject.getCount02(), vObject.getCount03(), vObject.getCount04(), vObject.getCount05(), vObject.getCount06(), vObject.getCount07(),
			vObject.getCount08(), vObject.getCount09(), vObject.getCount10(), vObject.getCount11(), vObject.getCount12(), 
			vObject.getHeadcountStatusNt(), vObject.getHeadcountStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), 
			vObject.getInternalStatus()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doInsertionPendWithDc(HeadCountVb vObject) {
		String query = "Insert Into HEADCOUNT_PEND ( COUNTRY, LE_BOOK, DATA_SOURCE_AT, DATA_SOURCE, SEQUENCE_HC, "+
			"YEAR, HEADCOUNT_TYPE_NT, HEADCOUNT_TYPE, JOB_CODE, POSITION_GRADE_AT, POSITION_GRADE, "+
			"NATIONALITY, VISION_OUC, COUNT_01, COUNT_02, COUNT_03, COUNT_04, COUNT_05, COUNT_06, "+
			"COUNT_07, COUNT_08, COUNT_09, COUNT_10, COUNT_11, COUNT_12, HEADCOUNT_STATUS_NT, HEADCOUNT_STATUS, "+
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "+
			"DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getSequenceHc(), vObject.getYear(), 
			vObject.getHeadcountTypeNt(), vObject.getHeadcountType(), vObject.getJobCode(),
			vObject.getPositionGradeAt(), vObject.getPositionGrade(), vObject.getNationality(), vObject.getVisionOuc(), vObject.getCount01(),
			vObject.getCount02(), vObject.getCount03(), vObject.getCount04(), vObject.getCount05(), vObject.getCount06(), vObject.getCount07(),
			vObject.getCount08(), vObject.getCount09(), vObject.getCount10(), vObject.getCount11(), vObject.getCount12(), 
			vObject.getHeadcountStatusNt(), vObject.getHeadcountStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), 
			vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doUpdateAppr(HeadCountVb vObject) {
		String query = "Update HEADCOUNT Set DATA_SOURCE_AT = ?, HEADCOUNT_TYPE_NT = ?, HEADCOUNT_TYPE = ?, "+
			"JOB_CODE = ?, POSITION_GRADE_AT = ?, POSITION_GRADE = ?, NATIONALITY = ?, VISION_OUC = ?, "+
			"COUNT_01 = ?, COUNT_02 = ?, COUNT_03 = ?, COUNT_04 = ?, COUNT_05 = ?, COUNT_06 = ?, "+
			"COUNT_07 = ?, COUNT_08 = ?, COUNT_09 = ?, COUNT_10 = ?, COUNT_11 = ?, COUNT_12 = ?, "+
			"HEADCOUNT_STATUS_NT = ?, HEADCOUNT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, "+
			"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+
			"Where COUNTRY = ? AND LE_BOOK = ? AND DATA_SOURCE = ? AND SEQUENCE_HC = ? AND YEAR = ?";
		Object[] args = { vObject.getDataSourceAt(), vObject.getHeadcountTypeNt(), vObject.getHeadcountType(), vObject.getJobCode(),
			vObject.getPositionGradeAt(), vObject.getPositionGrade(), vObject.getNationality(), vObject.getVisionOuc(), vObject.getCount01(),
			vObject.getCount02(), vObject.getCount03(), vObject.getCount04(), vObject.getCount05(), vObject.getCount06(), vObject.getCount07(),
			vObject.getCount08(), vObject.getCount09(), vObject.getCount10(), vObject.getCount11(), vObject.getCount12(), 
			vObject.getHeadcountStatusNt(), vObject.getHeadcountStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), 
			vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getDataSource(), vObject.getSequenceHc(), vObject.getYear()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doUpdatePend(HeadCountVb vObject) {
		String query = "Update HEADCOUNT_PEND Set DATA_SOURCE_AT = ?, HEADCOUNT_TYPE_NT = ?, HEADCOUNT_TYPE = ?, "+
			"JOB_CODE = ?, POSITION_GRADE_AT = ?, POSITION_GRADE = ?, NATIONALITY = ?, VISION_OUC = ?, "+
			"COUNT_01 = ?, COUNT_02 = ?, COUNT_03 = ?, COUNT_04 = ?, COUNT_05 = ?, COUNT_06 = ?, "+
			"COUNT_07 = ?, COUNT_08 = ?, COUNT_09 = ?, COUNT_10 = ?, COUNT_11 = ?, COUNT_12 = ?, "+
			"HEADCOUNT_STATUS_NT = ?, HEADCOUNT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, "+
			"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+
			"Where COUNTRY = ? AND LE_BOOK = ? AND DATA_SOURCE = ? AND SEQUENCE_HC = ? AND YEAR = ?";
		Object[] args = { vObject.getDataSourceAt(), vObject.getHeadcountTypeNt(), vObject.getHeadcountType(), vObject.getJobCode(),
			vObject.getPositionGradeAt(), vObject.getPositionGrade(), vObject.getNationality(), vObject.getVisionOuc(), vObject.getCount01(),
			vObject.getCount02(), vObject.getCount03(), vObject.getCount04(), vObject.getCount05(), vObject.getCount06(), vObject.getCount07(),
			vObject.getCount08(), vObject.getCount09(), vObject.getCount10(), vObject.getCount11(), vObject.getCount12(), 
			vObject.getHeadcountStatusNt(), vObject.getHeadcountStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), 
			vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getDataSource(), vObject.getSequenceHc(), vObject.getYear()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doDeleteAppr(HeadCountVb vObject) {
		String query = "Delete From HEADCOUNT Where COUNTRY = ? AND LE_BOOK = ? AND DATA_SOURCE = ? AND SEQUENCE_HC = ? AND YEAR = ?";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getDataSource(),vObject.getSequenceHc(),vObject.getYear()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int deletePendingRecord(HeadCountVb vObject) {
		String query = "Delete From HEADCOUNT_PEND Where COUNTRY = ? AND LE_BOOK = ? AND DATA_SOURCE = ? AND SEQUENCE_HC = ? AND YEAR = ?";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getDataSource(),vObject.getSequenceHc(),vObject.getYear()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected String frameErrorMessage(HeadCountVb vObject, String strOperation) {
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + ",SEQUENCE_HC:" + vObject.getSequenceHc();
			strErrMsg =  strErrMsg + ",YEAR:" + vObject.getYear();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";

		} catch (Exception ex) {
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}

	@Override
	protected String getAuditString(HeadCountVb vObject) {
		StringBuffer strAudit = new StringBuffer("");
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

		strAudit.append(vObject.getDataSourceAt());
		strAudit.append("!|#");
		if(vObject.getDataSource() != null)
			strAudit.append(vObject.getDataSource().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getSequenceHc());
		strAudit.append("!|#");
		strAudit.append(vObject.getYear());
		strAudit.append("!|#");
		strAudit.append(vObject.getHeadcountTypeNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getHeadcountType());
		strAudit.append("!|#");
		if(vObject.getJobCode() != null)
			strAudit.append(vObject.getJobCode().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getPositionGradeAt());
		strAudit.append("!|#");
		if(vObject.getPositionGrade() != null)
			strAudit.append(vObject.getPositionGrade().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getNationality() != null)
			strAudit.append(vObject.getNationality().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getVisionOuc() != null)
			strAudit.append(vObject.getVisionOuc().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCount01());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount02());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount03());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount04());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount05());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount06());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount07());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount08());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount09());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount10());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount11());
		strAudit.append("!|#");
		strAudit.append(vObject.getCount12());
		strAudit.append("!|#");
		strAudit.append(vObject.getHeadcountStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getHeadcountStatus());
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
		return strAudit.toString();
	}

	@Override
	protected void setServiceDefaults() {
		serviceName = "Headcount";
		serviceDesc = "HeadCount";
		tableName = "HEADCOUNT";
		childTableName = "HEADCOUNT";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}