package com.vision.vb;

public class VcForQueryColumnsVb extends CommonVb {
	
	private String catalogId;
	private String tableId;
	private String tableName;
	private String alias;
	private boolean aliasRequired = false;
	private String colName;
	private String colId;
	private String colDisplayType;
	private String colType;
	private String joinCondition;
	private int vccStatusNt =0;
	private int vccStatus = -1;
	private int formatType = -1;
	private int formatTypeNt = 40;
	
	private String magEnableFlag = "";
	private int magTypeNt = 2002;
	private int magType = 1;
	private int magSelectionTypeAt = 2007;
	private String magSelectionType = "";
	private String magDefault = "";
	private String magQueryId = "";
	private String magDisplayColumn = "";
	private String magUseColumn = "";
	private String subQueryColumns = "";
	private String colExperssionType = "";
	
	public String getCatalogId() {
		return catalogId;
	}
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	public String getTableId() {
		return tableId;
	}
	public void setTableId(String tableId) {
		this.tableId = tableId;
	}
	public String getColName() {
		return colName;
	}
	public void setColName(String colName) {
		this.colName = colName;
	}
	public String getColId() {
		return colId;
	}
	public void setColId(String colId) {
		this.colId = colId;
	}
	public String getColDisplayType() {
		return colDisplayType;
	}
	public void setColDisplayType(String colDisplayType) {
		this.colDisplayType = colDisplayType;
	}
	public String getColType() {
		return colType;
	}
	public void setColType(String colType) {
		this.colType = colType;
	}
	public String getJoinCondition() {
		return joinCondition;
	}
	public void setJoinCondition(String joinCondition) {
		this.joinCondition = joinCondition;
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
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getAlias() {
		return alias;
	}
	public void setAlias(String alias) {
		this.alias = alias;
	}
	public int getFormatType() {
		return formatType;
	}
	public void setFormatType(int formatType) {
		this.formatType = formatType;
	}
	public int getFormatTypeNt() {
		return formatTypeNt;
	}
	public void setFormatTypeNt(int formatTypeNt) {
		this.formatTypeNt = formatTypeNt;
	}
	public boolean isAliasRequired() {
		return aliasRequired;
	}
	public void setAliasRequired(boolean aliasRequired) {
		this.aliasRequired = aliasRequired;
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
	public int getMagType() {
		return magType;
	}
	public void setMagType(int magType) {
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
	public String getSubQueryColumns() {
		return subQueryColumns;
	}
	public void setSubQueryColumns(String subQueryColumns) {
		this.subQueryColumns = subQueryColumns;
	}
	public String getColExperssionType() {
		return colExperssionType;
	}
	public void setColExperssionType(String colExperssionType) {
		this.colExperssionType = colExperssionType;
	}
}
