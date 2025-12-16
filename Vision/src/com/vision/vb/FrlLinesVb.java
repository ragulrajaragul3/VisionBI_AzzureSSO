package com.vision.vb;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class FrlLinesVb extends CommonVb {
	private static final long serialVersionUID = -1910639731806924682L;
	private String frlLine  = "";
	private String frlDescription = "";
	private String frlShortDesc  = "";
	private int sourceTypeNt= 0;
	private int sourceType= -1;
	private int frlTypeNt= 0;
	private int frlType= -1;
	private String mrlControlLine = "";
	private String frlAttribute01 = "";
	private String frlAttribute02 = "";
	private String frlAttribute03 = "";
	private String frlAttribute04 = "";
	private String frlAttribute05 = "";
	private String frlAttribute06 = "";
	private String frlAttribute07 = "";
	private String frlAttribute08 = "";
	private String frlAttribute09 = "";
	private String frlAttribute10 = "";
	private String frlAttribute11 = "";
	private String frlAttribute12 = "";
	private String frlAttribute13 = "";
	private String frlAttribute14 = "";
	private String frlAttribute15 = "";
	private String frlAttribute16 = "";
	private String frlAttribute17 = "";
	private String frlAttribute18 = "";
	private String frlAttribute19 = "";
	private String frlAttribute20 = "";
	private String frlAttribute21 = "";
	private String frlAttribute22 = "";
	private String frlAttribute23 = "";
	private String frlAttribute24 = "";
	private String frlAttribute25 = "";
	private String frlAttribute26 = "";
	private String frlAttribute27 = "";
	private String frlAttribute28 = "";
	private String frlAttribute29 = "";
	private String frlAttribute30 = "";
	private String frlAttribute01Desc = "";
	private String frlAttribute02Desc = "";
	private String frlAttribute03Desc = "";
	private String frlAttribute04Desc = "";
	private String frlAttribute05Desc = "";
	private String frlAttribute06Desc = "";
	private String frlAttribute07Desc = "";
	private String frlAttribute08Desc = "";
	private String frlAttribute09Desc = "";
	private String frlAttribute10Desc = "";
	private String frlAttribute11Desc = "";
	private String frlAttribute12Desc = "";
	private String frlAttribute13Desc = "";
	private String frlAttribute14Desc = "";
	private String frlAttribute15Desc = "";
	private String frlAttribute16Desc = "";
	private String frlAttribute17Desc = "";
	private String frlAttribute18Desc = "";
	private String frlAttribute19Desc = "";
	private String frlAttribute20Desc = "";
	private String frlAttribute21Desc = "";
	private String frlAttribute22Desc = "";
	private String frlAttribute23Desc = "";
	private String frlAttribute24Desc = "";
	private String frlAttribute25Desc = "";
	private String frlAttribute26Desc = "";
	private String frlAttribute27Desc = "";
	private String frlAttribute28Desc = "";
	private String frlAttribute29Desc = "";
	private String frlAttribute30Desc = "";
	private String mrlControlLineDesc = "";
	private int frlStatusNt = 0; 
	private int frlStatus = -1;
	private List<FrlBalanceTypesVb> frlBalanceTypeList = new ArrayList<FrlBalanceTypesVb>(0);
	private List<FrlCalculationsVb> frlCalculationsList = new ArrayList<FrlCalculationsVb>(0);
	private Map<String,List> mapFrlCalculations=null;
	private int countOfUnauthorizedBalTypes=0;
	private int countOfUnauthorizedCalculations=0;
	public String getFrlLine() {
		return frlLine;
	}
	public void setFrlLine(String frlLine) {
		this.frlLine = frlLine;
	}
	public String getFrlDescription() {
		return frlDescription;
	}
	public void setFrlDescription(String frlDescription) {
		this.frlDescription = frlDescription;
	}
	public String getFrlShortDesc() {
		return frlShortDesc;
	}
	public void setFrlShortDesc(String frlShortDesc) {
		this.frlShortDesc = frlShortDesc;
	}
	public int getSourceTypeNt() {
		return sourceTypeNt;
	}
	public void setSourceTypeNt(int sourceTypeNt) {
		this.sourceTypeNt = sourceTypeNt;
	}
	public int getSourceType() {
		return sourceType;
	}
	public void setSourceType(int sourceType) {
		this.sourceType = sourceType;
	}
	public int getFrlTypeNt() {
		return frlTypeNt;
	}
	public void setFrlTypeNt(int frlTypeNt) {
		this.frlTypeNt = frlTypeNt;
	}
	public int getFrlType() {
		return frlType;
	}
	public void setFrlType(int frlType) {
		this.frlType = frlType;
	}
	public String getMrlControlLine() {
		return mrlControlLine;
	}
	public void setMrlControlLine(String mrlControlLine) {
		this.mrlControlLine = mrlControlLine;
	}
	public String getFrlAttribute01() {
		return frlAttribute01;
	}
	public void setFrlAttribute01(String frlAttribute01) {
		this.frlAttribute01 = frlAttribute01;
	}
	public String getFrlAttribute02() {
		return frlAttribute02;
	}
	public void setFrlAttribute02(String frlAttribute02) {
		this.frlAttribute02 = frlAttribute02;
	}
	public String getFrlAttribute03() {
		return frlAttribute03;
	}
	public void setFrlAttribute03(String frlAttribute03) {
		this.frlAttribute03 = frlAttribute03;
	}
	public String getFrlAttribute04() {
		return frlAttribute04;
	}
	public void setFrlAttribute04(String frlAttribute04) {
		this.frlAttribute04 = frlAttribute04;
	}
	public String getFrlAttribute05() {
		return frlAttribute05;
	}
	public void setFrlAttribute05(String frlAttribute05) {
		this.frlAttribute05 = frlAttribute05;
	}
	public String getFrlAttribute06() {
		return frlAttribute06;
	}
	public void setFrlAttribute06(String frlAttribute06) {
		this.frlAttribute06 = frlAttribute06;
	}
	public String getFrlAttribute07() {
		return frlAttribute07;
	}
	public void setFrlAttribute07(String frlAttribute07) {
		this.frlAttribute07 = frlAttribute07;
	}
	public String getFrlAttribute08() {
		return frlAttribute08;
	}
	public void setFrlAttribute08(String frlAttribute08) {
		this.frlAttribute08 = frlAttribute08;
	}
	public String getFrlAttribute09() {
		return frlAttribute09;
	}
	public void setFrlAttribute09(String frlAttribute09) {
		this.frlAttribute09 = frlAttribute09;
	}
	public String getFrlAttribute10() {
		return frlAttribute10;
	}
	public void setFrlAttribute10(String frlAttribute10) {
		this.frlAttribute10 = frlAttribute10;
	}
	public String getFrlAttribute11() {
		return frlAttribute11;
	}
	public void setFrlAttribute11(String frlAttribute11) {
		this.frlAttribute11 = frlAttribute11;
	}
	public String getFrlAttribute12() {
		return frlAttribute12;
	}
	public void setFrlAttribute12(String frlAttribute12) {
		this.frlAttribute12 = frlAttribute12;
	}
	public String getFrlAttribute13() {
		return frlAttribute13;
	}
	public void setFrlAttribute13(String frlAttribute13) {
		this.frlAttribute13 = frlAttribute13;
	}
	public String getFrlAttribute14() {
		return frlAttribute14;
	}
	public void setFrlAttribute14(String frlAttribute14) {
		this.frlAttribute14 = frlAttribute14;
	}
	public String getFrlAttribute15() {
		return frlAttribute15;
	}
	public void setFrlAttribute15(String frlAttribute15) {
		this.frlAttribute15 = frlAttribute15;
	}
	public String getFrlAttribute16() {
		return frlAttribute16;
	}
	public void setFrlAttribute16(String frlAttribute16) {
		this.frlAttribute16 = frlAttribute16;
	}
	public String getFrlAttribute17() {
		return frlAttribute17;
	}
	public void setFrlAttribute17(String frlAttribute17) {
		this.frlAttribute17 = frlAttribute17;
	}
	public String getFrlAttribute18() {
		return frlAttribute18;
	}
	public void setFrlAttribute18(String frlAttribute18) {
		this.frlAttribute18 = frlAttribute18;
	}
	public String getFrlAttribute19() {
		return frlAttribute19;
	}
	public void setFrlAttribute19(String frlAttribute19) {
		this.frlAttribute19 = frlAttribute19;
	}
	public String getFrlAttribute20() {
		return frlAttribute20;
	}
	public void setFrlAttribute20(String frlAttribute20) {
		this.frlAttribute20 = frlAttribute20;
	}
	public String getFrlAttribute21() {
		return frlAttribute21;
	}
	public void setFrlAttribute21(String frlAttribute21) {
		this.frlAttribute21 = frlAttribute21;
	}
	public String getFrlAttribute22() {
		return frlAttribute22;
	}
	public void setFrlAttribute22(String frlAttribute22) {
		this.frlAttribute22 = frlAttribute22;
	}
	public String getFrlAttribute23() {
		return frlAttribute23;
	}
	public void setFrlAttribute23(String frlAttribute23) {
		this.frlAttribute23 = frlAttribute23;
	}
	public String getFrlAttribute24() {
		return frlAttribute24;
	}
	public void setFrlAttribute24(String frlAttribute24) {
		this.frlAttribute24 = frlAttribute24;
	}
	public String getFrlAttribute25() {
		return frlAttribute25;
	}
	public void setFrlAttribute25(String frlAttribute25) {
		this.frlAttribute25 = frlAttribute25;
	}
	public String getFrlAttribute26() {
		return frlAttribute26;
	}
	public void setFrlAttribute26(String frlAttribute26) {
		this.frlAttribute26 = frlAttribute26;
	}
	public String getFrlAttribute27() {
		return frlAttribute27;
	}
	public void setFrlAttribute27(String frlAttribute27) {
		this.frlAttribute27 = frlAttribute27;
	}
	public String getFrlAttribute28() {
		return frlAttribute28;
	}
	public void setFrlAttribute28(String frlAttribute28) {
		this.frlAttribute28 = frlAttribute28;
	}
	public String getFrlAttribute29() {
		return frlAttribute29;
	}
	public void setFrlAttribute29(String frlAttribute29) {
		this.frlAttribute29 = frlAttribute29;
	}
	public String getFrlAttribute30() {
		return frlAttribute30;
	}
	public void setFrlAttribute30(String frlAttribute30) {
		this.frlAttribute30 = frlAttribute30;
	}
	public String getFrlAttribute01Desc() {
		return frlAttribute01Desc;
	}
	public void setFrlAttribute01Desc(String frlAttribute01Desc) {
		this.frlAttribute01Desc = frlAttribute01Desc;
	}
	public String getFrlAttribute02Desc() {
		return frlAttribute02Desc;
	}
	public void setFrlAttribute02Desc(String frlAttribute02Desc) {
		this.frlAttribute02Desc = frlAttribute02Desc;
	}
	public String getFrlAttribute03Desc() {
		return frlAttribute03Desc;
	}
	public void setFrlAttribute03Desc(String frlAttribute03Desc) {
		this.frlAttribute03Desc = frlAttribute03Desc;
	}
	public String getFrlAttribute04Desc() {
		return frlAttribute04Desc;
	}
	public void setFrlAttribute04Desc(String frlAttribute04Desc) {
		this.frlAttribute04Desc = frlAttribute04Desc;
	}
	public String getFrlAttribute05Desc() {
		return frlAttribute05Desc;
	}
	public void setFrlAttribute05Desc(String frlAttribute05Desc) {
		this.frlAttribute05Desc = frlAttribute05Desc;
	}
	public String getFrlAttribute06Desc() {
		return frlAttribute06Desc;
	}
	public void setFrlAttribute06Desc(String frlAttribute06Desc) {
		this.frlAttribute06Desc = frlAttribute06Desc;
	}
	public String getFrlAttribute07Desc() {
		return frlAttribute07Desc;
	}
	public void setFrlAttribute07Desc(String frlAttribute07Desc) {
		this.frlAttribute07Desc = frlAttribute07Desc;
	}
	public String getFrlAttribute08Desc() {
		return frlAttribute08Desc;
	}
	public void setFrlAttribute08Desc(String frlAttribute08Desc) {
		this.frlAttribute08Desc = frlAttribute08Desc;
	}
	public String getFrlAttribute09Desc() {
		return frlAttribute09Desc;
	}
	public void setFrlAttribute09Desc(String frlAttribute09Desc) {
		this.frlAttribute09Desc = frlAttribute09Desc;
	}
	public String getFrlAttribute10Desc() {
		return frlAttribute10Desc;
	}
	public void setFrlAttribute10Desc(String frlAttribute10Desc) {
		this.frlAttribute10Desc = frlAttribute10Desc;
	}
	public String getFrlAttribute11Desc() {
		return frlAttribute11Desc;
	}
	public void setFrlAttribute11Desc(String frlAttribute11Desc) {
		this.frlAttribute11Desc = frlAttribute11Desc;
	}
	public String getFrlAttribute12Desc() {
		return frlAttribute12Desc;
	}
	public void setFrlAttribute12Desc(String frlAttribute12Desc) {
		this.frlAttribute12Desc = frlAttribute12Desc;
	}
	public String getFrlAttribute13Desc() {
		return frlAttribute13Desc;
	}
	public void setFrlAttribute13Desc(String frlAttribute13Desc) {
		this.frlAttribute13Desc = frlAttribute13Desc;
	}
	public String getFrlAttribute14Desc() {
		return frlAttribute14Desc;
	}
	public void setFrlAttribute14Desc(String frlAttribute14Desc) {
		this.frlAttribute14Desc = frlAttribute14Desc;
	}
	public String getFrlAttribute15Desc() {
		return frlAttribute15Desc;
	}
	public void setFrlAttribute15Desc(String frlAttribute15Desc) {
		this.frlAttribute15Desc = frlAttribute15Desc;
	}
	public String getFrlAttribute16Desc() {
		return frlAttribute16Desc;
	}
	public void setFrlAttribute16Desc(String frlAttribute16Desc) {
		this.frlAttribute16Desc = frlAttribute16Desc;
	}
	public String getFrlAttribute17Desc() {
		return frlAttribute17Desc;
	}
	public void setFrlAttribute17Desc(String frlAttribute17Desc) {
		this.frlAttribute17Desc = frlAttribute17Desc;
	}
	public String getFrlAttribute18Desc() {
		return frlAttribute18Desc;
	}
	public void setFrlAttribute18Desc(String frlAttribute18Desc) {
		this.frlAttribute18Desc = frlAttribute18Desc;
	}
	public String getFrlAttribute19Desc() {
		return frlAttribute19Desc;
	}
	public void setFrlAttribute19Desc(String frlAttribute19Desc) {
		this.frlAttribute19Desc = frlAttribute19Desc;
	}
	public String getFrlAttribute20Desc() {
		return frlAttribute20Desc;
	}
	public void setFrlAttribute20Desc(String frlAttribute20Desc) {
		this.frlAttribute20Desc = frlAttribute20Desc;
	}
	public String getFrlAttribute21Desc() {
		return frlAttribute21Desc;
	}
	public void setFrlAttribute21Desc(String frlAttribute21Desc) {
		this.frlAttribute21Desc = frlAttribute21Desc;
	}
	public String getFrlAttribute22Desc() {
		return frlAttribute22Desc;
	}
	public void setFrlAttribute22Desc(String frlAttribute22Desc) {
		this.frlAttribute22Desc = frlAttribute22Desc;
	}
	public String getFrlAttribute23Desc() {
		return frlAttribute23Desc;
	}
	public void setFrlAttribute23Desc(String frlAttribute23Desc) {
		this.frlAttribute23Desc = frlAttribute23Desc;
	}
	public String getFrlAttribute24Desc() {
		return frlAttribute24Desc;
	}
	public void setFrlAttribute24Desc(String frlAttribute24Desc) {
		this.frlAttribute24Desc = frlAttribute24Desc;
	}
	public String getFrlAttribute25Desc() {
		return frlAttribute25Desc;
	}
	public void setFrlAttribute25Desc(String frlAttribute25Desc) {
		this.frlAttribute25Desc = frlAttribute25Desc;
	}
	public String getFrlAttribute26Desc() {
		return frlAttribute26Desc;
	}
	public void setFrlAttribute26Desc(String frlAttribute26Desc) {
		this.frlAttribute26Desc = frlAttribute26Desc;
	}
	public String getFrlAttribute27Desc() {
		return frlAttribute27Desc;
	}
	public void setFrlAttribute27Desc(String frlAttribute27Desc) {
		this.frlAttribute27Desc = frlAttribute27Desc;
	}
	public String getFrlAttribute28Desc() {
		return frlAttribute28Desc;
	}
	public void setFrlAttribute28Desc(String frlAttribute28Desc) {
		this.frlAttribute28Desc = frlAttribute28Desc;
	}
	public String getFrlAttribute29Desc() {
		return frlAttribute29Desc;
	}
	public void setFrlAttribute29Desc(String frlAttribute29Desc) {
		this.frlAttribute29Desc = frlAttribute29Desc;
	}
	public String getFrlAttribute30Desc() {
		return frlAttribute30Desc;
	}
	public void setFrlAttribute30Desc(String frlAttribute30Desc) {
		this.frlAttribute30Desc = frlAttribute30Desc;
	}
	public String getMrlControlLineDesc() {
		return mrlControlLineDesc;
	}
	public void setMrlControlLineDesc(String mrlControlLineDesc) {
		this.mrlControlLineDesc = mrlControlLineDesc;
	}
	public int getFrlStatusNt() {
		return frlStatusNt;
	}
	public void setFrlStatusNt(int frlStatusNt) {
		this.frlStatusNt = frlStatusNt;
	}
	public int getFrlStatus() {
		return frlStatus;
	}
	public void setFrlStatus(int frlStatus) {
		this.frlStatus = frlStatus;
	}
	public boolean compare(FrlLinesVb pObject){
		if(!this.frlLine.equals(pObject.frlLine)
				|| ! this.frlLine.trim().equals(pObject.frlLine)
				|| ! this.frlDescription.trim().equals(pObject.frlDescription)
				|| ! this.frlShortDesc.trim().equals(pObject.frlShortDesc)
				|| this.sourceTypeNt!=pObject.sourceTypeNt
				|| this.sourceType!=pObject.sourceType
				|| this.frlTypeNt!=pObject.frlTypeNt
				|| this.frlType!=pObject.frlType
				|| ! this.mrlControlLine.trim().equals(pObject.mrlControlLine)
				|| ! this.frlAttribute01.trim().equals(pObject.frlAttribute01)
				|| ! this.frlAttribute02.trim().equals(pObject.frlAttribute02)
				|| ! this.frlAttribute03.trim().equals(pObject.frlAttribute03)
				|| ! this.frlAttribute04.trim().equals(pObject.frlAttribute04)
				|| ! this.frlAttribute05.trim().equals(pObject.frlAttribute05)
				|| ! this.frlAttribute06.trim().equals(pObject.frlAttribute06)
				|| ! this.frlAttribute07.trim().equals(pObject.frlAttribute07)
				|| ! this.frlAttribute08.trim().equals(pObject.frlAttribute08)
				|| ! this.frlAttribute09.trim().equals(pObject.frlAttribute09)
				|| ! this.frlAttribute10.trim().equals(pObject.frlAttribute10)
				|| ! this.frlAttribute11.trim().equals(pObject.frlAttribute11)
				|| ! this.frlAttribute12.trim().equals(pObject.frlAttribute12)
				|| ! this.frlAttribute13.trim().equals(pObject.frlAttribute13)
				|| ! this.frlAttribute14.trim().equals(pObject.frlAttribute14)
				|| ! this.frlAttribute15.trim().equals(pObject.frlAttribute15)
				|| ! this.frlAttribute16.trim().equals(pObject.frlAttribute16)
				|| ! this.frlAttribute17.trim().equals(pObject.frlAttribute17)
				|| ! this.frlAttribute18.trim().equals(pObject.frlAttribute18)
				|| ! this.frlAttribute19.trim().equals(pObject.frlAttribute19)
				|| ! this.frlAttribute20.trim().equals(pObject.frlAttribute20)
				|| ! this.frlAttribute21.trim().equals(pObject.frlAttribute21)
				|| ! this.frlAttribute22.trim().equals(pObject.frlAttribute22)
				|| ! this.frlAttribute23.trim().equals(pObject.frlAttribute23)
				|| ! this.frlAttribute24.trim().equals(pObject.frlAttribute24)
				|| ! this.frlAttribute25.trim().equals(pObject.frlAttribute25)
				|| ! this.frlAttribute26.trim().equals(pObject.frlAttribute26)
				|| ! this.frlAttribute27.trim().equals(pObject.frlAttribute27)
				|| ! this.frlAttribute28.trim().equals(pObject.frlAttribute28)
				|| ! this.frlAttribute29.trim().equals(pObject.frlAttribute29)
				|| ! this.frlAttribute30.trim().equals(pObject.frlAttribute30)
				||   this.frlStatus!=pObject.frlStatus
				){
			return false;
		}

		return true;
	}
	public List<FrlBalanceTypesVb> getFrlBalanceTypeList() {
		return frlBalanceTypeList;
	}
	public void setFrlBalanceTypeList(List<FrlBalanceTypesVb> frlBalanceTypeList) {
		this.frlBalanceTypeList = frlBalanceTypeList;
	}
	public List<FrlCalculationsVb> getFrlCalculationsList() {
		return frlCalculationsList;
	}
	public void setFrlCalculationsList(List<FrlCalculationsVb> frlCalculationsList) {
		this.frlCalculationsList = frlCalculationsList;
	}
	public Map<String, List> getMapFrlCalculations() {
		return mapFrlCalculations;
	}
	public void setMapFrlCalculations(Map<String, List> mapFrlCalculations) {
		this.mapFrlCalculations = mapFrlCalculations;
	}
	public int getCountOfUnauthorizedBalTypes() {
		return countOfUnauthorizedBalTypes;
	}
	public void setCountOfUnauthorizedBalTypes(int countOfUnauthorizedBalTypes) {
		this.countOfUnauthorizedBalTypes = countOfUnauthorizedBalTypes;
	}
	public int getCountOfUnauthorizedCalculations() {
		return countOfUnauthorizedCalculations;
	}
	public void setCountOfUnauthorizedCalculations(
			int countOfUnauthorizedCalculations) {
		this.countOfUnauthorizedCalculations = countOfUnauthorizedCalculations;
	}	
}
