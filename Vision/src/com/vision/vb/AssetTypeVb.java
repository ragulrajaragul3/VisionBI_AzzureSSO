package com.vision.vb;

public class AssetTypeVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
		private String assettype = "";         
		private String description ="";         
		private String glEnrichId ="";
		private String glEnrichIdDescription ="";
		private int assetCategoryAt = 503;
		private String assetCategory ="-1";      
		private int assetStatusNt = 1;
		private int assetStatus =-1;
		private int assetCategoryFcyAt = 503;
		private String assetCategoryFcy ="-1";
		
		public String getGlEnrichIdDescription() {
			return glEnrichIdDescription;
		}
		public void setGlEnrichIdDescription(String glEnrichIdDescription) {
			this.glEnrichIdDescription = glEnrichIdDescription;
		}		
		public int getAssetCategoryFcyAt() {
			return assetCategoryFcyAt;
		}
		public void setAssetCategoryFcyAt(int assetCategoryFcyAt) {
			this.assetCategoryFcyAt = assetCategoryFcyAt;
		}
		public String getAssetCategoryFcy() {
			return assetCategoryFcy;
		}
		public void setAssetCategoryFcy(String assetCategoryFcy) {
			this.assetCategoryFcy = assetCategoryFcy;
		}
		public String getAssettype() {
			return assettype;
		}
		public void setAssettype(String assettype) {
			this.assettype = assettype;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public String getGlEnrichId() {
			return glEnrichId;
		}
		public void setGlEnrichId(String glEnrichId) {
			this.glEnrichId = glEnrichId;
		}
		public int getAssetCategoryAt() {
			return assetCategoryAt;
		}
		public void setAssetCategoryAt(int assetCategoryAt) {
			this.assetCategoryAt = assetCategoryAt;
		}
		public String getAssetCategory() {
			return assetCategory;
		}
		public void setAssetCategory(String assetCategory) {
			this.assetCategory = assetCategory;
		}
		public int getAssetStatusNt() {
			return assetStatusNt;
		}
		public void setAssetStatusNt(int assetStatusNt) {
			this.assetStatusNt = assetStatusNt;
		}
		public int getAssetStatus() {
			return assetStatus;
		}
		public void setAssetStatus(int assetStatus) {
			this.assetStatus = assetStatus;
		}
	
}
