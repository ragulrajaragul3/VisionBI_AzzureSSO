package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.vb.BuildControlsVb;
import com.vision.vb.BuildSchedulesVb;
import com.vision.wb.BuildSchedulesDetailsWb;
import com.vision.wb.BuildSchedulesWb;

public class BuildSchedulesController extends MultiActionController{
	private BuildSchedulesWb buildSchedulesWb;
	private BuildSchedulesDetailsWb buildSchedulesDetailsWb;

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BuildSchedules");
			BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb();
			ArrayList arrayList = getBuildSchedulesWb().getPageLoadValues(buildSchedulesVb);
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
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("BuildSchedules");
			BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, buildSchedulesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBuildSchedulesWb().getQueryResults(buildSchedulesVb);
			modelAndView.addObject("QueryResults", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView startBuildCron(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("BuildSchedules");
			BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, buildSchedulesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBuildSchedulesWb().startCron(buildSchedulesVb);
			modelAndView.addObject("QueryResults", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView buildScheduleDetails(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("BuildScheduleDetails");
			BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb(); 
			ServletRequestDataBinder binder = createBinder(request, buildSchedulesVb);
			binder.bind(request);
			ExceptionCode  exceptionCode= getBuildSchedulesWb().getBuildScheduleDetails(buildSchedulesVb);
		     modelAndView.addObject("childPageLoadValues", exceptionCode);
		 return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView terminateBuild(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<BuildSchedulesVb> buildSchedulesList = new ArrayList<BuildSchedulesVb>();
		try{
			modelAndView = new ModelAndView("BuildSchedules");
			BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, buildSchedulesVb);
			binder.bind(request);
			buildSchedulesList = createBuildSchedule(request, buildSchedulesVb);
			exceptionCode.setOtherInfo(buildSchedulesVb);
			ExceptionCode exceptionCode1 = getBuildSchedulesWb().terminateBuild(exceptionCode, buildSchedulesList);
			exceptionCode1.setResponse(buildSchedulesList);
			exceptionCode1.setOtherInfo(buildSchedulesVb);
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
		List<BuildSchedulesVb> buildSchedulesList = new ArrayList<BuildSchedulesVb>();
		try{
			modelAndView = new ModelAndView("BuildSchedules");
			BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, buildSchedulesVb);
			binder.bind(request);
			buildSchedulesList = createBuildSchedule(request, buildSchedulesVb);
			exceptionCode.setOtherInfo(buildSchedulesVb);
			ExceptionCode exceptionCode1 = getBuildSchedulesWb().reInitiate(exceptionCode, buildSchedulesList);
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
		List<BuildSchedulesVb> buildSchedulesList = new ArrayList<BuildSchedulesVb>();
		try{
			modelAndView = new ModelAndView("BuildSchedules");
			BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request, buildSchedulesVb);
			binder.bind(request);
			buildSchedulesList = createBuildSchedule(request, buildSchedulesVb);
			exceptionCode.setOtherInfo(buildSchedulesVb);
			ExceptionCode exceptionCode1 = getBuildSchedulesWb().deleteRecord(exceptionCode, buildSchedulesList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView buildSchedulesAdd(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode  exceptionCode= null;
		try{
			String operation = "Add";
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BuildSchedulesAdd");
			BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb(); 
			ServletRequestDataBinder binder = createBinder(request, buildSchedulesVb);
			binder.bind(request);
			operation = buildSchedulesVb.getScreenName();
			buildSchedulesVb.setCountry(buildSchedulesVb.getCountry().toUpperCase());
			buildSchedulesVb.setLeBook(buildSchedulesVb.getLeBook().toUpperCase());
			exceptionCode= getBuildSchedulesDetailsWb().getMajorBuildList(buildSchedulesVb, operation);
			session.setAttribute("ScheduleAddPageLoadValues", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView majorBuildChange(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			String operation = "Add";
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BuildSchedulesAdd");
			BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb(); 
			ServletRequestDataBinder binder = createBinder(request, buildSchedulesVb);
			binder.bind(request);
			operation = buildSchedulesVb.getScreenName();
			buildSchedulesVb.setCountry(buildSchedulesVb.getCountry().toUpperCase());
			buildSchedulesVb.setLeBook(buildSchedulesVb.getLeBook().toUpperCase());
			ExceptionCode  exceptionCode= getBuildSchedulesDetailsWb().getQueryList(buildSchedulesVb, operation);
			session.setAttribute("BuildContols", exceptionCode);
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
		ArrayList<BuildControlsVb> buildArrayListTemp = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BuildSchedulesAdd");
			BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb(); 
			ServletRequestDataBinder binder = createBinder(request, buildSchedulesVb);
			binder.bind(request);
			buildArrayListTemp = createBuildControls(request, buildSchedulesVb);
			List<BuildControlsVb> buildArrayList = getBuildSchedulesDetailsWb().buildHierarchicalData(buildArrayListTemp);
			exceptionCode = getBuildSchedulesWb().insertBuildSchedules(buildSchedulesVb, buildArrayList, buildSchedulesVb.getScreenName());
			exceptionCode.setRequest(buildArrayListTemp);
			exceptionCode.setActionType(buildSchedulesVb.getScreenName());
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			exceptionCode.setRequest(buildArrayListTemp);
			modelAndView.addObject("ExceptionCode", exceptionCode);			
			return modelAndView;
		}
	}
	private ArrayList<BuildControlsVb> createBuildControls(HttpServletRequest request, BuildSchedulesVb buildSchedulesVb){
		ArrayList<BuildControlsVb> buildControlsList = new ArrayList<BuildControlsVb>();
		int recordCount = Integer.parseInt(request.getParameter("txtBuildControls"));
		BuildControlsVb buildControlsVb = null;
		for(int i = 0; i<recordCount; i++){
			buildControlsVb = new BuildControlsVb();
			if(request.getParameter("txtSubBuildNumber"+i) != null)
				buildControlsVb.setSubBuildNumber(request.getParameter("txtSubBuildNumber"+i));
			
			if(request.getParameter("txtBuild"+i) != null)
				buildControlsVb.setBuildModule(request.getParameter("txtBuild"+i).trim());			
			
			if(request.getParameter("txtAssociatedBuild"+i) != null)
				buildControlsVb.setBuild(request.getParameter("txtAssociatedBuild"+i));

			if(request.getParameter("txtCountry"+i) != null)
				buildControlsVb.setCountry(request.getParameter("txtCountry"+i));

			if(request.getParameter("txtLeBook"+i) != null)
				buildControlsVb.setLeBook(request.getParameter("txtLeBook"+i));

			if(request.getParameter("txtBCSequence"+i) != null)
				buildControlsVb.setBcSequence(request.getParameter("txtBCSequence"+i));

			if(request.getParameter("txtSubmitterId"+i) != null)
				buildControlsVb.setSubmitterId(request.getParameter("txtSubmitterId"+i));

			if(request.getParameter("txtLevel"+i) != null)
				buildControlsVb.setBuildLevel(Integer.parseInt(request.getParameter("txtLevel"+i)));

			if(request.getParameter("txtMakerId"+i) != null)
				buildControlsVb.setMaker(Long.parseLong(request.getParameter("txtMakerId"+i)));

			if(request.getParameter("txtVerifierId"+i) != null)
				buildControlsVb.setVerifier(Long.parseLong(request.getParameter("txtVerifierId"+i)));

			if(request.getParameter("txtRunIt"+i) != null)
				buildControlsVb.setRunIt(request.getParameter("txtRunIt"+i));

			if(request.getParameter("txtProgramType"+i) != null)
				buildControlsVb.setProgramType(request.getParameter("txtProgramType"+i));

			if(request.getParameter("txtExpandFlag"+i) != null)
				buildControlsVb.setExpandFlag(request.getParameter("txtExpandFlag"+i));
			
			if(request.getParameter("chkboxHidden"+i)!=null){
				buildControlsVb.setRunIt(request.getParameter("chkboxHidden"+i));
			}else{
				buildControlsVb.setRunIt("N");
			}
			if(request.getParameter("Debug"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("Debug"+i))){
					buildControlsVb.setDebug("Y");
				}
			}else{
				buildControlsVb.setDebug("N");
			}
			if(request.getParameter("chkboxDebugHidden"+i)!=null){
				buildControlsVb.setDebug(request.getParameter("chkboxDebugHidden"+i));
			}else{
				buildControlsVb.setDebug("N");
			}
			if(request.getParameter("FullBuild"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("FullBuild"+i))){
					buildControlsVb.setFullBuild("Y");
				}
			}else{
				buildControlsVb.setFullBuild("N");
			}		
			if(request.getParameter("chkboxFullBuildHidden"+i)!=null){
				buildControlsVb.setFullBuild(request.getParameter("chkboxFullBuildHidden"+i));
			}else{
				buildControlsVb.setFullBuild("N");
			}
			buildControlsList.add(buildControlsVb);
		}		
		return buildControlsList;
	}
	private ArrayList<BuildSchedulesVb> createBuildSchedule(HttpServletRequest request, BuildSchedulesVb buildSchedulesVb){
		ArrayList<BuildSchedulesVb> buildScheduleList = new ArrayList<BuildSchedulesVb>();
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		BuildControlsVb buildControlsVb = null;
		for(int i = 0; i<recordCount; i++){
			buildSchedulesVb = new BuildSchedulesVb();
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					buildSchedulesVb.setChecked(true);
				}
			}
			if(request.getParameter("htxtBuildScheduleStatus"+i) != null)
				buildSchedulesVb.setBuildScheduleStatus(request.getParameter("htxtBuildScheduleStatus"+i));
			
			if(request.getParameter("htxtSupportContact"+i) != null)
				buildSchedulesVb.setSupportContact(request.getParameter("htxtSupportContact"+i));
			
			if(request.getParameter("htxtNotify"+i) != null)
				buildSchedulesVb.setNotify(request.getParameter("htxtNotify"+i));

			if(request.getParameter("htxtParallelProcsCount"+i) != null)
				buildSchedulesVb.setParallelProcsCount(Integer.parseInt(request.getParameter("htxtParallelProcsCount"+i)));

			if(request.getParameter("htxtStartTime"+i) != null)
				buildSchedulesVb.setStartTime(request.getParameter("htxtStartTime"+i));

			if(request.getParameter("htxtEndTime"+i) != null)
				buildSchedulesVb.setEndTime(request.getParameter("htxtEndTime"+i));

			if(request.getParameter("htxtDateCreation"+i) != null)
				buildSchedulesVb.setDateCreation(request.getParameter("htxtDateCreation"+i));

			if(request.getParameter("htxtDateLastModified"+i) != null)
				buildSchedulesVb.setDateLastModified(request.getParameter("htxtDateLastModified"+i));

			if(request.getParameter("htxtRecurringFrequency"+i) != null)
				buildSchedulesVb.setRecurringFrequency(request.getParameter("htxtRecurringFrequency"+i));

			if(request.getParameter("htxtBuildNo"+i) != null)
				buildSchedulesVb.setBuildNumber(request.getParameter("htxtBuildNo"+i));

			if(request.getParameter("htxtCountry"+i) != null)
				buildSchedulesVb.setCountry(request.getParameter("htxtCountry"+i));

			if(request.getParameter("htxtLeBook"+i) != null)
				buildSchedulesVb.setLeBook(request.getParameter("htxtLeBook"+i));

			if(request.getParameter("htxtBuild"+i) != null)
				buildSchedulesVb.setBuild(request.getParameter("htxtBuild"+i));

			if(request.getParameter("htxtScheduleDate"+i) != null)
				buildSchedulesVb.setScheduledDate(request.getParameter("htxtScheduleDate"+i));

			if(request.getParameter("htxtSubmitterId"+i) != null)
				buildSchedulesVb.setSubmitterId(Integer.parseInt(request.getParameter("htxtSubmitterId"+i)));

			buildScheduleList.add(buildSchedulesVb);
		}		
		return buildScheduleList;
	}	
	public BuildSchedulesWb getBuildSchedulesWb() {
		return buildSchedulesWb;
	}

	public void setBuildSchedulesWb(BuildSchedulesWb buildSchedulesWb) {
		this.buildSchedulesWb = buildSchedulesWb;
	}
	public BuildSchedulesDetailsWb getBuildSchedulesDetailsWb() {
		return buildSchedulesDetailsWb;
	}
	public void setBuildSchedulesDetailsWb(
			BuildSchedulesDetailsWb buildSchedulesDetailsWb) {
		this.buildSchedulesDetailsWb = buildSchedulesDetailsWb;
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("BuildSchedules");
			BuildSchedulesVb buildSchedulesVb=new BuildSchedulesVb();
			ServletRequestDataBinder binder = createBinder(request,buildSchedulesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBuildSchedulesWb().getQueryResults(buildSchedulesVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			modelAndView.addObject("QueryResults", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
