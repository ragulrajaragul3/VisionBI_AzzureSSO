package com.vision.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.DataAcquisitionsAlertControlVb;

public class DataAcquisitionsAlertControlDao extends AbstractDao<DataAcquisitionsAlertControlVb> {
	private final String CurBusDay = "CBD";

	@Override
	protected RowMapper getMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb = new DataAcquisitionsAlertControlVb();
				dataAcquisitionsAlertControlVb.setCountry(rs.getString("COUNTRY"));
				dataAcquisitionsAlertControlVb.setLeBook(rs.getString("LE_BOOK"));
				dataAcquisitionsAlertControlVb.setProcessFrequencyat(rs.getInt("FREQUENCY_PROCESS_AT"));
				dataAcquisitionsAlertControlVb.setProcessFrequency(rs.getString("FREQUENCY_PROCESS"));
				dataAcquisitionsAlertControlVb.setAcquisitionProcessTypeAT(rs.getInt("ACQUISITION_PROCESS_TYPE_AT"));
				dataAcquisitionsAlertControlVb.setAcquisitionProcessType(rs.getString("ACQUISITION_PROCESS_TYPE"));
				dataAcquisitionsAlertControlVb.setTimeSlotL1(rs.getString("ALERT1_TIMESLOT"));
				dataAcquisitionsAlertControlVb.setAlertEmailIDL1(rs.getString("ALERT1_EMAIL_IDS"));
				dataAcquisitionsAlertControlVb.setAlertMobNoL1(rs.getString("ALERT1_MOBILE_NO"));
				dataAcquisitionsAlertControlVb.setTimeSlotL2(rs.getString("ALERT2_TIMESLOT"));
				dataAcquisitionsAlertControlVb.setAlertEmailIDL2(rs.getString("ALERT2_EMAIL_IDS"));
				dataAcquisitionsAlertControlVb.setAlertMobNoL2(rs.getString("ALERT2_MOBILE_NO"));
				dataAcquisitionsAlertControlVb.setTimeSlotL3(rs.getString("ALERT3_TIMESLOT"));
				dataAcquisitionsAlertControlVb.setAlertEmailIDL3(rs.getString("ALERT3_EMAIL_IDS"));
				dataAcquisitionsAlertControlVb.setAlertMobNoL3(rs.getString("ALERT3_MOBILE_NO"));
				dataAcquisitionsAlertControlVb.setEmailIdCompletion(rs.getString("ADF_SUCCESSFUL_EMAIL_IDS"));
				dataAcquisitionsAlertControlVb.setEmailIdFailed(rs.getString("ADF_FAILED_EMAIL_IDS"));
				dataAcquisitionsAlertControlVb.setCbEmailIds(rs.getString("CB_EMAIL_IDS"));
				dataAcquisitionsAlertControlVb.setAutoAuthorizationTime(rs.getString("AUTOAUTH_TIME"));
				dataAcquisitionsAlertControlVb.setAcquControlstatusnt(rs.getInt("ACQU_CONTROL_STATUS_NT"));
				dataAcquisitionsAlertControlVb.setAcquControlstatus(rs.getInt("ACQU_CONTROL_STATUS"));
				dataAcquisitionsAlertControlVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				dataAcquisitionsAlertControlVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				dataAcquisitionsAlertControlVb.setMaker(rs.getLong("MAKER"));
				dataAcquisitionsAlertControlVb.setVerifier(rs.getLong("VERIFIER"));
				dataAcquisitionsAlertControlVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				dataAcquisitionsAlertControlVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				dataAcquisitionsAlertControlVb.setDateCreation(rs.getString("DATE_CREATION"));
				dataAcquisitionsAlertControlVb.setAdfstarttime(rs.getString("START_TIME"));
				dataAcquisitionsAlertControlVb.setAdfendtime(rs.getString("END_TIME"));
				dataAcquisitionsAlertControlVb.setMajorBuild(rs.getString("MAJOR_BUILD"));

				if (ValidationUtil.isValid(dataAcquisitionsAlertControlVb.getTimeSlotL1())) {
					String convertedDate = DateTimeToCBD(dataAcquisitionsAlertControlVb.getTimeSlotL1());
					String convertedTime = dataAcquisitionsAlertControlVb.getTimeSlotL1().substring(
							dataAcquisitionsAlertControlVb.getTimeSlotL1().indexOf(" ") + 1,
							dataAcquisitionsAlertControlVb.getTimeSlotL1().length());
					dataAcquisitionsAlertControlVb.setTimeslotDay1(convertedDate);
					dataAcquisitionsAlertControlVb.setTimeSlotL1(convertedTime);
					/*
					 * String[] AdfTempStartDay=dataAcquisitionsAlertControlVb.
					 * getTimeSlotL1().split("\\s+"); String
					 * Temp=AdfTempStartDay[0];
					 * dataAcquisitionsAlertControlVb.setTimeSlotL1(
					 * AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "
					 * +AdfTempStartDay[3]); String[] Temp1=Temp.split("-");
					 * if("0".equalsIgnoreCase(Temp1[0].substring(0, 1))){
					 * dataAcquisitionsAlertControlVb.setTimeslotDay1(Temp1[0].
					 * substring(1, 2)); }else{
					 * dataAcquisitionsAlertControlVb.setTimeslotDay1(Temp1[0]);
					 * }
					 */
				} else {
					dataAcquisitionsAlertControlVb.setTimeSlotL1("");
				}

				if (ValidationUtil.isValid(dataAcquisitionsAlertControlVb.getTimeSlotL2())) {
					String convertedDate = DateTimeToCBD(dataAcquisitionsAlertControlVb.getTimeSlotL2());
					String convertedTime = dataAcquisitionsAlertControlVb.getTimeSlotL2().substring(
							dataAcquisitionsAlertControlVb.getTimeSlotL2().indexOf(" ") + 1,
							dataAcquisitionsAlertControlVb.getTimeSlotL2().length());
					dataAcquisitionsAlertControlVb.setTimeslotDay2(convertedDate);
					dataAcquisitionsAlertControlVb.setTimeSlotL2(convertedTime);
					/*
					 * String[] AdfTempStartDay=dataAcquisitionsAlertControlVb.
					 * getTimeSlotL2().split("\\s+"); String
					 * Temp=AdfTempStartDay[0];
					 * dataAcquisitionsAlertControlVb.setTimeSlotL2(
					 * AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "
					 * +AdfTempStartDay[3]); String[] Temp1=Temp.split("-");
					 * if("0".equalsIgnoreCase(Temp1[0].substring(0, 1))){
					 * dataAcquisitionsAlertControlVb.setTimeslotDay2(Temp1[0].
					 * substring(1, 2)); }else{
					 * dataAcquisitionsAlertControlVb.setTimeslotDay2(Temp1[0]);
					 * }
					 */
				} else {
					dataAcquisitionsAlertControlVb.setTimeSlotL2("");
				}

				if (ValidationUtil.isValid(dataAcquisitionsAlertControlVb.getTimeSlotL3())) {
					String convertedDate = DateTimeToCBD(dataAcquisitionsAlertControlVb.getTimeSlotL3());
					String convertedTime = dataAcquisitionsAlertControlVb.getTimeSlotL3().substring(
							dataAcquisitionsAlertControlVb.getTimeSlotL3().indexOf(" ") + 1,
							dataAcquisitionsAlertControlVb.getTimeSlotL3().length());
					dataAcquisitionsAlertControlVb.setTimeslotDay3(convertedDate);
					dataAcquisitionsAlertControlVb.setTimeSlotL3(convertedTime);
					/*
					 * String[] AdfTempStartDay=dataAcquisitionsAlertControlVb.
					 * getTimeSlotL3().split("\\s+"); String
					 * Temp=AdfTempStartDay[0];
					 * dataAcquisitionsAlertControlVb.setTimeSlotL3(
					 * AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "
					 * +AdfTempStartDay[3]); String[] Temp1=Temp.split("-");
					 * if("0".equalsIgnoreCase(Temp1[0].substring(0, 1))){
					 * dataAcquisitionsAlertControlVb.setTimeslotDay3(Temp1[0].
					 * substring(1, 2)); }else{
					 * dataAcquisitionsAlertControlVb.setTimeslotDay3(Temp1[0]);
					 * }
					 */
				} else {
					dataAcquisitionsAlertControlVb.setTimeSlotL3("");
				}

				if (ValidationUtil.isValid(dataAcquisitionsAlertControlVb.getAutoAuthorizationTime())) {
					String convertedDate = DateTimeToCBD(dataAcquisitionsAlertControlVb.getAutoAuthorizationTime());
					String convertedTime = dataAcquisitionsAlertControlVb.getAutoAuthorizationTime().substring(
							dataAcquisitionsAlertControlVb.getAutoAuthorizationTime().indexOf(" ") + 1,
							dataAcquisitionsAlertControlVb.getAutoAuthorizationTime().length());
					dataAcquisitionsAlertControlVb.setAutoAuthorizationDay(convertedDate);
					dataAcquisitionsAlertControlVb.setAutoAuthorizationTime(convertedTime);
					/*
					 * String[] AdfTempStartDay=dataAcquisitionsAlertControlVb.
					 * getAutoAuthorizationTime().split("\\s+"); String
					 * Temp=AdfTempStartDay[0];
					 * dataAcquisitionsAlertControlVb.setAutoAuthorizationTime(
					 * AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "
					 * +AdfTempStartDay[3]); String[] Temp1=Temp.split("-");
					 * if("0".equalsIgnoreCase(Temp1[0].substring(0, 1))){
					 * dataAcquisitionsAlertControlVb.setAutoAuthorizationDay(
					 * Temp1[0].substring(1, 2)); }else{
					 * dataAcquisitionsAlertControlVb.setAutoAuthorizationDay(
					 * Temp1[0]); }
					 */
				} else {
					dataAcquisitionsAlertControlVb.setAutoAuthorizationTime("");
				}

				if (ValidationUtil.isValid(dataAcquisitionsAlertControlVb.getAdfstarttime())) {
					String convertedDate = DateTimeToCBD(dataAcquisitionsAlertControlVb.getAdfstarttime());
					String convertedTime = dataAcquisitionsAlertControlVb.getAdfstarttime().substring(
							dataAcquisitionsAlertControlVb.getAdfstarttime().indexOf(" ") + 1,
							dataAcquisitionsAlertControlVb.getAdfstarttime().length());
					dataAcquisitionsAlertControlVb.setAdfStartDay(convertedDate);
					dataAcquisitionsAlertControlVb.setAdfstarttime(convertedTime);
					/*
					 * String[] AdfTempStartDay=dataAcquisitionsAlertControlVb.
					 * getAdfstarttime().split("\\s+"); String
					 * Temp=AdfTempStartDay[0];
					 * dataAcquisitionsAlertControlVb.setAdfstarttime(
					 * AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "
					 * +AdfTempStartDay[3]); String[] Temp1=Temp.split("-");
					 * if(Temp1[0].substring(0, 1).equalsIgnoreCase("0")){
					 * dataAcquisitionsAlertControlVb.setAdfStartDay(Temp1[0].
					 * substring(1, 2)); }else{
					 * dataAcquisitionsAlertControlVb.setAdfStartDay(Temp1[0]);
					 * }
					 */
				} else {
					dataAcquisitionsAlertControlVb.setAdfstarttime("");
				}

				if (ValidationUtil.isValid(dataAcquisitionsAlertControlVb.getAdfendtime())) {
					String convertedDate = DateTimeToCBD(dataAcquisitionsAlertControlVb.getAdfendtime());
					String convertedTime = dataAcquisitionsAlertControlVb.getAdfendtime().substring(
							dataAcquisitionsAlertControlVb.getAdfendtime().indexOf(" ") + 1,
							dataAcquisitionsAlertControlVb.getAdfendtime().length());
					dataAcquisitionsAlertControlVb.setAdfEndDay(convertedDate);
					dataAcquisitionsAlertControlVb.setAdfendtime(convertedTime);
					/*
					 * String[] AdfTempEndDay=dataAcquisitionsAlertControlVb.
					 * getAdfendtime().split("\\s+"); String
					 * Temp=AdfTempEndDay[0];
					 * dataAcquisitionsAlertControlVb.setAdfendtime(
					 * AdfTempEndDay[1]+" "+AdfTempEndDay[2]+" "
					 * +AdfTempEndDay[3]); String[] Temp2=Temp.split("-");
					 * if(Temp2[0].substring(0, 1).equalsIgnoreCase("0")){
					 * dataAcquisitionsAlertControlVb.setAdfEndDay(Temp2[0].
					 * substring(1, 2)); }else{
					 * dataAcquisitionsAlertControlVb.setAdfEndDay(Temp2[0]); }
					 */
				} else {
					dataAcquisitionsAlertControlVb.setAdfendtime("");
				}

				return dataAcquisitionsAlertControlVb;
			}
		};
		return mapper;
	}

	public List<DataAcquisitionsAlertControlVb> getQueryPopupResults(DataAcquisitionsAlertControlVb dObj) {

		String AdfTempSlotDay1 = TimeDateModifier(dObj.getTimeslotDay1(), dObj.getTimeSlotL1());
		String AdfTempSlotDay2 = TimeDateModifier(dObj.getTimeslotDay2(), dObj.getTimeSlotL2());
		String AdfTempSlotDay3 = TimeDateModifier(dObj.getTimeslotDay3(), dObj.getTimeSlotL3());
		String AdfTempAuthDay = TimeDateModifier(dObj.getAutoAuthorizationDay(), dObj.getAutoAuthorizationTime());

		String AdfStartDay = TimeDateModifier(dObj.getAdfStartDay(), dObj.getAdfstarttime());
		String AdfEndDay = TimeDateModifier(dObj.getAdfEndDay(), dObj.getAdfendtime());

		String CalLeBook = removeDescLeBook(dObj.getLeBook());
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer(
				"Select TAppr.COUNTRY ,TAppr.LE_BOOK,TAppr.FREQUENCY_PROCESS_AT ,TAppr.FREQUENCY_PROCESS ,TAppr.ACQUISITION_PROCESS_TYPE_AT, TAppr.ACQUISITION_PROCESS_TYPE, Format(TAppr.ALERT1_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT1_TIMESLOT ,TAppr.ALERT1_EMAIL_IDS ,TAppr.ALERT1_MOBILE_NO"
						+ " ,Format(TAppr.ALERT2_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT2_TIMESLOT ,TAppr.ALERT2_EMAIL_IDS ,TAppr.ALERT2_MOBILE_NO ,Format(TAppr.ALERT3_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT3_TIMESLOT ,TAppr.ALERT3_EMAIL_IDS ,TAppr.ALERT3_MOBILE_NO"
						+ "  ,TAppr.ADF_SUCCESSFUL_EMAIL_IDS ,TAppr.ADF_FAILED_EMAIL_IDS ,TAppr.CB_EMAIL_IDS,Format(TAppr.AUTOAUTH_TIME,'dd-MM-yyyy HH : mm')AUTOAUTH_TIME ,TAppr.ACQU_CONTROL_STATUS_NT ,TAppr.ACQU_CONTROL_STATUS"
						+ "   ,TAppr.RECORD_INDICATOR_NT ,TAppr.RECORD_INDICATOR ,TAppr.MAKER ,TAppr.VERIFIER"
						+ "    ,TAppr.INTERNAL_STATUS , Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED"
						+ "     , Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "
						+ "       , Format(TAppr.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME,Format(TAppr.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME "
						+ "         ,  TAppr.MAJOR_BUILD " + "            From ADF_ACQUISITION_CONTROL TAppr");
		String strWhereNotExists = new String(
				" Not Exists (Select 'X' From ADF_ACQUISITION_CONTROL_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY And TPend.LE_BOOK = TAppr.LE_BOOK "
				+ "And TPend.FREQUENCY_PROCESS = TAppr.FREQUENCY_PROCESS And TPend.ACQUISITION_PROCESS_TYPE = TAppr.ACQUISITION_PROCESS_TYPE AND TAppr.MAJOR_BUILD = TPend.MAJOR_BUILD)");

		StringBuffer strBufPending = new StringBuffer(
				"Select TPend.COUNTRY ,TPend.LE_BOOK,TPend.FREQUENCY_PROCESS_AT ,TPend.FREQUENCY_PROCESS , TPend.ACQUISITION_PROCESS_TYPE_AT, TPend.ACQUISITION_PROCESS_TYPE ,Format(TPend.ALERT1_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT1_TIMESLOT ,TPend.ALERT1_EMAIL_IDS ,TPend.ALERT1_MOBILE_NO"
						+ " ,Format(TPend.ALERT2_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT2_TIMESLOT ,TPend.ALERT2_EMAIL_IDS ,TPend.ALERT2_MOBILE_NO ,Format(TPend.ALERT3_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT3_TIMESLOT ,TPend.ALERT3_EMAIL_IDS ,TPend.ALERT3_MOBILE_NO"
						+ "  ,TPend.ADF_SUCCESSFUL_EMAIL_IDS ,TPend.ADF_FAILED_EMAIL_IDS ,TPend.CB_EMAIL_IDS,Format(TPend.AUTOAUTH_TIME,'dd-MM-yyyy HH : mm')AUTOAUTH_TIME ,TPend.ACQU_CONTROL_STATUS_NT ,TPend.ACQU_CONTROL_STATUS"
						+ "   ,TPend.RECORD_INDICATOR_NT ,TPend.RECORD_INDICATOR ,TPend.MAKER ,TPend.VERIFIER"
						+ "    ,TPend.INTERNAL_STATUS , Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED"
						+ "     , Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION"
						+ "       , Format(TPend.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME,Format(TPend.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME "
						+ "         , TPend.MAJOR_BUILD " + "             From ADF_ACQUISITION_CONTROL_PEND TPend");
		try {

			// check if the column [VARIABLE_STATUS] should be included in the
			// query
			if (ValidationUtil.isValid(dObj.getCountry())) {
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getLeBook())) {
				params.addElement("%" + CalLeBook.toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LE_BOOK) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMajorBuild())) {
				params.addElement("%" + dObj.getMajorBuild() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.MAJOR_BUILD) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MAJOR_BUILD) LIKE ?", strBufPending);
			}
			/*
			 * if (ValidationUtil.isValid(SessionContextHolder.getContext().
			 * getUpdateRestrictionLeBook())) { CommonUtils.addToQuery(
			 * "TAppr.COUNTRY||'-'||TAppr.LE_BOOK IN("
			 * +SessionContextHolder.getContext().getUpdateRestrictionLeBook().
			 * toUpperCase()+") ", strBufApprove); CommonUtils.addToQuery(
			 * "TPend.COUNTRY||'-'||TPend.LE_BOOK IN("
			 * +SessionContextHolder.getContext().getUpdateRestrictionLeBook().
			 * toUpperCase()+") ", strBufPending); }
			 */
			if (ValidationUtil.isValid(dObj.getProcessFrequency())
					&& !"-1".equalsIgnoreCase(dObj.getProcessFrequency())) {
				params.addElement(new String(dObj.getProcessFrequency()));
				CommonUtils.addToQuery("TAppr.FREQUENCY_PROCESS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FREQUENCY_PROCESS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAcquisitionProcessType())
					&& !"-1".equalsIgnoreCase(dObj.getAcquisitionProcessType())) {
				params.addElement(new String(dObj.getAcquisitionProcessType()));
				CommonUtils.addToQuery("TAppr.ACQUISITION_PROCESS_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACQUISITION_PROCESS_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(AdfTempSlotDay1)) {
				params.addElement(AdfTempSlotDay1);
				CommonUtils.addToQuery("TAppr.ALERT1_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.ALERT1_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getAlertEmailIDL1())) {
				params.addElement("%" + dObj.getAlertEmailIDL1().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ALERT1_EMAIL_IDS) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALERT1_EMAIL_IDS) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getAlertMobNoL1())) {
				params.addElement("%" + dObj.getAlertMobNoL1().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ALERT1_MOBILE_NO) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALERT1_MOBILE_NO) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(AdfTempSlotDay2)) {
				params.addElement(AdfTempSlotDay2);
				CommonUtils.addToQuery("TAppr.ALERT2_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.ALERT2_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getAlertEmailIDL2())) {
				params.addElement("%" + dObj.getAlertEmailIDL2().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ALERT2_EMAIL_IDS) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALERT2_EMAIL_IDS) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getAlertMobNoL2())) {
				params.addElement("%" + dObj.getAlertMobNoL2().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ALERT2_MOBILE_NO) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALERT2_MOBILE_NO) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(AdfTempSlotDay3)) {
				params.addElement(AdfTempSlotDay3);
				CommonUtils.addToQuery("TAppr.ALERT3_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.ALERT3_TIMESLOT = CONVERT(datetime, ?, 103) ", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getAlertEmailIDL3())) {
				params.addElement("%" + dObj.getAlertEmailIDL3().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ALERT3_EMAIL_IDS) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALERT3_EMAIL_IDS) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getAlertMobNoL3())) {
				params.addElement("%" + dObj.getAlertMobNoL3().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ALERT3_MOBILE_NO) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALERT3_MOBILE_NO) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getEmailIdCompletion())) {
				params.addElement("%" + dObj.getEmailIdCompletion().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ADF_SUCCESSFUL_EMAIL_IDS) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ADF_SUCCESSFUL_EMAIL_IDS) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getEmailIdFailed())) {
				params.addElement("%" + dObj.getEmailIdFailed().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ADF_FAILED_EMAIL_IDS) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ADF_FAILED_EMAIL_IDS) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(AdfTempAuthDay)) {
				params.addElement(AdfTempAuthDay);
				CommonUtils.addToQuery("TAppr.AUTOAUTH_TIME = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.AUTOAUTH_TIME = CONVERT(datetime, ?, 103) ", strBufPending);
			}

			if (dObj.getAcquControlstatus() != -1) {
				params.addElement(new Integer(dObj.getAcquControlstatus()));
				CommonUtils.addToQuery("TAppr.ACQU_CONTROL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACQU_CONTROL_STATUS = ?", strBufPending);
			}

			// check if the column [START_TIME] should be included in the
			// query
			if (ValidationUtil.isValid(AdfStartDay)) {
				params.addElement(AdfStartDay);
				CommonUtils.addToQuery("TAppr.START_TIME = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.START_TIME = CONVERT(datetime, ?, 103) ", strBufPending);
			}
			// check if the column [END_TIME] should be included in the
			// query
			if (ValidationUtil.isValid(AdfEndDay)) {
				params.addElement(AdfEndDay);
				CommonUtils.addToQuery("TAppr.END_TIME = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.END_TIME = CONVERT(datetime, ?, 103) ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCbEmailIds())) {
				params.addElement("%" + dObj.getCbEmailIds().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CB_EMAIL_IDS) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CB_EMAIL_IDS) LIKE ?", strBufPending);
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
			String orderBy = " Order By FREQUENCY_PROCESS, ACQUISITION_PROCESS_TYPE ";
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

	public List<DataAcquisitionsAlertControlVb> getQueryResults(DataAcquisitionsAlertControlVb dObj, int intStatus) {
		List<DataAcquisitionsAlertControlVb> collTemp = null;
		String CalLeBook = removeDescLeBook(dObj.getLeBook());
		final int intKeyFieldsCount = 5;
		String strQueryAppr = new String(
				"Select TAppr.COUNTRY ,TAppr.LE_BOOK,TAppr.FREQUENCY_PROCESS_AT ,TAppr.FREQUENCY_PROCESS,TAppr.ACQUISITION_PROCESS_TYPE_AT, TAppr.ACQUISITION_PROCESS_TYPE ,Format(TAppr.ALERT1_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT1_TIMESLOT ,TAppr.ALERT1_EMAIL_IDS ,TAppr.ALERT1_MOBILE_NO"
						+ " ,Format(TAppr.ALERT2_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT2_TIMESLOT ,TAppr.ALERT2_EMAIL_IDS ,TAppr.ALERT2_MOBILE_NO ,Format(TAppr.ALERT3_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT3_TIMESLOT ,TAppr.ALERT3_EMAIL_IDS ,TAppr.ALERT3_MOBILE_NO"
						+ "  ,TAppr.ADF_SUCCESSFUL_EMAIL_IDS ,TAppr.ADF_FAILED_EMAIL_IDS ,TAppr.CB_EMAIL_IDS,Format(TAppr.AUTOAUTH_TIME,'dd-MM-yyyy HH : mm')AUTOAUTH_TIME ,TAppr.ACQU_CONTROL_STATUS_NT ,TAppr.ACQU_CONTROL_STATUS"
						+ "   ,TAppr.RECORD_INDICATOR_NT ,TAppr.RECORD_INDICATOR ,TAppr.MAKER ,TAppr.VERIFIER"
						+ "    ,TAppr.INTERNAL_STATUS , Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED"
						+ "     , Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION"
						+ "       , Format(TAppr.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME,Format(TAppr.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME "
						+ "         , TAppr.MAJOR_BUILD "
						+ "      From ADF_ACQUISITION_CONTROL TAppr Where TAppr.COUNTRY = ? And TAppr.LE_BOOK = ? And TAppr.FREQUENCY_PROCESS = ? AND TAppr.ACQUISITION_PROCESS_TYPE = ? AND TAppr.MAJOR_BUILD = ? ");

		String strQueryPend = new String(
				"Select TPend.COUNTRY ,TPend.LE_BOOK,TPend.FREQUENCY_PROCESS_AT ,TPend.FREQUENCY_PROCESS,TPend.ACQUISITION_PROCESS_TYPE_AT, TPend.ACQUISITION_PROCESS_TYPE ,Format(TPend.ALERT1_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT1_TIMESLOT ,TPend.ALERT1_EMAIL_IDS ,TPend.ALERT1_MOBILE_NO"
						+ " ,Format(TPend.ALERT2_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT2_TIMESLOT ,TPend.ALERT2_EMAIL_IDS ,TPend.ALERT2_MOBILE_NO ,Format(TPend.ALERT3_TIMESLOT,'dd-MM-yyyy HH : mm')ALERT3_TIMESLOT ,TPend.ALERT3_EMAIL_IDS ,TPend.ALERT3_MOBILE_NO"
						+ "  ,TPend.ADF_SUCCESSFUL_EMAIL_IDS ,TPend.ADF_FAILED_EMAIL_IDS ,TPend.CB_EMAIL_IDS,Format(TPend.AUTOAUTH_TIME,'dd-MM-yyyy HH : mm')AUTOAUTH_TIME ,TPend.ACQU_CONTROL_STATUS_NT ,TPend.ACQU_CONTROL_STATUS"
						+ "   ,TPend.RECORD_INDICATOR_NT ,TPend.RECORD_INDICATOR ,TPend.MAKER ,TPend.VERIFIER"
						+ "    ,TPend.INTERNAL_STATUS , Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED"
						+ "     , Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION"
						+ "       , Format(TPend.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME,Format(TPend.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME "
						+ "         , TPend.MAJOR_BUILD "
						+ "      From ADF_ACQUISITION_CONTROL_PEND TPend Where TPend.COUNTRY = ? And TPend.LE_BOOK = ? And TPend.FREQUENCY_PROCESS = ? AND TPend.ACQUISITION_PROCESS_TYPE = ? And TPend.MAJOR_BUILD = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry().toUpperCase());
		objParams[1] = new String(CalLeBook.toUpperCase());
		objParams[2] = new String(dObj.getProcessFrequency().toUpperCase());
		objParams[3] = new String(dObj.getAcquisitionProcessType().toUpperCase());
		objParams[4] = new String(dObj.getMajorBuild().toUpperCase());

		try {
			if (!dObj.isVerificationRequired()) {
				intStatus = 0;
			}
			if (intStatus == 0) {
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(), objParams, getMapper());
			} else {
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(), objParams, getMapper());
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
	protected List<DataAcquisitionsAlertControlVb> selectApprovedRecord(DataAcquisitionsAlertControlVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<DataAcquisitionsAlertControlVb> doSelectPendingRecord(DataAcquisitionsAlertControlVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected int getStatus(DataAcquisitionsAlertControlVb records) {
		return records.getAcquControlstatus();
	}

	@Override
	protected void setStatus(DataAcquisitionsAlertControlVb vObject, int status) {
		vObject.setAcquControlstatus(status);
	}

	@Override
	protected int doInsertionAppr(DataAcquisitionsAlertControlVb vObject) {
//		int retVal = doInsertionPend(vObject);
//		if(retVal == 1){
			String Time1 = TimeDateModifier(vObject.getTimeslotDay1(), vObject.getTimeSlotL1());
			String Time2 = TimeDateModifier(vObject.getTimeslotDay2(), vObject.getTimeSlotL2());
			String Time3 = TimeDateModifier(vObject.getTimeslotDay3(), vObject.getTimeSlotL3());

			String AutoTime = TimeDateModifier(vObject.getAutoAuthorizationDay(), vObject.getAutoAuthorizationTime());

			String AdfStartDay = "";
			if (ValidationUtil.isValid(vObject.getAdfStartDay()) && "-1".equalsIgnoreCase(vObject.getAdfStartDay())) {
				AdfStartDay = "";
			} else if (ValidationUtil.isValid(vObject.getAdfStartDay())) {
				AdfStartDay = TimeDateModifier(vObject.getAdfStartDay(), vObject.getAdfstarttime());
			}

			String AdfEndDay = "";
			if (ValidationUtil.isValid(vObject.getAdfEndDay()) && "-1".equalsIgnoreCase(vObject.getAdfEndDay())) {
				AdfEndDay = "";
			} else if (ValidationUtil.isValid(vObject.getAdfEndDay())) {
				AdfEndDay = TimeDateModifier(vObject.getAdfEndDay(), vObject.getAdfendtime());
			}
			
			String CalLeBook = removeDescLeBook(vObject.getLeBook());
			String mainQuery = "";
			Connection con = null;
			Statement stmt = null;
			try {
//				con = DriverManager.getConnection("jdbc:oracle:thin:@10.180.142.153:1521:vision", "vision", "vision");
//				stmt = con.createStatement();
				String serverEnv = System.getenv("VISION_SERVER_ENVIRONMENT");
				if (!ValidationUtil.isValid(serverEnv)) {
					serverEnv = "UAT";
				}
				mainQuery = "INSERT INTO ADF_FEED_CONTROLS (COUNTRY, LE_BOOK, FEED_DATE, FREQUENCY_PROCESS_AT,"
						+ " FREQUENCY_PROCESS, ACQUISITION_PROCESS_TYPE_AT, ACQUISITION_PROCESS_TYPE, MAJOR_BUILD, "
						+ " ADF_FC_STATUS_NT, ADF_FC_STATUS,RECORD_INDICATOR_NT, RECORD_INDICATOR,"
						+ " MAKER, VERIFIER, DATE_LAST_MODIFIED, DATE_CREATION, SKIP_HOLIDAY_FLAG,"
						+ " IMPACT_VBD_FLAG, MANUAL_NODE_NAME, AFC_UPD_FLAG, ADD_Q_BLD_FLAG,"
						+ " SCH_Q_BLD_FLAG, SCH_WKY_BLD_FLAG, SCH_MTH_BLD_FLAG,SCH_QTR_BLD_FLAG,"
						+ " SCH_HYR_BLD_FLAG, SCH_ANN_BLD_FLAG, PD_DEPENDENCY_CHK_FLAG) SELECT '" + vObject.getCountry()
						+ "','" + CalLeBook + "'," + " (SELECT BUSINESS_DATE FROM VISION_BUSINESS_DAY WHERE COUNTRY = '"
						+ vObject.getCountry() + "' AND LE_BOOK = '" + CalLeBook + "'), 1077, '"
						+ vObject.getProcessFrequency() + "', " + " 1079, '" + vObject.getAcquisitionProcessType() + "', '"
						+ vObject.getMajorBuild() + "',"
						+ " 1, 0, 7,  0, 9999, 9999, GetDate(),GetDate(),'Y','N', (SELECT MAX (node_name) FROM VISION_NODE_CREDENTIALS "
						+ " WHERE SERVER_ENVIRONMENT = '" + serverEnv + "' AND SERVER_NAME = 'DB_SERVER'), "
						+ " 'Y', 'Y', 'Y', 'Y', 'Y', 'Y', 'Y','Y', 'Y' ";
//				retVal = stmt.executeUpdate(mainQuery);
//				con.commit();
				getJdbcTemplate().update(mainQuery);
				
					String query = "Insert Into ADF_ACQUISITION_CONTROL (COUNTRY, LE_BOOK, FREQUENCY_PROCESS_AT, FREQUENCY_PROCESS, "
							+ " ACQUISITION_PROCESS_TYPE_AT, ACQUISITION_PROCESS_TYPE, "
							+ " ALERT1_TIMESLOT, ALERT1_EMAIL_IDS, ALERT1_MOBILE_NO,ALERT2_TIMESLOT,ALERT2_EMAIL_IDS,ALERT2_MOBILE_NO,"
							+ " ALERT3_TIMESLOT,ALERT3_EMAIL_IDS,ALERT3_MOBILE_NO,ADF_SUCCESSFUL_EMAIL_IDS,ADF_FAILED_EMAIL_IDS,CB_EMAIL_IDS,AUTOAUTH_TIME, "
							+ " ACQU_CONTROL_STATUS_NT,ACQU_CONTROL_STATUS, RECORD_INDICATOR_NT,"
							+ " RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "
							+ "DATE_LAST_MODIFIED, DATE_CREATION, " + " START_TIME ,END_TIME ,  MAJOR_BUILD) "
							+ " Values (?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, CONVERT(datetime, ?, 103), ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?,CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?)";
					Object[] argsNew = { vObject.getCountry(), CalLeBook, vObject.getProcessFrequencyat(),
							vObject.getProcessFrequency(), vObject.getAcquisitionProcessTypeAT(),
							vObject.getAcquisitionProcessType(), Time1, vObject.getAlertEmailIDL1(),
							vObject.getAlertMobNoL1(), Time2, vObject.getAlertEmailIDL2(), vObject.getAlertMobNoL2(), Time3,
							vObject.getAlertEmailIDL3(), vObject.getAlertMobNoL3(), vObject.getEmailIdCompletion(),
							vObject.getEmailIdFailed(), vObject.getCbEmailIds(), AutoTime, vObject.getAcquControlstatusnt(),
							vObject.getAcquControlstatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
							vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), AdfStartDay, AdfEndDay,
							vObject.getMajorBuild() };
					retVal = getJdbcTemplate().update(query, argsNew);
			} catch (Exception e) {
				e.printStackTrace();
				return retVal;
			}
//		}
		return retVal;
	}

	@Override
	protected int doInsertionPend(DataAcquisitionsAlertControlVb vObject) {

		String Time1 = TimeDateModifier(vObject.getTimeslotDay1(), vObject.getTimeSlotL1());
		String Time2 = TimeDateModifier(vObject.getTimeslotDay2(), vObject.getTimeSlotL2());
		String Time3 = TimeDateModifier(vObject.getTimeslotDay3(), vObject.getTimeSlotL3());

		String AutoTime = TimeDateModifier(vObject.getAutoAuthorizationDay(), vObject.getAutoAuthorizationTime());

		String AdfStartDay = "";
		if (ValidationUtil.isValid(vObject.getAdfStartDay()) && "-1".equalsIgnoreCase(vObject.getAdfStartDay())) {
			AdfStartDay = "";
		} else if (ValidationUtil.isValid(vObject.getAdfStartDay())) {
			AdfStartDay = TimeDateModifier(vObject.getAdfStartDay(), vObject.getAdfstarttime());
		}
		String AdfEndDay = "";
		if (ValidationUtil.isValid(vObject.getAdfEndDay()) && "-1".equalsIgnoreCase(vObject.getAdfEndDay())) {
			AdfEndDay = "";
		} else if (ValidationUtil.isValid(vObject.getAdfEndDay())) {
			AdfEndDay = TimeDateModifier(vObject.getAdfEndDay(), vObject.getAdfendtime());
		}
		String CalLeBook = removeDescLeBook(vObject.getLeBook());

		String query = "Insert Into ADF_ACQUISITION_CONTROL_PEND (COUNTRY, LE_BOOK, FREQUENCY_PROCESS_AT, FREQUENCY_PROCESS,"
				+ " ACQUISITION_PROCESS_TYPE_AT, ACQUISITION_PROCESS_TYPE, "
				+ "ALERT1_TIMESLOT, ALERT1_EMAIL_IDS, ALERT1_MOBILE_NO,ALERT2_TIMESLOT,ALERT2_EMAIL_IDS,ALERT2_MOBILE_NO,"
				+ "ALERT3_TIMESLOT,ALERT3_EMAIL_IDS,ALERT3_MOBILE_NO,ADF_SUCCESSFUL_EMAIL_IDS,ADF_FAILED_EMAIL_IDS,CB_EMAIL_IDS,AUTOAUTH_TIME, "
				+ "ACQU_CONTROL_STATUS_NT,ACQU_CONTROL_STATUS, RECORD_INDICATOR_NT,"
				+ " RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + "DATE_LAST_MODIFIED, DATE_CREATION, "
				+ "START_TIME ,END_TIME , MAJOR_BUILD) "
				+ "Values (?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, CONVERT(datetime, ?, 103), ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?,CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?)";
		Object[] args = { vObject.getCountry(), CalLeBook, vObject.getProcessFrequencyat(),
				vObject.getProcessFrequency(), vObject.getAcquisitionProcessTypeAT(),
				vObject.getAcquisitionProcessType(), Time1, vObject.getAlertEmailIDL1(), vObject.getAlertMobNoL1(),
				Time2, vObject.getAlertEmailIDL2(), vObject.getAlertMobNoL2(), Time3, vObject.getAlertEmailIDL3(),
				vObject.getAlertMobNoL3(), vObject.getEmailIdCompletion(), vObject.getEmailIdFailed(),
				vObject.getCbEmailIds(), AutoTime, vObject.getAcquControlstatusnt(), vObject.getAcquControlstatus(),
				vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(),
				vObject.getInternalStatus(), AdfStartDay, AdfEndDay, vObject.getMajorBuild() };
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doInsertionPendWithDc(DataAcquisitionsAlertControlVb vObject) {

		String Time1 = TimeDateModifier(vObject.getTimeslotDay1(), vObject.getTimeSlotL1());
		String Time2 = TimeDateModifier(vObject.getTimeslotDay2(), vObject.getTimeSlotL2());
		String Time3 = TimeDateModifier(vObject.getTimeslotDay3(), vObject.getTimeSlotL3());

		String AutoTime = TimeDateModifier(vObject.getAutoAuthorizationDay(), vObject.getAutoAuthorizationTime());

		String AdfStartDay = "";
		if (ValidationUtil.isValid(vObject.getAdfStartDay()) && "-1".equalsIgnoreCase(vObject.getAdfStartDay())) {
			AdfStartDay = "";
		} else if (ValidationUtil.isValid(vObject.getAdfStartDay())) {
			AdfStartDay = TimeDateModifier(vObject.getAdfStartDay(), vObject.getAdfstarttime());
		}
		String AdfEndDay = "";
		if (ValidationUtil.isValid(vObject.getAdfEndDay()) && "-1".equalsIgnoreCase(vObject.getAdfEndDay())) {
			AdfEndDay = "";
		} else if (ValidationUtil.isValid(vObject.getAdfEndDay())) {
			AdfEndDay = TimeDateModifier(vObject.getAdfEndDay(), vObject.getAdfendtime());
		}
		String CalLeBook = removeDescLeBook(vObject.getLeBook());

		String query = "Insert Into ADF_ACQUISITION_CONTROL_PEND (COUNTRY, LE_BOOK, FREQUENCY_PROCESS_AT, FREQUENCY_PROCESS,"
				+ " ACQUISITION_PROCESS_TYPE_AT, ACQUISITION_PROCESS_TYPE, "
				+ "ALERT1_TIMESLOT, ALERT1_EMAIL_IDS, ALERT1_MOBILE_NO,ALERT2_TIMESLOT,ALERT2_EMAIL_IDS,ALERT2_MOBILE_NO,"
				+ "ALERT3_TIMESLOT,ALERT3_EMAIL_IDS,ALERT3_MOBILE_NO,ADF_SUCCESSFUL_EMAIL_IDS,ADF_FAILED_EMAIL_IDS,CB_EMAIL_IDS,AUTOAUTH_TIME, "
				+ "ACQU_CONTROL_STATUS_NT,ACQU_CONTROL_STATUS, RECORD_INDICATOR_NT,"
				+ " RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + "DATE_LAST_MODIFIED, DATE_CREATION, "
				+ "START_TIME ,END_TIME ,  MAJOR_BUILD) "
				+ "Values (?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, CONVERT(datetime, ?, 103), ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?,CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(date, ?, 103), CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?)";
		Object[] args = { vObject.getCountry(), CalLeBook, vObject.getProcessFrequencyat(),
				vObject.getProcessFrequency(), vObject.getAcquisitionProcessTypeAT(),
				vObject.getAcquisitionProcessType(), Time1, vObject.getAlertEmailIDL1(), vObject.getAlertMobNoL1(),
				Time2, vObject.getAlertEmailIDL2(), vObject.getAlertMobNoL2(), Time3, vObject.getAlertEmailIDL3(),
				vObject.getAlertMobNoL3(), vObject.getEmailIdCompletion(), vObject.getEmailIdFailed(),
				vObject.getCbEmailIds(), AutoTime, vObject.getAcquControlstatusnt(), vObject.getAcquControlstatus(),
				vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(),
				vObject.getInternalStatus(), vObject.getDateCreation(), AdfStartDay, AdfEndDay,
				vObject.getMajorBuild() };
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doUpdateAppr(DataAcquisitionsAlertControlVb vObject) {

		String Time1 = TimeDateModifier(vObject.getTimeslotDay1(), vObject.getTimeSlotL1());
		String Time2 = TimeDateModifier(vObject.getTimeslotDay2(), vObject.getTimeSlotL2());
		String Time3 = TimeDateModifier(vObject.getTimeslotDay3(), vObject.getTimeSlotL3());

		String AutoTime = TimeDateModifier(vObject.getAutoAuthorizationDay(), vObject.getAutoAuthorizationTime());

		String AdfStartDay = "";
		if (ValidationUtil.isValid(vObject.getAdfStartDay()) && "-1".equalsIgnoreCase(vObject.getAdfStartDay())) {
			AdfStartDay = "";
		} else if (ValidationUtil.isValid(vObject.getAdfStartDay())) {
			AdfStartDay = TimeDateModifier(vObject.getAdfStartDay(), vObject.getAdfstarttime());
		}
		String AdfEndDay = "";
		if (ValidationUtil.isValid(vObject.getAdfEndDay()) && "-1".equalsIgnoreCase(vObject.getAdfEndDay())) {
			AdfEndDay = "";
		} else if (ValidationUtil.isValid(vObject.getAdfEndDay())) {
			AdfEndDay = TimeDateModifier(vObject.getAdfEndDay(), vObject.getAdfendtime());
		}
		String CalLeBook = removeDescLeBook(vObject.getLeBook());

		String query = "Update ADF_ACQUISITION_CONTROL Set ALERT1_TIMESLOT = CONVERT(datetime, ?, 103), "
				+ "ALERT1_EMAIL_IDS = ?, ALERT1_MOBILE_NO = ?, ALERT2_TIMESLOT = CONVERT(datetime, ?, 103), ALERT2_EMAIL_IDS = ?, ALERT2_MOBILE_NO = ?,"
				+ "ALERT3_TIMESLOT = CONVERT(datetime, ?, 103), ALERT3_EMAIL_IDS = ?, ALERT3_MOBILE_NO = ?, ADF_SUCCESSFUL_EMAIL_IDS = ?, ADF_FAILED_EMAIL_IDS = ?, CB_EMAIL_IDS = ?,AUTOAUTH_TIME = CONVERT(datetime, ?, 103),"
				+ "ACQU_CONTROL_STATUS_NT = ?, ACQU_CONTROL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, "
				+ "DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ?, START_TIME =CONVERT(datetime, ?, 103), END_TIME = CONVERT(datetime, ?, 103) "
				+ " Where COUNTRY = ? AND LE_BOOK = ? AND FREQUENCY_PROCESS = ? and ACQUISITION_PROCESS_TYPE = ?  and MAJOR_BUILD = ? ";

		Object[] args = { Time1, vObject.getAlertEmailIDL1(), vObject.getAlertMobNoL1(), Time2,
				vObject.getAlertEmailIDL2(), vObject.getAlertMobNoL2(), Time3, vObject.getAlertEmailIDL3(),
				vObject.getAlertMobNoL3(), vObject.getEmailIdCompletion(), vObject.getEmailIdFailed(),
				vObject.getCbEmailIds(), AutoTime, vObject.getAcquControlstatusnt(), vObject.getAcquControlstatus(),
				vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(),
				vObject.getInternalStatus(), AdfStartDay, AdfEndDay, vObject.getCountry(), CalLeBook,
				vObject.getProcessFrequency(), vObject.getAcquisitionProcessType(), vObject.getMajorBuild() };

		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doUpdatePend(DataAcquisitionsAlertControlVb vObject) {

		String Time1 = TimeDateModifier(vObject.getTimeslotDay1(), vObject.getTimeSlotL1());
		String Time2 = TimeDateModifier(vObject.getTimeslotDay2(), vObject.getTimeSlotL2());
		String Time3 = TimeDateModifier(vObject.getTimeslotDay3(), vObject.getTimeSlotL3());

		String AutoTime = TimeDateModifier(vObject.getAutoAuthorizationDay(), vObject.getAutoAuthorizationTime());

		String AdfStartDay = "";
		if (ValidationUtil.isValid(vObject.getAdfStartDay()) && "-1".equalsIgnoreCase(vObject.getAdfStartDay())) {
			AdfStartDay = "";
		} else if (ValidationUtil.isValid(vObject.getAdfStartDay())) {
			AdfStartDay = TimeDateModifier(vObject.getAdfStartDay(), vObject.getAdfstarttime());
		}
		String AdfEndDay = "";
		if (ValidationUtil.isValid(vObject.getAdfEndDay()) && "-1".equalsIgnoreCase(vObject.getAdfEndDay())) {
			AdfEndDay = "";
		} else if (ValidationUtil.isValid(vObject.getAdfEndDay())) {
			AdfEndDay = TimeDateModifier(vObject.getAdfEndDay(), vObject.getAdfendtime());
		}
		String CalLeBook = removeDescLeBook(vObject.getLeBook());

		String query = "Update ADF_ACQUISITION_CONTROL_PEND Set ALERT1_TIMESLOT = CONVERT(datetime, ?, 103), "
				+ "ALERT1_EMAIL_IDS = ?, ALERT1_MOBILE_NO = ?, ALERT2_TIMESLOT = CONVERT(datetime, ?, 103), ALERT2_EMAIL_IDS = ?, ALERT2_MOBILE_NO = ?,"
				+ "ALERT3_TIMESLOT = CONVERT(datetime, ?, 103), ALERT3_EMAIL_IDS = ?, ALERT3_MOBILE_NO = ?, ADF_SUCCESSFUL_EMAIL_IDS = ?, ADF_FAILED_EMAIL_IDS = ?, CB_EMAIL_IDS = ?, AUTOAUTH_TIME = CONVERT(datetime, ?, 103),"
				+ "ACQU_CONTROL_STATUS_NT = ?, ACQU_CONTROL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, "
				+ "DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ?, START_TIME =CONVERT(datetime, ?, 103), END_TIME = CONVERT(datetime, ?, 103)  "
				+ " WHERE COUNTRY = ? AND LE_BOOK = ? AND FREQUENCY_PROCESS = ? AND ACQUISITION_PROCESS_TYPE = ? AND MAJOR_BUILD = ? ";

		Object[] args = { Time1, vObject.getAlertEmailIDL1(), vObject.getAlertMobNoL1(), Time2,
				vObject.getAlertEmailIDL2(), vObject.getAlertMobNoL2(), Time3, vObject.getAlertEmailIDL3(),
				vObject.getAlertMobNoL3(), vObject.getEmailIdCompletion(), vObject.getEmailIdFailed(),
				vObject.getCbEmailIds(), AutoTime, vObject.getAcquControlstatusnt(), vObject.getAcquControlstatus(),
				vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(),
				vObject.getInternalStatus(), AdfStartDay, AdfEndDay, vObject.getCountry(), CalLeBook,
				vObject.getProcessFrequency(), vObject.getAcquisitionProcessType(), vObject.getMajorBuild() };

		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int doDeleteAppr(DataAcquisitionsAlertControlVb vObject) {
		String CalLeBook = removeDescLeBook(vObject.getLeBook());
		String query = "Delete From ADF_ACQUISITION_CONTROL Where COUNTRY = ? AND LE_BOOK = ? AND FREQUENCY_PROCESS = ? AND ACQUISITION_PROCESS_TYPE = ? and MAJOR_BUILD = ? ";
		Object[] args = { vObject.getCountry(), CalLeBook, vObject.getProcessFrequency(),
				vObject.getAcquisitionProcessType(), vObject.getMajorBuild() };
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected int deletePendingRecord(DataAcquisitionsAlertControlVb vObject) {
		String CalLeBook = removeDescLeBook(vObject.getLeBook());
		String query = "Delete From ADF_ACQUISITION_CONTROL_PEND Where COUNTRY = ? AND LE_BOOK = ? AND FREQUENCY_PROCESS = ? AND ACQUISITION_PROCESS_TYPE = ?  and MAJOR_BUILD = ?";
		Object[] args = { vObject.getCountry(), CalLeBook, vObject.getProcessFrequency(),
				vObject.getAcquisitionProcessType(), vObject.getMajorBuild() };
		return getJdbcTemplate().update(query, args);
	}

	@Override
	protected String frameErrorMessage(DataAcquisitionsAlertControlVb vObject, String strOperation) {
		// specify all the key fields and their values first
		String strErrMsg = new String("");

		String CalLeBook = removeDescLeBook(vObject.getLeBook());

		try {
			strErrMsg = strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg = strErrMsg + "LE_BOOK:" + CalLeBook;
			strErrMsg = strErrMsg + "FREQUENCY_PROCESS:" + vObject.getProcessFrequency();
			strErrMsg = strErrMsg + "ACQUISITION_PROCESS_TYPE:" + vObject.getAcquisitionProcessType();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
		} catch (Exception ex) {
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}

	@Override
	protected String getAuditString(DataAcquisitionsAlertControlVb vObject) {
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
		StringBuffer strAudit = new StringBuffer("");

		if (ValidationUtil.isValid(vObject.getCountry()))
			strAudit.append("COUNTRY" + auditDelimiterColVal + vObject.getCountry().trim());
		else
			strAudit.append("COUNTRY" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getLeBook())) {
			String CalLeBook = removeDescLeBook(vObject.getLeBook());
			strAudit.append("LE_BOOK" + auditDelimiterColVal + CalLeBook.trim());
		} else
			strAudit.append("LE_BOOK" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		strAudit.append("FREQUENCY_PROCESS_AT" + auditDelimiterColVal + vObject.getProcessFrequencyat());
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getProcessFrequency()))
			strAudit.append("FREQUENCY_PROCESS" + auditDelimiterColVal + vObject.getProcessFrequency().trim());
		else
			strAudit.append("FREQUENCY_PROCESS" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		strAudit.append("ACQUISITION_PROCESS_TYPE_AT" + auditDelimiterColVal + vObject.getAcquisitionProcessTypeAT());
		strAudit.append(auditDelimiter);

		strAudit.append("ACQUISITION_PROCESS_TYPE" + auditDelimiterColVal + vObject.getAcquisitionProcessType());
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getTimeslotDay1()) && ValidationUtil.isValid(vObject.getTimeSlotL1()))
			strAudit.append("ALERT1_TIMESLOT" + auditDelimiterColVal + CurBusDay + " + " + vObject.getTimeslotDay1()
					+ "(" + vObject.getTimeSlotL1().trim() + ")");
		else
			strAudit.append("ALERT1_TIMESLOT" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getAlertEmailIDL1()))
			strAudit.append("ALERT1_EMAIL_IDS" + auditDelimiterColVal + vObject.getAlertEmailIDL1().trim());
		else
			strAudit.append("ALERT1_EMAIL_IDS" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getAlertMobNoL1()))
			strAudit.append("ALERT1_MOBILE_NO" + auditDelimiterColVal + vObject.getAlertMobNoL1().trim());
		else
			strAudit.append("ALERT1_MOBILE_NO" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getTimeslotDay2()) && ValidationUtil.isValid(vObject.getTimeSlotL2()))
			strAudit.append("ALERT2_TIMESLOT" + auditDelimiterColVal + CurBusDay + " + " + vObject.getTimeslotDay2()
					+ "(" + vObject.getTimeSlotL2().trim() + ")");
		else
			strAudit.append("ALERT2_TIMESLOT" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getAlertEmailIDL2()))
			strAudit.append("ALERT2_EMAIL_IDS" + auditDelimiterColVal + vObject.getAlertEmailIDL2().trim());
		else
			strAudit.append("ALERT2_EMAIL_IDS" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getAlertMobNoL2()))
			strAudit.append("ALERT2_MOBILE_NO" + auditDelimiterColVal + vObject.getAlertMobNoL2().trim());
		else
			strAudit.append("ALERT2_MOBILE_NO" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getTimeslotDay3()) && ValidationUtil.isValid(vObject.getTimeSlotL3()))
			strAudit.append("ALERT3_TIMESLOT" + auditDelimiterColVal + CurBusDay + " + " + vObject.getTimeslotDay3()
					+ "(" + vObject.getTimeSlotL3().trim() + ")");
		else
			strAudit.append("ALERT3_TIMESLOT" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getAlertEmailIDL3()))
			strAudit.append("ALERT3_EMAIL_IDS" + auditDelimiterColVal + vObject.getAlertEmailIDL3().trim());
		else
			strAudit.append("ALERT3_EMAIL_IDS" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getAlertMobNoL3()))
			strAudit.append("ALERT3_MOBILE_NO" + auditDelimiterColVal + vObject.getAlertMobNoL3().trim());
		else
			strAudit.append("ALERT3_MOBILE_NO" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getEmailIdCompletion()))
			strAudit.append("ADF_SUCCESSFUL_EMAIL_IDS" + auditDelimiterColVal + vObject.getEmailIdCompletion().trim());
		else
			strAudit.append("ADF_SUCCESSFUL_EMAIL_IDS" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getEmailIdFailed()))
			strAudit.append("ADF_FAILED_EMAIL_IDS" + auditDelimiterColVal + vObject.getEmailIdFailed().trim());
		else
			strAudit.append("ADF_FAILED_EMAIL_IDS" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getAutoAuthorizationDay())
				&& ValidationUtil.isValid(vObject.getAutoAuthorizationTime()))
			strAudit.append("AUTOAUTH_TIME" + auditDelimiterColVal + CurBusDay + " + "
					+ vObject.getAutoAuthorizationDay() + "(" + vObject.getAutoAuthorizationTime().trim() + ")");
		else
			strAudit.append("AUTOAUTH_TIME" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getAdfStartDay()) && ValidationUtil.isValid(vObject.getAdfstarttime()))
			strAudit.append("START_TIME" + auditDelimiterColVal + vObject.getAdfStartDay() + " "
					+ vObject.getAdfstarttime().trim());
		else
			strAudit.append("START_TIME" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getAdfEndDay()) && ValidationUtil.isValid(vObject.getAdfendtime()))
			strAudit.append(
					"END_TIME" + auditDelimiterColVal + vObject.getAdfEndDay() + " " + vObject.getAdfendtime().trim());
		else
			strAudit.append("END_TIME" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getCbEmailIds()))
			strAudit.append("CB_EMAIL_IDS" + auditDelimiterColVal + vObject.getCbEmailIds().trim());
		else
			strAudit.append("CB_EMAIL_IDS" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		strAudit.append("ACQU_CONTROL_STATUS_NT" + auditDelimiterColVal + vObject.getAcquControlstatusnt());
		strAudit.append(auditDelimiter);

		strAudit.append("ACQU_CONTROL_STATUS" + auditDelimiterColVal + vObject.getAcquControlstatus());
		strAudit.append(auditDelimiter);

		strAudit.append("RECORD_INDICATOR_NT" + auditDelimiterColVal + vObject.getRecordIndicatorNt());
		strAudit.append(auditDelimiter);
		if (vObject.getRecordIndicator() == -1)
			vObject.setRecordIndicator(0);
		strAudit.append("RECORD_INDICATOR" + auditDelimiterColVal + vObject.getRecordIndicator());
		strAudit.append(auditDelimiter);
		strAudit.append("MAKER" + auditDelimiterColVal + vObject.getMaker());
		strAudit.append(auditDelimiter);
		strAudit.append("VERIFIER" + auditDelimiterColVal + vObject.getVerifier());
		strAudit.append(auditDelimiter);
		strAudit.append("INTERNAL_STATUS" + auditDelimiterColVal + vObject.getInternalStatus());
		strAudit.append(auditDelimiter);
		if (ValidationUtil.isValid(vObject.getDateLastModified()))
			strAudit.append("DATE_LAST_MODIFIED" + auditDelimiterColVal + vObject.getDateLastModified().trim());
		else
			strAudit.append("DATE_LAST_MODIFIED" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);

		if (ValidationUtil.isValid(vObject.getDateCreation()))
			strAudit.append("DATE_CREATION" + auditDelimiterColVal + vObject.getDateCreation().trim());
		else
			strAudit.append("DATE_CREATION" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);
		if (ValidationUtil.isValid(vObject.getMajorBuild()))
			strAudit.append("MAJOR_BUILD" + auditDelimiterColVal + vObject.getMajorBuild().trim());
		else
			strAudit.append("MAJOR_BUILD" + auditDelimiterColVal + "NULL");
		strAudit.append(auditDelimiter);
		return strAudit.toString();
	}

	@Override
	protected void setServiceDefaults() {
		serviceName = "dataAcquAlertControl";
		serviceDesc = CommonUtils.getResourceManger().getString("dataAcquAlertControl");
		tableName = "ADF_ACQUISITION_CONTROL";
		childTableName = "ADF_ACQUISITION_CONTROL";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	/*
	 * protected String TimeDateModifier(String Ti){ String[] time; String
	 * Time1; String RetValue=""; try{ time=Ti.split(":");
	 * Time1=time[0].trim()+":"+time[1].trim(); RetValue="01-01-1900 "+Time1;
	 * }catch(Exception e){ RetValue=Ti; } return RetValue; }
	 */
	/*
	 * String TimeDateModifier(String Da,String Tm){ String Temp1=""; String
	 * Temp2=""; String Temp3="";
	 * 
	 * if(!Da.equalsIgnoreCase("-1") && !Tm.equalsIgnoreCase("") &&
	 * !Tm.equalsIgnoreCase(" ") && !Tm.equalsIgnoreCase(null)){
	 * 
	 * if(Da.equalsIgnoreCase("CBD")){ Da="CBD + 0"; } try{ String
	 * TempArr[]=Da.split("\\+"); Temp1=TempArr[1].replaceAll("\\s+", "");
	 * }catch(Exception e){ Temp1=Da.trim(); } int t=0;
	 * if(Integer.parseInt(Temp1) == 0){ t= Integer.parseInt(Temp1)+1; }else{ t=
	 * Integer.parseInt(Temp1); }
	 * 
	 * if(String.valueOf(t).length()== 1){ Temp2="0"+t+"/01/1900"; }else{
	 * Temp2=t+"/01/1900"; } String TempArr1[]=Tm.split(":"); Temp3 =
	 * (TempArr1[0].trim()+ ":" + TempArr1[1].trim()); } return (Temp2+" "
	 * +Temp3); }
	 */
	String TimeDateModifier(String cbdDate, String selectedTime) {
		String convertCbdToDate = "";
		String convertTime = "";
		if (!cbdDate.equalsIgnoreCase("-1") && !selectedTime.equalsIgnoreCase("") && !selectedTime.equalsIgnoreCase(" ")
				&& !selectedTime.equalsIgnoreCase(null)) {
			convertTime = (selectedTime.replaceAll(" ", ""));
			if (cbdDate.equalsIgnoreCase("CBD")) {
				convertCbdToDate = "01/01/1900";
				return (convertCbdToDate + " " + convertTime);
			}
			String currentDay = (cbdDate.substring(cbdDate.indexOf("+") + 1, cbdDate.length())).trim();
			if (String.valueOf(currentDay).length() == 1) {
				int selectedDate = Integer.parseInt(currentDay) + 1;
				convertCbdToDate = "0" + selectedDate + "/01/1900";
			} else {
				int selectedDate = Integer.parseInt(currentDay) + 1;
				convertCbdToDate = selectedDate + "/01/1900";
			}
		}
		return (convertCbdToDate + " " + convertTime);
	}

	public String DateTimeToCBD(String dataTime) {
		String date = "";
		String cbdDate = "";
		date = dataTime.substring(0, dataTime.indexOf(" "));
		String dateArr[] = date.split("-");
		if ("01".equalsIgnoreCase(dateArr[0])) {
			cbdDate = "CBD";
		} else {
			int selectedDate = Integer.parseInt(dateArr[0]) - 1;
			cbdDate = "CBD + " + selectedDate;
		}
		return cbdDate;
	}
}