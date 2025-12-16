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
import com.vision.vb.ProductBusinessRemapsVb;

public class ProductBusinessRemapsDao extends AbstractDao<ProductBusinessRemapsVb> {

	@Override
	protected RowMapper getMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProductBusinessRemapsVb productBusRemapsVb = new ProductBusinessRemapsVb();
				productBusRemapsVb.setGlProduct(rs.getString("GL_PRODUCT"));
				productBusRemapsVb.setBusinessGroup(rs.getString("BUSINESS_GROUP"));
				productBusRemapsVb.setProduct(rs.getString("PRODUCT"));
				productBusRemapsVb.setProdBusmapStatusNt(rs.getInt("PROD_BUSMAP_STATUS_NT"));
				productBusRemapsVb.setProdBusmapStatus(rs.getInt("PROD_BUSMAP_STATUS"));
				productBusRemapsVb.setDbStatus(rs.getInt("PROD_BUSMAP_STATUS"));
				productBusRemapsVb.setMaker(rs.getLong("MAKER"));
				productBusRemapsVb.setVerifier(rs.getLong("VERIFIER"));
				productBusRemapsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				productBusRemapsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				productBusRemapsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				productBusRemapsVb.setDateCreation(rs.getString("DATE_CREATION"));
				productBusRemapsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				productBusRemapsVb.setGlCodeDesc(rs.getString("GLCodeDesc"));
				productBusRemapsVb.setBusinessGroupDesc(rs.getString("BusinessGroupDesc"));
				productBusRemapsVb.setProductDesc(rs.getString("ProductDesc"));
				return productBusRemapsVb;
			}
		};
		return mapper;
	}

	public List<ProductBusinessRemapsVb> getQueryPopupResults(ProductBusinessRemapsVb dObj) {

		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.GL_PRODUCT,(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TAppr.GL_PRODUCT) AS GLCodeDesc, " 
				+ "TAppr.BUSINESS_GROUP, (Select OUC_ATT_DESCRIPTION From OUC_ATTRIBUTES Where OUC_ATTRIBUTE = TAppr.BUSINESS_GROUP) AS BusinessGroupDesc, TAppr.PRODUCT, " 
				+"(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TAppr.PRODUCT) AS ProductDesc, TAppr.PROD_BUSMAP_STATUS_NT," 
				+ "TAppr.PROD_BUSMAP_STATUS, TAppr.MAKER, TAppr.VERIFIER," 
				+ "TAppr.INTERNAL_STATUS, TAppr.RECORD_INDICATOR_NT," 
				+ "TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," 
				+ "Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" + " From PRODUCT_BUSINESS_REMAPS TAppr  ");
		String strWhereNotExists = new String(" Not Exists (Select 'X' From PRODUCT_BUSINESS_REMAPS_PEND TPend" 
				+ " Where TPend.GL_PRODUCT = TAppr.GL_PRODUCT And TPend.BUSINESS_GROUP = TAppr.BUSINESS_GROUP) ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.GL_PRODUCT,(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TPend.GL_PRODUCT) AS GLCodeDesc," 
				+ "TPend.BUSINESS_GROUP, (Select OUC_ATT_DESCRIPTION From OUC_ATTRIBUTES Where OUC_ATTRIBUTE = TPend.BUSINESS_GROUP) AS BusinessGroupDesc, TPend.PRODUCT, "
				+ "(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TPend.PRODUCT) AS ProductDesc, TPend.PROD_BUSMAP_STATUS_NT," 
				+ "TPend.PROD_BUSMAP_STATUS, TPend.MAKER, TPend.VERIFIER," 
				+ "TPend.INTERNAL_STATUS, TPend.RECORD_INDICATOR_NT," 
				+ "TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," 
				+ "Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" 
				+ " From PRODUCT_BUSINESS_REMAPS_PEND TPend ");
		try {

			// check if the column [VARIABLE_STATUS] should be included in the
			// query
			if (dObj.getProdBusmapStatus() != -1) {
				params.addElement(new Integer(dObj.getProdBusmapStatus()));
				CommonUtils.addToQuery("TAppr.PROD_BUSMAP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROD_BUSMAP_STATUS = ?", strBufPending);
			}

			// check if the column [GL_PRODUCT] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlProduct())) {
				params.addElement("%" + dObj.getGlProduct()+ "%");
				CommonUtils.addToQuery("TAppr.GL_PRODUCT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_PRODUCT LIKE ?", strBufPending);
			}

			// check if the column [BUSINESS_GROUP] should be included in the query
			if (ValidationUtil.isValid(dObj.getBusinessGroup())) {
				params.addElement("%" + dObj.getBusinessGroup() + "%");
				CommonUtils.addToQuery("TAppr.BUSINESS_GROUP LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BUSINESS_GROUP LIKE ?", strBufPending);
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
			String orderBy = " Order By GL_PRODUCT, BUSINESS_GROUP";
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

	public List<ProductBusinessRemapsVb> getQueryResults(ProductBusinessRemapsVb dObj, int intStatus) {
		setServiceDefaults();
		List<ProductBusinessRemapsVb> collTemp = null;
		final int intKeyFieldsCount = 2;

		String strQueryAppr = new String("Select TAppr.GL_PRODUCT,(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TAppr.GL_PRODUCT) AS GLCodeDesc," +
				"TAppr.BUSINESS_GROUP, (Select OUC_ATT_DESCRIPTION From OUC_ATTRIBUTES Where OUC_ATTRIBUTE = TAppr.BUSINESS_GROUP) AS BusinessGroupDesc, TAppr.PRODUCT, " +
				"(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TAppr.PRODUCT) AS ProductDesc, TAppr.PROD_BUSMAP_STATUS_NT," +
				"TAppr.PROD_BUSMAP_STATUS, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From PRODUCT_BUSINESS_REMAPS TAppr " + 
				"Where TAppr.GL_PRODUCT = ? AND TAppr.BUSINESS_GROUP = ?");
			String strQueryPend = new String("Select TPend.GL_PRODUCT,(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TPend.GL_PRODUCT) AS GLCodeDesc," +
				"TPend.BUSINESS_GROUP, (Select OUC_ATT_DESCRIPTION From OUC_ATTRIBUTES Where OUC_ATTRIBUTE = TPend.BUSINESS_GROUP) AS BusinessGroupDesc, TPend.PRODUCT, " +
				"(Select PRODUCT_DESCRIPTION From PRODUCT_CODES Where PRODUCT = TPend.PRODUCT) AS ProductDesc, TPend.PROD_BUSMAP_STATUS_NT," +
				"TPend.PROD_BUSMAP_STATUS, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From PRODUCT_BUSINESS_REMAPS_PEND TPend " + 
				"Where TPend.GL_PRODUCT = ? AND TPend.BUSINESS_GROUP = ?");
			
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getGlProduct());//[GL_PRODUCT]
		objParams[1] = new String(dObj.getBusinessGroup());//[BUSINESS_GROUP]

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
	protected List<ProductBusinessRemapsVb> selectApprovedRecord(ProductBusinessRemapsVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<ProductBusinessRemapsVb> doSelectPendingRecord(ProductBusinessRemapsVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected int getStatus(ProductBusinessRemapsVb records) {
		return records.getProdBusmapStatus();
	}

	@Override
	protected void setStatus(ProductBusinessRemapsVb vObject, int status) {
		vObject.setProdBusmapStatus(status);
	}

	@Override
	protected int doInsertionAppr(ProductBusinessRemapsVb vObject) {
		String query = "Insert Into PRODUCT_BUSINESS_REMAPS ( GL_PRODUCT, BUSINESS_GROUP, PRODUCT, PROD_BUSMAP_STATUS_NT, "+
			"PROD_BUSMAP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS,"+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args =
			{ vObject.getGlProduct(), vObject.getBusinessGroup(), vObject.getProduct(), vObject.getProdBusmapStatusNt(), vObject.getProdBusmapStatus(), 
			vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doInsertionPend(ProductBusinessRemapsVb vObject) {
		String query = "Insert Into PRODUCT_BUSINESS_REMAPS_PEND ( GL_PRODUCT, BUSINESS_GROUP, PRODUCT, PROD_BUSMAP_STATUS_NT, "+
			"PROD_BUSMAP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS,"+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args =
			{ vObject.getGlProduct(), vObject.getBusinessGroup(), vObject.getProduct(), vObject.getProdBusmapStatusNt(), vObject.getProdBusmapStatus(), 
			vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doInsertionPendWithDc(ProductBusinessRemapsVb vObject) {
		String query = "Insert Into PRODUCT_BUSINESS_REMAPS_PEND ( GL_PRODUCT, BUSINESS_GROUP, PRODUCT, PROD_BUSMAP_STATUS_NT, "+
			"PROD_BUSMAP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS,"+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args =
				{ vObject.getGlProduct(), vObject.getBusinessGroup(), vObject.getProduct(), vObject.getProdBusmapStatusNt(), vObject.getProdBusmapStatus(), 
				vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
				vObject.getDateCreation()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doUpdateAppr(ProductBusinessRemapsVb vObject) {
		String query = "Update PRODUCT_BUSINESS_REMAPS "+
		"Set PRODUCT = ?, PROD_BUSMAP_STATUS_NT = ?, PROD_BUSMAP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, "+
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
		"DATE_LAST_MODIFIED = GetDate() "+
		"Where GL_PRODUCT = ? AND BUSINESS_GROUP = ?";
		Object[] args = { vObject.getProduct(), vObject.getProdBusmapStatusNt(), vObject.getProdBusmapStatus(), vObject.getRecordIndicatorNt(), 
			vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getGlProduct(), vObject.getBusinessGroup() };
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doUpdatePend(ProductBusinessRemapsVb vObject) {
		String query = "Update PRODUCT_BUSINESS_REMAPS_PEND "+
			"Set PRODUCT = ?, PROD_BUSMAP_STATUS_NT = ?, PROD_BUSMAP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, "+
			"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() "+
			"Where GL_PRODUCT = ? AND BUSINESS_GROUP = ?";
		Object[] args = { vObject.getProduct(), vObject.getProdBusmapStatusNt(), vObject.getProdBusmapStatus(), vObject.getRecordIndicatorNt(), 
				vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getGlProduct(), vObject.getBusinessGroup() };
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doDeleteAppr(ProductBusinessRemapsVb vObject) {
		String query = "Delete From PRODUCT_BUSINESS_REMAPS Where GL_PRODUCT = ? AND BUSINESS_GROUP = ?";
		Object[] args = { vObject.getGlProduct(),vObject.getBusinessGroup()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int deletePendingRecord(ProductBusinessRemapsVb vObject) {
		String query = "Delete From PRODUCT_BUSINESS_REMAPS_PEND Where GL_PRODUCT = ? AND BUSINESS_GROUP = ?";
		Object[] args = { vObject.getGlProduct(),vObject.getBusinessGroup()};
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected String frameErrorMessage(ProductBusinessRemapsVb vObject, String strOperation) {
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + "GL_PRODUCT:" + vObject.getGlProduct();
			strErrMsg =  strErrMsg + ",BUSINESS_GROUP:" + vObject.getBusinessGroup();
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
	protected String getAuditString(ProductBusinessRemapsVb vObject) {
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getGlProduct() != null && !vObject.getGlProduct().equalsIgnoreCase(""))
			strAudit.append(vObject.getGlProduct().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getBusinessGroup() != null && !vObject.getBusinessGroup().equalsIgnoreCase(""))
			strAudit.append(vObject.getBusinessGroup().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getProduct() != null && !vObject.getProduct().equalsIgnoreCase(""))
			strAudit.append(vObject.getProduct().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getProdBusmapStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getProdBusmapStatus());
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
		serviceName = "ProductBusinessRemaps";
		serviceDesc =CommonUtils.getResourceManger().getString("ProductBusRemaps");
		tableName = "PRODUCT_BUSINESS_REMAPS";
		childTableName = "PRODUCT_BUSINESS_REMAPS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}