package com.vision.vb;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

public class MgtHeadersVb extends CommonVb {

	private static final long serialVersionUID = 1L;
	private String actionId = "";
	private String lineNumber = "1";
	private String year = "";
	private String mgtReference = "";
	private String maDescription = "";
	private String maNotes = "";
	private String maAttachments = "";
	private String fileName = "";
	private int dataTypeAt =  0;
	private String dataType = "";
	private String maSource = "";
	private String currency = "";
	private String userResponsibility =  "";
	private String legalVehicle = "";
	private int maReasonCodeNt =  0;
	private int maReasonCode =  -1;
	private Integer batchSequence =  -1;
	private String uploadAllowed = "";
	private int mgtHeadersStatusNt =  0;
	private int mgtHeadersStatus =  0;
	private String legalVehicleDesc = "";
	private String userDesc = "";
	private String status = "";
	private String category = "";
	private String month = "";
	private int countOfUnauthorizedBalances = 0;
	private int countOfBalancesByMaker = 0;
	private int countOfAuthorizedBalances = 0;
	private int countUnAuthDetailsBySessionUser = 0;
	private int countUnauthorizedDetails = 0;
	private int totalBalancesCount = 0;
	private int totalDetailsCount = 0;
	private boolean warningsProcessed = false;
	private boolean authorizationEnable = false;
	private List<MgtDetailsVb> mgtDetails;
	private List<MgtBalancesVb> mgtBalances;
	
	private Map<String, MgtBalancesVb> monthMap = null;
	private Map<String,String> mapCountByMaker = null;
	private Map<String,String> mapCurrentYearMonth = null;
	private Map<String,String> mapUnauthorizedBalsByMonth = null;
	private List<String> offsetSequences = null;
	
	private boolean proilePictureChange = false;
	
	public boolean isProilePictureChange() {
		return proilePictureChange;
	}

	public void setProilePictureChange(boolean proilePictureChange) {
		this.proilePictureChange = proilePictureChange;
	}
	private MultipartFile file;

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
	
	public String getActionId() {
		return actionId;
	}
	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
	public String getLineNumber() {
		return lineNumber;
	}
	public void setLineNumber(String lineNumber) {
		this.lineNumber = lineNumber;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMgtReference() {
		return mgtReference;
	}
	public void setMgtReference(String mgtReference) {
		this.mgtReference = mgtReference;
	}
	public String getMaDescription() {
		return maDescription;
	}
	public void setMaDescription(String maDescription) {
		this.maDescription = maDescription;
	}
	public String getMaNotes() {
		return maNotes;
	}
	public void setMaNotes(String maNotes) {
		this.maNotes = maNotes;
	}
	public String getMaAttachments() {
		return maAttachments;
	}
	public void setMaAttachments(String maAttachments) {
		this.maAttachments = maAttachments;
	}
	public int getDataTypeAt() {
		return dataTypeAt;
	}
	public void setDataTypeAt(int dataTypeAt) {
		this.dataTypeAt = dataTypeAt;
	}
	public String getDataType() {
		return dataType;
	}
	public void setDataType(String dataType) {
		this.dataType = dataType;
	}
	public String getMaSource() {
		return maSource;
	}
	public void setMaSource(String maSource) {
		this.maSource = maSource;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getUserResponsibility() {
		return userResponsibility;
	}
	public void setUserResponsibility(String userResponsibility) {
		this.userResponsibility = userResponsibility;
	}
	public String getLegalVehicle() {
		return legalVehicle;
	}
	public void setLegalVehicle(String legalVehicle) {
		this.legalVehicle = legalVehicle;
	}
	public int getMaReasonCodeNt() {
		return maReasonCodeNt;
	}
	public void setMaReasonCodeNt(int maReasonCodeNt) {
		this.maReasonCodeNt = maReasonCodeNt;
	}
	public int getMaReasonCode() {
		return maReasonCode;
	}
	public void setMaReasonCode(int maReasonCode) {
		this.maReasonCode = maReasonCode;
	}
	public Integer getBatchSequence() {
		return batchSequence;
	}
	public void setBatchSequence(Integer batchSequence) {
		this.batchSequence = batchSequence;
	}
	public String getUploadAllowed() {
		return uploadAllowed;
	}
	public void setUploadAllowed(String uploadAllowed) {
		this.uploadAllowed = uploadAllowed;
	}
	public int getMgtHeadersStatusNt() {
		return mgtHeadersStatusNt;
	}
	public void setMgtHeadersStatusNt(int mgtHeadersStatusNt) {
		this.mgtHeadersStatusNt = mgtHeadersStatusNt;
	}
	public int getMgtHeadersStatus() {
		return mgtHeadersStatus;
	}
	public void setMgtHeadersStatus(int mgtHeadersStatus) {
		this.mgtHeadersStatus = mgtHeadersStatus;
	}
	public String getLegalVehicleDesc() {
		return legalVehicleDesc;
	}
	public void setLegalVehicleDesc(String legalVehicleDesc) {
		this.legalVehicleDesc = legalVehicleDesc;
	}
	public String getUserDesc() {
		return userDesc;
	}
	public void setUserDesc(String userDesc) {
		this.userDesc = userDesc;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public int getCountOfUnauthorizedBalances() {
		return countOfUnauthorizedBalances;
	}
	public void setCountOfUnauthorizedBalances(int countOfUnauthorizedBalances) {
		this.countOfUnauthorizedBalances = countOfUnauthorizedBalances;
	}
	public int getCountOfBalancesByMaker() {
		return countOfBalancesByMaker;
	}
	public void setCountOfBalancesByMaker(int countOfBalancesByMaker) {
		this.countOfBalancesByMaker = countOfBalancesByMaker;
	}
	public int getCountOfAuthorizedBalances() {
		return countOfAuthorizedBalances;
	}
	public void setCountOfAuthorizedBalances(int countOfAuthorizedBalances) {
		this.countOfAuthorizedBalances = countOfAuthorizedBalances;
	}
	public int getCountUnAuthDetailsBySessionUser() {
		return countUnAuthDetailsBySessionUser;
	}
	public void setCountUnAuthDetailsBySessionUser(
			int countUnAuthDetailsBySessionUser) {
		this.countUnAuthDetailsBySessionUser = countUnAuthDetailsBySessionUser;
	}
	public int getCountUnauthorizedDetails() {
		return countUnauthorizedDetails;
	}
	public void setCountUnauthorizedDetails(int countUnauthorizedDetails) {
		this.countUnauthorizedDetails = countUnauthorizedDetails;
	}
	public int getTotalBalancesCount() {
		return totalBalancesCount;
	}
	public void setTotalBalancesCount(int totalBalancesCount) {
		this.totalBalancesCount = totalBalancesCount;
	}
	public List<MgtDetailsVb> getMgtDetails() {
		return mgtDetails;
	}
	public void setMgtDetails(List<MgtDetailsVb> mgtDetails) {
		this.mgtDetails = mgtDetails;
	}
	public boolean isWarningsProcessed() {
		return warningsProcessed;
	}
	public void setWarningsProcessed(boolean warningsProcessed) {
		this.warningsProcessed = warningsProcessed;
	}
	public boolean isAuthorizationEnable() {
		return authorizationEnable;
	}
	public void setAuthorizationEnable(boolean authorizationEnable) {
		this.authorizationEnable = authorizationEnable;
	}
	public Map<String, MgtBalancesVb> getMonthMap() {
		return monthMap;
	}
	public void setMonthMap(Map<String, MgtBalancesVb> monthMap) {
		this.monthMap = monthMap;
	}
	public Map<String, String> getMapCountByMaker() {
		return mapCountByMaker;
	}
	public void setMapCountByMaker(Map<String, String> mapCountByMaker) {
		this.mapCountByMaker = mapCountByMaker;
	}
	public Map<String, String> getMapCurrentYearMonth() {
		return mapCurrentYearMonth;
	}
	public void setMapCurrentYearMonth(Map<String, String> mapCurrentYearMonth) {
		this.mapCurrentYearMonth = mapCurrentYearMonth;
	}
	public Map<String, String> getMapUnauthorizedBalsByMonth() {
		return mapUnauthorizedBalsByMonth;
	}
	public void setMapUnauthorizedBalsByMonth(
			Map<String, String> mapUnauthorizedBalsByMonth) {
		this.mapUnauthorizedBalsByMonth = mapUnauthorizedBalsByMonth;
	}
	public List<String> getOffsetSequences() {
		return offsetSequences;
	}
	public void setOffsetSequences(List<String> offsetSequences) {
		this.offsetSequences = offsetSequences;
	}
	public List<MgtBalancesVb> getMgtBalances() {
		return mgtBalances;
	}
	public void setMgtBalances(List<MgtBalancesVb> mgtBalances) {
		this.mgtBalances = mgtBalances;
	}
	public int getTotalDetailsCount() {
		return totalDetailsCount;
	}
	public void setTotalDetailsCount(int totalDetailsCount) {
		this.totalDetailsCount = totalDetailsCount;
	}

}
