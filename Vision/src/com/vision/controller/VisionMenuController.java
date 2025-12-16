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
import com.vision.vb.MenuVb;
import com.vision.vb.ProfileData;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.MenuWb;


public class VisionMenuController extends MultiActionController {
	private MenuWb menuWb;
	public MenuWb getMenuWb() {
		return menuWb;
	}
	public void setMenuWb(MenuWb menuWb) {
		this.menuWb = menuWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<MenuVb> menuDataList = new ArrayList<MenuVb>();
		try{
			modelAndView = new ModelAndView("VisionMenu");
			MenuVb menuVb=new MenuVb();
			ServletRequestDataBinder binder = createBinder(request, menuVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, menuVb);
			exceptionCode.setOtherInfo(menuVb);
			ExceptionCode exceptionCode1 = getMenuWb().insertRecord(exceptionCode, menuDataList);
			exceptionCode1.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<MenuVb> menuDataList = new ArrayList<MenuVb>();
		try{
			modelAndView = new ModelAndView("VisionMenu");
			MenuVb menuVb=new MenuVb();
			ServletRequestDataBinder binder = createBinder(request, menuVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, menuVb);
			exceptionCode.setOtherInfo(menuVb);
			ExceptionCode exceptionCode1 = getMenuWb().modifyRecord(exceptionCode, menuDataList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<MenuVb> menuDataList = new ArrayList<MenuVb>();
		try{
			modelAndView = new ModelAndView("VisionMenu");
			MenuVb menuVb=new MenuVb();
			ServletRequestDataBinder binder = createBinder(request, menuVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, menuVb);
			exceptionCode.setOtherInfo(menuVb);
			ExceptionCode exceptionCode1 = getMenuWb().deleteRecord(exceptionCode, menuDataList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<MenuVb> menuDataList = new ArrayList<MenuVb>();
		try{
			
			modelAndView = new ModelAndView("VisionMenu");
			MenuVb menuVb=new MenuVb();
			ServletRequestDataBinder binder = createBinder(request, menuVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, menuVb);
			ExceptionCode exceptionCode = getMenuWb().bulkReject(menuDataList, menuVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<MenuVb> menuDataList = new ArrayList<MenuVb>();
		try{
			modelAndView = new ModelAndView("VisionMenu");
			MenuVb menuVb=new MenuVb();
			ServletRequestDataBinder binder = createBinder(request, menuVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, menuVb);
			ExceptionCode exceptionCode = getMenuWb().bulkApprove(menuDataList, menuVb);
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
			modelAndView = new ModelAndView("VisionMenuPop1");
			MenuVb menuVb=new MenuVb();
			ServletRequestDataBinder binder = createBinder(request, menuVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",menuVb);
			List<MenuVb> queryList = getMenuWb().getQueryPopupResults(menuVb);
			arrListLocal.add(getMenuWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(176));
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
			modelAndView = new ModelAndView("VisionMenu");
			MenuVb menuVb=new MenuVb();
			ServletRequestDataBinder binder = createBinder(request, menuVb);
			binder.bind(request);
			/*if(request.getSession().getAttribute("vObjQueryCriteria") != null){
				MenuVb tempVb = (MenuVb) request.getSession().getAttribute("vObjQueryCriteria");
				menuVb.setSeparator(tempVb.getSeparator());
				menuVb.setMenuSequence(tempVb.getMenuSequence());
				menuVb.setParentSequence(tempVb.getParentSequence());
				menuVb.setMenuName(tempVb.getMenuName());
				menuVb.setMenuProgram(tempVb.getMenuProgram());
				menuVb.setMenuStatus(tempVb.getMenuStatus());
				menuVb.setRecordIndicator(tempVb.getRecordIndicator());
				menuVb.setTotalRows(0);
			}*/
			ExceptionCode exceptionCode = getMenuWb().getQueryResults(menuVb);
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
			modelAndView = new ModelAndView("VisionMenu");
			MenuVb menuVb=new MenuVb();
			ServletRequestDataBinder binder = createBinder(request, menuVb);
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
			MenuVb menuVb=new MenuVb();
			ServletRequestDataBinder binder = createBinder(request, menuVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMenuWb().reviewRecord(menuVb);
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
			modelAndView = new ModelAndView("VisionMenu");
			ArrayList arrayList = getMenuWb().getPageLoadValues();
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
	public List<MenuVb> genrateLiist(HttpServletRequest request, MenuVb vObjMain){
		List<MenuVb> list = new ArrayList<MenuVb>();
		MenuVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new MenuVb();
			vObject.setMenuGroup(vObjMain.getMenuGroup());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstMenuStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMenuStatus"+i)))
					vObject.setMenuStatus(Integer.parseInt(request.getParameter("lstMenuStatus"+i)));

			if(request.getParameter("txtMenuSequence"+i) != null && request.getParameter("txtMenuSequence"+i)!="")
				vObject.setMenuSequence(Integer.parseInt(request.getParameter("txtMenuSequence"+i)));
			
			if(request.getParameter("txtParentSequence"+i) != null && request.getParameter("txtParentSequence"+i) != "")
				vObject.setParentSequence(Integer.parseInt(request.getParameter("txtParentSequence"+i)));
			
			if(request.getParameter("txtMenuName"+i) != null)
				vObject.setMenuName(request.getParameter("txtMenuName"+i));
			
			if(request.getParameter("txtMenuProgram"+i) != null)
				vObject.setMenuProgram(request.getParameter("txtMenuProgram"+i));
			
			if(request.getParameter("lstSeparator"+i) != null)
				vObject.setSeparator(request.getParameter("lstSeparator"+i));
			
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
}
