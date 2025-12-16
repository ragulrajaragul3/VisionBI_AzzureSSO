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
import com.vision.vb.BuildControlsStatsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.BuildControlsStatsWb;

public class BuildControlsStatsController extends MultiActionController{
	
	private BuildControlsStatsWb buildControlsStatsWb;
	
	List<BuildControlsStatsVb> buildControlsStatsList = new ArrayList<BuildControlsStatsVb>();
	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("BuildControlsStats");
			BuildControlsStatsVb buildControlsStatsVb=new BuildControlsStatsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsStatsVb);
			binder.bind(request);
			buildControlsStatsList = genrateLiist(request, buildControlsStatsVb);
			exceptionCode.setOtherInfo(buildControlsStatsVb);
			ExceptionCode exceptionCode1 = getBuildControlsStatsWb().modifyRecord(exceptionCode, buildControlsStatsList);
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
			
			modelAndView = new ModelAndView("BuildControlsStats");
			BuildControlsStatsVb buildControlsStatsVb=new BuildControlsStatsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsStatsVb);
			binder.bind(request);
			buildControlsStatsList = genrateLiist(request, buildControlsStatsVb);
			ExceptionCode exceptionCode = getBuildControlsStatsWb().bulkReject(buildControlsStatsList, buildControlsStatsVb);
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
			modelAndView = new ModelAndView("BuildControlsStats");
			BuildControlsStatsVb buildControlsStatsVb=new BuildControlsStatsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsStatsVb);
			binder.bind(request);
			buildControlsStatsList = genrateLiist(request, buildControlsStatsVb);
			ExceptionCode exceptionCode = getBuildControlsStatsWb().bulkApprove(buildControlsStatsList, buildControlsStatsVb);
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
			modelAndView = new ModelAndView("BuildControlsStatsPop1");
			BuildControlsStatsVb buildControlsStatsVb=new BuildControlsStatsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsStatsVb);
			binder.bind(request);
			List<BuildControlsStatsVb> queryList = getBuildControlsStatsWb().getQueryPopupResults(buildControlsStatsVb);
			arrListLocal.add(getBuildControlsStatsWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));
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
			modelAndView = new ModelAndView("BuildControlsStats");
			BuildControlsStatsVb buildControlsStatsVb=new BuildControlsStatsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsStatsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				buildControlsStatsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					buildControlsStatsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				buildControlsStatsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getBuildControlsStatsWb().getQueryResults(buildControlsStatsVb);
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
			modelAndView = new ModelAndView("BuildControlsStats");
			BuildControlsStatsVb buildControlsStatsVb=new BuildControlsStatsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsStatsVb);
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
			BuildControlsStatsVb buildControlsStatsVb=new BuildControlsStatsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsStatsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getBuildControlsStatsWb().reviewRecord(buildControlsStatsVb);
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
			modelAndView = new ModelAndView("BuildControlsStats");
			ArrayList arrayList = getBuildControlsStatsWb().getPageLoadValues();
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
	public List<BuildControlsStatsVb> genrateLiist(HttpServletRequest request, BuildControlsStatsVb vObjMain){
		List<BuildControlsStatsVb> list = new ArrayList<BuildControlsStatsVb>();
		BuildControlsStatsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new BuildControlsStatsVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setDataSource(vObjMain.getDataSource());
			vObject.setYear(vObjMain.getYear());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("txtBuildModule"+i) != null)
				vObject.setBuildModule(request.getParameter("txtBuildModule"+i));
			
			if(request.getParameter("txtLastBuildDate"+i) != null)
				vObject.setLastBuildDate(request.getParameter("txtLastBuildDate"+i));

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
	public BuildControlsStatsWb getBuildControlsStatsWb() {
		return buildControlsStatsWb;
	}
	public void setBuildControlsStatsWb(BuildControlsStatsWb buildControlsStatsWb) {
		this.buildControlsStatsWb = buildControlsStatsWb;
	}

}
