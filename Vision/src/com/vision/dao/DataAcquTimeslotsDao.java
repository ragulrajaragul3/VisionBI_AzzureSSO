package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.DataAcquTimeslotsVb;

public class DataAcquTimeslotsDao extends AbstractDao<DataAcquTimeslotsVb> {
	private final String CurBusDay = "CBD";
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquTimeslotsVb dataAcquTimeslotsVb = new DataAcquTimeslotsVb();
				dataAcquTimeslotsVb.setCategorytype(rs.getString("CATEGORY_TYPE"));
				dataAcquTimeslotsVb.setCategorytypeat(rs.getInt("CATEGORY_TYPE_AT"));
				dataAcquTimeslotsVb.setFrequencyprocess(rs.getString("FREQUENCY_PROCESS"));
				dataAcquTimeslotsVb.setFrequencyprocessat(rs.getInt("FREQUENCY_PROCESS_AT"));
				dataAcquTimeslotsVb.setAcquisitionProcessTypeAT(rs.getInt("ACQUISITION_PROCESS_TYPE_AT"));
				dataAcquTimeslotsVb.setAcquisitionProcessType(rs.getString("ACQUISITION_PROCESS_TYPE"));
				dataAcquTimeslotsVb.setAdfstarttime(rs.getString("START_TIME"));
				dataAcquTimeslotsVb.setAdfendtime(rs.getString("END_TIME"));
				dataAcquTimeslotsVb.setDbStatus(rs.getInt("ACQU_TIMESLOT_STATUS"));
				dataAcquTimeslotsVb.setAcqutimeslotstatusnt(rs.getInt("ACQU_TIMESLOT_STATUS_NT"));
				dataAcquTimeslotsVb.setAcqutimeslotstatus(rs.getInt("ACQU_TIMESLOT_STATUS"));
				dataAcquTimeslotsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				dataAcquTimeslotsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				dataAcquTimeslotsVb.setMaker(rs.getLong("MAKER"));
				dataAcquTimeslotsVb.setVerifier(rs.getLong("VERIFIER"));
				dataAcquTimeslotsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				dataAcquTimeslotsVb.setDateCreation(rs.getString("DATE_CREATION"));
				dataAcquTimeslotsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				
				dataAcquTimeslotsVb.setAutoAuthorizationTime(rs.getString("AUTOAUTH_TIME"));
				dataAcquTimeslotsVb.setTimeSlotL1(rs.getString("ALERT1_TIMESLOT"));
				dataAcquTimeslotsVb.setTimeSlotL2(rs.getString("ALERT2_TIMESLOT"));
				dataAcquTimeslotsVb.setTimeSlotL3(rs.getString("ALERT3_TIMESLOT"));
				
/*				String[] AdfTempStartDay=dataAcquTimeslotsVb.getAdfstarttime().split("\\s+");
				String Temp=AdfTempStartDay[0];
				dataAcquTimeslotsVb.setAdfstarttime(AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "+AdfTempStartDay[3]);
				String[] Temp1=Temp.split("-");
				if(Temp1[0].substring(0, 1).equalsIgnoreCase("0")){
					dataAcquTimeslotsVb.setAdfStartDay(Temp1[0].substring(1, 2));
				}else{
					dataAcquTimeslotsVb.setAdfStartDay(Temp1[0]);					
				}*/
				
				String convertedDate  = DateTimeToCBD(dataAcquTimeslotsVb.getAdfstarttime());
				String convertedTime = dataAcquTimeslotsVb.getAdfstarttime().substring(dataAcquTimeslotsVb.getAdfstarttime().indexOf(" ")+1, dataAcquTimeslotsVb.getAdfstarttime().length());
				dataAcquTimeslotsVb.setAdfStartDay(convertedDate);
				dataAcquTimeslotsVb.setAdfstarttime(convertedTime);	
				
				/*String[] AdfTempEndDay=dataAcquTimeslotsVb.getAdfendtime().split("\\s+");
				String Temp =AdfTempEndDay[0];
				dataAcquTimeslotsVb.setAdfendtime(AdfTempEndDay[1]+" "+AdfTempEndDay[2]+" "+AdfTempEndDay[3]);
				String[] Temp2=Temp.split("-");
				if(Temp2[0].substring(0, 1).equalsIgnoreCase("0")){
					dataAcquTimeslotsVb.setAdfEndDay(Temp2[0].substring(1, 2));
				}else{
					dataAcquTimeslotsVb.setAdfEndDay(Temp2[0]);					
				}*/
				
				String convertedAdfEndDate  = DateTimeToCBD(dataAcquTimeslotsVb.getAdfendtime());
				String convertedAdfEndTime = dataAcquTimeslotsVb.getAdfendtime().substring(dataAcquTimeslotsVb.getAdfendtime().indexOf(" ")+1, dataAcquTimeslotsVb.getAdfendtime().length());
				dataAcquTimeslotsVb.setAdfEndDay(convertedAdfEndDate);
				dataAcquTimeslotsVb.setAdfendtime(convertedAdfEndTime);	
				
				/*String[] NonAdfTempStartDay=dataAcquTimeslotsVb.getNonadfstarttime().split("\\s+");
				Temp=NonAdfTempStartDay[0];
				dataAcquTimeslotsVb.setNonadfstarttime(NonAdfTempStartDay[1]+" "+NonAdfTempStartDay[2]+" "+NonAdfTempStartDay[3]);
				String[] Temp3=Temp.split("-");
				if(Temp3[0].substring(0, 1).equalsIgnoreCase("0")){
					dataAcquTimeslotsVb.setUploadStartDay(Temp3[0].substring(1, 2));
				}else{
					dataAcquTimeslotsVb.setUploadStartDay(Temp3[0]);					
				}*/
				
				
/*				String[] NonAdfTempEndDay=dataAcquTimeslotsVb.getNonadfendtime().split("\\s+");
				Temp=NonAdfTempEndDay[0];
				dataAcquTimeslotsVb.setNonadfendtime(NonAdfTempEndDay[1]+" "+NonAdfTempEndDay[2]+" "+NonAdfTempEndDay[3]);
				String[] Temp4=Temp.split("-");
				if(Temp4[0].substring(0, 1).equalsIgnoreCase("0")){
					dataAcquTimeslotsVb.setUploadEndDay(Temp4[0].substring(1, 2));
				}else{
					dataAcquTimeslotsVb.setUploadEndDay(Temp4[0]);					
				}*/
				
				if (ValidationUtil.isValid(dataAcquTimeslotsVb.getTimeSlotL1())) {
					convertedDate = DateTimeToCBD(dataAcquTimeslotsVb.getTimeSlotL1());
					convertedTime = dataAcquTimeslotsVb.getTimeSlotL1().substring(
							dataAcquTimeslotsVb.getTimeSlotL1().indexOf(" ") + 1,
							dataAcquTimeslotsVb.getTimeSlotL1().length());
					dataAcquTimeslotsVb.setTimeslotDay1(convertedDate);
					dataAcquTimeslotsVb.setTimeSlotL1(convertedTime);
					/*
					 * String[] AdfTempStartDay=dataAcquTimeslotsVb.
					 * getTimeSlotL1().split("\\s+"); String
					 * Temp=AdfTempStartDay[0];
					 * dataAcquTimeslotsVb.setTimeSlotL1(
					 * AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "
					 * +AdfTempStartDay[3]); String[] Temp1=Temp.split("-");
					 * if("0".equalsIgnoreCase(Temp1[0].substring(0, 1))){
					 * dataAcquTimeslotsVb.setTimeslotDay1(Temp1[0].
					 * substring(1, 2)); }else{
					 * dataAcquTimeslotsVb.setTimeslotDay1(Temp1[0]);
					 * }
					 */
				} else {
					dataAcquTimeslotsVb.setTimeSlotL1("");
				}

				if (ValidationUtil.isValid(dataAcquTimeslotsVb.getTimeSlotL2())) {
					convertedDate = DateTimeToCBD(dataAcquTimeslotsVb.getTimeSlotL2());
					convertedTime = dataAcquTimeslotsVb.getTimeSlotL2().substring(
							dataAcquTimeslotsVb.getTimeSlotL2().indexOf(" ") + 1,
							dataAcquTimeslotsVb.getTimeSlotL2().length());
					dataAcquTimeslotsVb.setTimeslotDay2(convertedDate);
					dataAcquTimeslotsVb.setTimeSlotL2(convertedTime);
					/*
					 * String[] AdfTempStartDay=dataAcquTimeslotsVb.
					 * getTimeSlotL2().split("\\s+"); String
					 * Temp=AdfTempStartDay[0];
					 * dataAcquTimeslotsVb.setTimeSlotL2(
					 * AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "
					 * +AdfTempStartDay[3]); String[] Temp1=Temp.split("-");
					 * if("0".equalsIgnoreCase(Temp1[0].substring(0, 1))){
					 * dataAcquTimeslotsVb.setTimeslotDay2(Temp1[0].
					 * substring(1, 2)); }else{
					 * dataAcquTimeslotsVb.setTimeslotDay2(Temp1[0]);
					 * }
					 */
				} else {
					dataAcquTimeslotsVb.setTimeSlotL2("");
				}

				if (ValidationUtil.isValid(dataAcquTimeslotsVb.getTimeSlotL3())) {
					convertedDate = DateTimeToCBD(dataAcquTimeslotsVb.getTimeSlotL3());
					convertedTime = dataAcquTimeslotsVb.getTimeSlotL3().substring(
							dataAcquTimeslotsVb.getTimeSlotL3().indexOf(" ") + 1,
							dataAcquTimeslotsVb.getTimeSlotL3().length());
					dataAcquTimeslotsVb.setTimeslotDay3(convertedDate);
					dataAcquTimeslotsVb.setTimeSlotL3(convertedTime);
					/*
					 * String[] AdfTempStartDay=dataAcquTimeslotsVb.
					 * getTimeSlotL3().split("\\s+"); String
					 * Temp=AdfTempStartDay[0];
					 * dataAcquTimeslotsVb.setTimeSlotL3(
					 * AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "
					 * +AdfTempStartDay[3]); String[] Temp1=Temp.split("-");
					 * if("0".equalsIgnoreCase(Temp1[0].substring(0, 1))){
					 * dataAcquTimeslotsVb.setTimeslotDay3(Temp1[0].
					 * substring(1, 2)); }else{
					 * dataAcquTimeslotsVb.setTimeslotDay3(Temp1[0]);
					 * }
					 */
				} else {
					dataAcquTimeslotsVb.setTimeSlotL3("");
				}
				if (ValidationUtil.isValid(dataAcquTimeslotsVb.getAutoAuthorizationTime())) {
					convertedDate = DateTimeToCBD(dataAcquTimeslotsVb.getAutoAuthorizationTime());
					convertedTime = dataAcquTimeslotsVb.getAutoAuthorizationTime().substring(
							dataAcquTimeslotsVb.getAutoAuthorizationTime().indexOf(" ") + 1,
							dataAcquTimeslotsVb.getAutoAuthorizationTime().length());
					dataAcquTimeslotsVb.setAutoAuthorizationDay(convertedDate);
					dataAcquTimeslotsVb.setAutoAuthorizationTime(convertedTime);
					/*
					 * String[] AdfTempStartDay=dataAcquTimeslotsVb.
					 * getAutoAuthorizationTime().split("\\s+"); String
					 * Temp=AdfTempStartDay[0];
					 * dataAcquTimeslotsVb.setAutoAuthorizationTime(
					 * AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "
					 * +AdfTempStartDay[3]); String[] Temp1=Temp.split("-");
					 * if("0".equalsIgnoreCase(Temp1[0].substring(0, 1))){
					 * dataAcquTimeslotsVb.setAutoAuthorizationDay(
					 * Temp1[0].substring(1, 2)); }else{
					 * dataAcquTimeslotsVb.setAutoAuthorizationDay(
					 * Temp1[0]); }
					 */
				} else {
					dataAcquTimeslotsVb.setAutoAuthorizationTime("");
				}
				return dataAcquTimeslotsVb;
			}
		};
		return mapper;
	}
	
	public List<DataAcquTimeslotsVb> getQueryPopupResults(DataAcquTimeslotsVb dObj){
		
		
		String AdfStartDay=TimeDateModifier(dObj.getAdfStartDay(),dObj.getAdfstarttime());
				
		String AdfEndDay=TimeDateModifier(dObj.getAdfEndDay(),dObj.getAdfendtime());
		
		String AdfTempSlotDay1 = TimeDateModifier(dObj.getTimeslotDay1(), dObj.getTimeSlotL1());
		String AdfTempSlotDay2 = TimeDateModifier(dObj.getTimeslotDay2(), dObj.getTimeSlotL2());
		String AdfTempSlotDay3 = TimeDateModifier(dObj.getTimeslotDay3(), dObj.getTimeSlotL3());
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.CATEGORY_TYPE_AT ," +
				" TAppr.CATEGORY_TYPE , TAppr.FREQUENCY_PROCESS_AT , TAppr.FREQUENCY_PROCESS , TAppr.ACQUISITION_PROCESS_TYPE_AT, TAppr.ACQUISITION_PROCESS_TYPE," +
				"format(TAppr.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME ,format(TAppr.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME ," +
				" TAppr.ACQU_TIMESLOT_STATUS_NT ,TAppr.ACQU_TIMESLOT_STATUS , " +
				" TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				" TAppr.RECORD_INDICATOR, format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS, "
				+ "Format(TAppr.ALERT1_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT1_TIMESLOT, "
				+ "Format(TAppr.ALERT2_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT2_TIMESLOT, "
				+ "Format(TAppr.ALERT3_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT3_TIMESLOT,"
				+ "Format(TAppr.AUTOAUTH_TIME,'dd-MM-yyyy HH : mm')AUTOAUTH_TIME   " +
				" From ADF_ACQUISITION_TIMESLOT TAppr  ");
		String strWhereNotExists = new String( " Not Exists (Select 'X' From ADF_ACQUISITION_TIMESLOT_PEND TPend Where TPend.CATEGORY_TYPE = TAppr.CATEGORY_TYPE"
				+ " And TPend.FREQUENCY_PROCESS = TAppr.FREQUENCY_PROCESS and TAppr.ACQUISITION_PROCESS_TYPE = TPend.ACQUISITION_PROCESS_TYPE)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.CATEGORY_TYPE_AT ," +
				"TPend.CATEGORY_TYPE , TPend.FREQUENCY_PROCESS_AT ,TPend.FREQUENCY_PROCESS  ,TPend. ACQUISITION_PROCESS_TYPE_AT, TPend.ACQUISITION_PROCESS_TYPE, " +
				"format(TPend.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME,format(TPend.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME," + 
				"TPend.ACQU_TIMESLOT_STATUS_NT ,TPend.ACQU_TIMESLOT_STATUS , " +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS, "
				+ " Format(TPend.ALERT1_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT1_TIMESLOT, "
				+ "Format(TPend.ALERT2_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT2_TIMESLOT, "
				+ "Format(TPend.ALERT3_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT3_TIMESLOT,"
				+ "Format(TPend.AUTOAUTH_TIME,'dd-MM-yyyy HH : mm')AUTOAUTH_TIME  " +
				" From ADF_ACQUISITION_TIMESLOT_PEND TPend ");
		try
		{
			
			//check if the column [ACQU_TIMESLOT_STATUS] should be included in the query
			if (dObj.getAcqutimeslotstatus() != -1){
				params.addElement(new Integer(dObj.getAcqutimeslotstatus()));
				CommonUtils.addToQuery("TAppr.ACQU_TIMESLOT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACQU_TIMESLOT_STATUS = ?", strBufPending);
			}
			//check if the column [CATEGORY_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCategorytype()) && !"-1".equalsIgnoreCase(dObj.getCategorytype()))
			{
				params.addElement(dObj.getCategorytype().toUpperCase());
				CommonUtils.addToQuery("TAppr.CATEGORY_TYPE =  ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CATEGORY_TYPE =  ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAcquisitionProcessType()) && !"-1".equalsIgnoreCase(dObj.getAcquisitionProcessType()))
			{
				params.addElement(dObj.getAcquisitionProcessType().toUpperCase());
				CommonUtils.addToQuery("TAppr.ACQUISITION_PROCESS_TYPE =  ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACQUISITION_PROCESS_TYPE =  ?", strBufPending);
			}
			//check if the column [FREQUENCY_PROCESS] should be included in the query
			if (ValidationUtil.isValid(dObj.getFrequencyprocess()) && !"-1".equalsIgnoreCase(dObj.getFrequencyprocess()))
			{
				params.addElement(dObj.getFrequencyprocess().toUpperCase());
				CommonUtils.addToQuery("TAppr.FREQUENCY_PROCESS =  ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FREQUENCY_PROCESS =  ?", strBufPending);
			}
			
			//check if the column [START_TIME] should be included in the query
			if (ValidationUtil.isValid(AdfStartDay))
			{
				params.addElement(AdfStartDay);
				CommonUtils. addToQuery("TAppr.START_TIME = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.START_TIME = CONVERT(datetime, ?, 103) ", strBufPending);
			}
			//check if the column [END_TIME] should be included in the query
			if (ValidationUtil.isValid(AdfEndDay))
			{
				params.addElement(AdfEndDay);
				CommonUtils. addToQuery("TAppr.END_TIME = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.END_TIME = CONVERT(datetime, ?, 103) ", strBufPending);
			}
			if (ValidationUtil.isValid(AdfTempSlotDay1)) {
				params.addElement(AdfTempSlotDay1);
				CommonUtils.addToQuery("TAppr.ALERT1_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.ALERT1_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufPending);
			}
			
			if (ValidationUtil.isValid(AdfTempSlotDay2)) {
				params.addElement(AdfTempSlotDay2);
				CommonUtils.addToQuery("TAppr.ALERT2_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.ALERT2_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufPending);
			}
			
			if (ValidationUtil.isValid(AdfTempSlotDay3)) {
				params.addElement(AdfTempSlotDay3);
				CommonUtils.addToQuery("TAppr.ALERT3_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.ALERT3_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufPending);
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
			String orderBy=" Order By CATEGORY_TYPE, FREQUENCY_PROCESS ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	public List<DataAcquTimeslotsVb> getQueryResults(DataAcquTimeslotsVb dObj, int intStatus){

		List<DataAcquTimeslotsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.CATEGORY_TYPE_AT ," +
				    "TAppr.CATEGORY_TYPE , TAppr.FREQUENCY_PROCESS_AT ,TAppr.FREQUENCY_PROCESS , TAppr.ACQUISITION_PROCESS_TYPE_AT, TAppr.ACQUISITION_PROCESS_TYPE , format(TAppr.END_TIME, 'DD-MM-YYYY ')ADF_END_TIME1," +
				    "format(TAppr.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME ,format(TAppr.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME ," +
				    "TAppr.ACQU_TIMESLOT_STATUS_NT ,TAppr.ACQU_TIMESLOT_STATUS , " +
				    "TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				    "TAppr.RECORD_INDICATOR, format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				    "format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS,"
				    + "Format(TAppr.ALERT1_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT1_TIMESLOT, "
				    + "Format(TAppr.ALERT2_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT2_TIMESLOT, Format(TAppr.ALERT3_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT3_TIMESLOT,"
				    + "Format(TAppr.AUTOAUTH_TIME,'dd-MM-yyyy HH : mm')AUTOAUTH_TIME   " +
				    " From ADF_ACQUISITION_TIMESLOT TAppr  " +
				    "Where TAppr.CATEGORY_TYPE = ? AND TAppr.FREQUENCY_PROCESS = ?  and TAppr.ACQUISITION_PROCESS_TYPE = ? ");
			String strQueryPend = new String("Select TPend.CATEGORY_TYPE_AT ," +
				    "TPend.CATEGORY_TYPE , TPend.FREQUENCY_PROCESS_AT ,TPend.FREQUENCY_PROCESS , TPend.ACQUISITION_PROCESS_TYPE_AT, TPend.ACQUISITION_PROCESS_TYPE, format(TPend.END_TIME, 'DD-MM-YYYY ')ADF_END_TIME1," +
				    "format(TPend.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME ,format(TPend.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME ," +
				    "TPend.ACQU_TIMESLOT_STATUS_NT ,TPend.ACQU_TIMESLOT_STATUS , " +
				    "TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT, " +
				    "TPend.RECORD_INDICATOR, format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				    "format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS, "
				    + " Format(TPend.ALERT1_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT1_TIMESLOT, "
				    + " Format(TPend.ALERT2_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT2_TIMESLOT, "
				    + "Format(TPend.ALERT3_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT3_TIMESLOT,"
				    + "Format(TPend.AUTOAUTH_TIME,'dd-MM-yyyy HH : mm')AUTOAUTH_TIME  " +
				    " From ADF_ACQUISITION_TIMESLOT_PEND TPend  " +
				    "Where TPend.CATEGORY_TYPE = ? AND TPend.FREQUENCY_PROCESS = ? and TPend.ACQUISITION_PROCESS_TYPE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCategorytype());//[CATEGORY_TYPE]
		objParams[1] = new String(dObj.getFrequencyprocess());//[FREQUENCY_PROCESS]
		objParams[2] = new String(dObj.getAcquisitionProcessType());//[FREQUENCY_PROCESS]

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
	protected List<DataAcquTimeslotsVb> selectApprovedRecord(DataAcquTimeslotsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<DataAcquTimeslotsVb> doSelectPendingRecord(DataAcquTimeslotsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(DataAcquTimeslotsVb records){return records.getAcqutimeslotstatus();}
	@Override
	protected void setStatus(DataAcquTimeslotsVb vObject,int status){vObject.setAcqutimeslotstatus(status);}
	@Override
	protected int doInsertionAppr(DataAcquTimeslotsVb vObject){
		
		String AdfStartDay=TimeDateModifier(vObject.getAdfStartDay(),vObject.getAdfstarttime());
		
		String AdfEndDay=TimeDateModifier(vObject.getAdfEndDay(),vObject.getAdfendtime());
		
		String Time1 = TimeDateModifier(vObject.getTimeslotDay1(), vObject.getTimeSlotL1());
		String Time2 = TimeDateModifier(vObject.getTimeslotDay2(), vObject.getTimeSlotL2());
		String Time3 = TimeDateModifier(vObject.getTimeslotDay3(), vObject.getTimeSlotL3());
		String AutoTime = TimeDateModifier(vObject.getAutoAuthorizationDay(), vObject.getAutoAuthorizationTime());
		
		String query = "Insert Into ADF_ACQUISITION_TIMESLOT (CATEGORY_TYPE_AT, CATEGORY_TYPE, FREQUENCY_PROCESS_AT, FREQUENCY_PROCESS, "+
			"START_TIME ,END_TIME , "+
			"ACQU_TIMESLOT_STATUS_NT, ACQU_TIMESLOT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION, ACQUISITION_PROCESS_TYPE_AT, ACQUISITION_PROCESS_TYPE, ALERT1_TIMESLOT, ALERT2_TIMESLOT, ALERT3_TIMESLOT, AUTOAUTH_TIME ) "+
			"Values (?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, ?, ?, ?, ?, ?)";
		Object[] args = {vObject.getCategorytypeat(),vObject.getCategorytype(), vObject.getFrequencyprocessat(), vObject.getFrequencyprocess(),
				AdfStartDay,AdfEndDay, vObject.getAcqutimeslotstatusnt() ,vObject.getAcqutimeslotstatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getAcquisitionProcessTypeAT(), vObject.getAcquisitionProcessType(), Time1, Time2, Time3, AutoTime};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(DataAcquTimeslotsVb vObject){
		
		String AdfStartDay=TimeDateModifier(vObject.getAdfStartDay(),vObject.getAdfstarttime());
		
		String AdfEndDay=TimeDateModifier(vObject.getAdfEndDay(),vObject.getAdfendtime());
		
		String Time1 = TimeDateModifier(vObject.getTimeslotDay1(), vObject.getTimeSlotL1());
		String Time2 = TimeDateModifier(vObject.getTimeslotDay2(), vObject.getTimeSlotL2());
		String Time3 = TimeDateModifier(vObject.getTimeslotDay3(), vObject.getTimeSlotL3());
		String AutoTime = TimeDateModifier(vObject.getAutoAuthorizationDay(), vObject.getAutoAuthorizationTime());
		
		String query = "Insert Into ADF_ACQUISITION_TIMESLOT_PEND (CATEGORY_TYPE_AT, CATEGORY_TYPE, FREQUENCY_PROCESS_AT, FREQUENCY_PROCESS, "+
			"START_TIME ,END_TIME , "+
			"ACQU_TIMESLOT_STATUS_NT, ACQU_TIMESLOT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION, ACQUISITION_PROCESS_TYPE_AT, ACQUISITION_PROCESS_TYPE, ALERT1_TIMESLOT, ALERT2_TIMESLOT, ALERT3_TIMESLOT, AUTOAUTH_TIME ) "+
			"Values (?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, ?, ?, ?, ?, ?)";
		Object[] args = {vObject.getCategorytypeat(),vObject.getCategorytype(), vObject.getFrequencyprocessat(), vObject.getFrequencyprocess(),
				AdfStartDay,AdfEndDay, vObject.getAcqutimeslotstatusnt() ,vObject.getAcqutimeslotstatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getAcquisitionProcessTypeAT(), vObject.getAcquisitionProcessType(), Time1, Time2, Time3, AutoTime};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(DataAcquTimeslotsVb vObject){
		String AdfStartDay=TimeDateModifier(vObject.getAdfStartDay(),vObject.getAdfstarttime());
		
		String AdfEndDay=TimeDateModifier(vObject.getAdfEndDay(),vObject.getAdfendtime());
		
		String Time1 = TimeDateModifier(vObject.getTimeslotDay1(), vObject.getTimeSlotL1());
		String Time2 = TimeDateModifier(vObject.getTimeslotDay2(), vObject.getTimeSlotL2());
		String Time3 = TimeDateModifier(vObject.getTimeslotDay3(), vObject.getTimeSlotL3());
		String AutoTime = TimeDateModifier(vObject.getAutoAuthorizationDay(), vObject.getAutoAuthorizationTime());
		
		String query = "Insert Into ADF_ACQUISITION_TIMESLOT_PEND (CATEGORY_TYPE_AT, CATEGORY_TYPE, FREQUENCY_PROCESS_AT, FREQUENCY_PROCESS, "+
			"START_TIME ,END_TIME , "+
			"ACQU_TIMESLOT_STATUS_NT, ACQU_TIMESLOT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION, ACQUISITION_PROCESS_TYPE_AT, ACQUISITION_PROCESS_TYPE, ALERT1_TIMESLOT, ALERT2_TIMESLOT, ALERT3_TIMESLOT, AUTOAUTH_TIME) "+
			"Values (?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(),  CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?)";
		Object[] args = {vObject.getCategorytypeat(),vObject.getCategorytype(), vObject.getFrequencyprocessat(), vObject.getFrequencyprocess(),
				AdfStartDay,AdfEndDay, vObject.getAcqutimeslotstatusnt() ,vObject.getAcqutimeslotstatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation(), vObject.getAcquisitionProcessTypeAT(), vObject.getAcquisitionProcessType(), Time1, Time2, Time3, AutoTime};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(DataAcquTimeslotsVb vObject){
		
		String AdfStartDay="";
		String AdfEndDay="";
		 AdfStartDay=TimeDateModifier(vObject.getAdfStartDay(),vObject.getAdfstarttime());
			
		 AdfEndDay=TimeDateModifier(vObject.getAdfEndDay(),vObject.getAdfendtime());	
		String Time1 = TimeDateModifier(vObject.getTimeslotDay1(), vObject.getTimeSlotL1());
		String Time2 = TimeDateModifier(vObject.getTimeslotDay2(), vObject.getTimeSlotL2());
		String Time3 = TimeDateModifier(vObject.getTimeslotDay3(), vObject.getTimeSlotL3());		 
		String AutoTime = TimeDateModifier(vObject.getAutoAuthorizationDay(), vObject.getAutoAuthorizationTime());
/*		if(vObject.isVerificationRequired()){
			
			 AdfStartDay=TimeDateModifier(vObject.getAdfStartDay(),vObject.getAdfstarttime());
				
			 AdfEndDay=TimeDateModifier(vObject.getAdfEndDay(),vObject.getAdfendtime());
			
			 NonAdfStartDay=TimeDateModifier(vObject.getUploadStartDay(),vObject.getNonadfstarttime());
			
			 NonAdfEndDay=TimeDateModifier(vObject.getUploadEndDay(), vObject.getNonadfendtime());
		}else{
			
			AdfStartDay=TimeDateModifier(vObject.getAdfStartDay(),vObject.getAdfstarttime());
			
			 AdfEndDay=TimeDateModifier(vObject.getAdfEndDay(),vObject.getAdfendtime());
			
			 NonAdfStartDay=TimeDateModifier(vObject.getUploadStartDay(),vObject.getNonadfstarttime());
			
			 NonAdfEndDay=TimeDateModifier(vObject.getUploadEndDay(), vObject.getNonadfendtime());
		}
*/		
		String query = "Update ADF_ACQUISITION_TIMESLOT Set START_TIME =CONVERT(datetime, ?, 103), END_TIME = CONVERT(datetime, ?, 103),"
			+ "ACQU_TIMESLOT_STATUS_NT = ?, ACQU_TIMESLOT_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? "
			+ ", ALERT1_TIMESLOT = CONVERT(datetime, ?, 103), ALERT2_TIMESLOT = CONVERT(datetime, ?, 103), ALERT3_TIMESLOT = CONVERT(datetime, ?, 103), AUTOAUTH_TIME = CONVERT(datetime, ?, 103) "
			+ "Where CATEGORY_TYPE = ? AND FREQUENCY_PROCESS= ? and ACQUISITION_PROCESS_TYPE = ? ";
		Object[] args = {AdfStartDay,AdfEndDay, 
			vObject.getAcqutimeslotstatusnt(), vObject.getAcqutimeslotstatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), Time1, Time2, Time3, AutoTime,
			vObject.getCategorytype(),vObject.getFrequencyprocess(), vObject.getAcquisitionProcessType()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(DataAcquTimeslotsVb vObject){
		
		String AdfStartDay="";
		String AdfEndDay="";
		 AdfStartDay=TimeDateModifier(vObject.getAdfStartDay(),vObject.getAdfstarttime());
			
		 AdfEndDay=TimeDateModifier(vObject.getAdfEndDay(),vObject.getAdfendtime());	
		String Time1 = TimeDateModifier(vObject.getTimeslotDay1(), vObject.getTimeSlotL1());
		String Time2 = TimeDateModifier(vObject.getTimeslotDay2(), vObject.getTimeSlotL2());
		String Time3 = TimeDateModifier(vObject.getTimeslotDay3(), vObject.getTimeSlotL3());		 
		String AutoTime = TimeDateModifier(vObject.getAutoAuthorizationDay(), vObject.getAutoAuthorizationTime());
/*		if(vObject.isVerificationRequired()){
			
			 AdfStartDay=TimeDateModifier(vObject.getAdfStartDay(),vObject.getAdfstarttime());
				
			 AdfEndDay=TimeDateModifier(vObject.getAdfEndDay(),vObject.getAdfendtime());
			
			 NonAdfStartDay=TimeDateModifier(vObject.getUploadStartDay(),vObject.getNonadfstarttime());
			
			 NonAdfEndDay=TimeDateModifier(vObject.getUploadEndDay(), vObject.getNonadfendtime());
		}else{
			
			AdfStartDay=TimeDateModifier(vObject.getAdfStartDay(),vObject.getAdfstarttime());
			
			 AdfEndDay=TimeDateModifier(vObject.getAdfEndDay(),vObject.getAdfendtime());
			
			 NonAdfStartDay=TimeDateModifier(vObject.getUploadStartDay(),vObject.getNonadfstarttime());
			
			 NonAdfEndDay=TimeDateModifier(vObject.getUploadEndDay(), vObject.getNonadfendtime());
		}
*/		
		String query = "Update ADF_ACQUISITION_TIMESLOT_PEND Set START_TIME =CONVERT(datetime, ?, 103), END_TIME = CONVERT(datetime, ?, 103),"
			+ "ACQU_TIMESLOT_STATUS_NT = ?, ACQU_TIMESLOT_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? "
			+ ", ALERT1_TIMESLOT = CONVERT(datetime, ?, 103), ALERT2_TIMESLOT = CONVERT(datetime, ?, 103), ALERT3_TIMESLOT = CONVERT(datetime, ?, 103), AUTOAUTH_TIME = CONVERT(datetime, ?, 103) "
			+ "Where CATEGORY_TYPE = ? AND FREQUENCY_PROCESS= ? and ACQUISITION_PROCESS_TYPE = ? ";
		Object[] args = {AdfStartDay,AdfEndDay, 
			vObject.getAcqutimeslotstatusnt(), vObject.getAcqutimeslotstatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), Time1, Time2, Time3, AutoTime,
			vObject.getCategorytype(),vObject.getFrequencyprocess(), vObject.getAcquisitionProcessType()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(DataAcquTimeslotsVb vObject){
		String query = "Delete From ADF_ACQUISITION_TIMESLOT Where CATEGORY_TYPE = ? AND FREQUENCY_PROCESS= ? and ACQUISITION_PROCESS_TYPE = ? ";
		Object[] args = {vObject.getCategorytype(),vObject.getFrequencyprocess(), vObject.getAcquisitionProcessType()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(DataAcquTimeslotsVb vObject){
		String query = "Delete From ADF_ACQUISITION_TIMESLOT_PEND Where  CATEGORY_TYPE = ? AND FREQUENCY_PROCESS= ? and ACQUISITION_PROCESS_TYPE = ? ";
		Object[] args = {vObject.getCategorytype(),vObject.getFrequencyprocess(), vObject.getAcquisitionProcessType()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(DataAcquTimeslotsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "CATEGORY_TYPE:" + vObject.getCategorytype();
			strErrMsg =  strErrMsg + "FREQUENCY_PROCESS:" + vObject.getFrequencyprocess();
			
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
	protected String getAuditString(DataAcquTimeslotsVb vObject){
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
		StringBuffer strAudit = new StringBuffer("");
		
		strAudit.append("CATEGORY_TYPE_AT"+auditDelimiterColVal+vObject.getCategorytypeat());
		strAudit.append(auditDelimiter);
		
		if(ValidationUtil.isValid(vObject.getCategorytype()))
			strAudit.append("CATEGORY_TYPE"+auditDelimiterColVal+vObject.getCategorytype().trim());
		else
			strAudit.append("CATEGORY_TYPE"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		
		strAudit.append("FREQUENCY_PROCESS_AT"+auditDelimiterColVal+vObject.getFrequencyprocessat());
		strAudit.append(auditDelimiter);
		
		if(ValidationUtil.isValid(vObject.getFrequencyprocess()))
			strAudit.append("FREQUENCY_PROCESS"+auditDelimiterColVal+vObject.getFrequencyprocess().trim());
		else
			strAudit.append("FREQUENCY_PROCESS"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		
		
		strAudit.append("ACQUISITION_PROCESS_TYPE_AT"+auditDelimiterColVal+vObject.getAcquisitionProcessTypeAT());
		strAudit.append(auditDelimiter);
		
		if(ValidationUtil.isValid(vObject.getAcquisitionProcessType()))
			strAudit.append("ACQUISITION_PROCESS_TYPE"+auditDelimiterColVal+vObject.getAcquisitionProcessType().trim());
		else
			strAudit.append("ACQUISITION_PROCESS_TYPE"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		

		if(ValidationUtil.isValid(vObject.getAdfstarttime()) && ValidationUtil.isValid(vObject.getAdfStartDay()))
			strAudit.append("START_TIME"+auditDelimiterColVal+vObject.getAdfStartDay()+" "+vObject.getAdfstarttime().trim());
		else
			strAudit.append("START_TIME"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		
		if(ValidationUtil.isValid(vObject.getAdfendtime()) && ValidationUtil.isValid(vObject.getAdfEndDay()))
			strAudit.append("END_TIME"+auditDelimiterColVal+vObject.getAdfEndDay()+" "+vObject.getAdfendtime().trim());
		else
			strAudit.append("END_TIME"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		
		if (ValidationUtil.isValid(vObject.getTimeslotDay1()) && ValidationUtil.isValid(vObject.getTimeSlotL1()))
			strAudit.append("ALERT1_TIMESLOT" + auditDelimiterColVal + CurBusDay + " + " + vObject.getTimeslotDay1()
					+ "(" + vObject.getTimeSlotL1().trim() + ")");
		else
			strAudit.append("ALERT1_TIMESLOT" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getTimeslotDay2()) && ValidationUtil.isValid(vObject.getTimeSlotL2()))
			strAudit.append("ALERT2_TIMESLOT" + auditDelimiterColVal + CurBusDay + " + " + vObject.getTimeslotDay2()
					+ "(" + vObject.getTimeSlotL2().trim() + ")");
		else
			strAudit.append("ALERT2_TIMESLOT" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getTimeslotDay3()) && ValidationUtil.isValid(vObject.getTimeSlotL3()))
			strAudit.append("ALERT3_TIMESLOT" + auditDelimiterColVal + CurBusDay + " + " + vObject.getTimeslotDay3()
					+ "(" + vObject.getTimeSlotL3().trim() + ")");
		else
			strAudit.append("ALERT3_TIMESLOT" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);	

		if (ValidationUtil.isValid(vObject.getAutoAuthorizationDay())
				&& ValidationUtil.isValid(vObject.getAutoAuthorizationTime()))
			strAudit.append("AUTOAUTH_TIME" + auditDelimiterColVal + CurBusDay + " + "
					+ vObject.getAutoAuthorizationDay() + "(" + vObject.getAutoAuthorizationTime().trim() + ")");
		else
			strAudit.append("AUTOAUTH_TIME" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);
		
		
/*		if(ValidationUtil.isValid(vObject.getNonadfstarttime()) && ValidationUtil.isValid(vObject.getUploadStartDay()))
			strAudit.append("NONADF_START_TIME"+auditDelimiterColVal+vObject.getUploadStartDay()+" "+vObject.getNonadfstarttime().trim());
		else
			strAudit.append("NONADF_START_TIME"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		
		if(ValidationUtil.isValid(vObject.getNonadfendtime()) && ValidationUtil.isValid(vObject.getUploadEndDay()))
			strAudit.append("NONADF_END_TIME"+auditDelimiterColVal+vObject.getUploadEndDay()+" "+vObject.getNonadfendtime().trim());
		else
			strAudit.append("NONADF_END_TIME"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);*/
		
		strAudit.append("ACQU_TIMESLOT_STATUS_NT"+auditDelimiterColVal+vObject.getAcqutimeslotstatusnt());
		strAudit.append(auditDelimiter);
		strAudit.append("ACQU_TIMESLOT_STATUS"+auditDelimiterColVal+vObject.getAcqutimeslotstatus());
		strAudit.append(auditDelimiter);
		strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
		strAudit.append(auditDelimiter);
		if(vObject.getRecordIndicator() == -1)
			vObject.setRecordIndicator(0);
		strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
		strAudit.append(auditDelimiter);
		strAudit.append("MAKER"+auditDelimiterColVal+vObject.getMaker());
		strAudit.append(auditDelimiter);
		strAudit.append("VERIFIER"+auditDelimiterColVal+vObject.getVerifier());
		strAudit.append(auditDelimiter);
		strAudit.append("INTERNAL_STATUS"+auditDelimiterColVal+vObject.getInternalStatus());
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getDateLastModified()))
			strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+vObject.getDateLastModified().trim());                                    
		else                                                                                      
			strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+"NULL");                                                                
		strAudit.append(auditDelimiter);     
		
		if(ValidationUtil.isValid(vObject.getDateCreation()))
			strAudit.append("DATE_CREATION"+auditDelimiterColVal+vObject.getDateCreation().trim());                                    
		else                                                                                      
			strAudit.append("DATE_CREATION"+auditDelimiterColVal+"NULL");                                                                
		strAudit.append(auditDelimiter); 
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "DataAcquTimeslots";
		serviceDesc = CommonUtils.getResourceManger().getString("dataAcquTimeslots");
		tableName = "ADF_ACQUISITION_TIMESLOT";
		childTableName = "ADF_ACQUISITION_TIMESLOT";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
/*	String TimeDateModifier(String Da,String Tm){
		String Temp1="";
		String Temp2="";
		String Temp3="";
		
		if(!Da.equalsIgnoreCase("-1") && !Tm.equalsIgnoreCase("") && !Tm.equalsIgnoreCase(" ") && !Tm.equalsIgnoreCase(null)){
			
			if(Da.equalsIgnoreCase("CBD")){
				Da="CBD + 0";
			}
			try{
				String TempArr[]=Da.split("\\+");
				Temp1=TempArr[1].replaceAll("\\s+", "");
			}catch(Exception e){
				Temp1=Da.trim();
			}
			int t=0;
			t= Integer.parseInt(Temp1)+1;
			
			if(String.valueOf(t).length()== 1){
				Temp2="0"+t+"/01/1900";	
			}else{
				Temp2=t+"/01/1900";				
			}
			String TempArr1[]=Tm.split(":");
			Temp3 = (TempArr1[0].trim()+ ":" + TempArr1[1].trim());
		}
		return (Temp2+" "+Temp3);
	}*/
	String TimeDateModifier(String cbdDate,String selectedTime){
		String convertCbdToDate="";
		String convertTime="";
		if(!cbdDate.equalsIgnoreCase("-1") && !selectedTime.equalsIgnoreCase("") && !selectedTime.equalsIgnoreCase(" ") && !selectedTime.equalsIgnoreCase(null)){
			convertTime = (selectedTime.replaceAll(" ", ""));
			if(cbdDate.equalsIgnoreCase("CBD")){
				convertCbdToDate="01/01/1900";
				return (convertCbdToDate+" "+convertTime);
			}
			String currentDay = (cbdDate.substring(cbdDate.indexOf("+")+1, cbdDate.length())).trim();
			if(String.valueOf(currentDay).length()== 1){
				int selectedDate = Integer.parseInt(currentDay)+1;
				convertCbdToDate="0"+selectedDate+"/01/1900";	
			}else{
				int selectedDate = Integer.parseInt(currentDay)+1;
				convertCbdToDate=selectedDate+"/01/1900";				
			}
		}
		return (convertCbdToDate+" "+convertTime);
	}	
	/*String TimeDateModifierNormal(String Da,String Tm){
		String Temp1="";
		String Temp2="";
		String Temp3="";
		
		if(!Da.equalsIgnoreCase("-1") && !Tm.equalsIgnoreCase("") && !Tm.equalsIgnoreCase(" ") && !Tm.equalsIgnoreCase(null)){
			
			try{
				String TempArr[]=Da.split("\\+");
				Temp1=TempArr[1].replaceAll("\\s+", "");
			}catch(Exception e){
				Temp1=Da.trim();
			}
			if(Temp1.length()<2){
				Temp2="0"+Temp1+"/01/1900";	
			}else{
				Temp2=Temp1+"/01/1900";				
			}
			String TempArr1[]=Tm.split(":");
			Temp3 = (TempArr1[0].trim()+ ":" + TempArr1[1].trim());
		}
		return (Temp2+" "+Temp3);
	}*/
	
	public String DateTimeToCBD(String dataTime){
		String date="";
		String cbdDate="";
		date = dataTime.substring(0, dataTime.indexOf(" "));
//		String time = dataTime.substring(dataTime.indexOf(" ")+1, dataTime.length());
		String dateArr[]=date.split("-");
		if("01".equalsIgnoreCase(dateArr[0])){
			cbdDate = "CBD";
		}else{
			int selectedDate = Integer.parseInt(dateArr[0])-1;
			cbdDate = "CBD + "+selectedDate;
		}
		return cbdDate;
	}
}