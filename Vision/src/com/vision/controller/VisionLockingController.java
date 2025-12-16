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
import com.vision.vb.VisionLockingVb;
import com.vision.wb.VisionLockingWb;

public class VisionLockingController extends MultiActionController{
	private VisionLockingWb visionLockingWb;
	
	List<VisionLockingVb> visionLockingList = new ArrayList<VisionLockingVb>();
	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("VisionLocking");
			VisionLockingVb buildControlsVb=new VisionLockingVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsVb);
			binder.bind(request);
			visionLockingList = genrateLiist(request, buildControlsVb);
			exceptionCode.setOtherInfo(buildControlsVb);
			ExceptionCode exceptionCode1 = getVisionLockingWb().modifyRecord(exceptionCode, visionLockingList);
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
			modelAndView = new ModelAndView("VisionLockingPop1");
			VisionLockingVb buildControlsVb=new VisionLockingVb();
			ServletRequestDataBinder binder = createBinder(request, buildControlsVb);
			binder.bind(request);
			List<VisionLockingVb> queryList = getVisionLockingWb().getQueryPopupResults(buildControlsVb);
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
			modelAndView = new ModelAndView("VisionLocking");
			VisionLockingVb buildControlsVb=new VisionLockingVb();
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
			buildControlsVb.setCountry(buildControlsVb.getCountry().toUpperCase());
			buildControlsVb.setBuildModule(buildControlsVb.getBuildModule().toUpperCase());
			buildControlsVb.setTableName(buildControlsVb.getTableName().toUpperCase());
			ExceptionCode exceptionCode = getVisionLockingWb().getQueryResults(buildControlsVb);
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
			modelAndView = new ModelAndView("VisionLocking");
			VisionLockingVb buildControlsVb=new VisionLockingVb();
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
			modelAndView = new ModelAndView("VisionLocking");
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
	public List<VisionLockingVb> genrateLiist(HttpServletRequest request, VisionLockingVb vObjMain){
		List<VisionLockingVb> list = new ArrayList<VisionLockingVb>();
		VisionLockingVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new VisionLockingVb();
			if(request.getParameter("lstLockStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstLockStatus"+i)))
					vObject.setLockStatus(request.getParameter("lstLockStatus"+i));

			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));

			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			
			if(request.getParameter("txtBuildModule"+i) != null)
				vObject.setBuildModule(request.getParameter("txtBuildModule"+i));

			if(request.getParameter("txtServiceName"+i) != null)
				vObject.setServiceName(request.getParameter("txtServiceName"+i));

			if(request.getParameter("txtTableName"+i) != null)
				vObject.setTableName(request.getParameter("txtTableName"+i));
			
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
	public VisionLockingWb getVisionLockingWb() {
		return visionLockingWb;
	}
	public void setVisionLockingWb(VisionLockingWb visionLockingWb) {
		this.visionLockingWb = visionLockingWb;
	}

}
