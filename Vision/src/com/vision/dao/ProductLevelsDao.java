package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ProductLevelVb;
import com.vision.vb.ProductLevelsVb;

public class ProductLevelsDao extends AbstractDao<ProductLevelsVb>{
	private ProductLevel01Dao productLevel01Dao;
	private ProductLevel02Dao productLevel02Dao;
	private ProductLevel03Dao productLevel03Dao;
	private ProductLevel04Dao productLevel04Dao;	
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProductLevelVb level01Vb = new ProductLevelVb();
				level01Vb.setProductCurrentLevel(rs.getString("Product_Level_01"));
				level01Vb.setProductCurrentLevelDesc(rs.getString("PROD_ATTR_DESC"));
				level01Vb.setProductNextLevel(rs.getString("Product_Level_02"));
				return level01Vb;
			}
		};
		return mapper;
	}	
	public List<ProductLevelsVb> getQueryPopupResults(ProductLevelsVb dObj){
		ProductLevelVb level01Vb = dObj.getProductLevel01Vb();
		String level01PendCheck ="";
		Vector<Object> vect = new Vector<Object>();
		StringBuffer StrBufAppr = new StringBuffer("Select P1.Product_Level_01, P6.Product_Attr_Description PROD_ATTR_DESC, P1.Product_Level_02"+ 
				" from Product_Level_01 P1, Product_Level_02 P2 , Product_Attributes P6 " +
				" Where P1.Product_Level_02 = P2.Product_Level_02"+
				" and   P1.Product_Level_01 = P6.Product_Attribute"+
				" and   P6.Product_Attribute_Level = 1");
		StringBuffer StrBufPend = new StringBuffer("Select P1.Product_Level_01, P6.Product_Attr_Description PROD_ATTR_DESC, P1.Product_Level_02"+ 
				" from Product_Level_01_Pend P1, Product_Level_02_Pend P2,  Product_Attributes P6 " +
				" Where " +
				" P1.Product_Level_01 = P6.Product_Attribute" +
				" and   P6.Product_Attribute_Level = 1");

	    StringBuffer  productLevel01Pend1 = new StringBuffer("Select ISNULL(L1.Product_Level_01,P1.Product_Level_01) PRODUCT_LEVEL_01, P6.Product_Attr_Description PROD_ATTR_DESC, "
			         +"  ISNULL(L1.Product_Level_02,P1.Product_Level_02) PRODUCT_LEVEL_02  from (Select * from Product_Level_01");
	               
	    String  productLevel01PendAdd = (" ) P1 full outer join (Select * from Product_Level_01_pend ");
	    StringBuffer  productLevel01Pend2= new StringBuffer(" ) L1 on (p1.product_level_01 = l1.product_level_01), Product_Attributes P6 "     
			         + " Where  ISNULL(L1.Product_Level_01,P1.Product_Level_01) = P6.Product_Attribute and   P6.Product_Attribute_Level = 1");	
	    String orderBy=" Order By PRODUCT_LEVEL_01 ";
		try
		{
			logger.info("Forming Dynamic query ");

			if (ValidationUtil.isValid(level01Vb.getProductCurrentLevel())  && level01Vb.getRecordIndicator() != 2)
			{
				vect.addElement("%"+level01Vb.getProductCurrentLevel()+"%");
				StrBufAppr.append(" AND P1.PRODUCT_LEVEL_01 LIKE ?");
				StrBufPend.append(" AND P1.PRODUCT_LEVEL_01 LIKE ?");
				productLevel01Pend1.append(" where PRODUCT_LEVEL_01 LIKE ?");
				productLevel01Pend1.append(productLevel01PendAdd);
				productLevel01Pend1.append(" where PRODUCT_LEVEL_01 LIKE ?");
				productLevel01Pend1.append(productLevel01Pend2);
			}
			if (ValidationUtil.isValid(level01Vb.getProductCurrentLevel())  && level01Vb.getRecordIndicator() == 2)
			{
				vect.addElement("%"+level01Vb.getProductCurrentLevel()+"%");
				StrBufAppr.append(" AND P1.PRODUCT_LEVEL_01 LIKE ?");
				StrBufPend.append(" AND P1.PRODUCT_LEVEL_01 LIKE ?");
			}

			if (level01Vb.getProductLevelStatus() != -1 && "".equalsIgnoreCase(level01Vb.getProductCurrentLevel()))
			{
				vect.addElement(new Integer(level01Vb.getProductLevelStatus()));
				StrBufAppr.append(" AND P1.PRODUCT_LEVEL_STATUS = ?");
				StrBufPend.append(" AND P1.PRODUCT_LEVEL_STATUS= ?");
			}
			
			if (level01Vb.getRecordIndicator() != -1 && "".equalsIgnoreCase(level01Vb.getProductCurrentLevel()))
			{
				if (level01Vb.getRecordIndicator() > 3)
				{
					vect.addElement(new Integer(0));
					StrBufAppr.append(" AND P1.RECORD_INDICATOR > ?");
					StrBufPend.append(" AND P1.RECORD_INDICATOR > ?");
				}
				else
				{
					vect.addElement(new Integer(level01Vb.getRecordIndicator()));
					StrBufAppr.append(" AND P1.RECORD_INDICATOR = ?");
					StrBufPend.append(" AND P1.RECORD_INDICATOR = ?");
				}
			}
			if(level01Vb.isVerificationRequired() && !"".equalsIgnoreCase(level01Vb.getProductCurrentLevel()) && level01Vb.getRecordIndicator() != 2 )
			{
				level01PendCheck ="yes";
			}			
						
		}catch(Exception ex){
			ex.printStackTrace();
			if (vect != null)
				for(int i=0 ; i< vect.size(); i++)
					logger.error("objParams[" + i + "]" + vect.get(i).toString());
			return null;
		}
		if("".equalsIgnoreCase(level01PendCheck))
		{			
			if(dObj.isVerificationRequired()){
	        	return getQueryPopupResults(dObj,StrBufPend, StrBufAppr, null, orderBy, vect, getQueryPopupMapper());
			}else{
				 return getQueryPopupResults(dObj,new StringBuffer(), StrBufAppr, null, orderBy, vect, getQueryPopupMapper());
			}
		}else{
			vect.addAll(vect);
			dObj.setVerificationRequired(false);
			return getQueryPopupResults(dObj,new StringBuffer(), productLevel01Pend1, new String(), orderBy, vect, getQueryPopupMapper());
		}    
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(ProductLevelsVb vObject,int level) {
		try {
			if(level == 1)
				getProductLevel01Dao().deleteUplRecord(vObject.getProductLevel01Vb());
			if(level == 2)
				getProductLevel02Dao().deleteUplRecord(vObject.getProductLevel02Vb());
			if(level == 3)
				getProductLevel03Dao().deleteUplRecord(vObject.getProductLevel03Vb());
			if(level == 4)
				getProductLevel04Dao().deleteUplRecord(vObject.getProductLevel04Vb());
		}catch(Exception ex){
			//Do nothing
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(ProductLevelsVb vObject,int level) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			if(level == 1)
				retVal = getProductLevel01Dao().doInsertionUpl(vObject.getProductLevel01Vb());
			if(level == 2)
				retVal = getProductLevel02Dao().doInsertionUpl(vObject.getProductLevel02Vb());
			if(level == 3)
				retVal = getProductLevel03Dao().doInsertionUpl(vObject.getProductLevel03Vb());
			if(level == 4)
				retVal = getProductLevel04Dao().doInsertionUpl(vObject.getProductLevel04Vb());
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}	
	public ProductLevel01Dao getProductLevel01Dao() {
		return productLevel01Dao;
	}
	public void setProductLevel01Dao(ProductLevel01Dao productLevel01Dao) {
		this.productLevel01Dao = productLevel01Dao;
	}
	public ProductLevel02Dao getProductLevel02Dao() {
		return productLevel02Dao;
	}
	public void setProductLevel02Dao(ProductLevel02Dao productLevel02Dao) {
		this.productLevel02Dao = productLevel02Dao;
	}
	public ProductLevel03Dao getProductLevel03Dao() {
		return productLevel03Dao;
	}
	public void setProductLevel03Dao(ProductLevel03Dao productLevel03Dao) {
		this.productLevel03Dao = productLevel03Dao;
	}
	public ProductLevel04Dao getProductLevel04Dao() {
		return productLevel04Dao;
	}
	public void setProductLevel04Dao(ProductLevel04Dao productLevel04Dao) {
		this.productLevel04Dao = productLevel04Dao;
	}
}
