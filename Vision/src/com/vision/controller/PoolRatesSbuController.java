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
import com.vision.vb.PoolRatesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.PoolRatesSbuWb;
import com.vision.wb.PoolRatesWb;

public class PoolRatesSbuController extends MultiActionController{
	private PoolRatesSbuWb poolRatesSbuWb;
	List<PoolRatesVb> poolRatesList = new ArrayList<PoolRatesVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("PoolRatesSbu");
			PoolRatesVb mrlToleranceVb=new PoolRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			poolRatesList = genrateList(request, mrlToleranceVb);
			exceptionCode.setOtherInfo(mrlToleranceVb);
			ExceptionCode exceptionCode1 = getPoolRatesSbuWb().insertRecord(exceptionCode, poolRatesList);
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
		try{
			modelAndView = new ModelAndView("PoolRatesSbu");
			PoolRatesVb mrlToleranceVb=new PoolRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			poolRatesList = genrateList(request, mrlToleranceVb);
			exceptionCode.setOtherInfo(mrlToleranceVb);
			ExceptionCode exceptionCode1 = getPoolRatesSbuWb().modifyRecord(exceptionCode, poolRatesList);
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
		try{
			modelAndView = new ModelAndView("PoolRatesSbu");
			PoolRatesVb mrlToleranceVb=new PoolRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			poolRatesList = genrateList(request, mrlToleranceVb);
			exceptionCode.setOtherInfo(mrlToleranceVb);
			ExceptionCode exceptionCode1 = getPoolRatesSbuWb().deleteRecord(exceptionCode, poolRatesList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("PoolRatesSbu");
			PoolRatesVb mrlToleranceVb=new PoolRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			poolRatesList = genrateList(request, mrlToleranceVb);
			ExceptionCode exceptionCode = getPoolRatesSbuWb().bulkReject(poolRatesList, mrlToleranceVb);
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
			modelAndView = new ModelAndView("PoolRatesSbu");
			PoolRatesVb mrlToleranceVb=new PoolRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			poolRatesList = genrateList(request, mrlToleranceVb);
			ExceptionCode exceptionCode = getPoolRatesSbuWb().bulkApprove(poolRatesList, mrlToleranceVb);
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
			modelAndView = new ModelAndView("PoolRatesSbuPop1");
			PoolRatesVb mrlToleranceVb=new PoolRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			List<PoolRatesVb> queryList = getPoolRatesSbuWb().getQueryPopupResults(mrlToleranceVb);
			arrListLocal.add(getPoolRatesSbuWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));
			arrListLocal.add(getPoolRatesSbuWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3));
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
			modelAndView = new ModelAndView("PoolRatesSbu");
			PoolRatesVb mrlToleranceVb=new PoolRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				mrlToleranceVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					mrlToleranceVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				mrlToleranceVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getPoolRatesSbuWb().getQueryResults(mrlToleranceVb);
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
			modelAndView = new ModelAndView("PoolRatesSbu");
			PoolRatesVb mrlToleranceVb=new PoolRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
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
			PoolRatesVb mrlToleranceVb=new PoolRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getPoolRatesSbuWb().reviewRecord(mrlToleranceVb);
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
			modelAndView = new ModelAndView("PoolRatesSbu");
			ArrayList arrayList = getPoolRatesSbuWb().getPageLoadValues();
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
	public List<PoolRatesVb> genrateList(HttpServletRequest request, PoolRatesVb vObjMain){
		List<PoolRatesVb> list = new ArrayList<PoolRatesVb>();
		PoolRatesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new PoolRatesVb();
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setCountry(vObjMain.getCountry());
			vObject.setPoolCode(vObjMain.getPoolCode());
			vObject.setVisionSbu(vObjMain.getVisionSbu());
			vObject.setDataSource(vObjMain.getDataSource());
			vObject.setYear(vObjMain.getYear());
			vObject.setMonth(vObjMain.getMonth());
			vObject.setInterestRateStart(vObjMain.getInterestRateStart());
			vObject.setInterestRateEnd(vObjMain.getInterestRateEnd());
			vObject.setAvgStart(vObjMain.getAvgStart());
			vObject.setAvgEnd(vObjMain.getAvgEnd());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstPoolRatesStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstPoolRatesStatus"+i)))
					vObject.setPoolRateStatus(Integer.parseInt(request.getParameter("lstPoolRatesStatus"+i)));

			if(request.getParameter("txtDebitPoolRate"+i) != null)
				vObject.setDebitPoolRate(request.getParameter("txtDebitPoolRate"+i));
			
			if(request.getParameter("txtCreditPoolRate"+i) != null)
				vObject.setCreditPoolRate(request.getParameter("txtCreditPoolRate"+i));			
			
			if(request.getParameter("txtCurrency"+i) != null)
				vObject.setCurrency(request.getParameter("txtCurrency"+i));
			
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
	public PoolRatesSbuWb getPoolRatesSbuWb() {
		return poolRatesSbuWb;
	}
	public void setPoolRatesSbuWb(PoolRatesSbuWb poolRatesSbuWb) {
		this.poolRatesSbuWb = poolRatesSbuWb;
	}

}
