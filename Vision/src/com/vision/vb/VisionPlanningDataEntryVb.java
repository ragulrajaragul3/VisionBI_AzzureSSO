package com.vision.vb;

public class VisionPlanningDataEntryVb extends CommonVb {
	private static final long serialVersionUID = 1L;
	private String sessionId ;
	private String year ;
	private String dataSource ;
	private String visionOuc;
	private int startMonth= 0;
	private int endMonth= 0;
	private int labelMonth = 0;
	private int lableYear = 0;
	private String columnNames;
	private String products;
	private String productsDesc;
	private String visionSbu = "NA";
	private String visionSbuDesc;
	private String aoName;
	private String accountOfficer;
	private String country;
	private String leBook;
	private String mrlDesc;
	private String mrlType;
	private int tabId = 0;
	private String sortField ;
	private int templateId = 0;
	private String calcType ;
	private String calcFormala ;
	private String period ;
	private String eop ;
	private boolean eopFlag = false;
	private String avg ;
	private boolean avgFlag = false;
	private String pnl ;
	private boolean pnlFlag = false;
	private String pool ;
	private boolean poolFlag = false;
	private String transCount ;
	private boolean transCountFlag = false;
	private String transValume ;
	private boolean tvFlag = false;
	private String custRate ;
	private boolean custRateFlag = false;
	private String poolRate ;
	private boolean poolRateFlag = false;
//	private String drPoolRate ;
//	private String crPoolRate ;
	private String spread ;
	private boolean spreadFlag = false;
	private int numOfDaysForMonth =0;
	private String column1;
	private String column2;
	private String column3;
	private String column4;
	private String column5;
	private String column6;
	private String column7;
	private String column8;
	private String column9;
	private String column10;
	private String column11;
	private String column12;
	private String column13;
	private String column14;
	private String column15;
	private String column16;
	private String column17;
	private String column18;
	private String ytd;
	private String sesYtd;
	private int numOfTabs = 0;
	private int numOfColumn = 0;
	private String noOfDaysInYear;
	private String poolRateYtd;
	private int numOfDaysFor1 =0;
	private int numOfDaysFor2 =0;
	private int numOfDaysFor3 =0;
	private int numOfDaysFor4 =0;
	private int numOfDaysFor5 =0;
	private int numOfDaysFor6 =0;
	public int numOfDaysFor7 =0;
	private int numOfDaysFor8 =0;
	private int numOfDaysFor9 =0;
	private int numOfDaysFor10 =0;
	private int numOfDaysFor11 =0;
	private int numOfDaysFor12 =0;
	private int numOfDaysFor13 =0;
	private int numOfDaysFor14 =0;
	private int numOfDaysFor15 =0;
	private int numOfDaysFor16 =0;
	private int numOfDaysFor17 =0;
	private int numOfDaysFor18 =0;
	
	public String getNoOfDaysInYear() {
		return noOfDaysInYear;
	}
	public void setNoOfDaysInYear(String noOfDaysInYear) {
		this.noOfDaysInYear = noOfDaysInYear;
	}
	public String getPoolRateYtd() {
		return poolRateYtd;
	}
	public void setPoolRateYtd(String poolRateYtd) {
		this.poolRateYtd = poolRateYtd;
	}
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	public int getTabId() {
		return tabId;
	}
	public void setTabId(int tabId) {
		this.tabId = tabId;
	}
	public String getSortField() {
		return sortField;
	}
	public void setSortField(String sortField) {
		this.sortField = sortField;
	}
	public int getTemplateId() {
		return templateId;
	}
	public void setTemplateId(int templateId) {
		this.templateId = templateId;
	}
	public String getCalcType() {
		return calcType;
	}
	public void setCalcType(String calcType) {
		this.calcType = calcType;
	}
	public String getCalcFormala() {
		return calcFormala;
	}
	public void setCalcFormala(String calcFormala) {
		this.calcFormala = calcFormala;
	}
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public String getEop() {
		return eop;
	}
	public void setEop(String eop) {
		this.eop = eop;
	}
	public boolean isEopFlag() {
		return eopFlag;
	}
	public void setEopFlag(boolean eopFlag) {
		this.eopFlag = eopFlag;
	}
	public String getAvg() {
		return avg;
	}
	public void setAvg(String avg) {
		this.avg = avg;
	}
	public boolean isAvgFlag() {
		return avgFlag;
	}
	public void setAvgFlag(boolean avgFlag) {
		this.avgFlag = avgFlag;
	}
	public String getPool() {
		return pool;
	}
	public void setPool(String pool) {
		this.pool = pool;
	}
	public boolean isPoolFlag() {
		return poolFlag;
	}
	public void setPoolFlag(boolean poolFlag) {
		this.poolFlag = poolFlag;
	}
	public String getTransCount() {
		return transCount;
	}
	public void setTransCount(String transCount) {
		this.transCount = transCount;
	}
	public boolean isTransCountFlag() {
		return transCountFlag;
	}
	public void setTransCountFlag(boolean transCountFlag) {
		this.transCountFlag = transCountFlag;
	}
	public String getTransValume() {
		return transValume;
	}
	public void setTransValume(String transValume) {
		this.transValume = transValume;
	}
	public boolean isTvFlag() {
		return tvFlag;
	}
	public void setTvFlag(boolean tvFlag) {
		this.tvFlag = tvFlag;
	}
	public String getCustRate() {
		return custRate;
	}
	public void setCustRate(String custRate) {
		this.custRate = custRate;
	}
	public boolean isCustRateFlag() {
		return custRateFlag;
	}
	public void setCustRateFlag(boolean custRateFlag) {
		this.custRateFlag = custRateFlag;
	}
	public boolean isPoolRateFlag() {
		return poolRateFlag;
	}
	public void setPoolRateFlag(boolean poolRateFlag) {
		this.poolRateFlag = poolRateFlag;
	}
	public String getSpread() {
		return spread;
	}
	public void setSpread(String spread) {
		this.spread = spread;
	}
	public boolean isSpreadFlag() {
		return spreadFlag;
	}
	public void setSpreadFlag(boolean spreadFlag) {
		this.spreadFlag = spreadFlag;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getDataSource() {
		return dataSource;
	}
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public int getStartMonth() {
		return startMonth;
	}
	public void setStartMonth(int startMonth) {
		this.startMonth = startMonth;
	}
	public int getEndMonth() {
		return endMonth;
	}
	public void setEndMonth(int endMonth) {
		this.endMonth = endMonth;
	}
	public String getColumnNames() {
		return columnNames;
	}
	public void setColumnNames(String columnNames) {
		this.columnNames = columnNames;
	}
	public String getProducts() {
		return products;
	}
	public void setProducts(String products) {
		this.products = products;
	}
	public String getColumn1() {
		return column1;
	}
	public void setColumn1(String column1) {
		this.column1 = column1;
	}
	public String getColumn2() {
		return column2;
	}
	public void setColumn2(String column2) {
		this.column2 = column2;
	}
	public String getColumn3() {
		return column3;
	}
	public void setColumn3(String column3) {
		this.column3 = column3;
	}
	public String getColumn4() {
		return column4;
	}
	public void setColumn4(String column4) {
		this.column4 = column4;
	}
	public String getColumn5() {
		return column5;
	}
	public void setColumn5(String column5) {
		this.column5 = column5;
	}
	public String getColumn6() {
		return column6;
	}
	public void setColumn6(String column6) {
		this.column6 = column6;
	}
	public String getColumn7() {
		return column7;
	}
	public void setColumn7(String column7) {
		this.column7 = column7;
	}
	public String getColumn8() {
		return column8;
	}
	public void setColumn8(String column8) {
		this.column8 = column8;
	}
	public String getColumn9() {
		return column9;
	}
	public void setColumn9(String column9) {
		this.column9 = column9;
	}
	public String getColumn10() {
		return column10;
	}
	public void setColumn10(String column10) {
		this.column10 = column10;
	}
	public String getColumn11() {
		return column11;
	}
	public void setColumn11(String column11) {
		this.column11 = column11;
	}
	public String getColumn12() {
		return column12;
	}
	public void setColumn12(String column12) {
		this.column12 = column12;
	}
	public String getColumn13() {
		return column13;
	}
	public void setColumn13(String column13) {
		this.column13 = column13;
	}
	public String getColumn14() {
		return column14;
	}
	public void setColumn14(String column14) {
		this.column14 = column14;
	}
	public String getColumn15() {
		return column15;
	}
	public void setColumn15(String column15) {
		this.column15 = column15;
	}
	public String getColumn16() {
		return column16;
	}
	public void setColumn16(String column16) {
		this.column16 = column16;
	}
	public String getColumn17() {
		return column17;
	}
	public void setColumn17(String column17) {
		this.column17 = column17;
	}
	public String getColumn18() {
		return column18;
	}
	public void setColumn18(String column18) {
		this.column18 = column18;
	}
	public int getNumOfTabs() {
		return numOfTabs;
	}
	public void setNumOfTabs(int numOfTabs) {
		this.numOfTabs = numOfTabs;
	}
	private String eop1 ;
	private String eop2 ;
	private String eop3 ;
	private String eop4 ;
	private String eop5 ;
	private String eop6 ;
	private String eop7 ;
	private String eop8 ;
	private String eop9 ;
	private String eop10 ;
	private String eop11 ;
	private String eop12 ;
	private String eop13 ;
	private String eop14 ;
	private String eop15 ;
	private String eop16 ;
	private String eop17 ;
	private String eop18 ;
	private String eopYtd ;
	private String sesEopYtd ;
	
	private String avg1 ; 		
	private String avg2 ; 
	private String avg3 ; 
	private String avg4 ; 
	private String avg5 ; 
	private String avg6 ; 
	private String avg7 ; 
	private String avg8 ; 
	private String avg9 ; 
	private String avg10 ;
	private String avg11 ;
	private String avg12 ;
	private String avg13 ;
	private String avg14 ;
	private String avg15 ;
	private String avg16 ;
	private String avg17 ;
	private String avg18 ;
	private String avgYtd ;
	private String sesAvgYtd ;
	
	private String pnl1 ; 		
	private String pnl2 ; 
	private String pnl3 ; 
	private String pnl4 ; 
	private String pnl5 ; 
	private String pnl6 ; 
	private String pnl7 ; 
	private String pnl8 ; 
	private String pnl9 ; 
	private String pnl10 ;
	private String pnl11 ;
	private String pnl12 ;
	private String pnl13 ;
	private String pnl14 ;
	private String pnl15 ;
	private String pnl16 ;
	private String pnl17 ;
	private String pnl18 ;
	private String pnlYtd ;
	private String sesPnlYtd ;
	
	private String pool1 ; 
	private String pool2 ;     
	private String pool3 ;     
	private String pool4 ;     
	private String pool5 ;     
	private String pool6 ;     
	private String pool7 ;     
	private String pool8 ;     
	private String pool9 ;     
	private String pool10 ;    
	private String pool11 ;    
	private String pool12 ;    
	private String pool13 ;    
	private String pool14 ;    
	private String pool15 ;    
	private String pool16 ;    
	private String pool17 ;    
	private String pool18 ;
	private String poolYtd ;
	private String sesPoolYtd ;
	
	private String tcount1 ; 
	private String tcount2 ; 
	private String tcount3 ; 
	private String tcount4 ; 
	private String tcount5 ; 
	private String tcount6 ; 
	private String tcount7 ; 
	private String tcount8 ; 
	private String tcount9 ; 
	private String tcount10 ;
	private String tcount11 ;
	private String tcount12 ;
	private String tcount13 ;
	private String tcount14 ;
	private String tcount15 ;
	private String tcount16 ;
	private String tcount17 ;
	private String tcount18 ;
	private String tcountYtd ;
	private String sesTcountYtd ;
	
	private String tvolume1 ; 		
	private String tvolume2 ; 
	private String tvolume3 ; 
	private String tvolume4 ; 
	private String tvolume5 ; 
	private String tvolume6 ; 
	private String tvolume7 ; 
	private String tvolume8 ; 
	private String tvolume9 ; 
	private String tvolume10 ;
	private String tvolume11 ;
	private String tvolume12 ;
	private String tvolume13 ;
	private String tvolume14 ;
	private String tvolume15 ;
	private String tvolume16 ;
	private String tvolume17 ;
	private String tvolume18 ;
	private String tvolumeYtd ;
	private String sesTvolumeYtd ;
	
	private String custRate1 ; 		
	private String custRate2 ; 
	private String custRate3 ; 
	private String custRate4 ; 
	private String custRate5 ; 
	private String custRate6 ; 
	private String custRate7 ; 
	private String custRate8 ; 
	private String custRate9 ; 
	private String custRate10 ;
	private String custRate11 ;
	private String custRate12 ;
	private String custRate13 ;
	private String custRate14 ;
	private String custRate15 ;
	private String custRate16 ;
	private String custRate17 ;
	private String custRate18 ;
	
	private String spread1 ; 		
	private String spread2 ; 
	private String spread3 ; 
	private String spread4 ; 
	private String spread5 ; 
	private String spread6 ; 
	private String spread7 ; 
	private String spread8 ; 
	private String spread9 ; 
	private String spread10 ;
	private String spread11 ;
	private String spread12 ;
	private String spread13 ;
	private String spread14 ;
	private String spread15 ;
	private String spread16 ;
	private String spread17 ;
	private String spread18 ;
	
	private String sesColumn1 = "";
	private String sesColumn2 = "";
	private String sesColumn3 = "";
	private String sesColumn4 = "";
	private String sesColumn5 = "";
	private String sesColumn6 = "";
	private String sesColumn7 = "";
	private String sesColumn8 = "";
	private String sesColumn9 = "";
	private String sesColumn10 = "";
	private String sesColumn11 = "";
	private String sesColumn12 = "";
	private String sesColumn13 = "";
	private String sesColumn14 = "";
	private String sesColumn15 = "";
	private String sesColumn16 = "";
	private String sesColumn17 = "";
	private String sesColumn18 = "";
	
	private String sesEop1 = "";
	private String sesEop2 = "";
	private String sesEop3 = "";
	private String sesEop4 = "";
	private String sesEop5 = "";
	private String sesEop6 = "";
	private String sesEop7 = "";
	private String sesEop8 = "";
	private String sesEop9 = "";
	private String sesEop10 = "";
	private String sesEop11 = "";
	private String sesEop12 = "";
	private String sesEop13 = "";
	private String sesEop14 = "";
	private String sesEop15 = "";
	private String sesEop16 = "";
	private String sesEop17 = "";
	private String sesEop18 = "";

	private String sesAvg1 = ""; 		
	private String sesAvg2 = ""; 
	private String sesAvg3 = ""; 
	private String sesAvg4 = ""; 
	private String sesAvg5 = ""; 
	private String sesAvg6 = ""; 
	private String sesAvg7 = ""; 
	private String sesAvg8 = ""; 
	private String sesAvg9 = ""; 
	private String sesAvg10 = "";
	private String sesAvg11 = "";
	private String sesAvg12 = "";
	private String sesAvg13 = "";
	private String sesAvg14 = "";
	private String sesAvg15 = "";
	private String sesAvg16 = "";
	private String sesAvg17 = "";
	private String sesAvg18 = "";

	private String sesPnl1 = ""; 		
	private String sesPnl2 = ""; 
	private String sesPnl3 = ""; 
	private String sesPnl4 = ""; 
	private String sesPnl5 = ""; 
	private String sesPnl6 = ""; 
	private String sesPnl7 = ""; 
	private String sesPnl8 = ""; 
	private String sesPnl9 = ""; 
	private String sesPnl10 = "";
	private String sesPnl11 = "";
	private String sesPnl12 = "";
	private String sesPnl13 = "";
	private String sesPnl14 = "";
	private String sesPnl15 = "";
	private String sesPnl16 = "";
	private String sesPnl17 = "";
	private String sesPnl18 = "";

	private String sesPool1 = ""; 
	private String sesPool2 = "";     
	private String sesPool3 = "";     
	private String sesPool4 = "";     
	private String sesPool5 = "";     
	private String sesPool6 = "";     
	private String sesPool7 = "";     
	private String sesPool8 = "";     
	private String sesPool9 = "";     
	private String sesPool10 = "";    
	private String sesPool11 = "";    
	private String sesPool12 = "";    
	private String sesPool13 = "";    
	private String sesPool14 = "";    
	private String sesPool15 = "";    
	private String sesPool16 = "";    
	private String sesPool17 = "";    
	private String sesPool18 = "";

	private String sesTcount1 = ""; 
	private String sesTcount2 = ""; 
	private String sesTcount3 = ""; 
	private String sesTcount4 = ""; 
	private String sesTcount5 = ""; 
	private String sesTcount6 = ""; 
	private String sesTcount7 = ""; 
	private String sesTcount8 = ""; 
	private String sesTcount9 = ""; 
	private String sesTcount10 = "";
	private String sesTcount11 = "";
	private String sesTcount12 = "";
	private String sesTcount13 = "";
	private String sesTcount14 = "";
	private String sesTcount15 = "";
	private String sesTcount16 = "";
	private String sesTcount17 = "";
	private String sesTcount18 = "";

	private String sesTvolume1 = ""; 		
	private String sesTvolume2 = ""; 
	private String sesTvolume3 = ""; 
	private String sesTvolume4 = ""; 
	private String sesTvolume5 = ""; 
	private String sesTvolume6 = ""; 
	private String sesTvolume7 = ""; 
	private String sesTvolume8 = ""; 
	private String sesTvolume9 = ""; 
	private String sesTvolume10 = "";
	private String sesTvolume11 = "";
	private String sesTvolume12 = "";
	private String sesTvolume13 = "";
	private String sesTvolume14 = "";
	private String sesTvolume15 = "";
	private String sesTvolume16 = "";
	private String sesTvolume17 = "";
	private String sesTvolume18 = "";
	
	private String period1 = "";
	private String period2 = "";
	private String period3 = "";
	private String period4 = "";
	private String period5 = "";
	private String period6 = "";
	private String period7 = "";
	private String period8 = "";
	private String period9 = "";
	private String period10 = "";
	private String period11 = "";
	private String period12 = "";
	private String period13 = "";
	private String period14 = "";
	private String period15 = "";
	private String period16 = "";
	private String period17 = "";
	private String period18 = "";
	
	public String getSesColumn1() {
		return sesColumn1;
	}
	public void setSesColumn1(String sesColumn1) {
		this.sesColumn1 = sesColumn1;
	}
	public String getSesColumn2() {
		return sesColumn2;
	}
	public void setSesColumn2(String sesColumn2) {
		this.sesColumn2 = sesColumn2;
	}
	public String getSesColumn3() {
		return sesColumn3;
	}
	public void setSesColumn3(String sesColumn3) {
		this.sesColumn3 = sesColumn3;
	}
	public String getSesColumn4() {
		return sesColumn4;
	}
	public void setSesColumn4(String sesColumn4) {
		this.sesColumn4 = sesColumn4;
	}
	public String getSesColumn5() {
		return sesColumn5;
	}
	public void setSesColumn5(String sesColumn5) {
		this.sesColumn5 = sesColumn5;
	}
	public String getSesColumn6() {
		return sesColumn6;
	}
	public void setSesColumn6(String sesColumn6) {
		this.sesColumn6 = sesColumn6;
	}
	public String getSesColumn7() {
		return sesColumn7;
	}
	public void setSesColumn7(String sesColumn7) {
		this.sesColumn7 = sesColumn7;
	}
	public String getSesColumn8() {
		return sesColumn8;
	}
	public void setSesColumn8(String sesColumn8) {
		this.sesColumn8 = sesColumn8;
	}
	public String getSesColumn9() {
		return sesColumn9;
	}
	public void setSesColumn9(String sesColumn9) {
		this.sesColumn9 = sesColumn9;
	}
	public String getSesColumn10() {
		return sesColumn10;
	}
	public void setSesColumn10(String sesColumn10) {
		this.sesColumn10 = sesColumn10;
	}
	public String getSesColumn11() {
		return sesColumn11;
	}
	public void setSesColumn11(String sesColumn11) {
		this.sesColumn11 = sesColumn11;
	}
	public String getSesColumn12() {
		return sesColumn12;
	}
	public void setSesColumn12(String sesColumn12) {
		this.sesColumn12 = sesColumn12;
	}
	public String getSesColumn13() {
		return sesColumn13;
	}
	public void setSesColumn13(String sesColumn13) {
		this.sesColumn13 = sesColumn13;
	}
	public String getSesColumn14() {
		return sesColumn14;
	}
	public void setSesColumn14(String sesColumn14) {
		this.sesColumn14 = sesColumn14;
	}
	public String getSesColumn15() {
		return sesColumn15;
	}
	public void setSesColumn15(String sesColumn15) {
		this.sesColumn15 = sesColumn15;
	}
	public String getSesColumn16() {
		return sesColumn16;
	}
	public void setSesColumn16(String sesColumn16) {
		this.sesColumn16 = sesColumn16;
	}
	public String getSesColumn17() {
		return sesColumn17;
	}
	public void setSesColumn17(String sesColumn17) {
		this.sesColumn17 = sesColumn17;
	}
	public String getSesColumn18() {
		return sesColumn18;
	}
	public void setSesColumn18(String sesColumn18) {
		this.sesColumn18 = sesColumn18;
	}
	public String getSesEop1() {
		return sesEop1;
	}
	public void setSesEop1(String sesEop1) {
		this.sesEop1 = sesEop1;
	}
	public String getSesEop2() {
		return sesEop2;
	}
	public void setSesEop2(String sesEop2) {
		this.sesEop2 = sesEop2;
	}
	public String getSesEop3() {
		return sesEop3;
	}
	public void setSesEop3(String sesEop3) {
		this.sesEop3 = sesEop3;
	}
	public String getSesEop4() {
		return sesEop4;
	}
	public void setSesEop4(String sesEop4) {
		this.sesEop4 = sesEop4;
	}
	public String getSesEop5() {
		return sesEop5;
	}
	public void setSesEop5(String sesEop5) {
		this.sesEop5 = sesEop5;
	}
	public String getSesEop6() {
		return sesEop6;
	}
	public void setSesEop6(String sesEop6) {
		this.sesEop6 = sesEop6;
	}
	public String getSesEop7() {
		return sesEop7;
	}
	public void setSesEop7(String sesEop7) {
		this.sesEop7 = sesEop7;
	}
	public String getSesEop8() {
		return sesEop8;
	}
	public void setSesEop8(String sesEop8) {
		this.sesEop8 = sesEop8;
	}
	public String getSesEop9() {
		return sesEop9;
	}
	public void setSesEop9(String sesEop9) {
		this.sesEop9 = sesEop9;
	}
	public String getSesEop10() {
		return sesEop10;
	}
	public void setSesEop10(String sesEop10) {
		this.sesEop10 = sesEop10;
	}
	public String getSesEop11() {
		return sesEop11;
	}
	public void setSesEop11(String sesEop11) {
		this.sesEop11 = sesEop11;
	}
	public String getSesEop12() {
		return sesEop12;
	}
	public void setSesEop12(String sesEop12) {
		this.sesEop12 = sesEop12;
	}
	public String getSesEop13() {
		return sesEop13;
	}
	public void setSesEop13(String sesEop13) {
		this.sesEop13 = sesEop13;
	}
	public String getSesEop14() {
		return sesEop14;
	}
	public void setSesEop14(String sesEop14) {
		this.sesEop14 = sesEop14;
	}
	public String getSesEop15() {
		return sesEop15;
	}
	public void setSesEop15(String sesEop15) {
		this.sesEop15 = sesEop15;
	}
	public String getSesEop16() {
		return sesEop16;
	}
	public void setSesEop16(String sesEop16) {
		this.sesEop16 = sesEop16;
	}
	public String getSesEop17() {
		return sesEop17;
	}
	public void setSesEop17(String sesEop17) {
		this.sesEop17 = sesEop17;
	}
	public String getSesEop18() {
		return sesEop18;
	}
	public void setSesEop18(String sesEop18) {
		this.sesEop18 = sesEop18;
	}
	public String getSesAvg1() {
		return sesAvg1;
	}
	public void setSesAvg1(String sesAvg1) {
		this.sesAvg1 = sesAvg1;
	}
	public String getSesAvg2() {
		return sesAvg2;
	}
	public void setSesAvg2(String sesAvg2) {
		this.sesAvg2 = sesAvg2;
	}
	public String getSesAvg3() {
		return sesAvg3;
	}
	public void setSesAvg3(String sesAvg3) {
		this.sesAvg3 = sesAvg3;
	}
	public String getSesAvg4() {
		return sesAvg4;
	}
	public void setSesAvg4(String sesAvg4) {
		this.sesAvg4 = sesAvg4;
	}
	public String getSesAvg5() {
		return sesAvg5;
	}
	public void setSesAvg5(String sesAvg5) {
		this.sesAvg5 = sesAvg5;
	}
	public String getSesAvg6() {
		return sesAvg6;
	}
	public void setSesAvg6(String sesAvg6) {
		this.sesAvg6 = sesAvg6;
	}
	public String getSesAvg7() {
		return sesAvg7;
	}
	public void setSesAvg7(String sesAvg7) {
		this.sesAvg7 = sesAvg7;
	}
	public String getSesAvg8() {
		return sesAvg8;
	}
	public void setSesAvg8(String sesAvg8) {
		this.sesAvg8 = sesAvg8;
	}
	public String getSesAvg9() {
		return sesAvg9;
	}
	public void setSesAvg9(String sesAvg9) {
		this.sesAvg9 = sesAvg9;
	}
	public String getSesAvg10() {
		return sesAvg10;
	}
	public void setSesAvg10(String sesAvg10) {
		this.sesAvg10 = sesAvg10;
	}
	public String getSesAvg11() {
		return sesAvg11;
	}
	public void setSesAvg11(String sesAvg11) {
		this.sesAvg11 = sesAvg11;
	}
	public String getSesAvg12() {
		return sesAvg12;
	}
	public void setSesAvg12(String sesAvg12) {
		this.sesAvg12 = sesAvg12;
	}
	public String getSesAvg13() {
		return sesAvg13;
	}
	public void setSesAvg13(String sesAvg13) {
		this.sesAvg13 = sesAvg13;
	}
	public String getSesAvg14() {
		return sesAvg14;
	}
	public void setSesAvg14(String sesAvg14) {
		this.sesAvg14 = sesAvg14;
	}
	public String getSesAvg15() {
		return sesAvg15;
	}
	public void setSesAvg15(String sesAvg15) {
		this.sesAvg15 = sesAvg15;
	}
	public String getSesAvg16() {
		return sesAvg16;
	}
	public void setSesAvg16(String sesAvg16) {
		this.sesAvg16 = sesAvg16;
	}
	public String getSesAvg17() {
		return sesAvg17;
	}
	public void setSesAvg17(String sesAvg17) {
		this.sesAvg17 = sesAvg17;
	}
	public String getSesAvg18() {
		return sesAvg18;
	}
	public void setSesAvg18(String sesAvg18) {
		this.sesAvg18 = sesAvg18;
	}
	public String getSesPnl1() {
		return sesPnl1;
	}
	public void setSesPnl1(String sesPnl1) {
		this.sesPnl1 = sesPnl1;
	}
	public String getSesPnl2() {
		return sesPnl2;
	}
	public void setSesPnl2(String sesPnl2) {
		this.sesPnl2 = sesPnl2;
	}
	public String getSesPnl3() {
		return sesPnl3;
	}
	public void setSesPnl3(String sesPnl3) {
		this.sesPnl3 = sesPnl3;
	}
	public String getSesPnl4() {
		return sesPnl4;
	}
	public void setSesPnl4(String sesPnl4) {
		this.sesPnl4 = sesPnl4;
	}
	public String getSesPnl5() {
		return sesPnl5;
	}
	public void setSesPnl5(String sesPnl5) {
		this.sesPnl5 = sesPnl5;
	}
	public String getSesPnl6() {
		return sesPnl6;
	}
	public void setSesPnl6(String sesPnl6) {
		this.sesPnl6 = sesPnl6;
	}
	public String getSesPnl7() {
		return sesPnl7;
	}
	public void setSesPnl7(String sesPnl7) {
		this.sesPnl7 = sesPnl7;
	}
	public String getSesPnl8() {
		return sesPnl8;
	}
	public void setSesPnl8(String sesPnl8) {
		this.sesPnl8 = sesPnl8;
	}
	public String getSesPnl9() {
		return sesPnl9;
	}
	public void setSesPnl9(String sesPnl9) {
		this.sesPnl9 = sesPnl9;
	}
	public String getSesPnl10() {
		return sesPnl10;
	}
	public void setSesPnl10(String sesPnl10) {
		this.sesPnl10 = sesPnl10;
	}
	public String getSesPnl11() {
		return sesPnl11;
	}
	public void setSesPnl11(String sesPnl11) {
		this.sesPnl11 = sesPnl11;
	}
	public String getSesPnl12() {
		return sesPnl12;
	}
	public void setSesPnl12(String sesPnl12) {
		this.sesPnl12 = sesPnl12;
	}
	public String getSesPnl13() {
		return sesPnl13;
	}
	public void setSesPnl13(String sesPnl13) {
		this.sesPnl13 = sesPnl13;
	}
	public String getSesPnl14() {
		return sesPnl14;
	}
	public void setSesPnl14(String sesPnl14) {
		this.sesPnl14 = sesPnl14;
	}
	public String getSesPnl15() {
		return sesPnl15;
	}
	public void setSesPnl15(String sesPnl15) {
		this.sesPnl15 = sesPnl15;
	}
	public String getSesPnl16() {
		return sesPnl16;
	}
	public void setSesPnl16(String sesPnl16) {
		this.sesPnl16 = sesPnl16;
	}
	public String getSesPnl17() {
		return sesPnl17;
	}
	public void setSesPnl17(String sesPnl17) {
		this.sesPnl17 = sesPnl17;
	}
	public String getSesPnl18() {
		return sesPnl18;
	}
	public void setSesPnl18(String sesPnl18) {
		this.sesPnl18 = sesPnl18;
	}
	public String getSesPool1() {
		return sesPool1;
	}
	public void setSesPool1(String sesPool1) {
		this.sesPool1 = sesPool1;
	}
	public String getSesPool2() {
		return sesPool2;
	}
	public void setSesPool2(String sesPool2) {
		this.sesPool2 = sesPool2;
	}
	public String getSesPool3() {
		return sesPool3;
	}
	public void setSesPool3(String sesPool3) {
		this.sesPool3 = sesPool3;
	}
	public String getSesPool4() {
		return sesPool4;
	}
	public void setSesPool4(String sesPool4) {
		this.sesPool4 = sesPool4;
	}
	public String getSesPool5() {
		return sesPool5;
	}
	public void setSesPool5(String sesPool5) {
		this.sesPool5 = sesPool5;
	}
	public String getSesPool6() {
		return sesPool6;
	}
	public void setSesPool6(String sesPool6) {
		this.sesPool6 = sesPool6;
	}
	public String getSesPool7() {
		return sesPool7;
	}
	public void setSesPool7(String sesPool7) {
		this.sesPool7 = sesPool7;
	}
	public String getSesPool8() {
		return sesPool8;
	}
	public void setSesPool8(String sesPool8) {
		this.sesPool8 = sesPool8;
	}
	public String getSesPool9() {
		return sesPool9;
	}
	public void setSesPool9(String sesPool9) {
		this.sesPool9 = sesPool9;
	}
	public String getSesPool10() {
		return sesPool10;
	}
	public void setSesPool10(String sesPool10) {
		this.sesPool10 = sesPool10;
	}
	public String getSesPool11() {
		return sesPool11;
	}
	public void setSesPool11(String sesPool11) {
		this.sesPool11 = sesPool11;
	}
	public String getSesPool12() {
		return sesPool12;
	}
	public void setSesPool12(String sesPool12) {
		this.sesPool12 = sesPool12;
	}
	public String getSesPool13() {
		return sesPool13;
	}
	public void setSesPool13(String sesPool13) {
		this.sesPool13 = sesPool13;
	}
	public String getSesPool14() {
		return sesPool14;
	}
	public void setSesPool14(String sesPool14) {
		this.sesPool14 = sesPool14;
	}
	public String getSesPool15() {
		return sesPool15;
	}
	public void setSesPool15(String sesPool15) {
		this.sesPool15 = sesPool15;
	}
	public String getSesPool16() {
		return sesPool16;
	}
	public void setSesPool16(String sesPool16) {
		this.sesPool16 = sesPool16;
	}
	public String getSesPool17() {
		return sesPool17;
	}
	public void setSesPool17(String sesPool17) {
		this.sesPool17 = sesPool17;
	}
	public String getSesPool18() {
		return sesPool18;
	}
	public void setSesPool18(String sesPool18) {
		this.sesPool18 = sesPool18;
	}
	public String getSesTcount1() {
		return sesTcount1;
	}
	public void setSesTcount1(String sesTcount1) {
		this.sesTcount1 = sesTcount1;
	}
	public String getSesTcount2() {
		return sesTcount2;
	}
	public void setSesTcount2(String sesTcount2) {
		this.sesTcount2 = sesTcount2;
	}
	public String getSesTcount3() {
		return sesTcount3;
	}
	public void setSesTcount3(String sesTcount3) {
		this.sesTcount3 = sesTcount3;
	}
	public String getSesTcount4() {
		return sesTcount4;
	}
	public void setSesTcount4(String sesTcount4) {
		this.sesTcount4 = sesTcount4;
	}
	public String getSesTcount5() {
		return sesTcount5;
	}
	public void setSesTcount5(String sesTcount5) {
		this.sesTcount5 = sesTcount5;
	}
	public String getSesTcount6() {
		return sesTcount6;
	}
	public void setSesTcount6(String sesTcount6) {
		this.sesTcount6 = sesTcount6;
	}
	public String getSesTcount7() {
		return sesTcount7;
	}
	public void setSesTcount7(String sesTcount7) {
		this.sesTcount7 = sesTcount7;
	}
	public String getSesTcount8() {
		return sesTcount8;
	}
	public void setSesTcount8(String sesTcount8) {
		this.sesTcount8 = sesTcount8;
	}
	public String getSesTcount9() {
		return sesTcount9;
	}
	public void setSesTcount9(String sesTcount9) {
		this.sesTcount9 = sesTcount9;
	}
	public String getSesTcount10() {
		return sesTcount10;
	}
	public void setSesTcount10(String sesTcount10) {
		this.sesTcount10 = sesTcount10;
	}
	public String getSesTcount11() {
		return sesTcount11;
	}
	public void setSesTcount11(String sesTcount11) {
		this.sesTcount11 = sesTcount11;
	}
	public String getSesTcount12() {
		return sesTcount12;
	}
	public void setSesTcount12(String sesTcount12) {
		this.sesTcount12 = sesTcount12;
	}
	public String getSesTcount13() {
		return sesTcount13;
	}
	public void setSesTcount13(String sesTcount13) {
		this.sesTcount13 = sesTcount13;
	}
	public String getSesTcount14() {
		return sesTcount14;
	}
	public void setSesTcount14(String sesTcount14) {
		this.sesTcount14 = sesTcount14;
	}
	public String getSesTcount15() {
		return sesTcount15;
	}
	public void setSesTcount15(String sesTcount15) {
		this.sesTcount15 = sesTcount15;
	}
	public String getSesTcount16() {
		return sesTcount16;
	}
	public void setSesTcount16(String sesTcount16) {
		this.sesTcount16 = sesTcount16;
	}
	public String getSesTcount17() {
		return sesTcount17;
	}
	public void setSesTcount17(String sesTcount17) {
		this.sesTcount17 = sesTcount17;
	}
	public String getSesTcount18() {
		return sesTcount18;
	}
	public void setSesTcount18(String sesTcount18) {
		this.sesTcount18 = sesTcount18;
	}
	public String getSesTvolume1() {
		return sesTvolume1;
	}
	public void setSesTvolume1(String sesTvolume1) {
		this.sesTvolume1 = sesTvolume1;
	}
	public String getSesTvolume2() {
		return sesTvolume2;
	}
	public void setSesTvolume2(String sesTvolume2) {
		this.sesTvolume2 = sesTvolume2;
	}
	public String getSesTvolume3() {
		return sesTvolume3;
	}
	public void setSesTvolume3(String sesTvolume3) {
		this.sesTvolume3 = sesTvolume3;
	}
	public String getSesTvolume4() {
		return sesTvolume4;
	}
	public void setSesTvolume4(String sesTvolume4) {
		this.sesTvolume4 = sesTvolume4;
	}
	public String getSesTvolume5() {
		return sesTvolume5;
	}
	public void setSesTvolume5(String sesTvolume5) {
		this.sesTvolume5 = sesTvolume5;
	}
	public String getSesTvolume6() {
		return sesTvolume6;
	}
	public void setSesTvolume6(String sesTvolume6) {
		this.sesTvolume6 = sesTvolume6;
	}
	public String getSesTvolume7() {
		return sesTvolume7;
	}
	public void setSesTvolume7(String sesTvolume7) {
		this.sesTvolume7 = sesTvolume7;
	}
	public String getSesTvolume8() {
		return sesTvolume8;
	}
	public void setSesTvolume8(String sesTvolume8) {
		this.sesTvolume8 = sesTvolume8;
	}
	public String getSesTvolume9() {
		return sesTvolume9;
	}
	public void setSesTvolume9(String sesTvolume9) {
		this.sesTvolume9 = sesTvolume9;
	}
	public String getSesTvolume10() {
		return sesTvolume10;
	}
	public void setSesTvolume10(String sesTvolume10) {
		this.sesTvolume10 = sesTvolume10;
	}
	public String getSesTvolume11() {
		return sesTvolume11;
	}
	public void setSesTvolume11(String sesTvolume11) {
		this.sesTvolume11 = sesTvolume11;
	}
	public String getSesTvolume12() {
		return sesTvolume12;
	}
	public void setSesTvolume12(String sesTvolume12) {
		this.sesTvolume12 = sesTvolume12;
	}
	public String getSesTvolume13() {
		return sesTvolume13;
	}
	public void setSesTvolume13(String sesTvolume13) {
		this.sesTvolume13 = sesTvolume13;
	}
	public String getSesTvolume14() {
		return sesTvolume14;
	}
	public void setSesTvolume14(String sesTvolume14) {
		this.sesTvolume14 = sesTvolume14;
	}
	public String getSesTvolume15() {
		return sesTvolume15;
	}
	public void setSesTvolume15(String sesTvolume15) {
		this.sesTvolume15 = sesTvolume15;
	}
	public String getSesTvolume16() {
		return sesTvolume16;
	}
	public void setSesTvolume16(String sesTvolume16) {
		this.sesTvolume16 = sesTvolume16;
	}
	public String getSesTvolume17() {
		return sesTvolume17;
	}
	public void setSesTvolume17(String sesTvolume17) {
		this.sesTvolume17 = sesTvolume17;
	}
	public String getSesTvolume18() {
		return sesTvolume18;
	}
	public void setSesTvolume18(String sesTvolume18) {
		this.sesTvolume18 = sesTvolume18;
	}
	public static long getSerialVersionUID() {
		return serialVersionUID;
	}
	public String getEop1() {
		return eop1;
	}
	public void setEop1(String eop1) {
		this.eop1 = eop1;
	}
	public String getEop2() {
		return eop2;
	}
	public void setEop2(String eop2) {
		this.eop2 = eop2;
	}
	public String getEop3() {
		return eop3;
	}
	public void setEop3(String eop3) {
		this.eop3 = eop3;
	}
	public String getEop4() {
		return eop4;
	}
	public void setEop4(String eop4) {
		this.eop4 = eop4;
	}
	public String getEop5() {
		return eop5;
	}
	public void setEop5(String eop5) {
		this.eop5 = eop5;
	}
	public String getEop6() {
		return eop6;
	}
	public void setEop6(String eop6) {
		this.eop6 = eop6;
	}
	public String getEop7() {
		return eop7;
	}
	public void setEop7(String eop7) {
		this.eop7 = eop7;
	}
	public String getEop8() {
		return eop8;
	}
	public void setEop8(String eop8) {
		this.eop8 = eop8;
	}
	public String getEop9() {
		return eop9;
	}
	public void setEop9(String eop9) {
		this.eop9 = eop9;
	}
	public String getEop10() {
		return eop10;
	}
	public void setEop10(String eop10) {
		this.eop10 = eop10;
	}
	public String getEop11() {
		return eop11;
	}
	public void setEop11(String eop11) {
		this.eop11 = eop11;
	}
	public String getEop12() {
		return eop12;
	}
	public void setEop12(String eop12) {
		this.eop12 = eop12;
	}
	public String getEop13() {
		return eop13;
	}
	public void setEop13(String eop13) {
		this.eop13 = eop13;
	}
	public String getEop14() {
		return eop14;
	}
	public void setEop14(String eop14) {
		this.eop14 = eop14;
	}
	public String getEop15() {
		return eop15;
	}
	public void setEop15(String eop15) {
		this.eop15 = eop15;
	}
	public String getEop16() {
		return eop16;
	}
	public void setEop16(String eop16) {
		this.eop16 = eop16;
	}
	public String getEop17() {
		return eop17;
	}
	public void setEop17(String eop17) {
		this.eop17 = eop17;
	}
	public String getEop18() {
		return eop18;
	}
	public void setEop18(String eop18) {
		this.eop18 = eop18;
	}
	public String getEopYtd() {
		return eopYtd;
	}
	public void setEopYtd(String eopYtd) {
		this.eopYtd = eopYtd;
	}
	public String getSesEopYtd() {
		return sesEopYtd;
	}
	public void setSesEopYtd(String sesEopYtd) {
		this.sesEopYtd = sesEopYtd;
	}
	public String getAvg1() {
		return avg1;
	}
	public void setAvg1(String avg1) {
		this.avg1 = avg1;
	}
	public String getAvg2() {
		return avg2;
	}
	public void setAvg2(String avg2) {
		this.avg2 = avg2;
	}
	public String getAvg3() {
		return avg3;
	}
	public void setAvg3(String avg3) {
		this.avg3 = avg3;
	}
	public String getAvg4() {
		return avg4;
	}
	public void setAvg4(String avg4) {
		this.avg4 = avg4;
	}
	public String getAvg5() {
		return avg5;
	}
	public void setAvg5(String avg5) {
		this.avg5 = avg5;
	}
	public String getAvg6() {
		return avg6;
	}
	public void setAvg6(String avg6) {
		this.avg6 = avg6;
	}
	public String getAvg7() {
		return avg7;
	}
	public void setAvg7(String avg7) {
		this.avg7 = avg7;
	}
	public String getAvg8() {
		return avg8;
	}
	public void setAvg8(String avg8) {
		this.avg8 = avg8;
	}
	public String getAvg9() {
		return avg9;
	}
	public void setAvg9(String avg9) {
		this.avg9 = avg9;
	}
	public String getAvg10() {
		return avg10;
	}
	public void setAvg10(String avg10) {
		this.avg10 = avg10;
	}
	public String getAvg11() {
		return avg11;
	}
	public void setAvg11(String avg11) {
		this.avg11 = avg11;
	}
	public String getAvg12() {
		return avg12;
	}
	public void setAvg12(String avg12) {
		this.avg12 = avg12;
	}
	public String getAvg13() {
		return avg13;
	}
	public void setAvg13(String avg13) {
		this.avg13 = avg13;
	}
	public String getAvg14() {
		return avg14;
	}
	public void setAvg14(String avg14) {
		this.avg14 = avg14;
	}
	public String getAvg15() {
		return avg15;
	}
	public void setAvg15(String avg15) {
		this.avg15 = avg15;
	}
	public String getAvg16() {
		return avg16;
	}
	public void setAvg16(String avg16) {
		this.avg16 = avg16;
	}
	public String getAvg17() {
		return avg17;
	}
	public void setAvg17(String avg17) {
		this.avg17 = avg17;
	}
	public String getAvg18() {
		return avg18;
	}
	public void setAvg18(String avg18) {
		this.avg18 = avg18;
	}
	public String getAvgYtd() {
		return avgYtd;
	}
	public void setAvgYtd(String avgYtd) {
		this.avgYtd = avgYtd;
	}
	public String getSesAvgYtd() {
		return sesAvgYtd;
	}
	public void setSesAvgYtd(String sesAvgYtd) {
		this.sesAvgYtd = sesAvgYtd;
	}
	public String getPnl1() {
		return pnl1;
	}
	public void setPnl1(String pnl1) {
		this.pnl1 = pnl1;
	}
	public String getPnl2() {
		return pnl2;
	}
	public void setPnl2(String pnl2) {
		this.pnl2 = pnl2;
	}
	public String getPnl3() {
		return pnl3;
	}
	public void setPnl3(String pnl3) {
		this.pnl3 = pnl3;
	}
	public String getPnl4() {
		return pnl4;
	}
	public void setPnl4(String pnl4) {
		this.pnl4 = pnl4;
	}
	public String getPnl5() {
		return pnl5;
	}
	public void setPnl5(String pnl5) {
		this.pnl5 = pnl5;
	}
	public String getPnl6() {
		return pnl6;
	}
	public void setPnl6(String pnl6) {
		this.pnl6 = pnl6;
	}
	public String getPnl7() {
		return pnl7;
	}
	public void setPnl7(String pnl7) {
		this.pnl7 = pnl7;
	}
	public String getPnl8() {
		return pnl8;
	}
	public void setPnl8(String pnl8) {
		this.pnl8 = pnl8;
	}
	public String getPnl9() {
		return pnl9;
	}
	public void setPnl9(String pnl9) {
		this.pnl9 = pnl9;
	}
	public String getPnl10() {
		return pnl10;
	}
	public void setPnl10(String pnl10) {
		this.pnl10 = pnl10;
	}
	public String getPnl11() {
		return pnl11;
	}
	public void setPnl11(String pnl11) {
		this.pnl11 = pnl11;
	}
	public String getPnl12() {
		return pnl12;
	}
	public void setPnl12(String pnl12) {
		this.pnl12 = pnl12;
	}
	public String getPnl13() {
		return pnl13;
	}
	public void setPnl13(String pnl13) {
		this.pnl13 = pnl13;
	}
	public String getPnl14() {
		return pnl14;
	}
	public void setPnl14(String pnl14) {
		this.pnl14 = pnl14;
	}
	public String getPnl15() {
		return pnl15;
	}
	public void setPnl15(String pnl15) {
		this.pnl15 = pnl15;
	}
	public String getPnl16() {
		return pnl16;
	}
	public void setPnl16(String pnl16) {
		this.pnl16 = pnl16;
	}
	public String getPnl17() {
		return pnl17;
	}
	public void setPnl17(String pnl17) {
		this.pnl17 = pnl17;
	}
	public String getPnl18() {
		return pnl18;
	}
	public void setPnl18(String pnl18) {
		this.pnl18 = pnl18;
	}
	public String getPnlYtd() {
		return pnlYtd;
	}
	public void setPnlYtd(String pnlYtd) {
		this.pnlYtd = pnlYtd;
	}
	public String getSesPnlYtd() {
		return sesPnlYtd;
	}
	public void setSesPnlYtd(String sesPnlYtd) {
		this.sesPnlYtd = sesPnlYtd;
	}
	public String getPool1() {
		return pool1;
	}
	public void setPool1(String pool1) {
		this.pool1 = pool1;
	}
	public String getPool2() {
		return pool2;
	}
	public void setPool2(String pool2) {
		this.pool2 = pool2;
	}
	public String getPool3() {
		return pool3;
	}
	public void setPool3(String pool3) {
		this.pool3 = pool3;
	}
	public String getPool4() {
		return pool4;
	}
	public void setPool4(String pool4) {
		this.pool4 = pool4;
	}
	public String getPool5() {
		return pool5;
	}
	public void setPool5(String pool5) {
		this.pool5 = pool5;
	}
	public String getPool6() {
		return pool6;
	}
	public void setPool6(String pool6) {
		this.pool6 = pool6;
	}
	public String getPool7() {
		return pool7;
	}
	public void setPool7(String pool7) {
		this.pool7 = pool7;
	}
	public String getPool8() {
		return pool8;
	}
	public void setPool8(String pool8) {
		this.pool8 = pool8;
	}
	public String getPool9() {
		return pool9;
	}
	public void setPool9(String pool9) {
		this.pool9 = pool9;
	}
	public String getPool10() {
		return pool10;
	}
	public void setPool10(String pool10) {
		this.pool10 = pool10;
	}
	public String getPool11() {
		return pool11;
	}
	public void setPool11(String pool11) {
		this.pool11 = pool11;
	}
	public String getPool12() {
		return pool12;
	}
	public void setPool12(String pool12) {
		this.pool12 = pool12;
	}
	public String getPool13() {
		return pool13;
	}
	public void setPool13(String pool13) {
		this.pool13 = pool13;
	}
	public String getPool14() {
		return pool14;
	}
	public void setPool14(String pool14) {
		this.pool14 = pool14;
	}
	public String getPool15() {
		return pool15;
	}
	public void setPool15(String pool15) {
		this.pool15 = pool15;
	}
	public String getPool16() {
		return pool16;
	}
	public void setPool16(String pool16) {
		this.pool16 = pool16;
	}
	public String getPool17() {
		return pool17;
	}
	public void setPool17(String pool17) {
		this.pool17 = pool17;
	}
	public String getPool18() {
		return pool18;
	}
	public void setPool18(String pool18) {
		this.pool18 = pool18;
	}
	public String getPoolYtd() {
		return poolYtd;
	}
	public void setPoolYtd(String poolYtd) {
		this.poolYtd = poolYtd;
	}
	public String getSesPoolYtd() {
		return sesPoolYtd;
	}
	public void setSesPoolYtd(String sesPoolYtd) {
		this.sesPoolYtd = sesPoolYtd;
	}

	public String getCustRate1() {
		return custRate1;
	}
	public void setCustRate1(String custRate1) {
		this.custRate1 = custRate1;
	}
	public String getCustRate2() {
		return custRate2;
	}
	public void setCustRate2(String custRate2) {
		this.custRate2 = custRate2;
	}
	public String getCustRate3() {
		return custRate3;
	}
	public void setCustRate3(String custRate3) {
		this.custRate3 = custRate3;
	}
	public String getCustRate4() {
		return custRate4;
	}
	public void setCustRate4(String custRate4) {
		this.custRate4 = custRate4;
	}
	public String getCustRate5() {
		return custRate5;
	}
	public void setCustRate5(String custRate5) {
		this.custRate5 = custRate5;
	}
	public String getCustRate6() {
		return custRate6;
	}
	public void setCustRate6(String custRate6) {
		this.custRate6 = custRate6;
	}
	public String getCustRate7() {
		return custRate7;
	}
	public void setCustRate7(String custRate7) {
		this.custRate7 = custRate7;
	}
	public String getCustRate8() {
		return custRate8;
	}
	public void setCustRate8(String custRate8) {
		this.custRate8 = custRate8;
	}
	public String getCustRate9() {
		return custRate9;
	}
	public void setCustRate9(String custRate9) {
		this.custRate9 = custRate9;
	}
	public String getCustRate10() {
		return custRate10;
	}
	public void setCustRate10(String custRate10) {
		this.custRate10 = custRate10;
	}
	public String getCustRate11() {
		return custRate11;
	}
	public void setCustRate11(String custRate11) {
		this.custRate11 = custRate11;
	}
	public String getCustRate12() {
		return custRate12;
	}
	public void setCustRate12(String custRate12) {
		this.custRate12 = custRate12;
	}
	public String getCustRate13() {
		return custRate13;
	}
	public void setCustRate13(String custRate13) {
		this.custRate13 = custRate13;
	}
	public String getCustRate14() {
		return custRate14;
	}
	public void setCustRate14(String custRate14) {
		this.custRate14 = custRate14;
	}
	public String getCustRate15() {
		return custRate15;
	}
	public void setCustRate15(String custRate15) {
		this.custRate15 = custRate15;
	}
	public String getCustRate16() {
		return custRate16;
	}
	public void setCustRate16(String custRate16) {
		this.custRate16 = custRate16;
	}
	public String getCustRate17() {
		return custRate17;
	}
	public void setCustRate17(String custRate17) {
		this.custRate17 = custRate17;
	}
	public String getCustRate18() {
		return custRate18;
	}
	public void setCustRate18(String custRate18) {
		this.custRate18 = custRate18;
	}
	public String getSpread1() {
		return spread1;
	}
	public void setSpread1(String spread1) {
		this.spread1 = spread1;
	}
	public String getSpread2() {
		return spread2;
	}
	public void setSpread2(String spread2) {
		this.spread2 = spread2;
	}
	public String getSpread3() {
		return spread3;
	}
	public void setSpread3(String spread3) {
		this.spread3 = spread3;
	}
	public String getSpread4() {
		return spread4;
	}
	public void setSpread4(String spread4) {
		this.spread4 = spread4;
	}
	public String getSpread5() {
		return spread5;
	}
	public void setSpread5(String spread5) {
		this.spread5 = spread5;
	}
	public String getSpread6() {
		return spread6;
	}
	public void setSpread6(String spread6) {
		this.spread6 = spread6;
	}
	public String getSpread7() {
		return spread7;
	}
	public void setSpread7(String spread7) {
		this.spread7 = spread7;
	}
	public String getSpread8() {
		return spread8;
	}
	public void setSpread8(String spread8) {
		this.spread8 = spread8;
	}
	public String getSpread9() {
		return spread9;
	}
	public void setSpread9(String spread9) {
		this.spread9 = spread9;
	}
	public String getSpread10() {
		return spread10;
	}
	public void setSpread10(String spread10) {
		this.spread10 = spread10;
	}
	public String getSpread11() {
		return spread11;
	}
	public void setSpread11(String spread11) {
		this.spread11 = spread11;
	}
	public String getSpread12() {
		return spread12;
	}
	public void setSpread12(String spread12) {
		this.spread12 = spread12;
	}
	public String getSpread13() {
		return spread13;
	}
	public void setSpread13(String spread13) {
		this.spread13 = spread13;
	}
	public String getSpread14() {
		return spread14;
	}
	public void setSpread14(String spread14) {
		this.spread14 = spread14;
	}
	public String getSpread15() {
		return spread15;
	}
	public void setSpread15(String spread15) {
		this.spread15 = spread15;
	}
	public String getSpread16() {
		return spread16;
	}
	public void setSpread16(String spread16) {
		this.spread16 = spread16;
	}
	public String getSpread17() {
		return spread17;
	}
	public void setSpread17(String spread17) {
		this.spread17 = spread17;
	}
	public String getSpread18() {
		return spread18;
	}
	public void setSpread18(String spread18) {
		this.spread18 = spread18;
	}
	public String getPnl() {
		return pnl;
	}
	public void setPnl(String pnl) {
		this.pnl = pnl;
	}
	public boolean isPnlFlag() {
		return pnlFlag;
	}
	public void setPnlFlag(boolean pnlFlag) {
		this.pnlFlag = pnlFlag;
	}
	public String getTcount1() {
		return tcount1;
	}
	public void setTcount1(String tcount1) {
		this.tcount1 = tcount1;
	}
	public String getTcount2() {
		return tcount2;
	}
	public void setTcount2(String tcount2) {
		this.tcount2 = tcount2;
	}
	public String getTcount3() {
		return tcount3;
	}
	public void setTcount3(String tcount3) {
		this.tcount3 = tcount3;
	}
	public String getTcount4() {
		return tcount4;
	}
	public void setTcount4(String tcount4) {
		this.tcount4 = tcount4;
	}
	public String getTcount5() {
		return tcount5;
	}
	public void setTcount5(String tcount5) {
		this.tcount5 = tcount5;
	}
	public String getTcount6() {
		return tcount6;
	}
	public void setTcount6(String tcount6) {
		this.tcount6 = tcount6;
	}
	public String getTcount7() {
		return tcount7;
	}
	public void setTcount7(String tcount7) {
		this.tcount7 = tcount7;
	}
	public String getTcount8() {
		return tcount8;
	}
	public void setTcount8(String tcount8) {
		this.tcount8 = tcount8;
	}
	public String getTcount9() {
		return tcount9;
	}
	public void setTcount9(String tcount9) {
		this.tcount9 = tcount9;
	}
	public String getTcount10() {
		return tcount10;
	}
	public void setTcount10(String tcount10) {
		this.tcount10 = tcount10;
	}
	public String getTcount11() {
		return tcount11;
	}
	public void setTcount11(String tcount11) {
		this.tcount11 = tcount11;
	}
	public String getTcount12() {
		return tcount12;
	}
	public void setTcount12(String tcount12) {
		this.tcount12 = tcount12;
	}
	public String getTcount13() {
		return tcount13;
	}
	public void setTcount13(String tcount13) {
		this.tcount13 = tcount13;
	}
	public String getTcount14() {
		return tcount14;
	}
	public void setTcount14(String tcount14) {
		this.tcount14 = tcount14;
	}
	public String getTcount15() {
		return tcount15;
	}
	public void setTcount15(String tcount15) {
		this.tcount15 = tcount15;
	}
	public String getTcount16() {
		return tcount16;
	}
	public void setTcount16(String tcount16) {
		this.tcount16 = tcount16;
	}
	public String getTcount17() {
		return tcount17;
	}
	public void setTcount17(String tcount17) {
		this.tcount17 = tcount17;
	}
	public String getTcount18() {
		return tcount18;
	}
	public void setTcount18(String tcount18) {
		this.tcount18 = tcount18;
	}
	public String getTcountYtd() {
		return tcountYtd;
	}
	public void setTcountYtd(String tcountYtd) {
		this.tcountYtd = tcountYtd;
	}
	public String getTvolume1() {
		return tvolume1;
	}
	public void setTvolume1(String tvolume1) {
		this.tvolume1 = tvolume1;
	}
	public String getTvolume2() {
		return tvolume2;
	}
	public void setTvolume2(String tvolume2) {
		this.tvolume2 = tvolume2;
	}
	public String getTvolume3() {
		return tvolume3;
	}
	public void setTvolume3(String tvolume3) {
		this.tvolume3 = tvolume3;
	}
	public String getTvolume4() {
		return tvolume4;
	}
	public void setTvolume4(String tvolume4) {
		this.tvolume4 = tvolume4;
	}
	public String getTvolume5() {
		return tvolume5;
	}
	public void setTvolume5(String tvolume5) {
		this.tvolume5 = tvolume5;
	}
	public String getTvolume6() {
		return tvolume6;
	}
	public void setTvolume6(String tvolume6) {
		this.tvolume6 = tvolume6;
	}
	public String getTvolume7() {
		return tvolume7;
	}
	public void setTvolume7(String tvolume7) {
		this.tvolume7 = tvolume7;
	}
	public String getTvolume8() {
		return tvolume8;
	}
	public void setTvolume8(String tvolume8) {
		this.tvolume8 = tvolume8;
	}
	public String getTvolume9() {
		return tvolume9;
	}
	public void setTvolume9(String tvolume9) {
		this.tvolume9 = tvolume9;
	}
	public String getTvolume10() {
		return tvolume10;
	}
	public void setTvolume10(String tvolume10) {
		this.tvolume10 = tvolume10;
	}
	public String getTvolume11() {
		return tvolume11;
	}
	public void setTvolume11(String tvolume11) {
		this.tvolume11 = tvolume11;
	}
	public String getTvolume12() {
		return tvolume12;
	}
	public void setTvolume12(String tvolume12) {
		this.tvolume12 = tvolume12;
	}
	public String getTvolume13() {
		return tvolume13;
	}
	public void setTvolume13(String tvolume13) {
		this.tvolume13 = tvolume13;
	}
	public String getTvolume14() {
		return tvolume14;
	}
	public void setTvolume14(String tvolume14) {
		this.tvolume14 = tvolume14;
	}
	public String getTvolume15() {
		return tvolume15;
	}
	public void setTvolume15(String tvolume15) {
		this.tvolume15 = tvolume15;
	}
	public String getTvolume16() {
		return tvolume16;
	}
	public void setTvolume16(String tvolume16) {
		this.tvolume16 = tvolume16;
	}
	public String getTvolume17() {
		return tvolume17;
	}
	public void setTvolume17(String tvolume17) {
		this.tvolume17 = tvolume17;
	}
	public String getTvolume18() {
		return tvolume18;
	}
	public void setTvolume18(String tvolume18) {
		this.tvolume18 = tvolume18;
	}
	public String getTvolumeYtd() {
		return tvolumeYtd;
	}
	public void setTvolumeYtd(String tvolumeYtd) {
		this.tvolumeYtd = tvolumeYtd;
	}
	public int getNumOfDaysForMonth() {
		return numOfDaysForMonth;
	}
	public void setNumOfDaysForMonth(int numOfDaysForMonth) {
		this.numOfDaysForMonth = numOfDaysForMonth;
	}
	public String getProductsDesc() {
		return productsDesc;
	}
	public void setProductsDesc(String productsDesc) {
		this.productsDesc = productsDesc;
	}
	public String getMrlDesc() {
		return mrlDesc;
	}
	public void setMrlDesc(String mrlDesc) {
		this.mrlDesc = mrlDesc;
	}
	public int getLabelMonth() {
		return labelMonth;
	}
	public void setLabelMonth(int labelMonth) {
		this.labelMonth = labelMonth;
	}
	public int getLableYear() {
		return lableYear;
	}
	public void setLableYear(int lableYear) {
		this.lableYear = lableYear;
	}
/*	public String getDrPoolRate() {
		return drPoolRate;
	}
	public void setDrPoolRate(String drPoolRate) {
		this.drPoolRate = drPoolRate;
	}
	public String getCrPoolRate() {
		return crPoolRate;
	}
	public void setCrPoolRate(String crPoolRate) {
		this.crPoolRate = crPoolRate;
	}*/
/*	private String crPoolRate1 ;
	private String crPoolRate2 ;
	private String crPoolRate3 ;
	private String crPoolRate4 ;
	private String crPoolRate5 ;
	private String crPoolRate6 ;
	private String crPoolRate7 ;
	private String crPoolRate8 ;
	private String crPoolRate9 ;
	private String crPoolRate10 ;
	private String crPoolRate11 ;
	private String crPoolRate12 ;
	private String crPoolRate13 ;
	private String crPoolRate14 ;
	private String crPoolRate15 ;
	private String crPoolRate16 ;
	private String crPoolRate17 ;
	private String crPoolRate18 ;
	private String crPoolRateYtd ;

	private String drPoolRate1 ;
	private String drPoolRate2 ;
	private String drPoolRate3 ;
	private String drPoolRate4 ;
	private String drPoolRate5 ;
	private String drPoolRate6 ;
	private String drPoolRate7 ;
	private String drPoolRate8 ;
	private String drPoolRate9 ;
	private String drPoolRate10 ;
	private String drPoolRate11 ;
	private String drPoolRate12 ;
	private String drPoolRate13 ;
	private String drPoolRate14 ;
	private String drPoolRate15 ;
	private String drPoolRate16 ;
	private String drPoolRate17 ;
	private String drPoolRate18 ;
	private String drPoolRateYtd ;*/
/*	public String getCrPoolRate1() {
		return crPoolRate1;
	}
	public void setCrPoolRate1(String crPoolRate1) {
		this.crPoolRate1 = crPoolRate1;
	}
	public String getCrPoolRate2() {
		return crPoolRate2;
	}
	public void setCrPoolRate2(String crPoolRate2) {
		this.crPoolRate2 = crPoolRate2;
	}
	public String getCrPoolRate3() {
		return crPoolRate3;
	}
	public void setCrPoolRate3(String crPoolRate3) {
		this.crPoolRate3 = crPoolRate3;
	}
	public String getCrPoolRate4() {
		return crPoolRate4;
	}
	public void setCrPoolRate4(String crPoolRate4) {
		this.crPoolRate4 = crPoolRate4;
	}
	public String getCrPoolRate5() {
		return crPoolRate5;
	}
	public void setCrPoolRate5(String crPoolRate5) {
		this.crPoolRate5 = crPoolRate5;
	}
	public String getCrPoolRate6() {
		return crPoolRate6;
	}
	public void setCrPoolRate6(String crPoolRate6) {
		this.crPoolRate6 = crPoolRate6;
	}
	public String getCrPoolRate7() {
		return crPoolRate7;
	}
	public void setCrPoolRate7(String crPoolRate7) {
		this.crPoolRate7 = crPoolRate7;
	}
	public String getCrPoolRate8() {
		return crPoolRate8;
	}
	public void setCrPoolRate8(String crPoolRate8) {
		this.crPoolRate8 = crPoolRate8;
	}
	public String getCrPoolRate9() {
		return crPoolRate9;
	}
	public void setCrPoolRate9(String crPoolRate9) {
		this.crPoolRate9 = crPoolRate9;
	}
	public String getCrPoolRate10() {
		return crPoolRate10;
	}
	public void setCrPoolRate10(String crPoolRate10) {
		this.crPoolRate10 = crPoolRate10;
	}
	public String getCrPoolRate11() {
		return crPoolRate11;
	}
	public void setCrPoolRate11(String crPoolRate11) {
		this.crPoolRate11 = crPoolRate11;
	}
	public String getCrPoolRate12() {
		return crPoolRate12;
	}
	public void setCrPoolRate12(String crPoolRate12) {
		this.crPoolRate12 = crPoolRate12;
	}
	public String getCrPoolRate13() {
		return crPoolRate13;
	}
	public void setCrPoolRate13(String crPoolRate13) {
		this.crPoolRate13 = crPoolRate13;
	}
	public String getCrPoolRate14() {
		return crPoolRate14;
	}
	public void setCrPoolRate14(String crPoolRate14) {
		this.crPoolRate14 = crPoolRate14;
	}
	public String getCrPoolRate15() {
		return crPoolRate15;
	}
	public void setCrPoolRate15(String crPoolRate15) {
		this.crPoolRate15 = crPoolRate15;
	}
	public String getCrPoolRate16() {
		return crPoolRate16;
	}
	public void setCrPoolRate16(String crPoolRate16) {
		this.crPoolRate16 = crPoolRate16;
	}
	public String getCrPoolRate17() {
		return crPoolRate17;
	}
	public void setCrPoolRate17(String crPoolRate17) {
		this.crPoolRate17 = crPoolRate17;
	}
	public String getCrPoolRate18() {
		return crPoolRate18;
	}
	public void setCrPoolRate18(String crPoolRate18) {
		this.crPoolRate18 = crPoolRate18;
	}
	public String getCrPoolRateYtd() {
		return crPoolRateYtd;
	}
	public void setCrPoolRateYtd(String crPoolRateYtd) {
		this.crPoolRateYtd = crPoolRateYtd;
	}
	public String getDrPoolRate1() {
		return drPoolRate1;
	}
	public void setDrPoolRate1(String drPoolRate1) {
		this.drPoolRate1 = drPoolRate1;
	}
	public String getDrPoolRate2() {
		return drPoolRate2;
	}
	public void setDrPoolRate2(String drPoolRate2) {
		this.drPoolRate2 = drPoolRate2;
	}
	public String getDrPoolRate3() {
		return drPoolRate3;
	}
	public void setDrPoolRate3(String drPoolRate3) {
		this.drPoolRate3 = drPoolRate3;
	}
	public String getDrPoolRate4() {
		return drPoolRate4;
	}
	public void setDrPoolRate4(String drPoolRate4) {
		this.drPoolRate4 = drPoolRate4;
	}
	public String getDrPoolRate5() {
		return drPoolRate5;
	}
	public void setDrPoolRate5(String drPoolRate5) {
		this.drPoolRate5 = drPoolRate5;
	}
	public String getDrPoolRate6() {
		return drPoolRate6;
	}
	public void setDrPoolRate6(String drPoolRate6) {
		this.drPoolRate6 = drPoolRate6;
	}
	public String getDrPoolRate7() {
		return drPoolRate7;
	}
	public void setDrPoolRate7(String drPoolRate7) {
		this.drPoolRate7 = drPoolRate7;
	}
	public String getDrPoolRate8() {
		return drPoolRate8;
	}
	public void setDrPoolRate8(String drPoolRate8) {
		this.drPoolRate8 = drPoolRate8;
	}
	public String getDrPoolRate9() {
		return drPoolRate9;
	}
	public void setDrPoolRate9(String drPoolRate9) {
		this.drPoolRate9 = drPoolRate9;
	}
	public String getDrPoolRate10() {
		return drPoolRate10;
	}
	public void setDrPoolRate10(String drPoolRate10) {
		this.drPoolRate10 = drPoolRate10;
	}
	public String getDrPoolRate11() {
		return drPoolRate11;
	}
	public void setDrPoolRate11(String drPoolRate11) {
		this.drPoolRate11 = drPoolRate11;
	}
	public String getDrPoolRate12() {
		return drPoolRate12;
	}
	public void setDrPoolRate12(String drPoolRate12) {
		this.drPoolRate12 = drPoolRate12;
	}
	public String getDrPoolRate13() {
		return drPoolRate13;
	}
	public void setDrPoolRate13(String drPoolRate13) {
		this.drPoolRate13 = drPoolRate13;
	}
	public String getDrPoolRate14() {
		return drPoolRate14;
	}
	public void setDrPoolRate14(String drPoolRate14) {
		this.drPoolRate14 = drPoolRate14;
	}
	public String getDrPoolRate15() {
		return drPoolRate15;
	}
	public void setDrPoolRate15(String drPoolRate15) {
		this.drPoolRate15 = drPoolRate15;
	}
	public String getDrPoolRate16() {
		return drPoolRate16;
	}
	public void setDrPoolRate16(String drPoolRate16) {
		this.drPoolRate16 = drPoolRate16;
	}
	public String getDrPoolRate17() {
		return drPoolRate17;
	}
	public void setDrPoolRate17(String drPoolRate17) {
		this.drPoolRate17 = drPoolRate17;
	}
	public String getDrPoolRate18() {
		return drPoolRate18;
	}
	public void setDrPoolRate18(String drPoolRate18) {
		this.drPoolRate18 = drPoolRate18;
	}
	public String getDrPoolRateYtd() {
		return drPoolRateYtd;
	}
	public void setDrPoolRateYtd(String drPoolRateYtd) {
		this.drPoolRateYtd = drPoolRateYtd;
	}*/
	public String getPoolRate() {
		return poolRate;
	}
	public void setPoolRate(String poolRate) {
		this.poolRate = poolRate;
	}
	private String poolRate1 ;
	private String poolRate2 ;
	private String poolRate3 ;
	private String poolRate4 ;
	private String poolRate5 ;
	private String poolRate6 ;
	private String poolRate7 ;
	private String poolRate8 ;
	private String poolRate9 ;
	private String poolRate10 ;
	private String poolRate11 ;
	private String poolRate12 ;
	private String poolRate13 ;
	private String poolRate14 ;
	private String poolRate15 ;
	private String poolRate16 ;
	private String poolRate17 ;
	private String poolRate18 ;
	public String getPoolRate1() {
		return poolRate1;
	}
	public void setPoolRate1(String poolRate1) {
		this.poolRate1 = poolRate1;
	}
	public String getPoolRate2() {
		return poolRate2;
	}
	public void setPoolRate2(String poolRate2) {
		this.poolRate2 = poolRate2;
	}
	public String getPoolRate3() {
		return poolRate3;
	}
	public void setPoolRate3(String poolRate3) {
		this.poolRate3 = poolRate3;
	}
	public String getPoolRate4() {
		return poolRate4;
	}
	public void setPoolRate4(String poolRate4) {
		this.poolRate4 = poolRate4;
	}
	public String getPoolRate5() {
		return poolRate5;
	}
	public void setPoolRate5(String poolRate5) {
		this.poolRate5 = poolRate5;
	}
	public String getPoolRate6() {
		return poolRate6;
	}
	public void setPoolRate6(String poolRate6) {
		this.poolRate6 = poolRate6;
	}
	public String getPoolRate7() {
		return poolRate7;
	}
	public void setPoolRate7(String poolRate7) {
		this.poolRate7 = poolRate7;
	}
	public String getPoolRate8() {
		return poolRate8;
	}
	public void setPoolRate8(String poolRate8) {
		this.poolRate8 = poolRate8;
	}
	public String getPoolRate9() {
		return poolRate9;
	}
	public void setPoolRate9(String poolRate9) {
		this.poolRate9 = poolRate9;
	}
	public String getPoolRate10() {
		return poolRate10;
	}
	public void setPoolRate10(String poolRate10) {
		this.poolRate10 = poolRate10;
	}
	public String getPoolRate11() {
		return poolRate11;
	}
	public void setPoolRate11(String poolRate11) {
		this.poolRate11 = poolRate11;
	}
	public String getPoolRate12() {
		return poolRate12;
	}
	public void setPoolRate12(String poolRate12) {
		this.poolRate12 = poolRate12;
	}
	public String getPoolRate13() {
		return poolRate13;
	}
	public void setPoolRate13(String poolRate13) {
		this.poolRate13 = poolRate13;
	}
	public String getPoolRate14() {
		return poolRate14;
	}
	public void setPoolRate14(String poolRate14) {
		this.poolRate14 = poolRate14;
	}
	public String getPoolRate15() {
		return poolRate15;
	}
	public void setPoolRate15(String poolRate15) {
		this.poolRate15 = poolRate15;
	}
	public String getPoolRate16() {
		return poolRate16;
	}
	public void setPoolRate16(String poolRate16) {
		this.poolRate16 = poolRate16;
	}
	public String getPoolRate17() {
		return poolRate17;
	}
	public void setPoolRate17(String poolRate17) {
		this.poolRate17 = poolRate17;
	}
	public String getPoolRate18() {
		return poolRate18;
	}
	public void setPoolRate18(String poolRate18) {
		this.poolRate18 = poolRate18;
	}
	public String getMrlType() {
		return mrlType;
	}
	public void setMrlType(String mrlType) {
		this.mrlType = mrlType;
	}
	public String getVisionSbu() {
		return visionSbu;
	}
	public void setVisionSbu(String visionSbu) {
		this.visionSbu = visionSbu;
	}
	public String getVisionSbuDesc() {
		return visionSbuDesc;
	}
	public void setVisionSbuDesc(String visionSbuDesc) {
		this.visionSbuDesc = visionSbuDesc;
	}
	public String getAoName() {
		return aoName;
	}
	public void setAoName(String aoName) {
		this.aoName = aoName;
	}
	public String getAccountOfficer() {
		return accountOfficer;
	}
	public void setAccountOfficer(String accountOfficer) {
		this.accountOfficer = accountOfficer;
	}
	public int getNumOfColumn() {
		return numOfColumn;
	}
	public void setNumOfColumn(int numOfColumn) {
		this.numOfColumn = numOfColumn;
	}
	public String getYtd() {
		return ytd;
	}
	public void setYtd(String ytd) {
		this.ytd = ytd;
	}
	public String getSesYtd() {
		return sesYtd;
	}
	public void setSesYtd(String sesYtd) {
		this.sesYtd = sesYtd;
	}
	public int getNumOfDaysFor1() {
		return numOfDaysFor1;
	}
	public void setNumOfDaysFor1(int numOfDaysFor1) {
		this.numOfDaysFor1 = numOfDaysFor1;
	}
	public int getNumOfDaysFor2() {
		return numOfDaysFor2;
	}
	public void setNumOfDaysFor2(int numOfDaysFor2) {
		this.numOfDaysFor2 = numOfDaysFor2;
	}
	public int getNumOfDaysFor3() {
		return numOfDaysFor3;
	}
	public void setNumOfDaysFor3(int numOfDaysFor3) {
		this.numOfDaysFor3 = numOfDaysFor3;
	}
	public int getNumOfDaysFor4() {
		return numOfDaysFor4;
	}
	public void setNumOfDaysFor4(int numOfDaysFor4) {
		this.numOfDaysFor4 = numOfDaysFor4;
	}
	public int getNumOfDaysFor5() {
		return numOfDaysFor5;
	}
	public void setNumOfDaysFor5(int numOfDaysFor5) {
		this.numOfDaysFor5 = numOfDaysFor5;
	}
	public int getNumOfDaysFor6() {
		return numOfDaysFor6;
	}
	public void setNumOfDaysFor6(int numOfDaysFor6) {
		this.numOfDaysFor6 = numOfDaysFor6;
	}
	public int getNumOfDaysFor7() {
		return numOfDaysFor7;
	}
	public void setNumOfDaysFor7(int numOfDaysFor7) {
		this.numOfDaysFor7 = numOfDaysFor7;
	}
	public int getNumOfDaysFor8() {
		return numOfDaysFor8;
	}
	public void setNumOfDaysFor8(int numOfDaysFor8) {
		this.numOfDaysFor8 = numOfDaysFor8;
	}
	public int getNumOfDaysFor9() {
		return numOfDaysFor9;
	}
	public void setNumOfDaysFor9(int numOfDaysFor9) {
		this.numOfDaysFor9 = numOfDaysFor9;
	}
	public int getNumOfDaysFor10() {
		return numOfDaysFor10;
	}
	public void setNumOfDaysFor10(int numOfDaysFor10) {
		this.numOfDaysFor10 = numOfDaysFor10;
	}
	public int getNumOfDaysFor11() {
		return numOfDaysFor11;
	}
	public void setNumOfDaysFor11(int numOfDaysFor11) {
		this.numOfDaysFor11 = numOfDaysFor11;
	}
	public int getNumOfDaysFor12() {
		return numOfDaysFor12;
	}
	public void setNumOfDaysFor12(int numOfDaysFor12) {
		this.numOfDaysFor12 = numOfDaysFor12;
	}
	public int getNumOfDaysFor13() {
		return numOfDaysFor13;
	}
	public void setNumOfDaysFor13(int numOfDaysFor13) {
		this.numOfDaysFor13 = numOfDaysFor13;
	}
	public int getNumOfDaysFor14() {
		return numOfDaysFor14;
	}
	public void setNumOfDaysFor14(int numOfDaysFor14) {
		this.numOfDaysFor14 = numOfDaysFor14;
	}
	public int getNumOfDaysFor15() {
		return numOfDaysFor15;
	}
	public void setNumOfDaysFor15(int numOfDaysFor15) {
		this.numOfDaysFor15 = numOfDaysFor15;
	}
	public int getNumOfDaysFor16() {
		return numOfDaysFor16;
	}
	public void setNumOfDaysFor16(int numOfDaysFor16) {
		this.numOfDaysFor16 = numOfDaysFor16;
	}
	public int getNumOfDaysFor17() {
		return numOfDaysFor17;
	}
	public void setNumOfDaysFor17(int numOfDaysFor17) {
		this.numOfDaysFor17 = numOfDaysFor17;
	}
	public int getNumOfDaysFor18() {
		return numOfDaysFor18;
	}
	public void setNumOfDaysFor18(int numOfDaysFor18) {
		this.numOfDaysFor18 = numOfDaysFor18;
	}
	public String getPeriod1() {
		return period1;
	}
	public void setPeriod1(String period1) {
		this.period1 = period1;
	}
	public String getPeriod2() {
		return period2;
	}
	public void setPeriod2(String period2) {
		this.period2 = period2;
	}
	public String getPeriod3() {
		return period3;
	}
	public void setPeriod3(String period3) {
		this.period3 = period3;
	}
	public String getPeriod4() {
		return period4;
	}
	public void setPeriod4(String period4) {
		this.period4 = period4;
	}
	public String getPeriod5() {
		return period5;
	}
	public void setPeriod5(String period5) {
		this.period5 = period5;
	}
	public String getPeriod6() {
		return period6;
	}
	public void setPeriod6(String period6) {
		this.period6 = period6;
	}
	public String getPeriod7() {
		return period7;
	}
	public void setPeriod7(String period7) {
		this.period7 = period7;
	}
	public String getPeriod8() {
		return period8;
	}
	public void setPeriod8(String period8) {
		this.period8 = period8;
	}
	public String getPeriod9() {
		return period9;
	}
	public void setPeriod9(String period9) {
		this.period9 = period9;
	}
	public String getPeriod10() {
		return period10;
	}
	public void setPeriod10(String period10) {
		this.period10 = period10;
	}
	public String getPeriod11() {
		return period11;
	}
	public void setPeriod11(String period11) {
		this.period11 = period11;
	}
	public String getPeriod12() {
		return period12;
	}
	public void setPeriod12(String period12) {
		this.period12 = period12;
	}
	public String getPeriod13() {
		return period13;
	}
	public void setPeriod13(String period13) {
		this.period13 = period13;
	}
	public String getPeriod14() {
		return period14;
	}
	public void setPeriod14(String period14) {
		this.period14 = period14;
	}
	public String getPeriod15() {
		return period15;
	}
	public void setPeriod15(String period15) {
		this.period15 = period15;
	}
	public String getPeriod16() {
		return period16;
	}
	public void setPeriod16(String period16) {
		this.period16 = period16;
	}
	public String getPeriod17() {
		return period17;
	}
	public void setPeriod17(String period17) {
		this.period17 = period17;
	}
	public String getPeriod18() {
		return period18;
	}
	public void setPeriod18(String period18) {
		this.period18 = period18;
	}
	public String getSesTvolumeYtd() {
		return sesTvolumeYtd;
	}
	public void setSesTvolumeYtd(String sesTvolumeYtd) {
		this.sesTvolumeYtd = sesTvolumeYtd;
	}
	public String getSesTcountYtd() {
		return sesTcountYtd;
	}
	public void setSesTcountYtd(String sesTcountYtd) {
		this.sesTcountYtd = sesTcountYtd;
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

}