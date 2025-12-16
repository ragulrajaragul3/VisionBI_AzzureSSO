package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.KPIProcessDefinitionVb;
import com.vision.vb.SelfAppraisalReviewVb;

public class KPIProcessDefinitionDetailsDao extends AbstractDao<KPIProcessDefinitionDetailsVb>{
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb = new KPIProcessDefinitionDetailsVb();
				kpiProcessDefinitionDetailsVb.setCountry(rs.getString("COUNTRY"));
				kpiProcessDefinitionDetailsVb.setLeBook(rs.getString("LE_BOOK"));
				kpiProcessDefinitionDetailsVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
				kpiProcessDefinitionDetailsVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
				kpiProcessDefinitionDetailsVb.setKpiId(rs.getString("KPI_ID"));
				kpiProcessDefinitionDetailsVb.setKpiIdDesc(rs.getString("KPI_ID_DESC"));
				kpiProcessDefinitionDetailsVb.setStaffId(rs.getString("STAFF_ID"));
				kpiProcessDefinitionDetailsVb.setKpiProcessDefSequence(rs.getString("DEF_SEQUENCE"));
				kpiProcessDefinitionDetailsVb.setTarget(rs.getString("TARGET"));
				kpiProcessDefinitionDetailsVb.setWeightage(rs.getString("WEIGHTAGE"));
				kpiProcessDefinitionDetailsVb.setKpiProcessDetailsStatusNt(rs.getInt("KPI_PROCESS_DET_STATUS_NT"));
				kpiProcessDefinitionDetailsVb.setKpiProcessDetailsStatus(rs.getInt("KPI_PROCESS_DET_STATUS"));
				kpiProcessDefinitionDetailsVb.setDbStatus(rs.getInt("KPI_PROCESS_DET_STATUS"));
				kpiProcessDefinitionDetailsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kpiProcessDefinitionDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kpiProcessDefinitionDetailsVb.setMaker(rs.getLong("MAKER"));
				kpiProcessDefinitionDetailsVb.setVerifier(rs.getLong("VERIFIER"));
				kpiProcessDefinitionDetailsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kpiProcessDefinitionDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
				kpiProcessDefinitionDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				kpiProcessDefinitionDetailsVb.setAppraiseReviewComments(rs.getString("APPRAISE_REVIEW_COMMENTS"));
				kpiProcessDefinitionDetailsVb.setAppraiseeReviewStatusNt(rs.getInt("APPRAISEE_REVIEW_STATUS_NT"));
				kpiProcessDefinitionDetailsVb.setAppraiseeReviewStatus(rs.getInt("APPRAISEE_REVIEW_STATUS"));
				return kpiProcessDefinitionDetailsVb;
			}
		};
		return mapper;
	}
	protected RowMapper getKpiMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb = new KPIProcessDefinitionDetailsVb();
				kpiProcessDefinitionDetailsVb.setKpiId(rs.getString("KPI_ID"));
				kpiProcessDefinitionDetailsVb.setKpiIdDesc(rs.getString("DESCRIPTION"));
				kpiProcessDefinitionDetailsVb.setKpiRatingTemplateId(rs.getString("RATING_TEMPLATE_ID"));
				kpiProcessDefinitionDetailsVb.setBudgetQueryValue(rs.getString("BUDGET_QUERY"));
				kpiProcessDefinitionDetailsVb.setKpiType(rs.getString("KPI_TYPE"));
				if(kpiProcessDefinitionDetailsVb.getKpiType().equalsIgnoreCase("QT") && ValidationUtil.isValid(kpiProcessDefinitionDetailsVb.getBudgetQueryValue())){
					kpiProcessDefinitionDetailsVb.setBudgetQuery(true);
				}else{
					kpiProcessDefinitionDetailsVb.setBudgetQuery(false);
				}
				if(rs.getString("DEFAULT_WEIGHTAGE")!=null){
					kpiProcessDefinitionDetailsVb.setWeightage(rs.getString("DEFAULT_WEIGHTAGE"));
				}else{
					kpiProcessDefinitionDetailsVb.setWeightage("");
				}
				if(kpiProcessDefinitionDetailsVb.getKpiType().equalsIgnoreCase("QL") || (kpiProcessDefinitionDetailsVb.getKpiType() == "QT" && ValidationUtil.isValid(kpiProcessDefinitionDetailsVb.getKpiRatingTemplateId()) && kpiProcessDefinitionDetailsVb.getBudgetQuery()==false)){
					kpiProcessDefinitionDetailsVb.setDisplayTarget(rs.getString("MIN_VALUE") +" - "+rs.getString("MAX_VALUE"));
					kpiProcessDefinitionDetailsVb.setTarget(rs.getString("MAX_VALUE"));
				}
				if(kpiProcessDefinitionDetailsVb.getDisplayTarget()==null){
					kpiProcessDefinitionDetailsVb.setDisplayTarget("");
				}
				return kpiProcessDefinitionDetailsVb;
			}
		};
		return mapper;
	}
	public List<KPIProcessDefinitionDetailsVb> getQueryResults(final KPIProcessDefinitionVb vObject, KPIProcessDefinitionDetailsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strStaffQuery = new StringBuffer("SELECT TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.DEFINITION_ID, TAppr.KPI_VERSION_ID,"+ 
				" TAppr.DEF_SEQUENCE,TAppr.STAFF_ID, TAppr.KPI_ID, KD.DESCRIPTION AS KPI_ID_DESC,"+ 
				" KD.KPI_TYPE, CASE WHEN KD.KPI_TYPE = 'QT' AND RTRIM(LTRIM(CAST(KD.BUDGET_QUERY AS varchar(max)))) IS NOT NULL"+ 
				" THEN RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2'))) WHEN KD.KPI_TYPE = 'QT' AND "+
				" KD.RATING_TEMPLATE_ID IS NULL THEN RTRIM(LTRIM(FORMAT(TAppr.TARGET, 'N2'))) ELSE CAST(TAppr.TARGET AS varchar(max)) END AS TARGET,"+ 
				" CASE WHEN KD.KPI_TYPE = 'QT' AND RTRIM(LTRIM(CAST(KD.BUDGET_QUERY AS varchar(max)))) IS NOT NULL THEN RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2')))"+
				" WHEN KD.KPI_TYPE = 'QT' AND KD.RATING_TEMPLATE_ID IS NULL THEN RTRIM(LTRIM(FORMAT(TAppr.TARGET, 'N2'))) ELSE "+
				" (SELECT ISNULL(CAST(min(KRD.VALUE) AS nvarchar(max)), '') + ' - ' + ISNULL(CAST(max(KRD.VALUE) AS nvarchar(max)), '') AS expr"+
				" FROM KPI_RT_DETAILS  AS KRD WHERE KRD.RATING_TEMPLATE_ID = KD.RATING_TEMPLATE_ID ) END AS DISPLAY_TARGET, "+
				" RTRIM(LTRIM(FORMAT(TAppr.WEIGHTAGE, 'N2'))) AS WEIGHTAGE, TAppr.KPI_PROCESS_DET_STATUS_NT, TAppr.KPI_PROCESS_DET_STATUS,"+ 
				" TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.APPRAISE_REVIEW_COMMENTS, "+
				" TAppr.APPRAISEE_REVIEW_STATUS_NT, TAppr.APPRAISEE_REVIEW_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') AS DATE_LAST_MODIFIED,"+ 
				" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') AS DATE_CREATION, TAppr.INTERNAL_STATUS, KD.RATING_TEMPLATE_ID, "+
				" CASE WHEN RTRIM(LTRIM(CAST(KD.BUDGET_QUERY AS varchar(max)))) IS NULL THEN 'N' ELSE 'Y' END AS BUDGET_QUERY_VALUE ");

		StringBuffer strOucQuery = new StringBuffer("SELECT DISTINCT KPDD.COUNTRY, KPDD.LE_BOOK, KPDD.DEFINITION_ID,KPDD.KPI_VERSION_ID,"+ 
				" KPDD.DEF_SEQUENCE, KPDD.KPI_ID, KD.DESCRIPTION AS KPI_ID_DESC, KD.KPI_TYPE, "+
				" CASE WHEN KD.KPI_TYPE = 'QT' AND RTRIM(LTRIM(CAST(KD.BUDGET_QUERY AS varchar(max)))) IS NOT NULL THEN"+ 
				" RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2'))) WHEN KD.KPI_TYPE = 'QT' AND KD.RATING_TEMPLATE_ID IS NULL THEN RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2')))"+
				" ELSE CAST(KPDD.TARGET AS varchar(max)) END AS TARGET, "+
				" CASE WHEN KD.KPI_TYPE = 'QT' AND RTRIM(LTRIM(CAST(KD.BUDGET_QUERY AS varchar(max)))) IS NOT NULL THEN"+ 
				" RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2'))) WHEN KD.KPI_TYPE = 'QT' AND KD.RATING_TEMPLATE_ID IS NULL THEN"+ 
				" RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2'))) ELSE  ( SELECT ISNULL(CAST(min(KRD.VALUE) AS nvarchar(max)), '') + '-' + ISNULL(CAST(max(KRD.VALUE) AS nvarchar(max)), '') AS expr"+
				" FROM dbo.KPI_RT_DETAILS  AS KRD WHERE KRD.RATING_TEMPLATE_ID = KD.RATING_TEMPLATE_ID ) END AS DISPLAY_TARGET, "+
				" RTRIM(LTRIM(FORMAT(KPDD.WEIGHTAGE, 'N2'))) AS WEIGHTAGE, KPDD.KPI_PROCESS_DET_STATUS_NT, KPDD.KPI_PROCESS_DET_STATUS,"+ 
				" KPDD.MAKER, KPDD.VERIFIER, KPDD.INTERNAL_STATUS, KPDD.RECORD_INDICATOR_NT, KPDD.RECORD_INDICATOR, "+
				" KD.RATING_TEMPLATE_ID, CASE WHEN RTRIM(LTRIM(CAST(KD.BUDGET_QUERY AS varchar(max)))) IS NULL THEN 'N'"+
				" ELSE 'Y' END AS BUDGET_QUERY_VALUE");
		try
		{
			
			/*if (ValidationUtil.isValid(dObj.getKpiProcessDefId())){
				params.addElement(dObj.getKpiProcessDefId());
				CommonUtils.addToQuery("TAppr.DEFINITION_ID = ?", strStaffQuery);
				CommonUtils.addToQuery("KPDD.DEFINITION_ID = ?", strOucQuery);
			}
			if ("OUC".equalsIgnoreCase(vObject.getAssignmentType())){
				params.addElement(vObject.getVisionOuc());
				CommonUtils.addToQuery("KPD.VISION_OUC = ?", strOucQuery);
			}else if("RC".equalsIgnoreCase(vObject.getAssignmentType())){
				params.addElement(vObject.getRoleCode());
				CommonUtils.addToQuery("KPD.ROLE_CODE = ?", strOucQuery);
			}else if (ValidationUtil.isValid(dObj.getStaffId())){
				params.addElement(dObj.getStaffId());
				CommonUtils.addToQuery("TAppr.STAFF_ID = ?", strStaffQuery);
			}
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strStaffQuery);
				CommonUtils.addToQuery("KPDD.COUNTRY = ?", strOucQuery);
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strStaffQuery);
				CommonUtils.addToQuery("KPDD.LE_BOOK = ?", strOucQuery);
			}
			if (ValidationUtil.isValid(dObj.getKpiVersionId())){
				params.addElement(dObj.getKpiVersionId());
				CommonUtils.addToQuery("TAppr.KPI_VERSION_ID = ?", strStaffQuery);
				CommonUtils.addToQuery("KPDD.KPI_VERSION_ID = ?", strOucQuery);
			}*/
			String orderBy=" ORDER BY COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, DEF_SEQUENCE ";
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb = new KPIProcessDefinitionDetailsVb();
					kpiProcessDefinitionDetailsVb.setCountry(rs.getString("COUNTRY"));
					kpiProcessDefinitionDetailsVb.setLeBook(rs.getString("LE_BOOK"));
					kpiProcessDefinitionDetailsVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
					kpiProcessDefinitionDetailsVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
					kpiProcessDefinitionDetailsVb.setKpiId(rs.getString("KPI_ID"));
					kpiProcessDefinitionDetailsVb.setKpiIdDesc(rs.getString("KPI_ID_DESC"));
					kpiProcessDefinitionDetailsVb.setKpiType(rs.getString("KPI_TYPE"));
					if ("INDIVIDUAL".equalsIgnoreCase(vObject.getAssignmentType())){
						kpiProcessDefinitionDetailsVb.setStaffId(rs.getString("STAFF_ID"));
					}
					kpiProcessDefinitionDetailsVb.setKpiProcessDefSequence(rs.getString("DEF_SEQUENCE"));
					kpiProcessDefinitionDetailsVb.setTarget(rs.getString("TARGET"));
					kpiProcessDefinitionDetailsVb.setDisplayTarget(rs.getString("DISPLAY_TARGET"));
					kpiProcessDefinitionDetailsVb.setWeightage(rs.getString("WEIGHTAGE"));
					kpiProcessDefinitionDetailsVb.setKpiProcessDetailsStatusNt(rs.getInt("KPI_PROCESS_DET_STATUS_NT"));
					kpiProcessDefinitionDetailsVb.setKpiProcessDetailsStatus(rs.getInt("KPI_PROCESS_DET_STATUS"));
					kpiProcessDefinitionDetailsVb.setDbStatus(rs.getInt("KPI_PROCESS_DET_STATUS"));
					kpiProcessDefinitionDetailsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
					kpiProcessDefinitionDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
					kpiProcessDefinitionDetailsVb.setMaker(rs.getLong("MAKER"));
					kpiProcessDefinitionDetailsVb.setVerifier(rs.getLong("VERIFIER"));
					kpiProcessDefinitionDetailsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
					if ("INDIVIDUAL".equalsIgnoreCase(vObject.getAssignmentType())){
						kpiProcessDefinitionDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
						kpiProcessDefinitionDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
						kpiProcessDefinitionDetailsVb.setAppraiseReviewComments(rs.getString("APPRAISE_REVIEW_COMMENTS"));
						kpiProcessDefinitionDetailsVb.setAppraiseeReviewStatusNt(rs.getInt("APPRAISEE_REVIEW_STATUS_NT"));
						kpiProcessDefinitionDetailsVb.setAppraiseeReviewStatus(rs.getInt("APPRAISEE_REVIEW_STATUS"));
					}
					if("Y".equalsIgnoreCase(rs.getString("BUDGET_QUERY_VALUE"))){
						kpiProcessDefinitionDetailsVb.setBudgetQuery(true);
					}else{
						kpiProcessDefinitionDetailsVb.setBudgetQuery(false);
					}
					//kpiProcessDefinitionDetailsVb.setBudgetQuery((rs.getString("BUDGET_QUERY_VALUE") == "Y"? true:false));
					kpiProcessDefinitionDetailsVb.setKpiRatingTemplateId(rs.getString("RATING_TEMPLATE_ID"));
					return kpiProcessDefinitionDetailsVb;
				}
			};
			if ("INDIVIDUAL".equalsIgnoreCase(vObject.getAssignmentType())){
				strStaffQuery.append(" FROM KPI_PROCESS_DET  TAppr LEFT OUTER JOIN KPI_PROCESS_BUILD_RESULTS KPBR ON TAPPR.COUNTRY=KPBR.COUNTRY "+ 
					" AND TAppr.LE_BOOK = KPBR.LE_BOOK AND TAPPR.KPI_ID=KPBR.KPI_ID AND TAppr.DEFINITION_ID=KPBR.DEFINITION_ID"+
					" AND TAPPR.KPI_VERSION_ID=KPBR.KPI_VERSION_ID AND TAPPR.STAFF_ID=KPBR.STAFF_ID, KPI_DEFINITIONS  AS KD"+
					" WHERE TAppr.COUNTRY = KD.COUNTRY AND TAppr.LE_BOOK = KD.LE_BOOK AND KD.KPI_ID = TAppr.KPI_ID");
			
				if (ValidationUtil.isValid(dObj.getStaffId())){
					params.addElement(dObj.getStaffId());
					strStaffQuery.append(" AND TAppr.STAFF_ID = ?");
				}
				if (ValidationUtil.isValid(dObj.getKpiProcessDefId())){
					params.addElement(dObj.getKpiProcessDefId());
					CommonUtils.addToQuery("TAppr.DEFINITION_ID = ?", strStaffQuery);
				}
				if (ValidationUtil.isValid(dObj.getCountry())){
					params.addElement(dObj.getCountry());
					CommonUtils.addToQuery("TAppr.COUNTRY = ?", strStaffQuery);
				}
				if (ValidationUtil.isValid(dObj.getLeBook())){
					params.addElement(dObj.getLeBook());
					CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strStaffQuery);
				}
				if (ValidationUtil.isValid(dObj.getKpiVersionId())){
					params.addElement(dObj.getKpiVersionId());
					CommonUtils.addToQuery("TAppr.KPI_VERSION_ID = ?", strStaffQuery);
				}
				return getQueryPopupResults(dObj, new StringBuffer(), strStaffQuery, new String() , orderBy, params,  mapper);
			}else if("OUC".equalsIgnoreCase(vObject.getAssignmentType())){
				strOucQuery.append(" FROM KPI_PROCESS_DET KPDD LEFT OUTER JOIN KPI_PROCESS_BUILD_RESULTS KPBR ON KPDD.COUNTRY=KPBR.COUNTRY"+ 
						" AND KPDD.LE_BOOK=KPBR.LE_BOOK AND KPDD.KPI_ID=KPBR.KPI_ID AND KPDD.DEFINITION_ID=KPBR.DEFINITION_ID"+
						" AND KPDD.KPI_VERSION_ID=KPBR.KPI_VERSION_ID, KPI_PROCESS_DEF KPD, KPI_DEFINITIONS KD WHERE "+
						" KPDD.COUNTRY = KD.COUNTRY AND KPDD.LE_BOOK = KD.LE_BOOK AND KD.KPI_ID = KPDD.KPI_ID AND KPD.COUNTRY = KPDD.COUNTRY"+ 
						" AND KPD.LE_BOOK = KPDD.LE_BOOK AND KPD.DEFINITION_ID = KPDD.DEFINITION_ID AND KPD.KPI_VERSION_ID  = KPDD.KPI_VERSION_ID"+  
						" AND KPD.STAFF_ID = KPDD.STAFF_ID AND KPD.OUC_LEVEL_FLAG = 'Y' AND KD.KPI_ID = KPDD.KPI_ID");
				
				if (ValidationUtil.isValid(dObj.getKpiProcessDefId())){
					params.addElement(dObj.getKpiProcessDefId());
					strOucQuery.append(" AND KPDD.DEFINITION_ID = ?");
				}
				if ("OUC".equalsIgnoreCase(vObject.getAssignmentType())){
					params.addElement(vObject.getVisionOuc());
					CommonUtils.addToQuery("KPD.VISION_OUC = ?", strOucQuery);
				}
				if (ValidationUtil.isValid(dObj.getCountry())){
					params.addElement(dObj.getCountry());
					CommonUtils.addToQuery("KPDD.COUNTRY = ?", strOucQuery);
				}
				if (ValidationUtil.isValid(dObj.getLeBook())){
					params.addElement(dObj.getLeBook());
					CommonUtils.addToQuery("KPDD.LE_BOOK = ?", strOucQuery);
				}
				if (ValidationUtil.isValid(dObj.getKpiVersionId())){
					params.addElement(dObj.getKpiVersionId());
					CommonUtils.addToQuery("KPDD.KPI_VERSION_ID = ?", strOucQuery);
				}
				return getQueryPopupResults(dObj,new StringBuffer(), strOucQuery, new String() , orderBy, params, mapper);
			}else if("RC".equalsIgnoreCase(vObject.getAssignmentType())){
				strOucQuery.append(" FROM KPI_PROCESS_DET KPDD LEFT OUTER JOIN KPI_PROCESS_BUILD_RESULTS KPBR ON KPDD.COUNTRY=KPBR.COUNTRY"+ 
						" AND KPDD.LE_BOOK=KPBR.LE_BOOK AND KPDD.KPI_ID=KPBR.KPI_ID AND KPDD.DEFINITION_ID=KPBR.DEFINITION_ID"+
						" AND KPDD.KPI_VERSION_ID=KPBR.KPI_VERSION_ID, KPI_PROCESS_DEF KPD, KPI_DEFINITIONS KD WHERE "+
						" KPDD.COUNTRY = KD.COUNTRY AND KPDD.LE_BOOK = KD.LE_BOOK AND KD.KPI_ID = KPDD.KPI_ID AND KPD.COUNTRY = KPDD.COUNTRY"+ 
						" AND KPD.LE_BOOK = KPDD.LE_BOOK AND KPD.DEFINITION_ID = KPDD.DEFINITION_ID AND KPD.KPI_VERSION_ID  = KPDD.KPI_VERSION_ID"+  
						" AND KPD.STAFF_ID = KPDD.STAFF_ID AND KPD.ROLE_CODE_FLAG = 'Y' AND KD.KPI_ID = KPDD.KPI_ID");
				
				if (ValidationUtil.isValid(dObj.getKpiProcessDefId())){
					params.addElement(dObj.getKpiProcessDefId());
					strOucQuery.append(" AND KPDD.DEFINITION_ID = ?");
				}
				if("RC".equalsIgnoreCase(vObject.getAssignmentType())){
					params.addElement(vObject.getRoleCode());
					CommonUtils.addToQuery("KPD.ROLE_CODE = ?", strOucQuery);
				}
				if (ValidationUtil.isValid(dObj.getCountry())){
					params.addElement(dObj.getCountry());
					CommonUtils.addToQuery("KPDD.COUNTRY = ?", strOucQuery);
				}
				if (ValidationUtil.isValid(dObj.getLeBook())){
					params.addElement(dObj.getLeBook());
					CommonUtils.addToQuery("KPDD.LE_BOOK = ?", strOucQuery);
				}
				if (ValidationUtil.isValid(dObj.getKpiVersionId())){
					params.addElement(dObj.getKpiVersionId());
					CommonUtils.addToQuery("KPDD.KPI_VERSION_ID = ?", strOucQuery);
				}
				return getQueryPopupResults(dObj,new StringBuffer(), strOucQuery, new String() , orderBy, params, mapper);
			}
			return new ArrayList<KPIProcessDefinitionDetailsVb>(0);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strStaffQuery==null)? "strStaffQuery is Null":strStaffQuery.toString()));
			logger.error(((strOucQuery==null)? "strOucQuery is Null":strOucQuery.toString()));
			logger.error(((strOucQuery==null)? "strRoleCodeQuery is Null":strOucQuery.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<KPIProcessDefinitionDetailsVb> getMultiSelectKpi(KPIProcessDefinitionDetailsVb dObj){
		  Vector<Object> params = new Vector<Object>();
		  StringBuffer strBufApprove = new StringBuffer("SELECT BUDGET_QUERY, T1.RATING_TEMPLATE_ID, KPI_ID, DESCRIPTION,KPI_TYPE, MIN(VALUE) MIN_VALUE,  MAX(VALUE) MAX_VALUE, RTRIM(LTRIM(format((DEFAULT_WEIGHTAGE),'N2'))) DEFAULT_WEIGHTAGE FROM KPI_DEFINITIONS T1 "+ 
					"  LEFT OUTER JOIN KPI_RT_DETAILS T2 ON T1.RATING_TEMPLATE_ID = T2.RATING_TEMPLATE_ID  WHERE KPI_STATUS = 0 ");
		  try
		  {
			  if (ValidationUtil.isValid(dObj.getCountry()))
		      {
		       params.addElement(dObj.getCountry());
		       strBufApprove.append(" AND T1.COUNTRY = ? ");
		      }
		   
		   if (ValidationUtil.isValid(dObj.getLeBook()))
		      {
		       params.addElement(dObj.getLeBook());
		       strBufApprove.append(" AND T1.LE_BOOK = ? ");
		      }
		   
		   	if (ValidationUtil.isValid(dObj.getKpiId()))
		      {
		       params.addElement("%" + dObj.getKpiId().toUpperCase() + "%");
		       strBufApprove.append("AND UPPER(T1.KPI_ID) LIKE ? ");
		    }
		   	strBufApprove.append(" GROUP BY KPI_ID, DESCRIPTION, KPI_TYPE, DEFAULT_WEIGHTAGE,T1.RATING_TEMPLATE_ID,BUDGET_QUERY ");
		   String orderby = " ORDER BY KPI_ID"; 
		   return getQueryPopupResults(dObj, new StringBuffer(),strBufApprove,"",orderby, params, getKpiMapper());
		  }catch(Exception ex){
		   ex.printStackTrace();
		   logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
		   if (params != null)
		    for(int i=0 ; i< params.size(); i++)
		     logger.error("objParams[" + i + "]" + params.get(i).toString());
		   return null;
		  }
		 }
	/*public List<KPIProcessDefinitionDetailsVb> getMultiSelectKpi(KPIProcessDefinitionDetailsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT TRIM(Format(BUDGET_QUERY)) BUDGET_QUERY, T1.RATING_TEMPLATE_ID, KPI_ID, DESCRIPTION,KPI_TYPE, MIN(VALUE),  MAX(VALUE), RTRIM(LTRIM(format((DEFAULT_WEIGHTAGE),'N2'))) DEFAULT_WEIGHTAGE FROM KPI_DEFINITIONS T1, "+ 
							" KPI_RT_DETAILS T2 WHERE KPI_STATUS = 0 AND T1.RATING_TEMPLATE_ID = T2.RATING_TEMPLATE_ID(+) "+
							" GROUP BY KPI_ID, DESCRIPTION, KPI_TYPE, DEFAULT_WEIGHTAGE,T1.RATING_TEMPLATE_ID,Format(BUDGET_QUERY)");
							
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement( dObj.getCountry().toUpperCase() );
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement( dObj.getLeBook().toUpperCase() );
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getKpiId())){
				params.addElement("%" + dObj.getKpiId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.KPI_ID) LIKE ?", strBufApprove);
			} 
			String orderby = " ORDER BY KPI_ID"; 
			return getQueryPopupResults(dObj,strBufApprove, null, "",orderby, params, getKpiMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}*/
	public List<KPIProcessDefinitionDetailsVb> getQueryResultsByParent(KPIProcessDefinitionDetailsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.DEFINITION_ID, TAppr.KPI_VERSION_ID, TAppr.DEF_SEQUENCE, " +
		"TAppr.STAFF_ID, TAppr.KPI_ID, (SELECT DESCRIPTION FROM KPI_DEFINITIONS KD WHERE TAppr.COUNTRY = KD.COUNTRY AND TAppr.LE_BOOK = KD.LE_BOOK AND KD.KPI_ID = TAppr.KPI_ID) AS KPI_ID_DESC, RTRIM(LTRIM(format((TAppr.TARGET),'N2'))) as TARGET, RTRIM(LTRIM(format((TAppr.WEIGHTAGE),'N2'))) as WEIGHTAGE, TAppr.KPI_PROCESS_DET_STATUS_NT, TAppr.KPI_PROCESS_DET_STATUS," +
		"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
		"TAppr.RECORD_INDICATOR, TAppr.APPRAISE_REVIEW_COMMENTS, TAppr.APPRAISEE_REVIEW_STATUS_NT, TAppr.APPRAISEE_REVIEW_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
		"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS" +
		" From KPI_PROCESS_DET TAppr  ");
		try
		{
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getKpiProcessDetailsStatus() != -1){
				params.addElement(new Integer(dObj.getKpiProcessDetailsStatus()));
				CommonUtils.addToQuery("TAppr.KPI_PROCESS_DET_STATUS = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getKpiProcessDefId())){
				params.addElement(dObj.getKpiProcessDefId());
				CommonUtils.addToQuery("TAppr.DEFINITION_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getKpiVersionId())){
				params.addElement(dObj.getKpiVersionId());
				CommonUtils.addToQuery("TAppr.KPI_VERSION_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getStaffId())){
				params.addElement(dObj.getStaffId());
				CommonUtils.addToQuery("TAppr.STAFF_ID = ?", strBufApprove);
			}			
			if (ValidationUtil.isValid(dObj.getKpiProcessDefSequence())){
				params.addElement(dObj.getKpiProcessDefSequence());
				CommonUtils.addToQuery("TAppr.DEF_SEQUENCE = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getKpiId())){
				params.addElement(dObj.getKpiId());
				CommonUtils.addToQuery("TAppr.KPI_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTarget())){
				params.addElement(dObj.getTarget());
				CommonUtils.addToQuery("TAppr.TARGET = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getWeightage())){
				params.addElement(dObj.getWeightage());
				CommonUtils.addToQuery("TAppr.WEIGHTAGE = ?", strBufApprove);
			}
			CommonUtils.addToQuery("TAppr.KPI_PROCESS_DET_STATUS = 0 ", strBufApprove);
			String orderBy=" ORDER BY COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, DEF_SEQUENCE ";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String() , orderBy, params);
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}	
	public List<KPIProcessDefinitionDetailsVb> getQueryResultsForAllKpis(KPIProcessDefinitionDetailsVb dObj){
		setServiceDefaults();
		List<KPIProcessDefinitionDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, DEF_SEQUENCE, STAFF_ID, KPI_ID," +
				"(SELECT DESCRIPTION FROM KPI_DEFINITIONS KD WHERE TAppr.COUNTRY = KD.COUNTRY AND TAppr.LE_BOOK = KD.LE_BOOK AND KD.KPI_ID = TAppr.KPI_ID) AS KPI_ID_DESC , TARGET, " +
				"WEIGHTAGE, KPI_PROCESS_DET_STATUS_NT, KPI_PROCESS_DET_STATUS," +
				"MAKER, VERIFIER, RECORD_INDICATOR_NT," +
				"RECORD_INDICATOR, APPRAISE_REVIEW_COMMENTS, APPRAISEE_REVIEW_STATUS_NT, APPRAISEE_REVIEW_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS" +
				" From KPI_PROCESS_DET TAppr " + 
				"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND KPI_PROCESS_DET_STATUS = 0 ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getKpiProcessDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getStaffId();
		objParams[4] = dObj.getKpiVersionId();

		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}	
	public List<KPIProcessDefinitionDetailsVb> getQueryResultsForReview(KPIProcessDefinitionDetailsVb dObj, int intStatus){
		setServiceDefaults();
		List<KPIProcessDefinitionDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, DEF_SEQUENCE, STAFF_ID, KPI_ID," +
				"(SELECT DESCRIPTION FROM KPI_DEFINITIONS KD WHERE TAppr.COUNTRY = KD.COUNTRY AND TAppr.LE_BOOK = KD.LE_BOOK AND KD.KPI_ID = TAppr.KPI_ID) AS KPI_ID_DESC , TARGET, " +
				"WEIGHTAGE, KPI_PROCESS_DET_STATUS_NT, KPI_PROCESS_DET_STATUS," +
				"MAKER, VERIFIER, RECORD_INDICATOR_NT," +
				"RECORD_INDICATOR, APPRAISE_REVIEW_COMMENTS, APPRAISEE_REVIEW_STATUS_NT, APPRAISEE_REVIEW_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS" +
				" From KPI_PROCESS_DET TAppr " + 
				"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND KPI_ID = ? ");
			String strQueryPend = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, DEF_SEQUENCE, STAFF_ID, KPI_ID," +
				"(SELECT DESCRIPTION FROM KPI_DEFINITIONS KD WHERE TPend.COUNTRY = KD.COUNTRY AND TPend.LE_BOOK = KD.LE_BOOK AND KD.KPI_ID = TPend.KPI_ID) AS KPI_ID_DESC, TARGET, " +
				"WEIGHTAGE, KPI_PROCESS_DET_STATUS_NT, KPI_PROCESS_DET_STATUS," +
				"MAKER, VERIFIER, RECORD_INDICATOR_NT," +
				"RECORD_INDICATOR, APPRAISE_REVIEW_COMMENTS, APPRAISEE_REVIEW_STATUS_NT, APPRAISEE_REVIEW_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS" +
				" From KPI_PROCESS_DET_PEND TPend " + 
				"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND KPI_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getKpiProcessDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getStaffId();
		objParams[4] = dObj.getKpiVersionId();
		objParams[5] = dObj.getKpiId();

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
			logger.error("Error: getQueryResults Exception :   ");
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
	@Override
	protected List<KPIProcessDefinitionDetailsVb> selectApprovedRecord(KPIProcessDefinitionDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<KPIProcessDefinitionDetailsVb> doSelectPendingRecord(KPIProcessDefinitionDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(KPIProcessDefinitionDetailsVb records){return records.getKpiProcessDetailsStatus();}
	@Override
	protected void setStatus(KPIProcessDefinitionDetailsVb vObject,int status){vObject.setKpiProcessDetailsStatus(status);}
	@Override
	protected int doInsertionAppr(KPIProcessDefinitionDetailsVb vObject){
		String query = "Insert Into KPI_PROCESS_DET ( DEFINITION_ID, DEF_SEQUENCE, COUNTRY, LE_BOOK, KPI_VERSION_ID, KPI_ID, STAFF_ID, " +
			"TARGET, WEIGHTAGE, KPI_PROCESS_DET_STATUS_NT, KPI_PROCESS_DET_STATUS, " +
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, APPRAISE_REVIEW_COMMENTS, APPRAISEE_REVIEW_STATUS_NT, APPRAISEE_REVIEW_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? , GetDate(), GetDate())";
		Object[] args = {vObject.getKpiProcessDefId(), vObject.getKpiProcessDefSequence(),vObject.getCountry(), vObject.getLeBook(),
			vObject.getKpiVersionId(), vObject.getKpiId(), vObject.getStaffId(),vObject.getTarget(), vObject.getWeightage(), vObject.getKpiProcessDetailsStatusNt(), vObject.getKpiProcessDetailsStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getAppraiseReviewComments(), vObject.getAppraiseeReviewStatusNt(), vObject.getAppraiseeReviewStatus(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(KPIProcessDefinitionDetailsVb vObject){
		String query = "Insert Into KPI_PROCESS_DET_PEND ( DEFINITION_ID, DEF_SEQUENCE, COUNTRY, LE_BOOK, KPI_VERSION_ID, KPI_ID, STAFF_ID, " +
		"TARGET, WEIGHTAGE, KPI_PROCESS_DET_STATUS_NT, KPI_PROCESS_DET_STATUS, " +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, APPRAISE_REVIEW_COMMENTS, APPRAISEE_REVIEW_STATUS_NT, APPRAISEE_REVIEW_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, "+
		"DATE_LAST_MODIFIED, DATE_CREATION) "+
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? , GetDate(), GetDate())";
	Object[] args = {vObject.getKpiProcessDefId(), vObject.getKpiProcessDefSequence(),vObject.getCountry(), vObject.getLeBook(),
		vObject.getKpiVersionId(), vObject.getKpiId(), vObject.getStaffId(),vObject.getTarget(), vObject.getWeightage(), vObject.getKpiProcessDetailsStatusNt(), vObject.getKpiProcessDetailsStatus(), 
		vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getAppraiseReviewComments(), vObject.getAppraiseeReviewStatusNt(), vObject.getAppraiseeReviewStatus(),vObject.getMaker(),
		vObject.getVerifier(), vObject.getInternalStatus()};  
   
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(KPIProcessDefinitionDetailsVb vObject){
		String query = "Insert Into KPI_PROCESS_DET_PEND( DEFINITION_ID, DEF_SEQUENCE, COUNTRY, LE_BOOK, KPI_VERSION_ID, KPI_ID, STAFF_ID, " +
		"TARGET, WEIGHTAGE, KPI_PROCESS_DET_STATUS_NT, KPI_PROCESS_DET_STATUS, " +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, APPRAISE_REVIEW_COMMENTS, APPRAISEE_REVIEW_STATUS_NT, APPRAISEE_REVIEW_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, "+
		"DATE_LAST_MODIFIED, DATE_CREATION) "+
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ? , GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getKpiProcessDefId(), vObject.getKpiProcessDefSequence(),vObject.getCountry(), vObject.getLeBook(),
				vObject.getKpiVersionId(), vObject.getKpiId(), vObject.getStaffId(),vObject.getTarget(), vObject.getWeightage(), vObject.getKpiProcessDetailsStatusNt(), vObject.getKpiProcessDetailsStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(KPIProcessDefinitionDetailsVb vObject){
		String query = "Update KPI_PROCESS_DET Set DEF_SEQUENCE = ?, TARGET = ? , WEIGHTAGE = ?, KPI_PROCESS_DET_STATUS = ?," +
		"RECORD_INDICATOR = ?, APPRAISE_REVIEW_COMMENTS = ?, APPRAISEE_REVIEW_STATUS_NT = ?, APPRAISEE_REVIEW_STATUS = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? " +
		"Where DEFINITION_ID = ? AND KPI_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ? ";
	Object[] args = {vObject.getKpiProcessDefSequence(), vObject.getTarget(), vObject.getWeightage(), vObject.getKpiProcessDetailsStatus(),
		vObject.getRecordIndicator(), vObject.getAppraiseReviewComments(), vObject.getAppraiseeReviewStatusNt(), vObject.getAppraiseeReviewStatus(),vObject.getMaker(), vObject.getVerifier(),
		vObject.getInternalStatus(), vObject.getKpiProcessDefId(), vObject.getKpiId(), 
		vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(KPIProcessDefinitionDetailsVb vObject){
	String query = "Update KPI_PROCESS_DET_PEND Set  DEF_SEQUENCE = ?, TARGET = ? , WEIGHTAGE = ?, KPI_PROCESS_DET_STATUS = ?," +
		"RECORD_INDICATOR = ?, APPRAISE_REVIEW_COMMENTS = ?, APPRAISEE_REVIEW_STATUS_NT = ?, APPRAISEE_REVIEW_STATUS = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? " +
		"Where DEFINITION_ID = ? AND KPI_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ? ";
	Object[] args = {vObject.getKpiProcessDefSequence(), vObject.getTarget(), vObject.getWeightage(), vObject.getKpiProcessDetailsStatus(),
		vObject.getRecordIndicator(), vObject.getAppraiseReviewComments(), vObject.getAppraiseeReviewStatusNt(), vObject.getAppraiseeReviewStatus(),vObject.getMaker(), vObject.getVerifier(),
		vObject.getInternalStatus(), vObject.getKpiProcessDefId(), vObject.getKpiId(), 
		vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(KPIProcessDefinitionDetailsVb vObject){
		String query = "Delete From KPI_PROCESS_DET Where DEFINITION_ID = ? AND KPI_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ? ";
		Object[] args = {vObject.getKpiProcessDefId(), vObject.getKpiId(), vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(KPIProcessDefinitionDetailsVb vObject){
		String query = "Delete From KPI_PROCESS_DET_PEND Where DEFINITION_ID = ? AND KPI_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ? ";
		Object[] args = {vObject.getKpiProcessDefId(), vObject.getKpiId(), vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(KPIProcessDefinitionDetailsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "DEFINITION_ID:" + vObject.getKpiProcessDefId();
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + "LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + "STAFF_ID:" + vObject.getStaffId();
			strErrMsg =  strErrMsg + "KPI_VERSION_ID:" + vObject.getKpiVersionId();
			strErrMsg =  strErrMsg + "DEF_SEQUENCE:" + vObject.getKpiProcessDefSequence();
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
	protected String getAuditString(KPIProcessDefinitionDetailsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getCountry() != null)
			strAudit.append(vObject.getCountry().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getKpiId() != null)
			strAudit.append(vObject.getKpiId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");		
		if(vObject.getLeBook() != null)
			strAudit.append(vObject.getLeBook().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getKpiProcessDefId() != null)
			strAudit.append(vObject.getKpiProcessDefId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getKpiVersionId() != null)
			strAudit.append(vObject.getKpiVersionId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getKpiProcessDefSequence() != null)
			strAudit.append(vObject.getKpiProcessDefSequence().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");		
		if(vObject.getStaffId() != null)
			strAudit.append(vObject.getStaffId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getTarget() != null)
			strAudit.append(vObject.getTarget().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getWeightage() != null)
			strAudit.append(vObject.getWeightage().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAppraiseReviewComments() != null)
			strAudit.append(vObject.getAppraiseReviewComments().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getAppraiseeReviewStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getAppraiseeReviewStatus());
		strAudit.append("!|#");		
		strAudit.append(vObject.getKpiProcessDetailsStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getKpiProcessDetailsStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator() == -1)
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
	protected void setServiceDefaults(){
		serviceName = "KPIProcessDetails";
		serviceDesc = CommonUtils.getResourceManger().getString("kpiProcess")+" "+CommonUtils.getResourceManger().getString("details");
		tableName = "KPI_PROCESS_DET";
		childTableName = "KPI_PROCESS_DET";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
		
	public int getCountOfKpiRejectd(KPIProcessDefinitionVb dObj) {
		setServiceDefaults();
		final int intKeyFieldsCount = 5;
		int count = 0;
		String strQueryAppr = new String("select count(1) From KPI_PROCESS_DET TAppr " + 
				"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND APPRAISEE_REVIEW_STATUS = 2 AND KPI_PROCESS_DET_STATUS = 0 ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getKpiProcessDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getStaffId();
		objParams[4] = dObj.getKpiVersionId();

		try
		{
			count = getJdbcTemplate().queryForInt(strQueryAppr.toString(),objParams);
			return count;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return count;
		}
	}	
	public int getCountOfAppraiseRejectd(KPIProcessDefinitionVb dObj) {
		setServiceDefaults();
		final int intKeyFieldsCount = 5;
		int count = 0;
		String strQueryAppr = new String("select count(1) From KPI_ROUTING TAppr " + 
				"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND APPRISEE_REVIEW_STATUS = 2 AND ROUTING_STATUS = 0 ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getKpiProcessDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getStaffId();
		objParams[4] = dObj.getKpiVersionId();

		try
		{
			count = getJdbcTemplate().queryForInt(strQueryAppr.toString(),objParams);
			return count;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return count;
		}
	}	
	
}
