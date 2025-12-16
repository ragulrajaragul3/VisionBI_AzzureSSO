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
import com.vision.vb.AccountsDlyVb;

public class AccountsDlyDao extends AbstractDao<AccountsDlyVb> {

	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AccountsDlyVb accountsDlyVb = new AccountsDlyVb();
				accountsDlyVb.setCountry(rs.getString("COUNTRY"));
				accountsDlyVb.setLeBook(rs.getString("LE_BOOK"));
				accountsDlyVb.setAccountNo(rs.getString("ACCOUNT_NO"));
				accountsDlyVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				accountsDlyVb.setCurrency(rs.getString("CURRENCY"));
				accountsDlyVb.setAccountName(rs.getString("ACCOUNT_NAME"));
				accountsDlyVb.setVisionGlDr(rs.getString("VISION_GL_DR"));
				accountsDlyVb.setVisionGlCr(rs.getString("VISION_GL_CR"));
				accountsDlyVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				accountsDlyVb.setInterestBasisNt(rs.getInt("INTEREST_BASIS_NT"));
				accountsDlyVb.setInterestBasisDr(rs.getInt("INTEREST_BASIS_DR"));
				accountsDlyVb.setInterestBasisCr(rs.getInt("INTEREST_BASIS_CR"));
				if(rs.getString("INTEREST_RATE_DR")!= null){
					accountsDlyVb.setInterestRateDr((rs.getString("INTEREST_RATE_DR")));
				}else{
					accountsDlyVb.setInterestRateDr("");
				}
				if(rs.getString("INTEREST_RATE_CR")!= null){
					accountsDlyVb.setInterestRateCr((rs.getString("INTEREST_RATE_CR")));
				}else{
					accountsDlyVb.setInterestRateCr("");
				}
				accountsDlyVb.setPoolCode(rs.getString("POOL_CODE"));
				if(rs.getString("INTERNAL_ACID")!= null){
					accountsDlyVb.setInternalAcid((rs.getString("INTERNAL_ACID")));
				}else{
					accountsDlyVb.setInternalAcid("");
				}
				if(rs.getString("CREDIT_LINE")!= null){
					accountsDlyVb.setCreditLine((rs.getString("CREDIT_LINE")));
				}else{
					accountsDlyVb.setCreditLine("");
				}
				accountsDlyVb.setSalesAcquisitionChannelAt(rs.getInt("SALES_ACQUISITION_CHANNEL_AT"));
				if(rs.getString("SALES_ACQUISITION_CHANNEL") != null){
					accountsDlyVb.setSalesAcquisitionChannel(rs.getString("SALES_ACQUISITION_CHANNEL"));
				}else{
					accountsDlyVb.setSalesAcquisitionChannel("");
				}
				if(rs.getString("MARKETING_CAMPAIGN") != null){
					accountsDlyVb.setMarketingCampaign(rs.getString("MARKETING_CAMPAIGN"));
				}else{
					accountsDlyVb.setMarketingCampaign("");	
				}
				if(rs.getString("CROSSSALE_REFER_ID") != null){
					accountsDlyVb.setCrosssaleReferId(rs.getString("CROSSSALE_REFER_ID"));
				}else{
					accountsDlyVb.setCrosssaleReferId("");	
				}
				accountsDlyVb.setCustomerTieringAt(rs.getInt("CUSTOMER_TIERING_AT"));
				if(rs.getString("CUSTOMER_TIERING") != null){
					accountsDlyVb.setCustomerTiering(rs.getString("CUSTOMER_TIERING"));
				}else{
					accountsDlyVb.setCustomerTiering("");
				}
				if(rs.getString("IBAN") != null){
					accountsDlyVb.setStrIBan(rs.getString("IBAN"));
				}else {
					accountsDlyVb.setStrIBan("");	
				}
				accountsDlyVb.setAccrualStatusNt(rs.getInt("ACCRUAL_STATUS_NT"));
				accountsDlyVb.setAccrualStatus(rs.getInt("ACCRUAL_STATUS"));
				if(rs.getString("ACCRUAL_STATUS_DATE")!=null)
					accountsDlyVb.setAccrualStatusDate(rs.getString("ACCRUAL_STATUS_DATE"));
				else
					accountsDlyVb.setAccrualStatusDate("");
				if(rs.getString("ACCOUNT_ACCRUAL_FLAG") != null){
					accountsDlyVb.setAccountAccrualFlag(rs.getString("ACCOUNT_ACCRUAL_FLAG"));
				}else{
					accountsDlyVb.setAccountAccrualFlag("");
				}				
				if(rs.getString("ACCOUNT_ACCRUAL_LIMIT_DATE") != null)
					accountsDlyVb.setAccountAccrualLimitDate(rs.getString("ACCOUNT_ACCRUAL_LIMIT_DATE"));
				else
					accountsDlyVb.setAccountAccrualLimitDate("");
				accountsDlyVb.setAccountTypeAt(rs.getInt("ACCOUNT_TYPE_AT"));
				if(rs.getString("ACCOUNT_TYPE") != null){
					accountsDlyVb.setAccountType(rs.getString("ACCOUNT_TYPE"));
				}else{
					accountsDlyVb.setAccountType("");
				}				
				accountsDlyVb.setAccountAttribute1At(rs.getInt("ACCOUNT_ATTRIBUTE_1_AT"));
				accountsDlyVb.setAccountAttribute2At(rs.getInt("ACCOUNT_ATTRIBUTE_2_AT"));
				accountsDlyVb.setAccountAttribute3At(rs.getInt("ACCOUNT_ATTRIBUTE_3_AT"));
				if(rs.getString("ACCOUNT_ATTRIBUTE_1") != null){
					accountsDlyVb.setAccountAttribute1(rs.getString("ACCOUNT_ATTRIBUTE_1"));
				}else{
					accountsDlyVb.setAccountAttribute1("");
				}
				if(rs.getString("ACCOUNT_ATTRIBUTE_2") != null){
					accountsDlyVb.setAccountAttribute2(rs.getString("ACCOUNT_ATTRIBUTE_2"));
				}else{
					accountsDlyVb.setAccountAttribute2("");
				}
				if(rs.getString("ACCOUNT_ATTRIBUTE_3") != null){
					accountsDlyVb.setAccountAttribute3(rs.getString("ACCOUNT_ATTRIBUTE_3"));
				}else{
					accountsDlyVb.setAccountAttribute3("");
				}
				accountsDlyVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				accountsDlyVb.setGenericOfficeAccount(rs.getString("GENERIC_OFFICE_ACCOUNT"));
				if(rs.getString("OUC_START_POSITION") != null){
					accountsDlyVb.setOucStartPosition(rs.getString("OUC_START_POSITION"));
				}else{
					accountsDlyVb.setOucStartPosition("");
				}
				if(rs.getString("OUC_NUM_OF_CHAR") != null){
					accountsDlyVb.setOucNumOfChar(rs.getString("OUC_NUM_OF_CHAR"));
				}else{
					accountsDlyVb.setOucNumOfChar("");	
				}
				accountsDlyVb.setAccountStatusNt(rs.getInt("ACCOUNT_STATUS_NT"));
				accountsDlyVb.setAccountStatus(rs.getInt("ACCOUNT_STATUS"));
				accountsDlyVb.setDbStatus(rs.getInt("ACCOUNT_STATUS"));
				accountsDlyVb.setAccountStatusDate(rs.getString("ACCOUNT_STATUS_DATE"));
				accountsDlyVb.setAccountOpenDate(rs.getString("ACCOUNT_OPEN_DATE"));
				accountsDlyVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				accountsDlyVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				accountsDlyVb.setAccountIndicatorAt(rs.getInt("ACCOUNT_INDICATOR_AT"));
				accountsDlyVb.setFreezeStatusAt(rs.getInt("FREEZE_STATUS_AT"));
				if(rs.getString("FREEZE_STATUS") != null){
					accountsDlyVb.setFreezeStatus(rs.getString("FREEZE_STATUS"));
				}else{
					accountsDlyVb.setFreezeStatus("");
				}				
				if(rs.getString("ACCOUNT_INDICATOR") != null){
					accountsDlyVb.setAccountIndicator(rs.getString("ACCOUNT_INDICATOR"));
				}else{
					accountsDlyVb.setAccountIndicator("");
				}				
				accountsDlyVb.setVisionOuc(rs.getString("VISION_OUC"));
				accountsDlyVb.setVisionSbuAT(rs.getInt("VISION_SBU_AT"));
				accountsDlyVb.setVisionSbu(rs.getString("VISION_SBU"));
				accountsDlyVb.setSectorCodeAt(rs.getInt("SECTOR_CODE_AT"));
				if(rs.getString("SECTOR_CODE") != null){
					accountsDlyVb.setSectorCode(rs.getString("SECTOR_CODE"));
				}else{
					accountsDlyVb.setSectorCode("");
				}				
				accountsDlyVb.setSubSectorCodeAt(rs.getInt("SUB_SECTOR_CODE_AT"));
				if(rs.getString("SUB_SECTOR_CODE") != null){
					accountsDlyVb.setSubSectorCode(rs.getString("SUB_SECTOR_CODE"));
				}else{
					accountsDlyVb.setSubSectorCode("");
				}				
				accountsDlyVb.setScanMandate(rs.getString("SCAN_MANDATE"));
				accountsDlyVb.setMaker(rs.getLong("MAKER"));
				accountsDlyVb.setVerifier(rs.getLong("VERIFIER"));
				accountsDlyVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				accountsDlyVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				accountsDlyVb.setDateCreation(rs.getString("DATE_CREATION"));
				accountsDlyVb.setCustomerName(rs.getString("CUSTOMER_NAME"));
				accountsDlyVb.setAccountOfficerName(rs.getString("ACCOUNT_OFFICER_NAME"));
				return accountsDlyVb;
			}
		};
		return mapper;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AccountsDlyVb accountsDlyVb = new AccountsDlyVb();
				accountsDlyVb.setCountry(rs.getString("COUNTRY"));
				accountsDlyVb.setLeBook(rs.getString("LE_BOOK"));
				accountsDlyVb.setAccountNo(rs.getString("ACCOUNT_NO"));
				accountsDlyVb.setAccountName(rs.getString("ACCOUNT_NAME"));
				accountsDlyVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				accountsDlyVb.setMaker(rs.getLong("MAKER"));
				accountsDlyVb.setVerifier(rs.getLong("VERIFIER"));				
				return accountsDlyVb;
			}
		};
		return mapper;
	}	
	public List<AccountsDlyVb> getQueryPopupResults(AccountsDlyVb dObj){

		Vector<Object> params = new Vector<Object>();
		
		StringBuffer strBufApprove = new StringBuffer(
		"Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.ACCOUNT_NO, TAppr.ACCOUNT_NAME, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER  From ACCOUNTS_DLY_GL TAppr");
		String strWhereNotExists = new String(" Not exists (Select 'X' From ACCOUNTS_DLY_GL_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY and TPend.LE_BOOK = TAppr.LE_BOOK and " +
		" TPend.ACCOUNT_NO = TAppr.ACCOUNT_NO ) ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY, TPend.LE_BOOK, TPend.ACCOUNT_NO, TPend.ACCOUNT_NAME, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER  From ACCOUNTS_DLY_GL_PEND TPend");	
		try
		{
			//check if the column [ACCOUNT_STATUS] should be included in the query
			if (dObj.getAccountStatus() != -1)
			{
				params.addElement(new Integer(dObj.getAccountStatus()));
				CommonUtils.addToQuery("TAppr.ACCOUNT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_STATUS = ?", strBufPending);
			}
			//check if the column [ACCOUNT_STATUS_DATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountStatusDate()))
			{
				String endDate=dObj.getAccountStatusDate();
				if(endDate.trim().indexOf(" ")>-1){
					params.addElement(dObj.getAccountStatusDate());
					CommonUtils.addToQuery("TAppr.ACCOUNT_STATUS_DATE = CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.ACCOUNT_STATUS_DATE = CONVERT(date, ?, 103) ", strBufPending);
				}else{
					params.addElement(endDate.trim());
					params.addElement(endDate.trim());
					CommonUtils.addToQuery("TAppr.ACCOUNT_STATUS_DATE BETWEEN CONVERT(date, ?, 103) AND CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.ACCOUNT_STATUS_DATE BETWEEN CONVERT(date, ?, 103) AND CONVERT(date, ?, 103) ", strBufPending);
				}
			}
			//check if the column [ACCOUNT_OPEN_DATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountOpenDate()))
			{
				String endDate=dObj.getAccountOpenDate();
				if(endDate.trim().indexOf(" ")>-1){
					params.addElement(dObj.getAccountOpenDate());
					CommonUtils.addToQuery("TAppr.ACCOUNT_OPEN_DATE = CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.ACCOUNT_OPEN_DATE = CONVERT(date, ?, 103) ", strBufPending);
				}else{
					params.addElement(endDate.trim());
					params.addElement(endDate.trim());
					CommonUtils.addToQuery("TAppr.ACCOUNT_OPEN_DATE BETWEEN CONVERT(date, ?, 103) AND CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.ACCOUNT_OPEN_DATE BETWEEN CONVERT(date, ?, 103) AND CONVERT(date, ?, 103) ", strBufPending);
				}
			}
			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement( dObj.getCountry().toUpperCase() );
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement( dObj.getLeBook().toUpperCase() );
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}

			//check if the column [ACCOUNT_NO] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountNo()))
			{
				params.addElement( dObj.getAccountNo().toUpperCase() );
				CommonUtils.addToQuery("TAppr.ACCOUNT_NO = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_NO = ?", strBufPending);
			}

			//check if the column [ACCOUNT_NAME] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountName()))
			{
				params.addElement("%" + dObj.getAccountName().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ACCOUNT_NAME) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ACCOUNT_NAME) LIKE ?", strBufPending);
			}
			
			//check if the column [ACCOUNT_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountType()) && !"-1".equalsIgnoreCase(dObj.getAccountType()))
			{
				params.addElement(dObj.getAccountType().toUpperCase());
				CommonUtils.addToQuery("TAppr.ACCOUNT_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_TYPE = ?", strBufPending);
			}
			//check if the column [ACCOUNT_OFFICER] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				params.addElement("%" + dObj.getAccountOfficer().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.ACCOUNT_OFFICER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_OFFICER LIKE ?", strBufPending);
			}

			//check if the column [CUSTOMER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement("%" + dObj.getCustomerId().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_ID LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getAccountIndicator()) && !"-1".equalsIgnoreCase(dObj.getAccountIndicator()))
			{
				params.addElement( dObj.getAccountIndicator().toUpperCase() );
				CommonUtils.addToQuery("TAppr.ACCOUNT_INDICATOR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_INDICATOR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStrIBan()))
			{
				params.addElement("%" + dObj.getStrIBan()+ "%");
				CommonUtils.addToQuery("TAppr.IBAN LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.IBAN LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFreezeStatus()) && !"-1".equalsIgnoreCase(dObj.getFreezeStatus()))
			{
				params.addElement( dObj.getFreezeStatus());
				CommonUtils.addToQuery("TAppr.FREEZE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FREEZE_STATUS = ?", strBufPending);
			}

			//check if the column [VISION_GL_DR] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionGlDr()))
			{
				params.addElement("%" + dObj.getVisionGlDr().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.VISION_GL_DR) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VISION_GL_DR) LIKE ?", strBufPending);
			}
			//check if the column [VISION_GL_CR] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionGlCr()))
			{
				params.addElement("%" + dObj.getVisionGlCr().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.VISION_GL_CR) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VISION_GL_CR) LIKE ?", strBufPending);
			}
			//check if the column [GL_ENRICH_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlEnrichId()))
			{
				params.addElement("%" + dObj.getGlEnrichId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.GL_ENRICH_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GL_ENRICH_ID) LIKE ?", strBufPending);
			}
			//check if the column [GENERIC_OFFICE_ACCOUNT] should be included in the query
			if (ValidationUtil.isValid(dObj.getGenericOfficeAccount()) && !"-1".equalsIgnoreCase(dObj.getGenericOfficeAccount()))
			{
				params.addElement( dObj.getGenericOfficeAccount().toUpperCase());
				CommonUtils.addToQuery("TAppr.GENERIC_OFFICE_ACCOUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GENERIC_OFFICE_ACCOUNT = ?", strBufPending);
			}

			//check if the column [OUC_START_POSITION] should be included in the query
			if (ValidationUtil.isValid(dObj.getOucStartPosition()))
			{
				params.addElement(new Integer(dObj.getOucStartPosition()));
				CommonUtils.addToQuery("TAppr.OUC_START_POSITION  = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_START_POSITION = ?", strBufPending);
			}
			//check if the column [OUC_NUM_OF_CHAR] should be included in the query
			if (ValidationUtil.isValid(dObj.getOucNumOfChar()))
			{
				params.addElement(new Integer(dObj.getOucNumOfChar()));
				CommonUtils.addToQuery("TAppr.OUC_NUM_OF_CHAR  = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_NUM_OF_CHAR = ?", strBufPending);
			}

			//check if the column [CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CURRENCY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CURRENCY LIKE ?", strBufPending);
			}
			//check if the column [POOL_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getPoolCode()))
			{
				params.addElement("%" + dObj.getPoolCode().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.POOL_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.POOL_CODE LIKE ?", strBufPending);
			}

			//check if the column [INTERNAL_ACID] should be included in the query
			if (ValidationUtil.isValid(dObj.getInternalAcid()))
			{
				params.addElement("%" + dObj.getInternalAcid().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.INTERNAL_ACID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.INTERNAL_ACID) LIKE ?", strBufPending);
			}
			//check if the column [INTEREST_BASIS_DR] should be included in the query
			if (dObj.getInterestBasisDr()!=-1)
			{
				params.addElement(new Integer(dObj.getInterestBasisDr()));
				CommonUtils.addToQuery("TAppr.INTEREST_BASIS_DR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_BASIS_DR = ?", strBufPending);
			}

			//check if the column [INTEREST_BASIS_CR] should be included in the query
			if (dObj.getInterestBasisCr()!=-1)
			{
				params.addElement(new Integer(dObj.getInterestBasisCr()));
				CommonUtils.addToQuery("TAppr.INTEREST_BASIS_CR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_BASIS_CR = ?", strBufPending);
			}
			//check if the column [INTEREST_RATE_DR] should be included in the query
			if (ValidationUtil.isValid(dObj.getInterestRateDr()))
			{
				params.addElement(dObj.getInterestRateDr());
				CommonUtils.addToQuery("TAppr.INTEREST_RATE_DR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_RATE_DR = ?", strBufPending);
			}
			//check if the column [INTEREST_RATE_CR] should be included in the query
			if (ValidationUtil.isValid(dObj.getInterestRateCr()))
			{
				params.addElement(dObj.getInterestRateCr());
				CommonUtils.addToQuery("TAppr.INTEREST_RATE_CR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_RATE_CR = ?", strBufPending);
			}
			//check if the column [CREDIT_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCreditLine()))
			{
				params.addElement("%" + dObj.getCreditLine().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CREDIT_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CREDIT_LINE LIKE ?", strBufPending);
			}
			//check if the column [SALES_ACQUISITION_CHANNEL] should be included in the query
			if (ValidationUtil.isValid(dObj.getSalesAcquisitionChannel()) && !"-1".equalsIgnoreCase(dObj.getSalesAcquisitionChannel()))
			{
				params.addElement(dObj.getSalesAcquisitionChannel().toUpperCase());
				CommonUtils.addToQuery("TAppr.SALES_ACQUISITION_CHANNEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SALES_ACQUISITION_CHANNEL = ?", strBufPending);
			}
			//check if the column [MARKETING_CAMPAIGN] should be included in the query
			if (ValidationUtil.isValid(dObj.getMarketingCampaign()))
			{
				params.addElement("%" + dObj.getMarketingCampaign().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.MARKETING_CAMPAIGN) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MARKETING_CAMPAIGN) LIKE ?", strBufPending);
			}
			//check if the column [CROSSSALE_REFER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getCrosssaleReferId()))
			{
				params.addElement("%" + dObj.getCrosssaleReferId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CROSSSALE_REFER_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CROSSSALE_REFER_ID) LIKE ?", strBufPending);
			}

			//check if the column [CUSTOMER_TIERING] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerTiering()) && !"-1".equalsIgnoreCase(dObj.getCustomerTiering()))
			{
				params.addElement(dObj.getCustomerTiering().toUpperCase());
				CommonUtils.addToQuery("TAppr.CUSTOMER_TIERING = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_TIERING = ?", strBufPending);
			}

			//check if the column [ACCRUAL_STATUS] should be included in the query
			if (dObj.getAccrualStatus()!= -1)
			{
				params.addElement(new Integer(dObj.getAccrualStatus()));
				CommonUtils.addToQuery("TAppr.ACCRUAL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCRUAL_STATUS = ?", strBufPending);
			}

			//check if the column [ACCRUAL_STATUS_DATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccrualStatusDate()))
			{
				params.addElement( dObj.getAccrualStatusDate());
				CommonUtils.addToQuery("TAppr.ACCRUAL_STATUS_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCRUAL_STATUS_DATE  = CONVERT(date, ?, 103) ", strBufPending);
			}

			//check if the column [ACCOUNT_ACCRUAL_FLAG] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountAccrualFlag()) && !"-1".equalsIgnoreCase(dObj.getAccountAccrualFlag()))
			{
				params.addElement(dObj.getAccountAccrualFlag().toUpperCase());
				CommonUtils.addToQuery("TAppr.ACCOUNT_ACCRUAL_FLAG= ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_ACCRUAL_FLAG= ?", strBufPending);
			}

			//check if the column [ACCOUNT_ACCRUAL_LIMIT_DATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountAccrualLimitDate()))
			{
				params.addElement(dObj.getAccountAccrualLimitDate());
				CommonUtils.addToQuery("TAppr.ACCOUNT_ACCRUAL_LIMIT_DATE  = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_ACCRUAL_LIMIT_DATE  = CONVERT(date, ?, 103) ", strBufPending);
			}


			//check if the column [ACCOUNT_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountAttribute1()) && !"-1".equalsIgnoreCase(dObj.getAccountAttribute1()))
			{
				params.addElement( dObj.getAccountAttribute1().toUpperCase() );
				CommonUtils.addToQuery("TAppr.ACCOUNT_ATTRIBUTE_1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_ATTRIBUTE_1 = ?", strBufPending);
			}

			//check if the column [ACCOUNT_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountAttribute2()) && !"-1".equalsIgnoreCase(dObj.getAccountAttribute2()))
			{
				params.addElement( dObj.getAccountAttribute2().toUpperCase() );
				CommonUtils.addToQuery("TAppr.ACCOUNT_ATTRIBUTE_2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_ATTRIBUTE_2 = ?", strBufPending);
			}

			//check if the column [ACCOUNT_ATTRIBUTE_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountAttribute3()) && !"-1".equalsIgnoreCase(dObj.getAccountAttribute3()))
			{
				params.addElement( dObj.getAccountAttribute3().toUpperCase() );
				CommonUtils.addToQuery("TAppr.ACCOUNT_ATTRIBUTE_3 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_ATTRIBUTE_3 = ?", strBufPending);
			}

			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement("%" + dObj.getVisionOuc().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.VISION_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_OUC LIKE ?", strBufPending);
			}

			//check if the column [VISION_SBU] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				params.addElement(dObj.getVisionSbu().toUpperCase());
				CommonUtils.addToQuery("TAppr.VISION_SBU =  ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_SBU =  ?", strBufPending);
			}
			//check if the column [SECTOR_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getSectorCode()) && !"-1".equalsIgnoreCase(dObj.getSectorCode()))
			{
				params.addElement(dObj.getSectorCode());
				CommonUtils.addToQuery("TAppr.SECTOR_CODE =  ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SECTOR_CODE =  ?", strBufPending);
			}
			//check if the column [SUB_SECTOR_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getSubSectorCode()) && !"-1".equalsIgnoreCase(dObj.getSubSectorCode()))
			{
				params.addElement(dObj.getSubSectorCode());
				CommonUtils.addToQuery("TAppr.SUB_SECTOR_CODE =  ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SUB_SECTOR_CODE =  ?", strBufPending);
			}
			//check if the column [SCAN_MANDATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getScanMandate()) && !"-1".equalsIgnoreCase(dObj.getScanMandate()))
			{
				params.addElement(dObj.getScanMandate());
				CommonUtils.addToQuery("TAppr.SCAN_MANDATE =  ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SCAN_MANDATE =  ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, ACCOUNT_NO";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
			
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
	public List<AccountsDlyVb> getQueryResults(AccountsDlyVb dObj, int intStatus){
		setServiceDefaults();
		List<AccountsDlyVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.ACCOUNT_NO, " +
			"TAppr.CUSTOMER_ID, (Select CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TAppr.CUSTOMER_ID AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS CUSTOMER_NAME, " +
			"TAppr.CURRENCY, TAppr.ACCOUNT_NAME," +
			"TAppr.ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TAppr.ACCOUNT_OFFICER AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS ACCOUNT_OFFICER_NAME ," +
			"TAppr.INTEREST_BASIS_NT, TAppr.VISION_GL_CR, TAppr.VISION_GL_DR," +
			"TAppr.INTEREST_BASIS_DR, TAppr.INTEREST_BASIS_CR," +
			"RTRIM(LTRIM(format(TAppr.INTEREST_RATE_DR,'N7'))) INTEREST_RATE_DR, RTRIM(LTRIM(format(TAppr.INTEREST_RATE_CR,'N7'))) INTEREST_RATE_CR," +
			"TAppr.POOL_CODE, TAppr.INTERNAL_ACID, TAppr.CREDIT_LINE, TAppr.SALES_ACQUISITION_CHANNEL_AT," +
			"TAppr.SALES_ACQUISITION_CHANNEL, TAppr.MARKETING_CAMPAIGN," +
			"TAppr.CROSSSALE_REFER_ID, TAppr.CUSTOMER_TIERING_AT," +
			"TAppr.CUSTOMER_TIERING, TAppr.ACCRUAL_STATUS_NT," +
			"TAppr.ACCRUAL_STATUS, Format(TAppr.ACCRUAL_STATUS_DATE, 'dd-MM-yyyy') ACCRUAL_STATUS_DATE," +
			"TAppr.ACCOUNT_ACCRUAL_FLAG, Format(TAppr.ACCOUNT_ACCRUAL_LIMIT_DATE, 'dd-MM-yyyy') ACCOUNT_ACCRUAL_LIMIT_DATE," +
			"TAppr.ACCOUNT_TYPE_AT, TAppr.ACCOUNT_TYPE, TAppr.ACCOUNT_ATTRIBUTE_1_AT," +
			"TAppr.ACCOUNT_ATTRIBUTE_2_AT, TAppr.ACCOUNT_ATTRIBUTE_3_AT," +
			"TAppr.ACCOUNT_ATTRIBUTE_1, TAppr.ACCOUNT_ATTRIBUTE_2," +
			"TAppr.ACCOUNT_ATTRIBUTE_3, TAppr.GL_ENRICH_ID, TAppr.GENERIC_OFFICE_ACCOUNT, TAppr.OUC_START_POSITION, TAppr.OUC_NUM_OF_CHAR, TAppr.IBAN," +
			"TAppr.ACCOUNT_STATUS_NT, TAppr.ACCOUNT_STATUS," +
			"Format(TAppr.ACCOUNT_STATUS_DATE, 'dd-MM-yyyy') ACCOUNT_STATUS_DATE, Format(TAppr.ACCOUNT_OPEN_DATE, 'dd-MM-yyyy') ACCOUNT_OPEN_DATE," +
			"TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.ACCOUNT_INDICATOR_AT, " +
			"TAppr.ACCOUNT_INDICATOR, TAppr.FREEZE_STATUS, TAppr.FREEZE_STATUS_AT, TAppr.VISION_OUC ,TAppr.VISION_SBU_AT,TAppr.VISION_SBU," +
			"TAppr.SECTOR_CODE_AT, TAppr.SECTOR_CODE, TAppr.SUB_SECTOR_CODE_AT, TAppr.SUB_SECTOR_CODE, TAppr.SCAN_MANDATE, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ACCOUNTS_DLY_GL TAppr " + 
			"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.ACCOUNT_NO = ?");
		String strQueryPend = new String("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.ACCOUNT_NO, " +
			"TPend.CUSTOMER_ID, (Select CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TPend.CUSTOMER_ID AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS CUSTOMER_NAME, " +
			"TPend.CURRENCY, TPend.ACCOUNT_NAME, " +
			"TPend.ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TPend.ACCOUNT_OFFICER AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS ACCOUNT_OFFICER_NAME ," +
			"TPend.INTEREST_BASIS_NT, TPend.VISION_GL_CR, TPend.VISION_GL_DR, " +
			"TPend.INTEREST_BASIS_DR, TPend.INTEREST_BASIS_CR," +
			"RTRIM(LTRIM(format(TPend.INTEREST_RATE_DR,'N7'))) INTEREST_RATE_DR, RTRIM(LTRIM(format(TPend.INTEREST_RATE_CR,'N7'))) INTEREST_RATE_CR," +
			"TPend.POOL_CODE, TPend.INTERNAL_ACID , TPend.CREDIT_LINE, TPend.SALES_ACQUISITION_CHANNEL_AT," +
			"TPend.SALES_ACQUISITION_CHANNEL, TPend.MARKETING_CAMPAIGN," +
			"TPend.CROSSSALE_REFER_ID, TPend.CUSTOMER_TIERING_AT," +
			"TPend.CUSTOMER_TIERING, TPend.ACCRUAL_STATUS_NT," +
			"TPend.ACCRUAL_STATUS, Format(TPend.ACCRUAL_STATUS_DATE, 'dd-MM-yyyy') ACCRUAL_STATUS_DATE," +
			"TPend.ACCOUNT_ACCRUAL_FLAG, Format(TPend.ACCOUNT_ACCRUAL_LIMIT_DATE, 'dd-MM-yyyy') ACCOUNT_ACCRUAL_LIMIT_DATE," +
			"TPend.ACCOUNT_TYPE_AT, TPend.ACCOUNT_TYPE, TPend.ACCOUNT_ATTRIBUTE_1_AT," +
			"TPend.ACCOUNT_ATTRIBUTE_2_AT, TPend.ACCOUNT_ATTRIBUTE_3_AT," +
			"TPend.ACCOUNT_ATTRIBUTE_1, TPend.ACCOUNT_ATTRIBUTE_2," +
			"TPend.ACCOUNT_ATTRIBUTE_3, TPend.GL_ENRICH_ID, TPend.GENERIC_OFFICE_ACCOUNT, TPend.OUC_START_POSITION, TPend.OUC_NUM_OF_CHAR, TPend.IBAN," +
			"TPend.ACCOUNT_STATUS_NT, TPend.ACCOUNT_STATUS," +
			"Format(TPend.ACCOUNT_STATUS_DATE, 'dd-MM-yyyy') ACCOUNT_STATUS_DATE, Format(TPend.ACCOUNT_OPEN_DATE, 'dd-MM-yyyy') ACCOUNT_OPEN_DATE," +
			"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.ACCOUNT_INDICATOR_AT," +
			"TPend.ACCOUNT_INDICATOR, TPend.FREEZE_STATUS, TPend.FREEZE_STATUS_AT, TPend.VISION_OUC, TPend.VISION_SBU_AT, TPend.VISION_SBU," +
			"TPend.SECTOR_CODE_AT, TPend.SECTOR_CODE, TPend.SUB_SECTOR_CODE_AT, TPend.SUB_SECTOR_CODE, TPend.SCAN_MANDATE,TPend.MAKER ,TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ACCOUNTS_DLY_GL_PEND TPend " + 
		"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.ACCOUNT_NO = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getAccountNo());	//[ACCOUNT_NO]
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
	protected List<AccountsDlyVb> selectApprovedRecord(AccountsDlyVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<AccountsDlyVb> doSelectPendingRecord(AccountsDlyVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(AccountsDlyVb records){return records.getAccountStatus();}
	@Override
	protected void setStatus(AccountsDlyVb vObject,int status){vObject.setAccountStatus(status);}
	@Override
	protected int doInsertionAppr(AccountsDlyVb vObject){
		String query = "Insert Into ACCOUNTS_DLY_GL ( COUNTRY, LE_BOOK, ACCOUNT_NO, CUSTOMER_ID, CURRENCY, ACCOUNT_NAME, " +
				"VISION_GL_DR, VISION_GL_CR, ACCOUNT_OFFICER, INTEREST_BASIS_NT, INTEREST_BASIS_DR, INTEREST_BASIS_CR," +
				"INTEREST_RATE_DR, INTEREST_RATE_CR, POOL_CODE, INTERNAL_ACID , CREDIT_LINE, SALES_ACQUISITION_CHANNEL_AT," +
				"SALES_ACQUISITION_CHANNEL, MARKETING_CAMPAIGN, CROSSSALE_REFER_ID, CUSTOMER_TIERING_AT," +
				"CUSTOMER_TIERING, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, ACCRUAL_STATUS_DATE,  ACCOUNT_ACCRUAL_FLAG," +
				"ACCOUNT_ACCRUAL_LIMIT_DATE, ACCOUNT_TYPE_AT, ACCOUNT_TYPE, ACCOUNT_ATTRIBUTE_1_AT," +
				"ACCOUNT_ATTRIBUTE_2_AT, ACCOUNT_ATTRIBUTE_3_AT, ACCOUNT_ATTRIBUTE_1, ACCOUNT_ATTRIBUTE_2," +
				"ACCOUNT_ATTRIBUTE_3, GL_ENRICH_ID, GENERIC_OFFICE_ACCOUNT, OUC_START_POSITION, OUC_NUM_OF_CHAR, IBAN," +
				"ACCOUNT_STATUS_NT, ACCOUNT_STATUS, ACCOUNT_STATUS_DATE, ACCOUNT_OPEN_DATE," +
				"RECORD_INDICATOR_NT, RECORD_INDICATOR, ACCOUNT_INDICATOR_AT, ACCOUNT_INDICATOR, FREEZE_STATUS_AT," +
				"FREEZE_STATUS, VISION_OUC ,VISION_SBU_AT , VISION_SBU ," +
				"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION," +
				"SECTOR_CODE_AT, SECTOR_CODE, SUB_SECTOR_CODE_AT, SUB_SECTOR_CODE, SCAN_MANDATE) " +
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103),  ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,CONVERT(date, ?, 103), CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),GetDate(),?,?,?,?,?)";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getAccountNo(), vObject.getCustomerId(),vObject.getCurrency(),vObject.getAccountName(), 
				vObject.getVisionGlDr(),vObject.getVisionGlCr(),vObject.getAccountOfficer(),vObject.getInterestBasisNt(),vObject.getInterestBasisDr(),vObject.getInterestBasisCr(),
				vObject.getInterestRateDr(),vObject.getInterestRateCr(),vObject.getPoolCode(),vObject.getInternalAcid(),vObject.getCreditLine(),vObject.getSalesAcquisitionChannelAt(),
				vObject.getSalesAcquisitionChannel(),vObject.getMarketingCampaign(),vObject.getCrosssaleReferId(),vObject.getCustomerTieringAt(),
				vObject.getCustomerTiering(),vObject.getAccrualStatusNt(),vObject.getAccrualStatus(),vObject.getAccrualStatusDate(),vObject.getAccountAccrualFlag(),
				vObject.getAccountAccrualLimitDate(),vObject.getAccountTypeAt(),vObject.getAccountType(),vObject.getAccountAttribute1At(),
				vObject.getAccountAttribute2At(),vObject.getAccountAttribute3At(),vObject.getAccountAttribute1(),vObject.getAccountAttribute2(),
				vObject.getAccountAttribute3(),vObject.getGlEnrichId(),vObject.getGenericOfficeAccount(),vObject.getOucStartPosition(),vObject.getOucNumOfChar(),vObject.getStrIBan(),
				vObject.getAccountStatusNt(),vObject.getAccountStatus(),vObject.getAccountStatusDate(),vObject.getAccountOpenDate(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getAccountIndicatorAt(),vObject.getAccountIndicator(),vObject.getFreezeStatusAt(),
				vObject.getFreezeStatus(),vObject.getVisionOuc(),vObject.getVisionSbuAT(),vObject.getVisionSbu(),
				vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getSectorCodeAt(),vObject.getSectorCode(),vObject.getSubSectorCodeAt(),vObject.getSubSectorCode(),vObject.getScanMandate()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(AccountsDlyVb vObject){
		String query = "Insert Into ACCOUNTS_DLY_GL_PEND ( COUNTRY, LE_BOOK, ACCOUNT_NO, CUSTOMER_ID, CURRENCY, ACCOUNT_NAME, " +
				"VISION_GL_DR, VISION_GL_CR, ACCOUNT_OFFICER, INTEREST_BASIS_NT, INTEREST_BASIS_DR, INTEREST_BASIS_CR," +
				"INTEREST_RATE_DR, INTEREST_RATE_CR, POOL_CODE, INTERNAL_ACID , CREDIT_LINE, SALES_ACQUISITION_CHANNEL_AT," +
				"SALES_ACQUISITION_CHANNEL, MARKETING_CAMPAIGN, CROSSSALE_REFER_ID, CUSTOMER_TIERING_AT," +
				"CUSTOMER_TIERING, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, ACCRUAL_STATUS_DATE,  ACCOUNT_ACCRUAL_FLAG," +
				"ACCOUNT_ACCRUAL_LIMIT_DATE, ACCOUNT_TYPE_AT, ACCOUNT_TYPE, ACCOUNT_ATTRIBUTE_1_AT," +
				"ACCOUNT_ATTRIBUTE_2_AT, ACCOUNT_ATTRIBUTE_3_AT, ACCOUNT_ATTRIBUTE_1, ACCOUNT_ATTRIBUTE_2," +
				"ACCOUNT_ATTRIBUTE_3, GL_ENRICH_ID, GENERIC_OFFICE_ACCOUNT, OUC_START_POSITION, OUC_NUM_OF_CHAR, IBAN," +
				"ACCOUNT_STATUS_NT, ACCOUNT_STATUS, ACCOUNT_STATUS_DATE, ACCOUNT_OPEN_DATE," +
				"RECORD_INDICATOR_NT, RECORD_INDICATOR, ACCOUNT_INDICATOR_AT, ACCOUNT_INDICATOR, FREEZE_STATUS_AT," +
				"FREEZE_STATUS, VISION_OUC ,VISION_SBU_AT , VISION_SBU ," +
				"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION," +
				"SECTOR_CODE_AT, SECTOR_CODE, SUB_SECTOR_CODE_AT, SUB_SECTOR_CODE, SCAN_MANDATE) " +
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103),  ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,CONVERT(date, ?, 103), CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),GetDate(), ?, ?, ?, ?, ?)";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getAccountNo(), vObject.getCustomerId(),vObject.getCurrency(),vObject.getAccountName(), 
				vObject.getVisionGlDr(),vObject.getVisionGlCr(),vObject.getAccountOfficer(),vObject.getInterestBasisNt(),vObject.getInterestBasisDr(),vObject.getInterestBasisCr(),
				vObject.getInterestRateDr(),vObject.getInterestRateCr(),vObject.getPoolCode(),vObject.getInternalAcid(),vObject.getCreditLine(),vObject.getSalesAcquisitionChannelAt(),
				vObject.getSalesAcquisitionChannel(),vObject.getMarketingCampaign(),vObject.getCrosssaleReferId(),vObject.getCustomerTieringAt(),
				vObject.getCustomerTiering(),vObject.getAccrualStatusNt(),vObject.getAccrualStatus(),vObject.getAccrualStatusDate(),vObject.getAccountAccrualFlag(),
				vObject.getAccountAccrualLimitDate(),vObject.getAccountTypeAt(),vObject.getAccountType(),vObject.getAccountAttribute1At(),
				vObject.getAccountAttribute2At(),vObject.getAccountAttribute3At(),vObject.getAccountAttribute1(),vObject.getAccountAttribute2(),
				vObject.getAccountAttribute3(),vObject.getGlEnrichId(),vObject.getGenericOfficeAccount(),vObject.getOucStartPosition(),vObject.getOucNumOfChar(),vObject.getStrIBan(),
				vObject.getAccountStatusNt(),vObject.getAccountStatus(),vObject.getAccountStatusDate(),vObject.getAccountOpenDate(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getAccountIndicatorAt(),vObject.getAccountIndicator(),vObject.getFreezeStatusAt(),
				vObject.getFreezeStatus(),vObject.getVisionOuc(),vObject.getVisionSbuAT(),vObject.getVisionSbu(),
				vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getSectorCodeAt(),vObject.getSectorCode(),vObject.getSubSectorCodeAt(),vObject.getSubSectorCode(),vObject.getScanMandate()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertionPendWithDc(AccountsDlyVb vObject){
		String query = "Insert Into ACCOUNTS_DLY_GL_PEND ( COUNTRY, LE_BOOK, ACCOUNT_NO, CUSTOMER_ID, CURRENCY, ACCOUNT_NAME, " +
				"VISION_GL_DR, VISION_GL_CR, ACCOUNT_OFFICER, INTEREST_BASIS_NT, INTEREST_BASIS_DR, INTEREST_BASIS_CR," +
				"INTEREST_RATE_DR, INTEREST_RATE_CR, POOL_CODE, INTERNAL_ACID , CREDIT_LINE, SALES_ACQUISITION_CHANNEL_AT," +
				"SALES_ACQUISITION_CHANNEL, MARKETING_CAMPAIGN, CROSSSALE_REFER_ID, CUSTOMER_TIERING_AT," +
				"CUSTOMER_TIERING, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, ACCRUAL_STATUS_DATE,  ACCOUNT_ACCRUAL_FLAG," +
				"ACCOUNT_ACCRUAL_LIMIT_DATE, ACCOUNT_TYPE_AT, ACCOUNT_TYPE, ACCOUNT_ATTRIBUTE_1_AT," +
				"ACCOUNT_ATTRIBUTE_2_AT, ACCOUNT_ATTRIBUTE_3_AT, ACCOUNT_ATTRIBUTE_1, ACCOUNT_ATTRIBUTE_2," +
				"ACCOUNT_ATTRIBUTE_3, GL_ENRICH_ID, GENERIC_OFFICE_ACCOUNT, OUC_START_POSITION, OUC_NUM_OF_CHAR, IBAN," +
				"ACCOUNT_STATUS_NT, ACCOUNT_STATUS, ACCOUNT_STATUS_DATE, ACCOUNT_OPEN_DATE," +
				"RECORD_INDICATOR_NT, RECORD_INDICATOR, ACCOUNT_INDICATOR_AT, ACCOUNT_INDICATOR, FREEZE_STATUS_AT," +
				"FREEZE_STATUS, VISION_OUC ,VISION_SBU_AT , VISION_SBU ," +
				"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION ,SECTOR_CODE_AT, SECTOR_CODE, SUB_SECTOR_CODE_AT, SUB_SECTOR_CODE, SCAN_MANDATE) " +
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103),  ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,CONVERT(date, ?, 103), CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),CONVERT(datetime, ?, 103), ?, ?, ?, ?, ? )";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getAccountNo(), vObject.getCustomerId(),vObject.getCurrency(),vObject.getAccountName(), 
				vObject.getVisionGlDr(),vObject.getVisionGlCr(),vObject.getAccountOfficer(),vObject.getInterestBasisNt(),vObject.getInterestBasisDr(),vObject.getInterestBasisCr(),
				vObject.getInterestRateDr(),vObject.getInterestRateCr(),vObject.getPoolCode(),vObject.getInternalAcid(),vObject.getCreditLine(),vObject.getSalesAcquisitionChannelAt(),
				vObject.getSalesAcquisitionChannel(),vObject.getMarketingCampaign(),vObject.getCrosssaleReferId(),vObject.getCustomerTieringAt(),
				vObject.getCustomerTiering(),vObject.getAccrualStatusNt(),vObject.getAccrualStatus(),vObject.getAccrualStatusDate(),vObject.getAccountAccrualFlag(),
				vObject.getAccountAccrualLimitDate(),vObject.getAccountTypeAt(),vObject.getAccountType(),vObject.getAccountAttribute1At(),
				vObject.getAccountAttribute2At(),vObject.getAccountAttribute3At(),vObject.getAccountAttribute1(),vObject.getAccountAttribute2(),
				vObject.getAccountAttribute3(),vObject.getGlEnrichId(),vObject.getGenericOfficeAccount(),vObject.getOucStartPosition(),vObject.getOucNumOfChar(),vObject.getStrIBan(),
				vObject.getAccountStatusNt(),vObject.getAccountStatus(),vObject.getAccountStatusDate(),vObject.getAccountOpenDate(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getAccountIndicatorAt(),vObject.getAccountIndicator(),vObject.getFreezeStatusAt(),
				vObject.getFreezeStatus(),vObject.getVisionOuc(),vObject.getVisionSbuAT(),vObject.getVisionSbu(),
				vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),vObject.getDateCreation(),
				vObject.getSectorCodeAt(),vObject.getSectorCode(),vObject.getSubSectorCodeAt(),vObject.getSubSectorCode(),vObject.getScanMandate()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(AccountsDlyVb vObject){
		String query = "Update ACCOUNTS_DLY_GL Set CUSTOMER_ID = ?, CURRENCY = ?, ACCOUNT_NAME = ?, " +
				" ACCOUNT_OFFICER = ?, INTEREST_BASIS_NT = ?, INTEREST_BASIS_DR = ?, INTEREST_BASIS_CR = ?, " +
				" INTEREST_RATE_DR = ?, INTEREST_RATE_CR = ?, POOL_CODE = ?, INTERNAL_ACID = ? , CREDIT_LINE = ?, SALES_ACQUISITION_CHANNEL_AT = ?, " +
				" SALES_ACQUISITION_CHANNEL = ?, MARKETING_CAMPAIGN = ?, CROSSSALE_REFER_ID = ?," +
				" CUSTOMER_TIERING_AT = ?, CUSTOMER_TIERING = ?, ACCRUAL_STATUS_NT = ?, ACCRUAL_STATUS = ?," +
				" ACCRUAL_STATUS_DATE = CONVERT(date, ?, 103), ACCOUNT_ACCRUAL_FLAG = ?," +
				" ACCOUNT_ACCRUAL_LIMIT_DATE = CONVERT(date, ?, 103), ACCOUNT_TYPE_AT = ?," +
				" ACCOUNT_TYPE = ?, ACCOUNT_ATTRIBUTE_1_AT = ?, ACCOUNT_ATTRIBUTE_2_AT = ?, ACCOUNT_ATTRIBUTE_3_AT = ?," +
				" ACCOUNT_ATTRIBUTE_1 = ?, ACCOUNT_ATTRIBUTE_2 = ?, ACCOUNT_ATTRIBUTE_3 = ?, GL_ENRICH_ID = ?, GENERIC_OFFICE_ACCOUNT = ?, OUC_START_POSITION = ?," +
				" OUC_NUM_OF_CHAR = ?, IBAN = ?, ACCOUNT_STATUS_NT = ?, ACCOUNT_STATUS = ?, ACCOUNT_STATUS_DATE = CONVERT(date, ?, 103), ACCOUNT_OPEN_DATE = CONVERT(date, ?, 103)," +
				" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?,FREEZE_STATUS_AT = ?, FREEZE_STATUS = ?," +
				" ACCOUNT_INDICATOR_AT = ?, ACCOUNT_INDICATOR = ?,  VISION_OUC = ? ,VISION_SBU_AT = ? , VISION_SBU =? ," +
				" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() ,SECTOR_CODE_AT = ?, SECTOR_CODE = ?, SUB_SECTOR_CODE_AT = ?, SUB_SECTOR_CODE = ?, SCAN_MANDATE = ?" +
				" Where COUNTRY = ? AND LE_BOOK = ? AND ACCOUNT_NO = ? ";
		Object[] args = {vObject.getCustomerId(),vObject.getCurrency(),vObject.getAccountName(),
				vObject.getAccountOfficer(),vObject.getInterestBasisNt(),vObject.getInterestBasisDr(),vObject.getInterestBasisCr(),
				vObject.getInterestRateDr(),vObject.getInterestRateCr(),vObject.getPoolCode(),vObject.getInternalAcid(),vObject.getCreditLine(),vObject.getSalesAcquisitionChannelAt(),
				vObject.getSalesAcquisitionChannel(),vObject.getMarketingCampaign(),vObject.getCrosssaleReferId(),
				vObject.getCustomerTieringAt(),vObject.getCustomerTiering(),vObject.getAccrualStatusNt(),vObject.getAccrualStatus(),
				vObject.getAccrualStatusDate(),vObject.getAccountAccrualFlag(),
				vObject.getAccountAccrualLimitDate(),vObject.getAccountTypeAt(),
				vObject.getAccountType(),vObject.getAccountAttribute1At(),vObject.getAccountAttribute2At(),vObject.getAccountAttribute3At(),
				vObject.getAccountAttribute1(),vObject.getAccountAttribute2(),
				vObject.getAccountAttribute3(),vObject.getGlEnrichId(),vObject.getGenericOfficeAccount(),vObject.getOucStartPosition(),vObject.getOucNumOfChar(),vObject.getStrIBan(),
				vObject.getAccountStatusNt(),vObject.getAccountStatus(),vObject.getAccountStatusDate(),vObject.getAccountOpenDate(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getFreezeStatusAt(),vObject.getFreezeStatus()
				,vObject.getAccountIndicatorAt(),vObject.getAccountIndicator(),
				vObject.getVisionOuc(),vObject.getVisionSbuAT(),vObject.getVisionSbu(),
				vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),vObject.getSectorCodeAt(),vObject.getSectorCode(),vObject.getSubSectorCodeAt(),vObject.getSubSectorCode(),vObject.getScanMandate(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getAccountNo()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(AccountsDlyVb vObject){
		String query = "Update ACCOUNTS_DLY_GL_PEND Set CUSTOMER_ID = ?, CURRENCY = ?, ACCOUNT_NAME = ?, " +
		" ACCOUNT_OFFICER = ?, INTEREST_BASIS_NT = ?, INTEREST_BASIS_DR = ?, INTEREST_BASIS_CR = ?, " +
		" INTEREST_RATE_DR = ?, INTEREST_RATE_CR = ?, POOL_CODE = ?, INTERNAL_ACID = ? , CREDIT_LINE = ?, SALES_ACQUISITION_CHANNEL_AT = ?, " +
		" SALES_ACQUISITION_CHANNEL = ?, MARKETING_CAMPAIGN = ?, CROSSSALE_REFER_ID = ?," +
		" CUSTOMER_TIERING_AT = ?, CUSTOMER_TIERING = ?, ACCRUAL_STATUS_NT = ?, ACCRUAL_STATUS = ?," +
		" ACCRUAL_STATUS_DATE = CONVERT(date, ?, 103), ACCOUNT_ACCRUAL_FLAG = ?," +
		" ACCOUNT_ACCRUAL_LIMIT_DATE = CONVERT(date, ?, 103), ACCOUNT_TYPE_AT = ?," +
		" ACCOUNT_TYPE = ?, ACCOUNT_ATTRIBUTE_1_AT = ?, ACCOUNT_ATTRIBUTE_2_AT = ?, ACCOUNT_ATTRIBUTE_3_AT = ?," +
		" ACCOUNT_ATTRIBUTE_1 = ?, ACCOUNT_ATTRIBUTE_2 = ?, ACCOUNT_ATTRIBUTE_3 = ?, GL_ENRICH_ID = ?, GENERIC_OFFICE_ACCOUNT = ?, OUC_START_POSITION = ?," +
		" OUC_NUM_OF_CHAR = ?, IBAN = ?, ACCOUNT_STATUS_NT = ?, ACCOUNT_STATUS = ?, ACCOUNT_STATUS_DATE = CONVERT(date, ?, 103), ACCOUNT_OPEN_DATE = CONVERT(date, ?, 103)," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?,FREEZE_STATUS_AT = ?, FREEZE_STATUS = ?," +
		" ACCOUNT_INDICATOR_AT = ?, ACCOUNT_INDICATOR = ?,  VISION_OUC = ? ,VISION_SBU_AT = ? , VISION_SBU =? ," +
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() ,SECTOR_CODE_AT = ?, SECTOR_CODE = ?, SUB_SECTOR_CODE_AT = ?, SUB_SECTOR_CODE = ?, SCAN_MANDATE = ?" +
		" Where COUNTRY = ? AND LE_BOOK = ? AND ACCOUNT_NO = ? ";
	Object[] args = {vObject.getCustomerId(),vObject.getCurrency(),vObject.getAccountName(),
			vObject.getAccountOfficer(),vObject.getInterestBasisNt(),vObject.getInterestBasisDr(),vObject.getInterestBasisCr(),
			vObject.getInterestRateDr(),vObject.getInterestRateCr(),vObject.getPoolCode(),vObject.getInternalAcid(),vObject.getCreditLine(),vObject.getSalesAcquisitionChannelAt(),
			vObject.getSalesAcquisitionChannel(),vObject.getMarketingCampaign(),vObject.getCrosssaleReferId(),
			vObject.getCustomerTieringAt(),vObject.getCustomerTiering(),vObject.getAccrualStatusNt(),vObject.getAccrualStatus(),
			vObject.getAccrualStatusDate(),vObject.getAccountAccrualFlag(),
			vObject.getAccountAccrualLimitDate(),vObject.getAccountTypeAt(),
			vObject.getAccountType(),vObject.getAccountAttribute1At(),vObject.getAccountAttribute2At(),vObject.getAccountAttribute3At(),
			vObject.getAccountAttribute1(),vObject.getAccountAttribute2(),
			vObject.getAccountAttribute3(),vObject.getGlEnrichId(),vObject.getGenericOfficeAccount(),vObject.getOucStartPosition(),vObject.getOucNumOfChar(), vObject.getStrIBan(),
			vObject.getAccountStatusNt(),vObject.getAccountStatus(),vObject.getAccountStatusDate(),vObject.getAccountOpenDate(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getFreezeStatusAt(),vObject.getFreezeStatus()
			,vObject.getAccountIndicatorAt(),vObject.getAccountIndicator(),
			vObject.getVisionOuc(),vObject.getVisionSbuAT(),vObject.getVisionSbu(),
			vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),vObject.getSectorCodeAt(),vObject.getSectorCode(),vObject.getSubSectorCodeAt(),vObject.getSubSectorCode(),vObject.getScanMandate(),
			vObject.getCountry(),vObject.getLeBook(),vObject.getAccountNo()};
	return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AccountsDlyVb vObject){
		String query = "Delete From ACCOUNTS_DLY_GL Where COUNTRY = ? AND LE_BOOK = ? AND ACCOUNT_NO = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getAccountNo()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(AccountsDlyVb vObject){
		String query = "Delete From ACCOUNTS_DLY_GL_PEND Where COUNTRY = ? AND LE_BOOK = ? AND ACCOUNT_NO = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getAccountNo()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AccountsDlyVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",ACCOUNT_NO:" + vObject.getAccountNo();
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
	protected String getAuditString(AccountsDlyVb vObject){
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

			if(vObject.getAccountNo() != null && !vObject.getAccountNo().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountNo().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerId() != null && !vObject.getCustomerId().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCurrency() != null && !vObject.getCurrency().equalsIgnoreCase(""))
				strAudit.append(vObject.getCurrency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountName() != null && !vObject.getAccountName().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountName().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getVisionGlDr() != null && !vObject.getVisionGlDr().equalsIgnoreCase(""))
				strAudit.append(vObject.getVisionGlDr().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getVisionGlCr() != null && !vObject.getVisionGlCr().equalsIgnoreCase(""))
				strAudit.append(vObject.getVisionGlCr().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountOfficer() != null && !vObject.getAccountOfficer().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountOfficer().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getInterestBasisNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getInterestBasisDr());
			strAudit.append("!|#");
			strAudit.append(vObject.getInterestBasisCr());
			strAudit.append("!|#");
			strAudit.append(vObject.getInterestRateDr());
			strAudit.append("!|#");
			strAudit.append(vObject.getInterestRateCr());
			strAudit.append("!|#");
			if(vObject.getPoolCode() != null)
				strAudit.append(vObject.getPoolCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCreditLine() != null && !vObject.getCreditLine().equalsIgnoreCase(""))
				strAudit.append(vObject.getCreditLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getSalesAcquisitionChannelAt());
			strAudit.append("!|#");
			if(vObject.getSalesAcquisitionChannel() != null && !vObject.getSalesAcquisitionChannel().equalsIgnoreCase(""))
				strAudit.append(vObject.getSalesAcquisitionChannel().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMarketingCampaign() != null && !vObject.getMarketingCampaign().equalsIgnoreCase(""))
				strAudit.append(vObject.getMarketingCampaign().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCrosssaleReferId() != null && !vObject.getCrosssaleReferId().equalsIgnoreCase(""))
				strAudit.append(vObject.getCrosssaleReferId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCustomerTieringAt());
			strAudit.append("!|#");
			if(vObject.getCustomerTiering() != null && !vObject.getCustomerTiering().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerTiering().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAccrualStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAccrualStatus());
			strAudit.append("!|#");
			if(vObject.getAccrualStatusDate() != null && !vObject.getAccrualStatusDate().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccrualStatusDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountAccrualFlag().equalsIgnoreCase("O") || vObject.getAccountAccrualFlag().equalsIgnoreCase("C") 
					&& !vObject.getAccountAccrualFlag().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountAccrualFlag().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountAccrualLimitDate() != null && !vObject.getAccountAccrualLimitDate().equalsIgnoreCase("") )
				strAudit.append(vObject.getAccountAccrualLimitDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAccountTypeAt());
			strAudit.append("!|#");
			if(vObject.getAccountType() != null && !vObject.getAccountType().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountType().trim());
			else
				strAudit.append("NULL");
			
			strAudit.append("!|#");
			strAudit.append(vObject.getAccountAttribute1At());
			strAudit.append("!|#");
			strAudit.append(vObject.getAccountAttribute2At());
			strAudit.append("!|#");
			strAudit.append(vObject.getAccountAttribute3At());
			strAudit.append("!|#");
			if(vObject.getAccountAttribute1() != null && !vObject.getAccountAttribute1().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountAttribute1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountAttribute2() != null && !vObject.getAccountAttribute2().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountAttribute2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountAttribute3() != null && !vObject.getAccountAttribute3().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountAttribute3().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGlEnrichId() != null && !vObject.getGlEnrichId().equalsIgnoreCase(""))
				strAudit.append(vObject.getGlEnrichId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			// new Fields added by Prakash.B
			// ------------------------------------------
			if(vObject.getGenericOfficeAccount() != null && !vObject.getGenericOfficeAccount().equalsIgnoreCase(""))
				strAudit.append(vObject.getGenericOfficeAccount().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getOucStartPosition());
			strAudit.append("!|#");

			strAudit.append(vObject.getOucNumOfChar());
			strAudit.append("!|#");
			// -----------------------

			strAudit.append(vObject.getAccountStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAccountStatus());
			strAudit.append("!|#");
			if(vObject.getAccountStatusDate() != null && !vObject.getAccountStatusDate().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountStatusDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getAccountOpenDate() != null && !vObject.getAccountOpenDate().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountOpenDate().trim());
			else
				strAudit.append("NULL");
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
			if(vObject.getDateLastModified() != null && !vObject.getDateLastModified().equalsIgnoreCase(""))
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateCreation() != null)
				strAudit.append(vObject.getDateCreation().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getAccountIndicatorAt());
			strAudit.append("!|#");
			if(vObject.getAccountIndicator() != null  && !vObject.getAccountIndicator().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountIndicator().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getFreezeStatusAt());
			strAudit.append("!|#");
			if(vObject.getFreezeStatus() != null  && !vObject.getFreezeStatus().equalsIgnoreCase(""))
				strAudit.append(vObject.getFreezeStatus().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getVisionOuc() != null  && !vObject.getVisionOuc().equalsIgnoreCase(""))
				strAudit.append(vObject.getVisionOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getVisionSbuAT());
			strAudit.append("!|#");
			if(vObject.getVisionSbu() != null  && !vObject.getVisionSbu().equalsIgnoreCase(""))
				strAudit.append(vObject.getVisionSbu().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getInternalAcid() != null  && !vObject.getInternalAcid().equalsIgnoreCase(""))
				strAudit.append(vObject.getInternalAcid().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getSectorCodeAt());
			strAudit.append("!|#");
			if(vObject.getSectorCode() != null  && !vObject.getSectorCode().equalsIgnoreCase(""))
				strAudit.append(vObject.getSectorCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getSubSectorCodeAt());
			strAudit.append("!|#");
			if(vObject.getSubSectorCode() != null  && !vObject.getSubSectorCode().equalsIgnoreCase(""))
				strAudit.append(vObject.getSubSectorCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getScanMandate() != null  && !vObject.getScanMandate().equalsIgnoreCase(""))
				strAudit.append(vObject.getScanMandate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getStrIBan() != null  && !vObject.getStrIBan().equalsIgnoreCase(""))
				strAudit.append(vObject.getStrIBan().trim());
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
		serviceName = "Accounts Dly";
		serviceDesc = "Accounts Dly";
		tableName = "ACCOUNTS_DLY_GL";
		childTableName = "ACCOUNTS_DLY_GL";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(AccountsDlyVb accountsDlyVb){
		return getBuildModuleStatus(accountsDlyVb.getCountry(), accountsDlyVb.getLeBook());
	}
	//prakash
	public int validateAccountOfficer(AccountsDlyVb vObDlyVb){
		
		int count = 0;
		final int intKeyFieldsCount = 3;
		String strQuery = new String("Select  count(1) From ACCOUNT_OFFICERS Where COUNTRY = ? AND LE_BOOK=? AND ACCOUNT_OFFICER =? AND AO_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObDlyVb.getCountry() == null || vObDlyVb.getLeBook() == null || vObDlyVb.getAccountOfficer() == null){
			return 0;
		}
		objParams[0] =vObDlyVb.getCountry();
		objParams[1] =vObDlyVb.getLeBook();
		objParams[2] =vObDlyVb.getAccountOfficer();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateVisionGl(AccountsDlyVb vObDlyVb, String visionGl){
		
		final int intKeyFieldsCount = 3;
		int count = 0;
		String strQuery = new String("Select  count(1) From GL_Codes Where COUNTRY = ? AND LE_BOOK=? AND VISION_GL =? AND Gl_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObDlyVb.getCountry() == null || vObDlyVb.getLeBook() == null || visionGl == null){
			return 0;
		}
		objParams[0] =vObDlyVb.getCountry();
		objParams[1] =vObDlyVb.getLeBook();
		objParams[2] =visionGl;
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validatePoolCode(AccountsDlyVb vObDlyVb){
		
		final int intKeyFieldsCount = 3;
		int count = 0;
		String strQuery = new String("Select  count(1) From Pool_Codes Where COUNTRY = ? AND LE_BOOK=? AND POOL_CODE =? AND Pool_Code_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObDlyVb.getCountry() == null || vObDlyVb.getLeBook() == null || vObDlyVb.getPoolCode() == null){
			return 1;
		}
		objParams[0] =vObDlyVb.getCountry();
		objParams[1] =vObDlyVb.getLeBook();
		objParams[2] =vObDlyVb.getPoolCode();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateCustomer(AccountsDlyVb vObDlyVb){
		final int intKeyFieldsCount = 3;
		int count = 0;
		String strQuery = new String("Select  count(1)  From Customers Where CUSTOMER_ID = ? AND COUNTRY = ? AND LE_BOOK=? AND Customer_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObDlyVb.getCountry() == null || vObDlyVb.getLeBook() == null || vObDlyVb.getCustomerId() == null){
			return 0;
		}
		objParams[0] =vObDlyVb.getCustomerId();
		objParams[1] =vObDlyVb.getCountry();
		objParams[2] =vObDlyVb.getLeBook();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateCurrency(AccountsDlyVb vObDlyVb){
		
		final int intKeyFieldsCount = 1;
		int count = 0;
		String strQuery = new String("Select  count(1) From CURRENCIES Where CURRENCY = ? AND CCY_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObDlyVb.getCountry() == null || vObDlyVb.getCurrency() == null){
			return 0;
		}
		objParams[0] =vObDlyVb.getCurrency();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateGlEnrichId(AccountsDlyVb vObDlyVb) {
		final int intKeyFieldsCount = 1;
		int count = 0;
		String strQuery = new String("Select  count(1)  From GL_ENRICH_IDS Where GL_ENRICH_ID = ? AND Gl_Enrich_Status =0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getGlEnrichId();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	// end prakash
}
