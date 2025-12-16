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
import com.vision.vb.BuildDependenciesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.BuildDependenciesWb;
import com.vision.wb.BuildDependenciesWb;

public class BuildDependenciesController extends MultiActionController{
	
	private BuildDependenciesWb buildDependenciesWb;
	
	List<BuildDependenciesVb> buildDependenciesList = new ArrayList<BuildDependenciesVb>();
	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("BuildDependencies");
			BuildDependenciesVb buildDependenciesVb=new BuildDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, buildDependenciesVb);
			binder.bind(request);
			buildDependenciesList = genrateLiist(request, buildDependenciesVb);
			exceptionCode.setOtherInfo(buildDependenciesVb);
			ExceptionCode exceptionCode1 = getBuildDependenciesWb().modifyRecord(exceptionCode, buildDependenciesList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("BuildDependencies");
			BuildDependenciesVb buildDependenciesVb=new BuildDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, buildDependenciesVb);
			binder.bind(request);
			buildDependenciesList = genrateLiist(request, buildDependenciesVb);
			ExceptionCode exceptionCode = getBuildDependenciesWb().bulkReject(buildDependenciesList, buildDependenciesVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("BuildDependencies");
			BuildDependenciesVb buildDependenciesVb=new BuildDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, buildDependenciesVb);
			binder.bind(request);
			buildDependenciesList = genrateLiist(request, buildDependenciesVb);
			ExceptionCode exceptionCode = getBuildDependenciesWb().bulkApprove(buildDependenciesList, buildDependenciesVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BuildDependenciesPop1");
			BuildDependenciesVb buildDependenciesVb=new BuildDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, buildDependenciesVb);
			binder.bind(request);
			List<BuildDependenciesVb> queryList = getBuildDependenciesWb().getQueryPopupResults(buildDependenciesVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("BuildDependencies");
			BuildDependenciesVb buildDependenciesVb=new BuildDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, buildDependenciesVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				buildDependenciesVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					buildDependenciesVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				buildDependenciesVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getBuildDependenciesWb().getQueryResults(buildDependenciesVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("BuildDependencies");
			BuildDependenciesVb buildDependenciesVb=new BuildDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, buildDependenciesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			BuildDependenciesVb buildDependenciesVb=new BuildDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, buildDependenciesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getBuildDependenciesWb().reviewRecord(buildDependenciesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BuildDependencies");
			ArrayList arrayList = getBuildDependenciesWb().getPageLoadValues();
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
			return modelAndView;
		}
	}	
	public List<BuildDependenciesVb> genrateLiist(HttpServletRequest request, BuildDependenciesVb vObjMain){
		List<BuildDependenciesVb> list = new ArrayList<BuildDependenciesVb>();
		BuildDependenciesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new BuildDependenciesVb();
			vObject.setBuildModule(vObjMain.getBuildModule());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("txtDepedentBuild"+i) != null)
				vObject.setDependentBuild(request.getParameter("txtDepedentBuild"+i));
			
			if(request.getParameter("lstDependencyType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstDependencyType"+i)))
					vObject.setDependencyType(request.getParameter("lstDependencyType"+i));

			if(request.getParameter("lstErrorType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstErrorType"+i)))
					vObject.setErrorType(request.getParameter("lstErrorType"+i));
			
			if(request.getParameter("txtWaitTime"+i) != null)
				vObject.setWaitTime(request.getParameter("txtWaitTime"+i));

			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public BuildDependenciesWb getBuildDependenciesWb() {
		return buildDependenciesWb;
	}
	public void setBuildDependenciesWb(BuildDependenciesWb buildDependenciesWb) {
		this.buildDependenciesWb = buildDependenciesWb;
	}

}
