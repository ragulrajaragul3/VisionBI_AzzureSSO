package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinAdjRemapsVb;
import com.vision.vb.LossEventDetailsVb;
import com.vision.vb.LossEventDetailsVb;
import com.vision.vb.LossEventSubCatVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.LossEventDetailsVb;

public class LossEventDetailsDao extends AbstractDao<LossEventDetailsVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LossEventDetailsVb lossEventDetailsVb = new LossEventDetailsVb();
				lossEventDetailsVb.setId(rs.getInt("ID"));
				lossEventDetailsVb.setGroupId(rs.getInt("GROUPID"));                 
				lossEventDetailsVb.setRegionId(rs.getInt("REGIONID"));                 
				lossEventDetailsVb.setCountryId(rs.getInt("COUNTRYID"));                
				lossEventDetailsVb.setLegalEntityId(rs.getInt("LEGALENTITYID"));
				lossEventDetailsVb.setLossTypeId(rs.getInt("LOSSTYPEID"));           
				lossEventDetailsVb.setDateOfOccurence(rs.getString("DATEOFOCCURRENCE"));
				lossEventDetailsVb.setDateOfDiscovery(rs.getString("DATEOFDISCOVERY"));        
				lossEventDetailsVb.setDateOfAccounting(rs.getString("DATEOFACCOUNTING"));         
				lossEventDetailsVb.setDateOfContigentLiablity(rs.getString("DATEOFCONTINGENTLIABILITY"));
				lossEventDetailsVb.setDateOfContigentSettlement(rs.getString("DATEOFSETTLEMENT"));
				lossEventDetailsVb.setDateOfFirstRiskTranPay(rs.getString("DATEOFFIRSTRISKTRANPAY"));
				lossEventDetailsVb.setDateOfLastRiskTranPay(rs.getString("DATEOFLASTRISKTRANPAY"));  
				lossEventDetailsVb.setLossCatgId(rs.getInt("LOSSCATGID"));    
				lossEventDetailsVb.setLossCatgSubId(rs.getInt("LOSSSUBCATGID"));
				lossEventDetailsVb.setIntBlid(rs.getInt("INTBLID"));           
				lossEventDetailsVb.setBslid(rs.getInt("BSLID"));                 
				lossEventDetailsVb.setBaid(rs.getInt("BAID"));                  
				lossEventDetailsVb.setGrossSale(rs.getString("GROSSLOSS"));
				lossEventDetailsVb.setUnrealizedLoss(rs.getString("UNREALIZEDLOSS"));
				lossEventDetailsVb.setDirectRecoveries(rs.getString("DIRECTRECOVERIES"));         
				lossEventDetailsVb.setInsuranceRecoverId(rs.getInt("INSURANCECOVERID"));        
				lossEventDetailsVb.setInsuranceRecoveries(rs.getString("INSURANCERECOVERIES"));
				lossEventDetailsVb.setLossActId(rs.getInt("LOSSACTID"));     
				lossEventDetailsVb.setRemarks(rs.getString("REMARKS"));
				lossEventDetailsVb.setStatusNt(rs.getInt("LOSSEVENTDETAILS_STATUS_NT"));
				lossEventDetailsVb.setStatus(rs.getInt("LOSSEVENTDETAILS_STATUS"));
				lossEventDetailsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				lossEventDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				lossEventDetailsVb.setMaker(rs.getLong("MAKER"));
				lossEventDetailsVb.setVerifier(rs.getLong("VERIFIER"));
				lossEventDetailsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				lossEventDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
				lossEventDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return lossEventDetailsVb;
			}
		};
		return mapper;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LossEventDetailsVb lossEventDetailsVb = new LossEventDetailsVb();
				lossEventDetailsVb.setGroupId(rs.getInt("GROUPID"));
				lossEventDetailsVb.setId(rs.getInt("ID"));
				lossEventDetailsVb.setLossTypeId(rs.getInt("LOSSTYPEID"));
				lossEventDetailsVb.setDateOfOccurence(rs.getString("DATEOFOCCURRENCE"));
				lossEventDetailsVb.setStatusNt(rs.getInt("LOSSEVENTDETAILS_STATUS_NT"));
				lossEventDetailsVb.setStatus(rs.getInt("LOSSEVENTDETAILS_STATUS"));
				lossEventDetailsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				lossEventDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				lossEventDetailsVb.setMaker(rs.getLong("MAKER"));
				lossEventDetailsVb.setVerifier(rs.getLong("VERIFIER"));
				lossEventDetailsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				lossEventDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
				lossEventDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return lossEventDetailsVb;
			}
		};
		return mapper;
	}

	public List<LossEventDetailsVb> getQueryPopupResults(LossEventDetailsVb dObj){
		/*Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("SELECT TPEND.ID,TAPPR.GROUPID,TAPPR.LOSSTYPEID,Format(TAppr.DATEOFOCCURRENCE, 'DD-MM-RRRR') DATEOFOCCURRENCE,"+
			" TAppr.LOSSEVENTDETAILS_STATUS_NT, TAppr.LOSSEVENTDETAILS_STATUS," +
			" TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
			" Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
			" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION FROM LOSSEVENTDETAILS TAPPR ");*/
		
		
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT TAPPR.ID,TAPPR.GROUPID,TAPPR.LOSSTYPEID,Format(TAppr.DATEOFOCCURRENCE, 'DD-MM-RRRR') DATEOFOCCURRENCE,"+
			" TAppr.LOSSEVENTDETAILS_STATUS_NT, TAppr.LOSSEVENTDETAILS_STATUS," +
			" TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
			" Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
			" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION FROM LOSSEVENTDETAILS TAPPR ");
		try
		{
			if (dObj.getCountryId()!= -1)
			{
				params.addElement(new Integer(dObj.getCountryId()));
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRYID) = ?", strBufApprove);
			}
			if (dObj.getLegalEntityId()!= -1)
			{
				params.addElement(new Integer(dObj.getLegalEntityId()));
				CommonUtils.addToQuery("UPPER(TAppr.LEGALENTITYID) = ?", strBufApprove);
			}
			if (dObj.getRegionId()!= -1)
			{
				params.addElement(new Integer(dObj.getRegionId()));
				CommonUtils.addToQuery("UPPER(TAppr.REGIONID) = ?", strBufApprove);
			}
			if (dObj.getGroupId()!= -1)
			{
				params.addElement(new Integer(dObj.getGroupId()));
				CommonUtils.addToQuery("UPPER(TAppr.GROUPID) = ?", strBufApprove);
			}
			if (dObj.getLossTypeId()!= -1)
			{
				params.addElement(new Integer(dObj.getLossTypeId()));
				CommonUtils.addToQuery("UPPER(TAppr.LOSSTYPEID) = ?", strBufApprove);
			}
			if (dObj.getLossCatgId()!= -1)
			{
				params.addElement(new Integer(dObj.getLossCatgId()));
				CommonUtils.addToQuery("UPPER(TAppr.LOSSCATGID) = ?", strBufApprove);
			}
			/*if (dObj.getLossCatgSubId()!= -1)
			{
				params.addElement(new Integer(dObj.getLossCatgSubId()));
				CommonUtils.addToQuery("UPPER(TAppr.LOSSSUBCATGID) = ?", strBufApprove);
			}*/
			if (dObj.getIntBlid()!= -1)
			{
				params.addElement(new Integer(dObj.getIntBlid()));
				CommonUtils.addToQuery("UPPER(TAppr.INTBLID) = ?", strBufApprove);
			}
			if (dObj.getBslid()!= -1)
			{
				params.addElement(new Integer(dObj.getBslid()));
				CommonUtils.addToQuery("UPPER(TAppr.BSLID) = ?", strBufApprove);
			}
			if (dObj.getBaid()!= -1)
			{
				params.addElement(new Integer(dObj.getBaid()));
				CommonUtils.addToQuery("UPPER(TAppr.BAID) = ?", strBufApprove);
			}
			if (dObj.getLossActId()!= -1)
			{
				params.addElement(new Integer(dObj.getLossActId()));
				CommonUtils.addToQuery("UPPER(TAppr.LOSSACTID) = ?", strBufApprove);
			}
			if (dObj.getInsuranceRecoverId()!= -1)
			{
				params.addElement(new Integer(dObj.getInsuranceRecoverId()));
				CommonUtils.addToQuery("UPPER(TAppr.INSURANCECOVERID) = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getRemarks()))
			{
				params.addElement("%" + dObj.getRemarks().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REMARKS) like ?", strBufApprove);
			}
			
			
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}

		String orderBy = " Order By ID";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}
	public List<LossEventDetailsVb> getQueryResults(LossEventDetailsVb dObj, int intStatus){
		setServiceDefaults();
		List<LossEventDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("SELECT TAPPR.ID, TAPPR.GROUPID, TAPPR.REGIONID,TAPPR.COUNTRYID," +                
				  " TAPPR.LEGALENTITYID, TAPPR.LOSSTYPEID, Format(TAPPR.DATEOFOCCURRENCE, 'DD-MM-RRRR') DATEOFOCCURRENCE," +
				  " Format(TAPPR.DATEOFDISCOVERY, 'DD-MM-RRRR') DATEOFDISCOVERY, Format(TAPPR.DATEOFACCOUNTING, 'DD-MM-RRRR') DATEOFACCOUNTING, Format(TAPPR.DATEOFCONTINGENTLIABILITY, 'DD-MM-RRRR') DATEOFCONTINGENTLIABILITY," +
				  " Format(TAPPR.DATEOFSETTLEMENT, 'DD-MM-RRRR') DATEOFSETTLEMENT,Format(TAPPR.DATEOFFIRSTRISKTRANPAY, 'DD-MM-RRRR') DATEOFFIRSTRISKTRANPAY,Format(TAPPR.DATEOFLASTRISKTRANPAY, 'DD-MM-RRRR') DATEOFLASTRISKTRANPAY, " + 
				  " TAPPR.LOSSCATGID, TAPPR.LOSSSUBCATGID, TAPPR.INTBLID, TAPPR.BSLID," +
				  " TAPPR.BAID,TRIM(Format(TAPPR.GROSSLOSS,'9,999,999,999,999,999,999.999999')) AS GROSSLOSS , TRIM(Format(TAPPR.UNREALIZEDLOSS,'9,999,999,999,999,999,999.999999')) AS UNREALIZEDLOSS,  TRIM(Format(TAPPR.DIRECTRECOVERIES,'9,999,999,999,999,999,999.999999')) AS DIRECTRECOVERIES," +         
				  " TAPPR.INSURANCECOVERID, TAPPR.BAID,TRIM(Format(TAPPR.INSURANCERECOVERIES,'9,999,999,999,999,999,999.999999')) AS INSURANCERECOVERIES, TAPPR.LOSSACTID," +     
				  " TAPPR.REMARKS,TAppr.LOSSEVENTDETAILS_STATUS_NT, TAppr.LOSSEVENTDETAILS_STATUS," +
				  " TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
				  " Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				  " Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " + 
				  " FROM LOSSEVENTDETAILS TAPPR Where TAppr.ID = ? ");

		StringBuffer strQueryPend = new StringBuffer("SELECT TAPPR.ID, TAPPR.GROUPID, TAPPR.REGIONID,TAPPR.COUNTRYID," +                
				  "TAPPR.LEGALENTITYID, TAPPR.LOSSTYPEID, TAPPR.DATEOFOCCURRENCE," +
				  "TAPPR.DATEOFDISCOVERY, TAPPR.DATEOFACCOUNTING, TAPPR.DATEOFCONTINGENTLIABILITY," +
				  "TAPPR.DATEOFSETTLEMENT,TAPPR.DATEOFFIRSTRISKTRANPAY, TAPPR.DATEOFLASTRISKTRANPAY, " + 
				  "TAPPR.LOSSCATGID, TAPPR.LOSSSUBCATGID, TAPPR.INTBLID, TAPPR.BSLID," +
				  "TAPPR.BAID, TAPPR.GROSSLOSS, TAPPR.UNREALIZEDLOSS, TAPPR.DIRECTRECOVERIES," +         
				  "TAPPR.INSURANCECOVERID, TAPPR.INSURANCERECOVERIES, TAPPR.LOSSACTID," +     
				  "TAPPR.REMARKS " + 
				  "FROM LOSSEVENTDETAILS TAPPR Where TAppr.ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getId());	//[COUNTRY]
		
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
	public List<LossEventDetailsVb> getQueryResultsForReview(LossEventDetailsVb dObj, int intStatus){

		List<LossEventDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("SELECT TAPPR.ID, TAPPR.GROUPID, TAPPR.REGIONID,TAPPR.COUNTRYID," +                
				  " TAPPR.LEGALENTITYID, TAPPR.LOSSTYPEID, TAPPR.DATEOFOCCURRENCE," +
				  " TAPPR.DATEOFDISCOVERY, TAPPR.DATEOFACCOUNTING, TAPPR.DATEOFCONTINGENTLIABILITY," +
				  " TAPPR.DATEOFSETTLEMENT,TAPPR.DATEOFFIRSTRISKTRANPAY, TAPPR.DATEOFLASTRISKTRANPAY, " + 
				  " TAPPR.LOSSCATGID, TAPPR.LOSSSUBCATGID, TAPPR.INTBLID, TAPPR.BSLID," +
				  " TAPPR.BAID, TAPPR.GROSSLOSS, TAPPR.UNREALIZEDLOSS, TAPPR.DIRECTRECOVERIES," +         
				  " TAPPR.INSURANCECOVERID, TAPPR.INSURANCERECOVERIES, TAPPR.LOSSACTID," +     
				  " TAPPR.DATE_CREATION, TAPPR.DATE_LAST_MODIFIED, TAPPR.REMARKS,TAppr.LOSSEVENTDETAILS_STATUS_NT, TAppr.LOSSEVENTDETAILS_STATUS," +
				  " TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
				  " Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				  " Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " + 
				  " FROM LOSSEVENTDETAILS TAPPR Where TAppr.ID = ?");

		StringBuffer strQueryPend = new StringBuffer("SELECT TPEND.ID, TPEND.GROUPID, TPEND.REGIONID,TPEND.COUNTRYID," +                
				  " TPEND.LEGALENTITYID, TPEND.LOSSTYPEID, TPEND.DATEOFOCCURRENCE," +
				  " TPEND.DATEOFDISCOVERY, TPEND.DATEOFACCOUNTING, TPEND.DATEOFCONTINGENTLIABILITY," +
				  " TPEND.DATEOFSETTLEMENT,TPEND.DATEOFFIRSTRISKTRANPAY, TPEND.DATEOFLASTRISKTRANPAY, " + 
				  " TPEND.LOSSCATGID, TPEND.LOSSSUBCATGID, TPEND.INTBLID, TPEND.BSLID," +
				  " TPEND.BAID, TPEND.GROSSLOSS, TPEND.UNREALIZEDLOSS, TPEND.DIRECTRECOVERIES," +         
				  " TPEND.INSURANCECOVERID, TPEND.INSURANCERECOVERIES, TPEND.LOSSACTID," +     
				  " TPEND.DATE_CREATION, TPEND.DATE_LAST_MODIFIED, TPEND.REMARKS,TAppr.LOSSEVENTDETAILS_STATUS_NT, TAppr.LOSSEVENTDETAILS_STATUS," +
				  " TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
				  " Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				  " Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " + 
				  " FROM LOSSEVENTDETAILS_PEND TPEND Where TPEND.ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getId());	//[ID]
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
	protected List<LossEventDetailsVb> selectApprovedRecord(LossEventDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LossEventDetailsVb> doSelectPendingRecord(LossEventDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "LossEventDetails";
		serviceDesc = "Loss Event Details";
		tableName = "LOSSEVENTDETAILS";
		childTableName = "LOSSEVENTDETAILS"; 
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(LossEventDetailsVb records){return records.getStatus();}

	@Override
	protected void setStatus(LossEventDetailsVb vObject,int status){vObject.setStatus(status);}

	@Override
	protected int doInsertionAppr(LossEventDetailsVb vObject){
		String query = "Insert Into LOSSEVENTDETAILS(ID,GROUPID,REGIONID,COUNTRYID,LEGALENTITYID,LOSSTYPEID, "+     
				" DATEOFOCCURRENCE,DATEOFDISCOVERY,DATEOFACCOUNTING, "+        
				" DATEOFCONTINGENTLIABILITY,DATEOFSETTLEMENT,DATEOFFIRSTRISKTRANPAY,"+
				" DATEOFLASTRISKTRANPAY,LOSSCATGID,LOSSSUBCATGID,INTBLID,"+           
				" BSLID,BAID,GROSSLOSS,UNREALIZEDLOSS,DIRECTRECOVERIES, "+      
				" INSURANCECOVERID,INSURANCERECOVERIES,LOSSACTID,DATE_CREATION,"+                 
				" DATE_LAST_MODIFIED,REMARKS,GROUPID_NT,REGIONID_NT,COUNTRYID_NT,LEGALENTITYID_NT,LOSSTYPEID_NT,"+
				" INTBLID_NT,BSLID_NT,BAID_NT,INSURANCECOVERID_NT,LOSSACTID_NT,"+
				" RECORD_INDICATOR_NT, RECORD_INDICATOR,LOSSEVENTDETAILS_STATUS_NT,LOSSEVENTDETAILS_STATUS,"+
				" MAKER, VERIFIER, INTERNAL_STATUS)" +
				" VALUES(?,?,?,?,?,?,TO_DATE(?,'dd-MM-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,GetDate(),GetDate(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

		Object args[] = {vObject.getId(),vObject.getGroupId(), vObject.getRegionId(),
			 vObject.getCountryId(),vObject.getLegalEntityId(), vObject.getLossTypeId(),
			 vObject.getDateOfOccurence(),vObject.getDateOfDiscovery(),vObject.getDateOfAccounting(),
			 vObject.getDateOfContigentLiablity(),vObject.getDateOfContigentSettlement(),vObject.getDateOfFirstRiskTranPay(),
			 vObject.getDateOfLastRiskTranPay(),vObject.getLossCatgId(),vObject.getLossCatgSubId(), vObject.getIntBlid(),
			 vObject.getBslid(),vObject.getBaid(),vObject.getGrossSale(),
			 vObject.getUnrealizedLoss(),vObject.getDirectRecoveries(),vObject.getInsuranceRecoverId(),
			 vObject.getInsuranceRecoveries(),vObject.getLossActId(),vObject.getRemarks(),
			 vObject.getGroupIdNT(),vObject.getRegionIdNT(),vObject.getCountryIdNT(),
			 vObject.getLegalEntityIdNT(),vObject.getLossTypeIdNT(),vObject.getIntBlidNT(),
			 vObject.getBslidNT(),vObject.getBaidNT(),vObject.getInsuranceRecoverIdNT(),vObject.getLossActIdNT(),
			 vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
			 vObject.getStatusNt(),vObject.getStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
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
	@Override
	protected int doUpdateAppr(LossEventDetailsVb vObject){
		String query = "Update LOSSEVENTDETAILS Set GROUPID= ?,REGIONID= ?,COUNTRYID= ?,LEGALENTITYID= ?,LOSSTYPEID = ?, "+     
					" DATEOFOCCURRENCE= CONVERT(date, ?, 103),DATEOFDISCOVERY= CONVERT(date, ?, 103),DATEOFACCOUNTING = CONVERT(date, ?, 103) ,"+        
					" DATEOFCONTINGENTLIABILITY= CONVERT(date, ?, 103),DATEOFSETTLEMENT= CONVERT(date, ?, 103),DATEOFFIRSTRISKTRANPAY= CONVERT(date, ?, 103) ,"+
					" DATEOFLASTRISKTRANPAY= CONVERT(date, ?, 103),LOSSCATGID= ?,LOSSSUBCATGID= ?,INTBLID= ? ,"+           
					" BSLID= ?,BAID= ?,GROSSLOSS= ?,UNREALIZEDLOSS= ?,DIRECTRECOVERIES= ? ,"+         
					" INSURANCECOVERID= ?,INSURANCERECOVERIES= ?,LOSSACTID= ?,DATE_CREATION= GetDate() ,"+              
					" DATE_LAST_MODIFIED= GetDate(),REMARKS=?,"+
					" LOSSEVENTDETAILS_STATUS_NT = ?, LOSSEVENTDETAILS_STATUS = ?, "+
					" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ? "+
					" WHERE ID = ?";

		Object args[] = {vObject.getGroupId(), vObject.getRegionId(),vObject.getCountryId(), vObject.getLegalEntityId(),vObject.getLossTypeId(),			 
				 vObject.getDateOfOccurence(),vObject.getDateOfDiscovery(),vObject.getDateOfAccounting(),
				 vObject.getDateOfContigentLiablity(),vObject.getDateOfContigentSettlement(),vObject.getDateOfFirstRiskTranPay(),
				 vObject.getDateOfLastRiskTranPay(),vObject.getLossCatgId(),vObject.getLossCatgSubId(),vObject.getIntBlid(),
				 vObject.getBslid(),vObject.getBaid(),vObject.getGrossSale(), vObject.getUnrealizedLoss(),vObject.getDirectRecoveries(),
				 vObject.getInsuranceRecoverId(), vObject.getInsuranceRecoveries(),vObject.getLossActId(),vObject.getRemarks(),
				 vObject.getStatusNt(),vObject.getStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				 vObject.getVerifier(),vObject.getInternalStatus(),vObject.getId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(LossEventDetailsVb vObject){
		String query = "Update LOSSEVENTDETAILS SET LOSSEVENTDETAILS_STATUS = ? Where ID = ? " ;

		Object args[] = {vObject.getStatus(),vObject.getId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(LossEventDetailsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " LOSSEVENTCATEGORY:" + vObject.getTitle();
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
	public int getMaxOfId() throws DataAccessException {
		String sql = "SELECT MAX(ID) FROM LOSSEVENTDETAILS";
		int i = getJdbcTemplate().queryForInt(sql);
		return i;
	}
	@Override
	protected String getAuditString(LossEventDetailsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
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
		strAudit.append(vObject.getLossTypeIdNT());
		strAudit.append("!|#");
		strAudit.append(vObject.getLossTypeId());
		strAudit.append("!|#");
		strAudit.append(vObject.getDateOfOccurence());
		strAudit.append("!|#");
		strAudit.append(vObject.getDateOfDiscovery());
		strAudit.append("!|#");
		strAudit.append(vObject.getDateOfAccounting());
		strAudit.append("!|#");
		strAudit.append(vObject.getDateOfContigentLiablity());
		strAudit.append("!|#");
		strAudit.append(vObject.getDateOfContigentSettlement());
		strAudit.append("!|#");
		strAudit.append(vObject.getDateOfFirstRiskTranPay());
		strAudit.append("!|#");
		strAudit.append(vObject.getDateOfLastRiskTranPay());
		strAudit.append("!|#");
		strAudit.append(vObject.getLossCatgId());
		strAudit.append("!|#");
		strAudit.append(vObject.getLossCatgSubId());
		strAudit.append("!|#");
		strAudit.append(vObject.getIntBlidNT());
		strAudit.append("!|#");
		strAudit.append(vObject.getIntBlid());
		strAudit.append("!|#");
		strAudit.append(vObject.getBslidNT());
		strAudit.append("!|#");
		strAudit.append(vObject.getBslid());
		strAudit.append("!|#");
		strAudit.append(vObject.getBaidNT());
		strAudit.append("!|#");
		strAudit.append(vObject.getBaid());
		strAudit.append("!|#");
		strAudit.append(vObject.getGrossSale());
		strAudit.append("!|#");
		strAudit.append(vObject.getUnrealizedLoss());
		strAudit.append("!|#");
		strAudit.append(vObject.getDirectRecoveries());
		strAudit.append("!|#");
		strAudit.append(vObject.getInsuranceRecoverIdNT());
		strAudit.append("!|#");
		strAudit.append(vObject.getInsuranceRecoverId());
		strAudit.append("!|#");
		strAudit.append(vObject.getInsuranceRecoveries());
		strAudit.append("!|#");
		strAudit.append(vObject.getLossActIdNT());
		strAudit.append("!|#");
		strAudit.append(vObject.getLossActId());
		strAudit.append("!|#");
		strAudit.append(vObject.getRemarks());
		strAudit.append("!|#");
		strAudit.append(vObject.getStatusNt());
		strAudit.append("!|#");
		if(vObject.getStatus()== -1)
			vObject.setStatus(0);
		strAudit.append(vObject.getStatus());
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
	protected ExceptionCode doInsertApprRecordForNonTrans(LossEventDetailsVb vObject) throws RuntimeCustomException {
		List<LossEventDetailsVb> collTemp = null;
		LossEventDetailsVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation =Constants.ADD;		
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Try inserting the record
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		int maxValId  = 0;
		maxValId = getMaxOfId();	
		vObject.setId(maxValId + 1);
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, vObjectlocal);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(LossEventDetailsVb vObject) throws RuntimeCustomException  {
		List<LossEventDetailsVb> collTemp = null;
		LossEventDetailsVb vObjectlocal = null;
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
		vObjectlocal = ((ArrayList<LossEventDetailsVb>)collTemp).get(0);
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
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		exceptionCode = writeAuditLog(vObject, vObjectlocal);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(LossEventDetailsVb vObject) throws RuntimeCustomException {
		List<LossEventDetailsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		LossEventDetailsVb vObjectlocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		
		vObjectlocal = ((ArrayList<LossEventDetailsVb>)collTemp).get(0);
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		vObject.setStatus(Constants.PASSIVATE);
		retVal = doDeleteAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = writeAuditLog(null,vObject);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}
}
