
package com.vision.wb;

import java.sql.Connection;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.VisionDynamicHashVariablesDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.VisionDynamicHashVariablesVb;

public class VisionDynamicHashVariablesWb extends AbstractWorkerBean<VisionDynamicHashVariablesVb> {

	private VisionDynamicHashVariablesDao visionDynamicHashVariablesDao;
	public static Logger logger = Logger.getLogger(VisionDynamicHashVariablesWb.class);

	public ArrayList getPageLoadValues() {
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try {
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1056);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("VISION_DYNAMIC_HASH_VAR");
			arrListLocal.add(collTemp);
			return arrListLocal;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<VisionDynamicHashVariablesVb> approvedCollection,
			List<VisionDynamicHashVariablesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if (pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if (approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("variableName"),
				(pendingCollection == null || pendingCollection.isEmpty()) ? ""
						: pendingCollection.get(0).getVariableName(),
				(approvedCollection == null || approvedCollection.isEmpty()) ? ""
						: approvedCollection.get(0).getVariableName());
		lResult.add(lGlEnrichId);

		ReviewResultVb lGlEnrichType = new ReviewResultVb(rsb.getString("variableType"),
				(pendingCollection == null || pendingCollection.isEmpty()) ? ""
						: getNtDescription((List<NumSubTabVb>) collTemp.get(2),
								pendingCollection.get(0).getVariableType()),
				(approvedCollection == null || approvedCollection.isEmpty()) ? ""
						: getNtDescription((List<NumSubTabVb>) collTemp.get(2),
								approvedCollection.get(0).getVariableType()));
		lResult.add(lGlEnrichType);

		ReviewResultVb lUserProfile = new ReviewResultVb(rsb.getString("scriptType"),
				(pendingCollection == null || pendingCollection.isEmpty()) ? ""
						: getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),
								pendingCollection.get(0).getScriptType()),
				(approvedCollection == null || approvedCollection.isEmpty()) ? ""
						: getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),
								approvedCollection.get(0).getScriptType()));
		lResult.add(lUserProfile);
		ReviewResultVb lVariableScript = new ReviewResultVb(rsb.getString("variableScript"),
				(pendingCollection == null || pendingCollection.isEmpty()) ? ""
						: pendingCollection.get(0).getVariableScript(),
				(approvedCollection == null || approvedCollection.isEmpty()) ? ""
						: approvedCollection.get(0).getVariableScript());
		lResult.add(lVariableScript);
		ReviewResultVb lGLEnrichIdsStatus = new ReviewResultVb(rsb.getString("status"),
				(pendingCollection == null || pendingCollection.isEmpty()) ? ""
						: getNtDescription((List<NumSubTabVb>) collTemp.get(0),
								pendingCollection.get(0).getVariableStatus()),
				(approvedCollection == null || approvedCollection.isEmpty()) ? ""
						: getNtDescription((List<NumSubTabVb>) collTemp.get(0),
								approvedCollection.get(0).getVariableStatus()));
		lResult.add(lGLEnrichIdsStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),
				(pendingCollection == null || pendingCollection.isEmpty()) ? ""
						: getNtDescription((List<NumSubTabVb>) collTemp.get(1),
								pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty()) ? ""
						: getNtDescription((List<NumSubTabVb>) collTemp.get(1),
								approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb(rsb.getString("maker"),
				(pendingCollection == null || pendingCollection.isEmpty()) ? ""
						: pendingCollection.get(0).getMaker() == 0 ? "" : pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty()) ? ""
						: approvedCollection.get(0).getMaker() == 0 ? "" : approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb(rsb.getString("verifier"),
				(pendingCollection == null || pendingCollection.isEmpty()) ? ""
						: pendingCollection.get(0).getVerifier() == 0 ? "" : pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty()) ? ""
						: approvedCollection.get(0).getVerifier() == 0 ? ""
								: approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb(rsb.getString("dateLastModified"),
				(pendingCollection == null || pendingCollection.isEmpty()) ? ""
						: pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty()) ? ""
						: approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb(rsb.getString("dateCreation"),
				(pendingCollection == null || pendingCollection.isEmpty()) ? ""
						: pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty()) ? ""
						: approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}

	@Override
	protected void setVerifReqDeleteType(VisionDynamicHashVariablesVb vObject) {
		ArrayList<CommonVb> lCommVbList = (ArrayList<CommonVb>) getCommonDao()
				.findVerificationRequiredAndStaticDelete("VISION_DYNAMIC_HASH_VAR");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}

	@Override
	protected void setAtNtValues(VisionDynamicHashVariablesVb vObject) {
		vObject.setRecordIndicatorNt(7);
		vObject.setVariableStatusNt(1);
		vObject.setVariableTypeNt(1056);
		vObject.setScriptTypeAt(1083);

	}

	public VisionDynamicHashVariablesDao getVisionDynamicHashVariablesDao() {
		return visionDynamicHashVariablesDao;
	}

	public void setVisionDynamicHashVariablesDao(VisionDynamicHashVariablesDao visionDynamicHashVariablesDao) {
		this.visionDynamicHashVariablesDao = visionDynamicHashVariablesDao;
	}

	@Override
	protected AbstractDao<VisionDynamicHashVariablesVb> getScreenDao() {
		return visionDynamicHashVariablesDao;
	}

	public String createDbUrl(VisionDynamicHashVariablesVb visionDynamicHashVariablesVb) {
		String jdbcUrl = "";
		String dbIP = visionDynamicHashVariablesVb.getDatabaseIp();
		String dbPortNumber = visionDynamicHashVariablesVb.getDbPort();
		String dataBaseName = visionDynamicHashVariablesVb.getDbName();
		String dbInstance = visionDynamicHashVariablesVb.getDbInstance();
		String dbServiceName = visionDynamicHashVariablesVb.getVariableName();
		String hostName = dbServiceName;
		String serverName = visionDynamicHashVariablesVb.getServerHostName();
		String Sid = visionDynamicHashVariablesVb.getSid(); 

		if ("ORACLE".equalsIgnoreCase(visionDynamicHashVariablesVb.getDatabaseType())) {
			if (ValidationUtil.isValid(Sid)) {
				jdbcUrl = "jdbc:oracle:thin:@" + dbIP + ":" + dbPortNumber + ":" + Sid;
			} else {
				jdbcUrl = "jdbc:oracle:thin:@" + dbIP + ":" + dbPortNumber + ":" + hostName;
			}
		} else if ("MSSQL".equalsIgnoreCase(visionDynamicHashVariablesVb.getDatabaseType())) {
			if (ValidationUtil.isValid(dbInstance) && ValidationUtil.isValid(hostName)) {
				jdbcUrl = "jdbc:sqlserver://" + dbIP + ":" + dbPortNumber + ";instanceName=" + dbInstance
						+ ";databaseName=" + hostName;
			} else if (ValidationUtil.isValid(dbInstance) && !ValidationUtil.isValid(hostName)) {
				jdbcUrl = "jdbc:sqlserver://" + dbIP + ":" + dbPortNumber + ";instanceName=" + dbInstance;
			} else if (!ValidationUtil.isValid(dbInstance) && ValidationUtil.isValid(hostName)) {
				jdbcUrl = "jdbc:sqlserver://" + dbIP + ":" + dbPortNumber + ";databaseName=" + hostName;
			} else {
				jdbcUrl = "jdbc:sqlserver://" + dbIP + ":" + dbPortNumber + ";databaseName=" + hostName;
			}
		} else if ("MYSQL".equalsIgnoreCase(visionDynamicHashVariablesVb.getDatabaseType())) {

			if (ValidationUtil.isValid(dbInstance) && ValidationUtil.isValid(dataBaseName)) {
				jdbcUrl = "jdbc:mysql://" + dbIP + ":" + dbPortNumber + "//instanceName=" + dbInstance
						+ "//databaseName=" + dataBaseName;
			} else if (ValidationUtil.isValid(dbInstance) && !ValidationUtil.isValid(dataBaseName)) {
				jdbcUrl = "jdbc:mysql://" + dbIP + ":" + dbPortNumber + "//instanceName=" + dbInstance;
			} else if (!ValidationUtil.isValid(dbInstance) && ValidationUtil.isValid(dataBaseName)) {
				jdbcUrl = "jdbc:mysql://" + dbIP + ":" + dbPortNumber + "/" + dataBaseName;
			} else {
				jdbcUrl = "jdbc:mysql://" + dbIP + ":" + dbPortNumber + "/" + dataBaseName;
			}
		} else if ("POSTGRESQL".equalsIgnoreCase(visionDynamicHashVariablesVb.getDatabaseType())) {
			jdbcUrl = "jdbc:postgresql://" + dbIP + ":" + dbPortNumber + "/" + dataBaseName;
		} else if ("SYBASE".equalsIgnoreCase(visionDynamicHashVariablesVb.getDatabaseType())) {
			jdbcUrl = "jdbc:sybase:Tds:" + dbIP + ":" + dbPortNumber + "?ServiceName=" + hostName;
		} else if ("INFORMIX".equalsIgnoreCase(visionDynamicHashVariablesVb.getDatabaseType())) {
			jdbcUrl = "jdbc:informix-sqli://" + dbIP + ":" + dbPortNumber + "/" + dataBaseName + ":informixserver="
					+ serverName;
		}
		return jdbcUrl;
	}

}
