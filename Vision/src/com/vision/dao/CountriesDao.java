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
import com.vision.vb.CountriesVb;

public class CountriesDao extends AbstractDao<CountriesVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CountriesVb countriesVb = new CountriesVb();
				countriesVb.setCountry(rs.getString("COUNTRY"));
				countriesVb.setCountryDescription(rs.getString("COUNTRY_DESCRIPTION"));
				countriesVb.setContinent(rs.getString("CONTINENT"));
				countriesVb.setContinentAt(rs.getInt("CONTINENT_AT"));
				countriesVb.setGeogConcentrationCodeNt(rs.getInt("GEOG_CONCENTRATION_CODE_NT"));
				countriesVb.setGeogConcentrationCode(rs.getInt("GEOG_CONCENTRATION_CODE"));
				countriesVb.setGeogSubConcentrationCodeNt(rs.getInt("GEOG_SUB_CONCENTRATION_CODE_NT"));
				countriesVb.setGeogSubConcentrationCode(rs.getInt("GEOG_SUB_CONCENTRATION_CODE"));
				countriesVb.setOecdCode(rs.getString("OECD_CODE"));
				countriesVb.setG7Country(rs.getString("G7_COUNTRY"));
				countriesVb.setG10Country(rs.getString("G10_COUNTRY"));
				countriesVb.setManagementRegionNt(rs.getInt("MANAGEMENT_REGION_NT"));
				countriesVb.setManagementRegion(rs.getInt("MANAGEMENT_REGION"));
				countriesVb.setIsoCountryCodeAt(rs.getInt("ISO_COUNTRY_CODE_AT"));
				countriesVb.setIsoCountryCode(rs.getString("ISO_COUNTRY_CODE"));
				countriesVb.setMarketingGroupAt(rs.getInt("MARKETING_GROUP_AT"));
				countriesVb.setMarketingGroup(rs.getString("MARKETING_GROUP"));
				countriesVb.setReportingGroupAt(rs.getInt("REPORTING_GROUP_AT"));
				countriesVb.setReportingGroup(rs.getString("REPORTING_GROUP"));
				countriesVb.setCountryAttribute1At(rs.getInt("COUNTRY_ATTRIBUTE_1_AT"));
				countriesVb.setCountryAttribute1(rs.getString("COUNTRY_ATTRIBUTE_1"));
				countriesVb.setCountryAttribute2At(rs.getInt("COUNTRY_ATTRIBUTE_2_AT"));
				countriesVb.setCountryAttribute2(rs.getString("COUNTRY_ATTRIBUTE_2"));
				countriesVb.setCountryStatusNt(rs.getInt("COUNTRY_STATUS_NT"));
				countriesVb.setCountryStatus(rs.getInt("COUNTRY_STATUS"));
				countriesVb.setDbStatus(rs.getInt("COUNTRY_STATUS"));
				countriesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				countriesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				countriesVb.setMaker(rs.getLong("MAKER"));
				countriesVb.setVerifier(rs.getLong("VERIFIER"));
				countriesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				countriesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				countriesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return countriesVb;
			}
		};
		return mapper;
	}
	
	public List<CountriesVb> getQueryPopupResults(CountriesVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.COUNTRY_DESCRIPTION, TAppr.CONTINENT,TAppr.CONTINENT_AT, TAppr.GEOG_CONCENTRATION_CODE_NT," +
				"TAppr.GEOG_CONCENTRATION_CODE, TAppr.GEOG_SUB_CONCENTRATION_CODE_NT," +
				"TAppr.GEOG_SUB_CONCENTRATION_CODE, TAppr.OECD_CODE," +
				"TAppr.G7_COUNTRY, TAppr.G10_COUNTRY, TAppr.MANAGEMENT_REGION_NT," +
				"TAppr.MANAGEMENT_REGION, TAppr.ISO_COUNTRY_CODE_AT," +
				"TAppr.ISO_COUNTRY_CODE, TAppr.MARKETING_GROUP_AT," +
				"TAppr.MARKETING_GROUP, TAppr.REPORTING_GROUP_AT," +
				"TAppr.REPORTING_GROUP, TAppr.COUNTRY_ATTRIBUTE_1_AT," +
				"TAppr.COUNTRY_ATTRIBUTE_1, TAppr.COUNTRY_ATTRIBUTE_2_AT," +
				"TAppr.COUNTRY_ATTRIBUTE_2, TAppr.COUNTRY_STATUS_NT," +
				"TAppr.COUNTRY_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From COUNTRIES TAppr  ");
			String strWhereNotExists = new String(" Not Exists (Select 'X' From COUNTRIES_PEND TPend" +
				" Where TPend.COUNTRY = TAppr.COUNTRY) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.COUNTRY_DESCRIPTION, TPend.CONTINENT,TPend.CONTINENT_AT,TPend.GEOG_CONCENTRATION_CODE_NT," +
				"TPend.GEOG_CONCENTRATION_CODE, TPend.GEOG_SUB_CONCENTRATION_CODE_NT," +
				"TPend.GEOG_SUB_CONCENTRATION_CODE, TPend.OECD_CODE," +
				"TPend.G7_COUNTRY, TPend.G10_COUNTRY, TPend.MANAGEMENT_REGION_NT," +
				"TPend.MANAGEMENT_REGION, TPend.ISO_COUNTRY_CODE_AT," +
				"TPend.ISO_COUNTRY_CODE, TPend.MARKETING_GROUP_AT," +
				"TPend.MARKETING_GROUP, TPend.REPORTING_GROUP_AT," +
				"TPend.REPORTING_GROUP, TPend.COUNTRY_ATTRIBUTE_1_AT," +
				"TPend.COUNTRY_ATTRIBUTE_1, TPend.COUNTRY_ATTRIBUTE_2_AT," +
				"TPend.COUNTRY_ATTRIBUTE_2, TPend.COUNTRY_STATUS_NT," +
				"TPend.COUNTRY_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From COUNTRIES_PEND TPend ");
		try
		{
			
			//check if the column [COUNTRY_STATUS] should be included in the query
			if (dObj.getCountryStatus() != -1){
				params.addElement(new Integer(dObj.getCountryStatus()));
				CommonUtils.addToQuery("TAppr.COUNTRY_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY_STATUS = ?", strBufPending);
			}

			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) LIKE ?", strBufPending);
			}

			//check if the column [COUNTRY_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountryDescription())){
				params.addElement("%" + dObj.getCountryDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY_DESCRIPTION) LIKE ?", strBufPending);
			}

			if(ValidationUtil.isValid(dObj.getContinent()) && !"-1".equalsIgnoreCase(dObj.getContinent())){
				params.addElement(dObj.getContinent());
				CommonUtils.addToQuery("TAppr.CONTINENT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONTINENT = ?", strBufPending);
			}
			//check if the column [GEOG_CONCENTRATION_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getGeogConcentrationCode()) && -1 != dObj.getGeogConcentrationCode())
			{
				params.addElement(new Integer(dObj.getGeogConcentrationCode()));
				CommonUtils.addToQuery("TAppr.GEOG_CONCENTRATION_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GEOG_CONCENTRATION_CODE = ?", strBufPending);
			}

			//check if the column [GEOG_SUB_CONCENTRATION_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getGeogSubConcentrationCode()) && -1 != dObj.getGeogSubConcentrationCode())
			{
				params.addElement(new Integer(dObj.getGeogSubConcentrationCode()));
				CommonUtils.addToQuery("TAppr.GEOG_SUB_CONCENTRATION_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GEOG_SUB_CONCENTRATION_CODE = ?", strBufPending);
			}

			//check if the column [OECD_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getOecdCode()) && !"-1".equalsIgnoreCase(dObj.getOecdCode()))
			{
				params.addElement(dObj.getOecdCode());
				CommonUtils.addToQuery("TAppr.OECD_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OECD_CODE = ?", strBufPending);
			}

			//check if the column [G7_COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getG7Country()) && !"-1".equalsIgnoreCase(dObj.getG7Country()))
			{
				params.addElement(dObj.getG7Country());
				CommonUtils.addToQuery("TAppr.G7_COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.G7_COUNTRY = ?", strBufPending);
			}

			//check if the column [G10_COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getG10Country()) && !"-1".equalsIgnoreCase(dObj.getG10Country()))
			{
				params.addElement(dObj.getG10Country());
				CommonUtils.addToQuery("TAppr.G10_COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.G10_COUNTRY = ?", strBufPending);
			}
			//check if the column [ISO_COUNTRY_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getIsoCountryCode()) && !"-1".equalsIgnoreCase(dObj.getIsoCountryCode()))
			{
				params.addElement(dObj.getIsoCountryCode());
				CommonUtils.addToQuery("TAppr.ISO_COUNTRY_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ISO_COUNTRY_CODE = ?", strBufPending);
			}

			//check if the column [MARKETING_GROUP] should be included in the query
			if (ValidationUtil.isValid(dObj.getMarketingGroup()) && !"-1".equalsIgnoreCase(dObj.getMarketingGroup()))
			{
				params.addElement(dObj.getMarketingGroup());
				CommonUtils.addToQuery("TAppr.MARKETING_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MARKETING_GROUP = ?", strBufPending);
			}

			//check if the column [REPORTING_GROUP] should be included in the query
			if (ValidationUtil.isValid(dObj.getReportingGroup()) && !"-1".equalsIgnoreCase(dObj.getReportingGroup()))
			{
				params.addElement(dObj.getReportingGroup());
				CommonUtils.addToQuery("TAppr.REPORTING_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REPORTING_GROUP = ?", strBufPending);
			}

			//check if the column [COUNTRY_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountryAttribute1()) && !"-1".equalsIgnoreCase(dObj.getCountryAttribute1()))
			{
				params.addElement(dObj.getCountryAttribute1());
				CommonUtils.addToQuery("TAppr.COUNTRY_ATTRIBUTE_1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY_ATTRIBUTE_1 = ?", strBufPending);
			}

			//check if the column [COUNTRY_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountryAttribute2()) && !"-1".equalsIgnoreCase(dObj.getCountryAttribute2()))
			{
				params.addElement(dObj.getCountryAttribute2());
				CommonUtils.addToQuery("TAppr.COUNTRY_ATTRIBUTE_2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY_ATTRIBUTE_2 = ?", strBufPending);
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
			String orderBy=" Order By COUNTRY ";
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
	public List<CountriesVb> getQueryResults(CountriesVb dObj, int intStatus){

		List<CountriesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
				"TAppr.COUNTRY_DESCRIPTION, TAppr.CONTINENT,TAppr.CONTINENT_AT,TAppr.GEOG_CONCENTRATION_CODE_NT," +
				"TAppr.GEOG_CONCENTRATION_CODE, TAppr.GEOG_SUB_CONCENTRATION_CODE_NT," +
				"TAppr.GEOG_SUB_CONCENTRATION_CODE, TAppr.OECD_CODE," +
				"TAppr.G7_COUNTRY, TAppr.G10_COUNTRY, TAppr.MANAGEMENT_REGION_NT," +
				"TAppr.MANAGEMENT_REGION, TAppr.ISO_COUNTRY_CODE_AT," +
				"TAppr.ISO_COUNTRY_CODE, TAppr.MARKETING_GROUP_AT," +
				"TAppr.MARKETING_GROUP, TAppr.REPORTING_GROUP_AT," +
				"TAppr.REPORTING_GROUP, TAppr.COUNTRY_ATTRIBUTE_1_AT," +
				"TAppr.COUNTRY_ATTRIBUTE_1, TAppr.COUNTRY_ATTRIBUTE_2_AT," +
				"TAppr.COUNTRY_ATTRIBUTE_2, TAppr.COUNTRY_STATUS_NT," +
				"TAppr.COUNTRY_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From COUNTRIES TAppr " + 
				"Where TAppr.COUNTRY = ?");
			String strQueryPend = new String("Select TPend.COUNTRY," +
				"TPend.COUNTRY_DESCRIPTION, TPend.CONTINENT,TPend.CONTINENT_AT,TPend.GEOG_CONCENTRATION_CODE_NT," +
				"TPend.GEOG_CONCENTRATION_CODE, TPend.GEOG_SUB_CONCENTRATION_CODE_NT," +
				"TPend.GEOG_SUB_CONCENTRATION_CODE, TPend.OECD_CODE," +
				"TPend.G7_COUNTRY, TPend.G10_COUNTRY, TPend.MANAGEMENT_REGION_NT," +
				"TPend.MANAGEMENT_REGION, TPend.ISO_COUNTRY_CODE_AT," +
				"TPend.ISO_COUNTRY_CODE, TPend.MARKETING_GROUP_AT," +
				"TPend.MARKETING_GROUP, TPend.REPORTING_GROUP_AT," +
				"TPend.REPORTING_GROUP, TPend.COUNTRY_ATTRIBUTE_1_AT," +
				"TPend.COUNTRY_ATTRIBUTE_1, TPend.COUNTRY_ATTRIBUTE_2_AT," +
				"TPend.COUNTRY_ATTRIBUTE_2, TPend.COUNTRY_STATUS_NT," +
				"TPend.COUNTRY_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From COUNTRIES_PEND TPend " + 
				"Where TPend.COUNTRY = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());//[COUNTRY]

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
	protected List<CountriesVb> selectApprovedRecord(CountriesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<CountriesVb> doSelectPendingRecord(CountriesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(CountriesVb records){return records.getCountryStatus();}
	@Override
	protected void setStatus(CountriesVb vObject,int status){vObject.setCountryStatus(status);}
	@Override
	protected int doInsertionAppr(CountriesVb vObject){
		String query = "Insert Into COUNTRIES ( COUNTRY, COUNTRY_DESCRIPTION,CONTINENT,CONTINENT_AT, GEOG_CONCENTRATION_CODE_NT,"+
			"GEOG_CONCENTRATION_CODE, GEOG_SUB_CONCENTRATION_CODE_NT, GEOG_SUB_CONCENTRATION_CODE,"+
			"OECD_CODE, G7_COUNTRY, G10_COUNTRY, MANAGEMENT_REGION_NT, MANAGEMENT_REGION, ISO_COUNTRY_CODE_AT,"+
			"ISO_COUNTRY_CODE, MARKETING_GROUP_AT, MARKETING_GROUP, REPORTING_GROUP_AT, REPORTING_GROUP,"+
			"COUNTRY_ATTRIBUTE_1_AT, COUNTRY_ATTRIBUTE_1, COUNTRY_ATTRIBUTE_2_AT, COUNTRY_ATTRIBUTE_2,"+
			"COUNTRY_STATUS_NT, COUNTRY_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER,"+
			"INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(), vObject.getCountryDescription(),vObject.getContinent(),vObject.getContinentAt(),vObject.getGeogConcentrationCodeNt(),
			vObject.getGeogConcentrationCode(),vObject.getGeogSubConcentrationCodeNt(),vObject.getGeogSubConcentrationCode(),
			vObject.getOecdCode(), vObject.getG7Country(), vObject.getG10Country(), vObject.getManagementRegionNt(), vObject.getManagementRegion(),
			vObject.getIsoCountryCodeAt(),vObject.getIsoCountryCode(),vObject.getMarketingGroupAt(),vObject.getMarketingGroup(),
			vObject.getReportingGroupAt(),vObject.getReportingGroup(),vObject.getCountryAttribute1At(),vObject.getCountryAttribute1(),
			vObject.getCountryAttribute2At(),vObject.getCountryAttribute2(), vObject.getCountryStatusNt(),vObject.getCountryStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(CountriesVb vObject){
		String query = "Insert Into COUNTRIES_PEND ( COUNTRY, COUNTRY_DESCRIPTION,CONTINENT,CONTINENT_AT, GEOG_CONCENTRATION_CODE_NT,"+
			"GEOG_CONCENTRATION_CODE, GEOG_SUB_CONCENTRATION_CODE_NT, GEOG_SUB_CONCENTRATION_CODE,"+
			"OECD_CODE, G7_COUNTRY, G10_COUNTRY, MANAGEMENT_REGION_NT, MANAGEMENT_REGION, ISO_COUNTRY_CODE_AT,"+
			"ISO_COUNTRY_CODE, MARKETING_GROUP_AT, MARKETING_GROUP, REPORTING_GROUP_AT, REPORTING_GROUP,"+
			"COUNTRY_ATTRIBUTE_1_AT, COUNTRY_ATTRIBUTE_1, COUNTRY_ATTRIBUTE_2_AT, COUNTRY_ATTRIBUTE_2,"+
			"COUNTRY_STATUS_NT, COUNTRY_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER,"+
			"INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(), vObject.getCountryDescription(),vObject.getContinent(),vObject.getContinentAt(),vObject.getGeogConcentrationCodeNt(),
			vObject.getGeogConcentrationCode(),vObject.getGeogSubConcentrationCodeNt(),vObject.getGeogSubConcentrationCode(),
			vObject.getOecdCode(), vObject.getG7Country(), vObject.getG10Country(), vObject.getManagementRegionNt(), vObject.getManagementRegion(),
			vObject.getIsoCountryCodeAt(),vObject.getIsoCountryCode(),vObject.getMarketingGroupAt(),vObject.getMarketingGroup(),
			vObject.getReportingGroupAt(),vObject.getReportingGroup(),vObject.getCountryAttribute1At(),vObject.getCountryAttribute1(),
			vObject.getCountryAttribute2At(),vObject.getCountryAttribute2(), vObject.getCountryStatusNt(),vObject.getCountryStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);	
	}
	@Override
	protected int doInsertionPendWithDc(CountriesVb vObject){
		String query = "Insert Into COUNTRIES_PEND ( COUNTRY, COUNTRY_DESCRIPTION,CONTINENT,CONTINENT_AT, GEOG_CONCENTRATION_CODE_NT,"+
			"GEOG_CONCENTRATION_CODE, GEOG_SUB_CONCENTRATION_CODE_NT, GEOG_SUB_CONCENTRATION_CODE,"+
			"OECD_CODE, G7_COUNTRY, G10_COUNTRY, MANAGEMENT_REGION_NT, MANAGEMENT_REGION, ISO_COUNTRY_CODE_AT,"+
			"ISO_COUNTRY_CODE, MARKETING_GROUP_AT, MARKETING_GROUP, REPORTING_GROUP_AT, REPORTING_GROUP,"+
			"COUNTRY_ATTRIBUTE_1_AT, COUNTRY_ATTRIBUTE_1, COUNTRY_ATTRIBUTE_2_AT, COUNTRY_ATTRIBUTE_2,"+
			"COUNTRY_STATUS_NT, COUNTRY_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER,"+
			"INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getCountry(), vObject.getCountryDescription(),vObject.getContinent(),vObject.getContinentAt(),vObject.getGeogConcentrationCodeNt(),
				vObject.getGeogConcentrationCode(),vObject.getGeogSubConcentrationCodeNt(),vObject.getGeogSubConcentrationCode(),
				vObject.getOecdCode(), vObject.getG7Country(), vObject.getG10Country(), vObject.getManagementRegionNt(), vObject.getManagementRegion(),
				vObject.getIsoCountryCodeAt(),vObject.getIsoCountryCode(),vObject.getMarketingGroupAt(),vObject.getMarketingGroup(),
				vObject.getReportingGroupAt(),vObject.getReportingGroup(),vObject.getCountryAttribute1At(),vObject.getCountryAttribute1(),
				vObject.getCountryAttribute2At(),vObject.getCountryAttribute2(), vObject.getCountryStatusNt(),vObject.getCountryStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(CountriesVb vObject){
		String query = "Update COUNTRIES Set COUNTRY_DESCRIPTION = ?, CONTINENT =? ,CONTINENT_AT =?, GEOG_CONCENTRATION_CODE_NT = ?,"+
			"GEOG_CONCENTRATION_CODE = ?, GEOG_SUB_CONCENTRATION_CODE_NT = ?, GEOG_SUB_CONCENTRATION_CODE = ?,"+
			"OECD_CODE = ?, G7_COUNTRY = ?, G10_COUNTRY = ?, MANAGEMENT_REGION_NT = ?, MANAGEMENT_REGION = ?,"+
			"ISO_COUNTRY_CODE_AT = ?, ISO_COUNTRY_CODE = ?, MARKETING_GROUP_AT = ?, MARKETING_GROUP = ?,"+
			"REPORTING_GROUP_AT = ?, REPORTING_GROUP = ?, COUNTRY_ATTRIBUTE_1_AT = ?, COUNTRY_ATTRIBUTE_1 = ?,"+
			"COUNTRY_ATTRIBUTE_2_AT = ?, COUNTRY_ATTRIBUTE_2 = ?, COUNTRY_STATUS_NT = ?, COUNTRY_STATUS = ?,"+
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?,"+
			"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ?";
		Object[] args = {vObject.getCountryDescription(),vObject.getContinent(),vObject.getContinentAt(),vObject.getGeogConcentrationCodeNt(),
			vObject.getGeogConcentrationCode(),vObject.getGeogSubConcentrationCodeNt(),vObject.getGeogSubConcentrationCode(),
			vObject.getOecdCode(), vObject.getG7Country(), vObject.getG10Country(), vObject.getManagementRegionNt(), vObject.getManagementRegion(),
			vObject.getIsoCountryCodeAt(),vObject.getIsoCountryCode(),vObject.getMarketingGroupAt(),vObject.getMarketingGroup(),
			vObject.getReportingGroupAt(),vObject.getReportingGroup(),vObject.getCountryAttribute1At(),vObject.getCountryAttribute1(),
			vObject.getCountryAttribute2At(),vObject.getCountryAttribute2(), vObject.getCountryStatusNt(),vObject.getCountryStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(CountriesVb vObject){
		String query = "Update COUNTRIES_PEND Set COUNTRY_DESCRIPTION = ?, CONTINENT =? ,CONTINENT_AT =?, GEOG_CONCENTRATION_CODE_NT = ?,"+
			"GEOG_CONCENTRATION_CODE = ?, GEOG_SUB_CONCENTRATION_CODE_NT = ?, GEOG_SUB_CONCENTRATION_CODE = ?,"+
			"OECD_CODE = ?, G7_COUNTRY = ?, G10_COUNTRY = ?, MANAGEMENT_REGION_NT = ?, MANAGEMENT_REGION = ?,"+
			"ISO_COUNTRY_CODE_AT = ?, ISO_COUNTRY_CODE = ?, MARKETING_GROUP_AT = ?, MARKETING_GROUP = ?,"+
			"REPORTING_GROUP_AT = ?, REPORTING_GROUP = ?, COUNTRY_ATTRIBUTE_1_AT = ?, COUNTRY_ATTRIBUTE_1 = ?,"+
			"COUNTRY_ATTRIBUTE_2_AT = ?, COUNTRY_ATTRIBUTE_2 = ?, COUNTRY_STATUS_NT = ?, COUNTRY_STATUS = ?,"+
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?,"+
			"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ?";
		Object[] args = {vObject.getCountryDescription(),vObject.getContinent(),vObject.getContinentAt(),vObject.getGeogConcentrationCodeNt(),
			vObject.getGeogConcentrationCode(),vObject.getGeogSubConcentrationCodeNt(),vObject.getGeogSubConcentrationCode(),
			vObject.getOecdCode(), vObject.getG7Country(), vObject.getG10Country(), vObject.getManagementRegionNt(), vObject.getManagementRegion(),
			vObject.getIsoCountryCodeAt(),vObject.getIsoCountryCode(),vObject.getMarketingGroupAt(),vObject.getMarketingGroup(),
			vObject.getReportingGroupAt(),vObject.getReportingGroup(),vObject.getCountryAttribute1At(),vObject.getCountryAttribute1(),
			vObject.getCountryAttribute2At(),vObject.getCountryAttribute2(), vObject.getCountryStatusNt(),vObject.getCountryStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(CountriesVb vObject){
		String query = "Delete From COUNTRIES Where COUNTRY = ?";
		Object[] args = {vObject.getCountry()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(CountriesVb vObject){
		String query = "Delete From COUNTRIES_PEND Where COUNTRY = ?";
		Object[] args = {vObject.getCountry()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(CountriesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
			// Return back the error message string
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(CountriesVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getCountry() != null && !vObject.getCountry().equalsIgnoreCase(""))
			strAudit.append(vObject.getCountry().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getCountryDescription() != null && !vObject.getCountryDescription().equalsIgnoreCase(""))
			strAudit.append(vObject.getCountryDescription().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getGeogConcentrationCodeNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getGeogConcentrationCode());
		strAudit.append("!|#");
		strAudit.append(vObject.getGeogSubConcentrationCodeNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getGeogSubConcentrationCode());
		strAudit.append("!|#");
		if(vObject.getOecdCode() != null && !vObject.getOecdCode().equalsIgnoreCase(""))
			strAudit.append(vObject.getOecdCode().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getG7Country() != null && !vObject.getG7Country().equalsIgnoreCase(""))
			strAudit.append(vObject.getG7Country().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getG10Country() != null && !vObject.getG10Country().equalsIgnoreCase(""))
			strAudit.append(vObject.getG10Country().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getManagementRegionNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getManagementRegion());
		strAudit.append("!|#");
		strAudit.append(vObject.getIsoCountryCodeAt());
		strAudit.append("!|#");
		if(vObject.getIsoCountryCode() != null && !vObject.getIsoCountryCode().equalsIgnoreCase(""))
			strAudit.append(vObject.getIsoCountryCode().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getMarketingGroupAt());
		strAudit.append("!|#");
		if(vObject.getMarketingGroup() != null && !vObject.getMarketingGroup().equalsIgnoreCase(""))
			strAudit.append(vObject.getMarketingGroup().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getReportingGroupAt());
		strAudit.append("!|#");
		if(vObject.getReportingGroup() != null && !vObject.getReportingGroup().equalsIgnoreCase(""))
			strAudit.append(vObject.getReportingGroup().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCountryAttribute1At());
		strAudit.append("!|#");
		if(vObject.getCountryAttribute1() != null && !vObject.getCountryAttribute1().equalsIgnoreCase(""))
			strAudit.append(vObject.getCountryAttribute1().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCountryAttribute2At());
		strAudit.append("!|#");
		if(vObject.getCountryAttribute2() != null && !vObject.getCountryAttribute2().equalsIgnoreCase(""))
			strAudit.append(vObject.getCountryAttribute2().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCountryStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getCountryStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator() == -1)
		{
			vObject.setRecordIndicator(0);
		}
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
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "Countries";
		serviceDesc = CommonUtils.getResourceManger().getString("countries");
		tableName = "COUNTRIES";
		childTableName = "COUNTRIES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}