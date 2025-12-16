package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;



import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ProductAttributesVb;
import com.vision.vb.ProductLevelVb;
import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ProductCodesVb;

public class ProductCodesDao extends AbstractDao<ProductCodesVb> {
	private ProductAttributesDao productAttributesDao;
	private ProductLevel01Dao productLevel01Dao;
	private ProductLevel02Dao productLevel02Dao;
	private ProductLevel03Dao productLevel03Dao;
	private ProductLevel04Dao productLevel04Dao;
 	
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProductCodesVb productCodesVb = new ProductCodesVb();
				productCodesVb.setProduct(rs.getString("PRODUCT"));
				productCodesVb.setProductShortDesc(rs.getString("PRODUCT_SHORT_DESC"));
				productCodesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				return productCodesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProductCodesVb productCodesVb = new ProductCodesVb();
				productCodesVb.setProduct(rs.getString("PRODUCT"));
				productCodesVb.setProductShortDesc(rs.getString("PRODUCT_SHORT_DESC"));
				productCodesVb.setProductDescription(rs.getString("PRODUCT_DESCRIPTION"));
				productCodesVb.setProductAttribute01(rs.getString("PRODUCT_ATTRIBUTE_01"));
				productCodesVb.setProductAttribute02(rs.getString("PRODUCT_ATTRIBUTE_02"));
				productCodesVb.setProductAttribute03(rs.getString("PRODUCT_ATTRIBUTE_03"));
				productCodesVb.setProductAttribute04(rs.getString("PRODUCT_ATTRIBUTE_04"));
				productCodesVb.setProductAttribute05(rs.getString("PRODUCT_ATTRIBUTE_05"));
				productCodesVb.setProductAttribute06(rs.getString("PRODUCT_ATTRIBUTE_06"));
				productCodesVb.setProductAttribute07(rs.getString("PRODUCT_ATTRIBUTE_07"));
				productCodesVb.setProductAttribute08(rs.getString("PRODUCT_ATTRIBUTE_08"));
				productCodesVb.setProductAttribute09(rs.getString("PRODUCT_ATTRIBUTE_09"));
				productCodesVb.setProductAttribute10(rs.getString("PRODUCT_ATTRIBUTE_10"));
				productCodesVb.setProductLevel01(rs.getString("PRODUCT_LEVEL_01"));
				productCodesVb.setProductSuperGroup(rs.getString("PRODUCT_SUPER_GROUP"));
				productCodesVb.setProductStatusNt(rs.getInt("PRODUCT_STATUS_NT"));
				productCodesVb.setProductStatus(rs.getInt("PRODUCT_STATUS"));
				productCodesVb.setDbStatus(rs.getInt("PRODUCT_STATUS"));
				productCodesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				productCodesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				productCodesVb.setMaker(rs.getInt("MAKER"));
				productCodesVb.setVerifier(rs.getInt("VERIFIER"));
				productCodesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				productCodesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				productCodesVb.setDateCreation(rs.getString("DATE_CREATION"));
				productCodesVb.setProductSuperGroupDesc(rs.getString("PRODUCT_SUPER_GROUP_DESC"));
				productCodesVb.setProductAttributeDesc1(rs.getString("Product_Attribute_Desc1"));
				productCodesVb.setProductAttributeDesc2(rs.getString("Product_Attribute_Desc2"));
				productCodesVb.setProductAttributeDesc3(rs.getString("Product_Attribute_Desc3"));
				productCodesVb.setProductAttributeDesc4(rs.getString("Product_Attribute_Desc4"));
				productCodesVb.setProductAttributeDesc5(rs.getString("Product_Attribute_Desc5"));
				productCodesVb.setProductAttributeDesc6(rs.getString("Product_Attribute_Desc6"));
				productCodesVb.setProductAttributeDesc7(rs.getString("Product_Attribute_Desc7"));
				productCodesVb.setProductAttributeDesc8(rs.getString("Product_Attribute_Desc8"));
				productCodesVb.setProductAttributeDesc9(rs.getString("Product_Attribute_Desc9"));
				productCodesVb.setProductAttributeDesc10(rs.getString("Product_Attribute_Desc10"));
				return productCodesVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperLevels(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				ProductCodesVb dObj = new ProductCodesVb();
				dObj.setProductLevel1Desc(rst.getString("LEVEL1DESC"));
				dObj.setProductLevel02(rst.getString("PRODUCT_LEVEL_02"));
				dObj.setProductLevel2Desc(rst.getString("LEVEL2DESC"));
				dObj.setProductLevel03(rst.getString("PRODUCT_LEVEL_03"));
				dObj.setProductLevel3Desc(rst.getString("LEVEL3DESC"));
				dObj.setProductLevel04(rst.getString("PRODUCT_LEVEL_04"));
				dObj.setProductLevel4Desc(rst.getString("LEVEL4DESC"));
				dObj.setProductLevel05(rst.getString("PRODUCT_LEVEL_05"));
				dObj.setProductLevel5Desc(rst.getString("LEVEL5DESC"));
				return dObj;
			}
		};
		return mapper;
	}
	public List<ProductCodesVb> getQueryPopupResults(ProductCodesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.PRODUCT, TAppr.PRODUCT_SHORT_DESC, " + 
			" TAppr.RECORD_INDICATOR" + 
			" From PRODUCT_CODES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From PRODUCT_CODES_PEND TPend Where " + 
			"TAppr.PRODUCT = TPend.PRODUCT)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.PRODUCT, TPend.PRODUCT_SHORT_DESC, " + 
			" TPend.RECORD_INDICATOR" + 
			" From PRODUCT_CODES_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getProduct()))
			{
				params.addElement("%" + dObj.getProduct().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductShortDesc()))
			{
				params.addElement("%" + dObj.getProductShortDesc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_SHORT_DESC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_SHORT_DESC) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductDescription()))
			{
				params.addElement("%" + dObj.getProductDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttribute01()))
			{
				params.addElement("%" + dObj.getProductAttribute01().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_ATTRIBUTE_01) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_ATTRIBUTE_01) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttribute02()))
			{
				params.addElement("%" + dObj.getProductAttribute02().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_ATTRIBUTE_02) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_ATTRIBUTE_02) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttribute03()))
			{
				params.addElement("%" + dObj.getProductAttribute03().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_ATTRIBUTE_03) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_ATTRIBUTE_03) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttribute04()))
			{
				params.addElement("%" + dObj.getProductAttribute04().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_ATTRIBUTE_04) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_ATTRIBUTE_04) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttribute05()))
			{
				params.addElement("%" + dObj.getProductAttribute05().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_ATTRIBUTE_05) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_ATTRIBUTE_05) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttribute06()))
			{
				params.addElement("%" + dObj.getProductAttribute06().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_ATTRIBUTE_06) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_ATTRIBUTE_06) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttribute07()))
			{
				params.addElement("%" + dObj.getProductAttribute07().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_ATTRIBUTE_07) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_ATTRIBUTE_07) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttribute08()))
			{
				params.addElement("%" + dObj.getProductAttribute08().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_ATTRIBUTE_08) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_ATTRIBUTE_08) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttribute09()))
			{
				params.addElement("%" + dObj.getProductAttribute09().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_ATTRIBUTE_09) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_ATTRIBUTE_09) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttribute10()))
			{
				params.addElement("%" + dObj.getProductAttribute10().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_ATTRIBUTE_10) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_ATTRIBUTE_10) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductLevel01()))
			{
				params.addElement("%" + dObj.getProductLevel01().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_LEVEL_01) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_LEVEL_01) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductSuperGroup()))
			{
				params.addElement("%" + dObj.getProductSuperGroup().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_SUPER_GROUP) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_SUPER_GROUP) like ?", strBufPending);
			}
			if (dObj.getProductStatus() != -1)
			{
				params.addElement(dObj.getProductStatus());
				CommonUtils.addToQuery("TAppr.PRODUCT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT_STATUS = ?", strBufPending);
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

		String orderBy = " Order By PRODUCT, PRODUCT_SHORT_DESC, RECORD_INDICATOR";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}


	public List<ProductCodesVb> getQueryResults(ProductCodesVb dObj, int intStatus){
		setServiceDefaults();
		List<ProductCodesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String selectPend = " select Product_Attr_Description from PRODUCT_ATTRIBUTES_PEND where  PRODUCT_ATTRIBUTE= ";
		String selectAppr = " select Product_Attr_Description from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE= ";
		String whereCondition = " AND Not Exists (Select 'X' From PRODUCT_ATTRIBUTES_PEND Attr Where Attr.PRODUCT_ATTRIBUTE = ";
		String whereConditionNot = "";
		String strQueryAppr = new String("Select TAppr.PRODUCT," +
			"TAppr.PRODUCT_SHORT_DESC, TAppr.PRODUCT_DESCRIPTION," +
			"TAppr.PRODUCT_ATTRIBUTE_01,("+(dObj.isVerificationRequired()? selectPend +" TAppr.PRODUCT_ATTRIBUTE_01 UNION ":"")+selectAppr+"TAppr.PRODUCT_ATTRIBUTE_01 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_ATTRIBUTE_01 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc1, TAppr.PRODUCT_ATTRIBUTE_02,("+(dObj.isVerificationRequired()?" select Product_Attr_Description from PRODUCT_ATTRIBUTES_PEND where  PRODUCT_ATTRIBUTE=TAppr.PRODUCT_ATTRIBUTE_02 UNION ":"")+selectAppr+"TAppr.PRODUCT_ATTRIBUTE_02 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_ATTRIBUTE_02 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc2," +
			"TAppr.PRODUCT_ATTRIBUTE_03,("+(dObj.isVerificationRequired()?selectPend +" TAppr.PRODUCT_ATTRIBUTE_03 UNION ":"")+selectAppr+"TAppr.PRODUCT_ATTRIBUTE_03 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_ATTRIBUTE_03 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc3, TAppr.PRODUCT_ATTRIBUTE_04,("+(dObj.isVerificationRequired()?selectPend +"TAppr.PRODUCT_ATTRIBUTE_04 UNION ":"")+selectAppr+"TAppr.PRODUCT_ATTRIBUTE_04 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_ATTRIBUTE_04 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc4," +
			"TAppr.PRODUCT_ATTRIBUTE_05,("+(dObj.isVerificationRequired()?selectPend +"TAppr.PRODUCT_ATTRIBUTE_05 UNION ":"")+selectAppr+"TAppr.PRODUCT_ATTRIBUTE_05 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_ATTRIBUTE_05 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc5, TAppr.PRODUCT_ATTRIBUTE_06,("+(dObj.isVerificationRequired()?selectPend +"TAppr.PRODUCT_ATTRIBUTE_06 UNION ":"")+selectAppr+"TAppr.PRODUCT_ATTRIBUTE_06 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_ATTRIBUTE_06 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc6," +
			"TAppr.PRODUCT_ATTRIBUTE_07,("+(dObj.isVerificationRequired()?selectPend +"TAppr.PRODUCT_ATTRIBUTE_07 UNION ":"")+selectAppr+"TAppr.PRODUCT_ATTRIBUTE_07 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_ATTRIBUTE_07 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc7 , TAppr.PRODUCT_ATTRIBUTE_08,("+(dObj.isVerificationRequired()?selectPend +"TAppr.PRODUCT_ATTRIBUTE_08 UNION ":"")+selectAppr+"TAppr.PRODUCT_ATTRIBUTE_08 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_ATTRIBUTE_08 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc8," +
			"TAppr.PRODUCT_ATTRIBUTE_09,("+(dObj.isVerificationRequired()?selectPend +"TAppr.PRODUCT_ATTRIBUTE_09 UNION ":"")+selectAppr+"TAppr.PRODUCT_ATTRIBUTE_09 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_ATTRIBUTE_09 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc9, TAppr.PRODUCT_ATTRIBUTE_10,("+(dObj.isVerificationRequired()?selectPend +"TAppr.PRODUCT_ATTRIBUTE_10 UNION ":"")+selectAppr+"TAppr.PRODUCT_ATTRIBUTE_10 "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_ATTRIBUTE_10 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc10," +
			"TAppr.PRODUCT_LEVEL_01, TAppr.PRODUCT_SUPER_GROUP,("+(dObj.isVerificationRequired()?selectPend+" TAppr.PRODUCT_SUPER_GROUP UNION ":"")+selectAppr+"TAppr.PRODUCT_SUPER_GROUP "+(dObj.isVerificationRequired()? whereCondition+" TAppr.PRODUCT_SUPER_GROUP ) ":"")+whereConditionNot+" ) as PRODUCT_SUPER_GROUP_DESC," +
			"TAppr.PRODUCT_STATUS_NT, TAppr.PRODUCT_STATUS," +
			"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_CODES TAppr Where TAppr.PRODUCT = ?");

		String strQueryPend = new String("Select TPend.PRODUCT," +
			"TPend.PRODUCT_SHORT_DESC, TPend.PRODUCT_DESCRIPTION," +
			"TPend.PRODUCT_ATTRIBUTE_01,("+(dObj.isVerificationRequired()? selectPend +" TPend.PRODUCT_ATTRIBUTE_01 UNION ":"")+selectAppr+"TPend.PRODUCT_ATTRIBUTE_01 "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_ATTRIBUTE_01 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc1, TPend.PRODUCT_ATTRIBUTE_02,("+(dObj.isVerificationRequired()?" select Product_Attr_Description from PRODUCT_ATTRIBUTES_PEND where  PRODUCT_ATTRIBUTE=TPend.PRODUCT_ATTRIBUTE_02 UNION ":"")+selectAppr+"TPend.PRODUCT_ATTRIBUTE_02 "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_ATTRIBUTE_02 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc2," +
			"TPend.PRODUCT_ATTRIBUTE_03,("+(dObj.isVerificationRequired()?selectPend +" TPend.PRODUCT_ATTRIBUTE_03 UNION ":"")+selectAppr+"TPend.PRODUCT_ATTRIBUTE_03 "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_ATTRIBUTE_03 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc3, TPend.PRODUCT_ATTRIBUTE_04,("+(dObj.isVerificationRequired()?selectPend +"TPend.PRODUCT_ATTRIBUTE_04 UNION ":"")+selectAppr+"TPend.PRODUCT_ATTRIBUTE_04 "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_ATTRIBUTE_04 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc4," +
			"TPend.PRODUCT_ATTRIBUTE_05,("+(dObj.isVerificationRequired()?selectPend +"TPend.PRODUCT_ATTRIBUTE_05 UNION ":"")+selectAppr+"TPend.PRODUCT_ATTRIBUTE_05 "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_ATTRIBUTE_05 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc5, TPend.PRODUCT_ATTRIBUTE_06,("+(dObj.isVerificationRequired()?selectPend +"TPend.PRODUCT_ATTRIBUTE_06 UNION ":"")+selectAppr+"TPend.PRODUCT_ATTRIBUTE_06 "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_ATTRIBUTE_06 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc6," +
			"TPend.PRODUCT_ATTRIBUTE_07,("+(dObj.isVerificationRequired()?selectPend +"TPend.PRODUCT_ATTRIBUTE_07 UNION ":"")+selectAppr+"TPend.PRODUCT_ATTRIBUTE_07 "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_ATTRIBUTE_07 ) ":"")+whereConditionNot+" )  as Product_Attribute_Desc7 , TPend.PRODUCT_ATTRIBUTE_08,("+(dObj.isVerificationRequired()?selectPend +"TPend.PRODUCT_ATTRIBUTE_08 UNION ":"")+selectAppr+"TPend.PRODUCT_ATTRIBUTE_08 "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_ATTRIBUTE_08 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc8," +
			"TPend.PRODUCT_ATTRIBUTE_09,("+(dObj.isVerificationRequired()?selectPend +"TPend.PRODUCT_ATTRIBUTE_09 UNION ":"")+selectAppr+"TPend.PRODUCT_ATTRIBUTE_09 "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_ATTRIBUTE_09 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc9, TPend.PRODUCT_ATTRIBUTE_10,("+(dObj.isVerificationRequired()?selectPend +"TPend.PRODUCT_ATTRIBUTE_10 UNION ":"")+selectAppr+"TPend.PRODUCT_ATTRIBUTE_10 "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_ATTRIBUTE_10 ) ":"")+whereConditionNot+" ) as Product_Attribute_Desc10," +
			"TPend.PRODUCT_LEVEL_01, TPend.PRODUCT_SUPER_GROUP,("+(dObj.isVerificationRequired()?selectPend+" TPend.PRODUCT_SUPER_GROUP UNION ":"")+selectAppr+"TPend.PRODUCT_SUPER_GROUP "+(dObj.isVerificationRequired()? whereCondition+" TPend.PRODUCT_SUPER_GROUP ) ":"")+whereConditionNot+" ) as PRODUCT_SUPER_GROUP_DESC," +
			"TPend.PRODUCT_STATUS_NT, TPend.PRODUCT_STATUS," +
			"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_CODES_PEND TPend Where TPend.PRODUCT = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getProduct());	//[PRODUCT]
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
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	public List<ProductCodesVb> getQuertyLevels(ProductCodesVb dObj, int intStatus)
	{
		List<ProductCodesVb> collTemp = null;
		final int intKeyFieldsCount =2;
		String selectPend = " select Product_Attr_Description from PRODUCT_ATTRIBUTES_PEND where  PRODUCT_ATTRIBUTE= ";
		String selectAppr = " select Product_Attr_Description from PRODUCT_ATTRIBUTES where  PRODUCT_ATTRIBUTE= ";
		String whereCondition = " AND Not Exists (Select 'X' From PRODUCT_ATTRIBUTES_PEND Attr Where Attr.PRODUCT_ATTRIBUTE = ";
		String strQueryAppr = new String("Select TAppr.PRODUCT," +
			"TAppr.PRODUCT_SHORT_DESC, TAppr.PRODUCT_DESCRIPTION," +
			"TAppr.PRODUCT_ATTRIBUTE_01,TAppr.PRODUCT_ATTRIBUTE_02," +
			"TAppr.PRODUCT_ATTRIBUTE_03,TAppr.PRODUCT_ATTRIBUTE_04," +
			"TAppr.PRODUCT_ATTRIBUTE_05,TAppr.PRODUCT_ATTRIBUTE_06," +
			"TAppr.PRODUCT_ATTRIBUTE_07,TAppr.PRODUCT_ATTRIBUTE_08," +
			"TAppr.PRODUCT_ATTRIBUTE_09,TAppr.PRODUCT_ATTRIBUTE_10," +
			"TAppr.PRODUCT_LEVEL_01, TAppr.PRODUCT_SUPER_GROUP," +
			"TAppr.PRODUCT_STATUS_NT, TAppr.PRODUCT_STATUS," +
			"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"l1.product_level_01, pa.Product_Attr_Description as level1Desc,  l1.product_level_02,("+(dObj.isVerificationRequired()?selectPend +"l1.product_level_02 UNION ":"")+selectAppr+"l1.product_level_02 "+whereCondition+" l1.product_level_02) ) as level2Desc, l2.product_level_03,("+(dObj.isVerificationRequired()?selectPend +"l2.product_level_03 UNION ":"")+selectAppr+"l2.product_level_03 "+whereCondition+" l2.product_level_03) ) as level3Desc,l3.product_level_04,("+(dObj.isVerificationRequired()?selectPend +"l3.product_level_04 UNION ":"")+selectAppr+"l3.product_level_04 "+whereCondition+" l3.product_level_04) ) as level4Desc, l4.product_level_05,("+(dObj.isVerificationRequired()?selectPend +"l4.product_level_05 UNION ":"")+selectAppr+"l4.product_level_05 "+whereCondition+" l4.product_level_05) ) as level5Desc, "+
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_CODES TAppr,product_level_01 l1 Join product_level_02 l2 on l1.PRODUCT_LEVEL_02 =  l2.PRODUCT_LEVEL_02 Join product_level_03 l3 on l2.PRODUCT_LEVEL_03 =  l3.PRODUCT_LEVEL_03 Join product_level_04 l4 on l3.PRODUCT_LEVEL_04 =  l4.PRODUCT_LEVEL_04 join  product_attributes pa on l1.PRODUCT_LEVEL_01 = pa.PRODUCT_ATTRIBUTE " + 
			"Where TAppr.PRODUCT = ? and l1.product_level_01 = ?");

		String strQueryPend = new String("Select TPend.PRODUCT," +
			"TPend.PRODUCT_SHORT_DESC, TPend.PRODUCT_DESCRIPTION," +
			"TPend.PRODUCT_ATTRIBUTE_01,TPend.PRODUCT_ATTRIBUTE_02," +
			"TPend.PRODUCT_ATTRIBUTE_03,TPend.PRODUCT_ATTRIBUTE_04," +
			"TPend.PRODUCT_ATTRIBUTE_05,TPend.PRODUCT_ATTRIBUTE_06," +
			"TPend.PRODUCT_ATTRIBUTE_07,TPend.PRODUCT_ATTRIBUTE_08," +
			"TPend.PRODUCT_ATTRIBUTE_09,TPend.PRODUCT_ATTRIBUTE_10," +
			"TPend.PRODUCT_LEVEL_01, TPend.PRODUCT_SUPER_GROUP," +
			"TPend.PRODUCT_STATUS_NT, TPend.PRODUCT_STATUS," +
			"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"l1.product_level_01, pa.Product_Attr_Description as level1Desc,  l1.product_level_02,("+(dObj.isVerificationRequired()?selectPend +"l1.product_level_02 UNION ":"")+selectAppr+"l1.product_level_02 "+whereCondition+" l1.product_level_02) ) as level2Desc, l2.product_level_03,("+(dObj.isVerificationRequired()?selectPend +"l2.product_level_03 UNION ":"")+selectAppr+"l2.product_level_03 "+whereCondition+" l2.product_level_03) ) as level3Desc, l3.product_level_04,("+(dObj.isVerificationRequired()?selectPend +"l3.product_level_04 UNION ":"")+selectAppr+"l3.product_level_04 "+whereCondition+" l3.product_level_04) ) as level4Desc, l4.product_level_05,("+(dObj.isVerificationRequired()?selectPend +"l4.product_level_05 UNION ":"")+selectAppr+"l4.product_level_05 "+whereCondition+" l4.product_level_05) ) as level5Desc, "+
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_CODES_PEND TPend,product_level_01 l1 Join product_level_02 l2 on l1.PRODUCT_LEVEL_02 =  l2.PRODUCT_LEVEL_02 Join product_level_03 l3 on l2.PRODUCT_LEVEL_03 =  l3.PRODUCT_LEVEL_03 Join product_level_04 l4 on l3.PRODUCT_LEVEL_04 =  l4.PRODUCT_LEVEL_04 join  product_attributes pa on l1.PRODUCT_LEVEL_01 = pa.PRODUCT_ATTRIBUTE " + 
		    "Where TPend.PRODUCT = ? and l1.product_level_01 = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getProduct());	//[PRODUCT]
		objParams[1] = new String(dObj.getProductLevel01());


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
	protected List<ProductCodesVb> selectApprovedRecord(ProductCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<ProductCodesVb> doSelectPendingRecord(ProductCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "ProductCodes";
		serviceDesc = CommonUtils.getResourceManger().getString("productCodes");
		tableName = "PRODUCT_CODES";
		childTableName = "PRODUCT_CODES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected int getStatus(ProductCodesVb records){return records.getProductStatus();}

	@Override
	protected void setStatus(ProductCodesVb vObject,int status){vObject.setProductStatus(status);}

	@Override
	protected int doInsertionAppr(ProductCodesVb vObject){
		String query = "Insert Into PRODUCT_CODES( " + 
		"PRODUCT, PRODUCT_SHORT_DESC, PRODUCT_DESCRIPTION, PRODUCT_ATTRIBUTE_01, PRODUCT_ATTRIBUTE_02, " + 
			" PRODUCT_ATTRIBUTE_03, PRODUCT_ATTRIBUTE_04, PRODUCT_ATTRIBUTE_05, PRODUCT_ATTRIBUTE_06, " + 
			" PRODUCT_ATTRIBUTE_07, PRODUCT_ATTRIBUTE_08, PRODUCT_ATTRIBUTE_09, PRODUCT_ATTRIBUTE_10, " + 
			" PRODUCT_LEVEL_01, PRODUCT_SUPER_GROUP, PRODUCT_STATUS_NT, PRODUCT_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getProduct(), vObject.getProductShortDesc(), vObject.getProductDescription(),
			 vObject.getProductAttribute01(), vObject.getProductAttribute02(), vObject.getProductAttribute03(),
			 vObject.getProductAttribute04(), vObject.getProductAttribute05(), vObject.getProductAttribute06(),
			 vObject.getProductAttribute07(), vObject.getProductAttribute08(), vObject.getProductAttribute09(),
			 vObject.getProductAttribute10(), vObject.getProductLevel01(), vObject.getProductSuperGroup(),
			 vObject.getProductStatusNt(), vObject.getProductStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(ProductCodesVb vObject){
		String query = "Insert Into PRODUCT_CODES_PEND( " + 
		"PRODUCT, PRODUCT_SHORT_DESC, PRODUCT_DESCRIPTION, PRODUCT_ATTRIBUTE_01, PRODUCT_ATTRIBUTE_02, " + 
			" PRODUCT_ATTRIBUTE_03, PRODUCT_ATTRIBUTE_04, PRODUCT_ATTRIBUTE_05, PRODUCT_ATTRIBUTE_06, " + 
			" PRODUCT_ATTRIBUTE_07, PRODUCT_ATTRIBUTE_08, PRODUCT_ATTRIBUTE_09, PRODUCT_ATTRIBUTE_10, " + 
			" PRODUCT_LEVEL_01, PRODUCT_SUPER_GROUP, PRODUCT_STATUS_NT, PRODUCT_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getProduct(), vObject.getProductShortDesc(), vObject.getProductDescription(),
			 vObject.getProductAttribute01(), vObject.getProductAttribute02(), vObject.getProductAttribute03(),
			 vObject.getProductAttribute04(), vObject.getProductAttribute05(), vObject.getProductAttribute06(),
			 vObject.getProductAttribute07(), vObject.getProductAttribute08(), vObject.getProductAttribute09(),
			 vObject.getProductAttribute10(), vObject.getProductLevel01(), vObject.getProductSuperGroup(),
			 vObject.getProductStatusNt(), vObject.getProductStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(ProductCodesVb vObject){
		String query = "Insert Into PRODUCT_CODES_PEND( " + 
		"PRODUCT, PRODUCT_SHORT_DESC, PRODUCT_DESCRIPTION, PRODUCT_ATTRIBUTE_01, PRODUCT_ATTRIBUTE_02, " + 
			" PRODUCT_ATTRIBUTE_03, PRODUCT_ATTRIBUTE_04, PRODUCT_ATTRIBUTE_05, PRODUCT_ATTRIBUTE_06, " + 
			" PRODUCT_ATTRIBUTE_07, PRODUCT_ATTRIBUTE_08, PRODUCT_ATTRIBUTE_09, PRODUCT_ATTRIBUTE_10, " + 
			" PRODUCT_LEVEL_01, PRODUCT_SUPER_GROUP, PRODUCT_STATUS_NT, PRODUCT_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getProduct(), vObject.getProductShortDesc(), vObject.getProductDescription(), 
			 vObject.getProductAttribute01(), vObject.getProductAttribute02(), vObject.getProductAttribute03(), 
			 vObject.getProductAttribute04(), vObject.getProductAttribute05(), vObject.getProductAttribute06(), 
			 vObject.getProductAttribute07(), vObject.getProductAttribute08(), vObject.getProductAttribute09(), 
			 vObject.getProductAttribute10(), vObject.getProductLevel01(), vObject.getProductSuperGroup(), 
			 vObject.getProductStatusNt(), vObject.getProductStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(ProductCodesVb vObject){
		String query = "Update PRODUCT_CODES Set " + 
		"PRODUCT_SHORT_DESC = ?, PRODUCT_DESCRIPTION = ?, PRODUCT_ATTRIBUTE_01 = ?, PRODUCT_ATTRIBUTE_02 = ?, " + 
		" PRODUCT_ATTRIBUTE_03 = ?, PRODUCT_ATTRIBUTE_04 = ?, PRODUCT_ATTRIBUTE_05 = ?, PRODUCT_ATTRIBUTE_06 = ?, " + 
		" PRODUCT_ATTRIBUTE_07 = ?, PRODUCT_ATTRIBUTE_08 = ?, PRODUCT_ATTRIBUTE_09 = ?, PRODUCT_ATTRIBUTE_10 = ?, " + 
		" PRODUCT_LEVEL_01 = ?, PRODUCT_SUPER_GROUP = ?, PRODUCT_STATUS_NT = ?, PRODUCT_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where PRODUCT = ? ";

		Object args[] = {vObject.getProductShortDesc(), vObject.getProductDescription(),
		 vObject.getProductAttribute01(), vObject.getProductAttribute02(), vObject.getProductAttribute03(),
		 vObject.getProductAttribute04(), vObject.getProductAttribute05(), vObject.getProductAttribute06(),
		 vObject.getProductAttribute07(), vObject.getProductAttribute08(), vObject.getProductAttribute09(),
		 vObject.getProductAttribute10(), vObject.getProductLevel01(), vObject.getProductSuperGroup(),
		 vObject.getProductStatusNt(), vObject.getProductStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getProduct()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(ProductCodesVb vObject){
		String query = "Update PRODUCT_CODES_PEND Set " + 
		"PRODUCT_SHORT_DESC = ?, PRODUCT_DESCRIPTION = ?, PRODUCT_ATTRIBUTE_01 = ?, PRODUCT_ATTRIBUTE_02 = ?," +
		" PRODUCT_ATTRIBUTE_03 = ?, PRODUCT_ATTRIBUTE_04 = ?, PRODUCT_ATTRIBUTE_05 = ?, PRODUCT_ATTRIBUTE_06 = ?," +
		" PRODUCT_ATTRIBUTE_07 = ?, PRODUCT_ATTRIBUTE_08 = ?, PRODUCT_ATTRIBUTE_09 = ?, PRODUCT_ATTRIBUTE_10 = ?," +
		" PRODUCT_LEVEL_01 = ?, PRODUCT_SUPER_GROUP = ?, PRODUCT_STATUS_NT = ?, PRODUCT_STATUS = ?," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where PRODUCT = ? ";

		Object args[] = {vObject.getProductShortDesc(), vObject.getProductDescription(), 
		 vObject.getProductAttribute01(), vObject.getProductAttribute02(), vObject.getProductAttribute03(),
		 vObject.getProductAttribute04(), vObject.getProductAttribute05(), vObject.getProductAttribute06(), 
		 vObject.getProductAttribute07(), vObject.getProductAttribute08(), vObject.getProductAttribute09(), 
		 vObject.getProductAttribute10(), vObject.getProductLevel01(), vObject.getProductSuperGroup(), 
		 vObject.getProductStatusNt(), vObject.getProductStatus(), vObject.getRecordIndicatorNt(), 
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		 vObject.getProduct()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(ProductCodesVb vObject){
		String query = "Delete From PRODUCT_CODES Where " + 
		"PRODUCT = ? " ;

		Object args[] = {vObject.getProduct()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(ProductCodesVb vObject){
		String query = "Delete From PRODUCT_CODES_PEND Where " + 
		"PRODUCT = ? " ;

		Object args[] = {vObject.getProduct()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(ProductCodesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " PRODUCT:" + vObject.getProduct();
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
	protected String getAuditString(ProductCodesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getProduct() != null)
				strAudit.append(vObject.getProduct().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductShortDesc() != null)
				strAudit.append(vObject.getProductShortDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductDescription() != null)
				strAudit.append(vObject.getProductDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute01() != null)
				strAudit.append(vObject.getProductAttribute01().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute02() != null)
				strAudit.append(vObject.getProductAttribute02().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute03() != null)
				strAudit.append(vObject.getProductAttribute03().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute04() != null)
				strAudit.append(vObject.getProductAttribute04().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute05() != null)
				strAudit.append(vObject.getProductAttribute05().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute06() != null)
				strAudit.append(vObject.getProductAttribute06().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute07() != null)
				strAudit.append(vObject.getProductAttribute07().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute08() != null)
				strAudit.append(vObject.getProductAttribute08().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute09() != null)
				strAudit.append(vObject.getProductAttribute09().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute10() != null)
				strAudit.append(vObject.getProductAttribute10().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductLevel01() != null)
				strAudit.append(vObject.getProductLevel01().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductSuperGroup() != null)
				strAudit.append(vObject.getProductSuperGroup().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getProductStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getProductStatus());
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
	public ProductAttributesDao getProductAttributesDao() {
		return productAttributesDao;
	}
	public void setProductAttributesDao(ProductAttributesDao productAttributesDao) {
		this.productAttributesDao = productAttributesDao;
	}
	public ProductLevel01Dao getProductLevel01Dao() {
		return productLevel01Dao;
	}
	public void setProductLevel01Dao(ProductLevel01Dao productLevel01Dao) {
		this.productLevel01Dao = productLevel01Dao;
	}
	public ProductLevel02Dao getProductLevel02Dao() {
		return productLevel02Dao;
	}
	public void setProductLevel02Dao(ProductLevel02Dao productLevel02Dao) {
		this.productLevel02Dao = productLevel02Dao;
	}
	public ProductLevel03Dao getProductLevel03Dao() {
		return productLevel03Dao;
	}
	public void setProductLevel03Dao(ProductLevel03Dao productLevel03Dao) {
		this.productLevel03Dao = productLevel03Dao;
	}
	public ProductLevel04Dao getProductLevel04Dao() {
		return productLevel04Dao;
	}
	public void setProductLevel04Dao(ProductLevel04Dao productLevel04Dao) {
		this.productLevel04Dao = productLevel04Dao;
	}
	@Override	
	public ExceptionCode doRejectRecord(ProductCodesVb vObject)throws RuntimeCustomException {
		ProductCodesVb vObjectlocal = null;
		List<ProductCodesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		strErrorDesc  = "";
		strCurrentOperation = "Reject";
		try {
			if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 )
			    vObject.setRecordIndicator(0);
			    else
				   vObject.setRecordIndicator(-1);
			
			ProductAttributesVb dObj = new ProductAttributesVb();
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductAttributesVb> pList = (List<ProductAttributesVb>) getProductAttributesDao().getQueryPopupResults(dObj);
			for(ProductAttributesVb lObject : pList){
				ExceptionCode eCode = getProductAttributesDao().doRejectForTransaction(lObject);
					if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =eCode.getErrorMsg().trim().indexOf("Product Attributes - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("Product Attributes - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+eCode.getErrorMsg();
						}
						retVal = eCode.getErrorCode();
						return getResultObject(retVal);
					}
			}
			ProductLevelVb level01Vb = new ProductLevelVb();
			level01Vb.setRecordIndicator(4);
			level01Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductLevelVb> level01List = getProductLevel01Dao().getQueryPopupResults(level01Vb);
			for(ProductLevelVb lObject : level01List){
				ExceptionCode eCode  = getProductLevel01Dao().doRejectForTransaction(lObject);
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("Product Level 1 - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("Product Level 1 - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			ProductLevelVb level02Vb = new ProductLevelVb();
			level02Vb.setRecordIndicator(4);
			level02Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductLevelVb> level02List = getProductLevel02Dao().getQueryPopupResults(level02Vb);
			for(ProductLevelVb lObject : level02List){
				ExceptionCode eCode  = getProductLevel02Dao().doRejectForTransaction(lObject);
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("Product Level 2 - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("Product Level 2 - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			ProductLevelVb level03Vb = new ProductLevelVb();
			level03Vb.setRecordIndicator(4);
			level03Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductLevelVb> level03List = getProductLevel03Dao().getQueryPopupResults(level03Vb);
			for(ProductLevelVb lObject : level03List){
				ExceptionCode eCode  = getProductLevel03Dao().doRejectForTransaction(lObject);
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("Product Level 3 - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("Product Level 3 - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			ProductLevelVb level04Vb = new ProductLevelVb();
			level04Vb.setRecordIndicator(4);
			level04Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductLevelVb> level04List = getProductLevel04Dao().getQueryPopupResults(level04Vb);
			for(ProductLevelVb lObject : level04List){
				ExceptionCode eCode  = getProductLevel04Dao().doRejectForTransaction(lObject);
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("Product Level 4 - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("Product Level 4 - Reject - Failed -", "-");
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
			vObjectlocal = ((ArrayList<ProductCodesVb>)collTemp).get(0);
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
	public ExceptionCode doApproveRecord(ProductCodesVb vObject, boolean staticDelete) throws RuntimeCustomException {
		ProductCodesVb oldContents = null;
		ProductCodesVb vObjectlocal = null;
		List<ProductCodesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			ProductAttributesVb dObjVb = new ProductAttributesVb();
			ProductAttributeLevelsVb vObjectLevel = new ProductAttributeLevelsVb();
			dObjVb.setRecordIndicator(4);
			List<ProductAttributesVb> pList = (List<ProductAttributesVb>) getProductAttributesDao().getQueryPopupResults(dObjVb);
			if(pList!= null &&  !pList.isEmpty()){
				vObjectLevel.setProductAttributesList(pList);
				exceptionCode = getProductAttributesDao().doInsertUplRecord(vObjectLevel);
				for(ProductAttributesVb frlAttributesVb:pList){
					exceptionCode = getProductAttributesDao().doApproveRecord(frlAttributesVb,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Product Attributes - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Product Attributes - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						retVal = exceptionCode.getErrorCode();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			ProductLevelVb level01Vb = new ProductLevelVb();
			level01Vb.setRecordIndicator(4);
			level01Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductLevelVb> level01List = getProductLevel01Dao().getQueryPopupResults(level01Vb);
			for(ProductLevelVb lObject : level01List){
				ExceptionCode eCode  = getProductLevel01Dao().doApproveRecord(lObject,vObject.isStaticDelete());
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("Product Level 1 - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("Product Level 1 - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			ProductLevelVb level02Vb = new ProductLevelVb();
			level02Vb.setRecordIndicator(4);
			level02Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductLevelVb> level02List = getProductLevel02Dao().getQueryPopupResults(level02Vb);
			for(ProductLevelVb lObject : level02List){
				ExceptionCode eCode  = getProductLevel02Dao().doApproveRecord(lObject,vObject.isStaticDelete());
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("Product Level 2 - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("Product Level 2 - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			ProductLevelVb level03Vb = new ProductLevelVb();
			level03Vb.setRecordIndicator(4);
			level03Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductLevelVb> level03List = getProductLevel03Dao().getQueryPopupResults(level03Vb);
			for(ProductLevelVb lObject : level03List){
				ExceptionCode eCode  = getProductLevel03Dao().doApproveRecord(lObject,vObject.isStaticDelete());
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("Product Level 3 - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("Product Level 3 - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+eCode.getErrorMsg();
					}
					retVal = eCode.getErrorCode();
					return getResultObject(retVal);
				}
			}
			ProductLevelVb level04Vb = new ProductLevelVb();
			level04Vb.setRecordIndicator(4);
			level04Vb.setVerificationRequired(vObject.isVerificationRequired());
			List<ProductLevelVb> level04List = getProductLevel04Dao().getQueryPopupResults(level04Vb);
			for(ProductLevelVb lObject : level04List){
				ExceptionCode eCode  = getProductLevel04Dao().doApproveRecord(lObject,vObject.isStaticDelete());
				if (eCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =eCode.getErrorMsg().trim().indexOf("Product Level 4 - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+eCode.getErrorMsg().replaceFirst("Product Level 4 - Approve - Failed -", "-");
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

			vObjectlocal = ((ArrayList<ProductCodesVb>)collTemp).get(0);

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
				oldContents = ((ArrayList<ProductCodesVb>)collTemp).get(0);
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
