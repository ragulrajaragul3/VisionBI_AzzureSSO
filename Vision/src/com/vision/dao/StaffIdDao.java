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
import com.vision.vb.StaffIdVb;

public class StaffIdDao extends AbstractDao<StaffIdVb>{
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				StaffIdVb accountOfficersVb = new StaffIdVb();
				accountOfficersVb.setCountry(rs.getString("COUNTRY"));
				accountOfficersVb.setLeBook(rs.getString("LE_BOOK"));
				accountOfficersVb.setStaffId(rs.getString("STAFF_ID"));
				accountOfficersVb.setStaffName(rs.getString("STAFF_NAME"));
				accountOfficersVb.setDateOfEmployment(rs.getString("DATE_OF_EMPLOYMENT"));
				accountOfficersVb.setGradeCode(rs.getString("GRADE_CODE"));
				accountOfficersVb.setGradeCodeDesc(rs.getString("GRADE_CODE_DESC"));
				accountOfficersVb.setRoleCodeAt(rs.getInt("ROLE_CODE_AT"));
				accountOfficersVb.setRoleCode(rs.getString("ROLE_CODE"));
				accountOfficersVb.setReportingLine(rs.getString("REPORTING_LINE"));
				accountOfficersVb.setReportingLineName(rs.getString("REPORTING_LINE_NAME"));
				accountOfficersVb.setVisionOuc(rs.getString("VISION_OUC"));
				accountOfficersVb.setCostCenter(rs.getString("COST_CENTER"));
				accountOfficersVb.setVendorCodeAt(rs.getInt("VENDOR_CODE_AT"));
				accountOfficersVb.setVendorCode(rs.getString("VENDOR_CODE"));
				accountOfficersVb.setVisionOucDesc(rs.getString("VISION_OUC_DESC"));
				accountOfficersVb.setStfAttribute1At(rs.getInt("STF_ATTRIBUTE_1_AT"));
				accountOfficersVb.setStfAttribute1(rs.getString("STF_ATTRIBUTE_1"));
				accountOfficersVb.setStfAttribute2At(rs.getInt("STF_ATTRIBUTE_2_AT"));
				accountOfficersVb.setStfAttribute2(rs.getString("STF_ATTRIBUTE_2"));
				accountOfficersVb.setStfAttribute3At(rs.getInt("STF_ATTRIBUTE_3_AT"));
				accountOfficersVb.setStfAttribute3(rs.getString("STF_ATTRIBUTE_3"));
				
				if(rs.getString("CBA_USER_ID")!= null){
					accountOfficersVb.setCbaUserId((rs.getString("CBA_USER_ID")));
				}else{
					accountOfficersVb.setCbaUserId("");
				}
				accountOfficersVb.setStfStatusNt(rs.getInt("STF_STATUS_NT"));
				accountOfficersVb.setStfStatus(rs.getInt("STF_STATUS"));
				accountOfficersVb.setDbStatus(rs.getInt("STF_STATUS"));
				accountOfficersVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				accountOfficersVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				accountOfficersVb.setMaker(rs.getLong("MAKER"));
				accountOfficersVb.setVerifier(rs.getLong("VERIFIER"));
				accountOfficersVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				accountOfficersVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				accountOfficersVb.setDateCreation(rs.getString("DATE_CREATION"));
				return accountOfficersVb;
			}
		};
		return mapper;
	}
	public List<StaffIdVb> getQueryPopupResults(StaffIdVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.STAFF_ID, TAppr.STAFF_NAME," +
			"Format(TAppr.DATE_OF_EMPLOYMENT, 'dd-MM-yyyy') DATE_OF_EMPLOYMENT, TAppr.GRADE_CODE,(SELECT GRADE_DESCRIPTION FROM BANK_GRADES BG WHERE BG.GRADE_CODE = TAppr.GRADE_CODE) AS GRADE_CODE_DESC," +
			"TAppr.ROLE_CODE_AT, TAppr.ROLE_CODE, TAppr.REPORTING_LINE," +
			"(SELECT STF.STAFF_NAME FROM STAFF_ID STF WHERE STF.COUNTRY = TAppr.COUNTRY AND STF.LE_BOOK = TAppr.LE_BOOK AND STF.STAFF_ID = TAppr.REPORTING_LINE) AS REPORTING_LINE_NAME," +
			"TAppr.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = TAppr.VISION_OUC ) AS VISION_OUC_DESC ,TAppr.COST_CENTER, TAppr.VENDOR_CODE_AT," +
			"TAppr.VENDOR_CODE, TAppr.STF_ATTRIBUTE_1_AT, TAppr.STF_ATTRIBUTE_1," +
			"TAppr.STF_ATTRIBUTE_2_AT, TAppr.STF_ATTRIBUTE_2," +
			"TAppr.STF_ATTRIBUTE_3_AT, TAppr.STF_ATTRIBUTE_3, TAppr.CBA_USER_ID," +
			"TAppr.STF_STATUS_NT, TAppr.STF_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From STAFF_ID TAppr ");
		String strWhereNotExists = new String( "Not Exists (Select * From STAFF_ID_PEND TPend" +
			" Where TPend.COUNTRY = TAppr.COUNTRY" +
			" And TPend.LE_BOOK = TAppr.LE_BOOK" +
			" And TPend.STAFF_ID = TAppr.STAFF_ID)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.STAFF_ID, TPend.STAFF_NAME," +
			"Format(TPend.DATE_OF_EMPLOYMENT, 'dd-MM-yyyy') DATE_OF_EMPLOYMENT, TPend.GRADE_CODE,(SELECT GRADE_DESCRIPTION FROM BANK_GRADES BG WHERE BG.GRADE_CODE = TPend.GRADE_CODE) AS GRADE_CODE_DESC," +
			"TPend.ROLE_CODE_AT, TPend.ROLE_CODE, TPend.REPORTING_LINE," +
			"(SELECT STF.STAFF_NAME FROM STAFF_ID STF WHERE STF.COUNTRY = TPend.COUNTRY AND STF.LE_BOOK = TPend.LE_BOOK AND STF.STAFF_ID = TPend.REPORTING_LINE) AS REPORTING_LINE_NAME," +
			"TPend.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES OC  WHERE OC.VISION_OUC = TPend.VISION_OUC ) AS VISION_OUC_DESC, TPend.COST_CENTER, TPend.VENDOR_CODE_AT," +
			"TPend.VENDOR_CODE, TPend.STF_ATTRIBUTE_1_AT, TPend.STF_ATTRIBUTE_1," +
			"TPend.STF_ATTRIBUTE_2_AT, TPend.STF_ATTRIBUTE_2," +
			"TPend.STF_ATTRIBUTE_3_AT, TPend.STF_ATTRIBUTE_3, TPend.CBA_USER_ID," +
			"TPend.STF_STATUS_NT, TPend.STF_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From STAFF_ID_PEND TPend ");
		
		try
		{
			//check if the column [STF_STATUS] should be included in the query
			if (dObj.getStfStatus() != -1)
			{
				params.addElement(new Integer(dObj.getStfStatus()));
				CommonUtils.addToQuery("TAppr.STF_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.STF_STATUS = ?", strBufPending);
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
			if (ValidationUtil.isValid(dObj.getStaffId()))
			{
				params.addElement("%" + dObj.getStaffId() + "%");
				CommonUtils.addToQuery("TAppr.STAFF_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.STAFF_ID LIKE ?", strBufPending);
			}

			//check if the column [STAFF_NAME] should be included in the query
			if (ValidationUtil.isValid(dObj.getStaffName()))
			{
				params.addElement("%" + dObj.getStaffName().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.STAFF_NAME) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.STAFF_NAME) LIKE ?", strBufPending);
			}
			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement("%" + dObj.getVisionOuc().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.VISION_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_OUC LIKE ?", strBufPending);
			}
			
			//check if the column [STF_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getStfAttribute1()) && !"-1".equalsIgnoreCase(dObj.getStfAttribute1()))
			{
				params.addElement(dObj.getStfAttribute1());
				CommonUtils.addToQuery("TAppr.STF_ATTRIBUTE_1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.STF_ATTRIBUTE_1 = ?", strBufPending);
			}
			//check if the column [STF_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getStfAttribute2()) && !"-1".equalsIgnoreCase(dObj.getStfAttribute2()))
			{
				params.addElement(dObj.getStfAttribute2());
				CommonUtils.addToQuery("TAppr.STF_ATTRIBUTE_2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.STF_ATTRIBUTE_2 = ?", strBufPending);
			}
			//check if the column [STF_ATTRIBUTE_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getStfAttribute3()) && !"-1".equalsIgnoreCase(dObj.getStfAttribute3()))
			{
				params.addElement(dObj.getStfAttribute2());
				CommonUtils.addToQuery("TAppr.STF_ATTRIBUTE_3 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.STF_ATTRIBUTE_3 = ?", strBufPending);
			}
			
			//check if the column [GRADE_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbaUserId()))
			{
				params.addElement("%" + dObj.getCbaUserId() + "%");
				CommonUtils.addToQuery("TAppr.CBA_USER_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CBA_USER_ID LIKE ?", strBufPending);
			}
			//check if the column [GRADE_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getGradeCode()))
			{
				params.addElement("%" + dObj.getGradeCode() + "%");
				CommonUtils.addToQuery("TAppr.GRADE_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GRADE_CODE LIKE ?", strBufPending);
			}			
			//check if the column [ROLE_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getRoleCode()) && !"-1".equalsIgnoreCase(dObj.getStfAttribute3()))
			{
				params.addElement(dObj.getRoleCode());
				CommonUtils.addToQuery("TAppr.ROLE_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ROLE_CODE = ?", strBufPending);
			}
			//check if the column [VENDOR_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getVendorCode()) && !"-1".equalsIgnoreCase(dObj.getVendorCode()))
			{
				params.addElement(dObj.getVendorCode());
				CommonUtils.addToQuery("TAppr.VENDOR_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VENDOR_CODE = ?", strBufPending);
			}
			//check if the column [COST_CENTER] should be included in the query
			if (ValidationUtil.isValid(dObj.getCostCenter()))
			{
				params.addElement("%" + dObj.getCostCenter()+ "%");
				CommonUtils.addToQuery("TAppr.COST_CENTER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COST_CENTER LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReportingLine()))
			{
				params.addElement("%" + dObj.getReportingLine() + "%");
				CommonUtils.addToQuery("TAppr.REPORTING_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REPORTING_LINE LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDateOfEmployment()))
			{
				String endDate=dObj.getDateOfEmployment();
				if(endDate.trim().indexOf(" ")>-1){
					params.addElement(dObj.getDateOfEmployment());
					CommonUtils.addToQuery("TAppr.DATE_OF_EMPLOYMENT = CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.DATE_OF_EMPLOYMENT = CONVERT(date, ?, 103) ", strBufPending);
				}else{
					params.addElement(endDate.trim());
					params.addElement(endDate.trim());
					CommonUtils.addToQuery("TAppr.DATE_OF_EMPLOYMENT BETWEEN CONVERT(date, ?, 103) AND CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.DATE_OF_EMPLOYMENT BETWEEN CONVERT(date, ?, 103) AND CONVERT(date, ?, 103) ", strBufPending);
				}
			}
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
			String orderBy=" Order By COUNTRY, LE_BOOK, STAFF_ID";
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
	public List<StaffIdVb> getQueryResults(StaffIdVb dObj, int intStatus){

		List<StaffIdVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.STAFF_ID, TAppr.STAFF_NAME," +
			"Format(TAppr.DATE_OF_EMPLOYMENT, 'dd-MM-yyyy') DATE_OF_EMPLOYMENT, TAppr.GRADE_CODE,(SELECT GRADE_DESCRIPTION FROM BANK_GRADES BG WHERE BG.GRADE_CODE = TAppr.GRADE_CODE) AS GRADE_CODE_DESC," +
			"TAppr.ROLE_CODE_AT, TAppr.ROLE_CODE, TAppr.REPORTING_LINE," +
			"(SELECT STF.STAFF_NAME FROM STAFF_ID STF WHERE STF.COUNTRY = TAppr.COUNTRY AND STF.LE_BOOK = TAppr.LE_BOOK AND STF.STAFF_ID = TAppr.REPORTING_LINE) AS REPORTING_LINE_NAME," +
			"TAppr.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = TAppr.VISION_OUC ) AS VISION_OUC_DESC ,TAppr.COST_CENTER, TAppr.VENDOR_CODE_AT," +
			"TAppr.VENDOR_CODE, TAppr.STF_ATTRIBUTE_1_AT, TAppr.STF_ATTRIBUTE_1," +
			"TAppr.STF_ATTRIBUTE_2_AT, TAppr.STF_ATTRIBUTE_2," +
			"TAppr.STF_ATTRIBUTE_3_AT, TAppr.STF_ATTRIBUTE_3, TAppr.CBA_USER_ID," +
			"TAppr.STF_STATUS_NT, TAppr.STF_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From STAFF_ID TAppr " + 
			"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.STAFF_ID = ?");


		String strQueryPend = new String("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.STAFF_ID, TPend.STAFF_NAME," +
			"Format(TPend.DATE_OF_EMPLOYMENT, 'dd-MM-yyyy') DATE_OF_EMPLOYMENT, TPend.GRADE_CODE,(SELECT GRADE_DESCRIPTION FROM BANK_GRADES BG WHERE BG.GRADE_CODE = TPend.GRADE_CODE) AS GRADE_CODE_DESC," +
			"TPend.ROLE_CODE_AT, TPend.ROLE_CODE, TPend.REPORTING_LINE," +
			"(SELECT STF.STAFF_NAME FROM STAFF_ID STF WHERE STF.COUNTRY = TPend.COUNTRY AND STF.LE_BOOK = TPend.LE_BOOK AND STF.STAFF_ID = TPend.REPORTING_LINE) AS REPORTING_LINE_NAME," +
			"TPend.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES OC  WHERE OC.VISION_OUC = TPend.VISION_OUC ) AS VISION_OUC_DESC, TPend.COST_CENTER, TPend.VENDOR_CODE_AT," +
			"TPend.VENDOR_CODE, TPend.STF_ATTRIBUTE_1_AT, TPend.STF_ATTRIBUTE_1," +
			"TPend.STF_ATTRIBUTE_2_AT, TPend.STF_ATTRIBUTE_2," +
			"TPend.STF_ATTRIBUTE_3_AT, TPend.STF_ATTRIBUTE_3, TPend.CBA_USER_ID," +
			"TPend.STF_STATUS_NT, TPend.STF_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From STAFF_ID_PEND TPend " + 
			"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.STAFF_ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getStaffId());	//[STAFF_ID]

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
	protected List<StaffIdVb> selectApprovedRecord(StaffIdVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<StaffIdVb> doSelectPendingRecord(StaffIdVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(StaffIdVb records){return records.getStfStatus();}
	@Override
	protected void setStatus(StaffIdVb vObject,int status){vObject.setStfStatus(status);}
	@Override
	protected int doInsertionAppr(StaffIdVb vObject){
		String query = "Insert Into STAFF_ID ( COUNTRY, LE_BOOK, STAFF_ID, STAFF_NAME, DATE_OF_EMPLOYMENT, " +
		"GRADE_CODE, ROLE_CODE_AT, ROLE_CODE, REPORTING_LINE, VISION_OUC, COST_CENTER, VENDOR_CODE_AT," +
		"VENDOR_CODE, STF_ATTRIBUTE_1_AT, STF_ATTRIBUTE_1, STF_ATTRIBUTE_2_AT, STF_ATTRIBUTE_2," +
		"STF_ATTRIBUTE_3_AT, STF_ATTRIBUTE_3, CBA_USER_ID, STF_STATUS_NT, STF_STATUS, RECORD_INDICATOR_NT," +
		" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getStaffId(), vObject.getStaffName(),vObject.getDateOfEmployment(),
				vObject.getGradeCode(), vObject.getRoleCodeAt(),vObject.getRoleCode(), vObject.getReportingLine(),vObject.getVisionOuc(),vObject.getCostCenter(),vObject.getVendorCodeAt(),
				vObject.getVendorCode(),vObject.getStfAttribute1At(),vObject.getStfAttribute1(),vObject.getStfAttribute2At(),vObject.getStfAttribute2(),
				vObject.getStfAttribute3At(),vObject.getStfAttribute3(), vObject.getCbaUserId(),vObject.getStfStatusNt(),vObject.getStfStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(StaffIdVb vObject){
		String query = "Insert Into STAFF_ID_PEND ( COUNTRY, LE_BOOK, STAFF_ID, STAFF_NAME, DATE_OF_EMPLOYMENT, " +
		"GRADE_CODE, ROLE_CODE_AT, ROLE_CODE, REPORTING_LINE, VISION_OUC, COST_CENTER, VENDOR_CODE_AT," +
		"VENDOR_CODE, STF_ATTRIBUTE_1_AT, STF_ATTRIBUTE_1, STF_ATTRIBUTE_2_AT, STF_ATTRIBUTE_2," +
		"STF_ATTRIBUTE_3_AT, STF_ATTRIBUTE_3, CBA_USER_ID, STF_STATUS_NT, STF_STATUS, RECORD_INDICATOR_NT," +
		" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getStaffId(), vObject.getStaffName(),vObject.getDateOfEmployment(),
				vObject.getGradeCode(), vObject.getRoleCodeAt(),vObject.getRoleCode(), vObject.getReportingLine(),vObject.getVisionOuc(),vObject.getCostCenter(),vObject.getVendorCodeAt(),
				vObject.getVendorCode(),vObject.getStfAttribute1At(),vObject.getStfAttribute1(),vObject.getStfAttribute2At(),vObject.getStfAttribute2(),
				vObject.getStfAttribute3At(),vObject.getStfAttribute3(), vObject.getCbaUserId(),vObject.getStfStatusNt(),vObject.getStfStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(StaffIdVb vObject){
		String query = "Insert Into STAFF_ID_PEND ( COUNTRY, LE_BOOK, STAFF_ID, STAFF_NAME, DATE_OF_EMPLOYMENT, " +
		"GRADE_CODE, ROLE_CODE_AT, ROLE_CODE, REPORTING_LINE, VISION_OUC, COST_CENTER, VENDOR_CODE_AT," +
		"VENDOR_CODE, STF_ATTRIBUTE_1_AT, STF_ATTRIBUTE_1, STF_ATTRIBUTE_2_AT, STF_ATTRIBUTE_2," +
		"STF_ATTRIBUTE_3_AT, STF_ATTRIBUTE_3, CBA_USER_ID, STF_STATUS_NT, STF_STATUS, RECORD_INDICATOR_NT," +
		" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getStaffId(), vObject.getStaffName(),vObject.getDateOfEmployment(),
				vObject.getGradeCode(), vObject.getRoleCodeAt(),vObject.getRoleCode(), vObject.getReportingLine(),vObject.getVisionOuc(),vObject.getCostCenter(),vObject.getVendorCodeAt(),
				vObject.getVendorCode(),vObject.getStfAttribute1At(),vObject.getStfAttribute1(),vObject.getStfAttribute2At(),vObject.getStfAttribute2(),
				vObject.getStfAttribute3At(),vObject.getStfAttribute3(), vObject.getCbaUserId(),vObject.getStfStatusNt(),vObject.getStfStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(StaffIdVb vObject){
		String query = "Update STAFF_ID Set STAFF_NAME = ?, DATE_OF_EMPLOYMENT = CONVERT(datetime, ?, 103), " +
		"GRADE_CODE = ?, ROLE_CODE_AT = ?, ROLE_CODE = ?, REPORTING_LINE = ?, VISION_OUC = ?," +
		"COST_CENTER = ?, VENDOR_CODE_AT = ?, VENDOR_CODE = ?, STF_ATTRIBUTE_1_AT = ?," +
		"STF_ATTRIBUTE_1 = ?, STF_ATTRIBUTE_2_AT = ?, STF_ATTRIBUTE_2 = ?, STF_ATTRIBUTE_3_AT = ?," +
		" STF_ATTRIBUTE_3 = ?, CBA_USER_ID = ?, STF_STATUS_NT = ?, STF_STATUS = ?, RECORD_INDICATOR_NT = ?, " +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()" +
		" Where COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ?";
		Object[] args = { vObject.getStaffName(),vObject.getDateOfEmployment(),
				vObject.getGradeCode(), vObject.getRoleCodeAt(),vObject.getRoleCode(), vObject.getReportingLine(),vObject.getVisionOuc(),vObject.getCostCenter(),vObject.getVendorCodeAt(),
				vObject.getVendorCode(),vObject.getStfAttribute1At(),vObject.getStfAttribute1(),vObject.getStfAttribute2At(),vObject.getStfAttribute2(),
				vObject.getStfAttribute3At(),vObject.getStfAttribute3(), vObject.getCbaUserId(),vObject.getStfStatusNt(),vObject.getStfStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getCountry(),vObject.getLeBook(),vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(StaffIdVb vObject){
		String query = "Update STAFF_ID_PEND Set STAFF_NAME = ?, DATE_OF_EMPLOYMENT = CONVERT(datetime, ?, 103), " +
		"GRADE_CODE = ?, ROLE_CODE_AT = ?, ROLE_CODE = ?, REPORTING_LINE = ?, VISION_OUC = ?," +
		"COST_CENTER = ?, VENDOR_CODE_AT = ?, VENDOR_CODE = ?, STF_ATTRIBUTE_1_AT = ?," +
		"STF_ATTRIBUTE_1 = ?, STF_ATTRIBUTE_2_AT = ?, STF_ATTRIBUTE_2 = ?, STF_ATTRIBUTE_3_AT = ?," +
		" STF_ATTRIBUTE_3 = ?, CBA_USER_ID = ?, STF_STATUS_NT = ?, STF_STATUS = ?, RECORD_INDICATOR_NT = ?, " +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()" +
		" Where COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ?";
		Object[] args = { vObject.getStaffName(),vObject.getDateOfEmployment(),
				vObject.getGradeCode(), vObject.getRoleCodeAt(),vObject.getRoleCode(), vObject.getReportingLine(),vObject.getVisionOuc(),vObject.getCostCenter(),vObject.getVendorCodeAt(),
				vObject.getVendorCode(),vObject.getStfAttribute1At(),vObject.getStfAttribute1(),vObject.getStfAttribute2At(),vObject.getStfAttribute2(),
				vObject.getStfAttribute3At(),vObject.getStfAttribute3(), vObject.getCbaUserId(),vObject.getStfStatusNt(),vObject.getStfStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getCountry(),vObject.getLeBook(),vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(StaffIdVb vObject){
		String query = "Delete From STAFF_ID Where COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(StaffIdVb vObject){
		String query = "Delete From STAFF_ID_PEND Where COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(StaffIdVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",STAFF_ID:" + vObject.getStaffId();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation.  Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation.  Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(StaffIdVb vObject){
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

			if(vObject.getStaffId() != null)
				strAudit.append(vObject.getStaffId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getStaffName() != null)
				strAudit.append(vObject.getStaffName().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateOfEmployment() != null)
				strAudit.append(vObject.getDateOfEmployment().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGradeCode() != null)
				strAudit.append(vObject.getGradeCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getRoleCodeAt());
			strAudit.append("!|#");
			if(vObject.getRoleCode() != null)
				strAudit.append(vObject.getRoleCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getReportingLine() != null)
				strAudit.append(vObject.getReportingLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getVisionOuc() != null)
				strAudit.append(vObject.getVisionOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCostCenter() != null)
				strAudit.append(vObject.getCostCenter().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getVendorCodeAt());
			strAudit.append("!|#");
			if(vObject.getVendorCode() != null)
				strAudit.append(vObject.getVendorCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getStfAttribute1At());
			strAudit.append("!|#");
			if(vObject.getStfAttribute1() != null)
				strAudit.append(vObject.getStfAttribute1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getStfAttribute2At());
			strAudit.append("!|#");
			if(vObject.getStfAttribute2() != null)
				strAudit.append(vObject.getStfAttribute2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getStfAttribute3At());
			strAudit.append("!|#");
			if(vObject.getStfAttribute3() != null)
				strAudit.append(vObject.getStfAttribute3().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getStfStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getStfStatus());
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
			if(vObject.getCbaUserId() != null)
				strAudit.append(vObject.getCbaUserId().trim());
			else
				strAudit.append("NULL");			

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
		serviceName = "StaffId";
		serviceDesc = CommonUtils.getResourceManger().getString("staffId"); //"Staff Id";
		tableName = "STAFF_ID";
		childTableName = "STAFF_ID";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(StaffIdVb accountOfficerVb){
		return getBuildModuleStatus(accountOfficerVb.getCountry(), accountOfficerVb.getLeBook());
	}
}