package com.vision.vb;

public class TransactionCodesVb extends CommonVb{

		private static final long serialVersionUID = -1841792828051521503L;
		private String country = "";
		private String leBook = "";
		private int	sourceIdNt = 0;
		private String sourceId =  "-1";
		private String transactionCode = "";
		private String transCodeDescription = "";
		private String transactionCodeGroup =""; 
		private String transactionCodeGroupDesc = ""; 
		private int	transactionChannelAt =  0;
		private String transactionChannel = "";
		private String currency = "";
		private String includeCount = "";
		private String fixedUnitCost = "";
		private String dynamicUnitCost = "";
		private String cost1 = "";
		private String cost2 = "";
		private int tcAttribute1At = 0;
		private String tcAttribute1 = "";
		private int	tcAttribute2At = 0;
		private String tcAttribute2 = "";
		private int tcAttribute3At = 0;
		private String tcAttribute3 = "";
		private int transCodeStatusNt = 1;
		private int transCodeStatus = -1;
		private String groupFixedUnitCost = "";
		private String groupDynamicUnitCost = "";
		private String groupCost1 = "";
		private String groupCost2 = "";
		private TransactionCodeGroupsVb transactionCodeGroupsVb;
		
		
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
		public int getSourceIdNt() {
			return sourceIdNt;
		}
		public void setSourceIdNt(int sourceIdNt) {
			this.sourceIdNt = sourceIdNt;
		}
		public String getSourceId() {
			return sourceId;
		}
		public void setSourceId(String sourceId) {
			this.sourceId = sourceId;
		}
		public String getTransactionCode() {
			return transactionCode;
		}
		public void setTransactionCode(String transactionCode) {
			this.transactionCode = transactionCode;
		}
		public String getTransCodeDescription() {
			return transCodeDescription;
		}
		public void setTransCodeDescription(String transCodeDescription) {
			this.transCodeDescription = transCodeDescription;
		}
		public String getTransactionCodeGroup() {
			return transactionCodeGroup;
		}
		public void setTransactionCodeGroup(String transactionCodeGroup) {
			this.transactionCodeGroup = transactionCodeGroup;
		}
		public String getTransactionCodeGroupDesc() {
			return transactionCodeGroupDesc;
		}
		public void setTransactionCodeGroupDesc(String transactionCodeGroupDesc) {
			this.transactionCodeGroupDesc = transactionCodeGroupDesc;
		}
		public int getTransactionChannelAt() {
			return transactionChannelAt;
		}
		public void setTransactionChannelAt(int transactionChannelAt) {
			this.transactionChannelAt = transactionChannelAt;
		}
		public String getTransactionChannel() {
			return transactionChannel;
		}
		public void setTransactionChannel(String transactionChannel) {
			this.transactionChannel = transactionChannel;
		}
		public String getCurrency() {
			return currency;
		}
		public void setCurrency(String currency) {
			this.currency = currency;
		}
		public String getIncludeCount() {
			return includeCount;
		}
		public void setIncludeCount(String includeCount) {
			this.includeCount = includeCount;
		}
		public String getFixedUnitCost() {
			return fixedUnitCost;
		}
		public void setFixedUnitCost(String fixedUnitCost) {
			this.fixedUnitCost = fixedUnitCost;
		}
		public String getDynamicUnitCost() {
			return dynamicUnitCost;
		}
		public void setDynamicUnitCost(String dynamicUnitCost) {
			this.dynamicUnitCost = dynamicUnitCost;
		}
		public String getCost1() {
			return cost1;
		}
		public void setCost1(String cost1) {
			this.cost1 = cost1;
		}
		public String getCost2() {
			return cost2;
		}
		public void setCost2(String cost2) {
			this.cost2 = cost2;
		}
		public int getTcAttribute1At() {
			return tcAttribute1At;
		}
		public void setTcAttribute1At(int tcAttribute1At) {
			this.tcAttribute1At = tcAttribute1At;
		}
		public String getTcAttribute1() {
			return tcAttribute1;
		}
		public void setTcAttribute1(String tcAttribute1) {
			this.tcAttribute1 = tcAttribute1;
		}
		public int getTcAttribute2At() {
			return tcAttribute2At;
		}
		public void setTcAttribute2At(int tcAttribute2At) {
			this.tcAttribute2At = tcAttribute2At;
		}
		public String getTcAttribute2() {
			return tcAttribute2;
		}
		public void setTcAttribute2(String tcAttribute2) {
			this.tcAttribute2 = tcAttribute2;
		}
		public int getTcAttribute3At() {
			return tcAttribute3At;
		}
		public void setTcAttribute3At(int tcAttribute3At) {
			this.tcAttribute3At = tcAttribute3At;
		}
		public String getTcAttribute3() {
			return tcAttribute3;
		}
		public void setTcAttribute3(String tcAttribute3) {
			this.tcAttribute3 = tcAttribute3;
		}
		public int getTransCodeStatusNt() {
			return transCodeStatusNt;
		}
		public void setTransCodeStatusNt(int transCodeStatusNt) {
			this.transCodeStatusNt = transCodeStatusNt;
		}
		public int getTransCodeStatus() {
			return transCodeStatus;
		}
		public void setTransCodeStatus(int transCodeStatus) {
			this.transCodeStatus = transCodeStatus;
		}
		public String getGroupFixedUnitCost() {
			return groupFixedUnitCost;
		}
		public void setGroupFixedUnitCost(String groupFixedUnitCost) {
			this.groupFixedUnitCost = groupFixedUnitCost;
		}
		public String getGroupDynamicUnitCost() {
			return groupDynamicUnitCost;
		}
		public void setGroupDynamicUnitCost(String groupDynamicUnitCost) {
			this.groupDynamicUnitCost = groupDynamicUnitCost;
		}
		public String getGroupCost1() {
			return groupCost1;
		}
		public void setGroupCost1(String groupCost1) {
			this.groupCost1 = groupCost1;
		}
		public String getGroupCost2() {
			return groupCost2;
		}
		public void setGroupCost2(String groupCost2) {
			this.groupCost2 = groupCost2;
		}
		public TransactionCodeGroupsVb getTransactionCodeGroupsVb() {
			return transactionCodeGroupsVb;
		}
		public void setTransactionCodeGroupsVb(TransactionCodeGroupsVb transactionCodeGroupsVb) {
			this.transactionCodeGroupsVb = transactionCodeGroupsVb;
		}
}