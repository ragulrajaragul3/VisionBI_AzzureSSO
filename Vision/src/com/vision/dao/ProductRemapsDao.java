package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ProductRemapsVb;

public class ProductRemapsDao extends AbstractDao<ProductRemapsVb> {

	@Override
	protected RowMapper getMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProductRemapsVb productRemapsVb = new ProductRemapsVb();
				productRemapsVb.setGlProduct(rs.getString("GL_PRODUCT").trim());
				productRemapsVb.setOucProduct(rs.getString("OUC_PRODUCT").trim());
				productRemapsVb.setProduct(rs.getString("PRODUCT"));
				productRemapsVb.setProdRemapStatusNt(rs.getInt("PROD_REMAP_STATUS_NT"));
				productRemapsVb.setProdRemapStatus(rs.getInt("PROD_REMAP_STATUS"));
				productRemapsVb.setDbStatus(rs.getInt("PROD_REMAP_STATUS"));
				productRemapsVb.setMaker(rs.getLong("MAKER"));
				productRemapsVb.setVerifier(rs.getLong("VERIFIER"));
				productRemapsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				productRemapsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				productRemapsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				productRemapsVb.setDateCreation(rs.getString("DATE_CREATION"));
				productRemapsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				productRemapsVb.setGlCodeDesc(rs.getString("GLCodeDesc"));
				productRemapsVb.setOucProductDesc(rs.getString("OUCProductDesc"));
				productRemapsVb.setProductDesc(rs.getString("ProductDesc"));
				return productRemapsVb;
			}
		};
		return mapper;
	}

	public List<ProductRemapsVb> getQueryPopupResults(ProductRemapsVb dObj) {

		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.GL_PRODUCT,(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TAppr.GL_PRODUCT) AS GLCodeDesc, " 
				+ "TAppr.OUC_PRODUCT, (Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TAppr.OUC_PRODUCT) AS OUCProductDesc, TAppr.PRODUCT, " 
				+"(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TAppr.PRODUCT) AS ProductDesc, TAppr.PROD_REMAP_STATUS_NT," 
				+ "TAppr.PROD_REMAP_STATUS, TAppr.MAKER, TAppr.VERIFIER," 
				+ "TAppr.INTERNAL_STATUS, TAppr.RECORD_INDICATOR_NT," 
				+ "TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," 
				+ "Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" + " From PRODUCT_REMAPS TAppr  ");
		String strWhereNotExists = new String(" Not Exists (Select 'X' From PRODUCT_REMAPS_PEND TPend" 
				+ " Where TPend.GL_PRODUCT = TAppr.GL_PRODUCT And TPend.OUC_PRODUCT = TAppr.OUC_PRODUCT) ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.GL_PRODUCT,(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TPend.GL_PRODUCT) AS GLCodeDesc," 
				+ "TPend.OUC_PRODUCT, (Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TPend.OUC_PRODUCT) AS OUCProductDesc, TPend.PRODUCT, "
				+ "(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TPend.PRODUCT) AS ProductDesc, TPend.PROD_REMAP_STATUS_NT," 
				+ "TPend.PROD_REMAP_STATUS, TPend.MAKER, TPend.VERIFIER," 
				+ "TPend.INTERNAL_STATUS, TPend.RECORD_INDICATOR_NT," 
				+ "TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," 
				+ "Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" 
				+ " From PRODUCT_REMAPS_PEND TPend ");
		try {

			// check if the column [VARIABLE_STATUS] should be included in the
			// query
			if (dObj.getProdRemapStatus() != -1) {
				params.addElement(new Integer(dObj.getProdRemapStatus()));
				CommonUtils.addToQuery("TAppr.PROD_REMAP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROD_REMAP_STATUS = ?", strBufPending);
			}

			// check if the column [GL_PRODUCT] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlProduct())) {
				params.addElement("%" + dObj.getGlProduct()+ "%");
				CommonUtils.addToQuery("TAppr.GL_PRODUCT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_PRODUCT LIKE ?", strBufPending);
			}

			// check if the column [OUC_PRODUCT] should be included in the query
			if (ValidationUtil.isValid(dObj.getOucProduct())) {
				params.addElement("%" + dObj.getOucProduct() + "%");
				CommonUtils.addToQuery("TAppr.OUC_PRODUCT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_PRODUCT LIKE ?", strBufPending);
			}
			//check if the column [PRODUCT] should be included in the query
			if (ValidationUtil.isValid(dObj.getProduct())){
				params.addElement("%" + dObj.getProduct() + "%");
				CommonUtils.addToQuery("TAppr.PRODUCT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT LIKE ?", strBufPending);
			}

			// check if the column [RECORD_INDICATOR] should be included in the
			// query
			if (dObj.getRecordIndicator() != -1) {
				if (dObj.getRecordIndicator() > 3) {
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				} else {
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
			String orderBy = " Order By GL_PRODUCT, OUC_PRODUCT";
			return getQueryPopupResults(dObj, strBufPending, strBufApprove, strWhereNotExists, orderBy, params);

		} catch (Exception ex) {

			ex.printStackTrace();
			logger.error(((strBufApprove == null) ? "strBufApprove is Null" : strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending == null) ? "strBufPending is Null" : strBufPending.toString()));

			if (params != null)
				for (int i = 0; i < params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}

	public List<ProductRemapsVb> getQueryResults(ProductRemapsVb dObj, int intStatus) {

		List<ProductRemapsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.GL_PRODUCT,(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TAppr.GL_PRODUCT) AS GLCodeDesc," +
				"TAppr.OUC_PRODUCT, (Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TAppr.OUC_PRODUCT) AS OUCProductDesc, TAppr.PRODUCT, " +
				"(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TAppr.PRODUCT) AS ProductDesc, TAppr.PROD_REMAP_STATUS_NT," +
				"TAppr.PROD_REMAP_STATUS, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From PRODUCT_REMAPS TAppr " + 
				"Where TAppr.GL_PRODUCT = ? AND TAppr.OUC_PRODUCT = ?");
			String strQueryPend = new String("Select TPend.GL_PRODUCT,(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TPend.GL_PRODUCT) AS GLCodeDesc," +
				"TPend.OUC_PRODUCT, (Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TPend.OUC_PRODUCT) AS OUCProductDesc, TPend.PRODUCT, " +
				"(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TPend.PRODUCT) AS ProductDesc, TPend.PROD_REMAP_STATUS_NT," +
				"TPend.PROD_REMAP_STATUS, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From PRODUCT_REMAPS_PEND TPend " + 
				"Where TPend.GL_PRODUCT = ? AND TPend.OUC_PRODUCT = ?");
			
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getGlProduct());//[GL_PRODUCT]
		objParams[1] = new String(dObj.getOucProduct());//[OUC_PRODUCT]

		try {
			if (!dObj.isVerificationRequired()) {
				intStatus = 0;
			}
			if (intStatus == 0) {
				logger.info("Executing approved query");
				collTemp =
						getJdbcTemplate().query(strQueryAppr.toString(), objParams, getMapper());
			} else {
				logger.info("Executing pending query");
				collTemp =
						getJdbcTemplate().query(strQueryPend.toString(), objParams, getMapper());
			}
			return collTemp;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for (int i = 0; i < objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}

	@Override
	protected List<ProductRemapsVb> selectApprovedRecord(ProductRemapsVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<ProductRemapsVb> doSelectPendingRecord(ProductRemapsVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected int getStatus(ProductRemapsVb records) {
		return records.getProdRemapStatus();
	}

	@Override
	protected void setStatus(ProductRemapsVb vObject, int status) {
		vObject.setProdRemapStatus(status);
	}

	@Override
	protected int doInsertionAppr(ProductRemapsVb vObject) {
		String query = "Insert Into PRODUCT_REMAPS ( GL_PRODUCT, OUC_PRODUCT, PRODUCT, PROD_REMAP_STATUS_NT, "+
			"PROD_REMAP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS,"+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args =
			{ vObject.getGlProduct(), vObject.getOucProduct(), vObject.getProduct(), vObject.getProdRemapStatusNt(), vObject.getProdRemapStatus(), 
			vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doInsertionPend(ProductRemapsVb vObject) {
		String query = "Insert Into PRODUCT_REMAPS_PEND ( GL_PRODUCT, OUC_PRODUCT, PRODUCT, PROD_REMAP_STATUS_NT, "+
			"PROD_REMAP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS,"+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args =
			{ vObject.getGlProduct(), vObject.getOucProduct(), vObject.getProduct(), vObject.getProdRemapStatusNt(), vObject.getProdRemapStatus(), 
			vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doInsertionPendWithDc(ProductRemapsVb vObject) {
		String query = "Insert Into PRODUCT_REMAPS_PEND ( GL_PRODUCT, OUC_PRODUCT, PRODUCT, PROD_REMAP_STATUS_NT, "+
			"PROD_REMAP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS,"+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args =
				{ vObject.getGlProduct(), vObject.getOucProduct(), vObject.getProduct(), vObject.getProdRemapStatusNt(), vObject.getProdRemapStatus(), 
				vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
				vObject.getDateCreation()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doUpdateAppr(ProductRemapsVb vObject) {
		String query = "Update PRODUCT_REMAPS "+
		"Set PRODUCT = ?, PROD_REMAP_STATUS_NT = ?, PROD_REMAP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, "+
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
		"DATE_LAST_MODIFIED = GetDate() "+
		"Where GL_PRODUCT = ? AND OUC_PRODUCT = ?";
		Object[] args = { vObject.getProduct(), vObject.getProdRemapStatusNt(), vObject.getProdRemapStatus(), vObject.getRecordIndicatorNt(), 
			vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getGlProduct(), vObject.getOucProduct() };
		return getJdbcTemplate().update(query, args);	
	}

	@Override
	protected int doUpdatePend(ProductRemapsVb vObject) {
		String query = "Update PRODUCT_REMAPS_PEND "+
			"Set PRODUCT = ?, PROD_REMAP_STATUS_NT = ?, PROD_REMAP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, "+
			"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() "+
			"Where GL_PRODUCT = ? AND OUC_PRODUCT = ?";
		Object[] args = { vObject.getProduct(), vObject.getProdRemapStatusNt(), vObject.getProdRemapStatus(), vObject.getRecordIndicatorNt(), 
				vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getGlProduct(), vObject.getOucProduct() };
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doDeleteAppr(ProductRemapsVb vObject) {
		String query = "Delete From PRODUCT_REMAPS Where GL_PRODUCT = ? AND OUC_PRODUCT = ?";
		Object[] args = { vObject.getGlProduct(),vObject.getOucProduct()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int deletePendingRecord(ProductRemapsVb vObject) {
		String query = "Delete From PRODUCT_REMAPS_PEND Where GL_PRODUCT = ? AND OUC_PRODUCT = ?";
		Object[] args = { vObject.getGlProduct(),vObject.getOucProduct()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected String frameErrorMessage(ProductRemapsVb vObject, String strOperation) {
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + "GL_PRODUCT:" + vObject.getGlProduct();
			strErrMsg =  strErrMsg + ",OUC_PRODUCT:" + vObject.getOucProduct();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation.  Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation.  Bulk Rejection aborted !!";
		} catch (Exception ex) {
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}

	@Override
	protected String getAuditString(ProductRemapsVb vObject) {
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getGlProduct() != null && !vObject.getGlProduct().equalsIgnoreCase(""))
			strAudit.append(vObject.getGlProduct().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getOucProduct() != null && !vObject.getOucProduct().equalsIgnoreCase(""))
			strAudit.append(vObject.getOucProduct().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getProduct() != null && !vObject.getProduct().equalsIgnoreCase(""))
			strAudit.append(vObject.getProduct().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getProdRemapStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getProdRemapStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator() == -1)
		{ vObject.setRecordIndicator(0); }
		strAudit.append(vObject.getRecordIndicator());
		strAudit.append("!|#");
		strAudit.append(vObject.getMaker());
		strAudit.append("!|#");
		strAudit.append(vObject.getVerifier());
		strAudit.append("!|#");
		strAudit.append(vObject.getInternalStatus());
		strAudit.append("!|#");
		if(vObject.getDateLastModified() != null && !vObject.getDateLastModified().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateLastModified().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateCreation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		return strAudit.toString();
	}

	@Override
	protected void setServiceDefaults() {
		serviceName = "ProductRemaps";
		serviceDesc = CommonUtils.getResourceManger().getString("productRemaps");
		tableName = "PRODUCT_REMAPS";
		childTableName = "PRODUCT_REMAPS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}