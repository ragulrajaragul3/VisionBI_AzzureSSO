package com.vision.vb;

import java.util.List;

public class CatalogVb extends CommonVb {

	private static final long serialVersionUID = 1L;
	private String catalogueId;
	private String catalogueDescription;
	private List<RCReportVb> reports;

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
	public List<RCReportVb> getReports() {
		return reports;
	}
	public void setReports(List<RCReportVb> reports) {
		this.reports = reports;
	}
}