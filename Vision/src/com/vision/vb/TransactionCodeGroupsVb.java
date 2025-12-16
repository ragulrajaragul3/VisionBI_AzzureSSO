package com.vision.vb;

public class TransactionCodeGroupsVb extends CommonVb{

		private static final long serialVersionUID = -722534342293076376L;
		private String country = "";
		private String leBook = "";
		private String transactionCodeGroup = "";
		private String transCodeGroupDesc = "";
		private String currency = "";
		private String fixedUnitCost = "";
		private String dynamicUnitCost = "";
		private String cost1 = "";
		private String cost2 = "";
		private int	transCodeGroupStatusNt = 1;
		private int transCodeGroupStatus = -1;
		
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
		public String getTransactionCodeGroup() {
			return transactionCodeGroup;
		}
		public void setTransactionCodeGroup(String transactionCodeGroup) {
			this.transactionCodeGroup = transactionCodeGroup;
		}
		public String getTransCodeGroupDesc() {
			return transCodeGroupDesc;
		}
		public void setTransCodeGroupDesc(String transCodeGroupDesc) {
			this.transCodeGroupDesc = transCodeGroupDesc;
		}
		public String getCurrency() {
			return currency;
		}
		public void setCurrency(String currency) {
			this.currency = currency;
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
		public int getTransCodeGroupStatusNt() {
			return transCodeGroupStatusNt;
		}
		public void setTransCodeGroupStatusNt(int transCodeGroupStatusNt) {
			this.transCodeGroupStatusNt = transCodeGroupStatusNt;
		}
		public int getTransCodeGroupStatus() {
			return transCodeGroupStatus;
		}
		public void setTransCodeGroupStatus(int transCodeGroupStatus) {
			this.transCodeGroupStatus = transCodeGroupStatus;
		}
}
