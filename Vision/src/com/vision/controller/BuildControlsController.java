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
import com.vision.vb.ReviewResultVb;
import com.vision.wb.BuildControlsWb;

public class BuildControlsController extends MultiActionController{
	private BuildControlsWb buildControlsWb;
	
	List<BuildControlsVb> buildControlsList = new ArrayList<BuildControlsVb>();
	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("BuildControls");
			BuildControlsVb buildControlsVb=new BuildControlsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsVb);
			binder.bind(request);
			buildControlsList = genrateLiist(request, buildControlsVb);
			exceptionCode.setOtherInfo(buildControlsVb);
			ExceptionCode exceptionCode1 = getBuildControlsWb().modifyRecord(exceptionCode, buildControlsList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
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
			modelAndView = new ModelAndView("BuildControlsPop1");
			BuildControlsVb buildControlsVb=new BuildControlsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsVb);
			binder.bind(request);
			List<BuildControlsVb> queryList = getBuildControlsWb().getQueryPopupResults(buildControlsVb);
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
			modelAndView = new ModelAndView("BuildControls");
			BuildControlsVb buildControlsVb=new BuildControlsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				buildControlsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					buildControlsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				buildControlsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getBuildControlsWb().getQueryResults(buildControlsVb);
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
			modelAndView = new ModelAndView("BuildControls");
			BuildControlsVb buildControlsVb=new BuildControlsVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BuildControls");
			ArrayList arrayList = getBuildControlsWb().getPageLoadValues();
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
	public List<BuildControlsVb> genrateLiist(HttpServletRequest request, BuildControlsVb vObjMain){
		List<BuildControlsVb> list = new ArrayList<BuildControlsVb>();
		BuildControlsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new BuildControlsVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			if(request.getParameter("lstBuildControlStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstBuildControlStatus"+i)))
					vObject.setBuildControlsStatus(request.getParameter("lstBuildControlStatus"+i));

			if(request.getParameter("txtBuild"+i) != null)
				vObject.setBuild(request.getParameter("txtBuild"+i));
			
			if(request.getParameter("txtBuildModule"+i) != null)
				vObject.setBuildModule(request.getParameter("txtBuildModule"+i));

			if(request.getParameter("txtSubBuildNumber"+i) != null)
				vObject.setSubBuildNumber(request.getParameter("txtSubBuildNumber"+i));

			if(request.getParameter("txtBuildSequence"+i) != null)
				vObject.setBcSequence(request.getParameter("txtBuildSequence"+i));
			
			if(request.getParameter("lstRunIt"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRunIt"+i)))
					vObject.setRunIt(request.getParameter("lstRunIt"+i));
			
			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					vObject.setNewRecord(true);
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
	public BuildControlsWb getBuildControlsWb() {
		return buildControlsWb;
	}
	public void setBuildControlsWb(BuildControlsWb buildControlsWb) {
		this.buildControlsWb = buildControlsWb;
	}

}
