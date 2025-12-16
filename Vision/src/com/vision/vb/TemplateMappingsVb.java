
	package com.vision.vb;

	public class TemplateMappingsVb extends CommonVb{
		
		private static final long serialVersionUID = -2010835009684844752L;
		private String TemplateID ="";
		private int ReportTypeAT = 1085;
		private String ReportType = "";
		private String RowStart ="-1";
		private String RowEnd = "-1";
		private int ColStart = -1;
		private int ColEnd = -1;
//		private String SpecificCellList = "";
		private int Mappings_Status_NT = 1010;
		private int Mappings_Status = -1;
		private String dbReportType = "";
		
		public String getDbReportType() {
			return dbReportType;
		}
		public void setDbReportType(String dbReportType) {
			this.dbReportType = dbReportType;
		}
		public String getTemplateID() {
			return TemplateID;
		}
		public void setTemplateID(String templateID) {
			TemplateID = templateID;
		}
		public int getReportTypeAT() {
			return ReportTypeAT;
		}
		public void setReportTypeAT(int reportTypeAT) {
			ReportTypeAT = reportTypeAT;
		}
		public String getReportType() {
			return ReportType;
		}
		public void setReportType(String reportType) {
			ReportType = reportType;
		}
		public String getRowStart() {
			return RowStart;
		}
		public void setRowStart(String rowStart) {
			RowStart = rowStart;
		}
		public String getRowEnd() {
			return RowEnd;
		}
		public void setRowEnd(String rowEnd) {
			RowEnd = rowEnd;
		}
		public int getColStart() {
			return ColStart;
		}
		public void setColStart(int colStart) {
			ColStart = colStart;
		}
		public int getColEnd() {
			return ColEnd;
		}
		public void setColEnd(int colEnd) {
			ColEnd = colEnd;
		}
		/*public String getSpecificCellList() {
			return SpecificCellList;
		}
		public void setSpecificCellList(String specificCellList) {
			SpecificCellList = specificCellList;
		}*/
		public int getMappings_Status_NT() {
			return Mappings_Status_NT;
		}
		public void setMappings_Status_NT(int mappings_Status_NT) {
			Mappings_Status_NT = mappings_Status_NT;
		}
		public int getMappings_Status() {
			return Mappings_Status;
		}
		public void setMappings_Status(int mappings_Status) {
			Mappings_Status = mappings_Status;
		}
		public static long getSerialversionuid() {
			return serialVersionUID;
		}
	}