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
import com.vision.vb.LegalVehicleRatesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.LegalVehicleRatesWb;

public class LegalVehicleRatesController extends MultiActionController{
	private LegalVehicleRatesWb legalVehicleRatesWb;
	
	List<LegalVehicleRatesVb> legalVehicleRatesList = new ArrayList<LegalVehicleRatesVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("LegalVehicleRates");
			LegalVehicleRatesVb legalVehicleRatesVb=new LegalVehicleRatesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehicleRatesVb);
			binder.bind(request);
			legalVehicleRatesList = genrateLiist(request, legalVehicleRatesVb);
			exceptionCode.setOtherInfo(legalVehicleRatesVb);
			ExceptionCode exceptionCode1 = getLegalVehicleRatesWb().insertRecord(exceptionCode, legalVehicleRatesList);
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
			modelAndView = new ModelAndView("LegalVehicleRates");
			LegalVehicleRatesVb legalVehicleRatesVb=new LegalVehicleRatesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehicleRatesVb);
			binder.bind(request);
			legalVehicleRatesList = genrateLiist(request, legalVehicleRatesVb);
			exceptionCode.setOtherInfo(legalVehicleRatesVb);
			ExceptionCode exceptionCode1 = getLegalVehicleRatesWb().modifyRecord(exceptionCode, legalVehicleRatesList);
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
			modelAndView = new ModelAndView("LegalVehicleRates");
			LegalVehicleRatesVb legalVehicleRatesVb=new LegalVehicleRatesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehicleRatesVb);
			binder.bind(request);
			legalVehicleRatesList = genrateLiist(request, legalVehicleRatesVb);
			exceptionCode.setOtherInfo(legalVehicleRatesVb);
			ExceptionCode exceptionCode1 = getLegalVehicleRatesWb().deleteRecord(exceptionCode, legalVehicleRatesList);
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
			
			modelAndView = new ModelAndView("LegalVehicleRates");
			LegalVehicleRatesVb legalVehicleRatesVb=new LegalVehicleRatesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehicleRatesVb);
			binder.bind(request);
			legalVehicleRatesList = genrateLiist(request, legalVehicleRatesVb);
			ExceptionCode exceptionCode = getLegalVehicleRatesWb().bulkReject(legalVehicleRatesList, legalVehicleRatesVb);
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
			modelAndView = new ModelAndView("LegalVehicleRates");
			LegalVehicleRatesVb legalVehicleRatesVb=new LegalVehicleRatesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehicleRatesVb);
			binder.bind(request);
			legalVehicleRatesList = genrateLiist(request, legalVehicleRatesVb);
			ExceptionCode exceptionCode = getLegalVehicleRatesWb().bulkApprove(legalVehicleRatesList, legalVehicleRatesVb);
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
			modelAndView = new ModelAndView("LegalVehicleRatesPop1");
			LegalVehicleRatesVb legalVehicleRatesVb=new LegalVehicleRatesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehicleRatesVb);
			binder.bind(request);
			List<LegalVehicleRatesVb> queryList = getLegalVehicleRatesWb().getQueryPopupResults(legalVehicleRatesVb);
			arrListLocal.add(getLegalVehicleRatesWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));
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
			modelAndView = new ModelAndView("LegalVehicleRates");
			LegalVehicleRatesVb legalVehicleRatesVb=new LegalVehicleRatesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehicleRatesVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				legalVehicleRatesVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					legalVehicleRatesVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				legalVehicleRatesVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getLegalVehicleRatesWb().getQueryResults(legalVehicleRatesVb);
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
			modelAndView = new ModelAndView("LegalVehicleRates");
			LegalVehicleRatesVb legalVehicleRatesVb=new LegalVehicleRatesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehicleRatesVb);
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
			LegalVehicleRatesVb legalVehicleRatesVb=new LegalVehicleRatesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehicleRatesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getLegalVehicleRatesWb().reviewRecord(legalVehicleRatesVb);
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
			modelAndView = new ModelAndView("LegalVehicleRates");
			ArrayList arrayList = getLegalVehicleRatesWb().getPageLoadValues();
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
	public List<LegalVehicleRatesVb> genrateLiist(HttpServletRequest request, LegalVehicleRatesVb vObjMain){
		List<LegalVehicleRatesVb> list = new ArrayList<LegalVehicleRatesVb>();
		LegalVehicleRatesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new LegalVehicleRatesVb();
			vObject.setLegalVehicle(vObjMain.getLegalVehicle());
			vObject.setDataSource(vObjMain.getDataSource());
			vObject.setYear(vObjMain.getYear());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstLegalVehicleRatesStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstLegalVehicleRatesStatus"+i)))
					vObject.setLvRateStatus(Integer.parseInt(request.getParameter("lstLegalVehicleRatesStatus"+i)));

			if(request.getParameter("lstMonth"+i) != null)
				vObject.setMonth(request.getParameter("lstMonth"+i));
			
			if(request.getParameter("txtRate1"+i) != null){
				vObject.setRate1(request.getParameter("txtRate1"+i));
				vObject.setRate1(vObject.getRate1().replaceAll(",", ""));
			}
			if(request.getParameter("txtRate2"+i) != null){
				vObject.setRate2(request.getParameter("txtRate2"+i));
				vObject.setRate2(vObject.getRate2().replaceAll(",", ""));
			}
			
			if(request.getParameter("txtFxRate"+i) != null){
				vObject.setFxRate(request.getParameter("txtFxRate"+i));
				vObject.setFxRate(vObject.getFxRate().replaceAll(",", ""));
			}
			if(request.getParameter("txtBusinessTaxRate"+i) != null){
				vObject.setBusinessTaxRate(request.getParameter("txtBusinessTaxRate"+i));
				vObject.setBusinessTaxRate(vObject.getBusinessTaxRate().replaceAll(",", ""));
			}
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
	public LegalVehicleRatesWb getLegalVehicleRatesWb() {
		return legalVehicleRatesWb;
	}
	public void setLegalVehicleRatesWb(LegalVehicleRatesWb legalVehicleRatesWb) {
		this.legalVehicleRatesWb = legalVehicleRatesWb;
	}

}
