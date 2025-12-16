package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;
import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.CustomersVb;
import com.vision.vb.MgtBalancesVb;
import com.vision.vb.MgtDetailsVb;
import com.vision.vb.MgtHeadersVb;
import com.vision.vb.OucCodesVb;

public class MgtDetailsDao extends AbstractDao<MgtDetailsVb> {
	private CustomersDao customersDao;
	private OucCodesDao oucCodesDao;
	private MgtBalancesDao mgtBalancesDao;
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "MgtDetails";
		serviceDesc = CommonUtils.getResourceManger().getString("mgtDetails");
		tableName = "MGT_HEADERS";
		childTableName = "MGT_DETAILS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws java.sql.SQLException {
				MgtDetailsVb mgtDetailsVb = new MgtDetailsVb();
				mgtDetailsVb.setYear(rs.getString("YEAR"));
				mgtDetailsVb.setMgtReference(rs.getString("MGT_REFERENCE"));
				mgtDetailsVb.setMaSequence(rs.getString("MA_SEQUENCE"));
				mgtDetailsVb.setVisionOuc(rs.getString("VISION_OUC"));
				mgtDetailsVb.setMrlLine(rs.getString("MRL_LINE"));
				if(rs.getString("COUNTRY")!=null)
					mgtDetailsVb.setCountry(rs.getString("COUNTRY"));
				else
					mgtDetailsVb.setCountry("");
				if(rs.getString("LE_BOOK")!=null)
					mgtDetailsVb.setLeBook(rs.getString("LE_BOOK"));
				else
					mgtDetailsVb.setLeBook("");
				mgtDetailsVb.setContractId(rs.getString("CONTRACT_ID"));
				mgtDetailsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				mgtDetailsVb.setVisionSbu(rs.getString("VISION_SBU"));
				mgtDetailsVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				mgtDetailsVb.setProduct(rs.getString("PRODUCT"));
				mgtDetailsVb.setMisCurrency(rs.getString("MIS_CURRENCY"));
				if(rs.getString("OFFSET_SEQUENCE")!=null)
					mgtDetailsVb.setOffsetSequence(rs.getString("OFFSET_SEQUENCE"));
				else
					mgtDetailsVb.setOffsetSequence("");
				mgtDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				if(rs.getString("MA_INPUT_TYPE")!=null)
					mgtDetailsVb.setMaInputType(rs.getString("MA_INPUT_TYPE"));
				else
					mgtDetailsVb.setMaInputType("");
				mgtDetailsVb.setMaker(rs.getInt("MAKER"));
				mgtDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				if(ValidationUtil.isValid(rs.getString("BAL_TYPE"))){
					mgtDetailsVb.setBalTypes(Arrays.asList(rs.getString("BAL_TYPE").split(",")));
				}
				mgtDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mgtDetailsVb;
			}
		};
		return mapper;
	}
	protected RowMapper getPgnRowMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws java.sql.SQLException {
				MgtDetailsVb mgtDetailsVb = new MgtDetailsVb();
				mgtDetailsVb.setActionId(rs.getString("ACTION_ID"));
				mgtDetailsVb.setYear(rs.getString("YEAR"));
				mgtDetailsVb.setMgtReference(rs.getString("MGT_REFERENCE"));
				mgtDetailsVb.setMaSequence(rs.getString("MA_SEQUENCE"));
				mgtDetailsVb.setVisionOuc(rs.getString("VISION_OUC"));
				mgtDetailsVb.setMrlLine(rs.getString("MRL_LINE"));
				mgtDetailsVb.setCountry(rs.getString("COUNTRY"));
				mgtDetailsVb.setLeBook(rs.getString("LE_BOOK"));
				mgtDetailsVb.setContractId(rs.getString("CONTRACT_ID"));
				mgtDetailsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				mgtDetailsVb.setVisionSbu(rs.getString("VISION_SBU"));
				mgtDetailsVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				mgtDetailsVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				mgtDetailsVb.setProduct(rs.getString("PRODUCT"));
				mgtDetailsVb.setMisCurrency(rs.getString("MIS_CURRENCY"));
				if(rs.getString("OFFSET_SEQUENCE")!=null)
					mgtDetailsVb.setOffsetSequence(rs.getString("OFFSET_SEQUENCE"));
				else
					mgtDetailsVb.setOffsetSequence("");
				
				if(rs.getString("MA_INPUT_TYPE")!=null)
					mgtDetailsVb.setMaInputType(rs.getString("MA_INPUT_TYPE"));
				else
					mgtDetailsVb.setMaInputType("");
				mgtDetailsVb.setMaker(rs.getInt("MAKER"));
				mgtDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mgtDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mgtDetailsVb;
			}
		};
		return mapper;
	}
	protected RowMapper getKeyFieldsMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws java.sql.SQLException {
				MgtDetailsVb mgtDetailsVb = new MgtDetailsVb();
				mgtDetailsVb.setYear(rs.getString("YEAR"));
				mgtDetailsVb.setMgtReference(rs.getString("MGT_REFERENCE"));
				mgtDetailsVb.setMaSequence(rs.getString("MA_SEQUENCE"));
				return mgtDetailsVb;
			}
		};
		return mapper;
	}
	public List<MgtDetailsVb> getQueryResults(MgtDetailsVb dObj, int intStatus)
	{
		setServiceDefaults();
		Vector vect = new Vector();
		StringBuffer strBufApprove = new StringBuffer("SELECT TAppr.YEAR,TAppr.MGT_REFERENCE, TAppr.MA_SEQUENCE, TAppr.VISION_OUC, TAppr.VISION_SBU, TAppr.MRL_LINE,"+ 
				" (SELECT ISNULL(CAST(max(fci.A) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.B) IS NOT NULL THEN ',' ELSE NULL END, '')"+
				" + ISNULL(CAST(max(fci.B) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.C) IS NOT NULL THEN ',' ELSE NULL"+
				" END, '') + ISNULL(CAST(max(fci.C) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.D) IS NOT NULL THEN ',' ELSE NULL"+
				" END, '') + ISNULL(CAST(max(fci.D) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.E) IS NOT NULL THEN ',' ELSE NULL"+
				" END, '') + ISNULL(CAST(max(fci.E) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.F) IS NOT NULL THEN ',' ELSE NULL"+
				" END, '') + ISNULL(CAST(max(fci.F) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.G) IS NOT NULL THEN ',' ELSE NULL"+
				" END, '') + ISNULL(CAST(max(fci.G) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.H) IS NOT NULL THEN ',' ELSE NULL"+
				" END, '') + ISNULL(CAST(max(fci.H) AS nvarchar(max)), '') AS CAT FROM "+
				" (SELECT TOP 9223372036854775807 fci.MRL_LINE, fci.RECID, CASE WHEN fci.RECID = 1 THEN CAST(fci.BAL_TYPE AS varchar(max))"+
				" ELSE NULL END AS A, "+
				" CASE WHEN fci.RECID = 2 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS B,"+ 
				" CASE WHEN fci.RECID = 3 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS C, "+
				" CASE WHEN fci.RECID = 4 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS D, "+
				" CASE WHEN fci.RECID = 5 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS E, "+
				" CASE WHEN fci.RECID = 6 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS F, "+
				" CASE WHEN fci.RECID = 7 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS G, "+
				" CASE WHEN fci.RECID = 8 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS H"+
				" FROM (SELECT MRL_BALANCE_TYPES.MRL_LINE, MRL_BALANCE_TYPES.BAL_TYPE, row_number() OVER(PARTITION BY MRL_BALANCE_TYPES.MRL_LINE"+
				" ORDER BY MRL_BALANCE_TYPES.BAL_TYPE) AS RECID FROM MRL_BALANCE_TYPES )  AS fci GROUP BY fci.MRL_LINE, "+
				" fci.RECID, fci.BAL_TYPE ORDER BY 2 )  AS fci WHERE fci.MRL_LINE = TAppr.MRL_LINE GROUP BY fci.MRL_LINE ) AS BAL_TYPE,"+ 
				" TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.CUSTOMER_ID, TAppr.CONTRACT_ID, TAppr.PRODUCT, TAppr.MIS_CURRENCY,TAppr.ACCOUNT_OFFICER,"+ 
				" TAppr.OFFSET_SEQUENCE, TAppr.MA_INPUT_TYPE, TAppr.MAKER, 0 AS RECORD_INDICATOR, "+
				" Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') AS DATE_LAST_MODIFIED, "+
				" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') AS DATE_CREATION"+
				" FROM MGT_DETAILS  AS TAppr WHERE NOT EXISTS "+
				" (SELECT 'X' AS expr FROM MGT_DETAILS_PEND  AS TPend WHERE TPend.YEAR = TAppr.YEAR AND TPend.MGT_REFERENCE = TAppr.MGT_REFERENCE AND"+ 
				" TPend.MA_SEQUENCE = TAppr.MA_SEQUENCE ) AND NOT EXISTS (SELECT 'X' AS expr"+
				" FROM MGT_DETAILS_PGN  AS TPgn WHERE TPgn.YEAR = TAppr.YEAR AND TPgn.MGT_REFERENCE = TAppr.MGT_REFERENCE AND"+ 
				" TPgn.MA_SEQUENCE = TAppr.MA_SEQUENCE AND TPgn.ACTION_ID = ?) ");
		
		StringBuffer strBufPending = new StringBuffer("SELECT TPend.YEAR, TPend.MGT_REFERENCE, TPend.MA_SEQUENCE, TPend.VISION_OUC, TPend.VISION_SBU, "+
				" TPend.MRL_LINE, (SELECT ISNULL(CAST(max(fci.A) AS nvarchar(max)), '') + ISNULL("+
				" CASE WHEN max(fci.B) IS NOT NULL THEN ','  ELSE NULL END, '') + ISNULL(CAST(max(fci.B) AS nvarchar(max)), '')"+
				" + ISNULL(CASE WHEN max(fci.C) IS NOT NULL THEN ',' ELSE NULL END, '') + ISNULL(CAST(max(fci.C) AS nvarchar(max)), '')"+
				" + ISNULL(CASE WHEN max(fci.D) IS NOT NULL THEN ',' ELSE NULL END, '') + ISNULL(CAST(max(fci.D) AS nvarchar(max)), '')"+
				" + ISNULL(CASE WHEN max(fci.E) IS NOT NULL THEN ',' ELSE NULL END, '') + ISNULL(CAST(max(fci.E) AS nvarchar(max)), '')"+
				" + ISNULL(CASE WHEN max(fci.F) IS NOT NULL THEN ',' ELSE NULL END, '') + ISNULL(CAST(max(fci.F) AS nvarchar(max)), '')"+
				" + ISNULL(CASE WHEN max(fci.G) IS NOT NULL THEN ',' ELSE NULL END, '') + ISNULL(CAST(max(fci.G) AS nvarchar(max)), '')"+
				" + ISNULL(CASE WHEN max(fci.H) IS NOT NULL THEN ',' ELSE NULL END, '') + ISNULL(CAST(max(fci.H) AS nvarchar(max)), '') AS CAT"+
				" FROM (SELECT TOP 9223372036854775807 fci.MRL_LINE, fci.RECID, "+
				" CASE WHEN fci.RECID = 1 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS A,"+ 
				" CASE WHEN fci.RECID = 2 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS B, "+
				" CASE WHEN fci.RECID = 3 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS C, "+
				" CASE WHEN fci.RECID = 4 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS D, "+
				" CASE WHEN fci.RECID = 5 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS E, "+
				" CASE WHEN fci.RECID = 6 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS F, "+
				" CASE WHEN fci.RECID = 7 THEN CAST(fci.BAL_TYPE AS varchar(max))	ELSE NULL END AS G,"+
				" CASE WHEN fci.RECID = 8 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS H"+
				" FROM (SELECT MRL_BALANCE_TYPES.MRL_LINE, MRL_BALANCE_TYPES.BAL_TYPE, "+
				" row_number() OVER(PARTITION BY MRL_BALANCE_TYPES.MRL_LINE ORDER BY MRL_BALANCE_TYPES.BAL_TYPE) AS RECID"+
				" FROM MRL_BALANCE_TYPES)  AS fci GROUP BY fci.MRL_LINE, fci.RECID, fci.BAL_TYPE ORDER BY 2"+
				" )  AS fci WHERE fci.MRL_LINE = TPend.MRL_LINE GROUP BY fci.MRL_LINE ) AS BAL_TYPE,  TPend.COUNTRY,"+ 
				" TPend.LE_BOOK, TPend.CUSTOMER_ID, TPend.CONTRACT_ID, TPend.PRODUCT, TPend.MIS_CURRENCY, TPend.ACCOUNT_OFFICER,"+ 
				" TPend.OFFSET_SEQUENCE, TPend.MA_INPUT_TYPE, TPend.MAKER, CASE WHEN (SELECT count_big(1) AS expr"+
				" FROM MGT_DETAILS WHERE MGT_DETAILS.YEAR = TPend.YEAR AND MGT_DETAILS.MGT_REFERENCE = TPend.MGT_REFERENCE AND"+ 
				" MGT_DETAILS.MA_SEQUENCE = TPend.MA_SEQUENCE ) = 1 THEN 1 ELSE 2 END AS RECORD_INDICATOR, "+
				" FORMAT(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') AS DATE_LAST_MODIFIED, "+
				" FORMAT(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') AS DATE_CREATION"+
				" FROM MGT_DETAILS_PEND  AS TPend WHERE NOT EXISTS (SELECT 'X' AS expr FROM MGT_DETAILS_PGN  AS TPgn"+
				" WHERE TPgn.YEAR = TPend.YEAR AND TPgn.MGT_REFERENCE = TPend.MGT_REFERENCE AND TPend.MA_SEQUENCE = TPgn.MA_SEQUENCE AND TPgn.ACTION_ID = ? ) ");
		
		StringBuffer strBufferPgn = new StringBuffer("SELECT TPGN.YEAR, TPGN.MGT_REFERENCE, TPGN.MA_SEQUENCE, TPGN.VISION_OUC, TPGN.VISION_SBU, TPGN.MRL_LINE, "+
				" (SELECT ISNULL(CAST(max(fci.A) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.B) IS NOT NULL THEN ',' ELSE NULL END, '') "+
				"	+ ISNULL(CAST(max(fci.B) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.C) IS NOT NULL THEN ',' ELSE NULL END, '') "+
				"	+ ISNULL(CAST(max(fci.C) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.D) IS NOT NULL THEN ',' ELSE NULL END, '')"+
				"	+ ISNULL(CAST(max(fci.D) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.E) IS NOT NULL THEN ',' ELSE NULL END, '')"+
				"	+ ISNULL(CAST(max(fci.E) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.F) IS NOT NULL THEN ',' ELSE NULL END, '')"+
				"	+ ISNULL(CAST(max(fci.F) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.G) IS NOT NULL THEN ',' ELSE NULL END, '')"+
				"	+ ISNULL(CAST(max(fci.G) AS nvarchar(max)), '') + ISNULL(CASE WHEN max(fci.H) IS NOT NULL THEN ',' ELSE NULL END, '')"+
				"	+ ISNULL(CAST(max(fci.H) AS nvarchar(max)), '') AS CAT FROM (SELECT TOP 9223372036854775807 fci.MRL_LINE, fci.RECID, "+
				"	CASE WHEN fci.RECID = 1 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS A, "+
				"	CASE WHEN fci.RECID = 2 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS B, "+
				"	CASE WHEN fci.RECID = 3 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS C, "+
				"	CASE WHEN fci.RECID = 4 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS D, "+
				"	CASE WHEN fci.RECID = 5 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS E, "+
				"	CASE WHEN fci.RECID = 6 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS F, "+
				"	CASE WHEN fci.RECID = 7 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS G, "+
				"	CASE WHEN fci.RECID = 8 THEN CAST(fci.BAL_TYPE AS varchar(max)) ELSE NULL END AS H"+
				"	FROM (SELECT MRL_BALANCE_TYPES.MRL_LINE, MRL_BALANCE_TYPES.BAL_TYPE, row_number() OVER(PARTITION BY MRL_BALANCE_TYPES.MRL_LINE"+
				"	ORDER BY MRL_BALANCE_TYPES.BAL_TYPE) AS RECID FROM MRL_BALANCE_TYPES )  AS fci GROUP BY fci.MRL_LINE, fci.RECID, "+
				"	fci.BAL_TYPE ORDER BY 2)  AS fci WHERE fci.MRL_LINE = TPGN.MRL_LINE GROUP BY fci.MRL_LINE) AS BAL_TYPE, "+
				"	TPGN.COUNTRY, TPGN.LE_BOOK, TPGN.CUSTOMER_ID, TPGN.CONTRACT_ID, TPGN.PRODUCT, TPGN.MIS_CURRENCY, "+
				"	TPGN.ACCOUNT_OFFICER, TPGN.OFFSET_SEQUENCE, TPGN.MA_INPUT_TYPE, TPGN.MAKER, 0 AS RECORD_INDICATOR, "+
				"	Format(TPGN.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH24:mm:ss') AS DATE_LAST_MODIFIED, "+
				"	Format(TPGN.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') AS DATE_CREATION"+
				"	FROM MGT_DETAILS_PGN  AS TPGN WHERE TPgn.ACTION_ID = ? ");
		try
		{
			vect.addElement(dObj.getActionId());
			//check if the column [YEAR] should be included in the query
			vect.addElement(dObj.getMgtReference() );
			CommonUtils.addToQuery("TAppr.MGT_REFERENCE = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.MGT_REFERENCE = ?", strBufPending);
			/*CommonUtils.addToQuery("TPGN.MGT_REFERENCE = ?", strBufferPgn);*/
			strBufferPgn.append(" AND TPGN.MGT_REFERENCE = ?");
						
			vect.addElement(new Integer(dObj.getYear()));
			CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			/*CommonUtils.addToQuery("TPGN.YEAR = ?", strBufferPgn);*/
			strBufferPgn.append(" AND TPGN.YEAR = ?");
			

			//check if the column [MGT_REFERENCE] should be included in the query
			String orderBy = " Order By YEAR, MGT_REFERENCE, MA_SEQUENCE";
			return getQueryPopupResultsPgn(dObj,strBufPending, strBufApprove .append(" Union ").append(strBufferPgn) , "", orderBy, vect, getMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (vect != null)
				for(int i=0 ; i< vect.size(); i++)
					logger.error("objParams[" + i + "]" + vect.get(i).toString());
			return null;
		}
	}
	protected List<MgtDetailsVb> getAllPendAndApprDetailsForHeader(MgtHeadersVb vObject){
		List<MgtDetailsVb> collTemp = null;
		Object objParams[]=new Object[4];
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR, TAppr.MGT_REFERENCE, TAppr.MA_SEQUENCE "+ 
			" From MGT_DETAILS TAppr Where TAppr.YEAR = ? AND TAppr.MGT_REFERENCE = ? " +
			" AND Not Exists (Select 'X' From MGT_DETAILS_PEND TPend Where TPend.YEAR = TAppr.YEAR" +
			" And TPend.MGT_REFERENCE = TAppr.MGT_REFERENCE AND TPend.MGT_REFERENCE=TAppr.MGT_REFERENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR, TPend.MGT_REFERENCE, TPend.MA_SEQUENCE "+ 
			" From MGT_DETAILS_PEND TPend Where TPend.YEAR = ? AND TPend.MGT_REFERENCE = ?");
		try{
			
			objParams[0] = vObject.getYear();
			objParams[1] = vObject.getMgtReference();
			objParams[2] = vObject.getYear();
			objParams[3] = vObject.getMgtReference();
			
			collTemp = getJdbcTemplate().query(strBufApprove.toString() + " Union " + strBufPending.toString(), objParams, getKeyFieldsMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i]);
			return null;
		}
	}
	@Override
	public List<MgtDetailsVb> getQueryResultsForReview(MgtDetailsVb dObj, int intStatus){
		List<MgtDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.YEAR," +
			"TAppr.MGT_REFERENCE, TAppr.MA_SEQUENCE, TAppr.VISION_OUC,TAppr.VISION_SBU," +
			"TAppr.MRL_LINE, TAppr.COUNTRY, TAppr.LE_BOOK," +
			"TAppr.CUSTOMER_ID, TAppr.CONTRACT_ID,TAppr.PRODUCT, TAppr.MIS_CURRENCY,TAppr.ACCOUNT_OFFICER," +
			"TAppr.OFFSET_SEQUENCE, TAppr.MA_INPUT_TYPE, TAppr.MAKER,0 AS RECORD_INDICATOR," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, '' AS BAL_TYPE" +
			" From MGT_DETAILS TAppr " + 
			"Where TAppr.YEAR = ? AND TAppr.MGT_REFERENCE = ? AND TAppr.MA_SEQUENCE = ?");
		String strQueryPend = new String("Select TPend.YEAR," +
			"TPend.MGT_REFERENCE, TPend.MA_SEQUENCE, TPend.VISION_OUC,TPend.VISION_SBU," +
			"TPend.MRL_LINE, TPend.COUNTRY, TPend.LE_BOOK," +
			"TPend.CUSTOMER_ID, TPend.CONTRACT_ID,TPend.PRODUCT, TPend.MIS_CURRENCY,TPend.ACCOUNT_OFFICER," +
			"TPend.OFFSET_SEQUENCE, TPend.MA_INPUT_TYPE, TPend.MAKER," +
			"CASE WHEN (SELECT COUNT(1) FROM MGT_DETAILS WHERE YEAR = TPend.YEAR AND MGT_REFERENCE = TPend.MGT_REFERENCE AND MA_SEQUENCE=TPend.MA_SEQUENCE)=1 THEN 1"+
			" ELSE 2 "+
			"END AS RECORD_INDICATOR,"+
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, '' AS BAL_TYPE " +
			" From MGT_DETAILS_PEND TPend " + 
			"Where TPend.YEAR = ? AND TPend.MGT_REFERENCE = ? AND TPend.MA_SEQUENCE = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());
		objParams[1] = new String(dObj.getMgtReference());
		objParams[2] = new Integer(dObj.getMaSequence());

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public int countUnAuthDetailsBySessionUser(MgtHeadersVb vObject) {
		setServiceDefaults();
		String query = "SELECT COUNT('X') FROM MGT_DETAILS_PEND TPEND WHERE  TPEND.YEAR =? AND TPEND.MGT_REFERENCE=? AND TPEND.MAKER=?";
		Object objParams[] = {vObject.getYear(), vObject.getMgtReference(), getIntCurrentUserId()};
		return getJdbcTemplate().queryForInt(query, objParams);
	}
	public int countUnAuthDetails(MgtHeadersVb vObject) {
		setServiceDefaults();
		String query = "SELECT COUNT('X') FROM MGT_DETAILS_PEND TPEND WHERE  TPEND.YEAR =? AND TPEND.MGT_REFERENCE=?";
		Object objParams[] = {vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().queryForInt(query, objParams);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode insertPgnRecordsForUser(List<MgtDetailsVb> mgtDetails) {
		ExceptionCode exceptionCode = null;
		List<MgtDetailsVb> collTemp = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		Set<String> lModifiedMonths = new HashSet<String>();
		Set<String> lMaSequences = new HashSet<String>();
		
		try
		{	
			for(MgtDetailsVb vObject: mgtDetails){
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId("SC"+getIntCurrentUserId());
					if(!ValidationUtil.isValid(vObject.getCountry()) || !ValidationUtil.isValid(vObject.getLeBook())){
						findAndValidateCountryLebook(vObject);
					}
					collTemp = selectPgnRecord(vObject);
					if(collTemp == null || collTemp.isEmpty()){
						vObject.setMaker(getIntCurrentUserId());
						vObject.setMaInputType(getInputType());
						if(!ValidationUtil.isValid(vObject.getDateCreation())){
							vObject.setDateCreation(getSystemDate());
						}
						retVal = doInsertionPgn(vObject);
					}else{
						vObject.setMaker(collTemp.get(0).getMaker());
						vObject.setMaInputType(collTemp.get(0).getMaInputType());
						retVal = doUpdatePgn(vObject);
					}
					if(ValidationUtil.isValid(vObject.getOffsetSequence())){
						lMaSequences.add(vObject.getOffsetSequence());
					}
					lMaSequences.remove(vObject.getMaSequence());
					if(vObject.isRecordModified()){
						vObject.setMaker(getIntCurrentUserId());
						getMgtBalancesDao().doInsertPendAndAppRecordsToPgn(vObject);
						List lMonths = getMgtBalancesDao().getDistinctMonthsHavingBalForSeq(vObject,vObject.getMaSequence()+"");
						if(lMonths != null && !lMonths.isEmpty())
							lModifiedMonths.addAll(lMonths);
						
					}
				}
			}
			if(lModifiedMonths != null && !lModifiedMonths.isEmpty() ){
				String months= lModifiedMonths.toString().substring(1,lModifiedMonths.toString().length()-1);
				MgtBalancesVb lMgtBalancesVb = new MgtBalancesVb();
				lMgtBalancesVb.setActionId("SC"+getIntCurrentUserId());
				lMgtBalancesVb.setYear(mgtDetails.get(0).getYear());
				lMgtBalancesVb.setMgtReference(mgtDetails.get(0).getMgtReference());
				lMgtBalancesVb.setMaker(getIntCurrentUserId());
				for(String lMonth :lModifiedMonths){
					lMgtBalancesVb.setMonth(lMonth);
					//insertPendAndAppBalancesToPGN(lDetailsVb);
					getMgtBalancesDao().insertPendAndAppBalToPgnByMonths(lMgtBalancesVb);
				}
				//Get all the sequences for the months and insert the details in PGN
				List<String> lstMaSeqs =  getMgtBalancesDao().getSequencesFromBalForMonth(lMgtBalancesVb, months);
				if(lstMaSeqs != null &&  !lstMaSeqs.isEmpty()){
					for(String maSequence : lstMaSeqs){
						lMgtBalancesVb.setMaSequence(maSequence);
						insertPendAndAppDetailsToPGNByMaSeq(lMgtBalancesVb);
					}
				}
				
			}
			if(lMaSequences != null && !lMaSequences.isEmpty()){
				MgtDetailsVb lDetailsVb = new MgtDetailsVb();
				lDetailsVb.setActionId("SC"+getIntCurrentUserId());
				lDetailsVb.setYear(mgtDetails.get(0).getYear());
				lDetailsVb.setMgtReference(mgtDetails.get(0).getMgtReference());
				lDetailsVb.setMaker(getIntCurrentUserId());
				for(String mgtSeq : lMaSequences){
					lDetailsVb.setMaSequence(mgtSeq);
					doInsertPendAndAppDetailsToPGNByMaSeqOrByOff(lDetailsVb);
				}
				
			}
			return getResultObject(retVal);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error("Error in Add.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	protected ExceptionCode deleteDetailsAndBalances(List<MgtDetailsVb> mgtDetais, List<Integer> listMgtDetailsToResetOffset, List<Integer> listSeqToResetBal){
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Delete";
		setServiceDefaults();
		if(mgtDetais == null || mgtDetais.isEmpty()){
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		for(MgtDetailsVb tempObject:mgtDetais){
			if(!tempObject.isChecked())continue;
			if(listMgtDetailsToResetOffset != null && ValidationUtil.isValidId(tempObject.getMaSequence()))
				listMgtDetailsToResetOffset.add(Integer.parseInt(tempObject.getMaSequence()));
			if(listSeqToResetBal != null && ValidationUtil.isValidId(tempObject.getOffsetSequence()))
				listSeqToResetBal.add(Integer.parseInt(tempObject.getOffsetSequence()));
			exceptionCode = getMgtBalancesDao().deletePendingRecordsBySequence(tempObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				 throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getMgtBalancesDao().deleteApprovedRecordsBySequence(tempObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				throw buildRuntimeCustomException(exceptionCode);
			}
			deletePendingRecord(tempObject);
			doDeleteAppr(tempObject);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	protected ExceptionCode reSetOffSetSeq(MgtHeadersVb vObject, List<Integer> listMgtDetailsToResetOffset){
		strErrorDesc  = "Unable to reset the Offset Sequence.";
		strCurrentOperation = "Delete ";
		setServiceDefaults();

		String mgtOffsetSeq = listMgtDetailsToResetOffset.toString().substring(1,listMgtDetailsToResetOffset.toString().length()-1);
		List<Integer> lMgtSequences = getDetailsByOffset(vObject, mgtOffsetSeq);
		if(lMgtSequences.isEmpty() ){
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		MgtDetailsVb lMgtDetails = new MgtDetailsVb();
		lMgtDetails.setActionId(vObject.getActionId());
		lMgtDetails.setMaker(intCurrentUserId);
		lMgtDetails.setYear(vObject.getYear());
		lMgtDetails.setMgtReference(vObject.getMgtReference());
		//lMgtDetails.setRecordstatus(strMgtSequences);
		for(Integer maSequence: lMgtSequences){
			lMgtDetails.setMaSequence(String.valueOf(maSequence));
			insertPendAndAppDetailsToUPlByMaSeqResetOffset(lMgtDetails);
		}
		ExceptionCode exceptionCode = moveDetailsAndBalancesToUPL(vObject, lMgtSequences);
		if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode insertPgnBalRecords(List<MgtBalancesVb> listMgtBalances) {
		List<MgtBalancesVb> collTemp = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Save";
		setServiceDefaults();
		Set<Integer> lMonthsList = new HashSet<Integer>();
		Set<Integer> lMgtSeq = new HashSet<Integer>();
		try
		{	//Set Line Number
			for(MgtBalancesVb vObject: listMgtBalances)
			{
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId("SC"+intCurrentUserId);
					collTemp = getMgtBalancesDao().selectPgnRecord(vObject);
					if(collTemp == null || collTemp.isEmpty() ){
						vObject.setMaker(intCurrentUserId);
						vObject.setLineNumber("1");
						vObject.setMgtBalancesStatusNt(102);
						if(!ValidationUtil.isValid(vObject.getDateCreation())){
							vObject.setDateCreation(getSystemDate());
						}
						vObject.setEopAmount(ValidationUtil.replaceComma(vObject.getEopAmount()));
						vObject.setAvgAmount(ValidationUtil.replaceComma(vObject.getAvgAmount()));
						vObject.setPlAmount(ValidationUtil.replaceComma(vObject.getPlAmount()));
						vObject.setPoolAmount(ValidationUtil.replaceComma(vObject.getPoolAmount()));
						vObject.setTaxAmount(ValidationUtil.replaceComma(vObject.getTaxAmount()));
						retVal = getMgtBalancesDao().insertPgnRecord(vObject);
					}else{
						vObject.setMgtBalancesStatusNt(102);
						vObject.setEopAmount(ValidationUtil.replaceComma(vObject.getEopAmount()));
						vObject.setAvgAmount(ValidationUtil.replaceComma(vObject.getAvgAmount()));
						vObject.setPlAmount(ValidationUtil.replaceComma(vObject.getPlAmount()));
						vObject.setPoolAmount(ValidationUtil.replaceComma(vObject.getPoolAmount()));
						vObject.setTaxAmount(ValidationUtil.replaceComma(vObject.getTaxAmount()));
						vObject.setLineNumber("1");
						vObject.setMaker(collTemp.get(0).getMaker());
						retVal = getMgtBalancesDao().updatePgnRecord(vObject);
					}
					//If the Balance record is modified then insert the corresponding Detail to PGN. 
					lMonthsList.add(Integer.parseInt(vObject.getMonth()));
					MgtDetailsVb lMgtDetailsVb = new MgtDetailsVb();
					lMgtDetailsVb.setMaker(intCurrentUserId);
					lMgtDetailsVb.setMaInputType(getInputType());
					lMgtDetailsVb.setYear(vObject.getYear());
					lMgtDetailsVb.setMaSequence(vObject.getMaSequence());
					lMgtDetailsVb.setMgtReference(vObject.getMgtReference());
					lMgtDetailsVb.setActionId("SC"+intCurrentUserId);
					insertPendAndAppRecordsToPgn(lMgtDetailsVb);
					lMgtSeq.add(Integer.parseInt(vObject.getMaSequence()));
					
				}
			}
			if(lMonthsList != null && !lMonthsList.isEmpty() && listMgtBalances != null && !listMgtBalances.isEmpty()){
				MgtBalancesVb lMgtBalancesVb = new MgtBalancesVb();
				lMgtBalancesVb.setYear(listMgtBalances.get(0).getYear());
				lMgtBalancesVb.setMgtReference(listMgtBalances.get(0).getMgtReference());
				lMgtBalancesVb.setMaker(intCurrentUserId);
				lMgtBalancesVb.setActionId("SC"+intCurrentUserId);
				for(Integer lMonth :lMonthsList){
					lMgtBalancesVb.setMonth(String.valueOf(lMonth));
					getMgtBalancesDao().insertPendAndAppBalToPgnByMonths(lMgtBalancesVb);
				}
				String months= lMonthsList.toString().substring(1,lMonthsList.toString().length()-1);
				//Get all the sequences for the months and insert the details in PGN
				List<String> lstMaSeqs =  getMgtBalancesDao().getSequencesFromBalForMonth(lMgtBalancesVb,months);
				if(lstMaSeqs != null &&  !lstMaSeqs.isEmpty()){
					MgtDetailsVb lMgtDetailsVb = new MgtDetailsVb();
					lMgtDetailsVb.setActionId("SC"+intCurrentUserId);
					lMgtDetailsVb.setYear(listMgtBalances.get(0).getYear());
					lMgtDetailsVb.setMgtReference(listMgtBalances.get(0).getMgtReference());
					lMgtDetailsVb.setMaker(intCurrentUserId);
					for(String maSequence : lstMaSeqs){
						lMgtDetailsVb.setMaSequence(maSequence);
						lMgtSeq.add(Integer.parseInt(maSequence));
						doInsertPendAndAppDetailsToPGNByMaSeq(lMgtDetailsVb);
					}
				}
			}
			if(lMgtSeq != null && !lMgtSeq.isEmpty() && listMgtBalances != null && !listMgtBalances.isEmpty()){
				MgtDetailsVb lMgtDetailsVb = new MgtDetailsVb();
				lMgtDetailsVb.setActionId("SC"+intCurrentUserId);
				lMgtDetailsVb.setYear(listMgtBalances.get(0).getYear());
				lMgtDetailsVb.setMgtReference(listMgtBalances.get(0).getMgtReference());
				lMgtDetailsVb.setMaker(intCurrentUserId);
				String mgtOffsetSeq = lMgtSeq.toString().substring(1,lMgtSeq.toString().length()-1);
				List<String> lMgtOffsetSeq =  getOffsetSeqsBySeq(lMgtDetailsVb, mgtOffsetSeq);
				if(lMgtOffsetSeq != null && !lMgtOffsetSeq.isEmpty() && ValidationUtil.isValid(lMgtOffsetSeq.get(0))){
					MgtDetailsVb lDetailsVb = new MgtDetailsVb();
					lDetailsVb.setActionId("SC"+intCurrentUserId);
					lDetailsVb.setYear(listMgtBalances.get(0).getYear());
					lDetailsVb.setMgtReference(listMgtBalances.get(0).getMgtReference());
					lDetailsVb.setMaker(intCurrentUserId);
					for(String mgtSeq : lMgtOffsetSeq){
						lDetailsVb.setMaSequence(mgtSeq);
						doInsertPendAndAppDetailsToPGNByMaSeqOrByOff(lDetailsVb);
					}
				}
			}
			return getResultObject(retVal);
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	protected ExceptionCode moveDetailsAndBalancesToUPL(MgtHeadersVb vObject, List<Integer> lstMgtSequences){
		try
		{
			MgtDetailsVb lMgtDetails = new MgtDetailsVb();
			lMgtDetails.setActionId("SC"+intCurrentUserId);
			lMgtDetails.setMaker(intCurrentUserId);
			lMgtDetails.setYear(vObject.getYear());
			lMgtDetails.setMgtReference(vObject.getMgtReference());
			//Insert all the balances from all the months for the corresponding sequences.
			String strMgtSequences  = lstMgtSequences.toString().substring(1,lstMgtSequences.toString().length()-1);
			List<String> lMonths = getMgtBalancesDao().getDistinctMonthsHavingBalForSeq(lMgtDetails, strMgtSequences);
			if(lMonths != null && !lMonths.isEmpty()){
				//String months= lMonths.toString().substring(1,lMonths.toString().length()-1);
				MgtBalancesVb lMgtBalances = new MgtBalancesVb();
				lMgtBalances.setActionId("SC"+intCurrentUserId);
				lMgtBalances.setMaker(intCurrentUserId);
				lMgtBalances.setYear(vObject.getYear());
				lMgtBalances.setMgtReference(vObject.getMgtReference());
				for(String lMonth: lMonths){
					lMgtBalances.setMonth(lMonth);
					getMgtBalancesDao().insertPendAndAppBalancesToUPL(lMgtBalances);
				}
				//Insert the details in UPL for the Above months.
				String months= lMonths.toString().substring(1,lMonths.toString().length()-1);
				List<String> lstmgtSeq = getMgtBalancesDao().getSequencesFromBalForMonth(lMgtBalances,months);
				for(String maSequence: lstmgtSeq){
					lMgtDetails.setMaSequence(maSequence);
					insertPendAndAppDetailsToUPlByMaSeq(lMgtDetails);
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}	
			
	}
	protected ExceptionCode insertPgnToUplRecord(MgtDetailsVb vObject, String currentOperation) {
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = currentOperation;
		setServiceDefaults();
		try
		{	
			retVal = doInsertPgnToUplRecord(vObject);
			MgtBalancesVb lMgtBalancesVb = new MgtBalancesVb();
			lMgtBalancesVb.setActionId(vObject.getActionId());
			lMgtBalancesVb.setMgtReference(vObject.getMgtReference());
			lMgtBalancesVb.setYear(vObject.getYear());
			ExceptionCode lObject = getMgtBalancesDao().insertPgnToUplRecord(lMgtBalancesVb, strCurrentOperation);
			return lObject;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	private String getInputType(){
		String inputType="U";
		for (int i = 0; i < 6-(getIntCurrentUserId()+"").length(); i++) {
			inputType=inputType+"0";
		}
		return inputType+getIntCurrentUserId();
	}
	protected List<MgtDetailsVb> selectPgnRecord(MgtDetailsVb vObject){
		Vector vect = new Vector();
		StringBuffer strBufferPgn = new StringBuffer("Select ACTION_ID, YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, VISION_SBU_AT, " +
				"MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, MA_INPUT_TYPE, " +
				"MAKER, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') as DATE_LAST_MODIFIED, Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') as DATE_CREATION From MGT_DETAILS_PGN "+
				"Where ACTION_ID = ? AND YEAR = ? AND MGT_REFERENCE = ? AND MA_SEQUENCE = ?");
		try
		{
			vect.addElement(vObject.getActionId());
			vect.addElement(new Integer(vObject.getYear()));
			vect.addElement(vObject.getMgtReference());
			vect.addElement(vObject.getMaSequence());
			return getJdbcTemplate().query(strBufferPgn.toString(), (Object[])vect.toArray(new Object[vect.size()]) , getPgnRowMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufferPgn==null)? "strBufferPgn is Null":strBufferPgn.toString()));
			if (vect != null)
				for(int i=0 ; i< vect.size(); i++)
					logger.error("objParams[" + i + "]" + vect.get(i).toString());
			return null;
		}
	}
	public List<Integer> getDetailsByOffset(MgtHeadersVb vObjHeadersVb, String offsetSequence){
		List<Integer> collTemp = new ArrayList<Integer>();
		final int intKeyFieldsCount = 4;
		String strQuery = new String("SELECT MA_SEQUENCE FROM MGT_DETAILS TAPPR WHERE TAPPR.MGT_REFERENCE = ? AND TAPPR.YEAR=? AND" +
		" TAPPR.OFFSET_SEQUENCE IN ("+offsetSequence+") AND NOT EXISTS " +
		" (SELECT 'X' FROM MGT_DETAILS_PEND TPEND WHERE TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE AND TPEND.YEAR=TAPPR.YEAR " +
		" AND TPEND.MA_SEQUENCE = TAPPR.MA_SEQUENCE)"+
		" UNION SELECT MA_SEQUENCE FROM MGT_DETAILS_PEND TPEND WHERE TPEND.MGT_REFERENCE = ? AND TPEND.YEAR = ? AND TPEND.OFFSET_SEQUENCE IN ("+offsetSequence+")");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObjHeadersVb == null ){
			return collTemp;
		}
		objParams[0] = vObjHeadersVb.getMgtReference();
		objParams[1] = vObjHeadersVb.getYear();
		objParams[2] = vObjHeadersVb.getMgtReference();
		objParams[3] = vObjHeadersVb.getYear();
		try
		{	
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws java.sql.SQLException {
					return rs.getInt("MA_SEQUENCE");
				}
			};
			collTemp = getJdbcTemplate().query(strQuery, objParams, mapper);
			if(collTemp == null)
				return collTemp;
			return  collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			return collTemp;
		}
	}
	public List<String> getOffsetSeqsBySeq(MgtDetailsVb vObjMgtDetailsVb, String offsetSequence){
		
		List<String> collTemp = new ArrayList<String>();
		final int intKeyFieldsCount = 4;
		String strQuery = new String("SELECT  DISTINCT OFFSET_SEQUENCE FROM MGT_DETAILS TAPPR WHERE TAPPR.MGT_REFERENCE = ? AND TAPPR.YEAR=? AND" +
		" TAPPR.MA_SEQUENCE IN ("+offsetSequence+") AND NOT EXISTS " +
		" (SELECT 'X' FROM MGT_DETAILS_PEND TPEND WHERE TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE AND TPEND.YEAR=TAPPR.YEAR " +
		" AND TPEND.MA_SEQUENCE = TAPPR.MA_SEQUENCE)"+
		" UNION SELECT DISTINCT OFFSET_SEQUENCE FROM MGT_DETAILS_PEND TPEND WHERE TPEND.MGT_REFERENCE = ? AND TPEND.YEAR = ? AND TPEND.MA_SEQUENCE IN ("+offsetSequence+")");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObjMgtDetailsVb == null ){
			return collTemp;
		}
		objParams[0] = vObjMgtDetailsVb.getMgtReference();
		objParams[1] = vObjMgtDetailsVb.getYear();
		objParams[2] = vObjMgtDetailsVb.getMgtReference();
		objParams[3] = vObjMgtDetailsVb.getYear();
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					return rs.getString("OFFSET_SEQUENCE");
				}
			};
			collTemp = getJdbcTemplate().query(strQuery, objParams,mapper);
			if(collTemp == null)
				return collTemp;
			return  collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			return collTemp;
		}
	}
	protected int doInsertionPgn(MgtDetailsVb vObject){
		String query = "Insert Into MGT_DETAILS_PGN ( ACTION_ID, YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, VISION_SBU_AT, " +
			"MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, MA_INPUT_TYPE, " +
			"MAKER, DATE_LAST_MODIFIED, DATE_CREATION) " +
			"Values (?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence(), 
			vObject.getVisionOuc(), vObject.getVisionSbu(), vObject.getVisionSbuAt(), vObject.getMrlLine(), 
			vObject.getCountry(), vObject.getLeBook(), vObject.getCustomerId(), vObject.getContractId(),   
			vObject.getProduct(), vObject.getMisCurrency(), vObject.getAccountOfficer(), vObject.getOffsetSequence(), 
			vObject.getMaInputType(), vObject.getMaker(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doUpdatePgn(MgtDetailsVb vObject){
		String query = "Update MGT_DETAILS_PGN Set VISION_OUC = ?, VISION_SBU = ?, MRL_LINE = ?, COUNTRY = ?, LE_BOOK = ?, "+
			"CUSTOMER_ID = ?, CONTRACT_ID = ?, PRODUCT = ?, MIS_CURRENCY = ?, ACCOUNT_OFFICER =?, OFFSET_SEQUENCE = ?, MA_INPUT_TYPE = ?, "+
			"MAKER = ?, DATE_LAST_MODIFIED = GetDate() Where ACTION_ID =? AND YEAR = ? AND MGT_REFERENCE = ? AND MA_SEQUENCE = ?";
		Object args[] = {vObject.getVisionOuc(), vObject.getVisionSbu(), vObject.getMrlLine(), 
			vObject.getCountry(), vObject.getLeBook(), vObject.getCustomerId(), vObject.getContractId(),   
			vObject.getProduct(), vObject.getMisCurrency(), vObject.getAccountOfficer(), vObject.getOffsetSequence(), 
			vObject.getMaInputType(), vObject.getMaker(), vObject.getActionId(),vObject.getYear(), vObject.getMgtReference(), 
			vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertPgnToUplRecord(MgtDetailsVb vObject){
		String query = "INSERT INTO MGT_DETAILS_UPL (ACTION_ID, LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, VISION_SBU_AT, MRL_LINE, " +
			"COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, MA_INPUT_TYPE, MAKER, INTERNAL_STATUS, " +
			"DATE_LAST_MODIFIED, DATE_CREATION) SELECT ACTION_ID,1 AS LINE_NUMBER,YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, " +
			"VISION_SBU_AT, MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, " +
			"MA_INPUT_TYPE, MAKER, 0 AS INTERNAL_STATUS, DATE_LAST_MODIFIED,DATE_CREATION FROM MGT_DETAILS_PGN TAPPR WHERE  ACTION_ID=? AND YEAR = ? AND MGT_REFERENCE =?";
		Object args[] = {vObject.getActionId(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertPendAndAppDetailsToUPlByMaSeq(MgtDetailsVb vObject){
		String query = "INSERT INTO MGT_DETAILS_UPL (ACTION_ID, LINE_NUMBER,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID, CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+
			"MAKER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER) "+
			"SELECT ACTION_ID, LINE_NUMBER,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID, CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+  
			"MAKER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+
			"FROM (SELECT ? AS ACTION_ID,1 AS LINE_NUMBER,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID, CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+  
			"? AS MAKER,INTERNAL_STATUS,GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+ 
			"FROM MGT_DETAILS TAPPR WHERE TAPPR.MGT_REFERENCE=? AND TAPPR.YEAR=? AND TAPPR.MA_SEQUENCE  = ? "+
			"AND NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PEND TPEND WHERE TAPPR.MGT_REFERENCE=TPEND.MGT_REFERENCE AND "+  
			"TAPPR.YEAR=TPEND.YEAR AND TAPPR.MA_SEQUENCE= TPEND.MA_SEQUENCE) "+
			"UNION SELECT ? AS ACTION_ID,1 AS LINE_NUMBER,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+ 
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID, CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+  
			"? AS MAKER,INTERNAL_STATUS,GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+ 
			"FROM MGT_DETAILS_PEND TPEND WHERE TPEND.MGT_REFERENCE=? AND TPEND.YEAR=? AND TPEND.MA_SEQUENCE = ?) "+
			"TAPPR WHERE TAPPR.MGT_REFERENCE=? AND TAPPR.YEAR=? AND TAPPR.MA_SEQUENCE = ? "+
			"AND NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_UPL TPEND WHERE TAPPR.MGT_REFERENCE=TPEND.MGT_REFERENCE AND TAPPR.YEAR=TPEND.YEAR "+  
			"AND TAPPR.MA_SEQUENCE= TPEND.MA_SEQUENCE)";
		
		Object args[] = {vObject.getActionId(), vObject.getMaker(), vObject.getMgtReference(), vObject.getYear(),
				vObject.getMaSequence(),vObject.getActionId(), vObject.getMaker(), vObject.getMgtReference(), vObject.getYear(),
				vObject.getMaSequence(), vObject.getMgtReference(), vObject.getYear(),
				vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertPendAndAppDetailsToUPlByMaSeqResetOffset(MgtDetailsVb vObject){
		String query = "INSERT INTO MGT_DETAILS_UPL (ACTION_ID, LINE_NUMBER,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID, CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+
			"MAKER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER) "+
			"SELECT ACTION_ID, LINE_NUMBER,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+  
			"MAKER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+
			"FROM (SELECT ? AS ACTION_ID,1 AS LINE_NUMBER,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,0 AS OFFSET_SEQUENCE,MA_INPUT_TYPE, "+  
			"? AS MAKER,INTERNAL_STATUS,GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+ 
			"FROM MGT_DETAILS TAPPR WHERE TAPPR.MGT_REFERENCE=? AND TAPPR.YEAR=? AND TAPPR.MA_SEQUENCE  = ? "+
			"AND NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PEND TPEND WHERE TAPPR.MGT_REFERENCE=TPEND.MGT_REFERENCE AND "+  
			"TAPPR.YEAR=TPEND.YEAR AND TAPPR.MA_SEQUENCE= TPEND.MA_SEQUENCE) "+
			"UNION SELECT ? AS ACTION_ID,1 AS LINE_NUMBER,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+ 
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,0 AS OFFSET_SEQUENCE,MA_INPUT_TYPE, "+  
			"? AS MAKER,INTERNAL_STATUS,GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+ 
			"FROM MGT_DETAILS_PEND TPEND WHERE TPEND.MGT_REFERENCE=? AND TPEND.YEAR=? AND TPEND.MA_SEQUENCE = ?) "+
			"TAPPR WHERE TAPPR.MGT_REFERENCE=? AND TAPPR.YEAR=? AND TAPPR.MA_SEQUENCE = ? "+
			"AND NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_UPL TPEND WHERE TAPPR.MGT_REFERENCE=TPEND.MGT_REFERENCE AND TAPPR.YEAR=TPEND.YEAR "+  
			"AND TAPPR.MA_SEQUENCE= TPEND.MA_SEQUENCE)";
		
		Object args[] = {vObject.getActionId(), vObject.getMaker(), vObject.getMgtReference(), vObject.getYear(),
				vObject.getMaSequence(),vObject.getActionId(), vObject.getMaker(), vObject.getMgtReference(), vObject.getYear(),
				vObject.getMaSequence(), vObject.getMgtReference(), vObject.getYear(),
				vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertPendAndAppDetailsToPGNByMaSeqOrByOff(MgtDetailsVb vObject) {
		String query = "INSERT INTO MGT_DETAILS_PGN (ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, MRL_LINE,COUNTRY, LE_BOOK," +
			"CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, MAKER,DATE_LAST_MODIFIED, DATE_CREATION," +
			"VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER) SELECT * FROM (SELECT ? AS ACTION_ID,YEAR,MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, " +
			"? AS MAKER,GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER FROM MGT_DETAILS_PEND T2 " +
			"WHERE YEAR = ? AND MGT_REFERENCE = ? AND (OFFSET_SEQUENCE = ? OR MA_SEQUENCE = ?) UNION SELECT ? AS ACTION_ID, YEAR, " +
			"MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE, " +
			"MA_INPUT_TYPE, ? AS MAKER,GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU, ACCOUNT_OFFICER "+
			"FROM MGT_DETAILS T3 WHERE YEAR = ? AND MGT_REFERENCE = ? AND (OFFSET_SEQUENCE = ? OR MA_SEQUENCE = ?)) TAPPR " +
			"WHERE NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PGN TPEND WHERE TAPPR.MGT_REFERENCE=TPEND.MGT_REFERENCE AND TAPPR.YEAR=TPEND.YEAR "+
			"AND (TAPPR.MA_SEQUENCE= TPEND.MA_SEQUENCE OR TAPPR.OFFSET_SEQUENCE = TPEND.OFFSET_SEQUENCE))";
		Object args[] = {vObject.getActionId(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(),
			vObject.getOffsetSequence(), vObject.getMaSequence(), vObject.getActionId(), vObject.getMaker(), 
			vObject.getYear(), vObject.getMgtReference(),vObject.getOffsetSequence(), vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertPendAndAppDetailsToPGNByMaSeq(MgtDetailsVb vObject) {
		String query = "INSERT INTO MGT_DETAILS_PGN (ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+
			"MAKER,DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER) "+
			"SELECT ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+  
			"MAKER,DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+
			"FROM (SELECT ? AS ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+  
			"? AS MAKER,GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+
			"FROM MGT_DETAILS TAPPR WHERE TAPPR.MGT_REFERENCE=? AND TAPPR.YEAR=? AND TAPPR.MA_SEQUENCE = ? "+
			"AND NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PEND TPEND WHERE TAPPR.MGT_REFERENCE=TPEND.MGT_REFERENCE AND "+  
			"TAPPR.YEAR=TPEND.YEAR AND TAPPR.MA_SEQUENCE= TPEND.MA_SEQUENCE) "+
			"UNION SELECT ? AS ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+ 
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+  
			"? AS MAKER,GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+
			"FROM MGT_DETAILS_PEND TPEND WHERE TPEND.MGT_REFERENCE=? AND TPEND.YEAR=? AND TPEND.MA_SEQUENCE = ?) "+ 
			"TAPPR WHERE TAPPR.MGT_REFERENCE=? AND TAPPR.YEAR=? AND TAPPR.MA_SEQUENCE = ? "+
			"AND NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PGN TPEND WHERE TAPPR.MGT_REFERENCE=TPEND.MGT_REFERENCE AND TAPPR.YEAR=TPEND.YEAR "+  
			"AND TAPPR.MA_SEQUENCE= TPEND.MA_SEQUENCE)";
		Object args[] = {vObject.getActionId(), vObject.getMaker(), vObject.getMgtReference(), vObject.getYear(), 
			vObject.getMaSequence(), vObject.getActionId(), vObject.getMaker(), vObject.getMgtReference(),
			vObject.getYear(), vObject.getMaSequence(), vObject.getMgtReference(), vObject.getYear(), vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}
	
	protected int insertPendAndAppRecordsToPgn(MgtDetailsVb  vObject){
		String query = "INSERT INTO MGT_DETAILS_PGN (ACTION_ID,YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, VISION_SBU_AT, " +
			"MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, MA_INPUT_TYPE, " +
			"MAKER, DATE_LAST_MODIFIED, DATE_CREATION) SELECT ACTION_ID,YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, VISION_SBU_AT, " +
			"MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, MA_INPUT_TYPE, MAKER, " +
			"DATE_LAST_MODIFIED, DATE_CREATION FROM (SELECT ? AS ACTION_ID,YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, VISION_SBU_AT, " +
			"MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, ? AS MA_INPUT_TYPE, " +
			"? AS MAKER, GetDate() AS DATE_LAST_MODIFIED, DATE_CREATION FROM MGT_DETAILS_PEND TPEND WHERE TPEND.YEAR = ? " +
			"AND TPEND.MGT_REFERENCE = ? AND TPEND.MA_SEQUENCE  = ? UNION ALL SELECT ? AS ACTION_ID,YEAR, MGT_REFERENCE, MA_SEQUENCE, " +
			"VISION_OUC, VISION_SBU, VISION_SBU_AT, MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, " +
			"OFFSET_SEQUENCE, ? AS MA_INPUT_TYPE, ? AS MAKER, GetDate() AS DATE_LAST_MODIFIED, DATE_CREATION FROM MGT_DETAILS TAPPR " +
			"WHERE NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PEND TPEND WHERE TAPPR.YEAR = TPEND.YEAR AND TAPPR.MGT_REFERENCE = TPEND.MGT_REFERENCE " +
			"AND TAPPR.MA_SEQUENCE  = TPEND.MA_SEQUENCE) AND TAPPR.YEAR = ? AND TAPPR.MGT_REFERENCE = ? AND TAPPR.MA_SEQUENCE  = ? ) TPEND " +
			"WHERE  NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PGN TPGN WHERE TPEND.YEAR = TPGN.YEAR AND TPEND.MGT_REFERENCE = TPGN.MGT_REFERENCE " +
			"AND TPEND.MA_SEQUENCE  = TPGN.MA_SEQUENCE AND TPGN.ACTION_ID=?)  AND TPEND.YEAR = ? AND TPEND.MGT_REFERENCE = ? AND TPEND.MA_SEQUENCE  = ?";
		Object args[] = {vObject.getActionId(), vObject.getMaInputType(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(),
			vObject.getMaSequence(), vObject.getActionId(), vObject.getMaInputType(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(), 
			vObject.getMaSequence(), vObject.getActionId(), vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertPendAndAppDetailsToPGNByMaSeq(MgtBalancesVb  vObject){
		String query = "INSERT INTO MGT_DETAILS_PGN (ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+ 
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+
			"MAKER,DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER) "+
			"SELECT ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+
			"MAKER,DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+
			"FROM (SELECT ? AS ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+
			"? AS MAKER,GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+
			"FROM MGT_DETAILS TAPPR WHERE TAPPR.YEAR=? AND TAPPR.MGT_REFERENCE=? AND TAPPR.MA_SEQUENCE = ? "+
			"AND NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PEND TPEND WHERE TAPPR.MGT_REFERENCE=TPEND.MGT_REFERENCE AND "+
			"TAPPR.YEAR=TPEND.YEAR AND TAPPR.MA_SEQUENCE= TPEND.MA_SEQUENCE) "+
			"UNION SELECT ? AS ACTION_ID,YEAR,MGT_REFERENCE,MA_SEQUENCE,VISION_OUC, "+
			"MRL_LINE,COUNTRY,LE_BOOK,CUSTOMER_ID,CONTRACT_ID,PRODUCT,MIS_CURRENCY,OFFSET_SEQUENCE,MA_INPUT_TYPE, "+
			"? AS MAKER,GetDate() AS DATE_LAST_MODIFIED,DATE_CREATION,VISION_SBU_AT,VISION_SBU,ACCOUNT_OFFICER "+
			"FROM MGT_DETAILS_PEND TPEND WHERE TPEND.MGT_REFERENCE=? AND TPEND.YEAR=? AND TPEND.MA_SEQUENCE = ?) "+
			"TAPPR WHERE TAPPR.YEAR=? AND TAPPR.MGT_REFERENCE=? AND TAPPR.MA_SEQUENCE = ? "+
			"AND NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PGN TPEND WHERE TAPPR.MGT_REFERENCE=TPEND.MGT_REFERENCE AND TAPPR.YEAR=TPEND.YEAR "+
			"AND TAPPR.MA_SEQUENCE= TPEND.MA_SEQUENCE) ";
		Object args[] = {vObject.getActionId(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(),
			vObject.getMaSequence(), vObject.getActionId(), vObject.getMaker(), vObject.getYear(), vObject.getMgtReference(), 
			vObject.getMaSequence(), vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}
	private void findAndValidateCountryLebook(MgtDetailsVb vObject){
		if(ValidationUtil.isValid(vObject.getVisionOuc()) && ValidationUtil.isValid(vObject.getCustomerId())){
			CustomersVb customersVb = new CustomersVb();
			customersVb.setCustomerId(vObject.getCustomerId());
			customersVb.setVisionOuc(vObject.getVisionOuc());
			customersVb.setRecordIndicator(0);
			List<CustomersVb> lResult = getCustomersDao().getQueryPopupResults(customersVb);
			if(lResult != null && !lResult.isEmpty()){
				vObject.setCountry(lResult.get(0).getCountry());
				vObject.setLeBook(lResult.get(0).getLeBook());
				return;
			}
		}
		if(ValidationUtil.isValid(vObject.getVisionOuc())){
			CustomersVb customersVb = new CustomersVb();
			customersVb.setVisionOuc(vObject.getVisionOuc());
			customersVb.setRecordIndicator(0);
			List<CustomersVb> lResult = getCustomersDao().getQueryPopupResults(customersVb);
			if(lResult != null && !lResult.isEmpty()){
				vObject.setCountry(lResult.get(0).getCountry());
				vObject.setLeBook(lResult.get(0).getLeBook());
				return;
			}else if(isValidateVisionOuc(vObject.getVisionOuc()) && vObject.getVisionOuc().length() >= 4){
				vObject.setCountry(vObject.getVisionOuc().substring(0,2));
				vObject.setLeBook(vObject.getVisionOuc().substring(2,4));
			}
		}
	}
	private boolean isValidateVisionOuc(String visionOuc) {
		OucCodesVb oucCodesVb = new OucCodesVb();
		oucCodesVb.setRecordIndicator(0);
		oucCodesVb.setVisionOuc(visionOuc);
		List<OucCodesVb> lResult = getOucCodesDao().getQueryResults(oucCodesVb, 0);
		if(lResult != null && !lResult.isEmpty()){
			return true;
		}
		return false;
	}
	protected int doDeleteUpl(MgtDetailsVb vObject){
		String query = "Delete From MGT_DETAILS_UPL Where ACTION_ID like ?" ;
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doDeletePgn(MgtDetailsVb vObject){
		String query = "Delete From MGT_DETAILS_PGN Where ACTION_ID like ?" ;
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(MgtDetailsVb vObject){
		String query = "Delete From MGT_DETAILS Where YEAR = ? AND MGT_REFERENCE = ? AND MA_SEQUENCE = ? " ;
		Object args[] = {vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MgtDetailsVb vObject){
		String query = "Delete From MGT_DETAILS_PEND Where YEAR = ? AND MGT_REFERENCE = ? AND MA_SEQUENCE = ? " ;
		Object args[] = {vObject.getYear(), vObject.getMgtReference(), vObject.getMaSequence()};
		return getJdbcTemplate().update(query,args);
	}
	protected int deletePendingRecordsByHeader(MgtHeadersVb vObject){
		String query = "Delete From MGT_DETAILS_PEND Where YEAR = ? AND MGT_REFERENCE = ? " ;
		Object args[] = {vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertPendingToUpl(MgtHeadersVb vObject){
		String query = "Insert Into MGT_DETAILS_UPL (ACTION_ID,LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, VISION_SBU_AT, " +
			"MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, MA_INPUT_TYPE, MAKER, "+
			"INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) (SELECT ? AS ACTION_ID,? AS LINE_NUMBER ,YEAR, MGT_REFERENCE, MA_SEQUENCE, " +
			"VISION_OUC, VISION_SBU, VISION_SBU_AT, MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, " +
			"OFFSET_SEQUENCE, MA_INPUT_TYPE, MAKER, INTERNAL_STATUS, GetDate(), GetDate() FROM MGT_DETAILS_PEND WHERE YEAR = ? AND MGT_REFERENCE = ? )";
		Object args[] = {vObject.getActionId(), vObject.getLineNumber(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertApprovedToUpl(MgtHeadersVb vObject){
		String query = "INSERT INTO MGT_DETAILS_UPL (ACTION_ID,LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, VISION_SBU_AT, " +
			"MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, MA_INPUT_TYPE, MAKER, "+
			"INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) (SELECT ? AS ACTION_ID,? AS LINE_NUMBER ,YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, " +
			"VISION_SBU, VISION_SBU_AT, MRL_LINE, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, " +
			"MA_INPUT_TYPE, MAKER, INTERNAL_STATUS, GetDate(), GetDate() FROM MGT_DETAILS TAPPR WHERE YEAR = ? AND MGT_REFERENCE = ? " +
			"AND NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PEND TPEND WHERE TPEND.YEAR = TAPPR.YEAR AND TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE AND TPEND.MA_SEQUENCE=TAPPR.MA_SEQUENCE))";
		Object args[] = {vObject.getActionId(), vObject.getLineNumber(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertApprovedToPendWhereNotInPend(MgtHeadersVb vObject){
		String query = "INSERT INTO MGT_DETAILS_PEND (YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, VISION_SBU_AT, MRL_LINE, COUNTRY, "+
		"LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, MA_INPUT_TYPE, MAKER, INTERNAL_STATUS, " +
		"DATE_LAST_MODIFIED, DATE_CREATION) (SELECT YEAR, MGT_REFERENCE, MA_SEQUENCE, VISION_OUC, VISION_SBU, VISION_SBU_AT, MRL_LINE, COUNTRY, "+
		"LE_BOOK, CUSTOMER_ID, CONTRACT_ID, PRODUCT, MIS_CURRENCY, ACCOUNT_OFFICER, OFFSET_SEQUENCE, MA_INPUT_TYPE, MAKER, "+
		"INTERNAL_STATUS, DATE_LAST_MODIFIED,DATE_CREATION FROM MGT_DETAILS TAPPR WHERE YEAR = ? AND MGT_REFERENCE = ?  "+
		"AND NOT EXISTS (SELECT 'X' FROM MGT_DETAILS_PEND TPEND WHERE TPEND.YEAR = TAPPR.YEAR AND TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE " +
		"AND TPEND.MA_SEQUENCE=TAPPR.MA_SEQUENCE))";
		Object args[] = {vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	public CustomersDao getCustomersDao() {
		return customersDao;
	}
	public void setCustomersDao(CustomersDao customersDao) {
		this.customersDao = customersDao;
	}
	public OucCodesDao getOucCodesDao() {
		return oucCodesDao;
	}
	public void setOucCodesDao(OucCodesDao oucCodesDao) {
		this.oucCodesDao = oucCodesDao;
	}
	public MgtBalancesDao getMgtBalancesDao() {
		return mgtBalancesDao;
	}
	public void setMgtBalancesDao(MgtBalancesDao mgtBalancesDao) {
		this.mgtBalancesDao = mgtBalancesDao;
	}
}
