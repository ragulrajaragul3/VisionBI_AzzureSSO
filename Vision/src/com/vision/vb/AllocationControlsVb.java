package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class AllocationControlsVb extends CommonVb{
	private static final long serialVersionUID = 3941417689420448153L;
	private String year="";
	private String allocationSequence="";
	private String allocationDescription="";
	private int allocationTypeNt=0;
	private int allocationType=-1;
	private String startMonth="";
	private String endMonth="";	
	private int allocationFrequencyAt=0;
	private String allocationFrequency="-1";
	private String allocationPercentage="";
	private String recoveryOuc="";
	private String recoveryMrlLine="";
	private String recoveryProduct="";
	private String receiverMrlLine="";
	private String recoveryOucDesc="";
	private String recoveryMrlLineDesc="";
	private String recoveryProductDesc="";
	private String receiverMrlLineDesc="";
	private int balTypeNt=0;
	private int balType=-1;
	private String legalVehicle="";
	private String mgtReference="";
	private int allocationMethodAt=0;
	private String allocationMethod="-1";
	private String keyId="";
	private String allocationReference="";
	private int allocationControlStatusNt=1;
	private int allocationControlStatus=-1;
	private List<AllocationDataSetsVb> allocationDatSetList =  new ArrayList<AllocationDataSetsVb>(0);
	private List<AllocationOucsVb> allocationOucList = new ArrayList<AllocationOucsVb>(0);
	private List<AllocationProdcutsVb> allocationProdList = new ArrayList<AllocationProdcutsVb>(0);
	private List<AllocationLinesVb> allocationLineList = new ArrayList<AllocationLinesVb>(0);
	private List<AllocationSbusVb> allocationSbuList = new ArrayList<AllocationSbusVb>(0);
	
	private List<AllocationVarKeyOucsVb> allocationVarKeyOucList = new ArrayList<AllocationVarKeyOucsVb>(0);
	private List<AllocationVarKeyProductVb> allocationVarKeyProdList = new ArrayList<AllocationVarKeyProductVb>(0);
	private List<AllocationVariableKeysVb> allocationVarKeyLineList = new ArrayList<AllocationVariableKeysVb>(0);	
	private List<AllocationVarKeySbusVb> allocationVarKeySbuList = new ArrayList<AllocationVarKeySbusVb>(0);
	
	private List<AllocationFixedAmountsVb> allocationFixedAmountList = new ArrayList<AllocationFixedAmountsVb>(0);
	private List<AllocationFAChangeVb> allocationFAChangesList = new ArrayList<AllocationFAChangeVb>(0);
	
	private List<AllocationKeysVb> allocationKeyList = new ArrayList<AllocationKeysVb>(0);
	private List<AllocationKeyChangesVb> allocationKeyChangesList = new ArrayList<AllocationKeyChangesVb>(0);
	
	public int countOfUnauthorizedOuc=0;
	public int countOfUnauthorizedProd=0;
	public int countOfUnauthorizedLine=0;
	public int countOfBalancesByMaker=0;
	public int countOfUnauthorizedSbu = 0;
	public boolean warningsProcessed=false;	
	
	private int	recoveryVisionSbuAt =  0;
	private String	recoveryVisionSbu = "-1";
	private String	commDataSource ="";
	private String	commStartMonth ="";
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getAllocationSequence() {
		return allocationSequence;
	}
	public void setAllocationSequence(String allocationSequence) {
		this.allocationSequence = allocationSequence;
	}
	public String getAllocationDescription() {
		return allocationDescription;
	}
	public void setAllocationDescription(String allocationDescription) {
		this.allocationDescription = allocationDescription;
	}
	public int getAllocationTypeNt() {
		return allocationTypeNt;
	}
	public void setAllocationTypeNt(int allocationTypeNt) {
		this.allocationTypeNt = allocationTypeNt;
	}
	public int getAllocationType() {
		return allocationType;
	}
	public void setAllocationType(int allocationType) {
		this.allocationType = allocationType;
	}
	public String getStartMonth() {
		return startMonth;
	}
	public void setStartMonth(String startMonth) {
		this.startMonth = startMonth;
	}
	public String getEndMonth() {
		return endMonth;
	}
	public void setEndMonth(String endMonth) {
		this.endMonth = endMonth;
	}
	public int getAllocationFrequencyAt() {
		return allocationFrequencyAt;
	}
	public void setAllocationFrequencyAt(int allocationFrequencyAt) {
		this.allocationFrequencyAt = allocationFrequencyAt;
	}
	public String getAllocationFrequency() {
		return allocationFrequency;
	}
	public void setAllocationFrequency(String allocationFrequency) {
		this.allocationFrequency = allocationFrequency;
	}
	public String getAllocationPercentage() {
		return allocationPercentage;
	}
	public void setAllocationPercentage(String allocationPercentage) {
		this.allocationPercentage = allocationPercentage;
	}
	public String getRecoveryOuc() {
		return recoveryOuc;
	}
	public void setRecoveryOuc(String recoveryOuc) {
		this.recoveryOuc = recoveryOuc;
	}
	public String getRecoveryMrlLine() {
		return recoveryMrlLine;
	}
	public void setRecoveryMrlLine(String recoveryMrlLine) {
		this.recoveryMrlLine = recoveryMrlLine;
	}
	public String getRecoveryProduct() {
		return recoveryProduct;
	}
	public void setRecoveryProduct(String recoveryProduct) {
		this.recoveryProduct = recoveryProduct;
	}
	public String getReceiverMrlLine() {
		return receiverMrlLine;
	}
	public void setReceiverMrlLine(String receiverMrlLine) {
		this.receiverMrlLine = receiverMrlLine;
	}
	public String getRecoveryOucDesc() {
		return recoveryOucDesc;
	}
	public void setRecoveryOucDesc(String recoveryOucDesc) {
		this.recoveryOucDesc = recoveryOucDesc;
	}
	public String getRecoveryMrlLineDesc() {
		return recoveryMrlLineDesc;
	}
	public void setRecoveryMrlLineDesc(String recoveryMrlLineDesc) {
		this.recoveryMrlLineDesc = recoveryMrlLineDesc;
	}
	public String getRecoveryProductDesc() {
		return recoveryProductDesc;
	}
	public void setRecoveryProductDesc(String recoveryProductDesc) {
		this.recoveryProductDesc = recoveryProductDesc;
	}
	public String getReceiverMrlLineDesc() {
		return receiverMrlLineDesc;
	}
	public void setReceiverMrlLineDesc(String receiverMrlLineDesc) {
		this.receiverMrlLineDesc = receiverMrlLineDesc;
	}
	public int getBalTypeNt() {
		return balTypeNt;
	}
	public void setBalTypeNt(int balTypeNt) {
		this.balTypeNt = balTypeNt;
	}
	public int getBalType() {
		return balType;
	}
	public void setBalType(int balType) {
		this.balType = balType;
	}
	public String getLegalVehicle() {
		return legalVehicle;
	}
	public void setLegalVehicle(String legalVehicle) {
		this.legalVehicle = legalVehicle;
	}
	public String getMgtReference() {
		return mgtReference;
	}
	public void setMgtReference(String mgtReference) {
		this.mgtReference = mgtReference;
	}
	public int getAllocationMethodAt() {
		return allocationMethodAt;
	}
	public void setAllocationMethodAt(int allocationMethodAt) {
		this.allocationMethodAt = allocationMethodAt;
	}
	public String getAllocationMethod() {
		return allocationMethod;
	}
	public void setAllocationMethod(String allocationMethod) {
		this.allocationMethod = allocationMethod;
	}
	public String getKeyId() {
		return keyId;
	}
	public void setKeyId(String keyId) {
		this.keyId = keyId;
	}
	public String getAllocationReference() {
		return allocationReference;
	}
	public void setAllocationReference(String allocationReference) {
		this.allocationReference = allocationReference;
	}
	public int getAllocationControlStatusNt() {
		return allocationControlStatusNt;
	}
	public void setAllocationControlStatusNt(int allocationControlStatusNt) {
		this.allocationControlStatusNt = allocationControlStatusNt;
	}
	public int getAllocationControlStatus() {
		return allocationControlStatus;
	}
	public void setAllocationControlStatus(int allocationControlStatus) {
		this.allocationControlStatus = allocationControlStatus;
	}
	/*	public int getCountOfUnauthorizedOuc() {
		return countOfUnauthorizedOuc;
	}
	public void setCountOfUnauthorizedOuc(int countOfUnauthorizedOuc) {
		this.countOfUnauthorizedOuc = countOfUnauthorizedOuc;
	}
	public int getCountOfUnauthorizedProd() {
		return countOfUnauthorizedProd;
	}
	public void setCountOfUnauthorizedProd(int countOfUnauthorizedProd) {
		this.countOfUnauthorizedProd = countOfUnauthorizedProd;
	}
	public int getCountOfUnauthorizedLine() {
		return countOfUnauthorizedLine;
	}
	public void setCountOfUnauthorizedLine(int countOfUnauthorizedLine) {
		this.countOfUnauthorizedLine = countOfUnauthorizedLine;
	}
	public int getCountOfBalancesByMaker() {
		return countOfBalancesByMaker;
	}
	public void setCountOfBalancesByMaker(int countOfBalancesByMaker) {
		this.countOfBalancesByMaker = countOfBalancesByMaker;
	}
	public boolean isWarningsProcessed() {
		return warningsProcessed;
	}
	public void setWarningsProcessed(boolean warningsProcessed) {
		this.warningsProcessed = warningsProcessed;
	}
/*	public List<AllocationDataSetsVb> getAllocDatSetList() {
		return allocDatSetList;
	}
	public void setAllocDatSetList(List<AllocationDataSetsVb> allocDatSetList) {
		this.allocDatSetList = allocDatSetList;
	}
	public List<AllocationOucsVb> getAllocOucList() {
		return allocOucList;
	}
	public void setAllocOucList(List<AllocationOucsVb> allocOucList) {
		this.allocOucList = allocOucList;
	}
	public List<AllocationProdcutsVb> getAllocProdList() {
		return allocProdList;
	}
	public void setAllocProdList(List<AllocationProdcutsVb> allocProdList) {
		this.allocProdList = allocProdList;
	}
	public List<AllocationLinesVb> getAllocLinesList() {
		return allocLinesList;
	}
	public void setAllocLinesList(List<AllocationLinesVb> allocLinesList) {
		this.allocLinesList = allocLinesList;
	}*/
	public List<AllocationDataSetsVb> getAllocationDatSetList() {
		return allocationDatSetList;
	}
	public void setAllocationDatSetList(
			List<AllocationDataSetsVb> allocationDatSetList) {
		this.allocationDatSetList = allocationDatSetList;
	}
	public List<AllocationOucsVb> getAllocationOucList() {
		return allocationOucList;
	}
	public void setAllocationOucList(List<AllocationOucsVb> allocationOucList) {
		this.allocationOucList = allocationOucList;
	}
	public List<AllocationProdcutsVb> getAllocationProdList() {
		return allocationProdList;
	}
	public void setAllocationProdList(List<AllocationProdcutsVb> allocationProdList) {
		this.allocationProdList = allocationProdList;
	}
	public List<AllocationLinesVb> getAllocationLineList() {
		return allocationLineList;
	}
	public void setAllocationLineList(List<AllocationLinesVb> allocationLineList) {
		this.allocationLineList = allocationLineList;
	}
	public int getCountOfUnauthorizedOuc() {
		return countOfUnauthorizedOuc;
	}
	public void setCountOfUnauthorizedOuc(int countOfUnauthorizedOuc) {
		this.countOfUnauthorizedOuc = countOfUnauthorizedOuc;
	}
	public int getCountOfUnauthorizedProd() {
		return countOfUnauthorizedProd;
	}
	public void setCountOfUnauthorizedProd(int countOfUnauthorizedProd) {
		this.countOfUnauthorizedProd = countOfUnauthorizedProd;
	}
	public int getCountOfUnauthorizedLine() {
		return countOfUnauthorizedLine;
	}
	public void setCountOfUnauthorizedLine(int countOfUnauthorizedLine) {
		this.countOfUnauthorizedLine = countOfUnauthorizedLine;
	}
	public int getCountOfBalancesByMaker() {
		return countOfBalancesByMaker;
	}
	public void setCountOfBalancesByMaker(int countOfBalancesByMaker) {
		this.countOfBalancesByMaker = countOfBalancesByMaker;
	}
	public boolean isWarningsProcessed() {
		return warningsProcessed;
	}
	public void setWarningsProcessed(boolean warningsProcessed) {
		this.warningsProcessed = warningsProcessed;
	}	
	public boolean compare(AllocationControlsVb lObject) {
		if(lObject == null){return true;}
		if(this.getYear() != null && lObject.year !=null && this.year.trim().equalsIgnoreCase(lObject.year.trim()))
		if(this.getAllocationSequence() != null && lObject.allocationSequence !=null && this.allocationSequence.trim().equalsIgnoreCase(lObject.allocationSequence.trim()))			
		if(this.getAllocationDescription() != null && lObject.allocationDescription !=null && this.allocationDescription.trim().equalsIgnoreCase(lObject.allocationDescription.trim()))
		if(this.getAllocationType() == lObject.allocationType)
		if(this.getStartMonth() != null && lObject.startMonth !=null && this.startMonth.trim().equalsIgnoreCase(lObject.startMonth.trim()))			
		if(this.getEndMonth() != null && lObject.endMonth !=null && this.endMonth.trim().equalsIgnoreCase(lObject.endMonth.trim()))
		if(this.getAllocationFrequency() != null && lObject.allocationFrequency !=null && this.allocationFrequency.trim().equalsIgnoreCase(lObject.allocationFrequency.trim()))
		if(this.getAllocationPercentage()!= null && lObject.allocationPercentage !=  null && this.allocationPercentage.equals(lObject.allocationPercentage))
		if(this.getRecoveryOuc() != null && lObject.recoveryOuc !=null && this.recoveryOuc.trim().equalsIgnoreCase(lObject.recoveryOuc.trim()))
		if(this.getRecoveryProduct() != null && lObject.recoveryProduct !=null && this.recoveryProduct.trim().equalsIgnoreCase(lObject.recoveryProduct.trim()))
		if(this.getRecoveryMrlLine() != null && lObject.recoveryMrlLine !=null && this.recoveryMrlLine.trim().equalsIgnoreCase(lObject.recoveryMrlLine.trim()))
		if(this.getReceiverMrlLine() != null && lObject.receiverMrlLine !=null && this.receiverMrlLine.trim().equalsIgnoreCase(lObject.receiverMrlLine.trim()))
		if(this.getBalType() == lObject.balType)
		if(this.getLegalVehicle() != null && lObject.legalVehicle !=null && this.legalVehicle.trim().equalsIgnoreCase(lObject.legalVehicle.trim()))
		if(this.getMgtReference() != null && lObject.mgtReference !=null && this.mgtReference.trim().equalsIgnoreCase(lObject.mgtReference.trim()))		
		if(this.getAllocationMethod() != null && lObject.allocationMethod !=null && this.allocationMethod.trim().equalsIgnoreCase(lObject.allocationMethod.trim()))
		if(this.getAllocationReference() != null && lObject.allocationReference !=null && this.allocationReference.trim().equalsIgnoreCase(lObject.allocationReference.trim()))
		if(this.getRecoveryVisionSbu() != null && lObject.recoveryVisionSbu !=null && this.recoveryVisionSbu.trim().equalsIgnoreCase(lObject.recoveryVisionSbu.trim()))
		if(this.getKeyId() != null && lObject.keyId !=null && this.keyId.trim().equalsIgnoreCase(lObject.keyId.trim()))			
		if(this.getAllocationControlStatus() == lObject.allocationControlStatus)
			return true;
		
		return false;
	}
	public List<AllocationVarKeyOucsVb> getAllocationVarKeyOucList() {
		return allocationVarKeyOucList;
	}
	public void setAllocationVarKeyOucList(
			List<AllocationVarKeyOucsVb> allocationVarKeyOucList) {
		this.allocationVarKeyOucList = allocationVarKeyOucList;
	}
	public List<AllocationVarKeyProductVb> getAllocationVarKeyProdList() {
		return allocationVarKeyProdList;
	}
	public void setAllocationVarKeyProdList(
			List<AllocationVarKeyProductVb> allocationVarKeyProdList) {
		this.allocationVarKeyProdList = allocationVarKeyProdList;
	}
	public List<AllocationVariableKeysVb> getAllocationVarKeyLineList() {
		return allocationVarKeyLineList;
	}
	public void setAllocationVarKeyLineList(
			List<AllocationVariableKeysVb> allocationVarKeyLineList) {
		this.allocationVarKeyLineList = allocationVarKeyLineList;
	}
	public List<AllocationFixedAmountsVb> getAllocationFixedAmountList() {
		return allocationFixedAmountList;
	}
	public void setAllocationFixedAmountList(
			List<AllocationFixedAmountsVb> allocationFixedAmountList) {
		this.allocationFixedAmountList = allocationFixedAmountList;
	}
	public List<AllocationFAChangeVb> getAllocationFAChangesList() {
		return allocationFAChangesList;
	}
	public void setAllocationFAChangesList(
			List<AllocationFAChangeVb> allocationFAChangesList) {
		this.allocationFAChangesList = allocationFAChangesList;
	}
	public List<AllocationKeysVb> getAllocationKeyList() {
		return allocationKeyList;
	}
	public void setAllocationKeyList(List<AllocationKeysVb> allocationKeyList) {
		this.allocationKeyList = allocationKeyList;
	}
	public List<AllocationKeyChangesVb> getAllocationKeyChangesList() {
		return allocationKeyChangesList;
	}
	public void setAllocationKeyChangesList(
			List<AllocationKeyChangesVb> allocationKeyChangesList) {
		this.allocationKeyChangesList = allocationKeyChangesList;
	}
	public int getRecoveryVisionSbuAt() {
		return recoveryVisionSbuAt;
	}
	public void setRecoveryVisionSbuAt(int recoveryVisionSbuAt) {
		this.recoveryVisionSbuAt = recoveryVisionSbuAt;
	}
	public String getRecoveryVisionSbu() {
		return recoveryVisionSbu;
	}
	public void setRecoveryVisionSbu(String recoveryVisionSbu) {
		this.recoveryVisionSbu = recoveryVisionSbu;
	}
	public int getCountOfUnauthorizedSbu() {
		return countOfUnauthorizedSbu;
	}
	public void setCountOfUnauthorizedSbu(int countOfUnauthorizedSbu) {
		this.countOfUnauthorizedSbu = countOfUnauthorizedSbu;
	}
	public List<AllocationSbusVb> getAllocationSbuList() {
		return allocationSbuList;
	}
	public void setAllocationSbuList(List<AllocationSbusVb> allocationSbuList) {
		this.allocationSbuList = allocationSbuList;
	}
	public List<AllocationVarKeySbusVb> getAllocationVarKeySbuList() {
		return allocationVarKeySbuList;
	}
	public void setAllocationVarKeySbuList(
			List<AllocationVarKeySbusVb> allocationVarKeySbuList) {
		this.allocationVarKeySbuList = allocationVarKeySbuList;
	}
	public String getCommDataSource() {
		return commDataSource;
	}
	public void setCommDataSource(String commDataSource) {
		this.commDataSource = commDataSource;
	}
	public String getCommStartMonth() {
		return commStartMonth;
	}
	public void setCommStartMonth(String commStartMonth) {
		this.commStartMonth = commStartMonth;
	}
}
