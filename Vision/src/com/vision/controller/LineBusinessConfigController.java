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
import com.vision.vb.LineBusinessConfigDetVb;
import com.vision.vb.LineBusinessConfigVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.LineBusinessConfigWb;

public class LineBusinessConfigController extends MultiActionController{
	private LineBusinessConfigWb lineBusinessConfigWb;
	//ArrayList<LineBusinessConfigDetVb> leBookOffSetList = new ArrayList<LineBusinessConfigDetVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("LineBusinessConfig");
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
			binder.bind(request);
/*			leBookOffSetList = genrateLiist(request, lineBusinessConfigVb);
			lineBusinessConfigVb.setDetailsList(leBookOffSetList);*/
			exceptionCode = getLineBusinessConfigWb().insertRecord(lineBusinessConfigVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("LineBusinessConfig");
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
			binder.bind(request);
/*			leBookOffSetList = genrateLiist(request, lineBusinessConfigVb);
			lineBusinessConfigVb.setDetailsList(leBookOffSetList);*/
			exceptionCode = getLineBusinessConfigWb().modifyRecord(lineBusinessConfigVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("LineBusinessConfig");
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
			binder.bind(request);
/*			leBookOffSetList = genrateLiist(request, lineBusinessConfigVb);
			lineBusinessConfigVb.setDetailsList(leBookOffSetList);*/
			exceptionCode = getLineBusinessConfigWb().deleteRecord(lineBusinessConfigVb);
/*			if(exceptionCode.getResponse()==null)
				exceptionCode.setResponse(leBookOffSetList);*/	
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("LineBusinessConfig");
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
			binder.bind(request);
/*			leBookOffSetList = genrateLiist(request, lineBusinessConfigVb);
			lineBusinessConfigVb.setDetailsList(leBookOffSetList);*/
			ExceptionCode exceptionCode = getLineBusinessConfigWb().reject(lineBusinessConfigVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("LineBusinessConfig");
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
			binder.bind(request);
/*			leBookOffSetList = genrateLiist(request, lineBusinessConfigVb);
			lineBusinessConfigVb.setDetailsList(leBookOffSetList);*/
			ExceptionCode exceptionCode = getLineBusinessConfigWb().approve(lineBusinessConfigVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("LineBusinessConfigPop1");
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
			binder.bind(request);
			List<LineBusinessConfigVb> queryList = getLineBusinessConfigWb().getQueryPopupResults(lineBusinessConfigVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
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
			modelAndView = new ModelAndView("LineBusinessConfig");
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				lineBusinessConfigVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					lineBusinessConfigVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				lineBusinessConfigVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getLineBusinessConfigWb().getQueryResults(lineBusinessConfigVb);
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
			modelAndView = new ModelAndView("LineBusinessConfig");
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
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
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getLineBusinessConfigWb().reviewRecord(lineBusinessConfigVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	/*public ModelAndView reviewChild(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			LineBusinessConfigDetVb offsetVb=new LineBusinessConfigDetVb();
			ServletRequestDataBinder binder = createBinder(request, offsetVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getLineBusinessConfigWb().reviewRecordChild(offsetVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}*/
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("LineBusinessConfig");
			ArrayList arrayList = getLineBusinessConfigWb().getPageLoadValues();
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
	public ArrayList<LineBusinessConfigDetVb> genrateLiist(HttpServletRequest request, LineBusinessConfigVb vObjMain){
		ArrayList<LineBusinessConfigDetVb> list = new ArrayList<LineBusinessConfigDetVb>();
		LineBusinessConfigDetVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new LineBusinessConfigDetVb();
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setCountry(vObjMain.getCountry());
			vObject.setIncomeLineId(vObjMain.getIncomeLineId());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstLineBusinessDetStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstLineBusinessDetStatus"+i)))
					vObject.setLineBusinessDetStatus(Integer.parseInt(request.getParameter("lstLineBusinessDetStatus"+i)));

			if(request.getParameter("txtFeesId"+i) != null)
				vObject.setFeesId(request.getParameter("txtFeesId"+i));
			
			if(request.getParameter("txtFeesIdDesc"+i) != null)
				vObject.setFeesIdDesc(request.getParameter("txtFeesIdDesc"+i));
			
			if(request.getParameter("txtFeesCalculationBasis"+i) != null)
				vObject.setFeesCalculationBasis(request.getParameter("txtFeesCalculationBasis"+i));
			
			if(request.getParameter("txtFeesCalculationTyp"+i) != null)
				vObject.setFeesCalculationTyp(request.getParameter("txtFeesCalculationTyp"+i));
			
			if(request.getParameter("txtFeesFlatAmount"+i) != null)
				vObject.setFeesFlatAmount(request.getParameter("txtFeesFlatAmount"+i));
			
			if(request.getParameter("txtFeesTax"+i) != null)
				vObject.setFeesTax(request.getParameter("txtFeesTax"+i));
			
			if(request.getParameter("txtFeesUnitCharge"+i) != null)
				vObject.setFeesUnitCharge(request.getParameter("txtFeesUnitCharge"+i));
			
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
	public LineBusinessConfigWb getLineBusinessConfigWb() {
		return lineBusinessConfigWb;
	}
	public void setLineBusinessConfigWb(LineBusinessConfigWb lineBusinessConfigWb) {
		this.lineBusinessConfigWb = lineBusinessConfigWb;
	}
	public List<LineBusinessConfigVb> genrateLiist(HttpServletRequest request){
		List<LineBusinessConfigVb> list = new ArrayList<LineBusinessConfigVb>();
		LineBusinessConfigVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new LineBusinessConfigVb();
			if(request.getParameter("txtIncomeLineId"+i) != null)
				vObject.setIncomeLineId(request.getParameter("txtIncomeLineId"+i));
				if(request.getParameter("txtCountry"+i) != null)
					vObject.setCountry(request.getParameter("txtCountry"+i));
				if(request.getParameter("txtLeBook"+i) != null)
					vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("htxtRecordIndicator"+i) != null)
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("htxtRecordIndicator"+i)));
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			list.add(vObject);
		}
		return list;
	}
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<LineBusinessConfigVb> list = null;
		try{
			modelAndView = new ModelAndView("LineBusinessConfigPop1");
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLineBusinessConfigWb().bulkReject(genrateLiist(request), lineBusinessConfigVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<LineBusinessConfigVb> list = null;
		try{
			modelAndView = new ModelAndView("LineBusinessConfigPop1");
			LineBusinessConfigVb lineBusinessConfigVb=new LineBusinessConfigVb();
			ServletRequestDataBinder binder = createBinder(request, lineBusinessConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLineBusinessConfigWb().bulkApprove(genrateLiist(request), lineBusinessConfigVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
}