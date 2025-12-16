package com.vision.vb;

public class ProductBusinessRemapsVb extends CommonVb{

		private static final long serialVersionUID = 6779727099667751419L;
		private String	glProduct = "";
		private String	businessGroup = "";
		private String	product = "";
		private int	prodBusmapStatusNt = 0;
		private int	prodBusmapStatus = -1;
		private String  glCodeDesc = "";
		private String  businessGroupDesc = "";
		private String  productDesc = "";
		
		public String getGlProduct() {
			return glProduct;
		}
		public void setGlProduct(String glProduct) {
			this.glProduct = glProduct;
		}
		public String getBusinessGroup() {
			return businessGroup;
		}
		public void setBusinessGroup(String businessGroup) {
			this.businessGroup = businessGroup;
		}
		public String getProduct() {
			return product;
		}
		public void setProduct(String product) {
			this.product = product;
		}
		public int getProdBusmapStatusNt() {
			return prodBusmapStatusNt;
		}
		public void setProdBusmapStatusNt(int prodBusmapStatusNt) {
			this.prodBusmapStatusNt = prodBusmapStatusNt;
		}
		public int getProdBusmapStatus() {
			return prodBusmapStatus;
		}
		public void setProdBusmapStatus(int prodBusmapStatus) {
			this.prodBusmapStatus = prodBusmapStatus;
		}
		public String getGlCodeDesc() {
			return glCodeDesc;
		}
		public void setGlCodeDesc(String strGlDesc) {
			this.glCodeDesc = strGlDesc;
		}
		public String getBusinessGroupDesc() {
			return businessGroupDesc;
		}
		public void setBusinessGroupDesc(String strBusinessGroupDesc) {
			this.businessGroupDesc = strBusinessGroupDesc;
		}
		public String getProductDesc() {
			return productDesc;
		}
		public void setProductDesc(String strProductDesc) {
			this.productDesc = strProductDesc;
		}
}
