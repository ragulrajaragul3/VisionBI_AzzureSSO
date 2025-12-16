package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountsVb;
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationDataSetsVb;
import com.vision.vb.AllocationFAChangeVb;
import com.vision.vb.AllocationFixedAmountsVb;
import com.vision.vb.AllocationKeyChangesVb;
import com.vision.vb.AllocationKeyIdsVb;
import com.vision.vb.AllocationKeysVb;
import com.vision.vb.AllocationLinesVb;
import com.vision.vb.AllocationOucsVb;
import com.vision.vb.AllocationProdcutsVb;
import com.vision.vb.AllocationSbusVb;
import com.vision.vb.AllocationUnitCostChangesVb;
import com.vision.vb.AllocationUnitCostsVb;
import com.vision.vb.AllocationVarKeyOucsVb;
import com.vision.vb.AllocationVarKeyProductVb;
import com.vision.vb.AllocationVarKeySbusVb;
import com.vision.vb.AllocationVariableKeysVb;

public class AllocationControlsDao extends AbstractDao<AllocationControlsVb> {
	private AllocationOucsDao allocationOucsDao;
	private AllocationProductsDao allocationProductsDao;
	private AllocationLinesDao allocationLinesDao;
	private AllocationDataSetsDao allocationDataSetsDao;
	private AllocationVariableKeysDao allocationVariableKeysDao;
	private AllocationVarKeyOucsDao allocationVarKeyOucsDao;
	private AllocationVarKeyProdDao allocationVarKeyProdDao;
	private AllocationFixedAmountsDao allocationFixedAmountsDao;
	private AllocationFaChangesDao allocationFaChangesDao;
	private AllocationUnitCostsDao allocationUnitCostsDao;
	private AllocationUcChangesDao allocationUcChangesDao;
	private AllocationKeysDao allocationKeysDao;
	private AllocationKeyChangesDao allocationKeyChangesDao;
	private AllocationKeyIdsDao allocationKeyIdsDao;
	private AllocationSbusDao allocationSbusDao;
	private AllocationVarKeySbusDao allocationVarKeySbusDao; 
	
	public AllocationUnitCostsDao getAllocationUnitCostsDao() {
		return allocationUnitCostsDao;
	}
	public void setAllocationUnitCostsDao(
			AllocationUnitCostsDao allocationUnitCostsDao) {
		this.allocationUnitCostsDao = allocationUnitCostsDao;
	}
	public AllocationUcChangesDao getAllocationUcChangesDao() {
		return allocationUcChangesDao;
	}
	public void setAllocationUcChangesDao(
			AllocationUcChangesDao allocationUcChangesDao) {
		this.allocationUcChangesDao = allocationUcChangesDao;
	}
	public AllocationVariableKeysDao getAllocationVariableKeysDao() {
		return allocationVariableKeysDao;
	}
	public void setAllocationVariableKeysDao(
			AllocationVariableKeysDao allocationVariableKeysDao) {
		this.allocationVariableKeysDao = allocationVariableKeysDao;
	}
	public AllocationVarKeyOucsDao getAllocationVarKeyOucsDao() {
		return allocationVarKeyOucsDao;
	}
	public void setAllocationVarKeyOucsDao(
			AllocationVarKeyOucsDao allocationVarKeyOucsDao) {
		this.allocationVarKeyOucsDao = allocationVarKeyOucsDao;
	}
	public AllocationVarKeyProdDao getAllocationVarKeyProdDao() {
		return allocationVarKeyProdDao;
	}
	public void setAllocationVarKeyProdDao(
			AllocationVarKeyProdDao allocationVarKeyProdDao) {
		this.allocationVarKeyProdDao = allocationVarKeyProdDao;
	}
	public AllocationOucsDao getAllocationOucsDao() {
		return allocationOucsDao;
	}
	public void setAllocationOucsDao(AllocationOucsDao allocationOucsDao) {
		this.allocationOucsDao = allocationOucsDao;
	}
	public AllocationProductsDao getAllocationProductsDao() {
		return allocationProductsDao;
	}
	public void setAllocationProductsDao(AllocationProductsDao allocationProductsDao) {
		this.allocationProductsDao = allocationProductsDao;
	}
	public AllocationLinesDao getAllocationLinesDao() {
		return allocationLinesDao;
	}
	public void setAllocationLinesDao(AllocationLinesDao allocationLinesDao) {
		this.allocationLinesDao = allocationLinesDao;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
				allocationControlsVb.setYear(rs.getString("YEAR"));
				allocationControlsVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationControlsVb.setAllocationDescription(rs.getString("ALLOCATION_DESCRIPTION"));
				allocationControlsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				return allocationControlsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
				allocationControlsVb.setYear(rs.getString("YEAR"));
				allocationControlsVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationControlsVb.setAllocationDescription(rs.getString("ALLOCATION_DESCRIPTION"));
				allocationControlsVb.setAllocationTypeNt(rs.getInt("ALLOCATION_TYPE_NT"));
				allocationControlsVb.setAllocationType(rs.getInt("ALLOCATION_TYPE"));
				if(rs.getString("START_MONTH") !=null )
					allocationControlsVb.setStartMonth(rs.getString("START_MONTH"));
				else
					allocationControlsVb.setStartMonth("");
				if(rs.getString("END_MONTH") != null)
					allocationControlsVb.setEndMonth(rs.getString("END_MONTH"));
				else
					allocationControlsVb.setEndMonth("");
				allocationControlsVb.setAllocationFrequencyAt(rs.getInt("ALLOCATION_FREQUENCY_AT"));
				allocationControlsVb.setAllocationFrequency(rs.getString("ALLOCATION_FREQUENCY"));
				allocationControlsVb.setAllocationPercentage(rs.getString("ALLOCATION_PERCENTAGE"));
				if(rs.getString("RECOVERY_OUC") != null)
					allocationControlsVb.setRecoveryOuc(rs.getString("RECOVERY_OUC"));
				else
					allocationControlsVb.setRecoveryOuc("");
				if(rs.getString("RECOVERY_MRL_LINE") != null)
					allocationControlsVb.setRecoveryMrlLine(rs.getString("RECOVERY_MRL_LINE"));
				else
					allocationControlsVb.setRecoveryMrlLine("");
				if(rs.getString("RECOVERY_PRODUCT") != null)
					allocationControlsVb.setRecoveryProduct(rs.getString("RECOVERY_PRODUCT"));
				else
					allocationControlsVb.setRecoveryProduct("");
				if(rs.getString("RECEIVER_MRL_LINE") != null)
					allocationControlsVb.setReceiverMrlLine(rs.getString("RECEIVER_MRL_LINE"));
				else
					allocationControlsVb.setReceiverMrlLine("");
				allocationControlsVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				allocationControlsVb.setBalType(rs.getInt("BAL_TYPE"));
				if(rs.getString("LEGAL_VEHICLE")!=null)
					allocationControlsVb.setLegalVehicle(rs.getString("LEGAL_VEHICLE"));
				else
					allocationControlsVb.setLegalVehicle("");
				allocationControlsVb.setMgtReference(rs.getString("MGT_REFERENCE"));
				allocationControlsVb.setAllocationMethodAt(rs.getInt("ALLOCATION_METHOD_AT"));
				allocationControlsVb.setAllocationMethod(rs.getString("ALLOCATION_METHOD"));
				allocationControlsVb.setRecoveryVisionSbuAt(rs.getInt("RECOVERY_SBU_AT"));
				allocationControlsVb.setRecoveryVisionSbu(rs.getString("RECOVERY_SBU"));
				if(rs.getString("KEY_ID")!=null)
					allocationControlsVb.setKeyId(rs.getString("KEY_ID"));
				else
					allocationControlsVb.setKeyId("");
				if(rs.getString("ALLOCATION_REFERENCE")!=null)
					allocationControlsVb.setAllocationReference(rs.getString("ALLOCATION_REFERENCE"));
				else
					allocationControlsVb.setAllocationReference("");
				allocationControlsVb.setAllocationControlStatusNt(rs.getInt("ALLOCATION_STATUS_NT"));
				allocationControlsVb.setAllocationControlStatus(rs.getInt("ALLOCATION_STATUS"));
				allocationControlsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationControlsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationControlsVb.setMaker(rs.getInt("MAKER"));
				allocationControlsVb.setVerifier(rs.getInt("VERIFIER"));
				allocationControlsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationControlsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationControlsVb.setDateCreation(rs.getString("DATE_CREATION"));
				allocationControlsVb.setRecoveryOucDesc(rs.getString("RECOVERY_OUC_DESC"));
				allocationControlsVb.setRecoveryMrlLineDesc(rs.getString("RECOVERY_MRL_LINE_DESC"));
				allocationControlsVb.setRecoveryProductDesc(rs.getString("RECOVERY_PRODUCT_DESC"));
				allocationControlsVb.setReceiverMrlLineDesc(rs.getString("RECEIVER_MRL_LINE_DESC"));
				return allocationControlsVb;
			}
		};
		return mapper;
	}
	public List<AllocationControlsVb> getQueryPopupResults(AllocationControlsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.YEAR, TAppr.ALLOCATION_SEQUENCE, " + 
			" TAppr.ALLOCATION_DESCRIPTION, TAppr.RECORD_INDICATOR" + 
			" From ALLOCATION_CONTROLS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_CONTROLS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.YEAR, TPend.ALLOCATION_SEQUENCE, " + 
			" TPend.ALLOCATION_DESCRIPTION, TPend.RECORD_INDICATOR" + 
			" From ALLOCATION_CONTROLS_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAllocationSequence()))
			{
				params.addElement(dObj.getAllocationSequence());
				CommonUtils.addToQuery("TAppr.ALLOCATION_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOCATION_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAllocationDescription()))
			{
				params.addElement("%" + dObj.getAllocationDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ALLOCATION_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALLOCATION_DESCRIPTION) like ?", strBufPending);
			}
			if (dObj.getAllocationType()!=-1)
			{
				params.addElement(dObj.getAllocationType());
				CommonUtils.addToQuery("TAppr.ALLOCATION_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOCATION_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStartMonth()) && !"-1".equalsIgnoreCase(dObj.getStartMonth()))
			{
				params.addElement(dObj.getStartMonth());
				CommonUtils.addToQuery("TAppr.START_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.START_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEndMonth()) && !"-1".equalsIgnoreCase(dObj.getEndMonth()))
			{
				params.addElement(dObj.getEndMonth());
				CommonUtils.addToQuery("TAppr.END_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.END_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAllocationFrequency()) && !"-1".equalsIgnoreCase(dObj.getAllocationFrequency()))
			{
				params.addElement("%" + dObj.getAllocationFrequency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ALLOCATION_FREQUENCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALLOCATION_FREQUENCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAllocationPercentage()))
			{
				params.addElement(dObj.getAllocationPercentage());
				CommonUtils.addToQuery("TAppr.ALLOCATION_PERCENTAGE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOCATION_PERCENTAGE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRecoveryOuc()))
			{
				params.addElement("%" + dObj.getRecoveryOuc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.RECOVERY_OUC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RECOVERY_OUC) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRecoveryMrlLine()))
			{
				params.addElement("%" + dObj.getRecoveryMrlLine().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.RECOVERY_MRL_LINE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RECOVERY_MRL_LINE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRecoveryProduct()))
			{
				params.addElement("%" + dObj.getRecoveryProduct().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.RECOVERY_PRODUCT) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RECOVERY_PRODUCT) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReceiverMrlLine()))
			{
				params.addElement("%" + dObj.getReceiverMrlLine().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.RECEIVER_MRL_LINE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RECEIVER_MRL_LINE) like ?", strBufPending);
			}
			if (dObj.getBalType()!=-1)
			{
				params.addElement(dObj.getBalType());
				CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLegalVehicle()))
			{
				params.addElement("%" + dObj.getLegalVehicle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LEGAL_VEHICLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEGAL_VEHICLE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMgtReference()))
			{
				params.addElement("%" + dObj.getMgtReference().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MGT_REFERENCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MGT_REFERENCE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAllocationMethod()) && !"-1".equalsIgnoreCase(dObj.getAllocationMethod()))
			{
				params.addElement("%" + dObj.getAllocationMethod().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ALLOCATION_METHOD) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALLOCATION_METHOD) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRecoveryVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getRecoveryVisionSbu()))
			{
				params.addElement("%" + dObj.getRecoveryVisionSbu().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.RECOVERY_SBU) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RECOVERY_SBU) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getKeyId()))
			{
				params.addElement(dObj.getKeyId());
				CommonUtils.addToQuery("TAppr.KEY_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.KEY_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAllocationReference()))
			{
				params.addElement("%" + dObj.getAllocationReference().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ALLOCATION_REFERENCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALLOCATION_REFERENCE) like ?", strBufPending);
			}
			if (dObj.getAllocationControlStatus() != -1)
			{
				params.addElement(new Integer(dObj.getAllocationControlStatus()));
				CommonUtils.addToQuery("TAppr.ALLOCATION_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOCATION_STATUS = ?", strBufPending);
			}
			//check if the column [RECORD_INDICATOR] should be included in the query
			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}else{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}

		String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, ALLOCATION_DESCRIPTION, RECORD_INDICATOR";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<AllocationControlsVb> getQueryResults(AllocationControlsVb dObj, int intStatus){
		setServiceDefaults();
		List<AllocationControlsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		String strQueryAppr = new String("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.ALLOCATION_DESCRIPTION," +
				"TAppr.ALLOCATION_TYPE_NT, TAppr.ALLOCATION_TYPE," +
				"TAppr.START_MONTH, TAppr.END_MONTH, TAppr.ALLOCATION_FREQUENCY_AT," +
				"TAppr.ALLOCATION_FREQUENCY, TAppr.ALLOCATION_PERCENTAGE," +
				"TAppr.RECOVERY_OUC, (select ouc_description from ouc_codes ou where ou.vision_ouc = TAppr.RECOVERY_OUC) as RECOVERY_OUC_DESC," +
				"TAppr.RECOVERY_MRL_LINE, (select mrl_description from mrl_lines ml where ml.mrl_line  = TAppr.RECOVERY_MRL_LINE) as RECOVERY_MRL_LINE_DESC," +
				"TAppr.RECOVERY_PRODUCT, (select product_description from product_codes pc where pc.product = TAppr.RECOVERY_PRODUCT) RECOVERY_PRODUCT_DESC," +
				"TAppr.RECEIVER_MRL_LINE, (select mrl_description from mrl_lines ml where ml.mrl_line  = TAppr.RECEIVER_MRL_LINE) as RECEIVER_MRL_LINE_DESC," +
				"TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE," +
				"TAppr.LEGAL_VEHICLE, TAppr.MGT_REFERENCE, TAppr.ALLOCATION_METHOD_AT," +
				"TAppr.ALLOCATION_METHOD, TAppr.KEY_ID, TAppr.ALLOCATION_REFERENCE," +
				"TAppr.RECOVERY_SBU_AT, TAppr.RECOVERY_SBU,"+
				"TAppr.ALLOCATION_STATUS_NT, TAppr.ALLOCATION_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_CONTROLS TAppr " + 
				"Where TAppr.YEAR = ? AND TAppr.ALLOCATION_SEQUENCE = ?");

			String strQueryPend = new String("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.ALLOCATION_DESCRIPTION," +
				"TPend.ALLOCATION_TYPE_NT, TPend.ALLOCATION_TYPE," +
				"TPend.START_MONTH, TPend.END_MONTH, TPend.ALLOCATION_FREQUENCY_AT," +
				"TPend.ALLOCATION_FREQUENCY, TPend.ALLOCATION_PERCENTAGE," +
				"TPend.RECOVERY_OUC, (select ouc_description from ouc_codes ou where ou.vision_ouc = TPend.RECOVERY_OUC) as RECOVERY_OUC_DESC, " +
				"TPend.RECOVERY_MRL_LINE,(select mrl_description from mrl_lines ml where ml.mrl_line  = TPend.RECOVERY_MRL_LINE) as RECOVERY_MRL_LINE_DESC," +
				"TPend.RECOVERY_PRODUCT,(select product_description from product_codes pc where pc.product = TPend.RECOVERY_PRODUCT) RECOVERY_PRODUCT_DESC," +
				"TPend.RECEIVER_MRL_LINE, (select mrl_description from mrl_lines ml where ml.mrl_line  = TPend.RECEIVER_MRL_LINE) as RECEIVER_MRL_LINE_DESC," +
				"TPend.BAL_TYPE_NT, TPend.BAL_TYPE," +
				"TPend.LEGAL_VEHICLE, TPend.MGT_REFERENCE, TPend.ALLOCATION_METHOD_AT," +
				"TPend.ALLOCATION_METHOD, TPend.KEY_ID, TPend.ALLOCATION_REFERENCE," +
				"TPend.RECOVERY_SBU_AT, TPend.RECOVERY_SBU,"+
				"TPend.ALLOCATION_STATUS_NT, TPend.ALLOCATION_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_CONTROLS_PEND TPend " + 
			"Where TPend.YEAR = ? AND TPend.ALLOCATION_SEQUENCE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}	
	public List<AllocationControlsVb> getQueryResultsForReview(AllocationControlsVb dObj, int intStatus){
		setServiceDefaults();
		List<AllocationControlsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		String strQueryAppr = new String("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.ALLOCATION_DESCRIPTION," +
				"TAppr.ALLOCATION_TYPE_NT, TAppr.ALLOCATION_TYPE," +
				"TAppr.START_MONTH, TAppr.END_MONTH, TAppr.ALLOCATION_FREQUENCY_AT," +
				"TAppr.ALLOCATION_FREQUENCY, TAppr.ALLOCATION_PERCENTAGE," +
				"TAppr.RECOVERY_OUC, (select ouc_description from ouc_codes ou where ou.vision_ouc = TAppr.RECOVERY_OUC) as RECOVERY_OUC_DESC," +
				"TAppr.RECOVERY_MRL_LINE, (select mrl_description from mrl_lines ml where ml.mrl_line  = TAppr.RECOVERY_MRL_LINE) as RECOVERY_MRL_LINE_DESC," +
				"TAppr.RECOVERY_PRODUCT, (select product_description from product_codes pc where pc.product = TAppr.RECOVERY_PRODUCT) RECOVERY_PRODUCT_DESC," +
				"TAppr.RECEIVER_MRL_LINE, (select mrl_description from mrl_lines ml where ml.mrl_line  = TAppr.RECEIVER_MRL_LINE) as RECEIVER_MRL_LINE_DESC," +
				"TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE," +
				"TAppr.LEGAL_VEHICLE, TAppr.MGT_REFERENCE, TAppr.ALLOCATION_METHOD_AT," +
				"TAppr.ALLOCATION_METHOD, TAppr.KEY_ID, TAppr.ALLOCATION_REFERENCE," +
				"TAppr.RECOVERY_SBU_AT, TAppr.RECOVERY_SBU,"+
				"TAppr.ALLOCATION_STATUS_NT, TAppr.ALLOCATION_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_CONTROLS TAppr " + 
				"Where TAppr.YEAR = ? AND TAppr.ALLOCATION_SEQUENCE = ?");


			String strQueryPend = new String("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.ALLOCATION_DESCRIPTION," +
				"TPend.ALLOCATION_TYPE_NT, TPend.ALLOCATION_TYPE," +
				"TPend.START_MONTH, TPend.END_MONTH, TPend.ALLOCATION_FREQUENCY_AT," +
				"TPend.ALLOCATION_FREQUENCY, TPend.ALLOCATION_PERCENTAGE," +
				"TPend.RECOVERY_OUC, (select ouc_description from ouc_codes ou where ou.vision_ouc = TPend.RECOVERY_OUC) as RECOVERY_OUC_DESC, " +
				"TPend.RECOVERY_MRL_LINE,(select mrl_description from mrl_lines ml where ml.mrl_line  = TPend.RECOVERY_MRL_LINE) as RECOVERY_MRL_LINE_DESC," +
				"TPend.RECOVERY_PRODUCT,(select product_description from product_codes pc where pc.product = TPend.RECOVERY_PRODUCT) RECOVERY_PRODUCT_DESC," +
				"TPend.RECEIVER_MRL_LINE, (select mrl_description from mrl_lines ml where ml.mrl_line  = TPend.RECEIVER_MRL_LINE) as RECEIVER_MRL_LINE_DESC," +
				"TPend.BAL_TYPE_NT, TPend.BAL_TYPE," +
				"TPend.LEGAL_VEHICLE, TPend.MGT_REFERENCE, TPend.ALLOCATION_METHOD_AT," +
				"TPend.ALLOCATION_METHOD, TPend.KEY_ID, TPend.ALLOCATION_REFERENCE," +
				"TPend.RECOVERY_SBU_AT, TPend.RECOVERY_SBU,"+
				"TPend.ALLOCATION_STATUS_NT, TPend.ALLOCATION_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_CONTROLS_PEND TPend " + 
			"Where TPend.YEAR = ? AND TPend.ALLOCATION_SEQUENCE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	@Override
	protected List<AllocationControlsVb> selectApprovedRecord(AllocationControlsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationControlsVb> doSelectPendingRecord(AllocationControlsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationControls";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationControl");
		tableName = "ALLOCATION_CONTROLS";
		childTableName = "ALLOCATION_CONTROLS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationControlsVb records){return records.getAllocationControlStatus();}

	@Override
	protected void setStatus(AllocationControlsVb vObject,int status){vObject.setAllocationControlStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationControlsVb vObject){
		String query = "Insert Into ALLOCATION_CONTROLS( " + 
		"YEAR, ALLOCATION_SEQUENCE, ALLOCATION_DESCRIPTION, ALLOCATION_TYPE_NT, ALLOCATION_TYPE, " + 
			" START_MONTH, END_MONTH, ALLOCATION_FREQUENCY_AT, ALLOCATION_FREQUENCY, ALLOCATION_PERCENTAGE, " + 
			" RECOVERY_OUC, RECOVERY_MRL_LINE, RECOVERY_PRODUCT, RECEIVER_MRL_LINE, BAL_TYPE_NT, " + 
			" BAL_TYPE, LEGAL_VEHICLE, MGT_REFERENCE, ALLOCATION_METHOD_AT, ALLOCATION_METHOD, RECOVERY_SBU_AT, RECOVERY_SBU," + 
			" KEY_ID, ALLOCATION_REFERENCE, ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getAllocationDescription(),
			 vObject.getAllocationTypeNt(), vObject.getAllocationType(), vObject.getStartMonth(),
			 vObject.getEndMonth(), vObject.getAllocationFrequencyAt(), vObject.getAllocationFrequency(),
			 vObject.getAllocationPercentage(), vObject.getRecoveryOuc(), vObject.getRecoveryMrlLine(),
			 vObject.getRecoveryProduct(), vObject.getReceiverMrlLine(), vObject.getBalTypeNt(),
			 vObject.getBalType(), vObject.getLegalVehicle(), vObject.getMgtReference(), vObject.getAllocationMethodAt(),
			 vObject.getAllocationMethod(),vObject.getRecoveryVisionSbuAt(), vObject.getRecoveryVisionSbu(), vObject.getKeyId(), vObject.getAllocationReference(),
			 vObject.getAllocationControlStatusNt(), vObject.getAllocationControlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationControlsVb vObject){
		String query = "Insert Into ALLOCATION_CONTROLS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, ALLOCATION_DESCRIPTION, ALLOCATION_TYPE_NT, ALLOCATION_TYPE, " + 
			" START_MONTH, END_MONTH, ALLOCATION_FREQUENCY_AT, ALLOCATION_FREQUENCY, ALLOCATION_PERCENTAGE, " + 
			" RECOVERY_OUC, RECOVERY_MRL_LINE, RECOVERY_PRODUCT, RECEIVER_MRL_LINE, BAL_TYPE_NT, " + 
			" BAL_TYPE, LEGAL_VEHICLE, MGT_REFERENCE, ALLOCATION_METHOD_AT, ALLOCATION_METHOD, RECOVERY_SBU_AT, RECOVERY_SBU," + 
			" KEY_ID, ALLOCATION_REFERENCE, ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getAllocationDescription(),
			 vObject.getAllocationTypeNt(), vObject.getAllocationType(), vObject.getStartMonth(),
			 vObject.getEndMonth(), vObject.getAllocationFrequencyAt(), vObject.getAllocationFrequency(),
			 vObject.getAllocationPercentage(), vObject.getRecoveryOuc(), vObject.getRecoveryMrlLine(),
			 vObject.getRecoveryProduct(), vObject.getReceiverMrlLine(), vObject.getBalTypeNt(),
			 vObject.getBalType(), vObject.getLegalVehicle(), vObject.getMgtReference(), vObject.getAllocationMethodAt(),
			 vObject.getAllocationMethod(), vObject.getRecoveryVisionSbuAt(), vObject.getRecoveryVisionSbu(), vObject.getKeyId(), vObject.getAllocationReference(),
			 vObject.getAllocationControlStatusNt(), vObject.getAllocationControlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(AllocationControlsVb vObject){
		String query = "Insert Into ALLOCATION_CONTROLS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, ALLOCATION_DESCRIPTION, ALLOCATION_TYPE_NT, ALLOCATION_TYPE, " + 
			" START_MONTH, END_MONTH, ALLOCATION_FREQUENCY_AT, ALLOCATION_FREQUENCY, ALLOCATION_PERCENTAGE, " + 
			" RECOVERY_OUC, RECOVERY_MRL_LINE, RECOVERY_PRODUCT, RECEIVER_MRL_LINE, BAL_TYPE_NT, " + 
			" BAL_TYPE, LEGAL_VEHICLE, MGT_REFERENCE, ALLOCATION_METHOD_AT, ALLOCATION_METHOD, RECOVERY_SBU_AT, RECOVERY_SBU," + 
			" KEY_ID, ALLOCATION_REFERENCE, ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getAllocationDescription(), 
			 vObject.getAllocationTypeNt(), vObject.getAllocationType(), vObject.getStartMonth(), 
			 vObject.getEndMonth(), vObject.getAllocationFrequencyAt(), vObject.getAllocationFrequency(), 
			 vObject.getAllocationPercentage(), vObject.getRecoveryOuc(), vObject.getRecoveryMrlLine(), 
			 vObject.getRecoveryProduct(), vObject.getReceiverMrlLine(), vObject.getBalTypeNt(), 
			 vObject.getBalType(), vObject.getLegalVehicle(), vObject.getMgtReference(), vObject.getAllocationMethodAt(), 
			 vObject.getAllocationMethod(), vObject.getRecoveryVisionSbuAt(), vObject.getRecoveryVisionSbu(), vObject.getKeyId(), vObject.getAllocationReference(), 
			 vObject.getAllocationControlStatusNt(), vObject.getAllocationControlStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationControlsVb vObject){
		String query = "Update ALLOCATION_CONTROLS Set " + 
		"ALLOCATION_DESCRIPTION = ?, ALLOCATION_TYPE_NT = ?, ALLOCATION_TYPE = ?, START_MONTH = ?, " + 
		" END_MONTH = ?, ALLOCATION_FREQUENCY_AT = ?, ALLOCATION_FREQUENCY = ?, ALLOCATION_PERCENTAGE = ?, " + 
		" RECOVERY_OUC = ?, RECOVERY_MRL_LINE = ?, RECOVERY_PRODUCT = ?, RECEIVER_MRL_LINE = ?, " + 
		" BAL_TYPE_NT = ?, BAL_TYPE = ?, LEGAL_VEHICLE = ?, MGT_REFERENCE = ?, ALLOCATION_METHOD_AT = ?, " + 
		" ALLOCATION_METHOD = ?, RECOVERY_SBU_AT = ?, RECOVERY_SBU = ?, KEY_ID = ?, ALLOCATION_REFERENCE = ?, ALLOCATION_STATUS_NT = ?, " + 
		" ALLOCATION_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? ";

		Object args[] = {vObject.getAllocationDescription(), vObject.getAllocationTypeNt(),
		 vObject.getAllocationType(), vObject.getStartMonth(), vObject.getEndMonth(), vObject.getAllocationFrequencyAt(),
		 vObject.getAllocationFrequency(), vObject.getAllocationPercentage(), vObject.getRecoveryOuc(),
		 vObject.getRecoveryMrlLine(), vObject.getRecoveryProduct(), vObject.getReceiverMrlLine(),
		 vObject.getBalTypeNt(), vObject.getBalType(), vObject.getLegalVehicle(), vObject.getMgtReference(),
		 vObject.getAllocationMethodAt(), vObject.getAllocationMethod(), vObject.getRecoveryVisionSbuAt(), vObject.getRecoveryVisionSbu(), vObject.getKeyId(),
		 vObject.getAllocationReference(), vObject.getAllocationControlStatusNt(), vObject.getAllocationControlStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationControlsVb vObject){
		String query = "Update ALLOCATION_CONTROLS_PEND Set " + 
		"ALLOCATION_DESCRIPTION = ?, ALLOCATION_TYPE_NT = ?, ALLOCATION_TYPE = ?, START_MONTH = ?," +
		"END_MONTH = ?, ALLOCATION_FREQUENCY_AT = ?, ALLOCATION_FREQUENCY = ?, ALLOCATION_PERCENTAGE = ?," +
		"RECOVERY_OUC = ?, RECOVERY_MRL_LINE = ?, RECOVERY_PRODUCT = ?, RECEIVER_MRL_LINE = ?," +
		"BAL_TYPE_NT = ?, BAL_TYPE = ?, LEGAL_VEHICLE = ?, MGT_REFERENCE = ?, ALLOCATION_METHOD_AT = ?," +
		"ALLOCATION_METHOD = ?, RECOVERY_SBU_AT = ?, RECOVERY_SBU = ?, KEY_ID = ?, ALLOCATION_REFERENCE = ?, ALLOCATION_STATUS_NT = ?," +
		"ALLOCATION_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? And ALLOCATION_SEQUENCE = ? ";

		Object args[] = {vObject.getAllocationDescription(), vObject.getAllocationTypeNt(), 
		vObject.getAllocationType(), vObject.getStartMonth(), vObject.getEndMonth(), vObject.getAllocationFrequencyAt(),  
		vObject.getAllocationFrequency(), vObject.getAllocationPercentage(), vObject.getRecoveryOuc(),  
		vObject.getRecoveryMrlLine(), vObject.getRecoveryProduct(), vObject.getReceiverMrlLine(), 
		vObject.getBalTypeNt(), vObject.getBalType(), vObject.getLegalVehicle(), vObject.getMgtReference(),  
		vObject.getAllocationMethodAt(), vObject.getAllocationMethod(), vObject.getRecoveryVisionSbuAt(), vObject.getRecoveryVisionSbu(), vObject.getKeyId(), 
		vObject.getAllocationReference(), vObject.getAllocationControlStatusNt(), vObject.getAllocationControlStatus(),  
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),  
		vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(AllocationControlsVb vObject){
		String query = "Delete From ALLOCATION_CONTROLS Where " + 
		"YEAR = ? And " + 
		"ALLOCATION_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationControlsVb vObject){
		String query = "Delete From ALLOCATION_CONTROLS_PEND Where " + 
		"YEAR = ? And " + 
		"ALLOCATION_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(AllocationControlsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " ALLOCATION_SEQUENCE:" + vObject.getAllocationSequence();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}


	@Override
	protected String getAuditString(AllocationControlsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSequence());
			strAudit.append("!|#");
			if(vObject.getAllocationDescription() != null)
				strAudit.append(vObject.getAllocationDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAllocationTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationType());
			strAudit.append("!|#");
			strAudit.append(vObject.getStartMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getEndMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationFrequencyAt());
			strAudit.append("!|#");
			if(vObject.getAllocationFrequency() != null)
				strAudit.append(vObject.getAllocationFrequency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAllocationPercentage());
			strAudit.append("!|#");
			if(vObject.getRecoveryOuc() != null)
				strAudit.append(vObject.getRecoveryOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getRecoveryMrlLine() != null)
				strAudit.append(vObject.getRecoveryMrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getRecoveryProduct() != null)
				strAudit.append(vObject.getRecoveryProduct().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getReceiverMrlLine() != null)
				strAudit.append(vObject.getReceiverMrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getBalTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getBalType());
			strAudit.append("!|#");
			if(vObject.getLegalVehicle() != null)
				strAudit.append(vObject.getLegalVehicle().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtReference() != null)
				strAudit.append(vObject.getMgtReference().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAllocationMethodAt());
			strAudit.append("!|#");
			if(vObject.getAllocationMethod() != null)
				strAudit.append(vObject.getAllocationMethod().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getKeyId());
			strAudit.append("!|#");
			if(vObject.getAllocationReference() != null)
				strAudit.append(vObject.getAllocationReference().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
				strAudit.append(vObject.getRecoveryVisionSbuAt());
			strAudit.append("!|#");
			if(vObject.getRecoveryVisionSbu() != null)
				strAudit.append(vObject.getRecoveryVisionSbu().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationControlStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationControlStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicator());
			strAudit.append("!|#");
			strAudit.append(vObject.getMaker());
			strAudit.append("!|#");
			strAudit.append(vObject.getVerifier());
			strAudit.append("!|#");
			strAudit.append(vObject.getInternalStatus());
			strAudit.append("!|#");
			if(vObject.getDateLastModified() != null)
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateCreation() != null)
				strAudit.append(vObject.getDateCreation().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(AllocationControlsVb vObject) throws RuntimeCustomException{
		List<AllocationControlsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);

		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			logger.error("Collection is null for Select Pending Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0)
		{
			if (getStatus(collTemp.get(0)) == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{

			// Try inserting the record
			vObject.setRecordIndicator(Constants.STATUS_INSERT);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(AllocationOucsVb lObject : vObject.getAllocationOucList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationOucsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationSbusVb lObject : vObject.getAllocationSbuList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationSbusDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationProdcutsVb lObject : vObject.getAllocationProdList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationProductsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationLinesVb lObject : vObject.getAllocationLineList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationLinesDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationDataSetsVb lObject : vObject.getAllocationDatSetList()){
			if(lObject.isNewRecord()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationDataSetsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(AllocationControlsVb vObject) throws RuntimeCustomException{
		List<AllocationControlsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try inserting the record
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}

		for(AllocationOucsVb lObject : vObject.getAllocationOucList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationOucsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationSbusVb lObject : vObject.getAllocationSbuList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationSbusDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationProdcutsVb lObject : vObject.getAllocationProdList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationProductsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationLinesVb lObject : vObject.getAllocationLineList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationLinesDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationDataSetsVb lObject : vObject.getAllocationDatSetList()){
			if(lObject.isNewRecord()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationDataSetsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(AllocationControlsVb vObject) throws RuntimeCustomException {
		List<AllocationControlsVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		AllocationControlsVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
 			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectLocal = collTemp.get(0);
		vObject.setDateCreation(vObjectLocal.getDateCreation() );
		//if(!vObjectLocal.compare(vObject)){
			updateMain = true;
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(intCurrentUserId);
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		//}
		for(AllocationOucsVb lObject : vObject.getAllocationOucList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationOucsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationOucList());
				}else{
					exceptionCode = getAllocationOucsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationOucList());
				}
			}
		}
		AllocationOucsVb dObj = new AllocationOucsVb();
		dObj.setYear(vObject.getYear());
		dObj.setAllocationSequence(vObject.getAllocationSequence());
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setActionId("SC"+getIntCurrentUserId());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationOucsVb> allocationOucs = getAllocationOucsDao().getPgnQueryResults(dObj);
		for(AllocationOucsVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationOucsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationOucList());
			}else{
				exceptionCode = getAllocationOucsDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationOucList());
			}
		}
		
		for(AllocationSbusVb lObject : vObject.getAllocationSbuList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationSbusDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofSbuChildDelete(lObject, vObject.getAllocationSbuList());
				}else{
					exceptionCode = getAllocationSbusDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofSbuChildDelete(lObject, vObject.getAllocationSbuList());
				}
			}
		}
		AllocationSbusVb dObjSbu = new AllocationSbusVb();
		dObjSbu.setYear(vObject.getYear());
		dObjSbu.setAllocationSequence(vObject.getAllocationSequence());
		dObjSbu.setVerificationRequired(vObject.isVerificationRequired());
		dObjSbu.setActionId("SC"+getIntCurrentUserId());
		dObjSbu.setStaticDelete(vObject.isStaticDelete());
		List<AllocationSbusVb> allocationSbus = getAllocationSbusDao().getPgnQueryResults(dObjSbu);
		for(AllocationSbusVb lObject : allocationSbus){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationSbusDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofSbuChildDelete(lObject, vObject.getAllocationSbuList());
			}else{
				exceptionCode = getAllocationSbusDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofSbuChildDelete(lObject, vObject.getAllocationSbuList());
			}
		}
		
		for(AllocationProdcutsVb lObject : vObject.getAllocationProdList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationProductsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofProdChildDelete(lObject, vObject.getAllocationProdList());
				}else{
					exceptionCode = getAllocationProductsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofProdChildDelete(lObject, vObject.getAllocationProdList());
				}
			}
		}
		AllocationProdcutsVb dObjProdcutsVb = new AllocationProdcutsVb();
		dObjProdcutsVb.setYear(vObject.getYear());
		dObjProdcutsVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjProdcutsVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjProdcutsVb.setActionId("SC"+getIntCurrentUserId());
		dObjProdcutsVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationProdcutsVb> allocationProdList = getAllocationProductsDao().getPgnQueryResults(dObjProdcutsVb);
		for(AllocationProdcutsVb lObject : allocationProdList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationProductsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofProdChildDelete(lObject, vObject.getAllocationProdList());
			}else{
				exceptionCode = getAllocationProductsDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofProdChildDelete(lObject, vObject.getAllocationProdList());
			}
		}		
		for(AllocationLinesVb lObject : vObject.getAllocationLineList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationLinesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationLineList());
				}else{
					exceptionCode = getAllocationLinesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationLineList());
				}
			}
		}
		AllocationLinesVb dObjLinesVb = new AllocationLinesVb();
		dObjLinesVb.setYear(vObject.getYear());
		dObjLinesVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjLinesVb.setActionId("SC"+getIntCurrentUserId());
		dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationLinesVb> allocationLineList = getAllocationLinesDao().getPgnQueryResults(dObjLinesVb);
		for(AllocationLinesVb lObject : allocationLineList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationLinesDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationLineList());
			}else{
				exceptionCode = getAllocationLinesDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationLineList());
			}
		}
		for(AllocationDataSetsVb lObject : vObject.getAllocationDatSetList()){
 			isChildSelected = true;
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(false);
			if(lObject.isNewRecord()){
				exceptionCode = getAllocationDataSetsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}else if(lObject.isRecordForDel()){
				exceptionCode = getAllocationDataSetsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}else if(lObject.isModifyed()){
				exceptionCode = getAllocationDataSetsDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}		
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && !updateMain)
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		if(updateMain){
			exceptionCode =  writeAuditLog(vObject, vObjectLocal);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return exceptionCode;
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(AllocationControlsVb vObject) throws RuntimeCustomException {
		List<AllocationControlsVb> collTemp = null;
		AllocationControlsVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = false;
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0) 
		{
			vObjectlocal = collTemp.get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			//if(!vObject.compare(vObjectlocal)){
				// Check if the record is pending for deletion. If so return the error
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
					exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_INSERT);
					retVal = doUpdatePend(vObject);
				}else{
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_UPDATE);
					retVal = doUpdatePend(vObject);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			//}
		}
		else
		{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);
			if (collTemp == null)
			{
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);//This is required for Audit Trail.
			//if(!vObject.compare(vObjectlocal)){
				// Record is there in approved, but not in pending. So add it to pending
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			//}
		}
		for(AllocationOucsVb lObject : vObject.getAllocationOucList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationOucsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationOucList());
				}else{
					exceptionCode = getAllocationOucsDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationOucList());
				}
			}
		}
		AllocationOucsVb dObj = new AllocationOucsVb();
		dObj.setYear(vObject.getYear());
		dObj.setAllocationSequence(vObject.getAllocationSequence());
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setActionId("SC"+getIntCurrentUserId());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationOucsVb> allocationOucs = getAllocationOucsDao().getPgnQueryResults(dObj);
		for(AllocationOucsVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setRecordIndicatorNt(7);
				lObject.setAllocationOucStatusNt(1);
				exceptionCode = getAllocationOucsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationOucList());
			}else{
				exceptionCode = getAllocationOucsDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationOucList());
			}
		}
		
		for(AllocationSbusVb lObject : vObject.getAllocationSbuList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationSbusDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofSbuChildDelete(lObject, vObject.getAllocationSbuList());
				}else{
					exceptionCode = getAllocationSbusDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofSbuChildDelete(lObject, vObject.getAllocationSbuList());
				}
			}
		}
		AllocationSbusVb dObjSbu = new AllocationSbusVb();
		dObjSbu.setYear(vObject.getYear());
		dObjSbu.setAllocationSequence(vObject.getAllocationSequence());
		dObjSbu.setVerificationRequired(vObject.isVerificationRequired());
		dObjSbu.setActionId("SC"+getIntCurrentUserId());
		dObjSbu.setStaticDelete(vObject.isStaticDelete());
		List<AllocationSbusVb> allocationSbus = getAllocationSbusDao().getPgnQueryResults(dObjSbu);
		for(AllocationSbusVb lObject : allocationSbus){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setRecordIndicatorNt(7);
				lObject.setAllocationSbuStatusNt(1);
				exceptionCode = getAllocationSbusDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofSbuChildDelete(lObject, vObject.getAllocationSbuList());
			}else{
				exceptionCode = getAllocationSbusDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofSbuChildDelete(lObject, vObject.getAllocationSbuList());
			}
		}
		
		for(AllocationProdcutsVb lObject : vObject.getAllocationProdList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationProductsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofProdChildDelete(lObject, vObject.getAllocationProdList());
				}else{
					exceptionCode = getAllocationProductsDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofProdChildDelete(lObject, vObject.getAllocationProdList());
				}
			}
		}
		AllocationProdcutsVb dObjProdcutsVb = new AllocationProdcutsVb();
		dObjProdcutsVb.setYear(vObject.getYear());
		dObjProdcutsVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjProdcutsVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjProdcutsVb.setActionId("SC"+getIntCurrentUserId());
		dObjProdcutsVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationProdcutsVb> allocationProdList = getAllocationProductsDao().getPgnQueryResults(dObjProdcutsVb);
		for(AllocationProdcutsVb lObject : allocationProdList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationProductsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofProdChildDelete(lObject, vObject.getAllocationProdList());
			}else{
				exceptionCode = getAllocationProductsDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofProdChildDelete(lObject, vObject.getAllocationProdList());
			}
		}		
		for(AllocationLinesVb lObject : vObject.getAllocationLineList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationLinesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationLineList());
				}else{
					exceptionCode = getAllocationLinesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationLineList());
				}
			}
		}
		AllocationLinesVb dObjLinesVb = new AllocationLinesVb();
		dObjLinesVb.setYear(vObject.getYear());
		dObjLinesVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjLinesVb.setActionId("SC"+getIntCurrentUserId());
		dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationLinesVb> allocationLineList = getAllocationLinesDao().getPgnQueryResults(dObjLinesVb);
		for(AllocationLinesVb lObject : allocationLineList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationLinesDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationLineList());
			}else{
				exceptionCode = getAllocationLinesDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationLineList());
			}
		}
		for(AllocationDataSetsVb lObject : vObject.getAllocationDatSetList()){
			if(lObject.isNewRecord()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationDataSetsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}else if(lObject.isRecordForDel() && lObject.isApproveRecord()){
				List<AllocationDataSetsVb> collTemp1= getAllocationDataSetsDao().doSelectPendingRecord(lObject);
				if(collTemp1!=null && collTemp1.size() >0 ){
					exceptionCode = getAllocationDataSetsDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls  - Delete - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls  - Delete - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
				lObject.setVerificationRequired(false);
				lObject.setStaticDelete(false);
				exceptionCode = getAllocationDataSetsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls  - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls  - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}else if(lObject.isRecordForDel()){
				exceptionCode = getAllocationDataSetsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls  - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls  - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}else if(lObject.isModifyed()){
				exceptionCode = getAllocationDataSetsDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls  - Modify - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Modify - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}		
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && vObjectlocal.compare(vObject))
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	public ExceptionCode doRejectRecord(AllocationControlsVb vObject)throws RuntimeCustomException {
		AllocationControlsVb vObjectlocal = null;
		List<AllocationControlsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = false;
			for(AllocationOucsVb lObject :vObject.getAllocationOucList()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			for(AllocationProdcutsVb lObject :vObject.getAllocationProdList()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			for(AllocationLinesVb lObject :vObject.getAllocationLineList()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			for(AllocationSbusVb lObject :vObject.getAllocationSbuList()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected){
				for(AllocationOucsVb lObject : vObject.getAllocationOucList()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationOucsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
				for(AllocationSbusVb lObject : vObject.getAllocationSbuList()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationSbusDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
				for(AllocationProdcutsVb lObject : vObject.getAllocationProdList()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationProductsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
				for(AllocationLinesVb lObject : vObject.getAllocationLineList()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationLinesDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}

			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 )
			    vObject.setRecordIndicator(0);
			    else
				   vObject.setRecordIndicator(-1);
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			AllocationOucsVb dObj = new AllocationOucsVb();
			dObj.setYear(vObject.getYear());
			dObj.setAllocationSequence(vObject.getAllocationSequence());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			dObj.setStaticDelete(vObject.isStaticDelete());
			List<AllocationOucsVb> allocOucs = (List<AllocationOucsVb>) getAllocationOucsDao().getQueryPopupResults(dObj);
		
			for(AllocationOucsVb lObject : allocOucs){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationOucsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofOucChildDelete(lObject, vObject.getAllocationOucList());
			}
			AllocationSbusVb dObjSbu = new AllocationSbusVb();
			dObjSbu.setYear(vObject.getYear());
			dObjSbu.setAllocationSequence(vObject.getAllocationSequence());
			dObjSbu.setRecordIndicator(4);
			dObjSbu.setVerificationRequired(vObject.isVerificationRequired());
			dObjSbu.setStaticDelete(vObject.isStaticDelete());
			List<AllocationSbusVb> allocSbus = (List<AllocationSbusVb>) getAllocationSbusDao().getQueryPopupResults(dObjSbu);
		
			for(AllocationSbusVb lObject : allocSbus){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationSbusDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofSbuChildDelete(lObject, vObject.getAllocationSbuList());
			}
			AllocationProdcutsVb dObjProdcutsVb = new AllocationProdcutsVb();
			dObjProdcutsVb.setYear(vObject.getYear());
			dObjProdcutsVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjProdcutsVb.setRecordIndicator(4);
			dObjProdcutsVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjProdcutsVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationProdcutsVb> allocationProdcuts = (List<AllocationProdcutsVb>) getAllocationProductsDao().getQueryPopupResults(dObjProdcutsVb);
		
			for(AllocationProdcutsVb lObject : allocationProdcuts){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationProductsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofProdChildDelete(lObject, vObject.getAllocationProdList());
			}
			AllocationLinesVb dObjLinesVb = new AllocationLinesVb();
			dObjLinesVb.setYear(vObject.getYear());
			dObjLinesVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjLinesVb.setRecordIndicator(4);
			dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationLinesVb> allocationLines = (List<AllocationLinesVb>) getAllocationLinesDao().getQueryPopupResults(dObjLinesVb);
			for(AllocationLinesVb lObject : allocationLines){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationLinesDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofLineChildDelete(lObject, vObject.getAllocationLineList());
			}
			AllocationDataSetsVb dObjSetsVb = new AllocationDataSetsVb();
			dObjSetsVb.setYear(vObject.getYear());
			dObjSetsVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjSetsVb.setRecordIndicator(4);
			dObjSetsVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjSetsVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationDataSetsVb> allocationList = (List<AllocationDataSetsVb>) getAllocationDataSetsDao().getQueryResults(dObjSetsVb);
			for(AllocationDataSetsVb lObject : allocationList){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationDataSetsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			AllocationVarKeyOucsVb dObjOucsVb = new AllocationVarKeyOucsVb();
			dObjOucsVb.setYear(vObject.getYear());
			dObjOucsVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjOucsVb.setRecordIndicator(4);
			dObjOucsVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjOucsVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationVarKeyOucsVb> allocationVarKeyOucs = (List<AllocationVarKeyOucsVb>) getAllocationVarKeyOucsDao().getQueryResults(dObjOucsVb,0);
			for(AllocationVarKeyOucsVb lObject : allocationVarKeyOucs){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationVarKeyOucsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			AllocationVarKeySbusVb dObjSbusVb = new AllocationVarKeySbusVb();
			dObjSbusVb.setYear(vObject.getYear());
			dObjSbusVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjSbusVb.setRecordIndicator(4);
			dObjSbusVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjSbusVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationVarKeySbusVb> allocationVarKeySbus = (List<AllocationVarKeySbusVb>) getAllocationVarKeySbusDao().getQueryResults(dObjSbusVb,0);
			for(AllocationVarKeySbusVb lObject : allocationVarKeySbus){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationVarKeySbusDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			AllocationVarKeyProductVb dObjvaKeyProdVb = new AllocationVarKeyProductVb();
			dObjvaKeyProdVb.setYear(vObject.getYear());
			dObjvaKeyProdVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjvaKeyProdVb.setRecordIndicator(4);
			dObjvaKeyProdVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjvaKeyProdVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationVarKeyProductVb> allocationVarKeyProds = (List<AllocationVarKeyProductVb>) getAllocationVarKeyProdDao().getQueryResults(dObjvaKeyProdVb,0);
			for(AllocationVarKeyProductVb lObject : allocationVarKeyProds){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationVarKeyProdDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			AllocationVariableKeysVb dObjvaKeysVb = new AllocationVariableKeysVb();
			dObjvaKeysVb.setYear(vObject.getYear());
			dObjvaKeysVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjvaKeysVb.setRecordIndicator(4);
			dObjvaKeysVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjvaKeysVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationVariableKeysVb> allocationVarKeys = (List<AllocationVariableKeysVb>) getAllocationVariableKeysDao().getQueryResults(dObjvaKeysVb,0);
			for(AllocationVariableKeysVb lObject : allocationVarKeys){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationVariableKeysDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			AllocationFixedAmountsVb dObjFAVb = new AllocationFixedAmountsVb();
			dObjFAVb.setYear(vObject.getYear());
			dObjFAVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjFAVb.setRecordIndicator(4);
			dObjFAVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjFAVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationFixedAmountsVb> allocationFixedAmts = (List<AllocationFixedAmountsVb>) getAllocationFixedAmountsDao().getQueryResults(dObjFAVb,0);
			for(AllocationFixedAmountsVb lObject : allocationFixedAmts){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationFixedAmountsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			AllocationFAChangeVb dObjFAChangeVb = new AllocationFAChangeVb();
			dObjFAChangeVb.setYear(vObject.getYear());
			dObjFAChangeVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjFAChangeVb.setRecordIndicator(4);
			dObjFAChangeVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjFAChangeVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationFAChangeVb> allocationFixedAmtsChanges = (List<AllocationFAChangeVb>) getAllocationFaChangesDao().getQueryResults(dObjFAChangeVb,0);
			for(AllocationFAChangeVb lObject : allocationFixedAmtsChanges){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationFaChangesDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			AllocationUnitCostsVb dObjUCVb = new AllocationUnitCostsVb();
			dObjUCVb.setYear(vObject.getYear());
			dObjUCVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjUCVb.setRecordIndicator(4);
			dObjUCVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjUCVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationUnitCostsVb> allocationUCosts = (List<AllocationUnitCostsVb>) getAllocationUnitCostsDao().getQueryResults(dObjUCVb,0);
			for(AllocationUnitCostsVb lObject : allocationUCosts){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationUnitCostsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			AllocationUnitCostChangesVb dObjUCChangeVb = new AllocationUnitCostChangesVb();
			dObjUCChangeVb.setYear(vObject.getYear());
			dObjUCChangeVb.setAllocationSequence(vObject.getAllocationSequence());
			dObjUCChangeVb.setRecordIndicator(4);
			dObjUCChangeVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjUCChangeVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationUnitCostChangesVb> allocationUCChanges = (List<AllocationUnitCostChangesVb>) getAllocationUcChangesDao().getQueryResults(dObjUCChangeVb);
			for(AllocationUnitCostChangesVb lObject : allocationUCChanges){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationUcChangesDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			if(vObject.getKeyId()!=null){
			AllocationKeysVb dObjkeyVb = new AllocationKeysVb();
			dObjkeyVb.setYear(vObject.getYear());
			dObjkeyVb.setKeyId(vObject.getKeyId());
			dObjkeyVb.setRecordIndicator(4);
			dObjkeyVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjkeyVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationKeysVb> allocationKeys = (List<AllocationKeysVb>) getAllocationKeysDao().getQueryResults(dObjkeyVb,0);
			for(AllocationKeysVb lObject : allocationKeys){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationKeysDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			AllocationKeyChangesVb dObjKeyChnageVb = new AllocationKeyChangesVb();
			dObjKeyChnageVb.setYear(vObject.getYear());
			dObjKeyChnageVb.setKeyId(vObject.getKeyId());
			dObjKeyChnageVb.setRecordIndicator(4);
			dObjKeyChnageVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjKeyChnageVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationKeyChangesVb> allocationKeyChanges = (List<AllocationKeyChangesVb>) getAllocationKeyChangesDao().getQueryResults(dObjKeyChnageVb,0);
			for(AllocationKeyChangesVb lObject : allocationKeyChanges){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationKeyChangesDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			AllocationKeyIdsVb dObjKeyIdVb = new AllocationKeyIdsVb();
			dObjKeyIdVb.setKeyId(vObject.getKeyId());
			dObjKeyIdVb.setRecordIndicator(4);
			dObjKeyIdVb.setVerificationRequired(vObject.isVerificationRequired());
			dObjKeyIdVb.setStaticDelete(vObject.isStaticDelete());
			List<AllocationKeyIdsVb> allocationKeyIds = (List<AllocationKeyIdsVb>) getAllocationKeyIdsDao().getQueryResults(dObjKeyIdVb,0);
			for(AllocationKeyIdsVb lObject : allocationKeyIds){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationKeyIdsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(AllocationControlsVb vObject){
		setServiceDefaults();
		boolean isChildSelected = false;
		for(AllocationOucsVb lObject :vObject.getAllocationOucList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		for(AllocationProdcutsVb lObject :vObject.getAllocationProdList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		for(AllocationLinesVb lObject :vObject.getAllocationLineList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		for(AllocationSbusVb lObject :vObject.getAllocationSbuList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteApprChildRecord(vObject);
		else
			return doDeleteApprParentRecord(vObject);
	}	
	private ExceptionCode doDeleteApprParentRecord(AllocationControlsVb vObject){
		List<AllocationControlsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		AllocationControlsVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getAllocationControlStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setRecordIndicator(Constants.STATUS_ZERO);
			vObjectLocal.setAllocationControlStatus(Constants.PASSIVATE);
			vObject.setAllocationControlStatus(Constants.PASSIVATE);
			vObject.setDateCreation(vObjectLocal.getDateCreation());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateAppr(vObjectLocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			retVal = doUpdateAppr(vObjectLocal);
			retVal = doDeleteAppr(vObject);
			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		AllocationOucsVb dObj = new AllocationOucsVb();
		dObj.setYear(vObject.getYear());
		dObj.setAllocationSequence(vObject.getAllocationSequence());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationOucsVb> allocationOucs = getAllocationOucsDao().getQueryPopupResults(dObj);
		for(AllocationOucsVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getAllocationOucsDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofOucChildDelete(lObject, vObject.getAllocationOucList());	
		}
		AllocationSbusVb dObjSbu = new AllocationSbusVb();
		dObjSbu.setYear(vObject.getYear());
		dObjSbu.setAllocationSequence(vObject.getAllocationSequence());
		dObjSbu.setRecordIndicator(0);
		dObjSbu.setVerificationRequired(vObject.isVerificationRequired());
		dObjSbu.setStaticDelete(vObject.isStaticDelete());
		List<AllocationSbusVb> allocationSbus = getAllocationSbusDao().getQueryPopupResults(dObjSbu);
		for(AllocationSbusVb lObject : allocationSbus){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getAllocationSbusDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofSbuChildDelete(lObject, vObject.getAllocationSbuList());	
		}
		AllocationProdcutsVb dObjProdcutsVb = new AllocationProdcutsVb();
		dObjProdcutsVb.setYear(vObject.getYear());
		dObjProdcutsVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjProdcutsVb.setRecordIndicator(0);
		dObjProdcutsVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjProdcutsVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationProdcutsVb> allocationProdcuts = getAllocationProductsDao().getQueryPopupResults(dObjProdcutsVb);
		for(AllocationProdcutsVb lObject : allocationProdcuts){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getAllocationProductsDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofProdChildDelete(lObject, vObject.getAllocationProdList());	
		}
		AllocationLinesVb dObjLinesVb = new AllocationLinesVb();
		dObjLinesVb.setYear(vObject.getYear());
		dObjLinesVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjLinesVb.setRecordIndicator(0);
		dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationLinesVb> allocationLines = getAllocationLinesDao().getQueryPopupResults(dObjLinesVb);
		for(AllocationLinesVb lObject : allocationLines){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getAllocationLinesDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofLineChildDelete(lObject, vObject.getAllocationLineList());	
		}
		AllocationDataSetsVb dObjSetsVb = new AllocationDataSetsVb();
		dObjSetsVb.setYear(vObject.getYear());
		dObjSetsVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjSetsVb.setRecordIndicator(0);
		dObjSetsVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjSetsVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationDataSetsVb> allocDataSetLins = getAllocationDataSetsDao().getQueryResults(dObjSetsVb);
		for(AllocationDataSetsVb lObject : allocDataSetLins){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getAllocationDataSetsDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode doDeleteApprChildRecord(AllocationControlsVb vObject){
		ExceptionCode exceptionCode = null;
		for(AllocationOucsVb lObject : vObject.getAllocationOucList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationOucsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationSbusVb lObject : vObject.getAllocationSbuList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationSbusDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationProdcutsVb lObject : vObject.getAllocationProdList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationProductsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationLinesVb lObject : vObject.getAllocationLineList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationLinesDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}		
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(AllocationControlsVb vObject){
		setServiceDefaults();
		boolean isChildSelected = false;
		for(AllocationOucsVb lObject :vObject.getAllocationOucList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}		for(AllocationProdcutsVb lObject :vObject.getAllocationProdList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		for(AllocationLinesVb lObject :vObject.getAllocationLineList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		for(AllocationSbusVb lObject :vObject.getAllocationSbuList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteChildRecord(vObject);
		else
			return doDeleteParentRecord(vObject);
	}
	private ExceptionCode doDeleteParentRecord(AllocationControlsVb vObject) {
		List<AllocationControlsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		AllocationControlsVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getAllocationControlStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// check to see if the record already exists in the pending table
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If records are there, check for the status and decide what error to return back
		if (collTemp.size() > 0){
			exceptionCode = getResultObject(Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// insert the record into pending table with status 3 - deletion
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		retVal = doInsertionPendWithDc(vObject);
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		AllocationOucsVb dObj = new AllocationOucsVb();
		dObj.setYear(vObject.getYear());
		dObj.setAllocationSequence(vObject.getAllocationSequence());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationOucsVb> allocationOucs = getAllocationOucsDao().getQueryPopupResults(dObj);
		for(AllocationOucsVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getAllocationOucsDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
			updateRIofOucChildDelete(lObject, vObject.getAllocationOucList());
		}
		
		AllocationSbusVb dObjSbu = new AllocationSbusVb();
		dObjSbu.setYear(vObject.getYear());
		dObjSbu.setAllocationSequence(vObject.getAllocationSequence());
		dObjSbu.setRecordIndicator(0);
		dObjSbu.setVerificationRequired(vObject.isVerificationRequired());
		dObjSbu.setStaticDelete(vObject.isStaticDelete());
		List<AllocationSbusVb> allocationSbus = getAllocationSbusDao().getQueryPopupResults(dObjSbu);
		for(AllocationSbusVb lObject : allocationSbus){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getAllocationSbusDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
			updateRIofSbuChildDelete(lObject, vObject.getAllocationSbuList());
		}
		
		AllocationProdcutsVb dObjProdcutsVb = new AllocationProdcutsVb();
		dObjProdcutsVb.setYear(vObject.getYear());
		dObjProdcutsVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjProdcutsVb.setRecordIndicator(0);
		dObjProdcutsVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjProdcutsVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationProdcutsVb> allocationProdcuts = getAllocationProductsDao().getQueryPopupResults(dObjProdcutsVb);
		for(AllocationProdcutsVb lObject : allocationProdcuts){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getAllocationProductsDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
			updateRIofProdChildDelete(lObject, vObject.getAllocationProdList());
		}
		AllocationLinesVb dObjLinesVb = new AllocationLinesVb();
		dObjLinesVb.setYear(vObject.getYear());
		dObjLinesVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjLinesVb.setRecordIndicator(0);
		dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationLinesVb> allocationLines = getAllocationLinesDao().getQueryPopupResults(dObjLinesVb);
		for(AllocationLinesVb lObject : allocationLines){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getAllocationLinesDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
			updateRIofLineChildDelete(lObject, vObject.getAllocationLineList());
		}
		AllocationDataSetsVb dObjSetsVb = new AllocationDataSetsVb();
		dObjSetsVb.setYear(vObject.getYear());
		dObjSetsVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjSetsVb.setRecordIndicator(0);
		dObjSetsVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjSetsVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationDataSetsVb> allocationList = getAllocationDataSetsDao().getQueryResults(dObjSetsVb);
		for(AllocationDataSetsVb lObject : allocationList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getAllocationDataSetsDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
		}		
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	private ExceptionCode doDeleteChildRecord(AllocationControlsVb vObject) {
		ExceptionCode exceptionCode = null;
		for(AllocationOucsVb lObject : vObject.getAllocationOucList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationOucsDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationSbusVb lObject : vObject.getAllocationSbuList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationSbusDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationProdcutsVb lObject : vObject.getAllocationProdList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationProductsDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
		for(AllocationLinesVb lObject : vObject.getAllocationLineList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationLinesDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}		
		if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	public ExceptionCode doApproveRecord(AllocationControlsVb vObject, boolean staticDelete) throws RuntimeCustomException {
		AllocationControlsVb oldContents = null;
		AllocationControlsVb vObjectlocal = null;
		List<AllocationControlsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			boolean isChildSelected = false;
			boolean isOucSeleted = false;
			boolean isSbuSeleted = false;
			boolean isProdSeleted = false;
			boolean isLineSeleted = false;
			for(AllocationOucsVb lObject :vObject.getAllocationOucList()){
				if(lObject.isChecked()){
					isChildSelected = true;
					isOucSeleted = true;
				}
			}
			for(AllocationSbusVb lObject :vObject.getAllocationSbuList()){
				if(lObject.isChecked()){
					isChildSelected = true;
					isSbuSeleted = true;
				}
			}
			for(AllocationProdcutsVb lObject :vObject.getAllocationProdList()){
				if(lObject.isChecked()){
					isChildSelected = true;
					isProdSeleted= true;
					
				}
			}
			for(AllocationLinesVb lObject :vObject.getAllocationLineList()){
				if(lObject.isChecked()){
					isChildSelected = true;
					isLineSeleted= true;
				}
			}
			if(isOucSeleted && vObject.getRecordIndicator() != 2){
				for(AllocationOucsVb lObject : vObject.getAllocationOucList()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationOucsDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	//return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			if(isSbuSeleted && vObject.getRecordIndicator() != 2){
				for(AllocationSbusVb lObject : vObject.getAllocationSbuList()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationSbusDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	//return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			if(isProdSeleted && vObject.getRecordIndicator() != 2){
				for(AllocationProdcutsVb lObject : vObject.getAllocationProdList()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationProductsDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	//return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			if(isLineSeleted && vObject.getRecordIndicator() != 2){
				for(AllocationLinesVb lObject : vObject.getAllocationLineList()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationLinesDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	//return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			
			List<AllocationOucsVb> allocationOucs =  new ArrayList<AllocationOucsVb>();//vObject.getAllocationOucList();
			//If None of the child is selected make a query and get all leboffsets for lebook.
			if(!isChildSelected){
				AllocationOucsVb dObj = new AllocationOucsVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				allocationOucs = getAllocationOucsDao().selectPendingRecordByPatent(dObj);
			}
			for(AllocationOucsVb lObject : allocationOucs){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationOucsDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if(!isChildSelected){
					updateofOucChildDelete(lObject, vObject.getAllocationOucList());
				}
			}
			
			List<AllocationSbusVb> allocationSbus =  new ArrayList<AllocationSbusVb>();//vObject.getAllocationSbuList();
			//If None of the child is selected make a query and get all leboffsets for lebook.
			if(!isChildSelected){
				AllocationSbusVb dObj = new AllocationSbusVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				allocationSbus = getAllocationSbusDao().selectPendingRecordByPatent(dObj);
			}
			for(AllocationSbusVb lObject : allocationSbus){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationSbusDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if(!isChildSelected){
					updateofSbuChildDelete(lObject, vObject.getAllocationSbuList());
				}
			}
			
			List<AllocationProdcutsVb> allocationProdcuts =  new ArrayList<AllocationProdcutsVb>();//vObject.getAllocationProdList();
			//If None of the child is selected make a query and get all leboffsets for lebook.
			if(!isChildSelected){
				AllocationProdcutsVb dObj = new AllocationProdcutsVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				allocationProdcuts = getAllocationProductsDao().selectPendingRecordByPatent(dObj);
			}
			for(AllocationProdcutsVb lObject : allocationProdcuts){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationProductsDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if(!isChildSelected){
					updateofProdChildDelete(lObject, vObject.getAllocationProdList());
				}
			}
			List<AllocationLinesVb> allocationLines =  new ArrayList<AllocationLinesVb>();//vObject.getAllocationLineList();
			//If None of the child is selected make a query and get all leboffsets for lebook.
			if(!isChildSelected){
				AllocationLinesVb dObj = new AllocationLinesVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				allocationLines = getAllocationLinesDao().selectPendingRecordByPatent(dObj);
			}
			for(AllocationLinesVb lObject : allocationLines){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationLinesDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if(!isChildSelected){
					updateofLineChildDelete(lObject, vObject.getAllocationLineList());
				}
			}
			List<AllocationDataSetsVb> allocationList =  new ArrayList<AllocationDataSetsVb>();//vObject.getAllocationDatSetList();
			//If None of the child is selected make a query and get all leboffsets for lebook.
			if(!isChildSelected){
				AllocationDataSetsVb dObj = new AllocationDataSetsVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setMaker(intCurrentUserId);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				allocationList = getAllocationDataSetsDao().selectPendingRecordByPatent(dObj);
			}
			for(AllocationDataSetsVb lObject : allocationList){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationDataSetsDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
			//If None of the child is selected make a query and get all leboffsets for lebook.
			if(!isChildSelected){
				AllocationVariableKeysVb dObj = new AllocationVariableKeysVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<AllocationVariableKeysVb> allocationVarKeys = getAllocationVariableKeysDao().selectPendingRecordByPatent(dObj);
				for(AllocationVariableKeysVb lObject : allocationVarKeys){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationVariableKeysDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}			
			}
			if(!isChildSelected){
				AllocationVarKeyOucsVb dObj = new AllocationVarKeyOucsVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<AllocationVarKeyOucsVb> allocationVarKeyOucs = getAllocationVarKeyOucsDao().selectPendingRecordByPatent(dObj);
				for(AllocationVarKeyOucsVb lObject : allocationVarKeyOucs){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationVarKeyOucsDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}			
			}
			if(!isChildSelected){
				AllocationVarKeySbusVb dObj = new AllocationVarKeySbusVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<AllocationVarKeySbusVb> allocationVarKeySbus = getAllocationVarKeySbusDao().selectPendingRecordByPatent(dObj);
				for(AllocationVarKeySbusVb lObject : allocationVarKeySbus){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationVarKeySbusDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}			
			}
			if(!isChildSelected){
				AllocationVarKeyProductVb dObj = new AllocationVarKeyProductVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<AllocationVarKeyProductVb> allocationVarKeyOucs = getAllocationVarKeyProdDao().selectPendingRecordByPatent(dObj);
				for(AllocationVarKeyProductVb lObject : allocationVarKeyOucs){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationVarKeyProdDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}			
			}
			if(!isChildSelected){
				AllocationUnitCostsVb dObj = new AllocationUnitCostsVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<AllocationUnitCostsVb> allocationUnitcosts = getAllocationUnitCostsDao().selectPendingRecordByPatent(dObj);
				for(AllocationUnitCostsVb lObject : allocationUnitcosts){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationUnitCostsDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}			
			}
			if(!isChildSelected){
				AllocationUnitCostChangesVb dObj = new AllocationUnitCostChangesVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<AllocationUnitCostChangesVb> allocationUCostChanges = getAllocationUcChangesDao().selectPendingRecordByPatent(dObj);
				for(AllocationUnitCostChangesVb lObject : allocationUCostChanges){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationUcChangesDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}			
			}
			if(!isChildSelected){
				AllocationFixedAmountsVb dObj = new AllocationFixedAmountsVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<AllocationFixedAmountsVb> allocationFixedAmounts = getAllocationFixedAmountsDao().selectPendingRecordByPatent(dObj);
				for(AllocationFixedAmountsVb lObject : allocationFixedAmounts){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationFixedAmountsDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}			
			}
			if(!isChildSelected){
				AllocationFAChangeVb dObj = new AllocationFAChangeVb();
				dObj.setYear(vObject.getYear());
				dObj.setAllocationSequence(vObject.getAllocationSequence());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<AllocationFAChangeVb> allocationFAChnages = getAllocationFaChangesDao().selectPendingRecordByPatent(dObj);
				for(AllocationFAChangeVb lObject : allocationFAChnages){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationFaChangesDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}			
			}
			if(vObject.getKeyId()!=null){
				if(!isChildSelected){
					AllocationKeysVb dObj = new AllocationKeysVb();
					dObj.setYear(vObject.getYear());
					dObj.setKeyId(vObject.getKeyId());
					dObj.setVerificationRequired(vObject.isVerificationRequired());
					dObj.setStaticDelete(vObject.isStaticDelete());
					List<AllocationKeysVb> allocationKeys = getAllocationKeysDao().selectPendingRecordByPatent(dObj);
					for(AllocationKeysVb lObject : allocationKeys){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationKeysDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}			
				}
				if(!isChildSelected){
					AllocationKeyChangesVb dObj = new AllocationKeyChangesVb();
					dObj.setYear(vObject.getYear());
					dObj.setKeyId(vObject.getKeyId());
					dObj.setVerificationRequired(vObject.isVerificationRequired());
					dObj.setStaticDelete(vObject.isStaticDelete());
					List<AllocationKeyChangesVb> allocationKeys = getAllocationKeyChangesDao().selectPendingRecordByPatent(dObj);
					for(AllocationKeyChangesVb lObject : allocationKeys){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationKeyChangesDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}			
				}			
				if(!isChildSelected){
					AllocationKeyIdsVb dObj = new AllocationKeyIdsVb();
					dObj.setVerificationRequired(vObject.isVerificationRequired());
					dObj.setStaticDelete(vObject.isStaticDelete());
					List<AllocationKeyIdsVb> allocationKeys = getAllocationKeyIdsDao().selectPendingRecordByPatent(dObj);
					for(AllocationKeyIdsVb lObject : allocationKeys){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getAllocationKeyIdsDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Controls - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Controls - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}			
				}
			}
			boolean isOucChildExits = isPendingRecordExits(vObject, "ALLOCATION_OUCS_PEND");
			boolean isProdChildExits = isPendingRecordExits(vObject, "ALLOCATION_PRODUCTS_PEND");
			boolean isSbuChildExits = isPendingRecordExits(vObject, "ALLOCATION_SBUS_PEND");
			boolean isLineChildExits = isPendingRecordExits(vObject, "ALLOCATION_LINES_PEND");
			
			if(!isOucChildExits && !isProdChildExits && !isSbuChildExits && !isLineChildExits && vObject.getRecordIndicator()!=0){
				// See if such a pending request exists in the pending table
				collTemp = doSelectPendingRecord(vObject);
				
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If record already exists in the approved table, reject the addition
				if (collTemp.isEmpty()){
					exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}
	
				vObjectlocal = collTemp.get(0);
				vObjectlocal.setVerifier(intCurrentUserId);
				if (vObjectlocal.getMaker() == intCurrentUserId){
					exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If it's NOT addition, collect the existing record contents from the
				// Approved table and keep it aside, for writing audit information later.
				if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT)
				{
					collTemp = selectApprovedRecord(vObject);
					if (collTemp == null){
						exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					oldContents = collTemp.get(0);
				}
				
				if (vObject.getRecordIndicator() == Constants.STATUS_INSERT)  // Add authorization
				{
					// Write the contents of the Pending table record to the Approved table
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					retVal = doInsertionAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					vObject.setDateCreation(systemDate);
					// Set the current operation to write to audit log
					strApproveOperation = "Add";
				}else if (vObject.getRecordIndicator() == Constants.STATUS_UPDATE){  // Modify authorization
					collTemp = selectApprovedRecord(vObject);
					if (collTemp == null){
						exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					// If record already exists in the approved table, reject the addition
					if (collTemp.size() > 0 ){
						vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
						retVal = doUpdateAppr(vObjectlocal);
					}
	
					// Modify the existing contents of the record in Approved table
	
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					// Set the current operation to write to audit log
					strApproveOperation = "Modify";
				}else if (vObject.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
					if(staticDelete){
						// Update the existing record status in the Approved table to delete
						vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
						vObjectlocal.setAllocationControlStatus(Constants.PASSIVATE);
						retVal = doUpdateAppr(vObjectlocal);
						vObject.setAllocationControlStatus(Constants.PASSIVATE); //monday
						String systemDate = getSystemDate();
						vObject.setDateLastModified(systemDate);
					}else{
						// Delete the existing record from the Approved table 
						retVal = doDeleteAppr(vObjectlocal);
						vObject.setRecordIndicator(-1);//monday
						String systemDate = getSystemDate();
						vObject.setDateLastModified(systemDate);
					}
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					// Set the current operation to write to audit log
					strApproveOperation = "Delete";
				}
	
				// Delete the record from the Pending table
				retVal = deletePendingRecord(vObjectlocal);
				// Set the internal status to Approved
				vObject.setInternalStatus(0);
				vObject.setRecordIndicator(Constants.STATUS_ZERO);
				vObject.setVerifier(getIntCurrentUserId());
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()){
					exceptionCode = writeAuditLog(null, oldContents);
					vObject.setRecordIndicator(-1);
				}else
					exceptionCode = writeAuditLog(vObjectlocal, oldContents);
	
				if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	public boolean isPendingRecordExits(AllocationControlsVb vObDlyVb, String tableName){
		final int intKeyFieldsCount = 2;
		int count = 0;
		String strQuery = new String("Select  count(1) From "+tableName+" Where YEAR = ? AND ALLOCATION_SEQUENCE = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getYear();
		objParams[1] =vObDlyVb.getAllocationSequence();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			if(count>0)
				return  true;
			else
				return false;
		}catch(Exception ex){
			ex.printStackTrace();
			return false;
		}
	}
	private void updateofOucChildDelete(AllocationOucsVb vObject,List<AllocationOucsVb> allocationOucs){
		if(allocationOucs == null || allocationOucs.isEmpty() || vObject == null)
			return;
		for(AllocationOucsVb lObject :allocationOucs){
			if(lObject.getOucSequence() ==vObject.getOucSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setAllocationOucStatus(vObject.getAllocationOucStatus());
			}
		}
	}
	private void updateofSbuChildDelete(AllocationSbusVb vObject,List<AllocationSbusVb> allocationSbus){
		if(allocationSbus == null || allocationSbus.isEmpty() || vObject == null)
			return;
		for(AllocationSbusVb lObject :allocationSbus){
			if(lObject.getSbuSequence() ==vObject.getSbuSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setAllocationSbuStatus(vObject.getAllocationSbuStatus());
			}
		}
	}
	private void updateofProdChildDelete(AllocationProdcutsVb vObject,List<AllocationProdcutsVb> allocationProdcuts){
		if(allocationProdcuts == null || allocationProdcuts.isEmpty() || vObject == null)
			return;
		for(AllocationProdcutsVb lObject :allocationProdcuts){
			if(lObject.getProductSequence() ==vObject.getProductSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setAllocationProductStatus(vObject.getAllocationProductStatus());
			}
		}
	}	
	private void updateofLineChildDelete(AllocationLinesVb vObject,List<AllocationLinesVb> allocationLines){
		if(allocationLines == null || allocationLines.isEmpty() || vObject == null)
			return;
		for(AllocationLinesVb lObject :allocationLines){
			if(lObject.getLineSequence() ==vObject.getLineSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setAllocationMrlStatus(vObject.getAllocationMrlStatus());
			}
		}
	}	
	private void updateRIofOucChildDelete(AllocationOucsVb pObject,List<AllocationOucsVb> allocationOucs){
		if(allocationOucs == null || allocationOucs.isEmpty() || pObject == null)
			return;
		for(AllocationOucsVb lObject :allocationOucs){
			if(lObject.getOucSequence() ==pObject.getOucSequence()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setAllocationOucStatus(pObject.getAllocationOucStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	private void updateRIofSbuChildDelete(AllocationSbusVb pObject,List<AllocationSbusVb> allocationSbus){
		if(allocationSbus == null || allocationSbus.isEmpty() || pObject == null)
			return;
		for(AllocationSbusVb lObject :allocationSbus){
			if(lObject.getSbuSequence() ==pObject.getSbuSequence()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setAllocationSbuStatus(pObject.getAllocationSbuStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	private void updateRIofProdChildDelete(AllocationProdcutsVb pObject,List<AllocationProdcutsVb> allocationProds){
		if(allocationProds == null || allocationProds.isEmpty() || pObject == null)
			return;
		for(AllocationProdcutsVb lObject :allocationProds){
			if(lObject.getProductSequence() ==pObject.getProductSequence()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setAllocationProductStatus(pObject.getAllocationProductStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	private void updateRIofLineChildDelete(AllocationLinesVb pObject,List<AllocationLinesVb> allocationLines){
		if(allocationLines == null || allocationLines.isEmpty() || pObject == null)
			return;
		for(AllocationLinesVb lObject :allocationLines){
			if(lObject.getLineSequence() ==pObject.getLineSequence()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setAllocationMrlStatus(pObject.getAllocationMrlStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	public AllocationDataSetsDao getAllocationDataSetsDao() {
		return allocationDataSetsDao;
	}
	public void setAllocationDataSetsDao(AllocationDataSetsDao allocationDataSetsDao) {
		this.allocationDataSetsDao = allocationDataSetsDao;
	}
	public AllocationFixedAmountsDao getAllocationFixedAmountsDao() {
		return allocationFixedAmountsDao;
	}
	public void setAllocationFixedAmountsDao(
			AllocationFixedAmountsDao allocationFixedAmountsDao) {
		this.allocationFixedAmountsDao = allocationFixedAmountsDao;
	}
	public AllocationFaChangesDao getAllocationFaChangesDao() {
		return allocationFaChangesDao;
	}
	public void setAllocationFaChangesDao(
			AllocationFaChangesDao allocationFaChangesDao) {
		this.allocationFaChangesDao = allocationFaChangesDao;
	}
	public AllocationKeysDao getAllocationKeysDao() {
		return allocationKeysDao;
	}
	public void setAllocationKeysDao(AllocationKeysDao allocationKeysDao) {
		this.allocationKeysDao = allocationKeysDao;
	}
	public AllocationKeyChangesDao getAllocationKeyChangesDao() {
		return allocationKeyChangesDao;
	}
	public void setAllocationKeyChangesDao(
			AllocationKeyChangesDao allocationKeyChangesDao) {
		this.allocationKeyChangesDao = allocationKeyChangesDao;
	}
	public AllocationKeyIdsDao getAllocationKeyIdsDao() {
		return allocationKeyIdsDao;
	}
	public void setAllocationKeyIdsDao(AllocationKeyIdsDao allocationKeyIdsDao) {
		this.allocationKeyIdsDao = allocationKeyIdsDao;
	}
	public AllocationSbusDao getAllocationSbusDao() {
		return allocationSbusDao;
	}
	public void setAllocationSbusDao(AllocationSbusDao allocationSbusDao) {
		this.allocationSbusDao = allocationSbusDao;
	}
	public AllocationVarKeySbusDao getAllocationVarKeySbusDao() {
		return allocationVarKeySbusDao;
	}
	public void setAllocationVarKeySbusDao(
			AllocationVarKeySbusDao allocationVarKeySbusDao) {
		this.allocationVarKeySbusDao = allocationVarKeySbusDao;
	}
}
