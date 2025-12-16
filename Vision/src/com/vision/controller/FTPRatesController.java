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
import com.vision.vb.FTPRatesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.FTPRatesWb;

public class FTPRatesController extends MultiActionController{
	private FTPRatesWb ftpRatesWb;
	
	public FTPRatesWb getFtpRatesWb() {
		return ftpRatesWb;
	}
	public void setFtpRatesWb(FTPRatesWb ftpRatesWb) {
		this.ftpRatesWb = ftpRatesWb;
	}
	List<FTPRatesVb> ftpRatesList = new ArrayList<FTPRatesVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FTPRates");
			FTPRatesVb mrlToleranceVb=new FTPRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			ftpRatesList = genrateList(request, mrlToleranceVb);
			exceptionCode.setOtherInfo(mrlToleranceVb);
			ExceptionCode exceptionCode1 = getFtpRatesWb().insertRecord(exceptionCode, ftpRatesList);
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
			modelAndView = new ModelAndView("FTPRates");
			FTPRatesVb mrlToleranceVb=new FTPRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			ftpRatesList = genrateList(request, mrlToleranceVb);
			exceptionCode.setOtherInfo(mrlToleranceVb);
			ExceptionCode exceptionCode1 = getFtpRatesWb().modifyRecord(exceptionCode, ftpRatesList);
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
			modelAndView = new ModelAndView("FTPRates");
			FTPRatesVb mrlToleranceVb=new FTPRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			ftpRatesList = genrateList(request, mrlToleranceVb);
			exceptionCode.setOtherInfo(mrlToleranceVb);
			ExceptionCode exceptionCode1 = getFtpRatesWb().deleteRecord(exceptionCode, ftpRatesList);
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
			
			modelAndView = new ModelAndView("FTPRates");
			FTPRatesVb mrlToleranceVb=new FTPRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			ftpRatesList = genrateList(request, mrlToleranceVb);
			ExceptionCode exceptionCode = getFtpRatesWb().bulkReject(ftpRatesList, mrlToleranceVb);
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
			modelAndView = new ModelAndView("FTPRates");
			FTPRatesVb mrlToleranceVb=new FTPRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			ftpRatesList = genrateList(request, mrlToleranceVb);
			ExceptionCode exceptionCode = getFtpRatesWb().bulkApprove(ftpRatesList, mrlToleranceVb);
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
			modelAndView = new ModelAndView("FTPRatesPop1");
			FTPRatesVb mrlToleranceVb=new FTPRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			List<FTPRatesVb> queryList = getFtpRatesWb().getQueryPopupResults(mrlToleranceVb);
			arrListLocal.add(getFtpRatesWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));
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
			modelAndView = new ModelAndView("FTPRates");
			FTPRatesVb mrlToleranceVb=new FTPRatesVb();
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
			ExceptionCode exceptionCode = getFtpRatesWb().getQueryResults(mrlToleranceVb);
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
			modelAndView = new ModelAndView("FTPRates");
			FTPRatesVb mrlToleranceVb=new FTPRatesVb();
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
			FTPRatesVb mrlToleranceVb=new FTPRatesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFtpRatesWb().reviewRecord(mrlToleranceVb);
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
			modelAndView = new ModelAndView("FTPRates");
			ArrayList arrayList = getFtpRatesWb().getPageLoadValues();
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
	public List<FTPRatesVb> genrateList(HttpServletRequest request, FTPRatesVb vObjMain){
		List<FTPRatesVb> list = new ArrayList<FTPRatesVb>();
		FTPRatesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new FTPRatesVb();
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setCountry(vObjMain.getCountry());
			vObject.setPoolCode(vObjMain.getPoolCode());
			vObject.setDataSource(vObjMain.getDataSource());
			vObject.setYear(vObjMain.getYear());
			vObject.setMonth(vObjMain.getMonth());
			vObject.setInterestRateStart(vObjMain.getInterestRateStart());
			vObject.setInterestRateEnd(vObjMain.getInterestRateEnd());
			vObject.setAvgStart(vObjMain.getAvgStart());
			vObject.setAvgEnd(vObjMain.getAvgEnd());
			vObject.setEffectiveDate(vObjMain.getEffectiveDate());
			vObject.setProduct(vObjMain.getProduct());
			vObject.setTenorRateEnd(vObjMain.getTenorRateEnd());
			vObject.setTenorRateStart(vObjMain.getTenorRateStart());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstFTPRatesStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFTPRatesStatus"+i)))
					vObject.setPoolRateStatus(Integer.parseInt(request.getParameter("lstFTPRatesStatus"+i)));

			if(request.getParameter("txtDebitPoolRate"+i) != null)
				vObject.setDebitPoolRate(request.getParameter("txtDebitPoolRate"+i));
			
			if(request.getParameter("txtCreditPoolRate"+i) != null)
				vObject.setCreditPoolRate(request.getParameter("txtCreditPoolRate"+i));			
			
			if(request.getParameter("txtCurrency"+i) != null)
				vObject.setCurrency(request.getParameter("txtCurrency"+i));
			
			if(request.getParameter("lstVisionSBU"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstVisionSBU"+i))){
					vObject.setVisionSbu((request.getParameter("lstVisionSBU"+i)));
				}else{
					vObject.setVisionSbu((""));
				}

			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			if(request.getParameter("lstDataSource"+i) != null)
				vObject.setDataSource(request.getParameter("lstDataSource"+i));
			if(request.getParameter("txtInterestRateStart"+i) != null)
				vObject.setInterestRateStart(request.getParameter("txtInterestRateStart"+i));
			if(request.getParameter("txtInterestRateEnd"+i) != null)
				vObject.setInterestRateEnd(request.getParameter("txtInterestRateEnd"+i));
			if(request.getParameter("txtAverageStart"+i) != null)
				vObject.setAvgStart(request.getParameter("txtAverageStart"+i));
			if(request.getParameter("txtAverageEnd"+i) != null)
				vObject.setAvgEnd(request.getParameter("txtAverageEnd"+i));
			if(request.getParameter("txtProduct"+i) != null)
				vObject.setProduct(request.getParameter("txtProduct"+i));
			if(request.getParameter("txtTenorRateEnd"+i) != null)
				vObject.setTenorRateEnd(request.getParameter("txtTenorRateEnd"+i));
			if(request.getParameter("txtTenorRateStart"+i) != null)
				vObject.setTenorRateStart(request.getParameter("txtTenorRateStart"+i));
			
			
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
