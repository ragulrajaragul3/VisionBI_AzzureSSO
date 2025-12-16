
package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.DataAcqProcessContDao;
import com.vision.exception.ExceptionCode;
import com.vision.vb.DataAcqProcessContVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.DataAcqProcessContWb;


public class DataAcqProcessContController extends MultiActionController {
	private DataAcqProcessContWb dataAcqProcessContWb; 
	private DataAcqProcessContDao dataAcqProcessContDao;
	public DataAcqProcessContDao getDataAcqProcessContDao() {
		return dataAcqProcessContDao;
	}
	public void setDataAcqProcessContDao(DataAcqProcessContDao dataAcqProcessContDao) {
		this.dataAcqProcessContDao = dataAcqProcessContDao;
	}
	public DataAcqProcessContWb getDataAcqProcessContWb() {
		return dataAcqProcessContWb;
	}
	public void setDataAcqProcessContWb(DataAcqProcessContWb dataAcqProcessContWb) {
		this.dataAcqProcessContWb = dataAcqProcessContWb;
	}
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqProcessCont");
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcqProcessContWb().insertRecord(dataAcqProcessContVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqProcessCont");
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcqProcessContWb().modifyRecord(dataAcqProcessContVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqProcessCont");
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcqProcessContWb().deleteRecord(dataAcqProcessContVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqProcessCont");
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
			 binder.bind(request);
			ExceptionCode exceptionCode = getDataAcqProcessContWb().reject(dataAcqProcessContVb);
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
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqProcessCont");
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcqProcessContWb().approve(dataAcqProcessContVb);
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
			  String dateBusinessDate="";
			modelAndView = new ModelAndView("DataAcqProcessContPop1");
			ArrayList arrayList = getDataAcqProcessContWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
				binder.bind(request);
			List<DataAcqProcessContVb> queryList = getDataAcqProcessContWb().getQueryPopupResults(dataAcqProcessContVb);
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
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqProcessCont");
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
			binder.bind(request);
			if(dataAcqProcessContVb.getBusinessdate() == null || dataAcqProcessContVb.getBusinessdate() ==""){
				 session.setAttribute("dateFmtADF_DDMONYYYY", getDataAcqProcessContDao().getAdfBusinessDate(dataAcqProcessContVb.getCountry(),dataAcqProcessContVb.getLebook()));
				 String dateBusinessDate = (String)session.getAttribute("dateFmtADF_DDMONYYYY");
			     dataAcqProcessContVb.setBusinessdate(dateBusinessDate);
			   }
			ExceptionCode exceptionCode = getDataAcqProcessContWb().getQueryResults(dataAcqProcessContVb);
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
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ReviewPop");
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getDataAcqProcessContWb().reviewRecord(dataAcqProcessContVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<DataAcqProcessContVb> list = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqProcessContPop1");
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcqProcessContWb().bulkReject(genrateLiist(request), dataAcqProcessContVb);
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
		List<DataAcqProcessContVb> list = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqProcessContPop1");
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
	       	binder.bind(request);
			ExceptionCode exceptionCode = getDataAcqProcessContWb().bulkApprove(genrateLiist(request), dataAcqProcessContVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<DataAcqProcessContVb> genrateLiist(HttpServletRequest request){
		List<DataAcqProcessContVb> list = new ArrayList<DataAcqProcessContVb>();
		DataAcqProcessContVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new DataAcqProcessContVb();
			if(request.getParameter("txtTemplatename"+i) != null)
			vObject.setTemplatename(request.getParameter("txtTemplatename"+i));
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLebook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("txtBusinessDate"+i) != null)
				vObject.setBusinessdate(request.getParameter("txtBusinessDate"+i));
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
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqProcessCont");
			ArrayList arrayList = getDataAcqProcessContWb().getPageLoadValues();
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqProcessCont");
			DataAcqProcessContVb dataAcqProcessContVb=new DataAcqProcessContVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqProcessContVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	
}
