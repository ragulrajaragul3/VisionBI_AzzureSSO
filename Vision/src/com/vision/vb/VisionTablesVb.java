package com.vision.vb;

public class VisionTablesVb extends CommonVb {
	
	private static final long serialVersionUID = 9178697087884747352L;
	private String tableName = "";//TABLE_NAME - Key Field
	private String tableDescription = "";//TABLE_DESCRIPTION
	private String dbName = "";//DB_NAME
	private String dbOwner = "";//DB_OWNER
	private int menuGroupNt = 0;//MENU_GROUP_NT
	private int menuGroup = -1;//MENU_GROUP
	private String backupFrequency = "-1";//BACKUP_FREQUENCY
	private String backupLocation = "";//BACKUP_LOCATION
	private String monthEndBackup = "";//MONTH_END_BACKUP
	private String yearEndBackup = "";//YEAR_END_BACKUP
	private String dateLastBackup = "";//DATE_LAST_BACKUP
	private String uploadAllowed = "";//UPLOAD_ALLOWED
	private int	uploadGroupNt =  0;//UPLOAD_GROUP_NT
	private int	uploadGroup = -1;//UPLOAD_GROUP
	private String dailyTruncate = "";//DAILY_TRUNCATE
	private String deleteType = "";//DELETE_TYPE
	private String monthEndTruncate = "";//MONTH_END_TRUNCATE
	private String yearlyTruncate = "";//YEARLY_TRUNCATE
	private String verificationReqd = "";//VERIFICATION_REQD
	private String tableAttribute1= "";//TABLE_ATTRIBUTE_1
	private String tableAttribute2= "";//TABLE_ATTRIBUTE_2
	private int	tableStatusNt = 1;//TABLE_STATUS_NT
	private int	tableStatus = -1;//TABLE_STATUS
	
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getTableDescription() {
		return tableDescription;
	}
	public void setTableDescription(String tableDescription) {
		this.tableDescription = tableDescription;
	}
	public String getDbName() {
		return dbName;
	}
	public void setDbName(String dbName) {
		this.dbName = dbName;
	}
	public String getDbOwner() {
		return dbOwner;
	}
	public void setDbOwner(String dbOwner) {
		this.dbOwner = dbOwner;
	}
	public int getMenuGroupNt() {
		return menuGroupNt;
	}
	public void setMenuGroupNt(int menuGroupNt) {
		this.menuGroupNt = menuGroupNt;
	}
	public int getMenuGroup() {
		return menuGroup;
	}
	public void setMenuGroup(int menuGroup) {
		this.menuGroup = menuGroup;
	}
	public String getBackupFrequency() {
		return backupFrequency;
	}
	public void setBackupFrequency(String backupFrequency) {
		this.backupFrequency = backupFrequency;
	}
	public String getBackupLocation() {
		return backupLocation;
	}
	public void setBackupLocation(String backupLocation) {
		this.backupLocation = backupLocation;
	}
	public String getMonthEndBackup() {
		return monthEndBackup;
	}
	public void setMonthEndBackup(String monthEndBackup) {
		this.monthEndBackup = monthEndBackup;
	}
	public String getYearEndBackup() {
		return yearEndBackup;
	}
	public void setYearEndBackup(String yearEndBackup) {
		this.yearEndBackup = yearEndBackup;
	}
	public String getDateLastBackup() {
		return dateLastBackup;
	}
	public void setDateLastBackup(String dateLastBackup) {
		this.dateLastBackup = dateLastBackup;
	}
	public String getUploadAllowed() {
		return uploadAllowed;
	}
	public void setUploadAllowed(String uploadAllowed) {
		this.uploadAllowed = uploadAllowed;
	}
	public int getUploadGroupNt() {
		return uploadGroupNt;
	}
	public void setUploadGroupNt(int uploadGroupNt) {
		this.uploadGroupNt = uploadGroupNt;
	}
	public int getUploadGroup() {
		return uploadGroup;
	}
	public void setUploadGroup(int uploadGroup) {
		this.uploadGroup = uploadGroup;
	}
	public String getDailyTruncate() {
		return dailyTruncate;
	}
	public void setDailyTruncate(String dailyTruncate) {
		this.dailyTruncate = dailyTruncate;
	}
	public String getDeleteType() {
		return deleteType;
	}
	public void setDeleteType(String deleteType) {
		this.deleteType = deleteType;
	}
	public String getMonthEndTruncate() {
		return monthEndTruncate;
	}
	public void setMonthEndTruncate(String monthEndTruncate) {
		this.monthEndTruncate = monthEndTruncate;
	}
	public String getYearlyTruncate() {
		return yearlyTruncate;
	}
	public void setYearlyTruncate(String yearlyTruncate) {
		this.yearlyTruncate = yearlyTruncate;
	}
	public String getVerificationReqd() {
		return verificationReqd;
	}
	public void setVerificationReqd(String verificationReqd) {
		this.verificationReqd = verificationReqd;
	}
	public String getTableAttribute1() {
		return tableAttribute1;
	}
	public void setTableAttribute1(String tableAttribute1) {
		this.tableAttribute1 = tableAttribute1;
	}
	public String getTableAttribute2() {
		return tableAttribute2;
	}
	public void setTableAttribute2(String tableAttribute2) {
		this.tableAttribute2 = tableAttribute2;
	}
	public int getTableStatusNt() {
		return tableStatusNt;
	}
	public void setTableStatusNt(int tableStatusNt) {
		this.tableStatusNt = tableStatusNt;
	}
	public int getTableStatus() {
		return tableStatus;
	}
	public void setTableStatus(int tableStatus) {
		this.tableStatus = tableStatus;
	}
}