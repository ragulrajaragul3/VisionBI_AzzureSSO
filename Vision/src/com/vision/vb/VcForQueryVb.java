package com.vision.vb;

import java.util.List;

public class VcForQueryVb extends CommonVb {

	private static final long serialVersionUID = 1L;
	private String catalogueId;
	private String catalogueDescription;
	private List<VcForQueryReportVb> reports;
	
	private String queryId = "";
	private int databaseTypeAt = 1082;
	private String databaseType = "MACROVAR";
	private String databaseConnectivityDetails = "";
	private int lookupDataLoadingAt = 1088;
	private String lookupDataLoading = "";
	private String sqlQuery = "";
	private String stgQuery1 = "";
	private String stgQuery2 = "";
	private String stgQuery3 = "";
	private String postQuery = "";
	private String queryDescription = "";
	private String columnsMetadataXML = "";
	private int joinClause=0;

	public String getCatalogueId() {
		return catalogueId;
	}
	public void setCatalogueId(String catalogueId) {
		this.catalogueId = catalogueId;
	}
	public String getCatalogueDescription() {
		return catalogueDescription;
	}
	public void setCatalogueDescription(String catalogueDescription) {
		this.catalogueDescription = catalogueDescription;
	}
	public List<VcForQueryReportVb> getReports() {
		return reports;
	}
	public void setReports(List<VcForQueryReportVb> reports) {
		this.reports = reports;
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
	public String getSqlQuery() {
		return sqlQuery;
	}
	public void setSqlQuery(String sqlQuery) {
		this.sqlQuery = sqlQuery;
	}
	public String getStgQuery1() {
		return stgQuery1;
	}
	public void setStgQuery1(String stgQuery1) {
		this.stgQuery1 = stgQuery1;
	}
	public String getStgQuery2() {
		return stgQuery2;
	}
	public void setStgQuery2(String stgQuery2) {
		this.stgQuery2 = stgQuery2;
	}
	public String getStgQuery3() {
		return stgQuery3;
	}
	public void setStgQuery3(String stgQuery3) {
		this.stgQuery3 = stgQuery3;
	}
	public String getPostQuery() {
		return postQuery;
	}
	public void setPostQuery(String postQuery) {
		this.postQuery = postQuery;
	}
	public String getQueryDescription() {
		return queryDescription;
	}
	public void setQueryDescription(String queryDescription) {
		this.queryDescription = queryDescription;
	}
	public String getColumnsMetadataXML() {
		return columnsMetadataXML;
	}
	public void setColumnsMetadataXML(String columnsMetadataXML) {
		this.columnsMetadataXML = columnsMetadataXML;
	}
	public int getJoinClause() {
		return joinClause;
	}
	public void setJoinClause(int joinClause) {
		this.joinClause = joinClause;
	}
	
	
}