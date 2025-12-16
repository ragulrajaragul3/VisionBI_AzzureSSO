package com.vision.vb;

public class KpiDefinitionsVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	private String country = "";
	private String leBook = "";
	private String KPIId = "";
	private String KPIIdDesc = "";
	private String query1 = "";
	private String query2 = "";
	private int KPIStatusNt = 1;
	private int KPIStatus = -1;
	private int	typeAt =  603;
	private String	type = "-1";
	private String	templateId = "";
	private String templateDesc = "";
	private String defaultWeightage = "";
	private String budgetQuery = "";
	private int categoryNt = 209;
	private int category = -1;
	private int subCategoryNt = 210;
	private int subCategory = -1;
	
	public String getBudgetQuery() {
		return budgetQuery;
	}
	public void setBudgetQuery(String budgetQuery) {
		this.budgetQuery = budgetQuery;
	}
	public int getCategoryNt() {
		return categoryNt;
	}
	public void setCategoryNt(int categoryNt) {
		this.categoryNt = categoryNt;
	}
	public int getCategory() {
		return category;
	}
	public void setCategory(int category) {
		this.category = category;
	}
	public int getSubCategoryNt() {
		return subCategoryNt;
	}
	public void setSubCategoryNt(int subCategoryNt) {
		this.subCategoryNt = subCategoryNt;
	}
	public int getSubCategory() {
		return subCategory;
	}
	public void setSubCategory(int subCategory) {
		this.subCategory = subCategory;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getLeBook() {
		return leBook;
	}
	public void setLeBook(String leBook) {
		this.leBook = leBook;
	}
	public int getKPIStatusNt() {
		return KPIStatusNt;
	}
	public void setKPIStatusNt(int statusNt) {
		KPIStatusNt = statusNt;
	}
	public int getKPIStatus() {
		return KPIStatus;
	}
	public void setKPIStatus(int status) {
		KPIStatus = status;
	}
	public String getKPIId() {
		return KPIId;
	}
	public void setKPIId(String id) {
		KPIId = id;
	}
	public String getKPIIdDesc() {
		return KPIIdDesc;
	}
	public void setKPIIdDesc(String idDesc) {
		KPIIdDesc = idDesc;
	}
	public int getTypeAt() {
		return typeAt;
	}
	public void setTypeAt(int typeAt) {
		this.typeAt = typeAt;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getQuery1() {
		return query1;
	}
	public void setQuery1(String query1) {
		this.query1 = query1;
	}
	public String getQuery2() {
		return query2;
	}
	public void setQuery2(String query2) {
		this.query2 = query2;
	}
	public String getTemplateId() {
		return templateId;
	}
	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}
	public String getTemplateDesc() {
		return templateDesc;
	}
	public void setTemplateDesc(String templateDesc) {
		this.templateDesc = templateDesc;
	}
	public String getDefaultWeightage() {
		return defaultWeightage;
	}
	public void setDefaultWeightage(String defaultWeightage) {
		this.defaultWeightage = defaultWeightage;
	}
}
