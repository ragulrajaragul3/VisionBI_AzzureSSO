package com.vision.vb;

public class DBPHeadCountVb extends CommonVb{
	private String	country =  "";
	private String	leBook =  "";
	private String	errorCode =  "";
	private String	errorDescription =  "";
	private String	sequenceHc =  "";
	private String 	dataSource = "";
	private String 	year =  "";
	private int		dbpStatusAt =  0;
	private String	dbpStatus = "-1";
	private String	originalValue =  ""; 
	private String	originalValueDescription =  "";
	private String	correctValue =  ""; 
	private int  	errorCount =0;
	private int		headcountTypeNt =0;
	private int		headcountType=-1;
	private String	jobCode = "";
	private int		positionGradeAt=0;
	private String	positionGrade = "";
	private String	nationality = "";
	private String	visionOuc = "";
	private String	visionOucDesc = "";
	private String	count01 = "";;
	private String	count02 = "";;
	private String	count03 = "";;
	private String	count04 = "";;
	private String	count05 = "";;
	private String	count06 = "";;
	private String	count07 = "";;
	private String	count08 = "";;
	private String	count09 = "";;
	private String	count10 = "";;
	private String	count11 = "";;
	private String	count12 = "";;
	private int		headcountStatusNt = 0;
	private int		headcountStatus = -1;
	private int		jobGroupNt = 0;
	private int		jobGroup = -1;
	private String	mrlLine = "";
	private String	frlLine = "";
	private String	frlLineDesc = "";
	private String	mrlLineDesc = "";
	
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
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorDescription() {
		return errorDescription;
	}
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
	public String getSequenceHc() {
		return sequenceHc;
	}
	public void setSequenceHc(String sequenceHc) {
		this.sequenceHc = sequenceHc;
	}
	public String getDataSource() {
		return dataSource;
	}
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public int getDbpStatusAt() {
		return dbpStatusAt;
	}
	public void setDbpStatusAt(int dbpStatusAt) {
		this.dbpStatusAt = dbpStatusAt;
	}
	public String getDbpStatus() {
		return dbpStatus;
	}
	public void setDbpStatus(String dbpStatus) {
		this.dbpStatus = dbpStatus;
	}
	public String getOriginalValue() {
		return originalValue;
	}
	public void setOriginalValue(String originalValue) {
		this.originalValue = originalValue;
	}
	public String getOriginalValueDescription() {
		return originalValueDescription;
	}
	public void setOriginalValueDescription(String originalValueDescription) {
		this.originalValueDescription = originalValueDescription;
	}
	public String getCorrectValue() {
		return correctValue;
	}
	public void setCorrectValue(String correctValue) {
		this.correctValue = correctValue;
	}
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
	public int getHeadcountTypeNt() {
		return headcountTypeNt;
	}
	public void setHeadcountTypeNt(int headcountTypeNt) {
		this.headcountTypeNt = headcountTypeNt;
	}
	public int getHeadcountType() {
		return headcountType;
	}
	public void setHeadcountType(int headcountType) {
		this.headcountType = headcountType;
	}
	public String getJobCode() {
		return jobCode;
	}
	public void setJobCode(String jobCode) {
		this.jobCode = jobCode;
	}
	public int getPositionGradeAt() {
		return positionGradeAt;
	}
	public void setPositionGradeAt(int positionGradeAt) {
		this.positionGradeAt = positionGradeAt;
	}
	public String getPositionGrade() {
		return positionGrade;
	}
	public void setPositionGrade(String positionGrade) {
		this.positionGrade = positionGrade;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public String getVisionOucDesc() {
		return visionOucDesc;
	}
	public void setVisionOucDesc(String visionOucDesc) {
		this.visionOucDesc = visionOucDesc;
	}
	public String getCount01() {
		return count01;
	}
	public void setCount01(String count01) {
		this.count01 = count01;
	}
	public String getCount02() {
		return count02;
	}
	public void setCount02(String count02) {
		this.count02 = count02;
	}
	public String getCount03() {
		return count03;
	}
	public void setCount03(String count03) {
		this.count03 = count03;
	}
	public String getCount04() {
		return count04;
	}
	public void setCount04(String count04) {
		this.count04 = count04;
	}
	public String getCount05() {
		return count05;
	}
	public void setCount05(String count05) {
		this.count05 = count05;
	}
	public String getCount06() {
		return count06;
	}
	public void setCount06(String count06) {
		this.count06 = count06;
	}
	public String getCount07() {
		return count07;
	}
	public void setCount07(String count07) {
		this.count07 = count07;
	}
	public String getCount08() {
		return count08;
	}
	public void setCount08(String count08) {
		this.count08 = count08;
	}
	public String getCount09() {
		return count09;
	}
	public void setCount09(String count09) {
		this.count09 = count09;
	}
	public String getCount10() {
		return count10;
	}
	public void setCount10(String count10) {
		this.count10 = count10;
	}
	public String getCount11() {
		return count11;
	}
	public void setCount11(String count11) {
		this.count11 = count11;
	}
	public String getCount12() {
		return count12;
	}
	public void setCount12(String count12) {
		this.count12 = count12;
	}
	public int getHeadcountStatusNt() {
		return headcountStatusNt;
	}
	public void setHeadcountStatusNt(int headcountStatusNt) {
		this.headcountStatusNt = headcountStatusNt;
	}
	public int getHeadcountStatus() {
		return headcountStatus;
	}
	public void setHeadcountStatus(int headcountStatus) {
		this.headcountStatus = headcountStatus;
	}
	public int getJobGroupNt() {
		return jobGroupNt;
	}
	public void setJobGroupNt(int jobGroupNt) {
		this.jobGroupNt = jobGroupNt;
	}
	public int getJobGroup() {
		return jobGroup;
	}
	public void setJobGroup(int jobGroup) {
		this.jobGroup = jobGroup;
	}
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
	}
	public String getFrlLine() {
		return frlLine;
	}
	public void setFrlLine(String frlLine) {
		this.frlLine = frlLine;
	}
	public String getFrlLineDesc() {
		return frlLineDesc;
	}
	public void setFrlLineDesc(String frlLineDesc) {
		this.frlLineDesc = frlLineDesc;
	}
	public String getMrlLineDesc() {
		return mrlLineDesc;
	}
	public void setMrlLineDesc(String mrlLineDesc) {
		this.mrlLineDesc = mrlLineDesc;
	}
}
