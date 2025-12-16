package com.vision.vb;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;

public class VcQueriesSrcVb extends CommonVb{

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
	private int vcqStatusNt = 1;
	private int vcqStatus = -1;
	private String queryDescription = "";
	private String queryValidFlag = "F";
	private String queryColumnXML = "";
	private String hashVariableScript = "";
	private int queryTypeAt = 4507;
	private String queryType = "";
	private String databaseConnectivityDetails1 = "";
	private String databaseConnectivityDetails2 = "";
	private String databaseConnectivityDetails3 = "";
	private int formatTypeNt = 40;
	private int formatType =  -1;
	private int colDisplayTypeAt = 2000;
	private String colDisplayType = "-1";
	private String columnsMetadataXML = "";
	private String reportType = "";
	private String exportAs = "";
	private ArrayList<VcRGColumnMetadataVb> colMetadataAL=null;
	
	public ArrayList<VcRGColumnMetadataVb> getColMetadataAL() {
		return colMetadataAL;
	}
	public void setColMetadataAL(ArrayList<VcRGColumnMetadataVb> colMetadataAL) {
		this.colMetadataAL = colMetadataAL;
	}
	public String getExportAs() {
		return exportAs;
	}
	public void setExportAs(String exportAs) {
		this.exportAs = exportAs;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	private String tableName = "";
	private String colPrp1 = "";

	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getColPrp1() {
		return colPrp1;
	}
	public void setColPrp1(String colPrp1) {
		this.colPrp1 = colPrp1;
	}
	public String getColumnsMetadataXML() {
		return columnsMetadataXML;
	}
	public void setColumnsMetadataXML(String columnsMetadataXML) {
		this.columnsMetadataXML = columnsMetadataXML;
	}
	public int getFormatTypeNt() {
		return formatTypeNt;
	}
	public void setFormatTypeNt(int formatTypeNt) {
		this.formatTypeNt = formatTypeNt;
	}
	
	public int getFormatType() {
		return formatType;
	}
	public void setFormatType(int formatType) {
		this.formatType = formatType;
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
	public String getQueryColumnXML() {
		return queryColumnXML;
	}
	public void setQueryColumnXML(String queryColumnXML) {
		this.queryColumnXML = queryColumnXML;
	}
	public String getQueryValidFlag() {
		return queryValidFlag;
	}
	public void setQueryValidFlag(String queryValidFlag) {
		this.queryValidFlag = queryValidFlag;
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
	public String getQueryDescription() {
		return queryDescription;
	}
	public void setQueryDescription(String queryDescription) {
		this.queryDescription = queryDescription;
	}
	public String getHashVariableScript() {
		return hashVariableScript;
	}
	public void setHashVariableScript(String hashVariableScript) {
		this.hashVariableScript = hashVariableScript;
	}
}