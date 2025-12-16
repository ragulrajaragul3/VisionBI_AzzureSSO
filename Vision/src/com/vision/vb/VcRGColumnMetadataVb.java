package com.vision.vb;

public class VcRGColumnMetadataVb extends CommonVb{
	
	private String colName = "";
	private String colDisplayName = "";
	private String colDisplayType = "";
	private String colDisplayOrder = "";
	private String maskingBy = "";
	private String groupBy = "";
	private String subTotal = "";
	private String subHeader = "";
	private String subTitle = "";
	private String sortBy = "";
	private String style = "";
	private String colAttributeType = "";
	private String aggrigateFunction = "";
	private String conditionId = "";
	private String conditionalXml = "";
	private String conditionalXmlIdentifier = "";
	private String tableId = "";
	private String tableName = "";
	private String tableAliasName = "";
	private String colId = "";
	private String colActualName = "";
	private String columnCriteria = "";
	private String criteriaValue1 = "";
	private String criteriaValue2 = "";
	private boolean isDrillDown = false;
	private String drillDownProp = "";
	private boolean isScalingFactor = false;
	private String scalingProp = "";
	private String maskingType = "";
	private String maskingFirstPartial = "";
	private String colFormat="";
	private String maskingLastPartial = "";
	private String grandTotalBy = "";
	private String colType = "";
	private String maskingChar = "";
	
	public String getGrandTotalBy() {
		return grandTotalBy;
	}
	public void setGrandTotalBy(String grandTotalBy) {
		this.grandTotalBy = grandTotalBy;
	}
	public String getColFormat() {
		return colFormat;
	}
	public void setColFormat(String colFormat) {
		this.colFormat = colFormat;
	}
	public String getColDisplayOrder() {
		return colDisplayOrder;
	}
	public void setColDisplayOrder(String colDisplayOrder) {
		this.colDisplayOrder = colDisplayOrder;
	}
	public String getColType() {
		return colType;
	}
	public void setColType(String colType) {
		this.colType = colType;
	}
	
	public String getColName() {
		return colName;
	}
	public void setColName(String colName) {
		this.colName = colName;
	}
	public String getColDisplayType() {
		return colDisplayType;
	}
	public void setColDisplayType(String colDisplayType) {
		this.colDisplayType = colDisplayType;
	}
	public String getGroupBy() {
		return groupBy;
	}
	public void setGroupBy(String groupBy) {
		this.groupBy = groupBy;
	}
	public String getSubTotal() {
		return subTotal;
	}
	public void setSubTotal(String subTotal) {
		this.subTotal = subTotal;
	}
	public String getSubHeader() {
		return subHeader;
	}
	public void setSubHeader(String subHeader) {
		this.subHeader = subHeader;
	}
	public String getSubTitle() {
		return subTitle;
	}
	public void setSubTitle(String subTitle) {
		this.subTitle = subTitle;
	}
	public String getSortBy() {
		return sortBy;
	}
	public void setSortBy(String sortBy) {
		this.sortBy = sortBy;
	}
	public String getStyle() {
		return style;
	}
	public void setStyle(String style) {
		this.style = style;
	}
	public String getColAttributeType() {
		return colAttributeType;
	}
	public void setColAttributeType(String colAttributeType) {
		this.colAttributeType = colAttributeType;
	}
	public String getAggrigateFunction() {
		return aggrigateFunction;
	}
	public void setAggrigateFunction(String aggrigateFunction) {
		this.aggrigateFunction = aggrigateFunction;
	}
	public String getConditionId() {
		return conditionId;
	}
	public void setConditionId(String conditionId) {
		this.conditionId = conditionId;
	}
	public String getConditionalXml() {
		return conditionalXml;
	}
	public void setConditionalXml(String conditionalXml) {
		this.conditionalXml = conditionalXml;
	}
	public String getConditionalXmlIdentifier() {
		return conditionalXmlIdentifier;
	}
	public void setConditionalXmlIdentifier(String conditionalXmlIdentifier) {
		this.conditionalXmlIdentifier = conditionalXmlIdentifier;
	}
	public String getTableId() {
		return tableId;
	}
	public void setTableId(String tableId) {
		this.tableId = tableId;
	}
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getTableAliasName() {
		return tableAliasName;
	}
	public void setTableAliasName(String tableAliasName) {
		this.tableAliasName = tableAliasName;
	}
	public String getColId() {
		return colId;
	}
	public void setColId(String colId) {
		this.colId = colId;
	}
	public String getColActualName() {
		return colActualName;
	}
	public void setColActualName(String colActualName) {
		this.colActualName = colActualName;
	}
	public String getColumnCriteria() {
		return columnCriteria;
	}
	public void setColumnCriteria(String columnCriteria) {
		this.columnCriteria = columnCriteria;
	}
	public String getCriteriaValue1() {
		return criteriaValue1;
	}
	public void setCriteriaValue1(String criteriaValue1) {
		this.criteriaValue1 = criteriaValue1;
	}
	public String getCriteriaValue2() {
		return criteriaValue2;
	}
	public void setCriteriaValue2(String criteriaValue2) {
		this.criteriaValue2 = criteriaValue2;
	}
	public boolean isDrillDown() {
		return isDrillDown;
	}
	public void setDrillDown(boolean isDrillDown) {
		this.isDrillDown = isDrillDown;
	}
	public String getDrillDownProp() {
		return drillDownProp;
	}
	public void setDrillDownProp(String drillDownProp) {
		this.drillDownProp = drillDownProp;
	}
	public boolean isScalingFactor() {
		return isScalingFactor;
	}
	public void setScalingFactor(boolean isScalingFactor) {
		this.isScalingFactor = isScalingFactor;
	}
	public String getScalingProp() {
		return scalingProp;
	}
	public void setScalingProp(String scalingProp) {
		this.scalingProp = scalingProp;
	}
	public String getMaskingBy() {
		return maskingBy;
	}
	public void setMaskingBy(String maskingBy) {
		this.maskingBy = maskingBy;
	}
	public String getMaskingChar() {
		return maskingChar;
	}
	public void setMaskingChar(String maskingChar) {
		this.maskingChar = maskingChar;
	}
	public String getMaskingType() {
		return maskingType;
	}
	public void setMaskingType(String maskingType) {
		this.maskingType = maskingType;
	}

	public String getMaskingFirstPartial() {
		return maskingFirstPartial;
	}
	public void setMaskingFirstPartial(String maskingFirstPartial) {
		this.maskingFirstPartial = maskingFirstPartial;
	}
	public String getMaskingLastPartial() {
		return maskingLastPartial;
	}
	public void setMaskingLastPartial(String maskingLastPartial) {
		this.maskingLastPartial = maskingLastPartial;
	}
	public String getColDisplayName() {
		return colDisplayName;
	}
	public void setColDisplayName(String colDisplayName) {
		this.colDisplayName = colDisplayName;
	}
		
}