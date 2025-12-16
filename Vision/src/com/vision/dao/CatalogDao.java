package com.vision.dao;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.StringEscapeUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.CatalogVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.MagnifierResultVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.RCColumnsVb;
import com.vision.vb.RCReleationsVb;
import com.vision.vb.RCReportFieldsVb;
import com.vision.vb.RCReportVb;
import com.vision.vb.RCTreeVb;
import com.vision.vb.VcQueriesSrcVb;

public class CatalogDao extends AbstractDao<CatalogVb> {

	@Override
	protected void setServiceDefaults(){
		serviceName = "Catalog";
		serviceDesc = "Catalog";
		tableName = "VISION_CATALOG";
		childTableName = "VISION_CATALOG";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<CatalogVb> getAvailableCatalogs(){
		setServiceDefaults();
		String query = new String("SELECT CATALOG_ID, CATALOG_DESC FROM VISION_CATALOG WHERE VC_STATUS = 0 ORDER BY CATALOG_ID");
		try
		{
			setServiceDefaults();
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					List<CatalogVb> lResult = new ArrayList<CatalogVb>();
					while(rs.next()){
						CatalogVb currentParent = new CatalogVb();
						currentParent.setCatalogueId(rs.getString("CATALOG_ID"));
						currentParent.setCatalogueDescription(rs.getString("CATALOG_DESC"));
						lResult.add(currentParent);
					}
					return lResult;
				}
			};
			return (List<CatalogVb>)getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public Map<String,List<RCReportVb>> getAllReportsForUser(){
		setServiceDefaults();
		String query = new String("SELECT CATALOG_ID, REPORT_ID, REPORT_DESCRIPTION, " +
				"USER_ID, REPORT_QUERY, QUERY_TYPE FROM VC_REPORT_DEFS WHERE USER_ID = ? AND VRD_STATUS = 0 ORDER BY CATALOG_ID, REPORT_ID");
		try
		{
			setServiceDefaults();
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					Map<String,List<RCReportVb>> lResult = new HashMap<String,List<RCReportVb>>();
					while(rs.next()){
						RCReportVb currentParent = new RCReportVb();
						currentParent.setCatalogueId(rs.getString("CATALOG_ID"));
						currentParent.setReportId(rs.getString("REPORT_ID"));
						currentParent.setReportName(rs.getString("REPORT_ID"));
						currentParent.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
						currentParent.setUserId(rs.getString("USER_ID"));
						currentParent.setQueryString(rs.getString("REPORT_QUERY"));
						currentParent.setQueryType(rs.getString("QUERY_TYPE"));
						if(lResult.get(currentParent.getCatalogueId()) == null){
							lResult.put(currentParent.getCatalogueId(), new ArrayList<RCReportVb>(0));
						}
						lResult.get(currentParent.getCatalogueId()).add(currentParent);
					}
					return lResult;
				}
			};
			Long args[] = new Long[1];
			args[0] = intCurrentUserId;
			return (Map<String,List<RCReportVb>>)getJdbcTemplate().query(query,args, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public List<RCReportVb> getavailableActiveReportsForUser(CatalogVb catalogVb){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer query = new StringBuffer("SELECT distinct t2.report_id SCHEDULE_REPORT_ID, t1.CATALOG_ID, t1.REPORT_ID, t1.REPORT_DESCRIPTION, t1.USER_ID, t1.REPORT_QUERY, t1.QUERY_TYPE "
				+ "FROM VC_REPORT_DEFS t1 "
				+ "LEFT JOIN cATALOG_SCHEDULE t2 ON t1.REPORT_ID = t2.REPORT_ID ");
		
		if(ValidationUtil.isValid(catalogVb.getVerifierName())){
			params.addElement("%" + catalogVb.getVerifierName().toUpperCase() + "%");
			CommonUtils.addToQuery(" t1.USER_ID = "+intCurrentUserId+" AND VRD_STATUS = 0 " +
			"AND t1.CATALOG_ID = "+catalogVb.getCatalogueId()+" AND (UPPER(t1.REPORT_ID) LIKE ? OR UPPER(t1.REPORT_DESCRIPTION) LIKE ?)", query);
		}else{
			CommonUtils.addToQuery(" t1.USER_ID = "+intCurrentUserId+" AND VRD_STATUS = 0 AND t1.CATALOG_ID = "+catalogVb.getCatalogueId()+"", query);
		}
		
		String orderBy = " ORDER BY CATALOG_ID, REPORT_ID ";
		try
		{
			setServiceDefaults();
			return (java.util.ArrayList)getQueryPopupResults(catalogVb, null, query, "", orderBy, params, getRowMapperSearch());
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error(((query == null) ? "strBuf query is Null" : query.toString()));
			if (params != null)
				for (int i = 0; i < params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	@SuppressWarnings("rawtypes")
	protected RowMapper getRowMapperSearch() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				RCReportVb currentParent = new RCReportVb();
				if(rs.getString("SCHEDULE_REPORT_ID") != null){
					currentParent.setNewHeaderMethod(true);
				}
				currentParent.setCatalogueId(rs.getString("CATALOG_ID"));
				currentParent.setReportId(rs.getString("REPORT_ID"));
				currentParent.setReportName(rs.getString("REPORT_ID"));
				currentParent.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				currentParent.setUserId(rs.getString("USER_ID"));
				currentParent.setQueryString(rs.getString("REPORT_QUERY"));
				currentParent.setQueryType(rs.getString("QUERY_TYPE"));
				return currentParent;
			}
		};
		return mapper;
	}

	public Map<String,List<RCReportFieldsVb>> getReportFields(CatalogVb catalogVb){
		setServiceDefaults();	
		String query = new String(" SELECT "+
				" VCRF.CATALOG_ID, VCRF.TABLE_ID, VCC.JOIN_CONDITION,VCC.COL_ID,VCRD.USER_ID, VCRF.REPORT_ID, VCRF.COL_NAME, VCRF.ALIAS, "+
				" VCRF.OPERATOR, VCRF.DISPLAY_FLAG, VCRF.SORT_TYPE, VCRF.SORT_ORDER, VCRF.AGG_FUNCTION, VCRF.CONDITION_OPERATOR, "+
				" VCRF.VALUE_1, VCRF.VALUE_2, VCRF.GROUP_BY, VCRF.COL_TYPE, VCRF.COL_DISPLAY_TYPE, VCRF.FORMAT_TYPE_NT, VCRF.FORMAT_TYPE, "+
				" VCRF.RECORD_INDICATOR_NT, VCRF.RECORD_INDICATOR, VCRF.VRF_STATUS_NT, VCRF.VRF_STATUS, VCRF.MAKER, VCRF.VERIFIER, "+
				" VCRF.INTERNAL_STATUS, VCRF.DATE_LAST_MODIFIED, VCRF.DATE_CREATION, VCRF.COL_ID , "+
				" VCT.TABLE_NAME, VCT.ALIAS_NAME TABLE_ALIAS_NAME, VCC.COL_TYPE, "+
				" VCC.MAG_ENABLE_FLAG, VCC.MAG_TYPE, VCC.INCLUDE_GROUP_COL, "+
				" VCC.MAG_DEFAULT, VCC.MAG_QUERY "+
				   " FROM    VC_REPORT_FIELDS VCRF "+
				           " JOIN "+
				           " VC_REPORT_DEFS VCRD "+
				        " ON     VCRF.REPORT_ID = VCRD.REPORT_ID "+
				           " AND VCRD.CATALOG_ID = VCRF.CATALOG_ID "+
				           " AND VCRD.USER_ID = VCRF.USER_ID "+
				        " JOIN "+
				           " VC_COLUMNS VCC "+
				        " ON     VCRF.CATALOG_ID = VCC.CATALOG_ID "+
				           " AND VCRF.TABLE_ID = VCC.TABLE_ID "+
				           " AND VCRF.COL_NAME = VCC.COL_NAME "+
				        " JOIN "+
				           " VC_TREE VCT "+
				        " ON     VCRF.CATALOG_ID = VCT.CATALOG_ID "+
				           " AND VCRF.TABLE_ID = VCT.TABLE_ID "+
				  " WHERE     VCRD.VRD_STATUS = 0 "+
				        " AND VCC.VCC_STATUS = 0 "+
				        " AND VCT.VCT_STATUS = 0 "+
				        " AND VCRD.USER_ID = ? "+
				        " AND VCRD.CATALOG_ID = ? "+
				" ORDER BY VCRF.COL_ID, VCRF.REPORT_ID ");
		try{
			setServiceDefaults();
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					Map<String,List<RCReportFieldsVb>> lResult = new HashMap<String,List<RCReportFieldsVb>>();
					while(rs.next()){
						RCReportFieldsVb currentParent = new RCReportFieldsVb();
						currentParent.setCatalogId(rs.getString("CATALOG_ID"));
						currentParent.setReportId(rs.getString("REPORT_ID"));
						currentParent.setUserId(rs.getString("USER_ID"));
						currentParent.setTabelId(rs.getString("TABLE_ID"));
						currentParent.setColId(rs.getString("COL_ID"));
						currentParent.setColName(rs.getString("COL_NAME"));						
						currentParent.setAlias(getValue(rs.getString("ALIAS")));
						currentParent.setColType(rs.getString("COL_TYPE"));
						currentParent.setJoinCondition(rs.getString("JOIN_CONDITION"));
						currentParent.setDisplayFlag(rs.getString("DISPLAY_FLAG"));
						currentParent.setConditionOperator(getValue(rs.getString("OPERATOR")));
						currentParent.setSortType(getValue(rs.getString("SORT_TYPE")));							
						currentParent.setSortOrder(getValue(rs.getString("SORT_ORDER")));
						currentParent.setAggFunction(getValue(rs.getString("AGG_FUNCTION")));
						currentParent.setOperator(getValue(rs.getString("CONDITION_OPERATOR")));
						currentParent.setValue1(getValue(rs.getString("VALUE_1")));
						currentParent.setValue2(getValue(rs.getString("VALUE_2")));
						currentParent.setGroupBy(getValue(rs.getString("GROUP_BY")));
						if(ValidationUtil.isValid(rs.getString("FORMAT_TYPE"))){
							currentParent.setFormatType(rs.getInt("FORMAT_TYPE"));
						}
						currentParent.setColDisplayType(getValue(rs.getString("COL_DISPLAY_TYPE")));
						if(lResult.get(currentParent.getReportId()) == null){
							lResult.put(currentParent.getReportId(), new ArrayList<RCReportFieldsVb>(0));
						}
						currentParent.setColType(rs.getString("COL_TYPE"));
						//currentParent.setColExpressionType(rs.getString("COL_EXPERSSION_TYPE"));
						currentParent.setMagEnableFlag(rs.getString("MAG_ENABLE_FLAG"));
						currentParent.setMagType(rs.getString("MAG_TYPE"));
						currentParent.setMagDefault(rs.getString("MAG_DEFAULT"));
						currentParent.setMagQuery(rs.getString("MAG_QUERY"));
						currentParent.setIncludeGroupCol(rs.getString("INCLUDE_GROUP_COL"));

						/*currentParent.setMagDisplayColumn(rs.getString("MAG_DISPLAY_COLUMN"));
						currentParent.setMagUseColumn(rs.getString("MAG_USE_COLUMN"));
						String tblAliasName = ValidationUtil.isValid(rs.getString("TABLE_ALIAS_NAME"))?rs.getString("TABLE_ALIAS_NAME"):rs.getString("TABLE_NAME"); 
						if("D".equalsIgnoreCase(currentParent.getColType())){
							if("DBSQL".equalsIgnoreCase(currentParent.getColExpressionType())){
								currentParent.setSubQueryColumns(getUniqueSubQueryColumns(currentParent.getJoinCondition(),tblAliasName));
							}else{
								currentParent.setSubQueryColumns(currentParent.getJoinCondition());
							}
						}
						currentParent.setTableSourceType(rs.getString("TABLE_SOURCE_TYPE"));
						currentParent.setQueryId(rs.getString("QUERY_ID"));*/
						
						lResult.get(currentParent.getReportId()).add(currentParent);
					}
					return lResult;
				}
			};
			/*String query = new String("select VCRF.* FROM VC_Report_Fields VCRF " +
				"JOIN VC_REPORT_DEFS VCRD ON VCRF.REPORT_ID = VCRD.REPORT_ID AND VCRD.CATALOG_ID=VCRF.CATALOG_ID AND VCRD.USER_ID =  VCRF.USER_ID " +
				"WHERE VCRD.VRD_STATUS=0 AND VCRD.USER_ID = ? AND VCRD.CATALOG_ID = ? ORDER BY VCRF.COL_ID, VCRF.REPORT_ID");
		try1
		{
			setServiceDefaults();
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					Map<String,List<RCReportFieldsVb>> lResult = new HashMap<String,List<RCReportFieldsVb>>();
					while(rs.next()){
						RCReportFieldsVb currentParent = new RCReportFieldsVb();
						currentParent.setCatalogId(rs.getString("CATALOG_ID"));
						currentParent.setReportId(rs.getString("REPORT_ID"));
						currentParent.setUserId(rs.getString("USER_ID"));
						currentParent.setTabelId(rs.getString("TABLE_ID"));
						currentParent.setColId(rs.getString("COL_ID"));
						currentParent.setColName(rs.getString("COL_NAME"));						
						currentParent.setAlias(getValue(rs.getString("ALIAS")));
						currentParent.setColType(rs.getString("COL_TYPE"));
						currentParent.setJoinCondition(rs.getString("JOIN_CONDITION"));
						currentParent.setDisplayFlag(rs.getString("DISPLAY_FLAG"));
						currentParent.setConditionOperator(getValue(rs.getString("OPERATOR")));
						currentParent.setSortType(getValue(rs.getString("SORT_TYPE")));							
						currentParent.setSortOrder(getValue(rs.getString("SORT_ORDER")));
						currentParent.setAggFunction(getValue(rs.getString("AGG_FUNCTION")));
						currentParent.setOperator(getValue(rs.getString("CONDITION_OPERATOR")));
						currentParent.setValue1(getValue(rs.getString("VALUE_1")));
						currentParent.setValue2(getValue(rs.getString("VALUE_2")));
						currentParent.setGroupBy(getValue(rs.getString("GROUP_BY")));
						if(ValidationUtil.isValid(rs.getString("FORMAT_TYPE"))){
							currentParent.setFormatType(rs.getInt("FORMAT_TYPE"));
						}
						currentParent.setColDisplayType(getValue(rs.getString("COL_DISPLAY_TYPE")));
						if(lResult.get(currentParent.getReportId()) == null){
							lResult.put(currentParent.getReportId(), new ArrayList<RCReportFieldsVb>(0));
						}
						lResult.get(currentParent.getReportId()).add(currentParent);
					}
					return lResult;
				}
			};
	*/
			Object args[] = new Object[2];
			args[0] = intCurrentUserId;
			args[1] = catalogVb.getCatalogueId();
			return (Map<String,List<RCReportFieldsVb>>)getJdbcTemplate().query(query,args, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	private String getValue(String source){
		return ValidationUtil.isValid(source)? source :""; 
	}
	public List<Object> getReportDataAsXMLString(PromptTreeVb promptTree, final List<RCReportFieldsVb> reportFields, final String[] colTypebasket) {
		String query = "";
		try{
			query = "SELECT COUNT(1) FROM "+promptTree.getTableName();
			promptTree.setTotalRows(getJdbcTemplate().queryForLong(query));
			query = "SELECT TOP(101) * FROM "+promptTree.getTableName()+"";
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					StringBuffer lResult = new StringBuffer("");
					lResult.append("<tableData>");
					ResultSetMetaData metadata = rs.getMetaData();
					List<ColumnHeadersVb> columnHeaders = new ArrayList<ColumnHeadersVb>(metadata.getColumnCount());
					for(int i=1;i<= metadata.getColumnCount(); i++){
						ColumnHeadersVb columnHeader = new ColumnHeadersVb(); 
						columnHeader.setCaption(metadata.getColumnLabel(i));
						if(reportFields != null && !reportFields.isEmpty()){
							for(RCReportFieldsVb rCReportFieldsVb: reportFields){
								if(ValidationUtil.isValid(rCReportFieldsVb.getAlias())){
									if(columnHeader.getCaption().equalsIgnoreCase(rCReportFieldsVb.getAlias())){
										columnHeader.setColType(rCReportFieldsVb.getColDisplayType());
									}
								}else{
									if(columnHeader.getCaption().equalsIgnoreCase(rCReportFieldsVb.getColName())){
										columnHeader.setColType(rCReportFieldsVb.getColDisplayType());
									}	
								}
							}
						}else{
							switch(metadata.getColumnType(i)){
							case  -9: case  -7: case  -6: case  5: case  -5: case  4: case  3: case  2: 
								case  6: case  7: case  8: case 12:
									if(ValidationUtil.isValid(colTypebasket) && colTypebasket.length > 0){
										int j=i-1;
										if(ValidationUtil.isValid(colTypebasket[j])){
											columnHeader.setColType(colTypebasket[j]);
										}else{
											 columnHeader.setColType("T");
										}
									}else{
										if("VARCHAR".equalsIgnoreCase(metadata.getColumnTypeName(i).toUpperCase()) 
												|| "DATE".equalsIgnoreCase(metadata.getColumnTypeName(i).toUpperCase())){
											columnHeader.setColType("T");
										}else if("NVARCHAR".equalsIgnoreCase(metadata.getColumnTypeName(i).toUpperCase())){
											columnHeader.setColType("N");
										}else{
											if(metadata.getColumnType(i) == 2 && "NUMERIC".equalsIgnoreCase(metadata.getColumnTypeName(i).toUpperCase()))
												columnHeader.setColType("N");
											else
												columnHeader.setColType("T");
										}
									}
									break;
								default: columnHeader.setColType("T");
							}
						}
						columnHeaders.add(columnHeader);
					}
					while(rs.next()){
						lResult.append("<tableRow>");
						for(ColumnHeadersVb columnHeader:columnHeaders){
							String value = rs.getString(columnHeader.getCaption());
							if(value == null) value="";
							lResult.append("<").append(columnHeader.getCaption()).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(columnHeader.getCaption()).append(">");
						}
						lResult.append("</tableRow>");
					}
					lResult.append("</tableData>");
					List<Object> result = new ArrayList<Object>(2);
					result.add(columnHeaders);
					result.add(lResult.toString());
					return result;
				}
			};
			return (List<Object>)getJdbcTemplate().query(query, mapper);
		}catch(BadSqlGrammarException ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException( "","", ex.getSQLException())); 
			if(strErrorDesc.contains("Invalid object name 'TEMP_RS")){
				strErrorDesc ="=Unable to perform the requested operation, please try again later.["+strErrorDesc+"]";
			}
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = ex.getMessage(); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	
	public String getCompleteReportDataAsXMLString(PromptTreeVb promptTree,final List<ColumnHeadersVb> columnHeaders, 
			long minRow, long maxRows) {
		String query = "";
		try{
			query = "SELECT T2.* FROM (SELECT ROW_NUMBER() OVER (ORDER BY (select 1) ) as SEQ_VC_SEQ, T1.* FROM "+promptTree.getTableName()+" T1 ) T2 where "
				+ " SEQ_VC_SEQ > " + String.valueOf(minRow) + " AND SEQ_VC_SEQ <= " +String.valueOf(maxRows);
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					StringBuffer lResult = new StringBuffer("");
					lResult.append("<tableData>");
					while(rs.next()){
						lResult.append("<tableRow>");
						for(ColumnHeadersVb columnHeader:columnHeaders){
							String value = rs.getString(columnHeader.getCaption());
							if(value == null) value="";
							lResult.append("<").append(columnHeader.getCaption()).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(columnHeader.getCaption()).append(">");
						}
						lResult.append("</tableRow>");
					}
					lResult.append("</tableData>");
					return lResult.toString();
				}
			};
			return (String)getJdbcTemplate().query(query, mapper);
		}catch(BadSqlGrammarException ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException( "","", ex.getSQLException())); 
			if(strErrorDesc.contains("Invalid object name 'TEMP_RS")){
				strErrorDesc ="=Unable to perform the requested operation, please try again later.["+strErrorDesc+"]";
			}
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = ex.getMessage(); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	public List<RCTreeVb> getAvailableActiveCatalogTables(CatalogVb catalogVb){
		setServiceDefaults();
		//Can change this method to get all fields.
		String query = new String("SELECT * FROM VC_TREE WHERE VCT_STATUS = 0 AND CATALOG_ID = ? ORDER BY CATALOG_ID, TABLE_ID");
		try
		{
			setServiceDefaults();
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					List<RCTreeVb> lResult = new ArrayList<RCTreeVb>(rs.getFetchSize());
					while(rs.next()){
						RCTreeVb currentParent = new RCTreeVb();
						currentParent.setCatalogId(rs.getString("CATALOG_ID"));
						currentParent.setTableId(rs.getString("TABLE_ID"));
						currentParent.setTableName(rs.getString("TABLE_NAME"));
						currentParent.setAlias(rs.getString("ALIAS_NAME"));
						currentParent.setBaseTableFlag(rs.getString("BASE_TABLE_FLAG"));
						currentParent.setCountryFlag(rs.getString("COUNTRY_FLAG"));
						currentParent.setLeBookFlag(rs.getString("LE_BOOK_FLAG"));
						currentParent.setLegalVehiclesFlag(rs.getString("LEGAL_VEHICLES_FLAG"));
						currentParent.setRegionProvinceFlag(rs.getString("REGION_PROVINCE_FLAG"));
						currentParent.setBusinessGroupFlag(rs.getString("BUSINESS_GROUP_FLAG"));
						currentParent.setProductSuperGroupFlag(rs.getString("PRODUCT_SUPER_GROUP_FLAG")); 
						currentParent.setSbuCodeFlag(rs.getString("SBU_CODE_FLAG"));
						currentParent.setOucAttributeFlag(rs.getString("OUC_ATTRIBUTE_FLAG"));
						currentParent.setProductAttributeFlag(rs.getString("PRODUCT_ATTRIBUTE_FLAG"));
						currentParent.setAccountOfficerFlag(rs.getString("ACCOUNT_OFFICER_FLAG"));
						lResult.add(currentParent);
					}
					return lResult;
				}
			};
			Object[] args = {catalogVb.getCatalogueId()};
			return (List<RCTreeVb>)getJdbcTemplate().query(query, args, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public Map<String,List<RCColumnsVb>> getAvailableActiveCatalogTablesColumns(CatalogVb catalogVb){
		setServiceDefaults();
		//Can change this method to get all fields.
				String query = new String("SELECT VCC.CATALOG_ID,VCC.TABLE_ID,VCC.COL_NAME, VCC.ALIAS_NAME, VCC.COL_ID,VCC.COL_DISPLAY_TYPE, " +
						"VCC.COL_TYPE,VCC.JOIN_CONDITION,VCT.TABLE_NAME, VCC.FORMAT_TYPE_NT, VCC.FORMAT_TYPE, " +
						"VCC.MAG_ENABLE_FLAG, VCC.MAG_TYPE,  VCC.MAG_DEFAULT, VCC.MAG_QUERY,VCC.INCLUDE_GROUP_COL,  " +
						" VCT.ALIAS_NAME TABLE_ALIAS_NAME " +
						"FROM VC_COLUMNS VCC JOIN VC_TREE VCT " +
						"ON VCT.CATALOG_ID = VCC.CATALOG_ID AND VCT.TABLE_ID = VCC.TABLE_ID " +
						"WHERE VCC.VCC_STATUS = 0 AND VCC.CATALOG_ID = ? ORDER BY VCC.CATALOG_ID, VCC.TABLE_ID, VCC.COL_ID");
				
		try
		{
			setServiceDefaults();
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					Map<String,List<RCColumnsVb>> lResult = new HashMap<String,List<RCColumnsVb>>();
					while(rs.next()){
						RCColumnsVb currentParent = new RCColumnsVb();
						currentParent.setCatalogId(rs.getString("CATALOG_ID"));
						currentParent.setTableId(rs.getString("TABLE_ID"));
						currentParent.setTableName(rs.getString("TABLE_NAME"));
						//using Col name for Table Name to display in Tree
						if(rs.getString("ALIAS_NAME") == null){
							currentParent.setAlias(rs.getString("COL_NAME"));
						}else{
							currentParent.setAliasRequired(true);
							currentParent.setAlias(rs.getString("ALIAS_NAME")); 
						}
						currentParent.setColName(rs.getString("COL_NAME"));
						currentParent.setColId(rs.getString("COL_ID"));
						currentParent.setColDisplayType(rs.getString("COL_DISPLAY_TYPE"));
						currentParent.setColType(rs.getString("COL_TYPE"));						
						currentParent.setJoinCondition(rs.getString("JOIN_CONDITION"));
						currentParent.setFormatTypeNt(rs.getInt("FORMAT_TYPE_NT"));
						if(ValidationUtil.isValid(rs.getString("FORMAT_TYPE"))){
							currentParent.setFormatType(rs.getInt("FORMAT_TYPE"));
						}
						if(lResult.get(currentParent.getTableId()) == null){
							lResult.put(currentParent.getTableId(), new ArrayList<RCColumnsVb>(0));
						}
						lResult.get(currentParent.getTableId()).add(currentParent);
						
						currentParent.setMagEnableFlag(rs.getString("MAG_ENABLE_FLAG"));
						currentParent.setMagType(rs.getString("MAG_TYPE"));
						currentParent.setIncludeGroupCol(rs.getString("INCLUDE_GROUP_COL"));
						currentParent.setMagDefault(rs.getString("MAG_DEFAULT"));
						currentParent.setMagQuery(rs.getString("MAG_QUERY"));
						
					}
					return lResult;
				}
			};
			Object[] args = {catalogVb.getCatalogueId()};
			return (Map<String,List<RCColumnsVb>>)getJdbcTemplate().query(query, args, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public List<RCReleationsVb> getTableReleations(CatalogVb catalogVb){
		setServiceDefaults();
		//Can change this method to get all fields.
		String query = new String("SELECT * FROM VC_RELATIONS WHERE CATALOG_ID = ? ORDER BY CATALOG_ID, FROM_TABLE_ID, TO_TABLE_ID");
		try
		{
			setServiceDefaults();
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					List<RCReleationsVb> lResult = new ArrayList<RCReleationsVb>();
					while(rs.next()){
						RCReleationsVb currentParent = new RCReleationsVb();
						currentParent.setCatalogId(rs.getString("CATALOG_ID"));
						currentParent.setFromTableId(rs.getString("FROM_TABLE_ID"));
						currentParent.setToTableId(rs.getString("TO_TABLE_ID"));
						currentParent.setJoinTypeNt(rs.getInt("JOIN_TYPE_NT"));
						currentParent.setJoinType(rs.getInt("JOIN_TYPE"));
						currentParent.setJoinString1(rs.getString("JOIN_STRING_1"));
						currentParent.setJoinString2(rs.getString("JOIN_STRING_2"));
						currentParent.setJoinString3(rs.getString("JOIN_STRING_3"));
						currentParent.setJoinString4(rs.getString("JOIN_STRING_4"));
						currentParent.setJoinString5(rs.getString("JOIN_STRING_5"));
						currentParent.setFilterCondition1(rs.getString("FILTER_CONDITION_1"));
						currentParent.setFilterCondition2(rs.getString("FILTER_CONDITION_2"));
						currentParent.setFilterCondition3(rs.getString("FILTER_CONDITION_3"));
						currentParent.setFilterCondition4(rs.getString("FILTER_CONDITION_4"));
						currentParent.setFilterCondition5(rs.getString("FILTER_CONDITION_5"));
						lResult.add(currentParent);
					}
					return lResult;
				}
			};
			Object[] args = {catalogVb.getCatalogueId()};
			return (List<RCReleationsVb>)getJdbcTemplate().query(query, args, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public void callProcToCleanUpTables(RCReportVb vObj) {
		Connection con = null;
		CallableStatement cs =  null;
		try{
			con = getConnection();
			cs = con.prepareCall("{call PR_RS_CLEANUP(?, ?, ?, ?, ?)}");
	        cs.setString(1, String.valueOf(intCurrentUserId));//Report Id
	        cs.setString(2, vObj.getSessionId());//Group Report Id
	        cs.setString(3, vObj.getReportId());//Group Report Id
	        cs.registerOutParameter(4, java.sql.Types.VARCHAR);//Chart type list
	        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status 
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
			/*ResultSet rs = cs.executeQuery();*/
	        cs.execute();
		}catch(Exception ex){
			ex.printStackTrace();
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
	 public static int getRandomNumber(int min, int max) {
		    int randomNum =  min + (int)(Math.random() * ((max - min) + 1));
		    return randomNum;
		}
	public static String generateRandomNumberForCatalogReport(){
 	/* This method will return a random number of length 5 as string */
		try{
			String sessionId1 = String.valueOf(System.currentTimeMillis());
			int randNum = getRandomNumber(0,4);
			/* Following disabled code will delay the process for the random number of seconds */
			TimeUnit.SECONDS.sleep(randNum);
			String sessionId2 = String.valueOf(System.currentTimeMillis());
			char[] randomArray = sessionId1.toCharArray();
			int index=getRandomNumber(0,4);
			int randomCount = 0;
			int[] randomArrIndex = new int[5];
			while(index<sessionId2.length()){
				randomArray[index] = sessionId2.charAt(index);
				if(randomCount<5){
					randomArrIndex[randomCount] = getRandomNumber(0,index);
					randomCount++;
				}
				index+=2;
			}
			randomCount=0;
			StringBuffer returnStr = new StringBuffer("");
			while(randomCount<5){
				returnStr.append(String.valueOf(randomArray[randomArrIndex[randomCount]]));
				randomCount++;
			}
			return returnStr.toString();
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}

	public PromptTreeVb createTempTableWithQuery(RCReportVb rcReportVb, boolean intoCheck){
		StringBuilder query = new StringBuilder(); 
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		strCurrentOperation = "Query";
		strApproveOperation = "Query";
		try{
			StringBuilder tableName = new StringBuilder();
			tableName.append(" TEMP_RS_").append(rcReportVb.getSessionId()).append("_1");
			//tableName.append(" TEMP_RS_").append(generateRandomNumberForCatalogReport()).append("_1");

			try{
				logger.info("**START********** ["+tableName+"]");

				logger.info("Temp Table Drop["+tableName+"] ");
				getJdbcTemplate().execute("DROP TABLE "+tableName+" PURGE");
			}catch(Exception e){}

			/*query.append("CREATE TABLE ").append(tableName).append(" AS ").append(rcReportVb.getQueryString());
			promptTreeVb.setSessionId(rcReportVb.getSessionId());
			promptTreeVb.setReportId(rcReportVb.getReportId());
			promptTreeVb.setTableName(tableName.toString());
			ValidationUtil.reverseHtmlCompliantStringToStandardString(String.valueOf(query));
		*/
			/*String tempQuery=rcReportVb.getQueryString();
			String part[]=tempQuery.split(" FROM ");
			String part1=part[0];
			String part2=part[1];
			query.append(part1).append(" INTO ").append(tableName).append(" FROM ").append(part2);*/
			
			
			String myWord = rcReportVb.getQueryString();
			String toReplace = " FROM ";
			String replacement = " INTO "+tableName+" FROM ";

					int start = 0;
					   
					if(intoCheck == false){
						start = myWord.indexOf(toReplace);
					}else{
						start =myWord.lastIndexOf(toReplace);
					}
					
					   StringBuilder builder = new StringBuilder();

					builder.append(myWord.substring(0, start));

					builder.append(replacement);

					builder.append(myWord.substring(start + toReplace.length()));

			
			String queryFormation  =builder.toString();
			if(queryFormation.contains(" ASC")){
				queryFormation = queryFormation.replaceAll(" ASC", "");
				queryFormation = queryFormation +" OFFSET 0 row";
			}
			System.out.println("Catalog Query :"+queryFormation.toString());
			logger.info("Catalog Query :"+queryFormation.toString());
			getJdbcTemplate().execute(queryFormation.toString());
			promptTreeVb.setSessionId(rcReportVb.getSessionId());
			promptTreeVb.setReportId(rcReportVb.getReportId());
			promptTreeVb.setTableName(tableName.toString());
			logger.info("**END********** ["+tableName+"]");
			return promptTreeVb;
		}catch(BadSqlGrammarException ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException( "","", ex.getSQLException())); 
			logger.info("Catalog TESTTTTQuery :");
			if(strErrorDesc.contains("Incorrect syntax near the keyword 'INTO'")){
				 promptTreeVb = createTempTableWithQuery(rcReportVb, false);
				 return promptTreeVb;
			}
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(DataIntegrityViolationException ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException("","", new SQLException(ex)));
			logger.info("Catalog TESTTTTQuery			111 :");
			if(strErrorDesc.contains("Incorrect syntax near the keyword 'INTO'")){
				promptTreeVb = createTempTableWithQuery(rcReportVb, false);
				return promptTreeVb;
			}
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = ex.getMessage(); 
			logger.info("Catalog TESTTTTQuery2222 :");
			if(strErrorDesc.contains("Incorrect syntax near the keyword 'INTO'")){
				promptTreeVb = createTempTableWithQuery(rcReportVb, false);
				return promptTreeVb;
			}
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	@Transactional
	public ExceptionCode saveOrUpdate(RCReportVb rcReportVb) {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Save";
		strErrorDesc  = "";
		strCurrentOperation = "Save";
		setServiceDefaults();
		try {
			if(ValidationUtil.isValid(rcReportVb.getReportId())){
				//Update
				rcReportVb.setRecordIndicator(Constants.STATUS_ZERO);
				rcReportVb.setMaker(getIntCurrentUserId());
				rcReportVb.setVerifier(getIntCurrentUserId());
				rcReportVb.setRecordIndicatorNt(7);
				rcReportVb.setVrdStatusNt(1);
				rcReportVb.setVrdStatus(0);
				retVal = doUpdateReport(rcReportVb);
				if (retVal != Constants.SUCCESSFUL_OPERATION && "D".equalsIgnoreCase(rcReportVb.getQueryType())){
					rcReportVb.setQueryType("C");
					doDeleteReportByUserIdReportIdCatalogId(rcReportVb);
					retVal = doInsertionReport(rcReportVb);
				}
			}else{
				//Insert
				rcReportVb.setReportId(getMaxOfReportNamePerUser(rcReportVb.getCatalogueId(),intCurrentUserId));
				rcReportVb.setRecordIndicator(Constants.STATUS_ZERO);
				rcReportVb.setMaker(getIntCurrentUserId());
				rcReportVb.setVerifier(getIntCurrentUserId());
				rcReportVb.setRecordIndicatorNt(7);
				rcReportVb.setVrdStatusNt(1);
				rcReportVb.setVrdStatus(0);
				retVal = doInsertionReport(rcReportVb);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			//Delete all the Report Fields before Insert
			doDeleteReportFieldsByUserIdReportIdCatalogId(rcReportVb);
			if(!"A".equalsIgnoreCase(rcReportVb.getQueryType())){
				int sortOrder = 1;
				for(int i= 0;i< rcReportVb.getReportFields().size();i++){
					RCReportFieldsVb reportField = rcReportVb.getReportFields().get(i);
					reportField.setReportId(rcReportVb.getReportId());
					reportField.setCatalogId(rcReportVb.getCatalogueId());
					reportField.setUserId(rcReportVb.getUserId());
					reportField.setRecordIndicator(Constants.STATUS_ZERO);
					reportField.setMaker(getIntCurrentUserId());
					reportField.setVerifier(getIntCurrentUserId());
					reportField.setRecordIndicatorNt(7);
					reportField.setVrfStatusNt(1);
					reportField.setVrfStatus(0);
					reportField.setColId(String.valueOf(i+1));
					if("A".equalsIgnoreCase(reportField.getSortType()) || "D".equalsIgnoreCase(reportField.getSortType())){
						reportField.setSortOrder(String.valueOf(sortOrder));
						sortOrder++;
					}
					if(!ValidationUtil.isValid(reportField.getDisplayFlag())){
						reportField.setDisplayFlag("Y");
					}
					if(!ValidationUtil.isValid(reportField.getGroupBy())){
						reportField.setGroupBy("N");
					}
					if(!ValidationUtil.isValid(reportField.getColDisplayType())){
						reportField.setGroupBy("T");
					}
					retVal = doInsertionReportFields(reportField);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			exceptionCode = getResultObject(retVal);
			return exceptionCode;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Modify.",ex);
			logger.error( ((rcReportVb==null)? "vObject is Null":rcReportVb.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	private int doInsertionReport(RCReportVb vObject){
		String query = "Insert into VC_REPORT_DEFS (CATALOG_ID, USER_ID, REPORT_ID, REPORT_DESCRIPTION, " +
				"QUERY_TYPE, REPORT_QUERY, VRD_STATUS_NT, VRD_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " +
				"DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR) Values " +
				" (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate(),?,?)";
		Object[] args = { vObject.getCatalogueId(),vObject.getUserId(),vObject.getReportId(), 
				vObject.getReportDescription(),vObject.getQueryType(), vObject.getQueryString(),
				vObject.getVrdStatusNt(), vObject.getVrdStatus(), vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator()};
		return getJdbcTemplate().update(query,args);
	}
	private int doUpdateReport(RCReportVb vObject){
		String query = "UPDATE VC_REPORT_DEFS SET REPORT_DESCRIPTION = ?, " +
				"QUERY_TYPE = ?, REPORT_QUERY = ?, VRD_STATUS = ?, MAKER = ?, VERIFIER = ?, " +
				"DATE_LAST_MODIFIED = GetDate(), RECORD_INDICATOR = ? WHERE CATALOG_ID = ? AND REPORT_ID = ? AND USER_ID = ?";

		Object[] args = {vObject.getReportDescription(),vObject.getQueryType(), vObject.getQueryString(),
				vObject.getVrdStatus(), vObject.getMaker(),vObject.getVerifier(),  vObject.getRecordIndicator(),
				vObject.getCatalogueId(),vObject.getReportId(),vObject.getUserId()};
		int retVal = getJdbcTemplate().update(query,args);
		/*if(ValidationUtil.isValid(vObject.getQueryString())){
			query = "SELECT REPORT_QUERY FROM VC_REPORT_DEFS where CATALOG_ID=? AND REPORT_ID=? AND USER_ID=?  FOR UPDATE";
			PreparedStatement ps= getConnection().prepareStatement(query);
			ps.setString(1, vObject.getCatalogueId());
			ps.setString(2, vObject.getReportId());
			ps.setString(3, vObject.getUserId());
			ResultSet rs = ps.executeQuery();
	        int chunkSize;
	        byte[] binaryBuffer;
	        long position;
	        int bytesRead = 0;
	        int bytesWritten = 0;
	        int totbytesRead = 0;
	        int totbytesWritten = 0;
			if(rs.next()){
				CLOB blob = (CLOB) rs.getClob(1);
	            chunkSize = blob.getChunkSize();
	            binaryBuffer = new byte[chunkSize];
	            position = 1;
	            blob.putString(arg0, arg1)
	            while ((bytesRead = fis.read(binaryBuffer)) != -1) {
	                bytesWritten = blob.putBytes(position, binaryBuffer, bytesRead);
	                position        += bytesRead;
	                totbytesRead    += bytesRead;
	                totbytesWritten += bytesWritten;
	            }	            
	            fis.close();
			}
		}*/
		return retVal;
	}
	private int doDeleteReportFieldsByUserIdReportIdCatalogId(RCReportVb vObject){
		String query = "DELETE FROM VC_REPORT_FIELDS WHERE CATALOG_ID = ? AND REPORT_ID = ? AND USER_ID = ?";
		Object[] args = {vObject.getCatalogueId(),vObject.getReportId(),vObject.getUserId()};
		return getJdbcTemplate().update(query,args);
	}
	private int doDeleteReportByUserIdReportIdCatalogId(RCReportVb vObject){
		String query = "DELETE FROM VC_REPORT_DEFS WHERE CATALOG_ID = ? AND REPORT_ID = ? AND USER_ID = ?";
		Object[] args = {vObject.getCatalogueId(),vObject.getReportId(),vObject.getUserId()};
		return getJdbcTemplate().update(query,args);
	}
	private int doInsertionReportFields(RCReportFieldsVb vObject){
		String query = "Insert into  VC_REPORT_FIELDS (CATALOG_ID,USER_ID,REPORT_ID, TABLE_ID, COL_ID, COL_NAME,ALIAS,OPERATOR," +
				"DISPLAY_FLAG,SORT_TYPE,SORT_ORDER,AGG_FUNCTION,CONDITION_OPERATOR,VALUE_1,VALUE_2,VRF_STATUS_NT," +
				"VRF_STATUS,MAKER,VERIFIER, INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION,RECORD_INDICATOR_NT," +
				"RECORD_INDICATOR,GROUP_BY, COL_TYPE, JOIN_CONDITION, FORMAT_TYPE_NT, FORMAT_TYPE, COL_DISPLAY_TYPE)  Values " +
				" (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, ?, ?, ?, ?, ?, ?, ?)";
		Object[] args = { vObject.getCatalogId(),vObject.getUserId(),vObject.getReportId(),vObject.getTabelId(), 
				vObject.getColId(),vObject.getColName(), vObject.getAlias(), vObject.getConditionOperator(), vObject.getDisplayFlag(), 
				vObject.getSortType(), vObject.getSortOrder(), vObject.getAggFunction(), vObject.getOperator(),
				vObject.getValue1(),vObject.getValue2(),vObject.getVrfStatusNt(), vObject.getVrfStatus(), vObject.getMaker(),
				vObject.getVerifier(),vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), 
				vObject.getGroupBy(), vObject.getColType(), vObject.getJoinCondition(), vObject.getFormatTypeNt(), vObject.getFormatType() == -1? null: vObject.getFormatType(),
				vObject.getColDisplayType()};
		return getJdbcTemplate().update(query,args);
	}
	public String getMaxOfReportNamePerUser(String catalogId, long userId) {
		if(userId == 0) userId = intCurrentUserId;
		String queyr = "select MAX(cast(substring(REPORT_ID,"+(catalogId.length()+4)+",len(REPORT_ID))AS numeric)) from " +
				"VC_REPORT_DEFS WHERE USER_ID = "+userId+" AND CATALOG_ID="+catalogId;
		Long maxOfReportId = getJdbcTemplate().queryForLong(queyr);
		String fromat = "%04d";
		if(catalogId.length()==4){
			fromat = "%03d";
		}
		String returnId = ("UDR"+catalogId + String.format(fromat, maxOfReportId+1));
		return returnId;
	}
	@Transactional
	public ExceptionCode deleteReport(RCReportVb rcReportVb) {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Delete";
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		setServiceDefaults();
		try {
			//Delete all the Report Fields
			doDeleteReportFieldsByUserIdReportIdCatalogId(rcReportVb);
			doDeleteReportByUserIdReportIdCatalogId(rcReportVb);
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			return exceptionCode;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			logger.error( ((rcReportVb==null)? "vObject is Null":rcReportVb.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional
	public ExceptionCode shareReport(RCReportVb rcReportVb, List<String> visionIds) {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Save";
		strErrorDesc  = "";
		strCurrentOperation = "Save";
		setServiceDefaults();
		try {
			for(String visionId:visionIds){
				rcReportVb.setReportId(getMaxOfReportNamePerUser(rcReportVb.getCatalogueId(),Long.valueOf(visionId)));
				rcReportVb.setRecordIndicator(Constants.STATUS_ZERO);
				rcReportVb.setMaker(intCurrentUserId);
				rcReportVb.setVerifier(intCurrentUserId);
				rcReportVb.setRecordIndicatorNt(7);
				rcReportVb.setVrdStatusNt(1);
				rcReportVb.setVrdStatus(0);
				rcReportVb.setUserId(visionId);
				retVal = doInsertionReport(rcReportVb);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				//Delete all the Report Fields before Insert
				doDeleteReportFieldsByUserIdReportIdCatalogId(rcReportVb);
				if(!"A".equalsIgnoreCase(rcReportVb.getQueryType())){
					int sortOrder = 1;
					for(int i= 0;i< rcReportVb.getReportFields().size();i++){
						RCReportFieldsVb reportField = rcReportVb.getReportFields().get(i);
						reportField.setReportId(rcReportVb.getReportId());
						reportField.setCatalogId(rcReportVb.getCatalogueId());
						reportField.setUserId(rcReportVb.getUserId());
						reportField.setRecordIndicator(Constants.STATUS_ZERO);
						reportField.setMaker(getIntCurrentUserId());
						reportField.setVerifier(getIntCurrentUserId());
						reportField.setRecordIndicatorNt(7);
						reportField.setVrfStatusNt(1);
						reportField.setVrfStatus(0);
						reportField.setColId(String.valueOf(i+1));
						if("A".equalsIgnoreCase(reportField.getSortType()) || "D".equalsIgnoreCase(reportField.getSortType())){
							reportField.setSortOrder(String.valueOf(sortOrder));
							sortOrder++;
						}
						if(!ValidationUtil.isValid(reportField.getDisplayFlag())){
							reportField.setDisplayFlag("Y");
						}
						if(!ValidationUtil.isValid(reportField.getGroupBy())){
							reportField.setGroupBy("N");
						}
						if(!ValidationUtil.isValid(reportField.getColDisplayType())){
							reportField.setGroupBy("T");
						}
						retVal = doInsertionReportFields(reportField);
						if (retVal != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						}
					}
				}
			}
			exceptionCode = getResultObject(retVal);
			return exceptionCode;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Modify.",ex);
			logger.error( ((rcReportVb==null)? "vObject is Null":rcReportVb.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	public int insetAuditTrailCatalogData(RCReportVb vObject){
		String query = "Insert Into AUDIT_TRAIL_REPORTS (REFERENCE_NO, REPORT_ID, MAKER, RUN_DATE, REPORT_TYPE, RUN_TYPE, FORMAT_TYPE, SCHEDULE_TYPE,"+
				" EMAIL_TO, EMAIL_CC, SCALLING_FACTOR, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3, PROMPT_VALUE_4, PROMPT_VALUE_5, PROMPT_VALUE_6, "
				+ "PROMPT_VALUE_1_DESC, PROMPT_VALUE_2_DESC, PROMPT_VALUE_3_DESC, PROMPT_VALUE_4_DESC, PROMPT_VALUE_5_DESC, PROMPT_VALUE_6_DESC, CATALOG_QUERY)"+
				" Values (?, ?, ?, Sysdate, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) "; 
		Object args[] = {vObject.getRefrenceId(), vObject.getReportId(), vObject.getMaker() , vObject.getReportType(), vObject.getRunType(),
				vObject.getFormatType() , vObject.getScheduleType(), vObject.getEmailTo(), vObject.getEmailCc(), vObject.getScallingFactor(), vObject.getPromptValue1(), 
				vObject.getPromptValue2(),  vObject.getPromptValue3(), vObject.getPromptValue4(), vObject.getPromptValue5(), vObject.getPromptValue6(), 
				vObject.getPromptValue1Desc(), vObject.getPromptValue2Desc(), vObject.getPromptValue3Desc(), vObject.getPromptValue4Desc(), vObject.getPromptValue5Desc(), 
				vObject.getPromptValue6Desc(),  vObject.getCatalogQuery()};
		return getJdbcTemplate().update(query,args);
	}
	
	public int InsetAuditTrialDataForCatalog(RCReportVb rcReportVb){
		rcReportVb.setRefrenceId(CommonUtils.getReferenceNo());
		rcReportVb.setReportType("R");
		rcReportVb.setReportId(rcReportVb.getReportName());
		rcReportVb.setRunType("M");
		rcReportVb.setCatalogQuery(rcReportVb.getQueryString());
    	rcReportVb.setMaker(SessionContextHolder.getContext().getVisionId());
		rcReportVb.setScallingFactor("1");
		int intValue = insetAuditTrailCatalogData(rcReportVb);
		return intValue;
	}

	public List<CatalogVb> getCatalogAccess(){
		setServiceDefaults();
		String query = new String("SELECT Distinct  t2.CATALOG_ID, t2.CATALOG_DESC from vision_users t1, VISION_CATALOG t2, catalog_access t3 where "+
		         " t1.USER_GROUP=t3.USER_GROUP and t1.USER_PROFILE=t3.USER_PROFILE and t2.CATALOG_ID=t3.CATALOG_ID and t2.VC_STATUS=0 and t3.CATALOG_STATUS = 0 and "+
		         " t1.VISION_ID="+intCurrentUserId+"  ORDER BY t2.CATALOG_ID");
		try
		{
			setServiceDefaults();
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					List<CatalogVb> lResult = new ArrayList<CatalogVb>();
					while(rs.next()){
						CatalogVb currentParent = new CatalogVb();
						currentParent.setCatalogueId(rs.getString("CATALOG_ID"));
						currentParent.setCatalogueDescription(rs.getString("CATALOG_DESC"));
						lResult.add(currentParent);
					}
					return lResult;
				}
			};
			return (List<CatalogVb>)getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public PromptTreeVb callProcToReplaceCatalogQueryValues(String reportId, String catalogId, long userId, String catalogQuery) {
		Connection con = null;
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			con = getConnection();
			cs = con.prepareCall("{call PR_CATALOG_REPLACE(?, ?, ?, ?, ?, ?, ?)}");
	        cs.setString(1, reportId);//Report Id
	        cs.setString(2, catalogId);//Catalog Id
	        cs.setString(3, ""+userId);//User Id
	        cs.setString(4, catalogQuery); // Catalog Query
	        cs.registerOutParameter(5, java.sql.Types.VARCHAR);// Out put Query 
	        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Status
	        cs.registerOutParameter(7, java.sql.Types.VARCHAR); //Error Message
//	    	ResultSet rs = cs.executeQuery();
	        cs.execute();
	        promptTreeVb.setTableName(cs.getString(5));
            promptTreeVb.setStatus(cs.getString(6));
            promptTreeVb.setErrorMessage(cs.getString(7));
            
	        
//		    rs.close();
	        cs.close();
		}catch(Exception ex){
			ex.printStackTrace();
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
		return promptTreeVb;
	}
	
	public List<VcQueriesSrcVb> getQueryIdData(String queryId){
		String sql = "SELECT TAPPR.QUERY_ID, TAPPR.QUERY_DESCRIPTION, TAPPR.DATABASE_TYPE_AT, TAPPR.DATABASE_TYPE, TAPPR.DATABASE_CONNECTIVITY_DETAILS, "+
				" TAPPR.STG_DATABASE_CONNECTIVITY1, TAPPR.STG_DATABASE_CONNECTIVITY2,TAPPR.STG_DATABASE_CONNECTIVITY3,"+
				" TAPPR.LOOKUP_DATA_LOADING_AT, TAPPR.LOOKUP_DATA_LOADING, TAPPR.SQL_QUERY, "+
				" TAPPR.STG_QUERY1, TAPPR.STG_QUERY2, TAPPR.STG_QUERY3, TAPPR.POST_QUERY, TAPPR.VCQ_STATUS_NT, TAPPR.VCQ_STATUS, "+
				" TAPPR.RECORD_INDICATOR_NT, TAPPR.RECORD_INDICATOR, TAPPR.MAKER, TAPPR.VERIFIER, "+
				" TAPPR.INTERNAL_STATUS, To_Char(TAPPR.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED, "+
				" To_Char(TAPPR.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, "+
				" TAPPR.COLUMNS_METADATA, TAPPR.HASH_VARIABLE_SCRIPT,TAPPR.QUERY_TYPE_AT, TAPPR.QUERY_TYPE "+
				" FROM VC_QUERIES TAPPR "+
				"Where UPPER(TAppr.QUERY_ID) = UPPER(?) ";
		Object lParams[] = {queryId};
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcQueriesSrcVb vcQueriesSrcVb = new VcQueriesSrcVb();
				vcQueriesSrcVb.setQueryId(rs.getString("QUERY_ID"));
				vcQueriesSrcVb.setQueryDescription(rs.getString("QUERY_DESCRIPTION"));
				vcQueriesSrcVb.setDatabaseType(rs.getString("DATABASE_TYPE"));
				vcQueriesSrcVb.setDatabaseConnectivityDetails(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
				vcQueriesSrcVb.setDatabaseConnectivityDetails1(rs.getString("STG_DATABASE_CONNECTIVITY1"));
				vcQueriesSrcVb.setDatabaseConnectivityDetails2(rs.getString("STG_DATABASE_CONNECTIVITY2"));
				vcQueriesSrcVb.setDatabaseConnectivityDetails3(rs.getString("STG_DATABASE_CONNECTIVITY3"));
				vcQueriesSrcVb.setLookupDataLoading(rs.getString("LOOKUP_DATA_LOADING"));
				try {
					vcQueriesSrcVb.setSqlQuery(ValidationUtil.isValid(rs.getString("SQL_QUERY"))?URLEncoder.encode(rs.getString("SQL_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("SQL_QUERY"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setStgQuery1(ValidationUtil.isValid(rs.getString("STG_QUERY1"))?URLEncoder.encode(rs.getString("STG_QUERY1"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("STG_QUERY1"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setStgQuery2(ValidationUtil.isValid(rs.getString("STG_QUERY2"))?URLEncoder.encode(rs.getString("STG_QUERY2"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("STG_QUERY2"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setStgQuery3(ValidationUtil.isValid(rs.getString("STG_QUERY3"))?URLEncoder.encode(rs.getString("STG_QUERY3"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("STG_QUERY3"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setPostQuery(ValidationUtil.isValid(rs.getString("POST_QUERY"))?URLEncoder.encode(rs.getString("POST_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("POST_QUERY"));
					e.printStackTrace();
				}
				/*vcQueriesSrcVb.setSqlQuery(ValidationUtil.isValid(rs.getString("SQL_QUERY"))?URLEncoder.encode(rs.getString("SQL_QUERY")):"");
				vcQueriesSrcVb.setStgQuery1(ValidationUtil.isValid(rs.getString("STG_QUERY1"))?URLEncoder.encode(rs.getString("STG_QUERY1")):"");
				vcQueriesSrcVb.setStgQuery2(ValidationUtil.isValid(rs.getString("STG_QUERY2"))?URLEncoder.encode(rs.getString("STG_QUERY2")):"");
				vcQueriesSrcVb.setStgQuery3(ValidationUtil.isValid(rs.getString("STG_QUERY3"))?URLEncoder.encode(rs.getString("STG_QUERY3")):"");
				vcQueriesSrcVb.setPostQuery(ValidationUtil.isValid(rs.getString("POST_QUERY"))?URLEncoder.encode(rs.getString("POST_QUERY")):"");*/
				vcQueriesSrcVb.setVcqStatusNt(rs.getInt("VCQ_STATUS_NT"));
				vcQueriesSrcVb.setVcqStatus(rs.getInt("VCQ_STATUS"));
				vcQueriesSrcVb.setDbStatus(rs.getInt("VCQ_STATUS"));
				vcQueriesSrcVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vcQueriesSrcVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vcQueriesSrcVb.setMaker(rs.getLong("MAKER"));
				vcQueriesSrcVb.setVerifier(rs.getLong("VERIFIER"));
				vcQueriesSrcVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vcQueriesSrcVb.setDateCreation(rs.getString("DATE_CREATION"));
				vcQueriesSrcVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				vcQueriesSrcVb.setColumnsMetadataXML(ValidationUtil.isValid(rs.getString("COLUMNS_METADATA"))?rs.getString("COLUMNS_METADATA"):"");
				vcQueriesSrcVb.setHashVariableScript(ValidationUtil.isValid(rs.getString("HASH_VARIABLE_SCRIPT"))?rs.getString("HASH_VARIABLE_SCRIPT"):"");
				vcQueriesSrcVb.setQueryType(rs.getString("QUERY_TYPE"));
				return vcQueriesSrcVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}
	
	public List<MagnifierResultVb> getCatalogMagListQueryResults(MagnifierResultVb dObj, int intStatus){
		setServiceDefaults();
		List<MagnifierResultVb> collTemp = null;
		String strQueryAppr = new String(dObj.getQuery());
		try{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),getMapperForCatalogSchedule());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getCatalogMagListQueryResults Exception :   ");
			return null;
		}
	}
	public RowMapper getMapperForCatalogSchedule(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnOne(rs.getString(1));
				magnifierResultVb.setColumnThree(rs.getString(2));
				return magnifierResultVb;
			}
		};
		return mapper;
	}
		
}