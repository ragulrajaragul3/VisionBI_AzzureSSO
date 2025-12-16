package com.vision.vb;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class VcConfigMainVb extends CommonVb{
	
	private String datasrcLevelStart = "{^";
	private String datasrcLevelEnd = "^}";
	private String datasrcSeparator = "|!^";
	private String prpStart = "(^";
	private String prpEnd = "^)";
	private String defSeparator = "^!|";
	private String colSetStartEnd = "$";
	private String tblStart = "[";
	private String tblEnd = "]";
	private String columnSeparator = "~";

	private String catalogId = "";
	private String catalogDesc = "";
	private String baseTableJoinFlag = "";
	private String joinType = "";
	private int vcStatusNt = 2000;
	private int vcStatus = -1;
	private String datasource = "";
	
	private String tableName = "";
	private String columnName = "";
	private List<VcConfigMainVb> child;
	private String macroVar = "";
	private String macroVarScript = "";
	private String macroVarType = "";
	private String tagName = "";
	private String displayName = "";
	private String tagValue = "";
	private String jsonFormationFor = "";
	/*private String jsonForTable = "";
	private String jsonForView = "";*/
	
	private String tableId = "";
	private String tblAliasName = "";
	private String baseTableFlag = "";
	private String countryFlag = "";
	private String leBookFlag = "";
	private String legalVehiclesFlag = "";
	private String regionProvinceFlag = "";
	private String businessGroupFlag = "";
	private String productSuperGroupFlag = "";
	private String oucAttributeFlag = "";
	private String sbuCodeFlag = "";
	private String productAttributeFlag = "";
	private String accountOfficerFlag = "";
	private String queryId = "";
	private int databaseTypeAt = 1082;
	private String databaseType = "";
	private String databaseConnectivityDetails = "";
	private String sortTree = "";
	private int vctStatusNt = 2000;
	private int vctStatus = 0;
	
	private String htmlListForTable = "";
	private String htmlListForView = "";
	private String htmlListForManualQuery = "";
	
	private String sqlQuery = "";
	private String stgQuery1 = "";
	private String stgQuery2 = "";
	private String stgQuery3 = "";
	private String postQuery = "";
	private int vcqStatusNt = 1;
	private int vcqStatus = 0;
	private int lookupDataLoadingAt = 1088;
	private String lookupDataLoading = "";
	
	private String tblPrp1 = "";
	private String tblPrp2 = "";
	private String tblPrp3 = "";
	private String tblPrp4 = "";
	
	private String colPrp1 = "";
	private String colPrp2 = "";
	private String colPrp3 = "";
	private String colPrp4 = "";
	
	private String colId = "";
	private String colAliasName = "";
	private String sortColumn = "";
	private int colDisplayTypeAt = 2000;
	private String colDisplayType = "-1";
	private int colAttributeTypeAt = 2002;
	private String colAttributeType = "-1";
	private int colExperssionTypeAt = 2003;
	private String colExperssionType = "-1";
	private String experssionText = "";
	private int formatTypeNt = 40;
	private String formatType = "";
	private String formatTypeDesc = "";
	private String magEnableFlag = "";
	private int magTypeNt = 2002;
	private String magType = "";
	private int magSelectionTypeAt = 2007;
	private String magSelectionType = "-1";
	private int vccStatusNt = 2000;
	private int vccStatus = 0;
	private String magDefault = "";
	private String magQueryId = "";
	private String magDisplayColumn = "";
	private String magUseColumn = "";
	private String folderIds = "";
	private String tableSourceType = "";
	private String dbScriptString = "";
	private String datasourceUlLi = "";
	private String treeUlLi = "";
	private int datasourceUlLiCount = 0;
	private String datasourceUlLiMetaData = "";
	private String mainTreeUlLi = "";
	
	private String relScriptString = "";
	private String fromTableId = "";
	private String fromTableName = "";
	private String fromTableAliasName = "";
	private String toTableId = "";
	private String toTableName = "";
	private String toTableAliasName = "";
	private String joinTypeNt = "";
	private String relJoinType = "";
	private String joinString = "";
	private String filterCondition = "";
	private int vcrStatusNt = 1;
	private int vcrStatus = 0;
	private String mainRelUlLi = "";
	ArrayList<String> hashVarAL ;
	ArrayList<String> hashVarValueAL ;
	private HashMap<String, ArrayList<VcConfigMainVb>> folderHashMap;
	private String folderId = "";
	private String folderName = "";
	private String sortFolder = "";
	private int vcfStatusNt = 1;
	private int vcfStatus = 0;
	private String mainFolderUlLi = "";
	private String folderColDeleteStr = "";
	private HashMap<String, String> folderColDeleteHashMap;
	private String folderScriptString = "";
	
	private String hashVariable = "";
	private String hvDescription = "";
	private int colTypeAt = 2001;
	private String colType = "";
	private String sortHv = "";
	private int vchvStatusNt = 1;
	private int vchvStatus = 0;
	private String mainHashVariableUlLi = "";
	private String hashVariableScriptString = "";
	private String queryDescription = "";
	
	private String accessControlScript = "";
	private String aliasName = "";
	private String variableScript = "";
	private String viewName = "";
	private String autoMap = "";
	private String databaseConnectivityDetails1 = "";
	private String databaseConnectivityDetails2 = "";
	private String databaseConnectivityDetails3 = "";
	private int queryTypeAt = 4507;
	private String queryType = "";
	
	private String identifierQueryId = "";
	private String identifierJoinType = "";
	private String identifierCondition = "";
	private String identifierFilter = "";
	private String identifierCount = "";
	private String identifierLevelCol1 = "";
	private String identifierLevelColLabel1 = "";
	private String identifierLevelCol2 = "";
	private String identifierLevelColLabel2 = "";
	private String identifierLevelCol3 = "";
	private String identifierLevelColLabel3 = "";
	private String identifierLevelCol4 = "";
	private String identifierLevelColLabel4 = "";
	private String identifierLevelCol5 = "";
	private String identifierLevelColLabel5 = "";
	private String identifierLevelCol6 = "";
	private String identifierLevelColLabel6 = "";
	private String identifierLevelCol7 = "";
	private String identifierLevelColLabel7 = "";
	private String identifierLevelCol8 = "";
	private String identifierLevelColLabel8 = "";
	private String identifierLevelCol9 = "";
	private String identifierLevelColLabel9 = "";
	private String identifierLevelCol10 = "";
	
	
	public String getFormatTypeDesc() {
		return formatTypeDesc;
	}
	public void setFormatTypeDesc(String formatTypeDesc) {
		this.formatTypeDesc = formatTypeDesc;
	}
	public String getIdentifierQueryId() {
		return identifierQueryId;
	}
	public void setIdentifierQueryId(String identifierQueryId) {
		this.identifierQueryId = identifierQueryId;
	}
	public String getIdentifierCondition() {
		return identifierCondition;
	}
	public void setIdentifierCondition(String identifierCondition) {
		this.identifierCondition = identifierCondition;
	}
	public String getIdentifierFilter() {
		return identifierFilter;
	}
	public void setIdentifierFilter(String identifierFilter) {
		this.identifierFilter = identifierFilter;
	}
	public String getIdentifierCount() {
		return identifierCount;
	}
	public void setIdentifierCount(String identifierCount) {
		this.identifierCount = identifierCount;
	}
	public String getIdentifierLevelCol1() {
		return identifierLevelCol1;
	}
	public void setIdentifierLevelCol1(String identifierLevelCol1) {
		this.identifierLevelCol1 = identifierLevelCol1;
	}
	public String getIdentifierLevelColLabel1() {
		return identifierLevelColLabel1;
	}
	public void setIdentifierLevelColLabel1(String identifierLevelColLabel1) {
		this.identifierLevelColLabel1 = identifierLevelColLabel1;
	}
	public String getIdentifierLevelCol2() {
		return identifierLevelCol2;
	}
	public void setIdentifierLevelCol2(String identifierLevelCol2) {
		this.identifierLevelCol2 = identifierLevelCol2;
	}
	public String getIdentifierLevelColLabel2() {
		return identifierLevelColLabel2;
	}
	public void setIdentifierLevelColLabel2(String identifierLevelColLabel2) {
		this.identifierLevelColLabel2 = identifierLevelColLabel2;
	}
	public String getIdentifierLevelCol3() {
		return identifierLevelCol3;
	}
	public void setIdentifierLevelCol3(String identifierLevelCol3) {
		this.identifierLevelCol3 = identifierLevelCol3;
	}
	public String getIdentifierLevelColLabel3() {
		return identifierLevelColLabel3;
	}
	public void setIdentifierLevelColLabel3(String identifierLevelColLabel3) {
		this.identifierLevelColLabel3 = identifierLevelColLabel3;
	}
	public String getIdentifierLevelCol4() {
		return identifierLevelCol4;
	}
	public void setIdentifierLevelCol4(String identifierLevelCol4) {
		this.identifierLevelCol4 = identifierLevelCol4;
	}
	public String getIdentifierLevelColLabel4() {
		return identifierLevelColLabel4;
	}
	public void setIdentifierLevelColLabel4(String identifierLevelColLabel4) {
		this.identifierLevelColLabel4 = identifierLevelColLabel4;
	}
	public String getIdentifierLevelCol5() {
		return identifierLevelCol5;
	}
	public void setIdentifierLevelCol5(String identifierLevelCol5) {
		this.identifierLevelCol5 = identifierLevelCol5;
	}
	public String getIdentifierLevelColLabel5() {
		return identifierLevelColLabel5;
	}
	public void setIdentifierLevelColLabel5(String identifierLevelColLabel5) {
		this.identifierLevelColLabel5 = identifierLevelColLabel5;
	}
	public String getIdentifierLevelCol6() {
		return identifierLevelCol6;
	}
	public void setIdentifierLevelCol6(String identifierLevelCol6) {
		this.identifierLevelCol6 = identifierLevelCol6;
	}
	public String getIdentifierLevelColLabel6() {
		return identifierLevelColLabel6;
	}
	public void setIdentifierLevelColLabel6(String identifierLevelColLabel6) {
		this.identifierLevelColLabel6 = identifierLevelColLabel6;
	}
	public String getIdentifierLevelCol7() {
		return identifierLevelCol7;
	}
	public void setIdentifierLevelCol7(String identifierLevelCol7) {
		this.identifierLevelCol7 = identifierLevelCol7;
	}
	public String getIdentifierLevelColLabel7() {
		return identifierLevelColLabel7;
	}
	public void setIdentifierLevelColLabel7(String identifierLevelColLabel7) {
		this.identifierLevelColLabel7 = identifierLevelColLabel7;
	}
	public String getIdentifierLevelCol8() {
		return identifierLevelCol8;
	}
	public void setIdentifierLevelCol8(String identifierLevelCol8) {
		this.identifierLevelCol8 = identifierLevelCol8;
	}
	public String getIdentifierLevelColLabel8() {
		return identifierLevelColLabel8;
	}
	public void setIdentifierLevelColLabel8(String identifierLevelColLabel8) {
		this.identifierLevelColLabel8 = identifierLevelColLabel8;
	}
	public String getIdentifierLevelCol9() {
		return identifierLevelCol9;
	}
	public void setIdentifierLevelCol9(String identifierLevelCol9) {
		this.identifierLevelCol9 = identifierLevelCol9;
	}
	public String getIdentifierLevelColLabel9() {
		return identifierLevelColLabel9;
	}
	public void setIdentifierLevelColLabel9(String identifierLevelColLabel9) {
		this.identifierLevelColLabel9 = identifierLevelColLabel9;
	}
	public String getIdentifierLevelCol10() {
		return identifierLevelCol10;
	}
	public void setIdentifierLevelCol10(String identifierLevelCol10) {
		this.identifierLevelCol10 = identifierLevelCol10;
	}
	public String getIdentifierLevelColLabel10() {
		return identifierLevelColLabel10;
	}
	public void setIdentifierLevelColLabel10(String identifierLevelColLabel10) {
		this.identifierLevelColLabel10 = identifierLevelColLabel10;
	}
	private String identifierLevelColLabel10 = "";

	
	
	
	
	public ArrayList<String> getHashVarAL() {
		return hashVarAL;
	}
	public void setHashVarAL(ArrayList<String> hashVarAL) {
		this.hashVarAL = hashVarAL;
	}
	public ArrayList<String> getHashVarValueAL() {
		return hashVarValueAL;
	}
	public void setHashVarValueAL(ArrayList<String> hashVarValueAL) {
		this.hashVarValueAL = hashVarValueAL;
	}
	
	public String getIdentifierJoinType() {
		return identifierJoinType;
	}
	public void setIdentifierJoinType(String identifierJoinType) {
		this.identifierJoinType = identifierJoinType;
	}
	public int getQueryTypeAt() {
		return queryTypeAt;
	}
	public void setQueryTypeAt(int queryTypeAt) {
		this.queryTypeAt = queryTypeAt;
	}
	public String getQueryType() {
		return queryType;
	}
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}
	public String getDatabaseConnectivityDetails1() {
		return databaseConnectivityDetails1;
	}
	public void setDatabaseConnectivityDetails1(String databaseConnectivityDetails1) {
		this.databaseConnectivityDetails1 = databaseConnectivityDetails1;
	}
	public String getDatabaseConnectivityDetails2() {
		return databaseConnectivityDetails2;
	}
	public void setDatabaseConnectivityDetails2(String databaseConnectivityDetails2) {
		this.databaseConnectivityDetails2 = databaseConnectivityDetails2;
	}
	public String getDatabaseConnectivityDetails3() {
		return databaseConnectivityDetails3;
	}
	public void setDatabaseConnectivityDetails3(String databaseConnectivityDetails3) {
		this.databaseConnectivityDetails3 = databaseConnectivityDetails3;
	}
	public String getAutoMap() {
		return autoMap;
	}
	public void setAutoMap(String autoMap) {
		this.autoMap = autoMap;
	}
	public String getViewName() {
		return viewName;
	}
	public void setViewName(String viewName) {
		this.viewName = viewName;
	}
	public String getVariableScript() {
		return variableScript;
	}
	public void setVariableScript(String variableScript) {
		this.variableScript = variableScript;
	}
	public String getAliasName() {
		return aliasName;
	}
	public void setAliasName(String aliasName) {
		this.aliasName = aliasName;
	}
	public String getDatasrcLevelStart() {
		return datasrcLevelStart;
	}
	public void setDatasrcLevelStart(String datasrcLevelStart) {
		this.datasrcLevelStart = datasrcLevelStart;
	}
	public String getDatasrcLevelEnd() {
		return datasrcLevelEnd;
	}
	public void setDatasrcLevelEnd(String datasrcLevelEnd) {
		this.datasrcLevelEnd = datasrcLevelEnd;
	}
	public String getDatasrcSeparator() {
		return datasrcSeparator;
	}
	public void setDatasrcSeparator(String datasrcSeparator) {
		this.datasrcSeparator = datasrcSeparator;
	}
	public String getPrpStart() {
		return prpStart;
	}
	public void setPrpStart(String prpStart) {
		this.prpStart = prpStart;
	}
	public String getPrpEnd() {
		return prpEnd;
	}
	public void setPrpEnd(String prpEnd) {
		this.prpEnd = prpEnd;
	}
	public String getDefSeparator() {
		return defSeparator;
	}
	public void setDefSeparator(String defSeparator) {
		this.defSeparator = defSeparator;
	}
	public String getColSetStartEnd() {
		return colSetStartEnd;
	}
	public void setColSetStartEnd(String colSetStartEnd) {
		this.colSetStartEnd = colSetStartEnd;
	}
	public String getTblStart() {
		return tblStart;
	}
	public void setTblStart(String tblStart) {
		this.tblStart = tblStart;
	}
	public String getTblEnd() {
		return tblEnd;
	}
	public void setTblEnd(String tblEnd) {
		this.tblEnd = tblEnd;
	}
	public String getColumnSeparator() {
		return columnSeparator;
	}
	public void setColumnSeparator(String columnSeparator) {
		this.columnSeparator = columnSeparator;
	}
	public String getCatalogId() {
		return catalogId;
	}
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	public String getCatalogDesc() {
		return catalogDesc;
	}
	public void setCatalogDesc(String catalogDesc) {
		this.catalogDesc = catalogDesc;
	}
	public String getBaseTableJoinFlag() {
		return baseTableJoinFlag;
	}
	public void setBaseTableJoinFlag(String baseTableJoinFlag) {
		this.baseTableJoinFlag = baseTableJoinFlag;
	}
	public String getJoinType() {
		return joinType;
	}
	public void setJoinType(String joinType) {
		this.joinType = joinType;
	}
	public int getVcStatusNt() {
		return vcStatusNt;
	}
	public void setVcStatusNt(int vcStatusNt) {
		this.vcStatusNt = vcStatusNt;
	}
	public int getVcStatus() {
		return vcStatus;
	}
	public void setVcStatus(int vcStatus) {
		this.vcStatus = vcStatus;
	}
	public String getDatasource() {
		return datasource;
	}
	public void setDatasource(String datasource) {
		this.datasource = datasource;
	}
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getColumnName() {
		return columnName;
	}
	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}
	public List<VcConfigMainVb> getChild() {
		return child;
	}
	public void setChild(List<VcConfigMainVb> child) {
		this.child = child;
	}
	public String getMacroVar() {
		return macroVar;
	}
	public void setMacroVar(String macroVar) {
		this.macroVar = macroVar;
	}
	public String getMacroVarScript() {
		return macroVarScript;
	}
	public void setMacroVarScript(String macroVarScript) {
		this.macroVarScript = macroVarScript;
	}
	public String getMacroVarType() {
		return macroVarType;
	}
	public void setMacroVarType(String macroVarType) {
		this.macroVarType = macroVarType;
	}
	public String getTagName() {
		return tagName;
	}
	public void setTagName(String tagName) {
		this.tagName = tagName;
	}
	public String getDisplayName() {
		return displayName;
	}
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}
	public String getTagValue() {
		return tagValue;
	}
	public void setTagValue(String tagValue) {
		this.tagValue = tagValue;
	}
	public String getJsonFormationFor() {
		return jsonFormationFor;
	}
	public void setJsonFormationFor(String jsonFormationFor) {
		this.jsonFormationFor = jsonFormationFor;
	}
	/*public String getJsonForTable() {
		return jsonForTable;
	}
	public void setJsonForTable(String jsonForTable) {
		this.jsonForTable = jsonForTable;
	}
	public String getJsonForView() {
		return jsonForView;
	}
	public void setJsonForView(String jsonForView) {
		this.jsonForView = jsonForView;
	}*/
	public String getTableId() {
		return tableId;
	}
	public void setTableId(String tableId) {
		this.tableId = tableId;
	}
	public String getTblAliasName() {
		return tblAliasName;
	}
	public void setTblAliasName(String tblAliasName) {
		this.tblAliasName = tblAliasName;
	}
	public String getBaseTableFlag() {
		return baseTableFlag;
	}
	public void setBaseTableFlag(String baseTableFlag) {
		this.baseTableFlag = baseTableFlag;
	}
	public String getCountryFlag() {
		return countryFlag;
	}
	public void setCountryFlag(String countryFlag) {
		this.countryFlag = countryFlag;
	}
	public String getLeBookFlag() {
		return leBookFlag;
	}
	public void setLeBookFlag(String leBookFlag) {
		this.leBookFlag = leBookFlag;
	}
	public String getLegalVehiclesFlag() {
		return legalVehiclesFlag;
	}
	public void setLegalVehiclesFlag(String legalVehiclesFlag) {
		this.legalVehiclesFlag = legalVehiclesFlag;
	}
	public String getRegionProvinceFlag() {
		return regionProvinceFlag;
	}
	public void setRegionProvinceFlag(String regionProvinceFlag) {
		this.regionProvinceFlag = regionProvinceFlag;
	}
	public String getBusinessGroupFlag() {
		return businessGroupFlag;
	}
	public void setBusinessGroupFlag(String businessGroupFlag) {
		this.businessGroupFlag = businessGroupFlag;
	}
	public String getProductSuperGroupFlag() {
		return productSuperGroupFlag;
	}
	public void setProductSuperGroupFlag(String productSuperGroupFlag) {
		this.productSuperGroupFlag = productSuperGroupFlag;
	}
	public String getOucAttributeFlag() {
		return oucAttributeFlag;
	}
	public void setOucAttributeFlag(String oucAttributeFlag) {
		this.oucAttributeFlag = oucAttributeFlag;
	}
	public String getSbuCodeFlag() {
		return sbuCodeFlag;
	}
	public void setSbuCodeFlag(String sbuCodeFlag) {
		this.sbuCodeFlag = sbuCodeFlag;
	}
	public String getProductAttributeFlag() {
		return productAttributeFlag;
	}
	public void setProductAttributeFlag(String productAttributeFlag) {
		this.productAttributeFlag = productAttributeFlag;
	}
	public String getAccountOfficerFlag() {
		return accountOfficerFlag;
	}
	public void setAccountOfficerFlag(String accountOfficerFlag) {
		this.accountOfficerFlag = accountOfficerFlag;
	}
	public String getQueryId() {
		return queryId;
	}
	public void setQueryId(String queryId) {
		this.queryId = queryId;
	}
	public int getDatabaseTypeAt() {
		return databaseTypeAt;
	}
	public void setDatabaseTypeAt(int databaseTypeAt) {
		this.databaseTypeAt = databaseTypeAt;
	}
	public String getDatabaseType() {
		return databaseType;
	}
	public void setDatabaseType(String databaseType) {
		this.databaseType = databaseType;
	}
	public String getDatabaseConnectivityDetails() {
		return databaseConnectivityDetails;
	}
	public void setDatabaseConnectivityDetails(String databaseConnectivityDetails) {
		this.databaseConnectivityDetails = databaseConnectivityDetails;
	}
	public String getSortTree() {
		return sortTree;
	}
	public void setSortTree(String sortTree) {
		this.sortTree = sortTree;
	}
	public int getVctStatusNt() {
		return vctStatusNt;
	}
	public void setVctStatusNt(int vctStatusNt) {
		this.vctStatusNt = vctStatusNt;
	}
	public int getVctStatus() {
		return vctStatus;
	}
	public void setVctStatus(int vctStatus) {
		this.vctStatus = vctStatus;
	}
	public String getHtmlListForTable() {
		return htmlListForTable;
	}
	public void setHtmlListForTable(String htmlListForTable) {
		this.htmlListForTable = htmlListForTable;
	}
	public String getHtmlListForView() {
		return htmlListForView;
	}
	public void setHtmlListForView(String htmlListForView) {
		this.htmlListForView = htmlListForView;
	}
	public String getHtmlListForManualQuery() {
		return htmlListForManualQuery;
	}
	public void setHtmlListForManualQuery(String htmlListForManualQuery) {
		this.htmlListForManualQuery = htmlListForManualQuery;
	}
	public String getSqlQuery() {
		return sqlQuery;
	}
	@SuppressWarnings("deprecation")
	public void setSqlQuery(String sqlQuery) {
		try {
			this.sqlQuery = URLDecoder.decode(sqlQuery, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String getStgQuery1() {
		return stgQuery1;
	}
	@SuppressWarnings("deprecation")
	public void setStgQuery1(String stgQuery1) {
		try {
			this.stgQuery1 = URLDecoder.decode(stgQuery1, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String getStgQuery2() {
		return stgQuery2;
	}
	@SuppressWarnings("deprecation")
	public void setStgQuery2(String stgQuery2) {
		try {
			this.stgQuery2 = URLDecoder.decode(stgQuery2, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String getStgQuery3() {
		return stgQuery3;
	}
	@SuppressWarnings("deprecation")
	public void setStgQuery3(String stgQuery3) {
		try {
			this.stgQuery3 = URLDecoder.decode(stgQuery3, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String getPostQuery() {
		return postQuery;
	}
	@SuppressWarnings("deprecation")
	public void setPostQuery(String postQuery) {
		try {
			this.postQuery = URLDecoder.decode(postQuery, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public int getVcqStatusNt() {
		return vcqStatusNt;
	}
	public void setVcqStatusNt(int vcqStatusNt) {
		this.vcqStatusNt = vcqStatusNt;
	}
	public int getVcqStatus() {
		return vcqStatus;
	}
	public void setVcqStatus(int vcqStatus) {
		this.vcqStatus = vcqStatus;
	}
	public int getLookupDataLoadingAt() {
		return lookupDataLoadingAt;
	}
	public void setLookupDataLoadingAt(int lookupDataLoadingAt) {
		this.lookupDataLoadingAt = lookupDataLoadingAt;
	}
	public String getLookupDataLoading() {
		return lookupDataLoading;
	}
	public void setLookupDataLoading(String lookupDataLoading) {
		this.lookupDataLoading = lookupDataLoading;
	}
	public String getTblPrp1() {
		return tblPrp1;
	}
	public void setTblPrp1(String tblPrp1) {
		this.tblPrp1 = tblPrp1;
	}
	public String getTblPrp2() {
		return tblPrp2;
	}
	public void setTblPrp2(String tblPrp2) {
		this.tblPrp2 = tblPrp2;
	}
	public String getTblPrp3() {
		return tblPrp3;
	}
	public void setTblPrp3(String tblPrp3) {
		this.tblPrp3 = tblPrp3;
	}
	public String getTblPrp4() {
		return tblPrp4;
	}
	public void setTblPrp4(String tblPrp4) {
		this.tblPrp4 = tblPrp4;
	}
	public String getColPrp1() {
		return colPrp1;
	}
	public void setColPrp1(String colPrp1) {
		this.colPrp1 = colPrp1;
	}
	public String getColPrp2() {
		return colPrp2;
	}
	public void setColPrp2(String colPrp2) {
		this.colPrp2 = colPrp2;
	}
	public String getColPrp3() {
		return colPrp3;
	}
	public void setColPrp3(String colPrp3) {
		this.colPrp3 = colPrp3;
	}
	public String getColPrp4() {
		return colPrp4;
	}
	public void setColPrp4(String colPrp4) {
		this.colPrp4 = colPrp4;
	}
	public String getTableSourceType() {
		return tableSourceType;
	}
	public void setTableSourceType(String tableSourceType) {
		this.tableSourceType = tableSourceType;
	}
	public String getColId() {
		return colId;
	}
	public void setColId(String colId) {
		this.colId = colId;
	}
	public String getColAliasName() {
		return colAliasName;
	}
	public void setColAliasName(String colAliasName) {
		this.colAliasName = colAliasName;
	}
	public String getSortColumn() {
		return sortColumn;
	}
	public void setSortColumn(String sortColumn) {
		this.sortColumn = sortColumn;
	}
	public int getColDisplayTypeAt() {
		return colDisplayTypeAt;
	}
	public void setColDisplayTypeAt(int colDisplayTypeAt) {
		this.colDisplayTypeAt = colDisplayTypeAt;
	}
	public String getColDisplayType() {
		return colDisplayType;
	}
	public void setColDisplayType(String colDisplayType) {
		this.colDisplayType = colDisplayType;
	}
	public int getColAttributeTypeAt() {
		return colAttributeTypeAt;
	}
	public void setColAttributeTypeAt(int colAttributeTypeAt) {
		this.colAttributeTypeAt = colAttributeTypeAt;
	}
	public String getColAttributeType() {
		return colAttributeType;
	}
	public void setColAttributeType(String colAttributeType) {
		this.colAttributeType = colAttributeType;
	}
	public int getColExperssionTypeAt() {
		return colExperssionTypeAt;
	}
	public void setColExperssionTypeAt(int colExperssionTypeAt) {
		this.colExperssionTypeAt = colExperssionTypeAt;
	}
	public String getColExperssionType() {
		return colExperssionType;
	}
	public void setColExperssionType(String colExperssionType) {
		this.colExperssionType = colExperssionType;
	}
	public String getExperssionText() {
		return experssionText;
	}
	public void setExperssionText(String experssionText) {
		this.experssionText = experssionText;
	}
	public int getFormatTypeNt() {
		return formatTypeNt;
	}
	public void setFormatTypeNt(int formatTypeNt) {
		this.formatTypeNt = formatTypeNt;
	}
	public String getFormatType() {
		return formatType;
	}
	public void setFormatType(String formatType) {
		this.formatType = formatType;
	}
	public String getMagEnableFlag() {
		return magEnableFlag;
	}
	public void setMagEnableFlag(String magEnableFlag) {
		this.magEnableFlag = magEnableFlag;
	}
	public int getMagTypeNt() {
		return magTypeNt;
	}
	public void setMagTypeNt(int magTypeNt) {
		this.magTypeNt = magTypeNt;
	}
	public String getMagType() {
		return magType;
	}
	public void setMagType(String magType) {
		this.magType = magType;
	}
	public int getMagSelectionTypeAt() {
		return magSelectionTypeAt;
	}
	public void setMagSelectionTypeAt(int magSelectionTypeAt) {
		this.magSelectionTypeAt = magSelectionTypeAt;
	}
	public String getMagSelectionType() {
		return magSelectionType;
	}
	public void setMagSelectionType(String magSelectionType) {
		this.magSelectionType = magSelectionType;
	}
	public int getVccStatusNt() {
		return vccStatusNt;
	}
	public void setVccStatusNt(int vccStatusNt) {
		this.vccStatusNt = vccStatusNt;
	}
	public int getVccStatus() {
		return vccStatus;
	}
	public void setVccStatus(int vccStatus) {
		this.vccStatus = vccStatus;
	}
	public String getMagDefault() {
		return magDefault;
	}
	public void setMagDefault(String magDefault) {
		this.magDefault = magDefault;
	}
	public String getMagQueryId() {
		return magQueryId;
	}
	public void setMagQueryId(String magQueryId) {
		this.magQueryId = magQueryId;
	}
	public String getMagDisplayColumn() {
		return magDisplayColumn;
	}
	public void setMagDisplayColumn(String magDisplayColumn) {
		this.magDisplayColumn = magDisplayColumn;
	}
	public String getMagUseColumn() {
		return magUseColumn;
	}
	public void setMagUseColumn(String magUseColumn) {
		this.magUseColumn = magUseColumn;
	}
	public String getFolderIds() {
		return folderIds;
	}
	public void setFolderIds(String folderIds) {
		this.folderIds = folderIds;
	}
	public String getDbScriptString() {
		return dbScriptString;
	}
	public void setDbScriptString(String dbScriptString) {
		this.dbScriptString = dbScriptString;
	}
	public String getDatasourceUlLi() {
		return datasourceUlLi;
	}
	public void setDatasourceUlLi(String datasourceUlLi) {
		this.datasourceUlLi = datasourceUlLi;
	}
	public String getTreeUlLi() {
		return treeUlLi;
	}
	public void setTreeUlLi(String treeUlLi) {
		this.treeUlLi = treeUlLi;
	}
	public int getDatasourceUlLiCount() {
		return datasourceUlLiCount;
	}
	public void setDatasourceUlLiCount(int datasourceUlLiCount) {
		this.datasourceUlLiCount = datasourceUlLiCount;
	}
	public String getDatasourceUlLiMetaData() {
		return datasourceUlLiMetaData;
	}
	public void setDatasourceUlLiMetaData(String datasourceUlLiMetaData) {
		this.datasourceUlLiMetaData = datasourceUlLiMetaData;
	}
	public String getMainTreeUlLi() {
		return mainTreeUlLi;
	}
	public void setMainTreeUlLi(String mainTreeUlLi) {
		this.mainTreeUlLi = mainTreeUlLi;
	}
	public String getRelScriptString() {
		return relScriptString;
	}
	public void setRelScriptString(String relScriptString) {
		this.relScriptString = relScriptString;
	}
	public String getFromTableId() {
		return fromTableId;
	}
	public void setFromTableId(String fromTableId) {
		this.fromTableId = fromTableId;
	}
	public String getToTableId() {
		return toTableId;
	}
	public void setToTableId(String toTableId) {
		this.toTableId = toTableId;
	}
	public String getJoinTypeNt() {
		return joinTypeNt;
	}
	public void setJoinTypeNt(String joinTypeNt) {
		this.joinTypeNt = joinTypeNt;
	}
	public String getRelJoinType() {
		return relJoinType;
	}
	public void setRelJoinType(String relJoinType) {
		this.relJoinType = relJoinType;
	}
	public String getJoinString() {
		return joinString;
	}
	public void setJoinString(String joinString) {
		this.joinString = joinString;
	}
	public String getFilterCondition() {
		return filterCondition;
	}
	public void setFilterCondition(String filterCondition) {
		this.filterCondition = filterCondition;
	}
	public int getVcrStatusNt() {
		return vcrStatusNt;
	}
	public void setVcrStatusNt(int vcrStatusNt) {
		this.vcrStatusNt = vcrStatusNt;
	}
	public int getVcrStatus() {
		return vcrStatus;
	}
	public void setVcrStatus(int vcrStatus) {
		this.vcrStatus = vcrStatus;
	}
	public String getFromTableName() {
		return fromTableName;
	}
	public void setFromTableName(String fromTableName) {
		this.fromTableName = fromTableName;
	}
	public String getFromTableAliasName() {
		return fromTableAliasName;
	}
	public void setFromTableAliasName(String fromTableAliasName) {
		this.fromTableAliasName = fromTableAliasName;
	}
	public String getToTableName() {
		return toTableName;
	}
	public void setToTableName(String toTableName) {
		this.toTableName = toTableName;
	}
	public String getToTableAliasName() {
		return toTableAliasName;
	}
	public void setToTableAliasName(String toTableAliasName) {
		this.toTableAliasName = toTableAliasName;
	}
	public String getMainRelUlLi() {
		return mainRelUlLi;
	}
	public void setMainRelUlLi(String mainRelUlLi) {
		this.mainRelUlLi = mainRelUlLi;
	}
	public HashMap<String, ArrayList<VcConfigMainVb>> getFolderHashMap() {
		return folderHashMap;
	}
	public void setFolderHashMap(HashMap<String, ArrayList<VcConfigMainVb>> folderHashMap) {
		this.folderHashMap = folderHashMap;
	}
	public String getFolderId() {
		return folderId;
	}
	public void setFolderId(String folderId) {
		this.folderId = folderId;
	}
	public String getFolderName() {
		return folderName;
	}
	public void setFolderName(String folderName) {
		this.folderName = folderName;
	}
	public String getSortFolder() {
		return sortFolder;
	}
	public void setSortFolder(String sortFolder) {
		this.sortFolder = sortFolder;
	}
	public int getVcfStatusNt() {
		return vcfStatusNt;
	}
	public void setVcfStatusNt(int vcfStatusNt) {
		this.vcfStatusNt = vcfStatusNt;
	}
	public int getVcfStatus() {
		return vcfStatus;
	}
	public void setVcfStatus(int vcfStatus) {
		this.vcfStatus = vcfStatus;
	}
	public String getMainFolderUlLi() {
		return mainFolderUlLi;
	}
	public void setMainFolderUlLi(String mainFolderUlLi) {
		this.mainFolderUlLi = mainFolderUlLi;
	}
	public String getFolderColDeleteStr() {
		return folderColDeleteStr;
	}
	public void setFolderColDeleteStr(String folderColDeleteStr) {
		this.folderColDeleteStr = folderColDeleteStr;
	}
	public HashMap<String, String> getFolderColDeleteHashMap() {
		return folderColDeleteHashMap;
	}
	public void setFolderColDeleteHashMap(HashMap<String, String> folderColDeleteHashMap) {
		this.folderColDeleteHashMap = folderColDeleteHashMap;
	}
	public String getFolderScriptString() {
		return folderScriptString;
	}
	public void setFolderScriptString(String folderScriptString) {
		this.folderScriptString = folderScriptString;
	}
	public String getHashVariable() {
		return hashVariable;
	}
	public void setHashVariable(String hashVariable) {
		this.hashVariable = hashVariable;
	}
	public String getHvDescription() {
		return hvDescription;
	}
	public void setHvDescription(String hvDescription) {
		this.hvDescription = hvDescription;
	}
	public int getColTypeAt() {
		return colTypeAt;
	}
	public void setColTypeAt(int colTypeAt) {
		this.colTypeAt = colTypeAt;
	}
	public String getColType() {
		return colType;
	}
	public void setColType(String colType) {
		this.colType = colType;
	}
	public String getSortHv() {
		return sortHv;
	}
	public void setSortHv(String sortHv) {
		this.sortHv = sortHv;
	}
	public int getVchvStatusNt() {
		return vchvStatusNt;
	}
	public void setVchvStatusNt(int vchvStatusNt) {
		this.vchvStatusNt = vchvStatusNt;
	}
	public int getVchvStatus() {
		return vchvStatus;
	}
	public void setVchvStatus(int vchvStatus) {
		this.vchvStatus = vchvStatus;
	}
	public String getMainHashVariableUlLi() {
		return mainHashVariableUlLi;
	}
	public void setMainHashVariableUlLi(String mainHashVariableUlLi) {
		this.mainHashVariableUlLi = mainHashVariableUlLi;
	}
	public String getHashVariableScriptString() {
		return hashVariableScriptString;
	}
	public void setHashVariableScriptString(String hashVariableScriptString) {
		this.hashVariableScriptString = hashVariableScriptString;
	}
	public String getQueryDescription() {
		return queryDescription;
	}
	public void setQueryDescription(String queryDescription) {
		this.queryDescription = queryDescription;
	}
	public String getAccessControlScript() {
		return accessControlScript;
	}
	public void setAccessControlScript(String accessControlScript) {
		this.accessControlScript = accessControlScript;
	}
}
