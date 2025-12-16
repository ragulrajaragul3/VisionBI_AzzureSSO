package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.vb.NplIndividualCustomerVb;

public class NplIndividualCustomerDao extends AbstractDao<NplIndividualCustomerVb>{
	@Override
	protected void setServiceDefaults(){
		serviceName = "RPT_Individual_Customer";
		serviceDesc = "Num Sub Tab";
		tableName = "RPT_INDIVIDUAL_CUSTOMER";
		childTableName = "RPT_INDIVIDUAL_CUSTOMER";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				NplIndividualCustomerVb nplIndividualCustomerVb = new NplIndividualCustomerVb();
				if(rs.getString("COUNTRY") != null)
					nplIndividualCustomerVb.setCountry(rs.getString("COUNTRY"));
				if(rs.getString("LE_BOOK") != null)
					nplIndividualCustomerVb.setLeBook(rs.getString("LE_BOOK"));
				if(rs.getString("BUSINESS_DATE") != null)
					nplIndividualCustomerVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
				if(rs.getString("GROUP_TEMPLATE_ID") != null)
					nplIndividualCustomerVb.setGroupTemplateID(rs.getString("GROUP_TEMPLATE_ID"));
				if(rs.getString("SEQUENCE_NO") != null)
					nplIndividualCustomerVb.setSequenceNo(rs.getString("SEQUENCE_NO"));
				if(rs.getString("FROM_EMAIL_ID") != null)
					nplIndividualCustomerVb.setFromEmailID(rs.getString("FROM_EMAIL_ID"));
				if(rs.getString("TO_EMAIL_ID") != null)
					nplIndividualCustomerVb.setToEmailID(rs.getString("TO_EMAIL_ID"));
				if(rs.getString("CC_EMAIL_ID") != null)
					nplIndividualCustomerVb.setCcEmailID(rs.getString("CC_EMAIL_ID"));
				if(rs.getString("SOURCE_EMAIL_SUBJECT") != null)
					nplIndividualCustomerVb.setSourceEmailSubject(rs.getString("SOURCE_EMAIL_SUBJECT"));
				if(rs.getString("SOURCE_EMAIL_BODY") != null)
					nplIndividualCustomerVb.setSourceEmailBody(rs.getString("SOURCE_EMAIL_BODY"));
				if(rs.getString("TARGET_EMAIL_SUBJECT") != null)
					nplIndividualCustomerVb.setTargetEMailSubject(rs.getString("TARGET_EMAIL_SUBJECT"));
				if(rs.getString("TARGET_EMAIL_BODY") != null)
					nplIndividualCustomerVb.setTargetEmailBody(rs.getString("TARGET_EMAIL_BODY"));
				if(rs.getString("CURRENT_BALANCE_CURRENCY") != null)
					nplIndividualCustomerVb.setCurrentBalanceCurrency(rs.getString("CURRENT_BALANCE_CURRENCY"));
				if(rs.getString("OVERDUE_BALANCE_CURRENCY") != null)
					nplIndividualCustomerVb.setOverdueBalanceCurrency(rs.getString("OVERDUE_BALANCE_CURRENCY"));
				if(rs.getString("SURNAME") != null)
					nplIndividualCustomerVb.setSurname(rs.getString("SURNAME"));
				if(rs.getString("FORENAME_1") != null)
					nplIndividualCustomerVb.setForename1(rs.getString("FORENAME_1"));
				if(rs.getString("FORENAME_2") != null)
					nplIndividualCustomerVb.setForename2(rs.getString("FORENAME_2"));
				if(rs.getString("FORENAME_3") != null)
					nplIndividualCustomerVb.setForename3(rs.getString("FORENAME_3"));
				if(rs.getString("SALUTATION") != null)
					nplIndividualCustomerVb.setSalutation(rs.getString("SALUTATION"));
				if(rs.getString("DATE_OF_BIRTH") != null)
					nplIndividualCustomerVb.setDateOfBirth(rs.getString("DATE_OF_BIRTH"));
				if(rs.getString("CLIENT_NUMBER") != null)
					nplIndividualCustomerVb.setClientNumber(rs.getString("CLIENT_NUMBER"));
				if(rs.getString("ACCOUNT_NUMBER") != null)
					nplIndividualCustomerVb.setAccountNumber(rs.getString("ACCOUNT_NUMBER"));
				if(rs.getString("GENDER") != null)
					nplIndividualCustomerVb.setGender(rs.getString("GENDER"));
				if(rs.getString("NATIONALITY") != null)
					nplIndividualCustomerVb.setNationality(rs.getString("NATIONALITY"));
				if(rs.getString("MARITAL_STATUS") != null)
					nplIndividualCustomerVb.setMaritalStatus(rs.getString("MARITAL_STATUS"));
				if(rs.getString("PRIMARY_IDENTIFICATION_DOCUMENT_TYPE") != null)
					nplIndividualCustomerVb.setPrimaryIdentificationDocumentType(rs.getString("PRIMARY_IDENTIFICATION_DOCUMENT_TYPE"));
				if(rs.getString("PRIMARY_IDENTIFICATION_DOC_NUMBER") != null)
					nplIndividualCustomerVb.setPrimaryIdentificationDocNumber(rs.getString("PRIMARY_IDENTIFICATION_DOC_NUMBER"));
				if(rs.getString("SECONDARY_IDENTIFICATION_DOCUMENT_TYPE") != null)
					nplIndividualCustomerVb.setSecondaryIdentificationDocumentType(rs.getString("SECONDARY_IDENTIFICATION_DOCUMENT_TYPE"));
				if(rs.getString("SECONDARY_IDENTIFICATION_DOC_NUMBER") != null)
					nplIndividualCustomerVb.setSecondaryIdentificationDocNumber(rs.getString("SECONDARY_IDENTIFICATION_DOC_NUMBER"));
				if(rs.getString("OTHER_IDENTIFICATION_DOCUMENT_TYPE") != null)
					nplIndividualCustomerVb.setOtherIdentificationDocumentType(rs.getString("OTHER_IDENTIFICATION_DOCUMENT_TYPE"));
				if(rs.getString("OTHER_IDENTIFICATION_DOC_NUMBER") != null)
					nplIndividualCustomerVb.setOtherIdentificationDocNumber(rs.getString("OTHER_IDENTIFICATION_DOC_NUMBER"));
				if(rs.getString("MOBILE_TELEPHONE_NUMBER") != null)
					nplIndividualCustomerVb.setMobileTelephoneNumber(rs.getString("MOBILE_TELEPHONE_NUMBER"));
				if(rs.getString("HOME_TELEPHONE_NUMBER") != null)
					nplIndividualCustomerVb.setHomeTelephoneNumber(rs.getString("HOME_TELEPHONE_NUMBER"));
				if(rs.getString("WORK_TELEPHONE_NUMBER") != null)
					nplIndividualCustomerVb.setWorkTelephoneNumber(rs.getString("WORK_TELEPHONE_NUMBER"));
				if(rs.getString("POSTAL_ADDRESS_1") != null)
					nplIndividualCustomerVb.setPostalAddress1(rs.getString("POSTAL_ADDRESS_1"));
				if(rs.getString("POSTAL_ADDRESS_2") != null)
					nplIndividualCustomerVb.setPostalAddress2(rs.getString("POSTAL_ADDRESS_2"));
				if(rs.getString("POSTAL_LOCATION_TOWN") != null)
					nplIndividualCustomerVb.setPostalLocationTown(rs.getString("POSTAL_LOCATION_TOWN"));
				if(rs.getString("POSTAL_LOCATION_COUNTRY") != null)
					nplIndividualCustomerVb.setPostalLocationCountry(rs.getString("POSTAL_LOCATION_COUNTRY"));
				if(rs.getString("POST_CODE") != null)
					nplIndividualCustomerVb.setPostCode(rs.getString("POST_CODE"));
				if(rs.getString("PHYSICAL_ADDRESS_1") != null)
					nplIndividualCustomerVb.setPhysicalAddress1(rs.getString("PHYSICAL_ADDRESS_1"));
				if(rs.getString("PHYSICAL_ADDRESS_2") != null)
					nplIndividualCustomerVb.setPhysicalAddress2(rs.getString("PHYSICAL_ADDRESS_2"));
				if(rs.getString("PLOT_NUMBER") != null)
					nplIndividualCustomerVb.setPlotNumber(rs.getString("PLOT_NUMBER"));
				if(rs.getString("LOCATION_TOWN") != null)
					nplIndividualCustomerVb.setLocationTown(rs.getString("LOCATION_TOWN"));
				if(rs.getString("LOCATION_COUNTRY") != null)
					nplIndividualCustomerVb.setLocationCountry(rs.getString("LOCATION_COUNTRY"));
				if(rs.getString("DATE_AT_PHYSICAL_ADDRESS") != null)
					nplIndividualCustomerVb.setDateAtPhysicalAddress(rs.getString("DATE_AT_PHYSICAL_ADDRESS"));
				if(rs.getString("PIN_NUMBER") != null)
					nplIndividualCustomerVb.setPinNumber(rs.getString("PIN_NUMBER"));
				if(rs.getString("CONSUMER_WORK_EMAIL") != null)
					nplIndividualCustomerVb.setConsumerWorkEMail(rs.getString("CONSUMER_WORK_EMAIL"));
				if(rs.getString("EMPLOYER_NAME") != null)
					nplIndividualCustomerVb.setEmployerName(rs.getString("EMPLOYER_NAME"));
				if(rs.getString("EMPLOYER_INDUSTRY_TYPE") != null)
					nplIndividualCustomerVb.setEmployerIndustryType(rs.getString("EMPLOYER_INDUSTRY_TYPE"));
				if(rs.getString("EMPLOYMENT_DATE") != null)
					nplIndividualCustomerVb.setEmploymentDate(rs.getString("EMPLOYMENT_DATE"));
				if(rs.getString("EMPLOYMENT_TYPE") != null)
					nplIndividualCustomerVb.setEmploymenttype(rs.getString("EMPLOYMENT_TYPE"));
				if(rs.getString("SALARY_BAND") != null)
					nplIndividualCustomerVb.setSalaryBand(rs.getString("SALARY_BAND"));
				if(rs.getString("LENDERS_REGISTERED_NAME") != null)
					nplIndividualCustomerVb.setLendersRegisteredName(rs.getString("LENDERS_REGISTERED_NAME"));
				if(rs.getString("LENDERS_TRADING_NAME") != null)
					nplIndividualCustomerVb.setLendersTradingName(rs.getString("LENDERS_TRADING_NAME"));
				if(rs.getString("LENDERS_BRANCH_NAME") != null)
					nplIndividualCustomerVb.setLendersBranchName(rs.getString("LENDERS_BRANCH_NAME"));
				if(rs.getString("LENDERS_BRANCH_CODE") != null)
					nplIndividualCustomerVb.setLendersBranchCode(rs.getString("LENDERS_BRANCH_CODE"));
				if(rs.getString("ACCOUNT_JOINT") != null)
					nplIndividualCustomerVb.setAccountJoint(rs.getString("ACCOUNT_JOINT"));
				if(rs.getString("ACCOUNT_PRODUCT_TYPE") != null)
					nplIndividualCustomerVb.setAccountProductType(rs.getString("ACCOUNT_PRODUCT_TYPE"));
				if(rs.getString("REGISTRATION_DATE") != null)
					nplIndividualCustomerVb.setRegistrationDate(rs.getString("REGISTRATION_DATE"));
				if(rs.getString("INSTALMENT_DUE_DATE") != null)
					nplIndividualCustomerVb.setInstalmentDueDate(rs.getString("INSTALMENT_DUE_DATE"));
				if(rs.getString("ORIGINAL_AMOUNT") != null)
					nplIndividualCustomerVb.setOriginalAmount(rs.getString("ORIGINAL_AMOUNT"));
				if(rs.getString("CURRENCY_OF_FACILITY") != null)
					nplIndividualCustomerVb.setCurrencyofFacility(rs.getString("CURRENCY_OF_FACILITY"));
				if(rs.getString("AMOUNT_IN_KENYA_SHILLINGS") != null)
					nplIndividualCustomerVb.setAmountInKenyaShillings(rs.getString("AMOUNT_IN_KENYA_SHILLINGS"));
				if(rs.getString("CURRENT_BALANCE") != null)
					nplIndividualCustomerVb.setCurrentBalance(rs.getString("CURRENT_BALANCE"));
				if(rs.getString("OVERDUE_BALANCE") != null)
					nplIndividualCustomerVb.setOverdueBalance(rs.getString("OVERDUE_BALANCE"));
				if(rs.getString("OVERDUE_DATE") != null)
					nplIndividualCustomerVb.setOverDueDate(rs.getString("OVERDUE_DATE"));
				if(rs.getString("NR_OF_DAYS_IN_ARREARS") != null)
					nplIndividualCustomerVb.setNrofDaysInArrears(rs.getString("NR_OF_DAYS_IN_ARREARS"));
				if(rs.getString("NR_OF_INSTALMENTS_IN_ARREARS") != null)
					nplIndividualCustomerVb.setNrOfInstalmentsInArrears(rs.getString("NR_OF_INSTALMENTS_IN_ARREARS"));
				if(rs.getString("NPL_INDICATOR") != null)
					nplIndividualCustomerVb.setNplIndicator(rs.getString("NPL_INDICATOR"));
				if(rs.getString("ACCOUNT_STATUS") != null)
					nplIndividualCustomerVb.setAccountStatus(rs.getString("ACCOUNT_STATUS"));
				if(rs.getString("ACCOUNT_STATUS_DATE") != null)
					nplIndividualCustomerVb.setAccountStatusDate(rs.getString("ACCOUNT_STATUS_DATE"));
				if(rs.getString("ACCOUNT_CLOSURE_REASON") != null)
					nplIndividualCustomerVb.setAccountClosureReason(rs.getString("ACCOUNT_CLOSURE_REASON"));
				if(rs.getString("REPAYMENT_PERIOD") != null)
					nplIndividualCustomerVb.setRepaymentPeriod(rs.getString("REPAYMENT_PERIOD"));
				if(rs.getString("DEFERRED_PAYMENT_DATE") != null)
					nplIndividualCustomerVb.setDeferredPaymentDate(rs.getString("DEFERRED_PAYMENT_DATE"));
				if(rs.getString("DEFERRED_PAYMENT_AMOUNT") != null)
					nplIndividualCustomerVb.setDeferredPaymentDate(rs.getString("DEFERRED_PAYMENT_AMOUNT"));
				if(rs.getString("PAYMENT_FREQUENCY") != null)
					nplIndividualCustomerVb.setPaymentFrequency(rs.getString("PAYMENT_FREQUENCY"));
				if(rs.getString("DISBURSEMENT_DATE") != null)
					nplIndividualCustomerVb.setDisbursementDate(rs.getString("DISBURSEMENT_DATE"));
				if(rs.getString("INSTALMENT_AMOUNT") != null)
					nplIndividualCustomerVb.setInstalmentAmount(rs.getString("INSTALMENT_AMOUNT"));
				if(rs.getString("DATE_OF_LATEST_PAYMENT") != null)
					nplIndividualCustomerVb.setDateofLatestPayment(rs.getString("DATE_OF_LATEST_PAYMENT"));
				if(rs.getString("LAST_PAYMENT_AMOUNT") != null)
					nplIndividualCustomerVb.setLastPaymentAmount(rs.getString("LAST_PAYMENT_AMOUNT"));
				if(rs.getString("TYPE_OF_SECURITY") != null)
					nplIndividualCustomerVb.setTypeOfSecurity(rs.getString("TYPE_OF_SECURITY"));
				
				return nplIndividualCustomerVb;
			}
		};
		return mapper;
	}	
	public List<NplIndividualCustomerVb> getQueryResults(NplIndividualCustomerVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("COUNTRY, LE_BOOK, Format(TAppr.BUSINESS_DATE, 'dd-MM-yyyy HH:mm:ss') BUSINESS_DATE, GROUP_TEMPLATE_ID, SEQUENCE_NO, FROM_EMAIL_ID, TO_EMAIL_ID, CC_EMAIL_ID, SOURCE_EMAIL_SUBJECT,"
				+ "SOURCE_EMAIL_BODY, TARGET_EMAIL_SUBJECT, TARGET_EMAIL_BODY, CURRENT_BALANCE_CURRENCY, OVERDUE_BALANCE_CURRENCY, SURNAME, FORENAME_1, FORENAME_2, FORENAME_3, SALUTATION, "
				+ "Format(TAppr.DATE_OF_BIRTH, 'dd-MM-yyyy HH:mm:ss') DATE_OF_BIRTH, CLIENT_NUMBER, ACCOUNT_NUMBER, GENDER, NATIONALITY, MARITAL_STATUS, PRIMARY_IDENTIFICATION_DOCUMENT_TYPE, PRIMARY_IDENTIFICATION_DOC_NUMBER, "
				+ "SECONDARY_IDENTIFICATION_DOCUMENT_TYPE, SECONDARY_IDENTIFICATION_DOC_NUMBER, OTHER_IDENTIFICATION_DOCUMENT_TYPE, OTHER_IDENTIFICATION_DOC_NUMBER, MOBILE_TELEPHONE_NUMBER, "
				+ "HOME_TELEPHONE_NUMBER, WORK_TELEPHONE_NUMBER, POSTAL_ADDRESS_1, POSTAL_ADDRESS_2, POSTAL_LOCATION_TOWN, POSTAL_LOCATION_COUNTRY, POST_CODE, PHYSICAL_ADDRESS_1, "
				+ "PHYSICAL_ADDRESS_2, PLOT_NUMBER, LOCATION_TOWN, LOCATION_COUNTRY, Format(TAppr.DATE_AT_PHYSICAL_ADDRESS, 'dd-MM-yyyy HH:mm:ss') DATE_AT_PHYSICAL_ADDRESS, PIN_NUMBER, CONSUMER_WORK_EMAIL, EMPLOYER_NAME, EMPLOYER_INDUSTRY_TYPE, "
				+ "Format(TAppr.EMPLOYMENT_DATE, 'dd-MM-yyyy HH:mm:ss') EMPLOYMENT_DATE, EMPLOYMENT_TYPE, SALARY_BAND, LENDERS_REGISTERED_NAME, LENDERS_TRADING_NAME, LENDERS_BRANCH_NAME, LENDERS_BRANCH_CODE, ACCOUNT_JOINT, "
				+ "ACCOUNT_PRODUCT_TYPE, Format(TAppr.REGISTRATION_DATE, 'dd-MM-yyyy HH:mm:ss') REGISTRATION_DATE, Format(TAppr.INSTALMENT_DUE_DATE, 'dd-MM-yyyy HH:mm:ss') INSTALMENT_DUE_DATE, ORIGINAL_AMOUNT, CURRENCY_OF_FACILITY, AMOUNT_IN_KENYA_SHILLINGS, CURRENT_BALANCE, OVERDUE_BALANCE, "
				+ "Format(TAppr.OVERDUE_DATE, 'dd-MM-yyyy HH:mm:ss') OVERDUE_DATE, NR_OF_DAYS_IN_ARREARS, NR_OF_INSTALMENTS_IN_ARREARS, NPL_INDICATOR,  ACCOUNT_STATUS, Format(TAppr.ACCOUNT_STATUS_DATE, 'dd-MM-yyyy HH:mm:ss') ACCOUNT_STATUS_DATE, ACCOUNT_CLOSURE_REASON, REPAYMENT_PERIOD, "
				+ "Format(TAppr.DEFERRED_PAYMENT_DATE, 'dd-MM-yyyy HH:mm:ss') DEFERRED_PAYMENT_DATE, DEFERRED_PAYMENT_AMOUNT, PAYMENT_FREQUENCY, Format(TAppr.DISBURSEMENT_DATE, 'dd-MM-yyyy HH:mm:ss') DISBURSEMENT_DATE, INSTALMENT_AMOUNT, "
				+ "Format(TAppr.DATE_OF_LATEST_PAYMENT, 'dd-MM-yyyy HH:mm:ss') DATE_OF_LATEST_PAYMENT, LAST_PAYMENT_AMOUNT, TYPE_OF_SECURITY " + 
				" From RPT_INDIVIDUAL_CUSTOMER TAppr ");
		try
		{

			String orderBy = " Order By COUNTRY, LE_BOOK, BUSINESS_DATE, GROUP_TEMPLATE_ID";
			return getQueryPopupResults(dObj,new  StringBuffer(), strBufApprove, new String(), orderBy, params);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
}