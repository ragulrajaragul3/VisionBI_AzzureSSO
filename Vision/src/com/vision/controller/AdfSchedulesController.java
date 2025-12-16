package com.vision.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AdfSchedulesDao;
import com.vision.dao.ReportWriterDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AdfControlsVb;
import com.vision.vb.AdfSchedulesDetailsVb;
import com.vision.vb.AdfSchedulesVb;
import com.vision.vb.FileInfoVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.wb.AdfSchedulesDetailsWb;
import com.vision.wb.AdfSchedulesWb;
import com.vision.wb.ReportWriterWb;

public class AdfSchedulesController extends MultiActionController{
	public static String defaultCountry="GH";
	public static String defaultLeBook="01";
	
	private AdfSchedulesWb adfSchedulesWb;
	private AdfSchedulesDetailsWb adfSchedulesDetailsWb;
	private AdfSchedulesDao adfSchedulesDao;
	private ReportWriterWb reportWriterWb;
	private ReportWriterDao reportWriterDao;
	
	public AdfSchedulesWb getAdfSchedulesWb() {
		return adfSchedulesWb;
	}
	public void setAdfSchedulesWb(AdfSchedulesWb adfSchedulesWb) {
		this.adfSchedulesWb = adfSchedulesWb;
	}
	public AdfSchedulesDetailsWb getAdfSchedulesDetailsWb() {
		return adfSchedulesDetailsWb;
	}
	public void setAdfSchedulesDetailsWb(AdfSchedulesDetailsWb adfSchedulesDetailsWb) {
		this.adfSchedulesDetailsWb = adfSchedulesDetailsWb;
	}
	public AdfSchedulesDao getAdfSchedulesDao() {
		return adfSchedulesDao;
	}
	public void setAdfSchedulesDao(AdfSchedulesDao adfSchedulesDao) {
		this.adfSchedulesDao = adfSchedulesDao;
	}
	public ReportWriterWb getReportWriterWb() {
		return reportWriterWb;
	}
	public ReportWriterDao getReportWriterDao() {
		return reportWriterDao;
	}
	public void setReportWriterWb(ReportWriterWb reportWriterWb) {
		this.reportWriterWb = reportWriterWb;
	}
	public void setReportWriterDao(ReportWriterDao reportWriterDao) {
		this.reportWriterDao = reportWriterDao;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AdfSchedules");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
			ArrayList arrayList = getAdfSchedulesWb().getPageLoadValues(adfSchedulesVb);
			session.setAttribute("pageLoadValues", arrayList);
			
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AdfSchedules");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			String autoRefresh="N";
			if(ValidationUtil.isValid(request.getParameter("autoRefreshMain"))){
				autoRefresh= request.getParameter("autoRefreshMain");
			}
			adfSchedulesVb.setMakerName(autoRefresh);//Set Auto Refresh Flag in this vb Object
			ExceptionCode exceptionCode = getAdfSchedulesWb().getQueryResults(adfSchedulesVb);
			modelAndView.addObject("QueryResults", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView startAdfCron(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AdfSchedules");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfSchedulesWb().startCron(adfSchedulesVb);
			modelAndView.addObject("QueryResults", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView adfScheduleDetails(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		HttpSession session = request.getSession();
		try{
			modelAndView = new ModelAndView("AdfScheduleDetails");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb(); 
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			if(adfSchedulesVb.getLeBook().contains("amp;"))
				adfSchedulesVb.setLeBook(adfSchedulesVb.getLeBook().replace("amp;", "&"));
			ExceptionCode  exceptionCode= getAdfSchedulesWb().getBuildScheduleDetails(adfSchedulesVb);
			modelAndView.addObject("childPageLoadValues", exceptionCode);
			ArrayList arrayList = getAdfSchedulesDetailsWb().getPageLoadValuesForProcessControlStatus();
			session.setAttribute("pageLoadValuesForStatus", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView terminateAdf(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<AdfSchedulesVb> buildSchedulesList = new ArrayList<AdfSchedulesVb>();
		try{
			modelAndView = new ModelAndView("AdfSchedules");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			buildSchedulesList = createBuildSchedule(request, adfSchedulesVb);
			exceptionCode.setOtherInfo(adfSchedulesVb);
			ExceptionCode exceptionCode1 = getAdfSchedulesWb().terminateBuild(exceptionCode, buildSchedulesList);
			exceptionCode1.setResponse(buildSchedulesList);
			exceptionCode1.setOtherInfo(adfSchedulesVb);
			exceptionCode1.setActionType("Terminate");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reInitiate(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<AdfSchedulesVb> buildSchedulesList = new ArrayList<AdfSchedulesVb>();
		try{
			modelAndView = new ModelAndView("AdfSchedules");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			buildSchedulesList = createBuildSchedule(request, adfSchedulesVb);
			exceptionCode.setOtherInfo(adfSchedulesVb);
			ExceptionCode exceptionCode1 = getAdfSchedulesWb().reInitiate(exceptionCode, buildSchedulesList);
			exceptionCode1.setActionType("ReInitiate");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reInitiateToParticularStatus(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<AdfSchedulesVb> buildSchedulesList = new ArrayList<AdfSchedulesVb>();
		try{
			modelAndView = new ModelAndView("AdfSchedules");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			String reInitiateStatus = adfSchedulesVb.getReInitiateStatus();
			buildSchedulesList = createBuildSchedule(request, adfSchedulesVb);
			
			for(AdfSchedulesVb vObje : buildSchedulesList){
				if(vObje.isChecked()){
					vObje.setUpdateAllAvailableTemplateStatus(adfSchedulesVb.getUpdateAllAvailableTemplateStatus());
					int runningCount = getAdfSchedulesWb().getAdfSchedulesDao().getCountOfRunningTemplates(vObje.getAdfNumber());
					if(runningCount>0){
						exceptionCode =  CommonUtils.getResultObject("AdfSchedules", Constants.WE_HAVE_ERROR_DESCRIPTION, "Re-Initiate", "EOD has been processed or ADF is in progress or ADF about to be initiated. Cannot modify/reinitiate adf ["+adfSchedulesVb.getAdfNumber()+"]. Please refresh & check.");
						if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							exceptionCode.setOtherInfo(adfSchedulesVb);
							exceptionCode.setResponse(buildSchedulesList);
							exceptionCode.setActionType("ReInitiate");
							modelAndView.addObject("ExceptionCode", exceptionCode);
						    return modelAndView;							
						}
					}
				}
			}
			
			exceptionCode.setOtherInfo(adfSchedulesVb);
			ExceptionCode exceptionCode1 = getAdfSchedulesWb().reInitiateForParticularStatus(exceptionCode, buildSchedulesList, reInitiateStatus);
			exceptionCode1.setActionType("ReInitiate");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reInitiateToImmediateStatus(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<AdfSchedulesVb> buildSchedulesList = new ArrayList<AdfSchedulesVb>();
		try{
			modelAndView = new ModelAndView("AdfSchedules");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			buildSchedulesList = createBuildSchedule(request, adfSchedulesVb);
			
			for(AdfSchedulesVb vObje : buildSchedulesList){
				if(vObje.isChecked()){
					vObje.setUpdateAllAvailableTemplateStatus(adfSchedulesVb.getUpdateAllAvailableTemplateStatus());
					int runningCount = getAdfSchedulesWb().getAdfSchedulesDao().getCountOfRunningTemplates(vObje.getAdfNumber());
					if(runningCount>0){
						exceptionCode =  CommonUtils.getResultObject("AdfSchedules", Constants.WE_HAVE_ERROR_DESCRIPTION, "Re-Initiate", "EOD has been processed or ADF is in progress or ADF about to be initiated. Cannot modify/reinitiate adf ["+adfSchedulesVb.getAdfNumber()+"]. Please refresh & check.");
						if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							exceptionCode.setOtherInfo(adfSchedulesVb);
							exceptionCode.setResponse(buildSchedulesList);
							exceptionCode.setActionType("ReInitiate");
							modelAndView.addObject("ExceptionCode", exceptionCode);
						    return modelAndView;							
						}
					}
				}
			}
			
			exceptionCode.setOtherInfo(adfSchedulesVb);
			ExceptionCode exceptionCode1 = getAdfSchedulesWb().reInitiate(exceptionCode, buildSchedulesList);
			exceptionCode1.setActionType("ReInitiate");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<AdfSchedulesVb> buildSchedulesList = new ArrayList<AdfSchedulesVb>();
		try{
			modelAndView = new ModelAndView("AdfSchedules");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			buildSchedulesList = createBuildSchedule(request, adfSchedulesVb);
			exceptionCode.setOtherInfo(adfSchedulesVb);
			ExceptionCode exceptionCode1 = getAdfSchedulesWb().deleteRecord(exceptionCode, buildSchedulesList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView adfSchedulesAdd(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode  exceptionCode= null;
		try{
			String operation = "Add";
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AdfSchedulesAdd");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb(); 
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			operation = adfSchedulesVb.getScreenName();
			String country =adfSchedulesVb.getCountry().toUpperCase();
			String leBook = adfSchedulesVb.getLeBook().toUpperCase();
			if(leBook.contains("AMP;"))
				leBook=leBook.replace("AMP;", "&");
			long cronCount = adfSchedulesVb.getCronCount();
			String cronName = adfSchedulesVb.getCronName();
			String cronStatus = adfSchedulesVb.getCronStatus();
			String acquisitionProcessType = adfSchedulesVb.getAcquisitionProcessType();
			int runningCount = getAdfSchedulesWb().getAdfSchedulesDao().getCountOfRunningTemplates(adfSchedulesVb.getAdfNumber());
			if(runningCount>0){
				exceptionCode =  CommonUtils.getResultObject("AdfSchedules", Constants.WE_HAVE_ERROR_DESCRIPTION, operation, "EOD has been processed or ADF is in progress or ADF about to be initiated. Cannot modify/reinitiate adf ["+adfSchedulesVb.getAdfNumber()+"]. Please refresh & check.");
				if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					exceptionCode.setOtherInfo(adfSchedulesVb);
					modelAndView.addObject("ExceptionCode", exceptionCode);
					 return modelAndView;
				}
			}
			
			exceptionCode= getAdfSchedulesDetailsWb().getMajorBuildList(adfSchedulesVb,adfSchedulesVb, operation);
			ArrayList arrayList = getAdfSchedulesDetailsWb().getPageLoadValuesForProcessControlStatus();
			session.setAttribute("pageLoadValuesForStatus", arrayList);
			adfSchedulesVb.setCountry(country);
			adfSchedulesVb.setLeBook(leBook);
			adfSchedulesVb.setCronCount(cronCount);
			adfSchedulesVb.setCronName(cronName);
			adfSchedulesVb.setCronStatus(cronStatus);
			adfSchedulesVb.setAcquisitionProcessType(acquisitionProcessType);
			modelAndView.addObject("ScheduleAddPageLoadValues", exceptionCode);
			modelAndView.addObject("SessionCronCount", adfSchedulesVb.getCronCount());
			modelAndView.addObject("SessionCronNode", adfSchedulesVb.getNode());
			session.removeAttribute("VisionBusinessDate");
			session.removeAttribute("LastBusinessDate");
			session.removeAttribute("VisionBusinessFeedDate");

		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView majorAdfChange(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			String operation = "Add";
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AdfSchedulesAdd");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb(); 
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			operation = adfSchedulesVb.getScreenName();
			if(ValidationUtil.isValid(adfSchedulesVb.getCountry()))
				adfSchedulesVb.setCountry(adfSchedulesVb.getCountry().toUpperCase());
			else
				adfSchedulesVb.setCountry(defaultCountry);
			if(ValidationUtil.isValid(adfSchedulesVb.getLeBook().toUpperCase()))
				adfSchedulesVb.setLeBook(adfSchedulesVb.getLeBook().toUpperCase());
			else
				adfSchedulesVb.setLeBook(defaultLeBook);
			int runningCount = getAdfSchedulesWb().getAdfSchedulesDao().getCountOfRunningTemplates(adfSchedulesVb.getAdfNumber());
			if(runningCount>0){
				ExceptionCode exceptionCode =  CommonUtils.getResultObject("AdfSchedules", Constants.WE_HAVE_ERROR_DESCRIPTION, operation, "EOD has been processed or ADF is in progress or ADF about to be initiated. Cannot modify/reinitiate adf ["+adfSchedulesVb.getAdfNumber()+"]. Please refresh & check.");
				if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					exceptionCode.setOtherInfo(adfSchedulesVb);
					modelAndView.addObject("ExceptionCode", exceptionCode);
					 return modelAndView;
				}
			}
			ExceptionCode  exceptionCode= getAdfSchedulesDetailsWb().getQueryList(adfSchedulesVb, operation);
			String businessDate = getAdfSchedulesDetailsWb().getDateFromVisionBusinessDate(adfSchedulesVb);
			String VisionBusinessDate = businessDate;
			String LastBusinessDate = businessDate;
			
			String businessFeedDate = getAdfSchedulesDetailsWb().getDateForBusinessFeedDate(adfSchedulesVb);
			session.setAttribute("VisionBusinessFeedDate", businessFeedDate);

			session.setAttribute("BuildContols", exceptionCode);
			session.setAttribute("VisionBusinessDate", VisionBusinessDate);
			session.setAttribute("LastBusinessDate", LastBusinessDate);
			modelAndView.addObject("childPageLoadValues", exceptionCode);
			
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView insert(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode  exceptionCode = null;
		ArrayList<AdfControlsVb> buildArrayListTemp = null;
		try{
			modelAndView = new ModelAndView("AdfSchedulesAdd");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb(); 
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			buildArrayListTemp = createBuildControls(request, adfSchedulesVb);
			List<AdfControlsVb> buildArrayList = getAdfSchedulesDetailsWb().buildHierarchicalData(buildArrayListTemp);
			adfSchedulesVb.setAdfControlsList(buildArrayList);
			exceptionCode = getAdfSchedulesWb().insertBuildSchedules(adfSchedulesVb, adfSchedulesVb.getScreenName());
			exceptionCode.setRequest(buildArrayListTemp);
			exceptionCode.setActionType(adfSchedulesVb.getScreenName());
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			exceptionCode.setRequest(buildArrayListTemp);
			modelAndView.addObject("ExceptionCode", exceptionCode);			
			return modelAndView;
		}
	}
	protected ArrayList<AdfControlsVb> createBuildControls(HttpServletRequest request, AdfSchedulesVb adfSchedulesVb){
		ArrayList<AdfControlsVb> buildControlsList = new ArrayList<AdfControlsVb>();
		int recordCount = Integer.parseInt(request.getParameter("txtBuildControls"));
		AdfControlsVb adfControlsVb = null;
		for(int i = 0; i<recordCount; i++){
			adfControlsVb = new AdfControlsVb();
			
//			For ADF addition in ADF Process Control
			if(request.getParameter("htxtCountry"+i)!= null)
				adfControlsVb.setCountry(request.getParameter("htxtCountry"+i));
			if(request.getParameter("htxtLeBook"+i)!= null)
				adfControlsVb.setLeBook(request.getParameter("htxtLeBook"+i));
			/*if(request.getParameter("htxtBusinessDate"+i)!= null)
				adfControlsVb.setBusinessDate(request.getParameter("htxtBusinessDate"+i));*/
			adfControlsVb.setBusinessDate(adfSchedulesVb.getBusinessDate());
			if(request.getParameter("htxtTemplateName"+i)!= null)
				adfControlsVb.setTemplateName(request.getParameter("htxtTemplateName"+i));
			if(request.getParameter("htxtFilePattern"+i)!= null)
				adfControlsVb.setFilePattern(request.getParameter("htxtFilePattern"+i));
			if(request.getParameter("htxtExcelFilePattern"+i)!= null)
				adfControlsVb.setExcelFilePattern(request.getParameter("htxtExcelFilePattern"+i));
			if(request.getParameter("htxtExcelTemplateId"+i)!= null)
				adfControlsVb.setExcelTemplateId(request.getParameter("htxtExcelTemplateId"+i));
			if(request.getParameter("htxtNextProcessTime"+i)!= null)
				adfControlsVb.setNextProcessTime(request.getParameter("htxtNextProcessTime"+i));
			if(request.getParameter("htxtAcquisitionProcessType"+i)!= null)
				adfControlsVb.setAcquisitionProcessType(request.getParameter("htxtAcquisitionProcessType"+i));
			if(request.getParameter("htxtConnectivityType"+i)!= null)
				adfControlsVb.setConnectivityType(request.getParameter("htxtConnectivityType"+i));
			if(request.getParameter("htxtConnectivityDetails"+i)!= null)
				adfControlsVb.setConnectivityDetails(request.getParameter("htxtConnectivityDetails"+i));
			if(request.getParameter("htxtDatabaseType"+i)!= null)
				adfControlsVb.setDatabaseType(request.getParameter("htxtDatabaseType"+i));
			if(request.getParameter("htxtDatabaseConnectivityDetails"+i)!= null)
				adfControlsVb.setDatabaseConnectivityDetails(request.getParameter("htxtDatabaseConnectivityDetails"+i));
			if(request.getParameter("htxtServerFolderDetails"+i)!= null)
				adfControlsVb.setServerFolderDetails(request.getParameter("htxtServerFolderDetails"+i));
			if(request.getParameter("htxtSourceScriptType"+i)!= null)
				adfControlsVb.setSourceScriptType(request.getParameter("htxtSourceScriptType"+i));
			if(request.getParameter("htxtSourceServerScripts"+i)!= null)
				adfControlsVb.setSourceServerScripts(request.getParameter("htxtSourceServerScripts"+i));
			if(request.getParameter("htxtTargetScriptType"+i)!= null)
				adfControlsVb.setTargetScriptType(request.getParameter("htxtTargetScriptType"+i));
			if(request.getParameter("htxtTargetServerScripts"+i)!= null)
				adfControlsVb.setTargetServerScripts(request.getParameter("htxtTargetServerScripts"+i));
			if(request.getParameter("htxtReadinessScriptsType"+i)!= null)
				adfControlsVb.setReadinessScriptsType(request.getParameter("htxtReadinessScriptsType"+i));
			if(request.getParameter("htxtAcquisitionReadinessScripts"+i)!= null)
				adfControlsVb.setAcquisitionReadinessScripts(request.getParameter("htxtAcquisitionReadinessScripts"+i));
			if(request.getParameter("htxtPreactivityScriptType"+i)!= null)
				adfControlsVb.setPreactivityScriptType(request.getParameter("htxtPreactivityScriptType"+i));
			if(request.getParameter("htxtPreactivityScripts"+i)!= null)
				adfControlsVb.setPreactivityScripts(request.getParameter("htxtPreactivityScripts"+i));
			if(request.getParameter("htxtFrequencyProcess"+i)!= null)
				adfControlsVb.setFrequencyProcess(request.getParameter("htxtFrequencyProcess"+i));
			if(request.getParameter("htxtStartTime"+i)!= null)
				adfControlsVb.setStartTime(request.getParameter("htxtStartTime"+i));
			if(request.getParameter("htxtEndTime"+i)!= null)
				adfControlsVb.setEndTime(request.getParameter("htxtEndTime"+i));
			if(request.getParameter("htxtSubAdfNumber"+i)!= null)
				adfControlsVb.setSubAdfNumber(request.getParameter("htxtSubAdfNumber"+i));
			if(request.getParameter("htxtProcessSequence"+i)!= null)
				adfControlsVb.setProcessSequence(request.getParameter("htxtProcessSequence"+i));
			if(request.getParameter("htxtAccessPermission"+i)!= null)
				adfControlsVb.setAccessPermission(request.getParameter("htxtAccessPermission"+i));
			if(request.getParameter("htxtAcquisitionReadinessFlag"+i)!= null)
				adfControlsVb.setAcquisitionReadinessFlag(request.getParameter("htxtAcquisitionReadinessFlag"+i));
			if(request.getParameter("htxtRecordsFetchedCount"+i)!= null)
				adfControlsVb.setRecordsFetchedCount(request.getParameter("htxtRecordsFetchedCount"+i));
			if(request.getParameter("txtDateLastExtraction"+i)!= null)
				adfControlsVb.setDateLastExtraction(request.getParameter("txtDateLastExtraction"+i));
			if(request.getParameter("htxtDebugMode"+i)!= null)
				adfControlsVb.setDebugMode(request.getParameter("htxtDebugMode"+i));
			if(request.getParameter("htxtAcquisitionStatus"+i)!= null)
				adfControlsVb.setAcquisitionStatus(request.getParameter("htxtAcquisitionStatus"+i));
			if(request.getParameter("htxtIntegrityScriptType"+i)!= null)
				adfControlsVb.setIntegrityScriptType(request.getParameter("htxtIntegrityScriptType"+i));
			if(request.getParameter("htxtIntegrityScriptName"+i)!= null)
				adfControlsVb.setIntegrityScriptName(request.getParameter("htxtIntegrityScriptName"+i));
			if(request.getParameter("htxtAlert1Timeslot"+i)!= null)
				adfControlsVb.setAlert1Timeslot(request.getParameter("htxtAlert1Timeslot"+i));
			if(request.getParameter("htxtAlert1EmailIds"+i)!= null)
				adfControlsVb.setAlert1EmailIds(request.getParameter("htxtAlert1EmailIds"+i));
			if(request.getParameter("htxtAlert1MobileNo"+i)!= null)
				adfControlsVb.setAlert1MobileNo(request.getParameter("htxtAlert1MobileNo"+i));
			if(request.getParameter("htxtAlert2Timeslot"+i)!= null)
				adfControlsVb.setAlert2Timeslot(request.getParameter("htxtAlert2Timeslot"+i));
			if(request.getParameter("htxtAlert2EmailIds"+i)!= null)
				adfControlsVb.setAlert2EmailIds(request.getParameter("htxtAlert2EmailIds"+i));
			if(request.getParameter("htxtAlert2MobileNo"+i)!= null)
				adfControlsVb.setAlert2MobileNo(request.getParameter("htxtAlert2MobileNo"+i));
			if(request.getParameter("htxtAlert3Timeslot"+i)!= null)
				adfControlsVb.setAlert3Timeslot(request.getParameter("htxtAlert3Timeslot"+i));
			if(request.getParameter("htxtAlert3EmailIds"+i)!= null)
				adfControlsVb.setAlert3EmailIds(request.getParameter("htxtAlert3EmailIds"+i));
			if(request.getParameter("htxtAlert3MobileNo"+i)!= null)
				adfControlsVb.setAlert3MobileNo(request.getParameter("htxtAlert3MobileNo"+i));
			if(request.getParameter("htxtAdfSuccessfulEmailIds"+i)!= null)
				adfControlsVb.setAdfSuccessfulEmailIds(request.getParameter("htxtAdfSuccessfulEmailIds"+i));
			if(request.getParameter("htxtAdfFailedEmailIds"+i)!= null)
				adfControlsVb.setAdfFailedEmailIds(request.getParameter("htxtAdfFailedEmailIds"+i));
			if(request.getParameter("htxtAutoauthTime"+i)!= null)
				adfControlsVb.setAutoauthTime(request.getParameter("htxtAutoauthTime"+i));
			if(request.getParameter("htxtAcquProcesscontrolStatus"+i)!= null)
				adfControlsVb.setAcquProcesscontrolStatus(request.getParameter("htxtAcquProcesscontrolStatus"+i));
			if(request.getParameter("htxtMajorBuild"+i)!= null)
				adfControlsVb.setMajorBuild(request.getParameter("htxtMajorBuild"+i));
			if(request.getParameter("htxtRunItAt"+i)!= null)
				adfControlsVb.setRunItAt(Integer.parseInt(request.getParameter("htxtRunItAt"+i)));
			if(request.getParameter("htxtRun"+i)!= null)
				adfControlsVb.setRunIt(request.getParameter("htxtRun"+i));
			if(request.getParameter("htxtFullBuild"+i)!= null)
				adfControlsVb.setFullBuild(request.getParameter("htxtFullBuild"+i));
			if(request.getParameter("htxtDebug"+i)!= null)
				adfControlsVb.setDebug(request.getParameter("htxtDebug"+i));
			
			if(request.getParameter("htxtCbEmailIds"+i)!= null)
				adfControlsVb.setCbEmailIds(request.getParameter("htxtCbEmailIds"+i));
			
			if(request.getParameter("txtLastBuildDate"+i)!= null)
				adfControlsVb.setLastBuildDate(request.getParameter("txtLastBuildDate"+i));
			
			if(request.getParameter("txtSubBuildNumber"+i) != null)
				adfControlsVb.setSubBuildNumber(request.getParameter("txtSubBuildNumber"+i));
			
			if(request.getParameter("txtMajorBuild"+i) != null)
				adfControlsVb.setBuildModule(request.getParameter("txtMajorBuild"+i).trim());			
			
			if(request.getParameter("txtAssociatedBuild"+i) != null)
				adfControlsVb.setBuild(request.getParameter("txtAssociatedBuild"+i));

			if(request.getParameter("txtCountry"+i) != null)
				adfControlsVb.setCountry(request.getParameter("txtCountry"+i));

			if(request.getParameter("txtLeBook"+i) != null)
				adfControlsVb.setLeBook(request.getParameter("txtLeBook"+i));

			if(request.getParameter("txtBCSequence"+i) != null)
				adfControlsVb.setBcSequence(request.getParameter("txtBCSequence"+i));

			if(request.getParameter("txtSubmitterId"+i) != null)
				adfControlsVb.setSubmitterId(request.getParameter("txtSubmitterId"+i));

			if(request.getParameter("txtLevel"+i) != null)
				adfControlsVb.setBuildLevel(Integer.parseInt(request.getParameter("txtLevel"+i)));

			if(request.getParameter("txtMakerId"+i) != null)
				adfControlsVb.setMaker(Long.parseLong(request.getParameter("txtMakerId"+i)));

			if(request.getParameter("txtVerifierId"+i) != null)
				adfControlsVb.setVerifier(Long.parseLong(request.getParameter("txtVerifierId"+i)));

			/*if(request.getParameter("txtRunIt"+i) != null)
				adfControlsVb.setRunIt(request.getParameter("txtRunIt"+i));*/

			if(request.getParameter("txtProgramType"+i) != null)
				adfControlsVb.setProgramType(request.getParameter("txtProgramType"+i));

			if(request.getParameter("txtExpandFlag"+i) != null)
				adfControlsVb.setExpandFlag(request.getParameter("txtExpandFlag"+i));
			
			/*if(request.getParameter("chkboxHidden"+i)!=null){
				adfControlsVb.setRunIt(request.getParameter("chkboxHidden"+i));
			}else{
				adfControlsVb.setRunIt("N");
			}
			if(request.getParameter("Debug"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("Debug"+i))){
					adfControlsVb.setDebug("Y");
				}
			}else{
				adfControlsVb.setDebug("N");
			}
			if(request.getParameter("chkboxDebugHidden"+i)!=null){
				adfControlsVb.setDebug(request.getParameter("chkboxDebugHidden"+i));
			}else{
				adfControlsVb.setDebug("N");
			}
			if(request.getParameter("FullBuild"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("FullBuild"+i))){
					adfControlsVb.setFullBuild("Y");
				}
			}else{
				adfControlsVb.setFullBuild("N");
			}		
			if(request.getParameter("chkboxFullBuildHidden"+i)!=null){
				adfControlsVb.setFullBuild(request.getParameter("chkboxFullBuildHidden"+i));
			}else{
				adfControlsVb.setFullBuild("N");
			}*/
			
			if(request.getParameter("htxtADFType"+i)!= null)
				adfSchedulesVb.setAdfType(request.getParameter("htxtADFType"+i));
			
			if(request.getParameter("hlstAdfCustomStatus"+i)!= null)
				adfSchedulesVb.setAdfCustomStatus(request.getParameter("hlstAdfCustomStatus"+i));
			
			if(request.getParameter("htxtEodModifyFlag"+i)!= null)
				adfSchedulesVb.setEodModifyFlag(request.getParameter("htxtEodModifyFlag"+i));
			
			buildControlsList.add(adfControlsVb);
		}		
		return buildControlsList;
	}
	protected ArrayList<AdfSchedulesVb> createBuildSchedule(HttpServletRequest request, AdfSchedulesVb adfSchedulesVb){
		ArrayList<AdfSchedulesVb> buildScheduleList = new ArrayList<AdfSchedulesVb>();
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			adfSchedulesVb = new AdfSchedulesVb();
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					adfSchedulesVb.setChecked(true);
				}
			}
			if(request.getParameter("htxtAdfScheduleStatus"+i) != null)
				adfSchedulesVb.setAdfScheduleStatus(request.getParameter("htxtAdfScheduleStatus"+i));
			
			if(request.getParameter("htxtSupportContact"+i) != null)
				adfSchedulesVb.setSupportContact(request.getParameter("htxtSupportContact"+i));
			
			if(request.getParameter("htxtBusinessDate"+i) != null)
				adfSchedulesVb.setBusinessDate(request.getParameter("htxtBusinessDate"+i));
			
			if(request.getParameter("htxtFeedDate"+i) != null)
				adfSchedulesVb.setFeedDate(request.getParameter("htxtFeedDate"+i));
			
			if(request.getParameter("htxtNotify"+i) != null)
				adfSchedulesVb.setNotify(request.getParameter("htxtNotify"+i));

			if(request.getParameter("htxtParallelProcsCount"+i) != null)
				adfSchedulesVb.setParallelProcsCount(Integer.parseInt(request.getParameter("htxtParallelProcsCount"+i)));

			if(request.getParameter("htxtStartTime"+i) != null)
				adfSchedulesVb.setStartTime(request.getParameter("htxtStartTime"+i));

			if(request.getParameter("htxtEndTime"+i) != null)
				adfSchedulesVb.setEndTime(request.getParameter("htxtEndTime"+i));

			if(request.getParameter("htxtDateCreation"+i) != null)
				adfSchedulesVb.setDateCreation(request.getParameter("htxtDateCreation"+i));

			if(request.getParameter("htxtDateLastModified"+i) != null)
				adfSchedulesVb.setDateLastModified(request.getParameter("htxtDateLastModified"+i));

			if(request.getParameter("htxtRecurringFrequency"+i) != null)
				adfSchedulesVb.setRecurringFrequency(request.getParameter("htxtRecurringFrequency"+i));

			if(request.getParameter("htxtAdfNo"+i) != null)
				adfSchedulesVb.setAdfNumber(request.getParameter("htxtAdfNo"+i));

			if(request.getParameter("htxtCountry"+i) != null)
				adfSchedulesVb.setCountry(request.getParameter("htxtCountry"+i));

			if(request.getParameter("htxtLeBook"+i) != null)
				adfSchedulesVb.setLeBook(request.getParameter("htxtLeBook"+i));

			if(request.getParameter("htxtMajorBuild"+i) != null)
				adfSchedulesVb.setMajorBuild(request.getParameter("htxtMajorBuild"+i));

			if(request.getParameter("htxtScheduleDate"+i) != null)
				adfSchedulesVb.setScheduledDate(request.getParameter("htxtScheduleDate"+i));

			if(request.getParameter("htxtSubmitterId"+i) != null)
				adfSchedulesVb.setSubmitterId(Integer.parseInt(request.getParameter("htxtSubmitterId"+i)));
			
			if(request.getParameter("htxtNode"+i) != null)
				adfSchedulesVb.setNode(request.getParameter("htxtNode"+i));
			
			if(request.getParameter("htxtAcquisitionProcessType"+i)!= null)
				adfSchedulesVb.setAcquisitionProcessType(request.getParameter("htxtAcquisitionProcessType"+i));
			
			if(request.getParameter("htxtADFType"+i)!= null)
				adfSchedulesVb.setAdfType(request.getParameter("htxtADFType"+i));
			
			if(request.getParameter("hlstAdfCustomStatus"+i)!= null)
				adfSchedulesVb.setAdfCustomStatus(request.getParameter("hlstAdfCustomStatus"+i));
			
			if(request.getParameter("htxtEodModifyFlag"+i)!= null)
				adfSchedulesVb.setEodModifyFlag(request.getParameter("htxtEodModifyFlag"+i));
			
			buildScheduleList.add(adfSchedulesVb);
		}
		return buildScheduleList;
	}	
	
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AdfSchedules");
			AdfSchedulesVb adfSchedulesVb=new AdfSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request,adfSchedulesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfSchedulesWb().getQueryResults(adfSchedulesVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			modelAndView.addObject("QueryResults", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView listFilesFromFtpServer(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList arrayList = new ArrayList<Object>();
		try{
			modelAndView = new ModelAndView("VisionFileDownloadForAdf");
			FileInfoVb fileInfoVb = new FileInfoVb();
			ServletRequestDataBinder binder = createBinder(request, fileInfoVb);
			binder.bind(request);
			String node = fileInfoVb.getName();
			String groupBy = "Date";
			String errLogStakeHolder="";
			if("T".equalsIgnoreCase(fileInfoVb.getGroupBy())){
				groupBy = "Table";
			}else if("B".equalsIgnoreCase(fileInfoVb.getGroupBy())){
				groupBy = "Build";
			}
			if(ValidationUtil.isValid(request.getParameter("stakeholder"))){
				errLogStakeHolder =request.getParameter("stakeholder");
				errLogStakeHolder =getAdfSchedulesDetailsWb().getAdfSchedulesDao().removeDescLeBook(errLogStakeHolder);
			}
			
			String currentNodeName=fileInfoVb.getName();
			ExceptionCode exceptionCode = getAdfSchedulesWb().listFilesFromFtpServer(fileInfoVb.getDownloadType(), groupBy, currentNodeName,errLogStakeHolder);
			arrayList.add(fileInfoVb);
			arrayList.add(exceptionCode);
			arrayList.add(node);
			request.getSession().setAttribute("childPageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			request.getSession().removeAttribute("childPageLoadValues");
			RuntimeCustomException ex = (RuntimeCustomException)e;
			ExceptionCode exceptionCode1 = new ExceptionCode();
			exceptionCode1=ex.getCode();
			exceptionCode1.setErrorMsg(exceptionCode1.getErrorMsg().replaceAll("\n", ""));
			modelAndView.addObject("ExceptionCode", exceptionCode1);
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView transfer(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<AdfSchedulesVb> buildSchedulesList = new ArrayList<AdfSchedulesVb>();
		try{
			modelAndView = new ModelAndView("AdfSchedules");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			String updateNode=adfSchedulesVb.getStartCronNode();
			buildSchedulesList = createBuildSchedule(request, adfSchedulesVb);
			exceptionCode.setOtherInfo(adfSchedulesVb);
			ExceptionCode exceptionCode1 = getAdfSchedulesWb().transfer(exceptionCode, buildSchedulesList, updateNode);
			exceptionCode1.setActionType("ReInitiate");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView getAcquisitionProcessType(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ProcessFrequency");
			AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesVb);
			binder.bind(request);
			String requestType = "";
			if(request.getParameter("requestType") != null)
				requestType = request.getParameter("requestType");
				
			List<AdfSchedulesVb> queryList = getAdfSchedulesDetailsWb().getAdfSchedulesDao().getAcquisitionProcessTypeAndMajorBild(adfSchedulesVb, requestType);
			modelAndView.addObject("ExceptionCode", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView getAdfReportData(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			String Legalvehicle ="";
			String AdfBusinessDate ="";
			String AdfFeedDate ="";
			String ddPrompt ="";
			String ddpromptValue ="";
			modelAndView = new ModelAndView("AdfReportDisplay");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			ArrayList<String> prompts =new ArrayList<>();
			if(ValidationUtil.isValid(reportsWriterVb.getReportId()) && "ACQALERT11".equalsIgnoreCase(reportsWriterVb.getReportId())){
				reportsWriterVb.setParameter1(request.getParameter("promptId1.selectedValue1.field1"));
				reportsWriterVb.setParameter2(request.getParameter("promptId2.selectedValue1.field1"));
				reportsWriterVb.setParameter3(request.getParameter("promptId3.selectedValue1.field1"));
				reportsWriterVb.setParameter4(request.getParameter("promptId4.selectedValue1.field1"));
				reportsWriterVb.setParameter5(request.getParameter("promptId4.selectedValue1.field2"));
				reportsWriterVb.setPromptId1(request.getParameter("promptString4"));
				
		}else{
				reportsWriterVb.setLegalVehiclesFlag(request.getParameter("leBook"));
				reportsWriterVb.setParameter2(request.getParameter("frequencyProcess"));
				AdfBusinessDate =request.getParameter("businessDate");
				AdfFeedDate =request.getParameter("feedDate");
				AdfBusinessDate = getAdfSchedulesDao().getAdfBusinessFeedDate(AdfBusinessDate);
				AdfFeedDate = getAdfSchedulesDao().getAdfBusinessFeedDate(AdfFeedDate);
				reportsWriterVb.setParameter3(AdfBusinessDate+","+AdfFeedDate);
				Legalvehicle =getAdfSchedulesDao().getAdfLegalvehicle(reportsWriterVb);
				reportsWriterVb.setParameter1(Legalvehicle);
				prompts.add("Legal Vehicle"+"-"+request.getParameter("leBook"));
				prompts.add("Frequency "+"-"+reportsWriterVb.getCaption2());
				prompts.add("Adf Date"+"-"+"Business"+" "+AdfBusinessDate+" "+"Feed"+" "+AdfFeedDate);
			}
			if(ValidationUtil.isValid(reportsWriterVb.getReportId()) && "ACQALERT11".equalsIgnoreCase(reportsWriterVb.getReportId())){
				prompts.add("Legal Vehicle"+"-"+request.getParameter("promptId1.selectedValue1.field2"));
				prompts.add("Frequency"+"-"+request.getParameter("promptId2.selectedValue1.field2"));
				prompts.add("Adf Date"+"-"+request.getParameter("promptId3.selectedValue1.field2"));
				 ddPrompt = request.getParameter("promptString4");
				 ddpromptValue = request.getParameter("promptId4.selectedValue1.field2");
				 prompts.add(ddPrompt+"-"+ddpromptValue);
			}
			
			ExceptionCode exceptionCode = getAdfSchedulesWb().getAdfListReportData(reportsWriterVb);
			modelAndView.addObject("promptsPageLoadValues", exceptionCode);
			modelAndView.addObject("prompts", prompts);
			return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public void getAdfXlsListExport(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = null;
		try{
			modelAndView = new ModelAndView("AdfReportDisplay");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			
			String displayName =request.getParameter("displayName");
				   reportsWriterVb.setReportCategory("ADF");
				   reportsWriterVb.setReportCategoryDesc(displayName);
			
			List<PromptIdsVb> Adfprompts = genrateLiist(request);
			exceptionCode = getReportWriterWb().listExportToXls(Adfprompts, reportsWriterVb);
			if(exceptionCode.getErrorCode()==1){
				response.setStatus(HttpServletResponse.SC_OK);
			}else{
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCode.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		}catch(RuntimeCustomException re){
			response.setStatus(404);
			try {
				response.getWriter().write((String)exceptionCode.getRequest());
				response.getWriter().flush();
				response.getWriter().close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}catch (Exception e) {
			return;
		}
	}
	public void getAdfCsvListExport(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;	
		ExceptionCode exceptionCode = null;
		try{
			modelAndView = new ModelAndView("AdfReportDisplay");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			
			String displayName =request.getParameter("displayName");
			   reportsWriterVb.setReportCategory("ADF");
			   reportsWriterVb.setReportCategoryDesc(displayName);
	
			   
			List<PromptIdsVb> prompts = genrateLiist(request);
			exceptionCode = getReportWriterWb().exportListDataToCSV(reportsWriterVb, prompts, SessionContextHolder.getContext().getVisionId());
			if(exceptionCode.getErrorCode()==1){
				response.setStatus(HttpServletResponse.SC_OK);
			}else{
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCode.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		}catch(RuntimeCustomException re){
			response.setStatus(404);
			try {
				response.getWriter().write((String)exceptionCode.getRequest());
				response.getWriter().flush();
				response.getWriter().close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}catch (Exception e) {
			return;
		}
	}
	public List<PromptIdsVb> genrateLiist(HttpServletRequest request){
		List<PromptIdsVb> list = new ArrayList<PromptIdsVb>();
		PromptIdsVb vObject;
		HttpSession session= request.getSession();
		session.removeAttribute("TmpListDashBoard");
 		int recordCount = request.getParameter("htxtoffset") == null ? 0 : Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 1; i<=recordCount; i++){
			vObject = new PromptIdsVb();
			if(request.getParameter("promptId"+i) != null)
				vObject.setPromptId(request.getParameter("promptId"+i));
				vObject.setPromptType(request.getParameter("promptType"+i));
				vObject.setPromptString(request.getParameter("promptString"+i));
			if(request.getParameter("promptId"+i+"selectedValue1field1") != null){
				vObject.setSelectedValue1(new PromptTreeVb());
				vObject.getSelectedValue1().setField1(request.getParameter("promptId"+i+"selectedValue1field1"));
				if(request.getParameter("promptId"+i+"selectedValue1field2") != null){
					vObject.getSelectedValue1().setField2(request.getParameter("promptId"+i+"selectedValue1field2"));
				}else{
					vObject.getSelectedValue1().setField2(vObject.getSelectedValue1().getField1());
				}
			}
			if(request.getParameter("promptId"+i+"selectedValue2field1") != null){
				vObject.setSelectedValue2(new PromptTreeVb());
				vObject.getSelectedValue2().setField1(request.getParameter("promptId"+i+"selectedValue2field1"));
				if(request.getParameter("promptId"+i+"selectedValue2field2") != null){
					vObject.getSelectedValue2().setField2(request.getParameter("promptId"+i+"selectedValue2field2"));
				}else{
					vObject.getSelectedValue2().setField2(vObject.getSelectedValue2().getField1());
				}
			}
			list.add(vObject);
		}
		session.setAttribute("TmpListDashBoard", list);
		return list;
	}
	
	public ModelAndView getadfSchedulesDetailsAudit(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AdfSchedulesConsoleAudit");
			AdfSchedulesDetailsVb adfSchedulesDetailsVb=new AdfSchedulesDetailsVb();
			ServletRequestDataBinder binder = createBinder(request, adfSchedulesDetailsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfSchedulesDetailsWb().adfSchedulesDetailsAudit(adfSchedulesDetailsVb);
			modelAndView.addObject("QueryResults", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
}