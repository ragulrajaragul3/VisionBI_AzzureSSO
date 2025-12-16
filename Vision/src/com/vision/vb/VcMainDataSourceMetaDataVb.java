package com.vision.vb;

import java.util.List;

/**
 * @author DD
 *
 */
public class VcMainDataSourceMetaDataVb {
	
	private String tableName = "";
	private String columnName = "";
	private String columnType = "";
	private String tabColumsMetaData = "";
	private List<VcMainDataSourceMetaDataVb> child;
	private String databaseConnectivityDetails = "";
	private String jsonFormationFor = "";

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
	public String getColumnType() {
		return columnType;
	}
	public void setColumnType(String columnType) {
		this.columnType = columnType;
	}
	public List<VcMainDataSourceMetaDataVb> getChild() {
		return child;
	}
	public void setChild(List<VcMainDataSourceMetaDataVb> child) {
		this.child = child;
	}
	public String getDatabaseConnectivityDetails() {
		return databaseConnectivityDetails;
	}
	public void setDatabaseConnectivityDetails(String databaseConnectivityDetails) {
		this.databaseConnectivityDetails = databaseConnectivityDetails;
	}
	public String getJsonFormationFor() {
		return jsonFormationFor;
	}
	public void setJsonFormationFor(String jsonFormationFor) {
		this.jsonFormationFor = jsonFormationFor;
	}
	public String getTabColumsMetaData() {
		return tabColumsMetaData;
	}
	public void setTabColumsMetaData(String tabColumsMetaData) {
		this.tabColumsMetaData = tabColumsMetaData;
	}
}