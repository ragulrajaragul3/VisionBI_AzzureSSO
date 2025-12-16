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
import com.vision.vb.MenuVb;

public class MenuDao extends AbstractDao<MenuVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MenuVb menuVb = new MenuVb();
				menuVb.setMenuGroup(rs.getInt("MENU_GROUP"));
				return menuVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MenuVb menuVb = new MenuVb();
				menuVb.setMenuProgram(rs.getString("MENU_PROGRAM"));
				menuVb.setMenuName(rs.getString("MENU_NAME"));
				menuVb.setMenuSequence(rs.getInt("MENU_SEQUENCE"));
				menuVb.setParentSequence(rs.getInt("PARENT_SEQUENCE"));
				menuVb.setSeparator(rs.getString("SEPARATOR"));
				menuVb.setMenuGroupNt(rs.getInt("MENU_GROUP_NT"));
				menuVb.setMenuGroup(rs.getInt("MENU_GROUP"));
				menuVb.setMenuStatusNt(rs.getInt("MENU_STATUS_NT"));
				menuVb.setMenuStatus(rs.getInt("MENU_STATUS"));
				menuVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				menuVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				menuVb.setMaker(rs.getInt("MAKER"));
				menuVb.setVerifier(rs.getInt("VERIFIER"));
				menuVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				menuVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				menuVb.setDateCreation(rs.getString("DATE_CREATION"));
				return menuVb;
			}
		};
		return mapper;
	}

	public List<MenuVb> getQueryPopupResults(MenuVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.MENU_GROUP" + 
			" From VISION_MENU TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From VISION_MENU_PEND TPend Where " + 
			"TAppr.MENU_PROGRAM = TPend.MENU_PROGRAM " + 
			"And TAppr.MENU_GROUP = TPend.MENU_GROUP)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.MENU_GROUP" + 
			" From VISION_MENU_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getMenuProgram()))
			{
				params.addElement("%" + dObj.getMenuProgram().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MENU_PROGRAM) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MENU_PROGRAM) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMenuName()))
			{
				params.addElement("%" + dObj.getMenuName().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MENU_NAME) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MENU_NAME) like ?", strBufPending);
			}
			if (dObj.getMenuSequence()!=0  && ValidationUtil.isValid(dObj.getMenuSequence()))
			{
				params.addElement(dObj.getMenuSequence());
				CommonUtils.addToQuery("TAppr.MENU_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MENU_SEQUENCE = ?", strBufPending);
			}
			if (dObj.getParentSequence() != 0 && ValidationUtil.isValid(dObj.getParentSequence()))
			{
				params.addElement(dObj.getParentSequence());
				CommonUtils.addToQuery("TAppr.PARENT_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PARENT_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSeparator()) && !"-1".equalsIgnoreCase(dObj.getSeparator()))
			{
				params.addElement(dObj.getSeparator().toUpperCase());
				CommonUtils.addToQuery("UPPER(TAppr.SEPARATOR) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SEPARATOR) like ?", strBufPending);
			}
			if (dObj.getMenuGroup()!=-1)
			{
				params.addElement(dObj.getMenuGroup());
				CommonUtils.addToQuery("TAppr.MENU_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MENU_GROUP = ?", strBufPending);
			}
			if (dObj.getMenuStatus() != -1)
			{
				params.addElement(dObj.getMenuStatus());
				CommonUtils.addToQuery("TAppr.MENU_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MENU_STATUS = ?", strBufPending);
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

		String orderBy = " Order By MENU_GROUP";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<MenuVb> getQueryResults(MenuVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.MENU_PROGRAM,TAppr.MENU_NAME, " + 
			"TAppr.MENU_SEQUENCE,TAppr.PARENT_SEQUENCE,TAppr.SEPARATOR,TAppr.MENU_GROUP_NT,TAppr.MENU_GROUP, " + 
			"TAppr.MENU_STATUS_NT,TAppr.MENU_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From VISION_MENU TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From VISION_MENU_PEND TPend Where " + 
			"TAppr.MENU_PROGRAM = TPend.MENU_PROGRAM " + 
			"And TAppr.MENU_GROUP = TPend.MENU_GROUP)");

		StringBuffer strBufPending = new StringBuffer("Select TPend.MENU_PROGRAM,TPend.MENU_NAME, " + 
			"TPend.MENU_SEQUENCE,TPend.PARENT_SEQUENCE,TPend.SEPARATOR,TPend.MENU_GROUP_NT,TPend.MENU_GROUP, " + 
			"TPend.MENU_STATUS_NT,TPend.MENU_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From VISION_MENU_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getMenuProgram()))
			{
				params.addElement("%" + dObj.getMenuProgram().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MENU_PROGRAM) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MENU_PROGRAM) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMenuName()))
			{
				params.addElement("%" + dObj.getMenuName().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MENU_NAME) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MENU_NAME) like ?", strBufPending);
			}
			if (dObj.getMenuSequence()!=0  && ValidationUtil.isValid(dObj.getMenuSequence()))
			{
				params.addElement(dObj.getMenuSequence());
				CommonUtils.addToQuery("TAppr.MENU_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MENU_SEQUENCE = ?", strBufPending);
			}
			if (dObj.getParentSequence() != 0 && ValidationUtil.isValid(dObj.getParentSequence()))
			{
				params.addElement(dObj.getParentSequence());
				CommonUtils.addToQuery("TAppr.PARENT_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PARENT_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSeparator()) && !"-1".equalsIgnoreCase(dObj.getSeparator()))
			{
				params.addElement(dObj.getSeparator().toUpperCase());
				CommonUtils.addToQuery("UPPER(TAppr.SEPARATOR) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SEPARATOR) like ?", strBufPending);
			}
			if (dObj.getMenuGroup()!=-1)
			{
				params.addElement(dObj.getMenuGroup());
				CommonUtils.addToQuery("TAppr.MENU_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MENU_GROUP = ?", strBufPending);
			}
			if (dObj.getMenuStatus() != -1)
			{
				params.addElement(dObj.getMenuStatus());
				CommonUtils.addToQuery("TAppr.MENU_STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MENU_STATUS like ?", strBufPending);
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

			String orderBy = " Order By MENU_GROUP, MENU_SEQUENCE, MENU_PROGRAM";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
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
	}

	public List<MenuVb> getQueryResultsForReview(MenuVb dObj, int intStatus){

		List<MenuVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MENU_PROGRAM,TAppr.MENU_NAME, " + 
			"TAppr.MENU_SEQUENCE,TAppr.PARENT_SEQUENCE,TAppr.SEPARATOR,TAppr.MENU_GROUP_NT,TAppr.MENU_GROUP, " + 
			"TAppr.MENU_STATUS_NT,TAppr.MENU_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From VISION_MENU TAppr " + 
			"Where TAppr.MENU_PROGRAM = ?  And TAppr.MENU_GROUP = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.MENU_PROGRAM,TPend.MENU_NAME, " + 
			"TPend.MENU_SEQUENCE,TPend.PARENT_SEQUENCE,TPend.SEPARATOR,TPend.MENU_GROUP_NT,TPend.MENU_GROUP, " + 
			"TPend.MENU_STATUS_NT,TPend.MENU_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From VISION_MENU_PEND TPend " + 
			"Where TPend.MENU_PROGRAM = ?  And TPend.MENU_GROUP = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMenuProgram());	//[MENU_PROGRAM]
		objParams[1] = new Integer(dObj.getMenuGroup());	//[MENU_GROUP]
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
	protected List<MenuVb> selectApprovedRecord(MenuVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MenuVb> doSelectPendingRecord(MenuVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "Menu";
		serviceDesc = CommonUtils.getResourceManger().getString("menu");
		tableName = "VISION_MENU";
		childTableName = "VISION_MENU";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(MenuVb records){return records.getMenuStatus();}

	@Override
	protected void setStatus(MenuVb vObject,int status){vObject.setMenuStatus(status);}

	@Override
	protected int doInsertionAppr(MenuVb vObject){
		String query = "Insert Into VISION_MENU( " + 
		"MENU_PROGRAM, MENU_NAME, MENU_SEQUENCE, PARENT_SEQUENCE, SEPARATOR, MENU_GROUP_NT, " + 
			" MENU_GROUP, MENU_STATUS_NT, MENU_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMenuProgram(), vObject.getMenuName(), vObject.getMenuSequence(),
			 vObject.getParentSequence(), vObject.getSeparator(), vObject.getMenuGroupNt(), vObject.getMenuGroup(),
			 vObject.getMenuStatusNt(), vObject.getMenuStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MenuVb vObject){
		String query = "Insert Into VISION_MENU_PEND( " + 
		"MENU_PROGRAM, MENU_NAME, MENU_SEQUENCE, PARENT_SEQUENCE, SEPARATOR, MENU_GROUP_NT, " + 
			" MENU_GROUP, MENU_STATUS_NT, MENU_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMenuProgram(), vObject.getMenuName(), vObject.getMenuSequence(),
			 vObject.getParentSequence(), vObject.getSeparator(), vObject.getMenuGroupNt(), vObject.getMenuGroup(),
			 vObject.getMenuStatusNt(), vObject.getMenuStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(MenuVb vObject){
		String query = "Insert Into VISION_MENU_PEND( " + 
		"MENU_PROGRAM, MENU_NAME, MENU_SEQUENCE, PARENT_SEQUENCE, SEPARATOR, MENU_GROUP_NT, " + 
			" MENU_GROUP, MENU_STATUS_NT, MENU_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getMenuProgram(), vObject.getMenuName(), vObject.getMenuSequence(), 
			 vObject.getParentSequence(), vObject.getSeparator(), vObject.getMenuGroupNt(), vObject.getMenuGroup(), 
			 vObject.getMenuStatusNt(), vObject.getMenuStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(MenuVb vObject){
		String query = "Update VISION_MENU Set " + 
		"MENU_NAME = ?, MENU_SEQUENCE = ?, PARENT_SEQUENCE = ?, SEPARATOR = ?, MENU_GROUP_NT = ?, " + 
		" MENU_STATUS_NT = ?, MENU_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " + 
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MENU_PROGRAM = ? " +
		" And MENU_GROUP = ? ";

		Object args[] = {vObject.getMenuName(), vObject.getMenuSequence(), vObject.getParentSequence(),
		 vObject.getSeparator(), vObject.getMenuGroupNt(), vObject.getMenuStatusNt(), vObject.getMenuStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMenuProgram(), 
		vObject.getMenuGroup()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MenuVb vObject){
		String query = "Update VISION_MENU_PEND Set " + 
		"MENU_NAME = ?, MENU_SEQUENCE = ?, PARENT_SEQUENCE = ?, SEPARATOR = ?, MENU_GROUP_NT = ?," +
		"MENU_STATUS_NT = ?, MENU_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MENU_PROGRAM = ? " +
		" And MENU_GROUP = ? ";

		Object args[] = {vObject.getMenuName(), vObject.getMenuSequence(), vObject.getParentSequence(), 
		 vObject.getSeparator(), vObject.getMenuGroupNt(), vObject.getMenuStatusNt(), vObject.getMenuStatus(),  
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),  
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMenuProgram(), 
		vObject.getMenuGroup()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MenuVb vObject){
		String query = "Delete From VISION_MENU Where " + 
		"MENU_PROGRAM = ? And " + 
		"MENU_GROUP = ? " ;

		Object args[] = {vObject.getMenuProgram(), vObject.getMenuGroup()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MenuVb vObject){
		String query = "Delete From VISION_MENU_PEND Where " + 
		"MENU_PROGRAM = ? And " + 
		"MENU_GROUP = ? " ;

		Object args[] = {vObject.getMenuProgram(), vObject.getMenuGroup()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(MenuVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " MENU_PROGRAM:" + vObject.getMenuProgram();
			strErrMsg =  strErrMsg + " MENU_GROUP:" + vObject.getMenuGroup();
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
	protected String getAuditString(MenuVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getMenuProgram() != null)
				strAudit.append(vObject.getMenuProgram().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMenuName() != null)
				strAudit.append(vObject.getMenuName().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMenuSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getParentSequence());
			strAudit.append("!|#");
			if(vObject.getSeparator() != null)
				strAudit.append(vObject.getSeparator().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMenuGroupNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMenuGroup());
			strAudit.append("!|#");
			strAudit.append(vObject.getMenuStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMenuStatus());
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

}
