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
import com.vision.vb.OucLevelVb;
import com.vision.vb.OucLevelsVb;

public class OucLevelsDao extends AbstractDao<OucLevelsVb>{
	private OucLevel01Dao oucLevel01Dao;
	private OucLevel02Dao oucLevel02Dao;
	private OucLevel03Dao oucLevel03Dao;
	private OucLevel04Dao oucLevel04Dao;	
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				OucLevelVb level01Vb = new OucLevelVb();
				level01Vb.setOucCurrentLevel(rs.getString("Ouc_Level_01"));
				level01Vb.setOucCurrentLevelDesc(rs.getString("OUC_ATTR_DESC"));
				level01Vb.setOucNextLevel(rs.getString("Ouc_Level_02"));
				return level01Vb;
			}
		};
		return mapper;
	}	
	public List<OucLevelsVb> getQueryPopupResults(OucLevelsVb dObj){
		OucLevelVb level01Vb = dObj.getOucLevel01Vb();
		String level01PendCheck ="";
		Vector<Object> vect = new Vector<Object>();
		StringBuffer StrBufAppr = new StringBuffer("Select P1.Ouc_Level_01, P6.Ouc_Att_Description OUC_ATTR_DESC, P1.Ouc_Level_02"+ 
				" from Ouc_Level_01 P1, Ouc_Level_02 P2 , Ouc_Attributes P6 " +
				" Where P1.Ouc_Level_02 = P2.Ouc_Level_02"+
				" and   P1.Ouc_Level_01 = P6.Ouc_Attribute"+
				" and   P6.Ouc_Attribute_Level = 1");
		StringBuffer StrBufPend = new StringBuffer("Select P1.Ouc_Level_01, P6.Ouc_Att_Description OUC_ATTR_DESC, P1.Ouc_Level_02"+ 
				" from Ouc_Level_01_Pend P1, Ouc_Level_02_Pend P2,  Ouc_Attributes P6 " +
				" Where P1.Ouc_Level_01 = P6.Ouc_Attribute" +
				" and   P6.Ouc_Attribute_Level = 1");

	    StringBuffer  oucLevel01Pend1 = new StringBuffer("Select ISNULL(L1.Ouc_Level_01,P1.Ouc_Level_01) OUC_LEVEL_01, P6.Ouc_Att_Description OUC_ATTR_DESC, "
			         +"  ISNULL(L1.Ouc_Level_02,P1.Ouc_Level_02) OUC_LEVEL_02  from (Select * from Ouc_Level_01");
	               
	    String  oucLevel01PendAdd = (" ) P1 full outer join (Select * from Ouc_Level_01_pend ");
	    StringBuffer  oucLevel01Pend2= new StringBuffer(" ) L1 on (p1.ouc_level_01 = l1.ouc_level_01), Ouc_Attributes P6 "     
			         + " Where  ISNULL(L1.Ouc_Level_01,P1.Ouc_Level_01) = P6.Ouc_Attribute and   P6.Ouc_Attribute_Level = 1");	
	    String orderBy=" Order By OUC_LEVEL_01 ";
		try
		{
			logger.info("Forming Dynamic query ");

			if (ValidationUtil.isValid(level01Vb.getOucCurrentLevel())  && level01Vb.getRecordIndicator() != 2)
			{
				vect.addElement("%"+level01Vb.getOucCurrentLevel()+"%");
				StrBufAppr.append(" AND P1.OUC_LEVEL_01 LIKE ?");
				StrBufPend.append(" AND P1.OUC_LEVEL_01 LIKE ?");
				oucLevel01Pend1.append(" where OUC_LEVEL_01 LIKE ?");
				oucLevel01Pend1.append(oucLevel01PendAdd);
				oucLevel01Pend1.append(" where OUC_LEVEL_01 LIKE ?");
				oucLevel01Pend1.append(oucLevel01Pend2);
			}
			if (ValidationUtil.isValid(level01Vb.getOucCurrentLevel())  && level01Vb.getRecordIndicator() == 2)
			{
				vect.addElement("%"+level01Vb.getOucCurrentLevel()+"%");
				StrBufAppr.append(" AND P1.OUC_LEVEL_01 LIKE ?");
				StrBufPend.append(" AND P1.OUC_LEVEL_01 LIKE ?");
			}

			if (level01Vb.getOucLevelStatus() != -1 && "".equalsIgnoreCase(level01Vb.getOucCurrentLevel()))
			{
				vect.addElement(new Integer(level01Vb.getOucLevelStatus()));
				StrBufAppr.append(" AND P1.OUC_LEVEL_STATUS = ?");
				StrBufPend.append(" AND P1.OUC_LEVEL_STATUS = ?");
			}
			
			if (level01Vb.getRecordIndicator() != -1 && "".equalsIgnoreCase(level01Vb.getOucCurrentLevel()))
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
			if(level01Vb.isVerificationRequired() && !"".equalsIgnoreCase(level01Vb.getOucCurrentLevel()) && level01Vb.getRecordIndicator() != 2 )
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
			return getQueryPopupResults(dObj,new StringBuffer(), oucLevel01Pend1, new String(), orderBy, vect, getQueryPopupMapper());
		}    
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(OucLevelsVb vObject,int level) {
		try {
			if(level == 1)
				getOucLevel01Dao().deleteUplRecord(vObject.getOucLevel01Vb());
			if(level == 2)
				getOucLevel02Dao().deleteUplRecord(vObject.getOucLevel02Vb());
			if(level == 3)
				getOucLevel03Dao().deleteUplRecord(vObject.getOucLevel03Vb());
			if(level == 4)
				getOucLevel04Dao().deleteUplRecord(vObject.getOucLevel04Vb());
		}catch(Exception ex){
			//Do nothing
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(OucLevelsVb vObject,int level) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			if(level == 1)
				retVal = getOucLevel01Dao().doInsertionUpl(vObject.getOucLevel01Vb());
			if(level == 2)
				retVal = getOucLevel02Dao().doInsertionUpl(vObject.getOucLevel02Vb());
			if(level == 3)
				retVal = getOucLevel03Dao().doInsertionUpl(vObject.getOucLevel03Vb());
			if(level == 4)
				retVal = getOucLevel04Dao().doInsertionUpl(vObject.getOucLevel04Vb());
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
	public OucLevel01Dao getOucLevel01Dao() {
		return oucLevel01Dao;
	}
	public void setOucLevel01Dao(OucLevel01Dao oucLevel01Dao) {
		this.oucLevel01Dao = oucLevel01Dao;
	}
	public OucLevel02Dao getOucLevel02Dao() {
		return oucLevel02Dao;
	}
	public void setOucLevel02Dao(OucLevel02Dao oucLevel02Dao) {
		this.oucLevel02Dao = oucLevel02Dao;
	}
	public OucLevel03Dao getOucLevel03Dao() {
		return oucLevel03Dao;
	}
	public void setOucLevel03Dao(OucLevel03Dao oucLevel03Dao) {
		this.oucLevel03Dao = oucLevel03Dao;
	}
	public OucLevel04Dao getOucLevel04Dao() {
		return oucLevel04Dao;
	}
	public void setOucLevel04Dao(OucLevel04Dao oucLevel04Dao) {
		this.oucLevel04Dao = oucLevel04Dao;
	}
}
