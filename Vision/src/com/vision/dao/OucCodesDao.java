package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.OucAttributeLevelsVb;
import com.vision.vb.OucCodesVb;
import com.vision.vb.OucAttributesVb;
import com.vision.vb.OucLevelVb;

public class OucCodesDao extends AbstractDao<OucCodesVb> {
	private OucAttributesDao oucAttributesDao;
	private OucLevel01Dao oucLevel01Dao;
	private OucLevel02Dao oucLevel02Dao;
	private OucLevel03Dao oucLevel03Dao;
	private OucLevel04Dao oucLevel04Dao;
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				OucCodesVb oucCodesVb = new OucCodesVb();
				oucCodesVb.setVisionOuc(rs.getString("VISION_OUC"));
				oucCodesVb.setOucShortDesc(rs.getString("OUC_SHORT_DESC"));
				oucCodesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				oucCodesVb.setMaker(rs.getLong("MAKER"));
				return oucCodesVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperLevels(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				OucCodesVb dObj = new OucCodesVb();
					dObj.setOucLevel01(rst.getString("OUC_LEVEL_01").trim());
					dObj.setOucLevel1Desc(rst.getString("level1Desc").trim());
					dObj.setOucLevel02(rst.getString("OUC_LEVEL_02").trim());
					dObj.setOucLevel03(rst.getString("OUC_LEVEL_03").trim());
					dObj.setOucLevel04(rst.getString("OUC_LEVEL_04").trim());
					dObj.setOucLevel05(rst.getString("OUC_LEVEL_05").trim());
					dObj.setOucLevel2Desc(rst.getString("level2Desc").trim());
					dObj.setOucLevel3Desc(rst.getString("level3Desc").trim());
					dObj.setOucLevel4Desc(rst.getString("level4Desc").trim());
					dObj.setOucLevel5Desc(rst.getString("level5Desc").trim());
				return dObj;
			}
		};
		return mapper;
	}	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				OucCodesVb oucCodesVb = new OucCodesVb();
				oucCodesVb.setLegalVehicle(rs.getString("LEGAL_VEHICLE"));
				oucCodesVb.setVisionOuc(rs.getString("VISION_OUC"));
				oucCodesVb.setOucShortDesc(rs.getString("OUC_SHORT_DESC"));
				oucCodesVb.setOucDescription(rs.getString("OUC_DESCRIPTION"));
				oucCodesVb.setRegionProvince(rs.getString("REGION_PROVINCE"));
				oucCodesVb.setRegulatoryVehicle(rs.getString("REGULATORY_VEHICLE"));
				oucCodesVb.setOucTypeNt(rs.getInt("OUC_TYPE_NT"));
				oucCodesVb.setOucType(rs.getInt("OUC_TYPE"));
				if(rs.getString("OUC_PRODUCT")!=null){
					oucCodesVb.setOucProduct(rs.getString("OUC_PRODUCT"));
					oucCodesVb.setOucProductDesc(rs.getString("OucProduct_Desc"));
				}else{
					oucCodesVb.setOucProduct("");
					oucCodesVb.setOucProductDesc("");
				}
				oucCodesVb.setCustomerSegment(rs.getString("CUSTOMER_SEGMENT"));
				oucCodesVb.setMisCountry(rs.getString("MIS_COUNTRY"));
				oucCodesVb.setMisLebook(rs.getString("MIS_LE_BOOK"));
				oucCodesVb.setOucLevel01(rs.getString("OUC_LEVEL_01"));
				oucCodesVb.setOucAttribute01(rs.getString("OUC_ATTRIBUTE_01"));
				oucCodesVb.setOucAttribute02(rs.getString("OUC_ATTRIBUTE_02"));
				oucCodesVb.setOucAttribute03(rs.getString("OUC_ATTRIBUTE_03"));
				oucCodesVb.setOucAttribute04(rs.getString("OUC_ATTRIBUTE_04"));
				oucCodesVb.setOucAttribute05(rs.getString("OUC_ATTRIBUTE_05"));
				oucCodesVb.setConfidentiality(rs.getString("CONFIDENTIALITY"));
				oucCodesVb.setDropContractId(rs.getString("DROP_CONTRACT_ID"));
				if(rs.getString("GROUP_CUSTOMER_ID")!=null){
					oucCodesVb.setGroupCustomerId(rs.getString("GROUP_CUSTOMER_ID"));
					oucCodesVb.setGroupCustomerIdDesc(rs.getString("GroupCustomerId_Desc"));
				}else{
					oucCodesVb.setGroupCustomerId("");
					oucCodesVb.setGroupCustomerIdDesc("");
				}
				oucCodesVb.setCountry(rs.getString("COUNTRY"));
				oucCodesVb.setLeBook(rs.getString("LE_BOOK"));
				if(rs.getString("PRIMARY_ID")!=null){
					oucCodesVb.setPrimaryId(rs.getString("PRIMARY_ID"));	
				}else{
					oucCodesVb.setPrimaryId("");
				}
				oucCodesVb.setBusinessGroup(rs.getString("BUSINESS_GROUP"));
				oucCodesVb.setOucStatusNt(rs.getInt("OUC_STATUS_NT"));
				oucCodesVb.setOucStatus(rs.getInt("OUC_STATUS"));
				oucCodesVb.setDbStatus(rs.getInt("OUC_STATUS"));
				oucCodesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				oucCodesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				oucCodesVb.setMaker(rs.getInt("MAKER"));
				oucCodesVb.setVerifier(rs.getInt("VERIFIER"));
				oucCodesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				oucCodesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				oucCodesVb.setDateCreation(rs.getString("DATE_CREATION"));
				oucCodesVb.setLegalVehicleDesc(rs.getString("LEGALVEHICLE_DESC"));
				oucCodesVb.setRegulatoryVehicleDesc(rs.getString("regularotyVehicle_Desc"));
				oucCodesVb.setMisCountryDesc(rs.getString("Country_Desc"));
				oucCodesVb.setMisLebookDesc(rs.getString("LeBook_Desc"));
				oucCodesVb.setBusinessGroupDesc(rs.getString("BusinessGroup_Desc"));
				oucCodesVb.setOucLevel01(rs.getString("OUC_LEVEL_01"));
				oucCodesVb.setRegionProvinceDesc(rs.getString("RegionProvince_Desc"));
				oucCodesVb.setCustomerSegmentDesc(rs.getString("CustomerSegment_Desc"));
				oucCodesVb.setOucAttribute01Desc(rs.getString("Attribute1_Desc"));
				oucCodesVb.setOucAttribute02Desc(rs.getString("Attribute2_Desc"));
				oucCodesVb.setOucAttribute03Desc(rs.getString("Attribute3_Desc"));
				oucCodesVb.setOucAttribute04Desc(rs.getString("Attribute4_Desc"));
				oucCodesVb.setOucAttribute05Desc(rs.getString("Attribute5_Desc"));
				return oucCodesVb;
			}
		};
		return mapper;
	}

	public List<OucCodesVb> getQueryPopupResults(OucCodesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.VISION_OUC, TAppr.OUC_SHORT_DESC, TAppr.RECORD_INDICATOR,TAppr.MAKER" + 
			" From OUC_CODES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From OUC_CODES_PEND TPend Where " + 
			"TAppr.VISION_OUC = TPend.VISION_OUC)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.VISION_OUC, TPend.OUC_SHORT_DESC, TPend.RECORD_INDICATOR,TPend.MAKER" + 
			" From OUC_CODES_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getLegalVehicle()))
			{
				params.addElement("%" + dObj.getLegalVehicle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LEGAL_VEHICLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEGAL_VEHICLE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement("%" + dObj.getVisionOuc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.VISION_OUC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VISION_OUC) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucShortDesc()))
			{
				params.addElement("%" + dObj.getOucShortDesc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_SHORT_DESC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_SHORT_DESC) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucDescription()))
			{
				params.addElement("%" + dObj.getOucDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRegionProvince()))
			{
				params.addElement("%" + dObj.getRegionProvince().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REGION_PROVINCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REGION_PROVINCE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRegulatoryVehicle()))
			{
				params.addElement("%" + dObj.getRegulatoryVehicle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REGULATORY_VEHICLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REGULATORY_VEHICLE) like ?", strBufPending);
			}
			if (dObj.getOucType()!=-1)
			{
				params.addElement(dObj.getOucType());
				CommonUtils.addToQuery("TAppr.OUC_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucProduct()))
			{
				params.addElement("%" + dObj.getOucProduct().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_PRODUCT) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_PRODUCT) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCustomerSegment()))
			{
				params.addElement("%" + dObj.getCustomerSegment().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_SEGMENT) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CUSTOMER_SEGMENT) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMisCountry()))
			{
				params.addElement(dObj.getMisCountry().toUpperCase());
				CommonUtils.addToQuery("TAppr.MIS_COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MIS_COUNTRY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMisLebook()))
			{
				params.addElement(dObj.getMisLebook());
				CommonUtils.addToQuery("TAppr.MIS_LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MIS_LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucLevel01()))
			{
				params.addElement("%" + dObj.getOucLevel01().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_LEVEL_01) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_LEVEL_01) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttribute01()))
			{
				params.addElement("%" + dObj.getOucAttribute01().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATTRIBUTE_01) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATTRIBUTE_01) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttribute02()))
			{
				params.addElement("%" + dObj.getOucAttribute02().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATTRIBUTE_02) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATTRIBUTE_02) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttribute03()))
			{
				params.addElement("%" + dObj.getOucAttribute03().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATTRIBUTE_03) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATTRIBUTE_03) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttribute04()))
			{
				params.addElement("%" + dObj.getOucAttribute04().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATTRIBUTE_04) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATTRIBUTE_04) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttribute05()))
			{
				params.addElement("%" + dObj.getOucAttribute05().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATTRIBUTE_05) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATTRIBUTE_05) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConfidentiality()) && !"-1".equalsIgnoreCase(dObj.getConfidentiality()))
			{
				params.addElement(dObj.getConfidentiality());
				CommonUtils.addToQuery("TAppr.CONFIDENTIALITY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONFIDENTIALITY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDropContractId()) && !"-1".equalsIgnoreCase(dObj.getDropContractId()))
			{
				params.addElement(dObj.getDropContractId());
				CommonUtils.addToQuery("TAppr.DROP_CONTRACT_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DROP_CONTRACT_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGroupCustomerId()))
			{
				params.addElement("%" + dObj.getGroupCustomerId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.GROUP_CUSTOMER_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GROUP_CUSTOMER_ID) like ?", strBufPending);
			}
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
			if (ValidationUtil.isValid(dObj.getPrimaryId()))
			{
				params.addElement("%" + dObj.getPrimaryId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRIMARY_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRIMARY_ID) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBusinessGroup()))
			{
				params.addElement("%" + dObj.getBusinessGroup().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.BUSINESS_GROUP) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BUSINESS_GROUP) like ?", strBufPending);
			}
			if (dObj.getOucStatus() != -1)
			{
				params.addElement(dObj.getOucStatus());
				CommonUtils.addToQuery("TAppr.OUC_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_STATUS = ?", strBufPending);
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

		String orderBy = " Order By VISION_OUC, OUC_SHORT_DESC";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<OucCodesVb> getQueryResults(OucCodesVb dObj, int intStatus){
		setServiceDefaults();
		List<OucCodesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String whereCondition = " AND Not Exists (Select 'X' From OUC_ATTRIBUTES_PEND Attr Where Attr.OUC_ATTRIBUTE = ";
		String selctPend = " select ouc_att_description from ouc_attributes_pend where ouc_attribute = ";
		String selctApp = " select ouc_att_description from ouc_attributes where ouc_attribute = ";
		String whereConditionNot = "";
		String strQueryAppr = new String("Select TAppr.LEGAL_VEHICLE,(select lv_description from legal_vehicles where legal_vehicle = TAppr.LEGAL_VEHICLE) as LegalVehicle_Desc," +
			"TAppr.VISION_OUC, TAppr.OUC_SHORT_DESC, TAppr.OUC_DESCRIPTION," +
			"TAppr.REGION_PROVINCE,("+(dObj.isVerificationRequired()? selctPend+" TAppr.REGION_PROVINCE UNION ":"")+"select ouc_att_description from ouc_attributes where ouc_attribute = TAppr.REGION_PROVINCE) as RegionProvince_Desc, TAppr.REGULATORY_VEHICLE,(select lv_description from legal_vehicles where legal_vehicle = TAppr.REGULATORY_VEHICLE) as regularotyVehicle_Desc," +
			"TAppr.OUC_TYPE_NT, TAppr.OUC_TYPE, TAppr.OUC_PRODUCT,("+(dObj.isVerificationRequired()?"select product_description from product_codes_pend where product = TAppr.OUC_PRODUCT union ":"")+" select product_description from product_codes where product = TAppr.OUC_PRODUCT ) as OucProduct_Desc," +
			"TAppr.CUSTOMER_SEGMENT,("+(dObj.isVerificationRequired()? selctPend+" TAppr.CUSTOMER_SEGMENT UNION ":"")+selctApp+" TAppr.CUSTOMER_SEGMENT "+(dObj.isVerificationRequired()? whereCondition+" TAppr.CUSTOMER_SEGMENT ) ":"")+whereConditionNot+" ) as CustomerSegment_Desc, TAppr.MIS_COUNTRY,(select leb_description from le_book where country = TAppr.MIS_COUNTRY and le_book = TAppr.MIS_LE_BOOK) as Country_Desc, TAppr.MIS_LE_BOOK, (select leb_description from le_book where country = TAppr.Mis_country and le_book = TAppr.MIS_LE_BOOK) as LeBook_Desc, TAppr.OUC_LEVEL_01," +
			"TAppr.OUC_ATTRIBUTE_01,("+(dObj.isVerificationRequired()? selctPend+" TAppr.OUC_ATTRIBUTE_01 UNION ":"")+selctApp+" TAppr.OUC_ATTRIBUTE_01 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.OUC_ATTRIBUTE_01 ) ":"")+whereConditionNot+" ) as Attribute1_Desc, TAppr.OUC_ATTRIBUTE_02, ("+(dObj.isVerificationRequired()? selctPend+" TAppr.OUC_ATTRIBUTE_02 UNION ":"")+selctApp+" TAppr.OUC_ATTRIBUTE_02 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.OUC_ATTRIBUTE_02 ) ":"")+whereConditionNot+" ) as Attribute2_Desc," +
			"TAppr.OUC_ATTRIBUTE_03,("+(dObj.isVerificationRequired()? selctPend+" TAppr.OUC_ATTRIBUTE_03 UNION ":"")+selctApp+" TAppr.OUC_ATTRIBUTE_03 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.OUC_ATTRIBUTE_03 ) ":"")+whereConditionNot+" )  as Attribute3_Desc, TAppr.OUC_ATTRIBUTE_04,("+(dObj.isVerificationRequired()? selctPend+" TAppr.OUC_ATTRIBUTE_04 UNION ":"")+selctApp+" TAppr.OUC_ATTRIBUTE_04 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.OUC_ATTRIBUTE_04 ) ":"")+whereConditionNot+" ) as Attribute4_Desc," +
			"TAppr.OUC_ATTRIBUTE_05,("+(dObj.isVerificationRequired()? selctPend+" TAppr.OUC_ATTRIBUTE_05 UNION ":"")+selctApp+" TAppr.OUC_ATTRIBUTE_05 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.OUC_ATTRIBUTE_05 ) ":"")+whereConditionNot+" )  as Attribute5_Desc, TAppr.CONFIDENTIALITY," +
			"TAppr.DROP_CONTRACT_ID, TAppr.Group_Customer_ID, (select customer_name from customers where customer_id = TAppr.Group_Customer_ID and COUNTRY= TAppr.COUNTRY AND LE_BOOK=TAppr.LE_BOOK) as GroupCustomerId_Desc, TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.PRIMARY_ID, TAppr.BUSINESS_GROUP, ("+(dObj.isVerificationRequired()? selctPend+" TAppr.BUSINESS_GROUP UNION ":"")+selctApp+" TAppr.BUSINESS_GROUP "+(dObj.isVerificationRequired()? whereCondition+" TAppr.BUSINESS_GROUP ) ":"")+whereConditionNot+" )  as BusinessGroup_Desc," +
			"TAppr.OUC_STATUS_NT, TAppr.OUC_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From OUC_CODES TAppr " +
			" Where TAppr.VISION_OUC = ? ");


		String strQueryPend = new String("Select TPend.LEGAL_VEHICLE,(select lv_description from legal_vehicles where legal_vehicle = TPend.LEGAL_VEHICLE) as LegalVehicle_Desc," +
				"TPend.VISION_OUC, TPend.OUC_SHORT_DESC, TPend.OUC_DESCRIPTION," +
				"TPend.REGION_PROVINCE,("+(dObj.isVerificationRequired()? selctPend+" TPend.REGION_PROVINCE union ":"")+selctApp+" TPend.REGION_PROVINCE "+whereCondition+" TPend.REGION_PROVINCE) ) as RegionProvince_Desc, TPend.REGULATORY_VEHICLE,(select lv_description from legal_vehicles where legal_vehicle = TPend.REGULATORY_VEHICLE) as regularotyVehicle_Desc," +
				"TPend.OUC_TYPE_NT, TPend.OUC_TYPE, TPend.OUC_PRODUCT,(select product_description from product_codes where product = TPend.OUC_PRODUCT) as OucProduct_Desc," +
				"TPend.CUSTOMER_SEGMENT,("+(dObj.isVerificationRequired()? selctPend+" TPend.CUSTOMER_SEGMENT UNION ":"")+selctApp+" TPend.CUSTOMER_SEGMENT "+(dObj.isVerificationRequired()? whereCondition+" TPend.CUSTOMER_SEGMENT ) ":"")+whereConditionNot+" ) as CustomerSegment_Desc, TPend.MIS_COUNTRY,(select leb_description from le_book where country = TPend.MIS_COUNTRY and le_book = TPend.MIS_LE_BOOK) as Country_Desc, TPend.MIS_LE_BOOK, (select leb_description from le_book where country = TPend.Mis_country and le_book = TPend.le_book) as LeBook_Desc, TPend.OUC_LEVEL_01," +
				"TPend.OUC_ATTRIBUTE_01,("+(dObj.isVerificationRequired()? selctPend+" TPend.OUC_ATTRIBUTE_01 UNION ":"")+selctApp+" TPend.OUC_ATTRIBUTE_01 "+(dObj.isVerificationRequired()? whereCondition+" TPend.OUC_ATTRIBUTE_01 ) ":"")+whereConditionNot+" ) as Attribute1_Desc, TPend.OUC_ATTRIBUTE_02, ("+(dObj.isVerificationRequired()? selctPend+" TPend.OUC_ATTRIBUTE_02 UNION ":"")+selctApp+" TPend.OUC_ATTRIBUTE_02 "+(dObj.isVerificationRequired()? whereCondition+" TPend.OUC_ATTRIBUTE_02 ) ":"")+whereConditionNot+" ) as Attribute2_Desc," +
				"TPend.OUC_ATTRIBUTE_03,("+(dObj.isVerificationRequired()? selctPend+" TPend.OUC_ATTRIBUTE_03 UNION ":"")+selctApp+" TPend.OUC_ATTRIBUTE_03 "+(dObj.isVerificationRequired()? whereCondition+" TPend.OUC_ATTRIBUTE_03 ) ":"")+whereConditionNot+" )  as Attribute3_Desc, TPend.OUC_ATTRIBUTE_04,("+(dObj.isVerificationRequired()? selctPend+" TPend.OUC_ATTRIBUTE_04 UNION ":"")+selctApp+" TPend.OUC_ATTRIBUTE_04 "+(dObj.isVerificationRequired()? whereCondition+" TPend.OUC_ATTRIBUTE_04 ) ":"")+whereConditionNot+" ) as Attribute4_Desc," +
				"TPend.OUC_ATTRIBUTE_05,("+(dObj.isVerificationRequired()? selctPend+" TPend.OUC_ATTRIBUTE_05 UNION ":"")+selctApp+" TPend.OUC_ATTRIBUTE_05 "+(dObj.isVerificationRequired()? whereCondition+" TPend.OUC_ATTRIBUTE_05 ) ":"")+whereConditionNot+" )  as Attribute5_Desc, TPend.CONFIDENTIALITY," +
				"TPend.DROP_CONTRACT_ID, TPend.Group_Customer_ID, (select customer_name from customers where customer_id = TPend.Group_Customer_ID  and COUNTRY= TPend.COUNTRY AND LE_BOOK=TPend.LE_BOOK)" +
			    " as GroupCustomerId_Desc, TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.PRIMARY_ID, TPend.BUSINESS_GROUP, ("+(dObj.isVerificationRequired()? selctPend+" TPend.BUSINESS_GROUP union ":"")+selctApp+" TPend.BUSINESS_GROUP "+(dObj.isVerificationRequired()? whereCondition+" TPend.BUSINESS_GROUP ) ":"")+whereConditionNot+" ) as BusinessGroup_Desc," +
				"TPend.OUC_STATUS_NT, TPend.OUC_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From OUC_CODES_PEND TPend" +
				" Where TPend.VISION_OUC = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getVisionOuc());	//[VISION_OUC]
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
	public List<OucCodesVb> getQuertyLevels(OucCodesVb dObj, int intStatus)
	{
		List<OucCodesVb> collTemp = null;
		final int intKeyFieldsCount =2;
		String whereCondition = " AND Not Exists (Select 'X' From OUC_ATTRIBUTES_PEND Attr Where Attr.OUC_ATTRIBUTE = ";
		String selctPend = " select ouc_att_description from ouc_attributes_pend where ouc_attribute = ";
		String selctApp = " select ouc_att_description from ouc_attributes where ouc_attribute = ";
		String whereConditionNot = "";

		String strQueryAppr = new String("Select TAppr.LEGAL_VEHICLE, TAppr.VISION_OUC, TAppr.OUC_SHORT_DESC, TAppr.OUC_DESCRIPTION, TAppr.REGION_PROVINCE, TAppr.REGULATORY_VEHICLE, TAppr.OUC_TYPE_NT, TAppr.OUC_TYPE," +
			"TAppr.OUC_PRODUCT, TAppr.CUSTOMER_SEGMENT, TAppr.MIS_COUNTRY, TAppr.MIS_LE_BOOK , l1.OUC_LEVEL_01, TAppr.OUC_ATTRIBUTE_01, TAppr.OUC_ATTRIBUTE_02, TAppr.OUC_ATTRIBUTE_03, TAppr.OUC_ATTRIBUTE_04,TAppr.OUC_ATTRIBUTE_05," +
			"TAppr.CONFIDENTIALITY, TAppr.DROP_CONTRACT_ID, TAppr.Group_Customer_ID,TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.PRIMARY_ID, TAppr.BUSINESS_GROUP, OucA.ouc_Att_Description as level1Desc," +
			"l1.ouc_level_02,("+(dObj.isVerificationRequired()? selctPend+"l1.OUC_level_02 UNION ":"")+"select ouc_Att_Description from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l1.OUC_level_02 "+whereCondition+" l1.OUC_level_02) ) as level2Desc, " +
			"l2.OUC_level_03,("+(dObj.isVerificationRequired()?selctPend+"l2.OUC_level_03 UNION ":"")+" select ouc_att_description from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l2.OUC_level_03 "+whereCondition+" l2.OUC_level_03) ) as level3Desc, " +
			"l3.OUC_level_04,("+(dObj.isVerificationRequired()?selctPend+"l3.OUC_level_04 UNION ":"")+" select ouc_att_description from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l3.OUC_level_04 "+whereCondition+" l3.OUC_level_04) ) as level4Desc, " +
		    "l4.OUC_level_05,("+(dObj.isVerificationRequired()?selctPend+"l4.OUC_level_05 UNION ":"")+" select ouc_att_description from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l4.OUC_level_05 "+whereCondition+" l4.OUC_level_05) ) as level5Desc  "+
			", TAppr.OUC_STATUS_NT, TAppr.OUC_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
		    " From OUC_CODES TAppr " +
			", OUC_level_01 l1 Join OUC_level_02 l2 on l1.OUC_LEVEL_02 =  l2.OUC_LEVEL_02 " +
			"  Join OUC_level_03 l3 on l2.OUC_LEVEL_03 =  l3.OUC_LEVEL_03 " +
			"  Join OUC_level_04 l4 on l3.OUC_LEVEL_04 =  l4.OUC_LEVEL_04 " +
			"  join  OUC_attributes OucA on l1.OUC_LEVEL_01 = OucA.OUC_ATTRIBUTE  " + 
			"  Where l1.OUC_LEVEL_01 = ? and TAppr.VISION_OUC = ? ");

		String strQueryPend = new String("Select TPend.LEGAL_VEHICLE, TPend.VISION_OUC, TPend.OUC_SHORT_DESC, TPend.OUC_DESCRIPTION, TPend.REGION_PROVINCE, TPend.REGULATORY_VEHICLE, TPend.OUC_TYPE_NT, TPend.OUC_TYPE," +
			"TPend.OUC_PRODUCT, TPend.CUSTOMER_SEGMENT, TPend.MIS_COUNTRY, TPend.MIS_LE_BOOK , l1.OUC_LEVEL_01, TPend.OUC_ATTRIBUTE_01, TPend.OUC_ATTRIBUTE_02, TPend.OUC_ATTRIBUTE_03, TPend.OUC_ATTRIBUTE_04,TPend.OUC_ATTRIBUTE_05," +
			"TPend.CONFIDENTIALITY, TPend.DROP_CONTRACT_ID, TPend.Group_Customer_ID,TPend.COUNTRY, TPend.LE_BOOK, TPend.PRIMARY_ID, TPend.BUSINESS_GROUP, OucA.ouc_Att_Description as level1Desc," +
				"l1.ouc_level_02,("+(dObj.isVerificationRequired()?"select ouc_Att_Description from OUC_ATTRIBUTES_pend where  OUC_ATTRIBUTE=l1.OUC_level_02 union":"")+" select ouc_Att_Description from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l1.OUC_level_02 "+whereCondition+" l1.OUC_level_02) ) as level2Desc, " +
				"l2.OUC_level_03,("+(dObj.isVerificationRequired()?" select ouc_att_description from OUC_ATTRIBUTES_pend where  OUC_ATTRIBUTE=l2.OUC_level_03 union ":"")+" select ouc_att_description from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l2.OUC_level_03 "+whereCondition+" l2.OUC_level_03) ) as level3Desc, " +
				"l3.OUC_level_04,("+(dObj.isVerificationRequired()?" select ouc_att_description from OUC_ATTRIBUTES_pend where  OUC_ATTRIBUTE=l3.OUC_level_04 union":"")+" select ouc_att_description from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l3.OUC_level_04 "+whereCondition+" l3.OUC_level_04) ) as level4Desc, " +
				"l4.OUC_level_05,("+(dObj.isVerificationRequired()?" select ouc_att_description from OUC_ATTRIBUTES_pend where  OUC_ATTRIBUTE=l4.OUC_level_05 union ":"")+" select ouc_att_description from OUC_ATTRIBUTES where  OUC_ATTRIBUTE=l4.OUC_level_05 "+whereCondition+" l4.OUC_level_05) ) as level5Desc  "+
				", TPend.OUC_STATUS_NT, TPend.OUC_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From OUC_CODES_PEND TPend" +
				", OUC_level_01 l1 Join OUC_level_02 l2 on l1.OUC_LEVEL_02 =  l2.OUC_LEVEL_02 " +
				"  Join OUC_level_03 l3 on l2.OUC_LEVEL_03 =  l3.OUC_LEVEL_03 " +
				"  Join OUC_level_04 l4 on l3.OUC_LEVEL_04 =  l4.OUC_LEVEL_04 " +
				"  join  OUC_attributes OucA on l1.OUC_LEVEL_01 = OucA.OUC_ATTRIBUTE  " + 
				"  Where l1.OUC_LEVEL_01 = ? and TPend.VISION_OUC = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getOucLevel01());	//[OUC_LEVEL1]
		objParams[1] = new String(dObj.getVisionOuc());	//[VISION_OUC]

		try
		{	
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperLevels());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapperLevels());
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
	protected List<OucCodesVb> selectApprovedRecord(OucCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<OucCodesVb> doSelectPendingRecord(OucCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(OucCodesVb records){return records.getOucStatus();}
	@Override
	protected void setStatus(OucCodesVb vObject,int status){vObject.setOucStatus(status);}
	@Override
	protected void setServiceDefaults(){
		serviceName = "OucCodes";
		serviceDesc = CommonUtils.getResourceManger().getString("oucCodes");
		tableName = "OUC_CODES";
		childTableName = "OUC_CODES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int doInsertionAppr(OucCodesVb vObject){
		String query = "Insert Into OUC_CODES( " + 
		"LEGAL_VEHICLE, VISION_OUC, OUC_SHORT_DESC, OUC_DESCRIPTION, REGION_PROVINCE, REGULATORY_VEHICLE, " + 
			" OUC_TYPE_NT, OUC_TYPE, OUC_PRODUCT, CUSTOMER_SEGMENT, MIS_COUNTRY, MIS_LE_BOOK, " + 
			" OUC_LEVEL_01, OUC_ATTRIBUTE_01, OUC_ATTRIBUTE_02, OUC_ATTRIBUTE_03, OUC_ATTRIBUTE_04, " + 
			" OUC_ATTRIBUTE_05, CONFIDENTIALITY, DROP_CONTRACT_ID, GROUP_CUSTOMER_ID, COUNTRY, " + 
			" LE_BOOK, PRIMARY_ID, BUSINESS_GROUP, OUC_STATUS_NT, OUC_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getLegalVehicle(), vObject.getVisionOuc(), vObject.getOucShortDesc(),
			 vObject.getOucDescription(), vObject.getRegionProvince(), vObject.getRegulatoryVehicle(),
			 vObject.getOucTypeNt(), vObject.getOucType(), vObject.getOucProduct(), vObject.getCustomerSegment(),
			 vObject.getMisCountry(), vObject.getMisLebook(), vObject.getOucLevel01(), vObject.getOucAttribute01(),
			 vObject.getOucAttribute02(), vObject.getOucAttribute03(), vObject.getOucAttribute04(),
			 vObject.getOucAttribute05(), vObject.getConfidentiality(), vObject.getDropContractId(),
			 vObject.getGroupCustomerId(), vObject.getCountry(), vObject.getLeBook(), vObject.getPrimaryId(),
			 vObject.getBusinessGroup(), vObject.getOucStatusNt(), vObject.getOucStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(OucCodesVb vObject){
		String query = "Insert Into OUC_CODES_PEND( " + 
		"LEGAL_VEHICLE, VISION_OUC, OUC_SHORT_DESC, OUC_DESCRIPTION, REGION_PROVINCE, REGULATORY_VEHICLE, " + 
			" OUC_TYPE_NT, OUC_TYPE, OUC_PRODUCT, CUSTOMER_SEGMENT, MIS_COUNTRY, MIS_LE_BOOK, " + 
			" OUC_LEVEL_01, OUC_ATTRIBUTE_01, OUC_ATTRIBUTE_02, OUC_ATTRIBUTE_03, OUC_ATTRIBUTE_04, " + 
			" OUC_ATTRIBUTE_05, CONFIDENTIALITY, DROP_CONTRACT_ID, GROUP_CUSTOMER_ID, COUNTRY, " + 
			" LE_BOOK, PRIMARY_ID, BUSINESS_GROUP, OUC_STATUS_NT, OUC_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getLegalVehicle(), vObject.getVisionOuc(), vObject.getOucShortDesc(),
			 vObject.getOucDescription(), vObject.getRegionProvince(), vObject.getRegulatoryVehicle(),
			 vObject.getOucTypeNt(), vObject.getOucType(), vObject.getOucProduct(), vObject.getCustomerSegment(),
			 vObject.getMisCountry(), vObject.getMisLebook(), vObject.getOucLevel01(), vObject.getOucAttribute01(),
			 vObject.getOucAttribute02(), vObject.getOucAttribute03(), vObject.getOucAttribute04(),
			 vObject.getOucAttribute05(), vObject.getConfidentiality(), vObject.getDropContractId(),
			 vObject.getGroupCustomerId(), vObject.getCountry(), vObject.getLeBook(), vObject.getPrimaryId(),
			 vObject.getBusinessGroup(), vObject.getOucStatusNt(), vObject.getOucStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(OucCodesVb vObject){
		String query = "Insert Into OUC_CODES_PEND( " + 
		"LEGAL_VEHICLE, VISION_OUC, OUC_SHORT_DESC, OUC_DESCRIPTION, REGION_PROVINCE, REGULATORY_VEHICLE, " + 
			" OUC_TYPE_NT, OUC_TYPE, OUC_PRODUCT, CUSTOMER_SEGMENT, MIS_COUNTRY, MIS_LE_BOOK, " + 
			" OUC_LEVEL_01, OUC_ATTRIBUTE_01, OUC_ATTRIBUTE_02, OUC_ATTRIBUTE_03, OUC_ATTRIBUTE_04, " + 
			" OUC_ATTRIBUTE_05, CONFIDENTIALITY, DROP_CONTRACT_ID, GROUP_CUSTOMER_ID, COUNTRY, " + 
			" LE_BOOK, PRIMARY_ID, BUSINESS_GROUP, OUC_STATUS_NT, OUC_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getLegalVehicle(), vObject.getVisionOuc(), vObject.getOucShortDesc(), 
			 vObject.getOucDescription(), vObject.getRegionProvince(), vObject.getRegulatoryVehicle(), 
			 vObject.getOucTypeNt(), vObject.getOucType(), vObject.getOucProduct(), vObject.getCustomerSegment(), 
			 vObject.getMisCountry(), vObject.getMisLebook(), vObject.getOucLevel01(), vObject.getOucAttribute01(), 
			 vObject.getOucAttribute02(), vObject.getOucAttribute03(), vObject.getOucAttribute04(), 
			 vObject.getOucAttribute05(), vObject.getConfidentiality(), vObject.getDropContractId(), 
			 vObject.getGroupCustomerId(), vObject.getCountry(), vObject.getLeBook(), vObject.getPrimaryId(), 
			 vObject.getBusinessGroup(), vObject.getOucStatusNt(), vObject.getOucStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(OucCodesVb vObject){
		String query = "Update OUC_CODES Set " + 
		"LEGAL_VEHICLE = ?, OUC_SHORT_DESC = ?, OUC_DESCRIPTION = ?, REGION_PROVINCE = ?, " + 
		" REGULATORY_VEHICLE = ?, OUC_TYPE_NT = ?, OUC_TYPE = ?, OUC_PRODUCT = ?, CUSTOMER_SEGMENT = ?, " + 
		" MIS_COUNTRY = ?, MIS_LE_BOOK = ?, OUC_LEVEL_01 = ?, OUC_ATTRIBUTE_01 = ?, OUC_ATTRIBUTE_02 = ?, " + 
		" OUC_ATTRIBUTE_03 = ?, OUC_ATTRIBUTE_04 = ?, OUC_ATTRIBUTE_05 = ?, CONFIDENTIALITY = ?, " + 
		" DROP_CONTRACT_ID = ?, GROUP_CUSTOMER_ID = ?, COUNTRY = ?, LE_BOOK = ?, PRIMARY_ID = ?, " + 
		" BUSINESS_GROUP = ?, OUC_STATUS_NT = ?, OUC_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where VISION_OUC = ? ";

		Object args[] = {vObject.getLegalVehicle(), vObject.getOucShortDesc(), vObject.getOucDescription(),
		 vObject.getRegionProvince(), vObject.getRegulatoryVehicle(), vObject.getOucTypeNt(),
		 vObject.getOucType(), vObject.getOucProduct(), vObject.getCustomerSegment(), vObject.getMisCountry(),
		 vObject.getMisLebook(), vObject.getOucLevel01(), vObject.getOucAttribute01(), vObject.getOucAttribute02(),
		 vObject.getOucAttribute03(), vObject.getOucAttribute04(), vObject.getOucAttribute05(),
		 vObject.getConfidentiality(), vObject.getDropContractId(), vObject.getGroupCustomerId(),
		 vObject.getCountry(), vObject.getLeBook(), vObject.getPrimaryId(), vObject.getBusinessGroup(),
		 vObject.getOucStatusNt(), vObject.getOucStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getVisionOuc()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(OucCodesVb vObject){
		String query = "Update OUC_CODES_PEND Set " + 
		"LEGAL_VEHICLE = ?, OUC_SHORT_DESC = ?, OUC_DESCRIPTION = ?, REGION_PROVINCE = ?," +
		" REGULATORY_VEHICLE = ?, OUC_TYPE_NT = ?, OUC_TYPE = ?, OUC_PRODUCT = ?, CUSTOMER_SEGMENT = ?," +
		" MIS_COUNTRY = ?, MIS_LE_BOOK = ?, OUC_LEVEL_01 = ?, OUC_ATTRIBUTE_01 = ?, OUC_ATTRIBUTE_02 = ?," +
		" OUC_ATTRIBUTE_03 = ?, OUC_ATTRIBUTE_04 = ?, OUC_ATTRIBUTE_05 = ?, CONFIDENTIALITY = ?," +
		" DROP_CONTRACT_ID = ?, GROUP_CUSTOMER_ID = ?, COUNTRY = ?, LE_BOOK = ?, PRIMARY_ID = ?," +
		" BUSINESS_GROUP = ?, OUC_STATUS_NT = ?, OUC_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where VISION_OUC = ? ";

		Object args[] = {vObject.getLegalVehicle(), vObject.getOucShortDesc(), vObject.getOucDescription(),  
		 vObject.getRegionProvince(), vObject.getRegulatoryVehicle(), vObject.getOucTypeNt(), 
		 vObject.getOucType(), vObject.getOucProduct(), vObject.getCustomerSegment(), vObject.getMisCountry(),  
		 vObject.getMisLebook(), vObject.getOucLevel01(), vObject.getOucAttribute01(), vObject.getOucAttribute02(),  
		 vObject.getOucAttribute03(), vObject.getOucAttribute04(), vObject.getOucAttribute05(), 
		 vObject.getConfidentiality(), vObject.getDropContractId(), vObject.getGroupCustomerId(),  
		 vObject.getCountry(), vObject.getLeBook(), vObject.getPrimaryId(), vObject.getBusinessGroup(), 
		 vObject.getOucStatusNt(), vObject.getOucStatus(), vObject.getRecordIndicatorNt(), 
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getVisionOuc()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(OucCodesVb vObject){
		String query = "Delete From OUC_CODES Where " + 
		"VISION_OUC = ? " ;

		Object args[] = {vObject.getVisionOuc()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(OucCodesVb vObject){
		String query = "Delete From OUC_CODES_PEND Where " + 
		"VISION_OUC = ? " ;

		Object args[] = {vObject.getVisionOuc()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(OucCodesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " VISION_OUC:" + vObject.getVisionOuc();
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
	protected String getAuditString(OucCodesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getLegalVehicle() != null)
				strAudit.append(vObject.getLegalVehicle().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getVisionOuc() != null)
				strAudit.append(vObject.getVisionOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucShortDesc() != null)
				strAudit.append(vObject.getOucShortDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucDescription() != null)
				strAudit.append(vObject.getOucDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getRegionProvince() != null)
				strAudit.append(vObject.getRegionProvince().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getRegulatoryVehicle() != null)
				strAudit.append(vObject.getRegulatoryVehicle().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getOucTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getOucType());
			strAudit.append("!|#");
			if(vObject.getOucProduct() != null)
				strAudit.append(vObject.getOucProduct().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerSegment() != null)
				strAudit.append(vObject.getCustomerSegment().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMisCountry() != null)
				strAudit.append(vObject.getMisCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMisLebook() != null)
				strAudit.append(vObject.getMisLebook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucLevel01() != null)
				strAudit.append(vObject.getOucLevel01().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucAttribute01() != null)
				strAudit.append(vObject.getOucAttribute01().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucAttribute02() != null)
				strAudit.append(vObject.getOucAttribute02().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucAttribute03() != null)
				strAudit.append(vObject.getOucAttribute03().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucAttribute04() != null)
				strAudit.append(vObject.getOucAttribute04().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucAttribute05() != null)
				strAudit.append(vObject.getOucAttribute05().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getConfidentiality() != null)
				strAudit.append(vObject.getConfidentiality().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDropContractId() != null)
				strAudit.append(vObject.getDropContractId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGroupCustomerId() != null)
				strAudit.append(vObject.getGroupCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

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

			if(vObject.getPrimaryId() != null)
				strAudit.append(vObject.getPrimaryId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getBusinessGroup() != null)
				strAudit.append(vObject.getBusinessGroup().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getOucStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getOucStatus());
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
	public OucAttributesDao getOucAttributesDao() {
		return oucAttributesDao;
	}
	public void setOucAttributesDao(OucAttributesDao oucAttributesDao) {
		this.oucAttributesDao = oucAttributesDao;
	}
	public OucLevel01Dao getOucLevel01Dao() {
		return oucLevel01Dao;
	}
	public void setOucLevel01Dao(OucLevel01Dao oucLevel01Dao) {
		this.oucLevel01Dao = oucLevel01Dao;
	}
	public OucLevel02Dao getOucLevel02Dao() {
		return oucLevel02Dao;
	}
	public void setOucLevel02Dao(OucLevel02Dao oucLevel02Dao) {
		this.oucLevel02Dao = oucLevel02Dao;
	}
	public OucLevel03Dao getOucLevel03Dao() {
		return oucLevel03Dao;
	}
	public void setOucLevel03Dao(OucLevel03Dao oucLevel03Dao) {
		this.oucLevel03Dao = oucLevel03Dao;
	}
	public OucLevel04Dao getOucLevel04Dao() {
		return oucLevel04Dao;
	}
	public void setOucLevel04Dao(OucLevel04Dao oucLevel04Dao) {
		this.oucLevel04Dao = oucLevel04Dao;
	}
	@Override	
	public ExceptionCode doRejectRecord(OucCodesVb vObject)throws RuntimeCustomException {
		OucCodesVb vObjectlocal = null;
		List<OucCodesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		strErrorDesc  = "";
		strCurrentOperation = "Reject";
		try {
			if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 )
			    vObject.setRecordIndicator(0);
			    else
				   vObject.setRecordIndicator(-1);
			
			OucAttributesVb dObj = new OucAttributesVb();
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			List<OucAttributesVb> pList = (List<OucAttributesVb>) getOucAttributesDao().getQueryPopupResults(dObj);
			for(OucAttributesVb lObject : pList){
				ExceptionCode eCode = getOucAttributesDao().doRejectForTransaction(lObject);
					if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =eCode.getErrorMsg().trim().indexOf("OUC Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("OUC Attributes - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+eCode.getErrorMsg();
						}
						retVal = eCode.getErrorCode();
						return getResultObject(retVal);
					}
			}
			OucLevelVb level01Vb = new OucLevelVb();
			level01Vb.setRecordIndicator(4);
			level01Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<OucLevelVb> level01List = getOucLevel01Dao().getQueryPopupResults(level01Vb);
			for(OucLevelVb lObject : level01List){
				ExceptionCode eCode  = getOucLevel01Dao().doRejectForTransaction(lObject);
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("OUC Level 1 - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("OUC Level 1 - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			OucLevelVb level02Vb = new OucLevelVb();
			level02Vb.setRecordIndicator(4);
			level02Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<OucLevelVb> level02List = getOucLevel02Dao().getQueryPopupResults(level02Vb);
			for(OucLevelVb lObject : level02List){
				ExceptionCode eCode  = getOucLevel02Dao().doRejectForTransaction(lObject);
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("OUC Level 2 - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("OUC Level 2 - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			OucLevelVb level03Vb = new OucLevelVb();
			level03Vb.setRecordIndicator(4);
			level03Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<OucLevelVb> level03List = getOucLevel03Dao().getQueryPopupResults(level03Vb);
			for(OucLevelVb lObject : level03List){
				ExceptionCode eCode  = getOucLevel03Dao().doRejectForTransaction(lObject);
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("OUC Level 3 - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("OUC Level 3 - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			OucLevelVb level04Vb = new OucLevelVb();
			level04Vb.setRecordIndicator(4);
			level04Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<OucLevelVb> level04List = getOucLevel04Dao().getQueryPopupResults(level04Vb);
			for(OucLevelVb lObject : level04List){
				ExceptionCode eCode  = getOucLevel04Dao().doRejectForTransaction(lObject);
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("OUC Level 4 - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("OUC Level 4 - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = ((ArrayList<OucCodesVb>)collTemp).get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	public ExceptionCode doApproveRecord(OucCodesVb vObject, boolean staticDelete) throws RuntimeCustomException {
		OucCodesVb oldContents = null;
		OucCodesVb vObjectlocal = null;
		List<OucCodesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			OucAttributesVb dObjVb = new OucAttributesVb();
			OucAttributeLevelsVb vObjectLevel = new OucAttributeLevelsVb();
			dObjVb.setRecordIndicator(4);
			List<OucAttributesVb> pList = (List<OucAttributesVb>) getOucAttributesDao().getQueryPopupResults(dObjVb);
			if(pList!= null &&  !pList.isEmpty()){
				vObjectLevel.setOucAttributesList(pList);
				exceptionCode = getOucAttributesDao().doInsertUplRecord(vObjectLevel);
				for(OucAttributesVb frlAttributesVb:pList){
					exceptionCode = getOucAttributesDao().doApproveRecord(frlAttributesVb,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("OUC Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("OUC Attributes - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						retVal = exceptionCode.getErrorCode();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}			
			OucLevelVb level01Vb = new OucLevelVb();
			level01Vb.setRecordIndicator(4);
			level01Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<OucLevelVb> level01List = getOucLevel01Dao().getQueryPopupResults(level01Vb);
			for(OucLevelVb lObject : level01List){
				ExceptionCode eCode  = getOucLevel01Dao().doApproveRecord(lObject,vObject.isStaticDelete());
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("OUC Level 1 - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("OUC Level 1 - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			OucLevelVb level02Vb = new OucLevelVb();
			level02Vb.setRecordIndicator(4);
			level02Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<OucLevelVb> level02List = getOucLevel02Dao().getQueryPopupResults(level02Vb);
			for(OucLevelVb lObject : level02List){
				ExceptionCode eCode  = getOucLevel02Dao().doApproveRecord(lObject,vObject.isStaticDelete());
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("OUC Level 2 - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("OUC Level 2 - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			OucLevelVb level03Vb = new OucLevelVb();
			level03Vb.setRecordIndicator(4);
			level03Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<OucLevelVb> level03List = getOucLevel03Dao().getQueryPopupResults(level03Vb);
			for(OucLevelVb lObject : level03List){
				ExceptionCode eCode  = getOucLevel03Dao().doApproveRecord(lObject,vObject.isStaticDelete());
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("OUC Level 3 - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("OUC Level 3 - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			OucLevelVb level04Vb = new OucLevelVb();
			level04Vb.setRecordIndicator(4);
			level04Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<OucLevelVb> level04List = getOucLevel04Dao().getQueryPopupResults(level04Vb);
			for(OucLevelVb lObject : level04List){
				ExceptionCode eCode  = getOucLevel04Dao().doApproveRecord(lObject,vObject.isStaticDelete());
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("OUC Level 4 - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("OUC Level 4 - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}			
			// See if such a pending request exists in the pending table
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}

			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = ((ArrayList<OucCodesVb>)collTemp).get(0);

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
				oldContents = ((ArrayList<OucCodesVb>)collTemp).get(0);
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
					vObjectlocal.setVerifier(getIntCurrentUserId());
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					retVal = doUpdateAppr(vObjectlocal);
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
			else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
				if(staticDelete){
					// Update the existing record status in the Approved table to delete 
					setStatus(vObjectlocal, Constants.PASSIVATE);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(getIntCurrentUserId());
					retVal = doUpdateAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					setStatus(vObject, Constants.PASSIVATE);
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);

				}else{
					// Delete the existing record from the Approved table 
					retVal = doDeleteAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}
				// Set the current operation to write to audit log
				strApproveOperation = "Delete";
			}
			else{
				exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
				throw buildRuntimeCustomException(exceptionCode);
			}	

			// Delete the record from the Pending table
			retVal = deletePendingRecord(vObjectlocal);

			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Set the internal status to Approved
			vObject.setInternalStatus(0);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()){
				exceptionCode = writeAuditLog(null, oldContents);
				vObject.setRecordIndicator(-1);
			}
			else
				exceptionCode = writeAuditLog(vObjectlocal, oldContents);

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
	
}
