package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.AbstractDao;
import com.vision.dao.VisionTablesDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.VisionTablesVb;

@Controller
public class VisionTablesWb extends AbstractWorkerBean<VisionTablesVb>{
	private VisionTablesDao visionTablesDao;
	public static Logger logger = Logger.getLogger(VisionVariablesWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(176);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(17);
			arrListLocal.add(collTemp);
			List<AlphaSubTabVb> backUpFrequenceyAC = new ArrayList<AlphaSubTabVb>(6);
			AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("Daily");
			alphaSubTabVb.setAlphaSubTab("D");
			backUpFrequenceyAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("Weekly");
			alphaSubTabVb.setAlphaSubTab("W");
			backUpFrequenceyAC.add(alphaSubTabVb);		
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("Monthly");
			alphaSubTabVb.setAlphaSubTab("M");
			backUpFrequenceyAC.add(alphaSubTabVb);		
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("Quarterly");
			alphaSubTabVb.setAlphaSubTab("Q");
			backUpFrequenceyAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("Yearly");
			alphaSubTabVb.setAlphaSubTab("Y");
			backUpFrequenceyAC.add(alphaSubTabVb);
			arrListLocal.add(backUpFrequenceyAC);
			List<AlphaSubTabVb> deletTypeAC = new ArrayList<AlphaSubTabVb>(2);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("Static");
			alphaSubTabVb.setAlphaSubTab("S");
			deletTypeAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("Hard");
			alphaSubTabVb.setAlphaSubTab("H");
			deletTypeAC.add(alphaSubTabVb);
			arrListLocal.add(deletTypeAC);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("VISION_TABLES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<VisionTablesVb> approvedCollection, List<VisionTablesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		
		ReviewResultVb lTableName = new ReviewResultVb(rsb.getString("tableName"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTableName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTableName());
		lResult.add(lTableName);
		ReviewResultVb lTableDescription = new ReviewResultVb(rsb.getString("tableDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTableDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTableDescription());
		lResult.add(lTableDescription);
		ReviewResultVb lDbName = new ReviewResultVb(rsb.getString("dbName"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDbName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDbName());
		lResult.add(lDbName);
		ReviewResultVb lDbOwner = new ReviewResultVb(rsb.getString("dbOwner"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDbOwner(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDbOwner());
		lResult.add(lDbOwner);
		ReviewResultVb lMenuGroup = new ReviewResultVb(rsb.getString("menuGroup"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), pendingCollection.get(0).getMenuGroup()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMenuGroup() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), approvedCollection.get(0).getMenuGroup()));
		lResult.add(lMenuGroup);
		ReviewResultVb lBackUPFrequency = new ReviewResultVb(rsb.getString("backupFrequency"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4), pendingCollection.get(0).getBackupFrequency()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4), approvedCollection.get(0).getBackupFrequency()));
		lResult.add(lBackUPFrequency);
		ReviewResultVb lBackUpLocation = new ReviewResultVb(rsb.getString("backupLocation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBackupLocation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBackupLocation());
		lResult.add(lBackUpLocation);
		ReviewResultVb lMonthEndBackup = new ReviewResultVb(rsb.getString("monthEndBackUp"),"Y".equalsIgnoreCase(pendingCollection.get(0).getMonthEndBackup())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getMonthEndBackup())?"Yes":"No"));
		lResult.add(lMonthEndBackup);
		ReviewResultVb lYearEndBackup = new ReviewResultVb(rsb.getString("yearEndBackup"),"Y".equalsIgnoreCase(pendingCollection.get(0).getYearEndBackup())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getYearEndBackup())?"Yes":"No"));		
		lResult.add(lYearEndBackup);
		ReviewResultVb lDateLastBackup = new ReviewResultVb(rsb.getString("dateLastBackup"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastBackup(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastBackup());
		lResult.add(lDateLastBackup);
		ReviewResultVb lUploadAllowed = new ReviewResultVb(rsb.getString("uploadAllowed"),"Y".equalsIgnoreCase(pendingCollection.get(0).getUploadAllowed())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getUploadAllowed())?"Yes":"No"));
		lResult.add(lUploadAllowed);
		ReviewResultVb lUploadGroup = new ReviewResultVb(rsb.getString("uploadGroup"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getUploadGroup() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3), pendingCollection.get(0).getUploadGroup()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getUploadGroup() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3), approvedCollection.get(0).getUploadGroup()));
		lResult.add(lUploadGroup);
		ReviewResultVb lDailyTruncate = new ReviewResultVb(rsb.getString("dailyTruncate"),"Y".equalsIgnoreCase(pendingCollection.get(0).getDailyTruncate())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getDailyTruncate())?"Yes":"No"));		
		lResult.add(lDailyTruncate);
		ReviewResultVb lDeleteType = new ReviewResultVb(rsb.getString("deleteType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5), pendingCollection.get(0).getDeleteType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5), approvedCollection.get(0).getDeleteType()));
		lResult.add(lDeleteType);
		ReviewResultVb lMonthEndTruncate = new ReviewResultVb(rsb.getString("monthlyTruncate"),"Y".equalsIgnoreCase(pendingCollection.get(0).getMonthEndTruncate())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getMonthEndTruncate())?"Yes":"No"));		
		lResult.add(lMonthEndTruncate);
		ReviewResultVb lYearlyTruncate = new ReviewResultVb(rsb.getString("yearlyTruncate"),"Y".equalsIgnoreCase(pendingCollection.get(0).getYearlyTruncate())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getYearlyTruncate())?"Yes":"No"));		
		lResult.add(lYearlyTruncate);
		ReviewResultVb lVerificationReqd = new ReviewResultVb(rsb.getString("verificationReqd"),"Y".equalsIgnoreCase(pendingCollection.get(0).getVerificationReqd())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getVerificationReqd())?"Yes":"No"));		
		lResult.add(lVerificationReqd);
		ReviewResultVb lTableAttribute1 = new ReviewResultVb(rsb.getString("tableAttribute1"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTableAttribute1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTableAttribute1());
		lResult.add(lTableAttribute1);
		ReviewResultVb lTableAttribute2 = new ReviewResultVb(rsb.getString("tableAttribute2"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTableAttribute2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTableAttribute2());
		lResult.add(lTableAttribute2);
		ReviewResultVb lTableStatus = new ReviewResultVb(rsb.getString("tableStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getTableStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getTableStatus()));
		lResult.add(lTableStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb(rsb.getString("maker"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb(rsb.getString("verifier"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb(rsb.getString("dateLastModified"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb(rsb.getString("dateCreation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	@Override
	protected void setVerifReqDeleteType(VisionTablesVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("VISION_TABLES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(VisionTablesVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setTableStatusNt(1);
		vObject.setMenuGroupNt(176);
		vObject.setUploadGroupNt(17);
	}
	@Override
	protected AbstractDao<VisionTablesVb> getScreenDao() {
		return visionTablesDao;
	}
	public VisionTablesDao getVisionTablesDao() {
		return visionTablesDao;
	}
	public void setVisionTablesDao(VisionTablesDao visionTablesDao) {
		this.visionTablesDao = visionTablesDao;
	}
	@Override
	protected void doFormateData(VisionTablesVb vObject){
		if(ValidationUtil.isValid(vObject.getBackupFrequency()) && "-1".equalsIgnoreCase(vObject.getBackupFrequency()))
			vObject.setBackupFrequency("D");
		if(vObject.getUploadGroup()==-1)
			vObject.setUploadGroup(9999);
		if(vObject.getDateLastBackup()=="")
			vObject.setDateLastBackup("01/01/1900");
		if(ValidationUtil.isValid(vObject.getDateLastBackup())){
			vObject.setDateLastBackup(vObject.getDateLastBackup().replaceAll("-", "/"));
		}
	}
	
	public ModelAndView addUser(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisoinTables");
			VisionTablesVb form=new VisionTablesVb();
		  return modelAndView.addObject("VisoinTables", form);
		}catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView showUser(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("login");
			VisionTablesVb form=new VisionTablesVb();
		  return modelAndView.addObject("login", form);
		}catch (Exception e) {
			// TODO: handle exception
			return modelAndView;
		}
	}
}

