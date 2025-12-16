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
import com.vision.vb.BuildControlsDataVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.BuildControlsDataWb;

public class BuildControlsDataController extends MultiActionController{
	
	private BuildControlsDataWb buildControlsDataWb;
	
	List<BuildControlsDataVb> currencyRatesMonthlyList = new ArrayList<BuildControlsDataVb>();
	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("BuildControlsData");
			BuildControlsDataVb buildControlsDataVb=new BuildControlsDataVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsDataVb);
			binder.bind(request);
			currencyRatesMonthlyList = genrateLiist(request, buildControlsDataVb);
			exceptionCode.setOtherInfo(buildControlsDataVb);
			ExceptionCode exceptionCode1 = getBuildControlsDataWb().modifyRecord(exceptionCode, currencyRatesMonthlyList);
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
			
			modelAndView = new ModelAndView("BuildControlsData");
			BuildControlsDataVb buildControlsDataVb=new BuildControlsDataVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsDataVb);
			binder.bind(request);
			currencyRatesMonthlyList = genrateLiist(request, buildControlsDataVb);
			ExceptionCode exceptionCode = getBuildControlsDataWb().bulkReject(currencyRatesMonthlyList, buildControlsDataVb);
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
			modelAndView = new ModelAndView("BuildControlsData");
			BuildControlsDataVb buildControlsDataVb=new BuildControlsDataVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsDataVb);
			binder.bind(request);
			currencyRatesMonthlyList = genrateLiist(request, buildControlsDataVb);
			ExceptionCode exceptionCode = getBuildControlsDataWb().bulkApprove(currencyRatesMonthlyList, buildControlsDataVb);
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
			modelAndView = new ModelAndView("BuildControlsDataPop1");
			BuildControlsDataVb buildControlsDataVb=new BuildControlsDataVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsDataVb);
			binder.bind(request);
			List<BuildControlsDataVb> queryList = getBuildControlsDataWb().getQueryPopupResults(buildControlsDataVb);
			arrListLocal.add(getBuildControlsDataWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));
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
			modelAndView = new ModelAndView("BuildControlsData");
			BuildControlsDataVb buildControlsDataVb=new BuildControlsDataVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsDataVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				buildControlsDataVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					buildControlsDataVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				buildControlsDataVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getBuildControlsDataWb().getQueryResults(buildControlsDataVb);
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
			modelAndView = new ModelAndView("BuildControlsData");
			BuildControlsDataVb buildControlsDataVb=new BuildControlsDataVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsDataVb);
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
			BuildControlsDataVb buildControlsDataVb=new BuildControlsDataVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsDataVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getBuildControlsDataWb().reviewRecord(buildControlsDataVb);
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
			modelAndView = new ModelAndView("BuildControlsData");
			ArrayList arrayList = getBuildControlsDataWb().getPageLoadValues();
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
	public List<BuildControlsDataVb> genrateLiist(HttpServletRequest request, BuildControlsDataVb vObjMain){
		List<BuildControlsDataVb> list = new ArrayList<BuildControlsDataVb>();
		BuildControlsDataVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new BuildControlsDataVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setDataSource(vObjMain.getDataSource());
			vObject.setYear(vObjMain.getYear());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("txtBuild"+i) != null)
				vObject.setBuild(request.getParameter("txtBuild"+i));
			
			if(request.getParameter("txtBuildNumber"+i) != null)
				vObject.setBuildNumber(request.getParameter("txtBuildNumber"+i));
			
			if(request.getParameter("txtLastBuildDate"+i) != null)
				vObject.setLastBuildDate(request.getParameter("txtLastBuildDate"+i));

			if(request.getParameter("lstRunIt"+i) != null)
				vObject.setRunIt(request.getParameter("lstRunIt"+i));			
			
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
	public BuildControlsDataWb getBuildControlsDataWb() {
		return buildControlsDataWb;
	}
	public void setBuildControlsDataWb(BuildControlsDataWb buildControlsDataWb) {
		this.buildControlsDataWb = buildControlsDataWb;
	}

}
