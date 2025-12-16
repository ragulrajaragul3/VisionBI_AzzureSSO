package com.vision.vb;

/**
 * @author DD
 *
 */
public class SelfBIReportGeneraionAuditVb {
	public String reportId = "";
	public String subReportId = "";
	public String reportType = "D";
	public String reportGenerationType = "D";
	public String makerId = "";
	public String makerName = "";
	public int auditTrailSequenceId;
	public String auditDescription = "";
	public String auditDescriptionDetail = "";
	
	public String getReportId() {
		return reportId;
	}
	public void setReportId(String reportId) {
		this.reportId = reportId;
	}
	public String getSubReportId() {
		return subReportId;
	}
	public void setSubReportId(String subReportId) {
		this.subReportId = subReportId;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public String getReportGenerationType() {
		return reportGenerationType;
	}
	public void setReportGenerationType(String reportGenerationType) {
		this.reportGenerationType = reportGenerationType;
	}
	public String getMakerId() {
		return makerId;
	}
	public void setMakerId(String makerId) {
		this.makerId = makerId;
	}
	public String getMakerName() {
		return makerName;
	}
	public void setMakerName(String makerName) {
		this.makerName = makerName;
	}
	public int getAuditTrailSequenceId() {
		return auditTrailSequenceId;
	}
	public void setAuditTrailSequenceId(int auditTrailSequenceId) {
		this.auditTrailSequenceId = auditTrailSequenceId;
	}
	public String getAuditDescription() {
		return auditDescription;
	}
	public void setAuditDescription(String auditDescription) {
		this.auditDescription = auditDescription;
	}
	public String getAuditDescriptionDetail() {
		return auditDescriptionDetail;
	}
	public void setAuditDescriptionDetail(String auditDescriptionDetail) {
		this.auditDescriptionDetail = auditDescriptionDetail;
	}
}
