package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KriDefinitionsDetVb;
import com.vision.vb.KriDefinitionsVb;
import com.vision.vb.LossEventDetailsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.RsAccessVb;

public class KriDefinitionsDao extends AbstractDao<KriDefinitionsVb>{
	private KriDefinitionsDetDao kriDefinitionsDetDao;
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KriDefinitionsVb kriDefinitionsVb = new KriDefinitionsVb();
				kriDefinitionsVb.setId(rs.getString("ID"));
				kriDefinitionsVb.setTitle(rs.getString("TITLE"));
				kriDefinitionsVb.setFormula(rs.getString("FORMULA"));
				kriDefinitionsVb.setGroupId(rs.getString("GROUPID"));
				kriDefinitionsVb.setRegionId(rs.getString("REGIONID"));
				kriDefinitionsVb.setCountryId(rs.getString("COUNTRYID"));
				kriDefinitionsVb.setLegalEntityId(rs.getString("LEGALENTITYID"));
				kriDefinitionsVb.setRegblId(rs.getString("REGBLID"));
				kriDefinitionsVb.setBslId(rs.getString("BSLID"));
				kriDefinitionsVb.setBaId(rs.getString("BAID"));
				kriDefinitionsVb.setLossCatgId(rs.getString("LOSSCATGID"));
				kriDefinitionsVb.setLossSubcatgId(rs.getString("LOSSSUBCATGID"));
				kriDefinitionsVb.setAcceptableRiskMin(rs.getString("ACCEPTABLERISK_MIN"));
				kriDefinitionsVb.setAcceptableRiskMax(rs.getString("ACCEPTABLERISK_MAX"));
				kriDefinitionsVb.setLowRiskMin(rs.getString("LOWRISK_MIN"));
				kriDefinitionsVb.setLowRiskMax(rs.getString("LOWRISK_MAX"));
				kriDefinitionsVb.setMediumRiskMin(rs.getString("MEDIUMRISK_MIN"));
				kriDefinitionsVb.setMediumRiskMax(rs.getString("MEDIUMRISK_MAX"));
				kriDefinitionsVb.setHighRiskMin(rs.getString("HIGHRISK_MIN"));
				kriDefinitionsVb.setHighRiskMax(rs.getString("HIGHRISK_MAX"));
				kriDefinitionsVb.setKridefinitionStatusNt(rs.getInt("KRIDEFINITION_STATUS_NT"));
				kriDefinitionsVb.setKridefinitionStatus(rs.getInt("KRIDEFINITION_STATUS"));
				kriDefinitionsVb.setDbStatus(rs.getInt("KRIDEFINITION_STATUS"));
				kriDefinitionsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kriDefinitionsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kriDefinitionsVb.setMaker(rs.getLong("MAKER"));
				kriDefinitionsVb.setVerifier(rs.getLong("VERIFIER"));
				kriDefinitionsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kriDefinitionsVb.setDateCreation(rs.getString("DATE_CREATION"));
				kriDefinitionsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));				
				return kriDefinitionsVb;
			}
		};
		return mapper;
	}
	public List<KriDefinitionsVb> getQueryPopupResults(KriDefinitionsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select ID, TITLE, FORMULA, GROUPID, REGIONID, COUNTRYID, LEGALENTITYID, REGBLID, BSLID, BAID, "
				+ "LOSSCATGID , LOSSSUBCATGID, "
				+ "RTRIM(LTRIM(format(ACCEPTABLERISK_MIN, 'N6'))) ACCEPTABLERISK_MIN, "
				+ "RTRIM(LTRIM(format(ACCEPTABLERISK_MAX, 'N6'))) ACCEPTABLERISK_MAX, "
				+ "RTRIM(LTRIM(format(LOWRISK_MIN, 'N6'))) LOWRISK_MIN, "
				+ "RTRIM(LTRIM(format(LOWRISK_MAX, 'N6'))) LOWRISK_MAX, "
				+ "RTRIM(LTRIM(format(MEDIUMRISK_MIN, 'N6'))) MEDIUMRISK_MIN, "
				+ "RTRIM(LTRIM(format(MEDIUMRISK_MAX, 'N6'))) MEDIUMRISK_MAX,"
				+ "RTRIM(LTRIM(format(HIGHRISK_MIN, 'N6'))) HIGHRISK_MIN, "
				+ "RTRIM(LTRIM(format(HIGHRISK_MAX, 'N6'))) HIGHRISK_MAX, "
				+ " GROUPID_NT,REGIONID_NT,COUNTRYID_NT,LEGALENTITYID_NT,REGBLID_NT,BSLID_NT,BAID_NT,KRIDEFINITION_STATUS_NT,KRIDEFINITION_STATUS,"
				+ "RECORD_INDICATOR_NT," +
				"RECORD_INDICATOR, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS,MAKER,VERIFIER " +
			" From KRIDEFINITION ");
		try
		{
			if (ValidationUtil.isValid(dObj.getId())){
				params.addElement(dObj.getId());
				CommonUtils.addToQuery("ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTitle())){
				params.addElement("%" + dObj.getTitle() + "%");
				CommonUtils.addToQuery("TITLE LIKE ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getFormula())){
				params.addElement("%" + dObj.getFormula() + "%");
				CommonUtils.addToQuery("FORMULA LIKE ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getGroupId()) && !"-1".equalsIgnoreCase(dObj.getGroupId())){
				params.addElement(dObj.getGroupId());
				CommonUtils.addToQuery("GROUPID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getRegionId()) && !"-1".equalsIgnoreCase(dObj.getRegionId())){
				params.addElement(dObj.getRegionId());
				CommonUtils.addToQuery("REGIONID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCountryId()) && !"-1".equalsIgnoreCase(dObj.getCountryId())){
				params.addElement(dObj.getCountryId());
				CommonUtils.addToQuery("COUNTRYID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLegalEntityId()) && !"-1".equalsIgnoreCase(dObj.getLegalEntityId())){
				params.addElement(dObj.getLegalEntityId());
				CommonUtils.addToQuery("LEGALENTITYID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getRegblId()) && !"-1".equalsIgnoreCase(dObj.getRegblId())){
				params.addElement(dObj.getRegblId());
				CommonUtils.addToQuery("REGBLID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getBslId())  && !"-1".equalsIgnoreCase(dObj.getBslId())){
				params.addElement(dObj.getBslId());
				CommonUtils.addToQuery("BSLID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getBaId()) && !"-1".equalsIgnoreCase(dObj.getBaId())){
				params.addElement(dObj.getBaId());
				CommonUtils.addToQuery("BAID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLossCatgId()) && !"-1".equalsIgnoreCase(dObj.getLossCatgId())){
				params.addElement(dObj.getLossCatgId());
				CommonUtils.addToQuery("LOSSCATGID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLossSubcatgId()) && !"-1".equalsIgnoreCase(dObj.getLossSubcatgId())){
				params.addElement(dObj.getLossSubcatgId());
				CommonUtils.addToQuery("LOSSSUBCATGID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAcceptableRiskMin())){
				params.addElement(dObj.getAcceptableRiskMin());
				CommonUtils.addToQuery("ACCEPTABLERISK_MIN = RTRIM(LTRIM(format(?,'N6')))", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAcceptableRiskMax())){
				params.addElement(dObj.getAcceptableRiskMax());
				CommonUtils.addToQuery("ACCEPTABLERISK_MAX = RTRIM(LTRIM(format(?,'N6')))", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLowRiskMin())){
				params.addElement(dObj.getLowRiskMin());
				CommonUtils.addToQuery("LOWRISK_MIN = RTRIM(LTRIM(format(?,'N6')))", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLowRiskMax())){
				params.addElement(dObj.getLowRiskMax());
				CommonUtils.addToQuery("LOWRISK_MAX = RTRIM(LTRIM(format(?,'N6')))", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getMediumRiskMin())){
				params.addElement(dObj.getMediumRiskMin());
				CommonUtils.addToQuery("MEDIUMRISK_MIN = RTRIM(LTRIM(format(?,'N6')))", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getMediumRiskMax())){
				params.addElement(dObj.getMediumRiskMax());
				CommonUtils.addToQuery("MEDIUMRISK_MAX = RTRIM(LTRIM(format(?,'N6')))", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getHighRiskMin())){
				params.addElement(dObj.getHighRiskMin());
				CommonUtils.addToQuery("HIGHRISK_MIN = RTRIM(LTRIM(format(?,'N6')))", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getHighRiskMax())){
				params.addElement(dObj.getHighRiskMax());
				CommonUtils.addToQuery("HIGHRISK_MAX = RTRIM(LTRIM(format(?,'N6')))", strBufApprove);
			}
			String orderBy=" Order By ID ";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params);
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	public List<KriDefinitionsVb> getQueryResults(KriDefinitionsVb dObj, int intStatus){
		setServiceDefaults();
		List<KriDefinitionsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQueryAppr = new String("Select ID, TITLE, FORMULA, GROUPID, REGIONID, COUNTRYID, LEGALENTITYID, REGBLID, BSLID, BAID, "
				+ "LOSSCATGID , LOSSSUBCATGID, "
				+ "RTRIM(LTRIM(format(ACCEPTABLERISK_MIN, 'N6'))) ACCEPTABLERISK_MIN, "
				+ "RTRIM(LTRIM(format(ACCEPTABLERISK_MAX, 'N6'))) ACCEPTABLERISK_MAX, "
				+ "RTRIM(LTRIM(format(LOWRISK_MIN, 'N6'))) LOWRISK_MIN, "
				+ "RTRIM(LTRIM(format(LOWRISK_MAX, 'N6'))) LOWRISK_MAX, "
				+ "RTRIM(LTRIM(format(MEDIUMRISK_MIN, 'N6'))) MEDIUMRISK_MIN, "
				+ "RTRIM(LTRIM(format(MEDIUMRISK_MAX, 'N6'))) MEDIUMRISK_MAX,"
				+ "RTRIM(LTRIM(format(HIGHRISK_MIN, 'N6'))) HIGHRISK_MIN, "
				+ "RTRIM(LTRIM(format(HIGHRISK_MAX, 'N6'))) HIGHRISK_MAX,  " +
				" GROUPID_NT,REGIONID_NT,COUNTRYID_NT,LEGALENTITYID_NT,REGBLID_NT,BSLID_NT,BAID_NT,KRIDEFINITION_STATUS_NT,KRIDEFINITION_STATUS,"+
				"RECORD_INDICATOR_NT,RECORD_INDICATOR, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS,MAKER,VERIFIER " +				
			" From KRIDEFINITION " + 
			"Where ID = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getId());
	
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<KriDefinitionsVb> selectApprovedRecord(KriDefinitionsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}	
	public int doInsertionAppr(KriDefinitionsVb vObject){
		String query = "Insert Into KRIDEFINITION ( ID, TITLE, FORMULA, GROUPID, REGIONID, COUNTRYID, LEGALENTITYID, REGBLID, BSLID, "
			+ "BAID, LOSSCATGID, LOSSSUBCATGID, ACCEPTABLERISK_MIN, ACCEPTABLERISK_MAX, LOWRISK_MIN, LOWRISK_MAX, MEDIUMRISK_MIN, MEDIUMRISK_MAX, "
			+ "HIGHRISK_MIN, HIGHRISK_MAX, GROUPID_NT,REGIONID_NT,COUNTRYID_NT,LEGALENTITYID_NT,REGBLID_NT,BSLID_NT,BAID_NT,"
			+ "KRIDEFINITION_STATUS_NT, KRIDEFINITION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), GetDate())";
		Object[] args = {vObject.getId(), vObject.getTitle() , vObject.getFormula() , vObject.getGroupId() , vObject.getRegionId() , vObject.getCountryId() , 
				vObject.getLegalEntityId() , vObject.getRegblId() , vObject.getBslId()
				 , vObject.getBaId() , vObject.getLossCatgId() , vObject.getLossSubcatgId() , vObject.getAcceptableRiskMin() , vObject.getAcceptableRiskMax() , 
				 vObject.getLowRiskMin() , vObject.getLowRiskMax() , vObject.getMediumRiskMin(), vObject.getMediumRiskMax() , vObject.getHighRiskMin()
				 , vObject.getHighRiskMax() , vObject.getGroupIdNT(),vObject.getRegionIdNT(),vObject.getCountryIdNT(),
				 vObject.getLegalEntityIdNT(),vObject.getRegblIdNT(),vObject.getBslidNT(),vObject.getBaIdNT(),
				 vObject.getKridefinitionStatusNt(), vObject.getKridefinitionStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
					vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}	
	public int doUpdateAppr(KriDefinitionsVb vObject){
		String query = "Update KRIDEFINITION Set TITLE = ?, FORMULA = ?, GROUPID = ?, REGIONID = ?, COUNTRYID = ?, LEGALENTITYID = ?, REGBLID = ?, BSLID = ?,"
			+ " BAID = ?,LOSSCATGID = ?,LOSSSUBCATGID = ?,ACCEPTABLERISK_MIN = ?,ACCEPTABLERISK_MAX = ?,LOWRISK_MIN = ?,LOWRISK_MAX = ?,MEDIUMRISK_MIN = ?,MEDIUMRISK_MAX = ?,"
			+ " HIGHRISK_MIN = ?,HIGHRISK_MAX = ?,KRIDEFINITION_STATUS = ?,RECORD_INDICATOR_NT = ?,RECORD_INDICATOR = ?,MAKER = ?,VERIFIER = ?, INTERNAL_STATUS = ?,DATE_LAST_MODIFIED= CONVERT(GetDate(), 'dd-MM-yyyy HH:mm:ss'), DATE_CREATION= CONVERT(GetDate(), 'dd-MM-yyyy HH:mm:ss')"
			+ " Where ID = ?";
		Object[] args = {vObject.getTitle(),vObject.getFormula(),vObject.getGroupId(),vObject.getRegionId(),vObject.getCountryId(), 
			vObject.getLegalEntityId(), vObject.getRegblId(),vObject.getBslId()
		 , vObject.getBaId() , vObject.getLossCatgId() , vObject.getLossSubcatgId() , vObject.getAcceptableRiskMin() , vObject.getAcceptableRiskMax(), 
		 vObject.getLowRiskMin() , vObject.getLowRiskMax() , vObject.getMediumRiskMin(), vObject.getMediumRiskMax() , vObject.getHighRiskMin()
		 , vObject.getHighRiskMax() ,vObject.getKridefinitionStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getId()}; 
		return getJdbcTemplate().update(query,args);
	}
	public int doDeleteAppr(KriDefinitionsVb vObject){
		String query = "Update KRIDEFINITION SET KRIDEFINITION_STATUS=? Where ID = ?";
		Object[] args = {vObject.getKridefinitionStatus(),vObject.getId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int getStatus(KriDefinitionsVb records){return records.getDbStatus();}
	
	public List<NumSubTabVb> getComboData(String pTableName) throws DataAccessException {
		String sql = "select ID, TITLE FROM "+pTableName;
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				NumSubTabVb numSubTabVb = new NumSubTabVb();
				numSubTabVb.setNumSubTab(rs.getInt("ID"));
				numSubTabVb.setDescription(rs.getString("TITLE"));
				return numSubTabVb;
			}
		};
		List<NumSubTabVb> commonVbs = getJdbcTemplate().query(sql, mapper);
		return commonVbs;
	}
	public List<NumSubTabVb> getSubCategoryByCategory(String category) throws DataAccessException{
		String sql = "select ID, TITLE FROM LOSSEVENTSUBCATEGORY WHERE LOSSCATGID="+category;
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				NumSubTabVb numSubTabVb = new NumSubTabVb();
				numSubTabVb.setNumSubTab(rs.getInt("ID"));
				numSubTabVb.setDescription(rs.getString("TITLE"));
				return numSubTabVb;
			}
		};
		List<NumSubTabVb> commonVbs = getJdbcTemplate().query(sql, mapper);
		return commonVbs;
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "KRIDefinitions";
		serviceDesc = "KRI Definitions";
		tableName = "KRIDEFINITION";
		childTableName = "KRIDETAILS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public KriDefinitionsDetDao getKriDefinitionsDetDao() {
		return kriDefinitionsDetDao;
	}
	public void setKriDefinitionsDetDao(KriDefinitionsDetDao kriDefinitionsDetDao) {
		this.kriDefinitionsDetDao = kriDefinitionsDetDao;
	}
	public int getMaxId(){
		int maxId = 0;
		String strQueryAppr = new String("SELECT MAX(ID) FROM KRIDEFINITION");
		maxId = getJdbcTemplate().queryForInt(strQueryAppr);
		return maxId;
	}
	@Override
	protected String getAuditString(KriDefinitionsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		strAudit.append(vObject.getGroupIdNT());
		strAudit.append("!|#");
		strAudit.append(vObject.getTitle());
		strAudit.append("!|#");
	  strAudit.append(vObject.getFormula());
	  strAudit.append("!|#");
	  strAudit.append(vObject.getGroupIdNT());             
	  strAudit.append("!|#");
	  strAudit.append(vObject.getGroupId());                
	  strAudit.append("!|#");
	  strAudit.append(vObject.getRegionIdNT());            
	  strAudit.append("!|#");
	  strAudit.append(vObject.getRegionId());               
	  strAudit.append("!|#");
	  strAudit.append(vObject.getCountryIdNT());           
	  strAudit.append("!|#");
	  strAudit.append(vObject.getCountryId());              
	  strAudit.append("!|#");
	  strAudit.append(vObject.getLegalEntityIdNT());       
	  strAudit.append("!|#");
	  strAudit.append(vObject.getLegalEntityId());          
	  strAudit.append("!|#");
	  strAudit.append(vObject.getRegblIdNT());             
	  strAudit.append("!|#");
	  strAudit.append(vObject.getRegblId());                
	  strAudit.append("!|#");
	  strAudit.append(vObject.getBslidNT());               
	  strAudit.append("!|#");
	  strAudit.append(vObject.getBslId());
	  strAudit.append("!|#");
	  strAudit.append(vObject.getBaIdNT());
	  strAudit.append("!|#");
	  strAudit.append(vObject.getBaId()); 
	  strAudit.append("!|#");
	  strAudit.append(vObject.getLossCatgId());             
	  strAudit.append("!|#");
	  strAudit.append(vObject.getLossSubcatgId());          
	  strAudit.append("!|#");
	  strAudit.append(vObject.getAcceptableRiskMin());     
	  strAudit.append("!|#");
	  strAudit.append(vObject.getAcceptableRiskMax());     
	  strAudit.append("!|#");
	  strAudit.append(vObject.getLowRiskMin());            
	  strAudit.append("!|#");
	  strAudit.append(vObject.getLowRiskMax());            
	  strAudit.append("!|#");
	  strAudit.append(vObject.getMediumRiskMin());         
	  strAudit.append("!|#");
	  strAudit.append(vObject.getMediumRiskMax());         
	  strAudit.append("!|#");
	  strAudit.append(vObject.getHighRiskMin());           
	  strAudit.append("!|#");
	  strAudit.append(vObject.getHighRiskMax());           
	  strAudit.append("!|#");
	  strAudit.append(vObject.getKridefinitionStatusNt());
	  strAudit.append("!|#");
	  strAudit.append(vObject.getKridefinitionStatus());   
	  strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator()== -1)
			vObject.setRecordIndicator(0);
		strAudit.append(vObject.getRecordIndicator());
		strAudit.append("!|#");
		strAudit.append(vObject.getMaker());
		strAudit.append("!|#");
		strAudit.append(vObject.getVerifier());
		strAudit.append("!|#");
		strAudit.append(vObject.getInternalStatus());
		strAudit.append("!|#");
		
		if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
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
	protected ExceptionCode doInsertApprRecordForNonTrans(KriDefinitionsVb vObject) throws RuntimeCustomException {
		List<KriDefinitionsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation =Constants.ADD;		
		setServiceDefaults();
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setId(""+(getMaxId()+1));
		vObject.setMaker(getIntCurrentUserId());
		vObject.setVerifier(getIntCurrentUserId());		
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		int maxId = getKriDefinitionsDetDao().getMaxId();
		for(KriDefinitionsDetVb lObject : vObject.getKriDefinitionsDetList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setId(""+(maxId+1));
				lObject.setKriId(vObject.getId());
				exceptionCode = getKriDefinitionsDetDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("KRI Definition Details - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KRI Definition Details - Add - Failed - ", " ");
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
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(KriDefinitionsVb vObject) throws RuntimeCustomException  {
		List<KriDefinitionsVb> collTemp = null;
		KriDefinitionsVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation =Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<KriDefinitionsVb>)collTemp).get(0);
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setMaker(getIntCurrentUserId());
		vObject.setVerifier(getIntCurrentUserId());
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		int maxId = getKriDefinitionsDetDao().getMaxId();
		for(KriDefinitionsDetVb lObject : vObject.getKriDefinitionsDetList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					lObject.setId(""+(maxId+1));					
					lObject.setKriId(vObject.getId());
					exceptionCode = getKriDefinitionsDetDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KRI Definition Details - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KRI Definition Details - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getKriDefinitionsDetDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KRI Definition Details - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KRI Definition Details - Add - Failed -", "-");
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
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		/*exceptionCode = writeAuditLog(vObject, vObjectlocal);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}*/
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(KriDefinitionsVb vObject) throws RuntimeCustomException {
		List<KriDefinitionsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		KriDefinitionsVb vObjectlocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		vObject.setVerifier(getIntCurrentUserId());
		vObjectlocal = ((ArrayList<KriDefinitionsVb>)collTemp).get(0);
		vObject.setKridefinitionStatus(Constants.PASSIVATE);
		retVal = doDeleteAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		for(KriDefinitionsDetVb lObject : vObject.getKriDefinitionsDetList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setKriId(vObject.getId());
				exceptionCode = getKriDefinitionsDetDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("KRI Definition Details - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KRI Definition Details - Add - Failed - ", " ");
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
	   	if(vObject.isStaticDelete()){
			setStatus(vObjectlocal, Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			exceptionCode = writeAuditLog(vObject,vObjectlocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}
}
