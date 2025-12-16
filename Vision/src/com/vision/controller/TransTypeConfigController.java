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
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TransTypeConfigVb;
import com.vision.wb.TransTypeConfigWb;

public class TransTypeConfigController extends MultiActionController{
	private TransTypeConfigWb transTypeConfigWb;
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<TransTypeConfigVb> transTypeConfigList = new ArrayList<TransTypeConfigVb>();
		try{
			modelAndView = new ModelAndView("TransTypeConfig");
			TransTypeConfigVb transTypeConfigVb=new TransTypeConfigVb();
			ServletRequestDataBinder binder = createBinder(request, transTypeConfigVb);
			binder.bind(request);
			transTypeConfigList = genrateLiist(request, transTypeConfigVb);
			exceptionCode.setOtherInfo(transTypeConfigVb);
			ExceptionCode exceptionCode1 = getTransTypeConfigWb().insertRecord(exceptionCode, transTypeConfigList);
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
		List<TransTypeConfigVb> transTypeConfigList = new ArrayList<TransTypeConfigVb>();
		try{
			modelAndView = new ModelAndView("TransTypeConfig");
			TransTypeConfigVb transTypeConfigVb=new TransTypeConfigVb();
			ServletRequestDataBinder binder = createBinder(request, transTypeConfigVb);
			binder.bind(request);
			transTypeConfigList = genrateLiist(request, transTypeConfigVb);
			exceptionCode.setOtherInfo(transTypeConfigVb);
			ExceptionCode exceptionCode1 = getTransTypeConfigWb().modifyRecord(exceptionCode, transTypeConfigList);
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
		List<TransTypeConfigVb> transTypeConfigList = new ArrayList<TransTypeConfigVb>();
		try{
			modelAndView = new ModelAndView("TransTypeConfig");
			TransTypeConfigVb transTypeConfigVb=new TransTypeConfigVb();
			ServletRequestDataBinder binder = createBinder(request, transTypeConfigVb);
			binder.bind(request);
			transTypeConfigList = genrateLiist(request, transTypeConfigVb);
			exceptionCode.setOtherInfo(transTypeConfigVb);
			ExceptionCode exceptionCode1 = getTransTypeConfigWb().deleteRecord(exceptionCode, transTypeConfigList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<TransTypeConfigVb> transTypeConfigList = new ArrayList<TransTypeConfigVb>();
		try{
			
			modelAndView = new ModelAndView("TransTypeConfig");
			TransTypeConfigVb transTypeConfigVb=new TransTypeConfigVb();
			ServletRequestDataBinder binder = createBinder(request, transTypeConfigVb);
			binder.bind(request);
			transTypeConfigList = genrateLiist(request, transTypeConfigVb);
			ExceptionCode exceptionCode = getTransTypeConfigWb().bulkReject(transTypeConfigList, transTypeConfigVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<TransTypeConfigVb> transTypeConfigList = new ArrayList<TransTypeConfigVb>();
		try{
			modelAndView = new ModelAndView("TransTypeConfig");
			TransTypeConfigVb transTypeConfigVb=new TransTypeConfigVb();
			ServletRequestDataBinder binder = createBinder(request, transTypeConfigVb);
			binder.bind(request);
			transTypeConfigList = genrateLiist(request, transTypeConfigVb);
			ExceptionCode exceptionCode = getTransTypeConfigWb().bulkApprove(transTypeConfigList, transTypeConfigVb);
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
			modelAndView = new ModelAndView("TransTypeConfigPop1");
			TransTypeConfigVb transTypeConfigVb=new TransTypeConfigVb();
			ServletRequestDataBinder binder = createBinder(request, transTypeConfigVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",transTypeConfigVb);
			List<TransTypeConfigVb> queryList = getTransTypeConfigWb().getQueryPopupResults(transTypeConfigVb);
			arrListLocal.add(getTransTypeConfigWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(9));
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
			modelAndView = new ModelAndView("TransTypeConfig");
			TransTypeConfigVb transTypeConfigVb=new TransTypeConfigVb();
			ServletRequestDataBinder binder = createBinder(request, transTypeConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransTypeConfigWb().getQueryResults(transTypeConfigVb);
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
			modelAndView = new ModelAndView("TransTypeConfig");
			TransTypeConfigVb transTypeConfigVb=new TransTypeConfigVb();
			ServletRequestDataBinder binder = createBinder(request, transTypeConfigVb);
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
			String local = (String)request.getSession().getAttribute("locale");
			TransTypeConfigVb transTypeConfigVb=new TransTypeConfigVb();
			ServletRequestDataBinder binder = createBinder(request, transTypeConfigVb);
			binder.bind(request);
			transTypeConfigVb.setLocale(local);
			List<ReviewResultVb> reviewList = getTransTypeConfigWb().reviewRecord(transTypeConfigVb);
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
			modelAndView = new ModelAndView("TransTypeConfig");
			ArrayList arrayList = getTransTypeConfigWb().getPageLoadValues();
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
	public List<TransTypeConfigVb> genrateLiist(HttpServletRequest request, TransTypeConfigVb vObjMain){
		List<TransTypeConfigVb> list = new ArrayList<TransTypeConfigVb>();
		TransTypeConfigVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new TransTypeConfigVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setProductAttributeLevel(vObjMain.getProductAttributeLevel());
			vObject.setProductCode(vObjMain.getProductCode());
			vObject.setTransactionTypeCode(vObjMain.getTransactionTypeCode());
			vObject.setTransactionTypeDescription(vObjMain.getTransactionTypeDescription());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
			

			if(request.getParameter("lstTransTypeConfigStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstTransTypeConfigStatus"+i)))
					vObject.setTransTypeConfigStatus(Integer.parseInt(request.getParameter("lstTransTypeConfigStatus"+i)));
			
			if(request.getParameter("txtChargeId"+i) != null)
				vObject.setChargeId(request.getParameter("txtChargeId"+i));
			
			if(request.getParameter("lstTransactionChannel"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstTransactionChannel"+i)))
					vObject.setTransactionChannel(request.getParameter("lstTransactionChannel"+i));			

			if(request.getParameter("lstSourceId"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstSourceId"+i)))
					vObject.setSourceId(request.getParameter("lstSourceId"+i));

			
			if(request.getParameter("txtTransactionCode"+i) != null)
				vObject.setTransactionCode(request.getParameter("txtTransactionCode"+i).trim());			
			
			if(request.getParameter("txtIncomeCode"+i) != null)
				vObject.setIncomeCode(request.getParameter("txtIncomeCode"+i));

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
	public TransTypeConfigWb getTransTypeConfigWb() {
		return transTypeConfigWb;
	}
	public void setTransTypeConfigWb(TransTypeConfigWb transTypeConfigWb) {
		this.transTypeConfigWb = transTypeConfigWb;
	}
	
}
