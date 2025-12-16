package com.vision.vb;

public class WidgetConfigurationVb extends CommonVb{
	private String	product = "";
	private int	openedToday =  0;
	private int	closedToday =  0;
	private int	openedMTD =  0;
	private int	closedMTD =  0;
	
	private String dataSource = "";
	private String visionSBU = "";
	private int	balance = 0;

	private String category = "";
	private String dividend1;
	private String dividend2;
	private String dividend3;
	private String divisor1;
	private String divisor2;
	private String divisor3;
	private String businessDate = "";//VISION_BUSINESS_DATE

	private String reportId= "";//Report_ID - Key Field
	private int	visionId =  0;//VISION_ID - Key Field
	private int	userPrefReportStatusNt = 1;//USER_PREF_STATUS_NT
	private int	userPrefReportStatus = 0;//USER_PREF_STATUS
	private int	sequenceNo =  0;//SEQUENCE_NO - Key Field
	private int	subSequenceNo =  0;//SEQUENCE_NO - Key Field
	private int recordIndicatr = 0;
	private String userName;
	private String panel1Widgets;
	private String panel2Widgets;
	private String panel3Widgets;
	private String panel4Widgets;
	private String panel5Widgets;

	private String panel1WidgetsName;
	private String panel2WidgetsName;
	private String panel3WidgetsName;
	private String panel4WidgetsName;
	private String panel5WidgetsName;
	
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public int getOpenedToday() {
		return openedToday;
	}
	public void setOpenedToday(int openedToday) {
		this.openedToday = openedToday;
	}
	public int getClosedToday() {
		return closedToday;
	}
	public void setClosedToday(int closedToday) {
		this.closedToday = closedToday;
	}
	public int getOpenedMTD() {
		return openedMTD;
	}
	public void setOpenedMTD(int openedMTD) {
		this.openedMTD = openedMTD;
	}
	public int getClosedMTD() {
		return closedMTD;
	}
	public void setClosedMTD(int closedMTD) {
		this.closedMTD = closedMTD;
	}
	public String getDataSource() {
		return dataSource;
	}
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}
	public String getVisionSBU() {
		return visionSBU;
	}
	public void setVisionSBU(String visionSBU) {
		this.visionSBU = visionSBU;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getDividend1() {
		return dividend1;
	}
	public void setDividend1(String dividend1) {
		this.dividend1 = dividend1;
	}
	public String getDividend2() {
		return dividend2;
	}
	public void setDividend2(String dividend2) {
		this.dividend2 = dividend2;
	}
	public String getDividend3() {
		return dividend3;
	}
	public void setDividend3(String dividend3) {
		this.dividend3 = dividend3;
	}
	public String getDivisor1() {
		return divisor1;
	}
	public void setDivisor1(String divisor1) {
		this.divisor1 = divisor1;
	}
	public String getDivisor2() {
		return divisor2;
	}
	public void setDivisor2(String divisor2) {
		this.divisor2 = divisor2;
	}
	public String getDivisor3() {
		return divisor3;
	}
	public void setDivisor3(String divisor3) {
		this.divisor3 = divisor3;
	}
	public String getBusinessDate() {
		return businessDate;
	}
	public void setBusinessDate(String businessDate) {
		this.businessDate = businessDate;
	}
	public int getVisionId() {
		return visionId;
	}
	public void setVisionId(int visionId) {
		this.visionId = visionId;
	}
	public int getUserPrefReportStatusNt() {
		return userPrefReportStatusNt;
	}
	public void setUserPrefReportStatusNt(int userPrefReportStatusNt) {
		this.userPrefReportStatusNt = userPrefReportStatusNt;
	}
	public int getUserPrefReportStatus() {
		return userPrefReportStatus;
	}
	public void setUserPrefReportStatus(int userPrefReportStatus) {
		this.userPrefReportStatus = userPrefReportStatus;
	}
	public String getReportId() {
		return reportId;
	}
	public void setReportId(String reportId) {
		this.reportId = reportId;
	}
	public int getSequenceNo() {
		return sequenceNo;
	}
	public void setSequenceNo(int sequenceNo) {
		this.sequenceNo = sequenceNo;
	}
	public int getRecordIndicatr() {
		return recordIndicatr;
	}
	public void setRecordIndicatr(int recordIndicatr) {
		this.recordIndicatr = recordIndicatr;
	}
	public int getSubSequenceNo() {
		return subSequenceNo;
	}
	public void setSubSequenceNo(int subSequenceNo) {
		this.subSequenceNo = subSequenceNo;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPanel1Widgets() {
		return panel1Widgets;
	}
	public void setPanel1Widgets(String panel1Widgets) {
		this.panel1Widgets = panel1Widgets;
	}
	public String getPanel2Widgets() {
		return panel2Widgets;
	}
	public void setPanel2Widgets(String panel2Widgets) {
		this.panel2Widgets = panel2Widgets;
	}
	public String getPanel3Widgets() {
		return panel3Widgets;
	}
	public void setPanel3Widgets(String panel3Widgets) {
		this.panel3Widgets = panel3Widgets;
	}
	public String getPanel4Widgets() {
		return panel4Widgets;
	}
	public void setPanel4Widgets(String panel4Widgets) {
		this.panel4Widgets = panel4Widgets;
	}
	public String getPanel5Widgets() {
		return panel5Widgets;
	}
	public void setPanel5Widgets(String panel5Widgets) {
		this.panel5Widgets = panel5Widgets;
	}
	public String getPanel1WidgetsName() {
		return panel1WidgetsName;
	}
	public void setPanel1WidgetsName(String panel1WidgetsName) {
		this.panel1WidgetsName = panel1WidgetsName;
	}
	public String getPanel2WidgetsName() {
		return panel2WidgetsName;
	}
	public void setPanel2WidgetsName(String panel2WidgetsName) {
		this.panel2WidgetsName = panel2WidgetsName;
	}
	public String getPanel3WidgetsName() {
		return panel3WidgetsName;
	}
	public void setPanel3WidgetsName(String panel3WidgetsName) {
		this.panel3WidgetsName = panel3WidgetsName;
	}
	public String getPanel4WidgetsName() {
		return panel4WidgetsName;
	}
	public void setPanel4WidgetsName(String panel4WidgetsName) {
		this.panel4WidgetsName = panel4WidgetsName;
	}
	public String getPanel5WidgetsName() {
		return panel5WidgetsName;
	}
	public void setPanel5WidgetsName(String panel5WidgetsName) {
		this.panel5WidgetsName = panel5WidgetsName;
	}
}
