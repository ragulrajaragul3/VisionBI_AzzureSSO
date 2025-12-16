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
import com.vision.util.ValidationUtil;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.VisionBusinessDayVb;
import com.vision.wb.VisionBusinessDayWb;

public class VisionBusinessDayController extends MultiActionController{
	private VisionBusinessDayWb visionBusinessDayWb;
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<VisionBusinessDayVb> visionBusinessDayList = new ArrayList<VisionBusinessDayVb>();
		try{
			modelAndView = new ModelAndView("VisionBusinessDay");
			VisionBusinessDayVb visionBusinessDayVb=new VisionBusinessDayVb();
			ServletRequestDataBinder binder = createBinder(request, visionBusinessDayVb);
			binder.bind(request);
			visionBusinessDayList = genrateLiist(request, visionBusinessDayVb);
			exceptionCode.setOtherInfo(visionBusinessDayVb);
			ExceptionCode exceptionCode1 = getVisionBusinessDayWb().insertRecord(exceptionCode, visionBusinessDayList);
			exceptionCode1.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<VisionBusinessDayVb> visionBusinessDayList = new ArrayList<VisionBusinessDayVb>();
		try{
			modelAndView = new ModelAndView("VisionBusinessDay");
			VisionBusinessDayVb visionBusinessDayVb=new VisionBusinessDayVb();
			ServletRequestDataBinder binder = createBinder(request, visionBusinessDayVb);
			binder.bind(request);
			visionBusinessDayList = genrateLiist(request, visionBusinessDayVb);
			exceptionCode.setOtherInfo(visionBusinessDayVb);
			ExceptionCode exceptionCode1 = getVisionBusinessDayWb().modifyRecord(exceptionCode, visionBusinessDayList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<VisionBusinessDayVb> visionBusinessDayList = new ArrayList<VisionBusinessDayVb>();
		try{
			modelAndView = new ModelAndView("VisionBusinessDay");
			VisionBusinessDayVb visionBusinessDayVb=new VisionBusinessDayVb();
			ServletRequestDataBinder binder = createBinder(request, visionBusinessDayVb);
			binder.bind(request);
			visionBusinessDayList = genrateLiist(request, visionBusinessDayVb);
			exceptionCode.setOtherInfo(visionBusinessDayVb);
			ExceptionCode exceptionCode1 = getVisionBusinessDayWb().deleteRecord(exceptionCode, visionBusinessDayList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<VisionBusinessDayVb> visionBusinessDayList = new ArrayList<VisionBusinessDayVb>();
		try{
			
			modelAndView = new ModelAndView("VisionBusinessDay");
			VisionBusinessDayVb visionBusinessDayVb=new VisionBusinessDayVb();
			ServletRequestDataBinder binder = createBinder(request, visionBusinessDayVb);
			binder.bind(request);
			visionBusinessDayList = genrateLiist(request, visionBusinessDayVb);
			ExceptionCode exceptionCode = getVisionBusinessDayWb().bulkReject(visionBusinessDayList, visionBusinessDayVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<VisionBusinessDayVb> visionBusinessDayList = new ArrayList<VisionBusinessDayVb>();
		try{
			modelAndView = new ModelAndView("VisionBusinessDay");
			VisionBusinessDayVb visionBusinessDayVb=new VisionBusinessDayVb();
			ServletRequestDataBinder binder = createBinder(request, visionBusinessDayVb);
			binder.bind(request);
			visionBusinessDayList = genrateLiist(request, visionBusinessDayVb);
			ExceptionCode exceptionCode = getVisionBusinessDayWb().bulkApprove(visionBusinessDayList, visionBusinessDayVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionBusinessDayPop1");
			VisionBusinessDayVb visionBusinessDayVb=new VisionBusinessDayVb();
			ServletRequestDataBinder binder = createBinder(request, visionBusinessDayVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",visionBusinessDayVb);
			List<VisionBusinessDayVb> queryList = getVisionBusinessDayWb().getQueryPopupResults(visionBusinessDayVb);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("VisionBusinessDay");
			VisionBusinessDayVb visionBusinessDayVb=new VisionBusinessDayVb();
			ServletRequestDataBinder binder = createBinder(request, visionBusinessDayVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionBusinessDayWb().getQueryResults(visionBusinessDayVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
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
			modelAndView = new ModelAndView("VisionBusinessDay");
			VisionBusinessDayVb visionBusinessDayVb=new VisionBusinessDayVb();
			ServletRequestDataBinder binder = createBinder(request, visionBusinessDayVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}	
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			String local = (String)request.getSession().getAttribute("locale");
			VisionBusinessDayVb visionBusinessDayVb=new VisionBusinessDayVb();
			ServletRequestDataBinder binder = createBinder(request, visionBusinessDayVb);
			binder.bind(request);
			visionBusinessDayVb.setLocale(local);
			List<ReviewResultVb> reviewList = getVisionBusinessDayWb().reviewRecord(visionBusinessDayVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionBusinessDay");
			ArrayList arrayList = getVisionBusinessDayWb().getPageLoadValues();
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
	public List<VisionBusinessDayVb> genrateLiist(HttpServletRequest request, VisionBusinessDayVb vObjMain){
		List<VisionBusinessDayVb> list = new ArrayList<VisionBusinessDayVb>();
		VisionBusinessDayVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new VisionBusinessDayVb();
			
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			 
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i).trim());			
			
			if(request.getParameter("txtBusinessDate"+i) != null)
				vObject.setBusinessDate(request.getParameter("txtBusinessDate"+i));
			
			if(request.getParameter("txtYearMonth"+i) != null)
				vObject.setBusinessYearMonth(request.getParameter("txtYearMonth"+i));			
			
			if(ValidationUtil.isValid(request.getParameter("txtBusinessWeeklyDate"+i)))
				vObject.setBusinessWeeklyDate(request.getParameter("txtBusinessWeeklyDate"+i));
			
			if(ValidationUtil.isValid(request.getParameter("txtBusinessQtrYearMonth"+i)))
				vObject.setBusinessQtrYearMonth(request.getParameter("txtBusinessQtrYearMonth"+i));			
			
			if(ValidationUtil.isValid(request.getParameter("txtBusinessHyrYearMonth"+i)))
				vObject.setBusinessHyrYearMonth(request.getParameter("txtBusinessHyrYearMonth"+i));
			
			if(ValidationUtil.isValid(request.getParameter("txtBusinessYear"+i)))
				vObject.setBusinessYear(request.getParameter("txtBusinessYear"+i));
			
			if(request.getParameter("txtCurrentMonthendDate"+i) != null)
				vObject.setCurrentMonthendDate(request.getParameter("txtCurrentMonthendDate"+i));
			
			if(request.getParameter("txtLastMonthendDate"+i) != null)
				vObject.setLastMonthendDate(request.getParameter("txtLastMonthendDate"+i));
			
			if(request.getParameter("htxtDateCreated"+i) != null && !"".equalsIgnoreCase(request.getParameter("htxtDateCreated"+i)))
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("lstRecordIndicator"+i) != null){
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
		   }
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(request.getParameter("lstvisionBusinessDayStatus"+i) != null){
				if(!"-1".equalsIgnoreCase(request.getParameter("lstDataAcqStatus"+i)))
					vObject.setVisionBusinessDayStatus(Integer.parseInt(request.getParameter("lstvisionBusinessDayStatus"+i)));
			}
			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
			
			if(ValidationUtil.isValid(vObjMain.getBusinessDate()) && vObject.isChecked()){
				vObject.setBusinessDate(vObjMain.getBusinessDate());
			}
			if(ValidationUtil.isValid(vObjMain.getBusinessYearMonth()) && vObject.isChecked()){
				vObject.setBusinessYearMonth(vObjMain.getBusinessYearMonth());
			}
			if(ValidationUtil.isValid(vObjMain.getUpdateBusinessDate()) && "ALL".equalsIgnoreCase(vObjMain.getUpdateBusinessDate())){
				if(ValidationUtil.isValid(vObjMain.getBusinessDate()))
					vObject.setBusinessDate(vObjMain.getBusinessDate());
				vObject.setUpdateBusinessDate(vObjMain.getUpdateBusinessDate());
			}
			list.add(vObject);
		}
		return list;
	}
	public VisionBusinessDayWb getVisionBusinessDayWb() {
		return visionBusinessDayWb;
	}
	public void setVisionBusinessDayWb(VisionBusinessDayWb visionBusinessDayWb) {
		this.visionBusinessDayWb = visionBusinessDayWb;
	}
	
}
