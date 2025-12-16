package com.vision.vb;

public class MrlToleranceVb extends CommonVb{
	
		private String	mrlAttribute = "";
		private int	balTypeNt =  0;
		private int	balType =  -1;
		private String	tolerance = "";
		private String	tolerancePercent = "";
		private int	mrlTolStatusNt =  0;
		private int	mrlTolStatus =  -1;
		private String	mrlAttributeDesc = "";
		
		public String getMrlAttribute() {
			return mrlAttribute;
		}
		public void setMrlAttribute(String mrlAttribute) {
			this.mrlAttribute = mrlAttribute;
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
		
		public int getMrlTolStatusNt() {
			return mrlTolStatusNt;
		}
		public void setMrlTolStatusNt(int mrlTolStatusNt) {
			this.mrlTolStatusNt = mrlTolStatusNt;
		}
		public int getMrlTolStatus() {
			return mrlTolStatus;
		}
		public void setMrlTolStatus(int mrlTolStatus) {
			this.mrlTolStatus = mrlTolStatus;
		}
		public String getTolerance() {
			return tolerance;
		}
		public void setTolerance(String tolerance) {
			this.tolerance = tolerance;
		}
		public String getTolerancePercent() {
			return tolerancePercent;
		}
		public void setTolerancePercent(String tolerancePercent) {
			this.tolerancePercent = tolerancePercent;
		}
		public String getMrlAttributeDesc() {
			return mrlAttributeDesc;
		}
		public void setMrlAttributeDesc(String mrlAttributeDesc) {
			this.mrlAttributeDesc = mrlAttributeDesc;
		}
}
