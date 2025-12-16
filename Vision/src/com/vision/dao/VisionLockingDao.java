package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.VisionLockingVb;

public class VisionLockingDao extends AbstractDao<VisionLockingVb>{
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VisionLockingVb visionLockingVb = new VisionLockingVb();
				visionLockingVb.setTableName(rs.getString("TABLE_NAME"));
				visionLockingVb.setServiceName(rs.getString("SERVICE_NAME"));
				visionLockingVb.setBuildModule(rs.getString("BUILD_MODULE"));
				visionLockingVb.setCountry(rs.getString("COUNTRY"));
				visionLockingVb.setLeBook(rs.getString("LE_BOOK"));
				visionLockingVb.setLockStatus(rs.getString("LOCK_STATUS"));
				return visionLockingVb;
			}
		};
		return mapper;
	}
	
	public List<VisionLockingVb> getQueryResults(VisionLockingVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		dObj.setMaxRecords(50);
		StringBuffer strBufApprove = new StringBuffer(" Select TAppr.TABLE_NAME, TAppr.SERVICE_NAME, TAppr.BUILD_MODULE, TAppr.COUNTRY," +
		"TAppr.LE_BOOK, TAppr.LOCK_STATUS From VISION_LOCKING TAppr ");

		try
		{
			if (ValidationUtil.isValid(dObj.getLockStatus()) && !"-1".equalsIgnoreCase(dObj.getLockStatus()))
			{
				params.addElement(dObj.getLockStatus());
				CommonUtils.addToQuery("TAppr.LOCK_STATUS = ?", strBufApprove);
			}

			//check if the column [TABLE_NAME] should be included in the query
			if (ValidationUtil.isValid(dObj.getTableName()))
			{
				params.addElement("%" + dObj.getTableName() + "%");
				CommonUtils.addToQuery("TAppr.TABLE_NAME LIKE ?", strBufApprove);
			}

			//check if the column [SERVICE_NAME] should be included in the query
			if (ValidationUtil.isValid(dObj.getServiceName()))
			{
				params.addElement("%" + dObj.getServiceName() + "%");
				CommonUtils.addToQuery("TAppr.SERVICE_NAME LIKE ?", strBufApprove);
			}

			//check if the column [BUILD_MODULE] should be included in the query
			if (ValidationUtil.isValid(dObj.getBuildModule()))
			{
				params.addElement("%" + dObj.getBuildModule() + "%");
				CommonUtils.addToQuery("TAppr.BUILD_MODULE LIKE ?", strBufApprove);
			}

			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry() + "%");
				CommonUtils.addToQuery("TAppr.COUNTRY LIKE ?", strBufApprove);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook() + "%");
				CommonUtils.addToQuery("TAppr.LE_BOOK LIKE ?", strBufApprove);
			}

			String orderBy = " Order By TABLE_NAME, SERVICE_NAME, BUILD_MODULE, COUNTRY, LE_BOOK";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	@Override
	protected int doUpdateAppr(VisionLockingVb vObject){
		String query = "Update VISION_LOCKING Set " + 
		"LOCK_STATUS = ? " + 
		"Where TABLE_NAME = ? and SERVICE_NAME = ? AND BUILD_MODULE = ? AND COUNTRY = ? AND LE_BOOK = ? ";

		Object args[] = {vObject.getLockStatus(), vObject.getTableName(), vObject.getServiceName(),
		 vObject.getBuildModule(), vObject.getCountry(), vObject.getLeBook()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected List<VisionLockingVb> selectApprovedRecord(VisionLockingVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	public List<VisionLockingVb> getQueryResultsForReview(VisionLockingVb dObj, int intStatus){
		dObj.setVerificationRequired(false);
		List<VisionLockingVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer(" Select TAppr.TABLE_NAME, TAppr.SERVICE_NAME, TAppr.BUILD_MODULE, TAppr.COUNTRY," +
		"TAppr.LE_BOOK, TAppr.LOCK_STATUS From VISION_LOCKING TAppr " + 
		"Where TAppr.TABLE_NAME = ? and TAppr.SERVICE_NAME = ? AND TAppr.BUILD_MODULE = ? AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getTableName());
		objParams[1] = new String(dObj.getServiceName());
		objParams[2] = new String(dObj.getBuildModule());
		objParams[3] = new String(dObj.getCountry());
		objParams[4] = new String(dObj.getLeBook());
		
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(VisionLockingVb vObject) throws RuntimeCustomException  {
		List<VisionLockingVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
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
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "VisionLocking";
		serviceDesc = CommonUtils.getResourceManger().getString("VisionLocking");
		tableName = "VISION_LOCKING";
		childTableName = "VISION_LOCKING";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
}
