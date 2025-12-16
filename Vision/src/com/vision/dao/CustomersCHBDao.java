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
import com.vision.vb.CustomersVb;

public class CustomersCHBDao extends AbstractDao<CustomersVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CustomersVb customersVb = new CustomersVb();
				customersVb.setCountry(rs.getString("COUNTRY"));
				customersVb.setLeBook(rs.getString("LE_BOOK"));
				customersVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				customersVb.setCustomerAcronym(rs.getString("CUSTOMER_ACRONYM"));
				customersVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				customersVb.setMaker(rs.getLong("MAKER"));
				customersVb.setVerifier(rs.getLong("VERIFIER"));
				customersVb.setCustomerOpenDate(rs.getString("CUSTOMER_OPEN_DATE"));
				customersVb.setCustomerName(rs.getString("CUSTOMER_NAME"));
				customersVb.setVisionOuc(rs.getString("VISION_OUC"));
				customersVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				customersVb.setVisionSbu(rs.getString("VISION_SBU"));
				if(rs.getString("GLOBAL_CUSTOMER_ID")!=null){
					customersVb.setGlobalCustomerId(rs.getString("GLOBAL_CUSTOMER_ID"));	
				}else{
					customersVb.setGlobalCustomerId("");
				}
				customersVb.setNaicsCode(rs.getString("NAICS_CODE"));
				customersVb.setCbOrgCodeAt(rs.getInt("CB_ORG_CODE_AT"));
				customersVb.setCbOrgCode(rs.getString("CB_ORG_CODE"));
				customersVb.setCbEconomicActCodeAt(rs.getInt("CB_ECONOMIC_ACT_CODE_AT"));
				customersVb.setCbEconomicActCode(rs.getString("CB_ECONOMIC_ACT_CODE"));
				customersVb.setCbDomicile(rs.getString("CB_DOMICILE"));
				customersVb.setCbNationality(rs.getString("CB_NATIONALITY"));
				customersVb.setCbResidence(rs.getString("CB_RESIDENCE"));
				customersVb.setCbMajorPartyIndicator(rs.getString("CB_MAJOR_PARTY_INDICATOR"));
				customersVb.setCustomerIdTypeAt(rs.getInt("CUSTOMER_ID_TYPE_AT"));
				customersVb.setCustomerIdType(rs.getString("CUSTOMER_ID_TYPE"));
				if(rs.getString("ID_DETAILS")!=null){
					customersVb.setIdDetails(rs.getString("ID_DETAILS"));	
				}else{
					customersVb.setIdDetails("");
				}
				customersVb.setPrimaryCid(rs.getString("PRIMARY_CID"));
				customersVb.setParentCid(rs.getString("PARENT_CID"));
				customersVb.setUltimateParent(rs.getString("ULTIMATE_PARENT"));
				if(rs.getString("CUSTOMER_HIERARCHY_1")!=null){
					customersVb.setCustomerHierarchy1(rs.getString("CUSTOMER_HIERARCHY_1"));	
				}else{
					customersVb.setCustomerHierarchy1("");
				}
				if(rs.getString("CUSTOMER_HIERARCHY_2")!=null){
					customersVb.setCustomerHierarchy2(rs.getString("CUSTOMER_HIERARCHY_2"));	
				}else{
					customersVb.setCustomerHierarchy2("");
				}
				if(rs.getString("CUSTOMER_HIERARCHY_3")!=null){
					customersVb.setCustomerHierarchy3(rs.getString("CUSTOMER_HIERARCHY_3"));	
				}else{
					customersVb.setCustomerHierarchy3("");
				}
				customersVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				customersVb.setCreditClassificationAt(rs.getInt("CREDIT_CLASSIFICATION_AT"));
				customersVb.setCreditClassification(rs.getString("CREDIT_CLASSIFICATION"));
				customersVb.setExternalRiskRatingAt(rs.getInt("EXTERNAL_RISK_RATING_AT"));
				customersVb.setExternalRiskRating(rs.getString("EXTERNAL_RISK_RATING"));
				customersVb.setObligorRiskRatingAt(rs.getInt("OBLIGOR_RISK_RATING_AT"));
				customersVb.setObligorRiskRating(rs.getString("OBLIGOR_RISK_RATING"));
				customersVb.setRelatedPartyAt(rs.getInt("RELATED_PARTY_AT"));
				customersVb.setRelatedParty(rs.getString("RELATED_PARTY"));
				customersVb.setCustomerTieringAt(rs.getInt("CUSTOMER_TIERING_AT"));
				customersVb.setCustomerTiering(rs.getString("CUSTOMER_TIERING"));
				customersVb.setSalesAcquisitionChannelAt(rs.getInt("SALES_ACQUISITION_CHANNEL_AT"));
				customersVb.setSalesAcquisitionChannel(rs.getString("SALES_ACQUISITION_CHANNEL"));
				if(rs.getString("MARKETING_CAMPAIGN")!=null){
					customersVb.setMarketingCampaign(rs.getString("MARKETING_CAMPAIGN"));
				}else{
					customersVb.setMarketingCampaign("");	
				}
				if(rs.getString("CROSSSALE_REFER_ID")!=null){
					customersVb.setCrosssaleReferId(rs.getString("CROSSSALE_REFER_ID"));	
				}else{
					customersVb.setCrosssaleReferId("");
				}
				customersVb.setCustomerIndicator(rs.getString("CUSTOMER_INDICATOR"));
				customersVb.setCustomerIndicatorAt(rs.getInt("CUSTOMER_INDICATOR_AT"));
				customersVb.setNumOfAccounts(rs.getString("NUM_OF_ACCOUNTS"));
				if(rs.getString("CUSTOMER_ATTRIBUTE_1")!=null){
					customersVb.setCustomerAttribute1(rs.getString("CUSTOMER_ATTRIBUTE_1"));	
				}else{
					customersVb.setCustomerAttribute1("");
				}
				if(rs.getString("CUSTOMER_ATTRIBUTE_2")!=null){
					customersVb.setCustomerAttribute2(rs.getString("CUSTOMER_ATTRIBUTE_2"));	
				}else{
					customersVb.setCustomerAttribute2("");
				}
				if(rs.getString("CUSTOMER_ATTRIBUTE_3")!=null){
					customersVb.setCustomerAttribute3(rs.getString("CUSTOMER_ATTRIBUTE_3"));	
				}else{
					customersVb.setCustomerAttribute3("");
				}
				customersVb.setCustomerSexAT(rs.getInt("CUSTOMER_SEX_AT"));
				customersVb.setCustomerSex(rs.getString("CUSTOMER_SEX"));
				if(rs.getString("COMM_ADDRESS_1")!=null){
					customersVb.setCommAddress1(rs.getString("COMM_ADDRESS_1"));	
				}else{
					customersVb.setCommAddress1("");
				}
				if(rs.getString("COMM_ADDRESS_2")!=null){
					customersVb.setCommAddress2(rs.getString("COMM_ADDRESS_2"));	
				}else{
					customersVb.setCommAddress2("");
				}
				customersVb.setCommCity(rs.getString("COMM_CITY"));
				customersVb.setCommState(rs.getString("COMM_STATE"));
				if(rs.getString("COMM_PIN_CODE")!=null){
					customersVb.setCommPinCode(rs.getString("COMM_PIN_CODE"));	
				}else{
					customersVb.setCommPinCode("");
				}
				if(rs.getString("PHONE_NUMBER")!=null){
					customersVb.setPhoneNumber(rs.getString("PHONE_NUMBER"));	
				}else{
					customersVb.setPhoneNumber("");
				}
				customersVb.setCommStateAt(rs.getString("COMM_STATE_AT"));
				customersVb.setCommCityAt(rs.getString("COMM_CITY_AT"));
				customersVb.setCustomerStatusNt(rs.getInt("CUSTOMER_STATUS_NT"));
				customersVb.setCustomerStatus(rs.getInt("CUSTOMER_STATUS"));
				customersVb.setDbStatus(rs.getInt("CUSTOMER_STATUS"));
				customersVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				customersVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				customersVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				customersVb.setDateCreation(rs.getString("DATE_CREATION"));
				customersVb.setCustomerMask(rs.getString("CUSTOMER_MASK"));
				return customersVb;
			}
		};
		return mapper;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CustomersVb customersVb = new CustomersVb();
				customersVb.setCountry(rs.getString("COUNTRY"));
				customersVb.setLeBook(rs.getString("LE_BOOK"));
				customersVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				customersVb.setCustomerName(rs.getString("CUSTOMER_NAME"));
				customersVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				customersVb.setMaker(rs.getLong("MAKER"));
				customersVb.setVerifier(rs.getLong("VERIFIER"));			
				return customersVb;
			}
		};
		return mapper;
	}	
	public List<CustomersVb> getQueryPopupResults(CustomersVb dObj){
		Vector<Object> params = new Vector<Object>();
			StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.CUSTOMER_ID, TAppr.CUSTOMER_NAME, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER  From CUSTOMERS TAppr ");
			String strWhereNotExists = new String( " Not Exists (Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.CUSTOMER_ID, TPend.CUSTOMER_ACRONYM, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER" +
				"  From CUSTOMERS_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY And TPend.LE_BOOK = TAppr.LE_BOOK And TPend.CUSTOMER_ID = TAppr.CUSTOMER_ID)");
			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.CUSTOMER_ID, TPend.CUSTOMER_NAME, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER From CUSTOMERS_PEND TPend ");
		try
		{
			logger.info("Forming Dynamic query ");
			if(dObj.getCustomerStatus() != -1){
				params.addElement(new Integer(dObj.getCustomerStatus()));
				CommonUtils.addToQuery("TAppr.CUSTOMER_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_STATUS = ?", strBufPending);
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
			//check if the column [CUSTOMER_OPEN_DATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerOpenDate()))
			{
				String endDate=dObj.getCustomerOpenDate();
				if(endDate.trim().indexOf(" ")>-1){
					params.addElement(dObj.getCustomerOpenDate());
					CommonUtils.addToQuery("TAppr.CUSTOMER_OPEN_DATE = CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.CUSTOMER_OPEN_DATE = CONVERT(date, ?, 103) ", strBufPending);
				}else{
					params.addElement(endDate.trim());
					params.addElement(endDate.trim());
					CommonUtils.addToQuery("TAppr.CUSTOMER_OPEN_DATE BETWEEN CONVERT(date, ?, 103) AND CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.CUSTOMER_OPEN_DATE BETWEEN CONVERT(date, ?, 103) AND CONVERT(date, ?, 103) ", strBufPending);
				}
			}
			//check if the column [CUSTOMER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement( dObj.getCustomerId().toUpperCase() );
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_ID = ?", strBufPending);
			}

			//check if the column [CUSTOMER_NAME] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerName()))
			{
				params.addElement("%" + dObj.getCustomerName().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_NAME) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CUSTOMER_NAME) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCustomerMask()) && !"-1".equalsIgnoreCase(dObj.getCustomerMask()))
			{
				params.addElement(dObj.getCustomerMask());
				CommonUtils.addToQuery("TAppr.CUSTOMER_MASK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_MASK = ?", strBufPending);
			}
			//check if the column [CUSTOMER_ACRONYM] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerAcronym()))
			{
				params.addElement("%" + dObj.getCustomerAcronym().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_ACRONYM) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CUSTOMER_ACRONYM) LIKE ?", strBufPending);
			}

			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement("%" + dObj.getVisionOuc().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.VISION_OUC) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VISION_OUC) LIKE ?", strBufPending);
			}

			//check if the column [VISION_SBU] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				params.addElement(dObj.getVisionSbu().toUpperCase() );
				CommonUtils.addToQuery("TAppr.VISION_SBU = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_SBU = ?", strBufPending);
			}

			//check if the column [GLOBAL_CUSTOMER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlobalCustomerId()))
			{
				params.addElement("%" + dObj.getGlobalCustomerId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.GLOBAL_CUSTOMER_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GLOBAL_CUSTOMER_ID) LIKE ?", strBufPending);
			}

			//check if the column [NAICS_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getNaicsCode()))
			{
				params.addElement(new Integer(dObj.getNaicsCode()));
				CommonUtils.addToQuery("TAppr.NAICS_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NAICS_CODE = ?", strBufPending);
			}

			//check if the column [CB_ORG_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbOrgCode()) && !"-1".equalsIgnoreCase(dObj.getCbOrgCode()))
			{
				params.addElement(dObj.getCbOrgCode().toUpperCase());
				CommonUtils.addToQuery("TAppr.CB_ORG_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_ORG_CODE = ?", strBufPending);
			}

			//check if the column [CB_ECONOMIC_ACT_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbEconomicActCode()) && !"-1".equalsIgnoreCase(dObj.getCbEconomicActCode()))
			{
				params.addElement(dObj.getCbEconomicActCode().toUpperCase());
				CommonUtils.addToQuery("TAppr.CB_ECONOMIC_ACT_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_ECONOMIC_ACT_CODE = ?", strBufPending);
			}

			//check if the column [CB_DOMICILE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbDomicile()))
			{
				params.addElement("%" + dObj.getCbDomicile().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CB_DOMICILE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_DOMICILE LIKE ?", strBufPending);
			}

			//check if the column [CB_NATIONALITY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbNationality()))
			{
				params.addElement("%" + dObj.getCbNationality().toUpperCase()+ "%");
				CommonUtils.addToQuery("TAppr.CB_NATIONALITY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_NATIONALITY LIKE ?", strBufPending);
			}

			//check if the column [CB_RESIDENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbResidence()))
			{
				params.addElement("%" + dObj.getCbResidence().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CB_RESIDENCE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_RESIDENCE LIKE ?", strBufPending);
			}
			//check if the column [CUSTOMER_ID_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerIdType()) && !"-1".equalsIgnoreCase(dObj.getCustomerIdType()))
			{
				params.addElement(dObj.getCustomerIdType().toUpperCase());
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_ID_TYPE = ?", strBufPending);
			}

			//check if the column [ID_DETAILS] should be included in the query
			if (ValidationUtil.isValid(dObj.getIdDetails()))
			{
				params.addElement("%" + dObj.getIdDetails().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ID_DETAILS) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ID_DETAILS) LIKE ?", strBufPending);
			}

			//check if the column [PRIMARY_CID] should be included in the query
			if (ValidationUtil.isValid(dObj.getPrimaryCid()))
			{
				params.addElement("%" + dObj.getPrimaryCid().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.PRIMARY_CID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRIMARY_CID LIKE ?", strBufPending);
			}

			//check if the column [PARENT_CID] should be included in the query
			if (ValidationUtil.isValid(dObj.getParentCid()))
			{
				params.addElement("%" + dObj.getParentCid().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.PARENT_CID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PARENT_CID LIKE ?", strBufPending);
			}

			//check if the column [ULTIMATE_PARENT] should be included in the query
			if (ValidationUtil.isValid(dObj.getUltimateParent()))
			{
				params.addElement("%" + dObj.getUltimateParent().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.ULTIMATE_PARENT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ULTIMATE_PARENT LIKE ?", strBufPending);
			}

			//check if the column [CUSTOMER_HIERARCHY_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerHierarchy1()))
			{
				params.addElement("%" + dObj.getCustomerHierarchy1().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CUSTOMER_HIERARCHY_1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_HIERARCHY_1 LIKE ?", strBufPending);
			}

			//check if the column [CUSTOMER_HIERARCHY_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerHierarchy2()))
			{
				params.addElement("%" + dObj.getCustomerHierarchy2().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CUSTOMER_HIERARCHY_2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_HIERARCHY_2 LIKE ?", strBufPending);
			}

			//check if the column [CUSTOMER_HIERARCHY_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerHierarchy3()))
			{
				params.addElement("%" + dObj.getCustomerHierarchy3().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CUSTOMER_HIERARCHY_3 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_HIERARCHY_3 LIKE ?", strBufPending);
			}

			//check if the column [ACCOUNT_OFFICER] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				params.addElement("%" + dObj.getAccountOfficer().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.ACCOUNT_OFFICER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_OFFICER LIKE ?", strBufPending);
			}

			//check if the column [CREDIT_CLASSIFICATION] should be included in the query
			if (ValidationUtil.isValid(dObj.getCreditClassification()) && !"-1".equalsIgnoreCase(dObj.getCreditClassification()))
			{
				params.addElement(dObj.getCreditClassification().toUpperCase());
				CommonUtils.addToQuery("TAppr.CREDIT_CLASSIFICATION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CREDIT_CLASSIFICATION = ?", strBufPending);
			}

			//check if the column [EXTERNAL_RISK_RATING] should be included in the query
			if (ValidationUtil.isValid(dObj.getExternalRiskRating()) && !"-1".equalsIgnoreCase(dObj.getExternalRiskRating()))
			{
				params.addElement(dObj.getExternalRiskRating().toUpperCase());
				CommonUtils.addToQuery("TAppr.EXTERNAL_RISK_RATING = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.EXTERNAL_RISK_RATING = ?", strBufPending);
			}

			//check if the column [OBLIGOR_RISK_RATING] should be included in the query
			if (ValidationUtil.isValid(dObj.getObligorRiskRating()) && !"-1".equalsIgnoreCase(dObj.getObligorRiskRating()))
			{
				params.addElement(dObj.getObligorRiskRating().toUpperCase() );
				CommonUtils.addToQuery("TAppr.OBLIGOR_RISK_RATING = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OBLIGOR_RISK_RATING = ?", strBufPending);
			}

			//check if the column [RELATED_PARTY] should be included in the query
			if (ValidationUtil.isValid(dObj.getRelatedParty()) && !"-1".equalsIgnoreCase(dObj.getRelatedParty()))
			{
				params.addElement(dObj.getRelatedParty().toUpperCase());
				CommonUtils.addToQuery("TAppr.RELATED_PARTY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RELATED_PARTY = ?", strBufPending);
			}

			//check if the column [CUSTOMER_TIERING] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerTiering()) && !"-1".equalsIgnoreCase(dObj.getCustomerTiering()))
			{
				params.addElement( dObj.getCustomerTiering().toUpperCase());
				CommonUtils.addToQuery("TAppr.CUSTOMER_TIERING = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_TIERING = ?", strBufPending);
			}

			//check if the column [SALES_ACQUISITION_CHANNEL] should be included in the query
			if (ValidationUtil.isValid(dObj.getSalesAcquisitionChannel()) && !"-1".equalsIgnoreCase(dObj.getSalesAcquisitionChannel()))
			{
				params.addElement(dObj.getSalesAcquisitionChannel().toUpperCase() );
				CommonUtils.addToQuery("UPPER(TAppr.SALES_ACQUISITION_CHANNEL) = ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SALES_ACQUISITION_CHANNEL) = ?", strBufPending);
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

			//check if the column [CUSTOMER_INDICATOR] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerIndicator()) && !"-1".equalsIgnoreCase(dObj.getCustomerIndicator()))
			{
				params.addElement(dObj.getCustomerIndicator().toUpperCase());
				CommonUtils.addToQuery("TAppr.CUSTOMER_INDICATOR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_INDICATOR = ?", strBufPending);
			}

			//check if the column [NUM_OF_ACCOUNTS] should be included in the query
			if (ValidationUtil.isValid(dObj.getNumOfAccounts()))
			{
				params.addElement(new Integer(dObj.getNumOfAccounts()));
				CommonUtils.addToQuery("TAppr.NUM_OF_ACCOUNTS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NUM_OF_ACCOUNTS = ?", strBufPending);
			}

			//check if the column [CUSTOMER_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerAttribute1()) && !"-1".equalsIgnoreCase(dObj.getCustomerAttribute1()))
			{
				params.addElement("%" + dObj.getCustomerAttribute1().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CUSTOMER_ATTRIBUTE_1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_ATTRIBUTE_1 LIKE ?", strBufPending);
			}

			//check if the column [CUSTOMER_SEX] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerSex()) && !"-1".equalsIgnoreCase(dObj.getCustomerSex()))
			{
				params.addElement(dObj.getCustomerSex());
				CommonUtils.addToQuery("TAppr.CUSTOMER_SEX = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_SEX = ?", strBufPending);
			}
		
			//check if the column [COMM_ADDRESS_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getCommAddress1()))
			{
				params.addElement("%" + dObj.getCommAddress1()+ "%");
				CommonUtils.addToQuery("TAppr.COMM_ADDRESS_1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COMM_ADDRESS_1 LIKE ?", strBufPending);
			}
			//check if the column [COMM_ADDRESS_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getCommAddress2()))
			{
				params.addElement("%" + dObj.getCommAddress2()+ "%");
				CommonUtils.addToQuery("TAppr.COMM_ADDRESS_2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COMM_ADDRESS_2 LIKE ?", strBufPending);
			}

			//check if the column [COMM_CITY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCommCity()) && !"-1".equalsIgnoreCase(dObj.getCommCity()))
			{
				params.addElement(dObj.getCommCity());
				CommonUtils.addToQuery("TAppr.COMM_CITY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COMM_CITY = ?", strBufPending);
			}
			//check if the column [COMM_STATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCommCity()) && !"-1".equalsIgnoreCase(dObj.getCommCity()))
			{
				params.addElement(dObj.getCommState());
				CommonUtils.addToQuery("TAppr.COMM_STATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COMM_STATE = ?", strBufPending);
			}

			//check if the column [COMM_PIN_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCommPinCode()))
			{
				params.addElement("%" + dObj.getCommPinCode()+ "%");
				CommonUtils.addToQuery("TAppr.COMM_PIN_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COMM_PIN_CODE LIKE ?", strBufPending);
			}
			//check if the column [PHONE_NUMBER] should be included in the query
			if (ValidationUtil.isValid(dObj.getPhoneNumber()))
			{
				params.addElement("%" + dObj.getPhoneNumber()+ "%");
				CommonUtils.addToQuery("TAppr.PHONE_NUMBER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PHONE_NUMBER LIKE ?", strBufPending);
			}
			
			//check if the column [CUSTOMER_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerAttribute2()) && !"-1".equalsIgnoreCase(dObj.getCustomerAttribute2()))
			{
				params.addElement("%" + dObj.getCustomerAttribute2().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CUSTOMER_ATTRIBUTE_2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_ATTRIBUTE_2 LIKE ?", strBufPending);
			}

			//check if the column [CUSTOMER_ATTRIBUTE_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerAttribute3()) && !"-1".equalsIgnoreCase(dObj.getCustomerAttribute3()))
			{
				params.addElement("%" + dObj.getCustomerAttribute3().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CUSTOMER_ATTRIBUTE_3 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_ATTRIBUTE_3 LIKE ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, CUSTOMER_ID";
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
	public List<CustomersVb> getQueryResults(CustomersVb dObj, int intStatus){
		List<CustomersVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.CUSTOMER_ID, TAppr.CUSTOMER_NAME," +
			"TAppr.CUSTOMER_ACRONYM, Format(TAppr.CUSTOMER_OPEN_DATE, 'DD-MM-RRRR') CUSTOMER_OPEN_DATE, TAppr.VISION_OUC, TAppr.VISION_SBU_AT," +
			"TAppr.VISION_SBU, TAppr.GLOBAL_CUSTOMER_ID, TAppr.NAICS_CODE," +
			"TAppr.CB_ORG_CODE_AT, TAppr.CB_ORG_CODE, TAppr.CB_ECONOMIC_ACT_CODE_AT," +
			"TAppr.CB_ECONOMIC_ACT_CODE, TAppr.CB_DOMICILE," +
			"TAppr.CB_NATIONALITY, TAppr.CB_RESIDENCE, TAppr.CB_MAJOR_PARTY_INDICATOR," +
			"TAppr.CUSTOMER_ID_TYPE_AT, TAppr.CUSTOMER_ID_TYPE," +
			"TAppr.ID_DETAILS, TAppr.PRIMARY_CID, TAppr.PARENT_CID," +
			"TAppr.ULTIMATE_PARENT, TAppr.CUSTOMER_HIERARCHY_1," +
			"TAppr.CUSTOMER_HIERARCHY_2, TAppr.CUSTOMER_HIERARCHY_3," +
			"TAppr.ACCOUNT_OFFICER, TAppr.CUSTOMER_MASK, TAppr.CREDIT_CLASSIFICATION_AT," +
			"TAppr.CREDIT_CLASSIFICATION, TAppr.EXTERNAL_RISK_RATING_AT," +
			"TAppr.EXTERNAL_RISK_RATING, TAppr.OBLIGOR_RISK_RATING_AT," +
			"TAppr.OBLIGOR_RISK_RATING, TAppr.RELATED_PARTY_AT," +
			"TAppr.RELATED_PARTY, TAppr.CUSTOMER_TIERING_AT," +
			"TAppr.CUSTOMER_TIERING, TAppr.SALES_ACQUISITION_CHANNEL_AT," +
			"TAppr.SALES_ACQUISITION_CHANNEL, TAppr.MARKETING_CAMPAIGN," +
			"TAppr.CROSSSALE_REFER_ID, TAppr.CUSTOMER_INDICATOR, TAppr.CUSTOMER_INDICATOR_AT," +
			"TAppr.NUM_OF_ACCOUNTS, TAppr.CUSTOMER_ATTRIBUTE_1," +
			"TAppr.CUSTOMER_ATTRIBUTE_2, TAppr.CUSTOMER_ATTRIBUTE_3, TAppr.CUSTOMER_SEX_AT, TAppr.CUSTOMER_SEX,TAppr.COMM_ADDRESS_1, TAppr.COMM_ADDRESS_2, TAppr.COMM_CITY, " +
			"TAppr.COMM_STATE, TAppr.COMM_PIN_CODE, TAppr.PHONE_NUMBER, TAppr.COMM_STATE_AT, TAppr.COMM_CITY_AT," +
			"TAppr.CUSTOMER_STATUS_NT, TAppr.CUSTOMER_STATUS," +
			"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CUSTOMERS TAppr " + 
			"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.CUSTOMER_ID = ?");

		String strQueryPend = new String("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.CUSTOMER_ID, TPend.CUSTOMER_NAME," +
			"TPend.CUSTOMER_ACRONYM, Format(TPend.CUSTOMER_OPEN_DATE, 'DD-MM-RRRR') CUSTOMER_OPEN_DATE, TPend.VISION_OUC, TPend.VISION_SBU_AT," +
			"TPend.VISION_SBU, TPend.GLOBAL_CUSTOMER_ID, TPend.NAICS_CODE," +
			"TPend.CB_ORG_CODE_AT, TPend.CB_ORG_CODE, TPend.CB_ECONOMIC_ACT_CODE_AT," +
			"TPend.CB_ECONOMIC_ACT_CODE, TPend.CB_DOMICILE," +
			"TPend.CB_NATIONALITY, TPend.CB_RESIDENCE, TPend.CB_MAJOR_PARTY_INDICATOR," +
			"TPend.CUSTOMER_ID_TYPE_AT, TPend.CUSTOMER_ID_TYPE," +
			"TPend.ID_DETAILS, TPend.PRIMARY_CID, TPend.PARENT_CID," +
			"TPend.ULTIMATE_PARENT, TPend.CUSTOMER_HIERARCHY_1," +
			"TPend.CUSTOMER_HIERARCHY_2, TPend.CUSTOMER_HIERARCHY_3," +
			"TPend.ACCOUNT_OFFICER, TPend.CUSTOMER_MASK, TPend.CREDIT_CLASSIFICATION_AT," +
			"TPend.CREDIT_CLASSIFICATION, TPend.EXTERNAL_RISK_RATING_AT," +
			"TPend.EXTERNAL_RISK_RATING, TPend.OBLIGOR_RISK_RATING_AT," +
			"TPend.OBLIGOR_RISK_RATING, TPend.RELATED_PARTY_AT," +
			"TPend.RELATED_PARTY, TPend.CUSTOMER_TIERING_AT," +
			"TPend.CUSTOMER_TIERING, TPend.SALES_ACQUISITION_CHANNEL_AT," +
			"TPend.SALES_ACQUISITION_CHANNEL, TPend.MARKETING_CAMPAIGN," +
			"TPend.CROSSSALE_REFER_ID, TPend.CUSTOMER_INDICATOR, TPend.CUSTOMER_INDICATOR_AT," +
			"TPend.NUM_OF_ACCOUNTS, TPend.CUSTOMER_ATTRIBUTE_1," +
			"TPend.CUSTOMER_ATTRIBUTE_2, TPend.CUSTOMER_ATTRIBUTE_3, TPend.CUSTOMER_SEX_AT, TPend.CUSTOMER_SEX,TPend.COMM_ADDRESS_1, TPend.COMM_ADDRESS_2, TPend.COMM_CITY, TPend.COMM_STATE, " +
			"TPend.COMM_PIN_CODE, TPend.PHONE_NUMBER, TPend.COMM_STATE_AT, TPend.COMM_CITY_AT," +
			"TPend.CUSTOMER_STATUS_NT, TPend.CUSTOMER_STATUS," +
			"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CUSTOMERS_PEND TPend " + 
		"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.CUSTOMER_ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getCustomerId());	//[CUSTOMER_ID]
		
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
	protected List<CustomersVb> selectApprovedRecord(CustomersVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<CustomersVb> doSelectPendingRecord(CustomersVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(CustomersVb records){return records.getCustomerStatus();}
	@Override
	protected void setStatus(CustomersVb vObject,int status){vObject.setCustomerStatus(status);}
	@Override
	protected int doInsertionAppr(CustomersVb vObject){
		String query = "Insert Into CUSTOMERS ( COUNTRY, LE_BOOK, CUSTOMER_OPEN_DATE, CUSTOMER_ID, CUSTOMER_NAME, CUSTOMER_ACRONYM, " +
		"VISION_OUC, VISION_SBU_AT, VISION_SBU, GLOBAL_CUSTOMER_ID, NAICS_CODE, CB_ORG_CODE_AT," +
		"CB_ORG_CODE, CB_ECONOMIC_ACT_CODE_AT, CB_ECONOMIC_ACT_CODE, CB_DOMICILE, CB_NATIONALITY," +
		"CB_RESIDENCE, CB_MAJOR_PARTY_INDICATOR, CUSTOMER_ID_TYPE_AT, CUSTOMER_ID_TYPE, ID_DETAILS," +
		"PRIMARY_CID, PARENT_CID, ULTIMATE_PARENT, CUSTOMER_HIERARCHY_1, CUSTOMER_HIERARCHY_2," +
		"CUSTOMER_HIERARCHY_3, ACCOUNT_OFFICER, CUSTOMER_MASK, CREDIT_CLASSIFICATION_AT, CREDIT_CLASSIFICATION," +
		"EXTERNAL_RISK_RATING_AT, EXTERNAL_RISK_RATING, OBLIGOR_RISK_RATING_AT, OBLIGOR_RISK_RATING," +
		"RELATED_PARTY_AT, RELATED_PARTY, CUSTOMER_TIERING_AT, CUSTOMER_TIERING, SALES_ACQUISITION_CHANNEL_AT," +
		"SALES_ACQUISITION_CHANNEL, MARKETING_CAMPAIGN, CROSSSALE_REFER_ID, CUSTOMER_INDICATOR," +
		"NUM_OF_ACCOUNTS, CUSTOMER_ATTRIBUTE_1, CUSTOMER_ATTRIBUTE_2, CUSTOMER_ATTRIBUTE_3, CUSTOMER_SEX_AT, CUSTOMER_SEX," +
		"COMM_ADDRESS_1, COMM_ADDRESS_2, COMM_CITY_AT, COMM_CITY, COMM_STATE_AT, COMM_STATE, COMM_PIN_CODE, PHONE_NUMBER," +
		"CUSTOMER_STATUS_NT, CUSTOMER_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER," +
		"VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)" +
		"Values (?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerOpenDate(),vObject.getCustomerId(),vObject.getCustomerName(),vObject.getCustomerAcronym(),
				vObject.getVisionOuc(),vObject.getVisionSbuAt(),vObject.getVisionSbu(),vObject.getGlobalCustomerId(),vObject.getNaicsCode(),vObject.getCbOrgCodeAt(),
				vObject.getCbOrgCode(),vObject.getCbEconomicActCodeAt(),vObject.getCbEconomicActCode(),vObject.getCbDomicile(),vObject.getCbNationality(),
				vObject.getCbResidence(),vObject.getCbMajorPartyIndicator(),vObject.getCustomerIdTypeAt(),vObject.getCustomerIdType(),vObject.getIdDetails(),
				vObject.getPrimaryCid(),vObject.getParentCid(),vObject.getUltimateParent(),vObject.getCustomerHierarchy1(),vObject.getCustomerHierarchy2(),
				vObject.getCustomerHierarchy3(),vObject.getAccountOfficer(), vObject.getCustomerMask(),vObject.getCreditClassificationAt(),vObject.getCreditClassification(),
				vObject.getExternalRiskRatingAt(),vObject.getExternalRiskRating(),vObject.getObligorRiskRatingAt(),vObject.getObligorRiskRating(),
				vObject.getRelatedPartyAt(),vObject.getRelatedParty(),vObject.getCustomerTieringAt(),vObject.getCustomerTiering(),vObject.getSalesAcquisitionChannelAt(),
				vObject.getSalesAcquisitionChannel(),vObject.getMarketingCampaign(),vObject.getCrosssaleReferId(),vObject.getCustomerIndicator(),
				vObject.getNumOfAccounts(),vObject.getCustomerAttribute1(),vObject.getCustomerAttribute2(),vObject.getCustomerAttribute3(),vObject.getCustomerSexAT(),vObject.getCustomerSex(),
				vObject.getCommAddress1(),vObject.getCommAddress2(),vObject.getCommCityAt(),vObject.getCommCity(),vObject.getCommStateAt(),vObject.getCommState(),vObject.getCommPinCode(),vObject.getPhoneNumber(),
				vObject.getCustomerStatusNt(),vObject.getCustomerStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(CustomersVb vObject){
		String query = "Insert Into CUSTOMERS_PEND ( COUNTRY, LE_BOOK, CUSTOMER_OPEN_DATE, CUSTOMER_ID, CUSTOMER_NAME, CUSTOMER_ACRONYM, " +
		"VISION_OUC, VISION_SBU_AT, VISION_SBU, GLOBAL_CUSTOMER_ID, NAICS_CODE, CB_ORG_CODE_AT," +
		"CB_ORG_CODE, CB_ECONOMIC_ACT_CODE_AT, CB_ECONOMIC_ACT_CODE, CB_DOMICILE, CB_NATIONALITY," +
		"CB_RESIDENCE, CB_MAJOR_PARTY_INDICATOR, CUSTOMER_ID_TYPE_AT, CUSTOMER_ID_TYPE, ID_DETAILS," +
		"PRIMARY_CID, PARENT_CID, ULTIMATE_PARENT, CUSTOMER_HIERARCHY_1, CUSTOMER_HIERARCHY_2," +
		"CUSTOMER_HIERARCHY_3, ACCOUNT_OFFICER, CUSTOMER_MASK, CREDIT_CLASSIFICATION_AT, CREDIT_CLASSIFICATION," +
		"EXTERNAL_RISK_RATING_AT, EXTERNAL_RISK_RATING, OBLIGOR_RISK_RATING_AT, OBLIGOR_RISK_RATING," +
		"RELATED_PARTY_AT, RELATED_PARTY, CUSTOMER_TIERING_AT, CUSTOMER_TIERING, SALES_ACQUISITION_CHANNEL_AT," +
		"SALES_ACQUISITION_CHANNEL, MARKETING_CAMPAIGN, CROSSSALE_REFER_ID, CUSTOMER_INDICATOR," +
		"NUM_OF_ACCOUNTS, CUSTOMER_ATTRIBUTE_1, CUSTOMER_ATTRIBUTE_2, CUSTOMER_ATTRIBUTE_3, CUSTOMER_SEX_AT, CUSTOMER_SEX," +
		"COMM_ADDRESS_1, COMM_ADDRESS_2, COMM_CITY_AT, COMM_CITY, COMM_STATE_AT, COMM_STATE, COMM_PIN_CODE, PHONE_NUMBER," +
		"CUSTOMER_STATUS_NT, CUSTOMER_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER," +
		"VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)" +
		"Values (?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerOpenDate(),vObject.getCustomerId(),vObject.getCustomerName(),vObject.getCustomerAcronym(),
				vObject.getVisionOuc(),vObject.getVisionSbuAt(),vObject.getVisionSbu(),vObject.getGlobalCustomerId(),vObject.getNaicsCode(),vObject.getCbOrgCodeAt(),
				vObject.getCbOrgCode(),vObject.getCbEconomicActCodeAt(),vObject.getCbEconomicActCode(),vObject.getCbDomicile(),vObject.getCbNationality(),
				vObject.getCbResidence(),vObject.getCbMajorPartyIndicator(),vObject.getCustomerIdTypeAt(),vObject.getCustomerIdType(),vObject.getIdDetails(),
				vObject.getPrimaryCid(),vObject.getParentCid(),vObject.getUltimateParent(),vObject.getCustomerHierarchy1(),vObject.getCustomerHierarchy2(),
				vObject.getCustomerHierarchy3(),vObject.getAccountOfficer(), vObject.getCustomerMask(),vObject.getCreditClassificationAt(),vObject.getCreditClassification(),
				vObject.getExternalRiskRatingAt(),vObject.getExternalRiskRating(),vObject.getObligorRiskRatingAt(),vObject.getObligorRiskRating(),
				vObject.getRelatedPartyAt(),vObject.getRelatedParty(),vObject.getCustomerTieringAt(),vObject.getCustomerTiering(),vObject.getSalesAcquisitionChannelAt(),
				vObject.getSalesAcquisitionChannel(),vObject.getMarketingCampaign(),vObject.getCrosssaleReferId(),vObject.getCustomerIndicator(),
				vObject.getNumOfAccounts(),vObject.getCustomerAttribute1(),vObject.getCustomerAttribute2(),vObject.getCustomerAttribute3(),vObject.getCustomerSexAT(),vObject.getCustomerSex(),
				vObject.getCommAddress1(),vObject.getCommAddress2(),vObject.getCommCityAt(),vObject.getCommCity(),vObject.getCommStateAt(),vObject.getCommState(),vObject.getCommPinCode(),vObject.getPhoneNumber(),
				vObject.getCustomerStatusNt(),vObject.getCustomerStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(CustomersVb vObject){
		String query = "Insert Into CUSTOMERS_PEND ( COUNTRY, LE_BOOK, CUSTOMER_OPEN_DATE, CUSTOMER_ID, CUSTOMER_NAME, CUSTOMER_ACRONYM, " +
		"VISION_OUC, VISION_SBU_AT, VISION_SBU, GLOBAL_CUSTOMER_ID, NAICS_CODE, CB_ORG_CODE_AT," +
		"CB_ORG_CODE, CB_ECONOMIC_ACT_CODE_AT, CB_ECONOMIC_ACT_CODE, CB_DOMICILE, CB_NATIONALITY," +
		"CB_RESIDENCE, CB_MAJOR_PARTY_INDICATOR, CUSTOMER_ID_TYPE_AT, CUSTOMER_ID_TYPE, ID_DETAILS," +
		"PRIMARY_CID, PARENT_CID, ULTIMATE_PARENT, CUSTOMER_HIERARCHY_1, CUSTOMER_HIERARCHY_2," +
		"CUSTOMER_HIERARCHY_3, ACCOUNT_OFFICER, CUSTOMER_MASK, CREDIT_CLASSIFICATION_AT, CREDIT_CLASSIFICATION," +
		"EXTERNAL_RISK_RATING_AT, EXTERNAL_RISK_RATING, OBLIGOR_RISK_RATING_AT, OBLIGOR_RISK_RATING," +
		"RELATED_PARTY_AT, RELATED_PARTY, CUSTOMER_TIERING_AT, CUSTOMER_TIERING, SALES_ACQUISITION_CHANNEL_AT," +
		"SALES_ACQUISITION_CHANNEL, MARKETING_CAMPAIGN, CROSSSALE_REFER_ID, CUSTOMER_INDICATOR," +
		"NUM_OF_ACCOUNTS, CUSTOMER_ATTRIBUTE_1, CUSTOMER_ATTRIBUTE_2, CUSTOMER_ATTRIBUTE_3, CUSTOMER_SEX_AT, CUSTOMER_SEX," +
		"COMM_ADDRESS_1, COMM_ADDRESS_2, COMM_CITY_AT, COMM_CITY, COMM_STATE_AT, COMM_STATE, COMM_PIN_CODE, PHONE_NUMBER," +
		"CUSTOMER_STATUS_NT, CUSTOMER_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER," +
		"VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)" +
		"Values (?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerOpenDate(),vObject.getCustomerId(),vObject.getCustomerName(),vObject.getCustomerAcronym(),
				vObject.getVisionOuc(),vObject.getVisionSbuAt(),vObject.getVisionSbu(),vObject.getGlobalCustomerId(),vObject.getNaicsCode(),vObject.getCbOrgCodeAt(),
				vObject.getCbOrgCode(),vObject.getCbEconomicActCodeAt(),vObject.getCbEconomicActCode(),vObject.getCbDomicile(),vObject.getCbNationality(),
				vObject.getCbResidence(),vObject.getCbMajorPartyIndicator(),vObject.getCustomerIdTypeAt(),vObject.getCustomerIdType(),vObject.getIdDetails(),
				vObject.getPrimaryCid(),vObject.getParentCid(),vObject.getUltimateParent(),vObject.getCustomerHierarchy1(),vObject.getCustomerHierarchy2(),
				vObject.getCustomerHierarchy3(),vObject.getAccountOfficer(), vObject.getCustomerMask(),vObject.getCreditClassificationAt(),vObject.getCreditClassification(),
				vObject.getExternalRiskRatingAt(),vObject.getExternalRiskRating(),vObject.getObligorRiskRatingAt(),vObject.getObligorRiskRating(),
				vObject.getRelatedPartyAt(),vObject.getRelatedParty(),vObject.getCustomerTieringAt(),vObject.getCustomerTiering(),vObject.getSalesAcquisitionChannelAt(),
				vObject.getSalesAcquisitionChannel(),vObject.getMarketingCampaign(),vObject.getCrosssaleReferId(),vObject.getCustomerIndicator(),
				vObject.getNumOfAccounts(),vObject.getCustomerAttribute1(),vObject.getCustomerAttribute2(),vObject.getCustomerAttribute3(),vObject.getCustomerSexAT(),vObject.getCustomerSex(),
				vObject.getCommAddress1(),vObject.getCommAddress2(),vObject.getCommCityAt(),vObject.getCommCity(),vObject.getCommStateAt(),vObject.getCommState(),vObject.getCommPinCode(),vObject.getPhoneNumber(),
				vObject.getCustomerStatusNt(),vObject.getCustomerStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(),vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);		
	}
	@Override
	protected int doUpdateAppr(CustomersVb vObject){
		String query = "Update CUSTOMERS set CUSTOMER_OPEN_DATE = CONVERT(date, ?, 103), CUSTOMER_NAME = ?, CUSTOMER_ACRONYM = ?, " +
		"VISION_OUC = ?, VISION_SBU_AT = ?, VISION_SBU = ?, GLOBAL_CUSTOMER_ID = ?, NAICS_CODE = ?, CB_ORG_CODE_AT = ?," +
		"CB_ORG_CODE = ?, CB_ECONOMIC_ACT_CODE_AT = ?, CB_ECONOMIC_ACT_CODE = ?, CB_DOMICILE = ?, CB_NATIONALITY = ?," +
		"CB_RESIDENCE = ?, CB_MAJOR_PARTY_INDICATOR = ?, CUSTOMER_ID_TYPE_AT = ?, CUSTOMER_ID_TYPE = ?, ID_DETAILS = ?," +
		"PRIMARY_CID = ?, PARENT_CID = ?, ULTIMATE_PARENT = ?, CUSTOMER_HIERARCHY_1 = ?, CUSTOMER_HIERARCHY_2 = ?," +
		"CUSTOMER_HIERARCHY_3 = ?, ACCOUNT_OFFICER = ?, CUSTOMER_MASK = ?, CREDIT_CLASSIFICATION_AT = ?, CREDIT_CLASSIFICATION = ?," +
		"EXTERNAL_RISK_RATING_AT = ?, EXTERNAL_RISK_RATING = ?, OBLIGOR_RISK_RATING_AT = ?, OBLIGOR_RISK_RATING = ?," +
		"RELATED_PARTY_AT = ?, RELATED_PARTY = ?, CUSTOMER_TIERING_AT = ?, CUSTOMER_TIERING = ?, SALES_ACQUISITION_CHANNEL_AT = ?," +
		"SALES_ACQUISITION_CHANNEL = ?, MARKETING_CAMPAIGN = ?, CROSSSALE_REFER_ID = ?, CUSTOMER_INDICATOR = ?," +
		"NUM_OF_ACCOUNTS = ?, CUSTOMER_ATTRIBUTE_1 = ?, CUSTOMER_ATTRIBUTE_2 = ?, CUSTOMER_ATTRIBUTE_3 = ?, CUSTOMER_SEX_AT = ?, CUSTOMER_SEX = ?," +
		"COMM_ADDRESS_1 = ?, COMM_ADDRESS_2 = ?, COMM_CITY_AT = ?, COMM_CITY = ?, COMM_STATE_AT = ?, COMM_STATE = ?, COMM_PIN_CODE = ?, PHONE_NUMBER = ?," +
		"CUSTOMER_STATUS_NT = ?, CUSTOMER_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+
		" Where COUNTRY = ? AND LE_BOOK = ? AND CUSTOMER_ID = ? ";
		Object[] args = {vObject.getCustomerOpenDate(),vObject.getCustomerName(),vObject.getCustomerAcronym(),
				vObject.getVisionOuc(),vObject.getVisionSbuAt(),vObject.getVisionSbu(),vObject.getGlobalCustomerId(),vObject.getNaicsCode(),vObject.getCbOrgCodeAt(),
				vObject.getCbOrgCode(),vObject.getCbEconomicActCodeAt(),vObject.getCbEconomicActCode(),vObject.getCbDomicile(),vObject.getCbNationality(),
				vObject.getCbResidence(),vObject.getCbMajorPartyIndicator(),vObject.getCustomerIdTypeAt(),vObject.getCustomerIdType(),vObject.getIdDetails(),
				vObject.getPrimaryCid(),vObject.getParentCid(),vObject.getUltimateParent(),vObject.getCustomerHierarchy1(),vObject.getCustomerHierarchy2(),
				vObject.getCustomerHierarchy3(),vObject.getAccountOfficer(), vObject.getCustomerMask(),vObject.getCreditClassificationAt(),vObject.getCreditClassification(),
				vObject.getExternalRiskRatingAt(),vObject.getExternalRiskRating(),vObject.getObligorRiskRatingAt(),vObject.getObligorRiskRating(),
				vObject.getRelatedPartyAt(),vObject.getRelatedParty(),vObject.getCustomerTieringAt(),vObject.getCustomerTiering(),vObject.getSalesAcquisitionChannelAt(),
				vObject.getSalesAcquisitionChannel(),vObject.getMarketingCampaign(),vObject.getCrosssaleReferId(),vObject.getCustomerIndicator(),
				vObject.getNumOfAccounts(),vObject.getCustomerAttribute1(),vObject.getCustomerAttribute2(),vObject.getCustomerAttribute3(),vObject.getCustomerSexAT(),vObject.getCustomerSex(),
				vObject.getCommAddress1(),vObject.getCommAddress2(),vObject.getCommCityAt(),vObject.getCommCity(),vObject.getCommStateAt(),vObject.getCommState(),vObject.getCommPinCode(),vObject.getPhoneNumber(),
				vObject.getCustomerStatusNt(),vObject.getCustomerStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(),vObject.getInternalStatus(),vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerId()};
		return getJdbcTemplate().update(query,args);	
	}
	@Override
	protected int doUpdatePend(CustomersVb vObject){
		String query = "Update CUSTOMERS_PEND set CUSTOMER_OPEN_DATE = CONVERT(date, ?, 103), CUSTOMER_NAME = ?, CUSTOMER_ACRONYM = ?, " +
		"VISION_OUC = ?, VISION_SBU_AT = ?, VISION_SBU = ?, GLOBAL_CUSTOMER_ID = ?, NAICS_CODE = ?, CB_ORG_CODE_AT = ?," +
		"CB_ORG_CODE = ?, CB_ECONOMIC_ACT_CODE_AT = ?, CB_ECONOMIC_ACT_CODE = ?, CB_DOMICILE = ?, CB_NATIONALITY = ?," +
		"CB_RESIDENCE = ?, CB_MAJOR_PARTY_INDICATOR = ?, CUSTOMER_ID_TYPE_AT = ?, CUSTOMER_ID_TYPE = ?, ID_DETAILS = ?," +
		"PRIMARY_CID = ?, PARENT_CID = ?, ULTIMATE_PARENT = ?, CUSTOMER_HIERARCHY_1 = ?, CUSTOMER_HIERARCHY_2 = ?," +
		"CUSTOMER_HIERARCHY_3 = ?, ACCOUNT_OFFICER = ?, CUSTOMER_MASK = ?, CREDIT_CLASSIFICATION_AT = ?, CREDIT_CLASSIFICATION = ?," +
		"EXTERNAL_RISK_RATING_AT = ?, EXTERNAL_RISK_RATING = ?, OBLIGOR_RISK_RATING_AT = ?, OBLIGOR_RISK_RATING = ?," +
		"RELATED_PARTY_AT = ?, RELATED_PARTY = ?, CUSTOMER_TIERING_AT = ?, CUSTOMER_TIERING = ?, SALES_ACQUISITION_CHANNEL_AT = ?," +
		"SALES_ACQUISITION_CHANNEL = ?, MARKETING_CAMPAIGN = ?, CROSSSALE_REFER_ID = ?, CUSTOMER_INDICATOR = ?," +
		"NUM_OF_ACCOUNTS = ?, CUSTOMER_ATTRIBUTE_1 = ?, CUSTOMER_ATTRIBUTE_2 = ?, CUSTOMER_ATTRIBUTE_3 = ?, CUSTOMER_SEX_AT = ?, CUSTOMER_SEX = ?," +
		"COMM_ADDRESS_1 = ?, COMM_ADDRESS_2 = ?, COMM_CITY_AT = ?, COMM_CITY = ?, COMM_STATE_AT = ?, COMM_STATE = ?, COMM_PIN_CODE = ?, PHONE_NUMBER = ?," +
		"CUSTOMER_STATUS_NT = ?, CUSTOMER_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+
		" Where COUNTRY = ? AND LE_BOOK = ? AND CUSTOMER_ID = ? ";
		Object[] args = {vObject.getCustomerOpenDate(),vObject.getCustomerName(),vObject.getCustomerAcronym(),
				vObject.getVisionOuc(),vObject.getVisionSbuAt(),vObject.getVisionSbu(),vObject.getGlobalCustomerId(),vObject.getNaicsCode(),vObject.getCbOrgCodeAt(),
				vObject.getCbOrgCode(),vObject.getCbEconomicActCodeAt(),vObject.getCbEconomicActCode(),vObject.getCbDomicile(),vObject.getCbNationality(),
				vObject.getCbResidence(),vObject.getCbMajorPartyIndicator(),vObject.getCustomerIdTypeAt(),vObject.getCustomerIdType(),vObject.getIdDetails(),
				vObject.getPrimaryCid(),vObject.getParentCid(),vObject.getUltimateParent(),vObject.getCustomerHierarchy1(),vObject.getCustomerHierarchy2(),
				vObject.getCustomerHierarchy3(),vObject.getAccountOfficer(), vObject.getCustomerMask(),vObject.getCreditClassificationAt(),vObject.getCreditClassification(),
				vObject.getExternalRiskRatingAt(),vObject.getExternalRiskRating(),vObject.getObligorRiskRatingAt(),vObject.getObligorRiskRating(),
				vObject.getRelatedPartyAt(),vObject.getRelatedParty(),vObject.getCustomerTieringAt(),vObject.getCustomerTiering(),vObject.getSalesAcquisitionChannelAt(),
				vObject.getSalesAcquisitionChannel(),vObject.getMarketingCampaign(),vObject.getCrosssaleReferId(),vObject.getCustomerIndicator(),
				vObject.getNumOfAccounts(),vObject.getCustomerAttribute1(),vObject.getCustomerAttribute2(),vObject.getCustomerAttribute3(),vObject.getCustomerSexAT(),vObject.getCustomerSex(),
				vObject.getCommAddress1(),vObject.getCommAddress2(),vObject.getCommCityAt(),vObject.getCommCity(),vObject.getCommStateAt(),vObject.getCommState(),vObject.getCommPinCode(),vObject.getPhoneNumber(),
				vObject.getCustomerStatusNt(),vObject.getCustomerStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(),vObject.getInternalStatus(),vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(CustomersVb vObject){
		String query = "Delete From CUSTOMERS Where COUNTRY = ? AND LE_BOOK = ? AND CUSTOMER_ID = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(CustomersVb vObject){
		String query = "Delete From CUSTOMERS_PEND Where COUNTRY = ? AND LE_BOOK = ? AND CUSTOMER_ID = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(CustomersVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",CUSTOMER_ID:" + vObject.getCustomerId();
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
	protected String getAuditString(CustomersVb vObject){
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

			if(vObject.getCustomerId() != null && !vObject.getCustomerId().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerName() != null && !vObject.getCustomerName().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerName().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerAcronym() != null && !vObject.getCustomerAcronym().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerAcronym().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getVisionOuc() != null && !vObject.getVisionOuc().equalsIgnoreCase(""))
				strAudit.append(vObject.getVisionOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getVisionSbuAt());
			strAudit.append("!|#");
			if(vObject.getVisionSbu() != null && !vObject.getVisionSbu().equalsIgnoreCase(""))
				strAudit.append(vObject.getVisionSbu().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGlobalCustomerId() != null && !vObject.getGlobalCustomerId().equalsIgnoreCase(""))
				strAudit.append(vObject.getGlobalCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getNaicsCode());
			strAudit.append("!|#");
			strAudit.append(vObject.getCbOrgCodeAt());
			strAudit.append("!|#");
			if(vObject.getCbOrgCode() != null && !vObject.getCbOrgCode().equalsIgnoreCase(""))
				strAudit.append(vObject.getCbOrgCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCbEconomicActCodeAt());
			strAudit.append("!|#");
			if(vObject.getCbEconomicActCode() != null && !vObject.getCbEconomicActCode().equalsIgnoreCase(""))
				strAudit.append(vObject.getCbEconomicActCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCbDomicile() != null && !vObject.getCbDomicile().equalsIgnoreCase(""))
				strAudit.append(vObject.getCbDomicile().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCbNationality() != null && !vObject.getCbNationality().equalsIgnoreCase(""))
				strAudit.append(vObject.getCbNationality().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCbResidence() != null && !vObject.getCbResidence().equalsIgnoreCase(""))
				strAudit.append(vObject.getCbResidence().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCbMajorPartyIndicator() != null && !vObject.getCbMajorPartyIndicator().equalsIgnoreCase(""))
				strAudit.append(vObject.getCbMajorPartyIndicator().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCustomerIdTypeAt());
			strAudit.append("!|#");
			if(vObject.getCustomerIdType() != null && !vObject.getCustomerIdType().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerIdType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getIdDetails() != null && !vObject.getIdDetails().equalsIgnoreCase(""))
				strAudit.append(vObject.getIdDetails().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPrimaryCid() != null && !vObject.getPrimaryCid().equalsIgnoreCase(""))
				strAudit.append(vObject.getPrimaryCid().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getParentCid() != null && !vObject.getParentCid().equalsIgnoreCase(""))
				strAudit.append(vObject.getParentCid().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getUltimateParent() != null && !vObject.getUltimateParent().equalsIgnoreCase(""))
				strAudit.append(vObject.getUltimateParent().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerHierarchy1() != null && !vObject.getCustomerHierarchy1().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerHierarchy1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerHierarchy2() != null && !vObject.getCustomerHierarchy2().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerHierarchy2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerHierarchy3() != null && !vObject.getCustomerHierarchy3().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerHierarchy3().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountOfficer() != null && !vObject.getAccountOfficer().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountOfficer().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCreditClassificationAt());
			strAudit.append("!|#");
			if(vObject.getCreditClassification() != null && !vObject.getCreditClassification().equalsIgnoreCase(""))
				strAudit.append(vObject.getCreditClassification().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getExternalRiskRatingAt());
			strAudit.append("!|#");
			if(vObject.getExternalRiskRating() != null && !vObject.getExternalRiskRating().equalsIgnoreCase(""))
				strAudit.append(vObject.getExternalRiskRating().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getObligorRiskRatingAt());
			strAudit.append("!|#");
			if(vObject.getObligorRiskRating() != null && !vObject.getObligorRiskRating().equalsIgnoreCase(""))
				strAudit.append(vObject.getObligorRiskRating().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getRelatedPartyAt());
			strAudit.append("!|#");
			if(vObject.getRelatedParty() != null && !vObject.getRelatedParty().equalsIgnoreCase(""))
				strAudit.append(vObject.getRelatedParty().trim());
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
			
			strAudit.append(vObject.getCustomerIndicatorAt());
			strAudit.append("!|#");
			
			if(vObject.getCustomerIndicator() != null && !vObject.getCustomerIndicator().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerIndicator().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getNumOfAccounts());
			strAudit.append("!|#");
			if(vObject.getCustomerAttribute1() != null && !vObject.getCustomerAttribute1().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerAttribute1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerAttribute2() != null && !vObject.getCustomerAttribute2().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerAttribute2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerAttribute3() != null && !vObject.getCustomerAttribute3().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerAttribute3().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getCustomerOpenDate() != null && !vObject.getCustomerOpenDate().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerOpenDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getCustomerSex() != null && !vObject.getCustomerSex().equalsIgnoreCase(""))
				strAudit.append(vObject.getCustomerSex().trim());
			else
				strAudit.append("NULL");
			
			strAudit.append("!|#");
			if(vObject.getCommAddress1() != null && !vObject.getCommAddress1().equalsIgnoreCase(""))
				strAudit.append(vObject.getCommAddress1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getCommAddress2() != null && !vObject.getCommAddress2().equalsIgnoreCase(""))
				strAudit.append(vObject.getCommAddress2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getCommCityAt());
			strAudit.append("!|#");
			if(vObject.getCommCity() != null && !vObject.getCommCity().equalsIgnoreCase(""))
				strAudit.append(vObject.getCommCity().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getCommStateAt());
			strAudit.append("!|#");
			if(vObject.getCommState() != null && !vObject.getCommState().equalsIgnoreCase(""))
				strAudit.append(vObject.getCommState().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getCommPinCode() != null && !vObject.getCommPinCode().equalsIgnoreCase(""))
				strAudit.append(vObject.getCommPinCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getPhoneNumber() != null && !vObject.getPhoneNumber().equalsIgnoreCase(""))
				strAudit.append(vObject.getPhoneNumber().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getCustomerStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getCustomerStatus());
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
			if(vObject.getDateLastModified() != null && !vObject.getDateLastModified().equalsIgnoreCase("")){
				vObject.setDateLastModified(vObject.getDateLastModified().replaceAll("/", "-"));
				strAudit.append(vObject.getDateLastModified().trim());
			}else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
				strAudit.append(vObject.getDateCreation().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getCustomerMask());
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
		serviceName = "Customers";
		serviceDesc = CommonUtils.getResourceManger().getString("customers");
		tableName = "CUSTOMERS";
		childTableName = "CUSTOMERS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(CustomersVb customersVb){
		return getBuildModuleStatus(customersVb.getCountry(), customersVb.getLeBook());
	}
	public int validateAccountOfficer(CustomersVb vObDlyVb){
		int count = 0;
		final int intKeyFieldsCount = 3;
		String strQuery = new String("Select  count(1) From ACCOUNT_OFFICERS Where COUNTRY = ? AND LE_BOOK=? AND ACCOUNT_OFFICER =? AND AO_Status =0");
		Object objParams[] = new Object[intKeyFieldsCount];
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
	public int validateNAICS(CustomersVb vObDlyVb){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1) From NAICS_Codes Where NAICS_Code = ? AND NAICS_status =0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getNaicsCode();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateMAXIMOUC(CustomersVb vObDlyVb){
		
		int count = 0;
		final int intKeyFieldsCount = 3;
		String strQuery = new String("Select  count(1)  From OUC_CODES Where VISION_OUC = ? AND COUNTRY = ? AND LE_BOOK=? AND OUC_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getVisionOuc();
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
	public int validateGlobelCustomerId(CustomersVb vObDlyVb){
		
		int count = 0;
		final int intKeyFieldsCount = 3;
		String strQuery = new String("Select  count(1) From CUSTOMERS Where CUSTOMER_ID = ? AND COUNTRY = ? AND LE_BOOK=? AND CUSTOMER_STATUS = 0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getGlobalCustomerId();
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
	public int validateCBDomicile(String strCountry){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1) From Countries Where Country = ? and Country_Status =0 ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =strCountry;
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validatePrimaryCID(CustomersVb vObDlyVb){
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1)  From Customers Where CUSTOMER_ID = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getPrimaryCid();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateParentCID(CustomersVb vObDlyVb){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1)  From Customers Where CUSTOMER_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getParentCid();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateUltimateParent(CustomersVb vObDlyVb){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1)  From Customers Where CUSTOMER_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getUltimateParent();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateCustomerHierarchys(String vCustomerHierarchy){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1) From Customer_Attributes Where Customer_Attribute in (?) and Customer_Att_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = vCustomerHierarchy;
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateCustomerAttributes(String strCustomerAttribute){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1) From Customer_Attributes Where Customer_Attribute in(?) and Customer_Att_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =strCustomerAttribute;
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}

}

